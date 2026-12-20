#!/usr/bin/env python3
import re
import glob

files = sorted(glob.glob("/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository/Bab66Stage*.kt"))
assert len(files) == 5, f"Expected 5 files, got {len(files)}"

prohibited_placeholders = ["ic_target", "ic_crown", "ic_book", "ic_cap", "ic_coin"]
prohibited_refs = ["hellochinese", "duolingo", "soal-kelima.jpeg"]
stray_punct = {"，", "。", "？", "！", ",", ".", "?", "!"}

total_exercises = 0

for fpath in files:
    with open(fpath, "r", encoding="utf-8") as f:
        content = f.read()

    # Rule 13: Prohibited generic placeholders
    for p in prohibited_placeholders:
        if p in content:
            raise AssertionError(f"Rule 13 violation: Found prohibited placeholder {p} in {fpath}")

    # Rule 15: Zero competitor/reference naming
    low = content.lower()
    for r in prohibited_refs:
        if r in low:
            raise AssertionError(f"Rule 15 violation: Found prohibited reference '{r}' in {fpath}")

    exercises = content.split("Exercise(")[1:]
    total_exercises += len(exercises)
    for ex in exercises:
        # Rule 8: Zero duplicate iconRes within one PICTURE_CHOICE exercise
        if "ExerciseType.PICTURE_CHOICE" in ex:
            drawables = re.findall(r"R\.drawable\.([a-zA-Z0-9_]+)", ex)
            if len(drawables) != len(set(drawables)):
                raise AssertionError(f"Rule 8 violation: Duplicate drawable in {fpath}: {drawables}")

        # Rule 10: Listening exercises must have illustrationRes = 0
        if 'title = "Apa yang Anda dengar?"' in ex:
            if "illustrationRes = 0" not in ex:
                raise AssertionError(f"Rule 10 violation: Listening exercise missing illustrationRes = 0 in {fpath}:\n{ex[:200]}")

        # Rule 16: Strict 1:1 Hanzi-Pinyin token symmetry & clean wordChips
        h_match = re.search(r'targetHanzi\s*=\s*"([^"]+)"', ex)
        p_match = re.search(r'targetPinyin\s*=\s*"([^"]+)"', ex)
        if h_match and p_match and "SENTENCE_" in ex:
            h_tokens = [t for t in h_match.group(1).split() if t.strip()]
            p_tokens = [t for t in p_match.group(1).split() if t.strip()]
            if len(h_tokens) != len(p_tokens):
                raise AssertionError(f"Rule 16 violation: Token count mismatch in {fpath}:\n{h_match.group(1)} ({len(h_tokens)})\nvs\n{p_match.group(1)} ({len(p_tokens)})")
            if "ExerciseType.SENTENCE_BUILDER" in ex:
                for t in h_tokens:
                    if t in stray_punct:
                        raise AssertionError(f"Rule 16 violation: Stray punctuation chip '{t}' in {fpath}")

assert total_exercises == 100, f"Expected 100 exercises, got {total_exercises}"
print(f"Contract check PASSED! Total Bab 66 exercises validated: {total_exercises} (expected 100)")
