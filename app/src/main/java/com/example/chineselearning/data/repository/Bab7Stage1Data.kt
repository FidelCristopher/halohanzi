package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 1: Makan, Minum & Air
 * Kosakata: 吃 (chī), 喝 (hē), 水 (shuǐ)
 */

val bab7Stage1Part1Exercises = listOf(
    Exercise(
        id = "u7_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "吃",
        pinyinPrompt = "chī",
        audioText = "吃",
        options = listOf(
            ExerciseOption(id = "u7_s1_p1_q1_o1", text = "makan", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "makan"
    ),
    Exercise(
        id = "u7_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "喝",
        pinyinPrompt = "hē",
        audioText = "喝",
        options = listOf(
            ExerciseOption(id = "u7_s1_p1_q2_o1", text = "minum", imageRes = R.drawable.art_food_water, isCorrect = true),
            ExerciseOption(id = "u7_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "minum"
    ),
    Exercise(
        id = "u7_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s1_p1_mp1", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s1_p1_mp2", left = "喝", leftPinyin = "hē", right = "minum"),
            MatchPair(id = "u7_s1_p1_mp3", left = "水", leftPinyin = "shuǐ", right = "air"),
            MatchPair(id = "u7_s1_p1_mp4", left = "茶", leftPinyin = "chá", right = "teh")
        )
    ),
    Exercise(
        id = "u7_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "吃",
        pinyinPrompt = "chī",
        audioText = "吃",
        targetWord = "吃",
        correctAnswer = "chi",
        keyboardKeys = listOf("c", "h", "i")
    ),
    Exercise(
        id = "u7_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "喝",
        pinyinPrompt = "hē",
        audioText = "喝",
        targetWord = "喝",
        correctAnswer = "he",
        keyboardKeys = listOf("h", "e")
    ),
    Exercise(
        id = "u7_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 想 吃 什么",
        pinyinPrompt = "Nǐ xiǎng chī shénme",
        audioText = "你想吃什么。",
        options = listOf(
            ExerciseOption(id = "u7_s1_p1_q6_o1", text = "Kamu mau makan apa?", isCorrect = true),
            ExerciseOption(id = "u7_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu mau makan apa?"
    ),
    Exercise(
        id = "u7_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "多 喝 点 热 水",
        pinyinPrompt = "Duō hē diǎn rè shuǐ",
        audioText = "多喝点热水。",
        options = listOf(
            ExerciseOption(id = "u7_s1_p1_q7_o1", text = "Banyak-banyak minum air hangat ya.", isCorrect = true),
            ExerciseOption(id = "u7_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Banyak-banyak minum air hangat ya."
    ),
    Exercise(
        id = "u7_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kamu mau makan apa?\" (arti 吃 = ________)",
        hanziPrompt = "你 想 吃 什么",
        pinyinPrompt = "Nǐ xiǎng chī shénme",
        audioText = "你想吃什么。",
        options = listOf(
            ExerciseOption(id = "u7_s1_p1_q8_o1", text = "makan", isCorrect = true),
            ExerciseOption(id = "u7_s1_p1_q8_o2", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q8_o3", text = "air", isCorrect = false),
            ExerciseOption(id = "u7_s1_p1_q8_o4", text = "teh", isCorrect = false)
        ),
        correctAnswer = "makan"
    ),
    Exercise(
        id = "u7_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kamu mau makan apa?",
        audioText = "你想吃什么。",
        wordChips = listOf(
            WordChip(id = "u7_s1_p1_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u7_s1_p1_q9_c2", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u7_s1_p1_q9_c3", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u7_s1_p1_q9_c4", hanzi = "什么", pinyin = "shénme")
        ),
        correctOrder = listOf("你", "想", "吃", "什么"),
        correctAnswer = "你想吃什么"
    ),
    Exercise(
        id = "u7_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Banyak-banyak minum air hangat ya.",
        audioText = "多喝点热水。",
        wordChips = listOf(
            WordChip(id = "u7_s1_p1_q10_c1", hanzi = "多", pinyin = "Duō"),
            WordChip(id = "u7_s1_p1_q10_c2", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u7_s1_p1_q10_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u7_s1_p1_q10_c4", hanzi = "热", pinyin = "rè"),
            WordChip(id = "u7_s1_p1_q10_c5", hanzi = "水", pinyin = "shuǐ")
        ),
        correctOrder = listOf("多", "喝", "点", "热", "水"),
        correctAnswer = "多喝点热水"
    )
)

val bab7Stage1Part2Exercises = listOf(
    Exercise(
        id = "u7_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "喝",
        pinyinPrompt = "hē",
        audioText = "喝",
        options = listOf(
            ExerciseOption(id = "u7_s1_p2_q1_o1", text = "minum", imageRes = R.drawable.art_food_water, isCorrect = true),
            ExerciseOption(id = "u7_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "minum"
    ),
    Exercise(
        id = "u7_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "水",
        pinyinPrompt = "shuǐ",
        audioText = "水",
        options = listOf(
            ExerciseOption(id = "u7_s1_p2_q2_o1", text = "air", imageRes = R.drawable.art_food_water, isCorrect = true),
            ExerciseOption(id = "u7_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "air"
    ),
    Exercise(
        id = "u7_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s1_p2_mp1", left = "喝", leftPinyin = "hē", right = "minum"),
            MatchPair(id = "u7_s1_p2_mp2", left = "水", leftPinyin = "shuǐ", right = "air"),
            MatchPair(id = "u7_s1_p2_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s1_p2_mp4", left = "茶", leftPinyin = "chá", right = "teh")
        )
    ),
    Exercise(
        id = "u7_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "喝",
        pinyinPrompt = "hē",
        audioText = "喝",
        targetWord = "喝",
        correctAnswer = "he",
        keyboardKeys = listOf("h", "e")
    ),
    Exercise(
        id = "u7_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "水",
        pinyinPrompt = "shuǐ",
        audioText = "水",
        targetWord = "水",
        correctAnswer = "shui",
        keyboardKeys = listOf("s", "h", "u", "i")
    ),
    Exercise(
        id = "u7_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我饿 了 咱们 去吃 午饭 吧",
        pinyinPrompt = "Wǒè le zánmen qùchī wǔfàn ba",
        audioText = "我饿了咱们去吃午饭吧。",
        options = listOf(
            ExerciseOption(id = "u7_s1_p2_q6_o1", text = "Saya lapar, yuk kita pergi makan siang.", isCorrect = true),
            ExerciseOption(id = "u7_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya lapar, yuk kita pergi makan siang."
    ),
    Exercise(
        id = "u7_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "运动 后喝 一杯 水 很 舒服",
        pinyinPrompt = "Yùndòng hòuhē yìbēi shuǐ hěn shūfu",
        audioText = "运动后喝一杯水很舒服。",
        options = listOf(
            ExerciseOption(id = "u7_s1_p2_q7_o1", text = "Minum segelas air setelah olahraga terasa sangat segar.", isCorrect = true),
            ExerciseOption(id = "u7_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Minum segelas air setelah olahraga terasa sangat segar."
    ),
    Exercise(
        id = "u7_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya lapar, yuk kita pergi makan siang.\" (arti 喝 = ________)",
        hanziPrompt = "我饿 了 咱们 去吃 午饭 吧",
        pinyinPrompt = "Wǒè le zánmen qùchī wǔfàn ba",
        audioText = "我饿了咱们去吃午饭吧。",
        options = listOf(
            ExerciseOption(id = "u7_s1_p2_q8_o1", text = "minum", isCorrect = true),
            ExerciseOption(id = "u7_s1_p2_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q8_o3", text = "air", isCorrect = false),
            ExerciseOption(id = "u7_s1_p2_q8_o4", text = "teh", isCorrect = false)
        ),
        correctAnswer = "minum"
    ),
    Exercise(
        id = "u7_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya lapar, yuk kita pergi makan siang.",
        audioText = "我饿了咱们去吃午饭吧。",
        wordChips = listOf(
            WordChip(id = "u7_s1_p2_q9_c1", hanzi = "我饿", pinyin = "Wǒè"),
            WordChip(id = "u7_s1_p2_q9_c2", hanzi = "了", pinyin = "le"),
            WordChip(id = "u7_s1_p2_q9_c3", hanzi = "咱们", pinyin = "zánmen"),
            WordChip(id = "u7_s1_p2_q9_c4", hanzi = "去吃", pinyin = "qùchī"),
            WordChip(id = "u7_s1_p2_q9_c5", hanzi = "午饭", pinyin = "wǔfàn"),
            WordChip(id = "u7_s1_p2_q9_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("我饿", "了", "咱们", "去吃", "午饭", "吧"),
        correctAnswer = "我饿了咱们去吃午饭吧"
    ),
    Exercise(
        id = "u7_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Minum segelas air setelah olahraga terasa sangat segar.",
        audioText = "运动后喝一杯水很舒服。",
        wordChips = listOf(
            WordChip(id = "u7_s1_p2_q10_c1", hanzi = "运动", pinyin = "Yùndòng"),
            WordChip(id = "u7_s1_p2_q10_c2", hanzi = "后喝", pinyin = "hòuhē"),
            WordChip(id = "u7_s1_p2_q10_c3", hanzi = "一杯", pinyin = "yìbēi"),
            WordChip(id = "u7_s1_p2_q10_c4", hanzi = "水", pinyin = "shuǐ"),
            WordChip(id = "u7_s1_p2_q10_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u7_s1_p2_q10_c6", hanzi = "舒服", pinyin = "shūfu")
        ),
        correctOrder = listOf("运动", "后喝", "一杯", "水", "很", "舒服"),
        correctAnswer = "运动后喝一杯水很舒服"
    )
)
