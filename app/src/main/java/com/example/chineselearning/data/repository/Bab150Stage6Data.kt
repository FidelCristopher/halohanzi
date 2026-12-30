package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage6Part1Exercises = listOf(
    Exercise(
        id = "u150_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有问题可以提问。",
        targetPinyin = "Yǒu wèntí kěyǐ tíwèn.",
        targetTranslation = "Kalau ada pertanyaan boleh diajukan.",
        dialogueSpeakerText = "请填写这份问卷。",
        dialogueSpeakerPinyin = "Qǐng tiánxiě zhèfèn wènjuàn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("提问。:tíwèn.", "问题:wèntí", "可以:kěyǐ", "有:Yǒu"),
        correctAnswer = "有,问题,可以,提问。",
        audioToSpeak = "有问题可以提问。"
    ),
    Exercise(
        id = "u150_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请填写这份问卷。",
        targetPinyin = "Qǐng tiánxiě zhèfèn wènjuàn.",
        targetTranslation = "Tolong isi kuesioner ini.",
        dialogueSpeakerText = "有问题可以提问。",
        dialogueSpeakerPinyin = "Yǒu wèntí kěyǐ tíwèn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这份:zhèfèn", "请:Qǐng", "问卷。:wènjuàn.", "填写:tiánxiě"),
        correctAnswer = "请,填写,这份,问卷。",
        audioToSpeak = "请填写这份问卷。"
    ),
    Exercise(
        id = "u150_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有问题可以提问。",
        targetPinyin = "Yǒu wèntí kěyǐ tíwèn.",
        targetTranslation = "Kalau ada pertanyaan boleh diajukan.",
        sentenceWithBlank = "____ 问题 可以 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有:Yǒu", "提问。:tíwèn.", "问题:wèntí", "可以:kěyǐ"),
        correctAnswer = "有,提问。",
        audioToSpeak = "有问题可以提问。"
    ),
    Exercise(
        id = "u150_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请填写这份问卷。",
        targetPinyin = "Qǐng tiánxiě zhèfèn wènjuàn.",
        targetTranslation = "Tolong isi kuesioner ini.",
        sentenceWithBlank = "____ 填写 这份 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "问卷。:wènjuàn.", "这份:zhèfèn", "填写:tiánxiě"),
        correctAnswer = "请,问卷。",
        audioToSpeak = "请填写这份问卷。"
    ),
    Exercise(
        id = "u150_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提问",
        targetPinyin = "tíwèn",
        targetTranslation = "Mengajukan pertanyaan",
        correctAnswer = "Mengajukan pertanyaan",
        audioToSpeak = "提问",
        pictureOptions = listOf(
            PictureOption("u150_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u150_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u150_s6_p1_opt1_1", "Mengajukan pertanyaan", "", R.drawable.art_log_question, true),
            PictureOption("u150_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u150_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "询问",
        targetPinyin = "xúnwèn",
        targetTranslation = "Menanyakan",
        correctAnswer = "Menanyakan",
        audioToSpeak = "询问",
        pictureOptions = listOf(
            PictureOption("u150_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u150_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u150_s6_p1_opt2_1", "Menanyakan", "", R.drawable.art_log_question, true),
            PictureOption("u150_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u150_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "问卷",
        targetPinyin = "wènjuàn",
        targetTranslation = "Kuesioner / angket",
        correctAnswer = "Kuesioner / angket",
        audioToSpeak = "问卷",
        pictureOptions = listOf(
            PictureOption("u150_s6_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u150_s6_p1_q3_pc1_opt4", "Kuesioner / angket", "", R.drawable.art_log_question, true),
            PictureOption("u150_s6_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u150_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s6_p1_m3_1", "提问", "tíwèn", "Mengajukan pertanyaan"),
            MatchPairItem("u150_s6_p1_m3_2", "询问", "xúnwèn", "Menanyakan"),
            MatchPairItem("u150_s6_p1_m3_3", "问卷", "wènjuàn", "Kuesioner / angket")
        )
    ),

    Exercise(
        id = "u150_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengajukan pertanyaan",
        sentenceWithBlank = "提问 (________)",
        targetHanzi = "提问",
        targetPinyin = "tíwèn",
        correctAnswer = "tiwen",
        keyboardKeys = listOf("t", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "提问"
    ),

    Exercise(
        id = "u150_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menanyakan",
        sentenceWithBlank = "询问 (________)",
        targetHanzi = "询问",
        targetPinyin = "xúnwèn",
        correctAnswer = "xunwen",
        keyboardKeys = listOf("x", "u", "n", "w", "e", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "询问"
    ),

    Exercise(
        id = "u150_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 问题 可以 提问。",
        targetPinyin = "Yǒu wèntí kěyǐ tíwèn.",
        targetTranslation = "Kalau ada pertanyaan boleh diajukan.",
        correctAnswer = "Kalau ada pertanyaan boleh diajukan.",
        audioToSpeak = "有问题可以提问。",
        options = listOf(
            "Kalau ada pertanyaan boleh diajukan.",
            "Di sini boleh duduk sesuka hati.",
            "Hasilnya lebih baik dari yang saya bayangkan.",
            "Silakan pesan makanan favoritmu dengan santai."
        )
    ),

    Exercise(
        id = "u150_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 填写 这份 问卷。",
        targetPinyin = "Qǐng tiánxiě zhèfèn wènjuàn.",
        targetTranslation = "Tolong isi kuesioner ini.",
        correctAnswer = "Tolong isi kuesioner ini.",
        illustrationRes = 0,
        audioToSpeak = "请填写这份问卷。",
        options = listOf(
            "Tolong isi kuesioner ini.",
            "Kalau ada pertanyaan boleh diajukan.",
            "Saya pergi ke resepsionis untuk menanyakan sebentar.",
            "Murid mengangkat tangan bertanya pada guru."
        )
    ),

    Exercise(
        id = "u150_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau ada pertanyaan boleh diajukan.",
        targetHanzi = "有 问题 可以 提问。",
        targetPinyin = "Yǒu wèntí kěyǐ tíwèn.",
        wordChips = listOf("提问。:tíwèn.", "问题:wèntí", "可以:kěyǐ", "有:Yǒu"),
        correctAnswer = "有,问题,可以,提问。",
        illustrationRes = 0,
        audioToSpeak = "有问题可以提问。"
    ),

    Exercise(
        id = "u150_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong isi kuesioner ini.",
        targetHanzi = "请 填写 这份 问卷。",
        targetPinyin = "Qǐng tiánxiě zhèfèn wènjuàn.",
        wordChips = listOf("这份:zhèfèn", "请:Qǐng", "问卷。:wènjuàn.", "填写:tiánxiě"),
        correctAnswer = "请,填写,这份,问卷。",
        audioToSpeak = "请填写这份问卷。"
    )
)

val bab150Stage6Part2Exercises = listOf(
    Exercise(
        id = "u150_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "询问",
        targetPinyin = "xúnwèn",
        targetTranslation = "Menanyakan",
        correctAnswer = "Menanyakan",
        audioToSpeak = "询问",
        pictureOptions = listOf(
            PictureOption("u150_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u150_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s6_p2_opt1_1", "Menanyakan", "", R.drawable.art_log_question, true),
            PictureOption("u150_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u150_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "问卷",
        targetPinyin = "wènjuàn",
        targetTranslation = "Kuesioner / angket",
        correctAnswer = "Kuesioner / angket",
        audioToSpeak = "问卷",
        pictureOptions = listOf(
            PictureOption("u150_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u150_s6_p2_opt2_1", "Kuesioner / angket", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u150_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提问",
        targetPinyin = "tíwèn",
        targetTranslation = "Mengajukan pertanyaan",
        correctAnswer = "Mengajukan pertanyaan",
        audioToSpeak = "提问",
        pictureOptions = listOf(
            PictureOption("u150_s6_p2_q3_pc1_opt3", "Mengajukan pertanyaan", "", R.drawable.art_log_question, true),
            PictureOption("u150_s6_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u150_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u150_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u150_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s6_p2_m3_1", "提问", "tíwèn", "Mengajukan pertanyaan"),
            MatchPairItem("u150_s6_p2_m3_2", "询问", "xúnwèn", "Menanyakan"),
            MatchPairItem("u150_s6_p2_m3_3", "问卷", "wènjuàn", "Kuesioner / angket")
        )
    ),

    Exercise(
        id = "u150_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menanyakan",
        sentenceWithBlank = "询问 (________)",
        targetHanzi = "询问",
        targetPinyin = "xúnwèn",
        correctAnswer = "xunwen",
        keyboardKeys = listOf("x", "u", "n", "w", "e", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "询问"
    ),

    Exercise(
        id = "u150_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kuesioner / angket",
        sentenceWithBlank = "问卷 (________)",
        targetHanzi = "问卷",
        targetPinyin = "wènjuàn",
        correctAnswer = "wenjuan",
        keyboardKeys = listOf("w", "e", "n", "j", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "问卷"
    ),

    Exercise(
        id = "u150_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 前台 询问 了 一下。",
        targetPinyin = "Wǒ qù qiántái xúnwèn le yíxià.",
        targetTranslation = "Saya pergi ke resepsionis untuk menanyakan sebentar.",
        correctAnswer = "Saya pergi ke resepsionis untuk menanyakan sebentar.",
        audioToSpeak = "我去前台询问了一下。",
        options = listOf(
            "Saya pergi ke resepsionis untuk menanyakan sebentar.",
            "Hasilnya lebih baik dari yang saya bayangkan.",
            "Silakan pesan makanan favoritmu dengan santai.",
            "Dia menyampaikan pidato."
        )
    ),

    Exercise(
        id = "u150_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学生 举手 向 老师 提问。",
        targetPinyin = "Xuéshēng jǔshǒu xiàng lǎoshī tíwèn.",
        targetTranslation = "Murid mengangkat tangan bertanya pada guru.",
        correctAnswer = "Murid mengangkat tangan bertanya pada guru.",
        illustrationRes = 0,
        audioToSpeak = "学生举手向老师提问。",
        options = listOf(
            "Murid mengangkat tangan bertanya pada guru.",
            "Tolong isi kuesioner ini.",
            "Saya pergi ke resepsionis untuk menanyakan sebentar.",
            "Jangan menyerah dengan mudah."
        )
    ),

    Exercise(
        id = "u150_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi ke resepsionis untuk menanyakan sebentar.",
        targetHanzi = "我 去 前台 询问 了 一下。",
        targetPinyin = "Wǒ qù qiántái xúnwèn le yíxià.",
        wordChips = listOf("我:Wǒ", "前台:qiántái", "了:le", "去:qù", "一下。:yíxià.", "询问:xúnwèn"),
        correctAnswer = "我,去,前台,询问,了,一下。",
        illustrationRes = 0,
        audioToSpeak = "我去前台询问了一下。"
    ),

    Exercise(
        id = "u150_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Murid mengangkat tangan bertanya pada guru.",
        targetHanzi = "学生 举手 向 老师 提问。",
        targetPinyin = "Xuéshēng jǔshǒu xiàng lǎoshī tíwèn.",
        wordChips = listOf("举手:jǔshǒu", "老师:lǎoshī", "向:xiàng", "学生:Xuéshēng", "提问。:tíwèn."),
        correctAnswer = "学生,举手,向,老师,提问。",
        audioToSpeak = "学生举手向老师提问。"
    )
)
