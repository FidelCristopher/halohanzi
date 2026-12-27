package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 5: Sekarang, Jam & Menit
 * Kosakata: 现在 (xiànzài), 点 (diǎn), 分 (fēn)
 */

val bab4Stage5Part1Exercises = listOf(
    Exercise(
        id = "u4_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "现在",
        pinyinPrompt = "xiànzài",
        audioText = "现在",
        options = listOf(
            ExerciseOption(id = "u4_s5_p1_q1_o1", text = "sekarang", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sekarang"
    ),
    Exercise(
        id = "u4_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "点",
        pinyinPrompt = "diǎn",
        audioText = "点",
        options = listOf(
            ExerciseOption(id = "u4_s5_p1_q2_o1", text = "jam / pukul", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "jam / pukul"
    ),
    Exercise(
        id = "u4_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s5_p1_mp1", left = "现在", leftPinyin = "xiànzài", right = "sekarang"),
            MatchPair(id = "u4_s5_p1_mp2", left = "点", leftPinyin = "diǎn", right = "jam / pukul"),
            MatchPair(id = "u4_s5_p1_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s5_p1_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "现在",
        pinyinPrompt = "xiànzài",
        audioText = "现在",
        targetWord = "现在",
        correctAnswer = "xianzai",
        keyboardKeys = listOf("x", "i", "a", "n", "z", "a", "i")
    ),
    Exercise(
        id = "u4_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "点",
        pinyinPrompt = "diǎn",
        audioText = "点",
        targetWord = "点",
        correctAnswer = "dian",
        keyboardKeys = listOf("d", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "现在 几 点 了",
        pinyinPrompt = "Xiànzài jǐ diǎn le",
        audioText = "现在几点了。",
        options = listOf(
            ExerciseOption(id = "u4_s5_p1_q6_o1", text = "Sekarang pukul berapa?", isCorrect = true),
            ExerciseOption(id = "u4_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sekarang pukul berapa?"
    ),
    Exercise(
        id = "u4_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "现在 八 点 十 分",
        pinyinPrompt = "Xiànzài bā diǎn shí fēn",
        audioText = "现在八点十分。",
        options = listOf(
            ExerciseOption(id = "u4_s5_p1_q7_o1", text = "Sekarang pukul delapan lewat sepuluh.", isCorrect = true),
            ExerciseOption(id = "u4_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sekarang pukul delapan lewat sepuluh."
    ),
    Exercise(
        id = "u4_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sekarang pukul berapa?\" (arti 现在 = ________)",
        hanziPrompt = "现在 几 点 了",
        pinyinPrompt = "Xiànzài jǐ diǎn le",
        audioText = "现在几点了。",
        options = listOf(
            ExerciseOption(id = "u4_s5_p1_q8_o1", text = "sekarang", isCorrect = true),
            ExerciseOption(id = "u4_s5_p1_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s5_p1_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "sekarang"
    ),
    Exercise(
        id = "u4_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sekarang pukul berapa?",
        audioText = "现在几点了。",
        wordChips = listOf(
            WordChip(id = "u4_s5_p1_q9_c1", hanzi = "现在", pinyin = "Xiànzài"),
            WordChip(id = "u4_s5_p1_q9_c2", hanzi = "几", pinyin = "jǐ"),
            WordChip(id = "u4_s5_p1_q9_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u4_s5_p1_q9_c4", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("现在", "几", "点", "了"),
        correctAnswer = "现在几点了"
    ),
    Exercise(
        id = "u4_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sekarang pukul delapan lewat sepuluh.",
        audioText = "现在八点十分。",
        wordChips = listOf(
            WordChip(id = "u4_s5_p1_q10_c1", hanzi = "现在", pinyin = "Xiànzài"),
            WordChip(id = "u4_s5_p1_q10_c2", hanzi = "八", pinyin = "bā"),
            WordChip(id = "u4_s5_p1_q10_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u4_s5_p1_q10_c4", hanzi = "十", pinyin = "shí"),
            WordChip(id = "u4_s5_p1_q10_c5", hanzi = "分", pinyin = "fēn")
        ),
        correctOrder = listOf("现在", "八", "点", "十", "分"),
        correctAnswer = "现在八点十分"
    )
)

val bab4Stage5Part2Exercises = listOf(
    Exercise(
        id = "u4_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "点",
        pinyinPrompt = "diǎn",
        audioText = "点",
        options = listOf(
            ExerciseOption(id = "u4_s5_p2_q1_o1", text = "jam / pukul", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "jam / pukul"
    ),
    Exercise(
        id = "u4_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "分",
        pinyinPrompt = "fēn",
        audioText = "分",
        options = listOf(
            ExerciseOption(id = "u4_s5_p2_q2_o1", text = "menit", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menit"
    ),
    Exercise(
        id = "u4_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s5_p2_mp1", left = "点", leftPinyin = "diǎn", right = "jam / pukul"),
            MatchPair(id = "u4_s5_p2_mp2", left = "分", leftPinyin = "fēn", right = "menit"),
            MatchPair(id = "u4_s5_p2_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s5_p2_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "点",
        pinyinPrompt = "diǎn",
        audioText = "点",
        targetWord = "点",
        correctAnswer = "dian",
        keyboardKeys = listOf("d", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "分",
        pinyinPrompt = "fēn",
        audioText = "分",
        targetWord = "分",
        correctAnswer = "fen",
        keyboardKeys = listOf("f", "e", "n")
    ),
    Exercise(
        id = "u4_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "现在 九点 了 我们 出发 吧",
        pinyinPrompt = "Xiànzài jiǔdiǎn le wǒmen chūfā ba",
        audioText = "现在九点了我们出发吧。",
        options = listOf(
            ExerciseOption(id = "u4_s5_p2_q6_o1", text = "Sekarang sudah pukul sembilan, yuk kita berangkat.", isCorrect = true),
            ExerciseOption(id = "u4_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sekarang sudah pukul sembilan, yuk kita berangkat."
    ),
    Exercise(
        id = "u4_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "火车 十 点 二十 分 开车",
        pinyinPrompt = "Huǒchē shí diǎn èrshí fēn kāichē",
        audioText = "火车十点二十分开车。",
        options = listOf(
            ExerciseOption(id = "u4_s5_p2_q7_o1", text = "Kereta api berangkat pukul sepuluh lewat dua puluh.", isCorrect = true),
            ExerciseOption(id = "u4_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kereta api berangkat pukul sepuluh lewat dua puluh."
    ),
    Exercise(
        id = "u4_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sekarang sudah pukul sembilan, yuk kita berangkat.\" (arti 点 = ________)",
        hanziPrompt = "现在 九点 了 我们 出发 吧",
        pinyinPrompt = "Xiànzài jiǔdiǎn le wǒmen chūfā ba",
        audioText = "现在九点了我们出发吧。",
        options = listOf(
            ExerciseOption(id = "u4_s5_p2_q8_o1", text = "jam", isCorrect = true),
            ExerciseOption(id = "u4_s5_p2_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s5_p2_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "jam"
    ),
    Exercise(
        id = "u4_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sekarang sudah pukul sembilan, yuk kita berangkat.",
        audioText = "现在九点了我们出发吧。",
        wordChips = listOf(
            WordChip(id = "u4_s5_p2_q9_c1", hanzi = "现在", pinyin = "Xiànzài"),
            WordChip(id = "u4_s5_p2_q9_c2", hanzi = "九点", pinyin = "jiǔdiǎn"),
            WordChip(id = "u4_s5_p2_q9_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u4_s5_p2_q9_c4", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u4_s5_p2_q9_c5", hanzi = "出发", pinyin = "chūfā"),
            WordChip(id = "u4_s5_p2_q9_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("现在", "九点", "了", "我们", "出发", "吧"),
        correctAnswer = "现在九点了我们出发吧"
    ),
    Exercise(
        id = "u4_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kereta api berangkat pukul sepuluh lewat dua puluh.",
        audioText = "火车十点二十分开车。",
        wordChips = listOf(
            WordChip(id = "u4_s5_p2_q10_c1", hanzi = "火车", pinyin = "Huǒchē"),
            WordChip(id = "u4_s5_p2_q10_c2", hanzi = "十", pinyin = "shí"),
            WordChip(id = "u4_s5_p2_q10_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u4_s5_p2_q10_c4", hanzi = "二十", pinyin = "èrshí"),
            WordChip(id = "u4_s5_p2_q10_c5", hanzi = "分", pinyin = "fēn"),
            WordChip(id = "u4_s5_p2_q10_c6", hanzi = "开车", pinyin = "kāichē")
        ),
        correctOrder = listOf("火车", "十", "点", "二十", "分", "开车"),
        correctAnswer = "火车十点二十分开车"
    )
)
