package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab67Stage4Part1Exercises = listOf(
    Exercise(
        id = "u67_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚我要加班。",
        targetPinyin = "Jīnwǎn wǒ yào jiābān.",
        targetTranslation = "Malam ini saya harus lembur.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("加班。:jiābān.", "我:wǒ", "今晚:Jīnwǎn", "要:yào"),
        correctAnswer = "今晚,我,要,加班。",
        audioToSpeak = "今晚我要加班。"
    ),
    Exercise(
        id = "u67_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天交报告。",
        targetPinyin = "Míngtiān jiāo bàogào.",
        targetTranslation = "Besok menyerahkan laporan.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("交:jiāo", "明天:Míngtiān", "报告。:bàogào."),
        correctAnswer = "明天,交,报告。",
        audioToSpeak = "明天交报告。"
    ),
    Exercise(
        id = "u67_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚我要加班。",
        targetPinyin = "Jīnwǎn wǒ yào jiābān.",
        targetTranslation = "Malam ini saya harus lembur.",
        sentenceWithBlank = "____ 我 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "加班。:jiābān.", "我:wǒ", "要:yào"),
        correctAnswer = "今晚,加班。",
        audioToSpeak = "今晚我要加班。"
    ),
    Exercise(
        id = "u67_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天交报告。",
        targetPinyin = "Míngtiān jiāo bàogào.",
        targetTranslation = "Besok menyerahkan laporan.",
        sentenceWithBlank = "____ 交 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "报告。:bàogào.", "交:jiāo", "加班。:jiābān."),
        correctAnswer = "明天,报告。",
        audioToSpeak = "明天交报告。"
    ),
    Exercise(
        id = "u67_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "任务",
        targetPinyin = "rènwu",
        targetTranslation = "Tugas / misi",
        correctAnswer = "Tugas / misi",
        audioToSpeak = "任务",
        pictureOptions = listOf(
            PictureOption("u67_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u67_s4_p1_opt1_1", "Tugas / misi", "", R.drawable.art_food_noodles, true),
            PictureOption("u67_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u67_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u67_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加班",
        targetPinyin = "jiābān",
        targetTranslation = "Bekerja lembur",
        correctAnswer = "Bekerja lembur",
        audioToSpeak = "加班",
        pictureOptions = listOf(
            PictureOption("u67_s4_p1_opt2_1", "Bekerja lembur", "", R.drawable.art_edu_classroom, true),
            PictureOption("u67_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u67_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u67_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u67_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交",
        targetPinyin = "jiāo",
        targetTranslation = "Menyerahkan / berteman",
        correctAnswer = "Menyerahkan / berteman",
        audioToSpeak = "交",
        pictureOptions = listOf(
            PictureOption("u67_s4_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u67_s4_p1_q3_pc1_opt4", "Menyerahkan / berteman", "", R.drawable.art_two_friends, true),
            PictureOption("u67_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u67_s4_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u67_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s4_p1_m3_1", "任务", "rènwu", "Tugas / misi"),
            MatchPairItem("u67_s4_p1_m3_2", "加班", "jiābān", "Bekerja lembur"),
            MatchPairItem("u67_s4_p1_m3_3", "交", "jiāo", "Menyerahkan / berteman")
        )
    ),

    Exercise(
        id = "u67_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tugas / misi",
        sentenceWithBlank = "任务 (________)",
        targetHanzi = "任务",
        targetPinyin = "rènwu",
        correctAnswer = "renwu",
        keyboardKeys = listOf("r", "e", "n", "w", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "任务"
    ),

    Exercise(
        id = "u67_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bekerja lembur",
        sentenceWithBlank = "加班 (________)",
        targetHanzi = "加班",
        targetPinyin = "jiābān",
        correctAnswer = "jiaban",
        keyboardKeys = listOf("j", "i", "a", "b", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "加班"
    ),

    Exercise(
        id = "u67_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 我 要 加班。",
        targetPinyin = "Jīnwǎn wǒ yào jiābān.",
        targetTranslation = "Malam ini saya harus lembur.",
        correctAnswer = "Malam ini saya harus lembur.",
        audioToSpeak = "今晚我要加班。",
        options = listOf(
            "Malam ini saya harus lembur.",
            "Printernya rusak.",
            "Tolong fotokopi dokumen ini dua rangkap.",
            "Printer kantor kehabisan kertas."
        )
    ),

    Exercise(
        id = "u67_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 交 报告。",
        targetPinyin = "Míngtiān jiāo bàogào.",
        targetTranslation = "Besok menyerahkan laporan.",
        correctAnswer = "Besok menyerahkan laporan.",
        illustrationRes = 0,
        audioToSpeak = "明天交报告。",
        options = listOf(
            "Besok menyerahkan laporan.",
            "Dia setiap hari mengumpulkan tugas tepat waktu.",
            "Saya sangat mendukungmu.",
            "Kami memiliki tujuan bersama."
        )
    ),

    Exercise(
        id = "u67_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam ini saya harus lembur.",
        targetHanzi = "今晚 我 要 加班。",
        targetPinyin = "Jīnwǎn wǒ yào jiābān.",
        wordChips = listOf("加班。:jiābān.", "我:wǒ", "今晚:Jīnwǎn", "要:yào"),
        correctAnswer = "今晚,我,要,加班。",
        illustrationRes = 0,
        audioToSpeak = "今晚我要加班。"
    ),

    Exercise(
        id = "u67_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok menyerahkan laporan.",
        targetHanzi = "明天 交 报告。",
        targetPinyin = "Míngtiān jiāo bàogào.",
        wordChips = listOf("交:jiāo", "明天:Míngtiān", "报告。:bàogào."),
        correctAnswer = "明天,交,报告。",
        audioToSpeak = "明天交报告。"
    )
)

val bab67Stage4Part2Exercises = listOf(
    Exercise(
        id = "u67_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加班",
        targetPinyin = "jiābān",
        targetTranslation = "Bekerja lembur",
        correctAnswer = "Bekerja lembur",
        audioToSpeak = "加班",
        pictureOptions = listOf(
            PictureOption("u67_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u67_s4_p2_opt1_1", "Bekerja lembur", "", R.drawable.art_edu_classroom, true),
            PictureOption("u67_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u67_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u67_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交",
        targetPinyin = "jiāo",
        targetTranslation = "Menyerahkan / berteman",
        correctAnswer = "Menyerahkan / berteman",
        audioToSpeak = "交",
        pictureOptions = listOf(
            PictureOption("u67_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u67_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u67_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u67_s4_p2_opt2_1", "Menyerahkan / berteman", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u67_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "任务",
        targetPinyin = "rènwu",
        targetTranslation = "Tugas / misi",
        correctAnswer = "Tugas / misi",
        audioToSpeak = "任务",
        pictureOptions = listOf(
            PictureOption("u67_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u67_s4_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u67_s4_p2_q3_pc1_opt4", "Tugas / misi", "", R.drawable.art_food_noodles, true),
            PictureOption("u67_s4_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u67_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s4_p2_m3_1", "任务", "rènwu", "Tugas / misi"),
            MatchPairItem("u67_s4_p2_m3_2", "加班", "jiābān", "Bekerja lembur"),
            MatchPairItem("u67_s4_p2_m3_3", "交", "jiāo", "Menyerahkan / berteman")
        )
    ),

    Exercise(
        id = "u67_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bekerja lembur",
        sentenceWithBlank = "加班 (________)",
        targetHanzi = "加班",
        targetPinyin = "jiābān",
        correctAnswer = "jiaban",
        keyboardKeys = listOf("j", "i", "a", "b", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "加班"
    ),

    Exercise(
        id = "u67_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyerahkan / berteman",
        sentenceWithBlank = "交 (________)",
        targetHanzi = "交",
        targetPinyin = "jiāo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "交"
    ),

    Exercise(
        id = "u67_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 任务 很 重要， 请 认真做。",
        targetPinyin = "Zhège rènwu hěn zhòngyào, qǐng rènzhēnzuò.",
        targetTranslation = "Tugas ini sangat penting, tolong kerjakan serius.",
        correctAnswer = "Tugas ini sangat penting, tolong kerjakan serius.",
        audioToSpeak = "这个任务很重要，请认真做。",
        options = listOf(
            "Tugas ini sangat penting, tolong kerjakan serius.",
            "Tolong fotokopi dokumen ini dua rangkap.",
            "Printer kantor kehabisan kertas.",
            "Malam ini saya harus lembur."
        )
    ),

    Exercise(
        id = "u67_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 每天 都 按时 交 作业。",
        targetPinyin = "Tā měitiān dōu ànshí jiāo zuòyè.",
        targetTranslation = "Dia setiap hari mengumpulkan tugas tepat waktu.",
        correctAnswer = "Dia setiap hari mengumpulkan tugas tepat waktu.",
        illustrationRes = 0,
        audioToSpeak = "她每天都按时交作业。",
        options = listOf(
            "Dia setiap hari mengumpulkan tugas tepat waktu.",
            "Saya sangat mendukungmu.",
            "Kami memiliki tujuan bersama.",
            "Kita perlu memperkuat kerja sama tim."
        )
    ),

    Exercise(
        id = "u67_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tugas ini sangat penting, tolong kerjakan serius.",
        targetHanzi = "这个 任务 很 重要， 请 认真做。",
        targetPinyin = "Zhège rènwu hěn zhòngyào, qǐng rènzhēnzuò.",
        wordChips = listOf("请:qǐng", "很:hěn", "认真做。:rènzhēnzuò.", "这个:Zhège", "重要，:zhòngyào,", "任务:rènwu"),
        correctAnswer = "这个,任务,很,重要，,请,认真做。",
        illustrationRes = 0,
        audioToSpeak = "这个任务很重要，请认真做。"
    ),

    Exercise(
        id = "u67_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia setiap hari mengumpulkan tugas tepat waktu.",
        targetHanzi = "她 每天 都 按时 交 作业。",
        targetPinyin = "Tā měitiān dōu ànshí jiāo zuòyè.",
        wordChips = listOf("每天:měitiān", "都:dōu", "交:jiāo", "作业。:zuòyè.", "按时:ànshí", "她:Tā"),
        correctAnswer = "她,每天,都,按时,交,作业。",
        audioToSpeak = "她每天都按时交作业。"
    )
)
