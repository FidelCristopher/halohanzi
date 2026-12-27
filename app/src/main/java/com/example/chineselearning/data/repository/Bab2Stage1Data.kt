package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 1: Teman Sekelas & Sahabat
 * Kosakata: 同学 (tóngxué), 朋友 (péngyou)
 */

val bab2Stage1Part1Exercises = listOf(
    Exercise(
        id = "u2_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "同学",
        pinyinPrompt = "tóngxué",
        audioText = "同学",
        options = listOf(
            ExerciseOption(id = "u2_s1_p1_q1_o1", text = "teman sekelas", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u2_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "teman sekelas"
    ),
    Exercise(
        id = "u2_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "朋友",
        pinyinPrompt = "péngyou",
        audioText = "朋友",
        options = listOf(
            ExerciseOption(id = "u2_s1_p1_q2_o1", text = "teman", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "teman"
    ),
    Exercise(
        id = "u2_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s1_p1_mp1", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s1_p1_mp2", left = "朋友", leftPinyin = "péngyou", right = "teman"),
            MatchPair(id = "u2_s1_p1_mp3", left = "们", leftPinyin = "men", right = "akhiran jamak"),
            MatchPair(id = "u2_s1_p1_mp4", left = "男朋友", leftPinyin = "nánpéngyou", right = "pacar laki-laki")
        )
    ),
    Exercise(
        id = "u2_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "同学",
        pinyinPrompt = "tóngxué",
        audioText = "同学",
        targetWord = "同学",
        correctAnswer = "tongxue",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "u", "e")
    ),
    Exercise(
        id = "u2_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "朋友",
        pinyinPrompt = "péngyou",
        audioText = "朋友",
        targetWord = "朋友",
        correctAnswer = "pengyou",
        keyboardKeys = listOf("p", "e", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 是 我 同学",
        pinyinPrompt = "Tā shì wǒ tóngxué",
        audioText = "他是我同学。",
        options = listOf(
            ExerciseOption(id = "u2_s1_p1_q6_o1", text = "Dia adalah teman sekelas saya.", isCorrect = true),
            ExerciseOption(id = "u2_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia adalah teman sekelas saya."
    ),
    Exercise(
        id = "u2_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 是 好 朋友",
        pinyinPrompt = "Wǒmen shì hǎo péngyou",
        audioText = "我们是好朋友。",
        options = listOf(
            ExerciseOption(id = "u2_s1_p1_q7_o1", text = "Kami adalah sahabat baik.", isCorrect = true),
            ExerciseOption(id = "u2_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kami adalah sahabat baik."
    ),
    Exercise(
        id = "u2_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dia adalah teman sekelas saya.\" (arti 同学 = ________)",
        hanziPrompt = "他 是 我 同学",
        pinyinPrompt = "Tā shì wǒ tóngxué",
        audioText = "他是我同学。",
        options = listOf(
            ExerciseOption(id = "u2_s1_p1_q8_o1", text = "teman sekelas", isCorrect = true),
            ExerciseOption(id = "u2_s1_p1_q8_o2", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q8_o3", text = "akhiran jamak", isCorrect = false),
            ExerciseOption(id = "u2_s1_p1_q8_o4", text = "pacar laki-laki", isCorrect = false)
        ),
        correctAnswer = "teman sekelas"
    ),
    Exercise(
        id = "u2_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dia adalah teman sekelas saya.",
        audioText = "他是我同学。",
        wordChips = listOf(
            WordChip(id = "u2_s1_p1_q9_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u2_s1_p1_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s1_p1_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u2_s1_p1_q9_c4", hanzi = "同学", pinyin = "tóngxué")
        ),
        correctOrder = listOf("他", "是", "我", "同学"),
        correctAnswer = "他是我同学"
    ),
    Exercise(
        id = "u2_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kami adalah sahabat baik.",
        audioText = "我们是好朋友。",
        wordChips = listOf(
            WordChip(id = "u2_s1_p1_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u2_s1_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s1_p1_q10_c3", hanzi = "好", pinyin = "hǎo"),
            WordChip(id = "u2_s1_p1_q10_c4", hanzi = "朋友", pinyin = "péngyou")
        ),
        correctOrder = listOf("我们", "是", "好", "朋友"),
        correctAnswer = "我们是好朋友"
    )
)

val bab2Stage1Part2Exercises = listOf(
    Exercise(
        id = "u2_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "同学",
        pinyinPrompt = "tóngxué",
        audioText = "同学",
        options = listOf(
            ExerciseOption(id = "u2_s1_p2_q1_o1", text = "teman sekelas", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u2_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "teman sekelas"
    ),
    Exercise(
        id = "u2_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "朋友",
        pinyinPrompt = "péngyou",
        audioText = "朋友",
        options = listOf(
            ExerciseOption(id = "u2_s1_p2_q2_o1", text = "teman", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "teman"
    ),
    Exercise(
        id = "u2_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s1_p2_mp1", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s1_p2_mp2", left = "朋友", leftPinyin = "péngyou", right = "teman"),
            MatchPair(id = "u2_s1_p2_mp3", left = "们", leftPinyin = "men", right = "akhiran jamak"),
            MatchPair(id = "u2_s1_p2_mp4", left = "男朋友", leftPinyin = "nánpéngyou", right = "pacar laki-laki")
        )
    ),
    Exercise(
        id = "u2_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "同学",
        pinyinPrompt = "tóngxué",
        audioText = "同学",
        targetWord = "同学",
        correctAnswer = "tongxue",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "u", "e")
    ),
    Exercise(
        id = "u2_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "朋友",
        pinyinPrompt = "péngyou",
        audioText = "朋友",
        targetWord = "朋友",
        correctAnswer = "pengyou",
        keyboardKeys = listOf("p", "e", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u2_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这位 是 我 的 大学 同学",
        pinyinPrompt = "Zhèwèi shì wǒ de dàxué tóngxué",
        audioText = "这位是我的大学同学。",
        options = listOf(
            ExerciseOption(id = "u2_s1_p2_q6_o1", text = "Ini adalah teman sekampus saya.", isCorrect = true),
            ExerciseOption(id = "u2_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ini adalah teman sekampus saya."
    ),
    Exercise(
        id = "u2_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他既是 我 同学 也是 好 朋友",
        pinyinPrompt = "Tājìshì wǒ tóngxué yěshì hǎo péngyou",
        audioText = "他既是我同学也是好朋友。",
        options = listOf(
            ExerciseOption(id = "u2_s1_p2_q7_o1", text = "Dia teman sekelas sekaligus sahabat baik saya.", isCorrect = true),
            ExerciseOption(id = "u2_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia teman sekelas sekaligus sahabat baik saya."
    ),
    Exercise(
        id = "u2_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ini adalah teman sekampus saya.\" (arti 同学 = ________)",
        hanziPrompt = "这位 是 我 的 大学 同学",
        pinyinPrompt = "Zhèwèi shì wǒ de dàxué tóngxué",
        audioText = "这位是我的大学同学。",
        options = listOf(
            ExerciseOption(id = "u2_s1_p2_q8_o1", text = "teman sekelas", isCorrect = true),
            ExerciseOption(id = "u2_s1_p2_q8_o2", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q8_o3", text = "akhiran jamak", isCorrect = false),
            ExerciseOption(id = "u2_s1_p2_q8_o4", text = "pacar laki-laki", isCorrect = false)
        ),
        correctAnswer = "teman sekelas"
    ),
    Exercise(
        id = "u2_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ini adalah teman sekampus saya.",
        audioText = "这位是我的大学同学。",
        wordChips = listOf(
            WordChip(id = "u2_s1_p2_q9_c1", hanzi = "这位", pinyin = "Zhèwèi"),
            WordChip(id = "u2_s1_p2_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s1_p2_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u2_s1_p2_q9_c4", hanzi = "的", pinyin = "de"),
            WordChip(id = "u2_s1_p2_q9_c5", hanzi = "大学", pinyin = "dàxué"),
            WordChip(id = "u2_s1_p2_q9_c6", hanzi = "同学", pinyin = "tóngxué")
        ),
        correctOrder = listOf("这位", "是", "我", "的", "大学", "同学"),
        correctAnswer = "这位是我的大学同学"
    ),
    Exercise(
        id = "u2_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Dia teman sekelas sekaligus sahabat baik saya.",
        audioText = "他既是我同学也是好朋友。",
        wordChips = listOf(
            WordChip(id = "u2_s1_p2_q10_c1", hanzi = "他既是", pinyin = "Tājìshì"),
            WordChip(id = "u2_s1_p2_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u2_s1_p2_q10_c3", hanzi = "同学", pinyin = "tóngxué"),
            WordChip(id = "u2_s1_p2_q10_c4", hanzi = "也是", pinyin = "yěshì"),
            WordChip(id = "u2_s1_p2_q10_c5", hanzi = "好", pinyin = "hǎo"),
            WordChip(id = "u2_s1_p2_q10_c6", hanzi = "朋友", pinyin = "péngyou")
        ),
        correctOrder = listOf("他既是", "我", "同学", "也是", "好", "朋友"),
        correctAnswer = "他既是我同学也是好朋友"
    )
)
