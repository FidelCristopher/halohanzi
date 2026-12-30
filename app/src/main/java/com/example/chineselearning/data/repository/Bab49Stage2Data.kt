package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 49 - Stage 2: Musim Semi, Musim Panas & Musim Gugur
 * Kosakata: 春天 (chūntiān), 夏天 (xiàtiān), 秋天 (qiūtiān)
 */

val bab49Stage2Part1Exercises = listOf(
    Exercise(
        id = "u49_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天百花盛开真漂亮",
        targetPinyin = "Chūntiān bǎihuā shèngkāi zhēn piàoliang",
        targetTranslation = "Musim semi aneka bunga mekar sungguh indah.",
        dialogueSpeakerText = "秋天天高气爽适合郊游",
        dialogueSpeakerPinyin = "Qiūtiān tiāngāoqìshuǎng shìhé jiāoyóu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("盛开:shèngkāi", "百花:bǎihuā", "春天:Chūntiān", "真:zhēn", "漂亮:piàoliang"),
        correctAnswer = "春天,百花,盛开,真,漂亮",
        audioToSpeak = "春天百花盛开真漂亮。"
    ),
    Exercise(
        id = "u49_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋天天高气爽适合郊游",
        targetPinyin = "Qiūtiān tiāngāoqìshuǎng shìhé jiāoyóu",
        targetTranslation = "Musim gugur cerah dan sejuk, cocok piknik ke alam.",
        dialogueSpeakerText = "春天百花盛开真漂亮",
        dialogueSpeakerPinyin = "Chūntiān bǎihuā shèngkāi zhēn piàoliang",
        dialogueBlankIsFirst = false,
        wordChips = listOf("郊游:jiāoyóu", "适合:shìhé", "秋天:Qiūtiān", "天高气爽:tiāngāoqìshuǎng"),
        correctAnswer = "秋天,天高气爽,适合,郊游",
        audioToSpeak = "秋天天高气爽适合郊游。"
    ),
    Exercise(
        id = "u49_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天百花盛开真漂亮",
        targetPinyin = "Chūntiān bǎihuā shèngkāi zhēn piàoliang",
        targetTranslation = "Musim semi aneka bunga mekar sungguh indah.",
        sentenceWithBlank = "____ 百花 盛开 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "漂亮:piàoliang", "盛开:shèngkāi", "百花:bǎihuā"),
        correctAnswer = "春天,漂亮",
        audioToSpeak = "春天百花盛开真漂亮。"
    ),
    Exercise(
        id = "u49_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋天天高气爽适合郊游",
        targetPinyin = "Qiūtiān tiāngāoqìshuǎng shìhé jiāoyóu",
        targetTranslation = "Musim gugur cerah dan sejuk, cocok piknik ke alam.",
        sentenceWithBlank = "____ 天高气爽 适合 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋天:Qiūtiān", "郊游:jiāoyóu", "适合:shìhé", "天高气爽:tiāngāoqìshuǎng"),
        correctAnswer = "秋天,郊游",
        audioToSpeak = "秋天天高气爽适合郊游。"
    ),
    Exercise(
        id = "u49_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "春天",
        targetPinyin = "chūntiān",
        targetTranslation = "musim semi",
        correctAnswer = "musim semi",
        audioToSpeak = "春天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p1_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u49_s2_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u49_s2_p1_p1_1", "musim semi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s2_p1_p1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u49_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夏天",
        targetPinyin = "xiàtiān",
        targetTranslation = "musim panas",
        correctAnswer = "musim panas",
        audioToSpeak = "夏天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u49_s2_p1_p2_1", "musim panas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u49_s2_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u49_s2_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u49_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s2_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u49_s2_p1_q3_pc1_opt3", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s2_p1_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u49_s2_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u49_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s2_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u49_s2_p1_q3_pc2_opt2", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s2_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u49_s2_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u49_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p1_q3_1", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u49_s2_p1_q3_2", "夏天", "xiàtiān", "musim panas"),
            MatchPairItem("u49_s2_p1_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s2_p1_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim semi",
        sentenceWithBlank = "春天 (________)",
        targetHanzi = "春天",
        targetPinyin = "chūntiān",
        correctAnswer = "chuntian",
        keyboardKeys = listOf("c", "h", "u", "n", "t", "i", "a", "e", "o", "b", "d", "g"),
        audioToSpeak = "春天"
    ),
    Exercise(
        id = "u49_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim panas",
        sentenceWithBlank = "夏天 (________)",
        targetHanzi = "夏天",
        targetPinyin = "xiàtiān",
        correctAnswer = "xiatian",
        keyboardKeys = listOf("x", "i", "a", "t", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "夏天"
    ),
    Exercise(
        id = "u49_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 百花 盛开 真 漂亮",
        targetPinyin = "Chūntiān bǎihuā shèngkāi zhēn piàoliang",
        targetTranslation = "Musim semi aneka bunga mekar sungguh indah.",
        options = listOf(
            "Musim semi aneka bunga mekar sungguh indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi aneka bunga mekar sungguh indah.",
        audioToSpeak = "春天百花盛开真漂亮。"
    ),
    Exercise(
        id = "u49_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 天高气爽 适合 郊游",
        targetPinyin = "Qiūtiān tiāngāoqìshuǎng shìhé jiāoyóu",
        targetTranslation = "Musim gugur cerah dan sejuk, cocok piknik ke alam.",
        options = listOf(
            "Musim gugur cerah dan sejuk, cocok piknik ke alam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim gugur cerah dan sejuk, cocok piknik ke alam.",
        audioToSpeak = "秋天天高气爽适合郊游。"
    ),
    Exercise(
        id = "u49_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 百花 盛开 真 漂亮",
        targetPinyin = "Chūntiān bǎihuā shèngkāi zhēn piàoliang",
        targetTranslation = "Musim semi aneka bunga mekar sungguh indah.",
        sentenceWithBlank = "________ aneka bunga mekar sungguh indah.",
        options = listOf("bertiup kencang", "sejuk", "angin", "musim semi"),
        correctAnswer = "musim semi",
        audioToSpeak = "春天百花盛开真漂亮。"
    ),
    Exercise(
        id = "u49_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi aneka bunga mekar sungguh indah.",
        targetHanzi = "春天 百花 盛开 真 漂亮",
        targetPinyin = "Chūntiān bǎihuā shèngkāi zhēn piàoliang",
        wordChips = listOf("盛开:shèngkāi", "百花:bǎihuā", "春天:Chūntiān", "真:zhēn", "漂亮:piàoliang"),
        correctAnswer = "春天,百花,盛开,真,漂亮",
        illustrationRes = 0,
        audioToSpeak = "春天百花盛开真漂亮。"
    ),
    Exercise(
        id = "u49_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim gugur cerah dan sejuk, cocok piknik ke alam.",
        targetHanzi = "秋天 天高气爽 适合 郊游",
        targetPinyin = "Qiūtiān tiāngāoqìshuǎng shìhé jiāoyóu",
        wordChips = listOf("郊游:jiāoyóu", "适合:shìhé", "秋天:Qiūtiān", "天高气爽:tiāngāoqìshuǎng"),
        correctAnswer = "秋天,天高气爽,适合,郊游",
        audioToSpeak = "秋天天高气爽适合郊游。"
    )
)

val bab49Stage2Part2Exercises = listOf(
    Exercise(
        id = "u49_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夏天",
        targetPinyin = "xiàtiān",
        targetTranslation = "musim panas",
        correctAnswer = "musim panas",
        audioToSpeak = "夏天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u49_s2_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u49_s2_p2_p1_1", "musim panas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u49_s2_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u49_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秋天",
        targetPinyin = "qiūtiān",
        targetTranslation = "musim gugur",
        correctAnswer = "musim gugur",
        audioToSpeak = "秋天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p2_p2_1", "musim gugur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s2_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u49_s2_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u49_s2_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u49_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s2_p2_q3_pc1_opt1", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s2_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u49_s2_p2_q3_pc1_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u49_s2_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u49_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s2_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s2_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u49_s2_p2_q3_pc2_opt3", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s2_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u49_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p2_q3_1", "夏天", "xiàtiān", "musim panas"),
            MatchPairItem("u49_s2_p2_q3_2", "秋天", "qiūtiān", "musim gugur"),
            MatchPairItem("u49_s2_p2_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s2_p2_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim panas",
        sentenceWithBlank = "夏天 (________)",
        targetHanzi = "夏天",
        targetPinyin = "xiàtiān",
        correctAnswer = "xiatian",
        keyboardKeys = listOf("x", "i", "a", "t", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "夏天"
    ),
    Exercise(
        id = "u49_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim gugur",
        sentenceWithBlank = "秋天 (________)",
        targetHanzi = "秋天",
        targetPinyin = "qiūtiān",
        correctAnswer = "qiutian",
        keyboardKeys = listOf("q", "i", "u", "t", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "秋天"
    ),
    Exercise(
        id = "u49_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天虽然 气温 较高但 傍晚去 海边吹风 非常惬意",
        targetPinyin = "Xiàtiānsuīrán qìwēn jiàogāodàn bàngwǎnqù hǎibiānchuīfēng fēichángqièyì",
        targetTranslation = "Meski suhu musim panas cukup tinggi, sore hari ke pantai menikmati angin sangat nyaman.",
        options = listOf(
            "Meski suhu musim panas cukup tinggi, sore hari ke pantai menikmati angin sangat nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski suhu musim panas cukup tinggi, sore hari ke pantai menikmati angin sangat nyaman.",
        audioToSpeak = "夏天虽然气温较高但傍晚去海边吹风非常惬意。"
    ),
    Exercise(
        id = "u49_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我最喜欢 秋天满山 红叶像 油画 一样 迷人",
        targetPinyin = "Wǒzuìxǐhuan qiūtiānmǎnshān hóngyèxiàng yóuhuà yíyàng mírén",
        targetTranslation = "Saya paling suka musim gugur, daun merah di bukit memesona seperti lukisan.",
        options = listOf(
            "Saya paling suka musim gugur, daun merah di bukit memesona seperti lukisan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya paling suka musim gugur, daun merah di bukit memesona seperti lukisan.",
        audioToSpeak = "我最喜欢秋天满山红叶像油画一样迷人。"
    ),
    Exercise(
        id = "u49_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "夏天虽然 气温 较高但 傍晚去 海边吹风 非常惬意",
        targetPinyin = "Xiàtiānsuīrán qìwēn jiàogāodàn bàngwǎnqù hǎibiānchuīfēng fēichángqièyì",
        targetTranslation = "Meski suhu musim panas cukup tinggi, sore hari ke pantai menikmati angin sangat nyaman.",
        sentenceWithBlank = "Meski suhu ________ cukup tinggi, sore hari ke pantai menikmati angin sangat nyaman.",
        options = listOf("sejuk", "musim panas", "bertiup kencang", "angin"),
        correctAnswer = "musim panas",
        audioToSpeak = "夏天虽然气温较高但傍晚去海边吹风非常惬意。"
    ),
    Exercise(
        id = "u49_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meski suhu musim panas cukup tinggi, sore hari ke pantai menikmati angin sangat nyaman.",
        targetHanzi = "夏天虽然 气温 较高但 傍晚去 海边吹风 非常惬意",
        targetPinyin = "Xiàtiānsuīrán qìwēn jiàogāodàn bàngwǎnqù hǎibiānchuīfēng fēichángqièyì",
        wordChips = listOf("傍晚去:bàngwǎnqù", "气温:qìwēn", "非常惬意:fēichángqièyì", "海边吹风:hǎibiānchuīfēng", "较高但:jiàogāodàn", "夏天虽然:Xiàtiānsuīrán"),
        correctAnswer = "夏天虽然,气温,较高但,傍晚去,海边吹风,非常惬意",
        illustrationRes = 0,
        audioToSpeak = "夏天虽然气温较高但傍晚去海边吹风非常惬意。"
    ),
    Exercise(
        id = "u49_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya paling suka musim gugur, daun merah di bukit memesona seperti lukisan.",
        targetHanzi = "我最喜欢 秋天满山 红叶像 油画 一样 迷人",
        targetPinyin = "Wǒzuìxǐhuan qiūtiānmǎnshān hóngyèxiàng yóuhuà yíyàng mírén",
        wordChips = listOf("秋天满山:qiūtiānmǎnshān", "迷人:mírén", "油画:yóuhuà", "红叶像:hóngyèxiàng", "我最喜欢:Wǒzuìxǐhuan", "一样:yíyàng"),
        correctAnswer = "我最喜欢,秋天满山,红叶像,油画,一样,迷人",
        audioToSpeak = "我最喜欢秋天满山红叶像油画一样迷人。"
    )
)
