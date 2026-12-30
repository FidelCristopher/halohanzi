package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 4: Turun Hujan & Salju
 * Kosakata: 下雨 (xià yǔ), 雪 (xuě)
 */

val bab13Stage4Part1Exercises = listOf(
    Exercise(
        id = "u13_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面开始下雨了",
        targetPinyin = "Wàimiàn kāishǐ xiàyǔ le",
        targetTranslation = "Di luar mulai turun hujan.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("外面:Wàimiàn", "开始:kāishǐ", "下雨:xiàyǔ", "了:le"),
        correctAnswer = "外面,开始,下雨,了",
        audioToSpeak = "外面开始下雨了。"
    ),
    Exercise(
        id = "u13_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "山上的雪很白",
        targetPinyin = "Shānshàng de xuě hěn bái",
        targetTranslation = "Salju di gunung sangat putih.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("白:bái", "的:de", "很:hěn", "雪:xuě", "山上:Shānshàng"),
        correctAnswer = "山上,的,雪,很,白",
        audioToSpeak = "山上的雪很白。"
    ),
    Exercise(
        id = "u13_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面开始下雨了",
        targetPinyin = "Wàimiàn kāishǐ xiàyǔ le",
        targetTranslation = "Di luar mulai turun hujan.",
        sentenceWithBlank = "____ 开始 下雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "了:le", "开始:kāishǐ", "下雨:xiàyǔ"),
        correctAnswer = "外面,了",
        audioToSpeak = "外面开始下雨了。"
    ),
    Exercise(
        id = "u13_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "山上的雪很白",
        targetPinyin = "Shānshàng de xuě hěn bái",
        targetTranslation = "Salju di gunung sangat putih.",
        sentenceWithBlank = "____ 的 雪 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("山上:Shānshàng", "白:bái", "的:de", "很:hěn"),
        correctAnswer = "山上,白",
        audioToSpeak = "山上的雪很白。"
    ),
    Exercise(
        id = "u13_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下雨",
        targetPinyin = "xià yǔ",
        targetTranslation = "turun hujan",
        correctAnswer = "turun hujan",
        audioToSpeak = "下雨",
        pictureOptions = listOf(
            PictureOption("u13_s4_p1_p1_1", "turun hujan", "", R.drawable.art_pos_down, true),
            PictureOption("u13_s4_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u13_s4_p1_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u13_s4_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u13_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雪",
        targetPinyin = "xuě",
        targetTranslation = "salju",
        correctAnswer = "salju",
        audioToSpeak = "雪",
        pictureOptions = listOf(
            PictureOption("u13_s4_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u13_s4_p1_p2_1", "salju", "", R.drawable.art_weather_snow, true),
            PictureOption("u13_s4_p1_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u13_s4_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u13_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s4_p1_q3_pc1_opt2", "cuaca", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s4_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u13_s4_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u13_s4_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u13_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s4_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u13_s4_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u13_s4_p1_q3_pc2_opt2", "hari / langit", "", R.drawable.art_sun_morning, true),
            PictureOption("u13_s4_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u13_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s4_p1_q3_1", "下雨", "xià yǔ", "turun hujan"),
            MatchPairItem("u13_s4_p1_q3_2", "雪", "xuě", "salju"),
            MatchPairItem("u13_s4_p1_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s4_p1_q3_4", "天", "tiān", "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun hujan",
        sentenceWithBlank = "下雨 (________)",
        targetHanzi = "下雨",
        targetPinyin = "xià yǔ",
        correctAnswer = "xiayu",
        keyboardKeys = listOf("x", "i", "a", "y", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "下雨"
    ),
    Exercise(
        id = "u13_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "salju",
        sentenceWithBlank = "雪 (________)",
        targetHanzi = "雪",
        targetPinyin = "xuě",
        correctAnswer = "xue",
        keyboardKeys = listOf("x", "u", "e", "a", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "雪"
    ),
    Exercise(
        id = "u13_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 开始 下雨 了",
        targetPinyin = "Wàimiàn kāishǐ xiàyǔ le",
        targetTranslation = "Di luar mulai turun hujan.",
        options = listOf(
            "Di luar mulai turun hujan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar mulai turun hujan.",
        audioToSpeak = "外面开始下雨了。"
    ),
    Exercise(
        id = "u13_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山上 的 雪 很 白",
        targetPinyin = "Shānshàng de xuě hěn bái",
        targetTranslation = "Salju di gunung sangat putih.",
        options = listOf(
            "Salju di gunung sangat putih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Salju di gunung sangat putih.",
        audioToSpeak = "山上的雪很白。"
    ),
    Exercise(
        id = "u13_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外面 开始 下雨 了",
        targetPinyin = "Wàimiàn kāishǐ xiàyǔ le",
        targetTranslation = "Di luar mulai turun hujan.",
        sentenceWithBlank = "Di luar mulai ________.",
        options = listOf("turun hujan", "hari", "cuaca", "bagaimana"),
        correctAnswer = "turun hujan",
        audioToSpeak = "外面开始下雨了。"
    ),
    Exercise(
        id = "u13_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar mulai turun hujan.",
        targetHanzi = "外面 开始 下雨 了",
        targetPinyin = "Wàimiàn kāishǐ xiàyǔ le",
        wordChips = listOf("外面:Wàimiàn", "开始:kāishǐ", "下雨:xiàyǔ", "了:le"),
        correctAnswer = "外面,开始,下雨,了",
        illustrationRes = 0,
        audioToSpeak = "外面开始下雨了。"
    ),
    Exercise(
        id = "u13_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Salju di gunung sangat putih.",
        targetHanzi = "山上 的 雪 很 白",
        targetPinyin = "Shānshàng de xuě hěn bái",
        wordChips = listOf("白:bái", "的:de", "很:hěn", "雪:xuě", "山上:Shānshàng"),
        correctAnswer = "山上,的,雪,很,白",
        audioToSpeak = "山上的雪很白。"
    )
)

val bab13Stage4Part2Exercises = listOf(
    Exercise(
        id = "u13_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下雨",
        targetPinyin = "xià yǔ",
        targetTranslation = "turun hujan",
        correctAnswer = "turun hujan",
        audioToSpeak = "下雨",
        pictureOptions = listOf(
            PictureOption("u13_s4_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u13_s4_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u13_s4_p2_p1_1", "turun hujan", "", R.drawable.art_pos_down, true),
            PictureOption("u13_s4_p2_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u13_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雪",
        targetPinyin = "xuě",
        targetTranslation = "salju",
        correctAnswer = "salju",
        audioToSpeak = "雪",
        pictureOptions = listOf(
            PictureOption("u13_s4_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u13_s4_p2_p2_1", "salju", "", R.drawable.art_weather_snow, true),
            PictureOption("u13_s4_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u13_s4_p2_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u13_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s4_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u13_s4_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u13_s4_p2_q3_pc1_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u13_s4_p2_q3_pc1_opt2", "cuaca", "", R.drawable.art_weather_rain, true)
        )
    ),
    Exercise(
        id = "u13_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s4_p2_q3_pc2_opt3", "hari / langit", "", R.drawable.art_sun_morning, true),
            PictureOption("u13_s4_p2_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u13_s4_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u13_s4_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u13_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s4_p2_q3_1", "下雨", "xià yǔ", "turun hujan"),
            MatchPairItem("u13_s4_p2_q3_2", "雪", "xuě", "salju"),
            MatchPairItem("u13_s4_p2_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s4_p2_q3_4", "天", "tiān", "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun hujan",
        sentenceWithBlank = "下雨 (________)",
        targetHanzi = "下雨",
        targetPinyin = "xià yǔ",
        correctAnswer = "xiayu",
        keyboardKeys = listOf("x", "i", "a", "y", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "下雨"
    ),
    Exercise(
        id = "u13_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "salju",
        sentenceWithBlank = "雪 (________)",
        targetHanzi = "雪",
        targetPinyin = "xuě",
        correctAnswer = "xue",
        keyboardKeys = listOf("x", "u", "e", "a", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "雪"
    ),
    Exercise(
        id = "u13_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 可能会 下雨 记得 带把 雨伞",
        targetPinyin = "Xiàwǔ kěnénghuì xiàyǔ jìde dàibǎ yǔsǎn",
        targetTranslation = "Sore mungkin turun hujan, ingat bawa payung.",
        options = listOf(
            "Sore mungkin turun hujan, ingat bawa payung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore mungkin turun hujan, ingat bawa payung.",
        audioToSpeak = "下午可能会下雨记得带把雨伞。"
    ),
    Exercise(
        id = "u13_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 从没 见过 这么 厚的 白雪",
        targetPinyin = "Wǒ cóngméi jiànguò zhème hòude báixuě",
        targetTranslation = "Saya belum pernah melihat salju putih setebal ini.",
        options = listOf(
            "Saya belum pernah melihat salju putih setebal ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya belum pernah melihat salju putih setebal ini.",
        audioToSpeak = "我从没见过这么厚的白雪。"
    ),
    Exercise(
        id = "u13_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午 可能会 下雨 记得 带把 雨伞",
        targetPinyin = "Xiàwǔ kěnénghuì xiàyǔ jìde dàibǎ yǔsǎn",
        targetTranslation = "Sore mungkin turun hujan, ingat bawa payung.",
        sentenceWithBlank = "Sore mungkin ________, ingat bawa payung.",
        options = listOf("cuaca", "bagaimana", "turun hujan", "hari"),
        correctAnswer = "turun hujan",
        audioToSpeak = "下午可能会下雨记得带把雨伞。"
    ),
    Exercise(
        id = "u13_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore mungkin turun hujan, ingat bawa payung.",
        targetHanzi = "下午 可能会 下雨 记得 带把 雨伞",
        targetPinyin = "Xiàwǔ kěnénghuì xiàyǔ jìde dàibǎ yǔsǎn",
        wordChips = listOf("下午:Xiàwǔ", "可能会:kěnénghuì", "下雨:xiàyǔ", "雨伞:yǔsǎn", "记得:jìde", "带把:dàibǎ"),
        correctAnswer = "下午,可能会,下雨,记得,带把,雨伞",
        illustrationRes = 0,
        audioToSpeak = "下午可能会下雨记得带把雨伞。"
    ),
    Exercise(
        id = "u13_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya belum pernah melihat salju putih setebal ini.",
        targetHanzi = "我 从没 见过 这么 厚的 白雪",
        targetPinyin = "Wǒ cóngméi jiànguò zhème hòude báixuě",
        wordChips = listOf("白雪:báixuě", "厚的:hòude", "我:Wǒ", "从没:cóngméi", "见过:jiànguò", "这么:zhème"),
        correctAnswer = "我,从没,见过,这么,厚的,白雪",
        audioToSpeak = "我从没见过这么厚的白雪。"
    )
)
