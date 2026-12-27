package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 2: Pelajar & Guru
 * Kosakata: 学生 (xuéshēng), 老师 (lǎoshī)
 */

val bab1Stage2Part1Exercises = listOf(
    Exercise(
        id = "u1_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "学生",
        pinyinPrompt = "xuéshēng",
        audioText = "学生",
        options = listOf(
            ExerciseOption(id = "u1_s2_p1_q1_o1", text = "pelajar / siswa", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u1_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pelajar / siswa"
    ),
    Exercise(
        id = "u1_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "老师",
        pinyinPrompt = "lǎoshī",
        audioText = "老师",
        options = listOf(
            ExerciseOption(id = "u1_s2_p1_q2_o1", text = "guru", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u1_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "guru"
    ),
    Exercise(
        id = "u1_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s2_p1_mp1", left = "学生", leftPinyin = "xuéshēng", right = "pelajar / siswa"),
            MatchPair(id = "u1_s2_p1_mp2", left = "老师", leftPinyin = "lǎoshī", right = "guru"),
            MatchPair(id = "u1_s2_p1_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s2_p1_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "学生",
        pinyinPrompt = "xuéshēng",
        audioText = "学生",
        targetWord = "学生",
        correctAnswer = "xuesheng",
        keyboardKeys = listOf("x", "u", "e", "s", "h", "e", "n", "g")
    ),
    Exercise(
        id = "u1_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "老师",
        pinyinPrompt = "lǎoshī",
        audioText = "老师",
        targetWord = "老师",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i")
    ),
    Exercise(
        id = "u1_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 是 大学 学生",
        pinyinPrompt = "Wǒ shì dàxué xuéshēng",
        audioText = "我是大学学生。",
        options = listOf(
            ExerciseOption(id = "u1_s2_p1_q6_o1", text = "Saya adalah mahasiswa.", isCorrect = true),
            ExerciseOption(id = "u1_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya adalah mahasiswa."
    ),
    Exercise(
        id = "u1_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "王 老师 早上 好",
        pinyinPrompt = "Wáng lǎoshī zǎoshang hǎo",
        audioText = "王老师早上好。",
        options = listOf(
            ExerciseOption(id = "u1_s2_p1_q7_o1", text = "Selamat pagi, Guru Wang.", isCorrect = true),
            ExerciseOption(id = "u1_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Selamat pagi, Guru Wang."
    ),
    Exercise(
        id = "u1_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya adalah mahasiswa.\" (arti 学生 = ________)",
        hanziPrompt = "我 是 大学 学生",
        pinyinPrompt = "Wǒ shì dàxué xuéshēng",
        audioText = "我是大学学生。",
        options = listOf(
            ExerciseOption(id = "u1_s2_p1_q8_o1", text = "pelajar", isCorrect = true),
            ExerciseOption(id = "u1_s2_p1_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s2_p1_q8_o4", text = "guru", isCorrect = false)
        ),
        correctAnswer = "pelajar"
    ),
    Exercise(
        id = "u1_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya adalah mahasiswa.",
        audioText = "我是大学学生。",
        wordChips = listOf(
            WordChip(id = "u1_s2_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u1_s2_p1_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s2_p1_q9_c3", hanzi = "大学", pinyin = "dàxué"),
            WordChip(id = "u1_s2_p1_q9_c4", hanzi = "学生", pinyin = "xuéshēng")
        ),
        correctOrder = listOf("我", "是", "大学", "学生"),
        correctAnswer = "我是大学学生"
    ),
    Exercise(
        id = "u1_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Selamat pagi, Guru Wang.",
        audioText = "王老师早上好。",
        wordChips = listOf(
            WordChip(id = "u1_s2_p1_q10_c1", hanzi = "王", pinyin = "Wáng"),
            WordChip(id = "u1_s2_p1_q10_c2", hanzi = "老师", pinyin = "lǎoshī"),
            WordChip(id = "u1_s2_p1_q10_c3", hanzi = "早上", pinyin = "zǎoshang"),
            WordChip(id = "u1_s2_p1_q10_c4", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("王", "老师", "早上", "好"),
        correctAnswer = "王老师早上好"
    )
)

val bab1Stage2Part2Exercises = listOf(
    Exercise(
        id = "u1_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "学生",
        pinyinPrompt = "xuéshēng",
        audioText = "学生",
        options = listOf(
            ExerciseOption(id = "u1_s2_p2_q1_o1", text = "pelajar / siswa", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u1_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pelajar / siswa"
    ),
    Exercise(
        id = "u1_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "老师",
        pinyinPrompt = "lǎoshī",
        audioText = "老师",
        options = listOf(
            ExerciseOption(id = "u1_s2_p2_q2_o1", text = "guru", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u1_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "guru"
    ),
    Exercise(
        id = "u1_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s2_p2_mp1", left = "学生", leftPinyin = "xuéshēng", right = "pelajar / siswa"),
            MatchPair(id = "u1_s2_p2_mp2", left = "老师", leftPinyin = "lǎoshī", right = "guru"),
            MatchPair(id = "u1_s2_p2_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s2_p2_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "学生",
        pinyinPrompt = "xuéshēng",
        audioText = "学生",
        targetWord = "学生",
        correctAnswer = "xuesheng",
        keyboardKeys = listOf("x", "u", "e", "s", "h", "e", "n", "g")
    ),
    Exercise(
        id = "u1_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "老师",
        pinyinPrompt = "lǎoshī",
        audioText = "老师",
        targetWord = "老师",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i")
    ),
    Exercise(
        id = "u1_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "老师 好 我 是 新 学生",
        pinyinPrompt = "Lǎoshī hǎo wǒ shì xīn xuéshēng",
        audioText = "老师好我是新学生。",
        options = listOf(
            ExerciseOption(id = "u1_s2_p2_q6_o1", text = "Halo Guru, saya siswa baru.", isCorrect = true),
            ExerciseOption(id = "u1_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Halo Guru, saya siswa baru."
    ),
    Exercise(
        id = "u1_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "王 老师 是我 的 汉语 老师",
        pinyinPrompt = "Wáng lǎoshī shìwǒ de Hànyǔ lǎoshī",
        audioText = "王老师是我的汉语老师。",
        options = listOf(
            ExerciseOption(id = "u1_s2_p2_q7_o1", text = "Guru Wang adalah guru bahasa Mandarin saya.", isCorrect = true),
            ExerciseOption(id = "u1_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Guru Wang adalah guru bahasa Mandarin saya."
    ),
    Exercise(
        id = "u1_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Halo Guru, saya siswa baru.\" (arti 学生 = ________)",
        hanziPrompt = "老师 好 我 是 新 学生",
        pinyinPrompt = "Lǎoshī hǎo wǒ shì xīn xuéshēng",
        audioText = "老师好我是新学生。",
        options = listOf(
            ExerciseOption(id = "u1_s2_p2_q8_o1", text = "pelajar", isCorrect = true),
            ExerciseOption(id = "u1_s2_p2_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s2_p2_q8_o4", text = "guru", isCorrect = false)
        ),
        correctAnswer = "pelajar"
    ),
    Exercise(
        id = "u1_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Halo Guru, saya siswa baru.",
        audioText = "老师好我是新学生。",
        wordChips = listOf(
            WordChip(id = "u1_s2_p2_q9_c1", hanzi = "老师", pinyin = "Lǎoshī"),
            WordChip(id = "u1_s2_p2_q9_c2", hanzi = "好", pinyin = "hǎo"),
            WordChip(id = "u1_s2_p2_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u1_s2_p2_q9_c4", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s2_p2_q9_c5", hanzi = "新", pinyin = "xīn"),
            WordChip(id = "u1_s2_p2_q9_c6", hanzi = "学生", pinyin = "xuéshēng")
        ),
        correctOrder = listOf("老师", "好", "我", "是", "新", "学生"),
        correctAnswer = "老师好我是新学生"
    ),
    Exercise(
        id = "u1_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Guru Wang adalah guru bahasa Mandarin saya.",
        audioText = "王老师是我的汉语老师。",
        wordChips = listOf(
            WordChip(id = "u1_s2_p2_q10_c1", hanzi = "王", pinyin = "Wáng"),
            WordChip(id = "u1_s2_p2_q10_c2", hanzi = "老师", pinyin = "lǎoshī"),
            WordChip(id = "u1_s2_p2_q10_c3", hanzi = "是我", pinyin = "shìwǒ"),
            WordChip(id = "u1_s2_p2_q10_c4", hanzi = "的", pinyin = "de"),
            WordChip(id = "u1_s2_p2_q10_c5", hanzi = "汉语", pinyin = "Hànyǔ"),
            WordChip(id = "u1_s2_p2_q10_c6", hanzi = "老师", pinyin = "lǎoshī")
        ),
        correctOrder = listOf("王", "老师", "是我", "的", "汉语", "老师"),
        correctAnswer = "王老师是我的汉语老师"
    )
)
