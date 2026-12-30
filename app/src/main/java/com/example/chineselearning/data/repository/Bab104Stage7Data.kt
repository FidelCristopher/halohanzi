package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage7Part1Exercises = listOf(
    Exercise(
        id = "u104_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请稍等一下。",
        targetPinyin = "Qǐng shāo děng yíxià.",
        targetTranslation = "Mohon tunggu sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("稍:shāo", "一下。:yíxià.", "等:děng", "请:Qǐng"),
        correctAnswer = "请,稍,等,一下。",
        audioToSpeak = "请稍等一下。"
    ),
    Exercise(
        id = "u104_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "碗底还有糖。",
        targetPinyin = "Wǎn dǐ hái yǒu táng.",
        targetTranslation = "Di dasar mangkuk masih ada gula.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("还:hái", "糖。:táng.", "碗:Wǎn", "底:dǐ", "有:yǒu"),
        correctAnswer = "碗,底,还,有,糖。",
        audioToSpeak = "碗底还有糖。"
    ),
    Exercise(
        id = "u104_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请稍等一下。",
        targetPinyin = "Qǐng shāo děng yíxià.",
        targetTranslation = "Mohon tunggu sebentar.",
        sentenceWithBlank = "____ 稍 等 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一下。:yíxià.", "稍:shāo", "等:děng"),
        correctAnswer = "请,一下。",
        audioToSpeak = "请稍等一下。"
    ),
    Exercise(
        id = "u104_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "碗底还有糖。",
        targetPinyin = "Wǎn dǐ hái yǒu táng.",
        targetTranslation = "Di dasar mangkuk masih ada gula.",
        sentenceWithBlank = "____ 底 还 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("碗:Wǎn", "糖。:táng.", "还:hái", "底:dǐ"),
        correctAnswer = "碗,糖。",
        audioToSpeak = "碗底还有糖。"
    ),
    Exercise(
        id = "u104_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稍",
        targetPinyin = "shāo",
        targetTranslation = "Sedikit / sebentar",
        correctAnswer = "Sedikit / sebentar",
        audioToSpeak = "稍",
        pictureOptions = listOf(
            PictureOption("u104_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u104_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u104_s7_p1_opt1_1", "Sedikit / sebentar", "", R.drawable.art_time_clock, true),
            PictureOption("u104_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u104_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "底",
        targetPinyin = "dǐ",
        targetTranslation = "Dasar / bagian bawah / akhir",
        correctAnswer = "Dasar / bagian bawah / akhir",
        audioToSpeak = "底",
        pictureOptions = listOf(
            PictureOption("u104_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u104_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u104_s7_p1_opt2_1", "Dasar / bagian bawah / akhir", "", R.drawable.art_pos_down, true),
            PictureOption("u104_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u104_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s7_p1_m3_1", "稍", "shāo", "Sedikit / sebentar"),
            MatchPairItem("u104_s7_p1_m3_2", "底", "dǐ", "Dasar / bagian bawah / akhir")
        )
    ),

    Exercise(
        id = "u104_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sedikit / sebentar",
        sentenceWithBlank = "稍 (________)",
        targetHanzi = "稍",
        targetPinyin = "shāo",
        correctAnswer = "shao",
        keyboardKeys = listOf("s", "h", "a", "o", "e", "i", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "稍"
    ),

    Exercise(
        id = "u104_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dasar / bagian bawah / akhir",
        sentenceWithBlank = "底 (________)",
        targetHanzi = "底",
        targetPinyin = "dǐ",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "底"
    ),

    Exercise(
        id = "u104_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 稍 等 一下。",
        targetPinyin = "Qǐng shāo děng yíxià.",
        targetTranslation = "Mohon tunggu sebentar.",
        correctAnswer = "Mohon tunggu sebentar.",
        audioToSpeak = "请稍等一下。",
        options = listOf(
            "Mohon tunggu sebentar.",
            "Masakan hari ini sudah kuhabiskan seluruhnya.",
            "Dia sebenarnya pergi ke mana?",
            "Soal ini sesungguhnya tidak sulit."
        )
    ),

    Exercise(
        id = "u104_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "碗 底 还 有 糖。",
        targetPinyin = "Wǎn dǐ hái yǒu táng.",
        targetTranslation = "Di dasar mangkuk masih ada gula.",
        correctAnswer = "Di dasar mangkuk masih ada gula.",
        illustrationRes = 0,
        audioToSpeak = "碗底还有糖。",
        options = listOf(
            "Di dasar mangkuk masih ada gula.",
            "Banyak berlatih, bahasa Mandarin tentu akan meningkat.",
            "Mohon tunggu sebentar.",
            "Akhir bulan aku pergi dinas ke Shanghai."
        )
    ),

    Exercise(
        id = "u104_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon tunggu sebentar.",
        targetHanzi = "请 稍 等 一下。",
        targetPinyin = "Qǐng shāo děng yíxià.",
        wordChips = listOf("稍:shāo", "一下。:yíxià.", "等:děng", "请:Qǐng"),
        correctAnswer = "请,稍,等,一下。",
        illustrationRes = 0,
        audioToSpeak = "请稍等一下。"
    ),

    Exercise(
        id = "u104_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dasar mangkuk masih ada gula.",
        targetHanzi = "碗 底 还 有 糖。",
        targetPinyin = "Wǎn dǐ hái yǒu táng.",
        wordChips = listOf("还:hái", "糖。:táng.", "碗:Wǎn", "底:dǐ", "有:yǒu"),
        correctAnswer = "碗,底,还,有,糖。",
        audioToSpeak = "碗底还有糖。"
    )
)

val bab104Stage7Part2Exercises = listOf(
    Exercise(
        id = "u104_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "底",
        targetPinyin = "dǐ",
        targetTranslation = "Dasar / bagian bawah / akhir",
        correctAnswer = "Dasar / bagian bawah / akhir",
        audioToSpeak = "底",
        pictureOptions = listOf(
            PictureOption("u104_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u104_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u104_s7_p2_opt1_1", "Dasar / bagian bawah / akhir", "", R.drawable.art_pos_down, true),
            PictureOption("u104_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u104_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稍",
        targetPinyin = "shāo",
        targetTranslation = "Sedikit / sebentar",
        correctAnswer = "Sedikit / sebentar",
        audioToSpeak = "稍",
        pictureOptions = listOf(
            PictureOption("u104_s7_p2_q2_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u104_s7_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u104_s7_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u104_s7_p2_q2_pc1_opt4", "Sedikit / sebentar", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u104_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s7_p2_m2_1", "稍", "shāo", "Sedikit / sebentar"),
            MatchPairItem("u104_s7_p2_m2_2", "底", "dǐ", "Dasar / bagian bawah / akhir")
        )
    ),

    Exercise(
        id = "u104_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dasar / bagian bawah / akhir",
        sentenceWithBlank = "底 (________)",
        targetHanzi = "底",
        targetPinyin = "dǐ",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "底"
    ),

    Exercise(
        id = "u104_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 月 底 去 上海 出差。",
        targetPinyin = "Wǒ yuè dǐ qù Shànghǎi chūchāi.",
        targetTranslation = "Akhir bulan aku pergi dinas ke Shanghai.",
        correctAnswer = "Akhir bulan aku pergi dinas ke Shanghai.",
        audioToSpeak = "我月底去上海出差。",
        options = listOf(
            "Akhir bulan aku pergi dinas ke Shanghai.",
            "Dia sebenarnya pergi ke mana?",
            "Soal ini sesungguhnya tidak sulit.",
            "Kelihatannya sulit, sebenarnya sangat sederhana."
        )
    ),

    Exercise(
        id = "u104_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天气 稍 凉， 多 穿 点儿。",
        targetPinyin = "Tiānqì shāo liáng, duō chuān diǎnr.",
        targetTranslation = "Cuaca agak sejuk, pakailah baju lebih tebal.",
        correctAnswer = "Cuaca agak sejuk, pakailah baju lebih tebal.",
        illustrationRes = 0,
        audioToSpeak = "天气稍凉，多穿点儿。",
        options = listOf(
            "Cuaca agak sejuk, pakailah baju lebih tebal.",
            "Mohon tunggu sebentar.",
            "Di dasar mangkuk masih ada gula.",
            "Akhir bulan aku pergi dinas ke Shanghai."
        )
    ),

    Exercise(
        id = "u104_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir bulan aku pergi dinas ke Shanghai.",
        targetHanzi = "我 月 底 去 上海 出差。",
        targetPinyin = "Wǒ yuè dǐ qù Shànghǎi chūchāi.",
        wordChips = listOf("我:Wǒ", "去:qù", "月:yuè", "出差。:chūchāi.", "上海:Shànghǎi", "底:dǐ"),
        correctAnswer = "我,月,底,去,上海,出差。",
        illustrationRes = 0,
        audioToSpeak = "我月底去上海出差。"
    ),

    Exercise(
        id = "u104_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca agak sejuk, pakailah baju lebih tebal.",
        targetHanzi = "天气 稍 凉， 多 穿 点儿。",
        targetPinyin = "Tiānqì shāo liáng, duō chuān diǎnr.",
        wordChips = listOf("稍:shāo", "天气:Tiānqì", "穿:chuān", "点儿。:diǎnr.", "凉，:liáng,", "多:duō"),
        correctAnswer = "天气,稍,凉，,多,穿,点儿。",
        audioToSpeak = "天气稍凉，多穿点儿。"
    )
)
