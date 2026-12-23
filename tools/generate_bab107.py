#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 107 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 107: Sukacita, Optimisme & Kehangatan Hati (喜悦乐观与温暖情怀)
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
    # STAGE 1: 表情, 插, 登录, 繁荣
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u107_s1_p1_q1", "表情", "biǎoqíng", "ekspresi wajah", "u107_s1_p1_o1",
                [
                    ("ekspresi wajah", "art_body_face", True),
                    ("kereta api", "art_trans_train", False),
                    ("sepatu", "art_cloth_shoes", False),
                    ("hujan deras", "art_weather_rain", False),
                ]
            ),
            make_sentence_builder(
                "u107_s1_p1_q2", "Susun kalimat berikut",
                "Dari ekspresinya kita tahu dia sangat gembira hari ini.",
                "从 她 的 表情 看 今天 很 开心",
                "Cóng tā de biǎoqíng kàn jīntiān hěn kāixīn",
                "从她的表情看，她今天很开心。"
            ),
            make_match_pairs(
                "u107_s1_p1_q3", "u107_s1_p1_m1",
                [
                    ("表情", "biǎoqíng", "ekspresi wajah"),
                    ("插", "chā", "menyelipkan / mencolok"),
                    ("花瓶", "huāpíng", "vas bunga"),
                    ("鲜花", "xiānhuā", "bunga segar"),
                ]
            ),
            make_pinyin_keyboard("u107_s1_p1_q4", "表情", "biǎoqíng", "ekspresi wajah", "biaoqing"),
            make_sentence_builder(
                "u107_s1_p1_q5", "Apa yang Anda dengar?",
                "Ibu menancapkan bunga segar ke dalam vas kaca.",
                "妈妈 把 鲜花 插 进 了 玻璃 花瓶",
                "Māma bǎ xiānhuā chā jìn le bōli huāpíng",
                "妈妈把鲜花插进了玻璃花瓶。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s1_p1_q6", "Tolong colokkan kabel daya komputer sebelum rapat dimulai.",
                "会议 开始 前 请 先 插 好 电源",
                "Huìyì kāishǐ qián qǐng xiān chā hǎo diànyuán",
                "会议 结束 后 请 大家 去 餐厅 吃饭",
                "Huìyì jiéshù hòu qǐng dàjiā qù cāntīng chīfàn",
                "今天 早上 公园 里面 有 很多 鸟儿",
                "Jīntiān zǎoshang gōngyuán lǐmiàn yǒu hěnduō niǎo'ér",
                "会议开始前请先插好电源。"
            ),
            make_picture_choice(
                "u107_s1_p1_q7", "插", "chā", "menancapkan bunga", "u107_s1_p1_o7",
                [
                    ("menancapkan bunga", "art_nature_flower", True),
                    ("paspor", "art_tour_passport", False),
                    ("teh hangat", "art_food_tea", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u107_s1_p1_q8", "插", "chā", "menyelipkan / colok", "cha"),
            make_sentence_builder(
                "u107_s1_p1_q9", "Susun kalimat berikut",
                "Ekspresi ceria anak kecil itu menghangatkan suasana.",
                "小 朋友 灿烂 的 表情 非常 动人",
                "Xiǎo péngyou cànlàn de biǎoqíng fēicháng dòngrén",
                "小朋友灿烂的表情非常动人。"
            ),
            make_match_pairs(
                "u107_s1_p1_q10", "u107_s1_p1_m2",
                [
                    ("表情", "biǎoqíng", "mimik / ekspresi"),
                    ("插花", "chāhuā", "merangkai bunga"),
                    ("电源", "diànyuán", "sumber listrik"),
                    ("灿烂", "cànlàn", "cerah cemerlang"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u107_s1_p2_q1", "登录", "dēnglù", "masuk akun / login", "u107_s1_p2_o1",
                [
                    ("masuk akun / login", "art_digi_internet", True),
                    ("kue manis", "art_food_cake", False),
                    ("berenang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u107_s1_p2_q2", "Susun kalimat berikut",
                "Silakan masukkan kata sandi untuk masuk ke situs kampus.",
                "请 输入 密码 登录 学校 网站",
                "Qǐng shūrù mìmǎ dēnglù xuéxiào wǎngzhàn",
                "请输入密码登录学校网站。"
            ),
            make_match_pairs(
                "u107_s1_p2_q3", "u107_s1_p2_m1",
                [
                    ("登录", "dēnglù", "masuk akun / login"),
                    ("繁荣", "fánróng", "makmur / berkembang"),
                    ("密码", "mìmǎ", "kata sandi"),
                    ("经济", "jīngjì", "ekonomi"),
                ]
            ),
            make_pinyin_keyboard("u107_s1_p2_q4", "登录", "dēnglù", "masuk akun / login", "denglu"),
            make_sentence_builder(
                "u107_s1_p2_q5", "Apa yang Anda dengar?",
                "Dalam beberapa tahun terakhir ekonomi kota ini semakin makmur.",
                "最近 几 年 这 座 城市 越来越 繁荣",
                "Zuìjìn jǐ nián zhè zuò chéngshì yuèláiyuè fánróng",
                "最近几年，这座城市越来越繁荣。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s1_p2_q6", "Pertukaran budaya membuat kawasan ini semakin makmur.",
                "文化 交流 让 这个 地区 更加 繁荣",
                "Wénhuà jiāoliú ràng zhège dìqū gèngjiā fánróng",
                "文化 活动 因为 下雨 明天 临时 取消",
                "Wénhuà huódòng yīnwèi xiàyǔ míngtiān línshí qǔxiāo",
                "今天 下午 我们 打算 去 商店 买 东西",
                "Jīntiān xiàwǔ wǒmen dǎsuàn qù shāngdiàn mǎi dōngxi",
                "文化交流让这个地区更加繁荣。"
            ),
            make_picture_choice(
                "u107_s1_p2_q7", "繁荣", "fánróng", "makmur / ramai maju", "u107_s1_p2_o7",
                [
                    ("makmur / ramai maju", "art_shop_mall", True),
                    ("tidur malam", "art_action_sleep", False),
                    ("roti pagi", "art_food_bread", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u107_s1_p2_q8", "繁荣", "fánróng", "makmur / maju", "fanrong"),
            make_sentence_builder(
                "u107_s1_p2_q9", "Susun kalimat berikut",
                "Siswa dapat masuk ke sistem untuk melihat nilai ujian.",
                "学生 可以 登录 系统 查询 考试 成绩",
                "Xuésheng kěyǐ dēnglù xìtǒng cháxún kǎoshì chéngjì",
                "学生可以登录系统查询考试成绩。"
            ),
            make_match_pairs(
                "u107_s1_p2_q10", "u107_s1_p2_m2",
                [
                    ("表情", "biǎoqíng", "ekspresi wajah"),
                    ("插", "chā", "menyelipkan"),
                    ("登录", "dēnglù", "login / masuk"),
                    ("繁荣", "fánróng", "makmur sejahtera"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 纪录片, 加热, 惊喜, 客观
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u107_s2_p1_q1", "纪录片", "jìlùpiàn", "film dokumenter", "u107_s2_p1_o1",
                [
                    ("film dokumenter", "art_digi_camera", True),
                    ("minum air", "art_action_drink", False),
                    ("kursi kayu", "art_fam_chair", False),
                    ("sepak bola", "art_sport_soccer", False),
                ]
            ),
            make_sentence_builder(
                "u107_s2_p1_q2", "Susun kalimat berikut",
                "Film dokumenter tentang alam ini sangat menarik ditonton.",
                "这 部 关于 自然 的 纪录片 非常 精彩",
                "Zhè bù guānyú zìrán de jìlùpiàn fēicháng jīngcǎi",
                "这部关于自然的纪录片非常精彩。"
            ),
            make_match_pairs(
                "u107_s2_p1_q3", "u107_s2_p1_m1",
                [
                    ("纪录片", "jìlùpiàn", "film dokumenter"),
                    ("加热", "jiārè", "memanaskan"),
                    ("牛奶", "niúnǎi", "susu sapi"),
                    ("精彩", "jīngcǎi", "menarik / memukau"),
                ]
            ),
            make_pinyin_keyboard("u107_s2_p1_q4", "纪录片", "jìlùpiàn", "film dokumenter", "jilupian"),
            make_sentence_builder(
                "u107_s2_p1_q5", "Apa yang Anda dengar?",
                "Makanan ini sudah dingin, mari panaskan sebentar dulu.",
                "这 份 饭菜 凉 了 先 加热 一下 吧",
                "Zhè fèn fàncài liáng le xiān jiārè yíxià ba",
                "这份饭菜凉了，先加热一下吧。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s2_p1_q6", "Tolong panaskan segelas susu sebelum adik berangkat sekolah.",
                "弟弟 上学 前 请 帮 他 加热 牛奶",
                "Dìdi shàngxué qián qǐng bāng tā jiārè niúnǎi",
                "弟弟 放学 后 打算 去 操场 踢 足球",
                "Dìdi fàngxué hòu dǎsuàn qù cāochǎng tī zúqiú",
                "妹妹 昨天 晚上 正在 客厅 写 作业",
                "Mèimei zuótiān wǎnshang zhèngzài kètīng xiě zuòyè",
                "弟弟上学前请帮他加热牛奶。"
            ),
            make_picture_choice(
                "u107_s2_p1_q7", "加热", "jiārè", "memanaskan makanan", "u107_s2_p1_o7",
                [
                    ("memanaskan makanan", "art_food_noodles", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja makan", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u107_s2_p1_q8", "加热", "jiārè", "memanaskan", "jiare"),
            make_sentence_builder(
                "u107_s2_p1_q9", "Susun kalimat berikut",
                "Kami menonton film dokumenter sejarah bersama di kelas.",
                "我们 在 教室 里 一起 观看 历史 纪录片",
                "Wǒmen zài jiàoshì lǐ yìqǐ guānkàn lìshǐ jìlùpiàn",
                "我们在教室里一起观看历史纪录片。"
            ),
            make_match_pairs(
                "u107_s2_p1_q10", "u107_s2_p1_m2",
                [
                    ("纪录片", "jìlùpiàn", "dokumenter"),
                    ("加热", "jiārè", "menghangatkan"),
                    ("历史", "lìshǐ", "sejarah"),
                    ("饭菜", "fàncài", "hidangan makan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u107_s2_p2_q1", "惊喜", "jīngxǐ", "kejutan menyenangkan", "u107_s2_p2_o1",
                [
                    ("kejutan menyenangkan", "art_etq_gift", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("nasi putih", "art_food_rice", False),
                    ("jaket", "art_cloth_coat", False),
                ]
            ),
            make_sentence_builder(
                "u107_s2_p2_q2", "Susun kalimat berikut",
                "Teman-teman menyiapkan kejutan ulang tahun yang hangat untuknya.",
                "朋友们 为 她 准备 了 一个 生日 惊喜",
                "Péngyoumen wèi tā zhǔnbèi le yíge shēngrì jīngxǐ",
                "朋友们为她准备了一个生日惊喜。"
            ),
            make_match_pairs(
                "u107_s2_p2_q3", "u107_s2_p2_m1",
                [
                    ("惊喜", "jīngxǐ", "kejutan bahagia"),
                    ("客观", "kèguān", "objektif"),
                    ("分析", "fēnxī", "menganalisis"),
                    ("公正", "gōngzhèng", "adil"),
                ]
            ),
            make_pinyin_keyboard("u107_s2_p2_q4", "惊喜", "jīngxǐ", "kejutan menyenangkan", "jingxi"),
            make_sentence_builder(
                "u107_s2_p2_q5", "Apa yang Anda dengar?",
                "Kita harus menganalisis setiap persoalan secara objektif.",
                "我们 应该 客观 地 分析 每 一个 问题",
                "Wǒmen yīnggāi kèguān de fēnxī měi yíge wèntí",
                "我们应该客观地分析每一个问题。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s2_p2_q6", "Laporan ini memberikan penilaian yang objektif dan adil.",
                "这 份 报告 给出 了 客观 公正 的 评价",
                "Zhè fèn bàogào gěichū le kèguān gōngzhèng de píngjià",
                "这 本 小说 讲述 了 非常 有趣 的 故事",
                "Zhè běn xiǎoshuō jiǎngshù le fēicháng yǒuqù de gùshi",
                "明天 上午 我们 计划 去 博物馆 参观",
                "Míngtiān shàngwǔ wǒmen jìhuà qù bówùguǎn cānguān",
                "这份报告给出了客观公正的评价。"
            ),
            make_picture_choice(
                "u107_s2_p2_q7", "客观", "kèguān", "objektif / seimbang", "u107_s2_p2_o7",
                [
                    ("objektif / seimbang", "art_gram_compare_scale", True),
                    ("burung berkicau", "art_nature_bird", False),
                    ("berenang", "art_sport_swim", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u107_s2_p2_q8", "客观", "kèguān", "objektif", "keguan"),
            make_sentence_builder(
                "u107_s2_p2_q9", "Susun kalimat berikut",
                "Berita keberhasilan itu memberi kejutan bahagia bagi keluarga.",
                "成功 的 消息 给 家人 带来 了 惊喜",
                "Chénggōng de xiāoxi gěi jiārén dàilái le jīngxǐ",
                "成功的消息给家人带来了惊喜。"
            ),
            make_match_pairs(
                "u107_s2_p2_q10", "u107_s2_p2_m2",
                [
                    ("纪录片", "jìlùpiàn", "film dokumenter"),
                    ("加热", "jiārè", "memanaskan"),
                    ("惊喜", "jīngxǐ", "kejutan bahagia"),
                    ("客观", "kèguān", "objektif"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 乐观, 流感, 敏感, 骗
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u107_s3_p1_q1", "乐观", "lèguān", "optimis / ceria", "u107_s3_p1_o1",
                [
                    ("optimis / ceria", "art_sun_morning", True),
                    ("kemeja", "art_cloth_shirt", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("restoran", "art_food_restaurant", False),
                ]
            ),
            make_sentence_builder(
                "u107_s3_p1_q2", "Susun kalimat berikut",
                "Saat menghadapi kesulitan, ia selalu menjaga sikap optimis.",
                "遇到 困难 时 他 总是 保持 乐观 心态",
                "Yùdào kùnnan shí tā zǒngshì bǎochí lèguān xīntài",
                "遇到困难时，他总是保持乐观的心态。"
            ),
            make_match_pairs(
                "u107_s3_p1_q3", "u107_s3_p1_m1",
                [
                    ("乐观", "lèguān", "optimis"),
                    ("流感", "liúgǎn", "flu / influenza"),
                    ("心态", "xīntài", "sikap mental"),
                    ("预防", "yùfáng", "mencegah"),
                ]
            ),
            make_pinyin_keyboard("u107_s3_p1_q4", "乐观", "lèguān", "optimis", "leguan"),
            make_sentence_builder(
                "u107_s3_p1_q5", "Apa yang Anda dengar?",
                "Musim dingin harus rajin cuci tangan untuk mencegah flu.",
                "冬天 要 勤 洗手 注意 预防 流感",
                "Dōngtiān yào qín xǐshǒu zhùyì yùfáng liúgǎn",
                "冬天要勤洗手，注意预防流感。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s3_p1_q6", "Baru-baru ini banyak orang terserang flu, ingat pakai pakaian hangat.",
                "最近 流感 多发 大家 要 注意 保暖",
                "Zuìjìn liúgǎn duōfā dàjiā yào zhùyì bǎonuǎn",
                "最近 天气 晴朗 大家 准备 去 郊游",
                "Zuìjìn tiānqì qínglǎng dàjiā zhǔnbèi qù jiāoyóu",
                "明天 下午 音乐会 将 在 礼堂 举行",
                "Míngtiān xiàwǔ yīnyuèhuì jiāng zài lǐtáng jǔxíng",
                "最近流感多发，大家要注意保暖。"
            ),
            make_picture_choice(
                "u107_s3_p1_q7", "流感", "liúgǎn", "flu / influenza", "u107_s3_p1_o7",
                [
                    ("flu / influenza", "art_med_headache", True),
                    ("rok panjang", "art_cloth_skirt", False),
                    ("lari pagi", "art_sport_running", False),
                    ("bandara", "art_tour_airport", False),
                ]
            ),
            make_pinyin_keyboard("u107_s3_p1_q8", "流感", "liúgǎn", "flu / influenza", "liugan"),
            make_sentence_builder(
                "u107_s3_p1_q9", "Susun kalimat berikut",
                "Kakek adalah sosok yang sangat optimis dan terbuka.",
                "爷爷 是 一 位 非常 乐观 开朗 的 老人",
                "Yéye shì yí wèi fēicháng lèguān kāilǎng de lǎorén",
                "爷爷是一位非常乐观开朗的老人。"
            ),
            make_match_pairs(
                "u107_s3_p1_q10", "u107_s3_p1_m2",
                [
                    ("乐观", "lèguān", "berpikiran positif"),
                    ("流感", "liúgǎn", "influenza"),
                    ("保暖", "bǎonuǎn", "menjaga hangat"),
                    ("开朗", "kāilǎng", "ceria terbuka"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u107_s3_p2_q1", "敏感", "mǐngǎn", "peka / sensitif", "u107_s3_p2_o1",
                [
                    ("peka / sensitif", "art_body_ear", True),
                    ("buku catatan", "art_edu_notebook", False),
                    ("mandi", "art_clean_bath", False),
                    ("mobil", "art_trans_car", False),
                ]
            ),
            make_sentence_builder(
                "u107_s3_p2_q2", "Susun kalimat berikut",
                "Kulitnya cukup sensitif terhadap perubahan suhu dingin.",
                "她 的 皮肤 对 寒冷 变化 比较 敏感",
                "Tā de pīfū duì hánlěng biànhuà bǐjiào mǐngǎn",
                "她的皮肤对寒冷变化比较敏感。"
            ),
            make_match_pairs(
                "u107_s3_p2_q3", "u107_s3_p2_m1",
                [
                    ("敏感", "mǐngǎn", "peka / sensitif"),
                    ("骗", "piàn", "menipu"),
                    ("诚实", "chéngshí", "jujur"),
                    ("皮肤", "pīfū", "kulit"),
                ]
            ),
            make_pinyin_keyboard("u107_s3_p2_q4", "敏感", "mǐngǎn", "peka / sensitif", "mingan"),
            make_sentence_builder(
                "u107_s3_p2_q5", "Apa yang Anda dengar?",
                "Orang jujur tidak akan pernah menipu sahabatnya sendiri.",
                "诚实 的 人 永远 不会 骗 自己 的 朋友",
                "Chéngshí de rén yǒngyuǎn búhuì piàn zìjǐ de péngyou",
                "诚实的人永远不会骗自己的朋友。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s3_p2_q6", "Saat berbelanja daring, kita harus waspada agar tidak tertipu.",
                "网上 购物 时 要 小心 不要 被 骗",
                "Wǎngshàng gòuwù shí yào xiǎoxīn búyào bèi piàn",
                "网上 学习 时 可以 随时 复习 生词",
                "Wǎngshàng xuéxí shí kěyǐ suíshí fùxí shēngcí",
                "周末 大家 在 公园 里 一起 拍 照片",
                "Zhōumò dàjiā zài gōngyuán lǐ yìqǐ pāi zhàopiàn",
                "网上购物时要小心，不要被骗。"
            ),
            make_picture_choice(
                "u107_s3_p2_q7", "骗", "piàn", "menipu / keliru", "u107_s3_p2_o7",
                [
                    ("menipu / keliru", "art_mod_wrong", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("celana", "art_cloth_pants", False),
                    ("tiket pesawat", "art_tour_flight_ticket", False),
                ]
            ),
            make_pinyin_keyboard("u107_s3_p2_q8", "骗", "piàn", "menipu", "pian"),
            make_sentence_builder(
                "u107_s3_p2_q9", "Susun kalimat berikut",
                "Musisi itu sangat peka terhadap nada dan irama.",
                "这位 音乐家 对 声音 节奏 十分 敏感",
                "Zhèwèi yīnyuèjiā duì shēngyīn jiézòu shífēn mǐngǎn",
                "这位音乐家对声音节奏十分敏感。"
            ),
            make_match_pairs(
                "u107_s3_p2_q10", "u107_s3_p2_m2",
                [
                    ("乐观", "lèguān", "optimis"),
                    ("流感", "liúgǎn", "flu"),
                    ("敏感", "mǐngǎn", "peka / sensitif"),
                    ("骗", "piàn", "menipu"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 情景, 热量, 热烈, 热心
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u107_s4_p1_q1", "情景", "qíngjǐng", "adegan / situasi", "u107_s4_p1_o1",
                [
                    ("adegan / situasi", "art_hobby_painting", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("air putih", "art_food_water", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u107_s4_p1_q2", "Susun kalimat berikut",
                "Saya masih ingat jelas adegan pertemuan pertama kami.",
                "我 至今 记得 我们 初次 见面 的 情景",
                "Wǒ zhìjīn jìde wǒmen chūcì jiànmiàn de qíngjǐng",
                "我至今记得我们初次见面的情景。"
            ),
            make_match_pairs(
                "u107_s4_p1_q3", "u107_s4_p1_m1",
                [
                    ("情景", "qíngjǐng", "adegan / situasi"),
                    ("热量", "rèliàng", "panas / kalori"),
                    ("初次", "chūcì", "pertama kali"),
                    ("消耗", "xiāohào", "membakar / konsumsi"),
                ]
            ),
            make_pinyin_keyboard("u107_s4_p1_q4", "情景", "qíngjǐng", "adegan / situasi", "qingjing"),
            make_sentence_builder(
                "u107_s4_p1_q5", "Apa yang Anda dengar?",
                "Berlari setiap hari membantu tubuh membakar kalori berlebih.",
                "每天 跑步 能 帮助 身体 消耗 多余 热量",
                "Měitiān pǎobù néng bāngzhù shēntǐ xiāohào duōyú rèliàng",
                "每天跑步能帮助身体消耗多余的热量。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s4_p1_q6", "Buah dan sayur segar memiliki kalori rendah dan menyehatkan.",
                "新鲜 蔬菜 水果 热量 很 低 很 健康",
                "Xīnxiān shūcài shuǐguǒ rèliàng hěn dī hěn jiànkāng",
                "明天 早上 火车 准时 从 北京 出发",
                "Míngtiān zǎoshang huǒchē zhǔnshí cóng Běijīng chūfā",
                "教室 里面 的 窗户 已经 全部 打开",
                "Jiàoshì lǐmiàn de chuānghu yǐjīng quánbù dǎkāi",
                "新鲜蔬菜水果热量很低，很健康。"
            ),
            make_picture_choice(
                "u107_s4_p1_q7", "热量", "rèliàng", "energi panas / kalori", "u107_s4_p1_o7",
                [
                    ("energi panas / kalori", "art_weather_hot", True),
                    ("cangkir", "art_food_cup", False),
                    ("pensil", "art_edu_pen_pencil", False),
                    ("kakek", "art_fam_grandfather", False),
                ]
            ),
            make_pinyin_keyboard("u107_s4_p1_q8", "热量", "rèliàng", "panas / kalori", "reliang"),
            make_sentence_builder(
                "u107_s4_p1_q9", "Susun kalimat berikut",
                "Adegan perayaan kelulusan itu membuat semua orang terharu.",
                "毕业 典礼 上 热闹 的 情景 令人 感动",
                "Bìyè diǎnlǐ shang rènao de qíngjǐng lìngrén gǎndòng",
                "毕业典礼上热闹的情景令人感动。"
            ),
            make_match_pairs(
                "u107_s4_p1_q10", "u107_s4_p1_m2",
                [
                    ("情景", "qíngjǐng", "suasana adegan"),
                    ("热量", "rèliàng", "kalori / panas"),
                    ("感动", "gǎndòng", "terharu"),
                    ("健康", "jiànkāng", "sehat"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u107_s4_p2_q1", "热烈", "rèliè", "meriah / antusias", "u107_s4_p2_o1",
                [
                    ("meriah / antusias", "art_trophy_celebration", True),
                    ("cuaca dingin", "art_weather_cold", False),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("kalender", "art_calendar_clock", False),
                ]
            ),
            make_sentence_builder(
                "u107_s4_p2_q2", "Susun kalimat berikut",
                "Penonton memberikan tepuk tangan meriah setelah pertunjukan selesai.",
                "演出 结束 后 观众 报以 热烈 掌声",
                "Yǎnchū jiéshù hòu guānzhòng bàoyǐ rèliè zhǎngshēng",
                "演出结束后，观众报以热烈的掌声。"
            ),
            make_match_pairs(
                "u107_s4_p2_q3", "u107_s4_p2_m1",
                [
                    ("热烈", "rèliè", "meriah / antusias"),
                    ("热心", "rèxīn", "ramah / suka menolong"),
                    ("掌声", "zhǎngshēng", "tepuk tangan"),
                    ("邻居", "línjū", "tetangga"),
                ]
            ),
            make_pinyin_keyboard("u107_s4_p2_q4", "热烈", "rèliè", "meriah / antusias", "relie"),
            make_sentence_builder(
                "u107_s4_p2_q5", "Apa yang Anda dengar?",
                "Tetangga baru kami sangat ramah dan senang membantu.",
                "我们 的 新 邻居 非常 热心 助人",
                "Wǒmen de xīn línjū fēicháng rèxīn zhùrén",
                "我们的新邻居非常热心助人。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s4_p2_q6", "Terima kasih atas bantuan tulus dan keramahan kalian semua.",
                "非常 感谢 大家 一直 以来 的 热心 帮助",
                "Fēicháng gǎnxiè dàjiā yìzhí yǐlái de rèxīn bāngzhù",
                "今天 下午 图书馆 将 提前 两 小时 关门",
                "Jīntiān xiàwǔ túshūguǎn jiāng tíqián liǎng xiǎoshí guānmén",
                "这个 周末 我们 一起 去 海边 散步 吧",
                "Zhège zhōumò wǒmen yìqǐ qù hǎibiān sànbù ba",
                "非常感谢大家一直以来的热心帮助。"
            ),
            make_picture_choice(
                "u107_s4_p2_q7", "热心", "rèxīn", "ramah / peduli", "u107_s4_p2_o7",
                [
                    ("ramah / peduli", "art_rel_care", True),
                    ("ujian sekolah", "art_edu_exam_test", False),
                    ("sekolah", "art_edu_school", False),
                    ("rumah", "art_fam_home", False),
                ]
            ),
            make_pinyin_keyboard("u107_s4_p2_q8", "热心", "rèxīn", "ramah / suka menolong", "rexin"),
            make_sentence_builder(
                "u107_s4_p2_q9", "Susun kalimat berikut",
                "Semua peserta berdiskusi dengan sangat antusias di kelas.",
                "同学们 在 课堂 上 展开 了 热烈 讨论",
                "Tóngxuémen zài kètáng shang zhǎnkāi le rèliè tǎolùn",
                "同学们在课堂上展开了热烈讨论。"
            ),
            make_match_pairs(
                "u107_s4_p2_q10", "u107_s4_p2_m2",
                [
                    ("情景", "qíngjǐng", "adegan"),
                    ("热量", "rèliàng", "kalori / panas"),
                    ("热烈", "rèliè", "meriah antusias"),
                    ("热心", "rèxīn", "suka menolong"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 如下, 微笑, 温暖, 主观
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u107_s5_p1_q1", "如下", "rúxià", "sebagai berikut", "u107_s5_p1_o1",
                [
                    ("sebagai berikut", "art_work_clipboard", True),
                    ("olahraga gym", "art_sport_fitness", False),
                    ("cuaca hujan", "art_weather_rain", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_sentence_builder(
                "u107_s5_p1_q2", "Susun kalimat berikut",
                "Jadwal kegiatan pekan ini diatur sebagai berikut.",
                "本 周 的 活动 安排 具体 如下",
                "Běn zhōu de huódòng ānpái jùtǐ rúxià",
                "本周的活动安排具体如下。"
            ),
            make_match_pairs(
                "u107_s5_p1_q3", "u107_s5_p1_m1",
                [
                    ("如下", "rúxià", "sebagai berikut"),
                    ("微笑", "wēixiào", "tersenyum"),
                    ("具体", "jùtǐ", "rinci / spesifik"),
                    ("礼貌", "lǐmào", "sopan santun"),
                ]
            ),
            make_pinyin_keyboard("u107_s5_p1_q4", "如下", "rúxià", "sebagai berikut", "ruxia"),
            make_sentence_builder(
                "u107_s5_p1_q5", "Apa yang Anda dengar?",
                "Ia selalu menyambut setiap tamu dengan senyuman ramah.",
                "她 总是 面带 微笑 迎接 每 位 客人",
                "Tā zǒngshì miàndài wēixiào yíngjiē měi wèi kèrén",
                "她总是面带微笑迎接每位客人。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s5_p1_q6", "Senyuman tulus dapat memperdekat jarak di antara manusia.",
                "真诚 的 微笑 能 拉近 人 与 人 的 距离",
                "Zhēnchéng de wēixiào néng lājìn rén yǔ rén de jùlí",
                "昨天 晚上 我们 在 餐厅 吃了 牛肉面",
                "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn",
                "明天 早上 请 提前 十分钟 到达 车站",
                "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn",
                "真诚的微笑能拉近人与人的距离。"
            ),
            make_picture_choice(
                "u107_s5_p1_q7", "微笑", "wēixiào", "senyuman ramah", "u107_s5_p1_o7",
                [
                    ("senyuman ramah", "art_two_friends", True),
                    ("makan siang", "art_action_eat", False),
                    ("jam dinding", "art_time_clock", False),
                    ("ruang kelas", "art_edu_classroom", False),
                ]
            ),
            make_pinyin_keyboard("u107_s5_p1_q8", "微笑", "wēixiào", "tersenyum", "weixiao"),
            make_sentence_builder(
                "u107_s5_p1_q9", "Susun kalimat berikut",
                "Aturan lomba dan syarat pendaftaran tercantum sebagai berikut.",
                "比赛 规则 和 报名 条件 如下",
                "Bǐsài guīzé hé bàomíng tiáojiàn rúxià",
                "比赛规则和报名条件如下。"
            ),
            make_match_pairs(
                "u107_s5_p1_q10", "u107_s5_p1_m2",
                [
                    ("如下", "rúxià", "sebagai berikut"),
                    ("微笑", "wēixiào", "senyuman"),
                    ("真诚", "zhēnchéng", "tulus ikhlas"),
                    ("规则", "guīzé", "peraturan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u107_s5_p2_q1", "温暖", "wēnnuǎn", "hangat / menghangatkan", "u107_s5_p2_o1",
                [
                    ("hangat / menghangatkan", "art_weather_sunny", True),
                    ("istirahat sakit", "art_med_bed_rest", False),
                    ("kereta cepat", "art_trans_train", False),
                    ("guru", "art_person_guru", False),
                ]
            ),
            make_sentence_builder(
                "u107_s5_p2_q2", "Susun kalimat berikut",
                "Sinar matahari musim semi terasa sangat hangat dan nyaman.",
                "春天 的 阳光 照 在 身上 非常 温暖",
                "Chūntiān de yángguāng zhào zài shēnshang fēicháng wēnnuǎn",
                "春天的阳光照在身上非常温暖。"
            ),
            make_match_pairs(
                "u107_s5_p2_q3", "u107_s5_p2_m1",
                [
                    ("温暖", "wēnnuǎn", "hangat"),
                    ("主观", "zhǔguān", "subjektif"),
                    ("阳光", "yángguāng", "sinar matahari"),
                    ("判断", "pànduàn", "penilaian"),
                ]
            ),
            make_pinyin_keyboard("u107_s5_p2_q4", "温暖", "wēnnuǎn", "hangat", "wennuan"),
            make_sentence_builder(
                "u107_s5_p2_q5", "Apa yang Anda dengar?",
                "Jangan menilai orang lain hanya berdasarkan kesan subjektif.",
                "不要 只 凭 主观 印象 去 判断 别人",
                "Búyào zhǐ píng zhǔguān yìnxiàng qù pànduàn biérén",
                "不要只凭主观印象去判断别人。",
                is_listening=True
            ),
            make_sentence_choice(
                "u107_s5_p2_q6", "Pandangan ini terlalu subjektif, kita perlu melihat data nyata.",
                "这个 看法 太 主观 了 需要 看 事实",
                "Zhège kànfǎ tài zhǔguān le xūyào kàn shìshí",
                "这个 公园 的 花朵 开 得 非常 漂亮",
                "Zhège gōngyuán de huāduǒ kāi de fēicháng piàoliang",
                "明天 早上 我们 一起 去 图书馆 复习",
                "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí",
                "这个看法太主观了，需要看事实。"
            ),
            make_picture_choice(
                "u107_s5_p2_q7", "主观", "zhǔguān", "subjektif / opini pribadi", "u107_s5_p2_o7",
                [
                    ("subjektif / opini pribadi", "art_person_single", True),
                    ("perjalanan wisata", "art_tour_travel", False),
                    ("piala lomba", "art_eval_trophy", False),
                    ("menghormat", "art_etq_bow", False),
                ]
            ),
            make_pinyin_keyboard("u107_s5_p2_q8", "主观", "zhǔguān", "subjektif", "zhuguan"),
            make_sentence_builder(
                "u107_s5_p2_q9", "Susun kalimat berikut",
                "Ucapan penyemangat dari keluarga membuat hatiku terasa hangat.",
                "家人 鼓励 的 话语 让 我 心里 很 温暖",
                "Jiārén gǔlì de huàyǔ ràng wǒ xīnlǐ hěn wēnnuǎn",
                "家人鼓励的话语让我心里很温暖。"
            ),
            make_match_pairs(
                "u107_s5_p2_q10", "u107_s5_p2_m2",
                [
                    ("如下", "rúxià", "sebagai berikut"),
                    ("微笑", "wēixiào", "tersenyum"),
                    ("温暖", "wēnnuǎn", "hangat"),
                    ("主观", "zhǔguān", "subjektif"),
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
// BAB 107 (NEW HSK 5) - STAGE {stage_num}: Sukacita, Optimisme & Kehangatan Hati
// =========================================================================

val bab107Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab107Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab107Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
