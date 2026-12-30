package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab210Stage3Part1Exercises = listOf(
    Exercise(
        id = "u210_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坦诚沟通可以消除彼此的误会",
        targetPinyin = "Tǎnchéng gōutōng kěyǐ xiāochú bǐcǐ de wùhuì",
        targetTranslation = "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
        dialogueSpeakerText = "游泳半小时可以消耗不少热量",
        dialogueSpeakerPinyin = "Yóuyǒng bàn xiǎoshí kěyǐ xiāohào bùshǎo rèliàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("彼此:bǐcǐ", "可以:kěyǐ", "的:de", "坦诚:Tǎnchéng", "消除:xiāochú", "沟通:gōutōng", "误会:wùhuì"),
        correctAnswer = "坦诚,沟通,可以,消除,彼此,的,误会",
        audioToSpeak = "坦诚沟通可以消除彼此的误会"
    ),
    Exercise(
        id = "u210_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "游泳半小时可以消耗不少热量",
        targetPinyin = "Yóuyǒng bàn xiǎoshí kěyǐ xiāohào bùshǎo rèliàng",
        targetTranslation = "Berenang setengah jam bisa membakar banyak kalori.",
        dialogueSpeakerText = "坦诚沟通可以消除彼此的误会",
        dialogueSpeakerPinyin = "Tǎnchéng gōutōng kěyǐ xiāochú bǐcǐ de wùhuì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("消耗:xiāohào", "游泳:Yóuyǒng", "半:bàn", "可以:kěyǐ", "不少:bùshǎo", "小时:xiǎoshí", "热量:rèliàng"),
        correctAnswer = "游泳,半,小时,可以,消耗,不少,热量",
        audioToSpeak = "游泳半小时可以消耗不少热量"
    ),
    Exercise(
        id = "u210_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坦诚沟通可以消除彼此的误会",
        targetPinyin = "Tǎnchéng gōutōng kěyǐ xiāochú bǐcǐ de wùhuì",
        targetTranslation = "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
        sentenceWithBlank = "____ 沟通 可以 消除 彼此 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坦诚:Tǎnchéng", "误会:wùhuì", "彼此:bǐcǐ", "可以:kěyǐ"),
        correctAnswer = "坦诚,误会",
        audioToSpeak = "坦诚沟通可以消除彼此的误会"
    ),
    Exercise(
        id = "u210_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "游泳半小时可以消耗不少热量",
        targetPinyin = "Yóuyǒng bàn xiǎoshí kěyǐ xiāohào bùshǎo rèliàng",
        targetTranslation = "Berenang setengah jam bisa membakar banyak kalori.",
        sentenceWithBlank = "____ 半 小时 可以 消耗 不少 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("游泳:Yóuyǒng", "热量:rèliàng", "消耗:xiāohào", "半:bàn"),
        correctAnswer = "游泳,热量",
        audioToSpeak = "游泳半小时可以消耗不少热量"
    ),
    Exercise(
        id = "u210_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消除",
        targetPinyin = "xiāochú",
        targetTranslation = "menghilangkan / melenyapkan",
        correctAnswer = "menghilangkan / melenyapkan",
        audioToSpeak = "消除",
        pictureOptions = listOf(
            PictureOption("u210_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u210_s3_p1_opt1_1", "menghilangkan / melenyapkan", "", R.drawable.art_digi_camera, true),
            PictureOption("u210_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u210_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u210_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消耗",
        targetPinyin = "xiāohào",
        targetTranslation = "menghabiskan",
        correctAnswer = "menghabiskan",
        audioToSpeak = "消耗",
        pictureOptions = listOf(
            PictureOption("u210_s3_p1_opt2_1", "menghabiskan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u210_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u210_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u210_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u210_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消灭",
        targetPinyin = "xiāomiè",
        targetTranslation = "membasmi / memusnahkan",
        correctAnswer = "membasmi / memusnahkan",
        audioToSpeak = "消灭",
        pictureOptions = listOf(
            PictureOption("u210_s3_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u210_s3_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u210_s3_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u210_s3_p1_q3_pc1_opt3", "membasmi / memusnahkan", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u210_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s3_p1_m3_1", "消除", "xiāochú", "menghilangkan / melenyapkan"),
            MatchPairItem("u210_s3_p1_m3_2", "消耗", "xiāohào", "menghabiskan"),
            MatchPairItem("u210_s3_p1_m3_3", "消灭", "xiāomiè", "membasmi / memusnahkan")
        )
    ),

    Exercise(
        id = "u210_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghilangkan / melenyapkan",
        sentenceWithBlank = "消除 (________)",
        targetHanzi = "消除",
        targetPinyin = "xiāochú",
        correctAnswer = "xiaochu",
        keyboardKeys = listOf("x", "i", "a", "o", "c", "h", "u", "e", "n", "g", "s", "t"),
        audioToSpeak = "消除"
    ),

    Exercise(
        id = "u210_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghabiskan",
        sentenceWithBlank = "消耗 (________)",
        targetHanzi = "消耗",
        targetPinyin = "xiāohào",
        correctAnswer = "xiaohao",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "消耗"
    ),

    Exercise(
        id = "u210_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坦诚 沟通 可以 消除 彼此 的 误会",
        targetPinyin = "Tǎnchéng gōutōng kěyǐ xiāochú bǐcǐ de wùhuì",
        targetTranslation = "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
        correctAnswer = "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
        audioToSpeak = "坦诚沟通可以消除彼此的误会",
        options = listOf(
            "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
            "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
            "Berenang setengah jam bisa membakar banyak kalori.",
            "Musim panas harus bersihkan genangan air untuk membasmi nyamuk."
        )
    ),

    Exercise(
        id = "u210_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "游泳 半 小时 可以 消耗 不少 热量",
        targetPinyin = "Yóuyǒng bàn xiǎoshí kěyǐ xiāohào bùshǎo rèliàng",
        targetTranslation = "Berenang setengah jam bisa membakar banyak kalori.",
        correctAnswer = "Berenang setengah jam bisa membakar banyak kalori.",
        illustrationRes = 0,
        audioToSpeak = "游泳半小时可以消耗不少热量",
        options = listOf(
            "Berenang setengah jam bisa membakar banyak kalori.",
            "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
            "Belanja mencapai seratus yuan bebas ongkos kirim.",
            "Pertama kali berpidato wajar saja sedikit gugup."
        )
    ),

    Exercise(
        id = "u210_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
        targetHanzi = "坦诚 沟通 可以 消除 彼此 的 误会",
        targetPinyin = "Tǎnchéng gōutōng kěyǐ xiāochú bǐcǐ de wùhuì",
        wordChips = listOf("彼此:bǐcǐ", "可以:kěyǐ", "的:de", "坦诚:Tǎnchéng", "消除:xiāochú", "沟通:gōutōng", "误会:wùhuì"),
        correctAnswer = "坦诚,沟通,可以,消除,彼此,的,误会",
        illustrationRes = 0,
        audioToSpeak = "坦诚沟通可以消除彼此的误会"
    ),

    Exercise(
        id = "u210_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berenang setengah jam bisa membakar banyak kalori.",
        targetHanzi = "游泳 半 小时 可以 消耗 不少 热量",
        targetPinyin = "Yóuyǒng bàn xiǎoshí kěyǐ xiāohào bùshǎo rèliàng",
        wordChips = listOf("消耗:xiāohào", "游泳:Yóuyǒng", "半:bàn", "可以:kěyǐ", "不少:bùshǎo", "小时:xiǎoshí", "热量:rèliàng"),
        correctAnswer = "游泳,半,小时,可以,消耗,不少,热量",
        audioToSpeak = "游泳半小时可以消耗不少热量"
    )
)

val bab210Stage3Part2Exercises = listOf(
    Exercise(
        id = "u210_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消耗",
        targetPinyin = "xiāohào",
        targetTranslation = "menghabiskan",
        correctAnswer = "menghabiskan",
        audioToSpeak = "消耗",
        pictureOptions = listOf(
            PictureOption("u210_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u210_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u210_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u210_s3_p2_opt1_1", "menghabiskan", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u210_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消灭",
        targetPinyin = "xiāomiè",
        targetTranslation = "membasmi / memusnahkan",
        correctAnswer = "membasmi / memusnahkan",
        audioToSpeak = "消灭",
        pictureOptions = listOf(
            PictureOption("u210_s3_p2_opt2_1", "membasmi / memusnahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u210_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u210_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u210_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u210_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消除",
        targetPinyin = "xiāochú",
        targetTranslation = "menghilangkan / melenyapkan",
        correctAnswer = "menghilangkan / melenyapkan",
        audioToSpeak = "消除",
        pictureOptions = listOf(
            PictureOption("u210_s3_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u210_s3_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u210_s3_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u210_s3_p2_q3_pc1_opt1", "menghilangkan / melenyapkan", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u210_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s3_p2_m3_1", "消除", "xiāochú", "menghilangkan / melenyapkan"),
            MatchPairItem("u210_s3_p2_m3_2", "消耗", "xiāohào", "menghabiskan"),
            MatchPairItem("u210_s3_p2_m3_3", "消灭", "xiāomiè", "membasmi / memusnahkan")
        )
    ),

    Exercise(
        id = "u210_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghabiskan",
        sentenceWithBlank = "消耗 (________)",
        targetHanzi = "消耗",
        targetPinyin = "xiāohào",
        correctAnswer = "xiaohao",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "消耗"
    ),

    Exercise(
        id = "u210_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membasmi / memusnahkan",
        sentenceWithBlank = "消灭 (________)",
        targetHanzi = "消灭",
        targetPinyin = "xiāomiè",
        correctAnswer = "xiaomie",
        keyboardKeys = listOf("x", "i", "a", "o", "m", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "消灭"
    ),

    Exercise(
        id = "u210_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 要 注意 清理 积水 消灭 蚊虫",
        targetPinyin = "Xiàtiān yào zhùyì qīnglǐ jīshuǐ xiāomiè wénchóng",
        targetTranslation = "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.",
        correctAnswer = "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.",
        audioToSpeak = "夏天要注意清理积水消灭蚊虫",
        options = listOf(
            "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.",
            "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
            "Berenang setengah jam bisa membakar banyak kalori.",
            "Berendam air hangat sangat efektif menghilangkan lelah seharian."
        )
    ),

    Exercise(
        id = "u210_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "泡 个 热水澡 能 很 好 地 消除 一 天 的 疲劳",
        targetPinyin = "Pào ge rèshuǐzǎo néng hěn hǎo de xiāochú yì tiān de píláo",
        targetTranslation = "Berendam air hangat sangat efektif menghilangkan lelah seharian.",
        correctAnswer = "Berendam air hangat sangat efektif menghilangkan lelah seharian.",
        illustrationRes = 0,
        audioToSpeak = "泡个热水澡能很好地消除一天的疲劳",
        options = listOf(
            "Berendam air hangat sangat efektif menghilangkan lelah seharian.",
            "Belanja mencapai seratus yuan bebas ongkos kirim.",
            "Pertama kali berpidato wajar saja sedikit gugup.",
            "Sekolah setiap semester mengadakan latihan pemadam kebakaran."
        )
    ),

    Exercise(
        id = "u210_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.",
        targetHanzi = "夏天 要 注意 清理 积水 消灭 蚊虫",
        targetPinyin = "Xiàtiān yào zhùyì qīnglǐ jīshuǐ xiāomiè wénchóng",
        wordChips = listOf("蚊虫:wénchóng", "夏天:Xiàtiān", "积水:jīshuǐ", "清理:qīnglǐ", "要:yào", "注意:zhùyì", "消灭:xiāomiè"),
        correctAnswer = "夏天,要,注意,清理,积水,消灭,蚊虫",
        illustrationRes = 0,
        audioToSpeak = "夏天要注意清理积水消灭蚊虫"
    ),

    Exercise(
        id = "u210_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berendam air hangat sangat efektif menghilangkan lelah seharian.",
        targetHanzi = "泡 个 热水澡 能 很 好 地 消除 一 天 的 疲劳",
        targetPinyin = "Pào ge rèshuǐzǎo néng hěn hǎo de xiāochú yì tiān de píláo",
        wordChips = listOf("的:de", "消除:xiāochú", "地:de", "热水澡:rèshuǐzǎo", "泡:Pào", "一:yì", "能:néng", "天:tiān", "很:hěn", "疲劳:píláo", "好:hǎo", "个:ge"),
        correctAnswer = "泡,个,热水澡,能,很,好,地,消除,一,天,的,疲劳",
        audioToSpeak = "泡个热水澡能很好地消除一天的疲劳"
    )
)
