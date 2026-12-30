package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage5Part1Exercises = listOf(
    Exercise(
        id = "u149_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人口分布不均匀。",
        targetPinyin = "Rénkǒu fēnbù bù jūnyún.",
        targetTranslation = "Distribusi penduduk tidak merata.",
        dialogueSpeakerText = "我回到了原单位。",
        dialogueSpeakerPinyin = "Wǒ huídào le yuán dānwèi.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("人口:Rénkǒu", "均匀。:jūnyún.", "不:bù", "分布:fēnbù"),
        correctAnswer = "人口,分布,不,均匀。",
        audioToSpeak = "人口分布不均匀。"
    ),
    Exercise(
        id = "u149_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我回到了原单位。",
        targetPinyin = "Wǒ huídào le yuán dānwèi.",
        targetTranslation = "Saya kembali ke kantor semula.",
        dialogueSpeakerText = "人口分布不均匀。",
        dialogueSpeakerPinyin = "Rénkǒu fēnbù bù jūnyún.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("原:yuán", "了:le", "我:Wǒ", "单位。:dānwèi.", "回到:huídào"),
        correctAnswer = "我,回到,了,原,单位。",
        audioToSpeak = "我回到了原单位。"
    ),
    Exercise(
        id = "u149_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人口分布不均匀。",
        targetPinyin = "Rénkǒu fēnbù bù jūnyún.",
        targetTranslation = "Distribusi penduduk tidak merata.",
        sentenceWithBlank = "____ 分布 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人口:Rénkǒu", "均匀。:jūnyún.", "不:bù", "分布:fēnbù"),
        correctAnswer = "人口,均匀。",
        audioToSpeak = "人口分布不均匀。"
    ),
    Exercise(
        id = "u149_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我回到了原单位。",
        targetPinyin = "Wǒ huídào le yuán dānwèi.",
        targetTranslation = "Saya kembali ke kantor semula.",
        sentenceWithBlank = "____ 回到 了 原 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "单位。:dānwèi.", "原:yuán", "了:le"),
        correctAnswer = "我,单位。",
        audioToSpeak = "我回到了原单位。"
    ),
    Exercise(
        id = "u149_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分布",
        targetPinyin = "fēnbù",
        targetTranslation = "Tersebar / distribusi",
        correctAnswer = "Tersebar / distribusi",
        audioToSpeak = "分布",
        pictureOptions = listOf(
            PictureOption("u149_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u149_s5_p1_opt1_1", "Tersebar / distribusi", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u149_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分离",
        targetPinyin = "fēnlí",
        targetTranslation = "Memisahkan / terpisah",
        correctAnswer = "Memisahkan / terpisah",
        audioToSpeak = "分离",
        pictureOptions = listOf(
            PictureOption("u149_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u149_s5_p1_opt2_1", "Memisahkan / terpisah", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u149_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原",
        targetPinyin = "yuán",
        targetTranslation = "Asli / semula",
        correctAnswer = "Asli / semula",
        audioToSpeak = "原",
        pictureOptions = listOf(
            PictureOption("u149_s5_p1_q3_pc1_opt1", "Asli / semula", "", R.drawable.art_pos_front, true),
            PictureOption("u149_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u149_s5_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u149_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u149_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s5_p1_m3_1", "分布", "fēnbù", "Tersebar / distribusi"),
            MatchPairItem("u149_s5_p1_m3_2", "分离", "fēnlí", "Memisahkan / terpisah"),
            MatchPairItem("u149_s5_p1_m3_3", "原", "yuán", "Asli / semula")
        )
    ),

    Exercise(
        id = "u149_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tersebar / distribusi",
        sentenceWithBlank = "分布 (________)",
        targetHanzi = "分布",
        targetPinyin = "fēnbù",
        correctAnswer = "fenbu",
        keyboardKeys = listOf("f", "e", "n", "b", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "分布"
    ),

    Exercise(
        id = "u149_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memisahkan / terpisah",
        sentenceWithBlank = "分离 (________)",
        targetHanzi = "分离",
        targetPinyin = "fēnlí",
        correctAnswer = "fenli",
        keyboardKeys = listOf("f", "e", "n", "l", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分离"
    ),

    Exercise(
        id = "u149_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人口 分布 不 均匀。",
        targetPinyin = "Rénkǒu fēnbù bù jūnyún.",
        targetTranslation = "Distribusi penduduk tidak merata.",
        correctAnswer = "Distribusi penduduk tidak merata.",
        audioToSpeak = "人口分布不均匀。",
        options = listOf(
            "Distribusi penduduk tidak merata.",
            "Guru menjelaskan prinsip yang sangat penting.",
            "Tolong ringkas garis besar artikelnya.",
            "Efeknya sangat jelas."
        )
    ),

    Exercise(
        id = "u149_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 回到 了 原 单位。",
        targetPinyin = "Wǒ huídào le yuán dānwèi.",
        targetTranslation = "Saya kembali ke kantor semula.",
        correctAnswer = "Saya kembali ke kantor semula.",
        illustrationRes = 0,
        audioToSpeak = "我回到了原单位。",
        options = listOf(
            "Saya kembali ke kantor semula.",
            "Mereka sudah terpisah bertahun-tahun.",
            "Rencana semula dibatalkan karena hujan.",
            "Pertahankan gaya yang sudah ada semula."
        )
    ),

    Exercise(
        id = "u149_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Distribusi penduduk tidak merata.",
        targetHanzi = "人口 分布 不 均匀。",
        targetPinyin = "Rénkǒu fēnbù bù jūnyún.",
        wordChips = listOf("人口:Rénkǒu", "均匀。:jūnyún.", "不:bù", "分布:fēnbù"),
        correctAnswer = "人口,分布,不,均匀。",
        illustrationRes = 0,
        audioToSpeak = "人口分布不均匀。"
    ),

    Exercise(
        id = "u149_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya kembali ke kantor semula.",
        targetHanzi = "我 回到 了 原 单位。",
        targetPinyin = "Wǒ huídào le yuán dānwèi.",
        wordChips = listOf("原:yuán", "了:le", "我:Wǒ", "单位。:dānwèi.", "回到:huídào"),
        correctAnswer = "我,回到,了,原,单位。",
        audioToSpeak = "我回到了原单位。"
    )
)

val bab149Stage5Part2Exercises = listOf(
    Exercise(
        id = "u149_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分离",
        targetPinyin = "fēnlí",
        targetTranslation = "Memisahkan / terpisah",
        correctAnswer = "Memisahkan / terpisah",
        audioToSpeak = "分离",
        pictureOptions = listOf(
            PictureOption("u149_s5_p2_opt1_1", "Memisahkan / terpisah", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u149_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u149_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u149_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原",
        targetPinyin = "yuán",
        targetTranslation = "Asli / semula",
        correctAnswer = "Asli / semula",
        audioToSpeak = "原",
        pictureOptions = listOf(
            PictureOption("u149_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u149_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u149_s5_p2_opt2_1", "Asli / semula", "", R.drawable.art_pos_front, true),
            PictureOption("u149_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u149_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分布",
        targetPinyin = "fēnbù",
        targetTranslation = "Tersebar / distribusi",
        correctAnswer = "Tersebar / distribusi",
        audioToSpeak = "分布",
        pictureOptions = listOf(
            PictureOption("u149_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s5_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u149_s5_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s5_p2_q3_pc1_opt1", "Tersebar / distribusi", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u149_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s5_p2_m3_1", "分布", "fēnbù", "Tersebar / distribusi"),
            MatchPairItem("u149_s5_p2_m3_2", "分离", "fēnlí", "Memisahkan / terpisah"),
            MatchPairItem("u149_s5_p2_m3_3", "原", "yuán", "Asli / semula")
        )
    ),

    Exercise(
        id = "u149_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memisahkan / terpisah",
        sentenceWithBlank = "分离 (________)",
        targetHanzi = "分离",
        targetPinyin = "fēnlí",
        correctAnswer = "fenli",
        keyboardKeys = listOf("f", "e", "n", "l", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分离"
    ),

    Exercise(
        id = "u149_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Asli / semula",
        sentenceWithBlank = "原 (________)",
        targetHanzi = "原",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "原"
    ),

    Exercise(
        id = "u149_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 已经 分离 很多 年 了。",
        targetPinyin = "Tāmen yǐjīng fēnlí hěnduō nián le.",
        targetTranslation = "Mereka sudah terpisah bertahun-tahun.",
        correctAnswer = "Mereka sudah terpisah bertahun-tahun.",
        audioToSpeak = "他们已经分离很多年了。",
        options = listOf(
            "Mereka sudah terpisah bertahun-tahun.",
            "Tolong ringkas garis besar artikelnya.",
            "Efeknya sangat jelas.",
            "Sebelum beli makanan harus cek kandungannya."
        )
    ),

    Exercise(
        id = "u149_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "原 计划 因为 下雨 取消 了。",
        targetPinyin = "Yuán jìhuà yīnwèi xiàyǔ qǔxiāo le.",
        targetTranslation = "Rencana semula dibatalkan karena hujan.",
        correctAnswer = "Rencana semula dibatalkan karena hujan.",
        illustrationRes = 0,
        audioToSpeak = "原计划因为下雨取消了。",
        options = listOf(
            "Rencana semula dibatalkan karena hujan.",
            "Mereka sudah terpisah bertahun-tahun.",
            "Pertahankan gaya yang sudah ada semula.",
            "Ini adalah kenangan yang penting."
        )
    ),

    Exercise(
        id = "u149_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka sudah terpisah bertahun-tahun.",
        targetHanzi = "他们 已经 分离 很多 年 了。",
        targetPinyin = "Tāmen yǐjīng fēnlí hěnduō nián le.",
        wordChips = listOf("他们:Tāmen", "年:nián", "了。:le.", "分离:fēnlí", "很多:hěnduō", "已经:yǐjīng"),
        correctAnswer = "他们,已经,分离,很多,年,了。",
        illustrationRes = 0,
        audioToSpeak = "他们已经分离很多年了。"
    ),

    Exercise(
        id = "u149_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana semula dibatalkan karena hujan.",
        targetHanzi = "原 计划 因为 下雨 取消 了。",
        targetPinyin = "Yuán jìhuà yīnwèi xiàyǔ qǔxiāo le.",
        wordChips = listOf("下雨:xiàyǔ", "原:Yuán", "因为:yīnwèi", "取消:qǔxiāo", "计划:jìhuà", "了。:le."),
        correctAnswer = "原,计划,因为,下雨,取消,了。",
        audioToSpeak = "原计划因为下雨取消了。"
    )
)
