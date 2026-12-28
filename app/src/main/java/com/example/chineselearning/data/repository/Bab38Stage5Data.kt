package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 38 - Stage 5: Praktis, Unit Kendaraan & Supir
 * Kosakata: 方便 (fāngbiàn), 辆 (liàng), 司机 (sījī)
 */

val bab38Stage5Part1Exercises = listOf(
    Exercise(
        id = "u38_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方便",
        targetPinyin = "fāngbiàn",
        targetTranslation = "praktis / mudah",
        correctAnswer = "praktis / mudah",
        audioToSpeak = "方便",
        pictureOptions = listOf(
            PictureOption("u38_s5_p1_p1_1", "praktis / mudah", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u38_s5_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u38_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u38_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u38_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辆",
        targetPinyin = "liàng",
        targetTranslation = "unit (kendaraan)",
        correctAnswer = "unit (kendaraan)",
        audioToSpeak = "辆",
        pictureOptions = listOf(
            PictureOption("u38_s5_p1_p2_1", "unit (kendaraan)", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s5_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u38_s5_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u38_s5_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u38_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p1_q3_1", "方便", "fāngbiàn", "praktis / mudah"),
            MatchPairItem("u38_s5_p1_q3_2", "辆", "liàng", "unit (kendaraan)"),
            MatchPairItem("u38_s5_p1_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s5_p1_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "praktis / mudah",
        sentenceWithBlank = "方便 (________)",
        targetHanzi = "方便",
        targetPinyin = "fāngbiàn",
        correctAnswer = "fangbian",
        keyboardKeys = listOf("f", "a", "n", "g", "b", "i", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "方便"
    ),
    Exercise(
        id = "u38_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit (kendaraan)",
        sentenceWithBlank = "辆 (________)",
        targetHanzi = "辆",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "辆"
    ),
    Exercise(
        id = "u38_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 交通 非常 方便",
        targetPinyin = "Zhèlǐ jiāotōng fēicháng fāngbiàn",
        targetTranslation = "Transportasi di sini sangat praktis.",
        options = listOf(
            "Transportasi di sini sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Transportasi di sini sangat praktis.",
        audioToSpeak = "这里交通非常方便。"
    ),
    Exercise(
        id = "u38_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那位 司机 开车 很 稳",
        targetPinyin = "Nàwèi sījī kāichē hěn wěn",
        targetTranslation = "Supir itu menyetir dengan sangat tenang.",
        options = listOf(
            "Supir itu menyetir dengan sangat tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Supir itu menyetir dengan sangat tenang.",
        audioToSpeak = "那位司机开车很稳。"
    ),
    Exercise(
        id = "u38_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这里 交通 非常 方便",
        targetPinyin = "Zhèlǐ jiāotōng fēicháng fāngbiàn",
        targetTranslation = "Transportasi di sini sangat praktis.",
        sentenceWithBlank = "Transportasi di sini sangat praktis. (arti 方便 = ________)",
        options = listOf("praktis", "mobil", "sepeda", "kereta cepat"),
        correctAnswer = "praktis",
        audioToSpeak = "这里交通非常方便。"
    ),
    Exercise(
        id = "u38_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Transportasi di sini sangat praktis.",
        targetHanzi = "这里 交通 非常 方便",
        targetPinyin = "Zhèlǐ jiāotōng fēicháng fāngbiàn",
        wordChips = listOf("这里:Zhèlǐ", "交通:jiāotōng", "非常:fēicháng", "方便:fāngbiàn"),
        correctAnswer = "这里,交通,非常,方便",
        illustrationRes = 0,
        audioToSpeak = "这里交通非常方便。"
    ),
    Exercise(
        id = "u38_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Supir itu menyetir dengan sangat tenang.",
        targetHanzi = "那位 司机 开车 很 稳",
        targetPinyin = "Nàwèi sījī kāichē hěn wěn",
        wordChips = listOf("那位:Nàwèi", "司机:sījī", "开车:kāichē", "很:hěn", "稳:wěn"),
        correctAnswer = "那位,司机,开车,很,稳",
        audioToSpeak = "那位司机开车很稳。"
    )
)

val bab38Stage5Part2Exercises = listOf(
    Exercise(
        id = "u38_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辆",
        targetPinyin = "liàng",
        targetTranslation = "unit (kendaraan)",
        correctAnswer = "unit (kendaraan)",
        audioToSpeak = "辆",
        pictureOptions = listOf(
            PictureOption("u38_s5_p2_p1_1", "unit (kendaraan)", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s5_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u38_s5_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u38_s5_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u38_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "司机",
        targetPinyin = "sījī",
        targetTranslation = "supir / pengemudi",
        correctAnswer = "supir / pengemudi",
        audioToSpeak = "司机",
        pictureOptions = listOf(
            PictureOption("u38_s5_p2_p2_1", "supir / pengemudi", "", R.drawable.art_tour_travel, true),
            PictureOption("u38_s5_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u38_s5_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u38_s5_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u38_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p2_q3_1", "辆", "liàng", "unit (kendaraan)"),
            MatchPairItem("u38_s5_p2_q3_2", "司机", "sījī", "supir / pengemudi"),
            MatchPairItem("u38_s5_p2_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s5_p2_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit (kendaraan)",
        sentenceWithBlank = "辆 (________)",
        targetHanzi = "辆",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "辆"
    ),
    Exercise(
        id = "u38_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "supir / pengemudi",
        sentenceWithBlank = "司机 (________)",
        targetHanzi = "司机",
        targetPinyin = "sījī",
        correctAnswer = "siji",
        keyboardKeys = listOf("s", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "司机"
    ),
    Exercise(
        id = "u38_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我家门口 新停 了一辆 共享 自行车 很方便",
        targetPinyin = "Wǒjiāménkǒu xīntíng leyíliàng gòngxiǎng zìxíngchē hěnfāngbiàn",
        targetTranslation = "Di depan rumah baru terparkir satu unit sepeda sewa, sangat praktis.",
        options = listOf(
            "Di depan rumah baru terparkir satu unit sepeda sewa, sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di depan rumah baru terparkir satu unit sepeda sewa, sangat praktis.",
        audioToSpeak = "我家门口新停了一辆共享自行车很方便。"
    ),
    Exercise(
        id = "u38_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出租车 司机师傅 非常热情 一路帮 我们推荐 美食",
        targetPinyin = "Chūzūchē sījīshīfu fēichángrèqíng yílùbāng wǒmentuījiàn měishí",
        targetTranslation = "Pak supir taksi sangat ramah, sepanjang jalan merekomendasikan kuliner enak.",
        options = listOf(
            "Pak supir taksi sangat ramah, sepanjang jalan merekomendasikan kuliner enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pak supir taksi sangat ramah, sepanjang jalan merekomendasikan kuliner enak.",
        audioToSpeak = "出租车司机师傅非常热情一路帮我们推荐美食。"
    ),
    Exercise(
        id = "u38_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我家门口 新停 了一辆 共享 自行车 很方便",
        targetPinyin = "Wǒjiāménkǒu xīntíng leyíliàng gòngxiǎng zìxíngchē hěnfāngbiàn",
        targetTranslation = "Di depan rumah baru terparkir satu unit sepeda sewa, sangat praktis.",
        sentenceWithBlank = "Di depan rumah baru terparkir satu unit sepeda sewa, sangat praktis. (arti 辆 = ________)",
        options = listOf("unit (kendaraan)", "mobil", "sepeda", "kereta cepat"),
        correctAnswer = "unit (kendaraan)",
        audioToSpeak = "我家门口新停了一辆共享自行车很方便。"
    ),
    Exercise(
        id = "u38_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan rumah baru terparkir satu unit sepeda sewa, sangat praktis.",
        targetHanzi = "我家门口 新停 了一辆 共享 自行车 很方便",
        targetPinyin = "Wǒjiāménkǒu xīntíng leyíliàng gòngxiǎng zìxíngchē hěnfāngbiàn",
        wordChips = listOf("我家门口:Wǒjiāménkǒu", "新停:xīntíng", "了一辆:leyíliàng", "共享:gòngxiǎng", "自行车:zìxíngchē", "很方便:hěnfāngbiàn"),
        correctAnswer = "我家门口,新停,了一辆,共享,自行车,很方便",
        illustrationRes = 0,
        audioToSpeak = "我家门口新停了一辆共享自行车很方便。"
    ),
    Exercise(
        id = "u38_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pak supir taksi sangat ramah, sepanjang jalan merekomendasikan kuliner enak.",
        targetHanzi = "出租车 司机师傅 非常热情 一路帮 我们推荐 美食",
        targetPinyin = "Chūzūchē sījīshīfu fēichángrèqíng yílùbāng wǒmentuījiàn měishí",
        wordChips = listOf("出租车:Chūzūchē", "司机师傅:sījīshīfu", "非常热情:fēichángrèqíng", "一路帮:yílùbāng", "我们推荐:wǒmentuījiàn", "美食:měishí"),
        correctAnswer = "出租车,司机师傅,非常热情,一路帮,我们推荐,美食",
        audioToSpeak = "出租车司机师傅非常热情一路帮我们推荐美食。"
    )
)
