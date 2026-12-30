package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab137Stage5Part1Exercises = listOf(
    Exercise(
        id = "u137_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请在这里等候。",
        targetPinyin = "Qǐng zài zhèlǐ děnghòu.",
        targetTranslation = "Silakan menunggu di sini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("等候。:děnghòu.", "这里:zhèlǐ", "在:zài", "请:Qǐng"),
        correctAnswer = "请,在,这里,等候。",
        audioToSpeak = "请在这里等候。"
    ),
    Exercise(
        id = "u137_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天天气如何？",
        targetPinyin = "Míngtiān tiānqì rúhé?",
        targetTranslation = "Bagaimana cuaca besok?",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("天气:tiānqì", "明天:Míngtiān", "如何？:rúhé?"),
        correctAnswer = "明天,天气,如何？",
        audioToSpeak = "明天天气如何？"
    ),
    Exercise(
        id = "u137_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请在这里等候。",
        targetPinyin = "Qǐng zài zhèlǐ děnghòu.",
        targetTranslation = "Silakan menunggu di sini.",
        sentenceWithBlank = "____ 在 这里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "等候。:děnghòu.", "这里:zhèlǐ", "在:zài"),
        correctAnswer = "请,等候。",
        audioToSpeak = "请在这里等候。"
    ),
    Exercise(
        id = "u137_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天天气如何？",
        targetPinyin = "Míngtiān tiānqì rúhé?",
        targetTranslation = "Bagaimana cuaca besok?",
        sentenceWithBlank = "____ 天气 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "如何？:rúhé?", "天气:tiānqì", "等候。:děnghòu."),
        correctAnswer = "明天,如何？",
        audioToSpeak = "明天天气如何？"
    ),
    Exercise(
        id = "u137_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季度",
        targetPinyin = "jìdù",
        targetTranslation = "triwulan, kuartal",
        correctAnswer = "triwulan, kuartal",
        audioToSpeak = "季度",
        pictureOptions = listOf(
            PictureOption("u137_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u137_s5_p1_opt1_1", "triwulan, kuartal", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u137_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u137_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u137_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等候",
        targetPinyin = "děnghòu",
        targetTranslation = "menunggu",
        correctAnswer = "menunggu",
        audioToSpeak = "等候",
        pictureOptions = listOf(
            PictureOption("u137_s5_p1_opt2_1", "menunggu", "", R.drawable.art_rel_couple, true),
            PictureOption("u137_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u137_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u137_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u137_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如何",
        targetPinyin = "rúhé",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "如何",
        pictureOptions = listOf(
            PictureOption("u137_s5_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u137_s5_p1_q3_pc1_opt2", "bagaimana", "", R.drawable.art_log_question, true),
            PictureOption("u137_s5_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u137_s5_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u137_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s5_p1_m3_1", "季度", "jìdù", "triwulan, kuartal"),
            MatchPairItem("u137_s5_p1_m3_2", "等候", "děnghòu", "menunggu"),
            MatchPairItem("u137_s5_p1_m3_3", "如何", "rúhé", "bagaimana")
        )
    ),

    Exercise(
        id = "u137_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "triwulan, kuartal",
        sentenceWithBlank = "季度 (________)",
        targetHanzi = "季度",
        targetPinyin = "jìdù",
        correctAnswer = "jidu",
        keyboardKeys = listOf("j", "i", "d", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "季度"
    ),

    Exercise(
        id = "u137_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunggu",
        sentenceWithBlank = "等候 (________)",
        targetHanzi = "等候",
        targetPinyin = "děnghòu",
        correctAnswer = "denghou",
        keyboardKeys = listOf("d", "e", "n", "g", "h", "o", "u", "a", "i", "s", "t", "l"),
        audioToSpeak = "等候"
    ),

    Exercise(
        id = "u137_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 这里 等候。",
        targetPinyin = "Qǐng zài zhèlǐ děnghòu.",
        targetTranslation = "Silakan menunggu di sini.",
        correctAnswer = "Silakan menunggu di sini.",
        audioToSpeak = "请在这里等候。",
        options = listOf(
            "Silakan menunggu di sini.",
            "Setelah suhu naik di musim panas, enak makan es krim.",
            "Sekeliling sangat tenang.",
            "Lautan luas tak terbatas."
        )
    ),

    Exercise(
        id = "u137_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 天气 如何？",
        targetPinyin = "Míngtiān tiānqì rúhé?",
        targetTranslation = "Bagaimana cuaca besok?",
        correctAnswer = "Bagaimana cuaca besok?",
        illustrationRes = 0,
        audioToSpeak = "明天天气如何？",
        options = listOf(
            "Bagaimana cuaca besok?",
            "Pekerjaan kuartal ini sangat sibuk.",
            "Kami menunggu kedatangan guru di depan pintu.",
            "Kakek menceritakan kisah."
        )
    ),

    Exercise(
        id = "u137_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan menunggu di sini.",
        targetHanzi = "请 在 这里 等候。",
        targetPinyin = "Qǐng zài zhèlǐ děnghòu.",
        wordChips = listOf("等候。:děnghòu.", "这里:zhèlǐ", "在:zài", "请:Qǐng"),
        correctAnswer = "请,在,这里,等候。",
        illustrationRes = 0,
        audioToSpeak = "请在这里等候。"
    ),

    Exercise(
        id = "u137_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimana cuaca besok?",
        targetHanzi = "明天 天气 如何？",
        targetPinyin = "Míngtiān tiānqì rúhé?",
        wordChips = listOf("天气:tiānqì", "明天:Míngtiān", "如何？:rúhé?"),
        correctAnswer = "明天,天气,如何？",
        audioToSpeak = "明天天气如何？"
    )
)

val bab137Stage5Part2Exercises = listOf(
    Exercise(
        id = "u137_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等候",
        targetPinyin = "děnghòu",
        targetTranslation = "menunggu",
        correctAnswer = "menunggu",
        audioToSpeak = "等候",
        pictureOptions = listOf(
            PictureOption("u137_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u137_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u137_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u137_s5_p2_opt1_1", "menunggu", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u137_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如何",
        targetPinyin = "rúhé",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "如何",
        pictureOptions = listOf(
            PictureOption("u137_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u137_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u137_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u137_s5_p2_opt2_1", "bagaimana", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u137_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季度",
        targetPinyin = "jìdù",
        targetTranslation = "triwulan, kuartal",
        correctAnswer = "triwulan, kuartal",
        audioToSpeak = "季度",
        pictureOptions = listOf(
            PictureOption("u137_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u137_s5_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u137_s5_p2_q3_pc1_opt1", "triwulan, kuartal", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u137_s5_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u137_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s5_p2_m3_1", "季度", "jìdù", "triwulan, kuartal"),
            MatchPairItem("u137_s5_p2_m3_2", "等候", "děnghòu", "menunggu"),
            MatchPairItem("u137_s5_p2_m3_3", "如何", "rúhé", "bagaimana")
        )
    ),

    Exercise(
        id = "u137_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunggu",
        sentenceWithBlank = "等候 (________)",
        targetHanzi = "等候",
        targetPinyin = "děnghòu",
        correctAnswer = "denghou",
        keyboardKeys = listOf("d", "e", "n", "g", "h", "o", "u", "a", "i", "s", "t", "l"),
        audioToSpeak = "等候"
    ),

    Exercise(
        id = "u137_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana",
        sentenceWithBlank = "如何 (________)",
        targetHanzi = "如何",
        targetPinyin = "rúhé",
        correctAnswer = "ruhe",
        keyboardKeys = listOf("r", "u", "h", "e", "a", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "如何"
    ),

    Exercise(
        id = "u137_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 季度 的 工作 很 忙。",
        targetPinyin = "Zhège jìdù de gōngzuò hěn máng.",
        targetTranslation = "Pekerjaan kuartal ini sangat sibuk.",
        correctAnswer = "Pekerjaan kuartal ini sangat sibuk.",
        audioToSpeak = "这个季度的工作很忙。",
        options = listOf(
            "Pekerjaan kuartal ini sangat sibuk.",
            "Sekeliling sangat tenang.",
            "Lautan luas tak terbatas.",
            "Kucing kecil berlari ke mana-mana di rumah."
        )
    ),

    Exercise(
        id = "u137_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 在 门口 等候 老师 到来。",
        targetPinyin = "Wǒmen zài ménkǒu děnghòu lǎoshī dàolái.",
        targetTranslation = "Kami menunggu kedatangan guru di depan pintu.",
        correctAnswer = "Kami menunggu kedatangan guru di depan pintu.",
        illustrationRes = 0,
        audioToSpeak = "我们在门口等候老师到来。",
        options = listOf(
            "Kami menunggu kedatangan guru di depan pintu.",
            "Pekerjaan kuartal ini sangat sibuk.",
            "Kakek menceritakan kisah.",
            "Warna merah melambangkan kebahagiaan."
        )
    ),

    Exercise(
        id = "u137_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan kuartal ini sangat sibuk.",
        targetHanzi = "这个 季度 的 工作 很 忙。",
        targetPinyin = "Zhège jìdù de gōngzuò hěn máng.",
        wordChips = listOf("忙。:máng.", "的:de", "很:hěn", "这个:Zhège", "季度:jìdù", "工作:gōngzuò"),
        correctAnswer = "这个,季度,的,工作,很,忙。",
        illustrationRes = 0,
        audioToSpeak = "这个季度的工作很忙。"
    ),

    Exercise(
        id = "u137_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menunggu kedatangan guru di depan pintu.",
        targetHanzi = "我们 在 门口 等候 老师 到来。",
        targetPinyin = "Wǒmen zài ménkǒu děnghòu lǎoshī dàolái.",
        wordChips = listOf("老师:lǎoshī", "门口:ménkǒu", "等候:děnghòu", "我们:Wǒmen", "到来。:dàolái.", "在:zài"),
        correctAnswer = "我们,在,门口,等候,老师,到来。",
        audioToSpeak = "我们在门口等候老师到来。"
    )
)
