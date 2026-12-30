package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage6Part1Exercises = listOf(
    Exercise(
        id = "u161_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个桌子很占地方。",
        targetPinyin = "Zhège zhuōzi hěn zhàn dìfang.",
        targetTranslation = "Meja ini sangat makan tempat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("占:zhàn", "地方。:dìfang.", "这个:Zhège", "很:hěn", "桌子:zhuōzi"),
        correctAnswer = "这个,桌子,很,占,地方。",
        audioToSpeak = "这个桌子很占地方。"
    ),
    Exercise(
        id = "u161_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他有参加比赛资格。",
        targetPinyin = "Tā yǒu cānjiā bǐsài zīgé.",
        targetTranslation = "Dia punya syarat untuk ikut lomba.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("资格。:zīgé.", "他:Tā", "比赛:bǐsài", "参加:cānjiā", "有:yǒu"),
        correctAnswer = "他,有,参加,比赛,资格。",
        audioToSpeak = "他有参加比赛资格。"
    ),
    Exercise(
        id = "u161_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个桌子很占地方。",
        targetPinyin = "Zhège zhuōzi hěn zhàn dìfang.",
        targetTranslation = "Meja ini sangat makan tempat.",
        sentenceWithBlank = "____ 桌子 很 占 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "地方。:dìfang.", "占:zhàn", "很:hěn"),
        correctAnswer = "这个,地方。",
        audioToSpeak = "这个桌子很占地方。"
    ),
    Exercise(
        id = "u161_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他有参加比赛资格。",
        targetPinyin = "Tā yǒu cānjiā bǐsài zīgé.",
        targetTranslation = "Dia punya syarat untuk ikut lomba.",
        sentenceWithBlank = "____ 有 参加 比赛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "资格。:zīgé.", "比赛:bǐsài", "参加:cānjiā"),
        correctAnswer = "他,资格。",
        audioToSpeak = "他有参加比赛资格。"
    ),
    Exercise(
        id = "u161_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占",
        targetPinyin = "zhàn",
        targetTranslation = "Menempati / mencakup",
        correctAnswer = "Menempati / mencakup",
        audioToSpeak = "占",
        pictureOptions = listOf(
            PictureOption("u161_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u161_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u161_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u161_s6_p1_opt1_1", "Menempati / mencakup", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u161_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资格",
        targetPinyin = "zīgé",
        targetTranslation = "Kualifikasi / syarat",
        correctAnswer = "Kualifikasi / syarat",
        audioToSpeak = "资格",
        pictureOptions = listOf(
            PictureOption("u161_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u161_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u161_s6_p1_opt2_1", "Kualifikasi / syarat", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u161_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行为",
        targetPinyin = "xíngwéi",
        targetTranslation = "Perilaku / tindakan",
        correctAnswer = "Perilaku / tindakan",
        audioToSpeak = "行为",
        pictureOptions = listOf(
            PictureOption("u161_s6_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u161_s6_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u161_s6_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u161_s6_p1_q3_pc1_opt3", "Perilaku / tindakan", "", R.drawable.art_trans_go, true)
        )
    ),
    Exercise(
        id = "u161_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s6_p1_m3_1", "占", "zhàn", "Menempati / mencakup"),
            MatchPairItem("u161_s6_p1_m3_2", "资格", "zīgé", "Kualifikasi / syarat"),
            MatchPairItem("u161_s6_p1_m3_3", "行为", "xíngwéi", "Perilaku / tindakan")
        )
    ),

    Exercise(
        id = "u161_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menempati / mencakup",
        sentenceWithBlank = "占 (________)",
        targetHanzi = "占",
        targetPinyin = "zhàn",
        correctAnswer = "zhan",
        keyboardKeys = listOf("z", "h", "a", "n", "e", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "占"
    ),

    Exercise(
        id = "u161_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kualifikasi / syarat",
        sentenceWithBlank = "资格 (________)",
        targetHanzi = "资格",
        targetPinyin = "zīgé",
        correctAnswer = "zige",
        keyboardKeys = listOf("z", "i", "g", "e", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "资格"
    ),

    Exercise(
        id = "u161_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 桌子 很 占 地方。",
        targetPinyin = "Zhège zhuōzi hěn zhàn dìfang.",
        targetTranslation = "Meja ini sangat makan tempat.",
        correctAnswer = "Meja ini sangat makan tempat.",
        audioToSpeak = "这个桌子很占地方。",
        options = listOf(
            "Meja ini sangat makan tempat.",
            "Melakukan ini menguntungkan bagimu.",
            "Parkir di sini akan dikenakan denda.",
            "Tidur cepat dan bangun pagi baik untuk tubuh."
        )
    ),

    Exercise(
        id = "u161_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 有 参加 比赛 资格。",
        targetPinyin = "Tā yǒu cānjiā bǐsài zīgé.",
        targetTranslation = "Dia punya syarat untuk ikut lomba.",
        correctAnswer = "Dia punya syarat untuk ikut lomba.",
        illustrationRes = 0,
        audioToSpeak = "他有参加比赛资格。",
        options = listOf(
            "Dia punya syarat untuk ikut lomba.",
            "Meja ini sangat makan tempat.",
            "Perilaku seperti ini tidak benar.",
            "Tolong jangan memakai tas untuk menandai kursi."
        )
    ),

    Exercise(
        id = "u161_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meja ini sangat makan tempat.",
        targetHanzi = "这个 桌子 很 占 地方。",
        targetPinyin = "Zhège zhuōzi hěn zhàn dìfang.",
        wordChips = listOf("占:zhàn", "地方。:dìfang.", "这个:Zhège", "很:hěn", "桌子:zhuōzi"),
        correctAnswer = "这个,桌子,很,占,地方。",
        illustrationRes = 0,
        audioToSpeak = "这个桌子很占地方。"
    ),

    Exercise(
        id = "u161_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia punya syarat untuk ikut lomba.",
        targetHanzi = "他 有 参加 比赛 资格。",
        targetPinyin = "Tā yǒu cānjiā bǐsài zīgé.",
        wordChips = listOf("资格。:zīgé.", "他:Tā", "比赛:bǐsài", "参加:cānjiā", "有:yǒu"),
        correctAnswer = "他,有,参加,比赛,资格。",
        audioToSpeak = "他有参加比赛资格。"
    )
)

val bab161Stage6Part2Exercises = listOf(
    Exercise(
        id = "u161_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资格",
        targetPinyin = "zīgé",
        targetTranslation = "Kualifikasi / syarat",
        correctAnswer = "Kualifikasi / syarat",
        audioToSpeak = "资格",
        pictureOptions = listOf(
            PictureOption("u161_s6_p2_opt1_1", "Kualifikasi / syarat", "", R.drawable.art_rel_care, true),
            PictureOption("u161_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u161_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u161_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u161_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行为",
        targetPinyin = "xíngwéi",
        targetTranslation = "Perilaku / tindakan",
        correctAnswer = "Perilaku / tindakan",
        audioToSpeak = "行为",
        pictureOptions = listOf(
            PictureOption("u161_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u161_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u161_s6_p2_opt2_1", "Perilaku / tindakan", "", R.drawable.art_trans_go, true),
            PictureOption("u161_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u161_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占",
        targetPinyin = "zhàn",
        targetTranslation = "Menempati / mencakup",
        correctAnswer = "Menempati / mencakup",
        audioToSpeak = "占",
        pictureOptions = listOf(
            PictureOption("u161_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u161_s6_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u161_s6_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u161_s6_p2_q3_pc1_opt2", "Menempati / mencakup", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u161_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s6_p2_m3_1", "占", "zhàn", "Menempati / mencakup"),
            MatchPairItem("u161_s6_p2_m3_2", "资格", "zīgé", "Kualifikasi / syarat"),
            MatchPairItem("u161_s6_p2_m3_3", "行为", "xíngwéi", "Perilaku / tindakan")
        )
    ),

    Exercise(
        id = "u161_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kualifikasi / syarat",
        sentenceWithBlank = "资格 (________)",
        targetHanzi = "资格",
        targetPinyin = "zīgé",
        correctAnswer = "zige",
        keyboardKeys = listOf("z", "i", "g", "e", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "资格"
    ),

    Exercise(
        id = "u161_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perilaku / tindakan",
        sentenceWithBlank = "行为 (________)",
        targetHanzi = "行为",
        targetPinyin = "xíngwéi",
        correctAnswer = "xingwei",
        keyboardKeys = listOf("x", "i", "n", "g", "w", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "行为"
    ),

    Exercise(
        id = "u161_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 行为 是 不 对 的。",
        targetPinyin = "Zhèzhǒng xíngwéi shì bú duì de.",
        targetTranslation = "Perilaku seperti ini tidak benar.",
        correctAnswer = "Perilaku seperti ini tidak benar.",
        audioToSpeak = "这种行为是不对的。",
        options = listOf(
            "Perilaku seperti ini tidak benar.",
            "Parkir di sini akan dikenakan denda.",
            "Tidur cepat dan bangun pagi baik untuk tubuh.",
            "Transportasi di sini sangat praktis."
        )
    ),

    Exercise(
        id = "u161_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 不要 用 书包 占 座位。",
        targetPinyin = "Qǐng búyào yòng shūbāo zhàn zuòwèi.",
        targetTranslation = "Tolong jangan memakai tas untuk menandai kursi.",
        correctAnswer = "Tolong jangan memakai tas untuk menandai kursi.",
        illustrationRes = 0,
        audioToSpeak = "请不要用书包占座位。",
        options = listOf(
            "Tolong jangan memakai tas untuk menandai kursi.",
            "Dia punya syarat untuk ikut lomba.",
            "Perilaku seperti ini tidak benar.",
            "Burung kecil punya dua sayap."
        )
    ),

    Exercise(
        id = "u161_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perilaku seperti ini tidak benar.",
        targetHanzi = "这种 行为 是 不 对 的。",
        targetPinyin = "Zhèzhǒng xíngwéi shì bú duì de.",
        wordChips = listOf("是:shì", "这种:Zhèzhǒng", "对:duì", "的。:de.", "不:bú", "行为:xíngwéi"),
        correctAnswer = "这种,行为,是,不,对,的。",
        illustrationRes = 0,
        audioToSpeak = "这种行为是不对的。"
    ),

    Exercise(
        id = "u161_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jangan memakai tas untuk menandai kursi.",
        targetHanzi = "请 不要 用 书包 占 座位。",
        targetPinyin = "Qǐng búyào yòng shūbāo zhàn zuòwèi.",
        wordChips = listOf("不要:búyào", "座位。:zuòwèi.", "用:yòng", "请:Qǐng", "占:zhàn", "书包:shūbāo"),
        correctAnswer = "请,不要,用,书包,占,座位。",
        audioToSpeak = "请不要用书包占座位。"
    )
)
