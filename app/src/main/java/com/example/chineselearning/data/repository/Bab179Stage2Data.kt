package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage2Part1Exercises = listOf(
    Exercise(
        id = "u179_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们性格很相似。",
        targetPinyin = "Tāmen xìnggé hěn xiāngsì.",
        targetTranslation = "Sifat mereka sangat mirip.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("相似。:xiāngsì.", "性格:xìnggé", "他们:Tāmen", "很:hěn"),
        correctAnswer = "他们,性格,很,相似。",
        audioToSpeak = "他们性格很相似。"
    ),
    Exercise(
        id = "u179_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个比喻很好。",
        targetPinyin = "Zhè gè bǐyù hěn hǎo.",
        targetTranslation = "Perumpamaan ini sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "比喻:bǐyù", "这:Zhè", "个:gè", "好。:hǎo."),
        correctAnswer = "这,个,比喻,很,好。",
        audioToSpeak = "这个比喻很好。"
    ),
    Exercise(
        id = "u179_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们性格很相似。",
        targetPinyin = "Tāmen xìnggé hěn xiāngsì.",
        targetTranslation = "Sifat mereka sangat mirip.",
        sentenceWithBlank = "____ 性格 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "相似。:xiāngsì.", "性格:xìnggé", "很:hěn"),
        correctAnswer = "他们,相似。",
        audioToSpeak = "他们性格很相似。"
    ),
    Exercise(
        id = "u179_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个比喻很好。",
        targetPinyin = "Zhè gè bǐyù hěn hǎo.",
        targetTranslation = "Perumpamaan ini sangat bagus.",
        sentenceWithBlank = "____ 个 比喻 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好。:hǎo.", "很:hěn", "比喻:bǐyù"),
        correctAnswer = "这,好。",
        audioToSpeak = "这个比喻很好。"
    ),
    Exercise(
        id = "u179_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相似",
        targetPinyin = "xiāngsì",
        targetTranslation = "mirip, serupa",
        correctAnswer = "mirip, serupa",
        audioToSpeak = "相似",
        pictureOptions = listOf(
            PictureOption("u179_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s2_p1_opt1_1", "mirip, serupa", "", R.drawable.art_digi_camera, true),
            PictureOption("u179_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u179_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u179_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类似",
        targetPinyin = "lèisì",
        targetTranslation = "mirip, serupa",
        correctAnswer = "mirip, serupa",
        audioToSpeak = "类似",
        pictureOptions = listOf(
            PictureOption("u179_s2_p1_opt2_1", "mirip, serupa", "", R.drawable.art_work_clipboard, true),
            PictureOption("u179_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u179_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u179_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u179_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比喻",
        targetPinyin = "bǐyù",
        targetTranslation = "perumpamaan",
        correctAnswer = "perumpamaan",
        audioToSpeak = "比喻",
        pictureOptions = listOf(
            PictureOption("u179_s2_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u179_s2_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u179_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u179_s2_p1_q3_pc1_opt2", "perumpamaan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u179_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s2_p1_m3_1", "相似", "xiāngsì", "mirip, serupa"),
            MatchPairItem("u179_s2_p1_m3_2", "类似", "lèisì", "mirip, serupa"),
            MatchPairItem("u179_s2_p1_m3_3", "比喻", "bǐyù", "perumpamaan")
        )
    ),

    Exercise(
        id = "u179_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mirip, serupa",
        sentenceWithBlank = "相似 (________)",
        targetHanzi = "相似",
        targetPinyin = "xiāngsì",
        correctAnswer = "xiangsi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "e", "o", "u", "h", "t", "l"),
        audioToSpeak = "相似"
    ),

    Exercise(
        id = "u179_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mirip, serupa",
        sentenceWithBlank = "类似 (________)",
        targetHanzi = "类似",
        targetPinyin = "lèisì",
        correctAnswer = "leisi",
        keyboardKeys = listOf("l", "e", "i", "s", "a", "o", "u", "n", "g", "h", "t", "m"),
        audioToSpeak = "类似"
    ),

    Exercise(
        id = "u179_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 性格 很 相似。",
        targetPinyin = "Tāmen xìnggé hěn xiāngsì.",
        targetTranslation = "Sifat mereka sangat mirip.",
        correctAnswer = "Sifat mereka sangat mirip.",
        audioToSpeak = "他们性格很相似。",
        options = listOf(
            "Sifat mereka sangat mirip.",
            "Sebelumnya saya juga pernah menemui masalah serupa.",
            "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
            "Suhu udara hari ini dua puluh derajat."
        )
    ),

    Exercise(
        id = "u179_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 比喻 很 好。",
        targetPinyin = "Zhè gè bǐyù hěn hǎo.",
        targetTranslation = "Perumpamaan ini sangat bagus.",
        correctAnswer = "Perumpamaan ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这个比喻很好。",
        options = listOf(
            "Perumpamaan ini sangat bagus.",
            "Tingkat kesulitan ujian kali ini tinggi.",
            "Tingkat bahasa Mandarinnya sangat tinggi.",
            "Tingkat kesulitan membaca buku ini tidak tinggi."
        )
    ),

    Exercise(
        id = "u179_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sifat mereka sangat mirip.",
        targetHanzi = "他们 性格 很 相似。",
        targetPinyin = "Tāmen xìnggé hěn xiāngsì.",
        wordChips = listOf("相似。:xiāngsì.", "性格:xìnggé", "他们:Tāmen", "很:hěn"),
        correctAnswer = "他们,性格,很,相似。",
        illustrationRes = 0,
        audioToSpeak = "他们性格很相似。"
    ),

    Exercise(
        id = "u179_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perumpamaan ini sangat bagus.",
        targetHanzi = "这 个 比喻 很 好。",
        targetPinyin = "Zhè gè bǐyù hěn hǎo.",
        wordChips = listOf("很:hěn", "比喻:bǐyù", "这:Zhè", "个:gè", "好。:hǎo."),
        correctAnswer = "这,个,比喻,很,好。",
        audioToSpeak = "这个比喻很好。"
    )
)

val bab179Stage2Part2Exercises = listOf(
    Exercise(
        id = "u179_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类似",
        targetPinyin = "lèisì",
        targetTranslation = "mirip, serupa",
        correctAnswer = "mirip, serupa",
        audioToSpeak = "类似",
        pictureOptions = listOf(
            PictureOption("u179_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u179_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u179_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u179_s2_p2_opt1_1", "mirip, serupa", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u179_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比喻",
        targetPinyin = "bǐyù",
        targetTranslation = "perumpamaan",
        correctAnswer = "perumpamaan",
        audioToSpeak = "比喻",
        pictureOptions = listOf(
            PictureOption("u179_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u179_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u179_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u179_s2_p2_opt2_1", "perumpamaan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u179_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相似",
        targetPinyin = "xiāngsì",
        targetTranslation = "mirip, serupa",
        correctAnswer = "mirip, serupa",
        audioToSpeak = "相似",
        pictureOptions = listOf(
            PictureOption("u179_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u179_s2_p2_q3_pc1_opt3", "mirip, serupa", "", R.drawable.art_digi_camera, true),
            PictureOption("u179_s2_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s2_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u179_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s2_p2_m3_1", "相似", "xiāngsì", "mirip, serupa"),
            MatchPairItem("u179_s2_p2_m3_2", "类似", "lèisì", "mirip, serupa"),
            MatchPairItem("u179_s2_p2_m3_3", "比喻", "bǐyù", "perumpamaan")
        )
    ),

    Exercise(
        id = "u179_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mirip, serupa",
        sentenceWithBlank = "类似 (________)",
        targetHanzi = "类似",
        targetPinyin = "lèisì",
        correctAnswer = "leisi",
        keyboardKeys = listOf("l", "e", "i", "s", "a", "o", "u", "n", "g", "h", "t", "m"),
        audioToSpeak = "类似"
    ),

    Exercise(
        id = "u179_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perumpamaan",
        sentenceWithBlank = "比喻 (________)",
        targetHanzi = "比喻",
        targetPinyin = "bǐyù",
        correctAnswer = "biyu",
        keyboardKeys = listOf("b", "i", "y", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "比喻"
    ),

    Exercise(
        id = "u179_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 以前 也 遇到 类似 问题。",
        targetPinyin = "Wǒ yǐqián yě yùdào lèisì wèntí.",
        targetTranslation = "Sebelumnya saya juga pernah menemui masalah serupa.",
        correctAnswer = "Sebelumnya saya juga pernah menemui masalah serupa.",
        audioToSpeak = "我以前也遇到类似问题。",
        options = listOf(
            "Sebelumnya saya juga pernah menemui masalah serupa.",
            "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
            "Suhu udara hari ini dua puluh derajat.",
            "Tingkat kesulitan ujian kali ini tinggi."
        )
    ),

    Exercise(
        id = "u179_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 和 妹妹 长得 很 相似。",
        targetPinyin = "Jiějie hé mèimei zhǎngde hěn xiāngsì.",
        targetTranslation = "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
        correctAnswer = "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
        illustrationRes = 0,
        audioToSpeak = "姐姐和妹妹长得很相似。",
        options = listOf(
            "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
            "Tingkat bahasa Mandarinnya sangat tinggi.",
            "Tingkat kesulitan membaca buku ini tidak tinggi.",
            "Sinar matahari di luar sangat terik."
        )
    ),

    Exercise(
        id = "u179_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelumnya saya juga pernah menemui masalah serupa.",
        targetHanzi = "我 以前 也 遇到 类似 问题。",
        targetPinyin = "Wǒ yǐqián yě yùdào lèisì wèntí.",
        wordChips = listOf("我:Wǒ", "问题。:wèntí.", "遇到:yùdào", "类似:lèisì", "以前:yǐqián", "也:yě"),
        correctAnswer = "我,以前,也,遇到,类似,问题。",
        illustrationRes = 0,
        audioToSpeak = "我以前也遇到类似问题。"
    ),

    Exercise(
        id = "u179_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
        targetHanzi = "姐姐 和 妹妹 长得 很 相似。",
        targetPinyin = "Jiějie hé mèimei zhǎngde hěn xiāngsì.",
        wordChips = listOf("和:hé", "很:hěn", "相似。:xiāngsì.", "长得:zhǎngde", "姐姐:Jiějie", "妹妹:mèimei"),
        correctAnswer = "姐姐,和,妹妹,长得,很,相似。",
        audioToSpeak = "姐姐和妹妹长得很相似。"
    )
)
