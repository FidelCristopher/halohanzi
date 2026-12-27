package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 3: Kamu & Tiongkok
 * Kosakata: 你 (nǐ), 中国 (Zhōngguó)
 */

val bab1Stage3Part1Exercises = listOf(
    Exercise(
        id = "u1_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "你",
        pinyinPrompt = "nǐ",
        audioText = "你",
        options = listOf(
            ExerciseOption(id = "u1_s3_p1_q1_o1", text = "kamu", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u1_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kamu"
    ),
    Exercise(
        id = "u1_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "中国",
        pinyinPrompt = "Zhōngguó",
        audioText = "中国",
        options = listOf(
            ExerciseOption(id = "u1_s3_p1_q2_o1", text = "Tiongkok", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u1_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Tiongkok"
    ),
    Exercise(
        id = "u1_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s3_p1_mp1", left = "你", leftPinyin = "nǐ", right = "kamu"),
            MatchPair(id = "u1_s3_p1_mp2", left = "中国", leftPinyin = "Zhōngguó", right = "Tiongkok"),
            MatchPair(id = "u1_s3_p1_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s3_p1_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "你",
        pinyinPrompt = "nǐ",
        audioText = "你",
        targetWord = "你",
        correctAnswer = "ni",
        keyboardKeys = listOf("n", "i")
    ),
    Exercise(
        id = "u1_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "中国",
        pinyinPrompt = "Zhōngguó",
        audioText = "中国",
        targetWord = "中国",
        correctAnswer = "zhongguo",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "g", "u", "o")
    ),
    Exercise(
        id = "u1_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 是 哪国 人",
        pinyinPrompt = "Nǐ shì nǎguó rén",
        audioText = "你是哪国人。",
        options = listOf(
            ExerciseOption(id = "u1_s3_p1_q6_o1", text = "Kamu orang negara mana?", isCorrect = true),
            ExerciseOption(id = "u1_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu orang negara mana?"
    ),
    Exercise(
        id = "u1_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 很 喜欢 中国",
        pinyinPrompt = "Wǒ hěn xǐhuan Zhōngguó",
        audioText = "我很喜欢中国。",
        options = listOf(
            ExerciseOption(id = "u1_s3_p1_q7_o1", text = "Saya sangat suka Tiongkok.", isCorrect = true),
            ExerciseOption(id = "u1_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sangat suka Tiongkok."
    ),
    Exercise(
        id = "u1_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kamu orang negara mana?\" (arti 你 = ________)",
        hanziPrompt = "你 是 哪国 人",
        pinyinPrompt = "Nǐ shì nǎguó rén",
        audioText = "你是哪国人。",
        options = listOf(
            ExerciseOption(id = "u1_s3_p1_q8_o1", text = "kamu", isCorrect = true),
            ExerciseOption(id = "u1_s3_p1_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s3_p1_q8_o4", text = "pelajar", isCorrect = false)
        ),
        correctAnswer = "kamu"
    ),
    Exercise(
        id = "u1_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kamu orang negara mana?",
        audioText = "你是哪国人。",
        wordChips = listOf(
            WordChip(id = "u1_s3_p1_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u1_s3_p1_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s3_p1_q9_c3", hanzi = "哪国", pinyin = "nǎguó"),
            WordChip(id = "u1_s3_p1_q9_c4", hanzi = "人", pinyin = "rén")
        ),
        correctOrder = listOf("你", "是", "哪国", "人"),
        correctAnswer = "你是哪国人"
    ),
    Exercise(
        id = "u1_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya sangat suka Tiongkok.",
        audioText = "我很喜欢中国。",
        wordChips = listOf(
            WordChip(id = "u1_s3_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u1_s3_p1_q10_c2", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u1_s3_p1_q10_c3", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u1_s3_p1_q10_c4", hanzi = "中国", pinyin = "Zhōngguó")
        ),
        correctOrder = listOf("我", "很", "喜欢", "中国"),
        correctAnswer = "我很喜欢中国"
    )
)

val bab1Stage3Part2Exercises = listOf(
    Exercise(
        id = "u1_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "你",
        pinyinPrompt = "nǐ",
        audioText = "你",
        options = listOf(
            ExerciseOption(id = "u1_s3_p2_q1_o1", text = "kamu", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u1_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kamu"
    ),
    Exercise(
        id = "u1_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "中国",
        pinyinPrompt = "Zhōngguó",
        audioText = "中国",
        options = listOf(
            ExerciseOption(id = "u1_s3_p2_q2_o1", text = "Tiongkok", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u1_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Tiongkok"
    ),
    Exercise(
        id = "u1_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s3_p2_mp1", left = "你", leftPinyin = "nǐ", right = "kamu"),
            MatchPair(id = "u1_s3_p2_mp2", left = "中国", leftPinyin = "Zhōngguó", right = "Tiongkok"),
            MatchPair(id = "u1_s3_p2_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s3_p2_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "你",
        pinyinPrompt = "nǐ",
        audioText = "你",
        targetWord = "你",
        correctAnswer = "ni",
        keyboardKeys = listOf("n", "i")
    ),
    Exercise(
        id = "u1_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "中国",
        pinyinPrompt = "Zhōngguó",
        audioText = "中国",
        targetWord = "中国",
        correctAnswer = "zhongguo",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "g", "u", "o")
    ),
    Exercise(
        id = "u1_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 是 中国 大学 学生 吗",
        pinyinPrompt = "Nǐ shì Zhōngguó dàxué xuéshēng ma",
        audioText = "你是中国大学学生吗。",
        options = listOf(
            ExerciseOption(id = "u1_s3_p2_q6_o1", text = "Apakah kamu mahasiswa di Tiongkok?", isCorrect = true),
            ExerciseOption(id = "u1_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apakah kamu mahasiswa di Tiongkok?"
    ),
    Exercise(
        id = "u1_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 想 去 中国 学 中文",
        pinyinPrompt = "Wǒ xiǎng qù Zhōngguó xué Zhōngwén",
        audioText = "我想去中国学中文。",
        options = listOf(
            ExerciseOption(id = "u1_s3_p2_q7_o1", text = "Saya ingin pergi ke Tiongkok belajar bahasa Mandarin.", isCorrect = true),
            ExerciseOption(id = "u1_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya ingin pergi ke Tiongkok belajar bahasa Mandarin."
    ),
    Exercise(
        id = "u1_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Apakah kamu mahasiswa di Tiongkok?\" (arti 你 = ________)",
        hanziPrompt = "你 是 中国 大学 学生 吗",
        pinyinPrompt = "Nǐ shì Zhōngguó dàxué xuéshēng ma",
        audioText = "你是中国大学学生吗。",
        options = listOf(
            ExerciseOption(id = "u1_s3_p2_q8_o1", text = "kamu", isCorrect = true),
            ExerciseOption(id = "u1_s3_p2_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s3_p2_q8_o4", text = "pelajar", isCorrect = false)
        ),
        correctAnswer = "kamu"
    ),
    Exercise(
        id = "u1_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Apakah kamu mahasiswa di Tiongkok?",
        audioText = "你是中国大学学生吗。",
        wordChips = listOf(
            WordChip(id = "u1_s3_p2_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u1_s3_p2_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s3_p2_q9_c3", hanzi = "中国", pinyin = "Zhōngguó"),
            WordChip(id = "u1_s3_p2_q9_c4", hanzi = "大学", pinyin = "dàxué"),
            WordChip(id = "u1_s3_p2_q9_c5", hanzi = "学生", pinyin = "xuéshēng"),
            WordChip(id = "u1_s3_p2_q9_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("你", "是", "中国", "大学", "学生", "吗"),
        correctAnswer = "你是中国大学学生吗"
    ),
    Exercise(
        id = "u1_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya ingin pergi ke Tiongkok belajar bahasa Mandarin.",
        audioText = "我想去中国学中文。",
        wordChips = listOf(
            WordChip(id = "u1_s3_p2_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u1_s3_p2_q10_c2", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u1_s3_p2_q10_c3", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u1_s3_p2_q10_c4", hanzi = "中国", pinyin = "Zhōngguó"),
            WordChip(id = "u1_s3_p2_q10_c5", hanzi = "学", pinyin = "xué"),
            WordChip(id = "u1_s3_p2_q10_c6", hanzi = "中文", pinyin = "Zhōngwén")
        ),
        correctOrder = listOf("我", "想", "去", "中国", "学", "中文"),
        correctAnswer = "我想去中国学中文"
    )
)
