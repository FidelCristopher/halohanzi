package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 2: Bagaimana & Panas
 * Kosakata: 怎么样 (zěnmeyàng), 热 (rè)
 */

val bab13Stage2Part1Exercises = listOf(
    Exercise(
        id = "u13_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "怎么样",
        pinyinPrompt = "zěnmeyàng",
        audioText = "怎么样",
        options = listOf(
            ExerciseOption(id = "u13_s2_p1_q1_o1", text = "bagaimana", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u13_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bagaimana"
    ),
    Exercise(
        id = "u13_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "热",
        pinyinPrompt = "rè",
        audioText = "热",
        options = listOf(
            ExerciseOption(id = "u13_s2_p1_q2_o1", text = "panas", imageRes = R.drawable.art_weather_hot, isCorrect = true),
            ExerciseOption(id = "u13_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "panas"
    ),
    Exercise(
        id = "u13_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s2_p1_mp1", left = "怎么样", leftPinyin = "zěnmeyàng", right = "bagaimana"),
            MatchPair(id = "u13_s2_p1_mp2", left = "热", leftPinyin = "rè", right = "panas"),
            MatchPair(id = "u13_s2_p1_mp3", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s2_p1_mp4", left = "天", leftPinyin = "tiān", right = "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "怎么样",
        pinyinPrompt = "zěnmeyàng",
        audioText = "怎么样",
        targetWord = "怎么样",
        correctAnswer = "zenmeyang",
        keyboardKeys = listOf("z", "e", "n", "m", "e", "y", "a", "n", "g")
    ),
    Exercise(
        id = "u13_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "热",
        pinyinPrompt = "rè",
        audioText = "热",
        targetWord = "热",
        correctAnswer = "re",
        keyboardKeys = listOf("r", "e")
    ),
    Exercise(
        id = "u13_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "明天 天气 怎么样",
        pinyinPrompt = "Míngtiān tiānqì zěnmeyàng",
        audioText = "明天天气怎么样。",
        options = listOf(
            ExerciseOption(id = "u13_s2_p1_q6_o1", text = "Besok cuacanya bagaimana?", isCorrect = true),
            ExerciseOption(id = "u13_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok cuacanya bagaimana?"
    ),
    Exercise(
        id = "u13_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 中午 真 热",
        pinyinPrompt = "Jīntiān zhōngwǔ zhēn rè",
        audioText = "今天中午真热。",
        options = listOf(
            ExerciseOption(id = "u13_s2_p1_q7_o1", text = "Siang hari ini panas sekali.", isCorrect = true),
            ExerciseOption(id = "u13_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siang hari ini panas sekali."
    ),
    Exercise(
        id = "u13_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Besok cuacanya bagaimana?\" (arti 怎么样 = ________)",
        hanziPrompt = "明天 天气 怎么样",
        pinyinPrompt = "Míngtiān tiānqì zěnmeyàng",
        audioText = "明天天气怎么样。",
        options = listOf(
            ExerciseOption(id = "u13_s2_p1_q8_o1", text = "bagaimana", isCorrect = true),
            ExerciseOption(id = "u13_s2_p1_q8_o2", text = "cuaca", isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q8_o3", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s2_p1_q8_o4", text = "panas", isCorrect = false)
        ),
        correctAnswer = "bagaimana"
    ),
    Exercise(
        id = "u13_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Besok cuacanya bagaimana?",
        audioText = "明天天气怎么样。",
        wordChips = listOf(
            WordChip(id = "u13_s2_p1_q9_c1", hanzi = "明天", pinyin = "Míngtiān"),
            WordChip(id = "u13_s2_p1_q9_c2", hanzi = "天气", pinyin = "tiānqì"),
            WordChip(id = "u13_s2_p1_q9_c3", hanzi = "怎么样", pinyin = "zěnmeyàng")
        ),
        correctOrder = listOf("明天", "天气", "怎么样"),
        correctAnswer = "明天天气怎么样"
    ),
    Exercise(
        id = "u13_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Siang hari ini panas sekali.",
        audioText = "今天中午真热。",
        wordChips = listOf(
            WordChip(id = "u13_s2_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u13_s2_p1_q10_c2", hanzi = "中午", pinyin = "zhōngwǔ"),
            WordChip(id = "u13_s2_p1_q10_c3", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u13_s2_p1_q10_c4", hanzi = "热", pinyin = "rè")
        ),
        correctOrder = listOf("今天", "中午", "真", "热"),
        correctAnswer = "今天中午真热"
    )
)

val bab13Stage2Part2Exercises = listOf(
    Exercise(
        id = "u13_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "怎么样",
        pinyinPrompt = "zěnmeyàng",
        audioText = "怎么样",
        options = listOf(
            ExerciseOption(id = "u13_s2_p2_q1_o1", text = "bagaimana", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u13_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bagaimana"
    ),
    Exercise(
        id = "u13_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "热",
        pinyinPrompt = "rè",
        audioText = "热",
        options = listOf(
            ExerciseOption(id = "u13_s2_p2_q2_o1", text = "panas", imageRes = R.drawable.art_weather_hot, isCorrect = true),
            ExerciseOption(id = "u13_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "panas"
    ),
    Exercise(
        id = "u13_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s2_p2_mp1", left = "怎么样", leftPinyin = "zěnmeyàng", right = "bagaimana"),
            MatchPair(id = "u13_s2_p2_mp2", left = "热", leftPinyin = "rè", right = "panas"),
            MatchPair(id = "u13_s2_p2_mp3", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s2_p2_mp4", left = "天", leftPinyin = "tiān", right = "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "怎么样",
        pinyinPrompt = "zěnmeyàng",
        audioText = "怎么样",
        targetWord = "怎么样",
        correctAnswer = "zenmeyang",
        keyboardKeys = listOf("z", "e", "n", "m", "e", "y", "a", "n", "g")
    ),
    Exercise(
        id = "u13_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "热",
        pinyinPrompt = "rè",
        audioText = "热",
        targetWord = "热",
        correctAnswer = "re",
        keyboardKeys = listOf("r", "e")
    ),
    Exercise(
        id = "u13_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "雅加达 的天气 怎么样 常年 温暖 吗",
        pinyinPrompt = "Yǎjiādá detiānqì zěnmeyàng chángnián wēnnuǎn ma",
        audioText = "雅加达的天气怎么样常年温暖吗。",
        options = listOf(
            ExerciseOption(id = "u13_s2_p2_q6_o1", text = "Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?", isCorrect = true),
            ExerciseOption(id = "u13_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?"
    ),
    Exercise(
        id = "u13_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "夏天 太热 了我 想 喝 冰水",
        pinyinPrompt = "Xiàtiān tàirè lewǒ xiǎng hē bīngshuǐ",
        audioText = "夏天太热了我想喝冰水。",
        options = listOf(
            ExerciseOption(id = "u13_s2_p2_q7_o1", text = "Musim panas terlalu terik, saya mau minum air dingin.", isCorrect = true),
            ExerciseOption(id = "u13_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Musim panas terlalu terik, saya mau minum air dingin."
    ),
    Exercise(
        id = "u13_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?\" (arti 怎么样 = ________)",
        hanziPrompt = "雅加达 的天气 怎么样 常年 温暖 吗",
        pinyinPrompt = "Yǎjiādá detiānqì zěnmeyàng chángnián wēnnuǎn ma",
        audioText = "雅加达的天气怎么样常年温暖吗。",
        options = listOf(
            ExerciseOption(id = "u13_s2_p2_q8_o1", text = "bagaimana", isCorrect = true),
            ExerciseOption(id = "u13_s2_p2_q8_o2", text = "cuaca", isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q8_o3", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s2_p2_q8_o4", text = "panas", isCorrect = false)
        ),
        correctAnswer = "bagaimana"
    ),
    Exercise(
        id = "u13_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Cuaca di Jakarta bagaimana, apakah hangat sepanjang tahun?",
        audioText = "雅加达的天气怎么样常年温暖吗。",
        wordChips = listOf(
            WordChip(id = "u13_s2_p2_q9_c1", hanzi = "雅加达", pinyin = "Yǎjiādá"),
            WordChip(id = "u13_s2_p2_q9_c2", hanzi = "的天气", pinyin = "detiānqì"),
            WordChip(id = "u13_s2_p2_q9_c3", hanzi = "怎么样", pinyin = "zěnmeyàng"),
            WordChip(id = "u13_s2_p2_q9_c4", hanzi = "常年", pinyin = "chángnián"),
            WordChip(id = "u13_s2_p2_q9_c5", hanzi = "温暖", pinyin = "wēnnuǎn"),
            WordChip(id = "u13_s2_p2_q9_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("雅加达", "的天气", "怎么样", "常年", "温暖", "吗"),
        correctAnswer = "雅加达的天气怎么样常年温暖吗"
    ),
    Exercise(
        id = "u13_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Musim panas terlalu terik, saya mau minum air dingin.",
        audioText = "夏天太热了我想喝冰水。",
        wordChips = listOf(
            WordChip(id = "u13_s2_p2_q10_c1", hanzi = "夏天", pinyin = "Xiàtiān"),
            WordChip(id = "u13_s2_p2_q10_c2", hanzi = "太热", pinyin = "tàirè"),
            WordChip(id = "u13_s2_p2_q10_c3", hanzi = "了我", pinyin = "lewǒ"),
            WordChip(id = "u13_s2_p2_q10_c4", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u13_s2_p2_q10_c5", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u13_s2_p2_q10_c6", hanzi = "冰水", pinyin = "bīngshuǐ")
        ),
        correctOrder = listOf("夏天", "太热", "了我", "想", "喝", "冰水"),
        correctAnswer = "夏天太热了我想喝冰水"
    )
)
