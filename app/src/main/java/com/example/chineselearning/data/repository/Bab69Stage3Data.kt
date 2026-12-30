package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab69Stage3Part1Exercises = listOf(
    Exercise(
        id = "u69_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "结果很满意。",
        targetPinyin = "Jiéguǒ hěn mǎnyì.",
        targetTranslation = "Hasilnya sangat memuaskan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("结果:Jiéguǒ", "满意。:mǎnyì.", "很:hěn"),
        correctAnswer = "结果,很,满意。",
        audioToSpeak = "结果很满意。"
    ),
    Exercise(
        id = "u69_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个方法很有效。",
        targetPinyin = "Zhège fāngfǎ hěn yǒuxiào.",
        targetTranslation = "Metode ini sangat efektif.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "方法:fāngfǎ", "很:hěn", "有效。:yǒuxiào."),
        correctAnswer = "这个,方法,很,有效。",
        audioToSpeak = "这个方法很有效。"
    ),
    Exercise(
        id = "u69_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "结果很满意。",
        targetPinyin = "Jiéguǒ hěn mǎnyì.",
        targetTranslation = "Hasilnya sangat memuaskan.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("结果:Jiéguǒ", "满意。:mǎnyì.", "很:hěn", "这个:Zhège"),
        correctAnswer = "结果,满意。",
        audioToSpeak = "结果很满意。"
    ),
    Exercise(
        id = "u69_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个方法很有效。",
        targetPinyin = "Zhège fāngfǎ hěn yǒuxiào.",
        targetTranslation = "Metode ini sangat efektif.",
        sentenceWithBlank = "____ 方法 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "有效。:yǒuxiào.", "方法:fāngfǎ", "很:hěn"),
        correctAnswer = "这个,有效。",
        audioToSpeak = "这个方法很有效。"
    ),
    Exercise(
        id = "u69_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结果",
        targetPinyin = "jiéguǒ",
        targetTranslation = "Hasil / akibatnya",
        correctAnswer = "Hasil / akibatnya",
        audioToSpeak = "结果",
        pictureOptions = listOf(
            PictureOption("u69_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u69_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u69_s3_p1_opt1_1", "Hasil / akibatnya", "", R.drawable.art_eval_trophy, true),
            PictureOption("u69_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u69_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "效果",
        targetPinyin = "xiàoguǒ",
        targetTranslation = "Efek / hasil",
        correctAnswer = "Efek / hasil",
        audioToSpeak = "效果",
        pictureOptions = listOf(
            PictureOption("u69_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u69_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u69_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u69_s3_p1_opt2_1", "Efek / hasil", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u69_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有效",
        targetPinyin = "yǒuxiào",
        targetTranslation = "Efektif / berlaku",
        correctAnswer = "Efektif / berlaku",
        audioToSpeak = "有效",
        pictureOptions = listOf(
            PictureOption("u69_s3_p1_q3_pc1_opt1", "Efektif / berlaku", "", R.drawable.art_target_goal, true),
            PictureOption("u69_s3_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u69_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u69_s3_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u69_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s3_p1_m3_1", "结果", "jiéguǒ", "Hasil / akibatnya"),
            MatchPairItem("u69_s3_p1_m3_2", "效果", "xiàoguǒ", "Efek / hasil"),
            MatchPairItem("u69_s3_p1_m3_3", "有效", "yǒuxiào", "Efektif / berlaku")
        )
    ),

    Exercise(
        id = "u69_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hasil / akibatnya",
        sentenceWithBlank = "结果 (________)",
        targetHanzi = "结果",
        targetPinyin = "jiéguǒ",
        correctAnswer = "jieguo",
        keyboardKeys = listOf("j", "i", "e", "g", "u", "o", "a", "n", "h", "s", "t", "l"),
        audioToSpeak = "结果"
    ),

    Exercise(
        id = "u69_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Efek / hasil",
        sentenceWithBlank = "效果 (________)",
        targetHanzi = "效果",
        targetPinyin = "xiàoguǒ",
        correctAnswer = "xiaoguo",
        keyboardKeys = listOf("x", "i", "a", "o", "g", "u", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "效果"
    ),

    Exercise(
        id = "u69_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "结果 很 满意。",
        targetPinyin = "Jiéguǒ hěn mǎnyì.",
        targetTranslation = "Hasilnya sangat memuaskan.",
        correctAnswer = "Hasilnya sangat memuaskan.",
        audioToSpeak = "结果很满意。",
        options = listOf(
            "Hasilnya sangat memuaskan.",
            "Karyawan berprestasi mendapatkan bonus.",
            "Metode ini sangat efektif.",
            "Efek obat ini sangat bagus."
        )
    ),

    Exercise(
        id = "u69_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 方法 很 有效。",
        targetPinyin = "Zhège fāngfǎ hěn yǒuxiào.",
        targetTranslation = "Metode ini sangat efektif.",
        correctAnswer = "Metode ini sangat efektif.",
        illustrationRes = 0,
        audioToSpeak = "这个方法很有效。",
        options = listOf(
            "Metode ini sangat efektif.",
            "Bahasa Mandarin-nya sangat standar.",
            "Semoga pekerjaanmu lancar!",
            "Bahasa Mandarin-nya diucapkan dengan sangat fasih."
        )
    ),

    Exercise(
        id = "u69_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hasilnya sangat memuaskan.",
        targetHanzi = "结果 很 满意。",
        targetPinyin = "Jiéguǒ hěn mǎnyì.",
        wordChips = listOf("结果:Jiéguǒ", "满意。:mǎnyì.", "很:hěn"),
        correctAnswer = "结果,很,满意。",
        illustrationRes = 0,
        audioToSpeak = "结果很满意。"
    ),

    Exercise(
        id = "u69_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Metode ini sangat efektif.",
        targetHanzi = "这个 方法 很 有效。",
        targetPinyin = "Zhège fāngfǎ hěn yǒuxiào.",
        wordChips = listOf("这个:Zhège", "方法:fāngfǎ", "很:hěn", "有效。:yǒuxiào."),
        correctAnswer = "这个,方法,很,有效。",
        audioToSpeak = "这个方法很有效。"
    )
)

val bab69Stage3Part2Exercises = listOf(
    Exercise(
        id = "u69_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "效果",
        targetPinyin = "xiàoguǒ",
        targetTranslation = "Efek / hasil",
        correctAnswer = "Efek / hasil",
        audioToSpeak = "效果",
        pictureOptions = listOf(
            PictureOption("u69_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u69_s3_p2_opt1_1", "Efek / hasil", "", R.drawable.art_eval_trophy, true),
            PictureOption("u69_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u69_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u69_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有效",
        targetPinyin = "yǒuxiào",
        targetTranslation = "Efektif / berlaku",
        correctAnswer = "Efektif / berlaku",
        audioToSpeak = "有效",
        pictureOptions = listOf(
            PictureOption("u69_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u69_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u69_s3_p2_opt2_1", "Efektif / berlaku", "", R.drawable.art_target_goal, true),
            PictureOption("u69_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u69_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结果",
        targetPinyin = "jiéguǒ",
        targetTranslation = "Hasil / akibatnya",
        correctAnswer = "Hasil / akibatnya",
        audioToSpeak = "结果",
        pictureOptions = listOf(
            PictureOption("u69_s3_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u69_s3_p2_q3_pc1_opt4", "Hasil / akibatnya", "", R.drawable.art_food_tomato, true),
            PictureOption("u69_s3_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u69_s3_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u69_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s3_p2_m3_1", "结果", "jiéguǒ", "Hasil / akibatnya"),
            MatchPairItem("u69_s3_p2_m3_2", "效果", "xiàoguǒ", "Efek / hasil"),
            MatchPairItem("u69_s3_p2_m3_3", "有效", "yǒuxiào", "Efektif / berlaku")
        )
    ),

    Exercise(
        id = "u69_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Efek / hasil",
        sentenceWithBlank = "效果 (________)",
        targetHanzi = "效果",
        targetPinyin = "xiàoguǒ",
        correctAnswer = "xiaoguo",
        keyboardKeys = listOf("x", "i", "a", "o", "g", "u", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "效果"
    ),

    Exercise(
        id = "u69_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Efektif / berlaku",
        sentenceWithBlank = "有效 (________)",
        targetHanzi = "有效",
        targetPinyin = "yǒuxiào",
        correctAnswer = "youxiao",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "有效"
    ),

    Exercise(
        id = "u69_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 药 的 效果 非常 好。",
        targetPinyin = "Zhèzhǒng yào de xiàoguǒ fēicháng hǎo.",
        targetTranslation = "Efek obat ini sangat bagus.",
        correctAnswer = "Efek obat ini sangat bagus.",
        audioToSpeak = "这种药的效果非常好。",
        options = listOf(
            "Efek obat ini sangat bagus.",
            "Hasilnya sangat memuaskan.",
            "Metode ini sangat efektif.",
            "Semua orang sedang menunggu hasil pertandingan."
        )
    ),

    Exercise(
        id = "u69_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 在 等 比赛 结果。",
        targetPinyin = "Dàjiā dōu zài děng bǐsài jiéguǒ.",
        targetTranslation = "Semua orang sedang menunggu hasil pertandingan.",
        correctAnswer = "Semua orang sedang menunggu hasil pertandingan.",
        illustrationRes = 0,
        audioToSpeak = "大家都在等比赛结果。",
        options = listOf(
            "Semua orang sedang menunggu hasil pertandingan.",
            "Semoga pekerjaanmu lancar!",
            "Bahasa Mandarin-nya diucapkan dengan sangat fasih.",
            "Rapat hari ini berjalan dengan sangat lancar."
        )
    ),

    Exercise(
        id = "u69_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Efek obat ini sangat bagus.",
        targetHanzi = "这种 药 的 效果 非常 好。",
        targetPinyin = "Zhèzhǒng yào de xiàoguǒ fēicháng hǎo.",
        wordChips = listOf("这种:Zhèzhǒng", "好。:hǎo.", "药:yào", "效果:xiàoguǒ", "的:de", "非常:fēicháng"),
        correctAnswer = "这种,药,的,效果,非常,好。",
        illustrationRes = 0,
        audioToSpeak = "这种药的效果非常好。"
    ),

    Exercise(
        id = "u69_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang sedang menunggu hasil pertandingan.",
        targetHanzi = "大家 都 在 等 比赛 结果。",
        targetPinyin = "Dàjiā dōu zài děng bǐsài jiéguǒ.",
        wordChips = listOf("比赛:bǐsài", "大家:Dàjiā", "等:děng", "在:zài", "都:dōu", "结果。:jiéguǒ."),
        correctAnswer = "大家,都,在,等,比赛,结果。",
        audioToSpeak = "大家都在等比赛结果。"
    )
)
