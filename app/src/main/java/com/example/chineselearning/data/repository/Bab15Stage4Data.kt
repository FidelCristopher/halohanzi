package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 4: Bertanya, Pertanyaan & Anda
 * Kosakata: 问 (wèn), 问题 (wèntí), 您 (nín)
 */

val bab15Stage4Part1Exercises = listOf(
    Exercise(
        id = "u15_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "问",
        pinyinPrompt = "wèn",
        audioText = "问",
        options = listOf(
            ExerciseOption(id = "u15_s4_p1_q1_o1", text = "bertanya", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u15_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bertanya"
    ),
    Exercise(
        id = "u15_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "问题",
        pinyinPrompt = "wèntí",
        audioText = "问题",
        options = listOf(
            ExerciseOption(id = "u15_s4_p1_q2_o1", text = "pertanyaan / masalah", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u15_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pertanyaan / masalah"
    ),
    Exercise(
        id = "u15_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s4_p1_mp1", left = "问", leftPinyin = "wèn", right = "bertanya"),
            MatchPair(id = "u15_s4_p1_mp2", left = "问题", leftPinyin = "wèntí", right = "pertanyaan / masalah"),
            MatchPair(id = "u15_s4_p1_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s4_p1_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "问",
        pinyinPrompt = "wèn",
        audioText = "问",
        targetWord = "问",
        correctAnswer = "wen",
        keyboardKeys = listOf("w", "e", "n")
    ),
    Exercise(
        id = "u15_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "问题",
        pinyinPrompt = "wèntí",
        audioText = "问题",
        targetWord = "问题",
        correctAnswer = "wenti",
        keyboardKeys = listOf("w", "e", "n", "t", "i")
    ),
    Exercise(
        id = "u15_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "有 不懂 的 就 问",
        pinyinPrompt = "Yǒu bùdǒng de jiù wèn",
        audioText = "有不懂的就问。",
        options = listOf(
            ExerciseOption(id = "u15_s4_p1_q6_o1", text = "Kalau ada yang tidak paham langsung tanya.", isCorrect = true),
            ExerciseOption(id = "u15_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kalau ada yang tidak paham langsung tanya."
    ),
    Exercise(
        id = "u15_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "您 找 哪位 老师",
        pinyinPrompt = "Nín zhǎo nǎwèi lǎoshī",
        audioText = "您找哪位老师。",
        options = listOf(
            ExerciseOption(id = "u15_s4_p1_q7_o1", text = "Anda mencari guru yang mana?", isCorrect = true),
            ExerciseOption(id = "u15_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Anda mencari guru yang mana?"
    ),
    Exercise(
        id = "u15_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kalau ada yang tidak paham langsung tanya.\" (arti 问 = ________)",
        hanziPrompt = "有 不懂 的 就 问",
        pinyinPrompt = "Yǒu bùdǒng de jiù wèn",
        audioText = "有不懂的就问。",
        options = listOf(
            ExerciseOption(id = "u15_s4_p1_q8_o1", text = "bertanya", isCorrect = true),
            ExerciseOption(id = "u15_s4_p1_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s4_p1_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "bertanya"
    ),
    Exercise(
        id = "u15_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kalau ada yang tidak paham langsung tanya.",
        audioText = "有不懂的就问。",
        wordChips = listOf(
            WordChip(id = "u15_s4_p1_q9_c1", hanzi = "有", pinyin = "Yǒu"),
            WordChip(id = "u15_s4_p1_q9_c2", hanzi = "不懂", pinyin = "bùdǒng"),
            WordChip(id = "u15_s4_p1_q9_c3", hanzi = "的", pinyin = "de"),
            WordChip(id = "u15_s4_p1_q9_c4", hanzi = "就", pinyin = "jiù"),
            WordChip(id = "u15_s4_p1_q9_c5", hanzi = "问", pinyin = "wèn")
        ),
        correctOrder = listOf("有", "不懂", "的", "就", "问"),
        correctAnswer = "有不懂的就问"
    ),
    Exercise(
        id = "u15_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Anda mencari guru yang mana?",
        audioText = "您找哪位老师。",
        wordChips = listOf(
            WordChip(id = "u15_s4_p1_q10_c1", hanzi = "您", pinyin = "Nín"),
            WordChip(id = "u15_s4_p1_q10_c2", hanzi = "找", pinyin = "zhǎo"),
            WordChip(id = "u15_s4_p1_q10_c3", hanzi = "哪位", pinyin = "nǎwèi"),
            WordChip(id = "u15_s4_p1_q10_c4", hanzi = "老师", pinyin = "lǎoshī")
        ),
        correctOrder = listOf("您", "找", "哪位", "老师"),
        correctAnswer = "您找哪位老师"
    )
)

val bab15Stage4Part2Exercises = listOf(
    Exercise(
        id = "u15_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "问题",
        pinyinPrompt = "wèntí",
        audioText = "问题",
        options = listOf(
            ExerciseOption(id = "u15_s4_p2_q1_o1", text = "pertanyaan / masalah", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u15_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pertanyaan / masalah"
    ),
    Exercise(
        id = "u15_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "您",
        pinyinPrompt = "nín",
        audioText = "您",
        options = listOf(
            ExerciseOption(id = "u15_s4_p2_q2_o1", text = "Anda (sopan)", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u15_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Anda (sopan)"
    ),
    Exercise(
        id = "u15_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s4_p2_mp1", left = "问题", leftPinyin = "wèntí", right = "pertanyaan / masalah"),
            MatchPair(id = "u15_s4_p2_mp2", left = "您", leftPinyin = "nín", right = "Anda (sopan)"),
            MatchPair(id = "u15_s4_p2_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s4_p2_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "问题",
        pinyinPrompt = "wèntí",
        audioText = "问题",
        targetWord = "问题",
        correctAnswer = "wenti",
        keyboardKeys = listOf("w", "e", "n", "t", "i")
    ),
    Exercise(
        id = "u15_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "您",
        pinyinPrompt = "nín",
        audioText = "您",
        targetWord = "您",
        correctAnswer = "nin",
        keyboardKeys = listOf("n", "i", "n")
    ),
    Exercise(
        id = "u15_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "老师 我有 一个 语法 问题 想问您",
        pinyinPrompt = "Lǎoshī wǒyǒu yígè yǔfǎ wèntí xiǎngwènnín",
        audioText = "老师我有一个语法问题想问您。",
        options = listOf(
            ExerciseOption(id = "u15_s4_p2_q6_o1", text = "Guru, saya punya satu pertanyaan tata bahasa untuk Anda.", isCorrect = true),
            ExerciseOption(id = "u15_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Guru, saya punya satu pertanyaan tata bahasa untuk Anda."
    ),
    Exercise(
        id = "u15_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "谢谢 您的 热情 帮助 辛苦 了",
        pinyinPrompt = "Xièxie nínde rèqíng bāngzhù xīnkǔ le",
        audioText = "谢谢您的热情帮助辛苦了。",
        options = listOf(
            ExerciseOption(id = "u15_s4_p2_q7_o1", text = "Terima kasih banyak atas bantuan ramah Anda.", isCorrect = true),
            ExerciseOption(id = "u15_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Terima kasih banyak atas bantuan ramah Anda."
    ),
    Exercise(
        id = "u15_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Guru, saya punya satu pertanyaan tata bahasa untuk Anda.\" (arti 问题 = ________)",
        hanziPrompt = "老师 我有 一个 语法 问题 想问您",
        pinyinPrompt = "Lǎoshī wǒyǒu yígè yǔfǎ wèntí xiǎngwènnín",
        audioText = "老师我有一个语法问题想问您。",
        options = listOf(
            ExerciseOption(id = "u15_s4_p2_q8_o1", text = "pertanyaan", isCorrect = true),
            ExerciseOption(id = "u15_s4_p2_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s4_p2_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "pertanyaan"
    ),
    Exercise(
        id = "u15_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Guru, saya punya satu pertanyaan tata bahasa untuk Anda.",
        audioText = "老师我有一个语法问题想问您。",
        wordChips = listOf(
            WordChip(id = "u15_s4_p2_q9_c1", hanzi = "老师", pinyin = "Lǎoshī"),
            WordChip(id = "u15_s4_p2_q9_c2", hanzi = "我有", pinyin = "wǒyǒu"),
            WordChip(id = "u15_s4_p2_q9_c3", hanzi = "一个", pinyin = "yígè"),
            WordChip(id = "u15_s4_p2_q9_c4", hanzi = "语法", pinyin = "yǔfǎ"),
            WordChip(id = "u15_s4_p2_q9_c5", hanzi = "问题", pinyin = "wèntí"),
            WordChip(id = "u15_s4_p2_q9_c6", hanzi = "想问您", pinyin = "xiǎngwènnín")
        ),
        correctOrder = listOf("老师", "我有", "一个", "语法", "问题", "想问您"),
        correctAnswer = "老师我有一个语法问题想问您"
    ),
    Exercise(
        id = "u15_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Terima kasih banyak atas bantuan ramah Anda.",
        audioText = "谢谢您的热情帮助辛苦了。",
        wordChips = listOf(
            WordChip(id = "u15_s4_p2_q10_c1", hanzi = "谢谢", pinyin = "Xièxie"),
            WordChip(id = "u15_s4_p2_q10_c2", hanzi = "您的", pinyin = "nínde"),
            WordChip(id = "u15_s4_p2_q10_c3", hanzi = "热情", pinyin = "rèqíng"),
            WordChip(id = "u15_s4_p2_q10_c4", hanzi = "帮助", pinyin = "bāngzhù"),
            WordChip(id = "u15_s4_p2_q10_c5", hanzi = "辛苦", pinyin = "xīnkǔ"),
            WordChip(id = "u15_s4_p2_q10_c6", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("谢谢", "您的", "热情", "帮助", "辛苦", "了"),
        correctAnswer = "谢谢您的热情帮助辛苦了"
    )
)
