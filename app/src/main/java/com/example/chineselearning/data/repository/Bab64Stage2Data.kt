package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab64Stage2Part1Exercises = listOf(
    Exercise(
        id = "u64_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他想成为老师。",
        targetPinyin = "Tā xiǎng chéngwéi lǎoshī.",
        targetTranslation = "Dia ingin menjadi guru.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("成为:chéngwéi", "想:xiǎng", "老师。:lǎoshī.", "他:Tā"),
        correctAnswer = "他,想,成为,老师。",
        audioToSpeak = "他想成为老师。"
    ),
    Exercise(
        id = "u64_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的目标很清楚。",
        targetPinyin = "Wǒ de mùbiāo hěn qīngchu.",
        targetTranslation = "Target saya sangat jelas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "目标:mùbiāo", "清楚。:qīngchu.", "的:de", "我:Wǒ"),
        correctAnswer = "我,的,目标,很,清楚。",
        audioToSpeak = "我的目标很清楚。"
    ),
    Exercise(
        id = "u64_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他想成为老师。",
        targetPinyin = "Tā xiǎng chéngwéi lǎoshī.",
        targetTranslation = "Dia ingin menjadi guru.",
        sentenceWithBlank = "____ 想 成为 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "老师。:lǎoshī.", "成为:chéngwéi", "想:xiǎng"),
        correctAnswer = "他,老师。",
        audioToSpeak = "他想成为老师。"
    ),
    Exercise(
        id = "u64_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的目标很清楚。",
        targetPinyin = "Wǒ de mùbiāo hěn qīngchu.",
        targetTranslation = "Target saya sangat jelas.",
        sentenceWithBlank = "____ 的 目标 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "清楚。:qīngchu.", "很:hěn", "目标:mùbiāo"),
        correctAnswer = "我,清楚。",
        audioToSpeak = "我的目标很清楚。"
    ),
    Exercise(
        id = "u64_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理想",
        targetPinyin = "lǐxiǎng",
        targetTranslation = "Cita-cita / ideal",
        correctAnswer = "Cita-cita / ideal",
        audioToSpeak = "理想",
        pictureOptions = listOf(
            PictureOption("u64_s2_p1_opt1_1", "Cita-cita / ideal", "", R.drawable.art_edu_study, true),
            PictureOption("u64_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u64_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u64_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u64_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目标",
        targetPinyin = "mùbiāo",
        targetTranslation = "Target / sasaran",
        correctAnswer = "Target / sasaran",
        audioToSpeak = "目标",
        pictureOptions = listOf(
            PictureOption("u64_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u64_s2_p1_opt2_1", "Target / sasaran", "", R.drawable.art_target_goal, true),
            PictureOption("u64_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u64_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u64_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成为",
        targetPinyin = "chéngwéi",
        targetTranslation = "Menjadi",
        correctAnswer = "Menjadi",
        audioToSpeak = "成为",
        pictureOptions = listOf(
            PictureOption("u64_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u64_s2_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u64_s2_p1_q3_pc1_opt2", "Menjadi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u64_s2_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u64_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s2_p1_m3_1", "理想", "lǐxiǎng", "Cita-cita / ideal"),
            MatchPairItem("u64_s2_p1_m3_2", "目标", "mùbiāo", "Target / sasaran"),
            MatchPairItem("u64_s2_p1_m3_3", "成为", "chéngwéi", "Menjadi")
        )
    ),

    Exercise(
        id = "u64_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cita-cita / ideal",
        sentenceWithBlank = "理想 (________)",
        targetHanzi = "理想",
        targetPinyin = "lǐxiǎng",
        correctAnswer = "lixiang",
        keyboardKeys = listOf("l", "i", "x", "a", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "理想"
    ),

    Exercise(
        id = "u64_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Target / sasaran",
        sentenceWithBlank = "目标 (________)",
        targetHanzi = "目标",
        targetPinyin = "mùbiāo",
        correctAnswer = "mubiao",
        keyboardKeys = listOf("m", "u", "b", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "目标"
    ),

    Exercise(
        id = "u64_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 想 成为 老师。",
        targetPinyin = "Tā xiǎng chéngwéi lǎoshī.",
        targetTranslation = "Dia ingin menjadi guru.",
        correctAnswer = "Dia ingin menjadi guru.",
        audioToSpeak = "他想成为老师。",
        options = listOf(
            "Dia ingin menjadi guru.",
            "Lokasi rumah ini sangat ideal.",
            "Demi target, kita harus berusaha setiap hari.",
            "Kemampuannya sangat kuat."
        )
    ),

    Exercise(
        id = "u64_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 的 目标 很 清楚。",
        targetPinyin = "Wǒ de mùbiāo hěn qīngchu.",
        targetTranslation = "Target saya sangat jelas.",
        correctAnswer = "Target saya sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "我的目标很清楚。",
        options = listOf(
            "Target saya sangat jelas.",
            "Saya tidak dapat menjawabmu.",
            "Saya yakin kamu mampu melakukannya dengan baik.",
            "Di luar hujan deras, kami tidak dapat keluar rumah."
        )
    ),

    Exercise(
        id = "u64_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia ingin menjadi guru.",
        targetHanzi = "他 想 成为 老师。",
        targetPinyin = "Tā xiǎng chéngwéi lǎoshī.",
        wordChips = listOf("成为:chéngwéi", "想:xiǎng", "老师。:lǎoshī.", "他:Tā"),
        correctAnswer = "他,想,成为,老师。",
        illustrationRes = 0,
        audioToSpeak = "他想成为老师。"
    ),

    Exercise(
        id = "u64_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Target saya sangat jelas.",
        targetHanzi = "我 的 目标 很 清楚。",
        targetPinyin = "Wǒ de mùbiāo hěn qīngchu.",
        wordChips = listOf("很:hěn", "目标:mùbiāo", "清楚。:qīngchu.", "的:de", "我:Wǒ"),
        correctAnswer = "我,的,目标,很,清楚。",
        audioToSpeak = "我的目标很清楚。"
    )
)

val bab64Stage2Part2Exercises = listOf(
    Exercise(
        id = "u64_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目标",
        targetPinyin = "mùbiāo",
        targetTranslation = "Target / sasaran",
        correctAnswer = "Target / sasaran",
        audioToSpeak = "目标",
        pictureOptions = listOf(
            PictureOption("u64_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u64_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u64_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u64_s2_p2_opt1_1", "Target / sasaran", "", R.drawable.art_target_goal, true)
        )
    ),

    Exercise(
        id = "u64_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成为",
        targetPinyin = "chéngwéi",
        targetTranslation = "Menjadi",
        correctAnswer = "Menjadi",
        audioToSpeak = "成为",
        pictureOptions = listOf(
            PictureOption("u64_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u64_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u64_s2_p2_opt2_1", "Menjadi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u64_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u64_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理想",
        targetPinyin = "lǐxiǎng",
        targetTranslation = "Cita-cita / ideal",
        correctAnswer = "Cita-cita / ideal",
        audioToSpeak = "理想",
        pictureOptions = listOf(
            PictureOption("u64_s2_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u64_s2_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u64_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u64_s2_p2_q3_pc1_opt1", "Cita-cita / ideal", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u64_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s2_p2_m3_1", "理想", "lǐxiǎng", "Cita-cita / ideal"),
            MatchPairItem("u64_s2_p2_m3_2", "目标", "mùbiāo", "Target / sasaran"),
            MatchPairItem("u64_s2_p2_m3_3", "成为", "chéngwéi", "Menjadi")
        )
    ),

    Exercise(
        id = "u64_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Target / sasaran",
        sentenceWithBlank = "目标 (________)",
        targetHanzi = "目标",
        targetPinyin = "mùbiāo",
        correctAnswer = "mubiao",
        keyboardKeys = listOf("m", "u", "b", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "目标"
    ),

    Exercise(
        id = "u64_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjadi",
        sentenceWithBlank = "成为 (________)",
        targetHanzi = "成为",
        targetPinyin = "chéngwéi",
        correctAnswer = "chengwei",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "w", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "成为"
    ),

    Exercise(
        id = "u64_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 房子 的 位置 非常 理想。",
        targetPinyin = "Zhège fángzi de wèizhi fēicháng lǐxiǎng.",
        targetTranslation = "Lokasi rumah ini sangat ideal.",
        correctAnswer = "Lokasi rumah ini sangat ideal.",
        audioToSpeak = "这个房子的位置非常理想。",
        options = listOf(
            "Lokasi rumah ini sangat ideal.",
            "Demi target, kita harus berusaha setiap hari.",
            "Kemampuannya sangat kuat.",
            "Saya tidak dapat menjawabmu."
        )
    ),

    Exercise(
        id = "u64_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 目标， 我们 要 每天 努力。",
        targetPinyin = "Wèile mùbiāo, wǒmen yào měitiān nǔlì.",
        targetTranslation = "Demi target, kita harus berusaha setiap hari.",
        correctAnswer = "Demi target, kita harus berusaha setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "为了目标，我们要每天努力。",
        options = listOf(
            "Demi target, kita harus berusaha setiap hari.",
            "Saya yakin kamu mampu melakukannya dengan baik.",
            "Di luar hujan deras, kami tidak dapat keluar rumah.",
            "Kami akhirnya berhasil!"
        )
    ),

    Exercise(
        id = "u64_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lokasi rumah ini sangat ideal.",
        targetHanzi = "这个 房子 的 位置 非常 理想。",
        targetPinyin = "Zhège fángzi de wèizhi fēicháng lǐxiǎng.",
        wordChips = listOf("房子:fángzi", "位置:wèizhi", "非常:fēicháng", "这个:Zhège", "的:de", "理想。:lǐxiǎng."),
        correctAnswer = "这个,房子,的,位置,非常,理想。",
        illustrationRes = 0,
        audioToSpeak = "这个房子的位置非常理想。"
    ),

    Exercise(
        id = "u64_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi target, kita harus berusaha setiap hari.",
        targetHanzi = "为了 目标， 我们 要 每天 努力。",
        targetPinyin = "Wèile mùbiāo, wǒmen yào měitiān nǔlì.",
        wordChips = listOf("要:yào", "每天:měitiān", "目标，:mùbiāo,", "为了:Wèile", "努力。:nǔlì.", "我们:wǒmen"),
        correctAnswer = "为了,目标，,我们,要,每天,努力。",
        audioToSpeak = "为了目标，我们要每天努力。"
    )
)
