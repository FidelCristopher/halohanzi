package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 74: Kualitas Produk, Merek & Produksi - STAGE 1
// =========================================================================

val bab74Stage1Part1Exercises = listOf(
    Exercise(
        id = "u74_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保证",
        targetPinyin = "bǎozhèng",
        targetTranslation = "menjamin / jaminan",
        correctAnswer = "menjamin / jaminan",
        audioToSpeak = "保证",
        pictureOptions = listOf(
            PictureOption("u74_s1_p1_opt1_1", "menjamin / jaminan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u74_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u74_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u74_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u74_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pabrik memeriksa ketat setiap produk demi menjamin kualitas tinggi.",
        targetHanzi = "工厂 严格 检查 每件 产品 以 保证 质量",
        targetPinyin = "Gōngchǎng yángé jiǎnchá měijiàn chǎnpǐn yǐ bǎozhèng zhìliàng",
        wordChips = listOf("工厂:Gōngchǎng", "严格:yángé", "检查:jiǎnchá", "每件:měijiàn", "产品:chǎnpǐn", "以:yǐ", "保证:bǎozhèng", "质量:zhìliàng"),
        correctAnswer = "工厂,严格,检查,每件,产品,以,保证,质量",
        audioToSpeak = "工厂严格检查每件产品以保证质量。"
    ),

    Exercise(
        id = "u74_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s1_p1_m3_1", "保证", "bǎozhèng", "menjamin / jaminan"),
            MatchPairItem("u74_s1_p1_m3_2", "背包", "bēibāo", "tas ransel"),
            MatchPairItem("u74_s1_p1_m3_3", "结实", "jiēshi", "kuat / kokoh"),
            MatchPairItem("u74_s1_p1_m3_4", "防水", "fángshuǐ", "tahan air")
        )
    ),

    Exercise(
        id = "u74_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjamin / jaminan",
        sentenceWithBlank = "保证 (________)",
        targetHanzi = "保证",
        targetPinyin = "bǎozhèng",
        correctAnswer = "baozheng",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "e", "n", "g", "i", "u", "d", "j"),
        audioToSpeak = "保证"
    ),

    Exercise(
        id = "u74_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tas ransel perjalanan ini bukan hanya ringan melainkan juga sangat kokoh.",
        targetHanzi = "这款 旅行 背包 不仅 轻便 而且 非常 结实",
        targetPinyin = "Zhèkuǎn lǚxíng bēibāo bùjǐn qīngbiàn érqiě fēicháng jiēshi",
        wordChips = listOf("这款:Zhèkuǎn", "旅行:lǚxíng", "背包:bēibāo", "不仅:bùjǐn", "轻便:qīngbiàn", "而且:érqiě", "非常:fēicháng", "结实:jiēshi"),
        correctAnswer = "这款,旅行,背包,不仅,轻便,而且,非常,结实",
        illustrationRes = 0,
        audioToSpeak = "这款旅行背包不仅轻便而且非常结实。"
    ),

    Exercise(
        id = "u74_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 保证 按时 完成 所有 客户 订单 。",
        targetPinyin = "Wǒmen bǎozhèng ànshí wánchéng suǒyǒu kèhù dìngdān .",
        targetTranslation = "Kami menjamin pengiriman seluruh pesanan pelanggan selesai tepat waktu.",
        correctAnswer = "Wǒmen bǎozhèng ànshí wánchéng suǒyǒu kèhù dìngdān .\n我们 保证 按时 完成 所有 客户 订单 。",
        options = listOf(
            "Wǒmen bǎozhèng ànshí wánchéng suǒyǒu kèhù dìngdān .\n我们 保证 按时 完成 所有 客户 订单 。",
            "Wǒmen zhōumò jìhuà yìqǐ cānguān chéngshì bówùguǎn .\n我们 周末 计划 一起 参观 城市 博物馆 。",
            "Wǒmen měitiān zǎochen jiānchí liànxí Hànyǔ pǔtōnghuà .\n我们 每天 早晨 坚持 练习 汉语 普通话 。"
        ),
        audioToSpeak = "我们保证按时完成所有客户订单。"
    ),

    Exercise(
        id = "u74_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背包",
        targetPinyin = "bēibāo",
        targetTranslation = "tas ransel",
        correctAnswer = "tas ransel",
        audioToSpeak = "背包",
        pictureOptions = listOf(
            PictureOption("u74_s1_p1_opt7_1", "tas ransel", "", R.drawable.art_cloth_bag, true),
            PictureOption("u74_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u74_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u74_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u74_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tas ransel",
        sentenceWithBlank = "背包 (________)",
        targetHanzi = "背包",
        targetPinyin = "bēibāo",
        correctAnswer = "beibao",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "背包"
    ),

    Exercise(
        id = "u74_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tas ransel baru ini memiliki ruang cukup untuk komputer jinjing.",
        targetHanzi = "这个 新 背包 的 空间 足够 放 笔记本 电脑",
        targetPinyin = "Zhège xīn bēibāo de kōngjiān zúgòu fàng bǐjìběn diànnǎo",
        wordChips = listOf("这个:Zhège", "新:xīn", "背包:bēibāo", "的:de", "空间:kōngjiān", "足够:zúgòu", "放:fàng", "笔记本:bǐjìběn", "电脑:diànnǎo"),
        correctAnswer = "这个,新,背包,的,空间,足够,放,笔记本,电脑",
        audioToSpeak = "这个新背包的空间足够放笔记本电脑。"
    ),

    Exercise(
        id = "u74_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s1_p1_m10_1", "保证", "bǎozhèng", "menjamin"),
            MatchPairItem("u74_s1_p1_m10_2", "背包", "bēibāo", "tas ransel"),
            MatchPairItem("u74_s1_p1_m10_3", "订单", "dìngdān", "pesanan"),
            MatchPairItem("u74_s1_p1_m10_4", "严格", "yángé", "ketat")
        )
    )
)

val bab74Stage1Part2Exercises = listOf(
    Exercise(
        id = "u74_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材料",
        targetPinyin = "cáiliào",
        targetTranslation = "bahan / materi",
        correctAnswer = "bahan / materi",
        audioToSpeak = "材料",
        pictureOptions = listOf(
            PictureOption("u74_s1_p2_opt1_1", "bahan / materi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u74_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u74_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u74_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u74_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perabot rumah ini dibuat seluruhnya dari bahan ramah lingkungan.",
        targetHanzi = "这套 家具 全部 由 环保 材料 制成",
        targetPinyin = "Zhètào jiājù quánbù yóu huánbǎo cáiliào zhìchéng",
        wordChips = listOf("这套:Zhètào", "家具:jiājù", "全部:quánbù", "由:yóu", "环保:huánbǎo", "材料:cáiliào", "制成:zhìchéng"),
        correctAnswer = "这套,家具,全部,由,环保,材料,制成",
        audioToSpeak = "这套家具全部由环保材料制成。"
    ),

    Exercise(
        id = "u74_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s1_p2_m3_1", "材料", "cáiliào", "bahan / materi"),
            MatchPairItem("u74_s1_p2_m3_2", "产生", "chǎnshēng", "menghasilkan / muncul"),
            MatchPairItem("u74_s1_p2_m3_3", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u74_s1_p2_m3_4", "影响", "yǐngxiǎng", "pengaruh / dampak")
        )
    ),

    Exercise(
        id = "u74_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan / materi",
        sentenceWithBlank = "材料 (________)",
        targetHanzi = "材料",
        targetPinyin = "cáiliào",
        correctAnswer = "cailiao",
        keyboardKeys = listOf("c", "a", "i", "l", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "材料"
    ),

    Exercise(
        id = "u74_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peningkatan desain ini menghasilkan dampak positif yang sangat besar.",
        targetHanzi = "这次 设计 改进 产生 了 积极 的 市场 影响",
        targetPinyin = "Zhècì shèjì gǎijìn chǎnshēng le jījí de shìchǎng yǐngxiǎng",
        wordChips = listOf("这次:Zhècì", "设计:shèjì", "改进:gǎijìn", "产生:chǎnshēng", "了:le", "积极:jījí", "的:de", "市场:shìchǎng", "影响:yǐngxiǎng"),
        correctAnswer = "这次,设计,改进,产生,了,积极,的,市场,影响",
        illustrationRes = 0,
        audioToSpeak = "这次设计改进产生了积极的市场影响。"
    ),

    Exercise(
        id = "u74_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 新 技术 能 产生 清洁 能源 。",
        targetPinyin = "Zhèxiàng xīn jìshù néng chǎnshēng qīngjié néngyuán .",
        targetTranslation = "Teknologi baru ini menghasilkan energi bersih tanpa polusi udara.",
        correctAnswer = "Zhèxiàng xīn jìshù néng chǎnshēng qīngjié néngyuán .\n这项 新 技术 能 产生 清洁 能源 。",
        options = listOf(
            "Zhèxiàng xīn jìshù néng chǎnshēng qīngjié néngyuán .\n这项 新 技术 能 产生 清洁 能源 。",
            "Zhètàng zǎo lièchē néng zhǔnshí dàodá Shànghǎi .\n这趟 早 列车 能 准时 到达 上海 。",
            "Zhèwèi lǎo jiàoshòu néng liúlì jiǎngjiě lìshǐ .\n这位 老 教授 能 流利 讲解 历史 。"
        ),
        audioToSpeak = "这项新技术能产生清洁能源。"
    ),

    Exercise(
        id = "u74_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产生",
        targetPinyin = "chǎnshēng",
        targetTranslation = "menghasilkan / muncul",
        correctAnswer = "menghasilkan / muncul",
        audioToSpeak = "产生",
        pictureOptions = listOf(
            PictureOption("u74_s1_p2_opt7_1", "menghasilkan / muncul", "", R.drawable.art_nature_flower, true),
            PictureOption("u74_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u74_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u74_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u74_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghasilkan / muncul",
        sentenceWithBlank = "产生 (________)",
        targetHanzi = "产生",
        targetPinyin = "chǎnshēng",
        correctAnswer = "chansheng",
        keyboardKeys = listOf("c", "h", "a", "n", "s", "e", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "产生"
    ),

    Exercise(
        id = "u74_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap siapkan seluruh bahan pendaftaran sebelum rapat dimulai.",
        targetHanzi = "请 在 开会 前 准备好 所有 申报 材料",
        targetPinyin = "Qǐng zài kāihuì qián zhǔnbèihǎo suǒyǒu shēnbào cáiliào",
        wordChips = listOf("请:Qǐng", "在:zài", "开会:kāihuì", "前:qián", "准备好:zhǔnbèihǎo", "所有:suǒyǒu", "申报:shēnbào", "材料:cáiliào"),
        correctAnswer = "请,在,开会,前,准备好,所有,申报,材料",
        audioToSpeak = "请在开会前准备好所有申报材料。"
    ),

    Exercise(
        id = "u74_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s1_p2_m10_1", "保证", "bǎozhèng", "menjamin"),
            MatchPairItem("u74_s1_p2_m10_2", "背包", "bēibāo", "tas ransel"),
            MatchPairItem("u74_s1_p2_m10_3", "材料", "cáiliào", "bahan / materi"),
            MatchPairItem("u74_s1_p2_m10_4", "产生", "chǎnshēng", "menghasilkan")
        )
    )
)
