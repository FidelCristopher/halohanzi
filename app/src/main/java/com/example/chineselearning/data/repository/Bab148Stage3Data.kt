package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage3Part1Exercises = listOf(
    Exercise(
        id = "u148_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事很有意义。",
        targetPinyin = "Zhèjiànshì hěn yǒu yìyì.",
        targetTranslation = "Hal ini sangat bermakna.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("意义。:yìyì.", "很:hěn", "这件事:Zhèjiànshì", "有:yǒu"),
        correctAnswer = "这件事,很,有,意义。",
        audioToSpeak = "这件事很有意义。"
    ),
    Exercise(
        id = "u148_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我最喜欢语文课。",
        targetPinyin = "Wǒ zuì xǐhuan yǔwén kè.",
        targetTranslation = "Saya paling suka pelajaran bahasa dan sastra.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "课。:kè.", "语文:yǔwén", "最:zuì"),
        correctAnswer = "我,最,喜欢,语文,课。",
        audioToSpeak = "我最喜欢语文课。"
    ),
    Exercise(
        id = "u148_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事很有意义。",
        targetPinyin = "Zhèjiànshì hěn yǒu yìyì.",
        targetTranslation = "Hal ini sangat bermakna.",
        sentenceWithBlank = "____ 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件事:Zhèjiànshì", "意义。:yìyì.", "很:hěn", "有:yǒu"),
        correctAnswer = "这件事,意义。",
        audioToSpeak = "这件事很有意义。"
    ),
    Exercise(
        id = "u148_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我最喜欢语文课。",
        targetPinyin = "Wǒ zuì xǐhuan yǔwén kè.",
        targetTranslation = "Saya paling suka pelajaran bahasa dan sastra.",
        sentenceWithBlank = "____ 最 喜欢 语文 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "课。:kè.", "喜欢:xǐhuan", "语文:yǔwén"),
        correctAnswer = "我,课。",
        audioToSpeak = "我最喜欢语文课。"
    ),
    Exercise(
        id = "u148_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意义",
        targetPinyin = "yìyì",
        targetTranslation = "Makna / arti penting",
        correctAnswer = "Makna / arti penting",
        audioToSpeak = "意义",
        pictureOptions = listOf(
            PictureOption("u148_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u148_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u148_s3_p1_opt1_1", "Makna / arti penting", "", R.drawable.art_eval_trophy, true),
            PictureOption("u148_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u148_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用法",
        targetPinyin = "yòngfǎ",
        targetTranslation = "Cara pemakaian",
        correctAnswer = "Cara pemakaian",
        audioToSpeak = "用法",
        pictureOptions = listOf(
            PictureOption("u148_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u148_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u148_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u148_s3_p1_opt2_1", "Cara pemakaian", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u148_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语文",
        targetPinyin = "yǔwén",
        targetTranslation = "Bahasa dan sastra",
        correctAnswer = "Bahasa dan sastra",
        audioToSpeak = "语文",
        pictureOptions = listOf(
            PictureOption("u148_s3_p1_q3_pc1_opt3", "Bahasa dan sastra", "", R.drawable.art_body_mouth, true),
            PictureOption("u148_s3_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s3_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u148_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s3_p1_m3_1", "意义", "yìyì", "Makna / arti penting"),
            MatchPairItem("u148_s3_p1_m3_2", "用法", "yòngfǎ", "Cara pemakaian"),
            MatchPairItem("u148_s3_p1_m3_3", "语文", "yǔwén", "Bahasa dan sastra")
        )
    ),

    Exercise(
        id = "u148_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makna / arti penting",
        sentenceWithBlank = "意义 (________)",
        targetHanzi = "意义",
        targetPinyin = "yìyì",
        correctAnswer = "yiyi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "意义"
    ),

    Exercise(
        id = "u148_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cara pemakaian",
        sentenceWithBlank = "用法 (________)",
        targetHanzi = "用法",
        targetPinyin = "yòngfǎ",
        correctAnswer = "yongfa",
        keyboardKeys = listOf("y", "o", "n", "g", "f", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "用法"
    ),

    Exercise(
        id = "u148_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件事 很 有 意义。",
        targetPinyin = "Zhèjiànshì hěn yǒu yìyì.",
        targetTranslation = "Hal ini sangat bermakna.",
        correctAnswer = "Hal ini sangat bermakna.",
        audioToSpeak = "这件事很有意义。",
        options = listOf(
            "Hal ini sangat bermakna.",
            "Saya sudah merekam ucapan ini.",
            "Saya paling suka pelajaran bahasa dan sastra.",
            "Tolong jelaskan cara pemakaian kata ini."
        )
    ),

    Exercise(
        id = "u148_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 最 喜欢 语文 课。",
        targetPinyin = "Wǒ zuì xǐhuan yǔwén kè.",
        targetTranslation = "Saya paling suka pelajaran bahasa dan sastra.",
        correctAnswer = "Saya paling suka pelajaran bahasa dan sastra.",
        illustrationRes = 0,
        audioToSpeak = "我最喜欢语文课。",
        options = listOf(
            "Saya paling suka pelajaran bahasa dan sastra.",
            "Kakek suka berlatih kaligrafi.",
            "Tolong balik ke halaman sepuluh.",
            "Ini adalah budaya khas daerah setempat."
        )
    ),

    Exercise(
        id = "u148_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hal ini sangat bermakna.",
        targetHanzi = "这件事 很 有 意义。",
        targetPinyin = "Zhèjiànshì hěn yǒu yìyì.",
        wordChips = listOf("意义。:yìyì.", "很:hěn", "这件事:Zhèjiànshì", "有:yǒu"),
        correctAnswer = "这件事,很,有,意义。",
        illustrationRes = 0,
        audioToSpeak = "这件事很有意义。"
    ),

    Exercise(
        id = "u148_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya paling suka pelajaran bahasa dan sastra.",
        targetHanzi = "我 最 喜欢 语文 课。",
        targetPinyin = "Wǒ zuì xǐhuan yǔwén kè.",
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "课。:kè.", "语文:yǔwén", "最:zuì"),
        correctAnswer = "我,最,喜欢,语文,课。",
        audioToSpeak = "我最喜欢语文课。"
    )
)

val bab148Stage3Part2Exercises = listOf(
    Exercise(
        id = "u148_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用法",
        targetPinyin = "yòngfǎ",
        targetTranslation = "Cara pemakaian",
        correctAnswer = "Cara pemakaian",
        audioToSpeak = "用法",
        pictureOptions = listOf(
            PictureOption("u148_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u148_s3_p2_opt1_1", "Cara pemakaian", "", R.drawable.art_digi_internet, true),
            PictureOption("u148_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u148_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语文",
        targetPinyin = "yǔwén",
        targetTranslation = "Bahasa dan sastra",
        correctAnswer = "Bahasa dan sastra",
        audioToSpeak = "语文",
        pictureOptions = listOf(
            PictureOption("u148_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s3_p2_opt2_1", "Bahasa dan sastra", "", R.drawable.art_body_mouth, true),
            PictureOption("u148_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u148_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意义",
        targetPinyin = "yìyì",
        targetTranslation = "Makna / arti penting",
        correctAnswer = "Makna / arti penting",
        audioToSpeak = "意义",
        pictureOptions = listOf(
            PictureOption("u148_s3_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u148_s3_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u148_s3_p2_q3_pc1_opt1", "Makna / arti penting", "", R.drawable.art_eval_trophy, true),
            PictureOption("u148_s3_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u148_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s3_p2_m3_1", "意义", "yìyì", "Makna / arti penting"),
            MatchPairItem("u148_s3_p2_m3_2", "用法", "yòngfǎ", "Cara pemakaian"),
            MatchPairItem("u148_s3_p2_m3_3", "语文", "yǔwén", "Bahasa dan sastra")
        )
    ),

    Exercise(
        id = "u148_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cara pemakaian",
        sentenceWithBlank = "用法 (________)",
        targetHanzi = "用法",
        targetPinyin = "yòngfǎ",
        correctAnswer = "yongfa",
        keyboardKeys = listOf("y", "o", "n", "g", "f", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "用法"
    ),

    Exercise(
        id = "u148_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahasa dan sastra",
        sentenceWithBlank = "语文 (________)",
        targetHanzi = "语文",
        targetPinyin = "yǔwén",
        correctAnswer = "yuwen",
        keyboardKeys = listOf("y", "u", "w", "e", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "语文"
    ),

    Exercise(
        id = "u148_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 讲解 这个 词 的 用法。",
        targetPinyin = "Qǐng jiǎngjiě zhège cí de yòngfǎ.",
        targetTranslation = "Tolong jelaskan cara pemakaian kata ini.",
        correctAnswer = "Tolong jelaskan cara pemakaian kata ini.",
        audioToSpeak = "请讲解这个词的用法。",
        options = listOf(
            "Tolong jelaskan cara pemakaian kata ini.",
            "Hal ini sangat bermakna.",
            "Saya paling suka pelajaran bahasa dan sastra.",
            "Nilai bahasa dan sastranya selalu sangat bagus."
        )
    ),

    Exercise(
        id = "u148_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 语文 成绩 一直 很好。",
        targetPinyin = "Tā de yǔwén chéngjì yìzhí hěnhǎo.",
        targetTranslation = "Nilai bahasa dan sastranya selalu sangat bagus.",
        correctAnswer = "Nilai bahasa dan sastranya selalu sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "他的语文成绩一直很好。",
        options = listOf(
            "Nilai bahasa dan sastranya selalu sangat bagus.",
            "Tolong balik ke halaman sepuluh.",
            "Ini adalah budaya khas daerah setempat.",
            "Dia sedang berlatih kaligrafi kuas."
        )
    ),

    Exercise(
        id = "u148_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jelaskan cara pemakaian kata ini.",
        targetHanzi = "请 讲解 这个 词 的 用法。",
        targetPinyin = "Qǐng jiǎngjiě zhège cí de yòngfǎ.",
        wordChips = listOf("请:Qǐng", "的:de", "这个:zhège", "词:cí", "讲解:jiǎngjiě", "用法。:yòngfǎ."),
        correctAnswer = "请,讲解,这个,词,的,用法。",
        illustrationRes = 0,
        audioToSpeak = "请讲解这个词的用法。"
    ),

    Exercise(
        id = "u148_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nilai bahasa dan sastranya selalu sangat bagus.",
        targetHanzi = "他 的 语文 成绩 一直 很好。",
        targetPinyin = "Tā de yǔwén chéngjì yìzhí hěnhǎo.",
        wordChips = listOf("他:Tā", "成绩:chéngjì", "的:de", "一直:yìzhí", "很好。:hěnhǎo.", "语文:yǔwén"),
        correctAnswer = "他,的,语文,成绩,一直,很好。",
        audioToSpeak = "他的语文成绩一直很好。"
    )
)
