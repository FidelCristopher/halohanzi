#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 110 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 110: Persahabatan, Kekerabatan & Solidaritas (亲情友谊与互助情谊)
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
    # STAGE 1: 对象, 扶, 刚好, 好运
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u110_s1_p1_q1", "对象", "duìxiàng", "pasangan / sasaran", "u110_s1_p1_o1",
                [
                    ("pasangan / sasaran", "art_rel_couple", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("hujan deras", "art_weather_rain", False),
                    ("sepatu", "art_cloth_shoes", False),
                ]
            ),
            make_sentence_builder(
                "u110_s1_p1_q2", "Susun kalimat berikut",
                "Sasaran layanan proyek ini terutama adalah para lansia.",
                "这个 项目 的 服务 对象 主要 是 老人",
                "Zhège xiàngmù de fúwù duìxiàng zhǔyào shì lǎorén",
                "这个项目的服务对象主要是老人。"
            ),
            make_match_pairs(
                "u110_s1_p1_q3", "u110_s1_p1_m1",
                [
                    ("对象", "duìxiàng", "pasangan / sasaran"),
                    ("扶", "fú", "memapah / menopang"),
                    ("老人", "lǎorén", "orang tua / lansia"),
                    ("马路", "mǎlù", "jalan raya"),
                ]
            ),
            make_pinyin_keyboard("u110_s1_p1_q4", "对象", "duìxiàng", "pasangan / sasaran", "duixiang"),
            make_sentence_builder(
                "u110_s1_p1_q5", "Apa yang Anda dengar?",
                "Anak yang baik hati itu memapah nenek menyeberang jalan.",
                "善良 的 小伙子 扶 着 奶奶 过 马路",
                "Shànliáng de xiǎohuǒzi fú zhe nǎinai guò mǎlù",
                "善良的小伙子扶着奶奶过马路。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s1_p1_q6", "Tolong papah kakek naik tangga dengan perlahan dan hati-hati.",
                "请 扶 着 爷爷 慢慢 走 上 楼梯",
                "Qǐng fú zhe yéye mànmàn zǒu shàng lóutī",
                "小 朋友 昨天 下午 去 公园 放 风筝",
                "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng",
                "今天 早上 妈妈 做 了 一 锅 热 面条",
                "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo",
                "请扶着爷爷慢慢走上楼梯。"
            ),
            make_picture_choice(
                "u110_s1_p1_q7", "扶", "fú", "memapah / menolong", "u110_s1_p1_o7",
                [
                    ("memapah / menolong", "art_rel_care", True),
                    ("paspor", "art_tour_passport", False),
                    ("teh hangat", "art_food_tea", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u110_s1_p1_q8", "扶", "fú", "memapah / menopang", "fu"),
            make_sentence_builder(
                "u110_s1_p1_q9", "Susun kalimat berikut",
                "Ia adalah sosok yang sangat dihormati dan jadi teladan belajar.",
                "他 是 大家 非常 尊敬 的 学习 对象",
                "Tā shì dàjiā fēicháng zūnjìng de xuéxí duìxiàng",
                "他是大家非常尊敬的学习对象。"
            ),
            make_match_pairs(
                "u110_s1_p1_q10", "u110_s1_p1_m2",
                [
                    ("对象", "duìxiàng", "sasaran / pasangan"),
                    ("扶", "fú", "menopang"),
                    ("楼梯", "lóutī", "tangga"),
                    ("尊敬", "zūnjìng", "menghormati"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u110_s1_p2_q1", "刚好", "gānghǎo", "pas sekali / kebetulan", "u110_s1_p2_o1",
                [
                    ("pas sekali / kebetulan", "art_time_clock", True),
                    ("kue manis", "art_food_cake", False),
                    ("berenang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u110_s1_p2_q2", "Susun kalimat berikut",
                "Ukuran sepatu baru ini pas sekali untuk saya pakai.",
                "这 双 新 鞋 的 尺码 我 穿 刚好",
                "Zhè shuāng xīn xié de chǐmǎ wǒ chuān gānghǎo",
                "这双新鞋的尺码我穿刚好。"
            ),
            make_match_pairs(
                "u110_s1_p2_q3", "u110_s1_p2_m1",
                [
                    ("刚好", "gānghǎo", "pas / kebetulan"),
                    ("好运", "hǎoyùn", "keberuntungan"),
                    ("尺码", "chǐmǎ", "ukuran pakaian"),
                    ("祝福", "zhùfú", "doa restu"),
                ]
            ),
            make_pinyin_keyboard("u110_s1_p2_q4", "刚好", "gānghǎo", "pas / kebetulan", "ganghao"),
            make_sentence_builder(
                "u110_s1_p2_q5", "Apa yang Anda dengar?",
                "Semoga ujian besok lancar dan membawa keberuntungan untukmu!",
                "祝 你 明天 考试 顺利 带 来 好运",
                "Zhù nǐ míngtiān kǎoshì shùnlì dài lái hǎoyùn",
                "祝你明天考试顺利，带来好运！",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s1_p2_q6", "Saat saya keluar rumah, kebetulan bertemu sahabat lama di jalan.",
                "我 刚 出门 刚好 在 路上 遇到 老朋友",
                "Wǒ gāng chūmén gānghǎo zài lùshang yùdào lǎopéngyou",
                "明天 下午 大家 一起 去 超市 买 水果",
                "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ",
                "昨天 晚上 天气 寒冷 外面 下 了 雪",
                "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě",
                "我刚出门，刚好在路上遇到老朋友。"
            ),
            make_picture_choice(
                "u110_s1_p2_q7", "好运", "hǎoyùn", "keberuntungan", "u110_s1_p2_o7",
                [
                    ("keberuntungan", "art_trophy_celebration", True),
                    ("tidur malam", "art_action_sleep", False),
                    ("roti pagi", "art_food_bread", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u110_s1_p2_q8", "好运", "hǎoyùn", "keberuntungan", "haoyun"),
            make_sentence_builder(
                "u110_s1_p2_q9", "Susun kalimat berikut",
                "Kerja keras yang konsisten sering kali mendatangkan keberuntungan.",
                "长期 努力 往往 能 为 我们 带来 好运",
                "Chángqī nǔlì wǎngwǎng néng wèi wǒmen dàilái hǎoyùn",
                "长期努力往往能为我们带来好运。"
            ),
            make_match_pairs(
                "u110_s1_p2_q10", "u110_s1_p2_m2",
                [
                    ("对象", "duìxiàng", "pasangan / sasaran"),
                    ("扶", "fú", "memapah"),
                    ("刚好", "gānghǎo", "kebetulan pas"),
                    ("好运", "hǎoyùn", "keberuntungan"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 好 (hào), 尽快, 靠, 靠近
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u110_s2_p1_q1", "好", "hào", "gemar belajar", "u110_s2_p1_o1",
                [
                    ("gemar belajar", "art_edu_study", True),
                    ("minum air", "art_action_drink", False),
                    ("kursi kayu", "art_fam_chair", False),
                    ("sepak bola", "art_sport_soccer", False),
                ]
            ),
            make_sentence_builder(
                "u110_s2_p1_q2", "Susun kalimat berikut",
                "Adik sangat gemar belajar dan rajin bertanya kepada guru.",
                "弟弟 从小 非常 好 学 喜欢 问 问题",
                "Dìdi cóngxiǎo fēicháng hào xué xǐhuan wèn wèntí",
                "弟弟从小非常好学，喜欢问问题。"
            ),
            make_match_pairs(
                "u110_s2_p1_q3", "u110_s2_p1_m1",
                [
                    ("好", "hào", "gemar / suka"),
                    ("尽快", "jǐnkuài", "secepat mungkin"),
                    ("好客", "hàokè", "ramah menjamu tamu"),
                    ("回复", "huífù", "membalas pesan"),
                ]
            ),
            make_pinyin_keyboard("u110_s2_p1_q4", "好", "hào", "gemar / suka", "hao"),
            make_sentence_builder(
                "u110_s2_p1_q5", "Apa yang Anda dengar?",
                "Setelah menerima pesan ini, tolong balas secepat mungkin.",
                "收到 这 条 消息 后 请 尽快 回复 我",
                "Shōudào zhè tiáo xiāoxi hòu qǐng jǐnkuài huífù wǒ",
                "收到这条消息后，请尽快回复我。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s2_p1_q6", "Keluarga paman sangat ramah dan senang menjamu tamu.",
                "叔叔 一家 非常 热情 好 客",
                "Shūshu yìjiā fēicháng rèqíng hào kè",
                "每 到 周末 她 都 去 游泳馆 练习 游泳",
                "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng",
                "今天 早上 天气 凉爽 适合 户外 跑步",
                "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù",
                "叔叔一家非常热情好客。"
            ),
            make_picture_choice(
                "u110_s2_p1_q7", "尽快", "jǐnkuài", "secepat mungkin", "u110_s2_p1_o7",
                [
                    ("secepat mungkin", "art_gram_speedometer", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja makan", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u110_s2_p1_q8", "尽快", "jǐnkuài", "secepat mungkin", "jinkuai"),
            make_sentence_builder(
                "u110_s2_p1_q9", "Susun kalimat berikut",
                "Kami akan secepat mungkin menyelesaikan perbaikan jalan ini.",
                "我们 会 尽快 完成 这 条 道路 的 维修",
                "Wǒmen huì jǐnkuài wánchéng zhè tiáo dàolù de wéixiū",
                "我们会尽快完成这条道路的维修。"
            ),
            make_match_pairs(
                "u110_s2_p1_q10", "u110_s2_p1_m2",
                [
                    ("好学", "hàoxué", "gemar belajar"),
                    ("尽快", "jǐnkuài", "sesegera mungkin"),
                    ("热情", "rèqíng", "hangat ramah"),
                    ("维修", "wéixiū", "perbaikan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u110_s2_p2_q1", "靠", "kào", "bersandar / mengandalkan", "u110_s2_p2_o1",
                [
                    ("bersandar / mengandalkan", "art_two_friends", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("nasi putih", "art_food_rice", False),
                    ("jaket", "art_cloth_coat", False),
                ]
            ),
            make_sentence_builder(
                "u110_s2_p2_q2", "Susun kalimat berikut",
                "Keberhasilan tim ini mengandalkan kerja sama semua anggota.",
                "团队 的 成功 靠 的 是 大家 的 合作",
                "Tuánduì de chénggōng kào de shì dàjiā de hézuò",
                "团队的成功靠的是大家的合作。"
            ),
            make_match_pairs(
                "u110_s2_p2_q3", "u110_s2_p2_m1",
                [
                    ("靠", "kào", "mengandalkan / sandar"),
                    ("靠近", "kàojìn", "mendekati / dekat"),
                    ("窗户", "chuānghu", "jendela"),
                    ("海边", "hǎibiān", "tepi pantai"),
                ]
            ),
            make_pinyin_keyboard("u110_s2_p2_q4", "靠", "kào", "mengandalkan / sandar", "kao"),
            make_sentence_builder(
                "u110_s2_p2_q5", "Apa yang Anda dengar?",
                "Rumah baru kami terletak sangat dekat dengan taman kota.",
                "我们 的 新家 非常 靠近 城市 公园",
                "Wǒmen de xīnjiā fēicháng kàojìn chéngshì gōngyuán",
                "我们的新家非常靠近城市公园。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s2_p2_q6", "Saat naik pesawat saya paling suka duduk dekat jendela.",
                "坐 飞机 时 我 最 喜欢 靠 窗 的 座位",
                "Zuò fēijī shí wǒ zuì xǐhuan kào chuāng de zuòwèi",
                "春天 的 花园 里 开 满 了 红色 玫瑰",
                "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui",
                "明天 下午 我们 打算 去 超市 买 牛奶",
                "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi",
                "坐飞机时我最喜欢靠窗的座位。"
            ),
            make_picture_choice(
                "u110_s2_p2_q7", "靠近", "kàojìn", "mendekati / di dekat", "u110_s2_p2_o7",
                [
                    ("mendekati / di dekat", "art_pos_front", True),
                    ("burung berkicau", "art_nature_bird", False),
                    ("berenang", "art_sport_swim", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u110_s2_p2_q8", "靠近", "kàojìn", "mendekati", "kaojin"),
            make_sentence_builder(
                "u110_s2_p2_q9", "Susun kalimat berikut",
                "Kapal layar perlahan mendekati dermaga pelabuhan.",
                "帆船 正在 慢慢 靠近 港口 码头",
                "Fānchuán zhèngzài mànmàn kàojìn gǎngkǒu mǎtóu",
                "帆船正在慢慢靠近港口码头。"
            ),
            make_match_pairs(
                "u110_s2_p2_q10", "u110_s2_p2_m2",
                [
                    ("好", "hào", "gemar / suka"),
                    ("尽快", "jǐnkuài", "secepat mungkin"),
                    ("靠", "kào", "mengandalkan"),
                    ("靠近", "kàojìn", "mendekati"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 良好, 密切, 陪伴, 前来
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u110_s3_p1_q1", "良好", "liánghǎo", "baik / positif", "u110_s3_p1_o1",
                [
                    ("baik / positif", "art_med_healthy", True),
                    ("kemeja", "art_cloth_shirt", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("restoran", "art_food_restaurant", False),
                ]
            ),
            make_sentence_builder(
                "u110_s3_p1_q2", "Susun kalimat berikut",
                "Membiasakan pola hidup sehat sejak kecil sangatlah baik.",
                "从小 养成 良好 的 生活 习惯 很 重要",
                "Cóngxiǎo yǎngchéng liánghǎo de shēnghuó xíguàn hěn zhòngyào",
                "从小养成良好的生活习惯很重要。"
            ),
            make_match_pairs(
                "u110_s3_p1_q3", "u110_s3_p1_m1",
                [
                    ("良好", "liánghǎo", "baik / positif"),
                    ("密切", "mìqiè", "erat / akrab"),
                    ("习惯", "xíguàn", "kebiasaan"),
                    ("联系", "liánxì", "hubungan / kontak"),
                ]
            ),
            make_pinyin_keyboard("u110_s3_p1_q4", "良好", "liánghǎo", "baik / positif", "lianghao"),
            make_sentence_builder(
                "u110_s3_p1_q5", "Apa yang Anda dengar?",
                "Kedua sekolah menjaga hubungan kerja sama yang sangat erat.",
                "两 所 学校 保持 着 密切 的 合作 关系",
                "Liǎng suǒ xuéxiào bǎochí zhe mìqiè de hézuò guānxi",
                "两所学校保持着密切的合作关系。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s3_p1_q6", "Kesehatan fisik berkaitan erat dengan olahraga rutin setiap hari.",
                "身体 健康 与 每天 锻炼 有 密切 关系",
                "Shēntǐ jiànkāng yǔ měitiān duànliàn yǒu mìqiè guānxi",
                "昨天 下午 我们 一起 去 电影院 看 电影",
                "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng",
                "今天 晚上 天气 晴朗 适合 在 户外 散步",
                "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù",
                "身体健康与每天锻炼有密切关系。"
            ),
            make_picture_choice(
                "u110_s3_p1_q7", "密切", "mìqiè", "erat / akrab", "u110_s3_p1_o7",
                [
                    ("erat / akrab", "art_rel_neighbor", True),
                    ("rok panjang", "art_cloth_skirt", False),
                    ("bandara", "art_tour_airport", False),
                    ("mi kuah", "art_food_noodles", False),
                ]
            ),
            make_pinyin_keyboard("u110_s3_p1_q8", "密切", "mìqiè", "erat / akrab", "miqie"),
            make_sentence_builder(
                "u110_s3_p1_q9", "Susun kalimat berikut",
                "Suasana belajar di kelas ini terasa sangat baik dan kondusif.",
                "我们 班 的 学习 氛围 一直 非常 良好",
                "Wǒmen bān de xuéxí fēnwéi yìzhí fēicháng liánghǎo",
                "我们班的学习氛围一直非常良好。"
            ),
            make_match_pairs(
                "u110_s3_p1_q10", "u110_s3_p1_m2",
                [
                    ("良好", "liánghǎo", "baik / kondusif"),
                    ("密切", "mìqiè", "erat terkait"),
                    ("氛围", "fēnwéi", "suasana"),
                    ("锻炼", "duànliàn", "berolahraga"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u110_s3_p2_q1", "陪伴", "péibàn", "menemani", "u110_s3_p2_o1",
                [
                    ("menemani", "art_fam_father", True),
                    ("buku catatan", "art_edu_notebook", False),
                    ("mandi", "art_clean_bath", False),
                    ("mobil", "art_trans_car", False),
                ]
            ),
            make_sentence_builder(
                "u110_s3_p2_q2", "Susun kalimat berikut",
                "Di akhir pekan ia selalu menyempatkan waktu menemani orang tua.",
                "周末 他 总是 抽出 时间 陪伴 父母",
                "Zhōumò tā zǒngshì chōuchū shíjiān péibàn fùmǔ",
                "周末他总是抽出时间陪伴父母。"
            ),
            make_match_pairs(
                "u110_s3_p2_q3", "u110_s3_p2_m1",
                [
                    ("陪伴", "péibàn", "menemani"),
                    ("前来", "qiánlái", "datang berkunjung"),
                    ("父母", "fùmǔ", "orang tua"),
                    ("参观", "cānguān", "berkunjung wisata"),
                ]
            ),
            make_pinyin_keyboard("u110_s3_p2_q4", "陪伴", "péibàn", "menemani", "peiban"),
            make_sentence_builder(
                "u110_s3_p2_q5", "Apa yang Anda dengar?",
                "Selamat datang kepada seluruh tamu yang hadir berkunjung hari ini.",
                "热烈 欢迎 各位 嘉宾 今日 前来 参观",
                "Rèliè huānyíng gèwèi jiābīn jīnrì qiánlái cānguān",
                "热烈欢迎各位嘉宾今日前来参观。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s3_p2_q6", "Banyak wisatawan dari luar kota datang berkunjung menikmati bunga.",
                "许多 外地 游客 慕名 前来 观赏 鲜花",
                "Xǔduō wàidì yóukè mùmíng qiánlái guānshǎng xiānhuā",
                "昨天 晚上 我们 在 书店 买了 三 本 书",
                "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū",
                "明天 上午 火车 准时 到达 北京 南站",
                "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn",
                "许多外地游客慕名前来观赏鲜花。"
            ),
            make_picture_choice(
                "u110_s3_p2_q7", "前来", "qiánlái", "datang berkunjung", "u110_s3_p2_o7",
                [
                    ("datang berkunjung", "art_tour_travel", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("celana", "art_cloth_pants", False),
                    ("tiket pesawat", "art_tour_flight_ticket", False),
                ]
            ),
            make_pinyin_keyboard("u110_s3_p2_q8", "前来", "qiánlái", "datang berkunjung", "qianlai"),
            make_sentence_builder(
                "u110_s3_p2_q9", "Susun kalimat berikut",
                "Terima kasih atas kehadiranmu yang menemani saya selama ini.",
                "感谢 你 这些 年 一直 温暖 陪伴 着 我",
                "Gǎnxiè nǐ zhèxiē nián yìzhí wēnnuǎn péibàn zhe wǒ",
                "感谢你这些年一直温暖陪伴着我。"
            ),
            make_match_pairs(
                "u110_s3_p2_q10", "u110_s3_p2_m2",
                [
                    ("良好", "liánghǎo", "baik"),
                    ("密切", "mìqiè", "erat"),
                    ("陪伴", "péibàn", "menemani"),
                    ("前来", "qiánlái", "datang hadir"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 亲, 亲朋好友, 亲人, 如同
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u110_s4_p1_q1", "亲", "qīn", "akrab / kerabat", "u110_s4_p1_o1",
                [
                    ("akrab / kerabat", "art_fam_grandmother", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("cangkir", "art_food_cup", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u110_s4_p1_q2", "Susun kalimat berikut",
                "Dua bersaudara itu sangat akrab dan jarang sekali bertengkar.",
                "兄弟 俩 感情 很 亲 从来 不 吵架",
                "Xiōngdì liǎ gǎnqíng hěn qīn cónglái bù chǎojià",
                "兄弟俩感情很亲，从来不吵架。"
            ),
            make_match_pairs(
                "u110_s4_p1_q3", "u110_s4_p1_m1",
                [
                    ("亲", "qīn", "akrab / kerabat"),
                    ("亲朋好友", "qīnpéng hǎoyǒu", "kerabat dan sahabat"),
                    ("春节", "Chūnjié", "Tahun Baru Imlek"),
                    ("团聚", "tuánjù", "berkumpul bersama"),
                ]
            ),
            make_pinyin_keyboard("u110_s4_p1_q4", "亲", "qīn", "akrab / kerabat", "qin"),
            make_sentence_builder(
                "u110_s4_p1_q5", "Apa yang Anda dengar?",
                "Saat hari raya, sanak saudara dan sahabat berkumpul merayakan bersama.",
                "过节 时 亲朋好友 欢聚 一堂 非常 热闹",
                "Guòjié shí qīnpénghǎoyǒu huānjù yìtáng fēicháng rènao",
                "过节时，亲朋好友欢聚一堂，非常热闹。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s4_p1_q6", "Di pesta pernikahan, kerabat dan sahabat mengirim doa restu hangat.",
                "婚礼 上 亲朋好友 纷纷 送 上 真诚 祝福",
                "Hūnlǐ shang qīnpénghǎoyǒu fēnfēn sòng shang zhēnchéng zhùfú",
                "因为 天气 非常 晴朗 大家 决定 去 爬山",
                "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān",
                "每天 早上 爷爷 都 在 公园 里 练 太极",
                "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí",
                "婚礼上，亲朋好友纷纷送上真诚祝福。"
            ),
            make_picture_choice(
                "u110_s4_p1_q7", "亲朋好友", "qīnpéng hǎoyǒu", "kerabat & sahabat", "u110_s4_p1_o7",
                [
                    ("kerabat & sahabat", "art_rel_wedding", True),
                    ("melukis", "art_hobby_painting", False),
                    ("cuaca panas", "art_weather_hot", False),
                    ("pensil", "art_edu_pen_pencil", False),
                ]
            ),
            make_pinyin_keyboard("u110_s4_p1_q8", "亲朋好友", "qīnpéng hǎoyǒu", "kerabat dan sahabat", "qinpenghaoyou"),
            make_sentence_builder(
                "u110_s4_p1_q9", "Susun kalimat berikut",
                "Ibu mencium pipi adik sebelum berangkat tidur malam.",
                "睡前 妈妈 温柔 地 亲 了 一下 宝宝",
                "Shuìqián māma wēnróu de qīn le yíxià bǎobao",
                "睡前妈妈温柔地亲了一下宝宝。"
            ),
            make_match_pairs(
                "u110_s4_p1_q10", "u110_s4_p1_m2",
                [
                    ("亲", "qīn", "akrab / mencium"),
                    ("亲朋好友", "qīnpéng hǎoyǒu", "saudara & teman"),
                    ("温柔", "wēnróu", "lembut penyayang"),
                    ("欢聚", "huānjù", "berkumpul gembira"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u110_s4_p2_q1", "亲人", "qīnrén", "sanak keluarga", "u110_s4_p2_o1",
                [
                    ("sanak keluarga", "art_fam_home", True),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("kalender", "art_calendar_clock", False),
                    ("hujan deras", "art_weather_rain", False),
                ]
            ),
            make_sentence_builder(
                "u110_s4_p2_q2", "Susun kalimat berikut",
                "Meskipun belajar di luar negeri, ia selalu merindukan keluarganya.",
                "虽然 在 国外 留学 他 很 想念 家乡 亲人",
                "Suīrán zài guówài liúxué tā hěn xiǎngniàn jiāxiāng qīnrén",
                "虽然在国外留学，他很想念家乡的亲人。"
            ),
            make_match_pairs(
                "u110_s4_p2_q3", "u110_s4_p2_m1",
                [
                    ("亲人", "qīnrén", "sanak keluarga"),
                    ("如同", "rútóng", "bagaikan / seperti"),
                    ("想念", "xiǎngniàn", "merindukan"),
                    ("家人", "jiārén", "anggota keluarga"),
                ]
            ),
            make_pinyin_keyboard("u110_s4_p2_q4", "亲人", "qīnrén", "sanak keluarga", "qinren"),
            make_sentence_builder(
                "u110_s4_p2_q5", "Apa yang Anda dengar?",
                "Kebaikan hatinya terasa hangat bagaikan sinar matahari musim semi.",
                "她 的 善良 如同 春天 温暖 的 阳光",
                "Tā de shànliáng rútóng chūntiān wēnnuǎn de yángguāng",
                "她的善良如同春天温暖的阳光。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s4_p2_q6", "Mereka saling menjaga dan akrab bagaikan keluarga sendiri.",
                "他们 互相 照顾 感情 如同 亲 兄弟",
                "Tāmen hùxiāng zhàogù gǎnqíng rútóng qīn xiōngdì",
                "今天 下午 同学们 在 操场 打 篮球",
                "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú",
                "这个 周末 全家 人 打算 去 海边 度假",
                "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià",
                "他们互相照顾，感情如同亲兄弟。"
            ),
            make_picture_choice(
                "u110_s4_p2_q7", "如同", "rútóng", "bagaikan / serupa", "u110_s4_p2_o7",
                [
                    ("bagaikan / serupa", "art_gram_compare_scale", True),
                    ("ujian sekolah", "art_edu_exam_test", False),
                    ("sekolah", "art_edu_school", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_pinyin_keyboard("u110_s4_p2_q8", "如同", "rútóng", "bagaikan / seperti", "rutong"),
            make_sentence_builder(
                "u110_s4_p2_q9", "Susun kalimat berikut",
                "Saat Tahun Baru, semua orang pulang berkumpul bersama keluarga.",
                "每逢 佳节 大家 都 盼望 与 亲人 团聚",
                "Měiféng jiājié dàjiā dōu pànwàng yǔ qīnrén tuánjù",
                "每逢佳节，大家都盼望与亲人团聚。"
            ),
            make_match_pairs(
                "u110_s4_p2_q10", "u110_s4_p2_m2",
                [
                    ("亲", "qīn", "akrab"),
                    ("亲朋好友", "qīnpéng hǎoyǒu", "kerabat & sahabat"),
                    ("亲人", "qīnrén", "keluarga"),
                    ("如同", "rútóng", "bagaikan"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 删, 同一, 围, 有助于
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u110_s5_p1_q1", "删", "shān", "menghapus berkas", "u110_s5_p1_o1",
                [
                    ("menghapus berkas", "art_digi_internet", True),
                    ("olahraga gym", "art_sport_fitness", False),
                    ("cuaca hujan", "art_weather_rain", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_sentence_builder(
                "u110_s5_p1_q2", "Susun kalimat berikut",
                "Saya tanpa sengaja menghapus foto lama itu dari ponsel.",
                "我 不 小心 把 那 张 旧 照片 删 了",
                "Wǒ bù xiǎoxīn bǎ nà zhāng jiù zhàopiàn shān le",
                "我不小心把那张旧照片删了。"
            ),
            make_match_pairs(
                "u110_s5_p1_q3", "u110_s5_p1_m1",
                [
                    ("删", "shān", "menghapus"),
                    ("同一", "tóngyī", "sama / satu kesatuan"),
                    ("照片", "zhàopiàn", "foto"),
                    ("目标", "mùbiāo", "tujuan / target"),
                ]
            ),
            make_pinyin_keyboard("u110_s5_p1_q4", "删", "shān", "menghapus", "shan"),
            make_sentence_builder(
                "u110_s5_p1_q5", "Apa yang Anda dengar?",
                "Kami berdua ternyata berasal dari universitas yang sama.",
                "我们 俩 原来 毕业 于 同一 所 大学",
                "Wǒmen liǎ yuánlái bìyè yú tóngyī suǒ dàxué",
                "我们俩原来毕业于同一所大学。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s5_p1_q6", "Seluruh tim bekerja keras demi mewujudkan tujuan yang sama.",
                "全 队 成员 为了 同一 目标 共同 努力",
                "Quán duì chéngyuán wèile tóngyī mùbiāo gòngtóng nǔlì",
                "昨天 晚上 我们 在 餐厅 吃了 牛肉面",
                "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn",
                "明天 早上 请 提前 十分钟 到达 车站",
                "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn",
                "全队成员为了同一目标共同努力。"
            ),
            make_picture_choice(
                "u110_s5_p1_q7", "同一", "tóngyī", "sama / satu tim", "u110_s5_p1_o7",
                [
                    ("sama / satu tim", "art_edu_classroom", True),
                    ("makan siang", "art_action_eat", False),
                    ("jam dinding", "art_time_clock", False),
                    ("kereta api", "art_trans_train", False),
                ]
            ),
            make_pinyin_keyboard("u110_s5_p1_q8", "同一", "tóngyī", "sama / identik", "tongyi"),
            make_sentence_builder(
                "u110_s5_p1_q9", "Susun kalimat berikut",
                "Tolong hapus kalimat yang berulang di dalam naskah ini.",
                "请 把 文章 里 重复 的 句子 删 掉",
                "Qǐng bǎ wénzhāng lǐ chóngfù de jùzi shān diào",
                "请把文章里重复的句子删掉。"
            ),
            make_match_pairs(
                "u110_s5_p1_q10", "u110_s5_p1_m2",
                [
                    ("删掉", "shāndiào", "menghapus habis"),
                    ("同一", "tóngyī", "sama / serupa"),
                    ("毕业", "bìyè", "lulus kuliah"),
                    ("重复", "chóngfù", "berulang"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u110_s5_p2_q1", "围", "wéi", "duduk melingkar", "u110_s5_p2_o1",
                [
                    ("duduk melingkar", "art_fam_table", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("guru", "art_person_guru", False),
                    ("cuaca cerah", "art_weather_sunny", False),
                ]
            ),
            make_sentence_builder(
                "u110_s5_p2_q2", "Susun kalimat berikut",
                "Seluruh keluarga duduk melingkar di meja menikmati makan malam.",
                "全家人 围 坐 在 桌 旁 吃 团圆饭",
                "Quánjiārén wéi zuò zài zhuō páng chī tuányuánfàn",
                "全家人围坐在桌旁吃团圆饭。"
            ),
            make_match_pairs(
                "u110_s5_p2_q3", "u110_s5_p2_m1",
                [
                    ("围", "wéi", "mengelilingi / melingkar"),
                    ("有助于", "yǒuzhùyú", "bermanfaat bagi"),
                    ("阅读", "yuèdú", "membaca"),
                    ("团圆饭", "tuányuánfàn", "makan reuni"),
                ]
            ),
            make_pinyin_keyboard("u110_s5_p2_q4", "围", "wéi", "mengelilingi", "wei"),
            make_sentence_builder(
                "u110_s5_p2_q5", "Apa yang Anda dengar?",
                "Sering membaca buku bermanfaat untuk memperluas wawasan kita.",
                "多 读书 有助于 开阔 我们 的 视野",
                "Duō dúshū yǒuzhùyú kāikuò wǒmen de shìyě",
                "多读书有助于开阔我们的视野。",
                is_listening=True
            ),
            make_sentence_choice(
                "u110_s5_p2_q6", "Berjalan santai usai makan sangat bermanfaat bagi kesehatan tubuh.",
                "饭后 散步 非常 有助于 身体 健康",
                "Fànhòu sànbù fēicháng yǒuzhùyú shēntǐ jiànkāng",
                "公园 里面 的 小鸟 在 树枝 上 唱歌",
                "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē",
                "明天 早上 我们 一起 去 图书馆 复习",
                "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí",
                "饭后散步非常有助于身体健康。"
            ),
            make_picture_choice(
                "u110_s5_p2_q7", "有助于", "yǒuzhùyú", "bermanfaat bagi", "u110_s5_p2_o7",
                [
                    ("bermanfaat bagi", "art_eval_trophy", True),
                    ("perjalanan wisata", "art_tour_travel", False),
                    ("istirahat", "art_med_bed_rest", False),
                    ("menghormat", "art_etq_bow", False),
                ]
            ),
            make_pinyin_keyboard("u110_s5_p2_q8", "有助于", "yǒuzhùyú", "bermanfaat bagi", "youzhuyu"),
            make_sentence_builder(
                "u110_s5_p2_q9", "Susun kalimat berikut",
                "Komunikasi yang jujur membantu menyelesaikan kesalahpahaman.",
                "坦诚 沟通 有助于 及时 化解 误会",
                "Tǎnchéng gōutōng yǒuzhùyú jíshí huàjiě wùhuì",
                "坦诚沟通有助于及时化解误会。"
            ),
            make_match_pairs(
                "u110_s5_p2_q10", "u110_s5_p2_m2",
                [
                    ("删", "shān", "menghapus"),
                    ("同一", "tóngyī", "sama"),
                    ("围", "wéi", "melingkar"),
                    ("有助于", "yǒuzhùyú", "bermanfaat bagi"),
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
// BAB 110 (NEW HSK 5) - STAGE {stage_num}: Persahabatan, Kekerabatan & Solidaritas
// =========================================================================

val bab110Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab110Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab110Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
