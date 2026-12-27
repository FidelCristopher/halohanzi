package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 2: Bermain & Seru
 * Kosakata: 玩 (wán), 好玩儿 (hǎowánr)
 */

val bab14Stage2Part1Exercises = listOf(
    Exercise(
        id = "u14_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "玩",
        pinyinPrompt = "wán",
        audioText = "玩",
        options = listOf(
            ExerciseOption(id = "u14_s2_p1_q1_o1", text = "bermain / jalan-jalan", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u14_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bermain / jalan-jalan"
    ),
    Exercise(
        id = "u14_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "好玩儿",
        pinyinPrompt = "hǎowánr",
        audioText = "好玩儿",
        options = listOf(
            ExerciseOption(id = "u14_s2_p1_q2_o1", text = "seru / menyenangkan", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u14_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "seru / menyenangkan"
    ),
    Exercise(
        id = "u14_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s2_p1_mp1", left = "玩", leftPinyin = "wán", right = "bermain / jalan-jalan"),
            MatchPair(id = "u14_s2_p1_mp2", left = "好玩儿", leftPinyin = "hǎowánr", right = "seru / menyenangkan"),
            MatchPair(id = "u14_s2_p1_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s2_p1_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "玩",
        pinyinPrompt = "wán",
        audioText = "玩",
        targetWord = "玩",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n")
    ),
    Exercise(
        id = "u14_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "好玩儿",
        pinyinPrompt = "hǎowánr",
        audioText = "好玩儿",
        targetWord = "好玩儿",
        correctAnswer = "haowanr",
        keyboardKeys = listOf("h", "a", "o", "w", "a", "n", "r")
    ),
    Exercise(
        id = "u14_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末 去 公园 玩",
        pinyinPrompt = "Zhōumò qù gōngyuán wán",
        audioText = "周末去公园玩。",
        options = listOf(
            ExerciseOption(id = "u14_s2_p1_q6_o1", text = "Akhir pekan pergi main ke taman.", isCorrect = true),
            ExerciseOption(id = "u14_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan pergi main ke taman."
    ),
    Exercise(
        id = "u14_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 个 游戏 真 好玩儿",
        pinyinPrompt = "Zhè gè yóuxì zhēn hǎowánr",
        audioText = "这个游戏真好玩儿。",
        options = listOf(
            ExerciseOption(id = "u14_s2_p1_q7_o1", text = "Permainan ini benar-benar seru.", isCorrect = true),
            ExerciseOption(id = "u14_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permainan ini benar-benar seru."
    ),
    Exercise(
        id = "u14_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Akhir pekan pergi main ke taman.\" (arti 玩 = ________)",
        hanziPrompt = "周末 去 公园 玩",
        pinyinPrompt = "Zhōumò qù gōngyuán wán",
        audioText = "周末去公园玩。",
        options = listOf(
            ExerciseOption(id = "u14_s2_p1_q8_o1", text = "bermain", isCorrect = true),
            ExerciseOption(id = "u14_s2_p1_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s2_p1_q8_o4", text = "seru", isCorrect = false)
        ),
        correctAnswer = "bermain"
    ),
    Exercise(
        id = "u14_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Akhir pekan pergi main ke taman.",
        audioText = "周末去公园玩。",
        wordChips = listOf(
            WordChip(id = "u14_s2_p1_q9_c1", hanzi = "周末", pinyin = "Zhōumò"),
            WordChip(id = "u14_s2_p1_q9_c2", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u14_s2_p1_q9_c3", hanzi = "公园", pinyin = "gōngyuán"),
            WordChip(id = "u14_s2_p1_q9_c4", hanzi = "玩", pinyin = "wán")
        ),
        correctOrder = listOf("周末", "去", "公园", "玩"),
        correctAnswer = "周末去公园玩"
    ),
    Exercise(
        id = "u14_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permainan ini benar-benar seru.",
        audioText = "这个游戏真好玩儿。",
        wordChips = listOf(
            WordChip(id = "u14_s2_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u14_s2_p1_q10_c2", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u14_s2_p1_q10_c3", hanzi = "游戏", pinyin = "yóuxì"),
            WordChip(id = "u14_s2_p1_q10_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u14_s2_p1_q10_c5", hanzi = "好玩儿", pinyin = "hǎowánr")
        ),
        correctOrder = listOf("这", "个", "游戏", "真", "好玩儿"),
        correctAnswer = "这个游戏真好玩儿"
    )
)

val bab14Stage2Part2Exercises = listOf(
    Exercise(
        id = "u14_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "玩",
        pinyinPrompt = "wán",
        audioText = "玩",
        options = listOf(
            ExerciseOption(id = "u14_s2_p2_q1_o1", text = "bermain / jalan-jalan", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u14_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bermain / jalan-jalan"
    ),
    Exercise(
        id = "u14_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "好玩儿",
        pinyinPrompt = "hǎowánr",
        audioText = "好玩儿",
        options = listOf(
            ExerciseOption(id = "u14_s2_p2_q2_o1", text = "seru / menyenangkan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u14_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "seru / menyenangkan"
    ),
    Exercise(
        id = "u14_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s2_p2_mp1", left = "玩", leftPinyin = "wán", right = "bermain / jalan-jalan"),
            MatchPair(id = "u14_s2_p2_mp2", left = "好玩儿", leftPinyin = "hǎowánr", right = "seru / menyenangkan"),
            MatchPair(id = "u14_s2_p2_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s2_p2_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "玩",
        pinyinPrompt = "wán",
        audioText = "玩",
        targetWord = "玩",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n")
    ),
    Exercise(
        id = "u14_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "好玩儿",
        pinyinPrompt = "hǎowánr",
        audioText = "好玩儿",
        targetWord = "好玩儿",
        correctAnswer = "haowanr",
        keyboardKeys = listOf("h", "a", "o", "w", "a", "n", "r")
    ),
    Exercise(
        id = "u14_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "朋友们 一起去 海边 玩得 很 开心",
        pinyinPrompt = "Péngyoumen yìqǐqù hǎibiān wánde hěn kāixīn",
        audioText = "朋友们一起去海边玩得很开心。",
        options = listOf(
            ExerciseOption(id = "u14_s2_p2_q6_o1", text = "Teman-teman bermain bersama di pantai dengan sangat gembira.", isCorrect = true),
            ExerciseOption(id = "u14_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Teman-teman bermain bersama di pantai dengan sangat gembira."
    ),
    Exercise(
        id = "u14_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "听说 那 座 游乐园 非常 好玩儿",
        pinyinPrompt = "Tīngshuō nà zuò yóulèyuán fēicháng hǎowánr",
        audioText = "听说那座游乐园非常好玩儿。",
        options = listOf(
            ExerciseOption(id = "u14_s2_p2_q7_o1", text = "Kabarnya taman hiburan itu sangat seru.", isCorrect = true),
            ExerciseOption(id = "u14_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kabarnya taman hiburan itu sangat seru."
    ),
    Exercise(
        id = "u14_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Teman-teman bermain bersama di pantai dengan sangat gembira.\" (arti 玩 = ________)",
        hanziPrompt = "朋友们 一起去 海边 玩得 很 开心",
        pinyinPrompt = "Péngyoumen yìqǐqù hǎibiān wánde hěn kāixīn",
        audioText = "朋友们一起去海边玩得很开心。",
        options = listOf(
            ExerciseOption(id = "u14_s2_p2_q8_o1", text = "bermain", isCorrect = true),
            ExerciseOption(id = "u14_s2_p2_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s2_p2_q8_o4", text = "seru", isCorrect = false)
        ),
        correctAnswer = "bermain"
    ),
    Exercise(
        id = "u14_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Teman-teman bermain bersama di pantai dengan sangat gembira.",
        audioText = "朋友们一起去海边玩得很开心。",
        wordChips = listOf(
            WordChip(id = "u14_s2_p2_q9_c1", hanzi = "朋友们", pinyin = "Péngyoumen"),
            WordChip(id = "u14_s2_p2_q9_c2", hanzi = "一起去", pinyin = "yìqǐqù"),
            WordChip(id = "u14_s2_p2_q9_c3", hanzi = "海边", pinyin = "hǎibiān"),
            WordChip(id = "u14_s2_p2_q9_c4", hanzi = "玩得", pinyin = "wánde"),
            WordChip(id = "u14_s2_p2_q9_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u14_s2_p2_q9_c6", hanzi = "开心", pinyin = "kāixīn")
        ),
        correctOrder = listOf("朋友们", "一起去", "海边", "玩得", "很", "开心"),
        correctAnswer = "朋友们一起去海边玩得很开心"
    ),
    Exercise(
        id = "u14_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kabarnya taman hiburan itu sangat seru.",
        audioText = "听说那座游乐园非常好玩儿。",
        wordChips = listOf(
            WordChip(id = "u14_s2_p2_q10_c1", hanzi = "听说", pinyin = "Tīngshuō"),
            WordChip(id = "u14_s2_p2_q10_c2", hanzi = "那", pinyin = "nà"),
            WordChip(id = "u14_s2_p2_q10_c3", hanzi = "座", pinyin = "zuò"),
            WordChip(id = "u14_s2_p2_q10_c4", hanzi = "游乐园", pinyin = "yóulèyuán"),
            WordChip(id = "u14_s2_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u14_s2_p2_q10_c6", hanzi = "好玩儿", pinyin = "hǎowánr")
        ),
        correctOrder = listOf("听说", "那", "座", "游乐园", "非常", "好玩儿"),
        correctAnswer = "听说那座游乐园非常好玩儿"
    )
)
