package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab71Stage3Part1Exercises = listOf(
    Exercise(
        id = "u71_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "费用",
        targetPinyin = "fèiyong",
        targetTranslation = "Biaya / pengeluaran",
        correctAnswer = "Biaya / pengeluaran",
        audioToSpeak = "费用",
        pictureOptions = listOf(
            PictureOption("u71_s3_p1_opt1_1", "Biaya / pengeluaran", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u71_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u71_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u71_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u71_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收费",
        targetPinyin = "shōufèi",
        targetTranslation = "Memungut biaya",
        correctAnswer = "Memungut biaya",
        audioToSpeak = "收费",
        pictureOptions = listOf(
            PictureOption("u71_s3_p1_opt2_1", "Memungut biaya", "", R.drawable.art_hobby_painting, true),
            PictureOption("u71_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u71_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u71_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u71_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s3_p1_m3_1", "费用", "fèiyong", "Biaya / pengeluaran"),
            MatchPairItem("u71_s3_p1_m3_2", "收费", "shōufèi", "Memungut biaya"),
            MatchPairItem("u71_s3_p1_m3_3", "免费", "miǎnfèi", "Gratis")
        )
    ),

    Exercise(
        id = "u71_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biaya / pengeluaran",
        sentenceWithBlank = "费用 (________)",
        targetHanzi = "费用",
        targetPinyin = "fèiyong",
        correctAnswer = "feiyong",
        keyboardKeys = listOf("f", "e", "i", "y", "o", "n", "g", "a", "u", "h", "s", "t"),
        audioToSpeak = "费用"
    ),

    Exercise(
        id = "u71_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memungut biaya",
        sentenceWithBlank = "收费 (________)",
        targetHanzi = "收费",
        targetPinyin = "shōufèi",
        correctAnswer = "shoufei",
        keyboardKeys = listOf("s", "h", "o", "u", "f", "e", "i", "a", "n", "g", "t", "l"),
        audioToSpeak = "收费"
    ),

    Exercise(
        id = "u71_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 停车 免费。",
        targetPinyin = "Zhèlǐ tíngchē miǎnfèi.",
        targetTranslation = "Parkir di sini gratis.",
        correctAnswer = "Parkir di sini gratis.",
        audioToSpeak = "这里停车免费。",
        options = listOf(
            "Parkir di sini gratis.",
            "Pakaian di toko ini sedang diskon.",
            "Layanan ini berbayar.",
            "Biaya perjalanan kali ini tidak tinggi."
        )
    ),

    Exercise(
        id = "u71_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这项 服务 要 收费。",
        targetPinyin = "Zhèxiàng fúwù yào shōufèi.",
        targetTranslation = "Layanan ini berbayar.",
        correctAnswer = "Layanan ini berbayar.",
        illustrationRes = 0,
        audioToSpeak = "这项服务要收费。",
        options = listOf(
            "Layanan ini berbayar.",
            "Pelayan, tolong bayar tagihannya.",
            "Saya bayar tunai.",
            "Sekarang sedikit orang membawa uang tunai saat keluar."
        )
    ),

    Exercise(
        id = "u71_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Parkir di sini gratis.",
        targetHanzi = "这里 停车 免费。",
        targetPinyin = "Zhèlǐ tíngchē miǎnfèi.",
        wordChips = listOf("这里:Zhèlǐ", "停车:tíngchē", "免费。:miǎnfèi."),
        correctAnswer = "这里,停车,免费。",
        illustrationRes = 0,
        audioToSpeak = "这里停车免费。"
    ),

    Exercise(
        id = "u71_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Layanan ini berbayar.",
        targetHanzi = "这项 服务 要 收费。",
        targetPinyin = "Zhèxiàng fúwù yào shōufèi.",
        wordChips = listOf("这项:Zhèxiàng", "服务:fúwù", "要:yào", "收费。:shōufèi."),
        correctAnswer = "这项,服务,要,收费。",
        audioToSpeak = "这项服务要收费。"
    )
)

val bab71Stage3Part2Exercises = listOf(
    Exercise(
        id = "u71_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收费",
        targetPinyin = "shōufèi",
        targetTranslation = "Memungut biaya",
        correctAnswer = "Memungut biaya",
        audioToSpeak = "收费",
        pictureOptions = listOf(
            PictureOption("u71_s3_p2_opt1_1", "Memungut biaya", "", R.drawable.art_cal_today, true),
            PictureOption("u71_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u71_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u71_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u71_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "免费",
        targetPinyin = "miǎnfèi",
        targetTranslation = "Gratis",
        correctAnswer = "Gratis",
        audioToSpeak = "免费",
        pictureOptions = listOf(
            PictureOption("u71_s3_p2_opt2_1", "Gratis", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u71_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u71_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u71_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u71_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s3_p2_m3_1", "费用", "fèiyong", "Biaya / pengeluaran"),
            MatchPairItem("u71_s3_p2_m3_2", "收费", "shōufèi", "Memungut biaya"),
            MatchPairItem("u71_s3_p2_m3_3", "免费", "miǎnfèi", "Gratis")
        )
    ),

    Exercise(
        id = "u71_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memungut biaya",
        sentenceWithBlank = "收费 (________)",
        targetHanzi = "收费",
        targetPinyin = "shōufèi",
        correctAnswer = "shoufei",
        keyboardKeys = listOf("s", "h", "o", "u", "f", "e", "i", "a", "n", "g", "t", "l"),
        audioToSpeak = "收费"
    ),

    Exercise(
        id = "u71_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gratis",
        sentenceWithBlank = "免费 (________)",
        targetHanzi = "免费",
        targetPinyin = "miǎnfèi",
        correctAnswer = "mianfei",
        keyboardKeys = listOf("m", "i", "a", "n", "f", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "免费"
    ),

    Exercise(
        id = "u71_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 旅行 的 费用 不 高。",
        targetPinyin = "Zhècì lǚxíng de fèiyong bù gāo.",
        targetTranslation = "Biaya perjalanan kali ini tidak tinggi.",
        correctAnswer = "Biaya perjalanan kali ini tidak tinggi.",
        audioToSpeak = "这次旅行的费用不高。",
        options = listOf(
            "Biaya perjalanan kali ini tidak tinggi.",
            "Parkir di sini gratis.",
            "Layanan ini berbayar.",
            "Museum dibuka gratis untuk pelajar saat akhir pekan."
        )
    ),

    Exercise(
        id = "u71_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "博物馆 周末 对 学生 免费 开放。",
        targetPinyin = "Bówùguǎn zhōumò duì xuésheng miǎnfèi kāifàng.",
        targetTranslation = "Museum dibuka gratis untuk pelajar saat akhir pekan.",
        correctAnswer = "Museum dibuka gratis untuk pelajar saat akhir pekan.",
        illustrationRes = 0,
        audioToSpeak = "博物馆周末对学生免费开放。",
        options = listOf(
            "Museum dibuka gratis untuk pelajar saat akhir pekan.",
            "Saya bayar tunai.",
            "Sekarang sedikit orang membawa uang tunai saat keluar.",
            "Setelah selesai makan saya pergi membayar di kasir."
        )
    ),

    Exercise(
        id = "u71_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Biaya perjalanan kali ini tidak tinggi.",
        targetHanzi = "这次 旅行 的 费用 不 高。",
        targetPinyin = "Zhècì lǚxíng de fèiyong bù gāo.",
        wordChips = listOf("这次:Zhècì", "旅行:lǚxíng", "的:de", "费用:fèiyong", "不:bù", "高。:gāo."),
        correctAnswer = "这次,旅行,的,费用,不,高。",
        illustrationRes = 0,
        audioToSpeak = "这次旅行的费用不高。"
    ),

    Exercise(
        id = "u71_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Museum dibuka gratis untuk pelajar saat akhir pekan.",
        targetHanzi = "博物馆 周末 对 学生 免费 开放。",
        targetPinyin = "Bówùguǎn zhōumò duì xuésheng miǎnfèi kāifàng.",
        wordChips = listOf("博物馆:Bówùguǎn", "周末:zhōumò", "对:duì", "学生:xuésheng", "免费:miǎnfèi", "开放。:kāifàng."),
        correctAnswer = "博物馆,周末,对,学生,免费,开放。",
        audioToSpeak = "博物馆周末对学生免费开放。"
    )
)
