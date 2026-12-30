package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab143Stage3Part1Exercises = listOf(
    Exercise(
        id = "u143_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个房间空间很大。",
        targetPinyin = "Zhège fángjiān kōngjiān hěn dà.",
        targetTranslation = "Ruang kamar ini sangat besar.",
        dialogueSpeakerText = "飞机在空中飞。",
        dialogueSpeakerPinyin = "Fēijī zài kōngzhōng fēi.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大。:dà.", "空间:kōngjiān", "房间:fángjiān", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,房间,空间,很,大。",
        audioToSpeak = "这个房间空间很大。"
    ),
    Exercise(
        id = "u143_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "飞机在空中飞。",
        targetPinyin = "Fēijī zài kōngzhōng fēi.",
        targetTranslation = "Pesawat terbang di udara.",
        dialogueSpeakerText = "这个房间空间很大。",
        dialogueSpeakerPinyin = "Zhège fángjiān kōngjiān hěn dà.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("飞。:fēi.", "空中:kōngzhōng", "在:zài", "飞机:Fēijī"),
        correctAnswer = "飞机,在,空中,飞。",
        audioToSpeak = "飞机在空中飞。"
    ),
    Exercise(
        id = "u143_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个房间空间很大。",
        targetPinyin = "Zhège fángjiān kōngjiān hěn dà.",
        targetTranslation = "Ruang kamar ini sangat besar.",
        sentenceWithBlank = "____ 房间 空间 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "大。:dà.", "空间:kōngjiān", "房间:fángjiān"),
        correctAnswer = "这个,大。",
        audioToSpeak = "这个房间空间很大。"
    ),
    Exercise(
        id = "u143_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "飞机在空中飞。",
        targetPinyin = "Fēijī zài kōngzhōng fēi.",
        targetTranslation = "Pesawat terbang di udara.",
        sentenceWithBlank = "____ 在 空中 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("飞机:Fēijī", "飞。:fēi.", "空中:kōngzhōng", "在:zài"),
        correctAnswer = "飞机,飞。",
        audioToSpeak = "飞机在空中飞。"
    ),
    Exercise(
        id = "u143_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空间",
        targetPinyin = "kōngjiān",
        targetTranslation = "ruang",
        correctAnswer = "ruang",
        audioToSpeak = "空间",
        pictureOptions = listOf(
            PictureOption("u143_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u143_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u143_s3_p1_opt1_1", "ruang", "", R.drawable.art_tour_airport, true),
            PictureOption("u143_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u143_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空中",
        targetPinyin = "kōngzhōng",
        targetTranslation = "di udara, angkasa",
        correctAnswer = "di udara, angkasa",
        audioToSpeak = "空中",
        pictureOptions = listOf(
            PictureOption("u143_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u143_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s3_p1_opt2_1", "di udara, angkasa", "", R.drawable.art_tour_airport, true)
        )
    ),

    Exercise(
        id = "u143_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表面",
        targetPinyin = "biǎomiàn",
        targetTranslation = "permukaan",
        correctAnswer = "permukaan",
        audioToSpeak = "表面",
        pictureOptions = listOf(
            PictureOption("u143_s3_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u143_s3_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u143_s3_p1_q3_pc1_opt1", "permukaan", "", R.drawable.art_body_face, true)
        )
    ),
    Exercise(
        id = "u143_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s3_p1_m3_1", "空间", "kōngjiān", "ruang"),
            MatchPairItem("u143_s3_p1_m3_2", "空中", "kōngzhōng", "di udara, angkasa"),
            MatchPairItem("u143_s3_p1_m3_3", "表面", "biǎomiàn", "permukaan")
        )
    ),

    Exercise(
        id = "u143_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang",
        sentenceWithBlank = "空间 (________)",
        targetHanzi = "空间",
        targetPinyin = "kōngjiān",
        correctAnswer = "kongjian",
        keyboardKeys = listOf("k", "o", "n", "g", "j", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "空间"
    ),

    Exercise(
        id = "u143_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di udara, angkasa",
        sentenceWithBlank = "空中 (________)",
        targetHanzi = "空中",
        targetPinyin = "kōngzhōng",
        correctAnswer = "kongzhong",
        keyboardKeys = listOf("k", "o", "n", "g", "z", "h", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "空中"
    ),

    Exercise(
        id = "u143_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 房间 空间 很 大。",
        targetPinyin = "Zhège fángjiān kōngjiān hěn dà.",
        targetTranslation = "Ruang kamar ini sangat besar.",
        correctAnswer = "Ruang kamar ini sangat besar.",
        audioToSpeak = "这个房间空间很大。",
        options = listOf(
            "Ruang kamar ini sangat besar.",
            "Di tengah alun-alun ada sebuah jam besar.",
            "Pesawat terbang di udara.",
            "Permukaan meja dilap dengan sangat bersih."
        )
    ),

    Exercise(
        id = "u143_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "飞机 在 空中 飞。",
        targetPinyin = "Fēijī zài kōngzhōng fēi.",
        targetTranslation = "Pesawat terbang di udara.",
        correctAnswer = "Pesawat terbang di udara.",
        illustrationRes = 0,
        audioToSpeak = "飞机在空中飞。",
        options = listOf(
            "Pesawat terbang di udara.",
            "Kotak ini berbentuk persegi.",
            "Silakan berjalan menyusuri jalan ini.",
            "Lihat masalah dari sisi yang berbeda."
        )
    ),

    Exercise(
        id = "u143_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ruang kamar ini sangat besar.",
        targetHanzi = "这个 房间 空间 很 大。",
        targetPinyin = "Zhège fángjiān kōngjiān hěn dà.",
        wordChips = listOf("大。:dà.", "空间:kōngjiān", "房间:fángjiān", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,房间,空间,很,大。",
        illustrationRes = 0,
        audioToSpeak = "这个房间空间很大。"
    ),

    Exercise(
        id = "u143_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pesawat terbang di udara.",
        targetHanzi = "飞机 在 空中 飞。",
        targetPinyin = "Fēijī zài kōngzhōng fēi.",
        wordChips = listOf("飞。:fēi.", "空中:kōngzhōng", "在:zài", "飞机:Fēijī"),
        correctAnswer = "飞机,在,空中,飞。",
        audioToSpeak = "飞机在空中飞。"
    )
)

val bab143Stage3Part2Exercises = listOf(
    Exercise(
        id = "u143_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空中",
        targetPinyin = "kōngzhōng",
        targetTranslation = "di udara, angkasa",
        correctAnswer = "di udara, angkasa",
        audioToSpeak = "空中",
        pictureOptions = listOf(
            PictureOption("u143_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u143_s3_p2_opt1_1", "di udara, angkasa", "", R.drawable.art_tour_airport, true),
            PictureOption("u143_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u143_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u143_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表面",
        targetPinyin = "biǎomiàn",
        targetTranslation = "permukaan",
        correctAnswer = "permukaan",
        audioToSpeak = "表面",
        pictureOptions = listOf(
            PictureOption("u143_s3_p2_opt2_1", "permukaan", "", R.drawable.art_body_face, true),
            PictureOption("u143_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u143_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u143_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u143_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空间",
        targetPinyin = "kōngjiān",
        targetTranslation = "ruang",
        correctAnswer = "ruang",
        audioToSpeak = "空间",
        pictureOptions = listOf(
            PictureOption("u143_s3_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u143_s3_p2_q3_pc1_opt4", "ruang", "", R.drawable.art_tour_airport, true),
            PictureOption("u143_s3_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u143_s3_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u143_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s3_p2_m3_1", "空间", "kōngjiān", "ruang"),
            MatchPairItem("u143_s3_p2_m3_2", "空中", "kōngzhōng", "di udara, angkasa"),
            MatchPairItem("u143_s3_p2_m3_3", "表面", "biǎomiàn", "permukaan")
        )
    ),

    Exercise(
        id = "u143_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di udara, angkasa",
        sentenceWithBlank = "空中 (________)",
        targetHanzi = "空中",
        targetPinyin = "kōngzhōng",
        correctAnswer = "kongzhong",
        keyboardKeys = listOf("k", "o", "n", "g", "z", "h", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "空中"
    ),

    Exercise(
        id = "u143_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan",
        sentenceWithBlank = "表面 (________)",
        targetHanzi = "表面",
        targetPinyin = "biǎomiàn",
        correctAnswer = "biaomian",
        keyboardKeys = listOf("b", "i", "a", "o", "m", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "表面"
    ),

    Exercise(
        id = "u143_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 表面 擦 得 非常 干净。",
        targetPinyin = "Zhuōzi biǎomiàn cā de fēicháng gānjìng.",
        targetTranslation = "Permukaan meja dilap dengan sangat bersih.",
        correctAnswer = "Permukaan meja dilap dengan sangat bersih.",
        audioToSpeak = "桌子表面擦得非常干净。",
        options = listOf(
            "Permukaan meja dilap dengan sangat bersih.",
            "Ruang kamar ini sangat besar.",
            "Pesawat terbang di udara.",
            "Kita membutuhkan lebih banyak ruang bebas."
        )
    ),

    Exercise(
        id = "u143_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 需要 更多 自由 的 空间。",
        targetPinyin = "Wǒmen xūyào gèngduō zìyóu de kōngjiān.",
        targetTranslation = "Kita membutuhkan lebih banyak ruang bebas.",
        correctAnswer = "Kita membutuhkan lebih banyak ruang bebas.",
        illustrationRes = 0,
        audioToSpeak = "我们需要更多自由的空间。",
        options = listOf(
            "Kita membutuhkan lebih banyak ruang bebas.",
            "Silakan berjalan menyusuri jalan ini.",
            "Lihat masalah dari sisi yang berbeda.",
            "Semua orang berjalan santai menyusuri tepi sungai."
        )
    ),

    Exercise(
        id = "u143_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permukaan meja dilap dengan sangat bersih.",
        targetHanzi = "桌子 表面 擦 得 非常 干净。",
        targetPinyin = "Zhuōzi biǎomiàn cā de fēicháng gānjìng.",
        wordChips = listOf("得:de", "非常:fēicháng", "干净。:gānjìng.", "表面:biǎomiàn", "桌子:Zhuōzi", "擦:cā"),
        correctAnswer = "桌子,表面,擦,得,非常,干净。",
        illustrationRes = 0,
        audioToSpeak = "桌子表面擦得非常干净。"
    ),

    Exercise(
        id = "u143_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita membutuhkan lebih banyak ruang bebas.",
        targetHanzi = "我们 需要 更多 自由 的 空间。",
        targetPinyin = "Wǒmen xūyào gèngduō zìyóu de kōngjiān.",
        wordChips = listOf("的:de", "更多:gèngduō", "我们:Wǒmen", "自由:zìyóu", "空间。:kōngjiān.", "需要:xūyào"),
        correctAnswer = "我们,需要,更多,自由,的,空间。",
        audioToSpeak = "我们需要更多自由的空间。"
    )
)
