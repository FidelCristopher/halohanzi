package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 3: Menyetir Mobil & Kereta Api
 * Kosakata: 开车 (kāichē), 火车 (huǒchē)
 */

val bab10Stage3Part1Exercises = listOf(
    Exercise(
        id = "u10_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "开车",
        pinyinPrompt = "kāichē",
        audioText = "开车",
        options = listOf(
            ExerciseOption(id = "u10_s3_p1_q1_o1", text = "menyetir mobil", imageRes = R.drawable.art_trans_car, isCorrect = true),
            ExerciseOption(id = "u10_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menyetir mobil"
    ),
    Exercise(
        id = "u10_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "火车",
        pinyinPrompt = "huǒchē",
        audioText = "火车",
        options = listOf(
            ExerciseOption(id = "u10_s3_p1_q2_o1", text = "kereta api", imageRes = R.drawable.art_trans_train, isCorrect = true),
            ExerciseOption(id = "u10_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kereta api"
    ),
    Exercise(
        id = "u10_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s3_p1_mp1", left = "开车", leftPinyin = "kāichē", right = "menyetir mobil"),
            MatchPair(id = "u10_s3_p1_mp2", left = "火车", leftPinyin = "huǒchē", right = "kereta api"),
            MatchPair(id = "u10_s3_p1_mp3", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s3_p1_mp4", left = "坐", leftPinyin = "zuò", right = "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "开车",
        pinyinPrompt = "kāichē",
        audioText = "开车",
        targetWord = "开车",
        correctAnswer = "kaiche",
        keyboardKeys = listOf("k", "a", "i", "c", "h", "e")
    ),
    Exercise(
        id = "u10_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "火车",
        pinyinPrompt = "huǒchē",
        audioText = "火车",
        targetWord = "火车",
        correctAnswer = "huoche",
        keyboardKeys = listOf("h", "u", "o", "c", "h", "e")
    ),
    Exercise(
        id = "u10_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "开车 请 注意 安全",
        pinyinPrompt = "Kāichē qǐng zhùyì ānquán",
        audioText = "开车请注意安全。",
        options = listOf(
            ExerciseOption(id = "u10_s3_p1_q6_o1", text = "Saat menyetir harap perhatikan keselamatan.", isCorrect = true),
            ExerciseOption(id = "u10_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saat menyetir harap perhatikan keselamatan."
    ),
    Exercise(
        id = "u10_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 坐 火车 去",
        pinyinPrompt = "Wǒ zuò huǒchē qù",
        audioText = "我坐火车去。",
        options = listOf(
            ExerciseOption(id = "u10_s3_p1_q7_o1", text = "Saya pergi naik kereta api.", isCorrect = true),
            ExerciseOption(id = "u10_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya pergi naik kereta api."
    ),
    Exercise(
        id = "u10_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saat menyetir harap perhatikan keselamatan.\" (arti 开车 = ________)",
        hanziPrompt = "开车 请 注意 安全",
        pinyinPrompt = "Kāichē qǐng zhùyì ānquán",
        audioText = "开车请注意安全。",
        options = listOf(
            ExerciseOption(id = "u10_s3_p1_q8_o1", text = "menyetir mobil", isCorrect = true),
            ExerciseOption(id = "u10_s3_p1_q8_o2", text = "kendaraan", isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q8_o3", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s3_p1_q8_o4", text = "taksi", isCorrect = false)
        ),
        correctAnswer = "menyetir mobil"
    ),
    Exercise(
        id = "u10_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saat menyetir harap perhatikan keselamatan.",
        audioText = "开车请注意安全。",
        wordChips = listOf(
            WordChip(id = "u10_s3_p1_q9_c1", hanzi = "开车", pinyin = "Kāichē"),
            WordChip(id = "u10_s3_p1_q9_c2", hanzi = "请", pinyin = "qǐng"),
            WordChip(id = "u10_s3_p1_q9_c3", hanzi = "注意", pinyin = "zhùyì"),
            WordChip(id = "u10_s3_p1_q9_c4", hanzi = "安全", pinyin = "ānquán")
        ),
        correctOrder = listOf("开车", "请", "注意", "安全"),
        correctAnswer = "开车请注意安全"
    ),
    Exercise(
        id = "u10_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya pergi naik kereta api.",
        audioText = "我坐火车去。",
        wordChips = listOf(
            WordChip(id = "u10_s3_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u10_s3_p1_q10_c2", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u10_s3_p1_q10_c3", hanzi = "火车", pinyin = "huǒchē"),
            WordChip(id = "u10_s3_p1_q10_c4", hanzi = "去", pinyin = "qù")
        ),
        correctOrder = listOf("我", "坐", "火车", "去"),
        correctAnswer = "我坐火车去"
    )
)

val bab10Stage3Part2Exercises = listOf(
    Exercise(
        id = "u10_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "开车",
        pinyinPrompt = "kāichē",
        audioText = "开车",
        options = listOf(
            ExerciseOption(id = "u10_s3_p2_q1_o1", text = "menyetir mobil", imageRes = R.drawable.art_trans_car, isCorrect = true),
            ExerciseOption(id = "u10_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menyetir mobil"
    ),
    Exercise(
        id = "u10_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "火车",
        pinyinPrompt = "huǒchē",
        audioText = "火车",
        options = listOf(
            ExerciseOption(id = "u10_s3_p2_q2_o1", text = "kereta api", imageRes = R.drawable.art_trans_train, isCorrect = true),
            ExerciseOption(id = "u10_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kereta api"
    ),
    Exercise(
        id = "u10_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s3_p2_mp1", left = "开车", leftPinyin = "kāichē", right = "menyetir mobil"),
            MatchPair(id = "u10_s3_p2_mp2", left = "火车", leftPinyin = "huǒchē", right = "kereta api"),
            MatchPair(id = "u10_s3_p2_mp3", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s3_p2_mp4", left = "坐", leftPinyin = "zuò", right = "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "开车",
        pinyinPrompt = "kāichē",
        audioText = "开车",
        targetWord = "开车",
        correctAnswer = "kaiche",
        keyboardKeys = listOf("k", "a", "i", "c", "h", "e")
    ),
    Exercise(
        id = "u10_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "火车",
        pinyinPrompt = "huǒchē",
        audioText = "火车",
        targetWord = "火车",
        correctAnswer = "huoche",
        keyboardKeys = listOf("h", "u", "o", "c", "h", "e")
    ),
    Exercise(
        id = "u10_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "爸爸 每天 开车 送 弟弟 上学",
        pinyinPrompt = "Bàba měitiān kāichē sòng dìdi shàngxué",
        audioText = "爸爸每天开车送弟弟上学。",
        options = listOf(
            ExerciseOption(id = "u10_s3_p2_q6_o1", text = "Ayah setiap hari menyetir mengantar adik ke sekolah.", isCorrect = true),
            ExerciseOption(id = "u10_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ayah setiap hari menyetir mengantar adik ke sekolah."
    ),
    Exercise(
        id = "u10_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "坐火车 去 上海 只要 两 小时",
        pinyinPrompt = "Zuòhuǒchē qù Shànghǎi zhǐyào liǎng xiǎoshí",
        audioText = "坐火车去上海只要两小时。",
        options = listOf(
            ExerciseOption(id = "u10_s3_p2_q7_o1", text = "Naik kereta ke Shanghai hanya butuh dua jam.", isCorrect = true),
            ExerciseOption(id = "u10_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Naik kereta ke Shanghai hanya butuh dua jam."
    ),
    Exercise(
        id = "u10_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ayah setiap hari menyetir mengantar adik ke sekolah.\" (arti 开车 = ________)",
        hanziPrompt = "爸爸 每天 开车 送 弟弟 上学",
        pinyinPrompt = "Bàba měitiān kāichē sòng dìdi shàngxué",
        audioText = "爸爸每天开车送弟弟上学。",
        options = listOf(
            ExerciseOption(id = "u10_s3_p2_q8_o1", text = "menyetir mobil", isCorrect = true),
            ExerciseOption(id = "u10_s3_p2_q8_o2", text = "kendaraan", isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q8_o3", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s3_p2_q8_o4", text = "taksi", isCorrect = false)
        ),
        correctAnswer = "menyetir mobil"
    ),
    Exercise(
        id = "u10_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ayah setiap hari menyetir mengantar adik ke sekolah.",
        audioText = "爸爸每天开车送弟弟上学。",
        wordChips = listOf(
            WordChip(id = "u10_s3_p2_q9_c1", hanzi = "爸爸", pinyin = "Bàba"),
            WordChip(id = "u10_s3_p2_q9_c2", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u10_s3_p2_q9_c3", hanzi = "开车", pinyin = "kāichē"),
            WordChip(id = "u10_s3_p2_q9_c4", hanzi = "送", pinyin = "sòng"),
            WordChip(id = "u10_s3_p2_q9_c5", hanzi = "弟弟", pinyin = "dìdi"),
            WordChip(id = "u10_s3_p2_q9_c6", hanzi = "上学", pinyin = "shàngxué")
        ),
        correctOrder = listOf("爸爸", "每天", "开车", "送", "弟弟", "上学"),
        correctAnswer = "爸爸每天开车送弟弟上学"
    ),
    Exercise(
        id = "u10_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Naik kereta ke Shanghai hanya butuh dua jam.",
        audioText = "坐火车去上海只要两小时。",
        wordChips = listOf(
            WordChip(id = "u10_s3_p2_q10_c1", hanzi = "坐火车", pinyin = "Zuòhuǒchē"),
            WordChip(id = "u10_s3_p2_q10_c2", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u10_s3_p2_q10_c3", hanzi = "上海", pinyin = "Shànghǎi"),
            WordChip(id = "u10_s3_p2_q10_c4", hanzi = "只要", pinyin = "zhǐyào"),
            WordChip(id = "u10_s3_p2_q10_c5", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u10_s3_p2_q10_c6", hanzi = "小时", pinyin = "xiǎoshí")
        ),
        correctOrder = listOf("坐火车", "去", "上海", "只要", "两", "小时"),
        correctAnswer = "坐火车去上海只要两小时"
    )
)
