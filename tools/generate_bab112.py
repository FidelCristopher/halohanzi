#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 112 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 112: Etika Pergaulan, Sopan Santun & Penghormatan (社交礼仪与尊重待人)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-19).
"""

import os

EXTRA_DISTRACTORS = [
    "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m",
    "n", "q", "r", "s", "t", "w", "x", "y", "z", "c", "k", "p"
]


def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in EXTRA_DISTRACTORS:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"


def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), (
        f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"
    )
    for tok in h_tokens:
        assert tok not in {"。", "，", "？", "！", ".", ",", "?", "!"}, (
            f"Rule 16 violation: standalone punctuation token '{tok}' in '{h}'"
        )


def make_picture_choice(ex_id, hanzi, pinyin, translation, opt_prefix, options):
    drawables = [d for _, d, _ in options]
    assert len(drawables) == len(set(drawables)), f"Rule 8 duplicate drawable in {ex_id}: {drawables}"
    for d in drawables:
        assert d.startswith("art_"), f"Rule 14 violation in {ex_id}: {d} must start with art_"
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


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin)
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
    for h, p, t in pairs:
        assert len(t) <= 28, f"MatchPair translation too long ({len(t)} chars): '{t}' in {ex_id}"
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


stages = {
    # =========================================================================
    # STAGE 1: 称赞, 重复, 待遇, 等待
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u112_s1_p1_q1", "称赞", "chēngzàn", "memuji", "u112_s1_p1_o1",
                [
                    ("memuji", "art_trophy_celebration", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("hujan deras", "art_weather_rain", False),
                    ("sepatu", "art_cloth_shoes", False),
                ]
            ),
            make_sentence_builder(
                "u112_s1_p1_q2", "Susun kalimat berikut",
                "Semua tamu memuji keramahannya dalam menjamu pengunjung.",
                "客人们 都 称赞 她 热情 周到 的 服务",
                "Kèrénmen dōu chēngzàn tā rèqíng zhōudào de fúwù",
                "客人们都称赞她热情周到的服务。"
            ),
            make_match_pairs(
                "u112_s1_p1_q3", "u112_s1_p1_m1",
                [
                    ("称赞", "chēngzàn", "memuji"),
                    ("重复", "chóngfù", "mengulang"),
                    ("服务", "fúwù", "pelayanan"),
                    ("练习", "liànxí", "berlatih"),
                ]
            ),
            make_pinyin_keyboard("u112_s1_p1_q4", "称赞", "chēngzàn", "memuji", "chengzan"),
            make_sentence_builder(
                "u112_s1_p1_q5", "Apa yang Anda dengar?",
                "Maaf saya kurang jelas mendengar, tolong ulangi sekali lagi.",
                "不好意思 没 听清 请 您 重复 一 遍",
                "Bùhǎoyìsi méi tīngqīng qǐng nín chóngfù yí biàn",
                "不好意思没听清，请您重复一遍。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s1_p1_q6", "Guru memuji karangan siswa itu yang rapi dan penuh gagasan.",
                "老师 称赞 这 篇 作文 写 得 很 精彩",
                "Lǎoshī chēngzàn zhè piān zuòwén xiě de hěn jīngcǎi",
                "小 朋友 昨天 下午 去 公园 放 风筝",
                "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng",
                "今天 早上 妈妈 做 了 一 锅 热 面条",
                "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo",
                "老师称赞这篇作文写得很精彩。"
            ),
            make_picture_choice(
                "u112_s1_p1_q7", "重复", "chóngfù", "mengulang kembali", "u112_s1_p1_o7",
                [
                    ("mengulang kembali", "art_cal_week_cycle", True),
                    ("paspor", "art_tour_passport", False),
                    ("teh hangat", "art_food_tea", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u112_s1_p1_q8", "重复", "chóngfù", "mengulang", "chongfu"),
            make_sentence_builder(
                "u112_s1_p1_q9", "Susun kalimat berikut",
                "Jangan mengulang kesalahan yang sama pada ujian berikutnya.",
                "下次 考试 不要 再 重复 同样 的 错误",
                "Xiàcì kǎoshì búyào zài chóngfù tóngyàng de cuòwù",
                "下次考试不要再重复同样的错误。"
            ),
            make_match_pairs(
                "u112_s1_p1_q10", "u112_s1_p1_m2",
                [
                    ("称赞", "chēngzàn", "memberi pujian"),
                    ("重复", "chóngfù", "mengulangi"),
                    ("作文", "zuòwén", "karangan"),
                    ("同样", "tóngyàng", "sama / serupa"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u112_s1_p2_q1", "待遇", "dàiyù", "gaji & fasilitas", "u112_s1_p2_o1",
                [
                    ("gaji & fasilitas", "art_yuan_currency", True),
                    ("kue manis", "art_food_cake", False),
                    ("berenang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u112_s1_p2_q2", "Susun kalimat berikut",
                "Perusahaan ini menawarkan gaji dan fasilitas yang sangat baik.",
                "这家 公司 提供 的 工资 待遇 非常 优厚",
                "Zhèjiā gōngsī tígōng de gōngzī dàiyù fēicháng yōuhòu",
                "这家公司提供的工资待遇非常优厚。"
            ),
            make_match_pairs(
                "u112_s1_p2_q3", "u112_s1_p2_m1",
                [
                    ("待遇", "dàiyù", "perlakuan / gaji"),
                    ("等待", "děngdài", "menunggu"),
                    ("耐心", "nàixīn", "sabar"),
                    ("机会", "jīhuì", "kesempatan"),
                ]
            ),
            make_pinyin_keyboard("u112_s1_p2_q4", "待遇", "dàiyù", "perlakuan / gaji", "daiyu"),
            make_sentence_builder(
                "u112_s1_p2_q5", "Apa yang Anda dengar?",
                "Para penumpang sedang menunggu kereta dengan tertib di peron.",
                "乘客 们 在 站台 上 耐心 等待 列车",
                "Chéngkè men zài zhàntái shang nàixīn děngdài lièchē",
                "乘客们在站台上耐心等待列车。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s1_p2_q6", "Silakan duduk sebentar di ruang tunggu sambil menunggu panggilan.",
                "请 您 在 大厅 稍坐 片刻 耐心 等待",
                "Qǐng nín zài dàtīng shāozuò piànkè nàixīn děngdài",
                "明天 下午 大家 一起 去 超市 买 水果",
                "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ",
                "昨天 晚上 天气 寒冷 外面 下 了 雪",
                "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě",
                "请您在大厅稍坐片刻，耐心等待。"
            ),
            make_picture_choice(
                "u112_s1_p2_q7", "等待", "děngdài", "menunggu", "u112_s1_p2_o7",
                [
                    ("menunggu", "art_time_clock", True),
                    ("tidur malam", "art_action_sleep", False),
                    ("roti pagi", "art_food_bread", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u112_s1_p2_q8", "等待", "děngdài", "menunggu", "dengdai"),
            make_sentence_builder(
                "u112_s1_p2_q9", "Susun kalimat berikut",
                "Semua karyawan berhak mendapatkan perlakuan yang adil dan setara.",
                "每位 员工 都 应 享受 公平 的 待遇",
                "Měiwèi yuángōng dōu yīng xiǎngshòu gōngpíng de dàiyù",
                "每位员工都应享受公平的待遇。"
            ),
            make_match_pairs(
                "u112_s1_p2_q10", "u112_s1_p2_m2",
                [
                    ("称赞", "chēngzàn", "memuji"),
                    ("重复", "chóngfù", "mengulang"),
                    ("待遇", "dàiyù", "perlakuan / gaji"),
                    ("等待", "děngdài", "menunggu"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 光临, 贵姓, 嘉宾, 接待
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u112_s2_p1_q1", "光临", "guānglín", "selamat datang (hormat)", "u112_s2_p1_o1",
                [
                    ("selamat datang (hormat)", "art_etq_bow", True),
                    ("minum air", "art_action_drink", False),
                    ("kursi kayu", "art_fam_chair", False),
                    ("sepak bola", "art_sport_soccer", False),
                ]
            ),
            make_sentence_builder(
                "u112_s2_p1_q2", "Susun kalimat berikut",
                "Selamat datang di restoran kami, silakan duduk di sebelah sini.",
                "欢迎 光临 本 餐厅 请 往 这边 请",
                "Huānyíng guānglín běn cāntīng qǐng wǎng zhèbiān qǐng",
                "欢迎光临本餐厅，请往这边请。"
            ),
            make_match_pairs(
                "u112_s2_p1_q3", "u112_s2_p1_m1",
                [
                    ("光临", "guānglín", "berkenan hadir"),
                    ("贵姓", "guìxìng", "marga Anda (hormat)"),
                    ("餐厅", "cāntīng", "restoran"),
                    ("荣幸", "róngxìng", "terhormat"),
                ]
            ),
            make_pinyin_keyboard("u112_s2_p1_q4", "光临", "guānglín", "berkenan hadir", "guanglin"),
            make_sentence_builder(
                "u112_s2_p1_q5", "Apa yang Anda dengar?",
                "Permisi Bapak, bolehkah saya tahu marga Anda?",
                "请问 这位 先生 您 贵姓 呀",
                "Qǐngwèn zhèwèi xiānsheng nín guìxìng ya",
                "请问这位先生，您贵姓呀？",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s2_p1_q6", "Terima kasih atas kehadiran Anda sekalian di acara pembukaan ini.",
                "非常 感谢 各位 朋友 拨冗 光临 开幕式",
                "Fēicháng gǎnxiè gèwèi péngyou bōrǒng guānglín kāimùshì",
                "每 到 周末 她 都 去 游泳馆 练习 游泳",
                "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng",
                "今天 早上 天气 凉爽 适合 户外 跑步",
                "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù",
                "非常感谢各位朋友拨冗光临开幕式。"
            ),
            make_picture_choice(
                "u112_s2_p1_q7", "贵姓", "guìxìng", "bertanya marga (hormat)", "u112_s2_p1_o7",
                [
                    ("bertanya marga (hormat)", "art_work_gentleman", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja makan", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u112_s2_p1_q8", "贵姓", "guìxìng", "marga Anda (hormat)", "guixing"),
            make_sentence_builder(
                "u112_s2_p1_q9", "Susun kalimat berikut",
                "Permisi Nyonya, boleh tahu marga Anda untuk pendaftaran?",
                "您好 请问 女士 您 贵姓 我 帮 您 登记",
                "Nínhǎo qǐngwèn nǚshì nín guìxìng wǒ bāng nín dēngjì",
                "您好，请问女士您贵姓？我帮您登记。"
            ),
            make_match_pairs(
                "u112_s2_p1_q10", "u112_s2_p1_m2",
                [
                    ("光临", "guānglín", "selamat datang"),
                    ("贵姓", "guìxìng", "nama marga Anda"),
                    ("登记", "dēngjì", "mendaftar"),
                    ("开幕式", "kāimùshì", "upacara pembukaan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u112_s2_p2_q1", "嘉宾", "jiābīn", "tamu kehormatan", "u112_s2_p2_o1",
                [
                    ("tamu kehormatan", "art_two_friends", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("nasi putih", "art_food_rice", False),
                    ("jaket", "art_cloth_coat", False),
                ]
            ),
            make_sentence_builder(
                "u112_s2_p2_q2", "Susun kalimat berikut",
                "Acara malam ini mengundang banyak tamu kehormatan terkenal.",
                "今晚 节目 邀请 了 许多 著名 嘉宾 出席",
                "Jīnwǎn jiémù yāoqǐng le xǔduō zhùmíng jiābīn chūxí",
                "今晚节目邀请了许多著名嘉宾出席。"
            ),
            make_match_pairs(
                "u112_s2_p2_q3", "u112_s2_p2_m1",
                [
                    ("嘉宾", "jiābīn", "tamu kehormatan"),
                    ("接待", "jiēdài", "menjamu / menerima"),
                    ("邀请", "yāoqǐng", "mengundang"),
                    ("出席", "chūxí", "menghadiri"),
                ]
            ),
            make_pinyin_keyboard("u112_s2_p2_q4", "嘉宾", "jiābīn", "tamu kehormatan", "jiabin"),
            make_sentence_builder(
                "u112_s2_p2_q5", "Apa yang Anda dengar?",
                "Keluarga tuan rumah menyambut dan menjamu kami dengan sangat hangat.",
                "主人 一家 非常 热情 地 接待 了 我们",
                "Zhǔrén yìjiā fēicháng rèqíng de jiēdài le wǒmen",
                "主人一家非常热情地接待了我们。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s2_p2_q6", "Resepsionis hotel menerima setiap tamu asing dengan senyuman ramah.",
                "酒店 前台 微笑 着 接待 每 位 来宾",
                "Jiǔdiàn qiántái wēixiào zhe jiēdài měi wèi láibīn",
                "春天 的 花园 里 开 满 了 红色 玫瑰",
                "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui",
                "明天 下午 我们 打算 去 超市 买 牛奶",
                "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi",
                "酒店前台微笑着接待每位来宾。"
            ),
            make_picture_choice(
                "u112_s2_p2_q7", "接待", "jiēdài", "menjamu tamu", "u112_s2_p2_o7",
                [
                    ("menjamu tamu", "art_tour_hotel", True),
                    ("burung berkicau", "art_nature_bird", False),
                    ("berenang", "art_sport_swim", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u112_s2_p2_q8", "接待", "jiēdài", "menjamu / menerima", "jiedai"),
            make_sentence_builder(
                "u112_s2_p2_q9", "Susun kalimat berikut",
                "Para tamu kehormatan naik ke panggung untuk memberikan sambutan.",
                "各位 嘉宾 依次 走 上 舞台 发表 讲话",
                "Gèwèi jiābīn yīcì zǒu shàng wǔtái fābiǎo jiǎnghuà",
                "各位嘉宾依次走上舞台发表讲话。"
            ),
            make_match_pairs(
                "u112_s2_p2_q10", "u112_s2_p2_m2",
                [
                    ("光临", "guānglín", "berkenan hadir"),
                    ("贵姓", "guìxìng", "marga Anda"),
                    ("嘉宾", "jiābīn", "tamu kehormatan"),
                    ("接待", "jiēdài", "menjamu tamu"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 期待, 人际, 诗人, 私人
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u112_s3_p1_q1", "期待", "qīdài", "menantikan", "u112_s3_p1_o1",
                [
                    ("menantikan", "art_gram_future", True),
                    ("kemeja", "art_cloth_shirt", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("restoran", "art_food_restaurant", False),
                ]
            ),
            make_sentence_builder(
                "u112_s3_p1_q2", "Susun kalimat berikut",
                "Kami semua sangat menantikan pertemuan kembali pada musim semi.",
                "我们 都 非常 期待 明年 春天 再次 相聚",
                "Wǒmen dōu fēicháng qīdài míngnián chūntiān zàicì xiāngjù",
                "我们都非常期待明年春天再次相聚。"
            ),
            make_match_pairs(
                "u112_s3_p1_q3", "u112_s3_p1_m1",
                [
                    ("期待", "qīdài", "menantikan"),
                    ("人际", "rénjì", "antarpribadi"),
                    ("交往", "jiāowǎng", "pergaulan"),
                    ("相聚", "xiāngjù", "bertemu kembali"),
                ]
            ),
            make_pinyin_keyboard("u112_s3_p1_q4", "期待", "qīdài", "menantikan", "qidai"),
            make_sentence_builder(
                "u112_s3_p1_q5", "Apa yang Anda dengar?",
                "Hubungan antarpribadi yang harmonis membuat pekerjaan lebih lancar.",
                "和谐 的 人际 关系 让 工作 更加 顺利",
                "Héxié de rénjì guānxi ràng gōngzuò gèngjiā shùnlì",
                "和谐的人际关系让工作更加顺利。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s3_p1_q6", "Saling menghormati adalah kunci menjaga hubungan antarpribadi yang baik.",
                "互相 尊重 是 维护 良好 人际 关系 的 关键",
                "Hùxiāng zūnzhòng shì wéihù liánghǎo rénjì guānxi de guānjiàn",
                "昨天 下午 我们 一起 去 电影院 看 电影",
                "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng",
                "今天 晚上 天气 晴朗 适合 在 户外 散步",
                "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù",
                "互相尊重是维护良好人际关系的关键。"
            ),
            make_picture_choice(
                "u112_s3_p1_q7", "人际", "rénjì", "hubungan antarpribadi", "u112_s3_p1_o7",
                [
                    ("hubungan antarpribadi", "art_rel_neighbor", True),
                    ("rok panjang", "art_cloth_skirt", False),
                    ("bandara", "art_tour_airport", False),
                    ("mi kuah", "art_food_noodles", False),
                ]
            ),
            make_pinyin_keyboard("u112_s3_p1_q8", "人际", "rénjì", "antarpribadi", "renji"),
            make_sentence_builder(
                "u112_s3_p1_q9", "Susun kalimat berikut",
                "Penonton sangat menantikan penampilan grup musik tradisional itu.",
                "观众 们 十分 期待 民族 乐团 的 演出",
                "Guānzhòng men shífēn qīdài mínzú yuètuán de yǎnchū",
                "观众们十分期待民族乐团的演出。"
            ),
            make_match_pairs(
                "u112_s3_p1_q10", "u112_s3_p1_m2",
                [
                    ("期待", "qīdài", "berharap / menanti"),
                    ("人际", "rénjì", "interpersonal"),
                    ("和谐", "héxié", "harmonis"),
                    ("演出", "yǎnchū", "pertunjukan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u112_s3_p2_q1", "诗人", "shīrén", "penyair", "u112_s3_p2_o1",
                [
                    ("penyair", "art_edu_book_chinese", True),
                    ("mandi", "art_clean_bath", False),
                    ("mobil", "art_trans_car", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_sentence_builder(
                "u112_s3_p2_q2", "Susun kalimat berikut",
                "Li Bai adalah penyair termasyhur dari Dinasti Tang di Tiongkok.",
                "李白 是 中国 唐代 著名 的 伟大 诗人",
                "LǐBái shì Zhōngguó Tángdài zhùmíng de wěidà shīrén",
                "李白是中国唐代著名的伟大诗人。"
            ),
            make_match_pairs(
                "u112_s3_p2_q3", "u112_s3_p2_m1",
                [
                    ("诗人", "shīrén", "penyair"),
                    ("私人", "sīrén", "pribadi / privat"),
                    ("空间", "kōngjiān", "ruang"),
                    ("作品", "zuòpǐn", "karya"),
                ]
            ),
            make_pinyin_keyboard("u112_s3_p2_q4", "诗人", "shīrén", "penyair", "shiren"),
            make_sentence_builder(
                "u112_s3_p2_q5", "Apa yang Anda dengar?",
                "Dalam pergaulan kita wajib menghormati ruang pribadi orang lain.",
                "交往 中 我们 必须 尊重 别人 的 私人 空间",
                "Jiāowǎng zhōng wǒmen bìxū zūnzhòng biérén de sīrén kōngjiān",
                "交往中我们必须尊重别人的私人空间。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s3_p2_q6", "Pertanyaan ini menyangkut urusan pribadi, sebaiknya jangan langsung ditanyakan.",
                "这个 问题 涉及 私人 事务 最好 别 问",
                "Zhège wèntí shèjí sīrén shìwù zuìhǎo bié wèn",
                "昨天 晚上 我们 在 书店 买了 三 本 书",
                "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū",
                "明天 上午 火车 准时 到达 北京 南站",
                "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn",
                "这个问题涉及私人事务，最好别问。"
            ),
            make_picture_choice(
                "u112_s3_p2_q7", "私人", "sīrén", "pribadi / ruang privat", "u112_s3_p2_o7",
                [
                    ("pribadi / ruang privat", "art_person_single", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("tiket pesawat", "art_tour_flight_ticket", False),
                    ("celana", "art_cloth_pants", False),
                ]
            ),
            make_pinyin_keyboard("u112_s3_p2_q8", "私人", "sīrén", "pribadi / privat", "siren"),
            make_sentence_builder(
                "u112_s3_p2_q9", "Susun kalimat berikut",
                "Puisi karya penyair ini menggambarkan keindahan pegunungan dan sungai.",
                "这位 诗人 的 作品 描绘 了 美丽 山河",
                "Zhèwèi shīrén de zuòpǐn miáohuì le měilì shānhé",
                "这位诗人的作品描绘了美丽山河。"
            ),
            make_match_pairs(
                "u112_s3_p2_q10", "u112_s3_p2_m2",
                [
                    ("期待", "qīdài", "menantikan"),
                    ("人际", "rénjì", "antarpribadi"),
                    ("诗人", "shīrén", "penyair"),
                    ("私人", "sīrén", "pribadi / privat"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 太太, 退, 迎, 迎接
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u112_s4_p1_q1", "太太", "tàitai", "nyonya / istri (hormat)", "u112_s4_p1_o1",
                [
                    ("nyonya / istri (hormat)", "art_rel_aunt", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("cangkir", "art_food_cup", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u112_s4_p1_q2", "Susun kalimat berikut",
                "Bapak dan Nyonya Wang mengundang kami makan malam di rumah mereka.",
                "王 先生 和 王 太太 邀请 我们 去 做客",
                "Wáng xiānsheng hé Wáng tàitai yāoqǐng wǒmen qù zuòkè",
                "王先生和王太太邀请我们去做客。"
            ),
            make_match_pairs(
                "u112_s4_p1_q3", "u112_s4_p1_m1",
                [
                    ("太太", "tàitai", "nyonya / istri"),
                    ("退", "tuì", "mundur / kembalikan"),
                    ("做客", "zuòkè", "bertamu"),
                    ("车票", "chēpiào", "tiket kereta"),
                ]
            ),
            make_pinyin_keyboard("u112_s4_p1_q4", "太太", "tàitai", "nyonya / istri", "taitai"),
            make_sentence_builder(
                "u112_s4_p1_q5", "Apa yang Anda dengar?",
                "Karena jadwal berubah, saya harus mengembalikan tiket kereta itu.",
                "因为 行程 改变 我 只好 把 车票 退 了",
                "Yīnwèi xíngchéng gǎibiàn wǒ zhǐhǎo bǎ chēpiào tuì le",
                "因为行程改变，我只好把车票退了。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s4_p1_q6", "Silakan mundur satu langkah di belakang garis kuning demi keselamatan.",
                "为了 安全 请 大家 往 黄线 后 退 一步",
                "Wèile ānquán qǐng dàjiā wǎng huángxiàn hòu tuì yíbù",
                "因为 天气 非常 晴朗 大家 决定 去 爬山",
                "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān",
                "每天 早上 爷爷 都 在 公园 里 练 太极",
                "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí",
                "为了安全，请大家往黄线后退一步。"
            ),
            make_picture_choice(
                "u112_s4_p1_q7", "退", "tuì", "mundur / kembali", "u112_s4_p1_o7",
                [
                    ("mundur / kembali", "art_pos_left", True),
                    ("melukis", "art_hobby_painting", False),
                    ("cuaca panas", "art_weather_hot", False),
                    ("pensil", "art_edu_pen_pencil", False),
                ]
            ),
            make_pinyin_keyboard("u112_s4_p1_q8", "退", "tuì", "mundur / kembalikan", "tui"),
            make_sentence_builder(
                "u112_s4_p1_q9", "Susun kalimat berikut",
                "Demam adik akhirnya sudah turun setelah minum obat dan istirahat.",
                "休息 一晚 后 弟弟 的 高烧 终于 退 了",
                "Xiūxi yìwǎn hòu dìdi de gāoshāo zhōngyú tuì le",
                "休息一晚后，弟弟的高烧终于退了。"
            ),
            make_match_pairs(
                "u112_s4_p1_q10", "u112_s4_p1_m2",
                [
                    ("太太", "tàitai", "nyonya / istri"),
                    ("退票", "tuìpiào", "batal tiket"),
                    ("高烧", "gāoshāo", "demam tinggi"),
                    ("行程", "xíngchéng", "jadwal perjalanan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u112_s4_p2_q1", "迎", "yíng", "menyambut", "u112_s4_p2_o1",
                [
                    ("menyambut", "art_sun_morning", True),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("kalender", "art_calendar_clock", False),
                    ("hujan deras", "art_weather_rain", False),
                ]
            ),
            make_sentence_builder(
                "u112_s4_p2_q2", "Susun kalimat berikut",
                "Sambil menghadap sinar matahari pagi, kami mulai berlari dengan semangat.",
                "迎 着 清晨 的 阳光 我们 快乐 地 奔跑",
                "Yíng zhe qīngchén de yángguāng wǒmen kuàilè de bēnpǎo",
                "迎着清晨的阳光，我们快乐地奔跑。"
            ),
            make_match_pairs(
                "u112_s4_p2_q3", "u112_s4_p2_m1",
                [
                    ("迎", "yíng", "menyambut / menghadap"),
                    ("迎接", "yíngjiē", "menyongsong"),
                    ("新年", "xīnnián", "tahun baru"),
                    ("挑战", "tiǎozhàn", "tantangan"),
                ]
            ),
            make_pinyin_keyboard("u112_s4_p2_q4", "迎", "yíng", "menyambut", "ying"),
            make_sentence_builder(
                "u112_s4_p2_q5", "Apa yang Anda dengar?",
                "Semua warga menyalakan lampion untuk menyambut datangnya Tahun Baru.",
                "大家 挂 起 红 灯笼 迎接 新年 到来",
                "Dàjiā guà qǐ hóng dēnglong yíngjiē xīnnián dàolái",
                "大家挂起红灯笼，迎接新年到来。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s4_p2_q6", "Mari kita sambut tantangan baru dengan penuh percaya diri!",
                "让 我们 满怀 信心 迎接 新 的 挑战",
                "Ràng wǒmen mǎnhuái xìnxīn yíngjiē xīn de tiǎozhàn",
                "今天 下午 同学们 在 操场 打 篮球",
                "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú",
                "这个 周末 全家 人 打算 去 海边 度假",
                "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià",
                "让我们满怀信心迎接新的挑战！"
            ),
            make_picture_choice(
                "u112_s4_p2_q7", "迎接", "yíngjiē", "menyambut / menyongsong", "u112_s4_p2_o7",
                [
                    ("menyambut / menyongsong", "art_tour_airport", True),
                    ("ujian sekolah", "art_edu_exam_test", False),
                    ("sekolah", "art_edu_school", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_pinyin_keyboard("u112_s4_p2_q8", "迎接", "yíngjiē", "menyambut", "yingjie"),
            make_sentence_builder(
                "u112_s4_p2_q9", "Susun kalimat berikut",
                "Kami datang ke bandara lebih awal untuk menyambut tamu dari jauh.",
                "我们 提前 到 机场 迎接 远道而来 的 客人",
                "Wǒmen tíqián dào jīchǎng yíngjiē yuǎndào'érlái de kèrén",
                "我们提前到机场迎接远道而来的客人。"
            ),
            make_match_pairs(
                "u112_s4_p2_q10", "u112_s4_p2_m2",
                [
                    ("太太", "tàitai", "nyonya / istri"),
                    ("退", "tuì", "mundur"),
                    ("迎", "yíng", "menyambut"),
                    ("迎接", "yíngjiē", "menyongsong"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 重大, 主人, 注重, 尊敬
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u112_s5_p1_q1", "重大", "zhòngdà", "penting / besar", "u112_s5_p1_o1",
                [
                    ("penting / besar", "art_eval_trophy", True),
                    ("olahraga gym", "art_sport_fitness", False),
                    ("cuaca hujan", "art_weather_rain", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_sentence_builder(
                "u112_s5_p1_q2", "Susun kalimat berikut",
                "Penemuan ilmiah ini memiliki makna yang sangat besar bagi masyarakat.",
                "这项 科学 发现 具有 重大 的 意义",
                "Zhèxiàng kēxué fāxiàn jùyǒu zhòngdà de yìyì",
                "这项科学发现具有重大的意义。"
            ),
            make_match_pairs(
                "u112_s5_p1_q3", "u112_s5_p1_m1",
                [
                    ("重大", "zhòngdà", "besar / krusial"),
                    ("主人", "zhǔrén", "tuan rumah / pemilik"),
                    ("意义", "yìyì", "makna / arti"),
                    ("礼貌", "lǐmào", "sopan santun"),
                ]
            ),
            make_pinyin_keyboard("u112_s5_p1_q4", "重大", "zhòngdà", "penting / besar", "zhongda"),
            make_sentence_builder(
                "u112_s5_p1_q5", "Apa yang Anda dengar?",
                "Tuan rumah menyeduh teh hijau hangat untuk seluruh tamu.",
                "热情 的 主人 为 客人们 泡 了 热茶",
                "Rèqíng de zhǔrén wèi kèrénmen pào le rèchá",
                "热情的主人为客人们泡了热茶。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s5_p1_q6", "Ketika bertamu, kita sebaiknya menghormati kebiasaan tuan rumah.",
                "去 别人 家 做客 要 尊重 主人 习惯",
                "Qù biérén jiā zuòkè yào zūnzhòng zhǔrén xíguàn",
                "昨天 晚上 我们 在 餐厅 吃了 牛肉面",
                "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn",
                "明天 早上 请 提前 十分钟 到达 车站",
                "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn",
                "去别人家做客，要尊重主人的习惯。"
            ),
            make_picture_choice(
                "u112_s5_p1_q7", "主人", "zhǔrén", "tuan rumah", "u112_s5_p1_o7",
                [
                    ("tuan rumah", "art_fam_home", True),
                    ("makan siang", "art_action_eat", False),
                    ("jam dinding", "art_time_clock", False),
                    ("kereta api", "art_trans_train", False),
                ]
            ),
            make_pinyin_keyboard("u112_s5_p1_q8", "主人", "zhǔrén", "tuan rumah", "zhuren"),
            make_sentence_builder(
                "u112_s5_p1_q9", "Susun kalimat berikut",
                "Proyek penelitian tahun ini meraih terobosan besar yang membanggakan.",
                "今年 的 科研 项目 取得 了 重大 突破",
                "Jīnnián de kēyán xiàngmù qǔdé le zhòngdà tūpò",
                "今年的科研项目取得了重大突破。"
            ),
            make_match_pairs(
                "u112_s5_p1_q10", "u112_s5_p1_m2",
                [
                    ("重大", "zhòngdà", "sangat penting"),
                    ("主人", "zhǔrén", "tuan rumah"),
                    ("突破", "tūpò", "terobosan"),
                    ("热茶", "rèchá", "teh hangat"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u112_s5_p2_q1", "注重", "zhùzhòng", "mementingkan mutu", "u112_s5_p2_o1",
                [
                    ("mementingkan mutu", "art_work_clipboard", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("cuaca cerah", "art_weather_sunny", False),
                    ("kue", "art_food_cake", False),
                ]
            ),
            make_sentence_builder(
                "u112_s5_p2_q2", "Susun kalimat berikut",
                "Masyarakat modern semakin memperhatikan kesehatan dan keseimbangan gizi.",
                "现代人 越来越 注重 饮食 营养 与 健康",
                "Xiàndàirén yuèláiyuè zhùzhòng yǐnshí yíngyǎng yǔ jiànkāng",
                "现代人越来越注重饮食营养与健康。"
            ),
            make_match_pairs(
                "u112_s5_p2_q3", "u112_s5_p2_m1",
                [
                    ("注重", "zhùzhòng", "mementingkan"),
                    ("尊敬", "zūnjìng", "menghormati"),
                    ("长辈", "zhǎngbèi", "orang lebih tua"),
                    ("品质", "pǐnzhì", "kualitas"),
                ]
            ),
            make_pinyin_keyboard("u112_s5_p2_q4", "注重", "zhùzhòng", "mementingkan", "zhuzhong"),
            make_sentence_builder(
                "u112_s5_p2_q5", "Apa yang Anda dengar?",
                "Menghormati guru dan orang tua adalah tradisi luhur yang indah.",
                "尊敬 师长 孝敬 父母 是 优良 传统",
                "Zūnjìng shīzhǎng xiàojìng fùmǔ shì yōuliáng chuántǒng",
                "尊敬师长、孝敬父母是优良传统。",
                is_listening=True
            ),
            make_sentence_choice(
                "u112_s5_p2_q6", "Profesor itu berilmu luas dan sangat dihormati seluruh mahasiswa.",
                "这位 教授 学识 渊博 深 受 学生 尊敬",
                "Zhèwèi jiàoshòu xuéshí yuānbó shēn shòu xuésheng zūnjìng",
                "公园 里面 的 小鸟 在 树枝 上 唱歌",
                "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē",
                "明天 早上 我们 一起 去 图书馆 复习",
                "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí",
                "这位教授学识渊博，深受学生尊敬。"
            ),
            make_picture_choice(
                "u112_s5_p2_q7", "尊敬", "zūnjìng", "menghormati guru", "u112_s5_p2_o7",
                [
                    ("menghormati guru", "art_person_guru", True),
                    ("perjalanan wisata", "art_tour_travel", False),
                    ("istirahat", "art_med_bed_rest", False),
                    ("belanja mal", "art_shop_mall", False),
                ]
            ),
            make_pinyin_keyboard("u112_s5_p2_q8", "尊敬", "zūnjìng", "menghormati", "zunjing"),
            make_sentence_builder(
                "u112_s5_p2_q9", "Susun kalimat berikut",
                "Sekolah ini sangat memperhatikan praktik berbicara dan tata krama.",
                "这 所 学校 十分 注重 礼仪 与 实践",
                "Zhè suǒ xuéxiào shífēn zhùzhòng lǐyí yǔ shíjiàn",
                "这所学校十分注重礼仪与实践。"
            ),
            make_match_pairs(
                "u112_s5_p2_q10", "u112_s5_p2_m2",
                [
                    ("重大", "zhòngdà", "besar / penting"),
                    ("主人", "zhǔrén", "tuan rumah"),
                    ("注重", "zhùzhòng", "memperhatikan"),
                    ("尊敬", "zūnjìng", "menghormati"),
                ]
            ),
        ],
    },
}


def main():
    base_dir = os.path.dirname(os.path.abspath(__file__))
    repo_dir = os.path.join(
        os.path.dirname(base_dir),
        "app/src/main/java/com/example/chineselearning/data/repository"
    )

    for stage_num, parts in stages.items():
        p1_list = ",\n\n".join(parts["p1"])
        p2_list = ",\n\n".join(parts["p2"])
        content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 112 (NEW HSK 5) - STAGE {stage_num}: Etika Pergaulan, Sopan Santun & Penghormatan
// =========================================================================

val bab112Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab112Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab112Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
