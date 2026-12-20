#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 79 Kotlin Data Files (Stage 1 to Stage 5)
BAB 79: Sains, Eksperimen & Inovasi Teknologi (科学探索、实验发现与创新)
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
    for _, _, t in pairs:
        assert len(t) <= 28, f"Match pair translation too long ({len(t)}): {t}"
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
# STAGE 1: Fondasi Kosakata Inti Bab 79 (棒, 吃惊, 地球, 反对)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u79_s1_p1_q1", "棒", "bàng", "hebat / luar biasa", "u79_s1_p1_opt1",
            [
                ("hebat / luar biasa", "art_trophy_celebration", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u79_s1_p1_q2", "Susun kalimat berikut",
            "Gagasan eksperimen ilmiah yang diajukan tim kalian luar biasa sekali.",
            "你们 团队 提出 的 实验 创意 真是 太 棒 了",
            "Nǐmen tuánduì tíchū de shíyàn chuàngyì zhēnshì tài bàng le",
            "你们团队提出的实验创意真是太棒了。"
        ),
        make_match_pairs(
            "u79_s1_p1_q3", "u79_s1_p1_m3",
            [
                ("棒", "bàng", "hebat / luar biasa"),
                ("吃惊", "chījīng", "terkejut"),
                ("实验", "shíyàn", "eksperimen"),
                ("发现", "fāxiàn", "penemuan / menemukan"),
            ]
        ),
        make_pinyin_keyboard("u79_s1_p1_q4", "棒", "bàng", "hebat / luar biasa", "bang"),
        make_sentence_builder(
            "u79_s1_p1_q5", "Apa yang Anda dengar?",
            "Hasil eksperimen yang tak terduga ini membuat semua peneliti terkejut.",
            "这个 出乎意料 的 实验 结果 让 大家 十分 吃惊",
            "Zhège chūhūyìliào de shíyàn jiéguǒ ràng dàjiā shífēn chījīng",
            "这个出乎意料的实验结果让大家十分吃惊。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s1_p1_q6",
            "Mendengar berita terobosan teknologi baru itu dia terkejut sekaligus gembira.",
            "听到 科技 突破 的 消息 ， 他 既 吃惊 又 高兴 。",
            "Tīngdào kējì tūpò de xiāoxi , tā jì chījīng yòu gāoxìng .",
            "来到 海边 度假 的 酒店 ， 她 觉得 宽敞 又 舒适 。",
            "Láidào hǎibiān dùjià de jiǔdiàn , tā juéde kuānchǎng yòu shūshì .",
            "品尝 餐厅 特色 的 汤面 ， 大家 感到 鲜美 又 暖和 。",
            "Pǐncháng cāntīng tèsè de tāngmiàn , dàjiā gǎndào xiānměi yòu nuǎnhuo .",
            "听到科技突破的消息，他既吃惊又高兴。"
        ),
        make_picture_choice(
            "u79_s1_p1_q7", "吃惊", "chījīng", "terkejut", "u79_s1_p1_opt7",
            [
                ("terkejut", "art_body_face", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u79_s1_p1_q8", "吃惊", "chījīng", "terkejut", "chijing"),
        make_sentence_builder(
            "u79_s1_p1_q9", "Susun kalimat berikut",
            "Desain robot penyelamat buatan mahasiswa itu sungguh luar biasa.",
            "大学生 发明 的 救援 机器人 设计 得 真 棒",
            "Dàxuéshēng fāmíng de jiùyuán jīqìrén shèjì de zhēn bàng",
            "大学生发明的救援机器人设计得真棒。"
        ),
        make_match_pairs(
            "u79_s1_p1_q10", "u79_s1_p1_m10",
            [
                ("棒", "bàng", "hebat / luar biasa"),
                ("吃惊", "chījīng", "terkejut"),
                ("发明", "fāmíng", "menemukan / ciptakan"),
                ("突破", "tūpò", "terobosan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u79_s1_p2_q1", "地球", "dìqiú", "bumi", "u79_s1_p2_opt1",
            [
                ("bumi", "art_tour_travel", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u79_s1_p2_q2", "Susun kalimat berikut",
            "Melindungi lingkungan bumi adalah tanggung jawab bersama seluruh umat manusia.",
            "保护 地球 生态 环境 是 全人类 共同 的 责任",
            "Bǎohù dìqiú shēngtài huánjìng shì quánrénlèi gòngtóng de zérèn",
            "保护地球生态环境是全人类共同的责任。"
        ),
        make_match_pairs(
            "u79_s1_p2_q3", "u79_s1_p2_m3",
            [
                ("地球", "dìqiú", "bumi"),
                ("反对", "fǎnduì", "menentang"),
                ("太阳", "tàiyáng", "matahari"),
                ("赞成", "zànchéng", "menyetujui"),
            ]
        ),
        make_pinyin_keyboard("u79_s1_p2_q4", "地球", "dìqiú", "bumi", "diqiu"),
        make_sentence_builder(
            "u79_s1_p2_q5", "Apa yang Anda dengar?",
            "Para ilmuwan menentang keras proyek yang dapat merusak keseimbangan alam.",
            "科学家 们 坚决 反对 破坏 自然 生态 的 行为",
            "Kēxuéjiā men jiānjué fǎnduì pòhuài zìrán shēngtài de xíngwéi",
            "科学家们坚决反对破坏自然生态的行为。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s1_p2_q6",
            "Usulan riset energi bersih ini disetujui semua dan tidak ada yang menentang.",
            "这项 清洁 能源 方案 大家 都 赞成 ， 没有 人 反对 。",
            "Zhèxiàng qīngjié néngyuán fāng'àn dàjiā dōu zànchéng , méiyǒu rén fǎnduì .",
            "这家 传统 书店 环境 非常 安静 ， 适合 安心 阅读 。",
            "Zhèjiā chuántǒng shūdiàn huánjìng fēicháng ānjìng , shìhé ānxīn yuèdú .",
            "明天 上午 火车 八点 准时 发车 ， 大家 提前 到站 。",
            "Míngtiān shàngwǔ huǒchē bādiǎn zhǔnshí fāchē , dàjiā tíqián dàozhàn .",
            "这项清洁能源方案大家都赞成，没有人反对。"
        ),
        make_picture_choice(
            "u79_s1_p2_q7", "反对", "fǎnduì", "menentang", "u79_s1_p2_opt7",
            [
                ("menentang", "art_log_question", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u79_s1_p2_q8", "反对", "fǎnduì", "menentang", "fandui"),
        make_sentence_builder(
            "u79_s1_p2_q9", "Susun kalimat berikut",
            "Bumi mengelilingi matahari satu putaran penuh memerlukan waktu satu tahun.",
            "地球 围绕 太阳 转 一圈 需要 一年 时间",
            "Dìqiú wéirào tàiyáng zhuàn yìquān xūyào yìnián shíjiān",
            "地球围绕太阳转一圈需要一年时间。"
        ),
        make_match_pairs(
            "u79_s1_p2_q10", "u79_s1_p2_m10",
            [
                ("棒", "bàng", "hebat"),
                ("吃惊", "chījīng", "terkejut"),
                ("地球", "dìqiú", "bumi"),
                ("反对", "fǎnduì", "menentang"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 79 (挂, 基本上, 基础, 技术)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u79_s2_p1_q1", "挂", "guà", "menggantung", "u79_s2_p1_opt1",
            [
                ("menggantung", "art_hobby_painting", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u79_s2_p1_q2", "Susun kalimat berikut",
            "Di dinding laboratorium terpasang sebuah peta langit berbintang yang besar.",
            "实验室 的 墙 上 挂着 一幅 巨大 的 星空图",
            "Shíyànshì de qiáng shang guàzhe yìfú jùdà de xīngkōngtú",
            "实验室的墙上挂着一幅巨大的星空图。"
        ),
        make_match_pairs(
            "u79_s2_p1_q3", "u79_s2_p1_m3",
            [
                ("挂", "guà", "menggantung"),
                ("基本上", "jīběnshàng", "pada dasarnya"),
                ("墙上", "qiángshang", "di dinding"),
                ("完成", "wánchéng", "selesai / menuntaskan"),
            ]
        ),
        make_pinyin_keyboard("u79_s2_p1_q4", "挂", "guà", "menggantung", "gua"),
        make_sentence_builder(
            "u79_s2_p1_q5", "Apa yang Anda dengar?",
            "Tahap uji coba pertama perangkat baru ini pada dasarnya sudah selesai.",
            "新 设备 的 第一 阶段 测试 基本上 完成 了",
            "Xīn shèbèi de dì-yī jiēduàn cèshì jīběnshàng wánchéng le",
            "新设备的第一阶段测试基本上完成了。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s2_p1_q6",
            "Hasil eksperimen kali ini pada dasarnya sesuai dengan perkiraan teori.",
            "这次 实验 数据 基本上 符合 理论 预测 。",
            "Zhècì shíyàn shùjù jīběnshàng fúhé lǐlùn yùcè .",
            "这家 餐厅 菜单 最近 新增 许多 特色 小吃 。",
            "Zhèjiā cāntīng càidān zuìjìn xīnzēng xǔduō tèsè xiǎochī .",
            "这趟 国际 列车 途中 经过 多个 风景 城市 。",
            "Zhètàng guójì lièchē túzhōng jīngguò duōge fēngjǐng chéngshì .",
            "这次实验数据基本上符合理论预测。"
        ),
        make_picture_choice(
            "u79_s2_p1_q7", "基本上", "jīběnshàng", "pada dasarnya", "u79_s2_p1_opt7",
            [
                ("pada dasarnya", "art_gram_compare_scale", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u79_s2_p1_q8", "基本上", "jīběnshàng", "pada dasarnya", "jibenshang"),
        make_sentence_builder(
            "u79_s2_p1_q9", "Susun kalimat berikut",
            "Masuk ruang kerja silakan gantung jas hujan di dekat pintu.",
            "进门 后 请 把 外套 挂 在 门口 衣架 上",
            "Jìnmén hòu qǐng bǎ wàitào guà zài ménkǒu yījià shang",
            "进门后请把外套挂在门口衣架上。"
        ),
        make_match_pairs(
            "u79_s2_p1_q10", "u79_s2_p1_m10",
            [
                ("挂", "guà", "menggantung"),
                ("基本上", "jīběnshàng", "pada dasarnya"),
                ("预测", "yùcè", "perkiraan / prediksi"),
                ("测试", "cèshì", "pengujian"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u79_s2_p2_q1", "基础", "jīchǔ", "dasar / fondasi", "u79_s2_p2_opt1",
            [
                ("dasar / fondasi", "art_edu_book_chinese", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u79_s2_p2_q2", "Susun kalimat berikut",
            "Matematika dan fisika merupakan fondasi penting bagi penelitian ilmu pengetahuan.",
            "数学 和 物理 是 科学 研究 的 重要 基础",
            "Shùxué hé wùlǐ shì kēxué yánjiū de zhòngyào jīchǔ",
            "数学和物理是科学研究的重要基础。"
        ),
        make_match_pairs(
            "u79_s2_p2_q3", "u79_s2_p2_m3",
            [
                ("基础", "jīchǔ", "dasar / fondasi"),
                ("技术", "jìshù", "teknologi"),
                ("研发", "yánfā", "riset & pengembangan"),
                ("物理", "wùlǐ", "fisika"),
            ]
        ),
        make_pinyin_keyboard("u79_s2_p2_q4", "基础", "jīchǔ", "dasar / fondasi", "jichu"),
        make_sentence_builder(
            "u79_s2_p2_q5", "Apa yang Anda dengar?",
            "Teknologi kecerdasan buatan mengubah cara kerja dan belajar manusia modern.",
            "人工智能 技术 正在 深刻 改变 人类 生活 方式",
            "Réngōngzhìnéng jìshù zhèngzài shēnkè gǎibiàn rénlèi shēnghuó fāngshì",
            "人工智能技术正在深刻改变人类生活方式。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s2_p2_q6",
            "Belajar bahasa Mandarin sejak awal perlu membangun fondasi pelafalan kuat.",
            "学 汉语 从 一开始 就 要 打好 发音 基础 。",
            "Xué Hànyǔ cóng yìkāishǐ jiù yào dǎhǎo fāyīn jīchǔ .",
            "去 公园 散步 的 时候 顺便 拍了 许多 照片 。",
            "Qù gōngyuán sànbù de shíhou shùnbiàn pāile xǔduō zhàopiàn .",
            "在 厨房 做菜 的 时候 记得 放入 少量 食盐 。",
            "Zài chúfáng zuòcài de shíhou jìde fàngrù shǎoliàng shíyán .",
            "学汉语从一开始就要打好发音基础。"
        ),
        make_picture_choice(
            "u79_s2_p2_q7", "技术", "jìshù", "teknologi", "u79_s2_p2_opt7",
            [
                ("teknologi", "art_work_office", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u79_s2_p2_q8", "技术", "jìshù", "teknologi", "jishu"),
        make_sentence_builder(
            "u79_s2_p2_q9", "Susun kalimat berikut",
            "Teknologi baru ini bukan hanya hemat energi melainkan juga ramah lingkungan.",
            "这项 新 技术 不仅 节能 而且 非常 环保",
            "Zhèxiàng xīn jìshù bùjǐn jiénéng érqiě fēicháng huánbǎo",
            "这项新技术不仅节能而且非常环保。"
        ),
        make_match_pairs(
            "u79_s2_p2_q10", "u79_s2_p2_m10",
            [
                ("挂", "guà", "menggantung"),
                ("基本上", "jīběnshàng", "pada dasarnya"),
                ("基础", "jīchǔ", "dasar / fondasi"),
                ("技术", "jìshù", "teknologi"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 79 (考生, 科技, 科学, 厉害)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u79_s3_p1_q1", "考生", "kǎoshēng", "peserta ujian", "u79_s3_p1_opt1",
            [
                ("peserta ujian", "art_person_murid", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u79_s3_p1_q2", "Susun kalimat berikut",
            "Semua peserta ujian masuk ruang kelas dengan tertib dan tenang.",
            "所有 考生 按 顺序 安静 地 进入 考场",
            "Suǒyǒu kǎoshēng àn shùnxù ānjìng de jìnrù kǎochǎng",
            "所有考生按顺序安静地进入考场。"
        ),
        make_match_pairs(
            "u79_s3_p1_q3", "u79_s3_p1_m3",
            [
                ("考生", "kǎoshēng", "peserta ujian"),
                ("科技", "kējì", "sains & teknologi"),
                ("馆", "guǎn", "gedung / museum"),
                ("进步", "jìnbù", "kemajuan"),
            ]
        ),
        make_pinyin_keyboard("u79_s3_p1_q4", "考生", "kǎoshēng", "peserta ujian", "kaosheng"),
        make_sentence_builder(
            "u79_s3_p1_q5", "Apa yang Anda dengar?",
            "Kemajuan sains dan teknologi modern mendorong perkembangan masyarakat pesat.",
            "现代 科技 创新 推动 了 社会 快速 进步",
            "Xiàndài kējì chuàngxīn tuīdòng le shèhuì kuàisù jìnbù",
            "现代科技创新推动了社会快速进步。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s3_p1_q6",
            "Akhir pekan ini banyak orang tua mengajak anak mengunjungi museum iptek.",
            "周末 许多 父母 带 孩子 参观 科技 馆 。",
            "Zhōumò xǔduō fùmǔ dài háizi cānguān kējì guǎn .",
            "冬天 许多 朋友 喜欢 一起 吃 热 羊肉汤 。",
            "Dōngtiān xǔduō péngyou xǐhuan yìqǐ chī rè yángròutāng .",
            "早上 许多 居民 习惯 在 公园 练习 太极 。",
            "Zǎoshang xǔduō jūmín xíguàn zài gōngyuán liànxí tàijí .",
            "周末许多父母带孩子参观科技馆。"
        ),
        make_picture_choice(
            "u79_s3_p1_q7", "科技", "kējì", "sains & teknologi", "u79_s3_p1_opt7",
            [
                ("sains & teknologi", "art_edu_school", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u79_s3_p1_q8", "科技", "kējì", "sains dan teknologi", "keji"),
        make_sentence_builder(
            "u79_s3_p1_q9", "Susun kalimat berikut",
            "Harap seluruh peserta ujian memeriksa kartu identitas sebelum masuk ruangan.",
            "请 各位 考生 进场 前 检查 好 证件",
            "Qǐng gèwèi kǎoshēng jìnchǎng qián jiǎnchá hǎo zhèngjiàn",
            "请各位考生进场前检查好证件。"
        ),
        make_match_pairs(
            "u79_s3_p1_q10", "u79_s3_p1_m10",
            [
                ("考生", "kǎoshēng", "peserta ujian"),
                ("科技", "kējì", "sains & teknologi"),
                ("推动", "tuīdòng", "mendorong maju"),
                ("考场", "kǎochǎng", "ruang ujian"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u79_s3_p2_q1", "科学", "kēxué", "sains / ilmiah", "u79_s3_p2_opt1",
            [
                ("sains / ilmiah", "art_edu_study", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u79_s3_p2_q2", "Susun kalimat berikut",
            "Metode belajar yang ilmiah membantu kita menguasai bahasa lebih efisien.",
            "科学 的 学习 方法 能 提高 记忆 效率",
            "Kēxué de xuéxí fāngfǎ néng tígāo jìyì xiàolǜ",
            "科学的学习方法能提高记忆效率。"
        ),
        make_match_pairs(
            "u79_s3_p2_q3", "u79_s3_p2_m3",
            [
                ("科学", "kēxué", "sains / ilmiah"),
                ("厉害", "lìhai", "hebat / luar biasa"),
                ("精神", "jīngshén", "semangat"),
                ("探索", "tànsuǒ", "menjelajah / eksplorasi"),
            ]
        ),
        make_pinyin_keyboard("u79_s3_p2_q4", "科学", "kēxué", "sains / ilmiah", "kexue"),
        make_sentence_builder(
            "u79_s3_p2_q5", "Apa yang Anda dengar?",
            "Insinyur muda ini sungguh hebat, dia merancang program pintar dalam sehari.",
            "这位 年轻 工程师 真 厉害 一天 就 写出 程序",
            "Zhèwèi niánqīng gōngchéngshī zhēn lìhai yìtiān jiù xiěchū chéngxù",
            "这位年轻工程师真厉害，一天就写出程序。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s3_p2_q6",
            "Eksperimen ilmiah menuntut sikap teliti, sabar, dan menghormati fakta.",
            "科学 实验 要求 我们 保持 严谨 认真 的 态度 。",
            "Kēxué shíyàn yāoqiú wǒmen bǎochí yánjǐn rènzhēn de tàidu .",
            "周末 旅游 安排 我们 一起 参观 著名 博物馆 。",
            "Zhōumò lǚyóu ānpái wǒmen yìqǐ cānguān zhùmíng bówùguǎn .",
            "今天 食堂 窗口 提供 许多 清淡 美味 的 蔬菜 。",
            "Jīntiān shítáng chuāngkǒu tígōng xǔduō qīngdàn měiwèi de shūcài .",
            "科学实验要求我们保持严谨认真的态度。"
        ),
        make_picture_choice(
            "u79_s3_p2_q7", "厉害", "lìhai", "hebat / luar biasa", "u79_s3_p2_opt7",
            [
                ("hebat / luar biasa", "art_eval_trophy", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("tidur", "art_action_sleep", False),
            ]
        ),
        make_pinyin_keyboard("u79_s3_p2_q8", "厉害", "lìhai", "hebat / luar biasa", "lihai"),
        make_sentence_builder(
            "u79_s3_p2_q9", "Susun kalimat berikut",
            "Di luar angin bertiup sangat kencang, harap tutup semua jendela.",
            "外面 的 风 刮得 很 厉害 请 关好 窗户",
            "Wàimiàn de fēng guāde hěn lìhai qǐng guānhǎo chuānghu",
            "外面的风刮得很厉害，请关好窗户。"
        ),
        make_match_pairs(
            "u79_s3_p2_q10", "u79_s3_p2_m10",
            [
                ("考生", "kǎoshēng", "peserta ujian"),
                ("科技", "kējì", "sains & teknologi"),
                ("科学", "kēxué", "sains / ilmiah"),
                ("厉害", "lìhai", "hebat / dahsyat"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 79 (数量, 说法, 推出, 无聊)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u79_s4_p1_q1", "数量", "shùliàng", "jumlah / kuantitas", "u79_s4_p1_opt1",
            [
                ("jumlah / kuantitas", "art_gram_compare_scale", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u79_s4_p1_q2", "Susun kalimat berikut",
            "Jumlah paten teknologi yang didaftarkan tahun ini meningkat pesat.",
            "今年 申请 的 科技 专利 数量 大幅 增长",
            "Jīnnián shēnqǐng de kējì zhuānlì shùliàng dàfú zēngzhǎng",
            "今年申请的科技专利数量大幅增长。"
        ),
        make_match_pairs(
            "u79_s4_p1_q3", "u79_s4_p1_m3",
            [
                ("数量", "shùliàng", "jumlah / kuantitas"),
                ("说法", "shuōfǎ", "pernyataan / pendapat"),
                ("专利", "zhuānlì", "hak paten"),
                ("依据", "yījù", "dasar / landasan"),
            ]
        ),
        make_pinyin_keyboard("u79_s4_p1_q4", "数量", "shùliàng", "jumlah / kuantitas", "shuliang"),
        make_sentence_builder(
            "u79_s4_p1_q5", "Apa yang Anda dengar?",
            "Pernyataan itu tidak memiliki dasar ilmiah sehingga tidak dapat dipercaya.",
            "那种 说法 没有 科学 依据 不能 随便 相信",
            "Nàzhǒng shuōfǎ méiyǒu kēxué yījù bùnéng suíbiàn xiāngxìn",
            "那种说法没有科学依据，不能随便相信。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s4_p1_q6",
            "Mengenai fenomena alam ini para pakar memiliki berbagai pandangan.",
            "关于 这个 现象 专家 们 有 不同 的 说法 。",
            "Guānyú zhège xiànxiàng zhuānjiā men yǒu bùtóng de shuōfǎ .",
            "沿着 这条 街道 往前 走 就 到 地铁站 。",
            "Yánzhe zhètiáo jiēdào wǎngqián zǒu jiù dào dìtiězhàn .",
            "打开 这扇 窗户 能够 看见 美丽 的 湖景 。",
            "Dǎkāi zhèshàn chuānghu nénggòu kànjiàn měilì de hújǐng .",
            "关于这个现象专家们有不同的说法。"
        ),
        make_picture_choice(
            "u79_s4_p1_q7", "说法", "shuōfǎ", "pernyataan / pendapat", "u79_s4_p1_opt7",
            [
                ("pernyataan / pendapat", "art_body_mouth", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u79_s4_p1_q8", "说法", "shuōfǎ", "pernyataan / pendapat", "shuofa"),
        make_sentence_builder(
            "u79_s4_p1_q9", "Susun kalimat berikut",
            "Kita bukan hanya memperhatikan jumlah melainkan juga kualitas penelitian.",
            "我们 不仅 看重 数量 更 要 保证 研究 质量",
            "Wǒmen bùjǐn kànzhòng shùliàng gèng yào bǎozhèng yánjiū zhìliàng",
            "我们不仅看重数量，更要保证研究质量。"
        ),
        make_match_pairs(
            "u79_s4_p1_q10", "u79_s4_p1_m10",
            [
                ("数量", "shùliàng", "jumlah / kuantitas"),
                ("说法", "shuōfǎ", "pernyataan / pendapat"),
                ("现象", "xiànxiàng", "fenomena"),
                ("看重", "kànzhòng", "mengutamakan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u79_s4_p2_q1", "推出", "tuīchū", "meluncurkan", "u79_s4_p2_opt1",
            [
                ("meluncurkan", "art_pos_front", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u79_s4_p2_q2", "Susun kalimat berikut",
            "Laboratorium inovasi meluncurkan kendaraan listrik hemat energi generasi baru.",
            "公司 正式 推出 了 新 一代 节能 电动 汽车",
            "Gōngsī zhèngshì tuīchū le xīn yídài jiénéng diàndòng qìchē",
            "公司正式推出了新一代节能电动汽车。"
        ),
        make_match_pairs(
            "u79_s4_p2_q3", "u79_s4_p2_m3",
            [
                ("推出", "tuīchū", "meluncurkan"),
                ("无聊", "wúliáo", "membosankan"),
                ("正式", "zhèngshì", "resmi"),
                ("充实", "chōngshí", "penuh makna / padat"),
            ]
        ),
        make_pinyin_keyboard("u79_s4_p2_q4", "推出", "tuīchū", "meluncurkan / memperkenalkan", "tuichu"),
        make_sentence_builder(
            "u79_s4_p2_q5", "Apa yang Anda dengar?",
            "Eksperimen sains praktis ini sangat seru dan sama sekali tidak membosankan.",
            "这些 动手 科学 实验 非常 有趣 一点 也不 无聊",
            "Zhèxiē dòngshǒu kēxué shíyàn fēicháng yǒuqù yìdiǎn yěbù wúliáo",
            "这些动手科学实验非常有趣，一点也不无聊。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s4_p2_q6",
            "Saat merasa bosan di akhir pekan saya suka membaca buku sains populer.",
            "周末 觉得 无聊 时 我 喜欢 看 科普 书籍 。",
            "Zhōumò juéde wúliáo shí wǒ xǐhuan kàn kēpǔ shūjí .",
            "每天 早晨 起床 后 我 习惯 喝杯 温热 白水 。",
            "Měitiān zǎochen qǐchuáng hòu wǒ xíguàn hēbēi wēnrè báishuǐ .",
            "放学 回家 路上 经常 遇见 热情 的 邻居 。",
            "Fàngxué huíjiā lùshang jīngcháng yùjiàn rèqíng de línjū .",
            "周末觉得无聊时我喜欢看科普书籍。"
        ),
        make_picture_choice(
            "u79_s4_p2_q7", "无聊", "wúliáo", "membosankan", "u79_s4_p2_opt7",
            [
                ("membosankan", "art_action_sleep", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u79_s4_p2_q8", "无聊", "wúliáo", "membosankan", "wuliao"),
        make_sentence_builder(
            "u79_s4_p2_q9", "Susun kalimat berikut",
            "Tahun ini mereka meluncurkan perangkat lunak terjemahan suara real-time.",
            "他们 今年 推出 了 实时 语音 翻译 软件",
            "Tāmen jīnnián tuīchū le shíshí yǔyīn fānyì ruǎnjiàn",
            "他们今年推出了实时语音翻译软件。"
        ),
        make_match_pairs(
            "u79_s4_p2_q10", "u79_s4_p2_m10",
            [
                ("数量", "shùliàng", "jumlah / kuantitas"),
                ("说法", "shuōfǎ", "pernyataan"),
                ("推出", "tuīchū", "meluncurkan"),
                ("无聊", "wúliáo", "membosankan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 79 (现有, 详细, 阳光, 以内)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u79_s5_p1_q1", "现有", "xiànyǒu", "yang ada saat ini", "u79_s5_p1_opt1",
            [
                ("yang ada saat ini", "art_cal_today", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u79_s5_p1_q2", "Susun kalimat berikut",
            "Kita perlu memanfaatkan semaksimal mungkin peralatan laboratorium yang ada saat ini.",
            "我们 要 充分 利用 现有 的 实验 设备",
            "Wǒmen yào chōngfèn lìyòng xiànyǒu de shíyàn shèbèi",
            "我们要充分利用现有的实验设备。"
        ),
        make_match_pairs(
            "u79_s5_p1_q3", "u79_s5_p1_m3",
            [
                ("现有", "xiànyǒu", "yang ada saat ini"),
                ("详细", "xiángxì", "rinci / detail"),
                ("利用", "lìyòng", "memanfaatkan"),
                ("记录", "jìlù", "mencatat"),
            ]
        ),
        make_pinyin_keyboard("u79_s5_p1_q4", "现有", "xiànyǒu", "yang ada saat ini", "xianyou"),
        make_sentence_builder(
            "u79_s5_p1_q5", "Apa yang Anda dengar?",
            "Peneliti mencatat setiap langkah eksperimen dengan sangat rinci dan teliti.",
            "研究员 详细 记录 了 实验 的 每个 步骤",
            "Yánjiūyuán xiángxì jìlù le shíyàn de měige bùzhòu",
            "研究员详细记录了实验的每个步骤。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s5_p1_q6",
            "Laporan riset ini menjelaskan data percobaan secara sangat rinci.",
            "这份 报告 对 实验 数据 做 了 详细 说明 。",
            "Zhèfèn bàogào duì shíyàn shùjù zuò le xiángxì shuōmíng .",
            "这家 餐厅 对 特色 菜品 做 了 优惠 促销 。",
            "Zhèjiā cāntīng duì tèsè càipǐn zuò le yōuhuì cùxiāo .",
            "这座 公园 对 古代 树木 做 了 精心 保护 。",
            "Zhèzuò gōngyuán duì gǔdài shùmù zuò le jīngxīn bǎohù .",
            "这份报告对实验数据做了详细说明。"
        ),
        make_picture_choice(
            "u79_s5_p1_q7", "详细", "xiángxì", "rinci / detail", "u79_s5_p1_opt7",
            [
                ("rinci / detail", "art_edu_notebook", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u79_s5_p1_q8", "详细", "xiángxì", "rinci / detail", "xiangxi"),
        make_sentence_builder(
            "u79_s5_p1_q9", "Susun kalimat berikut",
            "Berdasarkan data yang ada saat ini, proyek ini sangat layak diteruskan.",
            "根据 现有 资料 这个 创新 项目 很有 前景",
            "Gēnjù xiànyǒu zīliào zhège chuàngxīn xiàngmù hěnyǒu qiánjǐng",
            "根据现有资料，这个创新项目很有前景。"
        ),
        make_match_pairs(
            "u79_s5_p1_q10", "u79_s5_p1_m10",
            [
                ("现有", "xiànyǒu", "yang ada saat ini"),
                ("详细", "xiángxì", "rinci / detail"),
                ("步骤", "bùzhòu", "langkah-langkah"),
                ("前景", "qiánjǐng", "prospek masa depan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u79_s5_p2_q1", "阳光", "yángguāng", "sinar matahari", "u79_s5_p2_opt1",
            [
                ("sinar matahari", "art_weather_sunny", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u79_s5_p2_q2", "Susun kalimat berikut",
            "Panel surya mampu mengubah sinar matahari menjadi listrik bersih.",
            "太阳能板 能 把 阳光 转化 为 清洁 电能",
            "Tàiyángnéngbǎn néng bǎ yángguāng zhuǎnhuà wéi qīngjié diànnéng",
            "太阳能板能把阳光转化为清洁电能。"
        ),
        make_match_pairs(
            "u79_s5_p2_q3", "u79_s5_p2_m3",
            [
                ("阳光", "yángguāng", "sinar matahari"),
                ("以内", "yǐnèi", "dalam batas / di dalam"),
                ("电能", "diànnéng", "energi listrik"),
                ("范围", "fànwéi", "cakupan / rentang"),
            ]
        ),
        make_pinyin_keyboard("u79_s5_p2_q4", "阳光", "yángguāng", "sinar matahari", "yangguang"),
        make_sentence_builder(
            "u79_s5_p2_q5", "Apa yang Anda dengar?",
            "Program komputer ini mampu menyelesaikan perhitungan rumit dalam satu menit.",
            "这个 程序 能 在 一分钟 以内 完成 复杂 计算",
            "Zhège chéngxù néng zài yìfēnzhōng yǐnèi wánchéng fùzá jìsuàn",
            "这个程序能在一分钟以内完成复杂计算。",
            is_listening=True
        ),
        make_sentence_choice(
            "u79_s5_p2_q6",
            "Dalam jarak satu kilometer dari kampus terdapat perpustakaan dan stasiun.",
            "学校 一公里 以内 有 图书馆 和 地铁站 。",
            "Xuéxiào yìgōnglǐ yǐnèi yǒu túshūguǎn hé dìtiězhàn .",
            "公园 湖边 附近 有 许多 漂亮 的 玫瑰花 。",
            "Gōngyuán húbiān fùjìn yǒu xǔduō piàoliang de méiguīhuā .",
            "厨房 桌子 上面 有 刚 烤好 的 香甜 面包 。",
            "Chúfáng zhuōzi shàngmian yǒu gāng kǎohǎo de xiāngtián miànbāo .",
            "学校一公里以内有图书馆和地铁站。"
        ),
        make_picture_choice(
            "u79_s5_p2_q7", "以内", "yǐnèi", "dalam batas / di dalam", "u79_s5_p2_opt7",
            [
                ("dalam batas / di dalam", "art_pos_in", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u79_s5_p2_q8", "以内", "yǐnèi", "dalam batas / di dalam", "yinei"),
        make_sentence_builder(
            "u79_s5_p2_q9", "Susun kalimat berikut",
            "Sinar matahari pagi menyinari seluruh ruang kelas terasa hangat cerah.",
            "清晨 的 阳光 照进 教室 显得 温暖 明亮",
            "Qīngchén de yángguāng zhàojìn jiàoshì xiǎnde wēnnuǎn míngliàng",
            "清晨的阳光照进教室，显得温暖明亮。"
        ),
        make_match_pairs(
            "u79_s5_p2_q10", "u79_s5_p2_m10",
            [
                ("现有", "xiànyǒu", "yang ada saat ini"),
                ("详细", "xiángxì", "rinci / detail"),
                ("阳光", "yángguāng", "sinar matahari"),
                ("以内", "yǐnèi", "dalam batas"),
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
// BAB 79: Sains, Eksperimen & Inovasi Teknologi - STAGE {stage_num}
// =========================================================================

val bab79Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab79Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab79Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
