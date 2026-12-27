package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 6: Tetangga, Teman Online & Sekamar
 * Kosakata: 邻居 (línjū), 网友 (wǎngyǒu), 室友 (shìyǒu)
 */

val bab2Stage6Part1Exercises = listOf(
    Exercise(
        id = "u2_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "邻居",
        pinyinPrompt = "línjū",
        audioText = "邻居",
        options = listOf(
            ExerciseOption(id = "u2_s6_p1_q1_o1", text = "tetangga", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tetangga"
    ),
    Exercise(
        id = "u2_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "网友",
        pinyinPrompt = "wǎngyǒu",
        audioText = "网友",
        options = listOf(
            ExerciseOption(id = "u2_s6_p1_q2_o1", text = "teman internet", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "teman internet"
    ),
    Exercise(
        id = "u2_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s6_p1_mp1", left = "邻居", leftPinyin = "línjū", right = "tetangga"),
            MatchPair(id = "u2_s6_p1_mp2", left = "网友", leftPinyin = "wǎngyǒu", right = "teman internet"),
            MatchPair(id = "u2_s6_p1_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s6_p1_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "邻居",
        pinyinPrompt = "línjū",
        audioText = "邻居",
        targetWord = "邻居",
        correctAnswer = "linju",
        keyboardKeys = listOf("l", "i", "n", "j", "u")
    ),
    Exercise(
        id = "u2_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "网友",
        pinyinPrompt = "wǎngyǒu",
        audioText = "网友",
        targetWord = "网友",
        correctAnswer = "wangyou",
        keyboardKeys = listOf("w", "a", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 邻居 很 热情",
        pinyinPrompt = "Wǒmen línjū hěn rèqíng",
        audioText = "我们邻居很热情。",
        options = listOf(
            ExerciseOption(id = "u2_s6_p1_q6_o1", text = "Tetangga kami sangat ramah.", isCorrect = true),
            ExerciseOption(id = "u2_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tetangga kami sangat ramah."
    ),
    Exercise(
        id = "u2_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 室友 是 中国人",
        pinyinPrompt = "Wǒ shìyǒu shì Zhōngguórén",
        audioText = "我室友是中国人。",
        options = listOf(
            ExerciseOption(id = "u2_s6_p1_q7_o1", text = "Teman sekamar saya orang Tiongkok.", isCorrect = true),
            ExerciseOption(id = "u2_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Teman sekamar saya orang Tiongkok."
    ),
    Exercise(
        id = "u2_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tetangga kami sangat ramah.\" (arti 邻居 = ________)",
        hanziPrompt = "我们 邻居 很 热情",
        pinyinPrompt = "Wǒmen línjū hěn rèqíng",
        audioText = "我们邻居很热情。",
        options = listOf(
            ExerciseOption(id = "u2_s6_p1_q8_o1", text = "tetangga", isCorrect = true),
            ExerciseOption(id = "u2_s6_p1_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s6_p1_q8_o4", text = "akhiran jamak", isCorrect = false)
        ),
        correctAnswer = "tetangga"
    ),
    Exercise(
        id = "u2_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tetangga kami sangat ramah.",
        audioText = "我们邻居很热情。",
        wordChips = listOf(
            WordChip(id = "u2_s6_p1_q9_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u2_s6_p1_q9_c2", hanzi = "邻居", pinyin = "línjū"),
            WordChip(id = "u2_s6_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u2_s6_p1_q9_c4", hanzi = "热情", pinyin = "rèqíng")
        ),
        correctOrder = listOf("我们", "邻居", "很", "热情"),
        correctAnswer = "我们邻居很热情"
    ),
    Exercise(
        id = "u2_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Teman sekamar saya orang Tiongkok.",
        audioText = "我室友是中国人。",
        wordChips = listOf(
            WordChip(id = "u2_s6_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u2_s6_p1_q10_c2", hanzi = "室友", pinyin = "shìyǒu"),
            WordChip(id = "u2_s6_p1_q10_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s6_p1_q10_c4", hanzi = "中国人", pinyin = "Zhōngguórén")
        ),
        correctOrder = listOf("我", "室友", "是", "中国人"),
        correctAnswer = "我室友是中国人"
    )
)

val bab2Stage6Part2Exercises = listOf(
    Exercise(
        id = "u2_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "网友",
        pinyinPrompt = "wǎngyǒu",
        audioText = "网友",
        options = listOf(
            ExerciseOption(id = "u2_s6_p2_q1_o1", text = "teman internet", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "teman internet"
    ),
    Exercise(
        id = "u2_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "室友",
        pinyinPrompt = "shìyǒu",
        audioText = "室友",
        options = listOf(
            ExerciseOption(id = "u2_s6_p2_q2_o1", text = "teman sekamar", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "teman sekamar"
    ),
    Exercise(
        id = "u2_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s6_p2_mp1", left = "网友", leftPinyin = "wǎngyǒu", right = "teman internet"),
            MatchPair(id = "u2_s6_p2_mp2", left = "室友", leftPinyin = "shìyǒu", right = "teman sekamar"),
            MatchPair(id = "u2_s6_p2_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s6_p2_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "网友",
        pinyinPrompt = "wǎngyǒu",
        audioText = "网友",
        targetWord = "网友",
        correctAnswer = "wangyou",
        keyboardKeys = listOf("w", "a", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "室友",
        pinyinPrompt = "shìyǒu",
        audioText = "室友",
        targetWord = "室友",
        correctAnswer = "shiyou",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这位 网友 经常 帮我 练 中文",
        pinyinPrompt = "Zhèwèi wǎngyǒu jīngcháng bāngwǒ liàn Zhōngwén",
        audioText = "这位网友经常帮我练中文。",
        options = listOf(
            ExerciseOption(id = "u2_s6_p2_q6_o1", text = "Teman online ini sering membantu saya berlatih Mandarin.", isCorrect = true),
            ExerciseOption(id = "u2_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Teman online ini sering membantu saya berlatih Mandarin."
    ),
    Exercise(
        id = "u2_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我的 室友 和 邻居 都很 友好",
        pinyinPrompt = "Wǒde shìyǒu hé línjū dōuhěn yǒuhǎo",
        audioText = "我的室友和邻居都很友好。",
        options = listOf(
            ExerciseOption(id = "u2_s6_p2_q7_o1", text = "Teman sekamar dan tetangga saya semuanya sangat ramah.", isCorrect = true),
            ExerciseOption(id = "u2_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Teman sekamar dan tetangga saya semuanya sangat ramah."
    ),
    Exercise(
        id = "u2_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Teman online ini sering membantu saya berlatih Mandarin.\" (arti 网友 = ________)",
        hanziPrompt = "这位 网友 经常 帮我 练 中文",
        pinyinPrompt = "Zhèwèi wǎngyǒu jīngcháng bāngwǒ liàn Zhōngwén",
        audioText = "这位网友经常帮我练中文。",
        options = listOf(
            ExerciseOption(id = "u2_s6_p2_q8_o1", text = "teman internet", isCorrect = true),
            ExerciseOption(id = "u2_s6_p2_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s6_p2_q8_o4", text = "akhiran jamak", isCorrect = false)
        ),
        correctAnswer = "teman internet"
    ),
    Exercise(
        id = "u2_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Teman online ini sering membantu saya berlatih Mandarin.",
        audioText = "这位网友经常帮我练中文。",
        wordChips = listOf(
            WordChip(id = "u2_s6_p2_q9_c1", hanzi = "这位", pinyin = "Zhèwèi"),
            WordChip(id = "u2_s6_p2_q9_c2", hanzi = "网友", pinyin = "wǎngyǒu"),
            WordChip(id = "u2_s6_p2_q9_c3", hanzi = "经常", pinyin = "jīngcháng"),
            WordChip(id = "u2_s6_p2_q9_c4", hanzi = "帮我", pinyin = "bāngwǒ"),
            WordChip(id = "u2_s6_p2_q9_c5", hanzi = "练", pinyin = "liàn"),
            WordChip(id = "u2_s6_p2_q9_c6", hanzi = "中文", pinyin = "Zhōngwén")
        ),
        correctOrder = listOf("这位", "网友", "经常", "帮我", "练", "中文"),
        correctAnswer = "这位网友经常帮我练中文"
    ),
    Exercise(
        id = "u2_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Teman sekamar dan tetangga saya semuanya sangat ramah.",
        audioText = "我的室友和邻居都很友好。",
        wordChips = listOf(
            WordChip(id = "u2_s6_p2_q10_c1", hanzi = "我的", pinyin = "Wǒde"),
            WordChip(id = "u2_s6_p2_q10_c2", hanzi = "室友", pinyin = "shìyǒu"),
            WordChip(id = "u2_s6_p2_q10_c3", hanzi = "和", pinyin = "hé"),
            WordChip(id = "u2_s6_p2_q10_c4", hanzi = "邻居", pinyin = "línjū"),
            WordChip(id = "u2_s6_p2_q10_c5", hanzi = "都很", pinyin = "dōuhěn"),
            WordChip(id = "u2_s6_p2_q10_c6", hanzi = "友好", pinyin = "yǒuhǎo")
        ),
        correctOrder = listOf("我的", "室友", "和", "邻居", "都很", "友好"),
        correctAnswer = "我的室友和邻居都很友好"
    )
)
