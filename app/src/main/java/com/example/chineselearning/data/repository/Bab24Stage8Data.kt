package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 8: Soal & Salah
 * Kosakata: 题 (tí), 错 (cuò)
 */

val bab24Stage8Part1Exercises = listOf(
    Exercise(
        id = "u24_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "题",
        targetPinyin = "tí",
        targetTranslation = "soal / pertanyaan",
        correctAnswer = "soal / pertanyaan",
        audioToSpeak = "题",
        pictureOptions = listOf(
            PictureOption("u24_s8_p1_p1_1", "soal / pertanyaan", "", R.drawable.art_tour_travel, true),
            PictureOption("u24_s8_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s8_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u24_s8_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "错",
        targetPinyin = "cuò",
        targetTranslation = "salah",
        correctAnswer = "salah",
        audioToSpeak = "错",
        pictureOptions = listOf(
            PictureOption("u24_s8_p1_p2_1", "salah", "", R.drawable.art_two_friends, true),
            PictureOption("u24_s8_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s8_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u24_s8_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s8_p1_q3_1", "题", "tí", "soal / pertanyaan"),
            MatchPairItem("u24_s8_p1_q3_2", "错", "cuò", "salah"),
            MatchPairItem("u24_s8_p1_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s8_p1_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "soal / pertanyaan",
        sentenceWithBlank = "题 (________)",
        targetHanzi = "题",
        targetPinyin = "tí",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "题"
    ),
    Exercise(
        id = "u24_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "salah",
        sentenceWithBlank = "错 (________)",
        targetHanzi = "错",
        targetPinyin = "cuò",
        correctAnswer = "cuo",
        keyboardKeys = listOf("c", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "错"
    ),
    Exercise(
        id = "u24_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 道 题 不太 难",
        targetPinyin = "Zhè dào tí bútài nán",
        targetTranslation = "Soal ini tidak terlalu sulit.",
        options = listOf(
            "Soal ini tidak terlalu sulit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Soal ini tidak terlalu sulit.",
        audioToSpeak = "这道题不太难。"
    ),
    Exercise(
        id = "u24_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没关系 做错 了 再 改",
        targetPinyin = "Méiguānxi zuòcuò le zài gǎi",
        targetTranslation = "Tidak apa-apa, kalau salah tinggal diperbaiki.",
        options = listOf(
            "Tidak apa-apa, kalau salah tinggal diperbaiki.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak apa-apa, kalau salah tinggal diperbaiki.",
        audioToSpeak = "没关系做错了再改。"
    ),
    Exercise(
        id = "u24_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 道 题 不太 难",
        targetPinyin = "Zhè dào tí bútài nán",
        targetTranslation = "Soal ini tidak terlalu sulit.",
        sentenceWithBlank = "Soal ini tidak terlalu sulit. (arti 题 = ________)",
        options = listOf("soal", "SMA", "kelas", "ruang kelas"),
        correctAnswer = "soal",
        audioToSpeak = "这道题不太难。"
    ),
    Exercise(
        id = "u24_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Soal ini tidak terlalu sulit.",
        targetHanzi = "这 道 题 不太 难",
        targetPinyin = "Zhè dào tí bútài nán",
        wordChips = listOf("这:Zhè", "道:dào", "题:tí", "不太:bútài", "难:nán"),
        correctAnswer = "这,道,题,不太,难",
        illustrationRes = 0,
        audioToSpeak = "这道题不太难。"
    ),
    Exercise(
        id = "u24_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidak apa-apa, kalau salah tinggal diperbaiki.",
        targetHanzi = "没关系 做错 了 再 改",
        targetPinyin = "Méiguānxi zuòcuò le zài gǎi",
        wordChips = listOf("没关系:Méiguānxi", "做错:zuòcuò", "了:le", "再:zài", "改:gǎi"),
        correctAnswer = "没关系,做错,了,再,改",
        audioToSpeak = "没关系做错了再改。"
    )
)

val bab24Stage8Part2Exercises = listOf(
    Exercise(
        id = "u24_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "题",
        targetPinyin = "tí",
        targetTranslation = "soal / pertanyaan",
        correctAnswer = "soal / pertanyaan",
        audioToSpeak = "题",
        pictureOptions = listOf(
            PictureOption("u24_s8_p2_p1_1", "soal / pertanyaan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u24_s8_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s8_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u24_s8_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "错",
        targetPinyin = "cuò",
        targetTranslation = "salah",
        correctAnswer = "salah",
        audioToSpeak = "错",
        pictureOptions = listOf(
            PictureOption("u24_s8_p2_p2_1", "salah", "", R.drawable.art_work_clipboard, true),
            PictureOption("u24_s8_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s8_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u24_s8_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s8_p2_q3_1", "题", "tí", "soal / pertanyaan"),
            MatchPairItem("u24_s8_p2_q3_2", "错", "cuò", "salah"),
            MatchPairItem("u24_s8_p2_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s8_p2_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "soal / pertanyaan",
        sentenceWithBlank = "题 (________)",
        targetHanzi = "题",
        targetPinyin = "tí",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "题"
    ),
    Exercise(
        id = "u24_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "salah",
        sentenceWithBlank = "错 (________)",
        targetHanzi = "错",
        targetPinyin = "cuò",
        correctAnswer = "cuo",
        keyboardKeys = listOf("c", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "错"
    ),
    Exercise(
        id = "u24_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天的 练习 题我 全都 做完 了",
        targetPinyin = "Jīntiānde liànxí tíwǒ quándōu zuòwán le",
        targetTranslation = "Semua soal latihan hari ini sudah saya selesaikan.",
        options = listOf(
            "Semua soal latihan hari ini sudah saya selesaikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua soal latihan hari ini sudah saya selesaikan.",
        audioToSpeak = "今天的练习题我全都做完了。"
    ),
    Exercise(
        id = "u24_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把错 题记 下来 复习 效果 特别好",
        targetPinyin = "Bǎcuò tíjì xiàlái fùxí xiàoguǒ tèbiéhǎo",
        targetTranslation = "Mencatat soal yang salah membuat hasil belajar jauh lebih efektif.",
        options = listOf(
            "Mencatat soal yang salah membuat hasil belajar jauh lebih efektif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mencatat soal yang salah membuat hasil belajar jauh lebih efektif.",
        audioToSpeak = "把错题记下来复习效果特别好。"
    ),
    Exercise(
        id = "u24_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天的 练习 题我 全都 做完 了",
        targetPinyin = "Jīntiānde liànxí tíwǒ quándōu zuòwán le",
        targetTranslation = "Semua soal latihan hari ini sudah saya selesaikan.",
        sentenceWithBlank = "Semua soal latihan hari ini sudah saya selesaikan. (arti 题 = ________)",
        options = listOf("soal", "SMA", "kelas", "ruang kelas"),
        correctAnswer = "soal",
        audioToSpeak = "今天的练习题我全都做完了。"
    ),
    Exercise(
        id = "u24_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua soal latihan hari ini sudah saya selesaikan.",
        targetHanzi = "今天的 练习 题我 全都 做完 了",
        targetPinyin = "Jīntiānde liànxí tíwǒ quándōu zuòwán le",
        wordChips = listOf("今天的:Jīntiānde", "练习:liànxí", "题我:tíwǒ", "全都:quándōu", "做完:zuòwán", "了:le"),
        correctAnswer = "今天的,练习,题我,全都,做完,了",
        illustrationRes = 0,
        audioToSpeak = "今天的练习题我全都做完了。"
    ),
    Exercise(
        id = "u24_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mencatat soal yang salah membuat hasil belajar jauh lebih efektif.",
        targetHanzi = "把错 题记 下来 复习 效果 特别好",
        targetPinyin = "Bǎcuò tíjì xiàlái fùxí xiàoguǒ tèbiéhǎo",
        wordChips = listOf("把错:Bǎcuò", "题记:tíjì", "下来:xiàlái", "复习:fùxí", "效果:xiàoguǒ", "特别好:tèbiéhǎo"),
        correctAnswer = "把错,题记,下来,复习,效果,特别好",
        audioToSpeak = "把错题记下来复习效果特别好。"
    )
)
