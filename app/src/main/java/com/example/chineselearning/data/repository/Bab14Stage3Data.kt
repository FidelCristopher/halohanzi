package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 3: Mendengar & Lagu
 * Kosakata: 听 (tīng), 歌 (gē)
 */

val bab14Stage3Part1Exercises = listOf(
    Exercise(
        id = "u14_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "听",
        pinyinPrompt = "tīng",
        audioText = "听",
        options = listOf(
            ExerciseOption(id = "u14_s3_p1_q1_o1", text = "mendengarkan", imageRes = R.drawable.art_digi_music_sing, isCorrect = true),
            ExerciseOption(id = "u14_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mendengarkan"
    ),
    Exercise(
        id = "u14_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "歌",
        pinyinPrompt = "gē",
        audioText = "歌",
        options = listOf(
            ExerciseOption(id = "u14_s3_p1_q2_o1", text = "lagu", imageRes = R.drawable.art_digi_music_sing, isCorrect = true),
            ExerciseOption(id = "u14_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "lagu"
    ),
    Exercise(
        id = "u14_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s3_p1_mp1", left = "听", leftPinyin = "tīng", right = "mendengarkan"),
            MatchPair(id = "u14_s3_p1_mp2", left = "歌", leftPinyin = "gē", right = "lagu"),
            MatchPair(id = "u14_s3_p1_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s3_p1_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "听",
        pinyinPrompt = "tīng",
        audioText = "听",
        targetWord = "听",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g")
    ),
    Exercise(
        id = "u14_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "歌",
        pinyinPrompt = "gē",
        audioText = "歌",
        targetWord = "歌",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e")
    ),
    Exercise(
        id = "u14_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 喜欢 听 中文 歌",
        pinyinPrompt = "Wǒ xǐhuan tīng Zhōngwén gē",
        audioText = "我喜欢听中文歌。",
        options = listOf(
            ExerciseOption(id = "u14_s3_p1_q6_o1", text = "Saya suka mendengarkan lagu Mandarin.", isCorrect = true),
            ExerciseOption(id = "u14_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya suka mendengarkan lagu Mandarin."
    ),
    Exercise(
        id = "u14_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 首 歌 很 经典",
        pinyinPrompt = "Zhè shǒu gē hěn jīngdiǎn",
        audioText = "这首歌很经典。",
        options = listOf(
            ExerciseOption(id = "u14_s3_p1_q7_o1", text = "Lagu ini sangat klasik.", isCorrect = true),
            ExerciseOption(id = "u14_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Lagu ini sangat klasik."
    ),
    Exercise(
        id = "u14_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya suka mendengarkan lagu Mandarin.\" (arti 听 = ________)",
        hanziPrompt = "我 喜欢 听 中文 歌",
        pinyinPrompt = "Wǒ xǐhuan tīng Zhōngwén gē",
        audioText = "我喜欢听中文歌。",
        options = listOf(
            ExerciseOption(id = "u14_s3_p1_q8_o1", text = "mendengarkan", isCorrect = true),
            ExerciseOption(id = "u14_s3_p1_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s3_p1_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "mendengarkan"
    ),
    Exercise(
        id = "u14_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya suka mendengarkan lagu Mandarin.",
        audioText = "我喜欢听中文歌。",
        wordChips = listOf(
            WordChip(id = "u14_s3_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u14_s3_p1_q9_c2", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u14_s3_p1_q9_c3", hanzi = "听", pinyin = "tīng"),
            WordChip(id = "u14_s3_p1_q9_c4", hanzi = "中文", pinyin = "Zhōngwén"),
            WordChip(id = "u14_s3_p1_q9_c5", hanzi = "歌", pinyin = "gē")
        ),
        correctOrder = listOf("我", "喜欢", "听", "中文", "歌"),
        correctAnswer = "我喜欢听中文歌"
    ),
    Exercise(
        id = "u14_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Lagu ini sangat klasik.",
        audioText = "这首歌很经典。",
        wordChips = listOf(
            WordChip(id = "u14_s3_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u14_s3_p1_q10_c2", hanzi = "首", pinyin = "shǒu"),
            WordChip(id = "u14_s3_p1_q10_c3", hanzi = "歌", pinyin = "gē"),
            WordChip(id = "u14_s3_p1_q10_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u14_s3_p1_q10_c5", hanzi = "经典", pinyin = "jīngdiǎn")
        ),
        correctOrder = listOf("这", "首", "歌", "很", "经典"),
        correctAnswer = "这首歌很经典"
    )
)

val bab14Stage3Part2Exercises = listOf(
    Exercise(
        id = "u14_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "听",
        pinyinPrompt = "tīng",
        audioText = "听",
        options = listOf(
            ExerciseOption(id = "u14_s3_p2_q1_o1", text = "mendengarkan", imageRes = R.drawable.art_digi_music_sing, isCorrect = true),
            ExerciseOption(id = "u14_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mendengarkan"
    ),
    Exercise(
        id = "u14_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "歌",
        pinyinPrompt = "gē",
        audioText = "歌",
        options = listOf(
            ExerciseOption(id = "u14_s3_p2_q2_o1", text = "lagu", imageRes = R.drawable.art_digi_music_sing, isCorrect = true),
            ExerciseOption(id = "u14_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "lagu"
    ),
    Exercise(
        id = "u14_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s3_p2_mp1", left = "听", leftPinyin = "tīng", right = "mendengarkan"),
            MatchPair(id = "u14_s3_p2_mp2", left = "歌", leftPinyin = "gē", right = "lagu"),
            MatchPair(id = "u14_s3_p2_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s3_p2_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "听",
        pinyinPrompt = "tīng",
        audioText = "听",
        targetWord = "听",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g")
    ),
    Exercise(
        id = "u14_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "歌",
        pinyinPrompt = "gē",
        audioText = "歌",
        targetWord = "歌",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e")
    ),
    Exercise(
        id = "u14_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "坐地铁 时我 习惯 戴 耳机 听歌",
        pinyinPrompt = "Zuòdìtiě shíwǒ xíguàn dài ěrjī tīnggē",
        audioText = "坐地铁时我习惯戴耳机听歌。",
        options = listOf(
            ExerciseOption(id = "u14_s3_p2_q6_o1", text = "Saat naik MRT saya terbiasa memakai earphone mendengar lagu.", isCorrect = true),
            ExerciseOption(id = "u14_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saat naik MRT saya terbiasa memakai earphone mendengar lagu."
    ),
    Exercise(
        id = "u14_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这首 印尼 民歌 旋律 非常 优美",
        pinyinPrompt = "Zhèshǒu Yìnní míngē xuánlǜ fēicháng yōuměi",
        audioText = "这首印尼民歌旋律非常优美。",
        options = listOf(
            ExerciseOption(id = "u14_s3_p2_q7_o1", text = "Lagu daerah Indonesia ini melodinya sangat merdu.", isCorrect = true),
            ExerciseOption(id = "u14_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Lagu daerah Indonesia ini melodinya sangat merdu."
    ),
    Exercise(
        id = "u14_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saat naik MRT saya terbiasa memakai earphone mendengar lagu.\" (arti 听 = ________)",
        hanziPrompt = "坐地铁 时我 习惯 戴 耳机 听歌",
        pinyinPrompt = "Zuòdìtiě shíwǒ xíguàn dài ěrjī tīnggē",
        audioText = "坐地铁时我习惯戴耳机听歌。",
        options = listOf(
            ExerciseOption(id = "u14_s3_p2_q8_o1", text = "mendengarkan", isCorrect = true),
            ExerciseOption(id = "u14_s3_p2_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s3_p2_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "mendengarkan"
    ),
    Exercise(
        id = "u14_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saat naik MRT saya terbiasa memakai earphone mendengar lagu.",
        audioText = "坐地铁时我习惯戴耳机听歌。",
        wordChips = listOf(
            WordChip(id = "u14_s3_p2_q9_c1", hanzi = "坐地铁", pinyin = "Zuòdìtiě"),
            WordChip(id = "u14_s3_p2_q9_c2", hanzi = "时我", pinyin = "shíwǒ"),
            WordChip(id = "u14_s3_p2_q9_c3", hanzi = "习惯", pinyin = "xíguàn"),
            WordChip(id = "u14_s3_p2_q9_c4", hanzi = "戴", pinyin = "dài"),
            WordChip(id = "u14_s3_p2_q9_c5", hanzi = "耳机", pinyin = "ěrjī"),
            WordChip(id = "u14_s3_p2_q9_c6", hanzi = "听歌", pinyin = "tīnggē")
        ),
        correctOrder = listOf("坐地铁", "时我", "习惯", "戴", "耳机", "听歌"),
        correctAnswer = "坐地铁时我习惯戴耳机听歌"
    ),
    Exercise(
        id = "u14_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Lagu daerah Indonesia ini melodinya sangat merdu.",
        audioText = "这首印尼民歌旋律非常优美。",
        wordChips = listOf(
            WordChip(id = "u14_s3_p2_q10_c1", hanzi = "这首", pinyin = "Zhèshǒu"),
            WordChip(id = "u14_s3_p2_q10_c2", hanzi = "印尼", pinyin = "Yìnní"),
            WordChip(id = "u14_s3_p2_q10_c3", hanzi = "民歌", pinyin = "míngē"),
            WordChip(id = "u14_s3_p2_q10_c4", hanzi = "旋律", pinyin = "xuánlǜ"),
            WordChip(id = "u14_s3_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u14_s3_p2_q10_c6", hanzi = "优美", pinyin = "yōuměi")
        ),
        correctOrder = listOf("这首", "印尼", "民歌", "旋律", "非常", "优美"),
        correctAnswer = "这首印尼民歌旋律非常优美"
    )
)
