package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 3: Tahun & Pergantian Tahun
 * Kosakata: 年 (nián), 今年 (jīnnián), 明年 (míngnián)
 */

val bab4Stage3Part1Exercises = listOf(
    Exercise(
        id = "u4_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "年",
        pinyinPrompt = "nián",
        audioText = "年",
        options = listOf(
            ExerciseOption(id = "u4_s3_p1_q1_o1", text = "tahun", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun"
    ),
    Exercise(
        id = "u4_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "今年",
        pinyinPrompt = "jīnnián",
        audioText = "今年",
        options = listOf(
            ExerciseOption(id = "u4_s3_p1_q2_o1", text = "tahun ini", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun ini"
    ),
    Exercise(
        id = "u4_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s3_p1_mp1", left = "年", leftPinyin = "nián", right = "tahun"),
            MatchPair(id = "u4_s3_p1_mp2", left = "今年", leftPinyin = "jīnnián", right = "tahun ini"),
            MatchPair(id = "u4_s3_p1_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s3_p1_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "年",
        pinyinPrompt = "nián",
        audioText = "年",
        targetWord = "年",
        correctAnswer = "nian",
        keyboardKeys = listOf("n", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s3_p1_q5",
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
        id = "u4_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 来 中国 两 年",
        pinyinPrompt = "Wǒ lái Zhōngguó liǎng nián",
        audioText = "我来中国两年。",
        options = listOf(
            ExerciseOption(id = "u4_s3_p1_q6_o1", text = "Saya sudah di Tiongkok dua tahun.", isCorrect = true),
            ExerciseOption(id = "u4_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sudah di Tiongkok dua tahun."
    ),
    Exercise(
        id = "u4_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "明年 我 想 毕业",
        pinyinPrompt = "Míngnián wǒ xiǎng bìyè",
        audioText = "明年我想毕业。",
        options = listOf(
            ExerciseOption(id = "u4_s3_p1_q7_o1", text = "Tahun depan saya akan lulus.", isCorrect = true),
            ExerciseOption(id = "u4_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tahun depan saya akan lulus."
    ),
    Exercise(
        id = "u4_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya sudah di Tiongkok dua tahun.\" (arti 年 = ________)",
        hanziPrompt = "我 来 中国 两 年",
        pinyinPrompt = "Wǒ lái Zhōngguó liǎng nián",
        audioText = "我来中国两年。",
        options = listOf(
            ExerciseOption(id = "u4_s3_p1_q8_o1", text = "tahun", isCorrect = true),
            ExerciseOption(id = "u4_s3_p1_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s3_p1_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "tahun"
    ),
    Exercise(
        id = "u4_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya sudah di Tiongkok dua tahun.",
        audioText = "我来中国两年。",
        wordChips = listOf(
            WordChip(id = "u4_s3_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u4_s3_p1_q9_c2", hanzi = "来", pinyin = "lái"),
            WordChip(id = "u4_s3_p1_q9_c3", hanzi = "中国", pinyin = "Zhōngguó"),
            WordChip(id = "u4_s3_p1_q9_c4", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u4_s3_p1_q9_c5", hanzi = "年", pinyin = "nián")
        ),
        correctOrder = listOf("我", "来", "中国", "两", "年"),
        correctAnswer = "我来中国两年"
    ),
    Exercise(
        id = "u4_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tahun depan saya akan lulus.",
        audioText = "明年我想毕业。",
        wordChips = listOf(
            WordChip(id = "u4_s3_p1_q10_c1", hanzi = "明年", pinyin = "Míngnián"),
            WordChip(id = "u4_s3_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u4_s3_p1_q10_c3", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u4_s3_p1_q10_c4", hanzi = "毕业", pinyin = "bìyè")
        ),
        correctOrder = listOf("明年", "我", "想", "毕业"),
        correctAnswer = "明年我想毕业"
    )
)

val bab4Stage3Part2Exercises = listOf(
    Exercise(
        id = "u4_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "今年",
        pinyinPrompt = "jīnnián",
        audioText = "今年",
        options = listOf(
            ExerciseOption(id = "u4_s3_p2_q1_o1", text = "tahun ini", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun ini"
    ),
    Exercise(
        id = "u4_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "明年",
        pinyinPrompt = "míngnián",
        audioText = "明年",
        options = listOf(
            ExerciseOption(id = "u4_s3_p2_q2_o1", text = "tahun depan", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun depan"
    ),
    Exercise(
        id = "u4_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s3_p2_mp1", left = "今年", leftPinyin = "jīnnián", right = "tahun ini"),
            MatchPair(id = "u4_s3_p2_mp2", left = "明年", leftPinyin = "míngnián", right = "tahun depan"),
            MatchPair(id = "u4_s3_p2_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s3_p2_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s3_p2_q4",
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
        id = "u4_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "明年",
        pinyinPrompt = "míngnián",
        audioText = "明年",
        targetWord = "明年",
        correctAnswer = "mingnian",
        keyboardKeys = listOf("m", "i", "n", "g", "n", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今年 夏天 比 往年 热 一点",
        pinyinPrompt = "Jīnnián xiàtiān bǐ wǎngnián rè yìdiǎn",
        audioText = "今年夏天比往年热一点。",
        options = listOf(
            ExerciseOption(id = "u4_s3_p2_q6_o1", text = "Musim panas tahun ini sedikit lebih panas dari biasanya.", isCorrect = true),
            ExerciseOption(id = "u4_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Musim panas tahun ini sedikit lebih panas dari biasanya."
    ),
    Exercise(
        id = "u4_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "明年 春天我 打算 去 北京 旅游",
        pinyinPrompt = "Míngnián chūntiānwǒ dǎsuàn qù Běijīng lǚyóu",
        audioText = "明年春天我打算去北京旅游。",
        options = listOf(
            ExerciseOption(id = "u4_s3_p2_q7_o1", text = "Musim semi tahun depan saya berencana wisata ke Beijing.", isCorrect = true),
            ExerciseOption(id = "u4_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Musim semi tahun depan saya berencana wisata ke Beijing."
    ),
    Exercise(
        id = "u4_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Musim panas tahun ini sedikit lebih panas dari biasanya.\" (arti 今年 = ________)",
        hanziPrompt = "今年 夏天 比 往年 热 一点",
        pinyinPrompt = "Jīnnián xiàtiān bǐ wǎngnián rè yìdiǎn",
        audioText = "今年夏天比往年热一点。",
        options = listOf(
            ExerciseOption(id = "u4_s3_p2_q8_o1", text = "tahun ini", isCorrect = true),
            ExerciseOption(id = "u4_s3_p2_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s3_p2_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "tahun ini"
    ),
    Exercise(
        id = "u4_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Musim panas tahun ini sedikit lebih panas dari biasanya.",
        audioText = "今年夏天比往年热一点。",
        wordChips = listOf(
            WordChip(id = "u4_s3_p2_q9_c1", hanzi = "今年", pinyin = "Jīnnián"),
            WordChip(id = "u4_s3_p2_q9_c2", hanzi = "夏天", pinyin = "xiàtiān"),
            WordChip(id = "u4_s3_p2_q9_c3", hanzi = "比", pinyin = "bǐ"),
            WordChip(id = "u4_s3_p2_q9_c4", hanzi = "往年", pinyin = "wǎngnián"),
            WordChip(id = "u4_s3_p2_q9_c5", hanzi = "热", pinyin = "rè"),
            WordChip(id = "u4_s3_p2_q9_c6", hanzi = "一点", pinyin = "yìdiǎn")
        ),
        correctOrder = listOf("今年", "夏天", "比", "往年", "热", "一点"),
        correctAnswer = "今年夏天比往年热一点"
    ),
    Exercise(
        id = "u4_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Musim semi tahun depan saya berencana wisata ke Beijing.",
        audioText = "明年春天我打算去北京旅游。",
        wordChips = listOf(
            WordChip(id = "u4_s3_p2_q10_c1", hanzi = "明年", pinyin = "Míngnián"),
            WordChip(id = "u4_s3_p2_q10_c2", hanzi = "春天我", pinyin = "chūntiānwǒ"),
            WordChip(id = "u4_s3_p2_q10_c3", hanzi = "打算", pinyin = "dǎsuàn"),
            WordChip(id = "u4_s3_p2_q10_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u4_s3_p2_q10_c5", hanzi = "北京", pinyin = "Běijīng"),
            WordChip(id = "u4_s3_p2_q10_c6", hanzi = "旅游", pinyin = "lǚyóu")
        ),
        correctOrder = listOf("明年", "春天我", "打算", "去", "北京", "旅游"),
        correctAnswer = "明年春天我打算去北京旅游"
    )
)
