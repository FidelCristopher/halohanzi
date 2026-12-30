package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab224Stage1Part1Exercises = listOf(
    Exercise(
        id = "u224_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "提前做好预警能减少自然灾害的损失",
        targetPinyin = "Tíqián zuòhǎo yùjǐng néng jiǎnshǎo zìrán zāihài de sǔnshī",
        targetTranslation = "Peringatan dini yang baik bisa mengurangi kerugian bencana alam.",
        dialogueSpeakerText = "灾难面前大家守望相助令人感动",
        dialogueSpeakerPinyin = "Zāinàn miànqián dàjiā shǒuwàngxiāngzhù lìngrén gǎndòng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("做好:zuòhǎo", "提前:Tíqián", "能:néng", "的:de", "自然:zìrán", "损失:sǔnshī", "减少:jiǎnshǎo", "预警:yùjǐng", "灾害:zāihài"),
        correctAnswer = "提前,做好,预警,能,减少,自然,灾害,的,损失",
        audioToSpeak = "提前做好预警能减少自然灾害的损失"
    ),
    Exercise(
        id = "u224_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "灾难面前大家守望相助令人感动",
        targetPinyin = "Zāinàn miànqián dàjiā shǒuwàngxiāngzhù lìngrén gǎndòng",
        targetTranslation = "Di hadapan bencana semua saling menjaga sungguh mengharukan.",
        dialogueSpeakerText = "提前做好预警能减少自然灾害的损失",
        dialogueSpeakerPinyin = "Tíqián zuòhǎo yùjǐng néng jiǎnshǎo zìrán zāihài de sǔnshī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("守望相助:shǒuwàngxiāngzhù", "大家:dàjiā", "灾难:Zāinàn", "感动:gǎndòng", "面前:miànqián", "令人:lìngrén"),
        correctAnswer = "灾难,面前,大家,守望相助,令人,感动",
        audioToSpeak = "灾难面前大家守望相助令人感动"
    ),
    Exercise(
        id = "u224_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "提前做好预警能减少自然灾害的损失",
        targetPinyin = "Tíqián zuòhǎo yùjǐng néng jiǎnshǎo zìrán zāihài de sǔnshī",
        targetTranslation = "Peringatan dini yang baik bisa mengurangi kerugian bencana alam.",
        sentenceWithBlank = "____ 做好 预警 能 减少 自然 灾害 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("提前:Tíqián", "损失:sǔnshī", "做好:zuòhǎo", "能:néng"),
        correctAnswer = "提前,损失",
        audioToSpeak = "提前做好预警能减少自然灾害的损失"
    ),
    Exercise(
        id = "u224_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "灾难面前大家守望相助令人感动",
        targetPinyin = "Zāinàn miànqián dàjiā shǒuwàngxiāngzhù lìngrén gǎndòng",
        targetTranslation = "Di hadapan bencana semua saling menjaga sungguh mengharukan.",
        sentenceWithBlank = "____ 面前 大家 守望相助 令人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("灾难:Zāinàn", "感动:gǎndòng", "守望相助:shǒuwàngxiāngzhù", "大家:dàjiā"),
        correctAnswer = "灾难,感动",
        audioToSpeak = "灾难面前大家守望相助令人感动"
    ),
    Exercise(
        id = "u224_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灾害",
        targetPinyin = "zāihài",
        targetTranslation = "bencana alam",
        correctAnswer = "bencana alam",
        audioToSpeak = "灾害",
        pictureOptions = listOf(
            PictureOption("u224_s1_p1_opt1_1", "bencana alam", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u224_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u224_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u224_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灾难",
        targetPinyin = "zāinàn",
        targetTranslation = "malapetaka / bencana besar",
        correctAnswer = "malapetaka / bencana besar",
        audioToSpeak = "灾难",
        pictureOptions = listOf(
            PictureOption("u224_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u224_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u224_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u224_s1_p1_opt2_1", "malapetaka / bencana besar", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u224_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灾区",
        targetPinyin = "zāiqū",
        targetTranslation = "daerah bencana",
        correctAnswer = "daerah bencana",
        audioToSpeak = "灾区",
        pictureOptions = listOf(
            PictureOption("u224_s1_p1_q3_pc1_opt2", "daerah bencana", "", R.drawable.art_tour_travel, true),
            PictureOption("u224_s1_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u224_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u224_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u224_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s1_p1_m3_1", "灾害", "zāihài", "bencana alam"),
            MatchPairItem("u224_s1_p1_m3_2", "灾难", "zāinàn", "malapetaka / bencana besar"),
            MatchPairItem("u224_s1_p1_m3_3", "灾区", "zāiqū", "daerah bencana")
        )
    ),

    Exercise(
        id = "u224_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bencana alam",
        sentenceWithBlank = "灾害 (________)",
        targetHanzi = "灾害",
        targetPinyin = "zāihài",
        correctAnswer = "zaihai",
        keyboardKeys = listOf("z", "a", "i", "h", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "灾害"
    ),

    Exercise(
        id = "u224_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malapetaka / bencana besar",
        sentenceWithBlank = "灾难 (________)",
        targetHanzi = "灾难",
        targetPinyin = "zāinàn",
        correctAnswer = "zainan",
        keyboardKeys = listOf("z", "a", "i", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "灾难"
    ),

    Exercise(
        id = "u224_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "提前 做好 预警 能 减少 自然 灾害 的 损失",
        targetPinyin = "Tíqián zuòhǎo yùjǐng néng jiǎnshǎo zìrán zāihài de sǔnshī",
        targetTranslation = "Peringatan dini yang baik bisa mengurangi kerugian bencana alam.",
        correctAnswer = "Peringatan dini yang baik bisa mengurangi kerugian bencana alam.",
        audioToSpeak = "提前做好预警能减少自然灾害的损失",
        options = listOf(
            "Peringatan dini yang baik bisa mengurangi kerugian bencana alam.",
            "Hujan deras berhari-hari membuat air sungai naik dan memicu banjir.",
            "Musim dingin kering, di rumah harus jaga keamanan listrik cegah kebakaran.",
            "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air."
        )
    ),

    Exercise(
        id = "u224_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "灾难 面前 大家 守望相助 令人 感动",
        targetPinyin = "Zāinàn miànqián dàjiā shǒuwàngxiāngzhù lìngrén gǎndòng",
        targetTranslation = "Di hadapan bencana semua saling menjaga sungguh mengharukan.",
        correctAnswer = "Di hadapan bencana semua saling menjaga sungguh mengharukan.",
        illustrationRes = 0,
        audioToSpeak = "灾难面前大家守望相助令人感动",
        options = listOf(
            "Di hadapan bencana semua saling menjaga sungguh mengharukan.",
            "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air.",
            "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
            "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama."
        )
    ),

    Exercise(
        id = "u224_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peringatan dini yang baik bisa mengurangi kerugian bencana alam.",
        targetHanzi = "提前 做好 预警 能 减少 自然 灾害 的 损失",
        targetPinyin = "Tíqián zuòhǎo yùjǐng néng jiǎnshǎo zìrán zāihài de sǔnshī",
        wordChips = listOf("做好:zuòhǎo", "提前:Tíqián", "能:néng", "的:de", "自然:zìrán", "损失:sǔnshī", "减少:jiǎnshǎo", "预警:yùjǐng", "灾害:zāihài"),
        correctAnswer = "提前,做好,预警,能,减少,自然,灾害,的,损失",
        illustrationRes = 0,
        audioToSpeak = "提前做好预警能减少自然灾害的损失"
    ),

    Exercise(
        id = "u224_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di hadapan bencana semua saling menjaga sungguh mengharukan.",
        targetHanzi = "灾难 面前 大家 守望相助 令人 感动",
        targetPinyin = "Zāinàn miànqián dàjiā shǒuwàngxiāngzhù lìngrén gǎndòng",
        wordChips = listOf("守望相助:shǒuwàngxiāngzhù", "大家:dàjiā", "灾难:Zāinàn", "感动:gǎndòng", "面前:miànqián", "令人:lìngrén"),
        correctAnswer = "灾难,面前,大家,守望相助,令人,感动",
        audioToSpeak = "灾难面前大家守望相助令人感动"
    )
)

val bab224Stage1Part2Exercises = listOf(
    Exercise(
        id = "u224_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灾难",
        targetPinyin = "zāinàn",
        targetTranslation = "malapetaka / bencana besar",
        correctAnswer = "malapetaka / bencana besar",
        audioToSpeak = "灾难",
        pictureOptions = listOf(
            PictureOption("u224_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u224_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u224_s1_p2_opt1_1", "malapetaka / bencana besar", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u224_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灾区",
        targetPinyin = "zāiqū",
        targetTranslation = "daerah bencana",
        correctAnswer = "daerah bencana",
        audioToSpeak = "灾区",
        pictureOptions = listOf(
            PictureOption("u224_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u224_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u224_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u224_s1_p2_opt2_1", "daerah bencana", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u224_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灾害",
        targetPinyin = "zāihài",
        targetTranslation = "bencana alam",
        correctAnswer = "bencana alam",
        audioToSpeak = "灾害",
        pictureOptions = listOf(
            PictureOption("u224_s1_p2_q3_pc1_opt3", "bencana alam", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s1_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u224_s1_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u224_s1_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u224_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s1_p2_m3_1", "灾害", "zāihài", "bencana alam"),
            MatchPairItem("u224_s1_p2_m3_2", "灾难", "zāinàn", "malapetaka / bencana besar"),
            MatchPairItem("u224_s1_p2_m3_3", "灾区", "zāiqū", "daerah bencana")
        )
    ),

    Exercise(
        id = "u224_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malapetaka / bencana besar",
        sentenceWithBlank = "灾难 (________)",
        targetHanzi = "灾难",
        targetPinyin = "zāinàn",
        correctAnswer = "zainan",
        keyboardKeys = listOf("z", "a", "i", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "灾难"
    ),

    Exercise(
        id = "u224_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah bencana",
        sentenceWithBlank = "灾区 (________)",
        targetHanzi = "灾区",
        targetPinyin = "zāiqū",
        correctAnswer = "zaiqu",
        keyboardKeys = listOf("z", "a", "i", "q", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "灾区"
    ),

    Exercise(
        id = "u224_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大批 救灾 物资 已经 连夜 运往 灾区",
        targetPinyin = "Dàpī jiùzāi wùzī yǐjīng liányè yùnwǎng zāiqū",
        targetTranslation = "Bantuan logistik dalam jumlah besar sudah dikirim semalaman ke daerah bencana.",
        correctAnswer = "Bantuan logistik dalam jumlah besar sudah dikirim semalaman ke daerah bencana.",
        audioToSpeak = "大批救灾物资已经连夜运往灾区",
        options = listOf(
            "Bantuan logistik dalam jumlah besar sudah dikirim semalaman ke daerah bencana.",
            "Musim dingin kering, di rumah harus jaga keamanan listrik cegah kebakaran.",
            "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air.",
            "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri."
        )
    ),

    Exercise(
        id = "u224_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 时刻 牵挂 着 灾区 人民 的 生活",
        targetPinyin = "Wǒmen shíkè qiānguà zhe zāiqū rénmín de shēnghuó",
        targetTranslation = "Kami selalu memikirkan kehidupan warga di daerah bencana.",
        correctAnswer = "Kami selalu memikirkan kehidupan warga di daerah bencana.",
        illustrationRes = 0,
        audioToSpeak = "我们时刻牵挂着灾区人民的生活",
        options = listOf(
            "Kami selalu memikirkan kehidupan warga di daerah bencana.",
            "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
            "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
            "Seluruh negeri segera menggelar aksi tanggap darurat bencana."
        )
    ),

    Exercise(
        id = "u224_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bantuan logistik dalam jumlah besar sudah dikirim semalaman ke daerah bencana.",
        targetHanzi = "大批 救灾 物资 已经 连夜 运往 灾区",
        targetPinyin = "Dàpī jiùzāi wùzī yǐjīng liányè yùnwǎng zāiqū",
        wordChips = listOf("大批:Dàpī", "已经:yǐjīng", "连夜:liányè", "灾区:zāiqū", "物资:wùzī", "运往:yùnwǎng", "救灾:jiùzāi"),
        correctAnswer = "大批,救灾,物资,已经,连夜,运往,灾区",
        illustrationRes = 0,
        audioToSpeak = "大批救灾物资已经连夜运往灾区"
    ),

    Exercise(
        id = "u224_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami selalu memikirkan kehidupan warga di daerah bencana.",
        targetHanzi = "我们 时刻 牵挂 着 灾区 人民 的 生活",
        targetPinyin = "Wǒmen shíkè qiānguà zhe zāiqū rénmín de shēnghuó",
        wordChips = listOf("着:zhe", "时刻:shíkè", "灾区:zāiqū", "人民:rénmín", "的:de", "生活:shēnghuó", "牵挂:qiānguà", "我们:Wǒmen"),
        correctAnswer = "我们,时刻,牵挂,着,灾区,人民,的,生活",
        audioToSpeak = "我们时刻牵挂着灾区人民的生活"
    )
)
