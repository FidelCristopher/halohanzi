package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 1: Sapaan & Asal Negara
 * Kosakata: 你好 (nǐ hǎo), 印度尼西亚 (Yìndùníxīyà)
 */

val bab1Stage1Part1Exercises = listOf(
    Exercise(
        id = "u1_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "你好",
        pinyinPrompt = "nǐ hǎo",
        audioText = "你好",
        options = listOf(
            ExerciseOption(id = "u1_s1_p1_q1_o1", text = "halo", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u1_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "halo"
    ),
    Exercise(
        id = "u1_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "印度尼西亚",
        pinyinPrompt = "Yìndùníxīyà",
        audioText = "印度尼西亚",
        options = listOf(
            ExerciseOption(id = "u1_s1_p1_q2_o1", text = "Indonesia", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u1_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Indonesia"
    ),
    Exercise(
        id = "u1_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s1_p1_mp1", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s1_p1_mp2", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia"),
            MatchPair(id = "u1_s1_p1_mp3", left = "学生", leftPinyin = "xuéshēng", right = "pelajar / siswa"),
            MatchPair(id = "u1_s1_p1_mp4", left = "老师", leftPinyin = "lǎoshī", right = "guru")
        )
    ),
    Exercise(
        id = "u1_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "你好",
        pinyinPrompt = "nǐ hǎo",
        audioText = "你好",
        targetWord = "你好",
        correctAnswer = "nihao",
        keyboardKeys = listOf("n", "i", "h", "a", "o")
    ),
    Exercise(
        id = "u1_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "印度尼西亚",
        pinyinPrompt = "Yìndùníxīyà",
        audioText = "印度尼西亚",
        targetWord = "印度尼西亚",
        correctAnswer = "yindunixiya",
        keyboardKeys = listOf("y", "i", "n", "d", "u", "n", "i", "x", "i", "y", "a")
    ),
    Exercise(
        id = "u1_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你好 我 是 琳达",
        pinyinPrompt = "Nǐhǎo wǒ shì Líndá",
        audioText = "你好我是琳达。",
        options = listOf(
            ExerciseOption(id = "u1_s1_p1_q6_o1", text = "Halo, saya Linda.", isCorrect = true),
            ExerciseOption(id = "u1_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Halo, saya Linda."
    ),
    Exercise(
        id = "u1_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 来自 印度尼西亚",
        pinyinPrompt = "Wǒ láizì Yìndùníxīyà",
        audioText = "我来自印度尼西亚。",
        options = listOf(
            ExerciseOption(id = "u1_s1_p1_q7_o1", text = "Saya berasal dari Indonesia.", isCorrect = true),
            ExerciseOption(id = "u1_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya berasal dari Indonesia."
    ),
    Exercise(
        id = "u1_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Halo, saya Linda.\" (arti 你好 = ________)",
        hanziPrompt = "你好 我 是 琳达",
        pinyinPrompt = "Nǐhǎo wǒ shì Líndá",
        audioText = "你好我是琳达。",
        options = listOf(
            ExerciseOption(id = "u1_s1_p1_q8_o1", text = "halo", isCorrect = true),
            ExerciseOption(id = "u1_s1_p1_q8_o2", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q8_o3", text = "pelajar", isCorrect = false),
            ExerciseOption(id = "u1_s1_p1_q8_o4", text = "guru", isCorrect = false)
        ),
        correctAnswer = "halo"
    ),
    Exercise(
        id = "u1_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Halo, saya Linda.",
        audioText = "你好我是琳达。",
        wordChips = listOf(
            WordChip(id = "u1_s1_p1_q9_c1", hanzi = "你好", pinyin = "Nǐhǎo"),
            WordChip(id = "u1_s1_p1_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u1_s1_p1_q9_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s1_p1_q9_c4", hanzi = "琳达", pinyin = "Líndá")
        ),
        correctOrder = listOf("你好", "我", "是", "琳达"),
        correctAnswer = "你好我是琳达"
    ),
    Exercise(
        id = "u1_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya berasal dari Indonesia.",
        audioText = "我来自印度尼西亚。",
        wordChips = listOf(
            WordChip(id = "u1_s1_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u1_s1_p1_q10_c2", hanzi = "来自", pinyin = "láizì"),
            WordChip(id = "u1_s1_p1_q10_c3", hanzi = "印度尼西亚", pinyin = "Yìndùníxīyà")
        ),
        correctOrder = listOf("我", "来自", "印度尼西亚"),
        correctAnswer = "我来自印度尼西亚"
    )
)

val bab1Stage1Part2Exercises = listOf(
    Exercise(
        id = "u1_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "你好",
        pinyinPrompt = "nǐ hǎo",
        audioText = "你好",
        options = listOf(
            ExerciseOption(id = "u1_s1_p2_q1_o1", text = "halo", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u1_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "halo"
    ),
    Exercise(
        id = "u1_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "印度尼西亚",
        pinyinPrompt = "Yìndùníxīyà",
        audioText = "印度尼西亚",
        options = listOf(
            ExerciseOption(id = "u1_s1_p2_q2_o1", text = "Indonesia", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u1_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Indonesia"
    ),
    Exercise(
        id = "u1_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s1_p2_mp1", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s1_p2_mp2", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia"),
            MatchPair(id = "u1_s1_p2_mp3", left = "学生", leftPinyin = "xuéshēng", right = "pelajar / siswa"),
            MatchPair(id = "u1_s1_p2_mp4", left = "老师", leftPinyin = "lǎoshī", right = "guru")
        )
    ),
    Exercise(
        id = "u1_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "你好",
        pinyinPrompt = "nǐ hǎo",
        audioText = "你好",
        targetWord = "你好",
        correctAnswer = "nihao",
        keyboardKeys = listOf("n", "i", "h", "a", "o")
    ),
    Exercise(
        id = "u1_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "印度尼西亚",
        pinyinPrompt = "Yìndùníxīyà",
        audioText = "印度尼西亚",
        targetWord = "印度尼西亚",
        correctAnswer = "yindunixiya",
        keyboardKeys = listOf("y", "i", "n", "d", "u", "n", "i", "x", "i", "y", "a")
    ),
    Exercise(
        id = "u1_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你好 我 是 印度尼西亚 人",
        pinyinPrompt = "Nǐhǎo wǒ shì Yìndùníxīyà rén",
        audioText = "你好我是印度尼西亚人。",
        options = listOf(
            ExerciseOption(id = "u1_s1_p2_q6_o1", text = "Halo, saya orang Indonesia.", isCorrect = true),
            ExerciseOption(id = "u1_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Halo, saya orang Indonesia."
    ),
    Exercise(
        id = "u1_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你好 欢迎 你 来 印度尼西亚",
        pinyinPrompt = "Nǐhǎo huānyíng nǐ lái Yìndùníxīyà",
        audioText = "你好欢迎你来印度尼西亚。",
        options = listOf(
            ExerciseOption(id = "u1_s1_p2_q7_o1", text = "Halo, selamat datang di Indonesia.", isCorrect = true),
            ExerciseOption(id = "u1_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Halo, selamat datang di Indonesia."
    ),
    Exercise(
        id = "u1_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Halo, saya orang Indonesia.\" (arti 你好 = ________)",
        hanziPrompt = "你好 我 是 印度尼西亚 人",
        pinyinPrompt = "Nǐhǎo wǒ shì Yìndùníxīyà rén",
        audioText = "你好我是印度尼西亚人。",
        options = listOf(
            ExerciseOption(id = "u1_s1_p2_q8_o1", text = "halo", isCorrect = true),
            ExerciseOption(id = "u1_s1_p2_q8_o2", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q8_o3", text = "pelajar", isCorrect = false),
            ExerciseOption(id = "u1_s1_p2_q8_o4", text = "guru", isCorrect = false)
        ),
        correctAnswer = "halo"
    ),
    Exercise(
        id = "u1_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Halo, saya orang Indonesia.",
        audioText = "你好我是印度尼西亚人。",
        wordChips = listOf(
            WordChip(id = "u1_s1_p2_q9_c1", hanzi = "你好", pinyin = "Nǐhǎo"),
            WordChip(id = "u1_s1_p2_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u1_s1_p2_q9_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s1_p2_q9_c4", hanzi = "印度尼西亚", pinyin = "Yìndùníxīyà"),
            WordChip(id = "u1_s1_p2_q9_c5", hanzi = "人", pinyin = "rén")
        ),
        correctOrder = listOf("你好", "我", "是", "印度尼西亚", "人"),
        correctAnswer = "你好我是印度尼西亚人"
    ),
    Exercise(
        id = "u1_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Halo, selamat datang di Indonesia.",
        audioText = "你好欢迎你来印度尼西亚。",
        wordChips = listOf(
            WordChip(id = "u1_s1_p2_q10_c1", hanzi = "你好", pinyin = "Nǐhǎo"),
            WordChip(id = "u1_s1_p2_q10_c2", hanzi = "欢迎", pinyin = "huānyíng"),
            WordChip(id = "u1_s1_p2_q10_c3", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u1_s1_p2_q10_c4", hanzi = "来", pinyin = "lái"),
            WordChip(id = "u1_s1_p2_q10_c5", hanzi = "印度尼西亚", pinyin = "Yìndùníxīyà")
        ),
        correctOrder = listOf("你好", "欢迎", "你", "来", "印度尼西亚"),
        correctAnswer = "你好欢迎你来印度尼西亚"
    )
)
