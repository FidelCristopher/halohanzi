package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab193Stage3Part1Exercises = listOf(
    Exercise(
        id = "u193_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清晨的公园空气特别新鲜",
        targetPinyin = "Qīngchén de gōngyuán kōngqì tèbié xīnxiān",
        targetTranslation = "Udara taman di pagi hari sangat segar.",
        dialogueSpeakerText = "生病期间饮食要尽量清淡",
        dialogueSpeakerPinyin = "Shēngbìng qījiān yǐnshí yào jǐnliàng qīngdàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("清晨:Qīngchén", "空气:kōngqì", "新鲜:xīnxiān", "公园:gōngyuán", "的:de", "特别:tèbié"),
        correctAnswer = "清晨,的,公园,空气,特别,新鲜",
        audioToSpeak = "清晨的公园空气特别新鲜"
    ),
    Exercise(
        id = "u193_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "生病期间饮食要尽量清淡",
        targetPinyin = "Shēngbìng qījiān yǐnshí yào jǐnliàng qīngdàn",
        targetTranslation = "Selama sakit pola makan sebaiknya seringan mungkin.",
        dialogueSpeakerText = "清晨的公园空气特别新鲜",
        dialogueSpeakerPinyin = "Qīngchén de gōngyuán kōngqì tèbié xīnxiān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("期间:qījiān", "尽量:jǐnliàng", "要:yào", "饮食:yǐnshí", "生病:Shēngbìng", "清淡:qīngdàn"),
        correctAnswer = "生病,期间,饮食,要,尽量,清淡",
        audioToSpeak = "生病期间饮食要尽量清淡"
    ),
    Exercise(
        id = "u193_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清晨的公园空气特别新鲜",
        targetPinyin = "Qīngchén de gōngyuán kōngqì tèbié xīnxiān",
        targetTranslation = "Udara taman di pagi hari sangat segar.",
        sentenceWithBlank = "____ 的 公园 空气 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清晨:Qīngchén", "新鲜:xīnxiān", "空气:kōngqì", "公园:gōngyuán"),
        correctAnswer = "清晨,新鲜",
        audioToSpeak = "清晨的公园空气特别新鲜"
    ),
    Exercise(
        id = "u193_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "生病期间饮食要尽量清淡",
        targetPinyin = "Shēngbìng qījiān yǐnshí yào jǐnliàng qīngdàn",
        targetTranslation = "Selama sakit pola makan sebaiknya seringan mungkin.",
        sentenceWithBlank = "____ 期间 饮食 要 尽量 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("生病:Shēngbìng", "清淡:qīngdàn", "期间:qījiān", "尽量:jǐnliàng"),
        correctAnswer = "生病,清淡",
        audioToSpeak = "生病期间饮食要尽量清淡"
    ),
    Exercise(
        id = "u193_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清晨",
        targetPinyin = "qīngchén",
        targetTranslation = "pagi buta / dini hari",
        correctAnswer = "pagi buta / dini hari",
        audioToSpeak = "清晨",
        pictureOptions = listOf(
            PictureOption("u193_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u193_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u193_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u193_s3_p1_opt1_1", "pagi buta / dini hari", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u193_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清淡",
        targetPinyin = "qīngdàn",
        targetTranslation = "ringan / tidak berminyak",
        correctAnswer = "ringan / tidak berminyak",
        audioToSpeak = "清淡",
        pictureOptions = listOf(
            PictureOption("u193_s3_p1_opt2_1", "ringan / tidak berminyak", "", R.drawable.art_action_eat, true),
            PictureOption("u193_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u193_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u193_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u193_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清醒",
        targetPinyin = "qīngxǐng",
        targetTranslation = "sadar / jernih pikiran",
        correctAnswer = "sadar / jernih pikiran",
        audioToSpeak = "清醒",
        pictureOptions = listOf(
            PictureOption("u193_s3_p1_q3_pc1_opt2", "sadar / jernih pikiran", "", R.drawable.art_clean_bath, true),
            PictureOption("u193_s3_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u193_s3_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u193_s3_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u193_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s3_p1_m3_1", "清晨", "qīngchén", "pagi buta / dini hari"),
            MatchPairItem("u193_s3_p1_m3_2", "清淡", "qīngdàn", "ringan / tidak berminyak"),
            MatchPairItem("u193_s3_p1_m3_3", "清醒", "qīngxǐng", "sadar / jernih pikiran")
        )
    ),

    Exercise(
        id = "u193_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi buta / dini hari",
        sentenceWithBlank = "清晨 (________)",
        targetHanzi = "清晨",
        targetPinyin = "qīngchén",
        correctAnswer = "qingchen",
        keyboardKeys = listOf("q", "i", "n", "g", "c", "h", "e", "a", "o", "u", "s", "t"),
        audioToSpeak = "清晨"
    ),

    Exercise(
        id = "u193_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ringan / tidak berminyak",
        sentenceWithBlank = "清淡 (________)",
        targetHanzi = "清淡",
        targetPinyin = "qīngdàn",
        correctAnswer = "qingdan",
        keyboardKeys = listOf("q", "i", "n", "g", "d", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "清淡"
    ),

    Exercise(
        id = "u193_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 的 公园 空气 特别 新鲜",
        targetPinyin = "Qīngchén de gōngyuán kōngqì tèbié xīnxiān",
        targetTranslation = "Udara taman di pagi hari sangat segar.",
        correctAnswer = "Udara taman di pagi hari sangat segar.",
        audioToSpeak = "清晨的公园空气特别新鲜",
        options = listOf(
            "Udara taman di pagi hari sangat segar.",
            "Malam ini ayo kita makan prasmanan seafood.",
            "Selama sakit pola makan sebaiknya seringan mungkin.",
            "Minum secangkir kopi membuat pikiranku jauh lebih jernih."
        )
    ),

    Exercise(
        id = "u193_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "生病 期间 饮食 要 尽量 清淡",
        targetPinyin = "Shēngbìng qījiān yǐnshí yào jǐnliàng qīngdàn",
        targetTranslation = "Selama sakit pola makan sebaiknya seringan mungkin.",
        correctAnswer = "Selama sakit pola makan sebaiknya seringan mungkin.",
        illustrationRes = 0,
        audioToSpeak = "生病期间饮食要尽量清淡",
        options = listOf(
            "Selama sakit pola makan sebaiknya seringan mungkin.",
            "Mendengar kabar ini hati semua orang terasa berat.",
            "Tolong jaga baik-baik barang berharga Anda.",
            "Fokus kerja perusahaan tahun ini adalah riset produk."
        )
    ),

    Exercise(
        id = "u193_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Udara taman di pagi hari sangat segar.",
        targetHanzi = "清晨 的 公园 空气 特别 新鲜",
        targetPinyin = "Qīngchén de gōngyuán kōngqì tèbié xīnxiān",
        wordChips = listOf("清晨:Qīngchén", "空气:kōngqì", "新鲜:xīnxiān", "公园:gōngyuán", "的:de", "特别:tèbié"),
        correctAnswer = "清晨,的,公园,空气,特别,新鲜",
        illustrationRes = 0,
        audioToSpeak = "清晨的公园空气特别新鲜"
    ),

    Exercise(
        id = "u193_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama sakit pola makan sebaiknya seringan mungkin.",
        targetHanzi = "生病 期间 饮食 要 尽量 清淡",
        targetPinyin = "Shēngbìng qījiān yǐnshí yào jǐnliàng qīngdàn",
        wordChips = listOf("期间:qījiān", "尽量:jǐnliàng", "要:yào", "饮食:yǐnshí", "生病:Shēngbìng", "清淡:qīngdàn"),
        correctAnswer = "生病,期间,饮食,要,尽量,清淡",
        audioToSpeak = "生病期间饮食要尽量清淡"
    )
)

val bab193Stage3Part2Exercises = listOf(
    Exercise(
        id = "u193_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清淡",
        targetPinyin = "qīngdàn",
        targetTranslation = "ringan / tidak berminyak",
        correctAnswer = "ringan / tidak berminyak",
        audioToSpeak = "清淡",
        pictureOptions = listOf(
            PictureOption("u193_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u193_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u193_s3_p2_opt1_1", "ringan / tidak berminyak", "", R.drawable.art_action_eat, true),
            PictureOption("u193_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u193_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清醒",
        targetPinyin = "qīngxǐng",
        targetTranslation = "sadar / jernih pikiran",
        correctAnswer = "sadar / jernih pikiran",
        audioToSpeak = "清醒",
        pictureOptions = listOf(
            PictureOption("u193_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u193_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u193_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u193_s3_p2_opt2_1", "sadar / jernih pikiran", "", R.drawable.art_clean_bath, true)
        )
    ),

    Exercise(
        id = "u193_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清晨",
        targetPinyin = "qīngchén",
        targetTranslation = "pagi buta / dini hari",
        correctAnswer = "pagi buta / dini hari",
        audioToSpeak = "清晨",
        pictureOptions = listOf(
            PictureOption("u193_s3_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u193_s3_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u193_s3_p2_q3_pc1_opt3", "pagi buta / dini hari", "", R.drawable.art_time_clock, true),
            PictureOption("u193_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u193_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s3_p2_m3_1", "清晨", "qīngchén", "pagi buta / dini hari"),
            MatchPairItem("u193_s3_p2_m3_2", "清淡", "qīngdàn", "ringan / tidak berminyak"),
            MatchPairItem("u193_s3_p2_m3_3", "清醒", "qīngxǐng", "sadar / jernih pikiran")
        )
    ),

    Exercise(
        id = "u193_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ringan / tidak berminyak",
        sentenceWithBlank = "清淡 (________)",
        targetHanzi = "清淡",
        targetPinyin = "qīngdàn",
        correctAnswer = "qingdan",
        keyboardKeys = listOf("q", "i", "n", "g", "d", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "清淡"
    ),

    Exercise(
        id = "u193_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sadar / jernih pikiran",
        sentenceWithBlank = "清醒 (________)",
        targetHanzi = "清醒",
        targetPinyin = "qīngxǐng",
        correctAnswer = "qingxing",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "清醒"
    ),

    Exercise(
        id = "u193_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝 一 杯 咖啡 让 我 头脑 清醒 多 了",
        targetPinyin = "Hē yì bēi kāfēi ràng wǒ tóunǎo qīngxǐng duō le",
        targetTranslation = "Minum secangkir kopi membuat pikiranku jauh lebih jernih.",
        correctAnswer = "Minum secangkir kopi membuat pikiranku jauh lebih jernih.",
        audioToSpeak = "喝一杯咖啡让我头脑清醒多了",
        options = listOf(
            "Minum secangkir kopi membuat pikiranku jauh lebih jernih.",
            "Udara taman di pagi hari sangat segar.",
            "Selama sakit pola makan sebaiknya seringan mungkin.",
            "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun."
        )
    ),

    Exercise(
        id = "u193_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "清晨 跑步 是 他 坚持 了 十 年 的 习惯",
        targetPinyin = "Qīngchén pǎobù shì tā jiānchí le shí nián de xíguàn",
        targetTranslation = "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun.",
        correctAnswer = "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun.",
        illustrationRes = 0,
        audioToSpeak = "清晨跑步是他坚持了十年的习惯",
        options = listOf(
            "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun.",
            "Tolong jaga baik-baik barang berharga Anda.",
            "Fokus kerja perusahaan tahun ini adalah riset produk.",
            "Saat bermain ski harus jaga pusat keseimbangan tubuh."
        )
    ),

    Exercise(
        id = "u193_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minum secangkir kopi membuat pikiranku jauh lebih jernih.",
        targetHanzi = "喝 一 杯 咖啡 让 我 头脑 清醒 多 了",
        targetPinyin = "Hē yì bēi kāfēi ràng wǒ tóunǎo qīngxǐng duō le",
        wordChips = listOf("一:yì", "杯:bēi", "喝:Hē", "头脑:tóunǎo", "多:duō", "让:ràng", "咖啡:kāfēi", "清醒:qīngxǐng", "了:le", "我:wǒ"),
        correctAnswer = "喝,一,杯,咖啡,让,我,头脑,清醒,多,了",
        illustrationRes = 0,
        audioToSpeak = "喝一杯咖啡让我头脑清醒多了"
    ),

    Exercise(
        id = "u193_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun.",
        targetHanzi = "清晨 跑步 是 他 坚持 了 十 年 的 习惯",
        targetPinyin = "Qīngchén pǎobù shì tā jiānchí le shí nián de xíguàn",
        wordChips = listOf("年:nián", "习惯:xíguàn", "他:tā", "跑步:pǎobù", "是:shì", "的:de", "了:le", "清晨:Qīngchén", "坚持:jiānchí", "十:shí"),
        correctAnswer = "清晨,跑步,是,他,坚持,了,十,年,的,习惯",
        audioToSpeak = "清晨跑步是他坚持了十年的习惯"
    )
)
