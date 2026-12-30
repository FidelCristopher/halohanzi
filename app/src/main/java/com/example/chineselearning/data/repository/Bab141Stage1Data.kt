package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab141Stage1Part1Exercises = listOf(
    Exercise(
        id = "u141_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水是重要资源。",
        targetPinyin = "Shuǐ shì zhòngyào zīyuán.",
        targetTranslation = "Air adalah sumber daya penting.",
        dialogueSpeakerText = "公司开发新产品。",
        dialogueSpeakerPinyin = "Gōngsī kāifā xīn chǎnpǐn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "资源。:zīyuán.", "重要:zhòngyào", "水:Shuǐ"),
        correctAnswer = "水,是,重要,资源。",
        audioToSpeak = "水是重要资源。"
    ),
    Exercise(
        id = "u141_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司开发新产品。",
        targetPinyin = "Gōngsī kāifā xīn chǎnpǐn.",
        targetTranslation = "Perusahaan mengembangkan produk baru.",
        dialogueSpeakerText = "水是重要资源。",
        dialogueSpeakerPinyin = "Shuǐ shì zhòngyào zīyuán.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("产品。:chǎnpǐn.", "开发:kāifā", "新:xīn", "公司:Gōngsī"),
        correctAnswer = "公司,开发,新,产品。",
        audioToSpeak = "公司开发新产品。"
    ),
    Exercise(
        id = "u141_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水是重要资源。",
        targetPinyin = "Shuǐ shì zhòngyào zīyuán.",
        targetTranslation = "Air adalah sumber daya penting.",
        sentenceWithBlank = "____ 是 重要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水:Shuǐ", "资源。:zīyuán.", "是:shì", "重要:zhòngyào"),
        correctAnswer = "水,资源。",
        audioToSpeak = "水是重要资源。"
    ),
    Exercise(
        id = "u141_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司开发新产品。",
        targetPinyin = "Gōngsī kāifā xīn chǎnpǐn.",
        targetTranslation = "Perusahaan mengembangkan produk baru.",
        sentenceWithBlank = "____ 开发 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "产品。:chǎnpǐn.", "开发:kāifā", "新:xīn"),
        correctAnswer = "公司,产品。",
        audioToSpeak = "公司开发新产品。"
    ),
    Exercise(
        id = "u141_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资源",
        targetPinyin = "zīyuán",
        targetTranslation = "sumber daya",
        correctAnswer = "sumber daya",
        audioToSpeak = "资源",
        pictureOptions = listOf(
            PictureOption("u141_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u141_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u141_s1_p1_opt1_1", "sumber daya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u141_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u141_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来源",
        targetPinyin = "láiyuán",
        targetTranslation = "sumber, asal",
        correctAnswer = "sumber, asal",
        audioToSpeak = "来源",
        pictureOptions = listOf(
            PictureOption("u141_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u141_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s1_p1_opt2_1", "sumber, asal", "", R.drawable.art_gram_future, true),
            PictureOption("u141_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u141_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开发",
        targetPinyin = "kāifā",
        targetTranslation = "mengembangkan, mengolah",
        correctAnswer = "mengembangkan, mengolah",
        audioToSpeak = "开发",
        pictureOptions = listOf(
            PictureOption("u141_s1_p1_q3_pc1_opt4", "mengembangkan, mengolah", "", R.drawable.art_body_hair, true),
            PictureOption("u141_s1_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u141_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u141_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u141_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s1_p1_m3_1", "资源", "zīyuán", "sumber daya"),
            MatchPairItem("u141_s1_p1_m3_2", "来源", "láiyuán", "sumber, asal"),
            MatchPairItem("u141_s1_p1_m3_3", "开发", "kāifā", "mengembangkan, mengolah")
        )
    ),

    Exercise(
        id = "u141_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber daya",
        sentenceWithBlank = "资源 (________)",
        targetHanzi = "资源",
        targetPinyin = "zīyuán",
        correctAnswer = "ziyuan",
        keyboardKeys = listOf("z", "i", "y", "u", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "资源"
    ),

    Exercise(
        id = "u141_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber, asal",
        sentenceWithBlank = "来源 (________)",
        targetHanzi = "来源",
        targetPinyin = "láiyuán",
        correctAnswer = "laiyuan",
        keyboardKeys = listOf("l", "a", "i", "y", "u", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "来源"
    ),

    Exercise(
        id = "u141_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水 是 重要 资源。",
        targetPinyin = "Shuǐ shì zhòngyào zīyuán.",
        targetTranslation = "Air adalah sumber daya penting.",
        correctAnswer = "Air adalah sumber daya penting.",
        audioToSpeak = "水是重要资源。",
        options = listOf(
            "Air adalah sumber daya penting.",
            "Gunakan waktu dengan bijak.",
            "Hujan deras tidak menguntungkan untuk bepergian.",
            "Dia pandai menerapkan ilmu baru."
        )
    ),

    Exercise(
        id = "u141_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 开发 新 产品。",
        targetPinyin = "Gōngsī kāifā xīn chǎnpǐn.",
        targetTranslation = "Perusahaan mengembangkan produk baru.",
        correctAnswer = "Perusahaan mengembangkan produk baru.",
        illustrationRes = 0,
        audioToSpeak = "公司开发新产品。",
        options = listOf(
            "Perusahaan mengembangkan produk baru.",
            "Dia pandai menerapkan ilmu baru.",
            "Kita harus memanfaatkan waktu setiap hari dengan baik.",
            "Ponsel perlu diisi dayanya."
        )
    ),

    Exercise(
        id = "u141_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air adalah sumber daya penting.",
        targetHanzi = "水 是 重要 资源。",
        targetPinyin = "Shuǐ shì zhòngyào zīyuán.",
        wordChips = listOf("是:shì", "资源。:zīyuán.", "重要:zhòngyào", "水:Shuǐ"),
        correctAnswer = "水,是,重要,资源。",
        illustrationRes = 0,
        audioToSpeak = "水是重要资源。"
    ),

    Exercise(
        id = "u141_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan mengembangkan produk baru.",
        targetHanzi = "公司 开发 新 产品。",
        targetPinyin = "Gōngsī kāifā xīn chǎnpǐn.",
        wordChips = listOf("产品。:chǎnpǐn.", "开发:kāifā", "新:xīn", "公司:Gōngsī"),
        correctAnswer = "公司,开发,新,产品。",
        audioToSpeak = "公司开发新产品。"
    )
)

val bab141Stage1Part2Exercises = listOf(
    Exercise(
        id = "u141_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来源",
        targetPinyin = "láiyuán",
        targetTranslation = "sumber, asal",
        correctAnswer = "sumber, asal",
        audioToSpeak = "来源",
        pictureOptions = listOf(
            PictureOption("u141_s1_p2_opt1_1", "sumber, asal", "", R.drawable.art_hobby_painting, true),
            PictureOption("u141_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u141_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u141_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u141_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开发",
        targetPinyin = "kāifā",
        targetTranslation = "mengembangkan, mengolah",
        correctAnswer = "mengembangkan, mengolah",
        audioToSpeak = "开发",
        pictureOptions = listOf(
            PictureOption("u141_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u141_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u141_s1_p2_opt2_1", "mengembangkan, mengolah", "", R.drawable.art_body_hair, true),
            PictureOption("u141_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u141_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资源",
        targetPinyin = "zīyuán",
        targetTranslation = "sumber daya",
        correctAnswer = "sumber daya",
        audioToSpeak = "资源",
        pictureOptions = listOf(
            PictureOption("u141_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u141_s1_p2_q3_pc1_opt2", "sumber daya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u141_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u141_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s1_p2_m3_1", "资源", "zīyuán", "sumber daya"),
            MatchPairItem("u141_s1_p2_m3_2", "来源", "láiyuán", "sumber, asal"),
            MatchPairItem("u141_s1_p2_m3_3", "开发", "kāifā", "mengembangkan, mengolah")
        )
    ),

    Exercise(
        id = "u141_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber, asal",
        sentenceWithBlank = "来源 (________)",
        targetHanzi = "来源",
        targetPinyin = "láiyuán",
        correctAnswer = "laiyuan",
        keyboardKeys = listOf("l", "a", "i", "y", "u", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "来源"
    ),

    Exercise(
        id = "u141_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengembangkan, mengolah",
        sentenceWithBlank = "开发 (________)",
        targetHanzi = "开发",
        targetPinyin = "kāifā",
        correctAnswer = "kaifa",
        keyboardKeys = listOf("k", "a", "i", "f", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "开发"
    ),

    Exercise(
        id = "u141_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 好好 保护 自然 资源。",
        targetPinyin = "Wǒmen yào hǎohǎo bǎohù zìrán zīyuán.",
        targetTranslation = "Kita harus menjaga sumber daya alam dengan baik.",
        correctAnswer = "Kita harus menjaga sumber daya alam dengan baik.",
        audioToSpeak = "我们要好好保护自然资源。",
        options = listOf(
            "Kita harus menjaga sumber daya alam dengan baik.",
            "Hujan deras tidak menguntungkan untuk bepergian.",
            "Dia pandai menerapkan ilmu baru.",
            "Kita harus memanfaatkan waktu setiap hari dengan baik."
        )
    ),

    Exercise(
        id = "u141_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 信息 的 来源 很 可靠。",
        targetPinyin = "Zhège xìnxī de láiyuán hěn kěkào.",
        targetTranslation = "Sumber informasi ini sangat tepercaya.",
        correctAnswer = "Sumber informasi ini sangat tepercaya.",
        illustrationRes = 0,
        audioToSpeak = "这个信息的来源很可靠。",
        options = listOf(
            "Sumber informasi ini sangat tepercaya.",
            "Kita harus memanfaatkan waktu setiap hari dengan baik.",
            "Ponsel perlu diisi dayanya.",
            "Di dalam gerbong kereta sangat bersih."
        )
    ),

    Exercise(
        id = "u141_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menjaga sumber daya alam dengan baik.",
        targetHanzi = "我们 要 好好 保护 自然 资源。",
        targetPinyin = "Wǒmen yào hǎohǎo bǎohù zìrán zīyuán.",
        wordChips = listOf("好好:hǎohǎo", "资源。:zīyuán.", "要:yào", "我们:Wǒmen", "保护:bǎohù", "自然:zìrán"),
        correctAnswer = "我们,要,好好,保护,自然,资源。",
        illustrationRes = 0,
        audioToSpeak = "我们要好好保护自然资源。"
    ),

    Exercise(
        id = "u141_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sumber informasi ini sangat tepercaya.",
        targetHanzi = "这个 信息 的 来源 很 可靠。",
        targetPinyin = "Zhège xìnxī de láiyuán hěn kěkào.",
        wordChips = listOf("来源:láiyuán", "信息:xìnxī", "很:hěn", "这个:Zhège", "的:de", "可靠。:kěkào."),
        correctAnswer = "这个,信息,的,来源,很,可靠。",
        audioToSpeak = "这个信息的来源很可靠。"
    )
)
