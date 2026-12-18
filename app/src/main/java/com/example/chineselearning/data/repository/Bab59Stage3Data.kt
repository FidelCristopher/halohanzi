package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage3Part1Exercises = listOf(
    Exercise(
        id = "u59_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耐心",
        targetPinyin = "nàixīn",
        targetTranslation = "sabar",
        correctAnswer = "sabar",
        audioToSpeak = "耐心",
        pictureOptions = listOf(
            PictureOption("u59_s3_p1_opt1_1", "sabar", "", R.drawable.art_person_guru, true),
            PictureOption("u59_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u59_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u59_s3_p1_opt1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u59_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru dengan sabar menjelaskan tata bahasa sulit itu berulang kali.",
        targetHanzi = "老师 耐心 地 讲解 了 这道 语法 题",
        targetPinyin = "Lǎoshī nàixīn de jiǎngjiě le zhèdào yǔfǎ tí",
        wordChips = listOf("老师:Lǎoshī", "耐心:nàixīn", "地:de", "讲解:jiǎngjiě", "了:le", "这道:zhèdào", "语法:yǔfǎ", "题:tí"),
        correctAnswer = "老师,耐心,地,讲解,了,这道,语法,题",
        audioToSpeak = "老师耐心地讲解了这道语法题。"
    ),

    Exercise(
        id = "u59_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s3_p1_m3_1", "耐心", "nàixīn", "sabar / kesabaran"),
            MatchPairItem("u59_s3_p1_m3_2", "脾气", "píqi", "temperamen / watak"),
            MatchPairItem("u59_s3_p1_m3_3", "温和", "wēnhé", "lembut ramah"),
            MatchPairItem("u59_s3_p1_m3_4", "讲解", "jiǎngjiě", "menjelaskan")
        )
    ),

    Exercise(
        id = "u59_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sabar / kesabaran",
        sentenceWithBlank = "耐心 (________)",
        targetHanzi = "耐心",
        targetPinyin = "nàixīn",
        correctAnswer = "naixin",
        keyboardKeys = listOf("n", "a", "i", "x", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "耐心"
    ),

    Exercise(
        id = "u59_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wataknya sangat lembut dan hampir tidak pernah marah kepada orang lain.",
        targetHanzi = "他的 脾气 很 温和 很少 对 人 生气",
        targetPinyin = "Tāde píqi hěn wēnhé hěnshǎo duì rén shēngqì",
        wordChips = listOf("他的:Tāde", "脾气:píqi", "很:hěn", "温和:wēnhé", "很少:hěnshǎo", "对:duì", "人:rén", "生气:shēngqì"),
        correctAnswer = "他的,脾气,很,温和,很少,对,人,生气",
        illustrationRes = 0,
        audioToSpeak = "他的脾气很温和，很少对人生气。"
    ),

    Exercise(
        id = "u59_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教育 孩子 需要 极大 的 耐心 和 爱心",
        targetPinyin = "Jiàoyù háizi xūyào jídà de nàixīn hé àixīn",
        targetTranslation = "Mendidik anak membutuhkan kesabaran dan kasih sayang yang besar.",
        correctAnswer = "Jiàoyù háizi xūyào jídà de nàixīn hé àixīn\n教育 孩子 需要 极大 的 耐心 和 爱心",
        options = listOf(
            "Jiàoyù háizi xūyào jídà de nàixīn hé àixīn\n教育 孩子 需要 极大 的 耐心 和 爱心",
            "Cānguān bówùguǎn xūyào tíqián yùyuē ménpiào shíjiān\n参观 博物馆 需要 提前 预约 门票 时间",
            "Chéngzuò fēijī xūyào ànshí dàodá jīchǎng ānjiǎn\n乘坐 飞机 需要 按时 到达 机场 安检"
        ),
        audioToSpeak = "教育孩子需要极大的耐心和爱心。"
    ),

    Exercise(
        id = "u59_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脾气",
        targetPinyin = "píqi",
        targetTranslation = "watak temperamen",
        correctAnswer = "watak temperamen",
        audioToSpeak = "脾气",
        pictureOptions = listOf(
            PictureOption("u59_s3_p1_opt7_1", "watak temperamen", "", R.drawable.art_body_face, true),
            PictureOption("u59_s3_p1_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u59_s3_p1_opt7_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u59_s3_p1_opt7_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u59_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "temperamen / watak",
        sentenceWithBlank = "脾气 (________)",
        targetHanzi = "脾气",
        targetPinyin = "píqi",
        correctAnswer = "piqi",
        keyboardKeys = listOf("p", "i", "q", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "脾气"
    ),

    Exercise(
        id = "u59_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menghadapi masalah jangan mudah meluapkan amarah.",
        targetHanzi = "遇到 问题 时 千万 不要 发 脾气",
        targetPinyin = "Yùdào wèntí shí qiānwàn búyào fā píqi",
        wordChips = listOf("遇到:Yùdào", "问题:wèntí", "时:shí", "千万:qiānwàn", "不要:búyào", "发:fā", "脾气:píqi"),
        correctAnswer = "遇到,问题,时,千万,不要,发,脾气",
        audioToSpeak = "遇到问题时千万不要发脾气。"
    ),

    Exercise(
        id = "u59_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s3_p1_m10_1", "耐心", "nàixīn", "sabar"),
            MatchPairItem("u59_s3_p1_m10_2", "脾气", "píqi", "watak temperamen"),
            MatchPairItem("u59_s3_p1_m10_3", "发脾气", "fāpíqi", "marah-marah"),
            MatchPairItem("u59_s3_p1_m10_4", "温和", "wēnhé", "lembut tenang")
        )
    )
)

val bab59Stage3Part2Exercises = listOf(
    Exercise(
        id = "u59_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实在",
        targetPinyin = "shízài",
        targetTranslation = "sungguh jujur",
        correctAnswer = "sungguh jujur",
        audioToSpeak = "实在",
        pictureOptions = listOf(
            PictureOption("u59_s3_p2_opt1_1", "sungguh jujur", "", R.drawable.art_work_gentleman, true),
            PictureOption("u59_s3_p2_opt1_2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u59_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u59_s3_p2_opt1_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u59_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan matahari terbenam hari ini sungguh terlalu indah.",
        targetHanzi = "今天 的 晚霞 实在 太 美丽 了",
        targetPinyin = "Jīntiān de wǎnxiá shízài tài měilì le",
        wordChips = listOf("今天:Jīntiān", "的:de", "晚霞:wǎnxiá", "实在:shízài", "太:tài", "美丽:měilì", "了:le"),
        correctAnswer = "今天,的,晚霞,实在,太,美丽,了",
        audioToSpeak = "今天的晚霞实在太美丽了。"
    ),

    Exercise(
        id = "u59_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s3_p2_m3_1", "实在", "shízài", "sungguh / jujur"),
            MatchPairItem("u59_s3_p2_m3_2", "熟", "shú", "matang / akrab"),
            MatchPairItem("u59_s3_p2_m3_3", "苹果", "píngguǒ", "buah apel"),
            MatchPairItem("u59_s3_p2_m3_4", "抱歉", "bàoqiàn", "mohon maaf")
        )
    ),

    Exercise(
        id = "u59_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungguh / dapat diandalkan",
        sentenceWithBlank = "实在 (________)",
        targetHanzi = "实在",
        targetPinyin = "shízài",
        correctAnswer = "shizai",
        keyboardKeys = listOf("s", "h", "i", "z", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "实在"
    ),

    Exercise(
        id = "u59_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur tiba, buah apel di kebun semuanya sudah matang.",
        targetHanzi = "秋天 到 了 果园 里 的 苹果 都 熟 了",
        targetPinyin = "Qiūtiān dào le guǒyuán lǐ de píngguǒ dōu shú le",
        wordChips = listOf("秋天:Qiūtiān", "到:dào", "了:le", "果园:guǒyuán", "里:lǐ", "的:de", "苹果:píngguǒ", "都:dōu", "熟:shú", "了:le"),
        correctAnswer = "秋天,到,了,果园,里,的,苹果,都,熟,了",
        illustrationRes = 0,
        audioToSpeak = "秋天到了，果园里的苹果都熟了。"
    ),

    Exercise(
        id = "u59_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "实在 抱歉 今天 我 迟到 了 五 分钟",
        targetPinyin = "Shízài bàoqiàn jīntiān wǒ chídào le wǔ fēnzhōng",
        targetTranslation = "Sungguh mohon maaf, hari ini saya datang terlambat lima menit.",
        correctAnswer = "Shízài bàoqiàn jīntiān wǒ chídào le wǔ fēnzhōng\n实在 抱歉 今天 我 迟到 了 五 分钟",
        options = listOf(
            "Shízài bàoqiàn jīntiān wǒ chídào le wǔ fēnzhōng\n实在 抱歉 今天 我 迟到 了 五 分钟",
            "Fēicháng gǎnxiè zuótiān nǐ jiègěi wǒ zhè běnshū\n非常 感谢 昨天 你 借给 我 这 本书",
            "Tèbié huānyíng míngtiān nín cānguān wǒmen xīn gōngsī\n特别 欢迎 明天 您 参观 我们 新 公司"
        ),
        audioToSpeak = "实在抱歉，今天我迟到了五分钟。"
    ),

    Exercise(
        id = "u59_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟",
        targetPinyin = "shú",
        targetTranslation = "matang",
        correctAnswer = "matang",
        audioToSpeak = "熟",
        pictureOptions = listOf(
            PictureOption("u59_s3_p2_opt7_1", "matang", "", R.drawable.art_action_eat, true),
            PictureOption("u59_s3_p2_opt7_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u59_s3_p2_opt7_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u59_s3_p2_opt7_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u59_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "matang / masak",
        sentenceWithBlank = "熟 (________)",
        targetHanzi = "熟",
        targetPinyin = "shú",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "熟"
    ),

    Exercise(
        id = "u59_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nasi sudah matang, ayo cepat datang makan malam.",
        targetHanzi = "米饭 已经 煮 熟 了 快来 吃饭 吧",
        targetPinyin = "Mǐfàn yǐjīng zhǔ shú le kuàilái chīfàn ba",
        wordChips = listOf("米饭:Mǐfàn", "已经:yǐjīng", "煮:zhǔ", "熟:shú", "了:le", "快来:kuàilái", "吃饭:chīfàn", "吧:ba"),
        correctAnswer = "米饭,已经,煮,熟,了,快来,吃饭,吧",
        audioToSpeak = "米饭已经煮熟了，快来吃饭吧。"
    ),

    Exercise(
        id = "u59_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s3_p2_m10_1", "耐心", "nàixīn", "sabar"),
            MatchPairItem("u59_s3_p2_m10_2", "脾气", "píqi", "temperamen"),
            MatchPairItem("u59_s3_p2_m10_3", "实在", "shízài", "sungguh"),
            MatchPairItem("u59_s3_p2_m10_4", "熟", "shú", "matang")
        )
    )
)
