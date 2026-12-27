package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 8: Usia & Tahun Ini
 * Kosakata: 岁 (suì), 今年 (jīnnián)
 */

val bab3Stage8Part1Exercises = listOf(
    Exercise(
        id = "u3_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "岁",
        pinyinPrompt = "suì",
        audioText = "岁",
        options = listOf(
            ExerciseOption(id = "u3_s8_p1_q1_o1", text = "tahun (usia)", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u3_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun (usia)"
    ),
    Exercise(
        id = "u3_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "今年",
        pinyinPrompt = "jīnnián",
        audioText = "今年",
        options = listOf(
            ExerciseOption(id = "u3_s8_p1_q2_o1", text = "tahun ini", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u3_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun ini"
    ),
    Exercise(
        id = "u3_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s8_p1_mp1", left = "岁", leftPinyin = "suì", right = "tahun (usia)"),
            MatchPair(id = "u3_s8_p1_mp2", left = "今年", leftPinyin = "jīnnián", right = "tahun ini"),
            MatchPair(id = "u3_s8_p1_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s8_p1_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "岁",
        pinyinPrompt = "suì",
        audioText = "岁",
        targetWord = "岁",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i")
    ),
    Exercise(
        id = "u3_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "今年",
        pinyinPrompt = "jīnnián",
        audioText = "今年",
        targetWord = "今年",
        correctAnswer = "jinnian",
        keyboardKeys = listOf("j", "i", "n", "n", "i", "a", "n")
    ),
    Exercise(
        id = "u3_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "妹妹 今年 八 岁",
        pinyinPrompt = "Mèimei jīnnián bā suì",
        audioText = "妹妹今年八岁。",
        options = listOf(
            ExerciseOption(id = "u3_s8_p1_q6_o1", text = "Adik perempuan tahun ini delapan tahun.", isCorrect = true),
            ExerciseOption(id = "u3_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik perempuan tahun ini delapan tahun."
    ),
    Exercise(
        id = "u3_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今年 我 二十 岁",
        pinyinPrompt = "Jīnnián wǒ èrshí suì",
        audioText = "今年我二十岁。",
        options = listOf(
            ExerciseOption(id = "u3_s8_p1_q7_o1", text = "Tahun ini saya berumur dua puluh tahun.", isCorrect = true),
            ExerciseOption(id = "u3_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tahun ini saya berumur dua puluh tahun."
    ),
    Exercise(
        id = "u3_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Adik perempuan tahun ini delapan tahun.\" (arti 岁 = ________)",
        hanziPrompt = "妹妹 今年 八 岁",
        pinyinPrompt = "Mèimei jīnnián bā suì",
        audioText = "妹妹今年八岁。",
        options = listOf(
            ExerciseOption(id = "u3_s8_p1_q8_o1", text = "tahun (usia)", isCorrect = true),
            ExerciseOption(id = "u3_s8_p1_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s8_p1_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "tahun (usia)"
    ),
    Exercise(
        id = "u3_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Adik perempuan tahun ini delapan tahun.",
        audioText = "妹妹今年八岁。",
        wordChips = listOf(
            WordChip(id = "u3_s8_p1_q9_c1", hanzi = "妹妹", pinyin = "Mèimei"),
            WordChip(id = "u3_s8_p1_q9_c2", hanzi = "今年", pinyin = "jīnnián"),
            WordChip(id = "u3_s8_p1_q9_c3", hanzi = "八", pinyin = "bā"),
            WordChip(id = "u3_s8_p1_q9_c4", hanzi = "岁", pinyin = "suì")
        ),
        correctOrder = listOf("妹妹", "今年", "八", "岁"),
        correctAnswer = "妹妹今年八岁"
    ),
    Exercise(
        id = "u3_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tahun ini saya berumur dua puluh tahun.",
        audioText = "今年我二十岁。",
        wordChips = listOf(
            WordChip(id = "u3_s8_p1_q10_c1", hanzi = "今年", pinyin = "Jīnnián"),
            WordChip(id = "u3_s8_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u3_s8_p1_q10_c3", hanzi = "二十", pinyin = "èrshí"),
            WordChip(id = "u3_s8_p1_q10_c4", hanzi = "岁", pinyin = "suì")
        ),
        correctOrder = listOf("今年", "我", "二十", "岁"),
        correctAnswer = "今年我二十岁"
    )
)

val bab3Stage8Part2Exercises = listOf(
    Exercise(
        id = "u3_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "岁",
        pinyinPrompt = "suì",
        audioText = "岁",
        options = listOf(
            ExerciseOption(id = "u3_s8_p2_q1_o1", text = "tahun (usia)", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u3_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun (usia)"
    ),
    Exercise(
        id = "u3_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "今年",
        pinyinPrompt = "jīnnián",
        audioText = "今年",
        options = listOf(
            ExerciseOption(id = "u3_s8_p2_q2_o1", text = "tahun ini", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u3_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun ini"
    ),
    Exercise(
        id = "u3_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s8_p2_mp1", left = "岁", leftPinyin = "suì", right = "tahun (usia)"),
            MatchPair(id = "u3_s8_p2_mp2", left = "今年", leftPinyin = "jīnnián", right = "tahun ini"),
            MatchPair(id = "u3_s8_p2_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s8_p2_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "岁",
        pinyinPrompt = "suì",
        audioText = "岁",
        targetWord = "岁",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i")
    ),
    Exercise(
        id = "u3_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "今年",
        pinyinPrompt = "jīnnián",
        audioText = "今年",
        targetWord = "今年",
        correctAnswer = "jinnian",
        keyboardKeys = listOf("j", "i", "n", "n", "i", "a", "n")
    ),
    Exercise(
        id = "u3_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 你 儿子 今年 几岁 了",
        pinyinPrompt = "Qǐngwèn nǐ érzi jīnnián jǐsuì le",
        audioText = "请问你儿子今年几岁了。",
        options = listOf(
            ExerciseOption(id = "u3_s8_p2_q6_o1", text = "Permisi, anak laki-lakimu tahun ini umur berapa?", isCorrect = true),
            ExerciseOption(id = "u3_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, anak laki-lakimu tahun ini umur berapa?"
    ),
    Exercise(
        id = "u3_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "奶奶 今年 七十 岁 身体 很好",
        pinyinPrompt = "Nǎinai jīnnián qīshí suì shēntǐ hěnhǎo",
        audioText = "奶奶今年七十岁身体很好。",
        options = listOf(
            ExerciseOption(id = "u3_s8_p2_q7_o1", text = "Nenek tahun ini tujuh puluh tahun dan tubuhnya sangat sehat.", isCorrect = true),
            ExerciseOption(id = "u3_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Nenek tahun ini tujuh puluh tahun dan tubuhnya sangat sehat."
    ),
    Exercise(
        id = "u3_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Permisi, anak laki-lakimu tahun ini umur berapa?\" (arti 岁 = ________)",
        hanziPrompt = "请问 你 儿子 今年 几岁 了",
        pinyinPrompt = "Qǐngwèn nǐ érzi jīnnián jǐsuì le",
        audioText = "请问你儿子今年几岁了。",
        options = listOf(
            ExerciseOption(id = "u3_s8_p2_q8_o1", text = "tahun (usia)", isCorrect = true),
            ExerciseOption(id = "u3_s8_p2_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s8_p2_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "tahun (usia)"
    ),
    Exercise(
        id = "u3_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Permisi, anak laki-lakimu tahun ini umur berapa?",
        audioText = "请问你儿子今年几岁了。",
        wordChips = listOf(
            WordChip(id = "u3_s8_p2_q9_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u3_s8_p2_q9_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u3_s8_p2_q9_c3", hanzi = "儿子", pinyin = "érzi"),
            WordChip(id = "u3_s8_p2_q9_c4", hanzi = "今年", pinyin = "jīnnián"),
            WordChip(id = "u3_s8_p2_q9_c5", hanzi = "几岁", pinyin = "jǐsuì"),
            WordChip(id = "u3_s8_p2_q9_c6", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("请问", "你", "儿子", "今年", "几岁", "了"),
        correctAnswer = "请问你儿子今年几岁了"
    ),
    Exercise(
        id = "u3_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Nenek tahun ini tujuh puluh tahun dan tubuhnya sangat sehat.",
        audioText = "奶奶今年七十岁身体很好。",
        wordChips = listOf(
            WordChip(id = "u3_s8_p2_q10_c1", hanzi = "奶奶", pinyin = "Nǎinai"),
            WordChip(id = "u3_s8_p2_q10_c2", hanzi = "今年", pinyin = "jīnnián"),
            WordChip(id = "u3_s8_p2_q10_c3", hanzi = "七十", pinyin = "qīshí"),
            WordChip(id = "u3_s8_p2_q10_c4", hanzi = "岁", pinyin = "suì"),
            WordChip(id = "u3_s8_p2_q10_c5", hanzi = "身体", pinyin = "shēntǐ"),
            WordChip(id = "u3_s8_p2_q10_c6", hanzi = "很好", pinyin = "hěnhǎo")
        ),
        correctOrder = listOf("奶奶", "今年", "七十", "岁", "身体", "很好"),
        correctAnswer = "奶奶今年七十岁身体很好"
    )
)
