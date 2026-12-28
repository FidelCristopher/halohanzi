package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 38 - Stage 3: Mengendarai, Menjemput & Lepas Landas
 * Kosakata: 骑 (qí), 接 (jiē), 起飞 (qǐfēi)
 */

val bab38Stage3Part1Exercises = listOf(
    Exercise(
        id = "u38_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骑",
        targetPinyin = "qí",
        targetTranslation = "mengendarai (sepeda/motor)",
        correctAnswer = "mengendarai (sepeda/motor)",
        audioToSpeak = "骑",
        pictureOptions = listOf(
            PictureOption("u38_s3_p1_p1_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u38_s3_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u38_s3_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u38_s3_p1_p1_1", "mengendarai (sepeda/motor)", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u38_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接",
        targetPinyin = "jiē",
        targetTranslation = "menjemput / menerima",
        correctAnswer = "menjemput / menerima",
        audioToSpeak = "接",
        pictureOptions = listOf(
            PictureOption("u38_s3_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u38_s3_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s3_p1_p2_1", "menjemput / menerima", "", R.drawable.art_edu_study, true),
            PictureOption("u38_s3_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u38_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s3_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u38_s3_p1_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s3_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u38_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u38_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s3_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u38_s3_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u38_s3_p1_q3_pc2_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u38_s3_p1_q3_pc2_opt2", "sepeda", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u38_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p1_q3_1", "骑", "qí", "mengendarai (sepeda/motor)"),
            MatchPairItem("u38_s3_p1_q3_2", "接", "jiē", "menjemput / menerima"),
            MatchPairItem("u38_s3_p1_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s3_p1_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengendarai (sepeda/motor)",
        sentenceWithBlank = "骑 (________)",
        targetHanzi = "骑",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "骑"
    ),
    Exercise(
        id = "u38_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjemput / menerima",
        sentenceWithBlank = "接 (________)",
        targetHanzi = "接",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "接"
    ),
    Exercise(
        id = "u38_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 机场 接 朋友",
        targetPinyin = "Wǒ qù jīchǎng jiē péngyou",
        targetTranslation = "Saya pergi ke bandara menjemput teman.",
        options = listOf(
            "Saya pergi ke bandara menjemput teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya pergi ke bandara menjemput teman.",
        audioToSpeak = "我去机场接朋友。"
    ),
    Exercise(
        id = "u38_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞机 准时 起飞 了",
        targetPinyin = "Fēijī zhǔnshí qǐfēi le",
        targetTranslation = "Pesawat lepas landas tepat waktu.",
        options = listOf(
            "Pesawat lepas landas tepat waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesawat lepas landas tepat waktu.",
        audioToSpeak = "飞机准时起飞了。"
    ),
    Exercise(
        id = "u38_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 去 机场 接 朋友",
        targetPinyin = "Wǒ qù jīchǎng jiē péngyou",
        targetTranslation = "Saya pergi ke bandara menjemput teman.",
        sentenceWithBlank = "Saya pergi ke bandara menjemput teman. (arti 骑 = ________)",
        options = listOf("sepeda", "kereta cepat", "mengendarai (sepeda", "mobil"),
        correctAnswer = "mengendarai (sepeda",
        audioToSpeak = "我去机场接朋友。"
    ),
    Exercise(
        id = "u38_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi ke bandara menjemput teman.",
        targetHanzi = "我 去 机场 接 朋友",
        targetPinyin = "Wǒ qù jīchǎng jiē péngyou",
        wordChips = listOf("去:qù", "朋友:péngyou", "我:Wǒ", "机场:jīchǎng", "接:jiē"),
        correctAnswer = "我,去,机场,接,朋友",
        illustrationRes = 0,
        audioToSpeak = "我去机场接朋友。"
    ),
    Exercise(
        id = "u38_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pesawat lepas landas tepat waktu.",
        targetHanzi = "飞机 准时 起飞 了",
        targetPinyin = "Fēijī zhǔnshí qǐfēi le",
        wordChips = listOf("飞机:Fēijī", "了:le", "起飞:qǐfēi", "准时:zhǔnshí"),
        correctAnswer = "飞机,准时,起飞,了",
        audioToSpeak = "飞机准时起飞了。"
    )
)

val bab38Stage3Part2Exercises = listOf(
    Exercise(
        id = "u38_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接",
        targetPinyin = "jiē",
        targetTranslation = "menjemput / menerima",
        correctAnswer = "menjemput / menerima",
        audioToSpeak = "接",
        pictureOptions = listOf(
            PictureOption("u38_s3_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s3_p2_p1_1", "menjemput / menerima", "", R.drawable.art_tour_travel, true),
            PictureOption("u38_s3_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u38_s3_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u38_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起飞",
        targetPinyin = "qǐfēi",
        targetTranslation = "lepas landas",
        correctAnswer = "lepas landas",
        audioToSpeak = "起飞",
        pictureOptions = listOf(
            PictureOption("u38_s3_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u38_s3_p2_p2_1", "lepas landas", "", R.drawable.art_pos_out, true),
            PictureOption("u38_s3_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u38_s3_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u38_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s3_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u38_s3_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u38_s3_p2_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s3_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u38_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s3_p2_q3_pc2_opt3", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s3_p2_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u38_s3_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u38_s3_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u38_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p2_q3_1", "接", "jiē", "menjemput / menerima"),
            MatchPairItem("u38_s3_p2_q3_2", "起飞", "qǐfēi", "lepas landas"),
            MatchPairItem("u38_s3_p2_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s3_p2_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjemput / menerima",
        sentenceWithBlank = "接 (________)",
        targetHanzi = "接",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "接"
    ),
    Exercise(
        id = "u38_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lepas landas",
        sentenceWithBlank = "起飞 (________)",
        targetHanzi = "起飞",
        targetPinyin = "qǐfēi",
        correctAnswer = "qifei",
        keyboardKeys = listOf("q", "i", "f", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "起飞"
    ),
    Exercise(
        id = "u38_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末沿着 湖边骑车 吹风 感觉 特别 轻松",
        targetPinyin = "Zhōumòyánzhe húbiānqíchē chuīfēng gǎnjué tèbié qīngsōng",
        targetTranslation = "Akhir pekan bersepeda menyusuri tepi danau terasa sangat santai.",
        options = listOf(
            "Akhir pekan bersepeda menyusuri tepi danau terasa sangat santai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan bersepeda menyusuri tepi danau terasa sangat santai.",
        audioToSpeak = "周末沿着湖边骑车吹风感觉特别轻松。"
    ),
    Exercise(
        id = "u38_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "航班 还有半 小时 起飞请 旅客尽快 登机",
        targetPinyin = "Hángbān háiyǒubàn xiǎoshí qǐfēiqǐng lǚkèjǐnkuài dēngjī",
        targetTranslation = "Penerbangan lepas landas setengah jam lagi, penumpang harap segera naik.",
        options = listOf(
            "Penerbangan lepas landas setengah jam lagi, penumpang harap segera naik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penerbangan lepas landas setengah jam lagi, penumpang harap segera naik.",
        audioToSpeak = "航班还有半小时起飞请旅客尽快登机。"
    ),
    Exercise(
        id = "u38_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末沿着 湖边骑车 吹风 感觉 特别 轻松",
        targetPinyin = "Zhōumòyánzhe húbiānqíchē chuīfēng gǎnjué tèbié qīngsōng",
        targetTranslation = "Akhir pekan bersepeda menyusuri tepi danau terasa sangat santai.",
        sentenceWithBlank = "Akhir pekan bersepeda menyusuri tepi danau terasa sangat santai. (arti 接 = ________)",
        options = listOf("mobil", "sepeda", "kereta cepat", "menjemput"),
        correctAnswer = "menjemput",
        audioToSpeak = "周末沿着湖边骑车吹风感觉特别轻松。"
    ),
    Exercise(
        id = "u38_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan bersepeda menyusuri tepi danau terasa sangat santai.",
        targetHanzi = "周末沿着 湖边骑车 吹风 感觉 特别 轻松",
        targetPinyin = "Zhōumòyánzhe húbiānqíchē chuīfēng gǎnjué tèbié qīngsōng",
        wordChips = listOf("湖边骑车:húbiānqíchē", "感觉:gǎnjué", "轻松:qīngsōng", "特别:tèbié", "吹风:chuīfēng", "周末沿着:Zhōumòyánzhe"),
        correctAnswer = "周末沿着,湖边骑车,吹风,感觉,特别,轻松",
        illustrationRes = 0,
        audioToSpeak = "周末沿着湖边骑车吹风感觉特别轻松。"
    ),
    Exercise(
        id = "u38_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Penerbangan lepas landas setengah jam lagi, penumpang harap segera naik.",
        targetHanzi = "航班 还有半 小时 起飞请 旅客尽快 登机",
        targetPinyin = "Hángbān háiyǒubàn xiǎoshí qǐfēiqǐng lǚkèjǐnkuài dēngjī",
        wordChips = listOf("旅客尽快:lǚkèjǐnkuài", "小时:xiǎoshí", "还有半:háiyǒubàn", "起飞请:qǐfēiqǐng", "登机:dēngjī", "航班:Hángbān"),
        correctAnswer = "航班,还有半,小时,起飞请,旅客尽快,登机",
        audioToSpeak = "航班还有半小时起飞请旅客尽快登机。"
    )
)
