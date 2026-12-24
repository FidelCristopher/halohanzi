#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 113 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 113: Konflik, Kesalahpahaman & Rekonsiliasi (矛盾误解与化解沟通)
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
    # STAGE 1: 抱怨, 彼此, 朝, 吵
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u113_s1_p1_q1", "抱怨", "bàoyuàn", "mengeluh", "u113_s1_p1_o1",
                [
                    ("mengeluh", "art_med_headache", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("hujan deras", "art_weather_rain", False),
                    ("sepatu", "art_cloth_shoes", False),
                ]
            ),
            make_sentence_builder(
                "u113_s1_p1_q2", "Susun kalimat berikut",
                "Menghadapi masalah lebih baik mencari solusi daripada terus mengeluh.",
                "遇到 问题 应该 想 办法 而 不是 抱怨",
                "Yùdào wèntí yīnggāi xiǎng bànfǎ ér búshì bàoyuàn",
                "遇到问题应该想办法，而不是抱怨。"
            ),
            make_match_pairs(
                "u113_s1_p1_q3", "u113_s1_p1_m1",
                [
                    ("抱怨", "bàoyuàn", "mengeluh"),
                    ("彼此", "bǐcǐ", "satu sama lain"),
                    ("办法", "bànfǎ", "cara / solusi"),
                    ("信任", "xìnrèn", "saling percaya"),
                ]
            ),
            make_pinyin_keyboard("u113_s1_p1_q4", "抱怨", "bàoyuàn", "mengeluh", "baoyuan"),
            make_sentence_builder(
                "u113_s1_p1_q5", "Apa yang Anda dengar?",
                "Sahabat sejati hendaknya saling memahami dan mendukung satu sama lain.",
                "好朋友 之间 应该 彼此 理解 互相 支持",
                "Hǎopéngyou zhījiān yīnggāi bǐcǐ lǐjiě hùxiāng zhīchí",
                "好朋友之间应该彼此理解、互相支持。",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s1_p1_q6", "Setelah bekerja sama bertahun-tahun, mereka sudah sangat mengenal satu sama lain.",
                "合作 多 年 后 他们 对 彼此 非常 了解",
                "Hézuò duō nián hòu tāmen duì bǐcǐ fēicháng liǎojiě",
                "小 朋友 昨天 下午 去 公园 放 风筝",
                "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng",
                "今天 早上 妈妈 做 了 一 锅 热 面条",
                "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo",
                "合作多年后，他们对彼此非常了解。"
            ),
            make_picture_choice(
                "u113_s1_p1_q7", "彼此", "bǐcǐ", "satu sama lain", "u113_s1_p1_o7",
                [
                    ("satu sama lain", "art_two_friends", True),
                    ("paspor", "art_tour_passport", False),
                    ("teh hangat", "art_food_tea", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u113_s1_p1_q8", "彼此", "bǐcǐ", "satu sama lain", "bici"),
            make_sentence_builder(
                "u113_s1_p1_q9", "Susun kalimat berikut",
                "Ia tidak pernah mengeluh meskipun tugas kantornya sangat banyak.",
                "尽管 工作 很 忙 他 从来 不 抱怨",
                "Jǐnguǎn gōngzuò hěn máng tā cónglái bù bàoyuàn",
                "尽管工作很忙，他从来不抱怨。"
            ),
            make_match_pairs(
                "u113_s1_p1_q10", "u113_s1_p1_m2",
                [
                    ("抱怨", "bàoyuàn", "mengeluh"),
                    ("彼此", "bǐcǐ", "masing-masing"),
                    ("了解", "liǎojiě", "memahami"),
                    ("尽管", "jǐnguǎn", "meskipun"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u113_s1_p2_q1", "朝", "cháo", "menghadap ke depan", "u113_s1_p2_o1",
                [
                    ("menghadap ke depan", "art_pos_front", True),
                    ("kue manis", "art_food_cake", False),
                    ("berenang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u113_s1_p2_q2", "Susun kalimat berikut",
                "Jendela kamar ini menghadap ke selatan sehingga sangat terang.",
                "这 间 房间 的 窗户 朝 南 非常 明亮",
                "Zhè jiān fángjiān de chuānghu cháo nán fēicháng míngliàng",
                "这间房间的窗户朝南，非常明亮。"
            ),
            make_match_pairs(
                "u113_s1_p2_q3", "u113_s1_p2_m1",
                [
                    ("朝", "cháo", "menghadap / menuju"),
                    ("吵", "chǎo", "bising / bertengkar"),
                    ("明亮", "míngliàng", "terang benderang"),
                    ("安静", "ānjìng", "tenang sunyi"),
                ]
            ),
            make_pinyin_keyboard("u113_s1_p2_q4", "朝", "cháo", "menghadap / menuju", "chao"),
            make_sentence_builder(
                "u113_s1_p2_q5", "Apa yang Anda dengar?",
                "Di luar terlalu bising, mari kita tutup jendela sebentar.",
                "外面 太 吵 了 我们 先 关 上 窗户 吧",
                "Wàimiàn tài chǎo le wǒmen xiān guān shang chuānghu ba",
                "外面太吵了，我们先关上窗户吧。",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s1_p2_q6", "Jangan bertengkar karena masalah kecil, bicarakanlah dengan tenang.",
                "别 为 小事 吵 架 有 话 好好 说",
                "Bié wèi xiǎoshì chǎo jià yǒu huà hǎohǎo shuō",
                "明天 下午 大家 一起 去 超市 买 水果",
                "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ",
                "昨天 晚上 天气 寒冷 外面 下 了 雪",
                "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě",
                "别为小事吵架，有话好好说。"
            ),
            make_picture_choice(
                "u113_s1_p2_q7", "吵", "chǎo", "bising / bertengkar", "u113_s1_p2_o7",
                [
                    ("bising / bertengkar", "art_body_ear", True),
                    ("tidur malam", "art_action_sleep", False),
                    ("roti pagi", "art_food_bread", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u113_s1_p2_q8", "吵", "chǎo", "bising / bertengkar", "chao"),
            make_sentence_builder(
                "u113_s1_p2_q9", "Susun kalimat berikut",
                "Ia melangkah mantap menuju arah impian yang dicita-citakannya.",
                "他 正 朝 着 自己 的 梦想 稳步 前进",
                "Tā zhèng cháo zhe zìjǐ de mèngxiǎng wěnbù qiánjìn",
                "他正朝着自己的梦想稳步前进。"
            ),
            make_match_pairs(
                "u113_s1_p2_q10", "u113_s1_p2_m2",
                [
                    ("抱怨", "bàoyuàn", "mengeluh"),
                    ("彼此", "bǐcǐ", "satu sama lain"),
                    ("朝", "cháo", "menghadap"),
                    ("吵", "chǎo", "bising / bertengkar"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 此前, 大事, 搞, 怪
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u113_s2_p1_q1", "此前", "cǐqián", "sebelum ini", "u113_s2_p1_o1",
                [
                    ("sebelum ini", "art_calendar_clock", True),
                    ("minum air", "art_action_drink", False),
                    ("kursi kayu", "art_fam_chair", False),
                    ("sepak bola", "art_sport_soccer", False),
                ]
            ),
            make_sentence_builder(
                "u113_s2_p1_q2", "Susun kalimat berikut",
                "Sebelum ini saya belum pernah mengunjungi kota pesisir ini.",
                "此前 我 从未 来 过 这 座 海滨 城市",
                "Cǐqián wǒ cóngwèi lái guo zhè zuò hǎibīn chéngshì",
                "此前我从未去过这座海滨城市。"
            ),
            make_match_pairs(
                "u113_s2_p1_q3", "u113_s2_p1_m1",
                [
                    ("此前", "cǐqián", "sebelum ini"),
                    ("大事", "dàshì", "hal penting"),
                    ("商量", "shāngliang", "berdiskusi"),
                    ("从未", "cóngwèi", "belum pernah"),
                ]
            ),
            make_pinyin_keyboard("u113_s2_p1_q4", "此前", "cǐqián", "sebelum ini", "ciqian"),
            make_sentence_builder(
                "u113_s2_p1_q5", "Apa yang Anda dengar?",
                "Memilih jurusan kuliah adalah hal penting dalam hidup kita.",
                "选择 大学 专业 是 人生 中 的 一 件 大事",
                "Xuǎnzé dàxué zhuānyè shì rénshēng zhōng de yí jiàn dàshì",
                "选择大学专业是人生中的一件大事。",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s2_p1_q6", "Menghadapi urusan penting, seluruh keluarga selalu berdiskusi bersama.",
                "遇到 家里 的 大事 大家 总是 一起 商量",
                "Yùdào jiālǐ de dàshì dàjiā zǒngshì yìqǐ shāngliang",
                "每 到 周末 她 都 去 游泳馆 练习 游泳",
                "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng",
                "今天 早上 天气 凉爽 适合 户外 跑步",
                "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù",
                "遇到家里的大事，大家总是一起商量。"
            ),
            make_picture_choice(
                "u113_s2_p1_q7", "大事", "dàshì", "hal penting / utama", "u113_s2_p1_o7",
                [
                    ("hal penting / utama", "art_work_clipboard", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja makan", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u113_s2_p1_q8", "大事", "dàshì", "hal penting", "dashi"),
            make_sentence_builder(
                "u113_s2_p1_q9", "Susun kalimat berikut",
                "Sebelum ini kedua tim sudah pernah bertanding dua kali.",
                "此前 两 支 球队 已经 交手 过 两 次",
                "Cǐqián liǎng zhī qiúduì yǐjīng jiāoshǒu guo liǎng cì",
                "此前两支球队已经交手过两次。"
            ),
            make_match_pairs(
                "u113_s2_p1_q10", "u113_s2_p1_m2",
                [
                    ("此前", "cǐqián", "sebelumnya"),
                    ("大事", "dàshì", "urusan besar"),
                    ("专业", "zhuānyè", "jurusan"),
                    ("人生", "rénshēng", "kehidupan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u113_s2_p2_q1", "搞", "gǎo", "mengerjakan proyek", "u113_s2_p2_o1",
                [
                    ("mengerjakan proyek", "art_work_office", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("nasi putih", "art_food_rice", False),
                    ("jaket", "art_cloth_coat", False),
                ]
            ),
            make_sentence_builder(
                "u113_s2_p2_q2", "Susun kalimat berikut",
                "Kita harus memahami akar masalahnya terlebih dahulu sebelum bertindak.",
                "行动 之前 要 先 搞 清楚 问题 的 原因",
                "Xíngdòng zhīqián yào xiān gǎo qīngchu wèntí de yuányīn",
                "行动之前要先搞清楚问题的原因。"
            ),
            make_match_pairs(
                "u113_s2_p2_q3", "u113_s2_p2_m1",
                [
                    ("搞", "gǎo", "mengurus / melakukan"),
                    ("怪", "guài", "menyalahkan / aneh"),
                    ("清楚", "qīngchu", "jelas"),
                    ("误会", "wùhuì", "salah paham"),
                ]
            ),
            make_pinyin_keyboard("u113_s2_p2_q4", "搞", "gǎo", "mengurus / melakukan", "gao"),
            make_sentence_builder(
                "u113_s2_p2_q5", "Apa yang Anda dengar?",
                "Kejadian ini sepenuhnya salahku, jangan menyalahkan dia.",
                "这 件 事 都 怪 我 别 怪 他 了",
                "Zhè jiàn shì dōu guài wǒ bié guài tā le",
                "这件事都怪我，别怪他了。",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s2_p2_q6", "Saat terjadi kekeliruan, jangan saling menyalahkan, mari perbaiki bersama.",
                "出现 失误 时 别 互相 责 怪 一起 解决",
                "Chūxiàn shīwù shí bié hùxiāng zé guài yìqǐ jiějué",
                "春天 的 花园 里 开 满 了 红色 玫瑰",
                "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui",
                "明天 下午 我们 打算 去 超市 买 牛奶",
                "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi",
                "出现失误时别互相责怪，一起解决。"
            ),
            make_picture_choice(
                "u113_s2_p2_q7", "怪", "guài", "aneh / heran", "u113_s2_p2_o7",
                [
                    ("aneh / heran", "art_log_question", True),
                    ("burung berkicau", "art_nature_bird", False),
                    ("berenang", "art_sport_swim", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u113_s2_p2_q8", "怪", "guài", "menyalahkan / aneh", "guai"),
            make_sentence_builder(
                "u113_s2_p2_q9", "Susun kalimat berikut",
                "Maaf saya salah paham dan keliru memahami maksud perkataanmu.",
                "对不起 我 刚才 搞 错 了 你 的 意思",
                "Duìbuqǐ wǒ gāngcái gǎo cuò le nǐ de yìsi",
                "对不起，我刚才搞错了你的意思。"
            ),
            make_match_pairs(
                "u113_s2_p2_q10", "u113_s2_p2_m2",
                [
                    ("此前", "cǐqián", "sebelum ini"),
                    ("大事", "dàshì", "hal penting"),
                    ("搞错", "gǎocuò", "keliru / salah paham"),
                    ("怪", "guài", "menyalahkan"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 缓解, 类型, 骂, 矛盾
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u113_s3_p1_q1", "缓解", "huǎnjiě", "meredakan stres", "u113_s3_p1_o1",
                [
                    ("meredakan stres", "art_med_healthy", True),
                    ("kemeja", "art_cloth_shirt", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("restoran", "art_food_restaurant", False),
                ]
            ),
            make_sentence_builder(
                "u113_s3_p1_q2", "Susun kalimat berikut",
                "Mendengarkan musik lembut dapat meredakan tekanan setelah bekerja.",
                "听 轻音乐 能够 有效 缓解 工作 压力",
                "Tīng qīngyīnyuè nénggòu yǒuxiào huǎnjiě gōngzuò yālì",
                "听轻音乐能够有效缓解工作压力。"
            ),
            make_match_pairs(
                "u113_s3_p1_q3", "u113_s3_p1_m1",
                [
                    ("缓解", "huǎnjiě", "meredakan"),
                    ("类型", "lèixíng", "jenis / tipe"),
                    ("压力", "yālì", "tekanan / stres"),
                    ("电影", "diànyǐng", "film"),
                ]
            ),
            make_pinyin_keyboard("u113_s3_p1_q4", "缓解", "huǎnjiě", "meredakan", "huanjie"),
            make_sentence_builder(
                "u113_s3_p1_q5", "Apa yang Anda dengar?",
                "Film jenis apa yang paling sering kamu tonton saat akhir pekan?",
                "周末 你 最 喜欢 看 什么 类型 的 电影",
                "Zhōumò nǐ zuì xǐhuan kàn shénme lèixíng de diànyǐng",
                "周末你最喜欢看什么类型的电影？",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s3_p1_q6", "Jalur kereta bawah tanah baru sangat meringankan kemacetan lalu lintas.",
                "新 地铁 线路 大大 缓解 了 交通 拥堵",
                "Xīn dìtiě xiànlù dàdà huǎnjiě le jiāotōng yōngdǔ",
                "昨天 下午 我们 一起 去 电影院 看 电影",
                "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng",
                "今天 晚上 天气 晴朗 适合 在 户外 散步",
                "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù",
                "新地铁线路大大缓解了交通拥堵。"
            ),
            make_picture_choice(
                "u113_s3_p1_q7", "类型", "lèixíng", "beragam jenis", "u113_s3_p1_o7",
                [
                    ("beragam jenis", "art_edu_book_chinese", True),
                    ("rok panjang", "art_cloth_skirt", False),
                    ("bandara", "art_tour_airport", False),
                    ("mi kuah", "art_food_noodles", False),
                ]
            ),
            make_pinyin_keyboard("u113_s3_p1_q8", "类型", "lèixíng", "jenis / tipe", "leixing"),
            make_sentence_builder(
                "u113_s3_p1_q9", "Susun kalimat berikut",
                "Perpustakaan ini menyimpan buku dari berbagai jenis bidang ilmu.",
                "图书馆 收藏 了 各种 不同 类型 的 书籍",
                "Túshūguǎn shōucáng le gèzhǒng bùtóng lèixíng de shūjí",
                "图书馆收藏了各种不同类型的书籍。"
            ),
            make_match_pairs(
                "u113_s3_p1_q10", "u113_s3_p1_m2",
                [
                    ("缓解", "huǎnjiě", "meringankan"),
                    ("类型", "lèixíng", "kategori / jenis"),
                    ("拥堵", "yōngdǔ", "kemacetan"),
                    ("书籍", "shūjí", "buku-buku"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u113_s3_p2_q1", "骂", "mà", "memarahi / tegur", "u113_s3_p2_o1",
                [
                    ("memarahi / tegur", "art_mod_wrong", True),
                    ("mandi", "art_clean_bath", False),
                    ("mobil", "art_trans_car", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_sentence_builder(
                "u113_s3_p2_q2", "Susun kalimat berikut",
                "Ketika anak berbuat salah, jangan langsung memarahi, bimbinglah dengan sabar.",
                "孩子 犯错 时 不要 急着 骂 要 耐心 引导",
                "Háizi fàncuò shí búyào jízhe mà yào nàixīn yǐndǎo",
                "孩子犯错时不要急着骂，要耐心引导。"
            ),
            make_match_pairs(
                "u113_s3_p2_q3", "u113_s3_p2_m1",
                [
                    ("骂", "mà", "memarahi"),
                    ("矛盾", "máodùn", "konflik / kontradiksi"),
                    ("化解", "huàjiě", "menyelesaikan damai"),
                    ("冷静", "lěngjìng", "tenang"),
                ]
            ),
            make_pinyin_keyboard("u113_s3_p2_q4", "骂", "mà", "memarahi", "ma"),
            make_sentence_builder(
                "u113_s3_p2_q5", "Apa yang Anda dengar?",
                "Komunikasi yang jujur adalah cara terbaik menyelesaikan konflik.",
                "坦诚 沟通 是 化解 矛盾 最 好 的 办法",
                "Tǎnchéng gōutōng shì huàjiě máodùn zuì hǎo de bànfǎ",
                "坦诚沟通是化解矛盾最好的办法。",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s3_p2_q6", "Kedua pernyataannya tampak saling bertentangan satu sama lain.",
                "他 前后 说 的 两 句 话 有些 矛盾",
                "Tā qiánhòu shuō de liǎng jù huà yǒuxiē máodùn",
                "昨天 晚上 我们 在 书店 买了 三 本 书",
                "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū",
                "明天 上午 火车 准时 到达 北京 南站",
                "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn",
                "他前后说的两句话有些矛盾。"
            ),
            make_picture_choice(
                "u113_s3_p2_q7", "矛盾", "máodùn", "kontradiksi / konflik", "u113_s3_p2_o7",
                [
                    ("kontradiksi / konflik", "art_gram_compare_scale", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("tiket pesawat", "art_tour_flight_ticket", False),
                    ("celana", "art_cloth_pants", False),
                ]
            ),
            make_pinyin_keyboard("u113_s3_p2_q8", "矛盾", "máodùn", "konflik / kontradiksi", "maodun"),
            make_sentence_builder(
                "u113_s3_p2_q9", "Susun kalimat berikut",
                "Di depan umum kita harus menjaga tutur kata dan tidak memaki.",
                "公共 场合 要 注意 礼貌 绝不 随便 骂 人",
                "Gōnggòng chǎnghé yào zhùyì lǐmào juébù suíbiàn mà rén",
                "公共场合要注意礼貌，绝不随便骂人。"
            ),
            make_match_pairs(
                "u113_s3_p2_q10", "u113_s3_p2_m2",
                [
                    ("缓解", "huǎnjiě", "meredakan"),
                    ("类型", "lèixíng", "jenis / tipe"),
                    ("骂", "mà", "memarahi"),
                    ("矛盾", "máodùn", "konflik"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 扇, 属于, 碎, 通常
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u113_s4_p1_q1", "扇", "shān", "mengipasi saat panas", "u113_s4_p1_o1",
                [
                    ("mengipasi saat panas", "art_weather_hot", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("cangkir", "art_food_cup", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u113_s4_p1_q2", "Susun kalimat berikut",
                "Malam musim panas nenek duduk di halaman sambil mengipasi angin.",
                "夏夜 奶奶 坐 在 院子 里 轻轻 扇 风",
                "Xiàyè nǎinai zuò zài yuànzi lǐ qīngqīng shān fēng",
                "夏夜奶奶坐在院子里轻轻扇风。"
            ),
            make_match_pairs(
                "u113_s4_p1_q3", "u113_s4_p1_m1",
                [
                    ("扇", "shān", "mengipasi"),
                    ("属于", "shǔyú", "termasuk / milik"),
                    ("未来", "wèilái", "masa depan"),
                    ("年轻", "niánqīng", "muda"),
                ]
            ),
            make_pinyin_keyboard("u113_s4_p1_q4", "扇", "shān", "mengipasi", "shan"),
            make_sentence_builder(
                "u113_s4_p1_q5", "Apa yang Anda dengar?",
                "Kemenangan hari ini adalah milik seluruh anggota tim.",
                "今天 的 胜利 属于 团队 的 每 一 位 成员",
                "Jīntiān de shènglì shǔyú tuánduì de měi yí wèi chéngyuán",
                "今天的胜利属于团队的每一位成员。",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s4_p1_q6", "Masa depan adalah milik mereka yang giat belajar dan pantang menyerah.",
                "未来 属于 那些 勤奋 学习 坚持 努力 的 人",
                "Wèilái shǔyú nàxiē qínfèn xuéxí jiānchí nǔlì de rén",
                "因为 天气 非常 晴朗 大家 决定 去 爬山",
                "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān",
                "每天 早上 爷爷 都 在 公园 里 练 太极",
                "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí",
                "未来属于那些勤奋学习、坚持努力的人。"
            ),
            make_picture_choice(
                "u113_s4_p1_q7", "属于", "shǔyú", "milik / termasuk", "u113_s4_p1_o7",
                [
                    ("milik / termasuk", "art_pos_in", True),
                    ("melukis", "art_hobby_painting", False),
                    ("pensil", "art_edu_pen_pencil", False),
                    ("taksi", "art_trans_taxi", False),
                ]
            ),
            make_pinyin_keyboard("u113_s4_p1_q8", "属于", "shǔyú", "milik / termasuk", "shuyu"),
            make_sentence_builder(
                "u113_s4_p1_q9", "Susun kalimat berikut",
                "Burung itu mengepakkan sayapnya lalu terbang tinggi ke langit.",
                "小鸟 扇 动 翅膀 飞 向 了 蓝天",
                "Xiǎoniǎo shān dòng chìbǎng fēi xiàng le lántiān",
                "小鸟扇动翅膀，飞向了蓝天。"
            ),
            make_match_pairs(
                "u113_s4_p1_q10", "u113_s4_p1_m2",
                [
                    ("扇风", "shānfēng", "mengipasi angin"),
                    ("属于", "shǔyú", "menjadi milik"),
                    ("胜利", "shènglì", "kemenangan"),
                    ("翅膀", "chìbǎng", "sayap"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u113_s4_p2_q1", "碎", "suì", "pecah berkeping", "u113_s4_p2_o1",
                [
                    ("pecah berkeping", "art_food_cup", True),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("kalender", "art_calendar_clock", False),
                    ("hujan deras", "art_weather_rain", False),
                ]
            ),
            make_sentence_builder(
                "u113_s4_p2_q2", "Susun kalimat berikut",
                "Gelas kaca itu jatuh ke lantai dan langsung pecah berkeping.",
                "玻璃杯 掉 在 地上 摔 碎 了",
                "Bōlibēi diào zài dìshang shuāi suì le",
                "玻璃杯掉在地上摔碎了。"
            ),
            make_match_pairs(
                "u113_s4_p2_q3", "u113_s4_p2_m1",
                [
                    ("碎", "suì", "pecah berkeping"),
                    ("通常", "tōngcháng", "biasanya / umum"),
                    ("玻璃杯", "bōlibēi", "gelas kaca"),
                    ("习惯", "xíguàn", "kebiasaan"),
                ]
            ),
            make_pinyin_keyboard("u113_s4_p2_q4", "碎", "suì", "pecah berkeping", "sui"),
            make_sentence_builder(
                "u113_s4_p2_q5", "Apa yang Anda dengar?",
                "Pada hari kerja saya biasanya bangun pukul enam pagi.",
                "工作日 我 通常 早上 六点 准时 起床",
                "Gōngzuòrì wǒ tōngcháng zǎoshang liùdiǎn zhǔnshí qǐchuáng",
                "工作日我通常早上六点准时起床。",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s4_p2_q6", "Akhir pekan keluarga kami biasanya memasak makan malam bersama di rumah.",
                "周末 我们 家 通常 在 家里 一起 做 晚饭",
                "Zhōumò wǒmen jiā tōngcháng zài jiālǐ yìqǐ zuò wǎnfàn",
                "今天 下午 同学们 在 操场 打 篮球",
                "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú",
                "这个 周末 全家 人 打算 去 海边 度假",
                "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià",
                "周末我们家通常在家里一起做晚饭。"
            ),
            make_picture_choice(
                "u113_s4_p2_q7", "通常", "tōngcháng", "biasanya / rutin", "u113_s4_p2_o7",
                [
                    ("biasanya / rutin", "art_cal_today", True),
                    ("ujian sekolah", "art_edu_exam_test", False),
                    ("sekolah", "art_edu_school", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_pinyin_keyboard("u113_s4_p2_q8", "通常", "tōngcháng", "biasanya", "tongchang"),
            make_sentence_builder(
                "u113_s4_p2_q9", "Susun kalimat berikut",
                "Hati-hati membersihkan pecahan kaca di lantai agar tidak terluka.",
                "清理 地上 的 碎 玻璃 时 一定 要 小心",
                "Qīnglǐ dìshang de suì bōli shí yídìng yào xiǎoxīn",
                "清理地上的碎玻璃时一定要小心。"
            ),
            make_match_pairs(
                "u113_s4_p2_q10", "u113_s4_p2_m2",
                [
                    ("扇", "shān", "mengipasi"),
                    ("属于", "shǔyú", "milik / termasuk"),
                    ("碎", "suì", "pecah"),
                    ("通常", "tōngcháng", "biasanya"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 退还, 运气, 争取, 遵守
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u113_s5_p1_q1", "退还", "tuìhuán", "mengembalikan uang", "u113_s5_p1_o1",
                [
                    ("mengembalikan uang", "art_yuan_currency", True),
                    ("olahraga gym", "art_sport_fitness", False),
                    ("cuaca hujan", "art_weather_rain", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_sentence_builder(
                "u113_s5_p1_q2", "Susun kalimat berikut",
                "Toko telah mengembalikan seluruh uang pesanan yang dibatalkan.",
                "商店 已经 全额 退还 了 取消 的 订单 费用",
                "Shāngdiàn yǐjīng quán'é tuìhuán le qǔxiāo de dìngdān fèiyòng",
                "商店已经全额退还了取消的订单费用。"
            ),
            make_match_pairs(
                "u113_s5_p1_q3", "u113_s5_p1_m1",
                [
                    ("退还", "tuìhuán", "mengembalikan dana"),
                    ("运气", "yùnqi", "keberuntungan"),
                    ("押金", "yājīn", "uang jaminan"),
                    ("不错", "búcuò", "lumayan bagus"),
                ]
            ),
            make_pinyin_keyboard("u113_s5_p1_q4", "退还", "tuìhuán", "mengembalikan dana", "tuihuan"),
            make_sentence_builder(
                "u113_s5_p1_q5", "Apa yang Anda dengar?",
                "Keberuntungan kita hari ini bagus sekali, tiket terakhir berhasil didapat!",
                "今天 我们 运气 真 好 买 到 了 最后 一 张 票",
                "Jīntiān wǒmen yùnqi zhēn hǎo mǎi dào le zuìhòu yì zhāng piào",
                "今天我们运气真好，买到了最后一张票！",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s5_p1_q6", "Saat keluar dari hotel, resepsionis segera mengembalikan uang jaminan.",
                "退房 时 酒店 前台 及时 退还 了 押金",
                "Tuìfáng shí jiǔdiàn qiántái jíshí tuìhuán le yājīn",
                "昨天 晚上 我们 在 餐厅 吃了 牛肉面",
                "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn",
                "明天 早上 请 提前 十分钟 到达 车站",
                "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn",
                "退房时，酒店前台及时退还了押金。"
            ),
            make_picture_choice(
                "u113_s5_p1_q7", "运气", "yùnqi", "keberuntungan", "u113_s5_p1_o7",
                [
                    ("keberuntungan", "art_trophy_celebration", True),
                    ("makan siang", "art_action_eat", False),
                    ("jam dinding", "art_time_clock", False),
                    ("kereta api", "art_trans_train", False),
                ]
            ),
            make_pinyin_keyboard("u113_s5_p1_q8", "运气", "yùnqi", "keberuntungan", "yunqi"),
            make_sentence_builder(
                "u113_s5_p1_q9", "Susun kalimat berikut",
                "Keberhasilan tidak hanya bergantung pada keberuntungan, melainkan kerja keras.",
                "成功 不仅 靠 运气 更 要 靠 努力",
                "Chénggōng bùjǐn kào yùnqi gèng yào kào nǔlì",
                "成功不仅靠运气，更要靠努力。"
            ),
            make_match_pairs(
                "u113_s5_p1_q10", "u113_s5_p1_m2",
                [
                    ("退还", "tuìhuán", "refund / kembalikan"),
                    ("运气", "yùnqi", "nasib baik"),
                    ("努力", "nǔlì", "kerja keras"),
                    ("退房", "tuìfáng", "check-out hotel"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u113_s5_p2_q1", "争取", "zhēngqǔ", "berjuang meraih", "u113_s5_p2_o1",
                [
                    ("berjuang meraih", "art_eval_trophy", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("cuaca cerah", "art_weather_sunny", False),
                    ("kue", "art_food_cake", False),
                ]
            ),
            make_sentence_builder(
                "u113_s5_p2_q2", "Susun kalimat berikut",
                "Kami akan berusaha maksimal menyelesaikan proyek sebelum akhir bulan.",
                "我们 争取 在 月底 之前 完成 这 项 任务",
                "Wǒmen zhēngqǔ zài yuèdǐ zhīqián wánchéng zhè xiàng rènwu",
                "我们争取在月底之前完成这项任务。"
            ),
            make_match_pairs(
                "u113_s5_p2_q3", "u113_s5_p2_m1",
                [
                    ("争取", "zhēngqǔ", "berusaha meraih"),
                    ("遵守", "zūnshǒu", "mematuhi"),
                    ("规则", "guīzé", "peraturan"),
                    ("秩序", "zhìxù", "ketertiban"),
                ]
            ),
            make_pinyin_keyboard("u113_s5_p2_q4", "争取", "zhēngqǔ", "berusaha meraih", "zhengqu"),
            make_sentence_builder(
                "u113_s5_p2_q5", "Apa yang Anda dengar?",
                "Setiap warga wajib mematuhi peraturan lalu lintas demi keselamatan.",
                "每个 人 都 应该 自觉 遵守 交通 规则",
                "Měige rén dōu yīnggāi zìjué zūnshǒu jiāotōng guīzé",
                "每个人都应该自觉遵守交通规则。",
                is_listening=True
            ),
            make_sentence_choice(
                "u113_s5_p2_q6", "Di perpustakaan semua pengunjung wajib mematuhi aturan menjaga ketenangan.",
                "在 图书馆 里 大家 必须 遵守 安静 规定",
                "Zài túshūguǎn lǐ dàjiā bìxū zūnshǒu ānjìng guīdìng",
                "公园 里面 的 小鸟 在 树枝 上 唱歌",
                "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē",
                "明天 早上 我们 一起 去 图书馆 复习",
                "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí",
                "在图书馆里，大家必须遵守安静规定。"
            ),
            make_picture_choice(
                "u113_s5_p2_q7", "遵守", "zūnshǒu", "mematuhi aturan", "u113_s5_p2_o7",
                [
                    ("mematuhi aturan", "art_etq_bow", True),
                    ("perjalanan wisata", "art_tour_travel", False),
                    ("istirahat", "art_med_bed_rest", False),
                    ("belanja mal", "art_shop_mall", False),
                ]
            ),
            make_pinyin_keyboard("u113_s5_p2_q8", "遵守", "zūnshǒu", "mematuhi", "zunshou"),
            make_sentence_builder(
                "u113_s5_p2_q9", "Susun kalimat berikut",
                "Ia rajin berlatih setiap hari demi meraih hasil ujian terbaik.",
                "他 每天 刻苦 练习 争取 考 出 好 成绩",
                "Tā měitiān kèkǔ liànxí zhēngqǔ kǎo chū hǎo chéngjì",
                "他每天刻苦练习，争取考出好成绩。"
            ),
            make_match_pairs(
                "u113_s5_p2_q10", "u113_s5_p2_m2",
                [
                    ("退还", "tuìhuán", "mengembalikan uang"),
                    ("运气", "yùnqi", "keberuntungan"),
                    ("争取", "zhēngqǔ", "memperjuangkan"),
                    ("遵守", "zūnshǒu", "mematuhi"),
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
// BAB 113 (NEW HSK 5) - STAGE {stage_num}: Konflik, Kesalahpahaman & Rekonsiliasi
// =========================================================================

val bab113Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab113Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab113Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
