#!/usr/bin/env python3
"""
Deterministically shuffles `pictureOptions = listOf(...)` in all PICTURE_CHOICE
exercises across Bab*Stage*Data.kt and Stage*Data.kt so that `isCorrect = true`
is evenly distributed across indices 0..N-1 instead of always being at index 0.

Guarantees:
- 100% multiset preservation (exact same PictureOption(...) items, only reordered)
- Deterministic seed derived from `exercise.id` via SHA-256
- Supports both single-line and multi-line PictureOption(...) entries
- Strict syntax & integrity verification before writing
"""

import glob
import hashlib
import os
import random
import re
import sys
from collections import Counter

REPO_DIR = "app/src/main/java/com/example/chineselearning/data/repository"


def split_top_level_calls(body: str):
    """
    Split `pictureOptions = listOf( ... )` body into individual PictureOption(...)
    item strings (stripped of leading/trailing whitespace and trailing comma),
    preserving exact internal text.
    """
    items = []
    i = 0
    n = len(body)
    while i < n:
        # Skip whitespace and commas
        while i < n and body[i] in " \t\r\n,":
            i += 1
        if i >= n:
            break
        # Find balanced parentheses for this item
        start = i
        depth = 0
        in_str = False
        escape = False
        while i < n:
            ch = body[i]
            if in_str:
                if escape:
                    escape = False
                elif ch == "\\":
                    escape = True
                elif ch == '"':
                    in_str = False
            else:
                if ch == '"':
                    in_str = True
                elif ch == "(":
                    depth += 1
                elif ch == ")":
                    depth -= 1
                    if depth == 0:
                        i += 1
                        break
            i += 1
        item = body[start:i].strip()
        if item:
            items.append(item)
    return items


def find_matching_paren(text: str, open_idx: int) -> int:
    """Return index of the matching ')' for '(' at open_idx, or -1."""
    depth = 0
    in_str = False
    escape = False
    n = len(text)
    for i in range(open_idx, n):
        ch = text[i]
        if in_str:
            if escape:
                escape = False
            elif ch == "\\":
                escape = True
            elif ch == '"':
                in_str = False
        else:
            if ch == '"':
                in_str = True
            elif ch == "(":
                depth += 1
            elif ch == ")":
                depth -= 1
                if depth == 0:
                    return i
    return -1


def deterministic_shuffle(items, exercise_id: str):
    seed_bytes = hashlib.sha256(exercise_id.encode("utf-8")).digest()
    seed_int = int.from_bytes(seed_bytes[:8], "big")
    rng = random.Random(seed_int)
    # Sort canonically first so shuffling is 100% idempotent regardless of current order
    out = sorted(items)
    rng.shuffle(out)
    return out


def process_file(path: str, stats: dict) -> bool:
    with open(path, "r", encoding="utf-8") as f:
        content = f.read()

    if "pictureOptions = listOf(" not in content:
        return False

    # Find all occurrences of `pictureOptions = listOf(`
    pattern = re.compile(r"([ \t]*)pictureOptions\s*=\s*listOf\(")
    id_pattern = re.compile(r'\bid\s*=\s*"([^"]+)"')

    out_parts = []
    last_end = 0
    changed = False

    for m in pattern.finditer(content):
        open_paren = m.end() - 1
        close_paren = find_matching_paren(content, open_paren)
        if close_paren == -1:
            raise RuntimeError(f"Unmatched paren in {path} at offset {open_paren}")

        # Find the nearest preceding `id = "..."` before this pictureOptions
        preceding = content[max(0, m.start() - 1500):m.start()]
        id_matches = list(id_pattern.finditer(preceding))
        if not id_matches:
            raise RuntimeError(f"Could not find exercise id before pictureOptions in {path}")
        ex_id = id_matches[-1].group(1)

        body = content[open_paren + 1:close_paren]
        items = split_top_level_calls(body)

        if len(items) <= 1:
            continue

        # Verify all items are PictureOption(...)
        for it in items:
            if not it.startswith("PictureOption(") or not it.endswith(")"):
                raise RuntimeError(f"Unexpected item in {path} ({ex_id}): {it[:60]}")

        shuffled = deterministic_shuffle(items, ex_id)

        # Strict multiset preservation check
        if sorted(shuffled) != sorted(items):
            raise RuntimeError(f"Multiset mismatch in {path} ({ex_id})")

        # Record stats
        stats["total_exercises"] += 1
        correct_indices = [
            idx for idx, it in enumerate(shuffled)
            if re.search(r"(?:isCorrect\s*=\s*true|,\s*true\s*\)$)", it)
        ]
        if len(correct_indices) == 1:
            stats["correct_pos"][correct_indices[0]] += 1
        else:
            stats["non_single_correct"] += 1

        if shuffled != items:
            changed = True

        # Determine indentation
        base_indent = m.group(1)
        item_indent = base_indent + "    "
        new_block = (
            f"{base_indent}pictureOptions = listOf(\n"
            + ",\n".join(f"{item_indent}{it}" for it in shuffled)
            + f"\n{base_indent})"
        )

        out_parts.append(content[last_end:m.start()])
        out_parts.append(new_block)
        last_end = close_paren + 1

    if not out_parts:
        return False

    out_parts.append(content[last_end:])
    new_content = "".join(out_parts)

    # Anti-corruption sanity check
    if "))))" in new_content or "false))" in new_content or "true))" in new_content:
        raise RuntimeError(f"Syntax anomaly detected in {path}")

    if new_content != content:
        with open(path, "w", encoding="utf-8", newline="") as f:
            f.write(new_content)
        return True
    return False


def main():
    files = sorted(glob.glob(os.path.join(REPO_DIR, "*Data.kt")))
    stats = {
        "files_scanned": 0,
        "files_modified": 0,
        "total_exercises": 0,
        "non_single_correct": 0,
        "correct_pos": Counter(),
    }

    for path in files:
        stats["files_scanned"] += 1
        if process_file(path, stats):
            stats["files_modified"] += 1

    total = stats["total_exercises"]
    print(f"Files scanned:      {stats['files_scanned']}")
    print(f"Files modified:     {stats['files_modified']}")
    print(f"PICTURE_CHOICE:     {total}")
    print(f"Non-single correct: {stats['non_single_correct']}")
    print("Correct index distribution:")
    for idx in sorted(stats["correct_pos"].keys()):
        cnt = stats["correct_pos"][idx]
        pct = (cnt / total * 100.0) if total else 0.0
        print(f"  index {idx}: {cnt:5d} ({pct:5.2f}%)")


if __name__ == "__main__":
    main()
