#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for HaloHanzi Bab 58 Kotlin Data Files (Stage 1 to Stage 5)
BAB 58 (HSK 4): Dinamika Emosi, Ketenangan & Ketegangan (情绪波动、心理状态与心态)
Strictly complies with docs/EXERCISE_CONTRACT.md (Rules 1-16):
- Rule 8: Zero duplicate iconRes within any PICTURE_CHOICE exercise
- Rule 10: Listening exercises ("Apa yang Anda dengar?") set illustrationRes = 0
- Rule 13 & 14: Zero emoji (""), zero generic placeholders, 100% 2D cartoon art_* assets
- Rule 15: 100% original HaloHanzi naming and comments
- Rule 16: Clean wordChips (no stray punctuation chips) and exact 1:1 Hanzi-Pinyin symmetry
"""

import os

extra_distractors = ['a', 'e', 'i', 'o', 'u', 'b', 'd', 'g', 'h', 'j', 'l', 'm', 'n', 'q', 'r', 's', 't', 'w', 'x', 'y', 'z']


def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in extra_distractors:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"


def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin)
    h_tokens = [t for t in hanzi.split() if t.strip()]
    p_tokens = [t for t in pinyin.split() if t.strip()]
    for tok in h_tokens:
        assert tok not in {"，", "。", "？", "！", ",", ".", "?", "!"}, f"Stray punctuation chip '{tok}' in {ex_id}"
    chips = ", ".join(f'"{h}:{p}"' for h, p in zip(h_tokens, p_tokens))
    correct = ",".join(h_tokens)
    illus_line = "\n        illustrationRes = 0," if is_listening else ""
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "{title}",
        targetTranslation = "{translation}",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        wordChips = listOf({chips}),
        correctAnswer = "{correct}",{illus_line}
        audioToSpeak = "{audio}"
    )"""


def make_sentence_choice(ex_id, translation, hanzi, pinyin, dist1_h, dist1_p, dist2_h, dist2_p, audio):
    check_tokens(hanzi, pinyin)
    check_tokens(dist1_h, dist1_p)
    check_tokens(dist2_h, dist2_p)
    correct_opt = f"{pinyin}\\n{hanzi}"
    opt2 = f"{dist1_p}\\n{dist1_h}"
    opt3 = f"{dist2_p}\\n{dist2_h}"
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        correctAnswer = "{correct_opt}",
        options = listOf(
            "{correct_opt}",
            "{opt2}",
            "{opt3}"
        ),
        audioToSpeak = "{audio}"
    )"""


def make_picture_choice(ex_id, hanzi, pinyin, translation, opt_prefix, options):
    drawables = [d for _, d, _ in options]
    assert len(drawables) == len(set(drawables)), f"Rule 8 duplicate drawable in {ex_id}: {drawables}"
    opts_str = ",\n".join(
        f'            PictureOption("{opt_prefix}_{i+1}", "{label}", "", R.drawable.{drawable}, {"true" if is_corr else "false"})'
        for i, (label, drawable, is_corr) in enumerate(options)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        correctAnswer = "{translation}",
        audioToSpeak = "{hanzi}",
        pictureOptions = listOf(
{opts_str}
        )
    )"""


def make_pinyin_keyboard(ex_id, hanzi, pinyin, translation, correct_ans):
    keys = make_keys(correct_ans)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "{translation}",
        sentenceWithBlank = "{hanzi} (________)",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        correctAnswer = "{correct_ans}",
        keyboardKeys = {keys},
        audioToSpeak = "{hanzi}"
    )"""


def make_match_pairs(ex_id, pair_prefix, pairs):
    pairs_str = ",\n".join(
        f'            MatchPairItem("{pair_prefix}_{i+1}", "{h}", "{p}", "{t}")'
        for i, (h, p, t) in enumerate(pairs)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
{pairs_str}
        )
    )"""


stages = {}

# =========================================================================
# STAGE 1: Fondasi Kosakata Inti Bab 58 (得意, 烦, 烦恼, 放松)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u58_s1_p1_q1", "得意", "déyì", "puas diri", "u58_s1_p1_opt1",
            [
                ("puas diri", "art_trophy_celebration", True),
                ("hujan", "art_weather_rain", False),
                ("kereta", "art_trans_train", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u58_s1_p1_q2", "Susun kalimat berikut",
            "Meraih sedikit prestasi jangan sampai terlalu cepat puas diri.",
            "取得 一点 成绩 不要 太 得意",
            "Qǔdé yìdiǎn chéngjì búyào tài déyì",
            "取得一点成绩不要太得意。"
        ),
        make_match_pairs(
            "u58_s1_p1_q3", "u58_s1_p1_m3",
            [
                ("得意", "déyì", "puas diri / bangga"),
                ("烦", "fán", "kesal / jengkel"),
                ("成绩", "chéngjì", "nilai prestasi"),
                ("安静", "ānjìng", "tenang sunyi"),
            ]
        ),
        make_pinyin_keyboard("u58_s1_p1_q4", "得意", "déyì", "bangga / puas diri", "deyi"),
        make_sentence_builder(
            "u58_s1_p1_q5", "Apa yang Anda dengar?",
            "Akhir-akhir ini pekerjaan sangat banyak sehingga hatinya agak kesal.",
            "最近 事情 太 多 他 心里 有点 烦",
            "Zuìjìn shìqing tài duō tā xīnlǐ yǒudiǎn fán",
            "最近事情太多，他心里有点烦。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s1_p1_q6",
            "Suara bising di luar membuat semua orang merasa jengkel.",
            "外面 的 吵闹 声音 让 人 很 烦",
            "Wàimiàn de chǎonào shēngyīn ràng rén hěn fán",
            "公园 的 春天 风景 让 人 很 醉",
            "Gōngyuán de chūntiān fēngjǐng ràng rén hěn zuì",
            "今天 的 考试 题目 让 他 很 稳",
            "Jīntiān de kǎoshì tímù ràng tā hěn wěn",
            "外面的吵闹声音让人很烦。"
        ),
        make_picture_choice(
            "u58_s1_p1_q7", "烦", "fán", "kesal", "u58_s1_p1_opt7",
            [
                ("kesal", "art_body_face", True),
                ("sekolah", "art_edu_school", False),
                ("mobil", "art_trans_car", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u58_s1_p1_q8", "烦", "fán", "kesal / jengkel", "fan"),
        make_sentence_builder(
            "u58_s1_p1_q9", "Susun kalimat berikut",
            "Dia tersenyum puas setelah berhasil memecahkan soal sulit itu.",
            "解决 难题 后 他 得意 地 笑 了",
            "Jiějué nántí hòu tā déyì de xiào le",
            "解决难题后，他得意地笑了。"
        ),
        make_match_pairs(
            "u58_s1_p1_q10", "u58_s1_p1_m10",
            [
                ("得意", "déyì", "puas diri"),
                ("烦", "fán", "kesal jengkel"),
                ("难题", "nántí", "soal sulit"),
                ("解决", "jiějué", "memecahkan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u58_s1_p2_q1", "烦恼", "fánnǎo", "risau gelisah", "u58_s1_p2_opt1",
            [
                ("risau gelisah", "art_weather_cold", True),
                ("musik", "art_digi_music_sing", False),
                ("hotel", "art_tour_hotel", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_sentence_builder(
            "u58_s1_p2_q2", "Susun kalimat berikut",
            "Jangan terus memikirkan hal kecil yang membuat hati risau.",
            "别 为 这些 小事 感到 烦恼",
            "Bié wèi zhèxiē xiǎoshì gǎndào fánnǎo",
            "别为这些小事感到烦恼。"
        ),
        make_match_pairs(
            "u58_s1_p2_q3", "u58_s1_p2_m3",
            [
                ("烦恼", "fánnǎo", "risau / kekhawatiran"),
                ("放松", "fàngsōng", "bersantai / rileks"),
                ("音乐", "yīnyuè", "musik melodi"),
                ("周末", "zhōumò", "akhir pekan"),
            ]
        ),
        make_pinyin_keyboard("u58_s1_p2_q4", "烦恼", "fánnǎo", "khawatir / risau", "fannao"),
        make_sentence_builder(
            "u58_s1_p2_q5", "Apa yang Anda dengar?",
            "Mendengarkan musik lembut dapat membantu kita bersantai.",
            "听 轻音乐 能 帮助 我们 放松 心情",
            "Tīng qīngyīnyuè néng bāngzhù wǒmen fàngsōng xīnqíng",
            "听轻音乐能帮助我们放松心情。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s1_p2_q6",
            "Akhir pekan ini mari kita ke taman bersantai sejenak.",
            "这个 周末 我们 去 公园 放松 一下",
            "Zhège zhōumò wǒmen qù gōngyuán fàngsōng yíxià",
            "明天 上午 他们 去 机场 迎接 客人",
            "Míngtiān shàngwǔ tāmen qù jīchǎng yíngjiē kèrén",
            "昨天 下午 老师 在 教室 讲解 语法",
            "Zuótiān xiàwǔ lǎoshī zài jiàoshì jiǎngjiě yǔfǎ",
            "这个周末我们去公园放松一下。"
        ),
        make_picture_choice(
            "u58_s1_p2_q7", "放松", "fàngsōng", "bersantai", "u58_s1_p2_opt7",
            [
                ("bersantai", "art_action_sleep", True),
                ("ujian", "art_edu_exam_test", False),
                ("kantor", "art_work_office", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_pinyin_keyboard("u58_s1_p2_q8", "放松", "fàngsōng", "bersantai / rileks", "fangsong"),
        make_sentence_builder(
            "u58_s1_p2_q9", "Susun kalimat berikut",
            "Berbicara dengan sahabat dapat melupakan segala kerisauan.",
            "和 朋友 聊天 能 忘记 很多 烦恼",
            "Hé péngyou liáotiān néng wàngjì hěnduō fánnǎo",
            "和朋友聊天能忘记很多烦恼。"
        ),
        make_match_pairs(
            "u58_s1_p2_q10", "u58_s1_p2_m10",
            [
                ("得意", "déyì", "puas diri"),
                ("烦", "fán", "kesal"),
                ("烦恼", "fánnǎo", "kerisauan"),
                ("放松", "fàngsōng", "bersantai"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 58 (感觉, 感情, 后悔, 激动)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u58_s2_p1_q1", "感觉", "gǎnjué", "merasakan", "u58_s2_p1_opt1",
            [
                ("merasakan", "art_med_healthy", True),
                ("kursi", "art_fam_chair", False),
                ("sepatu", "art_cloth_shoes", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_sentence_builder(
            "u58_s2_p1_q2", "Susun kalimat berikut",
            "Setelah berolahraga saya merasakan seluruh tubuh sangat segar.",
            "运动 以后 我 感觉 全身 很 轻松",
            "Yùndòng yǐhòu wǒ gǎnjué quánshēn hěn qīngsōng",
            "运动以后，我感觉全身很轻松。"
        ),
        make_match_pairs(
            "u58_s2_p1_q3", "u58_s2_p1_m3",
            [
                ("感觉", "gǎnjué", "perasaan / merasa"),
                ("感情", "gǎnqíng", "emosi / ikatan batin"),
                ("轻松", "qīngsōng", "ringan santai"),
                ("深厚", "shēnhòu", "mendalam erat"),
            ]
        ),
        make_pinyin_keyboard("u58_s2_p1_q4", "感觉", "gǎnjué", "perasaan / merasakan", "ganjue"),
        make_sentence_builder(
            "u58_s2_p1_q5", "Apa yang Anda dengar?",
            "Mereka berteman puluhan tahun sehingga ikatan perasaannya sangat dalam.",
            "他们 认识 多年 感情 非常 深厚",
            "Tāmen rènshi duōnián gǎnqíng fēicháng shēnhòu",
            "他们认识多年，感情非常深厚。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s2_p1_q6",
            "Hari ini cuaca agak sejuk sehingga terasa sangat nyaman.",
            "今天 天气 凉爽 让人 感觉 很 舒服",
            "Jīntiān tiānqì liángshuǎng ràngrén gǎnjué hěn shūfu",
            "这本 词典 实用 帮助 大家 学 汉语",
            "Zhèběn cídiǎn shíyòng bāngzhù dàjiā xué Hànyǔ",
            "那座 桥梁 宽敞 连接 东西 两 岸",
            "Nàzuò qiáoliáng kuānchang liánjiē dōngxī liǎng àn",
            "今天天气凉爽，让人感觉很舒服。"
        ),
        make_picture_choice(
            "u58_s2_p1_q7", "感情", "gǎnqíng", "ikatan perasaan", "u58_s2_p1_opt7",
            [
                ("ikatan perasaan", "art_rel_couple", True),
                ("buku", "art_edu_book_chinese", False),
                ("jam", "art_time_clock", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u58_s2_p1_q8", "感情", "gǎnqíng", "emosi / perasaan batin", "ganqing"),
        make_sentence_builder(
            "u58_s2_p1_q9", "Susun kalimat berikut",
            "Sering berkomunikasi dapat mempererat ikatan perasaan antar keluarga.",
            "多 交流 能 增进 家人 的 感情",
            "Duō jiāoliú néng zēngjìn jiārén de gǎnqíng",
            "多交流能增进家人的感情。"
        ),
        make_match_pairs(
            "u58_s2_p1_q10", "u58_s2_p1_m10",
            [
                ("感觉", "gǎnjué", "merasakan"),
                ("感情", "gǎnqíng", "ikatan perasaan"),
                ("舒服", "shūfu", "nyaman lega"),
                ("增进", "zēngjìn", "mempererat"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u58_s2_p2_q1", "后悔", "hòuhuǐ", "menyesal", "u58_s2_p2_opt1",
            [
                ("menyesal", "art_child_boy", True),
                ("cerah", "art_weather_sunny", False),
                ("bunga", "art_nature_flower", False),
                ("tiket", "art_tour_flight_ticket", False),
            ]
        ),
        make_sentence_builder(
            "u58_s2_p2_q2", "Susun kalimat berikut",
            "Dia sangat menyesal melewatkan kesempatan berharga itu.",
            "错过了 那个 机会 他 非常 后悔",
            "Cuòguòle nàge jīhuì tā fēicháng hòuhuǐ",
            "错过了那个机会，他非常后悔。"
        ),
        make_match_pairs(
            "u58_s2_p2_q3", "u58_s2_p2_m3",
            [
                ("后悔", "hòuhuǐ", "menyesali"),
                ("激动", "jīdòng", "terharu / bersemangat"),
                ("决定", "juédìng", "keputusan"),
                ("消息", "xiāoxi", "kabar berita"),
            ]
        ),
        make_pinyin_keyboard("u58_s2_p2_q4", "后悔", "hòuhuǐ", "menyesal / menyesali", "houhui"),
        make_sentence_builder(
            "u58_s2_p2_q5", "Apa yang Anda dengar?",
            "Mendengar kabar lulus ujian itu, dia sangat terharu dan gembira.",
            "听到 录取 消息 她 激动 得 说不出话",
            "Tīngdào lùqǔ xiāoxi tā jīdòng de shuōbuchūhuà",
            "听到录取消息，她激动得说不出话。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s2_p2_q6",
            "Sebelum mengambil keputusan pikirkan matang agar tidak menyesal nanti.",
            "做 决定 前 想 清楚 以免 将来 后悔",
            "Zuò juédìng qián xiǎng qīngchu yǐmiǎn jiānglái hòuhuǐ",
            "进 教室 前 关 手机 以免 影响 大家",
            "Jìn jiàoshì qián guān shǒujī yǐmiǎn yǐngxiǎng dàjiā",
            "出 门 前 带 雨伞 以免 路上 淋雨",
            "Chū mén qián dài yǔsǎn yǐmiǎn lùshang línyǔ",
            "做决定前想清楚，以免将来后悔。"
        ),
        make_picture_choice(
            "u58_s2_p2_q7", "激动", "jīdòng", "terharu semangat", "u58_s2_p2_opt7",
            [
                ("terharu semangat", "art_trophy_celebration", True),
                ("kamar", "art_fam_room", False),
                ("tas", "art_cloth_bag", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_pinyin_keyboard("u58_s2_p2_q8", "激动", "jīdòng", "bersemangat / terharu", "jidong"),
        make_sentence_builder(
            "u58_s2_p2_q9", "Susun kalimat berikut",
            "Seluruh penonton di stadion sangat bergelora saat gol tercipta.",
            "进球 的 那一刻 观众 非常 激动",
            "Jìnqiú de nàyíkè guānzhòng fēicháng jīdòng",
            "进球的那一刻，观众非常激动。"
        ),
        make_match_pairs(
            "u58_s2_p2_q10", "u58_s2_p2_m10",
            [
                ("感觉", "gǎnjué", "merasakan"),
                ("感情", "gǎnqíng", "ikatan perasaan"),
                ("后悔", "hòuhuǐ", "menyesal"),
                ("激动", "jīdòng", "terharu semangat"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 58 (骄傲, 今后, 紧张, 冷静)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u58_s3_p1_q1", "骄傲", "jiāo’ào", "bangga", "u58_s3_p1_opt1",
            [
                ("bangga", "art_trophy_celebration", True),
                ("mandi", "art_clean_bath", False),
                ("mi", "art_food_noodles", False),
                ("mantel", "art_cloth_coat", False),
            ]
        ),
        make_sentence_builder(
            "u58_s3_p1_q2", "Susun kalimat berikut",
            "Orang tua merasa sangat bangga atas keberhasilanmu.",
            "父母 为 你 的 成功 感到 骄傲",
            "Fùmǔ wèi nǐ de chénggōng gǎndào jiāo’ào",
            "父母为你的成功感到骄傲。"
        ),
        make_match_pairs(
            "u58_s3_p1_q3", "u58_s3_p1_m3",
            [
                ("骄傲", "jiāo’ào", "bangga / sombong"),
                ("今后", "jīnhòu", "mulai sekarang / kelak"),
                ("谦虚", "qiānxū", "rendah hati"),
                ("坚持", "jiānchí", "konsisten gigih"),
            ]
        ),
        make_pinyin_keyboard("u58_s3_p1_q4", "骄傲", "jiāo’ào", "bangga / sombong", "jiaoao"),
        make_sentence_builder(
            "u58_s3_p1_q5", "Apa yang Anda dengar?",
            "Mulai sekarang saya akan lebih giat berlatih berbicara Mandarin.",
            "今后 我 会 更加 努力 练习 口语",
            "Jīnhòu wǒ huì gèngjiā nǔlì liànxí kǒuyǔ",
            "今后我会更加努力练习口语。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s3_p1_q6",
            "Kita harus rendah hati dan jangan pernah menjadi sombong.",
            "我们 要 保持 谦虚 千万 不要 骄傲",
            "Wǒmen yào bǎochí qiānxū qiānwàn búyào jiāo’ào",
            "大家 要 保护 环境 千万 不要 浪费",
            "Dàjiā yào bǎohù huánjìng qiānwàn búyào làngfèi",
            "孩子 要 遵守 规则 千万 不要 乱跑",
            "Háizi yào zūnshǒu guīzé qiānwàn búyào luànpǎo",
            "我们要保持谦虚，千万不要骄傲。"
        ),
        make_picture_choice(
            "u58_s3_p1_q7", "今后", "jīnhòu", "mulai sekarang", "u58_s3_p1_opt7",
            [
                ("mulai sekarang", "art_calendar_clock", True),
                ("nenek", "art_fam_grandmother", False),
                ("cangkir", "art_food_cup", False),
                ("sepak bola", "art_sport_soccer", False),
            ]
        ),
        make_pinyin_keyboard("u58_s3_p1_q8", "今后", "jīnhòu", "mulai sekarang / ke depan", "jinhou"),
        make_sentence_builder(
            "u58_s3_p1_q9", "Susun kalimat berikut",
            "Di masa mendatang semoga kerja sama kita semakin lancar.",
            "希望 今后 我们 的 合作 更加 顺利",
            "Xīwàng jīnhòu wǒmen de hézuò gèngjiā shùnlì",
            "希望今后我们的合作更加顺利。"
        ),
        make_match_pairs(
            "u58_s3_p1_q10", "u58_s3_p1_m10",
            [
                ("骄傲", "jiāo’ào", "bangga"),
                ("今后", "jīnhòu", "ke depan kelak"),
                ("口语", "kǒuyǔ", "bahasa lisan"),
                ("顺利", "shùnlì", "lancar mulus"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u58_s3_p2_q1", "紧张", "jǐnzhāng", "gugup tegang", "u58_s3_p2_opt1",
            [
                ("gugup tegang", "art_edu_exam_test", True),
                ("kakek", "art_fam_grandfather", False),
                ("hotel", "art_tour_hotel", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u58_s3_p2_q2", "Susun kalimat berikut",
            "Jangan terlalu gugup, tarik napas dalam-dalam sebelum wawancara.",
            "面试 前 别 太 紧张 深呼吸 一下",
            "Miànshì qián bié tài jǐnzhāng shēnhūxī yíxià",
            "面试前别太紧张，深呼吸一下。"
        ),
        make_match_pairs(
            "u58_s3_p2_q3", "u58_s3_p2_m3",
            [
                ("紧张", "jǐnzhāng", "gugup / tegang"),
                ("冷静", "lěngjìng", "tenang / kepala dingin"),
                ("面试", "miànshì", "wawancara"),
                ("思考", "sīkǎo", "berpikir merenung"),
            ]
        ),
        make_pinyin_keyboard("u58_s3_p2_q4", "紧张", "jǐnzhāng", "gugup / tegang", "jinzhang"),
        make_sentence_builder(
            "u58_s3_p2_q5", "Apa yang Anda dengar?",
            "Menghadapi masalah mendadak kita harus tetap berkepala dingin.",
            "遇到 紧急 情况 必须 保持 冷静",
            "Yùdào jǐnjí qíngkuàng bìxū bǎochí lěngjìng",
            "遇到紧急情况必须保持冷静。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s3_p2_q6",
            "Tenang dulu dan pikirkan pelan-pelan, pasti ada jalan keluar.",
            "先 冷静 下来 慢慢 想 一定 有 办法",
            "Xiān lěngjìng xiàlái mànmàn xiǎng yídìng yǒu bànfǎ",
            "先 休息 一下 喝口 茶 明天 再 出发",
            "Xiān xiūxi yíxià hēkǒu chá míngtiān zài chūfā",
            "先 复习 课文 记好 词 后天 去 考试",
            "Xiān fùxí kèwén jìhǎo cí hòutiān qù kǎoshì",
            "先冷静下来慢慢想，一定有办法。"
        ),
        make_picture_choice(
            "u58_s3_p2_q7", "冷静", "lěngjìng", "tenang dingin", "u58_s3_p2_opt7",
            [
                ("tenang dingin", "art_person_guru", True),
                ("berlari", "art_sport_running", False),
                ("kemeja", "art_cloth_shirt", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u58_s3_p2_q8", "冷静", "lěngjìng", "tenang / berkepala dingin", "lengjing"),
        make_sentence_builder(
            "u58_s3_p2_q9", "Susun kalimat berikut",
            "Suasana babak final hari ini terasa sangat menegangkan.",
            "今天 的 决赛 气氛 非常 紧张",
            "Jīntiān de juésài qìfēn fēicháng jǐnzhāng",
            "今天的决赛气氛非常紧张。"
        ),
        make_match_pairs(
            "u58_s3_p2_q10", "u58_s3_p2_m10",
            [
                ("骄傲", "jiāo’ào", "bangga"),
                ("今后", "jīnhòu", "ke depan"),
                ("紧张", "jǐnzhāng", "gugup tegang"),
                ("冷静", "lěngjìng", "tenang"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 58 (伤心, 失去, 头痛, 羡慕)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u58_s4_p1_q1", "伤心", "shāngxīn", "sedih", "u58_s4_p1_opt1",
            [
                ("sedih", "art_weather_rain", True),
                ("pernikahan", "art_rel_wedding", False),
                ("belajar", "art_edu_study", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_sentence_builder(
            "u58_s4_p1_q2", "Susun kalimat berikut",
            "Mendengar berita sedih itu, dia menangis dengan sangat pilu.",
            "听到 坏 消息 她 伤心 地 哭 了",
            "Tīngdào huài xiāoxi tā shāngxīn de kū le",
            "听到坏消息，她伤心地哭了。"
        ),
        make_match_pairs(
            "u58_s4_p1_q3", "u58_s4_p1_m3",
            [
                ("伤心", "shāngxīn", "sedih / patah hati"),
                ("失去", "shīqù", "kehilangan"),
                ("信心", "xìnxīn", "rasa percaya diri"),
                ("安慰", "ānwèi", "menghibur"),
            ]
        ),
        make_pinyin_keyboard("u58_s4_p1_q4", "伤心", "shāngxīn", "sedih / patah hati", "shangxin"),
        make_sentence_builder(
            "u58_s4_p1_q5", "Apa yang Anda dengar?",
            "Meskipun sekali gagal, jangan sampai kehilangan rasa percaya diri.",
            "即使 失败 了 也 不要 失去 信心",
            "Jíshǐ shībài le yě búyào shīqù xìnxīn",
            "即使失败了，也不要失去信心。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s4_p1_q6",
            "Jangan bersedih lagi, kami semua selalu ada menemanimu.",
            "别 再 伤心 了 我们 都 陪 着 你",
            "Bié zài shāngxīn le wǒmen dōu péi zhe nǐ",
            "快 来 吃饭 吧 饭菜 都 放 在 桌",
            "Kuài lái chīfàn ba fàncài dōu fàng zài zhuō",
            "早 点 睡觉 吧 明天 还 要 去 爬山",
            "Zǎo diǎn shuìjiào ba míngtiān hái yào qù páshān",
            "别再伤心了，我们都陪着你。"
        ),
        make_picture_choice(
            "u58_s4_p1_q7", "失去", "shīqù", "kehilangan", "u58_s4_p1_opt7",
            [
                ("kehilangan", "art_pos_out", True),
                ("piala", "art_trophy_celebration", False),
                ("dokter", "art_person_dokter", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u58_s4_p1_q8", "失去", "shīqù", "kehilangan", "shiqu"),
        make_sentence_builder(
            "u58_s4_p1_q9", "Susun kalimat berikut",
            "Banyak orang baru menghargai waktu setelah kehilangannya.",
            "失去 之后 才 懂得 珍惜 时间",
            "Shīqù zhīhòu cái dǒngde zhēnxī shíjiān",
            "失去之后才懂得珍惜时间。"
        ),
        make_match_pairs(
            "u58_s4_p1_q10", "u58_s4_p1_m10",
            [
                ("伤心", "shāngxīn", "sedih pilu"),
                ("失去", "shīqù", "kehilangan"),
                ("失败", "shībài", "gagal"),
                ("珍惜", "zhēnxī", "menghargai"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u58_s4_p2_q1", "头痛", "tóutòng", "sakit kepala", "u58_s4_p2_opt1",
            [
                ("sakit kepala", "art_person_dokter", True),
                ("melukis", "art_hobby_painting", False),
                ("kereta", "art_trans_train", False),
                ("rok", "art_cloth_skirt", False),
            ]
        ),
        make_sentence_builder(
            "u58_s4_p2_q2", "Susun kalimat berikut",
            "Tadi malam begadang sehingga pagi ini kepala saya agak sakit.",
            "昨晚 没 睡好 今天 有点 头痛",
            "Zuówǎn méi shuìhǎo jīntiān yǒudiǎn tóutòng",
            "昨晚没睡好，今天有点头痛。"
        ),
        make_match_pairs(
            "u58_s4_p2_q3", "u58_s4_p2_m3",
            [
                ("头痛", "tóutòng", "sakit kepala"),
                ("羡慕", "xiànmù", "iri / mengagumi"),
                ("休息", "xiūxi", "beristirahat"),
                ("流利", "liúlì", "lancar fasih"),
            ]
        ),
        make_pinyin_keyboard("u58_s4_p2_q4", "头痛", "tóutòng", "sakit kepala", "toutong"),
        make_sentence_builder(
            "u58_s4_p2_q5", "Apa yang Anda dengar?",
            "Saya sangat mengagumi kemampuan bahasa Mandarinnya yang begitu fasih.",
            "我 很 羡慕 他 流利 的 汉语 水平",
            "Wǒ hěn xiànmù tā liúlì de Hànyǔ shuǐpíng",
            "我很羡慕他流利的汉语水平。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s4_p2_q6",
            "Masalah rumit ini benar-benar membuat saya sakit kepala.",
            "这个 复杂 的 问题 真 让 我 头痛",
            "Zhège fùzá de wèntí zhēn ràng wǒ tóutòng",
            "这座 古老 的 城市 真 让 我 喜爱",
            "Zhèzuò gǔlǎo de chéngshì zhēn ràng wǒ xǐài",
            "这场 精彩 的 演出 真 让 人 难忘",
            "Zhèchǎng jīngcǎi de yǎnchū zhēn ràng rén nánwàng",
            "这个复杂的问题真让我头痛。"
        ),
        make_picture_choice(
            "u58_s4_p2_q7", "羡慕", "xiànmù", "mengagumi", "u58_s4_p2_opt7",
            [
                ("mengagumi", "art_two_friends", True),
                ("buku catatan", "art_edu_notebook", False),
                ("pensil", "art_edu_pen_pencil", False),
                ("panas", "art_weather_hot", False),
            ]
        ),
        make_pinyin_keyboard("u58_s4_p2_q8", "羡慕", "xiànmù", "iri / mengagumi", "xianmu"),
        make_sentence_builder(
            "u58_s4_p2_q9", "Susun kalimat berikut",
            "Semua orang mengagumi keluarga mereka yang begitu harmonis.",
            "大家 都 很 羡慕 她们 幸福 的 家庭",
            "Dàjiā dōu hěn xiànmù tāmen xìngfú de jiātíng",
            "大家都很羡慕她们幸福的家庭。"
        ),
        make_match_pairs(
            "u58_s4_p2_q10", "u58_s4_p2_m10",
            [
                ("伤心", "shāngxīn", "sedih"),
                ("失去", "shīqù", "kehilangan"),
                ("头痛", "tóutòng", "sakit kepala"),
                ("羡慕", "xiànmù", "mengagumi"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 58 (心情, 兴奋, 压, 压力)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u58_s5_p1_q1", "心情", "xīnqíng", "suasana hati", "u58_s5_p1_opt1",
            [
                ("suasana hati", "art_weather_sunny", True),
                ("kantor", "art_work_office", False),
                ("sepatu", "art_cloth_shoes", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_sentence_builder(
            "u58_s5_p1_q2", "Susun kalimat berikut",
            "Cuaca cerah hari ini membuat suasana hati saya sangat gembira.",
            "今天 阳光 灿烂 我 心情 非常 愉快",
            "Jīntiān yángguāng cànlàn wǒ xīnqíng fēicháng yúkuài",
            "今天阳光灿烂，我心情非常愉快。"
        ),
        make_match_pairs(
            "u58_s5_p1_q3", "u58_s5_p1_m3",
            [
                ("心情", "xīnqíng", "suasana hati"),
                ("兴奋", "xīngfèn", "bersemangat gembira"),
                ("愉快", "yúkuài", "riang gembira"),
                ("旅行", "lǚxíng", "berwisata"),
            ]
        ),
        make_pinyin_keyboard("u58_s5_p1_q4", "心情", "xīnqíng", "suasana hati", "xinqing"),
        make_sentence_builder(
            "u58_s5_p1_q5", "Apa yang Anda dengar?",
            "Besok akan pergi bertamasya, anak-anak sangat bersemangat hingga sulit tidur.",
            "明天 要 去 郊游 孩子们 非常 兴奋",
            "Míngtiān yào qù jiāoyóu háizimen fēicháng xīngfèn",
            "明天要去郊游，孩子们非常兴奋。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s5_p1_q6",
            "Saat suasana hati sedang kurang baik, berjalan kaki bisa menenangkan pikiran.",
            "心情 不好 时 出去 散步 能 放松",
            "Xīnqíng bùhǎo shí chūqù sànbù néng fàngsōng",
            "周末 放假 时 去 图书馆 看 历史",
            "Zhōumò fàngjià shí qù túshūguǎn kàn lìshǐ",
            "早上 起床 后 喝 杯 温水 很 健康",
            "Zǎoshang qǐchuáng hòu hē bēi wēnshuǐ hěn jiànkāng",
            "心情不好时，出去散步能放松。"
        ),
        make_picture_choice(
            "u58_s5_p1_q7", "兴奋", "xīngfèn", "gembira semangat", "u58_s5_p1_opt7",
            [
                ("gembira semangat", "art_sport_running", True),
                ("kursi", "art_fam_chair", False),
                ("hujan", "art_weather_rain", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u58_s5_p1_q8", "兴奋", "xīngfèn", "bersemangat / gembira", "xingfen"),
        make_sentence_builder(
            "u58_s5_p1_q9", "Susun kalimat berikut",
            "Mendengar kabar baik itu, semua orang bersorak penuh semangat.",
            "听到 好 消息 大家 兴奋 得 鼓掌",
            "Tīngdào hǎo xiāoxi dàjiā xīngfèn de gǔzhǎng",
            "听到好消息，大家兴奋得鼓掌。"
        ),
        make_match_pairs(
            "u58_s5_p1_q10", "u58_s5_p1_m10",
            [
                ("心情", "xīnqíng", "suasana hati"),
                ("兴奋", "xīngfèn", "bersemangat"),
                ("郊游", "jiāoyóu", "bertamasya"),
                ("鼓掌", "gǔzhǎng", "bertepuk tangan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u58_s5_p2_q1", "压", "yā", "menekan", "u58_s5_p2_opt1",
            [
                ("menekan", "art_pos_down", True),
                ("anak perempuan", "art_child_girl", False),
                ("bunga", "art_nature_flower", False),
                ("tiket", "art_tour_flight_ticket", False),
            ]
        ),
        make_sentence_builder(
            "u58_s5_p2_q2", "Susun kalimat berikut",
            "Tolong letakkan buku untuk menindih kertas agar tidak tertiup angin.",
            "用 书 把 纸 压 住 别 吹跑",
            "Yòng shū bǎ zhǐ yā zhù bié chuīpǎo",
            "用书把纸压住，别吹跑了。"
        ),
        make_match_pairs(
            "u58_s5_p2_q3", "u58_s5_p2_m3",
            [
                ("压", "yā", "menekan / menindih"),
                ("压力", "yālì", "tekanan / stres"),
                ("减轻", "jiǎnqīng", "meringankan"),
                ("动力", "dònglì", "dorongan motivasi"),
            ]
        ),
        make_pinyin_keyboard("u58_s5_p2_q4", "压", "yā", "menekan / membebani", "ya"),
        make_sentence_builder(
            "u58_s5_p2_q5", "Apa yang Anda dengar?",
            "Berolahraga secara teratur dapat meringankan tekanan kerja.",
            "坚持 锻炼 能 有效 减轻 工作 压力",
            "Jiānchí duànliàn néng yǒuxiào jiǎnqīng gōngzuò yālì",
            "坚持锻炼能有效减轻工作压力。",
            is_listening=True
        ),
        make_sentence_choice(
            "u58_s5_p2_q6",
            "Kita harus belajar mengubah tekanan menjadi dorongan semangat.",
            "我们 要 学会 把 压力 变成 动力",
            "Wǒmen yào xuéhuì bǎ yālì biànchéng dònglì",
            "大家 要 记住 把 窗户 全部 关好",
            "Dàjiā yào jìzhù bǎ chuānghu quánbù guānhǎo",
            "同学 要 记得 把 笔记 整理 清楚",
            "Tóngxué yào jìde bǎ bǐjì zhěnglǐ qīngchu",
            "我们要学会把压力变成动力。"
        ),
        make_picture_choice(
            "u58_s5_p2_q7", "压力", "yālì", "tekanan stres", "u58_s5_p2_opt7",
            [
                ("tekanan stres", "art_work_office", True),
                ("makan", "art_action_eat", False),
                ("jam", "art_time_clock", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_pinyin_keyboard("u58_s5_p2_q8", "压力", "yālì", "tekanan / stres", "yali"),
        make_sentence_builder(
            "u58_s5_p2_q9", "Susun kalimat berikut",
            "Jangan memberi diri sendiri tekanan yang terlalu besar.",
            "不要 给 自己 太 大 的 压力",
            "Búyào gěi zìjǐ tài dà de yālì",
            "不要给自己太大的压力。"
        ),
        make_match_pairs(
            "u58_s5_p2_q10", "u58_s5_p2_m10",
            [
                ("放松", "fàngsōng", "bersantai"),
                ("冷静", "lěngjìng", "tenang"),
                ("心情", "xīnqíng", "suasana hati"),
                ("压力", "yālì", "tekanan stres"),
            ]
        ),
    ]
}

base_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

header = """package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
"""

for s_num in range(1, 6):
    file_path = os.path.join(base_dir, f"Bab58Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab58Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab58Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 58 Stage 1 to 5 data files generated successfully!")
