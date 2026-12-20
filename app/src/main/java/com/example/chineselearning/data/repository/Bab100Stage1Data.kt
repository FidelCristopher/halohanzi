package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage1Part1Exercises = listOf(
    Exercise(
        id = "u100_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等",
        targetPinyin = "děng",
        targetTranslation = "dan lain-lain / peringkat",
        correctAnswer = "dan lain-lain / peringkat",
        audioToSpeak = "等",
        pictureOptions = listOf(
            PictureOption("u100_s1_p1_opt1_1", "dan lain-lain / peringkat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u100_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u100_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u100_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u100_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penilaian produk ini mempertimbangkan mutu, harga, dan layanan purnajual serta faktor lainnya.",
        targetHanzi = "评价 产品 要 综合 考虑 质量 、 价格 等 因素 。",
        targetPinyin = "Píngjià chǎnpǐn yào zōnghé kǎolǜ zhìliàng , jiàgé děng yīnsù .",
        wordChips = listOf("评价:Píngjià", "产品:chǎnpǐn", "要:yào", "综合:zōnghé", "考虑:kǎolǜ", "质量:zhìliàng", "、:,", "价格:jiàgé", "等:děng", "因素:yīnsù", "。:."),
        correctAnswer = "评价,产品,要,综合,考虑,质量,、,价格,等,因素,。",
        audioToSpeak = "评价产品要综合考虑质量、价格等因素。"
    ),

    Exercise(
        id = "u100_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s1_p1_m3_1", "等", "děng", "dan lain-lain / kelas"),
            MatchPairItem("u100_s1_p1_m3_2", "等到", "děngdào", "sampai saatnya"),
            MatchPairItem("u100_s1_p1_m3_3", "评价", "píngjià", "evaluasi / penilaian"),
            MatchPairItem("u100_s1_p1_m3_4", "质量", "zhìliàng", "mutu / kualitas")
        )
    ),

    Exercise(
        id = "u100_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dan lain-lain / peringkat",
        sentenceWithBlank = "等 (________)",
        targetHanzi = "等",
        targetPinyin = "děng",
        correctAnswer = "deng",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "b", "h", "s", "t"),
        audioToSpeak = "等"
    ),

    Exercise(
        id = "u100_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tunggu hingga seluruh hasil pengujian keluar, barulah kita membuat penilaian objektif.",
        targetHanzi = "等到 全部 检测 结果 出来 后 ， 再 做 客观 评价 。",
        targetPinyin = "Děngdào quánbù jiǎncè jiéguǒ chūlái hòu , zài zuò kèguān píngjià .",
        wordChips = listOf("等到:Děngdào", "全部:quánbù", "检测:jiǎncè", "结果:jiéguǒ", "出来:chūlái", "后:hòu", "，:,", "再:zài", "做:zuò", "客观:kèguān", "评价:píngjià", "。:."),
        correctAnswer = "等到,全部,检测,结果,出来,后,，,再,做,客观,评价,。",
        illustrationRes = 0,
        audioToSpeak = "等到全部检测结果出来后，再做客观评价。"
    ),

    Exercise(
        id = "u100_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 批 茶叶 经过 严格 筛选 ， 属于 一 等 精品 。",
        targetPinyin = "Zhè pī cháyè jīngguò yángé shāixuǎn , shǔyú yī děng jīngpǐn .",
        targetTranslation = "Kelompok daun teh ini melalui seleksi ketat dan termasuk produk unggulan kelas satu.",
        correctAnswer = "Zhè pī cháyè jīngguò yángé shāixuǎn , shǔyú yī děng jīngpǐn .\n这 批 茶叶 经过 严格 筛选 ， 属于 一 等 精品 。",
        options = listOf(
            "Zhè pī cháyè jīngguò yángé shāixuǎn , shǔyú yī děng jīngpǐn .\n这 批 茶叶 经过 严格 筛选 ， 属于 一 等 精品 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这批茶叶经过严格筛选，属于一等精品。"
    ),

    Exercise(
        id = "u100_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等到",
        targetPinyin = "děngdào",
        targetTranslation = "sampai saatnya",
        correctAnswer = "sampai saatnya",
        audioToSpeak = "等到",
        pictureOptions = listOf(
            PictureOption("u100_s1_p1_opt7_1", "sampai saatnya", "", R.drawable.art_time_clock, true),
            PictureOption("u100_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u100_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u100_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u100_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai saatnya",
        sentenceWithBlank = "等到 (________)",
        targetHanzi = "等到",
        targetPinyin = "děngdào",
        correctAnswer = "dengdao",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "o", "i", "u", "b", "h", "s", "t"),
        audioToSpeak = "等到"
    ),

    Exercise(
        id = "u100_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tunggu sampai kedua sampel selesai dibandingkan, baru kita putuskan pemasok terbaik.",
        targetHanzi = "等到 两 份 样品 对比 完成 ， 再 决定 合作方 。",
        targetPinyin = "Děngdào liǎng fèn yàngpǐn duìbǐ wánchéng , zài juédìng hézuòfāng .",
        wordChips = listOf("等到:Děngdào", "两:liǎng", "份:fèn", "样品:yàngpǐn", "对比:duìbǐ", "完成:wánchéng", "，:,", "再:zài", "决定:juédìng", "合作方:hézuòfāng", "。:."),
        correctAnswer = "等到,两,份,样品,对比,完成,，,再,决定,合作方,。",
        audioToSpeak = "等到两份样品对比完成，再决定合作方。"
    ),

    Exercise(
        id = "u100_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s1_p1_m10_1", "等", "děng", "seterusnya / peringkat"),
            MatchPairItem("u100_s1_p1_m10_2", "等到", "děngdào", "menunggu hingga"),
            MatchPairItem("u100_s1_p1_m10_3", "客观", "kèguān", "objektif"),
            MatchPairItem("u100_s1_p1_m10_4", "样品", "yàngpǐn", "sampel produk")
        )
    )
)

val bab100Stage1Part2Exercises = listOf(
    Exercise(
        id = "u100_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好好",
        targetPinyin = "hǎohǎo",
        targetTranslation = "dengan saksama / baik-baik",
        correctAnswer = "dengan saksama / baik-baik",
        audioToSpeak = "好好",
        pictureOptions = listOf(
            PictureOption("u100_s1_p2_opt1_1", "dengan saksama / baik-baik", "", R.drawable.art_edu_study, true),
            PictureOption("u100_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u100_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u100_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u100_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum membeli peralatan penting, kita harus membandingkan kinerjanya dengan saksama.",
        targetHanzi = "购买 重要 设备 前 ， 要 好好 比较 各项 性能 。",
        targetPinyin = "Gòumǎi zhòngyào shèbèi qián , yào hǎohǎo bǐjiào gèxiàng xìngnéng .",
        wordChips = listOf("购买:Gòumǎi", "重要:zhòngyào", "设备:shèbèi", "前:qián", "，:,", "要:yào", "好好:hǎohǎo", "比较:bǐjiào", "各项:gèxiàng", "性能:xìngnéng", "。:."),
        correctAnswer = "购买,重要,设备,前,，,要,好好,比较,各项,性能,。",
        audioToSpeak = "购买重要设备前，要好好比较各项性能。"
    ),

    Exercise(
        id = "u100_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s1_p2_m3_1", "好好", "hǎohǎo", "dengan saksama"),
            MatchPairItem("u100_s1_p2_m3_2", "将", "jiāng", "akan / dengan"),
            MatchPairItem("u100_s1_p2_m3_3", "性能", "xìngnéng", "performa / kinerja"),
            MatchPairItem("u100_s1_p2_m3_4", "标准", "biāozhǔn", "kriteria / standar")
        )
    ),

    Exercise(
        id = "u100_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan saksama / baik-baik",
        sentenceWithBlank = "好好 (________)",
        targetHanzi = "好好",
        targetPinyin = "hǎohǎo",
        correctAnswer = "haohao",
        keyboardKeys = listOf("h", "a", "o", "e", "i", "u", "n", "g", "b", "d", "s", "t"),
        audioToSpeak = "好好"
    ),

    Exercise(
        id = "u100_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dewan juri akan menilai setiap karya secara adil berdasarkan kriteria mutu yang jelas.",
        targetHanzi = "评委 将 依据 统一 标准 对 作品 进行 评分 。",
        targetPinyin = "Píngwěi jiāng yījù tǒngyī biāozhǔn duì zuòpǐn jìnxíng píngfēn .",
        wordChips = listOf("评委:Píngwěi", "将:jiāng", "依据:yījù", "统一:tǒngyī", "标准:biāozhǔn", "对:duì", "作品:zuòpǐn", "进行:jìnxíng", "评分:píngfēn", "。:."),
        correctAnswer = "评委,将,依据,统一,标准,对,作品,进行,评分,。",
        illustrationRes = 0,
        audioToSpeak = "评委将依据统一标准对作品进行评分。"
    ),

    Exercise(
        id = "u100_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 评估 报告 值得 团队 好好 研究 和 讨论 。",
        targetPinyin = "Zhè fèn pínggū bàogào zhídé tuánduì hǎohǎo yánjiū hé tǎolùn .",
        targetTranslation = "Laporan evaluasi ini layak diteliti dan didiskusikan tim dengan sungguh-sungguh.",
        correctAnswer = "Zhè fèn pínggū bàogào zhídé tuánduì hǎohǎo yánjiū hé tǎolùn .\n这 份 评估 报告 值得 团队 好好 研究 和 讨论 。",
        options = listOf(
            "Zhè fèn pínggū bàogào zhídé tuánduì hǎohǎo yánjiū hé tǎolùn .\n这 份 评估 报告 值得 团队 好好 研究 和 讨论 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "这份评估报告值得团队好好研究和讨论。"
    ),

    Exercise(
        id = "u100_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将",
        targetPinyin = "jiāng",
        targetTranslation = "akan / dengan",
        correctAnswer = "akan / dengan",
        audioToSpeak = "将",
        pictureOptions = listOf(
            PictureOption("u100_s1_p2_opt7_1", "akan / dengan", "", R.drawable.art_sun_morning, true),
            PictureOption("u100_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u100_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u100_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akan / dengan",
        sentenceWithBlank = "将 (________)",
        targetHanzi = "将",
        targetPinyin = "jiāng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "将"
    ),

    Exercise(
        id = "u100_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Departemen mutu akan melakukan pemeriksaan menyeluruh terhadap seluruh produk baru.",
        targetHanzi = "质检 部门 将 对 新款 产品 进行 严格 抽检 。",
        targetPinyin = "Zhìjiǎn bùmén jiāng duì xīnkuǎn chǎnpǐn jìnxíng yángé chōujiǎn .",
        wordChips = listOf("质检:Zhìjiǎn", "部门:bùmén", "将:jiāng", "对:duì", "新款:xīnkuǎn", "产品:chǎnpǐn", "进行:jìnxíng", "严格:yángé", "抽检:chōujiǎn", "。:."),
        correctAnswer = "质检,部门,将,对,新款,产品,进行,严格,抽检,。",
        audioToSpeak = "质检部门将对新款产品进行严格抽检。"
    ),

    Exercise(
        id = "u100_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s1_p2_m10_1", "好好", "hǎohǎo", "sungguh-sungguh"),
            MatchPairItem("u100_s1_p2_m10_2", "将", "jiāng", "akan segera"),
            MatchPairItem("u100_s1_p2_m10_3", "评委", "píngwěi", "dewan juri"),
            MatchPairItem("u100_s1_p2_m10_4", "评分", "píngfēn", "memberi nilai")
        )
    )
)
