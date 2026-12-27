package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 4: Dua (Kuantitas) & Nol
 * Kosakata: 两 (liǎng), 零 (líng)
 */

val bab3Stage4Part1Exercises = listOf(
    Exercise(
        id = "u3_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "两",
        pinyinPrompt = "liǎng",
        audioText = "两",
        options = listOf(
            ExerciseOption(id = "u3_s4_p1_q1_o1", text = "dua (kuantitas)", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u3_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dua (kuantitas)"
    ),
    Exercise(
        id = "u3_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "零",
        pinyinPrompt = "líng",
        audioText = "零",
        options = listOf(
            ExerciseOption(id = "u3_s4_p1_q2_o1", text = "nol", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u3_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "nol"
    ),
    Exercise(
        id = "u3_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s4_p1_mp1", left = "两", leftPinyin = "liǎng", right = "dua (kuantitas)"),
            MatchPair(id = "u3_s4_p1_mp2", left = "零", leftPinyin = "líng", right = "nol"),
            MatchPair(id = "u3_s4_p1_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s4_p1_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "两",
        pinyinPrompt = "liǎng",
        audioText = "两",
        targetWord = "两",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g")
    ),
    Exercise(
        id = "u3_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "零",
        pinyinPrompt = "líng",
        audioText = "零",
        targetWord = "零",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g")
    ),
    Exercise(
        id = "u3_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 有 两 个 哥哥",
        pinyinPrompt = "Wǒ yǒu liǎng gè gēge",
        audioText = "我有两个哥哥。",
        options = listOf(
            ExerciseOption(id = "u3_s4_p1_q6_o1", text = "Saya punya dua kakak laki-laki.", isCorrect = true),
            ExerciseOption(id = "u3_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya punya dua kakak laki-laki."
    ),
    Exercise(
        id = "u3_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 气温 零 度",
        pinyinPrompt = "Jīntiān qìwēn líng dù",
        audioText = "今天气温零度。",
        options = listOf(
            ExerciseOption(id = "u3_s4_p1_q7_o1", text = "Suhu hari ini nol derajat.", isCorrect = true),
            ExerciseOption(id = "u3_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Suhu hari ini nol derajat."
    ),
    Exercise(
        id = "u3_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya punya dua kakak laki-laki.\" (arti 两 = ________)",
        hanziPrompt = "我 有 两 个 哥哥",
        pinyinPrompt = "Wǒ yǒu liǎng gè gēge",
        audioText = "我有两个哥哥。",
        options = listOf(
            ExerciseOption(id = "u3_s4_p1_q8_o1", text = "dua (kuantitas)", isCorrect = true),
            ExerciseOption(id = "u3_s4_p1_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s4_p1_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "dua (kuantitas)"
    ),
    Exercise(
        id = "u3_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya punya dua kakak laki-laki.",
        audioText = "我有两个哥哥。",
        wordChips = listOf(
            WordChip(id = "u3_s4_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u3_s4_p1_q9_c2", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u3_s4_p1_q9_c3", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u3_s4_p1_q9_c4", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u3_s4_p1_q9_c5", hanzi = "哥哥", pinyin = "gēge")
        ),
        correctOrder = listOf("我", "有", "两", "个", "哥哥"),
        correctAnswer = "我有两个哥哥"
    ),
    Exercise(
        id = "u3_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Suhu hari ini nol derajat.",
        audioText = "今天气温零度。",
        wordChips = listOf(
            WordChip(id = "u3_s4_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u3_s4_p1_q10_c2", hanzi = "气温", pinyin = "qìwēn"),
            WordChip(id = "u3_s4_p1_q10_c3", hanzi = "零", pinyin = "líng"),
            WordChip(id = "u3_s4_p1_q10_c4", hanzi = "度", pinyin = "dù")
        ),
        correctOrder = listOf("今天", "气温", "零", "度"),
        correctAnswer = "今天气温零度"
    )
)

val bab3Stage4Part2Exercises = listOf(
    Exercise(
        id = "u3_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "两",
        pinyinPrompt = "liǎng",
        audioText = "两",
        options = listOf(
            ExerciseOption(id = "u3_s4_p2_q1_o1", text = "dua (kuantitas)", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u3_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dua (kuantitas)"
    ),
    Exercise(
        id = "u3_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "零",
        pinyinPrompt = "líng",
        audioText = "零",
        options = listOf(
            ExerciseOption(id = "u3_s4_p2_q2_o1", text = "nol", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u3_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "nol"
    ),
    Exercise(
        id = "u3_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s4_p2_mp1", left = "两", leftPinyin = "liǎng", right = "dua (kuantitas)"),
            MatchPair(id = "u3_s4_p2_mp2", left = "零", leftPinyin = "líng", right = "nol"),
            MatchPair(id = "u3_s4_p2_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s4_p2_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "两",
        pinyinPrompt = "liǎng",
        audioText = "两",
        targetWord = "两",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g")
    ),
    Exercise(
        id = "u3_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "零",
        pinyinPrompt = "líng",
        audioText = "零",
        targetWord = "零",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g")
    ),
    Exercise(
        id = "u3_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请给 我们 来 两 碗 米饭",
        pinyinPrompt = "Qǐnggěi wǒmen lái liǎng wǎn mǐfàn",
        audioText = "请给我们来两碗米饭。",
        options = listOf(
            ExerciseOption(id = "u3_s4_p2_q6_o1", text = "Tolong beri kami dua mangkuk nasi.", isCorrect = true),
            ExerciseOption(id = "u3_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong beri kami dua mangkuk nasi."
    ),
    Exercise(
        id = "u3_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 手机 尾号 是零 八 五",
        pinyinPrompt = "Wǒ shǒujī wěihào shìlíng bā wǔ",
        audioText = "我手机尾号是零八五。",
        options = listOf(
            ExerciseOption(id = "u3_s4_p2_q7_o1", text = "Tiga digit terakhir nomor ponsel saya nol delapan lima.", isCorrect = true),
            ExerciseOption(id = "u3_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tiga digit terakhir nomor ponsel saya nol delapan lima."
    ),
    Exercise(
        id = "u3_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tolong beri kami dua mangkuk nasi.\" (arti 两 = ________)",
        hanziPrompt = "请给 我们 来 两 碗 米饭",
        pinyinPrompt = "Qǐnggěi wǒmen lái liǎng wǎn mǐfàn",
        audioText = "请给我们来两碗米饭。",
        options = listOf(
            ExerciseOption(id = "u3_s4_p2_q8_o1", text = "dua (kuantitas)", isCorrect = true),
            ExerciseOption(id = "u3_s4_p2_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s4_p2_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "dua (kuantitas)"
    ),
    Exercise(
        id = "u3_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tolong beri kami dua mangkuk nasi.",
        audioText = "请给我们来两碗米饭。",
        wordChips = listOf(
            WordChip(id = "u3_s4_p2_q9_c1", hanzi = "请给", pinyin = "Qǐnggěi"),
            WordChip(id = "u3_s4_p2_q9_c2", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u3_s4_p2_q9_c3", hanzi = "来", pinyin = "lái"),
            WordChip(id = "u3_s4_p2_q9_c4", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u3_s4_p2_q9_c5", hanzi = "碗", pinyin = "wǎn"),
            WordChip(id = "u3_s4_p2_q9_c6", hanzi = "米饭", pinyin = "mǐfàn")
        ),
        correctOrder = listOf("请给", "我们", "来", "两", "碗", "米饭"),
        correctAnswer = "请给我们来两碗米饭"
    ),
    Exercise(
        id = "u3_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tiga digit terakhir nomor ponsel saya nol delapan lima.",
        audioText = "我手机尾号是零八五。",
        wordChips = listOf(
            WordChip(id = "u3_s4_p2_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u3_s4_p2_q10_c2", hanzi = "手机", pinyin = "shǒujī"),
            WordChip(id = "u3_s4_p2_q10_c3", hanzi = "尾号", pinyin = "wěihào"),
            WordChip(id = "u3_s4_p2_q10_c4", hanzi = "是零", pinyin = "shìlíng"),
            WordChip(id = "u3_s4_p2_q10_c5", hanzi = "八", pinyin = "bā"),
            WordChip(id = "u3_s4_p2_q10_c6", hanzi = "五", pinyin = "wǔ")
        ),
        correctOrder = listOf("我", "手机", "尾号", "是零", "八", "五"),
        correctAnswer = "我手机尾号是零八五"
    )
)
