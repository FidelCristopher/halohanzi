package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 7: Enak, Restoran & Makan
 * Kosakata: 好吃 (hǎochī), 饭店 (fàndiàn), 饭 (fàn)
 */

val bab7Stage7Part1Exercises = listOf(
    Exercise(
        id = "u7_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "好吃",
        pinyinPrompt = "hǎochī",
        audioText = "好吃",
        options = listOf(
            ExerciseOption(id = "u7_s7_p1_q1_o1", text = "enak / lezat", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "enak / lezat"
    ),
    Exercise(
        id = "u7_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "饭店",
        pinyinPrompt = "fàndiàn",
        audioText = "饭店",
        options = listOf(
            ExerciseOption(id = "u7_s7_p1_q2_o1", text = "restoran", imageRes = R.drawable.art_food_restaurant, isCorrect = true),
            ExerciseOption(id = "u7_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "restoran"
    ),
    Exercise(
        id = "u7_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s7_p1_mp1", left = "好吃", leftPinyin = "hǎochī", right = "enak / lezat"),
            MatchPair(id = "u7_s7_p1_mp2", left = "饭店", leftPinyin = "fàndiàn", right = "restoran"),
            MatchPair(id = "u7_s7_p1_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s7_p1_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "好吃",
        pinyinPrompt = "hǎochī",
        audioText = "好吃",
        targetWord = "好吃",
        correctAnswer = "haochi",
        keyboardKeys = listOf("h", "a", "o", "c", "h", "i")
    ),
    Exercise(
        id = "u7_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "饭店",
        pinyinPrompt = "fàndiàn",
        audioText = "饭店",
        targetWord = "饭店",
        correctAnswer = "fandian",
        keyboardKeys = listOf("f", "a", "n", "d", "i", "a", "n")
    ),
    Exercise(
        id = "u7_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 道 菜 真 好吃",
        pinyinPrompt = "Zhè dào cài zhēn hǎochī",
        audioText = "这道菜真好吃。",
        options = listOf(
            ExerciseOption(id = "u7_s7_p1_q6_o1", text = "Hidangan ini benar-benar enak.", isCorrect = true),
            ExerciseOption(id = "u7_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hidangan ini benar-benar enak."
    ),
    Exercise(
        id = "u7_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 去 饭店 吃饭",
        pinyinPrompt = "Wǒmen qù fàndiàn chīfàn",
        audioText = "我们去饭店吃饭。",
        options = listOf(
            ExerciseOption(id = "u7_s7_p1_q7_o1", text = "Kita pergi makan di restoran.", isCorrect = true),
            ExerciseOption(id = "u7_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kita pergi makan di restoran."
    ),
    Exercise(
        id = "u7_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Hidangan ini benar-benar enak.\" (arti 好吃 = ________)",
        hanziPrompt = "这 道 菜 真 好吃",
        pinyinPrompt = "Zhè dào cài zhēn hǎochī",
        audioText = "这道菜真好吃。",
        options = listOf(
            ExerciseOption(id = "u7_s7_p1_q8_o1", text = "enak", isCorrect = true),
            ExerciseOption(id = "u7_s7_p1_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s7_p1_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "enak"
    ),
    Exercise(
        id = "u7_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Hidangan ini benar-benar enak.",
        audioText = "这道菜真好吃。",
        wordChips = listOf(
            WordChip(id = "u7_s7_p1_q9_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u7_s7_p1_q9_c2", hanzi = "道", pinyin = "dào"),
            WordChip(id = "u7_s7_p1_q9_c3", hanzi = "菜", pinyin = "cài"),
            WordChip(id = "u7_s7_p1_q9_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u7_s7_p1_q9_c5", hanzi = "好吃", pinyin = "hǎochī")
        ),
        correctOrder = listOf("这", "道", "菜", "真", "好吃"),
        correctAnswer = "这道菜真好吃"
    ),
    Exercise(
        id = "u7_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kita pergi makan di restoran.",
        audioText = "我们去饭店吃饭。",
        wordChips = listOf(
            WordChip(id = "u7_s7_p1_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u7_s7_p1_q10_c2", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u7_s7_p1_q10_c3", hanzi = "饭店", pinyin = "fàndiàn"),
            WordChip(id = "u7_s7_p1_q10_c4", hanzi = "吃饭", pinyin = "chīfàn")
        ),
        correctOrder = listOf("我们", "去", "饭店", "吃饭"),
        correctAnswer = "我们去饭店吃饭"
    )
)

val bab7Stage7Part2Exercises = listOf(
    Exercise(
        id = "u7_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "饭店",
        pinyinPrompt = "fàndiàn",
        audioText = "饭店",
        options = listOf(
            ExerciseOption(id = "u7_s7_p2_q1_o1", text = "restoran", imageRes = R.drawable.art_food_restaurant, isCorrect = true),
            ExerciseOption(id = "u7_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "restoran"
    ),
    Exercise(
        id = "u7_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "饭",
        pinyinPrompt = "fàn",
        audioText = "饭",
        options = listOf(
            ExerciseOption(id = "u7_s7_p2_q2_o1", text = "makanan / nasi", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u7_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "makanan / nasi"
    ),
    Exercise(
        id = "u7_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s7_p2_mp1", left = "饭店", leftPinyin = "fàndiàn", right = "restoran"),
            MatchPair(id = "u7_s7_p2_mp2", left = "饭", leftPinyin = "fàn", right = "makanan / nasi"),
            MatchPair(id = "u7_s7_p2_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s7_p2_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "饭店",
        pinyinPrompt = "fàndiàn",
        audioText = "饭店",
        targetWord = "饭店",
        correctAnswer = "fandian",
        keyboardKeys = listOf("f", "a", "n", "d", "i", "a", "n")
    ),
    Exercise(
        id = "u7_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "饭",
        pinyinPrompt = "fàn",
        audioText = "饭",
        targetWord = "饭",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n")
    ),
    Exercise(
        id = "u7_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "学校 旁边 那家 饭店 的菜很 好吃",
        pinyinPrompt = "Xuéxiào pángbiān nàjiā fàndiàn decàihěn hǎochī",
        audioText = "学校旁边那家饭店的菜很好吃。",
        options = listOf(
            ExerciseOption(id = "u7_s7_p2_q6_o1", text = "Masakan di restoran sebelah sekolah itu sangat enak.", isCorrect = true),
            ExerciseOption(id = "u7_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Masakan di restoran sebelah sekolah itu sangat enak."
    ),
    Exercise(
        id = "u7_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "饭已经 做好 了 大家 快来 吃吧",
        pinyinPrompt = "Fànyǐjīng zuòhǎo le dàjiā kuàilái chība",
        audioText = "饭已经做好了大家快来吃吧。",
        options = listOf(
            ExerciseOption(id = "u7_s7_p2_q7_o1", text = "Makanan sudah matang, ayo semuanya cepat makan.", isCorrect = true),
            ExerciseOption(id = "u7_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Makanan sudah matang, ayo semuanya cepat makan."
    ),
    Exercise(
        id = "u7_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Masakan di restoran sebelah sekolah itu sangat enak.\" (arti 饭店 = ________)",
        hanziPrompt = "学校 旁边 那家 饭店 的菜很 好吃",
        pinyinPrompt = "Xuéxiào pángbiān nàjiā fàndiàn decàihěn hǎochī",
        audioText = "学校旁边那家饭店的菜很好吃。",
        options = listOf(
            ExerciseOption(id = "u7_s7_p2_q8_o1", text = "restoran", isCorrect = true),
            ExerciseOption(id = "u7_s7_p2_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s7_p2_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "restoran"
    ),
    Exercise(
        id = "u7_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Masakan di restoran sebelah sekolah itu sangat enak.",
        audioText = "学校旁边那家饭店的菜很好吃。",
        wordChips = listOf(
            WordChip(id = "u7_s7_p2_q9_c1", hanzi = "学校", pinyin = "Xuéxiào"),
            WordChip(id = "u7_s7_p2_q9_c2", hanzi = "旁边", pinyin = "pángbiān"),
            WordChip(id = "u7_s7_p2_q9_c3", hanzi = "那家", pinyin = "nàjiā"),
            WordChip(id = "u7_s7_p2_q9_c4", hanzi = "饭店", pinyin = "fàndiàn"),
            WordChip(id = "u7_s7_p2_q9_c5", hanzi = "的菜很", pinyin = "decàihěn"),
            WordChip(id = "u7_s7_p2_q9_c6", hanzi = "好吃", pinyin = "hǎochī")
        ),
        correctOrder = listOf("学校", "旁边", "那家", "饭店", "的菜很", "好吃"),
        correctAnswer = "学校旁边那家饭店的菜很好吃"
    ),
    Exercise(
        id = "u7_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Makanan sudah matang, ayo semuanya cepat makan.",
        audioText = "饭已经做好了大家快来吃吧。",
        wordChips = listOf(
            WordChip(id = "u7_s7_p2_q10_c1", hanzi = "饭已经", pinyin = "Fànyǐjīng"),
            WordChip(id = "u7_s7_p2_q10_c2", hanzi = "做好", pinyin = "zuòhǎo"),
            WordChip(id = "u7_s7_p2_q10_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u7_s7_p2_q10_c4", hanzi = "大家", pinyin = "dàjiā"),
            WordChip(id = "u7_s7_p2_q10_c5", hanzi = "快来", pinyin = "kuàilái"),
            WordChip(id = "u7_s7_p2_q10_c6", hanzi = "吃吧", pinyin = "chība")
        ),
        correctOrder = listOf("饭已经", "做好", "了", "大家", "快来", "吃吧"),
        correctAnswer = "饭已经做好了大家快来吃吧"
    )
)
