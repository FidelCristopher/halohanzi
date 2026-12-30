package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab72Stage3Part1Exercises = listOf(
    Exercise(
        id = "u72_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她取得了好成绩。",
        targetPinyin = "Tā qǔdé le hǎo chéngjì.",
        targetTranslation = "Dia meraih nilai yang bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "取得:qǔdé", "好:hǎo", "她:Tā", "成绩。:chéngjì."),
        correctAnswer = "她,取得,了,好,成绩。",
        audioToSpeak = "她取得了好成绩。"
    ),
    Exercise(
        id = "u72_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请加快速度。",
        targetPinyin = "Qǐng jiākuài sùdù.",
        targetTranslation = "Tolong percepat kecepatannya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("加快:jiākuài", "速度。:sùdù.", "请:Qǐng"),
        correctAnswer = "请,加快,速度。",
        audioToSpeak = "请加快速度。"
    ),
    Exercise(
        id = "u72_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她取得了好成绩。",
        targetPinyin = "Tā qǔdé le hǎo chéngjì.",
        targetTranslation = "Dia meraih nilai yang bagus.",
        sentenceWithBlank = "____ 取得 了 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "成绩。:chéngjì.", "了:le", "取得:qǔdé"),
        correctAnswer = "她,成绩。",
        audioToSpeak = "她取得了好成绩。"
    ),
    Exercise(
        id = "u72_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请加快速度。",
        targetPinyin = "Qǐng jiākuài sùdù.",
        targetTranslation = "Tolong percepat kecepatannya.",
        sentenceWithBlank = "____ 加快 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "速度。:sùdù.", "加快:jiākuài", "了:le"),
        correctAnswer = "请,速度。",
        audioToSpeak = "请加快速度。"
    ),
    Exercise(
        id = "u72_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获取",
        targetPinyin = "huòqǔ",
        targetTranslation = "Memperoleh / mendapatkan",
        correctAnswer = "Memperoleh / mendapatkan",
        audioToSpeak = "获取",
        pictureOptions = listOf(
            PictureOption("u72_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u72_s3_p1_opt1_1", "Memperoleh / mendapatkan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u72_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u72_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u72_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取得",
        targetPinyin = "qǔdé",
        targetTranslation = "Meraih / memperoleh",
        correctAnswer = "Meraih / memperoleh",
        audioToSpeak = "取得",
        pictureOptions = listOf(
            PictureOption("u72_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u72_s3_p1_opt2_1", "Meraih / memperoleh", "", R.drawable.art_digi_internet, true),
            PictureOption("u72_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u72_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u72_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加快",
        targetPinyin = "jiākuài",
        targetTranslation = "Mempercepat",
        correctAnswer = "Mempercepat",
        audioToSpeak = "加快",
        pictureOptions = listOf(
            PictureOption("u72_s3_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u72_s3_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u72_s3_p1_q3_pc1_opt3", "Mempercepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u72_s3_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u72_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s3_p1_m3_1", "获取", "huòqǔ", "Memperoleh / mendapatkan"),
            MatchPairItem("u72_s3_p1_m3_2", "取得", "qǔdé", "Meraih / memperoleh"),
            MatchPairItem("u72_s3_p1_m3_3", "加快", "jiākuài", "Mempercepat")
        )
    ),

    Exercise(
        id = "u72_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperoleh / mendapatkan",
        sentenceWithBlank = "获取 (________)",
        targetHanzi = "获取",
        targetPinyin = "huòqǔ",
        correctAnswer = "huoqu",
        keyboardKeys = listOf("h", "u", "o", "q", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "获取"
    ),

    Exercise(
        id = "u72_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meraih / memperoleh",
        sentenceWithBlank = "取得 (________)",
        targetHanzi = "取得",
        targetPinyin = "qǔdé",
        correctAnswer = "qude",
        keyboardKeys = listOf("q", "u", "d", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "取得"
    ),

    Exercise(
        id = "u72_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 取得 了 好 成绩。",
        targetPinyin = "Tā qǔdé le hǎo chéngjì.",
        targetTranslation = "Dia meraih nilai yang bagus.",
        correctAnswer = "Dia meraih nilai yang bagus.",
        audioToSpeak = "她取得了好成绩。",
        options = listOf(
            "Dia meraih nilai yang bagus.",
            "Kita seharusnya tidak memboroskan waktu dan uang.",
            "Tolong percepat kecepatannya.",
            "Kita memperoleh banyak informasi di internet."
        )
    ),

    Exercise(
        id = "u72_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 加快 速度。",
        targetPinyin = "Qǐng jiākuài sùdù.",
        targetTranslation = "Tolong percepat kecepatannya.",
        correctAnswer = "Tolong percepat kecepatannya.",
        illustrationRes = 0,
        audioToSpeak = "请加快速度。",
        options = listOf(
            "Tolong percepat kecepatannya.",
            "Silakan masuk ke ruang rapat.",
            "Pertandingan sedang berlangsung.",
            "Wisatawan dari berbagai tempat datang ke sini."
        )
    ),

    Exercise(
        id = "u72_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia meraih nilai yang bagus.",
        targetHanzi = "她 取得 了 好 成绩。",
        targetPinyin = "Tā qǔdé le hǎo chéngjì.",
        wordChips = listOf("了:le", "取得:qǔdé", "好:hǎo", "她:Tā", "成绩。:chéngjì."),
        correctAnswer = "她,取得,了,好,成绩。",
        illustrationRes = 0,
        audioToSpeak = "她取得了好成绩。"
    ),

    Exercise(
        id = "u72_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong percepat kecepatannya.",
        targetHanzi = "请 加快 速度。",
        targetPinyin = "Qǐng jiākuài sùdù.",
        wordChips = listOf("加快:jiākuài", "速度。:sùdù.", "请:Qǐng"),
        correctAnswer = "请,加快,速度。",
        audioToSpeak = "请加快速度。"
    )
)

val bab72Stage3Part2Exercises = listOf(
    Exercise(
        id = "u72_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取得",
        targetPinyin = "qǔdé",
        targetTranslation = "Meraih / memperoleh",
        correctAnswer = "Meraih / memperoleh",
        audioToSpeak = "取得",
        pictureOptions = listOf(
            PictureOption("u72_s3_p2_opt1_1", "Meraih / memperoleh", "", R.drawable.art_digi_internet, true),
            PictureOption("u72_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u72_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u72_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u72_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加快",
        targetPinyin = "jiākuài",
        targetTranslation = "Mempercepat",
        correctAnswer = "Mempercepat",
        audioToSpeak = "加快",
        pictureOptions = listOf(
            PictureOption("u72_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u72_s3_p2_opt2_1", "Mempercepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u72_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u72_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u72_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获取",
        targetPinyin = "huòqǔ",
        targetTranslation = "Memperoleh / mendapatkan",
        correctAnswer = "Memperoleh / mendapatkan",
        audioToSpeak = "获取",
        pictureOptions = listOf(
            PictureOption("u72_s3_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u72_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u72_s3_p2_q3_pc1_opt1", "Memperoleh / mendapatkan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u72_s3_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u72_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s3_p2_m3_1", "获取", "huòqǔ", "Memperoleh / mendapatkan"),
            MatchPairItem("u72_s3_p2_m3_2", "取得", "qǔdé", "Meraih / memperoleh"),
            MatchPairItem("u72_s3_p2_m3_3", "加快", "jiākuài", "Mempercepat")
        )
    ),

    Exercise(
        id = "u72_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meraih / memperoleh",
        sentenceWithBlank = "取得 (________)",
        targetHanzi = "取得",
        targetPinyin = "qǔdé",
        correctAnswer = "qude",
        keyboardKeys = listOf("q", "u", "d", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "取得"
    ),

    Exercise(
        id = "u72_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempercepat",
        sentenceWithBlank = "加快 (________)",
        targetHanzi = "加快",
        targetPinyin = "jiākuài",
        correctAnswer = "jiakuai",
        keyboardKeys = listOf("j", "i", "a", "k", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "加快"
    ),

    Exercise(
        id = "u72_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 在 网上 获取 很多 信息。",
        targetPinyin = "Wǒmen zài wǎngshàng huòqǔ hěnduō xìnxī.",
        targetTranslation = "Kita memperoleh banyak informasi di internet.",
        correctAnswer = "Kita memperoleh banyak informasi di internet.",
        audioToSpeak = "我们在网上获取很多信息。",
        options = listOf(
            "Kita memperoleh banyak informasi di internet.",
            "Dia meraih nilai yang bagus.",
            "Tolong percepat kecepatannya.",
            "Dia bekerja keras dan meraih kemajuan besar."
        )
    ),

    Exercise(
        id = "u72_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 努力 工作， 取得 很大 进步。",
        targetPinyin = "Tā nǔlì gōngzuò, qǔdé hěndà jìnbù.",
        targetTranslation = "Dia bekerja keras dan meraih kemajuan besar.",
        correctAnswer = "Dia bekerja keras dan meraih kemajuan besar.",
        illustrationRes = 0,
        audioToSpeak = "他努力工作，取得很大进步。",
        options = listOf(
            "Dia bekerja keras dan meraih kemajuan besar.",
            "Pertandingan sedang berlangsung.",
            "Wisatawan dari berbagai tempat datang ke sini.",
            "Kita sudah memasuki tahap yang baru."
        )
    ),

    Exercise(
        id = "u72_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita memperoleh banyak informasi di internet.",
        targetHanzi = "我们 在 网上 获取 很多 信息。",
        targetPinyin = "Wǒmen zài wǎngshàng huòqǔ hěnduō xìnxī.",
        wordChips = listOf("网上:wǎngshàng", "获取:huòqǔ", "我们:Wǒmen", "在:zài", "很多:hěnduō", "信息。:xìnxī."),
        correctAnswer = "我们,在,网上,获取,很多,信息。",
        illustrationRes = 0,
        audioToSpeak = "我们在网上获取很多信息。"
    ),

    Exercise(
        id = "u72_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bekerja keras dan meraih kemajuan besar.",
        targetHanzi = "他 努力 工作， 取得 很大 进步。",
        targetPinyin = "Tā nǔlì gōngzuò, qǔdé hěndà jìnbù.",
        wordChips = listOf("进步。:jìnbù.", "工作，:gōngzuò,", "他:Tā", "取得:qǔdé", "努力:nǔlì", "很大:hěndà"),
        correctAnswer = "他,努力,工作，,取得,很大,进步。",
        audioToSpeak = "他努力工作，取得很大进步。"
    )
)
