package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 3: Silakan & Permisi Tanya
 * Kosakata: 请 (qǐng), 请问 (qǐngwèn)
 */

val bab15Stage3Part1Exercises = listOf(
    Exercise(
        id = "u15_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "请",
        pinyinPrompt = "qǐng",
        audioText = "请",
        options = listOf(
            ExerciseOption(id = "u15_s3_p1_q1_o1", text = "silakan / tolong", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u15_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "silakan / tolong"
    ),
    Exercise(
        id = "u15_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "请问",
        pinyinPrompt = "qǐngwèn",
        audioText = "请问",
        options = listOf(
            ExerciseOption(id = "u15_s3_p1_q2_o1", text = "permisi tanya", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u15_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "permisi tanya"
    ),
    Exercise(
        id = "u15_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s3_p1_mp1", left = "请", leftPinyin = "qǐng", right = "silakan / tolong"),
            MatchPair(id = "u15_s3_p1_mp2", left = "请问", leftPinyin = "qǐngwèn", right = "permisi tanya"),
            MatchPair(id = "u15_s3_p1_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s3_p1_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "请",
        pinyinPrompt = "qǐng",
        audioText = "请",
        targetWord = "请",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g")
    ),
    Exercise(
        id = "u15_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "请问",
        pinyinPrompt = "qǐngwèn",
        audioText = "请问",
        targetWord = "请问",
        correctAnswer = "qingwen",
        keyboardKeys = listOf("q", "i", "n", "g", "w", "e", "n")
    ),
    Exercise(
        id = "u15_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 进 请 坐 喝茶",
        pinyinPrompt = "Qǐng jìn qǐng zuò hēchá",
        audioText = "请进请坐喝茶。",
        options = listOf(
            ExerciseOption(id = "u15_s3_p1_q6_o1", text = "Silakan masuk, silakan duduk minum teh.", isCorrect = true),
            ExerciseOption(id = "u15_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Silakan masuk, silakan duduk minum teh."
    ),
    Exercise(
        id = "u15_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 地铁站 怎么 走",
        pinyinPrompt = "Qǐngwèn dìtiězhàn zěnme zǒu",
        audioText = "请问地铁站怎么走。",
        options = listOf(
            ExerciseOption(id = "u15_s3_p1_q7_o1", text = "Permisi, bagaimana jalan ke stasiun MRT?", isCorrect = true),
            ExerciseOption(id = "u15_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, bagaimana jalan ke stasiun MRT?"
    ),
    Exercise(
        id = "u15_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Silakan masuk, silakan duduk minum teh.\" (arti 请 = ________)",
        hanziPrompt = "请 进 请 坐 喝茶",
        pinyinPrompt = "Qǐng jìn qǐng zuò hēchá",
        audioText = "请进请坐喝茶。",
        options = listOf(
            ExerciseOption(id = "u15_s3_p1_q8_o1", text = "silakan", isCorrect = true),
            ExerciseOption(id = "u15_s3_p1_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s3_p1_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "silakan"
    ),
    Exercise(
        id = "u15_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Silakan masuk, silakan duduk minum teh.",
        audioText = "请进请坐喝茶。",
        wordChips = listOf(
            WordChip(id = "u15_s3_p1_q9_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u15_s3_p1_q9_c2", hanzi = "进", pinyin = "jìn"),
            WordChip(id = "u15_s3_p1_q9_c3", hanzi = "请", pinyin = "qǐng"),
            WordChip(id = "u15_s3_p1_q9_c4", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u15_s3_p1_q9_c5", hanzi = "喝茶", pinyin = "hēchá")
        ),
        correctOrder = listOf("请", "进", "请", "坐", "喝茶"),
        correctAnswer = "请进请坐喝茶"
    ),
    Exercise(
        id = "u15_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permisi, bagaimana jalan ke stasiun MRT?",
        audioText = "请问地铁站怎么走。",
        wordChips = listOf(
            WordChip(id = "u15_s3_p1_q10_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u15_s3_p1_q10_c2", hanzi = "地铁站", pinyin = "dìtiězhàn"),
            WordChip(id = "u15_s3_p1_q10_c3", hanzi = "怎么", pinyin = "zěnme"),
            WordChip(id = "u15_s3_p1_q10_c4", hanzi = "走", pinyin = "zǒu")
        ),
        correctOrder = listOf("请问", "地铁站", "怎么", "走"),
        correctAnswer = "请问地铁站怎么走"
    )
)

val bab15Stage3Part2Exercises = listOf(
    Exercise(
        id = "u15_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "请",
        pinyinPrompt = "qǐng",
        audioText = "请",
        options = listOf(
            ExerciseOption(id = "u15_s3_p2_q1_o1", text = "silakan / tolong", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u15_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "silakan / tolong"
    ),
    Exercise(
        id = "u15_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "请问",
        pinyinPrompt = "qǐngwèn",
        audioText = "请问",
        options = listOf(
            ExerciseOption(id = "u15_s3_p2_q2_o1", text = "permisi tanya", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u15_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "permisi tanya"
    ),
    Exercise(
        id = "u15_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s3_p2_mp1", left = "请", leftPinyin = "qǐng", right = "silakan / tolong"),
            MatchPair(id = "u15_s3_p2_mp2", left = "请问", leftPinyin = "qǐngwèn", right = "permisi tanya"),
            MatchPair(id = "u15_s3_p2_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s3_p2_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "请",
        pinyinPrompt = "qǐng",
        audioText = "请",
        targetWord = "请",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g")
    ),
    Exercise(
        id = "u15_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "请问",
        pinyinPrompt = "qǐngwèn",
        audioText = "请问",
        targetWord = "请问",
        correctAnswer = "qingwen",
        keyboardKeys = listOf("q", "i", "n", "g", "w", "e", "n")
    ),
    Exercise(
        id = "u15_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 我请 你吃 午饭 别 客气",
        pinyinPrompt = "Jīntiān wǒqǐng nǐchī wǔfàn bié kèqi",
        audioText = "今天我请你吃午饭别客气。",
        options = listOf(
            ExerciseOption(id = "u15_s3_p2_q6_o1", text = "Hari ini saya traktir kamu makan siang, jangan sungkan.", isCorrect = true),
            ExerciseOption(id = "u15_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini saya traktir kamu makan siang, jangan sungkan."
    ),
    Exercise(
        id = "u15_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 这趟 公交车 到 火车站 吗",
        pinyinPrompt = "Qǐngwèn zhètàng gōngjiāochē dào huǒchēzhàn ma",
        audioText = "请问这趟公交车到火车站吗。",
        options = listOf(
            ExerciseOption(id = "u15_s3_p2_q7_o1", text = "Permisi, apakah bus ini sampai ke stasiun kereta?", isCorrect = true),
            ExerciseOption(id = "u15_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, apakah bus ini sampai ke stasiun kereta?"
    ),
    Exercise(
        id = "u15_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Hari ini saya traktir kamu makan siang, jangan sungkan.\" (arti 请 = ________)",
        hanziPrompt = "今天 我请 你吃 午饭 别 客气",
        pinyinPrompt = "Jīntiān wǒqǐng nǐchī wǔfàn bié kèqi",
        audioText = "今天我请你吃午饭别客气。",
        options = listOf(
            ExerciseOption(id = "u15_s3_p2_q8_o1", text = "silakan", isCorrect = true),
            ExerciseOption(id = "u15_s3_p2_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s3_p2_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "silakan"
    ),
    Exercise(
        id = "u15_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Hari ini saya traktir kamu makan siang, jangan sungkan.",
        audioText = "今天我请你吃午饭别客气。",
        wordChips = listOf(
            WordChip(id = "u15_s3_p2_q9_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u15_s3_p2_q9_c2", hanzi = "我请", pinyin = "wǒqǐng"),
            WordChip(id = "u15_s3_p2_q9_c3", hanzi = "你吃", pinyin = "nǐchī"),
            WordChip(id = "u15_s3_p2_q9_c4", hanzi = "午饭", pinyin = "wǔfàn"),
            WordChip(id = "u15_s3_p2_q9_c5", hanzi = "别", pinyin = "bié"),
            WordChip(id = "u15_s3_p2_q9_c6", hanzi = "客气", pinyin = "kèqi")
        ),
        correctOrder = listOf("今天", "我请", "你吃", "午饭", "别", "客气"),
        correctAnswer = "今天我请你吃午饭别客气"
    ),
    Exercise(
        id = "u15_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permisi, apakah bus ini sampai ke stasiun kereta?",
        audioText = "请问这趟公交车到火车站吗。",
        wordChips = listOf(
            WordChip(id = "u15_s3_p2_q10_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u15_s3_p2_q10_c2", hanzi = "这趟", pinyin = "zhètàng"),
            WordChip(id = "u15_s3_p2_q10_c3", hanzi = "公交车", pinyin = "gōngjiāochē"),
            WordChip(id = "u15_s3_p2_q10_c4", hanzi = "到", pinyin = "dào"),
            WordChip(id = "u15_s3_p2_q10_c5", hanzi = "火车站", pinyin = "huǒchēzhàn"),
            WordChip(id = "u15_s3_p2_q10_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("请问", "这趟", "公交车", "到", "火车站", "吗"),
        correctAnswer = "请问这趟公交车到火车站吗"
    )
)
