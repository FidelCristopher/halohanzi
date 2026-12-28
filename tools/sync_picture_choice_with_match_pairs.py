#!/usr/bin/env python3
"""
Synchronize PICTURE_CHOICE exercises with MATCH_PAIRS items across all stage files.

For every part (val ...Exercises = listOf(...)) that has ExerciseType.MATCH_PAIRS:
  - Every MatchPairItem(id, hanzi, pinyin, translation) MUST be preceded by an
    ExerciseType.PICTURE_CHOICE with targetHanzi == item.hanzi.
  - Missing PICTURE_CHOICE exercises are inserted immediately before MATCH_PAIRS.
  - Reuses verified pictureOptions / R.drawable.art_* from existing PICTURE_CHOICE
    for the same hanzi wherever available; otherwise uses the semantic art mapper.
  - Enforces Rule 8 & Rule 13: 4 PictureOption items, exactly 1 isCorrect=true,
    4 unique existing R.drawable.* assets, 4 unique labels, unique exercise & option IDs.
"""

import glob
import hashlib
import os
import random
import re
import sys

# Allow importing existing semantic mappers from tools/
TOOLS_DIR = os.path.dirname(os.path.abspath(__file__))
REPO_ROOT = os.path.dirname(TOOLS_DIR)
sys.path.insert(0, TOOLS_DIR)

import fix_picture_choice_semantics as fpcs
import audit_and_fix_picture_choice as afpc

REPO_DATA_DIR = os.path.join(
    REPO_ROOT, "app", "src", "main", "java", "com", "example", "chineselearning", "data", "repository"
)
DRAWABLE_DIR = os.path.join(REPO_ROOT, "app", "src", "main", "res", "drawable")

PART_RE = re.compile(r"val\s+(\w+Exercises)\s*=\s*listOf\(")
EX_START_RE = re.compile(r"([ \t]*)Exercise\s*\(")
EX_ID_RE = re.compile(r'id\s*=\s*"([^"]+)"')
TARGET_HANZI_RE = re.compile(r'targetHanzi\s*=\s*"((?:[^"\\]|\\.)*)"')
PIC_OPT_RE = re.compile(
    r'PictureOption\s*\(\s*"([^"]*)"\s*,\s*"((?:[^"\\]|\\.)*)"\s*,\s*"((?:[^"\\]|\\.)*)"\s*,\s*R\.drawable\.([a-zA-Z0-9_]+)\s*,\s*(true|false)\s*\)'
)
MATCH_PAIR_RE = re.compile(
    r'MatchPairItem\s*\(\s*"([^"]*)"\s*,\s*"((?:[^"\\]|\\.)*)"\s*,\s*"((?:[^"\\]|\\.)*)"\s*,\s*"((?:[^"\\]|\\.)*)"\s*\)'
)


def load_available_drawables() -> set[str]:
    names = set()
    for p in glob.glob(os.path.join(DRAWABLE_DIR, "*")):
        base = os.path.splitext(os.path.basename(p))[0]
        names.add(base)
    return names


def stable_seed(text: str) -> int:
    return int(hashlib.md5(text.encode("utf-8")).hexdigest()[:8], 16)


def escape_kt(s: str) -> str:
    # Unescape first if already escaped from regex capture, then re-escape cleanly
    s = s.replace('\\"', '"').replace("\\'", "'")
    return s.replace("\\", "\\\\").replace('"', '\\"')


def unescape_kt(s: str) -> str:
    return s.replace('\\"', '"').replace("\\\\", "\\")


def collect_verified_bank(files: list[str], valid_drawables: set[str]):
    """
    Scan all stage files and build:
      - bank[hanzi] = (target_art, [(label, art), (label, art), (label, art)])
      - fallback_pool = list of (label, art) for distractors
    """
    bank: dict[str, tuple[str, list[tuple[str, str]]]] = {}
    pool_map: dict[str, str] = {}

    for f in files:
        txt = open(f, encoding="utf-8").read()
        ex_starts = [m.start() for m in EX_START_RE.finditer(txt)]
        for i, es in enumerate(ex_starts):
            ee = ex_starts[i + 1] if i + 1 < len(ex_starts) else len(txt)
            ex_txt = txt[es:ee]
            if "ExerciseType.PICTURE_CHOICE" not in ex_txt:
                continue
            hm = TARGET_HANZI_RE.search(ex_txt)
            if not hm:
                continue
            hanzi = unescape_kt(hm.group(1))
            opts = PIC_OPT_RE.findall(ex_txt)
            if len(opts) != 4:
                continue
            correct_opts = [o for o in opts if o[4] == "true"]
            wrong_opts = [o for o in opts if o[4] == "false"]
            if len(correct_opts) != 1 or len(wrong_opts) != 3:
                continue
            arts = [o[3] for o in opts]
            if len(set(arts)) != 4:
                continue
            if any(a not in valid_drawables for a in arts):
                continue
            labels_lower = [unescape_kt(o[1]).strip().lower() for o in opts]
            if len(set(labels_lower)) != 4:
                continue

            c_label = unescape_kt(correct_opts[0][1]).strip()
            c_art = correct_opts[0][3]
            distractors = [(unescape_kt(o[1]).strip(), o[3]) for o in wrong_opts]

            if c_art.startswith("art_") and c_art not in pool_map and c_label:
                pool_map[c_art] = c_label

            # Prefer art_* drawables in bank
            if hanzi not in bank or (not bank[hanzi][0].startswith("art_") and c_art.startswith("art_")):
                bank[hanzi] = (c_art, distractors)

    fallback_pool = [(lbl, art) for art, lbl in sorted(pool_map.items())]
    return bank, fallback_pool


def build_picture_options(
    hanzi: str,
    translation: str,
    ex_id: str,
    bank: dict[str, tuple[str, list[tuple[str, str]]]],
    fallback_pool: list[tuple[str, str]],
    valid_drawables: set[str],
    art_list: list[str],
) -> list[tuple[str, str, str, bool]]:
    """
    Return 4 tuples: (opt_id, label, sublabel, art, is_correct) -> actually (label, art, is_correct)
    guaranteed: 4 items, 1 correct, 4 unique valid drawables, 4 unique case-insensitive labels.
    """
    seed = stable_seed(f"{ex_id}:{hanzi}")
    rng = random.Random(seed)
    clean_trans = translation.strip()
    target_art = None
    candidate_distractors: list[tuple[str, str]] = []

    if hanzi in bank:
        b_art, b_dists = bank[hanzi]
        if b_art in valid_drawables:
            target_art = b_art
            candidate_distractors = list(b_dists)

    if not target_art:
        art, _ = fpcs.match_semantic_art(clean_trans, hanzi)
        if art and art in valid_drawables:
            target_art = art

    if not target_art:
        res = afpc.match_art(hanzi, clean_trans)
        if res:
            art = res[0] if isinstance(res, tuple) else res
            if art and art in valid_drawables:
                target_art = art

    if not target_art:
        target_art = art_list[seed % len(art_list)]

    used_arts = {target_art}
    used_labels = {clean_trans.lower()}
    final_distractors: list[tuple[str, str]] = []

    # 1. Try candidate distractors from bank first
    for lbl, art in candidate_distractors:
        if len(final_distractors) == 3:
            break
        if art in valid_drawables and art not in used_arts and lbl.strip() and lbl.strip().lower() not in used_labels:
            used_arts.add(art)
            used_labels.add(lbl.strip().lower())
            final_distractors.append((lbl.strip(), art))

    # 2. Fill remaining using fpcs.pick_distractors
    if len(final_distractors) < 3:
        try:
            picked = fpcs.pick_distractors(target_art, clean_trans, seed)
            for lbl, art in picked:
                if len(final_distractors) == 3:
                    break
                if art in valid_drawables and art not in used_arts and lbl.strip() and lbl.strip().lower() not in used_labels:
                    used_arts.add(art)
                    used_labels.add(lbl.strip().lower())
                    final_distractors.append((lbl.strip(), art))
        except Exception:
            pass

    # 3. Fill any remaining from fallback_pool
    if len(final_distractors) < 3:
        start_idx = seed % len(fallback_pool)
        for offset in range(len(fallback_pool)):
            if len(final_distractors) == 3:
                break
            lbl, art = fallback_pool[(start_idx + offset) % len(fallback_pool)]
            if art in valid_drawables and art not in used_arts and lbl.strip() and lbl.strip().lower() not in used_labels:
                used_arts.add(art)
                used_labels.add(lbl.strip().lower())
                final_distractors.append((lbl.strip(), art))

    assert len(final_distractors) == 3, f"Could not find 3 distractors for {hanzi} ({clean_trans})"

    items = [(clean_trans, target_art, True)] + [(lbl, art, False) for lbl, art in final_distractors]
    rng.shuffle(items)
    return items


def format_picture_choice_exercise(
    ex_id: str,
    hanzi: str,
    pinyin: str,
    translation: str,
    options: list[tuple[str, str, bool]],
    indent: str,
    nl: str,
) -> str:
    ind1 = indent + "    "
    ind2 = indent + "        "
    h_esc = escape_kt(hanzi)
    p_esc = escape_kt(pinyin)
    t_esc = escape_kt(translation)
    opt_lines = []
    for idx, (lbl, art, is_corr) in enumerate(options, start=1):
        opt_id = f"{ex_id}_opt{idx}"
        corr_str = "true" if is_corr else "false"
        opt_lines.append(
            f'{ind2}PictureOption("{opt_id}", "{escape_kt(lbl)}", "", R.drawable.{art}, {corr_str})'
        )
    opts_joined = ("," + nl).join(opt_lines)
    lines = [
        f"{indent}Exercise(",
        f'{ind1}id = "{ex_id}",',
        f"{ind1}type = ExerciseType.PICTURE_CHOICE,",
        f'{ind1}title = "Pilih gambar yang benar",',
        f'{ind1}targetHanzi = "{h_esc}",',
        f'{ind1}targetPinyin = "{p_esc}",',
        f'{ind1}targetTranslation = "{t_esc}",',
        f'{ind1}correctAnswer = "{t_esc}",',
        f'{ind1}audioToSpeak = "{h_esc}",',
        f"{ind1}pictureOptions = listOf(",
        opts_joined,
        f"{ind1})",
        f"{indent}),",
    ]
    return nl.join(lines) + nl


def process_all(apply: bool = True):
    files = sorted(
        glob.glob(os.path.join(REPO_DATA_DIR, "Bab*Stage*Data.kt"))
        + glob.glob(os.path.join(REPO_DATA_DIR, "Stage*Data.kt"))
    )
    valid_drawables = load_available_drawables()
    art_list = sorted([d for d in valid_drawables if d.startswith("art_")])
    print(f"Loaded {len(files)} stage files, {len(art_list)} art_* drawables.")

    bank, fallback_pool = collect_verified_bank(files, valid_drawables)
    print(f"Verified PICTURE_CHOICE bank: {len(bank)} unique hanzi, distractor pool: {len(fallback_pool)} arts.")

    files_modified = 0
    exercises_added = 0
    reused_from_bank = 0
    mapped_semantically = 0

    for f in files:
        txt = open(f, encoding="utf-8").read()
        nl = "\r\n" if "\r\n" in txt else "\n"
        used_ex_ids = set(EX_ID_RE.findall(txt))

        part_matches = list(PART_RE.finditer(txt))
        insertions: list[tuple[int, str]] = []

        for pi, pm in enumerate(part_matches):
            p_start = pm.start()
            p_end = part_matches[pi + 1].start() if pi + 1 < len(part_matches) else len(txt)
            block = txt[p_start:p_end]

            ex_matches = list(EX_START_RE.finditer(block))
            pc_seen: set[str] = set()

            for ei, em in enumerate(ex_matches):
                e_start = em.start()
                e_end = ex_matches[ei + 1].start() if ei + 1 < len(ex_matches) else len(block)
                ex_txt = block[e_start:e_end]

                if "ExerciseType.PICTURE_CHOICE" in ex_txt:
                    hm = TARGET_HANZI_RE.search(ex_txt)
                    if hm:
                        pc_seen.add(unescape_kt(hm.group(1)))
                elif "ExerciseType.MATCH_PAIRS" in ex_txt:
                    mp_id_m = EX_ID_RE.search(ex_txt)
                    mp_id = mp_id_m.group(1) if mp_id_m else f"mp_{pi}_{ei}"
                    indent = em.group(1)

                    missing_items = []
                    for mpm in MATCH_PAIR_RE.finditer(ex_txt):
                        hanzi = unescape_kt(mpm.group(2))
                        pinyin = unescape_kt(mpm.group(3))
                        trans = unescape_kt(mpm.group(4))
                        if hanzi not in pc_seen:
                            pc_seen.add(hanzi)
                            missing_items.append((hanzi, pinyin, trans))

                    if missing_items:
                        chunks = []
                        for idx, (hanzi, pinyin, trans) in enumerate(missing_items, start=1):
                            if hanzi in bank:
                                reused_from_bank += 1
                            else:
                                mapped_semantically += 1
                            cand_id = f"{mp_id}_pc{idx}"
                            suffix = 1
                            while cand_id in used_ex_ids:
                                suffix += 1
                                cand_id = f"{mp_id}_pc{idx}_{suffix}"
                            used_ex_ids.add(cand_id)

                            opts = build_picture_options(
                                hanzi, trans, cand_id, bank, fallback_pool, valid_drawables, art_list
                            )
                            chunks.append(
                                format_picture_choice_exercise(cand_id, hanzi, pinyin, trans, opts, indent, nl)
                            )
                            exercises_added += 1

                        insert_pos = p_start + e_start
                        insertions.append((insert_pos, "".join(chunks)))

        if insertions:
            files_modified += 1
            if apply:
                new_txt = txt
                for pos, chunk in reversed(insertions):
                    new_txt = new_txt[:pos] + chunk + new_txt[pos:]
                with open(f, "w", encoding="utf-8", newline="") as out:
                    out.write(new_txt)

    print(
        f"Done! files_modified={files_modified}, exercises_added={exercises_added}, "
        f"reused_from_bank={reused_from_bank}, mapped_semantically={mapped_semantically}"
    )

    # Strict verification pass
    verify_all(files, valid_drawables)


def verify_all(files: list[str], valid_drawables: set[str]):
    missing_pc_for_mp = 0
    bad_option_count = 0
    bad_correct_count = 0
    dup_drawables = 0
    dup_labels = 0
    missing_drawable_files = 0
    dup_ids = 0
    total_pc = 0

    for f in files:
        txt = open(f, encoding="utf-8").read()
        # Check duplicate exercise IDs within file
        ex_starts = [m.start() for m in EX_START_RE.finditer(txt)]
        file_ex_ids = set()
        for i, es in enumerate(ex_starts):
            ee = ex_starts[i + 1] if i + 1 < len(ex_starts) else len(txt)
            ex_txt = txt[es:ee]
            idm = EX_ID_RE.search(ex_txt)
            if idm:
                eid = idm.group(1)
                if eid in file_ex_ids:
                    dup_ids += 1
                file_ex_ids.add(eid)

        part_matches = list(PART_RE.finditer(txt))
        for pi, pm in enumerate(part_matches):
            p_start = pm.start()
            p_end = part_matches[pi + 1].start() if pi + 1 < len(part_matches) else len(txt)
            block = txt[p_start:p_end]
            p_ex_starts = [m.start() for m in EX_START_RE.finditer(block)]
            pc_seen = set()
            for i, es in enumerate(p_ex_starts):
                ee = p_ex_starts[i + 1] if i + 1 < len(p_ex_starts) else len(block)
                ex_txt = block[es:ee]
                if "ExerciseType.PICTURE_CHOICE" in ex_txt:
                    total_pc += 1
                    hm = TARGET_HANZI_RE.search(ex_txt)
                    if hm:
                        pc_seen.add(unescape_kt(hm.group(1)))
                    opts = PIC_OPT_RE.findall(ex_txt)
                    if len(opts) != 4:
                        bad_option_count += 1
                    else:
                        if sum(1 for o in opts if o[4] == "true") != 1:
                            bad_correct_count += 1
                        arts = [o[3] for o in opts]
                        if len(set(arts)) != 4:
                            dup_drawables += 1
                        if any(a not in valid_drawables for a in arts):
                            missing_drawable_files += 1
                        lbls = [unescape_kt(o[1]).strip().lower() for o in opts]
                        if len(set(lbls)) != 4:
                            dup_labels += 1
                elif "ExerciseType.MATCH_PAIRS" in ex_txt:
                    for mpm in MATCH_PAIR_RE.finditer(ex_txt):
                        hanzi = unescape_kt(mpm.group(2))
                        if hanzi not in pc_seen:
                            missing_pc_for_mp += 1

    print(
        f"VERIFICATION: total_pc={total_pc}, missing_pc_for_mp={missing_pc_for_mp}, "
        f"bad_option_count={bad_option_count}, bad_correct_count={bad_correct_count}, "
        f"dup_drawables={dup_drawables}, dup_labels={dup_labels}, "
        f"missing_drawable_files={missing_drawable_files}, dup_ids={dup_ids}"
    )
    if any([missing_pc_for_mp, bad_option_count, bad_correct_count, dup_drawables, missing_drawable_files, dup_ids]):
        sys.exit(1)


if __name__ == "__main__":
    process_all(apply=True)
