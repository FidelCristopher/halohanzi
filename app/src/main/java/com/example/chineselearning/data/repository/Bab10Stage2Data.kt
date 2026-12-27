package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 2: Taksi & Menyetir
 * Kosakata: 出租车 (chūzūchē), 开 (kāi)
 */

val bab10Stage2Part1Exercises = listOf(
    Exercise(
        id = "u10_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "出租车",
        pinyinPrompt = "chūzūchē",
        audioText = "出租车",
        options = listOf(
            ExerciseOption(id = "u10_s2_p1_q1_o1", text = "taksi", imageRes = R.drawable.art_trans_taxi, isCorrect = true),
            ExerciseOption(id = "u10_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "taksi"
    ),
    Exercise(
        id = "u10_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "开",
        pinyinPrompt = "kāi",
        audioText = "开",
        options = listOf(
            ExerciseOption(id = "u10_s2_p1_q2_o1", text = "menyetir / membuka", imageRes = R.drawable.art_trans_car, isCorrect = true),
            ExerciseOption(id = "u10_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menyetir / membuka"
    ),
    Exercise(
        id = "u10_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s2_p1_mp1", left = "出租车", leftPinyin = "chūzūchē", right = "taksi"),
            MatchPair(id = "u10_s2_p1_mp2", left = "开", leftPinyin = "kāi", right = "menyetir / membuka"),
            MatchPair(id = "u10_s2_p1_mp3", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s2_p1_mp4", left = "坐", leftPinyin = "zuò", right = "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "出租车",
        pinyinPrompt = "chūzūchē",
        audioText = "出租车",
        targetWord = "出租车",
        correctAnswer = "chuzuche",
        keyboardKeys = listOf("c", "h", "u", "z", "u", "c", "h", "e")
    ),
    Exercise(
        id = "u10_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "开",
        pinyinPrompt = "kāi",
        audioText = "开",
        targetWord = "开",
        correctAnswer = "kai",
        keyboardKeys = listOf("k", "a", "i")
    ),
    Exercise(
        id = "u10_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 打 出租车 去",
        pinyinPrompt = "Wǒmen dǎ chūzūchē qù",
        audioText = "我们打出租车去。",
        options = listOf(
            ExerciseOption(id = "u10_s2_p1_q6_o1", text = "Kita naik taksi ke sana.", isCorrect = true),
            ExerciseOption(id = "u10_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kita naik taksi ke sana."
    ),
    Exercise(
        id = "u10_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "爸爸 会 开 汽车",
        pinyinPrompt = "Bàba huì kāi qìchē",
        audioText = "爸爸会开汽车。",
        options = listOf(
            ExerciseOption(id = "u10_s2_p1_q7_o1", text = "Ayah bisa menyetir mobil.", isCorrect = true),
            ExerciseOption(id = "u10_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ayah bisa menyetir mobil."
    ),
    Exercise(
        id = "u10_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kita naik taksi ke sana.\" (arti 出租车 = ________)",
        hanziPrompt = "我们 打 出租车 去",
        pinyinPrompt = "Wǒmen dǎ chūzūchē qù",
        audioText = "我们打出租车去。",
        options = listOf(
            ExerciseOption(id = "u10_s2_p1_q8_o1", text = "taksi", isCorrect = true),
            ExerciseOption(id = "u10_s2_p1_q8_o2", text = "kendaraan", isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q8_o3", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s2_p1_q8_o4", text = "menyetir", isCorrect = false)
        ),
        correctAnswer = "taksi"
    ),
    Exercise(
        id = "u10_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kita naik taksi ke sana.",
        audioText = "我们打出租车去。",
        wordChips = listOf(
            WordChip(id = "u10_s2_p1_q9_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u10_s2_p1_q9_c2", hanzi = "打", pinyin = "dǎ"),
            WordChip(id = "u10_s2_p1_q9_c3", hanzi = "出租车", pinyin = "chūzūchē"),
            WordChip(id = "u10_s2_p1_q9_c4", hanzi = "去", pinyin = "qù")
        ),
        correctOrder = listOf("我们", "打", "出租车", "去"),
        correctAnswer = "我们打出租车去"
    ),
    Exercise(
        id = "u10_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Ayah bisa menyetir mobil.",
        audioText = "爸爸会开汽车。",
        wordChips = listOf(
            WordChip(id = "u10_s2_p1_q10_c1", hanzi = "爸爸", pinyin = "Bàba"),
            WordChip(id = "u10_s2_p1_q10_c2", hanzi = "会", pinyin = "huì"),
            WordChip(id = "u10_s2_p1_q10_c3", hanzi = "开", pinyin = "kāi"),
            WordChip(id = "u10_s2_p1_q10_c4", hanzi = "汽车", pinyin = "qìchē")
        ),
        correctOrder = listOf("爸爸", "会", "开", "汽车"),
        correctAnswer = "爸爸会开汽车"
    )
)

val bab10Stage2Part2Exercises = listOf(
    Exercise(
        id = "u10_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "出租车",
        pinyinPrompt = "chūzūchē",
        audioText = "出租车",
        options = listOf(
            ExerciseOption(id = "u10_s2_p2_q1_o1", text = "taksi", imageRes = R.drawable.art_trans_taxi, isCorrect = true),
            ExerciseOption(id = "u10_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "taksi"
    ),
    Exercise(
        id = "u10_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "开",
        pinyinPrompt = "kāi",
        audioText = "开",
        options = listOf(
            ExerciseOption(id = "u10_s2_p2_q2_o1", text = "menyetir / membuka", imageRes = R.drawable.art_trans_car, isCorrect = true),
            ExerciseOption(id = "u10_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menyetir / membuka"
    ),
    Exercise(
        id = "u10_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s2_p2_mp1", left = "出租车", leftPinyin = "chūzūchē", right = "taksi"),
            MatchPair(id = "u10_s2_p2_mp2", left = "开", leftPinyin = "kāi", right = "menyetir / membuka"),
            MatchPair(id = "u10_s2_p2_mp3", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s2_p2_mp4", left = "坐", leftPinyin = "zuò", right = "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "出租车",
        pinyinPrompt = "chūzūchē",
        audioText = "出租车",
        targetWord = "出租车",
        correctAnswer = "chuzuche",
        keyboardKeys = listOf("c", "h", "u", "z", "u", "c", "h", "e")
    ),
    Exercise(
        id = "u10_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "开",
        pinyinPrompt = "kāi",
        audioText = "开",
        targetWord = "开",
        correctAnswer = "kai",
        keyboardKeys = listOf("k", "a", "i")
    ),
    Exercise(
        id = "u10_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "外面 下大雨 了咱们 坐 出租车 吧",
        pinyinPrompt = "Wàimiàn xiàdàyǔ lezánmen zuò chūzūchē ba",
        audioText = "外面下大雨了咱们坐出租车吧。",
        options = listOf(
            ExerciseOption(id = "u10_s2_p2_q6_o1", text = "Di luar hujan deras, kita naik taksi saja ya.", isCorrect = true),
            ExerciseOption(id = "u10_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di luar hujan deras, kita naik taksi saja ya."
    ),
    Exercise(
        id = "u10_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请帮 我 开 一下 窗户 透气",
        pinyinPrompt = "Qǐngbāng wǒ kāi yíxià chuānghu tòuqì",
        audioText = "请帮我开一下窗户透气。",
        options = listOf(
            ExerciseOption(id = "u10_s2_p2_q7_o1", text = "Tolong bukakan jendela sebentar agar udara masuk.", isCorrect = true),
            ExerciseOption(id = "u10_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong bukakan jendela sebentar agar udara masuk."
    ),
    Exercise(
        id = "u10_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di luar hujan deras, kita naik taksi saja ya.\" (arti 出租车 = ________)",
        hanziPrompt = "外面 下大雨 了咱们 坐 出租车 吧",
        pinyinPrompt = "Wàimiàn xiàdàyǔ lezánmen zuò chūzūchē ba",
        audioText = "外面下大雨了咱们坐出租车吧。",
        options = listOf(
            ExerciseOption(id = "u10_s2_p2_q8_o1", text = "taksi", isCorrect = true),
            ExerciseOption(id = "u10_s2_p2_q8_o2", text = "kendaraan", isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q8_o3", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s2_p2_q8_o4", text = "menyetir", isCorrect = false)
        ),
        correctAnswer = "taksi"
    ),
    Exercise(
        id = "u10_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di luar hujan deras, kita naik taksi saja ya.",
        audioText = "外面下大雨了咱们坐出租车吧。",
        wordChips = listOf(
            WordChip(id = "u10_s2_p2_q9_c1", hanzi = "外面", pinyin = "Wàimiàn"),
            WordChip(id = "u10_s2_p2_q9_c2", hanzi = "下大雨", pinyin = "xiàdàyǔ"),
            WordChip(id = "u10_s2_p2_q9_c3", hanzi = "了咱们", pinyin = "lezánmen"),
            WordChip(id = "u10_s2_p2_q9_c4", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u10_s2_p2_q9_c5", hanzi = "出租车", pinyin = "chūzūchē"),
            WordChip(id = "u10_s2_p2_q9_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("外面", "下大雨", "了咱们", "坐", "出租车", "吧"),
        correctAnswer = "外面下大雨了咱们坐出租车吧"
    ),
    Exercise(
        id = "u10_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tolong bukakan jendela sebentar agar udara masuk.",
        audioText = "请帮我开一下窗户透气。",
        wordChips = listOf(
            WordChip(id = "u10_s2_p2_q10_c1", hanzi = "请帮", pinyin = "Qǐngbāng"),
            WordChip(id = "u10_s2_p2_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u10_s2_p2_q10_c3", hanzi = "开", pinyin = "kāi"),
            WordChip(id = "u10_s2_p2_q10_c4", hanzi = "一下", pinyin = "yíxià"),
            WordChip(id = "u10_s2_p2_q10_c5", hanzi = "窗户", pinyin = "chuānghu"),
            WordChip(id = "u10_s2_p2_q10_c6", hanzi = "透气", pinyin = "tòuqì")
        ),
        correctOrder = listOf("请帮", "我", "开", "一下", "窗户", "透气"),
        correctAnswer = "请帮我开一下窗户透气"
    )
)
