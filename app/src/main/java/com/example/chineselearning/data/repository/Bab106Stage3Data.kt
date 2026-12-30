package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab106Stage3Part1Exercises = listOf(
    Exercise(
        id = "u106_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们正在谈话。",
        targetPinyin = "Wǒmen zhèngzài tánhuà.",
        targetTranslation = "Kami sedang berbincang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "谈话。:tánhuà.", "正在:zhèngzài"),
        correctAnswer = "我们,正在,谈话。",
        audioToSpeak = "我们正在谈话。"
    ),
    Exercise(
        id = "u106_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的语气很好。",
        targetPinyin = "Tāde yǔqì hěn hǎo.",
        targetTranslation = "Nada bicaranya sangat baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "语气:yǔqì", "他的:Tāde", "好。:hǎo."),
        correctAnswer = "他的,语气,很,好。",
        audioToSpeak = "他的语气很好。"
    ),
    Exercise(
        id = "u106_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们正在谈话。",
        targetPinyin = "Wǒmen zhèngzài tánhuà.",
        targetTranslation = "Kami sedang berbincang.",
        sentenceWithBlank = "____ 正在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "谈话。:tánhuà.", "正在:zhèngzài", "很:hěn"),
        correctAnswer = "我们,谈话。",
        audioToSpeak = "我们正在谈话。"
    ),
    Exercise(
        id = "u106_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的语气很好。",
        targetPinyin = "Tāde yǔqì hěn hǎo.",
        targetTranslation = "Nada bicaranya sangat baik.",
        sentenceWithBlank = "____ 语气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "好。:hǎo.", "很:hěn", "语气:yǔqì"),
        correctAnswer = "他的,好。",
        audioToSpeak = "他的语气很好。"
    ),
    Exercise(
        id = "u106_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈话",
        targetPinyin = "tánhuà",
        targetTranslation = "Berbincang / percakapan",
        correctAnswer = "Berbincang / percakapan",
        audioToSpeak = "谈话",
        pictureOptions = listOf(
            PictureOption("u106_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u106_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u106_s3_p1_opt1_1", "Berbincang / percakapan", "", R.drawable.art_social_discussion, true),
            PictureOption("u106_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u106_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语气",
        targetPinyin = "yǔqì",
        targetTranslation = "Nada bicara",
        correctAnswer = "Nada bicara",
        audioToSpeak = "语气",
        pictureOptions = listOf(
            PictureOption("u106_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u106_s3_p1_opt2_1", "Nada bicara", "", R.drawable.art_body_mouth, true),
            PictureOption("u106_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u106_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u106_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s3_p1_m3_1", "谈话", "tánhuà", "Berbincang / percakapan"),
            MatchPairItem("u106_s3_p1_m3_2", "语气", "yǔqì", "Nada bicara")
        )
    ),

    Exercise(
        id = "u106_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbincang / percakapan",
        sentenceWithBlank = "谈话 (________)",
        targetHanzi = "谈话",
        targetPinyin = "tánhuà",
        correctAnswer = "tanhua",
        keyboardKeys = listOf("t", "a", "n", "h", "u", "e", "i", "o", "g", "s", "l", "m"),
        audioToSpeak = "谈话"
    ),

    Exercise(
        id = "u106_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nada bicara",
        sentenceWithBlank = "语气 (________)",
        targetHanzi = "语气",
        targetPinyin = "yǔqì",
        correctAnswer = "yuqi",
        keyboardKeys = listOf("y", "u", "q", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "语气"
    ),

    Exercise(
        id = "u106_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 正在 谈话。",
        targetPinyin = "Wǒmen zhèngzài tánhuà.",
        targetTranslation = "Kami sedang berbincang.",
        correctAnswer = "Kami sedang berbincang.",
        audioToSpeak = "我们正在谈话。",
        options = listOf(
            "Kami sedang berbincang.",
            "Oh, ternyata dia kakak laki-lakimu.",
            "Nada bicaranya sangat baik.",
            "Guru dan murid sedang berbincang."
        )
    ),

    Exercise(
        id = "u106_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他的 语气 很 好。",
        targetPinyin = "Tāde yǔqì hěn hǎo.",
        targetTranslation = "Nada bicaranya sangat baik.",
        correctAnswer = "Nada bicaranya sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "他的语气很好。",
        options = listOf(
            "Nada bicaranya sangat baik.",
            "Cuaca hari ini sangat bagus.",
            "Di atas meja ada kalender.",
            "Baru-baru ini aku sangat sibuk, tidak ada waktu."
        )
    ),

    Exercise(
        id = "u106_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang berbincang.",
        targetHanzi = "我们 正在 谈话。",
        targetPinyin = "Wǒmen zhèngzài tánhuà.",
        wordChips = listOf("我们:Wǒmen", "谈话。:tánhuà.", "正在:zhèngzài"),
        correctAnswer = "我们,正在,谈话。",
        illustrationRes = 0,
        audioToSpeak = "我们正在谈话。"
    ),

    Exercise(
        id = "u106_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nada bicaranya sangat baik.",
        targetHanzi = "他的 语气 很 好。",
        targetPinyin = "Tāde yǔqì hěn hǎo.",
        wordChips = listOf("很:hěn", "语气:yǔqì", "他的:Tāde", "好。:hǎo."),
        correctAnswer = "他的,语气,很,好。",
        audioToSpeak = "他的语气很好。"
    )
)

val bab106Stage3Part2Exercises = listOf(
    Exercise(
        id = "u106_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语气",
        targetPinyin = "yǔqì",
        targetTranslation = "Nada bicara",
        correctAnswer = "Nada bicara",
        audioToSpeak = "语气",
        pictureOptions = listOf(
            PictureOption("u106_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u106_s3_p2_opt1_1", "Nada bicara", "", R.drawable.art_body_mouth, true),
            PictureOption("u106_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u106_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u106_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈话",
        targetPinyin = "tánhuà",
        targetTranslation = "Berbincang / percakapan",
        correctAnswer = "Berbincang / percakapan",
        audioToSpeak = "谈话",
        pictureOptions = listOf(
            PictureOption("u106_s3_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u106_s3_p2_q2_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u106_s3_p2_q2_pc1_opt2", "Berbincang / percakapan", "", R.drawable.art_social_discussion, true),
            PictureOption("u106_s3_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u106_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s3_p2_m2_1", "谈话", "tánhuà", "Berbincang / percakapan"),
            MatchPairItem("u106_s3_p2_m2_2", "语气", "yǔqì", "Nada bicara")
        )
    ),

    Exercise(
        id = "u106_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nada bicara",
        sentenceWithBlank = "语气 (________)",
        targetHanzi = "语气",
        targetPinyin = "yǔqì",
        correctAnswer = "yuqi",
        keyboardKeys = listOf("y", "u", "q", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "语气"
    ),

    Exercise(
        id = "u106_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 和 学生 正在 谈话。",
        targetPinyin = "Lǎoshī hé xuésheng zhèngzài tánhuà.",
        targetTranslation = "Guru dan murid sedang berbincang.",
        correctAnswer = "Guru dan murid sedang berbincang.",
        audioToSpeak = "老师和学生正在谈话。",
        options = listOf(
            "Guru dan murid sedang berbincang.",
            "Kami sedang berbincang.",
            "Nada bicaranya sangat baik.",
            "Tolong bicaralah dengan nada yang ramah."
        )
    ),

    Exercise(
        id = "u106_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 用 友好 的 语气 说话。",
        targetPinyin = "Qǐng yòng yǒuhǎo de yǔqì shuōhuà.",
        targetTranslation = "Tolong bicaralah dengan nada yang ramah.",
        correctAnswer = "Tolong bicaralah dengan nada yang ramah.",
        illustrationRes = 0,
        audioToSpeak = "请用友好的语气说话。",
        options = listOf(
            "Tolong bicaralah dengan nada yang ramah.",
            "Di atas meja ada kalender.",
            "Baru-baru ini aku sangat sibuk, tidak ada waktu.",
            "Tolong lihat sebentar kalender di dinding."
        )
    ),

    Exercise(
        id = "u106_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru dan murid sedang berbincang.",
        targetHanzi = "老师 和 学生 正在 谈话。",
        targetPinyin = "Lǎoshī hé xuésheng zhèngzài tánhuà.",
        wordChips = listOf("老师:Lǎoshī", "正在:zhèngzài", "谈话。:tánhuà.", "学生:xuésheng", "和:hé"),
        correctAnswer = "老师,和,学生,正在,谈话。",
        illustrationRes = 0,
        audioToSpeak = "老师和学生正在谈话。"
    ),

    Exercise(
        id = "u106_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bicaralah dengan nada yang ramah.",
        targetHanzi = "请 用 友好 的 语气 说话。",
        targetPinyin = "Qǐng yòng yǒuhǎo de yǔqì shuōhuà.",
        wordChips = listOf("的:de", "请:Qǐng", "说话。:shuōhuà.", "友好:yǒuhǎo", "用:yòng", "语气:yǔqì"),
        correctAnswer = "请,用,友好,的,语气,说话。",
        audioToSpeak = "请用友好的语气说话。"
    )
)
