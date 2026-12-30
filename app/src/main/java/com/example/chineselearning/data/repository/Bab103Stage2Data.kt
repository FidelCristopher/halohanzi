package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage2Part1Exercises = listOf(
    Exercise(
        id = "u103_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "东西好，不过有点贵。",
        targetPinyin = "Dōngxi hǎo, búguò yǒudiǎn guì.",
        targetTranslation = "Barangnya bagus, namun agak mahal.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有点:yǒudiǎn", "东西:Dōngxi", "贵。:guì.", "不过:búguò", "好，:hǎo,"),
        correctAnswer = "东西,好，,不过,有点,贵。",
        audioToSpeak = "东西好，不过有点贵。"
    ),
    Exercise(
        id = "u103_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很忙，却很开心。",
        targetPinyin = "Tāhěn máng, què hěn kāixīn.",
        targetTranslation = "Dia sangat sibuk, namun sangat gembira.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "却:què", "开心。:kāixīn.", "忙，:máng,", "他很:Tāhěn"),
        correctAnswer = "他很,忙，,却,很,开心。",
        audioToSpeak = "他很忙，却很开心。"
    ),
    Exercise(
        id = "u103_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "东西好，不过有点贵。",
        targetPinyin = "Dōngxi hǎo, búguò yǒudiǎn guì.",
        targetTranslation = "Barangnya bagus, namun agak mahal.",
        sentenceWithBlank = "____ 好， 不过 有点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("东西:Dōngxi", "贵。:guì.", "有点:yǒudiǎn", "不过:búguò"),
        correctAnswer = "东西,贵。",
        audioToSpeak = "东西好，不过有点贵。"
    ),
    Exercise(
        id = "u103_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很忙，却很开心。",
        targetPinyin = "Tāhěn máng, què hěn kāixīn.",
        targetTranslation = "Dia sangat sibuk, namun sangat gembira.",
        sentenceWithBlank = "____ 忙， 却 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他很:Tāhěn", "开心。:kāixīn.", "很:hěn", "却:què"),
        correctAnswer = "他很,开心。",
        audioToSpeak = "他很忙，却很开心。"
    ),
    Exercise(
        id = "u103_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不过",
        targetPinyin = "búguò",
        targetTranslation = "Namun / hanya saja",
        correctAnswer = "Namun / hanya saja",
        audioToSpeak = "不过",
        pictureOptions = listOf(
            PictureOption("u103_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u103_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u103_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u103_s2_p1_opt1_1", "Namun / hanya saja", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u103_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "却",
        targetPinyin = "què",
        targetTranslation = "Namun / padahal",
        correctAnswer = "Namun / padahal",
        audioToSpeak = "却",
        pictureOptions = listOf(
            PictureOption("u103_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u103_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u103_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u103_s2_p1_opt2_1", "Namun / padahal", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u103_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "然而",
        targetPinyin = "rán'ér",
        targetTranslation = "Namun / akan tetapi",
        correctAnswer = "Namun / akan tetapi",
        audioToSpeak = "然而",
        pictureOptions = listOf(
            PictureOption("u103_s2_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u103_s2_p1_q3_pc1_opt2", "Namun / akan tetapi", "", R.drawable.art_weather_hot, true),
            PictureOption("u103_s2_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u103_s2_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u103_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s2_p1_m3_1", "不过", "búguò", "Namun / hanya saja"),
            MatchPairItem("u103_s2_p1_m3_2", "却", "què", "Namun / padahal"),
            MatchPairItem("u103_s2_p1_m3_3", "然而", "rán'ér", "Namun / akan tetapi")
        )
    ),

    Exercise(
        id = "u103_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Namun / hanya saja",
        sentenceWithBlank = "不过 (________)",
        targetHanzi = "不过",
        targetPinyin = "búguò",
        correctAnswer = "buguo",
        keyboardKeys = listOf("b", "u", "g", "o", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "不过"
    ),

    Exercise(
        id = "u103_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Namun / padahal",
        sentenceWithBlank = "却 (________)",
        targetHanzi = "却",
        targetPinyin = "què",
        correctAnswer = "que",
        keyboardKeys = listOf("q", "u", "e", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "却"
    ),

    Exercise(
        id = "u103_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "东西 好， 不过 有点 贵。",
        targetPinyin = "Dōngxi hǎo, búguò yǒudiǎn guì.",
        targetTranslation = "Barangnya bagus, namun agak mahal.",
        correctAnswer = "Barangnya bagus, namun agak mahal.",
        audioToSpeak = "东西好，不过有点贵。",
        options = listOf(
            "Barangnya bagus, namun agak mahal.",
            "Aku ingin pergi, akan tetapi tidak punya waktu.",
            "Dia sudah belajar lama, padahal masih belum bisa.",
            "Aku membeli satu helai yang lain."
        )
    ),

    Exercise(
        id = "u103_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他很 忙， 却 很 开心。",
        targetPinyin = "Tāhěn máng, què hěn kāixīn.",
        targetTranslation = "Dia sangat sibuk, namun sangat gembira.",
        correctAnswer = "Dia sangat sibuk, namun sangat gembira.",
        illustrationRes = 0,
        audioToSpeak = "他很忙，却很开心。",
        options = listOf(
            "Dia sangat sibuk, namun sangat gembira.",
            "Dia pintar dan juga sangat giat.",
            "Aku suka menyanyi, selain itu juga melukis.",
            "Selain itu, aku juga sedang belajar bahasa Inggris."
        )
    ),

    Exercise(
        id = "u103_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barangnya bagus, namun agak mahal.",
        targetHanzi = "东西 好， 不过 有点 贵。",
        targetPinyin = "Dōngxi hǎo, búguò yǒudiǎn guì.",
        wordChips = listOf("有点:yǒudiǎn", "东西:Dōngxi", "贵。:guì.", "不过:búguò", "好，:hǎo,"),
        correctAnswer = "东西,好，,不过,有点,贵。",
        illustrationRes = 0,
        audioToSpeak = "东西好，不过有点贵。"
    ),

    Exercise(
        id = "u103_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat sibuk, namun sangat gembira.",
        targetHanzi = "他很 忙， 却 很 开心。",
        targetPinyin = "Tāhěn máng, què hěn kāixīn.",
        wordChips = listOf("很:hěn", "却:què", "开心。:kāixīn.", "忙，:máng,", "他很:Tāhěn"),
        correctAnswer = "他很,忙，,却,很,开心。",
        audioToSpeak = "他很忙，却很开心。"
    )
)

val bab103Stage2Part2Exercises = listOf(
    Exercise(
        id = "u103_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "却",
        targetPinyin = "què",
        targetTranslation = "Namun / padahal",
        correctAnswer = "Namun / padahal",
        audioToSpeak = "却",
        pictureOptions = listOf(
            PictureOption("u103_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u103_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u103_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u103_s2_p2_opt1_1", "Namun / padahal", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u103_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "然而",
        targetPinyin = "rán'ér",
        targetTranslation = "Namun / akan tetapi",
        correctAnswer = "Namun / akan tetapi",
        audioToSpeak = "然而",
        pictureOptions = listOf(
            PictureOption("u103_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u103_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u103_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u103_s2_p2_opt2_1", "Namun / akan tetapi", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u103_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不过",
        targetPinyin = "búguò",
        targetTranslation = "Namun / hanya saja",
        correctAnswer = "Namun / hanya saja",
        audioToSpeak = "不过",
        pictureOptions = listOf(
            PictureOption("u103_s2_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u103_s2_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u103_s2_p2_q3_pc1_opt4", "Namun / hanya saja", "", R.drawable.art_etq_gift, true),
            PictureOption("u103_s2_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u103_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s2_p2_m3_1", "不过", "búguò", "Namun / hanya saja"),
            MatchPairItem("u103_s2_p2_m3_2", "却", "què", "Namun / padahal"),
            MatchPairItem("u103_s2_p2_m3_3", "然而", "rán'ér", "Namun / akan tetapi")
        )
    ),

    Exercise(
        id = "u103_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Namun / padahal",
        sentenceWithBlank = "却 (________)",
        targetHanzi = "却",
        targetPinyin = "què",
        correctAnswer = "que",
        keyboardKeys = listOf("q", "u", "e", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "却"
    ),

    Exercise(
        id = "u103_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Namun / akan tetapi",
        sentenceWithBlank = "然而 (________)",
        targetHanzi = "然而",
        targetPinyin = "rán'ér",
        correctAnswer = "raner",
        keyboardKeys = listOf("r", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "然而"
    ),

    Exercise(
        id = "u103_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 去， 然而 没有 时间。",
        targetPinyin = "Wǒ xiǎng qù, rán'ér méiyǒu shíjiān.",
        targetTranslation = "Aku ingin pergi, akan tetapi tidak punya waktu.",
        correctAnswer = "Aku ingin pergi, akan tetapi tidak punya waktu.",
        audioToSpeak = "我想去，然而没有时间。",
        options = listOf(
            "Aku ingin pergi, akan tetapi tidak punya waktu.",
            "Dia sudah belajar lama, padahal masih belum bisa.",
            "Aku membeli satu helai yang lain.",
            "Dia pintar dan juga sangat giat."
        )
    ),

    Exercise(
        id = "u103_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 学 很久， 却 还 不会。",
        targetPinyin = "Tā xué hěnjiǔ, què hái búhuì.",
        targetTranslation = "Dia sudah belajar lama, padahal masih belum bisa.",
        correctAnswer = "Dia sudah belajar lama, padahal masih belum bisa.",
        illustrationRes = 0,
        audioToSpeak = "她学很久，却还不会。",
        options = listOf(
            "Dia sudah belajar lama, padahal masih belum bisa.",
            "Aku suka menyanyi, selain itu juga melukis.",
            "Selain itu, aku juga sedang belajar bahasa Inggris.",
            "Cepat jalan, jika tidak akan terlambat."
        )
    ),

    Exercise(
        id = "u103_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku ingin pergi, akan tetapi tidak punya waktu.",
        targetHanzi = "我 想 去， 然而 没有 时间。",
        targetPinyin = "Wǒ xiǎng qù, rán'ér méiyǒu shíjiān.",
        wordChips = listOf("没有:méiyǒu", "然而:rán'ér", "去，:qù,", "想:xiǎng", "我:Wǒ", "时间。:shíjiān."),
        correctAnswer = "我,想,去，,然而,没有,时间。",
        illustrationRes = 0,
        audioToSpeak = "我想去，然而没有时间。"
    ),

    Exercise(
        id = "u103_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sudah belajar lama, padahal masih belum bisa.",
        targetHanzi = "她 学 很久， 却 还 不会。",
        targetPinyin = "Tā xué hěnjiǔ, què hái búhuì.",
        wordChips = listOf("还:hái", "很久，:hěnjiǔ,", "却:què", "不会。:búhuì.", "她:Tā", "学:xué"),
        correctAnswer = "她,学,很久，,却,还,不会。",
        audioToSpeak = "她学很久，却还不会。"
    )
)
