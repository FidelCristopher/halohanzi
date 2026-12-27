package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 4: Pesawat & Pergi
 * Kosakata: 飞机 (fēijī), 去 (qù)
 */

val bab10Stage4Part1Exercises = listOf(
    Exercise(
        id = "u10_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞机",
        targetPinyin = "fēijī",
        targetTranslation = "pesawat terbang",
        correctAnswer = "pesawat terbang",
        audioToSpeak = "飞机",
        pictureOptions = listOf(
            PictureOption("u10_s4_p1_p1_1", "pesawat terbang", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u10_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u10_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u10_s4_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u10_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "去",
        targetPinyin = "qù",
        targetTranslation = "pergi",
        correctAnswer = "pergi",
        audioToSpeak = "去",
        pictureOptions = listOf(
            PictureOption("u10_s4_p1_p2_1", "pergi", "", R.drawable.art_tour_travel, true),
            PictureOption("u10_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u10_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u10_s4_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u10_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s4_p1_q3_1", "飞机", "fēijī", "pesawat terbang"),
            MatchPairItem("u10_s4_p1_q3_2", "去", "qù", "pergi"),
            MatchPairItem("u10_s4_p1_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s4_p1_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesawat terbang",
        sentenceWithBlank = "飞机 (________)",
        targetHanzi = "飞机",
        targetPinyin = "fēijī",
        correctAnswer = "feiji",
        keyboardKeys = listOf("f", "e", "i", "j", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "飞机"
    ),
    Exercise(
        id = "u10_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pergi",
        sentenceWithBlank = "去 (________)",
        targetHanzi = "去",
        targetPinyin = "qù",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "去"
    ),
    Exercise(
        id = "u10_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 坐 飞机 回国",
        targetPinyin = "Wǒ zuò fēijī huíguó",
        targetTranslation = "Saya pulang ke tanah air naik pesawat.",
        options = listOf(
            "Saya pulang ke tanah air naik pesawat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya pulang ke tanah air naik pesawat.",
        audioToSpeak = "我坐飞机回国。"
    ),
    Exercise(
        id = "u10_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 你 去 哪儿",
        targetPinyin = "Zhōumò nǐ qù nǎr",
        targetTranslation = "Akhir pekan kamu pergi ke mana?",
        options = listOf(
            "Akhir pekan kamu pergi ke mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kamu pergi ke mana?",
        audioToSpeak = "周末你去哪儿。"
    ),
    Exercise(
        id = "u10_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 坐 飞机 回国",
        targetPinyin = "Wǒ zuò fēijī huíguó",
        targetTranslation = "Saya pulang ke tanah air naik pesawat.",
        sentenceWithBlank = "Saya pulang ke tanah air naik pesawat. (arti 飞机 = ________)",
        options = listOf("pesawat terbang", "kendaraan", "naik", "taksi"),
        correctAnswer = "pesawat terbang",
        audioToSpeak = "我坐飞机回国。"
    ),
    Exercise(
        id = "u10_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pulang ke tanah air naik pesawat.",
        targetHanzi = "我 坐 飞机 回国",
        targetPinyin = "Wǒ zuò fēijī huíguó",
        wordChips = listOf("我:Wǒ", "坐:zuò", "飞机:fēijī", "回国:huíguó"),
        correctAnswer = "我,坐,飞机,回国",
        illustrationRes = 0,
        audioToSpeak = "我坐飞机回国。"
    ),
    Exercise(
        id = "u10_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan kamu pergi ke mana?",
        targetHanzi = "周末 你 去 哪儿",
        targetPinyin = "Zhōumò nǐ qù nǎr",
        wordChips = listOf("周末:Zhōumò", "你:nǐ", "去:qù", "哪儿:nǎr"),
        correctAnswer = "周末,你,去,哪儿",
        audioToSpeak = "周末你去哪儿。"
    )
)

val bab10Stage4Part2Exercises = listOf(
    Exercise(
        id = "u10_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞机",
        targetPinyin = "fēijī",
        targetTranslation = "pesawat terbang",
        correctAnswer = "pesawat terbang",
        audioToSpeak = "飞机",
        pictureOptions = listOf(
            PictureOption("u10_s4_p2_p1_1", "pesawat terbang", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u10_s4_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u10_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u10_s4_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u10_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "去",
        targetPinyin = "qù",
        targetTranslation = "pergi",
        correctAnswer = "pergi",
        audioToSpeak = "去",
        pictureOptions = listOf(
            PictureOption("u10_s4_p2_p2_1", "pergi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u10_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u10_s4_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u10_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u10_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s4_p2_q3_1", "飞机", "fēijī", "pesawat terbang"),
            MatchPairItem("u10_s4_p2_q3_2", "去", "qù", "pergi"),
            MatchPairItem("u10_s4_p2_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s4_p2_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesawat terbang",
        sentenceWithBlank = "飞机 (________)",
        targetHanzi = "飞机",
        targetPinyin = "fēijī",
        correctAnswer = "feiji",
        keyboardKeys = listOf("f", "e", "i", "j", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "飞机"
    ),
    Exercise(
        id = "u10_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pergi",
        sentenceWithBlank = "去 (________)",
        targetHanzi = "去",
        targetPinyin = "qù",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "去"
    ),
    Exercise(
        id = "u10_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这趟 飞机 上午 九 点 起飞",
        targetPinyin = "Zhètàng fēijī shàngwǔ jiǔ diǎn qǐfēi",
        targetTranslation = "Pesawat ini lepas landas pukul sembilan pagi.",
        options = listOf(
            "Pesawat ini lepas landas pukul sembilan pagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesawat ini lepas landas pukul sembilan pagi.",
        audioToSpeak = "这趟飞机上午九点起飞。"
    ),
    Exercise(
        id = "u10_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 下午 我去 机场 接 朋友",
        targetPinyin = "Míngtiān xiàwǔ wǒqù jīchǎng jiē péngyou",
        targetTranslation = "Besok sore saya pergi ke bandara menjemput teman.",
        options = listOf(
            "Besok sore saya pergi ke bandara menjemput teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok sore saya pergi ke bandara menjemput teman.",
        audioToSpeak = "明天下午我去机场接朋友。"
    ),
    Exercise(
        id = "u10_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这趟 飞机 上午 九 点 起飞",
        targetPinyin = "Zhètàng fēijī shàngwǔ jiǔ diǎn qǐfēi",
        targetTranslation = "Pesawat ini lepas landas pukul sembilan pagi.",
        sentenceWithBlank = "Pesawat ini lepas landas pukul sembilan pagi. (arti 飞机 = ________)",
        options = listOf("pesawat terbang", "kendaraan", "naik", "taksi"),
        correctAnswer = "pesawat terbang",
        audioToSpeak = "这趟飞机上午九点起飞。"
    ),
    Exercise(
        id = "u10_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesawat ini lepas landas pukul sembilan pagi.",
        targetHanzi = "这趟 飞机 上午 九 点 起飞",
        targetPinyin = "Zhètàng fēijī shàngwǔ jiǔ diǎn qǐfēi",
        wordChips = listOf("这趟:Zhètàng", "飞机:fēijī", "上午:shàngwǔ", "九:jiǔ", "点:diǎn", "起飞:qǐfēi"),
        correctAnswer = "这趟,飞机,上午,九,点,起飞",
        illustrationRes = 0,
        audioToSpeak = "这趟飞机上午九点起飞。"
    ),
    Exercise(
        id = "u10_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok sore saya pergi ke bandara menjemput teman.",
        targetHanzi = "明天 下午 我去 机场 接 朋友",
        targetPinyin = "Míngtiān xiàwǔ wǒqù jīchǎng jiē péngyou",
        wordChips = listOf("明天:Míngtiān", "下午:xiàwǔ", "我去:wǒqù", "机场:jīchǎng", "接:jiē", "朋友:péngyou"),
        correctAnswer = "明天,下午,我去,机场,接,朋友",
        audioToSpeak = "明天下午我去机场接朋友。"
    )
)
