package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab113Stage3Part1Exercises = listOf(
    Exercise(
        id = "u113_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们信任彼此。",
        targetPinyin = "Wǒmen xìnrèn bǐcǐ.",
        targetTranslation = "Kami saling mempercayai satu sama lain.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("彼此。:bǐcǐ.", "信任:xìnrèn", "我们:Wǒmen"),
        correctAnswer = "我们,信任,彼此。",
        audioToSpeak = "我们信任彼此。"
    ),
    Exercise(
        id = "u113_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家要遵守规则。",
        targetPinyin = "Dàjiā yào zūnshǒu guīzé.",
        targetTranslation = "Semua orang harus mematuhi aturan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("规则。:guīzé.", "大家:Dàjiā", "要:yào", "遵守:zūnshǒu"),
        correctAnswer = "大家,要,遵守,规则。",
        audioToSpeak = "大家要遵守规则。"
    ),
    Exercise(
        id = "u113_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们信任彼此。",
        targetPinyin = "Wǒmen xìnrèn bǐcǐ.",
        targetTranslation = "Kami saling mempercayai satu sama lain.",
        sentenceWithBlank = "____ 信任 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "彼此。:bǐcǐ.", "信任:xìnrèn", "规则。:guīzé."),
        correctAnswer = "我们,彼此。",
        audioToSpeak = "我们信任彼此。"
    ),
    Exercise(
        id = "u113_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家要遵守规则。",
        targetPinyin = "Dàjiā yào zūnshǒu guīzé.",
        targetTranslation = "Semua orang harus mematuhi aturan.",
        sentenceWithBlank = "____ 要 遵守 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "规则。:guīzé.", "要:yào", "遵守:zūnshǒu"),
        correctAnswer = "大家,规则。",
        audioToSpeak = "大家要遵守规则。"
    ),
    Exercise(
        id = "u113_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彼此",
        targetPinyin = "bǐcǐ",
        targetTranslation = "Satu sama lain",
        correctAnswer = "Satu sama lain",
        audioToSpeak = "彼此",
        pictureOptions = listOf(
            PictureOption("u113_s3_p1_opt1_1", "Satu sama lain", "", R.drawable.art_digi_internet, true),
            PictureOption("u113_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u113_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u113_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u113_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遵守",
        targetPinyin = "zūnshǒu",
        targetTranslation = "Mematuhi",
        correctAnswer = "Mematuhi",
        audioToSpeak = "遵守",
        pictureOptions = listOf(
            PictureOption("u113_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u113_s3_p1_opt2_1", "Mematuhi", "", R.drawable.art_cal_today, true),
            PictureOption("u113_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u113_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u113_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s3_p1_m3_1", "彼此", "bǐcǐ", "Satu sama lain"),
            MatchPairItem("u113_s3_p1_m3_2", "遵守", "zūnshǒu", "Mematuhi")
        )
    ),

    Exercise(
        id = "u113_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satu sama lain",
        sentenceWithBlank = "彼此 (________)",
        targetHanzi = "彼此",
        targetPinyin = "bǐcǐ",
        correctAnswer = "bici",
        keyboardKeys = listOf("b", "i", "c", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "彼此"
    ),

    Exercise(
        id = "u113_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mematuhi",
        sentenceWithBlank = "遵守 (________)",
        targetHanzi = "遵守",
        targetPinyin = "zūnshǒu",
        correctAnswer = "zunshou",
        keyboardKeys = listOf("z", "u", "n", "s", "h", "o", "a", "e", "i", "g", "t", "l"),
        audioToSpeak = "遵守"
    ),

    Exercise(
        id = "u113_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 信任 彼此。",
        targetPinyin = "Wǒmen xìnrèn bǐcǐ.",
        targetTranslation = "Kami saling mempercayai satu sama lain.",
        correctAnswer = "Kami saling mempercayai satu sama lain.",
        audioToSpeak = "我们信任彼此。",
        options = listOf(
            "Kami saling mempercayai satu sama lain.",
            "Saat ada konflik mari kita bicara baik-baik.",
            "Semua orang harus mematuhi aturan.",
            "Teman baik seharusnya saling memahami satu sama lain."
        )
    ),

    Exercise(
        id = "u113_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 要 遵守 规则。",
        targetPinyin = "Dàjiā yào zūnshǒu guīzé.",
        targetTranslation = "Semua orang harus mematuhi aturan.",
        correctAnswer = "Semua orang harus mematuhi aturan.",
        illustrationRes = 0,
        audioToSpeak = "大家要遵守规则。",
        options = listOf(
            "Semua orang harus mematuhi aturan.",
            "Ini adalah urusan besar.",
            "Kamu salah mengerti.",
            "Kami berusaha meraih nilai lebih baik lain kali."
        )
    ),

    Exercise(
        id = "u113_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami saling mempercayai satu sama lain.",
        targetHanzi = "我们 信任 彼此。",
        targetPinyin = "Wǒmen xìnrèn bǐcǐ.",
        wordChips = listOf("彼此。:bǐcǐ.", "信任:xìnrèn", "我们:Wǒmen"),
        correctAnswer = "我们,信任,彼此。",
        illustrationRes = 0,
        audioToSpeak = "我们信任彼此。"
    ),

    Exercise(
        id = "u113_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang harus mematuhi aturan.",
        targetHanzi = "大家 要 遵守 规则。",
        targetPinyin = "Dàjiā yào zūnshǒu guīzé.",
        wordChips = listOf("规则。:guīzé.", "大家:Dàjiā", "要:yào", "遵守:zūnshǒu"),
        correctAnswer = "大家,要,遵守,规则。",
        audioToSpeak = "大家要遵守规则。"
    )
)

val bab113Stage3Part2Exercises = listOf(
    Exercise(
        id = "u113_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遵守",
        targetPinyin = "zūnshǒu",
        targetTranslation = "Mematuhi",
        correctAnswer = "Mematuhi",
        audioToSpeak = "遵守",
        pictureOptions = listOf(
            PictureOption("u113_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u113_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u113_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u113_s3_p2_opt1_1", "Mematuhi", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u113_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彼此",
        targetPinyin = "bǐcǐ",
        targetTranslation = "Satu sama lain",
        correctAnswer = "Satu sama lain",
        audioToSpeak = "彼此",
        pictureOptions = listOf(
            PictureOption("u113_s3_p2_q2_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u113_s3_p2_q2_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u113_s3_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u113_s3_p2_q2_pc1_opt3", "Satu sama lain", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u113_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s3_p2_m2_1", "彼此", "bǐcǐ", "Satu sama lain"),
            MatchPairItem("u113_s3_p2_m2_2", "遵守", "zūnshǒu", "Mematuhi")
        )
    ),

    Exercise(
        id = "u113_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mematuhi",
        sentenceWithBlank = "遵守 (________)",
        targetHanzi = "遵守",
        targetPinyin = "zūnshǒu",
        correctAnswer = "zunshou",
        keyboardKeys = listOf("z", "u", "n", "s", "h", "o", "a", "e", "i", "g", "t", "l"),
        audioToSpeak = "遵守"
    ),

    Exercise(
        id = "u113_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好 朋友 应该 互相 理解 彼此。",
        targetPinyin = "Hǎo péngyou yīnggāi hùxiāng lǐjiě bǐcǐ.",
        targetTranslation = "Teman baik seharusnya saling memahami satu sama lain.",
        correctAnswer = "Teman baik seharusnya saling memahami satu sama lain.",
        audioToSpeak = "好朋友应该互相理解彼此。",
        options = listOf(
            "Teman baik seharusnya saling memahami satu sama lain.",
            "Kami saling mempercayai satu sama lain.",
            "Semua orang harus mematuhi aturan.",
            "Setiap orang harus mematuhi aturan lalu lintas."
        )
    ),

    Exercise(
        id = "u113_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个人 都 要 遵守 交通 规则。",
        targetPinyin = "Měigèrén dōu yào zūnshǒu jiāotōng guīzé.",
        targetTranslation = "Setiap orang harus mematuhi aturan lalu lintas.",
        correctAnswer = "Setiap orang harus mematuhi aturan lalu lintas.",
        illustrationRes = 0,
        audioToSpeak = "每个人都要遵守交通规则。",
        options = listOf(
            "Setiap orang harus mematuhi aturan lalu lintas.",
            "Kamu salah mengerti.",
            "Kami berusaha meraih nilai lebih baik lain kali.",
            "Sekolah akan mengadakan acara malam akhir pekan ini."
        )
    ),

    Exercise(
        id = "u113_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman baik seharusnya saling memahami satu sama lain.",
        targetHanzi = "好 朋友 应该 互相 理解 彼此。",
        targetPinyin = "Hǎo péngyou yīnggāi hùxiāng lǐjiě bǐcǐ.",
        wordChips = listOf("朋友:péngyou", "好:Hǎo", "理解:lǐjiě", "互相:hùxiāng", "应该:yīnggāi", "彼此。:bǐcǐ."),
        correctAnswer = "好,朋友,应该,互相,理解,彼此。",
        illustrationRes = 0,
        audioToSpeak = "好朋友应该互相理解彼此。"
    ),

    Exercise(
        id = "u113_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang harus mematuhi aturan lalu lintas.",
        targetHanzi = "每个人 都 要 遵守 交通 规则。",
        targetPinyin = "Měigèrén dōu yào zūnshǒu jiāotōng guīzé.",
        wordChips = listOf("交通:jiāotōng", "规则。:guīzé.", "要:yào", "每个人:Měigèrén", "都:dōu", "遵守:zūnshǒu"),
        correctAnswer = "每个人,都,要,遵守,交通,规则。",
        audioToSpeak = "每个人都要遵守交通规则。"
    )
)
