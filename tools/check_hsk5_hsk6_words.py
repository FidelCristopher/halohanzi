#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Automated Validator for HaloHanzi New HSK 5 & New HSK 6 Master Curriculum Blueprint
Verifies:
  1. 100% coverage of all 1,600 official entries in app/src/main/assets/hsk/new_hsk_5.json (Bab 106 - Bab 185, 80 chapters x 20 words)
  2. 100% coverage of all 1,800 official entries in app/src/main/assets/hsk/new_hsk_6.json (Bab 186 - Bab 275, 90 chapters x 20 words)
  3. Zero unintended duplicates, zero missing entries, clean homograph disambiguation
  4. Markdown blueprint (docs/HSK5_HSK6_CURRICULUM_BLUEPRINT.md) contains all 170 unit rows and every mapped word
  5. Rule 15 compliance (zero competitor/reference app names)
"""

import json
import os
import re
import sys

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
PROJECT_ROOT = os.path.dirname(BASE_DIR)

HSK5_JSON = os.path.join(PROJECT_ROOT, "app/src/main/assets/hsk/new_hsk_5.json")
HSK6_JSON = os.path.join(PROJECT_ROOT, "app/src/main/assets/hsk/new_hsk_6.json")
DATA_JSON = os.path.join(BASE_DIR, "hsk5_hsk6_blueprint_data.json")
DOC_PATH = os.path.join(PROJECT_ROOT, "docs/HSK5_HSK6_CURRICULUM_BLUEPRINT.md")

sys.path.insert(0, BASE_DIR)
from build_hsk5_hsk6_blueprint import HSK5_OVERRIDES, HSK6_OVERRIDES

FORBIDDEN_RULE15 = [
    "hellochinese",
    "duolingo",
    "superchinese",
    "chineseskill",
    "lingodeer",
    "pleco",
]


def load_official_keys(path, overrides):
    with open(path, "r", encoding="utf-8") as f:
        raw = json.load(f)
    keys = set()
    for item in raw:
        wid = item["id"]
        hz = item["hanzi"].strip()
        py = overrides[wid][0] if wid in overrides else item["pinyin"].strip()
        keys.add((wid, hz, py))
    return raw, keys


def verify_level(level_name, expected_count, start_bab, end_bab, raw_path, overrides, chapters_data, md_rows):
    raw, official_keys = load_official_keys(raw_path, overrides)
    assert len(raw) == expected_count, f"{level_name}: expected {expected_count} raw entries, got {len(raw)}"
    assert len(official_keys) == expected_count, f"{level_name}: expected {expected_count} unique (id, hanzi, pinyin) keys"

    expected_chaps = end_bab - start_bab + 1
    assert len(chapters_data) == expected_chaps, f"{level_name}: expected {expected_chaps} chapters, got {len(chapters_data)}"

    nums = [c["num"] for c in chapters_data]
    assert nums == list(range(start_bab, end_bab + 1)), f"{level_name}: non-sequential chapter numbers"

    mapped_keys = []
    for c in chapters_data:
        num = c["num"]
        unit_id = c["unit_id"]
        assert unit_id == f"unit_{num}", f"{level_name}: bad unit_id {unit_id}"
        assert c["title_id"].strip() and c["title_zh"].strip() and c["theme"].strip(), f"{level_name} Bab {num}: empty metadata"
        words = c["words"]
        assert len(words) == 20, f"{level_name} Bab {num}: expected 20 words, got {len(words)}"

        # Verify markdown row presence and word presence
        assert unit_id in md_rows, f"{level_name}: {unit_id} missing from Markdown blueprint!"
        row_text = md_rows[unit_id]

        for w in words:
            assert w["hanzi"] and w["pinyin"] and w["meaning"], f"{level_name} Bab {num}: incomplete word {w}"
            mapped_keys.append((w["id"], w["hanzi"], w["pinyin"]))
            assert w["hanzi"] in row_text and w["pinyin"] in row_text, (
                f"{level_name} {unit_id}: word {w['hanzi']} ({w['pinyin']}) missing from Markdown row!"
            )

    assert len(mapped_keys) == expected_count, f"{level_name}: total mapped words {len(mapped_keys)} != {expected_count}"
    mapped_set = set(mapped_keys)
    assert len(mapped_set) == expected_count, (
        f"{level_name}: duplicate entries detected! Unique={len(mapped_set)} vs {expected_count}"
    )

    missing = official_keys - mapped_set
    extra = mapped_set - official_keys
    assert not missing, f"{level_name}: missing official entries: {list(missing)[:10]}"
    assert not extra, f"{level_name}: extra unknown entries: {list(extra)[:10]}"

    print(
        f"[+] {level_name} PASSED: {expected_chaps} chapters (Bab {start_bab}..{end_bab}), "
        f"{len(mapped_set)}/{expected_count} official entries mapped 100% (0 duplicates, 0 missing)."
    )


def main():
    print("=" * 72)
    print("  HALOHANZI NEW HSK 5 & NEW HSK 6 BLUEPRINT AUTOMATED VALIDATOR")
    print("=" * 72)

    assert os.path.exists(DATA_JSON), f"Missing {DATA_JSON}"
    assert os.path.exists(DOC_PATH), f"Missing {DOC_PATH}"

    with open(DATA_JSON, "r", encoding="utf-8") as f:
        data = json.load(f)
    with open(DOC_PATH, "r", encoding="utf-8") as f:
        md_text = f.read()

    # Extract Markdown chapter table rows keyed by unit_xxx
    md_rows = {}
    for line in md_text.splitlines():
        m = re.match(r"^\|\s*\*\*Bab\s+(\d+)\*\*\s*\(`(unit_\d+)`\)", line.strip())
        if m:
            uid = m.group(2)
            assert uid not in md_rows, f"Duplicate Markdown row for {uid}!"
            md_rows[uid] = line

    print(f"[*] Parsed {len(md_rows)} unit rows from docs/HSK5_HSK6_CURRICULUM_BLUEPRINT.md")
    assert len(md_rows) == 170, f"Expected 170 unit rows (unit_106..unit_275), got {len(md_rows)}"

    # Verify HSK 5 (80 chapters, 1600 words)
    verify_level(
        "NEW HSK 5", 1600, 106, 185, HSK5_JSON, HSK5_OVERRIDES, data["hsk5_chapters"], md_rows
    )

    # Verify HSK 6 (90 chapters, 1800 words)
    verify_level(
        "NEW HSK 6", 1800, 186, 275, HSK6_JSON, HSK6_OVERRIDES, data["hsk6_chapters"], md_rows
    )

    # Rule 15 check on blueprint markdown & data JSON
    lower_md = md_text.lower()
    lower_json = json.dumps(data, ensure_ascii=False).lower()
    for term in FORBIDDEN_RULE15:
        assert term not in lower_md, f"Rule 15 VIOLATION in Markdown: found '{term}'"
        assert term not in lower_json, f"Rule 15 VIOLATION in JSON data: found '{term}'"
    print("[+] Rule 15 Compliance PASSED: 0 competitor/reference names found.")

    print("=" * 72)
    print("  ALL CHECKS PASSED 100%! (3,400/3,400 HSK 5 & 6 words · 170 Chapters)")
    print("=" * 72)


if __name__ == "__main__":
    main()
