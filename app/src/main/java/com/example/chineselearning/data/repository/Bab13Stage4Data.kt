package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 4: Turun Hujan & Salju
 * Kosakata: 下雨 (xià yǔ), 雪 (xuě)
 */

val bab13Stage4Part1Exercises = listOf(
    Exercise(
        id = "u13_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下雨",
        pinyinPrompt = "xià yǔ",
        audioText = "下雨",
        options = listOf(
            ExerciseOption(id = "u13_s4_p1_q1_o1", text = "turun hujan", imageRes = R.drawable.art_weather_rain, isCorrect = true),
            ExerciseOption(id = "u13_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "turun hujan"
    ),
    Exercise(
        id = "u13_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "雪",
        pinyinPrompt = "xuě",
        audioText = "雪",
        options = listOf(
            ExerciseOption(id = "u13_s4_p1_q2_o1", text = "salju", imageRes = R.drawable.art_weather_snow, isCorrect = true),
            ExerciseOption(id = "u13_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "salju"
    ),
    Exercise(
        id = "u13_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s4_p1_mp1", left = "下雨", leftPinyin = "xià yǔ", right = "turun hujan"),
            MatchPair(id = "u13_s4_p1_mp2", left = "雪", leftPinyin = "xuě", right = "salju"),
            MatchPair(id = "u13_s4_p1_mp3", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s4_p1_mp4", left = "天", leftPinyin = "tiān", right = "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下雨",
        pinyinPrompt = "xià yǔ",
        audioText = "下雨",
        targetWord = "下雨",
        correctAnswer = "xiayu",
        keyboardKeys = listOf("x", "i", "a", "y", "u")
    ),
    Exercise(
        id = "u13_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "雪",
        pinyinPrompt = "xuě",
        audioText = "雪",
        targetWord = "雪",
        correctAnswer = "xue",
        keyboardKeys = listOf("x", "u", "e")
    ),
    Exercise(
        id = "u13_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "外面 开始 下雨 了",
        pinyinPrompt = "Wàimiàn kāishǐ xiàyǔ le",
        audioText = "外面开始下雨了。",
        options = listOf(
            ExerciseOption(id = "u13_s4_p1_q6_o1", text = "Di luar mulai turun hujan.", isCorrect = true),
            ExerciseOption(id = "u13_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di luar mulai turun hujan."
    ),
    Exercise(
        id = "u13_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "山上 的 雪 很 白",
        pinyinPrompt = "Shānshàng de xuě hěn bái",
        audioText = "山上的雪很白。",
        options = listOf(
            ExerciseOption(id = "u13_s4_p1_q7_o1", text = "Salju di gunung sangat putih.", isCorrect = true),
            ExerciseOption(id = "u13_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Salju di gunung sangat putih."
    ),
    Exercise(
        id = "u13_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di luar mulai turun hujan.\" (arti 下雨 = ________)",
        hanziPrompt = "外面 开始 下雨 了",
        pinyinPrompt = "Wàimiàn kāishǐ xiàyǔ le",
        audioText = "外面开始下雨了。",
        options = listOf(
            ExerciseOption(id = "u13_s4_p1_q8_o1", text = "turun hujan", isCorrect = true),
            ExerciseOption(id = "u13_s4_p1_q8_o2", text = "cuaca", isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q8_o3", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s4_p1_q8_o4", text = "bagaimana", isCorrect = false)
        ),
        correctAnswer = "turun hujan"
    ),
    Exercise(
        id = "u13_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di luar mulai turun hujan.",
        audioText = "外面开始下雨了。",
        wordChips = listOf(
            WordChip(id = "u13_s4_p1_q9_c1", hanzi = "外面", pinyin = "Wàimiàn"),
            WordChip(id = "u13_s4_p1_q9_c2", hanzi = "开始", pinyin = "kāishǐ"),
            WordChip(id = "u13_s4_p1_q9_c3", hanzi = "下雨", pinyin = "xiàyǔ"),
            WordChip(id = "u13_s4_p1_q9_c4", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("外面", "开始", "下雨", "了"),
        correctAnswer = "外面开始下雨了"
    ),
    Exercise(
        id = "u13_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Salju di gunung sangat putih.",
        audioText = "山上的雪很白。",
        wordChips = listOf(
            WordChip(id = "u13_s4_p1_q10_c1", hanzi = "山上", pinyin = "Shānshàng"),
            WordChip(id = "u13_s4_p1_q10_c2", hanzi = "的", pinyin = "de"),
            WordChip(id = "u13_s4_p1_q10_c3", hanzi = "雪", pinyin = "xuě"),
            WordChip(id = "u13_s4_p1_q10_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u13_s4_p1_q10_c5", hanzi = "白", pinyin = "bái")
        ),
        correctOrder = listOf("山上", "的", "雪", "很", "白"),
        correctAnswer = "山上的雪很白"
    )
)

val bab13Stage4Part2Exercises = listOf(
    Exercise(
        id = "u13_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下雨",
        pinyinPrompt = "xià yǔ",
        audioText = "下雨",
        options = listOf(
            ExerciseOption(id = "u13_s4_p2_q1_o1", text = "turun hujan", imageRes = R.drawable.art_weather_rain, isCorrect = true),
            ExerciseOption(id = "u13_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "turun hujan"
    ),
    Exercise(
        id = "u13_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "雪",
        pinyinPrompt = "xuě",
        audioText = "雪",
        options = listOf(
            ExerciseOption(id = "u13_s4_p2_q2_o1", text = "salju", imageRes = R.drawable.art_weather_snow, isCorrect = true),
            ExerciseOption(id = "u13_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "salju"
    ),
    Exercise(
        id = "u13_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s4_p2_mp1", left = "下雨", leftPinyin = "xià yǔ", right = "turun hujan"),
            MatchPair(id = "u13_s4_p2_mp2", left = "雪", leftPinyin = "xuě", right = "salju"),
            MatchPair(id = "u13_s4_p2_mp3", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s4_p2_mp4", left = "天", leftPinyin = "tiān", right = "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下雨",
        pinyinPrompt = "xià yǔ",
        audioText = "下雨",
        targetWord = "下雨",
        correctAnswer = "xiayu",
        keyboardKeys = listOf("x", "i", "a", "y", "u")
    ),
    Exercise(
        id = "u13_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "雪",
        pinyinPrompt = "xuě",
        audioText = "雪",
        targetWord = "雪",
        correctAnswer = "xue",
        keyboardKeys = listOf("x", "u", "e")
    ),
    Exercise(
        id = "u13_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下午 可能会 下雨 记得 带把 雨伞",
        pinyinPrompt = "Xiàwǔ kěnénghuì xiàyǔ jìde dàibǎ yǔsǎn",
        audioText = "下午可能会下雨记得带把雨伞。",
        options = listOf(
            ExerciseOption(id = "u13_s4_p2_q6_o1", text = "Sore mungkin turun hujan, ingat bawa payung.", isCorrect = true),
            ExerciseOption(id = "u13_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sore mungkin turun hujan, ingat bawa payung."
    ),
    Exercise(
        id = "u13_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 从没 见过 这么 厚的 白雪",
        pinyinPrompt = "Wǒ cóngméi jiànguò zhème hòude báixuě",
        audioText = "我从没见过这么厚的白雪。",
        options = listOf(
            ExerciseOption(id = "u13_s4_p2_q7_o1", text = "Saya belum pernah melihat salju putih setebal ini.", isCorrect = true),
            ExerciseOption(id = "u13_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya belum pernah melihat salju putih setebal ini."
    ),
    Exercise(
        id = "u13_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sore mungkin turun hujan, ingat bawa payung.\" (arti 下雨 = ________)",
        hanziPrompt = "下午 可能会 下雨 记得 带把 雨伞",
        pinyinPrompt = "Xiàwǔ kěnénghuì xiàyǔ jìde dàibǎ yǔsǎn",
        audioText = "下午可能会下雨记得带把雨伞。",
        options = listOf(
            ExerciseOption(id = "u13_s4_p2_q8_o1", text = "turun hujan", isCorrect = true),
            ExerciseOption(id = "u13_s4_p2_q8_o2", text = "cuaca", isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q8_o3", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s4_p2_q8_o4", text = "bagaimana", isCorrect = false)
        ),
        correctAnswer = "turun hujan"
    ),
    Exercise(
        id = "u13_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sore mungkin turun hujan, ingat bawa payung.",
        audioText = "下午可能会下雨记得带把雨伞。",
        wordChips = listOf(
            WordChip(id = "u13_s4_p2_q9_c1", hanzi = "下午", pinyin = "Xiàwǔ"),
            WordChip(id = "u13_s4_p2_q9_c2", hanzi = "可能会", pinyin = "kěnénghuì"),
            WordChip(id = "u13_s4_p2_q9_c3", hanzi = "下雨", pinyin = "xiàyǔ"),
            WordChip(id = "u13_s4_p2_q9_c4", hanzi = "记得", pinyin = "jìde"),
            WordChip(id = "u13_s4_p2_q9_c5", hanzi = "带把", pinyin = "dàibǎ"),
            WordChip(id = "u13_s4_p2_q9_c6", hanzi = "雨伞", pinyin = "yǔsǎn")
        ),
        correctOrder = listOf("下午", "可能会", "下雨", "记得", "带把", "雨伞"),
        correctAnswer = "下午可能会下雨记得带把雨伞"
    ),
    Exercise(
        id = "u13_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya belum pernah melihat salju putih setebal ini.",
        audioText = "我从没见过这么厚的白雪。",
        wordChips = listOf(
            WordChip(id = "u13_s4_p2_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u13_s4_p2_q10_c2", hanzi = "从没", pinyin = "cóngméi"),
            WordChip(id = "u13_s4_p2_q10_c3", hanzi = "见过", pinyin = "jiànguò"),
            WordChip(id = "u13_s4_p2_q10_c4", hanzi = "这么", pinyin = "zhème"),
            WordChip(id = "u13_s4_p2_q10_c5", hanzi = "厚的", pinyin = "hòude"),
            WordChip(id = "u13_s4_p2_q10_c6", hanzi = "白雪", pinyin = "báixuě")
        ),
        correctOrder = listOf("我", "从没", "见过", "这么", "厚的", "白雪"),
        correctAnswer = "我从没见过这么厚的白雪"
    )
)
