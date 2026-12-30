package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab144Stage1Part1Exercises = listOf(
    Exercise(
        id = "u144_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "云的形状很美。",
        targetPinyin = "Yún de xíngzhuàng hěn měi.",
        targetTranslation = "Bentuk awan sangat indah.",
        dialogueSpeakerText = "这辆车外形很好看。",
        dialogueSpeakerPinyin = "Zhèliàng chē wàixíng hěn hǎokàn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "云:Yún", "的:de", "美。:měi.", "形状:xíngzhuàng"),
        correctAnswer = "云,的,形状,很,美。",
        audioToSpeak = "云的形状很美。"
    ),
    Exercise(
        id = "u144_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这辆车外形很好看。",
        targetPinyin = "Zhèliàng chē wàixíng hěn hǎokàn.",
        targetTranslation = "Tampilan luar mobil ini sangat bagus.",
        dialogueSpeakerText = "云的形状很美。",
        dialogueSpeakerPinyin = "Yún de xíngzhuàng hěn měi.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这辆:Zhèliàng", "外形:wàixíng", "车:chē", "很:hěn", "好看。:hǎokàn."),
        correctAnswer = "这辆,车,外形,很,好看。",
        audioToSpeak = "这辆车外形很好看。"
    ),
    Exercise(
        id = "u144_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "云的形状很美。",
        targetPinyin = "Yún de xíngzhuàng hěn měi.",
        targetTranslation = "Bentuk awan sangat indah.",
        sentenceWithBlank = "____ 的 形状 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("云:Yún", "美。:měi.", "很:hěn", "的:de"),
        correctAnswer = "云,美。",
        audioToSpeak = "云的形状很美。"
    ),
    Exercise(
        id = "u144_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这辆车外形很好看。",
        targetPinyin = "Zhèliàng chē wàixíng hěn hǎokàn.",
        targetTranslation = "Tampilan luar mobil ini sangat bagus.",
        sentenceWithBlank = "____ 车 外形 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这辆:Zhèliàng", "好看。:hǎokàn.", "外形:wàixíng", "车:chē"),
        correctAnswer = "这辆,好看。",
        audioToSpeak = "这辆车外形很好看。"
    ),
    Exercise(
        id = "u144_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形状",
        targetPinyin = "xíngzhuàng",
        targetTranslation = "bentuk, wujud",
        correctAnswer = "bentuk, wujud",
        audioToSpeak = "形状",
        pictureOptions = listOf(
            PictureOption("u144_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u144_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u144_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u144_s1_p1_opt1_1", "bentuk, wujud", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u144_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外形",
        targetPinyin = "wàixíng",
        targetTranslation = "tampilan luar, bentuk luar",
        correctAnswer = "tampilan luar, bentuk luar",
        audioToSpeak = "外形",
        pictureOptions = listOf(
            PictureOption("u144_s1_p1_opt2_1", "tampilan luar, bentuk luar", "", R.drawable.art_pos_out, true),
            PictureOption("u144_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u144_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u144_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形式",
        targetPinyin = "xíngshì",
        targetTranslation = "bentuk, format",
        correctAnswer = "bentuk, format",
        audioToSpeak = "形式",
        pictureOptions = listOf(
            PictureOption("u144_s1_p1_q3_pc1_opt4", "bentuk, format", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u144_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u144_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u144_s1_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u144_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s1_p1_m3_1", "形状", "xíngzhuàng", "bentuk, wujud"),
            MatchPairItem("u144_s1_p1_m3_2", "外形", "wàixíng", "tampilan luar, bentuk luar"),
            MatchPairItem("u144_s1_p1_m3_3", "形式", "xíngshì", "bentuk, format")
        )
    ),

    Exercise(
        id = "u144_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bentuk, wujud",
        sentenceWithBlank = "形状 (________)",
        targetHanzi = "形状",
        targetPinyin = "xíngzhuàng",
        correctAnswer = "xingzhuang",
        keyboardKeys = listOf("x", "i", "n", "g", "z", "h", "u", "a", "e", "o", "s", "t"),
        audioToSpeak = "形状"
    ),

    Exercise(
        id = "u144_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampilan luar, bentuk luar",
        sentenceWithBlank = "外形 (________)",
        targetHanzi = "外形",
        targetPinyin = "wàixíng",
        correctAnswer = "waixing",
        keyboardKeys = listOf("w", "a", "i", "x", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "外形"
    ),

    Exercise(
        id = "u144_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "云 的 形状 很 美。",
        targetPinyin = "Yún de xíngzhuàng hěn měi.",
        targetTranslation = "Bentuk awan sangat indah.",
        correctAnswer = "Bentuk awan sangat indah.",
        audioToSpeak = "云的形状很美。",
        options = listOf(
            "Bentuk awan sangat indah.",
            "Malam ini bulan sangat bulat.",
            "Batu ini sangat keras.",
            "Ketebalan kamus ini melebihi lima sentimeter."
        )
    ),

    Exercise(
        id = "u144_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这辆 车 外形 很 好看。",
        targetPinyin = "Zhèliàng chē wàixíng hěn hǎokàn.",
        targetTranslation = "Tampilan luar mobil ini sangat bagus.",
        correctAnswer = "Tampilan luar mobil ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这辆车外形很好看。",
        options = listOf(
            "Tampilan luar mobil ini sangat bagus.",
            "Ketebalan kamus ini melebihi lima sentimeter.",
            "Roti jika disimpan lama akan menjadi keras.",
            "Berat koper ini tidak ringan."
        )
    ),

    Exercise(
        id = "u144_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bentuk awan sangat indah.",
        targetHanzi = "云 的 形状 很 美。",
        targetPinyin = "Yún de xíngzhuàng hěn měi.",
        wordChips = listOf("很:hěn", "云:Yún", "的:de", "美。:měi.", "形状:xíngzhuàng"),
        correctAnswer = "云,的,形状,很,美。",
        illustrationRes = 0,
        audioToSpeak = "云的形状很美。"
    ),

    Exercise(
        id = "u144_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tampilan luar mobil ini sangat bagus.",
        targetHanzi = "这辆 车 外形 很 好看。",
        targetPinyin = "Zhèliàng chē wàixíng hěn hǎokàn.",
        wordChips = listOf("这辆:Zhèliàng", "外形:wàixíng", "车:chē", "很:hěn", "好看。:hǎokàn."),
        correctAnswer = "这辆,车,外形,很,好看。",
        audioToSpeak = "这辆车外形很好看。"
    )
)

val bab144Stage1Part2Exercises = listOf(
    Exercise(
        id = "u144_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外形",
        targetPinyin = "wàixíng",
        targetTranslation = "tampilan luar, bentuk luar",
        correctAnswer = "tampilan luar, bentuk luar",
        audioToSpeak = "外形",
        pictureOptions = listOf(
            PictureOption("u144_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u144_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u144_s1_p2_opt1_1", "tampilan luar, bentuk luar", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u144_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形式",
        targetPinyin = "xíngshì",
        targetTranslation = "bentuk, format",
        correctAnswer = "bentuk, format",
        audioToSpeak = "形式",
        pictureOptions = listOf(
            PictureOption("u144_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u144_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u144_s1_p2_opt2_1", "bentuk, format", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u144_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u144_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形状",
        targetPinyin = "xíngzhuàng",
        targetTranslation = "bentuk, wujud",
        correctAnswer = "bentuk, wujud",
        audioToSpeak = "形状",
        pictureOptions = listOf(
            PictureOption("u144_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u144_s1_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u144_s1_p2_q3_pc1_opt4", "bentuk, wujud", "", R.drawable.art_edu_study, true),
            PictureOption("u144_s1_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u144_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s1_p2_m3_1", "形状", "xíngzhuàng", "bentuk, wujud"),
            MatchPairItem("u144_s1_p2_m3_2", "外形", "wàixíng", "tampilan luar, bentuk luar"),
            MatchPairItem("u144_s1_p2_m3_3", "形式", "xíngshì", "bentuk, format")
        )
    ),

    Exercise(
        id = "u144_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampilan luar, bentuk luar",
        sentenceWithBlank = "外形 (________)",
        targetHanzi = "外形",
        targetPinyin = "wàixíng",
        correctAnswer = "waixing",
        keyboardKeys = listOf("w", "a", "i", "x", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "外形"
    ),

    Exercise(
        id = "u144_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bentuk, format",
        sentenceWithBlank = "形式 (________)",
        targetHanzi = "形式",
        targetPinyin = "xíngshì",
        correctAnswer = "xingshi",
        keyboardKeys = listOf("x", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "形式"
    ),

    Exercise(
        id = "u144_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 活动 的 形式 很 有趣。",
        targetPinyin = "Jīnnián huódòng de xíngshì hěn yǒuqù.",
        targetTranslation = "Format kegiatan tahun ini sangat menarik.",
        correctAnswer = "Format kegiatan tahun ini sangat menarik.",
        audioToSpeak = "今年活动的形式很有趣。",
        options = listOf(
            "Format kegiatan tahun ini sangat menarik.",
            "Batu ini sangat keras.",
            "Ketebalan kamus ini melebihi lima sentimeter.",
            "Roti jika disimpan lama akan menjadi keras."
        )
    ),

    Exercise(
        id = "u144_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不同 树叶 有 不同 的 形状。",
        targetPinyin = "Bùtóng shùyè yǒu bùtóng de xíngzhuàng.",
        targetTranslation = "Daun yang berbeda memiliki bentuk yang berbeda.",
        correctAnswer = "Daun yang berbeda memiliki bentuk yang berbeda.",
        illustrationRes = 0,
        audioToSpeak = "不同树叶有不同的形状。",
        options = listOf(
            "Daun yang berbeda memiliki bentuk yang berbeda.",
            "Roti jika disimpan lama akan menjadi keras.",
            "Berat koper ini tidak ringan.",
            "Ciri khas gajah sangat jelas."
        )
    ),

    Exercise(
        id = "u144_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Format kegiatan tahun ini sangat menarik.",
        targetHanzi = "今年 活动 的 形式 很 有趣。",
        targetPinyin = "Jīnnián huódòng de xíngshì hěn yǒuqù.",
        wordChips = listOf("有趣。:yǒuqù.", "活动:huódòng", "今年:Jīnnián", "很:hěn", "的:de", "形式:xíngshì"),
        correctAnswer = "今年,活动,的,形式,很,有趣。",
        illustrationRes = 0,
        audioToSpeak = "今年活动的形式很有趣。"
    ),

    Exercise(
        id = "u144_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daun yang berbeda memiliki bentuk yang berbeda.",
        targetHanzi = "不同 树叶 有 不同 的 形状。",
        targetPinyin = "Bùtóng shùyè yǒu bùtóng de xíngzhuàng.",
        wordChips = listOf("不同:bùtóng", "形状。:xíngzhuàng.", "树叶:shùyè", "有:yǒu", "的:de", "不同:Bùtóng"),
        correctAnswer = "不同,树叶,有,不同,的,形状。",
        audioToSpeak = "不同树叶有不同的形状。"
    )
)
