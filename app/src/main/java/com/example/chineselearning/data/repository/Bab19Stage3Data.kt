package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 19 - Stage 3: Teh Hitam & Teh Hijau
 * Kosakata: 红茶 (hóngchá), 绿茶 (lǜchá)
 */

val bab19Stage3Part1Exercises = listOf(
    Exercise(
        id = "u19_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红茶",
        targetPinyin = "hóngchá",
        targetTranslation = "teh hitam",
        correctAnswer = "teh hitam",
        audioToSpeak = "红茶",
        pictureOptions = listOf(
            PictureOption("u19_s3_p1_p1_1", "teh hitam", "", R.drawable.art_food_tea, true),
            PictureOption("u19_s3_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u19_s3_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u19_s3_p1_p1_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u19_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绿茶",
        targetPinyin = "lǜchá",
        targetTranslation = "teh hijau",
        correctAnswer = "teh hijau",
        audioToSpeak = "绿茶",
        pictureOptions = listOf(
            PictureOption("u19_s3_p1_p2_1", "teh hijau", "", R.drawable.art_food_tea, true),
            PictureOption("u19_s3_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u19_s3_p1_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u19_s3_p1_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u19_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s3_p1_q3_pc1_opt1", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u19_s3_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u19_s3_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u19_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s3_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u19_s3_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u19_s3_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u19_s3_p1_q3_pc2_opt4", "memesan (makanan)", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u19_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s3_p1_q3_1", "红茶", "hóngchá", "teh hitam"),
            MatchPairItem("u19_s3_p1_q3_2", "绿茶", "lǜchá", "teh hijau"),
            MatchPairItem("u19_s3_p1_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s3_p1_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teh hitam",
        sentenceWithBlank = "红茶 (________)",
        targetHanzi = "红茶",
        targetPinyin = "hóngchá",
        correctAnswer = "hongcha",
        keyboardKeys = listOf("h", "o", "n", "g", "c", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "红茶"
    ),
    Exercise(
        id = "u19_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teh hijau",
        sentenceWithBlank = "绿茶 (________)",
        targetHanzi = "绿茶",
        targetPinyin = "lǜchá",
        correctAnswer = "lvcha",
        keyboardKeys = listOf("l", "v", "c", "h", "a", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "绿茶"
    ),
    Exercise(
        id = "u19_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 适合 喝 红茶",
        targetPinyin = "Dōngtiān shìhé hē hóngchá",
        targetTranslation = "Musim dingin cocok minum teh hitam.",
        options = listOf(
            "Musim dingin cocok minum teh hitam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin cocok minum teh hitam.",
        audioToSpeak = "冬天适合喝红茶。"
    ),
    Exercise(
        id = "u19_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿茶 味道 很 清香",
        targetPinyin = "Lǜchá wèidào hěn qīngxiāng",
        targetTranslation = "Aroma teh hijau sangat segar.",
        options = listOf(
            "Aroma teh hijau sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aroma teh hijau sangat segar.",
        audioToSpeak = "绿茶味道很清香。"
    ),
    Exercise(
        id = "u19_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "冬天 适合 喝 红茶",
        targetPinyin = "Dōngtiān shìhé hē hóngchá",
        targetTranslation = "Musim dingin cocok minum teh hitam.",
        sentenceWithBlank = "Musim dingin cocok minum teh hitam. (arti 红茶 = ________)",
        options = listOf("rumah makan", "daging", "memesan (makanan)", "teh hitam"),
        correctAnswer = "teh hitam",
        audioToSpeak = "冬天适合喝红茶。"
    ),
    Exercise(
        id = "u19_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin cocok minum teh hitam.",
        targetHanzi = "冬天 适合 喝 红茶",
        targetPinyin = "Dōngtiān shìhé hē hóngchá",
        wordChips = listOf("冬天:Dōngtiān", "适合:shìhé", "喝:hē", "红茶:hóngchá"),
        correctAnswer = "冬天,适合,喝,红茶",
        illustrationRes = 0,
        audioToSpeak = "冬天适合喝红茶。"
    ),
    Exercise(
        id = "u19_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Aroma teh hijau sangat segar.",
        targetHanzi = "绿茶 味道 很 清香",
        targetPinyin = "Lǜchá wèidào hěn qīngxiāng",
        wordChips = listOf("味道:wèidào", "清香:qīngxiāng", "很:hěn", "绿茶:Lǜchá"),
        correctAnswer = "绿茶,味道,很,清香",
        audioToSpeak = "绿茶味道很清香。"
    )
)

val bab19Stage3Part2Exercises = listOf(
    Exercise(
        id = "u19_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红茶",
        targetPinyin = "hóngchá",
        targetTranslation = "teh hitam",
        correctAnswer = "teh hitam",
        audioToSpeak = "红茶",
        pictureOptions = listOf(
            PictureOption("u19_s3_p2_p1_1", "teh hitam", "", R.drawable.art_food_tea, true),
            PictureOption("u19_s3_p2_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u19_s3_p2_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u19_s3_p2_p1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u19_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绿茶",
        targetPinyin = "lǜchá",
        targetTranslation = "teh hijau",
        correctAnswer = "teh hijau",
        audioToSpeak = "绿茶",
        pictureOptions = listOf(
            PictureOption("u19_s3_p2_p2_1", "teh hijau", "", R.drawable.art_food_tea, true),
            PictureOption("u19_s3_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u19_s3_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u19_s3_p2_p2_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u19_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s3_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u19_s3_p2_q3_pc1_opt2", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s3_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u19_s3_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u19_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s3_p2_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u19_s3_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u19_s3_p2_q3_pc2_opt3", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s3_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u19_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s3_p2_q3_1", "红茶", "hóngchá", "teh hitam"),
            MatchPairItem("u19_s3_p2_q3_2", "绿茶", "lǜchá", "teh hijau"),
            MatchPairItem("u19_s3_p2_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s3_p2_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teh hitam",
        sentenceWithBlank = "红茶 (________)",
        targetHanzi = "红茶",
        targetPinyin = "hóngchá",
        correctAnswer = "hongcha",
        keyboardKeys = listOf("h", "o", "n", "g", "c", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "红茶"
    ),
    Exercise(
        id = "u19_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teh hijau",
        sentenceWithBlank = "绿茶 (________)",
        targetHanzi = "绿茶",
        targetPinyin = "lǜchá",
        correctAnswer = "lvcha",
        keyboardKeys = listOf("l", "v", "c", "h", "a", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "绿茶"
    ),
    Exercise(
        id = "u19_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午茶 时间我 喜欢 泡一 杯 红茶",
        targetPinyin = "Xiàwǔchá shíjiānwǒ xǐhuan pàoyì bēi hóngchá",
        targetTranslation = "Saat teh sore saya suka menyeduh secangkir teh hitam.",
        options = listOf(
            "Saat teh sore saya suka menyeduh secangkir teh hitam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat teh sore saya suka menyeduh secangkir teh hitam.",
        audioToSpeak = "下午茶时间我喜欢泡一杯红茶。"
    ),
    Exercise(
        id = "u19_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 最爱喝 杭州 产的 新鲜 绿茶",
        targetPinyin = "Yéye zuìàihē Hángzhōu chǎnde xīnxiān lǜchá",
        targetTranslation = "Kakek paling gemar minum teh hijau segar dari Hangzhou.",
        options = listOf(
            "Kakek paling gemar minum teh hijau segar dari Hangzhou.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek paling gemar minum teh hijau segar dari Hangzhou.",
        audioToSpeak = "爷爷最爱喝杭州产的新鲜绿茶。"
    ),
    Exercise(
        id = "u19_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午茶 时间我 喜欢 泡一 杯 红茶",
        targetPinyin = "Xiàwǔchá shíjiānwǒ xǐhuan pàoyì bēi hóngchá",
        targetTranslation = "Saat teh sore saya suka menyeduh secangkir teh hitam.",
        sentenceWithBlank = "Saat teh sore saya suka menyeduh secangkir teh hitam. (arti 红茶 = ________)",
        options = listOf("rumah makan", "daging", "teh hitam", "memesan (makanan)"),
        correctAnswer = "teh hitam",
        audioToSpeak = "下午茶时间我喜欢泡一杯红茶。"
    ),
    Exercise(
        id = "u19_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat teh sore saya suka menyeduh secangkir teh hitam.",
        targetHanzi = "下午茶 时间我 喜欢 泡一 杯 红茶",
        targetPinyin = "Xiàwǔchá shíjiānwǒ xǐhuan pàoyì bēi hóngchá",
        wordChips = listOf("泡一:pàoyì", "时间我:shíjiānwǒ", "喜欢:xǐhuan", "红茶:hóngchá", "下午茶:Xiàwǔchá", "杯:bēi"),
        correctAnswer = "下午茶,时间我,喜欢,泡一,杯,红茶",
        illustrationRes = 0,
        audioToSpeak = "下午茶时间我喜欢泡一杯红茶。"
    ),
    Exercise(
        id = "u19_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakek paling gemar minum teh hijau segar dari Hangzhou.",
        targetHanzi = "爷爷 最爱喝 杭州 产的 新鲜 绿茶",
        targetPinyin = "Yéye zuìàihē Hángzhōu chǎnde xīnxiān lǜchá",
        wordChips = listOf("绿茶:lǜchá", "新鲜:xīnxiān", "杭州:Hángzhōu", "产的:chǎnde", "最爱喝:zuìàihē", "爷爷:Yéye"),
        correctAnswer = "爷爷,最爱喝,杭州,产的,新鲜,绿茶",
        audioToSpeak = "爷爷最爱喝杭州产的新鲜绿茶。"
    )
)
