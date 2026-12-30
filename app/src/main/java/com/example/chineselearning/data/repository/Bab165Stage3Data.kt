package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage3Part1Exercises = listOf(
    Exercise(
        id = "u165_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他学习非常勤奋。",
        targetPinyin = "Tā xuéxí fēicháng qínfèn.",
        targetTranslation = "Dia belajar dengan sangat tekun.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("勤奋。:qínfèn.", "他:Tā", "非常:fēicháng", "学习:xuéxí"),
        correctAnswer = "他,学习,非常,勤奋。",
        audioToSpeak = "他学习非常勤奋。"
    ),
    Exercise(
        id = "u165_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经尽力了。",
        targetPinyin = "Wǒ yǐjīng jìnlì le.",
        targetTranslation = "Saya sudah berusaha sebaik mungkin.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("已经:yǐjīng", "尽力:jìnlì", "我:Wǒ", "了。:le."),
        correctAnswer = "我,已经,尽力,了。",
        audioToSpeak = "我已经尽力了。"
    ),
    Exercise(
        id = "u165_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他学习非常勤奋。",
        targetPinyin = "Tā xuéxí fēicháng qínfèn.",
        targetTranslation = "Dia belajar dengan sangat tekun.",
        sentenceWithBlank = "____ 学习 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "勤奋。:qínfèn.", "非常:fēicháng", "学习:xuéxí"),
        correctAnswer = "他,勤奋。",
        audioToSpeak = "他学习非常勤奋。"
    ),
    Exercise(
        id = "u165_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经尽力了。",
        targetPinyin = "Wǒ yǐjīng jìnlì le.",
        targetTranslation = "Saya sudah berusaha sebaik mungkin.",
        sentenceWithBlank = "____ 已经 尽力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "已经:yǐjīng", "尽力:jìnlì"),
        correctAnswer = "我,了。",
        audioToSpeak = "我已经尽力了。"
    ),
    Exercise(
        id = "u165_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奋斗",
        targetPinyin = "fèndòu",
        targetTranslation = "Berjuang gigih",
        correctAnswer = "Berjuang gigih",
        audioToSpeak = "奋斗",
        pictureOptions = listOf(
            PictureOption("u165_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u165_s3_p1_opt1_1", "Berjuang gigih", "", R.drawable.art_sport_fitness, true),
            PictureOption("u165_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u165_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u165_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勤奋",
        targetPinyin = "qínfèn",
        targetTranslation = "Rajin / tekun",
        correctAnswer = "Rajin / tekun",
        audioToSpeak = "勤奋",
        pictureOptions = listOf(
            PictureOption("u165_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u165_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u165_s3_p1_opt2_1", "Rajin / tekun", "", R.drawable.art_edu_study, true),
            PictureOption("u165_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u165_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽力",
        targetPinyin = "jìnlì",
        targetTranslation = "Berusaha sebaik mungkin",
        correctAnswer = "Berusaha sebaik mungkin",
        audioToSpeak = "尽力",
        pictureOptions = listOf(
            PictureOption("u165_s3_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u165_s3_p1_q3_pc1_opt1", "Berusaha sebaik mungkin", "", R.drawable.art_sport_running, true),
            PictureOption("u165_s3_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u165_s3_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u165_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s3_p1_m3_1", "奋斗", "fèndòu", "Berjuang gigih"),
            MatchPairItem("u165_s3_p1_m3_2", "勤奋", "qínfèn", "Rajin / tekun"),
            MatchPairItem("u165_s3_p1_m3_3", "尽力", "jìnlì", "Berusaha sebaik mungkin")
        )
    ),

    Exercise(
        id = "u165_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berjuang gigih",
        sentenceWithBlank = "奋斗 (________)",
        targetHanzi = "奋斗",
        targetPinyin = "fèndòu",
        correctAnswer = "fendou",
        keyboardKeys = listOf("f", "e", "n", "d", "o", "u", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "奋斗"
    ),

    Exercise(
        id = "u165_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rajin / tekun",
        sentenceWithBlank = "勤奋 (________)",
        targetHanzi = "勤奋",
        targetPinyin = "qínfèn",
        correctAnswer = "qinfen",
        keyboardKeys = listOf("q", "i", "n", "f", "e", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "勤奋"
    ),

    Exercise(
        id = "u165_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 学习 非常 勤奋。",
        targetPinyin = "Tā xuéxí fēicháng qínfèn.",
        targetTranslation = "Dia belajar dengan sangat tekun.",
        correctAnswer = "Dia belajar dengan sangat tekun.",
        audioToSpeak = "他学习非常勤奋。",
        options = listOf(
            "Dia belajar dengan sangat tekun.",
            "Melindungi lingkungan adalah kewajiban setiap orang.",
            "Saya sudah berusaha sebaik mungkin.",
            "Anak muda harus berjuang gigih demi impian."
        )
    ),

    Exercise(
        id = "u165_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 已经 尽力 了。",
        targetPinyin = "Wǒ yǐjīng jìnlì le.",
        targetTranslation = "Saya sudah berusaha sebaik mungkin.",
        correctAnswer = "Saya sudah berusaha sebaik mungkin.",
        illustrationRes = 0,
        audioToSpeak = "我已经尽力了。",
        options = listOf(
            "Saya sudah berusaha sebaik mungkin.",
            "Tolong dorong pintu ini dengan kuat.",
            "Ekspresi guru sangat serius.",
            "Terima kasih atas dukungan besar semuanya kepada kami."
        )
    ),

    Exercise(
        id = "u165_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia belajar dengan sangat tekun.",
        targetHanzi = "他 学习 非常 勤奋。",
        targetPinyin = "Tā xuéxí fēicháng qínfèn.",
        wordChips = listOf("勤奋。:qínfèn.", "他:Tā", "非常:fēicháng", "学习:xuéxí"),
        correctAnswer = "他,学习,非常,勤奋。",
        illustrationRes = 0,
        audioToSpeak = "他学习非常勤奋。"
    ),

    Exercise(
        id = "u165_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah berusaha sebaik mungkin.",
        targetHanzi = "我 已经 尽力 了。",
        targetPinyin = "Wǒ yǐjīng jìnlì le.",
        wordChips = listOf("已经:yǐjīng", "尽力:jìnlì", "我:Wǒ", "了。:le."),
        correctAnswer = "我,已经,尽力,了。",
        audioToSpeak = "我已经尽力了。"
    )
)

val bab165Stage3Part2Exercises = listOf(
    Exercise(
        id = "u165_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勤奋",
        targetPinyin = "qínfèn",
        targetTranslation = "Rajin / tekun",
        correctAnswer = "Rajin / tekun",
        audioToSpeak = "勤奋",
        pictureOptions = listOf(
            PictureOption("u165_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u165_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u165_s3_p2_opt1_1", "Rajin / tekun", "", R.drawable.art_edu_study, true),
            PictureOption("u165_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u165_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽力",
        targetPinyin = "jìnlì",
        targetTranslation = "Berusaha sebaik mungkin",
        correctAnswer = "Berusaha sebaik mungkin",
        audioToSpeak = "尽力",
        pictureOptions = listOf(
            PictureOption("u165_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u165_s3_p2_opt2_1", "Berusaha sebaik mungkin", "", R.drawable.art_sport_running, true),
            PictureOption("u165_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u165_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u165_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奋斗",
        targetPinyin = "fèndòu",
        targetTranslation = "Berjuang gigih",
        correctAnswer = "Berjuang gigih",
        audioToSpeak = "奋斗",
        pictureOptions = listOf(
            PictureOption("u165_s3_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u165_s3_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u165_s3_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u165_s3_p2_q3_pc1_opt3", "Berjuang gigih", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u165_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s3_p2_m3_1", "奋斗", "fèndòu", "Berjuang gigih"),
            MatchPairItem("u165_s3_p2_m3_2", "勤奋", "qínfèn", "Rajin / tekun"),
            MatchPairItem("u165_s3_p2_m3_3", "尽力", "jìnlì", "Berusaha sebaik mungkin")
        )
    ),

    Exercise(
        id = "u165_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rajin / tekun",
        sentenceWithBlank = "勤奋 (________)",
        targetHanzi = "勤奋",
        targetPinyin = "qínfèn",
        correctAnswer = "qinfen",
        keyboardKeys = listOf("q", "i", "n", "f", "e", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "勤奋"
    ),

    Exercise(
        id = "u165_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berusaha sebaik mungkin",
        sentenceWithBlank = "尽力 (________)",
        targetHanzi = "尽力",
        targetPinyin = "jìnlì",
        correctAnswer = "jinli",
        keyboardKeys = listOf("j", "i", "n", "l", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "尽力"
    ),

    Exercise(
        id = "u165_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻人 要 为 梦想 努力 奋斗。",
        targetPinyin = "Niánqīngrén yào wèi mèngxiǎng nǔlì fèndòu.",
        targetTranslation = "Anak muda harus berjuang gigih demi impian.",
        correctAnswer = "Anak muda harus berjuang gigih demi impian.",
        audioToSpeak = "年轻人要为梦想努力奋斗。",
        options = listOf(
            "Anak muda harus berjuang gigih demi impian.",
            "Dia belajar dengan sangat tekun.",
            "Saya sudah berusaha sebaik mungkin.",
            "Tenang saja, saya pasti berusaha sebaik mungkin membantumu."
        )
    ),

    Exercise(
        id = "u165_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 放心 我一定 尽力 帮 你。",
        targetPinyin = "Qǐng fàngxīn wǒyídìng jìnlì bāng nǐ.",
        targetTranslation = "Tenang saja, saya pasti berusaha sebaik mungkin membantumu.",
        correctAnswer = "Tenang saja, saya pasti berusaha sebaik mungkin membantumu.",
        illustrationRes = 0,
        audioToSpeak = "请放心我一定尽力帮你。",
        options = listOf(
            "Tenang saja, saya pasti berusaha sebaik mungkin membantumu.",
            "Ekspresi guru sangat serius.",
            "Terima kasih atas dukungan besar semuanya kepada kami.",
            "Ini adalah masalah yang sangat serius."
        )
    ),

    Exercise(
        id = "u165_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak muda harus berjuang gigih demi impian.",
        targetHanzi = "年轻人 要 为 梦想 努力 奋斗。",
        targetPinyin = "Niánqīngrén yào wèi mèngxiǎng nǔlì fèndòu.",
        wordChips = listOf("奋斗。:fèndòu.", "为:wèi", "梦想:mèngxiǎng", "努力:nǔlì", "要:yào", "年轻人:Niánqīngrén"),
        correctAnswer = "年轻人,要,为,梦想,努力,奋斗。",
        illustrationRes = 0,
        audioToSpeak = "年轻人要为梦想努力奋斗。"
    ),

    Exercise(
        id = "u165_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tenang saja, saya pasti berusaha sebaik mungkin membantumu.",
        targetHanzi = "请 放心 我一定 尽力 帮 你。",
        targetPinyin = "Qǐng fàngxīn wǒyídìng jìnlì bāng nǐ.",
        wordChips = listOf("放心:fàngxīn", "尽力:jìnlì", "请:Qǐng", "帮:bāng", "我一定:wǒyídìng", "你。:nǐ."),
        correctAnswer = "请,放心,我一定,尽力,帮,你。",
        audioToSpeak = "请放心我一定尽力帮你。"
    )
)
