package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage4Part1Exercises = listOf(
    Exercise(
        id = "u88_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道菜味道很好。",
        targetPinyin = "Zhèdào cài wèidào hěn hǎo.",
        targetTranslation = "Masakan ini rasanya sangat enak.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好。:hǎo.", "很:hěn", "这道:Zhèdào", "菜:cài", "味道:wèidào"),
        correctAnswer = "这道,菜,味道,很,好。",
        audioToSpeak = "这道菜味道很好。"
    ),
    Exercise(
        id = "u88_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "米饭真香啊！",
        targetPinyin = "Mǐfàn zhēn xiāng a!",
        targetTranslation = "Nasinya sungguh harum!",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("啊！:a!", "香:xiāng", "米饭:Mǐfàn", "真:zhēn"),
        correctAnswer = "米饭,真,香,啊！",
        audioToSpeak = "米饭真香啊！"
    ),
    Exercise(
        id = "u88_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道菜味道很好。",
        targetPinyin = "Zhèdào cài wèidào hěn hǎo.",
        targetTranslation = "Masakan ini rasanya sangat enak.",
        sentenceWithBlank = "____ 菜 味道 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这道:Zhèdào", "好。:hǎo.", "很:hěn", "菜:cài"),
        correctAnswer = "这道,好。",
        audioToSpeak = "这道菜味道很好。"
    ),
    Exercise(
        id = "u88_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "米饭真香啊！",
        targetPinyin = "Mǐfàn zhēn xiāng a!",
        targetTranslation = "Nasinya sungguh harum!",
        sentenceWithBlank = "____ 真 香 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("米饭:Mǐfàn", "啊！:a!", "香:xiāng", "真:zhēn"),
        correctAnswer = "米饭,啊！",
        audioToSpeak = "米饭真香啊！"
    ),
    Exercise(
        id = "u88_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "味",
        targetPinyin = "wèi",
        targetTranslation = "Cita rasa",
        correctAnswer = "Cita rasa",
        audioToSpeak = "味",
        pictureOptions = listOf(
            PictureOption("u88_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u88_s4_p1_opt1_1", "Cita rasa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u88_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u88_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u88_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "味道",
        targetPinyin = "wèidào",
        targetTranslation = "Rasa / aroma",
        correctAnswer = "Rasa / aroma",
        audioToSpeak = "味道",
        pictureOptions = listOf(
            PictureOption("u88_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u88_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u88_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u88_s4_p1_opt2_1", "Rasa / aroma", "", R.drawable.art_body_nose, true)
        )
    ),

    Exercise(
        id = "u88_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香",
        targetPinyin = "xiāng",
        targetTranslation = "Harum / wangi",
        correctAnswer = "Harum / wangi",
        audioToSpeak = "香",
        pictureOptions = listOf(
            PictureOption("u88_s4_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u88_s4_p1_q3_pc1_opt2", "Harum / wangi", "", R.drawable.art_body_nose, true),
            PictureOption("u88_s4_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u88_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u88_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s4_p1_m3_1", "味", "wèi", "Cita rasa"),
            MatchPairItem("u88_s4_p1_m3_2", "味道", "wèidào", "Rasa / aroma"),
            MatchPairItem("u88_s4_p1_m3_3", "香", "xiāng", "Harum / wangi")
        )
    ),

    Exercise(
        id = "u88_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cita rasa",
        sentenceWithBlank = "味 (________)",
        targetHanzi = "味",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "味"
    ),

    Exercise(
        id = "u88_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rasa / aroma",
        sentenceWithBlank = "味道 (________)",
        targetHanzi = "味道",
        targetPinyin = "wèidào",
        correctAnswer = "weidao",
        keyboardKeys = listOf("w", "e", "i", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "味道"
    ),

    Exercise(
        id = "u88_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这道 菜 味道 很 好。",
        targetPinyin = "Zhèdào cài wèidào hěn hǎo.",
        targetTranslation = "Masakan ini rasanya sangat enak.",
        correctAnswer = "Masakan ini rasanya sangat enak.",
        audioToSpeak = "这道菜味道很好。",
        options = listOf(
            "Masakan ini rasanya sangat enak.",
            "Potongan daging ini masih mentah.",
            "Ayah suka minum anggur merah.",
            "Ibu sedang memanggang roti di dapur."
        )
    ),

    Exercise(
        id = "u88_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "米饭 真 香 啊！",
        targetPinyin = "Mǐfàn zhēn xiāng a!",
        targetTranslation = "Nasinya sungguh harum!",
        correctAnswer = "Nasinya sungguh harum!",
        illustrationRes = 0,
        audioToSpeak = "米饭真香啊！",
        options = listOf(
            "Nasinya sungguh harum!",
            "Dari dapur tercium aroma harum.",
            "Masakan ini terlalu pedas.",
            "Secangkir kopi ini agak pahit."
        )
    ),

    Exercise(
        id = "u88_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan ini rasanya sangat enak.",
        targetHanzi = "这道 菜 味道 很 好。",
        targetPinyin = "Zhèdào cài wèidào hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "很:hěn", "这道:Zhèdào", "菜:cài", "味道:wèidào"),
        correctAnswer = "这道,菜,味道,很,好。",
        illustrationRes = 0,
        audioToSpeak = "这道菜味道很好。"
    ),

    Exercise(
        id = "u88_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nasinya sungguh harum!",
        targetHanzi = "米饭 真 香 啊！",
        targetPinyin = "Mǐfàn zhēn xiāng a!",
        wordChips = listOf("啊！:a!", "香:xiāng", "米饭:Mǐfàn", "真:zhēn"),
        correctAnswer = "米饭,真,香,啊！",
        audioToSpeak = "米饭真香啊！"
    )
)

val bab88Stage4Part2Exercises = listOf(
    Exercise(
        id = "u88_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "味道",
        targetPinyin = "wèidào",
        targetTranslation = "Rasa / aroma",
        correctAnswer = "Rasa / aroma",
        audioToSpeak = "味道",
        pictureOptions = listOf(
            PictureOption("u88_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u88_s4_p2_opt1_1", "Rasa / aroma", "", R.drawable.art_body_nose, true),
            PictureOption("u88_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u88_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香",
        targetPinyin = "xiāng",
        targetTranslation = "Harum / wangi",
        correctAnswer = "Harum / wangi",
        audioToSpeak = "香",
        pictureOptions = listOf(
            PictureOption("u88_s4_p2_opt2_1", "Harum / wangi", "", R.drawable.art_body_nose, true),
            PictureOption("u88_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u88_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u88_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u88_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "味",
        targetPinyin = "wèi",
        targetTranslation = "Cita rasa",
        correctAnswer = "Cita rasa",
        audioToSpeak = "味",
        pictureOptions = listOf(
            PictureOption("u88_s4_p2_q3_pc1_opt4", "Cita rasa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u88_s4_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u88_s4_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u88_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u88_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s4_p2_m3_1", "味", "wèi", "Cita rasa"),
            MatchPairItem("u88_s4_p2_m3_2", "味道", "wèidào", "Rasa / aroma"),
            MatchPairItem("u88_s4_p2_m3_3", "香", "xiāng", "Harum / wangi")
        )
    ),

    Exercise(
        id = "u88_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rasa / aroma",
        sentenceWithBlank = "味道 (________)",
        targetHanzi = "味道",
        targetPinyin = "wèidào",
        correctAnswer = "weidao",
        keyboardKeys = listOf("w", "e", "i", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "味道"
    ),

    Exercise(
        id = "u88_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harum / wangi",
        sentenceWithBlank = "香 (________)",
        targetHanzi = "香",
        targetPinyin = "xiāng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "香"
    ),

    Exercise(
        id = "u88_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最 喜欢 草莓 味 蛋糕。",
        targetPinyin = "Wǒ zuì xǐhuan cǎoméi wèi dàngāo.",
        targetTranslation = "Saya paling suka kue rasa stroberi.",
        correctAnswer = "Saya paling suka kue rasa stroberi.",
        audioToSpeak = "我最喜欢草莓味蛋糕。",
        options = listOf(
            "Saya paling suka kue rasa stroberi.",
            "Ayah suka minum anggur merah.",
            "Ibu sedang memanggang roti di dapur.",
            "Masakan ini rasanya sangat enak."
        )
    ),

    Exercise(
        id = "u88_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "厨房 里 飘 来 香 味。",
        targetPinyin = "Chúfáng lǐ piāo lái xiāng wèi.",
        targetTranslation = "Dari dapur tercium aroma harum.",
        correctAnswer = "Dari dapur tercium aroma harum.",
        illustrationRes = 0,
        audioToSpeak = "厨房里飘来香味。",
        options = listOf(
            "Dari dapur tercium aroma harum.",
            "Masakan ini terlalu pedas.",
            "Secangkir kopi ini agak pahit.",
            "Jeruk ini asam sekaligus manis."
        )
    ),

    Exercise(
        id = "u88_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya paling suka kue rasa stroberi.",
        targetHanzi = "我 最 喜欢 草莓 味 蛋糕。",
        targetPinyin = "Wǒ zuì xǐhuan cǎoméi wèi dàngāo.",
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "草莓:cǎoméi", "蛋糕。:dàngāo.", "味:wèi", "最:zuì"),
        correctAnswer = "我,最,喜欢,草莓,味,蛋糕。",
        illustrationRes = 0,
        audioToSpeak = "我最喜欢草莓味蛋糕。"
    ),

    Exercise(
        id = "u88_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari dapur tercium aroma harum.",
        targetHanzi = "厨房 里 飘 来 香 味。",
        targetPinyin = "Chúfáng lǐ piāo lái xiāng wèi.",
        wordChips = listOf("香:xiāng", "味。:wèi.", "来:lái", "厨房:Chúfáng", "飘:piāo", "里:lǐ"),
        correctAnswer = "厨房,里,飘,来,香,味。",
        audioToSpeak = "厨房里飘来香味。"
    )
)
