package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 1: Cuaca & Hari
 * Kosakata: 天气 (tiānqì), 天 (tiān)
 */

val bab13Stage1Part1Exercises = listOf(
    Exercise(
        id = "u13_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "天气",
        pinyinPrompt = "tiānqì",
        audioText = "天气",
        options = listOf(
            ExerciseOption(id = "u13_s1_p1_q1_o1", text = "cuaca", imageRes = R.drawable.art_weather_sunny, isCorrect = true),
            ExerciseOption(id = "u13_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "cuaca"
    ),
    Exercise(
        id = "u13_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "天",
        pinyinPrompt = "tiān",
        audioText = "天",
        options = listOf(
            ExerciseOption(id = "u13_s1_p1_q2_o1", text = "hari / langit", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u13_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "hari / langit"
    ),
    Exercise(
        id = "u13_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s1_p1_mp1", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s1_p1_mp2", left = "天", leftPinyin = "tiān", right = "hari / langit"),
            MatchPair(id = "u13_s1_p1_mp3", left = "怎么样", leftPinyin = "zěnmeyàng", right = "bagaimana"),
            MatchPair(id = "u13_s1_p1_mp4", left = "热", leftPinyin = "rè", right = "panas")
        )
    ),
    Exercise(
        id = "u13_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "天气",
        pinyinPrompt = "tiānqì",
        audioText = "天气",
        targetWord = "天气",
        correctAnswer = "tianqi",
        keyboardKeys = listOf("t", "i", "a", "n", "q", "i")
    ),
    Exercise(
        id = "u13_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "天",
        pinyinPrompt = "tiān",
        audioText = "天",
        targetWord = "天",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n")
    ),
    Exercise(
        id = "u13_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 天气 很 舒服",
        pinyinPrompt = "Jīntiān tiānqì hěn shūfu",
        audioText = "今天天气很舒服。",
        options = listOf(
            ExerciseOption(id = "u13_s1_p1_q6_o1", text = "Cuaca hari ini sangat nyaman.", isCorrect = true),
            ExerciseOption(id = "u13_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Cuaca hari ini sangat nyaman."
    ),
    Exercise(
        id = "u13_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 天 很 蓝",
        pinyinPrompt = "Jīntiān tiān hěn lán",
        audioText = "今天天很蓝。",
        options = listOf(
            ExerciseOption(id = "u13_s1_p1_q7_o1", text = "Langit hari ini sangat biru.", isCorrect = true),
            ExerciseOption(id = "u13_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Langit hari ini sangat biru."
    ),
    Exercise(
        id = "u13_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Cuaca hari ini sangat nyaman.\" (arti 天气 = ________)",
        hanziPrompt = "今天 天气 很 舒服",
        pinyinPrompt = "Jīntiān tiānqì hěn shūfu",
        audioText = "今天天气很舒服。",
        options = listOf(
            ExerciseOption(id = "u13_s1_p1_q8_o1", text = "cuaca", isCorrect = true),
            ExerciseOption(id = "u13_s1_p1_q8_o2", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q8_o3", text = "bagaimana", isCorrect = false),
            ExerciseOption(id = "u13_s1_p1_q8_o4", text = "panas", isCorrect = false)
        ),
        correctAnswer = "cuaca"
    ),
    Exercise(
        id = "u13_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Cuaca hari ini sangat nyaman.",
        audioText = "今天天气很舒服。",
        wordChips = listOf(
            WordChip(id = "u13_s1_p1_q9_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u13_s1_p1_q9_c2", hanzi = "天气", pinyin = "tiānqì"),
            WordChip(id = "u13_s1_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u13_s1_p1_q9_c4", hanzi = "舒服", pinyin = "shūfu")
        ),
        correctOrder = listOf("今天", "天气", "很", "舒服"),
        correctAnswer = "今天天气很舒服"
    ),
    Exercise(
        id = "u13_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Langit hari ini sangat biru.",
        audioText = "今天天很蓝。",
        wordChips = listOf(
            WordChip(id = "u13_s1_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u13_s1_p1_q10_c2", hanzi = "天", pinyin = "tiān"),
            WordChip(id = "u13_s1_p1_q10_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u13_s1_p1_q10_c4", hanzi = "蓝", pinyin = "lán")
        ),
        correctOrder = listOf("今天", "天", "很", "蓝"),
        correctAnswer = "今天天很蓝"
    )
)

val bab13Stage1Part2Exercises = listOf(
    Exercise(
        id = "u13_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "天气",
        pinyinPrompt = "tiānqì",
        audioText = "天气",
        options = listOf(
            ExerciseOption(id = "u13_s1_p2_q1_o1", text = "cuaca", imageRes = R.drawable.art_weather_sunny, isCorrect = true),
            ExerciseOption(id = "u13_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "cuaca"
    ),
    Exercise(
        id = "u13_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "天",
        pinyinPrompt = "tiān",
        audioText = "天",
        options = listOf(
            ExerciseOption(id = "u13_s1_p2_q2_o1", text = "hari / langit", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u13_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "hari / langit"
    ),
    Exercise(
        id = "u13_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s1_p2_mp1", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s1_p2_mp2", left = "天", leftPinyin = "tiān", right = "hari / langit"),
            MatchPair(id = "u13_s1_p2_mp3", left = "怎么样", leftPinyin = "zěnmeyàng", right = "bagaimana"),
            MatchPair(id = "u13_s1_p2_mp4", left = "热", leftPinyin = "rè", right = "panas")
        )
    ),
    Exercise(
        id = "u13_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "天气",
        pinyinPrompt = "tiānqì",
        audioText = "天气",
        targetWord = "天气",
        correctAnswer = "tianqi",
        keyboardKeys = listOf("t", "i", "a", "n", "q", "i")
    ),
    Exercise(
        id = "u13_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "天",
        pinyinPrompt = "tiān",
        audioText = "天",
        targetWord = "天",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n")
    ),
    Exercise(
        id = "u13_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "秋天 的 天气 不冷 也不 热",
        pinyinPrompt = "Qiūtiān de tiānqì bùlěng yěbú rè",
        audioText = "秋天的天气不冷也不热。",
        options = listOf(
            ExerciseOption(id = "u13_s1_p2_q6_o1", text = "Cuaca musim gugur tidak dingin dan tidak panas.", isCorrect = true),
            ExerciseOption(id = "u13_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Cuaca musim gugur tidak dingin dan tidak panas."
    ),
    Exercise(
        id = "u13_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这几天 一直 是 晴天 适合 出游",
        pinyinPrompt = "Zhèjǐtiān yìzhí shì qíngtiān shìhé chūyóu",
        audioText = "这几天一直是晴天适合出游。",
        options = listOf(
            ExerciseOption(id = "u13_s1_p2_q7_o1", text = "Beberapa hari ini selalu cerah, cocok untuk jalan-jalan.", isCorrect = true),
            ExerciseOption(id = "u13_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Beberapa hari ini selalu cerah, cocok untuk jalan-jalan."
    ),
    Exercise(
        id = "u13_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Cuaca musim gugur tidak dingin dan tidak panas.\" (arti 天气 = ________)",
        hanziPrompt = "秋天 的 天气 不冷 也不 热",
        pinyinPrompt = "Qiūtiān de tiānqì bùlěng yěbú rè",
        audioText = "秋天的天气不冷也不热。",
        options = listOf(
            ExerciseOption(id = "u13_s1_p2_q8_o1", text = "cuaca", isCorrect = true),
            ExerciseOption(id = "u13_s1_p2_q8_o2", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q8_o3", text = "bagaimana", isCorrect = false),
            ExerciseOption(id = "u13_s1_p2_q8_o4", text = "panas", isCorrect = false)
        ),
        correctAnswer = "cuaca"
    ),
    Exercise(
        id = "u13_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Cuaca musim gugur tidak dingin dan tidak panas.",
        audioText = "秋天的天气不冷也不热。",
        wordChips = listOf(
            WordChip(id = "u13_s1_p2_q9_c1", hanzi = "秋天", pinyin = "Qiūtiān"),
            WordChip(id = "u13_s1_p2_q9_c2", hanzi = "的", pinyin = "de"),
            WordChip(id = "u13_s1_p2_q9_c3", hanzi = "天气", pinyin = "tiānqì"),
            WordChip(id = "u13_s1_p2_q9_c4", hanzi = "不冷", pinyin = "bùlěng"),
            WordChip(id = "u13_s1_p2_q9_c5", hanzi = "也不", pinyin = "yěbú"),
            WordChip(id = "u13_s1_p2_q9_c6", hanzi = "热", pinyin = "rè")
        ),
        correctOrder = listOf("秋天", "的", "天气", "不冷", "也不", "热"),
        correctAnswer = "秋天的天气不冷也不热"
    ),
    Exercise(
        id = "u13_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Beberapa hari ini selalu cerah, cocok untuk jalan-jalan.",
        audioText = "这几天一直是晴天适合出游。",
        wordChips = listOf(
            WordChip(id = "u13_s1_p2_q10_c1", hanzi = "这几天", pinyin = "Zhèjǐtiān"),
            WordChip(id = "u13_s1_p2_q10_c2", hanzi = "一直", pinyin = "yìzhí"),
            WordChip(id = "u13_s1_p2_q10_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u13_s1_p2_q10_c4", hanzi = "晴天", pinyin = "qíngtiān"),
            WordChip(id = "u13_s1_p2_q10_c5", hanzi = "适合", pinyin = "shìhé"),
            WordChip(id = "u13_s1_p2_q10_c6", hanzi = "出游", pinyin = "chūyóu")
        ),
        correctOrder = listOf("这几天", "一直", "是", "晴天", "适合", "出游"),
        correctAnswer = "这几天一直是晴天适合出游"
    )
)
