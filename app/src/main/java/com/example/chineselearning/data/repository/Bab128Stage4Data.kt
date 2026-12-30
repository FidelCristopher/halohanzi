package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab128Stage4Part1Exercises = listOf(
    Exercise(
        id = "u128_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我从不喝咖啡。",
        targetPinyin = "Wǒ cóngbù hē kāfēi.",
        targetTranslation = "Saya tidak pernah minum kopi.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "从不:cóngbù", "咖啡。:kāfēi.", "喝:hē"),
        correctAnswer = "我,从不,喝,咖啡。",
        audioToSpeak = "我从不喝咖啡。"
    ),
    Exercise(
        id = "u128_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天热得不得了。",
        targetPinyin = "Jīntiān rè de bùdéliǎo.",
        targetTranslation = "Hari ini panasnya luar biasa.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("热:rè", "得:de", "今天:Jīntiān", "不得了。:bùdéliǎo."),
        correctAnswer = "今天,热,得,不得了。",
        audioToSpeak = "今天热得不得了。"
    ),
    Exercise(
        id = "u128_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我从不喝咖啡。",
        targetPinyin = "Wǒ cóngbù hē kāfēi.",
        targetTranslation = "Saya tidak pernah minum kopi.",
        sentenceWithBlank = "____ 从不 喝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "咖啡。:kāfēi.", "从不:cóngbù", "喝:hē"),
        correctAnswer = "我,咖啡。",
        audioToSpeak = "我从不喝咖啡。"
    ),
    Exercise(
        id = "u128_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天热得不得了。",
        targetPinyin = "Jīntiān rè de bùdéliǎo.",
        targetTranslation = "Hari ini panasnya luar biasa.",
        sentenceWithBlank = "____ 热 得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "不得了。:bùdéliǎo.", "热:rè", "得:de"),
        correctAnswer = "今天,不得了。",
        audioToSpeak = "今天热得不得了。"
    ),
    Exercise(
        id = "u128_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不幸",
        targetPinyin = "búxìng",
        targetTranslation = "malang, sial",
        correctAnswer = "malang, sial",
        audioToSpeak = "不幸",
        pictureOptions = listOf(
            PictureOption("u128_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u128_s4_p1_opt1_1", "malang, sial", "", R.drawable.art_rel_care, true),
            PictureOption("u128_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u128_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u128_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不得了",
        targetPinyin = "bùdéliǎo",
        targetTranslation = "parah, luar biasa",
        correctAnswer = "parah, luar biasa",
        audioToSpeak = "不得了",
        pictureOptions = listOf(
            PictureOption("u128_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u128_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u128_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u128_s4_p1_opt2_1", "parah, luar biasa", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u128_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从不",
        targetPinyin = "cóng bù",
        targetTranslation = "tidak pernah",
        correctAnswer = "tidak pernah",
        audioToSpeak = "从不",
        pictureOptions = listOf(
            PictureOption("u128_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u128_s4_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u128_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u128_s4_p1_q3_pc1_opt4", "tidak pernah", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u128_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s4_p1_m3_1", "不幸", "búxìng", "malang, sial"),
            MatchPairItem("u128_s4_p1_m3_2", "不得了", "bùdéliǎo", "parah, luar biasa"),
            MatchPairItem("u128_s4_p1_m3_3", "从不", "cóng bù", "tidak pernah")
        )
    ),

    Exercise(
        id = "u128_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malang, sial",
        sentenceWithBlank = "不幸 (________)",
        targetHanzi = "不幸",
        targetPinyin = "búxìng",
        correctAnswer = "buxing",
        keyboardKeys = listOf("b", "u", "x", "i", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "不幸"
    ),

    Exercise(
        id = "u128_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "parah, luar biasa",
        sentenceWithBlank = "不得了 (________)",
        targetHanzi = "不得了",
        targetPinyin = "bùdéliǎo",
        correctAnswer = "budeliao",
        keyboardKeys = listOf("b", "u", "d", "e", "l", "i", "a", "o", "n", "g", "h", "s"),
        audioToSpeak = "不得了"
    ),

    Exercise(
        id = "u128_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 从不 喝 咖啡。",
        targetPinyin = "Wǒ cóngbù hē kāfēi.",
        targetTranslation = "Saya tidak pernah minum kopi.",
        correctAnswer = "Saya tidak pernah minum kopi.",
        audioToSpeak = "我从不喝咖啡。",
        options = listOf(
            "Saya tidak pernah minum kopi.",
            "Ini adalah kebiasaan buruk.",
            "Laporan ini sama sekali tidak sesuai fakta.",
            "Kita harus mengubah kebiasaan buruk begadang."
        )
    ),

    Exercise(
        id = "u128_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 热 得 不得了。",
        targetPinyin = "Jīntiān rè de bùdéliǎo.",
        targetTranslation = "Hari ini panasnya luar biasa.",
        correctAnswer = "Hari ini panasnya luar biasa.",
        illustrationRes = 0,
        audioToSpeak = "今天热得不得了。",
        options = listOf(
            "Hari ini panasnya luar biasa.",
            "Perut sakit luar biasa, cepat ke rumah sakit.",
            "Masakan ini terlalu hambar.",
            "Silakan istirahat secukupnya sebentar."
        )
    ),

    Exercise(
        id = "u128_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tidak pernah minum kopi.",
        targetHanzi = "我 从不 喝 咖啡。",
        targetPinyin = "Wǒ cóngbù hē kāfēi.",
        wordChips = listOf("我:Wǒ", "从不:cóngbù", "咖啡。:kāfēi.", "喝:hē"),
        correctAnswer = "我,从不,喝,咖啡。",
        illustrationRes = 0,
        audioToSpeak = "我从不喝咖啡。"
    ),

    Exercise(
        id = "u128_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini panasnya luar biasa.",
        targetHanzi = "今天 热 得 不得了。",
        targetPinyin = "Jīntiān rè de bùdéliǎo.",
        wordChips = listOf("热:rè", "得:de", "今天:Jīntiān", "不得了。:bùdéliǎo."),
        correctAnswer = "今天,热,得,不得了。",
        audioToSpeak = "今天热得不得了。"
    )
)

val bab128Stage4Part2Exercises = listOf(
    Exercise(
        id = "u128_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不得了",
        targetPinyin = "bùdéliǎo",
        targetTranslation = "parah, luar biasa",
        correctAnswer = "parah, luar biasa",
        audioToSpeak = "不得了",
        pictureOptions = listOf(
            PictureOption("u128_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u128_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u128_s4_p2_opt1_1", "parah, luar biasa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u128_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u128_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从不",
        targetPinyin = "cóng bù",
        targetTranslation = "tidak pernah",
        correctAnswer = "tidak pernah",
        audioToSpeak = "从不",
        pictureOptions = listOf(
            PictureOption("u128_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u128_s4_p2_opt2_1", "tidak pernah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u128_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u128_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u128_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不幸",
        targetPinyin = "búxìng",
        targetTranslation = "malang, sial",
        correctAnswer = "malang, sial",
        audioToSpeak = "不幸",
        pictureOptions = listOf(
            PictureOption("u128_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u128_s4_p2_q3_pc1_opt4", "malang, sial", "", R.drawable.art_rel_care, true),
            PictureOption("u128_s4_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u128_s4_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u128_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s4_p2_m3_1", "不幸", "búxìng", "malang, sial"),
            MatchPairItem("u128_s4_p2_m3_2", "不得了", "bùdéliǎo", "parah, luar biasa"),
            MatchPairItem("u128_s4_p2_m3_3", "从不", "cóng bù", "tidak pernah")
        )
    ),

    Exercise(
        id = "u128_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "parah, luar biasa",
        sentenceWithBlank = "不得了 (________)",
        targetHanzi = "不得了",
        targetPinyin = "bùdéliǎo",
        correctAnswer = "budeliao",
        keyboardKeys = listOf("b", "u", "d", "e", "l", "i", "a", "o", "n", "g", "h", "s"),
        audioToSpeak = "不得了"
    ),

    Exercise(
        id = "u128_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak pernah",
        sentenceWithBlank = "从不 (________)",
        targetHanzi = "从不",
        targetPinyin = "cóng bù",
        correctAnswer = "congbu",
        keyboardKeys = listOf("c", "o", "n", "g", "b", "u", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "从不"
    ),

    Exercise(
        id = "u128_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 昨晚 不幸 得了 重感冒。",
        targetPinyin = "Tā zuówǎn búxìng déle zhònggǎnmào.",
        targetTranslation = "Dia semalam sayangnya terkena flu berat.",
        correctAnswer = "Dia semalam sayangnya terkena flu berat.",
        audioToSpeak = "他昨晚不幸得了重感冒。",
        options = listOf(
            "Dia semalam sayangnya terkena flu berat.",
            "Laporan ini sama sekali tidak sesuai fakta.",
            "Kita harus mengubah kebiasaan buruk begadang.",
            "Saya tidak pernah minum kopi."
        )
    ),

    Exercise(
        id = "u128_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "肚子 疼得 不得了， 快 去 医院。",
        targetPinyin = "Dùzi téngde bùdéliǎo, kuài qù yīyuàn.",
        targetTranslation = "Perut sakit luar biasa, cepat ke rumah sakit.",
        correctAnswer = "Perut sakit luar biasa, cepat ke rumah sakit.",
        illustrationRes = 0,
        audioToSpeak = "肚子疼得不得了，快去医院。",
        options = listOf(
            "Perut sakit luar biasa, cepat ke rumah sakit.",
            "Masakan ini terlalu hambar.",
            "Silakan istirahat secukupnya sebentar.",
            "Berlari bisa membantu tubuh membakar lemak."
        )
    ),

    Exercise(
        id = "u128_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia semalam sayangnya terkena flu berat.",
        targetHanzi = "他 昨晚 不幸 得了 重感冒。",
        targetPinyin = "Tā zuówǎn búxìng déle zhònggǎnmào.",
        wordChips = listOf("重感冒。:zhònggǎnmào.", "昨晚:zuówǎn", "得了:déle", "不幸:búxìng", "他:Tā"),
        correctAnswer = "他,昨晚,不幸,得了,重感冒。",
        illustrationRes = 0,
        audioToSpeak = "他昨晚不幸得了重感冒。"
    ),

    Exercise(
        id = "u128_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perut sakit luar biasa, cepat ke rumah sakit.",
        targetHanzi = "肚子 疼得 不得了， 快 去 医院。",
        targetPinyin = "Dùzi téngde bùdéliǎo, kuài qù yīyuàn.",
        wordChips = listOf("疼得:téngde", "快:kuài", "肚子:Dùzi", "医院。:yīyuàn.", "不得了，:bùdéliǎo,", "去:qù"),
        correctAnswer = "肚子,疼得,不得了，,快,去,医院。",
        audioToSpeak = "肚子疼得不得了，快去医院。"
    )
)
