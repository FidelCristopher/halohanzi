package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 2: Bagaimana & Panas
 * Kosakata: 怎么样 (zěnmeyàng), 热 (rè)
 */

val bab13Stage2Part1Exercises = listOf(
    Exercise(
        id = "u13_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天天气怎么样",
        targetPinyin = "Míngtiān tiānqì zěnmeyàng",
        targetTranslation = "Besok cuacanya bagaimana?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("明天:Míngtiān", "怎么样:zěnmeyàng", "天气:tiānqì"),
        correctAnswer = "明天,天气,怎么样",
        audioToSpeak = "明天天气怎么样。"
    ),
    Exercise(
        id = "u13_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天中午真热",
        targetPinyin = "Jīntiān zhōngwǔ zhēn rè",
        targetTranslation = "Siang hari ini panas sekali.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "热:rè", "中午:zhōngwǔ", "今天:Jīntiān"),
        correctAnswer = "今天,中午,真,热",
        audioToSpeak = "今天中午真热。"
    ),
    Exercise(
        id = "u13_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天天气怎么样",
        targetPinyin = "Míngtiān tiānqì zěnmeyàng",
        targetTranslation = "Besok cuacanya bagaimana?",
        sentenceWithBlank = "____ 天气 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "怎么样:zěnmeyàng", "天气:tiānqì", "真:zhēn"),
        correctAnswer = "明天,怎么样",
        audioToSpeak = "明天天气怎么样。"
    ),
    Exercise(
        id = "u13_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天中午真热",
        targetPinyin = "Jīntiān zhōngwǔ zhēn rè",
        targetTranslation = "Siang hari ini panas sekali.",
        sentenceWithBlank = "____ 中午 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "热:rè", "真:zhēn", "中午:zhōngwǔ"),
        correctAnswer = "今天,热",
        audioToSpeak = "今天中午真热。"
    ),
    Exercise(
        id = "u13_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎么样",
        targetPinyin = "zěnmeyàng",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎么样",
        pictureOptions = listOf(
            PictureOption("u13_s2_p1_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u13_s2_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u13_s2_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u13_s2_p1_p1_1", "bagaimana", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u13_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热",
        targetPinyin = "rè",
        targetTranslation = "panas",
        correctAnswer = "panas",
        audioToSpeak = "热",
        pictureOptions = listOf(
            PictureOption("u13_s2_p1_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u13_s2_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u13_s2_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u13_s2_p1_p2_1", "panas", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u13_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s2_p1_q3_pc1_opt3", "cuaca", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u13_s2_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u13_s2_p1_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u13_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s2_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u13_s2_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u13_s2_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u13_s2_p1_q3_pc2_opt4", "hari / langit", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u13_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s2_p1_q3_1", "怎么样", "zěnmeyàng", "bagaimana"),
            MatchPairItem("u13_s2_p1_q3_2", "热", "rè", "panas"),
            MatchPairItem("u13_s2_p1_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s2_p1_q3_4", "天", "tiān", "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana",
        sentenceWithBlank = "怎么样 (________)",
        targetHanzi = "怎么样",
        targetPinyin = "zěnmeyàng",
        correctAnswer = "zenmeyang",
        keyboardKeys = listOf("z", "e", "n", "m", "y", "a", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "怎么样"
    ),
    Exercise(
        id = "u13_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panas",
        sentenceWithBlank = "热 (________)",
        targetHanzi = "热",
        targetPinyin = "rè",
        correctAnswer = "re",
        keyboardKeys = listOf("r", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "热"
    ),
    Exercise(
        id = "u13_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 天气 怎么样",
        targetPinyin = "Míngtiān tiānqì zěnmeyàng",
        targetTranslation = "Besok cuacanya bagaimana?",
        options = listOf(
            "Besok cuacanya bagaimana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok cuacanya bagaimana?",
        audioToSpeak = "明天天气怎么样。"
    ),
    Exercise(
        id = "u13_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 中午 真 热",
        targetPinyin = "Jīntiān zhōngwǔ zhēn rè",
        targetTranslation = "Siang hari ini panas sekali.",
        options = listOf(
            "Siang hari ini panas sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siang hari ini panas sekali.",
        audioToSpeak = "今天中午真热。"
    ),
    Exercise(
        id = "u13_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 天气 怎么样",
        targetPinyin = "Míngtiān tiānqì zěnmeyàng",
        targetTranslation = "Besok cuacanya bagaimana?",
        sentenceWithBlank = "Besok cuacanya ________?",
        options = listOf("cuaca", "panas", "bagaimana", "hari"),
        correctAnswer = "bagaimana",
        audioToSpeak = "明天天气怎么样。"
    ),
    Exercise(
        id = "u13_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok cuacanya bagaimana?",
        targetHanzi = "明天 天气 怎么样",
        targetPinyin = "Míngtiān tiānqì zěnmeyàng",
        wordChips = listOf("明天:Míngtiān", "怎么样:zěnmeyàng", "天气:tiānqì"),
        correctAnswer = "明天,天气,怎么样",
        illustrationRes = 0,
        audioToSpeak = "明天天气怎么样。"
    ),
    Exercise(
        id = "u13_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Siang hari ini panas sekali.",
        targetHanzi = "今天 中午 真 热",
        targetPinyin = "Jīntiān zhōngwǔ zhēn rè",
        wordChips = listOf("真:zhēn", "热:rè", "中午:zhōngwǔ", "今天:Jīntiān"),
        correctAnswer = "今天,中午,真,热",
        audioToSpeak = "今天中午真热。"
    )
)

val bab13Stage2Part2Exercises = listOf(
    Exercise(
        id = "u13_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎么样",
        targetPinyin = "zěnmeyàng",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎么样",
        pictureOptions = listOf(
            PictureOption("u13_s2_p2_p1_1", "bagaimana", "", R.drawable.art_log_question, true),
            PictureOption("u13_s2_p2_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u13_s2_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u13_s2_p2_p1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u13_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热",
        targetPinyin = "rè",
        targetTranslation = "panas",
        correctAnswer = "panas",
        audioToSpeak = "热",
        pictureOptions = listOf(
            PictureOption("u13_s2_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u13_s2_p2_p2_1", "panas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u13_s2_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u13_s2_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u13_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s2_p2_q3_pc1_opt4", "cuaca", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s2_p2_q3_pc1_opt1", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u13_s2_p2_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u13_s2_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u13_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s2_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u13_s2_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u13_s2_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u13_s2_p2_q3_pc2_opt3", "hari / langit", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u13_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s2_p2_q3_1", "怎么样", "zěnmeyàng", "bagaimana"),
            MatchPairItem("u13_s2_p2_q3_2", "热", "rè", "panas"),
            MatchPairItem("u13_s2_p2_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s2_p2_q3_4", "天", "tiān", "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana",
        sentenceWithBlank = "怎么样 (________)",
        targetHanzi = "怎么样",
        targetPinyin = "zěnmeyàng",
        correctAnswer = "zenmeyang",
        keyboardKeys = listOf("z", "e", "n", "m", "y", "a", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "怎么样"
    ),
    Exercise(
        id = "u13_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panas",
        sentenceWithBlank = "热 (________)",
        targetHanzi = "热",
        targetPinyin = "rè",
        correctAnswer = "re",
        keyboardKeys = listOf("r", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "热"
    ),
    Exercise(
        id = "u13_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雅加达 的天气 怎么样 常年 温暖 吗",
        targetPinyin = "Yǎjiādá detiānqì zěnmeyàng chángnián wēnnuǎn ma",
        targetTranslation = "Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?",
        options = listOf(
            "Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?",
        audioToSpeak = "雅加达的天气怎么样常年温暖吗。"
    ),
    Exercise(
        id = "u13_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 太热 了我 想 喝 冰水",
        targetPinyin = "Xiàtiān tàirè lewǒ xiǎng hē bīngshuǐ",
        targetTranslation = "Musim panas terlalu terik, saya mau minum air dingin.",
        options = listOf(
            "Musim panas terlalu terik, saya mau minum air dingin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim panas terlalu terik, saya mau minum air dingin.",
        audioToSpeak = "夏天太热了我想喝冰水。"
    ),
    Exercise(
        id = "u13_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "雅加达 的天气 怎么样 常年 温暖 吗",
        targetPinyin = "Yǎjiādá detiānqì zěnmeyàng chángnián wēnnuǎn ma",
        targetTranslation = "Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?",
        sentenceWithBlank = "Cuaca di Jakarta ________, apakah hangat sepanjang tahun?",
        options = listOf("bagaimana", "hari", "cuaca", "panas"),
        correctAnswer = "bagaimana",
        audioToSpeak = "雅加达的天气怎么样常年温暖吗。"
    ),
    Exercise(
        id = "u13_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?",
        targetHanzi = "雅加达 的天气 怎么样 常年 温暖 吗",
        targetPinyin = "Yǎjiādá detiānqì zěnmeyàng chángnián wēnnuǎn ma",
        wordChips = listOf("吗:ma", "雅加达:Yǎjiādá", "怎么样:zěnmeyàng", "温暖:wēnnuǎn", "常年:chángnián", "的天气:detiānqì"),
        correctAnswer = "雅加达,的天气,怎么样,常年,温暖,吗",
        illustrationRes = 0,
        audioToSpeak = "雅加达的天气怎么样常年温暖吗。"
    ),
    Exercise(
        id = "u13_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim panas terlalu terik, saya mau minum air dingin.",
        targetHanzi = "夏天 太热 了我 想 喝 冰水",
        targetPinyin = "Xiàtiān tàirè lewǒ xiǎng hē bīngshuǐ",
        wordChips = listOf("了我:lewǒ", "太热:tàirè", "喝:hē", "想:xiǎng", "冰水:bīngshuǐ", "夏天:Xiàtiān"),
        correctAnswer = "夏天,太热,了我,想,喝,冰水",
        audioToSpeak = "夏天太热了我想喝冰水。"
    )
)
