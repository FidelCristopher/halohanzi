package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab66Stage4Part1Exercises = listOf(
    Exercise(
        id = "u66_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我会使用电脑。",
        targetPinyin = "Wǒ huì shǐyòng diànnǎo.",
        targetTranslation = "Saya bisa menggunakan komputer.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "电脑。:diànnǎo.", "使用:shǐyòng", "会:huì"),
        correctAnswer = "我,会,使用,电脑。",
        audioToSpeak = "我会使用电脑。"
    ),
    Exercise(
        id = "u66_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个很实际。",
        targetPinyin = "Zhège hěn shíjì.",
        targetTranslation = "Ini sangat praktis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "实际。:shíjì.", "这个:Zhège"),
        correctAnswer = "这个,很,实际。",
        audioToSpeak = "这个很实际。"
    ),
    Exercise(
        id = "u66_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我会使用电脑。",
        targetPinyin = "Wǒ huì shǐyòng diànnǎo.",
        targetTranslation = "Saya bisa menggunakan komputer.",
        sentenceWithBlank = "____ 会 使用 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "电脑。:diànnǎo.", "使用:shǐyòng", "会:huì"),
        correctAnswer = "我,电脑。",
        audioToSpeak = "我会使用电脑。"
    ),
    Exercise(
        id = "u66_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个很实际。",
        targetPinyin = "Zhège hěn shíjì.",
        targetTranslation = "Ini sangat praktis.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "实际。:shíjì.", "很:hěn", "我:Wǒ"),
        correctAnswer = "这个,实际。",
        audioToSpeak = "这个很实际。"
    ),
    Exercise(
        id = "u66_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使用",
        targetPinyin = "shǐyòng",
        targetTranslation = "Menggunakan",
        correctAnswer = "Menggunakan",
        audioToSpeak = "使用",
        pictureOptions = listOf(
            PictureOption("u66_s4_p1_opt1_1", "Menggunakan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u66_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u66_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u66_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u66_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用于",
        targetPinyin = "yòngyú",
        targetTranslation = "Digunakan untuk",
        correctAnswer = "Digunakan untuk",
        audioToSpeak = "用于",
        pictureOptions = listOf(
            PictureOption("u66_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u66_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u66_s4_p1_opt2_1", "Digunakan untuk", "", R.drawable.art_med_healthy, true),
            PictureOption("u66_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u66_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实际",
        targetPinyin = "shíjì",
        targetTranslation = "Nyata / praktis",
        correctAnswer = "Nyata / praktis",
        audioToSpeak = "实际",
        pictureOptions = listOf(
            PictureOption("u66_s4_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u66_s4_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u66_s4_p1_q3_pc1_opt3", "Nyata / praktis", "", R.drawable.art_edu_notebook, true),
            PictureOption("u66_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u66_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s4_p1_m3_1", "使用", "shǐyòng", "Menggunakan"),
            MatchPairItem("u66_s4_p1_m3_2", "用于", "yòngyú", "Digunakan untuk"),
            MatchPairItem("u66_s4_p1_m3_3", "实际", "shíjì", "Nyata / praktis")
        )
    ),

    Exercise(
        id = "u66_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggunakan",
        sentenceWithBlank = "使用 (________)",
        targetHanzi = "使用",
        targetPinyin = "shǐyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "t", "l"),
        audioToSpeak = "使用"
    ),

    Exercise(
        id = "u66_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Digunakan untuk",
        sentenceWithBlank = "用于 (________)",
        targetHanzi = "用于",
        targetPinyin = "yòngyú",
        correctAnswer = "yongyu",
        keyboardKeys = listOf("y", "o", "n", "g", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "用于"
    ),

    Exercise(
        id = "u66_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 会 使用 电脑。",
        targetPinyin = "Wǒ huì shǐyòng diànnǎo.",
        targetTranslation = "Saya bisa menggunakan komputer.",
        correctAnswer = "Saya bisa menggunakan komputer.",
        audioToSpeak = "我会使用电脑。",
        options = listOf(
            "Saya bisa menggunakan komputer.",
            "Silakan bayar biayanya.",
            "Olahraga punya banyak manfaat bagi tubuh.",
            "Perusahaan membayar gaji tepat waktu setiap bulan."
        )
    ),

    Exercise(
        id = "u66_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 很 实际。",
        targetPinyin = "Zhège hěn shíjì.",
        targetTranslation = "Ini sangat praktis.",
        correctAnswer = "Ini sangat praktis.",
        illustrationRes = 0,
        audioToSpeak = "这个很实际。",
        options = listOf(
            "Ini sangat praktis.",
            "Kita harus mempertimbangkan kondisi nyata.",
            "Saya pergi mengirim surat.",
            "Cepat kejar keretanya!"
        )
    ),

    Exercise(
        id = "u66_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bisa menggunakan komputer.",
        targetHanzi = "我 会 使用 电脑。",
        targetPinyin = "Wǒ huì shǐyòng diànnǎo.",
        wordChips = listOf("我:Wǒ", "电脑。:diànnǎo.", "使用:shǐyòng", "会:huì"),
        correctAnswer = "我,会,使用,电脑。",
        illustrationRes = 0,
        audioToSpeak = "我会使用电脑。"
    ),

    Exercise(
        id = "u66_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini sangat praktis.",
        targetHanzi = "这个 很 实际。",
        targetPinyin = "Zhège hěn shíjì.",
        wordChips = listOf("很:hěn", "实际。:shíjì.", "这个:Zhège"),
        correctAnswer = "这个,很,实际。",
        audioToSpeak = "这个很实际。"
    )
)

val bab66Stage4Part2Exercises = listOf(
    Exercise(
        id = "u66_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用于",
        targetPinyin = "yòngyú",
        targetTranslation = "Digunakan untuk",
        correctAnswer = "Digunakan untuk",
        audioToSpeak = "用于",
        pictureOptions = listOf(
            PictureOption("u66_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u66_s4_p2_opt1_1", "Digunakan untuk", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u66_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u66_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u66_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实际",
        targetPinyin = "shíjì",
        targetTranslation = "Nyata / praktis",
        correctAnswer = "Nyata / praktis",
        audioToSpeak = "实际",
        pictureOptions = listOf(
            PictureOption("u66_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u66_s4_p2_opt2_1", "Nyata / praktis", "", R.drawable.art_edu_notebook, true),
            PictureOption("u66_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u66_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u66_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使用",
        targetPinyin = "shǐyòng",
        targetTranslation = "Menggunakan",
        correctAnswer = "Menggunakan",
        audioToSpeak = "使用",
        pictureOptions = listOf(
            PictureOption("u66_s4_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u66_s4_p2_q3_pc1_opt3", "Menggunakan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u66_s4_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u66_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u66_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s4_p2_m3_1", "使用", "shǐyòng", "Menggunakan"),
            MatchPairItem("u66_s4_p2_m3_2", "用于", "yòngyú", "Digunakan untuk"),
            MatchPairItem("u66_s4_p2_m3_3", "实际", "shíjì", "Nyata / praktis")
        )
    ),

    Exercise(
        id = "u66_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Digunakan untuk",
        sentenceWithBlank = "用于 (________)",
        targetHanzi = "用于",
        targetPinyin = "yòngyú",
        correctAnswer = "yongyu",
        keyboardKeys = listOf("y", "o", "n", "g", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "用于"
    ),

    Exercise(
        id = "u66_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nyata / praktis",
        sentenceWithBlank = "实际 (________)",
        targetHanzi = "实际",
        targetPinyin = "shíjì",
        correctAnswer = "shiji",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "实际"
    ),

    Exercise(
        id = "u66_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这笔 钱 用于 买 新 设备。",
        targetPinyin = "Zhèbǐ qián yòngyú mǎi xīn shèbèi.",
        targetTranslation = "Uang ini digunakan untuk membeli peralatan baru.",
        correctAnswer = "Uang ini digunakan untuk membeli peralatan baru.",
        audioToSpeak = "这笔钱用于买新设备。",
        options = listOf(
            "Uang ini digunakan untuk membeli peralatan baru.",
            "Olahraga punya banyak manfaat bagi tubuh.",
            "Perusahaan membayar gaji tepat waktu setiap bulan.",
            "Saya bisa menggunakan komputer."
        )
    ),

    Exercise(
        id = "u66_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 考虑 实际 情况。",
        targetPinyin = "Wǒmen yào kǎolǜ shíjì qíngkuàng.",
        targetTranslation = "Kita harus mempertimbangkan kondisi nyata.",
        correctAnswer = "Kita harus mempertimbangkan kondisi nyata.",
        illustrationRes = 0,
        audioToSpeak = "我们要考虑实际情况。",
        options = listOf(
            "Kita harus mempertimbangkan kondisi nyata.",
            "Saya pergi mengirim surat.",
            "Cepat kejar keretanya!",
            "Akhir pekan saya ingin tinggal di rumah."
        )
    ),

    Exercise(
        id = "u66_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Uang ini digunakan untuk membeli peralatan baru.",
        targetHanzi = "这笔 钱 用于 买 新 设备。",
        targetPinyin = "Zhèbǐ qián yòngyú mǎi xīn shèbèi.",
        wordChips = listOf("用于:yòngyú", "设备。:shèbèi.", "这笔:Zhèbǐ", "钱:qián", "买:mǎi", "新:xīn"),
        correctAnswer = "这笔,钱,用于,买,新,设备。",
        illustrationRes = 0,
        audioToSpeak = "这笔钱用于买新设备。"
    ),

    Exercise(
        id = "u66_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus mempertimbangkan kondisi nyata.",
        targetHanzi = "我们 要 考虑 实际 情况。",
        targetPinyin = "Wǒmen yào kǎolǜ shíjì qíngkuàng.",
        wordChips = listOf("我们:Wǒmen", "考虑:kǎolǜ", "实际:shíjì", "要:yào", "情况。:qíngkuàng."),
        correctAnswer = "我们,要,考虑,实际,情况。",
        audioToSpeak = "我们要考虑实际情况。"
    )
)
