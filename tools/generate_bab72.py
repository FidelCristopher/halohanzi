#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 72 Kotlin Data Files (Stage 1 to Stage 5)
BAB 72: Keuangan Pribadi, Bank & Anggaran (理财储蓄、银行金融与预算)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-16):
- Rule 8: Zero duplicate iconRes within one PICTURE_CHOICE exercise
- Rule 10: Listening exercises ("Apa yang Anda dengar?") must have illustrationRes = 0
- Rule 13 & 14: Zero emoji (""), zero generic placeholders, 100% 2D cartoon art_*.webp assets
- Rule 15: Zero competitor/reference naming
- Rule 16: Strict 1:1 Hanzi-Pinyin token symmetry & clean wordChips (no stray punctuation chips)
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


def check_tokens(h, p, is_builder=False):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"
    if is_builder:
        stray = {"，", "。", "？", "！", ",", ".", "?", "!"}
        for t in h_tokens:
            assert t not in stray, f"Rule 16 violation: stray punctuation chip '{t}' in '{h}'"


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin, is_builder=True)
    h_tokens = [t for t in hanzi.split() if t.strip()]
    p_tokens = [t for t in pinyin.split() if t.strip()]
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
    assert len(drawables) == len(set(drawables)), f"Rule 8 violation in {ex_id}: {drawables}"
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
# STAGE 1: Fondasi Kosakata Inti Bab 72 (各地, 故意, 换乘, 获取)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u72_s1_p1_q1", "各地", "gèdì", "berbagai tempat", "u72_s1_p1_opt1",
            [
                ("berbagai tempat", "art_tour_travel", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u72_s1_p1_q2", "Susun kalimat berikut",
            "Bank ini memiliki cabang layanan di berbagai tempat seluruh negeri.",
            "这家 银行 在 全国 各地 都 设有 分行",
            "Zhèjiā yínháng zài quánguó gèdì dōu shèyǒu fēnháng",
            "这家银行在全国各地都设有分行。"
        ),
        make_match_pairs(
            "u72_s1_p1_q3", "u72_s1_p1_m3",
            [
                ("各地", "gèdì", "berbagai tempat"),
                ("故意", "gùyì", "sengaja"),
                ("银行", "yínháng", "bank"),
                ("原谅", "yuánliàng", "memaafkan"),
            ]
        ),
        make_pinyin_keyboard("u72_s1_p1_q4", "各地", "gèdì", "berbagai tempat", "gedi"),
        make_sentence_builder(
            "u72_s1_p1_q5", "Apa yang Anda dengar?",
            "Maaf, saya tidak sengaja terlambat datang ke pertemuan ini.",
            "真 对不起 我 绝对 不是 故意 迟到 的",
            "Zhēn duìbuqǐ wǒ juéduì búshì gùyì chídào de",
            "真对不起，我绝对不是故意迟到的。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s1_p1_q6",
            "Pameran keuangan tahun ini menarik tamu dari berbagai daerah.",
            "今年 的 金融 展会 吸引 了 各地 宾客 。",
            "Jīnnián de jīnróng zhǎnhuì xīyǐn le gèdì bīnkè .",
            "昨天 的 足球 比赛 结束 得 非常 顺利 。",
            "Zuótiān de zúqiú bǐsài jiéshù de fēicháng shùnlì .",
            "周末 的 社区 图书馆 开放 到 晚上 九点 。",
            "Zhōumò de shèqū túshūguǎn kāifàng dào wǎnshang jiǔdiǎn .",
            "今年的金融展会吸引了各地宾客。"
        ),
        make_picture_choice(
            "u72_s1_p1_q7", "故意", "gùyì", "sengaja", "u72_s1_p1_opt7",
            [
                ("sengaja", "art_body_face", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u72_s1_p1_q8", "故意", "gùyì", "sengaja", "guyi"),
        make_sentence_builder(
            "u72_s1_p1_q9", "Susun kalimat berikut",
            "Adik tidak sengaja memecahkan gelas, jangan terlalu marah padanya.",
            "弟弟 不是 故意 打碎 杯子 的 别 生气",
            "Dìdi búshì gùyì dǎsuì bēizi de bié shēngqì",
            "弟弟不是故意打碎杯子的，别生气。"
        ),
        make_match_pairs(
            "u72_s1_p1_q10", "u72_s1_p1_m10",
            [
                ("各地", "gèdì", "berbagai tempat"),
                ("故意", "gùyì", "sengaja"),
                ("迟到", "chídào", "terlambat"),
                ("全国", "quánguó", "seluruh negeri"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u72_s1_p2_q1", "换乘", "huànchéng", "transit / pindah kendaraan", "u72_s1_p2_opt1",
            [
                ("transit / pindah kendaraan", "art_trans_train_station", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u72_s1_p2_q2", "Susun kalimat berikut",
            "Untuk ke kantor cabang bank silakan transit jalur dua di stasiun depan.",
            "去 银行 分行 请 在 前面 车站 换乘 二号线",
            "Qù yínháng fēnháng qǐng zài qiánmiàn chēzhàn huànchéng èrhàoxiàn",
            "去银行分行请在前面车站换乘二号线。"
        ),
        make_match_pairs(
            "u72_s1_p2_q3", "u72_s1_p2_m3",
            [
                ("换乘", "huànchéng", "transit / pindah kendaraan"),
                ("获取", "huòqǔ", "memperoleh / mendapatkan"),
                ("信息", "xìnxī", "informasi"),
                ("地铁", "dìtiě", "kereta bawah tanah"),
            ]
        ),
        make_pinyin_keyboard("u72_s1_p2_q4", "换乘", "huànchéng", "transit / pindah kendaraan", "huancheng"),
        make_sentence_builder(
            "u72_s1_p2_q5", "Apa yang Anda dengar?",
            "Kita dapat memperoleh informasi kurs terbaru melalui situs resmi bank.",
            "我们 可以 通过 银行 官网 获取 最新 信息",
            "Wǒmen kěyǐ tōngguò yínháng guānwǎng huòqǔ zuìxīn xìnxī",
            "我们可以通过银行官网获取最新信息。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s1_p2_q6",
            "Transit dari kereta bawah tanah ke bus bandara di stasiun ini praktis.",
            "在 这座 车站 地铁 换乘 机场 大巴 很 方便 。",
            "Zài zhèzuò chēzhàn dìtiě huànchéng jīchǎng dàbā hěn fāngbiàn .",
            "在 这家 饭馆 午餐 品尝 当地 小吃 很 实惠 。",
            "Zài zhèjiā fànguǎn wǔcān pǐncháng dāngdì xiǎochī hěn shíhuì .",
            "在 这所 学校 课后 参加 社团 活动 很 有趣 。",
            "Zài zhèsuǒ xuéxiào kèhòu cānjiā shètuán huódòng hěn yǒuqù .",
            "在这座车站地铁换乘机场大巴很方便。"
        ),
        make_picture_choice(
            "u72_s1_p2_q7", "获取", "huòqǔ", "memperoleh / mendapatkan", "u72_s1_p2_opt7",
            [
                ("memperoleh / mendapatkan", "art_eval_trophy", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u72_s1_p2_q8", "获取", "huòqǔ", "memperoleh / mendapatkan", "huoqu"),
        make_sentence_builder(
            "u72_s1_p2_q9", "Susun kalimat berikut",
            "Dengan belajar giat mahasiswa dapat memperoleh lebih banyak pengetahuan.",
            "通过 努力 学习 学生 能够 获取 更 多 知识",
            "Tōngguò nǔlì xuéxí xuésheng nénggòu huòqǔ gèng duō zhīshi",
            "通过努力学习，学生能够获取更多知识。"
        ),
        make_match_pairs(
            "u72_s1_p2_q10", "u72_s1_p2_m10",
            [
                ("各地", "gèdì", "berbagai tempat"),
                ("故意", "gùyì", "sengaja"),
                ("换乘", "huànchéng", "transit"),
                ("获取", "huòqǔ", "memperoleh"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 72 (加快, 价钱, 进入, 进行)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u72_s2_p1_q1", "加快", "jiākuài", "mempercepat", "u72_s2_p1_opt1",
            [
                ("mempercepat", "art_gram_speedometer", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u72_s2_p1_q2", "Susun kalimat berikut",
            "Bank mempercepat proses persetujuan pinjaman bagi usaha kecil.",
            "银行 加快 了 小微 企业 贷款 的 审批 速度",
            "Yínháng jiākuài le xiǎowēi qǐyè dàikuǎn de shěnpī sùdù",
            "银行加快了小微企业贷款的审批速度。"
        ),
        make_match_pairs(
            "u72_s2_p1_q3", "u72_s2_p1_m3",
            [
                ("加快", "jiākuài", "mempercepat"),
                ("价钱", "jiàqián", "harga"),
                ("速度", "sùdù", "kecepatan"),
                ("公道", "gōngdao", "wajar / adil"),
            ]
        ),
        make_pinyin_keyboard("u72_s2_p1_q4", "加快", "jiākuài", "mempercepat", "jiakuai"),
        make_sentence_builder(
            "u72_s2_p1_q5", "Apa yang Anda dengar?",
            "Harga pakaian di toko ini wajar dan potongannya juga rapi.",
            "这家 店 衣服 的 价钱 很 公道 款式 也 好",
            "Zhèjiā diàn yīfu de jiàqián hěn gōngdao kuǎnshì yě hǎo",
            "这家店衣服的价钱很公道，款式也好。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s2_p1_q6",
            "Tenggat proyek makin dekat, kita harus mempercepat kemajuan kerja.",
            "项目 截止 日期 临近 ， 我们 必须 加快 进度 。",
            "Xiàngmù jiézhǐ rìqī línjìn , wǒmen bìxū jiākuài jìndù .",
            "公园 秋天 景色 宜人 ， 我们 周末 一起 散步 。",
            "Gōngyuán qiūtiān jǐngsè yírén , wǒmen zhōumò yìqǐ sànbù .",
            "食堂 午餐 味道 香浓 ， 大家 吃得 非常 满足 。",
            "Shítáng wǔcān wèidào xiāngnóng , dàjiā chīde fēicháng mǎnzú .",
            "项目截止日期临近，我们必须加快进度。"
        ),
        make_picture_choice(
            "u72_s2_p1_q7", "价钱", "jiàqián", "harga", "u72_s2_p1_opt7",
            [
                ("harga", "art_yuan_currency", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u72_s2_p1_q8", "价钱", "jiàqián", "harga", "jiaqian"),
        make_sentence_builder(
            "u72_s2_p1_q9", "Susun kalimat berikut",
            "Permisi, berapa harga sekilo buah apel segar ini?",
            "请问 这种 新鲜 苹果 一斤 是 什么 价钱",
            "Qǐngwèn zhèzhǒng xīnxiān píngguǒ yìjīn shì shénme jiàqián",
            "请问这种新鲜苹果一斤是什么价钱？"
        ),
        make_match_pairs(
            "u72_s2_p1_q10", "u72_s2_p1_m10",
            [
                ("加快", "jiākuài", "mempercepat"),
                ("价钱", "jiàqián", "harga"),
                ("进度", "jìndù", "progres / kemajuan"),
                ("苹果", "píngguǒ", "apel"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u72_s2_p2_q1", "进入", "jìnrù", "memasuki / masuk", "u72_s2_p2_opt1",
            [
                ("memasuki / masuk", "art_pos_in", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u72_s2_p2_q2", "Susun kalimat berikut",
            "Setelah memasuki bank silakan ambil nomor antrean di mesin.",
            "进入 银行 大厅 后 请 先 在 机器 上 取号",
            "Jìnrù yínháng dàtīng hòu qǐng xiān zài jīqì shang qǔhào",
            "进入银行大厅后请先在机器上取号。"
        ),
        make_match_pairs(
            "u72_s2_p2_q3", "u72_s2_p2_m3",
            [
                ("进入", "jìnrù", "memasuki / masuk"),
                ("进行", "jìnxíng", "melaksanakan / berlangsung"),
                ("大厅", "dàtīng", "aula / lobi"),
                ("顺利", "shùnlì", "lancar"),
            ]
        ),
        make_pinyin_keyboard("u72_s2_p2_q4", "进入", "jìnrù", "memasuki / masuk", "jinru"),
        make_sentence_builder(
            "u72_s2_p2_q5", "Apa yang Anda dengar?",
            "Diskusi penyusunan anggaran tahunan sedang berlangsung dengan lancar.",
            "年度 预算 讨论 会议 正在 顺利 进行 中",
            "Niándù yùsuàn tǎolùn huìyì zhèngzài shùnlì jìnxíng zhōng",
            "年度预算讨论会议正在顺利进行中。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s2_p2_q6",
            "Sebelum mengambil keputusan investasi kita perlu melakukan survei mendalam.",
            "做 理财 决定 前 应该 进行 充分 调查 。",
            "Zuò lǐcái juédìng qián yīnggāi jìnxíng chōngfèn diàochá .",
            "去 海边 游泳 前 应该 做好 热身 准备 。",
            "Qù hǎibiān yóuyǒng qián yīnggāi zuòhǎo rèshēn zhǔnbèi .",
            "进 电影院 观看 前 应该 调成 静音 模式 。",
            "Jìn diànyǐngyuàn guānkàn qián yīnggāi tiáochéng jìngyīn móshì .",
            "做理财决定前应该进行充分调查。"
        ),
        make_picture_choice(
            "u72_s2_p2_q7", "进行", "jìnxíng", "melaksanakan / berlangsung", "u72_s2_p2_opt7",
            [
                ("melaksanakan / berlangsung", "art_work_office", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u72_s2_p2_q8", "进行", "jìnxíng", "melaksanakan / berlangsung", "jinxing"),
        make_sentence_builder(
            "u72_s2_p2_q9", "Susun kalimat berikut",
            "Proyek ini sekarang sudah memasuki tahap pengujian terakhir.",
            "这个 项目 现在 已经 进入 最后 测试 阶段",
            "Zhège xiàngmù xiànzài yǐjīng jìnrù zuìhòu cèshì jiēduàn",
            "这个项目现在已经进入最后测试阶段。"
        ),
        make_match_pairs(
            "u72_s2_p2_q10", "u72_s2_p2_m10",
            [
                ("加快", "jiākuài", "mempercepat"),
                ("价钱", "jiàqián", "harga"),
                ("进入", "jìnrù", "memasuki"),
                ("进行", "jìnxíng", "melaksanakan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 72 (精彩, 举例, 浪费, 浪漫)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u72_s3_p1_q1", "精彩", "jīngcǎi", "memukau / cemerlang", "u72_s3_p1_opt1",
            [
                ("memukau / cemerlang", "art_trophy_celebration", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u72_s3_p1_q2", "Susun kalimat berikut",
            "Ceramah pengelolaan keuangan hari ini sangat memukau dan praktis.",
            "今天 的 理财 讲座 讲得 非常 精彩 实用",
            "Jīntiān de lǐcái jiǎngzuò jiǎngde fēicháng jīngcǎi shíyòng",
            "今天的理财讲座讲得非常精彩实用。"
        ),
        make_match_pairs(
            "u72_s3_p1_q3", "u72_s3_p1_m3",
            [
                ("精彩", "jīngcǎi", "memukau / cemerlang"),
                ("举例", "jǔlì", "memberi contoh"),
                ("讲座", "jiǎngzuò", "seminar / kuliah umum"),
                ("说明", "shuōmíng", "menjelaskan"),
            ]
        ),
        make_pinyin_keyboard("u72_s3_p1_q4", "精彩", "jīngcǎi", "memukau / cemerlang", "jingcai"),
        make_sentence_builder(
            "u72_s3_p1_q5", "Apa yang Anda dengar?",
            "Guru memberi contoh cara membuat anggaran bulanan agar mudah dipahami.",
            "老师 举例 说明 如何 制定 每月 预算",
            "Lǎoshī jǔlì shuōmíng rúhé zhìdìng měiyuè yùsuàn",
            "老师举例说明如何制定每月预算。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s3_p1_q6",
            "Pertandingan final sore ini sungguh seru, penonton bersorak gembira.",
            "今天 下午 的 决赛 十分 精彩 ， 观众 连连 鼓掌 。",
            "Jīntiān xiàwǔ de juésài shífēn jīngcǎi , guānzhòng liánlián gǔzhǎng .",
            "今天 早上 的 交通 十分 顺畅 ， 大家 准时 到校 。",
            "Jīntiān zǎoshang de jiāotōng shífēn shùnchàng , dàjiā zhǔnshí dàoxiào .",
            "今天 中午 的 饭菜 十分 清淡 ， 老人 吃得 开心 。",
            "Jīntiān zhōngwǔ de fàncài shífēn qīngdàn , lǎorén chīde kāixīn .",
            "今天下午的决赛十分精彩，观众连连鼓掌。"
        ),
        make_picture_choice(
            "u72_s3_p1_q7", "举例", "jǔlì", "memberi contoh", "u72_s3_p1_opt7",
            [
                ("memberi contoh", "art_person_guru", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u72_s3_p1_q8", "举例", "jǔlì", "memberi contoh", "juli"),
        make_sentence_builder(
            "u72_s3_p1_q9", "Susun kalimat berikut",
            "Agar pembaca lebih paham, penulis memberi banyak contoh kehidupan nyata.",
            "为了 方便 理解 作者 举例 介绍 许多 案例",
            "Wèile fāngbiàn lǐjiě zuòzhě jǔlì jièshào xǔduō ànlì",
            "为了方便理解，作者举例介绍许多案例。"
        ),
        make_match_pairs(
            "u72_s3_p1_q10", "u72_s3_p1_m10",
            [
                ("精彩", "jīngcǎi", "memukau / cemerlang"),
                ("举例", "jǔlì", "memberi contoh"),
                ("预算", "yùsuàn", "anggaran"),
                ("案例", "ànlì", "kasus / contoh nyata"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u72_s3_p2_q1", "浪费", "làngfèi", "memboroskan", "u72_s3_p2_opt1",
            [
                ("memboroskan", "art_food_water", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u72_s3_p2_q2", "Susun kalimat berikut",
            "Kita harus membiasakan hemat dan tidak memboroskan makanan ataupun air.",
            "我们 要 养成 节约 习惯 不要 浪费 粮食 和 水",
            "Wǒmen yào yǎngchéng jiéyuē xíguàn búyào làngfèi liángshi hé shuǐ",
            "我们要养成节约习惯，不要浪费粮食和水。"
        ),
        make_match_pairs(
            "u72_s3_p2_q3", "u72_s3_p2_m3",
            [
                ("浪费", "làngfèi", "memboroskan"),
                ("浪漫", "làngmàn", "romantis"),
                ("节约", "jiéyuē", "berhemat"),
                ("婚礼", "hūnlǐ", "pernikahan"),
            ]
        ),
        make_pinyin_keyboard("u72_s3_p2_q4", "浪费", "làngfèi", "memboroskan / menyia-nyiakan", "langfei"),
        make_sentence_builder(
            "u72_s3_p2_q5", "Apa yang Anda dengar?",
            "Pemandangan matahari terbenam di tepi laut sungguh sangat romantis.",
            "海边 傍晚 的 夕阳 风景 显得 十分 浪漫",
            "Hǎibiān bàngwǎn de xīyáng fēngjǐng xiǎnde shífēn làngmàn",
            "海边傍晚的夕阳风景显得十分浪漫。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s3_p2_q6",
            "Menyusun rencana keuangan dapat menghindari pemborosan waktu dan uang.",
            "做好 预算 能 避免 浪费 时间 和 金钱 。",
            "Zuòhǎo yùsuàn néng bìmiǎn làngfèi shíjiān hé jīnqián .",
            "打开 窗户 能 让 室内 空气 更 新鲜 。",
            "Dǎkāi chuānghu néng ràng shìnèi kōngqì gèng xīnxiān .",
            "提前 预订 能 买到 价格 实惠 的 机票 。",
            "Tíqián yùdìng néng mǎidào jiàgé shíhuì de jīpiào .",
            "做好预算能避免浪费时间和金钱。"
        ),
        make_picture_choice(
            "u72_s3_p2_q7", "浪漫", "làngmàn", "romantis", "u72_s3_p2_opt7",
            [
                ("romantis", "art_rel_wedding", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("istirahat sakit", "art_med_bed_rest", False),
            ]
        ),
        make_pinyin_keyboard("u72_s3_p2_q8", "浪漫", "làngmàn", "romantis", "langman"),
        make_sentence_builder(
            "u72_s3_p2_q9", "Susun kalimat berikut",
            "Pasangan itu menggelar upacara pernikahan yang hangat dan romantis.",
            "那对 新人 举办 了 一场 温馨 浪漫 的 婚礼",
            "Nàduì xīnrén jǔbàn le yìchǎng wēnxīn làngmàn de hūnlǐ",
            "那对新人举办了一场温馨浪漫的婚礼。"
        ),
        make_match_pairs(
            "u72_s3_p2_q10", "u72_s3_p2_m10",
            [
                ("精彩", "jīngcǎi", "memukau"),
                ("举例", "jǔlì", "memberi contoh"),
                ("浪费", "làngfèi", "memboroskan"),
                ("浪漫", "làngmàn", "romantis"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 72 (零花钱, 取得, 散步, 扫码)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u72_s4_p1_q1", "零花钱", "línghuāqián", "uang saku", "u72_s4_p1_opt1",
            [
                ("uang saku", "art_yuan_currency", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u72_s4_p1_q2", "Susun kalimat berikut",
            "Adik menabung sebagian uang sakunya di celengan setiap minggu.",
            "弟弟 每周 都 把 部分 零花钱 存 起来",
            "Dìdi měizhōu dōu bǎ bùfen línghuāqián cún qǐlái",
            "弟弟每周都把部分零花钱存起来。"
        ),
        make_match_pairs(
            "u72_s4_p1_q3", "u72_s4_p1_m3",
            [
                ("零花钱", "línghuāqián", "uang saku"),
                ("取得", "qǔdé", "meraih / memperoleh"),
                ("存钱", "cúnqián", "menabung uang"),
                ("进步", "jìnbù", "kemajuan"),
            ]
        ),
        make_pinyin_keyboard("u72_s4_p1_q4", "零花钱", "línghuāqián", "uang saku", "linghuaqian"),
        make_sentence_builder(
            "u72_s4_p1_q5", "Apa yang Anda dengar?",
            "Berkat kerja keras selama setahun dia meraih kemajuan sangat pesat.",
            "经过 一年 努力 她 在 专业 上 取得 了 很大 进步",
            "Jīngguò yìnián nǔlì tā zài zhuānyè shang qǔdé le hěndà jìnbù",
            "经过一年努力，她在专业上取得了很大进步。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s4_p1_q6",
            "Orang tua mengajar anak mengelola uang saku secara bijak sejak kecil.",
            "父母 从小 教 孩子 合理 使用 零花钱 。",
            "Fùmǔ cóngxiǎo jiāo háizi hélǐ shǐyòng línghuāqián .",
            "老师 每天 鼓励 学生 坚持 阅读 好 书籍 。",
            "Lǎoshī měitiān gǔlì xuésheng jiānchí yuèdú hǎo shūjí .",
            "医生 反复 叮嘱 病人 按时 休息 多 喝水 。",
            "Yīshēng fǎnfù dīngzhǔ bìngrén ànshí xiūxi duō hēshuǐ .",
            "父母从小教孩子合理使用零花钱。"
        ),
        make_picture_choice(
            "u72_s4_p1_q7", "取得", "qǔdé", "meraih / memperoleh", "u72_s4_p1_opt7",
            [
                ("meraih / memperoleh", "art_eval_trophy", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u72_s4_p1_q8", "取得", "qǔdé", "meraih / memperoleh", "qude"),
        make_sentence_builder(
            "u72_s4_p1_q9", "Susun kalimat berikut",
            "Kedua belah pihak akhirnya meraih kesepakatan kerja sama yang memuaskan.",
            "双方 最终 在 合作 方案 上 取得 了 共识",
            "Shuāngfāng zuìzhōng zài hézuò fāng'àn shang qǔdé le gòngshí",
            "双方最终在合作方案上取得了共识。"
        ),
        make_match_pairs(
            "u72_s4_p1_q10", "u72_s4_p1_m10",
            [
                ("零花钱", "línghuāqián", "uang saku"),
                ("取得", "qǔdé", "meraih / memperoleh"),
                ("共识", "gòngshí", "kesepakatan"),
                ("合理", "hélǐ", "bijak / wajar"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u72_s4_p2_q1", "散步", "sànbù", "berjalan-jalan santai", "u72_s4_p2_opt1",
            [
                ("berjalan-jalan santai", "art_two_friends", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u72_s4_p2_q2", "Susun kalimat berikut",
            "Setelah makan malam kakek dan nenek sering berjalan-jalan di taman.",
            "晚饭 后 爷爷 奶奶 常常 去 公园 散步",
            "Wǎnfàn hòu yéye nǎinai chángcháng qù gōngyuán sànbù",
            "晚饭后爷爷奶奶常常去公园散步。"
        ),
        make_match_pairs(
            "u72_s4_p2_q3", "u72_s4_p2_m3",
            [
                ("散步", "sànbù", "berjalan-jalan santai"),
                ("扫码", "sǎomǎ", "memindai kode QR"),
                ("公园", "gōngyuán", "taman"),
                ("付款", "fùkuǎn", "melakukan pembayaran"),
            ]
        ),
        make_pinyin_keyboard("u72_s4_p2_q4", "散步", "sànbù", "berjalan-jalan santai", "sanbu"),
        make_sentence_builder(
            "u72_s4_p2_q5", "Apa yang Anda dengar?",
            "Di toko ini pelanggan bisa langsung memindai kode untuk membayar.",
            "在 这家 店 顾客 可以 直接 扫码 付款",
            "Zài zhèjiā diàn gùkè kěyǐ zhíjiē sǎomǎ fùkuǎn",
            "在这家店顾客可以直接扫码付款。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s4_p2_q6",
            "Naik kereta bawah tanah sekarang cukup memindai kode di ponsel.",
            "现在 坐 地铁 只要 用 手机 扫码 就 行 。",
            "Xiànzài zuò dìtiě zhǐyào yòng shǒujī sǎomǎ jiù xíng .",
            "今天 去 郊游 只要 带把 雨伞 预防 就 行 。",
            "Jīntiān qù jiāoyóu zhǐyào dàibǎ yǔsǎn yùfáng jiù xíng .",
            "晚上 写 日记 只要 记下 主要 事情 就 行 。",
            "Wǎnshang xiě rìjì zhǐyào jìxià zhǔyào shìqing jiù xíng .",
            "现在坐地铁只要用手机扫码就行。"
        ),
        make_picture_choice(
            "u72_s4_p2_q7", "扫码", "sǎomǎ", "memindai kode QR", "u72_s4_p2_opt7",
            [
                ("memindai kode QR", "art_shop_mall", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u72_s4_p2_q8", "扫码", "sǎomǎ", "memindai kode QR", "saoma"),
        make_sentence_builder(
            "u72_s4_p2_q9", "Susun kalimat berikut",
            "Berjalan santai di tepi danau sore hari membuat pikiran rileks.",
            "傍晚 在 湖边 散步 让 人 心情 很 放松",
            "Bàngwǎn zài húbiān sànbù ràng rén xīnqíng hěn fàngsōng",
            "傍晚在湖边散步让人心情很放松。"
        ),
        make_match_pairs(
            "u72_s4_p2_q10", "u72_s4_p2_m10",
            [
                ("零花钱", "línghuāqián", "uang saku"),
                ("取得", "qǔdé", "meraih"),
                ("散步", "sànbù", "berjalan-jalan"),
                ("扫码", "sǎomǎ", "memindai kode QR"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 72 (生命, 学费, 有趣, 准确)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u72_s5_p1_q1", "生命", "shēngmìng", "kehidupan / nyawa", "u72_s5_p1_opt1",
            [
                ("kehidupan / nyawa", "art_med_healthy", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u72_s5_p1_q2", "Susun kalimat berikut",
            "Air bersih dan udara segar sangat penting bagi segala kehidupan.",
            "清洁 的 水源 和 空气 对 生命 非常 重要",
            "Qīngjié de shuǐyuán hé kōngqì duì shēngmìng fēicháng zhòngyào",
            "清洁的水源和空气对生命非常重要。"
        ),
        make_match_pairs(
            "u72_s5_p1_q3", "u72_s5_p1_m3",
            [
                ("生命", "shēngmìng", "kehidupan / nyawa"),
                ("学费", "xuéfèi", "biaya pendidikan / SPP"),
                ("珍惜", "zhēnxī", "menghargai / menyayangi"),
                ("奖学金", "jiǎngxuéjīn", "beasiswa"),
            ]
        ),
        make_pinyin_keyboard("u72_s5_p1_q4", "生命", "shēngmìng", "kehidupan / nyawa", "shengming"),
        make_sentence_builder(
            "u72_s5_p1_q5", "Apa yang Anda dengar?",
            "Dia membayar biaya kuliah semester ini lewat transfer bank daring.",
            "她 通过 网上 银行 交 了 这学期 的 学费",
            "Tā tōngguò wǎngshang yínháng jiāo le zhèxuéqī de xuéfèi",
            "她通过网上银行交了这学期的学费。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s5_p1_q6",
            "Berkat beasiswa penuh dia tidak perlu khawatir soal biaya kuliah.",
            "获得 全额 奖学金 后 她 不用 担心 学费 了 。",
            "Huòdé quán'é jiǎngxuéjīn hòu tā búyòng dānxīn xuéfèi le .",
            "办理 长期 会员卡 后 她 可以 免费 停车 了 。",
            "Bànlǐ chángqī huìyuánkǎ hòu tā kěyǐ miǎnfèi tíngchē le .",
            "学会 骑行 自行车 后 她 每天 准时 到校 了 。",
            "Xuéhuì qíxíng zìxíngchē hòu tā měitiān zhǔnshí dàoxiào le .",
            "获得全额奖学金后她不用担心学费了。"
        ),
        make_picture_choice(
            "u72_s5_p1_q7", "学费", "xuéfèi", "biaya pendidikan / SPP", "u72_s5_p1_opt7",
            [
                ("biaya pendidikan / SPP", "art_edu_school", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u72_s5_p1_q8", "学费", "xuéfèi", "biaya pendidikan / SPP", "xuefei"),
        make_sentence_builder(
            "u72_s5_p1_q9", "Susun kalimat berikut",
            "Dokter berusaha sekuat tenaga menyelamatkan setiap nyawa pasien.",
            "医生 尽 全力 挽救 每位 病人 的 生命",
            "Yīshēng jìn quánlì wǎnjiù měiwèi bìngrén de shēngmìng",
            "医生尽全力挽救每位病人的生命。"
        ),
        make_match_pairs(
            "u72_s5_p1_q10", "u72_s5_p1_m10",
            [
                ("生命", "shēngmìng", "kehidupan / nyawa"),
                ("学费", "xuéfèi", "biaya pendidikan"),
                ("医生", "yīshēng", "dokter"),
                ("银行", "yínháng", "bank"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u72_s5_p2_q1", "有趣", "yǒuqù", "menarik / menyenangkan", "u72_s5_p2_opt1",
            [
                ("menarik / menyenangkan", "art_hobby_painting", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u72_s5_p2_q2", "Susun kalimat berikut",
            "Buku pengantar ekonomi ini ditulis dengan gaya sangat menarik.",
            "这本 经济 科普 书 写得 非常 生动 有趣",
            "Zhèběn jīngjì kēpǔ shū xiěde fēicháng shēngdòng yǒuqù",
            "这本经济科普书写得非常生动有趣。"
        ),
        make_match_pairs(
            "u72_s5_p2_q3", "u72_s5_p2_m3",
            [
                ("有趣", "yǒuqù", "menarik / menyenangkan"),
                ("准确", "zhǔnquè", "akurat / tepat"),
                ("账目", "zhàngmù", "pembukuan / rekening"),
                ("生动", "shēngdòng", "hidup / menarik"),
            ]
        ),
        make_pinyin_keyboard("u72_s5_p2_q4", "有趣", "yǒuqù", "menarik / menyenangkan", "youqu"),
        make_sentence_builder(
            "u72_s5_p2_q5", "Apa yang Anda dengar?",
            "Setiap angka dalam laporan keuangan ini harus akurat tanpa kesalahan.",
            "这份 财务 报表 里 的 数据 必须 准确 无误",
            "Zhèfèn cáiwù bàobiǎo li de shùjù bìxū zhǔnquè wúwù",
            "这份财务报表里的数据必须准确无误。",
            is_listening=True
        ),
        make_sentence_choice(
            "u72_s5_p2_q6",
            "Harap periksa kembali apakah nomor rekening bank sudah akurat.",
            "转账 前 请 核对 银行 账号 是否 准确 。",
            "Zhuǎnzhàng qián qǐng héduì yínháng zhànghào shìfǒu zhǔnquè .",
            "出门 前 请 检查 随身 雨伞 是否 带好 。",
            "Chūmén qián qǐng jiǎnchá suíshēn yǔsǎn shìfǒu dàihǎo .",
            "睡觉 前 请 记得 关闭 卧室 灯光 休息 。",
            "Shuìjiào qián qǐng jìde guānbì wòshì dēngguāng xiūxi .",
            "转账前请核对银行账号是否准确。"
        ),
        make_picture_choice(
            "u72_s5_p2_q7", "准确", "zhǔnquè", "akurat / tepat", "u72_s5_p2_opt7",
            [
                ("akurat / tepat", "art_edu_exam_test", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u72_s5_p2_q8", "准确", "zhǔnquè", "akurat / tepat", "zhunque"),
        make_sentence_builder(
            "u72_s5_p2_q9", "Susun kalimat berikut",
            "Permainan simulasi anggaran di kelas hari ini sangat menyenangkan.",
            "今天 课堂 上 的 预算 游戏 非常 有趣",
            "Jīntiān kètáng shang de yùsuàn yóuxì fēicháng yǒuqù",
            "今天课堂上的预算游戏非常有趣。"
        ),
        make_match_pairs(
            "u72_s5_p2_q10", "u72_s5_p2_m10",
            [
                ("生命", "shēngmìng", "kehidupan"),
                ("学费", "xuéfèi", "biaya kuliah"),
                ("有趣", "yǒuqù", "menarik"),
                ("准确", "zhǔnquè", "akurat / tepat"),
            ]
        ),
    ]
}


out_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

for stage_num in range(1, 6):
    p1_str = ",\n\n".join(stages[stage_num]["p1"])
    p2_str = ",\n\n".join(stages[stage_num]["p2"])

    content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 72: Keuangan Pribadi, Bank & Anggaran - STAGE {stage_num}
// =========================================================================

val bab72Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab72Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab72Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
