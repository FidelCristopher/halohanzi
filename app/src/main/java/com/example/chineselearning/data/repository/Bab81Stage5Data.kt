package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage5Part1Exercises = listOf(
    Exercise(
        id = "u81_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "会议推迟了一小时。",
        targetPinyin = "Huìyì tuīchí le yìxiǎoshí.",
        targetTranslation = "Rapat ditunda satu jam.",
        dialogueSpeakerText = "今天的航班取消了。",
        dialogueSpeakerPinyin = "Jīntiānde hángbān qǔxiāo le.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "一小时。:yìxiǎoshí.", "推迟:tuīchí", "会议:Huìyì"),
        correctAnswer = "会议,推迟,了,一小时。",
        audioToSpeak = "会议推迟了一小时。"
    ),
    Exercise(
        id = "u81_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天的航班取消了。",
        targetPinyin = "Jīntiānde hángbān qǔxiāo le.",
        targetTranslation = "Penerbangan hari ini dibatalkan.",
        dialogueSpeakerText = "会议推迟了一小时。",
        dialogueSpeakerPinyin = "Huìyì tuīchí le yìxiǎoshí.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天的:Jīntiānde", "取消:qǔxiāo", "航班:hángbān", "了。:le."),
        correctAnswer = "今天的,航班,取消,了。",
        audioToSpeak = "今天的航班取消了。"
    ),
    Exercise(
        id = "u81_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "会议推迟了一小时。",
        targetPinyin = "Huìyì tuīchí le yìxiǎoshí.",
        targetTranslation = "Rapat ditunda satu jam.",
        sentenceWithBlank = "____ 推迟 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("会议:Huìyì", "一小时。:yìxiǎoshí.", "了:le", "推迟:tuīchí"),
        correctAnswer = "会议,一小时。",
        audioToSpeak = "会议推迟了一小时。"
    ),
    Exercise(
        id = "u81_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天的航班取消了。",
        targetPinyin = "Jīntiānde hángbān qǔxiāo le.",
        targetTranslation = "Penerbangan hari ini dibatalkan.",
        sentenceWithBlank = "____ 航班 取消 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天的:Jīntiānde", "了。:le.", "取消:qǔxiāo", "航班:hángbān"),
        correctAnswer = "今天的,了。",
        audioToSpeak = "今天的航班取消了。"
    ),
    Exercise(
        id = "u81_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推迟",
        targetPinyin = "tuīchí",
        targetTranslation = "Menunda",
        correctAnswer = "Menunda",
        audioToSpeak = "推迟",
        pictureOptions = listOf(
            PictureOption("u81_s5_p1_opt1_1", "Menunda", "", R.drawable.art_calendar_clock, true),
            PictureOption("u81_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u81_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u81_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u81_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取消",
        targetPinyin = "qǔxiāo",
        targetTranslation = "Membatalkan",
        correctAnswer = "Membatalkan",
        audioToSpeak = "取消",
        pictureOptions = listOf(
            PictureOption("u81_s5_p1_opt2_1", "Membatalkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u81_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u81_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u81_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u81_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及时",
        targetPinyin = "jíshí",
        targetTranslation = "Tepat waktu / segera",
        correctAnswer = "Tepat waktu / segera",
        audioToSpeak = "及时",
        pictureOptions = listOf(
            PictureOption("u81_s5_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u81_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u81_s5_p1_q3_pc1_opt3", "Tepat waktu / segera", "", R.drawable.art_time_clock, true),
            PictureOption("u81_s5_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u81_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s5_p1_m3_1", "推迟", "tuīchí", "Menunda"),
            MatchPairItem("u81_s5_p1_m3_2", "取消", "qǔxiāo", "Membatalkan"),
            MatchPairItem("u81_s5_p1_m3_3", "及时", "jíshí", "Tepat waktu / segera")
        )
    ),

    Exercise(
        id = "u81_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menunda",
        sentenceWithBlank = "推迟 (________)",
        targetHanzi = "推迟",
        targetPinyin = "tuīchí",
        correctAnswer = "tuichi",
        keyboardKeys = listOf("t", "u", "i", "c", "h", "a", "e", "o", "n", "g", "s", "l"),
        audioToSpeak = "推迟"
    ),

    Exercise(
        id = "u81_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membatalkan",
        sentenceWithBlank = "取消 (________)",
        targetHanzi = "取消",
        targetPinyin = "qǔxiāo",
        correctAnswer = "quxiao",
        keyboardKeys = listOf("q", "u", "x", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "取消"
    ),

    Exercise(
        id = "u81_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 推迟 了 一小时。",
        targetPinyin = "Huìyì tuīchí le yìxiǎoshí.",
        targetTranslation = "Rapat ditunda satu jam.",
        correctAnswer = "Rapat ditunda satu jam.",
        audioToSpeak = "会议推迟了一小时。",
        options = listOf(
            "Rapat ditunda satu jam.",
            "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat.",
            "Pesawat sudah mendarat.",
            "Saya perlu transit pesawat di Hong Kong."
        )
    ),

    Exercise(
        id = "u81_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天的 航班 取消 了。",
        targetPinyin = "Jīntiānde hángbān qǔxiāo le.",
        targetTranslation = "Penerbangan hari ini dibatalkan.",
        correctAnswer = "Penerbangan hari ini dibatalkan.",
        illustrationRes = 0,
        audioToSpeak = "今天的航班取消了。",
        options = listOf(
            "Penerbangan hari ini dibatalkan.",
            "Terima kasih kamu segera memberi tahu saya.",
            "Karena hujan, pertandingan ditunda sampai besok.",
            "Ayah minggu depan pergi dinas."
        )
    ),

    Exercise(
        id = "u81_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rapat ditunda satu jam.",
        targetHanzi = "会议 推迟 了 一小时。",
        targetPinyin = "Huìyì tuīchí le yìxiǎoshí.",
        wordChips = listOf("了:le", "一小时。:yìxiǎoshí.", "推迟:tuīchí", "会议:Huìyì"),
        correctAnswer = "会议,推迟,了,一小时。",
        illustrationRes = 0,
        audioToSpeak = "会议推迟了一小时。"
    ),

    Exercise(
        id = "u81_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penerbangan hari ini dibatalkan.",
        targetHanzi = "今天的 航班 取消 了。",
        targetPinyin = "Jīntiānde hángbān qǔxiāo le.",
        wordChips = listOf("今天的:Jīntiānde", "取消:qǔxiāo", "航班:hángbān", "了。:le."),
        correctAnswer = "今天的,航班,取消,了。",
        audioToSpeak = "今天的航班取消了。"
    )
)

val bab81Stage5Part2Exercises = listOf(
    Exercise(
        id = "u81_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取消",
        targetPinyin = "qǔxiāo",
        targetTranslation = "Membatalkan",
        correctAnswer = "Membatalkan",
        audioToSpeak = "取消",
        pictureOptions = listOf(
            PictureOption("u81_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u81_s5_p2_opt1_1", "Membatalkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u81_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u81_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u81_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及时",
        targetPinyin = "jíshí",
        targetTranslation = "Tepat waktu / segera",
        correctAnswer = "Tepat waktu / segera",
        audioToSpeak = "及时",
        pictureOptions = listOf(
            PictureOption("u81_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u81_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u81_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u81_s5_p2_opt2_1", "Tepat waktu / segera", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u81_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推迟",
        targetPinyin = "tuīchí",
        targetTranslation = "Menunda",
        correctAnswer = "Menunda",
        audioToSpeak = "推迟",
        pictureOptions = listOf(
            PictureOption("u81_s5_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u81_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u81_s5_p2_q3_pc1_opt2", "Menunda", "", R.drawable.art_calendar_clock, true),
            PictureOption("u81_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u81_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s5_p2_m3_1", "推迟", "tuīchí", "Menunda"),
            MatchPairItem("u81_s5_p2_m3_2", "取消", "qǔxiāo", "Membatalkan"),
            MatchPairItem("u81_s5_p2_m3_3", "及时", "jíshí", "Tepat waktu / segera")
        )
    ),

    Exercise(
        id = "u81_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membatalkan",
        sentenceWithBlank = "取消 (________)",
        targetHanzi = "取消",
        targetPinyin = "qǔxiāo",
        correctAnswer = "quxiao",
        keyboardKeys = listOf("q", "u", "x", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "取消"
    ),

    Exercise(
        id = "u81_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tepat waktu / segera",
        sentenceWithBlank = "及时 (________)",
        targetHanzi = "及时",
        targetPinyin = "jíshí",
        correctAnswer = "jishi",
        keyboardKeys = listOf("j", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "及时"
    ),

    Exercise(
        id = "u81_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 及时 通知 我。",
        targetPinyin = "Xièxie nǐ jíshí tōngzhī wǒ.",
        targetTranslation = "Terima kasih kamu segera memberi tahu saya.",
        correctAnswer = "Terima kasih kamu segera memberi tahu saya.",
        audioToSpeak = "谢谢你及时通知我。",
        options = listOf(
            "Terima kasih kamu segera memberi tahu saya.",
            "Pesawat sudah mendarat.",
            "Saya perlu transit pesawat di Hong Kong.",
            "Permisi, penerbangan ini lepas landas jam berapa?"
        )
    ),

    Exercise(
        id = "u81_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "因为 下雨， 比赛 推迟 到 明天。",
        targetPinyin = "Yīnwèi xiàyǔ, bǐsài tuīchí dào míngtiān.",
        targetTranslation = "Karena hujan, pertandingan ditunda sampai besok.",
        correctAnswer = "Karena hujan, pertandingan ditunda sampai besok.",
        illustrationRes = 0,
        audioToSpeak = "因为下雨，比赛推迟到明天。",
        options = listOf(
            "Karena hujan, pertandingan ditunda sampai besok.",
            "Terima kasih kamu segera memberi tahu saya.",
            "Ayah minggu depan pergi dinas.",
            "Selamat datang atas kedatanganmu!"
        )
    ),

    Exercise(
        id = "u81_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih kamu segera memberi tahu saya.",
        targetHanzi = "谢谢 你 及时 通知 我。",
        targetPinyin = "Xièxie nǐ jíshí tōngzhī wǒ.",
        wordChips = listOf("通知:tōngzhī", "你:nǐ", "谢谢:Xièxie", "我。:wǒ.", "及时:jíshí"),
        correctAnswer = "谢谢,你,及时,通知,我。",
        illustrationRes = 0,
        audioToSpeak = "谢谢你及时通知我。"
    ),

    Exercise(
        id = "u81_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena hujan, pertandingan ditunda sampai besok.",
        targetHanzi = "因为 下雨， 比赛 推迟 到 明天。",
        targetPinyin = "Yīnwèi xiàyǔ, bǐsài tuīchí dào míngtiān.",
        wordChips = listOf("推迟:tuīchí", "因为:Yīnwèi", "比赛:bǐsài", "到:dào", "下雨，:xiàyǔ,", "明天。:míngtiān."),
        correctAnswer = "因为,下雨，,比赛,推迟,到,明天。",
        audioToSpeak = "因为下雨，比赛推迟到明天。"
    )
)
