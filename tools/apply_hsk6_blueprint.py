#!/usr/bin/env python3
"""Terapkan tools/blueprint_hsk6.json ke file Kotlin (Bab{N}Stage{S}Data.kt + Hsk6UnitsDataPart1.kt) & validasi Rule 1-22."""
import json
import os
import sys

SCRIPT_DIR = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, SCRIPT_DIR)
import apply_blueprint_v2 as v2

PROJECT_ROOT = os.path.dirname(SCRIPT_DIR)
REPO_DIR = os.path.join(PROJECT_ROOT, "app/src/main/java/com/example/chineselearning/data/repository")
BLUEPRINT_PATH = os.path.join(SCRIPT_DIR, "blueprint_hsk6.json")


def validate_blueprint(chapters):
    errors = []
    for ch in chapters:
        num = ch["unitNumber"]
        stages = ch["stages"]
        if len(stages) < 7:
            errors.append(f"Bab {num}: stages={len(stages)} < 7")
        for st in stages:
            sn = st["stageNumber"]
            for part_name in ("part1Sentences", "part2Sentences"):
                for idx, s in enumerate(st[part_name]):
                    hz_toks = s["hanzi"].strip().split()
                    py_toks = s["pinyin"].strip().split()
                    if len(hz_toks) != len(py_toks):
                        errors.append(
                            f"Bab {num} Stage {sn} {part_name}[{idx}]: hanzi({len(hz_toks)}) != pinyin({len(py_toks)}) | {s['hanzi']} || {s['pinyin']}"
                        )
    if errors:
        print("BLUEPRINT VALIDATION FAILED:")
        for e in errors:
            print("  -", e)
        sys.exit(1)
    print(f"Blueprint HSK 6 validation PASSED ({len(chapters)} chapters, 0 Rule 15/23 token mismatches).")


def build_unit_course_kotlin(ch: dict) -> str:
    num = ch["unitNumber"]
    title = v2.esc(ch["title"])
    subtitle = v2.esc(ch["subtitle"])
    banner = v2.esc(ch["bannerTitle"])
    emoji = v2.esc(ch["emoji"])
    color_hex = ch.get("colorHex", "0xFF4F46E5")
    stages = ch["stages"]

    icon_cycle = ["CAP", "DUMBBELL", "CAP", "DUMBBELL", "CAP", "DUMBBELL", "SHUFFLE", "SHUFFLE"]
    node_lines = []
    for st in stages:
        sn = st["stageNumber"]
        stitle = v2.esc(st["stageTitle"])
        icon = icon_cycle[(sn - 1) % len(icon_cycle)]
        node_lines.append(
            f'                PathNode("u{num}_n{sn}", "{stitle}", Color({color_hex}), NodeIconType.{icon}, isCompleted = false, lessonId = "u{num}_l{sn}")'
        )
    n_story = len(stages) + 1
    n_rev = len(stages) + 2
    node_lines.append(
        f'                PathNode("u{num}_n{n_story}", "Kuis Cerita Bab {num}", Color({color_hex}), NodeIconType.BOOK, isCompleted = false, lessonId = "u{num}_l1")'
    )
    node_lines.append(
        f'                PathNode("u{num}_n{n_rev}", "Review & Checkpoint Bab {num}", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u{num}_l1")'
    )
    nodes_str = ",\n".join(node_lines)

    lesson_blocks = []
    w_counter = 1
    for st in stages:
        sn = st["stageNumber"]
        stitle = v2.esc(st["stageTitle"])
        words = st["words"]
        w_hanzi_list = ", ".join(v2.clean_hanzi_word(w["hanzi"]) for w in words)
        s0 = st["part1Sentences"][0]
        s1 = st["part2Sentences"][0]
        word_entries = []
        for wi, w in enumerate(words):
            hw = v2.clean_hanzi_word(w["hanzi"])
            pw = w["pinyin"].strip()
            iw = w["indo"].strip()
            ex_s = s0 if wi == 0 else s1
            ex_hz = ex_s["hanzi"].replace(" ", "")
            ex_py = ex_s["pinyin"]
            ex_id = ex_s["indo"]
            word_entries.append(
                f'                        Word("w{num}_{w_counter}", "{v2.esc(hw)}", "{v2.esc(pw)}", "{v2.esc(iw)}", "Kosakata", "{v2.esc(ex_hz)}", "{v2.esc(ex_py)}", "{v2.esc(ex_id)}")'
            )
            w_counter += 1
        words_str = ",\n".join(word_entries)
        lesson_blocks.append(f'''                Lesson(
                    id = "u{num}_l{sn}",
                    title = "{stitle}",
                    subtitle = "Kosakata {v2.esc(w_hanzi_list)}",
                    grammarNote = "Latihan percakapan sehari-hari untuk {v2.esc(w_hanzi_list)}.",
                    newWords = listOf(
{words_str}
                    ),
                    exercises = bab{num}Stage{sn}Part1Exercises,
                    exercisesPart1 = bab{num}Stage{sn}Part1Exercises,
                    exercisesPart2 = bab{num}Stage{sn}Part2Exercises
                )''')
    lessons_str = ",\n".join(lesson_blocks)

    return f'''        // BAB {num}: {title}
        UnitCourse(
            id = "unit_{num}",
            unitNumber = {num},
            title = "{title}",
            subtitle = "{subtitle}",
            bannerTitle = "{banner}",
            emoji = "{emoji}",
            level = "Level {num} (HSK 6)",
            story = stories.getOrElse({num - 1}) {{ stories.first() }},
            nodes = listOf(
{nodes_str}
            ),
            lessons = listOf(
{lessons_str}
            )
        )'''


def write_hsk6_units_files(chapters):
    part1 = [c for c in chapters if 186 <= c["unitNumber"] <= 230]
    part2 = [c for c in chapters if 231 <= c["unitNumber"] <= 275]

    header = '''package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word
'''

    p1_blocks = ",\n".join(build_unit_course_kotlin(c) for c in sorted(part1, key=lambda x: x["unitNumber"]))
    p1_code = f'''{header}
/**
 * HaloHanzi New HSK 6 Units — Part 1 (Bab 186 - Bab 230).
 */
val hsk6UnitsPart1: List<UnitCourse> by lazy {{
    val stories = LearningRepository.stories
    listOf(
{p1_blocks}
    )
}}
'''
    with open(os.path.join(REPO_DIR, "Hsk6UnitsDataPart1.kt"), "w", encoding="utf-8") as f:
        f.write(p1_code)

    if part2:
        p2_blocks = ",\n".join(build_unit_course_kotlin(c) for c in sorted(part2, key=lambda x: x["unitNumber"]))
        p2_code = f'''{header}
/**
 * HaloHanzi New HSK 6 Units — Part 2 (Bab 231 - Bab 275).
 */
val hsk6UnitsPart2: List<UnitCourse> by lazy {{
    val stories = LearningRepository.stories
    listOf(
{p2_blocks}
    )
}}
'''
        with open(os.path.join(REPO_DIR, "Hsk6UnitsDataPart2.kt"), "w", encoding="utf-8") as f:
            f.write(p2_code)
        agg_expr = "hsk6UnitsPart1 + hsk6UnitsPart2"
    else:
        agg_expr = "hsk6UnitsPart1"

    agg_code = f'''package com.example.chineselearning.data.repository

import com.example.chineselearning.data.model.UnitCourse

/**
 * Aggregated HaloHanzi New HSK 6 Units (Bab 186 - Bab 275).
 */
val hsk6Units: List<UnitCourse> by lazy {{
    {agg_expr}
}}
'''
    with open(os.path.join(REPO_DIR, "Hsk6UnitsData.kt"), "w", encoding="utf-8") as f:
        f.write(agg_code)


def main():
    bp = json.load(open(BLUEPRINT_PATH, encoding="utf-8"))
    chapters = bp["chapters"]
    validate_blueprint(chapters)

    start_bab = int(sys.argv[1]) if len(sys.argv) >= 3 else min(c["unitNumber"] for c in chapters)
    end_bab = int(sys.argv[2]) if len(sys.argv) >= 3 else max(c["unitNumber"] for c in chapters)

    total_stages = 0
    for ch in chapters:
        num = ch["unitNumber"]
        if not (start_bab <= num <= end_bab):
            continue
        all_indos = []
        for st in ch["stages"]:
            for s in st["part1Sentences"] + st["part2Sentences"]:
                all_indos.append(s["indo"].strip())
        for st in ch["stages"]:
            v2.generate_stage_file(num, st, all_indos)
            total_stages += 1

    write_hsk6_units_files(chapters)
    print(f"Generated HSK 6 Bab {start_bab}-{end_bab}: {total_stages} stage files + Hsk6UnitsData.kt + Hsk6UnitsDataPart1.kt.")


if __name__ == "__main__":
    main()
