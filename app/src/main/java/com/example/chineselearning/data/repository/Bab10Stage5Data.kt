package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 5: Datang & Pulang
 * Kosakata: 来 (lái), 回 (huí)
 */

val bab10Stage5Part1Exercises = listOf(
    Exercise(
        id = "u10_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "来",
        pinyinPrompt = "lái",
        audioText = "来",
        options = listOf(
            ExerciseOption(id = "u10_s5_p1_q1_o1", text = "datang", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u10_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "datang"
    ),
    Exercise(
        id = "u10_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "回",
        pinyinPrompt = "huí",
        audioText = "回",
        options = listOf(
            ExerciseOption(id = "u10_s5_p1_q2_o1", text = "pulang / kembali", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u10_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pulang / kembali"
    ),
    Exercise(
        id = "u10_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s5_p1_mp1", left = "来", leftPinyin = "lái", right = "datang"),
            MatchPair(id = "u10_s5_p1_mp2", left = "回", leftPinyin = "huí", right = "pulang / kembali"),
            MatchPair(id = "u10_s5_p1_mp3", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s5_p1_mp4", left = "坐", leftPinyin = "zuò", right = "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "来",
        pinyinPrompt = "lái",
        audioText = "来",
        targetWord = "来",
        correctAnswer = "lai",
        keyboardKeys = listOf("l", "a", "i")
    ),
    Exercise(
        id = "u10_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "回",
        pinyinPrompt = "huí",
        audioText = "回",
        targetWord = "回",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i")
    ),
    Exercise(
        id = "u10_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "欢迎 你 来 我家",
        pinyinPrompt = "Huānyíng nǐ lái wǒjiā",
        audioText = "欢迎你来我家。",
        options = listOf(
            ExerciseOption(id = "u10_s5_p1_q6_o1", text = "Selamat datang di rumah saya.", isCorrect = true),
            ExerciseOption(id = "u10_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Selamat datang di rumah saya."
    ),
    Exercise(
        id = "u10_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 六 点 回 家",
        pinyinPrompt = "Wǒ liù diǎn huí jiā",
        audioText = "我六点回家。",
        options = listOf(
            ExerciseOption(id = "u10_s5_p1_q7_o1", text = "Saya pulang ke rumah pukul enam.", isCorrect = true),
            ExerciseOption(id = "u10_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya pulang ke rumah pukul enam."
    ),
    Exercise(
        id = "u10_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Selamat datang di rumah saya.\" (arti 来 = ________)",
        hanziPrompt = "欢迎 你 来 我家",
        pinyinPrompt = "Huānyíng nǐ lái wǒjiā",
        audioText = "欢迎你来我家。",
        options = listOf(
            ExerciseOption(id = "u10_s5_p1_q8_o1", text = "datang", isCorrect = true),
            ExerciseOption(id = "u10_s5_p1_q8_o2", text = "kendaraan", isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q8_o3", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s5_p1_q8_o4", text = "taksi", isCorrect = false)
        ),
        correctAnswer = "datang"
    ),
    Exercise(
        id = "u10_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Selamat datang di rumah saya.",
        audioText = "欢迎你来我家。",
        wordChips = listOf(
            WordChip(id = "u10_s5_p1_q9_c1", hanzi = "欢迎", pinyin = "Huānyíng"),
            WordChip(id = "u10_s5_p1_q9_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u10_s5_p1_q9_c3", hanzi = "来", pinyin = "lái"),
            WordChip(id = "u10_s5_p1_q9_c4", hanzi = "我家", pinyin = "wǒjiā")
        ),
        correctOrder = listOf("欢迎", "你", "来", "我家"),
        correctAnswer = "欢迎你来我家"
    ),
    Exercise(
        id = "u10_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya pulang ke rumah pukul enam.",
        audioText = "我六点回家。",
        wordChips = listOf(
            WordChip(id = "u10_s5_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u10_s5_p1_q10_c2", hanzi = "六", pinyin = "liù"),
            WordChip(id = "u10_s5_p1_q10_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u10_s5_p1_q10_c4", hanzi = "回", pinyin = "huí"),
            WordChip(id = "u10_s5_p1_q10_c5", hanzi = "家", pinyin = "jiā")
        ),
        correctOrder = listOf("我", "六", "点", "回", "家"),
        correctAnswer = "我六点回家"
    )
)

val bab10Stage5Part2Exercises = listOf(
    Exercise(
        id = "u10_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "来",
        pinyinPrompt = "lái",
        audioText = "来",
        options = listOf(
            ExerciseOption(id = "u10_s5_p2_q1_o1", text = "datang", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u10_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "datang"
    ),
    Exercise(
        id = "u10_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "回",
        pinyinPrompt = "huí",
        audioText = "回",
        options = listOf(
            ExerciseOption(id = "u10_s5_p2_q2_o1", text = "pulang / kembali", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u10_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pulang / kembali"
    ),
    Exercise(
        id = "u10_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u10_s5_p2_mp1", left = "来", leftPinyin = "lái", right = "datang"),
            MatchPair(id = "u10_s5_p2_mp2", left = "回", leftPinyin = "huí", right = "pulang / kembali"),
            MatchPair(id = "u10_s5_p2_mp3", left = "车", leftPinyin = "chē", right = "kendaraan / mobil"),
            MatchPair(id = "u10_s5_p2_mp4", left = "坐", leftPinyin = "zuò", right = "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "来",
        pinyinPrompt = "lái",
        audioText = "来",
        targetWord = "来",
        correctAnswer = "lai",
        keyboardKeys = listOf("l", "a", "i")
    ),
    Exercise(
        id = "u10_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "回",
        pinyinPrompt = "huí",
        audioText = "回",
        targetWord = "回",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i")
    ),
    Exercise(
        id = "u10_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 什么 时候 来 印度尼西亚 玩",
        pinyinPrompt = "Nǐ shénme shíhou lái Yìndùníxīyà wán",
        audioText = "你什么时候来印度尼西亚玩。",
        options = listOf(
            ExerciseOption(id = "u10_s5_p2_q6_o1", text = "Kapan kamu datang berwisata ke Indonesia?", isCorrect = true),
            ExerciseOption(id = "u10_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kapan kamu datang berwisata ke Indonesia?"
    ),
    Exercise(
        id = "u10_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "时间 不早了 我们 回 宿舍 吧",
        pinyinPrompt = "Shíjiān bùzǎole wǒmen huí sùshè ba",
        audioText = "时间不早了我们回宿舍吧。",
        options = listOf(
            ExerciseOption(id = "u10_s5_p2_q7_o1", text = "Hari sudah larut, yuk kita kembali ke asrama.", isCorrect = true),
            ExerciseOption(id = "u10_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari sudah larut, yuk kita kembali ke asrama."
    ),
    Exercise(
        id = "u10_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kapan kamu datang berwisata ke Indonesia?\" (arti 来 = ________)",
        hanziPrompt = "你 什么 时候 来 印度尼西亚 玩",
        pinyinPrompt = "Nǐ shénme shíhou lái Yìndùníxīyà wán",
        audioText = "你什么时候来印度尼西亚玩。",
        options = listOf(
            ExerciseOption(id = "u10_s5_p2_q8_o1", text = "datang", isCorrect = true),
            ExerciseOption(id = "u10_s5_p2_q8_o2", text = "kendaraan", isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q8_o3", text = "naik", isCorrect = false),
            ExerciseOption(id = "u10_s5_p2_q8_o4", text = "taksi", isCorrect = false)
        ),
        correctAnswer = "datang"
    ),
    Exercise(
        id = "u10_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kapan kamu datang berwisata ke Indonesia?",
        audioText = "你什么时候来印度尼西亚玩。",
        wordChips = listOf(
            WordChip(id = "u10_s5_p2_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u10_s5_p2_q9_c2", hanzi = "什么", pinyin = "shénme"),
            WordChip(id = "u10_s5_p2_q9_c3", hanzi = "时候", pinyin = "shíhou"),
            WordChip(id = "u10_s5_p2_q9_c4", hanzi = "来", pinyin = "lái"),
            WordChip(id = "u10_s5_p2_q9_c5", hanzi = "印度尼西亚", pinyin = "Yìndùníxīyà"),
            WordChip(id = "u10_s5_p2_q9_c6", hanzi = "玩", pinyin = "wán")
        ),
        correctOrder = listOf("你", "什么", "时候", "来", "印度尼西亚", "玩"),
        correctAnswer = "你什么时候来印度尼西亚玩"
    ),
    Exercise(
        id = "u10_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari sudah larut, yuk kita kembali ke asrama.",
        audioText = "时间不早了我们回宿舍吧。",
        wordChips = listOf(
            WordChip(id = "u10_s5_p2_q10_c1", hanzi = "时间", pinyin = "Shíjiān"),
            WordChip(id = "u10_s5_p2_q10_c2", hanzi = "不早了", pinyin = "bùzǎole"),
            WordChip(id = "u10_s5_p2_q10_c3", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u10_s5_p2_q10_c4", hanzi = "回", pinyin = "huí"),
            WordChip(id = "u10_s5_p2_q10_c5", hanzi = "宿舍", pinyin = "sùshè"),
            WordChip(id = "u10_s5_p2_q10_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("时间", "不早了", "我们", "回", "宿舍", "吧"),
        correctAnswer = "时间不早了我们回宿舍吧"
    )
)
