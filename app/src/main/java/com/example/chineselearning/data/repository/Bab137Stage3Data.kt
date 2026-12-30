package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab137Stage3Part1Exercises = listOf(
    Exercise(
        id = "u137_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气升温了。",
        targetPinyin = "Jīntiān tiānqì shēngwēn le.",
        targetTranslation = "Cuaca hari ini menghangat.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("天气:tiānqì", "今天:Jīntiān", "了。:le.", "升温:shēngwēn"),
        correctAnswer = "今天,天气,升温,了。",
        audioToSpeak = "今天天气升温了。"
    ),
    Exercise(
        id = "u137_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢吃雪糕。",
        targetPinyin = "Wǒ xǐhuan chī xuěgāo.",
        targetTranslation = "Saya suka makan es krim.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "吃:chī", "喜欢:xǐhuan", "雪糕。:xuěgāo."),
        correctAnswer = "我,喜欢,吃,雪糕。",
        audioToSpeak = "我喜欢吃雪糕。"
    ),
    Exercise(
        id = "u137_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气升温了。",
        targetPinyin = "Jīntiān tiānqì shēngwēn le.",
        targetTranslation = "Cuaca hari ini menghangat.",
        sentenceWithBlank = "____ 天气 升温 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "了。:le.", "天气:tiānqì", "升温:shēngwēn"),
        correctAnswer = "今天,了。",
        audioToSpeak = "今天天气升温了。"
    ),
    Exercise(
        id = "u137_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢吃雪糕。",
        targetPinyin = "Wǒ xǐhuan chī xuěgāo.",
        targetTranslation = "Saya suka makan es krim.",
        sentenceWithBlank = "____ 喜欢 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "雪糕。:xuěgāo.", "吃:chī", "喜欢:xǐhuan"),
        correctAnswer = "我,雪糕。",
        audioToSpeak = "我喜欢吃雪糕。"
    ),
    Exercise(
        id = "u137_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升温",
        targetPinyin = "shēngwēn",
        targetTranslation = "suhu naik, menghangat",
        correctAnswer = "suhu naik, menghangat",
        audioToSpeak = "升温",
        pictureOptions = listOf(
            PictureOption("u137_s3_p1_opt1_1", "suhu naik, menghangat", "", R.drawable.art_pos_up, true),
            PictureOption("u137_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u137_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u137_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u137_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着凉",
        targetPinyin = "zháoliáng",
        targetTranslation = "masuk angin, kedinginan",
        correctAnswer = "masuk angin, kedinginan",
        audioToSpeak = "着凉",
        pictureOptions = listOf(
            PictureOption("u137_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s3_p1_opt2_1", "masuk angin, kedinginan", "", R.drawable.art_weather_cold, true),
            PictureOption("u137_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u137_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雪糕",
        targetPinyin = "xuěgāo",
        targetTranslation = "es krim",
        correctAnswer = "es krim",
        audioToSpeak = "雪糕",
        pictureOptions = listOf(
            PictureOption("u137_s3_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s3_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u137_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u137_s3_p1_q3_pc1_opt1", "es krim", "", R.drawable.art_weather_snow, true)
        )
    ),
    Exercise(
        id = "u137_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s3_p1_m3_1", "升温", "shēngwēn", "suhu naik, menghangat"),
            MatchPairItem("u137_s3_p1_m3_2", "着凉", "zháoliáng", "masuk angin, kedinginan"),
            MatchPairItem("u137_s3_p1_m3_3", "雪糕", "xuěgāo", "es krim")
        )
    ),

    Exercise(
        id = "u137_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suhu naik, menghangat",
        sentenceWithBlank = "升温 (________)",
        targetHanzi = "升温",
        targetPinyin = "shēngwēn",
        correctAnswer = "shengwen",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "w", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "升温"
    ),

    Exercise(
        id = "u137_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk angin, kedinginan",
        sentenceWithBlank = "着凉 (________)",
        targetHanzi = "着凉",
        targetPinyin = "zháoliáng",
        correctAnswer = "zhaoliang",
        keyboardKeys = listOf("z", "h", "a", "o", "l", "i", "n", "g", "e", "u", "s", "t"),
        audioToSpeak = "着凉"
    ),

    Exercise(
        id = "u137_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 升温 了。",
        targetPinyin = "Jīntiān tiānqì shēngwēn le.",
        targetTranslation = "Cuaca hari ini menghangat.",
        correctAnswer = "Cuaca hari ini menghangat.",
        audioToSpeak = "今天天气升温了。",
        options = listOf(
            "Cuaca hari ini menghangat.",
            "Berkendara saat berkabut tebal harus hati-hati.",
            "Saya suka makan es krim.",
            "Cuaca sudah dingin, jangan sampai masuk angin."
        )
    ),

    Exercise(
        id = "u137_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 喜欢 吃 雪糕。",
        targetPinyin = "Wǒ xǐhuan chī xuěgāo.",
        targetTranslation = "Saya suka makan es krim.",
        correctAnswer = "Saya suka makan es krim.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢吃雪糕。",
        options = listOf(
            "Saya suka makan es krim.",
            "Sekeliling sangat tenang.",
            "Lautan luas tak terbatas.",
            "Kucing kecil berlari ke mana-mana di rumah."
        )
    ),

    Exercise(
        id = "u137_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini menghangat.",
        targetHanzi = "今天 天气 升温 了。",
        targetPinyin = "Jīntiān tiānqì shēngwēn le.",
        wordChips = listOf("天气:tiānqì", "今天:Jīntiān", "了。:le.", "升温:shēngwēn"),
        correctAnswer = "今天,天气,升温,了。",
        illustrationRes = 0,
        audioToSpeak = "今天天气升温了。"
    ),

    Exercise(
        id = "u137_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka makan es krim.",
        targetHanzi = "我 喜欢 吃 雪糕。",
        targetPinyin = "Wǒ xǐhuan chī xuěgāo.",
        wordChips = listOf("我:Wǒ", "吃:chī", "喜欢:xǐhuan", "雪糕。:xuěgāo."),
        correctAnswer = "我,喜欢,吃,雪糕。",
        audioToSpeak = "我喜欢吃雪糕。"
    )
)

val bab137Stage3Part2Exercises = listOf(
    Exercise(
        id = "u137_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着凉",
        targetPinyin = "zháoliáng",
        targetTranslation = "masuk angin, kedinginan",
        correctAnswer = "masuk angin, kedinginan",
        audioToSpeak = "着凉",
        pictureOptions = listOf(
            PictureOption("u137_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u137_s3_p2_opt1_1", "masuk angin, kedinginan", "", R.drawable.art_weather_cold, true),
            PictureOption("u137_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u137_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u137_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雪糕",
        targetPinyin = "xuěgāo",
        targetTranslation = "es krim",
        correctAnswer = "es krim",
        audioToSpeak = "雪糕",
        pictureOptions = listOf(
            PictureOption("u137_s3_p2_opt2_1", "es krim", "", R.drawable.art_weather_snow, true),
            PictureOption("u137_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u137_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u137_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升温",
        targetPinyin = "shēngwēn",
        targetTranslation = "suhu naik, menghangat",
        correctAnswer = "suhu naik, menghangat",
        audioToSpeak = "升温",
        pictureOptions = listOf(
            PictureOption("u137_s3_p2_q3_pc1_opt4", "suhu naik, menghangat", "", R.drawable.art_pos_up, true),
            PictureOption("u137_s3_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u137_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u137_s3_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u137_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s3_p2_m3_1", "升温", "shēngwēn", "suhu naik, menghangat"),
            MatchPairItem("u137_s3_p2_m3_2", "着凉", "zháoliáng", "masuk angin, kedinginan"),
            MatchPairItem("u137_s3_p2_m3_3", "雪糕", "xuěgāo", "es krim")
        )
    ),

    Exercise(
        id = "u137_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk angin, kedinginan",
        sentenceWithBlank = "着凉 (________)",
        targetHanzi = "着凉",
        targetPinyin = "zháoliáng",
        correctAnswer = "zhaoliang",
        keyboardKeys = listOf("z", "h", "a", "o", "l", "i", "n", "g", "e", "u", "s", "t"),
        audioToSpeak = "着凉"
    ),

    Exercise(
        id = "u137_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es krim",
        sentenceWithBlank = "雪糕 (________)",
        targetHanzi = "雪糕",
        targetPinyin = "xuěgāo",
        correctAnswer = "xuegao",
        keyboardKeys = listOf("x", "u", "e", "g", "a", "o", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "雪糕"
    ),

    Exercise(
        id = "u137_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天 冷 了 别 着凉 啊。",
        targetPinyin = "Tiān lěng le bié zháoliáng a.",
        targetTranslation = "Cuaca sudah dingin, jangan sampai masuk angin.",
        correctAnswer = "Cuaca sudah dingin, jangan sampai masuk angin.",
        audioToSpeak = "天冷了别着凉啊。",
        options = listOf(
            "Cuaca sudah dingin, jangan sampai masuk angin.",
            "Cuaca hari ini menghangat.",
            "Saya suka makan es krim.",
            "Setelah suhu naik di musim panas, enak makan es krim."
        )
    ),

    Exercise(
        id = "u137_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏天 升温 后 爱 吃 雪糕。",
        targetPinyin = "Xiàtiān shēngwēn hòu ài chī xuěgāo.",
        targetTranslation = "Setelah suhu naik di musim panas, enak makan es krim.",
        correctAnswer = "Setelah suhu naik di musim panas, enak makan es krim.",
        illustrationRes = 0,
        audioToSpeak = "夏天升温后爱吃雪糕。",
        options = listOf(
            "Setelah suhu naik di musim panas, enak makan es krim.",
            "Lautan luas tak terbatas.",
            "Kucing kecil berlari ke mana-mana di rumah.",
            "Di sekeliling sekolah ditanam banyak pohon."
        )
    ),

    Exercise(
        id = "u137_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca sudah dingin, jangan sampai masuk angin.",
        targetHanzi = "天 冷 了 别 着凉 啊。",
        targetPinyin = "Tiān lěng le bié zháoliáng a.",
        wordChips = listOf("天:Tiān", "别:bié", "啊。:a.", "冷:lěng", "着凉:zháoliáng", "了:le"),
        correctAnswer = "天,冷,了,别,着凉,啊。",
        illustrationRes = 0,
        audioToSpeak = "天冷了别着凉啊。"
    ),

    Exercise(
        id = "u137_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah suhu naik di musim panas, enak makan es krim.",
        targetHanzi = "夏天 升温 后 爱 吃 雪糕。",
        targetPinyin = "Xiàtiān shēngwēn hòu ài chī xuěgāo.",
        wordChips = listOf("夏天:Xiàtiān", "雪糕。:xuěgāo.", "升温:shēngwēn", "后:hòu", "爱:ài", "吃:chī"),
        correctAnswer = "夏天,升温,后,爱,吃,雪糕。",
        audioToSpeak = "夏天升温后爱吃雪糕。"
    )
)
