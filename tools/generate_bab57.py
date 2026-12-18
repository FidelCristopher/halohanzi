#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for HaloHanzi Bab 57 Kotlin Data Files (Stage 1 to Stage 5)
BAB 57 (HSK 4): Etika Sosial, Pergaulan & Reputasi (社交礼仪、人际交往与印象)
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
# STAGE 1: Fondasi Kosakata Inti Bab 57 (打招呼, 对方, 干杯, 各)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u57_s1_p1_q1", "打招呼", "dǎzhāohu", "menyapa", "u57_s1_p1_opt1",
            [
                ("menyapa", "art_rel_neighbor", True),
                ("hujan", "art_weather_rain", False),
                ("kereta", "art_trans_train", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u57_s1_p1_q2", "Susun kalimat berikut",
            "Bertemu tetangga di jalan sebaiknya menyapa dengan ramah.",
            "路上 遇到 邻居 应该 主动 打招呼",
            "Lùshang yùdào línjū yīnggāi zhǔdòng dǎzhāohu",
            "路上遇到邻居应该主动打招呼。"
        ),
        make_match_pairs(
            "u57_s1_p1_q3", "u57_s1_p1_m3",
            [
                ("打招呼", "dǎ zhāohu", "menyapa"),
                ("对方", "duìfāng", "pihak lawan / rekan"),
                ("主动", "zhǔdòng", "berinisiatif"),
                ("意见", "yìjiàn", "pendapat saran"),
            ]
        ),
        make_pinyin_keyboard("u57_s1_p1_q4", "打招呼", "dǎ zhāohu", "menyapa / memberi salam", "dazhaohu"),
        make_sentence_builder(
            "u57_s1_p1_q5", "Apa yang Anda dengar?",
            "Saat berbicara kita perlu mendengarkan pendapat pihak lawan dengan saksama.",
            "交流 时 要 认真 听 对方 的 意见",
            "Jiāoliú shí yào rènzhēn tīng duìfāng de yìjiàn",
            "交流时要认真听对方的意见。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s1_p1_q6",
            "Dia tersenyum melambaikan tangan menyapa saya dari jauh.",
            "他 微笑 着 远远 向 我 打招呼",
            "Tā wēixiào zhe yuǎnyuǎn xiàng wǒ dǎzhāohu",
            "她 认真 地 慢慢 翻阅 这 本 书",
            "Tā rènzhēn de mànmàn fānyuè zhè běn shū",
            "我 仔细 地 反复 检查 今 天 作业",
            "Wǒ zǐxì de fǎnfù jiǎnchá jīn tiān zuòyè",
            "他微笑着远远向我打招呼。"
        ),
        make_picture_choice(
            "u57_s1_p1_q7", "对方", "duìfāng", "pihak rekan", "u57_s1_p1_opt7",
            [
                ("pihak rekan", "art_two_friends", True),
                ("mobil", "art_trans_car", False),
                ("sekolah", "art_edu_school", False),
                ("jam", "art_time_clock", False),
            ]
        ),
        make_pinyin_keyboard("u57_s1_p1_q8", "对方", "duìfāng", "pihak lain / rekan", "duifang"),
        make_sentence_builder(
            "u57_s1_p1_q9", "Susun kalimat berikut",
            "Kami sudah memahami gagasan dan rencana pihak lawan.",
            "我们 已经 了解 了 对方 的 计划",
            "Wǒmen yǐjīng liǎojiě le duìfāng de jìhuà",
            "我们已经了解了对方的计划。"
        ),
        make_match_pairs(
            "u57_s1_p1_q10", "u57_s1_p1_m10",
            [
                ("打招呼", "dǎ zhāohu", "menyapa"),
                ("对方", "duìfāng", "pihak lain"),
                ("微笑", "wēixiào", "tersenyum"),
                ("交流", "jiāoliú", "berkomunikasi"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u57_s1_p2_q1", "干杯", "gānbēi", "bersulang", "u57_s1_p2_opt1",
            [
                ("bersulang", "art_food_cup", True),
                ("tidur", "art_action_sleep", False),
                ("dokter", "art_person_dokter", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_sentence_builder(
            "u57_s1_p2_q2", "Susun kalimat berikut",
            "Mari kita bersama-sama bersulang demi persahabatan kita.",
            "让 我们 为 我们 的 友谊 干杯",
            "Ràng wǒmen wèi wǒmen de yǒuyì gānbēi",
            "让我们为我们的友谊干杯！"
        ),
        make_match_pairs(
            "u57_s1_p2_q3", "u57_s1_p2_m3",
            [
                ("干杯", "gānbēi", "bersulang"),
                ("各", "gè", "masing-masing / setiap"),
                ("代表", "dàibiǎo", "perwakilan"),
                ("特色", "tèsè", "ciri khas"),
            ]
        ),
        make_pinyin_keyboard("u57_s1_p2_q4", "干杯", "gānbēi", "bersulang / bersorak", "ganbei"),
        make_sentence_builder(
            "u57_s1_p2_q5", "Apa yang Anda dengar?",
            "Masakan dari berbagai daerah masing-masing memiliki ciri khasnya.",
            "各地 的 美食 各 有 特色",
            "Gèdì de měishí gè yǒu tèsè",
            "各地的美食各有特色。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s1_p2_q6",
            "Setiap negara memiliki adat dan budaya yang unik.",
            "各国 都 有 自己 独特 的 文化",
            "Gèguó dōu yǒu zìjǐ dútè de wénhuà",
            "今天 早上 天气 十分 温暖 明朗",
            "Jīntiān zǎoshang tiānqì shífēn wēnnuǎn mínglǎng",
            "周末 大家 一起 前往 公园 散步",
            "Zhōumò dàjiā yìqǐ qiánwǎng gōngyuán sànbù",
            "各国都有自己独特的文化。"
        ),
        make_picture_choice(
            "u57_s1_p2_q7", "各", "gè", "masing-masing", "u57_s1_p2_opt7",
            [
                ("masing-masing", "art_edu_classroom", True),
                ("hotel", "art_tour_hotel", False),
                ("dingin", "art_weather_cold", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_pinyin_keyboard("u57_s1_p2_q8", "各", "gè", "masing-masing / setiap", "ge"),
        make_sentence_builder(
            "u57_s1_p2_q9", "Susun kalimat berikut",
            "Semua orang mengangkat gelas bersulang merayakan keberhasilan.",
            "大家 举杯 干杯 庆祝 成功",
            "Dàjiā jǔbēi gānbēi qìngzhù chénggōng",
            "大家举杯干杯庆祝成功。"
        ),
        make_match_pairs(
            "u57_s1_p2_q10", "u57_s1_p2_m10",
            [
                ("打招呼", "dǎ zhāohu", "menyapa"),
                ("对方", "duìfāng", "pihak rekan"),
                ("干杯", "gānbēi", "bersulang"),
                ("各", "gè", "masing-masing"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 57 (各位, 害羞, 聚, 聚餐)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u57_s2_p1_q1", "各位", "gèwèi", "hadirin sekalian", "u57_s2_p1_opt1",
            [
                ("hadirin sekalian", "art_work_gentleman", True),
                ("kakek", "art_fam_grandfather", False),
                ("bunga", "art_nature_flower", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u57_s2_p1_q2", "Susun kalimat berikut",
            "Selamat datang hadirin sekalian di acara malam ini.",
            "欢迎 各位 参加 今晚 的 晚会",
            "Huānyíng gèwèi cānjiā jīnwǎn de wǎnhuì",
            "欢迎各位参加今晚的晚会。"
        ),
        make_match_pairs(
            "u57_s2_p1_q3", "u57_s2_p1_m3",
            [
                ("各位", "gèwèi", "hadirin sekalian"),
                ("害羞", "hàixiū", "malu / pemalu"),
                ("欢迎", "huānyíng", "selamat datang"),
                ("紧张", "jǐnzhāng", "gugup tegang"),
            ]
        ),
        make_pinyin_keyboard("u57_s2_p1_q4", "各位", "gèwèi", "semuanya (sapaan hormat)", "gewei"),
        make_sentence_builder(
            "u57_s2_p1_q5", "Apa yang Anda dengar?",
            "Adik perempuan agak pemalu saat pertama kali naik panggung.",
            "妹妹 第一次 上台 有点 害羞",
            "Mèimei dìyīcì shàngtái yǒudiǎn hàixiū",
            "妹妹第一次上台有点害羞。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s2_p1_q6",
            "Terima kasih kepada hadirin sekalian yang telah meluangkan waktu datang.",
            "感谢 各位 朋友 抽出 时间 到来",
            "Gǎnxiè gèwèi péngyou chōuchū shíjiān dàolái",
            "希望 明天 天气 保持 晴朗 暖和",
            "Xīwàng míngtiān tiānqì bǎochí qínglǎng nuǎnhuo",
            "准备 这场 比赛 花了 很多 精力",
            "Zhǔnbèi zhèchǎng bǐsài huāle hěnduō jīnglì",
            "感谢各位朋友抽出时间到来。"
        ),
        make_picture_choice(
            "u57_s2_p1_q7", "害羞", "hàixiū", "pemalu", "u57_s2_p1_opt7",
            [
                ("pemalu", "art_child_girl", True),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u57_s2_p1_q8", "害羞", "hàixiū", "malu / pemalu", "haixiu"),
        make_sentence_builder(
            "u57_s2_p1_q9", "Susun kalimat berikut",
            "Jangan malu, silakan berbicara dengan percaya diri.",
            "别 害羞 请 大方 地 表达 想法",
            "Bié hàixiū qǐng dàfang de biǎodá xiǎngfǎ",
            "别害羞，请大方地表达想法。"
        ),
        make_match_pairs(
            "u57_s2_p1_q10", "u57_s2_p1_m10",
            [
                ("各位", "gèwèi", "hadirin sekalian"),
                ("害羞", "hàixiū", "pemalu"),
                ("大方", "dàfang", "luwes percaya diri"),
                ("上台", "shàngtái", "naik panggung"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u57_s2_p2_q1", "聚", "jù", "berkumpul", "u57_s2_p2_opt1",
            [
                ("berkumpul", "art_two_friends", True),
                ("kursi", "art_fam_chair", False),
                ("cerah", "art_weather_sunny", False),
                ("buku", "art_edu_book_chinese", False),
            ]
        ),
        make_sentence_builder(
            "u57_s2_p2_q2", "Susun kalimat berikut",
            "Hari libur seluruh keluarga berkumpul bersama terasa sangat hangat.",
            "节假日 全家 聚 在 一起 很 温暖",
            "Jiéjiàrì quánjiā jù zài yìqǐ hěn wēnnuǎn",
            "节假日全家聚在一起很温暖。"
        ),
        make_match_pairs(
            "u57_s2_p2_q3", "u57_s2_p2_m3",
            [
                ("聚", "jù", "berkumpul"),
                ("聚餐", "jùcān", "makan bersama"),
                ("同事", "tóngshì", "rekan kerja"),
                ("热闹", "rènao", "ramai meriah"),
            ]
        ),
        make_pinyin_keyboard("u57_s2_p2_q4", "聚", "jù", "berkumpul", "ju"),
        make_sentence_builder(
            "u57_s2_p2_q5", "Apa yang Anda dengar?",
            "Jumat malam rekan satu tim akan mengadakan makan malam bersama.",
            "星期五 晚上 团队 一起 去 聚餐",
            "Xīngqīwǔ wǎnshang tuánduì yìqǐ qù jùcān",
            "星期五晚上团队一起去聚餐。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s2_p2_q6",
            "Makan bersama hari ini sangat meriah dan semua orang bergembira.",
            "今天 的 聚餐 非常 热闹 大家 很 开心",
            "Jīntiān de jùcān fēicháng rènao dàjiā hěn kāixīn",
            "昨天 的 考试 题目 简单 大家 都 及格",
            "Zuótiān de kǎoshì tímù jiǎndān dàjiā dōu jígé",
            "明天 的 航班 准时 起飞 乘客 请 登机",
            "Míngtiān de hángbān zhǔnshí qǐfēi chéngkè qǐng dēngjī",
            "今天的聚餐非常热闹，大家很开心。"
        ),
        make_picture_choice(
            "u57_s2_p2_q7", "聚餐", "jùcān", "makan bersama", "u57_s2_p2_opt7",
            [
                ("makan bersama", "art_action_eat", True),
                ("belajar", "art_edu_study", False),
                ("panas", "art_weather_hot", False),
                ("tiket", "art_tour_flight_ticket", False),
            ]
        ),
        make_pinyin_keyboard("u57_s2_p2_q8", "聚餐", "jùcān", "makan malam bersama", "jucan"),
        make_sentence_builder(
            "u57_s2_p2_q9", "Susun kalimat berikut",
            "Teman-teman lama lama tidak bertemu, mari berkumpul akhir pekan ini.",
            "老 朋友 好久 不见 周末 聚 一聚",
            "Lǎo péngyou hǎojiǔ bújiàn zhōumò jù yíjù",
            "老朋友好久不见，周末聚一聚吧。"
        ),
        make_match_pairs(
            "u57_s2_p2_q10", "u57_s2_p2_m10",
            [
                ("各位", "gèwèi", "hadirin sekalian"),
                ("害羞", "hàixiū", "pemalu"),
                ("聚", "jù", "berkumpul"),
                ("聚餐", "jùcān", "makan bersama"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 57 (聚会, 客气, 礼貌, 联系)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u57_s3_p1_q1", "聚会", "jùhuì", "acara kumpul", "u57_s3_p1_opt1",
            [
                ("acara kumpul", "art_rel_wedding", True),
                ("mandi", "art_clean_bath", False),
                ("sepatu", "art_cloth_shoes", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_sentence_builder(
            "u57_s3_p1_q2", "Susun kalimat berikut",
            "Akhir pekan ini kami mengadakan acara reuni teman kelas.",
            "这个 周末 我们 举办 同学 聚会",
            "Zhège zhōumò wǒmen jǔbàn tóngxué jùhuì",
            "这个周末我们举办同学聚会。"
        ),
        make_match_pairs(
            "u57_s3_p1_q3", "u57_s3_p1_m3",
            [
                ("聚会", "jùhuì", "pertemuan / pesta"),
                ("客气", "kèqi", "sungkan / sopan"),
                ("举办", "jǔbàn", "mengadakan"),
                ("帮忙", "bāngmáng", "membantu"),
            ]
        ),
        make_pinyin_keyboard("u57_s3_p1_q4", "聚会", "jùhuì", "pertemuan / acara kumpul", "juhui"),
        make_sentence_builder(
            "u57_s3_p1_q5", "Apa yang Anda dengar?",
            "Kita semua teman baik, tidak usah sungkan.",
            "我们 都 是 好 朋友 不用 客气",
            "Wǒmen dōu shì hǎo péngyou búyòng kèqi",
            "我们都是好朋友，不用客气。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s3_p1_q6",
            "Kamu terlalu sungkan, membantu sedikit hal ini sudah semestinya.",
            "你 太 客气 了 帮 这点 忙 是 应该 的",
            "Nǐ tài kèqi le bāng zhèdiǎn máng shì yīnggāi de",
            "他 很 认真 地 看 完了 这本 历史 小说",
            "Tā hěn rènzhēn de kàn wánle zhèběn lìshǐ xiǎoshuō",
            "她 在 公园 里 拍 了 很多 美丽 照片",
            "Tā zài gōngyuán lǐ pāi le hěnduō měilì zhàopiàn",
            "你太客气了，帮这点忙是应该的。"
        ),
        make_picture_choice(
            "u57_s3_p1_q7", "客气", "kèqi", "sopan sungkan", "u57_s3_p1_opt7",
            [
                ("sopan sungkan", "art_rel_care", True),
                ("berlari", "art_sport_running", False),
                ("mi", "art_food_noodles", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u57_s3_p1_q8", "客气", "kèqi", "sopan / sungkan", "keqi"),
        make_sentence_builder(
            "u57_s3_p1_q9", "Susun kalimat berikut",
            "Dalam pertemuan itu kami berkenalan dengan banyak teman baru.",
            "在 聚会 上 我们 认识 了 新 朋友",
            "Zài jùhuì shang wǒmen rènshi le xīn péngyou",
            "在聚会上我们认识了新朋友。"
        ),
        make_match_pairs(
            "u57_s3_p1_q10", "u57_s3_p1_m10",
            [
                ("聚会", "jùhuì", "acara kumpul"),
                ("客气", "kèqi", "sopan sungkan"),
                ("认识", "rènshi", "berkenalan"),
                ("同学", "tóngxué", "teman sekelas"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u57_s3_p2_q1", "礼貌", "lǐmào", "kesopanan", "u57_s3_p2_opt1",
            [
                ("kesopanan", "art_person_guru", True),
                ("kamar", "art_fam_room", False),
                ("tas", "art_cloth_bag", False),
                ("musik", "art_digi_music_sing", False),
            ]
        ),
        make_sentence_builder(
            "u57_s3_p2_q2", "Susun kalimat berikut",
            "Anak ini berbicara kepada orang yang lebih tua sangat sopan.",
            "这个 孩子 对 长辈 说话 很 有 礼貌",
            "Zhège háizi duì zhǎngbèi shuōhuà hěn yǒu lǐmào",
            "这个孩子对长辈说话很有礼貌。"
        ),
        make_match_pairs(
            "u57_s3_p2_q3", "u57_s3_p2_m3",
            [
                ("礼貌", "lǐmào", "sopan / kesopanan"),
                ("联系", "liánxì", "menghubungi"),
                ("长辈", "zhǎngbèi", "orang lebih tua"),
                ("保持", "bǎochí", "menjaga tetap"),
            ]
        ),
        make_pinyin_keyboard("u57_s3_p2_q4", "礼貌", "lǐmào", "kesopanan / sopan", "limao"),
        make_sentence_builder(
            "u57_s3_p2_q5", "Apa yang Anda dengar?",
            "Setelah lulus kuliah, kita harus tetap menjaga kontak satu sama lain.",
            "毕业 后 我们 要 经常 保持 联系",
            "Bìyè hòu wǒmen yào jīngcháng bǎochí liánxì",
            "毕业后我们要经常保持联系。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s3_p2_q6",
            "Jika ada pertanyaan silakan hubungi saya lewat telepon kapan saja.",
            "有 问题 请 随时 打电话 联系 我",
            "Yǒu wèntí qǐng suíshí dǎdiànhuà liánxì wǒ",
            "下 周末 我 打算 坐高铁 去看 海",
            "Xià zhōumò wǒ dǎsuàn zuògāotiě qùkàn hǎi",
            "这 餐厅 的 烤鸭 味道 十分 美味",
            "Zhè cāntīng de kǎoyā wèidào shífēn měiwèi",
            "有问题请随时打电话联系我。"
        ),
        make_picture_choice(
            "u57_s3_p2_q7", "联系", "liánxì", "menghubungi", "u57_s3_p2_opt7",
            [
                ("menghubungi", "art_two_friends", True),
                ("hujan", "art_weather_rain", False),
                ("mantel", "art_cloth_coat", False),
                ("cangkir", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u57_s3_p2_q8", "联系", "liánxì", "menghubungi / kontak", "lianxi"),
        make_sentence_builder(
            "u57_s3_p2_q9", "Susun kalimat berikut",
            "Menjaga kesopanan adalah kebiasaan yang sangat baik.",
            "讲 礼貌 是 一种 非常 好 的 习惯",
            "Jiǎng lǐmào shì yìzhǒng fēicháng hǎo de xíguàn",
            "讲礼貌是一种非常好的习惯。"
        ),
        make_match_pairs(
            "u57_s3_p2_q10", "u57_s3_p2_m10",
            [
                ("聚会", "jùhuì", "acara kumpul"),
                ("客气", "kèqi", "sungkan"),
                ("礼貌", "lǐmào", "kesopanan"),
                ("联系", "liánxì", "menghubungi"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 57 (目前, 敲, 扔, 熟悉)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u57_s4_p1_q1", "目前", "mùqián", "saat ini", "u57_s4_p1_opt1",
            [
                ("saat ini", "art_calendar_clock", True),
                ("nenek", "art_fam_grandmother", False),
                ("kemeja", "art_cloth_shirt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u57_s4_p1_q2", "Susun kalimat berikut",
            "Saat ini perkembangan proyek berjalan dengan sangat lancar.",
            "目前 这个 项目 进展 得 非常 顺利",
            "Mùqián zhège xiàngmù jìnzhǎn de fēicháng shùnlì",
            "目前这个项目进展得非常顺利。"
        ),
        make_match_pairs(
            "u57_s4_p1_q3", "u57_s4_p1_m3",
            [
                ("目前", "mùqián", "saat ini"),
                ("敲", "qiāo", "mengetuk"),
                ("顺利", "shùnlì", "lancar sukses"),
                ("轻轻", "qīngqīng", "dengan pelan"),
            ]
        ),
        make_pinyin_keyboard("u57_s4_p1_q4", "目前", "mùqián", "saat ini / sekarang", "muqian"),
        make_sentence_builder(
            "u57_s4_p1_q5", "Apa yang Anda dengar?",
            "Sebelum masuk kantor sebaiknya mengetuk pintu terlebih dahulu.",
            "进 办公室 前 最好 先 敲 门",
            "Jìn bàngōngshì qián zuìhǎo xiān qiāo mén",
            "进办公室前最好先敲门。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s4_p1_q6",
            "Di luar ada seseorang yang sedang mengetuk pintu dengan pelan.",
            "外面 有 人 正在 轻轻 敲 门",
            "Wàimiàn yǒu rén zhèngzài qīngqīng qiāo mén",
            "公园 里 孩子 正在 开心 放 风筝",
            "Gōngyuán lǐ háizi zhèngzài kāixīn fàng fēngzheng",
            "教室 里 学生 正在 认真 做 笔记",
            "Jiàoshì lǐ xuésheng zhèngzài rènzhēn zuò bǐjì",
            "外面有人正在轻轻敲门。"
        ),
        make_picture_choice(
            "u57_s4_p1_q7", "敲", "qiāo", "mengetuk", "u57_s4_p1_opt7",
            [
                ("mengetuk", "art_fam_home", True),
                ("ujian", "art_edu_exam_test", False),
                ("sehat", "art_med_healthy", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u57_s4_p1_q8", "敲", "qiāo", "mengetuk", "qiao"),
        make_sentence_builder(
            "u57_s4_p1_q9", "Susun kalimat berikut",
            "Saat ini dia bekerja di sebuah perusahaan teknologi di Beijing.",
            "她 目前 在 北京 一家 公司 工作",
            "Tā mùqián zài Běijīng yìjiā gōngsī gōngzuò",
            "她目前在北京一家公司工作。"
        ),
        make_match_pairs(
            "u57_s4_p1_q10", "u57_s4_p1_m10",
            [
                ("目前", "mùqián", "saat ini"),
                ("敲", "qiāo", "mengetuk"),
                ("进展", "jìnzhǎn", "perkembangan"),
                ("办公室", "bàngōngshì", "ruang kantor"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u57_s4_p2_q1", "扔", "rēng", "membuang", "u57_s4_p2_opt1",
            [
                ("membuang", "art_pos_out", True),
                ("anak laki-laki", "art_child_boy", False),
                ("buku catatan", "art_edu_notebook", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_sentence_builder(
            "u57_s4_p2_q2", "Susun kalimat berikut",
            "Jangan membuang sampah sembarangan di tempat umum.",
            "不要 在 公共 场所 乱 扔 垃圾",
            "Búyào zài gōnggòng chǎngsuǒ luàn rēng lājī",
            "不要在公共场所乱扔垃圾。"
        ),
        make_match_pairs(
            "u57_s4_p2_q3", "u57_s4_p2_m3",
            [
                ("扔", "rēng", "melempar / membuang"),
                ("熟悉", "shúxi", "akrab / mengenal baik"),
                ("垃圾", "lājī", "sampah"),
                ("环境", "huánjìng", "lingkungan"),
            ]
        ),
        make_pinyin_keyboard("u57_s4_p2_q4", "扔", "rēng", "melempar / membuang", "reng"),
        make_sentence_builder(
            "u57_s4_p2_q5", "Apa yang Anda dengar?",
            "Dia sudah sangat mengenal lingkungan sekitar kampus ini.",
            "她 对 学校 周围 的 环境 很 熟悉",
            "Tā duì xuéxiào zhōuwéi de huánjìng hěn shúxi",
            "她对学校周围的环境很熟悉。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s4_p2_q6",
            "Suara lagu ini terdengar sangat akrab di telinga saya.",
            "这首 歌 的 旋律 听起来 非常 熟悉",
            "Zhèshǒu gē de xuánlǜ tīngqǐlái fēicháng shúxi",
            "这部 电影 的 画面 看起来 十分 精彩",
            "Zhèbù diànyǐng de huàmiàn kànqǐlái shífēn jīngcǎi",
            "这盘 菜 的 味道 尝起来 格外 鲜美",
            "Zhèpán cài de wèidào chángqǐlái géwài xiānměi",
            "这首歌的旋律听起来非常熟悉。"
        ),
        make_picture_choice(
            "u57_s4_p2_q7", "熟悉", "shúxi", "mengenal baik", "u57_s4_p2_opt7",
            [
                ("mengenal baik", "art_rel_neighbor", True),
                ("melukis", "art_hobby_painting", False),
                ("pensil", "art_edu_pen_pencil", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_pinyin_keyboard("u57_s4_p2_q8", "熟悉", "shúxi", "mengenal dengan baik", "shuxi"),
        make_sentence_builder(
            "u57_s4_p2_q9", "Susun kalimat berikut",
            "Tolong buang botol kosong ini ke dalam tempat sampah.",
            "请 把 空 瓶子 扔 进 垃圾桶",
            "Qǐng bǎ kōng píngzi rēng jìn lājītǒng",
            "请把空瓶子扔进垃圾桶。"
        ),
        make_match_pairs(
            "u57_s4_p2_q10", "u57_s4_p2_m10",
            [
                ("目前", "mùqián", "saat ini"),
                ("敲", "qiāo", "mengetuk"),
                ("扔", "rēng", "membuang"),
                ("熟悉", "shúxi", "akrab dikenal"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 57 (往往, 邀请, 印象, 尊重)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u57_s5_p1_q1", "往往", "wǎngwǎng", "sering kali", "u57_s5_p1_opt1",
            [
                ("sering kali", "art_cal_week_cycle", True),
                ("dokter", "art_person_dokter", False),
                ("mobil", "art_trans_car", False),
                ("rok", "art_cloth_skirt", False),
            ]
        ),
        make_sentence_builder(
            "u57_s5_p1_q2", "Susun kalimat berikut",
            "Orang yang sopan sering kali lebih mudah mendapatkan kepercayaan.",
            "有 礼貌 的 人 往往 容易 获得 信任",
            "Yǒu lǐmào de rén wǎngwǎng róngyì huòdé xìnrèn",
            "有礼貌的人往往容易获得信任。"
        ),
        make_match_pairs(
            "u57_s5_p1_q3", "u57_s5_p1_m3",
            [
                ("往往", "wǎngwǎng", "sering kali / kerap"),
                ("邀请", "yāoqǐng", "mengundang"),
                ("信任", "xìnrèn", "kepercayaan"),
                ("做客", "zuòkè", "bertamu"),
            ]
        ),
        make_pinyin_keyboard("u57_s5_p1_q4", "往往", "wǎngwǎng", "sering kali / kerap", "wangwang"),
        make_sentence_builder(
            "u57_s5_p1_q5", "Apa yang Anda dengar?",
            "Dia dengan ramah mengundang kami bertamu ke rumahnya akhir pekan ini.",
            "她 热情 地 邀请 我们 周末 去 做客",
            "Tā rèqíng de yāoqǐng wǒmen zhōumò qù zuòkè",
            "她热情地邀请我们周末去做客。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s5_p1_q6",
            "Terima kasih atas undangan hangat Anda pada jamuan makan malam ini.",
            "非常 感谢 您 邀请 我 参加 晚宴",
            "Fēicháng gǎnxiè nín yāoqǐng wǒ cānjiā wǎnyàn",
            "今天 下午 我们 准备 前往 车站 买票",
            "Jīntiān xiàwǔ wǒmen zhǔnbèi qiánwǎng chēzhàn mǎipiào",
            "周末 晚上 大家 喜欢 在家 观看 球赛",
            "Zhōumò wǎnshang dàjiā xǐhuan zàijiā guānkàn qiúsài",
            "非常感谢您邀请我参加晚宴。"
        ),
        make_picture_choice(
            "u57_s5_p1_q7", "邀请", "yāoqǐng", "mengundang", "u57_s5_p1_opt7",
            [
                ("mengundang", "art_two_friends", True),
                ("paman", "art_rel_uncle", False),
                ("kue", "art_food_cake", False),
                ("jam", "art_time_clock", False),
            ]
        ),
        make_pinyin_keyboard("u57_s5_p1_q8", "邀请", "yāoqǐng", "mengundang", "yaoqing"),
        make_sentence_builder(
            "u57_s5_p1_q9", "Susun kalimat berikut",
            "Berhasilnya sebuah rencana sering kali membutuhkan kerja sama tim.",
            "成功 往往 需要 整个 团队 的 合作",
            "Chénggōng wǎngwǎng xūyào zhěnggè tuánduì de hézuò",
            "成功往往需要整个团队的合作。"
        ),
        make_match_pairs(
            "u57_s5_p1_q10", "u57_s5_p1_m10",
            [
                ("往往", "wǎngwǎng", "sering kali"),
                ("邀请", "yāoqǐng", "mengundang"),
                ("合作", "hézuò", "kerja sama"),
                ("热情", "rèqíng", "hangat ramah"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u57_s5_p2_q1", "印象", "yìnxiàng", "kesan", "u57_s5_p2_opt1",
            [
                ("kesan", "art_body_face", True),
                ("kantor", "art_work_office", False),
                ("hujan", "art_weather_rain", False),
                ("piala", "art_trophy_celebration", False),
            ]
        ),
        make_sentence_builder(
            "u57_s5_p2_q2", "Susun kalimat berikut",
            "Kota yang indah ini meninggalkan kesan mendalam bagi kami.",
            "这座 美丽 的 城市 给 我们 留下 深刻 印象",
            "Zhèzuò měilì de chéngshì gěi wǒmen liúxià shēnkè yìnxiàng",
            "这座美丽的城市给我们留下深刻印象。"
        ),
        make_match_pairs(
            "u57_s5_p2_q3", "u57_s5_p2_m3",
            [
                ("印象", "yìnxiàng", "kesan"),
                ("尊重", "zūnzhòng", "menghormati"),
                ("深刻", "shēnkè", "mendalam"),
                ("习惯", "xíguàn", "kebiasaan adat"),
            ]
        ),
        make_pinyin_keyboard("u57_s5_p2_q4", "印象", "yìnxiàng", "kesan", "yinxiang"),
        make_sentence_builder(
            "u57_s5_p2_q5", "Apa yang Anda dengar?",
            "Kita seharusnya menghormati budaya dan kebiasaan setiap orang.",
            "我们 应该 尊重 每个人 的 文化 习惯",
            "Wǒmen yīnggāi zūnzhòng měigèrén de wénhuà xíguàn",
            "我们应该尊重每个人的文化习惯。",
            is_listening=True
        ),
        make_sentence_choice(
            "u57_s5_p2_q6",
            "Saling menghormati adalah fondasi utama dalam pergaulan yang harmonis.",
            "互相 尊重 是 友好 交往 的 重要 基础",
            "Hùxiāng zūnzhòng shì yǒuhǎo jiāowǎng de zhòngyào jīchǔ",
            "每天 锻炼 是 保持 健康 的 有效 方法",
            "Měitiān duànliàn shì bǎochí jiànkāng de yǒuxiào fāngfǎ",
            "认真 预习 是 提高 成绩 的 关键 步骤",
            "Rènzhēn yùxí shì tígāo chéngjì de guānjiàn bùzhòu",
            "互相尊重是友好交往的重要基础。"
        ),
        make_picture_choice(
            "u57_s5_p2_q7", "尊重", "zūnzhòng", "menghormati", "u57_s5_p2_opt7",
            [
                ("menghormati", "art_rel_care", True),
                ("murid", "art_person_murid", False),
                ("nasi", "art_food_rice", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_pinyin_keyboard("u57_s5_p2_q8", "尊重", "zūnzhòng", "menghormati / menghargai", "zunzhong"),
        make_sentence_builder(
            "u57_s5_p2_q9", "Susun kalimat berikut",
            "Senyum ramahnya meninggalkan kesan pertama yang sangat baik.",
            "她的 微笑 留下 了 很 好 的 第一 印象",
            "Tāde wēixiào liúxià le hěn hǎo de dìyī yìnxiàng",
            "她的微笑留下了很好的第一印象。"
        ),
        make_match_pairs(
            "u57_s5_p2_q10", "u57_s5_p2_m10",
            [
                ("礼貌", "lǐmào", "kesopanan"),
                ("邀请", "yāoqǐng", "mengundang"),
                ("印象", "yìnxiàng", "kesan"),
                ("尊重", "zūnzhòng", "menghormati"),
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
    file_path = os.path.join(base_dir, f"Bab57Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab57Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab57Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 57 Stage 1 to 5 data files generated successfully!")
