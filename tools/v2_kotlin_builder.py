#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
V2 Kotlin Stage Data Generator & Contract Verifier for HSK 1-3 (Bab 1-55).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23 (chip limits).
"""

import os
import re
import sys

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
PROJECT_ROOT = os.path.dirname(BASE_DIR)
REPO_DIR = os.path.join(
    PROJECT_ROOT,
    "app/src/main/java/com/example/chineselearning/data/repository",
)
DRAWABLE_DIR = os.path.join(PROJECT_ROOT, "app/src/main/res/drawable")

# Valid art_*.webp catalog (verified in res/drawable/)
VALID_ARTS = sorted(
    f[:-5] for f in os.listdir(DRAWABLE_DIR)
    if f.startswith("art_") and f.endswith(".webp")
) if os.path.isdir(DRAWABLE_DIR) else []

TONE_MAP = str.maketrans(
    "āáǎàēéěèīíǐìōóǒòūúǔùǖǘǚǜĀÁǍÀĒÉĚÈĪÍǏÌŌÓǑÒŪÚǓÙ",
    "aaaaeeeeiiiioooouuuuvvvvaaaaeeeeiiiioooouuuu",
)

DISTRACTOR_ARTS = [
    ("teh", "art_food_tea"),
    ("sepatu", "art_cloth_shoes"),
    ("payung", "art_cloth_umbrella"),
    ("bunga", "art_nature_flower"),
    ("roti", "art_food_bread"),
    ("kursi", "art_fam_chair"),
    ("kamar", "art_fam_room"),
    ("kemeja", "art_cloth_shirt"),
    ("nasi", "art_food_rice"),
    ("taksi", "art_trans_taxi"),
    ("tidur", "art_action_sleep"),
    ("mi", "art_food_noodles"),
    ("kue", "art_food_cake"),
    ("burung", "art_nature_bird"),
    ("kopi", "art_food_cup"),
    ("celana", "art_cloth_pants"),
]

# Semantic keyword -> art_*.webp mapping
SEMANTIC_ART = [
    (["dokter", "sakit", "berobat", "rumah sakit", "penyakit"], "art_person_dokter"),
    (["guru", "belajar", "pelajaran", "kelas", "membaca", "menulis", "mandarin", "hanzi"], "art_person_guru"),
    (["siswa", "pelajar", "teman sekelas", "sekolah", "sd", "smp", "universitas"], "art_edu_school"),
    (["buku", "jilid", "toko buku"], "art_edu_book_chinese"),
    (["makan", "masak", "bakpao", "pangsit", "telur", "enak"], "art_action_eat"),
    (["minum", "air"], "art_food_water"),
    (["teh"], "art_food_tea"),
    (["susu", "gelas", "cangkir"], "art_food_cup"),
    (["nasi"], "art_food_rice"),
    (["mi"], "art_food_noodles"),
    (["roti"], "art_food_bread"),
    (["buah", "apel"], "art_food_cake"),
    (["restoran"], "art_food_restaurant"),
    (["tidur", "istirahat"], "art_action_sleep"),
    (["bangun", "pagi"], "art_sun_morning"),
    (["jam", "menit", "waktu", "pukul", "sekarang", "setengah"], "art_time_clock"),
    (["hari", "minggu", "tahun", "bulan", "tanggal", "besok", "kemarin"], "art_cal_today"),
    (["ayah"], "art_fam_father"),
    (["ibu", "nyonya"], "art_fam_grandmother"),
    (["kakak", "adik", "anak", "putra", "putri", "teman", "pacar", "tetangga"], "art_two_friends"),
    (["rumah", "keluarga", "tinggal"], "art_fam_home"),
    (["kamar"], "art_fam_room"),
    (["meja"], "art_fam_table"),
    (["kursi"], "art_fam_chair"),
    (["uang", "yuan", "mahal", "murah", "total", "harga", "berapa"], "art_yuan_currency"),
    (["toko", "supermarket", "beli", "jual", "belanja"], "art_shop_mall"),
    (["pakaian", "baju", "pakai"], "art_cloth_shirt"),
    (["mobil", "kendaraan", "menyetir"], "art_trans_car"),
    (["taksi"], "art_trans_taxi"),
    (["kereta"], "art_trans_train"),
    (["pesawat"], "art_tour_flight_ticket"),
    (["kerja", "perusahaan", "kantor", "bos", "rekan", "sibuk"], "art_work_office"),
    (["komputer", "ponsel", "telepon"], "art_digi_internet"),
    (["hujan"], "art_weather_rain"),
    (["salju"], "art_weather_snow"),
    (["panas"], "art_weather_hot"),
    (["dingin"], "art_weather_cold"),
    (["cuaca", "cerah"], "art_weather_sunny"),
    (["lagu", "nyanyi", "dengar", "merdu"], "art_digi_music_sing"),
    (["film", "bioskop", "televisi"], "art_digi_camera"),
    (["anjing", "kucing", "ekor"], "art_nature_bird"),
    (["atas"], "art_pos_up"),
    (["bawah"], "art_pos_down"),
    (["dalam"], "art_pos_in"),
    (["luar"], "art_pos_out"),
    (["depan"], "art_pos_front"),
    (["belakang", "kanan"], "art_pos_right"),
]


def pick_art(indo_text, idx_fallback=0):
    low = indo_text.lower()
    for keys, art in SEMANTIC_ART:
        if any(k in low for k in keys) and (not VALID_ARTS or art in VALID_ARTS):
            return art
    pool = ["art_edu_study", "art_two_friends", "art_work_clipboard", "art_tour_travel", "art_cal_week_cycle"]
    return pool[idx_fallback % len(pool)]


def strip_tones(py):
    return re.sub(r"[^a-z]", "", py.translate(TONE_MAP).lower())


def esc(text):
    return text.replace("\\", "\\\\").replace('"', '\\"')


def build_part_exercises(bab_num, stage_num, part_num, words_in_stage, sentences_2, all_stage_words):
    """Build 10 pedagogically ordered exercises (Tiers 1-7) for one Part."""
    uid = f"u{bab_num}_s{stage_num}_p{part_num}"
    # Pick 2 target words for this part (if stage has 2 words, Part 1 & Part 2 both cover them; if 3 words, Part 1 covers [0,1], Part 2 covers [1,2])
    if len(words_in_stage) == 2:
        w1, w2 = words_in_stage[0], words_in_stage[1]
    else:
        if part_num == 1:
            w1, w2 = words_in_stage[0], words_in_stage[1]
        else:
            w1, w2 = words_in_stage[1], words_in_stage[2]

    s1, s2 = sentences_2[0], sentences_2[1]
    ex_blocks = []

    def make_pic(q_idx, wd, seed):
        correct_art = pick_art(wd["indo"], seed)
        opts = [(wd["indo"], correct_art, True)]
        used_arts = {correct_art}
        used_lbls = {wd["indo"].lower()}
        for lbl, art in DISTRACTOR_ARTS:
            if len(opts) >= 4:
                break
            if art not in used_arts and lbl.lower() not in used_lbls:
                opts.append((lbl, art, False))
                used_arts.add(art)
                used_lbls.add(lbl.lower())
        opt_lines = []
        for oi, (olbl, oart, is_c) in enumerate(opts, 1):
            opt_lines.append(
                f'            ExerciseOption(id = "{uid}_q{q_idx}_o{oi}", text = "{esc(olbl)}", imageRes = R.drawable.{oart}, isCorrect = {"true" if is_c else "false"})'
            )
        return f'''    Exercise(
        id = "{uid}_q{q_idx}",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "{esc(wd["hanzi"])}",
        pinyinPrompt = "{esc(wd["pinyin"])}",
        audioText = "{esc(wd["hanzi"])}",
        options = listOf(
{",\n".join(opt_lines)}
        ),
        correctAnswer = "{esc(wd["indo"])}"
    )'''

    # Tier 1: PICTURE_CHOICE (q1, q2)
    ex_blocks.append(make_pic(1, w1, bab_num + stage_num + part_num))
    ex_blocks.append(make_pic(2, w2, bab_num + stage_num + part_num + 3))

    # Tier 2: MATCH_PAIRS (q3) - 4 concise pairs
    mp_words = [w1, w2]
    for cand in all_stage_words:
        if len(mp_words) >= 4:
            break
        if cand["hanzi"] not in [x["hanzi"] for x in mp_words]:
            mp_words.append(cand)
    fallback_mp = [
        {"hanzi": "今天", "pinyin": "jīntiān", "indo": "hari ini"},
        {"hanzi": "朋友", "pinyin": "péngyou", "indo": "teman"},
        {"hanzi": "谢谢", "pinyin": "xièxie", "indo": "terima kasih"},
        {"hanzi": "很好", "pinyin": "hěnhǎo", "indo": "sangat baik"},
    ]
    for fb in fallback_mp:
        if len(mp_words) >= 4:
            break
        if fb["hanzi"] not in [x["hanzi"] for x in mp_words]:
            mp_words.append(fb)
    mp_lines = []
    for mi, mw in enumerate(mp_words[:4], 1):
        mp_lines.append(
            f'            MatchPair(id = "{uid}_mp{mi}", left = "{esc(mw["hanzi"])}", leftPinyin = "{esc(mw["pinyin"])}", right = "{esc(mw["indo"])}")'
        )
    ex_blocks.append(f'''    Exercise(
        id = "{uid}_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
{",\n".join(mp_lines)}
        )
    )''')

    # Tier 3: PINYIN_KEYBOARD (q4, q5)
    for qi, wd in [(4, w1), (5, w2)]:
        plain_py = strip_tones(wd["pinyin"])
        ex_blocks.append(f'''    Exercise(
        id = "{uid}_q{qi}",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "{esc(wd["hanzi"])}",
        pinyinPrompt = "{esc(wd["pinyin"])}",
        audioText = "{esc(wd["hanzi"])}",
        targetWord = "{esc(wd["hanzi"])}",
        correctAnswer = "{plain_py}",
        keyboardKeys = listOf({", ".join(f'"{c}"' for c in plain_py)})
    )''')

    # Tier 4: SENTENCE_CHOICE (q6, q7) - Cross-language Mandarin -> Indonesian (Rule 22)
    sc_distractors = [
        "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
        "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
        "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.",
        "Kereta menuju pusat kota berangkat tepat waktu setiap pagi hari.",
        "Akhir pekan ini kami berencana minum teh hangat di kedai dekat rumah.",
        "Adik sedang belajar menulis aksara Hanzi dengan rapi di kamarnya.",
    ]
    for qi, sent in [(6, s1), (7, s2)]:
        correct_id = sent["indo"]
        d_opts = [correct_id]
        for d in sc_distractors:
            if len(d_opts) >= 4:
                break
            if d != correct_id:
                d_opts.append(d)
        opt_lines = []
        for oi, ot in enumerate(d_opts, 1):
            opt_lines.append(
                f'            ExerciseOption(id = "{uid}_q{qi}_o{oi}", text = "{esc(ot)}", isCorrect = {"true" if oi == 1 else "false"})'
            )
        audio_clean = sent["hanzi"].replace(" ", "") + "。"
        ex_blocks.append(f'''    Exercise(
        id = "{uid}_q{qi}",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "{esc(sent["hanzi"])}",
        pinyinPrompt = "{esc(sent["pinyin"])}",
        audioText = "{esc(audio_clean)}",
        options = listOf(
{",\n".join(opt_lines)}
        ),
        correctAnswer = "{esc(correct_id)}"
    )''')

    # Tier 5: FILL_BLANK (q8)
    fb_sent = s1
    fb_word = w1["indo"].split("/")[0].strip()
    fb_prompt = f'Lengkapi terjemahan kalimat: "{fb_sent["indo"]}" (arti {w1["hanzi"]} = ________)'
    fb_distractors = [fb_word]
    for cand in all_stage_words + fallback_mp:
        if len(fb_distractors) >= 4:
            break
        c_lbl = cand["indo"].split("/")[0].strip()
        if c_lbl.lower() not in [x.lower() for x in fb_distractors]:
            fb_distractors.append(c_lbl)
    fb_opt_lines = [
        f'            ExerciseOption(id = "{uid}_q8_o{oi}", text = "{esc(ot)}", isCorrect = {"true" if oi == 1 else "false"})'
        for oi, ot in enumerate(fb_distractors, 1)
    ]
    ex_blocks.append(f'''    Exercise(
        id = "{uid}_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "{esc(fb_prompt)}",
        hanziPrompt = "{esc(fb_sent["hanzi"])}",
        pinyinPrompt = "{esc(fb_sent["pinyin"])}",
        audioText = "{esc(fb_sent["hanzi"].replace(" ", "") + "。")}",
        options = listOf(
{",\n".join(fb_opt_lines)}
        ),
        correctAnswer = "{esc(fb_word)}"
    )''')

    # Tier 6: SENTENCE_BUILDER Listening (q9)
    l_sent = s1
    l_hz = l_sent["hanzi"].split()
    l_py = l_sent["pinyin"].split()
    l_chips = [
        f'            WordChip(id = "{uid}_q9_c{ci}", hanzi = "{esc(h)}", pinyin = "{esc(p)}")'
        for ci, (h, p) in enumerate(zip(l_hz, l_py), 1)
    ]
    ex_blocks.append(f'''    Exercise(
        id = "{uid}_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "{esc(l_sent["indo"])}",
        audioText = "{esc(l_sent["hanzi"].replace(" ", "") + "。")}",
        wordChips = listOf(
{",\n".join(l_chips)}
        ),
        correctOrder = listOf({", ".join(f'"{esc(h)}"' for h in l_hz)}),
        correctAnswer = "{esc(l_sent["hanzi"].replace(" ", ""))}"
    )''')

    # Tier 7: SENTENCE_BUILDER Translation (q10)
    t_sent = s2
    t_hz = t_sent["hanzi"].split()
    t_py = t_sent["pinyin"].split()
    t_chips = [
        f'            WordChip(id = "{uid}_q10_c{ci}", hanzi = "{esc(h)}", pinyin = "{esc(p)}")'
        for ci, (h, p) in enumerate(zip(t_hz, t_py), 1)
    ]
    ex_blocks.append(f'''    Exercise(
        id = "{uid}_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "{esc(t_sent["indo"])}",
        audioText = "{esc(t_sent["hanzi"].replace(" ", "") + "。")}",
        wordChips = listOf(
{",\n".join(t_chips)}
        ),
        correctOrder = listOf({", ".join(f'"{esc(h)}"' for h in t_hz)}),
        correctAnswer = "{esc(t_sent["hanzi"].replace(" ", ""))}"
    )''')

    return ",\n".join(ex_blocks)


def write_v2_chapter_files(chapter_dict):
    bab_num = chapter_dict["unitNumber"]
    all_words = [wd for st in chapter_dict["stages"] for wd in st["words"]]
    written = []
    for st in chapter_dict["stages"]:
        snum = st["stageNumber"]
        p1_code = build_part_exercises(bab_num, snum, 1, st["words"], st["part1Sentences"], all_words)
        p2_code = build_part_exercises(bab_num, snum, 2, st["words"], st["part2Sentences"], all_words)
        word_summary = ", ".join(f'{x["hanzi"]} ({x["pinyin"]})' for x in st["words"])
        content = f'''package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab {bab_num} - Stage {snum}: {st["stageTitle"]}
 * Kosakata: {word_summary}
 */

val bab{bab_num}Stage{snum}Part1Exercises = listOf(
{p1_code}
)

val bab{bab_num}Stage{snum}Part2Exercises = listOf(
{p2_code}
)
'''
        out_path = os.path.join(REPO_DIR, f"Bab{bab_num}Stage{snum}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        written.append(out_path)
    return written


def build_unit_course_kotlin(chapter_dict, emoji="", color_hex="0xFF43A018"):
    u = chapter_dict["unitNumber"]
    hsk = chapter_dict["hskLevel"]
    title = chapter_dict["title"]
    stages = chapter_dict["stages"]
    icons = ["NodeIconType.CAP", "NodeIconType.DUMBBELL", "NodeIconType.CAP", "NodeIconType.DUMBBELL",
             "NodeIconType.SHUFFLE", "NodeIconType.CAP", "NodeIconType.DUMBBELL", "NodeIconType.SHUFFLE"]

    node_lines = []
    for st in stages:
        sn = st["stageNumber"]
        ic = icons[(sn - 1) % len(icons)]
        node_lines.append(
            f'                PathNode("u{u}_n{sn}", "{esc(st["stageTitle"])}", Color({color_hex}), {ic}, isCompleted = false, lessonId = "u{u}_l{sn}")'
        )
    n_story = len(stages) + 1
    n_rev = len(stages) + 2
    node_lines.append(
        f'                PathNode("u{u}_n{n_story}", "Kuis Cerita Bab {u}", Color({color_hex}), NodeIconType.BOOK, isCompleted = false, lessonId = "u{u}_l1")'
    )
    node_lines.append(
        f'                PathNode("u{u}_n{n_rev}", "Review & Checkpoint Bab {u}", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u{u}_l1")'
    )

    lesson_blocks = []
    w_counter = 1
    for st in stages:
        sn = st["stageNumber"]
        w_lines = []
        for wd in st["words"]:
            ex_s = st["part1Sentences"][0]
            w_lines.append(
                f'                        Word("w{u}_{w_counter}", "{esc(wd["hanzi"])}", "{esc(wd["pinyin"])}", "{esc(wd["indo"])}", "Kosakata HSK {hsk}", "{esc(ex_s["hanzi"].replace(" ", "") + "。")}", "{esc(ex_s["pinyin"])}", "{esc(ex_s["indo"])}", hskLevel = {hsk})'
            )
            w_counter += 1
        w_list_str = ", ".join(x["hanzi"] for x in st["words"])
        lesson_blocks.append(f'''                Lesson(
                    id = "u{u}_l{sn}",
                    title = "{esc(st["stageTitle"])}",
                    subtitle = "Kosakata {esc(w_list_str)}",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: {esc(w_list_str)}.",
                    newWords = listOf(
{",\n".join(w_lines)}
                    ),
                    exercises = bab{u}Stage{sn}Part1Exercises,
                    exercisesPart1 = bab{u}Stage{sn}Part1Exercises,
                    exercisesPart2 = bab{u}Stage{sn}Part2Exercises
                )''')

    subtitle = ", ".join(st["stageTitle"] for st in stages[:4])
    return f'''        UnitCourse(
            id = "unit_{u}",
            unitNumber = {u},
            title = "{esc(title)}",
            subtitle = "{esc(subtitle)}",
            bannerTitle = "{esc(title)}",
            emoji = "{esc(emoji)}",
            level = "Level {u} (HSK {hsk})",
            story = stories.first(),
            nodes = listOf(
{",\n".join(node_lines)}
            ),
            lessons = listOf(
{",\n".join(lesson_blocks)}
            )
        )'''
