package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab106Stage4Part1Exercises = listOf(
    Exercise(
        id = "u106_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今日天气很好。",
        targetPinyin = "Jīnrì tiānqì hěn hǎo.",
        targetTranslation = "Cuaca hari ini sangat bagus.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好。:hǎo.", "今日:Jīnrì", "天气:tiānqì", "很:hěn"),
        correctAnswer = "今日,天气,很,好。",
        audioToSpeak = "今日天气很好。"
    ),
    Exercise(
        id = "u106_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌上有日历。",
        targetPinyin = "Zhuō shàng yǒu rìlì.",
        targetTranslation = "Di atas meja ada kalender.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("日历。:rìlì.", "上:shàng", "有:yǒu", "桌:Zhuō"),
        correctAnswer = "桌,上,有,日历。",
        audioToSpeak = "桌上有日历。"
    ),
    Exercise(
        id = "u106_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今日天气很好。",
        targetPinyin = "Jīnrì tiānqì hěn hǎo.",
        targetTranslation = "Cuaca hari ini sangat bagus.",
        sentenceWithBlank = "____ 天气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今日:Jīnrì", "好。:hǎo.", "天气:tiānqì", "很:hěn"),
        correctAnswer = "今日,好。",
        audioToSpeak = "今日天气很好。"
    ),
    Exercise(
        id = "u106_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌上有日历。",
        targetPinyin = "Zhuō shàng yǒu rìlì.",
        targetTranslation = "Di atas meja ada kalender.",
        sentenceWithBlank = "____ 上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌:Zhuō", "日历。:rìlì.", "上:shàng", "有:yǒu"),
        correctAnswer = "桌,日历。",
        audioToSpeak = "桌上有日历。"
    ),
    Exercise(
        id = "u106_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今日",
        targetPinyin = "jīnrì",
        targetTranslation = "Hari ini (formal)",
        correctAnswer = "Hari ini (formal)",
        audioToSpeak = "今日",
        pictureOptions = listOf(
            PictureOption("u106_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u106_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u106_s4_p1_opt1_1", "Hari ini (formal)", "", R.drawable.art_cal_today, true),
            PictureOption("u106_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u106_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近日",
        targetPinyin = "jìnrì",
        targetTranslation = "Baru-baru ini",
        correctAnswer = "Baru-baru ini",
        audioToSpeak = "近日",
        pictureOptions = listOf(
            PictureOption("u106_s4_p1_opt2_1", "Baru-baru ini", "", R.drawable.art_cal_today, true),
            PictureOption("u106_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u106_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u106_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日历",
        targetPinyin = "rìlì",
        targetTranslation = "Kalender",
        correctAnswer = "Kalender",
        audioToSpeak = "日历",
        pictureOptions = listOf(
            PictureOption("u106_s4_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u106_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s4_p1_q3_pc1_opt4", "Kalender", "", R.drawable.art_calendar_clock, true),
            PictureOption("u106_s4_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u106_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s4_p1_m3_1", "今日", "jīnrì", "Hari ini (formal)"),
            MatchPairItem("u106_s4_p1_m3_2", "近日", "jìnrì", "Baru-baru ini"),
            MatchPairItem("u106_s4_p1_m3_3", "日历", "rìlì", "Kalender")
        )
    ),

    Exercise(
        id = "u106_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hari ini (formal)",
        sentenceWithBlank = "今日 (________)",
        targetHanzi = "今日",
        targetPinyin = "jīnrì",
        correctAnswer = "jinri",
        keyboardKeys = listOf("j", "i", "n", "r", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "今日"
    ),

    Exercise(
        id = "u106_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Baru-baru ini",
        sentenceWithBlank = "近日 (________)",
        targetHanzi = "近日",
        targetPinyin = "jìnrì",
        correctAnswer = "jinri",
        keyboardKeys = listOf("j", "i", "n", "r", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近日"
    ),

    Exercise(
        id = "u106_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今日 天气 很 好。",
        targetPinyin = "Jīnrì tiānqì hěn hǎo.",
        targetTranslation = "Cuaca hari ini sangat bagus.",
        correctAnswer = "Cuaca hari ini sangat bagus.",
        audioToSpeak = "今日天气很好。",
        options = listOf(
            "Cuaca hari ini sangat bagus.",
            "Nada bicaranya sangat baik.",
            "Guru dan murid sedang berbincang.",
            "Tolong bicaralah dengan nada yang ramah."
        )
    ),

    Exercise(
        id = "u106_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌 上 有 日历。",
        targetPinyin = "Zhuō shàng yǒu rìlì.",
        targetTranslation = "Di atas meja ada kalender.",
        correctAnswer = "Di atas meja ada kalender.",
        illustrationRes = 0,
        audioToSpeak = "桌上有日历。",
        options = listOf(
            "Di atas meja ada kalender.",
            "Tolong lihat sebentar kalender di dinding.",
            "Hari ini adalah hari peringatan.",
            "Bar itu sangat besar."
        )
    ),

    Exercise(
        id = "u106_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini sangat bagus.",
        targetHanzi = "今日 天气 很 好。",
        targetPinyin = "Jīnrì tiānqì hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "今日:Jīnrì", "天气:tiānqì", "很:hěn"),
        correctAnswer = "今日,天气,很,好。",
        illustrationRes = 0,
        audioToSpeak = "今日天气很好。"
    ),

    Exercise(
        id = "u106_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada kalender.",
        targetHanzi = "桌 上 有 日历。",
        targetPinyin = "Zhuō shàng yǒu rìlì.",
        wordChips = listOf("日历。:rìlì.", "上:shàng", "有:yǒu", "桌:Zhuō"),
        correctAnswer = "桌,上,有,日历。",
        audioToSpeak = "桌上有日历。"
    )
)

val bab106Stage4Part2Exercises = listOf(
    Exercise(
        id = "u106_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近日",
        targetPinyin = "jìnrì",
        targetTranslation = "Baru-baru ini",
        correctAnswer = "Baru-baru ini",
        audioToSpeak = "近日",
        pictureOptions = listOf(
            PictureOption("u106_s4_p2_opt1_1", "Baru-baru ini", "", R.drawable.art_cal_today, true),
            PictureOption("u106_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u106_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u106_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u106_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日历",
        targetPinyin = "rìlì",
        targetTranslation = "Kalender",
        correctAnswer = "Kalender",
        audioToSpeak = "日历",
        pictureOptions = listOf(
            PictureOption("u106_s4_p2_opt2_1", "Kalender", "", R.drawable.art_calendar_clock, true),
            PictureOption("u106_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u106_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u106_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今日",
        targetPinyin = "jīnrì",
        targetTranslation = "Hari ini (formal)",
        correctAnswer = "Hari ini (formal)",
        audioToSpeak = "今日",
        pictureOptions = listOf(
            PictureOption("u106_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u106_s4_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u106_s4_p2_q3_pc1_opt2", "Hari ini (formal)", "", R.drawable.art_cal_today, true),
            PictureOption("u106_s4_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u106_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s4_p2_m3_1", "今日", "jīnrì", "Hari ini (formal)"),
            MatchPairItem("u106_s4_p2_m3_2", "近日", "jìnrì", "Baru-baru ini"),
            MatchPairItem("u106_s4_p2_m3_3", "日历", "rìlì", "Kalender")
        )
    ),

    Exercise(
        id = "u106_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Baru-baru ini",
        sentenceWithBlank = "近日 (________)",
        targetHanzi = "近日",
        targetPinyin = "jìnrì",
        correctAnswer = "jinri",
        keyboardKeys = listOf("j", "i", "n", "r", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近日"
    ),

    Exercise(
        id = "u106_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kalender",
        sentenceWithBlank = "日历 (________)",
        targetHanzi = "日历",
        targetPinyin = "rìlì",
        correctAnswer = "rili",
        keyboardKeys = listOf("r", "i", "l", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "日历"
    ),

    Exercise(
        id = "u106_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近日 我 很 忙， 没 时间。",
        targetPinyin = "Jìnrì wǒ hěn máng, méi shíjiān.",
        targetTranslation = "Baru-baru ini aku sangat sibuk, tidak ada waktu.",
        correctAnswer = "Baru-baru ini aku sangat sibuk, tidak ada waktu.",
        audioToSpeak = "近日我很忙，没时间。",
        options = listOf(
            "Baru-baru ini aku sangat sibuk, tidak ada waktu.",
            "Guru dan murid sedang berbincang.",
            "Tolong bicaralah dengan nada yang ramah.",
            "Cuaca hari ini sangat bagus."
        )
    ),

    Exercise(
        id = "u106_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 看 一下 墙上 的 日历。",
        targetPinyin = "Qǐng kàn yīxià qiángshàng de rìlì.",
        targetTranslation = "Tolong lihat sebentar kalender di dinding.",
        correctAnswer = "Tolong lihat sebentar kalender di dinding.",
        illustrationRes = 0,
        audioToSpeak = "请看一下墙上的日历。",
        options = listOf(
            "Tolong lihat sebentar kalender di dinding.",
            "Hari ini adalah hari peringatan.",
            "Bar itu sangat besar.",
            "Besok adalah hari peringatan ayah dan ibu."
        )
    ),

    Exercise(
        id = "u106_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baru-baru ini aku sangat sibuk, tidak ada waktu.",
        targetHanzi = "近日 我 很 忙， 没 时间。",
        targetPinyin = "Jìnrì wǒ hěn máng, méi shíjiān.",
        wordChips = listOf("近日:Jìnrì", "没:méi", "很:hěn", "时间。:shíjiān.", "我:wǒ", "忙，:máng,"),
        correctAnswer = "近日,我,很,忙，,没,时间。",
        illustrationRes = 0,
        audioToSpeak = "近日我很忙，没时间。"
    ),

    Exercise(
        id = "u106_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong lihat sebentar kalender di dinding.",
        targetHanzi = "请 看 一下 墙上 的 日历。",
        targetPinyin = "Qǐng kàn yīxià qiángshàng de rìlì.",
        wordChips = listOf("墙上:qiángshàng", "的:de", "看:kàn", "日历。:rìlì.", "一下:yīxià", "请:Qǐng"),
        correctAnswer = "请,看,一下,墙上,的,日历。",
        audioToSpeak = "请看一下墙上的日历。"
    )
)
