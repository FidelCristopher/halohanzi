#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 73 Kotlin Data Files (Stage 1 to Stage 5)
BAB 73: Perusahaan, Pasar & Pemasaran (企业运营、市场竞争与营销)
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
# STAGE 1: Fondasi Kosakata Inti Bab 73 (饼干, 操场, 低于, 点头)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u73_s1_p1_q1", "饼干", "bǐnggān", "biskuit", "u73_s1_p1_opt1",
            [
                ("biskuit", "art_food_bread", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u73_s1_p1_q2", "Susun kalimat berikut",
            "Biskuit rendah gula buatan perusahaan ini sangat diminati di pasar.",
            "这家 公司 生产 的 低糖 饼干 很 受 市场 欢迎",
            "Zhèjiā gōngsī shēngchǎn de dītáng bǐnggān hěn shòu shìchǎng huānyíng",
            "这家公司生产的低糖饼干很受市场欢迎。"
        ),
        make_match_pairs(
            "u73_s1_p1_q3", "u73_s1_p1_m3",
            [
                ("饼干", "bǐnggān", "biskuit"),
                ("操场", "cāochǎng", "lapangan olahraga"),
                ("生产", "shēngchǎn", "memproduksi"),
                ("跑步", "pǎobù", "berlari"),
            ]
        ),
        make_pinyin_keyboard("u73_s1_p1_q4", "饼干", "bǐnggān", "biskuit / kue kering", "binggan"),
        make_sentence_builder(
            "u73_s1_p1_q5", "Apa yang Anda dengar?",
            "Setiap pagi banyak siswa berlari berolahraga di lapangan sekolah.",
            "每天 早晨 许多 学生 在 学校 操场 上 跑步",
            "Měitiān zǎochen xǔduō xuésheng zài xuéxiào cāochǎng shang pǎobù",
            "每天早晨许多学生在学校操场上跑步。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s1_p1_q6",
            "Kemasan biskuit merek baru ini dirancang sangat menarik dan rapi.",
            "这款 新 品牌 饼干 的 包装 设计 很 精美 。",
            "Zhèkuǎn xīn pǐnpái bǐnggān de bāozhuāng shèjì hěn jīngměi .",
            "这座 老 公园 湖边 的 柳树 风景 很 迷人 。",
            "Zhèzuò lǎo gōngyuán húbiān de liǔshù fēngjǐng hěn mírén .",
            "这趟 早 班次 地铁 的 乘客 数量 很 庞大 。",
            "Zhètàng zǎo bāncì dìtiě de chéngkè shùliàng hěn pángdà .",
            "这款新品牌饼干的包装设计很精美。"
        ),
        make_picture_choice(
            "u73_s1_p1_q7", "操场", "cāochǎng", "lapangan olahraga", "u73_s1_p1_opt7",
            [
                ("lapangan olahraga", "art_sport_soccer", True),
                ("bandara", "art_tour_airport", False),
                ("kue", "art_food_cake", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u73_s1_p1_q8", "操场", "cāochǎng", "lapangan olahraga", "caochang"),
        make_sentence_builder(
            "u73_s1_p1_q9", "Susun kalimat berikut",
            "Sore ini pekan olahraga kampus dibuka di lapangan utama.",
            "今天 下午 校园 运动会 在 大 操场 举行",
            "Jīntiān xiàwǔ xiàoyuán yùndònghuì zài dà cāochǎng jǔxíng",
            "今天下午校园运动会在大操场举行。"
        ),
        make_match_pairs(
            "u73_s1_p1_q10", "u73_s1_p1_m10",
            [
                ("饼干", "bǐnggān", "biskuit"),
                ("操场", "cāochǎng", "lapangan olahraga"),
                ("品牌", "pǐnpái", "merek"),
                ("包装", "bāozhuāng", "kemasan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u73_s1_p2_q1", "低于", "dīyú", "lebih rendah dari", "u73_s1_p2_opt1",
            [
                ("lebih rendah dari", "art_pos_down", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_sentence_builder(
            "u73_s1_p2_q2", "Susun kalimat berikut",
            "Harga jual produk ini jauh lebih rendah dari rata-rata pasar.",
            "这款 商品 的 售价 明显 低于 市场 平均 价",
            "Zhèkuǎn shāngpǐn de shòujià míngxiǎn dīyú shìchǎng píngjūn jià",
            "这款商品的售价明显低于市场平均价。"
        ),
        make_match_pairs(
            "u73_s1_p2_q3", "u73_s1_p2_m3",
            [
                ("低于", "dīyú", "lebih rendah dari"),
                ("点头", "diǎntóu", "mengangguk"),
                ("同意", "tóngyì", "setuju"),
                ("平均", "píngjūn", "rata-rata"),
            ]
        ),
        make_pinyin_keyboard("u73_s1_p2_q4", "低于", "dīyú", "lebih rendah dari", "diyu"),
        make_sentence_builder(
            "u73_s1_p2_q5", "Apa yang Anda dengar?",
            "Mendengar usulan pemasaran tersebut, manajer tersenyum sambil mengangguk setuju.",
            "听完 营销 方案 后 经理 微笑 着 点头 表示 同意",
            "Tīngwán yíngxiāo fāng'àn hòu jīnglǐ wēixiào zhe diǎntóu biǎoshì tóngyì",
            "听完营销方案后，经理微笑着点头表示同意。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s1_p2_q6",
            "Suhu dingin malam ini diperkirakan turun di bawah nol derajat.",
            "今天 夜间 的 气温 预计 低于 零度 。",
            "Jīntiān yèjiān de qìwēn yùjì dīyú língdù .",
            "明天 上午 的 航班 准时 降落 首都 。",
            "Míngtiān shàngwǔ de hángbān zhǔnshí jiàngluò shǒudū .",
            "周末 公园 的 花朵 盛开 非常 鲜艳 。",
            "Zhōumò gōngyuán de huāduǒ shèngkāi fēicháng xiānyàn .",
            "今天夜间的气温预计低于零度。"
        ),
        make_picture_choice(
            "u73_s1_p2_q7", "点头", "diǎntóu", "mengangguk", "u73_s1_p2_opt7",
            [
                ("mengangguk", "art_body_face", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_pinyin_keyboard("u73_s1_p2_q8", "点头", "diǎntóu", "mengangguk", "diantou"),
        make_sentence_builder(
            "u73_s1_p2_q9", "Susun kalimat berikut",
            "Saat bertemu rekan di lorong dia selalu mengangguk menyapa ramah.",
            "在 走廊 遇见 同事 时 她 总是 礼貌 点头 问好",
            "Zài zǒuláng yùjiàn tóngshì shí tā zǒngshì lǐmào diǎntóu wènhǎo",
            "在走廊遇见同事时她总是礼貌点头问好。"
        ),
        make_match_pairs(
            "u73_s1_p2_q10", "u73_s1_p2_m10",
            [
                ("饼干", "bǐnggān", "biskuit"),
                ("操场", "cāochǎng", "lapangan"),
                ("低于", "dīyú", "lebih rendah dari"),
                ("点头", "diǎntóu", "mengangguk"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 73 (多样, 放弃, 广告, 获得)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u73_s2_p1_q1", "多样", "duōyàng", "beragam / bervariasi", "u73_s2_p1_opt1",
            [
                ("beragam / bervariasi", "art_hobby_painting", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_sentence_builder(
            "u73_s2_p1_q2", "Susun kalimat berikut",
            "Gaya desain produk kami beragam untuk memenuhi berbagai kebutuhan pasar.",
            "我们 产品 款式 多样 能 满足 不同 市场 需求",
            "Wǒmen chǎnpǐn kuǎnshì duōyàng néng mǎnzú bùtóng shìchǎng xūqiú",
            "我们产品款式多样，能满足不同市场需求。"
        ),
        make_match_pairs(
            "u73_s2_p1_q3", "u73_s2_p1_m3",
            [
                ("多样", "duōyàng", "beragam / bervariasi"),
                ("放弃", "fàngqì", "menyerah"),
                ("款式", "kuǎnshì", "model / gaya"),
                ("坚持", "jiānchí", "bertahan / tekun"),
            ]
        ),
        make_pinyin_keyboard("u73_s2_p1_q4", "多样", "duōyàng", "beragam / bervariasi", "duoyang"),
        make_sentence_builder(
            "u73_s2_p1_q5", "Apa yang Anda dengar?",
            "Meskipun persaingan pasar ketat kami tidak pernah menyerah berinovasi.",
            "虽然 市场 竞争 激烈 但 我们 从未 放弃 创新",
            "Suīrán shìchǎng jìngzhēng jīliè dàn wǒmen cóngwèi fàngqì chuàngxīn",
            "虽然市场竞争激烈，但我们从未放弃创新。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s2_p1_q6",
            "Jangan mudah menyerah saat menghadapi kesulitan dalam merintis usaha.",
            "创业 遇到 困难 时 千万 不要 轻易 放弃 。",
            "Chuàngyè yùdào kùnnan shí qiānwàn búyào qīngyì fàngqì .",
            "周末 逛街 购物 时 记得 带上 环保 袋子 。",
            "Zhōumò guàngjiē gòuwù shí jìde dàishàng huánbǎo dàizi .",
            "晚上 回家 休息 时 顺便 买些 新鲜 水果 。",
            "Wǎnshang huíjiā xiūxi shí shùnbiàn mǎixiē xīnxiān shuǐguǒ .",
            "创业遇到困难时千万不要轻易放弃。"
        ),
        make_picture_choice(
            "u73_s2_p1_q7", "放弃", "fàngqì", "menyerah", "u73_s2_p1_opt7",
            [
                ("menyerah", "art_weather_rain", True),
                ("tas", "art_cloth_bag", False),
                ("kereta", "art_trans_train", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_pinyin_keyboard("u73_s2_p1_q8", "放弃", "fàngqì", "menyerah", "fangqi"),
        make_sentence_builder(
            "u73_s2_p1_q9", "Susun kalimat berikut",
            "Cara promosi daring zaman sekarang semakin beragam dan kreatif.",
            "如今 网络 营销 的 形式 越来越 丰富 多样",
            "Rújīn wǎngluò yíngxiāo de xíngshì yuèláiyuè fēngfù duōyàng",
            "如今网络营销的形式越来越丰富多样。"
        ),
        make_match_pairs(
            "u73_s2_p1_q10", "u73_s2_p1_m10",
            [
                ("多样", "duōyàng", "beragam"),
                ("放弃", "fàngqì", "menyerah"),
                ("创业", "chuàngyè", "merintis usaha"),
                ("营销", "yíngxiāo", "pemasaran"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u73_s2_p2_q1", "广告", "guǎnggào", "iklan", "u73_s2_p2_opt1",
            [
                ("iklan", "art_digi_camera", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u73_s2_p2_q2", "Susun kalimat berikut",
            "Iklan kreatif ini membantu merek cepat dikenal oleh konsumen muda.",
            "这则 创意 广告 让 品牌 迅速 受到 年轻人 关注",
            "Zhèzé chuàngyì guǎnggào ràng pǐnpái xùnsù shòudào niánqīngrén guānzhù",
            "这则创意广告让品牌迅速受到年轻人关注。"
        ),
        make_match_pairs(
            "u73_s2_p2_q3", "u73_s2_p2_m3",
            [
                ("广告", "guǎnggào", "iklan"),
                ("获得", "huòdé", "memperoleh / meraih"),
                ("好评", "hǎopíng", "ulasan positif"),
                ("消费者", "xiāofèizhě", "konsumen"),
            ]
        ),
        make_pinyin_keyboard("u73_s2_p2_q4", "广告", "guǎnggào", "iklan", "guanggao"),
        make_sentence_builder(
            "u73_s2_p2_q5", "Apa yang Anda dengar?",
            "Produk baru ini meraih ulasan sangat positif dari para konsumen.",
            "这款 新 产品 获得 了 广大 消费者 的 一致 好评",
            "Zhèkuǎn xīn chǎnpǐn huòdé le guǎngdà xiāofèizhě de yízhì hǎopíng",
            "这款新产品获得了广大消费者的一致好评。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s2_p2_q6",
            "Perusahaan kami memenangkan penghargaan inovasi industri tahun ini.",
            "我们 公司 获得 了 今年 的 行业 创新 大奖 。",
            "Wǒmen gōngsī huòdé le jīnnián de hángyè chuàngxīn dàjiǎng .",
            "我们 学校 修建 了 一座 崭新 的 室内 泳池 。",
            "Wǒmen xuéxiào xiūjiàn le yízuò zhǎnxīn de shìnèi yǒngchí .",
            "我们 家庭 计划 在 暑假 前往 海南 度假 。",
            "Wǒmen jiātíng jìhuà zài shǔjià qiánwǎng Hǎinán dùjià .",
            "我们公司获得了今年的行业创新大奖。"
        ),
        make_picture_choice(
            "u73_s2_p2_q7", "获得", "huòdé", "memperoleh / meraih", "u73_s2_p2_opt7",
            [
                ("memperoleh / meraih", "art_eval_trophy", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u73_s2_p2_q8", "获得", "huòdé", "memperoleh / meraih", "huode"),
        make_sentence_builder(
            "u73_s2_p2_q9", "Susun kalimat berikut",
            "Iklan yang jujur dan informatif lebih dipercaya oleh pelanggan.",
            "真实 客观 的 广告 更 能 赢得 顾客 信任",
            "Zhēnshí kèguān de guǎnggào gèng néng yíngdé gùkè xìnrèn",
            "真实客观的广告更能赢得顾客信任。"
        ),
        make_match_pairs(
            "u73_s2_p2_q10", "u73_s2_p2_m10",
            [
                ("多样", "duōyàng", "beragam"),
                ("放弃", "fàngqì", "menyerah"),
                ("广告", "guǎnggào", "iklan"),
                ("获得", "huòdé", "memperoleh"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 73 (竞争, 生意, 市场, 酸奶)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u73_s3_p1_q1", "竞争", "jìngzhēng", "bersaing / kompetisi", "u73_s3_p1_opt1",
            [
                ("bersaing / kompetisi", "art_sport_running", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u73_s3_p1_q2", "Susun kalimat berikut",
            "Persaingan sehat mendorong perusahaan terus meningkatkan mutu layanan.",
            "良性 竞争 促使 企业 不断 提升 服务 质量",
            "Liángxìng jìngzhēng cùshǐ qǐyè búduàn tíshēng fúwù zhìliàng",
            "良性竞争促使企业不断提升服务质量。"
        ),
        make_match_pairs(
            "u73_s3_p1_q3", "u73_s3_p1_m3",
            [
                ("竞争", "jìngzhēng", "bersaing / kompetisi"),
                ("生意", "shēngyi", "bisnis / dagang"),
                ("企业", "qǐyè", "perusahaan"),
                ("红火", "hónghuo", "ramai / maju pesat"),
            ]
        ),
        make_pinyin_keyboard("u73_s3_p1_q4", "竞争", "jìngzhēng", "bersaing / kompetisi", "jingzheng"),
        make_sentence_builder(
            "u73_s3_p1_q5", "Apa yang Anda dengar?",
            "Bisnis kedai teh miliknya semakin hari semakin ramai dan laris.",
            "他 经营 的 茶馆 生意 越 做 越 红火",
            "Tā jīngyíng de cháguǎn shēngyi yuè zuò yuè hónghuo",
            "他经营的茶馆生意越做越红火。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s3_p1_q6",
            "Dalam berbisnis kejujuran adalah modal utama untuk berkembang panjang.",
            "做 生意 最 重要 的 就是 讲究 诚实 守信 。",
            "Zuò shēngyi zuì zhòngyào de jiùshì jiǎngjiu chéngshí shǒuxìn .",
            "去 旅游 最 开心 的 就是 品尝 当地 美食 。",
            "Qù lǚyóu zuì kāixīn de jiùshì pǐncháng dāngdì měishí .",
            "学 汉语 最 有效 的 就是 每天 大声 朗读 。",
            "Xué Hànyǔ zuì yǒuxiào de jiùshì měitiān dàshēng lǎngdú .",
            "做生意最重要的就是讲究诚实守信。"
        ),
        make_picture_choice(
            "u73_s3_p1_q7", "生意", "shēngyi", "bisnis / dagang", "u73_s3_p1_opt7",
            [
                ("bisnis / dagang", "art_work_office", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u73_s3_p1_q8", "生意", "shēngyi", "bisnis / dagang", "shengyi"),
        make_sentence_builder(
            "u73_s3_p1_q9", "Susun kalimat berikut",
            "Kita harus meningkatkan daya saing inti produk di pasar global.",
            "企业 要 提高 产品 在 国际 上 的 竞争 力",
            "Qǐyè yào tígāo chǎnpǐn zài guójì shang de jìngzhēng lì",
            "企业要提高产品在国际上的竞争力。"
        ),
        make_match_pairs(
            "u73_s3_p1_q10", "u73_s3_p1_m10",
            [
                ("竞争", "jìngzhēng", "bersaing"),
                ("生意", "shēngyi", "bisnis / dagang"),
                ("经营", "jīngyíng", "mengelola usaha"),
                ("诚信", "chéngxìn", "kejujuran / integritas"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u73_s3_p2_q1", "市场", "shìchǎng", "pasar", "u73_s3_p2_opt1",
            [
                ("pasar", "art_shop_mall", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u73_s3_p2_q2", "Susun kalimat berikut",
            "Seiring perkembangan ekonomi, permintaan pasar terus meningkat pesat.",
            "随着 经济 发展 消费 市场 需求 不断 扩大",
            "Suízhe jīngjì fāzhǎn xiāofèi shìchǎng xūqiú búduàn kuòdà",
            "随着经济发展，消费市场需求不断扩大。"
        ),
        make_match_pairs(
            "u73_s3_p2_q3", "u73_s3_p2_m3",
            [
                ("市场", "shìchǎng", "pasar"),
                ("酸奶", "suānnǎi", "yogurt"),
                ("扩大", "kuòdà", "memperluas"),
                ("健康", "jiànkāng", "sehat"),
            ]
        ),
        make_pinyin_keyboard("u73_s3_p2_q4", "市场", "shìchǎng", "pasar", "shichang"),
        make_sentence_builder(
            "u73_s3_p2_q5", "Apa yang Anda dengar?",
            "Minuman yogurt rasa buah alami ini sangat digemari pembeli.",
            "这款 天然 果味 酸奶 在 超市 销量 非常 高",
            "Zhèkuǎn tiānrán guǒwèi suānnǎi zài chāoshì xiāoliàng fēicháng gāo",
            "这款天然果味酸奶在超市销量非常高。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s3_p2_q6",
            "Pagi ini saya minum segelas yogurt segar sambil makan roti.",
            "今天 早上 我 喝 了 一杯 新鲜 酸奶 配 面包 。",
            "Jīntiān zǎoshang wǒ hē le yìbēi xīnxiān suānnǎi pèi miànbāo .",
            "今天 中午 我 去 了 一趟 邮局 寄送 快递 。",
            "Jīntiān zhōngwǔ wǒ qù le yítàng yóujú jìsòng kuàidì .",
            "今天 晚上 我 写 了 一篇 中文 读书 日记 。",
            "Jīntiān wǎnshang wǒ xiě le yìpiān Zhōngwén dúshū rìjì .",
            "今天早上我喝了一杯新鲜酸奶配面包。"
        ),
        make_picture_choice(
            "u73_s3_p2_q7", "酸奶", "suānnǎi", "yogurt", "u73_s3_p2_opt7",
            [
                ("yogurt", "art_food_cup", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("istirahat sakit", "art_med_bed_rest", False),
            ]
        ),
        make_pinyin_keyboard("u73_s3_p2_q8", "酸奶", "suānnǎi", "yogurt", "suannai"),
        make_sentence_builder(
            "u73_s3_p2_q9", "Susun kalimat berikut",
            "Tim pemasaran sedang meneliti tren konsumen di pasar anak muda.",
            "营销 团队 正在 调研 年轻人 的 消费 市场",
            "Yíngxiāo tuánduì zhèngzài diàoyán niánqīngrén de xiāofèi shìchǎng",
            "营销团队正在调研年轻人的消费市场。"
        ),
        make_match_pairs(
            "u73_s3_p2_q10", "u73_s3_p2_m10",
            [
                ("竞争", "jìngzhēng", "bersaing"),
                ("生意", "shēngyi", "bisnis"),
                ("市场", "shìchǎng", "pasar"),
                ("酸奶", "suānnǎi", "yogurt"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 73 (提供, 推, 吸引, 小伙子)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u73_s4_p1_q1", "提供", "tígōng", "menyediakan / menawarkan", "u73_s4_p1_opt1",
            [
                ("menyediakan / menawarkan", "art_rel_care", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u73_s4_p1_q2", "Susun kalimat berikut",
            "Perusahaan kami menyediakan layanan purnajual berkualitas tinggi bagi pelanggan.",
            "我们 公司 为 客户 提供 优质 的 售后 服务",
            "Wǒmen gōngsī wèi kèhù tígōng yōuzhì de shòuhòu fúwù",
            "我们公司为客户提供优质的售后服务。"
        ),
        make_match_pairs(
            "u73_s4_p1_q3", "u73_s4_p1_m3",
            [
                ("提供", "tígōng", "menyediakan"),
                ("推", "tuī", "mendorong"),
                ("优质", "yōuzhì", "bermutu tinggi"),
                ("购物车", "gòuwùchē", "troli belanja"),
            ]
        ),
        make_pinyin_keyboard("u73_s4_p1_q4", "提供", "tígōng", "menyediakan / menawarkan", "tigong"),
        make_sentence_builder(
            "u73_s4_p1_q5", "Apa yang Anda dengar?",
            "Ibu mendorong troli belanja sambil memilih sayuran segar di supermarket.",
            "妈妈 推着 购物车 在 超市 里 挑选 新鲜 蔬菜",
            "Māma tuīzhe gòuwùchē zài chāoshì li tiāoxuǎn xīnxiān shūcài",
            "妈妈推着购物车在超市里挑选新鲜蔬菜。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s4_p1_q6",
            "Hotel ini menyediakan sarapan gratis dan jaringan internet cepat.",
            "这家 酒店 为 住客 提供 免费 早餐 和 网络 。",
            "Zhèjiā jiǔdiàn wèi zhùkè tígōng miǎnfèi zǎocān hé wǎngluò .",
            "这座 机场 每天 都有 国际 航班 起飞 降落 。",
            "Zhèzuò jīchǎng měitiān dōuyǒu guójì hángbān qǐfēi jiàngluò .",
            "这位 教授 正在 教室 讲解 古代 历史 故事 。",
            "Zhèwèi jiàoshòu zhèngzài jiàoshì jiǎngjiě gǔdài lìshǐ gùshi .",
            "这家酒店为住客提供免费早餐和网络。"
        ),
        make_picture_choice(
            "u73_s4_p1_q7", "推", "tuī", "mendorong", "u73_s4_p1_opt7",
            [
                ("mendorong", "art_pos_front", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u73_s4_p1_q8", "推", "tuī", "mendorong", "tui"),
        make_sentence_builder(
            "u73_s4_p1_q9", "Susun kalimat berikut",
            "Tolong dorong pintu kaca ini pelan-pelan untuk masuk ke ruangan.",
            "请 轻轻 推 开 这扇 玻璃门 进入 展厅",
            "Qǐng qīngqīng tuī kāi zhèshàn bōlimén jìnrù zhǎntīng",
            "请轻轻推开这扇玻璃门进入展厅。"
        ),
        make_match_pairs(
            "u73_s4_p1_q10", "u73_s4_p1_m10",
            [
                ("提供", "tígōng", "menyediakan"),
                ("推", "tuī", "mendorong"),
                ("展厅", "zhǎntīng", "ruang pameran"),
                ("售后", "shòuhòu", "purnajual"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u73_s4_p2_q1", "吸引", "xīyǐn", "menarik minat", "u73_s4_p2_opt1",
            [
                ("menarik minat", "art_trophy_celebration", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u73_s4_p2_q2", "Susun kalimat berikut",
            "Desain unik gerai ini menarik banyak pengunjung untuk mampir.",
            "这家 店 独特 的 设计 吸引 了 众多 顾客",
            "Zhèjiā diàn dútè de shèjì xīyǐn le zhòngduō gùkè",
            "这家店独特的设计吸引了众多顾客。"
        ),
        make_match_pairs(
            "u73_s4_p2_q3", "u73_s4_p2_m3",
            [
                ("吸引", "xīyǐn", "menarik minat"),
                ("小伙子", "xiǎohuǒzi", "pemuda / anak muda"),
                ("独特", "dútè", "unik"),
                ("能干", "nénggàn", "cakap / terampil"),
            ]
        ),
        make_pinyin_keyboard("u73_s4_p2_q4", "吸引", "xīyǐn", "menarik minat", "xiyin"),
        make_sentence_builder(
            "u73_s4_p2_q5", "Apa yang Anda dengar?",
            "Pemuda yang baru masuk tim pemasaran ini sungguh rajin dan cakap.",
            "市场部 新来 的 这位 小伙子 既 勤快 又 能干",
            "Shìchǎngbù xīnlái de zhèwèi xiǎohuǒzi jì qínkuài yòu nénggàn",
            "市场部新来的这位小伙子既勤快又能干。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s4_p2_q6",
            "Pemuda bersemangat itu merintis bisnis ekspor dengan penuh keyakinan.",
            "这个 有 干劲 的 小伙子 充满 信心 地 创业 。",
            "Zhège yǒu gànjìn de xiǎohuǒzi chōngmǎn xìnxīn de chuàngyè .",
            "这位 爱 读书 的 爷爷 戴着 眼镜 看 报纸 。",
            "Zhèwèi ài dúshū de yéye dàizhe yǎnjìng kàn bàozhǐ .",
            "那只 白 颜色 的 小猫 趴在 窗台 晒 太阳 。",
            "Nàzhī bái yánsè de xiǎomāo pāzài chuāngtái shài tàiyáng .",
            "这个有干劲的小伙子充满信心地创业。"
        ),
        make_picture_choice(
            "u73_s4_p2_q7", "小伙子", "xiǎohuǒzi", "pemuda / anak muda", "u73_s4_p2_opt7",
            [
                ("pemuda / anak muda", "art_person_single", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u73_s4_p2_q8", "小伙子", "xiǎohuǒzi", "pemuda / anak muda", "xiaohuozi"),
        make_sentence_builder(
            "u73_s4_p2_q9", "Susun kalimat berikut",
            "Promosi akhir tahun ini berhasil menarik ribuan pembeli baru.",
            "这次 年底 促销 活动 吸引 了 许多 新 买家",
            "Zhècì niándǐ cùxiāo huódòng xīyǐn le xǔduō xīn mǎijiā",
            "这次年底促销活动吸引了许多新买家。"
        ),
        make_match_pairs(
            "u73_s4_p2_q10", "u73_s4_p2_m10",
            [
                ("提供", "tígōng", "menyediakan"),
                ("推", "tuī", "mendorong"),
                ("吸引", "xīyǐn", "menarik minat"),
                ("小伙子", "xiǎohuǒzi", "pemuda"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 73 (亚洲, 有着, 赚, 最终)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u73_s5_p1_q1", "亚洲", "Yàzhōu", "Asia", "u73_s5_p1_opt1",
            [
                ("Asia", "art_tour_travel", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u73_s5_p1_q2", "Susun kalimat berikut",
            "Produk perusahaan kami sudah dipasarkan luas ke berbagai negara Asia.",
            "我们 公司 的 产品 远销 亚洲 多个 国家",
            "Wǒmen gōngsī de chǎnpǐn yuǎnxiāo Yàzhōu duōge guójiā",
            "我们公司的产品远销亚洲多个国家。"
        ),
        make_match_pairs(
            "u73_s5_p1_q3", "u73_s5_p1_m3",
            [
                ("亚洲", "Yàzhōu", "Asia"),
                ("有着", "yǒuzhe", "memiliki"),
                ("悠久", "yōujiǔ", "panjang / bersejarah"),
                ("贸易", "màoyì", "perdagangan"),
            ]
        ),
        make_pinyin_keyboard("u73_s5_p1_q4", "亚洲", "Yàzhōu", "Asia", "yazhou"),
        make_sentence_builder(
            "u73_s5_p1_q5", "Apa yang Anda dengar?",
            "Merek teh tradisional ini memiliki sejarah lebih dari seratus tahun.",
            "这个 传统 茶叶 品牌 有着 超过 百年 的 历史",
            "Zhège chuántǒng cháyè pǐnpái yǒuzhe chāoguò bǎinián de lìshǐ",
            "这个传统茶叶品牌有着超过百年的历史。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s5_p1_q6",
            "Pasar e-commerce di kawasan Asia memiliki potensi pertumbuhan sangat besar.",
            "亚洲 地区 的 电商 市场 有着 巨大 潜力 。",
            "Yàzhōu dìqū de diànshāng shìchǎng yǒuzhe jùdà qiánlì .",
            "学校 图书馆 的 阅览 房间 保持 十分 安静 。",
            "Xuéxiào túshūguǎn de yuèlǎn fángjiān bǎochí shífēn ānjìng .",
            "春天 公园 里 的 彩色 花朵 散发出 淡淡 清香 。",
            "Chūntiān gōngyuán li de cǎisè huāduǒ sànfāchū dàndàn qīngxiāng .",
            "亚洲地区的电商市场有着巨大潜力。"
        ),
        make_picture_choice(
            "u73_s5_p1_q7", "有着", "yǒuzhe", "memiliki", "u73_s5_p1_opt7",
            [
                ("memiliki", "art_edu_book_chinese", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u73_s5_p1_q8", "有着", "yǒuzhe", "memiliki / mempunyai", "youzhe"),
        make_sentence_builder(
            "u73_s5_p1_q9", "Susun kalimat berikut",
            "Tiongkok dan Indonesia sama-sama terletak di benua Asia.",
            "中国 和 印度尼西亚 都 位于 亚洲 地区",
            "Zhōngguó hé Yìndùníxīyà dōu wèiyú Yàzhōu dìqū",
            "中国和印度尼西亚都位于亚洲地区。"
        ),
        make_match_pairs(
            "u73_s5_p1_q10", "u73_s5_p1_m10",
            [
                ("亚洲", "Yàzhōu", "Asia"),
                ("有着", "yǒuzhe", "memiliki"),
                ("潜力", "qiánlì", "potensi"),
                ("地区", "dìqū", "kawasan / wilayah"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u73_s5_p2_q1", "赚", "zhuàn", "menghasilkan uang / untung", "u73_s5_p2_opt1",
            [
                ("menghasilkan uang / untung", "art_yuan_currency", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u73_s5_p2_q2", "Susun kalimat berikut",
            "Toko daring mereka tahun ini menghasilkan keuntungan yang sangat baik.",
            "他们 的 网店 今年 赚 了 不少 利润",
            "Tāmen de wǎngdiàn jīnnián zhuàn le bùshǎo lìrùn",
            "他们的网店今年赚了不少利润。"
        ),
        make_match_pairs(
            "u73_s5_p2_q3", "u73_s5_p2_m3",
            [
                ("赚", "zhuàn", "menghasilkan untung"),
                ("最终", "zuìzhōng", "akhirnya / final"),
                ("利润", "lìrùn", "keuntungan / profit"),
                ("协议", "xiéyì", "kesepakatan / perjanjian"),
            ]
        ),
        make_pinyin_keyboard("u73_s5_p2_q4", "赚", "zhuàn", "menghasilkan uang / untung", "zhuan"),
        make_sentence_builder(
            "u73_s5_p2_q5", "Apa yang Anda dengar?",
            "Setelah perundingan panjang kedua perusahaan akhirnya menandatangani perjanjian kerja sama.",
            "经过 多次 谈判 两家 公司 最终 签署 合作 协议",
            "Jīngguò duōcì tánpàn liǎngjiā gōngsī zuìzhōng qiānshǔ hézuò xiéyì",
            "经过多次谈判，两家公司最终签署合作协议。",
            is_listening=True
        ),
        make_sentence_choice(
            "u73_s5_p2_q6",
            "Perusahaan yang jujur pada akhirnya pasti meraih kepercayaan pasar.",
            "诚信 经营 的 企业 最终 一定 赢得 市场 。",
            "Chéngxìn jīngyíng de qǐyè zuìzhōng yídìng yíngdé shìchǎng .",
            "喜欢 音乐 的 朋友 周末 一起 参加 音乐会 。",
            "Xǐhuan yīnyuè de péngyou zhōumò yìqǐ cānjiā yīnyuèhuì .",
            "早起 锻炼 的 老人 身体 变得 非常 硬朗 。",
            "Zǎoqǐ duànliàn de lǎorén shēntǐ biànde fēicháng yìnglǎng .",
            "诚信经营的企业最终一定赢得市场。"
        ),
        make_picture_choice(
            "u73_s5_p2_q7", "最终", "zuìzhōng", "akhirnya / final", "u73_s5_p2_opt7",
            [
                ("akhirnya / final", "art_trophy_celebration", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u73_s5_p2_q8", "最终", "zuìzhōng", "akhirnya / final", "zuizhong"),
        make_sentence_builder(
            "u73_s5_p2_q9", "Susun kalimat berikut",
            "Tujuan bisnis bukan sekadar mencari untung melainkan juga memberi nilai.",
            "做 企业 不仅 要 赚 钱 更 要 创造 价值",
            "Zuò qǐyè bùjǐn yào zhuàn qián gèng yào chuàngzào jiàzhí",
            "做企业不仅要赚钱，更要创造价值。"
        ),
        make_match_pairs(
            "u73_s5_p2_q10", "u73_s5_p2_m10",
            [
                ("亚洲", "Yàzhōu", "Asia"),
                ("有着", "yǒuzhe", "memiliki"),
                ("赚", "zhuàn", "menghasilkan untung"),
                ("最终", "zuìzhōng", "akhirnya / final"),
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
// BAB 73: Perusahaan, Pasar & Pemasaran - STAGE {stage_num}
// =========================================================================

val bab73Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab73Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab73Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
