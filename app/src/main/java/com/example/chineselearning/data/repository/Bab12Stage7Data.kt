package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 7: Tidak Apa-apa
 * Kosakata: 没关系 (méi guānxi), 没事 (méishì)
 */

val bab12Stage7Part1Exercises = listOf(
    Exercise(
        id = "u12_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "没关系",
        pinyinPrompt = "méi guānxi",
        audioText = "没关系",
        options = listOf(
            ExerciseOption(id = "u12_s7_p1_q1_o1", text = "tidak apa-apa", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u12_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidak apa-apa"
    ),
    Exercise(
        id = "u12_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "没事",
        pinyinPrompt = "méishì",
        audioText = "没事",
        options = listOf(
            ExerciseOption(id = "u12_s7_p1_q2_o1", text = "tidak masalah / santai saja", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u12_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidak masalah / santai saja"
    ),
    Exercise(
        id = "u12_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s7_p1_mp1", left = "没关系", leftPinyin = "méi guānxi", right = "tidak apa-apa"),
            MatchPair(id = "u12_s7_p1_mp2", left = "没事", leftPinyin = "méishì", right = "tidak masalah / santai saja"),
            MatchPair(id = "u12_s7_p1_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s7_p1_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "没关系",
        pinyinPrompt = "méi guānxi",
        audioText = "没关系",
        targetWord = "没关系",
        correctAnswer = "meiguanxi",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "x", "i")
    ),
    Exercise(
        id = "u12_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "没事",
        pinyinPrompt = "méishì",
        audioText = "没事",
        targetWord = "没事",
        correctAnswer = "meishi",
        keyboardKeys = listOf("m", "e", "i", "s", "h", "i")
    ),
    Exercise(
        id = "u12_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "没关系 下次 注意 就 好",
        pinyinPrompt = "Méiguānxi xiàcì zhùyì jiù hǎo",
        audioText = "没关系下次注意就好。",
        options = listOf(
            ExerciseOption(id = "u12_s7_p1_q6_o1", text = "Tidak apa-apa, lain kali hati-hati saja.", isCorrect = true),
            ExerciseOption(id = "u12_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tidak apa-apa, lain kali hati-hati saja."
    ),
    Exercise(
        id = "u12_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "没事 别 客气 呀",
        pinyinPrompt = "Méishì bié kèqi ya",
        audioText = "没事别客气呀。",
        options = listOf(
            ExerciseOption(id = "u12_s7_p1_q7_o1", text = "Tidak masalah, jangan sungkan ya.", isCorrect = true),
            ExerciseOption(id = "u12_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tidak masalah, jangan sungkan ya."
    ),
    Exercise(
        id = "u12_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tidak apa-apa, lain kali hati-hati saja.\" (arti 没关系 = ________)",
        hanziPrompt = "没关系 下次 注意 就 好",
        pinyinPrompt = "Méiguānxi xiàcì zhùyì jiù hǎo",
        audioText = "没关系下次注意就好。",
        options = listOf(
            ExerciseOption(id = "u12_s7_p1_q8_o1", text = "tidak apa-apa", isCorrect = true),
            ExerciseOption(id = "u12_s7_p1_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s7_p1_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "tidak apa-apa"
    ),
    Exercise(
        id = "u12_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tidak apa-apa, lain kali hati-hati saja.",
        audioText = "没关系下次注意就好。",
        wordChips = listOf(
            WordChip(id = "u12_s7_p1_q9_c1", hanzi = "没关系", pinyin = "Méiguānxi"),
            WordChip(id = "u12_s7_p1_q9_c2", hanzi = "下次", pinyin = "xiàcì"),
            WordChip(id = "u12_s7_p1_q9_c3", hanzi = "注意", pinyin = "zhùyì"),
            WordChip(id = "u12_s7_p1_q9_c4", hanzi = "就", pinyin = "jiù"),
            WordChip(id = "u12_s7_p1_q9_c5", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("没关系", "下次", "注意", "就", "好"),
        correctAnswer = "没关系下次注意就好"
    ),
    Exercise(
        id = "u12_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tidak masalah, jangan sungkan ya.",
        audioText = "没事别客气呀。",
        wordChips = listOf(
            WordChip(id = "u12_s7_p1_q10_c1", hanzi = "没事", pinyin = "Méishì"),
            WordChip(id = "u12_s7_p1_q10_c2", hanzi = "别", pinyin = "bié"),
            WordChip(id = "u12_s7_p1_q10_c3", hanzi = "客气", pinyin = "kèqi"),
            WordChip(id = "u12_s7_p1_q10_c4", hanzi = "呀", pinyin = "ya")
        ),
        correctOrder = listOf("没事", "别", "客气", "呀"),
        correctAnswer = "没事别客气呀"
    )
)

val bab12Stage7Part2Exercises = listOf(
    Exercise(
        id = "u12_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "没关系",
        pinyinPrompt = "méi guānxi",
        audioText = "没关系",
        options = listOf(
            ExerciseOption(id = "u12_s7_p2_q1_o1", text = "tidak apa-apa", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u12_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidak apa-apa"
    ),
    Exercise(
        id = "u12_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "没事",
        pinyinPrompt = "méishì",
        audioText = "没事",
        options = listOf(
            ExerciseOption(id = "u12_s7_p2_q2_o1", text = "tidak masalah / santai saja", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u12_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidak masalah / santai saja"
    ),
    Exercise(
        id = "u12_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s7_p2_mp1", left = "没关系", leftPinyin = "méi guānxi", right = "tidak apa-apa"),
            MatchPair(id = "u12_s7_p2_mp2", left = "没事", leftPinyin = "méishì", right = "tidak masalah / santai saja"),
            MatchPair(id = "u12_s7_p2_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s7_p2_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "没关系",
        pinyinPrompt = "méi guānxi",
        audioText = "没关系",
        targetWord = "没关系",
        correctAnswer = "meiguanxi",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "x", "i")
    ),
    Exercise(
        id = "u12_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "没事",
        pinyinPrompt = "méishì",
        audioText = "没事",
        targetWord = "没事",
        correctAnswer = "meishi",
        keyboardKeys = listOf("m", "e", "i", "s", "h", "i")
    ),
    Exercise(
        id = "u12_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "对不起 来晚 了 没关系 请坐 吧",
        pinyinPrompt = "Duìbuqǐ láiwǎn le méiguānxi qǐngzuò ba",
        audioText = "对不起来晚了没关系请坐吧。",
        options = listOf(
            ExerciseOption(id = "u12_s7_p2_q6_o1", text = "Maaf datang terlambat. Tidak apa-apa, silakan duduk.", isCorrect = true),
            ExerciseOption(id = "u12_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Maaf datang terlambat. Tidak apa-apa, silakan duduk."
    ),
    Exercise(
        id = "u12_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末 我 没事 可以 帮你 搬家",
        pinyinPrompt = "Zhōumò wǒ méishì kěyǐ bāngnǐ bānjiā",
        audioText = "周末我没事可以帮你搬家。",
        options = listOf(
            ExerciseOption(id = "u12_s7_p2_q7_o1", text = "Akhir pekan saya senggang, bisa bantu kamu pindahan.", isCorrect = true),
            ExerciseOption(id = "u12_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan saya senggang, bisa bantu kamu pindahan."
    ),
    Exercise(
        id = "u12_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Maaf datang terlambat. Tidak apa-apa, silakan duduk.\" (arti 没关系 = ________)",
        hanziPrompt = "对不起 来晚 了 没关系 请坐 吧",
        pinyinPrompt = "Duìbuqǐ láiwǎn le méiguānxi qǐngzuò ba",
        audioText = "对不起来晚了没关系请坐吧。",
        options = listOf(
            ExerciseOption(id = "u12_s7_p2_q8_o1", text = "tidak apa-apa", isCorrect = true),
            ExerciseOption(id = "u12_s7_p2_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s7_p2_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "tidak apa-apa"
    ),
    Exercise(
        id = "u12_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Maaf datang terlambat. Tidak apa-apa, silakan duduk.",
        audioText = "对不起来晚了没关系请坐吧。",
        wordChips = listOf(
            WordChip(id = "u12_s7_p2_q9_c1", hanzi = "对不起", pinyin = "Duìbuqǐ"),
            WordChip(id = "u12_s7_p2_q9_c2", hanzi = "来晚", pinyin = "láiwǎn"),
            WordChip(id = "u12_s7_p2_q9_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u12_s7_p2_q9_c4", hanzi = "没关系", pinyin = "méiguānxi"),
            WordChip(id = "u12_s7_p2_q9_c5", hanzi = "请坐", pinyin = "qǐngzuò"),
            WordChip(id = "u12_s7_p2_q9_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("对不起", "来晚", "了", "没关系", "请坐", "吧"),
        correctAnswer = "对不起来晚了没关系请坐吧"
    ),
    Exercise(
        id = "u12_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Akhir pekan saya senggang, bisa bantu kamu pindahan.",
        audioText = "周末我没事可以帮你搬家。",
        wordChips = listOf(
            WordChip(id = "u12_s7_p2_q10_c1", hanzi = "周末", pinyin = "Zhōumò"),
            WordChip(id = "u12_s7_p2_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u12_s7_p2_q10_c3", hanzi = "没事", pinyin = "méishì"),
            WordChip(id = "u12_s7_p2_q10_c4", hanzi = "可以", pinyin = "kěyǐ"),
            WordChip(id = "u12_s7_p2_q10_c5", hanzi = "帮你", pinyin = "bāngnǐ"),
            WordChip(id = "u12_s7_p2_q10_c6", hanzi = "搬家", pinyin = "bānjiā")
        ),
        correctOrder = listOf("周末", "我", "没事", "可以", "帮你", "搬家"),
        correctAnswer = "周末我没事可以帮你搬家"
    )
)
