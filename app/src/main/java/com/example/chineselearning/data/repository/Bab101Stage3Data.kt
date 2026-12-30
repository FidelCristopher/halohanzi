package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage3Part1Exercises = listOf(
    Exercise(
        id = "u101_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请等我三十秒。",
        targetPinyin = "Qǐng děng wǒ sānshí miǎo.",
        targetTranslation = "Tolong tunggu aku tiga puluh detik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("秒。:miǎo.", "等:děng", "三十:sānshí", "我:wǒ", "请:Qǐng"),
        correctAnswer = "请,等,我,三十,秒。",
        audioToSpeak = "请等我三十秒。"
    ),
    Exercise(
        id = "u101_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夜深了，快睡吧。",
        targetPinyin = "Yè shēn le, kuài shuìba.",
        targetTranslation = "Malam sudah larut, cepat tidur.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("快:kuài", "睡吧。:shuìba.", "深:shēn", "夜:Yè", "了，:le,"),
        correctAnswer = "夜,深,了，,快,睡吧。",
        audioToSpeak = "夜深了，快睡吧。"
    ),
    Exercise(
        id = "u101_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请等我三十秒。",
        targetPinyin = "Qǐng děng wǒ sānshí miǎo.",
        targetTranslation = "Tolong tunggu aku tiga puluh detik.",
        sentenceWithBlank = "____ 等 我 三十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "秒。:miǎo.", "等:děng", "三十:sānshí"),
        correctAnswer = "请,秒。",
        audioToSpeak = "请等我三十秒。"
    ),
    Exercise(
        id = "u101_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夜深了，快睡吧。",
        targetPinyin = "Yè shēn le, kuài shuìba.",
        targetTranslation = "Malam sudah larut, cepat tidur.",
        sentenceWithBlank = "____ 深 了， 快 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夜:Yè", "睡吧。:shuìba.", "快:kuài", "深:shēn"),
        correctAnswer = "夜,睡吧。",
        audioToSpeak = "夜深了，快睡吧。"
    ),
    Exercise(
        id = "u101_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秒",
        targetPinyin = "miǎo",
        targetTranslation = "Detik",
        correctAnswer = "Detik",
        audioToSpeak = "秒",
        pictureOptions = listOf(
            PictureOption("u101_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u101_s3_p1_opt1_1", "Detik", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u101_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u101_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜",
        targetPinyin = "yè",
        targetTranslation = "Malam",
        correctAnswer = "Malam",
        audioToSpeak = "夜",
        pictureOptions = listOf(
            PictureOption("u101_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u101_s3_p1_opt2_1", "Malam", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u101_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u101_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暂时",
        targetPinyin = "zànshí",
        targetTranslation = "Sementara",
        correctAnswer = "Sementara",
        audioToSpeak = "暂时",
        pictureOptions = listOf(
            PictureOption("u101_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s3_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u101_s3_p1_q3_pc1_opt1", "Sementara", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s3_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u101_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s3_p1_m3_1", "秒", "miǎo", "Detik"),
            MatchPairItem("u101_s3_p1_m3_2", "夜", "yè", "Malam"),
            MatchPairItem("u101_s3_p1_m3_3", "暂时", "zànshí", "Sementara")
        )
    ),

    Exercise(
        id = "u101_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Detik",
        sentenceWithBlank = "秒 (________)",
        targetHanzi = "秒",
        targetPinyin = "miǎo",
        correctAnswer = "miao",
        keyboardKeys = listOf("m", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "秒"
    ),

    Exercise(
        id = "u101_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Malam",
        sentenceWithBlank = "夜 (________)",
        targetHanzi = "夜",
        targetPinyin = "yè",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "夜"
    ),

    Exercise(
        id = "u101_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 等 我 三十 秒。",
        targetPinyin = "Qǐng děng wǒ sānshí miǎo.",
        targetTranslation = "Tolong tunggu aku tiga puluh detik.",
        correctAnswer = "Tolong tunggu aku tiga puluh detik.",
        audioToSpeak = "请等我三十秒。",
        options = listOf(
            "Tolong tunggu aku tiga puluh detik.",
            "Kalau ada waktu luang, mainlah ke rumahku.",
            "Malam sudah larut, cepat tidur.",
            "Untuk sementara aku tinggal di rumah teman."
        )
    ),

    Exercise(
        id = "u101_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夜 深 了， 快 睡吧。",
        targetPinyin = "Yè shēn le, kuài shuìba.",
        targetTranslation = "Malam sudah larut, cepat tidur.",
        correctAnswer = "Malam sudah larut, cepat tidur.",
        illustrationRes = 0,
        audioToSpeak = "夜深了，快睡吧。",
        options = listOf(
            "Malam sudah larut, cepat tidur.",
            "Aku akan mengingatmu selamanya.",
            "Di luar masih saja turun hujan.",
            "Sudah pukul sepuluh, dia masih bekerja."
        )
    ),

    Exercise(
        id = "u101_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tunggu aku tiga puluh detik.",
        targetHanzi = "请 等 我 三十 秒。",
        targetPinyin = "Qǐng děng wǒ sānshí miǎo.",
        wordChips = listOf("秒。:miǎo.", "等:děng", "三十:sānshí", "我:wǒ", "请:Qǐng"),
        correctAnswer = "请,等,我,三十,秒。",
        illustrationRes = 0,
        audioToSpeak = "请等我三十秒。"
    ),

    Exercise(
        id = "u101_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam sudah larut, cepat tidur.",
        targetHanzi = "夜 深 了， 快 睡吧。",
        targetPinyin = "Yè shēn le, kuài shuìba.",
        wordChips = listOf("快:kuài", "睡吧。:shuìba.", "深:shēn", "夜:Yè", "了，:le,"),
        correctAnswer = "夜,深,了，,快,睡吧。",
        audioToSpeak = "夜深了，快睡吧。"
    )
)

val bab101Stage3Part2Exercises = listOf(
    Exercise(
        id = "u101_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜",
        targetPinyin = "yè",
        targetTranslation = "Malam",
        correctAnswer = "Malam",
        audioToSpeak = "夜",
        pictureOptions = listOf(
            PictureOption("u101_s3_p2_opt1_1", "Malam", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u101_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u101_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u101_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暂时",
        targetPinyin = "zànshí",
        targetTranslation = "Sementara",
        correctAnswer = "Sementara",
        audioToSpeak = "暂时",
        pictureOptions = listOf(
            PictureOption("u101_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u101_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u101_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s3_p2_opt2_1", "Sementara", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u101_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秒",
        targetPinyin = "miǎo",
        targetTranslation = "Detik",
        correctAnswer = "Detik",
        audioToSpeak = "秒",
        pictureOptions = listOf(
            PictureOption("u101_s3_p2_q3_pc1_opt1", "Detik", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u101_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u101_s3_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u101_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s3_p2_m3_1", "秒", "miǎo", "Detik"),
            MatchPairItem("u101_s3_p2_m3_2", "夜", "yè", "Malam"),
            MatchPairItem("u101_s3_p2_m3_3", "暂时", "zànshí", "Sementara")
        )
    ),

    Exercise(
        id = "u101_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Malam",
        sentenceWithBlank = "夜 (________)",
        targetHanzi = "夜",
        targetPinyin = "yè",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "夜"
    ),

    Exercise(
        id = "u101_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sementara",
        sentenceWithBlank = "暂时 (________)",
        targetHanzi = "暂时",
        targetPinyin = "zànshí",
        correctAnswer = "zanshi",
        keyboardKeys = listOf("z", "a", "n", "s", "h", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "暂时"
    ),

    Exercise(
        id = "u101_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 暂时 住 在 朋友 家。",
        targetPinyin = "Wǒ zànshí zhù zài péngyou jiā.",
        targetTranslation = "Untuk sementara aku tinggal di rumah teman.",
        correctAnswer = "Untuk sementara aku tinggal di rumah teman.",
        audioToSpeak = "我暂时住在朋友家。",
        options = listOf(
            "Untuk sementara aku tinggal di rumah teman.",
            "Tolong tunggu aku tiga puluh detik.",
            "Malam sudah larut, cepat tidur.",
            "Semalam hujan turun semalaman penuh."
        )
    ),

    Exercise(
        id = "u101_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "昨晚 下 了 一 夜的 雨。",
        targetPinyin = "Zuówǎn xià le yí yède yǔ.",
        targetTranslation = "Semalam hujan turun semalaman penuh.",
        correctAnswer = "Semalam hujan turun semalaman penuh.",
        illustrationRes = 0,
        audioToSpeak = "昨晚下了一夜的雨。",
        options = listOf(
            "Semalam hujan turun semalaman penuh.",
            "Di luar masih saja turun hujan.",
            "Sudah pukul sepuluh, dia masih bekerja.",
            "Kita selamanya adalah teman baik."
        )
    ),

    Exercise(
        id = "u101_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untuk sementara aku tinggal di rumah teman.",
        targetHanzi = "我 暂时 住 在 朋友 家。",
        targetPinyin = "Wǒ zànshí zhù zài péngyou jiā.",
        wordChips = listOf("暂时:zànshí", "家。:jiā.", "朋友:péngyou", "在:zài", "住:zhù", "我:Wǒ"),
        correctAnswer = "我,暂时,住,在,朋友,家。",
        illustrationRes = 0,
        audioToSpeak = "我暂时住在朋友家。"
    ),

    Exercise(
        id = "u101_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semalam hujan turun semalaman penuh.",
        targetHanzi = "昨晚 下 了 一 夜的 雨。",
        targetPinyin = "Zuówǎn xià le yí yède yǔ.",
        wordChips = listOf("一:yí", "夜的:yède", "下:xià", "昨晚:Zuówǎn", "了:le", "雨。:yǔ."),
        correctAnswer = "昨晚,下,了,一,夜的,雨。",
        audioToSpeak = "昨晚下了一夜的雨。"
    )
)
