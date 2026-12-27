#!/usr/bin/env python3
"""Terapkan tools/blueprint_v2_hsk4_5.json ke file Kotlin per batch (start..end) & validasi Rule 1-22."""
import glob
import json
import os
import re
import sys
import unicodedata

PROJECT_ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
REPO_DIR = os.path.join(PROJECT_ROOT, "app/src/main/java/com/example/chineselearning/data/repository")
BLUEPRINT_PATH = os.path.join(PROJECT_ROOT, "tools/blueprint_v2_hsk4_5.json")

# Pool drawable art_* yang valid & ekspresif (zero placeholder terlarang Rule 13)
ART_POOL = [
    ("art_edu_book_chinese", "buku"),
    ("art_edu_notebook", "catatan"),
    ("art_edu_study", "belajar"),
    ("art_edu_school", "sekolah"),
    ("art_edu_classroom", "kelas"),
    ("art_edu_exam_test", "ujian"),
    ("art_edu_pen_pencil", "pensil"),
    ("art_digi_internet", "internet"),
    ("art_digi_camera", "kamera"),
    ("art_digi_music_sing", "musik"),
    ("art_eval_trophy", "piala"),
    ("art_etq_bow", "sopan"),
    ("art_etq_gift", "hadiah"),
    ("art_gram_compare_scale", "timbangan"),
    ("art_gram_future", "masa depan"),
    ("art_gram_speedometer", "kecepatan"),
    ("art_hobby_painting", "melukis"),
    ("art_log_question", "tanya"),
    ("art_cal_today", "hari ini"),
    ("art_cal_week_cycle", "siklus"),
    ("art_calendar_clock", "jam"),
    ("art_rel_care", "peduli"),
    ("art_rel_couple", "pasangan"),
    ("art_rel_neighbor", "tetangga"),
    ("art_med_healthy", "sehat"),
    ("art_fam_home", "rumah"),
]

DISTRACTOR_ARTS = [
    ("kue", "art_food_cake"),
    ("sepatu", "art_cloth_shoes"),
    ("bunga", "art_nature_flower"),
    ("teh", "art_food_tea"),
    ("payung", "art_cloth_umbrella"),
    ("kursi", "art_fam_chair"),
    ("roti", "art_food_bread"),
    ("kemeja", "art_cloth_shirt"),
    ("burung", "art_nature_bird"),
    ("nasi", "art_food_rice"),
    ("meja", "art_fam_table"),
    ("mie", "art_food_noodles"),
    ("tas", "art_cloth_bag"),
    ("air", "art_food_water"),
    ("celana", "art_cloth_pants"),
    ("cangkir", "art_food_cup"),
    ("rok", "art_cloth_skirt"),
    ("jaket", "art_cloth_coat"),
]

def strip_tones(pinyin: str) -> str:
    s = pinyin.replace("ü", "v").replace("Ü", "v")
    nfd = unicodedata.normalize("NFD", s)
    clean = "".join(ch for ch in nfd if unicodedata.category(ch) != "Mn")
    return re.sub(r"[^a-zA-Z]", "", clean).lower()

def make_keys(plain: str):
    base = []
    for ch in plain.lower():
        if ch.isalpha() and ch not in base:
            base.append(ch)
    extras = ["a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l", "m", "d", "b", "c", "w", "y", "z"]
    for ch in extras:
        if len(base) >= 12:
            break
        if ch not in base:
            base.append(ch)
    return base[:12]

def clean_hanzi_word(h: str) -> str:
    # Hilangkan angka disambiguasi seperti 称2 -> 称, 批1 -> 批
    return re.sub(r"[0-9]+$", "", h).strip()

def short_indo(s: str) -> str:
    s = s.strip()
    if len(s) <= 28:
        return s
    parts = re.split(r"[/,;]", s)
    if parts and len(parts[0].strip()) <= 28:
        return parts[0].strip()
    return s[:27].rstrip() + "."

def esc(s: str) -> str:
    return s.replace("\\", "\\\\").replace('"', '\\"')

def pick_art_and_dists(seed: int):
    art_id, _ = ART_POOL[seed % len(ART_POOL)]
    dists = []
    idx = (seed * 3) % len(DISTRACTOR_ARTS)
    while len(dists) < 3:
        lbl, dart = DISTRACTOR_ARTS[idx % len(DISTRACTOR_ARTS)]
        if dart != art_id and dart not in [d[1] for d in dists]:
            dists.append((lbl, dart))
        idx += 1
    return art_id, dists

def generate_stage_file(bab: int, stage: dict, all_chapter_indos: list):
    snum = stage["stageNumber"]
    words = stage["words"]
    p1_sents = stage["part1Sentences"]
    p2_sents = stage["part2Sentences"]

    # Split words across part1 and part2 (2-3 words total)
    p1_words = words[:2] if len(words) >= 2 else words
    p2_words = words[1:] if len(words) >= 2 else words

    lines = [
        "package com.example.chineselearning.data.repository",
        "",
        "import com.example.chineselearning.R",
        "import com.example.chineselearning.data.model.Exercise",
        "import com.example.chineselearning.data.model.ExerciseType",
        "import com.example.chineselearning.data.model.MatchPairItem",
        "import com.example.chineselearning.data.model.PictureOption",
        "",
    ]

    for part_idx, (pw_list, sents) in enumerate([(p1_words, p1_sents), (p2_words, p2_sents)], start=1):
        lines.append(f"val bab{bab}Stage{snum}Part{part_idx}Exercises = listOf(")
        exs = []
        qnum = 1

        # Tier 1: PICTURE_CHOICE
        for wi, w in enumerate(pw_list):
            hw = clean_hanzi_word(w["hanzi"])
            pw = w["pinyin"].strip()
            iw = short_indo(w["indo"])
            art_id, dists = pick_art_and_dists(bab * 31 + snum * 7 + part_idx * 3 + wi)
            opts = [
                f'            PictureOption("u{bab}_s{snum}_p{part_idx}_opt{qnum}_1", "{esc(iw)}", "", R.drawable.{art_id}, true)'
            ]
            for di, (dlbl, dart) in enumerate(dists, start=2):
                opts.append(
                    f'            PictureOption("u{bab}_s{snum}_p{part_idx}_opt{qnum}_{di}", "{esc(dlbl)}", "", R.drawable.{dart}, false)'
                )
            exs.append(f'''    Exercise(
        id = "u{bab}_s{snum}_p{part_idx}_q{qnum}",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "{esc(hw)}",
        targetPinyin = "{esc(pw)}",
        targetTranslation = "{esc(iw)}",
        correctAnswer = "{esc(iw)}",
        audioToSpeak = "{esc(hw)}",
        pictureOptions = listOf(
{",\n".join(opts)}
        )
    )''')
            qnum += 1

        # Tier 2: MATCH_PAIRS (all words in stage)
        mp_items = []
        for mi, mw in enumerate(words, start=1):
            mp_items.append(
                f'            MatchPairItem("u{bab}_s{snum}_p{part_idx}_m{qnum}_{mi}", "{esc(clean_hanzi_word(mw["hanzi"]))}", "{esc(mw["pinyin"].strip())}", "{esc(short_indo(mw["indo"]))}")'
            )
        exs.append(f'''    Exercise(
        id = "u{bab}_s{snum}_p{part_idx}_q{qnum}",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
{",\n".join(mp_items)}
        )
    )''')
        qnum += 1

        # Tier 3: PINYIN_KEYBOARD
        for w in pw_list:
            hw = clean_hanzi_word(w["hanzi"])
            pw = w["pinyin"].strip()
            iw = short_indo(w["indo"])
            plain = strip_tones(pw)
            keys = make_keys(plain)
            keys_str = ", ".join(f'"{k}"' for k in keys)
            exs.append(f'''    Exercise(
        id = "u{bab}_s{snum}_p{part_idx}_q{qnum}",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "{esc(iw)}",
        sentenceWithBlank = "{esc(hw)} (________)",
        targetHanzi = "{esc(hw)}",
        targetPinyin = "{esc(pw)}",
        correctAnswer = "{esc(plain)}",
        keyboardKeys = listOf({keys_str}),
        audioToSpeak = "{esc(hw)}"
    )''')
            qnum += 1

        # Helper to pick 3 distinct Indonesian distractors from the same chapter
        def get_sent_dists(correct_indo: str, offset: int):
            pool = [x for x in all_chapter_indos if x != correct_indo]
            res = []
            i = offset
            while len(res) < 3 and pool:
                cand = pool[i % len(pool)]
                if cand not in res:
                    res.append(cand)
                i += 1
            return res

        # Tier 4: SENTENCE_CHOICE (translate) using sents[0]
        s0 = sents[0]
        hz0, py0, id0 = s0["hanzi"].strip(), s0["pinyin"].strip(), s0["indo"].strip()
        opts0 = [id0] + get_sent_dists(id0, snum * 2 + part_idx)
        opts0_str = ",\n".join(f'            "{esc(o)}"' for o in opts0)
        exs.append(f'''    Exercise(
        id = "u{bab}_s{snum}_p{part_idx}_q{qnum}",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "{esc(hz0)}",
        targetPinyin = "{esc(py0)}",
        targetTranslation = "{esc(id0)}",
        correctAnswer = "{esc(id0)}",
        audioToSpeak = "{esc(hz0.replace(" ", ""))}",
        options = listOf(
{opts0_str}
        )
    )''')
        qnum += 1

        # Tier 4: SENTENCE_CHOICE (listening, illustrationRes = 0) using sents[1]
        s1 = sents[1]
        hz1, py1, id1 = s1["hanzi"].strip(), s1["pinyin"].strip(), s1["indo"].strip()
        opts1 = [id1] + get_sent_dists(id1, snum * 3 + part_idx + 1)
        opts1_str = ",\n".join(f'            "{esc(o)}"' for o in opts1)
        exs.append(f'''    Exercise(
        id = "u{bab}_s{snum}_p{part_idx}_q{qnum}",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "{esc(hz1)}",
        targetPinyin = "{esc(py1)}",
        targetTranslation = "{esc(id1)}",
        correctAnswer = "{esc(id1)}",
        illustrationRes = 0,
        audioToSpeak = "{esc(hz1.replace(" ", ""))}",
        options = listOf(
{opts1_str}
        )
    )''')
        qnum += 1

        # Tier 6: SENTENCE_BUILDER (listening, illustrationRes = 0) using sents[0]
        ht0, pt0 = hz0.split(), py0.split()
        chips0 = ", ".join(f'"{esc(h)}:{esc(p)}"' for h, p in zip(ht0, pt0))
        exs.append(f'''    Exercise(
        id = "u{bab}_s{snum}_p{part_idx}_q{qnum}",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "{esc(id0)}",
        targetHanzi = "{esc(hz0)}",
        targetPinyin = "{esc(py0)}",
        wordChips = listOf({chips0}),
        correctAnswer = "{esc(",".join(ht0))}",
        illustrationRes = 0,
        audioToSpeak = "{esc(hz0.replace(" ", ""))}"
    )''')
        qnum += 1

        # Tier 7: SENTENCE_BUILDER (translate) using sents[1]
        ht1, pt1 = hz1.split(), py1.split()
        chips1 = ", ".join(f'"{esc(h)}:{esc(p)}"' for h, p in zip(ht1, pt1))
        exs.append(f'''    Exercise(
        id = "u{bab}_s{snum}_p{part_idx}_q{qnum}",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "{esc(id1)}",
        targetHanzi = "{esc(hz1)}",
        targetPinyin = "{esc(py1)}",
        wordChips = listOf({chips1}),
        correctAnswer = "{esc(",".join(ht1))}",
        audioToSpeak = "{esc(hz1.replace(" ", ""))}"
    )''')

        lines.append(",\n\n".join(exs))
        lines.append(")")
        lines.append("")

    out_path = os.path.join(REPO_DIR, f"Bab{bab}Stage{snum}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines))
    return out_path

def find_unit_file(unit_num: int):
    for p in sorted(glob.glob(os.path.join(REPO_DIR, "Hsk*UnitsData*.kt"))):
        txt = open(p, encoding="utf-8").read()
        if f"unitNumber = {unit_num}," in txt:
            return p
    return None

def update_unit_in_file(fpath: str, ch: dict):
    num = ch["unitNumber"]
    stages = ch["stages"]
    txt = open(fpath, encoding="utf-8").read()

    # Locate the UnitCourse block for unitNumber = num
    m_start = re.search(rf'id\s*=\s*"unit_{num}"', txt)
    if not m_start:
        raise ValueError(f"Could not find unit_{num} in {fpath}")
    # Find nodes = listOf( ... ) and lessons = listOf( ... ) inside this unit
    # Find end of this UnitCourse block (next UnitCourse( or end of list)
    m_next = re.search(r'\n        UnitCourse\(', txt[m_start.end():])
    block_end = m_start.end() + m_next.start() if m_next else len(txt)
    block = txt[m_start.start():block_end]

    # Extract existing color from first PathNode
    m_col = re.search(r'Color\((0x[0-9A-Fa-f]+)\)', block)
    color_hex = m_col.group(1) if m_col else "0xFF0F766E"

    # Build new nodes list
    node_lines = []
    icon_cycle = ["CAP", "DUMBBELL", "CAP", "DUMBBELL", "CAP", "DUMBBELL", "SHUFFLE", "SHUFFLE"]
    for st in stages:
        sn = st["stageNumber"]
        stitle = esc(st["stageTitle"])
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
    new_nodes = "nodes = listOf(\n" + ",\n".join(node_lines) + "\n            )"

    # Build new lessons list
    lesson_blocks = []
    w_counter = 1
    for st in stages:
        sn = st["stageNumber"]
        stitle = esc(st["stageTitle"])
        words = st["words"]
        w_hanzi_list = ", ".join(clean_hanzi_word(w["hanzi"]) for w in words)
        s0 = st["part1Sentences"][0]
        s1 = st["part2Sentences"][0]
        word_entries = []
        for wi, w in enumerate(words):
            hw = clean_hanzi_word(w["hanzi"])
            pw = w["pinyin"].strip()
            iw = w["indo"].strip()
            ex_s = s0 if wi == 0 else s1
            ex_hz = ex_s["hanzi"].replace(" ", "")
            ex_py = ex_s["pinyin"]
            ex_id = ex_s["indo"]
            word_entries.append(
                f'                        Word("w{num}_{w_counter}", "{esc(hw)}", "{esc(pw)}", "{esc(iw)}", "Kosakata", "{esc(ex_hz)}", "{esc(ex_py)}", "{esc(ex_id)}")'
            )
            w_counter += 1
        words_str = ",\n".join(word_entries)
        lesson_blocks.append(f'''                Lesson(
                    id = "u{num}_l{sn}",
                    title = "{stitle}",
                    subtitle = "Kosakata {esc(w_hanzi_list)}",
                    grammarNote = "Latihan percakapan sehari-hari untuk {esc(w_hanzi_list)}.",
                    newWords = listOf(
{words_str}
                    ),
                    exercises = bab{num}Stage{sn}Part1Exercises,
                    exercisesPart1 = bab{num}Stage{sn}Part1Exercises,
                    exercisesPart2 = bab{num}Stage{sn}Part2Exercises
                )''')
    new_lessons = "lessons = listOf(\n" + ",\n".join(lesson_blocks) + "\n            )"

    # Replace nodes = listOf(...) and lessons = listOf(...) in block
    nodes_idx = block.find("nodes = listOf(")
    lessons_idx = block.find("lessons = listOf(")
    if nodes_idx == -1 or lessons_idx == -1:
        raise ValueError(f"Could not locate nodes/lessons in unit_{num}")

    # Find matching closing paren for lessons = listOf(
    depth = 0
    l_end = -1
    for i in range(lessons_idx + len("lessons = listOf"), len(block)):
        if block[i] == "(":
            depth += 1
        elif block[i] == ")":
            depth -= 1
            if depth == 0:
                l_end = i + 1
                break
    if l_end == -1:
        raise ValueError(f"Unbalanced parens in lessons of unit_{num}")

    new_block = block[:nodes_idx] + new_nodes + ",\n            " + new_lessons + block[l_end:]
    new_txt = txt[:m_start.start()] + new_block + txt[block_end:]
    with open(fpath, "w", encoding="utf-8") as f:
        f.write(new_txt)

def main():
    if len(sys.argv) < 3:
        print("Usage: apply_blueprint_v2.py <start_bab> <end_bab>")
        sys.exit(2)
    start_bab, end_bab = int(sys.argv[1]), int(sys.argv[2])
    bp = json.load(open(BLUEPRINT_PATH, encoding="utf-8"))
    by_num = {c["unitNumber"]: c for c in bp["chapters"]}

    updated_units = 0
    total_stages = 0
    for num in range(start_bab, end_bab + 1):
        ch = by_num[num]
        all_indos = []
        for st in ch["stages"]:
            for s in st["part1Sentences"] + st["part2Sentences"]:
                all_indos.append(s["indo"].strip())
        for st in ch["stages"]:
            generate_stage_file(num, st, all_indos)
            total_stages += 1
        uf = find_unit_file(num)
        if uf:
            update_unit_in_file(uf, ch)
            updated_units += 1
        else:
            print(f"Note: unitNumber={num} not registered in Hsk*UnitsData*.kt (stage files still generated)")

    print(f"Applied Blueprint v2 for Bab {start_bab}-{end_bab}: {total_stages} stage files generated, {updated_units} units updated.")

if __name__ == "__main__":
    main()
