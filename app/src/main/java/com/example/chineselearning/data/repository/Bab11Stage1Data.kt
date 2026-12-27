package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 1: Sekolah & SD
 * Kosakata: 学校 (xuéxiào), 小学 (xiǎoxué)
 */

val bab11Stage1Part1Exercises = listOf(
    Exercise(
        id = "u11_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "学校",
        pinyinPrompt = "xuéxiào",
        audioText = "学校",
        options = listOf(
            ExerciseOption(id = "u11_s1_p1_q1_o1", text = "sekolah", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u11_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sekolah"
    ),
    Exercise(
        id = "u11_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "小学",
        pinyinPrompt = "xiǎoxué",
        audioText = "小学",
        options = listOf(
            ExerciseOption(id = "u11_s1_p1_q2_o1", text = "sekolah dasar (SD)", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u11_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sekolah dasar (SD)"
    ),
    Exercise(
        id = "u11_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s1_p1_mp1", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s1_p1_mp2", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)"),
            MatchPair(id = "u11_s1_p1_mp3", left = "中学", leftPinyin = "zhōngxué", right = "sekolah menengah"),
            MatchPair(id = "u11_s1_p1_mp4", left = "大学", leftPinyin = "dàxué", right = "universitas")
        )
    ),
    Exercise(
        id = "u11_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "学校",
        pinyinPrompt = "xuéxiào",
        audioText = "学校",
        targetWord = "学校",
        correctAnswer = "xuexiao",
        keyboardKeys = listOf("x", "u", "e", "x", "i", "a", "o")
    ),
    Exercise(
        id = "u11_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "小学",
        pinyinPrompt = "xiǎoxué",
        audioText = "小学",
        targetWord = "小学",
        correctAnswer = "xiaoxue",
        keyboardKeys = listOf("x", "i", "a", "o", "x", "u", "e")
    ),
    Exercise(
        id = "u11_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 学校 很 漂亮",
        pinyinPrompt = "Wǒmen xuéxiào hěn piàoliang",
        audioText = "我们学校很漂亮。",
        options = listOf(
            ExerciseOption(id = "u11_s1_p1_q6_o1", text = "Sekolah kami sangat indah.", isCorrect = true),
            ExerciseOption(id = "u11_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sekolah kami sangat indah."
    ),
    Exercise(
        id = "u11_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "弟弟 正在 上 小学",
        pinyinPrompt = "Dìdi zhèngzài shàng xiǎoxué",
        audioText = "弟弟正在上小学。",
        options = listOf(
            ExerciseOption(id = "u11_s1_p1_q7_o1", text = "Adik laki-laki sedang bersekolah di SD.", isCorrect = true),
            ExerciseOption(id = "u11_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik laki-laki sedang bersekolah di SD."
    ),
    Exercise(
        id = "u11_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sekolah kami sangat indah.\" (arti 学校 = ________)",
        hanziPrompt = "我们 学校 很 漂亮",
        pinyinPrompt = "Wǒmen xuéxiào hěn piàoliang",
        audioText = "我们学校很漂亮。",
        options = listOf(
            ExerciseOption(id = "u11_s1_p1_q8_o1", text = "sekolah", isCorrect = true),
            ExerciseOption(id = "u11_s1_p1_q8_o2", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q8_o3", text = "sekolah menengah", isCorrect = false),
            ExerciseOption(id = "u11_s1_p1_q8_o4", text = "universitas", isCorrect = false)
        ),
        correctAnswer = "sekolah"
    ),
    Exercise(
        id = "u11_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sekolah kami sangat indah.",
        audioText = "我们学校很漂亮。",
        wordChips = listOf(
            WordChip(id = "u11_s1_p1_q9_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u11_s1_p1_q9_c2", hanzi = "学校", pinyin = "xuéxiào"),
            WordChip(id = "u11_s1_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u11_s1_p1_q9_c4", hanzi = "漂亮", pinyin = "piàoliang")
        ),
        correctOrder = listOf("我们", "学校", "很", "漂亮"),
        correctAnswer = "我们学校很漂亮"
    ),
    Exercise(
        id = "u11_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Adik laki-laki sedang bersekolah di SD.",
        audioText = "弟弟正在上小学。",
        wordChips = listOf(
            WordChip(id = "u11_s1_p1_q10_c1", hanzi = "弟弟", pinyin = "Dìdi"),
            WordChip(id = "u11_s1_p1_q10_c2", hanzi = "正在", pinyin = "zhèngzài"),
            WordChip(id = "u11_s1_p1_q10_c3", hanzi = "上", pinyin = "shàng"),
            WordChip(id = "u11_s1_p1_q10_c4", hanzi = "小学", pinyin = "xiǎoxué")
        ),
        correctOrder = listOf("弟弟", "正在", "上", "小学"),
        correctAnswer = "弟弟正在上小学"
    )
)

val bab11Stage1Part2Exercises = listOf(
    Exercise(
        id = "u11_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "学校",
        pinyinPrompt = "xuéxiào",
        audioText = "学校",
        options = listOf(
            ExerciseOption(id = "u11_s1_p2_q1_o1", text = "sekolah", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u11_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sekolah"
    ),
    Exercise(
        id = "u11_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "小学",
        pinyinPrompt = "xiǎoxué",
        audioText = "小学",
        options = listOf(
            ExerciseOption(id = "u11_s1_p2_q2_o1", text = "sekolah dasar (SD)", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u11_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sekolah dasar (SD)"
    ),
    Exercise(
        id = "u11_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s1_p2_mp1", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s1_p2_mp2", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)"),
            MatchPair(id = "u11_s1_p2_mp3", left = "中学", leftPinyin = "zhōngxué", right = "sekolah menengah"),
            MatchPair(id = "u11_s1_p2_mp4", left = "大学", leftPinyin = "dàxué", right = "universitas")
        )
    ),
    Exercise(
        id = "u11_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "学校",
        pinyinPrompt = "xuéxiào",
        audioText = "学校",
        targetWord = "学校",
        correctAnswer = "xuexiao",
        keyboardKeys = listOf("x", "u", "e", "x", "i", "a", "o")
    ),
    Exercise(
        id = "u11_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "小学",
        pinyinPrompt = "xiǎoxué",
        audioText = "小学",
        targetWord = "小学",
        correctAnswer = "xiaoxue",
        keyboardKeys = listOf("x", "i", "a", "o", "x", "u", "e")
    ),
    Exercise(
        id = "u11_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "学校 操场 上有 很多 学生 跑步",
        pinyinPrompt = "Xuéxiào cāochǎng shàngyǒu hěnduō xuéshēng pǎobù",
        audioText = "学校操场上有很多学生跑步。",
        options = listOf(
            ExerciseOption(id = "u11_s1_p2_q6_o1", text = "Di lapangan sekolah ada banyak siswa berlari.", isCorrect = true),
            ExerciseOption(id = "u11_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di lapangan sekolah ada banyak siswa berlari."
    ),
    Exercise(
        id = "u11_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这所 小学 离 我家 很 近",
        pinyinPrompt = "Zhèsuǒ xiǎoxué lí wǒjiā hěn jìn",
        audioText = "这所小学离我家很近。",
        options = listOf(
            ExerciseOption(id = "u11_s1_p2_q7_o1", text = "SD ini sangat dekat dari rumah saya.", isCorrect = true),
            ExerciseOption(id = "u11_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "SD ini sangat dekat dari rumah saya."
    ),
    Exercise(
        id = "u11_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di lapangan sekolah ada banyak siswa berlari.\" (arti 学校 = ________)",
        hanziPrompt = "学校 操场 上有 很多 学生 跑步",
        pinyinPrompt = "Xuéxiào cāochǎng shàngyǒu hěnduō xuéshēng pǎobù",
        audioText = "学校操场上有很多学生跑步。",
        options = listOf(
            ExerciseOption(id = "u11_s1_p2_q8_o1", text = "sekolah", isCorrect = true),
            ExerciseOption(id = "u11_s1_p2_q8_o2", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q8_o3", text = "sekolah menengah", isCorrect = false),
            ExerciseOption(id = "u11_s1_p2_q8_o4", text = "universitas", isCorrect = false)
        ),
        correctAnswer = "sekolah"
    ),
    Exercise(
        id = "u11_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di lapangan sekolah ada banyak siswa berlari.",
        audioText = "学校操场上有很多学生跑步。",
        wordChips = listOf(
            WordChip(id = "u11_s1_p2_q9_c1", hanzi = "学校", pinyin = "Xuéxiào"),
            WordChip(id = "u11_s1_p2_q9_c2", hanzi = "操场", pinyin = "cāochǎng"),
            WordChip(id = "u11_s1_p2_q9_c3", hanzi = "上有", pinyin = "shàngyǒu"),
            WordChip(id = "u11_s1_p2_q9_c4", hanzi = "很多", pinyin = "hěnduō"),
            WordChip(id = "u11_s1_p2_q9_c5", hanzi = "学生", pinyin = "xuéshēng"),
            WordChip(id = "u11_s1_p2_q9_c6", hanzi = "跑步", pinyin = "pǎobù")
        ),
        correctOrder = listOf("学校", "操场", "上有", "很多", "学生", "跑步"),
        correctAnswer = "学校操场上有很多学生跑步"
    ),
    Exercise(
        id = "u11_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "SD ini sangat dekat dari rumah saya.",
        audioText = "这所小学离我家很近。",
        wordChips = listOf(
            WordChip(id = "u11_s1_p2_q10_c1", hanzi = "这所", pinyin = "Zhèsuǒ"),
            WordChip(id = "u11_s1_p2_q10_c2", hanzi = "小学", pinyin = "xiǎoxué"),
            WordChip(id = "u11_s1_p2_q10_c3", hanzi = "离", pinyin = "lí"),
            WordChip(id = "u11_s1_p2_q10_c4", hanzi = "我家", pinyin = "wǒjiā"),
            WordChip(id = "u11_s1_p2_q10_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u11_s1_p2_q10_c6", hanzi = "近", pinyin = "jìn")
        ),
        correctOrder = listOf("这所", "小学", "离", "我家", "很", "近"),
        correctAnswer = "这所小学离我家很近"
    )
)
