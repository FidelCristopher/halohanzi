package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 5: Telur & Masakan
 * Kosakata: 鸡蛋 (jīdàn), 菜 (cài)
 */

val bab7Stage5Part1Exercises = listOf(
    Exercise(
        id = "u7_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "鸡蛋",
        pinyinPrompt = "jīdàn",
        audioText = "鸡蛋",
        options = listOf(
            ExerciseOption(id = "u7_s5_p1_q1_o1", text = "telur ayam", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "telur ayam"
    ),
    Exercise(
        id = "u7_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "菜",
        pinyinPrompt = "cài",
        audioText = "菜",
        options = listOf(
            ExerciseOption(id = "u7_s5_p1_q2_o1", text = "masakan / sayur", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "masakan / sayur"
    ),
    Exercise(
        id = "u7_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s5_p1_mp1", left = "鸡蛋", leftPinyin = "jīdàn", right = "telur ayam"),
            MatchPair(id = "u7_s5_p1_mp2", left = "菜", leftPinyin = "cài", right = "masakan / sayur"),
            MatchPair(id = "u7_s5_p1_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s5_p1_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "鸡蛋",
        pinyinPrompt = "jīdàn",
        audioText = "鸡蛋",
        targetWord = "鸡蛋",
        correctAnswer = "jidan",
        keyboardKeys = listOf("j", "i", "d", "a", "n")
    ),
    Exercise(
        id = "u7_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "菜",
        pinyinPrompt = "cài",
        audioText = "菜",
        targetWord = "菜",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i")
    ),
    Exercise(
        id = "u7_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 每天 吃 个 鸡蛋",
        pinyinPrompt = "Wǒ měitiān chī gè jīdàn",
        audioText = "我每天吃个鸡蛋。",
        options = listOf(
            ExerciseOption(id = "u7_s5_p1_q6_o1", text = "Saya setiap hari makan sebutir telur.", isCorrect = true),
            ExerciseOption(id = "u7_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya setiap hari makan sebutir telur."
    ),
    Exercise(
        id = "u7_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 的 菜 真 丰富",
        pinyinPrompt = "Jīntiān de cài zhēn fēngfù",
        audioText = "今天的菜真丰富。",
        options = listOf(
            ExerciseOption(id = "u7_s5_p1_q7_o1", text = "Masakan hari ini benar-benar beragam.", isCorrect = true),
            ExerciseOption(id = "u7_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Masakan hari ini benar-benar beragam."
    ),
    Exercise(
        id = "u7_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya setiap hari makan sebutir telur.\" (arti 鸡蛋 = ________)",
        hanziPrompt = "我 每天 吃 个 鸡蛋",
        pinyinPrompt = "Wǒ měitiān chī gè jīdàn",
        audioText = "我每天吃个鸡蛋。",
        options = listOf(
            ExerciseOption(id = "u7_s5_p1_q8_o1", text = "telur ayam", isCorrect = true),
            ExerciseOption(id = "u7_s5_p1_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s5_p1_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "telur ayam"
    ),
    Exercise(
        id = "u7_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya setiap hari makan sebutir telur.",
        audioText = "我每天吃个鸡蛋。",
        wordChips = listOf(
            WordChip(id = "u7_s5_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u7_s5_p1_q9_c2", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u7_s5_p1_q9_c3", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u7_s5_p1_q9_c4", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u7_s5_p1_q9_c5", hanzi = "鸡蛋", pinyin = "jīdàn")
        ),
        correctOrder = listOf("我", "每天", "吃", "个", "鸡蛋"),
        correctAnswer = "我每天吃个鸡蛋"
    ),
    Exercise(
        id = "u7_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Masakan hari ini benar-benar beragam.",
        audioText = "今天的菜真丰富。",
        wordChips = listOf(
            WordChip(id = "u7_s5_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u7_s5_p1_q10_c2", hanzi = "的", pinyin = "de"),
            WordChip(id = "u7_s5_p1_q10_c3", hanzi = "菜", pinyin = "cài"),
            WordChip(id = "u7_s5_p1_q10_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u7_s5_p1_q10_c5", hanzi = "丰富", pinyin = "fēngfù")
        ),
        correctOrder = listOf("今天", "的", "菜", "真", "丰富"),
        correctAnswer = "今天的菜真丰富"
    )
)

val bab7Stage5Part2Exercises = listOf(
    Exercise(
        id = "u7_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "鸡蛋",
        pinyinPrompt = "jīdàn",
        audioText = "鸡蛋",
        options = listOf(
            ExerciseOption(id = "u7_s5_p2_q1_o1", text = "telur ayam", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "telur ayam"
    ),
    Exercise(
        id = "u7_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "菜",
        pinyinPrompt = "cài",
        audioText = "菜",
        options = listOf(
            ExerciseOption(id = "u7_s5_p2_q2_o1", text = "masakan / sayur", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "masakan / sayur"
    ),
    Exercise(
        id = "u7_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s5_p2_mp1", left = "鸡蛋", leftPinyin = "jīdàn", right = "telur ayam"),
            MatchPair(id = "u7_s5_p2_mp2", left = "菜", leftPinyin = "cài", right = "masakan / sayur"),
            MatchPair(id = "u7_s5_p2_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s5_p2_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "鸡蛋",
        pinyinPrompt = "jīdàn",
        audioText = "鸡蛋",
        targetWord = "鸡蛋",
        correctAnswer = "jidan",
        keyboardKeys = listOf("j", "i", "d", "a", "n")
    ),
    Exercise(
        id = "u7_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "菜",
        pinyinPrompt = "cài",
        audioText = "菜",
        targetWord = "菜",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i")
    ),
    Exercise(
        id = "u7_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "早饭 吃一 个煮 鸡蛋 很有 营养",
        pinyinPrompt = "Zǎofàn chīyí gèzhǔ jīdàn hěnyǒu yíngyǎng",
        audioText = "早饭吃一个煮鸡蛋很有营养。",
        options = listOf(
            ExerciseOption(id = "u7_s5_p2_q6_o1", text = "Sarapan sebutir telur rebus sangat bergizi.", isCorrect = true),
            ExerciseOption(id = "u7_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sarapan sebutir telur rebus sangat bergizi."
    ),
    Exercise(
        id = "u7_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我很 喜欢吃 妈妈 做的 印尼 菜",
        pinyinPrompt = "Wǒhěn xǐhuanchī māma zuòde Yìnní cài",
        audioText = "我很喜欢吃妈妈做的印尼菜。",
        options = listOf(
            ExerciseOption(id = "u7_s5_p2_q7_o1", text = "Saya sangat suka makan masakan Indonesia buatan ibu.", isCorrect = true),
            ExerciseOption(id = "u7_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sangat suka makan masakan Indonesia buatan ibu."
    ),
    Exercise(
        id = "u7_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sarapan sebutir telur rebus sangat bergizi.\" (arti 鸡蛋 = ________)",
        hanziPrompt = "早饭 吃一 个煮 鸡蛋 很有 营养",
        pinyinPrompt = "Zǎofàn chīyí gèzhǔ jīdàn hěnyǒu yíngyǎng",
        audioText = "早饭吃一个煮鸡蛋很有营养。",
        options = listOf(
            ExerciseOption(id = "u7_s5_p2_q8_o1", text = "telur ayam", isCorrect = true),
            ExerciseOption(id = "u7_s5_p2_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s5_p2_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "telur ayam"
    ),
    Exercise(
        id = "u7_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sarapan sebutir telur rebus sangat bergizi.",
        audioText = "早饭吃一个煮鸡蛋很有营养。",
        wordChips = listOf(
            WordChip(id = "u7_s5_p2_q9_c1", hanzi = "早饭", pinyin = "Zǎofàn"),
            WordChip(id = "u7_s5_p2_q9_c2", hanzi = "吃一", pinyin = "chīyí"),
            WordChip(id = "u7_s5_p2_q9_c3", hanzi = "个煮", pinyin = "gèzhǔ"),
            WordChip(id = "u7_s5_p2_q9_c4", hanzi = "鸡蛋", pinyin = "jīdàn"),
            WordChip(id = "u7_s5_p2_q9_c5", hanzi = "很有", pinyin = "hěnyǒu"),
            WordChip(id = "u7_s5_p2_q9_c6", hanzi = "营养", pinyin = "yíngyǎng")
        ),
        correctOrder = listOf("早饭", "吃一", "个煮", "鸡蛋", "很有", "营养"),
        correctAnswer = "早饭吃一个煮鸡蛋很有营养"
    ),
    Exercise(
        id = "u7_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya sangat suka makan masakan Indonesia buatan ibu.",
        audioText = "我很喜欢吃妈妈做的印尼菜。",
        wordChips = listOf(
            WordChip(id = "u7_s5_p2_q10_c1", hanzi = "我很", pinyin = "Wǒhěn"),
            WordChip(id = "u7_s5_p2_q10_c2", hanzi = "喜欢吃", pinyin = "xǐhuanchī"),
            WordChip(id = "u7_s5_p2_q10_c3", hanzi = "妈妈", pinyin = "māma"),
            WordChip(id = "u7_s5_p2_q10_c4", hanzi = "做的", pinyin = "zuòde"),
            WordChip(id = "u7_s5_p2_q10_c5", hanzi = "印尼", pinyin = "Yìnní"),
            WordChip(id = "u7_s5_p2_q10_c6", hanzi = "菜", pinyin = "cài")
        ),
        correctOrder = listOf("我很", "喜欢吃", "妈妈", "做的", "印尼", "菜"),
        correctAnswer = "我很喜欢吃妈妈做的印尼菜"
    )
)
