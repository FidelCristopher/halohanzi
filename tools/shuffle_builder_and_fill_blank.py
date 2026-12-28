#!/usr/bin/env python3
"""
Deterministically shuffle wordChips (SENTENCE_BUILDER) and options (FILL_BLANK)
in Kotlin data files for Bab 1-137 (+ Stage*Part*Data.kt) with anti-identity guarantee.

Usage:
  python3 tools/shuffle_builder_and_fill_blank.py --apply --start 1 --end 137
"""

import argparse
import glob
import os
import random
import re

REPO_DIR = "app/src/main/java/com/example/chineselearning/data/repository"

STR_LITERAL_RE = re.compile(r'"((?:[^"\\]|\\.)*)"')
NORM_RE = re.compile(r'[\s，。？！、,.?!]+')


def normalize(s: str) -> str:
    return NORM_RE.sub("", s).lower()


def extract_balanced_list(text: str, field_name: str):
    """Find `field_name = listOf(...)` and return (start_idx, end_idx, raw_inner, items)."""
    m = re.search(rf'\b{field_name}\s*=\s*listOf\(', text)
    if not m:
        return None
    open_paren = m.end() - 1
    depth = 0
    in_str = False
    esc = False
    end_paren = -1
    for i in range(open_paren, len(text)):
        ch = text[i]
        if in_str:
            if esc:
                esc = False
            elif ch == '\\':
                esc = True
            elif ch == '"':
                in_str = False
        else:
            if ch == '"':
                in_str = True
            elif ch == '(':
                depth += 1
            elif ch == ')':
                depth -= 1
                if depth == 0:
                    end_paren = i
                    break
    if end_paren == -1:
        return None
    inner = text[open_paren + 1 : end_paren]
    # Only operate on pure string listOf(...)
    items = STR_LITERAL_RE.findall(inner)
    # Verify there are no non-string expressions inside (strip literals, commas, whitespace)
    residual = STR_LITERAL_RE.sub("", inner)
    if re.sub(r'[\s,]+', '', residual) != "":
        return None
    return (open_paren + 1, end_paren, inner, items)


def deterministic_shuffle_chips(items: list[str], correct_answer: str, seed_str: str) -> list[str]:
    if len(items) <= 1 or len(set(items)) <= 1:
        return items
    norm_ans = normalize(correct_answer)

    def matches_ans(seq: list[str]) -> bool:
        return normalize("".join(seq)) == norm_ans

    for attempt in range(20):
        rng = random.Random(f"{seed_str}_sb_{attempt}")
        cand = list(items)
        rng.shuffle(cand)
        if not matches_ans(cand):
            return cand
    rev = list(reversed(items))
    if not matches_ans(rev):
        return rev
    return items[1:] + items[:1]


def deterministic_shuffle_options(items: list[str], correct_answer: str, seed_str: str) -> list[str]:
    if len(items) <= 1 or len(set(items)) <= 1:
        return items
    for attempt in range(20):
        rng = random.Random(f"{seed_str}_fb_{attempt}")
        cand = list(items)
        rng.shuffle(cand)
        if cand != items:
            return cand
    return items[1:] + items[:1]


def process_file(fpath: str, apply: bool) -> dict:
    txt = open(fpath, encoding="utf-8").read()
    # Split by Exercise( keeping delimiter
    parts = re.split(r'(?=\bExercise\()', txt)
    changed = False
    stats = {"sb_total": 0, "sb_fixed": 0, "fb_total": 0, "fb_fixed": 0}

    new_parts = []
    for part in parts:
        if not part.startswith("Exercise("):
            new_parts.append(part)
            continue

        id_m = re.search(r'\bid\s*=\s*"([^"]+)"', part)
        ex_id = id_m.group(1) if id_m else fpath
        ans_m = re.search(r'\bcorrectAnswer\s*=\s*"((?:[^"\\]|\\.)*)"', part)
        correct_ans = ans_m.group(1) if ans_m else ""

        if "ExerciseType.SENTENCE_BUILDER" in part:
            stats["sb_total"] += 1
            res = extract_balanced_list(part, "wordChips")
            if res:
                s_idx, e_idx, inner, items = res
                new_items = deterministic_shuffle_chips(items, correct_ans, ex_id)
                assert sorted(items) == sorted(new_items), f"Multiset mismatch in {ex_id}"
                if new_items != items:
                    new_inner = ", ".join(f'"{x}"' for x in new_items)
                    part = part[:s_idx] + new_inner + part[e_idx:]
                    changed = True
                    stats["sb_fixed"] += 1

        elif "ExerciseType.FILL_BLANK" in part:
            stats["fb_total"] += 1
            res = extract_balanced_list(part, "options")
            if res:
                s_idx, e_idx, inner, items = res
                new_items = deterministic_shuffle_options(items, correct_ans, ex_id)
                assert sorted(items) == sorted(new_items), f"Multiset mismatch in {ex_id}"
                if new_items != items:
                    new_inner = ", ".join(f'"{x}"' for x in new_items)
                    part = part[:s_idx] + new_inner + part[e_idx:]
                    changed = True
                    stats["fb_fixed"] += 1

        new_parts.append(part)

    if changed and apply:
        new_txt = "".join(new_parts)
        with open(fpath, "w", encoding="utf-8") as fw:
            fw.write(new_txt)

    stats["file_modified"] = 1 if changed else 0
    return stats


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--apply", action="store_true")
    parser.add_argument("--start", type=int, default=1)
    parser.add_argument("--end", type=int, default=137)
    parser.add_argument("--include-legacy", action="store_true", default=True)
    args = parser.parse_args()

    files = []
    if args.include_legacy:
        files.extend(sorted(glob.glob(os.path.join(REPO_DIR, "Stage*Part*Data.kt"))))
    for b in range(args.start, args.end + 1):
        files.extend(sorted(glob.glob(os.path.join(REPO_DIR, f"Bab{b}Stage*Data.kt"))))

    totals = {"sb_total": 0, "sb_fixed": 0, "fb_total": 0, "fb_fixed": 0, "file_modified": 0}
    for f in files:
        st = process_file(f, apply=args.apply)
        for k in totals:
            totals[k] += st[k]

    print(
        f"Processed {len(files)} files (Bab {args.start}-{args.end} + Stage*Part*): "
        f"modified={totals['file_modified']}, "
        f"SENTENCE_BUILDER={totals['sb_fixed']}/{totals['sb_total']} shuffled, "
        f"FILL_BLANK={totals['fb_fixed']}/{totals['fb_total']} shuffled"
    )


if __name__ == "__main__":
    main()
