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
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "飞机",
        pinyinPrompt = "fēijī",
        audioText = "飞机",
        options = listOf(
            ExerciseOption(id = "u10_s4_p1_q1_o1", text = "pesawat terbang", imageRes = R.drawable.art_tour_flight_ticket, isCorrect = true),
            ExerciseOption(id = "u10_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pesawat terbang"
    ),
    Exercise(
        id = "u10_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "去",
        pinyinPrompt = "qù",
        audioText = "去",
        options = listOf(
            ExerciseOption(id = "u10_s4_p1_q2_o1", text = "pergi", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u10_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pergi"
    ),
    Exercise(
        id = "u10_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s4_p1_mp1", left = "飞机", leftPinyin = "fēijī", right = "pesawat terbang"),
            MatchPair(id = "u10_s4_p1_mp2", left = "去", leftPinyin = "qù", right = "pergi"),
            MatchPair(id = "u10_s4_p1_mp3", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s4_p1_mp4", left = "坐", leftPinyin = "zuò", right = "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "飞机",
        pinyinPrompt = "fēijī",
        audioText = "飞机",
        targetWord = "飞机",
        correctAnswer = "feiji",
        keyboardKeys = listOf("f", "e", "i", "j", "i")
    ),
    Exercise(
        id = "u10_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "去",
        pinyinPrompt = "qù",
        audioText = "去",
        targetWord = "去",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u")
    ),
    Exercise(
        id = "u10_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 坐 飞机 回国",
        pinyinPrompt = "Wǒ zuò fēijī huíguó",
        audioText = "我坐飞机回国。",
        options = listOf(
            ExerciseOption(id = "u10_s4_p1_q6_o1", text = "Saya pulang ke tanah air naik pesawat.", isCorrect = true),
            ExerciseOption(id = "u10_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya pulang ke tanah air naik pesawat."
    ),
    Exercise(
        id = "u10_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末 你 去 哪儿",
        pinyinPrompt = "Zhōumò nǐ qù nǎr",
        audioText = "周末你去哪儿。",
        options = listOf(
            ExerciseOption(id = "u10_s4_p1_q7_o1", text = "Akhir pekan kamu pergi ke mana?", isCorrect = true),
            ExerciseOption(id = "u10_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan kamu pergi ke mana?"
    ),
    Exercise(
        id = "u10_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya pulang ke tanah air naik pesawat.\" (arti 飞机 = ________)",
        hanziPrompt = "我 坐 飞机 回国",
        pinyinPrompt = "Wǒ zuò fēijī huíguó",
        audioText = "我坐飞机回国。",
        options = listOf(
            ExerciseOption(id = "u10_s4_p1_q8_o1", text = "pesawat terbang", isCorrect = true),
            ExerciseOption(id = "u10_s4_p1_q8_o2", text = "kendaraan", isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q8_o3", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s4_p1_q8_o4", text = "taksi", isCorrect = false)
        ),
        correctAnswer = "pesawat terbang"
    ),
    Exercise(
        id = "u10_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya pulang ke tanah air naik pesawat.",
        audioText = "我坐飞机回国。",
        wordChips = listOf(
            WordChip(id = "u10_s4_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u10_s4_p1_q9_c2", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u10_s4_p1_q9_c3", hanzi = "飞机", pinyin = "fēijī"),
            WordChip(id = "u10_s4_p1_q9_c4", hanzi = "回国", pinyin = "huíguó")
        ),
        correctOrder = listOf("我", "坐", "飞机", "回国"),
        correctAnswer = "我坐飞机回国"
    ),
    Exercise(
        id = "u10_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Akhir pekan kamu pergi ke mana?",
        audioText = "周末你去哪儿。",
        wordChips = listOf(
            WordChip(id = "u10_s4_p1_q10_c1", hanzi = "周末", pinyin = "Zhōumò"),
            WordChip(id = "u10_s4_p1_q10_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u10_s4_p1_q10_c3", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u10_s4_p1_q10_c4", hanzi = "哪儿", pinyin = "nǎr")
        ),
        correctOrder = listOf("周末", "你", "去", "哪儿"),
        correctAnswer = "周末你去哪儿"
    )
)

val bab10Stage4Part2Exercises = listOf(
    Exercise(
        id = "u10_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "飞机",
        pinyinPrompt = "fēijī",
        audioText = "飞机",
        options = listOf(
            ExerciseOption(id = "u10_s4_p2_q1_o1", text = "pesawat terbang", imageRes = R.drawable.art_tour_flight_ticket, isCorrect = true),
            ExerciseOption(id = "u10_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pesawat terbang"
    ),
    Exercise(
        id = "u10_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "去",
        pinyinPrompt = "qù",
        audioText = "去",
        options = listOf(
            ExerciseOption(id = "u10_s4_p2_q2_o1", text = "pergi", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u10_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pergi"
    ),
    Exercise(
        id = "u10_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s4_p2_mp1", left = "飞机", leftPinyin = "fēijī", right = "pesawat terbang"),
            MatchPair(id = "u10_s4_p2_mp2", left = "去", leftPinyin = "qù", right = "pergi"),
            MatchPair(id = "u10_s4_p2_mp3", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s4_p2_mp4", left = "坐", leftPinyin = "zuò", right = "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "飞机",
        pinyinPrompt = "fēijī",
        audioText = "飞机",
        targetWord = "飞机",
        correctAnswer = "feiji",
        keyboardKeys = listOf("f", "e", "i", "j", "i")
    ),
    Exercise(
        id = "u10_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "去",
        pinyinPrompt = "qù",
        audioText = "去",
        targetWord = "去",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u")
    ),
    Exercise(
        id = "u10_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这趟 飞机 上午 九 点 起飞",
        pinyinPrompt = "Zhètàng fēijī shàngwǔ jiǔ diǎn qǐfēi",
        audioText = "这趟飞机上午九点起飞。",
        options = listOf(
            ExerciseOption(id = "u10_s4_p2_q6_o1", text = "Pesawat ini lepas landas pukul sembilan pagi.", isCorrect = true),
            ExerciseOption(id = "u10_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Pesawat ini lepas landas pukul sembilan pagi."
    ),
    Exercise(
        id = "u10_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "明天 下午 我去 机场 接 朋友",
        pinyinPrompt = "Míngtiān xiàwǔ wǒqù jīchǎng jiē péngyou",
        audioText = "明天下午我去机场接朋友。",
        options = listOf(
            ExerciseOption(id = "u10_s4_p2_q7_o1", text = "Besok sore saya pergi ke bandara menjemput teman.", isCorrect = true),
            ExerciseOption(id = "u10_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok sore saya pergi ke bandara menjemput teman."
    ),
    Exercise(
        id = "u10_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Pesawat ini lepas landas pukul sembilan pagi.\" (arti 飞机 = ________)",
        hanziPrompt = "这趟 飞机 上午 九 点 起飞",
        pinyinPrompt = "Zhètàng fēijī shàngwǔ jiǔ diǎn qǐfēi",
        audioText = "这趟飞机上午九点起飞。",
        options = listOf(
            ExerciseOption(id = "u10_s4_p2_q8_o1", text = "pesawat terbang", isCorrect = true),
            ExerciseOption(id = "u10_s4_p2_q8_o2", text = "kendaraan", isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q8_o3", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s4_p2_q8_o4", text = "taksi", isCorrect = false)
        ),
        correctAnswer = "pesawat terbang"
    ),
    Exercise(
        id = "u10_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Pesawat ini lepas landas pukul sembilan pagi.",
        audioText = "这趟飞机上午九点起飞。",
        wordChips = listOf(
            WordChip(id = "u10_s4_p2_q9_c1", hanzi = "这趟", pinyin = "Zhètàng"),
            WordChip(id = "u10_s4_p2_q9_c2", hanzi = "飞机", pinyin = "fēijī"),
            WordChip(id = "u10_s4_p2_q9_c3", hanzi = "上午", pinyin = "shàngwǔ"),
            WordChip(id = "u10_s4_p2_q9_c4", hanzi = "九", pinyin = "jiǔ"),
            WordChip(id = "u10_s4_p2_q9_c5", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u10_s4_p2_q9_c6", hanzi = "起飞", pinyin = "qǐfēi")
        ),
        correctOrder = listOf("这趟", "飞机", "上午", "九", "点", "起飞"),
        correctAnswer = "这趟飞机上午九点起飞"
    ),
    Exercise(
        id = "u10_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Besok sore saya pergi ke bandara menjemput teman.",
        audioText = "明天下午我去机场接朋友。",
        wordChips = listOf(
            WordChip(id = "u10_s4_p2_q10_c1", hanzi = "明天", pinyin = "Míngtiān"),
            WordChip(id = "u10_s4_p2_q10_c2", hanzi = "下午", pinyin = "xiàwǔ"),
            WordChip(id = "u10_s4_p2_q10_c3", hanzi = "我去", pinyin = "wǒqù"),
            WordChip(id = "u10_s4_p2_q10_c4", hanzi = "机场", pinyin = "jīchǎng"),
            WordChip(id = "u10_s4_p2_q10_c5", hanzi = "接", pinyin = "jiē"),
            WordChip(id = "u10_s4_p2_q10_c6", hanzi = "朋友", pinyin = "péngyou")
        ),
        correctOrder = listOf("明天", "下午", "我去", "机场", "接", "朋友"),
        correctAnswer = "明天下午我去机场接朋友"
    )
)
