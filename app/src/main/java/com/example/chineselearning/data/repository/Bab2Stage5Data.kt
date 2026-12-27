package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 5: Itu & Siapa
 * Kosakata: 那 (nà), 谁 (shéi)
 */

val bab2Stage5Part1Exercises = listOf(
    Exercise(
        id = "u2_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "那",
        pinyinPrompt = "nà",
        audioText = "那",
        options = listOf(
            ExerciseOption(id = "u2_s5_p1_q1_o1", text = "itu", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u2_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "itu"
    ),
    Exercise(
        id = "u2_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "谁",
        pinyinPrompt = "shéi",
        audioText = "谁",
        options = listOf(
            ExerciseOption(id = "u2_s5_p1_q2_o1", text = "siapa", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "siapa"
    ),
    Exercise(
        id = "u2_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s5_p1_mp1", left = "那", leftPinyin = "nà", right = "itu"),
            MatchPair(id = "u2_s5_p1_mp2", left = "谁", leftPinyin = "shéi", right = "siapa"),
            MatchPair(id = "u2_s5_p1_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s5_p1_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "那",
        pinyinPrompt = "nà",
        audioText = "那",
        targetWord = "那",
        correctAnswer = "na",
        keyboardKeys = listOf("n", "a")
    ),
    Exercise(
        id = "u2_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "谁",
        pinyinPrompt = "shéi",
        audioText = "谁",
        targetWord = "谁",
        correctAnswer = "shei",
        keyboardKeys = listOf("s", "h", "e", "i")
    ),
    Exercise(
        id = "u2_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "那 是 我 老师",
        pinyinPrompt = "Nà shì wǒ lǎoshī",
        audioText = "那是我老师。",
        options = listOf(
            ExerciseOption(id = "u2_s5_p1_q6_o1", text = "Itu adalah guru saya.", isCorrect = true),
            ExerciseOption(id = "u2_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Itu adalah guru saya."
    ),
    Exercise(
        id = "u2_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "那 位 是 谁",
        pinyinPrompt = "Nà wèi shì shéi",
        audioText = "那位是谁。",
        options = listOf(
            ExerciseOption(id = "u2_s5_p1_q7_o1", text = "Siapakah orang itu?", isCorrect = true),
            ExerciseOption(id = "u2_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siapakah orang itu?"
    ),
    Exercise(
        id = "u2_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Itu adalah guru saya.\" (arti 那 = ________)",
        hanziPrompt = "那 是 我 老师",
        pinyinPrompt = "Nà shì wǒ lǎoshī",
        audioText = "那是我老师。",
        options = listOf(
            ExerciseOption(id = "u2_s5_p1_q8_o1", text = "itu", isCorrect = true),
            ExerciseOption(id = "u2_s5_p1_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s5_p1_q8_o4", text = "akhiran jamak", isCorrect = false)
        ),
        correctAnswer = "itu"
    ),
    Exercise(
        id = "u2_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Itu adalah guru saya.",
        audioText = "那是我老师。",
        wordChips = listOf(
            WordChip(id = "u2_s5_p1_q9_c1", hanzi = "那", pinyin = "Nà"),
            WordChip(id = "u2_s5_p1_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s5_p1_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u2_s5_p1_q9_c4", hanzi = "老师", pinyin = "lǎoshī")
        ),
        correctOrder = listOf("那", "是", "我", "老师"),
        correctAnswer = "那是我老师"
    ),
    Exercise(
        id = "u2_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Siapakah orang itu?",
        audioText = "那位是谁。",
        wordChips = listOf(
            WordChip(id = "u2_s5_p1_q10_c1", hanzi = "那", pinyin = "Nà"),
            WordChip(id = "u2_s5_p1_q10_c2", hanzi = "位", pinyin = "wèi"),
            WordChip(id = "u2_s5_p1_q10_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s5_p1_q10_c4", hanzi = "谁", pinyin = "shéi")
        ),
        correctOrder = listOf("那", "位", "是", "谁"),
        correctAnswer = "那位是谁"
    )
)

val bab2Stage5Part2Exercises = listOf(
    Exercise(
        id = "u2_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "那",
        pinyinPrompt = "nà",
        audioText = "那",
        options = listOf(
            ExerciseOption(id = "u2_s5_p2_q1_o1", text = "itu", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u2_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "itu"
    ),
    Exercise(
        id = "u2_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "谁",
        pinyinPrompt = "shéi",
        audioText = "谁",
        options = listOf(
            ExerciseOption(id = "u2_s5_p2_q2_o1", text = "siapa", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u2_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "siapa"
    ),
    Exercise(
        id = "u2_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s5_p2_mp1", left = "那", leftPinyin = "nà", right = "itu"),
            MatchPair(id = "u2_s5_p2_mp2", left = "谁", leftPinyin = "shéi", right = "siapa"),
            MatchPair(id = "u2_s5_p2_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s5_p2_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "那",
        pinyinPrompt = "nà",
        audioText = "那",
        targetWord = "那",
        correctAnswer = "na",
        keyboardKeys = listOf("n", "a")
    ),
    Exercise(
        id = "u2_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "谁",
        pinyinPrompt = "shéi",
        audioText = "谁",
        targetWord = "谁",
        correctAnswer = "shei",
        keyboardKeys = listOf("s", "h", "e", "i")
    ),
    Exercise(
        id = "u2_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "门口 站着 的那 个人 是 谁",
        pinyinPrompt = "Ménkǒu zhànzhe denà gèrén shì shéi",
        audioText = "门口站着的那个人是谁。",
        options = listOf(
            ExerciseOption(id = "u2_s5_p2_q6_o1", text = "Siapa orang yang berdiri di depan pintu itu?", isCorrect = true),
            ExerciseOption(id = "u2_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siapa orang yang berdiri di depan pintu itu?"
    ),
    Exercise(
        id = "u2_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "那本 汉语 书 是 谁 的",
        pinyinPrompt = "Nàběn Hànyǔ shū shì shéi de",
        audioText = "那本汉语书是谁的。",
        options = listOf(
            ExerciseOption(id = "u2_s5_p2_q7_o1", text = "Buku bahasa Mandarin itu milik siapa?", isCorrect = true),
            ExerciseOption(id = "u2_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Buku bahasa Mandarin itu milik siapa?"
    ),
    Exercise(
        id = "u2_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Siapa orang yang berdiri di depan pintu itu?\" (arti 那 = ________)",
        hanziPrompt = "门口 站着 的那 个人 是 谁",
        pinyinPrompt = "Ménkǒu zhànzhe denà gèrén shì shéi",
        audioText = "门口站着的那个人是谁。",
        options = listOf(
            ExerciseOption(id = "u2_s5_p2_q8_o1", text = "itu", isCorrect = true),
            ExerciseOption(id = "u2_s5_p2_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s5_p2_q8_o4", text = "akhiran jamak", isCorrect = false)
        ),
        correctAnswer = "itu"
    ),
    Exercise(
        id = "u2_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Siapa orang yang berdiri di depan pintu itu?",
        audioText = "门口站着的那个人是谁。",
        wordChips = listOf(
            WordChip(id = "u2_s5_p2_q9_c1", hanzi = "门口", pinyin = "Ménkǒu"),
            WordChip(id = "u2_s5_p2_q9_c2", hanzi = "站着", pinyin = "zhànzhe"),
            WordChip(id = "u2_s5_p2_q9_c3", hanzi = "的那", pinyin = "denà"),
            WordChip(id = "u2_s5_p2_q9_c4", hanzi = "个人", pinyin = "gèrén"),
            WordChip(id = "u2_s5_p2_q9_c5", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s5_p2_q9_c6", hanzi = "谁", pinyin = "shéi")
        ),
        correctOrder = listOf("门口", "站着", "的那", "个人", "是", "谁"),
        correctAnswer = "门口站着的那个人是谁"
    ),
    Exercise(
        id = "u2_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Buku bahasa Mandarin itu milik siapa?",
        audioText = "那本汉语书是谁的。",
        wordChips = listOf(
            WordChip(id = "u2_s5_p2_q10_c1", hanzi = "那本", pinyin = "Nàběn"),
            WordChip(id = "u2_s5_p2_q10_c2", hanzi = "汉语", pinyin = "Hànyǔ"),
            WordChip(id = "u2_s5_p2_q10_c3", hanzi = "书", pinyin = "shū"),
            WordChip(id = "u2_s5_p2_q10_c4", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s5_p2_q10_c5", hanzi = "谁", pinyin = "shéi"),
            WordChip(id = "u2_s5_p2_q10_c6", hanzi = "的", pinyin = "de")
        ),
        correctOrder = listOf("那本", "汉语", "书", "是", "谁", "的"),
        correctAnswer = "那本汉语书是谁的"
    )
)
