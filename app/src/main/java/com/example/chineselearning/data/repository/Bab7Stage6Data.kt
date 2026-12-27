package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 6: Buah & Apel
 * Kosakata: 水果 (shuǐguǒ), 苹果 (píngguǒ)
 */

val bab7Stage6Part1Exercises = listOf(
    Exercise(
        id = "u7_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "水果",
        pinyinPrompt = "shuǐguǒ",
        audioText = "水果",
        options = listOf(
            ExerciseOption(id = "u7_s6_p1_q1_o1", text = "buah-buahan", imageRes = R.drawable.art_food_cake, isCorrect = true),
            ExerciseOption(id = "u7_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "buah-buahan"
    ),
    Exercise(
        id = "u7_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "苹果",
        pinyinPrompt = "píngguǒ",
        audioText = "苹果",
        options = listOf(
            ExerciseOption(id = "u7_s6_p1_q2_o1", text = "apel", imageRes = R.drawable.art_food_cake, isCorrect = true),
            ExerciseOption(id = "u7_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "apel"
    ),
    Exercise(
        id = "u7_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s6_p1_mp1", left = "水果", leftPinyin = "shuǐguǒ", right = "buah-buahan"),
            MatchPair(id = "u7_s6_p1_mp2", left = "苹果", leftPinyin = "píngguǒ", right = "apel"),
            MatchPair(id = "u7_s6_p1_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s6_p1_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "水果",
        pinyinPrompt = "shuǐguǒ",
        audioText = "水果",
        targetWord = "水果",
        correctAnswer = "shuiguo",
        keyboardKeys = listOf("s", "h", "u", "i", "g", "u", "o")
    ),
    Exercise(
        id = "u7_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "苹果",
        pinyinPrompt = "píngguǒ",
        audioText = "苹果",
        targetWord = "苹果",
        correctAnswer = "pingguo",
        keyboardKeys = listOf("p", "i", "n", "g", "g", "u", "o")
    ),
    Exercise(
        id = "u7_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "多 吃 新鲜 水果",
        pinyinPrompt = "Duō chī xīnxiān shuǐguǒ",
        audioText = "多吃新鲜水果。",
        options = listOf(
            ExerciseOption(id = "u7_s6_p1_q6_o1", text = "Banyak makan buah segar.", isCorrect = true),
            ExerciseOption(id = "u7_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Banyak makan buah segar."
    ),
    Exercise(
        id = "u7_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 个 苹果 很 甜",
        pinyinPrompt = "Zhè gè píngguǒ hěn tián",
        audioText = "这个苹果很甜。",
        options = listOf(
            ExerciseOption(id = "u7_s6_p1_q7_o1", text = "Apel ini sangat manis.", isCorrect = true),
            ExerciseOption(id = "u7_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apel ini sangat manis."
    ),
    Exercise(
        id = "u7_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Banyak makan buah segar.\" (arti 水果 = ________)",
        hanziPrompt = "多 吃 新鲜 水果",
        pinyinPrompt = "Duō chī xīnxiān shuǐguǒ",
        audioText = "多吃新鲜水果。",
        options = listOf(
            ExerciseOption(id = "u7_s6_p1_q8_o1", text = "buah-buahan", isCorrect = true),
            ExerciseOption(id = "u7_s6_p1_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s6_p1_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "buah-buahan"
    ),
    Exercise(
        id = "u7_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Banyak makan buah segar.",
        audioText = "多吃新鲜水果。",
        wordChips = listOf(
            WordChip(id = "u7_s6_p1_q9_c1", hanzi = "多", pinyin = "Duō"),
            WordChip(id = "u7_s6_p1_q9_c2", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u7_s6_p1_q9_c3", hanzi = "新鲜", pinyin = "xīnxiān"),
            WordChip(id = "u7_s6_p1_q9_c4", hanzi = "水果", pinyin = "shuǐguǒ")
        ),
        correctOrder = listOf("多", "吃", "新鲜", "水果"),
        correctAnswer = "多吃新鲜水果"
    ),
    Exercise(
        id = "u7_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Apel ini sangat manis.",
        audioText = "这个苹果很甜。",
        wordChips = listOf(
            WordChip(id = "u7_s6_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u7_s6_p1_q10_c2", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u7_s6_p1_q10_c3", hanzi = "苹果", pinyin = "píngguǒ"),
            WordChip(id = "u7_s6_p1_q10_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u7_s6_p1_q10_c5", hanzi = "甜", pinyin = "tián")
        ),
        correctOrder = listOf("这", "个", "苹果", "很", "甜"),
        correctAnswer = "这个苹果很甜"
    )
)

val bab7Stage6Part2Exercises = listOf(
    Exercise(
        id = "u7_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "水果",
        pinyinPrompt = "shuǐguǒ",
        audioText = "水果",
        options = listOf(
            ExerciseOption(id = "u7_s6_p2_q1_o1", text = "buah-buahan", imageRes = R.drawable.art_food_cake, isCorrect = true),
            ExerciseOption(id = "u7_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "buah-buahan"
    ),
    Exercise(
        id = "u7_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "苹果",
        pinyinPrompt = "píngguǒ",
        audioText = "苹果",
        options = listOf(
            ExerciseOption(id = "u7_s6_p2_q2_o1", text = "apel", imageRes = R.drawable.art_food_cake, isCorrect = true),
            ExerciseOption(id = "u7_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "apel"
    ),
    Exercise(
        id = "u7_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s6_p2_mp1", left = "水果", leftPinyin = "shuǐguǒ", right = "buah-buahan"),
            MatchPair(id = "u7_s6_p2_mp2", left = "苹果", leftPinyin = "píngguǒ", right = "apel"),
            MatchPair(id = "u7_s6_p2_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s6_p2_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "水果",
        pinyinPrompt = "shuǐguǒ",
        audioText = "水果",
        targetWord = "水果",
        correctAnswer = "shuiguo",
        keyboardKeys = listOf("s", "h", "u", "i", "g", "u", "o")
    ),
    Exercise(
        id = "u7_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "苹果",
        pinyinPrompt = "píngguǒ",
        audioText = "苹果",
        targetWord = "苹果",
        correctAnswer = "pingguo",
        keyboardKeys = listOf("p", "i", "n", "g", "g", "u", "o")
    ),
    Exercise(
        id = "u7_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我去 超市 买了 一些 新鲜 水果",
        pinyinPrompt = "Wǒqù chāoshì mǎile yìxiē xīnxiān shuǐguǒ",
        audioText = "我去超市买了一些新鲜水果。",
        options = listOf(
            ExerciseOption(id = "u7_s6_p2_q6_o1", text = "Saya pergi ke supermarket membeli beberapa buah segar.", isCorrect = true),
            ExerciseOption(id = "u7_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya pergi ke supermarket membeli beberapa buah segar."
    ),
    Exercise(
        id = "u7_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "饭后 吃一个 苹果 对 身体 很好",
        pinyinPrompt = "Fànhòu chīyígè píngguǒ duì shēntǐ hěnhǎo",
        audioText = "饭后吃一个苹果对身体很好。",
        options = listOf(
            ExerciseOption(id = "u7_s6_p2_q7_o1", text = "Makan sebutir apel setelah makan sangat baik untuk tubuh.", isCorrect = true),
            ExerciseOption(id = "u7_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Makan sebutir apel setelah makan sangat baik untuk tubuh."
    ),
    Exercise(
        id = "u7_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya pergi ke supermarket membeli beberapa buah segar.\" (arti 水果 = ________)",
        hanziPrompt = "我去 超市 买了 一些 新鲜 水果",
        pinyinPrompt = "Wǒqù chāoshì mǎile yìxiē xīnxiān shuǐguǒ",
        audioText = "我去超市买了一些新鲜水果。",
        options = listOf(
            ExerciseOption(id = "u7_s6_p2_q8_o1", text = "buah-buahan", isCorrect = true),
            ExerciseOption(id = "u7_s6_p2_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s6_p2_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "buah-buahan"
    ),
    Exercise(
        id = "u7_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya pergi ke supermarket membeli beberapa buah segar.",
        audioText = "我去超市买了一些新鲜水果。",
        wordChips = listOf(
            WordChip(id = "u7_s6_p2_q9_c1", hanzi = "我去", pinyin = "Wǒqù"),
            WordChip(id = "u7_s6_p2_q9_c2", hanzi = "超市", pinyin = "chāoshì"),
            WordChip(id = "u7_s6_p2_q9_c3", hanzi = "买了", pinyin = "mǎile"),
            WordChip(id = "u7_s6_p2_q9_c4", hanzi = "一些", pinyin = "yìxiē"),
            WordChip(id = "u7_s6_p2_q9_c5", hanzi = "新鲜", pinyin = "xīnxiān"),
            WordChip(id = "u7_s6_p2_q9_c6", hanzi = "水果", pinyin = "shuǐguǒ")
        ),
        correctOrder = listOf("我去", "超市", "买了", "一些", "新鲜", "水果"),
        correctAnswer = "我去超市买了一些新鲜水果"
    ),
    Exercise(
        id = "u7_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Makan sebutir apel setelah makan sangat baik untuk tubuh.",
        audioText = "饭后吃一个苹果对身体很好。",
        wordChips = listOf(
            WordChip(id = "u7_s6_p2_q10_c1", hanzi = "饭后", pinyin = "Fànhòu"),
            WordChip(id = "u7_s6_p2_q10_c2", hanzi = "吃一个", pinyin = "chīyígè"),
            WordChip(id = "u7_s6_p2_q10_c3", hanzi = "苹果", pinyin = "píngguǒ"),
            WordChip(id = "u7_s6_p2_q10_c4", hanzi = "对", pinyin = "duì"),
            WordChip(id = "u7_s6_p2_q10_c5", hanzi = "身体", pinyin = "shēntǐ"),
            WordChip(id = "u7_s6_p2_q10_c6", hanzi = "很好", pinyin = "hěnhǎo")
        ),
        correctOrder = listOf("饭后", "吃一个", "苹果", "对", "身体", "很好"),
        correctAnswer = "饭后吃一个苹果对身体很好"
    )
)
