package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 3: Dingin & Hujan
 * Kosakata: 冷 (lěng), 雨 (yǔ)
 */

val bab13Stage3Part1Exercises = listOf(
    Exercise(
        id = "u13_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "冷",
        pinyinPrompt = "lěng",
        audioText = "冷",
        options = listOf(
            ExerciseOption(id = "u13_s3_p1_q1_o1", text = "dingin", imageRes = R.drawable.art_weather_cold, isCorrect = true),
            ExerciseOption(id = "u13_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dingin"
    ),
    Exercise(
        id = "u13_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "雨",
        pinyinPrompt = "yǔ",
        audioText = "雨",
        options = listOf(
            ExerciseOption(id = "u13_s3_p1_q2_o1", text = "hujan", imageRes = R.drawable.art_weather_rain, isCorrect = true),
            ExerciseOption(id = "u13_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "hujan"
    ),
    Exercise(
        id = "u13_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s3_p1_mp1", left = "冷", leftPinyin = "lěng", right = "dingin"),
            MatchPair(id = "u13_s3_p1_mp2", left = "雨", leftPinyin = "yǔ", right = "hujan"),
            MatchPair(id = "u13_s3_p1_mp3", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s3_p1_mp4", left = "天", leftPinyin = "tiān", right = "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "冷",
        pinyinPrompt = "lěng",
        audioText = "冷",
        targetWord = "冷",
        correctAnswer = "leng",
        keyboardKeys = listOf("l", "e", "n", "g")
    ),
    Exercise(
        id = "u13_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "雨",
        pinyinPrompt = "yǔ",
        audioText = "雨",
        targetWord = "雨",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u")
    ),
    Exercise(
        id = "u13_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 早上 很 冷",
        pinyinPrompt = "Jīntiān zǎoshang hěn lěng",
        audioText = "今天早上很冷。",
        options = listOf(
            ExerciseOption(id = "u13_s3_p1_q6_o1", text = "Pagi hari ini sangat dingin.", isCorrect = true),
            ExerciseOption(id = "u13_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Pagi hari ini sangat dingin."
    ),
    Exercise(
        id = "u13_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "外面 的 雨 停 了",
        pinyinPrompt = "Wàimiàn de yǔ tíng le",
        audioText = "外面的雨停了。",
        options = listOf(
            ExerciseOption(id = "u13_s3_p1_q7_o1", text = "Hujan di luar sudah berhenti.", isCorrect = true),
            ExerciseOption(id = "u13_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hujan di luar sudah berhenti."
    ),
    Exercise(
        id = "u13_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Pagi hari ini sangat dingin.\" (arti 冷 = ________)",
        hanziPrompt = "今天 早上 很 冷",
        pinyinPrompt = "Jīntiān zǎoshang hěn lěng",
        audioText = "今天早上很冷。",
        options = listOf(
            ExerciseOption(id = "u13_s3_p1_q8_o1", text = "dingin", isCorrect = true),
            ExerciseOption(id = "u13_s3_p1_q8_o2", text = "cuaca", isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q8_o3", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s3_p1_q8_o4", text = "bagaimana", isCorrect = false)
        ),
        correctAnswer = "dingin"
    ),
    Exercise(
        id = "u13_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Pagi hari ini sangat dingin.",
        audioText = "今天早上很冷。",
        wordChips = listOf(
            WordChip(id = "u13_s3_p1_q9_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u13_s3_p1_q9_c2", hanzi = "早上", pinyin = "zǎoshang"),
            WordChip(id = "u13_s3_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u13_s3_p1_q9_c4", hanzi = "冷", pinyin = "lěng")
        ),
        correctOrder = listOf("今天", "早上", "很", "冷"),
        correctAnswer = "今天早上很冷"
    ),
    Exercise(
        id = "u13_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hujan di luar sudah berhenti.",
        audioText = "外面的雨停了。",
        wordChips = listOf(
            WordChip(id = "u13_s3_p1_q10_c1", hanzi = "外面", pinyin = "Wàimiàn"),
            WordChip(id = "u13_s3_p1_q10_c2", hanzi = "的", pinyin = "de"),
            WordChip(id = "u13_s3_p1_q10_c3", hanzi = "雨", pinyin = "yǔ"),
            WordChip(id = "u13_s3_p1_q10_c4", hanzi = "停", pinyin = "tíng"),
            WordChip(id = "u13_s3_p1_q10_c5", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("外面", "的", "雨", "停", "了"),
        correctAnswer = "外面的雨停了"
    )
)

val bab13Stage3Part2Exercises = listOf(
    Exercise(
        id = "u13_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "冷",
        pinyinPrompt = "lěng",
        audioText = "冷",
        options = listOf(
            ExerciseOption(id = "u13_s3_p2_q1_o1", text = "dingin", imageRes = R.drawable.art_weather_cold, isCorrect = true),
            ExerciseOption(id = "u13_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dingin"
    ),
    Exercise(
        id = "u13_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "雨",
        pinyinPrompt = "yǔ",
        audioText = "雨",
        options = listOf(
            ExerciseOption(id = "u13_s3_p2_q2_o1", text = "hujan", imageRes = R.drawable.art_weather_rain, isCorrect = true),
            ExerciseOption(id = "u13_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "hujan"
    ),
    Exercise(
        id = "u13_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s3_p2_mp1", left = "冷", leftPinyin = "lěng", right = "dingin"),
            MatchPair(id = "u13_s3_p2_mp2", left = "雨", leftPinyin = "yǔ", right = "hujan"),
            MatchPair(id = "u13_s3_p2_mp3", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s3_p2_mp4", left = "天", leftPinyin = "tiān", right = "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "冷",
        pinyinPrompt = "lěng",
        audioText = "冷",
        targetWord = "冷",
        correctAnswer = "leng",
        keyboardKeys = listOf("l", "e", "n", "g")
    ),
    Exercise(
        id = "u13_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "雨",
        pinyinPrompt = "yǔ",
        audioText = "雨",
        targetWord = "雨",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u")
    ),
    Exercise(
        id = "u13_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "晚上 有点儿 冷出门 多穿 件 外套",
        pinyinPrompt = "Wǎnshang yǒudiǎnr lěngchūmén duōchuān jiàn wàitào",
        audioText = "晚上有点儿冷出门多穿件外套。",
        options = listOf(
            ExerciseOption(id = "u13_s3_p2_q6_o1", text = "Malam ini agak dingin, pakai jaket saat keluar.", isCorrect = true),
            ExerciseOption(id = "u13_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Malam ini agak dingin, pakai jaket saat keluar."
    ),
    Exercise(
        id = "u13_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这场雨 下得真 及时 空气 很 清新",
        pinyinPrompt = "Zhèchǎngyǔ xiàdezhēn jíshí kōngqì hěn qīngxīn",
        audioText = "这场雨下得真及时空气很清新。",
        options = listOf(
            ExerciseOption(id = "u13_s3_p2_q7_o1", text = "Hujan ini turun tepat waktu, udaranya sangat segar.", isCorrect = true),
            ExerciseOption(id = "u13_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hujan ini turun tepat waktu, udaranya sangat segar."
    ),
    Exercise(
        id = "u13_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Malam ini agak dingin, pakai jaket saat keluar.\" (arti 冷 = ________)",
        hanziPrompt = "晚上 有点儿 冷出门 多穿 件 外套",
        pinyinPrompt = "Wǎnshang yǒudiǎnr lěngchūmén duōchuān jiàn wàitào",
        audioText = "晚上有点儿冷出门多穿件外套。",
        options = listOf(
            ExerciseOption(id = "u13_s3_p2_q8_o1", text = "dingin", isCorrect = true),
            ExerciseOption(id = "u13_s3_p2_q8_o2", text = "cuaca", isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q8_o3", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s3_p2_q8_o4", text = "bagaimana", isCorrect = false)
        ),
        correctAnswer = "dingin"
    ),
    Exercise(
        id = "u13_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Malam ini agak dingin, pakai jaket saat keluar.",
        audioText = "晚上有点儿冷出门多穿件外套。",
        wordChips = listOf(
            WordChip(id = "u13_s3_p2_q9_c1", hanzi = "晚上", pinyin = "Wǎnshang"),
            WordChip(id = "u13_s3_p2_q9_c2", hanzi = "有点儿", pinyin = "yǒudiǎnr"),
            WordChip(id = "u13_s3_p2_q9_c3", hanzi = "冷出门", pinyin = "lěngchūmén"),
            WordChip(id = "u13_s3_p2_q9_c4", hanzi = "多穿", pinyin = "duōchuān"),
            WordChip(id = "u13_s3_p2_q9_c5", hanzi = "件", pinyin = "jiàn"),
            WordChip(id = "u13_s3_p2_q9_c6", hanzi = "外套", pinyin = "wàitào")
        ),
        correctOrder = listOf("晚上", "有点儿", "冷出门", "多穿", "件", "外套"),
        correctAnswer = "晚上有点儿冷出门多穿件外套"
    ),
    Exercise(
        id = "u13_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hujan ini turun tepat waktu, udaranya sangat segar.",
        audioText = "这场雨下得真及时空气很清新。",
        wordChips = listOf(
            WordChip(id = "u13_s3_p2_q10_c1", hanzi = "这场雨", pinyin = "Zhèchǎngyǔ"),
            WordChip(id = "u13_s3_p2_q10_c2", hanzi = "下得真", pinyin = "xiàdezhēn"),
            WordChip(id = "u13_s3_p2_q10_c3", hanzi = "及时", pinyin = "jíshí"),
            WordChip(id = "u13_s3_p2_q10_c4", hanzi = "空气", pinyin = "kōngqì"),
            WordChip(id = "u13_s3_p2_q10_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u13_s3_p2_q10_c6", hanzi = "清新", pinyin = "qīngxīn")
        ),
        correctOrder = listOf("这场雨", "下得真", "及时", "空气", "很", "清新"),
        correctAnswer = "这场雨下得真及时空气很清新"
    )
)
