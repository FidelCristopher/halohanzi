#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 74 Kotlin Data Files (Stage 1 to Stage 5)
BAB 74: Kualitas Produk, Merek & Produksi (产品质量、品牌口碑与生产)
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
# STAGE 1: Fondasi Kosakata Inti Bab 74 (保证, 背包, 材料, 产生)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u74_s1_p1_q1", "保证", "bǎozhèng", "menjamin / jaminan", "u74_s1_p1_opt1",
            [
                ("menjamin / jaminan", "art_eval_trophy", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u74_s1_p1_q2", "Susun kalimat berikut",
            "Pabrik memeriksa ketat setiap produk demi menjamin kualitas tinggi.",
            "工厂 严格 检查 每件 产品 以 保证 质量",
            "Gōngchǎng yángé jiǎnchá měijiàn chǎnpǐn yǐ bǎozhèng zhìliàng",
            "工厂严格检查每件产品以保证质量。"
        ),
        make_match_pairs(
            "u74_s1_p1_q3", "u74_s1_p1_m3",
            [
                ("保证", "bǎozhèng", "menjamin / jaminan"),
                ("背包", "bēibāo", "tas ransel"),
                ("结实", "jiēshi", "kuat / kokoh"),
                ("防水", "fángshuǐ", "tahan air"),
            ]
        ),
        make_pinyin_keyboard("u74_s1_p1_q4", "保证", "bǎozhèng", "menjamin / jaminan", "baozheng"),
        make_sentence_builder(
            "u74_s1_p1_q5", "Apa yang Anda dengar?",
            "Tas ransel perjalanan ini bukan hanya ringan melainkan juga sangat kokoh.",
            "这款 旅行 背包 不仅 轻便 而且 非常 结实",
            "Zhèkuǎn lǚxíng bēibāo bùjǐn qīngbiàn érqiě fēicháng jiēshi",
            "这款旅行背包不仅轻便而且非常结实。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s1_p1_q6",
            "Kami menjamin pengiriman seluruh pesanan pelanggan selesai tepat waktu.",
            "我们 保证 按时 完成 所有 客户 订单 。",
            "Wǒmen bǎozhèng ànshí wánchéng suǒyǒu kèhù dìngdān .",
            "我们 周末 计划 一起 参观 城市 博物馆 。",
            "Wǒmen zhōumò jìhuà yìqǐ cānguān chéngshì bówùguǎn .",
            "我们 每天 早晨 坚持 练习 汉语 普通话 。",
            "Wǒmen měitiān zǎochen jiānchí liànxí Hànyǔ pǔtōnghuà .",
            "我们保证按时完成所有客户订单。"
        ),
        make_picture_choice(
            "u74_s1_p1_q7", "背包", "bēibāo", "tas ransel", "u74_s1_p1_opt7",
            [
                ("tas ransel", "art_cloth_bag", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u74_s1_p1_q8", "背包", "bēibāo", "tas ransel", "beibao"),
        make_sentence_builder(
            "u74_s1_p1_q9", "Susun kalimat berikut",
            "Tas ransel baru ini memiliki ruang cukup untuk komputer jinjing.",
            "这个 新 背包 的 空间 足够 放 笔记本 电脑",
            "Zhège xīn bēibāo de kōngjiān zúgòu fàng bǐjìběn diànnǎo",
            "这个新背包的空间足够放笔记本电脑。"
        ),
        make_match_pairs(
            "u74_s1_p1_q10", "u74_s1_p1_m10",
            [
                ("保证", "bǎozhèng", "menjamin"),
                ("背包", "bēibāo", "tas ransel"),
                ("订单", "dìngdān", "pesanan"),
                ("严格", "yángé", "ketat"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u74_s1_p2_q1", "材料", "cáiliào", "bahan / materi", "u74_s1_p2_opt1",
            [
                ("bahan / materi", "art_edu_notebook", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u74_s1_p2_q2", "Susun kalimat berikut",
            "Perabot rumah ini dibuat seluruhnya dari bahan ramah lingkungan.",
            "这套 家具 全部 由 环保 材料 制成",
            "Zhètào jiājù quánbù yóu huánbǎo cáiliào zhìchéng",
            "这套家具全部由环保材料制成。"
        ),
        make_match_pairs(
            "u74_s1_p2_q3", "u74_s1_p2_m3",
            [
                ("材料", "cáiliào", "bahan / materi"),
                ("产生", "chǎnshēng", "menghasilkan / muncul"),
                ("环保", "huánbǎo", "ramah lingkungan"),
                ("影响", "yǐngxiǎng", "pengaruh / dampak"),
            ]
        ),
        make_pinyin_keyboard("u74_s1_p2_q4", "材料", "cáiliào", "bahan / materi", "cailiao"),
        make_sentence_builder(
            "u74_s1_p2_q5", "Apa yang Anda dengar?",
            "Peningkatan desain ini menghasilkan dampak positif yang sangat besar.",
            "这次 设计 改进 产生 了 积极 的 市场 影响",
            "Zhècì shèjì gǎijìn chǎnshēng le jījí de shìchǎng yǐngxiǎng",
            "这次设计改进产生了积极的市场影响。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s1_p2_q6",
            "Teknologi baru ini menghasilkan energi bersih tanpa polusi udara.",
            "这项 新 技术 能 产生 清洁 能源 。",
            "Zhèxiàng xīn jìshù néng chǎnshēng qīngjié néngyuán .",
            "这趟 早 列车 能 准时 到达 上海 。",
            "Zhètàng zǎo lièchē néng zhǔnshí dàodá Shànghǎi .",
            "这位 老 教授 能 流利 讲解 历史 。",
            "Zhèwèi lǎo jiàoshòu néng liúlì jiǎngjiě lìshǐ .",
            "这项新技术能产生清洁能源。"
        ),
        make_picture_choice(
            "u74_s1_p2_q7", "产生", "chǎnshēng", "menghasilkan / muncul", "u74_s1_p2_opt7",
            [
                ("menghasilkan / muncul", "art_nature_flower", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u74_s1_p2_q8", "产生", "chǎnshēng", "menghasilkan / muncul", "chansheng"),
        make_sentence_builder(
            "u74_s1_p2_q9", "Susun kalimat berikut",
            "Harap siapkan seluruh bahan pendaftaran sebelum rapat dimulai.",
            "请 在 开会 前 准备好 所有 申报 材料",
            "Qǐng zài kāihuì qián zhǔnbèihǎo suǒyǒu shēnbào cáiliào",
            "请在开会前准备好所有申报材料。"
        ),
        make_match_pairs(
            "u74_s1_p2_q10", "u74_s1_p2_m10",
            [
                ("保证", "bǎozhèng", "menjamin"),
                ("背包", "bēibāo", "tas ransel"),
                ("材料", "cáiliào", "bahan / materi"),
                ("产生", "chǎnshēng", "menghasilkan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 74 (各种, 红包, 厚, 假)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u74_s2_p1_q1", "各种", "gèzhǒng", "bermacam-macam", "u74_s2_p1_opt1",
            [
                ("bermacam-macam", "art_shop_mall", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u74_s2_p1_q2", "Susun kalimat berikut",
            "Pameran ini memamerkan bermacam-macam produk teknologi ramah lingkungan.",
            "展会上 展出 了 各种 环保 科技 新 产品",
            "Zhǎnhuìshang zhǎnchū le gèzhǒng huánbǎo kējì xīn chǎnpǐn",
            "展会上展出了各种环保科技新产品。"
        ),
        make_match_pairs(
            "u74_s2_p1_q3", "u74_s2_p1_m3",
            [
                ("各种", "gèzhǒng", "bermacam-macam"),
                ("红包", "hóngbāo", "amplop merah / angpao"),
                ("春节", "Chūnjié", "Tahun Baru Imlek"),
                ("祝福", "zhùfú", "doa restu / ucapan"),
            ]
        ),
        make_pinyin_keyboard("u74_s2_p1_q4", "各种", "gèzhǒng", "bermacam-macam", "gezhong"),
        make_sentence_builder(
            "u74_s2_p1_q5", "Apa yang Anda dengar?",
            "Saat Tahun Baru Imlek para sesepuh memberi amplop merah kepada anak-anak.",
            "春节 时 长辈 给 孩子们 发 红包 送 祝福",
            "Chūnjié shí zhǎngbèi gěi háizimen fā hóngbāo sòng zhùfú",
            "春节时长辈给孩子们发红包送祝福。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s2_p1_q6",
            "Perusahaan membagikan amplop merah awal tahun bagi seluruh karyawan.",
            "新年 开工 时 公司 给 每位 员工 发 了 红包 。",
            "Xīnnián kāigōng shí gōngsī gěi měiwèi yuángōng fā le hóngbāo .",
            "周末 放假 时 大家 去 郊外 公园 一起 散步 。",
            "Zhōumò fàngjià shí dàjiā qù jiāowài gōngyuán yìqǐ sànbù .",
            "下雨 天气 时 路上 行人 都 打起 了 雨伞 。",
            "Xiàyǔ tiānqì shí lùshang xíngrén dōu dǎqǐ le yǔsǎn .",
            "新年开工时公司给每位员工发了红包。"
        ),
        make_picture_choice(
            "u74_s2_p1_q7", "红包", "hóngbāo", "amplop merah", "u74_s2_p1_opt7",
            [
                ("amplop merah", "art_yuan_currency", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u74_s2_p1_q8", "红包", "hóngbāo", "amplop merah / angpao", "hongbao"),
        make_sentence_builder(
            "u74_s2_p1_q9", "Susun kalimat berikut",
            "Kami siap menghadapi bermacam-macam tantangan di pasar internasional.",
            "我们 有 信心 应对 市场 上 的 各种 挑战",
            "Wǒmen yǒu xìnxīn yìngduì shìchǎng shang de gèzhǒng tiǎozhàn",
            "我们有信心应对市场上的各种挑战。"
        ),
        make_match_pairs(
            "u74_s2_p1_q10", "u74_s2_p1_m10",
            [
                ("各种", "gèzhǒng", "bermacam-macam"),
                ("红包", "hóngbāo", "amplop merah"),
                ("挑战", "tiǎozhàn", "tantangan"),
                ("展出", "zhǎnchū", "memamerkan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u74_s2_p2_q1", "厚", "hòu", "tebal", "u74_s2_p2_opt1",
            [
                ("tebal", "art_cloth_coat", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u74_s2_p2_q2", "Susun kalimat berikut",
            "Kain mantel musim dingin ini sangat tebal dan hangat dipakai.",
            "这件 冬天 大衣 的 面料 非常 厚 又 保暖",
            "Zhèjiàn dōngtiān dàyī de miànliào fēicháng hòu yòu bǎonuǎn",
            "这件冬天大衣的面料非常厚又保暖。"
        ),
        make_match_pairs(
            "u74_s2_p2_q3", "u74_s2_p2_m3",
            [
                ("厚", "hòu", "tebal"),
                ("假", "jiǎ", "palsu / tiruan"),
                ("保暖", "bǎonuǎn", "hangat / menjaga panas"),
                ("真假", "zhēnjiǎ", "asli atau palsu"),
            ]
        ),
        make_pinyin_keyboard("u74_s2_p2_q4", "厚", "hòu", "tebal", "hou"),
        make_sentence_builder(
            "u74_s2_p2_q5", "Apa yang Anda dengar?",
            "Saat membeli barang bermerek harap berhati-hati agar tidak terbeli produk palsu.",
            "买 名牌 商品 时 要 仔细 辨别 防止 买到 假 货",
            "Mǎi míngpái shāngpǐn shí yào zǐxì biànbié fángzhǐ mǎidào jiǎ huò",
            "买名牌商品时要仔细辨别，防止买到假货。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s2_p2_q6",
            "Kamus besar berbahasa Mandarin ini sangat tebal dan kosakatanya lengkap.",
            "这本 中文 大 词典 非常 厚 ， 收录 词语 很 全 。",
            "Zhèběn Zhōngwén dà cídiǎn fēicháng hòu , shōulù cíyǔ hěn quán .",
            "这杯 新鲜 冰 果汁 非常 甜 ， 味道 清爽 好喝 。",
            "Zhèbēi xīnxiān bīng guǒzhī fēicháng tián , wèidào qīngshuǎng hǎohē .",
            "这条 市区 新 街道 非常 宽 ， 车辆 通行 顺畅 。",
            "Zhètiáo shìqū xīn jiēdào fēicháng kuān , chēliàng tōngxíng shùnchàng .",
            "这本中文大词典非常厚，收录词语很全。"
        ),
        make_picture_choice(
            "u74_s2_p2_q7", "假", "jiǎ", "palsu / tiruan", "u74_s2_p2_opt7",
            [
                ("palsu / tiruan", "art_log_question", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u74_s2_p2_q8", "假", "jiǎ", "palsu / tiruan", "jia"),
        make_sentence_builder(
            "u74_s2_p2_q9", "Susun kalimat berikut",
            "Kami dengan tegas menolak segala bentuk berita palsu dan tiruan.",
            "我们 坚决 反对 任何 形式 的 假 广告",
            "Wǒmen jiānjué fǎnduì rènhé xíngshì de jiǎ guǎnggào",
            "我们坚决反对任何形式的假广告。"
        ),
        make_match_pairs(
            "u74_s2_p2_q10", "u74_s2_p2_m10",
            [
                ("各种", "gèzhǒng", "bermacam-macam"),
                ("红包", "hóngbāo", "amplop merah"),
                ("厚", "hòu", "tebal"),
                ("假", "jiǎ", "palsu / tiruan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 74 (量, 难受, 牌, 牌子)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u74_s3_p1_q1", "量", "liáng", "mengukur", "u74_s3_p1_opt1",
            [
                ("mengukur", "art_body_height", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u74_s3_p1_q2", "Susun kalimat berikut",
            "Sebelum memesan lemari baru harap ukur panjang dan lebar ruangan.",
            "买 新 柜子 前 请 先 量 一下 房间 尺寸",
            "Mǎi xīn guìzi qián qǐng xiān liáng yíxià fángjiān chǐcùn",
            "买新柜子前请先量一下房间尺寸。"
        ),
        make_match_pairs(
            "u74_s3_p1_q3", "u74_s3_p1_m3",
            [
                ("量", "liáng", "mengukur"),
                ("难受", "nánshòu", "tidak nyaman / sakit"),
                ("尺寸", "chǐcùn", "ukuran / dimensi"),
                ("体温", "tǐwēn", "suhu tubuh"),
            ]
        ),
        make_pinyin_keyboard("u74_s3_p1_q4", "量", "liáng", "mengukur", "liang"),
        make_sentence_builder(
            "u74_s3_p1_q5", "Apa yang Anda dengar?",
            "Sepatu ini terlalu sempit sehingga kaki terasa sangat tidak nyaman.",
            "这双 鞋子 太 紧 穿 起来 脚 很 难受",
            "Zhèshuāng xiézi tài jǐn chuān qǐlái jiǎo hěn nánshòu",
            "这双鞋子太紧，穿起来脚很难受。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s3_p1_q6",
            "Perawat mengukur suhu tubuh pasien dengan sangat cermat.",
            "护士 正在 细心 地 给 病人 量 体温 。",
            "Hùshi zhèngzài xìxīn de gěi bìngrén liáng tǐwēn .",
            "老师 正在 耐心 地 给 学生 讲 语法 。",
            "Lǎoshī zhèngzài nàixīn de gěi xuésheng jiǎng yǔfǎ .",
            "厨师 正在 认真 地 给 客人 做 晚餐 。",
            "Chúshī zhèngzài rènzhēn de gěi kèrén zuò wǎncān .",
            "护士正在细心地给病人量体温。"
        ),
        make_picture_choice(
            "u74_s3_p1_q7", "难受", "nánshòu", "tidak nyaman / sakit", "u74_s3_p1_opt7",
            [
                ("tidak nyaman / sakit", "art_med_bed_rest", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u74_s3_p1_q8", "难受", "nánshòu", "tidak nyaman / sakit", "nanshou"),
        make_sentence_builder(
            "u74_s3_p1_q9", "Susun kalimat berikut",
            "Jika perut terasa tidak nyaman sebaiknya segera istirahat dan minum hangat.",
            "要是 肚子 感觉 难受 最好 赶紧 休息 喝 热水",
            "Yàoshì dùzi gǎnjué nánshòu zuìhǎo gǎnjǐn xiūxi hē rèshuǐ",
            "要是肚子感觉难受，最好赶紧休息喝热水。"
        ),
        make_match_pairs(
            "u74_s3_p1_q10", "u74_s3_p1_m10",
            [
                ("量", "liáng", "mengukur"),
                ("难受", "nánshòu", "tidak nyaman"),
                ("护士", "hùshi", "perawat"),
                ("紧", "jǐn", "sempit / ketat"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u74_s3_p2_q1", "牌", "pái", "papan tanda / merek / kartu", "u74_s3_p2_opt1",
            [
                ("papan tanda / merek / kartu", "art_eval_trophy", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u74_s3_p2_q2", "Susun kalimat berikut",
            "Di pintu masuk taman terpasang papan petunjuk jalur yang sangat jelas.",
            "公园 入口 处 挂着 清晰 的 路线 指示 牌",
            "Gōngyuán rùkǒu chù guàzhe qīngxī de lùxiàn zhǐshì pái",
            "公园入口处挂着清晰的路线指示牌。"
        ),
        make_match_pairs(
            "u74_s3_p2_q3", "u74_s3_p2_m3",
            [
                ("牌", "pái", "papan tanda / merek"),
                ("牌子", "páizi", "merek / label"),
                ("口碑", "kǒubēi", "reputasi / ulasan"),
                ("信赖", "xìnlài", "memercayai"),
            ]
        ),
        make_pinyin_keyboard("u74_s3_p2_q4", "牌", "pái", "papan tanda / merek / kartu", "pai"),
        make_sentence_builder(
            "u74_s3_p2_q5", "Apa yang Anda dengar?",
            "Merek sepatu olahraga lokal ini kualitasnya bagus dan reputasinya tinggi.",
            "这个 国产 运动鞋 牌子 质量 好 口碑 非常 高",
            "Zhège guóchǎn yùndòngxié páizi zhìliàng hǎo kǒubēi fēicháng gāo",
            "这个国产运动鞋牌子质量好，口碑非常高。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s3_p2_q6",
            "Merek ponsel mana yang paling kamu sukai untuk bekerja sehari-hari?",
            "你 平时 工作 最 喜欢 用 哪个 牌子 的 手机 ？",
            "Nǐ píngshí gōngzuò zuì xǐhuan yòng nǎge páizi de shǒujī ?",
            "你 周末 下午 最 喜欢 去 哪座 公园 的 湖边 ？",
            "Nǐ zhōumò xiàwǔ zuì xǐhuan qù nǎzuò gōngyuán de húbiān ?",
            "你 冬天 晚上 最 喜欢 喝 哪种 口味 的 热汤 ？",
            "Nǐ dōngtiān wǎnshang zuì xǐhuan hē nǎzhǒng kǒuwèi de rètāng ?",
            "你平时工作最喜欢用哪个牌子的手机？"
        ),
        make_picture_choice(
            "u74_s3_p2_q7", "牌子", "páizi", "merek / label", "u74_s3_p2_opt7",
            [
                ("merek / label", "art_shop_mall", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("tidur", "art_action_sleep", False),
            ]
        ),
        make_pinyin_keyboard("u74_s3_p2_q8", "牌子", "páizi", "merek / label", "paizi"),
        make_sentence_builder(
            "u74_s3_p2_q9", "Susun kalimat berikut",
            "Tim kami meraih medali emas dalam kompetisi desain produk tahunan.",
            "我们 团队 在 设计 大赛 中 赢得 了 金 牌",
            "Wǒmen tuánduì zài shèjì dàsài zhōng yíngdé le jīn pái",
            "我们团队在设计大赛中赢得了金牌。"
        ),
        make_match_pairs(
            "u74_s3_p2_q10", "u74_s3_p2_m10",
            [
                ("量", "liáng", "mengukur"),
                ("难受", "nánshòu", "tidak nyaman"),
                ("牌", "pái", "papan tanda / medali"),
                ("牌子", "páizi", "merek / label"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 74 (皮鞋, 汽水, 轻, 轻松)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u74_s4_p1_q1", "皮鞋", "píxié", "sepatu kulit", "u74_s4_p1_opt1",
            [
                ("sepatu kulit", "art_cloth_shoes", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u74_s4_p1_q2", "Susun kalimat berikut",
            "Sepatu kulit hitam ini dijahit rapi dan nyaman dipakai bekerja.",
            "这双 黑色 皮鞋 做工 精致 穿着 很 舒服",
            "Zhèshuāng hēisè píxié zuògōng jīngzhì chuānzhe hěn shūfu",
            "这双黑色皮鞋做工精致，穿着很舒服。"
        ),
        make_match_pairs(
            "u74_s4_p1_q3", "u74_s4_p1_m3",
            [
                ("皮鞋", "píxié", "sepatu kulit"),
                ("汽水", "qìshuǐ", "minuman soda"),
                ("做工", "zuògōng", "pengerjaan / jahitan"),
                ("冰镇", "bīngzhèn", "dingin / didinginkan"),
            ]
        ),
        make_pinyin_keyboard("u74_s4_p1_q4", "皮鞋", "píxié", "sepatu kulit", "pixie"),
        make_sentence_builder(
            "u74_s4_p1_q5", "Apa yang Anda dengar?",
            "Di musim panas minum segelas soda lemon dingin terasa menyegarkan.",
            "夏天 喝 一杯 冰镇 柠檬 汽水 十分 清爽",
            "Xiàtiān hē yìbēi bīngzhèn níngméng qìshuǐ shífēn qīngshuǎng",
            "夏天喝一杯冰镇柠檬汽水十分清爽。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s4_p1_q6",
            "Ayah mengenakan setelan jas dan sepatu kulit menghadiri upacara resmi.",
            "爸爸 穿着 西装 和 皮鞋 参加 正式 典礼 。",
            "Bàba chuānzhe xīzhuāng hé píxié cānjiā zhèngshì diǎnlǐ .",
            "妹妹 带着 书包 和 词典 前往 学校 教室 。",
            "Mèimei dàizhe shūbāo hé cídiǎn qiánwǎng xuéxiào jiàoshì .",
            "爷爷 拿着 报纸 和 茶杯 坐在 阳台 休息 。",
            "Yéye názhe bàozhǐ hé chábēi zuòzài yángtái xiūxi .",
            "爸爸穿着西装和皮鞋参加正式典礼。"
        ),
        make_picture_choice(
            "u74_s4_p1_q7", "汽水", "qìshuǐ", "minuman soda", "u74_s4_p1_opt7",
            [
                ("minuman soda", "art_food_cup", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u74_s4_p1_q8", "汽水", "qìshuǐ", "minuman soda", "qishui"),
        make_sentence_builder(
            "u74_s4_p1_q9", "Susun kalimat berikut",
            "Minuman soda dingin memang enak namun jangan diminum terlalu banyak.",
            "汽水 虽然 好喝 但是 平时 不要 喝 太多",
            "Qìshuǐ suīrán hǎohē dànshì píngshí búyào hē tàiduō",
            "汽水虽然好喝，但是平时不要喝太多。"
        ),
        make_match_pairs(
            "u74_s4_p1_q10", "u74_s4_p1_m10",
            [
                ("皮鞋", "píxié", "sepatu kulit"),
                ("汽水", "qìshuǐ", "minuman soda"),
                ("正式", "zhèngshì", "resmi / formal"),
                ("清爽", "qīngshuǎng", "segar"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u74_s4_p2_q1", "轻", "qīng", "ringan", "u74_s4_p2_opt1",
            [
                ("ringan", "art_gram_compare_scale", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u74_s4_p2_q2", "Susun kalimat berikut",
            "Komputer jinjing generasi baru ini sangat ringan dan mudah dibawa.",
            "这款 新款 笔记本 电脑 非常 轻 方便 携带",
            "Zhèkuǎn xīnkuǎn bǐjìběn diànnǎo fēicháng qīng fāngbiàn xiédài",
            "这款新款笔记本电脑非常轻，方便携带。"
        ),
        make_match_pairs(
            "u74_s4_p2_q3", "u74_s4_p2_m3",
            [
                ("轻", "qīng", "ringan"),
                ("轻松", "qīngsōng", "santai / ringan / mudah"),
                ("携带", "xiédài", "membawa serta"),
                ("氛围", "fēnwéi", "suasana"),
            ]
        ),
        make_pinyin_keyboard("u74_s4_p2_q4", "轻", "qīng", "ringan / lembut", "qing"),
        make_sentence_builder(
            "u74_s4_p2_q5", "Apa yang Anda dengar?",
            "Setelah menyelesaikan seluruh ujian akhir hatinya terasa sangat lega santai.",
            "考完 所有 期末 考试 后 她 感到 非常 轻松",
            "Kǎowán suǒyǒu qīmò kǎoshì hòu tā gǎndào fēicháng qīngsōng",
            "考完所有期末考试后，她感到非常轻松。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s4_p2_q6",
            "Dengan bantuan alat otomatis, pekerjaan kantor menjadi jauh lebih ringan.",
            "有了 智能 工具 后 办公 变得 轻松 多 了 。",
            "Yǒule zhìnéng gōngjù hòu bàngōng biànde qīngsōng duō le .",
            "到了 冬天 季节 后 室外 变得 寒冷 多 了 。",
            "Dàole dōngtiān jìjié hòu shìwài biànde hánlěng duō le .",
            "换了 全新 灯泡 后 客厅 变得 明亮 多 了 。",
            "Huànle quánxīn dēngpào hòu kètīng biànde míngliàng duō le .",
            "有了智能工具后办公变得轻松多了。"
        ),
        make_picture_choice(
            "u74_s4_p2_q7", "轻松", "qīngsōng", "santai / ringan", "u74_s4_p2_opt7",
            [
                ("santai / ringan", "art_med_healthy", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u74_s4_p2_q8", "轻松", "qīngsōng", "santai / ringan / mudah", "qingsong"),
        make_sentence_builder(
            "u74_s4_p2_q9", "Susun kalimat berikut",
            "Koper dari bahan baru ini jauh lebih ringan daripada koper lama.",
            "这个 新 材料 行李箱 比 旧 箱子 轻 得多",
            "Zhège xīn cáiliào xínglixiāng bǐ jiù xiāngzi qīng deduo",
            "这个新材料行李箱比旧箱子轻得多。"
        ),
        make_match_pairs(
            "u74_s4_p2_q10", "u74_s4_p2_m10",
            [
                ("皮鞋", "píxié", "sepatu kulit"),
                ("汽水", "qìshuǐ", "minuman soda"),
                ("轻", "qīng", "ringan"),
                ("轻松", "qīngsōng", "santai / ringan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 74 (缺点, 商量, 塑料, 质量)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u74_s5_p1_q1", "缺点", "quēdiǎn", "kekurangan / cacat", "u74_s5_p1_opt1",
            [
                ("kekurangan / cacat", "art_log_question", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u74_s5_p1_q2", "Susun kalimat berikut",
            "Kita harus berani menemukan kekurangan produk lalu segera memperbaikinya.",
            "我们 要 及时 发现 产品 的 缺点 并 改进",
            "Wǒmen yào jíshí fāxiàn chǎnpǐn de quēdiǎn bìng gǎijìn",
            "我们要及时发现产品的缺点并改进。"
        ),
        make_match_pairs(
            "u74_s5_p1_q3", "u74_s5_p1_m3",
            [
                ("缺点", "quēdiǎn", "kekurangan / cacat"),
                ("商量", "shāngliang", "berdiskusi / berunding"),
                ("优点", "yōudiǎn", "keunggulan / kelebihan"),
                ("改进", "gǎijìn", "memperbaiki / menyempurnakan"),
            ]
        ),
        make_pinyin_keyboard("u74_s5_p1_q4", "缺点", "quēdiǎn", "kekurangan / cacat", "quedian"),
        make_sentence_builder(
            "u74_s5_p1_q5", "Apa yang Anda dengar?",
            "Tim desain sedang berdiskusi bersama mengenai rencana peningkatan kualitas.",
            "设计 团队 正在 一起 商量 质量 提升 方案",
            "Shèjì tuánduì zhèngzài yìqǐ shāngliang zhìliàng tíshēng fāng'àn",
            "设计团队正在一起商量质量提升方案。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s5_p1_q6",
            "Keputusan penting keluarga ini sebaiknya kita rundingkan bersama dulu.",
            "这件 重要 的 事情 我们 最好 一起 商量 一下 。",
            "Zhèjiàn zhòngyào de shìqing wǒmen zuìhǎo yìqǐ shāngliang yíxià .",
            "这本 有趣 的 小说 我 打算 周末 仔细 读完 。",
            "Zhèběn yǒuqù de xiǎoshuō wǒ dǎsuàn zhōumò zǐxì dúwán .",
            "这座 著名 的 古镇 每年 都有 许多 游客 来访 。",
            "Zhèzuò zhùmíng de gǔzhèn měinián dōuyǒu xǔduō yóukè láifǎng .",
            "这件重要的事情我们最好一起商量一下。"
        ),
        make_picture_choice(
            "u74_s5_p1_q7", "商量", "shāngliang", "berdiskusi / berunding", "u74_s5_p1_opt7",
            [
                ("berdiskusi / berunding", "art_two_friends", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u74_s5_p1_q8", "商量", "shāngliang", "berdiskusi / berunding", "shangliang"),
        make_sentence_builder(
            "u74_s5_p1_q9", "Susun kalimat berikut",
            "Setiap produk memiliki keunggulan tersendiri sekaligus beberapa kekurangan.",
            "任何 产品 都 各有 优点 也 有 一些 缺点",
            "Rènhé chǎnpǐn dōu gèyǒu yōudiǎn yě yǒu yìxiē quēdiǎn",
            "任何产品都各有优点，也有一些缺点。"
        ),
        make_match_pairs(
            "u74_s5_p1_q10", "u74_s5_p1_m10",
            [
                ("缺点", "quēdiǎn", "kekurangan"),
                ("商量", "shāngliang", "berdiskusi / berunding"),
                ("发现", "fāxiàn", "menemukan"),
                ("提升", "tíshēng", "meningkatkan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u74_s5_p2_q1", "塑料", "sùliào", "plastik", "u74_s5_p2_opt1",
            [
                ("plastik", "art_cloth_bag", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u74_s5_p2_q2", "Susun kalimat berikut",
            "Untuk melindungi alam kita harus mengurangi penggunaan kantong plastik.",
            "为了 保护 环境 我们 应该 少 用 塑料 袋",
            "Wèile bǎohù huánjìng wǒmen yīnggāi shǎo yòng sùliào dài",
            "为了保护环境，我们应该少用塑料袋。"
        ),
        make_match_pairs(
            "u74_s5_p2_q3", "u74_s5_p2_m3",
            [
                ("塑料", "sùliào", "plastik"),
                ("质量", "zhìliàng", "kualitas / mutu"),
                ("减少", "jiǎnshǎo", "mengurangi"),
                ("生命线", "shēngmìngxiàn", "urat nadi / nyawa"),
            ]
        ),
        make_pinyin_keyboard("u74_s5_p2_q4", "塑料", "sùliào", "plastik", "suliao"),
        make_sentence_builder(
            "u74_s5_p2_q5", "Apa yang Anda dengar?",
            "Kualitas produk yang unggul adalah fondasi utama kepercayaan merek.",
            "过硬 的 产品 质量 是 赢得 品牌 口碑 的 基础",
            "Guòyìng de chǎnpǐn zhìliàng shì yíngdé pǐnpái kǒubēi de jīchǔ",
            "过硬的产品质量是赢得品牌口碑的基础。",
            is_listening=True
        ),
        make_sentence_choice(
            "u74_s5_p2_q6",
            "Kualitas peralatan rumah tangga merek ini sangat baik dan tahan lama.",
            "这个 牌子 家电 的 质量 很 好 ， 非常 耐用 。",
            "Zhège páizi jiādiàn de zhìliàng hěn hǎo , fēicháng nàiyòng .",
            "这家 餐馆 汤面 的 味道 很 香 ， 非常 开胃 。",
            "Zhèjiā cānguǎn tāngmiàn de wèidào hěn xiāng , fēicháng kāiwèi .",
            "这座 城市 地铁 的 线路 很 多 ， 非常 便捷 。",
            "Zhèzuò chéngshì dìtiě de xiànlù hěn duō , fēicháng biànjié .",
            "这个牌子家电的质量很好，非常耐用。"
        ),
        make_picture_choice(
            "u74_s5_p2_q7", "质量", "zhìliàng", "kualitas / mutu", "u74_s5_p2_opt7",
            [
                ("kualitas / mutu", "art_trophy_celebration", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u74_s5_p2_q8", "质量", "zhìliàng", "kualitas / mutu", "zhiliang"),
        make_sentence_builder(
            "u74_s5_p2_q9", "Susun kalimat berikut",
            "Pabrik mengganti kemasan plastik lama dengan bahan kertas daur ulang.",
            "工厂 用 环保 纸盒 替代 了 旧 的 塑料 包装",
            "Gōngchǎng yòng huánbǎo zhǐhé tìdài le jiù de sùliào bāozhuāng",
            "工厂用环保纸盒替代了旧的塑料包装。"
        ),
        make_match_pairs(
            "u74_s5_p2_q10", "u74_s5_p2_m10",
            [
                ("缺点", "quēdiǎn", "kekurangan"),
                ("商量", "shāngliang", "berdiskusi"),
                ("塑料", "sùliào", "plastik"),
                ("质量", "zhìliàng", "kualitas / mutu"),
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
// BAB 74: Kualitas Produk, Merek & Produksi - STAGE {stage_num}
// =========================================================================

val bab74Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab74Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab74Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
