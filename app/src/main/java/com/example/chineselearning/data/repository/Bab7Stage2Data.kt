package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 2: Teh, Susu & Gelas
 * Kosakata: 茶 (chá), 牛奶 (niúnǎi), 杯子 (bēizi)
 */

val bab7Stage2Part1Exercises = listOf(
    Exercise(
        id = "u7_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "茶",
        pinyinPrompt = "chá",
        audioText = "茶",
        options = listOf(
            ExerciseOption(id = "u7_s2_p1_q1_o1", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = true),
            ExerciseOption(id = "u7_s2_p1_q1_o2", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q1_o3", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q1_o4", text = "bunga", imageRes = R.drawable.art_nature_flower, isCorrect = false)
        ),
        correctAnswer = "teh"
    ),
    Exercise(
        id = "u7_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "牛奶",
        pinyinPrompt = "niúnǎi",
        audioText = "牛奶",
        options = listOf(
            ExerciseOption(id = "u7_s2_p1_q2_o1", text = "susu", imageRes = R.drawable.art_food_cup, isCorrect = true),
            ExerciseOption(id = "u7_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "susu"
    ),
    Exercise(
        id = "u7_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s2_p1_mp1", left = "茶", leftPinyin = "chá", right = "teh"),
            MatchPair(id = "u7_s2_p1_mp2", left = "牛奶", leftPinyin = "niúnǎi", right = "susu"),
            MatchPair(id = "u7_s2_p1_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s2_p1_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "茶",
        pinyinPrompt = "chá",
        audioText = "茶",
        targetWord = "茶",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a")
    ),
    Exercise(
        id = "u7_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "牛奶",
        pinyinPrompt = "niúnǎi",
        audioText = "牛奶",
        targetWord = "牛奶",
        correctAnswer = "niunai",
        keyboardKeys = listOf("n", "i", "u", "n", "a", "i")
    ),
    Exercise(
        id = "u7_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 喝 一 杯 茶",
        pinyinPrompt = "Qǐng hē yì bēi chá",
        audioText = "请喝一杯茶。",
        options = listOf(
            ExerciseOption(id = "u7_s2_p1_q6_o1", text = "Silakan minum secangkir teh.", isCorrect = true),
            ExerciseOption(id = "u7_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Silakan minum secangkir teh."
    ),
    Exercise(
        id = "u7_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 个 杯子 很 漂亮",
        pinyinPrompt = "Zhè gè bēizi hěn piàoliang",
        audioText = "这个杯子很漂亮。",
        options = listOf(
            ExerciseOption(id = "u7_s2_p1_q7_o1", text = "Gelas ini sangat cantik.", isCorrect = true),
            ExerciseOption(id = "u7_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Gelas ini sangat cantik."
    ),
    Exercise(
        id = "u7_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Silakan minum secangkir teh.\" (arti 茶 = ________)",
        hanziPrompt = "请 喝 一 杯 茶",
        pinyinPrompt = "Qǐng hē yì bēi chá",
        audioText = "请喝一杯茶。",
        options = listOf(
            ExerciseOption(id = "u7_s2_p1_q8_o1", text = "teh", isCorrect = true),
            ExerciseOption(id = "u7_s2_p1_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s2_p1_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "teh"
    ),
    Exercise(
        id = "u7_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Silakan minum secangkir teh.",
        audioText = "请喝一杯茶。",
        wordChips = listOf(
            WordChip(id = "u7_s2_p1_q9_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u7_s2_p1_q9_c2", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u7_s2_p1_q9_c3", hanzi = "一", pinyin = "yì"),
            WordChip(id = "u7_s2_p1_q9_c4", hanzi = "杯", pinyin = "bēi"),
            WordChip(id = "u7_s2_p1_q9_c5", hanzi = "茶", pinyin = "chá")
        ),
        correctOrder = listOf("请", "喝", "一", "杯", "茶"),
        correctAnswer = "请喝一杯茶"
    ),
    Exercise(
        id = "u7_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Gelas ini sangat cantik.",
        audioText = "这个杯子很漂亮。",
        wordChips = listOf(
            WordChip(id = "u7_s2_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u7_s2_p1_q10_c2", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u7_s2_p1_q10_c3", hanzi = "杯子", pinyin = "bēizi"),
            WordChip(id = "u7_s2_p1_q10_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u7_s2_p1_q10_c5", hanzi = "漂亮", pinyin = "piàoliang")
        ),
        correctOrder = listOf("这", "个", "杯子", "很", "漂亮"),
        correctAnswer = "这个杯子很漂亮"
    )
)

val bab7Stage2Part2Exercises = listOf(
    Exercise(
        id = "u7_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "牛奶",
        pinyinPrompt = "niúnǎi",
        audioText = "牛奶",
        options = listOf(
            ExerciseOption(id = "u7_s2_p2_q1_o1", text = "susu", imageRes = R.drawable.art_food_cup, isCorrect = true),
            ExerciseOption(id = "u7_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "susu"
    ),
    Exercise(
        id = "u7_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "杯子",
        pinyinPrompt = "bēizi",
        audioText = "杯子",
        options = listOf(
            ExerciseOption(id = "u7_s2_p2_q2_o1", text = "gelas / cangkir", imageRes = R.drawable.art_food_cup, isCorrect = true),
            ExerciseOption(id = "u7_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "gelas / cangkir"
    ),
    Exercise(
        id = "u7_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s2_p2_mp1", left = "牛奶", leftPinyin = "niúnǎi", right = "susu"),
            MatchPair(id = "u7_s2_p2_mp2", left = "杯子", leftPinyin = "bēizi", right = "gelas / cangkir"),
            MatchPair(id = "u7_s2_p2_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s2_p2_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "牛奶",
        pinyinPrompt = "niúnǎi",
        audioText = "牛奶",
        targetWord = "牛奶",
        correctAnswer = "niunai",
        keyboardKeys = listOf("n", "i", "u", "n", "a", "i")
    ),
    Exercise(
        id = "u7_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "杯子",
        pinyinPrompt = "bēizi",
        audioText = "杯子",
        targetWord = "杯子",
        correctAnswer = "beizi",
        keyboardKeys = listOf("b", "e", "i", "z", "i")
    ),
    Exercise(
        id = "u7_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我每天 早上 都喝 一杯 热 牛奶",
        pinyinPrompt = "Wǒměitiān zǎoshang dōuhē yìbēi rè niúnǎi",
        audioText = "我每天早上都喝一杯热牛奶。",
        options = listOf(
            ExerciseOption(id = "u7_s2_p2_q6_o1", text = "Saya setiap pagi selalu minum segelas susu hangat.", isCorrect = true),
            ExerciseOption(id = "u7_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya setiap pagi selalu minum segelas susu hangat."
    ),
    Exercise(
        id = "u7_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "桌子上 那个 白色 杯子 是我 的",
        pinyinPrompt = "Zhuōzishàng nàge báisè bēizi shìwǒ de",
        audioText = "桌子上那个白色杯子是我的。",
        options = listOf(
            ExerciseOption(id = "u7_s2_p2_q7_o1", text = "Cangkir putih di atas meja itu milik saya.", isCorrect = true),
            ExerciseOption(id = "u7_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Cangkir putih di atas meja itu milik saya."
    ),
    Exercise(
        id = "u7_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya setiap pagi selalu minum segelas susu hangat.\" (arti 牛奶 = ________)",
        hanziPrompt = "我每天 早上 都喝 一杯 热 牛奶",
        pinyinPrompt = "Wǒměitiān zǎoshang dōuhē yìbēi rè niúnǎi",
        audioText = "我每天早上都喝一杯热牛奶。",
        options = listOf(
            ExerciseOption(id = "u7_s2_p2_q8_o1", text = "susu", isCorrect = true),
            ExerciseOption(id = "u7_s2_p2_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s2_p2_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "susu"
    ),
    Exercise(
        id = "u7_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya setiap pagi selalu minum segelas susu hangat.",
        audioText = "我每天早上都喝一杯热牛奶。",
        wordChips = listOf(
            WordChip(id = "u7_s2_p2_q9_c1", hanzi = "我每天", pinyin = "Wǒměitiān"),
            WordChip(id = "u7_s2_p2_q9_c2", hanzi = "早上", pinyin = "zǎoshang"),
            WordChip(id = "u7_s2_p2_q9_c3", hanzi = "都喝", pinyin = "dōuhē"),
            WordChip(id = "u7_s2_p2_q9_c4", hanzi = "一杯", pinyin = "yìbēi"),
            WordChip(id = "u7_s2_p2_q9_c5", hanzi = "热", pinyin = "rè"),
            WordChip(id = "u7_s2_p2_q9_c6", hanzi = "牛奶", pinyin = "niúnǎi")
        ),
        correctOrder = listOf("我每天", "早上", "都喝", "一杯", "热", "牛奶"),
        correctAnswer = "我每天早上都喝一杯热牛奶"
    ),
    Exercise(
        id = "u7_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Cangkir putih di atas meja itu milik saya.",
        audioText = "桌子上那个白色杯子是我的。",
        wordChips = listOf(
            WordChip(id = "u7_s2_p2_q10_c1", hanzi = "桌子上", pinyin = "Zhuōzishàng"),
            WordChip(id = "u7_s2_p2_q10_c2", hanzi = "那个", pinyin = "nàge"),
            WordChip(id = "u7_s2_p2_q10_c3", hanzi = "白色", pinyin = "báisè"),
            WordChip(id = "u7_s2_p2_q10_c4", hanzi = "杯子", pinyin = "bēizi"),
            WordChip(id = "u7_s2_p2_q10_c5", hanzi = "是我", pinyin = "shìwǒ"),
            WordChip(id = "u7_s2_p2_q10_c6", hanzi = "的", pinyin = "de")
        ),
        correctOrder = listOf("桌子上", "那个", "白色", "杯子", "是我", "的"),
        correctAnswer = "桌子上那个白色杯子是我的"
    )
)
