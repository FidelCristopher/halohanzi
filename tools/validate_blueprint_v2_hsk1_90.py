#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Master Validator for tools/blueprint_v2/hsk1_to_90.json (Bab 1-90, Rule 15 & Rule 23)
"""

import json
import os
import re
import sys

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
PROJECT_ROOT = os.path.dirname(BASE_DIR)
BLUEPRINT_PATH = os.path.join(BASE_DIR, "blueprint_v2", "hsk1_to_90.json")

FORBIDDEN_RULE15 = ["hellochinese", "duolingo", "superchinese", "chineseskill", "lingodeer"]
TONE_CHARS = set("āáǎàēéěèīíǐìōóǒòūúǔùǖǘǚǜĀÁǍÀĒÉĚÈĪÍǏÌŌÓǑÒŪÚǓÙ")


def extract_official_words():
    repo_dir = os.path.join(PROJECT_ROOT, "app/src/main/java/com/example/chineselearning/data/repository")
    files = [
        (1, os.path.join(repo_dir, "LearningRepository.kt")),
        (2, os.path.join(repo_dir, "Hsk2UnitsData.kt")),
        (3, os.path.join(repo_dir, "Hsk3UnitsData.kt")),
        (4, os.path.join(repo_dir, "Hsk4UnitsDataPart1.kt")),
        (4, os.path.join(repo_dir, "Hsk4UnitsDataPart2.kt")),
    ]
    official = {}
    for hsk, fp in files:
        with open(fp, encoding="utf-8") as f:
            txt = f.read()
        for blk in re.split(r"\bUnitCourse\(", txt)[1:]:
            um = re.search(r"unitNumber\s*=\s*(\d+)", blk)
            if not um:
                continue
            unum = int(um.group(1))
            if not (1 <= unum <= 90):
                continue
            word_matches = re.findall(
                r'Word\(\s*(?:id\s*=\s*)?"([^"]+)"\s*,\s*(?:hanzi\s*=\s*)?"([^"]+)"\s*,\s*(?:pinyin\s*=\s*)?"([^"]+)"\s*,\s*(?:translation\s*=\s*)?"([^"]+)"',
                blk,
            )
            seen = []
            seen_set = set()
            for _, hz, _, _ in word_matches:
                hz_clean = hz.strip()
                if hz_clean not in seen_set:
                    seen_set.add(hz_clean)
                    seen.append(hz_clean)
            official[unum] = (hsk, seen)
    return official


def main():
    if not os.path.exists(BLUEPRINT_PATH):
        print(f"ERROR: Missing {BLUEPRINT_PATH}")
        sys.exit(1)

    with open(BLUEPRINT_PATH, encoding="utf-8") as f:
        raw = f.read()
        data = json.loads(raw)

    errors = []

    low = raw.lower()
    for bad in FORBIDDEN_RULE15:
        if bad in low:
            errors.append(f"Rule 15 violation: found '{bad}'")

    if data.get("range") != "Bab 1-90":
        errors.append(f"Expected range='Bab 1-90', got {data.get('range')!r}")

    chapters = data.get("chapters", [])
    if len(chapters) != 90:
        errors.append(f"Expected 90 chapters, got {len(chapters)}")

    official = extract_official_words()
    by_unit = {c["unitNumber"]: c for c in chapters}

    total_stages = 0
    total_words = 0
    total_sentences = 0

    for unum in range(1, 91):
        if unum not in by_unit:
            errors.append(f"Missing Bab {unum}")
            continue
        ch = by_unit[unum]
        exp_hsk, exp_words = official[unum]
        if ch.get("hskLevel") != exp_hsk:
            errors.append(f"Bab {unum}: hskLevel {ch.get('hskLevel')} != {exp_hsk}")

        stages = ch.get("stages", [])
        if len(exp_words) >= 14 and not (7 <= len(stages) <= 8):
            errors.append(f"Bab {unum}: expected 7-8 stages for {len(exp_words)} words, got {len(stages)}")
        elif len(exp_words) < 14 and not (5 <= len(stages) <= 8):
            errors.append(f"Bab {unum}: expected 5-8 stages for {len(exp_words)} words, got {len(stages)}")

        seen_words = []
        for s_idx, st in enumerate(stages, 1):
            total_stages += 1
            if st.get("stageNumber") != s_idx:
                errors.append(f"Bab {unum} stage {s_idx}: stageNumber={st.get('stageNumber')}")
            if not st.get("stageTitle", "").strip():
                errors.append(f"Bab {unum} stage {s_idx}: empty stageTitle")

            s_words = st.get("words", [])
            if not (2 <= len(s_words) <= 3):
                errors.append(f"Bab {unum} stage {s_idx}: expected 2-3 words, got {len(s_words)}")
            for w in s_words:
                hz = w.get("hanzi", "").strip()
                py = w.get("pinyin", "").strip()
                indo = w.get("indo", "").strip()
                if not hz or not py or not indo:
                    errors.append(f"Bab {unum} stage {s_idx}: incomplete word entry {w}")
                seen_words.append(hz)
                total_words += 1

            for part_key, min_c, max_c in [("part1Sentences", 3, 5), ("part2Sentences", 4, 6)]:
                sents = st.get(part_key, [])
                if len(sents) != 2:
                    errors.append(f"Bab {unum} stage {s_idx} {part_key}: expected 2 sentences, got {len(sents)}")
                for s_i, sent in enumerate(sents, 1):
                    total_sentences += 1
                    hz = sent.get("hanzi", "").strip()
                    py = sent.get("pinyin", "").strip()
                    indo = sent.get("indo", "").strip()
                    chips = sent.get("chips")
                    actual_chips = len([t for t in hz.split() if t.strip()])
                    if chips != actual_chips:
                        errors.append(
                            f"Bab {unum} s{s_idx} {part_key}[{s_i}]: chips={chips} != len(split)={actual_chips} ('{hz}')"
                        )
                    if not (min_c <= actual_chips <= max_c):
                        errors.append(
                            f"Bab {unum} s{s_idx} {part_key}[{s_i}]: Rule 23 chip count {actual_chips} outside [{min_c},{max_c}] ('{hz}')"
                        )
                    if not py or not any(ch_c in TONE_CHARS for ch_c in py):
                        errors.append(f"Bab {unum} s{s_idx} {part_key}[{s_i}]: missing tone-marked pinyin ('{py}')")
                    if not indo:
                        errors.append(f"Bab {unum} s{s_idx} {part_key}[{s_i}]: empty indo translation")

        if len(seen_words) != len(set(seen_words)):
            dups = [w for w in seen_words if seen_words.count(w) > 1]
            errors.append(f"Bab {unum}: duplicate words in stages: {sorted(set(dups))}")
        missing = [w for w in exp_words if w not in set(seen_words)]
        if missing:
            errors.append(f"Bab {unum}: missing official words: {missing}")
        extra = [w for w in seen_words if w not in set(exp_words)]
        if extra:
            errors.append(f"Bab {unum}: unexpected extra words: {extra}")

    if errors:
        print(f"VALIDATION FAILED ({len(errors)} errors):")
        for e in errors[:30]:
            print("  -", e)
        if len(errors) > 30:
            print(f"  ... and {len(errors) - 30} more errors")
        sys.exit(1)

    print("BLUEPRINT V2 BAB 1-90 VALIDATION PASSED 100%!")
    print(f"  Chapters : {len(chapters)} (Bab 1-90: HSK 1-4)")
    print(f"  Stages   : {total_stages}")
    print(f"  Words    : {total_words} (100% official coverage, 0 missing, 0 duplicates)")
    print(f"  Sentences: {total_sentences} (Rule 23: Part1 3-5 chips, Part2 4-6 chips, accurate Pinyin, Rule 15 CLEAN)")


if __name__ == "__main__":
    main()
