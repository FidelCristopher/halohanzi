package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 275 - Stage 7: Partikel Seru 'La' & Penegas 'Ma'
 * Kosakata: 啦 (la), 嘛 (ma)
 */

val bab275Stage7Part1Exercises = listOf(
    Exercise(
        id = "u275_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "太棒啦我们终于学完全部六级课程啦",
        targetPinyin = "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la",
        targetTranslation = "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!",
        dialogueSpeakerText = "好朋友之间互相帮忙是应该的嘛",
        dialogueSpeakerPinyin = "Hǎopéngyou zhījiān hùxiāng bāngmáng shì yīnggāi de ma",
        dialogueBlankIsFirst = true,
        wordChips = listOf("太棒啦:Tàibàngla", "六级:liùjí", "课程:kèchéng", "我们:wǒmen", "啦:la", "终于:zhōngyú", "学完:xuéwán", "全部:quánbù"),
        correctAnswer = "太棒啦,我们,终于,学完,全部,六级,课程,啦",
        audioToSpeak = "太棒啦我们终于学完全部六级课程啦。"
    ),
    Exercise(
        id = "u275_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "好朋友之间互相帮忙是应该的嘛",
        targetPinyin = "Hǎopéngyou zhījiān hùxiāng bāngmáng shì yīnggāi de ma",
        targetTranslation = "Sesama sahabat saling membantu itu sudah sewajarnya dong.",
        dialogueSpeakerText = "太棒啦我们终于学完全部六级课程啦",
        dialogueSpeakerPinyin = "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "之间:zhījiān", "嘛:ma", "互相:hùxiāng", "帮忙:bāngmáng", "应该:yīnggāi", "好朋友:Hǎopéngyou", "的:de"),
        correctAnswer = "好朋友,之间,互相,帮忙,是,应该,的,嘛",
        audioToSpeak = "好朋友之间互相帮忙是应该的嘛。"
    ),
    Exercise(
        id = "u275_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "太棒啦我们终于学完全部六级课程啦",
        targetPinyin = "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la",
        targetTranslation = "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!",
        sentenceWithBlank = "____ 我们 终于 学完 全部 六级 课程 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("太棒啦:Tàibàngla", "啦:la", "六级:liùjí", "课程:kèchéng"),
        correctAnswer = "太棒啦,啦",
        audioToSpeak = "太棒啦我们终于学完全部六级课程啦。"
    ),
    Exercise(
        id = "u275_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "好朋友之间互相帮忙是应该的嘛",
        targetPinyin = "Hǎopéngyou zhījiān hùxiāng bāngmáng shì yīnggāi de ma",
        targetTranslation = "Sesama sahabat saling membantu itu sudah sewajarnya dong.",
        sentenceWithBlank = "____ 之间 互相 帮忙 是 应该 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("好朋友:Hǎopéngyou", "嘛:ma", "是:shì", "之间:zhījiān"),
        correctAnswer = "好朋友,嘛",
        audioToSpeak = "好朋友之间互相帮忙是应该的嘛。"
    ),
    Exercise(
        id = "u275_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啦",
        targetPinyin = "la",
        targetTranslation = "lah / deh (partikel ceria)",
        correctAnswer = "lah / deh (partikel ceria)",
        audioToSpeak = "啦",
        pictureOptions = listOf(
            PictureOption("u275_s7_p1_p1_1", "lah / deh (partikel ceria)", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u275_s7_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u275_s7_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u275_s7_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u275_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘛",
        targetPinyin = "ma",
        targetTranslation = "dong / kan (partikel penegas)",
        correctAnswer = "dong / kan (partikel penegas)",
        audioToSpeak = "嘛",
        pictureOptions = listOf(
            PictureOption("u275_s7_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u275_s7_p1_p2_1", "dong / kan (partikel penegas)", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u275_s7_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u275_s7_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u275_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s7_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u275_s7_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u275_s7_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u275_s7_p1_q3_pc1_opt3", "menguasai dengan mahir", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u275_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s7_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u275_s7_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u275_s7_p1_q3_pc2_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u275_s7_p1_q3_pc2_opt3", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u275_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s7_p1_q3_1", "啦", "la", "lah / deh (partikel ceria)"),
            MatchPairItem("u275_s7_p1_q3_2", "嘛", "ma", "dong / kan (partikel penegas)"),
            MatchPairItem("u275_s7_p1_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s7_p1_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lah / deh (partikel ceria)",
        sentenceWithBlank = "啦 (________)",
        targetHanzi = "啦",
        targetPinyin = "la",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "啦"
    ),
    Exercise(
        id = "u275_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dong / kan (partikel penegas)",
        sentenceWithBlank = "嘛 (________)",
        targetHanzi = "嘛",
        targetPinyin = "ma",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "嘛"
    ),
    Exercise(
        id = "u275_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太棒啦 我们 终于 学完 全部 六级 课程 啦",
        targetPinyin = "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la",
        targetTranslation = "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!",
        options = listOf(
            "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!",
        audioToSpeak = "太棒啦我们终于学完全部六级课程啦。"
    ),
    Exercise(
        id = "u275_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好朋友 之间 互相 帮忙 是 应该 的 嘛",
        targetPinyin = "Hǎopéngyou zhījiān hùxiāng bāngmáng shì yīnggāi de ma",
        targetTranslation = "Sesama sahabat saling membantu itu sudah sewajarnya dong.",
        options = listOf(
            "Sesama sahabat saling membantu itu sudah sewajarnya dong.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sesama sahabat saling membantu itu sudah sewajarnya dong.",
        audioToSpeak = "好朋友之间互相帮忙是应该的嘛。"
    ),
    Exercise(
        id = "u275_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "太棒啦 我们 终于 学完 全部 六级 课程 啦",
        targetPinyin = "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la",
        targetTranslation = "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!",
        sentenceWithBlank = "Arti dari 「啦」 adalah ________.",
        options = listOf("tingkatan", "lah", "konsisten", "menguasai dengan mahir"),
        correctAnswer = "lah",
        audioToSpeak = "太棒啦我们终于学完全部六级课程啦。"
    ),
    Exercise(
        id = "u275_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!",
        targetHanzi = "太棒啦 我们 终于 学完 全部 六级 课程 啦",
        targetPinyin = "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la",
        wordChips = listOf("太棒啦:Tàibàngla", "六级:liùjí", "课程:kèchéng", "我们:wǒmen", "啦:la", "终于:zhōngyú", "学完:xuéwán", "全部:quánbù"),
        correctAnswer = "太棒啦,我们,终于,学完,全部,六级,课程,啦",
        illustrationRes = 0,
        audioToSpeak = "太棒啦我们终于学完全部六级课程啦。"
    ),
    Exercise(
        id = "u275_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sesama sahabat saling membantu itu sudah sewajarnya dong.",
        targetHanzi = "好朋友 之间 互相 帮忙 是 应该 的 嘛",
        targetPinyin = "Hǎopéngyou zhījiān hùxiāng bāngmáng shì yīnggāi de ma",
        wordChips = listOf("是:shì", "之间:zhījiān", "嘛:ma", "互相:hùxiāng", "帮忙:bāngmáng", "应该:yīnggāi", "好朋友:Hǎopéngyou", "的:de"),
        correctAnswer = "好朋友,之间,互相,帮忙,是,应该,的,嘛",
        audioToSpeak = "好朋友之间互相帮忙是应该的嘛。"
    )
)

val bab275Stage7Part2Exercises = listOf(
    Exercise(
        id = "u275_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啦",
        targetPinyin = "la",
        targetTranslation = "lah / deh (partikel ceria)",
        correctAnswer = "lah / deh (partikel ceria)",
        audioToSpeak = "啦",
        pictureOptions = listOf(
            PictureOption("u275_s7_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u275_s7_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u275_s7_p2_p1_1", "lah / deh (partikel ceria)", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u275_s7_p2_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u275_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘛",
        targetPinyin = "ma",
        targetTranslation = "dong / kan (partikel penegas)",
        correctAnswer = "dong / kan (partikel penegas)",
        audioToSpeak = "嘛",
        pictureOptions = listOf(
            PictureOption("u275_s7_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u275_s7_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u275_s7_p2_p2_1", "dong / kan (partikel penegas)", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u275_s7_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u275_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s7_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u275_s7_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u275_s7_p2_q3_pc1_opt4", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s7_p2_q3_pc1_opt3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u275_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s7_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u275_s7_p2_q3_pc2_opt3", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s7_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u275_s7_p2_q3_pc2_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u275_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s7_p2_q3_1", "啦", "la", "lah / deh (partikel ceria)"),
            MatchPairItem("u275_s7_p2_q3_2", "嘛", "ma", "dong / kan (partikel penegas)"),
            MatchPairItem("u275_s7_p2_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s7_p2_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lah / deh (partikel ceria)",
        sentenceWithBlank = "啦 (________)",
        targetHanzi = "啦",
        targetPinyin = "la",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "啦"
    ),
    Exercise(
        id = "u275_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dong / kan (partikel penegas)",
        sentenceWithBlank = "嘛 (________)",
        targetHanzi = "嘛",
        targetPinyin = "ma",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "嘛"
    ),
    Exercise(
        id = "u275_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别客气 嘛 下次 来 我家 一定 多玩 会儿",
        targetPinyin = "Biékèqi ma xiàcì lái wǒjiā yídìng duōwán huìr",
        targetTranslation = "Jangan sungkan dong, lain kali main ke rumahku lebih lama ya.",
        options = listOf(
            "Jangan sungkan dong, lain kali main ke rumahku lebih lama ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan sungkan dong, lain kali main ke rumahku lebih lama ya.",
        audioToSpeak = "别客气嘛下次来我家一定多玩会儿。"
    ),
    Exercise(
        id = "u275_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 啦 祝 我们的 新 旅程 一路 顺风",
        targetPinyin = "Chūfā la zhù wǒmende xīn lǚchéng yílù shùnfēng",
        targetTranslation = "Ayo berangkat, semoga perjalanan baru kita lancar jaya!",
        options = listOf(
            "Ayo berangkat, semoga perjalanan baru kita lancar jaya!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayo berangkat, semoga perjalanan baru kita lancar jaya!",
        audioToSpeak = "出发啦祝我们的新旅程一路顺风。"
    ),
    Exercise(
        id = "u275_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "别客气 嘛 下次 来 我家 一定 多玩 会儿",
        targetPinyin = "Biékèqi ma xiàcì lái wǒjiā yídìng duōwán huìr",
        targetTranslation = "Jangan sungkan dong, lain kali main ke rumahku lebih lama ya.",
        sentenceWithBlank = "Arti dari 「啦」 adalah ________.",
        options = listOf("konsisten", "lah", "tingkatan", "menguasai dengan mahir"),
        correctAnswer = "lah",
        audioToSpeak = "别客气嘛下次来我家一定多玩会儿。"
    ),
    Exercise(
        id = "u275_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan sungkan dong, lain kali main ke rumahku lebih lama ya.",
        targetHanzi = "别客气 嘛 下次 来 我家 一定 多玩 会儿",
        targetPinyin = "Biékèqi ma xiàcì lái wǒjiā yídìng duōwán huìr",
        wordChips = listOf("一定:yídìng", "会儿:huìr", "别客气:Biékèqi", "嘛:ma", "来:lái", "多玩:duōwán", "下次:xiàcì", "我家:wǒjiā"),
        correctAnswer = "别客气,嘛,下次,来,我家,一定,多玩,会儿",
        illustrationRes = 0,
        audioToSpeak = "别客气嘛下次来我家一定多玩会儿。"
    ),
    Exercise(
        id = "u275_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayo berangkat, semoga perjalanan baru kita lancar jaya!",
        targetHanzi = "出发 啦 祝 我们的 新 旅程 一路 顺风",
        targetPinyin = "Chūfā la zhù wǒmende xīn lǚchéng yílù shùnfēng",
        wordChips = listOf("新:xīn", "顺风:shùnfēng", "我们的:wǒmende", "啦:la", "出发:Chūfā", "祝:zhù", "旅程:lǚchéng", "一路:yílù"),
        correctAnswer = "出发,啦,祝,我们的,新,旅程,一路,顺风",
        audioToSpeak = "出发啦祝我们的新旅程一路顺风。"
    )
)
