package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 6: Tetangga, Teman Online & Sekamar
 * Kosakata: 邻居 (línjū), 网友 (wǎngyǒu), 室友 (shìyǒu)
 */

val bab2Stage6Part1Exercises = listOf(
    Exercise(
        id = "u2_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们邻居很热情",
        targetPinyin = "Wǒmen línjū hěn rèqíng",
        targetTranslation = "Tetangga kami sangat ramah.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("邻居:línjū", "很:hěn", "热情:rèqíng", "我们:Wǒmen"),
        correctAnswer = "我们,邻居,很,热情",
        audioToSpeak = "我们邻居很热情。"
    ),
    Exercise(
        id = "u2_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我室友是中国人",
        targetPinyin = "Wǒ shìyǒu shì Zhōngguórén",
        targetTranslation = "Teman sekamar saya orang Tiongkok.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "室友:shìyǒu", "中国人:Zhōngguórén", "我:Wǒ"),
        correctAnswer = "我,室友,是,中国人",
        audioToSpeak = "我室友是中国人。"
    ),
    Exercise(
        id = "u2_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们邻居很热情",
        targetPinyin = "Wǒmen línjū hěn rèqíng",
        targetTranslation = "Tetangga kami sangat ramah.",
        sentenceWithBlank = "____ 邻居 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "热情:rèqíng", "邻居:línjū", "很:hěn"),
        correctAnswer = "我们,热情",
        audioToSpeak = "我们邻居很热情。"
    ),
    Exercise(
        id = "u2_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我室友是中国人",
        targetPinyin = "Wǒ shìyǒu shì Zhōngguórén",
        targetTranslation = "Teman sekamar saya orang Tiongkok.",
        sentenceWithBlank = "____ 室友 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "中国人:Zhōngguórén", "是:shì", "室友:shìyǒu"),
        correctAnswer = "我,中国人",
        audioToSpeak = "我室友是中国人。"
    ),
    Exercise(
        id = "u2_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邻居",
        targetPinyin = "línjū",
        targetTranslation = "tetangga",
        correctAnswer = "tetangga",
        audioToSpeak = "邻居",
        pictureOptions = listOf(
            PictureOption("u2_s6_p1_p1_1", "tetangga", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u2_s6_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u2_s6_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u2_s6_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u2_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        targetTranslation = "teman internet",
        correctAnswer = "teman internet",
        audioToSpeak = "网友",
        pictureOptions = listOf(
            PictureOption("u2_s6_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u2_s6_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u2_s6_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u2_s6_p1_p2_1", "teman internet", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u2_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s6_p1_q3_pc1_opt3", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s6_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u2_s6_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u2_s6_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u2_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s6_p1_q3_pc2_opt1", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s6_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u2_s6_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u2_s6_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u2_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s6_p1_q3_1", "邻居", "línjū", "tetangga"),
            MatchPairItem("u2_s6_p1_q3_2", "网友", "wǎngyǒu", "teman internet"),
            MatchPairItem("u2_s6_p1_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s6_p1_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetangga",
        sentenceWithBlank = "邻居 (________)",
        targetHanzi = "邻居",
        targetPinyin = "línjū",
        correctAnswer = "linju",
        keyboardKeys = listOf("l", "i", "n", "j", "u", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "邻居"
    ),
    Exercise(
        id = "u2_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teman internet",
        sentenceWithBlank = "网友 (________)",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        correctAnswer = "wangyou",
        keyboardKeys = listOf("w", "a", "n", "g", "y", "o", "u", "e", "i", "b", "d", "h"),
        audioToSpeak = "网友"
    ),
    Exercise(
        id = "u2_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 邻居 很 热情",
        targetPinyin = "Wǒmen línjū hěn rèqíng",
        targetTranslation = "Tetangga kami sangat ramah.",
        options = listOf(
            "Tetangga kami sangat ramah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tetangga kami sangat ramah.",
        audioToSpeak = "我们邻居很热情。"
    ),
    Exercise(
        id = "u2_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 室友 是 中国人",
        targetPinyin = "Wǒ shìyǒu shì Zhōngguórén",
        targetTranslation = "Teman sekamar saya orang Tiongkok.",
        options = listOf(
            "Teman sekamar saya orang Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman sekamar saya orang Tiongkok.",
        audioToSpeak = "我室友是中国人。"
    ),
    Exercise(
        id = "u2_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 邻居 很 热情",
        targetPinyin = "Wǒmen línjū hěn rèqíng",
        targetTranslation = "Tetangga kami sangat ramah.",
        sentenceWithBlank = "________ kami sangat ramah.",
        options = listOf("akhiran jamak", "teman sekelas", "teman", "tetangga"),
        correctAnswer = "tetangga",
        audioToSpeak = "我们邻居很热情。"
    ),
    Exercise(
        id = "u2_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tetangga kami sangat ramah.",
        targetHanzi = "我们 邻居 很 热情",
        targetPinyin = "Wǒmen línjū hěn rèqíng",
        wordChips = listOf("邻居:línjū", "很:hěn", "热情:rèqíng", "我们:Wǒmen"),
        correctAnswer = "我们,邻居,很,热情",
        illustrationRes = 0,
        audioToSpeak = "我们邻居很热情。"
    ),
    Exercise(
        id = "u2_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teman sekamar saya orang Tiongkok.",
        targetHanzi = "我 室友 是 中国人",
        targetPinyin = "Wǒ shìyǒu shì Zhōngguórén",
        wordChips = listOf("是:shì", "室友:shìyǒu", "中国人:Zhōngguórén", "我:Wǒ"),
        correctAnswer = "我,室友,是,中国人",
        audioToSpeak = "我室友是中国人。"
    )
)

val bab2Stage6Part2Exercises = listOf(
    Exercise(
        id = "u2_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        targetTranslation = "teman internet",
        correctAnswer = "teman internet",
        audioToSpeak = "网友",
        pictureOptions = listOf(
            PictureOption("u2_s6_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u2_s6_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u2_s6_p2_p1_1", "teman internet", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s6_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u2_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "室友",
        targetPinyin = "shìyǒu",
        targetTranslation = "teman sekamar",
        correctAnswer = "teman sekamar",
        audioToSpeak = "室友",
        pictureOptions = listOf(
            PictureOption("u2_s6_p2_p2_1", "teman sekamar", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s6_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u2_s6_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u2_s6_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u2_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s6_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u2_s6_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u2_s6_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u2_s6_p2_q3_pc1_opt4", "teman sekelas", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u2_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s6_p2_q3_pc2_opt1", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s6_p2_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u2_s6_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u2_s6_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u2_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s6_p2_q3_1", "网友", "wǎngyǒu", "teman internet"),
            MatchPairItem("u2_s6_p2_q3_2", "室友", "shìyǒu", "teman sekamar"),
            MatchPairItem("u2_s6_p2_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s6_p2_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teman internet",
        sentenceWithBlank = "网友 (________)",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        correctAnswer = "wangyou",
        keyboardKeys = listOf("w", "a", "n", "g", "y", "o", "u", "e", "i", "b", "d", "h"),
        audioToSpeak = "网友"
    ),
    Exercise(
        id = "u2_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teman sekamar",
        sentenceWithBlank = "室友 (________)",
        targetHanzi = "室友",
        targetPinyin = "shìyǒu",
        correctAnswer = "shiyou",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "u", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "室友"
    ),
    Exercise(
        id = "u2_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 网友 经常 帮我 练 中文",
        targetPinyin = "Zhèwèi wǎngyǒu jīngcháng bāngwǒ liàn Zhōngwén",
        targetTranslation = "Teman online ini sering membantu saya berlatih Mandarin.",
        options = listOf(
            "Teman online ini sering membantu saya berlatih Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman online ini sering membantu saya berlatih Mandarin.",
        audioToSpeak = "这位网友经常帮我练中文。"
    ),
    Exercise(
        id = "u2_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 室友 和 邻居 都很 友好",
        targetPinyin = "Wǒde shìyǒu hé línjū dōuhěn yǒuhǎo",
        targetTranslation = "Teman sekamar dan tetangga saya semuanya sangat ramah.",
        options = listOf(
            "Teman sekamar dan tetangga saya semuanya sangat ramah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman sekamar dan tetangga saya semuanya sangat ramah.",
        audioToSpeak = "我的室友和邻居都很友好。"
    ),
    Exercise(
        id = "u2_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位 网友 经常 帮我 练 中文",
        targetPinyin = "Zhèwèi wǎngyǒu jīngcháng bāngwǒ liàn Zhōngwén",
        targetTranslation = "Teman online ini sering membantu saya berlatih Mandarin.",
        sentenceWithBlank = "Arti dari 「网友」 adalah ________.",
        options = listOf("teman", "teman sekelas", "akhiran jamak", "teman internet"),
        correctAnswer = "teman internet",
        audioToSpeak = "这位网友经常帮我练中文。"
    ),
    Exercise(
        id = "u2_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman online ini sering membantu saya berlatih Mandarin.",
        targetHanzi = "这位 网友 经常 帮我 练 中文",
        targetPinyin = "Zhèwèi wǎngyǒu jīngcháng bāngwǒ liàn Zhōngwén",
        wordChips = listOf("中文:Zhōngwén", "经常:jīngcháng", "这位:Zhèwèi", "帮我:bāngwǒ", "练:liàn", "网友:wǎngyǒu"),
        correctAnswer = "这位,网友,经常,帮我,练,中文",
        illustrationRes = 0,
        audioToSpeak = "这位网友经常帮我练中文。"
    ),
    Exercise(
        id = "u2_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teman sekamar dan tetangga saya semuanya sangat ramah.",
        targetHanzi = "我的 室友 和 邻居 都很 友好",
        targetPinyin = "Wǒde shìyǒu hé línjū dōuhěn yǒuhǎo",
        wordChips = listOf("和:hé", "都很:dōuhěn", "我的:Wǒde", "友好:yǒuhǎo", "邻居:línjū", "室友:shìyǒu"),
        correctAnswer = "我的,室友,和,邻居,都很,友好",
        audioToSpeak = "我的室友和邻居都很友好。"
    )
)
