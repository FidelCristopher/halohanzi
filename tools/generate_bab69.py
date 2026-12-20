#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 69 Kotlin Data Files (Stage 1 to Stage 5)
BAB 69: Kinerja, Promosi & Profesionalisme (工作绩效、晋升发展与专业)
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
# STAGE 1: Fondasi Kosakata Inti Bab 69 (办理, 办事, 标准, 步)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u69_s1_p1_q1", "办理", "bànlǐ", "mengurus / memproses", "u69_s1_p1_opt1",
            [
                ("mengurus / memproses", "art_work_office", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u69_s1_p1_q2", "Susun kalimat berikut",
            "Pegawai baru hari ini pergi ke bagian personalia mengurus administrasi.",
            "新 员工 今天 去 人事部 办理 入职 手续",
            "Xīn yuángōng jīntiān qù rénshìbù bànlǐ rùzhí shǒuxù",
            "新员工今天去人事部办理入职手续。"
        ),
        make_match_pairs(
            "u69_s1_p1_q3", "u69_s1_p1_m3",
            [
                ("办理", "bànlǐ", "mengurus / memproses"),
                ("办事", "bànshì", "mengurus pekerjaan"),
                ("手续", "shǒuxù", "prosedur administrasi"),
                ("效率", "xiàolǜ", "efisiensi"),
            ]
        ),
        make_pinyin_keyboard("u69_s1_p1_q4", "办理", "bànlǐ", "mengurus / memproses", "banli"),
        make_sentence_builder(
            "u69_s1_p1_q5", "Apa yang Anda dengar?",
            "Rekan ini mengurus pekerjaan dengan teliti, cepat, dan terpercaya.",
            "这位 同事 办事 非常 细心 又 有 效率",
            "Zhèwèi tóngshì bànshì fēicháng xìxīn yòu yǒu xiàolǜ",
            "这位同事办事非常细心又有效率。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s1_p1_q6",
            "Silakan bawa paspor ke loket depan untuk memproses check-in.",
            "请 带上 护照 去 前台 办理 入住 手续 。",
            "Qǐng dàishàng hùzhào qù qiántái bànlǐ rùzhù shǒuxù .",
            "请 带上 雨伞 去 公园 欣赏 雨后 风景 。",
            "Qǐng dàishàng yǔsǎn qù gōngyuán xīnshǎng yǔhòu fēngjǐng .",
            "请 带上 词典 去 教室 预习 明天 课文 。",
            "Qǐng dàishàng cídiǎn qù jiàoshì yùxí míngtiān kèwén .",
            "请带上护照去前台办理入住手续。"
        ),
        make_picture_choice(
            "u69_s1_p1_q7", "办事", "bànshì", "mengurus pekerjaan", "u69_s1_p1_opt7",
            [
                ("mengurus pekerjaan", "art_work_gentleman", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u69_s1_p1_q8", "办事", "bànshì", "mengurus pekerjaan", "banshi"),
        make_sentence_builder(
            "u69_s1_p1_q9", "Susun kalimat berikut",
            "Dia selalu mengurus urusan sesuai aturan sehingga semua tenang.",
            "她 办事 总是 按 规定 来 让 大家 放心",
            "Tā bànshì zǒngshì àn guīdìng lái ràng dàjiā fàngxīn",
            "她办事总是按规定来，让大家放心。"
        ),
        make_match_pairs(
            "u69_s1_p1_q10", "u69_s1_p1_m10",
            [
                ("办理", "bànlǐ", "mengurus / memproses"),
                ("办事", "bànshì", "mengurus pekerjaan"),
                ("细心", "xìxīn", "teliti"),
                ("放心", "fàngxīn", "tenang / lega"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u69_s1_p2_q1", "标准", "biāozhǔn", "standar / baku", "u69_s1_p2_opt1",
            [
                ("standar / baku", "art_gram_compare_scale", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u69_s1_p2_q2", "Susun kalimat berikut",
            "Kualitas produk kami telah mencapai standar mutu internasional.",
            "我们 的 产品 质量 已经 达到 国际 标准",
            "Wǒmen de chǎnpǐn zhìliàng yǐjīng dádào guójì biāozhǔn",
            "我们的产品质量已经达到国际标准。"
        ),
        make_match_pairs(
            "u69_s1_p2_q3", "u69_s1_p2_m3",
            [
                ("标准", "biāozhǔn", "standar / baku"),
                ("步", "bù", "langkah / tahap"),
                ("国际", "guójì", "internasional"),
                ("关键", "guānjiàn", "kunci / krusial"),
            ]
        ),
        make_pinyin_keyboard("u69_s1_p2_q4", "标准", "biāozhǔn", "standar / baku", "biaozhun"),
        make_sentence_builder(
            "u69_s1_p2_q5", "Apa yang Anda dengar?",
            "Menentukan target yang jelas adalah langkah pertama menuju sukses.",
            "确定 清晰 的 目标 是 迈向 成功 的 第一 步",
            "Quèdìng qīngxī de mùbiāo shì màixiàng chénggōng de dì-yī bù",
            "确定清晰的目标是迈向成功的第一步。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s1_p2_q6",
            "Langkah berikutnya kami akan meluncurkan layanan pelanggan baru.",
            "下 一 步 我们 将 推出 全新 客户 服务 。",
            "Xià yī bù wǒmen jiāng tuīchū quánxīn kèhù fúwù .",
            "上 一 周 我们 刚 参观 著名 历史 建筑 。",
            "Shàng yī zhōu wǒmen gāng cānguān zhùmíng lìshǐ jiànzhù .",
            "这 一 晚 我们 想 品尝 当地 特色 美食 。",
            "Zhè yī wǎn wǒmen xiǎng pǐncháng dāngdì tèsè měishí .",
            "下一步我们将推出全新客户服务。"
        ),
        make_picture_choice(
            "u69_s1_p2_q7", "步", "bù", "langkah / tahap", "u69_s1_p2_opt7",
            [
                ("langkah / tahap", "art_sport_running", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u69_s1_p2_q8", "步", "bù", "langkah / tahap", "bu"),
        make_sentence_builder(
            "u69_s1_p2_q9", "Susun kalimat berikut",
            "Perusahaan menetapkan standar evaluasi kinerja yang adil dan transparan.",
            "公司 制定 了 公平 透明 的 考核 标准",
            "Gōngsī zhìdìng le gōngpíng tòumíng de kǎohé biāozhǔn",
            "公司制定了公平透明的考核标准。"
        ),
        make_match_pairs(
            "u69_s1_p2_q10", "u69_s1_p2_m10",
            [
                ("办理", "bànlǐ", "mengurus"),
                ("办事", "bànshì", "mengurus pekerjaan"),
                ("标准", "biāozhǔn", "standar / baku"),
                ("步", "bù", "langkah / tahap"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 69 (错过, 赶紧, 果汁, 过程)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u69_s2_p1_q1", "错过", "cuòguò", "melewatkan / ketinggalan", "u69_s2_p1_opt1",
            [
                ("melewatkan / ketinggalan", "art_time_clock", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u69_s2_p1_q2", "Susun kalimat berikut",
            "Kesempatan pelatihan langka ini jangan sampai kita lewatkan.",
            "这次 难得 的 培训 机会 我们 千万 别 错过",
            "Zhècì nándé de péixùn jīhuì wǒmen qiānwàn bié cuòguò",
            "这次难得的培训机会我们千万别错过。"
        ),
        make_match_pairs(
            "u69_s2_p1_q3", "u69_s2_p1_m3",
            [
                ("错过", "cuòguò", "melewatkan / ketinggalan"),
                ("赶紧", "gǎnjǐn", "segera / cepat-cepat"),
                ("机会", "jīhuì", "kesempatan"),
                ("出发", "chūfā", "berangkat"),
            ]
        ),
        make_pinyin_keyboard("u69_s2_p1_q4", "错过", "cuòguò", "melewatkan / ketinggalan", "cuoguo"),
        make_sentence_builder(
            "u69_s2_p1_q5", "Apa yang Anda dengar?",
            "Rapat segera dimulai, mari kita cepat-cepat masuk ruang konferensi.",
            "会议 马上 开始 我们 赶紧 进 会议室 吧",
            "Huìyì mǎshàng kāishǐ wǒmen gǎnjǐn jìn huìyìshì ba",
            "会议马上开始，我们赶紧进会议室吧。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s2_p1_q6",
            "Karena berangkat terlambat dia ketinggalan kereta cepat pagi ini.",
            "因为 出发 太晚 ， 他 错过 了 早班 高铁 。",
            "Yīnwèi chūfā tàiwǎn , tā cuòguò le zǎobān gāotiě .",
            "因为 准备 充分 ， 他 通过 了 四级 考试 。",
            "Yīnwèi zhǔnbèi chōngfèn , tā tōngguò le sìjí kǎoshì .",
            "因为 天气 晴朗 ， 他 决定 去 公园 跑步 。",
            "Yīnwèi tiānqì qínglǎng , tā juédìng qù gōngyuán pǎobù .",
            "因为出发太晚，他错过了早班高铁。"
        ),
        make_picture_choice(
            "u69_s2_p1_q7", "赶紧", "gǎnjǐn", "segera / cepat-cepat", "u69_s2_p1_opt7",
            [
                ("segera / cepat-cepat", "art_gram_speedometer", True),
                ("pusat belanja", "art_shop_mall", False),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_pinyin_keyboard("u69_s2_p1_q8", "赶紧", "gǎnjǐn", "segera / cepat-cepat", "ganjin"),
        make_sentence_builder(
            "u69_s2_p1_q9", "Susun kalimat berikut",
            "Ada kesalahan kecil pada data, tolong segera perbaiki sekarang.",
            "数据 里 有 小 错误 请 赶紧 修改 一下",
            "Shùjù li yǒu xiǎo cuòwù qǐng gǎnjǐn xiūgǎi yíxià",
            "数据里有小错误，请赶紧修改一下。"
        ),
        make_match_pairs(
            "u69_s2_p1_q10", "u69_s2_p1_m10",
            [
                ("错过", "cuòguò", "melewatkan"),
                ("赶紧", "gǎnjǐn", "segera / cepat-cepat"),
                ("数据", "shùjù", "data"),
                ("修改", "xiūgǎi", "memperbaiki"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u69_s2_p2_q1", "果汁", "guǒzhī", "jus buah", "u69_s2_p2_opt1",
            [
                ("jus buah", "art_food_cup", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u69_s2_p2_q2", "Susun kalimat berikut",
            "Saat jeda rapat kantor menyediakan teh hangat dan jus buah segar.",
            "茶歇 时 公司 准备 了 热茶 和 新鲜 果汁",
            "Cháxiē shí gōngsī zhǔnbèi le rèchá hé xīnxiān guǒzhī",
            "茶歇时公司准备了热茶和新鲜果汁。"
        ),
        make_match_pairs(
            "u69_s2_p2_q3", "u69_s2_p2_m3",
            [
                ("果汁", "guǒzhī", "jus buah"),
                ("过程", "guòchéng", "proses"),
                ("新鲜", "xīnxiān", "segar"),
                ("收获", "shōuhuò", "perolehan / hasil"),
            ]
        ),
        make_pinyin_keyboard("u69_s2_p2_q4", "果汁", "guǒzhī", "jus buah", "guozhi"),
        make_sentence_builder(
            "u69_s2_p2_q5", "Apa yang Anda dengar?",
            "Dalam proses menyelesaikan proyek kita belajar banyak hal berharga.",
            "在 完成 项目 的 过程 中 我们 收获 很多",
            "Zài wánchéng xiàngmù de guòchéng zhōng wǒmen shōuhuò hěnduō",
            "在完成项目的过程中我们收获很多。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s2_p2_q6",
            "Dibandingkan hasil akhir, proses perjuangan sering kali lebih berharga.",
            "比起 最终 结果 ， 努力 奋斗 的 过程 更 宝贵 。",
            "Bǐqǐ zuìzhōng jiéguǒ , nǔlì fèndòu de guòchéng gèng bǎoguì .",
            "比起 乘坐 汽车 ， 乘坐 高铁 的 速度 更 快捷 。",
            "Bǐqǐ chéngzuò qìchē , chéngzuò gāotiě de sùdù gèng kuàijié .",
            "比起 室外 运动 ， 室内 游泳 的 环境 更 舒适 。",
            "Bǐqǐ shìwài yùndòng , shìnèi yóuyǒng de huánjìng gèng shūshì .",
            "比起最终结果，努力奋斗的过程更宝贵。"
        ),
        make_picture_choice(
            "u69_s2_p2_q7", "过程", "guòchéng", "proses", "u69_s2_p2_opt7",
            [
                ("proses", "art_cal_week_cycle", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u69_s2_p2_q8", "过程", "guòchéng", "proses", "guocheng"),
        make_sentence_builder(
            "u69_s2_p2_q9", "Susun kalimat berikut",
            "Saya ingin memesan segelas jus buah jeruk tanpa gula.",
            "请 给 我 来 一杯 不加糖 的 鲜榨 果汁",
            "Qǐng gěi wǒ lái yìbēi bùjiātáng de xiānzhà guǒzhī",
            "请给我来一杯不加糖的鲜榨果汁。"
        ),
        make_match_pairs(
            "u69_s2_p2_q10", "u69_s2_p2_m10",
            [
                ("错过", "cuòguò", "melewatkan"),
                ("赶紧", "gǎnjǐn", "segera"),
                ("果汁", "guǒzhī", "jus buah"),
                ("过程", "guòchéng", "proses"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 69 (获奖, 奖, 奖金, 结果)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u69_s3_p1_q1", "获奖", "huòjiǎng", "meraih penghargaan", "u69_s3_p1_opt1",
            [
                ("meraih penghargaan", "art_eval_trophy", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u69_s3_p1_q2", "Susun kalimat berikut",
            "Karya desain inovatif tim kami meraih penghargaan juara pertama.",
            "我们 团队 的 创新 设计 作品 成功 获奖 了",
            "Wǒmen tuánduì de chuàngxīn shèjì zuòpǐn chénggōng huòjiǎng le",
            "我们团队的创新设计作品成功获奖了。"
        ),
        make_match_pairs(
            "u69_s3_p1_q3", "u69_s3_p1_m3",
            [
                ("获奖", "huòjiǎng", "meraih penghargaan"),
                ("奖", "jiǎng", "penghargaan / hadiah"),
                ("创新", "chuàngxīn", "inovasi"),
                ("优秀", "yōuxiù", "unggul / terbaik"),
            ]
        ),
        make_pinyin_keyboard("u69_s3_p1_q4", "获奖", "huòjiǎng", "meraih penghargaan", "huojiang"),
        make_sentence_builder(
            "u69_s3_p1_q5", "Apa yang Anda dengar?",
            "Pada rapat tahunan dia memenangkan penghargaan karyawan terbaik.",
            "在 公司 年会 上 她 获得 了 优秀 员工 奖",
            "Zài gōngsī niánhuì shang tā huòdé le yōuxiù yuángōng jiǎng",
            "在公司年会上她获得了优秀员工奖。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s3_p1_q6",
            "Selamat kepadamu atas penghargaan inovasi terbaik tahun ini!",
            "热烈 祝贺 你 在 年度 评比 中 顺利 获奖 ！",
            "Rèliè zhùhè nǐ zài niándù píngbǐ zhōng shùnlì huòjiǎng !",
            "热烈 欢迎 你 到 我们 学校 参观 交流 ！",
            "Rèliè huānyíng nǐ dào wǒmen xuéxiào cānguān jiāoliú !",
            "衷心 感谢 你 在 困难 时刻 伸出 援手 ！",
            "Zhōngxīn gǎnxiè nǐ zài kùnnan shíkè shēnchū yuánshǒu !",
            "热烈祝贺你在年度评比中顺利获奖！"
        ),
        make_picture_choice(
            "u69_s3_p1_q7", "奖", "jiǎng", "penghargaan / hadiah", "u69_s3_p1_opt7",
            [
                ("penghargaan / hadiah", "art_trophy_celebration", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u69_s3_p1_q8", "奖", "jiǎng", "penghargaan / hadiah", "jiang"),
        make_sentence_builder(
            "u69_s3_p1_q9", "Susun kalimat berikut",
            "Perusahaan memberikan penghargaan khusus bagi tim berprestasi.",
            "公司 为 表现 出色 的 团队 颁发 了 大 奖",
            "Gōngsī wèi biǎoxiàn chūsè de tuánduì bānfā le dà jiǎng",
            "公司为表现出色的团队颁发了大奖。"
        ),
        make_match_pairs(
            "u69_s3_p1_q10", "u69_s3_p1_m10",
            [
                ("获奖", "huòjiǎng", "meraih penghargaan"),
                ("奖", "jiǎng", "penghargaan / hadiah"),
                ("颁发", "bānfā", "menganugerahkan"),
                ("年会", "niánhuì", "rapat tahunan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u69_s3_p2_q1", "奖金", "jiǎngjīn", "bonus / hadiah uang", "u69_s3_p2_opt1",
            [
                ("bonus / hadiah uang", "art_yuan_currency", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u69_s3_p2_q2", "Susun kalimat berikut",
            "Karena kinerja luar biasa tahun ini dia mendapat bonus besar.",
            "因为 今年 业绩 出色 他 拿到 了 丰厚 奖金",
            "Yīnwèi jīnnián yèjì chūsè tā nádào le fēnghòu jiǎngjīn",
            "因为今年业绩出色，他拿到了丰厚奖金。"
        ),
        make_match_pairs(
            "u69_s3_p2_q3", "u69_s3_p2_m3",
            [
                ("奖金", "jiǎngjīn", "bonus / hadiah uang"),
                ("结果", "jiéguǒ", "hasil / akibatnya"),
                ("业绩", "yèjì", "kinerja / capaian"),
                ("满意", "mǎnyì", "puas"),
            ]
        ),
        make_pinyin_keyboard("u69_s3_p2_q4", "奖金", "jiǎngjīn", "bonus / hadiah uang", "jiangjin"),
        make_sentence_builder(
            "u69_s3_p2_q5", "Apa yang Anda dengar?",
            "Hasil evaluasi kinerja kuartal ini membuat seluruh tim puas.",
            "本季度 绩效 评估 的 结果 让 全队 非常 满意",
            "Běnjìdù jìxiào pínggū de jiéguǒ ràng quánduì fēicháng mǎnyì",
            "本季度绩效评估的结果让全队非常满意。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s3_p2_q6",
            "Dia belajar setiap hari tanpa henti, hasilnya lolos dengan nilai tertinggi.",
            "他 每天 刻苦 练习 ， 结果 取得 了 最高 分数 。",
            "Tā měitiān kèkǔ liànxí , jiéguǒ qǔdé le zuìgāo fēnshù .",
            "他 周末 喜欢 爬山 ， 顺便 拍了 许多 风景 照片 。",
            "Tā zhōumò xǐhuan páshān , shùnbiàn pāile xǔduō fēngjǐng zhàopiàn .",
            "他 晚上 提前 休息 ， 明天 准备 乘坐 火车 出差 。",
            "Tā wǎnshang tíqián xiūxi , míngtiān zhǔnbèi chéngzuò huǒchē chūchāi .",
            "他每天刻苦练习，结果取得了最高分数。"
        ),
        make_picture_choice(
            "u69_s3_p2_q7", "结果", "jiéguǒ", "hasil / akibatnya", "u69_s3_p2_opt7",
            [
                ("hasil / akibatnya", "art_edu_exam_test", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("istirahat sakit", "art_med_bed_rest", False),
            ]
        ),
        make_pinyin_keyboard("u69_s3_p2_q8", "结果", "jiéguǒ", "hasil / akibatnya", "jieguo"),
        make_sentence_builder(
            "u69_s3_p2_q9", "Susun kalimat berikut",
            "Bagaimanapun hasilnya nanti kita semua telah berupaya maksimal.",
            "无论 最终 结果 如何 我们 都 已经 尽力 了",
            "Wúlùn zuìzhōng jiéguǒ rúhé wǒmen dōu yǐjīng jìnlì le",
            "无论最终结果如何，我们都已经尽力了。"
        ),
        make_match_pairs(
            "u69_s3_p2_q10", "u69_s3_p2_m10",
            [
                ("获奖", "huòjiǎng", "meraih penghargaan"),
                ("奖", "jiǎng", "penghargaan"),
                ("奖金", "jiǎngjīn", "bonus uang"),
                ("结果", "jiéguǒ", "hasil / akibatnya"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 69 (举, 流利, 普通话, 顺利)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u69_s4_p1_q1", "举", "jǔ", "mengangkat / memberi contoh", "u69_s4_p1_opt1",
            [
                ("mengangkat / memberi contoh", "art_pos_up", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u69_s4_p1_q2", "Susun kalimat berikut",
            "Bisakah Anda memberikan sebuah contoh konkret agar lebih jelas?",
            "您 能 举 一个 具体 的 例子 说明 一下 吗",
            "Nín néng jǔ yíge jùtǐ de lìzi shuōmíng yíxià ma",
            "您能举一个具体的例子说明一下吗？"
        ),
        make_match_pairs(
            "u69_s4_p1_q3", "u69_s4_p1_m3",
            [
                ("举", "jǔ", "mengangkat / beri contoh"),
                ("流利", "liúlì", "fasih / lancar"),
                ("例子", "lìzi", "contoh"),
                ("表达", "biǎodá", "mengungkapkan"),
            ]
        ),
        make_pinyin_keyboard("u69_s4_p1_q4", "举", "jǔ", "mengangkat / memberi contoh", "ju"),
        make_sentence_builder(
            "u69_s4_p1_q5", "Apa yang Anda dengar?",
            "Dia mampu berbicara bahasa Mandarin dan Inggris dengan sangat fasih.",
            "她 能 说 一口 非常 流利 的 汉语 和 英语",
            "Tā néng shuō yìkǒu fēicháng liúlì de Hànyǔ hé Yīngyǔ",
            "她能说一口非常流利的汉语和英语。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s4_p1_q6",
            "Bagi yang setuju dengan usulan ini silakan angkat tangan.",
            "赞成 这项 新 方案 的 同事 请 举 手 示意 。",
            "Zànchéng zhèxiàng xīn fāng'àn de tóngshì qǐng jǔ shǒu shìyì .",
            "报名 参加 运动会 的 学生 请 去 操场 集合 。",
            "Bàomíng cānjiā yùndònghuì de xuésheng qǐng qù cāochǎng jíhé .",
            "喜欢 阅读 小说 的 读者 请 在 书架 挑选 。",
            "Xǐhuan yuèdú xiǎoshuō de dúzhě qǐng zài shūjià tiāoxuǎn .",
            "赞成这项新方案的同事请举手示意。"
        ),
        make_picture_choice(
            "u69_s4_p1_q7", "流利", "liúlì", "fasih / lancar", "u69_s4_p1_opt7",
            [
                ("fasih / lancar", "art_body_mouth", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u69_s4_p1_q8", "流利", "liúlì", "fasih / lancar", "liuli"),
        make_sentence_builder(
            "u69_s4_p1_q9", "Susun kalimat berikut",
            "Presentasi bisnisnya hari ini mengalir lancar dan penuh percaya diri.",
            "今天 他 的 演讲 表达 流利 充满 自信",
            "Jīntiān tā de yǎnjiǎng biǎodá liúlì chōngmǎn zìxìn",
            "今天他的演讲表达流利，充满自信。"
        ),
        make_match_pairs(
            "u69_s4_p1_q10", "u69_s4_p1_m10",
            [
                ("举", "jǔ", "mengangkat / beri contoh"),
                ("流利", "liúlì", "fasih / lancar"),
                ("演讲", "yǎnjiǎng", "presentasi / pidato"),
                ("自信", "zìxìn", "percaya diri"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u69_s4_p2_q1", "普通话", "pǔtōnghuà", "bahasa Mandarin standar", "u69_s4_p2_opt1",
            [
                ("bahasa Mandarin standar", "art_edu_book_chinese", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u69_s4_p2_q2", "Susun kalimat berikut",
            "Pelafalan bahasa Mandarin standarnya sangat baku dan merdu.",
            "这位 主持人 的 普通话 发音 非常 标准",
            "Zhèwèi zhǔchírén de pǔtōnghuà fāyīn fēicháng biāozhǔn",
            "这位主持人的普通话发音非常标准。"
        ),
        make_match_pairs(
            "u69_s4_p2_q3", "u69_s4_p2_m3",
            [
                ("普通话", "pǔtōnghuà", "Mandarin standar"),
                ("顺利", "shùnlì", "lancar / sukses"),
                ("发音", "fāyīn", "pelafalan"),
                ("进展", "jìnzhǎn", "perkembangan / progres"),
            ]
        ),
        make_pinyin_keyboard("u69_s4_p2_q4", "普通话", "pǔtōnghuà", "bahasa Mandarin standar", "putonghua"),
        make_sentence_builder(
            "u69_s4_p2_q5", "Apa yang Anda dengar?",
            "Semoga pekerjaan dan perkembangan kariermu selalu berjalan lancar.",
            "祝 你 今后 工作 顺利 事业 步步高升",
            "Zhù nǐ jīnhòu gōngzuò shùnlì shìyè bùbùgāoshēng",
            "祝你今后工作顺利，事业步步高升。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s4_p2_q6",
            "Berkat kerja sama semua pihak, proyek berjalan sangat lancar.",
            "在 大家 共同 努力 下 ， 项目 进展 十分 顺利 。",
            "Zài dàjiā gòngtóng nǔlì xià , xiàngmù jìnzhǎn shífēn shùnlì .",
            "在 公园 阳光 照耀 下 ， 草坪 显得 十分 翠绿 。",
            "Zài gōngyuán yángguāng zhàoyào xià , cǎopíng xiǎnde shífēn cuìlǜ .",
            "在 厨房 精心 烹调 下 ， 汤菜 闻着 十分 香浓 。",
            "Zài chúfáng jīngxīn pēngtiáo xià , tāngcài wénzhe shífēn xiāngnóng .",
            "在大家共同努力下，项目进展十分顺利。"
        ),
        make_picture_choice(
            "u69_s4_p2_q7", "顺利", "shùnlì", "lancar / sukses", "u69_s4_p2_opt7",
            [
                ("lancar / sukses", "art_tour_travel", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kebugaran", "art_sport_fitness", False),
            ]
        ),
        make_pinyin_keyboard("u69_s4_p2_q8", "顺利", "shùnlì", "lancar / sukses", "shunli"),
        make_sentence_builder(
            "u69_s4_p2_q9", "Susun kalimat berikut",
            "Berbicara Mandarin standar memudahkan komunikasi antarwilayah di Tiongkok.",
            "讲好 普通话 方便 大家 在 各地 交流 沟通",
            "Jiǎnghǎo pǔtōnghuà fāngbiàn dàjiā zài gèdì jiāoliú gōutōng",
            "讲好普通话方便大家在各地交流沟通。"
        ),
        make_match_pairs(
            "u69_s4_p2_q10", "u69_s4_p2_m10",
            [
                ("举", "jǔ", "mengangkat / beri contoh"),
                ("流利", "liúlì", "fasih / lancar"),
                ("普通话", "pǔtōnghuà", "Mandarin standar"),
                ("顺利", "shùnlì", "lancar / sukses"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 69 (抬头, 提出, 效果, 有效)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u69_s5_p1_q1", "抬头", "táitóu", "mengangkat kepala", "u69_s5_p1_opt1",
            [
                ("mengangkat kepala", "art_body_face", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u69_s5_p1_q2", "Susun kalimat berikut",
            "Mendengar ada yang mengetuk pintu dia mengangkat kepala melihatnya.",
            "听见 敲门声 他 抬头 往 门口 看 了 一眼",
            "Tīngjiàn qiāoménshēng tā táitóu wǎng ménkǒu kàn le yìyǎn",
            "听见敲门声，他抬头往门口看了一眼。"
        ),
        make_match_pairs(
            "u69_s5_p1_q3", "u69_s5_p1_m3",
            [
                ("抬头", "táitóu", "mengangkat kepala"),
                ("提出", "tíchū", "mengajukan / mengusulkan"),
                ("建议", "jiànyì", "saran / usulan"),
                ("门口", "ménkǒu", "pintu masuk"),
            ]
        ),
        make_pinyin_keyboard("u69_s5_p1_q4", "抬头", "táitóu", "mengangkat kepala", "taitou"),
        make_sentence_builder(
            "u69_s5_p1_q5", "Apa yang Anda dengar?",
            "Dalam rapat hari ini dia mengajukan banyak saran yang bernas.",
            "今天 会上 她 提出 了 许多 宝贵 的 建议",
            "Jīntiān huìshàng tā tíchū le xǔduō bǎoguì de jiànyì",
            "今天会上她提出了许多宝贵的建议。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s5_p1_q6",
            "Setelah bekerja lama sebaiknya menengadah memandang jauh mengistirahatkan mata.",
            "工作 久 了 要 抬头 远望 保护 眼睛 。",
            "Gōngzuò jiǔ le yào táitóu yuǎnwàng bǎohù yǎnjing .",
            "运动 完 了 要 及时 喝水 补充 水分 。",
            "Yùndòng wán le yào jíshí hēshuǐ bǔchōng shuǐfèn .",
            "放假 到 了 要 回家 陪伴 父母 聊天 。",
            "Fàngjià dào le yào huíjiā péibàn fùmǔ liáotiān .",
            "工作久了要抬头远望保护眼睛。"
        ),
        make_picture_choice(
            "u69_s5_p1_q7", "提出", "tíchū", "mengajukan / mengusulkan", "u69_s5_p1_opt7",
            [
                ("mengajukan / mengusulkan", "art_person_guru", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u69_s5_p1_q8", "提出", "tíchū", "mengajukan / mengusulkan", "tichu"),
        make_sentence_builder(
            "u69_s5_p1_q9", "Susun kalimat berikut",
            "Pelanggan mengajukan persyaratan baru terhadap jadwal pengiriman barang.",
            "客户 对 交货 时间 提出 了 新 的 要求",
            "Kèhù duì jiāohuò shíjiān tíchū le xīn de yāoqiú",
            "客户对交货时间提出了新的要求。"
        ),
        make_match_pairs(
            "u69_s5_p1_q10", "u69_s5_p1_m10",
            [
                ("抬头", "táitóu", "mengangkat kepala"),
                ("提出", "tíchū", "mengajukan / mengusulkan"),
                ("要求", "yāoqiú", "persyaratan / tuntutan"),
                ("客户", "kèhù", "pelanggan / klien"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u69_s5_p2_q1", "效果", "xiàoguǒ", "efek / hasil", "u69_s5_p2_opt1",
            [
                ("efek / hasil", "art_trophy_celebration", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u69_s5_p2_q2", "Susun kalimat berikut",
            "Metode pelatihan praktis ini memberikan hasil peningkatan yang sangat nyata.",
            "这种 实践 培训 方法 的 效果 非常 明显",
            "Zhèzhǒng shíjiàn péixùn fāngfǎ de xiàoguǒ fēicháng míngxiǎn",
            "这种实践培训方法的效果非常明显。"
        ),
        make_match_pairs(
            "u69_s5_p2_q3", "u69_s5_p2_m3",
            [
                ("效果", "xiàoguǒ", "efek / hasil"),
                ("有效", "yǒuxiào", "efektif / berlaku"),
                ("明显", "míngxiǎn", "nyata / jelas"),
                ("措施", "cuòshī", "langkah / tindakan"),
            ]
        ),
        make_pinyin_keyboard("u69_s5_p2_q4", "效果", "xiàoguǒ", "efek / hasil", "xiaoguo"),
        make_sentence_builder(
            "u69_s5_p2_q5", "Apa yang Anda dengar?",
            "Kita perlu mengambil langkah efektif untuk menekan biaya operasional.",
            "我们 必须 采取 有效 措施 降低 运营 成本",
            "Wǒmen bìxū cǎiqǔ yǒuxiào cuòshī jiàngdī yùnyíng chéngběn",
            "我们必须采取有效措施降低运营成本。",
            is_listening=True
        ),
        make_sentence_choice(
            "u69_s5_p2_q6",
            "Kartu anggota ini berlaku selama satu tahun sejak tanggal diterbitkan.",
            "这张 会员卡 在 一年 之内 都是 有效 的 。",
            "Zhèzhāng huìyuánkǎ zài yìnián zhīnèi dōushì yǒuxiào de .",
            "这座 图书馆 在 周末 全天 都是 开放 的 。",
            "Zhèzuò túshūguǎn zài zhōumò quántiān dōushì kāifàng de .",
            "这条 步行街 在 晚上 九点 都是 热闹 的 。",
            "Zhètiáo bùxíngjiē zài wǎnshang jiǔdiǎn dōushì rènao de .",
            "这张会员卡在一年之内都是有效的。"
        ),
        make_picture_choice(
            "u69_s5_p2_q7", "有效", "yǒuxiào", "efektif / berlaku", "u69_s5_p2_opt7",
            [
                ("efektif / berlaku", "art_med_healthy", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u69_s5_p2_q8", "有效", "yǒuxiào", "efektif / berlaku", "youxiao"),
        make_sentence_builder(
            "u69_s5_p2_q9", "Susun kalimat berikut",
            "Komunikasi yang efektif dapat membantu tim menyelesaikan pekerjaan lebih cepat.",
            "有效 沟通 能 帮助 团队 更快 完成 任务",
            "Yǒuxiào gōutōng néng bāngzhù tuánduì gèngkuài wánchéng rènwu",
            "有效沟通能帮助团队更快完成任务。"
        ),
        make_match_pairs(
            "u69_s5_p2_q10", "u69_s5_p2_m10",
            [
                ("抬头", "táitóu", "mengangkat kepala"),
                ("提出", "tíchū", "mengajukan"),
                ("效果", "xiàoguǒ", "efek / hasil"),
                ("有效", "yǒuxiào", "efektif / berlaku"),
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
// BAB 69: Kinerja, Promosi & Profesionalisme - STAGE {stage_num}
// =========================================================================

val bab69Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab69Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab69Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
