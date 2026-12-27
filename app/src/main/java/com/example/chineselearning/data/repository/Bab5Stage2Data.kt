package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 2: Menjelang Siang & Tengah Hari
 * Kosakata: 上午 (shàngwǔ), 中午 (zhōngwǔ)
 */

val bab5Stage2Part1Exercises = listOf(
    Exercise(
        id = "u5_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "上午",
        pinyinPrompt = "shàngwǔ",
        audioText = "上午",
        options = listOf(
            ExerciseOption(id = "u5_s2_p1_q1_o1", text = "pagi menjelang siang", imageRes = R.drawable.art_sun_morning, isCorrect = true),
            ExerciseOption(id = "u5_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pagi menjelang siang"
    ),
    Exercise(
        id = "u5_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "中午",
        pinyinPrompt = "zhōngwǔ",
        audioText = "中午",
        options = listOf(
            ExerciseOption(id = "u5_s2_p1_q2_o1", text = "tengah hari / siang", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u5_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tengah hari / siang"
    ),
    Exercise(
        id = "u5_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s2_p1_mp1", left = "上午", leftPinyin = "shàngwǔ", right = "pagi menjelang siang"),
            MatchPair(id = "u5_s2_p1_mp2", left = "中午", leftPinyin = "zhōngwǔ", right = "tengah hari / siang"),
            MatchPair(id = "u5_s2_p1_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s2_p1_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "上午",
        pinyinPrompt = "shàngwǔ",
        audioText = "上午",
        targetWord = "上午",
        correctAnswer = "shangwu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "u")
    ),
    Exercise(
        id = "u5_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "中午",
        pinyinPrompt = "zhōngwǔ",
        audioText = "中午",
        targetWord = "中午",
        correctAnswer = "zhongwu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "u")
    ),
    Exercise(
        id = "u5_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "上午 我 有 汉语课",
        pinyinPrompt = "Shàngwǔ wǒ yǒu Hànyǔkè",
        audioText = "上午我有汉语课。",
        options = listOf(
            ExerciseOption(id = "u5_s2_p1_q6_o1", text = "Pagi menjelang siang saya ada kelas Mandarin.", isCorrect = true),
            ExerciseOption(id = "u5_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Pagi menjelang siang saya ada kelas Mandarin."
    ),
    Exercise(
        id = "u5_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "中午 我们 吃 什么",
        pinyinPrompt = "Zhōngwǔ wǒmen chī shénme",
        audioText = "中午我们吃什么。",
        options = listOf(
            ExerciseOption(id = "u5_s2_p1_q7_o1", text = "Siang ini kita makan apa?", isCorrect = true),
            ExerciseOption(id = "u5_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siang ini kita makan apa?"
    ),
    Exercise(
        id = "u5_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Pagi menjelang siang saya ada kelas Mandarin.\" (arti 上午 = ________)",
        hanziPrompt = "上午 我 有 汉语课",
        pinyinPrompt = "Shàngwǔ wǒ yǒu Hànyǔkè",
        audioText = "上午我有汉语课。",
        options = listOf(
            ExerciseOption(id = "u5_s2_p1_q8_o1", text = "pagi menjelang siang", isCorrect = true),
            ExerciseOption(id = "u5_s2_p1_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s2_p1_q8_o4", text = "tengah hari", isCorrect = false)
        ),
        correctAnswer = "pagi menjelang siang"
    ),
    Exercise(
        id = "u5_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Pagi menjelang siang saya ada kelas Mandarin.",
        audioText = "上午我有汉语课。",
        wordChips = listOf(
            WordChip(id = "u5_s2_p1_q9_c1", hanzi = "上午", pinyin = "Shàngwǔ"),
            WordChip(id = "u5_s2_p1_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u5_s2_p1_q9_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u5_s2_p1_q9_c4", hanzi = "汉语课", pinyin = "Hànyǔkè")
        ),
        correctOrder = listOf("上午", "我", "有", "汉语课"),
        correctAnswer = "上午我有汉语课"
    ),
    Exercise(
        id = "u5_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Siang ini kita makan apa?",
        audioText = "中午我们吃什么。",
        wordChips = listOf(
            WordChip(id = "u5_s2_p1_q10_c1", hanzi = "中午", pinyin = "Zhōngwǔ"),
            WordChip(id = "u5_s2_p1_q10_c2", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u5_s2_p1_q10_c3", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u5_s2_p1_q10_c4", hanzi = "什么", pinyin = "shénme")
        ),
        correctOrder = listOf("中午", "我们", "吃", "什么"),
        correctAnswer = "中午我们吃什么"
    )
)

val bab5Stage2Part2Exercises = listOf(
    Exercise(
        id = "u5_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "上午",
        pinyinPrompt = "shàngwǔ",
        audioText = "上午",
        options = listOf(
            ExerciseOption(id = "u5_s2_p2_q1_o1", text = "pagi menjelang siang", imageRes = R.drawable.art_sun_morning, isCorrect = true),
            ExerciseOption(id = "u5_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pagi menjelang siang"
    ),
    Exercise(
        id = "u5_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "中午",
        pinyinPrompt = "zhōngwǔ",
        audioText = "中午",
        options = listOf(
            ExerciseOption(id = "u5_s2_p2_q2_o1", text = "tengah hari / siang", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u5_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tengah hari / siang"
    ),
    Exercise(
        id = "u5_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s2_p2_mp1", left = "上午", leftPinyin = "shàngwǔ", right = "pagi menjelang siang"),
            MatchPair(id = "u5_s2_p2_mp2", left = "中午", leftPinyin = "zhōngwǔ", right = "tengah hari / siang"),
            MatchPair(id = "u5_s2_p2_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s2_p2_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "上午",
        pinyinPrompt = "shàngwǔ",
        audioText = "上午",
        targetWord = "上午",
        correctAnswer = "shangwu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "u")
    ),
    Exercise(
        id = "u5_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "中午",
        pinyinPrompt = "zhōngwǔ",
        audioText = "中午",
        targetWord = "中午",
        correctAnswer = "zhongwu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "u")
    ),
    Exercise(
        id = "u5_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "明天 上午 十 点 我们 开会",
        pinyinPrompt = "Míngtiān shàngwǔ shí diǎn wǒmen kāihuì",
        audioText = "明天上午十点我们开会。",
        options = listOf(
            ExerciseOption(id = "u5_s2_p2_q6_o1", text = "Besok pagi pukul sepuluh kita rapat.", isCorrect = true),
            ExerciseOption(id = "u5_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok pagi pukul sepuluh kita rapat."
    ),
    Exercise(
        id = "u5_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "中午 太阳 很大在 屋里 休息 吧",
        pinyinPrompt = "Zhōngwǔ tàiyáng hěndàzài wūlǐ xiūxi ba",
        audioText = "中午太阳很大在屋里休息吧。",
        options = listOf(
            ExerciseOption(id = "u5_s2_p2_q7_o1", text = "Siang ini matahari terik, istirahat di dalam saja ya.", isCorrect = true),
            ExerciseOption(id = "u5_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siang ini matahari terik, istirahat di dalam saja ya."
    ),
    Exercise(
        id = "u5_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Besok pagi pukul sepuluh kita rapat.\" (arti 上午 = ________)",
        hanziPrompt = "明天 上午 十 点 我们 开会",
        pinyinPrompt = "Míngtiān shàngwǔ shí diǎn wǒmen kāihuì",
        audioText = "明天上午十点我们开会。",
        options = listOf(
            ExerciseOption(id = "u5_s2_p2_q8_o1", text = "pagi menjelang siang", isCorrect = true),
            ExerciseOption(id = "u5_s2_p2_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s2_p2_q8_o4", text = "tengah hari", isCorrect = false)
        ),
        correctAnswer = "pagi menjelang siang"
    ),
    Exercise(
        id = "u5_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Besok pagi pukul sepuluh kita rapat.",
        audioText = "明天上午十点我们开会。",
        wordChips = listOf(
            WordChip(id = "u5_s2_p2_q9_c1", hanzi = "明天", pinyin = "Míngtiān"),
            WordChip(id = "u5_s2_p2_q9_c2", hanzi = "上午", pinyin = "shàngwǔ"),
            WordChip(id = "u5_s2_p2_q9_c3", hanzi = "十", pinyin = "shí"),
            WordChip(id = "u5_s2_p2_q9_c4", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u5_s2_p2_q9_c5", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u5_s2_p2_q9_c6", hanzi = "开会", pinyin = "kāihuì")
        ),
        correctOrder = listOf("明天", "上午", "十", "点", "我们", "开会"),
        correctAnswer = "明天上午十点我们开会"
    ),
    Exercise(
        id = "u5_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Siang ini matahari terik, istirahat di dalam saja ya.",
        audioText = "中午太阳很大在屋里休息吧。",
        wordChips = listOf(
            WordChip(id = "u5_s2_p2_q10_c1", hanzi = "中午", pinyin = "Zhōngwǔ"),
            WordChip(id = "u5_s2_p2_q10_c2", hanzi = "太阳", pinyin = "tàiyáng"),
            WordChip(id = "u5_s2_p2_q10_c3", hanzi = "很大在", pinyin = "hěndàzài"),
            WordChip(id = "u5_s2_p2_q10_c4", hanzi = "屋里", pinyin = "wūlǐ"),
            WordChip(id = "u5_s2_p2_q10_c5", hanzi = "休息", pinyin = "xiūxi"),
            WordChip(id = "u5_s2_p2_q10_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("中午", "太阳", "很大在", "屋里", "休息", "吧"),
        correctAnswer = "中午太阳很大在屋里休息吧"
    )
)
