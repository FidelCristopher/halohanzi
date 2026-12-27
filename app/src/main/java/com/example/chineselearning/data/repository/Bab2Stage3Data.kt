package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 3: Pacar Perempuan & Rekan Kerja
 * Kosakata: 女朋友 (nǚpéngyou), 同事 (tóngshì)
 */

val bab2Stage3Part1Exercises = listOf(
    Exercise(
        id = "u2_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "女朋友",
        pinyinPrompt = "nǚpéngyou",
        audioText = "女朋友",
        options = listOf(
            ExerciseOption(id = "u2_s3_p1_q1_o1", text = "pacar perempuan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pacar perempuan"
    ),
    Exercise(
        id = "u2_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "同事",
        pinyinPrompt = "tóngshì",
        audioText = "同事",
        options = listOf(
            ExerciseOption(id = "u2_s3_p1_q2_o1", text = "rekan kerja", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u2_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "rekan kerja"
    ),
    Exercise(
        id = "u2_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s3_p1_mp1", left = "女朋友", leftPinyin = "nǚpéngyou", right = "pacar perempuan"),
            MatchPair(id = "u2_s3_p1_mp2", left = "同事", leftPinyin = "tóngshì", right = "rekan kerja"),
            MatchPair(id = "u2_s3_p1_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s3_p1_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "女朋友",
        pinyinPrompt = "nǚpéngyou",
        audioText = "女朋友",
        targetWord = "女朋友",
        correctAnswer = "nvpengyou",
        keyboardKeys = listOf("n", "v", "p", "e", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "同事",
        pinyinPrompt = "tóngshì",
        audioText = "同事",
        targetWord = "同事",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i")
    ),
    Exercise(
        id = "u2_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她 是 我 女朋友",
        pinyinPrompt = "Tā shì wǒ nǚpéngyou",
        audioText = "她是我女朋友。",
        options = listOf(
            ExerciseOption(id = "u2_s3_p1_q6_o1", text = "Dia adalah pacar perempuan saya.", isCorrect = true),
            ExerciseOption(id = "u2_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia adalah pacar perempuan saya."
    ),
    Exercise(
        id = "u2_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 是 公司 同事",
        pinyinPrompt = "Wǒmen shì gōngsī tóngshì",
        audioText = "我们是公司同事。",
        options = listOf(
            ExerciseOption(id = "u2_s3_p1_q7_o1", text = "Kami adalah rekan sekantor.", isCorrect = true),
            ExerciseOption(id = "u2_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kami adalah rekan sekantor."
    ),
    Exercise(
        id = "u2_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dia adalah pacar perempuan saya.\" (arti 女朋友 = ________)",
        hanziPrompt = "她 是 我 女朋友",
        pinyinPrompt = "Tā shì wǒ nǚpéngyou",
        audioText = "她是我女朋友。",
        options = listOf(
            ExerciseOption(id = "u2_s3_p1_q8_o1", text = "pacar perempuan", isCorrect = true),
            ExerciseOption(id = "u2_s3_p1_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s3_p1_q8_o4", text = "akhiran jamak", isCorrect = false)
        ),
        correctAnswer = "pacar perempuan"
    ),
    Exercise(
        id = "u2_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dia adalah pacar perempuan saya.",
        audioText = "她是我女朋友。",
        wordChips = listOf(
            WordChip(id = "u2_s3_p1_q9_c1", hanzi = "她", pinyin = "Tā"),
            WordChip(id = "u2_s3_p1_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s3_p1_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u2_s3_p1_q9_c4", hanzi = "女朋友", pinyin = "nǚpéngyou")
        ),
        correctOrder = listOf("她", "是", "我", "女朋友"),
        correctAnswer = "她是我女朋友"
    ),
    Exercise(
        id = "u2_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kami adalah rekan sekantor.",
        audioText = "我们是公司同事。",
        wordChips = listOf(
            WordChip(id = "u2_s3_p1_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u2_s3_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s3_p1_q10_c3", hanzi = "公司", pinyin = "gōngsī"),
            WordChip(id = "u2_s3_p1_q10_c4", hanzi = "同事", pinyin = "tóngshì")
        ),
        correctOrder = listOf("我们", "是", "公司", "同事"),
        correctAnswer = "我们是公司同事"
    )
)

val bab2Stage3Part2Exercises = listOf(
    Exercise(
        id = "u2_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "女朋友",
        pinyinPrompt = "nǚpéngyou",
        audioText = "女朋友",
        options = listOf(
            ExerciseOption(id = "u2_s3_p2_q1_o1", text = "pacar perempuan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pacar perempuan"
    ),
    Exercise(
        id = "u2_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "同事",
        pinyinPrompt = "tóngshì",
        audioText = "同事",
        options = listOf(
            ExerciseOption(id = "u2_s3_p2_q2_o1", text = "rekan kerja", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u2_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "rekan kerja"
    ),
    Exercise(
        id = "u2_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s3_p2_mp1", left = "女朋友", leftPinyin = "nǚpéngyou", right = "pacar perempuan"),
            MatchPair(id = "u2_s3_p2_mp2", left = "同事", leftPinyin = "tóngshì", right = "rekan kerja"),
            MatchPair(id = "u2_s3_p2_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s3_p2_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "女朋友",
        pinyinPrompt = "nǚpéngyou",
        audioText = "女朋友",
        targetWord = "女朋友",
        correctAnswer = "nvpengyou",
        keyboardKeys = listOf("n", "v", "p", "e", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "同事",
        pinyinPrompt = "tóngshì",
        audioText = "同事",
        targetWord = "同事",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i")
    ),
    Exercise(
        id = "u2_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 女朋友 很 喜欢 喝 奶茶",
        pinyinPrompt = "Wǒ nǚpéngyou hěn xǐhuan hē nǎichá",
        audioText = "我女朋友很喜欢喝奶茶。",
        options = listOf(
            ExerciseOption(id = "u2_s3_p2_q6_o1", text = "Pacar saya sangat suka minum teh susu.", isCorrect = true),
            ExerciseOption(id = "u2_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Pacar saya sangat suka minum teh susu."
    ),
    Exercise(
        id = "u2_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "中午 我和 同事 一起 吃 午饭",
        pinyinPrompt = "Zhōngwǔ wǒhé tóngshì yìqǐ chī wǔfàn",
        audioText = "中午我和同事一起吃午饭。",
        options = listOf(
            ExerciseOption(id = "u2_s3_p2_q7_o1", text = "Siang ini saya makan siang bersama rekan kerja.", isCorrect = true),
            ExerciseOption(id = "u2_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siang ini saya makan siang bersama rekan kerja."
    ),
    Exercise(
        id = "u2_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Pacar saya sangat suka minum teh susu.\" (arti 女朋友 = ________)",
        hanziPrompt = "我 女朋友 很 喜欢 喝 奶茶",
        pinyinPrompt = "Wǒ nǚpéngyou hěn xǐhuan hē nǎichá",
        audioText = "我女朋友很喜欢喝奶茶。",
        options = listOf(
            ExerciseOption(id = "u2_s3_p2_q8_o1", text = "pacar perempuan", isCorrect = true),
            ExerciseOption(id = "u2_s3_p2_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s3_p2_q8_o4", text = "akhiran jamak", isCorrect = false)
        ),
        correctAnswer = "pacar perempuan"
    ),
    Exercise(
        id = "u2_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Pacar saya sangat suka minum teh susu.",
        audioText = "我女朋友很喜欢喝奶茶。",
        wordChips = listOf(
            WordChip(id = "u2_s3_p2_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u2_s3_p2_q9_c2", hanzi = "女朋友", pinyin = "nǚpéngyou"),
            WordChip(id = "u2_s3_p2_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u2_s3_p2_q9_c4", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u2_s3_p2_q9_c5", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u2_s3_p2_q9_c6", hanzi = "奶茶", pinyin = "nǎichá")
        ),
        correctOrder = listOf("我", "女朋友", "很", "喜欢", "喝", "奶茶"),
        correctAnswer = "我女朋友很喜欢喝奶茶"
    ),
    Exercise(
        id = "u2_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Siang ini saya makan siang bersama rekan kerja.",
        audioText = "中午我和同事一起吃午饭。",
        wordChips = listOf(
            WordChip(id = "u2_s3_p2_q10_c1", hanzi = "中午", pinyin = "Zhōngwǔ"),
            WordChip(id = "u2_s3_p2_q10_c2", hanzi = "我和", pinyin = "wǒhé"),
            WordChip(id = "u2_s3_p2_q10_c3", hanzi = "同事", pinyin = "tóngshì"),
            WordChip(id = "u2_s3_p2_q10_c4", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u2_s3_p2_q10_c5", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u2_s3_p2_q10_c6", hanzi = "午饭", pinyin = "wǔfàn")
        ),
        correctOrder = listOf("中午", "我和", "同事", "一起", "吃", "午饭"),
        correctAnswer = "中午我和同事一起吃午饭"
    )
)
