package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage3Part1Exercises = listOf(
    Exercise(
        id = "u182_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快走不然迟到了。",
        targetPinyin = "Kuài zǒu bùrán chídào le.",
        targetTranslation = "Cepat jalan, kalau tidak nanti terlambat.",
        dialogueSpeakerText = "要不我们明天去？",
        dialogueSpeakerPinyin = "Yàobù wǒmen míngtiān qù?",
        dialogueBlankIsFirst = true,
        wordChips = listOf("快:Kuài", "走:zǒu", "迟到:chídào", "不然:bùrán", "了。:le."),
        correctAnswer = "快,走,不然,迟到,了。",
        audioToSpeak = "快走不然迟到了。"
    ),
    Exercise(
        id = "u182_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "要不我们明天去？",
        targetPinyin = "Yàobù wǒmen míngtiān qù?",
        targetTranslation = "Bagaimana kalau kita pergi besok?",
        dialogueSpeakerText = "快走不然迟到了。",
        dialogueSpeakerPinyin = "Kuài zǒu bùrán chídào le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("明天:míngtiān", "要不:Yàobù", "我们:wǒmen", "去？:qù?"),
        correctAnswer = "要不,我们,明天,去？",
        audioToSpeak = "要不我们明天去？"
    ),
    Exercise(
        id = "u182_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快走不然迟到了。",
        targetPinyin = "Kuài zǒu bùrán chídào le.",
        targetTranslation = "Cepat jalan, kalau tidak nanti terlambat.",
        sentenceWithBlank = "____ 走 不然 迟到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "了。:le.", "走:zǒu", "迟到:chídào"),
        correctAnswer = "快,了。",
        audioToSpeak = "快走不然迟到了。"
    ),
    Exercise(
        id = "u182_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "要不我们明天去？",
        targetPinyin = "Yàobù wǒmen míngtiān qù?",
        targetTranslation = "Bagaimana kalau kita pergi besok?",
        sentenceWithBlank = "____ 我们 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("要不:Yàobù", "去？:qù?", "明天:míngtiān", "我们:wǒmen"),
        correctAnswer = "要不,去？",
        audioToSpeak = "要不我们明天去？"
    ),
    Exercise(
        id = "u182_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不然",
        targetPinyin = "bùrán",
        targetTranslation = "kalau tidak, jika tidak",
        correctAnswer = "kalau tidak, jika tidak",
        audioToSpeak = "不然",
        pictureOptions = listOf(
            PictureOption("u182_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u182_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s3_p1_opt1_1", "kalau tidak, jika tidak", "", R.drawable.art_med_healthy, true),
            PictureOption("u182_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u182_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要不",
        targetPinyin = "yàobù",
        targetTranslation = "kalau tidak, bagaimana kalau",
        correctAnswer = "kalau tidak, bagaimana kalau",
        audioToSpeak = "要不",
        pictureOptions = listOf(
            PictureOption("u182_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u182_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u182_s3_p1_opt2_1", "kalau tidak, bagaimana kalau", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u182_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要不是",
        targetPinyin = "yàobúshì",
        targetTranslation = "kalau bukan karena",
        correctAnswer = "kalau bukan karena",
        audioToSpeak = "要不是",
        pictureOptions = listOf(
            PictureOption("u182_s3_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s3_p1_q3_pc1_opt3", "kalau bukan karena", "", R.drawable.art_edu_study, true),
            PictureOption("u182_s3_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u182_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u182_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s3_p1_m3_1", "不然", "bùrán", "kalau tidak, jika tidak"),
            MatchPairItem("u182_s3_p1_m3_2", "要不", "yàobù", "kalau tidak, bagaimana kalau"),
            MatchPairItem("u182_s3_p1_m3_3", "要不是", "yàobúshì", "kalau bukan karena")
        )
    ),

    Exercise(
        id = "u182_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalau tidak, jika tidak",
        sentenceWithBlank = "不然 (________)",
        targetHanzi = "不然",
        targetPinyin = "bùrán",
        correctAnswer = "buran",
        keyboardKeys = listOf("b", "u", "r", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "不然"
    ),

    Exercise(
        id = "u182_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalau tidak, bagaimana kalau",
        sentenceWithBlank = "要不 (________)",
        targetHanzi = "要不",
        targetPinyin = "yàobù",
        correctAnswer = "yaobu",
        keyboardKeys = listOf("y", "a", "o", "b", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "要不"
    ),

    Exercise(
        id = "u182_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 走 不然 迟到 了。",
        targetPinyin = "Kuài zǒu bùrán chídào le.",
        targetTranslation = "Cepat jalan, kalau tidak nanti terlambat.",
        correctAnswer = "Cepat jalan, kalau tidak nanti terlambat.",
        audioToSpeak = "快走不然迟到了。",
        options = listOf(
            "Cepat jalan, kalau tidak nanti terlambat.",
            "Ia sangat sibuk sehingga tidak pergi.",
            "Bagaimana kalau kita pergi besok?",
            "Kalau bukan karena kamu, saya pasti sudah lupa."
        )
    ),

    Exercise(
        id = "u182_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "要不 我们 明天 去？",
        targetPinyin = "Yàobù wǒmen míngtiān qù?",
        targetTranslation = "Bagaimana kalau kita pergi besok?",
        correctAnswer = "Bagaimana kalau kita pergi besok?",
        illustrationRes = 0,
        audioToSpeak = "要不我们明天去？",
        options = listOf(
            "Bagaimana kalau kita pergi besok?",
            "Ponsel sudah terhubung ke jaringan.",
            "Waktunya sudah mendekati pukul sepuluh.",
            "Jembatan ini menghubungkan dua kota."
        )
    ),

    Exercise(
        id = "u182_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cepat jalan, kalau tidak nanti terlambat.",
        targetHanzi = "快 走 不然 迟到 了。",
        targetPinyin = "Kuài zǒu bùrán chídào le.",
        wordChips = listOf("快:Kuài", "走:zǒu", "迟到:chídào", "不然:bùrán", "了。:le."),
        correctAnswer = "快,走,不然,迟到,了。",
        illustrationRes = 0,
        audioToSpeak = "快走不然迟到了。"
    ),

    Exercise(
        id = "u182_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimana kalau kita pergi besok?",
        targetHanzi = "要不 我们 明天 去？",
        targetPinyin = "Yàobù wǒmen míngtiān qù?",
        wordChips = listOf("明天:míngtiān", "要不:Yàobù", "我们:wǒmen", "去？:qù?"),
        correctAnswer = "要不,我们,明天,去？",
        audioToSpeak = "要不我们明天去？"
    )
)

val bab182Stage3Part2Exercises = listOf(
    Exercise(
        id = "u182_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要不",
        targetPinyin = "yàobù",
        targetTranslation = "kalau tidak, bagaimana kalau",
        correctAnswer = "kalau tidak, bagaimana kalau",
        audioToSpeak = "要不",
        pictureOptions = listOf(
            PictureOption("u182_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u182_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u182_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u182_s3_p2_opt1_1", "kalau tidak, bagaimana kalau", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u182_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要不是",
        targetPinyin = "yàobúshì",
        targetTranslation = "kalau bukan karena",
        correctAnswer = "kalau bukan karena",
        audioToSpeak = "要不是",
        pictureOptions = listOf(
            PictureOption("u182_s3_p2_opt2_1", "kalau bukan karena", "", R.drawable.art_edu_study, true),
            PictureOption("u182_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u182_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u182_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不然",
        targetPinyin = "bùrán",
        targetTranslation = "kalau tidak, jika tidak",
        correctAnswer = "kalau tidak, jika tidak",
        audioToSpeak = "不然",
        pictureOptions = listOf(
            PictureOption("u182_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u182_s3_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s3_p2_q3_pc1_opt3", "kalau tidak, jika tidak", "", R.drawable.art_med_healthy, true),
            PictureOption("u182_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u182_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s3_p2_m3_1", "不然", "bùrán", "kalau tidak, jika tidak"),
            MatchPairItem("u182_s3_p2_m3_2", "要不", "yàobù", "kalau tidak, bagaimana kalau"),
            MatchPairItem("u182_s3_p2_m3_3", "要不是", "yàobúshì", "kalau bukan karena")
        )
    ),

    Exercise(
        id = "u182_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalau tidak, bagaimana kalau",
        sentenceWithBlank = "要不 (________)",
        targetHanzi = "要不",
        targetPinyin = "yàobù",
        correctAnswer = "yaobu",
        keyboardKeys = listOf("y", "a", "o", "b", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "要不"
    ),

    Exercise(
        id = "u182_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalau bukan karena",
        sentenceWithBlank = "要不是 (________)",
        targetHanzi = "要不是",
        targetPinyin = "yàobúshì",
        correctAnswer = "yaobushi",
        keyboardKeys = listOf("y", "a", "o", "b", "u", "s", "h", "i", "e", "n", "g", "t"),
        audioToSpeak = "要不是"
    ),

    Exercise(
        id = "u182_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "要不是 你 我 就 忘记 了。",
        targetPinyin = "Yàobúshì nǐ wǒ jiù wàngjì le.",
        targetTranslation = "Kalau bukan karena kamu, saya pasti sudah lupa.",
        correctAnswer = "Kalau bukan karena kamu, saya pasti sudah lupa.",
        audioToSpeak = "要不是你我就忘记了。",
        options = listOf(
            "Kalau bukan karena kamu, saya pasti sudah lupa.",
            "Cepat jalan, kalau tidak nanti terlambat.",
            "Bagaimana kalau kita pergi besok?",
            "Pakai baju lebih tebal, kalau tidak bisa masuk angin."
        )
    ),

    Exercise(
        id = "u182_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 穿 点 不然 会 感冒。",
        targetPinyin = "Duō chuān diǎn bùrán huì gǎnmào.",
        targetTranslation = "Pakai baju lebih tebal, kalau tidak bisa masuk angin.",
        correctAnswer = "Pakai baju lebih tebal, kalau tidak bisa masuk angin.",
        illustrationRes = 0,
        audioToSpeak = "多穿点不然会感冒。",
        options = listOf(
            "Pakai baju lebih tebal, kalau tidak bisa masuk angin.",
            "Waktunya sudah mendekati pukul sepuluh.",
            "Jembatan ini menghubungkan dua kota.",
            "Pariwisata mendorong perkembangan daerah setempat."
        )
    ),

    Exercise(
        id = "u182_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau bukan karena kamu, saya pasti sudah lupa.",
        targetHanzi = "要不是 你 我 就 忘记 了。",
        targetPinyin = "Yàobúshì nǐ wǒ jiù wàngjì le.",
        wordChips = listOf("要不是:Yàobúshì", "就:jiù", "我:wǒ", "了。:le.", "忘记:wàngjì", "你:nǐ"),
        correctAnswer = "要不是,你,我,就,忘记,了。",
        illustrationRes = 0,
        audioToSpeak = "要不是你我就忘记了。"
    ),

    Exercise(
        id = "u182_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pakai baju lebih tebal, kalau tidak bisa masuk angin.",
        targetHanzi = "多 穿 点 不然 会 感冒。",
        targetPinyin = "Duō chuān diǎn bùrán huì gǎnmào.",
        wordChips = listOf("感冒。:gǎnmào.", "会:huì", "不然:bùrán", "点:diǎn", "多:Duō", "穿:chuān"),
        correctAnswer = "多,穿,点,不然,会,感冒。",
        audioToSpeak = "多穿点不然会感冒。"
    )
)
