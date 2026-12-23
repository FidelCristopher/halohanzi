#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Contract Validator for New HSK 5 Bab 106 (Rules 1-19)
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
    "哎", "哎呀", "唉", "采取",
    "登", "哈", "缓慢", "纪念日",
    "今日", "近日", "酒吧", "难以",
    "哦", "绕", "日历", "时常",
    "谈话", "喂", "呀", "语气",
]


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
        path = os.path.join(REPO_DIR, f"Bab106Stage{stage}Data.kt")
        if not os.path.exists(path):
            errors.append(f"Missing {path}")
            continue
        with open(path, "r", encoding="utf-8") as f:
            text = f.read()
        all_text += "\n" + text

        # Rule 15 check
        low = text.lower()
        for bad in FORBIDDEN_RULE15:
            if bad in low:
                errors.append(f"Rule 15 violation in Stage {stage}: '{bad}'")

        # Rule 13 forbidden placeholders
        for bad in FORBIDDEN_RULE13:
            if f"R.drawable.{bad}" in text:
                errors.append(f"Rule 13 forbidden placeholder in Stage {stage}: {bad}")

        blocks = re.split(r"\bExercise\(", text)[1:]
        if len(blocks) != 20:
            errors.append(f"Stage {stage}: expected 20 exercises, got {len(blocks)}")
        total_ex += len(blocks)

        for idx, blk in enumerate(blocks, 1):
            id_m = re.search(r'id\s*=\s*"([^"]+)"', blk)
            ex_id = id_m.group(1) if id_m else f"s{stage}_#{idx}"

            # Rule 10: Listening must have illustrationRes = 0
            if '"Apa yang Anda dengar?"' in blk and "illustrationRes = 0" not in blk:
                errors.append(f"Rule 10 violation in {ex_id}: missing illustrationRes = 0")

            # Rule 8, 13, 14: PICTURE_CHOICE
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

            # Rule 16: 1-to-1 token symmetry
            hm = re.search(r'targetHanzi\s*=\s*"([^"]+)"', blk)
            pm = re.search(r'targetPinyin\s*=\s*"([^"]+)"', blk)
            if hm and pm and ("ExerciseType.SENTENCE_BUILDER" in blk or "ExerciseType.SENTENCE_CHOICE" in blk):
                ht = [t for t in hm.group(1).split() if t.strip()]
                pt = [t for t in pm.group(1).split() if t.strip()]
                if len(ht) != len(pt):
                    errors.append(f"Rule 16 token mismatch in {ex_id}: {len(ht)} vs {len(pt)}")

            # MatchPair translation length guard (<= 28 chars)
            for m_tr in re.findall(r'MatchPairItem\("[^"]+",\s*"[^"]+",\s*"[^"]+",\s*"([^"]+)"\)', blk):
                if len(m_tr) > 28:
                    errors.append(f"MatchPair translation too long ({len(m_tr)} chars) in {ex_id}: '{m_tr}'")

    # Verify all 20 official words appear in Bab 106 data
    for w in OFFICIAL_20_WORDS:
        if f'"{w}"' not in all_text:
            errors.append(f"Official Bab 106 word missing from exercises: '{w}'")

    # Verify Hsk5UnitsDataPart1.kt registration & Rule 19 (7 nodes, no REST_AREA)
    part1_path = os.path.join(REPO_DIR, "Hsk5UnitsDataPart1.kt")
    with open(part1_path, "r", encoding="utf-8") as f:
        p1_text = f.read()
    if 'id = "unit_106"' not in p1_text:
        errors.append("unit_106 not registered in Hsk5UnitsDataPart1.kt")
    if "NodeIconType.REST_AREA" in p1_text:
        errors.append("Rule 19 violation: NodeIconType.REST_AREA found in Hsk5UnitsDataPart1.kt")
    u106_nodes = re.findall(r'PathNode\("u106_n\d+"', p1_text)
    if len(u106_nodes) != 7:
        errors.append(f"Rule 19 violation: expected 7 PathNodes for unit_106, got {len(u106_nodes)}")

    if errors:
        print("CONTRACT CHECK FAILED:")
        for e in errors:
            print("  -", e)
        sys.exit(1)

    print(f"Contract check PASSED! Total Bab 106 exercises validated: {total_ex} (expected 100)")
    print("Rule 8, 10, 13, 14 (100% art_*.webp), 15 (CLEAN), 16 (1:1 symmetry), 19 (7 PathNodes, 0 REST_AREA): ALL PASSED!")


if __name__ == "__main__":
    main()
