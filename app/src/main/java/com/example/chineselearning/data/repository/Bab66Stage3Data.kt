package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab66Stage3Part1Exercises = listOf(
    Exercise(
        id = "u66_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的工资很高。",
        targetPinyin = "Tāde gōngzī hěn gāo.",
        targetTranslation = "Gajinya sangat tinggi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工资:gōngzī", "高。:gāo.", "很:hěn", "他的:Tāde"),
        correctAnswer = "他的,工资,很,高。",
        audioToSpeak = "他的工资很高。"
    ),
    Exercise(
        id = "u66_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请支付费用。",
        targetPinyin = "Qǐng zhīfù fèiyong.",
        targetTranslation = "Silakan bayar biayanya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "费用。:fèiyong.", "支付:zhīfù"),
        correctAnswer = "请,支付,费用。",
        audioToSpeak = "请支付费用。"
    ),
    Exercise(
        id = "u66_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的工资很高。",
        targetPinyin = "Tāde gōngzī hěn gāo.",
        targetTranslation = "Gajinya sangat tinggi.",
        sentenceWithBlank = "____ 工资 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "高。:gāo.", "工资:gōngzī", "很:hěn"),
        correctAnswer = "他的,高。",
        audioToSpeak = "他的工资很高。"
    ),
    Exercise(
        id = "u66_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请支付费用。",
        targetPinyin = "Qǐng zhīfù fèiyong.",
        targetTranslation = "Silakan bayar biayanya.",
        sentenceWithBlank = "____ 支付 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "费用。:fèiyong.", "支付:zhīfù", "工资:gōngzī"),
        correctAnswer = "请,费用。",
        audioToSpeak = "请支付费用。"
    ),
    Exercise(
        id = "u66_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工资",
        targetPinyin = "gōngzī",
        targetTranslation = "Gaji / upah",
        correctAnswer = "Gaji / upah",
        audioToSpeak = "工资",
        pictureOptions = listOf(
            PictureOption("u66_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u66_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u66_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u66_s3_p1_opt1_1", "Gaji / upah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u66_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支付",
        targetPinyin = "zhīfù",
        targetTranslation = "Membayar",
        correctAnswer = "Membayar",
        audioToSpeak = "支付",
        pictureOptions = listOf(
            PictureOption("u66_s3_p1_opt2_1", "Membayar", "", R.drawable.art_pay_cashier, true),
            PictureOption("u66_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u66_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u66_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u66_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好处",
        targetPinyin = "hǎochù",
        targetTranslation = "Manfaat / keuntungan",
        correctAnswer = "Manfaat / keuntungan",
        audioToSpeak = "好处",
        pictureOptions = listOf(
            PictureOption("u66_s3_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u66_s3_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u66_s3_p1_q3_pc1_opt3", "Manfaat / keuntungan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u66_s3_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u66_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s3_p1_m3_1", "工资", "gōngzī", "Gaji / upah"),
            MatchPairItem("u66_s3_p1_m3_2", "支付", "zhīfù", "Membayar"),
            MatchPairItem("u66_s3_p1_m3_3", "好处", "hǎochù", "Manfaat / keuntungan")
        )
    ),

    Exercise(
        id = "u66_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gaji / upah",
        sentenceWithBlank = "工资 (________)",
        targetHanzi = "工资",
        targetPinyin = "gōngzī",
        correctAnswer = "gongzi",
        keyboardKeys = listOf("g", "o", "n", "z", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "工资"
    ),

    Exercise(
        id = "u66_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membayar",
        sentenceWithBlank = "支付 (________)",
        targetHanzi = "支付",
        targetPinyin = "zhīfù",
        correctAnswer = "zhifu",
        keyboardKeys = listOf("z", "h", "i", "f", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "支付"
    ),

    Exercise(
        id = "u66_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他的 工资 很 高。",
        targetPinyin = "Tāde gōngzī hěn gāo.",
        targetTranslation = "Gajinya sangat tinggi.",
        correctAnswer = "Gajinya sangat tinggi.",
        audioToSpeak = "他的工资很高。",
        options = listOf(
            "Gajinya sangat tinggi.",
            "Dia sepenuhnya memenuhi syarat rekrutmen.",
            "Silakan bayar biayanya.",
            "Olahraga punya banyak manfaat bagi tubuh."
        )
    ),

    Exercise(
        id = "u66_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 支付 费用。",
        targetPinyin = "Qǐng zhīfù fèiyong.",
        targetTranslation = "Silakan bayar biayanya.",
        correctAnswer = "Silakan bayar biayanya.",
        illustrationRes = 0,
        audioToSpeak = "请支付费用。",
        options = listOf(
            "Silakan bayar biayanya.",
            "Saya bisa menggunakan komputer.",
            "Ini sangat praktis.",
            "Uang ini digunakan untuk membeli peralatan baru."
        )
    ),

    Exercise(
        id = "u66_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gajinya sangat tinggi.",
        targetHanzi = "他的 工资 很 高。",
        targetPinyin = "Tāde gōngzī hěn gāo.",
        wordChips = listOf("工资:gōngzī", "高。:gāo.", "很:hěn", "他的:Tāde"),
        correctAnswer = "他的,工资,很,高。",
        illustrationRes = 0,
        audioToSpeak = "他的工资很高。"
    ),

    Exercise(
        id = "u66_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan bayar biayanya.",
        targetHanzi = "请 支付 费用。",
        targetPinyin = "Qǐng zhīfù fèiyong.",
        wordChips = listOf("请:Qǐng", "费用。:fèiyong.", "支付:zhīfù"),
        correctAnswer = "请,支付,费用。",
        audioToSpeak = "请支付费用。"
    )
)

val bab66Stage3Part2Exercises = listOf(
    Exercise(
        id = "u66_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支付",
        targetPinyin = "zhīfù",
        targetTranslation = "Membayar",
        correctAnswer = "Membayar",
        audioToSpeak = "支付",
        pictureOptions = listOf(
            PictureOption("u66_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u66_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u66_s3_p2_opt1_1", "Membayar", "", R.drawable.art_pay_cashier, true),
            PictureOption("u66_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u66_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好处",
        targetPinyin = "hǎochù",
        targetTranslation = "Manfaat / keuntungan",
        correctAnswer = "Manfaat / keuntungan",
        audioToSpeak = "好处",
        pictureOptions = listOf(
            PictureOption("u66_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u66_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u66_s3_p2_opt2_1", "Manfaat / keuntungan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u66_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u66_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工资",
        targetPinyin = "gōngzī",
        targetTranslation = "Gaji / upah",
        correctAnswer = "Gaji / upah",
        audioToSpeak = "工资",
        pictureOptions = listOf(
            PictureOption("u66_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u66_s3_p2_q3_pc1_opt3", "Gaji / upah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u66_s3_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u66_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u66_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s3_p2_m3_1", "工资", "gōngzī", "Gaji / upah"),
            MatchPairItem("u66_s3_p2_m3_2", "支付", "zhīfù", "Membayar"),
            MatchPairItem("u66_s3_p2_m3_3", "好处", "hǎochù", "Manfaat / keuntungan")
        )
    ),

    Exercise(
        id = "u66_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membayar",
        sentenceWithBlank = "支付 (________)",
        targetHanzi = "支付",
        targetPinyin = "zhīfù",
        correctAnswer = "zhifu",
        keyboardKeys = listOf("z", "h", "i", "f", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "支付"
    ),

    Exercise(
        id = "u66_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Manfaat / keuntungan",
        sentenceWithBlank = "好处 (________)",
        targetHanzi = "好处",
        targetPinyin = "hǎochù",
        correctAnswer = "haochu",
        keyboardKeys = listOf("h", "a", "o", "c", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "好处"
    ),

    Exercise(
        id = "u66_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动 对 身体 有 很多 好处。",
        targetPinyin = "Yùndòng duì shēntǐ yǒu hěnduō hǎochù.",
        targetTranslation = "Olahraga punya banyak manfaat bagi tubuh.",
        correctAnswer = "Olahraga punya banyak manfaat bagi tubuh.",
        audioToSpeak = "运动对身体有很多好处。",
        options = listOf(
            "Olahraga punya banyak manfaat bagi tubuh.",
            "Gajinya sangat tinggi.",
            "Silakan bayar biayanya.",
            "Perusahaan membayar gaji tepat waktu setiap bulan."
        )
    ),

    Exercise(
        id = "u66_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 每月 按时 支付 工资。",
        targetPinyin = "Gōngsī měiyuè ànshí zhīfù gōngzī.",
        targetTranslation = "Perusahaan membayar gaji tepat waktu setiap bulan.",
        correctAnswer = "Perusahaan membayar gaji tepat waktu setiap bulan.",
        illustrationRes = 0,
        audioToSpeak = "公司每月按时支付工资。",
        options = listOf(
            "Perusahaan membayar gaji tepat waktu setiap bulan.",
            "Ini sangat praktis.",
            "Uang ini digunakan untuk membeli peralatan baru.",
            "Kita harus mempertimbangkan kondisi nyata."
        )
    ),

    Exercise(
        id = "u66_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga punya banyak manfaat bagi tubuh.",
        targetHanzi = "运动 对 身体 有 很多 好处。",
        targetPinyin = "Yùndòng duì shēntǐ yǒu hěnduō hǎochù.",
        wordChips = listOf("好处。:hǎochù.", "很多:hěnduō", "对:duì", "运动:Yùndòng", "身体:shēntǐ", "有:yǒu"),
        correctAnswer = "运动,对,身体,有,很多,好处。",
        illustrationRes = 0,
        audioToSpeak = "运动对身体有很多好处。"
    ),

    Exercise(
        id = "u66_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan membayar gaji tepat waktu setiap bulan.",
        targetHanzi = "公司 每月 按时 支付 工资。",
        targetPinyin = "Gōngsī měiyuè ànshí zhīfù gōngzī.",
        wordChips = listOf("工资。:gōngzī.", "公司:Gōngsī", "支付:zhīfù", "按时:ànshí", "每月:měiyuè"),
        correctAnswer = "公司,每月,按时,支付,工资。",
        audioToSpeak = "公司每月按时支付工资。"
    )
)
