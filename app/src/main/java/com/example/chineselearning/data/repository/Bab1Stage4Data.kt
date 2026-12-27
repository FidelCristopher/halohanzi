package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 4: Dia & Kata Tanya
 * Kosakata: 他 (tā), 吗 (ma)
 */

val bab1Stage4Part1Exercises = listOf(
    Exercise(
        id = "u1_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "他",
        pinyinPrompt = "tā",
        audioText = "他",
        options = listOf(
            ExerciseOption(id = "u1_s4_p1_q1_o1", text = "dia (laki-laki)", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u1_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dia (laki-laki)"
    ),
    Exercise(
        id = "u1_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "吗",
        pinyinPrompt = "ma",
        audioText = "吗",
        options = listOf(
            ExerciseOption(id = "u1_s4_p1_q2_o1", text = "apakah (partikel tanya)", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u1_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "apakah (partikel tanya)"
    ),
    Exercise(
        id = "u1_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s4_p1_mp1", left = "他", leftPinyin = "tā", right = "dia (laki-laki)"),
            MatchPair(id = "u1_s4_p1_mp2", left = "吗", leftPinyin = "ma", right = "apakah (partikel tanya)"),
            MatchPair(id = "u1_s4_p1_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s4_p1_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "他",
        pinyinPrompt = "tā",
        audioText = "他",
        targetWord = "他",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a")
    ),
    Exercise(
        id = "u1_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "吗",
        pinyinPrompt = "ma",
        audioText = "吗",
        targetWord = "吗",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a")
    ),
    Exercise(
        id = "u1_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 是 我 哥哥",
        pinyinPrompt = "Tā shì wǒ gēge",
        audioText = "他是我哥哥。",
        options = listOf(
            ExerciseOption(id = "u1_s4_p1_q6_o1", text = "Dia adalah kakak laki-laki saya.", isCorrect = true),
            ExerciseOption(id = "u1_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia adalah kakak laki-laki saya."
    ),
    Exercise(
        id = "u1_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 是 老师 吗",
        pinyinPrompt = "Nǐ shì lǎoshī ma",
        audioText = "你是老师吗。",
        options = listOf(
            ExerciseOption(id = "u1_s4_p1_q7_o1", text = "Apakah kamu seorang guru?", isCorrect = true),
            ExerciseOption(id = "u1_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apakah kamu seorang guru?"
    ),
    Exercise(
        id = "u1_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dia adalah kakak laki-laki saya.\" (arti 他 = ________)",
        hanziPrompt = "他 是 我 哥哥",
        pinyinPrompt = "Tā shì wǒ gēge",
        audioText = "他是我哥哥。",
        options = listOf(
            ExerciseOption(id = "u1_s4_p1_q8_o1", text = "dia (laki-laki)", isCorrect = true),
            ExerciseOption(id = "u1_s4_p1_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s4_p1_q8_o4", text = "pelajar", isCorrect = false)
        ),
        correctAnswer = "dia (laki-laki)"
    ),
    Exercise(
        id = "u1_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dia adalah kakak laki-laki saya.",
        audioText = "他是我哥哥。",
        wordChips = listOf(
            WordChip(id = "u1_s4_p1_q9_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u1_s4_p1_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s4_p1_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u1_s4_p1_q9_c4", hanzi = "哥哥", pinyin = "gēge")
        ),
        correctOrder = listOf("他", "是", "我", "哥哥"),
        correctAnswer = "他是我哥哥"
    ),
    Exercise(
        id = "u1_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Apakah kamu seorang guru?",
        audioText = "你是老师吗。",
        wordChips = listOf(
            WordChip(id = "u1_s4_p1_q10_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u1_s4_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s4_p1_q10_c3", hanzi = "老师", pinyin = "lǎoshī"),
            WordChip(id = "u1_s4_p1_q10_c4", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("你", "是", "老师", "吗"),
        correctAnswer = "你是老师吗"
    )
)

val bab1Stage4Part2Exercises = listOf(
    Exercise(
        id = "u1_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "他",
        pinyinPrompt = "tā",
        audioText = "他",
        options = listOf(
            ExerciseOption(id = "u1_s4_p2_q1_o1", text = "dia (laki-laki)", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u1_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dia (laki-laki)"
    ),
    Exercise(
        id = "u1_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "吗",
        pinyinPrompt = "ma",
        audioText = "吗",
        options = listOf(
            ExerciseOption(id = "u1_s4_p2_q2_o1", text = "apakah (partikel tanya)", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u1_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "apakah (partikel tanya)"
    ),
    Exercise(
        id = "u1_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s4_p2_mp1", left = "他", leftPinyin = "tā", right = "dia (laki-laki)"),
            MatchPair(id = "u1_s4_p2_mp2", left = "吗", leftPinyin = "ma", right = "apakah (partikel tanya)"),
            MatchPair(id = "u1_s4_p2_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s4_p2_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "他",
        pinyinPrompt = "tā",
        audioText = "他",
        targetWord = "他",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a")
    ),
    Exercise(
        id = "u1_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "吗",
        pinyinPrompt = "ma",
        audioText = "吗",
        targetWord = "吗",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a")
    ),
    Exercise(
        id = "u1_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他是 你 的 汉语 老师 吗",
        pinyinPrompt = "Tāshì nǐ de Hànyǔ lǎoshī ma",
        audioText = "他是你的汉语老师吗。",
        options = listOf(
            ExerciseOption(id = "u1_s4_p2_q6_o1", text = "Apakah dia guru bahasa Mandarinmu?", isCorrect = true),
            ExerciseOption(id = "u1_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apakah dia guru bahasa Mandarinmu?"
    ),
    Exercise(
        id = "u1_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 也 是 中国 学生 吗",
        pinyinPrompt = "Tā yě shì Zhōngguó xuéshēng ma",
        audioText = "他也是中国学生吗。",
        options = listOf(
            ExerciseOption(id = "u1_s4_p2_q7_o1", text = "Apakah dia juga siswa dari Tiongkok?", isCorrect = true),
            ExerciseOption(id = "u1_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apakah dia juga siswa dari Tiongkok?"
    ),
    Exercise(
        id = "u1_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Apakah dia guru bahasa Mandarinmu?\" (arti 他 = ________)",
        hanziPrompt = "他是 你 的 汉语 老师 吗",
        pinyinPrompt = "Tāshì nǐ de Hànyǔ lǎoshī ma",
        audioText = "他是你的汉语老师吗。",
        options = listOf(
            ExerciseOption(id = "u1_s4_p2_q8_o1", text = "dia (laki-laki)", isCorrect = true),
            ExerciseOption(id = "u1_s4_p2_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s4_p2_q8_o4", text = "pelajar", isCorrect = false)
        ),
        correctAnswer = "dia (laki-laki)"
    ),
    Exercise(
        id = "u1_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Apakah dia guru bahasa Mandarinmu?",
        audioText = "他是你的汉语老师吗。",
        wordChips = listOf(
            WordChip(id = "u1_s4_p2_q9_c1", hanzi = "他是", pinyin = "Tāshì"),
            WordChip(id = "u1_s4_p2_q9_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u1_s4_p2_q9_c3", hanzi = "的", pinyin = "de"),
            WordChip(id = "u1_s4_p2_q9_c4", hanzi = "汉语", pinyin = "Hànyǔ"),
            WordChip(id = "u1_s4_p2_q9_c5", hanzi = "老师", pinyin = "lǎoshī"),
            WordChip(id = "u1_s4_p2_q9_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("他是", "你", "的", "汉语", "老师", "吗"),
        correctAnswer = "他是你的汉语老师吗"
    ),
    Exercise(
        id = "u1_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Apakah dia juga siswa dari Tiongkok?",
        audioText = "他也是中国学生吗。",
        wordChips = listOf(
            WordChip(id = "u1_s4_p2_q10_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u1_s4_p2_q10_c2", hanzi = "也", pinyin = "yě"),
            WordChip(id = "u1_s4_p2_q10_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s4_p2_q10_c4", hanzi = "中国", pinyin = "Zhōngguó"),
            WordChip(id = "u1_s4_p2_q10_c5", hanzi = "学生", pinyin = "xuéshēng"),
            WordChip(id = "u1_s4_p2_q10_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("他", "也", "是", "中国", "学生", "吗"),
        correctAnswer = "他也是中国学生吗"
    )
)
