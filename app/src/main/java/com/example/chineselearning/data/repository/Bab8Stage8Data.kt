package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 8: Beberapa & Setengah
 * Kosakata: 一些 (yìxiē), 一半 (yíbàn)
 */

val bab8Stage8Part1Exercises = listOf(
    Exercise(
        id = "u8_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一些",
        pinyinPrompt = "yìxiē",
        audioText = "一些",
        options = listOf(
            ExerciseOption(id = "u8_s8_p1_q1_o1", text = "beberapa / sejumlah", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "beberapa / sejumlah"
    ),
    Exercise(
        id = "u8_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一半",
        pinyinPrompt = "yíbàn",
        audioText = "一半",
        options = listOf(
            ExerciseOption(id = "u8_s8_p1_q2_o1", text = "setengah / separuh", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u8_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "setengah / separuh"
    ),
    Exercise(
        id = "u8_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s8_p1_mp1", left = "一些", leftPinyin = "yìxiē", right = "beberapa / sejumlah"),
            MatchPair(id = "u8_s8_p1_mp2", left = "一半", leftPinyin = "yíbàn", right = "setengah / separuh"),
            MatchPair(id = "u8_s8_p1_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s8_p1_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一些",
        pinyinPrompt = "yìxiē",
        audioText = "一些",
        targetWord = "一些",
        correctAnswer = "yixie",
        keyboardKeys = listOf("y", "i", "x", "i", "e")
    ),
    Exercise(
        id = "u8_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一半",
        pinyinPrompt = "yíbàn",
        audioText = "一半",
        targetWord = "一半",
        correctAnswer = "yiban",
        keyboardKeys = listOf("y", "i", "b", "a", "n")
    ),
    Exercise(
        id = "u8_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 买 了 一些 菜",
        pinyinPrompt = "Wǒ mǎi le yìxiē cài",
        audioText = "我买了一些菜。",
        options = listOf(
            ExerciseOption(id = "u8_s8_p1_q6_o1", text = "Saya membeli beberapa sayuran.", isCorrect = true),
            ExerciseOption(id = "u8_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya membeli beberapa sayuran."
    ),
    Exercise(
        id = "u8_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这个 蛋糕 吃 了 一半",
        pinyinPrompt = "Zhègè dàngāo chī le yíbàn",
        audioText = "这个蛋糕吃了一半。",
        options = listOf(
            ExerciseOption(id = "u8_s8_p1_q7_o1", text = "Kue ini sudah dimakan separuh.", isCorrect = true),
            ExerciseOption(id = "u8_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kue ini sudah dimakan separuh."
    ),
    Exercise(
        id = "u8_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya membeli beberapa sayuran.\" (arti 一些 = ________)",
        hanziPrompt = "我 买 了 一些 菜",
        pinyinPrompt = "Wǒ mǎi le yìxiē cài",
        audioText = "我买了一些菜。",
        options = listOf(
            ExerciseOption(id = "u8_s8_p1_q8_o1", text = "beberapa", isCorrect = true),
            ExerciseOption(id = "u8_s8_p1_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s8_p1_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "beberapa"
    ),
    Exercise(
        id = "u8_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya membeli beberapa sayuran.",
        audioText = "我买了一些菜。",
        wordChips = listOf(
            WordChip(id = "u8_s8_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u8_s8_p1_q9_c2", hanzi = "买", pinyin = "mǎi"),
            WordChip(id = "u8_s8_p1_q9_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u8_s8_p1_q9_c4", hanzi = "一些", pinyin = "yìxiē"),
            WordChip(id = "u8_s8_p1_q9_c5", hanzi = "菜", pinyin = "cài")
        ),
        correctOrder = listOf("我", "买", "了", "一些", "菜"),
        correctAnswer = "我买了一些菜"
    ),
    Exercise(
        id = "u8_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kue ini sudah dimakan separuh.",
        audioText = "这个蛋糕吃了一半。",
        wordChips = listOf(
            WordChip(id = "u8_s8_p1_q10_c1", hanzi = "这个", pinyin = "Zhègè"),
            WordChip(id = "u8_s8_p1_q10_c2", hanzi = "蛋糕", pinyin = "dàngāo"),
            WordChip(id = "u8_s8_p1_q10_c3", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u8_s8_p1_q10_c4", hanzi = "了", pinyin = "le"),
            WordChip(id = "u8_s8_p1_q10_c5", hanzi = "一半", pinyin = "yíbàn")
        ),
        correctOrder = listOf("这个", "蛋糕", "吃", "了", "一半"),
        correctAnswer = "这个蛋糕吃了一半"
    )
)

val bab8Stage8Part2Exercises = listOf(
    Exercise(
        id = "u8_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一些",
        pinyinPrompt = "yìxiē",
        audioText = "一些",
        options = listOf(
            ExerciseOption(id = "u8_s8_p2_q1_o1", text = "beberapa / sejumlah", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "beberapa / sejumlah"
    ),
    Exercise(
        id = "u8_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一半",
        pinyinPrompt = "yíbàn",
        audioText = "一半",
        options = listOf(
            ExerciseOption(id = "u8_s8_p2_q2_o1", text = "setengah / separuh", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u8_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "setengah / separuh"
    ),
    Exercise(
        id = "u8_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s8_p2_mp1", left = "一些", leftPinyin = "yìxiē", right = "beberapa / sejumlah"),
            MatchPair(id = "u8_s8_p2_mp2", left = "一半", leftPinyin = "yíbàn", right = "setengah / separuh"),
            MatchPair(id = "u8_s8_p2_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s8_p2_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一些",
        pinyinPrompt = "yìxiē",
        audioText = "一些",
        targetWord = "一些",
        correctAnswer = "yixie",
        keyboardKeys = listOf("y", "i", "x", "i", "e")
    ),
    Exercise(
        id = "u8_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一半",
        pinyinPrompt = "yíbàn",
        audioText = "一半",
        targetWord = "一半",
        correctAnswer = "yiban",
        keyboardKeys = listOf("y", "i", "b", "a", "n")
    ),
    Exercise(
        id = "u8_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "超市打折 这些 零食 只卖 一半 价钱",
        pinyinPrompt = "Chāoshìdǎzhé zhèxiē língshí zhǐmài yíbàn jiàqian",
        audioText = "超市打折这些零食只卖一半价钱。",
        options = listOf(
            ExerciseOption(id = "u8_s8_p2_q6_o1", text = "Supermarket diskon, camilan ini dijual setengah harga saja.", isCorrect = true),
            ExerciseOption(id = "u8_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Supermarket diskon, camilan ini dijual setengah harga saja."
    ),
    Exercise(
        id = "u8_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "冰箱 里还有 一些 牛奶 和 水果",
        pinyinPrompt = "Bīngxiāng lǐháiyǒu yìxiē niúnǎi hé shuǐguǒ",
        audioText = "冰箱里还有一些牛奶和水果。",
        options = listOf(
            ExerciseOption(id = "u8_s8_p2_q7_o1", text = "Di dalam kulkas masih ada beberapa susu dan buah.", isCorrect = true),
            ExerciseOption(id = "u8_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di dalam kulkas masih ada beberapa susu dan buah."
    ),
    Exercise(
        id = "u8_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Supermarket diskon, camilan ini dijual setengah harga saja.\" (arti 一些 = ________)",
        hanziPrompt = "超市打折 这些 零食 只卖 一半 价钱",
        pinyinPrompt = "Chāoshìdǎzhé zhèxiē língshí zhǐmài yíbàn jiàqian",
        audioText = "超市打折这些零食只卖一半价钱。",
        options = listOf(
            ExerciseOption(id = "u8_s8_p2_q8_o1", text = "beberapa", isCorrect = true),
            ExerciseOption(id = "u8_s8_p2_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s8_p2_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "beberapa"
    ),
    Exercise(
        id = "u8_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Supermarket diskon, camilan ini dijual setengah harga saja.",
        audioText = "超市打折这些零食只卖一半价钱。",
        wordChips = listOf(
            WordChip(id = "u8_s8_p2_q9_c1", hanzi = "超市打折", pinyin = "Chāoshìdǎzhé"),
            WordChip(id = "u8_s8_p2_q9_c2", hanzi = "这些", pinyin = "zhèxiē"),
            WordChip(id = "u8_s8_p2_q9_c3", hanzi = "零食", pinyin = "língshí"),
            WordChip(id = "u8_s8_p2_q9_c4", hanzi = "只卖", pinyin = "zhǐmài"),
            WordChip(id = "u8_s8_p2_q9_c5", hanzi = "一半", pinyin = "yíbàn"),
            WordChip(id = "u8_s8_p2_q9_c6", hanzi = "价钱", pinyin = "jiàqian")
        ),
        correctOrder = listOf("超市打折", "这些", "零食", "只卖", "一半", "价钱"),
        correctAnswer = "超市打折这些零食只卖一半价钱"
    ),
    Exercise(
        id = "u8_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di dalam kulkas masih ada beberapa susu dan buah.",
        audioText = "冰箱里还有一些牛奶和水果。",
        wordChips = listOf(
            WordChip(id = "u8_s8_p2_q10_c1", hanzi = "冰箱", pinyin = "Bīngxiāng"),
            WordChip(id = "u8_s8_p2_q10_c2", hanzi = "里还有", pinyin = "lǐháiyǒu"),
            WordChip(id = "u8_s8_p2_q10_c3", hanzi = "一些", pinyin = "yìxiē"),
            WordChip(id = "u8_s8_p2_q10_c4", hanzi = "牛奶", pinyin = "niúnǎi"),
            WordChip(id = "u8_s8_p2_q10_c5", hanzi = "和", pinyin = "hé"),
            WordChip(id = "u8_s8_p2_q10_c6", hanzi = "水果", pinyin = "shuǐguǒ")
        ),
        correctOrder = listOf("冰箱", "里还有", "一些", "牛奶", "和", "水果"),
        correctAnswer = "冰箱里还有一些牛奶和水果"
    )
)
