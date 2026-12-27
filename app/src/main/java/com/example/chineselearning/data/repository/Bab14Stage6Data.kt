package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 6: Bioskop & Bagus Ditonton
 * Kosakata: 电影院 (diànyǐngyuàn), 好看 (hǎokàn)
 */

val bab14Stage6Part1Exercises = listOf(
    Exercise(
        id = "u14_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电影院",
        pinyinPrompt = "diànyǐngyuàn",
        audioText = "电影院",
        options = listOf(
            ExerciseOption(id = "u14_s6_p1_q1_o1", text = "bioskop", imageRes = R.drawable.art_digi_camera, isCorrect = true),
            ExerciseOption(id = "u14_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bioskop"
    ),
    Exercise(
        id = "u14_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "好看",
        pinyinPrompt = "hǎokàn",
        audioText = "好看",
        options = listOf(
            ExerciseOption(id = "u14_s6_p1_q2_o1", text = "bagus / menarik (dilihat)", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u14_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bagus / menarik (dilihat)"
    ),
    Exercise(
        id = "u14_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s6_p1_mp1", left = "电影院", leftPinyin = "diànyǐngyuàn", right = "bioskop"),
            MatchPair(id = "u14_s6_p1_mp2", left = "好看", leftPinyin = "hǎokàn", right = "bagus / menarik (dilihat)"),
            MatchPair(id = "u14_s6_p1_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s6_p1_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电影院",
        pinyinPrompt = "diànyǐngyuàn",
        audioText = "电影院",
        targetWord = "电影院",
        correctAnswer = "dianyingyuan",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "i", "n", "g", "y", "u", "a", "n")
    ),
    Exercise(
        id = "u14_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "好看",
        pinyinPrompt = "hǎokàn",
        audioText = "好看",
        targetWord = "好看",
        correctAnswer = "haokan",
        keyboardKeys = listOf("h", "a", "o", "k", "a", "n")
    ),
    Exercise(
        id = "u14_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "商场 楼上 有 电影院",
        pinyinPrompt = "Shāngchǎng lóushàng yǒu diànyǐngyuàn",
        audioText = "商场楼上有电影院。",
        options = listOf(
            ExerciseOption(id = "u14_s6_p1_q6_o1", text = "Di lantai atas mal ada bioskop.", isCorrect = true),
            ExerciseOption(id = "u14_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di lantai atas mal ada bioskop."
    ),
    Exercise(
        id = "u14_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 部 电影 很 好看",
        pinyinPrompt = "Zhè bù diànyǐng hěn hǎokàn",
        audioText = "这部电影很好看。",
        options = listOf(
            ExerciseOption(id = "u14_s6_p1_q7_o1", text = "Film ini sangat bagus.", isCorrect = true),
            ExerciseOption(id = "u14_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Film ini sangat bagus."
    ),
    Exercise(
        id = "u14_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di lantai atas mal ada bioskop.\" (arti 电影院 = ________)",
        hanziPrompt = "商场 楼上 有 电影院",
        pinyinPrompt = "Shāngchǎng lóushàng yǒu diànyǐngyuàn",
        audioText = "商场楼上有电影院。",
        options = listOf(
            ExerciseOption(id = "u14_s6_p1_q8_o1", text = "bioskop", isCorrect = true),
            ExerciseOption(id = "u14_s6_p1_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s6_p1_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "bioskop"
    ),
    Exercise(
        id = "u14_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di lantai atas mal ada bioskop.",
        audioText = "商场楼上有电影院。",
        wordChips = listOf(
            WordChip(id = "u14_s6_p1_q9_c1", hanzi = "商场", pinyin = "Shāngchǎng"),
            WordChip(id = "u14_s6_p1_q9_c2", hanzi = "楼上", pinyin = "lóushàng"),
            WordChip(id = "u14_s6_p1_q9_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u14_s6_p1_q9_c4", hanzi = "电影院", pinyin = "diànyǐngyuàn")
        ),
        correctOrder = listOf("商场", "楼上", "有", "电影院"),
        correctAnswer = "商场楼上有电影院"
    ),
    Exercise(
        id = "u14_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Film ini sangat bagus.",
        audioText = "这部电影很好看。",
        wordChips = listOf(
            WordChip(id = "u14_s6_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u14_s6_p1_q10_c2", hanzi = "部", pinyin = "bù"),
            WordChip(id = "u14_s6_p1_q10_c3", hanzi = "电影", pinyin = "diànyǐng"),
            WordChip(id = "u14_s6_p1_q10_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u14_s6_p1_q10_c5", hanzi = "好看", pinyin = "hǎokàn")
        ),
        correctOrder = listOf("这", "部", "电影", "很", "好看"),
        correctAnswer = "这部电影很好看"
    )
)

val bab14Stage6Part2Exercises = listOf(
    Exercise(
        id = "u14_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电影院",
        pinyinPrompt = "diànyǐngyuàn",
        audioText = "电影院",
        options = listOf(
            ExerciseOption(id = "u14_s6_p2_q1_o1", text = "bioskop", imageRes = R.drawable.art_digi_camera, isCorrect = true),
            ExerciseOption(id = "u14_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bioskop"
    ),
    Exercise(
        id = "u14_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "好看",
        pinyinPrompt = "hǎokàn",
        audioText = "好看",
        options = listOf(
            ExerciseOption(id = "u14_s6_p2_q2_o1", text = "bagus / menarik (dilihat)", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u14_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bagus / menarik (dilihat)"
    ),
    Exercise(
        id = "u14_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s6_p2_mp1", left = "电影院", leftPinyin = "diànyǐngyuàn", right = "bioskop"),
            MatchPair(id = "u14_s6_p2_mp2", left = "好看", leftPinyin = "hǎokàn", right = "bagus / menarik (dilihat)"),
            MatchPair(id = "u14_s6_p2_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s6_p2_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电影院",
        pinyinPrompt = "diànyǐngyuàn",
        audioText = "电影院",
        targetWord = "电影院",
        correctAnswer = "dianyingyuan",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "i", "n", "g", "y", "u", "a", "n")
    ),
    Exercise(
        id = "u14_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "好看",
        pinyinPrompt = "hǎokàn",
        audioText = "好看",
        targetWord = "好看",
        correctAnswer = "haokan",
        keyboardKeys = listOf("h", "a", "o", "k", "a", "n")
    ),
    Exercise(
        id = "u14_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末 我和 朋友去 电影院 看 电影",
        pinyinPrompt = "Zhōumò wǒhé péngyouqù diànyǐngyuàn kàn diànyǐng",
        audioText = "周末我和朋友去电影院看电影。",
        options = listOf(
            ExerciseOption(id = "u14_s6_p2_q6_o1", text = "Akhir pekan saya dan teman pergi ke bioskop menonton film.", isCorrect = true),
            ExerciseOption(id = "u14_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan saya dan teman pergi ke bioskop menonton film."
    ),
    Exercise(
        id = "u14_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你今天 穿的 这件 衣服 真 好看",
        pinyinPrompt = "Nǐjīntiān chuānde zhèjiàn yīfu zhēn hǎokàn",
        audioText = "你今天穿的这件衣服真好看。",
        options = listOf(
            ExerciseOption(id = "u14_s6_p2_q7_o1", text = "Baju yang kamu pakai hari ini bagus sekali.", isCorrect = true),
            ExerciseOption(id = "u14_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Baju yang kamu pakai hari ini bagus sekali."
    ),
    Exercise(
        id = "u14_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Akhir pekan saya dan teman pergi ke bioskop menonton film.\" (arti 电影院 = ________)",
        hanziPrompt = "周末 我和 朋友去 电影院 看 电影",
        pinyinPrompt = "Zhōumò wǒhé péngyouqù diànyǐngyuàn kàn diànyǐng",
        audioText = "周末我和朋友去电影院看电影。",
        options = listOf(
            ExerciseOption(id = "u14_s6_p2_q8_o1", text = "bioskop", isCorrect = true),
            ExerciseOption(id = "u14_s6_p2_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s6_p2_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "bioskop"
    ),
    Exercise(
        id = "u14_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Akhir pekan saya dan teman pergi ke bioskop menonton film.",
        audioText = "周末我和朋友去电影院看电影。",
        wordChips = listOf(
            WordChip(id = "u14_s6_p2_q9_c1", hanzi = "周末", pinyin = "Zhōumò"),
            WordChip(id = "u14_s6_p2_q9_c2", hanzi = "我和", pinyin = "wǒhé"),
            WordChip(id = "u14_s6_p2_q9_c3", hanzi = "朋友去", pinyin = "péngyouqù"),
            WordChip(id = "u14_s6_p2_q9_c4", hanzi = "电影院", pinyin = "diànyǐngyuàn"),
            WordChip(id = "u14_s6_p2_q9_c5", hanzi = "看", pinyin = "kàn"),
            WordChip(id = "u14_s6_p2_q9_c6", hanzi = "电影", pinyin = "diànyǐng")
        ),
        correctOrder = listOf("周末", "我和", "朋友去", "电影院", "看", "电影"),
        correctAnswer = "周末我和朋友去电影院看电影"
    ),
    Exercise(
        id = "u14_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Baju yang kamu pakai hari ini bagus sekali.",
        audioText = "你今天穿的这件衣服真好看。",
        wordChips = listOf(
            WordChip(id = "u14_s6_p2_q10_c1", hanzi = "你今天", pinyin = "Nǐjīntiān"),
            WordChip(id = "u14_s6_p2_q10_c2", hanzi = "穿的", pinyin = "chuānde"),
            WordChip(id = "u14_s6_p2_q10_c3", hanzi = "这件", pinyin = "zhèjiàn"),
            WordChip(id = "u14_s6_p2_q10_c4", hanzi = "衣服", pinyin = "yīfu"),
            WordChip(id = "u14_s6_p2_q10_c5", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u14_s6_p2_q10_c6", hanzi = "好看", pinyin = "hǎokàn")
        ),
        correctOrder = listOf("你今天", "穿的", "这件", "衣服", "真", "好看"),
        correctAnswer = "你今天穿的这件衣服真好看"
    )
)
