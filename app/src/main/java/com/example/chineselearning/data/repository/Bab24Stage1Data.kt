package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 1: SMA & Kelas
 * Kosakata: 高中 (gāozhōng), 班 (bān)
 */

val bab24Stage1Part1Exercises = listOf(
    Exercise(
        id = "u24_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s1_p1_p1_1", "SMA", "", R.drawable.art_two_friends, true),
            PictureOption("u24_s1_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u24_s1_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s1_p1_p2_1", "kelas / rombongan", "", R.drawable.art_person_guru, true),
            PictureOption("u24_s1_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s1_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u24_s1_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s1_p1_q3_1", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s1_p1_q3_2", "班", "bān", "kelas / rombongan"),
            MatchPairItem("u24_s1_p1_q3_3", "教室", "jiàoshì", "ruang kelas"),
            MatchPairItem("u24_s1_p1_q3_4", "开学", "kāixué", "masuk sekolah / awal semester")
        )
    ),
    Exercise(
        id = "u24_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SMA",
        sentenceWithBlank = "高中 (________)",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        correctAnswer = "gaozhong",
        keyboardKeys = listOf("g", "a", "o", "z", "h", "n", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "高中"
    ),
    Exercise(
        id = "u24_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelas / rombongan",
        sentenceWithBlank = "班 (________)",
        targetHanzi = "班",
        targetPinyin = "bān",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "班"
    ),
    Exercise(
        id = "u24_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 今年 上 高中",
        targetPinyin = "Mèimei jīnnián shàng gāozhōng",
        targetTranslation = "Adik perempuan tahun ini masuk SMA.",
        options = listOf(
            "Adik perempuan tahun ini masuk SMA.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik perempuan tahun ini masuk SMA.",
        audioToSpeak = "妹妹今年上高中。"
    ),
    Exercise(
        id = "u24_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班 有 二十 人",
        targetPinyin = "Wǒmen bān yǒu èrshí rén",
        targetTranslation = "Kelas kami ada dua puluh orang.",
        options = listOf(
            "Kelas kami ada dua puluh orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kelas kami ada dua puluh orang.",
        audioToSpeak = "我们班有二十人。"
    ),
    Exercise(
        id = "u24_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹 今年 上 高中",
        targetPinyin = "Mèimei jīnnián shàng gāozhōng",
        targetTranslation = "Adik perempuan tahun ini masuk SMA.",
        sentenceWithBlank = "Adik perempuan tahun ini masuk SMA. (arti 高中 = ________)",
        options = listOf("SMA", "kelas", "ruang kelas", "masuk sekolah"),
        correctAnswer = "SMA",
        audioToSpeak = "妹妹今年上高中。"
    ),
    Exercise(
        id = "u24_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan tahun ini masuk SMA.",
        targetHanzi = "妹妹 今年 上 高中",
        targetPinyin = "Mèimei jīnnián shàng gāozhōng",
        wordChips = listOf("妹妹:Mèimei", "今年:jīnnián", "上:shàng", "高中:gāozhōng"),
        correctAnswer = "妹妹,今年,上,高中",
        illustrationRes = 0,
        audioToSpeak = "妹妹今年上高中。"
    ),
    Exercise(
        id = "u24_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kelas kami ada dua puluh orang.",
        targetHanzi = "我们 班 有 二十 人",
        targetPinyin = "Wǒmen bān yǒu èrshí rén",
        wordChips = listOf("我们:Wǒmen", "班:bān", "有:yǒu", "二十:èrshí", "人:rén"),
        correctAnswer = "我们,班,有,二十,人",
        audioToSpeak = "我们班有二十人。"
    )
)

val bab24Stage1Part2Exercises = listOf(
    Exercise(
        id = "u24_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s1_p2_p1_1", "SMA", "", R.drawable.art_work_clipboard, true),
            PictureOption("u24_s1_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s1_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u24_s1_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s1_p2_p2_1", "kelas / rombongan", "", R.drawable.art_person_guru, true),
            PictureOption("u24_s1_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s1_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u24_s1_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s1_p2_q3_1", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s1_p2_q3_2", "班", "bān", "kelas / rombongan"),
            MatchPairItem("u24_s1_p2_q3_3", "教室", "jiàoshì", "ruang kelas"),
            MatchPairItem("u24_s1_p2_q3_4", "开学", "kāixué", "masuk sekolah / awal semester")
        )
    ),
    Exercise(
        id = "u24_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SMA",
        sentenceWithBlank = "高中 (________)",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        correctAnswer = "gaozhong",
        keyboardKeys = listOf("g", "a", "o", "z", "h", "n", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "高中"
    ),
    Exercise(
        id = "u24_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelas / rombongan",
        sentenceWithBlank = "班 (________)",
        targetHanzi = "班",
        targetPinyin = "bān",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "班"
    ),
    Exercise(
        id = "u24_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我高中 时候 认识了 很多 好 朋友",
        targetPinyin = "Wǒgāozhōng shíhou rènshile hěnduō hǎo péngyou",
        targetTranslation = "Saat SMA saya mengenal banyak sahabat baik.",
        options = listOf(
            "Saat SMA saya mengenal banyak sahabat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat SMA saya mengenal banyak sahabat baik.",
        audioToSpeak = "我高中时候认识了很多好朋友。"
    ),
    Exercise(
        id = "u24_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 汉语 班的 气氛 非常 活跃",
        targetPinyin = "Wǒmen Hànyǔ bānde qìfēn fēicháng huóyuè",
        targetTranslation = "Suasana kelas bahasa Mandarin kami sangat hidup.",
        options = listOf(
            "Suasana kelas bahasa Mandarin kami sangat hidup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suasana kelas bahasa Mandarin kami sangat hidup.",
        audioToSpeak = "我们汉语班的气氛非常活跃。"
    ),
    Exercise(
        id = "u24_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我高中 时候 认识了 很多 好 朋友",
        targetPinyin = "Wǒgāozhōng shíhou rènshile hěnduō hǎo péngyou",
        targetTranslation = "Saat SMA saya mengenal banyak sahabat baik.",
        sentenceWithBlank = "Saat SMA saya mengenal banyak sahabat baik. (arti 高中 = ________)",
        options = listOf("SMA", "kelas", "ruang kelas", "masuk sekolah"),
        correctAnswer = "SMA",
        audioToSpeak = "我高中时候认识了很多好朋友。"
    ),
    Exercise(
        id = "u24_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat SMA saya mengenal banyak sahabat baik.",
        targetHanzi = "我高中 时候 认识了 很多 好 朋友",
        targetPinyin = "Wǒgāozhōng shíhou rènshile hěnduō hǎo péngyou",
        wordChips = listOf("我高中:Wǒgāozhōng", "时候:shíhou", "认识了:rènshile", "很多:hěnduō", "好:hǎo", "朋友:péngyou"),
        correctAnswer = "我高中,时候,认识了,很多,好,朋友",
        illustrationRes = 0,
        audioToSpeak = "我高中时候认识了很多好朋友。"
    ),
    Exercise(
        id = "u24_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Suasana kelas bahasa Mandarin kami sangat hidup.",
        targetHanzi = "我们 汉语 班的 气氛 非常 活跃",
        targetPinyin = "Wǒmen Hànyǔ bānde qìfēn fēicháng huóyuè",
        wordChips = listOf("我们:Wǒmen", "汉语:Hànyǔ", "班的:bānde", "气氛:qìfēn", "非常:fēicháng", "活跃:huóyuè"),
        correctAnswer = "我们,汉语,班的,气氛,非常,活跃",
        audioToSpeak = "我们汉语班的气氛非常活跃。"
    )
)
