package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage5Part1Exercises = listOf(
    Exercise(
        id = "u88_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个菜太辣了。",
        targetPinyin = "Zhège cài tài là le.",
        targetTranslation = "Masakan ini terlalu pedas.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "这个:Zhège", "太:tài", "辣:là", "菜:cài"),
        correctAnswer = "这个,菜,太,辣,了。",
        audioToSpeak = "这个菜太辣了。"
    ),
    Exercise(
        id = "u88_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这杯咖啡有点苦。",
        targetPinyin = "Zhè bēi kāfēi yǒudiǎn kǔ.",
        targetTranslation = "Secangkir kopi ini agak pahit.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "咖啡:kāfēi", "杯:bēi", "有点:yǒudiǎn", "苦。:kǔ."),
        correctAnswer = "这,杯,咖啡,有点,苦。",
        audioToSpeak = "这杯咖啡有点苦。"
    ),
    Exercise(
        id = "u88_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个菜太辣了。",
        targetPinyin = "Zhège cài tài là le.",
        targetTranslation = "Masakan ini terlalu pedas.",
        sentenceWithBlank = "____ 菜 太 辣 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "了。:le.", "太:tài", "辣:là"),
        correctAnswer = "这个,了。",
        audioToSpeak = "这个菜太辣了。"
    ),
    Exercise(
        id = "u88_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这杯咖啡有点苦。",
        targetPinyin = "Zhè bēi kāfēi yǒudiǎn kǔ.",
        targetTranslation = "Secangkir kopi ini agak pahit.",
        sentenceWithBlank = "____ 杯 咖啡 有点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "苦。:kǔ.", "咖啡:kāfēi", "杯:bēi"),
        correctAnswer = "这,苦。",
        audioToSpeak = "这杯咖啡有点苦。"
    ),
    Exercise(
        id = "u88_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辣",
        targetPinyin = "là",
        targetTranslation = "Pedas",
        correctAnswer = "Pedas",
        audioToSpeak = "辣",
        pictureOptions = listOf(
            PictureOption("u88_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u88_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u88_s5_p1_opt1_1", "Pedas", "", R.drawable.art_food_restaurant, true),
            PictureOption("u88_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u88_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸",
        targetPinyin = "suān",
        targetTranslation = "Asam",
        correctAnswer = "Asam",
        audioToSpeak = "酸",
        pictureOptions = listOf(
            PictureOption("u88_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u88_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u88_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u88_s5_p1_opt2_1", "Asam", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u88_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "苦",
        targetPinyin = "kǔ",
        targetTranslation = "Pahit",
        correctAnswer = "Pahit",
        audioToSpeak = "苦",
        pictureOptions = listOf(
            PictureOption("u88_s5_p1_q3_pc1_opt3", "Pahit", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u88_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u88_s5_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u88_s5_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u88_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s5_p1_m3_1", "辣", "là", "Pedas"),
            MatchPairItem("u88_s5_p1_m3_2", "酸", "suān", "Asam"),
            MatchPairItem("u88_s5_p1_m3_3", "苦", "kǔ", "Pahit")
        )
    ),

    Exercise(
        id = "u88_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pedas",
        sentenceWithBlank = "辣 (________)",
        targetHanzi = "辣",
        targetPinyin = "là",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "辣"
    ),

    Exercise(
        id = "u88_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Asam",
        sentenceWithBlank = "酸 (________)",
        targetHanzi = "酸",
        targetPinyin = "suān",
        correctAnswer = "suan",
        keyboardKeys = listOf("s", "u", "a", "n", "e", "i", "o", "g", "h", "t", "l", "m"),
        audioToSpeak = "酸"
    ),

    Exercise(
        id = "u88_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 菜 太 辣 了。",
        targetPinyin = "Zhège cài tài là le.",
        targetTranslation = "Masakan ini terlalu pedas.",
        correctAnswer = "Masakan ini terlalu pedas.",
        audioToSpeak = "这个菜太辣了。",
        options = listOf(
            "Masakan ini terlalu pedas.",
            "Ibu sedang memanggang roti di dapur.",
            "Masakan ini rasanya sangat enak.",
            "Nasinya sungguh harum!"
        )
    ),

    Exercise(
        id = "u88_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 杯 咖啡 有点 苦。",
        targetPinyin = "Zhè bēi kāfēi yǒudiǎn kǔ.",
        targetTranslation = "Secangkir kopi ini agak pahit.",
        correctAnswer = "Secangkir kopi ini agak pahit.",
        illustrationRes = 0,
        audioToSpeak = "这杯咖啡有点苦。",
        options = listOf(
            "Secangkir kopi ini agak pahit.",
            "Jeruk ini asam sekaligus manis.",
            "Apakah kamu biasanya bisa makan pedas?",
            "Sup ini terlalu asin."
        )
    ),

    Exercise(
        id = "u88_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan ini terlalu pedas.",
        targetHanzi = "这个 菜 太 辣 了。",
        targetPinyin = "Zhège cài tài là le.",
        wordChips = listOf("了。:le.", "这个:Zhège", "太:tài", "辣:là", "菜:cài"),
        correctAnswer = "这个,菜,太,辣,了。",
        illustrationRes = 0,
        audioToSpeak = "这个菜太辣了。"
    ),

    Exercise(
        id = "u88_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Secangkir kopi ini agak pahit.",
        targetHanzi = "这 杯 咖啡 有点 苦。",
        targetPinyin = "Zhè bēi kāfēi yǒudiǎn kǔ.",
        wordChips = listOf("这:Zhè", "咖啡:kāfēi", "杯:bēi", "有点:yǒudiǎn", "苦。:kǔ."),
        correctAnswer = "这,杯,咖啡,有点,苦。",
        audioToSpeak = "这杯咖啡有点苦。"
    )
)

val bab88Stage5Part2Exercises = listOf(
    Exercise(
        id = "u88_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸",
        targetPinyin = "suān",
        targetTranslation = "Asam",
        correctAnswer = "Asam",
        audioToSpeak = "酸",
        pictureOptions = listOf(
            PictureOption("u88_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u88_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u88_s5_p2_opt1_1", "Asam", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u88_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u88_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "苦",
        targetPinyin = "kǔ",
        targetTranslation = "Pahit",
        correctAnswer = "Pahit",
        audioToSpeak = "苦",
        pictureOptions = listOf(
            PictureOption("u88_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u88_s5_p2_opt2_1", "Pahit", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u88_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u88_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u88_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辣",
        targetPinyin = "là",
        targetTranslation = "Pedas",
        correctAnswer = "Pedas",
        audioToSpeak = "辣",
        pictureOptions = listOf(
            PictureOption("u88_s5_p2_q3_pc1_opt3", "Pedas", "", R.drawable.art_food_restaurant, true),
            PictureOption("u88_s5_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u88_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u88_s5_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u88_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s5_p2_m3_1", "辣", "là", "Pedas"),
            MatchPairItem("u88_s5_p2_m3_2", "酸", "suān", "Asam"),
            MatchPairItem("u88_s5_p2_m3_3", "苦", "kǔ", "Pahit")
        )
    ),

    Exercise(
        id = "u88_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Asam",
        sentenceWithBlank = "酸 (________)",
        targetHanzi = "酸",
        targetPinyin = "suān",
        correctAnswer = "suan",
        keyboardKeys = listOf("s", "u", "a", "n", "e", "i", "o", "g", "h", "t", "l", "m"),
        audioToSpeak = "酸"
    ),

    Exercise(
        id = "u88_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pahit",
        sentenceWithBlank = "苦 (________)",
        targetHanzi = "苦",
        targetPinyin = "kǔ",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "苦"
    ),

    Exercise(
        id = "u88_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 橘子 又 酸 又 甜。",
        targetPinyin = "Zhège júzi yòu suān yòu tián.",
        targetTranslation = "Jeruk ini asam sekaligus manis.",
        correctAnswer = "Jeruk ini asam sekaligus manis.",
        audioToSpeak = "这个橘子又酸又甜。",
        options = listOf(
            "Jeruk ini asam sekaligus manis.",
            "Masakan ini rasanya sangat enak.",
            "Nasinya sungguh harum!",
            "Saya paling suka kue rasa stroberi."
        )
    ),

    Exercise(
        id = "u88_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 平时 能 吃 辣 吗？",
        targetPinyin = "Nǐ píngshí néng chī là ma?",
        targetTranslation = "Apakah kamu biasanya bisa makan pedas?",
        correctAnswer = "Apakah kamu biasanya bisa makan pedas?",
        illustrationRes = 0,
        audioToSpeak = "你平时能吃辣吗？",
        options = listOf(
            "Apakah kamu biasanya bisa makan pedas?",
            "Jeruk ini asam sekaligus manis.",
            "Sup ini terlalu asin.",
            "Sup ikannya sangat gurih."
        )
    ),

    Exercise(
        id = "u88_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jeruk ini asam sekaligus manis.",
        targetHanzi = "这个 橘子 又 酸 又 甜。",
        targetPinyin = "Zhège júzi yòu suān yòu tián.",
        wordChips = listOf("橘子:júzi", "这个:Zhège", "甜。:tián.", "又:yòu", "又:yòu", "酸:suān"),
        correctAnswer = "这个,橘子,又,酸,又,甜。",
        illustrationRes = 0,
        audioToSpeak = "这个橘子又酸又甜。"
    ),

    Exercise(
        id = "u88_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu biasanya bisa makan pedas?",
        targetHanzi = "你 平时 能 吃 辣 吗？",
        targetPinyin = "Nǐ píngshí néng chī là ma?",
        wordChips = listOf("吗？:ma?", "你:Nǐ", "能:néng", "吃:chī", "平时:píngshí", "辣:là"),
        correctAnswer = "你,平时,能,吃,辣,吗？",
        audioToSpeak = "你平时能吃辣吗？"
    )
)
