#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Contract Validator for New HSK 5 Bab 115 (Rules 1-20)
"""

import os
import re
import sys

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
PROJECT_ROOT = os.path.dirname(BASE_DIR)
REPO_DIR = os.path.join(PROJECT_ROOT, "app/src/main/java/com/example/chineselearning/data/repository")
DRAWABLE_DIR = os.path.join(PROJECT_ROOT, "app/src/main/res/drawable")

FORBIDDEN_RULE13 = ["ic_target", "ic_crown", "ic_book", "ic_cap", "ic_coin"]
FORBIDDEN_RULE15 = ["hellochinese", "duolingo", "superchinese", "chineseskill", "lingodeer"]
OFFICIAL_20_WORDS = [
    "叉子", "长度", "橙子", "风格",
    "橘子", "宽度", "铃", "男子",
    "扇子", "式", "提交", "替",
    "兔子", "心态", "形象", "鸭子",
    "样式", "止", "竹子", "阻止",
]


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


def main():
    available_art = {
        os.path.splitext(f)[0]
        for f in os.listdir(DRAWABLE_DIR)
        if f.startswith("art_") and f.endswith(".webp")
    }

    total_ex = 0
    all_text = ""
    errors = []

    for stage in range(1, 6):
        path = os.path.join(REPO_DIR, f"Bab115Stage{stage}Data.kt")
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

        # Rule 20 check per Part (10 exercises per part)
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

    for w in OFFICIAL_20_WORDS:
        if w not in all_text:
            errors.append(f"Missing official Bab 115 vocabulary: {w}")

    part1_path = os.path.join(REPO_DIR, "Hsk5UnitsDataPart1.kt")
    with open(part1_path, "r", encoding="utf-8") as f:
        part1_text = f.read()
    m = re.search(r'id\s*=\s*"unit_115".*?\n        \)', part1_text, re.S)
    if not m:
        errors.append("unit_115 not registered in Hsk5UnitsDataPart1.kt")
    else:
        u115 = m.group(0)
        nodes = re.findall(r"PathNode\(", u115)
        if len(nodes) != 7:
            errors.append(f"Rule 19 violation in unit_115: expected 7 PathNodes, got {len(nodes)}")
        if "REST_AREA" in u115:
            errors.append("Rule 19 violation in unit_115: REST_AREA found")

    if errors:
        print("CONTRACT CHECK FAILED:")
        for e in errors:
            print("  -", e)
        sys.exit(1)

    print(f"Contract check PASSED! Total Bab 115 exercises validated: {total_ex} (expected 100)")
    print("Rule 8, 10, 13, 14 (100% art_*.webp), 15 (CLEAN), 16 (1:1 symmetry), 19 (7 PathNodes, 0 REST_AREA), 20 (Pedagogical Order): ALL PASSED!")


if __name__ == "__main__":
    main()
