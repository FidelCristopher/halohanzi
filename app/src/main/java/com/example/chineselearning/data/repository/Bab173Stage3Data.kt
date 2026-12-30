package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage3Part1Exercises = listOf(
    Exercise(
        id = "u173_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去剧场看戏。",
        targetPinyin = "Wǒmen qù jùchǎng kànxì.",
        targetTranslation = "Kita pergi ke teater menonton drama.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "看戏。:kànxì.", "剧场:jùchǎng", "我们:Wǒmen"),
        correctAnswer = "我们,去,剧场,看戏。",
        audioToSpeak = "我们去剧场看戏。"
    ),
    Exercise(
        id = "u173_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这出戏很好看。",
        targetPinyin = "Zhèchū xì hěn hǎokàn.",
        targetTranslation = "Pertunjukan drama ini sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好看。:hǎokàn.", "这出:Zhèchū", "很:hěn", "戏:xì"),
        correctAnswer = "这出,戏,很,好看。",
        audioToSpeak = "这出戏很好看。"
    ),
    Exercise(
        id = "u173_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去剧场看戏。",
        targetPinyin = "Wǒmen qù jùchǎng kànxì.",
        targetTranslation = "Kita pergi ke teater menonton drama.",
        sentenceWithBlank = "____ 去 剧场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "看戏。:kànxì.", "去:qù", "剧场:jùchǎng"),
        correctAnswer = "我们,看戏。",
        audioToSpeak = "我们去剧场看戏。"
    ),
    Exercise(
        id = "u173_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这出戏很好看。",
        targetPinyin = "Zhèchū xì hěn hǎokàn.",
        targetTranslation = "Pertunjukan drama ini sangat bagus.",
        sentenceWithBlank = "____ 戏 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这出:Zhèchū", "好看。:hǎokàn.", "很:hěn", "戏:xì"),
        correctAnswer = "这出,好看。",
        audioToSpeak = "这出戏很好看。"
    ),
    Exercise(
        id = "u173_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏剧",
        targetPinyin = "xìjù",
        targetTranslation = "Drama / teater",
        correctAnswer = "Drama / teater",
        audioToSpeak = "戏剧",
        pictureOptions = listOf(
            PictureOption("u173_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u173_s3_p1_opt1_1", "Drama / teater", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u173_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u173_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏",
        targetPinyin = "xì",
        targetTranslation = "Pertunjukan / drama",
        correctAnswer = "Pertunjukan / drama",
        audioToSpeak = "戏",
        pictureOptions = listOf(
            PictureOption("u173_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u173_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u173_s3_p1_opt2_1", "Pertunjukan / drama", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u173_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧场",
        targetPinyin = "jùchǎng",
        targetTranslation = "Gedung teater",
        correctAnswer = "Gedung teater",
        audioToSpeak = "剧场",
        pictureOptions = listOf(
            PictureOption("u173_s3_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u173_s3_p1_q3_pc1_opt1", "Gedung teater", "", R.drawable.art_art_actor, true),
            PictureOption("u173_s3_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s3_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u173_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s3_p1_m3_1", "戏剧", "xìjù", "Drama / teater"),
            MatchPairItem("u173_s3_p1_m3_2", "戏", "xì", "Pertunjukan / drama"),
            MatchPairItem("u173_s3_p1_m3_3", "剧场", "jùchǎng", "Gedung teater")
        )
    ),

    Exercise(
        id = "u173_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Drama / teater",
        sentenceWithBlank = "戏剧 (________)",
        targetHanzi = "戏剧",
        targetPinyin = "xìjù",
        correctAnswer = "xiju",
        keyboardKeys = listOf("x", "i", "j", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "戏剧"
    ),

    Exercise(
        id = "u173_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pertunjukan / drama",
        sentenceWithBlank = "戏 (________)",
        targetHanzi = "戏",
        targetPinyin = "xì",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "戏"
    ),

    Exercise(
        id = "u173_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 去 剧场 看戏。",
        targetPinyin = "Wǒmen qù jùchǎng kànxì.",
        targetTranslation = "Kita pergi ke teater menonton drama.",
        correctAnswer = "Kita pergi ke teater menonton drama.",
        audioToSpeak = "我们去剧场看戏。",
        options = listOf(
            "Kita pergi ke teater menonton drama.",
            "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
            "Pertunjukan drama ini sangat bagus.",
            "Dia sangat suka menonton drama Tiongkok."
        )
    ),

    Exercise(
        id = "u173_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这出 戏 很 好看。",
        targetPinyin = "Zhèchū xì hěn hǎokàn.",
        targetTranslation = "Pertunjukan drama ini sangat bagus.",
        correctAnswer = "Pertunjukan drama ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这出戏很好看。",
        options = listOf(
            "Pertunjukan drama ini sangat bagus.",
            "Kakak perempuan sedang belajar tarian.",
            "Kakak laki-laki suka berlatih bela diri.",
            "Dia menari dengan sangat bagus di atas panggung."
        )
    ),

    Exercise(
        id = "u173_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita pergi ke teater menonton drama.",
        targetHanzi = "我们 去 剧场 看戏。",
        targetPinyin = "Wǒmen qù jùchǎng kànxì.",
        wordChips = listOf("去:qù", "看戏。:kànxì.", "剧场:jùchǎng", "我们:Wǒmen"),
        correctAnswer = "我们,去,剧场,看戏。",
        illustrationRes = 0,
        audioToSpeak = "我们去剧场看戏。"
    ),

    Exercise(
        id = "u173_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertunjukan drama ini sangat bagus.",
        targetHanzi = "这出 戏 很 好看。",
        targetPinyin = "Zhèchū xì hěn hǎokàn.",
        wordChips = listOf("好看。:hǎokàn.", "这出:Zhèchū", "很:hěn", "戏:xì"),
        correctAnswer = "这出,戏,很,好看。",
        audioToSpeak = "这出戏很好看。"
    )
)

val bab173Stage3Part2Exercises = listOf(
    Exercise(
        id = "u173_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏",
        targetPinyin = "xì",
        targetTranslation = "Pertunjukan / drama",
        correctAnswer = "Pertunjukan / drama",
        audioToSpeak = "戏",
        pictureOptions = listOf(
            PictureOption("u173_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u173_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u173_s3_p2_opt1_1", "Pertunjukan / drama", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u173_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧场",
        targetPinyin = "jùchǎng",
        targetTranslation = "Gedung teater",
        correctAnswer = "Gedung teater",
        audioToSpeak = "剧场",
        pictureOptions = listOf(
            PictureOption("u173_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u173_s3_p2_opt2_1", "Gedung teater", "", R.drawable.art_art_actor, true),
            PictureOption("u173_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u173_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏剧",
        targetPinyin = "xìjù",
        targetTranslation = "Drama / teater",
        correctAnswer = "Drama / teater",
        audioToSpeak = "戏剧",
        pictureOptions = listOf(
            PictureOption("u173_s3_p2_q3_pc1_opt1", "Drama / teater", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u173_s3_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u173_s3_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u173_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s3_p2_m3_1", "戏剧", "xìjù", "Drama / teater"),
            MatchPairItem("u173_s3_p2_m3_2", "戏", "xì", "Pertunjukan / drama"),
            MatchPairItem("u173_s3_p2_m3_3", "剧场", "jùchǎng", "Gedung teater")
        )
    ),

    Exercise(
        id = "u173_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pertunjukan / drama",
        sentenceWithBlank = "戏 (________)",
        targetHanzi = "戏",
        targetPinyin = "xì",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "戏"
    ),

    Exercise(
        id = "u173_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gedung teater",
        sentenceWithBlank = "剧场 (________)",
        targetHanzi = "剧场",
        targetPinyin = "jùchǎng",
        correctAnswer = "juchang",
        keyboardKeys = listOf("j", "u", "c", "h", "a", "n", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "剧场"
    ),

    Exercise(
        id = "u173_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 非常 喜欢 看 中国 戏剧。",
        targetPinyin = "Tā fēicháng xǐhuan kàn Zhōngguó xìjù.",
        targetTranslation = "Dia sangat suka menonton drama Tiongkok.",
        correctAnswer = "Dia sangat suka menonton drama Tiongkok.",
        audioToSpeak = "她非常喜欢看中国戏剧。",
        options = listOf(
            "Dia sangat suka menonton drama Tiongkok.",
            "Kita pergi ke teater menonton drama.",
            "Pertunjukan drama ini sangat bagus.",
            "Malam ini gedung teater penuh terisi penonton."
        )
    ),

    Exercise(
        id = "u173_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今晚 剧场 里 坐 满 了人。",
        targetPinyin = "Jīnwǎn jùchǎng lǐ zuò mǎn lerén.",
        targetTranslation = "Malam ini gedung teater penuh terisi penonton.",
        correctAnswer = "Malam ini gedung teater penuh terisi penonton.",
        illustrationRes = 0,
        audioToSpeak = "今晚剧场里坐满了人。",
        options = listOf(
            "Malam ini gedung teater penuh terisi penonton.",
            "Kakak laki-laki suka berlatih bela diri.",
            "Dia menari dengan sangat bagus di atas panggung.",
            "Banyak orang asing menyukai seni bela diri Tiongkok."
        )
    ),

    Exercise(
        id = "u173_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat suka menonton drama Tiongkok.",
        targetHanzi = "她 非常 喜欢 看 中国 戏剧。",
        targetPinyin = "Tā fēicháng xǐhuan kàn Zhōngguó xìjù.",
        wordChips = listOf("喜欢:xǐhuan", "非常:fēicháng", "看:kàn", "中国:Zhōngguó", "她:Tā", "戏剧。:xìjù."),
        correctAnswer = "她,非常,喜欢,看,中国,戏剧。",
        illustrationRes = 0,
        audioToSpeak = "她非常喜欢看中国戏剧。"
    ),

    Exercise(
        id = "u173_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini gedung teater penuh terisi penonton.",
        targetHanzi = "今晚 剧场 里 坐 满 了人。",
        targetPinyin = "Jīnwǎn jùchǎng lǐ zuò mǎn lerén.",
        wordChips = listOf("剧场:jùchǎng", "今晚:Jīnwǎn", "了人。:lerén.", "里:lǐ", "满:mǎn", "坐:zuò"),
        correctAnswer = "今晚,剧场,里,坐,满,了人。",
        audioToSpeak = "今晚剧场里坐满了人。"
    )
)
