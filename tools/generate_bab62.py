#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for HaloHanzi Bab 62 Kotlin Data Files (Stage 1 to Stage 5)
BAB 62 (HSK 4): Penelitian, Ujian & Prestasi Belajar (学术研究、考试评估与学业)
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
# STAGE 1: Fondasi Kosakata Inti Bab 62 (报考, 背, 笔试, 不论)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u62_s1_p1_q1", "报考", "bàokǎo", "mendaftar ujian", "u62_s1_p1_opt1",
            [
                ("mendaftar ujian", "art_edu_exam_test", True),
                ("hujan", "art_weather_rain", False),
                ("kereta", "art_trans_train", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u62_s1_p1_q2", "Susun kalimat berikut",
            "Tahun ini dia berencana mendaftar ujian jurusan sastra Tiongkok.",
            "她 今年 打算 报考 中文 专业",
            "Tā jīnnián dǎsuàn bàokǎo Zhōngwén zhuānyè",
            "她今年打算报考中文专业。"
        ),
        make_match_pairs(
            "u62_s1_p1_q3", "u62_s1_p1_m3",
            [
                ("报考", "bàokǎo", "mendaftar ujian"),
                ("背", "bēi", "memanggul di punggung"),
                ("书包", "shūbāo", "tas sekolah"),
                ("中文", "Zhōngwén", "bahasa Mandarin"),
            ]
        ),
        make_pinyin_keyboard("u62_s1_p1_q4", "报考", "bàokǎo", "mendaftar ujian", "baokao"),
        make_sentence_builder(
            "u62_s1_p1_q5", "Apa yang Anda dengar?",
            "Setiap pagi adik laki-laki menggendong tas sekolah pergi ke sekolah.",
            "每天 早上 弟弟 背 着 书包 去 上学",
            "Měitiān zǎoshang dìdi bēi zhe shūbāo qù shàngxué",
            "每天早上弟弟背着书包去上学。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s1_p1_q6",
            "Banyak siswa mendaftar ujian pascasarjana di universitas ternama itu.",
            "许多 学生 报考 了 这所 著名 大学",
            "Xǔduō xuésheng bàokǎo le zhèsuǒ zhùmíng dàxué",
            "许多 游客 参观 了 这座 古老 公园",
            "Xǔduō yóukè cānguān le zhèzuò gǔlǎo gōngyuán",
            "许多 邻居 参加 了 这场 社区 晚会",
            "Xǔduō línjū cānjiā le zhèchǎng shèqū wǎnhuì",
            "许多学生报考了这所著名大学。"
        ),
        make_picture_choice(
            "u62_s1_p1_q7", "背", "bēi", "memanggul tas", "u62_s1_p1_opt7",
            [
                ("memanggul tas", "art_cloth_bag", True),
                ("mobil", "art_trans_car", False),
                ("hotel", "art_tour_hotel", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u62_s1_p1_q8", "背", "bēi", "membawa di punggung", "bei"),
        make_sentence_builder(
            "u62_s1_p1_q9", "Susun kalimat berikut",
            "Dia menggendong ransel besar mendaki menuju puncak gunung.",
            "他 背 着 大 背包 爬 上 山顶",
            "Tā bēi zhe dà bēibāo pá shàng shāndǐng",
            "他背着大背包爬上山顶。"
        ),
        make_match_pairs(
            "u62_s1_p1_q10", "u62_s1_p1_m10",
            [
                ("报考", "bàokǎo", "mendaftar ujian"),
                ("背", "bēi", "memanggul"),
                ("背包", "bēibāo", "tas ransel"),
                ("山顶", "shāndǐng", "puncak gunung"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u62_s1_p2_q1", "笔试", "bǐshì", "ujian tertulis", "u62_s1_p2_opt1",
            [
                ("ujian tertulis", "art_edu_pen_pencil", True),
                ("jam", "art_time_clock", False),
                ("dingin", "art_weather_cold", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_sentence_builder(
            "u62_s1_p2_q2", "Susun kalimat berikut",
            "Setelah lulus ujian tertulis barulah boleh mengikuti sesi wawancara.",
            "通过 笔试 后 才能 参加 面试",
            "Tōngguò bǐshì hòu cáinéng cānjiā miànshì",
            "通过笔试后才能参加面试。"
        ),
        make_match_pairs(
            "u62_s1_p2_q3", "u62_s1_p2_m3",
            [
                ("笔试", "bǐshì", "ujian tertulis"),
                ("不论", "búlùn", "tidak peduli / bagaimanapun"),
                ("坚持", "jiānchí", "gigih bertahan"),
                ("面试", "miànshì", "wawancara"),
            ]
        ),
        make_pinyin_keyboard("u62_s1_p2_q4", "笔试", "bǐshì", "ujian tertulis", "bishi"),
        make_sentence_builder(
            "u62_s1_p2_q5", "Apa yang Anda dengar?",
            "Bagaimanapun cuacanya, dia selalu berlatih lari setiap pagi.",
            "不论 天气 怎样 他 都 坚持 晨跑",
            "Búlùn tiānqì zěnyàng tā dōu jiānchí chénpǎo",
            "不论天气怎样，他都坚持晨跑。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s1_p2_q6",
            "Ujian tertulis bahasa Mandarin akan dimulai tepat pukul sembilan pagi.",
            "汉语 笔试 将 于 上午 九点 准时 开始",
            "Hànyǔ bǐshì jiāng yú shàngwǔ jiǔdiǎn zhǔnshí kāishǐ",
            "国际 航班 将 于 下午 三点 顺利 降落",
            "Guójì hángbān jiāng yú xiàwǔ sāndiǎn shùnlì jiàngluò",
            "校园 晚会 将 于 晚上 七点 正式 举行",
            "Xiàoyuán wǎnhuì jiāng yú wǎnshang qīdiǎn zhèngshì jǔxíng",
            "汉语笔试将于上午九点准时开始。"
        ),
        make_picture_choice(
            "u62_s1_p2_q7", "不论", "búlùn", "bagaimanapun", "u62_s1_p2_opt7",
            [
                ("bagaimanapun", "art_cal_week_cycle", True),
                ("bunga", "art_nature_flower", False),
                ("sepatu", "art_cloth_shoes", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u62_s1_p2_q8", "不论", "búlùn", "tidak peduli / bagaimanapun", "bulun"),
        make_sentence_builder(
            "u62_s1_p2_q9", "Susun kalimat berikut",
            "Tidak peduli siapa yang datang, kami semua menyambut hangat.",
            "不论 谁 来 我们 都 热情 欢迎",
            "Búlùn shéi lái wǒmen dōu rèqíng huānyíng",
            "不论谁来，我们都热情欢迎。"
        ),
        make_match_pairs(
            "u62_s1_p2_q10", "u62_s1_p2_m10",
            [
                ("报考", "bàokǎo", "mendaftar ujian"),
                ("背", "bēi", "memanggul"),
                ("笔试", "bǐshì", "ujian tertulis"),
                ("不论", "búlùn", "tidak peduli"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 62 (达到, 调查, 方式, 分数)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u62_s2_p1_q1", "达到", "dádào", "mencapai", "u62_s2_p1_opt1",
            [
                ("mencapai", "art_trophy_celebration", True),
                ("tidur", "art_action_sleep", False),
                ("roti", "art_food_bread", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_sentence_builder(
            "u62_s2_p1_q2", "Susun kalimat berikut",
            "Hasil latihan kali ini akhirnya mencapai target yang diharapkan.",
            "这次 训练 的 效果 达到 了 预期 目标",
            "Zhècì xùnliàn de xiàoguǒ dádào le yùqī mùbiāo",
            "这次训练的效果达到了预期目标。"
        ),
        make_match_pairs(
            "u62_s2_p1_q3", "u62_s2_p1_m3",
            [
                ("达到", "dádào", "mencapai"),
                ("调查", "diàochá", "menyelidiki / survei"),
                ("目标", "mùbiāo", "target tujuan"),
                ("报告", "bàogào", "laporan"),
            ]
        ),
        make_pinyin_keyboard("u62_s2_p1_q4", "达到", "dádào", "mencapai", "dadao"),
        make_sentence_builder(
            "u62_s2_p1_q5", "Apa yang Anda dengar?",
            "Tim peneliti sedang melakukan survei terhadap kebiasaan belajar mahasiswa.",
            "研究 小组 正在 调查 学生 的 学习 习惯",
            "Yánjiū xiǎozǔ zhèngzài diàochá xuésheng de xuéxí xíguàn",
            "研究小组正在调查学生的学习习惯。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s2_p1_q6",
            "Berdasarkan hasil survei, sebagian besar siswa menyukai kelas interaktif.",
            "根据 调查 结果 多数 学生 喜欢 互动 课堂",
            "Gēnjù diàochá jiéguǒ duōshù xuésheng xǐhuan hùdòng kètáng",
            "根据 天气 预报 明天 下午 可能 出现 暴雨",
            "Gēnjù tiānqì yùbào míngtiān xiàwǔ kěnéng chūxiàn bàoyǔ",
            "根据 交通 规则 行人 过街 必须 走 斑马线",
            "Gēnjù jiāotōng guīzé xíngrén guòjiē bìxū zǒu bānmǎxiàn",
            "根据调查结果，多数学生喜欢互动课堂。"
        ),
        make_picture_choice(
            "u62_s2_p1_q7", "调查", "diàochá", "survei riset", "u62_s2_p1_opt7",
            [
                ("survei riset", "art_edu_notebook", True),
                ("kursi", "art_fam_chair", False),
                ("kakek", "art_fam_grandfather", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u62_s2_p1_q8", "调查", "diàochá", "menyelidiki / survei", "diaocha"),
        make_sentence_builder(
            "u62_s2_p1_q9", "Susun kalimat berikut",
            "Nilai ujiannya telah mencapai standar kelulusan tingkat empat.",
            "他的 考试 成绩 达到 了 四级 标准",
            "Tāde kǎoshì chéngjì dádào le sìjí biāozhǔn",
            "他的考试成绩达到了四级标准。"
        ),
        make_match_pairs(
            "u62_s2_p1_q10", "u62_s2_p1_m10",
            [
                ("达到", "dádào", "mencapai"),
                ("调查", "diàochá", "survei riset"),
                ("标准", "biāozhǔn", "standar baku"),
                ("结果", "jiéguǒ", "hasil"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u62_s2_p2_q1", "方式", "fāngshì", "cara metode", "u62_s2_p2_opt1",
            [
                ("cara metode", "art_edu_study", True),
                ("dokter", "art_person_dokter", False),
                ("mi", "art_food_noodles", False),
                ("tas", "art_cloth_bag", False),
            ]
        ),
        make_sentence_builder(
            "u62_s2_p2_q2", "Susun kalimat berikut",
            "Setiap orang memiliki cara belajar yang paling cocok bagi dirinya.",
            "每个人 都 有 适合 自己 的 学习 方式",
            "Měigèrén dōu yǒu shìhé zìjǐ de xuéxí fāngshì",
            "每个人都有适合自己的学习方式。"
        ),
        make_match_pairs(
            "u62_s2_p2_q3", "u62_s2_p2_m3",
            [
                ("方式", "fāngshì", "cara / metode"),
                ("分数", "fēnshù", "skor / nilai"),
                ("提高", "tígāo", "meningkatkan"),
                ("生活", "shēnghuó", "kehidupan"),
            ]
        ),
        make_pinyin_keyboard("u62_s2_p2_q4", "方式", "fāngshì", "cara / metode", "fangshi"),
        make_sentence_builder(
            "u62_s2_p2_q5", "Apa yang Anda dengar?",
            "Nilai ujian akhir semester kali ini meningkat tajam dibanding sebelumnya.",
            "这次 期末 考试 的 分数 提高 了 很多",
            "Zhècì qīmò kǎoshì de fēnshù tígāo le hěnduō",
            "这次期末考试的分数提高了很多。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s2_p2_q6",
            "Jangan hanya melihat nilai angka, proses belajar jauh lebih penting.",
            "不要 只 看 分数 学习 过程 更 重要",
            "Búyào zhǐ kàn fēnshù xuéxí guòchéng gèng zhòngyào",
            "不要 乱 扔 垃圾 保护 环境 很 关键",
            "Búyào luàn rēng lājī bǎohù huánjìng hěn guānjiàn",
            "不要 太 晚 睡觉 规律 作息 最 健康",
            "Búyào tài wǎn shuìjiào guīlǜ zuòxī zuì jiànkāng",
            "不要只看分数，学习过程更重要。"
        ),
        make_picture_choice(
            "u62_s2_p2_q7", "分数", "fēnshù", "skor nilai", "u62_s2_p2_opt7",
            [
                ("skor nilai", "art_edu_exam_test", True),
                ("cerah", "art_weather_sunny", False),
                ("tiket", "art_tour_flight_ticket", False),
                ("sepak bola", "art_sport_soccer", False),
            ]
        ),
        make_pinyin_keyboard("u62_s2_p2_q8", "分数", "fēnshù", "skor / nilai", "fenshu"),
        make_sentence_builder(
            "u62_s2_p2_q9", "Susun kalimat berikut",
            "Gaya hidup sehat membuat tubuh kita selalu penuh energi.",
            "健康 的 生活 方式 让 我们 充满 活力",
            "Jiànkāng de shēnghuó fāngshì ràng wǒmen chōngmǎn huólì",
            "健康的生活方式让我们充满活力。"
        ),
        make_match_pairs(
            "u62_s2_p2_q10", "u62_s2_p2_m10",
            [
                ("达到", "dádào", "mencapai"),
                ("调查", "diàochá", "survei"),
                ("方式", "fāngshì", "cara metode"),
                ("分数", "fēnshù", "skor nilai"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 62 (高考, 路过, 试题, 顺便)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u62_s3_p1_q1", "高考", "gāokǎo", "ujian masuk univ", "u62_s3_p1_opt1",
            [
                ("ujian masuk univ", "art_edu_school", True),
                ("mandi", "art_clean_bath", False),
                ("rok", "art_cloth_skirt", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_sentence_builder(
            "u62_s3_p1_q2", "Susun kalimat berikut",
            "Para siswa kelas tiga SMA sedang giat mempersiapkan ujian masuk universitas.",
            "高三 学生 正在 认真 准备 高考",
            "Gāosān xuésheng zhèngzài rènzhēn zhǔnbèi gāokǎo",
            "高三学生正在认真准备高考。"
        ),
        make_match_pairs(
            "u62_s3_p1_q3", "u62_s3_p1_m3",
            [
                ("高考", "gāokǎo", "ujian masuk universitas"),
                ("路过", "lùguò", "melewati / lewat"),
                ("书店", "shūdiàn", "toko buku"),
                ("理想", "lǐxiǎng", "impian ideal"),
            ]
        ),
        make_pinyin_keyboard("u62_s3_p1_q4", "高考", "gāokǎo", "ujian masuk perguruan tinggi", "gaokao"),
        make_sentence_builder(
            "u62_s3_p1_q5", "Apa yang Anda dengar?",
            "Sepulang sekolah saya melewati toko buku dan membeli kamus baru.",
            "放学 路过 书店 时 我 买了 新 词典",
            "Fàngxué lùguò shūdiàn shí wǒ mǎile xīn cídiǎn",
            "放学路过书店时，我买了新词典。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s3_p1_q6",
            "Setiap bulan Juni jutaan pelajar Tiongkok mengikuti ujian Gaokao.",
            "每年 六月 许多 中国 学生 参加 高考",
            "Měinián liùyuè xǔduō Zhōngguó xuésheng cānjiā gāokǎo",
            "每年 秋天 许多 游客 前往 香山 看 红叶",
            "Měinián qiūtiān xǔduō yóukè qiánwǎng Xiāngshān kàn hóngyè",
            "每天 早晨 许多 市民 来到 公园 练 跑步",
            "Měitiān zǎochen xǔduō shìmín láidào gōngyuán liàn pǎobù",
            "每年六月许多中国学生参加高考。"
        ),
        make_picture_choice(
            "u62_s3_p1_q7", "路过", "lùguò", "melewati", "u62_s3_p1_opt7",
            [
                ("melewati", "art_sport_running", True),
                ("kamar", "art_fam_room", False),
                ("cangkir", "art_food_cup", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_pinyin_keyboard("u62_s3_p1_q8", "路过", "lùguò", "lewat / melewati", "luguo"),
        make_sentence_builder(
            "u62_s3_p1_q9", "Susun kalimat berikut",
            "Bus ini melewati gerbang utama perpustakaan kota.",
            "这路 公交车 路过 市 图书馆 门口",
            "Zhèlù gōngjiāochē lùguò shì túshūguǎn ménkǒu",
            "这路公交车路过市图书馆门口。"
        ),
        make_match_pairs(
            "u62_s3_p1_q10", "u62_s3_p1_m10",
            [
                ("高考", "gāokǎo", "ujian masuk univ"),
                ("路过", "lùguò", "melewati"),
                ("词典", "cídiǎn", "kamus"),
                ("图书馆", "túshūguǎn", "perpustakaan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u62_s3_p2_q1", "试题", "shìtí", "soal ujian", "u62_s3_p2_opt1",
            [
                ("soal ujian", "art_edu_exam_test", True),
                ("musik", "art_digi_music_sing", False),
                ("mantel", "art_cloth_coat", False),
                ("panas", "art_weather_hot", False),
            ]
        ),
        make_sentence_builder(
            "u62_s3_p2_q2", "Susun kalimat berikut",
            "Soal ujian kali ini tingkat kesulitannya sangat proporsional.",
            "这次 考试 的 试题 难度 非常 合适",
            "Zhècì kǎoshì de shìtí nándù fēicháng héshì",
            "这次考试的试题难度非常合适。"
        ),
        make_match_pairs(
            "u62_s3_p2_q3", "u62_s3_p2_m3",
            [
                ("试题", "shìtí", "soal ujian"),
                ("顺便", "shùnbiàn", "sekalian / sambil lalu"),
                ("难度", "nándù", "tingkat kesulitan"),
                ("邮局", "yóujú", "kantor pos"),
            ]
        ),
        make_pinyin_keyboard("u62_s3_p2_q4", "试题", "shìtí", "soal ujian", "shiti"),
        make_sentence_builder(
            "u62_s3_p2_q5", "Apa yang Anda dengar?",
            "Kalau kamu pergi ke perpustakaan, tolong sekalian kembalikan buku ini.",
            "你 去 图书馆 时 顺便 帮 我 还 书",
            "Nǐ qù túshūguǎn shí shùnbiàn bāng wǒ huán shū",
            "你去图书馆时顺便帮我还书。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s3_p2_q6",
            "Menjelang pulang kerja dia sekalian membeli buah segar di pasar.",
            "下班 回家 路上 她 顺便 买了 新鲜 水果",
            "Xiàbān huíjiā lùshang tā shùnbiàn mǎile xīnxiān shuǐguǒ",
            "周末 放假 期间 我们 一起 去了 美丽 海边",
            "Zhōumò fàngjià qījiān wǒmen yìqǐ qùle měilì hǎibiān",
            "今天 早晨 教室 里 大家 认真 朗读 课文",
            "Jīntiān zǎochen jiàoshì lǐ dàjiā rènzhēn lǎngdú kèwén",
            "下班回家路上，她顺便买了新鲜水果。"
        ),
        make_picture_choice(
            "u62_s3_p2_q7", "顺便", "shùnbiàn", "sekalian", "u62_s3_p2_opt7",
            [
                ("sekalian", "art_two_friends", True),
                ("kereta", "art_trans_train", False),
                ("kemeja", "art_cloth_shirt", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u62_s3_p2_q8", "顺便", "shùnbiàn", "sekalian / sambil lalu", "shunbian"),
        make_sentence_builder(
            "u62_s3_p2_q9", "Susun kalimat berikut",
            "Berlatih mengerjakan soal ujian tahun lalu membantu memahami pola ujian.",
            "练习 历年 试题 有助于 熟悉 考试 规律",
            "Liànxí lìnián shìtí yǒuzhùyú shúxi kǎoshì guīlǜ",
            "练习历年试题有助于熟悉考试规律。"
        ),
        make_match_pairs(
            "u62_s3_p2_q10", "u62_s3_p2_m10",
            [
                ("高考", "gāokǎo", "ujian masuk univ"),
                ("路过", "lùguò", "melewati"),
                ("试题", "shìtí", "soal ujian"),
                ("顺便", "shùnbiàn", "sekalian"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 62 (通过, 无论, 研究, 预习)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u62_s4_p1_q1", "通过", "tōngguò", "lulus / melalui", "u62_s4_p1_opt1",
            [
                ("lulus / melalui", "art_trophy_celebration", True),
                ("nenek", "art_fam_grandmother", False),
                ("hujan", "art_weather_rain", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u62_s4_p1_q2", "Susun kalimat berikut",
            "Melalui usaha gigih setengah tahun, dia berhasil lulus ujian.",
            "通过 半年 努力 他 顺利 通过 了 考试",
            "Tōngguò bànnián nǔlì tā shùnlì tōngguò le kǎoshì",
            "通过半年努力，他顺利通过了考试。"
        ),
        make_match_pairs(
            "u62_s4_p1_q3", "u62_s4_p1_m3",
            [
                ("通过", "tōngguò", "melalui / lulus"),
                ("无论", "wúlùn", "tidak peduli / bagaimanapun"),
                ("坚持", "jiānchí", "gigih konsisten"),
                ("困难", "kùnnan", "kesulitan"),
            ]
        ),
        make_pinyin_keyboard("u62_s4_p1_q4", "通过", "tōngguò", "melalui / lulus", "tongguo"),
        make_sentence_builder(
            "u62_s4_p1_q5", "Apa yang Anda dengar?",
            "Tidak peduli sebesar apa pun kesulitannya, kita tidak akan menyerah.",
            "无论 困难 有 多大 我们 都 不 放弃",
            "Wúlùn kùnnan yǒu duōdà wǒmen dōu bù fàngqì",
            "无论困难有多大，我们都不放弃。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s4_p1_q6",
            "Melalui diskusi hari ini kami menemukan solusi yang sangat baik.",
            "通过 今天 的 讨论 我们 找到 了 好 办法",
            "Tōngguò jīntiān de tǎolùn wǒmen zhǎodào le hǎo bànfǎ",
            "沿着 这条 街道 一直 往前 走 就 是 公园",
            "Yánzhe zhètiáo jiēdào yìzhí wǎngqián zǒu jiù shì gōngyuán",
            "为了 明天 的 演出 演员 们 认真 排练 节目",
            "Wèile míngtiān de yǎnchū yǎnyuán men rènzhēn páiliàn jiémù",
            "通过今天的讨论，我们找到了好办法。"
        ),
        make_picture_choice(
            "u62_s4_p1_q7", "无论", "wúlùn", "tak peduli", "u62_s4_p1_opt7",
            [
                ("tak peduli", "art_cal_week_cycle", True),
                ("mobil", "art_trans_car", False),
                ("sehat", "art_med_healthy", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_pinyin_keyboard("u62_s4_p1_q8", "无论", "wúlùn", "tidak peduli / bagaimanapun", "wulun"),
        make_sentence_builder(
            "u62_s4_p1_q9", "Susun kalimat berikut",
            "Tidak peduli belajar atau bekerja, ketelitian sangat dibutuhkan.",
            "无论 学习 还是 工作 都 需要 细心",
            "Wúlùn xuéxí háishi gōngzuò dōu xūyào xìxīn",
            "无论学习还是工作，都需要细心。"
        ),
        make_match_pairs(
            "u62_s4_p1_q10", "u62_s4_p1_m10",
            [
                ("通过", "tōngguò", "lulus / melalui"),
                ("无论", "wúlùn", "bagaimanapun"),
                ("办法", "bànfǎ", "cara solusi"),
                ("放弃", "fàngqì", "menyerah"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u62_s4_p2_q1", "研究", "yánjiū", "meneliti", "u62_s4_p2_opt1",
            [
                ("meneliti", "art_edu_study", True),
                ("melukis", "art_hobby_painting", False),
                ("kue", "art_food_cake", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_sentence_builder(
            "u62_s4_p2_q2", "Susun kalimat berikut",
            "Profesor itu telah meneliti sejarah kuno Tiongkok selama puluhan tahun.",
            "这位 教授 研究 中国 古代 历史 几十年 了",
            "Zhèwèi jiàoshòu yánjiū Zhōngguó gǔdài lìshǐ jǐshínián le",
            "这位教授研究中国古代历史几十年了。"
        ),
        make_match_pairs(
            "u62_s4_p2_q3", "u62_s4_p2_m3",
            [
                ("研究", "yánjiū", "meneliti / riset"),
                ("预习", "yùxí", "mempelajari dulu / pratinjau"),
                ("生词", "shēngcí", "kosakata baru"),
                ("课题", "kètí", "topik penelitian"),
            ]
        ),
        make_pinyin_keyboard("u62_s4_p2_q4", "研究", "yánjiū", "meneliti / mempelajari", "yanjiu"),
        make_sentence_builder(
            "u62_s4_p2_q5", "Apa yang Anda dengar?",
            "Sebelum masuk kelas sebaiknya mempelajari dulu kosakata baru hari ini.",
            "上课 前 最好 先 预习 一下 新 生词",
            "Shàngkè qián zuìhǎo xiān yùxí yíxià xīn shēngcí",
            "上课前最好先预习一下新生词。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s4_p2_q6",
            "Membiasakan pratinjau pelajaran sebelum kelas membuat pemahaman lebih cepat.",
            "养成 课前 预习 的 习惯 理解 得 更 快",
            "Yǎngchéng kèqián yùxí de xíguàn lǐjiě de gèng kuài",
            "保持 每天 跑步 的 习惯 身体 会 更 棒",
            "Bǎochí měitiān pǎobù de xíguàn shēntǐ huì gèng bàng",
            "周末 大家 一起 去 郊外 呼吸 新鲜 空气",
            "Zhōumò dàjiā yìqǐ qù jiāowài hūxī xīnxiān kōngqì",
            "养成课前预习的习惯，理解得更快。"
        ),
        make_picture_choice(
            "u62_s4_p2_q7", "预习", "yùxí", "pratinjau belajar", "u62_s4_p2_opt7",
            [
                ("pratinjau belajar", "art_edu_book_chinese", True),
                ("hotel", "art_tour_hotel", False),
                ("jam", "art_time_clock", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_pinyin_keyboard("u62_s4_p2_q8", "预习", "yùxí", "pratinjau / persiapan pelajaran", "yuxi"),
        make_sentence_builder(
            "u62_s4_p2_q9", "Susun kalimat berikut",
            "Tim kami sedang meneliti cara baru menghemat energi listrik.",
            "团队 正在 研究 节约 能源 的 新 方法",
            "Tuánduì zhèngzài yánjiū jiéyuē néngyuán de xīn fāngfǎ",
            "团队正在研究节约能源的新方法。"
        ),
        make_match_pairs(
            "u62_s4_p2_q10", "u62_s4_p2_m10",
            [
                ("通过", "tōngguò", "melalui / lulus"),
                ("无论", "wúlùn", "tidak peduli"),
                ("研究", "yánjiū", "meneliti"),
                ("预习", "yùxí", "pratinjau belajar"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 62 (证, 证明, 自习, 做法)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u62_s5_p1_q1", "证", "zhèng", "kartu bukti", "u62_s5_p1_opt1",
            [
                ("kartu bukti", "art_tour_flight_ticket", True),
                ("teh", "art_food_tea", False),
                ("kereta", "art_trans_train", False),
                ("rok", "art_cloth_skirt", False),
            ]
        ),
        make_sentence_builder(
            "u62_s5_p1_q2", "Susun kalimat berikut",
            "Masuk ruang perpustakaan harap tunjukkan kartu mahasiswa Anda.",
            "进入 图书馆 请 出示 学生 证",
            "Jìnrù túshūguǎn qǐng chūshì xuésheng zhèng",
            "进入图书馆请出示学生证。"
        ),
        make_match_pairs(
            "u62_s5_p1_q3", "u62_s5_p1_m3",
            [
                ("证", "zhèng", "kartu / sertifikat"),
                ("证明", "zhèngmíng", "membuktikan / bukti"),
                ("事实", "shìshí", "fakta kenyataan"),
                ("出示", "chūshì", "menunjukkan"),
            ]
        ),
        make_pinyin_keyboard("u62_s5_p1_q4", "证", "zhèng", "sertifikat / kartu bukti", "zheng"),
        make_sentence_builder(
            "u62_s5_p1_q5", "Apa yang Anda dengar?",
            "Fakta telah membuktikan bahwa pilihannya waktu itu sepenuhnya tepat.",
            "事实 证明 她 当初 的 选择 是 正确 的",
            "Shìshí zhèngmíng tā dāngchū de xuǎnzé shì zhèngquè de",
            "事实证明她当初的选择是正确的。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s5_p1_q6",
            "Hasil eksperimen ini membuktikan bahwa teori tersebut dapat diandalkan.",
            "实验 结果 证明 这个 理论 是 可靠 的",
            "Shíyàn jiéguǒ zhèngmíng zhège lǐlùn shì kěkào de",
            "天气 预报 提醒 明天 早晨 是 晴朗 的",
            "Tiānqì yùbào tíxǐng míngtiān zǎochen shì qínglǎng de",
            "老师 刚才 表扬 这次 作业 是 优秀 的",
            "Lǎoshī gāngcái biǎoyáng zhècì zuòyè shì yōuxiù de",
            "实验结果证明这个理论是可靠的。"
        ),
        make_picture_choice(
            "u62_s5_p1_q7", "证明", "zhèngmíng", "membuktikan", "u62_s5_p1_opt7",
            [
                ("membuktikan", "art_edu_exam_test", True),
                ("kantor", "art_work_office", False),
                ("sepatu", "art_cloth_shoes", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_pinyin_keyboard("u62_s5_p1_q8", "证明", "zhèngmíng", "membuktikan / bukti", "zhengming"),
        make_sentence_builder(
            "u62_s5_p1_q9", "Susun kalimat berikut",
            "Saya membutuhkan surat keterangan belajar dari pihak kampus.",
            "我 需要 学校 开具 一份 在读 证明",
            "Wǒ xūyào xuéxiào kāijù yífèn zàidú zhèngmíng",
            "我需要学校开具一份在读证明。"
        ),
        make_match_pairs(
            "u62_s5_p1_q10", "u62_s5_p1_m10",
            [
                ("证", "zhèng", "kartu bukti"),
                ("证明", "zhèngmíng", "membuktikan"),
                ("理论", "lǐlùn", "teori ilmiah"),
                ("可靠", "kěkào", "dapat diandalkan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u62_s5_p2_q1", "自习", "zìxí", "belajar mandiri", "u62_s5_p2_opt1",
            [
                ("belajar mandiri", "art_edu_study", True),
                ("kakek", "art_fam_grandfather", False),
                ("tiket", "art_tour_flight_ticket", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_sentence_builder(
            "u62_s5_p2_q2", "Susun kalimat berikut",
            "Setiap malam banyak mahasiswa belajar mandiri di ruang baca.",
            "每天 晚上 很多 学生 在 教室 自习",
            "Měitiān wǎnshang hěnduō xuésheng zài jiàoshì zìxí",
            "每天晚上很多学生在教室自习。"
        ),
        make_match_pairs(
            "u62_s5_p2_q3", "u62_s5_p2_m3",
            [
                ("自习", "zìxí", "belajar mandiri"),
                ("做法", "zuòfǎ", "cara / pendekatan"),
                ("合理", "hélǐ", "masuk akal"),
                ("教室", "jiàoshì", "ruang kelas"),
            ]
        ),
        make_pinyin_keyboard("u62_s5_p2_q4", "自习", "zìxí", "belajar mandiri", "zixi"),
        make_sentence_builder(
            "u62_s5_p2_q5", "Apa yang Anda dengar?",
            "Cara dia memecahkan masalah tersebut sangat bijak dan masuk akal.",
            "她 处理 问题 的 做法 非常 合理",
            "Tā chǔlǐ wèntí de zuòfǎ fēicháng hélǐ",
            "她处理问题的做法非常合理。",
            is_listening=True
        ),
        make_sentence_choice(
            "u62_s5_p2_q6",
            "Cara belajar dengan mencatat sambil membaca ini sangat efektif.",
            "边 读 边 记 笔记 的 做法 很 有效",
            "Biān dú biān jì bǐjì de zuòfǎ hěn yǒuxiào",
            "早 睡 早 起 锻炼 的 习惯 很 健康",
            "Zǎo shuì zǎo qǐ duànliàn de xíguàn hěn jiànkāng",
            "这 家 餐厅 特色 烤鸭 的 味道 很 鲜美",
            "Zhè jiā cāntīng tèsè kǎoyā de wèidào hěn xiānměi",
            "边读边记笔记的做法很有效。"
        ),
        make_picture_choice(
            "u62_s5_p2_q7", "做法", "zuòfǎ", "cara tindakan", "u62_s5_p2_opt7",
            [
                ("cara tindakan", "art_edu_notebook", True),
                ("hujan", "art_weather_rain", False),
                ("kursi", "art_fam_chair", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_pinyin_keyboard("u62_s5_p2_q8", "做法", "zuòfǎ", "cara melakukan / pendekatan", "zuofa"),
        make_sentence_builder(
            "u62_s5_p2_q9", "Susun kalimat berikut",
            "Suasana ruang belajar mandiri di perpustakaan sangat tenang.",
            "图书馆 自习室 的 环境 非常 安静",
            "Túshūguǎn zìxíshì de huánjìng fēicháng ānjìng",
            "图书馆自习室的环境非常安静。"
        ),
        make_match_pairs(
            "u62_s5_p2_q10", "u62_s5_p2_m10",
            [
                ("调查", "diàochá", "survei riset"),
                ("研究", "yánjiū", "meneliti"),
                ("自习", "zìxí", "belajar mandiri"),
                ("做法", "zuòfǎ", "cara tindakan"),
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
    file_path = os.path.join(base_dir, f"Bab62Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab62Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab62Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 62 Stage 1 to 5 data files generated successfully!")
