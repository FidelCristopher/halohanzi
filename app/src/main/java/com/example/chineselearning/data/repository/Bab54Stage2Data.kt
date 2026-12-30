package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 54 - Stage 2: Harus/Mesti, Tentu Saja & Kira-kira
 * Kosakata: 得 (děi), 当然 (dāngrán), 大概 (dàgài)
 */

val bab54Stage2Part1Exercises = listOf(
    Exercise(
        id = "u54_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明早要赶飞机我得早起",
        targetPinyin = "Míngzǎo yàogǎn fēijī wǒděi zǎoqǐ",
        targetTranslation = "Besok pagi harus mengejar pesawat, saya mesti bangun pagi.",
        dialogueSpeakerText = "从这里走过去大概十分钟",
        dialogueSpeakerPinyin = "Cóngzhèlǐ zǒuguòqù dàgài shí fēnzhōng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("早起:zǎoqǐ", "我得:wǒděi", "飞机:fēijī", "明早:Míngzǎo", "要赶:yàogǎn"),
        correctAnswer = "明早,要赶,飞机,我得,早起",
        audioToSpeak = "明早要赶飞机我得早起。"
    ),
    Exercise(
        id = "u54_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "从这里走过去大概十分钟",
        targetPinyin = "Cóngzhèlǐ zǒuguòqù dàgài shí fēnzhōng",
        targetTranslation = "Jalan kaki dari sini ke sana kira-kira sepuluh menit.",
        dialogueSpeakerText = "明早要赶飞机我得早起",
        dialogueSpeakerPinyin = "Míngzǎo yàogǎn fēijī wǒděi zǎoqǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走过去:zǒuguòqù", "十:shí", "大概:dàgài", "从这里:Cóngzhèlǐ", "分钟:fēnzhōng"),
        correctAnswer = "从这里,走过去,大概,十,分钟",
        audioToSpeak = "从这里走过去大概十分钟。"
    ),
    Exercise(
        id = "u54_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明早要赶飞机我得早起",
        targetPinyin = "Míngzǎo yàogǎn fēijī wǒděi zǎoqǐ",
        targetTranslation = "Besok pagi harus mengejar pesawat, saya mesti bangun pagi.",
        sentenceWithBlank = "____ 要赶 飞机 我得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明早:Míngzǎo", "早起:zǎoqǐ", "我得:wǒděi", "飞机:fēijī"),
        correctAnswer = "明早,早起",
        audioToSpeak = "明早要赶飞机我得早起。"
    ),
    Exercise(
        id = "u54_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "从这里走过去大概十分钟",
        targetPinyin = "Cóngzhèlǐ zǒuguòqù dàgài shí fēnzhōng",
        targetTranslation = "Jalan kaki dari sini ke sana kira-kira sepuluh menit.",
        sentenceWithBlank = "____ 走过去 大概 十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("从这里:Cóngzhèlǐ", "分钟:fēnzhōng", "走过去:zǒuguòqù", "十:shí"),
        correctAnswer = "从这里,分钟",
        audioToSpeak = "从这里走过去大概十分钟。"
    ),
    Exercise(
        id = "u54_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "děi",
        targetTranslation = "harus / mesti",
        correctAnswer = "harus / mesti",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u54_s2_p1_p1_1", "harus / mesti", "", R.drawable.art_work_clipboard, true),
            PictureOption("u54_s2_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u54_s2_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u54_s2_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u54_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当然",
        targetPinyin = "dāngrán",
        targetTranslation = "tentu saja",
        correctAnswer = "tentu saja",
        audioToSpeak = "当然",
        pictureOptions = listOf(
            PictureOption("u54_s2_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u54_s2_p1_p2_1", "tentu saja", "", R.drawable.art_edu_study, true),
            PictureOption("u54_s2_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u54_s2_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u54_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s2_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u54_s2_p1_q3_pc1_opt4", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s2_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u54_s2_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u54_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s2_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u54_s2_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u54_s2_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u54_s2_p1_q3_pc2_opt3", "seharusnya", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u54_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s2_p1_q3_1", "得", "děi", "harus / mesti"),
            MatchPairItem("u54_s2_p1_q3_2", "当然", "dāngrán", "tentu saja"),
            MatchPairItem("u54_s2_p1_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s2_p1_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harus / mesti",
        sentenceWithBlank = "得 (________)",
        targetHanzi = "得",
        targetPinyin = "děi",
        correctAnswer = "dei",
        keyboardKeys = listOf("d", "e", "i", "a", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得"
    ),
    Exercise(
        id = "u54_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentu saja",
        sentenceWithBlank = "当然 (________)",
        targetHanzi = "当然",
        targetPinyin = "dāngrán",
        correctAnswer = "dangran",
        keyboardKeys = listOf("d", "a", "n", "g", "r", "e", "i", "o", "u", "b", "h", "j"),
        audioToSpeak = "当然"
    ),
    Exercise(
        id = "u54_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明早 要赶 飞机 我得 早起",
        targetPinyin = "Míngzǎo yàogǎn fēijī wǒděi zǎoqǐ",
        targetTranslation = "Besok pagi harus mengejar pesawat, saya mesti bangun pagi.",
        options = listOf(
            "Besok pagi harus mengejar pesawat, saya mesti bangun pagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok pagi harus mengejar pesawat, saya mesti bangun pagi.",
        audioToSpeak = "明早要赶飞机我得早起。"
    ),
    Exercise(
        id = "u54_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从这里 走过去 大概 十 分钟",
        targetPinyin = "Cóngzhèlǐ zǒuguòqù dàgài shí fēnzhōng",
        targetTranslation = "Jalan kaki dari sini ke sana kira-kira sepuluh menit.",
        options = listOf(
            "Jalan kaki dari sini ke sana kira-kira sepuluh menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan kaki dari sini ke sana kira-kira sepuluh menit.",
        audioToSpeak = "从这里走过去大概十分钟。"
    ),
    Exercise(
        id = "u54_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明早 要赶 飞机 我得 早起",
        targetPinyin = "Míngzǎo yàogǎn fēijī wǒděi zǎoqǐ",
        targetTranslation = "Besok pagi harus mengejar pesawat, saya mesti bangun pagi.",
        sentenceWithBlank = "Besok pagi ________ mengejar pesawat, saya mesti bangun pagi.",
        options = listOf("tentu saja", "harus", "sepatutnya", "seharusnya"),
        correctAnswer = "harus",
        audioToSpeak = "明早要赶飞机我得早起。"
    ),
    Exercise(
        id = "u54_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi harus mengejar pesawat, saya mesti bangun pagi.",
        targetHanzi = "明早 要赶 飞机 我得 早起",
        targetPinyin = "Míngzǎo yàogǎn fēijī wǒděi zǎoqǐ",
        wordChips = listOf("早起:zǎoqǐ", "我得:wǒděi", "飞机:fēijī", "明早:Míngzǎo", "要赶:yàogǎn"),
        correctAnswer = "明早,要赶,飞机,我得,早起",
        illustrationRes = 0,
        audioToSpeak = "明早要赶飞机我得早起。"
    ),
    Exercise(
        id = "u54_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jalan kaki dari sini ke sana kira-kira sepuluh menit.",
        targetHanzi = "从这里 走过去 大概 十 分钟",
        targetPinyin = "Cóngzhèlǐ zǒuguòqù dàgài shí fēnzhōng",
        wordChips = listOf("走过去:zǒuguòqù", "十:shí", "大概:dàgài", "从这里:Cóngzhèlǐ", "分钟:fēnzhōng"),
        correctAnswer = "从这里,走过去,大概,十,分钟",
        audioToSpeak = "从这里走过去大概十分钟。"
    )
)

val bab54Stage2Part2Exercises = listOf(
    Exercise(
        id = "u54_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当然",
        targetPinyin = "dāngrán",
        targetTranslation = "tentu saja",
        correctAnswer = "tentu saja",
        audioToSpeak = "当然",
        pictureOptions = listOf(
            PictureOption("u54_s2_p2_p1_1", "tentu saja", "", R.drawable.art_tour_travel, true),
            PictureOption("u54_s2_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u54_s2_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u54_s2_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u54_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大概",
        targetPinyin = "dàgài",
        targetTranslation = "kira-kira",
        correctAnswer = "kira-kira",
        audioToSpeak = "大概",
        pictureOptions = listOf(
            PictureOption("u54_s2_p2_p2_1", "kira-kira", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s2_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u54_s2_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u54_s2_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u54_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s2_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u54_s2_p2_q3_pc1_opt3", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s2_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u54_s2_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u54_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s2_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u54_s2_p2_q3_pc2_opt1", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s2_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u54_s2_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u54_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s2_p2_q3_1", "当然", "dāngrán", "tentu saja"),
            MatchPairItem("u54_s2_p2_q3_2", "大概", "dàgài", "kira-kira"),
            MatchPairItem("u54_s2_p2_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s2_p2_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentu saja",
        sentenceWithBlank = "当然 (________)",
        targetHanzi = "当然",
        targetPinyin = "dāngrán",
        correctAnswer = "dangran",
        keyboardKeys = listOf("d", "a", "n", "g", "r", "e", "i", "o", "u", "b", "h", "j"),
        audioToSpeak = "当然"
    ),
    Exercise(
        id = "u54_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kira-kira",
        sentenceWithBlank = "大概 (________)",
        targetHanzi = "大概",
        targetPinyin = "dàgài",
        correctAnswer = "dagai",
        keyboardKeys = listOf("d", "a", "g", "i", "e", "o", "u", "b", "h", "j", "l", "m"),
        audioToSpeak = "大概"
    ),
    Exercise(
        id = "u54_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这么好的 免费培训 机会我 当然不会 错过马上就 报名",
        targetPinyin = "Zhèmehǎode miǎnfèipéixùn jīhuìwǒ dāngránbúhuì cuòguòmǎshàngjiù bàomíng",
        targetTranslation = "Kesempatan pelatihan gratis sebagus ini tentu saja tidak akan saya lewatkan, langsung daftar.",
        options = listOf(
            "Kesempatan pelatihan gratis sebagus ini tentu saja tidak akan saya lewatkan, langsung daftar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kesempatan pelatihan gratis sebagus ini tentu saja tidak akan saya lewatkan, langsung daftar.",
        audioToSpeak = "这么好的免费培训机会我当然不会错过马上就报名。"
    ),
    Exercise(
        id = "u54_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路上有点 堵车我们 大概 要晚十 分钟才能 到达餐厅",
        targetPinyin = "Lùshàngyǒudiǎn dǔchēwǒmen dàgài yàowǎnshí fēnzhōngcáinéng dàodácāntīng",
        targetTranslation = "Di jalan agak macet, kami kira-kira akan terlambat sepuluh menit tiba di restoran.",
        options = listOf(
            "Di jalan agak macet, kami kira-kira akan terlambat sepuluh menit tiba di restoran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di jalan agak macet, kami kira-kira akan terlambat sepuluh menit tiba di restoran.",
        audioToSpeak = "路上有点堵车我们大概要晚十分钟才能到达餐厅。"
    ),
    Exercise(
        id = "u54_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这么好的 免费培训 机会我 当然不会 错过马上就 报名",
        targetPinyin = "Zhèmehǎode miǎnfèipéixùn jīhuìwǒ dāngránbúhuì cuòguòmǎshàngjiù bàomíng",
        targetTranslation = "Kesempatan pelatihan gratis sebagus ini tentu saja tidak akan saya lewatkan, langsung daftar.",
        sentenceWithBlank = "Kesempatan pelatihan gratis sebagus ini ________ tidak akan saya lewatkan, langsung daftar.",
        options = listOf("seharusnya", "harus", "tentu saja", "sepatutnya"),
        correctAnswer = "tentu saja",
        audioToSpeak = "这么好的免费培训机会我当然不会错过马上就报名。"
    ),
    Exercise(
        id = "u54_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kesempatan pelatihan gratis sebagus ini tentu saja tidak akan saya lewatkan, langsung daftar.",
        targetHanzi = "这么好的 免费培训 机会我 当然不会 错过马上就 报名",
        targetPinyin = "Zhèmehǎode miǎnfèipéixùn jīhuìwǒ dāngránbúhuì cuòguòmǎshàngjiù bàomíng",
        wordChips = listOf("报名:bàomíng", "错过马上就:cuòguòmǎshàngjiù", "免费培训:miǎnfèipéixùn", "当然不会:dāngránbúhuì", "这么好的:Zhèmehǎode", "机会我:jīhuìwǒ"),
        correctAnswer = "这么好的,免费培训,机会我,当然不会,错过马上就,报名",
        illustrationRes = 0,
        audioToSpeak = "这么好的免费培训机会我当然不会错过马上就报名。"
    ),
    Exercise(
        id = "u54_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di jalan agak macet, kami kira-kira akan terlambat sepuluh menit tiba di restoran.",
        targetHanzi = "路上有点 堵车我们 大概 要晚十 分钟才能 到达餐厅",
        targetPinyin = "Lùshàngyǒudiǎn dǔchēwǒmen dàgài yàowǎnshí fēnzhōngcáinéng dàodácāntīng",
        wordChips = listOf("大概:dàgài", "到达餐厅:dàodácāntīng", "路上有点:Lùshàngyǒudiǎn", "堵车我们:dǔchēwǒmen", "要晚十:yàowǎnshí", "分钟才能:fēnzhōngcáinéng"),
        correctAnswer = "路上有点,堵车我们,大概,要晚十,分钟才能,到达餐厅",
        audioToSpeak = "路上有点堵车我们大概要晚十分钟才能到达餐厅。"
    )
)
