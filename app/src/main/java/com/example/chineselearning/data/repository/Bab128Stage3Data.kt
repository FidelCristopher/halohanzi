package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab128Stage3Part1Exercises = listOf(
    Exercise(
        id = "u128_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我最近睡眠不足。",
        targetPinyin = "Wǒ zuìjìn shuìmián bùzú.",
        targetTranslation = "Saya belakangan kurang tidur.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("睡眠:shuìmián", "我:Wǒ", "不足。:bùzú.", "最近:zuìjìn"),
        correctAnswer = "我,最近,睡眠,不足。",
        audioToSpeak = "我最近睡眠不足。"
    ),
    Exercise(
        id = "u128_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是不良习惯。",
        targetPinyin = "Zhèshì bùliáng xíguàn.",
        targetTranslation = "Ini adalah kebiasaan buruk.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这是:Zhèshì", "习惯。:xíguàn.", "不良:bùliáng"),
        correctAnswer = "这是,不良,习惯。",
        audioToSpeak = "这是不良习惯。"
    ),
    Exercise(
        id = "u128_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我最近睡眠不足。",
        targetPinyin = "Wǒ zuìjìn shuìmián bùzú.",
        targetTranslation = "Saya belakangan kurang tidur.",
        sentenceWithBlank = "____ 最近 睡眠 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "不足。:bùzú.", "睡眠:shuìmián", "最近:zuìjìn"),
        correctAnswer = "我,不足。",
        audioToSpeak = "我最近睡眠不足。"
    ),
    Exercise(
        id = "u128_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是不良习惯。",
        targetPinyin = "Zhèshì bùliáng xíguàn.",
        targetTranslation = "Ini adalah kebiasaan buruk.",
        sentenceWithBlank = "____ 不良 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "习惯。:xíguàn.", "不良:bùliáng", "睡眠:shuìmián"),
        correctAnswer = "这是,习惯。",
        audioToSpeak = "这是不良习惯。"
    ),
    Exercise(
        id = "u128_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不足",
        targetPinyin = "bùzú",
        targetTranslation = "kurang, tidak cukup",
        correctAnswer = "kurang, tidak cukup",
        audioToSpeak = "不足",
        pictureOptions = listOf(
            PictureOption("u128_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u128_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u128_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u128_s3_p1_opt1_1", "kurang, tidak cukup", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u128_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不良",
        targetPinyin = "bùliáng",
        targetTranslation = "buruk, tidak sehat",
        correctAnswer = "buruk, tidak sehat",
        audioToSpeak = "不良",
        pictureOptions = listOf(
            PictureOption("u128_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u128_s3_p1_opt2_1", "buruk, tidak sehat", "", R.drawable.art_med_healthy, true),
            PictureOption("u128_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u128_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u128_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不符",
        targetPinyin = "bùfú",
        targetTranslation = "tidak sesuai",
        correctAnswer = "tidak sesuai",
        audioToSpeak = "不符",
        pictureOptions = listOf(
            PictureOption("u128_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u128_s3_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u128_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u128_s3_p1_q3_pc1_opt4", "tidak sesuai", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u128_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s3_p1_m3_1", "不足", "bùzú", "kurang, tidak cukup"),
            MatchPairItem("u128_s3_p1_m3_2", "不良", "bùliáng", "buruk, tidak sehat"),
            MatchPairItem("u128_s3_p1_m3_3", "不符", "bùfú", "tidak sesuai")
        )
    ),

    Exercise(
        id = "u128_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurang, tidak cukup",
        sentenceWithBlank = "不足 (________)",
        targetHanzi = "不足",
        targetPinyin = "bùzú",
        correctAnswer = "buzu",
        keyboardKeys = listOf("b", "u", "z", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不足"
    ),

    Exercise(
        id = "u128_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buruk, tidak sehat",
        sentenceWithBlank = "不良 (________)",
        targetHanzi = "不良",
        targetPinyin = "bùliáng",
        correctAnswer = "buliang",
        keyboardKeys = listOf("b", "u", "l", "i", "a", "n", "g", "e", "o", "h", "s", "t"),
        audioToSpeak = "不良"
    ),

    Exercise(
        id = "u128_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最近 睡眠 不足。",
        targetPinyin = "Wǒ zuìjìn shuìmián bùzú.",
        targetTranslation = "Saya belakangan kurang tidur.",
        correctAnswer = "Saya belakangan kurang tidur.",
        audioToSpeak = "我最近睡眠不足。",
        options = listOf(
            "Saya belakangan kurang tidur.",
            "Setelah minum obat tidak ada reaksi buruk.",
            "Ini adalah kebiasaan buruk.",
            "Laporan ini sama sekali tidak sesuai fakta."
        )
    ),

    Exercise(
        id = "u128_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 不良 习惯。",
        targetPinyin = "Zhèshì bùliáng xíguàn.",
        targetTranslation = "Ini adalah kebiasaan buruk.",
        correctAnswer = "Ini adalah kebiasaan buruk.",
        illustrationRes = 0,
        audioToSpeak = "这是不良习惯。",
        options = listOf(
            "Ini adalah kebiasaan buruk.",
            "Saya tidak pernah minum kopi.",
            "Hari ini panasnya luar biasa.",
            "Dia semalam sayangnya terkena flu berat."
        )
    ),

    Exercise(
        id = "u128_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya belakangan kurang tidur.",
        targetHanzi = "我 最近 睡眠 不足。",
        targetPinyin = "Wǒ zuìjìn shuìmián bùzú.",
        wordChips = listOf("睡眠:shuìmián", "我:Wǒ", "不足。:bùzú.", "最近:zuìjìn"),
        correctAnswer = "我,最近,睡眠,不足。",
        illustrationRes = 0,
        audioToSpeak = "我最近睡眠不足。"
    ),

    Exercise(
        id = "u128_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah kebiasaan buruk.",
        targetHanzi = "这是 不良 习惯。",
        targetPinyin = "Zhèshì bùliáng xíguàn.",
        wordChips = listOf("这是:Zhèshì", "习惯。:xíguàn.", "不良:bùliáng"),
        correctAnswer = "这是,不良,习惯。",
        audioToSpeak = "这是不良习惯。"
    )
)

val bab128Stage3Part2Exercises = listOf(
    Exercise(
        id = "u128_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不良",
        targetPinyin = "bùliáng",
        targetTranslation = "buruk, tidak sehat",
        correctAnswer = "buruk, tidak sehat",
        audioToSpeak = "不良",
        pictureOptions = listOf(
            PictureOption("u128_s3_p2_opt1_1", "buruk, tidak sehat", "", R.drawable.art_med_healthy, true),
            PictureOption("u128_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u128_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u128_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u128_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不符",
        targetPinyin = "bùfú",
        targetTranslation = "tidak sesuai",
        correctAnswer = "tidak sesuai",
        audioToSpeak = "不符",
        pictureOptions = listOf(
            PictureOption("u128_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u128_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u128_s3_p2_opt2_1", "tidak sesuai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u128_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u128_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不足",
        targetPinyin = "bùzú",
        targetTranslation = "kurang, tidak cukup",
        correctAnswer = "kurang, tidak cukup",
        audioToSpeak = "不足",
        pictureOptions = listOf(
            PictureOption("u128_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u128_s3_p2_q3_pc1_opt1", "kurang, tidak cukup", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u128_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u128_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u128_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s3_p2_m3_1", "不足", "bùzú", "kurang, tidak cukup"),
            MatchPairItem("u128_s3_p2_m3_2", "不良", "bùliáng", "buruk, tidak sehat"),
            MatchPairItem("u128_s3_p2_m3_3", "不符", "bùfú", "tidak sesuai")
        )
    ),

    Exercise(
        id = "u128_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buruk, tidak sehat",
        sentenceWithBlank = "不良 (________)",
        targetHanzi = "不良",
        targetPinyin = "bùliáng",
        correctAnswer = "buliang",
        keyboardKeys = listOf("b", "u", "l", "i", "a", "n", "g", "e", "o", "h", "s", "t"),
        audioToSpeak = "不良"
    ),

    Exercise(
        id = "u128_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak sesuai",
        sentenceWithBlank = "不符 (________)",
        targetHanzi = "不符",
        targetPinyin = "bùfú",
        correctAnswer = "bufu",
        keyboardKeys = listOf("b", "u", "f", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不符"
    ),

    Exercise(
        id = "u128_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 报告 和 事实 完全 不符。",
        targetPinyin = "Zhèfèn bàogào hé shìshí wánquán bùfú.",
        targetTranslation = "Laporan ini sama sekali tidak sesuai fakta.",
        correctAnswer = "Laporan ini sama sekali tidak sesuai fakta.",
        audioToSpeak = "这份报告和事实完全不符。",
        options = listOf(
            "Laporan ini sama sekali tidak sesuai fakta.",
            "Saya belakangan kurang tidur.",
            "Ini adalah kebiasaan buruk.",
            "Kita harus mengubah kebiasaan buruk begadang."
        )
    ),

    Exercise(
        id = "u128_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们要 改掉 熬夜 的 不良 习惯。",
        targetPinyin = "Wǒmenyào gǎidiào áoyè de bùliáng xíguàn.",
        targetTranslation = "Kita harus mengubah kebiasaan buruk begadang.",
        correctAnswer = "Kita harus mengubah kebiasaan buruk begadang.",
        illustrationRes = 0,
        audioToSpeak = "我们要改掉熬夜的不良习惯。",
        options = listOf(
            "Kita harus mengubah kebiasaan buruk begadang.",
            "Hari ini panasnya luar biasa.",
            "Dia semalam sayangnya terkena flu berat.",
            "Perut sakit luar biasa, cepat ke rumah sakit."
        )
    ),

    Exercise(
        id = "u128_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Laporan ini sama sekali tidak sesuai fakta.",
        targetHanzi = "这份 报告 和 事实 完全 不符。",
        targetPinyin = "Zhèfèn bàogào hé shìshí wánquán bùfú.",
        wordChips = listOf("不符。:bùfú.", "这份:Zhèfèn", "完全:wánquán", "报告:bàogào", "和:hé", "事实:shìshí"),
        correctAnswer = "这份,报告,和,事实,完全,不符。",
        illustrationRes = 0,
        audioToSpeak = "这份报告和事实完全不符。"
    ),

    Exercise(
        id = "u128_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus mengubah kebiasaan buruk begadang.",
        targetHanzi = "我们要 改掉 熬夜 的 不良 习惯。",
        targetPinyin = "Wǒmenyào gǎidiào áoyè de bùliáng xíguàn.",
        wordChips = listOf("熬夜:áoyè", "习惯。:xíguàn.", "我们要:Wǒmenyào", "不良:bùliáng", "的:de", "改掉:gǎidiào"),
        correctAnswer = "我们要,改掉,熬夜,的,不良,习惯。",
        audioToSpeak = "我们要改掉熬夜的不良习惯。"
    )
)
