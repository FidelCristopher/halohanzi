package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 2: SMP/SMA & Universitas
 * Kosakata: 中学 (zhōngxué), 大学 (dàxué)
 */

val bab11Stage2Part1Exercises = listOf(
    Exercise(
        id = "u11_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "中学",
        pinyinPrompt = "zhōngxué",
        audioText = "中学",
        options = listOf(
            ExerciseOption(id = "u11_s2_p1_q1_o1", text = "sekolah menengah", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u11_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sekolah menengah"
    ),
    Exercise(
        id = "u11_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "大学",
        pinyinPrompt = "dàxué",
        audioText = "大学",
        options = listOf(
            ExerciseOption(id = "u11_s2_p1_q2_o1", text = "universitas", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u11_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "universitas"
    ),
    Exercise(
        id = "u11_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s2_p1_mp1", left = "中学", leftPinyin = "zhōngxué", right = "sekolah menengah"),
            MatchPair(id = "u11_s2_p1_mp2", left = "大学", leftPinyin = "dàxué", right = "universitas"),
            MatchPair(id = "u11_s2_p1_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s2_p1_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "中学",
        pinyinPrompt = "zhōngxué",
        audioText = "中学",
        targetWord = "中学",
        correctAnswer = "zhongxue",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "x", "u", "e")
    ),
    Exercise(
        id = "u11_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "大学",
        pinyinPrompt = "dàxué",
        audioText = "大学",
        targetWord = "大学",
        correctAnswer = "daxue",
        keyboardKeys = listOf("d", "a", "x", "u", "e")
    ),
    Exercise(
        id = "u11_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "妹妹 今年 上 中学",
        pinyinPrompt = "Mèimei jīnnián shàng zhōngxué",
        audioText = "妹妹今年上中学。",
        options = listOf(
            ExerciseOption(id = "u11_s2_p1_q6_o1", text = "Adik perempuan tahun ini masuk SMP.", isCorrect = true),
            ExerciseOption(id = "u11_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik perempuan tahun ini masuk SMP."
    ),
    Exercise(
        id = "u11_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 在 北京 上 大学",
        pinyinPrompt = "Wǒ zài Běijīng shàng dàxué",
        audioText = "我在北京上大学。",
        options = listOf(
            ExerciseOption(id = "u11_s2_p1_q7_o1", text = "Saya kuliah di Beijing.", isCorrect = true),
            ExerciseOption(id = "u11_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya kuliah di Beijing."
    ),
    Exercise(
        id = "u11_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Adik perempuan tahun ini masuk SMP.\" (arti 中学 = ________)",
        hanziPrompt = "妹妹 今年 上 中学",
        pinyinPrompt = "Mèimei jīnnián shàng zhōngxué",
        audioText = "妹妹今年上中学。",
        options = listOf(
            ExerciseOption(id = "u11_s2_p1_q8_o1", text = "sekolah menengah", isCorrect = true),
            ExerciseOption(id = "u11_s2_p1_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s2_p1_q8_o4", text = "universitas", isCorrect = false)
        ),
        correctAnswer = "sekolah menengah"
    ),
    Exercise(
        id = "u11_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Adik perempuan tahun ini masuk SMP.",
        audioText = "妹妹今年上中学。",
        wordChips = listOf(
            WordChip(id = "u11_s2_p1_q9_c1", hanzi = "妹妹", pinyin = "Mèimei"),
            WordChip(id = "u11_s2_p1_q9_c2", hanzi = "今年", pinyin = "jīnnián"),
            WordChip(id = "u11_s2_p1_q9_c3", hanzi = "上", pinyin = "shàng"),
            WordChip(id = "u11_s2_p1_q9_c4", hanzi = "中学", pinyin = "zhōngxué")
        ),
        correctOrder = listOf("妹妹", "今年", "上", "中学"),
        correctAnswer = "妹妹今年上中学"
    ),
    Exercise(
        id = "u11_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya kuliah di Beijing.",
        audioText = "我在北京上大学。",
        wordChips = listOf(
            WordChip(id = "u11_s2_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u11_s2_p1_q10_c2", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u11_s2_p1_q10_c3", hanzi = "北京", pinyin = "Běijīng"),
            WordChip(id = "u11_s2_p1_q10_c4", hanzi = "上", pinyin = "shàng"),
            WordChip(id = "u11_s2_p1_q10_c5", hanzi = "大学", pinyin = "dàxué")
        ),
        correctOrder = listOf("我", "在", "北京", "上", "大学"),
        correctAnswer = "我在北京上大学"
    )
)

val bab11Stage2Part2Exercises = listOf(
    Exercise(
        id = "u11_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "中学",
        pinyinPrompt = "zhōngxué",
        audioText = "中学",
        options = listOf(
            ExerciseOption(id = "u11_s2_p2_q1_o1", text = "sekolah menengah", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u11_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sekolah menengah"
    ),
    Exercise(
        id = "u11_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "大学",
        pinyinPrompt = "dàxué",
        audioText = "大学",
        options = listOf(
            ExerciseOption(id = "u11_s2_p2_q2_o1", text = "universitas", imageRes = R.drawable.art_edu_school, isCorrect = true),
            ExerciseOption(id = "u11_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "universitas"
    ),
    Exercise(
        id = "u11_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s2_p2_mp1", left = "中学", leftPinyin = "zhōngxué", right = "sekolah menengah"),
            MatchPair(id = "u11_s2_p2_mp2", left = "大学", leftPinyin = "dàxué", right = "universitas"),
            MatchPair(id = "u11_s2_p2_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s2_p2_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "中学",
        pinyinPrompt = "zhōngxué",
        audioText = "中学",
        targetWord = "中学",
        correctAnswer = "zhongxue",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "x", "u", "e")
    ),
    Exercise(
        id = "u11_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "大学",
        pinyinPrompt = "dàxué",
        audioText = "大学",
        targetWord = "大学",
        correctAnswer = "daxue",
        keyboardKeys = listOf("d", "a", "x", "u", "e")
    ),
    Exercise(
        id = "u11_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 中学 时候 就很 喜欢 汉语",
        pinyinPrompt = "Tā zhōngxué shíhou jiùhěn xǐhuan Hànyǔ",
        audioText = "他中学时候就很喜欢汉语。",
        options = listOf(
            ExerciseOption(id = "u11_s2_p2_q6_o1", text = "Sejak SMP dia sudah sangat suka bahasa Mandarin.", isCorrect = true),
            ExerciseOption(id = "u11_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sejak SMP dia sudah sangat suka bahasa Mandarin."
    ),
    Exercise(
        id = "u11_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这所 大学 的 图书馆 非常 大",
        pinyinPrompt = "Zhèsuǒ dàxué de túshūguǎn fēicháng dà",
        audioText = "这所大学的图书馆非常大。",
        options = listOf(
            ExerciseOption(id = "u11_s2_p2_q7_o1", text = "Perpustakaan universitas ini sangat besar.", isCorrect = true),
            ExerciseOption(id = "u11_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Perpustakaan universitas ini sangat besar."
    ),
    Exercise(
        id = "u11_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sejak SMP dia sudah sangat suka bahasa Mandarin.\" (arti 中学 = ________)",
        hanziPrompt = "他 中学 时候 就很 喜欢 汉语",
        pinyinPrompt = "Tā zhōngxué shíhou jiùhěn xǐhuan Hànyǔ",
        audioText = "他中学时候就很喜欢汉语。",
        options = listOf(
            ExerciseOption(id = "u11_s2_p2_q8_o1", text = "sekolah menengah", isCorrect = true),
            ExerciseOption(id = "u11_s2_p2_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s2_p2_q8_o4", text = "universitas", isCorrect = false)
        ),
        correctAnswer = "sekolah menengah"
    ),
    Exercise(
        id = "u11_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sejak SMP dia sudah sangat suka bahasa Mandarin.",
        audioText = "他中学时候就很喜欢汉语。",
        wordChips = listOf(
            WordChip(id = "u11_s2_p2_q9_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u11_s2_p2_q9_c2", hanzi = "中学", pinyin = "zhōngxué"),
            WordChip(id = "u11_s2_p2_q9_c3", hanzi = "时候", pinyin = "shíhou"),
            WordChip(id = "u11_s2_p2_q9_c4", hanzi = "就很", pinyin = "jiùhěn"),
            WordChip(id = "u11_s2_p2_q9_c5", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u11_s2_p2_q9_c6", hanzi = "汉语", pinyin = "Hànyǔ")
        ),
        correctOrder = listOf("他", "中学", "时候", "就很", "喜欢", "汉语"),
        correctAnswer = "他中学时候就很喜欢汉语"
    ),
    Exercise(
        id = "u11_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Perpustakaan universitas ini sangat besar.",
        audioText = "这所大学的图书馆非常大。",
        wordChips = listOf(
            WordChip(id = "u11_s2_p2_q10_c1", hanzi = "这所", pinyin = "Zhèsuǒ"),
            WordChip(id = "u11_s2_p2_q10_c2", hanzi = "大学", pinyin = "dàxué"),
            WordChip(id = "u11_s2_p2_q10_c3", hanzi = "的", pinyin = "de"),
            WordChip(id = "u11_s2_p2_q10_c4", hanzi = "图书馆", pinyin = "túshūguǎn"),
            WordChip(id = "u11_s2_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u11_s2_p2_q10_c6", hanzi = "大", pinyin = "dà")
        ),
        correctOrder = listOf("这所", "大学", "的", "图书馆", "非常", "大"),
        correctAnswer = "这所大学的图书馆非常大"
    )
)
