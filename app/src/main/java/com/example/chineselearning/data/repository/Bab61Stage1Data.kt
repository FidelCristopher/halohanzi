package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage1Part1Exercises = listOf(
    Exercise(
        id = "u61_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我今天去报名。",
        targetPinyin = "Wǒ jīntiān qù bàomíng.",
        targetTranslation = "Hari ini saya pergi mendaftar.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "报名。:bàomíng.", "去:qù", "今天:jīntiān"),
        correctAnswer = "我,今天,去,报名。",
        audioToSpeak = "我今天去报名。"
    ),
    Exercise(
        id = "u61_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请带身份证。",
        targetPinyin = "Qǐng dài shēnfènzhèng.",
        targetTranslation = "Tolong bawa kartu identitas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("身份证。:shēnfènzhèng.", "带:dài", "请:Qǐng"),
        correctAnswer = "请,带,身份证。",
        audioToSpeak = "请带身份证。"
    ),
    Exercise(
        id = "u61_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我今天去报名。",
        targetPinyin = "Wǒ jīntiān qù bàomíng.",
        targetTranslation = "Hari ini saya pergi mendaftar.",
        sentenceWithBlank = "____ 今天 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "报名。:bàomíng.", "去:qù", "今天:jīntiān"),
        correctAnswer = "我,报名。",
        audioToSpeak = "我今天去报名。"
    ),
    Exercise(
        id = "u61_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请带身份证。",
        targetPinyin = "Qǐng dài shēnfènzhèng.",
        targetTranslation = "Tolong bawa kartu identitas.",
        sentenceWithBlank = "____ 带 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "身份证。:shēnfènzhèng.", "带:dài", "我:Wǒ"),
        correctAnswer = "请,身份证。",
        audioToSpeak = "请带身份证。"
    ),
    Exercise(
        id = "u61_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报名",
        targetPinyin = "bàomíng",
        targetTranslation = "Mendaftar",
        correctAnswer = "Mendaftar",
        audioToSpeak = "报名",
        pictureOptions = listOf(
            PictureOption("u61_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u61_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u61_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s1_p1_opt1_1", "Mendaftar", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u61_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入学",
        targetPinyin = "rùxué",
        targetTranslation = "Masuk sekolah / kuliah",
        correctAnswer = "Masuk sekolah / kuliah",
        audioToSpeak = "入学",
        pictureOptions = listOf(
            PictureOption("u61_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u61_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u61_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u61_s1_p1_opt2_1", "Masuk sekolah / kuliah", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u61_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身份证",
        targetPinyin = "shēnfènzhèng",
        targetTranslation = "Kartu identitas",
        correctAnswer = "Kartu identitas",
        audioToSpeak = "身份证",
        pictureOptions = listOf(
            PictureOption("u61_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u61_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u61_s1_p1_q3_pc1_opt2", "Kartu identitas", "", R.drawable.art_tour_passport, true),
            PictureOption("u61_s1_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u61_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s1_p1_m3_1", "报名", "bàomíng", "Mendaftar"),
            MatchPairItem("u61_s1_p1_m3_2", "入学", "rùxué", "Masuk sekolah / kuliah"),
            MatchPairItem("u61_s1_p1_m3_3", "身份证", "shēnfènzhèng", "Kartu identitas")
        )
    ),

    Exercise(
        id = "u61_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendaftar",
        sentenceWithBlank = "报名 (________)",
        targetHanzi = "报名",
        targetPinyin = "bàomíng",
        correctAnswer = "baoming",
        keyboardKeys = listOf("b", "a", "o", "m", "i", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "报名"
    ),

    Exercise(
        id = "u61_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masuk sekolah / kuliah",
        sentenceWithBlank = "入学 (________)",
        targetHanzi = "入学",
        targetPinyin = "rùxué",
        correctAnswer = "ruxue",
        keyboardKeys = listOf("r", "u", "x", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "入学"
    ),

    Exercise(
        id = "u61_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 今天 去 报名。",
        targetPinyin = "Wǒ jīntiān qù bàomíng.",
        targetTranslation = "Hari ini saya pergi mendaftar.",
        correctAnswer = "Hari ini saya pergi mendaftar.",
        audioToSpeak = "我今天去报名。",
        options = listOf(
            "Hari ini saya pergi mendaftar.",
            "Kamu belajar jurusan apa?",
            "Dia adalah dekan kami.",
            "Saya belajar bahasa Mandarin di fakultas bahasa."
        )
    ),

    Exercise(
        id = "u61_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 带 身份证。",
        targetPinyin = "Qǐng dài shēnfènzhèng.",
        targetTranslation = "Tolong bawa kartu identitas.",
        correctAnswer = "Tolong bawa kartu identitas.",
        illustrationRes = 0,
        audioToSpeak = "请带身份证。",
        options = listOf(
            "Tolong bawa kartu identitas.",
            "Saya belajar bahasa Mandarin di fakultas bahasa.",
            "Dia sangat menyukai jurusannya sendiri.",
            "Profesor Li sangat terkenal."
        )
    ),

    Exercise(
        id = "u61_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini saya pergi mendaftar.",
        targetHanzi = "我 今天 去 报名。",
        targetPinyin = "Wǒ jīntiān qù bàomíng.",
        wordChips = listOf("我:Wǒ", "报名。:bàomíng.", "去:qù", "今天:jīntiān"),
        correctAnswer = "我,今天,去,报名。",
        illustrationRes = 0,
        audioToSpeak = "我今天去报名。"
    ),

    Exercise(
        id = "u61_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bawa kartu identitas.",
        targetHanzi = "请 带 身份证。",
        targetPinyin = "Qǐng dài shēnfènzhèng.",
        wordChips = listOf("身份证。:shēnfènzhèng.", "带:dài", "请:Qǐng"),
        correctAnswer = "请,带,身份证。",
        audioToSpeak = "请带身份证。"
    )
)

val bab61Stage1Part2Exercises = listOf(
    Exercise(
        id = "u61_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入学",
        targetPinyin = "rùxué",
        targetTranslation = "Masuk sekolah / kuliah",
        correctAnswer = "Masuk sekolah / kuliah",
        audioToSpeak = "入学",
        pictureOptions = listOf(
            PictureOption("u61_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u61_s1_p2_opt1_1", "Masuk sekolah / kuliah", "", R.drawable.art_edu_school, true),
            PictureOption("u61_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u61_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u61_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身份证",
        targetPinyin = "shēnfènzhèng",
        targetTranslation = "Kartu identitas",
        correctAnswer = "Kartu identitas",
        audioToSpeak = "身份证",
        pictureOptions = listOf(
            PictureOption("u61_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u61_s1_p2_opt2_1", "Kartu identitas", "", R.drawable.art_tour_passport, true),
            PictureOption("u61_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u61_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u61_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报名",
        targetPinyin = "bàomíng",
        targetTranslation = "Mendaftar",
        correctAnswer = "Mendaftar",
        audioToSpeak = "报名",
        pictureOptions = listOf(
            PictureOption("u61_s1_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s1_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u61_s1_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u61_s1_p2_q3_pc1_opt2", "Mendaftar", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u61_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s1_p2_m3_1", "报名", "bàomíng", "Mendaftar"),
            MatchPairItem("u61_s1_p2_m3_2", "入学", "rùxué", "Masuk sekolah / kuliah"),
            MatchPairItem("u61_s1_p2_m3_3", "身份证", "shēnfènzhèng", "Kartu identitas")
        )
    ),

    Exercise(
        id = "u61_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masuk sekolah / kuliah",
        sentenceWithBlank = "入学 (________)",
        targetHanzi = "入学",
        targetPinyin = "rùxué",
        correctAnswer = "ruxue",
        keyboardKeys = listOf("r", "u", "x", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "入学"
    ),

    Exercise(
        id = "u61_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kartu identitas",
        sentenceWithBlank = "身份证 (________)",
        targetHanzi = "身份证",
        targetPinyin = "shēnfènzhèng",
        correctAnswer = "shenfenzheng",
        keyboardKeys = listOf("s", "h", "e", "n", "f", "z", "g", "a", "i", "o", "u", "t"),
        audioToSpeak = "身份证"
    ),

    Exercise(
        id = "u61_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 九月 就 要 入学 了。",
        targetPinyin = "Dìdi jiǔyuè jiù yào rùxué le.",
        targetTranslation = "Adik laki-laki akan masuk sekolah bulan September.",
        correctAnswer = "Adik laki-laki akan masuk sekolah bulan September.",
        audioToSpeak = "弟弟九月就要入学了。",
        options = listOf(
            "Adik laki-laki akan masuk sekolah bulan September.",
            "Dia adalah dekan kami.",
            "Saya belajar bahasa Mandarin di fakultas bahasa.",
            "Dia sangat menyukai jurusannya sendiri."
        )
    ),

    Exercise(
        id = "u61_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "报名 的 时候 需要 用 身份证。",
        targetPinyin = "Bàomíng de shíhou xūyào yòng shēnfènzhèng.",
        targetTranslation = "Saat mendaftar perlu menggunakan kartu identitas.",
        correctAnswer = "Saat mendaftar perlu menggunakan kartu identitas.",
        illustrationRes = 0,
        audioToSpeak = "报名的时候需要用身份证。",
        options = listOf(
            "Saat mendaftar perlu menggunakan kartu identitas.",
            "Dia sangat menyukai jurusannya sendiri.",
            "Profesor Li sangat terkenal.",
            "Di dalam ruang kelas sangat tenang."
        )
    ),

    Exercise(
        id = "u61_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki akan masuk sekolah bulan September.",
        targetHanzi = "弟弟 九月 就 要 入学 了。",
        targetPinyin = "Dìdi jiǔyuè jiù yào rùxué le.",
        wordChips = listOf("入学:rùxué", "就:jiù", "弟弟:Dìdi", "九月:jiǔyuè", "要:yào", "了。:le."),
        correctAnswer = "弟弟,九月,就,要,入学,了。",
        illustrationRes = 0,
        audioToSpeak = "弟弟九月就要入学了。"
    ),

    Exercise(
        id = "u61_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat mendaftar perlu menggunakan kartu identitas.",
        targetHanzi = "报名 的 时候 需要 用 身份证。",
        targetPinyin = "Bàomíng de shíhou xūyào yòng shēnfènzhèng.",
        wordChips = listOf("的:de", "时候:shíhou", "身份证。:shēnfènzhèng.", "需要:xūyào", "报名:Bàomíng", "用:yòng"),
        correctAnswer = "报名,的,时候,需要,用,身份证。",
        audioToSpeak = "报名的时候需要用身份证。"
    )
)
