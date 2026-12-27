package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 2: Dalam & Luar
 * Kosakata: 里 (lǐ), 外边 (wàibian)
 */

val bab9Stage2Part1Exercises = listOf(
    Exercise(
        id = "u9_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "里",
        pinyinPrompt = "lǐ",
        audioText = "里",
        options = listOf(
            ExerciseOption(id = "u9_s2_p1_q1_o1", text = "dalam", imageRes = R.drawable.art_pos_in, isCorrect = true),
            ExerciseOption(id = "u9_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dalam"
    ),
    Exercise(
        id = "u9_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "外边",
        pinyinPrompt = "wàibian",
        audioText = "外边",
        options = listOf(
            ExerciseOption(id = "u9_s2_p1_q2_o1", text = "luar", imageRes = R.drawable.art_pos_out, isCorrect = true),
            ExerciseOption(id = "u9_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "luar"
    ),
    Exercise(
        id = "u9_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s2_p1_mp1", left = "里", leftPinyin = "lǐ", right = "dalam"),
            MatchPair(id = "u9_s2_p1_mp2", left = "外边", leftPinyin = "wàibian", right = "luar"),
            MatchPair(id = "u9_s2_p1_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s2_p1_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "里",
        pinyinPrompt = "lǐ",
        audioText = "里",
        targetWord = "里",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i")
    ),
    Exercise(
        id = "u9_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "外边",
        pinyinPrompt = "wàibian",
        audioText = "外边",
        targetWord = "外边",
        correctAnswer = "waibian",
        keyboardKeys = listOf("w", "a", "i", "b", "i", "a", "n")
    ),
    Exercise(
        id = "u9_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "水 在 杯子 里",
        pinyinPrompt = "Shuǐ zài bēizi lǐ",
        audioText = "水在杯子里。",
        options = listOf(
            ExerciseOption(id = "u9_s2_p1_q6_o1", text = "Air ada di dalam gelas.", isCorrect = true),
            ExerciseOption(id = "u9_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Air ada di dalam gelas."
    ),
    Exercise(
        id = "u9_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "外边 正在 下雨 呢",
        pinyinPrompt = "Wàibian zhèngzài xiàyǔ ne",
        audioText = "外边正在下雨呢。",
        options = listOf(
            ExerciseOption(id = "u9_s2_p1_q7_o1", text = "Di luar sedang turun hujan.", isCorrect = true),
            ExerciseOption(id = "u9_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di luar sedang turun hujan."
    ),
    Exercise(
        id = "u9_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Air ada di dalam gelas.\" (arti 里 = ________)",
        hanziPrompt = "水 在 杯子 里",
        pinyinPrompt = "Shuǐ zài bēizi lǐ",
        audioText = "水在杯子里。",
        options = listOf(
            ExerciseOption(id = "u9_s2_p1_q8_o1", text = "dalam", isCorrect = true),
            ExerciseOption(id = "u9_s2_p1_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s2_p1_q8_o4", text = "luar", isCorrect = false)
        ),
        correctAnswer = "dalam"
    ),
    Exercise(
        id = "u9_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Air ada di dalam gelas.",
        audioText = "水在杯子里。",
        wordChips = listOf(
            WordChip(id = "u9_s2_p1_q9_c1", hanzi = "水", pinyin = "Shuǐ"),
            WordChip(id = "u9_s2_p1_q9_c2", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s2_p1_q9_c3", hanzi = "杯子", pinyin = "bēizi"),
            WordChip(id = "u9_s2_p1_q9_c4", hanzi = "里", pinyin = "lǐ")
        ),
        correctOrder = listOf("水", "在", "杯子", "里"),
        correctAnswer = "水在杯子里"
    ),
    Exercise(
        id = "u9_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di luar sedang turun hujan.",
        audioText = "外边正在下雨呢。",
        wordChips = listOf(
            WordChip(id = "u9_s2_p1_q10_c1", hanzi = "外边", pinyin = "Wàibian"),
            WordChip(id = "u9_s2_p1_q10_c2", hanzi = "正在", pinyin = "zhèngzài"),
            WordChip(id = "u9_s2_p1_q10_c3", hanzi = "下雨", pinyin = "xiàyǔ"),
            WordChip(id = "u9_s2_p1_q10_c4", hanzi = "呢", pinyin = "ne")
        ),
        correctOrder = listOf("外边", "正在", "下雨", "呢"),
        correctAnswer = "外边正在下雨呢"
    )
)

val bab9Stage2Part2Exercises = listOf(
    Exercise(
        id = "u9_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "里",
        pinyinPrompt = "lǐ",
        audioText = "里",
        options = listOf(
            ExerciseOption(id = "u9_s2_p2_q1_o1", text = "dalam", imageRes = R.drawable.art_pos_in, isCorrect = true),
            ExerciseOption(id = "u9_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dalam"
    ),
    Exercise(
        id = "u9_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "外边",
        pinyinPrompt = "wàibian",
        audioText = "外边",
        options = listOf(
            ExerciseOption(id = "u9_s2_p2_q2_o1", text = "luar", imageRes = R.drawable.art_pos_out, isCorrect = true),
            ExerciseOption(id = "u9_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "luar"
    ),
    Exercise(
        id = "u9_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s2_p2_mp1", left = "里", leftPinyin = "lǐ", right = "dalam"),
            MatchPair(id = "u9_s2_p2_mp2", left = "外边", leftPinyin = "wàibian", right = "luar"),
            MatchPair(id = "u9_s2_p2_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s2_p2_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "里",
        pinyinPrompt = "lǐ",
        audioText = "里",
        targetWord = "里",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i")
    ),
    Exercise(
        id = "u9_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "外边",
        pinyinPrompt = "wàibian",
        audioText = "外边",
        targetWord = "外边",
        correctAnswer = "waibian",
        keyboardKeys = listOf("w", "a", "i", "b", "i", "a", "n")
    ),
    Exercise(
        id = "u9_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "书包 里有 两 本 汉语 书",
        pinyinPrompt = "Shūbāo lǐyǒu liǎng běn Hànyǔ shū",
        audioText = "书包里有两本汉语书。",
        options = listOf(
            ExerciseOption(id = "u9_s2_p2_q6_o1", text = "Di dalam tas ada dua buku bahasa Mandarin.", isCorrect = true),
            ExerciseOption(id = "u9_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di dalam tas ada dua buku bahasa Mandarin."
    ),
    Exercise(
        id = "u9_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "外边 风大 快进 屋 里 吧",
        pinyinPrompt = "Wàibian fēngdà kuàijìn wū lǐ ba",
        audioText = "外边风大快进屋里吧。",
        options = listOf(
            ExerciseOption(id = "u9_s2_p2_q7_o1", text = "Di luar angin kencang, cepat masuk ke dalam rumah ya.", isCorrect = true),
            ExerciseOption(id = "u9_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di luar angin kencang, cepat masuk ke dalam rumah ya."
    ),
    Exercise(
        id = "u9_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di dalam tas ada dua buku bahasa Mandarin.\" (arti 里 = ________)",
        hanziPrompt = "书包 里有 两 本 汉语 书",
        pinyinPrompt = "Shūbāo lǐyǒu liǎng běn Hànyǔ shū",
        audioText = "书包里有两本汉语书。",
        options = listOf(
            ExerciseOption(id = "u9_s2_p2_q8_o1", text = "dalam", isCorrect = true),
            ExerciseOption(id = "u9_s2_p2_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s2_p2_q8_o4", text = "luar", isCorrect = false)
        ),
        correctAnswer = "dalam"
    ),
    Exercise(
        id = "u9_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di dalam tas ada dua buku bahasa Mandarin.",
        audioText = "书包里有两本汉语书。",
        wordChips = listOf(
            WordChip(id = "u9_s2_p2_q9_c1", hanzi = "书包", pinyin = "Shūbāo"),
            WordChip(id = "u9_s2_p2_q9_c2", hanzi = "里有", pinyin = "lǐyǒu"),
            WordChip(id = "u9_s2_p2_q9_c3", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u9_s2_p2_q9_c4", hanzi = "本", pinyin = "běn"),
            WordChip(id = "u9_s2_p2_q9_c5", hanzi = "汉语", pinyin = "Hànyǔ"),
            WordChip(id = "u9_s2_p2_q9_c6", hanzi = "书", pinyin = "shū")
        ),
        correctOrder = listOf("书包", "里有", "两", "本", "汉语", "书"),
        correctAnswer = "书包里有两本汉语书"
    ),
    Exercise(
        id = "u9_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di luar angin kencang, cepat masuk ke dalam rumah ya.",
        audioText = "外边风大快进屋里吧。",
        wordChips = listOf(
            WordChip(id = "u9_s2_p2_q10_c1", hanzi = "外边", pinyin = "Wàibian"),
            WordChip(id = "u9_s2_p2_q10_c2", hanzi = "风大", pinyin = "fēngdà"),
            WordChip(id = "u9_s2_p2_q10_c3", hanzi = "快进", pinyin = "kuàijìn"),
            WordChip(id = "u9_s2_p2_q10_c4", hanzi = "屋", pinyin = "wū"),
            WordChip(id = "u9_s2_p2_q10_c5", hanzi = "里", pinyin = "lǐ"),
            WordChip(id = "u9_s2_p2_q10_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("外边", "风大", "快进", "屋", "里", "吧"),
        correctAnswer = "外边风大快进屋里吧"
    )
)
