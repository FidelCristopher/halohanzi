#!/usr/bin/env python3
"""Validator untuk tools/blueprint_v2_hsk4_5.json dan chunk parsialnya."""
import json
import re
import sys

FORBIDDEN_RE = re.compile(r"HelloChinese|Duolingo|soal-kelima", re.IGNORECASE)

def validate_file(target_path: str, src_path: str = "tools/_tmp_src_56_185.json", expected_range=None):
    with open(src_path, encoding="utf-8") as f:
        src_list = json.load(f)
    src_by_num = {c["unitNumber"]: c for c in src_list}

    raw_text = open(target_path, encoding="utf-8").read()
    if FORBIDDEN_RE.search(raw_text):
        raise AssertionError(f"Rule 15 violation found in {target_path}")

    data = json.loads(raw_text)
    chapters = data["chapters"] if isinstance(data, dict) and "chapters" in data else data

    if expected_range:
        start, end = expected_range
        expected_nums = list(range(start, end + 1))
        actual_nums = [c["unitNumber"] for c in chapters]
        if actual_nums != expected_nums:
            missing = sorted(set(expected_nums) - set(actual_nums))
            extra = sorted(set(actual_nums) - set(expected_nums))
            raise AssertionError(f"Chapter mismatch in {target_path}: missing={missing}, extra={extra}, order_ok={actual_nums == sorted(actual_nums)}")

    total_stages = 0
    total_p1 = 0
    total_p2 = 0
    errors = []

    for ch in chapters:
        num = ch["unitNumber"]
        src = src_by_num[num]
        if ch.get("hskLevel") != src["hskLevel"]:
            errors.append(f"Bab {num}: hskLevel {ch.get('hskLevel')} != {src['hskLevel']}")
        if not ch.get("title"):
            errors.append(f"Bab {num}: empty title")

        stages = ch.get("stages", [])
        if not (7 <= len(stages) <= 8):
            errors.append(f"Bab {num}: stage count {len(stages)} not in 7..8")

        seen_words = []
        for idx, st in enumerate(stages, 1):
            total_stages += 1
            if st.get("stageNumber") != idx:
                errors.append(f"Bab {num} S{idx}: stageNumber={st.get('stageNumber')}")
            if not st.get("stageTitle") or not st["stageTitle"].strip():
                errors.append(f"Bab {num} S{idx}: empty stageTitle")
            words = st.get("words", [])
            if not (2 <= len(words) <= 3):
                errors.append(f"Bab {num} S{idx}: word count {len(words)} not in 2..3")
            for w in words:
                for k in ("hanzi", "pinyin", "indo"):
                    if not w.get(k) or not str(w[k]).strip():
                        errors.append(f"Bab {num} S{idx}: word missing {k}: {w}")
                seen_words.append(w["hanzi"])

            for part_key, min_c, max_c in [("part1Sentences", 3, 5), ("part2Sentences", 4, 6)]:
                sents = st.get(part_key, [])
                if len(sents) != 2:
                    errors.append(f"Bab {num} S{idx} {part_key}: count {len(sents)} != 2")
                for si, s in enumerate(sents, 1):
                    if part_key == "part1Sentences":
                        total_p1 += 1
                    else:
                        total_p2 += 1
                    hz = s.get("hanzi", "").strip()
                    py = s.get("pinyin", "").strip()
                    indo = s.get("indo", "").strip()
                    chips = s.get("chips")
                    if not hz or not py or not indo:
                        errors.append(f"Bab {num} S{idx} {part_key}[{si}]: empty field")
                        continue
                    hz_toks = hz.split()
                    py_toks = py.split()
                    if len(hz_toks) != len(py_toks):
                        errors.append(f"Bab {num} S{idx} {part_key}[{si}]: token mismatch hanzi({len(hz_toks)})='{hz}' vs pinyin({len(py_toks)})='{py}'")
                    if chips != len(hz_toks):
                        errors.append(f"Bab {num} S{idx} {part_key}[{si}]: chips={chips} != len(hz_toks)={len(hz_toks)} ('{hz}')")
                    if not (min_c <= len(hz_toks) <= max_c):
                        errors.append(f"Bab {num} S{idx} {part_key}[{si}]: chip count {len(hz_toks)} not in {min_c}..{max_c} ('{hz}')")

        expected_words = [w["hanzi"] for w in src["words"]]
        if sorted(seen_words) != sorted(expected_words):
            missing_w = set(expected_words) - set(seen_words)
            extra_w = set(seen_words) - set(expected_words)
            errors.append(f"Bab {num}: word coverage mismatch! missing={missing_w}, extra={extra_w}, total={len(seen_words)}")

    if errors:
        print(f"FAILED {target_path} with {len(errors)} error(s):")
        for e in errors[:30]:
            print("  -", e)
        sys.exit(1)

    print(f"PASS {target_path}: {len(chapters)} chapters, {total_stages} stages, {total_p1} part1 + {total_p2} part2 sentences, 100% word coverage, Rule 15 & 23 CLEAN!")

if __name__ == "__main__":
    if len(sys.argv) < 2:
        print("Usage: validate_blueprint_v2.py <json_path> [start end]")
        sys.exit(2)
    rng = (int(sys.argv[2]), int(sys.argv[3])) if len(sys.argv) >= 4 else None
    validate_file(sys.argv[1], expected_range=rng)
