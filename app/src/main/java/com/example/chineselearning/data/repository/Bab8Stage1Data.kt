package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 1: Membeli, Menjual & Barang
 * Kosakata: 买 (mǎi), 卖 (mài), 东西 (dōngxi)
 */

val bab8Stage1Part1Exercises = listOf(
    Exercise(
        id = "u8_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "买",
        pinyinPrompt = "mǎi",
        audioText = "买",
        options = listOf(
            ExerciseOption(id = "u8_s1_p1_q1_o1", text = "membeli", imageRes = R.drawable.art_shop_mall, isCorrect = true),
            ExerciseOption(id = "u8_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "membeli"
    ),
    Exercise(
        id = "u8_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "卖",
        pinyinPrompt = "mài",
        audioText = "卖",
        options = listOf(
            ExerciseOption(id = "u8_s1_p1_q2_o1", text = "menjual", imageRes = R.drawable.art_shop_mall, isCorrect = true),
            ExerciseOption(id = "u8_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menjual"
    ),
    Exercise(
        id = "u8_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s1_p1_mp1", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s1_p1_mp2", left = "卖", leftPinyin = "mài", right = "menjual"),
            MatchPair(id = "u8_s1_p1_mp3", left = "东西", leftPinyin = "dōngxi", right = "barang / sesuatu"),
            MatchPair(id = "u8_s1_p1_mp4", left = "商店", leftPinyin = "shāngdiàn", right = "toko")
        )
    ),
    Exercise(
        id = "u8_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "买",
        pinyinPrompt = "mǎi",
        audioText = "买",
        targetWord = "买",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i")
    ),
    Exercise(
        id = "u8_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "卖",
        pinyinPrompt = "mài",
        audioText = "卖",
        targetWord = "卖",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i")
    ),
    Exercise(
        id = "u8_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 想 买 些 水果",
        pinyinPrompt = "Wǒ xiǎng mǎi xiē shuǐguǒ",
        audioText = "我想买些水果。",
        options = listOf(
            ExerciseOption(id = "u8_s1_p1_q6_o1", text = "Saya ingin membeli sedikit buah.", isCorrect = true),
            ExerciseOption(id = "u8_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya ingin membeli sedikit buah."
    ),
    Exercise(
        id = "u8_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 家 店 卖 什么",
        pinyinPrompt = "Zhè jiā diàn mài shénme",
        audioText = "这家店卖什么。",
        options = listOf(
            ExerciseOption(id = "u8_s1_p1_q7_o1", text = "Toko ini menjual apa?", isCorrect = true),
            ExerciseOption(id = "u8_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Toko ini menjual apa?"
    ),
    Exercise(
        id = "u8_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya ingin membeli sedikit buah.\" (arti 买 = ________)",
        hanziPrompt = "我 想 买 些 水果",
        pinyinPrompt = "Wǒ xiǎng mǎi xiē shuǐguǒ",
        audioText = "我想买些水果。",
        options = listOf(
            ExerciseOption(id = "u8_s1_p1_q8_o1", text = "membeli", isCorrect = true),
            ExerciseOption(id = "u8_s1_p1_q8_o2", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q8_o3", text = "barang", isCorrect = false),
            ExerciseOption(id = "u8_s1_p1_q8_o4", text = "toko", isCorrect = false)
        ),
        correctAnswer = "membeli"
    ),
    Exercise(
        id = "u8_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya ingin membeli sedikit buah.",
        audioText = "我想买些水果。",
        wordChips = listOf(
            WordChip(id = "u8_s1_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u8_s1_p1_q9_c2", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u8_s1_p1_q9_c3", hanzi = "买", pinyin = "mǎi"),
            WordChip(id = "u8_s1_p1_q9_c4", hanzi = "些", pinyin = "xiē"),
            WordChip(id = "u8_s1_p1_q9_c5", hanzi = "水果", pinyin = "shuǐguǒ")
        ),
        correctOrder = listOf("我", "想", "买", "些", "水果"),
        correctAnswer = "我想买些水果"
    ),
    Exercise(
        id = "u8_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Toko ini menjual apa?",
        audioText = "这家店卖什么。",
        wordChips = listOf(
            WordChip(id = "u8_s1_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u8_s1_p1_q10_c2", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u8_s1_p1_q10_c3", hanzi = "店", pinyin = "diàn"),
            WordChip(id = "u8_s1_p1_q10_c4", hanzi = "卖", pinyin = "mài"),
            WordChip(id = "u8_s1_p1_q10_c5", hanzi = "什么", pinyin = "shénme")
        ),
        correctOrder = listOf("这", "家", "店", "卖", "什么"),
        correctAnswer = "这家店卖什么"
    )
)

val bab8Stage1Part2Exercises = listOf(
    Exercise(
        id = "u8_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "卖",
        pinyinPrompt = "mài",
        audioText = "卖",
        options = listOf(
            ExerciseOption(id = "u8_s1_p2_q1_o1", text = "menjual", imageRes = R.drawable.art_shop_mall, isCorrect = true),
            ExerciseOption(id = "u8_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menjual"
    ),
    Exercise(
        id = "u8_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "东西",
        pinyinPrompt = "dōngxi",
        audioText = "东西",
        options = listOf(
            ExerciseOption(id = "u8_s1_p2_q2_o1", text = "barang / sesuatu", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u8_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "barang / sesuatu"
    ),
    Exercise(
        id = "u8_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s1_p2_mp1", left = "卖", leftPinyin = "mài", right = "menjual"),
            MatchPair(id = "u8_s1_p2_mp2", left = "东西", leftPinyin = "dōngxi", right = "barang / sesuatu"),
            MatchPair(id = "u8_s1_p2_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s1_p2_mp4", left = "商店", leftPinyin = "shāngdiàn", right = "toko")
        )
    ),
    Exercise(
        id = "u8_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "卖",
        pinyinPrompt = "mài",
        audioText = "卖",
        targetWord = "卖",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i")
    ),
    Exercise(
        id = "u8_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "东西",
        pinyinPrompt = "dōngxi",
        audioText = "东西",
        targetWord = "东西",
        correctAnswer = "dongxi",
        keyboardKeys = listOf("d", "o", "n", "g", "x", "i")
    ),
    Exercise(
        id = "u8_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末 我和 朋友去 商场 买 东西",
        pinyinPrompt = "Zhōumò wǒhé péngyouqù shāngchǎng mǎi dōngxi",
        audioText = "周末我和朋友去商场买东西。",
        options = listOf(
            ExerciseOption(id = "u8_s1_p2_q6_o1", text = "Akhir pekan saya dan teman pergi belanja ke mal.", isCorrect = true),
            ExerciseOption(id = "u8_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan saya dan teman pergi belanja ke mal."
    ),
    Exercise(
        id = "u8_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "那家 小店 卖的 东西 又好又 便宜",
        pinyinPrompt = "Nàjiā xiǎodiàn màide dōngxi yòuhǎoyòu piányi",
        audioText = "那家小店卖的东西又好又便宜。",
        options = listOf(
            ExerciseOption(id = "u8_s1_p2_q7_o1", text = "Barang yang dijual toko kecil itu bagus sekaligus murah.", isCorrect = true),
            ExerciseOption(id = "u8_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Barang yang dijual toko kecil itu bagus sekaligus murah."
    ),
    Exercise(
        id = "u8_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Akhir pekan saya dan teman pergi belanja ke mal.\" (arti 卖 = ________)",
        hanziPrompt = "周末 我和 朋友去 商场 买 东西",
        pinyinPrompt = "Zhōumò wǒhé péngyouqù shāngchǎng mǎi dōngxi",
        audioText = "周末我和朋友去商场买东西。",
        options = listOf(
            ExerciseOption(id = "u8_s1_p2_q8_o1", text = "menjual", isCorrect = true),
            ExerciseOption(id = "u8_s1_p2_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q8_o3", text = "barang", isCorrect = false),
            ExerciseOption(id = "u8_s1_p2_q8_o4", text = "toko", isCorrect = false)
        ),
        correctAnswer = "menjual"
    ),
    Exercise(
        id = "u8_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Akhir pekan saya dan teman pergi belanja ke mal.",
        audioText = "周末我和朋友去商场买东西。",
        wordChips = listOf(
            WordChip(id = "u8_s1_p2_q9_c1", hanzi = "周末", pinyin = "Zhōumò"),
            WordChip(id = "u8_s1_p2_q9_c2", hanzi = "我和", pinyin = "wǒhé"),
            WordChip(id = "u8_s1_p2_q9_c3", hanzi = "朋友去", pinyin = "péngyouqù"),
            WordChip(id = "u8_s1_p2_q9_c4", hanzi = "商场", pinyin = "shāngchǎng"),
            WordChip(id = "u8_s1_p2_q9_c5", hanzi = "买", pinyin = "mǎi"),
            WordChip(id = "u8_s1_p2_q9_c6", hanzi = "东西", pinyin = "dōngxi")
        ),
        correctOrder = listOf("周末", "我和", "朋友去", "商场", "买", "东西"),
        correctAnswer = "周末我和朋友去商场买东西"
    ),
    Exercise(
        id = "u8_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Barang yang dijual toko kecil itu bagus sekaligus murah.",
        audioText = "那家小店卖的东西又好又便宜。",
        wordChips = listOf(
            WordChip(id = "u8_s1_p2_q10_c1", hanzi = "那家", pinyin = "Nàjiā"),
            WordChip(id = "u8_s1_p2_q10_c2", hanzi = "小店", pinyin = "xiǎodiàn"),
            WordChip(id = "u8_s1_p2_q10_c3", hanzi = "卖的", pinyin = "màide"),
            WordChip(id = "u8_s1_p2_q10_c4", hanzi = "东西", pinyin = "dōngxi"),
            WordChip(id = "u8_s1_p2_q10_c5", hanzi = "又好又", pinyin = "yòuhǎoyòu"),
            WordChip(id = "u8_s1_p2_q10_c6", hanzi = "便宜", pinyin = "piányi")
        ),
        correctOrder = listOf("那家", "小店", "卖的", "东西", "又好又", "便宜"),
        correctAnswer = "那家小店卖的东西又好又便宜"
    )
)
