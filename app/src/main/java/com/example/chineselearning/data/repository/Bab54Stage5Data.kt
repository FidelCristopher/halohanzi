package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 54 - Stage 5: Bagaimana Caranya, Bagaimana & Demi
 * Kosakata: 怎么办 (zěnmebàn), 怎样 (zěnyàng), 为 (wèi)
 */

val bab54Stage5Part1Exercises = listOf(
    Exercise(
        id = "u54_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "万一错过末班车怎么办",
        targetPinyin = "Wànyī cuòguò mòbānchē zěnmebàn",
        targetTranslation = "Seandainya ketinggalan kereta terakhir bagaimana?",
        dialogueSpeakerText = "大家齐声为选手鼓掌加油",
        dialogueSpeakerPinyin = "Dàjiā qíshēngwèi xuǎnshǒu gǔzhǎng jiāyóu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("怎么办:zěnmebàn", "万一:Wànyī", "末班车:mòbānchē", "错过:cuòguò"),
        correctAnswer = "万一,错过,末班车,怎么办",
        audioToSpeak = "万一错过末班车怎么办。"
    ),
    Exercise(
        id = "u54_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家齐声为选手鼓掌加油",
        targetPinyin = "Dàjiā qíshēngwèi xuǎnshǒu gǔzhǎng jiāyóu",
        targetTranslation = "Semua orang serempak bertepuk tangan menyemangati peserta.",
        dialogueSpeakerText = "万一错过末班车怎么办",
        dialogueSpeakerPinyin = "Wànyī cuòguò mòbānchē zěnmebàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("加油:jiāyóu", "鼓掌:gǔzhǎng", "齐声为:qíshēngwèi", "大家:Dàjiā", "选手:xuǎnshǒu"),
        correctAnswer = "大家,齐声为,选手,鼓掌,加油",
        audioToSpeak = "大家齐声为选手鼓掌加油。"
    ),
    Exercise(
        id = "u54_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "万一错过末班车怎么办",
        targetPinyin = "Wànyī cuòguò mòbānchē zěnmebàn",
        targetTranslation = "Seandainya ketinggalan kereta terakhir bagaimana?",
        sentenceWithBlank = "____ 错过 末班车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("万一:Wànyī", "怎么办:zěnmebàn", "末班车:mòbānchē", "错过:cuòguò"),
        correctAnswer = "万一,怎么办",
        audioToSpeak = "万一错过末班车怎么办。"
    ),
    Exercise(
        id = "u54_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家齐声为选手鼓掌加油",
        targetPinyin = "Dàjiā qíshēngwèi xuǎnshǒu gǔzhǎng jiāyóu",
        targetTranslation = "Semua orang serempak bertepuk tangan menyemangati peserta.",
        sentenceWithBlank = "____ 齐声为 选手 鼓掌 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "加油:jiāyóu", "鼓掌:gǔzhǎng", "齐声为:qíshēngwèi"),
        correctAnswer = "大家,加油",
        audioToSpeak = "大家齐声为选手鼓掌加油。"
    ),
    Exercise(
        id = "u54_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎么办",
        targetPinyin = "zěnmebàn",
        targetTranslation = "bagaimana caranya",
        correctAnswer = "bagaimana caranya",
        audioToSpeak = "怎么办",
        pictureOptions = listOf(
            PictureOption("u54_s5_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u54_s5_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u54_s5_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u54_s5_p1_p1_1", "bagaimana caranya", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u54_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎样",
        targetPinyin = "zěnyàng",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎样",
        pictureOptions = listOf(
            PictureOption("u54_s5_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u54_s5_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u54_s5_p1_p2_1", "bagaimana", "", R.drawable.art_log_question, true),
            PictureOption("u54_s5_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u54_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s5_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u54_s5_p1_q3_pc1_opt4", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s5_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u54_s5_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u54_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s5_p1_q3_pc2_opt4", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s5_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u54_s5_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u54_s5_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u54_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s5_p1_q3_1", "怎么办", "zěnmebàn", "bagaimana caranya"),
            MatchPairItem("u54_s5_p1_q3_2", "怎样", "zěnyàng", "bagaimana"),
            MatchPairItem("u54_s5_p1_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s5_p1_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana caranya",
        sentenceWithBlank = "怎么办 (________)",
        targetHanzi = "怎么办",
        targetPinyin = "zěnmebàn",
        correctAnswer = "zenmeban",
        keyboardKeys = listOf("z", "e", "n", "m", "b", "a", "i", "o", "u", "d", "g", "h"),
        audioToSpeak = "怎么办"
    ),
    Exercise(
        id = "u54_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana",
        sentenceWithBlank = "怎样 (________)",
        targetHanzi = "怎样",
        targetPinyin = "zěnyàng",
        correctAnswer = "zenyang",
        keyboardKeys = listOf("z", "e", "n", "y", "a", "g", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "怎样"
    ),
    Exercise(
        id = "u54_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "万一 错过 末班车 怎么办",
        targetPinyin = "Wànyī cuòguò mòbānchē zěnmebàn",
        targetTranslation = "Seandainya ketinggalan kereta terakhir bagaimana?",
        options = listOf(
            "Seandainya ketinggalan kereta terakhir bagaimana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Seandainya ketinggalan kereta terakhir bagaimana?",
        audioToSpeak = "万一错过末班车怎么办。"
    ),
    Exercise(
        id = "u54_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 齐声为 选手 鼓掌 加油",
        targetPinyin = "Dàjiā qíshēngwèi xuǎnshǒu gǔzhǎng jiāyóu",
        targetTranslation = "Semua orang serempak bertepuk tangan menyemangati peserta.",
        options = listOf(
            "Semua orang serempak bertepuk tangan menyemangati peserta.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang serempak bertepuk tangan menyemangati peserta.",
        audioToSpeak = "大家齐声为选手鼓掌加油。"
    ),
    Exercise(
        id = "u54_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "万一 错过 末班车 怎么办",
        targetPinyin = "Wànyī cuòguò mòbānchē zěnmebàn",
        targetTranslation = "Seandainya ketinggalan kereta terakhir bagaimana?",
        sentenceWithBlank = "Arti dari 「怎么办」 adalah ________.",
        options = listOf("harus", "bagaimana caranya", "sepatutnya", "seharusnya"),
        correctAnswer = "bagaimana caranya",
        audioToSpeak = "万一错过末班车怎么办。"
    ),
    Exercise(
        id = "u54_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seandainya ketinggalan kereta terakhir bagaimana?",
        targetHanzi = "万一 错过 末班车 怎么办",
        targetPinyin = "Wànyī cuòguò mòbānchē zěnmebàn",
        wordChips = listOf("怎么办:zěnmebàn", "万一:Wànyī", "末班车:mòbānchē", "错过:cuòguò"),
        correctAnswer = "万一,错过,末班车,怎么办",
        illustrationRes = 0,
        audioToSpeak = "万一错过末班车怎么办。"
    ),
    Exercise(
        id = "u54_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua orang serempak bertepuk tangan menyemangati peserta.",
        targetHanzi = "大家 齐声为 选手 鼓掌 加油",
        targetPinyin = "Dàjiā qíshēngwèi xuǎnshǒu gǔzhǎng jiāyóu",
        wordChips = listOf("加油:jiāyóu", "鼓掌:gǔzhǎng", "齐声为:qíshēngwèi", "大家:Dàjiā", "选手:xuǎnshǒu"),
        correctAnswer = "大家,齐声为,选手,鼓掌,加油",
        audioToSpeak = "大家齐声为选手鼓掌加油。"
    )
)

val bab54Stage5Part2Exercises = listOf(
    Exercise(
        id = "u54_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎样",
        targetPinyin = "zěnyàng",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎样",
        pictureOptions = listOf(
            PictureOption("u54_s5_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u54_s5_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u54_s5_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u54_s5_p2_p1_1", "bagaimana", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u54_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为",
        targetPinyin = "wèi",
        targetTranslation = "demi / untuk",
        correctAnswer = "demi / untuk",
        audioToSpeak = "为",
        pictureOptions = listOf(
            PictureOption("u54_s5_p2_p2_1", "demi / untuk", "", R.drawable.art_food_noodles, true),
            PictureOption("u54_s5_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u54_s5_p2_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u54_s5_p2_p2_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u54_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s5_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u54_s5_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u54_s5_p2_q3_pc1_opt2", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s5_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u54_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s5_p2_q3_pc2_opt4", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s5_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u54_s5_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u54_s5_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u54_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s5_p2_q3_1", "怎样", "zěnyàng", "bagaimana"),
            MatchPairItem("u54_s5_p2_q3_2", "为", "wèi", "demi / untuk"),
            MatchPairItem("u54_s5_p2_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s5_p2_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana",
        sentenceWithBlank = "怎样 (________)",
        targetHanzi = "怎样",
        targetPinyin = "zěnyàng",
        correctAnswer = "zenyang",
        keyboardKeys = listOf("z", "e", "n", "y", "a", "g", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "怎样"
    ),
    Exercise(
        id = "u54_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demi / untuk",
        sentenceWithBlank = "为 (________)",
        targetHanzi = "为",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "为"
    ),
    Exercise(
        id = "u54_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问怎样 才能在 短期内更 高效地 记住这些 汉字呢",
        targetPinyin = "Qǐngwènzěnyàng cáinéngzài duǎnqīnèigèng gāoxiàode jìzhùzhèxiē Hànzìne",
        targetTranslation = "Permisi, bagaimana caranya agar lebih efektif menghafal aksara Hanzi ini?",
        options = listOf(
            "Permisi, bagaimana caranya agar lebih efektif menghafal aksara Hanzi ini?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, bagaimana caranya agar lebih efektif menghafal aksara Hanzi ini?",
        audioToSpeak = "请问怎样才能在短期内更高效地记住这些汉字呢。"
    ),
    Exercise(
        id = "u54_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到突发 情况 先别慌 冷静想想 接下来该 怎么办",
        targetPinyin = "Yùdàotūfā qíngkuàng xiānbiéhuāng lěngjìngxiǎngxiang jiēxiàláigāi zěnmebàn",
        targetTranslation = "Menghadapi situasi mendadak jangan panik dulu, pikirkan tenang langkah selanjutnya.",
        options = listOf(
            "Menghadapi situasi mendadak jangan panik dulu, pikirkan tenang langkah selanjutnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menghadapi situasi mendadak jangan panik dulu, pikirkan tenang langkah selanjutnya.",
        audioToSpeak = "遇到突发情况先别慌冷静想想接下来该怎么办。"
    ),
    Exercise(
        id = "u54_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问怎样 才能在 短期内更 高效地 记住这些 汉字呢",
        targetPinyin = "Qǐngwènzěnyàng cáinéngzài duǎnqīnèigèng gāoxiàode jìzhùzhèxiē Hànzìne",
        targetTranslation = "Permisi, bagaimana caranya agar lebih efektif menghafal aksara Hanzi ini?",
        sentenceWithBlank = "Permisi, ________ caranya agar lebih efektif menghafal aksara Hanzi ini?",
        options = listOf("sepatutnya", "bagaimana", "seharusnya", "harus"),
        correctAnswer = "bagaimana",
        audioToSpeak = "请问怎样才能在短期内更高效地记住这些汉字呢。"
    ),
    Exercise(
        id = "u54_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, bagaimana caranya agar lebih efektif menghafal aksara Hanzi ini?",
        targetHanzi = "请问怎样 才能在 短期内更 高效地 记住这些 汉字呢",
        targetPinyin = "Qǐngwènzěnyàng cáinéngzài duǎnqīnèigèng gāoxiàode jìzhùzhèxiē Hànzìne",
        wordChips = listOf("短期内更:duǎnqīnèigèng", "高效地:gāoxiàode", "才能在:cáinéngzài", "请问怎样:Qǐngwènzěnyàng", "记住这些:jìzhùzhèxiē", "汉字呢:Hànzìne"),
        correctAnswer = "请问怎样,才能在,短期内更,高效地,记住这些,汉字呢",
        illustrationRes = 0,
        audioToSpeak = "请问怎样才能在短期内更高效地记住这些汉字呢。"
    ),
    Exercise(
        id = "u54_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menghadapi situasi mendadak jangan panik dulu, pikirkan tenang langkah selanjutnya.",
        targetHanzi = "遇到突发 情况 先别慌 冷静想想 接下来该 怎么办",
        targetPinyin = "Yùdàotūfā qíngkuàng xiānbiéhuāng lěngjìngxiǎngxiang jiēxiàláigāi zěnmebàn",
        wordChips = listOf("遇到突发:Yùdàotūfā", "怎么办:zěnmebàn", "冷静想想:lěngjìngxiǎngxiang", "接下来该:jiēxiàláigāi", "先别慌:xiānbiéhuāng", "情况:qíngkuàng"),
        correctAnswer = "遇到突发,情况,先别慌,冷静想想,接下来该,怎么办",
        audioToSpeak = "遇到突发情况先别慌冷静想想接下来该怎么办。"
    )
)
