package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage5Part1Exercises = listOf(
    Exercise(
        id = "u159_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们制订了计划。",
        targetPinyin = "Wǒmen zhìdìng le jìhuà.",
        targetTranslation = "Kami sudah menyusun rencana.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("计划。:jìhuà.", "制订:zhìdìng", "了:le", "我们:Wǒmen"),
        correctAnswer = "我们,制订,了,计划。",
        audioToSpeak = "我们制订了计划。"
    ),
    Exercise(
        id = "u159_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请控制好时间。",
        targetPinyin = "Qǐng kòngzhì hǎo shíjiān.",
        targetTranslation = "Tolong atur waktu dengan baik.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("控制:kòngzhì", "时间。:shíjiān.", "好:hǎo", "请:Qǐng"),
        correctAnswer = "请,控制,好,时间。",
        audioToSpeak = "请控制好时间。"
    ),
    Exercise(
        id = "u159_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们制订了计划。",
        targetPinyin = "Wǒmen zhìdìng le jìhuà.",
        targetTranslation = "Kami sudah menyusun rencana.",
        sentenceWithBlank = "____ 制订 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "计划。:jìhuà.", "制订:zhìdìng", "了:le"),
        correctAnswer = "我们,计划。",
        audioToSpeak = "我们制订了计划。"
    ),
    Exercise(
        id = "u159_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请控制好时间。",
        targetPinyin = "Qǐng kòngzhì hǎo shíjiān.",
        targetTranslation = "Tolong atur waktu dengan baik.",
        sentenceWithBlank = "____ 控制 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "时间。:shíjiān.", "控制:kòngzhì", "好:hǎo"),
        correctAnswer = "请,时间。",
        audioToSpeak = "请控制好时间。"
    ),
    Exercise(
        id = "u159_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制度",
        targetPinyin = "zhìdù",
        targetTranslation = "Sistem / aturan",
        correctAnswer = "Sistem / aturan",
        audioToSpeak = "制度",
        pictureOptions = listOf(
            PictureOption("u159_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u159_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u159_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u159_s5_p1_opt1_1", "Sistem / aturan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u159_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制订",
        targetPinyin = "zhìdìng",
        targetTranslation = "Merumuskan / menyusun",
        correctAnswer = "Merumuskan / menyusun",
        audioToSpeak = "制订",
        pictureOptions = listOf(
            PictureOption("u159_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u159_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u159_s5_p1_opt2_1", "Merumuskan / menyusun", "", R.drawable.art_edu_author, true),
            PictureOption("u159_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u159_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "控制",
        targetPinyin = "kòngzhì",
        targetTranslation = "Mengendalikan / kontrol",
        correctAnswer = "Mengendalikan / kontrol",
        audioToSpeak = "控制",
        pictureOptions = listOf(
            PictureOption("u159_s5_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u159_s5_p1_q3_pc1_opt4", "Mengendalikan / kontrol", "", R.drawable.art_nature_bird, true),
            PictureOption("u159_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u159_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u159_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s5_p1_m3_1", "制度", "zhìdù", "Sistem / aturan"),
            MatchPairItem("u159_s5_p1_m3_2", "制订", "zhìdìng", "Merumuskan / menyusun"),
            MatchPairItem("u159_s5_p1_m3_3", "控制", "kòngzhì", "Mengendalikan / kontrol")
        )
    ),

    Exercise(
        id = "u159_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sistem / aturan",
        sentenceWithBlank = "制度 (________)",
        targetHanzi = "制度",
        targetPinyin = "zhìdù",
        correctAnswer = "zhidu",
        keyboardKeys = listOf("z", "h", "i", "d", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "制度"
    ),

    Exercise(
        id = "u159_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merumuskan / menyusun",
        sentenceWithBlank = "制订 (________)",
        targetHanzi = "制订",
        targetPinyin = "zhìdìng",
        correctAnswer = "zhiding",
        keyboardKeys = listOf("z", "h", "i", "d", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "制订"
    ),

    Exercise(
        id = "u159_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 制订 了 计划。",
        targetPinyin = "Wǒmen zhìdìng le jìhuà.",
        targetTranslation = "Kami sudah menyusun rencana.",
        correctAnswer = "Kami sudah menyusun rencana.",
        audioToSpeak = "我们制订了计划。",
        options = listOf(
            "Kami sudah menyusun rencana.",
            "Kakak perempuan membuat sendiri sebuah kartu.",
            "Produk ini sangat bagus.",
            "Kami menyediakan layanan bermutu tinggi."
        )
    ),

    Exercise(
        id = "u159_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 控制 好 时间。",
        targetPinyin = "Qǐng kòngzhì hǎo shíjiān.",
        targetTranslation = "Tolong atur waktu dengan baik.",
        correctAnswer = "Tolong atur waktu dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "请控制好时间。",
        options = listOf(
            "Tolong atur waktu dengan baik.",
            "Setiap perusahaan punya aturannya sendiri.",
            "Kita harus belajar mengendalikan emosi diri sendiri.",
            "Di sini tidak ada batasan usia."
        )
    ),

    Exercise(
        id = "u159_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sudah menyusun rencana.",
        targetHanzi = "我们 制订 了 计划。",
        targetPinyin = "Wǒmen zhìdìng le jìhuà.",
        wordChips = listOf("计划。:jìhuà.", "制订:zhìdìng", "了:le", "我们:Wǒmen"),
        correctAnswer = "我们,制订,了,计划。",
        illustrationRes = 0,
        audioToSpeak = "我们制订了计划。"
    ),

    Exercise(
        id = "u159_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong atur waktu dengan baik.",
        targetHanzi = "请 控制 好 时间。",
        targetPinyin = "Qǐng kòngzhì hǎo shíjiān.",
        wordChips = listOf("控制:kòngzhì", "时间。:shíjiān.", "好:hǎo", "请:Qǐng"),
        correctAnswer = "请,控制,好,时间。",
        audioToSpeak = "请控制好时间。"
    )
)

val bab159Stage5Part2Exercises = listOf(
    Exercise(
        id = "u159_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制订",
        targetPinyin = "zhìdìng",
        targetTranslation = "Merumuskan / menyusun",
        correctAnswer = "Merumuskan / menyusun",
        audioToSpeak = "制订",
        pictureOptions = listOf(
            PictureOption("u159_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u159_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u159_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u159_s5_p2_opt1_1", "Merumuskan / menyusun", "", R.drawable.art_edu_author, true)
        )
    ),

    Exercise(
        id = "u159_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "控制",
        targetPinyin = "kòngzhì",
        targetTranslation = "Mengendalikan / kontrol",
        correctAnswer = "Mengendalikan / kontrol",
        audioToSpeak = "控制",
        pictureOptions = listOf(
            PictureOption("u159_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u159_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u159_s5_p2_opt2_1", "Mengendalikan / kontrol", "", R.drawable.art_nature_bird, true),
            PictureOption("u159_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u159_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制度",
        targetPinyin = "zhìdù",
        targetTranslation = "Sistem / aturan",
        correctAnswer = "Sistem / aturan",
        audioToSpeak = "制度",
        pictureOptions = listOf(
            PictureOption("u159_s5_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u159_s5_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u159_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u159_s5_p2_q3_pc1_opt2", "Sistem / aturan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u159_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s5_p2_m3_1", "制度", "zhìdù", "Sistem / aturan"),
            MatchPairItem("u159_s5_p2_m3_2", "制订", "zhìdìng", "Merumuskan / menyusun"),
            MatchPairItem("u159_s5_p2_m3_3", "控制", "kòngzhì", "Mengendalikan / kontrol")
        )
    ),

    Exercise(
        id = "u159_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merumuskan / menyusun",
        sentenceWithBlank = "制订 (________)",
        targetHanzi = "制订",
        targetPinyin = "zhìdìng",
        correctAnswer = "zhiding",
        keyboardKeys = listOf("z", "h", "i", "d", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "制订"
    ),

    Exercise(
        id = "u159_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengendalikan / kontrol",
        sentenceWithBlank = "控制 (________)",
        targetHanzi = "控制",
        targetPinyin = "kòngzhì",
        correctAnswer = "kongzhi",
        keyboardKeys = listOf("k", "o", "n", "g", "z", "h", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "控制"
    ),

    Exercise(
        id = "u159_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 公司 都 有 自己的 制度。",
        targetPinyin = "Měigè gōngsī dōu yǒu zìjǐde zhìdù.",
        targetTranslation = "Setiap perusahaan punya aturannya sendiri.",
        correctAnswer = "Setiap perusahaan punya aturannya sendiri.",
        audioToSpeak = "每个公司都有自己的制度。",
        options = listOf(
            "Setiap perusahaan punya aturannya sendiri.",
            "Produk ini sangat bagus.",
            "Kami menyediakan layanan bermutu tinggi.",
            "Kualitas produk toko ini sangat bagus."
        )
    ),

    Exercise(
        id = "u159_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 学会 控制 自己的 情绪。",
        targetPinyin = "Wǒmen yào xuéhuì kòngzhì zìjǐde qíngxù.",
        targetTranslation = "Kita harus belajar mengendalikan emosi diri sendiri.",
        correctAnswer = "Kita harus belajar mengendalikan emosi diri sendiri.",
        illustrationRes = 0,
        audioToSpeak = "我们要学会控制自己的情绪。",
        options = listOf(
            "Kita harus belajar mengendalikan emosi diri sendiri.",
            "Setiap perusahaan punya aturannya sendiri.",
            "Di sini tidak ada batasan usia.",
            "Masa depan akan lebih baik."
        )
    ),

    Exercise(
        id = "u159_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap perusahaan punya aturannya sendiri.",
        targetHanzi = "每个 公司 都 有 自己的 制度。",
        targetPinyin = "Měigè gōngsī dōu yǒu zìjǐde zhìdù.",
        wordChips = listOf("有:yǒu", "公司:gōngsī", "都:dōu", "制度。:zhìdù.", "每个:Měigè", "自己的:zìjǐde"),
        correctAnswer = "每个,公司,都,有,自己的,制度。",
        illustrationRes = 0,
        audioToSpeak = "每个公司都有自己的制度。"
    ),

    Exercise(
        id = "u159_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus belajar mengendalikan emosi diri sendiri.",
        targetHanzi = "我们 要 学会 控制 自己的 情绪。",
        targetPinyin = "Wǒmen yào xuéhuì kòngzhì zìjǐde qíngxù.",
        wordChips = listOf("控制:kòngzhì", "我们:Wǒmen", "自己的:zìjǐde", "学会:xuéhuì", "情绪。:qíngxù.", "要:yào"),
        correctAnswer = "我们,要,学会,控制,自己的,情绪。",
        audioToSpeak = "我们要学会控制自己的情绪。"
    )
)
