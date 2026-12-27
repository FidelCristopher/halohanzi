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
        title = "Pilih gambar yang benar",
        targetHanzi = "们",
        targetPinyin = "men",
        targetTranslation = "akhiran jamak",
        correctAnswer = "akhiran jamak",
        audioToSpeak = "们",
        pictureOptions = listOf(
            PictureOption("u2_s2_p1_p1_1", "akhiran jamak", "", R.drawable.art_time_clock, true),
            PictureOption("u2_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u2_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u2_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u2_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        targetTranslation = "pacar laki-laki",
        correctAnswer = "pacar laki-laki",
        audioToSpeak = "男朋友",
        pictureOptions = listOf(
            PictureOption("u2_s2_p1_p2_1", "pacar laki-laki", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u2_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u2_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u2_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s2_p1_q3_1", "们", "men", "akhiran jamak"),
            MatchPairItem("u2_s2_p1_q3_2", "男朋友", "nánpéngyou", "pacar laki-laki"),
            MatchPairItem("u2_s2_p1_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s2_p1_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran jamak",
        sentenceWithBlank = "们 (________)",
        targetHanzi = "们",
        targetPinyin = "men",
        correctAnswer = "men",
        keyboardKeys = listOf("m", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "们"
    ),
    Exercise(
        id = "u2_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pacar laki-laki",
        sentenceWithBlank = "男朋友 (________)",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        correctAnswer = "nanpengyou",
        keyboardKeys = listOf("n", "a", "p", "e", "g", "y", "o", "u", "i", "b", "d", "h"),
        audioToSpeak = "男朋友"
    ),
    Exercise(
        id = "u2_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "同学 们 早上 好",
        targetPinyin = "Tóngxué men zǎoshang hǎo",
        targetTranslation = "Selamat pagi teman-teman sekelas.",
        options = listOf(
            "Selamat pagi teman-teman sekelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat pagi teman-teman sekelas.",
        audioToSpeak = "同学们早上好。"
    ),
    Exercise(
        id = "u2_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 她 男朋友",
        targetPinyin = "Tā shì tā nánpéngyou",
        targetTranslation = "Dia adalah pacar laki-lakinya.",
        options = listOf(
            "Dia adalah pacar laki-lakinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah pacar laki-lakinya.",
        audioToSpeak = "他是她男朋友。"
    ),
    Exercise(
        id = "u2_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "同学 们 早上 好",
        targetPinyin = "Tóngxué men zǎoshang hǎo",
        targetTranslation = "Selamat pagi teman-teman sekelas.",
        sentenceWithBlank = "Selamat pagi teman-teman sekelas. (arti 们 = ________)",
        options = listOf("akhiran jamak", "teman sekelas", "teman", "pacar laki-laki"),
        correctAnswer = "akhiran jamak",
        audioToSpeak = "同学们早上好。"
    ),
    Exercise(
        id = "u2_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat pagi teman-teman sekelas.",
        targetHanzi = "同学 们 早上 好",
        targetPinyin = "Tóngxué men zǎoshang hǎo",
        wordChips = listOf("同学:Tóngxué", "们:men", "早上:zǎoshang", "好:hǎo"),
        correctAnswer = "同学,们,早上,好",
        illustrationRes = 0,
        audioToSpeak = "同学们早上好。"
    ),
    Exercise(
        id = "u2_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia adalah pacar laki-lakinya.",
        targetHanzi = "他 是 她 男朋友",
        targetPinyin = "Tā shì tā nánpéngyou",
        wordChips = listOf("他:Tā", "是:shì", "她:tā", "男朋友:nánpéngyou"),
        correctAnswer = "他,是,她,男朋友",
        audioToSpeak = "他是她男朋友。"
    )
)

val bab2Stage2Part2Exercises = listOf(
    Exercise(
        id = "u2_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "们",
        targetPinyin = "men",
        targetTranslation = "akhiran jamak",
        correctAnswer = "akhiran jamak",
        audioToSpeak = "们",
        pictureOptions = listOf(
            PictureOption("u2_s2_p2_p1_1", "akhiran jamak", "", R.drawable.art_time_clock, true),
            PictureOption("u2_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u2_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u2_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u2_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        targetTranslation = "pacar laki-laki",
        correctAnswer = "pacar laki-laki",
        audioToSpeak = "男朋友",
        pictureOptions = listOf(
            PictureOption("u2_s2_p2_p2_1", "pacar laki-laki", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u2_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u2_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u2_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s2_p2_q3_1", "们", "men", "akhiran jamak"),
            MatchPairItem("u2_s2_p2_q3_2", "男朋友", "nánpéngyou", "pacar laki-laki"),
            MatchPairItem("u2_s2_p2_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s2_p2_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran jamak",
        sentenceWithBlank = "们 (________)",
        targetHanzi = "们",
        targetPinyin = "men",
        correctAnswer = "men",
        keyboardKeys = listOf("m", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "们"
    ),
    Exercise(
        id = "u2_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pacar laki-laki",
        sentenceWithBlank = "男朋友 (________)",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        correctAnswer = "nanpengyou",
        keyboardKeys = listOf("n", "a", "p", "e", "g", "y", "o", "u", "i", "b", "d", "h"),
        audioToSpeak = "男朋友"
    ),
    Exercise(
        id = "u2_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 们 周末 一起 吃饭 吧",
        targetPinyin = "Péngyou men zhōumò yìqǐ chīfàn ba",
        targetTranslation = "Teman-teman, yuk makan bersama akhir pekan ini.",
        options = listOf(
            "Teman-teman, yuk makan bersama akhir pekan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman-teman, yuk makan bersama akhir pekan ini.",
        audioToSpeak = "朋友们周末一起吃饭吧。"
    ),
    Exercise(
        id = "u2_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 男朋友 是 一名 大学 老师",
        targetPinyin = "Tā nánpéngyou shì yìmíng dàxué lǎoshī",
        targetTranslation = "Pacarnya adalah seorang dosen universitas.",
        options = listOf(
            "Pacarnya adalah seorang dosen universitas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pacarnya adalah seorang dosen universitas.",
        audioToSpeak = "她男朋友是一名大学老师。"
    ),
    Exercise(
        id = "u2_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "朋友 们 周末 一起 吃饭 吧",
        targetPinyin = "Péngyou men zhōumò yìqǐ chīfàn ba",
        targetTranslation = "Teman-teman, yuk makan bersama akhir pekan ini.",
        sentenceWithBlank = "Teman-teman, yuk makan bersama akhir pekan ini. (arti 们 = ________)",
        options = listOf("akhiran jamak", "teman sekelas", "teman", "pacar laki-laki"),
        correctAnswer = "akhiran jamak",
        audioToSpeak = "朋友们周末一起吃饭吧。"
    ),
    Exercise(
        id = "u2_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman-teman, yuk makan bersama akhir pekan ini.",
        targetHanzi = "朋友 们 周末 一起 吃饭 吧",
        targetPinyin = "Péngyou men zhōumò yìqǐ chīfàn ba",
        wordChips = listOf("朋友:Péngyou", "们:men", "周末:zhōumò", "一起:yìqǐ", "吃饭:chīfàn", "吧:ba"),
        correctAnswer = "朋友,们,周末,一起,吃饭,吧",
        illustrationRes = 0,
        audioToSpeak = "朋友们周末一起吃饭吧。"
    ),
    Exercise(
        id = "u2_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pacarnya adalah seorang dosen universitas.",
        targetHanzi = "她 男朋友 是 一名 大学 老师",
        targetPinyin = "Tā nánpéngyou shì yìmíng dàxué lǎoshī",
        wordChips = listOf("她:Tā", "男朋友:nánpéngyou", "是:shì", "一名:yìmíng", "大学:dàxué", "老师:lǎoshī"),
        correctAnswer = "她,男朋友,是,一名,大学,老师",
        audioToSpeak = "她男朋友是一名大学老师。"
    )
)
