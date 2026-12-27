package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 1: Angka 1 & 2
 * Kosakata: 一 (yī), 二 (èr)
 */

val bab3Stage1Part1Exercises = listOf(
    Exercise(
        id = "u3_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一",
        pinyinPrompt = "yī",
        audioText = "一",
        options = listOf(
            ExerciseOption(id = "u3_s1_p1_q1_o1", text = "satu", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u3_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "satu"
    ),
    Exercise(
        id = "u3_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "二",
        pinyinPrompt = "èr",
        audioText = "二",
        options = listOf(
            ExerciseOption(id = "u3_s1_p1_q2_o1", text = "dua", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u3_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dua"
    ),
    Exercise(
        id = "u3_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s1_p1_mp1", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s1_p1_mp2", left = "二", leftPinyin = "èr", right = "dua"),
            MatchPair(id = "u3_s1_p1_mp3", left = "三", leftPinyin = "sān", right = "tiga"),
            MatchPair(id = "u3_s1_p1_mp4", left = "四", leftPinyin = "sì", right = "empat")
        )
    ),
    Exercise(
        id = "u3_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一",
        pinyinPrompt = "yī",
        audioText = "一",
        targetWord = "一",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i")
    ),
    Exercise(
        id = "u3_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "二",
        pinyinPrompt = "èr",
        audioText = "二",
        targetWord = "二",
        correctAnswer = "er",
        keyboardKeys = listOf("e", "r")
    ),
    Exercise(
        id = "u3_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 有 一 本书",
        pinyinPrompt = "Wǒ yǒu yì běnshū",
        audioText = "我有一本书。",
        options = listOf(
            ExerciseOption(id = "u3_s1_p1_q6_o1", text = "Saya punya satu buku.", isCorrect = true),
            ExerciseOption(id = "u3_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya punya satu buku."
    ),
    Exercise(
        id = "u3_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "现在 是 二 月",
        pinyinPrompt = "Xiànzài shì èr yuè",
        audioText = "现在是二月。",
        options = listOf(
            ExerciseOption(id = "u3_s1_p1_q7_o1", text = "Sekarang adalah bulan Februari.", isCorrect = true),
            ExerciseOption(id = "u3_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sekarang adalah bulan Februari."
    ),
    Exercise(
        id = "u3_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya punya satu buku.\" (arti 一 = ________)",
        hanziPrompt = "我 有 一 本书",
        pinyinPrompt = "Wǒ yǒu yì běnshū",
        audioText = "我有一本书。",
        options = listOf(
            ExerciseOption(id = "u3_s1_p1_q8_o1", text = "satu", isCorrect = true),
            ExerciseOption(id = "u3_s1_p1_q8_o2", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q8_o3", text = "tiga", isCorrect = false),
            ExerciseOption(id = "u3_s1_p1_q8_o4", text = "empat", isCorrect = false)
        ),
        correctAnswer = "satu"
    ),
    Exercise(
        id = "u3_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya punya satu buku.",
        audioText = "我有一本书。",
        wordChips = listOf(
            WordChip(id = "u3_s1_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u3_s1_p1_q9_c2", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u3_s1_p1_q9_c3", hanzi = "一", pinyin = "yì"),
            WordChip(id = "u3_s1_p1_q9_c4", hanzi = "本书", pinyin = "běnshū")
        ),
        correctOrder = listOf("我", "有", "一", "本书"),
        correctAnswer = "我有一本书"
    ),
    Exercise(
        id = "u3_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sekarang adalah bulan Februari.",
        audioText = "现在是二月。",
        wordChips = listOf(
            WordChip(id = "u3_s1_p1_q10_c1", hanzi = "现在", pinyin = "Xiànzài"),
            WordChip(id = "u3_s1_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u3_s1_p1_q10_c3", hanzi = "二", pinyin = "èr"),
            WordChip(id = "u3_s1_p1_q10_c4", hanzi = "月", pinyin = "yuè")
        ),
        correctOrder = listOf("现在", "是", "二", "月"),
        correctAnswer = "现在是二月"
    )
)

val bab3Stage1Part2Exercises = listOf(
    Exercise(
        id = "u3_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一",
        pinyinPrompt = "yī",
        audioText = "一",
        options = listOf(
            ExerciseOption(id = "u3_s1_p2_q1_o1", text = "satu", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u3_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "satu"
    ),
    Exercise(
        id = "u3_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "二",
        pinyinPrompt = "èr",
        audioText = "二",
        options = listOf(
            ExerciseOption(id = "u3_s1_p2_q2_o1", text = "dua", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u3_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dua"
    ),
    Exercise(
        id = "u3_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s1_p2_mp1", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s1_p2_mp2", left = "二", leftPinyin = "èr", right = "dua"),
            MatchPair(id = "u3_s1_p2_mp3", left = "三", leftPinyin = "sān", right = "tiga"),
            MatchPair(id = "u3_s1_p2_mp4", left = "四", leftPinyin = "sì", right = "empat")
        )
    ),
    Exercise(
        id = "u3_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一",
        pinyinPrompt = "yī",
        audioText = "一",
        targetWord = "一",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i")
    ),
    Exercise(
        id = "u3_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "二",
        pinyinPrompt = "èr",
        audioText = "二",
        targetWord = "二",
        correctAnswer = "er",
        keyboardKeys = listOf("e", "r")
    ),
    Exercise(
        id = "u3_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请给 我 来 一 杯 热茶",
        pinyinPrompt = "Qǐnggěi wǒ lái yì bēi rèchá",
        audioText = "请给我来一杯热茶。",
        options = listOf(
            ExerciseOption(id = "u3_s1_p2_q6_o1", text = "Tolong beri saya secangkir teh hangat.", isCorrect = true),
            ExerciseOption(id = "u3_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong beri saya secangkir teh hangat."
    ),
    Exercise(
        id = "u3_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 教室 在 二 楼 左边",
        pinyinPrompt = "Wǒmen jiàoshì zài èr lóu zuǒbiān",
        audioText = "我们教室在二楼左边。",
        options = listOf(
            ExerciseOption(id = "u3_s1_p2_q7_o1", text = "Ruang kelas kami ada di lantai dua sebelah kiri.", isCorrect = true),
            ExerciseOption(id = "u3_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ruang kelas kami ada di lantai dua sebelah kiri."
    ),
    Exercise(
        id = "u3_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tolong beri saya secangkir teh hangat.\" (arti 一 = ________)",
        hanziPrompt = "请给 我 来 一 杯 热茶",
        pinyinPrompt = "Qǐnggěi wǒ lái yì bēi rèchá",
        audioText = "请给我来一杯热茶。",
        options = listOf(
            ExerciseOption(id = "u3_s1_p2_q8_o1", text = "satu", isCorrect = true),
            ExerciseOption(id = "u3_s1_p2_q8_o2", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q8_o3", text = "tiga", isCorrect = false),
            ExerciseOption(id = "u3_s1_p2_q8_o4", text = "empat", isCorrect = false)
        ),
        correctAnswer = "satu"
    ),
    Exercise(
        id = "u3_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tolong beri saya secangkir teh hangat.",
        audioText = "请给我来一杯热茶。",
        wordChips = listOf(
            WordChip(id = "u3_s1_p2_q9_c1", hanzi = "请给", pinyin = "Qǐnggěi"),
            WordChip(id = "u3_s1_p2_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u3_s1_p2_q9_c3", hanzi = "来", pinyin = "lái"),
            WordChip(id = "u3_s1_p2_q9_c4", hanzi = "一", pinyin = "yì"),
            WordChip(id = "u3_s1_p2_q9_c5", hanzi = "杯", pinyin = "bēi"),
            WordChip(id = "u3_s1_p2_q9_c6", hanzi = "热茶", pinyin = "rèchá")
        ),
        correctOrder = listOf("请给", "我", "来", "一", "杯", "热茶"),
        correctAnswer = "请给我来一杯热茶"
    ),
    Exercise(
        id = "u3_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Ruang kelas kami ada di lantai dua sebelah kiri.",
        audioText = "我们教室在二楼左边。",
        wordChips = listOf(
            WordChip(id = "u3_s1_p2_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u3_s1_p2_q10_c2", hanzi = "教室", pinyin = "jiàoshì"),
            WordChip(id = "u3_s1_p2_q10_c3", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u3_s1_p2_q10_c4", hanzi = "二", pinyin = "èr"),
            WordChip(id = "u3_s1_p2_q10_c5", hanzi = "楼", pinyin = "lóu"),
            WordChip(id = "u3_s1_p2_q10_c6", hanzi = "左边", pinyin = "zuǒbiān")
        ),
        correctOrder = listOf("我们", "教室", "在", "二", "楼", "左边"),
        correctAnswer = "我们教室在二楼左边"
    )
)
