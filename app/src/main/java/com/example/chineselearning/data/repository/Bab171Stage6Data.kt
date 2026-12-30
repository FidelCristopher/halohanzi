package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage6Part1Exercises = listOf(
    Exercise(
        id = "u171_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个面包很软。",
        targetPinyin = "Zhège miànbāo hěn ruǎn.",
        targetTranslation = "Roti ini sangat lembut.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("软。:ruǎn.", "面包:miànbāo", "这个:Zhège", "很:hěn"),
        correctAnswer = "这个,面包,很,软。",
        audioToSpeak = "这个面包很软。"
    ),
    Exercise(
        id = "u171_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了信封。",
        targetPinyin = "Wǒ mǎi le xìnfēng.",
        targetTranslation = "Saya sudah membeli amplop.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("买:mǎi", "信封。:xìnfēng.", "了:le", "我:Wǒ"),
        correctAnswer = "我,买,了,信封。",
        audioToSpeak = "我买了信封。"
    ),
    Exercise(
        id = "u171_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个面包很软。",
        targetPinyin = "Zhège miànbāo hěn ruǎn.",
        targetTranslation = "Roti ini sangat lembut.",
        sentenceWithBlank = "____ 面包 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "软。:ruǎn.", "面包:miànbāo", "很:hěn"),
        correctAnswer = "这个,软。",
        audioToSpeak = "这个面包很软。"
    ),
    Exercise(
        id = "u171_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了信封。",
        targetPinyin = "Wǒ mǎi le xìnfēng.",
        targetTranslation = "Saya sudah membeli amplop.",
        sentenceWithBlank = "____ 买 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "信封。:xìnfēng.", "买:mǎi", "了:le"),
        correctAnswer = "我,信封。",
        audioToSpeak = "我买了信封。"
    ),
    Exercise(
        id = "u171_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职工",
        targetPinyin = "zhígōng",
        targetTranslation = "Karyawan / pekerja",
        correctAnswer = "Karyawan / pekerja",
        audioToSpeak = "职工",
        pictureOptions = listOf(
            PictureOption("u171_s6_p1_opt1_1", "Karyawan / pekerja", "", R.drawable.art_work_office, true),
            PictureOption("u171_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u171_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u171_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信封",
        targetPinyin = "xìnfēng",
        targetTranslation = "Amplop",
        correctAnswer = "Amplop",
        audioToSpeak = "信封",
        pictureOptions = listOf(
            PictureOption("u171_s6_p1_opt2_1", "Amplop", "", R.drawable.art_rel_care, true),
            PictureOption("u171_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u171_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u171_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "软",
        targetPinyin = "ruǎn",
        targetTranslation = "Lembut / empuk",
        correctAnswer = "Lembut / empuk",
        audioToSpeak = "软",
        pictureOptions = listOf(
            PictureOption("u171_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u171_s6_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s6_p1_q3_pc1_opt4", "Lembut / empuk", "", R.drawable.art_rel_couple, true),
            PictureOption("u171_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u171_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s6_p1_m3_1", "职工", "zhígōng", "Karyawan / pekerja"),
            MatchPairItem("u171_s6_p1_m3_2", "信封", "xìnfēng", "Amplop"),
            MatchPairItem("u171_s6_p1_m3_3", "软", "ruǎn", "Lembut / empuk")
        )
    ),

    Exercise(
        id = "u171_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Karyawan / pekerja",
        sentenceWithBlank = "职工 (________)",
        targetHanzi = "职工",
        targetPinyin = "zhígōng",
        correctAnswer = "zhigong",
        keyboardKeys = listOf("z", "h", "i", "g", "o", "n", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "职工"
    ),

    Exercise(
        id = "u171_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Amplop",
        sentenceWithBlank = "信封 (________)",
        targetHanzi = "信封",
        targetPinyin = "xìnfēng",
        correctAnswer = "xinfeng",
        keyboardKeys = listOf("x", "i", "n", "f", "e", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "信封"
    ),

    Exercise(
        id = "u171_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 面包 很 软。",
        targetPinyin = "Zhège miànbāo hěn ruǎn.",
        targetTranslation = "Roti ini sangat lembut.",
        correctAnswer = "Roti ini sangat lembut.",
        audioToSpeak = "这个面包很软。",
        options = listOf(
            "Roti ini sangat lembut.",
            "Ini adalah produk teknologi tinggi.",
            "Sekarang banyak benda yang sangat cerdas.",
            "Teknologi tinggi membuat hidup kita lebih praktis."
        )
    ),

    Exercise(
        id = "u171_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 买 了 信封。",
        targetPinyin = "Wǒ mǎi le xìnfēng.",
        targetTranslation = "Saya sudah membeli amplop.",
        correctAnswer = "Saya sudah membeli amplop.",
        illustrationRes = 0,
        audioToSpeak = "我买了信封。",
        options = listOf(
            "Saya sudah membeli amplop.",
            "Roti ini sangat lembut.",
            "Pabrik ini memiliki banyak pekerja.",
            "Silakan masukkan surat ke dalam amplop."
        )
    ),

    Exercise(
        id = "u171_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Roti ini sangat lembut.",
        targetHanzi = "这个 面包 很 软。",
        targetPinyin = "Zhège miànbāo hěn ruǎn.",
        wordChips = listOf("软。:ruǎn.", "面包:miànbāo", "这个:Zhège", "很:hěn"),
        correctAnswer = "这个,面包,很,软。",
        illustrationRes = 0,
        audioToSpeak = "这个面包很软。"
    ),

    Exercise(
        id = "u171_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah membeli amplop.",
        targetHanzi = "我 买 了 信封。",
        targetPinyin = "Wǒ mǎi le xìnfēng.",
        wordChips = listOf("买:mǎi", "信封。:xìnfēng.", "了:le", "我:Wǒ"),
        correctAnswer = "我,买,了,信封。",
        audioToSpeak = "我买了信封。"
    )
)

val bab171Stage6Part2Exercises = listOf(
    Exercise(
        id = "u171_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信封",
        targetPinyin = "xìnfēng",
        targetTranslation = "Amplop",
        correctAnswer = "Amplop",
        audioToSpeak = "信封",
        pictureOptions = listOf(
            PictureOption("u171_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u171_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u171_s6_p2_opt1_1", "Amplop", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u171_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "软",
        targetPinyin = "ruǎn",
        targetTranslation = "Lembut / empuk",
        correctAnswer = "Lembut / empuk",
        audioToSpeak = "软",
        pictureOptions = listOf(
            PictureOption("u171_s6_p2_opt2_1", "Lembut / empuk", "", R.drawable.art_rel_couple, true),
            PictureOption("u171_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u171_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u171_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职工",
        targetPinyin = "zhígōng",
        targetTranslation = "Karyawan / pekerja",
        correctAnswer = "Karyawan / pekerja",
        audioToSpeak = "职工",
        pictureOptions = listOf(
            PictureOption("u171_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s6_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u171_s6_p2_q3_pc1_opt3", "Karyawan / pekerja", "", R.drawable.art_work_office, true),
            PictureOption("u171_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u171_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s6_p2_m3_1", "职工", "zhígōng", "Karyawan / pekerja"),
            MatchPairItem("u171_s6_p2_m3_2", "信封", "xìnfēng", "Amplop"),
            MatchPairItem("u171_s6_p2_m3_3", "软", "ruǎn", "Lembut / empuk")
        )
    ),

    Exercise(
        id = "u171_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Amplop",
        sentenceWithBlank = "信封 (________)",
        targetHanzi = "信封",
        targetPinyin = "xìnfēng",
        correctAnswer = "xinfeng",
        keyboardKeys = listOf("x", "i", "n", "f", "e", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "信封"
    ),

    Exercise(
        id = "u171_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lembut / empuk",
        sentenceWithBlank = "软 (________)",
        targetHanzi = "软",
        targetPinyin = "ruǎn",
        correctAnswer = "ruan",
        keyboardKeys = listOf("r", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "软"
    ),

    Exercise(
        id = "u171_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 工厂 有 很多 职工。",
        targetPinyin = "Zhèjiā gōngchǎng yǒu hěnduō zhígōng.",
        targetTranslation = "Pabrik ini memiliki banyak pekerja.",
        correctAnswer = "Pabrik ini memiliki banyak pekerja.",
        audioToSpeak = "这家工厂有很多职工。",
        options = listOf(
            "Pabrik ini memiliki banyak pekerja.",
            "Sekarang banyak benda yang sangat cerdas.",
            "Teknologi tinggi membuat hidup kita lebih praktis.",
            "Ini adalah buatan tangan."
        )
    ),

    Exercise(
        id = "u171_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 信 放进 信封 里。",
        targetPinyin = "Qǐng bǎ xìn fàngjìn xìnfēng lǐ.",
        targetTranslation = "Silakan masukkan surat ke dalam amplop.",
        correctAnswer = "Silakan masukkan surat ke dalam amplop.",
        illustrationRes = 0,
        audioToSpeak = "请把信放进信封里。",
        options = listOf(
            "Silakan masukkan surat ke dalam amplop.",
            "Saya sudah membeli amplop.",
            "Pabrik ini memiliki banyak pekerja.",
            "Cuaca perlahan-lahan menjadi hangat."
        )
    ),

    Exercise(
        id = "u171_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pabrik ini memiliki banyak pekerja.",
        targetHanzi = "这家 工厂 有 很多 职工。",
        targetPinyin = "Zhèjiā gōngchǎng yǒu hěnduō zhígōng.",
        wordChips = listOf("有:yǒu", "这家:Zhèjiā", "职工。:zhígōng.", "工厂:gōngchǎng", "很多:hěnduō"),
        correctAnswer = "这家,工厂,有,很多,职工。",
        illustrationRes = 0,
        audioToSpeak = "这家工厂有很多职工。"
    ),

    Exercise(
        id = "u171_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan masukkan surat ke dalam amplop.",
        targetHanzi = "请 把 信 放进 信封 里。",
        targetPinyin = "Qǐng bǎ xìn fàngjìn xìnfēng lǐ.",
        wordChips = listOf("信:xìn", "请:Qǐng", "放进:fàngjìn", "把:bǎ", "信封:xìnfēng", "里。:lǐ."),
        correctAnswer = "请,把,信,放进,信封,里。",
        audioToSpeak = "请把信放进信封里。"
    )
)
