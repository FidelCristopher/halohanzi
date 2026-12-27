package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 6: Mengerjakan & Memberi
 * Kosakata: 做 (zuò), 给 (gěi)
 */

val bab12Stage6Part1Exercises = listOf(
    Exercise(
        id = "u12_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "做",
        pinyinPrompt = "zuò",
        audioText = "做",
        options = listOf(
            ExerciseOption(id = "u12_s6_p1_q1_o1", text = "melakukan / membuat", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u12_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "melakukan / membuat"
    ),
    Exercise(
        id = "u12_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "给",
        pinyinPrompt = "gěi",
        audioText = "给",
        options = listOf(
            ExerciseOption(id = "u12_s6_p1_q2_o1", text = "memberi / untuk", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u12_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "memberi / untuk"
    ),
    Exercise(
        id = "u12_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s6_p1_mp1", left = "做", leftPinyin = "zuò", right = "melakukan / membuat"),
            MatchPair(id = "u12_s6_p1_mp2", left = "给", leftPinyin = "gěi", right = "memberi / untuk"),
            MatchPair(id = "u12_s6_p1_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s6_p1_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "做",
        pinyinPrompt = "zuò",
        audioText = "做",
        targetWord = "做",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o")
    ),
    Exercise(
        id = "u12_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "给",
        pinyinPrompt = "gěi",
        audioText = "给",
        targetWord = "给",
        correctAnswer = "gei",
        keyboardKeys = listOf("g", "e", "i")
    ),
    Exercise(
        id = "u12_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 在 做 什么",
        pinyinPrompt = "Nǐ zài zuò shénme",
        audioText = "你在做什么。",
        options = listOf(
            ExerciseOption(id = "u12_s6_p1_q6_o1", text = "Kamu sedang mengerjakan apa?", isCorrect = true),
            ExerciseOption(id = "u12_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu sedang mengerjakan apa?"
    ),
    Exercise(
        id = "u12_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请给 我 一 杯 水",
        pinyinPrompt = "Qǐnggěi wǒ yì bēi shuǐ",
        audioText = "请给我一杯水。",
        options = listOf(
            ExerciseOption(id = "u12_s6_p1_q7_o1", text = "Tolong beri saya segelas air.", isCorrect = true),
            ExerciseOption(id = "u12_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong beri saya segelas air."
    ),
    Exercise(
        id = "u12_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kamu sedang mengerjakan apa?\" (arti 做 = ________)",
        hanziPrompt = "你 在 做 什么",
        pinyinPrompt = "Nǐ zài zuò shénme",
        audioText = "你在做什么。",
        options = listOf(
            ExerciseOption(id = "u12_s6_p1_q8_o1", text = "melakukan", isCorrect = true),
            ExerciseOption(id = "u12_s6_p1_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s6_p1_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "melakukan"
    ),
    Exercise(
        id = "u12_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kamu sedang mengerjakan apa?",
        audioText = "你在做什么。",
        wordChips = listOf(
            WordChip(id = "u12_s6_p1_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u12_s6_p1_q9_c2", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u12_s6_p1_q9_c3", hanzi = "做", pinyin = "zuò"),
            WordChip(id = "u12_s6_p1_q9_c4", hanzi = "什么", pinyin = "shénme")
        ),
        correctOrder = listOf("你", "在", "做", "什么"),
        correctAnswer = "你在做什么"
    ),
    Exercise(
        id = "u12_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tolong beri saya segelas air.",
        audioText = "请给我一杯水。",
        wordChips = listOf(
            WordChip(id = "u12_s6_p1_q10_c1", hanzi = "请给", pinyin = "Qǐnggěi"),
            WordChip(id = "u12_s6_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u12_s6_p1_q10_c3", hanzi = "一", pinyin = "yì"),
            WordChip(id = "u12_s6_p1_q10_c4", hanzi = "杯", pinyin = "bēi"),
            WordChip(id = "u12_s6_p1_q10_c5", hanzi = "水", pinyin = "shuǐ")
        ),
        correctOrder = listOf("请给", "我", "一", "杯", "水"),
        correctAnswer = "请给我一杯水"
    )
)

val bab12Stage6Part2Exercises = listOf(
    Exercise(
        id = "u12_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "做",
        pinyinPrompt = "zuò",
        audioText = "做",
        options = listOf(
            ExerciseOption(id = "u12_s6_p2_q1_o1", text = "melakukan / membuat", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u12_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "melakukan / membuat"
    ),
    Exercise(
        id = "u12_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "给",
        pinyinPrompt = "gěi",
        audioText = "给",
        options = listOf(
            ExerciseOption(id = "u12_s6_p2_q2_o1", text = "memberi / untuk", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u12_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "memberi / untuk"
    ),
    Exercise(
        id = "u12_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s6_p2_mp1", left = "做", leftPinyin = "zuò", right = "melakukan / membuat"),
            MatchPair(id = "u12_s6_p2_mp2", left = "给", leftPinyin = "gěi", right = "memberi / untuk"),
            MatchPair(id = "u12_s6_p2_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s6_p2_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "做",
        pinyinPrompt = "zuò",
        audioText = "做",
        targetWord = "做",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o")
    ),
    Exercise(
        id = "u12_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "给",
        pinyinPrompt = "gěi",
        audioText = "给",
        targetWord = "给",
        correctAnswer = "gei",
        keyboardKeys = listOf("g", "e", "i")
    ),
    Exercise(
        id = "u12_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我已经 做完 今天 的 报告 了",
        pinyinPrompt = "Wǒyǐjīng zuòwán jīntiān de bàogào le",
        audioText = "我已经做完今天的报告了。",
        options = listOf(
            ExerciseOption(id = "u12_s6_p2_q6_o1", text = "Saya sudah selesai mengerjakan laporan hari ini.", isCorrect = true),
            ExerciseOption(id = "u12_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sudah selesai mengerjakan laporan hari ini."
    ),
    Exercise(
        id = "u12_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请把 这份 文件 交给 王 经理",
        pinyinPrompt = "Qǐngbǎ zhèfèn wénjiàn jiāogěi Wáng jīnglǐ",
        audioText = "请把这份文件交给王经理。",
        options = listOf(
            ExerciseOption(id = "u12_s6_p2_q7_o1", text = "Tolong serahkan dokumen ini kepada Manajer Wang.", isCorrect = true),
            ExerciseOption(id = "u12_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong serahkan dokumen ini kepada Manajer Wang."
    ),
    Exercise(
        id = "u12_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya sudah selesai mengerjakan laporan hari ini.\" (arti 做 = ________)",
        hanziPrompt = "我已经 做完 今天 的 报告 了",
        pinyinPrompt = "Wǒyǐjīng zuòwán jīntiān de bàogào le",
        audioText = "我已经做完今天的报告了。",
        options = listOf(
            ExerciseOption(id = "u12_s6_p2_q8_o1", text = "melakukan", isCorrect = true),
            ExerciseOption(id = "u12_s6_p2_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s6_p2_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "melakukan"
    ),
    Exercise(
        id = "u12_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya sudah selesai mengerjakan laporan hari ini.",
        audioText = "我已经做完今天的报告了。",
        wordChips = listOf(
            WordChip(id = "u12_s6_p2_q9_c1", hanzi = "我已经", pinyin = "Wǒyǐjīng"),
            WordChip(id = "u12_s6_p2_q9_c2", hanzi = "做完", pinyin = "zuòwán"),
            WordChip(id = "u12_s6_p2_q9_c3", hanzi = "今天", pinyin = "jīntiān"),
            WordChip(id = "u12_s6_p2_q9_c4", hanzi = "的", pinyin = "de"),
            WordChip(id = "u12_s6_p2_q9_c5", hanzi = "报告", pinyin = "bàogào"),
            WordChip(id = "u12_s6_p2_q9_c6", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("我已经", "做完", "今天", "的", "报告", "了"),
        correctAnswer = "我已经做完今天的报告了"
    ),
    Exercise(
        id = "u12_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tolong serahkan dokumen ini kepada Manajer Wang.",
        audioText = "请把这份文件交给王经理。",
        wordChips = listOf(
            WordChip(id = "u12_s6_p2_q10_c1", hanzi = "请把", pinyin = "Qǐngbǎ"),
            WordChip(id = "u12_s6_p2_q10_c2", hanzi = "这份", pinyin = "zhèfèn"),
            WordChip(id = "u12_s6_p2_q10_c3", hanzi = "文件", pinyin = "wénjiàn"),
            WordChip(id = "u12_s6_p2_q10_c4", hanzi = "交给", pinyin = "jiāogěi"),
            WordChip(id = "u12_s6_p2_q10_c5", hanzi = "王", pinyin = "Wáng"),
            WordChip(id = "u12_s6_p2_q10_c6", hanzi = "经理", pinyin = "jīnglǐ")
        ),
        correctOrder = listOf("请把", "这份", "文件", "交给", "王", "经理"),
        correctAnswer = "请把这份文件交给王经理"
    )
)
