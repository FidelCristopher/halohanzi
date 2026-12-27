package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 3: Sibuk & Urusan
 * Kosakata: 忙 (máng), 事 (shì)
 */

val bab12Stage3Part1Exercises = listOf(
    Exercise(
        id = "u12_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "忙",
        pinyinPrompt = "máng",
        audioText = "忙",
        options = listOf(
            ExerciseOption(id = "u12_s3_p1_q1_o1", text = "sibuk", imageRes = R.drawable.art_fam_grandmother, isCorrect = true),
            ExerciseOption(id = "u12_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sibuk"
    ),
    Exercise(
        id = "u12_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "事",
        pinyinPrompt = "shì",
        audioText = "事",
        options = listOf(
            ExerciseOption(id = "u12_s3_p1_q2_o1", text = "urusan / hal", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u12_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "urusan / hal"
    ),
    Exercise(
        id = "u12_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s3_p1_mp1", left = "忙", leftPinyin = "máng", right = "sibuk"),
            MatchPair(id = "u12_s3_p1_mp2", left = "事", leftPinyin = "shì", right = "urusan / hal"),
            MatchPair(id = "u12_s3_p1_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s3_p1_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "忙",
        pinyinPrompt = "máng",
        audioText = "忙",
        targetWord = "忙",
        correctAnswer = "mang",
        keyboardKeys = listOf("m", "a", "n", "g")
    ),
    Exercise(
        id = "u12_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "事",
        pinyinPrompt = "shì",
        audioText = "事",
        targetWord = "事",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i")
    ),
    Exercise(
        id = "u12_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "最近 工作 很 忙",
        pinyinPrompt = "Zuìjìn gōngzuò hěn máng",
        audioText = "最近工作很忙。",
        options = listOf(
            ExerciseOption(id = "u12_s3_p1_q6_o1", text = "Belakangan ini pekerjaan sangat sibuk.", isCorrect = true),
            ExerciseOption(id = "u12_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Belakangan ini pekerjaan sangat sibuk."
    ),
    Exercise(
        id = "u12_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 你 有 什么 事",
        pinyinPrompt = "Qǐngwèn nǐ yǒu shénme shì",
        audioText = "请问你有什么事。",
        options = listOf(
            ExerciseOption(id = "u12_s3_p1_q7_o1", text = "Permisi, ada urusan apa?", isCorrect = true),
            ExerciseOption(id = "u12_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, ada urusan apa?"
    ),
    Exercise(
        id = "u12_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Belakangan ini pekerjaan sangat sibuk.\" (arti 忙 = ________)",
        hanziPrompt = "最近 工作 很 忙",
        pinyinPrompt = "Zuìjìn gōngzuò hěn máng",
        audioText = "最近工作很忙。",
        options = listOf(
            ExerciseOption(id = "u12_s3_p1_q8_o1", text = "sibuk", isCorrect = true),
            ExerciseOption(id = "u12_s3_p1_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s3_p1_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "sibuk"
    ),
    Exercise(
        id = "u12_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Belakangan ini pekerjaan sangat sibuk.",
        audioText = "最近工作很忙。",
        wordChips = listOf(
            WordChip(id = "u12_s3_p1_q9_c1", hanzi = "最近", pinyin = "Zuìjìn"),
            WordChip(id = "u12_s3_p1_q9_c2", hanzi = "工作", pinyin = "gōngzuò"),
            WordChip(id = "u12_s3_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u12_s3_p1_q9_c4", hanzi = "忙", pinyin = "máng")
        ),
        correctOrder = listOf("最近", "工作", "很", "忙"),
        correctAnswer = "最近工作很忙"
    ),
    Exercise(
        id = "u12_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permisi, ada urusan apa?",
        audioText = "请问你有什么事。",
        wordChips = listOf(
            WordChip(id = "u12_s3_p1_q10_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u12_s3_p1_q10_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u12_s3_p1_q10_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u12_s3_p1_q10_c4", hanzi = "什么", pinyin = "shénme"),
            WordChip(id = "u12_s3_p1_q10_c5", hanzi = "事", pinyin = "shì")
        ),
        correctOrder = listOf("请问", "你", "有", "什么", "事"),
        correctAnswer = "请问你有什么事"
    )
)

val bab12Stage3Part2Exercises = listOf(
    Exercise(
        id = "u12_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "忙",
        pinyinPrompt = "máng",
        audioText = "忙",
        options = listOf(
            ExerciseOption(id = "u12_s3_p2_q1_o1", text = "sibuk", imageRes = R.drawable.art_fam_grandmother, isCorrect = true),
            ExerciseOption(id = "u12_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sibuk"
    ),
    Exercise(
        id = "u12_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "事",
        pinyinPrompt = "shì",
        audioText = "事",
        options = listOf(
            ExerciseOption(id = "u12_s3_p2_q2_o1", text = "urusan / hal", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u12_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "urusan / hal"
    ),
    Exercise(
        id = "u12_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s3_p2_mp1", left = "忙", leftPinyin = "máng", right = "sibuk"),
            MatchPair(id = "u12_s3_p2_mp2", left = "事", leftPinyin = "shì", right = "urusan / hal"),
            MatchPair(id = "u12_s3_p2_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s3_p2_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "忙",
        pinyinPrompt = "máng",
        audioText = "忙",
        targetWord = "忙",
        correctAnswer = "mang",
        keyboardKeys = listOf("m", "a", "n", "g")
    ),
    Exercise(
        id = "u12_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "事",
        pinyinPrompt = "shì",
        audioText = "事",
        targetWord = "事",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i")
    ),
    Exercise(
        id = "u12_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "工作 再忙 也要 记得 按时 吃饭",
        pinyinPrompt = "Gōngzuò zàimáng yěyào jìde ànshí chīfàn",
        audioText = "工作再忙也要记得按时吃饭。",
        options = listOf(
            ExerciseOption(id = "u12_s3_p2_q6_o1", text = "Sesibuk apa pun bekerja, tetap ingat makan tepat waktu.", isCorrect = true),
            ExerciseOption(id = "u12_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sesibuk apa pun bekerja, tetap ingat makan tepat waktu."
    ),
    Exercise(
        id = "u12_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 明天 下午 有点 事要 办",
        pinyinPrompt = "Wǒ míngtiān xiàwǔ yǒudiǎn shìyào bàn",
        audioText = "我明天下午有点事要办。",
        options = listOf(
            ExerciseOption(id = "u12_s3_p2_q7_o1", text = "Besok sore saya ada sedikit urusan yang harus diselesaikan.", isCorrect = true),
            ExerciseOption(id = "u12_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok sore saya ada sedikit urusan yang harus diselesaikan."
    ),
    Exercise(
        id = "u12_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sesibuk apa pun bekerja, tetap ingat makan tepat waktu.\" (arti 忙 = ________)",
        hanziPrompt = "工作 再忙 也要 记得 按时 吃饭",
        pinyinPrompt = "Gōngzuò zàimáng yěyào jìde ànshí chīfàn",
        audioText = "工作再忙也要记得按时吃饭。",
        options = listOf(
            ExerciseOption(id = "u12_s3_p2_q8_o1", text = "sibuk", isCorrect = true),
            ExerciseOption(id = "u12_s3_p2_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s3_p2_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "sibuk"
    ),
    Exercise(
        id = "u12_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sesibuk apa pun bekerja, tetap ingat makan tepat waktu.",
        audioText = "工作再忙也要记得按时吃饭。",
        wordChips = listOf(
            WordChip(id = "u12_s3_p2_q9_c1", hanzi = "工作", pinyin = "Gōngzuò"),
            WordChip(id = "u12_s3_p2_q9_c2", hanzi = "再忙", pinyin = "zàimáng"),
            WordChip(id = "u12_s3_p2_q9_c3", hanzi = "也要", pinyin = "yěyào"),
            WordChip(id = "u12_s3_p2_q9_c4", hanzi = "记得", pinyin = "jìde"),
            WordChip(id = "u12_s3_p2_q9_c5", hanzi = "按时", pinyin = "ànshí"),
            WordChip(id = "u12_s3_p2_q9_c6", hanzi = "吃饭", pinyin = "chīfàn")
        ),
        correctOrder = listOf("工作", "再忙", "也要", "记得", "按时", "吃饭"),
        correctAnswer = "工作再忙也要记得按时吃饭"
    ),
    Exercise(
        id = "u12_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Besok sore saya ada sedikit urusan yang harus diselesaikan.",
        audioText = "我明天下午有点事要办。",
        wordChips = listOf(
            WordChip(id = "u12_s3_p2_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u12_s3_p2_q10_c2", hanzi = "明天", pinyin = "míngtiān"),
            WordChip(id = "u12_s3_p2_q10_c3", hanzi = "下午", pinyin = "xiàwǔ"),
            WordChip(id = "u12_s3_p2_q10_c4", hanzi = "有点", pinyin = "yǒudiǎn"),
            WordChip(id = "u12_s3_p2_q10_c5", hanzi = "事要", pinyin = "shìyào"),
            WordChip(id = "u12_s3_p2_q10_c6", hanzi = "办", pinyin = "bàn")
        ),
        correctOrder = listOf("我", "明天", "下午", "有点", "事要", "办"),
        correctAnswer = "我明天下午有点事要办"
    )
)
