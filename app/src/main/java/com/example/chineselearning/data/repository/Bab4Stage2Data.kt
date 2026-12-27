package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 2: Minggu & Hari Minggu
 * Kosakata: 星期 (xīngqī), 星期天 (xīngqītiān)
 */

val bab4Stage2Part1Exercises = listOf(
    Exercise(
        id = "u4_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "星期",
        pinyinPrompt = "xīngqī",
        audioText = "星期",
        options = listOf(
            ExerciseOption(id = "u4_s2_p1_q1_o1", text = "pekan / hari", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pekan / hari"
    ),
    Exercise(
        id = "u4_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "星期天",
        pinyinPrompt = "xīngqītiān",
        audioText = "星期天",
        options = listOf(
            ExerciseOption(id = "u4_s2_p1_q2_o1", text = "hari Minggu", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u4_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "hari Minggu"
    ),
    Exercise(
        id = "u4_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s2_p1_mp1", left = "星期", leftPinyin = "xīngqī", right = "pekan / hari"),
            MatchPair(id = "u4_s2_p1_mp2", left = "星期天", leftPinyin = "xīngqītiān", right = "hari Minggu"),
            MatchPair(id = "u4_s2_p1_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s2_p1_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "星期",
        pinyinPrompt = "xīngqī",
        audioText = "星期",
        targetWord = "星期",
        correctAnswer = "xingqi",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "i")
    ),
    Exercise(
        id = "u4_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "星期天",
        pinyinPrompt = "xīngqītiān",
        audioText = "星期天",
        targetWord = "星期天",
        correctAnswer = "xingqitian",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "i", "t", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 星期 几 呀",
        pinyinPrompt = "Jīntiān xīngqī jǐ ya",
        audioText = "今天星期几呀。",
        options = listOf(
            ExerciseOption(id = "u4_s2_p1_q6_o1", text = "Hari ini hari apa ya?", isCorrect = true),
            ExerciseOption(id = "u4_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini hari apa ya?"
    ),
    Exercise(
        id = "u4_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "星期天 我 休息 一天",
        pinyinPrompt = "Xīngqītiān wǒ xiūxi yìtiān",
        audioText = "星期天我休息一天。",
        options = listOf(
            ExerciseOption(id = "u4_s2_p1_q7_o1", text = "Hari Minggu saya istirahat seharian.", isCorrect = true),
            ExerciseOption(id = "u4_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari Minggu saya istirahat seharian."
    ),
    Exercise(
        id = "u4_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Hari ini hari apa ya?\" (arti 星期 = ________)",
        hanziPrompt = "今天 星期 几 呀",
        pinyinPrompt = "Jīntiān xīngqī jǐ ya",
        audioText = "今天星期几呀。",
        options = listOf(
            ExerciseOption(id = "u4_s2_p1_q8_o1", text = "pekan", isCorrect = true),
            ExerciseOption(id = "u4_s2_p1_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s2_p1_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "pekan"
    ),
    Exercise(
        id = "u4_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Hari ini hari apa ya?",
        audioText = "今天星期几呀。",
        wordChips = listOf(
            WordChip(id = "u4_s2_p1_q9_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u4_s2_p1_q9_c2", hanzi = "星期", pinyin = "xīngqī"),
            WordChip(id = "u4_s2_p1_q9_c3", hanzi = "几", pinyin = "jǐ"),
            WordChip(id = "u4_s2_p1_q9_c4", hanzi = "呀", pinyin = "ya")
        ),
        correctOrder = listOf("今天", "星期", "几", "呀"),
        correctAnswer = "今天星期几呀"
    ),
    Exercise(
        id = "u4_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari Minggu saya istirahat seharian.",
        audioText = "星期天我休息一天。",
        wordChips = listOf(
            WordChip(id = "u4_s2_p1_q10_c1", hanzi = "星期天", pinyin = "Xīngqītiān"),
            WordChip(id = "u4_s2_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u4_s2_p1_q10_c3", hanzi = "休息", pinyin = "xiūxi"),
            WordChip(id = "u4_s2_p1_q10_c4", hanzi = "一天", pinyin = "yìtiān")
        ),
        correctOrder = listOf("星期天", "我", "休息", "一天"),
        correctAnswer = "星期天我休息一天"
    )
)

val bab4Stage2Part2Exercises = listOf(
    Exercise(
        id = "u4_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "星期",
        pinyinPrompt = "xīngqī",
        audioText = "星期",
        options = listOf(
            ExerciseOption(id = "u4_s2_p2_q1_o1", text = "pekan / hari", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pekan / hari"
    ),
    Exercise(
        id = "u4_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "星期天",
        pinyinPrompt = "xīngqītiān",
        audioText = "星期天",
        options = listOf(
            ExerciseOption(id = "u4_s2_p2_q2_o1", text = "hari Minggu", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u4_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "hari Minggu"
    ),
    Exercise(
        id = "u4_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s2_p2_mp1", left = "星期", leftPinyin = "xīngqī", right = "pekan / hari"),
            MatchPair(id = "u4_s2_p2_mp2", left = "星期天", leftPinyin = "xīngqītiān", right = "hari Minggu"),
            MatchPair(id = "u4_s2_p2_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s2_p2_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "星期",
        pinyinPrompt = "xīngqī",
        audioText = "星期",
        targetWord = "星期",
        correctAnswer = "xingqi",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "i")
    ),
    Exercise(
        id = "u4_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "星期天",
        pinyinPrompt = "xīngqītiān",
        audioText = "星期天",
        targetWord = "星期天",
        correctAnswer = "xingqitian",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "i", "t", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下个 星期 三 我们 有 考试",
        pinyinPrompt = "Xiàgè xīngqī sān wǒmen yǒu kǎoshì",
        audioText = "下个星期三我们有考试。",
        options = listOf(
            ExerciseOption(id = "u4_s2_p2_q6_o1", text = "Hari Rabu pekan depan kami ada ujian.", isCorrect = true),
            ExerciseOption(id = "u4_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari Rabu pekan depan kami ada ujian."
    ),
    Exercise(
        id = "u4_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "星期天 我 想 去 公园 散步",
        pinyinPrompt = "Xīngqītiān wǒ xiǎng qù gōngyuán sànbù",
        audioText = "星期天我想去公园散步。",
        options = listOf(
            ExerciseOption(id = "u4_s2_p2_q7_o1", text = "Hari Minggu saya ingin jalan santai di taman.", isCorrect = true),
            ExerciseOption(id = "u4_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari Minggu saya ingin jalan santai di taman."
    ),
    Exercise(
        id = "u4_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Hari Rabu pekan depan kami ada ujian.\" (arti 星期 = ________)",
        hanziPrompt = "下个 星期 三 我们 有 考试",
        pinyinPrompt = "Xiàgè xīngqī sān wǒmen yǒu kǎoshì",
        audioText = "下个星期三我们有考试。",
        options = listOf(
            ExerciseOption(id = "u4_s2_p2_q8_o1", text = "pekan", isCorrect = true),
            ExerciseOption(id = "u4_s2_p2_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s2_p2_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "pekan"
    ),
    Exercise(
        id = "u4_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Hari Rabu pekan depan kami ada ujian.",
        audioText = "下个星期三我们有考试。",
        wordChips = listOf(
            WordChip(id = "u4_s2_p2_q9_c1", hanzi = "下个", pinyin = "Xiàgè"),
            WordChip(id = "u4_s2_p2_q9_c2", hanzi = "星期", pinyin = "xīngqī"),
            WordChip(id = "u4_s2_p2_q9_c3", hanzi = "三", pinyin = "sān"),
            WordChip(id = "u4_s2_p2_q9_c4", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u4_s2_p2_q9_c5", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u4_s2_p2_q9_c6", hanzi = "考试", pinyin = "kǎoshì")
        ),
        correctOrder = listOf("下个", "星期", "三", "我们", "有", "考试"),
        correctAnswer = "下个星期三我们有考试"
    ),
    Exercise(
        id = "u4_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari Minggu saya ingin jalan santai di taman.",
        audioText = "星期天我想去公园散步。",
        wordChips = listOf(
            WordChip(id = "u4_s2_p2_q10_c1", hanzi = "星期天", pinyin = "Xīngqītiān"),
            WordChip(id = "u4_s2_p2_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u4_s2_p2_q10_c3", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u4_s2_p2_q10_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u4_s2_p2_q10_c5", hanzi = "公园", pinyin = "gōngyuán"),
            WordChip(id = "u4_s2_p2_q10_c6", hanzi = "散步", pinyin = "sànbù")
        ),
        correctOrder = listOf("星期天", "我", "想", "去", "公园", "散步"),
        correctAnswer = "星期天我想去公园散步"
    )
)
