package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 271 - Stage 6: Kepopuleran, Runcing & Mendukung
 * Kosakata: 热度 (rèdù), 尖 (jiān), 支 (zhī)
 */

val bab271Stage6Part1Exercises = listOf(
    Exercise(
        id = "u271_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部优质纪录片上映后热度一直很高",
        targetPinyin = "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo",
        targetTranslation = "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.",
        dialogueSpeakerText = "这支铅笔的笔尖断了需要削一下",
        dialogueSpeakerPinyin = "Zhèzhī qiānbǐ de bǐ jiān duànle xūyào xiāoyíxià",
        dialogueBlankIsFirst = true,
        wordChips = listOf("纪录片:jìlùpiàn", "优质:yōuzhì", "热度:rèdù", "一直:yìzhí", "很高:hěngāo", "上映:shàngyìng", "这部:Zhèbù", "后:hòu"),
        correctAnswer = "这部,优质,纪录片,上映,后,热度,一直,很高",
        audioToSpeak = "这部优质纪录片上映后热度一直很高。"
    ),
    Exercise(
        id = "u271_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这支铅笔的笔尖断了需要削一下",
        targetPinyin = "Zhèzhī qiānbǐ de bǐ jiān duànle xūyào xiāoyíxià",
        targetTranslation = "Ujung runcing pensil ini patah, perlu diraut sebentar.",
        dialogueSpeakerText = "这部优质纪录片上映后热度一直很高",
        dialogueSpeakerPinyin = "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("铅笔:qiānbǐ", "尖:jiān", "需要:xūyào", "笔:bǐ", "这支:Zhèzhī", "断了:duànle", "的:de", "削一下:xiāoyíxià"),
        correctAnswer = "这支,铅笔,的,笔,尖,断了,需要,削一下",
        audioToSpeak = "这支铅笔的笔尖断了需要削一下。"
    ),
    Exercise(
        id = "u271_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部优质纪录片上映后热度一直很高",
        targetPinyin = "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo",
        targetTranslation = "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.",
        sentenceWithBlank = "____ 优质 纪录片 上映 后 热度 一直 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "很高:hěngāo", "纪录片:jìlùpiàn", "优质:yōuzhì"),
        correctAnswer = "这部,很高",
        audioToSpeak = "这部优质纪录片上映后热度一直很高。"
    ),
    Exercise(
        id = "u271_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这支铅笔的笔尖断了需要削一下",
        targetPinyin = "Zhèzhī qiānbǐ de bǐ jiān duànle xūyào xiāoyíxià",
        targetTranslation = "Ujung runcing pensil ini patah, perlu diraut sebentar.",
        sentenceWithBlank = "____ 铅笔 的 笔 尖 断了 需要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这支:Zhèzhī", "削一下:xiāoyíxià", "铅笔:qiānbǐ", "尖:jiān"),
        correctAnswer = "这支,削一下",
        audioToSpeak = "这支铅笔的笔尖断了需要削一下。"
    ),
    Exercise(
        id = "u271_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热度",
        targetPinyin = "rèdù",
        targetTranslation = "tingkat kepopuleran / panas",
        correctAnswer = "tingkat kepopuleran / panas",
        audioToSpeak = "热度",
        pictureOptions = listOf(
            PictureOption("u271_s6_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u271_s6_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u271_s6_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u271_s6_p1_p1_1", "tingkat kepopuleran / panas", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u271_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尖",
        targetPinyin = "jiān",
        targetTranslation = "runcing / tajam",
        correctAnswer = "runcing / tajam",
        audioToSpeak = "尖",
        pictureOptions = listOf(
            PictureOption("u271_s6_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u271_s6_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u271_s6_p1_p2_1", "runcing / tajam", "", R.drawable.art_time_clock, true),
            PictureOption("u271_s6_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u271_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s6_p1_q3_pc1_opt2", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s6_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u271_s6_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u271_s6_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u271_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s6_p1_q3_pc2_opt1", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s6_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u271_s6_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u271_s6_p1_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u271_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s6_p1_q3_1", "热度", "rèdù", "tingkat kepopuleran / panas"),
            MatchPairItem("u271_s6_p1_q3_2", "尖", "jiān", "runcing / tajam"),
            MatchPairItem("u271_s6_p1_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s6_p1_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kepopuleran / panas",
        sentenceWithBlank = "热度 (________)",
        targetHanzi = "热度",
        targetPinyin = "rèdù",
        correctAnswer = "redu",
        keyboardKeys = listOf("r", "e", "d", "u", "a", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "热度"
    ),
    Exercise(
        id = "u271_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "runcing / tajam",
        sentenceWithBlank = "尖 (________)",
        targetHanzi = "尖",
        targetPinyin = "jiān",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "尖"
    ),
    Exercise(
        id = "u271_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 优质 纪录片 上映 后 热度 一直 很高",
        targetPinyin = "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo",
        targetTranslation = "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.",
        options = listOf(
            "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.",
        audioToSpeak = "这部优质纪录片上映后热度一直很高。"
    ),
    Exercise(
        id = "u271_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这支 铅笔 的 笔 尖 断了 需要 削一下",
        targetPinyin = "Zhèzhī qiānbǐ de bǐ jiān duànle xūyào xiāoyíxià",
        targetTranslation = "Ujung runcing pensil ini patah, perlu diraut sebentar.",
        options = listOf(
            "Ujung runcing pensil ini patah, perlu diraut sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ujung runcing pensil ini patah, perlu diraut sebentar.",
        audioToSpeak = "这支铅笔的笔尖断了需要削一下。"
    ),
    Exercise(
        id = "u271_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这部 优质 纪录片 上映 后 热度 一直 很高",
        targetPinyin = "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo",
        targetTranslation = "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.",
        sentenceWithBlank = "Arti dari 「热度」 adalah ________.",
        options = listOf("unsur penting", "poin utama", "tingkat kepopuleran", "menimbang"),
        correctAnswer = "tingkat kepopuleran",
        audioToSpeak = "这部优质纪录片上映后热度一直很高。"
    ),
    Exercise(
        id = "u271_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.",
        targetHanzi = "这部 优质 纪录片 上映 后 热度 一直 很高",
        targetPinyin = "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo",
        wordChips = listOf("纪录片:jìlùpiàn", "优质:yōuzhì", "热度:rèdù", "一直:yìzhí", "很高:hěngāo", "上映:shàngyìng", "这部:Zhèbù", "后:hòu"),
        correctAnswer = "这部,优质,纪录片,上映,后,热度,一直,很高",
        illustrationRes = 0,
        audioToSpeak = "这部优质纪录片上映后热度一直很高。"
    ),
    Exercise(
        id = "u271_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ujung runcing pensil ini patah, perlu diraut sebentar.",
        targetHanzi = "这支 铅笔 的 笔 尖 断了 需要 削一下",
        targetPinyin = "Zhèzhī qiānbǐ de bǐ jiān duànle xūyào xiāoyíxià",
        wordChips = listOf("铅笔:qiānbǐ", "尖:jiān", "需要:xūyào", "笔:bǐ", "这支:Zhèzhī", "断了:duànle", "的:de", "削一下:xiāoyíxià"),
        correctAnswer = "这支,铅笔,的,笔,尖,断了,需要,削一下",
        audioToSpeak = "这支铅笔的笔尖断了需要削一下。"
    )
)

val bab271Stage6Part2Exercises = listOf(
    Exercise(
        id = "u271_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尖",
        targetPinyin = "jiān",
        targetTranslation = "runcing / tajam",
        correctAnswer = "runcing / tajam",
        audioToSpeak = "尖",
        pictureOptions = listOf(
            PictureOption("u271_s6_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u271_s6_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u271_s6_p2_p1_1", "runcing / tajam", "", R.drawable.art_time_clock, true),
            PictureOption("u271_s6_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u271_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支",
        targetPinyin = "zhī",
        targetTranslation = "menopang / mendukung",
        correctAnswer = "menopang / mendukung",
        audioToSpeak = "支",
        pictureOptions = listOf(
            PictureOption("u271_s6_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u271_s6_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u271_s6_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u271_s6_p2_p2_1", "menopang / mendukung", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u271_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s6_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u271_s6_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u271_s6_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u271_s6_p2_q3_pc1_opt3", "poin utama", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u271_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s6_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u271_s6_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u271_s6_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u271_s6_p2_q3_pc2_opt1", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u271_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s6_p2_q3_1", "尖", "jiān", "runcing / tajam"),
            MatchPairItem("u271_s6_p2_q3_2", "支", "zhī", "menopang / mendukung"),
            MatchPairItem("u271_s6_p2_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s6_p2_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "runcing / tajam",
        sentenceWithBlank = "尖 (________)",
        targetHanzi = "尖",
        targetPinyin = "jiān",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "尖"
    ),
    Exercise(
        id = "u271_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menopang / mendukung",
        sentenceWithBlank = "支 (________)",
        targetHanzi = "支",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "支"
    ),
    Exercise(
        id = "u271_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们在 公园 草坪 上支 起了 一顶 帐篷",
        targetPinyin = "Zhōumò wǒmenzài gōngyuán cǎopíng shàngzhī qǐle yìdǐng zhàngpeng",
        targetTranslation = "Akhir pekan kami mendirikan sebuah tenda di rumput taman.",
        options = listOf(
            "Akhir pekan kami mendirikan sebuah tenda di rumput taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kami mendirikan sebuah tenda di rumput taman.",
        audioToSpeak = "周末我们在公园草坪上支起了一顶帐篷。"
    ),
    Exercise(
        id = "u271_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家对 绿色 出行 的 讨论 热度 持续 升温",
        targetPinyin = "Dàjiāduì lǜsè chūxíng de tǎolùn rèdù chíxù shēngwēn",
        targetTranslation = "Antusiasme diskusi tentang transportasi hijau terus meningkat.",
        options = listOf(
            "Antusiasme diskusi tentang transportasi hijau terus meningkat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Antusiasme diskusi tentang transportasi hijau terus meningkat.",
        audioToSpeak = "大家对绿色出行的讨论热度持续升温。"
    ),
    Exercise(
        id = "u271_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我们在 公园 草坪 上支 起了 一顶 帐篷",
        targetPinyin = "Zhōumò wǒmenzài gōngyuán cǎopíng shàngzhī qǐle yìdǐng zhàngpeng",
        targetTranslation = "Akhir pekan kami mendirikan sebuah tenda di rumput taman.",
        sentenceWithBlank = "Arti dari 「尖」 adalah ________.",
        options = listOf("runcing", "poin utama", "menimbang", "unsur penting"),
        correctAnswer = "runcing",
        audioToSpeak = "周末我们在公园草坪上支起了一顶帐篷。"
    ),
    Exercise(
        id = "u271_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kami mendirikan sebuah tenda di rumput taman.",
        targetHanzi = "周末 我们在 公园 草坪 上支 起了 一顶 帐篷",
        targetPinyin = "Zhōumò wǒmenzài gōngyuán cǎopíng shàngzhī qǐle yìdǐng zhàngpeng",
        wordChips = listOf("起了:qǐle", "周末:Zhōumò", "一顶:yìdǐng", "我们在:wǒmenzài", "上支:shàngzhī", "草坪:cǎopíng", "帐篷:zhàngpeng", "公园:gōngyuán"),
        correctAnswer = "周末,我们在,公园,草坪,上支,起了,一顶,帐篷",
        illustrationRes = 0,
        audioToSpeak = "周末我们在公园草坪上支起了一顶帐篷。"
    ),
    Exercise(
        id = "u271_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Antusiasme diskusi tentang transportasi hijau terus meningkat.",
        targetHanzi = "大家对 绿色 出行 的 讨论 热度 持续 升温",
        targetPinyin = "Dàjiāduì lǜsè chūxíng de tǎolùn rèdù chíxù shēngwēn",
        wordChips = listOf("大家对:Dàjiāduì", "升温:shēngwēn", "热度:rèdù", "讨论:tǎolùn", "绿色:lǜsè", "持续:chíxù", "的:de", "出行:chūxíng"),
        correctAnswer = "大家对,绿色,出行,的,讨论,热度,持续,升温",
        audioToSpeak = "大家对绿色出行的讨论热度持续升温。"
    )
)
