package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 5: Di Sini
 * Kosakata: 这儿 (zhèr), 这里 (zhèlǐ)
 */

val bab9Stage5Part1Exercises = listOf(
    Exercise(
        id = "u9_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这儿",
        pinyinPrompt = "zhèr",
        audioText = "这儿",
        options = listOf(
            ExerciseOption(id = "u9_s5_p1_q1_o1", text = "di sini (lisan)", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u9_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di sini (lisan)"
    ),
    Exercise(
        id = "u9_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这里",
        pinyinPrompt = "zhèlǐ",
        audioText = "这里",
        options = listOf(
            ExerciseOption(id = "u9_s5_p1_q2_o1", text = "di sini", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u9_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di sini"
    ),
    Exercise(
        id = "u9_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s5_p1_mp1", left = "这儿", leftPinyin = "zhèr", right = "di sini (lisan)"),
            MatchPair(id = "u9_s5_p1_mp2", left = "这里", leftPinyin = "zhèlǐ", right = "di sini"),
            MatchPair(id = "u9_s5_p1_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s5_p1_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这儿",
        pinyinPrompt = "zhèr",
        audioText = "这儿",
        targetWord = "这儿",
        correctAnswer = "zher",
        keyboardKeys = listOf("z", "h", "e", "r")
    ),
    Exercise(
        id = "u9_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这里",
        pinyinPrompt = "zhèlǐ",
        audioText = "这里",
        targetWord = "这里",
        correctAnswer = "zheli",
        keyboardKeys = listOf("z", "h", "e", "l", "i")
    ),
    Exercise(
        id = "u9_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 坐 在 这儿",
        pinyinPrompt = "Qǐng zuò zài zhèr",
        audioText = "请坐在这儿。",
        options = listOf(
            ExerciseOption(id = "u9_s5_p1_q6_o1", text = "Silakan duduk di sini.", isCorrect = true),
            ExerciseOption(id = "u9_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Silakan duduk di sini."
    ),
    Exercise(
        id = "u9_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这里 环境 真 安静",
        pinyinPrompt = "Zhèlǐ huánjìng zhēn ānjìng",
        audioText = "这里环境真安静。",
        options = listOf(
            ExerciseOption(id = "u9_s5_p1_q7_o1", text = "Lingkungan di sini benar-benar tenang.", isCorrect = true),
            ExerciseOption(id = "u9_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Lingkungan di sini benar-benar tenang."
    ),
    Exercise(
        id = "u9_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Silakan duduk di sini.\" (arti 这儿 = ________)",
        hanziPrompt = "请 坐 在 这儿",
        pinyinPrompt = "Qǐng zuò zài zhèr",
        audioText = "请坐在这儿。",
        options = listOf(
            ExerciseOption(id = "u9_s5_p1_q8_o1", text = "di sini (lisan)", isCorrect = true),
            ExerciseOption(id = "u9_s5_p1_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s5_p1_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "di sini (lisan)"
    ),
    Exercise(
        id = "u9_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Silakan duduk di sini.",
        audioText = "请坐在这儿。",
        wordChips = listOf(
            WordChip(id = "u9_s5_p1_q9_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u9_s5_p1_q9_c2", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u9_s5_p1_q9_c3", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s5_p1_q9_c4", hanzi = "这儿", pinyin = "zhèr")
        ),
        correctOrder = listOf("请", "坐", "在", "这儿"),
        correctAnswer = "请坐在这儿"
    ),
    Exercise(
        id = "u9_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Lingkungan di sini benar-benar tenang.",
        audioText = "这里环境真安静。",
        wordChips = listOf(
            WordChip(id = "u9_s5_p1_q10_c1", hanzi = "这里", pinyin = "Zhèlǐ"),
            WordChip(id = "u9_s5_p1_q10_c2", hanzi = "环境", pinyin = "huánjìng"),
            WordChip(id = "u9_s5_p1_q10_c3", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u9_s5_p1_q10_c4", hanzi = "安静", pinyin = "ānjìng")
        ),
        correctOrder = listOf("这里", "环境", "真", "安静"),
        correctAnswer = "这里环境真安静"
    )
)

val bab9Stage5Part2Exercises = listOf(
    Exercise(
        id = "u9_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这儿",
        pinyinPrompt = "zhèr",
        audioText = "这儿",
        options = listOf(
            ExerciseOption(id = "u9_s5_p2_q1_o1", text = "di sini (lisan)", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u9_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di sini (lisan)"
    ),
    Exercise(
        id = "u9_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这里",
        pinyinPrompt = "zhèlǐ",
        audioText = "这里",
        options = listOf(
            ExerciseOption(id = "u9_s5_p2_q2_o1", text = "di sini", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u9_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di sini"
    ),
    Exercise(
        id = "u9_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s5_p2_mp1", left = "这儿", leftPinyin = "zhèr", right = "di sini (lisan)"),
            MatchPair(id = "u9_s5_p2_mp2", left = "这里", leftPinyin = "zhèlǐ", right = "di sini"),
            MatchPair(id = "u9_s5_p2_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s5_p2_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这儿",
        pinyinPrompt = "zhèr",
        audioText = "这儿",
        targetWord = "这儿",
        correctAnswer = "zher",
        keyboardKeys = listOf("z", "h", "e", "r")
    ),
    Exercise(
        id = "u9_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这里",
        pinyinPrompt = "zhèlǐ",
        audioText = "这里",
        targetWord = "这里",
        correctAnswer = "zheli",
        keyboardKeys = listOf("z", "h", "e", "l", "i")
    ),
    Exercise(
        id = "u9_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你先 在 这儿 稍微 等 我",
        pinyinPrompt = "Nǐxiān zài zhèr shāowēi děng wǒ",
        audioText = "你先在这儿稍微等我。",
        options = listOf(
            ExerciseOption(id = "u9_s5_p2_q6_o1", text = "Kamu tunggu saya sebentar di sini dulu.", isCorrect = true),
            ExerciseOption(id = "u9_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu tunggu saya sebentar di sini dulu."
    ),
    Exercise(
        id = "u9_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这里 离 地铁站 非常 近很 方便",
        pinyinPrompt = "Zhèlǐ lí dìtiězhàn fēicháng jìnhěn fāngbiàn",
        audioText = "这里离地铁站非常近很方便。",
        options = listOf(
            ExerciseOption(id = "u9_s5_p2_q7_o1", text = "Di sini sangat dekat dengan stasiun MRT, praktis sekali.", isCorrect = true),
            ExerciseOption(id = "u9_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di sini sangat dekat dengan stasiun MRT, praktis sekali."
    ),
    Exercise(
        id = "u9_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kamu tunggu saya sebentar di sini dulu.\" (arti 这儿 = ________)",
        hanziPrompt = "你先 在 这儿 稍微 等 我",
        pinyinPrompt = "Nǐxiān zài zhèr shāowēi děng wǒ",
        audioText = "你先在这儿稍微等我。",
        options = listOf(
            ExerciseOption(id = "u9_s5_p2_q8_o1", text = "di sini (lisan)", isCorrect = true),
            ExerciseOption(id = "u9_s5_p2_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s5_p2_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "di sini (lisan)"
    ),
    Exercise(
        id = "u9_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kamu tunggu saya sebentar di sini dulu.",
        audioText = "你先在这儿稍微等我。",
        wordChips = listOf(
            WordChip(id = "u9_s5_p2_q9_c1", hanzi = "你先", pinyin = "Nǐxiān"),
            WordChip(id = "u9_s5_p2_q9_c2", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s5_p2_q9_c3", hanzi = "这儿", pinyin = "zhèr"),
            WordChip(id = "u9_s5_p2_q9_c4", hanzi = "稍微", pinyin = "shāowēi"),
            WordChip(id = "u9_s5_p2_q9_c5", hanzi = "等", pinyin = "děng"),
            WordChip(id = "u9_s5_p2_q9_c6", hanzi = "我", pinyin = "wǒ")
        ),
        correctOrder = listOf("你先", "在", "这儿", "稍微", "等", "我"),
        correctAnswer = "你先在这儿稍微等我"
    ),
    Exercise(
        id = "u9_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di sini sangat dekat dengan stasiun MRT, praktis sekali.",
        audioText = "这里离地铁站非常近很方便。",
        wordChips = listOf(
            WordChip(id = "u9_s5_p2_q10_c1", hanzi = "这里", pinyin = "Zhèlǐ"),
            WordChip(id = "u9_s5_p2_q10_c2", hanzi = "离", pinyin = "lí"),
            WordChip(id = "u9_s5_p2_q10_c3", hanzi = "地铁站", pinyin = "dìtiězhàn"),
            WordChip(id = "u9_s5_p2_q10_c4", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u9_s5_p2_q10_c5", hanzi = "近很", pinyin = "jìnhěn"),
            WordChip(id = "u9_s5_p2_q10_c6", hanzi = "方便", pinyin = "fāngbiàn")
        ),
        correctOrder = listOf("这里", "离", "地铁站", "非常", "近很", "方便"),
        correctAnswer = "这里离地铁站非常近很方便"
    )
)
