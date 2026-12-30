package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage5Part1Exercises = listOf(
    Exercise(
        id = "u157_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在医院实习。",
        targetPinyin = "Wǒ zài yīyuàn shíxí.",
        targetTranslation = "Saya magang di rumah sakit.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "实习。:shíxí.", "医院:yīyuàn", "我:Wǒ"),
        correctAnswer = "我,在,医院,实习。",
        audioToSpeak = "我在医院实习。"
    ),
    Exercise(
        id = "u157_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个手机很好操作。",
        targetPinyin = "Zhège shǒujī hěn hǎo cāozuò.",
        targetTranslation = "Ponsel ini sangat mudah dioperasikan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "手机:shǒujī", "操作。:cāozuò.", "这个:Zhège", "好:hǎo"),
        correctAnswer = "这个,手机,很,好,操作。",
        audioToSpeak = "这个手机很好操作。"
    ),
    Exercise(
        id = "u157_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在医院实习。",
        targetPinyin = "Wǒ zài yīyuàn shíxí.",
        targetTranslation = "Saya magang di rumah sakit.",
        sentenceWithBlank = "____ 在 医院 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "实习。:shíxí.", "在:zài", "医院:yīyuàn"),
        correctAnswer = "我,实习。",
        audioToSpeak = "我在医院实习。"
    ),
    Exercise(
        id = "u157_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个手机很好操作。",
        targetPinyin = "Zhège shǒujī hěn hǎo cāozuò.",
        targetTranslation = "Ponsel ini sangat mudah dioperasikan.",
        sentenceWithBlank = "____ 手机 很 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "操作。:cāozuò.", "很:hěn", "手机:shǒujī"),
        correctAnswer = "这个,操作。",
        audioToSpeak = "这个手机很好操作。"
    ),
    Exercise(
        id = "u157_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实习",
        targetPinyin = "shíxí",
        targetTranslation = "Magang",
        correctAnswer = "Magang",
        audioToSpeak = "实习",
        pictureOptions = listOf(
            PictureOption("u157_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u157_s5_p1_opt1_1", "Magang", "", R.drawable.art_edu_study, true),
            PictureOption("u157_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u157_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u157_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实践",
        targetPinyin = "shíjiàn",
        targetTranslation = "Mempraktikkan / praktik",
        correctAnswer = "Mempraktikkan / praktik",
        audioToSpeak = "实践",
        pictureOptions = listOf(
            PictureOption("u157_s5_p1_opt2_1", "Mempraktikkan / praktik", "", R.drawable.art_cal_today, true),
            PictureOption("u157_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u157_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u157_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u157_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "操作",
        targetPinyin = "cāozuò",
        targetTranslation = "Mengoperasikan",
        correctAnswer = "Mengoperasikan",
        audioToSpeak = "操作",
        pictureOptions = listOf(
            PictureOption("u157_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u157_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u157_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u157_s5_p1_q3_pc1_opt2", "Mengoperasikan", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u157_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s5_p1_m3_1", "实习", "shíxí", "Magang"),
            MatchPairItem("u157_s5_p1_m3_2", "实践", "shíjiàn", "Mempraktikkan / praktik"),
            MatchPairItem("u157_s5_p1_m3_3", "操作", "cāozuò", "Mengoperasikan")
        )
    ),

    Exercise(
        id = "u157_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Magang",
        sentenceWithBlank = "实习 (________)",
        targetHanzi = "实习",
        targetPinyin = "shíxí",
        correctAnswer = "shixi",
        keyboardKeys = listOf("s", "h", "i", "x", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "实习"
    ),

    Exercise(
        id = "u157_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempraktikkan / praktik",
        sentenceWithBlank = "实践 (________)",
        targetHanzi = "实践",
        targetPinyin = "shíjiàn",
        correctAnswer = "shijian",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "实践"
    ),

    Exercise(
        id = "u157_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 医院 实习。",
        targetPinyin = "Wǒ zài yīyuàn shíxí.",
        targetTranslation = "Saya magang di rumah sakit.",
        correctAnswer = "Saya magang di rumah sakit.",
        audioToSpeak = "我在医院实习。",
        options = listOf(
            "Saya magang di rumah sakit.",
            "Tim ini bekerja sama dengan sangat baik.",
            "Tolong tutup bukunya.",
            "Kombinasi ini sangat bagus dilihat."
        )
    ),

    Exercise(
        id = "u157_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 手机 很 好 操作。",
        targetPinyin = "Zhège shǒujī hěn hǎo cāozuò.",
        targetTranslation = "Ponsel ini sangat mudah dioperasikan.",
        correctAnswer = "Ponsel ini sangat mudah dioperasikan.",
        illustrationRes = 0,
        audioToSpeak = "这个手机很好操作。",
        options = listOf(
            "Ponsel ini sangat mudah dioperasikan.",
            "Belajar perlu banyak mengikuti praktik sosial.",
            "Dia mengajari saya cara mengoperasikan komputer.",
            "Anggaplah tempat ini seperti rumah."
        )
    ),

    Exercise(
        id = "u157_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya magang di rumah sakit.",
        targetHanzi = "我 在 医院 实习。",
        targetPinyin = "Wǒ zài yīyuàn shíxí.",
        wordChips = listOf("在:zài", "实习。:shíxí.", "医院:yīyuàn", "我:Wǒ"),
        correctAnswer = "我,在,医院,实习。",
        illustrationRes = 0,
        audioToSpeak = "我在医院实习。"
    ),

    Exercise(
        id = "u157_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel ini sangat mudah dioperasikan.",
        targetHanzi = "这个 手机 很 好 操作。",
        targetPinyin = "Zhège shǒujī hěn hǎo cāozuò.",
        wordChips = listOf("很:hěn", "手机:shǒujī", "操作。:cāozuò.", "这个:Zhège", "好:hǎo"),
        correctAnswer = "这个,手机,很,好,操作。",
        audioToSpeak = "这个手机很好操作。"
    )
)

val bab157Stage5Part2Exercises = listOf(
    Exercise(
        id = "u157_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实践",
        targetPinyin = "shíjiàn",
        targetTranslation = "Mempraktikkan / praktik",
        correctAnswer = "Mempraktikkan / praktik",
        audioToSpeak = "实践",
        pictureOptions = listOf(
            PictureOption("u157_s5_p2_opt1_1", "Mempraktikkan / praktik", "", R.drawable.art_calendar_clock, true),
            PictureOption("u157_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u157_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u157_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u157_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "操作",
        targetPinyin = "cāozuò",
        targetTranslation = "Mengoperasikan",
        correctAnswer = "Mengoperasikan",
        audioToSpeak = "操作",
        pictureOptions = listOf(
            PictureOption("u157_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u157_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u157_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u157_s5_p2_opt2_1", "Mengoperasikan", "", R.drawable.art_sport_soccer, true)
        )
    ),

    Exercise(
        id = "u157_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实习",
        targetPinyin = "shíxí",
        targetTranslation = "Magang",
        correctAnswer = "Magang",
        audioToSpeak = "实习",
        pictureOptions = listOf(
            PictureOption("u157_s5_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u157_s5_p2_q3_pc1_opt2", "Magang", "", R.drawable.art_edu_study, true),
            PictureOption("u157_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u157_s5_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u157_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s5_p2_m3_1", "实习", "shíxí", "Magang"),
            MatchPairItem("u157_s5_p2_m3_2", "实践", "shíjiàn", "Mempraktikkan / praktik"),
            MatchPairItem("u157_s5_p2_m3_3", "操作", "cāozuò", "Mengoperasikan")
        )
    ),

    Exercise(
        id = "u157_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempraktikkan / praktik",
        sentenceWithBlank = "实践 (________)",
        targetHanzi = "实践",
        targetPinyin = "shíjiàn",
        correctAnswer = "shijian",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "实践"
    ),

    Exercise(
        id = "u157_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengoperasikan",
        sentenceWithBlank = "操作 (________)",
        targetHanzi = "操作",
        targetPinyin = "cāozuò",
        correctAnswer = "caozuo",
        keyboardKeys = listOf("c", "a", "o", "z", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "操作"
    ),

    Exercise(
        id = "u157_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 需要 多 参加 社会 实践。",
        targetPinyin = "Xuéxí xūyào duō cānjiā shèhuì shíjiàn.",
        targetTranslation = "Belajar perlu banyak mengikuti praktik sosial.",
        correctAnswer = "Belajar perlu banyak mengikuti praktik sosial.",
        audioToSpeak = "学习需要多参加社会实践。",
        options = listOf(
            "Belajar perlu banyak mengikuti praktik sosial.",
            "Tolong tutup bukunya.",
            "Kombinasi ini sangat bagus dilihat.",
            "Kita harus menggabungkan belajar dan bekerja."
        )
    ),

    Exercise(
        id = "u157_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 教 我 怎么 操作 电脑。",
        targetPinyin = "Tā jiāo wǒ zěnme cāozuò diànnǎo.",
        targetTranslation = "Dia mengajari saya cara mengoperasikan komputer.",
        correctAnswer = "Dia mengajari saya cara mengoperasikan komputer.",
        illustrationRes = 0,
        audioToSpeak = "他教我怎么操作电脑。",
        options = listOf(
            "Dia mengajari saya cara mengoperasikan komputer.",
            "Belajar perlu banyak mengikuti praktik sosial.",
            "Anggaplah tempat ini seperti rumah.",
            "Kemampuan menyeluruhnya kuat."
        )
    ),

    Exercise(
        id = "u157_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar perlu banyak mengikuti praktik sosial.",
        targetHanzi = "学习 需要 多 参加 社会 实践。",
        targetPinyin = "Xuéxí xūyào duō cānjiā shèhuì shíjiàn.",
        wordChips = listOf("学习:Xuéxí", "实践。:shíjiàn.", "参加:cānjiā", "需要:xūyào", "多:duō", "社会:shèhuì"),
        correctAnswer = "学习,需要,多,参加,社会,实践。",
        illustrationRes = 0,
        audioToSpeak = "学习需要多参加社会实践。"
    ),

    Exercise(
        id = "u157_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengajari saya cara mengoperasikan komputer.",
        targetHanzi = "他 教 我 怎么 操作 电脑。",
        targetPinyin = "Tā jiāo wǒ zěnme cāozuò diànnǎo.",
        wordChips = listOf("怎么:zěnme", "他:Tā", "操作:cāozuò", "电脑。:diànnǎo.", "我:wǒ", "教:jiāo"),
        correctAnswer = "他,教,我,怎么,操作,电脑。",
        audioToSpeak = "他教我怎么操作电脑。"
    )
)
