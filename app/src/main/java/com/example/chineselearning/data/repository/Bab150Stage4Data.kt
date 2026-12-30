package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage4Part1Exercises = listOf(
    Exercise(
        id = "u150_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很想念家人。",
        targetPinyin = "Wǒ hěn xiǎngniàn jiārén.",
        targetTranslation = "Saya sangat merindukan keluarga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "想念:xiǎngniàn", "家人。:jiārén.", "很:hěn"),
        correctAnswer = "我,很,想念,家人。",
        audioToSpeak = "我很想念家人。"
    ),
    Exercise(
        id = "u150_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里可以随意坐。",
        targetPinyin = "Zhèlǐ kěyǐ suíyì zuò.",
        targetTranslation = "Di sini boleh duduk sesuka hati.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这里:Zhèlǐ", "可以:kěyǐ", "坐。:zuò.", "随意:suíyì"),
        correctAnswer = "这里,可以,随意,坐。",
        audioToSpeak = "这里可以随意坐。"
    ),
    Exercise(
        id = "u150_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很想念家人。",
        targetPinyin = "Wǒ hěn xiǎngniàn jiārén.",
        targetTranslation = "Saya sangat merindukan keluarga.",
        sentenceWithBlank = "____ 很 想念 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "家人。:jiārén.", "想念:xiǎngniàn", "很:hěn"),
        correctAnswer = "我,家人。",
        audioToSpeak = "我很想念家人。"
    ),
    Exercise(
        id = "u150_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里可以随意坐。",
        targetPinyin = "Zhèlǐ kěyǐ suíyì zuò.",
        targetTranslation = "Di sini boleh duduk sesuka hati.",
        sentenceWithBlank = "____ 可以 随意 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "坐。:zuò.", "可以:kěyǐ", "随意:suíyì"),
        correctAnswer = "这里,坐。",
        audioToSpeak = "这里可以随意坐。"
    ),
    Exercise(
        id = "u150_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想象",
        targetPinyin = "xiǎngxiàng",
        targetTranslation = "Membayangkan",
        correctAnswer = "Membayangkan",
        audioToSpeak = "想象",
        pictureOptions = listOf(
            PictureOption("u150_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u150_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s4_p1_opt1_1", "Membayangkan", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u150_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想念",
        targetPinyin = "xiǎngniàn",
        targetTranslation = "Merindukan",
        correctAnswer = "Merindukan",
        audioToSpeak = "想念",
        pictureOptions = listOf(
            PictureOption("u150_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u150_s4_p1_opt2_1", "Merindukan", "", R.drawable.art_rel_aunt, true),
            PictureOption("u150_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u150_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u150_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随意",
        targetPinyin = "suíyì",
        targetTranslation = "Sesuka hati / santai",
        correctAnswer = "Sesuka hati / santai",
        audioToSpeak = "随意",
        pictureOptions = listOf(
            PictureOption("u150_s4_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u150_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u150_s4_p1_q3_pc1_opt4", "Sesuka hati / santai", "", R.drawable.art_weather_snow, true),
            PictureOption("u150_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u150_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s4_p1_m3_1", "想象", "xiǎngxiàng", "Membayangkan"),
            MatchPairItem("u150_s4_p1_m3_2", "想念", "xiǎngniàn", "Merindukan"),
            MatchPairItem("u150_s4_p1_m3_3", "随意", "suíyì", "Sesuka hati / santai")
        )
    ),

    Exercise(
        id = "u150_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membayangkan",
        sentenceWithBlank = "想象 (________)",
        targetHanzi = "想象",
        targetPinyin = "xiǎngxiàng",
        correctAnswer = "xiangxiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "想象"
    ),

    Exercise(
        id = "u150_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merindukan",
        sentenceWithBlank = "想念 (________)",
        targetHanzi = "想念",
        targetPinyin = "xiǎngniàn",
        correctAnswer = "xiangnian",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "想念"
    ),

    Exercise(
        id = "u150_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 想念 家人。",
        targetPinyin = "Wǒ hěn xiǎngniàn jiārén.",
        targetTranslation = "Saya sangat merindukan keluarga.",
        correctAnswer = "Saya sangat merindukan keluarga.",
        audioToSpeak = "我很想念家人。",
        options = listOf(
            "Saya sangat merindukan keluarga.",
            "Pola pikirnya sangat cepat.",
            "Kita harus membuka pikiran dan berani berinovasi.",
            "Saat menghadapi masalah harus tenang berpikir."
        )
    ),

    Exercise(
        id = "u150_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 可以 随意 坐。",
        targetPinyin = "Zhèlǐ kěyǐ suíyì zuò.",
        targetTranslation = "Di sini boleh duduk sesuka hati.",
        correctAnswer = "Di sini boleh duduk sesuka hati.",
        illustrationRes = 0,
        audioToSpeak = "这里可以随意坐。",
        options = listOf(
            "Di sini boleh duduk sesuka hati.",
            "Silakan pesan makanan favoritmu dengan santai.",
            "Dia menyampaikan pidato.",
            "Pihak resmi merilis pengumuman."
        )
    ),

    Exercise(
        id = "u150_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat merindukan keluarga.",
        targetHanzi = "我 很 想念 家人。",
        targetPinyin = "Wǒ hěn xiǎngniàn jiārén.",
        wordChips = listOf("我:Wǒ", "想念:xiǎngniàn", "家人。:jiārén.", "很:hěn"),
        correctAnswer = "我,很,想念,家人。",
        illustrationRes = 0,
        audioToSpeak = "我很想念家人。"
    ),

    Exercise(
        id = "u150_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini boleh duduk sesuka hati.",
        targetHanzi = "这里 可以 随意 坐。",
        targetPinyin = "Zhèlǐ kěyǐ suíyì zuò.",
        wordChips = listOf("这里:Zhèlǐ", "可以:kěyǐ", "坐。:zuò.", "随意:suíyì"),
        correctAnswer = "这里,可以,随意,坐。",
        audioToSpeak = "这里可以随意坐。"
    )
)

val bab150Stage4Part2Exercises = listOf(
    Exercise(
        id = "u150_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想念",
        targetPinyin = "xiǎngniàn",
        targetTranslation = "Merindukan",
        correctAnswer = "Merindukan",
        audioToSpeak = "想念",
        pictureOptions = listOf(
            PictureOption("u150_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u150_s4_p2_opt1_1", "Merindukan", "", R.drawable.art_rel_aunt, true),
            PictureOption("u150_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u150_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u150_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随意",
        targetPinyin = "suíyì",
        targetTranslation = "Sesuka hati / santai",
        correctAnswer = "Sesuka hati / santai",
        audioToSpeak = "随意",
        pictureOptions = listOf(
            PictureOption("u150_s4_p2_opt2_1", "Sesuka hati / santai", "", R.drawable.art_weather_snow, true),
            PictureOption("u150_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u150_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u150_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u150_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想象",
        targetPinyin = "xiǎngxiàng",
        targetTranslation = "Membayangkan",
        correctAnswer = "Membayangkan",
        audioToSpeak = "想象",
        pictureOptions = listOf(
            PictureOption("u150_s4_p2_q3_pc1_opt2", "Membayangkan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u150_s4_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u150_s4_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s4_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u150_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s4_p2_m3_1", "想象", "xiǎngxiàng", "Membayangkan"),
            MatchPairItem("u150_s4_p2_m3_2", "想念", "xiǎngniàn", "Merindukan"),
            MatchPairItem("u150_s4_p2_m3_3", "随意", "suíyì", "Sesuka hati / santai")
        )
    ),

    Exercise(
        id = "u150_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merindukan",
        sentenceWithBlank = "想念 (________)",
        targetHanzi = "想念",
        targetPinyin = "xiǎngniàn",
        correctAnswer = "xiangnian",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "想念"
    ),

    Exercise(
        id = "u150_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sesuka hati / santai",
        sentenceWithBlank = "随意 (________)",
        targetHanzi = "随意",
        targetPinyin = "suíyì",
        correctAnswer = "suiyi",
        keyboardKeys = listOf("s", "u", "i", "y", "a", "e", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "随意"
    ),

    Exercise(
        id = "u150_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "结果 比 我 想象 的 好。",
        targetPinyin = "Jiéguǒ bǐ wǒ xiǎngxiàng de hǎo.",
        targetTranslation = "Hasilnya lebih baik dari yang saya bayangkan.",
        correctAnswer = "Hasilnya lebih baik dari yang saya bayangkan.",
        audioToSpeak = "结果比我想象的好。",
        options = listOf(
            "Hasilnya lebih baik dari yang saya bayangkan.",
            "Kita harus membuka pikiran dan berani berinovasi.",
            "Saat menghadapi masalah harus tenang berpikir.",
            "Saya sangat merindukan keluarga."
        )
    ),

    Exercise(
        id = "u150_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 随意 点 喜欢 的 菜。",
        targetPinyin = "Qǐng suíyì diǎn xǐhuan de cài.",
        targetTranslation = "Silakan pesan makanan favoritmu dengan santai.",
        correctAnswer = "Silakan pesan makanan favoritmu dengan santai.",
        illustrationRes = 0,
        audioToSpeak = "请随意点喜欢的菜。",
        options = listOf(
            "Silakan pesan makanan favoritmu dengan santai.",
            "Dia menyampaikan pidato.",
            "Pihak resmi merilis pengumuman.",
            "Selamat datang mengunjungi situs web kami."
        )
    ),

    Exercise(
        id = "u150_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hasilnya lebih baik dari yang saya bayangkan.",
        targetHanzi = "结果 比 我 想象 的 好。",
        targetPinyin = "Jiéguǒ bǐ wǒ xiǎngxiàng de hǎo.",
        wordChips = listOf("我:wǒ", "结果:Jiéguǒ", "的:de", "好。:hǎo.", "比:bǐ", "想象:xiǎngxiàng"),
        correctAnswer = "结果,比,我,想象,的,好。",
        illustrationRes = 0,
        audioToSpeak = "结果比我想象的好。"
    ),

    Exercise(
        id = "u150_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan pesan makanan favoritmu dengan santai.",
        targetHanzi = "请 随意 点 喜欢 的 菜。",
        targetPinyin = "Qǐng suíyì diǎn xǐhuan de cài.",
        wordChips = listOf("的:de", "喜欢:xǐhuan", "请:Qǐng", "随意:suíyì", "菜。:cài.", "点:diǎn"),
        correctAnswer = "请,随意,点,喜欢,的,菜。",
        audioToSpeak = "请随意点喜欢的菜。"
    )
)
