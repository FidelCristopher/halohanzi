package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 69: Kinerja, Promosi & Profesionalisme - STAGE 1
// =========================================================================

val bab69Stage1Part1Exercises = listOf(
    Exercise(
        id = "u69_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办理",
        targetPinyin = "bànlǐ",
        targetTranslation = "mengurus / memproses",
        correctAnswer = "mengurus / memproses",
        audioToSpeak = "办理",
        pictureOptions = listOf(
            PictureOption("u69_s1_p1_opt1_1", "mengurus / memproses", "", R.drawable.art_work_office, true),
            PictureOption("u69_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u69_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u69_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u69_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pegawai baru hari ini pergi ke bagian personalia mengurus administrasi.",
        targetHanzi = "新 员工 今天 去 人事部 办理 入职 手续",
        targetPinyin = "Xīn yuángōng jīntiān qù rénshìbù bànlǐ rùzhí shǒuxù",
        wordChips = listOf("新:Xīn", "员工:yuángōng", "今天:jīntiān", "去:qù", "人事部:rénshìbù", "办理:bànlǐ", "入职:rùzhí", "手续:shǒuxù"),
        correctAnswer = "新,员工,今天,去,人事部,办理,入职,手续",
        audioToSpeak = "新员工今天去人事部办理入职手续。"
    ),

    Exercise(
        id = "u69_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s1_p1_m3_1", "办理", "bànlǐ", "mengurus / memproses"),
            MatchPairItem("u69_s1_p1_m3_2", "办事", "bànshì", "mengurus pekerjaan"),
            MatchPairItem("u69_s1_p1_m3_3", "手续", "shǒuxù", "prosedur administrasi"),
            MatchPairItem("u69_s1_p1_m3_4", "效率", "xiàolǜ", "efisiensi")
        )
    ),

    Exercise(
        id = "u69_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus / memproses",
        sentenceWithBlank = "办理 (________)",
        targetHanzi = "办理",
        targetPinyin = "bànlǐ",
        correctAnswer = "banli",
        keyboardKeys = listOf("b", "a", "n", "l", "i", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "办理"
    ),

    Exercise(
        id = "u69_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rekan ini mengurus pekerjaan dengan teliti, cepat, dan terpercaya.",
        targetHanzi = "这位 同事 办事 非常 细心 又 有 效率",
        targetPinyin = "Zhèwèi tóngshì bànshì fēicháng xìxīn yòu yǒu xiàolǜ",
        wordChips = listOf("这位:Zhèwèi", "同事:tóngshì", "办事:bànshì", "非常:fēicháng", "细心:xìxīn", "又:yòu", "有:yǒu", "效率:xiàolǜ"),
        correctAnswer = "这位,同事,办事,非常,细心,又,有,效率",
        illustrationRes = 0,
        audioToSpeak = "这位同事办事非常细心又有效率。"
    ),

    Exercise(
        id = "u69_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 带上 护照 去 前台 办理 入住 手续 。",
        targetPinyin = "Qǐng dàishàng hùzhào qù qiántái bànlǐ rùzhù shǒuxù .",
        targetTranslation = "Silakan bawa paspor ke loket depan untuk memproses check-in.",
        correctAnswer = "Qǐng dàishàng hùzhào qù qiántái bànlǐ rùzhù shǒuxù .\n请 带上 护照 去 前台 办理 入住 手续 。",
        options = listOf(
            "Qǐng dàishàng hùzhào qù qiántái bànlǐ rùzhù shǒuxù .\n请 带上 护照 去 前台 办理 入住 手续 。",
            "Qǐng dàishàng yǔsǎn qù gōngyuán xīnshǎng yǔhòu fēngjǐng .\n请 带上 雨伞 去 公园 欣赏 雨后 风景 。",
            "Qǐng dàishàng cídiǎn qù jiàoshì yùxí míngtiān kèwén .\n请 带上 词典 去 教室 预习 明天 课文 。"
        ),
        audioToSpeak = "请带上护照去前台办理入住手续。"
    ),

    Exercise(
        id = "u69_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办事",
        targetPinyin = "bànshì",
        targetTranslation = "mengurus pekerjaan",
        correctAnswer = "mengurus pekerjaan",
        audioToSpeak = "办事",
        pictureOptions = listOf(
            PictureOption("u69_s1_p1_opt7_1", "mengurus pekerjaan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u69_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u69_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u69_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus pekerjaan",
        sentenceWithBlank = "办事 (________)",
        targetHanzi = "办事",
        targetPinyin = "bànshì",
        correctAnswer = "banshi",
        keyboardKeys = listOf("b", "a", "n", "s", "h", "i", "e", "o", "u", "d", "g", "j"),
        audioToSpeak = "办事"
    ),

    Exercise(
        id = "u69_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia selalu mengurus urusan sesuai aturan sehingga semua tenang.",
        targetHanzi = "她 办事 总是 按 规定 来 让 大家 放心",
        targetPinyin = "Tā bànshì zǒngshì àn guīdìng lái ràng dàjiā fàngxīn",
        wordChips = listOf("她:Tā", "办事:bànshì", "总是:zǒngshì", "按:àn", "规定:guīdìng", "来:lái", "让:ràng", "大家:dàjiā", "放心:fàngxīn"),
        correctAnswer = "她,办事,总是,按,规定,来,让,大家,放心",
        audioToSpeak = "她办事总是按规定来，让大家放心。"
    ),

    Exercise(
        id = "u69_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s1_p1_m10_1", "办理", "bànlǐ", "mengurus / memproses"),
            MatchPairItem("u69_s1_p1_m10_2", "办事", "bànshì", "mengurus pekerjaan"),
            MatchPairItem("u69_s1_p1_m10_3", "细心", "xìxīn", "teliti"),
            MatchPairItem("u69_s1_p1_m10_4", "放心", "fàngxīn", "tenang / lega")
        )
    )
)

val bab69Stage1Part2Exercises = listOf(
    Exercise(
        id = "u69_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标准",
        targetPinyin = "biāozhǔn",
        targetTranslation = "standar / baku",
        correctAnswer = "standar / baku",
        audioToSpeak = "标准",
        pictureOptions = listOf(
            PictureOption("u69_s1_p2_opt1_1", "standar / baku", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u69_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u69_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u69_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u69_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kualitas produk kami telah mencapai standar mutu internasional.",
        targetHanzi = "我们 的 产品 质量 已经 达到 国际 标准",
        targetPinyin = "Wǒmen de chǎnpǐn zhìliàng yǐjīng dádào guójì biāozhǔn",
        wordChips = listOf("我们:Wǒmen", "的:de", "产品:chǎnpǐn", "质量:zhìliàng", "已经:yǐjīng", "达到:dádào", "国际:guójì", "标准:biāozhǔn"),
        correctAnswer = "我们,的,产品,质量,已经,达到,国际,标准",
        audioToSpeak = "我们的产品质量已经达到国际标准。"
    ),

    Exercise(
        id = "u69_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s1_p2_m3_1", "标准", "biāozhǔn", "standar / baku"),
            MatchPairItem("u69_s1_p2_m3_2", "步", "bù", "langkah / tahap"),
            MatchPairItem("u69_s1_p2_m3_3", "国际", "guójì", "internasional"),
            MatchPairItem("u69_s1_p2_m3_4", "关键", "guānjiàn", "kunci / krusial")
        )
    ),

    Exercise(
        id = "u69_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "standar / baku",
        sentenceWithBlank = "标准 (________)",
        targetHanzi = "标准",
        targetPinyin = "biāozhǔn",
        correctAnswer = "biaozhun",
        keyboardKeys = listOf("b", "i", "a", "o", "z", "h", "u", "n", "e", "d", "g", "j"),
        audioToSpeak = "标准"
    ),

    Exercise(
        id = "u69_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menentukan target yang jelas adalah langkah pertama menuju sukses.",
        targetHanzi = "确定 清晰 的 目标 是 迈向 成功 的 第一 步",
        targetPinyin = "Quèdìng qīngxī de mùbiāo shì màixiàng chénggōng de dì-yī bù",
        wordChips = listOf("确定:Quèdìng", "清晰:qīngxī", "的:de", "目标:mùbiāo", "是:shì", "迈向:màixiàng", "成功:chénggōng", "的:de", "第一:dì-yī", "步:bù"),
        correctAnswer = "确定,清晰,的,目标,是,迈向,成功,的,第一,步",
        illustrationRes = 0,
        audioToSpeak = "确定清晰的目标是迈向成功的第一步。"
    ),

    Exercise(
        id = "u69_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下 一 步 我们 将 推出 全新 客户 服务 。",
        targetPinyin = "Xià yī bù wǒmen jiāng tuīchū quánxīn kèhù fúwù .",
        targetTranslation = "Langkah berikutnya kami akan meluncurkan layanan pelanggan baru.",
        correctAnswer = "Xià yī bù wǒmen jiāng tuīchū quánxīn kèhù fúwù .\n下 一 步 我们 将 推出 全新 客户 服务 。",
        options = listOf(
            "Xià yī bù wǒmen jiāng tuīchū quánxīn kèhù fúwù .\n下 一 步 我们 将 推出 全新 客户 服务 。",
            "Shàng yī zhōu wǒmen gāng cānguān zhùmíng lìshǐ jiànzhù .\n上 一 周 我们 刚 参观 著名 历史 建筑 。",
            "Zhè yī wǎn wǒmen xiǎng pǐncháng dāngdì tèsè měishí .\n这 一 晚 我们 想 品尝 当地 特色 美食 。"
        ),
        audioToSpeak = "下一步我们将推出全新客户服务。"
    ),

    Exercise(
        id = "u69_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步",
        targetPinyin = "bù",
        targetTranslation = "langkah / tahap",
        correctAnswer = "langkah / tahap",
        audioToSpeak = "步",
        pictureOptions = listOf(
            PictureOption("u69_s1_p2_opt7_1", "langkah / tahap", "", R.drawable.art_sport_running, true),
            PictureOption("u69_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u69_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u69_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u69_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langkah / tahap",
        sentenceWithBlank = "步 (________)",
        targetHanzi = "步",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "步"
    ),

    Exercise(
        id = "u69_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan menetapkan standar evaluasi kinerja yang adil dan transparan.",
        targetHanzi = "公司 制定 了 公平 透明 的 考核 标准",
        targetPinyin = "Gōngsī zhìdìng le gōngpíng tòumíng de kǎohé biāozhǔn",
        wordChips = listOf("公司:Gōngsī", "制定:zhìdìng", "了:le", "公平:gōngpíng", "透明:tòumíng", "的:de", "考核:kǎohé", "标准:biāozhǔn"),
        correctAnswer = "公司,制定,了,公平,透明,的,考核,标准",
        audioToSpeak = "公司制定了公平透明的考核标准。"
    ),

    Exercise(
        id = "u69_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s1_p2_m10_1", "办理", "bànlǐ", "mengurus"),
            MatchPairItem("u69_s1_p2_m10_2", "办事", "bànshì", "mengurus pekerjaan"),
            MatchPairItem("u69_s1_p2_m10_3", "标准", "biāozhǔn", "standar / baku"),
            MatchPairItem("u69_s1_p2_m10_4", "步", "bù", "langkah / tahap")
        )
    )
)
