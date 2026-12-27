package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 3: Mampu & Boleh
 * Kosakata: 能 (néng), 可以 (kěyǐ)
 */

val bab16Stage3Part1Exercises = listOf(
    Exercise(
        id = "u16_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "能",
        pinyinPrompt = "néng",
        audioText = "能",
        options = listOf(
            ExerciseOption(id = "u16_s3_p1_q1_o1", text = "bisa / mampu", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u16_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bisa / mampu"
    ),
    Exercise(
        id = "u16_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "可以",
        pinyinPrompt = "kěyǐ",
        audioText = "可以",
        options = listOf(
            ExerciseOption(id = "u16_s3_p1_q2_o1", text = "boleh / dapat", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u16_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "boleh / dapat"
    ),
    Exercise(
        id = "u16_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s3_p1_mp1", left = "能", leftPinyin = "néng", right = "bisa / mampu"),
            MatchPair(id = "u16_s3_p1_mp2", left = "可以", leftPinyin = "kěyǐ", right = "boleh / dapat"),
            MatchPair(id = "u16_s3_p1_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s3_p1_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "能",
        pinyinPrompt = "néng",
        audioText = "能",
        targetWord = "能",
        correctAnswer = "neng",
        keyboardKeys = listOf("n", "e", "n", "g")
    ),
    Exercise(
        id = "u16_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "可以",
        pinyinPrompt = "kěyǐ",
        audioText = "可以",
        targetWord = "可以",
        correctAnswer = "keyi",
        keyboardKeys = listOf("k", "e", "y", "i")
    ),
    Exercise(
        id = "u16_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 能 帮 你 忙",
        pinyinPrompt = "Wǒ néng bāng nǐ máng",
        audioText = "我能帮你忙。",
        options = listOf(
            ExerciseOption(id = "u16_s3_p1_q6_o1", text = "Saya bisa membantumu.", isCorrect = true),
            ExerciseOption(id = "u16_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya bisa membantumu."
    ),
    Exercise(
        id = "u16_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这里 可以 拍照 吗",
        pinyinPrompt = "Zhèlǐ kěyǐ pāizhào ma",
        audioText = "这里可以拍照吗。",
        options = listOf(
            ExerciseOption(id = "u16_s3_p1_q7_o1", text = "Apakah di sini boleh berfoto?", isCorrect = true),
            ExerciseOption(id = "u16_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apakah di sini boleh berfoto?"
    ),
    Exercise(
        id = "u16_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya bisa membantumu.\" (arti 能 = ________)",
        hanziPrompt = "我 能 帮 你 忙",
        pinyinPrompt = "Wǒ néng bāng nǐ máng",
        audioText = "我能帮你忙。",
        options = listOf(
            ExerciseOption(id = "u16_s3_p1_q8_o1", text = "bisa", isCorrect = true),
            ExerciseOption(id = "u16_s3_p1_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s3_p1_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "bisa"
    ),
    Exercise(
        id = "u16_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya bisa membantumu.",
        audioText = "我能帮你忙。",
        wordChips = listOf(
            WordChip(id = "u16_s3_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u16_s3_p1_q9_c2", hanzi = "能", pinyin = "néng"),
            WordChip(id = "u16_s3_p1_q9_c3", hanzi = "帮", pinyin = "bāng"),
            WordChip(id = "u16_s3_p1_q9_c4", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u16_s3_p1_q9_c5", hanzi = "忙", pinyin = "máng")
        ),
        correctOrder = listOf("我", "能", "帮", "你", "忙"),
        correctAnswer = "我能帮你忙"
    ),
    Exercise(
        id = "u16_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Apakah di sini boleh berfoto?",
        audioText = "这里可以拍照吗。",
        wordChips = listOf(
            WordChip(id = "u16_s3_p1_q10_c1", hanzi = "这里", pinyin = "Zhèlǐ"),
            WordChip(id = "u16_s3_p1_q10_c2", hanzi = "可以", pinyin = "kěyǐ"),
            WordChip(id = "u16_s3_p1_q10_c3", hanzi = "拍照", pinyin = "pāizhào"),
            WordChip(id = "u16_s3_p1_q10_c4", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("这里", "可以", "拍照", "吗"),
        correctAnswer = "这里可以拍照吗"
    )
)

val bab16Stage3Part2Exercises = listOf(
    Exercise(
        id = "u16_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "能",
        pinyinPrompt = "néng",
        audioText = "能",
        options = listOf(
            ExerciseOption(id = "u16_s3_p2_q1_o1", text = "bisa / mampu", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u16_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bisa / mampu"
    ),
    Exercise(
        id = "u16_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "可以",
        pinyinPrompt = "kěyǐ",
        audioText = "可以",
        options = listOf(
            ExerciseOption(id = "u16_s3_p2_q2_o1", text = "boleh / dapat", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u16_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "boleh / dapat"
    ),
    Exercise(
        id = "u16_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s3_p2_mp1", left = "能", leftPinyin = "néng", right = "bisa / mampu"),
            MatchPair(id = "u16_s3_p2_mp2", left = "可以", leftPinyin = "kěyǐ", right = "boleh / dapat"),
            MatchPair(id = "u16_s3_p2_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s3_p2_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "能",
        pinyinPrompt = "néng",
        audioText = "能",
        targetWord = "能",
        correctAnswer = "neng",
        keyboardKeys = listOf("n", "e", "n", "g")
    ),
    Exercise(
        id = "u16_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "可以",
        pinyinPrompt = "kěyǐ",
        audioText = "可以",
        targetWord = "可以",
        correctAnswer = "keyi",
        keyboardKeys = listOf("k", "e", "y", "i")
    ),
    Exercise(
        id = "u16_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "明天 早上 我能 准时 到 公司",
        pinyinPrompt = "Míngtiān zǎoshang wǒnéng zhǔnshí dào gōngsī",
        audioText = "明天早上我能准时到公司。",
        options = listOf(
            ExerciseOption(id = "u16_s3_p2_q6_o1", text = "Besok pagi saya bisa tiba di kantor tepat waktu.", isCorrect = true),
            ExerciseOption(id = "u16_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok pagi saya bisa tiba di kantor tepat waktu."
    ),
    Exercise(
        id = "u16_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 我 可以 坐在 这儿 吗",
        pinyinPrompt = "Qǐngwèn wǒ kěyǐ zuòzài zhèr ma",
        audioText = "请问我可以坐在这儿吗。",
        options = listOf(
            ExerciseOption(id = "u16_s3_p2_q7_o1", text = "Permisi, bolehkah saya duduk di sini?", isCorrect = true),
            ExerciseOption(id = "u16_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, bolehkah saya duduk di sini?"
    ),
    Exercise(
        id = "u16_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Besok pagi saya bisa tiba di kantor tepat waktu.\" (arti 能 = ________)",
        hanziPrompt = "明天 早上 我能 准时 到 公司",
        pinyinPrompt = "Míngtiān zǎoshang wǒnéng zhǔnshí dào gōngsī",
        audioText = "明天早上我能准时到公司。",
        options = listOf(
            ExerciseOption(id = "u16_s3_p2_q8_o1", text = "bisa", isCorrect = true),
            ExerciseOption(id = "u16_s3_p2_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s3_p2_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "bisa"
    ),
    Exercise(
        id = "u16_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Besok pagi saya bisa tiba di kantor tepat waktu.",
        audioText = "明天早上我能准时到公司。",
        wordChips = listOf(
            WordChip(id = "u16_s3_p2_q9_c1", hanzi = "明天", pinyin = "Míngtiān"),
            WordChip(id = "u16_s3_p2_q9_c2", hanzi = "早上", pinyin = "zǎoshang"),
            WordChip(id = "u16_s3_p2_q9_c3", hanzi = "我能", pinyin = "wǒnéng"),
            WordChip(id = "u16_s3_p2_q9_c4", hanzi = "准时", pinyin = "zhǔnshí"),
            WordChip(id = "u16_s3_p2_q9_c5", hanzi = "到", pinyin = "dào"),
            WordChip(id = "u16_s3_p2_q9_c6", hanzi = "公司", pinyin = "gōngsī")
        ),
        correctOrder = listOf("明天", "早上", "我能", "准时", "到", "公司"),
        correctAnswer = "明天早上我能准时到公司"
    ),
    Exercise(
        id = "u16_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permisi, bolehkah saya duduk di sini?",
        audioText = "请问我可以坐在这儿吗。",
        wordChips = listOf(
            WordChip(id = "u16_s3_p2_q10_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u16_s3_p2_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u16_s3_p2_q10_c3", hanzi = "可以", pinyin = "kěyǐ"),
            WordChip(id = "u16_s3_p2_q10_c4", hanzi = "坐在", pinyin = "zuòzài"),
            WordChip(id = "u16_s3_p2_q10_c5", hanzi = "这儿", pinyin = "zhèr"),
            WordChip(id = "u16_s3_p2_q10_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("请问", "我", "可以", "坐在", "这儿", "吗"),
        correctAnswer = "请问我可以坐在这儿吗"
    )
)
