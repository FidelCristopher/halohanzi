package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 53 - Stage 7: Sebenarnya & Yang Lain
 * Kosakata: 其实 (qíshí), 其他 (qítā)
 */

val bab53Stage7Part1Exercises = listOf(
    Exercise(
        id = "u53_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道题其实并不难",
        targetPinyin = "Zhèdào tí qíshí bìngbù nán",
        targetTranslation = "Soal ini sebenarnya tidak sulit sama sekali.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("其实:qíshí", "题:tí", "这道:Zhèdào", "难:nán", "并不:bìngbù"),
        correctAnswer = "这道,题,其实,并不,难",
        audioToSpeak = "这道题其实并不难。"
    ),
    Exercise(
        id = "u53_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你还有其他问题吗",
        targetPinyin = "Nǐ háiyǒu qítā wèntí ma",
        targetTranslation = "Apakah kamu masih punya pertanyaan lain?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("还有:háiyǒu", "问题:wèntí", "吗:ma", "其他:qítā", "你:Nǐ"),
        correctAnswer = "你,还有,其他,问题,吗",
        audioToSpeak = "你还有其他问题吗。"
    ),
    Exercise(
        id = "u53_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道题其实并不难",
        targetPinyin = "Zhèdào tí qíshí bìngbù nán",
        targetTranslation = "Soal ini sebenarnya tidak sulit sama sekali.",
        sentenceWithBlank = "____ 题 其实 并不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这道:Zhèdào", "难:nán", "其实:qíshí", "题:tí"),
        correctAnswer = "这道,难",
        audioToSpeak = "这道题其实并不难。"
    ),
    Exercise(
        id = "u53_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你还有其他问题吗",
        targetPinyin = "Nǐ háiyǒu qítā wèntí ma",
        targetTranslation = "Apakah kamu masih punya pertanyaan lain?",
        sentenceWithBlank = "____ 还有 其他 问题 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吗:ma", "还有:háiyǒu", "问题:wèntí"),
        correctAnswer = "你,吗",
        audioToSpeak = "你还有其他问题吗。"
    ),
    Exercise(
        id = "u53_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其实",
        targetPinyin = "qíshí",
        targetTranslation = "sebenarnya",
        correctAnswer = "sebenarnya",
        audioToSpeak = "其实",
        pictureOptions = listOf(
            PictureOption("u53_s7_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u53_s7_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u53_s7_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u53_s7_p1_p1_1", "sebenarnya", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u53_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其他",
        targetPinyin = "qítā",
        targetTranslation = "yang lain",
        correctAnswer = "yang lain",
        audioToSpeak = "其他",
        pictureOptions = listOf(
            PictureOption("u53_s7_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u53_s7_p1_p2_1", "yang lain", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u53_s7_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u53_s7_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u53_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s7_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u53_s7_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u53_s7_p1_q3_pc1_opt4", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s7_p1_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u53_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s7_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u53_s7_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u53_s7_p1_q3_pc2_opt4", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s7_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u53_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s7_p1_q3_1", "其实", "qíshí", "sebenarnya"),
            MatchPairItem("u53_s7_p1_q3_2", "其他", "qítā", "yang lain"),
            MatchPairItem("u53_s7_p1_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s7_p1_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebenarnya",
        sentenceWithBlank = "其实 (________)",
        targetHanzi = "其实",
        targetPinyin = "qíshí",
        correctAnswer = "qishi",
        keyboardKeys = listOf("q", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "其实"
    ),
    Exercise(
        id = "u53_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang lain",
        sentenceWithBlank = "其他 (________)",
        targetHanzi = "其他",
        targetPinyin = "qítā",
        correctAnswer = "qita",
        keyboardKeys = listOf("q", "i", "t", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "其他"
    ),
    Exercise(
        id = "u53_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这道 题 其实 并不 难",
        targetPinyin = "Zhèdào tí qíshí bìngbù nán",
        targetTranslation = "Soal ini sebenarnya tidak sulit sama sekali.",
        options = listOf(
            "Soal ini sebenarnya tidak sulit sama sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Soal ini sebenarnya tidak sulit sama sekali.",
        audioToSpeak = "这道题其实并不难。"
    ),
    Exercise(
        id = "u53_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 还有 其他 问题 吗",
        targetPinyin = "Nǐ háiyǒu qítā wèntí ma",
        targetTranslation = "Apakah kamu masih punya pertanyaan lain?",
        options = listOf(
            "Apakah kamu masih punya pertanyaan lain?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu masih punya pertanyaan lain?",
        audioToSpeak = "你还有其他问题吗。"
    ),
    Exercise(
        id = "u53_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这道 题 其实 并不 难",
        targetPinyin = "Zhèdào tí qíshí bìngbù nán",
        targetTranslation = "Soal ini sebenarnya tidak sulit sama sekali.",
        sentenceWithBlank = "Soal ini ________ tidak sulit sama sekali.",
        options = listOf("bahkan", "sebenarnya", "makin bertambah", "tidak hanya"),
        correctAnswer = "sebenarnya",
        audioToSpeak = "这道题其实并不难。"
    ),
    Exercise(
        id = "u53_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Soal ini sebenarnya tidak sulit sama sekali.",
        targetHanzi = "这道 题 其实 并不 难",
        targetPinyin = "Zhèdào tí qíshí bìngbù nán",
        wordChips = listOf("其实:qíshí", "题:tí", "这道:Zhèdào", "难:nán", "并不:bìngbù"),
        correctAnswer = "这道,题,其实,并不,难",
        illustrationRes = 0,
        audioToSpeak = "这道题其实并不难。"
    ),
    Exercise(
        id = "u53_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apakah kamu masih punya pertanyaan lain?",
        targetHanzi = "你 还有 其他 问题 吗",
        targetPinyin = "Nǐ háiyǒu qítā wèntí ma",
        wordChips = listOf("还有:háiyǒu", "问题:wèntí", "吗:ma", "其他:qítā", "你:Nǐ"),
        correctAnswer = "你,还有,其他,问题,吗",
        audioToSpeak = "你还有其他问题吗。"
    )
)

val bab53Stage7Part2Exercises = listOf(
    Exercise(
        id = "u53_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其实",
        targetPinyin = "qíshí",
        targetTranslation = "sebenarnya",
        correctAnswer = "sebenarnya",
        audioToSpeak = "其实",
        pictureOptions = listOf(
            PictureOption("u53_s7_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u53_s7_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u53_s7_p2_p1_1", "sebenarnya", "", R.drawable.art_work_clipboard, true),
            PictureOption("u53_s7_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u53_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其他",
        targetPinyin = "qítā",
        targetTranslation = "yang lain",
        correctAnswer = "yang lain",
        audioToSpeak = "其他",
        pictureOptions = listOf(
            PictureOption("u53_s7_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u53_s7_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u53_s7_p2_p2_1", "yang lain", "", R.drawable.art_edu_study, true),
            PictureOption("u53_s7_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u53_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s7_p2_q3_pc1_opt2", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s7_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u53_s7_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u53_s7_p2_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u53_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s7_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s7_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u53_s7_p2_q3_pc2_opt4", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s7_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u53_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s7_p2_q3_1", "其实", "qíshí", "sebenarnya"),
            MatchPairItem("u53_s7_p2_q3_2", "其他", "qítā", "yang lain"),
            MatchPairItem("u53_s7_p2_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s7_p2_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebenarnya",
        sentenceWithBlank = "其实 (________)",
        targetHanzi = "其实",
        targetPinyin = "qíshí",
        correctAnswer = "qishi",
        keyboardKeys = listOf("q", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "其实"
    ),
    Exercise(
        id = "u53_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang lain",
        sentenceWithBlank = "其他 (________)",
        targetHanzi = "其他",
        targetPinyin = "qítā",
        correctAnswer = "qita",
        keyboardKeys = listOf("q", "i", "t", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "其他"
    ),
    Exercise(
        id = "u53_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他表面上看 起来很 严肃其实 私下里 特别幽默 友善",
        targetPinyin = "Tābiǎomiànshàngkàn qǐláihěn yánsùqíshí sīxiàlǐ tèbiéyōumò yǒushàn",
        targetTranslation = "Dari luar ia tampak sangat serius, sebenarnya di keseharian sangat humoris dan ramah.",
        options = listOf(
            "Dari luar ia tampak sangat serius, sebenarnya di keseharian sangat humoris dan ramah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dari luar ia tampak sangat serius, sebenarnya di keseharian sangat humoris dan ramah.",
        audioToSpeak = "他表面上看起来很严肃其实私下里特别幽默友善。"
    ),
    Exercise(
        id = "u53_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果这件 颜色不 合心意 店里还有 其他几款 可以试穿",
        targetPinyin = "Rúguǒzhèjiàn yánsèbù héxīnyì diànlǐháiyǒu qítājǐkuǎn kěyǐshìchuān",
        targetTranslation = "Jika warna baju ini kurang cocok, di toko masih ada beberapa model lain untuk dicoba.",
        options = listOf(
            "Jika warna baju ini kurang cocok, di toko masih ada beberapa model lain untuk dicoba.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika warna baju ini kurang cocok, di toko masih ada beberapa model lain untuk dicoba.",
        audioToSpeak = "如果这件颜色不合心意店里还有其他几款可以试穿。"
    ),
    Exercise(
        id = "u53_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他表面上看 起来很 严肃其实 私下里 特别幽默 友善",
        targetPinyin = "Tābiǎomiànshàngkàn qǐláihěn yánsùqíshí sīxiàlǐ tèbiéyōumò yǒushàn",
        targetTranslation = "Dari luar ia tampak sangat serius, sebenarnya di keseharian sangat humoris dan ramah.",
        sentenceWithBlank = "Dari luar ia tampak sangat serius, ________ di keseharian sangat humoris dan ramah.",
        options = listOf("makin bertambah", "bahkan", "tidak hanya", "sebenarnya"),
        correctAnswer = "sebenarnya",
        audioToSpeak = "他表面上看起来很严肃其实私下里特别幽默友善。"
    ),
    Exercise(
        id = "u53_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari luar ia tampak sangat serius, sebenarnya di keseharian sangat humoris dan ramah.",
        targetHanzi = "他表面上看 起来很 严肃其实 私下里 特别幽默 友善",
        targetPinyin = "Tābiǎomiànshàngkàn qǐláihěn yánsùqíshí sīxiàlǐ tèbiéyōumò yǒushàn",
        wordChips = listOf("严肃其实:yánsùqíshí", "他表面上看:Tābiǎomiànshàngkàn", "私下里:sīxiàlǐ", "友善:yǒushàn", "特别幽默:tèbiéyōumò", "起来很:qǐláihěn"),
        correctAnswer = "他表面上看,起来很,严肃其实,私下里,特别幽默,友善",
        illustrationRes = 0,
        audioToSpeak = "他表面上看起来很严肃其实私下里特别幽默友善。"
    ),
    Exercise(
        id = "u53_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika warna baju ini kurang cocok, di toko masih ada beberapa model lain untuk dicoba.",
        targetHanzi = "如果这件 颜色不 合心意 店里还有 其他几款 可以试穿",
        targetPinyin = "Rúguǒzhèjiàn yánsèbù héxīnyì diànlǐháiyǒu qítājǐkuǎn kěyǐshìchuān",
        wordChips = listOf("如果这件:Rúguǒzhèjiàn", "颜色不:yánsèbù", "店里还有:diànlǐháiyǒu", "可以试穿:kěyǐshìchuān", "其他几款:qítājǐkuǎn", "合心意:héxīnyì"),
        correctAnswer = "如果这件,颜色不,合心意,店里还有,其他几款,可以试穿",
        audioToSpeak = "如果这件颜色不合心意店里还有其他几款可以试穿。"
    )
)
