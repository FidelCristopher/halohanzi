package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage4Part1Exercises = listOf(
    Exercise(
        id = "u104_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我十分感谢你。",
        targetPinyin = "Wǒ shífēn gǎnxiè nǐ.",
        targetTranslation = "Aku sangat berterima kasih padamu.",
        dialogueSpeakerText = "我完全同意你的看法。",
        dialogueSpeakerPinyin = "Wǒ wánquán tóngyì nǐde kànfǎ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("感谢:gǎnxiè", "十分:shífēn", "你。:nǐ.", "我:Wǒ"),
        correctAnswer = "我,十分,感谢,你。",
        audioToSpeak = "我十分感谢你。"
    ),
    Exercise(
        id = "u104_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我完全同意你的看法。",
        targetPinyin = "Wǒ wánquán tóngyì nǐde kànfǎ.",
        targetTranslation = "Aku sepenuhnya setuju dengan pendapatmu.",
        dialogueSpeakerText = "我十分感谢你。",
        dialogueSpeakerPinyin = "Wǒ shífēn gǎnxiè nǐ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看法。:kànfǎ.", "同意:tóngyì", "你的:nǐde", "我:Wǒ", "完全:wánquán"),
        correctAnswer = "我,完全,同意,你的,看法。",
        audioToSpeak = "我完全同意你的看法。"
    ),
    Exercise(
        id = "u104_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我十分感谢你。",
        targetPinyin = "Wǒ shífēn gǎnxiè nǐ.",
        targetTranslation = "Aku sangat berterima kasih padamu.",
        sentenceWithBlank = "____ 十分 感谢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "感谢:gǎnxiè", "十分:shífēn"),
        correctAnswer = "我,你。",
        audioToSpeak = "我十分感谢你。"
    ),
    Exercise(
        id = "u104_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我完全同意你的看法。",
        targetPinyin = "Wǒ wánquán tóngyì nǐde kànfǎ.",
        targetTranslation = "Aku sepenuhnya setuju dengan pendapatmu.",
        sentenceWithBlank = "____ 完全 同意 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "看法。:kànfǎ.", "同意:tóngyì", "你的:nǐde"),
        correctAnswer = "我,看法。",
        audioToSpeak = "我完全同意你的看法。"
    ),
    Exercise(
        id = "u104_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十分",
        targetPinyin = "shífēn",
        targetTranslation = "Sangat / amat",
        correctAnswer = "Sangat / amat",
        audioToSpeak = "十分",
        pictureOptions = listOf(
            PictureOption("u104_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u104_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u104_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u104_s4_p1_opt1_1", "Sangat / amat", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u104_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完全",
        targetPinyin = "wánquán",
        targetTranslation = "Sepenuhnya / mutlak",
        correctAnswer = "Sepenuhnya / mutlak",
        audioToSpeak = "完全",
        pictureOptions = listOf(
            PictureOption("u104_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u104_s4_p1_opt2_1", "Sepenuhnya / mutlak", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u104_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u104_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u104_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全",
        targetPinyin = "quán",
        targetTranslation = "Seluruhnya / lengkap",
        correctAnswer = "Seluruhnya / lengkap",
        audioToSpeak = "全",
        pictureOptions = listOf(
            PictureOption("u104_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u104_s4_p1_q3_pc1_opt3", "Seluruhnya / lengkap", "", R.drawable.art_med_healthy, true),
            PictureOption("u104_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u104_s4_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u104_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s4_p1_m3_1", "十分", "shífēn", "Sangat / amat"),
            MatchPairItem("u104_s4_p1_m3_2", "完全", "wánquán", "Sepenuhnya / mutlak"),
            MatchPairItem("u104_s4_p1_m3_3", "全", "quán", "Seluruhnya / lengkap")
        )
    ),

    Exercise(
        id = "u104_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sangat / amat",
        sentenceWithBlank = "十分 (________)",
        targetHanzi = "十分",
        targetPinyin = "shífēn",
        correctAnswer = "shifen",
        keyboardKeys = listOf("s", "h", "i", "f", "e", "n", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "十分"
    ),

    Exercise(
        id = "u104_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sepenuhnya / mutlak",
        sentenceWithBlank = "完全 (________)",
        targetHanzi = "完全",
        targetPinyin = "wánquán",
        correctAnswer = "wanquan",
        keyboardKeys = listOf("w", "a", "n", "q", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "完全"
    ),

    Exercise(
        id = "u104_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 十分 感谢 你。",
        targetPinyin = "Wǒ shífēn gǎnxiè nǐ.",
        targetTranslation = "Aku sangat berterima kasih padamu.",
        correctAnswer = "Aku sangat berterima kasih padamu.",
        audioToSpeak = "我十分感谢你。",
        options = listOf(
            "Aku sangat berterima kasih padamu.",
            "Jangan hanya bicara, harus dikerjakan.",
            "Aku baru belajar selama dua bulan saja.",
            "Jangan hanya bermain, harus belajar juga."
        )
    ),

    Exercise(
        id = "u104_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 完全 同意 你的 看法。",
        targetPinyin = "Wǒ wánquán tóngyì nǐde kànfǎ.",
        targetTranslation = "Aku sepenuhnya setuju dengan pendapatmu.",
        correctAnswer = "Aku sepenuhnya setuju dengan pendapatmu.",
        illustrationRes = 0,
        audioToSpeak = "我完全同意你的看法。",
        options = listOf(
            "Aku sepenuhnya setuju dengan pendapatmu.",
            "Masakan hari ini sudah kuhabiskan seluruhnya.",
            "Dia sebenarnya pergi ke mana?",
            "Soal ini sesungguhnya tidak sulit."
        )
    ),

    Exercise(
        id = "u104_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku sangat berterima kasih padamu.",
        targetHanzi = "我 十分 感谢 你。",
        targetPinyin = "Wǒ shífēn gǎnxiè nǐ.",
        wordChips = listOf("感谢:gǎnxiè", "十分:shífēn", "你。:nǐ.", "我:Wǒ"),
        correctAnswer = "我,十分,感谢,你。",
        illustrationRes = 0,
        audioToSpeak = "我十分感谢你。"
    ),

    Exercise(
        id = "u104_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sepenuhnya setuju dengan pendapatmu.",
        targetHanzi = "我 完全 同意 你的 看法。",
        targetPinyin = "Wǒ wánquán tóngyì nǐde kànfǎ.",
        wordChips = listOf("看法。:kànfǎ.", "同意:tóngyì", "你的:nǐde", "我:Wǒ", "完全:wánquán"),
        correctAnswer = "我,完全,同意,你的,看法。",
        audioToSpeak = "我完全同意你的看法。"
    )
)

val bab104Stage4Part2Exercises = listOf(
    Exercise(
        id = "u104_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完全",
        targetPinyin = "wánquán",
        targetTranslation = "Sepenuhnya / mutlak",
        correctAnswer = "Sepenuhnya / mutlak",
        audioToSpeak = "完全",
        pictureOptions = listOf(
            PictureOption("u104_s4_p2_opt1_1", "Sepenuhnya / mutlak", "", R.drawable.art_digi_camera, true),
            PictureOption("u104_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u104_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u104_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u104_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全",
        targetPinyin = "quán",
        targetTranslation = "Seluruhnya / lengkap",
        correctAnswer = "Seluruhnya / lengkap",
        audioToSpeak = "全",
        pictureOptions = listOf(
            PictureOption("u104_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u104_s4_p2_opt2_1", "Seluruhnya / lengkap", "", R.drawable.art_med_healthy, true),
            PictureOption("u104_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u104_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u104_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十分",
        targetPinyin = "shífēn",
        targetTranslation = "Sangat / amat",
        correctAnswer = "Sangat / amat",
        audioToSpeak = "十分",
        pictureOptions = listOf(
            PictureOption("u104_s4_p2_q3_pc1_opt2", "Sangat / amat", "", R.drawable.art_time_clock, true),
            PictureOption("u104_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u104_s4_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u104_s4_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u104_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s4_p2_m3_1", "十分", "shífēn", "Sangat / amat"),
            MatchPairItem("u104_s4_p2_m3_2", "完全", "wánquán", "Sepenuhnya / mutlak"),
            MatchPairItem("u104_s4_p2_m3_3", "全", "quán", "Seluruhnya / lengkap")
        )
    ),

    Exercise(
        id = "u104_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sepenuhnya / mutlak",
        sentenceWithBlank = "完全 (________)",
        targetHanzi = "完全",
        targetPinyin = "wánquán",
        correctAnswer = "wanquan",
        keyboardKeys = listOf("w", "a", "n", "q", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "完全"
    ),

    Exercise(
        id = "u104_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seluruhnya / lengkap",
        sentenceWithBlank = "全 (________)",
        targetHanzi = "全",
        targetPinyin = "quán",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "全"
    ),

    Exercise(
        id = "u104_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全 班 同学 都 喜欢 他。",
        targetPinyin = "Quán bān tóngxué dōu xǐhuan tā.",
        targetTranslation = "Seluruh teman sekelas menyukainya.",
        correctAnswer = "Seluruh teman sekelas menyukainya.",
        audioToSpeak = "全班同学都喜欢他。",
        options = listOf(
            "Seluruh teman sekelas menyukainya.",
            "Aku baru belajar selama dua bulan saja.",
            "Jangan hanya bermain, harus belajar juga.",
            "Aku sangat berterima kasih padamu."
        )
    ),

    Exercise(
        id = "u104_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天的 菜 我 全 吃 完了。",
        targetPinyin = "Jīntiānde cài wǒ quán chī wánle.",
        targetTranslation = "Masakan hari ini sudah kuhabiskan seluruhnya.",
        correctAnswer = "Masakan hari ini sudah kuhabiskan seluruhnya.",
        illustrationRes = 0,
        audioToSpeak = "今天的菜我全吃完了。",
        options = listOf(
            "Masakan hari ini sudah kuhabiskan seluruhnya.",
            "Dia sebenarnya pergi ke mana?",
            "Soal ini sesungguhnya tidak sulit.",
            "Kelihatannya sulit, sebenarnya sangat sederhana."
        )
    ),

    Exercise(
        id = "u104_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh teman sekelas menyukainya.",
        targetHanzi = "全 班 同学 都 喜欢 他。",
        targetPinyin = "Quán bān tóngxué dōu xǐhuan tā.",
        wordChips = listOf("他。:tā.", "班:bān", "都:dōu", "喜欢:xǐhuan", "全:Quán", "同学:tóngxué"),
        correctAnswer = "全,班,同学,都,喜欢,他。",
        illustrationRes = 0,
        audioToSpeak = "全班同学都喜欢他。"
    ),

    Exercise(
        id = "u104_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan hari ini sudah kuhabiskan seluruhnya.",
        targetHanzi = "今天的 菜 我 全 吃 完了。",
        targetPinyin = "Jīntiānde cài wǒ quán chī wánle.",
        wordChips = listOf("今天的:Jīntiānde", "吃:chī", "全:quán", "菜:cài", "完了。:wánle.", "我:wǒ"),
        correctAnswer = "今天的,菜,我,全,吃,完了。",
        audioToSpeak = "今天的菜我全吃完了。"
    )
)
