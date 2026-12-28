#!/usr/bin/env python3
"""Deterministically shuffle wordChips (SENTENCE_BUILDER) & options (FILL_BLANK) across Bab start..end."""
import glob
import os
import random
import re
import sys

PROJECT_ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
REPO_DIR = os.path.join(PROJECT_ROOT, "app/src/main/java/com/example/chineselearning/data/repository")


def parse_kotlin_string_list(list_body: str):
    """Extract quoted string literals from a Kotlin listOf(...) body."""
    return re.findall(r'"((?:\\.|[^"\\])*)"', list_body)


def format_kotlin_string_list(items):
    return ", ".join(f'"{x}"' for x in items)


def chip_hanzi(chip: str) -> str:
    return chip.split(":", 1)[0].strip()


def is_answer_order(chips, correct_answer: str) -> bool:
    if not chips:
        return False
    ans_tokens = [t.strip() for t in correct_answer.split(",") if t.strip()]
    chip_tokens = [chip_hanzi(c) for c in chips]
    if chip_tokens == ans_tokens:
        return True
    if "".join(chip_tokens) == "".join(ans_tokens):
        return True
    return False


def deterministic_non_identity_shuffle(items, seed_str: str, forbidden_check=None):
    """Shuffle items deterministically; guarantee result fails forbidden_check if possible."""
    if len(items) <= 1 or len(set(items)) <= 1:
        return list(items)
    rng = random.Random(seed_str)
    shuffled = list(items)
    for _ in range(12):
        rng.shuffle(shuffled)
        if shuffled != items and (forbidden_check is None or not forbidden_check(shuffled)):
            return shuffled
    # Fallback deterministic rotation
    for shift in range(1, len(items)):
        cand = items[shift:] + items[:shift]
        if cand != items and (forbidden_check is None or not forbidden_check(cand)):
            return cand
    return shuffled


def process_file(fpath: str):
    txt = open(fpath, encoding="utf-8").read()
    sb_count = 0
    fb_count = 0

    # Match each Exercise(...) block safely
    ex_pattern = re.compile(
        r'(Exercise\(\s*id\s*=\s*"([^"]+)",\s*type\s*=\s*ExerciseType\.(SENTENCE_BUILDER|FILL_BLANK),.*?\n\s*\))',
        re.DOTALL
    )

    def repl_exercise(m):
        nonlocal sb_count, fb_count
        block, ex_id, ex_type = m.groups()
        m_ans = re.search(r'correctAnswer\s*=\s*"((?:\\.|[^"\\])*)"', block)
        correct_ans = m_ans.group(1) if m_ans else ""

        if ex_type == "SENTENCE_BUILDER":
            m_chips = re.search(r'(wordChips\s*=\s*listOf\()([^\)]*)(\))', block)
            if not m_chips:
                return block
            chips = parse_kotlin_string_list(m_chips.group(2))
            if len(chips) <= 1 or len(set(chip_hanzi(c) for c in chips)) <= 1:
                return block
            new_chips = deterministic_non_identity_shuffle(
                chips,
                f"sb:{ex_id}",
                forbidden_check=lambda cand: is_answer_order(cand, correct_ans)
            )
            if new_chips != chips:
                sb_count += 1
                new_list_str = m_chips.group(1) + format_kotlin_string_list(new_chips) + m_chips.group(3)
                block = block[:m_chips.start()] + new_list_str + block[m_chips.end():]
            return block

        elif ex_type == "FILL_BLANK":
            m_opts = re.search(r'(options\s*=\s*listOf\()([^\)]*)(\))', block)
            if not m_opts:
                return block
            opts = parse_kotlin_string_list(m_opts.group(2))
            if len(opts) <= 1 or len(set(opts)) <= 1:
                return block
            new_opts = deterministic_non_identity_shuffle(opts, f"fb:{ex_id}")
            if new_opts != opts:
                fb_count += 1
                new_list_str = m_opts.group(1) + format_kotlin_string_list(new_opts) + m_opts.group(3)
                block = block[:m_opts.start()] + new_list_str + block[m_opts.end():]
            return block

        return block

    new_txt = ex_pattern.sub(repl_exercise, txt)
    changed = new_txt != txt
    if changed:
        with open(fpath, "w", encoding="utf-8") as f:
            f.write(new_txt)
    return changed, sb_count, fb_count


def main():
    start_bab = int(sys.argv[1]) if len(sys.argv) >= 3 else 138
    end_bab = int(sys.argv[2]) if len(sys.argv) >= 3 else 275

    total_files = 0
    changed_files = 0
    total_sb = 0
    total_fb = 0

    for bab in range(start_bab, end_bab + 1):
        for fpath in sorted(glob.glob(os.path.join(REPO_DIR, f"Bab{bab}Stage*Data.kt"))):
            total_files += 1
            ch, sb, fb = process_file(fpath)
            if ch:
                changed_files += 1
            total_sb += sb
            total_fb += fb

    print(f"Shuffled Bab {start_bab}-{end_bab}: {changed_files}/{total_files} files updated, {total_sb} SENTENCE_BUILDER + {total_fb} FILL_BLANK shuffled.")


if __name__ == "__main__":
    main()
