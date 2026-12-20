#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 76 Kotlin Data Files (Stage 1 to Stage 5)
BAB 76: Internet, Aplikasi & Komunikasi Digital (网络应用、数字通信与信息)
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
# STAGE 1: Fondasi Kosakata Inti Bab 76 (点名, 短信, 互联网, 接着)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u76_s1_p1_q1", "点名", "diǎnmíng", "memanggil absen", "u76_s1_p1_opt1",
            [
                ("memanggil absen", "art_edu_classroom", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u76_s1_p1_q2", "Susun kalimat berikut",
            "Sebelum kelas daring dimulai guru memanggil absen terlebih dahulu.",
            "线上 课程 开始 前 老师 会 先 点名",
            "Xiànshàng kèchéng kāishǐ qián lǎoshī huì xiān diǎnmíng",
            "线上课程开始前老师会先点名。"
        ),
        make_match_pairs(
            "u76_s1_p1_q3", "u76_s1_p1_m3",
            [
                ("点名", "diǎnmíng", "memanggil absen"),
                ("短信", "duǎnxìn", "pesan singkat / SMS"),
                ("通知", "tōngzhī", "pemberitahuan"),
                ("手机", "shǒujī", "ponsel"),
            ]
        ),
        make_pinyin_keyboard("u76_s1_p1_q4", "点名", "diǎnmíng", "memanggil absen", "dianming"),
        make_sentence_builder(
            "u76_s1_p1_q5", "Apa yang Anda dengar?",
            "Saya menerima pesan singkat pemberitahuan paket kurir sudah tiba.",
            "我 收到 了 一条 快递 到达 的 手机 短信",
            "Wǒ shōudào le yìtiáo kuàidì dàodá de shǒujī duǎnxìn",
            "我收到了一条快递到达的手机短信。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s1_p1_q6",
            "Jika nanti tidak sempat menjawab telepon, silakan kirim pesan singkat.",
            "如果 没 接 电话 ， 请 给 我 发 短信 。",
            "Rúguǒ méi jiē diànhuà , qǐng gěi wǒ fā duǎnxìn .",
            "如果 明天 下 雨 ， 请 记得 带 雨伞 。",
            "Rúguǒ míngtiān xià yǔ , qǐng jìde dài yǔsǎn .",
            "如果 肚子 饿 了 ， 请 先 吃 点 面包 。",
            "Rúguǒ dùzi è le , qǐng xiān chī diǎn miànbāo .",
            "如果没接电话，请给我发短信。"
        ),
        make_picture_choice(
            "u76_s1_p1_q7", "短信", "duǎnxìn", "pesan singkat", "u76_s1_p1_opt7",
            [
                ("pesan singkat", "art_edu_notebook", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u76_s1_p1_q8", "短信", "duǎnxìn", "pesan singkat / SMS", "duanxin"),
        make_sentence_builder(
            "u76_s1_p1_q9", "Susun kalimat berikut",
            "Pimpinan menyebut nama memuji rekan yang paling berprestasi.",
            "经理 在 会上 点名 表扬 了 优秀 的 员工",
            "Jīnglǐ zài huìshàng diǎnmíng biǎoyáng le yōuxiù de yuángōng",
            "经理在会上点名表扬了优秀的员工。"
        ),
        make_match_pairs(
            "u76_s1_p1_q10", "u76_s1_p1_m10",
            [
                ("点名", "diǎnmíng", "memanggil absen"),
                ("短信", "duǎnxìn", "pesan singkat"),
                ("表扬", "biǎoyáng", "memuji"),
                ("收到", "shōudào", "menerima"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u76_s1_p2_q1", "互联网", "hùliánwǎng", "internet", "u76_s1_p2_opt1",
            [
                ("internet", "art_work_office", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u76_s1_p2_q2", "Susun kalimat berikut",
            "Internet membuat komunikasi antarnegara menjadi makin cepat dan praktis.",
            "互联网 让 世界各地 的 交流 变得 更加 便捷",
            "Hùliánwǎng ràng shìjiègèdì de jiāoliú biànde gèngjiā biànjié",
            "互联网让世界各地的交流变得更加便捷。"
        ),
        make_match_pairs(
            "u76_s1_p2_q3", "u76_s1_p2_m3",
            [
                ("互联网", "hùliánwǎng", "internet"),
                ("接着", "jiēzhe", "lalu / melanjutkan"),
                ("便捷", "biànjié", "praktis / cepat"),
                ("讨论", "tǎolùn", "berdiskusi"),
            ]
        ),
        make_pinyin_keyboard("u76_s1_p2_q4", "互联网", "hùliánwǎng", "internet", "hulianwang"),
        make_sentence_builder(
            "u76_s1_p2_q5", "Apa yang Anda dengar?",
            "Setelah istirahat sebentar mari kita melanjutkan pembahasan topik berikutnya.",
            "休息 十分钟 后 我们 接着 讨论 下一个 话题",
            "Xiūxi shífēnzhōng hòu wǒmen jiēzhe tǎolùn xiàyíge huàtí",
            "休息十分钟后，我们接着讨论下一个话题。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s1_p2_q6",
            "Dia selesai membaca pesan lalu segera membalas surat elektronik.",
            "她 看完 消息 ， 接着 就 回复 了 邮件 。",
            "Tā kànwán xiāoxi , jiēzhe jiù huífù le yóujiàn .",
            "她 走进 厨房 ， 准备 做 一顿 丰盛 晚餐 。",
            "Tā zǒujìn chúfáng , zhǔnbèi zuò yídùn fēngshèng wǎncān .",
            "她 打开 窗户 ， 欣赏 外面 美丽 秋天 景色 。",
            "Tā dǎkāi chuānghu , xīnshǎng wàimiàn měilì qiūtiān jǐngsè .",
            "她看完消息，接着就回复了邮件。"
        ),
        make_picture_choice(
            "u76_s1_p2_q7", "接着", "jiēzhe", "lalu / melanjutkan", "u76_s1_p2_opt7",
            [
                ("lalu / melanjutkan", "art_pos_front", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u76_s1_p2_q8", "接着", "jiēzhe", "lalu / melanjutkan", "jiezhe"),
        make_sentence_builder(
            "u76_s1_p2_q9", "Susun kalimat berikut",
            "Melalui internet kita bisa mencari berbagai materi belajar secara bebas.",
            "通过 互联网 我们 可以 随时 查找 学习 资料",
            "Tōngguò hùliánwǎng wǒmen kěyǐ suíshí cházhǎo xuéxí zīliào",
            "通过互联网我们可以随时查找学习资料。"
        ),
        make_match_pairs(
            "u76_s1_p2_q10", "u76_s1_p2_m10",
            [
                ("点名", "diǎnmíng", "memanggil absen"),
                ("短信", "duǎnxìn", "pesan singkat"),
                ("互联网", "hùliánwǎng", "internet"),
                ("接着", "jiēzhe", "lalu / melanjutkan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 76 (连, 密码, 视频, 数字)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u76_s2_p1_q1", "连", "lián", "bahkan / menghubungkan", "u76_s2_p1_opt1",
            [
                ("bahkan / menghubungkan", "art_two_friends", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u76_s2_p1_q2", "Susun kalimat berikut",
            "Aplikasi ini sangat mudah digunakan bahkan kakek pun cepat paham.",
            "这个 软件 很 好用 连 爷爷 都 很快 学会 了",
            "Zhège ruǎnjiàn hěn hǎoyòng lián yéye dōu hěnkuài xuéhuì le",
            "这个软件很好用，连爷爷都很快学会了。"
        ),
        make_match_pairs(
            "u76_s2_p1_q3", "u76_s2_p1_m3",
            [
                ("连", "lián", "bahkan / menghubungkan"),
                ("密码", "mìmǎ", "kata sandi / password"),
                ("账号", "zhànghào", "akun"),
                ("安全", "ānquán", "keamanan"),
            ]
        ),
        make_pinyin_keyboard("u76_s2_p1_q4", "连", "lián", "bahkan / menghubungkan", "lian"),
        make_sentence_builder(
            "u76_s2_p1_q5", "Apa yang Anda dengar?",
            "Demi keamanan akun jangan pernah memberitahukan kata sandi kepada orang lain.",
            "为了 账号 安全 千万 不要 告诉 别人 密码",
            "Wèile zhànghào ānquán qiānwàn búyào gàosu biérén mìmǎ",
            "为了账号安全，千万不要告诉别人密码。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s2_p1_q6",
            "Harap masukkan kata sandi akun Anda lalu klik tombol masuk.",
            "请 输入 您 的 账号 密码 再 点击 登录 。",
            "Qǐng shūrù nín de zhànghào mìmǎ zài diǎnjī dēnglù .",
            "请 收拾 好 您 的 随身 行李 准备 下车 。",
            "Qǐng shōushi hǎo nín de suíshēn xíngli zhǔnbèi xiàchē .",
            "请 打开 客厅 窗户 让 室内 保持 通风 。",
            "Qǐng dǎkāi kètīng chuānghu ràng shìnèi bǎochí tōngfēng .",
            "请输入您的账号密码再点击登录。"
        ),
        make_picture_choice(
            "u76_s2_p1_q7", "密码", "mìmǎ", "kata sandi", "u76_s2_p1_opt7",
            [
                ("kata sandi", "art_edu_exam_test", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u76_s2_p1_q8", "密码", "mìmǎ", "kata sandi / password", "mima"),
        make_sentence_builder(
            "u76_s2_p1_q9", "Susun kalimat berikut",
            "Saya sudah menghubungkan komputer ke jaringan nirkabel kantor.",
            "我 已经 把 电脑 连 上 公司 网络 了",
            "Wǒ yǐjīng bǎ diànnǎo lián shàng gōngsī wǎngluò le",
            "我已经把电脑连上公司网络了。"
        ),
        make_match_pairs(
            "u76_s2_p1_q10", "u76_s2_p1_m10",
            [
                ("连", "lián", "bahkan / menghubungkan"),
                ("密码", "mìmǎ", "kata sandi"),
                ("输入", "shūrù", "memasukkan / mengetik"),
                ("登录", "dēnglù", "masuk / login"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u76_s2_p2_q1", "视频", "shìpín", "video / klip video", "u76_s2_p2_opt1",
            [
                ("video / klip video", "art_digi_camera", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u76_s2_p2_q2", "Susun kalimat berikut",
            "Video pembelajaran bahasa Mandarin ini penjelasannya jelas dan menarik.",
            "这段 汉语 教学 视频 讲解 得 清楚 又 有趣",
            "Zhèduàn Hànyǔ jiàoxué shìpín jiǎngjiě de qīngchu yòu yǒuqù",
            "这段汉语教学视频讲解得清楚又有趣。"
        ),
        make_match_pairs(
            "u76_s2_p2_q3", "u76_s2_p2_m3",
            [
                ("视频", "shìpín", "video / klip video"),
                ("数字", "shùzì", "angka / digital"),
                ("通话", "tōnghuà", "panggilan"),
                ("时代", "shídài", "zaman / era"),
            ]
        ),
        make_pinyin_keyboard("u76_s2_p2_q4", "视频", "shìpín", "video / klip video", "shipin"),
        make_sentence_builder(
            "u76_s2_p2_q5", "Apa yang Anda dengar?",
            "Di era digital, teknologi komputer hadir di setiap bidang kehidupan.",
            "在 数字 时代 电脑 技术 深入 生活 各个 领域",
            "Zài shùzì shídài diànnǎo jìshù shēnrù shēnghuó gègè lǐngyù",
            "在数字时代，电脑技术深入生活各个领域。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s2_p2_q6",
            "Setiap akhir pekan saya melakukan panggilan video dengan orang tua.",
            "每到 周末 我 都 会 跟 父母 视频 通话 。",
            "Měidào zhōumò wǒ dōu huì gēn fùmǔ shìpín tōnghuà .",
            "每到 夏天 我 都 会 去 海边 游泳 放松 。",
            "Měidào xiàtiān wǒ dōu huì qù hǎibiān yóuyǒng fàngsōng .",
            "每到 早晨 我 都 会 喝杯 牛奶 吃 面包 。",
            "Měidào zǎochen wǒ dōu huì hēbēi niúnǎi chī miànbāo .",
            "每到周末我都会跟父母视频通话。"
        ),
        make_picture_choice(
            "u76_s2_p2_q7", "数字", "shùzì", "angka / digital", "u76_s2_p2_opt7",
            [
                ("angka / digital", "art_gram_compare_scale", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u76_s2_p2_q8", "数字", "shùzì", "angka / digital", "shuzi"),
        make_sentence_builder(
            "u76_s2_p2_q9", "Susun kalimat berikut",
            "Kata sandi yang kuat sebaiknya menggabungkan huruf dan angka.",
            "安全 的 密码 最好 由 字母 和 数字 组成",
            "Ānquán de mìmǎ zuìhǎo yóu zìmǔ hé shùzì zǔchéng",
            "安全的密码最好由字母和数字组成。"
        ),
        make_match_pairs(
            "u76_s2_p2_q10", "u76_s2_p2_m10",
            [
                ("连", "lián", "bahkan / hubungkan"),
                ("密码", "mìmǎ", "kata sandi"),
                ("视频", "shìpín", "video"),
                ("数字", "shùzì", "angka / digital"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 76 (随着, 网购, 网友, 网址)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u76_s3_p1_q1", "随着", "suízhe", "seiring dengan", "u76_s3_p1_opt1",
            [
                ("seiring dengan", "art_cal_week_cycle", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u76_s3_p1_q2", "Susun kalimat berikut",
            "Seiring kemajuan teknologi komunikasi, belanja daring makin populer.",
            "随着 互联网 普及 网购 变得 越来越 流行",
            "Suízhe hùliánwǎng pǔjí wǎnggòu biànde yuèláiyuè liúxíng",
            "随着互联网普及，网购变得越来越流行。"
        ),
        make_match_pairs(
            "u76_s3_p1_q3", "u76_s3_p1_m3",
            [
                ("随着", "suízhe", "seiring dengan"),
                ("网购", "wǎnggòu", "belanja daring"),
                ("流行", "liúxíng", "populer"),
                ("省时", "shěngshí", "hemat waktu"),
            ]
        ),
        make_pinyin_keyboard("u76_s3_p1_q4", "随着", "suízhe", "seiring dengan", "suizhe"),
        make_sentence_builder(
            "u76_s3_p1_q5", "Apa yang Anda dengar?",
            "Belanja daring bukan hanya hemat waktu melainkan juga banyak pilihan.",
            "网购 不仅 省时 省力 而且 商品 选择 丰富",
            "Wǎnggòu bùjǐn shěngshí shěnglì érqiě shāngpǐn xuǎnzé fēngfù",
            "网购不仅省时省力，而且商品选择丰富。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s3_p1_q6",
            "Seiring bertambahnya pengalaman, kepercayaan dirinya pun semakin kuat.",
            "随着 经验 不断 积累 ， 他 越来越 自信 了 。",
            "Suízhe jīngyàn búduàn jīlěi , tā yuèláiyuè zìxìn le .",
            "趁着 周末 天气 晴朗 ， 他 去 郊外 爬山 了 。",
            "Chènzhe zhōumò tiānqì qínglǎng , tā qù jiāowài páshān le .",
            "吃过 美味 早餐 之后 ， 他 骑车 去 上班 了 。",
            "Chīguò měiwèi zǎocān zhīhòu , tā qíchē qù shàngbān le .",
            "随着经验不断积累，他越来越自信了。"
        ),
        make_picture_choice(
            "u76_s3_p1_q7", "网购", "wǎnggòu", "belanja daring", "u76_s3_p1_opt7",
            [
                ("belanja daring", "art_shop_mall", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u76_s3_p1_q8", "网购", "wǎnggòu", "belanja daring", "wanggou"),
        make_sentence_builder(
            "u76_s3_p1_q9", "Susun kalimat berikut",
            "Saat belanja daring sebaiknya pilih toko resmi yang bereputasi baik.",
            "网购 时 最好 选择 信誉 好 的 官方 店铺",
            "Wǎnggòu shí zuìhǎo xuǎnzé xìnyù hǎo de guānfāng diànpù",
            "网购时最好选择信誉好的官方店铺。"
        ),
        make_match_pairs(
            "u76_s3_p1_q10", "u76_s3_p1_m10",
            [
                ("随着", "suízhe", "seiring dengan"),
                ("网购", "wǎnggòu", "belanja daring"),
                ("官方", "guānfāng", "resmi"),
                ("店铺", "diànpù", "toko / gerai"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u76_s3_p2_q1", "网友", "wǎngyǒu", "warganet / netizen", "u76_s3_p2_opt1",
            [
                ("warganet / netizen", "art_two_friends", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u76_s3_p2_q2", "Susun kalimat berikut",
            "Banyak warganet berbagi tips belajar bahasa Mandarin di forum daring.",
            "许多 网友 在 论坛 上 分享 学习 汉语 心得",
            "Xǔduō wǎngyǒu zài lùntán shang fēnxiǎng xuéxí Hànyǔ xīndé",
            "许多网友在论坛上分享学习汉语心得。"
        ),
        make_match_pairs(
            "u76_s3_p2_q3", "u76_s3_p2_m3",
            [
                ("网友", "wǎngyǒu", "warganet / netizen"),
                ("网址", "wǎngzhǐ", "alamat situs web / URL"),
                ("分享", "fēnxiǎng", "berbagi"),
                ("收藏", "shōucáng", "menyimpan / bookmark"),
            ]
        ),
        make_pinyin_keyboard("u76_s3_p2_q4", "网友", "wǎngyǒu", "warganet / netizen", "wangyou"),
        make_sentence_builder(
            "u76_s3_p2_q5", "Apa yang Anda dengar?",
            "Tolong kirimkan alamat situs web pendaftaran kursus ini kepada saya.",
            "请 把 这个 课程 报名 网址 发 给 我 吧",
            "Qǐng bǎ zhège kèchéng bàomíng wǎngzhǐ fā gěi wǒ ba",
            "请把这个课程报名网址发给我吧。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s3_p2_q6",
            "Jangan mengklik tautan atau alamat situs web yang tidak dikenal.",
            "千万 不要 随便 点击 陌生 的 网址 链接 。",
            "Qiānwàn búyào suíbiàn diǎnjī mòshēng de wǎngzhǐ liànjiē .",
            "出门 之前 记得 关好 家里 的 阳台 窗户 。",
            "Chūmén zhīqián jìde guānhǎo jiālǐ de yángtái chuānghu .",
            "吃完 午饭 之后 习惯 喝杯 温热 的 绿茶 。",
            "Chīwán wǔfàn zhīhòu xíguàn hēbēi wēnrè de lǜchá .",
            "千万不要随便点击陌生的网址链接。"
        ),
        make_picture_choice(
            "u76_s3_p2_q7", "网址", "wǎngzhǐ", "alamat web / URL", "u76_s3_p2_opt7",
            [
                ("alamat web / URL", "art_work_office", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("tidur", "art_action_sleep", False),
            ]
        ),
        make_pinyin_keyboard("u76_s3_p2_q8", "网址", "wǎngzhǐ", "alamat situs web / URL", "wangzhi"),
        make_sentence_builder(
            "u76_s3_p2_q9", "Susun kalimat berikut",
            "Berita menggembirakan itu segera menuai pujian luas dari para warganet.",
            "这则 好 消息 很快 引起 了 网友 热烈 讨论",
            "Zhèzé hǎo xiāoxi hěnkuài yǐnqǐ le wǎngyǒu rèliè tǎolùn",
            "这则好消息很快引起了网友热烈讨论。"
        ),
        make_match_pairs(
            "u76_s3_p2_q10", "u76_s3_p2_m10",
            [
                ("随着", "suízhe", "seiring dengan"),
                ("网购", "wǎnggòu", "belanja daring"),
                ("网友", "wǎngyǒu", "warganet"),
                ("网址", "wǎngzhǐ", "alamat web"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 76 (无, 线上, 线下, 消息)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u76_s4_p1_q1", "无", "wú", "tanpa / tidak ada", "u76_s4_p1_opt1",
            [
                ("tanpa / tidak ada", "art_log_question", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u76_s4_p1_q2", "Susun kalimat berikut",
            "Aplikasi kamus ini tetap dapat dipakai mencari kata tanpa jaringan internet.",
            "这款 词典 应用 在 无 网络 时 也 能 查询",
            "Zhèkuǎn cídiǎn yìngyòng zài wú wǎngluò shí yě néng cháxún",
            "这款词典应用在无网络时也能查询。"
        ),
        make_match_pairs(
            "u76_s4_p1_q3", "u76_s4_p1_m3",
            [
                ("无", "wú", "tanpa / tidak ada"),
                ("线上", "xiànshàng", "daring / online"),
                ("网络", "wǎngluò", "jaringan internet"),
                ("办公", "bàngōng", "bekerja / perkantoran"),
            ]
        ),
        make_pinyin_keyboard("u76_s4_p1_q4", "无", "wú", "tanpa / tidak ada", "wu"),
        make_sentence_builder(
            "u76_s4_p1_q5", "Apa yang Anda dengar?",
            "Saat ini banyak perusahaan memadukan rapat daring dan pertemuan langsung.",
            "现在 很多 公司 开展 线上 视频 会议 办公",
            "Xiànzài hěnduō gōngsī kāizhǎn xiànshàng shìpín huìyì bàngōng",
            "现在很多公司开展线上视频会议办公。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s4_p1_q6",
            "Melalui kursus daring pelajar dari berbagai kota dapat belajar bersama.",
            "通过 线上 课堂 ， 各地 学生 能 一起 学习 。",
            "Tōngguò xiànshàng kètáng , gèdì xuésheng néng yìqǐ xuéxí .",
            "沿着 湖边 小路 ， 许多 居民 在 散步 聊天 。",
            "Yánzhe húbiān xiǎolù , xǔduō jūmín zài sànbù liáotiān .",
            "进入 秋天 季节 ， 公园 树叶 变成 金黄 颜色 。",
            "Jìnrù qiūtiān jìjié , gōngyuán shùyè biànchéng jīnhuáng yánsè .",
            "通过线上课堂，各地学生能一起学习。"
        ),
        make_picture_choice(
            "u76_s4_p1_q7", "线上", "xiànshàng", "daring / online", "u76_s4_p1_opt7",
            [
                ("daring / online", "art_edu_study", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u76_s4_p1_q8", "线上", "xiànshàng", "daring / online", "xianshang"),
        make_sentence_builder(
            "u76_s4_p1_q9", "Susun kalimat berikut",
            "Harap pastikan data rekening sudah benar tanpa ada kesalahan sedikit pun.",
            "请 核对 账户 信息 确保 准确 无 误",
            "Qǐng héduì zhànghù xìnxī quèbǎo zhǔnquè wú wù",
            "请核对账户信息，确保准确无误。"
        ),
        make_match_pairs(
            "u76_s4_p1_q10", "u76_s4_p1_m10",
            [
                ("无", "wú", "tanpa / tidak ada"),
                ("线上", "xiànshàng", "daring / online"),
                ("查询", "cháxún", "mencari / memeriksa"),
                ("确保", "quèbǎo", "memastikan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u76_s4_p2_q1", "线下", "xiànxià", "luring / offline", "u76_s4_p2_opt1",
            [
                ("luring / offline", "art_edu_school", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u76_s4_p2_q2", "Susun kalimat berikut",
            "Toko buku ini memadukan penjualan daring dan pengalaman membaca luring.",
            "这家 书店 结合 了 线上 销售 和 线下 体验",
            "Zhèjiā shūdiàn jiéhé le xiànshàng xiāoshòu hé xiànxià tǐyàn",
            "这家书店结合了线上销售和线下体验。"
        ),
        make_match_pairs(
            "u76_s4_p2_q3", "u76_s4_p2_m3",
            [
                ("线下", "xiànxià", "luring / offline"),
                ("消息", "xiāoxi", "berita / pesan"),
                ("体验", "tǐyàn", "pengalaman langsung"),
                ("好消息", "hǎoxiāoxi", "kabar gembira"),
            ]
        ),
        make_pinyin_keyboard("u76_s4_p2_q4", "线下", "xiànxià", "luring / offline", "xianxia"),
        make_sentence_builder(
            "u76_s4_p2_q5", "Apa yang Anda dengar?",
            "Saya ingin segera berbagi sebuah kabar gembira kepada kalian semua.",
            "我 有 一个 好 消息 想 马上 告诉 大家",
            "Wǒ yǒu yíge hǎo xiāoxi xiǎng mǎshàng gàosu dàjiā",
            "我有一个好消息想马上告诉大家。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s4_p2_q6",
            "Akhir pekan ini komunitas bahasa mengadakan pertemuan tatap muka luring.",
            "这个 周末 汉语 社团 将 举办 线下 交流会 。",
            "Zhège zhōumò Hànyǔ shètuán jiāng jǔbàn xiànxià jiāoliúhuì .",
            "明天 上午 社区 医院 将 安排 免费 体检 。",
            "Míngtiān shàngwǔ shèqū yīyuàn jiāng ānpái miǎnfèi tǐjiǎn .",
            "下个 星期 体育 中心 将 举行 篮球 决赛 。",
            "Xiàge xīngqī tǐyù zhōngxīn jiāng jǔxíng lánqiú juésài .",
            "这个周末汉语社团将举办线下交流会。"
        ),
        make_picture_choice(
            "u76_s4_p2_q7", "消息", "xiāoxi", "berita / pesan", "u76_s4_p2_opt7",
            [
                ("berita / pesan", "art_trophy_celebration", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u76_s4_p2_q8", "消息", "xiāoxi", "berita / pesan", "xiaoxi"),
        make_sentence_builder(
            "u76_s4_p2_q9", "Susun kalimat berikut",
            "Begitu menerima pesan darimu saya langsung membalasnya segera.",
            "一 看到 你 发来 的 消息 我 就 立刻 回复",
            "Yī kàndào nǐ fālái de xiāoxi wǒ jiù lìkè huífù",
            "一看到你发来的消息，我就立刻回复。"
        ),
        make_match_pairs(
            "u76_s4_p2_q10", "u76_s4_p2_m10",
            [
                ("无", "wú", "tanpa / tidak ada"),
                ("线上", "xiànshàng", "daring / online"),
                ("线下", "xiànxià", "luring / offline"),
                ("消息", "xiāoxi", "berita / pesan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 76 (信号, 信息, 专门, 资料)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u76_s5_p1_q1", "信号", "xìnhào", "sinyal", "u76_s5_p1_opt1",
            [
                ("sinyal", "art_gram_speedometer", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u76_s5_p1_q2", "Susun kalimat berikut",
            "Di dalam lift sinyal ponsel agak lemah sehingga suara terputus.",
            "电梯 里 手机 信号 不 太 好 声音 有点 断续",
            "Diàntī li shǒujī xìnhào bú tài hǎo shēngyīn yǒudiǎn duànxù",
            "电梯里手机信号不太好，声音有点断续。"
        ),
        make_match_pairs(
            "u76_s5_p1_q3", "u76_s5_p1_m3",
            [
                ("信号", "xìnhào", "sinyal"),
                ("信息", "xìnxī", "informasi / pesan"),
                ("保护", "bǎohù", "melindungi"),
                ("隐私", "yǐnsī", "privasi"),
            ]
        ),
        make_pinyin_keyboard("u76_s5_p1_q4", "信号", "xìnhào", "sinyal", "xinhao"),
        make_sentence_builder(
            "u76_s5_p1_q5", "Apa yang Anda dengar?",
            "Saat berselancar di internet kita wajib melindungi informasi pribadi dengan baik.",
            "上网 时 我们 务必 保护 好 个人 隐私 信息",
            "Shàngwǎng shí wǒmen wùbì bǎohù hǎo gèrén yǐnsī xìnxī",
            "上网时我们务必保护好个人隐私信息。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s5_p1_q6",
            "Jaringan sinyal di kawasan perkantoran ini sangat cepat dan stabil.",
            "这片 办公区 的 网络 信号 非常 稳定 流畅 。",
            "Zhèpiàn bàngōngqū de wǎngluò xìnhào fēicháng wěndìng liúchàng .",
            "这家 传统 书店 的 阅读 氛围 非常 安静 舒适 。",
            "Zhèjiā chuántǒng shūdiàn de yuèdú fēnwéi fēicháng ānjìng shūshì .",
            "这条 海岸 公路 的 日落 景色 非常 壮丽 迷人 。",
            "Zhètiáo hǎi'àn gōnglù de rìluò jǐngsè fēicháng zhuànglì mírén .",
            "这片办公区的网络信号非常稳定流畅。"
        ),
        make_picture_choice(
            "u76_s5_p1_q7", "信息", "xìnxī", "informasi", "u76_s5_p1_opt7",
            [
                ("informasi", "art_edu_book_chinese", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u76_s5_p1_q8", "信息", "xìnxī", "informasi / pesan", "xinxi"),
        make_sentence_builder(
            "u76_s5_p1_q9", "Susun kalimat berikut",
            "Situs web resmi menyediakan informasi pendaftaran yang akurat dan lengkap.",
            "官方 网站 提供 准确 全面 的 报名 信息",
            "Guānfāng wǎngzhàn tígōng zhǔnquè quánmiàn de bàomíng xìnxī",
            "官方网站提供准确全面的报名信息。"
        ),
        make_match_pairs(
            "u76_s5_p1_q10", "u76_s5_p1_m10",
            [
                ("信号", "xìnhào", "sinyal"),
                ("信息", "xìnxī", "informasi"),
                ("稳定", "wěndìng", "stabil"),
                ("网站", "wǎngzhàn", "situs web"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u76_s5_p2_q1", "专门", "zhuānmén", "secara khusus", "u76_s5_p2_opt1",
            [
                ("secara khusus", "art_person_guru", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u76_s5_p2_q2", "Susun kalimat berikut",
            "Aplikasi ini dirancang secara khusus untuk membantu belajar bahasa Mandarin.",
            "这款 应用 是 专门 为 学习 汉语 设计 的",
            "Zhèkuǎn yìngyòng shì zhuānmén wèi xuéxí Hànyǔ shèjì de",
            "这款应用是专门为学习汉语设计的。"
        ),
        make_match_pairs(
            "u76_s5_p2_q3", "u76_s5_p2_m3",
            [
                ("专门", "zhuānmén", "secara khusus"),
                ("资料", "zīliào", "data / bahan materi"),
                ("下载", "xiàzài", "mengunduh"),
                ("保存", "bǎocún", "menyimpan"),
            ]
        ),
        make_pinyin_keyboard("u76_s5_p2_q4", "专门", "zhuānmén", "secara khusus", "zhuanmen"),
        make_sentence_builder(
            "u76_s5_p2_q5", "Apa yang Anda dengar?",
            "Saya sudah mengunduh dan menyimpan semua materi belajar di komputer.",
            "我 已经 把 学习 资料 下载 并 保存 好 了",
            "Wǒ yǐjīng bǎ xuéxí zīliào xiàzài bìng bǎocún hǎo le",
            "我已经把学习资料下载并保存好了。",
            is_listening=True
        ),
        make_sentence_choice(
            "u76_s5_p2_q6",
            "Untuk menulis makalah ini dia mengumpulkan banyak data referensi.",
            "为了 写好 论文 ， 他 查阅 了 大量 参考 资料 。",
            "Wèile xiěhǎo lùnwén , tā cháyuè le dàliàng cānkǎo zīliào .",
            "为了 做好 蛋糕 ， 她 准备 了 新鲜 奶油 水果 。",
            "Wèile zuòhǎo dàngāo , tā zhǔnbèi le xīnxiān nǎiyóu shuǐguǒ .",
            "为了 赶上 飞机 ， 我们 提前 两小时 出发 机场 。",
            "Wèile gǎnshàng fēijī , wǒmen tíqián liǎngxiǎoshí chūfā jīchǎng .",
            "为了写好论文，他查阅了大量参考资料。"
        ),
        make_picture_choice(
            "u76_s5_p2_q7", "资料", "zīliào", "data / bahan materi", "u76_s5_p2_opt7",
            [
                ("data / bahan materi", "art_edu_notebook", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u76_s5_p2_q8", "资料", "zīliào", "data / bahan materi", "ziliao"),
        make_sentence_builder(
            "u76_s5_p2_q9", "Susun kalimat berikut",
            "Perusahaan membentuk tim khusus untuk menjaga keamanan sistem informasi.",
            "公司 专门 成立 团队 负责 信息 安全 保护",
            "Gōngsī zhuānmén chénglì tuánduì fùzé xìnxī ānquán bǎohù",
            "公司专门成立团队负责信息安全保护。"
        ),
        make_match_pairs(
            "u76_s5_p2_q10", "u76_s5_p2_m10",
            [
                ("信号", "xìnhào", "sinyal"),
                ("信息", "xìnxī", "informasi"),
                ("专门", "zhuānmén", "secara khusus"),
                ("资料", "zīliào", "data / materi"),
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
// BAB 76: Internet, Aplikasi & Komunikasi Digital - STAGE {stage_num}
// =========================================================================

val bab76Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab76Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab76Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
