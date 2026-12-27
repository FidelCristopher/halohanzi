package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 5: Dia (Perempuan) & Tidak
 * Kosakata: 她 (tā), 不 (bù)
 */

val bab1Stage5Part1Exercises = listOf(
    Exercise(
        id = "u1_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "她",
        pinyinPrompt = "tā",
        audioText = "她",
        options = listOf(
            ExerciseOption(id = "u1_s5_p1_q1_o1", text = "dia (perempuan)", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u1_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dia (perempuan)"
    ),
    Exercise(
        id = "u1_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "不",
        pinyinPrompt = "bù",
        audioText = "不",
        options = listOf(
            ExerciseOption(id = "u1_s5_p1_q2_o1", text = "tidak / bukan", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u1_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidak / bukan"
    ),
    Exercise(
        id = "u1_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s5_p1_mp1", left = "她", leftPinyin = "tā", right = "dia (perempuan)"),
            MatchPair(id = "u1_s5_p1_mp2", left = "不", leftPinyin = "bù", right = "tidak / bukan"),
            MatchPair(id = "u1_s5_p1_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s5_p1_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "她",
        pinyinPrompt = "tā",
        audioText = "她",
        targetWord = "她",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a")
    ),
    Exercise(
        id = "u1_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "不",
        pinyinPrompt = "bù",
        audioText = "不",
        targetWord = "不",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u")
    ),
    Exercise(
        id = "u1_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她 是 我 姐姐",
        pinyinPrompt = "Tā shì wǒ jiějie",
        audioText = "她是我姐姐。",
        options = listOf(
            ExerciseOption(id = "u1_s5_p1_q6_o1", text = "Dia adalah kakak perempuan saya.", isCorrect = true),
            ExerciseOption(id = "u1_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia adalah kakak perempuan saya."
    ),
    Exercise(
        id = "u1_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 不 是 老师",
        pinyinPrompt = "Wǒ bú shì lǎoshī",
        audioText = "我不是老师。",
        options = listOf(
            ExerciseOption(id = "u1_s5_p1_q7_o1", text = "Saya bukan guru.", isCorrect = true),
            ExerciseOption(id = "u1_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya bukan guru."
    ),
    Exercise(
        id = "u1_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dia adalah kakak perempuan saya.\" (arti 她 = ________)",
        hanziPrompt = "她 是 我 姐姐",
        pinyinPrompt = "Tā shì wǒ jiějie",
        audioText = "她是我姐姐。",
        options = listOf(
            ExerciseOption(id = "u1_s5_p1_q8_o1", text = "dia (perempuan)", isCorrect = true),
            ExerciseOption(id = "u1_s5_p1_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s5_p1_q8_o4", text = "pelajar", isCorrect = false)
        ),
        correctAnswer = "dia (perempuan)"
    ),
    Exercise(
        id = "u1_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dia adalah kakak perempuan saya.",
        audioText = "她是我姐姐。",
        wordChips = listOf(
            WordChip(id = "u1_s5_p1_q9_c1", hanzi = "她", pinyin = "Tā"),
            WordChip(id = "u1_s5_p1_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s5_p1_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u1_s5_p1_q9_c4", hanzi = "姐姐", pinyin = "jiějie")
        ),
        correctOrder = listOf("她", "是", "我", "姐姐"),
        correctAnswer = "她是我姐姐"
    ),
    Exercise(
        id = "u1_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya bukan guru.",
        audioText = "我不是老师。",
        wordChips = listOf(
            WordChip(id = "u1_s5_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u1_s5_p1_q10_c2", hanzi = "不", pinyin = "bú"),
            WordChip(id = "u1_s5_p1_q10_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s5_p1_q10_c4", hanzi = "老师", pinyin = "lǎoshī")
        ),
        correctOrder = listOf("我", "不", "是", "老师"),
        correctAnswer = "我不是老师"
    )
)

val bab1Stage5Part2Exercises = listOf(
    Exercise(
        id = "u1_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "她",
        pinyinPrompt = "tā",
        audioText = "她",
        options = listOf(
            ExerciseOption(id = "u1_s5_p2_q1_o1", text = "dia (perempuan)", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u1_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dia (perempuan)"
    ),
    Exercise(
        id = "u1_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "不",
        pinyinPrompt = "bù",
        audioText = "不",
        options = listOf(
            ExerciseOption(id = "u1_s5_p2_q2_o1", text = "tidak / bukan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u1_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidak / bukan"
    ),
    Exercise(
        id = "u1_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s5_p2_mp1", left = "她", leftPinyin = "tā", right = "dia (perempuan)"),
            MatchPair(id = "u1_s5_p2_mp2", left = "不", leftPinyin = "bù", right = "tidak / bukan"),
            MatchPair(id = "u1_s5_p2_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s5_p2_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "她",
        pinyinPrompt = "tā",
        audioText = "她",
        targetWord = "她",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a")
    ),
    Exercise(
        id = "u1_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "不",
        pinyinPrompt = "bù",
        audioText = "不",
        targetWord = "不",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u")
    ),
    Exercise(
        id = "u1_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她不 是 学生 她 是 老师",
        pinyinPrompt = "Tābú shì xuéshēng tā shì lǎoshī",
        audioText = "她不是学生她是老师。",
        options = listOf(
            ExerciseOption(id = "u1_s5_p2_q6_o1", text = "Dia bukan siswa, dia adalah guru.", isCorrect = true),
            ExerciseOption(id = "u1_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia bukan siswa, dia adalah guru."
    ),
    Exercise(
        id = "u1_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她不 是 中国 人 是 印尼人",
        pinyinPrompt = "Tābú shì Zhōngguó rén shì Yìnnírén",
        audioText = "她不是中国人是印尼人。",
        options = listOf(
            ExerciseOption(id = "u1_s5_p2_q7_o1", text = "Dia bukan orang Tiongkok, melainkan orang Indonesia.", isCorrect = true),
            ExerciseOption(id = "u1_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia bukan orang Tiongkok, melainkan orang Indonesia."
    ),
    Exercise(
        id = "u1_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dia bukan siswa, dia adalah guru.\" (arti 她 = ________)",
        hanziPrompt = "她不 是 学生 她 是 老师",
        pinyinPrompt = "Tābú shì xuéshēng tā shì lǎoshī",
        audioText = "她不是学生她是老师。",
        options = listOf(
            ExerciseOption(id = "u1_s5_p2_q8_o1", text = "dia (perempuan)", isCorrect = true),
            ExerciseOption(id = "u1_s5_p2_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s5_p2_q8_o4", text = "pelajar", isCorrect = false)
        ),
        correctAnswer = "dia (perempuan)"
    ),
    Exercise(
        id = "u1_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dia bukan siswa, dia adalah guru.",
        audioText = "她不是学生她是老师。",
        wordChips = listOf(
            WordChip(id = "u1_s5_p2_q9_c1", hanzi = "她不", pinyin = "Tābú"),
            WordChip(id = "u1_s5_p2_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s5_p2_q9_c3", hanzi = "学生", pinyin = "xuéshēng"),
            WordChip(id = "u1_s5_p2_q9_c4", hanzi = "她", pinyin = "tā"),
            WordChip(id = "u1_s5_p2_q9_c5", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s5_p2_q9_c6", hanzi = "老师", pinyin = "lǎoshī")
        ),
        correctOrder = listOf("她不", "是", "学生", "她", "是", "老师"),
        correctAnswer = "她不是学生她是老师"
    ),
    Exercise(
        id = "u1_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Dia bukan orang Tiongkok, melainkan orang Indonesia.",
        audioText = "她不是中国人是印尼人。",
        wordChips = listOf(
            WordChip(id = "u1_s5_p2_q10_c1", hanzi = "她不", pinyin = "Tābú"),
            WordChip(id = "u1_s5_p2_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s5_p2_q10_c3", hanzi = "中国", pinyin = "Zhōngguó"),
            WordChip(id = "u1_s5_p2_q10_c4", hanzi = "人", pinyin = "rén"),
            WordChip(id = "u1_s5_p2_q10_c5", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s5_p2_q10_c6", hanzi = "印尼人", pinyin = "Yìnnírén")
        ),
        correctOrder = listOf("她不", "是", "中国", "人", "是", "印尼人"),
        correctAnswer = "她不是中国人是印尼人"
    )
)
