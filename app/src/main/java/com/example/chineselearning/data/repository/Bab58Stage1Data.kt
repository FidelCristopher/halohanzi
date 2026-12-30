package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage1Part1Exercises = listOf(
    Exercise(
        id = "u58_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我今天心情很好。",
        targetPinyin = "Wǒ jīntiān xīnqíng hěn hǎo.",
        targetTranslation = "Suasana hati saya hari ini sangat baik.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("心情:xīnqíng", "很:hěn", "今天:jīntiān", "我:Wǒ", "好。:hǎo."),
        correctAnswer = "我,今天,心情,很,好。",
        audioToSpeak = "我今天心情很好。"
    ),
    Exercise(
        id = "u58_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你感觉怎么样？",
        targetPinyin = "Nǐ gǎnjué zěnmeyàng?",
        targetTranslation = "Bagaimana perasaanmu?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:Nǐ", "感觉:gǎnjué", "怎么样？:zěnmeyàng?"),
        correctAnswer = "你,感觉,怎么样？",
        audioToSpeak = "你感觉怎么样？"
    ),
    Exercise(
        id = "u58_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我今天心情很好。",
        targetPinyin = "Wǒ jīntiān xīnqíng hěn hǎo.",
        targetTranslation = "Suasana hati saya hari ini sangat baik.",
        sentenceWithBlank = "____ 今天 心情 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "好。:hǎo.", "心情:xīnqíng", "很:hěn"),
        correctAnswer = "我,好。",
        audioToSpeak = "我今天心情很好。"
    ),
    Exercise(
        id = "u58_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你感觉怎么样？",
        targetPinyin = "Nǐ gǎnjué zěnmeyàng?",
        targetTranslation = "Bagaimana perasaanmu?",
        sentenceWithBlank = "____ 感觉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "怎么样？:zěnmeyàng?", "感觉:gǎnjué", "心情:xīnqíng"),
        correctAnswer = "你,怎么样？",
        audioToSpeak = "你感觉怎么样？"
    ),
    Exercise(
        id = "u58_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感觉",
        targetPinyin = "gǎnjué",
        targetTranslation = "Perasaan / merasa",
        correctAnswer = "Perasaan / merasa",
        audioToSpeak = "感觉",
        pictureOptions = listOf(
            PictureOption("u58_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u58_s1_p1_opt1_1", "Perasaan / merasa", "", R.drawable.art_rel_care, true),
            PictureOption("u58_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u58_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感情",
        targetPinyin = "gǎnqíng",
        targetTranslation = "Ikatan perasaan",
        correctAnswer = "Ikatan perasaan",
        audioToSpeak = "感情",
        pictureOptions = listOf(
            PictureOption("u58_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u58_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u58_s1_p1_opt2_1", "Ikatan perasaan", "", R.drawable.art_rel_care, true),
            PictureOption("u58_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u58_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心情",
        targetPinyin = "xīnqíng",
        targetTranslation = "Suasana hati",
        correctAnswer = "Suasana hati",
        audioToSpeak = "心情",
        pictureOptions = listOf(
            PictureOption("u58_s1_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u58_s1_p1_q3_pc1_opt3", "Suasana hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u58_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u58_s1_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u58_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s1_p1_m3_1", "感觉", "gǎnjué", "Perasaan / merasa"),
            MatchPairItem("u58_s1_p1_m3_2", "感情", "gǎnqíng", "Ikatan perasaan"),
            MatchPairItem("u58_s1_p1_m3_3", "心情", "xīnqíng", "Suasana hati")
        )
    ),

    Exercise(
        id = "u58_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perasaan / merasa",
        sentenceWithBlank = "感觉 (________)",
        targetHanzi = "感觉",
        targetPinyin = "gǎnjué",
        correctAnswer = "ganjue",
        keyboardKeys = listOf("g", "a", "n", "j", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "感觉"
    ),

    Exercise(
        id = "u58_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ikatan perasaan",
        sentenceWithBlank = "感情 (________)",
        targetHanzi = "感情",
        targetPinyin = "gǎnqíng",
        correctAnswer = "ganqing",
        keyboardKeys = listOf("g", "a", "n", "q", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感情"
    ),

    Exercise(
        id = "u58_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 今天 心情 很 好。",
        targetPinyin = "Wǒ jīntiān xīnqíng hěn hǎo.",
        targetTranslation = "Suasana hati saya hari ini sangat baik.",
        correctAnswer = "Suasana hati saya hari ini sangat baik.",
        audioToSpeak = "我今天心情很好。",
        options = listOf(
            "Suasana hati saya hari ini sangat baik.",
            "Dia sangat bersemangat hari ini.",
            "Hati saya sangat terharu.",
            "Dia mendapat nilai bagus, sangat puas diri."
        )
    ),

    Exercise(
        id = "u58_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 感觉 怎么样？",
        targetPinyin = "Nǐ gǎnjué zěnmeyàng?",
        targetTranslation = "Bagaimana perasaanmu?",
        correctAnswer = "Bagaimana perasaanmu?",
        illustrationRes = 0,
        audioToSpeak = "你感觉怎么样？",
        options = listOf(
            "Bagaimana perasaanmu?",
            "Dia mendapat nilai bagus, sangat puas diri.",
            "Melihat teman lama, saya sangat terharu.",
            "Saya sangat mengagumimu."
        )
    ),

    Exercise(
        id = "u58_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suasana hati saya hari ini sangat baik.",
        targetHanzi = "我 今天 心情 很 好。",
        targetPinyin = "Wǒ jīntiān xīnqíng hěn hǎo.",
        wordChips = listOf("心情:xīnqíng", "很:hěn", "今天:jīntiān", "我:Wǒ", "好。:hǎo."),
        correctAnswer = "我,今天,心情,很,好。",
        illustrationRes = 0,
        audioToSpeak = "我今天心情很好。"
    ),

    Exercise(
        id = "u58_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimana perasaanmu?",
        targetHanzi = "你 感觉 怎么样？",
        targetPinyin = "Nǐ gǎnjué zěnmeyàng?",
        wordChips = listOf("你:Nǐ", "感觉:gǎnjué", "怎么样？:zěnmeyàng?"),
        correctAnswer = "你,感觉,怎么样？",
        audioToSpeak = "你感觉怎么样？"
    )
)

val bab58Stage1Part2Exercises = listOf(
    Exercise(
        id = "u58_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感情",
        targetPinyin = "gǎnqíng",
        targetTranslation = "Ikatan perasaan",
        correctAnswer = "Ikatan perasaan",
        audioToSpeak = "感情",
        pictureOptions = listOf(
            PictureOption("u58_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u58_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u58_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u58_s1_p2_opt1_1", "Ikatan perasaan", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u58_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心情",
        targetPinyin = "xīnqíng",
        targetTranslation = "Suasana hati",
        correctAnswer = "Suasana hati",
        audioToSpeak = "心情",
        pictureOptions = listOf(
            PictureOption("u58_s1_p2_opt2_1", "Suasana hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u58_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u58_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u58_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u58_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感觉",
        targetPinyin = "gǎnjué",
        targetTranslation = "Perasaan / merasa",
        correctAnswer = "Perasaan / merasa",
        audioToSpeak = "感觉",
        pictureOptions = listOf(
            PictureOption("u58_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u58_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u58_s1_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s1_p2_q3_pc1_opt3", "Perasaan / merasa", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u58_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s1_p2_m3_1", "感觉", "gǎnjué", "Perasaan / merasa"),
            MatchPairItem("u58_s1_p2_m3_2", "感情", "gǎnqíng", "Ikatan perasaan"),
            MatchPairItem("u58_s1_p2_m3_3", "心情", "xīnqíng", "Suasana hati")
        )
    ),

    Exercise(
        id = "u58_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ikatan perasaan",
        sentenceWithBlank = "感情 (________)",
        targetHanzi = "感情",
        targetPinyin = "gǎnqíng",
        correctAnswer = "ganqing",
        keyboardKeys = listOf("g", "a", "n", "q", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感情"
    ),

    Exercise(
        id = "u58_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suasana hati",
        sentenceWithBlank = "心情 (________)",
        targetHanzi = "心情",
        targetPinyin = "xīnqíng",
        correctAnswer = "xinqing",
        keyboardKeys = listOf("x", "i", "n", "q", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "心情"
    ),

    Exercise(
        id = "u58_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 两 人 感情 很 好。",
        targetPinyin = "Tāmen liǎng rén gǎnqíng hěn hǎo.",
        targetTranslation = "Ikatan perasaan mereka berdua sangat baik.",
        correctAnswer = "Ikatan perasaan mereka berdua sangat baik.",
        audioToSpeak = "他们两人感情很好。",
        options = listOf(
            "Ikatan perasaan mereka berdua sangat baik.",
            "Hati saya sangat terharu.",
            "Dia mendapat nilai bagus, sangat puas diri.",
            "Melihat teman lama, saya sangat terharu."
        )
    ),

    Exercise(
        id = "u58_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听 音乐 让 我 心情 好。",
        targetPinyin = "Tīng yīnyuè ràng wǒ xīnqíng hǎo.",
        targetTranslation = "Mendengarkan musik membuat suasana hati saya baik.",
        correctAnswer = "Mendengarkan musik membuat suasana hati saya baik.",
        illustrationRes = 0,
        audioToSpeak = "听音乐让我心情好。",
        options = listOf(
            "Mendengarkan musik membuat suasana hati saya baik.",
            "Melihat teman lama, saya sangat terharu.",
            "Saya sangat mengagumimu.",
            "Jangan terlalu sombong."
        )
    ),

    Exercise(
        id = "u58_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ikatan perasaan mereka berdua sangat baik.",
        targetHanzi = "他们 两 人 感情 很 好。",
        targetPinyin = "Tāmen liǎng rén gǎnqíng hěn hǎo.",
        wordChips = listOf("他们:Tāmen", "感情:gǎnqíng", "好。:hǎo.", "人:rén", "两:liǎng", "很:hěn"),
        correctAnswer = "他们,两,人,感情,很,好。",
        illustrationRes = 0,
        audioToSpeak = "他们两人感情很好。"
    ),

    Exercise(
        id = "u58_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengarkan musik membuat suasana hati saya baik.",
        targetHanzi = "听 音乐 让 我 心情 好。",
        targetPinyin = "Tīng yīnyuè ràng wǒ xīnqíng hǎo.",
        wordChips = listOf("让:ràng", "好。:hǎo.", "我:wǒ", "听:Tīng", "音乐:yīnyuè", "心情:xīnqíng"),
        correctAnswer = "听,音乐,让,我,心情,好。",
        audioToSpeak = "听音乐让我心情好。"
    )
)
