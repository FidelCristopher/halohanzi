#!/usr/bin/env python3
"""
HaloHanzi Web — Stage 1 Data Exporter (`app/` -> `web/public/`)

Exports 100% of HaloHanzi Android app curriculum (275 chapters, HSK 1-6),
stories (419 stories, HSK 1-3, with Cloudflare R2 audioUrl), and drawable
assets (`art_*.webp`, `cover_story_*.jpg`) into clean, chunked JSON files
under `web/public/data/` and `web/public/assets/drawable/`.

Idempotent & zero-dependency (Python 3 stdlib only).
"""

import glob
import json
import os
import re
import shutil
import sys

REPO_DIR = "app/src/main/java/com/example/chineselearning/data/repository"
DRAWABLE_SRC = "app/src/main/res/drawable"
WEB_DATA_DIR = "web/public/data"
WEB_CURRICULUM_DIR = os.path.join(WEB_DATA_DIR, "curriculum")
WEB_STORIES_DIR = os.path.join(WEB_DATA_DIR, "stories")
WEB_DRAWABLE_DST = "web/public/assets/drawable"

R2_AUDIO_BASE = "https://pub-621c0767a2494f3d8788c2845f633b7a.r2.dev/story_audio"

ISLAND_THEMES = {
    1: "emerald_garden",
    2: "bamboo_valley",
    3: "lotus_lake",
    4: "jade_mountain",
    5: "golden_pavilion",
    6: "imperial_citadel",
}


# ---------------------------------------------------------------------------
# Generic balanced Kotlin call parser
# ---------------------------------------------------------------------------

def find_matching_paren(text: str, open_idx: int) -> int:
    depth = 0
    in_str = False
    escape = False
    n = len(text)
    for i in range(open_idx, n):
        ch = text[i]
        if in_str:
            if escape:
                escape = False
            elif ch == "\\":
                escape = True
            elif ch == '"':
                in_str = False
        else:
            if ch == '"':
                in_str = True
            elif ch == "(":
                depth += 1
            elif ch == ")":
                depth -= 1
                if depth == 0:
                    return i
    return -1


def split_top_level_args(body: str):
    """Split comma-separated arguments inside `(...)` at nesting depth 0."""
    args = []
    depth = 0
    in_str = False
    escape = False
    start = 0
    n = len(body)
    for i in range(n):
        ch = body[i]
        if in_str:
            if escape:
                escape = False
            elif ch == "\\":
                escape = True
            elif ch == '"':
                in_str = False
        else:
            if ch == '"':
                in_str = True
            elif ch in "([{":
                depth += 1
            elif ch in ")]}":
                depth -= 1
            elif ch == "," and depth == 0:
                part = body[start:i].strip()
                if part:
                    args.append(part)
                start = i + 1
    tail = body[start:].strip()
    if tail:
        args.append(tail)
    return args


def unquote_kt(s: str) -> str:
    s = s.strip()
    if len(s) >= 2 and s[0] == '"' and s[-1] == '"':
        inner = s[1:-1]
        inner = (
            inner.replace('\\"', '"')
            .replace("\\n", "\n")
            .replace("\\t", "\t")
            .replace("\\\\", "\\")
        )
        return inner
    return s


def parse_kt_args(body: str):
    """Return (positional_list, named_dict) of raw expression strings."""
    pos = []
    named = {}
    for raw in split_top_level_args(body):
        # Strip leading comments if any
        raw = re.sub(r"^\s*//[^\n]*\n", "", raw).strip()
        m = re.match(r"^([A-Za-z_][A-Za-z0-9_]*)\s*=\s*(.*)$", raw, re.DOTALL)
        if m:
            named[m.group(1)] = m.group(2).strip()
        else:
            pos.append(raw)
    return pos, named


def extract_list_items(expr: str):
    """Given `listOf(a, b, c)` return list of raw item expressions."""
    if not expr:
        return []
    m = re.search(r"\blistOf\s*\(", expr)
    if not m:
        return []
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    if cp == -1:
        return []
    return split_top_level_args(expr[op + 1 : cp])


def extract_drawable_name(expr: str) -> str:
    if not expr:
        return ""
    m = re.search(r"R\.drawable\.([A-Za-z0-9_]+)", expr)
    return m.group(1) if m else ""


def parse_bool(expr: str, default=False) -> bool:
    if not expr:
        return default
    return expr.strip() == "true"


def parse_int(expr: str, default=0) -> int:
    if not expr:
        return default
    m = re.search(r"-?\d+", expr)
    return int(m.group(0)) if m else default


# ---------------------------------------------------------------------------
# Exercise parsing
# ---------------------------------------------------------------------------

def parse_picture_option(expr: str) -> dict:
    m = re.search(r"\bPictureOption\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    pos, named = parse_kt_args(expr[op + 1 : cp])
    # PictureOption(id, label, emoji, imageRes, isCorrect)
    def get(name, idx, default=""):
        if name in named:
            return named[name]
        return pos[idx] if idx < len(pos) else default

    return {
        "id": unquote_kt(get("id", 0)),
        "label": unquote_kt(get("label", 1)),
        "emoji": unquote_kt(get("emoji", 2)),
        "imageRes": extract_drawable_name(get("imageRes", 3)),
        "isCorrect": parse_bool(get("isCorrect", 4)),
    }


def parse_match_pair(expr: str) -> dict:
    m = re.search(r"\bMatchPair\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    pos, named = parse_kt_args(expr[op + 1 : cp])
    # MatchPair(id, hanzi, pinyin, translation)
    def get(name, idx, default=""):
        if name in named:
            return named[name]
        return pos[idx] if idx < len(pos) else default

    return {
        "id": unquote_kt(get("id", 0)),
        "hanzi": unquote_kt(get("hanzi", 1)),
        "pinyin": unquote_kt(get("pinyin", 2)),
        "translation": unquote_kt(get("translation", 3)),
    }


def parse_lesson_exercise(expr: str) -> dict:
    m = re.search(r"\b(?:Lesson)?Exercise\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    if cp == -1:
        return {}
    _, named = parse_kt_args(expr[op + 1 : cp])

    ex_type = named.get("type", "").replace("ExerciseType.", "").strip()
    ex = {
        "id": unquote_kt(named.get("id", "")),
        "type": ex_type,
        "instruction": unquote_kt(named.get("instruction", "")),
        "targetHanzi": unquote_kt(named.get("targetHanzi", "")),
        "targetPinyin": unquote_kt(named.get("targetPinyin", "")),
        "targetTranslation": unquote_kt(named.get("targetTranslation", "")),
        "correctAnswer": unquote_kt(named.get("correctAnswer", "")),
        "audioToSpeak": unquote_kt(named.get("audioToSpeak", "")),
    }

    if "pictureOptions" in named:
        ex["pictureOptions"] = [
            po for po in (parse_picture_option(x) for x in extract_list_items(named["pictureOptions"])) if po
        ]
    if "matchPairs" in named:
        ex["matchPairs"] = [
            mp for mp in (parse_match_pair(x) for x in extract_list_items(named["matchPairs"])) if mp
        ]
    if "wordChips" in named:
        ex["wordChips"] = [unquote_kt(x) for x in extract_list_items(named["wordChips"])]
    if "options" in named:
        ex["options"] = [unquote_kt(x) for x in extract_list_items(named["options"])]
    if "pinyinHint" in named:
        ex["pinyinHint"] = unquote_kt(named["pinyinHint"])
    if "explanation" in named:
        ex["explanation"] = unquote_kt(named["explanation"])

    return ex


def load_all_exercise_vars() -> dict:
    """Parse all `val <varName> = listOf(LessonExercise(...))` across repository/*Data.kt."""
    exercise_vars = {}
    pattern = re.compile(r"\bval\s+([A-Za-z0-9_]+)\s*(?::[^=]+)?=\s*listOf\s*\(")

    data_files = sorted(glob.glob(os.path.join(REPO_DIR, "*Data.kt")))
    for path in data_files:
        base = os.path.basename(path)
        if base.startswith("Hsk") or base.startswith("MandarinBean"):
            continue
        with open(path, "r", encoding="utf-8") as f:
            txt = f.read()
        if "Exercise(" not in txt:
            continue
        for m in pattern.finditer(txt):
            var_name = m.group(1)
            op = m.end() - 1
            cp = find_matching_paren(txt, op)
            if cp == -1:
                continue
            body = txt[op + 1 : cp]
            if "Exercise(" not in body:
                continue
            items = split_top_level_args(body)
            parsed = [ex for ex in (parse_lesson_exercise(it) for it in items) if ex and ex.get("id")]
            if parsed:
                exercise_vars[var_name] = parsed
    return exercise_vars


# ---------------------------------------------------------------------------
# UnitCourse / Lesson parsing
# ---------------------------------------------------------------------------

def parse_word(expr: str) -> dict:
    m = re.search(r"\bWord\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    pos, named = parse_kt_args(expr[op + 1 : cp])
    def get(name, idx, default=""):
        if name in named:
            return named[name]
        return pos[idx] if idx < len(pos) else default

    return {
        "id": unquote_kt(get("id", 0)),
        "hanzi": unquote_kt(get("hanzi", 1)),
        "pinyin": unquote_kt(get("pinyin", 2)),
        "translation": unquote_kt(get("translation", 3)),
        "category": unquote_kt(get("category", 4)),
        "exampleHanzi": unquote_kt(get("exampleHanzi", 5)),
        "examplePinyin": unquote_kt(get("examplePinyin", 6)),
        "exampleTranslation": unquote_kt(get("exampleTranslation", 7)),
        "hskLevel": parse_int(get("hskLevel", 8, "1"), 1),
    }


def parse_path_node(expr: str) -> dict:
    m = re.search(r"\bPathNode\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    pos, named = parse_kt_args(expr[op + 1 : cp])
    def get(name, idx, default=""):
        if name in named:
            return named[name]
        return pos[idx] if idx < len(pos) else default

    icon = get("iconType", 3).replace("NodeIconType.", "").strip()
    return {
        "id": unquote_kt(get("id", 0)),
        "title": unquote_kt(get("title", 1)),
        "iconType": icon,
        "lessonId": unquote_kt(get("lessonId", 5)),
    }


def parse_lesson(expr: str, exercise_vars: dict) -> dict:
    m = re.search(r"\bLesson\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    _, named = parse_kt_args(expr[op + 1 : cp])

    def resolve_ex_list(key: str):
        raw = named.get(key, "").strip()
        if not raw:
            return []
        if raw in exercise_vars:
            return exercise_vars[raw]
        if "Exercise(" in raw:
            return [ex for ex in (parse_lesson_exercise(it) for it in extract_list_items(raw)) if ex]
        return []

    p1 = resolve_ex_list("exercisesPart1")
    p2 = resolve_ex_list("exercisesPart2")
    p3 = resolve_ex_list("exercisesPart3")
    base = resolve_ex_list("exercises")
    if not p1 and base:
        p1 = base

    new_words = [w for w in (parse_word(x) for x in extract_list_items(named.get("newWords", ""))) if w]

    parts = []
    if p1:
        parts.append({"partId": "part1", "exercises": p1})
    if p2:
        parts.append({"partId": "part2", "exercises": p2})
    if p3:
        parts.append({"partId": "part3", "exercises": p3})

    return {
        "id": unquote_kt(named.get("id", "")),
        "title": unquote_kt(named.get("title", "")),
        "subtitle": unquote_kt(named.get("subtitle", "")),
        "grammarNote": unquote_kt(named.get("grammarNote", "")),
        "newWords": new_words,
        "parts": parts,
    }


def infer_hsk_level(unit_number: int, level_str: str) -> int:
    m = re.search(r"HSK\s*(\d)", level_str)
    if m:
        return int(m.group(1))
    if unit_number <= 16:
        return 1
    if unit_number <= 30:
        return 2
    if unit_number <= 55:
        return 3
    if unit_number <= 115:
        return 4
    if unit_number <= 185:
        return 5
    return 6


def export_curriculum(exercise_vars: dict):
    os.makedirs(WEB_CURRICULUM_DIR, exist_ok=True)
    unit_files = [
        os.path.join(REPO_DIR, "LearningRepository.kt"),
        os.path.join(REPO_DIR, "Hsk2UnitsData.kt"),
        os.path.join(REPO_DIR, "Hsk3UnitsData.kt"),
        os.path.join(REPO_DIR, "Hsk4UnitsDataPart1.kt"),
        os.path.join(REPO_DIR, "Hsk4UnitsDataPart2.kt"),
        os.path.join(REPO_DIR, "Hsk5UnitsDataPart1.kt"),
        os.path.join(REPO_DIR, "Hsk5UnitsDataPart2.kt"),
        os.path.join(REPO_DIR, "Hsk6UnitsDataPart1.kt"),
        os.path.join(REPO_DIR, "Hsk6UnitsDataPart2.kt"),
    ]

    units_by_num = {}
    unit_pat = re.compile(r"\bUnitCourse\s*\(")

    for path in unit_files:
        if not os.path.exists(path):
            continue
        with open(path, "r", encoding="utf-8") as f:
            txt = f.read()
        for m in unit_pat.finditer(txt):
            op = m.end() - 1
            cp = find_matching_paren(txt, op)
            if cp == -1:
                continue
            _, named = parse_kt_args(txt[op + 1 : cp])
            unit_num = parse_int(named.get("unitNumber", "0"), 0)
            if unit_num <= 0:
                continue
            level_str = unquote_kt(named.get("level", ""))
            hsk_level = infer_hsk_level(unit_num, level_str)
            nodes = [n for n in (parse_path_node(x) for x in extract_list_items(named.get("nodes", ""))) if n]
            lessons = [l for l in (parse_lesson(x, exercise_vars) for x in extract_list_items(named.get("lessons", ""))) if l]

            units_by_num[unit_num] = {
                "unitId": unquote_kt(named.get("id", f"unit_{unit_num}")),
                "unitNumber": unit_num,
                "hskLevel": hsk_level,
                "title": unquote_kt(named.get("title", "")),
                "subtitle": unquote_kt(named.get("subtitle", "")),
                "bannerTitle": unquote_kt(named.get("bannerTitle", "")),
                "level": level_str,
                "islandTheme": ISLAND_THEMES.get(hsk_level, "emerald_garden"),
                "nodes": nodes,
                "lessons": lessons,
            }

    index_list = []
    total_exercises = 0
    for unit_num in sorted(units_by_num.keys()):
        unit = units_by_num[unit_num]
        out_path = os.path.join(WEB_CURRICULUM_DIR, f"bab_{unit_num}.json")
        with open(out_path, "w", encoding="utf-8") as f:
            json.dump(unit, f, ensure_ascii=False, separators=(",", ":"))

        stages_summary = []
        for l in unit["lessons"]:
            part_ids = [p["partId"] for p in l["parts"]]
            for p in l["parts"]:
                total_exercises += len(p["exercises"])
            stages_summary.append({
                "stageId": l["id"],
                "title": l["title"],
                "subtitle": l["subtitle"],
                "partIds": part_ids,
            })

        index_list.append({
            "unitId": unit["unitId"],
            "unitNumber": unit["unitNumber"],
            "hskLevel": unit["hskLevel"],
            "title": unit["title"],
            "subtitle": unit["subtitle"],
            "islandTheme": unit["islandTheme"],
            "stages": stages_summary,
        })

    with open(os.path.join(WEB_DATA_DIR, "curriculum_index.json"), "w", encoding="utf-8") as f:
        json.dump(index_list, f, ensure_ascii=False, separators=(",", ":"))

    return len(index_list), total_exercises


# ---------------------------------------------------------------------------
# Stories parsing (419 stories across MandarinBeanStoriesPart1..41.kt)
# ---------------------------------------------------------------------------

def parse_word_token(expr: str) -> dict:
    m = re.search(r"\bWordToken\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    pos, named = parse_kt_args(expr[op + 1 : cp])
    def get(name, idx, default=""):
        if name in named:
            return named[name]
        return pos[idx] if idx < len(pos) else default

    return {
        "hanzi": unquote_kt(get("hanzi", 0)),
        "pinyin": unquote_kt(get("pinyin", 1)),
        "translation": unquote_kt(get("translation", 2)),
        "notes": unquote_kt(get("notes", 3)),
    }


def parse_sentence(expr: str, story_id: str) -> dict:
    m = re.search(r"\bSentence\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    pos, named = parse_kt_args(expr[op + 1 : cp])
    def get(name, idx, default=""):
        if name in named:
            return named[name]
        return pos[idx] if idx < len(pos) else default

    sid = unquote_kt(get("id", 0))
    tokens_raw = get("tokens", 4)
    tokens = [t for t in (parse_word_token(x) for x in extract_list_items(tokens_raw)) if t]

    return {
        "id": sid,
        "hanzi": unquote_kt(get("hanzi", 1)),
        "pinyin": unquote_kt(get("pinyin", 2)),
        "translation": unquote_kt(get("translation", 3)),
        "audioUrl": f"{R2_AUDIO_BASE}/{story_id}/{sid}.mp3",
        "tokens": tokens,
    }


def parse_story_question(expr: str) -> dict:
    m = re.search(r"\bStoryQuestion\s*\(", expr)
    if not m:
        return {}
    op = m.end() - 1
    cp = find_matching_paren(expr, op)
    pos, named = parse_kt_args(expr[op + 1 : cp])
    def get(name, idx, default=""):
        if name in named:
            return named[name]
        return pos[idx] if idx < len(pos) else default

    return {
        "id": unquote_kt(get("id", 0)),
        "questionText": unquote_kt(get("questionText", 1)),
        "options": [unquote_kt(x) for x in extract_list_items(get("options", 2))],
        "correctAnswerIndex": parse_int(get("correctAnswerIndex", 3, "0"), 0),
        "explanation": unquote_kt(get("explanation", 4)),
    }


def export_stories():
    os.makedirs(WEB_STORIES_DIR, exist_ok=True)
    story_files = sorted(
        glob.glob(os.path.join(REPO_DIR, "MandarinBeanStoriesPart*.kt")),
        key=lambda p: int(re.search(r"Part(\d+)\.kt$", p).group(1)),
    )

    stories_index = []
    seen_ids = set()
    story_pat = re.compile(r"^[ \t]*Story\s*\(", re.MULTILINE)

    for path in story_files:
        with open(path, "r", encoding="utf-8") as f:
            txt = f.read()
        for m in story_pat.finditer(txt):
            op = m.end() - 1
            cp = find_matching_paren(txt, op)
            if cp == -1:
                continue
            _, named = parse_kt_args(txt[op + 1 : cp])
            sid = unquote_kt(named.get("id", ""))
            if not sid or sid in seen_ids:
                continue
            seen_ids.add(sid)

            cover_name = extract_drawable_name(named.get("coverImageRes", ""))
            cover_file = ""
            if cover_name:
                for ext in (".jpg", ".webp", ".png"):
                    if os.path.exists(os.path.join(DRAWABLE_SRC, cover_name + ext)):
                        cover_file = f"/assets/drawable/{cover_name}{ext}"
                        break

            sentences = [
                s for s in (parse_sentence(x, sid) for x in extract_list_items(named.get("sentences", ""))) if s
            ]
            questions = [
                q for q in (parse_story_question(x) for x in extract_list_items(named.get("questions", ""))) if q
            ]

            meta = {
                "id": sid,
                "titleHanzi": unquote_kt(named.get("titleHanzi", "")),
                "titlePinyin": unquote_kt(named.get("titlePinyin", "")),
                "titleTranslation": unquote_kt(named.get("titleTranslation", "")),
                "level": unquote_kt(named.get("level", "")),
                "category": unquote_kt(named.get("category", "")),
                "description": unquote_kt(named.get("description", "")),
                "coverEmoji": unquote_kt(named.get("coverEmoji", "")),
                "coverImage": cover_file,
                "estimatedReadMinutes": parse_int(named.get("estimatedReadMinutes", "2"), 2),
            }
            stories_index.append(meta)

            full_story = dict(meta)
            full_story["sentences"] = sentences
            full_story["questions"] = questions

            with open(os.path.join(WEB_STORIES_DIR, f"{sid}.json"), "w", encoding="utf-8") as f:
                json.dump(full_story, f, ensure_ascii=False, separators=(",", ":"))

    with open(os.path.join(WEB_DATA_DIR, "stories_index.json"), "w", encoding="utf-8") as f:
        json.dump(stories_index, f, ensure_ascii=False, separators=(",", ":"))

    return len(stories_index)


# ---------------------------------------------------------------------------
# Drawable assets sync (idempotent)
# ---------------------------------------------------------------------------

def sync_drawables():
    os.makedirs(WEB_DRAWABLE_DST, exist_ok=True)
    # Copy ALL raster drawables (.webp, .png, .jpg) so Web has 100% parity with APK
    patterns = ["*.webp", "*.png", "*.jpg", "*.jpeg"]
    copied = 0
    skipped = 0
    for pat in patterns:
        for src in sorted(glob.glob(os.path.join(DRAWABLE_SRC, pat))):
            dst = os.path.join(WEB_DRAWABLE_DST, os.path.basename(src))
            if os.path.exists(dst) and os.path.getsize(dst) == os.path.getsize(src):
                skipped += 1
                continue
            shutil.copy2(src, dst)
            copied += 1
    return copied, skipped


def main():
    curriculum_only = "--curriculum-only" in sys.argv
    os.makedirs(WEB_DATA_DIR, exist_ok=True)
    print("1/3 Loading exercise lists...")
    exercise_vars = load_all_exercise_vars()
    print(f"    Loaded {len(exercise_vars)} exercise list variables.")

    print("2/3 Exporting curriculum (275 chapters)...")
    n_units, n_ex = export_curriculum(exercise_vars)
    print(f"    Exported {n_units} chapters, {n_ex} total exercises.")

    if not curriculum_only:
        print("3/3 Exporting stories (419 stories) & syncing drawables...")
        n_stories = export_stories()
        copied, skipped = sync_drawables()
        print(f"    Exported {n_stories} stories; drawables copied={copied}, skipped={skipped}.")
    else:
        n_stories = len(glob.glob(os.path.join(WEB_STORIES_DIR, "*.json")))
        print(f"3/3 Skipped stories/drawables (--curriculum-only); existing stories={n_stories}")

    # Strict verification: parse every generated JSON file
    json_files = (
        [os.path.join(WEB_DATA_DIR, "curriculum_index.json"), os.path.join(WEB_DATA_DIR, "stories_index.json")]
        + glob.glob(os.path.join(WEB_CURRICULUM_DIR, "*.json"))
        + glob.glob(os.path.join(WEB_STORIES_DIR, "*.json"))
    )
    errors = 0
    for jf in json_files:
        try:
            with open(jf, "r", encoding="utf-8") as f:
                json.load(f)
        except Exception as e:
            print(f"JSON ERROR in {jf}: {e}", file=sys.stderr)
            errors += 1

    print(f"VERIFY: json_files={len(json_files)}, parse_errors={errors}, units={n_units}, stories={n_stories}")
    if errors > 0 or n_units != 275 or n_stories != 419:
        sys.exit(1)


if __name__ == "__main__":
    main()
