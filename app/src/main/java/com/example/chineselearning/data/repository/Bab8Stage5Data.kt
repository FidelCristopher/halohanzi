package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 5: Terlalu, Pakaian & Memakai
 * Kosakata: 太 (tài), 衣服 (yīfu), 穿 (chuān)
 */

val bab8Stage5Part1Exercises = listOf(
    Exercise(
        id = "u8_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "太",
        pinyinPrompt = "tài",
        audioText = "太",
        options = listOf(
            ExerciseOption(id = "u8_s5_p1_q1_o1", text = "terlalu / sangat", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u8_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "terlalu / sangat"
    ),
    Exercise(
        id = "u8_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "衣服",
        pinyinPrompt = "yīfu",
        audioText = "衣服",
        options = listOf(
            ExerciseOption(id = "u8_s5_p1_q2_o1", text = "pakaian / baju", imageRes = R.drawable.art_cloth_shirt, isCorrect = true),
            ExerciseOption(id = "u8_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pakaian / baju"
    ),
    Exercise(
        id = "u8_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s5_p1_mp1", left = "太", leftPinyin = "tài", right = "terlalu / sangat"),
            MatchPair(id = "u8_s5_p1_mp2", left = "衣服", leftPinyin = "yīfu", right = "pakaian / baju"),
            MatchPair(id = "u8_s5_p1_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s5_p1_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "太",
        pinyinPrompt = "tài",
        audioText = "太",
        targetWord = "太",
        correctAnswer = "tai",
        keyboardKeys = listOf("t", "a", "i")
    ),
    Exercise(
        id = "u8_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "衣服",
        pinyinPrompt = "yīfu",
        audioText = "衣服",
        targetWord = "衣服",
        correctAnswer = "yifu",
        keyboardKeys = listOf("y", "i", "f", "u")
    ),
    Exercise(
        id = "u8_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 个 太 贵 了",
        pinyinPrompt = "Zhè gè tài guì le",
        audioText = "这个太贵了。",
        options = listOf(
            ExerciseOption(id = "u8_s5_p1_q6_o1", text = "Ini terlalu mahal.", isCorrect = true),
            ExerciseOption(id = "u8_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ini terlalu mahal."
    ),
    Exercise(
        id = "u8_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 穿 什么 衣服",
        pinyinPrompt = "Jīntiān chuān shénme yīfu",
        audioText = "今天穿什么衣服。",
        options = listOf(
            ExerciseOption(id = "u8_s5_p1_q7_o1", text = "Hari ini pakai baju apa?", isCorrect = true),
            ExerciseOption(id = "u8_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini pakai baju apa?"
    ),
    Exercise(
        id = "u8_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ini terlalu mahal.\" (arti 太 = ________)",
        hanziPrompt = "这 个 太 贵 了",
        pinyinPrompt = "Zhè gè tài guì le",
        audioText = "这个太贵了。",
        options = listOf(
            ExerciseOption(id = "u8_s5_p1_q8_o1", text = "terlalu", isCorrect = true),
            ExerciseOption(id = "u8_s5_p1_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s5_p1_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "terlalu"
    ),
    Exercise(
        id = "u8_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ini terlalu mahal.",
        audioText = "这个太贵了。",
        wordChips = listOf(
            WordChip(id = "u8_s5_p1_q9_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u8_s5_p1_q9_c2", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u8_s5_p1_q9_c3", hanzi = "太", pinyin = "tài"),
            WordChip(id = "u8_s5_p1_q9_c4", hanzi = "贵", pinyin = "guì"),
            WordChip(id = "u8_s5_p1_q9_c5", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("这", "个", "太", "贵", "了"),
        correctAnswer = "这个太贵了"
    ),
    Exercise(
        id = "u8_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari ini pakai baju apa?",
        audioText = "今天穿什么衣服。",
        wordChips = listOf(
            WordChip(id = "u8_s5_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u8_s5_p1_q10_c2", hanzi = "穿", pinyin = "chuān"),
            WordChip(id = "u8_s5_p1_q10_c3", hanzi = "什么", pinyin = "shénme"),
            WordChip(id = "u8_s5_p1_q10_c4", hanzi = "衣服", pinyin = "yīfu")
        ),
        correctOrder = listOf("今天", "穿", "什么", "衣服"),
        correctAnswer = "今天穿什么衣服"
    )
)

val bab8Stage5Part2Exercises = listOf(
    Exercise(
        id = "u8_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "衣服",
        pinyinPrompt = "yīfu",
        audioText = "衣服",
        options = listOf(
            ExerciseOption(id = "u8_s5_p2_q1_o1", text = "pakaian / baju", imageRes = R.drawable.art_cloth_shirt, isCorrect = true),
            ExerciseOption(id = "u8_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pakaian / baju"
    ),
    Exercise(
        id = "u8_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "穿",
        pinyinPrompt = "chuān",
        audioText = "穿",
        options = listOf(
            ExerciseOption(id = "u8_s5_p2_q2_o1", text = "memakai (baju)", imageRes = R.drawable.art_cloth_shirt, isCorrect = true),
            ExerciseOption(id = "u8_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "memakai (baju)"
    ),
    Exercise(
        id = "u8_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s5_p2_mp1", left = "衣服", leftPinyin = "yīfu", right = "pakaian / baju"),
            MatchPair(id = "u8_s5_p2_mp2", left = "穿", leftPinyin = "chuān", right = "memakai (baju)"),
            MatchPair(id = "u8_s5_p2_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s5_p2_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "衣服",
        pinyinPrompt = "yīfu",
        audioText = "衣服",
        targetWord = "衣服",
        correctAnswer = "yifu",
        keyboardKeys = listOf("y", "i", "f", "u")
    ),
    Exercise(
        id = "u8_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "穿",
        pinyinPrompt = "chuān",
        audioText = "穿",
        targetWord = "穿",
        correctAnswer = "chuan",
        keyboardKeys = listOf("c", "h", "u", "a", "n")
    ),
    Exercise(
        id = "u8_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这件 衣服太 好看 了我 想 试穿",
        pinyinPrompt = "Zhèjiàn yīfutài hǎokàn lewǒ xiǎng shìchuān",
        audioText = "这件衣服太好看了我想试穿。",
        options = listOf(
            ExerciseOption(id = "u8_s5_p2_q6_o1", text = "Baju ini bagus sekali, saya ingin mencobanya.", isCorrect = true),
            ExerciseOption(id = "u8_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Baju ini bagus sekali, saya ingin mencobanya."
    ),
    Exercise(
        id = "u8_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "外面 有点儿 冷多 穿一 件 衣服",
        pinyinPrompt = "Wàimiàn yǒudiǎnr lěngduō chuānyí jiàn yīfu",
        audioText = "外面有点儿冷多穿一件衣服。",
        options = listOf(
            ExerciseOption(id = "u8_s5_p2_q7_o1", text = "Di luar agak dingin, pakailah satu lapis baju lagi.", isCorrect = true),
            ExerciseOption(id = "u8_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di luar agak dingin, pakailah satu lapis baju lagi."
    ),
    Exercise(
        id = "u8_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Baju ini bagus sekali, saya ingin mencobanya.\" (arti 衣服 = ________)",
        hanziPrompt = "这件 衣服太 好看 了我 想 试穿",
        pinyinPrompt = "Zhèjiàn yīfutài hǎokàn lewǒ xiǎng shìchuān",
        audioText = "这件衣服太好看了我想试穿。",
        options = listOf(
            ExerciseOption(id = "u8_s5_p2_q8_o1", text = "pakaian", isCorrect = true),
            ExerciseOption(id = "u8_s5_p2_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s5_p2_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "pakaian"
    ),
    Exercise(
        id = "u8_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Baju ini bagus sekali, saya ingin mencobanya.",
        audioText = "这件衣服太好看了我想试穿。",
        wordChips = listOf(
            WordChip(id = "u8_s5_p2_q9_c1", hanzi = "这件", pinyin = "Zhèjiàn"),
            WordChip(id = "u8_s5_p2_q9_c2", hanzi = "衣服太", pinyin = "yīfutài"),
            WordChip(id = "u8_s5_p2_q9_c3", hanzi = "好看", pinyin = "hǎokàn"),
            WordChip(id = "u8_s5_p2_q9_c4", hanzi = "了我", pinyin = "lewǒ"),
            WordChip(id = "u8_s5_p2_q9_c5", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u8_s5_p2_q9_c6", hanzi = "试穿", pinyin = "shìchuān")
        ),
        correctOrder = listOf("这件", "衣服太", "好看", "了我", "想", "试穿"),
        correctAnswer = "这件衣服太好看了我想试穿"
    ),
    Exercise(
        id = "u8_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di luar agak dingin, pakailah satu lapis baju lagi.",
        audioText = "外面有点儿冷多穿一件衣服。",
        wordChips = listOf(
            WordChip(id = "u8_s5_p2_q10_c1", hanzi = "外面", pinyin = "Wàimiàn"),
            WordChip(id = "u8_s5_p2_q10_c2", hanzi = "有点儿", pinyin = "yǒudiǎnr"),
            WordChip(id = "u8_s5_p2_q10_c3", hanzi = "冷多", pinyin = "lěngduō"),
            WordChip(id = "u8_s5_p2_q10_c4", hanzi = "穿一", pinyin = "chuānyí"),
            WordChip(id = "u8_s5_p2_q10_c5", hanzi = "件", pinyin = "jiàn"),
            WordChip(id = "u8_s5_p2_q10_c6", hanzi = "衣服", pinyin = "yīfu")
        ),
        correctOrder = listOf("外面", "有点儿", "冷多", "穿一", "件", "衣服"),
        correctAnswer = "外面有点儿冷多穿一件衣服"
    )
)
