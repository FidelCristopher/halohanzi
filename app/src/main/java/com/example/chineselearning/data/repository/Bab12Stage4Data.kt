package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 4: Komputer & Tuan
 * Kosakata: 电脑 (diànnǎo), 先生 (xiānsheng)
 */

val bab12Stage4Part1Exercises = listOf(
    Exercise(
        id = "u12_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电脑",
        pinyinPrompt = "diànnǎo",
        audioText = "电脑",
        options = listOf(
            ExerciseOption(id = "u12_s4_p1_q1_o1", text = "komputer / laptop", imageRes = R.drawable.art_digi_internet, isCorrect = true),
            ExerciseOption(id = "u12_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "komputer / laptop"
    ),
    Exercise(
        id = "u12_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "先生",
        pinyinPrompt = "xiānsheng",
        audioText = "先生",
        options = listOf(
            ExerciseOption(id = "u12_s4_p1_q2_o1", text = "Tuan / Bapak", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u12_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Tuan / Bapak"
    ),
    Exercise(
        id = "u12_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s4_p1_mp1", left = "电脑", leftPinyin = "diànnǎo", right = "komputer / laptop"),
            MatchPair(id = "u12_s4_p1_mp2", left = "先生", leftPinyin = "xiānsheng", right = "Tuan / Bapak"),
            MatchPair(id = "u12_s4_p1_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s4_p1_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电脑",
        pinyinPrompt = "diànnǎo",
        audioText = "电脑",
        targetWord = "电脑",
        correctAnswer = "diannao",
        keyboardKeys = listOf("d", "i", "a", "n", "n", "a", "o")
    ),
    Exercise(
        id = "u12_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "先生",
        pinyinPrompt = "xiānsheng",
        audioText = "先生",
        targetWord = "先生",
        correctAnswer = "xiansheng",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "n", "g")
    ),
    Exercise(
        id = "u12_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 用 电脑 办公",
        pinyinPrompt = "Wǒ yòng diànnǎo bàngōng",
        audioText = "我用电脑办公。",
        options = listOf(
            ExerciseOption(id = "u12_s4_p1_q6_o1", text = "Saya bekerja menggunakan komputer.", isCorrect = true),
            ExerciseOption(id = "u12_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya bekerja menggunakan komputer."
    ),
    Exercise(
        id = "u12_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "王 先生 您 好",
        pinyinPrompt = "Wáng xiānsheng nín hǎo",
        audioText = "王先生您好。",
        options = listOf(
            ExerciseOption(id = "u12_s4_p1_q7_o1", text = "Halo, Bapak Wang.", isCorrect = true),
            ExerciseOption(id = "u12_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Halo, Bapak Wang."
    ),
    Exercise(
        id = "u12_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya bekerja menggunakan komputer.\" (arti 电脑 = ________)",
        hanziPrompt = "我 用 电脑 办公",
        pinyinPrompt = "Wǒ yòng diànnǎo bàngōng",
        audioText = "我用电脑办公。",
        options = listOf(
            ExerciseOption(id = "u12_s4_p1_q8_o1", text = "komputer", isCorrect = true),
            ExerciseOption(id = "u12_s4_p1_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s4_p1_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "komputer"
    ),
    Exercise(
        id = "u12_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya bekerja menggunakan komputer.",
        audioText = "我用电脑办公。",
        wordChips = listOf(
            WordChip(id = "u12_s4_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u12_s4_p1_q9_c2", hanzi = "用", pinyin = "yòng"),
            WordChip(id = "u12_s4_p1_q9_c3", hanzi = "电脑", pinyin = "diànnǎo"),
            WordChip(id = "u12_s4_p1_q9_c4", hanzi = "办公", pinyin = "bàngōng")
        ),
        correctOrder = listOf("我", "用", "电脑", "办公"),
        correctAnswer = "我用电脑办公"
    ),
    Exercise(
        id = "u12_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Halo, Bapak Wang.",
        audioText = "王先生您好。",
        wordChips = listOf(
            WordChip(id = "u12_s4_p1_q10_c1", hanzi = "王", pinyin = "Wáng"),
            WordChip(id = "u12_s4_p1_q10_c2", hanzi = "先生", pinyin = "xiānsheng"),
            WordChip(id = "u12_s4_p1_q10_c3", hanzi = "您", pinyin = "nín"),
            WordChip(id = "u12_s4_p1_q10_c4", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("王", "先生", "您", "好"),
        correctAnswer = "王先生您好"
    )
)

val bab12Stage4Part2Exercises = listOf(
    Exercise(
        id = "u12_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电脑",
        pinyinPrompt = "diànnǎo",
        audioText = "电脑",
        options = listOf(
            ExerciseOption(id = "u12_s4_p2_q1_o1", text = "komputer / laptop", imageRes = R.drawable.art_digi_internet, isCorrect = true),
            ExerciseOption(id = "u12_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "komputer / laptop"
    ),
    Exercise(
        id = "u12_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "先生",
        pinyinPrompt = "xiānsheng",
        audioText = "先生",
        options = listOf(
            ExerciseOption(id = "u12_s4_p2_q2_o1", text = "Tuan / Bapak", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u12_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Tuan / Bapak"
    ),
    Exercise(
        id = "u12_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s4_p2_mp1", left = "电脑", leftPinyin = "diànnǎo", right = "komputer / laptop"),
            MatchPair(id = "u12_s4_p2_mp2", left = "先生", leftPinyin = "xiānsheng", right = "Tuan / Bapak"),
            MatchPair(id = "u12_s4_p2_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s4_p2_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电脑",
        pinyinPrompt = "diànnǎo",
        audioText = "电脑",
        targetWord = "电脑",
        correctAnswer = "diannao",
        keyboardKeys = listOf("d", "i", "a", "n", "n", "a", "o")
    ),
    Exercise(
        id = "u12_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "先生",
        pinyinPrompt = "xiānsheng",
        audioText = "先生",
        targetWord = "先生",
        correctAnswer = "xiansheng",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "n", "g")
    ),
    Exercise(
        id = "u12_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这台新 电脑 运行 得 非常 快",
        pinyinPrompt = "Zhètáixīn diànnǎo yùnxíng de fēicháng kuài",
        audioText = "这台新电脑运行得非常快。",
        options = listOf(
            ExerciseOption(id = "u12_s4_p2_q6_o1", text = "Komputer baru ini berjalan sangat cepat.", isCorrect = true),
            ExerciseOption(id = "u12_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Komputer baru ini berjalan sangat cepat."
    ),
    Exercise(
        id = "u12_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问李 先生 现在 在 办公室 吗",
        pinyinPrompt = "QǐngwènLǐ xiānsheng xiànzài zài bàngōngshì ma",
        audioText = "请问李先生现在在办公室吗。",
        options = listOf(
            ExerciseOption(id = "u12_s4_p2_q7_o1", text = "Permisi, apakah Bapak Li sekarang ada di ruang kantor?", isCorrect = true),
            ExerciseOption(id = "u12_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, apakah Bapak Li sekarang ada di ruang kantor?"
    ),
    Exercise(
        id = "u12_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Komputer baru ini berjalan sangat cepat.\" (arti 电脑 = ________)",
        hanziPrompt = "这台新 电脑 运行 得 非常 快",
        pinyinPrompt = "Zhètáixīn diànnǎo yùnxíng de fēicháng kuài",
        audioText = "这台新电脑运行得非常快。",
        options = listOf(
            ExerciseOption(id = "u12_s4_p2_q8_o1", text = "komputer", isCorrect = true),
            ExerciseOption(id = "u12_s4_p2_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s4_p2_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "komputer"
    ),
    Exercise(
        id = "u12_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Komputer baru ini berjalan sangat cepat.",
        audioText = "这台新电脑运行得非常快。",
        wordChips = listOf(
            WordChip(id = "u12_s4_p2_q9_c1", hanzi = "这台新", pinyin = "Zhètáixīn"),
            WordChip(id = "u12_s4_p2_q9_c2", hanzi = "电脑", pinyin = "diànnǎo"),
            WordChip(id = "u12_s4_p2_q9_c3", hanzi = "运行", pinyin = "yùnxíng"),
            WordChip(id = "u12_s4_p2_q9_c4", hanzi = "得", pinyin = "de"),
            WordChip(id = "u12_s4_p2_q9_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u12_s4_p2_q9_c6", hanzi = "快", pinyin = "kuài")
        ),
        correctOrder = listOf("这台新", "电脑", "运行", "得", "非常", "快"),
        correctAnswer = "这台新电脑运行得非常快"
    ),
    Exercise(
        id = "u12_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permisi, apakah Bapak Li sekarang ada di ruang kantor?",
        audioText = "请问李先生现在在办公室吗。",
        wordChips = listOf(
            WordChip(id = "u12_s4_p2_q10_c1", hanzi = "请问李", pinyin = "QǐngwènLǐ"),
            WordChip(id = "u12_s4_p2_q10_c2", hanzi = "先生", pinyin = "xiānsheng"),
            WordChip(id = "u12_s4_p2_q10_c3", hanzi = "现在", pinyin = "xiànzài"),
            WordChip(id = "u12_s4_p2_q10_c4", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u12_s4_p2_q10_c5", hanzi = "办公室", pinyin = "bàngōngshì"),
            WordChip(id = "u12_s4_p2_q10_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("请问李", "先生", "现在", "在", "办公室", "吗"),
        correctAnswer = "请问李先生现在在办公室吗"
    )
)
