package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage6Part1Exercises = listOf(
    Exercise(
        id = "u98_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早晨",
        targetPinyin = "zǎochen",
        targetTranslation = "Pagi hari",
        correctAnswer = "Pagi hari",
        audioToSpeak = "早晨",
        pictureOptions = listOf(
            PictureOption("u98_s6_p1_opt1_1", "Pagi hari", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u98_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u98_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u98_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u98_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "午餐",
        targetPinyin = "wǔcān",
        targetTranslation = "Makan siang",
        correctAnswer = "Makan siang",
        audioToSpeak = "午餐",
        pictureOptions = listOf(
            PictureOption("u98_s6_p1_opt2_1", "Makan siang", "", R.drawable.art_hobby_painting, true),
            PictureOption("u98_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u98_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u98_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u98_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s6_p1_m3_1", "早晨", "zǎochen", "Pagi hari"),
            MatchPairItem("u98_s6_p1_m3_2", "午餐", "wǔcān", "Makan siang"),
            MatchPairItem("u98_s6_p1_m3_3", "晚餐", "wǎncān", "Makan malam")
        )
    ),

    Exercise(
        id = "u98_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pagi hari",
        sentenceWithBlank = "早晨 (________)",
        targetHanzi = "早晨",
        targetPinyin = "zǎochen",
        correctAnswer = "zaochen",
        keyboardKeys = listOf("z", "a", "o", "c", "h", "e", "n", "i", "u", "g", "s", "t"),
        audioToSpeak = "早晨"
    ),

    Exercise(
        id = "u98_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makan siang",
        sentenceWithBlank = "午餐 (________)",
        targetHanzi = "午餐",
        targetPinyin = "wǔcān",
        correctAnswer = "wucan",
        keyboardKeys = listOf("w", "u", "c", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "午餐"
    ),

    Exercise(
        id = "u98_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早晨 空气 很 好。",
        targetPinyin = "Zǎochen kōngqì hěn hǎo.",
        targetTranslation = "Udara pagi hari sangat segar.",
        correctAnswer = "Udara pagi hari sangat segar.",
        audioToSpeak = "早晨空气很好。",
        options = listOf(
            "Udara pagi hari sangat segar.",
            "Acara kali ini sangat sukses.",
            "Kita harus berani menghadapi kesulitan.",
            "Tolong jangan membuat bajunya kotor."
        )
    ),

    Exercise(
        id = "u98_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 去 吃 午餐 吧。",
        targetPinyin = "Wǒmen qù chī wǔcān ba.",
        targetTranslation = "Ayo kita pergi makan siang.",
        correctAnswer = "Ayo kita pergi makan siang.",
        illustrationRes = 0,
        audioToSpeak = "我们去吃午餐吧。",
        options = listOf(
            "Ayo kita pergi makan siang.",
            "Udara pagi hari sangat segar.",
            "Untuk makan malam hari ini ibu memasak ikan.",
            "Setiap pagi pukul tujuh aku bangun untuk lari."
        )
    ),

    Exercise(
        id = "u98_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Udara pagi hari sangat segar.",
        targetHanzi = "早晨 空气 很 好。",
        targetPinyin = "Zǎochen kōngqì hěn hǎo.",
        wordChips = listOf("早晨:Zǎochen", "空气:kōngqì", "很:hěn", "好。:hǎo."),
        correctAnswer = "早晨,空气,很,好。",
        illustrationRes = 0,
        audioToSpeak = "早晨空气很好。"
    ),

    Exercise(
        id = "u98_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayo kita pergi makan siang.",
        targetHanzi = "我们 去 吃 午餐 吧。",
        targetPinyin = "Wǒmen qù chī wǔcān ba.",
        wordChips = listOf("我们:Wǒmen", "去:qù", "吃:chī", "午餐:wǔcān", "吧。:ba."),
        correctAnswer = "我们,去,吃,午餐,吧。",
        audioToSpeak = "我们去吃午餐吧。"
    )
)

val bab98Stage6Part2Exercises = listOf(
    Exercise(
        id = "u98_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "午餐",
        targetPinyin = "wǔcān",
        targetTranslation = "Makan siang",
        correctAnswer = "Makan siang",
        audioToSpeak = "午餐",
        pictureOptions = listOf(
            PictureOption("u98_s6_p2_opt1_1", "Makan siang", "", R.drawable.art_cal_today, true),
            PictureOption("u98_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u98_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u98_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u98_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚餐",
        targetPinyin = "wǎncān",
        targetTranslation = "Makan malam",
        correctAnswer = "Makan malam",
        audioToSpeak = "晚餐",
        pictureOptions = listOf(
            PictureOption("u98_s6_p2_opt2_1", "Makan malam", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u98_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u98_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u98_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u98_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s6_p2_m3_1", "早晨", "zǎochen", "Pagi hari"),
            MatchPairItem("u98_s6_p2_m3_2", "午餐", "wǔcān", "Makan siang"),
            MatchPairItem("u98_s6_p2_m3_3", "晚餐", "wǎncān", "Makan malam")
        )
    ),

    Exercise(
        id = "u98_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makan siang",
        sentenceWithBlank = "午餐 (________)",
        targetHanzi = "午餐",
        targetPinyin = "wǔcān",
        correctAnswer = "wucan",
        keyboardKeys = listOf("w", "u", "c", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "午餐"
    ),

    Exercise(
        id = "u98_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makan malam",
        sentenceWithBlank = "晚餐 (________)",
        targetHanzi = "晚餐",
        targetPinyin = "wǎncān",
        correctAnswer = "wancan",
        keyboardKeys = listOf("w", "a", "n", "c", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "晚餐"
    ),

    Exercise(
        id = "u98_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 晚餐 妈妈 做 了 鱼。",
        targetPinyin = "Jīntiān wǎncān māma zuò le yú.",
        targetTranslation = "Untuk makan malam hari ini ibu memasak ikan.",
        correctAnswer = "Untuk makan malam hari ini ibu memasak ikan.",
        audioToSpeak = "今天晚餐妈妈做了鱼。",
        options = listOf(
            "Untuk makan malam hari ini ibu memasak ikan.",
            "Kita harus berani menghadapi kesulitan.",
            "Tolong jangan membuat bajunya kotor.",
            "Kita seharusnya saling membantu."
        )
    ),

    Exercise(
        id = "u98_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 每天 早晨 七点 起床 跑步。",
        targetPinyin = "Wǒ měitiān zǎochen qīdiǎn qǐchuáng pǎobù.",
        targetTranslation = "Setiap pagi pukul tujuh aku bangun untuk lari.",
        correctAnswer = "Setiap pagi pukul tujuh aku bangun untuk lari.",
        illustrationRes = 0,
        audioToSpeak = "我每天早晨七点起床跑步。",
        options = listOf(
            "Setiap pagi pukul tujuh aku bangun untuk lari.",
            "Ayo kita pergi makan siang.",
            "Untuk makan malam hari ini ibu memasak ikan.",
            "Aku sekarang sangat mengantuk."
        )
    ),

    Exercise(
        id = "u98_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untuk makan malam hari ini ibu memasak ikan.",
        targetHanzi = "今天 晚餐 妈妈 做 了 鱼。",
        targetPinyin = "Jīntiān wǎncān māma zuò le yú.",
        wordChips = listOf("今天:Jīntiān", "晚餐:wǎncān", "妈妈:māma", "做:zuò", "了:le", "鱼。:yú."),
        correctAnswer = "今天,晚餐,妈妈,做,了,鱼。",
        illustrationRes = 0,
        audioToSpeak = "今天晚餐妈妈做了鱼。"
    ),

    Exercise(
        id = "u98_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap pagi pukul tujuh aku bangun untuk lari.",
        targetHanzi = "我 每天 早晨 七点 起床 跑步。",
        targetPinyin = "Wǒ měitiān zǎochen qīdiǎn qǐchuáng pǎobù.",
        wordChips = listOf("我:Wǒ", "每天:měitiān", "早晨:zǎochen", "七点:qīdiǎn", "起床:qǐchuáng", "跑步。:pǎobù."),
        correctAnswer = "我,每天,早晨,七点,起床,跑步。",
        audioToSpeak = "我每天早晨七点起床跑步。"
    )
)
