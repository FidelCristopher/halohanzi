package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 6: Potong (Baju) & Baru
 * Kosakata: 件 (jiàn), 新 (xīn)
 */

val bab8Stage6Part1Exercises = listOf(
    Exercise(
        id = "u8_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "件",
        pinyinPrompt = "jiàn",
        audioText = "件",
        options = listOf(
            ExerciseOption(id = "u8_s6_p1_q1_o1", text = "helai / potong (baju)", imageRes = R.drawable.art_cloth_shirt, isCorrect = true),
            ExerciseOption(id = "u8_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "helai / potong (baju)"
    ),
    Exercise(
        id = "u8_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "新",
        pinyinPrompt = "xīn",
        audioText = "新",
        options = listOf(
            ExerciseOption(id = "u8_s6_p1_q2_o1", text = "baru", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u8_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "baru"
    ),
    Exercise(
        id = "u8_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s6_p1_mp1", left = "件", leftPinyin = "jiàn", right = "helai / potong (baju)"),
            MatchPair(id = "u8_s6_p1_mp2", left = "新", leftPinyin = "xīn", right = "baru"),
            MatchPair(id = "u8_s6_p1_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s6_p1_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "件",
        pinyinPrompt = "jiàn",
        audioText = "件",
        targetWord = "件",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n")
    ),
    Exercise(
        id = "u8_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "新",
        pinyinPrompt = "xīn",
        audioText = "新",
        targetWord = "新",
        correctAnswer = "xin",
        keyboardKeys = listOf("x", "i", "n")
    ),
    Exercise(
        id = "u8_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 买 两 件 衣服",
        pinyinPrompt = "Wǒ mǎi liǎng jiàn yīfu",
        audioText = "我买两件衣服。",
        options = listOf(
            ExerciseOption(id = "u8_s6_p1_q6_o1", text = "Saya beli dua potong baju.", isCorrect = true),
            ExerciseOption(id = "u8_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya beli dua potong baju."
    ),
    Exercise(
        id = "u8_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 是 我 新 手机",
        pinyinPrompt = "Zhè shì wǒ xīn shǒujī",
        audioText = "这是我新手机。",
        options = listOf(
            ExerciseOption(id = "u8_s6_p1_q7_o1", text = "Ini ponsel baru saya.", isCorrect = true),
            ExerciseOption(id = "u8_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ini ponsel baru saya."
    ),
    Exercise(
        id = "u8_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya beli dua potong baju.\" (arti 件 = ________)",
        hanziPrompt = "我 买 两 件 衣服",
        pinyinPrompt = "Wǒ mǎi liǎng jiàn yīfu",
        audioText = "我买两件衣服。",
        options = listOf(
            ExerciseOption(id = "u8_s6_p1_q8_o1", text = "helai", isCorrect = true),
            ExerciseOption(id = "u8_s6_p1_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s6_p1_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "helai"
    ),
    Exercise(
        id = "u8_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya beli dua potong baju.",
        audioText = "我买两件衣服。",
        wordChips = listOf(
            WordChip(id = "u8_s6_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u8_s6_p1_q9_c2", hanzi = "买", pinyin = "mǎi"),
            WordChip(id = "u8_s6_p1_q9_c3", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u8_s6_p1_q9_c4", hanzi = "件", pinyin = "jiàn"),
            WordChip(id = "u8_s6_p1_q9_c5", hanzi = "衣服", pinyin = "yīfu")
        ),
        correctOrder = listOf("我", "买", "两", "件", "衣服"),
        correctAnswer = "我买两件衣服"
    ),
    Exercise(
        id = "u8_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Ini ponsel baru saya.",
        audioText = "这是我新手机。",
        wordChips = listOf(
            WordChip(id = "u8_s6_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u8_s6_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u8_s6_p1_q10_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u8_s6_p1_q10_c4", hanzi = "新", pinyin = "xīn"),
            WordChip(id = "u8_s6_p1_q10_c5", hanzi = "手机", pinyin = "shǒujī")
        ),
        correctOrder = listOf("这", "是", "我", "新", "手机"),
        correctAnswer = "这是我新手机"
    )
)

val bab8Stage6Part2Exercises = listOf(
    Exercise(
        id = "u8_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "件",
        pinyinPrompt = "jiàn",
        audioText = "件",
        options = listOf(
            ExerciseOption(id = "u8_s6_p2_q1_o1", text = "helai / potong (baju)", imageRes = R.drawable.art_cloth_shirt, isCorrect = true),
            ExerciseOption(id = "u8_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "helai / potong (baju)"
    ),
    Exercise(
        id = "u8_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "新",
        pinyinPrompt = "xīn",
        audioText = "新",
        options = listOf(
            ExerciseOption(id = "u8_s6_p2_q2_o1", text = "baru", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u8_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "baru"
    ),
    Exercise(
        id = "u8_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s6_p2_mp1", left = "件", leftPinyin = "jiàn", right = "helai / potong (baju)"),
            MatchPair(id = "u8_s6_p2_mp2", left = "新", leftPinyin = "xīn", right = "baru"),
            MatchPair(id = "u8_s6_p2_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s6_p2_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "件",
        pinyinPrompt = "jiàn",
        audioText = "件",
        targetWord = "件",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n")
    ),
    Exercise(
        id = "u8_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "新",
        pinyinPrompt = "xīn",
        audioText = "新",
        targetWord = "新",
        correctAnswer = "xin",
        keyboardKeys = listOf("x", "i", "n")
    ),
    Exercise(
        id = "u8_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我想 给 妈妈 买一 件新 外套",
        pinyinPrompt = "Wǒxiǎng gěi māma mǎiyí jiànxīn wàitào",
        audioText = "我想给妈妈买一件新外套。",
        options = listOf(
            ExerciseOption(id = "u8_s6_p2_q6_o1", text = "Saya ingin membelikan ibu satu potong jaket baru.", isCorrect = true),
            ExerciseOption(id = "u8_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya ingin membelikan ibu satu potong jaket baru."
    ),
    Exercise(
        id = "u8_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这件新 衬衫 穿 起来 很 舒服",
        pinyinPrompt = "Zhèjiànxīn chènshān chuān qǐlái hěn shūfu",
        audioText = "这件新衬衫穿起来很舒服。",
        options = listOf(
            ExerciseOption(id = "u8_s6_p2_q7_o1", text = "Kemeja baru ini sangat nyaman dipakai.", isCorrect = true),
            ExerciseOption(id = "u8_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kemeja baru ini sangat nyaman dipakai."
    ),
    Exercise(
        id = "u8_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya ingin membelikan ibu satu potong jaket baru.\" (arti 件 = ________)",
        hanziPrompt = "我想 给 妈妈 买一 件新 外套",
        pinyinPrompt = "Wǒxiǎng gěi māma mǎiyí jiànxīn wàitào",
        audioText = "我想给妈妈买一件新外套。",
        options = listOf(
            ExerciseOption(id = "u8_s6_p2_q8_o1", text = "helai", isCorrect = true),
            ExerciseOption(id = "u8_s6_p2_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s6_p2_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "helai"
    ),
    Exercise(
        id = "u8_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya ingin membelikan ibu satu potong jaket baru.",
        audioText = "我想给妈妈买一件新外套。",
        wordChips = listOf(
            WordChip(id = "u8_s6_p2_q9_c1", hanzi = "我想", pinyin = "Wǒxiǎng"),
            WordChip(id = "u8_s6_p2_q9_c2", hanzi = "给", pinyin = "gěi"),
            WordChip(id = "u8_s6_p2_q9_c3", hanzi = "妈妈", pinyin = "māma"),
            WordChip(id = "u8_s6_p2_q9_c4", hanzi = "买一", pinyin = "mǎiyí"),
            WordChip(id = "u8_s6_p2_q9_c5", hanzi = "件新", pinyin = "jiànxīn"),
            WordChip(id = "u8_s6_p2_q9_c6", hanzi = "外套", pinyin = "wàitào")
        ),
        correctOrder = listOf("我想", "给", "妈妈", "买一", "件新", "外套"),
        correctAnswer = "我想给妈妈买一件新外套"
    ),
    Exercise(
        id = "u8_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kemeja baru ini sangat nyaman dipakai.",
        audioText = "这件新衬衫穿起来很舒服。",
        wordChips = listOf(
            WordChip(id = "u8_s6_p2_q10_c1", hanzi = "这件新", pinyin = "Zhèjiànxīn"),
            WordChip(id = "u8_s6_p2_q10_c2", hanzi = "衬衫", pinyin = "chènshān"),
            WordChip(id = "u8_s6_p2_q10_c3", hanzi = "穿", pinyin = "chuān"),
            WordChip(id = "u8_s6_p2_q10_c4", hanzi = "起来", pinyin = "qǐlái"),
            WordChip(id = "u8_s6_p2_q10_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u8_s6_p2_q10_c6", hanzi = "舒服", pinyin = "shūfu")
        ),
        correctOrder = listOf("这件新", "衬衫", "穿", "起来", "很", "舒服"),
        correctAnswer = "这件新衬衫穿起来很舒服"
    )
)
