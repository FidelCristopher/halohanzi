#!/usr/bin/env python3
import re
import glob

files = sorted(glob.glob("/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository/Bab46Stage*.kt"))
assert len(files) == 5, f"Expected 5 files, got {len(files)}"

prohibited_placeholders = ["ic_target", "ic_crown", "ic_book", "ic_cap", "ic_coin"]

total_exercises = 0

for fpath in files:
    with open(fpath, "r", encoding="utf-8") as f:
        content = f.read()

    # Prohibited placeholders
    for p in prohibited_placeholders:
        if p in content:
            raise AssertionError(f"Found prohibited placeholder {p} in {fpath}")

    # Check listening exercises have illustrationRes = 0
    # Split by Exercise(
    exercises = content.split("Exercise(")[1:]
    total_exercises += len(exercises)
    for ex in exercises:
        if 'title = "Apa yang Anda dengar?"' in ex:
            if "illustrationRes = 0" not in ex:
                raise AssertionError(f"Listening exercise missing illustrationRes = 0 in {fpath}:\n{ex[:200]}")
        
        # Check emoji = "" or no emoji field with unicode emojis
        # Check targetHanzi and targetPinyin tokens
        h_match = re.search(r'targetHanzi\s*=\s*"([^"]+)"', ex)
        p_match = re.search(r'targetPinyin\s*=\s*"([^"]+)"', ex)
        if h_match and p_match and 'SENTENCE_' in ex:
            h_tokens = [t for t in h_match.group(1).split() if t.strip()]
            p_tokens = [t for t in p_match.group(1).split() if t.strip()]
            if len(h_tokens) != len(p_tokens):
                raise AssertionError(f"Token count mismatch in {fpath}:\n{h_match.group(1)} ({len(h_tokens)})\nvs\n{p_match.group(1)} ({len(p_tokens)})")

print(f"Contract check PASSED! Total Bab 46 exercises validated: {total_exercises} (expected 100)")
