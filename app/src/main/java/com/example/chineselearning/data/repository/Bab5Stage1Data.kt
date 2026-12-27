package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 1: Pagi Hari & Pagi Sekali
 * Kosakata: 早上 (zǎoshang), 早 (zǎo)
 */

val bab5Stage1Part1Exercises = listOf(
    Exercise(
        id = "u5_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "早上",
        pinyinPrompt = "zǎoshang",
        audioText = "早上",
        options = listOf(
            ExerciseOption(id = "u5_s1_p1_q1_o1", text = "pagi hari", imageRes = R.drawable.art_sun_morning, isCorrect = true),
            ExerciseOption(id = "u5_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pagi hari"
    ),
    Exercise(
        id = "u5_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "早",
        pinyinPrompt = "zǎo",
        audioText = "早",
        options = listOf(
            ExerciseOption(id = "u5_s1_p1_q2_o1", text = "pagi / awal", imageRes = R.drawable.art_sun_morning, isCorrect = true),
            ExerciseOption(id = "u5_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pagi / awal"
    ),
    Exercise(
        id = "u5_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s1_p1_mp1", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s1_p1_mp2", left = "早", leftPinyin = "zǎo", right = "pagi / awal"),
            MatchPair(id = "u5_s1_p1_mp3", left = "上午", leftPinyin = "shàngwǔ", right = "pagi menjelang siang"),
            MatchPair(id = "u5_s1_p1_mp4", left = "中午", leftPinyin = "zhōngwǔ", right = "tengah hari / siang")
        )
    ),
    Exercise(
        id = "u5_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "早上",
        pinyinPrompt = "zǎoshang",
        audioText = "早上",
        targetWord = "早上",
        correctAnswer = "zaoshang",
        keyboardKeys = listOf("z", "a", "o", "s", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u5_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "早",
        pinyinPrompt = "zǎo",
        audioText = "早",
        targetWord = "早",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o")
    ),
    Exercise(
        id = "u5_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "早上 好 精神 真 好",
        pinyinPrompt = "Zǎoshang hǎo jīngshen zhēn hǎo",
        audioText = "早上好精神真好。",
        options = listOf(
            ExerciseOption(id = "u5_s1_p1_q6_o1", text = "Selamat pagi, kelihatan segar sekali.", isCorrect = true),
            ExerciseOption(id = "u5_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Selamat pagi, kelihatan segar sekali."
    ),
    Exercise(
        id = "u5_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 你 来得 真 早",
        pinyinPrompt = "Jīntiān nǐ láide zhēn zǎo",
        audioText = "今天你来得真早。",
        options = listOf(
            ExerciseOption(id = "u5_s1_p1_q7_o1", text = "Hari ini kamu datang pagi sekali.", isCorrect = true),
            ExerciseOption(id = "u5_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini kamu datang pagi sekali."
    ),
    Exercise(
        id = "u5_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Selamat pagi, kelihatan segar sekali.\" (arti 早上 = ________)",
        hanziPrompt = "早上 好 精神 真 好",
        pinyinPrompt = "Zǎoshang hǎo jīngshen zhēn hǎo",
        audioText = "早上好精神真好。",
        options = listOf(
            ExerciseOption(id = "u5_s1_p1_q8_o1", text = "pagi hari", isCorrect = true),
            ExerciseOption(id = "u5_s1_p1_q8_o2", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q8_o3", text = "pagi menjelang siang", isCorrect = false),
            ExerciseOption(id = "u5_s1_p1_q8_o4", text = "tengah hari", isCorrect = false)
        ),
        correctAnswer = "pagi hari"
    ),
    Exercise(
        id = "u5_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Selamat pagi, kelihatan segar sekali.",
        audioText = "早上好精神真好。",
        wordChips = listOf(
            WordChip(id = "u5_s1_p1_q9_c1", hanzi = "早上", pinyin = "Zǎoshang"),
            WordChip(id = "u5_s1_p1_q9_c2", hanzi = "好", pinyin = "hǎo"),
            WordChip(id = "u5_s1_p1_q9_c3", hanzi = "精神", pinyin = "jīngshen"),
            WordChip(id = "u5_s1_p1_q9_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u5_s1_p1_q9_c5", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("早上", "好", "精神", "真", "好"),
        correctAnswer = "早上好精神真好"
    ),
    Exercise(
        id = "u5_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari ini kamu datang pagi sekali.",
        audioText = "今天你来得真早。",
        wordChips = listOf(
            WordChip(id = "u5_s1_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u5_s1_p1_q10_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u5_s1_p1_q10_c3", hanzi = "来得", pinyin = "láide"),
            WordChip(id = "u5_s1_p1_q10_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u5_s1_p1_q10_c5", hanzi = "早", pinyin = "zǎo")
        ),
        correctOrder = listOf("今天", "你", "来得", "真", "早"),
        correctAnswer = "今天你来得真早"
    )
)

val bab5Stage1Part2Exercises = listOf(
    Exercise(
        id = "u5_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "早上",
        pinyinPrompt = "zǎoshang",
        audioText = "早上",
        options = listOf(
            ExerciseOption(id = "u5_s1_p2_q1_o1", text = "pagi hari", imageRes = R.drawable.art_sun_morning, isCorrect = true),
            ExerciseOption(id = "u5_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pagi hari"
    ),
    Exercise(
        id = "u5_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "早",
        pinyinPrompt = "zǎo",
        audioText = "早",
        options = listOf(
            ExerciseOption(id = "u5_s1_p2_q2_o1", text = "pagi / awal", imageRes = R.drawable.art_sun_morning, isCorrect = true),
            ExerciseOption(id = "u5_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pagi / awal"
    ),
    Exercise(
        id = "u5_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s1_p2_mp1", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s1_p2_mp2", left = "早", leftPinyin = "zǎo", right = "pagi / awal"),
            MatchPair(id = "u5_s1_p2_mp3", left = "上午", leftPinyin = "shàngwǔ", right = "pagi menjelang siang"),
            MatchPair(id = "u5_s1_p2_mp4", left = "中午", leftPinyin = "zhōngwǔ", right = "tengah hari / siang")
        )
    ),
    Exercise(
        id = "u5_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "早上",
        pinyinPrompt = "zǎoshang",
        audioText = "早上",
        targetWord = "早上",
        correctAnswer = "zaoshang",
        keyboardKeys = listOf("z", "a", "o", "s", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u5_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "早",
        pinyinPrompt = "zǎo",
        audioText = "早",
        targetWord = "早",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o")
    ),
    Exercise(
        id = "u5_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 每天 早上 都喝 一杯 水",
        pinyinPrompt = "Wǒ měitiān zǎoshang dōuhē yìbēi shuǐ",
        audioText = "我每天早上都喝一杯水。",
        options = listOf(
            ExerciseOption(id = "u5_s1_p2_q6_o1", text = "Saya setiap pagi selalu minum segelas air.", isCorrect = true),
            ExerciseOption(id = "u5_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya setiap pagi selalu minum segelas air."
    ),
    Exercise(
        id = "u5_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "早睡 早起 对 身体 很 好",
        pinyinPrompt = "Zǎoshuì zǎoqǐ duì shēntǐ hěn hǎo",
        audioText = "早睡早起对身体很好。",
        options = listOf(
            ExerciseOption(id = "u5_s1_p2_q7_o1", text = "Tidur awal dan bangun pagi sangat baik bagi tubuh.", isCorrect = true),
            ExerciseOption(id = "u5_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tidur awal dan bangun pagi sangat baik bagi tubuh."
    ),
    Exercise(
        id = "u5_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya setiap pagi selalu minum segelas air.\" (arti 早上 = ________)",
        hanziPrompt = "我 每天 早上 都喝 一杯 水",
        pinyinPrompt = "Wǒ měitiān zǎoshang dōuhē yìbēi shuǐ",
        audioText = "我每天早上都喝一杯水。",
        options = listOf(
            ExerciseOption(id = "u5_s1_p2_q8_o1", text = "pagi hari", isCorrect = true),
            ExerciseOption(id = "u5_s1_p2_q8_o2", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q8_o3", text = "pagi menjelang siang", isCorrect = false),
            ExerciseOption(id = "u5_s1_p2_q8_o4", text = "tengah hari", isCorrect = false)
        ),
        correctAnswer = "pagi hari"
    ),
    Exercise(
        id = "u5_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya setiap pagi selalu minum segelas air.",
        audioText = "我每天早上都喝一杯水。",
        wordChips = listOf(
            WordChip(id = "u5_s1_p2_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u5_s1_p2_q9_c2", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u5_s1_p2_q9_c3", hanzi = "早上", pinyin = "zǎoshang"),
            WordChip(id = "u5_s1_p2_q9_c4", hanzi = "都喝", pinyin = "dōuhē"),
            WordChip(id = "u5_s1_p2_q9_c5", hanzi = "一杯", pinyin = "yìbēi"),
            WordChip(id = "u5_s1_p2_q9_c6", hanzi = "水", pinyin = "shuǐ")
        ),
        correctOrder = listOf("我", "每天", "早上", "都喝", "一杯", "水"),
        correctAnswer = "我每天早上都喝一杯水"
    ),
    Exercise(
        id = "u5_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tidur awal dan bangun pagi sangat baik bagi tubuh.",
        audioText = "早睡早起对身体很好。",
        wordChips = listOf(
            WordChip(id = "u5_s1_p2_q10_c1", hanzi = "早睡", pinyin = "Zǎoshuì"),
            WordChip(id = "u5_s1_p2_q10_c2", hanzi = "早起", pinyin = "zǎoqǐ"),
            WordChip(id = "u5_s1_p2_q10_c3", hanzi = "对", pinyin = "duì"),
            WordChip(id = "u5_s1_p2_q10_c4", hanzi = "身体", pinyin = "shēntǐ"),
            WordChip(id = "u5_s1_p2_q10_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u5_s1_p2_q10_c6", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("早睡", "早起", "对", "身体", "很", "好"),
        correctAnswer = "早睡早起对身体很好"
    )
)
