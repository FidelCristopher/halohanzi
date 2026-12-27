package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 7: Ini & Itu (Spesifik)
 * Kosakata: 这个 (zhège), 那个 (nàge)
 */

val bab9Stage7Part1Exercises = listOf(
    Exercise(
        id = "u9_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这个",
        pinyinPrompt = "zhège",
        audioText = "这个",
        options = listOf(
            ExerciseOption(id = "u9_s7_p1_q1_o1", text = "yang ini", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u9_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yang ini"
    ),
    Exercise(
        id = "u9_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "那个",
        pinyinPrompt = "nàge",
        audioText = "那个",
        options = listOf(
            ExerciseOption(id = "u9_s7_p1_q2_o1", text = "yang itu", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u9_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yang itu"
    ),
    Exercise(
        id = "u9_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s7_p1_mp1", left = "这个", leftPinyin = "zhège", right = "yang ini"),
            MatchPair(id = "u9_s7_p1_mp2", left = "那个", leftPinyin = "nàge", right = "yang itu"),
            MatchPair(id = "u9_s7_p1_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s7_p1_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这个",
        pinyinPrompt = "zhège",
        audioText = "这个",
        targetWord = "这个",
        correctAnswer = "zhege",
        keyboardKeys = listOf("z", "h", "e", "g", "e")
    ),
    Exercise(
        id = "u9_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "那个",
        pinyinPrompt = "nàge",
        audioText = "那个",
        targetWord = "那个",
        correctAnswer = "nage",
        keyboardKeys = listOf("n", "a", "g", "e")
    ),
    Exercise(
        id = "u9_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 要 买 这个",
        pinyinPrompt = "Wǒ yào mǎi zhège",
        audioText = "我要买这个。",
        options = listOf(
            ExerciseOption(id = "u9_s7_p1_q6_o1", text = "Saya mau membeli yang ini.", isCorrect = true),
            ExerciseOption(id = "u9_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya mau membeli yang ini."
    ),
    Exercise(
        id = "u9_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "那个 杯子 很 好看",
        pinyinPrompt = "Nàge bēizi hěn hǎokàn",
        audioText = "那个杯子很好看。",
        options = listOf(
            ExerciseOption(id = "u9_s7_p1_q7_o1", text = "Gelas yang itu sangat bagus.", isCorrect = true),
            ExerciseOption(id = "u9_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Gelas yang itu sangat bagus."
    ),
    Exercise(
        id = "u9_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya mau membeli yang ini.\" (arti 这个 = ________)",
        hanziPrompt = "我 要 买 这个",
        pinyinPrompt = "Wǒ yào mǎi zhège",
        audioText = "我要买这个。",
        options = listOf(
            ExerciseOption(id = "u9_s7_p1_q8_o1", text = "yang ini", isCorrect = true),
            ExerciseOption(id = "u9_s7_p1_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s7_p1_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "yang ini"
    ),
    Exercise(
        id = "u9_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya mau membeli yang ini.",
        audioText = "我要买这个。",
        wordChips = listOf(
            WordChip(id = "u9_s7_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u9_s7_p1_q9_c2", hanzi = "要", pinyin = "yào"),
            WordChip(id = "u9_s7_p1_q9_c3", hanzi = "买", pinyin = "mǎi"),
            WordChip(id = "u9_s7_p1_q9_c4", hanzi = "这个", pinyin = "zhège")
        ),
        correctOrder = listOf("我", "要", "买", "这个"),
        correctAnswer = "我要买这个"
    ),
    Exercise(
        id = "u9_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Gelas yang itu sangat bagus.",
        audioText = "那个杯子很好看。",
        wordChips = listOf(
            WordChip(id = "u9_s7_p1_q10_c1", hanzi = "那个", pinyin = "Nàge"),
            WordChip(id = "u9_s7_p1_q10_c2", hanzi = "杯子", pinyin = "bēizi"),
            WordChip(id = "u9_s7_p1_q10_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u9_s7_p1_q10_c4", hanzi = "好看", pinyin = "hǎokàn")
        ),
        correctOrder = listOf("那个", "杯子", "很", "好看"),
        correctAnswer = "那个杯子很好看"
    )
)

val bab9Stage7Part2Exercises = listOf(
    Exercise(
        id = "u9_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这个",
        pinyinPrompt = "zhège",
        audioText = "这个",
        options = listOf(
            ExerciseOption(id = "u9_s7_p2_q1_o1", text = "yang ini", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u9_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yang ini"
    ),
    Exercise(
        id = "u9_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "那个",
        pinyinPrompt = "nàge",
        audioText = "那个",
        options = listOf(
            ExerciseOption(id = "u9_s7_p2_q2_o1", text = "yang itu", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u9_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yang itu"
    ),
    Exercise(
        id = "u9_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s7_p2_mp1", left = "这个", leftPinyin = "zhège", right = "yang ini"),
            MatchPair(id = "u9_s7_p2_mp2", left = "那个", leftPinyin = "nàge", right = "yang itu"),
            MatchPair(id = "u9_s7_p2_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s7_p2_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这个",
        pinyinPrompt = "zhège",
        audioText = "这个",
        targetWord = "这个",
        correctAnswer = "zhege",
        keyboardKeys = listOf("z", "h", "e", "g", "e")
    ),
    Exercise(
        id = "u9_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "那个",
        pinyinPrompt = "nàge",
        audioText = "那个",
        targetWord = "那个",
        correctAnswer = "nage",
        keyboardKeys = listOf("n", "a", "g", "e")
    ),
    Exercise(
        id = "u9_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这个 苹果 比 那个 甜 一点儿",
        pinyinPrompt = "Zhège píngguǒ bǐ nàge tián yìdiǎnr",
        audioText = "这个苹果比那个甜一点儿。",
        options = listOf(
            ExerciseOption(id = "u9_s7_p2_q6_o1", text = "Apel yang ini sedikit lebih manis daripada yang itu.", isCorrect = true),
            ExerciseOption(id = "u9_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apel yang ini sedikit lebih manis daripada yang itu."
    ),
    Exercise(
        id = "u9_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "老板 请帮 我 打包 那个 面包",
        pinyinPrompt = "Lǎobǎn qǐngbāng wǒ dǎbāo nàge miànbāo",
        audioText = "老板请帮我打包那个面包。",
        options = listOf(
            ExerciseOption(id = "u9_s7_p2_q7_o1", text = "Bos, tolong bungkuskan roti yang itu.", isCorrect = true),
            ExerciseOption(id = "u9_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Bos, tolong bungkuskan roti yang itu."
    ),
    Exercise(
        id = "u9_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Apel yang ini sedikit lebih manis daripada yang itu.\" (arti 这个 = ________)",
        hanziPrompt = "这个 苹果 比 那个 甜 一点儿",
        pinyinPrompt = "Zhège píngguǒ bǐ nàge tián yìdiǎnr",
        audioText = "这个苹果比那个甜一点儿。",
        options = listOf(
            ExerciseOption(id = "u9_s7_p2_q8_o1", text = "yang ini", isCorrect = true),
            ExerciseOption(id = "u9_s7_p2_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s7_p2_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "yang ini"
    ),
    Exercise(
        id = "u9_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Apel yang ini sedikit lebih manis daripada yang itu.",
        audioText = "这个苹果比那个甜一点儿。",
        wordChips = listOf(
            WordChip(id = "u9_s7_p2_q9_c1", hanzi = "这个", pinyin = "Zhège"),
            WordChip(id = "u9_s7_p2_q9_c2", hanzi = "苹果", pinyin = "píngguǒ"),
            WordChip(id = "u9_s7_p2_q9_c3", hanzi = "比", pinyin = "bǐ"),
            WordChip(id = "u9_s7_p2_q9_c4", hanzi = "那个", pinyin = "nàge"),
            WordChip(id = "u9_s7_p2_q9_c5", hanzi = "甜", pinyin = "tián"),
            WordChip(id = "u9_s7_p2_q9_c6", hanzi = "一点儿", pinyin = "yìdiǎnr")
        ),
        correctOrder = listOf("这个", "苹果", "比", "那个", "甜", "一点儿"),
        correctAnswer = "这个苹果比那个甜一点儿"
    ),
    Exercise(
        id = "u9_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Bos, tolong bungkuskan roti yang itu.",
        audioText = "老板请帮我打包那个面包。",
        wordChips = listOf(
            WordChip(id = "u9_s7_p2_q10_c1", hanzi = "老板", pinyin = "Lǎobǎn"),
            WordChip(id = "u9_s7_p2_q10_c2", hanzi = "请帮", pinyin = "qǐngbāng"),
            WordChip(id = "u9_s7_p2_q10_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u9_s7_p2_q10_c4", hanzi = "打包", pinyin = "dǎbāo"),
            WordChip(id = "u9_s7_p2_q10_c5", hanzi = "那个", pinyin = "nàge"),
            WordChip(id = "u9_s7_p2_q10_c6", hanzi = "面包", pinyin = "miànbāo")
        ),
        correctOrder = listOf("老板", "请帮", "我", "打包", "那个", "面包"),
        correctAnswer = "老板请帮我打包那个面包"
    )
)
