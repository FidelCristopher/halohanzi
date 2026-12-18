#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for HaloHanzi Bab 59 Kotlin Data Files (Stage 1 to Stage 5)
BAB 59 (HSK 4): Karakter Pribadi, Sikap & Watak (性格特质、品德修养与态度)
Strictly complies with docs/EXERCISE_CONTRACT.md (Rules 1-16):
- Rule 8: Zero duplicate iconRes within any PICTURE_CHOICE exercise
- Rule 10: Listening exercises ("Apa yang Anda dengar?") set illustrationRes = 0
- Rule 13 & 14: Zero emoji (""), zero generic placeholders, 100% 2D cartoon art_* assets
- Rule 15: 100% original HaloHanzi naming and comments
- Rule 16: Clean wordChips (no stray punctuation chips) and exact 1:1 Hanzi-Pinyin symmetry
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


def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin)
    h_tokens = [t for t in hanzi.split() if t.strip()]
    p_tokens = [t for t in pinyin.split() if t.strip()]
    for tok in h_tokens:
        assert tok not in {"，", "。", "？", "！", ",", ".", "?", "!"}, f"Stray punctuation chip '{tok}' in {ex_id}"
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
    assert len(drawables) == len(set(drawables)), f"Rule 8 duplicate drawable in {ex_id}: {drawables}"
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
# STAGE 1: Fondasi Kosakata Inti Bab 59 (笨, 诚实, 粗, 粗心)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u59_s1_p1_q1", "笨", "bèn", "kurang cerdas", "u59_s1_p1_opt1",
            [
                ("kurang cerdas", "art_child_boy", True),
                ("hujan", "art_weather_rain", False),
                ("kereta", "art_trans_train", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u59_s1_p1_q2", "Susun kalimat berikut",
            "Dia sebenarnya tidak bodoh, hanya saja kurang banyak berlatih.",
            "他 其实 不 笨 只是 练习 得 少",
            "Tā qíshí bù bèn zhǐshì liànxí de shǎo",
            "他其实不笨，只是练习得少。"
        ),
        make_match_pairs(
            "u59_s1_p1_q3", "u59_s1_p1_m3",
            [
                ("笨", "bèn", "bodoh / lamban"),
                ("诚实", "chéngshí", "jujur"),
                ("品质", "pǐnzhì", "kualitas budi"),
                ("尊重", "zūnzhòng", "menghormati"),
            ]
        ),
        make_pinyin_keyboard("u59_s1_p1_q4", "笨", "bèn", "bodoh / kurang cekatan", "ben"),
        make_sentence_builder(
            "u59_s1_p1_q5", "Apa yang Anda dengar?",
            "Kejujuran adalah sifat terpuji yang paling dihargai semua orang.",
            "诚实 是 最 受 大家 尊重 的 品质",
            "Chéngshí shì zuì shòu dàjiā zūnzhòng de pǐnzhì",
            "诚实是最受大家尊重的品质。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s1_p1_q6",
            "Dia adalah seorang anak yang sangat jujur dan dapat dipercaya.",
            "他 是 一个 非常 诚实 可靠 的 孩子",
            "Tā shì yígè fēicháng chéngshí kěkào de háizi",
            "这 是 一本 非常 有趣 实用 的 词典",
            "Zhè shì yìběn fēicháng yǒuqù shíyòng de cídiǎn",
            "那 是 一座 非常 美丽 宽敞 的 公园",
            "Nà shì yízuò fēicháng měilì kuānchang de gōngyuán",
            "他是一个非常诚实可靠的孩子。"
        ),
        make_picture_choice(
            "u59_s1_p1_q7", "诚实", "chéngshí", "jujur", "u59_s1_p1_opt7",
            [
                ("jujur", "art_rel_care", True),
                ("mobil", "art_trans_car", False),
                ("hotel", "art_tour_hotel", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_pinyin_keyboard("u59_s1_p1_q8", "诚实", "chéngshí", "jujur", "chengshi"),
        make_sentence_builder(
            "u59_s1_p1_q9", "Susun kalimat berikut",
            "Menjadi orang jujur akan membuat hidup terasa tenang.",
            "做 一个 诚实 的 人 心里 很 踏实",
            "Zuò yígè chéngshí de rén xīnlǐ hěn tāshi",
            "做一个诚实的人心里很踏实。"
        ),
        make_match_pairs(
            "u59_s1_p1_q10", "u59_s1_p1_m10",
            [
                ("笨", "bèn", "lamban"),
                ("诚实", "chéngshí", "jujur"),
                ("可靠", "kěkào", "dapat diandalkan"),
                ("踏实", "tāshi", "tenang mantap"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u59_s1_p2_q1", "粗", "cū", "tebal besar", "u59_s1_p2_opt1",
            [
                ("tebal besar", "art_edu_pen_pencil", True),
                ("jam", "art_time_clock", False),
                ("dingin", "art_weather_cold", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_sentence_builder(
            "u59_s1_p2_q2", "Susun kalimat berikut",
            "Pohon tua di depan sekolah batangnya sangat tebal dan kokoh.",
            "学校 门口 那棵 老 树 非常 粗",
            "Xuéxiào ménkǒu nàkē lǎo shù fēicháng cū",
            "学校门口那棵老树非常粗。"
        ),
        make_match_pairs(
            "u59_s1_p2_q3", "u59_s1_p2_m3",
            [
                ("粗", "cū", "tebal / kasar"),
                ("粗心", "cūxīn", "ceroboh"),
                ("检查", "jiǎnchá", "memeriksa"),
                ("错误", "cuòwù", "kesalahan"),
            ]
        ),
        make_pinyin_keyboard("u59_s1_p2_q4", "粗", "cū", "kasar / tebal", "cu"),
        make_sentence_builder(
            "u59_s1_p2_q5", "Apa yang Anda dengar?",
            "Saat mengerjakan soal ujian jangan ceroboh, periksalah kembali.",
            "做 考试 题 时 千万 别 粗心",
            "Zuò kǎoshì tí shí qiānwàn bié cūxīn",
            "做考试题时千万别粗心。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s1_p2_q6",
            "Karena terlalu ceroboh dia salah menulis satu angka penting.",
            "因为 太 粗心 他 写错 了 一个 数字",
            "Yīnwèi tài cūxīn tā xiěcuò le yígè shùzì",
            "因为 很 努力 她 获得 了 一等 奖学金",
            "Yīnwèi hěn nǔlì tā huòdé le yīděng jiǎngxuéjīn",
            "因为 下 大雨 我们 推迟 了 户外 比赛",
            "Yīnwèi xià dàyǔ wǒmen tuīchí le hùwài bǐsài",
            "因为太粗心，他写错了一个数字。"
        ),
        make_picture_choice(
            "u59_s1_p2_q7", "粗心", "cūxīn", "ceroboh", "u59_s1_p2_opt7",
            [
                ("ceroboh", "art_edu_exam_test", True),
                ("bunga", "art_nature_flower", False),
                ("sepatu", "art_cloth_shoes", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u59_s1_p2_q8", "粗心", "cūxīn", "ceroboh", "cuxin"),
        make_sentence_builder(
            "u59_s1_p2_q9", "Susun kalimat berikut",
            "Tali ini sangat tebal sehingga sangat kuat dan aman.",
            "这根 绳子 很 粗 用起来 非常 结实",
            "Zhègēn shéngzi hěn cū yòngqǐlái fēicháng jiēshi",
            "这根绳子很粗，用起来非常结实。"
        ),
        make_match_pairs(
            "u59_s1_p2_q10", "u59_s1_p2_m10",
            [
                ("笨", "bèn", "bodoh"),
                ("诚实", "chéngshí", "jujur"),
                ("粗", "cū", "tebal kasar"),
                ("粗心", "cūxīn", "ceroboh"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 59 (敢, 积极, 将要, 懒)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u59_s2_p1_q1", "敢", "gǎn", "berani", "u59_s2_p1_opt1",
            [
                ("berani", "art_sport_running", True),
                ("tidur", "art_action_sleep", False),
                ("roti", "art_food_bread", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_sentence_builder(
            "u59_s2_p1_q2", "Susun kalimat berikut",
            "Saat belajar bahasa asing kita harus berani berbicara lantang.",
            "学习 外语 要 敢 于 大声 开口 说",
            "Xuéxí wàiyǔ yào gǎn yú dàshēng kāikǒu shuō",
            "学习外语要敢于大声开口说。"
        ),
        make_match_pairs(
            "u59_s2_p1_q3", "u59_s2_p1_m3",
            [
                ("敢", "gǎn", "berani"),
                ("积极", "jījí", "aktif / positif"),
                ("参与", "cānyù", "ikut serta"),
                ("讨论", "tǎolùn", "berdiskusi"),
            ]
        ),
        make_pinyin_keyboard("u59_s2_p1_q4", "敢", "gǎn", "berani", "gan"),
        make_sentence_builder(
            "u59_s2_p1_q5", "Apa yang Anda dengar?",
            "Dia selalu bersikap positif dan aktif mengikuti kegiatan kelas.",
            "她 总是 积极 参加 班级 的 活动",
            "Tā zǒngshì jījí cānjiā bānjí de huódòng",
            "她总是积极参加班级的活动。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s2_p1_q6",
            "Menghadapi kesulitan kita harus menjaga sikap yang positif.",
            "面对 困难 我们 要 保持 积极 心态",
            "Miànduì kùnnan wǒmen yào bǎochí jījí xīntài",
            "到达 车站 大家 先 办理 登机 手续",
            "Dàodá chēzhàn dàjiā xiān bànlǐ dēngjī shǒuxù",
            "周末 下午 我们 去 书店 购买 词典",
            "Zhōumò xiàwǔ wǒmen qù shūdiàn gòumǎi cídiǎn",
            "面对困难，我们要保持积极心态。"
        ),
        make_picture_choice(
            "u59_s2_p1_q7", "积极", "jījí", "positif aktif", "u59_s2_p1_opt7",
            [
                ("positif aktif", "art_edu_study", True),
                ("kursi", "art_fam_chair", False),
                ("kakek", "art_fam_grandfather", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u59_s2_p1_q8", "积极", "jījí", "positif / aktif", "jiji"),
        make_sentence_builder(
            "u59_s2_p1_q9", "Susun kalimat berikut",
            "Adik laki-laki berani mencoba berenang di kolam yang dalam.",
            "弟弟 敢 尝试 在 深水区 游泳",
            "Dìdi gǎn chángshì zài shēnshuǐqū yóuyǒng",
            "弟弟敢尝试在深水区游泳。"
        ),
        make_match_pairs(
            "u59_s2_p1_q10", "u59_s2_p1_m10",
            [
                ("敢", "gǎn", "berani"),
                ("积极", "jījí", "aktif positif"),
                ("心态", "xīntài", "sikap mental"),
                ("尝试", "chángshì", "mencoba"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u59_s2_p2_q1", "将要", "jiāngyào", "akan segera", "u59_s2_p2_opt1",
            [
                ("akan segera", "art_calendar_clock", True),
                ("dokter", "art_person_dokter", False),
                ("mi", "art_food_noodles", False),
                ("tas", "art_cloth_bag", False),
            ]
        ),
        make_sentence_builder(
            "u59_s2_p2_q2", "Susun kalimat berikut",
            "Semester baru akan segera dimulai minggu depan.",
            "新的 学期 下周 就 将要 开始 了",
            "Xīnde xuéqī xiàzhōu jiù jiāngyào kāishǐ le",
            "新的学期下周就将要开始了。"
        ),
        make_match_pairs(
            "u59_s2_p2_q3", "u59_s2_p2_m3",
            [
                ("将要", "jiāngyào", "akan / segera"),
                ("懒", "lǎn", "malas"),
                ("学期", "xuéqī", "semester"),
                ("勤奋", "qínfèn", "rajin tekun"),
            ]
        ),
        make_pinyin_keyboard("u59_s2_p2_q4", "将要", "jiāngyào", "akan / segera", "jiangyao"),
        make_sentence_builder(
            "u59_s2_p2_q5", "Apa yang Anda dengar?",
            "Cuaca sangat dingin sehingga hari ini dia agak malas keluar rumah.",
            "天气 太 冷 他 今天 懒 得 出门",
            "Tiānqì tài lěng tā jīntiān lǎn de chūmén",
            "天气太冷，他今天懒得出门。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s2_p2_q6",
            "Jika malas berlatih maka sulit menguasai keterampilan baru.",
            "如果 太 懒 不 练习 很 难 掌握 技能",
            "Rúguǒ tài lǎn bù liànxí hěn nán zhǎngwò jìnéng",
            "只要 肯 努力 多 复习 一 定 取得 进步",
            "Zhǐyào kěn nǔlì duō fùxí yí dìng qǔdé jìnbù",
            "虽然 刚 下雨 但 空气 变 得 十分 清新",
            "Suīrán gāng xiàyǔ dàn kōngqì biàn de shífēn qīngxīn",
            "如果太懒不练习，很难掌握技能。"
        ),
        make_picture_choice(
            "u59_s2_p2_q7", "懒", "lǎn", "malas", "u59_s2_p2_opt7",
            [
                ("malas", "art_action_sleep", True),
                ("piala", "art_trophy_celebration", False),
                ("cerah", "art_weather_sunny", False),
                ("tiket", "art_tour_flight_ticket", False),
            ]
        ),
        make_pinyin_keyboard("u59_s2_p2_q8", "懒", "lǎn", "malas", "lan"),
        make_sentence_builder(
            "u59_s2_p2_q9", "Susun kalimat berikut",
            "Pertunjukan seni tahunan akan segera berlangsung di aula.",
            "年度 文艺 演出 将要 在 礼堂 举行",
            "Niándù wényì yǎnchū jiāngyào zài lǐtáng jǔxíng",
            "年度文艺演出将要在礼堂举行。"
        ),
        make_match_pairs(
            "u59_s2_p2_q10", "u59_s2_p2_m10",
            [
                ("敢", "gǎn", "berani"),
                ("积极", "jījí", "positif"),
                ("将要", "jiāngyào", "akan segera"),
                ("懒", "lǎn", "malas"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 59 (耐心, 脾气, 实在, 熟)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u59_s3_p1_q1", "耐心", "nàixīn", "sabar", "u59_s3_p1_opt1",
            [
                ("sabar", "art_person_guru", True),
                ("mandi", "art_clean_bath", False),
                ("rok", "art_cloth_skirt", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_sentence_builder(
            "u59_s3_p1_q2", "Susun kalimat berikut",
            "Guru dengan sabar menjelaskan tata bahasa sulit itu berulang kali.",
            "老师 耐心 地 讲解 了 这道 语法 题",
            "Lǎoshī nàixīn de jiǎngjiě le zhèdào yǔfǎ tí",
            "老师耐心地讲解了这道语法题。"
        ),
        make_match_pairs(
            "u59_s3_p1_q3", "u59_s3_p1_m3",
            [
                ("耐心", "nàixīn", "sabar / kesabaran"),
                ("脾气", "píqi", "temperamen / watak"),
                ("温和", "wēnhé", "lembut ramah"),
                ("讲解", "jiǎngjiě", "menjelaskan"),
            ]
        ),
        make_pinyin_keyboard("u59_s3_p1_q4", "耐心", "nàixīn", "sabar / kesabaran", "naixin"),
        make_sentence_builder(
            "u59_s3_p1_q5", "Apa yang Anda dengar?",
            "Wataknya sangat lembut dan hampir tidak pernah marah kepada orang lain.",
            "他的 脾气 很 温和 很少 对 人 生气",
            "Tāde píqi hěn wēnhé hěnshǎo duì rén shēngqì",
            "他的脾气很温和，很少对人生气。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s3_p1_q6",
            "Mendidik anak membutuhkan kesabaran dan kasih sayang yang besar.",
            "教育 孩子 需要 极大 的 耐心 和 爱心",
            "Jiàoyù háizi xūyào jídà de nàixīn hé àixīn",
            "参观 博物馆 需要 提前 预约 门票 时间",
            "Cānguān bówùguǎn xūyào tíqián yùyuē ménpiào shíjiān",
            "乘坐 飞机 需要 按时 到达 机场 安检",
            "Chéngzuò fēijī xūyào ànshí dàodá jīchǎng ānjiǎn",
            "教育孩子需要极大的耐心和爱心。"
        ),
        make_picture_choice(
            "u59_s3_p1_q7", "脾气", "píqi", "watak temperamen", "u59_s3_p1_opt7",
            [
                ("watak temperamen", "art_body_face", True),
                ("sepak bola", "art_sport_soccer", False),
                ("kamar", "art_fam_room", False),
                ("cangkir", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u59_s3_p1_q8", "脾气", "píqi", "temperamen / watak", "piqi"),
        make_sentence_builder(
            "u59_s3_p1_q9", "Susun kalimat berikut",
            "Saat menghadapi masalah jangan mudah meluapkan amarah.",
            "遇到 问题 时 千万 不要 发 脾气",
            "Yùdào wèntí shí qiānwàn búyào fā píqi",
            "遇到问题时千万不要发脾气。"
        ),
        make_match_pairs(
            "u59_s3_p1_q10", "u59_s3_p1_m10",
            [
                ("耐心", "nàixīn", "sabar"),
                ("脾气", "píqi", "watak temperamen"),
                ("发脾气", "fāpíqi", "marah-marah"),
                ("温和", "wēnhé", "lembut tenang"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u59_s3_p2_q1", "实在", "shízài", "sungguh jujur", "u59_s3_p2_opt1",
            [
                ("sungguh jujur", "art_work_gentleman", True),
                ("musik", "art_digi_music_sing", False),
                ("mantel", "art_cloth_coat", False),
                ("panas", "art_weather_hot", False),
            ]
        ),
        make_sentence_builder(
            "u59_s3_p2_q2", "Susun kalimat berikut",
            "Pemandangan matahari terbenam hari ini sungguh terlalu indah.",
            "今天 的 晚霞 实在 太 美丽 了",
            "Jīntiān de wǎnxiá shízài tài měilì le",
            "今天的晚霞实在太美丽了。"
        ),
        make_match_pairs(
            "u59_s3_p2_q3", "u59_s3_p2_m3",
            [
                ("实在", "shízài", "sungguh / jujur"),
                ("熟", "shú", "matang / akrab"),
                ("苹果", "píngguǒ", "buah apel"),
                ("抱歉", "bàoqiàn", "mohon maaf"),
            ]
        ),
        make_pinyin_keyboard("u59_s3_p2_q4", "实在", "shízài", "sungguh / dapat diandalkan", "shizai"),
        make_sentence_builder(
            "u59_s3_p2_q5", "Apa yang Anda dengar?",
            "Musim gugur tiba, buah apel di kebun semuanya sudah matang.",
            "秋天 到 了 果园 里 的 苹果 都 熟 了",
            "Qiūtiān dào le guǒyuán lǐ de píngguǒ dōu shú le",
            "秋天到了，果园里的苹果都熟了。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s3_p2_q6",
            "Sungguh mohon maaf, hari ini saya datang terlambat lima menit.",
            "实在 抱歉 今天 我 迟到 了 五 分钟",
            "Shízài bàoqiàn jīntiān wǒ chídào le wǔ fēnzhōng",
            "非常 感谢 昨天 你 借给 我 这 本书",
            "Fēicháng gǎnxiè zuótiān nǐ jiègěi wǒ zhè běnshū",
            "特别 欢迎 明天 您 参观 我们 新 公司",
            "Tèbié huānyíng míngtiān nín cānguān wǒmen xīn gōngsī",
            "实在抱歉，今天我迟到了五分钟。"
        ),
        make_picture_choice(
            "u59_s3_p2_q7", "熟", "shú", "matang", "u59_s3_p2_opt7",
            [
                ("matang", "art_action_eat", True),
                ("sekolah", "art_edu_school", False),
                ("kereta", "art_trans_train", False),
                ("kemeja", "art_cloth_shirt", False),
            ]
        ),
        make_pinyin_keyboard("u59_s3_p2_q8", "熟", "shú", "matang / masak", "shu"),
        make_sentence_builder(
            "u59_s3_p2_q9", "Susun kalimat berikut",
            "Nasi sudah matang, ayo cepat datang makan malam.",
            "米饭 已经 煮 熟 了 快来 吃饭 吧",
            "Mǐfàn yǐjīng zhǔ shú le kuàilái chīfàn ba",
            "米饭已经煮熟了，快来吃饭吧。"
        ),
        make_match_pairs(
            "u59_s3_p2_q10", "u59_s3_p2_m10",
            [
                ("耐心", "nàixīn", "sabar"),
                ("脾气", "píqi", "temperamen"),
                ("实在", "shízài", "sungguh"),
                ("熟", "shú", "matang"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 59 (态度, 细心, 性, 性格)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u59_s4_p1_q1", "态度", "tàidù", "sikap", "u59_s4_p1_opt1",
            [
                ("sikap", "art_two_friends", True),
                ("nenek", "art_fam_grandmother", False),
                ("hujan", "art_weather_rain", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u59_s4_p1_q2", "Susun kalimat berikut",
            "Sikap belajarnya yang tekun patut kita teladani bersama.",
            "她 认真 的 学习 态度 值得 我们 学习",
            "Tā rènzhēn de xuéxí tàidù zhídé wǒmen xuéxí",
            "她认真的学习态度值得我们学习。"
        ),
        make_match_pairs(
            "u59_s4_p1_q3", "u59_s4_p1_m3",
            [
                ("态度", "tàidù", "sikap"),
                ("细心", "xìxīn", "teliti / cermat"),
                ("值得", "zhídé", "layak / patut"),
                ("服务", "fúwù", "pelayanan"),
            ]
        ),
        make_pinyin_keyboard("u59_s4_p1_q4", "态度", "tàidù", "sikap / cara bersikap", "taidu"),
        make_sentence_builder(
            "u59_s4_p1_q5", "Apa yang Anda dengar?",
            "Perawat itu bekerja sangat teliti dan penuh perhatian kepada pasien.",
            "那位 护士 工作 非常 细心 周到",
            "Nàwèi hùshi gōngzuò fēicháng xìxīn zhōudào",
            "那位护士工作非常细心周到。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s4_p1_q6",
            "Sikap pelayanan para staf di hotel ini sangat ramah.",
            "这家 酒店 员工 的 服务 态度 非常 友好",
            "Zhèjiā jiǔdiàn yuángōng de fúwù tàidù fēicháng yǒuhǎo",
            "那座 公园 周围 的 自然 风景 非常 优美",
            "Nàzuò gōngyuán zhōuwéi de zìrán fēngjǐng fēicháng yōuměi",
            "这门 课程 老师 的 教学 方法 非常 生动",
            "Zhèmén kèchéng lǎoshī de jiàoxué fāngfǎ fēicháng shēngdòng",
            "这家酒店员工的服务态度非常友好。"
        ),
        make_picture_choice(
            "u59_s4_p1_q7", "细心", "xìxīn", "teliti cermat", "u59_s4_p1_opt7",
            [
                ("teliti cermat", "art_edu_notebook", True),
                ("mobil", "art_trans_car", False),
                ("sehat", "art_med_healthy", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_pinyin_keyboard("u59_s4_p1_q8", "细心", "xìxīn", "teliti / cermat", "xixin"),
        make_sentence_builder(
            "u59_s4_p1_q9", "Susun kalimat berikut",
            "Dia dengan teliti memeriksa setiap baris data di laporan itu.",
            "她 细心 地 核对 了 报告 里 的 数据",
            "Tā xìxīn de héduì le bàogào lǐ de shùjù",
            "她细心地核对了报告里的数据。"
        ),
        make_match_pairs(
            "u59_s4_p1_q10", "u59_s4_p1_m10",
            [
                ("态度", "tàidù", "sikap"),
                ("细心", "xìxīn", "teliti cermat"),
                ("周到", "zhōudào", "saksama penuh perhatian"),
                ("数据", "shùjù", "data angka"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u59_s4_p2_q1", "性", "xìng", "sifat karakter", "u59_s4_p2_opt1",
            [
                ("sifat karakter", "art_edu_book_chinese", True),
                ("melukis", "art_hobby_painting", False),
                ("kue", "art_food_cake", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_sentence_builder(
            "u59_s4_p2_q2", "Susun kalimat berikut",
            "Semua orang menyadari pentingnya menjaga keamanan data pribadi.",
            "大家 意识 到 了 保护 安全 的 重要性",
            "Dàjiā yìshi dào le bǎohù ānquán de zhòngyàoxìng",
            "大家意识到了保护安全的重要性。"
        ),
        make_match_pairs(
            "u59_s4_p2_q3", "u59_s4_p2_m3",
            [
                ("性", "xìng", "sifat / karakter (-itas)"),
                ("性格", "xìnggé", "kepribadian / karakter"),
                ("开朗", "kāilǎng", "ceria terbuka"),
                ("重要", "zhòngyào", "penting"),
            ]
        ),
        make_pinyin_keyboard("u59_s4_p2_q4", "性", "xìng", "sifat / karakter (akhiran)", "xing"),
        make_sentence_builder(
            "u59_s4_p2_q5", "Apa yang Anda dengar?",
            "Kepribadiannya sangat ceria sehingga mudah akrab dengan semua orang.",
            "她的 性格 很 开朗 容易 和 大家 相处",
            "Tāde xìnggé hěn kāilǎng róngyì hé dàjiā xiāngchǔ",
            "她的性格很开朗，容易和大家相处。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s4_p2_q6",
            "Meskipun kepribadian kedua saudara itu berbeda, hubungan mereka sangat akrab.",
            "兄弟 俩 性格 不同 但 关系 很 好",
            "Xiōngdì liǎ xìnggé bùtóng dàn guānxi hěn hǎo",
            "天气 虽 寒冷 但 大家 心情 很 暖",
            "Tiānqì suī hánlěng dàn dàjiā xīnqíng hěn nuǎn",
            "路程 虽 遥远 但 沿途 风景 很 美",
            "Lùchéng suī yáoyuǎn dàn yántú fēngjǐng hěn měi",
            "兄弟俩性格不同，但关系很好。"
        ),
        make_picture_choice(
            "u59_s4_p2_q7", "性格", "xìnggé", "kepribadian", "u59_s4_p2_opt7",
            [
                ("kepribadian", "art_child_girl", True),
                ("hotel", "art_tour_hotel", False),
                ("jam", "art_time_clock", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_pinyin_keyboard("u59_s4_p2_q8", "性格", "xìnggé", "kepribadian / karakter", "xingge"),
        make_sentence_builder(
            "u59_s4_p2_q9", "Susun kalimat berikut",
            "Rencana ini memiliki tingkat kelayakan praktis yang sangat tinggi.",
            "这个 方案 的 可行性 非常 高",
            "Zhège fāng’àn de kěxíngxìng fēicháng gāo",
            "这个方案的可行性非常高。"
        ),
        make_match_pairs(
            "u59_s4_p2_q10", "u59_s4_p2_m10",
            [
                ("态度", "tàidù", "sikap"),
                ("细心", "xìxīn", "teliti"),
                ("性", "xìng", "sifat karakter"),
                ("性格", "xìnggé", "kepribadian"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 59 (严格, 勇敢, 仔细, 自信)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u59_s5_p1_q1", "严格", "yángé", "ketat disiplin", "u59_s5_p1_opt1",
            [
                ("ketat disiplin", "art_person_guru", True),
                ("teh", "art_food_tea", False),
                ("kereta", "art_trans_train", False),
                ("rok", "art_cloth_skirt", False),
            ]
        ),
        make_sentence_builder(
            "u59_s5_p1_q2", "Susun kalimat berikut",
            "Pelatih menerapkan standar latihan yang sangat ketat kepada para atlet.",
            "教练 对 运动员 的 要求 非常 严格",
            "Jiàoliàn duì yùndòngyuán de yāoqiú fēicháng yángé",
            "教练对运动员的要求非常严格。"
        ),
        make_match_pairs(
            "u59_s5_p1_q3", "u59_s5_p1_m3",
            [
                ("严格", "yángé", "ketat / disiplin"),
                ("勇敢", "yǒnggǎn", "berani / gagah"),
                ("挑战", "tiǎozhàn", "tantangan"),
                ("遵守", "zūnshǒu", "mematuhi"),
            ]
        ),
        make_pinyin_keyboard("u59_s5_p1_q4", "严格", "yángé", "ketat / disiplin", "yange"),
        make_sentence_builder(
            "u59_s5_p1_q5", "Apa yang Anda dengar?",
            "Menghadapi tantangan baru kita harus berani melangkah maju.",
            "面对 新的 挑战 我们 要 勇敢 前进",
            "Miànduì xīnde tiǎozhàn wǒmen yào yǒnggǎn qiánjìn",
            "面对新的挑战，我们要勇敢前进。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s5_p1_q6",
            "Setiap orang wajib mematuhi peraturan keselamatan secara ketat.",
            "每个人 都 必须 严格 遵守 安全 规定",
            "Měigèrén dōu bìxū yángé zūnshǒu ānquán guīdìng",
            "每个人 都 喜欢 周末 参观 艺术 展览",
            "Měigèrén dōu xǐhuan zhōumò cānguān yìshù zhǎnlǎn",
            "每个人 都 打算 明年 学习 传统 书法",
            "Měigèrén dōu dǎsuàn míngnián xuéxí chuántǒng shūfǎ",
            "每个人都必须严格遵守安全规定。"
        ),
        make_picture_choice(
            "u59_s5_p1_q7", "勇敢", "yǒnggǎn", "berani gagah", "u59_s5_p1_opt7",
            [
                ("berani gagah", "art_sport_running", True),
                ("kantor", "art_work_office", False),
                ("sepatu", "art_cloth_shoes", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_pinyin_keyboard("u59_s5_p1_q8", "勇敢", "yǒnggǎn", "berani / gagah", "yonggan"),
        make_sentence_builder(
            "u59_s5_p1_q9", "Susun kalimat berikut",
            "Dia dengan berani mengakui kesalahan yang diperbuatnya.",
            "他 勇敢 地 承认 了 自己 的 错误",
            "Tā yǒnggǎn de chéngrèn le zìjǐ de cuòwù",
            "他勇敢地承认了自己的错误。"
        ),
        make_match_pairs(
            "u59_s5_p1_q10", "u59_s5_p1_m10",
            [
                ("严格", "yángé", "ketat disiplin"),
                ("勇敢", "yǒnggǎn", "berani"),
                ("承认", "chéngrèn", "mengakui"),
                ("规定", "guīdìng", "peraturan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u59_s5_p2_q1", "仔细", "zǐxì", "saksama teliti", "u59_s5_p2_opt1",
            [
                ("saksama teliti", "art_edu_study", True),
                ("kakek", "art_fam_grandfather", False),
                ("tiket", "art_tour_flight_ticket", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_sentence_builder(
            "u59_s5_p2_q2", "Susun kalimat berikut",
            "Sebelum menandatangani kontrak harap baca setiap pasal dengan saksama.",
            "签 合同 前 请 仔细 阅读 每条 内容",
            "Qiān hétong qián qǐng zǐxì yuèdú měitiáo nèiróng",
            "签合同前请仔细阅读每条内容。"
        ),
        make_match_pairs(
            "u59_s5_p2_q3", "u59_s5_p2_m3",
            [
                ("仔细", "zǐxì", "saksama / teliti"),
                ("自信", "zìxìn", "percaya diri"),
                ("阅读", "yuèdú", "membaca"),
                ("演讲", "yǎnjiǎng", "berpidato"),
            ]
        ),
        make_pinyin_keyboard("u59_s5_p2_q4", "仔细", "zǐxì", "hati-hati / teliti", "zixi"),
        make_sentence_builder(
            "u59_s5_p2_q5", "Apa yang Anda dengar?",
            "Dia berdiri di atas panggung berpidato dengan sangat percaya diri.",
            "她 自信 地 站 在 舞台 上 演讲",
            "Tā zìxìn de zhàn zài wǔtái shang yǎnjiǎng",
            "她自信地站在舞台上演讲。",
            is_listening=True
        ),
        make_sentence_choice(
            "u59_s5_p2_q6",
            "Kepercayaan diri berasal dari persiapan yang matang setiap hari.",
            "真正 的 自信 来自 平时 充分 的 准备",
            "Zhēnzhèng de zìxìn láizì píngshí chōngfèn de zhǔnbèi",
            "健康 的 身体 来自 每天 规律 的 锻炼",
            "Jiànkāng de shēntǐ láizì měitiān guīlǜ de duànliàn",
            "深厚 的 友谊 来自 长期 真诚 的 信任",
            "Shēnhòu de yǒuyì láizì chángqī zhēnchéng de xìnrèn",
            "真正的自信来自平时充分的准备。"
        ),
        make_picture_choice(
            "u59_s5_p2_q7", "自信", "zìxìn", "percaya diri", "u59_s5_p2_opt7",
            [
                ("percaya diri", "art_trophy_celebration", True),
                ("hujan", "art_weather_rain", False),
                ("kursi", "art_fam_chair", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_pinyin_keyboard("u59_s5_p2_q8", "自信", "zìxìn", "percaya diri", "zixin"),
        make_sentence_builder(
            "u59_s5_p2_q9", "Susun kalimat berikut",
            "Periksa kembali jawabanmu dengan teliti sebelum dikumpulkan.",
            "交卷 前 请 再 仔细 检查 一遍",
            "Jiāojuàn qián qǐng zài zǐxì jiǎnchá yíbiàn",
            "交卷前请再仔细检查一遍。"
        ),
        make_match_pairs(
            "u59_s5_p2_q10", "u59_s5_p2_m10",
            [
                ("诚实", "chéngshí", "jujur"),
                ("严格", "yángé", "ketat"),
                ("仔细", "zǐxì", "teliti"),
                ("自信", "zìxìn", "percaya diri"),
            ]
        ),
    ]
}

base_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

header = """package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
"""

for s_num in range(1, 6):
    file_path = os.path.join(base_dir, f"Bab59Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab59Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab59Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 59 Stage 1 to 5 data files generated successfully!")
