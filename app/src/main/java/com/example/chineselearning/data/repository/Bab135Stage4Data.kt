package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab135Stage4Part1Exercises = listOf(
    Exercise(
        id = "u135_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她正在寻找钥匙。",
        targetPinyin = "Tā zhèngzài xúnzhǎo yàoshi.",
        targetTranslation = "Dia sedang mencari kunci.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正在:zhèngzài", "钥匙。:yàoshi.", "她:Tā", "寻找:xúnzhǎo"),
        correctAnswer = "她,正在,寻找,钥匙。",
        audioToSpeak = "她正在寻找钥匙。"
    ),
    Exercise(
        id = "u135_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请说得更具体。",
        targetPinyin = "Qǐng shuōde gèng jùtǐ.",
        targetTranslation = "Tolong jelaskan lebih spesifik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("具体。:jùtǐ.", "更:gèng", "请:Qǐng", "说得:shuōde"),
        correctAnswer = "请,说得,更,具体。",
        audioToSpeak = "请说得更具体。"
    ),
    Exercise(
        id = "u135_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她正在寻找钥匙。",
        targetPinyin = "Tā zhèngzài xúnzhǎo yàoshi.",
        targetTranslation = "Dia sedang mencari kunci.",
        sentenceWithBlank = "____ 正在 寻找 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "钥匙。:yàoshi.", "正在:zhèngzài", "寻找:xúnzhǎo"),
        correctAnswer = "她,钥匙。",
        audioToSpeak = "她正在寻找钥匙。"
    ),
    Exercise(
        id = "u135_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请说得更具体。",
        targetPinyin = "Qǐng shuōde gèng jùtǐ.",
        targetTranslation = "Tolong jelaskan lebih spesifik.",
        sentenceWithBlank = "____ 说得 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "具体。:jùtǐ.", "更:gèng", "说得:shuōde"),
        correctAnswer = "请,具体。",
        audioToSpeak = "请说得更具体。"
    ),
    Exercise(
        id = "u135_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寻找",
        targetPinyin = "xúnzhǎo",
        targetTranslation = "mencari",
        correctAnswer = "mencari",
        audioToSpeak = "寻找",
        pictureOptions = listOf(
            PictureOption("u135_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u135_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u135_s4_p1_opt1_1", "mencari", "", R.drawable.art_edu_classroom, true),
            PictureOption("u135_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u135_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在于",
        targetPinyin = "zàiyú",
        targetTranslation = "terletak pada",
        correctAnswer = "terletak pada",
        audioToSpeak = "在于",
        pictureOptions = listOf(
            PictureOption("u135_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u135_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u135_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u135_s4_p1_opt2_1", "terletak pada", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u135_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具体",
        targetPinyin = "jùtǐ",
        targetTranslation = "spesifik, konkret",
        correctAnswer = "spesifik, konkret",
        audioToSpeak = "具体",
        pictureOptions = listOf(
            PictureOption("u135_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u135_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u135_s4_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u135_s4_p1_q3_pc1_opt4", "spesifik, konkret", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u135_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s4_p1_m3_1", "寻找", "xúnzhǎo", "mencari"),
            MatchPairItem("u135_s4_p1_m3_2", "在于", "zàiyú", "terletak pada"),
            MatchPairItem("u135_s4_p1_m3_3", "具体", "jùtǐ", "spesifik, konkret")
        )
    ),

    Exercise(
        id = "u135_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari",
        sentenceWithBlank = "寻找 (________)",
        targetHanzi = "寻找",
        targetPinyin = "xúnzhǎo",
        correctAnswer = "xunzhao",
        keyboardKeys = listOf("x", "u", "n", "z", "h", "a", "o", "e", "i", "g", "s", "t"),
        audioToSpeak = "寻找"
    ),

    Exercise(
        id = "u135_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terletak pada",
        sentenceWithBlank = "在于 (________)",
        targetHanzi = "在于",
        targetPinyin = "zàiyú",
        correctAnswer = "zaiyu",
        keyboardKeys = listOf("z", "a", "i", "y", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "在于"
    ),

    Exercise(
        id = "u135_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 正在 寻找 钥匙。",
        targetPinyin = "Tā zhèngzài xúnzhǎo yàoshi.",
        targetTranslation = "Dia sedang mencari kunci.",
        correctAnswer = "Dia sedang mencari kunci.",
        audioToSpeak = "她正在寻找钥匙。",
        options = listOf(
            "Dia sedang mencari kunci.",
            "Suaranya tegas dan bertenaga.",
            "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi.",
            "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan."
        )
    ),

    Exercise(
        id = "u135_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 说得 更 具体。",
        targetPinyin = "Qǐng shuōde gèng jùtǐ.",
        targetTranslation = "Tolong jelaskan lebih spesifik.",
        correctAnswer = "Tolong jelaskan lebih spesifik.",
        illustrationRes = 0,
        audioToSpeak = "请说得更具体。",
        options = listOf(
            "Tolong jelaskan lebih spesifik.",
            "Kita perlu menyusun rencana istirahat yang spesifik.",
            "Dia buru-buru berdiri.",
            "Tolong bantu timbang apelnya sebentar."
        )
    ),

    Exercise(
        id = "u135_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sedang mencari kunci.",
        targetHanzi = "她 正在 寻找 钥匙。",
        targetPinyin = "Tā zhèngzài xúnzhǎo yàoshi.",
        wordChips = listOf("正在:zhèngzài", "钥匙。:yàoshi.", "她:Tā", "寻找:xúnzhǎo"),
        correctAnswer = "她,正在,寻找,钥匙。",
        illustrationRes = 0,
        audioToSpeak = "她正在寻找钥匙。"
    ),

    Exercise(
        id = "u135_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jelaskan lebih spesifik.",
        targetHanzi = "请 说得 更 具体。",
        targetPinyin = "Qǐng shuōde gèng jùtǐ.",
        wordChips = listOf("具体。:jùtǐ.", "更:gèng", "请:Qǐng", "说得:shuōde"),
        correctAnswer = "请,说得,更,具体。",
        audioToSpeak = "请说得更具体。"
    )
)

val bab135Stage4Part2Exercises = listOf(
    Exercise(
        id = "u135_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在于",
        targetPinyin = "zàiyú",
        targetTranslation = "terletak pada",
        correctAnswer = "terletak pada",
        audioToSpeak = "在于",
        pictureOptions = listOf(
            PictureOption("u135_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u135_s4_p2_opt1_1", "terletak pada", "", R.drawable.art_digi_internet, true),
            PictureOption("u135_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u135_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具体",
        targetPinyin = "jùtǐ",
        targetTranslation = "spesifik, konkret",
        correctAnswer = "spesifik, konkret",
        audioToSpeak = "具体",
        pictureOptions = listOf(
            PictureOption("u135_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u135_s4_p2_opt2_1", "spesifik, konkret", "", R.drawable.art_med_healthy, true),
            PictureOption("u135_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u135_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u135_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寻找",
        targetPinyin = "xúnzhǎo",
        targetTranslation = "mencari",
        correctAnswer = "mencari",
        audioToSpeak = "寻找",
        pictureOptions = listOf(
            PictureOption("u135_s4_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u135_s4_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u135_s4_p2_q3_pc1_opt3", "mencari", "", R.drawable.art_edu_classroom, true),
            PictureOption("u135_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u135_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s4_p2_m3_1", "寻找", "xúnzhǎo", "mencari"),
            MatchPairItem("u135_s4_p2_m3_2", "在于", "zàiyú", "terletak pada"),
            MatchPairItem("u135_s4_p2_m3_3", "具体", "jùtǐ", "spesifik, konkret")
        )
    ),

    Exercise(
        id = "u135_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terletak pada",
        sentenceWithBlank = "在于 (________)",
        targetHanzi = "在于",
        targetPinyin = "zàiyú",
        correctAnswer = "zaiyu",
        keyboardKeys = listOf("z", "a", "i", "y", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "在于"
    ),

    Exercise(
        id = "u135_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "spesifik, konkret",
        sentenceWithBlank = "具体 (________)",
        targetHanzi = "具体",
        targetPinyin = "jùtǐ",
        correctAnswer = "juti",
        keyboardKeys = listOf("j", "u", "t", "i", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "具体"
    ),

    Exercise(
        id = "u135_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成功的 关键 在于 每天 坚持 努力。",
        targetPinyin = "Chénggōngde guānjiàn zàiyú měitiān jiānchí nǔlì.",
        targetTranslation = "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari.",
        correctAnswer = "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari.",
        audioToSpeak = "成功的关键在于每天坚持努力。",
        options = listOf(
            "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari.",
            "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi.",
            "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan.",
            "Dia sedang mencari kunci."
        )
    ),

    Exercise(
        id = "u135_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们需要 制定 一个 具体的 休息 计划。",
        targetPinyin = "Wǒmenxūyào zhìdìng yígè jùtǐde xiūxi jìhuà.",
        targetTranslation = "Kita perlu menyusun rencana istirahat yang spesifik.",
        correctAnswer = "Kita perlu menyusun rencana istirahat yang spesifik.",
        illustrationRes = 0,
        audioToSpeak = "我们需要制定一个具体的休息计划。",
        options = listOf(
            "Kita perlu menyusun rencana istirahat yang spesifik.",
            "Dia buru-buru berdiri.",
            "Tolong bantu timbang apelnya sebentar.",
            "Dompet jatuh ke tanah, dia segera memungutnya."
        )
    ),

    Exercise(
        id = "u135_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari.",
        targetHanzi = "成功的 关键 在于 每天 坚持 努力。",
        targetPinyin = "Chénggōngde guānjiàn zàiyú měitiān jiānchí nǔlì.",
        wordChips = listOf("关键:guānjiàn", "坚持:jiānchí", "在于:zàiyú", "每天:měitiān", "努力。:nǔlì.", "成功的:Chénggōngde"),
        correctAnswer = "成功的,关键,在于,每天,坚持,努力。",
        illustrationRes = 0,
        audioToSpeak = "成功的关键在于每天坚持努力。"
    ),

    Exercise(
        id = "u135_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu menyusun rencana istirahat yang spesifik.",
        targetHanzi = "我们需要 制定 一个 具体的 休息 计划。",
        targetPinyin = "Wǒmenxūyào zhìdìng yígè jùtǐde xiūxi jìhuà.",
        wordChips = listOf("一个:yígè", "计划。:jìhuà.", "我们需要:Wǒmenxūyào", "制定:zhìdìng", "休息:xiūxi", "具体的:jùtǐde"),
        correctAnswer = "我们需要,制定,一个,具体的,休息,计划。",
        audioToSpeak = "我们需要制定一个具体的休息计划。"
    )
)
