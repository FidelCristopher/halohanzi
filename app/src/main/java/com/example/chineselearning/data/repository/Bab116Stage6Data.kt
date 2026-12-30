package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab116Stage6Part1Exercises = listOf(
    Exercise(
        id = "u116_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这间病房很安静。",
        targetPinyin = "Zhè jiān bìngfáng hěn ānjìng.",
        targetTranslation = "Ruang rawat ini sangat tenang.",
        dialogueSpeakerText = "东西在东边库。",
        dialogueSpeakerPinyin = "Dōngxi zài dōng biān kù.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("安静。:ānjìng.", "很:hěn", "间:jiān", "这:Zhè", "病房:bìngfáng"),
        correctAnswer = "这,间,病房,很,安静。",
        audioToSpeak = "这间病房很安静。"
    ),
    Exercise(
        id = "u116_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "东西在东边库。",
        targetPinyin = "Dōngxi zài dōng biān kù.",
        targetTranslation = "Barang ada di gudang sebelah timur.",
        dialogueSpeakerText = "这间病房很安静。",
        dialogueSpeakerPinyin = "Zhè jiān bìngfáng hěn ānjìng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "东西:Dōngxi", "边:biān", "库。:kù.", "东:dōng"),
        correctAnswer = "东西,在,东,边,库。",
        audioToSpeak = "东西在东边库。"
    ),
    Exercise(
        id = "u116_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这间病房很安静。",
        targetPinyin = "Zhè jiān bìngfáng hěn ānjìng.",
        targetTranslation = "Ruang rawat ini sangat tenang.",
        sentenceWithBlank = "____ 间 病房 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "安静。:ānjìng.", "很:hěn", "间:jiān"),
        correctAnswer = "这,安静。",
        audioToSpeak = "这间病房很安静。"
    ),
    Exercise(
        id = "u116_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "东西在东边库。",
        targetPinyin = "Dōngxi zài dōng biān kù.",
        targetTranslation = "Barang ada di gudang sebelah timur.",
        sentenceWithBlank = "____ 在 东 边 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("东西:Dōngxi", "库。:kù.", "在:zài", "边:biān"),
        correctAnswer = "东西,库。",
        audioToSpeak = "东西在东边库。"
    ),
    Exercise(
        id = "u116_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病房",
        targetPinyin = "bìngfáng",
        targetTranslation = "Ruang rawat / bangsal",
        correctAnswer = "Ruang rawat / bangsal",
        audioToSpeak = "病房",
        pictureOptions = listOf(
            PictureOption("u116_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u116_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u116_s6_p1_opt1_1", "Ruang rawat / bangsal", "", R.drawable.art_med_headache, true),
            PictureOption("u116_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u116_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "库",
        targetPinyin = "kù",
        targetTranslation = "Gudang / penyimpanan",
        correctAnswer = "Gudang / penyimpanan",
        audioToSpeak = "库",
        pictureOptions = listOf(
            PictureOption("u116_s6_p1_opt2_1", "Gudang / penyimpanan", "", R.drawable.art_edu_study, true),
            PictureOption("u116_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u116_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u116_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u116_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s6_p1_m3_1", "病房", "bìngfáng", "Ruang rawat / bangsal"),
            MatchPairItem("u116_s6_p1_m3_2", "库", "kù", "Gudang / penyimpanan")
        )
    ),

    Exercise(
        id = "u116_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ruang rawat / bangsal",
        sentenceWithBlank = "病房 (________)",
        targetHanzi = "病房",
        targetPinyin = "bìngfáng",
        correctAnswer = "bingfang",
        keyboardKeys = listOf("b", "i", "n", "g", "f", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "病房"
    ),

    Exercise(
        id = "u116_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gudang / penyimpanan",
        sentenceWithBlank = "库 (________)",
        targetHanzi = "库",
        targetPinyin = "kù",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "库"
    ),

    Exercise(
        id = "u116_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 病房 很 安静。",
        targetPinyin = "Zhè jiān bìngfáng hěn ānjìng.",
        targetTranslation = "Ruang rawat ini sangat tenang.",
        correctAnswer = "Ruang rawat ini sangat tenang.",
        audioToSpeak = "这间病房很安静。",
        options = listOf(
            "Ruang rawat ini sangat tenang.",
            "Di atas ambang jendela ada bunga.",
            "Bagian dalam rumah ini sangat indah.",
            "Kucing kecil suka duduk di atas ambang jendela."
        )
    ),

    Exercise(
        id = "u116_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "东西 在 东 边 库。",
        targetPinyin = "Dōngxi zài dōng biān kù.",
        targetTranslation = "Barang ada di gudang sebelah timur.",
        correctAnswer = "Barang ada di gudang sebelah timur.",
        illustrationRes = 0,
        audioToSpeak = "东西在东边库。",
        options = listOf(
            "Barang ada di gudang sebelah timur.",
            "Ruang rawat ini sangat tenang.",
            "Kami pergi ke ruang rawat menjenguk teman yang sakit.",
            "Gudang besar ini menyimpan banyak buku."
        )
    ),

    Exercise(
        id = "u116_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ruang rawat ini sangat tenang.",
        targetHanzi = "这 间 病房 很 安静。",
        targetPinyin = "Zhè jiān bìngfáng hěn ānjìng.",
        wordChips = listOf("安静。:ānjìng.", "很:hěn", "间:jiān", "这:Zhè", "病房:bìngfáng"),
        correctAnswer = "这,间,病房,很,安静。",
        illustrationRes = 0,
        audioToSpeak = "这间病房很安静。"
    ),

    Exercise(
        id = "u116_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Barang ada di gudang sebelah timur.",
        targetHanzi = "东西 在 东 边 库。",
        targetPinyin = "Dōngxi zài dōng biān kù.",
        wordChips = listOf("在:zài", "东西:Dōngxi", "边:biān", "库。:kù.", "东:dōng"),
        correctAnswer = "东西,在,东,边,库。",
        audioToSpeak = "东西在东边库。"
    )
)

val bab116Stage6Part2Exercises = listOf(
    Exercise(
        id = "u116_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "库",
        targetPinyin = "kù",
        targetTranslation = "Gudang / penyimpanan",
        correctAnswer = "Gudang / penyimpanan",
        audioToSpeak = "库",
        pictureOptions = listOf(
            PictureOption("u116_s6_p2_opt1_1", "Gudang / penyimpanan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u116_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u116_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u116_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u116_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病房",
        targetPinyin = "bìngfáng",
        targetTranslation = "Ruang rawat / bangsal",
        correctAnswer = "Ruang rawat / bangsal",
        audioToSpeak = "病房",
        pictureOptions = listOf(
            PictureOption("u116_s6_p2_q2_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u116_s6_p2_q2_pc1_opt1", "Ruang rawat / bangsal", "", R.drawable.art_med_headache, true),
            PictureOption("u116_s6_p2_q2_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u116_s6_p2_q2_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u116_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s6_p2_m2_1", "病房", "bìngfáng", "Ruang rawat / bangsal"),
            MatchPairItem("u116_s6_p2_m2_2", "库", "kù", "Gudang / penyimpanan")
        )
    ),

    Exercise(
        id = "u116_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gudang / penyimpanan",
        sentenceWithBlank = "库 (________)",
        targetHanzi = "库",
        targetPinyin = "kù",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "库"
    ),

    Exercise(
        id = "u116_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 去 病房 看望 生病的 朋友。",
        targetPinyin = "Wǒmen qù bìngfáng kànwàng shēngbìngde péngyou.",
        targetTranslation = "Kami pergi ke ruang rawat menjenguk teman yang sakit.",
        correctAnswer = "Kami pergi ke ruang rawat menjenguk teman yang sakit.",
        audioToSpeak = "我们去病房看望生病的朋友。",
        options = listOf(
            "Kami pergi ke ruang rawat menjenguk teman yang sakit.",
            "Bagian dalam rumah ini sangat indah.",
            "Kucing kecil suka duduk di atas ambang jendela.",
            "Kami sedang merenovasi rumah."
        )
    ),

    Exercise(
        id = "u116_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 大 库 放了 很多 书。",
        targetPinyin = "Zhège dà kù fàngle hěnduō shū.",
        targetTranslation = "Gudang besar ini menyimpan banyak buku.",
        correctAnswer = "Gudang besar ini menyimpan banyak buku.",
        illustrationRes = 0,
        audioToSpeak = "这个大库放了很多书。",
        options = listOf(
            "Gudang besar ini menyimpan banyak buku.",
            "Barang ada di gudang sebelah timur.",
            "Kami pergi ke ruang rawat menjenguk teman yang sakit.",
            "Kantor pos ada di depan sekolah."
        )
    ),

    Exercise(
        id = "u116_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami pergi ke ruang rawat menjenguk teman yang sakit.",
        targetHanzi = "我们 去 病房 看望 生病的 朋友。",
        targetPinyin = "Wǒmen qù bìngfáng kànwàng shēngbìngde péngyou.",
        wordChips = listOf("我们:Wǒmen", "朋友。:péngyou.", "生病的:shēngbìngde", "病房:bìngfáng", "看望:kànwàng", "去:qù"),
        correctAnswer = "我们,去,病房,看望,生病的,朋友。",
        illustrationRes = 0,
        audioToSpeak = "我们去病房看望生病的朋友。"
    ),

    Exercise(
        id = "u116_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gudang besar ini menyimpan banyak buku.",
        targetHanzi = "这个 大 库 放了 很多 书。",
        targetPinyin = "Zhège dà kù fàngle hěnduō shū.",
        wordChips = listOf("这个:Zhège", "放了:fàngle", "大:dà", "很多:hěnduō", "库:kù", "书。:shū."),
        correctAnswer = "这个,大,库,放了,很多,书。",
        audioToSpeak = "这个大库放了很多书。"
    )
)
