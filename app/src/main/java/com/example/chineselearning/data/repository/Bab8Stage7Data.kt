package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 7: Sedikit & Agak
 * Kosakata: 一点儿 (yìdiǎnr), 有点儿 (yǒudiǎnr)
 */

val bab8Stage7Part1Exercises = listOf(
    Exercise(
        id = "u8_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一点儿",
        pinyinPrompt = "yìdiǎnr",
        audioText = "一点儿",
        options = listOf(
            ExerciseOption(id = "u8_s7_p1_q1_o1", text = "sedikit", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u8_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sedikit"
    ),
    Exercise(
        id = "u8_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "有点儿",
        pinyinPrompt = "yǒudiǎnr",
        audioText = "有点儿",
        options = listOf(
            ExerciseOption(id = "u8_s7_p1_q2_o1", text = "agak", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u8_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "agak"
    ),
    Exercise(
        id = "u8_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s7_p1_mp1", left = "一点儿", leftPinyin = "yìdiǎnr", right = "sedikit"),
            MatchPair(id = "u8_s7_p1_mp2", left = "有点儿", leftPinyin = "yǒudiǎnr", right = "agak"),
            MatchPair(id = "u8_s7_p1_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s7_p1_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一点儿",
        pinyinPrompt = "yìdiǎnr",
        audioText = "一点儿",
        targetWord = "一点儿",
        correctAnswer = "yidianr",
        keyboardKeys = listOf("y", "i", "d", "i", "a", "n", "r")
    ),
    Exercise(
        id = "u8_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "有点儿",
        pinyinPrompt = "yǒudiǎnr",
        audioText = "有点儿",
        targetWord = "有点儿",
        correctAnswer = "youdianr",
        keyboardKeys = listOf("y", "o", "u", "d", "i", "a", "n", "r")
    ),
    Exercise(
        id = "u8_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 便宜 一点儿 吧",
        pinyinPrompt = "Qǐng piányi yìdiǎnr ba",
        audioText = "请便宜一点儿吧。",
        options = listOf(
            ExerciseOption(id = "u8_s7_p1_q6_o1", text = "Tolong murahkan sedikit ya.", isCorrect = true),
            ExerciseOption(id = "u8_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong murahkan sedikit ya."
    ),
    Exercise(
        id = "u8_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 双 鞋 有点儿 大",
        pinyinPrompt = "Zhè shuāng xié yǒudiǎnr dà",
        audioText = "这双鞋有点儿大。",
        options = listOf(
            ExerciseOption(id = "u8_s7_p1_q7_o1", text = "Sepatu ini agak kebesaran.", isCorrect = true),
            ExerciseOption(id = "u8_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sepatu ini agak kebesaran."
    ),
    Exercise(
        id = "u8_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tolong murahkan sedikit ya.\" (arti 一点儿 = ________)",
        hanziPrompt = "请 便宜 一点儿 吧",
        pinyinPrompt = "Qǐng piányi yìdiǎnr ba",
        audioText = "请便宜一点儿吧。",
        options = listOf(
            ExerciseOption(id = "u8_s7_p1_q8_o1", text = "sedikit", isCorrect = true),
            ExerciseOption(id = "u8_s7_p1_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s7_p1_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "sedikit"
    ),
    Exercise(
        id = "u8_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tolong murahkan sedikit ya.",
        audioText = "请便宜一点儿吧。",
        wordChips = listOf(
            WordChip(id = "u8_s7_p1_q9_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u8_s7_p1_q9_c2", hanzi = "便宜", pinyin = "piányi"),
            WordChip(id = "u8_s7_p1_q9_c3", hanzi = "一点儿", pinyin = "yìdiǎnr"),
            WordChip(id = "u8_s7_p1_q9_c4", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("请", "便宜", "一点儿", "吧"),
        correctAnswer = "请便宜一点儿吧"
    ),
    Exercise(
        id = "u8_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sepatu ini agak kebesaran.",
        audioText = "这双鞋有点儿大。",
        wordChips = listOf(
            WordChip(id = "u8_s7_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u8_s7_p1_q10_c2", hanzi = "双", pinyin = "shuāng"),
            WordChip(id = "u8_s7_p1_q10_c3", hanzi = "鞋", pinyin = "xié"),
            WordChip(id = "u8_s7_p1_q10_c4", hanzi = "有点儿", pinyin = "yǒudiǎnr"),
            WordChip(id = "u8_s7_p1_q10_c5", hanzi = "大", pinyin = "dà")
        ),
        correctOrder = listOf("这", "双", "鞋", "有点儿", "大"),
        correctAnswer = "这双鞋有点儿大"
    )
)

val bab8Stage7Part2Exercises = listOf(
    Exercise(
        id = "u8_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一点儿",
        pinyinPrompt = "yìdiǎnr",
        audioText = "一点儿",
        options = listOf(
            ExerciseOption(id = "u8_s7_p2_q1_o1", text = "sedikit", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u8_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sedikit"
    ),
    Exercise(
        id = "u8_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "有点儿",
        pinyinPrompt = "yǒudiǎnr",
        audioText = "有点儿",
        options = listOf(
            ExerciseOption(id = "u8_s7_p2_q2_o1", text = "agak", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u8_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "agak"
    ),
    Exercise(
        id = "u8_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s7_p2_mp1", left = "一点儿", leftPinyin = "yìdiǎnr", right = "sedikit"),
            MatchPair(id = "u8_s7_p2_mp2", left = "有点儿", leftPinyin = "yǒudiǎnr", right = "agak"),
            MatchPair(id = "u8_s7_p2_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s7_p2_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一点儿",
        pinyinPrompt = "yìdiǎnr",
        audioText = "一点儿",
        targetWord = "一点儿",
        correctAnswer = "yidianr",
        keyboardKeys = listOf("y", "i", "d", "i", "a", "n", "r")
    ),
    Exercise(
        id = "u8_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "有点儿",
        pinyinPrompt = "yǒudiǎnr",
        audioText = "有点儿",
        targetWord = "有点儿",
        correctAnswer = "youdianr",
        keyboardKeys = listOf("y", "o", "u", "d", "i", "a", "n", "r")
    ),
    Exercise(
        id = "u8_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这件衣服 有点儿 贵能 便宜 一点儿 吗",
        pinyinPrompt = "Zhèjiànyīfu yǒudiǎnr guìnéng piányi yìdiǎnr ma",
        audioText = "这件衣服有点儿贵能便宜一点儿吗。",
        options = listOf(
            ExerciseOption(id = "u8_s7_p2_q6_o1", text = "Baju ini agak mahal, bisa kurang sedikit harganya?", isCorrect = true),
            ExerciseOption(id = "u8_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Baju ini agak mahal, bisa kurang sedikit harganya?"
    ),
    Exercise(
        id = "u8_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我渴 了 想 喝 一点儿 温水",
        pinyinPrompt = "Wǒkě le xiǎng hē yìdiǎnr wēnshuǐ",
        audioText = "我渴了想喝一点儿温水。",
        options = listOf(
            ExerciseOption(id = "u8_s7_p2_q7_o1", text = "Saya haus, ingin minum sedikit air hangat.", isCorrect = true),
            ExerciseOption(id = "u8_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya haus, ingin minum sedikit air hangat."
    ),
    Exercise(
        id = "u8_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Baju ini agak mahal, bisa kurang sedikit harganya?\" (arti 一点儿 = ________)",
        hanziPrompt = "这件衣服 有点儿 贵能 便宜 一点儿 吗",
        pinyinPrompt = "Zhèjiànyīfu yǒudiǎnr guìnéng piányi yìdiǎnr ma",
        audioText = "这件衣服有点儿贵能便宜一点儿吗。",
        options = listOf(
            ExerciseOption(id = "u8_s7_p2_q8_o1", text = "sedikit", isCorrect = true),
            ExerciseOption(id = "u8_s7_p2_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s7_p2_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "sedikit"
    ),
    Exercise(
        id = "u8_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Baju ini agak mahal, bisa kurang sedikit harganya?",
        audioText = "这件衣服有点儿贵能便宜一点儿吗。",
        wordChips = listOf(
            WordChip(id = "u8_s7_p2_q9_c1", hanzi = "这件衣服", pinyin = "Zhèjiànyīfu"),
            WordChip(id = "u8_s7_p2_q9_c2", hanzi = "有点儿", pinyin = "yǒudiǎnr"),
            WordChip(id = "u8_s7_p2_q9_c3", hanzi = "贵能", pinyin = "guìnéng"),
            WordChip(id = "u8_s7_p2_q9_c4", hanzi = "便宜", pinyin = "piányi"),
            WordChip(id = "u8_s7_p2_q9_c5", hanzi = "一点儿", pinyin = "yìdiǎnr"),
            WordChip(id = "u8_s7_p2_q9_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("这件衣服", "有点儿", "贵能", "便宜", "一点儿", "吗"),
        correctAnswer = "这件衣服有点儿贵能便宜一点儿吗"
    ),
    Exercise(
        id = "u8_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya haus, ingin minum sedikit air hangat.",
        audioText = "我渴了想喝一点儿温水。",
        wordChips = listOf(
            WordChip(id = "u8_s7_p2_q10_c1", hanzi = "我渴", pinyin = "Wǒkě"),
            WordChip(id = "u8_s7_p2_q10_c2", hanzi = "了", pinyin = "le"),
            WordChip(id = "u8_s7_p2_q10_c3", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u8_s7_p2_q10_c4", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u8_s7_p2_q10_c5", hanzi = "一点儿", pinyin = "yìdiǎnr"),
            WordChip(id = "u8_s7_p2_q10_c6", hanzi = "温水", pinyin = "wēnshuǐ")
        ),
        correctOrder = listOf("我渴", "了", "想", "喝", "一点儿", "温水"),
        correctAnswer = "我渴了想喝一点儿温水"
    )
)
