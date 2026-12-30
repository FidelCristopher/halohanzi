package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab75Stage6Part1Exercises = listOf(
    Exercise(
        id = "u75_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的经验很丰富。",
        targetPinyin = "Tāde jīngyàn hěn fēngfù.",
        targetTranslation = "Pengalamannya sangat kaya.",
        dialogueSpeakerText = "我们赶上火车了。",
        dialogueSpeakerPinyin = "Wǒmen gǎnshàng huǒchē le.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他的:Tāde", "丰富。:fēngfù.", "很:hěn", "经验:jīngyàn"),
        correctAnswer = "他的,经验,很,丰富。",
        audioToSpeak = "他的经验很丰富。"
    ),
    Exercise(
        id = "u75_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们赶上火车了。",
        targetPinyin = "Wǒmen gǎnshàng huǒchē le.",
        targetTranslation = "Kita berhasil mengejar kereta.",
        dialogueSpeakerText = "他的经验很丰富。",
        dialogueSpeakerPinyin = "Tāde jīngyàn hěn fēngfù.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("火车:huǒchē", "我们:Wǒmen", "了。:le.", "赶上:gǎnshàng"),
        correctAnswer = "我们,赶上,火车,了。",
        audioToSpeak = "我们赶上火车了。"
    ),
    Exercise(
        id = "u75_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的经验很丰富。",
        targetPinyin = "Tāde jīngyàn hěn fēngfù.",
        targetTranslation = "Pengalamannya sangat kaya.",
        sentenceWithBlank = "____ 经验 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "丰富。:fēngfù.", "很:hěn", "经验:jīngyàn"),
        correctAnswer = "他的,丰富。",
        audioToSpeak = "他的经验很丰富。"
    ),
    Exercise(
        id = "u75_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们赶上火车了。",
        targetPinyin = "Wǒmen gǎnshàng huǒchē le.",
        targetTranslation = "Kita berhasil mengejar kereta.",
        sentenceWithBlank = "____ 赶上 火车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "了。:le.", "火车:huǒchē", "赶上:gǎnshàng"),
        correctAnswer = "我们,了。",
        audioToSpeak = "我们赶上火车了。"
    ),
    Exercise(
        id = "u75_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丰富",
        targetPinyin = "fēngfù",
        targetTranslation = "Kaya / berlimpah",
        correctAnswer = "Kaya / berlimpah",
        audioToSpeak = "丰富",
        pictureOptions = listOf(
            PictureOption("u75_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u75_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u75_s6_p1_opt1_1", "Kaya / berlimpah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u75_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u75_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少见",
        targetPinyin = "shǎojiàn",
        targetTranslation = "Langka / jarang ditemui",
        correctAnswer = "Langka / jarang ditemui",
        audioToSpeak = "少见",
        pictureOptions = listOf(
            PictureOption("u75_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u75_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u75_s6_p1_opt2_1", "Langka / jarang ditemui", "", R.drawable.art_person_murid, true),
            PictureOption("u75_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u75_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶上",
        targetPinyin = "gǎnshàng",
        targetTranslation = "Mengejar / bertepatan",
        correctAnswer = "Mengejar / bertepatan",
        audioToSpeak = "赶上",
        pictureOptions = listOf(
            PictureOption("u75_s6_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u75_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u75_s6_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u75_s6_p1_q3_pc1_opt1", "Mengejar / bertepatan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u75_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s6_p1_m3_1", "丰富", "fēngfù", "Kaya / berlimpah"),
            MatchPairItem("u75_s6_p1_m3_2", "少见", "shǎojiàn", "Langka / jarang ditemui"),
            MatchPairItem("u75_s6_p1_m3_3", "赶上", "gǎnshàng", "Mengejar / bertepatan")
        )
    ),

    Exercise(
        id = "u75_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kaya / berlimpah",
        sentenceWithBlank = "丰富 (________)",
        targetHanzi = "丰富",
        targetPinyin = "fēngfù",
        correctAnswer = "fengfu",
        keyboardKeys = listOf("f", "e", "n", "g", "u", "a", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "丰富"
    ),

    Exercise(
        id = "u75_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langka / jarang ditemui",
        sentenceWithBlank = "少见 (________)",
        targetHanzi = "少见",
        targetPinyin = "shǎojiàn",
        correctAnswer = "shaojian",
        keyboardKeys = listOf("s", "h", "a", "o", "j", "i", "n", "e", "u", "g", "t", "l"),
        audioToSpeak = "少见"
    ),

    Exercise(
        id = "u75_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他的 经验 很 丰富。",
        targetPinyin = "Tāde jīngyàn hěn fēngfù.",
        targetTranslation = "Pengalamannya sangat kaya.",
        correctAnswer = "Pengalamannya sangat kaya.",
        audioToSpeak = "他的经验很丰富。",
        options = listOf(
            "Pengalamannya sangat kaya.",
            "Harganya turun cukup banyak.",
            "Perusahaan sedang mencari cara untuk menurunkan biaya.",
            "Beberapa hari terakhir suhu turun dengan jelas."
        )
    ),

    Exercise(
        id = "u75_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 赶上 火车 了。",
        targetPinyin = "Wǒmen gǎnshàng huǒchē le.",
        targetTranslation = "Kita berhasil mengejar kereta.",
        correctAnswer = "Kita berhasil mengejar kereta.",
        illustrationRes = 0,
        audioToSpeak = "我们赶上火车了。",
        options = listOf(
            "Kita berhasil mengejar kereta.",
            "Pengalamannya sangat kaya.",
            "Tumbuhan jenis ini sangat langka di sini.",
            "Isi acara akhir pekan sangat beragam."
        )
    ),

    Exercise(
        id = "u75_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengalamannya sangat kaya.",
        targetHanzi = "他的 经验 很 丰富。",
        targetPinyin = "Tāde jīngyàn hěn fēngfù.",
        wordChips = listOf("他的:Tāde", "丰富。:fēngfù.", "很:hěn", "经验:jīngyàn"),
        correctAnswer = "他的,经验,很,丰富。",
        illustrationRes = 0,
        audioToSpeak = "他的经验很丰富。"
    ),

    Exercise(
        id = "u75_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita berhasil mengejar kereta.",
        targetHanzi = "我们 赶上 火车 了。",
        targetPinyin = "Wǒmen gǎnshàng huǒchē le.",
        wordChips = listOf("火车:huǒchē", "我们:Wǒmen", "了。:le.", "赶上:gǎnshàng"),
        correctAnswer = "我们,赶上,火车,了。",
        audioToSpeak = "我们赶上火车了。"
    )
)

val bab75Stage6Part2Exercises = listOf(
    Exercise(
        id = "u75_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少见",
        targetPinyin = "shǎojiàn",
        targetTranslation = "Langka / jarang ditemui",
        correctAnswer = "Langka / jarang ditemui",
        audioToSpeak = "少见",
        pictureOptions = listOf(
            PictureOption("u75_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u75_s6_p2_opt1_1", "Langka / jarang ditemui", "", R.drawable.art_person_murid, true),
            PictureOption("u75_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u75_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u75_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶上",
        targetPinyin = "gǎnshàng",
        targetTranslation = "Mengejar / bertepatan",
        correctAnswer = "Mengejar / bertepatan",
        audioToSpeak = "赶上",
        pictureOptions = listOf(
            PictureOption("u75_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u75_s6_p2_opt2_1", "Mengejar / bertepatan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u75_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u75_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u75_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丰富",
        targetPinyin = "fēngfù",
        targetTranslation = "Kaya / berlimpah",
        correctAnswer = "Kaya / berlimpah",
        audioToSpeak = "丰富",
        pictureOptions = listOf(
            PictureOption("u75_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u75_s6_p2_q3_pc1_opt2", "Kaya / berlimpah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u75_s6_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u75_s6_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u75_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s6_p2_m3_1", "丰富", "fēngfù", "Kaya / berlimpah"),
            MatchPairItem("u75_s6_p2_m3_2", "少见", "shǎojiàn", "Langka / jarang ditemui"),
            MatchPairItem("u75_s6_p2_m3_3", "赶上", "gǎnshàng", "Mengejar / bertepatan")
        )
    ),

    Exercise(
        id = "u75_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langka / jarang ditemui",
        sentenceWithBlank = "少见 (________)",
        targetHanzi = "少见",
        targetPinyin = "shǎojiàn",
        correctAnswer = "shaojian",
        keyboardKeys = listOf("s", "h", "a", "o", "j", "i", "n", "e", "u", "g", "t", "l"),
        audioToSpeak = "少见"
    ),

    Exercise(
        id = "u75_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengejar / bertepatan",
        sentenceWithBlank = "赶上 (________)",
        targetHanzi = "赶上",
        targetPinyin = "gǎnshàng",
        correctAnswer = "ganshang",
        keyboardKeys = listOf("g", "a", "n", "s", "h", "e", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "赶上"
    ),

    Exercise(
        id = "u75_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 植物 在 这里 非常 少见。",
        targetPinyin = "Zhèzhǒng zhíwù zài zhèlǐ fēicháng shǎojiàn.",
        targetTranslation = "Tumbuhan jenis ini sangat langka di sini.",
        correctAnswer = "Tumbuhan jenis ini sangat langka di sini.",
        audioToSpeak = "这种植物在这里非常少见。",
        options = listOf(
            "Tumbuhan jenis ini sangat langka di sini.",
            "Perusahaan sedang mencari cara untuk menurunkan biaya.",
            "Beberapa hari terakhir suhu turun dengan jelas.",
            "Sepuluh dikurangi tiga sama dengan tujuh."
        )
    ),

    Exercise(
        id = "u75_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 的 活动 内容 非常 丰富。",
        targetPinyin = "Zhōumò de huódòng nèiróng fēicháng fēngfù.",
        targetTranslation = "Isi acara akhir pekan sangat beragam.",
        correctAnswer = "Isi acara akhir pekan sangat beragam.",
        illustrationRes = 0,
        audioToSpeak = "周末的活动内容非常丰富。",
        options = listOf(
            "Isi acara akhir pekan sangat beragam.",
            "Kita berhasil mengejar kereta.",
            "Tumbuhan jenis ini sangat langka di sini.",
            "Selesai dalam tiga hari."
        )
    ),

    Exercise(
        id = "u75_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tumbuhan jenis ini sangat langka di sini.",
        targetHanzi = "这种 植物 在 这里 非常 少见。",
        targetPinyin = "Zhèzhǒng zhíwù zài zhèlǐ fēicháng shǎojiàn.",
        wordChips = listOf("这里:zhèlǐ", "植物:zhíwù", "这种:Zhèzhǒng", "非常:fēicháng", "少见。:shǎojiàn.", "在:zài"),
        correctAnswer = "这种,植物,在,这里,非常,少见。",
        illustrationRes = 0,
        audioToSpeak = "这种植物在这里非常少见。"
    ),

    Exercise(
        id = "u75_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Isi acara akhir pekan sangat beragam.",
        targetHanzi = "周末 的 活动 内容 非常 丰富。",
        targetPinyin = "Zhōumò de huódòng nèiróng fēicháng fēngfù.",
        wordChips = listOf("周末:Zhōumò", "的:de", "活动:huódòng", "非常:fēicháng", "内容:nèiróng", "丰富。:fēngfù."),
        correctAnswer = "周末,的,活动,内容,非常,丰富。",
        audioToSpeak = "周末的活动内容非常丰富。"
    )
)
