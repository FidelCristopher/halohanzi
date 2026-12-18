#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for HaloHanzi Bab 61 Kotlin Data Files (Stage 1 to Stage 5)
BAB 61 (HSK 4): Kehidupan Kampus, Jurusan & Gelar (校园生活、专业选择与学位)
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
# STAGE 1: Fondasi Kosakata Inti Bab 61 (报名, 毕业, 毕业生, 博士)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u61_s1_p1_q1", "报名", "bàomíng", "mendaftar", "u61_s1_p1_opt1",
            [
                ("mendaftar", "art_edu_notebook", True),
                ("hujan", "art_weather_rain", False),
                ("kereta", "art_trans_train", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u61_s1_p1_q2", "Susun kalimat berikut",
            "Saya sudah mendaftar mengikuti ujian bahasa Mandarin bulan depan.",
            "我 已经 报名 参加 下个月 的 汉语 考试",
            "Wǒ yǐjīng bàomíng cānjiā xiàgèyuè de Hànyǔ kǎoshì",
            "我已经报名参加下个月的汉语考试。"
        ),
        make_match_pairs(
            "u61_s1_p1_q3", "u61_s1_p1_m3",
            [
                ("报名", "bàomíng", "mendaftar"),
                ("毕业", "bìyè", "lulus kuliah"),
                ("大学", "dàxué", "universitas"),
                ("计划", "jìhuà", "rencana"),
            ]
        ),
        make_pinyin_keyboard("u61_s1_p1_q4", "报名", "bàomíng", "mendaftar", "baoming"),
        make_sentence_builder(
            "u61_s1_p1_q5", "Apa yang Anda dengar?",
            "Musim panas tahun depan dia akan lulus dari Universitas Beijing.",
            "明年 夏天 她 将 从 北京 大学 毕业",
            "Míngnián xiàtiān tā jiāng cóng Běijīng dàxué bìyè",
            "明年夏天她将从北京大学毕业。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s1_p1_q6",
            "Setelah lulus kuliah dia berencana bekerja di perusahaan teknologi.",
            "大学 毕业 以后 他 打算 去 科技 公司 工作",
            "Dàxué bìyè yǐhòu tā dǎsuàn qù kējì gōngsī gōngzuò",
            "周末 放假 以后 她 准备 去 公园 拍 照片",
            "Zhōumò fàngjià yǐhòu tā zhǔnbèi qù gōngyuán pāi zhàopiàn",
            "今天 下午 我们 一起 去 图书馆 借 词典",
            "Jīntiān xiàwǔ wǒmen yìqǐ qù túshūguǎn jiè cídiǎn",
            "大学毕业以后，他打算去科技公司工作。"
        ),
        make_picture_choice(
            "u61_s1_p1_q7", "毕业", "bìyè", "lulus kuliah", "u61_s1_p1_opt7",
            [
                ("lulus kuliah", "art_trophy_celebration", True),
                ("mobil", "art_trans_car", False),
                ("hotel", "art_tour_hotel", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u61_s1_p1_q8", "毕业", "bìyè", "lulus", "biye"),
        make_sentence_builder(
            "u61_s1_p1_q9", "Susun kalimat berikut",
            "Banyak siswa aktif mendaftar mengikuti lomba pidato kampus.",
            "很多 同学 积极 报名 参加 演讲 比赛",
            "Hěnduō tóngxué jījí bàomíng cānjiā yǎnjiǎng bǐsài",
            "很多同学积极报名参加演讲比赛。"
        ),
        make_match_pairs(
            "u61_s1_p1_q10", "u61_s1_p1_m10",
            [
                ("报名", "bàomíng", "mendaftar"),
                ("毕业", "bìyè", "lulus"),
                ("演讲", "yǎnjiǎng", "pidato"),
                ("科技", "kējì", "teknologi"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u61_s1_p2_q1", "毕业生", "bìyèshēng", "wisudawan lulusan", "u61_s1_p2_opt1",
            [
                ("wisudawan lulusan", "art_person_murid", True),
                ("jam", "art_time_clock", False),
                ("dingin", "art_weather_cold", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_sentence_builder(
            "u61_s1_p2_q2", "Susun kalimat berikut",
            "Kampus mengadakan bursa kerja khusus bagi para lulusan tahun ini.",
            "学校 为 今年 的 毕业生 举办 招聘会",
            "Xuéxiào wèi jīnnián de bìyèshēng jǔbàn zhāopìnhuì",
            "学校为今年的毕业生举办招聘会。"
        ),
        make_match_pairs(
            "u61_s1_p2_q3", "u61_s1_p2_m3",
            [
                ("毕业生", "bìyèshēng", "lulusan / wisudawan"),
                ("博士", "bóshì", "doktor (S3 / PhD)"),
                ("学位", "xuéwèi", "gelar akademik"),
                ("招聘会", "zhāopìnhuì", "bursa kerja"),
            ]
        ),
        make_pinyin_keyboard("u61_s1_p2_q4", "毕业生", "bìyèshēng", "lulusan / wisudawan", "biyesheng"),
        make_sentence_builder(
            "u61_s1_p2_q5", "Apa yang Anda dengar?",
            "Kakak laki-laki saya sedang menempuh gelar doktor di bidang fisika.",
            "我 哥哥 正在 攻读 物理 博士 学位",
            "Wǒ gēge zhèngzài gōngdú wùlǐ bóshì xuéwèi",
            "我哥哥正在攻读物理博士学位。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s1_p2_q6",
            "Lulusan berprestasi tahun ini telah menemukan pekerjaan impian mereka.",
            "今年 许多 优秀 毕业生 找到 了 理想 工作",
            "Jīnnián xǔduō yōuxiù bìyèshēng zhǎodào le lǐxiǎng gōngzuò",
            "今天 许多 外国 游客 参观 了 古老 宫殿",
            "Jīntiān xǔduō wàiguó yóukè cānguān le gǔlǎo gōngdiàn",
            "昨天 下午 社区 居民 一起 清理 了 花园",
            "Zuótiān xiàwǔ shèqū jūmín yìqǐ qīnglǐ le huāyuán",
            "今年许多优秀毕业生找到了理想工作。"
        ),
        make_picture_choice(
            "u61_s1_p2_q7", "博士", "bóshì", "doktor S3", "u61_s1_p2_opt7",
            [
                ("doktor S3", "art_person_guru", True),
                ("bunga", "art_nature_flower", False),
                ("sepatu", "art_cloth_shoes", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u61_s1_p2_q8", "博士", "bóshì", "doktor (gelar S3)", "boshi"),
        make_sentence_builder(
            "u61_s1_p2_q9", "Susun kalimat berikut",
            "Doktor Wang adalah pakar terkenal di bidang kecerdasan buatan.",
            "王 博士 是 人工智能 领域 的 专家",
            "Wáng bóshì shì réngōngzhìnéng lǐngyù de zhuānjiā",
            "王博士是人工智能领域的专家。"
        ),
        make_match_pairs(
            "u61_s1_p2_q10", "u61_s1_p2_m10",
            [
                ("报名", "bàomíng", "mendaftar"),
                ("毕业", "bìyè", "lulus"),
                ("毕业生", "bìyèshēng", "wisudawan"),
                ("博士", "bóshì", "doktor S3"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 61 (多数, 奖学金, 教授, 教学)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u61_s2_p1_q1", "多数", "duōshù", "mayoritas", "u61_s2_p1_opt1",
            [
                ("mayoritas", "art_edu_classroom", True),
                ("tidur", "art_action_sleep", False),
                ("roti", "art_food_bread", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_sentence_builder(
            "u61_s2_p1_q2", "Susun kalimat berikut",
            "Mayoritas mahasiswa di kelas kami menyukai pelajaran budaya Tiongkok.",
            "我们 班 多数 同学 喜欢 中国 文化课",
            "Wǒmen bān duōshù tóngxué xǐhuan Zhōngguó wénhuàkè",
            "我们班多数同学喜欢中国文化课。"
        ),
        make_match_pairs(
            "u61_s2_p1_q3", "u61_s2_p1_m3",
            [
                ("多数", "duōshù", "mayoritas / sebagian besar"),
                ("奖学金", "jiǎngxuéjīn", "beasiswa"),
                ("优秀", "yōuxiù", "unggul berprestasi"),
                ("获得", "huòdé", "memperoleh"),
            ]
        ),
        make_pinyin_keyboard("u61_s2_p1_q4", "多数", "duōshù", "mayoritas", "duoshu"),
        make_sentence_builder(
            "u61_s2_p1_q5", "Apa yang Anda dengar?",
            "Karena nilai sangat unggul, dia berhasil meraih beasiswa penuh.",
            "因为 成绩 优秀 她 获得 了 奖学金",
            "Yīnwèi chéngjì yōuxiù tā huòdé le jiǎngxuéjīn",
            "因为成绩优秀，她获得了奖学金。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s2_p1_q6",
            "Sebagian besar peserta rapat menyetujui usulan jadwal baru tersebut.",
            "多数 参会 人员 同意 了 这个 新 方案",
            "Duōshù cānhuì rényuán tóngyì le zhège xīn fāng’àn",
            "昨天 下午 大家 参观 了 这座 博物 馆",
            "Zuótiān xiàwǔ dàjiā cānguān le zhèzuò bówù guǎn",
            "今年 秋天 公园 里 开满 了 美丽 菊花",
            "Jīnnián qiūtiān gōngyuán lǐ kāimǎn le měilì júhuā",
            "多数参会人员同意了这个新方案。"
        ),
        make_picture_choice(
            "u61_s2_p1_q7", "奖学金", "jiǎngxuéjīn", "beasiswa", "u61_s2_p1_opt7",
            [
                ("beasiswa", "art_yuan_currency", True),
                ("kursi", "art_fam_chair", False),
                ("kakek", "art_fam_grandfather", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_pinyin_keyboard("u61_s2_p1_q8", "奖学金", "jiǎngxuéjīn", "beasiswa", "jiangxuejin"),
        make_sentence_builder(
            "u61_s2_p1_q9", "Susun kalimat berikut",
            "Beasiswa ini sangat membantu mahasiswa internasional menyelesaikan studi.",
            "这笔 奖学金 帮助 留学生 完成 了 学业",
            "Zhèbǐ jiǎngxuéjīn bāngzhù liúxuéshēng wánchéng le xuéyè",
            "这笔奖学金帮助留学生完成了学业。"
        ),
        make_match_pairs(
            "u61_s2_p1_q10", "u61_s2_p1_m10",
            [
                ("多数", "duōshù", "mayoritas"),
                ("奖学金", "jiǎngxuéjīn", "beasiswa"),
                ("学业", "xuéyè", "studi pelajaran"),
                ("同意", "tóngyì", "menyetujui"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u61_s2_p2_q1", "教授", "jiàoshòu", "profesor", "u61_s2_p2_opt1",
            [
                ("profesor", "art_person_guru", True),
                ("dokter", "art_person_dokter", False),
                ("mi", "art_food_noodles", False),
                ("tas", "art_cloth_bag", False),
            ]
        ),
        make_sentence_builder(
            "u61_s2_p2_q2", "Susun kalimat berikut",
            "Profesor Li akan memberikan kuliah umum sejarah sore ini.",
            "李 教授 今天 下午 将 做 历史 讲座",
            "Lǐ jiàoshòu jīntiān xiàwǔ jiāng zuò lìshǐ jiǎngzuò",
            "李教授今天下午将做历史讲座。"
        ),
        make_match_pairs(
            "u61_s2_p2_q3", "u61_s2_p2_m3",
            [
                ("教授", "jiàoshòu", "profesor"),
                ("教学", "jiàoxué", "pengajaran"),
                ("经验", "jīngyàn", "pengalaman"),
                ("讲座", "jiǎngzuò", "kuliah umum"),
            ]
        ),
        make_pinyin_keyboard("u61_s2_p2_q4", "教授", "jiàoshòu", "profesor", "jiaoshou"),
        make_sentence_builder(
            "u61_s2_p2_q5", "Apa yang Anda dengar?",
            "Metode pengajaran guru ini sangat hidup dan mudah dipahami.",
            "这位 老师 的 教学 方法 非常 生动",
            "Zhèwèi lǎoshī de jiàoxué fāngfǎ fēicháng shēngdòng",
            "这位老师的教学方法非常生动。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s2_p2_q6",
            "Profesor Zhang memiliki pengalaman mengajar lebih dari dua puluh tahun.",
            "张 教授 拥有 二十 多年 的 教学 经验",
            "Zhāng jiàoshòu yōngyǒu èrshí duōnián de jiàoxué jīngyàn",
            "王 医生 每天 认真 检查 病房 的 病人",
            "Wáng yīshēng měitiān rènzhēn jiǎnchá bìngfáng de bìngrén",
            "小 李 周末 常常 骑车 去 郊外 拍照",
            "Xiǎo Lǐ zhōumò chángcháng qíchē qù jiāowài pāizhào",
            "张教授拥有二十多年的教学经验。"
        ),
        make_picture_choice(
            "u61_s2_p2_q7", "教学", "jiàoxué", "pengajaran", "u61_s2_p2_opt7",
            [
                ("pengajaran", "art_edu_study", True),
                ("cerah", "art_weather_sunny", False),
                ("tiket", "art_tour_flight_ticket", False),
                ("sepak bola", "art_sport_soccer", False),
            ]
        ),
        make_pinyin_keyboard("u61_s2_p2_q8", "教学", "jiàoxué", "pengajaran / mengajar", "jiaoxue"),
        make_sentence_builder(
            "u61_s2_p2_q9", "Susun kalimat berikut",
            "Universitas ini sangat mementingkan peningkatan mutu pengajaran.",
            "这所 大学 非常 重视 提高 教学 质量",
            "Zhèsuǒ dàxué fēicháng zhòngshì tígāo jiàoxué zhìliàng",
            "这所大学非常重视提高教学质量。"
        ),
        make_match_pairs(
            "u61_s2_p2_q10", "u61_s2_p2_m10",
            [
                ("多数", "duōshù", "mayoritas"),
                ("奖学金", "jiǎngxuéjīn", "beasiswa"),
                ("教授", "jiàoshòu", "profesor"),
                ("教学", "jiàoxué", "pengajaran"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 61 (教育, 课堂, 期, 期末)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u61_s3_p1_q1", "教育", "jiàoyù", "pendidikan", "u61_s3_p1_opt1",
            [
                ("pendidikan", "art_edu_school", True),
                ("mandi", "art_clean_bath", False),
                ("rok", "art_cloth_skirt", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_sentence_builder(
            "u61_s3_p1_q2", "Susun kalimat berikut",
            "Pendidikan yang baik sangat menentukan masa depan anak-anak.",
            "良好 的 教育 对 孩子 的 未来 很 重要",
            "Liánghǎo de jiàoyù duì háizi de wèilái hěn zhòngyào",
            "良好的教育对孩子的未来很重要。"
        ),
        make_match_pairs(
            "u61_s3_p1_q3", "u61_s3_p1_m3",
            [
                ("教育", "jiàoyù", "pendidikan / mendidik"),
                ("课堂", "kètáng", "ruang kelas"),
                ("气氛", "qìfēn", "suasana"),
                ("活跃", "huóyuè", "aktif semarak"),
            ]
        ),
        make_pinyin_keyboard("u61_s3_p1_q4", "教育", "jiàoyù", "pendidikan", "jiaoyu"),
        make_sentence_builder(
            "u61_s3_p1_q5", "Apa yang Anda dengar?",
            "Suasana diskusi di ruang kelas hari ini terasa sangat aktif.",
            "今天 课堂 上 的 讨论 气氛 很 活跃",
            "Jīntiān kètáng shang de tǎolùn qìfēn hěn huóyuè",
            "今天课堂上的讨论气氛很活跃。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s3_p1_q6",
            "Di dalam ruang kelas kita harus menyimak penjelasan guru dengan fokus.",
            "在 课堂 上 我们 要 专心 听 老师 讲课",
            "Zài kètáng shang wǒmen yào zhuānxīn tīng lǎoshī jiǎngkè",
            "在 公园 里 爷爷 每天 早晨 练习 太极",
            "Zài gōngyuán lǐ yéye měitiān zǎochen liànxí tàijí",
            "在 超市 里 妈妈 买了 新鲜 蔬菜 水果",
            "Zài chāoshì lǐ māma mǎile xīnxiān shūcài shuǐguǒ",
            "在课堂上我们要专心听老师讲课。"
        ),
        make_picture_choice(
            "u61_s3_p1_q7", "课堂", "kètáng", "ruang kelas", "u61_s3_p1_opt7",
            [
                ("ruang kelas", "art_edu_classroom", True),
                ("kamar", "art_fam_room", False),
                ("cangkir", "art_food_cup", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_pinyin_keyboard("u61_s3_p1_q8", "课堂", "kètáng", "ruang kelas", "ketang"),
        make_sentence_builder(
            "u61_s3_p1_q9", "Susun kalimat berikut",
            "Orang tua selalu mendidik kami agar bersikap jujur dan sopan.",
            "父母 从小 教育 我们 要 诚实 有 礼貌",
            "Fùmǔ cóngxiǎo jiàoyù wǒmen yào chéngshí yǒu lǐmào",
            "父母从小教育我们要诚实有礼貌。"
        ),
        make_match_pairs(
            "u61_s3_p1_q10", "u61_s3_p1_m10",
            [
                ("教育", "jiàoyù", "pendidikan"),
                ("课堂", "kètáng", "ruang kelas"),
                ("专心", "zhuānxīn", "fokus tekun"),
                ("未来", "wèilái", "masa depan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u61_s3_p2_q1", "期", "qī", "periode edisi", "u61_s3_p2_opt1",
            [
                ("periode edisi", "art_cal_week_cycle", True),
                ("musik", "art_digi_music_sing", False),
                ("mantel", "art_cloth_coat", False),
                ("panas", "art_weather_hot", False),
            ]
        ),
        make_sentence_builder(
            "u61_s3_p2_q2", "Susun kalimat berikut",
            "Majalah kampus edisi terbaru ini memuat banyak artikel bermutu.",
            "这 一期 校园 杂志 的 文章 很 精彩",
            "Zhè yìqī xiàoyuán zázhì de wénzhāng hěn jīngcǎi",
            "这一期校园杂志的文章很精彩。"
        ),
        make_match_pairs(
            "u61_s3_p2_q3", "u61_s3_p2_m3",
            [
                ("期", "qī", "periode / edisi"),
                ("期末", "qīmò", "akhir semester"),
                ("杂志", "zázhì", "majalah"),
                ("复习", "fùxí", "mengulas pelajaran"),
            ]
        ),
        make_pinyin_keyboard("u61_s3_p2_q4", "期", "qī", "periode / edisi", "qi"),
        make_sentence_builder(
            "u61_s3_p2_q5", "Apa yang Anda dengar?",
            "Ujian akhir semester segera tiba, semua siswa giat mengulas pelajaran.",
            "期末 考试 快 到 了 大家 忙着 复习",
            "Qīmò kǎoshì kuài dào le dàjiā mángzhe fùxí",
            "期末考试快到了，大家忙着复习。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s3_p2_q6",
            "Di akhir semester kami harus menyerahkan sebuah makalah penelitian.",
            "本 学期 期末 我们 需要 提交 论文",
            "Běn xuéqī qīmò wǒmen xūyào tíjiāo lùnwén",
            "上 个 周末 他们 一起 参加 登山",
            "Shàng gè zhōumò tāmen yìqǐ cānjiā dēngshān",
            "明 天 早晨 航班 预计 准时 起飞",
            "Míng tiān zǎochen hángbān yùjì zhǔnshí qǐfēi",
            "本学期期末我们需要提交论文。"
        ),
        make_picture_choice(
            "u61_s3_p2_q7", "期末", "qīmò", "akhir semester", "u61_s3_p2_opt7",
            [
                ("akhir semester", "art_edu_exam_test", True),
                ("kereta", "art_trans_train", False),
                ("kemeja", "art_cloth_shirt", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u61_s3_p2_q8", "期末", "qīmò", "akhir semester", "qimo"),
        make_sentence_builder(
            "u61_s3_p2_q9", "Susun kalimat berikut",
            "Kelas pelatihan bahasa Mandarin periode ketiga akan dibuka bulan depan.",
            "第三 期 汉语 培训班 下个月 开课",
            "Dìsān qī Hànyǔ péixùnbān xiàgèyuè kāikè",
            "第三期汉语培训班下个月开课。"
        ),
        make_match_pairs(
            "u61_s3_p2_q10", "u61_s3_p2_m10",
            [
                ("教育", "jiàoyù", "pendidikan"),
                ("课堂", "kètáng", "ruang kelas"),
                ("期", "qī", "periode edisi"),
                ("期末", "qīmò", "akhir semester"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 61 (入学, 身份证, 申请, 师生)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u61_s4_p1_q1", "入学", "rùxué", "masuk sekolah", "u61_s4_p1_opt1",
            [
                ("masuk sekolah", "art_edu_school", True),
                ("nenek", "art_fam_grandmother", False),
                ("hujan", "art_weather_rain", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u61_s4_p1_q2", "Susun kalimat berikut",
            "Setiap bulan September mahasiswa baru mengurus prosedur masuk kampus.",
            "每年 九月 新生 办理 入学 手续",
            "Měinián jiǔyuè xīnshēng bànlǐ rùxué shǒuxù",
            "每年九月新生办理入学手续。"
        ),
        make_match_pairs(
            "u61_s4_p1_q3", "u61_s4_p1_m3",
            [
                ("入学", "rùxué", "masuk sekolah / kuliah"),
                ("身份证", "shēnfènzhèng", "kartu identitas"),
                ("手续", "shǒuxù", "prosedur administrasi"),
                ("新生", "xīnshēng", "mahasiswa baru"),
            ]
        ),
        make_pinyin_keyboard("u61_s4_p1_q4", "入学", "rùxué", "masuk sekolah / mendaftar", "ruxue"),
        make_sentence_builder(
            "u61_s4_p1_q5", "Apa yang Anda dengar?",
            "Saat mendaftar masuk kampus harap bawa kartu identitas asli.",
            "办理 入学 时 请 带好 身份证",
            "Bànlǐ rùxué shí qǐng dàihǎo shēnfènzhèng",
            "办理入学时请带好身份证。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s4_p1_q6",
            "Membeli tiket kereta dan menginap di hotel memerlukan kartu identitas.",
            "买 火车票 和 住 酒店 都 需要 身份证",
            "Mǎi huǒchēpiào hé zhù jiǔdiàn dōu xūyào shēnfènzhèng",
            "做 数学题 和 写 作文 都 需要 细心",
            "Zuò shùxuétí hé xiě zuòwén dōu xūyào xìxīn",
            "学 唱歌 和 练 跳舞 都 需要 耐心",
            "Xué chànggē hé liàn tiàowǔ dōu xūyào nàixīn",
            "买火车票和住酒店都需要身份证。"
        ),
        make_picture_choice(
            "u61_s4_p1_q7", "身份证", "shēnfènzhèng", "kartu identitas", "u61_s4_p1_opt7",
            [
                ("kartu identitas", "art_tour_flight_ticket", True),
                ("mobil", "art_trans_car", False),
                ("sehat", "art_med_healthy", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_pinyin_keyboard("u61_s4_p1_q8", "身份证", "shēnfènzhèng", "kartu identitas", "shenfenzheng"),
        make_sentence_builder(
            "u61_s4_p1_q9", "Susun kalimat berikut",
            "Simpan baik-baik kartu identitasmu agar tidak hilang saat bepergian.",
            "出门 旅行 一定 要 保管 好 身份证",
            "Chūmén lǚxíng yídìng yào bǎoguǎn hǎo shēnfènzhèng",
            "出门旅行一定要保管好身份证。"
        ),
        make_match_pairs(
            "u61_s4_p1_q10", "u61_s4_p1_m10",
            [
                ("入学", "rùxué", "masuk kampus"),
                ("身份证", "shēnfènzhèng", "kartu identitas"),
                ("保管", "bǎoguǎn", "menyimpan baik"),
                ("办理", "bànlǐ", "mengurus"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u61_s4_p2_q1", "申请", "shēnqǐng", "mengajukan lamaran", "u61_s4_p2_opt1",
            [
                ("mengajukan lamaran", "art_edu_pen_pencil", True),
                ("melukis", "art_hobby_painting", False),
                ("kue", "art_food_cake", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_sentence_builder(
            "u61_s4_p2_q2", "Susun kalimat berikut",
            "Dia sedang menyiapkan dokumen untuk mengajukan beasiswa luar negeri.",
            "她 正在 准备 材料 申请 留学 奖学金",
            "Tā zhèngzài zhǔnbèi cáiliào shēnqǐng liúxué jiǎngxuéjīn",
            "她正在准备材料申请留学奖学金。"
        ),
        make_match_pairs(
            "u61_s4_p2_q3", "u61_s4_p2_m3",
            [
                ("申请", "shēnqǐng", "melamar / mengajukan"),
                ("师生", "shīshēng", "guru dan murid"),
                ("材料", "cáiliào", "berkas dokumen"),
                ("关系", "guānxi", "hubungan"),
            ]
        ),
        make_pinyin_keyboard("u61_s4_p2_q4", "申请", "shēnqǐng", "mengajukan / melamar", "shenqing"),
        make_sentence_builder(
            "u61_s4_p2_q5", "Apa yang Anda dengar?",
            "Hubungan antara guru dan murid di sekolah ini sangat akrab harmonis.",
            "这所 学校 的 师生 关系 非常 融洽",
            "Zhèsuǒ xuéxiào de shīshēng guānxi fēicháng róngqià",
            "这所学校的师生关系非常融洽。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s4_p2_q6",
            "Seluruh guru dan murid bersama-sama merayakan hari jadi kampus.",
            "全校 师生 共同 庆祝 校园 纪念日",
            "Quánxiào shīshēng gòngtóng qìngzhù xiàoyuán jìniànrì",
            "全家 老少 一起 参观 城市 动物园",
            "Quánjiā lǎoshào yìqǐ cānguān chéngshì dòngwùyuán",
            "全班 同学 周末 组织 户外 羽毛球",
            "Quánbān tóngxué zhōumò zǔzhī hùwài yǔmáoqiú",
            "全校师生共同庆祝校园纪念日。"
        ),
        make_picture_choice(
            "u61_s4_p2_q7", "师生", "shīshēng", "guru dan murid", "u61_s4_p2_opt7",
            [
                ("guru dan murid", "art_two_friends", True),
                ("hotel", "art_tour_hotel", False),
                ("jam", "art_time_clock", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_pinyin_keyboard("u61_s4_p2_q8", "师生", "shīshēng", "guru dan murid", "shisheng"),
        make_sentence_builder(
            "u61_s4_p2_q9", "Susun kalimat berikut",
            "Permohonan asrama mahasiswa barunya telah resmi disetujui.",
            "他的 学生 宿舍 申请 已经 通过 了",
            "Tāde xuésheng sùshè shēnqǐng yǐjīng tōngguò le",
            "他的学生宿舍申请已经通过了。"
        ),
        make_match_pairs(
            "u61_s4_p2_q10", "u61_s4_p2_m10",
            [
                ("入学", "rùxué", "masuk kuliah"),
                ("身份证", "shēnfènzhèng", "kartu identitas"),
                ("申请", "shēnqǐng", "mengajukan"),
                ("师生", "shīshēng", "guru dan murid"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 61 (学院, 研究生, 院长, 专业)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u61_s5_p1_q1", "学院", "xuéyuàn", "fakultas akademi", "u61_s5_p1_opt1",
            [
                ("fakultas akademi", "art_edu_school", True),
                ("teh", "art_food_tea", False),
                ("kereta", "art_trans_train", False),
                ("rok", "art_cloth_skirt", False),
            ]
        ),
        make_sentence_builder(
            "u61_s5_p1_q2", "Susun kalimat berikut",
            "Dia belajar seni lukis di fakultas seni rupa ternama.",
            "她 在 著名 的 艺术 学院 学习 绘画",
            "Tā zài zhùmíng de yìshù xuéyuàn xuéxí huìhuà",
            "她在著名的艺术学院学习绘画。"
        ),
        make_match_pairs(
            "u61_s5_p1_q3", "u61_s5_p1_m3",
            [
                ("学院", "xuéyuàn", "fakultas / akademi"),
                ("研究生", "yánjiūshēng", "mahasiswa pascasarjana"),
                ("艺术", "yìshù", "seni rupa"),
                ("考上", "kǎoshàng", "lulus seleksi masuk"),
            ]
        ),
        make_pinyin_keyboard("u61_s5_p1_q4", "学院", "xuéyuàn", "fakultas / akademi", "xueyuan"),
        make_sentence_builder(
            "u61_s5_p1_q5", "Apa yang Anda dengar?",
            "Tahun ini dia berhasil lulus ujian masuk mahasiswa pascasarjana.",
            "今年 他 顺利 考上 了 研究生",
            "Jīnnián tā shùnlì kǎoshàng le yánjiūshēng",
            "今年他顺利考上了研究生。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s5_p1_q6",
            "Para mahasiswa pascasarjana sedang melakukan eksperimen di laboratorium.",
            "研究生 们 正在 实验室 做 科研 实验",
            "Yánjiūshēng men zhèngzài shíyànshì zuò kēyán shíyàn",
            "运动员 们 正在 体育馆 举行 篮球 决赛",
            "Yùndòngyuán men zhèngzài tǐyùguǎn jǔxíng lánqiú juésài",
            "游客 们 正在 风景 区 欣赏 美丽 日出",
            "Yóukè men zhèngzài fēngjǐng qū xīnshǎng měilì rìchū",
            "研究生们正在实验室做科研实验。"
        ),
        make_picture_choice(
            "u61_s5_p1_q7", "研究生", "yánjiūshēng", "pascasarjana", "u61_s5_p1_opt7",
            [
                ("pascasarjana", "art_person_murid", True),
                ("kantor", "art_work_office", False),
                ("sepatu", "art_cloth_shoes", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_pinyin_keyboard("u61_s5_p1_q8", "研究生", "yánjiūshēng", "mahasiswa pascasarjana", "yanjiusheng"),
        make_sentence_builder(
            "u61_s5_p1_q9", "Susun kalimat berikut",
            "Fakultas Bahasa Asing memiliki banyak mahasiswa internasional.",
            "外语 学院 有 很多 国际 留学生",
            "Wàiyǔ xuéyuàn yǒu hěnduō guójì liúxuéshēng",
            "外语学院有很多国际留学生。"
        ),
        make_match_pairs(
            "u61_s5_p1_q10", "u61_s5_p1_m10",
            [
                ("学院", "xuéyuàn", "fakultas akademi"),
                ("研究生", "yánjiūshēng", "pascasarjana"),
                ("实验", "shíyàn", "eksperimen"),
                ("绘画", "huìhuà", "melukis"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u61_s5_p2_q1", "院长", "yuànzhǎng", "dekan", "u61_s5_p2_opt1",
            [
                ("dekan", "art_work_gentleman", True),
                ("kakek", "art_fam_grandfather", False),
                ("tiket", "art_tour_flight_ticket", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_sentence_builder(
            "u61_s5_p2_q2", "Susun kalimat berikut",
            "Dekan menyampaikan pidato penyambutan pada upacara wisuda.",
            "院长 在 毕业 典礼 上 发表 讲话",
            "Yuànzhǎng zài bìyè diǎnlǐ shang fābiǎo jiǎnghuà",
            "院长在毕业典礼上发表讲话。"
        ),
        make_match_pairs(
            "u61_s5_p2_q3", "u61_s5_p2_m3",
            [
                ("院长", "yuànzhǎng", "dekan / kepala institut"),
                ("专业", "zhuānyè", "jurusan / profesional"),
                ("典礼", "diǎnlǐ", "upacara seremoni"),
                ("计算机", "jìsuànjī", "komputer"),
            ]
        ),
        make_pinyin_keyboard("u61_s5_p2_q4", "院长", "yuànzhǎng", "dekan / kepala akademi", "yuanzhang"),
        make_sentence_builder(
            "u61_s5_p2_q5", "Apa yang Anda dengar?",
            "Jurusan kuliahnya adalah ilmu komputer dan kecerdasan buatan.",
            "她 在 大学 学 的 专业 是 计算机",
            "Tā zài dàxué xué de zhuānyè shì jìsuànjī",
            "她在大学学的专业是计算机。",
            is_listening=True
        ),
        make_sentence_choice(
            "u61_s5_p2_q6",
            "Saat memilih jurusan kuliah kita harus mempertimbangkan minat sendiri.",
            "选择 大学 专业 时 要 结合 个人 兴趣",
            "Xuǎnzé dàxué zhuānyè shí yào jiéhé gèrén xìngqù",
            "准备 出国 旅游 时 要 提前 办理 签证",
            "Zhǔnbèi chūguó lǚyóu shí yào tíqián bànlǐ qiānzhèng",
            "参加 体育 比赛 时 要 严格 遵守 规则",
            "Cānjiā tǐyù bǐsài shí yào yángé zūnshǒu guīzé",
            "选择大学专业时要结合个人兴趣。"
        ),
        make_picture_choice(
            "u61_s5_p2_q7", "专业", "zhuānyè", "jurusan profesional", "u61_s5_p2_opt7",
            [
                ("jurusan profesional", "art_edu_book_chinese", True),
                ("hujan", "art_weather_rain", False),
                ("kursi", "art_fam_chair", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_pinyin_keyboard("u61_s5_p2_q8", "专业", "zhuānyè", "jurusan / profesional", "zhuanye"),
        make_sentence_builder(
            "u61_s5_p2_q9", "Susun kalimat berikut",
            "Dekan mendorong para mahasiswa agar giat menekuni bidang jurusannya.",
            "院长 鼓励 同学 们 认真 学好 专业",
            "Yuànzhǎng gǔlì tóngxué men rènzhēn xuéhǎo zhuānyè",
            "院长鼓励同学们认真学好专业。"
        ),
        make_match_pairs(
            "u61_s5_p2_q10", "u61_s5_p2_m10",
            [
                ("毕业", "bìyè", "lulus kuliah"),
                ("教授", "jiàoshòu", "profesor"),
                ("院长", "yuànzhǎng", "dekan"),
                ("专业", "zhuānyè", "jurusan"),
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
    file_path = os.path.join(base_dir, f"Bab61Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab61Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab61Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 61 Stage 1 to 5 data files generated successfully!")
