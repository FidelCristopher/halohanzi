package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab193Stage6Part1Exercises = listOf(
    Exercise(
        id = "u193_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下雨了我们先去屋檐下避避雨",
        targetPinyin = "Xiàyǔ le wǒmen xiān qù wūyán xià bì bìyǔ",
        targetTranslation = "Hujan turun, ayo kita berteduh di bawah atap dulu.",
        dialogueSpeakerText = "只要肯下工夫一定能学好",
        dialogueSpeakerPinyin = "Zhǐyào kěn xià gōngfu yídìng néng xué hǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("先:xiān", "去:qù", "我们:wǒmen", "了:le", "屋檐:wūyán", "避雨:bìyǔ", "下:xià", "避:bì", "下雨:Xiàyǔ"),
        correctAnswer = "下雨,了,我们,先,去,屋檐,下,避,避雨",
        audioToSpeak = "下雨了我们先去屋檐下避避雨"
    ),
    Exercise(
        id = "u193_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只要肯下工夫一定能学好",
        targetPinyin = "Zhǐyào kěn xià gōngfu yídìng néng xué hǎo",
        targetTranslation = "Asal mau berusaha tekun pasti bisa menguasainya.",
        dialogueSpeakerText = "下雨了我们先去屋檐下避避雨",
        dialogueSpeakerPinyin = "Xiàyǔ le wǒmen xiān qù wūyán xià bì bìyǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学:xué", "工夫:gōngfu", "只要:Zhǐyào", "好:hǎo", "能:néng", "下:xià", "一定:yídìng", "肯:kěn"),
        correctAnswer = "只要,肯,下,工夫,一定,能,学,好",
        audioToSpeak = "只要肯下工夫一定能学好"
    ),
    Exercise(
        id = "u193_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下雨了我们先去屋檐下避避雨",
        targetPinyin = "Xiàyǔ le wǒmen xiān qù wūyán xià bì bìyǔ",
        targetTranslation = "Hujan turun, ayo kita berteduh di bawah atap dulu.",
        sentenceWithBlank = "____ 了 我们 先 去 屋檐 下 避 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下雨:Xiàyǔ", "避雨:bìyǔ", "先:xiān", "去:qù"),
        correctAnswer = "下雨,避雨",
        audioToSpeak = "下雨了我们先去屋檐下避避雨"
    ),
    Exercise(
        id = "u193_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只要肯下工夫一定能学好",
        targetPinyin = "Zhǐyào kěn xià gōngfu yídìng néng xué hǎo",
        targetTranslation = "Asal mau berusaha tekun pasti bisa menguasainya.",
        sentenceWithBlank = "____ 肯 下 工夫 一定 能 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只要:Zhǐyào", "好:hǎo", "学:xué", "工夫:gōngfu"),
        correctAnswer = "只要,好",
        audioToSpeak = "只要肯下工夫一定能学好"
    ),
    Exercise(
        id = "u193_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "避",
        targetPinyin = "bì",
        targetTranslation = "menghindar / berteduh",
        correctAnswer = "menghindar / berteduh",
        audioToSpeak = "避",
        pictureOptions = listOf(
            PictureOption("u193_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u193_s6_p1_opt1_1", "menghindar / berteduh", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u193_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u193_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u193_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肯",
        targetPinyin = "kěn",
        targetTranslation = "bersedia / mau",
        correctAnswer = "bersedia / mau",
        audioToSpeak = "肯",
        pictureOptions = listOf(
            PictureOption("u193_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u193_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u193_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u193_s6_p1_opt2_1", "bersedia / mau", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u193_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成",
        targetPinyin = "chéng",
        targetTranslation = "menjadi",
        correctAnswer = "menjadi",
        audioToSpeak = "成",
        pictureOptions = listOf(
            PictureOption("u193_s6_p1_q3_pc1_opt1", "menjadi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u193_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u193_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u193_s6_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u193_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s6_p1_m3_1", "避", "bì", "menghindar / berteduh"),
            MatchPairItem("u193_s6_p1_m3_2", "肯", "kěn", "bersedia / mau"),
            MatchPairItem("u193_s6_p1_m3_3", "成", "chéng", "menjadi")
        )
    ),

    Exercise(
        id = "u193_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghindar / berteduh",
        sentenceWithBlank = "避 (________)",
        targetHanzi = "避",
        targetPinyin = "bì",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "避"
    ),

    Exercise(
        id = "u193_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersedia / mau",
        sentenceWithBlank = "肯 (________)",
        targetHanzi = "肯",
        targetPinyin = "kěn",
        correctAnswer = "ken",
        keyboardKeys = listOf("k", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "肯"
    ),

    Exercise(
        id = "u193_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雨 了 我们 先 去 屋檐 下 避 避雨",
        targetPinyin = "Xiàyǔ le wǒmen xiān qù wūyán xià bì bìyǔ",
        targetTranslation = "Hujan turun, ayo kita berteduh di bawah atap dulu.",
        correctAnswer = "Hujan turun, ayo kita berteduh di bawah atap dulu.",
        audioToSpeak = "下雨了我们先去屋檐下避避雨",
        options = listOf(
            "Hujan turun, ayo kita berteduh di bawah atap dulu.",
            "Tolong jaga baik-baik barang berharga Anda.",
            "Fokus kerja perusahaan tahun ini adalah riset produk.",
            "Saat bermain ski harus jaga pusat keseimbangan tubuh."
        )
    ),

    Exercise(
        id = "u193_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 肯 下 工夫 一定 能 学 好",
        targetPinyin = "Zhǐyào kěn xià gōngfu yídìng néng xué hǎo",
        targetTranslation = "Asal mau berusaha tekun pasti bisa menguasainya.",
        correctAnswer = "Asal mau berusaha tekun pasti bisa menguasainya.",
        illustrationRes = 0,
        audioToSpeak = "只要肯下工夫一定能学好",
        options = listOf(
            "Asal mau berusaha tekun pasti bisa menguasainya.",
            "Hujan turun, ayo kita berteduh di bawah atap dulu.",
            "Urusan ini akhirnya berhasil diselesaikan.",
            "Dia sangat ramah selalu mau membantu orang lain."
        )
    ),

    Exercise(
        id = "u193_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan turun, ayo kita berteduh di bawah atap dulu.",
        targetHanzi = "下雨 了 我们 先 去 屋檐 下 避 避雨",
        targetPinyin = "Xiàyǔ le wǒmen xiān qù wūyán xià bì bìyǔ",
        wordChips = listOf("先:xiān", "去:qù", "我们:wǒmen", "了:le", "屋檐:wūyán", "避雨:bìyǔ", "下:xià", "避:bì", "下雨:Xiàyǔ"),
        correctAnswer = "下雨,了,我们,先,去,屋檐,下,避,避雨",
        illustrationRes = 0,
        audioToSpeak = "下雨了我们先去屋檐下避避雨"
    ),

    Exercise(
        id = "u193_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asal mau berusaha tekun pasti bisa menguasainya.",
        targetHanzi = "只要 肯 下 工夫 一定 能 学 好",
        targetPinyin = "Zhǐyào kěn xià gōngfu yídìng néng xué hǎo",
        wordChips = listOf("学:xué", "工夫:gōngfu", "只要:Zhǐyào", "好:hǎo", "能:néng", "下:xià", "一定:yídìng", "肯:kěn"),
        correctAnswer = "只要,肯,下,工夫,一定,能,学,好",
        audioToSpeak = "只要肯下工夫一定能学好"
    )
)

val bab193Stage6Part2Exercises = listOf(
    Exercise(
        id = "u193_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肯",
        targetPinyin = "kěn",
        targetTranslation = "bersedia / mau",
        correctAnswer = "bersedia / mau",
        audioToSpeak = "肯",
        pictureOptions = listOf(
            PictureOption("u193_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u193_s6_p2_opt1_1", "bersedia / mau", "", R.drawable.art_fam_home, true),
            PictureOption("u193_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u193_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u193_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成",
        targetPinyin = "chéng",
        targetTranslation = "menjadi",
        correctAnswer = "menjadi",
        audioToSpeak = "成",
        pictureOptions = listOf(
            PictureOption("u193_s6_p2_opt2_1", "menjadi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u193_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u193_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u193_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u193_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "避",
        targetPinyin = "bì",
        targetTranslation = "menghindar / berteduh",
        correctAnswer = "menghindar / berteduh",
        audioToSpeak = "避",
        pictureOptions = listOf(
            PictureOption("u193_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u193_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u193_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u193_s6_p2_q3_pc1_opt2", "menghindar / berteduh", "", R.drawable.art_cloth_umbrella, true)
        )
    ),
    Exercise(
        id = "u193_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s6_p2_m3_1", "避", "bì", "menghindar / berteduh"),
            MatchPairItem("u193_s6_p2_m3_2", "肯", "kěn", "bersedia / mau"),
            MatchPairItem("u193_s6_p2_m3_3", "成", "chéng", "menjadi")
        )
    ),

    Exercise(
        id = "u193_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersedia / mau",
        sentenceWithBlank = "肯 (________)",
        targetHanzi = "肯",
        targetPinyin = "kěn",
        correctAnswer = "ken",
        keyboardKeys = listOf("k", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "肯"
    ),

    Exercise(
        id = "u193_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjadi",
        sentenceWithBlank = "成 (________)",
        targetHanzi = "成",
        targetPinyin = "chéng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "成"
    ),

    Exercise(
        id = "u193_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 事 终于 办 成 了",
        targetPinyin = "Zhè jiàn shì zhōngyú bàn chéng le",
        targetTranslation = "Urusan ini akhirnya berhasil diselesaikan.",
        correctAnswer = "Urusan ini akhirnya berhasil diselesaikan.",
        audioToSpeak = "这件事终于办成了",
        options = listOf(
            "Urusan ini akhirnya berhasil diselesaikan.",
            "Fokus kerja perusahaan tahun ini adalah riset produk.",
            "Saat bermain ski harus jaga pusat keseimbangan tubuh.",
            "Porsi belanja daring dalam konsumsi semakin besar."
        )
    ),

    Exercise(
        id = "u193_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 非常 热心 总是 肯 帮 别人 的 忙",
        targetPinyin = "Tā fēicháng rèxīn zǒngshì kěn bāng biérén de máng",
        targetTranslation = "Dia sangat ramah selalu mau membantu orang lain.",
        correctAnswer = "Dia sangat ramah selalu mau membantu orang lain.",
        illustrationRes = 0,
        audioToSpeak = "他非常热心总是肯帮别人的忙",
        options = listOf(
            "Dia sangat ramah selalu mau membantu orang lain.",
            "Asal mau berusaha tekun pasti bisa menguasainya.",
            "Urusan ini akhirnya berhasil diselesaikan.",
            "Dokumenter itu memperkenalkan serigala di padang rumput."
        )
    ),

    Exercise(
        id = "u193_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Urusan ini akhirnya berhasil diselesaikan.",
        targetHanzi = "这 件 事 终于 办 成 了",
        targetPinyin = "Zhè jiàn shì zhōngyú bàn chéng le",
        wordChips = listOf("终于:zhōngyú", "件:jiàn", "办:bàn", "这:Zhè", "事:shì", "成:chéng", "了:le"),
        correctAnswer = "这,件,事,终于,办,成,了",
        illustrationRes = 0,
        audioToSpeak = "这件事终于办成了"
    ),

    Exercise(
        id = "u193_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat ramah selalu mau membantu orang lain.",
        targetHanzi = "他 非常 热心 总是 肯 帮 别人 的 忙",
        targetPinyin = "Tā fēicháng rèxīn zǒngshì kěn bāng biérén de máng",
        wordChips = listOf("的:de", "忙:máng", "非常:fēicháng", "肯:kěn", "他:Tā", "热心:rèxīn", "总是:zǒngshì", "别人:biérén", "帮:bāng"),
        correctAnswer = "他,非常,热心,总是,肯,帮,别人,的,忙",
        audioToSpeak = "他非常热心总是肯帮别人的忙"
    )
)
