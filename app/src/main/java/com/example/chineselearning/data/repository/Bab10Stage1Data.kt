package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 1: Kendaraan & Naik
 * Kosakata: 车 (chē), 坐 (zuò)
 */

val bab10Stage1Part1Exercises = listOf(
    Exercise(
        id = "u10_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "车",
        pinyinPrompt = "chē",
        audioText = "车",
        options = listOf(
            ExerciseOption(id = "u10_s1_p1_q1_o1", text = "kendaraan / mobil", imageRes = R.drawable.art_trans_car, isCorrect = true),
            ExerciseOption(id = "u10_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kendaraan / mobil"
    ),
    Exercise(
        id = "u10_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "坐",
        pinyinPrompt = "zuò",
        audioText = "坐",
        options = listOf(
            ExerciseOption(id = "u10_s1_p1_q2_o1", text = "naik / duduk", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u10_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "naik / duduk"
    ),
    Exercise(
        id = "u10_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s1_p1_mp1", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s1_p1_mp2", left = "坐", leftPinyin = "zuò", right = "naik / duduk"),
            MatchPair(id = "u10_s1_p1_mp3", left = "出租车", leftPinyin = "chūzūchē", right = "taksi"),
            MatchPair(id = "u10_s1_p1_mp4", left = "开", leftPinyin = "kāi", right = "menyetir / membuka")
        )
    ),
    Exercise(
        id = "u10_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "车",
        pinyinPrompt = "chē",
        audioText = "车",
        targetWord = "车",
        correctAnswer = "che",
        keyboardKeys = listOf("c", "h", "e")
    ),
    Exercise(
        id = "u10_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "坐",
        pinyinPrompt = "zuò",
        audioText = "坐",
        targetWord = "坐",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o")
    ),
    Exercise(
        id = "u10_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "路上 车 很 多",
        pinyinPrompt = "Lùshàng chē hěn duō",
        audioText = "路上车很多。",
        options = listOf(
            ExerciseOption(id = "u10_s1_p1_q6_o1", text = "Di jalan kendaraan sangat banyak.", isCorrect = true),
            ExerciseOption(id = "u10_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di jalan kendaraan sangat banyak."
    ),
    Exercise(
        id = "u10_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 坐 公交车 上班",
        pinyinPrompt = "Wǒ zuò gōngjiāochē shàngbān",
        audioText = "我坐公交车上班。",
        options = listOf(
            ExerciseOption(id = "u10_s1_p1_q7_o1", text = "Saya naik bus pergi kerja.", isCorrect = true),
            ExerciseOption(id = "u10_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya naik bus pergi kerja."
    ),
    Exercise(
        id = "u10_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di jalan kendaraan sangat banyak.\" (arti 车 = ________)",
        hanziPrompt = "路上 车 很 多",
        pinyinPrompt = "Lùshàng chē hěn duō",
        audioText = "路上车很多。",
        options = listOf(
            ExerciseOption(id = "u10_s1_p1_q8_o1", text = "kendaraan", isCorrect = true),
            ExerciseOption(id = "u10_s1_p1_q8_o2", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q8_o3", text = "taksi", isCorrect = false),
            ExerciseOption(id = "u10_s1_p1_q8_o4", text = "menyetir", isCorrect = false)
        ),
        correctAnswer = "kendaraan"
    ),
    Exercise(
        id = "u10_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di jalan kendaraan sangat banyak.",
        audioText = "路上车很多。",
        wordChips = listOf(
            WordChip(id = "u10_s1_p1_q9_c1", hanzi = "路上", pinyin = "Lùshàng"),
            WordChip(id = "u10_s1_p1_q9_c2", hanzi = "车", pinyin = "chē"),
            WordChip(id = "u10_s1_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u10_s1_p1_q9_c4", hanzi = "多", pinyin = "duō")
        ),
        correctOrder = listOf("路上", "车", "很", "多"),
        correctAnswer = "路上车很多"
    ),
    Exercise(
        id = "u10_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya naik bus pergi kerja.",
        audioText = "我坐公交车上班。",
        wordChips = listOf(
            WordChip(id = "u10_s1_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u10_s1_p1_q10_c2", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u10_s1_p1_q10_c3", hanzi = "公交车", pinyin = "gōngjiāochē"),
            WordChip(id = "u10_s1_p1_q10_c4", hanzi = "上班", pinyin = "shàngbān")
        ),
        correctOrder = listOf("我", "坐", "公交车", "上班"),
        correctAnswer = "我坐公交车上班"
    )
)

val bab10Stage1Part2Exercises = listOf(
    Exercise(
        id = "u10_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "车",
        pinyinPrompt = "chē",
        audioText = "车",
        options = listOf(
            ExerciseOption(id = "u10_s1_p2_q1_o1", text = "kendaraan / mobil", imageRes = R.drawable.art_trans_car, isCorrect = true),
            ExerciseOption(id = "u10_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kendaraan / mobil"
    ),
    Exercise(
        id = "u10_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "坐",
        pinyinPrompt = "zuò",
        audioText = "坐",
        options = listOf(
            ExerciseOption(id = "u10_s1_p2_q2_o1", text = "naik / duduk", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u10_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "naik / duduk"
    ),
    Exercise(
        id = "u10_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s1_p2_mp1", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s1_p2_mp2", left = "坐", leftPinyin = "zuò", right = "naik / duduk"),
            MatchPair(id = "u10_s1_p2_mp3", left = "出租车", leftPinyin = "chūzūchē", right = "taksi"),
            MatchPair(id = "u10_s1_p2_mp4", left = "开", leftPinyin = "kāi", right = "menyetir / membuka")
        )
    ),
    Exercise(
        id = "u10_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "车",
        pinyinPrompt = "chē",
        audioText = "车",
        targetWord = "车",
        correctAnswer = "che",
        keyboardKeys = listOf("c", "h", "e")
    ),
    Exercise(
        id = "u10_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "坐",
        pinyinPrompt = "zuò",
        audioText = "坐",
        targetWord = "坐",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o")
    ),
    Exercise(
        id = "u10_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "早高峰 路上 的 车 有点儿 堵",
        pinyinPrompt = "Zǎogāofēng lùshàng de chē yǒudiǎnr dǔ",
        audioText = "早高峰路上的车有点儿堵。",
        options = listOf(
            ExerciseOption(id = "u10_s1_p2_q6_o1", text = "Jam sibuk pagi kendaraan di jalan agak macet.", isCorrect = true),
            ExerciseOption(id = "u10_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Jam sibuk pagi kendaraan di jalan agak macet."
    ),
    Exercise(
        id = "u10_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 坐 地铁 去 市中心 吧",
        pinyinPrompt = "Wǒmen zuò dìtiě qù shìzhōngxīn ba",
        audioText = "我们坐地铁去市中心吧。",
        options = listOf(
            ExerciseOption(id = "u10_s1_p2_q7_o1", text = "Kita naik MRT pergi ke pusat kota yuk.", isCorrect = true),
            ExerciseOption(id = "u10_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kita naik MRT pergi ke pusat kota yuk."
    ),
    Exercise(
        id = "u10_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Jam sibuk pagi kendaraan di jalan agak macet.\" (arti 车 = ________)",
        hanziPrompt = "早高峰 路上 的 车 有点儿 堵",
        pinyinPrompt = "Zǎogāofēng lùshàng de chē yǒudiǎnr dǔ",
        audioText = "早高峰路上的车有点儿堵。",
        options = listOf(
            ExerciseOption(id = "u10_s1_p2_q8_o1", text = "kendaraan", isCorrect = true),
            ExerciseOption(id = "u10_s1_p2_q8_o2", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q8_o3", text = "taksi", isCorrect = false),
            ExerciseOption(id = "u10_s1_p2_q8_o4", text = "menyetir", isCorrect = false)
        ),
        correctAnswer = "kendaraan"
    ),
    Exercise(
        id = "u10_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Jam sibuk pagi kendaraan di jalan agak macet.",
        audioText = "早高峰路上的车有点儿堵。",
        wordChips = listOf(
            WordChip(id = "u10_s1_p2_q9_c1", hanzi = "早高峰", pinyin = "Zǎogāofēng"),
            WordChip(id = "u10_s1_p2_q9_c2", hanzi = "路上", pinyin = "lùshàng"),
            WordChip(id = "u10_s1_p2_q9_c3", hanzi = "的", pinyin = "de"),
            WordChip(id = "u10_s1_p2_q9_c4", hanzi = "车", pinyin = "chē"),
            WordChip(id = "u10_s1_p2_q9_c5", hanzi = "有点儿", pinyin = "yǒudiǎnr"),
            WordChip(id = "u10_s1_p2_q9_c6", hanzi = "堵", pinyin = "dǔ")
        ),
        correctOrder = listOf("早高峰", "路上", "的", "车", "有点儿", "堵"),
        correctAnswer = "早高峰路上的车有点儿堵"
    ),
    Exercise(
        id = "u10_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kita naik MRT pergi ke pusat kota yuk.",
        audioText = "我们坐地铁去市中心吧。",
        wordChips = listOf(
            WordChip(id = "u10_s1_p2_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u10_s1_p2_q10_c2", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u10_s1_p2_q10_c3", hanzi = "地铁", pinyin = "dìtiě"),
            WordChip(id = "u10_s1_p2_q10_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u10_s1_p2_q10_c5", hanzi = "市中心", pinyin = "shìzhōngxīn"),
            WordChip(id = "u10_s1_p2_q10_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("我们", "坐", "地铁", "去", "市中心", "吧"),
        correctAnswer = "我们坐地铁去市中心吧"
    )
)
