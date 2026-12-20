#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 71 Kotlin Data Files (Stage 1 to Stage 5)
BAB 71: Belanja, Harga & Transaksi Konsumen (消费购物、价格折扣与交易)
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
# STAGE 1: Fondasi Kosakata Inti Bab 71 (打折, 低价, 费, 费用)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u71_s1_p1_q1", "打折", "dǎzhé", "memberi diskon", "u71_s1_p1_opt1",
            [
                ("memberi diskon", "art_shop_mall", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u71_s1_p1_q2", "Susun kalimat berikut",
            "Akhir pekan ini banyak pakaian di mal sedang diskon besar.",
            "这个 周末 商场 里 很多 衣服 都 在 打折",
            "Zhège zhōumò shāngchǎng li hěnduō yīfu dōu zài dǎzhé",
            "这个周末商场里很多衣服都在打折。"
        ),
        make_match_pairs(
            "u71_s1_p1_q3", "u71_s1_p1_m3",
            [
                ("打折", "dǎzhé", "memberi diskon"),
                ("低价", "dījià", "harga murah / rendah"),
                ("商场", "shāngchǎng", "pusat perbelanjaan"),
                ("划算", "huásuàn", "hemat / untung"),
            ]
        ),
        make_pinyin_keyboard("u71_s1_p1_q4", "打折", "dǎzhé", "memberi diskon", "dazhe"),
        make_sentence_builder(
            "u71_s1_p1_q5", "Apa yang Anda dengar?",
            "Supermarket mengadakan promosi menjual buah segar dengan harga rendah.",
            "超市 搞 活动 以 低价 出售 新鲜 水果",
            "Chāoshì gǎo huódòng yǐ dījià chūshòu xīnxiān shuǐguǒ",
            "超市搞活动以低价出售新鲜水果。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s1_p1_q6",
            "Mantel musim dingin ini setelah diskon jadi jauh lebih murah.",
            "这件 冬天 大衣 打折 以后 便宜 了 许多 。",
            "Zhèjiàn dōngtiān dàyī dǎzhé yǐhòu piányi le xǔduō .",
            "这趟 早上 列车 提速 以后 快捷 了 许多 。",
            "Zhètàng zǎoshang lièchē tísù yǐhòu kuàijié le xǔduō .",
            "这座 社区 公园 改造 以后 美丽 了 许多 。",
            "Zhèzuò shèqū gōngyuán gǎizào yǐhòu měilì le xǔduō .",
            "这件冬天大衣打折以后便宜了许多。"
        ),
        make_picture_choice(
            "u71_s1_p1_q7", "低价", "dījià", "harga rendah", "u71_s1_p1_opt7",
            [
                ("harga rendah", "art_pos_down", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u71_s1_p1_q8", "低价", "dījià", "harga murah / rendah", "dijia"),
        make_sentence_builder(
            "u71_s1_p1_q9", "Susun kalimat berikut",
            "Jangan hanya mengejar harga rendah tanpa memperhatikan mutu barang.",
            "购物 不能 只 图 低价 还 要 看重 质量",
            "Gòuwù bùnéng zhǐ tú dījià hái yào kànzhòng zhìliàng",
            "购物不能只图低价，还要看重质量。"
        ),
        make_match_pairs(
            "u71_s1_p1_q10", "u71_s1_p1_m10",
            [
                ("打折", "dǎzhé", "memberi diskon"),
                ("低价", "dījià", "harga rendah"),
                ("质量", "zhìliàng", "kualitas"),
                ("出售", "chūshòu", "menjual"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u71_s1_p2_q1", "费", "fèi", "biaya / menghabiskan", "u71_s1_p2_opt1",
            [
                ("biaya / menghabiskan", "art_yuan_currency", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u71_s1_p2_q2", "Susun kalimat berikut",
            "Memperbaiki komputer lama ini sangat menghabiskan waktu dan tenaga.",
            "修理 这台 旧 电脑 非常 费 时间 和 精力",
            "Xiūlǐ zhètái jiù diànnǎo fēicháng fèi shíjiān hé jīnglì",
            "修理这台旧电脑非常费时间和精力。"
        ),
        make_match_pairs(
            "u71_s1_p2_q3", "u71_s1_p2_m3",
            [
                ("费", "fèi", "biaya / menghabiskan"),
                ("费用", "fèiyong", "biaya / pengeluaran"),
                ("精力", "jīnglì", "tenaga / energi"),
                ("住宿", "zhùsù", "penginapan"),
            ]
        ),
        make_pinyin_keyboard("u71_s1_p2_q4", "费", "fèi", "biaya / menghabiskan", "fei"),
        make_sentence_builder(
            "u71_s1_p2_q5", "Apa yang Anda dengar?",
            "Biaya transportasi dan penginapan dinas kali ini ditanggung perusahaan.",
            "这次 出差 的 交通 和 住宿 费用 公司 报销",
            "Zhècì chūchāi de jiāotōng hé zhùsù fèiyong gōngsī bàoxiāo",
            "这次出差的交通和住宿费用公司报销。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s1_p2_q6",
            "Biaya kuliah di universitas ini tergolong wajar bagi pelajar.",
            "这所 大学 的 学费 和 生活 费用 比较 合理 。",
            "Zhèsuǒ dàxué de xuéfèi hé shēnghuó fèiyong bǐjiào hélǐ .",
            "这座 城市 的 地铁 和 公交 线路 非常 方便 。",
            "Zhèzuò chéngshì de dìtiě hé gōngjiāo xiànlù fēicháng fāngbiàn .",
            "这家 酒店 的 卧室 和 客厅 空间 十分 宽敞 。",
            "Zhèjiā jiǔdiàn de wòshì hé kètīng kōngjiān shífēn kuānchǎng .",
            "这所大学的学费和生活费用比较合理。"
        ),
        make_picture_choice(
            "u71_s1_p2_q7", "费用", "fèiyong", "biaya / pengeluaran", "u71_s1_p2_opt7",
            [
                ("biaya / pengeluaran", "art_edu_notebook", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u71_s1_p2_q8", "费用", "fèiyong", "biaya / pengeluaran", "feiyong"),
        make_sentence_builder(
            "u71_s1_p2_q9", "Susun kalimat berikut",
            "Tolong bayar biaya listrik dan air bulan ini tepat waktu.",
            "请 按时 交纳 这个 月 的 水电 费",
            "Qǐng ànshí jiāonà zhège yuè de shuǐdiàn fèi",
            "请按时交纳这个月的水电费。"
        ),
        make_match_pairs(
            "u71_s1_p2_q10", "u71_s1_p2_m10",
            [
                ("打折", "dǎzhé", "diskon"),
                ("低价", "dījià", "harga rendah"),
                ("费", "fèi", "biaya / menghabiskan"),
                ("费用", "fèiyong", "pengeluaran"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 71 (付, 赶快, 高价, 购买)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u71_s2_p1_q1", "付", "fù", "membayar", "u71_s2_p1_opt1",
            [
                ("membayar", "art_yuan_currency", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u71_s2_p1_q2", "Susun kalimat berikut",
            "Saya sudah membayar tagihan makan malam melalui ponsel.",
            "我 已经 用 手机 付 过 晚饭 的 钱 了",
            "Wǒ yǐjīng yòng shǒujī fù guo wǎnfàn de qián le",
            "我已经用手机付过晚饭的钱了。"
        ),
        make_match_pairs(
            "u71_s2_p1_q3", "u71_s2_p1_m3",
            [
                ("付", "fù", "membayar"),
                ("赶快", "gǎnkuài", "cepat-cepat / segera"),
                ("手机", "shǒujī", "ponsel"),
                ("排队", "páiduì", "mengantre"),
            ]
        ),
        make_pinyin_keyboard("u71_s2_p1_q4", "付", "fù", "membayar", "fu"),
        make_sentence_builder(
            "u71_s2_p1_q5", "Apa yang Anda dengar?",
            "Toko segera tutup, mari kita cepat-cepat pergi ke kasir membayar.",
            "商场 快 关门 了 我们 赶快 去 付 钱 吧",
            "Shāngchǎng kuài guānmén le wǒmen gǎnkuài qù fù qián ba",
            "商场快关门了，我们赶快去付钱吧。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s2_p1_q6",
            "Diskon terbatas hanya hari ini, ayo cepat-cepat memesan!",
            "限时 优惠 只有 今天 ， 喜欢 就 赶快 下单 吧 ！",
            "Xiànshí yōuhuì zhǐyǒu jīntiān , xǐhuan jiù gǎnkuài xiàdān ba !",
            "周末 天气 非常 晴朗 ， 大家 去 郊外 露营 吧 ！",
            "Zhōumò tiānqì fēicháng qínglǎng , dàjiā qù jiāowài lùyíng ba !",
            "今天 食堂 菜品 丰盛 ， 我们 先 尝尝 饺子 吧 ！",
            "Jīntiān shítáng càipǐn fēngshèng , wǒmen xiān chángchang jiǎozi ba !",
            "限时优惠只有今天，喜欢就赶快下单吧！"
        ),
        make_picture_choice(
            "u71_s2_p1_q7", "赶快", "gǎnkuài", "cepat-cepat / segera", "u71_s2_p1_opt7",
            [
                ("cepat-cepat / segera", "art_sport_running", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u71_s2_p1_q8", "赶快", "gǎnkuài", "cepat-cepat / segera", "gankuai"),
        make_sentence_builder(
            "u71_s2_p1_q9", "Susun kalimat berikut",
            "Apakah di sini bisa membayar dengan kartu kredit atau uang tunai?",
            "请问 这里 可以 刷卡 还是 只能 付 现金",
            "Qǐngwèn zhèlǐ kěyǐ shuākǎ háishì zhǐnéng fù xiànjīn",
            "请问这里可以刷卡，还是只能付现金？"
        ),
        make_match_pairs(
            "u71_s2_p1_q10", "u71_s2_p1_m10",
            [
                ("付", "fù", "membayar"),
                ("赶快", "gǎnkuài", "segera / cepat-cepat"),
                ("关门", "guānmén", "tutup toko"),
                ("下单", "xiàdān", "membuat pesanan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u71_s2_p2_q1", "高价", "gāojià", "harga tinggi", "u71_s2_p2_opt1",
            [
                ("harga tinggi", "art_pos_up", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u71_s2_p2_q2", "Susun kalimat berikut",
            "Kolektor itu membeli lukisan kuno langka dengan harga tinggi.",
            "收藏家 以 高价 买下 了 那幅 珍贵 古画",
            "Shōucángjiā yǐ gāojià mǎixià le nàfú zhēnguì gǔhuà",
            "收藏家以高价买下了那幅珍贵古画。"
        ),
        make_match_pairs(
            "u71_s2_p2_q3", "u71_s2_p2_m3",
            [
                ("高价", "gāojià", "harga tinggi"),
                ("购买", "gòumǎi", "membeli"),
                ("珍贵", "zhēnguì", "berharga / langka"),
                ("网上", "wǎngshang", "daring / online"),
            ]
        ),
        make_pinyin_keyboard("u71_s2_p2_q4", "高价", "gāojià", "harga tinggi", "gaojia"),
        make_sentence_builder(
            "u71_s2_p2_q5", "Apa yang Anda dengar?",
            "Sekarang semakin banyak orang terbiasa membeli kebutuhan harian secara daring.",
            "现在 越来越 多 的 人 习惯 在 网上 购买 物品",
            "Xiànzài yuèláiyuè duō de rén xíguàn zài wǎngshang gòumǎi wùpǐn",
            "现在越来越多的人习惯在网上购买物品。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s2_p2_q6",
            "Sebelum membeli perangkat elektronik sebaiknya bandingkan fitur dan harga.",
            "购买 电子 产品 前 最好 先 比较 价格 和 性能 。",
            "Gòumǎi diànzǐ chǎnpǐn qián zuìhǎo xiān bǐjiào jiàgé hé xìngnéng .",
            "参加 体育 比赛 前 最好 先 做好 热身 和 准备 。",
            "Cānjiā tǐyù bǐsài qián zuìhǎo xiān zuòhǎo rèshēn hé zhǔnbèi .",
            "前往 机场 登机 前 最好 先 检查 护照 和 机票 。",
            "Qiánwǎng jīchǎng dēngjī qián zuìhǎo xiān jiǎnchá hùzhào hé jīpiào .",
            "购买电子产品前最好先比较价格和性能。"
        ),
        make_picture_choice(
            "u71_s2_p2_q7", "购买", "gòumǎi", "membeli", "u71_s2_p2_opt7",
            [
                ("membeli", "art_cloth_bag", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u71_s2_p2_q8", "购买", "gòumǎi", "membeli", "goumai"),
        make_sentence_builder(
            "u71_s2_p2_q9", "Susun kalimat berikut",
            "Tidak perlu membeli barang tiruan itu dengan harga tinggi.",
            "完全 没有 必要 花 高价 购买 这种 普通 商品",
            "Wánquán méiyǒu bìyào huā gāojià gòumǎi zhèzhǒng pǔtōng shāngpǐn",
            "完全没有必要花高价购买这种普通商品。"
        ),
        make_match_pairs(
            "u71_s2_p2_q10", "u71_s2_p2_m10",
            [
                ("付", "fù", "membayar"),
                ("赶快", "gǎnkuài", "segera"),
                ("高价", "gāojià", "harga tinggi"),
                ("购买", "gòumǎi", "membeli"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 71 (购物, 货, 价格, 结账)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u71_s3_p1_q1", "购物", "gòuwù", "berbelanja", "u71_s3_p1_opt1",
            [
                ("berbelanja", "art_shop_mall", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u71_s3_p1_q2", "Susun kalimat berikut",
            "Di pusat perbelanjaan baru itu suasana berbelanja sangat nyaman.",
            "那座 新 开业 的 购物 中心 环境 非常 舒适",
            "Nàzuò xīn kāiyè de gòuwù zhōngxīn huánjìng fēicháng shūshì",
            "那座新开业的购物中心环境非常舒适。"
        ),
        make_match_pairs(
            "u71_s3_p1_q3", "u71_s3_p1_m3",
            [
                ("购物", "gòuwù", "berbelanja"),
                ("货", "huò", "barang / komoditas"),
                ("中心", "zhōngxīn", "pusat"),
                ("退换", "tuìhuàn", "tukar / retur"),
            ]
        ),
        make_pinyin_keyboard("u71_s3_p1_q4", "购物", "gòuwù", "berbelanja", "gouwu"),
        make_sentence_builder(
            "u71_s3_p1_q5", "Apa yang Anda dengar?",
            "Barang yang kamu pesan secara daring sudah dikirim siang ini.",
            "你 在 网上 订购 的 货 今天 中午 已经 发出",
            "Nǐ zài wǎngshang dìnggòu de huò jīntiān zhōngwǔ yǐjīng fāchū",
            "你在网上订购的货今天中午已经发出。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s3_p1_q6",
            "Saat berbelanja di supermarket sebaiknya membawa tas kain ramah lingkungan.",
            "去 超市 购物 时 最好 自带 环保 购物袋 。",
            "Qù chāoshì gòuwù shí zuìhǎo zìdài huánbǎo gòuwùdài .",
            "去 教室 上课 时 最好 提前 预习 新 课文 。",
            "Qù jiàoshì shàngkè shí zuìhǎo tíqián yùxí xīn kèwén .",
            "去 海边 旅游 时 最好 带上 防晒 太阳镜 。",
            "Qù hǎibiān lǚyóu shí zuìhǎo dàishàng fángshài tàiyángjìng .",
            "去超市购物时最好自带环保购物袋。"
        ),
        make_picture_choice(
            "u71_s3_p1_q7", "货", "huò", "barang / komoditas", "u71_s3_p1_opt7",
            [
                ("barang / komoditas", "art_cloth_bag", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u71_s3_p1_q8", "货", "huò", "barang / komoditas", "huo"),
        make_sentence_builder(
            "u71_s3_p1_q9", "Susun kalimat berikut",
            "Harap periksa apakah barang dalam paket lengkap saat menerima kiriman.",
            "收 货 时 请 仔细 检查 包装 是否 完好",
            "Shōu huò shí qǐng zǐxì jiǎnchá bāozhuāng shìfǒu wánhǎo",
            "收货时请仔细检查包装是否完好。"
        ),
        make_match_pairs(
            "u71_s3_p1_q10", "u71_s3_p1_m10",
            [
                ("购物", "gòuwù", "berbelanja"),
                ("货", "huò", "barang / komoditas"),
                ("环保", "huánbǎo", "ramah lingkungan"),
                ("完好", "wánhǎo", "utuh / baik"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u71_s3_p2_q1", "价格", "jiàgé", "harga", "u71_s3_p2_opt1",
            [
                ("harga", "art_gram_compare_scale", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u71_s3_p2_q2", "Susun kalimat berikut",
            "Harga barang di toko ini terjangkau dan kualitasnya terjamin.",
            "这家 店 的 商品 价格 合理 质量 有 保证",
            "Zhèjiā diàn de shāngpǐn jiàgé hélǐ zhìliàng yǒu bǎozhèng",
            "这家店的商品价格合理，质量有保证。"
        ),
        make_match_pairs(
            "u71_s3_p2_q3", "u71_s3_p2_m3",
            [
                ("价格", "jiàgé", "harga"),
                ("结账", "jiézhàng", "membayar tagihan / kasir"),
                ("发票", "fāpiào", "faktur / struk"),
                ("服务员", "fúwùyuán", "pramusaji / pelayan"),
            ]
        ),
        make_pinyin_keyboard("u71_s3_p2_q4", "价格", "jiàgé", "harga", "jiage"),
        make_sentence_builder(
            "u71_s3_p2_q5", "Apa yang Anda dengar?",
            "Permisi pelayan, kami sudah selesai makan dan ingin membayar tagihan.",
            "服务员 您好 我们 吃 完 了 请 帮忙 结账",
            "Fúwùyuán nínhǎo wǒmen chī wán le qǐng bāngmáng jiézhàng",
            "服务员您好，我们吃完了，请帮忙结账。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s3_p2_q6",
            "Saat membayar di kasir harap simpan struk belanja dengan baik.",
            "在 收银台 结账 后 请 保存 好 购物 小票 。",
            "Zài shōuyíntái jiézhàng hòu qǐng bǎocún hǎo gòuwù xiǎopiào .",
            "在 图书馆 看书 时 请 保持 好 环境 安静 。",
            "Zài túshūguǎn kànshū shí qǐng bǎochí hǎo huánjìng ānjìng .",
            "在 火车站 候车 时 请 照看 好 随身 行李 。",
            "Zài huǒchēzhàn hòuchē shí qǐng zhàokàn hǎo suíshēn xíngli .",
            "在收银台结账后请保存好购物小票。"
        ),
        make_picture_choice(
            "u71_s3_p2_q7", "结账", "jiézhàng", "membayar tagihan", "u71_s3_p2_opt7",
            [
                ("membayar tagihan", "art_yuan_currency", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("istirahat sakit", "art_med_bed_rest", False),
            ]
        ),
        make_pinyin_keyboard("u71_s3_p2_q8", "结账", "jiézhàng", "membayar tagihan / kasir", "jiezhang"),
        make_sentence_builder(
            "u71_s3_p2_q9", "Susun kalimat berikut",
            "Baru-baru ini harga sayur musiman turun cukup banyak.",
            "最近 应季 蔬菜 的 价格 下降 了 不少",
            "Zuìjìn yìngjì shūcài de jiàgé xiàjiàng le bùshǎo",
            "最近应季蔬菜的价格下降了不少。"
        ),
        make_match_pairs(
            "u71_s3_p2_q10", "u71_s3_p2_m10",
            [
                ("购物", "gòuwù", "berbelanja"),
                ("货", "huò", "barang"),
                ("价格", "jiàgé", "harga"),
                ("结账", "jiézhàng", "membayar tagihan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 71 (快递, 零钱, 免费, 商品)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u71_s4_p1_q1", "快递", "kuàidì", "pengiriman ekspres", "u71_s4_p1_opt1",
            [
                ("pengiriman ekspres", "art_trans_car", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u71_s4_p1_q2", "Susun kalimat berikut",
            "Paket buku yang kupesan kemarin sudah tiba lewat kurir pagi ini.",
            "昨天 买 的 书 今天 早上 就 收到 快递 了",
            "Zuótiān mǎi de shū jīntiān zǎoshang jiù shōudào kuàidì le",
            "昨天买的书今天早上就收到快递了。"
        ),
        make_match_pairs(
            "u71_s4_p1_q3", "u71_s4_p1_m3",
            [
                ("快递", "kuàidì", "pengiriman ekspres"),
                ("零钱", "língqián", "uang receh / kembalian"),
                ("包裹", "bāoguǒ", "paket kiriman"),
                ("方便", "fāngbiàn", "praktis / nyaman"),
            ]
        ),
        make_pinyin_keyboard("u71_s4_p1_q4", "快递", "kuàidì", "pengiriman ekspres", "kuaidi"),
        make_sentence_builder(
            "u71_s4_p1_q5", "Apa yang Anda dengar?",
            "Maaf, apakah kamu punya uang receh untuk membayar ongkos bus?",
            "不好意思 请问 你 身上 带 了 零钱 吗",
            "Bùhǎoyìsi qǐngwèn nǐ shēnshang dài le língqián ma",
            "不好意思，请问你身上带了零钱吗？",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s4_p1_q6",
            "Layanan pengiriman ekspres sekarang sangat cepat dan praktis.",
            "现在 的 快递 服务 速度 很快 又 方便 。",
            "Xiànzài de kuàidì fúwù sùdù hěnkuài yòu fāngbiàn .",
            "这家 的 餐厅 菜品 口味 清淡 又 营养 。",
            "Zhèjiā de cāntīng càipǐn kǒuwèi qīngdàn yòu yíngyǎng .",
            "秋天 的 公园 风景 凉爽 又 迷人 。",
            "Qiūtiān de gōngyuán fēngjǐng liángshuǎng yòu mírén .",
            "现在的快递服务速度很快又方便。"
        ),
        make_picture_choice(
            "u71_s4_p1_q7", "零钱", "língqián", "uang receh / kembalian", "u71_s4_p1_opt7",
            [
                ("uang receh / kembalian", "art_yuan_currency", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u71_s4_p1_q8", "零钱", "língqián", "uang receh / kembalian", "lingqian"),
        make_sentence_builder(
            "u71_s4_p1_q9", "Susun kalimat berikut",
            "Kasir mengembalikan uang kembalian sepuluh yuan kepada pelanggan.",
            "收银员 找 给 顾客 十 元 零钱",
            "Shōuyínyuán zhǎo gěi gùkè shí yuán língqián",
            "收银员找给顾客十元零钱。"
        ),
        make_match_pairs(
            "u71_s4_p1_q10", "u71_s4_p1_m10",
            [
                ("快递", "kuàidì", "pengiriman ekspres"),
                ("零钱", "língqián", "uang receh / kembalian"),
                ("收银员", "shōuyínyuán", "kasir"),
                ("服务", "fúwù", "layanan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u71_s4_p2_q1", "免费", "miǎnfèi", "gratis", "u71_s4_p2_opt1",
            [
                ("gratis", "art_trophy_celebration", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u71_s4_p2_q2", "Susun kalimat berikut",
            "Museum kota ini dibuka gratis untuk umum setiap akhir pekan.",
            "城市 博物馆 周末 对 公众 免费 开放",
            "Chéngshì bówùguǎn zhōumò duì gōngzhòng miǎnfèi kāifàng",
            "城市博物馆周末对公众免费开放。"
        ),
        make_match_pairs(
            "u71_s4_p2_q3", "u71_s4_p2_m3",
            [
                ("免费", "miǎnfèi", "gratis"),
                ("商品", "shāngpǐn", "produk / komoditas"),
                ("开放", "kāifàng", "dibuka untuk umum"),
                ("挑选", "tiāoxuǎn", "memilih-milih"),
            ]
        ),
        make_pinyin_keyboard("u71_s4_p2_q4", "免费", "miǎnfèi", "gratis", "mianfei"),
        make_sentence_builder(
            "u71_s4_p2_q5", "Apa yang Anda dengar?",
            "Produk di supermarket ini lengkap dan tertata sangat rapi.",
            "这家 超市 的 商品 种类 齐全 摆放 整齐",
            "Zhèjiā chāoshì de shāngpǐn zhǒnglèi qíquán bǎifàng zhěngqí",
            "这家超市的商品种类齐全，摆放整齐。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s4_p2_q6",
            "Belanja di atas seratus yuan menikmati layanan kirim gratis.",
            "消费 满 一百元 就 可以 享受 免费 送货 。",
            "Xiāofèi mǎn yìbǎiyuán jiù kěyǐ xiǎngshòu miǎnfèi sònghuò .",
            "学习 满 三个月 就 可以 参加 结业 考试 。",
            "Xuéxí mǎn sāngèyuè jiù kěyǐ cānjiā jiéyè kǎoshì .",
            "工作 满 一周年 就 可以 申请 带薪 休假 。",
            "Gōngzuò mǎn yìzhōunián jiù kěyǐ shēnqǐng dàixīn xiūjià .",
            "消费满一百元就可以享受免费送货。"
        ),
        make_picture_choice(
            "u71_s4_p2_q7", "商品", "shāngpǐn", "produk / barang dagangan", "u71_s4_p2_opt7",
            [
                ("produk / barang dagangan", "art_shop_mall", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u71_s4_p2_q8", "商品", "shāngpǐn", "produk / komoditas", "shangpin"),
        make_sentence_builder(
            "u71_s4_p2_q9", "Susun kalimat berikut",
            "Setiap produk mencantumkan label harga dan tanggal produksi dengan jelas.",
            "每件 商品 都 清楚 标明 价格 和 生产 日期",
            "Měijiàn shāngpǐn dōu qīngchu biāomíng jiàgé hé shēngchǎn rìqī",
            "每件商品都清楚标明价格和生产日期。"
        ),
        make_match_pairs(
            "u71_s4_p2_q10", "u71_s4_p2_m10",
            [
                ("快递", "kuàidì", "pengiriman ekspres"),
                ("零钱", "língqián", "uang receh"),
                ("免费", "miǎnfèi", "gratis"),
                ("商品", "shāngpǐn", "produk / komoditas"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 71 (少量, 收费, 现金, 重视)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u71_s5_p1_q1", "少量", "shǎoliàng", "jumlah sedikit", "u71_s5_p1_opt1",
            [
                ("jumlah sedikit", "art_food_cup", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u71_s5_p1_q2", "Susun kalimat berikut",
            "Edisi terbatas buku ini di toko hanya tersisa dalam jumlah sedikit.",
            "这本 纪念版 图书 店里 只 剩 少量 库存",
            "Zhèběn jìniànbǎn túshū diànlǐ zhǐ shèng shǎoliàng kùcún",
            "这本纪念版图书店里只剩少量库存。"
        ),
        make_match_pairs(
            "u71_s5_p1_q3", "u71_s5_p1_m3",
            [
                ("少量", "shǎoliàng", "jumlah sedikit"),
                ("收费", "shōufèi", "memungut biaya"),
                ("停车", "tíngchē", "parkir kendaraan"),
                ("透明", "tòumíng", "transparan"),
            ]
        ),
        make_pinyin_keyboard("u71_s5_p1_q4", "少量", "shǎoliàng", "jumlah sedikit", "shaoliang"),
        make_sentence_builder(
            "u71_s5_p1_q5", "Apa yang Anda dengar?",
            "Standar tarif parkir di pusat perbelanjaan ini tertera sangat transparan.",
            "这个 商场 停车场 的 收费 标准 十分 透明",
            "Zhège shāngchǎng tíngchēchǎng de shōufèi biāozhǔn shífēn tòumíng",
            "这个商场停车场的收费标准十分透明。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s5_p1_q6",
            "Apakah kursus percobaan bahasa Mandarin hari ini dipungut biaya?",
            "请问 今天 的 汉语 体验课 需要 收费 吗 ？",
            "Qǐngwèn jīntiān de Hànyǔ tǐyànkè xūyào shōufèi ma ?",
            "请问 明天 的 国际 航班 准时 起飞 吗 ？",
            "Qǐngwèn míngtiān de guójì hángbān zhǔnshí qǐfēi ma ?",
            "请问 附近 的 社区 医院 周末 开门 吗 ？",
            "Qǐngwèn fùjìn de shèqū yīyuàn zhōumò kāimén ma ?",
            "请问今天的汉语体验课需要收费吗？"
        ),
        make_picture_choice(
            "u71_s5_p1_q7", "收费", "shōufèi", "memungut biaya", "u71_s5_p1_opt7",
            [
                ("memungut biaya", "art_edu_exam_test", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u71_s5_p1_q8", "收费", "shōufèi", "memungut biaya", "shoufei"),
        make_sentence_builder(
            "u71_s5_p1_q9", "Susun kalimat berikut",
            "Saat memasak sup ini cukup tambahkan sedikit garam saja.",
            "煮 这道 汤 时 只需 加入 少量 盐 就 行",
            "Zhǔ zhèdào tāng shí zhǐxū jiārù shǎoliàng yán jiù xíng",
            "煮这道汤时只需加入少量盐就行。"
        ),
        make_match_pairs(
            "u71_s5_p1_q10", "u71_s5_p1_m10",
            [
                ("少量", "shǎoliàng", "jumlah sedikit"),
                ("收费", "shōufèi", "memungut biaya"),
                ("库存", "kùcún", "stok barang"),
                ("标准", "biāozhǔn", "standar / tarif"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u71_s5_p2_q1", "现金", "xiànjīn", "uang tunai", "u71_s5_p2_opt1",
            [
                ("uang tunai", "art_yuan_currency", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u71_s5_p2_q2", "Susun kalimat berikut",
            "Saat bepergian ke luar kota sebaiknya tetap membawa sedikit uang tunai.",
            "外出 旅游 时 最好 还是 带上 少量 现金",
            "Wàichū lǚyóu shí zuìhǎo háishì dàishàng shǎoliàng xiànjīn",
            "外出旅游时最好还是带上少量现金。"
        ),
        make_match_pairs(
            "u71_s5_p2_q3", "u71_s5_p2_m3",
            [
                ("现金", "xiànjīn", "uang tunai"),
                ("重视", "zhòngshì", "mementingkan / menghargai"),
                ("信誉", "xìnyù", "reputasi / kepercayaan"),
                ("反馈", "fǎnkuì", "masukan / umpan balik"),
            ]
        ),
        make_pinyin_keyboard("u71_s5_p2_q4", "现金", "xiànjīn", "uang tunai", "xianjin"),
        make_sentence_builder(
            "u71_s5_p2_q5", "Apa yang Anda dengar?",
            "Perusahaan sangat mementingkan masukan serta pengalaman belanja setiap pelanggan.",
            "公司 非常 重视 每位 顾客 的 购物 体验",
            "Gōngsī fēicháng zhòngshì měiwèi gùkè de gòuwù tǐyàn",
            "公司非常重视每位顾客的购物体验。",
            is_listening=True
        ),
        make_sentence_choice(
            "u71_s5_p2_q6",
            "Toko lama ini sangat menjaga reputasi dan kualitas pelayanannya.",
            "这家 老字号 商店 非常 重视 商业 信誉 。",
            "Zhèjiā lǎozìhào shāngdiàn fēicháng zhòngshì shāngyè xìnyù .",
            "这位 体育 教练 每天 坚持 带领 队员 跑步 。",
            "Zhèwèi tǐyù jiàoliàn měitiān jiānchí dàilǐng duìyuán pǎobù .",
            "这所 大学 图书馆 馆藏 图书 非常 丰富 。",
            "Zhèsuǒ dàxué túshūguǎn guǎncáng túshū fēicháng fēngfù .",
            "这家老字号商店非常重视商业信誉。"
        ),
        make_picture_choice(
            "u71_s5_p2_q7", "重视", "zhòngshì", "mementingkan / menghargai", "u71_s5_p2_opt7",
            [
                ("mementingkan / menghargai", "art_rel_care", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u71_s5_p2_q8", "重视", "zhòngshì", "mementingkan / menghargai", "zhongshi"),
        make_sentence_builder(
            "u71_s5_p2_q9", "Susun kalimat berikut",
            "Saat ini banyak konsumen jarang menggunakan uang tunai untuk berbelanja.",
            "如今 许多 消费者 购物 很少 使用 现金 了",
            "Rújīn xǔduō xiāofèizhě gòuwù hěnshǎo shǐyòng xiànjīn le",
            "如今许多消费者购物很少使用现金了。"
        ),
        make_match_pairs(
            "u71_s5_p2_q10", "u71_s5_p2_m10",
            [
                ("少量", "shǎoliàng", "jumlah sedikit"),
                ("收费", "shōufèi", "memungut biaya"),
                ("现金", "xiànjīn", "uang tunai"),
                ("重视", "zhòngshì", "mementingkan"),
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
// BAB 71: Belanja, Harga & Transaksi Konsumen - STAGE {stage_num}
// =========================================================================

val bab71Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab71Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab71Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
