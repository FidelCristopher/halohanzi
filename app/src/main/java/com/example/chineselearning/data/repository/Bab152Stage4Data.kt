package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage4Part1Exercises = listOf(
    Exercise(
        id = "u152_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物理",
        targetPinyin = "wùlǐ",
        targetTranslation = "fisika",
        correctAnswer = "fisika",
        audioToSpeak = "物理",
        pictureOptions = listOf(
            PictureOption("u152_s4_p1_opt1_1", "fisika", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u152_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u152_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hukum fisika menjelaskan berbagai fenomena alam dari cahaya hingga gravitasi.",
        targetHanzi = "物理 规律 解释 了 许多 自然 现象 。",
        targetPinyin = "Wùlǐ guīlǜ jiěshì le xǔduō zìrán xiànxiàng .",
        wordChips = listOf("物理:Wùlǐ", "规律:guīlǜ", "解释:jiěshì", "了:le", "许多:xǔduō", "自然:zìrán", "现象:xiànxiàng", "。:."),
        correctAnswer = "物理,规律,解释,了,许多,自然,现象,。",
        audioToSpeak = "物理规律解释了许多自然现象。"
    ),

    Exercise(
        id = "u152_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s4_p1_m3_1", "物理", "wùlǐ", "fisika"),
            MatchPairItem("u152_s4_p1_m3_2", "现场", "xiànchǎng", "lokasi kejadian / langsung"),
            MatchPairItem("u152_s4_p1_m3_3", "现状", "xiànzhuàng", "kondisi saat ini"),
            MatchPairItem("u152_s4_p1_m3_4", "宣布", "xuānbù", "mengumumkan")
        )
    ),

    Exercise(
        id = "u152_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fisika",
        sentenceWithBlank = "物理 (________)",
        targetHanzi = "物理",
        targetPinyin = "wùlǐ",
        correctAnswer = "wuli",
        keyboardKeys = listOf("w", "u", "l", "i", "x", "a", "n", "c", "h", "g", "z", "b"),
        audioToSpeak = "物理"
    ),

    Exercise(
        id = "u152_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penonton di lokasi langsung bertepuk tangan meriah saat percobaan berhasil.",
        targetHanzi = "实验 成功 时 ， 现场 观众 热烈 鼓掌 。",
        targetPinyin = "Shíyàn chénggōng shí , xiànchǎng guānzhòng rèliè gǔzhǎng .",
        wordChips = listOf("实验:Shíyàn", "成功:chénggōng", "时:shí", "，:,", "现场:xiànchǎng", "观众:guānzhòng", "热烈:rèliè", "鼓掌:gǔzhǎng", "。:."),
        correctAnswer = "实验,成功,时,，,现场,观众,热烈,鼓掌,。",
        illustrationRes = 0,
        audioToSpeak = "实验成功时，现场观众热烈鼓掌。"
    ),

    Exercise(
        id = "u152_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 对 物理 充满 兴趣 ， 经常 自己 动手 做 小 实验 。",
        targetPinyin = "Tā duì wùlǐ chōngmǎn xìngqù , jīngcháng zìjǐ dòngshǒu zuò xiǎo shíyàn .",
        targetTranslation = "Dia penuh minat pada fisika dan sering mempraktikkan eksperimen kecil sendiri.",
        correctAnswer = "Tā duì wùlǐ chōngmǎn xìngqù , jīngcháng zìjǐ dòngshǒu zuò xiǎo shíyàn .\n他 对 物理 充满 兴趣 ， 经常 自己 动手 做 小 实验 。",
        options = listOf(
            "Tā duì wùlǐ chōngmǎn xìngqù , jīngcháng zìjǐ dòngshǒu zuò xiǎo shíyàn .\n他 对 物理 充满 兴趣 ， 经常 自己 动手 做 小 实验 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "他对物理充满兴趣，经常自己动手做小实验。"
    ),

    Exercise(
        id = "u152_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现场",
        targetPinyin = "xiànchǎng",
        targetTranslation = "lokasi kejadian / langsung",
        correctAnswer = "lokasi kejadian / langsung",
        audioToSpeak = "现场",
        pictureOptions = listOf(
            PictureOption("u152_s4_p1_opt7_1", "lokasi kejadian / langsung", "", R.drawable.art_digi_camera, true),
            PictureOption("u152_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u152_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u152_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lokasi kejadian / langsung",
        sentenceWithBlank = "现场 (________)",
        targetHanzi = "现场",
        targetPinyin = "xiànchǎng",
        correctAnswer = "xianchang",
        keyboardKeys = listOf("x", "i", "a", "n", "c", "h", "g", "w", "u", "l", "z", "b"),
        audioToSpeak = "现场"
    ),

    Exercise(
        id = "u152_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wartawan sedang meliput langsung pameran sains dan teknologi dari lokasi acara.",
        targetHanzi = "记者 正在 科技 展 现场 进行 报道 。",
        targetPinyin = "Jìzhě zhèngzài kējì zhǎn xiànchǎng jìnxíng bàodào .",
        wordChips = listOf("记者:Jìzhě", "正在:zhèngzài", "科技:kējì", "展:zhǎn", "现场:xiànchǎng", "进行:jìnxíng", "报道:bàodào", "。:."),
        correctAnswer = "记者,正在,科技,展,现场,进行,报道,。",
        audioToSpeak = "记者正在科技展现场进行报道。"
    ),

    Exercise(
        id = "u152_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "教授 在 现场 演示 了 一 个 十分 有趣 的 物理 实验 。",
        targetPinyin = "Jiàoshòu zài xiànchǎng yǎnshì le yí ge shífēn yǒuqù de wùlǐ shíyàn .",
        targetTranslation = "Profesor mendemonstrasikan sebuah eksperimen fisika yang sangat menarik secara langsung.",
        correctAnswer = "Jiàoshòu zài xiànchǎng yǎnshì le yí ge shífēn yǒuqù de wùlǐ shíyàn .\n教授 在 现场 演示 了 一 个 十分 有趣 的 物理 实验 。",
        options = listOf(
            "Jiàoshòu zài xiànchǎng yǎnshì le yí ge shífēn yǒuqù de wùlǐ shíyàn .\n教授 在 现场 演示 了 一 个 十分 有趣 的 物理 实验 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "教授在现场演示了一个十分有趣的物理实验。"
    )
)

val bab152Stage4Part2Exercises = listOf(
    Exercise(
        id = "u152_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现状",
        targetPinyin = "xiànzhuàng",
        targetTranslation = "kondisi saat ini",
        correctAnswer = "kondisi saat ini",
        audioToSpeak = "现状",
        pictureOptions = listOf(
            PictureOption("u152_s4_p2_opt1_1", "kondisi saat ini", "", R.drawable.art_cal_today, true),
            PictureOption("u152_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s4_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u152_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita tidak boleh berpuas diri dengan kondisi saat ini, melainkan terus berinovasi.",
        targetHanzi = "我们 不 能 满足 于 现状 ， 要 不断 创新 。",
        targetPinyin = "Wǒmen bù néng mǎnzú yú xiànzhuàng , yào búduàn chuàngxīn .",
        wordChips = listOf("我们:Wǒmen", "不:bù", "能:néng", "满足:mǎnzú", "于:yú", "现状:xiànzhuàng", "，:,", "要:yào", "不断:búduàn", "创新:chuàngxīn", "。:."),
        correctAnswer = "我们,不,能,满足,于,现状,，,要,不断,创新,。",
        audioToSpeak = "我们不能满足于现状，要不断创新。"
    ),

    Exercise(
        id = "u152_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s4_p2_m3_1", "现状", "xiànzhuàng", "kondisi saat ini"),
            MatchPairItem("u152_s4_p2_m3_2", "宣布", "xuānbù", "mengumumkan"),
            MatchPairItem("u152_s4_p2_m3_3", "物理", "wùlǐ", "fisika"),
            MatchPairItem("u152_s4_p2_m3_4", "现场", "xiànchǎng", "lokasi langsung")
        )
    ),

    Exercise(
        id = "u152_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kondisi saat ini",
        sentenceWithBlank = "现状 (________)",
        targetHanzi = "现状",
        targetPinyin = "xiànzhuàng",
        correctAnswer = "xianzhuang",
        keyboardKeys = listOf("x", "i", "a", "n", "z", "h", "u", "g", "b", "w", "l", "c"),
        audioToSpeak = "现状"
    ),

    Exercise(
        id = "u152_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pembawa acara dengan gembira mengumumkan daftar pemenang lomba sains tahun ini.",
        targetHanzi = "主持人 高兴 地 宣布 了 获奖 名单 。",
        targetPinyin = "Zhǔchírén gāoxìng de xuānbù le huòjiǎng míngdān .",
        wordChips = listOf("主持人:Zhǔchírén", "高兴:gāoxìng", "地:de", "宣布:xuānbù", "了:le", "获奖:huòjiǎng", "名单:míngdān", "。:."),
        correctAnswer = "主持人,高兴,地,宣布,了,获奖,名单,。",
        illustrationRes = 0,
        audioToSpeak = "主持人高兴地宣布了获奖名单。"
    ),

    Exercise(
        id = "u152_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 调研 报告 客观 反映 了 行业 发展 的 现状 。",
        targetPinyin = "Zhè fèn diàoyán bàogào kèguān fǎnyìng le hángyè fāzhǎn de xiànzhuàng .",
        targetTranslation = "Laporan riset lapangan ini secara objektif mencerminkan kondisi perkembangan industri saat ini.",
        correctAnswer = "Zhè fèn diàoyán bàogào kèguān fǎnyìng le hángyè fāzhǎn de xiànzhuàng .\n这 份 调研 报告 客观 反映 了 行业 发展 的 现状 。",
        options = listOf(
            "Zhè fèn diàoyán bàogào kèguān fǎnyìng le hángyè fāzhǎn de xiànzhuàng .\n这 份 调研 报告 客观 反映 了 行业 发展 的 现状 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这份调研报告客观反映了行业发展的现状。"
    ),

    Exercise(
        id = "u152_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宣布",
        targetPinyin = "xuānbù",
        targetTranslation = "mengumumkan",
        correctAnswer = "mengumumkan",
        audioToSpeak = "宣布",
        pictureOptions = listOf(
            PictureOption("u152_s4_p2_opt7_1", "mengumumkan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u152_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u152_s4_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s4_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u152_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengumumkan",
        sentenceWithBlank = "宣布 (________)",
        targetHanzi = "宣布",
        targetPinyin = "xuānbù",
        correctAnswer = "xuanbu",
        keyboardKeys = listOf("x", "u", "a", "n", "b", "i", "z", "h", "g", "w", "l", "c"),
        audioToSpeak = "宣布"
    ),

    Exercise(
        id = "u152_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketua panitia resmi mengumumkan pembukaan konferensi ilmu pengetahuan tahunan.",
        targetHanzi = "主席 正式 宣布 科学 大会 开幕 。",
        targetPinyin = "Zhǔxí zhèngshì xuānbù kēxué dàhuì kāimù .",
        wordChips = listOf("主席:Zhǔxí", "正式:zhèngshì", "宣布:xuānbù", "科学:kēxué", "大会:dàhuì", "开幕:kāimù", "。:."),
        correctAnswer = "主席,正式,宣布,科学,大会,开幕,。",
        audioToSpeak = "主席正式宣布科学大会开幕。"
    ),

    Exercise(
        id = "u152_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "研究 中心 宣布 将 投入 更多 资源 改善 科研 现状 。",
        targetPinyin = "Yánjiū zhōngxīn xuānbù jiāng tóurù gèngduō zīyuán gǎishàn kēyán xiànzhuàng .",
        targetTranslation = "Pusat riset mengumumkan akan menginvestasikan lebih banyak sumber daya untuk memperbaiki kondisi riset.",
        correctAnswer = "Yánjiū zhōngxīn xuānbù jiāng tóurù gèngduō zīyuán gǎishàn kēyán xiànzhuàng .\n研究 中心 宣布 将 投入 更多 资源 改善 科研 现状 。",
        options = listOf(
            "Yánjiū zhōngxīn xuānbù jiāng tóurù gèngduō zīyuán gǎishàn kēyán xiànzhuàng .\n研究 中心 宣布 将 投入 更多 资源 改善 科研 现状 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "研究中心宣布将投入更多资源改善科研现状。"
    )
)
