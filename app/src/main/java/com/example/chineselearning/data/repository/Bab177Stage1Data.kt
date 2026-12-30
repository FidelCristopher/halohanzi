package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage1Part1Exercises = listOf(
    Exercise(
        id = "u177_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间没有变动。",
        targetPinyin = "Shíjiān méiyǒu biàndòng.",
        targetTranslation = "Waktunya tidak berubah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("没有:méiyǒu", "变动。:biàndòng.", "时间:Shíjiān"),
        correctAnswer = "时间,没有,变动。",
        audioToSpeak = "时间没有变动。"
    ),
    Exercise(
        id = "u177_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雪很快化了。",
        targetPinyin = "Xuě hěnkuài huà le.",
        targetTranslation = "Saljunya cepat mencair.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("化:huà", "雪:Xuě", "很快:hěnkuài", "了。:le."),
        correctAnswer = "雪,很快,化,了。",
        audioToSpeak = "雪很快化了。"
    ),
    Exercise(
        id = "u177_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间没有变动。",
        targetPinyin = "Shíjiān méiyǒu biàndòng.",
        targetTranslation = "Waktunya tidak berubah.",
        sentenceWithBlank = "____ 没有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "变动。:biàndòng.", "没有:méiyǒu", "化:huà"),
        correctAnswer = "时间,变动。",
        audioToSpeak = "时间没有变动。"
    ),
    Exercise(
        id = "u177_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雪很快化了。",
        targetPinyin = "Xuě hěnkuài huà le.",
        targetTranslation = "Saljunya cepat mencair.",
        sentenceWithBlank = "____ 很快 化 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雪:Xuě", "了。:le.", "化:huà", "很快:hěnkuài"),
        correctAnswer = "雪,了。",
        audioToSpeak = "雪很快化了。"
    ),
    Exercise(
        id = "u177_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变动",
        targetPinyin = "biàndòng",
        targetTranslation = "berubah, perubahan",
        correctAnswer = "berubah, perubahan",
        audioToSpeak = "变动",
        pictureOptions = listOf(
            PictureOption("u177_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u177_s1_p1_opt1_1", "berubah, perubahan", "", R.drawable.art_nature_bird, true),
            PictureOption("u177_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u177_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转变",
        targetPinyin = "zhuǎnbiàn",
        targetTranslation = "berubah, bertransformasi",
        correctAnswer = "berubah, bertransformasi",
        audioToSpeak = "转变",
        pictureOptions = listOf(
            PictureOption("u177_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u177_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u177_s1_p1_opt2_1", "berubah, bertransformasi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u177_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u177_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化",
        targetPinyin = "huà",
        targetTranslation = "mencair",
        correctAnswer = "mencair",
        audioToSpeak = "化",
        pictureOptions = listOf(
            PictureOption("u177_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u177_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u177_s1_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u177_s1_p1_q3_pc1_opt2", "mencair", "", R.drawable.art_weather_snow, true)
        )
    ),
    Exercise(
        id = "u177_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s1_p1_m3_1", "变动", "biàndòng", "berubah, perubahan"),
            MatchPairItem("u177_s1_p1_m3_2", "转变", "zhuǎnbiàn", "berubah, bertransformasi"),
            MatchPairItem("u177_s1_p1_m3_3", "化", "huà", "mencair")
        )
    ),

    Exercise(
        id = "u177_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah, perubahan",
        sentenceWithBlank = "变动 (________)",
        targetHanzi = "变动",
        targetPinyin = "biàndòng",
        correctAnswer = "biandong",
        keyboardKeys = listOf("b", "i", "a", "n", "d", "o", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "变动"
    ),

    Exercise(
        id = "u177_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah, bertransformasi",
        sentenceWithBlank = "转变 (________)",
        targetHanzi = "转变",
        targetPinyin = "zhuǎnbiàn",
        correctAnswer = "zhuanbian",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "b", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "转变"
    ),

    Exercise(
        id = "u177_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 没有 变动。",
        targetPinyin = "Shíjiān méiyǒu biàndòng.",
        targetTranslation = "Waktunya tidak berubah.",
        correctAnswer = "Waktunya tidak berubah.",
        audioToSpeak = "时间没有变动。",
        options = listOf(
            "Waktunya tidak berubah.",
            "Belakangan ini harga sayur naik.",
            "Matahari perlahan terbit.",
            "Tahun ini jumlah siswa bertambah cukup banyak."
        )
    ),

    Exercise(
        id = "u177_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "雪 很快 化 了。",
        targetPinyin = "Xuě hěnkuài huà le.",
        targetTranslation = "Saljunya cepat mencair.",
        correctAnswer = "Saljunya cepat mencair.",
        illustrationRes = 0,
        audioToSpeak = "雪很快化了。",
        options = listOf(
            "Saljunya cepat mencair.",
            "Tahun ini jumlah siswa bertambah cukup banyak.",
            "Harga rumah di sini terus meningkat.",
            "Cuaca mulai membaik."
        )
    ),

    Exercise(
        id = "u177_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktunya tidak berubah.",
        targetHanzi = "时间 没有 变动。",
        targetPinyin = "Shíjiān méiyǒu biàndòng.",
        wordChips = listOf("没有:méiyǒu", "变动。:biàndòng.", "时间:Shíjiān"),
        correctAnswer = "时间,没有,变动。",
        illustrationRes = 0,
        audioToSpeak = "时间没有变动。"
    ),

    Exercise(
        id = "u177_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saljunya cepat mencair.",
        targetHanzi = "雪 很快 化 了。",
        targetPinyin = "Xuě hěnkuài huà le.",
        wordChips = listOf("化:huà", "雪:Xuě", "很快:hěnkuài", "了。:le."),
        correctAnswer = "雪,很快,化,了。",
        audioToSpeak = "雪很快化了。"
    )
)

val bab177Stage1Part2Exercises = listOf(
    Exercise(
        id = "u177_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转变",
        targetPinyin = "zhuǎnbiàn",
        targetTranslation = "berubah, bertransformasi",
        correctAnswer = "berubah, bertransformasi",
        audioToSpeak = "转变",
        pictureOptions = listOf(
            PictureOption("u177_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u177_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u177_s1_p2_opt1_1", "berubah, bertransformasi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u177_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u177_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化",
        targetPinyin = "huà",
        targetTranslation = "mencair",
        correctAnswer = "mencair",
        audioToSpeak = "化",
        pictureOptions = listOf(
            PictureOption("u177_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u177_s1_p2_opt2_1", "mencair", "", R.drawable.art_weather_snow, true),
            PictureOption("u177_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u177_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u177_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变动",
        targetPinyin = "biàndòng",
        targetTranslation = "berubah, perubahan",
        correctAnswer = "berubah, perubahan",
        audioToSpeak = "变动",
        pictureOptions = listOf(
            PictureOption("u177_s1_p2_q3_pc1_opt4", "berubah, perubahan", "", R.drawable.art_nature_bird, true),
            PictureOption("u177_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u177_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u177_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s1_p2_m3_1", "变动", "biàndòng", "berubah, perubahan"),
            MatchPairItem("u177_s1_p2_m3_2", "转变", "zhuǎnbiàn", "berubah, bertransformasi"),
            MatchPairItem("u177_s1_p2_m3_3", "化", "huà", "mencair")
        )
    ),

    Exercise(
        id = "u177_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah, bertransformasi",
        sentenceWithBlank = "转变 (________)",
        targetHanzi = "转变",
        targetPinyin = "zhuǎnbiàn",
        correctAnswer = "zhuanbian",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "b", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "转变"
    ),

    Exercise(
        id = "u177_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencair",
        sentenceWithBlank = "化 (________)",
        targetHanzi = "化",
        targetPinyin = "huà",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "化"
    ),

    Exercise(
        id = "u177_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 想法 已经 转变 了。",
        targetPinyin = "Tā de xiǎngfǎ yǐjīng zhuǎnbiàn le.",
        targetTranslation = "Pemikirannya sudah berubah.",
        correctAnswer = "Pemikirannya sudah berubah.",
        audioToSpeak = "他的想法已经转变了。",
        options = listOf(
            "Pemikirannya sudah berubah.",
            "Matahari perlahan terbit.",
            "Tahun ini jumlah siswa bertambah cukup banyak.",
            "Harga rumah di sini terus meningkat."
        )
    ),

    Exercise(
        id = "u177_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 的 计划 有 点儿 变动。",
        targetPinyin = "Wǒmen de jìhuà yǒu diǎnr biàndòng.",
        targetTranslation = "Rencana kita ada sedikit perubahan.",
        correctAnswer = "Rencana kita ada sedikit perubahan.",
        illustrationRes = 0,
        audioToSpeak = "我们的计划有点儿变动。",
        options = listOf(
            "Rencana kita ada sedikit perubahan.",
            "Harga rumah di sini terus meningkat.",
            "Cuaca mulai membaik.",
            "Situasi sekarang sangat baik."
        )
    ),

    Exercise(
        id = "u177_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemikirannya sudah berubah.",
        targetHanzi = "他 的 想法 已经 转变 了。",
        targetPinyin = "Tā de xiǎngfǎ yǐjīng zhuǎnbiàn le.",
        wordChips = listOf("他:Tā", "已经:yǐjīng", "的:de", "转变:zhuǎnbiàn", "了。:le.", "想法:xiǎngfǎ"),
        correctAnswer = "他,的,想法,已经,转变,了。",
        illustrationRes = 0,
        audioToSpeak = "他的想法已经转变了。"
    ),

    Exercise(
        id = "u177_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana kita ada sedikit perubahan.",
        targetHanzi = "我们 的 计划 有 点儿 变动。",
        targetPinyin = "Wǒmen de jìhuà yǒu diǎnr biàndòng.",
        wordChips = listOf("的:de", "变动。:biàndòng.", "有:yǒu", "我们:Wǒmen", "计划:jìhuà", "点儿:diǎnr"),
        correctAnswer = "我们,的,计划,有,点儿,变动。",
        audioToSpeak = "我们的计划有点儿变动。"
    )
)
