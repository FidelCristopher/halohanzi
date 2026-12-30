package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab143Stage4Part1Exercises = listOf(
    Exercise(
        id = "u143_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个盒子是方的。",
        targetPinyin = "Zhège hézi shì fāng de.",
        targetTranslation = "Kotak ini berbentuk persegi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("方:fāng", "的。:de.", "盒子:hézi", "这个:Zhège", "是:shì"),
        correctAnswer = "这个,盒子,是,方,的。",
        audioToSpeak = "这个盒子是方的。"
    ),
    Exercise(
        id = "u143_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请沿这条路走。",
        targetPinyin = "Qǐng yán zhètiáo lù zǒu.",
        targetTranslation = "Silakan berjalan menyusuri jalan ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走。:zǒu.", "这条:zhètiáo", "沿:yán", "请:Qǐng", "路:lù"),
        correctAnswer = "请,沿,这条,路,走。",
        audioToSpeak = "请沿这条路走。"
    ),
    Exercise(
        id = "u143_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个盒子是方的。",
        targetPinyin = "Zhège hézi shì fāng de.",
        targetTranslation = "Kotak ini berbentuk persegi.",
        sentenceWithBlank = "____ 盒子 是 方 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "的。:de.", "方:fāng", "盒子:hézi"),
        correctAnswer = "这个,的。",
        audioToSpeak = "这个盒子是方的。"
    ),
    Exercise(
        id = "u143_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请沿这条路走。",
        targetPinyin = "Qǐng yán zhètiáo lù zǒu.",
        targetTranslation = "Silakan berjalan menyusuri jalan ini.",
        sentenceWithBlank = "____ 沿 这条 路 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "走。:zǒu.", "这条:zhètiáo", "沿:yán"),
        correctAnswer = "请,走。",
        audioToSpeak = "请沿这条路走。"
    ),
    Exercise(
        id = "u143_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方",
        targetPinyin = "fāng",
        targetTranslation = "persegi; arah, pihak",
        correctAnswer = "persegi; arah, pihak",
        audioToSpeak = "方",
        pictureOptions = listOf(
            PictureOption("u143_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s4_p1_opt1_1", "persegi; arah, pihak", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u143_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u143_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面",
        targetPinyin = "miàn",
        targetTranslation = "sisi, permukaan, aspek",
        correctAnswer = "sisi, permukaan, aspek",
        audioToSpeak = "面",
        pictureOptions = listOf(
            PictureOption("u143_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u143_s4_p1_opt2_1", "sisi, permukaan, aspek", "", R.drawable.art_body_face, true),
            PictureOption("u143_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u143_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沿",
        targetPinyin = "yán",
        targetTranslation = "sepanjang, menyusuri",
        correctAnswer = "sepanjang, menyusuri",
        audioToSpeak = "沿",
        pictureOptions = listOf(
            PictureOption("u143_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u143_s4_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u143_s4_p1_q3_pc1_opt2", "sepanjang, menyusuri", "", R.drawable.art_body_height, true),
            PictureOption("u143_s4_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u143_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s4_p1_m3_1", "方", "fāng", "persegi; arah, pihak"),
            MatchPairItem("u143_s4_p1_m3_2", "面", "miàn", "sisi, permukaan, aspek"),
            MatchPairItem("u143_s4_p1_m3_3", "沿", "yán", "sepanjang, menyusuri")
        )
    ),

    Exercise(
        id = "u143_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persegi; arah, pihak",
        sentenceWithBlank = "方 (________)",
        targetHanzi = "方",
        targetPinyin = "fāng",
        correctAnswer = "fang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "方"
    ),

    Exercise(
        id = "u143_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sisi, permukaan, aspek",
        sentenceWithBlank = "面 (________)",
        targetHanzi = "面",
        targetPinyin = "miàn",
        correctAnswer = "mian",
        keyboardKeys = listOf("m", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "面"
    ),

    Exercise(
        id = "u143_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 盒子 是 方 的。",
        targetPinyin = "Zhège hézi shì fāng de.",
        targetTranslation = "Kotak ini berbentuk persegi.",
        correctAnswer = "Kotak ini berbentuk persegi.",
        audioToSpeak = "这个盒子是方的。",
        options = listOf(
            "Kotak ini berbentuk persegi.",
            "Pesawat terbang di udara.",
            "Permukaan meja dilap dengan sangat bersih.",
            "Kita membutuhkan lebih banyak ruang bebas."
        )
    ),

    Exercise(
        id = "u143_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 沿 这条 路 走。",
        targetPinyin = "Qǐng yán zhètiáo lù zǒu.",
        targetTranslation = "Silakan berjalan menyusuri jalan ini.",
        correctAnswer = "Silakan berjalan menyusuri jalan ini.",
        illustrationRes = 0,
        audioToSpeak = "请沿这条路走。",
        options = listOf(
            "Silakan berjalan menyusuri jalan ini.",
            "Semua orang berjalan santai menyusuri tepi sungai.",
            "Sekolah berjarak sangat dekat dari sini.",
            "Dia naik bus jarak jauh."
        )
    ),

    Exercise(
        id = "u143_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kotak ini berbentuk persegi.",
        targetHanzi = "这个 盒子 是 方 的。",
        targetPinyin = "Zhège hézi shì fāng de.",
        wordChips = listOf("方:fāng", "的。:de.", "盒子:hézi", "这个:Zhège", "是:shì"),
        correctAnswer = "这个,盒子,是,方,的。",
        illustrationRes = 0,
        audioToSpeak = "这个盒子是方的。"
    ),

    Exercise(
        id = "u143_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan berjalan menyusuri jalan ini.",
        targetHanzi = "请 沿 这条 路 走。",
        targetPinyin = "Qǐng yán zhètiáo lù zǒu.",
        wordChips = listOf("走。:zǒu.", "这条:zhètiáo", "沿:yán", "请:Qǐng", "路:lù"),
        correctAnswer = "请,沿,这条,路,走。",
        audioToSpeak = "请沿这条路走。"
    )
)

val bab143Stage4Part2Exercises = listOf(
    Exercise(
        id = "u143_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面",
        targetPinyin = "miàn",
        targetTranslation = "sisi, permukaan, aspek",
        correctAnswer = "sisi, permukaan, aspek",
        audioToSpeak = "面",
        pictureOptions = listOf(
            PictureOption("u143_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s4_p2_opt1_1", "sisi, permukaan, aspek", "", R.drawable.art_body_face, true),
            PictureOption("u143_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u143_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u143_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沿",
        targetPinyin = "yán",
        targetTranslation = "sepanjang, menyusuri",
        correctAnswer = "sepanjang, menyusuri",
        audioToSpeak = "沿",
        pictureOptions = listOf(
            PictureOption("u143_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u143_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u143_s4_p2_opt2_1", "sepanjang, menyusuri", "", R.drawable.art_body_height, true),
            PictureOption("u143_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u143_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方",
        targetPinyin = "fāng",
        targetTranslation = "persegi; arah, pihak",
        correctAnswer = "persegi; arah, pihak",
        audioToSpeak = "方",
        pictureOptions = listOf(
            PictureOption("u143_s4_p2_q3_pc1_opt1", "persegi; arah, pihak", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u143_s4_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u143_s4_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u143_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s4_p2_m3_1", "方", "fāng", "persegi; arah, pihak"),
            MatchPairItem("u143_s4_p2_m3_2", "面", "miàn", "sisi, permukaan, aspek"),
            MatchPairItem("u143_s4_p2_m3_3", "沿", "yán", "sepanjang, menyusuri")
        )
    ),

    Exercise(
        id = "u143_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sisi, permukaan, aspek",
        sentenceWithBlank = "面 (________)",
        targetHanzi = "面",
        targetPinyin = "miàn",
        correctAnswer = "mian",
        keyboardKeys = listOf("m", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "面"
    ),

    Exercise(
        id = "u143_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepanjang, menyusuri",
        sentenceWithBlank = "沿 (________)",
        targetHanzi = "沿",
        targetPinyin = "yán",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "沿"
    ),

    Exercise(
        id = "u143_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 不同 的 面 看 问题。",
        targetPinyin = "Cóng bùtóng de miàn kàn wèntí.",
        targetTranslation = "Lihat masalah dari sisi yang berbeda.",
        correctAnswer = "Lihat masalah dari sisi yang berbeda.",
        audioToSpeak = "从不同的面看问题。",
        options = listOf(
            "Lihat masalah dari sisi yang berbeda.",
            "Permukaan meja dilap dengan sangat bersih.",
            "Kita membutuhkan lebih banyak ruang bebas.",
            "Kotak ini berbentuk persegi."
        )
    ),

    Exercise(
        id = "u143_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 沿 着 河边 慢慢 散步。",
        targetPinyin = "Dàjiā yán zhe hébiān mànmàn sànbù.",
        targetTranslation = "Semua orang berjalan santai menyusuri tepi sungai.",
        correctAnswer = "Semua orang berjalan santai menyusuri tepi sungai.",
        illustrationRes = 0,
        audioToSpeak = "大家沿着河边慢慢散步。",
        options = listOf(
            "Semua orang berjalan santai menyusuri tepi sungai.",
            "Sekolah berjarak sangat dekat dari sini.",
            "Dia naik bus jarak jauh.",
            "Selisih nilai kedua orang itu tidak besar."
        )
    ),

    Exercise(
        id = "u143_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lihat masalah dari sisi yang berbeda.",
        targetHanzi = "从 不同 的 面 看 问题。",
        targetPinyin = "Cóng bùtóng de miàn kàn wèntí.",
        wordChips = listOf("从:Cóng", "的:de", "面:miàn", "看:kàn", "不同:bùtóng", "问题。:wèntí."),
        correctAnswer = "从,不同,的,面,看,问题。",
        illustrationRes = 0,
        audioToSpeak = "从不同的面看问题。"
    ),

    Exercise(
        id = "u143_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang berjalan santai menyusuri tepi sungai.",
        targetHanzi = "大家 沿 着 河边 慢慢 散步。",
        targetPinyin = "Dàjiā yán zhe hébiān mànmàn sànbù.",
        wordChips = listOf("沿:yán", "着:zhe", "慢慢:mànmàn", "散步。:sànbù.", "大家:Dàjiā", "河边:hébiān"),
        correctAnswer = "大家,沿,着,河边,慢慢,散步。",
        audioToSpeak = "大家沿着河边慢慢散步。"
    )
)
