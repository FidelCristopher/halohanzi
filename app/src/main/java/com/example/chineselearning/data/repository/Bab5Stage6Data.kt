package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 6: Sarapan, Makan Siang & Malam
 * Kosakata: 早饭 (zǎofàn), 午饭 (wǔfàn), 晚饭 (wǎnfàn)
 */

val bab5Stage6Part1Exercises = listOf(
    Exercise(
        id = "u5_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "早饭",
        pinyinPrompt = "zǎofàn",
        audioText = "早饭",
        options = listOf(
            ExerciseOption(id = "u5_s6_p1_q1_o1", text = "sarapan", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u5_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sarapan"
    ),
    Exercise(
        id = "u5_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "午饭",
        pinyinPrompt = "wǔfàn",
        audioText = "午饭",
        options = listOf(
            ExerciseOption(id = "u5_s6_p1_q2_o1", text = "makan siang", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u5_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "makan siang"
    ),
    Exercise(
        id = "u5_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s6_p1_mp1", left = "早饭", leftPinyin = "zǎofàn", right = "sarapan"),
            MatchPair(id = "u5_s6_p1_mp2", left = "午饭", leftPinyin = "wǔfàn", right = "makan siang"),
            MatchPair(id = "u5_s6_p1_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s6_p1_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "早饭",
        pinyinPrompt = "zǎofàn",
        audioText = "早饭",
        targetWord = "早饭",
        correctAnswer = "zaofan",
        keyboardKeys = listOf("z", "a", "o", "f", "a", "n")
    ),
    Exercise(
        id = "u5_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "午饭",
        pinyinPrompt = "wǔfàn",
        audioText = "午饭",
        targetWord = "午饭",
        correctAnswer = "wufan",
        keyboardKeys = listOf("w", "u", "f", "a", "n")
    ),
    Exercise(
        id = "u5_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 吃 早饭 了 吗",
        pinyinPrompt = "Nǐ chī zǎofàn le ma",
        audioText = "你吃早饭了吗。",
        options = listOf(
            ExerciseOption(id = "u5_s6_p1_q6_o1", text = "Kamu sudah sarapan?", isCorrect = true),
            ExerciseOption(id = "u5_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu sudah sarapan?"
    ),
    Exercise(
        id = "u5_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "晚饭 我 在 家 吃",
        pinyinPrompt = "Wǎnfàn wǒ zài jiā chī",
        audioText = "晚饭我在家吃。",
        options = listOf(
            ExerciseOption(id = "u5_s6_p1_q7_o1", text = "Makan malam saya makan di rumah.", isCorrect = true),
            ExerciseOption(id = "u5_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Makan malam saya makan di rumah."
    ),
    Exercise(
        id = "u5_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kamu sudah sarapan?\" (arti 早饭 = ________)",
        hanziPrompt = "你 吃 早饭 了 吗",
        pinyinPrompt = "Nǐ chī zǎofàn le ma",
        audioText = "你吃早饭了吗。",
        options = listOf(
            ExerciseOption(id = "u5_s6_p1_q8_o1", text = "sarapan", isCorrect = true),
            ExerciseOption(id = "u5_s6_p1_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s6_p1_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "sarapan"
    ),
    Exercise(
        id = "u5_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kamu sudah sarapan?",
        audioText = "你吃早饭了吗。",
        wordChips = listOf(
            WordChip(id = "u5_s6_p1_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u5_s6_p1_q9_c2", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u5_s6_p1_q9_c3", hanzi = "早饭", pinyin = "zǎofàn"),
            WordChip(id = "u5_s6_p1_q9_c4", hanzi = "了", pinyin = "le"),
            WordChip(id = "u5_s6_p1_q9_c5", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("你", "吃", "早饭", "了", "吗"),
        correctAnswer = "你吃早饭了吗"
    ),
    Exercise(
        id = "u5_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Makan malam saya makan di rumah.",
        audioText = "晚饭我在家吃。",
        wordChips = listOf(
            WordChip(id = "u5_s6_p1_q10_c1", hanzi = "晚饭", pinyin = "Wǎnfàn"),
            WordChip(id = "u5_s6_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u5_s6_p1_q10_c3", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u5_s6_p1_q10_c4", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u5_s6_p1_q10_c5", hanzi = "吃", pinyin = "chī")
        ),
        correctOrder = listOf("晚饭", "我", "在", "家", "吃"),
        correctAnswer = "晚饭我在家吃"
    )
)

val bab5Stage6Part2Exercises = listOf(
    Exercise(
        id = "u5_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "午饭",
        pinyinPrompt = "wǔfàn",
        audioText = "午饭",
        options = listOf(
            ExerciseOption(id = "u5_s6_p2_q1_o1", text = "makan siang", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u5_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "makan siang"
    ),
    Exercise(
        id = "u5_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "晚饭",
        pinyinPrompt = "wǎnfàn",
        audioText = "晚饭",
        options = listOf(
            ExerciseOption(id = "u5_s6_p2_q2_o1", text = "makan malam", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u5_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "makan malam"
    ),
    Exercise(
        id = "u5_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s6_p2_mp1", left = "午饭", leftPinyin = "wǔfàn", right = "makan siang"),
            MatchPair(id = "u5_s6_p2_mp2", left = "晚饭", leftPinyin = "wǎnfàn", right = "makan malam"),
            MatchPair(id = "u5_s6_p2_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s6_p2_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "午饭",
        pinyinPrompt = "wǔfàn",
        audioText = "午饭",
        targetWord = "午饭",
        correctAnswer = "wufan",
        keyboardKeys = listOf("w", "u", "f", "a", "n")
    ),
    Exercise(
        id = "u5_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "晚饭",
        pinyinPrompt = "wǎnfàn",
        audioText = "晚饭",
        targetWord = "晚饭",
        correctAnswer = "wanfan",
        keyboardKeys = listOf("w", "a", "n", "f", "a", "n")
    ),
    Exercise(
        id = "u5_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "中午 我和 同学 一起 吃 午饭",
        pinyinPrompt = "Zhōngwǔ wǒhé tóngxué yìqǐ chī wǔfàn",
        audioText = "中午我和同学一起吃午饭。",
        options = listOf(
            ExerciseOption(id = "u5_s6_p2_q6_o1", text = "Siang ini saya makan siang bersama teman sekelas.", isCorrect = true),
            ExerciseOption(id = "u5_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siang ini saya makan siang bersama teman sekelas."
    ),
    Exercise(
        id = "u5_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "早饭吃 面包 喝 牛奶 很 方便",
        pinyinPrompt = "Zǎofànchī miànbāo hē niúnǎi hěn fāngbiàn",
        audioText = "早饭吃面包喝牛奶很方便。",
        options = listOf(
            ExerciseOption(id = "u5_s6_p2_q7_o1", text = "Sarapan makan roti dan minum susu sangat praktis.", isCorrect = true),
            ExerciseOption(id = "u5_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sarapan makan roti dan minum susu sangat praktis."
    ),
    Exercise(
        id = "u5_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Siang ini saya makan siang bersama teman sekelas.\" (arti 午饭 = ________)",
        hanziPrompt = "中午 我和 同学 一起 吃 午饭",
        pinyinPrompt = "Zhōngwǔ wǒhé tóngxué yìqǐ chī wǔfàn",
        audioText = "中午我和同学一起吃午饭。",
        options = listOf(
            ExerciseOption(id = "u5_s6_p2_q8_o1", text = "makan siang", isCorrect = true),
            ExerciseOption(id = "u5_s6_p2_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s6_p2_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "makan siang"
    ),
    Exercise(
        id = "u5_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Siang ini saya makan siang bersama teman sekelas.",
        audioText = "中午我和同学一起吃午饭。",
        wordChips = listOf(
            WordChip(id = "u5_s6_p2_q9_c1", hanzi = "中午", pinyin = "Zhōngwǔ"),
            WordChip(id = "u5_s6_p2_q9_c2", hanzi = "我和", pinyin = "wǒhé"),
            WordChip(id = "u5_s6_p2_q9_c3", hanzi = "同学", pinyin = "tóngxué"),
            WordChip(id = "u5_s6_p2_q9_c4", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u5_s6_p2_q9_c5", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u5_s6_p2_q9_c6", hanzi = "午饭", pinyin = "wǔfàn")
        ),
        correctOrder = listOf("中午", "我和", "同学", "一起", "吃", "午饭"),
        correctAnswer = "中午我和同学一起吃午饭"
    ),
    Exercise(
        id = "u5_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sarapan makan roti dan minum susu sangat praktis.",
        audioText = "早饭吃面包喝牛奶很方便。",
        wordChips = listOf(
            WordChip(id = "u5_s6_p2_q10_c1", hanzi = "早饭吃", pinyin = "Zǎofànchī"),
            WordChip(id = "u5_s6_p2_q10_c2", hanzi = "面包", pinyin = "miànbāo"),
            WordChip(id = "u5_s6_p2_q10_c3", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u5_s6_p2_q10_c4", hanzi = "牛奶", pinyin = "niúnǎi"),
            WordChip(id = "u5_s6_p2_q10_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u5_s6_p2_q10_c6", hanzi = "方便", pinyin = "fāngbiàn")
        ),
        correctOrder = listOf("早饭吃", "面包", "喝", "牛奶", "很", "方便"),
        correctAnswer = "早饭吃面包喝牛奶很方便"
    )
)
