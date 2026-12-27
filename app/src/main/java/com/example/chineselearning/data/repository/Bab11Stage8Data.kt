package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 8: Bahasa Mandarin
 * Kosakata: 汉语 (Hànyǔ), 中文 (Zhōngwén)
 */

val bab11Stage8Part1Exercises = listOf(
    Exercise(
        id = "u11_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "汉语",
        pinyinPrompt = "Hànyǔ",
        audioText = "汉语",
        options = listOf(
            ExerciseOption(id = "u11_s8_p1_q1_o1", text = "bahasa Mandarin (lisan)", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bahasa Mandarin (lisan)"
    ),
    Exercise(
        id = "u11_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "中文",
        pinyinPrompt = "Zhōngwén",
        audioText = "中文",
        options = listOf(
            ExerciseOption(id = "u11_s8_p1_q2_o1", text = "bahasa Mandarin (umum)", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bahasa Mandarin (umum)"
    ),
    Exercise(
        id = "u11_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s8_p1_mp1", left = "汉语", leftPinyin = "Hànyǔ", right = "bahasa Mandarin (lisan)"),
            MatchPair(id = "u11_s8_p1_mp2", left = "中文", leftPinyin = "Zhōngwén", right = "bahasa Mandarin (umum)"),
            MatchPair(id = "u11_s8_p1_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s8_p1_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "汉语",
        pinyinPrompt = "Hànyǔ",
        audioText = "汉语",
        targetWord = "汉语",
        correctAnswer = "hanyu",
        keyboardKeys = listOf("h", "a", "n", "y", "u")
    ),
    Exercise(
        id = "u11_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "中文",
        pinyinPrompt = "Zhōngwén",
        audioText = "中文",
        targetWord = "中文",
        correctAnswer = "zhongwen",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "e", "n")
    ),
    Exercise(
        id = "u11_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 正在 学 汉语",
        pinyinPrompt = "Wǒ zhèngzài xué Hànyǔ",
        audioText = "我正在学汉语。",
        options = listOf(
            ExerciseOption(id = "u11_s8_p1_q6_o1", text = "Saya sedang belajar bahasa Mandarin.", isCorrect = true),
            ExerciseOption(id = "u11_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sedang belajar bahasa Mandarin."
    ),
    Exercise(
        id = "u11_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 的 中文 真 好",
        pinyinPrompt = "Nǐ de Zhōngwén zhēn hǎo",
        audioText = "你的中文真好。",
        options = listOf(
            ExerciseOption(id = "u11_s8_p1_q7_o1", text = "Bahasa Mandarinmu bagus sekali.", isCorrect = true),
            ExerciseOption(id = "u11_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Bahasa Mandarinmu bagus sekali."
    ),
    Exercise(
        id = "u11_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya sedang belajar bahasa Mandarin.\" (arti 汉语 = ________)",
        hanziPrompt = "我 正在 学 汉语",
        pinyinPrompt = "Wǒ zhèngzài xué Hànyǔ",
        audioText = "我正在学汉语。",
        options = listOf(
            ExerciseOption(id = "u11_s8_p1_q8_o1", text = "bahasa Mandarin (lisan)", isCorrect = true),
            ExerciseOption(id = "u11_s8_p1_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s8_p1_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "bahasa Mandarin (lisan)"
    ),
    Exercise(
        id = "u11_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya sedang belajar bahasa Mandarin.",
        audioText = "我正在学汉语。",
        wordChips = listOf(
            WordChip(id = "u11_s8_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u11_s8_p1_q9_c2", hanzi = "正在", pinyin = "zhèngzài"),
            WordChip(id = "u11_s8_p1_q9_c3", hanzi = "学", pinyin = "xué"),
            WordChip(id = "u11_s8_p1_q9_c4", hanzi = "汉语", pinyin = "Hànyǔ")
        ),
        correctOrder = listOf("我", "正在", "学", "汉语"),
        correctAnswer = "我正在学汉语"
    ),
    Exercise(
        id = "u11_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Bahasa Mandarinmu bagus sekali.",
        audioText = "你的中文真好。",
        wordChips = listOf(
            WordChip(id = "u11_s8_p1_q10_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u11_s8_p1_q10_c2", hanzi = "的", pinyin = "de"),
            WordChip(id = "u11_s8_p1_q10_c3", hanzi = "中文", pinyin = "Zhōngwén"),
            WordChip(id = "u11_s8_p1_q10_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u11_s8_p1_q10_c5", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("你", "的", "中文", "真", "好"),
        correctAnswer = "你的中文真好"
    )
)

val bab11Stage8Part2Exercises = listOf(
    Exercise(
        id = "u11_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "汉语",
        pinyinPrompt = "Hànyǔ",
        audioText = "汉语",
        options = listOf(
            ExerciseOption(id = "u11_s8_p2_q1_o1", text = "bahasa Mandarin (lisan)", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bahasa Mandarin (lisan)"
    ),
    Exercise(
        id = "u11_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "中文",
        pinyinPrompt = "Zhōngwén",
        audioText = "中文",
        options = listOf(
            ExerciseOption(id = "u11_s8_p2_q2_o1", text = "bahasa Mandarin (umum)", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bahasa Mandarin (umum)"
    ),
    Exercise(
        id = "u11_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s8_p2_mp1", left = "汉语", leftPinyin = "Hànyǔ", right = "bahasa Mandarin (lisan)"),
            MatchPair(id = "u11_s8_p2_mp2", left = "中文", leftPinyin = "Zhōngwén", right = "bahasa Mandarin (umum)"),
            MatchPair(id = "u11_s8_p2_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s8_p2_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "汉语",
        pinyinPrompt = "Hànyǔ",
        audioText = "汉语",
        targetWord = "汉语",
        correctAnswer = "hanyu",
        keyboardKeys = listOf("h", "a", "n", "y", "u")
    ),
    Exercise(
        id = "u11_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "中文",
        pinyinPrompt = "Zhōngwén",
        audioText = "中文",
        targetWord = "中文",
        correctAnswer = "zhongwen",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "e", "n")
    ),
    Exercise(
        id = "u11_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "学汉语 让我 认识了 很多 新 朋友",
        pinyinPrompt = "XuéHànyǔ ràngwǒ rènshile hěnduō xīn péngyou",
        audioText = "学汉语让我认识了很多新朋友。",
        options = listOf(
            ExerciseOption(id = "u11_s8_p2_q6_o1", text = "Belajar bahasa Mandarin membuat saya mengenal banyak teman baru.", isCorrect = true),
            ExerciseOption(id = "u11_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Belajar bahasa Mandarin membuat saya mengenal banyak teman baru."
    ),
    Exercise(
        id = "u11_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我会说 一点儿 中文 还在 努力 学",
        pinyinPrompt = "Wǒhuìshuō yìdiǎnr Zhōngwén háizài nǔlì xué",
        audioText = "我会说一点儿中文还在努力学。",
        options = listOf(
            ExerciseOption(id = "u11_s8_p2_q7_o1", text = "Saya bisa sedikit bahasa Mandarin dan masih giat belajar.", isCorrect = true),
            ExerciseOption(id = "u11_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya bisa sedikit bahasa Mandarin dan masih giat belajar."
    ),
    Exercise(
        id = "u11_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Belajar bahasa Mandarin membuat saya mengenal banyak teman baru.\" (arti 汉语 = ________)",
        hanziPrompt = "学汉语 让我 认识了 很多 新 朋友",
        pinyinPrompt = "XuéHànyǔ ràngwǒ rènshile hěnduō xīn péngyou",
        audioText = "学汉语让我认识了很多新朋友。",
        options = listOf(
            ExerciseOption(id = "u11_s8_p2_q8_o1", text = "bahasa Mandarin (lisan)", isCorrect = true),
            ExerciseOption(id = "u11_s8_p2_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s8_p2_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "bahasa Mandarin (lisan)"
    ),
    Exercise(
        id = "u11_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Belajar bahasa Mandarin membuat saya mengenal banyak teman baru.",
        audioText = "学汉语让我认识了很多新朋友。",
        wordChips = listOf(
            WordChip(id = "u11_s8_p2_q9_c1", hanzi = "学汉语", pinyin = "XuéHànyǔ"),
            WordChip(id = "u11_s8_p2_q9_c2", hanzi = "让我", pinyin = "ràngwǒ"),
            WordChip(id = "u11_s8_p2_q9_c3", hanzi = "认识了", pinyin = "rènshile"),
            WordChip(id = "u11_s8_p2_q9_c4", hanzi = "很多", pinyin = "hěnduō"),
            WordChip(id = "u11_s8_p2_q9_c5", hanzi = "新", pinyin = "xīn"),
            WordChip(id = "u11_s8_p2_q9_c6", hanzi = "朋友", pinyin = "péngyou")
        ),
        correctOrder = listOf("学汉语", "让我", "认识了", "很多", "新", "朋友"),
        correctAnswer = "学汉语让我认识了很多新朋友"
    ),
    Exercise(
        id = "u11_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya bisa sedikit bahasa Mandarin dan masih giat belajar.",
        audioText = "我会说一点儿中文还在努力学。",
        wordChips = listOf(
            WordChip(id = "u11_s8_p2_q10_c1", hanzi = "我会说", pinyin = "Wǒhuìshuō"),
            WordChip(id = "u11_s8_p2_q10_c2", hanzi = "一点儿", pinyin = "yìdiǎnr"),
            WordChip(id = "u11_s8_p2_q10_c3", hanzi = "中文", pinyin = "Zhōngwén"),
            WordChip(id = "u11_s8_p2_q10_c4", hanzi = "还在", pinyin = "háizài"),
            WordChip(id = "u11_s8_p2_q10_c5", hanzi = "努力", pinyin = "nǔlì"),
            WordChip(id = "u11_s8_p2_q10_c6", hanzi = "学", pinyin = "xué")
        ),
        correctOrder = listOf("我会说", "一点儿", "中文", "还在", "努力", "学"),
        correctAnswer = "我会说一点儿中文还在努力学"
    )
)
