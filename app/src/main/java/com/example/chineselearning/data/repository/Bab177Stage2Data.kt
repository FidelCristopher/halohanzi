package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage2Part1Exercises = listOf(
    Exercise(
        id = "u177_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "最近菜价上涨了。",
        targetPinyin = "Zuìjìn càijià shàngzhǎng le.",
        targetTranslation = "Belakangan ini harga sayur naik.",
        dialogueSpeakerText = "太阳慢慢升起来。",
        dialogueSpeakerPinyin = "Tàiyáng mànmàn shēng qǐlái.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("菜价:càijià", "了。:le.", "上涨:shàngzhǎng", "最近:Zuìjìn"),
        correctAnswer = "最近,菜价,上涨,了。",
        audioToSpeak = "最近菜价上涨了。"
    ),
    Exercise(
        id = "u177_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "太阳慢慢升起来。",
        targetPinyin = "Tàiyáng mànmàn shēng qǐlái.",
        targetTranslation = "Matahari perlahan terbit.",
        dialogueSpeakerText = "最近菜价上涨了。",
        dialogueSpeakerPinyin = "Zuìjìn càijià shàngzhǎng le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("起来。:qǐlái.", "升:shēng", "太阳:Tàiyáng", "慢慢:mànmàn"),
        correctAnswer = "太阳,慢慢,升,起来。",
        audioToSpeak = "太阳慢慢升起来。"
    ),
    Exercise(
        id = "u177_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "最近菜价上涨了。",
        targetPinyin = "Zuìjìn càijià shàngzhǎng le.",
        targetTranslation = "Belakangan ini harga sayur naik.",
        sentenceWithBlank = "____ 菜价 上涨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("最近:Zuìjìn", "了。:le.", "菜价:càijià", "上涨:shàngzhǎng"),
        correctAnswer = "最近,了。",
        audioToSpeak = "最近菜价上涨了。"
    ),
    Exercise(
        id = "u177_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "太阳慢慢升起来。",
        targetPinyin = "Tàiyáng mànmàn shēng qǐlái.",
        targetTranslation = "Matahari perlahan terbit.",
        sentenceWithBlank = "____ 慢慢 升 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("太阳:Tàiyáng", "起来。:qǐlái.", "升:shēng", "慢慢:mànmàn"),
        correctAnswer = "太阳,起来。",
        audioToSpeak = "太阳慢慢升起来。"
    ),
    Exercise(
        id = "u177_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上涨",
        targetPinyin = "shàngzhǎng",
        targetTranslation = "naik, meningkat",
        correctAnswer = "naik, meningkat",
        audioToSpeak = "上涨",
        pictureOptions = listOf(
            PictureOption("u177_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u177_s2_p1_opt1_1", "naik, meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u177_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u177_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升",
        targetPinyin = "shēng",
        targetTranslation = "naik, meningkat",
        correctAnswer = "naik, meningkat",
        audioToSpeak = "升",
        pictureOptions = listOf(
            PictureOption("u177_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u177_s2_p1_opt2_1", "naik, meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u177_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u177_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u177_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增",
        targetPinyin = "zēng",
        targetTranslation = "bertambah, meningkat",
        correctAnswer = "bertambah, meningkat",
        audioToSpeak = "增",
        pictureOptions = listOf(
            PictureOption("u177_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u177_s2_p1_q3_pc1_opt1", "bertambah, meningkat", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u177_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u177_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u177_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s2_p1_m3_1", "上涨", "shàngzhǎng", "naik, meningkat"),
            MatchPairItem("u177_s2_p1_m3_2", "升", "shēng", "naik, meningkat"),
            MatchPairItem("u177_s2_p1_m3_3", "增", "zēng", "bertambah, meningkat")
        )
    ),

    Exercise(
        id = "u177_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik, meningkat",
        sentenceWithBlank = "上涨 (________)",
        targetHanzi = "上涨",
        targetPinyin = "shàngzhǎng",
        correctAnswer = "shangzhang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "z", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "上涨"
    ),

    Exercise(
        id = "u177_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik, meningkat",
        sentenceWithBlank = "升 (________)",
        targetHanzi = "升",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "升"
    ),

    Exercise(
        id = "u177_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 菜价 上涨 了。",
        targetPinyin = "Zuìjìn càijià shàngzhǎng le.",
        targetTranslation = "Belakangan ini harga sayur naik.",
        correctAnswer = "Belakangan ini harga sayur naik.",
        audioToSpeak = "最近菜价上涨了。",
        options = listOf(
            "Belakangan ini harga sayur naik.",
            "Tahun ini jumlah siswa bertambah cukup banyak.",
            "Harga rumah di sini terus meningkat.",
            "Cuaca mulai membaik."
        )
    ),

    Exercise(
        id = "u177_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "太阳 慢慢 升 起来。",
        targetPinyin = "Tàiyáng mànmàn shēng qǐlái.",
        targetTranslation = "Matahari perlahan terbit.",
        correctAnswer = "Matahari perlahan terbit.",
        illustrationRes = 0,
        audioToSpeak = "太阳慢慢升起来。",
        options = listOf(
            "Matahari perlahan terbit.",
            "Situasi sekarang sangat baik.",
            "Ini adalah tren baru di masa depan.",
            "Kesehatan kakek sudah membaik."
        )
    ),

    Exercise(
        id = "u177_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belakangan ini harga sayur naik.",
        targetHanzi = "最近 菜价 上涨 了。",
        targetPinyin = "Zuìjìn càijià shàngzhǎng le.",
        wordChips = listOf("菜价:càijià", "了。:le.", "上涨:shàngzhǎng", "最近:Zuìjìn"),
        correctAnswer = "最近,菜价,上涨,了。",
        illustrationRes = 0,
        audioToSpeak = "最近菜价上涨了。"
    ),

    Exercise(
        id = "u177_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matahari perlahan terbit.",
        targetHanzi = "太阳 慢慢 升 起来。",
        targetPinyin = "Tàiyáng mànmàn shēng qǐlái.",
        wordChips = listOf("起来。:qǐlái.", "升:shēng", "太阳:Tàiyáng", "慢慢:mànmàn"),
        correctAnswer = "太阳,慢慢,升,起来。",
        audioToSpeak = "太阳慢慢升起来。"
    )
)

val bab177Stage2Part2Exercises = listOf(
    Exercise(
        id = "u177_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升",
        targetPinyin = "shēng",
        targetTranslation = "naik, meningkat",
        correctAnswer = "naik, meningkat",
        audioToSpeak = "升",
        pictureOptions = listOf(
            PictureOption("u177_s2_p2_opt1_1", "naik, meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u177_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u177_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u177_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u177_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增",
        targetPinyin = "zēng",
        targetTranslation = "bertambah, meningkat",
        correctAnswer = "bertambah, meningkat",
        audioToSpeak = "增",
        pictureOptions = listOf(
            PictureOption("u177_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u177_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u177_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u177_s2_p2_opt2_1", "bertambah, meningkat", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u177_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上涨",
        targetPinyin = "shàngzhǎng",
        targetTranslation = "naik, meningkat",
        correctAnswer = "naik, meningkat",
        audioToSpeak = "上涨",
        pictureOptions = listOf(
            PictureOption("u177_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u177_s2_p2_q3_pc1_opt3", "naik, meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u177_s2_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s2_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u177_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s2_p2_m3_1", "上涨", "shàngzhǎng", "naik, meningkat"),
            MatchPairItem("u177_s2_p2_m3_2", "升", "shēng", "naik, meningkat"),
            MatchPairItem("u177_s2_p2_m3_3", "增", "zēng", "bertambah, meningkat")
        )
    ),

    Exercise(
        id = "u177_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik, meningkat",
        sentenceWithBlank = "升 (________)",
        targetHanzi = "升",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "升"
    ),

    Exercise(
        id = "u177_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertambah, meningkat",
        sentenceWithBlank = "增 (________)",
        targetHanzi = "增",
        targetPinyin = "zēng",
        correctAnswer = "zeng",
        keyboardKeys = listOf("z", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "增"
    ),

    Exercise(
        id = "u177_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 学生 人数 增 了 不少。",
        targetPinyin = "Jīnnián xuésheng rénshù zēng le bùshǎo.",
        targetTranslation = "Tahun ini jumlah siswa bertambah cukup banyak.",
        correctAnswer = "Tahun ini jumlah siswa bertambah cukup banyak.",
        audioToSpeak = "今年学生人数增了不少。",
        options = listOf(
            "Tahun ini jumlah siswa bertambah cukup banyak.",
            "Harga rumah di sini terus meningkat.",
            "Cuaca mulai membaik.",
            "Situasi sekarang sangat baik."
        )
    ),

    Exercise(
        id = "u177_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 的 房价 一直 在 上涨。",
        targetPinyin = "Zhèlǐ de fángjià yìzhí zài shàngzhǎng.",
        targetTranslation = "Harga rumah di sini terus meningkat.",
        correctAnswer = "Harga rumah di sini terus meningkat.",
        illustrationRes = 0,
        audioToSpeak = "这里的房价一直在上涨。",
        options = listOf(
            "Harga rumah di sini terus meningkat.",
            "Ini adalah tren baru di masa depan.",
            "Kesehatan kakek sudah membaik.",
            "Perusahaan meneliti dan mengembangkan produk baru."
        )
    ),

    Exercise(
        id = "u177_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini jumlah siswa bertambah cukup banyak.",
        targetHanzi = "今年 学生 人数 增 了 不少。",
        targetPinyin = "Jīnnián xuésheng rénshù zēng le bùshǎo.",
        wordChips = listOf("了:le", "不少。:bùshǎo.", "增:zēng", "人数:rénshù", "学生:xuésheng", "今年:Jīnnián"),
        correctAnswer = "今年,学生,人数,增,了,不少。",
        illustrationRes = 0,
        audioToSpeak = "今年学生人数增了不少。"
    ),

    Exercise(
        id = "u177_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga rumah di sini terus meningkat.",
        targetHanzi = "这里 的 房价 一直 在 上涨。",
        targetPinyin = "Zhèlǐ de fángjià yìzhí zài shàngzhǎng.",
        wordChips = listOf("这里:Zhèlǐ", "房价:fángjià", "的:de", "在:zài", "上涨。:shàngzhǎng.", "一直:yìzhí"),
        correctAnswer = "这里,的,房价,一直,在,上涨。",
        audioToSpeak = "这里的房价一直在上涨。"
    )
)
