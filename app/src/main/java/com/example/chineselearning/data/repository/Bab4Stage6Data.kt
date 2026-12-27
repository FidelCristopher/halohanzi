package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 6: Setengah & Durasi Jam
 * Kosakata: 半 (bàn), 小时 (xiǎoshí)
 */

val bab4Stage6Part1Exercises = listOf(
    Exercise(
        id = "u4_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "半",
        pinyinPrompt = "bàn",
        audioText = "半",
        options = listOf(
            ExerciseOption(id = "u4_s6_p1_q1_o1", text = "setengah", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "setengah"
    ),
    Exercise(
        id = "u4_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "小时",
        pinyinPrompt = "xiǎoshí",
        audioText = "小时",
        options = listOf(
            ExerciseOption(id = "u4_s6_p1_q2_o1", text = "jam (durasi)", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "jam (durasi)"
    ),
    Exercise(
        id = "u4_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s6_p1_mp1", left = "半", leftPinyin = "bàn", right = "setengah"),
            MatchPair(id = "u4_s6_p1_mp2", left = "小时", leftPinyin = "xiǎoshí", right = "jam (durasi)"),
            MatchPair(id = "u4_s6_p1_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s6_p1_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "半",
        pinyinPrompt = "bàn",
        audioText = "半",
        targetWord = "半",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n")
    ),
    Exercise(
        id = "u4_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "小时",
        pinyinPrompt = "xiǎoshí",
        audioText = "小时",
        targetWord = "小时",
        correctAnswer = "xiaoshi",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "i")
    ),
    Exercise(
        id = "u4_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "七 点 半 起床",
        pinyinPrompt = "Qī diǎn bàn qǐchuáng",
        audioText = "七点半起床。",
        options = listOf(
            ExerciseOption(id = "u4_s6_p1_q6_o1", text = "Bangun tidur pukul setengah delapan.", isCorrect = true),
            ExerciseOption(id = "u4_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Bangun tidur pukul setengah delapan."
    ),
    Exercise(
        id = "u4_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "坐车 要 两 小时",
        pinyinPrompt = "Zuòchē yào liǎng xiǎoshí",
        audioText = "坐车要两小时。",
        options = listOf(
            ExerciseOption(id = "u4_s6_p1_q7_o1", text = "Naik mobil butuh dua jam.", isCorrect = true),
            ExerciseOption(id = "u4_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Naik mobil butuh dua jam."
    ),
    Exercise(
        id = "u4_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Bangun tidur pukul setengah delapan.\" (arti 半 = ________)",
        hanziPrompt = "七 点 半 起床",
        pinyinPrompt = "Qī diǎn bàn qǐchuáng",
        audioText = "七点半起床。",
        options = listOf(
            ExerciseOption(id = "u4_s6_p1_q8_o1", text = "setengah", isCorrect = true),
            ExerciseOption(id = "u4_s6_p1_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s6_p1_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "setengah"
    ),
    Exercise(
        id = "u4_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Bangun tidur pukul setengah delapan.",
        audioText = "七点半起床。",
        wordChips = listOf(
            WordChip(id = "u4_s6_p1_q9_c1", hanzi = "七", pinyin = "Qī"),
            WordChip(id = "u4_s6_p1_q9_c2", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u4_s6_p1_q9_c3", hanzi = "半", pinyin = "bàn"),
            WordChip(id = "u4_s6_p1_q9_c4", hanzi = "起床", pinyin = "qǐchuáng")
        ),
        correctOrder = listOf("七", "点", "半", "起床"),
        correctAnswer = "七点半起床"
    ),
    Exercise(
        id = "u4_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Naik mobil butuh dua jam.",
        audioText = "坐车要两小时。",
        wordChips = listOf(
            WordChip(id = "u4_s6_p1_q10_c1", hanzi = "坐车", pinyin = "Zuòchē"),
            WordChip(id = "u4_s6_p1_q10_c2", hanzi = "要", pinyin = "yào"),
            WordChip(id = "u4_s6_p1_q10_c3", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u4_s6_p1_q10_c4", hanzi = "小时", pinyin = "xiǎoshí")
        ),
        correctOrder = listOf("坐车", "要", "两", "小时"),
        correctAnswer = "坐车要两小时"
    )
)

val bab4Stage6Part2Exercises = listOf(
    Exercise(
        id = "u4_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "半",
        pinyinPrompt = "bàn",
        audioText = "半",
        options = listOf(
            ExerciseOption(id = "u4_s6_p2_q1_o1", text = "setengah", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "setengah"
    ),
    Exercise(
        id = "u4_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "小时",
        pinyinPrompt = "xiǎoshí",
        audioText = "小时",
        options = listOf(
            ExerciseOption(id = "u4_s6_p2_q2_o1", text = "jam (durasi)", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "jam (durasi)"
    ),
    Exercise(
        id = "u4_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s6_p2_mp1", left = "半", leftPinyin = "bàn", right = "setengah"),
            MatchPair(id = "u4_s6_p2_mp2", left = "小时", leftPinyin = "xiǎoshí", right = "jam (durasi)"),
            MatchPair(id = "u4_s6_p2_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s6_p2_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "半",
        pinyinPrompt = "bàn",
        audioText = "半",
        targetWord = "半",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n")
    ),
    Exercise(
        id = "u4_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "小时",
        pinyinPrompt = "xiǎoshí",
        audioText = "小时",
        targetWord = "小时",
        correctAnswer = "xiaoshi",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "i")
    ),
    Exercise(
        id = "u4_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我每天 晚上 学习 一 小时 中文",
        pinyinPrompt = "Wǒměitiān wǎnshang xuéxí yì xiǎoshí Zhōngwén",
        audioText = "我每天晚上学习一小时中文。",
        options = listOf(
            ExerciseOption(id = "u4_s6_p2_q6_o1", text = "Saya setiap malam belajar bahasa Mandarin satu jam.", isCorrect = true),
            ExerciseOption(id = "u4_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya setiap malam belajar bahasa Mandarin satu jam."
    ),
    Exercise(
        id = "u4_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "电影 八 点 半 准时 开始",
        pinyinPrompt = "Diànyǐng bā diǎn bàn zhǔnshí kāishǐ",
        audioText = "电影八点半准时开始。",
        options = listOf(
            ExerciseOption(id = "u4_s6_p2_q7_o1", text = "Filmnya mulai tepat pukul setengah sembilan.", isCorrect = true),
            ExerciseOption(id = "u4_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Filmnya mulai tepat pukul setengah sembilan."
    ),
    Exercise(
        id = "u4_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya setiap malam belajar bahasa Mandarin satu jam.\" (arti 半 = ________)",
        hanziPrompt = "我每天 晚上 学习 一 小时 中文",
        pinyinPrompt = "Wǒměitiān wǎnshang xuéxí yì xiǎoshí Zhōngwén",
        audioText = "我每天晚上学习一小时中文。",
        options = listOf(
            ExerciseOption(id = "u4_s6_p2_q8_o1", text = "setengah", isCorrect = true),
            ExerciseOption(id = "u4_s6_p2_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s6_p2_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "setengah"
    ),
    Exercise(
        id = "u4_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya setiap malam belajar bahasa Mandarin satu jam.",
        audioText = "我每天晚上学习一小时中文。",
        wordChips = listOf(
            WordChip(id = "u4_s6_p2_q9_c1", hanzi = "我每天", pinyin = "Wǒměitiān"),
            WordChip(id = "u4_s6_p2_q9_c2", hanzi = "晚上", pinyin = "wǎnshang"),
            WordChip(id = "u4_s6_p2_q9_c3", hanzi = "学习", pinyin = "xuéxí"),
            WordChip(id = "u4_s6_p2_q9_c4", hanzi = "一", pinyin = "yì"),
            WordChip(id = "u4_s6_p2_q9_c5", hanzi = "小时", pinyin = "xiǎoshí"),
            WordChip(id = "u4_s6_p2_q9_c6", hanzi = "中文", pinyin = "Zhōngwén")
        ),
        correctOrder = listOf("我每天", "晚上", "学习", "一", "小时", "中文"),
        correctAnswer = "我每天晚上学习一小时中文"
    ),
    Exercise(
        id = "u4_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Filmnya mulai tepat pukul setengah sembilan.",
        audioText = "电影八点半准时开始。",
        wordChips = listOf(
            WordChip(id = "u4_s6_p2_q10_c1", hanzi = "电影", pinyin = "Diànyǐng"),
            WordChip(id = "u4_s6_p2_q10_c2", hanzi = "八", pinyin = "bā"),
            WordChip(id = "u4_s6_p2_q10_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u4_s6_p2_q10_c4", hanzi = "半", pinyin = "bàn"),
            WordChip(id = "u4_s6_p2_q10_c5", hanzi = "准时", pinyin = "zhǔnshí"),
            WordChip(id = "u4_s6_p2_q10_c6", hanzi = "开始", pinyin = "kāishǐ")
        ),
        correctOrder = listOf("电影", "八", "点", "半", "准时", "开始"),
        correctAnswer = "电影八点半准时开始"
    )
)
