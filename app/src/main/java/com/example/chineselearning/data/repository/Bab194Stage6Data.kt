package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab194Stage6Part1Exercises = listOf(
    Exercise(
        id = "u194_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他在路边伸手拦了一辆出租车",
        targetPinyin = "Tā zài lùbiān shēnshǒu lán le yí liàng chūzūchē",
        targetTranslation = "Dia melambaikan tangan di pinggir jalan menyetop taksi.",
        dialogueSpeakerText = "自己做错了事别赖别人",
        dialogueSpeakerPinyin = "Zìjǐ zuò cuò le shì bié lài biérén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("出租车:chūzūchē", "伸手:shēnshǒu", "路边:lùbiān", "他:Tā", "拦:lán", "辆:liàng", "了:le", "在:zài", "一:yí"),
        correctAnswer = "他,在,路边,伸手,拦,了,一,辆,出租车",
        audioToSpeak = "他在路边伸手拦了一辆出租车"
    ),
    Exercise(
        id = "u194_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "自己做错了事别赖别人",
        targetPinyin = "Zìjǐ zuò cuò le shì bié lài biérén",
        targetTranslation = "Salah sendiri jangan menyalahkan orang lain.",
        dialogueSpeakerText = "他在路边伸手拦了一辆出租车",
        dialogueSpeakerPinyin = "Tā zài lùbiān shēnshǒu lán le yí liàng chūzūchē",
        dialogueBlankIsFirst = false,
        wordChips = listOf("错:cuò", "事:shì", "别:bié", "别人:biérén", "了:le", "做:zuò", "赖:lài", "自己:Zìjǐ"),
        correctAnswer = "自己,做,错,了,事,别,赖,别人",
        audioToSpeak = "自己做错了事别赖别人"
    ),
    Exercise(
        id = "u194_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他在路边伸手拦了一辆出租车",
        targetPinyin = "Tā zài lùbiān shēnshǒu lán le yí liàng chūzūchē",
        targetTranslation = "Dia melambaikan tangan di pinggir jalan menyetop taksi.",
        sentenceWithBlank = "____ 在 路边 伸手 拦 了 一 辆 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "出租车:chūzūchē", "伸手:shēnshǒu", "路边:lùbiān"),
        correctAnswer = "他,出租车",
        audioToSpeak = "他在路边伸手拦了一辆出租车"
    ),
    Exercise(
        id = "u194_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "自己做错了事别赖别人",
        targetPinyin = "Zìjǐ zuò cuò le shì bié lài biérén",
        targetTranslation = "Salah sendiri jangan menyalahkan orang lain.",
        sentenceWithBlank = "____ 做 错 了 事 别 赖 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("自己:Zìjǐ", "别人:biérén", "错:cuò", "事:shì"),
        correctAnswer = "自己,别人",
        audioToSpeak = "自己做错了事别赖别人"
    ),
    Exercise(
        id = "u194_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拦",
        targetPinyin = "lán",
        targetTranslation = "menghadang / menghentikan",
        correctAnswer = "menghadang / menghentikan",
        audioToSpeak = "拦",
        pictureOptions = listOf(
            PictureOption("u194_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u194_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u194_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u194_s6_p1_opt1_1", "menghadang / menghentikan", "", R.drawable.art_trans_taxi, true)
        )
    ),

    Exercise(
        id = "u194_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赖",
        targetPinyin = "lài",
        targetTranslation = "menyalahkan / bermalasan",
        correctAnswer = "menyalahkan / bermalasan",
        audioToSpeak = "赖",
        pictureOptions = listOf(
            PictureOption("u194_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u194_s6_p1_opt2_1", "menyalahkan / bermalasan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u194_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u194_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u194_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捕",
        targetPinyin = "bǔ",
        targetTranslation = "menangkap (ikan/buruan)",
        correctAnswer = "menangkap (ikan/buruan)",
        audioToSpeak = "捕",
        pictureOptions = listOf(
            PictureOption("u194_s6_p1_q3_pc1_opt1", "menangkap (ikan/buruan)", "", R.drawable.art_eval_trophy, true),
            PictureOption("u194_s6_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u194_s6_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u194_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u194_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s6_p1_m3_1", "拦", "lán", "menghadang / menghentikan"),
            MatchPairItem("u194_s6_p1_m3_2", "赖", "lài", "menyalahkan / bermalasan"),
            MatchPairItem("u194_s6_p1_m3_3", "捕", "bǔ", "menangkap (ikan/buruan)")
        )
    ),

    Exercise(
        id = "u194_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadang / menghentikan",
        sentenceWithBlank = "拦 (________)",
        targetHanzi = "拦",
        targetPinyin = "lán",
        correctAnswer = "lan",
        keyboardKeys = listOf("l", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "拦"
    ),

    Exercise(
        id = "u194_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalahkan / bermalasan",
        sentenceWithBlank = "赖 (________)",
        targetHanzi = "赖",
        targetPinyin = "lài",
        correctAnswer = "lai",
        keyboardKeys = listOf("l", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "赖"
    ),

    Exercise(
        id = "u194_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 路边 伸手 拦 了 一 辆 出租车",
        targetPinyin = "Tā zài lùbiān shēnshǒu lán le yí liàng chūzūchē",
        targetTranslation = "Dia melambaikan tangan di pinggir jalan menyetop taksi.",
        correctAnswer = "Dia melambaikan tangan di pinggir jalan menyetop taksi.",
        audioToSpeak = "他在路边伸手拦了一辆出租车",
        options = listOf(
            "Dia melambaikan tangan di pinggir jalan menyetop taksi.",
            "Antarteman tidak seharusnya saling menipu.",
            "Sepuluh tahun berlalu pemandangan di sini tetap indah.",
            "Apa pun yang terjadi persahabatan kita tetap sama."
        )
    ),

    Exercise(
        id = "u194_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "自己 做 错 了 事 别 赖 别人",
        targetPinyin = "Zìjǐ zuò cuò le shì bié lài biérén",
        targetTranslation = "Salah sendiri jangan menyalahkan orang lain.",
        correctAnswer = "Salah sendiri jangan menyalahkan orang lain.",
        illustrationRes = 0,
        audioToSpeak = "自己做错了事别赖别人",
        options = listOf(
            "Salah sendiri jangan menyalahkan orang lain.",
            "Dia melambaikan tangan di pinggir jalan menyetop taksi.",
            "Nelayan pagi-pagi melaut menangkap ikan.",
            "Akhir pekan saya suka bermalasan lebih lama di tempat tidur."
        )
    ),

    Exercise(
        id = "u194_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia melambaikan tangan di pinggir jalan menyetop taksi.",
        targetHanzi = "他 在 路边 伸手 拦 了 一 辆 出租车",
        targetPinyin = "Tā zài lùbiān shēnshǒu lán le yí liàng chūzūchē",
        wordChips = listOf("出租车:chūzūchē", "伸手:shēnshǒu", "路边:lùbiān", "他:Tā", "拦:lán", "辆:liàng", "了:le", "在:zài", "一:yí"),
        correctAnswer = "他,在,路边,伸手,拦,了,一,辆,出租车",
        illustrationRes = 0,
        audioToSpeak = "他在路边伸手拦了一辆出租车"
    ),

    Exercise(
        id = "u194_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Salah sendiri jangan menyalahkan orang lain.",
        targetHanzi = "自己 做 错 了 事 别 赖 别人",
        targetPinyin = "Zìjǐ zuò cuò le shì bié lài biérén",
        wordChips = listOf("错:cuò", "事:shì", "别:bié", "别人:biérén", "了:le", "做:zuò", "赖:lài", "自己:Zìjǐ"),
        correctAnswer = "自己,做,错,了,事,别,赖,别人",
        audioToSpeak = "自己做错了事别赖别人"
    )
)

val bab194Stage6Part2Exercises = listOf(
    Exercise(
        id = "u194_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赖",
        targetPinyin = "lài",
        targetTranslation = "menyalahkan / bermalasan",
        correctAnswer = "menyalahkan / bermalasan",
        audioToSpeak = "赖",
        pictureOptions = listOf(
            PictureOption("u194_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u194_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u194_s6_p2_opt1_1", "menyalahkan / bermalasan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u194_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u194_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捕",
        targetPinyin = "bǔ",
        targetTranslation = "menangkap (ikan/buruan)",
        correctAnswer = "menangkap (ikan/buruan)",
        audioToSpeak = "捕",
        pictureOptions = listOf(
            PictureOption("u194_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u194_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u194_s6_p2_opt2_1", "menangkap (ikan/buruan)", "", R.drawable.art_eval_trophy, true),
            PictureOption("u194_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u194_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拦",
        targetPinyin = "lán",
        targetTranslation = "menghadang / menghentikan",
        correctAnswer = "menghadang / menghentikan",
        audioToSpeak = "拦",
        pictureOptions = listOf(
            PictureOption("u194_s6_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u194_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u194_s6_p2_q3_pc1_opt1", "menghadang / menghentikan", "", R.drawable.art_trans_taxi, true),
            PictureOption("u194_s6_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u194_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s6_p2_m3_1", "拦", "lán", "menghadang / menghentikan"),
            MatchPairItem("u194_s6_p2_m3_2", "赖", "lài", "menyalahkan / bermalasan"),
            MatchPairItem("u194_s6_p2_m3_3", "捕", "bǔ", "menangkap (ikan/buruan)")
        )
    ),

    Exercise(
        id = "u194_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalahkan / bermalasan",
        sentenceWithBlank = "赖 (________)",
        targetHanzi = "赖",
        targetPinyin = "lài",
        correctAnswer = "lai",
        keyboardKeys = listOf("l", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "赖"
    ),

    Exercise(
        id = "u194_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangkap (ikan/buruan)",
        sentenceWithBlank = "捕 (________)",
        targetHanzi = "捕",
        targetPinyin = "bǔ",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "捕"
    ),

    Exercise(
        id = "u194_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "渔民 清晨 出海 捕 鱼",
        targetPinyin = "Yúmín qīngchén chūhǎi bǔ yú",
        targetTranslation = "Nelayan pagi-pagi melaut menangkap ikan.",
        correctAnswer = "Nelayan pagi-pagi melaut menangkap ikan.",
        audioToSpeak = "渔民清晨出海捕鱼",
        options = listOf(
            "Nelayan pagi-pagi melaut menangkap ikan.",
            "Sepuluh tahun berlalu pemandangan di sini tetap indah.",
            "Apa pun yang terjadi persahabatan kita tetap sama.",
            "Kakak sebelum pensiun adalah seorang prajurit unggul."
        )
    ),

    Exercise(
        id = "u194_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 喜欢 在 床上 多 赖 一会儿",
        targetPinyin = "Zhōumò wǒ xǐhuan zài chuángshàng duō lài yíhuìr",
        targetTranslation = "Akhir pekan saya suka bermalasan lebih lama di tempat tidur.",
        correctAnswer = "Akhir pekan saya suka bermalasan lebih lama di tempat tidur.",
        illustrationRes = 0,
        audioToSpeak = "周末我喜欢在床上多赖一会儿",
        options = listOf(
            "Akhir pekan saya suka bermalasan lebih lama di tempat tidur.",
            "Salah sendiri jangan menyalahkan orang lain.",
            "Nelayan pagi-pagi melaut menangkap ikan.",
            "Tolong bantu saya merekatkan kardus dengan lakban."
        )
    ),

    Exercise(
        id = "u194_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nelayan pagi-pagi melaut menangkap ikan.",
        targetHanzi = "渔民 清晨 出海 捕 鱼",
        targetPinyin = "Yúmín qīngchén chūhǎi bǔ yú",
        wordChips = listOf("清晨:qīngchén", "出海:chūhǎi", "捕:bǔ", "渔民:Yúmín", "鱼:yú"),
        correctAnswer = "渔民,清晨,出海,捕,鱼",
        illustrationRes = 0,
        audioToSpeak = "渔民清晨出海捕鱼"
    ),

    Exercise(
        id = "u194_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya suka bermalasan lebih lama di tempat tidur.",
        targetHanzi = "周末 我 喜欢 在 床上 多 赖 一会儿",
        targetPinyin = "Zhōumò wǒ xǐhuan zài chuángshàng duō lài yíhuìr",
        wordChips = listOf("周末:Zhōumò", "在:zài", "喜欢:xǐhuan", "床上:chuángshàng", "赖:lài", "多:duō", "我:wǒ", "一会儿:yíhuìr"),
        correctAnswer = "周末,我,喜欢,在,床上,多,赖,一会儿",
        audioToSpeak = "周末我喜欢在床上多赖一会儿"
    )
)
