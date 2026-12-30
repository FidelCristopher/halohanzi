package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage2Part1Exercises = listOf(
    Exercise(
        id = "u173_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢读诗。",
        targetPinyin = "Wǒ xǐhuan dú shī.",
        targetTranslation = "Saya suka membaca puisi.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("诗。:shī.", "喜欢:xǐhuan", "我:Wǒ", "读:dú"),
        correctAnswer = "我,喜欢,读,诗。",
        audioToSpeak = "我喜欢读诗。"
    ),
    Exercise(
        id = "u173_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他在学文学。",
        targetPinyin = "Tā zài xué wénxué.",
        targetTranslation = "Dia sedang belajar sastra.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "文学。:wénxué.", "学:xué", "他:Tā"),
        correctAnswer = "他,在,学,文学。",
        audioToSpeak = "他在学文学。"
    ),
    Exercise(
        id = "u173_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢读诗。",
        targetPinyin = "Wǒ xǐhuan dú shī.",
        targetTranslation = "Saya suka membaca puisi.",
        sentenceWithBlank = "____ 喜欢 读 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "诗。:shī.", "喜欢:xǐhuan", "读:dú"),
        correctAnswer = "我,诗。",
        audioToSpeak = "我喜欢读诗。"
    ),
    Exercise(
        id = "u173_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他在学文学。",
        targetPinyin = "Tā zài xué wénxué.",
        targetTranslation = "Dia sedang belajar sastra.",
        sentenceWithBlank = "____ 在 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "文学。:wénxué.", "在:zài", "学:xué"),
        correctAnswer = "他,文学。",
        audioToSpeak = "他在学文学。"
    ),
    Exercise(
        id = "u173_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文学",
        targetPinyin = "wénxué",
        targetTranslation = "Sastra",
        correctAnswer = "Sastra",
        audioToSpeak = "文学",
        pictureOptions = listOf(
            PictureOption("u173_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u173_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u173_s2_p1_opt1_1", "Sastra", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u173_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u173_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗",
        targetPinyin = "shī",
        targetTranslation = "Puisi",
        correctAnswer = "Puisi",
        audioToSpeak = "诗",
        pictureOptions = listOf(
            PictureOption("u173_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u173_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u173_s2_p1_opt2_1", "Puisi", "", R.drawable.art_pos_in, true),
            PictureOption("u173_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u173_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s2_p1_m3_1", "文学", "wénxué", "Sastra"),
            MatchPairItem("u173_s2_p1_m3_2", "诗", "shī", "Puisi")
        )
    ),

    Exercise(
        id = "u173_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sastra",
        sentenceWithBlank = "文学 (________)",
        targetHanzi = "文学",
        targetPinyin = "wénxué",
        correctAnswer = "wenxue",
        keyboardKeys = listOf("w", "e", "n", "x", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "文学"
    ),

    Exercise(
        id = "u173_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Puisi",
        sentenceWithBlank = "诗 (________)",
        targetHanzi = "诗",
        targetPinyin = "shī",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "诗"
    ),

    Exercise(
        id = "u173_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 读 诗。",
        targetPinyin = "Wǒ xǐhuan dú shī.",
        targetTranslation = "Saya suka membaca puisi.",
        correctAnswer = "Saya suka membaca puisi.",
        audioToSpeak = "我喜欢读诗。",
        options = listOf(
            "Saya suka membaca puisi.",
            "Saya sudah hafal puisi kuno ini.",
            "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
            "Kita pergi ke teater menonton drama."
        )
    ),

    Exercise(
        id = "u173_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 在 学 文学。",
        targetPinyin = "Tā zài xué wénxué.",
        targetTranslation = "Dia sedang belajar sastra.",
        correctAnswer = "Dia sedang belajar sastra.",
        illustrationRes = 0,
        audioToSpeak = "他在学文学。",
        options = listOf(
            "Dia sedang belajar sastra.",
            "Pertunjukan drama ini sangat bagus.",
            "Dia sangat suka menonton drama Tiongkok.",
            "Malam ini gedung teater penuh terisi penonton."
        )
    ),

    Exercise(
        id = "u173_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka membaca puisi.",
        targetHanzi = "我 喜欢 读 诗。",
        targetPinyin = "Wǒ xǐhuan dú shī.",
        wordChips = listOf("诗。:shī.", "喜欢:xǐhuan", "我:Wǒ", "读:dú"),
        correctAnswer = "我,喜欢,读,诗。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢读诗。"
    ),

    Exercise(
        id = "u173_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang belajar sastra.",
        targetHanzi = "他 在 学 文学。",
        targetPinyin = "Tā zài xué wénxué.",
        wordChips = listOf("在:zài", "文学。:wénxué.", "学:xué", "他:Tā"),
        correctAnswer = "他,在,学,文学。",
        audioToSpeak = "他在学文学。"
    )
)

val bab173Stage2Part2Exercises = listOf(
    Exercise(
        id = "u173_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗",
        targetPinyin = "shī",
        targetTranslation = "Puisi",
        correctAnswer = "Puisi",
        audioToSpeak = "诗",
        pictureOptions = listOf(
            PictureOption("u173_s2_p2_opt1_1", "Puisi", "", R.drawable.art_pos_in, true),
            PictureOption("u173_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u173_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u173_s2_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文学",
        targetPinyin = "wénxué",
        targetTranslation = "Sastra",
        correctAnswer = "Sastra",
        audioToSpeak = "文学",
        pictureOptions = listOf(
            PictureOption("u173_s2_p2_q2_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u173_s2_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u173_s2_p2_q2_pc1_opt4", "Sastra", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u173_s2_p2_q2_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u173_s2_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s2_p2_m2_1", "文学", "wénxué", "Sastra"),
            MatchPairItem("u173_s2_p2_m2_2", "诗", "shī", "Puisi")
        )
    ),

    Exercise(
        id = "u173_s2_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Puisi",
        sentenceWithBlank = "诗 (________)",
        targetHanzi = "诗",
        targetPinyin = "shī",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "诗"
    ),

    Exercise(
        id = "u173_s2_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这首 古诗 我 会 背 了。",
        targetPinyin = "Zhèshǒu gǔshī wǒ huì bèi le.",
        targetTranslation = "Saya sudah hafal puisi kuno ini.",
        correctAnswer = "Saya sudah hafal puisi kuno ini.",
        audioToSpeak = "这首古诗我会背了。",
        options = listOf(
            "Saya sudah hafal puisi kuno ini.",
            "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
            "Kita pergi ke teater menonton drama.",
            "Pertunjukan drama ini sangat bagus."
        )
    ),

    Exercise(
        id = "u173_s2_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 对 中国 文学 很 感兴趣。",
        targetPinyin = "Jiějie duì Zhōngguó wénxué hěn gǎnxìngqù.",
        targetTranslation = "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
        correctAnswer = "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "姐姐对中国文学很感兴趣。",
        options = listOf(
            "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
            "Dia sangat suka menonton drama Tiongkok.",
            "Malam ini gedung teater penuh terisi penonton.",
            "Kakak perempuan sedang belajar tarian."
        )
    ),

    Exercise(
        id = "u173_s2_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah hafal puisi kuno ini.",
        targetHanzi = "这首 古诗 我 会 背 了。",
        targetPinyin = "Zhèshǒu gǔshī wǒ huì bèi le.",
        wordChips = listOf("这首:Zhèshǒu", "背:bèi", "古诗:gǔshī", "会:huì", "我:wǒ", "了。:le."),
        correctAnswer = "这首,古诗,我,会,背,了。",
        illustrationRes = 0,
        audioToSpeak = "这首古诗我会背了。"
    ),

    Exercise(
        id = "u173_s2_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
        targetHanzi = "姐姐 对 中国 文学 很 感兴趣。",
        targetPinyin = "Jiějie duì Zhōngguó wénxué hěn gǎnxìngqù.",
        wordChips = listOf("姐姐:Jiějie", "很:hěn", "感兴趣。:gǎnxìngqù.", "中国:Zhōngguó", "对:duì", "文学:wénxué"),
        correctAnswer = "姐姐,对,中国,文学,很,感兴趣。",
        audioToSpeak = "姐姐对中国文学很感兴趣。"
    )
)
