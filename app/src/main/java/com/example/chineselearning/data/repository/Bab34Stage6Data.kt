package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 34 - Stage 6: Minuman Keras, Air Mineral & Mi Instan
 * Kosakata: 酒 (jiǔ), 矿泉水 (kuàngquánshuǐ), 方便面 (fāngbiànmiàn)
 */

val bab34Stage6Part1Exercises = listOf(
    Exercise(
        id = "u34_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒",
        targetPinyin = "jiǔ",
        targetTranslation = "minuman beralkohol / arak",
        correctAnswer = "minuman beralkohol / arak",
        audioToSpeak = "酒",
        pictureOptions = listOf(
            PictureOption("u34_s6_p1_p1_1", "minuman beralkohol / arak", "", R.drawable.art_food_straw, true),
            PictureOption("u34_s6_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u34_s6_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u34_s6_p1_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u34_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矿泉水",
        targetPinyin = "kuàngquánshuǐ",
        targetTranslation = "air mineral",
        correctAnswer = "air mineral",
        audioToSpeak = "矿泉水",
        pictureOptions = listOf(
            PictureOption("u34_s6_p1_p2_1", "air mineral", "", R.drawable.art_food_water, true),
            PictureOption("u34_s6_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u34_s6_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u34_s6_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u34_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s6_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u34_s6_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u34_s6_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u34_s6_p1_q3_pc1_opt4", "kue tart / cake", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u34_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s6_p1_q3_pc2_opt1", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s6_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u34_s6_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u34_s6_p1_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u34_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s6_p1_q3_1", "酒", "jiǔ", "minuman beralkohol / arak"),
            MatchPairItem("u34_s6_p1_q3_2", "矿泉水", "kuàngquánshuǐ", "air mineral"),
            MatchPairItem("u34_s6_p1_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s6_p1_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman beralkohol / arak",
        sentenceWithBlank = "酒 (________)",
        targetHanzi = "酒",
        targetPinyin = "jiǔ",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "酒"
    ),
    Exercise(
        id = "u34_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air mineral",
        sentenceWithBlank = "矿泉水 (________)",
        targetHanzi = "矿泉水",
        targetPinyin = "kuàngquánshuǐ",
        correctAnswer = "kuangquanshui",
        keyboardKeys = listOf("k", "u", "a", "n", "g", "q", "s", "h", "i", "e", "o", "b"),
        audioToSpeak = "矿泉水"
    ),
    Exercise(
        id = "u34_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开车 千万 不能 喝 酒",
        targetPinyin = "Kāichē qiānwàn bùnéng hē jiǔ",
        targetTranslation = "Saat menyetir sama sekali tidak boleh minum alkohol.",
        options = listOf(
            "Saat menyetir sama sekali tidak boleh minum alkohol.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menyetir sama sekali tidak boleh minum alkohol.",
        audioToSpeak = "开车千万不能喝酒。"
    ),
    Exercise(
        id = "u34_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 来 一 瓶 矿泉水",
        targetPinyin = "Qǐng lái yì píng kuàngquánshuǐ",
        targetTranslation = "Tolong satu botol air mineral.",
        options = listOf(
            "Tolong satu botol air mineral.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong satu botol air mineral.",
        audioToSpeak = "请来一瓶矿泉水。"
    ),
    Exercise(
        id = "u34_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "开车 千万 不能 喝 酒",
        targetPinyin = "Kāichē qiānwàn bùnéng hē jiǔ",
        targetTranslation = "Saat menyetir sama sekali tidak boleh minum alkohol.",
        sentenceWithBlank = "Saat menyetir sama sekali tidak boleh minum alkohol. (arti 酒 = ________)",
        options = listOf("kue tart", "haus", "kenyang", "minuman beralkohol"),
        correctAnswer = "minuman beralkohol",
        audioToSpeak = "开车千万不能喝酒。"
    ),
    Exercise(
        id = "u34_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menyetir sama sekali tidak boleh minum alkohol.",
        targetHanzi = "开车 千万 不能 喝 酒",
        targetPinyin = "Kāichē qiānwàn bùnéng hē jiǔ",
        wordChips = listOf("开车:Kāichē", "千万:qiānwàn", "酒:jiǔ", "喝:hē", "不能:bùnéng"),
        correctAnswer = "开车,千万,不能,喝,酒",
        illustrationRes = 0,
        audioToSpeak = "开车千万不能喝酒。"
    ),
    Exercise(
        id = "u34_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong satu botol air mineral.",
        targetHanzi = "请 来 一 瓶 矿泉水",
        targetPinyin = "Qǐng lái yì píng kuàngquánshuǐ",
        wordChips = listOf("瓶:píng", "矿泉水:kuàngquánshuǐ", "请:Qǐng", "一:yì", "来:lái"),
        correctAnswer = "请,来,一,瓶,矿泉水",
        audioToSpeak = "请来一瓶矿泉水。"
    )
)

val bab34Stage6Part2Exercises = listOf(
    Exercise(
        id = "u34_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矿泉水",
        targetPinyin = "kuàngquánshuǐ",
        targetTranslation = "air mineral",
        correctAnswer = "air mineral",
        audioToSpeak = "矿泉水",
        pictureOptions = listOf(
            PictureOption("u34_s6_p2_p1_1", "air mineral", "", R.drawable.art_food_water, true),
            PictureOption("u34_s6_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u34_s6_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u34_s6_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u34_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方便面",
        targetPinyin = "fāngbiànmiàn",
        targetTranslation = "mi instan",
        correctAnswer = "mi instan",
        audioToSpeak = "方便面",
        pictureOptions = listOf(
            PictureOption("u34_s6_p2_p2_1", "mi instan", "", R.drawable.art_food_noodles, true),
            PictureOption("u34_s6_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u34_s6_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u34_s6_p2_p2_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u34_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s6_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u34_s6_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u34_s6_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u34_s6_p2_q3_pc1_opt4", "kue tart / cake", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u34_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s6_p2_q3_pc2_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u34_s6_p2_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u34_s6_p2_q3_pc2_opt3", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s6_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u34_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s6_p2_q3_1", "矿泉水", "kuàngquánshuǐ", "air mineral"),
            MatchPairItem("u34_s6_p2_q3_2", "方便面", "fāngbiànmiàn", "mi instan"),
            MatchPairItem("u34_s6_p2_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s6_p2_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air mineral",
        sentenceWithBlank = "矿泉水 (________)",
        targetHanzi = "矿泉水",
        targetPinyin = "kuàngquánshuǐ",
        correctAnswer = "kuangquanshui",
        keyboardKeys = listOf("k", "u", "a", "n", "g", "q", "s", "h", "i", "e", "o", "b"),
        audioToSpeak = "矿泉水"
    ),
    Exercise(
        id = "u34_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mi instan",
        sentenceWithBlank = "方便面 (________)",
        targetHanzi = "方便面",
        targetPinyin = "fāngbiànmiàn",
        correctAnswer = "fangbianmian",
        keyboardKeys = listOf("f", "a", "n", "g", "b", "i", "m", "e", "o", "u", "d", "h"),
        audioToSpeak = "方便面"
    ),
    Exercise(
        id = "u34_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上加班 饿了 偶尔 泡一碗 方便面 充饥",
        targetPinyin = "Wǎnshangjiābān èle ǒuěr pàoyìwǎn fāngbiànmiàn chōngjī",
        targetTranslation = "Malam lembur lapar, sesekali menyeduh semangkuk mi instan.",
        options = listOf(
            "Malam lembur lapar, sesekali menyeduh semangkuk mi instan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam lembur lapar, sesekali menyeduh semangkuk mi instan.",
        audioToSpeak = "晚上加班饿了偶尔泡一碗方便面充饥。"
    ),
    Exercise(
        id = "u34_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去爬山 记得在 背包 里带 两瓶 矿泉水",
        targetPinyin = "Qùpáshān jìdezài bēibāo lǐdài liǎngpíng kuàngquánshuǐ",
        targetTranslation = "Pergi mendaki ingat bawa dua botol air mineral di ransel.",
        options = listOf(
            "Pergi mendaki ingat bawa dua botol air mineral di ransel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pergi mendaki ingat bawa dua botol air mineral di ransel.",
        audioToSpeak = "去爬山记得在背包里带两瓶矿泉水。"
    ),
    Exercise(
        id = "u34_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚上加班 饿了 偶尔 泡一碗 方便面 充饥",
        targetPinyin = "Wǎnshangjiābān èle ǒuěr pàoyìwǎn fāngbiànmiàn chōngjī",
        targetTranslation = "Malam lembur lapar, sesekali menyeduh semangkuk mi instan.",
        sentenceWithBlank = "Malam lembur lapar, sesekali menyeduh semangkuk mi instan. (arti 矿泉水 = ________)",
        options = listOf("air mineral", "kenyang", "kue tart", "haus"),
        correctAnswer = "air mineral",
        audioToSpeak = "晚上加班饿了偶尔泡一碗方便面充饥。"
    ),
    Exercise(
        id = "u34_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam lembur lapar, sesekali menyeduh semangkuk mi instan.",
        targetHanzi = "晚上加班 饿了 偶尔 泡一碗 方便面 充饥",
        targetPinyin = "Wǎnshangjiābān èle ǒuěr pàoyìwǎn fāngbiànmiàn chōngjī",
        wordChips = listOf("泡一碗:pàoyìwǎn", "充饥:chōngjī", "方便面:fāngbiànmiàn", "饿了:èle", "晚上加班:Wǎnshangjiābān", "偶尔:ǒuěr"),
        correctAnswer = "晚上加班,饿了,偶尔,泡一碗,方便面,充饥",
        illustrationRes = 0,
        audioToSpeak = "晚上加班饿了偶尔泡一碗方便面充饥。"
    ),
    Exercise(
        id = "u34_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pergi mendaki ingat bawa dua botol air mineral di ransel.",
        targetHanzi = "去爬山 记得在 背包 里带 两瓶 矿泉水",
        targetPinyin = "Qùpáshān jìdezài bēibāo lǐdài liǎngpíng kuàngquánshuǐ",
        wordChips = listOf("两瓶:liǎngpíng", "背包:bēibāo", "记得在:jìdezài", "矿泉水:kuàngquánshuǐ", "去爬山:Qùpáshān", "里带:lǐdài"),
        correctAnswer = "去爬山,记得在,背包,里带,两瓶,矿泉水",
        audioToSpeak = "去爬山记得在背包里带两瓶矿泉水。"
    )
)
