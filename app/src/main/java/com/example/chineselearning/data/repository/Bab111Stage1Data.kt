package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab111Stage1Part1Exercises = listOf(
    Exercise(
        id = "u111_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我热爱音乐。",
        targetPinyin = "Wǒ rè’ài yīnyuè.",
        targetTranslation = "Aku sangat mencintai musik.",
        dialogueSpeakerText = "他们正在谈恋爱。",
        dialogueSpeakerPinyin = "Tāmen zhèngzài tán liàn’ài.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "音乐。:yīnyuè.", "热爱:rè’ài"),
        correctAnswer = "我,热爱,音乐。",
        audioToSpeak = "我热爱音乐。"
    ),
    Exercise(
        id = "u111_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们正在谈恋爱。",
        targetPinyin = "Tāmen zhèngzài tán liàn’ài.",
        targetTranslation = "Mereka sedang berpacaran.",
        dialogueSpeakerText = "我热爱音乐。",
        dialogueSpeakerPinyin = "Wǒ rè’ài yīnyuè.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("恋爱。:liàn’ài.", "谈:tán", "正在:zhèngzài", "他们:Tāmen"),
        correctAnswer = "他们,正在,谈,恋爱。",
        audioToSpeak = "他们正在谈恋爱。"
    ),
    Exercise(
        id = "u111_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我热爱音乐。",
        targetPinyin = "Wǒ rè’ài yīnyuè.",
        targetTranslation = "Aku sangat mencintai musik.",
        sentenceWithBlank = "____ 热爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "音乐。:yīnyuè.", "热爱:rè’ài", "恋爱。:liàn’ài."),
        correctAnswer = "我,音乐。",
        audioToSpeak = "我热爱音乐。"
    ),
    Exercise(
        id = "u111_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们正在谈恋爱。",
        targetPinyin = "Tāmen zhèngzài tán liàn’ài.",
        targetTranslation = "Mereka sedang berpacaran.",
        sentenceWithBlank = "____ 正在 谈 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "恋爱。:liàn’ài.", "谈:tán", "正在:zhèngzài"),
        correctAnswer = "他们,恋爱。",
        audioToSpeak = "他们正在谈恋爱。"
    ),
    Exercise(
        id = "u111_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恋爱",
        targetPinyin = "liàn’ài",
        targetTranslation = "Jatuh cinta / pacaran",
        correctAnswer = "Jatuh cinta / pacaran",
        audioToSpeak = "恋爱",
        pictureOptions = listOf(
            PictureOption("u111_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u111_s1_p1_opt1_1", "Jatuh cinta / pacaran", "", R.drawable.art_rel_couple, true),
            PictureOption("u111_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u111_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失恋",
        targetPinyin = "shīliàn",
        targetTranslation = "Patah hati / putus cinta",
        correctAnswer = "Patah hati / putus cinta",
        audioToSpeak = "失恋",
        pictureOptions = listOf(
            PictureOption("u111_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u111_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u111_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u111_s1_p1_opt2_1", "Patah hati / putus cinta", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u111_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热爱",
        targetPinyin = "rè’ài",
        targetTranslation = "Mencintai mendalam",
        correctAnswer = "Mencintai mendalam",
        audioToSpeak = "热爱",
        pictureOptions = listOf(
            PictureOption("u111_s1_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u111_s1_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u111_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u111_s1_p1_q3_pc1_opt1", "Mencintai mendalam", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u111_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s1_p1_m3_1", "恋爱", "liàn’ài", "Jatuh cinta / pacaran"),
            MatchPairItem("u111_s1_p1_m3_2", "失恋", "shīliàn", "Patah hati / putus cinta"),
            MatchPairItem("u111_s1_p1_m3_3", "热爱", "rè’ài", "Mencintai mendalam")
        )
    ),

    Exercise(
        id = "u111_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jatuh cinta / pacaran",
        sentenceWithBlank = "恋爱 (________)",
        targetHanzi = "恋爱",
        targetPinyin = "liàn’ài",
        correctAnswer = "lianai",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "恋爱"
    ),

    Exercise(
        id = "u111_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Patah hati / putus cinta",
        sentenceWithBlank = "失恋 (________)",
        targetHanzi = "失恋",
        targetPinyin = "shīliàn",
        correctAnswer = "shilian",
        keyboardKeys = listOf("s", "h", "i", "l", "a", "n", "e", "o", "u", "g", "t", "m"),
        audioToSpeak = "失恋"
    ),

    Exercise(
        id = "u111_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 热爱 音乐。",
        targetPinyin = "Wǒ rè’ài yīnyuè.",
        targetTranslation = "Aku sangat mencintai musik.",
        correctAnswer = "Aku sangat mencintai musik.",
        audioToSpeak = "我热爱音乐。",
        options = listOf(
            "Aku sangat mencintai musik.",
            "Upacara pernikahannya sangat meriah.",
            "Mereka adalah sepasang suami istri.",
            "Besok kami pergi menghadiri pernikahan kakak."
        )
    ),

    Exercise(
        id = "u111_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 正在 谈 恋爱。",
        targetPinyin = "Tāmen zhèngzài tán liàn’ài.",
        targetTranslation = "Mereka sedang berpacaran.",
        correctAnswer = "Mereka sedang berpacaran.",
        illustrationRes = 0,
        audioToSpeak = "他们正在谈恋爱。",
        options = listOf(
            "Mereka sedang berpacaran.",
            "Besok kami pergi menghadiri pernikahan kakak.",
            "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
            "Dia sangat mencintai istrinya."
        )
    ),

    Exercise(
        id = "u111_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku sangat mencintai musik.",
        targetHanzi = "我 热爱 音乐。",
        targetPinyin = "Wǒ rè’ài yīnyuè.",
        wordChips = listOf("我:Wǒ", "音乐。:yīnyuè.", "热爱:rè’ài"),
        correctAnswer = "我,热爱,音乐。",
        illustrationRes = 0,
        audioToSpeak = "我热爱音乐。"
    ),

    Exercise(
        id = "u111_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka sedang berpacaran.",
        targetHanzi = "他们 正在 谈 恋爱。",
        targetPinyin = "Tāmen zhèngzài tán liàn’ài.",
        wordChips = listOf("恋爱。:liàn’ài.", "谈:tán", "正在:zhèngzài", "他们:Tāmen"),
        correctAnswer = "他们,正在,谈,恋爱。",
        audioToSpeak = "他们正在谈恋爱。"
    )
)

val bab111Stage1Part2Exercises = listOf(
    Exercise(
        id = "u111_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失恋",
        targetPinyin = "shīliàn",
        targetTranslation = "Patah hati / putus cinta",
        correctAnswer = "Patah hati / putus cinta",
        audioToSpeak = "失恋",
        pictureOptions = listOf(
            PictureOption("u111_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u111_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u111_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u111_s1_p2_opt1_1", "Patah hati / putus cinta", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u111_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热爱",
        targetPinyin = "rè’ài",
        targetTranslation = "Mencintai mendalam",
        correctAnswer = "Mencintai mendalam",
        audioToSpeak = "热爱",
        pictureOptions = listOf(
            PictureOption("u111_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u111_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u111_s1_p2_opt2_1", "Mencintai mendalam", "", R.drawable.art_rel_couple, true),
            PictureOption("u111_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u111_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恋爱",
        targetPinyin = "liàn’ài",
        targetTranslation = "Jatuh cinta / pacaran",
        correctAnswer = "Jatuh cinta / pacaran",
        audioToSpeak = "恋爱",
        pictureOptions = listOf(
            PictureOption("u111_s1_p2_q3_pc1_opt4", "Jatuh cinta / pacaran", "", R.drawable.art_rel_couple, true),
            PictureOption("u111_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u111_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u111_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s1_p2_m3_1", "恋爱", "liàn’ài", "Jatuh cinta / pacaran"),
            MatchPairItem("u111_s1_p2_m3_2", "失恋", "shīliàn", "Patah hati / putus cinta"),
            MatchPairItem("u111_s1_p2_m3_3", "热爱", "rè’ài", "Mencintai mendalam")
        )
    ),

    Exercise(
        id = "u111_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Patah hati / putus cinta",
        sentenceWithBlank = "失恋 (________)",
        targetHanzi = "失恋",
        targetPinyin = "shīliàn",
        correctAnswer = "shilian",
        keyboardKeys = listOf("s", "h", "i", "l", "a", "n", "e", "o", "u", "g", "t", "m"),
        audioToSpeak = "失恋"
    ),

    Exercise(
        id = "u111_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencintai mendalam",
        sentenceWithBlank = "热爱 (________)",
        targetHanzi = "热爱",
        targetPinyin = "rè’ài",
        correctAnswer = "reai",
        keyboardKeys = listOf("r", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "热爱"
    ),

    Exercise(
        id = "u111_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 失恋 了， 心情 很 不好。",
        targetPinyin = "Tā shīliàn le, xīnqíng hěn bùhǎo.",
        targetTranslation = "Dia patah hati, suasana hatinya sangat buruk.",
        correctAnswer = "Dia patah hati, suasana hatinya sangat buruk.",
        audioToSpeak = "他失恋了，心情很不好。",
        options = listOf(
            "Dia patah hati, suasana hatinya sangat buruk.",
            "Mereka adalah sepasang suami istri.",
            "Besok kami pergi menghadiri pernikahan kakak.",
            "Pasangan suami istri itu memutuskan bercerai tahun lalu."
        )
    ),

    Exercise(
        id = "u111_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 非常 热爱 自己的 工作。",
        targetPinyin = "Lǎoshī fēicháng rè’ài zìjǐde gōngzuò.",
        targetTranslation = "Guru sangat mencintai pekerjaannya.",
        correctAnswer = "Guru sangat mencintai pekerjaannya.",
        illustrationRes = 0,
        audioToSpeak = "老师非常热爱自己的工作。",
        options = listOf(
            "Guru sangat mencintai pekerjaannya.",
            "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
            "Dia sangat mencintai istrinya.",
            "Ibu tersayang, terima kasih!"
        )
    ),

    Exercise(
        id = "u111_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia patah hati, suasana hatinya sangat buruk.",
        targetHanzi = "他 失恋 了， 心情 很 不好。",
        targetPinyin = "Tā shīliàn le, xīnqíng hěn bùhǎo.",
        wordChips = listOf("心情:xīnqíng", "了，:le,", "失恋:shīliàn", "不好。:bùhǎo.", "很:hěn", "他:Tā"),
        correctAnswer = "他,失恋,了，,心情,很,不好。",
        illustrationRes = 0,
        audioToSpeak = "他失恋了，心情很不好。"
    ),

    Exercise(
        id = "u111_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru sangat mencintai pekerjaannya.",
        targetHanzi = "老师 非常 热爱 自己的 工作。",
        targetPinyin = "Lǎoshī fēicháng rè’ài zìjǐde gōngzuò.",
        wordChips = listOf("非常:fēicháng", "热爱:rè’ài", "工作。:gōngzuò.", "自己的:zìjǐde", "老师:Lǎoshī"),
        correctAnswer = "老师,非常,热爱,自己的,工作。",
        audioToSpeak = "老师非常热爱自己的工作。"
    )
)
