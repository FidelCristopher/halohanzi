package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab135Stage3Part1Exercises = listOf(
    Exercise(
        id = "u135_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们全力完成任务。",
        targetPinyin = "Wǒmen quánlì wánchéng rènwu.",
        targetTranslation = "Kami menyelesaikan tugas sekuat tenaga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "全力:quánlì", "任务。:rènwu.", "完成:wánchéng"),
        correctAnswer = "我们,全力,完成,任务。",
        audioToSpeak = "我们全力完成任务。"
    ),
    Exercise(
        id = "u135_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的声音坚定有力。",
        targetPinyin = "Tāde shēngyīn jiāndìng yǒulì.",
        targetTranslation = "Suaranya tegas dan bertenaga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他的:Tāde", "声音:shēngyīn", "有力。:yǒulì.", "坚定:jiāndìng"),
        correctAnswer = "他的,声音,坚定,有力。",
        audioToSpeak = "他的声音坚定有力。"
    ),
    Exercise(
        id = "u135_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们全力完成任务。",
        targetPinyin = "Wǒmen quánlì wánchéng rènwu.",
        targetTranslation = "Kami menyelesaikan tugas sekuat tenaga.",
        sentenceWithBlank = "____ 全力 完成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "任务。:rènwu.", "全力:quánlì", "完成:wánchéng"),
        correctAnswer = "我们,任务。",
        audioToSpeak = "我们全力完成任务。"
    ),
    Exercise(
        id = "u135_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的声音坚定有力。",
        targetPinyin = "Tāde shēngyīn jiāndìng yǒulì.",
        targetTranslation = "Suaranya tegas dan bertenaga.",
        sentenceWithBlank = "____ 声音 坚定 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "有力。:yǒulì.", "声音:shēngyīn", "坚定:jiāndìng"),
        correctAnswer = "他的,有力。",
        audioToSpeak = "他的声音坚定有力。"
    ),
    Exercise(
        id = "u135_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全力",
        targetPinyin = "quánlì",
        targetTranslation = "sekuat tenaga, upaya penuh",
        correctAnswer = "sekuat tenaga, upaya penuh",
        audioToSpeak = "全力",
        pictureOptions = listOf(
            PictureOption("u135_s3_p1_opt1_1", "sekuat tenaga, upaya penuh", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u135_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u135_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人力",
        targetPinyin = "rénlì",
        targetTranslation = "tenaga kerja",
        correctAnswer = "tenaga kerja",
        audioToSpeak = "人力",
        pictureOptions = listOf(
            PictureOption("u135_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u135_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u135_s3_p1_opt2_1", "tenaga kerja", "", R.drawable.art_work_office, true),
            PictureOption("u135_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u135_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有力",
        targetPinyin = "yǒulì",
        targetTranslation = "kuat, bertenaga",
        correctAnswer = "kuat, bertenaga",
        audioToSpeak = "有力",
        pictureOptions = listOf(
            PictureOption("u135_s3_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s3_p1_q3_pc1_opt1", "kuat, bertenaga", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s3_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u135_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u135_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s3_p1_m3_1", "全力", "quánlì", "sekuat tenaga, upaya penuh"),
            MatchPairItem("u135_s3_p1_m3_2", "人力", "rénlì", "tenaga kerja"),
            MatchPairItem("u135_s3_p1_m3_3", "有力", "yǒulì", "kuat, bertenaga")
        )
    ),

    Exercise(
        id = "u135_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekuat tenaga, upaya penuh",
        sentenceWithBlank = "全力 (________)",
        targetHanzi = "全力",
        targetPinyin = "quánlì",
        correctAnswer = "quanli",
        keyboardKeys = listOf("q", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "全力"
    ),

    Exercise(
        id = "u135_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga kerja",
        sentenceWithBlank = "人力 (________)",
        targetHanzi = "人力",
        targetPinyin = "rénlì",
        correctAnswer = "renli",
        keyboardKeys = listOf("r", "e", "n", "l", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人力"
    ),

    Exercise(
        id = "u135_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 全力 完成 任务。",
        targetPinyin = "Wǒmen quánlì wánchéng rènwu.",
        targetTranslation = "Kami menyelesaikan tugas sekuat tenaga.",
        correctAnswer = "Kami menyelesaikan tugas sekuat tenaga.",
        audioToSpeak = "我们全力完成任务。",
        options = listOf(
            "Kami menyelesaikan tugas sekuat tenaga.",
            "Tidur cukup baru punya energi menghadapi kerja besok.",
            "Suaranya tegas dan bertenaga.",
            "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi."
        )
    ),

    Exercise(
        id = "u135_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他的 声音 坚定 有力。",
        targetPinyin = "Tāde shēngyīn jiāndìng yǒulì.",
        targetTranslation = "Suaranya tegas dan bertenaga.",
        correctAnswer = "Suaranya tegas dan bertenaga.",
        illustrationRes = 0,
        audioToSpeak = "他的声音坚定有力。",
        options = listOf(
            "Suaranya tegas dan bertenaga.",
            "Dia sedang mencari kunci.",
            "Tolong jelaskan lebih spesifik.",
            "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari."
        )
    ),

    Exercise(
        id = "u135_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menyelesaikan tugas sekuat tenaga.",
        targetHanzi = "我们 全力 完成 任务。",
        targetPinyin = "Wǒmen quánlì wánchéng rènwu.",
        wordChips = listOf("我们:Wǒmen", "全力:quánlì", "任务。:rènwu.", "完成:wánchéng"),
        correctAnswer = "我们,全力,完成,任务。",
        illustrationRes = 0,
        audioToSpeak = "我们全力完成任务。"
    ),

    Exercise(
        id = "u135_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suaranya tegas dan bertenaga.",
        targetHanzi = "他的 声音 坚定 有力。",
        targetPinyin = "Tāde shēngyīn jiāndìng yǒulì.",
        wordChips = listOf("他的:Tāde", "声音:shēngyīn", "有力。:yǒulì.", "坚定:jiāndìng"),
        correctAnswer = "他的,声音,坚定,有力。",
        audioToSpeak = "他的声音坚定有力。"
    )
)

val bab135Stage3Part2Exercises = listOf(
    Exercise(
        id = "u135_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人力",
        targetPinyin = "rénlì",
        targetTranslation = "tenaga kerja",
        correctAnswer = "tenaga kerja",
        audioToSpeak = "人力",
        pictureOptions = listOf(
            PictureOption("u135_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u135_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u135_s3_p2_opt1_1", "tenaga kerja", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u135_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有力",
        targetPinyin = "yǒulì",
        targetTranslation = "kuat, bertenaga",
        correctAnswer = "kuat, bertenaga",
        audioToSpeak = "有力",
        pictureOptions = listOf(
            PictureOption("u135_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u135_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u135_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s3_p2_opt2_1", "kuat, bertenaga", "", R.drawable.art_sport_running, true)
        )
    ),

    Exercise(
        id = "u135_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全力",
        targetPinyin = "quánlì",
        targetTranslation = "sekuat tenaga, upaya penuh",
        correctAnswer = "sekuat tenaga, upaya penuh",
        audioToSpeak = "全力",
        pictureOptions = listOf(
            PictureOption("u135_s3_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u135_s3_p2_q3_pc1_opt4", "sekuat tenaga, upaya penuh", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s3_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s3_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u135_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s3_p2_m3_1", "全力", "quánlì", "sekuat tenaga, upaya penuh"),
            MatchPairItem("u135_s3_p2_m3_2", "人力", "rénlì", "tenaga kerja"),
            MatchPairItem("u135_s3_p2_m3_3", "有力", "yǒulì", "kuat, bertenaga")
        )
    ),

    Exercise(
        id = "u135_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga kerja",
        sentenceWithBlank = "人力 (________)",
        targetHanzi = "人力",
        targetPinyin = "rénlì",
        correctAnswer = "renli",
        keyboardKeys = listOf("r", "e", "n", "l", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人力"
    ),

    Exercise(
        id = "u135_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat, bertenaga",
        sentenceWithBlank = "有力 (________)",
        targetHanzi = "有力",
        targetPinyin = "yǒulì",
        correctAnswer = "youli",
        keyboardKeys = listOf("y", "o", "u", "l", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "有力"
    ),

    Exercise(
        id = "u135_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项工程 需要 投入 大量 人力 物力。",
        targetPinyin = "Zhèxiànggōngchéng xūyào tóurù dàliàng rénlì wùlì.",
        targetTranslation = "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi.",
        correctAnswer = "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi.",
        audioToSpeak = "这项工程需要投入大量人力物力。",
        options = listOf(
            "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi.",
            "Kami menyelesaikan tugas sekuat tenaga.",
            "Suaranya tegas dan bertenaga.",
            "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan."
        )
    ),

    Exercise(
        id = "u135_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 全力 以赴， 就不会 留下 遗憾。",
        targetPinyin = "Zhǐyào quánlì yǐfù, jiùbúhuì liúxià yíhàn.",
        targetTranslation = "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan.",
        correctAnswer = "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan.",
        illustrationRes = 0,
        audioToSpeak = "只要全力以赴，就不会留下遗憾。",
        options = listOf(
            "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan.",
            "Tolong jelaskan lebih spesifik.",
            "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari.",
            "Kita perlu menyusun rencana istirahat yang spesifik."
        )
    ),

    Exercise(
        id = "u135_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi.",
        targetHanzi = "这项工程 需要 投入 大量 人力 物力。",
        targetPinyin = "Zhèxiànggōngchéng xūyào tóurù dàliàng rénlì wùlì.",
        wordChips = listOf("人力:rénlì", "投入:tóurù", "这项工程:Zhèxiànggōngchéng", "大量:dàliàng", "需要:xūyào", "物力。:wùlì."),
        correctAnswer = "这项工程,需要,投入,大量,人力,物力。",
        illustrationRes = 0,
        audioToSpeak = "这项工程需要投入大量人力物力。"
    ),

    Exercise(
        id = "u135_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan.",
        targetHanzi = "只要 全力 以赴， 就不会 留下 遗憾。",
        targetPinyin = "Zhǐyào quánlì yǐfù, jiùbúhuì liúxià yíhàn.",
        wordChips = listOf("以赴，:yǐfù,", "就不会:jiùbúhuì", "留下:liúxià", "遗憾。:yíhàn.", "只要:Zhǐyào", "全力:quánlì"),
        correctAnswer = "只要,全力,以赴，,就不会,留下,遗憾。",
        audioToSpeak = "只要全力以赴，就不会留下遗憾。"
    )
)
