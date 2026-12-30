package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage4Part1Exercises = listOf(
    Exercise(
        id = "u165_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请用力推这扇门。",
        targetPinyin = "Qǐng yònglì tuīzhè shàn mén.",
        targetTranslation = "Tolong dorong pintu ini dengan kuat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("门。:mén.", "请:Qǐng", "推这:tuīzhè", "用力:yònglì", "扇:shàn"),
        correctAnswer = "请,用力,推这,扇,门。",
        audioToSpeak = "请用力推这扇门。"
    ),
    Exercise(
        id = "u165_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师表情很严肃。",
        targetPinyin = "Lǎoshī biǎoqíng hěn yánsù.",
        targetTranslation = "Ekspresi guru sangat serius.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("表情:biǎoqíng", "老师:Lǎoshī", "严肃。:yánsù.", "很:hěn"),
        correctAnswer = "老师,表情,很,严肃。",
        audioToSpeak = "老师表情很严肃。"
    ),
    Exercise(
        id = "u165_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请用力推这扇门。",
        targetPinyin = "Qǐng yònglì tuīzhè shàn mén.",
        targetTranslation = "Tolong dorong pintu ini dengan kuat.",
        sentenceWithBlank = "____ 用力 推这 扇 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "门。:mén.", "推这:tuīzhè", "用力:yònglì"),
        correctAnswer = "请,门。",
        audioToSpeak = "请用力推这扇门。"
    ),
    Exercise(
        id = "u165_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师表情很严肃。",
        targetPinyin = "Lǎoshī biǎoqíng hěn yánsù.",
        targetTranslation = "Ekspresi guru sangat serius.",
        sentenceWithBlank = "____ 表情 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "严肃。:yánsù.", "表情:biǎoqíng", "很:hěn"),
        correctAnswer = "老师,严肃。",
        audioToSpeak = "老师表情很严肃。"
    ),
    Exercise(
        id = "u165_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用力",
        targetPinyin = "yònglì",
        targetTranslation = "Mengerahkan tenaga",
        correctAnswer = "Mengerahkan tenaga",
        audioToSpeak = "用力",
        pictureOptions = listOf(
            PictureOption("u165_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u165_s4_p1_opt1_1", "Mengerahkan tenaga", "", R.drawable.art_sport_running, true),
            PictureOption("u165_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u165_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u165_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大力",
        targetPinyin = "dàlì",
        targetTranslation = "Dengan giat / kuat",
        correctAnswer = "Dengan giat / kuat",
        audioToSpeak = "大力",
        pictureOptions = listOf(
            PictureOption("u165_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u165_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u165_s4_p1_opt2_1", "Dengan giat / kuat", "", R.drawable.art_work_gentleman, true),
            PictureOption("u165_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u165_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严肃",
        targetPinyin = "yánsù",
        targetTranslation = "Serius / tegas",
        correctAnswer = "Serius / tegas",
        audioToSpeak = "严肃",
        pictureOptions = listOf(
            PictureOption("u165_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u165_s4_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u165_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u165_s4_p1_q3_pc1_opt2", "Serius / tegas", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u165_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s4_p1_m3_1", "用力", "yònglì", "Mengerahkan tenaga"),
            MatchPairItem("u165_s4_p1_m3_2", "大力", "dàlì", "Dengan giat / kuat"),
            MatchPairItem("u165_s4_p1_m3_3", "严肃", "yánsù", "Serius / tegas")
        )
    ),

    Exercise(
        id = "u165_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengerahkan tenaga",
        sentenceWithBlank = "用力 (________)",
        targetHanzi = "用力",
        targetPinyin = "yònglì",
        correctAnswer = "yongli",
        keyboardKeys = listOf("y", "o", "n", "g", "l", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "用力"
    ),

    Exercise(
        id = "u165_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dengan giat / kuat",
        sentenceWithBlank = "大力 (________)",
        targetHanzi = "大力",
        targetPinyin = "dàlì",
        correctAnswer = "dali",
        keyboardKeys = listOf("d", "a", "l", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大力"
    ),

    Exercise(
        id = "u165_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 用力 推这 扇 门。",
        targetPinyin = "Qǐng yònglì tuīzhè shàn mén.",
        targetTranslation = "Tolong dorong pintu ini dengan kuat.",
        correctAnswer = "Tolong dorong pintu ini dengan kuat.",
        audioToSpeak = "请用力推这扇门。",
        options = listOf(
            "Tolong dorong pintu ini dengan kuat.",
            "Saya sudah berusaha sebaik mungkin.",
            "Anak muda harus berjuang gigih demi impian.",
            "Tenang saja, saya pasti berusaha sebaik mungkin membantumu."
        )
    ),

    Exercise(
        id = "u165_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 表情 很 严肃。",
        targetPinyin = "Lǎoshī biǎoqíng hěn yánsù.",
        targetTranslation = "Ekspresi guru sangat serius.",
        correctAnswer = "Ekspresi guru sangat serius.",
        illustrationRes = 0,
        audioToSpeak = "老师表情很严肃。",
        options = listOf(
            "Ekspresi guru sangat serius.",
            "Ini adalah masalah yang sangat serius.",
            "Dia mengakui dirinya salah.",
            "Tiket ini sudah tidak berlaku."
        )
    ),

    Exercise(
        id = "u165_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong dorong pintu ini dengan kuat.",
        targetHanzi = "请 用力 推这 扇 门。",
        targetPinyin = "Qǐng yònglì tuīzhè shàn mén.",
        wordChips = listOf("门。:mén.", "请:Qǐng", "推这:tuīzhè", "用力:yònglì", "扇:shàn"),
        correctAnswer = "请,用力,推这,扇,门。",
        illustrationRes = 0,
        audioToSpeak = "请用力推这扇门。"
    ),

    Exercise(
        id = "u165_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ekspresi guru sangat serius.",
        targetHanzi = "老师 表情 很 严肃。",
        targetPinyin = "Lǎoshī biǎoqíng hěn yánsù.",
        wordChips = listOf("表情:biǎoqíng", "老师:Lǎoshī", "严肃。:yánsù.", "很:hěn"),
        correctAnswer = "老师,表情,很,严肃。",
        audioToSpeak = "老师表情很严肃。"
    )
)

val bab165Stage4Part2Exercises = listOf(
    Exercise(
        id = "u165_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大力",
        targetPinyin = "dàlì",
        targetTranslation = "Dengan giat / kuat",
        correctAnswer = "Dengan giat / kuat",
        audioToSpeak = "大力",
        pictureOptions = listOf(
            PictureOption("u165_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u165_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u165_s4_p2_opt1_1", "Dengan giat / kuat", "", R.drawable.art_work_gentleman, true),
            PictureOption("u165_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u165_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严肃",
        targetPinyin = "yánsù",
        targetTranslation = "Serius / tegas",
        correctAnswer = "Serius / tegas",
        audioToSpeak = "严肃",
        pictureOptions = listOf(
            PictureOption("u165_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u165_s4_p2_opt2_1", "Serius / tegas", "", R.drawable.art_edu_study, true),
            PictureOption("u165_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u165_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u165_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用力",
        targetPinyin = "yònglì",
        targetTranslation = "Mengerahkan tenaga",
        correctAnswer = "Mengerahkan tenaga",
        audioToSpeak = "用力",
        pictureOptions = listOf(
            PictureOption("u165_s4_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u165_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u165_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u165_s4_p2_q3_pc1_opt2", "Mengerahkan tenaga", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u165_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s4_p2_m3_1", "用力", "yònglì", "Mengerahkan tenaga"),
            MatchPairItem("u165_s4_p2_m3_2", "大力", "dàlì", "Dengan giat / kuat"),
            MatchPairItem("u165_s4_p2_m3_3", "严肃", "yánsù", "Serius / tegas")
        )
    ),

    Exercise(
        id = "u165_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dengan giat / kuat",
        sentenceWithBlank = "大力 (________)",
        targetHanzi = "大力",
        targetPinyin = "dàlì",
        correctAnswer = "dali",
        keyboardKeys = listOf("d", "a", "l", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大力"
    ),

    Exercise(
        id = "u165_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Serius / tegas",
        sentenceWithBlank = "严肃 (________)",
        targetHanzi = "严肃",
        targetPinyin = "yánsù",
        correctAnswer = "yansu",
        keyboardKeys = listOf("y", "a", "n", "s", "u", "e", "i", "o", "g", "h", "t", "l"),
        audioToSpeak = "严肃"
    ),

    Exercise(
        id = "u165_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 大家 对 我们的 大力 支持。",
        targetPinyin = "Xièxie dàjiā duì wǒmende dàlì zhīchí.",
        targetTranslation = "Terima kasih atas dukungan besar semuanya kepada kami.",
        correctAnswer = "Terima kasih atas dukungan besar semuanya kepada kami.",
        audioToSpeak = "谢谢大家对我们的大力支持。",
        options = listOf(
            "Terima kasih atas dukungan besar semuanya kepada kami.",
            "Anak muda harus berjuang gigih demi impian.",
            "Tenang saja, saya pasti berusaha sebaik mungkin membantumu.",
            "Tolong dorong pintu ini dengan kuat."
        )
    ),

    Exercise(
        id = "u165_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 一个 非常 严肃的 问题。",
        targetPinyin = "Zhè shì yígè fēicháng yánsùde wèntí.",
        targetTranslation = "Ini adalah masalah yang sangat serius.",
        correctAnswer = "Ini adalah masalah yang sangat serius.",
        illustrationRes = 0,
        audioToSpeak = "这是一个非常严肃的问题。",
        options = listOf(
            "Ini adalah masalah yang sangat serius.",
            "Dia mengakui dirinya salah.",
            "Tiket ini sudah tidak berlaku.",
            "Dia menyangkal kejadian ini."
        )
    ),

    Exercise(
        id = "u165_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih atas dukungan besar semuanya kepada kami.",
        targetHanzi = "谢谢 大家 对 我们的 大力 支持。",
        targetPinyin = "Xièxie dàjiā duì wǒmende dàlì zhīchí.",
        wordChips = listOf("对:duì", "我们的:wǒmende", "大力:dàlì", "大家:dàjiā", "谢谢:Xièxie", "支持。:zhīchí."),
        correctAnswer = "谢谢,大家,对,我们的,大力,支持。",
        illustrationRes = 0,
        audioToSpeak = "谢谢大家对我们的大力支持。"
    ),

    Exercise(
        id = "u165_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah masalah yang sangat serius.",
        targetHanzi = "这 是 一个 非常 严肃的 问题。",
        targetPinyin = "Zhè shì yígè fēicháng yánsùde wèntí.",
        wordChips = listOf("是:shì", "严肃的:yánsùde", "这:Zhè", "一个:yígè", "非常:fēicháng", "问题。:wèntí."),
        correctAnswer = "这,是,一个,非常,严肃的,问题。",
        audioToSpeak = "这是一个非常严肃的问题。"
    )
)
