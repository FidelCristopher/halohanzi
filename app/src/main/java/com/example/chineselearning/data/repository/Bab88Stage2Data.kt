package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage2Part1Exercises = listOf(
    Exercise(
        id = "u88_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "少吃一点零食。",
        targetPinyin = "Shǎo chī yìdiǎn língshí.",
        targetTranslation = "Kurangi makan camilan sedikit.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("零食。:língshí.", "吃:chī", "少:Shǎo", "一点:yìdiǎn"),
        correctAnswer = "少,吃,一点,零食。",
        audioToSpeak = "少吃一点零食。"
    ),
    Exercise(
        id = "u88_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这碗汤很热。",
        targetPinyin = "Zhè wǎn tāng hěn rè.",
        targetTranslation = "Semangkuk sup ini sangat panas.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "汤:tāng", "这:Zhè", "碗:wǎn", "热。:rè."),
        correctAnswer = "这,碗,汤,很,热。",
        audioToSpeak = "这碗汤很热。"
    ),
    Exercise(
        id = "u88_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "少吃一点零食。",
        targetPinyin = "Shǎo chī yìdiǎn língshí.",
        targetTranslation = "Kurangi makan camilan sedikit.",
        sentenceWithBlank = "____ 吃 一点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("少:Shǎo", "零食。:língshí.", "吃:chī", "一点:yìdiǎn"),
        correctAnswer = "少,零食。",
        audioToSpeak = "少吃一点零食。"
    ),
    Exercise(
        id = "u88_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这碗汤很热。",
        targetPinyin = "Zhè wǎn tāng hěn rè.",
        targetTranslation = "Semangkuk sup ini sangat panas.",
        sentenceWithBlank = "____ 碗 汤 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "热。:rè.", "很:hěn", "汤:tāng"),
        correctAnswer = "这,热。",
        audioToSpeak = "这碗汤很热。"
    ),
    Exercise(
        id = "u88_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零食",
        targetPinyin = "língshí",
        targetTranslation = "Camilan / snack",
        correctAnswer = "Camilan / snack",
        audioToSpeak = "零食",
        pictureOptions = listOf(
            PictureOption("u88_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u88_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u88_s2_p1_opt1_1", "Camilan / snack", "", R.drawable.art_food_bread, true),
            PictureOption("u88_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u88_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汤",
        targetPinyin = "tāng",
        targetTranslation = "Sup / kuah",
        correctAnswer = "Sup / kuah",
        audioToSpeak = "汤",
        pictureOptions = listOf(
            PictureOption("u88_s2_p1_opt2_1", "Sup / kuah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u88_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u88_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u88_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u88_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西红柿",
        targetPinyin = "xīhóngshì",
        targetTranslation = "Tomat",
        correctAnswer = "Tomat",
        audioToSpeak = "西红柿",
        pictureOptions = listOf(
            PictureOption("u88_s2_p1_q3_pc1_opt4", "Tomat", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u88_s2_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u88_s2_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u88_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u88_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s2_p1_m3_1", "零食", "língshí", "Camilan / snack"),
            MatchPairItem("u88_s2_p1_m3_2", "汤", "tāng", "Sup / kuah"),
            MatchPairItem("u88_s2_p1_m3_3", "西红柿", "xīhóngshì", "Tomat")
        )
    ),

    Exercise(
        id = "u88_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Camilan / snack",
        sentenceWithBlank = "零食 (________)",
        targetHanzi = "零食",
        targetPinyin = "língshí",
        correctAnswer = "lingshi",
        keyboardKeys = listOf("l", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "m"),
        audioToSpeak = "零食"
    ),

    Exercise(
        id = "u88_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sup / kuah",
        sentenceWithBlank = "汤 (________)",
        targetHanzi = "汤",
        targetPinyin = "tāng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "汤"
    ),

    Exercise(
        id = "u88_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "少 吃 一点 零食。",
        targetPinyin = "Shǎo chī yìdiǎn língshí.",
        targetTranslation = "Kurangi makan camilan sedikit.",
        correctAnswer = "Kurangi makan camilan sedikit.",
        audioToSpeak = "少吃一点零食。",
        options = listOf(
            "Kurangi makan camilan sedikit.",
            "Ibu membuat sup tomat dan telur.",
            "Saya membeli beberapa tomat segar.",
            "Kami makan daging panggang bersama."
        )
    ),

    Exercise(
        id = "u88_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 碗 汤 很 热。",
        targetPinyin = "Zhè wǎn tāng hěn rè.",
        targetTranslation = "Semangkuk sup ini sangat panas.",
        correctAnswer = "Semangkuk sup ini sangat panas.",
        illustrationRes = 0,
        audioToSpeak = "这碗汤很热。",
        options = listOf(
            "Semangkuk sup ini sangat panas.",
            "Potongan daging ini masih mentah.",
            "Ayah suka minum anggur merah.",
            "Ibu sedang memanggang roti di dapur."
        )
    ),

    Exercise(
        id = "u88_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kurangi makan camilan sedikit.",
        targetHanzi = "少 吃 一点 零食。",
        targetPinyin = "Shǎo chī yìdiǎn língshí.",
        wordChips = listOf("零食。:língshí.", "吃:chī", "少:Shǎo", "一点:yìdiǎn"),
        correctAnswer = "少,吃,一点,零食。",
        illustrationRes = 0,
        audioToSpeak = "少吃一点零食。"
    ),

    Exercise(
        id = "u88_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semangkuk sup ini sangat panas.",
        targetHanzi = "这 碗 汤 很 热。",
        targetPinyin = "Zhè wǎn tāng hěn rè.",
        wordChips = listOf("很:hěn", "汤:tāng", "这:Zhè", "碗:wǎn", "热。:rè."),
        correctAnswer = "这,碗,汤,很,热。",
        audioToSpeak = "这碗汤很热。"
    )
)

val bab88Stage2Part2Exercises = listOf(
    Exercise(
        id = "u88_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汤",
        targetPinyin = "tāng",
        targetTranslation = "Sup / kuah",
        correctAnswer = "Sup / kuah",
        audioToSpeak = "汤",
        pictureOptions = listOf(
            PictureOption("u88_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u88_s2_p2_opt1_1", "Sup / kuah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u88_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u88_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u88_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西红柿",
        targetPinyin = "xīhóngshì",
        targetTranslation = "Tomat",
        correctAnswer = "Tomat",
        audioToSpeak = "西红柿",
        pictureOptions = listOf(
            PictureOption("u88_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u88_s2_p2_opt2_1", "Tomat", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u88_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u88_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u88_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零食",
        targetPinyin = "língshí",
        targetTranslation = "Camilan / snack",
        correctAnswer = "Camilan / snack",
        audioToSpeak = "零食",
        pictureOptions = listOf(
            PictureOption("u88_s2_p2_q3_pc1_opt2", "Camilan / snack", "", R.drawable.art_food_bread, true),
            PictureOption("u88_s2_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u88_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u88_s2_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u88_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s2_p2_m3_1", "零食", "língshí", "Camilan / snack"),
            MatchPairItem("u88_s2_p2_m3_2", "汤", "tāng", "Sup / kuah"),
            MatchPairItem("u88_s2_p2_m3_3", "西红柿", "xīhóngshì", "Tomat")
        )
    ),

    Exercise(
        id = "u88_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sup / kuah",
        sentenceWithBlank = "汤 (________)",
        targetHanzi = "汤",
        targetPinyin = "tāng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "汤"
    ),

    Exercise(
        id = "u88_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tomat",
        sentenceWithBlank = "西红柿 (________)",
        targetHanzi = "西红柿",
        targetPinyin = "xīhóngshì",
        correctAnswer = "xihongshi",
        keyboardKeys = listOf("x", "i", "h", "o", "n", "g", "s", "a", "e", "u", "t", "l"),
        audioToSpeak = "西红柿"
    ),

    Exercise(
        id = "u88_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 做 了 西红柿 鸡蛋 汤。",
        targetPinyin = "Māma zuò le xīhóngshì jīdàn tāng.",
        targetTranslation = "Ibu membuat sup tomat dan telur.",
        correctAnswer = "Ibu membuat sup tomat dan telur.",
        audioToSpeak = "妈妈做了西红柿鸡蛋汤。",
        options = listOf(
            "Ibu membuat sup tomat dan telur.",
            "Saya membeli beberapa tomat segar.",
            "Kami makan daging panggang bersama.",
            "Potongan daging ini masih mentah."
        )
    ),

    Exercise(
        id = "u88_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 买 了 一些 新鲜 西红柿。",
        targetPinyin = "Wǒ mǎi le yìxiē xīnxiān xīhóngshì.",
        targetTranslation = "Saya membeli beberapa tomat segar.",
        correctAnswer = "Saya membeli beberapa tomat segar.",
        illustrationRes = 0,
        audioToSpeak = "我买了一些新鲜西红柿。",
        options = listOf(
            "Saya membeli beberapa tomat segar.",
            "Ayah suka minum anggur merah.",
            "Ibu sedang memanggang roti di dapur.",
            "Masakan ini rasanya sangat enak."
        )
    ),

    Exercise(
        id = "u88_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membuat sup tomat dan telur.",
        targetHanzi = "妈妈 做 了 西红柿 鸡蛋 汤。",
        targetPinyin = "Māma zuò le xīhóngshì jīdàn tāng.",
        wordChips = listOf("了:le", "鸡蛋:jīdàn", "做:zuò", "汤。:tāng.", "西红柿:xīhóngshì", "妈妈:Māma"),
        correctAnswer = "妈妈,做,了,西红柿,鸡蛋,汤。",
        illustrationRes = 0,
        audioToSpeak = "妈妈做了西红柿鸡蛋汤。"
    ),

    Exercise(
        id = "u88_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membeli beberapa tomat segar.",
        targetHanzi = "我 买 了 一些 新鲜 西红柿。",
        targetPinyin = "Wǒ mǎi le yìxiē xīnxiān xīhóngshì.",
        wordChips = listOf("一些:yìxiē", "了:le", "新鲜:xīnxiān", "西红柿。:xīhóngshì.", "我:Wǒ", "买:mǎi"),
        correctAnswer = "我,买,了,一些,新鲜,西红柿。",
        audioToSpeak = "我买了一些新鲜西红柿。"
    )
)
