#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 108 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 108: Kecemasan, Penyesalan & Duka Mendalam (忧虑遗憾与悲伤心境)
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
    # STAGE 1: 拆, 超, 丢失, 冻
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u108_s1_p1_q1", "拆", "chāi", "membuka paket / bongkar", "u108_s1_p1_o1",
                [
                    ("membuka paket / bongkar", "art_etq_gift", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("sepatu", "art_cloth_shoes", False),
                    ("hujan deras", "art_weather_rain", False),
                ]
            ),
            make_sentence_builder(
                "u108_s1_p1_q2", "Susun kalimat berikut",
                "Adik tidak sabar membuka kotak hadiah ulang tahunnya.",
                "妹妹 迫不及待 地 拆 开 了 礼物 盒",
                "Mèimei pòbùjídài de chāi kāi le lǐwù hé",
                "妹妹迫不及待地拆开了礼物盒。"
            ),
            make_match_pairs(
                "u108_s1_p1_q3", "u108_s1_p1_m1",
                [
                    ("拆", "chāi", "membongkar / membuka"),
                    ("超", "chāo", "melampaui / melebihi"),
                    ("速度", "sùdù", "kecepatan"),
                    ("礼物", "lǐwù", "hadiah"),
                ]
            ),
            make_pinyin_keyboard("u108_s1_p1_q4", "拆", "chāi", "membongkar / membuka", "chai"),
            make_sentence_builder(
                "u108_s1_p1_q5", "Apa yang Anda dengar?",
                "Jumlah pendaftar lomba tahun ini melampaui seribu orang.",
                "今年 报名 参加 比赛 的 人数 超 了 一千",
                "Jīnnián bàomíng cānjiā bǐsài de rénshù chāo le yìqiān",
                "今年报名参加比赛的人数超了一千。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s1_p1_q6", "Saat menyetir di jalan tol, jangan pernah melampaui batas kecepatan.",
                "高速 公路 开车 绝对 不要 超 速",
                "Gāosù gōnglù kāichē juéduì búyào chāo sù",
                "周末 下午 我们 准备 去 公园 散步",
                "Zhōumò xiàwǔ wǒmen zhǔnbèi qù gōngyuán sànbù",
                "昨天 晚上 妈妈 做 了 一 桌 好 菜",
                "Zuótiān wǎnshang māma zuò le yì zhuō hǎo cài",
                "高速公路开车绝对不要超速。"
            ),
            make_picture_choice(
                "u108_s1_p1_q7", "超", "chāo", "melampaui batas", "u108_s1_p1_o7",
                [
                    ("melampaui batas", "art_gram_speedometer", True),
                    ("paspor", "art_tour_passport", False),
                    ("teh hangat", "art_food_tea", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u108_s1_p1_q8", "超", "chāo", "melampaui", "chao"),
            make_sentence_builder(
                "u108_s1_p1_q9", "Susun kalimat berikut",
                "Bangunan tua di tepi jalan itu sudah dibongkar kemarin.",
                "路边 那 座 旧 房子 昨天 被 拆 了",
                "Lùbiān nà zuò jiù fángzi zuótiān bèi chāi le",
                "路边那座旧房子昨天被拆了。"
            ),
            make_match_pairs(
                "u108_s1_p1_q10", "u108_s1_p1_m2",
                [
                    ("拆开", "chāikāi", "membuka bungkus"),
                    ("超速", "chāosù", "ngebut / lewat batas"),
                    ("人数", "rénshù", "jumlah orang"),
                    ("旧房", "jiùfáng", "rumah tua"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u108_s1_p2_q1", "丢失", "diūshī", "hilang / kehilangan", "u108_s1_p2_o1",
                [
                    ("hilang / kehilangan", "art_cloth_bag", True),
                    ("kue manis", "art_food_cake", False),
                    ("berenang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u108_s1_p2_q2", "Susun kalimat berikut",
                "Saat bepergian, jaga baik-baik paspor agar tidak hilang.",
                "出门 旅游 要 保管 好 护照 防止 丢失",
                "Chūmén lǚyóu yào bǎoguǎn hǎo hùzhào fángzhǐ diūshī",
                "出门旅游要保管好护照，防止丢失。"
            ),
            make_match_pairs(
                "u108_s1_p2_q3", "u108_s1_p2_m1",
                [
                    ("丢失", "diūshī", "hilang / kehilangan"),
                    ("冻", "dòng", "membeku / kedinginan"),
                    ("保管", "bǎoguǎn", "menjaga simpan"),
                    ("手套", "shǒutào", "sarung tangan"),
                ]
            ),
            make_pinyin_keyboard("u108_s1_p2_q4", "丢失", "diūshī", "hilang / kehilangan", "diushi"),
            make_sentence_builder(
                "u108_s1_p2_q5", "Apa yang Anda dengar?",
                "Di luar angin sangat kencang, tanganku hampir membeku.",
                "外面 风 太 大 我 的 手 都 快 冻 僵 了",
                "Wàimiàn fēng tài dà wǒ de shǒu dōu kuài dòng jiāng le",
                "外面风太大，我的手都快冻僵了。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s1_p2_q6", "Suhu di bawah nol derajat membuat permukaan danau membeku.",
                "零下 十 度 让 湖面 彻底 冻 住 了",
                "Língxià shí dù ràng húmiàn chèdǐ dòng zhù le",
                "今天 早上 阳光 照耀 着 整个 校园",
                "Jīntiān zǎoshang yángguāng zhàoyào zhe zhěnggè xiàoyuán",
                "我们 明天 上午 要 去 机场 接 朋友",
                "Wǒmen míngtiān shàngwǔ yào qù jīchǎng jiē péngyou",
                "零下十度让湖面彻底冻住了。"
            ),
            make_picture_choice(
                "u108_s1_p2_q7", "冻", "dòng", "kedinginan / membeku", "u108_s1_p2_o7",
                [
                    ("kedinginan / membeku", "art_weather_cold", True),
                    ("tidur malam", "art_action_sleep", False),
                    ("roti pagi", "art_food_bread", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u108_s1_p2_q8", "冻", "dòng", "membeku / kedinginan", "dong"),
            make_sentence_builder(
                "u108_s1_p2_q9", "Susun kalimat berikut",
                "Polisi berhasil menemukan kembali dompetnya yang hilang.",
                "警察 帮 他 找回 了 丢失 的 钱包",
                "Jǐngchá bāng tā zhǎohuí le diūshī de qiánbāo",
                "警察帮他找回了丢失的钱包。"
            ),
            make_match_pairs(
                "u108_s1_p2_q10", "u108_s1_p2_m2",
                [
                    ("拆", "chāi", "membongkar"),
                    ("超", "chāo", "melampaui"),
                    ("丢失", "diūshī", "hilang"),
                    ("冻", "dòng", "membeku / dingin"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 剪刀, 看望, 可怕, 泪
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u108_s2_p1_q1", "剪刀", "jiǎndāo", "gunting", "u108_s2_p1_o1",
                [
                    ("gunting", "art_edu_pen_pencil", True),
                    ("minum air", "art_action_drink", False),
                    ("kursi kayu", "art_fam_chair", False),
                    ("sepak bola", "art_sport_soccer", False),
                ]
            ),
            make_sentence_builder(
                "u108_s2_p1_q2", "Susun kalimat berikut",
                "Tolong berikan gunting itu, saya ingin memotong kertas merah.",
                "请 把 那 把 剪刀 递 给 我 剪 纸",
                "Qǐng bǎ nà bǎ jiǎndāo dì gěi wǒ jiǎn zhǐ",
                "请把那把剪刀递给我剪纸。"
            ),
            make_match_pairs(
                "u108_s2_p1_q3", "u108_s2_p1_m1",
                [
                    ("剪刀", "jiǎndāo", "gunting"),
                    ("看望", "kànwàng", "menjenguk"),
                    ("外婆", "wàipó", "nenek"),
                    ("剪纸", "jiǎnzhǐ", "seni gunting kertas"),
                ]
            ),
            make_pinyin_keyboard("u108_s2_p1_q4", "剪刀", "jiǎndāo", "gunting", "jiandao"),
            make_sentence_builder(
                "u108_s2_p1_q5", "Apa yang Anda dengar?",
                "Akhir pekan kami pergi ke rumah sakit menjenguk guru.",
                "周末 我们 一起 去 医院 看望 老师",
                "Zhōumò wǒmen yìqǐ qù yīyuàn kànwàng lǎoshī",
                "周末我们一起去医院看望老师。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s2_p1_q6", "Setiap liburan ia selalu pulang kampung menjenguk kakek nenek.",
                "每 到 假期 他 都 回 老家 看望 爷爷 奶奶",
                "Měi dào jiàqī tā dōu huí lǎojiā kànwàng yéye nǎinai",
                "每 到 周末 她 都 去 游泳馆 练习 游泳",
                "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng",
                "今天 早上 天气 凉爽 适合 户外 跑步",
                "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù",
                "每到假期他都回老家看望爷爷奶奶。"
            ),
            make_picture_choice(
                "u108_s2_p1_q7", "看望", "kànwàng", "menjenguk kerabat", "u108_s2_p1_o7",
                [
                    ("menjenguk kerabat", "art_rel_care", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja makan", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u108_s2_p1_q8", "看望", "kànwàng", "menjenguk", "kanwang"),
            make_sentence_builder(
                "u108_s2_p1_q9", "Susun kalimat berikut",
                "Hati-hati saat menggunakan gunting agar tangan tidak terluka.",
                "使用 剪刀 时 要 小心 不要 伤 到 手",
                "Shǐyòng jiǎndāo shí yào xiǎoxīn búyào shāng dào shǒu",
                "使用剪刀时要小心，不要伤到手。"
            ),
            make_match_pairs(
                "u108_s2_p1_q10", "u108_s2_p1_m2",
                [
                    ("剪刀", "jiǎndāo", "gunting"),
                    ("看望", "kànwàng", "mengunjungi"),
                    ("假期", "jiàqī", "masa liburan"),
                    ("医院", "yīyuàn", "rumah sakit"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u108_s2_p2_q1", "可怕", "kěpà", "menakutkan / mengerikan", "u108_s2_p2_o1",
                [
                    ("menakutkan / mengerikan", "art_mod_wrong", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("nasi putih", "art_food_rice", False),
                    ("jaket", "art_cloth_coat", False),
                ]
            ),
            make_sentence_builder(
                "u108_s2_p2_q2", "Susun kalimat berikut",
                "Badai semalam terdengar sangat mengerikan bagi anak-anak.",
                "昨晚 的 暴风雨 听 起来 非常 可怕",
                "Zuówǎn de bàofēngyǔ tīng qǐlái fēicháng kěpà",
                "昨晚的暴风雨听起来非常可怕。"
            ),
            make_match_pairs(
                "u108_s2_p2_q3", "u108_s2_p2_m1",
                [
                    ("可怕", "kěpà", "mengerikan"),
                    ("泪", "lèi", "air mata"),
                    ("失败", "shībài", "kegagalan"),
                    ("感动", "gǎndòng", "terharu"),
                ]
            ),
            make_pinyin_keyboard("u108_s2_p2_q4", "可怕", "kěpà", "menakutkan", "kepa"),
            make_sentence_builder(
                "u108_s2_p2_q5", "Apa yang Anda dengar?",
                "Mendengar berita mengharukan itu, ia meneteskan air mata.",
                "听到 这个 感人 故事 她 流 下 了 泪",
                "Tīngdào zhège gǎnrén gùshi tā liú xià le lèi",
                "听到这个感人的故事，她流下了泪。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s2_p2_q6", "Kegagalan tidak mengerikan, yang mengerikan adalah kehilangan keberanian.",
                "失败 并 不 可怕 可怕 的 是 失去 勇气",
                "Shībài bìng bù kěpà kěpà de shì shīqù yǒngqì",
                "春天 的 花园 里 开 满 了 红色 玫瑰",
                "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui",
                "明天 下午 我们 打算 去 超市 买 牛奶",
                "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi",
                "失败并不可怕，可怕的是失去勇气。"
            ),
            make_picture_choice(
                "u108_s2_p2_q7", "泪", "lèi", "air mata", "u108_s2_p2_o7",
                [
                    ("air mata", "art_body_face", True),
                    ("burung berkicau", "art_nature_bird", False),
                    ("berenang", "art_sport_swim", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u108_s2_p2_q8", "泪", "lèi", "air mata", "lei"),
            make_sentence_builder(
                "u108_s2_p2_q9", "Susun kalimat berikut",
                "Ia menyeka air mata lalu tersenyum menghadapi masa depan.",
                "她 擦干 泪 微笑 着 面对 未来",
                "Tā cāgān lèi wēixiào zhe miànduì wèilái",
                "她擦干泪，微笑着面对未来。"
            ),
            make_match_pairs(
                "u108_s2_p2_q10", "u108_s2_p2_m2",
                [
                    ("剪刀", "jiǎndāo", "gunting"),
                    ("看望", "kànwàng", "menjenguk"),
                    ("可怕", "kěpà", "menakutkan"),
                    ("泪", "lèi", "air mata"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 泪水, 哪怕, 普及, 洒
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u108_s3_p1_q1", "泪水", "lèishuǐ", "linangan air mata", "u108_s3_p1_o1",
                [
                    ("linangan air mata", "art_med_headache", True),
                    ("kemeja", "art_cloth_shirt", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("restoran", "art_food_restaurant", False),
                ]
            ),
            make_sentence_builder(
                "u108_s3_p1_q2", "Susun kalimat berikut",
                "Air mata kebahagiaan membasahi pipinya saat juara diumumkan.",
                "夺冠 那 一刻 激动 的 泪水 湿润 了 眼眶",
                "Duóguàn nà yíkè jīdòng de lèishuǐ shīrùn le yǎnkuàng",
                "夺冠那一刻，激动的泪水湿润了眼眶。"
            ),
            make_match_pairs(
                "u108_s3_p1_q3", "u108_s3_p1_m1",
                [
                    ("泪水", "lèishuǐ", "linangan air mata"),
                    ("哪怕", "nǎpà", "meskipun / sekalipun"),
                    ("坚持", "jiānchí", "bertahan teguh"),
                    ("困难", "kùnnan", "kesulitan"),
                ]
            ),
            make_pinyin_keyboard("u108_s3_p1_q4", "泪水", "lèishuǐ", "linangan air mata", "leishui"),
            make_sentence_builder(
                "u108_s3_p1_q5", "Apa yang Anda dengar?",
                "Sekalipun jalannya sulit, kami tetap melangkah maju.",
                "哪怕 前路 很 难 我们 也 要 坚持 前行",
                "Nǎpà qiánlù hěn nán wǒmen yě yào jiānchí qiánxíng",
                "哪怕前路很难，我们也要坚持前行。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s3_p1_q6", "Meskipun hanya ada sedikit harapan, kita tetap patut mencoba.",
                "哪怕 只有 一点 希望 我们 也 应该 尝试",
                "Nǎpà zhǐyǒu yìdiǎn xīwàng wǒmen yě yīnggāi chángshì",
                "昨天 下午 我们 一起 去 电影院 看 电影",
                "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng",
                "今天 晚上 天气 晴朗 适合 在 户外 散步",
                "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù",
                "哪怕只有一点希望，我们也应该尝试。"
            ),
            make_picture_choice(
                "u108_s3_p1_q7", "哪怕", "nǎpà", "meskipun / tetap maju", "u108_s3_p1_o7",
                [
                    ("meskipun / tetap maju", "art_sport_running", True),
                    ("rok panjang", "art_cloth_skirt", False),
                    ("bandara", "art_tour_airport", False),
                    ("mi kuah", "art_food_noodles", False),
                ]
            ),
            make_pinyin_keyboard("u108_s3_p1_q8", "哪怕", "nǎpà", "meskipun / sekalipun", "napa"),
            make_sentence_builder(
                "u108_s3_p1_q9", "Susun kalimat berikut",
                "Air matanya tidak dapat ditahan saat berpisah di stasiun.",
                "在 车站 告别 时 她 忍不住 流 下 泪水",
                "Zài chēzhàn gàobié shí tā rěnbuzhù liú xià lèishuǐ",
                "在车站告别时，她忍不住流下泪水。"
            ),
            make_match_pairs(
                "u108_s3_p1_q10", "u108_s3_p1_m2",
                [
                    ("泪水", "lèishuǐ", "air mata"),
                    ("哪怕", "nǎpà", "sekalipun"),
                    ("告别", "gàobié", "berpamitan"),
                    ("希望", "xīwàng", "harapan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u108_s3_p2_q1", "普及", "pǔjí", "menyebarluaskan", "u108_s3_p2_o1",
                [
                    ("menyebarluaskan", "art_digi_internet", True),
                    ("buku catatan", "art_edu_notebook", False),
                    ("mandi", "art_clean_bath", False),
                    ("mobil", "art_trans_car", False),
                ]
            ),
            make_sentence_builder(
                "u108_s3_p2_q2", "Susun kalimat berikut",
                "Ponsel pintar kini sudah tersebar luas ke seluruh pelosok.",
                "智能 手机 如今 已经 在 各地 广泛 普及",
                "Zhìnéng shǒujī rújīn yǐjīng zài gèdì guǎngfàn pǔjí",
                "智能手机如今已经在各地广泛普及。"
            ),
            make_match_pairs(
                "u108_s3_p2_q3", "u108_s3_p2_m1",
                [
                    ("普及", "pǔjí", "mempopulerkan"),
                    ("洒", "sǎ", "memercikkan / tumpah"),
                    ("科学", "kēxué", "sains / ilmu"),
                    ("阳光", "yángguāng", "sinar matahari"),
                ]
            ),
            make_pinyin_keyboard("u108_s3_p2_q4", "普及", "pǔjí", "menyebarluaskan", "puji"),
            make_sentence_builder(
                "u108_s3_p2_q5", "Apa yang Anda dengar?",
                "Hati-hati memegang cangkir, jangan sampai tehnya tumpah.",
                "端 茶杯 要 小心 别 把 茶水 洒 出来",
                "Duān chábēi yào xiǎoxīn bié bǎ cháshuǐ sǎ chūlái",
                "端茶杯要小心，别把茶水洒出来。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s3_p2_q6", "Sinar matahari pagi menyebar hangat ke atas halaman rumah.",
                "清晨 的 阳光 温暖 地 洒 在 院子 里",
                "Qīngchén de yángguāng wēnnuǎn de sǎ zài yuànzi lǐ",
                "昨天 晚上 我们 在 书店 买了 三 本 书",
                "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū",
                "明天 上午 火车 准时 到达 北京 南站",
                "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn",
                "清晨的阳光温暖地洒在院子里。"
            ),
            make_picture_choice(
                "u108_s3_p2_q7", "洒", "sǎ", "memercikkan / tumpah", "u108_s3_p2_o7",
                [
                    ("memercikkan / tumpah", "art_food_water", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("celana", "art_cloth_pants", False),
                    ("tiket pesawat", "art_tour_flight_ticket", False),
                ]
            ),
            make_pinyin_keyboard("u108_s3_p2_q8", "洒", "sǎ", "memercikkan", "sa"),
            make_sentence_builder(
                "u108_s3_p2_q9", "Susun kalimat berikut",
                "Sekolah giat menyebarluaskan pengetahuan kesehatan bagi siswa.",
                "学校 积极 向 学生 普及 健康 知识",
                "Xuéxiào jījí xiàng xuésheng pǔjí jiànkāng zhīshi",
                "学校积极向学生普及健康知识。"
            ),
            make_match_pairs(
                "u108_s3_p2_q10", "u108_s3_p2_m2",
                [
                    ("泪水", "lèishuǐ", "linangan air mata"),
                    ("哪怕", "nǎpà", "meskipun"),
                    ("普及", "pǔjí", "menyebarluaskan"),
                    ("洒", "sǎ", "memercik / tumpah"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 深入, 失误, 损失, 痛苦
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u108_s4_p1_q1", "深入", "shēnrù", "mendalam / teliti", "u108_s4_p1_o1",
                [
                    ("mendalam / teliti", "art_edu_study", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("cangkir", "art_food_cup", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u108_s4_p1_q2", "Susun kalimat berikut",
                "Tim peneliti melakukan riset mendalam terhadap masalah ini.",
                "团队 对 这个 问题 进行 了 深入 研究",
                "Tuánduì duì zhège wèntí jìnxíng le shēnrù yánjiū",
                "团队对这个问题进行了深入研究。"
            ),
            make_match_pairs(
                "u108_s4_p1_q3", "u108_s4_p1_m1",
                [
                    ("深入", "shēnrù", "mendalam"),
                    ("失误", "shīwù", "kesalahan / kelalaian"),
                    ("研究", "yánjiū", "penelitian"),
                    ("检查", "jiǎnchá", "memeriksa"),
                ]
            ),
            make_pinyin_keyboard("u108_s4_p1_q4", "深入", "shēnrù", "mendalam", "shenru"),
            make_sentence_builder(
                "u108_s4_p1_q5", "Apa yang Anda dengar?",
                "Periksa data dengan teliti agar terhindar dari kesalahan kerja.",
                "认真 核对 数据 避免 工作 出现 失误",
                "Rènzhēn héduì shùjù bìmiǎn gōngzuò chūxiàn shīwù",
                "认真核对数据，避免工作出现失误。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s4_p1_q6", "Karena satu kesalahan kecil, tim hampir kehilangan poin penting.",
                "因为 一 次 小 失误 球队 差点 丢 分",
                "Yīnwèi yí cì xiǎo shīwù qiúduì chàdiǎn diū fēn",
                "因为 天气 非常 晴朗 大家 决定 去 爬山",
                "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān",
                "每天 早上 爷爷 都 在 公园 里 练 太极",
                "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí",
                "因为一次小失误，球队差点丢分。"
            ),
            make_picture_choice(
                "u108_s4_p1_q7", "失误", "shīwù", "kesalahan / keliru", "u108_s4_p1_o7",
                [
                    ("kesalahan / keliru", "art_log_question", True),
                    ("melukis", "art_hobby_painting", False),
                    ("kakek", "art_fam_grandfather", False),
                    ("cuaca panas", "art_weather_hot", False),
                ]
            ),
            make_pinyin_keyboard("u108_s4_p1_q8", "失误", "shīwù", "kesalahan", "shiwu"),
            make_sentence_builder(
                "u108_s4_p1_q9", "Susun kalimat berikut",
                "Melalui diskusi ini pemahaman kami menjadi lebih mendalam.",
                "通过 讨论 我们 对 文化 了解 更 深入",
                "Tōngguò tǎolùn wǒmen duì wénhuà liǎojiě gèng shēnrù",
                "通过讨论，我们对文化的了解更深入了。"
            ),
            make_match_pairs(
                "u108_s4_p1_q10", "u108_s4_p1_m2",
                [
                    ("深入", "shēnrù", "menyeluruh"),
                    ("失误", "shīwù", "kekeliruan"),
                    ("避免", "bìmiǎn", "menghindari"),
                    ("了解", "liǎojiě", "memahami"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u108_s4_p2_q1", "损失", "sǔnshī", "kerugian", "u108_s4_p2_o1",
                [
                    ("kerugian", "art_yuan_currency", True),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("kalender", "art_calendar_clock", False),
                    ("piala", "art_eval_trophy", False),
                ]
            ),
            make_sentence_builder(
                "u108_s4_p2_q2", "Susun kalimat berikut",
                "Banjir bandang kemarin menimbulkan kerugian ekonomi yang besar.",
                "这场 洪水 给 当地 造成 了 严重 损失",
                "Zhèchǎng hóngshuǐ gěi dāngdì zàochéng le yánzhòng sǔnshī",
                "这场洪水给当地造成了严重损失。"
            ),
            make_match_pairs(
                "u108_s4_p2_q3", "u108_s4_p2_m1",
                [
                    ("损失", "sǔnshī", "kerugian"),
                    ("痛苦", "tòngkǔ", "menderita / sakit"),
                    ("减少", "jiǎnshǎo", "mengurangi"),
                    ("安慰", "ānwèi", "menghibur"),
                ]
            ),
            make_pinyin_keyboard("u108_s4_p2_q4", "损失", "sǔnshī", "kerugian", "sunshi"),
            make_sentence_builder(
                "u108_s4_p2_q5", "Apa yang Anda dengar?",
                "Saat mengalami masa sulit dan penderitaan, sahabat selalu menemani.",
                "在 最 痛苦 的 时候 朋友 一直 陪伴 我",
                "Zài zuì tòngkǔ de shíhou péngyou yìzhí péibàn wǒ",
                "在最痛苦的时候，朋友一直陪伴着我。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s4_p2_q6", "Langkah pencegahan dini dapat mengurangi kerugian seminimal mungkin.",
                "提前 做好 准备 可以 尽量 减少 损失",
                "Tíqián zuòhǎo zhǔnbèi kěyǐ jǐnliàng jiǎnshǎo sǔnshī",
                "今天 下午 同学们 在 操场 打 篮球",
                "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú",
                "这个 周末 全家 人 打算 去 海边 度假",
                "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià",
                "提前做好准备可以尽量减少损失。"
            ),
            make_picture_choice(
                "u108_s4_p2_q7", "痛苦", "tòngkǔ", "sakit / menderita", "u108_s4_p2_o7",
                [
                    ("sakit / menderita", "art_med_bed_rest", True),
                    ("ujian sekolah", "art_edu_exam_test", False),
                    ("sekolah", "art_edu_school", False),
                    ("rumah", "art_fam_home", False),
                ]
            ),
            make_pinyin_keyboard("u108_s4_p2_q8", "痛苦", "tòngkǔ", "menderita / sakit", "tongku"),
            make_sentence_builder(
                "u108_s4_p2_q9", "Susun kalimat berikut",
                "Dokter berusaha meringankan rasa sakit pasien dengan telaten.",
                "医生 尽力 减轻 病人 身体 的 痛苦",
                "Yīshēng jìnlì jiǎnqīng bìngrén shēntǐ de tòngkǔ",
                "医生尽力减轻病人身体的痛苦。"
            ),
            make_match_pairs(
                "u108_s4_p2_q10", "u108_s4_p2_m2",
                [
                    ("深入", "shēnrù", "mendalam"),
                    ("失误", "shīwù", "kesalahan"),
                    ("损失", "sǔnshī", "kerugian"),
                    ("痛苦", "tòngkǔ", "penderitaan"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 消失, 眼泪, 遗憾, 愿望
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u108_s5_p1_q1", "消失", "xiāoshī", "menghilang / lenyap", "u108_s5_p1_o1",
                [
                    ("menghilang / lenyap", "art_pos_out", True),
                    ("olahraga gym", "art_sport_fitness", False),
                    ("cuaca hujan", "art_weather_rain", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_sentence_builder(
                "u108_s5_p1_q2", "Susun kalimat berikut",
                "Setelah matahari terbit, kabut tebal perlahan menghilang.",
                "太阳 升起 后 大雾 慢慢 消失 了",
                "Tàiyáng shēngqǐ hòu dàwù mànmàn xiāoshī le",
                "太阳升起后，大雾慢慢消失了。"
            ),
            make_match_pairs(
                "u108_s5_p1_q3", "u108_s5_p1_m1",
                [
                    ("消失", "xiāoshī", "menghilang"),
                    ("眼泪", "yǎnlèi", "air mata"),
                    ("大雾", "dàwù", "kabut tebal"),
                    ("微笑", "wēixiào", "tersenyum"),
                ]
            ),
            make_pinyin_keyboard("u108_s5_p1_q4", "消失", "xiāoshī", "menghilang", "xiaoshi"),
            make_sentence_builder(
                "u108_s5_p1_q5", "Apa yang Anda dengar?",
                "Mendengar lagu lama itu, air matanya tak tertahankan mengalir.",
                "听到 这 首 老歌 她 流 下 了 眼泪",
                "Tīngdào zhè shǒu lǎogē tā liú xià le yǎnlèi",
                "听到这首老歌，她流下了眼泪。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s5_p1_q6", "Dengan perawatan yang baik, gejala sakit itu segera menghilang.",
                "经过 及时 治疗 病痛 很快 就 消失 了",
                "Jīngguò jíshí zhìliáo bìngtòng hěnkuài jiù xiāoshī le",
                "昨天 晚上 我们 在 餐厅 吃了 牛肉面",
                "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn",
                "明天 早上 请 提前 十分钟 到达 车站",
                "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn",
                "经过及时治疗，病痛很快就消失了。"
            ),
            make_picture_choice(
                "u108_s5_p1_q7", "眼泪", "yǎnlèi", "air mata", "u108_s5_p1_o7",
                [
                    ("air mata", "art_body_face", True),
                    ("makan siang", "art_action_eat", False),
                    ("jam dinding", "art_time_clock", False),
                    ("ruang kelas", "art_edu_classroom", False),
                ]
            ),
            make_pinyin_keyboard("u108_s5_p1_q8", "眼泪", "yǎnlèi", "air mata", "yanlei"),
            make_sentence_builder(
                "u108_s5_p1_q9", "Susun kalimat berikut",
                "Jangan menangis lagi, cepat usap air matamu.",
                "别 难过 了 快 把 眼泪 擦 干 吧",
                "Bié nánguò le kuài bǎ yǎnlèi cā gān ba",
                "别难过了，快把眼泪擦干吧。"
            ),
            make_match_pairs(
                "u108_s5_p1_q10", "u108_s5_p1_m2",
                [
                    ("消失", "xiāoshī", "lenyap / hilang"),
                    ("眼泪", "yǎnlèi", "tetes air mata"),
                    ("治疗", "zhìliáo", "pengobatan"),
                    ("难过", "nánguò", "sedih"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u108_s5_p2_q1", "遗憾", "yíhàn", "penyesalan / disayangkan", "u108_s5_p2_o1",
                [
                    ("penyesalan / disayangkan", "art_person_single", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("guru", "art_person_guru", False),
                    ("cuaca cerah", "art_weather_sunny", False),
                ]
            ),
            make_sentence_builder(
                "u108_s5_p2_q2", "Susun kalimat berikut",
                "Sungguh disayangkan kamu tidak sempat menghadiri konser malam ini.",
                "真 遗憾 你 没 能 参加 今晚 的 音乐会",
                "Zhēn yíhàn nǐ méi néng cānjiā jīnwǎn de yīnyuèhuì",
                "真遗憾，你没能参加今晚的音乐会。"
            ),
            make_match_pairs(
                "u108_s5_p2_q3", "u108_s5_p2_m1",
                [
                    ("遗憾", "yíhàn", "penyesalan"),
                    ("愿望", "yuànwàng", "harapan / impian"),
                    ("实现", "shíxiàn", "mewujudkan"),
                    ("美好", "měihǎo", "indah"),
                ]
            ),
            make_pinyin_keyboard("u108_s5_p2_q4", "遗憾", "yíhàn", "penyesalan", "yihan"),
            make_sentence_builder(
                "u108_s5_p2_q5", "Apa yang Anda dengar?",
                "Semoga semua harapan indahmu tahun ini dapat terwujud.",
                "祝 你 今年 所有 美好 的 愿望 都 实现",
                "Zhù nǐ jīnnián suǒyǒu měihǎo de yuànwàng dōu shíxiàn",
                "祝你今年所有美好的愿望都能实现。",
                is_listening=True
            ),
            make_sentence_choice(
                "u108_s5_p2_q6", "Berusaha sekuat tenaga hari ini agar tidak meninggalkan penyesalan.",
                "现在 全力 努力 就 不会 留下 遗憾",
                "Xiànzài quánlì nǔlì jiù búhuì liúxià yíhàn",
                "公园 里面 的 小鸟 在 树枝 上 唱歌",
                "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē",
                "明天 早上 我们 一起 去 图书馆 复习",
                "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí",
                "现在全力努力，就不会留下遗憾。"
            ),
            make_picture_choice(
                "u108_s5_p2_q7", "愿望", "yuànwàng", "harapan / impian", "u108_s5_p2_o7",
                [
                    ("harapan / impian", "art_gram_future", True),
                    ("perjalanan wisata", "art_tour_travel", False),
                    ("piala lomba", "art_eval_trophy", False),
                    ("menghormat", "art_etq_bow", False),
                ]
            ),
            make_pinyin_keyboard("u108_s5_p2_q8", "愿望", "yuànwàng", "harapan / impian", "yuanwang"),
            make_sentence_builder(
                "u108_s5_p2_q9", "Susun kalimat berikut",
                "Harapan terbesarnya adalah berkeliling dunia bersama keluarga.",
                "他 最大 的 愿望 是 带 家人 环游 世界",
                "Tā zuìdà de yuànwàng shì dài jiārén huányóu shìjiè",
                "他最大的愿望是带家人环游世界。"
            ),
            make_match_pairs(
                "u108_s5_p2_q10", "u108_s5_p2_m2",
                [
                    ("消失", "xiāoshī", "menghilang"),
                    ("眼泪", "yǎnlèi", "air mata"),
                    ("遗憾", "yíhàn", "penyesalan"),
                    ("愿望", "yuànwàng", "harapan"),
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
// BAB 108 (NEW HSK 5) - STAGE {stage_num}: Kecemasan, Penyesalan & Duka Mendalam
// =========================================================================

val bab108Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab108Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab108Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
