package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 4: Memasak, Bakpao & Pangsit
 * Kosakata: 做饭 (zuò fàn), 包子 (bāozi), 饺子 (jiǎozi)
 */

val bab7Stage4Part1Exercises = listOf(
    Exercise(
        id = "u7_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "做饭",
        pinyinPrompt = "zuò fàn",
        audioText = "做饭",
        options = listOf(
            ExerciseOption(id = "u7_s4_p1_q1_o1", text = "memasak", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "memasak"
    ),
    Exercise(
        id = "u7_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "包子",
        pinyinPrompt = "bāozi",
        audioText = "包子",
        options = listOf(
            ExerciseOption(id = "u7_s4_p1_q2_o1", text = "bakpao", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bakpao"
    ),
    Exercise(
        id = "u7_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s4_p1_mp1", left = "做饭", leftPinyin = "zuò fàn", right = "memasak"),
            MatchPair(id = "u7_s4_p1_mp2", left = "包子", leftPinyin = "bāozi", right = "bakpao"),
            MatchPair(id = "u7_s4_p1_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s4_p1_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "做饭",
        pinyinPrompt = "zuò fàn",
        audioText = "做饭",
        targetWord = "做饭",
        correctAnswer = "zuofan",
        keyboardKeys = listOf("z", "u", "o", "f", "a", "n")
    ),
    Exercise(
        id = "u7_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "包子",
        pinyinPrompt = "bāozi",
        audioText = "包子",
        targetWord = "包子",
        correctAnswer = "baozi",
        keyboardKeys = listOf("b", "a", "o", "z", "i")
    ),
    Exercise(
        id = "u7_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "爸爸 很 会 做饭",
        pinyinPrompt = "Bàba hěn huì zuòfàn",
        audioText = "爸爸很会做饭。",
        options = listOf(
            ExerciseOption(id = "u7_s4_p1_q6_o1", text = "Ayah sangat pandai memasak.", isCorrect = true),
            ExerciseOption(id = "u7_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ayah sangat pandai memasak."
    ),
    Exercise(
        id = "u7_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "早饭 吃 两 个 包子",
        pinyinPrompt = "Zǎofàn chī liǎng gè bāozi",
        audioText = "早饭吃两个包子。",
        options = listOf(
            ExerciseOption(id = "u7_s4_p1_q7_o1", text = "Sarapan makan dua buah bakpao.", isCorrect = true),
            ExerciseOption(id = "u7_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sarapan makan dua buah bakpao."
    ),
    Exercise(
        id = "u7_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ayah sangat pandai memasak.\" (arti 做饭 = ________)",
        hanziPrompt = "爸爸 很 会 做饭",
        pinyinPrompt = "Bàba hěn huì zuòfàn",
        audioText = "爸爸很会做饭。",
        options = listOf(
            ExerciseOption(id = "u7_s4_p1_q8_o1", text = "memasak", isCorrect = true),
            ExerciseOption(id = "u7_s4_p1_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s4_p1_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "memasak"
    ),
    Exercise(
        id = "u7_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ayah sangat pandai memasak.",
        audioText = "爸爸很会做饭。",
        wordChips = listOf(
            WordChip(id = "u7_s4_p1_q9_c1", hanzi = "爸爸", pinyin = "Bàba"),
            WordChip(id = "u7_s4_p1_q9_c2", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u7_s4_p1_q9_c3", hanzi = "会", pinyin = "huì"),
            WordChip(id = "u7_s4_p1_q9_c4", hanzi = "做饭", pinyin = "zuòfàn")
        ),
        correctOrder = listOf("爸爸", "很", "会", "做饭"),
        correctAnswer = "爸爸很会做饭"
    ),
    Exercise(
        id = "u7_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sarapan makan dua buah bakpao.",
        audioText = "早饭吃两个包子。",
        wordChips = listOf(
            WordChip(id = "u7_s4_p1_q10_c1", hanzi = "早饭", pinyin = "Zǎofàn"),
            WordChip(id = "u7_s4_p1_q10_c2", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u7_s4_p1_q10_c3", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u7_s4_p1_q10_c4", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u7_s4_p1_q10_c5", hanzi = "包子", pinyin = "bāozi")
        ),
        correctOrder = listOf("早饭", "吃", "两", "个", "包子"),
        correctAnswer = "早饭吃两个包子"
    )
)

val bab7Stage4Part2Exercises = listOf(
    Exercise(
        id = "u7_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "包子",
        pinyinPrompt = "bāozi",
        audioText = "包子",
        options = listOf(
            ExerciseOption(id = "u7_s4_p2_q1_o1", text = "bakpao", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bakpao"
    ),
    Exercise(
        id = "u7_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "饺子",
        pinyinPrompt = "jiǎozi",
        audioText = "饺子",
        options = listOf(
            ExerciseOption(id = "u7_s4_p2_q2_o1", text = "pangsit / jiaozi", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pangsit / jiaozi"
    ),
    Exercise(
        id = "u7_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s4_p2_mp1", left = "包子", leftPinyin = "bāozi", right = "bakpao"),
            MatchPair(id = "u7_s4_p2_mp2", left = "饺子", leftPinyin = "jiǎozi", right = "pangsit / jiaozi"),
            MatchPair(id = "u7_s4_p2_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s4_p2_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "包子",
        pinyinPrompt = "bāozi",
        audioText = "包子",
        targetWord = "包子",
        correctAnswer = "baozi",
        keyboardKeys = listOf("b", "a", "o", "z", "i")
    ),
    Exercise(
        id = "u7_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "饺子",
        pinyinPrompt = "jiǎozi",
        audioText = "饺子",
        targetWord = "饺子",
        correctAnswer = "jiaozi",
        keyboardKeys = listOf("j", "i", "a", "o", "z", "i")
    ),
    Exercise(
        id = "u7_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "过年时 全家 一起包 饺子 很 热闹",
        pinyinPrompt = "Guòniánshí quánjiā yìqǐbāo jiǎozi hěn rènao",
        audioText = "过年时全家一起包饺子很热闹。",
        options = listOf(
            ExerciseOption(id = "u7_s4_p2_q6_o1", text = "Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah.", isCorrect = true),
            ExerciseOption(id = "u7_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah."
    ),
    Exercise(
        id = "u7_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末 我 自己 在家 做饭 吃",
        pinyinPrompt = "Zhōumò wǒ zìjǐ zàijiā zuòfàn chī",
        audioText = "周末我自己在家做饭吃。",
        options = listOf(
            ExerciseOption(id = "u7_s4_p2_q7_o1", text = "Akhir pekan saya memasak sendiri di rumah.", isCorrect = true),
            ExerciseOption(id = "u7_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan saya memasak sendiri di rumah."
    ),
    Exercise(
        id = "u7_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah.\" (arti 包子 = ________)",
        hanziPrompt = "过年时 全家 一起包 饺子 很 热闹",
        pinyinPrompt = "Guòniánshí quánjiā yìqǐbāo jiǎozi hěn rènao",
        audioText = "过年时全家一起包饺子很热闹。",
        options = listOf(
            ExerciseOption(id = "u7_s4_p2_q8_o1", text = "bakpao", isCorrect = true),
            ExerciseOption(id = "u7_s4_p2_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s4_p2_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "bakpao"
    ),
    Exercise(
        id = "u7_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah.",
        audioText = "过年时全家一起包饺子很热闹。",
        wordChips = listOf(
            WordChip(id = "u7_s4_p2_q9_c1", hanzi = "过年时", pinyin = "Guòniánshí"),
            WordChip(id = "u7_s4_p2_q9_c2", hanzi = "全家", pinyin = "quánjiā"),
            WordChip(id = "u7_s4_p2_q9_c3", hanzi = "一起包", pinyin = "yìqǐbāo"),
            WordChip(id = "u7_s4_p2_q9_c4", hanzi = "饺子", pinyin = "jiǎozi"),
            WordChip(id = "u7_s4_p2_q9_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u7_s4_p2_q9_c6", hanzi = "热闹", pinyin = "rènao")
        ),
        correctOrder = listOf("过年时", "全家", "一起包", "饺子", "很", "热闹"),
        correctAnswer = "过年时全家一起包饺子很热闹"
    ),
    Exercise(
        id = "u7_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Akhir pekan saya memasak sendiri di rumah.",
        audioText = "周末我自己在家做饭吃。",
        wordChips = listOf(
            WordChip(id = "u7_s4_p2_q10_c1", hanzi = "周末", pinyin = "Zhōumò"),
            WordChip(id = "u7_s4_p2_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u7_s4_p2_q10_c3", hanzi = "自己", pinyin = "zìjǐ"),
            WordChip(id = "u7_s4_p2_q10_c4", hanzi = "在家", pinyin = "zàijiā"),
            WordChip(id = "u7_s4_p2_q10_c5", hanzi = "做饭", pinyin = "zuòfàn"),
            WordChip(id = "u7_s4_p2_q10_c6", hanzi = "吃", pinyin = "chī")
        ),
        correctOrder = listOf("周末", "我", "自己", "在家", "做饭", "吃"),
        correctAnswer = "周末我自己在家做饭吃"
    )
)
