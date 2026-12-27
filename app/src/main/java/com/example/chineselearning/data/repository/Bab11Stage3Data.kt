package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 3: Belajar & Pelajaran
 * Kosakata: 学习 (xuéxí), 课 (kè)
 */

val bab11Stage3Part1Exercises = listOf(
    Exercise(
        id = "u11_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "学习",
        pinyinPrompt = "xuéxí",
        audioText = "学习",
        options = listOf(
            ExerciseOption(id = "u11_s3_p1_q1_o1", text = "belajar", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "belajar"
    ),
    Exercise(
        id = "u11_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "课",
        pinyinPrompt = "kè",
        audioText = "课",
        options = listOf(
            ExerciseOption(id = "u11_s3_p1_q2_o1", text = "pelajaran / kelas", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pelajaran / kelas"
    ),
    Exercise(
        id = "u11_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s3_p1_mp1", left = "学习", leftPinyin = "xuéxí", right = "belajar"),
            MatchPair(id = "u11_s3_p1_mp2", left = "课", leftPinyin = "kè", right = "pelajaran / kelas"),
            MatchPair(id = "u11_s3_p1_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s3_p1_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "学习",
        pinyinPrompt = "xuéxí",
        audioText = "学习",
        targetWord = "学习",
        correctAnswer = "xuexi",
        keyboardKeys = listOf("x", "u", "e", "x", "i")
    ),
    Exercise(
        id = "u11_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "课",
        pinyinPrompt = "kè",
        audioText = "课",
        targetWord = "课",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e")
    ),
    Exercise(
        id = "u11_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 每天 学习 中文",
        pinyinPrompt = "Wǒ měitiān xuéxí Zhōngwén",
        audioText = "我每天学习中文。",
        options = listOf(
            ExerciseOption(id = "u11_s3_p1_q6_o1", text = "Saya setiap hari belajar bahasa Mandarin.", isCorrect = true),
            ExerciseOption(id = "u11_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya setiap hari belajar bahasa Mandarin."
    ),
    Exercise(
        id = "u11_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "上午 有 两 节 课",
        pinyinPrompt = "Shàngwǔ yǒu liǎng jié kè",
        audioText = "上午有两节课。",
        options = listOf(
            ExerciseOption(id = "u11_s3_p1_q7_o1", text = "Pagi ini ada dua jam pelajaran.", isCorrect = true),
            ExerciseOption(id = "u11_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Pagi ini ada dua jam pelajaran."
    ),
    Exercise(
        id = "u11_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya setiap hari belajar bahasa Mandarin.\" (arti 学习 = ________)",
        hanziPrompt = "我 每天 学习 中文",
        pinyinPrompt = "Wǒ měitiān xuéxí Zhōngwén",
        audioText = "我每天学习中文。",
        options = listOf(
            ExerciseOption(id = "u11_s3_p1_q8_o1", text = "belajar", isCorrect = true),
            ExerciseOption(id = "u11_s3_p1_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s3_p1_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "belajar"
    ),
    Exercise(
        id = "u11_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya setiap hari belajar bahasa Mandarin.",
        audioText = "我每天学习中文。",
        wordChips = listOf(
            WordChip(id = "u11_s3_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u11_s3_p1_q9_c2", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u11_s3_p1_q9_c3", hanzi = "学习", pinyin = "xuéxí"),
            WordChip(id = "u11_s3_p1_q9_c4", hanzi = "中文", pinyin = "Zhōngwén")
        ),
        correctOrder = listOf("我", "每天", "学习", "中文"),
        correctAnswer = "我每天学习中文"
    ),
    Exercise(
        id = "u11_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Pagi ini ada dua jam pelajaran.",
        audioText = "上午有两节课。",
        wordChips = listOf(
            WordChip(id = "u11_s3_p1_q10_c1", hanzi = "上午", pinyin = "Shàngwǔ"),
            WordChip(id = "u11_s3_p1_q10_c2", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u11_s3_p1_q10_c3", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u11_s3_p1_q10_c4", hanzi = "节", pinyin = "jié"),
            WordChip(id = "u11_s3_p1_q10_c5", hanzi = "课", pinyin = "kè")
        ),
        correctOrder = listOf("上午", "有", "两", "节", "课"),
        correctAnswer = "上午有两节课"
    )
)

val bab11Stage3Part2Exercises = listOf(
    Exercise(
        id = "u11_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "学习",
        pinyinPrompt = "xuéxí",
        audioText = "学习",
        options = listOf(
            ExerciseOption(id = "u11_s3_p2_q1_o1", text = "belajar", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "belajar"
    ),
    Exercise(
        id = "u11_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "课",
        pinyinPrompt = "kè",
        audioText = "课",
        options = listOf(
            ExerciseOption(id = "u11_s3_p2_q2_o1", text = "pelajaran / kelas", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pelajaran / kelas"
    ),
    Exercise(
        id = "u11_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s3_p2_mp1", left = "学习", leftPinyin = "xuéxí", right = "belajar"),
            MatchPair(id = "u11_s3_p2_mp2", left = "课", leftPinyin = "kè", right = "pelajaran / kelas"),
            MatchPair(id = "u11_s3_p2_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s3_p2_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "学习",
        pinyinPrompt = "xuéxí",
        audioText = "学习",
        targetWord = "学习",
        correctAnswer = "xuexi",
        keyboardKeys = listOf("x", "u", "e", "x", "i")
    ),
    Exercise(
        id = "u11_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "课",
        pinyinPrompt = "kè",
        audioText = "课",
        targetWord = "课",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e")
    ),
    Exercise(
        id = "u11_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "大家 一起 学习 进步 会更 快",
        pinyinPrompt = "Dàjiā yìqǐ xuéxí jìnbù huìgèng kuài",
        audioText = "大家一起学习进步会更快。",
        options = listOf(
            ExerciseOption(id = "u11_s3_p2_q6_o1", text = "Belajar bersama-sama kemajuannya akan lebih cepat.", isCorrect = true),
            ExerciseOption(id = "u11_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Belajar bersama-sama kemajuannya akan lebih cepat."
    ),
    Exercise(
        id = "u11_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 节 汉语 课 非常 有意思",
        pinyinPrompt = "Zhè jié Hànyǔ kè fēicháng yǒuyìsi",
        audioText = "这节汉语课非常有意思。",
        options = listOf(
            ExerciseOption(id = "u11_s3_p2_q7_o1", text = "Kelas bahasa Mandarin ini sangat menarik.", isCorrect = true),
            ExerciseOption(id = "u11_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kelas bahasa Mandarin ini sangat menarik."
    ),
    Exercise(
        id = "u11_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Belajar bersama-sama kemajuannya akan lebih cepat.\" (arti 学习 = ________)",
        hanziPrompt = "大家 一起 学习 进步 会更 快",
        pinyinPrompt = "Dàjiā yìqǐ xuéxí jìnbù huìgèng kuài",
        audioText = "大家一起学习进步会更快。",
        options = listOf(
            ExerciseOption(id = "u11_s3_p2_q8_o1", text = "belajar", isCorrect = true),
            ExerciseOption(id = "u11_s3_p2_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s3_p2_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "belajar"
    ),
    Exercise(
        id = "u11_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Belajar bersama-sama kemajuannya akan lebih cepat.",
        audioText = "大家一起学习进步会更快。",
        wordChips = listOf(
            WordChip(id = "u11_s3_p2_q9_c1", hanzi = "大家", pinyin = "Dàjiā"),
            WordChip(id = "u11_s3_p2_q9_c2", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u11_s3_p2_q9_c3", hanzi = "学习", pinyin = "xuéxí"),
            WordChip(id = "u11_s3_p2_q9_c4", hanzi = "进步", pinyin = "jìnbù"),
            WordChip(id = "u11_s3_p2_q9_c5", hanzi = "会更", pinyin = "huìgèng"),
            WordChip(id = "u11_s3_p2_q9_c6", hanzi = "快", pinyin = "kuài")
        ),
        correctOrder = listOf("大家", "一起", "学习", "进步", "会更", "快"),
        correctAnswer = "大家一起学习进步会更快"
    ),
    Exercise(
        id = "u11_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kelas bahasa Mandarin ini sangat menarik.",
        audioText = "这节汉语课非常有意思。",
        wordChips = listOf(
            WordChip(id = "u11_s3_p2_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u11_s3_p2_q10_c2", hanzi = "节", pinyin = "jié"),
            WordChip(id = "u11_s3_p2_q10_c3", hanzi = "汉语", pinyin = "Hànyǔ"),
            WordChip(id = "u11_s3_p2_q10_c4", hanzi = "课", pinyin = "kè"),
            WordChip(id = "u11_s3_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u11_s3_p2_q10_c6", hanzi = "有意思", pinyin = "yǒuyìsi")
        ),
        correctOrder = listOf("这", "节", "汉语", "课", "非常", "有意思"),
        correctAnswer = "这节汉语课非常有意思"
    )
)
