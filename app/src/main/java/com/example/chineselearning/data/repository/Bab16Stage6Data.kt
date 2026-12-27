package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 6: Ini Semua & Itu Semua
 * Kosakata: 这些 (zhèxiē), 那些 (nàxiē)
 */

val bab16Stage6Part1Exercises = listOf(
    Exercise(
        id = "u16_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这些",
        pinyinPrompt = "zhèxiē",
        audioText = "这些",
        options = listOf(
            ExerciseOption(id = "u16_s6_p1_q1_o1", text = "ini semua", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u16_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ini semua"
    ),
    Exercise(
        id = "u16_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "那些",
        pinyinPrompt = "nàxiē",
        audioText = "那些",
        options = listOf(
            ExerciseOption(id = "u16_s6_p1_q2_o1", text = "itu semua", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u16_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "itu semua"
    ),
    Exercise(
        id = "u16_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s6_p1_mp1", left = "这些", leftPinyin = "zhèxiē", right = "ini semua"),
            MatchPair(id = "u16_s6_p1_mp2", left = "那些", leftPinyin = "nàxiē", right = "itu semua"),
            MatchPair(id = "u16_s6_p1_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s6_p1_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这些",
        pinyinPrompt = "zhèxiē",
        audioText = "这些",
        targetWord = "这些",
        correctAnswer = "zhexie",
        keyboardKeys = listOf("z", "h", "e", "x", "i", "e")
    ),
    Exercise(
        id = "u16_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "那些",
        pinyinPrompt = "nàxiē",
        audioText = "那些",
        targetWord = "那些",
        correctAnswer = "naxie",
        keyboardKeys = listOf("n", "a", "x", "i", "e")
    ),
    Exercise(
        id = "u16_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这些 水果 很 新鲜",
        pinyinPrompt = "Zhèxiē shuǐguǒ hěn xīnxiān",
        audioText = "这些水果很新鲜。",
        options = listOf(
            ExerciseOption(id = "u16_s6_p1_q6_o1", text = "Buah-buahan ini semua sangat segar.", isCorrect = true),
            ExerciseOption(id = "u16_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Buah-buahan ini semua sangat segar."
    ),
    Exercise(
        id = "u16_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "那些 书都 是 我 的",
        pinyinPrompt = "Nàxiē shūdōu shì wǒ de",
        audioText = "那些书都是我的。",
        options = listOf(
            ExerciseOption(id = "u16_s6_p1_q7_o1", text = "Buku-buku itu semua milik saya.", isCorrect = true),
            ExerciseOption(id = "u16_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Buku-buku itu semua milik saya."
    ),
    Exercise(
        id = "u16_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Buah-buahan ini semua sangat segar.\" (arti 这些 = ________)",
        hanziPrompt = "这些 水果 很 新鲜",
        pinyinPrompt = "Zhèxiē shuǐguǒ hěn xīnxiān",
        audioText = "这些水果很新鲜。",
        options = listOf(
            ExerciseOption(id = "u16_s6_p1_q8_o1", text = "ini semua", isCorrect = true),
            ExerciseOption(id = "u16_s6_p1_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s6_p1_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "ini semua"
    ),
    Exercise(
        id = "u16_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Buah-buahan ini semua sangat segar.",
        audioText = "这些水果很新鲜。",
        wordChips = listOf(
            WordChip(id = "u16_s6_p1_q9_c1", hanzi = "这些", pinyin = "Zhèxiē"),
            WordChip(id = "u16_s6_p1_q9_c2", hanzi = "水果", pinyin = "shuǐguǒ"),
            WordChip(id = "u16_s6_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u16_s6_p1_q9_c4", hanzi = "新鲜", pinyin = "xīnxiān")
        ),
        correctOrder = listOf("这些", "水果", "很", "新鲜"),
        correctAnswer = "这些水果很新鲜"
    ),
    Exercise(
        id = "u16_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Buku-buku itu semua milik saya.",
        audioText = "那些书都是我的。",
        wordChips = listOf(
            WordChip(id = "u16_s6_p1_q10_c1", hanzi = "那些", pinyin = "Nàxiē"),
            WordChip(id = "u16_s6_p1_q10_c2", hanzi = "书都", pinyin = "shūdōu"),
            WordChip(id = "u16_s6_p1_q10_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u16_s6_p1_q10_c4", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u16_s6_p1_q10_c5", hanzi = "的", pinyin = "de")
        ),
        correctOrder = listOf("那些", "书都", "是", "我", "的"),
        correctAnswer = "那些书都是我的"
    )
)

val bab16Stage6Part2Exercises = listOf(
    Exercise(
        id = "u16_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这些",
        pinyinPrompt = "zhèxiē",
        audioText = "这些",
        options = listOf(
            ExerciseOption(id = "u16_s6_p2_q1_o1", text = "ini semua", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u16_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ini semua"
    ),
    Exercise(
        id = "u16_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "那些",
        pinyinPrompt = "nàxiē",
        audioText = "那些",
        options = listOf(
            ExerciseOption(id = "u16_s6_p2_q2_o1", text = "itu semua", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u16_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "itu semua"
    ),
    Exercise(
        id = "u16_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s6_p2_mp1", left = "这些", leftPinyin = "zhèxiē", right = "ini semua"),
            MatchPair(id = "u16_s6_p2_mp2", left = "那些", leftPinyin = "nàxiē", right = "itu semua"),
            MatchPair(id = "u16_s6_p2_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s6_p2_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这些",
        pinyinPrompt = "zhèxiē",
        audioText = "这些",
        targetWord = "这些",
        correctAnswer = "zhexie",
        keyboardKeys = listOf("z", "h", "e", "x", "i", "e")
    ),
    Exercise(
        id = "u16_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "那些",
        pinyinPrompt = "nàxiē",
        audioText = "那些",
        targetWord = "那些",
        correctAnswer = "naxie",
        keyboardKeys = listOf("n", "a", "x", "i", "e")
    ),
    Exercise(
        id = "u16_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这些 照片 是我去 旅游 时拍 的",
        pinyinPrompt = "Zhèxiē zhàopiàn shìwǒqù lǚyóu shípāi de",
        audioText = "这些照片是我去旅游时拍的。",
        options = listOf(
            ExerciseOption(id = "u16_s6_p2_q6_o1", text = "Foto-foto ini saya ambil saat pergi berwisata.", isCorrect = true),
            ExerciseOption(id = "u16_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Foto-foto ini saya ambil saat pergi berwisata."
    ),
    Exercise(
        id = "u16_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请把 那些 椅子 搬到 教室 里",
        pinyinPrompt = "Qǐngbǎ nàxiē yǐzi bāndào jiàoshì lǐ",
        audioText = "请把那些椅子搬到教室里。",
        options = listOf(
            ExerciseOption(id = "u16_s6_p2_q7_o1", text = "Tolong pindahkan kursi-kursi itu ke dalam kelas.", isCorrect = true),
            ExerciseOption(id = "u16_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong pindahkan kursi-kursi itu ke dalam kelas."
    ),
    Exercise(
        id = "u16_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Foto-foto ini saya ambil saat pergi berwisata.\" (arti 这些 = ________)",
        hanziPrompt = "这些 照片 是我去 旅游 时拍 的",
        pinyinPrompt = "Zhèxiē zhàopiàn shìwǒqù lǚyóu shípāi de",
        audioText = "这些照片是我去旅游时拍的。",
        options = listOf(
            ExerciseOption(id = "u16_s6_p2_q8_o1", text = "ini semua", isCorrect = true),
            ExerciseOption(id = "u16_s6_p2_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s6_p2_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "ini semua"
    ),
    Exercise(
        id = "u16_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Foto-foto ini saya ambil saat pergi berwisata.",
        audioText = "这些照片是我去旅游时拍的。",
        wordChips = listOf(
            WordChip(id = "u16_s6_p2_q9_c1", hanzi = "这些", pinyin = "Zhèxiē"),
            WordChip(id = "u16_s6_p2_q9_c2", hanzi = "照片", pinyin = "zhàopiàn"),
            WordChip(id = "u16_s6_p2_q9_c3", hanzi = "是我去", pinyin = "shìwǒqù"),
            WordChip(id = "u16_s6_p2_q9_c4", hanzi = "旅游", pinyin = "lǚyóu"),
            WordChip(id = "u16_s6_p2_q9_c5", hanzi = "时拍", pinyin = "shípāi"),
            WordChip(id = "u16_s6_p2_q9_c6", hanzi = "的", pinyin = "de")
        ),
        correctOrder = listOf("这些", "照片", "是我去", "旅游", "时拍", "的"),
        correctAnswer = "这些照片是我去旅游时拍的"
    ),
    Exercise(
        id = "u16_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tolong pindahkan kursi-kursi itu ke dalam kelas.",
        audioText = "请把那些椅子搬到教室里。",
        wordChips = listOf(
            WordChip(id = "u16_s6_p2_q10_c1", hanzi = "请把", pinyin = "Qǐngbǎ"),
            WordChip(id = "u16_s6_p2_q10_c2", hanzi = "那些", pinyin = "nàxiē"),
            WordChip(id = "u16_s6_p2_q10_c3", hanzi = "椅子", pinyin = "yǐzi"),
            WordChip(id = "u16_s6_p2_q10_c4", hanzi = "搬到", pinyin = "bāndào"),
            WordChip(id = "u16_s6_p2_q10_c5", hanzi = "教室", pinyin = "jiàoshì"),
            WordChip(id = "u16_s6_p2_q10_c6", hanzi = "里", pinyin = "lǐ")
        ),
        correctOrder = listOf("请把", "那些", "椅子", "搬到", "教室", "里"),
        correctAnswer = "请把那些椅子搬到教室里"
    )
)
