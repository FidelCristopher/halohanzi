#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Shared generator & contract validator helpers for New HSK 5 chapters (Rules 1-21).
"""

import os
import re
import sys

EXTRA_DISTRACTORS = [
    "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m",
    "n", "q", "r", "s", "t", "w", "x", "y", "z", "c", "k", "p"
]

FORBIDDEN_RULE13 = ["ic_target", "ic_crown", "ic_book", "ic_cap", "ic_coin"]
FORBIDDEN_RULE15 = ["hellochinese", "duolingo", "superchinese", "chineseskill", "lingodeer"]


def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in EXTRA_DISTRACTORS:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"


def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), (
        f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"
    )
    for tok in h_tokens:
        assert tok not in {"。", "，", "？", "！", ".", ",", "?", "!"}, (
            f"Rule 16 violation: standalone punctuation token '{tok}' in '{h}'"
        )


def make_picture_choice(ex_id, hanzi, pinyin, translation, opt_prefix, options):
    drawables = [d for _, d, _ in options]
    assert len(drawables) == len(set(drawables)), f"Rule 8 duplicate drawable in {ex_id}: {drawables}"
    for d in drawables:
        assert d.startswith("art_"), f"Rule 14 violation in {ex_id}: {d} must start with art_"
    opts_str = ",\n".join(
        f'            PictureOption("{opt_prefix}_{i+1}", "{label}", "", R.drawable.{drawable}, {"true" if is_corr else "false"})'
        for i, (label, drawable, is_corr) in enumerate(options)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        correctAnswer = "{translation}",
        audioToSpeak = "{hanzi}",
        pictureOptions = listOf(
{opts_str}
        )
    )"""


def make_match_pairs(ex_id, pairs):
    items = ",\n".join(
        f'            MatchPairItem("{ex_id}_{i+1}", "{hz}", "{py}", "{tr}")'
        for i, (hz, py, tr) in enumerate(pairs)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
{items}
        )
    )"""


def make_pinyin_keyboard(ex_id, hanzi, pinyin, translation, plain_pinyin):
    keys_str = make_keys(plain_pinyin)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "{translation}",
        sentenceWithBlank = "{hanzi} (________)",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        correctAnswer = "{plain_pinyin}",
        keyboardKeys = {keys_str},
        audioToSpeak = "{hanzi}"
    )"""


def make_sentence_choice(ex_id, hanzi, pinyin, correct_trans, options, audio):
    check_tokens(hanzi, pinyin)
    assert correct_trans in options, f"{ex_id}: correctAnswer not in options"
    opts_str = ",\n".join(f'            "{o}"' for o in options)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{correct_trans}",
        options = listOf(
{opts_str}
        ),
        correctAnswer = "{correct_trans}",
        audioToSpeak = "{audio}"
    )"""


def make_fill_blank(ex_id, hanzi, pinyin, translation, sentence_blank, options, correct_opt, audio):
    check_tokens(hanzi, pinyin)
    assert "________" in sentence_blank, f"{ex_id}: missing blank"
    assert correct_opt in options, f"{ex_id}: correctAnswer not in options"
    opts_str = ", ".join(f'"{o}"' for o in options)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        sentenceWithBlank = "{sentence_blank}",
        options = listOf({opts_str}),
        correctAnswer = "{correct_opt}",
        audioToSpeak = "{audio}"
    )"""


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin)
    h_tokens = [t for t in hanzi.split() if t.strip()]
    p_tokens = [t for t in pinyin.split() if t.strip()]
    chips = ", ".join(f'"{h}:{p}"' for h, p in zip(h_tokens, p_tokens))
    correct = ",".join(h_tokens)
    illus_line = "\n        illustrationRes = 0," if is_listening else ""
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "{title}",
        targetTranslation = "{translation}",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        wordChips = listOf({chips}),
        correctAnswer = "{correct}",{illus_line}
        audioToSpeak = "{audio}"
    )"""


def build_part(bab_num, stage_num, part_num, data):
    prefix = f"u{bab_num}_s{stage_num}_p{part_num}"
    exs = [
        make_picture_choice(f"{prefix}_q1", *data["pic1"], f"{prefix}_q1_o", data["pic1_opts"]),
        make_picture_choice(f"{prefix}_q2", *data["pic2"], f"{prefix}_q2_o", data["pic2_opts"]),
        make_match_pairs(f"{prefix}_q3", data["match"]),
        make_pinyin_keyboard(f"{prefix}_q4", *data["py1"]),
        make_pinyin_keyboard(f"{prefix}_q5", *data["py2"]),
        make_sentence_choice(f"{prefix}_q6", *data["sc1"]),
        make_sentence_choice(f"{prefix}_q7", *data["sc2"]),
        make_fill_blank(f"{prefix}_q8", *data["fb"]),
        make_sentence_builder(f"{prefix}_q9", "Apa yang Anda dengar?", *data["sb_listen"], is_listening=True),
        make_sentence_builder(f"{prefix}_q10", "Susun kalimat berikut", *data["sb_build"], is_listening=False),
    ]
    return ",\n\n".join(exs)


def write_bab_files(bab_num, stages_dict):
    project_root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    out_dir = os.path.join(
        project_root,
        "app/src/main/java/com/example/chineselearning/data/repository",
    )
    for stage_num, sdata in stages_dict.items():
        p1 = build_part(bab_num, stage_num, 1, sdata["part1"])
        p2 = build_part(bab_num, stage_num, 2, sdata["part2"])
        content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB {bab_num} (New HSK 5) — {sdata["comment"]}
val bab{bab_num}Stage{stage_num}Part1Exercises = listOf(
{p1}
)

val bab{bab_num}Stage{stage_num}Part2Exercises = listOf(
{p2}
)
"""
        out_path = os.path.join(out_dir, f"Bab{bab_num}Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


def pedagogical_tier(blk):
    if "ExerciseType.PICTURE_CHOICE" in blk:
        return 1
    if "ExerciseType.MATCH_PAIRS" in blk:
        return 2
    if "ExerciseType.PINYIN_KEYBOARD" in blk:
        return 3
    if "ExerciseType.SENTENCE_CHOICE" in blk:
        return 4
    if "ExerciseType.FILL_BLANK" in blk:
        return 5
    if "ExerciseType.SENTENCE_BUILDER" in blk:
        if "dengar" in blk.lower():
            return 6
        return 7
    return 99


def verify_bab(bab_num, official_20_words, registry_file="Hsk5UnitsDataPart1.kt"):
    project_root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    repo_dir = os.path.join(project_root, "app/src/main/java/com/example/chineselearning/data/repository")
    drawable_dir = os.path.join(project_root, "app/src/main/res/drawable")

    available_art = {
        os.path.splitext(f)[0]
        for f in os.listdir(drawable_dir)
        if f.startswith("art_") and f.endswith(".webp")
    }

    total_ex = 0
    all_text = ""
    errors = []

    for stage in range(1, 6):
        path = os.path.join(repo_dir, f"Bab{bab_num}Stage{stage}Data.kt")
        if not os.path.exists(path):
            errors.append(f"Missing {path}")
            continue
        with open(path, "r", encoding="utf-8") as f:
            text = f.read()
        all_text += "\n" + text

        low = text.lower()
        for bad in FORBIDDEN_RULE15:
            if bad in low:
                errors.append(f"Rule 15 violation in Stage {stage}: '{bad}'")

        for bad in FORBIDDEN_RULE13:
            if f"R.drawable.{bad}" in text:
                errors.append(f"Rule 13 forbidden placeholder in Stage {stage}: {bad}")

        blocks = re.split(r"\bExercise\(", text)[1:]
        if len(blocks) != 20:
            errors.append(f"Stage {stage}: expected 20 exercises, got {len(blocks)}")
        total_ex += len(blocks)

        for part_idx, part_blocks in enumerate([blocks[:10], blocks[10:]], 1):
            tiers = [pedagogical_tier(b) for b in part_blocks]
            if tiers != sorted(tiers):
                errors.append(f"Rule 20 ordering violation in Stage {stage} Part {part_idx}: {tiers}")

        for idx, blk in enumerate(blocks, 1):
            id_m = re.search(r'id\s*=\s*"([^"]+)"', blk)
            ex_id = id_m.group(1) if id_m else f"s{stage}_#{idx}"

            if '"Apa yang Anda dengar?"' in blk and "illustrationRes = 0" not in blk:
                errors.append(f"Rule 10 violation in {ex_id}: missing illustrationRes = 0")

            if "ExerciseType.PICTURE_CHOICE" in blk:
                opts = re.findall(r'PictureOption\("[^"]+",\s*"[^"]+",\s*"([^"]*)",\s*R\.drawable\.([a-zA-Z0-9_]+)', blk)
                if len(opts) != 4:
                    errors.append(f"{ex_id}: expected 4 PictureOptions, got {len(opts)}")
                drawables = []
                for emoji, drw in opts:
                    if emoji != "":
                        errors.append(f"Rule 13 non-empty emoji in {ex_id}: '{emoji}'")
                    if not drw.startswith("art_") or drw not in available_art:
                        errors.append(f"Rule 14 invalid/non-art drawable in {ex_id}: {drw}")
                    drawables.append(drw)
                if len(drawables) != len(set(drawables)):
                    errors.append(f"Rule 8 duplicate iconRes in {ex_id}: {drawables}")

            hm = re.search(r'targetHanzi\s*=\s*"([^"]+)"', blk)
            pm = re.search(r'targetPinyin\s*=\s*"([^"]+)"', blk)
            if hm and pm and ("ExerciseType.SENTENCE_BUILDER" in blk or "ExerciseType.SENTENCE_CHOICE" in blk):
                ht = [t for t in hm.group(1).split() if t.strip()]
                pt = [t for t in pm.group(1).split() if t.strip()]
                if len(ht) != len(pt):
                    errors.append(f"Rule 16 token mismatch in {ex_id}: {len(ht)} vs {len(pt)}")

    for w in official_20_words:
        if w not in all_text:
            errors.append(f"Missing official Bab {bab_num} vocabulary: {w}")

    reg_path = os.path.join(repo_dir, registry_file)
    with open(reg_path, "r", encoding="utf-8") as f:
        reg_text = f.read()
    m = re.search(rf'id\s*=\s*"unit_{bab_num}".*?\n        \)', reg_text, re.S)
    if not m:
        errors.append(f"unit_{bab_num} not registered in {registry_file}")
    else:
        u_blk = m.group(0)
        nodes = re.findall(r"PathNode\(", u_blk)
        if len(nodes) != 7:
            errors.append(f"Rule 19 violation in unit_{bab_num}: expected 7 PathNodes, got {len(nodes)}")
        if "REST_AREA" in u_blk:
            errors.append(f"Rule 19 violation in unit_{bab_num}: REST_AREA found")

    if errors:
        print(f"BAB {bab_num} CONTRACT CHECK FAILED:")
        for e in errors:
            print("  -", e)
        sys.exit(1)

    print(f"Contract check PASSED! Total Bab {bab_num} exercises validated: {total_ex} (expected 100)")
    print("Rule 8, 10, 13, 14 (100% art_*.webp), 15 (CLEAN), 16 (1:1 symmetry), 19 (7 PathNodes, 0 REST_AREA), 20 (Pedagogical Order): ALL PASSED!")
