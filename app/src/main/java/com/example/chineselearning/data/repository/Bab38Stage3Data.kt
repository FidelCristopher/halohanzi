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
            PictureOption("u38_s3_p1_p1_1", "mengendarai (sepeda/motor)", "", R.drawable.art_work_clipboard, true),
            PictureOption("u38_s3_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u38_s3_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u38_s3_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u38_s3_p1_p2_1", "menjemput / menerima", "", R.drawable.art_edu_study, true),
            PictureOption("u38_s3_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u38_s3_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u38_s3_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        options = listOf("mengendarai (sepeda", "mobil", "sepeda", "kereta cepat"),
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
        wordChips = listOf("我:Wǒ", "去:qù", "机场:jīchǎng", "接:jiē", "朋友:péngyou"),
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
        wordChips = listOf("飞机:Fēijī", "准时:zhǔnshí", "起飞:qǐfēi", "了:le"),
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
            PictureOption("u38_s3_p2_p1_1", "menjemput / menerima", "", R.drawable.art_tour_travel, true),
            PictureOption("u38_s3_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u38_s3_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u38_s3_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u38_s3_p2_p2_1", "lepas landas", "", R.drawable.art_two_friends, true),
            PictureOption("u38_s3_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u38_s3_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u38_s3_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        options = listOf("menjemput", "mobil", "sepeda", "kereta cepat"),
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
        wordChips = listOf("周末沿着:Zhōumòyánzhe", "湖边骑车:húbiānqíchē", "吹风:chuīfēng", "感觉:gǎnjué", "特别:tèbié", "轻松:qīngsōng"),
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
        wordChips = listOf("航班:Hángbān", "还有半:háiyǒubàn", "小时:xiǎoshí", "起飞请:qǐfēiqǐng", "旅客尽快:lǚkèjǐnkuài", "登机:dēngjī"),
        correctAnswer = "航班,还有半,小时,起飞请,旅客尽快,登机",
        audioToSpeak = "航班还有半小时起飞请旅客尽快登机。"
    )
)
