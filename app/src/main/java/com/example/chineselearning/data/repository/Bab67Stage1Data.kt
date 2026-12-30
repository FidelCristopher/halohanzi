package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab67Stage1Part1Exercises = listOf(
    Exercise(
        id = "u67_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我有新计划。",
        targetPinyin = "Wǒ yǒu xīn jìhuà.",
        targetTranslation = "Saya punya rencana baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新:xīn", "有:yǒu", "我:Wǒ", "计划。:jìhuà."),
        correctAnswer = "我,有,新,计划。",
        audioToSpeak = "我有新计划。"
    ),
    Exercise(
        id = "u67_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请看这个时间表。",
        targetPinyin = "Qǐng kàn zhège shíjiānbiǎo.",
        targetTranslation = "Silakan lihat jadwal ini.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看:kàn", "时间表。:shíjiānbiǎo.", "这个:zhège", "请:Qǐng"),
        correctAnswer = "请,看,这个,时间表。",
        audioToSpeak = "请看这个时间表。"
    ),
    Exercise(
        id = "u67_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我有新计划。",
        targetPinyin = "Wǒ yǒu xīn jìhuà.",
        targetTranslation = "Saya punya rencana baru.",
        sentenceWithBlank = "____ 有 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "计划。:jìhuà.", "新:xīn", "有:yǒu"),
        correctAnswer = "我,计划。",
        audioToSpeak = "我有新计划。"
    ),
    Exercise(
        id = "u67_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请看这个时间表。",
        targetPinyin = "Qǐng kàn zhège shíjiānbiǎo.",
        targetTranslation = "Silakan lihat jadwal ini.",
        sentenceWithBlank = "____ 看 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "时间表。:shíjiānbiǎo.", "看:kàn", "这个:zhège"),
        correctAnswer = "请,时间表。",
        audioToSpeak = "请看这个时间表。"
    ),
    Exercise(
        id = "u67_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安排",
        targetPinyin = "ānpái",
        targetTranslation = "Mengatur / menyusun",
        correctAnswer = "Mengatur / menyusun",
        audioToSpeak = "安排",
        pictureOptions = listOf(
            PictureOption("u67_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u67_s1_p1_opt1_1", "Mengatur / menyusun", "", R.drawable.art_edu_author, true),
            PictureOption("u67_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u67_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u67_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计划",
        targetPinyin = "jìhuà",
        targetTranslation = "Rencana / merencanakan",
        correctAnswer = "Rencana / merencanakan",
        audioToSpeak = "计划",
        pictureOptions = listOf(
            PictureOption("u67_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u67_s1_p1_opt2_1", "Rencana / merencanakan", "", R.drawable.art_target_goal, true),
            PictureOption("u67_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u67_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u67_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时间表",
        targetPinyin = "shíjiānbiǎo",
        targetTranslation = "Jadwal",
        correctAnswer = "Jadwal",
        audioToSpeak = "时间表",
        pictureOptions = listOf(
            PictureOption("u67_s1_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u67_s1_p1_q3_pc1_opt2", "Jadwal", "", R.drawable.art_time_clock, true),
            PictureOption("u67_s1_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u67_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u67_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s1_p1_m3_1", "安排", "ānpái", "Mengatur / menyusun"),
            MatchPairItem("u67_s1_p1_m3_2", "计划", "jìhuà", "Rencana / merencanakan"),
            MatchPairItem("u67_s1_p1_m3_3", "时间表", "shíjiānbiǎo", "Jadwal")
        )
    ),

    Exercise(
        id = "u67_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengatur / menyusun",
        sentenceWithBlank = "安排 (________)",
        targetHanzi = "安排",
        targetPinyin = "ānpái",
        correctAnswer = "anpai",
        keyboardKeys = listOf("a", "n", "p", "i", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "安排"
    ),

    Exercise(
        id = "u67_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rencana / merencanakan",
        sentenceWithBlank = "计划 (________)",
        targetHanzi = "计划",
        targetPinyin = "jìhuà",
        correctAnswer = "jihua",
        keyboardKeys = listOf("j", "i", "h", "u", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "计划"
    ),

    Exercise(
        id = "u67_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 有 新 计划。",
        targetPinyin = "Wǒ yǒu xīn jìhuà.",
        targetTranslation = "Saya punya rencana baru.",
        correctAnswer = "Saya punya rencana baru.",
        audioToSpeak = "我有新计划。",
        options = listOf(
            "Saya punya rencana baru.",
            "Silakan isi formulir ini.",
            "Dokumennya ada di atas meja.",
            "Saya membeli sebuah arloji baru."
        )
    ),

    Exercise(
        id = "u67_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 看 这个 时间表。",
        targetPinyin = "Qǐng kàn zhège shíjiānbiǎo.",
        targetTranslation = "Silakan lihat jadwal ini.",
        correctAnswer = "Silakan lihat jadwal ini.",
        illustrationRes = 0,
        audioToSpeak = "请看这个时间表。",
        options = listOf(
            "Silakan lihat jadwal ini.",
            "Saya membeli sebuah arloji baru.",
            "Tolong simpan dokumen penting dengan baik.",
            "Tolong bantu saya mencetak."
        )
    ),

    Exercise(
        id = "u67_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya punya rencana baru.",
        targetHanzi = "我 有 新 计划。",
        targetPinyin = "Wǒ yǒu xīn jìhuà.",
        wordChips = listOf("新:xīn", "有:yǒu", "我:Wǒ", "计划。:jìhuà."),
        correctAnswer = "我,有,新,计划。",
        illustrationRes = 0,
        audioToSpeak = "我有新计划。"
    ),

    Exercise(
        id = "u67_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan lihat jadwal ini.",
        targetHanzi = "请 看 这个 时间表。",
        targetPinyin = "Qǐng kàn zhège shíjiānbiǎo.",
        wordChips = listOf("看:kàn", "时间表。:shíjiānbiǎo.", "这个:zhège", "请:Qǐng"),
        correctAnswer = "请,看,这个,时间表。",
        audioToSpeak = "请看这个时间表。"
    )
)

val bab67Stage1Part2Exercises = listOf(
    Exercise(
        id = "u67_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计划",
        targetPinyin = "jìhuà",
        targetTranslation = "Rencana / merencanakan",
        correctAnswer = "Rencana / merencanakan",
        audioToSpeak = "计划",
        pictureOptions = listOf(
            PictureOption("u67_s1_p2_opt1_1", "Rencana / merencanakan", "", R.drawable.art_target_goal, true),
            PictureOption("u67_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u67_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u67_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u67_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时间表",
        targetPinyin = "shíjiānbiǎo",
        targetTranslation = "Jadwal",
        correctAnswer = "Jadwal",
        audioToSpeak = "时间表",
        pictureOptions = listOf(
            PictureOption("u67_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u67_s1_p2_opt2_1", "Jadwal", "", R.drawable.art_time_clock, true),
            PictureOption("u67_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u67_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u67_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安排",
        targetPinyin = "ānpái",
        targetTranslation = "Mengatur / menyusun",
        correctAnswer = "Mengatur / menyusun",
        audioToSpeak = "安排",
        pictureOptions = listOf(
            PictureOption("u67_s1_p2_q3_pc1_opt2", "Mengatur / menyusun", "", R.drawable.art_edu_author, true),
            PictureOption("u67_s1_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u67_s1_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u67_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u67_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s1_p2_m3_1", "安排", "ānpái", "Mengatur / menyusun"),
            MatchPairItem("u67_s1_p2_m3_2", "计划", "jìhuà", "Rencana / merencanakan"),
            MatchPairItem("u67_s1_p2_m3_3", "时间表", "shíjiānbiǎo", "Jadwal")
        )
    ),

    Exercise(
        id = "u67_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rencana / merencanakan",
        sentenceWithBlank = "计划 (________)",
        targetHanzi = "计划",
        targetPinyin = "jìhuà",
        correctAnswer = "jihua",
        keyboardKeys = listOf("j", "i", "h", "u", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "计划"
    ),

    Exercise(
        id = "u67_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jadwal",
        sentenceWithBlank = "时间表 (________)",
        targetHanzi = "时间表",
        targetPinyin = "shíjiānbiǎo",
        correctAnswer = "shijianbiao",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "b", "o", "e", "u", "g", "t"),
        audioToSpeak = "时间表"
    ),

    Exercise(
        id = "u67_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经理 安排 了 明天 的 会议。",
        targetPinyin = "Jīnglǐ ānpái le míngtiān de huìyì.",
        targetTranslation = "Manajer sudah mengatur rapat besok.",
        correctAnswer = "Manajer sudah mengatur rapat besok.",
        audioToSpeak = "经理安排了明天的会议。",
        options = listOf(
            "Manajer sudah mengatur rapat besok.",
            "Dokumennya ada di atas meja.",
            "Saya membeli sebuah arloji baru.",
            "Tolong simpan dokumen penting dengan baik."
        )
    ),

    Exercise(
        id = "u67_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 按照 计划 完成了 任务。",
        targetPinyin = "Wǒmen ànzhào jìhuà wánchéngle rènwu.",
        targetTranslation = "Kami menyelesaikan tugas sesuai rencana.",
        correctAnswer = "Kami menyelesaikan tugas sesuai rencana.",
        illustrationRes = 0,
        audioToSpeak = "我们按照计划完成了任务。",
        options = listOf(
            "Kami menyelesaikan tugas sesuai rencana.",
            "Tolong simpan dokumen penting dengan baik.",
            "Tolong bantu saya mencetak.",
            "Printernya rusak."
        )
    ),

    Exercise(
        id = "u67_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Manajer sudah mengatur rapat besok.",
        targetHanzi = "经理 安排 了 明天 的 会议。",
        targetPinyin = "Jīnglǐ ānpái le míngtiān de huìyì.",
        wordChips = listOf("经理:Jīnglǐ", "明天:míngtiān", "了:le", "的:de", "安排:ānpái", "会议。:huìyì."),
        correctAnswer = "经理,安排,了,明天,的,会议。",
        illustrationRes = 0,
        audioToSpeak = "经理安排了明天的会议。"
    ),

    Exercise(
        id = "u67_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menyelesaikan tugas sesuai rencana.",
        targetHanzi = "我们 按照 计划 完成了 任务。",
        targetPinyin = "Wǒmen ànzhào jìhuà wánchéngle rènwu.",
        wordChips = listOf("完成了:wánchéngle", "计划:jìhuà", "按照:ànzhào", "我们:Wǒmen", "任务。:rènwu."),
        correctAnswer = "我们,按照,计划,完成了,任务。",
        audioToSpeak = "我们按照计划完成了任务。"
    )
)
