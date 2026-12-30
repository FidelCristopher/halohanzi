package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 4: Bertanya, Pertanyaan & Anda
 * Kosakata: 问 (wèn), 问题 (wèntí), 您 (nín)
 */

val bab15Stage4Part1Exercises = listOf(
    Exercise(
        id = "u15_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有不懂的就问",
        targetPinyin = "Yǒu bùdǒng de jiù wèn",
        targetTranslation = "Kalau ada yang tidak paham langsung tanya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "就:jiù", "有:Yǒu", "不懂:bùdǒng", "问:wèn"),
        correctAnswer = "有,不懂,的,就,问",
        audioToSpeak = "有不懂的就问。"
    ),
    Exercise(
        id = "u15_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "您找哪位老师",
        targetPinyin = "Nín zhǎo nǎwèi lǎoshī",
        targetTranslation = "Anda mencari guru yang mana?",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师:lǎoshī", "找:zhǎo", "哪位:nǎwèi", "您:Nín"),
        correctAnswer = "您,找,哪位,老师",
        audioToSpeak = "您找哪位老师。"
    ),
    Exercise(
        id = "u15_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有不懂的就问",
        targetPinyin = "Yǒu bùdǒng de jiù wèn",
        targetTranslation = "Kalau ada yang tidak paham langsung tanya.",
        sentenceWithBlank = "____ 不懂 的 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有:Yǒu", "问:wèn", "的:de", "就:jiù"),
        correctAnswer = "有,问",
        audioToSpeak = "有不懂的就问。"
    ),
    Exercise(
        id = "u15_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "您找哪位老师",
        targetPinyin = "Nín zhǎo nǎwèi lǎoshī",
        targetTranslation = "Anda mencari guru yang mana?",
        sentenceWithBlank = "____ 找 哪位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("您:Nín", "老师:lǎoshī", "找:zhǎo", "哪位:nǎwèi"),
        correctAnswer = "您,老师",
        audioToSpeak = "您找哪位老师。"
    ),
    Exercise(
        id = "u15_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "问",
        targetPinyin = "wèn",
        targetTranslation = "bertanya",
        correctAnswer = "bertanya",
        audioToSpeak = "问",
        pictureOptions = listOf(
            PictureOption("u15_s4_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u15_s4_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u15_s4_p1_p1_1", "bertanya", "", R.drawable.art_log_question, true),
            PictureOption("u15_s4_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u15_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "问题",
        targetPinyin = "wèntí",
        targetTranslation = "pertanyaan / masalah",
        correctAnswer = "pertanyaan / masalah",
        audioToSpeak = "问题",
        pictureOptions = listOf(
            PictureOption("u15_s4_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u15_s4_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u15_s4_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u15_s4_p1_p2_1", "pertanyaan / masalah", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u15_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s4_p1_q3_pc1_opt4", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s4_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u15_s4_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u15_s4_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u15_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s4_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u15_s4_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u15_s4_p1_q3_pc2_opt3", "ponsel / HP", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s4_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u15_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s4_p1_q3_1", "问", "wèn", "bertanya"),
            MatchPairItem("u15_s4_p1_q3_2", "问题", "wèntí", "pertanyaan / masalah"),
            MatchPairItem("u15_s4_p1_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s4_p1_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertanya",
        sentenceWithBlank = "问 (________)",
        targetHanzi = "问",
        targetPinyin = "wèn",
        correctAnswer = "wen",
        keyboardKeys = listOf("w", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "问"
    ),
    Exercise(
        id = "u15_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertanyaan / masalah",
        sentenceWithBlank = "问题 (________)",
        targetHanzi = "问题",
        targetPinyin = "wèntí",
        correctAnswer = "wenti",
        keyboardKeys = listOf("w", "e", "n", "t", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "问题"
    ),
    Exercise(
        id = "u15_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 不懂 的 就 问",
        targetPinyin = "Yǒu bùdǒng de jiù wèn",
        targetTranslation = "Kalau ada yang tidak paham langsung tanya.",
        options = listOf(
            "Kalau ada yang tidak paham langsung tanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau ada yang tidak paham langsung tanya.",
        audioToSpeak = "有不懂的就问。"
    ),
    Exercise(
        id = "u15_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "您 找 哪位 老师",
        targetPinyin = "Nín zhǎo nǎwèi lǎoshī",
        targetTranslation = "Anda mencari guru yang mana?",
        options = listOf(
            "Anda mencari guru yang mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anda mencari guru yang mana?",
        audioToSpeak = "您找哪位老师。"
    ),
    Exercise(
        id = "u15_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "有 不懂 的 就 问",
        targetPinyin = "Yǒu bùdǒng de jiù wèn",
        targetTranslation = "Kalau ada yang tidak paham langsung tanya.",
        sentenceWithBlank = "Arti dari 「问」 adalah ________.",
        options = listOf("ponsel", "telepon", "halo (saat menelepon)", "bertanya"),
        correctAnswer = "bertanya",
        audioToSpeak = "有不懂的就问。"
    ),
    Exercise(
        id = "u15_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau ada yang tidak paham langsung tanya.",
        targetHanzi = "有 不懂 的 就 问",
        targetPinyin = "Yǒu bùdǒng de jiù wèn",
        wordChips = listOf("的:de", "就:jiù", "有:Yǒu", "不懂:bùdǒng", "问:wèn"),
        correctAnswer = "有,不懂,的,就,问",
        illustrationRes = 0,
        audioToSpeak = "有不懂的就问。"
    ),
    Exercise(
        id = "u15_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anda mencari guru yang mana?",
        targetHanzi = "您 找 哪位 老师",
        targetPinyin = "Nín zhǎo nǎwèi lǎoshī",
        wordChips = listOf("老师:lǎoshī", "找:zhǎo", "哪位:nǎwèi", "您:Nín"),
        correctAnswer = "您,找,哪位,老师",
        audioToSpeak = "您找哪位老师。"
    )
)

val bab15Stage4Part2Exercises = listOf(
    Exercise(
        id = "u15_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "问题",
        targetPinyin = "wèntí",
        targetTranslation = "pertanyaan / masalah",
        correctAnswer = "pertanyaan / masalah",
        audioToSpeak = "问题",
        pictureOptions = listOf(
            PictureOption("u15_s4_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u15_s4_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u15_s4_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u15_s4_p2_p1_1", "pertanyaan / masalah", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u15_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "您",
        targetPinyin = "nín",
        targetTranslation = "Anda (sopan)",
        correctAnswer = "Anda (sopan)",
        audioToSpeak = "您",
        pictureOptions = listOf(
            PictureOption("u15_s4_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u15_s4_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u15_s4_p2_p2_1", "Anda (sopan)", "", R.drawable.art_etq_bow, true),
            PictureOption("u15_s4_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u15_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s4_p2_q3_pc1_opt1", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s4_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u15_s4_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u15_s4_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u15_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s4_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u15_s4_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u15_s4_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u15_s4_p2_q3_pc2_opt4", "ponsel / HP", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u15_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s4_p2_q3_1", "问题", "wèntí", "pertanyaan / masalah"),
            MatchPairItem("u15_s4_p2_q3_2", "您", "nín", "Anda (sopan)"),
            MatchPairItem("u15_s4_p2_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s4_p2_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertanyaan / masalah",
        sentenceWithBlank = "问题 (________)",
        targetHanzi = "问题",
        targetPinyin = "wèntí",
        correctAnswer = "wenti",
        keyboardKeys = listOf("w", "e", "n", "t", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "问题"
    ),
    Exercise(
        id = "u15_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Anda (sopan)",
        sentenceWithBlank = "您 (________)",
        targetHanzi = "您",
        targetPinyin = "nín",
        correctAnswer = "nin",
        keyboardKeys = listOf("n", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "您"
    ),
    Exercise(
        id = "u15_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 我有 一个 语法 问题 想问您",
        targetPinyin = "Lǎoshī wǒyǒu yígè yǔfǎ wèntí xiǎngwènnín",
        targetTranslation = "Guru, saya punya satu pertanyaan tata bahasa untuk Anda.",
        options = listOf(
            "Guru, saya punya satu pertanyaan tata bahasa untuk Anda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru, saya punya satu pertanyaan tata bahasa untuk Anda.",
        audioToSpeak = "老师我有一个语法问题想问您。"
    ),
    Exercise(
        id = "u15_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 您的 热情 帮助 辛苦 了",
        targetPinyin = "Xièxie nínde rèqíng bāngzhù xīnkǔ le",
        targetTranslation = "Terima kasih banyak atas bantuan ramah Anda.",
        options = listOf(
            "Terima kasih banyak atas bantuan ramah Anda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih banyak atas bantuan ramah Anda.",
        audioToSpeak = "谢谢您的热情帮助辛苦了。"
    ),
    Exercise(
        id = "u15_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老师 我有 一个 语法 问题 想问您",
        targetPinyin = "Lǎoshī wǒyǒu yígè yǔfǎ wèntí xiǎngwènnín",
        targetTranslation = "Guru, saya punya satu pertanyaan tata bahasa untuk Anda.",
        sentenceWithBlank = "Guru, saya punya satu ________ tata bahasa untuk Anda.",
        options = listOf("telepon", "halo (saat menelepon)", "pertanyaan", "ponsel"),
        correctAnswer = "pertanyaan",
        audioToSpeak = "老师我有一个语法问题想问您。"
    ),
    Exercise(
        id = "u15_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru, saya punya satu pertanyaan tata bahasa untuk Anda.",
        targetHanzi = "老师 我有 一个 语法 问题 想问您",
        targetPinyin = "Lǎoshī wǒyǒu yígè yǔfǎ wèntí xiǎngwènnín",
        wordChips = listOf("语法:yǔfǎ", "老师:Lǎoshī", "想问您:xiǎngwènnín", "问题:wèntí", "一个:yígè", "我有:wǒyǒu"),
        correctAnswer = "老师,我有,一个,语法,问题,想问您",
        illustrationRes = 0,
        audioToSpeak = "老师我有一个语法问题想问您。"
    ),
    Exercise(
        id = "u15_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terima kasih banyak atas bantuan ramah Anda.",
        targetHanzi = "谢谢 您的 热情 帮助 辛苦 了",
        targetPinyin = "Xièxie nínde rèqíng bāngzhù xīnkǔ le",
        wordChips = listOf("您的:nínde", "谢谢:Xièxie", "帮助:bāngzhù", "热情:rèqíng", "了:le", "辛苦:xīnkǔ"),
        correctAnswer = "谢谢,您的,热情,帮助,辛苦,了",
        audioToSpeak = "谢谢您的热情帮助辛苦了。"
    )
)
