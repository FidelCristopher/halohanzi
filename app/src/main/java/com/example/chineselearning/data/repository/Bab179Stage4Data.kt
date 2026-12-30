package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage4Part1Exercises = listOf(
    Exercise(
        id = "u179_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面阳光很强烈。",
        targetPinyin = "Wàimiàn yángguāng hěn qiángliè.",
        targetTranslation = "Sinar matahari di luar sangat terik.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("阳光:yángguāng", "外面:Wàimiàn", "强烈。:qiángliè.", "很:hěn"),
        correctAnswer = "外面,阳光,很,强烈。",
        audioToSpeak = "外面阳光很强烈。"
    ),
    Exercise(
        id = "u179_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "运动能增强体质。",
        targetPinyin = "Yùndòng néng zēngqiáng tǐzhì.",
        targetTranslation = "Olahraga dapat memperkuat daya tahan tubuh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("运动:Yùndòng", "增强:zēngqiáng", "能:néng", "体质。:tǐzhì."),
        correctAnswer = "运动,能,增强,体质。",
        audioToSpeak = "运动能增强体质。"
    ),
    Exercise(
        id = "u179_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面阳光很强烈。",
        targetPinyin = "Wàimiàn yángguāng hěn qiángliè.",
        targetTranslation = "Sinar matahari di luar sangat terik.",
        sentenceWithBlank = "____ 阳光 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "强烈。:qiángliè.", "阳光:yángguāng", "很:hěn"),
        correctAnswer = "外面,强烈。",
        audioToSpeak = "外面阳光很强烈。"
    ),
    Exercise(
        id = "u179_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "运动能增强体质。",
        targetPinyin = "Yùndòng néng zēngqiáng tǐzhì.",
        targetTranslation = "Olahraga dapat memperkuat daya tahan tubuh.",
        sentenceWithBlank = "____ 能 增强 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("运动:Yùndòng", "体质。:tǐzhì.", "增强:zēngqiáng", "能:néng"),
        correctAnswer = "运动,体质。",
        audioToSpeak = "运动能增强体质。"
    ),
    Exercise(
        id = "u179_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强度",
        targetPinyin = "qiángdù",
        targetTranslation = "intensitas, kekuatan",
        correctAnswer = "intensitas, kekuatan",
        audioToSpeak = "强度",
        pictureOptions = listOf(
            PictureOption("u179_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u179_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u179_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s4_p1_opt1_1", "intensitas, kekuatan", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u179_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强烈",
        targetPinyin = "qiángliè",
        targetTranslation = "kuat, tajam, intens",
        correctAnswer = "kuat, tajam, intens",
        audioToSpeak = "强烈",
        pictureOptions = listOf(
            PictureOption("u179_s4_p1_opt2_1", "kuat, tajam, intens", "", R.drawable.art_sport_fitness, true),
            PictureOption("u179_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u179_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u179_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u179_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增强",
        targetPinyin = "zēngqiáng",
        targetTranslation = "memperkuat, meningkatkan",
        correctAnswer = "memperkuat, meningkatkan",
        audioToSpeak = "增强",
        pictureOptions = listOf(
            PictureOption("u179_s4_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u179_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s4_p1_q3_pc1_opt1", "memperkuat, meningkatkan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u179_s4_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u179_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s4_p1_m3_1", "强度", "qiángdù", "intensitas, kekuatan"),
            MatchPairItem("u179_s4_p1_m3_2", "强烈", "qiángliè", "kuat, tajam, intens"),
            MatchPairItem("u179_s4_p1_m3_3", "增强", "zēngqiáng", "memperkuat, meningkatkan")
        )
    ),

    Exercise(
        id = "u179_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "intensitas, kekuatan",
        sentenceWithBlank = "强度 (________)",
        targetHanzi = "强度",
        targetPinyin = "qiángdù",
        correctAnswer = "qiangdu",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "d", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "强度"
    ),

    Exercise(
        id = "u179_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat, tajam, intens",
        sentenceWithBlank = "强烈 (________)",
        targetHanzi = "强烈",
        targetPinyin = "qiángliè",
        correctAnswer = "qianglie",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "l", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "强烈"
    ),

    Exercise(
        id = "u179_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 阳光 很 强烈。",
        targetPinyin = "Wàimiàn yángguāng hěn qiángliè.",
        targetTranslation = "Sinar matahari di luar sangat terik.",
        correctAnswer = "Sinar matahari di luar sangat terik.",
        audioToSpeak = "外面阳光很强烈。",
        options = listOf(
            "Sinar matahari di luar sangat terik.",
            "Tingkat kesulitan ujian kali ini tinggi.",
            "Tingkat bahasa Mandarinnya sangat tinggi.",
            "Tingkat kesulitan membaca buku ini tidak tinggi."
        )
    ),

    Exercise(
        id = "u179_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "运动 能 增强 体质。",
        targetPinyin = "Yùndòng néng zēngqiáng tǐzhì.",
        targetTranslation = "Olahraga dapat memperkuat daya tahan tubuh.",
        correctAnswer = "Olahraga dapat memperkuat daya tahan tubuh.",
        illustrationRes = 0,
        audioToSpeak = "运动能增强体质。",
        options = listOf(
            "Olahraga dapat memperkuat daya tahan tubuh.",
            "Banyak berlatih dapat memperkuat rasa percaya diri kita.",
            "Pemandangan di sana amat sangat indah.",
            "Masakan ini lumayan enak."
        )
    ),

    Exercise(
        id = "u179_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sinar matahari di luar sangat terik.",
        targetHanzi = "外面 阳光 很 强烈。",
        targetPinyin = "Wàimiàn yángguāng hěn qiángliè.",
        wordChips = listOf("阳光:yángguāng", "外面:Wàimiàn", "强烈。:qiángliè.", "很:hěn"),
        correctAnswer = "外面,阳光,很,强烈。",
        illustrationRes = 0,
        audioToSpeak = "外面阳光很强烈。"
    ),

    Exercise(
        id = "u179_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Olahraga dapat memperkuat daya tahan tubuh.",
        targetHanzi = "运动 能 增强 体质。",
        targetPinyin = "Yùndòng néng zēngqiáng tǐzhì.",
        wordChips = listOf("运动:Yùndòng", "增强:zēngqiáng", "能:néng", "体质。:tǐzhì."),
        correctAnswer = "运动,能,增强,体质。",
        audioToSpeak = "运动能增强体质。"
    )
)

val bab179Stage4Part2Exercises = listOf(
    Exercise(
        id = "u179_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强烈",
        targetPinyin = "qiángliè",
        targetTranslation = "kuat, tajam, intens",
        correctAnswer = "kuat, tajam, intens",
        audioToSpeak = "强烈",
        pictureOptions = listOf(
            PictureOption("u179_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u179_s4_p2_opt1_1", "kuat, tajam, intens", "", R.drawable.art_sport_fitness, true),
            PictureOption("u179_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u179_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增强",
        targetPinyin = "zēngqiáng",
        targetTranslation = "memperkuat, meningkatkan",
        correctAnswer = "memperkuat, meningkatkan",
        audioToSpeak = "增强",
        pictureOptions = listOf(
            PictureOption("u179_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s4_p2_opt2_1", "memperkuat, meningkatkan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u179_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u179_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u179_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强度",
        targetPinyin = "qiángdù",
        targetTranslation = "intensitas, kekuatan",
        correctAnswer = "intensitas, kekuatan",
        audioToSpeak = "强度",
        pictureOptions = listOf(
            PictureOption("u179_s4_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u179_s4_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s4_p2_q3_pc1_opt1", "intensitas, kekuatan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u179_s4_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u179_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s4_p2_m3_1", "强度", "qiángdù", "intensitas, kekuatan"),
            MatchPairItem("u179_s4_p2_m3_2", "强烈", "qiángliè", "kuat, tajam, intens"),
            MatchPairItem("u179_s4_p2_m3_3", "增强", "zēngqiáng", "memperkuat, meningkatkan")
        )
    ),

    Exercise(
        id = "u179_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat, tajam, intens",
        sentenceWithBlank = "强烈 (________)",
        targetHanzi = "强烈",
        targetPinyin = "qiángliè",
        correctAnswer = "qianglie",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "l", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "强烈"
    ),

    Exercise(
        id = "u179_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkuat, meningkatkan",
        sentenceWithBlank = "增强 (________)",
        targetHanzi = "增强",
        targetPinyin = "zēngqiáng",
        correctAnswer = "zengqiang",
        keyboardKeys = listOf("z", "e", "n", "g", "q", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "增强"
    ),

    Exercise(
        id = "u179_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 运动 强度 很 大。",
        targetPinyin = "Jīntiān de yùndòng qiángdù hěn dà.",
        targetTranslation = "Intensitas olahraga hari ini sangat besar.",
        correctAnswer = "Intensitas olahraga hari ini sangat besar.",
        audioToSpeak = "今天的运动强度很大。",
        options = listOf(
            "Intensitas olahraga hari ini sangat besar.",
            "Tingkat bahasa Mandarinnya sangat tinggi.",
            "Tingkat kesulitan membaca buku ini tidak tinggi.",
            "Sinar matahari di luar sangat terik."
        )
    ),

    Exercise(
        id = "u179_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 练习 能 增强 我们的 信心。",
        targetPinyin = "Duō liànxí néng zēngqiáng wǒmende xìnxīn.",
        targetTranslation = "Banyak berlatih dapat memperkuat rasa percaya diri kita.",
        correctAnswer = "Banyak berlatih dapat memperkuat rasa percaya diri kita.",
        illustrationRes = 0,
        audioToSpeak = "多练习能增强我们的信心。",
        options = listOf(
            "Banyak berlatih dapat memperkuat rasa percaya diri kita.",
            "Pemandangan di sana amat sangat indah.",
            "Masakan ini lumayan enak.",
            "Bekerja berlebihan tidak baik untuk tubuh."
        )
    ),

    Exercise(
        id = "u179_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Intensitas olahraga hari ini sangat besar.",
        targetHanzi = "今天 的 运动 强度 很 大。",
        targetPinyin = "Jīntiān de yùndòng qiángdù hěn dà.",
        wordChips = listOf("很:hěn", "强度:qiángdù", "的:de", "运动:yùndòng", "大。:dà.", "今天:Jīntiān"),
        correctAnswer = "今天,的,运动,强度,很,大。",
        illustrationRes = 0,
        audioToSpeak = "今天的运动强度很大。"
    ),

    Exercise(
        id = "u179_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak berlatih dapat memperkuat rasa percaya diri kita.",
        targetHanzi = "多 练习 能 增强 我们的 信心。",
        targetPinyin = "Duō liànxí néng zēngqiáng wǒmende xìnxīn.",
        wordChips = listOf("增强:zēngqiáng", "多:Duō", "能:néng", "练习:liànxí", "我们的:wǒmende", "信心。:xìnxīn."),
        correctAnswer = "多,练习,能,增强,我们的,信心。",
        audioToSpeak = "多练习能增强我们的信心。"
    )
)
