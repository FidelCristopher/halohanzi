package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab140Stage1Part1Exercises = listOf(
    Exercise(
        id = "u140_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "昨天发生了地震。",
        targetPinyin = "Zuótiān fāshēng le dìzhèn.",
        targetTranslation = "Kemarin terjadi gempa bumi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "发生:fāshēng", "昨天:Zuótiān", "地震。:dìzhèn."),
        correctAnswer = "昨天,发生,了,地震。",
        audioToSpeak = "昨天发生了地震。"
    ),
    Exercise(
        id = "u140_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雨后路很滑。",
        targetPinyin = "Yǔ hòu lù hěn huá.",
        targetTranslation = "Setelah hujan jalan sangat licin.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("雨:Yǔ", "路:lù", "后:hòu", "很:hěn", "滑。:huá."),
        correctAnswer = "雨,后,路,很,滑。",
        audioToSpeak = "雨后路很滑。"
    ),
    Exercise(
        id = "u140_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "昨天发生了地震。",
        targetPinyin = "Zuótiān fāshēng le dìzhèn.",
        targetTranslation = "Kemarin terjadi gempa bumi.",
        sentenceWithBlank = "____ 发生 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("昨天:Zuótiān", "地震。:dìzhèn.", "了:le", "发生:fāshēng"),
        correctAnswer = "昨天,地震。",
        audioToSpeak = "昨天发生了地震。"
    ),
    Exercise(
        id = "u140_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雨后路很滑。",
        targetPinyin = "Yǔ hòu lù hěn huá.",
        targetTranslation = "Setelah hujan jalan sangat licin.",
        sentenceWithBlank = "____ 后 路 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雨:Yǔ", "滑。:huá.", "路:lù", "后:hòu"),
        correctAnswer = "雨,滑。",
        audioToSpeak = "雨后路很滑。"
    ),
    Exercise(
        id = "u140_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地震",
        targetPinyin = "dìzhèn",
        targetTranslation = "gempa bumi",
        correctAnswer = "gempa bumi",
        audioToSpeak = "地震",
        pictureOptions = listOf(
            PictureOption("u140_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u140_s1_p1_opt1_1", "gempa bumi", "", R.drawable.art_tour_travel, true),
            PictureOption("u140_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u140_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒",
        targetPinyin = "dǎo",
        targetTranslation = "roboh, jatuh",
        correctAnswer = "roboh, jatuh",
        audioToSpeak = "倒",
        pictureOptions = listOf(
            PictureOption("u140_s1_p1_opt2_1", "roboh, jatuh", "", R.drawable.art_trans_car, true),
            PictureOption("u140_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u140_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u140_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑",
        targetPinyin = "huá",
        targetTranslation = "licin; terpeleset",
        correctAnswer = "licin; terpeleset",
        audioToSpeak = "滑",
        pictureOptions = listOf(
            PictureOption("u140_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u140_s1_p1_q3_pc1_opt2", "licin; terpeleset", "", R.drawable.art_weather_snow, true),
            PictureOption("u140_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u140_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u140_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s1_p1_m3_1", "地震", "dìzhèn", "gempa bumi"),
            MatchPairItem("u140_s1_p1_m3_2", "倒", "dǎo", "roboh, jatuh"),
            MatchPairItem("u140_s1_p1_m3_3", "滑", "huá", "licin; terpeleset")
        )
    ),

    Exercise(
        id = "u140_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gempa bumi",
        sentenceWithBlank = "地震 (________)",
        targetHanzi = "地震",
        targetPinyin = "dìzhèn",
        correctAnswer = "dizhen",
        keyboardKeys = listOf("d", "i", "z", "h", "e", "n", "a", "o", "u", "g", "s", "t"),
        audioToSpeak = "地震"
    ),

    Exercise(
        id = "u140_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "roboh, jatuh",
        sentenceWithBlank = "倒 (________)",
        targetHanzi = "倒",
        targetPinyin = "dǎo",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "倒"
    ),

    Exercise(
        id = "u140_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨天 发生 了 地震。",
        targetPinyin = "Zuótiān fāshēng le dìzhèn.",
        targetTranslation = "Kemarin terjadi gempa bumi.",
        correctAnswer = "Kemarin terjadi gempa bumi.",
        audioToSpeak = "昨天发生了地震。",
        options = listOf(
            "Kemarin terjadi gempa bumi.",
            "Jangan merusak lingkungan.",
            "Dia berlari sangat cepat.",
            "Gempa bumi merusak banyak rumah tua."
        )
    ),

    Exercise(
        id = "u140_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "雨 后 路 很 滑。",
        targetPinyin = "Yǔ hòu lù hěn huá.",
        targetTranslation = "Setelah hujan jalan sangat licin.",
        correctAnswer = "Setelah hujan jalan sangat licin.",
        illustrationRes = 0,
        audioToSpeak = "雨后路很滑。",
        options = listOf(
            "Setelah hujan jalan sangat licin.",
            "Gempa bumi merusak banyak rumah tua.",
            "Merokok akan sangat merusak kesehatan tubuh.",
            "Di depan pintu ada beberapa anak tangga."
        )
    ),

    Exercise(
        id = "u140_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemarin terjadi gempa bumi.",
        targetHanzi = "昨天 发生 了 地震。",
        targetPinyin = "Zuótiān fāshēng le dìzhèn.",
        wordChips = listOf("了:le", "发生:fāshēng", "昨天:Zuótiān", "地震。:dìzhèn."),
        correctAnswer = "昨天,发生,了,地震。",
        illustrationRes = 0,
        audioToSpeak = "昨天发生了地震。"
    ),

    Exercise(
        id = "u140_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah hujan jalan sangat licin.",
        targetHanzi = "雨 后 路 很 滑。",
        targetPinyin = "Yǔ hòu lù hěn huá.",
        wordChips = listOf("雨:Yǔ", "路:lù", "后:hòu", "很:hěn", "滑。:huá."),
        correctAnswer = "雨,后,路,很,滑。",
        audioToSpeak = "雨后路很滑。"
    )
)

val bab140Stage1Part2Exercises = listOf(
    Exercise(
        id = "u140_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒",
        targetPinyin = "dǎo",
        targetTranslation = "roboh, jatuh",
        correctAnswer = "roboh, jatuh",
        audioToSpeak = "倒",
        pictureOptions = listOf(
            PictureOption("u140_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u140_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u140_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s1_p2_opt1_1", "roboh, jatuh", "", R.drawable.art_trans_car, true)
        )
    ),

    Exercise(
        id = "u140_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑",
        targetPinyin = "huá",
        targetTranslation = "licin; terpeleset",
        correctAnswer = "licin; terpeleset",
        audioToSpeak = "滑",
        pictureOptions = listOf(
            PictureOption("u140_s1_p2_opt2_1", "licin; terpeleset", "", R.drawable.art_weather_snow, true),
            PictureOption("u140_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u140_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u140_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u140_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地震",
        targetPinyin = "dìzhèn",
        targetTranslation = "gempa bumi",
        correctAnswer = "gempa bumi",
        audioToSpeak = "地震",
        pictureOptions = listOf(
            PictureOption("u140_s1_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u140_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s1_p2_q3_pc1_opt2", "gempa bumi", "", R.drawable.art_tour_travel, true),
            PictureOption("u140_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u140_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s1_p2_m3_1", "地震", "dìzhèn", "gempa bumi"),
            MatchPairItem("u140_s1_p2_m3_2", "倒", "dǎo", "roboh, jatuh"),
            MatchPairItem("u140_s1_p2_m3_3", "滑", "huá", "licin; terpeleset")
        )
    ),

    Exercise(
        id = "u140_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "roboh, jatuh",
        sentenceWithBlank = "倒 (________)",
        targetHanzi = "倒",
        targetPinyin = "dǎo",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "倒"
    ),

    Exercise(
        id = "u140_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "licin; terpeleset",
        sentenceWithBlank = "滑 (________)",
        targetHanzi = "滑",
        targetPinyin = "huá",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "滑"
    ),

    Exercise(
        id = "u140_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大风 把 小树 吹 倒 了。",
        targetPinyin = "Dàfēng bǎ xiǎoshù chuī dǎo le.",
        targetTranslation = "Angin kencang meniup pohon kecil hingga roboh.",
        correctAnswer = "Angin kencang meniup pohon kecil hingga roboh.",
        audioToSpeak = "大风把小树吹倒了。",
        options = listOf(
            "Angin kencang meniup pohon kecil hingga roboh.",
            "Dia berlari sangat cepat.",
            "Gempa bumi merusak banyak rumah tua.",
            "Merokok akan sangat merusak kesehatan tubuh."
        )
    ),

    Exercise(
        id = "u140_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "地上 太 滑 走路 要 小心。",
        targetPinyin = "Dìshàng tài huá zǒulù yào xiǎoxīn.",
        targetTranslation = "Lantai terlalu licin, berjalanlah dengan hati-hati.",
        correctAnswer = "Lantai terlalu licin, berjalanlah dengan hati-hati.",
        illustrationRes = 0,
        audioToSpeak = "地上太滑走路要小心。",
        options = listOf(
            "Lantai terlalu licin, berjalanlah dengan hati-hati.",
            "Merokok akan sangat merusak kesehatan tubuh.",
            "Di depan pintu ada beberapa anak tangga.",
            "Mobil ada di dalam garasi."
        )
    ),

    Exercise(
        id = "u140_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Angin kencang meniup pohon kecil hingga roboh.",
        targetHanzi = "大风 把 小树 吹 倒 了。",
        targetPinyin = "Dàfēng bǎ xiǎoshù chuī dǎo le.",
        wordChips = listOf("大风:Dàfēng", "吹:chuī", "了。:le.", "把:bǎ", "小树:xiǎoshù", "倒:dǎo"),
        correctAnswer = "大风,把,小树,吹,倒,了。",
        illustrationRes = 0,
        audioToSpeak = "大风把小树吹倒了。"
    ),

    Exercise(
        id = "u140_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lantai terlalu licin, berjalanlah dengan hati-hati.",
        targetHanzi = "地上 太 滑 走路 要 小心。",
        targetPinyin = "Dìshàng tài huá zǒulù yào xiǎoxīn.",
        wordChips = listOf("小心。:xiǎoxīn.", "太:tài", "地上:Dìshàng", "要:yào", "滑:huá", "走路:zǒulù"),
        correctAnswer = "地上,太,滑,走路,要,小心。",
        audioToSpeak = "地上太滑走路要小心。"
    )
)
