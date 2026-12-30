package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage6Part1Exercises = listOf(
    Exercise(
        id = "u167_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他在旅行社工作。",
        targetPinyin = "Tā zài lǚxíngshè gōngzuò.",
        targetTranslation = "Dia bekerja di biro perjalanan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工作。:gōngzuò.", "在:zài", "旅行社:lǚxíngshè", "他:Tā"),
        correctAnswer = "他,在,旅行社,工作。",
        audioToSpeak = "他在旅行社工作。"
    ),
    Exercise(
        id = "u167_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师现在在线吗？",
        targetPinyin = "Lǎoshī xiànzài zàixiàn ma?",
        targetTranslation = "Apakah guru sedang online sekarang?",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吗？:ma?", "现在:xiànzài", "老师:Lǎoshī", "在线:zàixiàn"),
        correctAnswer = "老师,现在,在线,吗？",
        audioToSpeak = "老师现在在线吗？"
    ),
    Exercise(
        id = "u167_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他在旅行社工作。",
        targetPinyin = "Tā zài lǚxíngshè gōngzuò.",
        targetTranslation = "Dia bekerja di biro perjalanan.",
        sentenceWithBlank = "____ 在 旅行社 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "工作。:gōngzuò.", "在:zài", "旅行社:lǚxíngshè"),
        correctAnswer = "他,工作。",
        audioToSpeak = "他在旅行社工作。"
    ),
    Exercise(
        id = "u167_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师现在在线吗？",
        targetPinyin = "Lǎoshī xiànzài zàixiàn ma?",
        targetTranslation = "Apakah guru sedang online sekarang?",
        sentenceWithBlank = "____ 现在 在线 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "吗？:ma?", "现在:xiànzài", "在线:zàixiàn"),
        correctAnswer = "老师,吗？",
        audioToSpeak = "老师现在在线吗？"
    ),
    Exercise(
        id = "u167_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅行社",
        targetPinyin = "lǚxíngshè",
        targetTranslation = "Biro perjalanan",
        correctAnswer = "Biro perjalanan",
        audioToSpeak = "旅行社",
        pictureOptions = listOf(
            PictureOption("u167_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u167_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u167_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u167_s6_p1_opt1_1", "Biro perjalanan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u167_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在线",
        targetPinyin = "zàixiàn",
        targetTranslation = "Daring / online",
        correctAnswer = "Daring / online",
        audioToSpeak = "在线",
        pictureOptions = listOf(
            PictureOption("u167_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u167_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u167_s6_p1_opt2_1", "Daring / online", "", R.drawable.art_log_question, true),
            PictureOption("u167_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u167_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万一",
        targetPinyin = "wànyī",
        targetTranslation = "Kalau-kalau / berjaga-jaga",
        correctAnswer = "Kalau-kalau / berjaga-jaga",
        audioToSpeak = "万一",
        pictureOptions = listOf(
            PictureOption("u167_s6_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u167_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u167_s6_p1_q3_pc1_opt4", "Kalau-kalau / berjaga-jaga", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u167_s6_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u167_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s6_p1_m3_1", "旅行社", "lǚxíngshè", "Biro perjalanan"),
            MatchPairItem("u167_s6_p1_m3_2", "在线", "zàixiàn", "Daring / online"),
            MatchPairItem("u167_s6_p1_m3_3", "万一", "wànyī", "Kalau-kalau / berjaga-jaga")
        )
    ),

    Exercise(
        id = "u167_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biro perjalanan",
        sentenceWithBlank = "旅行社 (________)",
        targetHanzi = "旅行社",
        targetPinyin = "lǚxíngshè",
        correctAnswer = "luxingshe",
        keyboardKeys = listOf("l", "u", "x", "i", "n", "g", "s", "h", "e", "a", "o", "t"),
        audioToSpeak = "旅行社"
    ),

    Exercise(
        id = "u167_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Daring / online",
        sentenceWithBlank = "在线 (________)",
        targetHanzi = "在线",
        targetPinyin = "zàixiàn",
        correctAnswer = "zaixian",
        keyboardKeys = listOf("z", "a", "i", "x", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "在线"
    ),

    Exercise(
        id = "u167_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 旅行社 工作。",
        targetPinyin = "Tā zài lǚxíngshè gōngzuò.",
        targetTranslation = "Dia bekerja di biro perjalanan.",
        correctAnswer = "Dia bekerja di biro perjalanan.",
        audioToSpeak = "他在旅行社工作。",
        options = listOf(
            "Dia bekerja di biro perjalanan.",
            "Pesawat sudah mulai terbang.",
            "Penerbangan kali ini membutuhkan tiga jam.",
            "Dia sejak kecil sudah ingin menjadi pilot."
        )
    ),

    Exercise(
        id = "u167_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 现在 在线 吗？",
        targetPinyin = "Lǎoshī xiànzài zàixiàn ma?",
        targetTranslation = "Apakah guru sedang online sekarang?",
        correctAnswer = "Apakah guru sedang online sekarang?",
        illustrationRes = 0,
        audioToSpeak = "老师现在在线吗？",
        options = listOf(
            "Apakah guru sedang online sekarang?",
            "Dia bekerja di biro perjalanan.",
            "Bawalah payung, kalau-kalau nanti hujan.",
            "Kita bisa membeli tiket kereta secara online."
        )
    ),

    Exercise(
        id = "u167_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bekerja di biro perjalanan.",
        targetHanzi = "他 在 旅行社 工作。",
        targetPinyin = "Tā zài lǚxíngshè gōngzuò.",
        wordChips = listOf("工作。:gōngzuò.", "在:zài", "旅行社:lǚxíngshè", "他:Tā"),
        correctAnswer = "他,在,旅行社,工作。",
        illustrationRes = 0,
        audioToSpeak = "他在旅行社工作。"
    ),

    Exercise(
        id = "u167_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah guru sedang online sekarang?",
        targetHanzi = "老师 现在 在线 吗？",
        targetPinyin = "Lǎoshī xiànzài zàixiàn ma?",
        wordChips = listOf("吗？:ma?", "现在:xiànzài", "老师:Lǎoshī", "在线:zàixiàn"),
        correctAnswer = "老师,现在,在线,吗？",
        audioToSpeak = "老师现在在线吗？"
    )
)

val bab167Stage6Part2Exercises = listOf(
    Exercise(
        id = "u167_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在线",
        targetPinyin = "zàixiàn",
        targetTranslation = "Daring / online",
        correctAnswer = "Daring / online",
        audioToSpeak = "在线",
        pictureOptions = listOf(
            PictureOption("u167_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u167_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u167_s6_p2_opt1_1", "Daring / online", "", R.drawable.art_log_question, true),
            PictureOption("u167_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u167_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万一",
        targetPinyin = "wànyī",
        targetTranslation = "Kalau-kalau / berjaga-jaga",
        correctAnswer = "Kalau-kalau / berjaga-jaga",
        audioToSpeak = "万一",
        pictureOptions = listOf(
            PictureOption("u167_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u167_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u167_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u167_s6_p2_opt2_1", "Kalau-kalau / berjaga-jaga", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u167_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅行社",
        targetPinyin = "lǚxíngshè",
        targetTranslation = "Biro perjalanan",
        correctAnswer = "Biro perjalanan",
        audioToSpeak = "旅行社",
        pictureOptions = listOf(
            PictureOption("u167_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u167_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u167_s6_p2_q3_pc1_opt2", "Biro perjalanan", "", R.drawable.art_fam_home, true),
            PictureOption("u167_s6_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u167_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s6_p2_m3_1", "旅行社", "lǚxíngshè", "Biro perjalanan"),
            MatchPairItem("u167_s6_p2_m3_2", "在线", "zàixiàn", "Daring / online"),
            MatchPairItem("u167_s6_p2_m3_3", "万一", "wànyī", "Kalau-kalau / berjaga-jaga")
        )
    ),

    Exercise(
        id = "u167_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Daring / online",
        sentenceWithBlank = "在线 (________)",
        targetHanzi = "在线",
        targetPinyin = "zàixiàn",
        correctAnswer = "zaixian",
        keyboardKeys = listOf("z", "a", "i", "x", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "在线"
    ),

    Exercise(
        id = "u167_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kalau-kalau / berjaga-jaga",
        sentenceWithBlank = "万一 (________)",
        targetHanzi = "万一",
        targetPinyin = "wànyī",
        correctAnswer = "wanyi",
        keyboardKeys = listOf("w", "a", "n", "y", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "万一"
    ),

    Exercise(
        id = "u167_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "带 伞 吧， 万一 下雨 呢。",
        targetPinyin = "Dài sǎn ba, wànyī xiàyǔ ne.",
        targetTranslation = "Bawalah payung, kalau-kalau nanti hujan.",
        correctAnswer = "Bawalah payung, kalau-kalau nanti hujan.",
        audioToSpeak = "带伞吧，万一下雨呢。",
        options = listOf(
            "Bawalah payung, kalau-kalau nanti hujan.",
            "Penerbangan kali ini membutuhkan tiga jam.",
            "Dia sejak kecil sudah ingin menjadi pilot.",
            "Rute ini sangat dekat."
        )
    ),

    Exercise(
        id = "u167_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 可以 在线 买 火车 票。",
        targetPinyin = "Wǒmen kěyǐ zàixiàn mǎi huǒchē piào.",
        targetTranslation = "Kita bisa membeli tiket kereta secara online.",
        correctAnswer = "Kita bisa membeli tiket kereta secara online.",
        illustrationRes = 0,
        audioToSpeak = "我们可以在线买火车票。",
        options = listOf(
            "Kita bisa membeli tiket kereta secara online.",
            "Apakah guru sedang online sekarang?",
            "Bawalah payung, kalau-kalau nanti hujan.",
            "Silakan masukkan nama kamu."
        )
    ),

    Exercise(
        id = "u167_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bawalah payung, kalau-kalau nanti hujan.",
        targetHanzi = "带 伞 吧， 万一 下雨 呢。",
        targetPinyin = "Dài sǎn ba, wànyī xiàyǔ ne.",
        wordChips = listOf("万一:wànyī", "带:Dài", "伞:sǎn", "下雨:xiàyǔ", "呢。:ne.", "吧，:ba,"),
        correctAnswer = "带,伞,吧，,万一,下雨,呢。",
        illustrationRes = 0,
        audioToSpeak = "带伞吧，万一下雨呢。"
    ),

    Exercise(
        id = "u167_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita bisa membeli tiket kereta secara online.",
        targetHanzi = "我们 可以 在线 买 火车 票。",
        targetPinyin = "Wǒmen kěyǐ zàixiàn mǎi huǒchē piào.",
        wordChips = listOf("可以:kěyǐ", "票。:piào.", "买:mǎi", "在线:zàixiàn", "我们:Wǒmen", "火车:huǒchē"),
        correctAnswer = "我们,可以,在线,买,火车,票。",
        audioToSpeak = "我们可以在线买火车票。"
    )
)
