#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 80 Kotlin Data Files (Stage 1 to Stage 5)
BAB 80: Energi, Mesin & Infrastruktur Modern (能源动力、机械工程与设施)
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
    for _, _, t in pairs:
        assert len(t) <= 28, f"Match pair translation too long ({len(t)}): {t}"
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
# STAGE 1: Fondasi Kosakata Inti Bab 80 (厂, 底下, 高于, 工厂)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u80_s1_p1_q1", "厂", "chǎng", "pabrik / instalasi", "u80_s1_p1_opt1",
            [
                ("pabrik / instalasi", "art_work_office", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u80_s1_p1_q2", "Susun kalimat berikut",
            "Pembangkit listrik tenaga angin di pinggir kota memasok listrik bersih.",
            "郊区 这座 发电 厂 为 城市 提供 清洁 电力",
            "Jiāoqū zhèzuò fādiàn chǎng wèi chéngshì tígōng qīngjié diànlì",
            "郊区这座发电厂为城市提供清洁电力。"
        ),
        make_match_pairs(
            "u80_s1_p1_q3", "u80_s1_p1_m3",
            [
                ("厂", "chǎng", "pabrik / instalasi"),
                ("底下", "dǐxia", "di bawah"),
                ("电力", "diànlì", "tenaga listrik"),
                ("安全", "ānquán", "keselamatan"),
            ]
        ),
        make_pinyin_keyboard("u80_s1_p1_q4", "厂", "chǎng", "pabrik / instalasi", "chang"),
        make_sentence_builder(
            "u80_s1_p1_q5", "Apa yang Anda dengar?",
            "Di bawah jembatan besar ini terdapat jalur pejalan kaki dan sungai.",
            "这座 大桥 底下 是 河道 和 步行 绿道",
            "Zhèzuò dàqiáo dǐxia shì hédào hé bùxíng lǜdào",
            "这座大桥底下是河道和步行绿道。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s1_p1_q6",
            "Kunci pas yang jatuh ternyata berada di bawah meja kerja.",
            "掉落 的 工具 原来 就 在 工作台 底下 。",
            "Diàoluò de gōngjù yuánlái jiù zài gōngzuòtái dǐxia .",
            "新鲜 的 水果 已经 放进 厨房 冰箱 里面 。",
            "Xīnxiān de shuǐguǒ yǐjīng fàngjìn chúfáng bīngxiāng lǐmiàn .",
            "今天 的 报纸 整齐 摆在 客厅 茶几 上面 。",
            "Jīntiān de bàozhǐ zhěngqí bǎizài kètīng chájī shàngmian .",
            "掉落的工具原来就在工作台底下。"
        ),
        make_picture_choice(
            "u80_s1_p1_q7", "底下", "dǐxia", "di bawah", "u80_s1_p1_opt7",
            [
                ("di bawah", "art_pos_down", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u80_s1_p1_q8", "底下", "dǐxia", "di bawah", "dixia"),
        make_sentence_builder(
            "u80_s1_p1_q9", "Susun kalimat berikut",
            "Para pekerja beristirahat sejenak di bawah naungan pohon rindang.",
            "工人们 在 大树 底下 乘凉 休息 一会儿",
            "Gōngrénmen zài dàshù dǐxia chéngliáng xiūxi yíhuìr",
            "工人们在大树底下乘凉休息一会儿。"
        ),
        make_match_pairs(
            "u80_s1_p1_q10", "u80_s1_p1_m10",
            [
                ("厂", "chǎng", "pabrik / instalasi"),
                ("底下", "dǐxia", "di bawah"),
                ("工具", "gōngjù", "perkakas / alat"),
                ("绿道", "lǜdào", "jalur hijau"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u80_s1_p2_q1", "高于", "gāoyú", "lebih tinggi dari", "u80_s1_p2_opt1",
            [
                ("lebih tinggi dari", "art_pos_up", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u80_s1_p2_q2", "Susun kalimat berikut",
            "Efisiensi mesin baru ini jauh lebih tinggi dari standar industri.",
            "这台 新 机器 的 效率 远 高于 行业 标准",
            "Zhètái xīn jīqì de xiàolǜ yuǎn gāoyú hángyè biāozhǔn",
            "这台新机器的效率远高于行业标准。"
        ),
        make_match_pairs(
            "u80_s1_p2_q3", "u80_s1_p2_m3",
            [
                ("高于", "gāoyú", "lebih tinggi dari"),
                ("工厂", "gōngchǎng", "pabrik"),
                ("机器", "jīqì", "mesin"),
                ("智能", "zhìnéng", "pintar / cerdas"),
            ]
        ),
        make_pinyin_keyboard("u80_s1_p2_q4", "高于", "gāoyú", "lebih tinggi dari", "gaoyu"),
        make_sentence_builder(
            "u80_s1_p2_q5", "Apa yang Anda dengar?",
            "Pabrik pintar modern ini menggunakan tenaga surya untuk seluruh operasionalnya.",
            "这座 现代 工厂 全面 使用 太阳能 电力 运行",
            "Zhèzuò xiàndài gōngchǎng quánmiàn shǐyòng tàiyángnéng diànlì yùnxíng",
            "这座现代工厂全面使用太阳能电力运行。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s1_p2_q6",
            "Di dalam pabrik setiap karyawan wajib mematuhi aturan keselamatan kerja.",
            "进入 工厂 车间 必须 严格 遵守 安全 规定 。",
            "Jìnrù gōngchǎng chējiān bìxū yángé zūnshǒu ānquán guīdìng .",
            "来到 海边 沙滩 可以 欣赏 美丽 日落 景色 。",
            "Láidào hǎibiān shātān kěyǐ xīnshǎng měilì rìluò jǐngsè .",
            "走进 社区 书店 能够 借阅 许多 经典 图书 。",
            "Zǒujìn shèqū shūdiàn nénggòu jièyuè xǔduō jīngdiǎn túshū .",
            "进入工厂车间必须严格遵守安全规定。"
        ),
        make_picture_choice(
            "u80_s1_p2_q7", "工厂", "gōngchǎng", "pabrik", "u80_s1_p2_opt7",
            [
                ("pabrik", "art_edu_school", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u80_s1_p2_q8", "工厂", "gōngchǎng", "pabrik", "gongchang"),
        make_sentence_builder(
            "u80_s1_p2_q9", "Susun kalimat berikut",
            "Pangsa energi terbarukan tahun ini lebih tinggi dari tahun sebelumnya.",
            "今年 清洁 能源 比例 高于 去年 水平",
            "Jīnnián qīngjié néngyuán bǐlì gāoyú qùnián shuǐpíng",
            "今年清洁能源比例高于去年水平。"
        ),
        make_match_pairs(
            "u80_s1_p2_q10", "u80_s1_p2_m10",
            [
                ("厂", "chǎng", "pabrik / instalasi"),
                ("底下", "dǐxia", "di bawah"),
                ("高于", "gāoyú", "lebih tinggi dari"),
                ("工厂", "gōngchǎng", "pabrik"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 80 (功课, 积累, 加油, 加油站)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u80_s2_p1_q1", "功课", "gōngkè", "tugas pelajaran", "u80_s2_p1_opt1",
            [
                ("tugas pelajaran", "art_edu_study", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u80_s2_p1_q2", "Susun kalimat berikut",
            "Sebelum proyek dimulai tim teknisi mempelajari pekerjaan rumah teknis secara mendalam.",
            "动工 前 工程师 们 做足 了 技术 功课",
            "Dònggōng qián gōngchéngshī men zuòzú le jìshù gōngkè",
            "动工前工程师们做足了技术功课。"
        ),
        make_match_pairs(
            "u80_s2_p1_q3", "u80_s2_p1_m3",
            [
                ("功课", "gōngkè", "tugas pelajaran"),
                ("积累", "jīlěi", "mengakumulasi"),
                ("经验", "jīngyàn", "pengalaman"),
                ("温习", "wēnxí", "mengulang materi"),
            ]
        ),
        make_pinyin_keyboard("u80_s2_p1_q4", "功课", "gōngkè", "tugas pelajaran", "gongke"),
        make_sentence_builder(
            "u80_s2_p1_q5", "Apa yang Anda dengar?",
            "Pengalaman rekayasa yang terakumulasi bertahun-tahun sangat berharga bagi tim.",
            "多年 积累 的 工程 经验 对 团队 十分 宝贵",
            "Duōnián jīlěi de gōngchéng jīngyàn duì tuánduì shífēn bǎoguì",
            "多年积累的工程经验对团队十分宝贵。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s2_p1_q6",
            "Belajar bahasa membutuhkan akumulasi kosakata secara rutin setiap hari.",
            "学习 语言 需要 每天 坚持 积累 新 词语 。",
            "Xuéxí yǔyán xūyào měitiān jiānchí jīlěi xīn cíyǔ .",
            "秋天 旅游 适合 大家 结伴 欣赏 满山 红叶 。",
            "Qiūtiān lǚyóu shìhé dàjiā jiébàn xīnshǎng mǎnshān hóngyè .",
            "今天 食堂 推出 许多 清淡 营养 的 素菜 。",
            "Jīntiān shítáng tuīchū xǔduō qīngdàn yíngyǎng de sùcài .",
            "学习语言需要每天坚持积累新词语。"
        ),
        make_picture_choice(
            "u80_s2_p1_q7", "积累", "jīlěi", "mengakumulasi", "u80_s2_p1_opt7",
            [
                ("mengakumulasi", "art_edu_book_chinese", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u80_s2_p1_q8", "积累", "jīlěi", "mengakumulasi / kumpulkan", "jilei"),
        make_sentence_builder(
            "u80_s2_p1_q9", "Susun kalimat berikut",
            "Setiap malam adik selalu menuntaskan semua tugas pelajaran tepat waktu.",
            "每天 晚上 弟弟 都 按时 完成 所有 功课",
            "Měitiān wǎnshang dìdi dōu ànshí wánchéng suǒyǒu gōngkè",
            "每天晚上弟弟都按时完成所有功课。"
        ),
        make_match_pairs(
            "u80_s2_p1_q10", "u80_s2_p1_m10",
            [
                ("功课", "gōngkè", "tugas pelajaran"),
                ("积累", "jīlěi", "mengakumulasi"),
                ("工程", "gōngchéng", "proyek rekayasa"),
                ("宝贵", "bǎoguì", "berharga"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u80_s2_p2_q1", "加油", "jiāyóu", "mengisi BBM / semangat", "u80_s2_p2_opt1",
            [
                ("mengisi BBM / semangat", "art_trophy_celebration", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u80_s2_p2_q2", "Susun kalimat berikut",
            "Semua teman bersorak memberi semangat agar tim menyelesaikan proyek tepat waktu.",
            "大家 一起 为 团队 加油 鼓励 按时 完工",
            "Dàjiā yìqǐ wèi tuánduì jiāyóu gǔlì ànshí wángōng",
            "大家一起为团队加油，鼓励按时完工。"
        ),
        make_match_pairs(
            "u80_s2_p2_q3", "u80_s2_p2_m3",
            [
                ("加油", "jiāyóu", "isi BBM / semangat"),
                ("加油站", "jiāyóuzhàn", "pom bensin / SPBU"),
                ("充电", "chōngdiàn", "mengisi daya listrik"),
                ("附近", "fùjìn", "di sekitar / dekat"),
            ]
        ),
        make_pinyin_keyboard("u80_s2_p2_q4", "加油", "jiāyóu", "mengisi BBM / semangat", "jiayou"),
        make_sentence_builder(
            "u80_s2_p2_q5", "Apa yang Anda dengar?",
            "Di dekat jalan tol ini terdapat pom bensin sekaligus stasiun pengisian listrik.",
            "高速 路口 附近 有 加油站 和 充电 设施",
            "Gāosù lùkǒu fùjìn yǒu jiāyóuzhàn hé chōngdiàn shèshī",
            "高速路口附近有加油站和充电设施。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s2_p2_q6",
            "Di pom bensin dilarang keras menyalakan api demi keselamatan bersama.",
            "加油站 内 严禁 烟火 ， 请 大家 注意 安全 。",
            "Jiāyóuzhàn nèi yánjìn yānhuǒ , qǐng dàjiā zhùyì ānquán .",
            "图书馆 内 保持 安静 ， 请 大家 轻声 交流 。",
            "Túshūguǎn nèi bǎochí ānjìng , qǐng dàjiā qīngshēng jiāoliú .",
            "植物园 内 景色 秀丽 ， 欢迎 游客 拍照 留念 。",
            "Zhíwùyuán nèi jǐngsè xiùlì , huānyíng yóukè pāizhào liúniàn .",
            "加油站内严禁烟火，请大家注意安全。"
        ),
        make_picture_choice(
            "u80_s2_p2_q7", "加油站", "jiāyóuzhàn", "pom bensin / SPBU", "u80_s2_p2_opt7",
            [
                ("pom bensin / SPBU", "art_trans_car", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u80_s2_p2_q8", "加油站", "jiāyóuzhàn", "pom bensin / SPBU", "jiayouzhan"),
        make_sentence_builder(
            "u80_s2_p2_q9", "Susun kalimat berikut",
            "Bahan bakar mobil hampir habis, mari mampir mengisi BBM di depan.",
            "汽车 油 快 没 了 我们 去 前面 加油 吧",
            "Qìchē yóu kuài méi le wǒmen qù qiánmiàn jiāyóu ba",
            "汽车油快没了，我们去前面加油吧。"
        ),
        make_match_pairs(
            "u80_s2_p2_q10", "u80_s2_p2_m10",
            [
                ("功课", "gōngkè", "tugas pelajaran"),
                ("积累", "jīlěi", "mengakumulasi"),
                ("加油", "jiāyóu", "isi BBM / semangat"),
                ("加油站", "jiāyóuzhàn", "pom bensin"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 80 (叫作, 空气, 力气, 能否)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u80_s3_p1_q1", "叫作", "jiàozuò", "disebut / dinamakan", "u80_s3_p1_opt1",
            [
                ("disebut / dinamakan", "art_body_mouth", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u80_s3_p1_q2", "Susun kalimat berikut",
            "Sumber energi ramah lingkungan seperti angin dan surya disebut energi bersih.",
            "风能 和 太阳能 这类 能源 叫作 清洁 能源",
            "Fēngnéng hé tàiyángnéng zhèlèi néngyuán jiàozuò qīngjié néngyuán",
            "风能和太阳能这类能源叫作清洁能源。"
        ),
        make_match_pairs(
            "u80_s3_p1_q3", "u80_s3_p1_m3",
            [
                ("叫作", "jiàozuò", "disebut / dinamakan"),
                ("空气", "kōngqì", "udara / atmosfer"),
                ("清新", "qīngxīn", "segar / bersih"),
                ("绿化", "lǜhuà", "penghijauan"),
            ]
        ),
        make_pinyin_keyboard("u80_s3_p1_q4", "叫作", "jiàozuò", "disebut / dinamakan", "jiaozuo"),
        make_sentence_builder(
            "u80_s3_p1_q5", "Apa yang Anda dengar?",
            "Berkat penghijauan kota dan energi bersih udara di sini makin segar.",
            "城市 绿化 改善 后 这里 的 空气 越来越 清新",
            "Chéngshì lǜhuà gǎishàn hòu zhèlǐ de kōngqì yuèláiyuè qīngxīn",
            "城市绿化改善后，这里的空气越来越清新。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s3_p1_q6",
            "Buka jendela ruangan supaya udara segar dapat mengalir masuk.",
            "打开 窗户 让 室外 新鲜 空气 流通 进来 。",
            "Dǎkāi chuānghu ràng shìwài xīnxiān kōngqì liútōng jìnlái .",
            "乘坐 高铁 去 隔壁 城市 只需 半小时 时间 。",
            "Chéngzuò gāotiě qù gébì chéngshì zhǐxū bànxiǎoshí shíjiān .",
            "保存 重要 文件 最好 备份 两份 防止 丢失 。",
            "Bǎocún zhòngyào wénjiàn zuìhǎo bèifèn liǎngfèn fángzhǐ diūshī .",
            "打开窗户让室外新鲜空气流通进来。"
        ),
        make_picture_choice(
            "u80_s3_p1_q7", "空气", "kōngqì", "udara / atmosfer", "u80_s3_p1_opt7",
            [
                ("udara / atmosfer", "art_weather_sunny", True),
                ("kemeja", "art_cloth_shirt", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u80_s3_p1_q8", "空气", "kōngqì", "udara / atmosfer", "kongqi"),
        make_sentence_builder(
            "u80_s3_p1_q9", "Susun kalimat berikut",
            "Jembatan megah di atas sungai ini dinamakan Jembatan Persahabatan.",
            "这座 横跨 大江 的 大桥 叫作 友谊 桥",
            "Zhèzuò héngkuà dàjiāng de dàqiáo jiàozuò Yǒuyì Qiáo",
            "这座横跨大江的大桥叫作友谊桥。"
        ),
        make_match_pairs(
            "u80_s3_p1_q10", "u80_s3_p1_m10",
            [
                ("叫作", "jiàozuò", "disebut / dinamakan"),
                ("空气", "kōngqì", "udara / atmosfer"),
                ("流通", "liútōng", "mengalir / sirkulasi"),
                ("清洁", "qīngjié", "bersih"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u80_s3_p2_q1", "力气", "lìqi", "tenaga fisik", "u80_s3_p2_opt1",
            [
                ("tenaga fisik", "art_sport_fitness", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u80_s3_p2_q2", "Susun kalimat berikut",
            "Mesin pengangkat otomatis menghemat sangat banyak tenaga fisik pekerja.",
            "自动 起重 机器 为 工人 省下 许多 力气",
            "Zìdòng qǐzhòng jīqì wèi gōngrén shěngxià xǔduō lìqi",
            "自动起重机器为工人省下许多力气。"
        ),
        make_match_pairs(
            "u80_s3_p2_q3", "u80_s3_p2_m3",
            [
                ("力气", "lìqi", "tenaga fisik"),
                ("能否", "néngfǒu", "apakah bisa / dapatkah"),
                ("省下", "shěngxià", "menghemat"),
                ("按期", "ànqī", "sesuai jadwal"),
            ]
        ),
        make_pinyin_keyboard("u80_s3_p2_q4", "力气", "lìqi", "tenaga fisik", "liqi"),
        make_sentence_builder(
            "u80_s3_p2_q5", "Apa yang Anda dengar?",
            "Dapatkah proyek jembatan baru ini diselesaikan tepat sesuai jadwal?",
            "请问 这座 新 大桥 能否 按期 建成 通车",
            "Qǐngwèn zhèzuò xīn dàqiáo néngfǒu ànqī jiànchéng tōngchē",
            "请问这座新大桥能否按期建成通车？",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s3_p2_q6",
            "Dapatkah teknisi memperbaiki mesin pendingin ini hari ini juga?",
            "请问 维修 师傅 今天 能否 修好 这台 空调 ？",
            "Qǐngwèn wéixiū shīfu jīntiān néngfǒu xiūhǎo zhètái kōngtiáo ?",
            "请问 餐厅 厨师 中午 准备 什么 特色 菜品 ？",
            "Qǐngwèn cāntīng chúshī zhōngwǔ zhǔnbèi shénme tèsè càipǐn ?",
            "请问 火车 站台 几点 开始 检票 组织 进站 ？",
            "Qǐngwèn huǒchē zhàntái jǐdiǎn kāishǐ jiǎnpiào zǔzhī jìnzhàn ?",
            "请问维修师傅今天能否修好这台空调？"
        ),
        make_picture_choice(
            "u80_s3_p2_q7", "能否", "néngfǒu", "apakah bisa", "u80_s3_p2_opt7",
            [
                ("apakah bisa", "art_log_question", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("tidur", "art_action_sleep", False),
            ]
        ),
        make_pinyin_keyboard("u80_s3_p2_q8", "能否", "néngfǒu", "apakah bisa / dapatkah", "nengfou"),
        make_sentence_builder(
            "u80_s3_p2_q9", "Susun kalimat berikut",
            "Kotak peralatan ini sangat berat, perlu dua orang untuk mengangkatnya.",
            "这个 工具箱 太 重 我 一个人 没 力气 搬",
            "Zhège gōngjùxiāng tài zhòng wǒ yígèrén méi lìqi bān",
            "这个工具箱太重，我一个人没力气搬。"
        ),
        make_match_pairs(
            "u80_s3_p2_q10", "u80_s3_p2_m10",
            [
                ("叫作", "jiàozuò", "disebut"),
                ("空气", "kōngqì", "udara"),
                ("力气", "lìqi", "tenaga fisik"),
                ("能否", "néngfǒu", "apakah bisa"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 80 (气, 桥, 受不了, 污染)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u80_s4_p1_q1", "气", "qì", "udara / gas / napas", "u80_s4_p1_opt1",
            [
                ("udara / gas / napas", "art_weather_cold", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u80_s4_p1_q2", "Susun kalimat berikut",
            "Ban sepeda kurang angin, mari kita pompa dulu di bengkel depan.",
            "自行车 轮胎 没 气 了 我们 去 前面 打气",
            "Zìxíngchē lúntāi méi qì le wǒmen qù qiánmiàn dǎqì",
            "自行车轮胎没气了，我们去前面打气。"
        ),
        make_match_pairs(
            "u80_s4_p1_q3", "u80_s4_p1_m3",
            [
                ("气", "qì", "udara / gas / napas"),
                ("桥", "qiáo", "jembatan"),
                ("轮胎", "lúntāi", "ban kendaraan"),
                ("连接", "liánjiē", "menghubungkan"),
            ]
        ),
        make_pinyin_keyboard("u80_s4_p1_q4", "气", "qì", "udara / gas / napas", "qi"),
        make_sentence_builder(
            "u80_s4_p1_q5", "Apa yang Anda dengar?",
            "Jembatan modern ini menghubungkan kedua sisi sungai dengan sangat kokoh.",
            "这座 现代 大 桥 牢固 地 连接 了 河岸 两边",
            "Zhèzuò xiàndài dà qiáo láogù de liánjiē le hé'àn liǎngbiān",
            "这座现代大桥牢固地连接了河岸两边。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s4_p1_q6",
            "Di atas jembatan batu kuno ini kita bisa menikmati pemandangan sungai.",
            "站在 这座 古石 桥 上 可以 欣赏 美丽 江景 。",
            "Zhànzài zhèzuò gǔshí qiáo shang kěyǐ xīnshǎng měilì jiāngjǐng .",
            "坐在 那间 咖啡 店 里 可以 听着 轻柔 音乐 。",
            "Zuòzài nàjiān kāfēi diàn li kěyǐ tīngzhe qīngróu yīnyuè .",
            "走在 这条 商业 街 上 可以 挑选 各种 特产 。",
            "Zǒuzài zhètiáo shāngyè jiē shang kěyǐ tiāoxuǎn gèzhǒng tèchǎn .",
            "站在这座古石桥上可以欣赏美丽江景。"
        ),
        make_picture_choice(
            "u80_s4_p1_q7", "桥", "qiáo", "jembatan", "u80_s4_p1_opt7",
            [
                ("jembatan", "art_tour_travel", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u80_s4_p1_q8", "桥", "qiáo", "jembatan", "qiao"),
        make_sentence_builder(
            "u80_s4_p1_q9", "Susun kalimat berikut",
            "Setelah selesai menaiki tangga tinggi dia berhenti sejenak mengatur napas.",
            "爬上 楼梯 后 他 停下来 歇 了 一口 气",
            "Páshàng lóutī hòu tā tíngxiàlái xiē le yìkǒu qì",
            "爬上楼梯后他停下来歇了一口气。"
        ),
        make_match_pairs(
            "u80_s4_p1_q10", "u80_s4_p1_m10",
            [
                ("气", "qì", "udara / gas / napas"),
                ("桥", "qiáo", "jembatan"),
                ("牢固", "láogù", "kokoh / kuat"),
                ("江景", "jiāngjǐng", "pemandangan sungai"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u80_s4_p2_q1", "受不了", "shòubuliǎo", "tak tahan", "u80_s4_p2_opt1",
            [
                ("tak tahan", "art_weather_hot", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u80_s4_p2_q2", "Susun kalimat berikut",
            "Suara bising konstruksi di luar membuat orang tidak tahan bekerja tenang.",
            "外面 噪音 太大 实在 让 人 有点 受不了",
            "Wàimiàn zàoyīn tàidà shízài ràng rén yǒudiǎn shòubuliǎo",
            "外面噪音太大，实在让人有点受不了。"
        ),
        make_match_pairs(
            "u80_s4_p2_q3", "u80_s4_p2_m3",
            [
                ("受不了", "shòubuliǎo", "tak tahan"),
                ("污染", "wūrǎn", "polusi / mencemari"),
                ("噪音", "zàoyīn", "kebisingan"),
                ("治理", "zhìlǐ", "menanggulangi"),
            ]
        ),
        make_pinyin_keyboard("u80_s4_p2_q4", "受不了", "shòubuliǎo", "tak tahan", "shoubuliao"),
        make_sentence_builder(
            "u80_s4_p2_q5", "Apa yang Anda dengar?",
            "Pabrik baru ini dilengkapi teknologi canggih untuk mencegah polusi lingkungan.",
            "新 工厂 安装 环保 设备 防止 环境 污染",
            "Xīn gōngchǎng ānzhuāng huánbǎo shèbèi fángzhǐ huánjìng wūrǎn",
            "新工厂安装环保设备，防止环境污染。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s4_p2_q6",
            "Mengurangi penggunaan plastik sekali pakai membantu mencegah polusi laut.",
            "减少 使用 塑料袋 能 有效 避免 海洋 污染 。",
            "Jiǎnshǎo shǐyòng sùliàodài néng yǒuxiào bìmiǎn hǎiyáng wūrǎn .",
            "坚持 每天 早晨 跑步 能 明显 增强 身体 素质 。",
            "Jiānchí měitiān zǎochen pǎobù néng míngxiǎn zēngqiáng shēntǐ sùzhì .",
            "提前 预订 酒店 房间 能 享受 更 低 优惠 价格 。",
            "Tíqián yùdìng jiǔdiàn fángjiān néng xiǎngshòu gèng dī yōuhuì jiàgé .",
            "减少使用塑料袋能有效避免海洋污染。"
        ),
        make_picture_choice(
            "u80_s4_p2_q7", "污染", "wūrǎn", "polusi / mencemari", "u80_s4_p2_opt7",
            [
                ("polusi / mencemari", "art_weather_rain", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u80_s4_p2_q8", "污染", "wūrǎn", "polusi / mencemari", "wuran"),
        make_sentence_builder(
            "u80_s4_p2_q9", "Susun kalimat berikut",
            "Cuaca siang hari terlalu panas, rasanya hampir tidak tahan keluar rumah.",
            "今天 中午 天气 太 热 我 简直 受不了 了",
            "Jīntiān zhōngwǔ tiānqì tài rè wǒ jiǎnzhí shòubuliǎo le",
            "今天中午天气太热，我简直受不了了。"
        ),
        make_match_pairs(
            "u80_s4_p2_q10", "u80_s4_p2_m10",
            [
                ("气", "qì", "udara / gas"),
                ("桥", "qiáo", "jembatan"),
                ("受不了", "shòubuliǎo", "tak tahan"),
                ("污染", "wūrǎn", "polusi / mencemari"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 80 (修, 修理, 愉快, 之间)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u80_s5_p1_q1", "修", "xiū", "membangun / memperbaiki", "u80_s5_p1_opt1",
            [
                ("membangun / memperbaiki", "art_work_gentleman", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u80_s5_p1_q2", "Susun kalimat berikut",
            "Pemerintah membangun jalan raya dan jembatan baru bagi warga desa.",
            "政府 为 乡村 修 了 宽阔 的 新 公路 和 桥",
            "Zhèngfǔ wèi xiāngcūn xiū le kuānkuò de xīn gōnglù hé qiáo",
            "政府为乡村修了宽阔的新公路和桥。"
        ),
        make_match_pairs(
            "u80_s5_p1_q3", "u80_s5_p1_m3",
            [
                ("修", "xiū", "membangun / perbaiki"),
                ("修理", "xiūlǐ", "memperbaiki / servis"),
                ("公路", "gōnglù", "jalan raya"),
                ("师傅", "shīfu", "teknisi / master"),
            ]
        ),
        make_pinyin_keyboard("u80_s5_p1_q4", "修", "xiū", "membangun / memperbaiki", "xiu"),
        make_sentence_builder(
            "u80_s5_p1_q5", "Apa yang Anda dengar?",
            "Mesin yang rusak itu sudah diperbaiki tuntas oleh teknisi ahli.",
            "那台 故障 机器 已经 被 师傅 修理 好 了",
            "Nàtái gùzhàng jīqì yǐjīng bèi shīfu xiūlǐ hǎo le",
            "那台故障机器已经被师傅修理好了。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s5_p1_q6",
            "Lampu jalan di depan kampus sedang diperbaiki oleh petugas listrik.",
            "校门口 的 路灯 正在 由 电工 师傅 修理 。",
            "Xiàoménkǒu de lùdēng zhèngzài yóu diàngōng shīfu xiūlǐ .",
            "操场上 的 学生 正在 跟着 体育 教练 跑步 。",
            "Cāochǎngshang de xuésheng zhèngzài gēnzhe tǐyù jiàoliàn pǎobù .",
            "博物馆 的 展厅 正在 展出 古代 青铜 器皿 。",
            "Bówùguǎn de zhǎntīng zhèngzài zhǎnchū gǔdài qīngtóng qìmǐn .",
            "校门口的路灯正在由电工师傅修理。"
        ),
        make_picture_choice(
            "u80_s5_p1_q7", "修理", "xiūlǐ", "memperbaiki / servis", "u80_s5_p1_opt7",
            [
                ("memperbaiki / servis", "art_work_office", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u80_s5_p1_q8", "修理", "xiūlǐ", "memperbaiki / servis", "xiuli"),
        make_sentence_builder(
            "u80_s5_p1_q9", "Susun kalimat berikut",
            "Jalur rel kereta cepat yang baru dibangun memendekkan waktu tempuh.",
            "新 修 的 高铁 线路 缩短 了 两地 车程",
            "Xīn xiū de gāotiě xiànlù suōduǎn le liǎngdì chēchéng",
            "新修的高铁线路缩短了两地车程。"
        ),
        make_match_pairs(
            "u80_s5_p1_q10", "u80_s5_p1_m10",
            [
                ("修", "xiū", "membangun / perbaiki"),
                ("修理", "xiūlǐ", "memperbaiki / servis"),
                ("故障", "gùzhàng", "gangguan / rusak"),
                ("缩短", "suōduǎn", "memperpendek"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u80_s5_p2_q1", "愉快", "yúkuài", "gembira / menyenangkan", "u80_s5_p2_opt1",
            [
                ("gembira / menyenangkan", "art_med_healthy", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u80_s5_p2_q2", "Susun kalimat berikut",
            "Kerja sama proyek energi bersih antara kedua tim berjalan menyenangkan.",
            "两个 团队 之间 的 项目 合作 十分 愉快",
            "Liǎngge tuánduì zhījiān de xiàngmù hézuò shífēn yúkuài",
            "两个团队之间的项目合作十分愉快。"
        ),
        make_match_pairs(
            "u80_s5_p2_q3", "u80_s5_p2_m3",
            [
                ("愉快", "yúkuài", "gembira / menyenangkan"),
                ("之间", "zhījiān", "di antara"),
                ("信任", "xìnrèn", "kepercayaan"),
                ("桥梁", "qiáoliáng", "jembatan penghubung"),
            ]
        ),
        make_pinyin_keyboard("u80_s5_p2_q4", "愉快", "yúkuài", "gembira / menyenangkan", "yukuai"),
        make_sentence_builder(
            "u80_s5_p2_q5", "Apa yang Anda dengar?",
            "Kereta cepat menghubungkan perjalanan antarkota menjadi makin dekat dan cepat.",
            "高铁 让 两座 城市 之间 的 距离 变近 了",
            "Gāotiě ràng liǎngzuò chéngshì zhījiān de jùlí biànjìn le",
            "高铁让两座城市之间的距离变近了。",
            is_listening=True
        ),
        make_sentence_choice(
            "u80_s5_p2_q6",
            "Semoga perjalanan dinasmu menyenangkan dan pekerjaan lancar sampai kembali!",
            "祝 你 旅途 愉快 ， 一切 顺利 平安 归来 ！",
            "Zhù nǐ lǚtú yúkuài , yíqiè shùnlì píng'ān guīlái !",
            "请 把 房间 灯光 关好 ， 养成 节约 好 习惯 ！",
            "Qǐng bǎ fángjiān dēngguāng guānhǎo , yǎngchéng jiéyuē hǎo xíguàn !",
            "记得 明天 带上 证件 ， 准时 参加 资格 考试 ！",
            "Jìde míngtiān dàishàng zhèngjiàn , zhǔnshí cānjiā zīgé kǎoshì !",
            "祝你旅途愉快，一切顺利平安归来！"
        ),
        make_picture_choice(
            "u80_s5_p2_q7", "之间", "zhījiān", "di antara", "u80_s5_p2_opt7",
            [
                ("di antara", "art_two_friends", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u80_s5_p2_q8", "之间", "zhījiān", "di antara", "zhijian"),
        make_sentence_builder(
            "u80_s5_p2_q9", "Susun kalimat berikut",
            "Rekan kerja saling memahami membangun kepercayaan di antara seluruh anggota.",
            "同事 之间 互相 理解 建立 了 深厚 信任",
            "Tóngshì zhījiān hùxiāng lǐjiě jiànlì le shēnhòu xìnrèn",
            "同事之间互相理解，建立了深厚信任。"
        ),
        make_match_pairs(
            "u80_s5_p2_q10", "u80_s5_p2_m10",
            [
                ("修", "xiū", "membangun / perbaiki"),
                ("修理", "xiūlǐ", "memperbaiki"),
                ("愉快", "yúkuài", "menyenangkan"),
                ("之间", "zhījiān", "di antara"),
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
// BAB 80: Energi, Mesin & Infrastruktur Modern - STAGE {stage_num}
// =========================================================================

val bab80Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab80Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab80Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
