package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage5Part1Exercises = listOf(
    Exercise(
        id = "u105_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我写了工作总结。",
        targetPinyin = "Wǒ xiě le gōngzuò zǒngjié.",
        targetTranslation = "Aku sudah menulis ringkasan kerja.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("总结。:zǒngjié.", "写:xiě", "工作:gōngzuò", "了:le", "我:Wǒ"),
        correctAnswer = "我,写,了,工作,总结。",
        audioToSpeak = "我写了工作总结。"
    ),
    Exercise(
        id = "u105_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "问题基本解决了。",
        targetPinyin = "Wèntí jīběn jiějué le.",
        targetTranslation = "Masalahnya pada dasarnya sudah selesai.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("解决:jiějué", "了。:le.", "基本:jīběn", "问题:Wèntí"),
        correctAnswer = "问题,基本,解决,了。",
        audioToSpeak = "问题基本解决了。"
    ),
    Exercise(
        id = "u105_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我写了工作总结。",
        targetPinyin = "Wǒ xiě le gōngzuò zǒngjié.",
        targetTranslation = "Aku sudah menulis ringkasan kerja.",
        sentenceWithBlank = "____ 写 了 工作 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "总结。:zǒngjié.", "写:xiě", "工作:gōngzuò"),
        correctAnswer = "我,总结。",
        audioToSpeak = "我写了工作总结。"
    ),
    Exercise(
        id = "u105_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "问题基本解决了。",
        targetPinyin = "Wèntí jīběn jiějué le.",
        targetTranslation = "Masalahnya pada dasarnya sudah selesai.",
        sentenceWithBlank = "____ 基本 解决 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("问题:Wèntí", "了。:le.", "解决:jiějué", "基本:jīběn"),
        correctAnswer = "问题,了。",
        audioToSpeak = "问题基本解决了。"
    ),
    Exercise(
        id = "u105_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总结",
        targetPinyin = "zǒngjié",
        targetTranslation = "Menyimpulkan / ringkasan",
        correctAnswer = "Menyimpulkan / ringkasan",
        audioToSpeak = "总结",
        pictureOptions = listOf(
            PictureOption("u105_s5_p1_opt1_1", "Menyimpulkan / ringkasan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u105_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u105_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u105_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u105_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基本",
        targetPinyin = "jīběn",
        targetTranslation = "Dasar / pada dasarnya",
        correctAnswer = "Dasar / pada dasarnya",
        audioToSpeak = "基本",
        pictureOptions = listOf(
            PictureOption("u105_s5_p1_opt2_1", "Dasar / pada dasarnya", "", R.drawable.art_cal_today, true),
            PictureOption("u105_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u105_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u105_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u105_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使",
        targetPinyin = "shǐ",
        targetTranslation = "Membuat / menyebabkan",
        correctAnswer = "Membuat / menyebabkan",
        audioToSpeak = "使",
        pictureOptions = listOf(
            PictureOption("u105_s5_p1_q3_pc1_opt4", "Membuat / menyebabkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u105_s5_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u105_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u105_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u105_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s5_p1_m3_1", "总结", "zǒngjié", "Menyimpulkan / ringkasan"),
            MatchPairItem("u105_s5_p1_m3_2", "基本", "jīběn", "Dasar / pada dasarnya"),
            MatchPairItem("u105_s5_p1_m3_3", "使", "shǐ", "Membuat / menyebabkan")
        )
    ),

    Exercise(
        id = "u105_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyimpulkan / ringkasan",
        sentenceWithBlank = "总结 (________)",
        targetHanzi = "总结",
        targetPinyin = "zǒngjié",
        correctAnswer = "zongjie",
        keyboardKeys = listOf("z", "o", "n", "g", "j", "i", "e", "a", "u", "h", "s", "t"),
        audioToSpeak = "总结"
    ),

    Exercise(
        id = "u105_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dasar / pada dasarnya",
        sentenceWithBlank = "基本 (________)",
        targetHanzi = "基本",
        targetPinyin = "jīběn",
        correctAnswer = "jiben",
        keyboardKeys = listOf("j", "i", "b", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "基本"
    ),

    Exercise(
        id = "u105_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 写 了 工作 总结。",
        targetPinyin = "Wǒ xiě le gōngzuò zǒngjié.",
        targetTranslation = "Aku sudah menulis ringkasan kerja.",
        correctAnswer = "Aku sudah menulis ringkasan kerja.",
        audioToSpeak = "我写了工作总结。",
        options = listOf(
            "Aku sudah menulis ringkasan kerja.",
            "Sudah terlalu larut, kami terpaksa pulang.",
            "Dia bahkan lupa makan.",
            "Hujan turun, oleh karena itu kami tidak pergi."
        )
    ),

    Exercise(
        id = "u105_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "问题 基本 解决 了。",
        targetPinyin = "Wèntí jīběn jiějué le.",
        targetTranslation = "Masalahnya pada dasarnya sudah selesai.",
        correctAnswer = "Masalahnya pada dasarnya sudah selesai.",
        illustrationRes = 0,
        audioToSpeak = "问题基本解决了。",
        options = listOf(
            "Masalahnya pada dasarnya sudah selesai.",
            "Kabar ini membuat semua orang sangat gembira.",
            "Selesai belajar satu bab harus segera merangkum.",
            "Aku sesekali pergi berenang."
        )
    ),

    Exercise(
        id = "u105_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku sudah menulis ringkasan kerja.",
        targetHanzi = "我 写 了 工作 总结。",
        targetPinyin = "Wǒ xiě le gōngzuò zǒngjié.",
        wordChips = listOf("总结。:zǒngjié.", "写:xiě", "工作:gōngzuò", "了:le", "我:Wǒ"),
        correctAnswer = "我,写,了,工作,总结。",
        illustrationRes = 0,
        audioToSpeak = "我写了工作总结。"
    ),

    Exercise(
        id = "u105_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalahnya pada dasarnya sudah selesai.",
        targetHanzi = "问题 基本 解决 了。",
        targetPinyin = "Wèntí jīběn jiějué le.",
        wordChips = listOf("解决:jiějué", "了。:le.", "基本:jīběn", "问题:Wèntí"),
        correctAnswer = "问题,基本,解决,了。",
        audioToSpeak = "问题基本解决了。"
    )
)

val bab105Stage5Part2Exercises = listOf(
    Exercise(
        id = "u105_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基本",
        targetPinyin = "jīběn",
        targetTranslation = "Dasar / pada dasarnya",
        correctAnswer = "Dasar / pada dasarnya",
        audioToSpeak = "基本",
        pictureOptions = listOf(
            PictureOption("u105_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u105_s5_p2_opt1_1", "Dasar / pada dasarnya", "", R.drawable.art_calendar_clock, true),
            PictureOption("u105_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u105_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使",
        targetPinyin = "shǐ",
        targetTranslation = "Membuat / menyebabkan",
        correctAnswer = "Membuat / menyebabkan",
        audioToSpeak = "使",
        pictureOptions = listOf(
            PictureOption("u105_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u105_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u105_s5_p2_opt2_1", "Membuat / menyebabkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u105_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u105_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总结",
        targetPinyin = "zǒngjié",
        targetTranslation = "Menyimpulkan / ringkasan",
        correctAnswer = "Menyimpulkan / ringkasan",
        audioToSpeak = "总结",
        pictureOptions = listOf(
            PictureOption("u105_s5_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u105_s5_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u105_s5_p2_q3_pc1_opt2", "Menyimpulkan / ringkasan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u105_s5_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u105_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s5_p2_m3_1", "总结", "zǒngjié", "Menyimpulkan / ringkasan"),
            MatchPairItem("u105_s5_p2_m3_2", "基本", "jīběn", "Dasar / pada dasarnya"),
            MatchPairItem("u105_s5_p2_m3_3", "使", "shǐ", "Membuat / menyebabkan")
        )
    ),

    Exercise(
        id = "u105_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dasar / pada dasarnya",
        sentenceWithBlank = "基本 (________)",
        targetHanzi = "基本",
        targetPinyin = "jīběn",
        correctAnswer = "jiben",
        keyboardKeys = listOf("j", "i", "b", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "基本"
    ),

    Exercise(
        id = "u105_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membuat / menyebabkan",
        sentenceWithBlank = "使 (________)",
        targetHanzi = "使",
        targetPinyin = "shǐ",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "使"
    ),

    Exercise(
        id = "u105_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 消息 使 大家 非常 高兴。",
        targetPinyin = "Zhège xiāoxi shǐ dàjiā fēicháng gāoxìng.",
        targetTranslation = "Kabar ini membuat semua orang sangat gembira.",
        correctAnswer = "Kabar ini membuat semua orang sangat gembira.",
        audioToSpeak = "这个消息使大家非常高兴。",
        options = listOf(
            "Kabar ini membuat semua orang sangat gembira.",
            "Dia bahkan lupa makan.",
            "Hujan turun, oleh karena itu kami tidak pergi.",
            "Dia tidak hanya pintar, tetapi juga sangat giat."
        )
    ),

    Exercise(
        id = "u105_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学完 一 课 要 及时 总结。",
        targetPinyin = "Xuéwán yí kè yào jíshí zǒngjié.",
        targetTranslation = "Selesai belajar satu bab harus segera merangkum.",
        correctAnswer = "Selesai belajar satu bab harus segera merangkum.",
        illustrationRes = 0,
        audioToSpeak = "学完一课要及时总结。",
        options = listOf(
            "Selesai belajar satu bab harus segera merangkum.",
            "Kabar ini membuat semua orang sangat gembira.",
            "Aku sesekali pergi berenang.",
            "Benang ini terlalu tipis."
        )
    ),

    Exercise(
        id = "u105_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kabar ini membuat semua orang sangat gembira.",
        targetHanzi = "这个 消息 使 大家 非常 高兴。",
        targetPinyin = "Zhège xiāoxi shǐ dàjiā fēicháng gāoxìng.",
        wordChips = listOf("大家:dàjiā", "高兴。:gāoxìng.", "非常:fēicháng", "消息:xiāoxi", "这个:Zhège", "使:shǐ"),
        correctAnswer = "这个,消息,使,大家,非常,高兴。",
        illustrationRes = 0,
        audioToSpeak = "这个消息使大家非常高兴。"
    ),

    Exercise(
        id = "u105_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selesai belajar satu bab harus segera merangkum.",
        targetHanzi = "学完 一 课 要 及时 总结。",
        targetPinyin = "Xuéwán yí kè yào jíshí zǒngjié.",
        wordChips = listOf("要:yào", "学完:Xuéwán", "总结。:zǒngjié.", "及时:jíshí", "课:kè", "一:yí"),
        correctAnswer = "学完,一,课,要,及时,总结。",
        audioToSpeak = "学完一课要及时总结。"
    )
)
