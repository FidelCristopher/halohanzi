#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 109 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 109: Watak, Kepribadian & Integritas Moral (性格品德与诚信修养)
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
    # STAGE 1: 薄, 沉, 充足, 大胆
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u109_s1_p1_q1", "薄", "báo", "tipis", "u109_s1_p1_o1",
                [
                    ("tipis", "art_cloth_shirt", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("hujan deras", "art_weather_rain", False),
                    ("sepatu", "art_cloth_shoes", False),
                ]
            ),
            make_sentence_builder(
                "u109_s1_p1_q2", "Susun kalimat berikut",
                "Hari ini cuacanya sejuk, pakai baju tipis akan kedinginan.",
                "今天 天气 凉 穿 太 薄 会 着凉",
                "Jīntiān tiānqì liáng chuān tài báo huì zháoliáng",
                "今天天气凉，穿太薄会着凉。"
            ),
            make_match_pairs(
                "u109_s1_p1_q3", "u109_s1_p1_m1",
                [
                    ("薄", "báo", "tipis"),
                    ("沉", "chén", "berat / tenggelam"),
                    ("箱子", "xiāngzi", "koper / kotak"),
                    ("着凉", "zháoliáng", "masuk angin"),
                ]
            ),
            make_pinyin_keyboard("u109_s1_p1_q4", "薄", "báo", "tipis", "bao"),
            make_sentence_builder(
                "u109_s1_p1_q5", "Apa yang Anda dengar?",
                "Koper berisi buku ini terasa sangat berat diangkat.",
                "这个 装满 书 的 箱子 特别 沉",
                "Zhège zhuāngmǎn shū de xiāngzi tèbié chén",
                "这个装满书的箱子特别沉。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s1_p1_q6", "Batu kecil itu jatuh ke dalam air lalu tenggelam ke dasar danau.",
                "小 石头 掉 进 水 里 慢慢 沉 了 下去",
                "Xiǎo shítou diào jìn shuǐ lǐ mànmàn chén le xiàqù",
                "小 朋友 昨天 下午 去 公园 放 风筝",
                "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng",
                "今天 早上 妈妈 做 了 一 锅 热 面条",
                "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo",
                "小石头掉进水里，慢慢沉了下去。"
            ),
            make_picture_choice(
                "u109_s1_p1_q7", "沉", "chén", "berat / turun ke bawah", "u109_s1_p1_o7",
                [
                    ("berat / turun ke bawah", "art_pos_down", True),
                    ("paspor", "art_tour_passport", False),
                    ("teh hangat", "art_food_tea", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u109_s1_p1_q8", "沉", "chén", "berat / tenggelam", "chen"),
            make_sentence_builder(
                "u109_s1_p1_q9", "Susun kalimat berikut",
                "Kertas buku catatan ini tipis namun sangat halus.",
                "这 本 笔记本 的 纸张 很 薄 但 很 顺滑",
                "Zhè běn bǐjìběn de zhǐzhāng hěn báo dàn hěn shùnhuá",
                "这本笔记本的纸张很薄，但很顺滑。"
            ),
            make_match_pairs(
                "u109_s1_p1_q10", "u109_s1_p1_m2",
                [
                    ("薄", "báo", "tipis"),
                    ("沉", "chén", "berat"),
                    ("纸张", "zhǐzhāng", "lembaran kertas"),
                    ("石头", "shítou", "batu"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u109_s1_p2_q1", "充足", "chōngzú", "cukup / memadai", "u109_s1_p2_o1",
                [
                    ("cukup / memadai", "art_sun_morning", True),
                    ("kue manis", "art_food_cake", False),
                    ("berenang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u109_s1_p2_q2", "Susun kalimat berikut",
                "Tidur yang cukup sangat penting bagi kesehatan pelajar.",
                "充足 的 睡眠 对 学生 健康 非常 重要",
                "Chōngzú de shuìmián duì xuésheng jiànkāng fēicháng zhòngyào",
                "充足的睡眠对学生健康非常重要。"
            ),
            make_match_pairs(
                "u109_s1_p2_q3", "u109_s1_p2_m1",
                [
                    ("充足", "chōngzú", "cukup / memadai"),
                    ("大胆", "dàdǎn", "berani / tegas"),
                    ("睡眠", "shuìmián", "tidur"),
                    ("尝试", "chángshì", "mencoba"),
                ]
            ),
            make_pinyin_keyboard("u109_s1_p2_q4", "充足", "chōngzú", "cukup / memadai", "chongzu"),
            make_sentence_builder(
                "u109_s1_p2_q5", "Apa yang Anda dengar?",
                "Belajar bahasa asing harus berani berbicara tanpa takut salah.",
                "学 外语 要 大胆 开口 别 怕 说 错",
                "Xué wàiyǔ yào dàdǎn kāikǒu bié pà shuō cuò",
                "学外语要大胆开口，别怕说错。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s1_p2_q6", "Persiapan kami kali ini sudah sangat cukup untuk lomba besok.",
                "我们 这次 为 比赛 做 了 充足 准备",
                "Wǒmen zhècì wèi bǐsài zuò le chōngzú zhǔnbèi",
                "明天 下午 大家 一起 去 超市 买 水果",
                "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ",
                "昨天 晚上 天气 寒冷 外面 下 了 雪",
                "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě",
                "我们这次为比赛做了充足的准备。"
            ),
            make_picture_choice(
                "u109_s1_p2_q7", "大胆", "dàdǎn", "berani / percaya diri", "u109_s1_p2_o7",
                [
                    ("berani / percaya diri", "art_sport_running", True),
                    ("tidur malam", "art_action_sleep", False),
                    ("roti pagi", "art_food_bread", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u109_s1_p2_q8", "大胆", "dàdǎn", "berani", "dadan"),
            make_sentence_builder(
                "u109_s1_p2_q9", "Susun kalimat berikut",
                "Desainer muda itu mengajukan gagasan inovatif yang berani.",
                "年轻 设计师 提出 了 一个 大胆 的 想法",
                "Niánqīng shèjìshī tíchū le yíge dàdǎn de xiǎngfǎ",
                "年轻设计师提出了一个大胆的想法。"
            ),
            make_match_pairs(
                "u109_s1_p2_q10", "u109_s1_p2_m2",
                [
                    ("薄", "báo", "tipis"),
                    ("沉", "chén", "berat"),
                    ("充足", "chōngzú", "cukup memadai"),
                    ("大胆", "dàdǎn", "berani"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 敢于, 个性, 谨慎, 品
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u109_s2_p1_q1", "敢于", "gǎnyú", "berani menghadapi", "u109_s2_p1_o1",
                [
                    ("berani menghadapi", "art_sport_fitness", True),
                    ("minum air", "art_action_drink", False),
                    ("kursi kayu", "art_fam_chair", False),
                    ("sepak bola", "art_sport_soccer", False),
                ]
            ),
            make_sentence_builder(
                "u109_s2_p1_q2", "Susun kalimat berikut",
                "Anak muda seharusnya berani menghadapi berbagai tantangan baru.",
                "年轻人 应该 敢于 面对 各种 新 挑战",
                "Niánqīngrén yīnggāi gǎnyú miànduì gèzhǒng xīn tiǎozhàn",
                "年轻人应该敢于面对各种新挑战。"
            ),
            make_match_pairs(
                "u109_s2_p1_q3", "u109_s2_p1_m1",
                [
                    ("敢于", "gǎnyú", "berani untuk"),
                    ("个性", "gèxìng", "kepribadian"),
                    ("挑战", "tiǎozhàn", "tantangan"),
                    ("独特", "dútè", "unik / khas"),
                ]
            ),
            make_pinyin_keyboard("u109_s2_p1_q4", "敢于", "gǎnyú", "berani untuk", "ganyu"),
            make_sentence_builder(
                "u109_s2_p1_q5", "Apa yang Anda dengar?",
                "Setiap orang memiliki kepribadian dan keunggulannya masing-masing.",
                "每 个人 都 有 自己 独特 的 个性",
                "Měi gèrén dōu yǒu zìjǐ dútè de gèxìng",
                "每个人都有自己独特的个性。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s2_p1_q6", "Berani mengakui kesalahan sendiri adalah tanda kedewasaan.",
                "敢于 承认 自己 的 错误 是 成熟 的 表现",
                "Gǎnyú chéngrèn zìjǐ de cuòwù shì chéngshú de biǎoxiàn",
                "每 到 周末 她 都 去 游泳馆 练习 游泳",
                "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng",
                "今天 早上 天气 凉爽 适合 户外 跑步",
                "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù",
                "敢于承认自己的错误是成熟的表现。"
            ),
            make_picture_choice(
                "u109_s2_p1_q7", "个性", "gèxìng", "kepribadian khas", "u109_s2_p1_o7",
                [
                    ("kepribadian khas", "art_person_single", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja makan", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u109_s2_p1_q8", "个性", "gèxìng", "kepribadian", "gexing"),
            make_sentence_builder(
                "u109_s2_p1_q9", "Susun kalimat berikut",
                "Desain karya seni ini sangat memiliki karakter dan kepribadian.",
                "这 件 艺术品 的 设计 非常 有 个性",
                "Zhè jiàn yìshùpǐn de shèjì fēicháng yǒu gèxìng",
                "这件艺术品的设计非常有个性。"
            ),
            make_match_pairs(
                "u109_s2_p1_q10", "u109_s2_p1_m2",
                [
                    ("敢于", "gǎnyú", "berani melakukan"),
                    ("个性", "gèxìng", "karakter pribadi"),
                    ("承认", "chéngrèn", "mengakui"),
                    ("成熟", "chéngshú", "dewasa matang"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u109_s2_p2_q1", "谨慎", "jǐnshèn", "hati-hati / bijaksana", "u109_s2_p2_o1",
                [
                    ("hati-hati / bijaksana", "art_work_clipboard", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("nasi putih", "art_food_rice", False),
                    ("jaket", "art_cloth_coat", False),
                ]
            ),
            make_sentence_builder(
                "u109_s2_p2_q2", "Susun kalimat berikut",
                "Saat membuat keputusan penting, kita harus berpikir dengan hati-hati.",
                "做 重要 决定 时 我们 必须 谨慎 思考",
                "Zuò zhòngyào juédìng shí wǒmen bìxū jǐnshèn sīkǎo",
                "做重要决定时，我们必须谨慎思考。"
            ),
            make_match_pairs(
                "u109_s2_p2_q3", "u109_s2_p2_m1",
                [
                    ("谨慎", "jǐnshèn", "hati-hati / bijak"),
                    ("品", "pǐn", "kualitas / menikmati"),
                    ("决定", "juédìng", "keputusan"),
                    ("品茶", "pǐnchá", "menikmati teh"),
                ]
            ),
            make_pinyin_keyboard("u109_s2_p2_q4", "谨慎", "jǐnshèn", "hati-hati / bijaksana", "jinshen"),
            make_sentence_builder(
                "u109_s2_p2_q5", "Apa yang Anda dengar?",
                "Akhir pekan kakek senang duduk di halaman sambil menikmati teh.",
                "周末 爷爷 喜欢 在 院子 里 慢慢 品 茶",
                "Zhōumò yéye xǐhuan zài yuànzi lǐ mànmàn pǐn chá",
                "周末爷爷喜欢在院子里慢慢品茶。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s2_p2_q6", "Ia sangat berhati-hati dalam bekerja dan hampir tidak pernah keliru.",
                "他 做事 非常 谨慎 几乎 从不 出错",
                "Tā zuòshì fēicháng jǐnshèn jīhū cóngbù chūcuò",
                "春天 的 花园 里 开 满 了 红色 玫瑰",
                "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui",
                "明天 下午 我们 打算 去 超市 买 牛奶",
                "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi",
                "他做事非常谨慎，几乎从不出错。"
            ),
            make_picture_choice(
                "u109_s2_p2_q7", "品", "pǐn", "menikmati teh / mutu", "u109_s2_p2_o7",
                [
                    ("menikmati teh / mutu", "art_food_tea", True),
                    ("burung berkicau", "art_nature_bird", False),
                    ("berenang", "art_sport_swim", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u109_s2_p2_q8", "品", "pǐn", "kualitas / menikmati", "pin"),
            make_sentence_builder(
                "u109_s2_p2_q9", "Susun kalimat berikut",
                "Kerajinan tangan berkualitas tinggi ini sangat disukai wisatawan.",
                "这 种 工艺 品 质量 优良 很 受 欢迎",
                "Zhè zhǒng gōngyì pǐn zhìliàng yōuliáng hěn shòu huānyíng",
                "这种工艺品质量优良，很受欢迎。"
            ),
            make_match_pairs(
                "u109_s2_p2_q10", "u109_s2_p2_m2",
                [
                    ("敢于", "gǎnyú", "berani untuk"),
                    ("个性", "gèxìng", "kepribadian"),
                    ("谨慎", "jǐnshèn", "hati-hati"),
                    ("品", "pǐn", "mutu / cicip"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 亲切, 人物, 善良, 善于
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u109_s3_p1_q1", "亲切", "qīnqiè", "ramah / hangat", "u109_s3_p1_o1",
                [
                    ("ramah / hangat", "art_rel_neighbor", True),
                    ("kemeja", "art_cloth_shirt", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("restoran", "art_food_restaurant", False),
                ]
            ),
            make_sentence_builder(
                "u109_s3_p1_q2", "Susun kalimat berikut",
                "Senyuman guru baru itu membuat seluruh siswa merasa ramah.",
                "新 老师 亲切 的 笑容 让 大家 很 放松",
                "Xīn lǎoshī qīnqiè de xiàoróng ràng dàjiā hěn fàngsōng",
                "新老师亲切的笑容让大家很放松。"
            ),
            make_match_pairs(
                "u109_s3_p1_q3", "u109_s3_p1_m1",
                [
                    ("亲切", "qīnqiè", "ramah / akrab"),
                    ("人物", "rénwù", "tokoh / sosok"),
                    ("笑容", "xiàoróng", "senyuman"),
                    ("历史", "lìshǐ", "sejarah"),
                ]
            ),
            make_pinyin_keyboard("u109_s3_p1_q4", "亲切", "qīnqiè", "ramah / akrab", "qinqie"),
            make_sentence_builder(
                "u109_s3_p1_q5", "Apa yang Anda dengar?",
                "Ia adalah tokoh penting dalam sejarah sastra modern.",
                "他 是 现代 文学 史上 的 重要 人物",
                "Tā shì xiàndài wénxué shǐshàng de zhòngyào rénwù",
                "他是现代文学史上的重要人物。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s3_p1_q6", "Tokoh utama dalam film ini meninggalkan kesan mendalam bagi penonton.",
                "电影 中 的 主要 人物 给 观众 留下 深刻 印象",
                "Diànyǐng zhōng de zhǔyào rénwù gěi guānzhòng liúxià shēnkè yìnxiàng",
                "昨天 下午 我们 一起 去 电影院 看 电影",
                "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng",
                "今天 晚上 天气 晴朗 适合 在 户外 散步",
                "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù",
                "电影中的主要人物给观众留下深刻印象。"
            ),
            make_picture_choice(
                "u109_s3_p1_q7", "人物", "rénwù", "tokoh / figur", "u109_s3_p1_o7",
                [
                    ("tokoh / figur", "art_work_gentleman", True),
                    ("rok panjang", "art_cloth_skirt", False),
                    ("bandara", "art_tour_airport", False),
                    ("mi kuah", "art_food_noodles", False),
                ]
            ),
            make_pinyin_keyboard("u109_s3_p1_q8", "人物", "rénwù", "tokoh / sosok", "renwu"),
            make_sentence_builder(
                "u109_s3_p1_q9", "Susun kalimat berikut",
                "Penduduk kota kecil ini sangat ramah kepada setiap tamu.",
                "这座 小城 的 居民 对 客人 非常 亲切",
                "Zhèzuò xiǎochéng de jūmín duì kèrén fēicháng qīnqiè",
                "这座小城的居民对客人非常亲切。"
            ),
            make_match_pairs(
                "u109_s3_p1_q10", "u109_s3_p1_m2",
                [
                    ("亲切", "qīnqiè", "ramah hangat"),
                    ("人物", "rénwù", "tokoh / figur"),
                    ("印象", "yìnxiàng", "kesan"),
                    ("居民", "jūmín", "penduduk"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u109_s3_p2_q1", "善良", "shànliáng", "baik hati / berbudi", "u109_s3_p2_o1",
                [
                    ("baik hati / berbudi", "art_rel_care", True),
                    ("buku catatan", "art_edu_notebook", False),
                    ("mandi", "art_clean_bath", False),
                    ("mobil", "art_trans_car", False),
                ]
            ),
            make_sentence_builder(
                "u109_s3_p2_q2", "Susun kalimat berikut",
                "Ia adalah gadis yang baik hati dan selalu menolong sesama.",
                "她 是 一 位 善良 爱 帮助 别人 的 女孩",
                "Tā shì yí wèi shànliáng ài bāngzhù biérén de nǚhái",
                "她是一位善良爱帮助别人的女孩。"
            ),
            make_match_pairs(
                "u109_s3_p2_q3", "u109_s3_p2_m1",
                [
                    ("善良", "shànliáng", "baik hati"),
                    ("善于", "shànyú", "pandai / mahir"),
                    ("沟通", "gōutōng", "berkomunikasi"),
                    ("观察", "guānchá", "mengamati"),
                ]
            ),
            make_pinyin_keyboard("u109_s3_p2_q4", "善良", "shànliáng", "baik hati", "shanliang"),
            make_sentence_builder(
                "u109_s3_p2_q5", "Apa yang Anda dengar?",
                "Ia sangat pandai berkomunikasi dan bekerja sama dalam tim.",
                "他 非常 善于 与 团队 成员 沟通 合作",
                "Tā fēicháng shànyú yǔ tuánduì chéngyuán gōutōng hézuò",
                "他非常善于与团队成员沟通合作。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s3_p2_q6", "Pelajar yang unggul selalu pandai merangkum pengalaman belajar.",
                "优秀 的 学生 总是 善于 总结 学习 经验",
                "Yōuxiù de xuésheng zǒngshì shànyú zǒngjié xuéxí jīngyàn",
                "昨天 晚上 我们 在 书店 买了 三 本 书",
                "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū",
                "明天 上午 火车 准时 到达 北京 南站",
                "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn",
                "优秀的学生总是善于总结学习经验。"
            ),
            make_picture_choice(
                "u109_s3_p2_q7", "善于", "shànyú", "pandai / mahir", "u109_s3_p2_o7",
                [
                    ("pandai / mahir", "art_edu_study", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("celana", "art_cloth_pants", False),
                    ("tiket pesawat", "art_tour_flight_ticket", False),
                ]
            ),
            make_pinyin_keyboard("u109_s3_p2_q8", "善于", "shànyú", "pandai / mahir", "shanyu"),
            make_sentence_builder(
                "u109_s3_p2_q9", "Susun kalimat berikut",
                "Hati yang baik adalah perhiasan terindah dalam hidup manusia.",
                "一颗 善良 的 心 是 人生 最 美 的 财富",
                "Yìkē shànliáng de xīn shì rénshēng zuì měi de cáifù",
                "一颗善良的心是人生最美的财富。"
            ),
            make_match_pairs(
                "u109_s3_p2_q10", "u109_s3_p2_m2",
                [
                    ("亲切", "qīnqiè", "ramah"),
                    ("人物", "rénwù", "tokoh"),
                    ("善良", "shànliáng", "baik hati"),
                    ("善于", "shànyú", "mahir dalam"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 深厚, 实用, 完善, 虚心
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u109_s4_p1_q1", "深厚", "shēnhòu", "mendalam / erat", "u109_s4_p1_o1",
                [
                    ("mendalam / erat", "art_two_friends", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("cangkir", "art_food_cup", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u109_s4_p1_q2", "Susun kalimat berikut",
                "Kedua sahabat itu menjalin persahabatan yang sangat mendalam.",
                "两位 老朋友 之间 有 着 深厚 的 友谊",
                "Liǎngwèi lǎopéngyou zhījiān yǒu zhe shēnhòu de yǒuyì",
                "两位老朋友之间有着深厚的友谊。"
            ),
            make_match_pairs(
                "u109_s4_p1_q3", "u109_s4_p1_m1",
                [
                    ("深厚", "shēnhòu", "mendalam / erat"),
                    ("实用", "shíyòng", "praktis / berguna"),
                    ("友谊", "yǒuyì", "persahabatan"),
                    ("词典", "cídiǎn", "kamus"),
                ]
            ),
            make_pinyin_keyboard("u109_s4_p1_q4", "深厚", "shēnhòu", "mendalam / erat", "shenhou"),
            make_sentence_builder(
                "u109_s4_p1_q5", "Apa yang Anda dengar?",
                "Kamus elektronik ini berukuran kecil namun sangat praktis.",
                "这 本 电子 词典 小巧 又 非常 实用",
                "Zhè běn diànzǐ cídiǎn xiǎoqiǎo yòu fēicháng shíyòng",
                "这本电子词典小巧又非常实用。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s4_p1_q6", "Saran belajar dari guru ini sangat praktis dan mudah diterapkan.",
                "老师 分享 的 学习 建议 非常 实用",
                "Lǎoshī fēnxiǎng de xuéxí jiànyì fēicháng shíyòng",
                "因为 天气 非常 晴朗 大家 决定 去 爬山",
                "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān",
                "每天 早上 爷爷 都 在 公园 里 练 太极",
                "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí",
                "老师分享的学习建议非常实用。"
            ),
            make_picture_choice(
                "u109_s4_p1_q7", "实用", "shíyòng", "praktis / berguna", "u109_s4_p1_o7",
                [
                    ("praktis / berguna", "art_edu_book_chinese", True),
                    ("melukis", "art_hobby_painting", False),
                    ("kakek", "art_fam_grandfather", False),
                    ("cuaca panas", "art_weather_hot", False),
                ]
            ),
            make_pinyin_keyboard("u109_s4_p1_q8", "实用", "shíyòng", "praktis / berguna", "shiyong"),
            make_sentence_builder(
                "u109_s4_p1_q9", "Susun kalimat berikut",
                "Kota kuno ini memiliki warisan budaya yang sangat mendalam.",
                "这座 古城 拥有 深厚 的 历史 文化 底蕴",
                "Zhèzuò gǔchéng yōngyǒu shēnhòu de lìshǐ wénhuà dǐyùn",
                "这座古城拥有深厚的历史文化底蕴。"
            ),
            make_match_pairs(
                "u109_s4_p1_q10", "u109_s4_p1_m2",
                [
                    ("深厚", "shēnhòu", "mendalam"),
                    ("实用", "shíyòng", "fungsional praktis"),
                    ("建议", "jiànyì", "saran"),
                    ("文化", "wénhuà", "budaya"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u109_s4_p2_q1", "完善", "wánshàn", "menyempurnakan", "u109_s4_p2_o1",
                [
                    ("menyempurnakan", "art_eval_trophy", True),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("kalender", "art_calendar_clock", False),
                    ("hujan deras", "art_weather_rain", False),
                ]
            ),
            make_sentence_builder(
                "u109_s4_p2_q2", "Susun kalimat berikut",
                "Kita perlu terus menyempurnakan rancangan proyek sebelum dijalankan.",
                "实施 之前 我们 要 不断 完善 方案",
                "Shíshī zhīqián wǒmen yào búduàn wánshàn fāng'àn",
                "实施之前，我们要不断完善方案。"
            ),
            make_match_pairs(
                "u109_s4_p2_q3", "u109_s4_p2_m1",
                [
                    ("完善", "wánshàn", "menyempurnakan"),
                    ("虚心", "xūxīn", "rendah hati"),
                    ("方案", "fāng'àn", "rencana / proposal"),
                    ("请教", "qǐngjiào", "meminta nasihat"),
                ]
            ),
            make_pinyin_keyboard("u109_s4_p2_q4", "完善", "wánshàn", "menyempurnakan", "wanshan"),
            make_sentence_builder(
                "u109_s4_p2_q5", "Apa yang Anda dengar?",
                "Orang yang rendah hati selalu bersedia menerima masukan orang lain.",
                "虚心 的 人 总是 愿意 接受 别人 的 建议",
                "Xūxīn de rén zǒngshì yuànyì jiēshòu biérén de jiànyì",
                "虚心的人总是愿意接受别人的建议。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s4_p2_q6", "Hanya dengan belajar rendah hati kita bisa terus maju pesat.",
                "只有 虚心 学习 才能 取得 更大 的 进步",
                "Zhǐyǒu xūxīn xuéxí cáinéng qǔdé gèngdà de jìnbù",
                "今天 下午 同学们 在 操场 打 篮球",
                "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú",
                "这个 周末 全家 人 打算 去 海边 度假",
                "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià",
                "只有虚心学习，才能取得更大的进步。"
            ),
            make_picture_choice(
                "u109_s4_p2_q7", "虚心", "xūxīn", "rendah hati", "u109_s4_p2_o7",
                [
                    ("rendah hati", "art_etq_bow", True),
                    ("ujian sekolah", "art_edu_exam_test", False),
                    ("sekolah", "art_edu_school", False),
                    ("rumah", "art_fam_home", False),
                ]
            ),
            make_pinyin_keyboard("u109_s4_p2_q8", "虚心", "xūxīn", "rendah hati", "xuxin"),
            make_sentence_builder(
                "u109_s4_p2_q9", "Susun kalimat berikut",
                "Fasilitas olahraga di kampus ini sudah sangat lengkap dan sempurna.",
                "学校 里 的 体育 设施 非常 完善",
                "Xuéxiào lǐ de tǐyù shèshī fēicháng wánshàn",
                "学校里的体育设施非常完善。"
            ),
            make_match_pairs(
                "u109_s4_p2_q10", "u109_s4_p2_m2",
                [
                    ("深厚", "shēnhòu", "mendalam"),
                    ("实用", "shíyòng", "praktis"),
                    ("完善", "wánshàn", "sempurna / lengkap"),
                    ("虚心", "xūxīn", "rendah hati"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 一次性, 勇气, 真诚, 真实
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u109_s5_p1_q1", "一次性", "yícìxìng", "sekali pakai", "u109_s5_p1_o1",
                [
                    ("sekali pakai", "art_food_cup", True),
                    ("olahraga gym", "art_sport_fitness", False),
                    ("cuaca hujan", "art_weather_rain", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_sentence_builder(
                "u109_s5_p1_q2", "Susun kalimat berikut",
                "Demi lingkungan, kurangi penggunaan gelas plastik sekali pakai.",
                "为了 环保 请 少 用 一次性 塑料杯",
                "Wèile huánbǎo qǐng shǎo yòng yícìxìng sùliàobēi",
                "为了环保，请少用一次性塑料杯。"
            ),
            make_match_pairs(
                "u109_s5_p1_q3", "u109_s5_p1_m1",
                [
                    ("一次性", "yícìxìng", "sekali pakai"),
                    ("勇气", "yǒngqì", "keberanian"),
                    ("环保", "huánbǎo", "ramah lingkungan"),
                    ("克服", "kèfú", "mengatasi"),
                ]
            ),
            make_pinyin_keyboard("u109_s5_p1_q4", "一次性", "yícìxìng", "sekali pakai", "yicixing"),
            make_sentence_builder(
                "u109_s5_p1_q5", "Apa yang Anda dengar?",
                "Ia mengumpulkan keberanian untuk tampil berpidato di depan panggung.",
                "他 鼓起 勇气 走 上 舞台 演讲",
                "Tā gǔqǐ yǒngqì zǒu shàng wǔtái yǎnjiǎng",
                "他鼓起勇气走上舞台演讲。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s5_p1_q6", "Dukungan teman memberi saya keberanian untuk terus maju.",
                "朋友 的 鼓励 给 了 我 前进 的 勇气",
                "Péngyou de gǔlì gěi le wǒ qiánjìn de yǒngqì",
                "昨天 晚上 我们 在 餐厅 吃了 牛肉面",
                "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn",
                "明天 早上 请 提前 十分钟 到达 车站",
                "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn",
                "朋友的鼓励给了我前进的勇气。"
            ),
            make_picture_choice(
                "u109_s5_p1_q7", "勇气", "yǒngqì", "keberanian", "u109_s5_p1_o7",
                [
                    ("keberanian", "art_trophy_celebration", True),
                    ("makan siang", "art_action_eat", False),
                    ("jam dinding", "art_time_clock", False),
                    ("ruang kelas", "art_edu_classroom", False),
                ]
            ),
            make_pinyin_keyboard("u109_s5_p1_q8", "勇气", "yǒngqì", "keberanian", "yongqi"),
            make_sentence_builder(
                "u109_s5_p1_q9", "Susun kalimat berikut",
                "Kami membayar seluruh biaya perjalanan sekaligus dalam satu kali.",
                "我们 一次性 付清 了 全部 旅游 费用",
                "Wǒmen yícìxìng fùqīng le quánbù lǚyóu fèiyòng",
                "我们一次性付清了全部旅游费用。"
            ),
            make_match_pairs(
                "u109_s5_p1_q10", "u109_s5_p1_m2",
                [
                    ("一次性", "yícìxìng", "sekali pakai / sekaligus"),
                    ("勇气", "yǒngqì", "keberanian"),
                    ("鼓励", "gǔlì", "dorongan semangat"),
                    ("演讲", "yǎnjiǎng", "pidato"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u109_s5_p2_q1", "真诚", "zhēnchéng", "tulus / ikhlas", "u109_s5_p2_o1",
                [
                    ("tulus / ikhlas", "art_rel_couple", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("guru", "art_person_guru", False),
                    ("cuaca cerah", "art_weather_sunny", False),
                ]
            ),
            make_sentence_builder(
                "u109_s5_p2_q2", "Susun kalimat berikut",
                "Sikap tulus dalam bergaul akan memenangkan kepercayaan banyak orang.",
                "真诚 待人 能够 赢得 大家 的 信任",
                "Zhēnchéng dàirén nénggòu yíngdé dàjiā de xìnrèn",
                "真诚待人能够赢得大家的信任。"
            ),
            make_match_pairs(
                "u109_s5_p2_q3", "u109_s5_p2_m1",
                [
                    ("真诚", "zhēnchéng", "tulus / ikhlas"),
                    ("真实", "zhēnshí", "nyata / sejati"),
                    ("信任", "xìnrèn", "kepercayaan"),
                    ("故事", "gùshi", "kisah / cerita"),
                ]
            ),
            make_pinyin_keyboard("u109_s5_p2_q4", "真诚", "zhēnchéng", "tulus / ikhlas", "zhencheng"),
            make_sentence_builder(
                "u109_s5_p2_q5", "Apa yang Anda dengar?",
                "Film inspiratif ini diadaptasi dari sebuah kisah nyata.",
                "这部 励志 电影 改编 自 一个 真实 故事",
                "Zhèbù lìzhì diànyǐng gǎibiān zì yíge zhēnshí gùshi",
                "这部励志电影改编自一个真实故事。",
                is_listening=True
            ),
            make_sentence_choice(
                "u109_s5_p2_q6", "Tolong ceritakan perasaanmu yang sesungguhnya kepada kami.",
                "请 向 我们 说出 你 内心 真实 的 想法",
                "Qǐng xiàng wǒmen shuōchū nǐ nèixīn zhēnshí de xiǎngfǎ",
                "公园 里面 的 小鸟 在 树枝 上 唱歌",
                "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē",
                "明天 早上 我们 一起 去 图书馆 复习",
                "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí",
                "请向我们说出你内心真实的想法。"
            ),
            make_picture_choice(
                "u109_s5_p2_q7", "真实", "zhēnshí", "nyata / sejati", "u109_s5_p2_o7",
                [
                    ("nyata / sejati", "art_gram_compare_scale", True),
                    ("perjalanan wisata", "art_tour_travel", False),
                    ("piala lomba", "art_eval_trophy", False),
                    ("istirahat", "art_med_bed_rest", False),
                ]
            ),
            make_pinyin_keyboard("u109_s5_p2_q8", "真实", "zhēnshí", "nyata / sejati", "zhenshi"),
            make_sentence_builder(
                "u109_s5_p2_q9", "Susun kalimat berikut",
                "Kami mengucapkan terima kasih yang tulus atas bimbingan guru.",
                "我们 真诚 地 感谢 老师 的 悉心 指导",
                "Wǒmen zhēnchéng de gǎnxiè lǎoshī de xīxīn zhǐdǎo",
                "我们真诚地感谢老师的悉心指导。"
            ),
            make_match_pairs(
                "u109_s5_p2_q10", "u109_s5_p2_m2",
                [
                    ("一次性", "yícìxìng", "sekali pakai"),
                    ("勇气", "yǒngqì", "keberanian"),
                    ("真诚", "zhēnchéng", "tulus ikhlas"),
                    ("真实", "zhēnshí", "nyata sejati"),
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
// BAB 109 (NEW HSK 5) - STAGE {stage_num}: Watak, Kepribadian & Integritas Moral
// =========================================================================

val bab109Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab109Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab109Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
