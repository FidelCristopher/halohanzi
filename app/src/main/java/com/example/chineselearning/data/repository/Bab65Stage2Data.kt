package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab65Stage2Part1Exercises = listOf(
    Exercise(
        id = "u65_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是好主意！",
        targetPinyin = "Zhè shì hǎo zhǔyi!",
        targetTranslation = "Ini ide yang bagus!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好:hǎo", "这:Zhè", "是:shì", "主意！:zhǔyi!"),
        correctAnswer = "这,是,好,主意！",
        audioToSpeak = "这是好主意！"
    ),
    Exercise(
        id = "u65_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "让我考虑一下。",
        targetPinyin = "Ràng wǒ kǎolǜ yíxià.",
        targetTranslation = "Biar saya pertimbangkan sebentar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("让:Ràng", "我:wǒ", "一下。:yíxià.", "考虑:kǎolǜ"),
        correctAnswer = "让,我,考虑,一下。",
        audioToSpeak = "让我考虑一下。"
    ),
    Exercise(
        id = "u65_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是好主意！",
        targetPinyin = "Zhè shì hǎo zhǔyi!",
        targetTranslation = "Ini ide yang bagus!",
        sentenceWithBlank = "____ 是 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "主意！:zhǔyi!", "好:hǎo", "是:shì"),
        correctAnswer = "这,主意！",
        audioToSpeak = "这是好主意！"
    ),
    Exercise(
        id = "u65_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "让我考虑一下。",
        targetPinyin = "Ràng wǒ kǎolǜ yíxià.",
        targetTranslation = "Biar saya pertimbangkan sebentar.",
        sentenceWithBlank = "____ 我 考虑 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("让:Ràng", "一下。:yíxià.", "我:wǒ", "考虑:kǎolǜ"),
        correctAnswer = "让,一下。",
        audioToSpeak = "让我考虑一下。"
    ),
    Exercise(
        id = "u65_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想法",
        targetPinyin = "xiǎngfǎ",
        targetTranslation = "Gagasan / pemikiran",
        correctAnswer = "Gagasan / pemikiran",
        audioToSpeak = "想法",
        pictureOptions = listOf(
            PictureOption("u65_s2_p1_opt1_1", "Gagasan / pemikiran", "", R.drawable.art_food_noodles, true),
            PictureOption("u65_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u65_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u65_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u65_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主意",
        targetPinyin = "zhǔyi",
        targetTranslation = "Ide / rencana",
        correctAnswer = "Ide / rencana",
        audioToSpeak = "主意",
        pictureOptions = listOf(
            PictureOption("u65_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u65_s2_p1_opt2_1", "Ide / rencana", "", R.drawable.art_target_goal, true),
            PictureOption("u65_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u65_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u65_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考虑",
        targetPinyin = "kǎolǜ",
        targetTranslation = "Mempertimbangkan",
        correctAnswer = "Mempertimbangkan",
        audioToSpeak = "考虑",
        pictureOptions = listOf(
            PictureOption("u65_s2_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u65_s2_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u65_s2_p1_q3_pc1_opt2", "Mempertimbangkan", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u65_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u65_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s2_p1_m3_1", "想法", "xiǎngfǎ", "Gagasan / pemikiran"),
            MatchPairItem("u65_s2_p1_m3_2", "主意", "zhǔyi", "Ide / rencana"),
            MatchPairItem("u65_s2_p1_m3_3", "考虑", "kǎolǜ", "Mempertimbangkan")
        )
    ),

    Exercise(
        id = "u65_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gagasan / pemikiran",
        sentenceWithBlank = "想法 (________)",
        targetHanzi = "想法",
        targetPinyin = "xiǎngfǎ",
        correctAnswer = "xiangfa",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "f", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "想法"
    ),

    Exercise(
        id = "u65_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ide / rencana",
        sentenceWithBlank = "主意 (________)",
        targetHanzi = "主意",
        targetPinyin = "zhǔyi",
        correctAnswer = "zhuyi",
        keyboardKeys = listOf("z", "h", "u", "y", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "主意"
    ),

    Exercise(
        id = "u65_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 好 主意！",
        targetPinyin = "Zhè shì hǎo zhǔyi!",
        targetTranslation = "Ini ide yang bagus!",
        correctAnswer = "Ini ide yang bagus!",
        audioToSpeak = "这是好主意！",
        options = listOf(
            "Ini ide yang bagus!",
            "Gagasanmu ini sangat bagus.",
            "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
            "Coba tebak ini apa?"
        )
    ),

    Exercise(
        id = "u65_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "让 我 考虑 一下。",
        targetPinyin = "Ràng wǒ kǎolǜ yíxià.",
        targetTranslation = "Biar saya pertimbangkan sebentar.",
        correctAnswer = "Biar saya pertimbangkan sebentar.",
        illustrationRes = 0,
        audioToSpeak = "让我考虑一下。",
        options = listOf(
            "Biar saya pertimbangkan sebentar.",
            "Saya perkirakan besok hujan.",
            "Penilaianmu sangat akurat.",
            "Saya perkirakan dia akan tiba jam sepuluh."
        )
    ),

    Exercise(
        id = "u65_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini ide yang bagus!",
        targetHanzi = "这 是 好 主意！",
        targetPinyin = "Zhè shì hǎo zhǔyi!",
        wordChips = listOf("好:hǎo", "这:Zhè", "是:shì", "主意！:zhǔyi!"),
        correctAnswer = "这,是,好,主意！",
        illustrationRes = 0,
        audioToSpeak = "这是好主意！"
    ),

    Exercise(
        id = "u65_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biar saya pertimbangkan sebentar.",
        targetHanzi = "让 我 考虑 一下。",
        targetPinyin = "Ràng wǒ kǎolǜ yíxià.",
        wordChips = listOf("让:Ràng", "我:wǒ", "一下。:yíxià.", "考虑:kǎolǜ"),
        correctAnswer = "让,我,考虑,一下。",
        audioToSpeak = "让我考虑一下。"
    )
)

val bab65Stage2Part2Exercises = listOf(
    Exercise(
        id = "u65_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主意",
        targetPinyin = "zhǔyi",
        targetTranslation = "Ide / rencana",
        correctAnswer = "Ide / rencana",
        audioToSpeak = "主意",
        pictureOptions = listOf(
            PictureOption("u65_s2_p2_opt1_1", "Ide / rencana", "", R.drawable.art_target_goal, true),
            PictureOption("u65_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u65_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u65_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u65_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考虑",
        targetPinyin = "kǎolǜ",
        targetTranslation = "Mempertimbangkan",
        correctAnswer = "Mempertimbangkan",
        audioToSpeak = "考虑",
        pictureOptions = listOf(
            PictureOption("u65_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u65_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u65_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u65_s2_p2_opt2_1", "Mempertimbangkan", "", R.drawable.art_expr_hmm_think, true)
        )
    ),

    Exercise(
        id = "u65_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想法",
        targetPinyin = "xiǎngfǎ",
        targetTranslation = "Gagasan / pemikiran",
        correctAnswer = "Gagasan / pemikiran",
        audioToSpeak = "想法",
        pictureOptions = listOf(
            PictureOption("u65_s2_p2_q3_pc1_opt2", "Gagasan / pemikiran", "", R.drawable.art_food_noodles, true),
            PictureOption("u65_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u65_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u65_s2_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u65_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s2_p2_m3_1", "想法", "xiǎngfǎ", "Gagasan / pemikiran"),
            MatchPairItem("u65_s2_p2_m3_2", "主意", "zhǔyi", "Ide / rencana"),
            MatchPairItem("u65_s2_p2_m3_3", "考虑", "kǎolǜ", "Mempertimbangkan")
        )
    ),

    Exercise(
        id = "u65_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ide / rencana",
        sentenceWithBlank = "主意 (________)",
        targetHanzi = "主意",
        targetPinyin = "zhǔyi",
        correctAnswer = "zhuyi",
        keyboardKeys = listOf("z", "h", "u", "y", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "主意"
    ),

    Exercise(
        id = "u65_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempertimbangkan",
        sentenceWithBlank = "考虑 (________)",
        targetHanzi = "考虑",
        targetPinyin = "kǎolǜ",
        correctAnswer = "kaolu",
        keyboardKeys = listOf("k", "a", "o", "l", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "考虑"
    ),

    Exercise(
        id = "u65_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 这个 想法 非常 不错。",
        targetPinyin = "Nǐ de zhège xiǎngfǎ fēicháng búcuò.",
        targetTranslation = "Gagasanmu ini sangat bagus.",
        correctAnswer = "Gagasanmu ini sangat bagus.",
        audioToSpeak = "你的这个想法非常不错。",
        options = listOf(
            "Gagasanmu ini sangat bagus.",
            "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
            "Coba tebak ini apa?",
            "Saya perkirakan besok hujan."
        )
    ),

    Exercise(
        id = "u65_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 认真 考虑 我 的 建议。",
        targetPinyin = "Qǐng rènzhēn kǎolǜ wǒ de jiànyì.",
        targetTranslation = "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
        correctAnswer = "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
        illustrationRes = 0,
        audioToSpeak = "请认真考虑我的建议。",
        options = listOf(
            "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
            "Penilaianmu sangat akurat.",
            "Saya perkirakan dia akan tiba jam sepuluh.",
            "Sungai ini sangat dalam."
        )
    ),

    Exercise(
        id = "u65_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gagasanmu ini sangat bagus.",
        targetHanzi = "你 的 这个 想法 非常 不错。",
        targetPinyin = "Nǐ de zhège xiǎngfǎ fēicháng búcuò.",
        wordChips = listOf("的:de", "你:Nǐ", "想法:xiǎngfǎ", "不错。:búcuò.", "非常:fēicháng", "这个:zhège"),
        correctAnswer = "你,的,这个,想法,非常,不错。",
        illustrationRes = 0,
        audioToSpeak = "你的这个想法非常不错。"
    ),

    Exercise(
        id = "u65_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
        targetHanzi = "请 认真 考虑 我 的 建议。",
        targetPinyin = "Qǐng rènzhēn kǎolǜ wǒ de jiànyì.",
        wordChips = listOf("建议。:jiànyì.", "我:wǒ", "的:de", "考虑:kǎolǜ", "认真:rènzhēn", "请:Qǐng"),
        correctAnswer = "请,认真,考虑,我,的,建议。",
        audioToSpeak = "请认真考虑我的建议。"
    )
)
