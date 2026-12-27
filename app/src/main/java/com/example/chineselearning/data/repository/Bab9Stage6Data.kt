package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 6: Di Sana & Di Mana
 * Kosakata: 那儿 (nàr), 哪儿 (nǎr)
 */

val bab9Stage6Part1Exercises = listOf(
    Exercise(
        id = "u9_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "那儿",
        pinyinPrompt = "nàr",
        audioText = "那儿",
        options = listOf(
            ExerciseOption(id = "u9_s6_p1_q1_o1", text = "di sana", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u9_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di sana"
    ),
    Exercise(
        id = "u9_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "哪儿",
        pinyinPrompt = "nǎr",
        audioText = "哪儿",
        options = listOf(
            ExerciseOption(id = "u9_s6_p1_q2_o1", text = "di mana", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u9_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di mana"
    ),
    Exercise(
        id = "u9_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s6_p1_mp1", left = "那儿", leftPinyin = "nàr", right = "di sana"),
            MatchPair(id = "u9_s6_p1_mp2", left = "哪儿", leftPinyin = "nǎr", right = "di mana"),
            MatchPair(id = "u9_s6_p1_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s6_p1_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "那儿",
        pinyinPrompt = "nàr",
        audioText = "那儿",
        targetWord = "那儿",
        correctAnswer = "nar",
        keyboardKeys = listOf("n", "a", "r")
    ),
    Exercise(
        id = "u9_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "哪儿",
        pinyinPrompt = "nǎr",
        audioText = "哪儿",
        targetWord = "哪儿",
        correctAnswer = "nar",
        keyboardKeys = listOf("n", "a", "r")
    ),
    Exercise(
        id = "u9_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "车站 就 在 那儿",
        pinyinPrompt = "Chēzhàn jiù zài nàr",
        audioText = "车站就在那儿。",
        options = listOf(
            ExerciseOption(id = "u9_s6_p1_q6_o1", text = "Haltenya tepat di sana.", isCorrect = true),
            ExerciseOption(id = "u9_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Haltenya tepat di sana."
    ),
    Exercise(
        id = "u9_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 洗手间 在 哪儿",
        pinyinPrompt = "Qǐngwèn xǐshǒujiān zài nǎr",
        audioText = "请问洗手间在哪儿。",
        options = listOf(
            ExerciseOption(id = "u9_s6_p1_q7_o1", text = "Permisi, toilet ada di mana?", isCorrect = true),
            ExerciseOption(id = "u9_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, toilet ada di mana?"
    ),
    Exercise(
        id = "u9_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Haltenya tepat di sana.\" (arti 那儿 = ________)",
        hanziPrompt = "车站 就 在 那儿",
        pinyinPrompt = "Chēzhàn jiù zài nàr",
        audioText = "车站就在那儿。",
        options = listOf(
            ExerciseOption(id = "u9_s6_p1_q8_o1", text = "di sana", isCorrect = true),
            ExerciseOption(id = "u9_s6_p1_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s6_p1_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "di sana"
    ),
    Exercise(
        id = "u9_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Haltenya tepat di sana.",
        audioText = "车站就在那儿。",
        wordChips = listOf(
            WordChip(id = "u9_s6_p1_q9_c1", hanzi = "车站", pinyin = "Chēzhàn"),
            WordChip(id = "u9_s6_p1_q9_c2", hanzi = "就", pinyin = "jiù"),
            WordChip(id = "u9_s6_p1_q9_c3", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s6_p1_q9_c4", hanzi = "那儿", pinyin = "nàr")
        ),
        correctOrder = listOf("车站", "就", "在", "那儿"),
        correctAnswer = "车站就在那儿"
    ),
    Exercise(
        id = "u9_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permisi, toilet ada di mana?",
        audioText = "请问洗手间在哪儿。",
        wordChips = listOf(
            WordChip(id = "u9_s6_p1_q10_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u9_s6_p1_q10_c2", hanzi = "洗手间", pinyin = "xǐshǒujiān"),
            WordChip(id = "u9_s6_p1_q10_c3", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s6_p1_q10_c4", hanzi = "哪儿", pinyin = "nǎr")
        ),
        correctOrder = listOf("请问", "洗手间", "在", "哪儿"),
        correctAnswer = "请问洗手间在哪儿"
    )
)

val bab9Stage6Part2Exercises = listOf(
    Exercise(
        id = "u9_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "那儿",
        pinyinPrompt = "nàr",
        audioText = "那儿",
        options = listOf(
            ExerciseOption(id = "u9_s6_p2_q1_o1", text = "di sana", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u9_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di sana"
    ),
    Exercise(
        id = "u9_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "哪儿",
        pinyinPrompt = "nǎr",
        audioText = "哪儿",
        options = listOf(
            ExerciseOption(id = "u9_s6_p2_q2_o1", text = "di mana", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u9_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di mana"
    ),
    Exercise(
        id = "u9_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s6_p2_mp1", left = "那儿", leftPinyin = "nàr", right = "di sana"),
            MatchPair(id = "u9_s6_p2_mp2", left = "哪儿", leftPinyin = "nǎr", right = "di mana"),
            MatchPair(id = "u9_s6_p2_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s6_p2_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "那儿",
        pinyinPrompt = "nàr",
        audioText = "那儿",
        targetWord = "那儿",
        correctAnswer = "nar",
        keyboardKeys = listOf("n", "a", "r")
    ),
    Exercise(
        id = "u9_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "哪儿",
        pinyinPrompt = "nǎr",
        audioText = "哪儿",
        targetWord = "哪儿",
        correctAnswer = "nar",
        keyboardKeys = listOf("n", "a", "r")
    ),
    Exercise(
        id = "u9_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 明天去 那儿 喝 咖啡 吧",
        pinyinPrompt = "Wǒmen míngtiānqù nàr hē kāfēi ba",
        audioText = "我们明天去那儿喝咖啡吧。",
        options = listOf(
            ExerciseOption(id = "u9_s6_p2_q6_o1", text = "Besok kita pergi minum kopi di sana yuk.", isCorrect = true),
            ExerciseOption(id = "u9_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok kita pergi minum kopi di sana yuk."
    ),
    Exercise(
        id = "u9_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 附近 哪儿有 好吃 的 饭店",
        pinyinPrompt = "Qǐngwèn fùjìn nǎryǒu hǎochī de fàndiàn",
        audioText = "请问附近哪儿有好吃的饭店。",
        options = listOf(
            ExerciseOption(id = "u9_s6_p2_q7_o1", text = "Permisi, di sekitar sini mana ada restoran enak?", isCorrect = true),
            ExerciseOption(id = "u9_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, di sekitar sini mana ada restoran enak?"
    ),
    Exercise(
        id = "u9_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Besok kita pergi minum kopi di sana yuk.\" (arti 那儿 = ________)",
        hanziPrompt = "我们 明天去 那儿 喝 咖啡 吧",
        pinyinPrompt = "Wǒmen míngtiānqù nàr hē kāfēi ba",
        audioText = "我们明天去那儿喝咖啡吧。",
        options = listOf(
            ExerciseOption(id = "u9_s6_p2_q8_o1", text = "di sana", isCorrect = true),
            ExerciseOption(id = "u9_s6_p2_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s6_p2_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "di sana"
    ),
    Exercise(
        id = "u9_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Besok kita pergi minum kopi di sana yuk.",
        audioText = "我们明天去那儿喝咖啡吧。",
        wordChips = listOf(
            WordChip(id = "u9_s6_p2_q9_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u9_s6_p2_q9_c2", hanzi = "明天去", pinyin = "míngtiānqù"),
            WordChip(id = "u9_s6_p2_q9_c3", hanzi = "那儿", pinyin = "nàr"),
            WordChip(id = "u9_s6_p2_q9_c4", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u9_s6_p2_q9_c5", hanzi = "咖啡", pinyin = "kāfēi"),
            WordChip(id = "u9_s6_p2_q9_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("我们", "明天去", "那儿", "喝", "咖啡", "吧"),
        correctAnswer = "我们明天去那儿喝咖啡吧"
    ),
    Exercise(
        id = "u9_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permisi, di sekitar sini mana ada restoran enak?",
        audioText = "请问附近哪儿有好吃的饭店。",
        wordChips = listOf(
            WordChip(id = "u9_s6_p2_q10_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u9_s6_p2_q10_c2", hanzi = "附近", pinyin = "fùjìn"),
            WordChip(id = "u9_s6_p2_q10_c3", hanzi = "哪儿有", pinyin = "nǎryǒu"),
            WordChip(id = "u9_s6_p2_q10_c4", hanzi = "好吃", pinyin = "hǎochī"),
            WordChip(id = "u9_s6_p2_q10_c5", hanzi = "的", pinyin = "de"),
            WordChip(id = "u9_s6_p2_q10_c6", hanzi = "饭店", pinyin = "fàndiàn")
        ),
        correctOrder = listOf("请问", "附近", "哪儿有", "好吃", "的", "饭店"),
        correctAnswer = "请问附近哪儿有好吃的饭店"
    )
)
