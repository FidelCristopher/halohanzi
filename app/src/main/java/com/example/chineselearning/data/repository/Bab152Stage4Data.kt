package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage4Part1Exercises = listOf(
    Exercise(
        id = "u152_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是事实。",
        targetPinyin = "Zhè shì shìshí.",
        targetTranslation = "Ini adalah fakta.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("事实。:shìshí.", "是:shì", "这:Zhè"),
        correctAnswer = "这,是,事实。",
        audioToSpeak = "这是事实。"
    ),
    Exercise(
        id = "u152_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "记者赶到了现场。",
        targetPinyin = "Jìzhě gǎndào le xiànchǎng.",
        targetTranslation = "Wartawan segera tiba di lokasi kejadian.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("赶到:gǎndào", "现场。:xiànchǎng.", "记者:Jìzhě", "了:le"),
        correctAnswer = "记者,赶到,了,现场。",
        audioToSpeak = "记者赶到了现场。"
    ),
    Exercise(
        id = "u152_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是事实。",
        targetPinyin = "Zhè shì shìshí.",
        targetTranslation = "Ini adalah fakta.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "事实。:shìshí.", "是:shì", "赶到:gǎndào"),
        correctAnswer = "这,事实。",
        audioToSpeak = "这是事实。"
    ),
    Exercise(
        id = "u152_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "记者赶到了现场。",
        targetPinyin = "Jìzhě gǎndào le xiànchǎng.",
        targetTranslation = "Wartawan segera tiba di lokasi kejadian.",
        sentenceWithBlank = "____ 赶到 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("记者:Jìzhě", "现场。:xiànchǎng.", "赶到:gǎndào", "了:le"),
        correctAnswer = "记者,现场。",
        audioToSpeak = "记者赶到了现场。"
    ),
    Exercise(
        id = "u152_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事实",
        targetPinyin = "shìshí",
        targetTranslation = "Fakta",
        correctAnswer = "Fakta",
        audioToSpeak = "事实",
        pictureOptions = listOf(
            PictureOption("u152_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u152_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u152_s4_p1_opt1_1", "Fakta", "", R.drawable.art_etq_bow, true),
            PictureOption("u152_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u152_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现状",
        targetPinyin = "xiànzhuàng",
        targetTranslation = "Kondisi saat ini",
        correctAnswer = "Kondisi saat ini",
        audioToSpeak = "现状",
        pictureOptions = listOf(
            PictureOption("u152_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u152_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u152_s4_p1_opt2_1", "Kondisi saat ini", "", R.drawable.art_pos_in, true),
            PictureOption("u152_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u152_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现场",
        targetPinyin = "xiànchǎng",
        targetTranslation = "Lokasi kejadian / langsung",
        correctAnswer = "Lokasi kejadian / langsung",
        audioToSpeak = "现场",
        pictureOptions = listOf(
            PictureOption("u152_s4_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s4_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u152_s4_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s4_p1_q3_pc1_opt1", "Lokasi kejadian / langsung", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u152_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s4_p1_m3_1", "事实", "shìshí", "Fakta"),
            MatchPairItem("u152_s4_p1_m3_2", "现状", "xiànzhuàng", "Kondisi saat ini"),
            MatchPairItem("u152_s4_p1_m3_3", "现场", "xiànchǎng", "Lokasi kejadian / langsung")
        )
    ),

    Exercise(
        id = "u152_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Fakta",
        sentenceWithBlank = "事实 (________)",
        targetHanzi = "事实",
        targetPinyin = "shìshí",
        correctAnswer = "shishi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "事实"
    ),

    Exercise(
        id = "u152_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kondisi saat ini",
        sentenceWithBlank = "现状 (________)",
        targetHanzi = "现状",
        targetPinyin = "xiànzhuàng",
        correctAnswer = "xianzhuang",
        keyboardKeys = listOf("x", "i", "a", "n", "z", "h", "u", "g", "e", "o", "s", "t"),
        audioToSpeak = "现状"
    ),

    Exercise(
        id = "u152_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 事实。",
        targetPinyin = "Zhè shì shìshí.",
        targetTranslation = "Ini adalah fakta.",
        correctAnswer = "Ini adalah fakta.",
        audioToSpeak = "这是事实。",
        options = listOf(
            "Ini adalah fakta.",
            "Saya merekam sebuah video.",
            "Kadar vitamin buah ini sangat tinggi.",
            "Tolong bantu ukur tinggi badan saya sebentar."
        )
    ),

    Exercise(
        id = "u152_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "记者 赶到 了 现场。",
        targetPinyin = "Jìzhě gǎndào le xiànchǎng.",
        targetTranslation = "Wartawan segera tiba di lokasi kejadian.",
        correctAnswer = "Wartawan segera tiba di lokasi kejadian.",
        illustrationRes = 0,
        audioToSpeak = "记者赶到了现场。",
        options = listOf(
            "Wartawan segera tiba di lokasi kejadian.",
            "Suasana langsung di konser luar biasa.",
            "Saya mencari bahan di internet.",
            "Pembawa acara mengumumkan hasilnya."
        )
    ),

    Exercise(
        id = "u152_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah fakta.",
        targetHanzi = "这 是 事实。",
        targetPinyin = "Zhè shì shìshí.",
        wordChips = listOf("事实。:shìshí.", "是:shì", "这:Zhè"),
        correctAnswer = "这,是,事实。",
        illustrationRes = 0,
        audioToSpeak = "这是事实。"
    ),

    Exercise(
        id = "u152_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wartawan segera tiba di lokasi kejadian.",
        targetHanzi = "记者 赶到 了 现场。",
        targetPinyin = "Jìzhě gǎndào le xiànchǎng.",
        wordChips = listOf("赶到:gǎndào", "现场。:xiànchǎng.", "记者:Jìzhě", "了:le"),
        correctAnswer = "记者,赶到,了,现场。",
        audioToSpeak = "记者赶到了现场。"
    )
)

val bab152Stage4Part2Exercises = listOf(
    Exercise(
        id = "u152_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现状",
        targetPinyin = "xiànzhuàng",
        targetTranslation = "Kondisi saat ini",
        correctAnswer = "Kondisi saat ini",
        audioToSpeak = "现状",
        pictureOptions = listOf(
            PictureOption("u152_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s4_p2_opt1_1", "Kondisi saat ini", "", R.drawable.art_pos_in, true),
            PictureOption("u152_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u152_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现场",
        targetPinyin = "xiànchǎng",
        targetTranslation = "Lokasi kejadian / langsung",
        correctAnswer = "Lokasi kejadian / langsung",
        audioToSpeak = "现场",
        pictureOptions = listOf(
            PictureOption("u152_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s4_p2_opt2_1", "Lokasi kejadian / langsung", "", R.drawable.art_sport_soccer, true),
            PictureOption("u152_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u152_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事实",
        targetPinyin = "shìshí",
        targetTranslation = "Fakta",
        correctAnswer = "Fakta",
        audioToSpeak = "事实",
        pictureOptions = listOf(
            PictureOption("u152_s4_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u152_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u152_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u152_s4_p2_q3_pc1_opt3", "Fakta", "", R.drawable.art_etq_bow, true)
        )
    ),
    Exercise(
        id = "u152_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s4_p2_m3_1", "事实", "shìshí", "Fakta"),
            MatchPairItem("u152_s4_p2_m3_2", "现状", "xiànzhuàng", "Kondisi saat ini"),
            MatchPairItem("u152_s4_p2_m3_3", "现场", "xiànchǎng", "Lokasi kejadian / langsung")
        )
    ),

    Exercise(
        id = "u152_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kondisi saat ini",
        sentenceWithBlank = "现状 (________)",
        targetHanzi = "现状",
        targetPinyin = "xiànzhuàng",
        correctAnswer = "xianzhuang",
        keyboardKeys = listOf("x", "i", "a", "n", "z", "h", "u", "g", "e", "o", "s", "t"),
        audioToSpeak = "现状"
    ),

    Exercise(
        id = "u152_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lokasi kejadian / langsung",
        sentenceWithBlank = "现场 (________)",
        targetHanzi = "现场",
        targetPinyin = "xiànchǎng",
        correctAnswer = "xianchang",
        keyboardKeys = listOf("x", "i", "a", "n", "c", "h", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "现场"
    ),

    Exercise(
        id = "u152_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 必须 改变 目前 的 现状。",
        targetPinyin = "Wǒmen bìxū gǎibiàn mùqián de xiànzhuàng.",
        targetTranslation = "Kita harus mengubah kondisi saat ini.",
        correctAnswer = "Kita harus mengubah kondisi saat ini.",
        audioToSpeak = "我们必须改变目前的现状。",
        options = listOf(
            "Kita harus mengubah kondisi saat ini.",
            "Kadar vitamin buah ini sangat tinggi.",
            "Tolong bantu ukur tinggi badan saya sebentar.",
            "Ini adalah fakta."
        )
    ),

    Exercise(
        id = "u152_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "演唱会 现场 的 气氛 太 棒了。",
        targetPinyin = "Yǎnchànghuì xiànchǎng de qìfēn tài bàngle.",
        targetTranslation = "Suasana langsung di konser luar biasa.",
        correctAnswer = "Suasana langsung di konser luar biasa.",
        illustrationRes = 0,
        audioToSpeak = "演唱会现场的气氛太棒了。",
        options = listOf(
            "Suasana langsung di konser luar biasa.",
            "Saya mencari bahan di internet.",
            "Pembawa acara mengumumkan hasilnya.",
            "Pertunjukan ini menampilkan seni tradisional."
        )
    ),

    Exercise(
        id = "u152_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mengubah kondisi saat ini.",
        targetHanzi = "我们 必须 改变 目前 的 现状。",
        targetPinyin = "Wǒmen bìxū gǎibiàn mùqián de xiànzhuàng.",
        wordChips = listOf("的:de", "改变:gǎibiàn", "必须:bìxū", "目前:mùqián", "现状。:xiànzhuàng.", "我们:Wǒmen"),
        correctAnswer = "我们,必须,改变,目前,的,现状。",
        illustrationRes = 0,
        audioToSpeak = "我们必须改变目前的现状。"
    ),

    Exercise(
        id = "u152_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana langsung di konser luar biasa.",
        targetHanzi = "演唱会 现场 的 气氛 太 棒了。",
        targetPinyin = "Yǎnchànghuì xiànchǎng de qìfēn tài bàngle.",
        wordChips = listOf("现场:xiànchǎng", "的:de", "太:tài", "气氛:qìfēn", "棒了。:bàngle.", "演唱会:Yǎnchànghuì"),
        correctAnswer = "演唱会,现场,的,气氛,太,棒了。",
        audioToSpeak = "演唱会现场的气氛太棒了。"
    )
)
