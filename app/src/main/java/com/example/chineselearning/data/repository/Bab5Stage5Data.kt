package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 5: Tidur & Beristirahat
 * Kosakata: 睡觉 (shuìjiào), 睡 (shuì), 休息 (xiūxi)
 */

val bab5Stage5Part1Exercises = listOf(
    Exercise(
        id = "u5_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "睡觉",
        pinyinPrompt = "shuìjiào",
        audioText = "睡觉",
        options = listOf(
            ExerciseOption(id = "u5_s5_p1_q1_o1", text = "tidur", imageRes = R.drawable.art_action_sleep, isCorrect = true),
            ExerciseOption(id = "u5_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidur"
    ),
    Exercise(
        id = "u5_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "睡",
        pinyinPrompt = "shuì",
        audioText = "睡",
        options = listOf(
            ExerciseOption(id = "u5_s5_p1_q2_o1", text = "tidur (singkat)", imageRes = R.drawable.art_action_sleep, isCorrect = true),
            ExerciseOption(id = "u5_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidur (singkat)"
    ),
    Exercise(
        id = "u5_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s5_p1_mp1", left = "睡觉", leftPinyin = "shuìjiào", right = "tidur"),
            MatchPair(id = "u5_s5_p1_mp2", left = "睡", leftPinyin = "shuì", right = "tidur (singkat)"),
            MatchPair(id = "u5_s5_p1_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s5_p1_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "睡觉",
        pinyinPrompt = "shuìjiào",
        audioText = "睡觉",
        targetWord = "睡觉",
        correctAnswer = "shuijiao",
        keyboardKeys = listOf("s", "h", "u", "i", "j", "i", "a", "o")
    ),
    Exercise(
        id = "u5_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "睡",
        pinyinPrompt = "shuì",
        audioText = "睡",
        targetWord = "睡",
        correctAnswer = "shui",
        keyboardKeys = listOf("s", "h", "u", "i")
    ),
    Exercise(
        id = "u5_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "太 晚 了 快 睡觉",
        pinyinPrompt = "Tài wǎn le kuài shuìjiào",
        audioText = "太晚了快睡觉。",
        options = listOf(
            ExerciseOption(id = "u5_s5_p1_q6_o1", text = "Sudah malam sekali, cepat tidur.", isCorrect = true),
            ExerciseOption(id = "u5_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sudah malam sekali, cepat tidur."
    ),
    Exercise(
        id = "u5_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "累 了 就 休息 吧",
        pinyinPrompt = "Lèi le jiù xiūxi ba",
        audioText = "累了就休息吧。",
        options = listOf(
            ExerciseOption(id = "u5_s5_p1_q7_o1", text = "Kalau lelah istirahat saja ya.", isCorrect = true),
            ExerciseOption(id = "u5_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kalau lelah istirahat saja ya."
    ),
    Exercise(
        id = "u5_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sudah malam sekali, cepat tidur.\" (arti 睡觉 = ________)",
        hanziPrompt = "太 晚 了 快 睡觉",
        pinyinPrompt = "Tài wǎn le kuài shuìjiào",
        audioText = "太晚了快睡觉。",
        options = listOf(
            ExerciseOption(id = "u5_s5_p1_q8_o1", text = "tidur", isCorrect = true),
            ExerciseOption(id = "u5_s5_p1_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s5_p1_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "tidur"
    ),
    Exercise(
        id = "u5_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sudah malam sekali, cepat tidur.",
        audioText = "太晚了快睡觉。",
        wordChips = listOf(
            WordChip(id = "u5_s5_p1_q9_c1", hanzi = "太", pinyin = "Tài"),
            WordChip(id = "u5_s5_p1_q9_c2", hanzi = "晚", pinyin = "wǎn"),
            WordChip(id = "u5_s5_p1_q9_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u5_s5_p1_q9_c4", hanzi = "快", pinyin = "kuài"),
            WordChip(id = "u5_s5_p1_q9_c5", hanzi = "睡觉", pinyin = "shuìjiào")
        ),
        correctOrder = listOf("太", "晚", "了", "快", "睡觉"),
        correctAnswer = "太晚了快睡觉"
    ),
    Exercise(
        id = "u5_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kalau lelah istirahat saja ya.",
        audioText = "累了就休息吧。",
        wordChips = listOf(
            WordChip(id = "u5_s5_p1_q10_c1", hanzi = "累", pinyin = "Lèi"),
            WordChip(id = "u5_s5_p1_q10_c2", hanzi = "了", pinyin = "le"),
            WordChip(id = "u5_s5_p1_q10_c3", hanzi = "就", pinyin = "jiù"),
            WordChip(id = "u5_s5_p1_q10_c4", hanzi = "休息", pinyin = "xiūxi"),
            WordChip(id = "u5_s5_p1_q10_c5", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("累", "了", "就", "休息", "吧"),
        correctAnswer = "累了就休息吧"
    )
)

val bab5Stage5Part2Exercises = listOf(
    Exercise(
        id = "u5_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "睡",
        pinyinPrompt = "shuì",
        audioText = "睡",
        options = listOf(
            ExerciseOption(id = "u5_s5_p2_q1_o1", text = "tidur (singkat)", imageRes = R.drawable.art_action_sleep, isCorrect = true),
            ExerciseOption(id = "u5_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidur (singkat)"
    ),
    Exercise(
        id = "u5_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "休息",
        pinyinPrompt = "xiūxi",
        audioText = "休息",
        options = listOf(
            ExerciseOption(id = "u5_s5_p2_q2_o1", text = "istirahat", imageRes = R.drawable.art_action_sleep, isCorrect = true),
            ExerciseOption(id = "u5_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "istirahat"
    ),
    Exercise(
        id = "u5_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s5_p2_mp1", left = "睡", leftPinyin = "shuì", right = "tidur (singkat)"),
            MatchPair(id = "u5_s5_p2_mp2", left = "休息", leftPinyin = "xiūxi", right = "istirahat"),
            MatchPair(id = "u5_s5_p2_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s5_p2_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "睡",
        pinyinPrompt = "shuì",
        audioText = "睡",
        targetWord = "睡",
        correctAnswer = "shui",
        keyboardKeys = listOf("s", "h", "u", "i")
    ),
    Exercise(
        id = "u5_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "休息",
        pinyinPrompt = "xiūxi",
        audioText = "休息",
        targetWord = "休息",
        correctAnswer = "xiuxi",
        keyboardKeys = listOf("x", "i", "u", "x", "i")
    ),
    Exercise(
        id = "u5_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "昨晚 我睡 了 八 个 小时",
        pinyinPrompt = "Zuówǎn wǒshuì le bā gè xiǎoshí",
        audioText = "昨晚我睡了八个小时。",
        options = listOf(
            ExerciseOption(id = "u5_s5_p2_q6_o1", text = "Semalam saya tidur delapan jam.", isCorrect = true),
            ExerciseOption(id = "u5_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Semalam saya tidur delapan jam."
    ),
    Exercise(
        id = "u5_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "工作一 上午 了 休息 一会儿 吧",
        pinyinPrompt = "Gōngzuòyí shàngwǔ le xiūxi yíhuìr ba",
        audioText = "工作一上午了休息一会儿吧。",
        options = listOf(
            ExerciseOption(id = "u5_s5_p2_q7_o1", text = "Sudah bekerja sepanjang pagi, istirahat sebentar yuk.", isCorrect = true),
            ExerciseOption(id = "u5_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sudah bekerja sepanjang pagi, istirahat sebentar yuk."
    ),
    Exercise(
        id = "u5_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Semalam saya tidur delapan jam.\" (arti 睡 = ________)",
        hanziPrompt = "昨晚 我睡 了 八 个 小时",
        pinyinPrompt = "Zuówǎn wǒshuì le bā gè xiǎoshí",
        audioText = "昨晚我睡了八个小时。",
        options = listOf(
            ExerciseOption(id = "u5_s5_p2_q8_o1", text = "tidur (singkat)", isCorrect = true),
            ExerciseOption(id = "u5_s5_p2_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s5_p2_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "tidur (singkat)"
    ),
    Exercise(
        id = "u5_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Semalam saya tidur delapan jam.",
        audioText = "昨晚我睡了八个小时。",
        wordChips = listOf(
            WordChip(id = "u5_s5_p2_q9_c1", hanzi = "昨晚", pinyin = "Zuówǎn"),
            WordChip(id = "u5_s5_p2_q9_c2", hanzi = "我睡", pinyin = "wǒshuì"),
            WordChip(id = "u5_s5_p2_q9_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u5_s5_p2_q9_c4", hanzi = "八", pinyin = "bā"),
            WordChip(id = "u5_s5_p2_q9_c5", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u5_s5_p2_q9_c6", hanzi = "小时", pinyin = "xiǎoshí")
        ),
        correctOrder = listOf("昨晚", "我睡", "了", "八", "个", "小时"),
        correctAnswer = "昨晚我睡了八个小时"
    ),
    Exercise(
        id = "u5_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sudah bekerja sepanjang pagi, istirahat sebentar yuk.",
        audioText = "工作一上午了休息一会儿吧。",
        wordChips = listOf(
            WordChip(id = "u5_s5_p2_q10_c1", hanzi = "工作一", pinyin = "Gōngzuòyí"),
            WordChip(id = "u5_s5_p2_q10_c2", hanzi = "上午", pinyin = "shàngwǔ"),
            WordChip(id = "u5_s5_p2_q10_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u5_s5_p2_q10_c4", hanzi = "休息", pinyin = "xiūxi"),
            WordChip(id = "u5_s5_p2_q10_c5", hanzi = "一会儿", pinyin = "yíhuìr"),
            WordChip(id = "u5_s5_p2_q10_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("工作一", "上午", "了", "休息", "一会儿", "吧"),
        correctAnswer = "工作一上午了休息一会儿吧"
    )
)
