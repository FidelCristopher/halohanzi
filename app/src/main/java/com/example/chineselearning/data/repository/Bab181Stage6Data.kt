package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage6Part1Exercises = listOf(
    Exercise(
        id = "u181_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的工作很稳定。",
        targetPinyin = "Tā de gōngzuò hěn wěndìng.",
        targetTranslation = "Pekerjaannya sangat stabil.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "工作:gōngzuò", "稳定。:wěndìng.", "很:hěn", "他:Tā"),
        correctAnswer = "他,的,工作,很,稳定。",
        audioToSpeak = "他的工作很稳定。"
    ),
    Exercise(
        id = "u181_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我定期去医院。",
        targetPinyin = "Wǒ dìngqī qù yīyuàn.",
        targetTranslation = "Saya rutin pergi ke rumah sakit.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "定期:dìngqī", "医院。:yīyuàn.", "去:qù"),
        correctAnswer = "我,定期,去,医院。",
        audioToSpeak = "我定期去医院。"
    ),
    Exercise(
        id = "u181_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的工作很稳定。",
        targetPinyin = "Tā de gōngzuò hěn wěndìng.",
        targetTranslation = "Pekerjaannya sangat stabil.",
        sentenceWithBlank = "____ 的 工作 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "稳定。:wěndìng.", "的:de", "工作:gōngzuò"),
        correctAnswer = "他,稳定。",
        audioToSpeak = "他的工作很稳定。"
    ),
    Exercise(
        id = "u181_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我定期去医院。",
        targetPinyin = "Wǒ dìngqī qù yīyuàn.",
        targetTranslation = "Saya rutin pergi ke rumah sakit.",
        sentenceWithBlank = "____ 定期 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "医院。:yīyuàn.", "定期:dìngqī", "去:qù"),
        correctAnswer = "我,医院。",
        audioToSpeak = "我定期去医院。"
    ),
    Exercise(
        id = "u181_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稳定",
        targetPinyin = "wěndìng",
        targetTranslation = "stabil; menstabilkan",
        correctAnswer = "stabil; menstabilkan",
        audioToSpeak = "稳定",
        pictureOptions = listOf(
            PictureOption("u181_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u181_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u181_s6_p1_opt1_1", "stabil; menstabilkan", "", R.drawable.art_gram_future, true),
            PictureOption("u181_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u181_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定期",
        targetPinyin = "dìngqī",
        targetTranslation = "berkala, rutin",
        correctAnswer = "berkala, rutin",
        audioToSpeak = "定期",
        pictureOptions = listOf(
            PictureOption("u181_s6_p1_opt2_1", "berkala, rutin", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u181_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u181_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u181_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "固定",
        targetPinyin = "gùdìng",
        targetTranslation = "tetap",
        correctAnswer = "tetap",
        audioToSpeak = "固定",
        pictureOptions = listOf(
            PictureOption("u181_s6_p1_q3_pc1_opt1", "tetap", "", R.drawable.art_cal_today, true),
            PictureOption("u181_s6_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s6_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s6_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u181_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s6_p1_m3_1", "稳定", "wěndìng", "stabil; menstabilkan"),
            MatchPairItem("u181_s6_p1_m3_2", "定期", "dìngqī", "berkala, rutin"),
            MatchPairItem("u181_s6_p1_m3_3", "固定", "gùdìng", "tetap")
        )
    ),

    Exercise(
        id = "u181_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stabil; menstabilkan",
        sentenceWithBlank = "稳定 (________)",
        targetHanzi = "稳定",
        targetPinyin = "wěndìng",
        correctAnswer = "wending",
        keyboardKeys = listOf("w", "e", "n", "d", "i", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "稳定"
    ),

    Exercise(
        id = "u181_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkala, rutin",
        sentenceWithBlank = "定期 (________)",
        targetHanzi = "定期",
        targetPinyin = "dìngqī",
        correctAnswer = "dingqi",
        keyboardKeys = listOf("d", "i", "n", "g", "q", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "定期"
    ),

    Exercise(
        id = "u181_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 工作 很 稳定。",
        targetPinyin = "Tā de gōngzuò hěn wěndìng.",
        targetTranslation = "Pekerjaannya sangat stabil.",
        correctAnswer = "Pekerjaannya sangat stabil.",
        audioToSpeak = "他的工作很稳定。",
        options = listOf(
            "Pekerjaannya sangat stabil.",
            "Kami diperkirakan tiba pukul lima.",
            "Dari sini terlihat jelas bahwa ia sangat giat.",
            "Rapat ini diperkirakan berlangsung dua jam."
        )
    ),

    Exercise(
        id = "u181_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 定期 去 医院。",
        targetPinyin = "Wǒ dìngqī qù yīyuàn.",
        targetTranslation = "Saya rutin pergi ke rumah sakit.",
        correctAnswer = "Saya rutin pergi ke rumah sakit.",
        illustrationRes = 0,
        audioToSpeak = "我定期去医院。",
        options = listOf(
            "Saya rutin pergi ke rumah sakit.",
            "Pekerjaannya sangat stabil.",
            "Kami punya rapat tetap setiap minggu.",
            "Kakek rutin memeriksa kesehatan tubuh."
        )
    ),

    Exercise(
        id = "u181_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaannya sangat stabil.",
        targetHanzi = "他 的 工作 很 稳定。",
        targetPinyin = "Tā de gōngzuò hěn wěndìng.",
        wordChips = listOf("的:de", "工作:gōngzuò", "稳定。:wěndìng.", "很:hěn", "他:Tā"),
        correctAnswer = "他,的,工作,很,稳定。",
        illustrationRes = 0,
        audioToSpeak = "他的工作很稳定。"
    ),

    Exercise(
        id = "u181_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya rutin pergi ke rumah sakit.",
        targetHanzi = "我 定期 去 医院。",
        targetPinyin = "Wǒ dìngqī qù yīyuàn.",
        wordChips = listOf("我:Wǒ", "定期:dìngqī", "医院。:yīyuàn.", "去:qù"),
        correctAnswer = "我,定期,去,医院。",
        audioToSpeak = "我定期去医院。"
    )
)

val bab181Stage6Part2Exercises = listOf(
    Exercise(
        id = "u181_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定期",
        targetPinyin = "dìngqī",
        targetTranslation = "berkala, rutin",
        correctAnswer = "berkala, rutin",
        audioToSpeak = "定期",
        pictureOptions = listOf(
            PictureOption("u181_s6_p2_opt1_1", "berkala, rutin", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u181_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u181_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u181_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u181_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "固定",
        targetPinyin = "gùdìng",
        targetTranslation = "tetap",
        correctAnswer = "tetap",
        audioToSpeak = "固定",
        pictureOptions = listOf(
            PictureOption("u181_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s6_p2_opt2_1", "tetap", "", R.drawable.art_cal_today, true),
            PictureOption("u181_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u181_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稳定",
        targetPinyin = "wěndìng",
        targetTranslation = "stabil; menstabilkan",
        correctAnswer = "stabil; menstabilkan",
        audioToSpeak = "稳定",
        pictureOptions = listOf(
            PictureOption("u181_s6_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u181_s6_p2_q3_pc1_opt3", "stabil; menstabilkan", "", R.drawable.art_gram_future, true),
            PictureOption("u181_s6_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u181_s6_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u181_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s6_p2_m3_1", "稳定", "wěndìng", "stabil; menstabilkan"),
            MatchPairItem("u181_s6_p2_m3_2", "定期", "dìngqī", "berkala, rutin"),
            MatchPairItem("u181_s6_p2_m3_3", "固定", "gùdìng", "tetap")
        )
    ),

    Exercise(
        id = "u181_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkala, rutin",
        sentenceWithBlank = "定期 (________)",
        targetHanzi = "定期",
        targetPinyin = "dìngqī",
        correctAnswer = "dingqi",
        keyboardKeys = listOf("d", "i", "n", "g", "q", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "定期"
    ),

    Exercise(
        id = "u181_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetap",
        sentenceWithBlank = "固定 (________)",
        targetHanzi = "固定",
        targetPinyin = "gùdìng",
        correctAnswer = "guding",
        keyboardKeys = listOf("g", "u", "d", "i", "n", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "固定"
    ),

    Exercise(
        id = "u181_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 每周 有 固定 会议。",
        targetPinyin = "Wǒmen měizhōu yǒu gùdìng huìyì.",
        targetTranslation = "Kami punya rapat tetap setiap minggu.",
        correctAnswer = "Kami punya rapat tetap setiap minggu.",
        audioToSpeak = "我们每周有固定会议。",
        options = listOf(
            "Kami punya rapat tetap setiap minggu.",
            "Dari sini terlihat jelas bahwa ia sangat giat.",
            "Rapat ini diperkirakan berlangsung dua jam.",
            "Ia adalah orang yang dapat diandalkan."
        )
    ),

    Exercise(
        id = "u181_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 定期 检查 身体 健康。",
        targetPinyin = "Yéye dìngqī jiǎnchá shēntǐ jiànkāng.",
        targetTranslation = "Kakek rutin memeriksa kesehatan tubuh.",
        correctAnswer = "Kakek rutin memeriksa kesehatan tubuh.",
        illustrationRes = 0,
        audioToSpeak = "爷爷定期检查身体健康。",
        options = listOf(
            "Kakek rutin memeriksa kesehatan tubuh.",
            "Saya rutin pergi ke rumah sakit.",
            "Kami punya rapat tetap setiap minggu.",
            "Air sangat diperlukan dalam kehidupan."
        )
    ),

    Exercise(
        id = "u181_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami punya rapat tetap setiap minggu.",
        targetHanzi = "我们 每周 有 固定 会议。",
        targetPinyin = "Wǒmen měizhōu yǒu gùdìng huìyì.",
        wordChips = listOf("固定:gùdìng", "我们:Wǒmen", "有:yǒu", "每周:měizhōu", "会议。:huìyì."),
        correctAnswer = "我们,每周,有,固定,会议。",
        illustrationRes = 0,
        audioToSpeak = "我们每周有固定会议。"
    ),

    Exercise(
        id = "u181_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek rutin memeriksa kesehatan tubuh.",
        targetHanzi = "爷爷 定期 检查 身体 健康。",
        targetPinyin = "Yéye dìngqī jiǎnchá shēntǐ jiànkāng.",
        wordChips = listOf("检查:jiǎnchá", "健康。:jiànkāng.", "爷爷:Yéye", "身体:shēntǐ", "定期:dìngqī"),
        correctAnswer = "爷爷,定期,检查,身体,健康。",
        audioToSpeak = "爷爷定期检查身体健康。"
    )
)
