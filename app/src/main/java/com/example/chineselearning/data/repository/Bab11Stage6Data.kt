package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 6: Membaca & Belajar Membaca
 * Kosakata: 读 (dú), 读书 (dúshū)
 */

val bab11Stage6Part1Exercises = listOf(
    Exercise(
        id = "u11_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "读",
        pinyinPrompt = "dú",
        audioText = "读",
        options = listOf(
            ExerciseOption(id = "u11_s6_p1_q1_o1", text = "membaca nyaring", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "membaca nyaring"
    ),
    Exercise(
        id = "u11_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "读书",
        pinyinPrompt = "dúshū",
        audioText = "读书",
        options = listOf(
            ExerciseOption(id = "u11_s6_p1_q2_o1", text = "membaca buku / bersekolah", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "membaca buku / bersekolah"
    ),
    Exercise(
        id = "u11_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s6_p1_mp1", left = "读", leftPinyin = "dú", right = "membaca nyaring"),
            MatchPair(id = "u11_s6_p1_mp2", left = "读书", leftPinyin = "dúshū", right = "membaca buku / bersekolah"),
            MatchPair(id = "u11_s6_p1_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s6_p1_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "读",
        pinyinPrompt = "dú",
        audioText = "读",
        targetWord = "读",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u")
    ),
    Exercise(
        id = "u11_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "读书",
        pinyinPrompt = "dúshū",
        audioText = "读书",
        targetWord = "读书",
        correctAnswer = "dushu",
        keyboardKeys = listOf("d", "u", "s", "h", "u")
    ),
    Exercise(
        id = "u11_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 跟 我 一起 读",
        pinyinPrompt = "Qǐng gēn wǒ yìqǐ dú",
        audioText = "请跟我一起读。",
        options = listOf(
            ExerciseOption(id = "u11_s6_p1_q6_o1", text = "Silakan baca bersama saya.", isCorrect = true),
            ExerciseOption(id = "u11_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Silakan baca bersama saya."
    ),
    Exercise(
        id = "u11_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她 很 喜欢 读书",
        pinyinPrompt = "Tā hěn xǐhuan dúshū",
        audioText = "她很喜欢读书。",
        options = listOf(
            ExerciseOption(id = "u11_s6_p1_q7_o1", text = "Dia sangat suka membaca buku.", isCorrect = true),
            ExerciseOption(id = "u11_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia sangat suka membaca buku."
    ),
    Exercise(
        id = "u11_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Silakan baca bersama saya.\" (arti 读 = ________)",
        hanziPrompt = "请 跟 我 一起 读",
        pinyinPrompt = "Qǐng gēn wǒ yìqǐ dú",
        audioText = "请跟我一起读。",
        options = listOf(
            ExerciseOption(id = "u11_s6_p1_q8_o1", text = "membaca nyaring", isCorrect = true),
            ExerciseOption(id = "u11_s6_p1_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s6_p1_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "membaca nyaring"
    ),
    Exercise(
        id = "u11_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Silakan baca bersama saya.",
        audioText = "请跟我一起读。",
        wordChips = listOf(
            WordChip(id = "u11_s6_p1_q9_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u11_s6_p1_q9_c2", hanzi = "跟", pinyin = "gēn"),
            WordChip(id = "u11_s6_p1_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u11_s6_p1_q9_c4", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u11_s6_p1_q9_c5", hanzi = "读", pinyin = "dú")
        ),
        correctOrder = listOf("请", "跟", "我", "一起", "读"),
        correctAnswer = "请跟我一起读"
    ),
    Exercise(
        id = "u11_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Dia sangat suka membaca buku.",
        audioText = "她很喜欢读书。",
        wordChips = listOf(
            WordChip(id = "u11_s6_p1_q10_c1", hanzi = "她", pinyin = "Tā"),
            WordChip(id = "u11_s6_p1_q10_c2", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u11_s6_p1_q10_c3", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u11_s6_p1_q10_c4", hanzi = "读书", pinyin = "dúshū")
        ),
        correctOrder = listOf("她", "很", "喜欢", "读书"),
        correctAnswer = "她很喜欢读书"
    )
)

val bab11Stage6Part2Exercises = listOf(
    Exercise(
        id = "u11_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "读",
        pinyinPrompt = "dú",
        audioText = "读",
        options = listOf(
            ExerciseOption(id = "u11_s6_p2_q1_o1", text = "membaca nyaring", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "membaca nyaring"
    ),
    Exercise(
        id = "u11_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "读书",
        pinyinPrompt = "dúshū",
        audioText = "读书",
        options = listOf(
            ExerciseOption(id = "u11_s6_p2_q2_o1", text = "membaca buku / bersekolah", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "membaca buku / bersekolah"
    ),
    Exercise(
        id = "u11_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s6_p2_mp1", left = "读", leftPinyin = "dú", right = "membaca nyaring"),
            MatchPair(id = "u11_s6_p2_mp2", left = "读书", leftPinyin = "dúshū", right = "membaca buku / bersekolah"),
            MatchPair(id = "u11_s6_p2_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s6_p2_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "读",
        pinyinPrompt = "dú",
        audioText = "读",
        targetWord = "读",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u")
    ),
    Exercise(
        id = "u11_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "读书",
        pinyinPrompt = "dúshū",
        audioText = "读书",
        targetWord = "读书",
        correctAnswer = "dushu",
        keyboardKeys = listOf("d", "u", "s", "h", "u")
    ),
    Exercise(
        id = "u11_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这个 生词 请你 再 读 一遍",
        pinyinPrompt = "Zhège shēngcí qǐngnǐ zài dú yíbiàn",
        audioText = "这个生词请你再读一遍。",
        options = listOf(
            ExerciseOption(id = "u11_s6_p2_q6_o1", text = "Kosakata baru ini tolong kamu baca sekali lagi.", isCorrect = true),
            ExerciseOption(id = "u11_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kosakata baru ini tolong kamu baca sekali lagi."
    ),
    Exercise(
        id = "u11_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 哥哥 以前 在 上海 读书",
        pinyinPrompt = "Wǒ gēge yǐqián zài Shànghǎi dúshū",
        audioText = "我哥哥以前在上海读书。",
        options = listOf(
            ExerciseOption(id = "u11_s6_p2_q7_o1", text = "Kakak saya dulu pernah kuliah di Shanghai.", isCorrect = true),
            ExerciseOption(id = "u11_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakak saya dulu pernah kuliah di Shanghai."
    ),
    Exercise(
        id = "u11_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kosakata baru ini tolong kamu baca sekali lagi.\" (arti 读 = ________)",
        hanziPrompt = "这个 生词 请你 再 读 一遍",
        pinyinPrompt = "Zhège shēngcí qǐngnǐ zài dú yíbiàn",
        audioText = "这个生词请你再读一遍。",
        options = listOf(
            ExerciseOption(id = "u11_s6_p2_q8_o1", text = "membaca nyaring", isCorrect = true),
            ExerciseOption(id = "u11_s6_p2_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s6_p2_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "membaca nyaring"
    ),
    Exercise(
        id = "u11_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kosakata baru ini tolong kamu baca sekali lagi.",
        audioText = "这个生词请你再读一遍。",
        wordChips = listOf(
            WordChip(id = "u11_s6_p2_q9_c1", hanzi = "这个", pinyin = "Zhège"),
            WordChip(id = "u11_s6_p2_q9_c2", hanzi = "生词", pinyin = "shēngcí"),
            WordChip(id = "u11_s6_p2_q9_c3", hanzi = "请你", pinyin = "qǐngnǐ"),
            WordChip(id = "u11_s6_p2_q9_c4", hanzi = "再", pinyin = "zài"),
            WordChip(id = "u11_s6_p2_q9_c5", hanzi = "读", pinyin = "dú"),
            WordChip(id = "u11_s6_p2_q9_c6", hanzi = "一遍", pinyin = "yíbiàn")
        ),
        correctOrder = listOf("这个", "生词", "请你", "再", "读", "一遍"),
        correctAnswer = "这个生词请你再读一遍"
    ),
    Exercise(
        id = "u11_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kakak saya dulu pernah kuliah di Shanghai.",
        audioText = "我哥哥以前在上海读书。",
        wordChips = listOf(
            WordChip(id = "u11_s6_p2_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u11_s6_p2_q10_c2", hanzi = "哥哥", pinyin = "gēge"),
            WordChip(id = "u11_s6_p2_q10_c3", hanzi = "以前", pinyin = "yǐqián"),
            WordChip(id = "u11_s6_p2_q10_c4", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u11_s6_p2_q10_c5", hanzi = "上海", pinyin = "Shànghǎi"),
            WordChip(id = "u11_s6_p2_q10_c6", hanzi = "读书", pinyin = "dúshū")
        ),
        correctOrder = listOf("我", "哥哥", "以前", "在", "上海", "读书"),
        correctAnswer = "我哥哥以前在上海读书"
    )
)
