package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 2: Jamak & Pasangan
 * Kosakata: 们 (men), 男朋友 (nánpéngyou)
 */

val bab2Stage2Part1Exercises = listOf(
    Exercise(
        id = "u2_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "们",
        pinyinPrompt = "men",
        audioText = "们",
        options = listOf(
            ExerciseOption(id = "u2_s2_p1_q1_o1", text = "akhiran jamak", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u2_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "akhiran jamak"
    ),
    Exercise(
        id = "u2_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "男朋友",
        pinyinPrompt = "nánpéngyou",
        audioText = "男朋友",
        options = listOf(
            ExerciseOption(id = "u2_s2_p1_q2_o1", text = "pacar laki-laki", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pacar laki-laki"
    ),
    Exercise(
        id = "u2_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s2_p1_mp1", left = "们", leftPinyin = "men", right = "akhiran jamak"),
            MatchPair(id = "u2_s2_p1_mp2", left = "男朋友", leftPinyin = "nánpéngyou", right = "pacar laki-laki"),
            MatchPair(id = "u2_s2_p1_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s2_p1_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "们",
        pinyinPrompt = "men",
        audioText = "们",
        targetWord = "们",
        correctAnswer = "men",
        keyboardKeys = listOf("m", "e", "n")
    ),
    Exercise(
        id = "u2_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "男朋友",
        pinyinPrompt = "nánpéngyou",
        audioText = "男朋友",
        targetWord = "男朋友",
        correctAnswer = "nanpengyou",
        keyboardKeys = listOf("n", "a", "n", "p", "e", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "同学 们 早上 好",
        pinyinPrompt = "Tóngxué men zǎoshang hǎo",
        audioText = "同学们早上好。",
        options = listOf(
            ExerciseOption(id = "u2_s2_p1_q6_o1", text = "Selamat pagi teman-teman sekelas.", isCorrect = true),
            ExerciseOption(id = "u2_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Selamat pagi teman-teman sekelas."
    ),
    Exercise(
        id = "u2_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 是 她 男朋友",
        pinyinPrompt = "Tā shì tā nánpéngyou",
        audioText = "他是她男朋友。",
        options = listOf(
            ExerciseOption(id = "u2_s2_p1_q7_o1", text = "Dia adalah pacar laki-lakinya.", isCorrect = true),
            ExerciseOption(id = "u2_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia adalah pacar laki-lakinya."
    ),
    Exercise(
        id = "u2_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Selamat pagi teman-teman sekelas.\" (arti 们 = ________)",
        hanziPrompt = "同学 们 早上 好",
        pinyinPrompt = "Tóngxué men zǎoshang hǎo",
        audioText = "同学们早上好。",
        options = listOf(
            ExerciseOption(id = "u2_s2_p1_q8_o1", text = "akhiran jamak", isCorrect = true),
            ExerciseOption(id = "u2_s2_p1_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s2_p1_q8_o4", text = "pacar laki-laki", isCorrect = false)
        ),
        correctAnswer = "akhiran jamak"
    ),
    Exercise(
        id = "u2_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Selamat pagi teman-teman sekelas.",
        audioText = "同学们早上好。",
        wordChips = listOf(
            WordChip(id = "u2_s2_p1_q9_c1", hanzi = "同学", pinyin = "Tóngxué"),
            WordChip(id = "u2_s2_p1_q9_c2", hanzi = "们", pinyin = "men"),
            WordChip(id = "u2_s2_p1_q9_c3", hanzi = "早上", pinyin = "zǎoshang"),
            WordChip(id = "u2_s2_p1_q9_c4", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("同学", "们", "早上", "好"),
        correctAnswer = "同学们早上好"
    ),
    Exercise(
        id = "u2_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Dia adalah pacar laki-lakinya.",
        audioText = "他是她男朋友。",
        wordChips = listOf(
            WordChip(id = "u2_s2_p1_q10_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u2_s2_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s2_p1_q10_c3", hanzi = "她", pinyin = "tā"),
            WordChip(id = "u2_s2_p1_q10_c4", hanzi = "男朋友", pinyin = "nánpéngyou")
        ),
        correctOrder = listOf("他", "是", "她", "男朋友"),
        correctAnswer = "他是她男朋友"
    )
)

val bab2Stage2Part2Exercises = listOf(
    Exercise(
        id = "u2_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "们",
        pinyinPrompt = "men",
        audioText = "们",
        options = listOf(
            ExerciseOption(id = "u2_s2_p2_q1_o1", text = "akhiran jamak", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u2_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "akhiran jamak"
    ),
    Exercise(
        id = "u2_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "男朋友",
        pinyinPrompt = "nánpéngyou",
        audioText = "男朋友",
        options = listOf(
            ExerciseOption(id = "u2_s2_p2_q2_o1", text = "pacar laki-laki", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pacar laki-laki"
    ),
    Exercise(
        id = "u2_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s2_p2_mp1", left = "们", leftPinyin = "men", right = "akhiran jamak"),
            MatchPair(id = "u2_s2_p2_mp2", left = "男朋友", leftPinyin = "nánpéngyou", right = "pacar laki-laki"),
            MatchPair(id = "u2_s2_p2_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s2_p2_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "们",
        pinyinPrompt = "men",
        audioText = "们",
        targetWord = "们",
        correctAnswer = "men",
        keyboardKeys = listOf("m", "e", "n")
    ),
    Exercise(
        id = "u2_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "男朋友",
        pinyinPrompt = "nánpéngyou",
        audioText = "男朋友",
        targetWord = "男朋友",
        correctAnswer = "nanpengyou",
        keyboardKeys = listOf("n", "a", "n", "p", "e", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "朋友 们 周末 一起 吃饭 吧",
        pinyinPrompt = "Péngyou men zhōumò yìqǐ chīfàn ba",
        audioText = "朋友们周末一起吃饭吧。",
        options = listOf(
            ExerciseOption(id = "u2_s2_p2_q6_o1", text = "Teman-teman, yuk makan bersama akhir pekan ini.", isCorrect = true),
            ExerciseOption(id = "u2_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Teman-teman, yuk makan bersama akhir pekan ini."
    ),
    Exercise(
        id = "u2_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她 男朋友 是 一名 大学 老师",
        pinyinPrompt = "Tā nánpéngyou shì yìmíng dàxué lǎoshī",
        audioText = "她男朋友是一名大学老师。",
        options = listOf(
            ExerciseOption(id = "u2_s2_p2_q7_o1", text = "Pacarnya adalah seorang dosen universitas.", isCorrect = true),
            ExerciseOption(id = "u2_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Pacarnya adalah seorang dosen universitas."
    ),
    Exercise(
        id = "u2_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Teman-teman, yuk makan bersama akhir pekan ini.\" (arti 们 = ________)",
        hanziPrompt = "朋友 们 周末 一起 吃饭 吧",
        pinyinPrompt = "Péngyou men zhōumò yìqǐ chīfàn ba",
        audioText = "朋友们周末一起吃饭吧。",
        options = listOf(
            ExerciseOption(id = "u2_s2_p2_q8_o1", text = "akhiran jamak", isCorrect = true),
            ExerciseOption(id = "u2_s2_p2_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s2_p2_q8_o4", text = "pacar laki-laki", isCorrect = false)
        ),
        correctAnswer = "akhiran jamak"
    ),
    Exercise(
        id = "u2_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Teman-teman, yuk makan bersama akhir pekan ini.",
        audioText = "朋友们周末一起吃饭吧。",
        wordChips = listOf(
            WordChip(id = "u2_s2_p2_q9_c1", hanzi = "朋友", pinyin = "Péngyou"),
            WordChip(id = "u2_s2_p2_q9_c2", hanzi = "们", pinyin = "men"),
            WordChip(id = "u2_s2_p2_q9_c3", hanzi = "周末", pinyin = "zhōumò"),
            WordChip(id = "u2_s2_p2_q9_c4", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u2_s2_p2_q9_c5", hanzi = "吃饭", pinyin = "chīfàn"),
            WordChip(id = "u2_s2_p2_q9_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("朋友", "们", "周末", "一起", "吃饭", "吧"),
        correctAnswer = "朋友们周末一起吃饭吧"
    ),
    Exercise(
        id = "u2_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Pacarnya adalah seorang dosen universitas.",
        audioText = "她男朋友是一名大学老师。",
        wordChips = listOf(
            WordChip(id = "u2_s2_p2_q10_c1", hanzi = "她", pinyin = "Tā"),
            WordChip(id = "u2_s2_p2_q10_c2", hanzi = "男朋友", pinyin = "nánpéngyou"),
            WordChip(id = "u2_s2_p2_q10_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s2_p2_q10_c4", hanzi = "一名", pinyin = "yìmíng"),
            WordChip(id = "u2_s2_p2_q10_c5", hanzi = "大学", pinyin = "dàxué"),
            WordChip(id = "u2_s2_p2_q10_c6", hanzi = "老师", pinyin = "lǎoshī")
        ),
        correctOrder = listOf("她", "男朋友", "是", "一名", "大学", "老师"),
        correctAnswer = "她男朋友是一名大学老师"
    )
)
