package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 3: Sore & Malam Hari
 * Kosakata: 下午 (xiàwǔ), 晚上 (wǎnshang)
 */

val bab5Stage3Part1Exercises = listOf(
    Exercise(
        id = "u5_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下午",
        pinyinPrompt = "xiàwǔ",
        audioText = "下午",
        options = listOf(
            ExerciseOption(id = "u5_s3_p1_q1_o1", text = "sore hari", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u5_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sore hari"
    ),
    Exercise(
        id = "u5_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "晚上",
        pinyinPrompt = "wǎnshang",
        audioText = "晚上",
        options = listOf(
            ExerciseOption(id = "u5_s3_p1_q2_o1", text = "malam hari", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u5_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "malam hari"
    ),
    Exercise(
        id = "u5_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s3_p1_mp1", left = "下午", leftPinyin = "xiàwǔ", right = "sore hari"),
            MatchPair(id = "u5_s3_p1_mp2", left = "晚上", leftPinyin = "wǎnshang", right = "malam hari"),
            MatchPair(id = "u5_s3_p1_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s3_p1_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下午",
        pinyinPrompt = "xiàwǔ",
        audioText = "下午",
        targetWord = "下午",
        correctAnswer = "xiawu",
        keyboardKeys = listOf("x", "i", "a", "w", "u")
    ),
    Exercise(
        id = "u5_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "晚上",
        pinyinPrompt = "wǎnshang",
        audioText = "晚上",
        targetWord = "晚上",
        correctAnswer = "wanshang",
        keyboardKeys = listOf("w", "a", "n", "s", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u5_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下午 我 去 图书馆",
        pinyinPrompt = "Xiàwǔ wǒ qù túshūguǎn",
        audioText = "下午我去图书馆。",
        options = listOf(
            ExerciseOption(id = "u5_s3_p1_q6_o1", text = "Sore ini saya pergi ke perpustakaan.", isCorrect = true),
            ExerciseOption(id = "u5_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sore ini saya pergi ke perpustakaan."
    ),
    Exercise(
        id = "u5_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "晚上 好吃 饭 了 吗",
        pinyinPrompt = "Wǎnshang hǎochī fàn le ma",
        audioText = "晚上好吃饭了吗。",
        options = listOf(
            ExerciseOption(id = "u5_s3_p1_q7_o1", text = "Selamat malam, sudah makan?", isCorrect = true),
            ExerciseOption(id = "u5_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Selamat malam, sudah makan?"
    ),
    Exercise(
        id = "u5_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sore ini saya pergi ke perpustakaan.\" (arti 下午 = ________)",
        hanziPrompt = "下午 我 去 图书馆",
        pinyinPrompt = "Xiàwǔ wǒ qù túshūguǎn",
        audioText = "下午我去图书馆。",
        options = listOf(
            ExerciseOption(id = "u5_s3_p1_q8_o1", text = "sore hari", isCorrect = true),
            ExerciseOption(id = "u5_s3_p1_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s3_p1_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "sore hari"
    ),
    Exercise(
        id = "u5_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sore ini saya pergi ke perpustakaan.",
        audioText = "下午我去图书馆。",
        wordChips = listOf(
            WordChip(id = "u5_s3_p1_q9_c1", hanzi = "下午", pinyin = "Xiàwǔ"),
            WordChip(id = "u5_s3_p1_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u5_s3_p1_q9_c3", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u5_s3_p1_q9_c4", hanzi = "图书馆", pinyin = "túshūguǎn")
        ),
        correctOrder = listOf("下午", "我", "去", "图书馆"),
        correctAnswer = "下午我去图书馆"
    ),
    Exercise(
        id = "u5_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Selamat malam, sudah makan?",
        audioText = "晚上好吃饭了吗。",
        wordChips = listOf(
            WordChip(id = "u5_s3_p1_q10_c1", hanzi = "晚上", pinyin = "Wǎnshang"),
            WordChip(id = "u5_s3_p1_q10_c2", hanzi = "好吃", pinyin = "hǎochī"),
            WordChip(id = "u5_s3_p1_q10_c3", hanzi = "饭", pinyin = "fàn"),
            WordChip(id = "u5_s3_p1_q10_c4", hanzi = "了", pinyin = "le"),
            WordChip(id = "u5_s3_p1_q10_c5", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("晚上", "好吃", "饭", "了", "吗"),
        correctAnswer = "晚上好吃饭了吗"
    )
)

val bab5Stage3Part2Exercises = listOf(
    Exercise(
        id = "u5_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下午",
        pinyinPrompt = "xiàwǔ",
        audioText = "下午",
        options = listOf(
            ExerciseOption(id = "u5_s3_p2_q1_o1", text = "sore hari", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u5_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sore hari"
    ),
    Exercise(
        id = "u5_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "晚上",
        pinyinPrompt = "wǎnshang",
        audioText = "晚上",
        options = listOf(
            ExerciseOption(id = "u5_s3_p2_q2_o1", text = "malam hari", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u5_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "malam hari"
    ),
    Exercise(
        id = "u5_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s3_p2_mp1", left = "下午", leftPinyin = "xiàwǔ", right = "sore hari"),
            MatchPair(id = "u5_s3_p2_mp2", left = "晚上", leftPinyin = "wǎnshang", right = "malam hari"),
            MatchPair(id = "u5_s3_p2_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s3_p2_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下午",
        pinyinPrompt = "xiàwǔ",
        audioText = "下午",
        targetWord = "下午",
        correctAnswer = "xiawu",
        keyboardKeys = listOf("x", "i", "a", "w", "u")
    ),
    Exercise(
        id = "u5_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "晚上",
        pinyinPrompt = "wǎnshang",
        audioText = "晚上",
        targetWord = "晚上",
        correctAnswer = "wanshang",
        keyboardKeys = listOf("w", "a", "n", "s", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u5_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下午 四点 我们 去 打 篮球",
        pinyinPrompt = "Xiàwǔ sìdiǎn wǒmen qù dǎ lánqiú",
        audioText = "下午四点我们去打篮球。",
        options = listOf(
            ExerciseOption(id = "u5_s3_p2_q6_o1", text = "Pukul empat sore kita pergi main basket.", isCorrect = true),
            ExerciseOption(id = "u5_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Pukul empat sore kita pergi main basket."
    ),
    Exercise(
        id = "u5_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "晚上 公园 里很 凉快 适合 散步",
        pinyinPrompt = "Wǎnshang gōngyuán lǐhěn liángkuai shìhé sànbù",
        audioText = "晚上公园里很凉快适合散步。",
        options = listOf(
            ExerciseOption(id = "u5_s3_p2_q7_o1", text = "Malam hari di taman sangat sejuk, cocok untuk jalan santai.", isCorrect = true),
            ExerciseOption(id = "u5_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Malam hari di taman sangat sejuk, cocok untuk jalan santai."
    ),
    Exercise(
        id = "u5_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Pukul empat sore kita pergi main basket.\" (arti 下午 = ________)",
        hanziPrompt = "下午 四点 我们 去 打 篮球",
        pinyinPrompt = "Xiàwǔ sìdiǎn wǒmen qù dǎ lánqiú",
        audioText = "下午四点我们去打篮球。",
        options = listOf(
            ExerciseOption(id = "u5_s3_p2_q8_o1", text = "sore hari", isCorrect = true),
            ExerciseOption(id = "u5_s3_p2_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s3_p2_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "sore hari"
    ),
    Exercise(
        id = "u5_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Pukul empat sore kita pergi main basket.",
        audioText = "下午四点我们去打篮球。",
        wordChips = listOf(
            WordChip(id = "u5_s3_p2_q9_c1", hanzi = "下午", pinyin = "Xiàwǔ"),
            WordChip(id = "u5_s3_p2_q9_c2", hanzi = "四点", pinyin = "sìdiǎn"),
            WordChip(id = "u5_s3_p2_q9_c3", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u5_s3_p2_q9_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u5_s3_p2_q9_c5", hanzi = "打", pinyin = "dǎ"),
            WordChip(id = "u5_s3_p2_q9_c6", hanzi = "篮球", pinyin = "lánqiú")
        ),
        correctOrder = listOf("下午", "四点", "我们", "去", "打", "篮球"),
        correctAnswer = "下午四点我们去打篮球"
    ),
    Exercise(
        id = "u5_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Malam hari di taman sangat sejuk, cocok untuk jalan santai.",
        audioText = "晚上公园里很凉快适合散步。",
        wordChips = listOf(
            WordChip(id = "u5_s3_p2_q10_c1", hanzi = "晚上", pinyin = "Wǎnshang"),
            WordChip(id = "u5_s3_p2_q10_c2", hanzi = "公园", pinyin = "gōngyuán"),
            WordChip(id = "u5_s3_p2_q10_c3", hanzi = "里很", pinyin = "lǐhěn"),
            WordChip(id = "u5_s3_p2_q10_c4", hanzi = "凉快", pinyin = "liángkuai"),
            WordChip(id = "u5_s3_p2_q10_c5", hanzi = "适合", pinyin = "shìhé"),
            WordChip(id = "u5_s3_p2_q10_c6", hanzi = "散步", pinyin = "sànbù")
        ),
        correctOrder = listOf("晚上", "公园", "里很", "凉快", "适合", "散步"),
        correctAnswer = "晚上公园里很凉快适合散步"
    )
)
