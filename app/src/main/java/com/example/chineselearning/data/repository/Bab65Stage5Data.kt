package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab65Stage5Part1Exercises = listOf(
    Exercise(
        id = "u65_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天真难忘！",
        targetPinyin = "Jīntiān zhēn nánwàng!",
        targetTranslation = "Hari ini sungguh tak terlupakan!",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("难忘！:nánwàng!", "真:zhēn", "今天:Jīntiān"),
        correctAnswer = "今天,真,难忘！",
        audioToSpeak = "今天真难忘！"
    ),
    Exercise(
        id = "u65_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是美好的回忆。",
        targetPinyin = "Zhè shì měihǎo de huíyì.",
        targetTranslation = "Ini adalah kenangan yang indah.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("美好:měihǎo", "的:de", "这:Zhè", "是:shì", "回忆。:huíyì."),
        correctAnswer = "这,是,美好,的,回忆。",
        audioToSpeak = "这是美好的回忆。"
    ),
    Exercise(
        id = "u65_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天真难忘！",
        targetPinyin = "Jīntiān zhēn nánwàng!",
        targetTranslation = "Hari ini sungguh tak terlupakan!",
        sentenceWithBlank = "____ 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "难忘！:nánwàng!", "真:zhēn", "美好:měihǎo"),
        correctAnswer = "今天,难忘！",
        audioToSpeak = "今天真难忘！"
    ),
    Exercise(
        id = "u65_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是美好的回忆。",
        targetPinyin = "Zhè shì měihǎo de huíyì.",
        targetTranslation = "Ini adalah kenangan yang indah.",
        sentenceWithBlank = "____ 是 美好 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "回忆。:huíyì.", "美好:měihǎo", "的:de"),
        correctAnswer = "这,回忆。",
        audioToSpeak = "这是美好的回忆。"
    ),
    Exercise(
        id = "u65_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回忆",
        targetPinyin = "huíyì",
        targetTranslation = "Kenangan / mengenang",
        correctAnswer = "Kenangan / mengenang",
        audioToSpeak = "回忆",
        pictureOptions = listOf(
            PictureOption("u65_s5_p1_opt1_1", "Kenangan / mengenang", "", R.drawable.art_med_healthy, true),
            PictureOption("u65_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u65_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u65_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u65_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难忘",
        targetPinyin = "nánwàng",
        targetTranslation = "Tak terlupakan",
        correctAnswer = "Tak terlupakan",
        audioToSpeak = "难忘",
        pictureOptions = listOf(
            PictureOption("u65_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u65_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u65_s5_p1_opt2_1", "Tak terlupakan", "", R.drawable.art_log_question, true),
            PictureOption("u65_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u65_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感受",
        targetPinyin = "gǎnshòu",
        targetTranslation = "Merasakan / perasaan",
        correctAnswer = "Merasakan / perasaan",
        audioToSpeak = "感受",
        pictureOptions = listOf(
            PictureOption("u65_s5_p1_q3_pc1_opt4", "Merasakan / perasaan", "", R.drawable.art_rel_care, true),
            PictureOption("u65_s5_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u65_s5_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u65_s5_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u65_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s5_p1_m3_1", "回忆", "huíyì", "Kenangan / mengenang"),
            MatchPairItem("u65_s5_p1_m3_2", "难忘", "nánwàng", "Tak terlupakan"),
            MatchPairItem("u65_s5_p1_m3_3", "感受", "gǎnshòu", "Merasakan / perasaan")
        )
    ),

    Exercise(
        id = "u65_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kenangan / mengenang",
        sentenceWithBlank = "回忆 (________)",
        targetHanzi = "回忆",
        targetPinyin = "huíyì",
        correctAnswer = "huiyi",
        keyboardKeys = listOf("h", "u", "i", "y", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "回忆"
    ),

    Exercise(
        id = "u65_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tak terlupakan",
        sentenceWithBlank = "难忘 (________)",
        targetHanzi = "难忘",
        targetPinyin = "nánwàng",
        correctAnswer = "nanwang",
        keyboardKeys = listOf("n", "a", "w", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "难忘"
    ),

    Exercise(
        id = "u65_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 真 难忘！",
        targetPinyin = "Jīntiān zhēn nánwàng!",
        targetTranslation = "Hari ini sungguh tak terlupakan!",
        correctAnswer = "Hari ini sungguh tak terlupakan!",
        audioToSpeak = "今天真难忘！",
        options = listOf(
            "Hari ini sungguh tak terlupakan!",
            "Saya perkirakan dia akan tiba jam sepuluh.",
            "Sungai ini sangat dalam.",
            "Saya tidak meragukanmu."
        )
    ),

    Exercise(
        id = "u65_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 美好 的 回忆。",
        targetPinyin = "Zhè shì měihǎo de huíyì.",
        targetTranslation = "Ini adalah kenangan yang indah.",
        correctAnswer = "Ini adalah kenangan yang indah.",
        illustrationRes = 0,
        audioToSpeak = "这是美好的回忆。",
        options = listOf(
            "Ini adalah kenangan yang indah.",
            "Ceritakan perasaanmu datang ke Tiongkok.",
            "Wisata kali itu sangat tak terlupakan bagi saya.",
            "Saya bangun jam enam pagi."
        )
    ),

    Exercise(
        id = "u65_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini sungguh tak terlupakan!",
        targetHanzi = "今天 真 难忘！",
        targetPinyin = "Jīntiān zhēn nánwàng!",
        wordChips = listOf("难忘！:nánwàng!", "真:zhēn", "今天:Jīntiān"),
        correctAnswer = "今天,真,难忘！",
        illustrationRes = 0,
        audioToSpeak = "今天真难忘！"
    ),

    Exercise(
        id = "u65_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah kenangan yang indah.",
        targetHanzi = "这 是 美好 的 回忆。",
        targetPinyin = "Zhè shì měihǎo de huíyì.",
        wordChips = listOf("美好:měihǎo", "的:de", "这:Zhè", "是:shì", "回忆。:huíyì."),
        correctAnswer = "这,是,美好,的,回忆。",
        audioToSpeak = "这是美好的回忆。"
    )
)

val bab65Stage5Part2Exercises = listOf(
    Exercise(
        id = "u65_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难忘",
        targetPinyin = "nánwàng",
        targetTranslation = "Tak terlupakan",
        correctAnswer = "Tak terlupakan",
        audioToSpeak = "难忘",
        pictureOptions = listOf(
            PictureOption("u65_s5_p2_opt1_1", "Tak terlupakan", "", R.drawable.art_log_question, true),
            PictureOption("u65_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u65_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u65_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u65_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感受",
        targetPinyin = "gǎnshòu",
        targetTranslation = "Merasakan / perasaan",
        correctAnswer = "Merasakan / perasaan",
        audioToSpeak = "感受",
        pictureOptions = listOf(
            PictureOption("u65_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u65_s5_p2_opt2_1", "Merasakan / perasaan", "", R.drawable.art_rel_care, true),
            PictureOption("u65_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u65_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u65_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回忆",
        targetPinyin = "huíyì",
        targetTranslation = "Kenangan / mengenang",
        correctAnswer = "Kenangan / mengenang",
        audioToSpeak = "回忆",
        pictureOptions = listOf(
            PictureOption("u65_s5_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u65_s5_p2_q3_pc1_opt3", "Kenangan / mengenang", "", R.drawable.art_med_healthy, true),
            PictureOption("u65_s5_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u65_s5_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u65_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s5_p2_m3_1", "回忆", "huíyì", "Kenangan / mengenang"),
            MatchPairItem("u65_s5_p2_m3_2", "难忘", "nánwàng", "Tak terlupakan"),
            MatchPairItem("u65_s5_p2_m3_3", "感受", "gǎnshòu", "Merasakan / perasaan")
        )
    ),

    Exercise(
        id = "u65_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tak terlupakan",
        sentenceWithBlank = "难忘 (________)",
        targetHanzi = "难忘",
        targetPinyin = "nánwàng",
        correctAnswer = "nanwang",
        keyboardKeys = listOf("n", "a", "w", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "难忘"
    ),

    Exercise(
        id = "u65_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merasakan / perasaan",
        sentenceWithBlank = "感受 (________)",
        targetHanzi = "感受",
        targetPinyin = "gǎnshòu",
        correctAnswer = "ganshou",
        keyboardKeys = listOf("g", "a", "n", "s", "h", "o", "u", "e", "i", "t", "l", "m"),
        audioToSpeak = "感受"
    ),

    Exercise(
        id = "u65_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "说说 你 来 中国 的 感受。",
        targetPinyin = "Shuōshuo nǐ lái Zhōngguó de gǎnshòu.",
        targetTranslation = "Ceritakan perasaanmu datang ke Tiongkok.",
        correctAnswer = "Ceritakan perasaanmu datang ke Tiongkok.",
        audioToSpeak = "说说你来中国的感受。",
        options = listOf(
            "Ceritakan perasaanmu datang ke Tiongkok.",
            "Sungai ini sangat dalam.",
            "Saya tidak meragukanmu.",
            "Kamu tahu alasan dia terlambat?"
        )
    ),

    Exercise(
        id = "u65_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那次 旅游 让 我 非常 难忘。",
        targetPinyin = "Nàcì lǚyóu ràng wǒ fēicháng nánwàng.",
        targetTranslation = "Wisata kali itu sangat tak terlupakan bagi saya.",
        correctAnswer = "Wisata kali itu sangat tak terlupakan bagi saya.",
        illustrationRes = 0,
        audioToSpeak = "那次旅游让我非常难忘。",
        options = listOf(
            "Wisata kali itu sangat tak terlupakan bagi saya.",
            "Ceritakan perasaanmu datang ke Tiongkok.",
            "Saya bangun jam enam pagi.",
            "Terima kasih sudah mengingatkan saya."
        )
    ),

    Exercise(
        id = "u65_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ceritakan perasaanmu datang ke Tiongkok.",
        targetHanzi = "说说 你 来 中国 的 感受。",
        targetPinyin = "Shuōshuo nǐ lái Zhōngguó de gǎnshòu.",
        wordChips = listOf("你:nǐ", "感受。:gǎnshòu.", "来:lái", "中国:Zhōngguó", "说说:Shuōshuo", "的:de"),
        correctAnswer = "说说,你,来,中国,的,感受。",
        illustrationRes = 0,
        audioToSpeak = "说说你来中国的感受。"
    ),

    Exercise(
        id = "u65_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wisata kali itu sangat tak terlupakan bagi saya.",
        targetHanzi = "那次 旅游 让 我 非常 难忘。",
        targetPinyin = "Nàcì lǚyóu ràng wǒ fēicháng nánwàng.",
        wordChips = listOf("非常:fēicháng", "让:ràng", "旅游:lǚyóu", "我:wǒ", "难忘。:nánwàng.", "那次:Nàcì"),
        correctAnswer = "那次,旅游,让,我,非常,难忘。",
        audioToSpeak = "那次旅游让我非常难忘。"
    )
)
