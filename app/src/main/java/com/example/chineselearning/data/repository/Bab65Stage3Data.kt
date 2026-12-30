package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab65Stage3Part1Exercises = listOf(
    Exercise(
        id = "u65_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你猜这是什么？",
        targetPinyin = "Nǐ cāi zhè shì shénme?",
        targetTranslation = "Coba tebak ini apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "猜:cāi", "什么？:shénme?", "这:zhè", "是:shì"),
        correctAnswer = "你,猜,这,是,什么？",
        audioToSpeak = "你猜这是什么？"
    ),
    Exercise(
        id = "u65_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我估计明天下雨。",
        targetPinyin = "Wǒ gūjì míngtiān xiàyǔ.",
        targetTranslation = "Saya perkirakan besok hujan.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("明天:míngtiān", "估计:gūjì", "我:Wǒ", "下雨。:xiàyǔ."),
        correctAnswer = "我,估计,明天,下雨。",
        audioToSpeak = "我估计明天下雨。"
    ),
    Exercise(
        id = "u65_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你猜这是什么？",
        targetPinyin = "Nǐ cāi zhè shì shénme?",
        targetTranslation = "Coba tebak ini apa?",
        sentenceWithBlank = "____ 猜 这 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "什么？:shénme?", "猜:cāi", "这:zhè"),
        correctAnswer = "你,什么？",
        audioToSpeak = "你猜这是什么？"
    ),
    Exercise(
        id = "u65_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我估计明天下雨。",
        targetPinyin = "Wǒ gūjì míngtiān xiàyǔ.",
        targetTranslation = "Saya perkirakan besok hujan.",
        sentenceWithBlank = "____ 估计 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "下雨。:xiàyǔ.", "明天:míngtiān", "估计:gūjì"),
        correctAnswer = "我,下雨。",
        audioToSpeak = "我估计明天下雨。"
    ),
    Exercise(
        id = "u65_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猜",
        targetPinyin = "cāi",
        targetTranslation = "Menebak",
        correctAnswer = "Menebak",
        audioToSpeak = "猜",
        pictureOptions = listOf(
            PictureOption("u65_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u65_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u65_s3_p1_opt1_1", "Menebak", "", R.drawable.art_log_question, true),
            PictureOption("u65_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u65_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "估计",
        targetPinyin = "gūjì",
        targetTranslation = "Memperkirakan",
        correctAnswer = "Memperkirakan",
        audioToSpeak = "估计",
        pictureOptions = listOf(
            PictureOption("u65_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u65_s3_p1_opt2_1", "Memperkirakan", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u65_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u65_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u65_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "判断",
        targetPinyin = "pànduàn",
        targetTranslation = "Menilai / menentukan",
        correctAnswer = "Menilai / menentukan",
        audioToSpeak = "判断",
        pictureOptions = listOf(
            PictureOption("u65_s3_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u65_s3_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u65_s3_p1_q3_pc1_opt1", "Menilai / menentukan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u65_s3_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u65_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s3_p1_m3_1", "猜", "cāi", "Menebak"),
            MatchPairItem("u65_s3_p1_m3_2", "估计", "gūjì", "Memperkirakan"),
            MatchPairItem("u65_s3_p1_m3_3", "判断", "pànduàn", "Menilai / menentukan")
        )
    ),

    Exercise(
        id = "u65_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menebak",
        sentenceWithBlank = "猜 (________)",
        targetHanzi = "猜",
        targetPinyin = "cāi",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "猜"
    ),

    Exercise(
        id = "u65_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperkirakan",
        sentenceWithBlank = "估计 (________)",
        targetHanzi = "估计",
        targetPinyin = "gūjì",
        correctAnswer = "guji",
        keyboardKeys = listOf("g", "u", "j", "i", "a", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "估计"
    ),

    Exercise(
        id = "u65_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 猜 这 是 什么？",
        targetPinyin = "Nǐ cāi zhè shì shénme?",
        targetTranslation = "Coba tebak ini apa?",
        correctAnswer = "Coba tebak ini apa?",
        audioToSpeak = "你猜这是什么？",
        options = listOf(
            "Coba tebak ini apa?",
            "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
            "Saya perkirakan besok hujan.",
            "Penilaianmu sangat akurat."
        )
    ),

    Exercise(
        id = "u65_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 估计 明天 下雨。",
        targetPinyin = "Wǒ gūjì míngtiān xiàyǔ.",
        targetTranslation = "Saya perkirakan besok hujan.",
        correctAnswer = "Saya perkirakan besok hujan.",
        illustrationRes = 0,
        audioToSpeak = "我估计明天下雨。",
        options = listOf(
            "Saya perkirakan besok hujan.",
            "Sungai ini sangat dalam.",
            "Saya tidak meragukanmu.",
            "Kamu tahu alasan dia terlambat?"
        )
    ),

    Exercise(
        id = "u65_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Coba tebak ini apa?",
        targetHanzi = "你 猜 这 是 什么？",
        targetPinyin = "Nǐ cāi zhè shì shénme?",
        wordChips = listOf("你:Nǐ", "猜:cāi", "什么？:shénme?", "这:zhè", "是:shì"),
        correctAnswer = "你,猜,这,是,什么？",
        illustrationRes = 0,
        audioToSpeak = "你猜这是什么？"
    ),

    Exercise(
        id = "u65_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya perkirakan besok hujan.",
        targetHanzi = "我 估计 明天 下雨。",
        targetPinyin = "Wǒ gūjì míngtiān xiàyǔ.",
        wordChips = listOf("明天:míngtiān", "估计:gūjì", "我:Wǒ", "下雨。:xiàyǔ."),
        correctAnswer = "我,估计,明天,下雨。",
        audioToSpeak = "我估计明天下雨。"
    )
)

val bab65Stage3Part2Exercises = listOf(
    Exercise(
        id = "u65_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "估计",
        targetPinyin = "gūjì",
        targetTranslation = "Memperkirakan",
        correctAnswer = "Memperkirakan",
        audioToSpeak = "估计",
        pictureOptions = listOf(
            PictureOption("u65_s3_p2_opt1_1", "Memperkirakan", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u65_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u65_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u65_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u65_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "判断",
        targetPinyin = "pànduàn",
        targetTranslation = "Menilai / menentukan",
        correctAnswer = "Menilai / menentukan",
        audioToSpeak = "判断",
        pictureOptions = listOf(
            PictureOption("u65_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u65_s3_p2_opt2_1", "Menilai / menentukan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u65_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u65_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u65_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猜",
        targetPinyin = "cāi",
        targetTranslation = "Menebak",
        correctAnswer = "Menebak",
        audioToSpeak = "猜",
        pictureOptions = listOf(
            PictureOption("u65_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u65_s3_p2_q3_pc1_opt2", "Menebak", "", R.drawable.art_log_question, true),
            PictureOption("u65_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u65_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u65_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s3_p2_m3_1", "猜", "cāi", "Menebak"),
            MatchPairItem("u65_s3_p2_m3_2", "估计", "gūjì", "Memperkirakan"),
            MatchPairItem("u65_s3_p2_m3_3", "判断", "pànduàn", "Menilai / menentukan")
        )
    ),

    Exercise(
        id = "u65_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperkirakan",
        sentenceWithBlank = "估计 (________)",
        targetHanzi = "估计",
        targetPinyin = "gūjì",
        correctAnswer = "guji",
        keyboardKeys = listOf("g", "u", "j", "i", "a", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "估计"
    ),

    Exercise(
        id = "u65_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menilai / menentukan",
        sentenceWithBlank = "判断 (________)",
        targetHanzi = "判断",
        targetPinyin = "pànduàn",
        correctAnswer = "panduan",
        keyboardKeys = listOf("p", "a", "n", "d", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "判断"
    ),

    Exercise(
        id = "u65_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 判断 非常 准确。",
        targetPinyin = "Nǐ de pànduàn fēicháng zhǔnquè.",
        targetTranslation = "Penilaianmu sangat akurat.",
        correctAnswer = "Penilaianmu sangat akurat.",
        audioToSpeak = "你的判断非常准确。",
        options = listOf(
            "Penilaianmu sangat akurat.",
            "Coba tebak ini apa?",
            "Saya perkirakan besok hujan.",
            "Saya perkirakan dia akan tiba jam sepuluh."
        )
    ),

    Exercise(
        id = "u65_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 估计 他 十点 会 到。",
        targetPinyin = "Wǒ gūjì tā shídiǎn huì dào.",
        targetTranslation = "Saya perkirakan dia akan tiba jam sepuluh.",
        correctAnswer = "Saya perkirakan dia akan tiba jam sepuluh.",
        illustrationRes = 0,
        audioToSpeak = "我估计他十点会到。",
        options = listOf(
            "Saya perkirakan dia akan tiba jam sepuluh.",
            "Saya tidak meragukanmu.",
            "Kamu tahu alasan dia terlambat?",
            "Kejadian ini memberi kesan mendalam bagi saya."
        )
    ),

    Exercise(
        id = "u65_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penilaianmu sangat akurat.",
        targetHanzi = "你 的 判断 非常 准确。",
        targetPinyin = "Nǐ de pànduàn fēicháng zhǔnquè.",
        wordChips = listOf("判断:pànduàn", "的:de", "准确。:zhǔnquè.", "你:Nǐ", "非常:fēicháng"),
        correctAnswer = "你,的,判断,非常,准确。",
        illustrationRes = 0,
        audioToSpeak = "你的判断非常准确。"
    ),

    Exercise(
        id = "u65_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya perkirakan dia akan tiba jam sepuluh.",
        targetHanzi = "我 估计 他 十点 会 到。",
        targetPinyin = "Wǒ gūjì tā shídiǎn huì dào.",
        wordChips = listOf("估计:gūjì", "到。:dào.", "会:huì", "十点:shídiǎn", "我:Wǒ", "他:tā"),
        correctAnswer = "我,估计,他,十点,会,到。",
        audioToSpeak = "我估计他十点会到。"
    )
)
