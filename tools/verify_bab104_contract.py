#!/usr/bin/env python3
import os
import re
import glob

PROJECT_ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
REPO_DIR = os.path.join(PROJECT_ROOT, "app/src/main/java/com/example/chineselearning/data/repository")

files = sorted(glob.glob(os.path.join(REPO_DIR, "Bab104Stage*.kt")))
assert len(files) == 5, f"Expected 5 Bab104Stage files, got {len(files)}"

prohibited_placeholders = ["ic_target", "ic_crown", "ic_book", "ic_cap", "ic_coin"]
prohibited_refs = ["hellochinese", "duolingo", "soal-kelima.jpeg"]

total_exercises = 0

for fpath in files:
    with open(fpath, "r", encoding="utf-8") as f:
        content = f.read()

    lower_content = content.lower()
    for ref in prohibited_refs:
        if ref in lower_content:
            raise AssertionError(f"Rule 15 violation: found '{ref}' in {fpath}")

    for p in prohibited_placeholders:
        if p in content:
            raise AssertionError(f"Rule 13 violation: found prohibited placeholder {p} in {fpath}")

    exercises = content.split("Exercise(")[1:]
    total_exercises += len(exercises)
    for ex in exercises:
        # Rule 10: Listening exercises must have illustrationRes = 0
        if 'title = "Apa yang Anda dengar?"' in ex:
            if "illustrationRes = 0" not in ex:
                raise AssertionError(f"Rule 10 violation: listening exercise missing illustrationRes = 0 in {fpath}:\n{ex[:200]}")

        # Rule 8 & 13/14: PICTURE_CHOICE unique iconRes and empty emoji
        if "ExerciseType.PICTURE_CHOICE" in ex:
            icons = re.findall(r'R\.drawable\.([a-zA-Z0-9_]+)', ex)
            assert len(icons) == 4, f"Expected 4 picture options in {fpath}, got {len(icons)}"
            assert len(set(icons)) == 4, f"Rule 8 violation: duplicate iconRes {icons} in {fpath}"
            emojis = re.findall(r'PictureOption\([^,]+,\s*"[^"]*",\s*"([^"]*)"', ex)
            for em in emojis:
                assert em == "", f"Rule 13/14 violation: non-empty emoji '{em}' in {fpath}"

        # Rule 16: SENTENCE_BUILDER / SENTENCE_CHOICE token symmetry & wordChips
        h_match = re.search(r'targetHanzi\s*=\s*"([^"]+)"', ex)
        p_match = re.search(r'targetPinyin\s*=\s*"([^"]+)"', ex)
        if h_match and p_match and ("ExerciseType.SENTENCE_BUILDER" in ex or "ExerciseType.SENTENCE_CHOICE" in ex):
            h_tokens = [t for t in h_match.group(1).split() if t.strip()]
            p_tokens = [t for t in p_match.group(1).split() if t.strip()]
            if len(h_tokens) != len(p_tokens):
                raise AssertionError(
                    f"Rule 16 token mismatch in {fpath}:\n{h_match.group(1)} ({len(h_tokens)})\nvs\n{p_match.group(1)} ({len(p_tokens)})"
                )

        if "ExerciseType.SENTENCE_BUILDER" in ex:
            chips = re.findall(r'"([^"]+)"', ex.split("wordChips = listOf(")[1].split(")")[0])
            ca_match = re.search(r'correctAnswer\s*=\s*"([^"]+)"', ex)
            expected_words = [w.strip() for w in ca_match.group(1).split(",")]
            chip_hanzi = [c.split(":")[0].strip() for c in chips]
            for c in chips:
                assert ":" in c, f"Rule 16: chip missing ':pinyin' in {fpath}: {c}"
                parts = c.split(":")
                assert len(parts) == 2 and parts[0].strip() and parts[1].strip(), f"Rule 16: malformed chip '{c}' in {fpath}"
            for w in expected_words:
                assert w in chip_hanzi, f"Correct word '{w}' missing from wordChips {chip_hanzi} in {fpath}"

        if "ExerciseType.PINYIN_KEYBOARD" in ex:
            ca = re.search(r'correctAnswer\s*=\s*"([^"]+)"', ex).group(1).strip().lower()
            keys_block = ex.split("keyboardKeys = listOf(")[1].split(")")[0]
            keys = set(re.findall(r'"([^"]+)"', keys_block))
            for ch in ca:
                if ch.isalpha():
                    assert ch in keys, f"Key '{ch}' missing in keyboardKeys {keys} for '{ca}' in {fpath}"

        if "ExerciseType.MATCH_PAIRS" in ex:
            translations = re.findall(r'MatchPairItem\([^,]+,\s*"[^"]*",\s*"[^"]*",\s*"([^"]*)"\)', ex)
            for tr in translations:
                assert len(tr) <= 30, f"MatchPair translation too long ({len(tr)} chars): '{tr}' in {fpath}"

# Also check Hsk4UnitsDataPart2.kt for Rule 15 & Unit 104 presence
part2_path = os.path.join(REPO_DIR, "Hsk4UnitsDataPart2.kt")
assert os.path.exists(part2_path), "Hsk4UnitsDataPart2.kt not found!"
with open(part2_path, "r", encoding="utf-8") as f:
    part2_content = f.read()
for ref in prohibited_refs:
    assert ref not in part2_content.lower(), f"Rule 15 violation in Hsk4UnitsDataPart2.kt: '{ref}'"
assert 'unitNumber = 104' in part2_content, "Unit 104 not registered in Hsk4UnitsDataPart2.kt"

assert total_exercises == 100, f"Expected 100 exercises, got {total_exercises}"
print(f"Bab 104 Contract check PASSED! Total exercises validated: {total_exercises} (expected 100)")
