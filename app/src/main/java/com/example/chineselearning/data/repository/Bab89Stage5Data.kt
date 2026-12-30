package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage5Part1Exercises = listOf(
    Exercise(
        id = "u89_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把桌子擦干净。",
        targetPinyin = "Qǐng bǎ zhuōzi cā gānjìng.",
        targetTranslation = "Tolong lap mejanya sampai bersih.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("干净。:gānjìng.", "桌子:zhuōzi", "擦:cā", "请:Qǐng", "把:bǎ"),
        correctAnswer = "请,把,桌子,擦,干净。",
        audioToSpeak = "请把桌子擦干净。"
    ),
    Exercise(
        id = "u89_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别乱扔垃圾。",
        targetPinyin = "Bié luàn rēng lājī.",
        targetTranslation = "Jangan buang sampah sembarangan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("扔:rēng", "乱:luàn", "别:Bié", "垃圾。:lājī."),
        correctAnswer = "别,乱,扔,垃圾。",
        audioToSpeak = "别乱扔垃圾。"
    ),
    Exercise(
        id = "u89_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把桌子擦干净。",
        targetPinyin = "Qǐng bǎ zhuōzi cā gānjìng.",
        targetTranslation = "Tolong lap mejanya sampai bersih.",
        sentenceWithBlank = "____ 把 桌子 擦 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "干净。:gānjìng.", "桌子:zhuōzi", "擦:cā"),
        correctAnswer = "请,干净。",
        audioToSpeak = "请把桌子擦干净。"
    ),
    Exercise(
        id = "u89_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别乱扔垃圾。",
        targetPinyin = "Bié luàn rēng lājī.",
        targetTranslation = "Jangan buang sampah sembarangan.",
        sentenceWithBlank = "____ 乱 扔 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "垃圾。:lājī.", "扔:rēng", "乱:luàn"),
        correctAnswer = "别,垃圾。",
        audioToSpeak = "别乱扔垃圾。"
    ),
    Exercise(
        id = "u89_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "擦",
        targetPinyin = "cā",
        targetTranslation = "Mengelap / menyeka",
        correctAnswer = "Mengelap / menyeka",
        audioToSpeak = "擦",
        pictureOptions = listOf(
            PictureOption("u89_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u89_s5_p1_opt1_1", "Mengelap / menyeka", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u89_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u89_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u89_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "垃圾",
        targetPinyin = "lājī",
        targetTranslation = "Sampah",
        correctAnswer = "Sampah",
        audioToSpeak = "垃圾",
        pictureOptions = listOf(
            PictureOption("u89_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u89_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u89_s5_p1_opt2_1", "Sampah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u89_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u89_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桶",
        targetPinyin = "tǒng",
        targetTranslation = "Ember / tong",
        correctAnswer = "Ember / tong",
        audioToSpeak = "桶",
        pictureOptions = listOf(
            PictureOption("u89_s5_p1_q3_pc1_opt1", "Ember / tong", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u89_s5_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u89_s5_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u89_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u89_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s5_p1_m3_1", "擦", "cā", "Mengelap / menyeka"),
            MatchPairItem("u89_s5_p1_m3_2", "垃圾", "lājī", "Sampah"),
            MatchPairItem("u89_s5_p1_m3_3", "桶", "tǒng", "Ember / tong")
        )
    ),

    Exercise(
        id = "u89_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelap / menyeka",
        sentenceWithBlank = "擦 (________)",
        targetHanzi = "擦",
        targetPinyin = "cā",
        correctAnswer = "ca",
        keyboardKeys = listOf("c", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "擦"
    ),

    Exercise(
        id = "u89_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sampah",
        sentenceWithBlank = "垃圾 (________)",
        targetHanzi = "垃圾",
        targetPinyin = "lājī",
        correctAnswer = "laji",
        keyboardKeys = listOf("l", "a", "j", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "垃圾"
    ),

    Exercise(
        id = "u89_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 桌子 擦 干净。",
        targetPinyin = "Qǐng bǎ zhuōzi cā gānjìng.",
        targetTranslation = "Tolong lap mejanya sampai bersih.",
        correctAnswer = "Tolong lap mejanya sampai bersih.",
        audioToSpeak = "请把桌子擦干净。",
        options = listOf(
            "Tolong lap mejanya sampai bersih.",
            "Saya menaruh kunci di atas meja.",
            "Kamarmu terlalu berantakan.",
            "Saya sedang mengemas koper."
        )
    ),

    Exercise(
        id = "u89_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 乱 扔 垃圾。",
        targetPinyin = "Bié luàn rēng lājī.",
        targetTranslation = "Jangan buang sampah sembarangan.",
        correctAnswer = "Jangan buang sampah sembarangan.",
        illustrationRes = 0,
        audioToSpeak = "别乱扔垃圾。",
        options = listOf(
            "Jangan buang sampah sembarangan.",
            "Tolong masukkan sampah ke dalam tong.",
            "Ayah sedang mengelap jendela ruang tamu.",
            "Kakak sangat pandai bermain pingpong."
        )
    ),

    Exercise(
        id = "u89_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong lap mejanya sampai bersih.",
        targetHanzi = "请 把 桌子 擦 干净。",
        targetPinyin = "Qǐng bǎ zhuōzi cā gānjìng.",
        wordChips = listOf("干净。:gānjìng.", "桌子:zhuōzi", "擦:cā", "请:Qǐng", "把:bǎ"),
        correctAnswer = "请,把,桌子,擦,干净。",
        illustrationRes = 0,
        audioToSpeak = "请把桌子擦干净。"
    ),

    Exercise(
        id = "u89_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan buang sampah sembarangan.",
        targetHanzi = "别 乱 扔 垃圾。",
        targetPinyin = "Bié luàn rēng lājī.",
        wordChips = listOf("扔:rēng", "乱:luàn", "别:Bié", "垃圾。:lājī."),
        correctAnswer = "别,乱,扔,垃圾。",
        audioToSpeak = "别乱扔垃圾。"
    )
)

val bab89Stage5Part2Exercises = listOf(
    Exercise(
        id = "u89_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "垃圾",
        targetPinyin = "lājī",
        targetTranslation = "Sampah",
        correctAnswer = "Sampah",
        audioToSpeak = "垃圾",
        pictureOptions = listOf(
            PictureOption("u89_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u89_s5_p2_opt1_1", "Sampah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u89_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u89_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u89_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桶",
        targetPinyin = "tǒng",
        targetTranslation = "Ember / tong",
        correctAnswer = "Ember / tong",
        audioToSpeak = "桶",
        pictureOptions = listOf(
            PictureOption("u89_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u89_s5_p2_opt2_1", "Ember / tong", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u89_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u89_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u89_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "擦",
        targetPinyin = "cā",
        targetTranslation = "Mengelap / menyeka",
        correctAnswer = "Mengelap / menyeka",
        audioToSpeak = "擦",
        pictureOptions = listOf(
            PictureOption("u89_s5_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u89_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u89_s5_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u89_s5_p2_q3_pc1_opt1", "Mengelap / menyeka", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u89_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s5_p2_m3_1", "擦", "cā", "Mengelap / menyeka"),
            MatchPairItem("u89_s5_p2_m3_2", "垃圾", "lājī", "Sampah"),
            MatchPairItem("u89_s5_p2_m3_3", "桶", "tǒng", "Ember / tong")
        )
    ),

    Exercise(
        id = "u89_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sampah",
        sentenceWithBlank = "垃圾 (________)",
        targetHanzi = "垃圾",
        targetPinyin = "lājī",
        correctAnswer = "laji",
        keyboardKeys = listOf("l", "a", "j", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "垃圾"
    ),

    Exercise(
        id = "u89_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ember / tong",
        sentenceWithBlank = "桶 (________)",
        targetHanzi = "桶",
        targetPinyin = "tǒng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "h", "s", "l", "m"),
        audioToSpeak = "桶"
    ),

    Exercise(
        id = "u89_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 垃圾 放 进 桶里。",
        targetPinyin = "Qǐng bǎ lājī fàng jìn tǒnglǐ.",
        targetTranslation = "Tolong masukkan sampah ke dalam tong.",
        correctAnswer = "Tolong masukkan sampah ke dalam tong.",
        audioToSpeak = "请把垃圾放进桶里。",
        options = listOf(
            "Tolong masukkan sampah ke dalam tong.",
            "Kamarmu terlalu berantakan.",
            "Saya sedang mengemas koper.",
            "Tolong bantu saya menata buku-buku ini."
        )
    ),

    Exercise(
        id = "u89_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 正在 擦 客厅 的 窗户。",
        targetPinyin = "Bàba zhèngzài cā kètīng de chuānghu.",
        targetTranslation = "Ayah sedang mengelap jendela ruang tamu.",
        correctAnswer = "Ayah sedang mengelap jendela ruang tamu.",
        illustrationRes = 0,
        audioToSpeak = "爸爸正在擦客厅的窗户。",
        options = listOf(
            "Ayah sedang mengelap jendela ruang tamu.",
            "Tolong masukkan sampah ke dalam tong.",
            "Kakak sangat pandai bermain pingpong.",
            "Tolong teruskan pesan ini."
        )
    ),

    Exercise(
        id = "u89_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong masukkan sampah ke dalam tong.",
        targetHanzi = "请 把 垃圾 放 进 桶里。",
        targetPinyin = "Qǐng bǎ lājī fàng jìn tǒnglǐ.",
        wordChips = listOf("进:jìn", "把:bǎ", "垃圾:lājī", "请:Qǐng", "放:fàng", "桶里。:tǒnglǐ."),
        correctAnswer = "请,把,垃圾,放,进,桶里。",
        illustrationRes = 0,
        audioToSpeak = "请把垃圾放进桶里。"
    ),

    Exercise(
        id = "u89_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah sedang mengelap jendela ruang tamu.",
        targetHanzi = "爸爸 正在 擦 客厅 的 窗户。",
        targetPinyin = "Bàba zhèngzài cā kètīng de chuānghu.",
        wordChips = listOf("爸爸:Bàba", "的:de", "客厅:kètīng", "窗户。:chuānghu.", "擦:cā", "正在:zhèngzài"),
        correctAnswer = "爸爸,正在,擦,客厅,的,窗户。",
        audioToSpeak = "爸爸正在擦客厅的窗户。"
    )
)
