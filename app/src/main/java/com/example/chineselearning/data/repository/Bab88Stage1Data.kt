package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage1Part1Exercises = listOf(
    Exercise(
        id = "u88_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很喜欢吃中餐。",
        targetPinyin = "Wǒ hěn xǐhuan chī zhōngcān.",
        targetTranslation = "Saya sangat suka makan masakan Tionghoa.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("中餐。:zhōngcān.", "喜欢:xǐhuan", "很:hěn", "我:Wǒ", "吃:chī"),
        correctAnswer = "我,很,喜欢,吃,中餐。",
        audioToSpeak = "我很喜欢吃中餐。"
    ),
    Exercise(
        id = "u88_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的小吃很好吃。",
        targetPinyin = "Zhèlǐ de xiǎochī hěn hǎochī.",
        targetTranslation = "Jajanan di sini sangat enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "小吃:xiǎochī", "很:hěn", "这里:Zhèlǐ", "好吃。:hǎochī."),
        correctAnswer = "这里,的,小吃,很,好吃。",
        audioToSpeak = "这里的小吃很好吃。"
    ),
    Exercise(
        id = "u88_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很喜欢吃中餐。",
        targetPinyin = "Wǒ hěn xǐhuan chī zhōngcān.",
        targetTranslation = "Saya sangat suka makan masakan Tionghoa.",
        sentenceWithBlank = "____ 很 喜欢 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "中餐。:zhōngcān.", "喜欢:xǐhuan", "很:hěn"),
        correctAnswer = "我,中餐。",
        audioToSpeak = "我很喜欢吃中餐。"
    ),
    Exercise(
        id = "u88_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的小吃很好吃。",
        targetPinyin = "Zhèlǐ de xiǎochī hěn hǎochī.",
        targetTranslation = "Jajanan di sini sangat enak.",
        sentenceWithBlank = "____ 的 小吃 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "好吃。:hǎochī.", "的:de", "小吃:xiǎochī"),
        correctAnswer = "这里,好吃。",
        audioToSpeak = "这里的小吃很好吃。"
    ),
    Exercise(
        id = "u88_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美食",
        targetPinyin = "měishí",
        targetTranslation = "Kuliner lezat",
        correctAnswer = "Kuliner lezat",
        audioToSpeak = "美食",
        pictureOptions = listOf(
            PictureOption("u88_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u88_s1_p1_opt1_1", "Kuliner lezat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u88_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u88_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中餐",
        targetPinyin = "zhōngcān",
        targetTranslation = "Masakan Tionghoa",
        correctAnswer = "Masakan Tionghoa",
        audioToSpeak = "中餐",
        pictureOptions = listOf(
            PictureOption("u88_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u88_s1_p1_opt2_1", "Masakan Tionghoa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u88_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u88_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u88_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小吃",
        targetPinyin = "xiǎochī",
        targetTranslation = "Jajanan / camilan",
        correctAnswer = "Jajanan / camilan",
        audioToSpeak = "小吃",
        pictureOptions = listOf(
            PictureOption("u88_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u88_s1_p1_q3_pc1_opt1", "Jajanan / camilan", "", R.drawable.art_food_bread, true),
            PictureOption("u88_s1_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u88_s1_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u88_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s1_p1_m3_1", "美食", "měishí", "Kuliner lezat"),
            MatchPairItem("u88_s1_p1_m3_2", "中餐", "zhōngcān", "Masakan Tionghoa"),
            MatchPairItem("u88_s1_p1_m3_3", "小吃", "xiǎochī", "Jajanan / camilan")
        )
    ),

    Exercise(
        id = "u88_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kuliner lezat",
        sentenceWithBlank = "美食 (________)",
        targetHanzi = "美食",
        targetPinyin = "měishí",
        correctAnswer = "meishi",
        keyboardKeys = listOf("m", "e", "i", "s", "h", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "美食"
    ),

    Exercise(
        id = "u88_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masakan Tionghoa",
        sentenceWithBlank = "中餐 (________)",
        targetHanzi = "中餐",
        targetPinyin = "zhōngcān",
        correctAnswer = "zhongcan",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "c", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "中餐"
    ),

    Exercise(
        id = "u88_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 吃 中餐。",
        targetPinyin = "Wǒ hěn xǐhuan chī zhōngcān.",
        targetTranslation = "Saya sangat suka makan masakan Tionghoa.",
        correctAnswer = "Saya sangat suka makan masakan Tionghoa.",
        audioToSpeak = "我很喜欢吃中餐。",
        options = listOf(
            "Saya sangat suka makan masakan Tionghoa.",
            "Kurangi makan camilan sedikit.",
            "Semangkuk sup ini sangat panas.",
            "Ibu membuat sup tomat dan telur."
        )
    ),

    Exercise(
        id = "u88_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 的 小吃 很 好吃。",
        targetPinyin = "Zhèlǐ de xiǎochī hěn hǎochī.",
        targetTranslation = "Jajanan di sini sangat enak.",
        correctAnswer = "Jajanan di sini sangat enak.",
        illustrationRes = 0,
        audioToSpeak = "这里的小吃很好吃。",
        options = listOf(
            "Jajanan di sini sangat enak.",
            "Ibu membuat sup tomat dan telur.",
            "Saya membeli beberapa tomat segar.",
            "Kami makan daging panggang bersama."
        )
    ),

    Exercise(
        id = "u88_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat suka makan masakan Tionghoa.",
        targetHanzi = "我 很 喜欢 吃 中餐。",
        targetPinyin = "Wǒ hěn xǐhuan chī zhōngcān.",
        wordChips = listOf("中餐。:zhōngcān.", "喜欢:xǐhuan", "很:hěn", "我:Wǒ", "吃:chī"),
        correctAnswer = "我,很,喜欢,吃,中餐。",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢吃中餐。"
    ),

    Exercise(
        id = "u88_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jajanan di sini sangat enak.",
        targetHanzi = "这里 的 小吃 很 好吃。",
        targetPinyin = "Zhèlǐ de xiǎochī hěn hǎochī.",
        wordChips = listOf("的:de", "小吃:xiǎochī", "很:hěn", "这里:Zhèlǐ", "好吃。:hǎochī."),
        correctAnswer = "这里,的,小吃,很,好吃。",
        audioToSpeak = "这里的小吃很好吃。"
    )
)

val bab88Stage1Part2Exercises = listOf(
    Exercise(
        id = "u88_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中餐",
        targetPinyin = "zhōngcān",
        targetTranslation = "Masakan Tionghoa",
        correctAnswer = "Masakan Tionghoa",
        audioToSpeak = "中餐",
        pictureOptions = listOf(
            PictureOption("u88_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u88_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u88_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u88_s1_p2_opt1_1", "Masakan Tionghoa", "", R.drawable.art_food_restaurant, true)
        )
    ),

    Exercise(
        id = "u88_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小吃",
        targetPinyin = "xiǎochī",
        targetTranslation = "Jajanan / camilan",
        correctAnswer = "Jajanan / camilan",
        audioToSpeak = "小吃",
        pictureOptions = listOf(
            PictureOption("u88_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u88_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u88_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u88_s1_p2_opt2_1", "Jajanan / camilan", "", R.drawable.art_food_bread, true)
        )
    ),

    Exercise(
        id = "u88_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美食",
        targetPinyin = "měishí",
        targetTranslation = "Kuliner lezat",
        correctAnswer = "Kuliner lezat",
        audioToSpeak = "美食",
        pictureOptions = listOf(
            PictureOption("u88_s1_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u88_s1_p2_q3_pc1_opt4", "Kuliner lezat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u88_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u88_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s1_p2_m3_1", "美食", "měishí", "Kuliner lezat"),
            MatchPairItem("u88_s1_p2_m3_2", "中餐", "zhōngcān", "Masakan Tionghoa"),
            MatchPairItem("u88_s1_p2_m3_3", "小吃", "xiǎochī", "Jajanan / camilan")
        )
    ),

    Exercise(
        id = "u88_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masakan Tionghoa",
        sentenceWithBlank = "中餐 (________)",
        targetHanzi = "中餐",
        targetPinyin = "zhōngcān",
        correctAnswer = "zhongcan",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "c", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "中餐"
    ),

    Exercise(
        id = "u88_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jajanan / camilan",
        sentenceWithBlank = "小吃 (________)",
        targetHanzi = "小吃",
        targetPinyin = "xiǎochī",
        correctAnswer = "xiaochi",
        keyboardKeys = listOf("x", "i", "a", "o", "c", "h", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "小吃"
    ),

    Exercise(
        id = "u88_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 城市 有 很多 美食。",
        targetPinyin = "Zhè zuò chéngshì yǒu hěnduō měishí.",
        targetTranslation = "Kota ini memiliki banyak kuliner lezat.",
        correctAnswer = "Kota ini memiliki banyak kuliner lezat.",
        audioToSpeak = "这座城市有很多美食。",
        options = listOf(
            "Kota ini memiliki banyak kuliner lezat.",
            "Semangkuk sup ini sangat panas.",
            "Ibu membuat sup tomat dan telur.",
            "Saya membeli beberapa tomat segar."
        )
    ),

    Exercise(
        id = "u88_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 我们 去 夜市 吃 小吃。",
        targetPinyin = "Wǎnshang wǒmen qù yèshì chī xiǎochī.",
        targetTranslation = "Malam ini kami pergi ke pasar malam makan jajanan.",
        correctAnswer = "Malam ini kami pergi ke pasar malam makan jajanan.",
        illustrationRes = 0,
        audioToSpeak = "晚上我们去夜市吃小吃。",
        options = listOf(
            "Malam ini kami pergi ke pasar malam makan jajanan.",
            "Saya membeli beberapa tomat segar.",
            "Kami makan daging panggang bersama.",
            "Potongan daging ini masih mentah."
        )
    ),

    Exercise(
        id = "u88_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini memiliki banyak kuliner lezat.",
        targetHanzi = "这 座 城市 有 很多 美食。",
        targetPinyin = "Zhè zuò chéngshì yǒu hěnduō měishí.",
        wordChips = listOf("这:Zhè", "美食。:měishí.", "有:yǒu", "城市:chéngshì", "座:zuò", "很多:hěnduō"),
        correctAnswer = "这,座,城市,有,很多,美食。",
        illustrationRes = 0,
        audioToSpeak = "这座城市有很多美食。"
    ),

    Exercise(
        id = "u88_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini kami pergi ke pasar malam makan jajanan.",
        targetHanzi = "晚上 我们 去 夜市 吃 小吃。",
        targetPinyin = "Wǎnshang wǒmen qù yèshì chī xiǎochī.",
        wordChips = listOf("我们:wǒmen", "吃:chī", "晚上:Wǎnshang", "去:qù", "小吃。:xiǎochī.", "夜市:yèshì"),
        correctAnswer = "晚上,我们,去,夜市,吃,小吃。",
        audioToSpeak = "晚上我们去夜市吃小吃。"
    )
)
