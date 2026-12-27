package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 2: Rumah Sakit & Penyakit
 * Kosakata: 医院 (yīyuàn), 病 (bìng)
 */

val bab16Stage2Part1Exercises = listOf(
    Exercise(
        id = "u16_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "医院",
        pinyinPrompt = "yīyuàn",
        audioText = "医院",
        options = listOf(
            ExerciseOption(id = "u16_s2_p1_q1_o1", text = "rumah sakit", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u16_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "rumah sakit"
    ),
    Exercise(
        id = "u16_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "病",
        pinyinPrompt = "bìng",
        audioText = "病",
        options = listOf(
            ExerciseOption(id = "u16_s2_p1_q2_o1", text = "penyakit / sakit", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u16_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "penyakit / sakit"
    ),
    Exercise(
        id = "u16_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s2_p1_mp1", left = "医院", leftPinyin = "yīyuàn", right = "rumah sakit"),
            MatchPair(id = "u16_s2_p1_mp2", left = "病", leftPinyin = "bìng", right = "penyakit / sakit"),
            MatchPair(id = "u16_s2_p1_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s2_p1_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "医院",
        pinyinPrompt = "yīyuàn",
        audioText = "医院",
        targetWord = "医院",
        correctAnswer = "yiyuan",
        keyboardKeys = listOf("y", "i", "y", "u", "a", "n")
    ),
    Exercise(
        id = "u16_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "病",
        pinyinPrompt = "bìng",
        audioText = "病",
        targetWord = "病",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g")
    ),
    Exercise(
        id = "u16_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 家 医院 很 大",
        pinyinPrompt = "Zhè jiā yīyuàn hěn dà",
        audioText = "这家医院很大。",
        options = listOf(
            ExerciseOption(id = "u16_s2_p1_q6_o1", text = "Rumah sakit ini sangat besar.", isCorrect = true),
            ExerciseOption(id = "u16_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Rumah sakit ini sangat besar."
    ),
    Exercise(
        id = "u16_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他的 病 已经 好 了",
        pinyinPrompt = "Tāde bìng yǐjīng hǎo le",
        audioText = "他的病已经好了。",
        options = listOf(
            ExerciseOption(id = "u16_s2_p1_q7_o1", text = "Penyakitnya sudah sembuh.", isCorrect = true),
            ExerciseOption(id = "u16_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Penyakitnya sudah sembuh."
    ),
    Exercise(
        id = "u16_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Rumah sakit ini sangat besar.\" (arti 医院 = ________)",
        hanziPrompt = "这 家 医院 很 大",
        pinyinPrompt = "Zhè jiā yīyuàn hěn dà",
        audioText = "这家医院很大。",
        options = listOf(
            ExerciseOption(id = "u16_s2_p1_q8_o1", text = "rumah sakit", isCorrect = true),
            ExerciseOption(id = "u16_s2_p1_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s2_p1_q8_o4", text = "penyakit", isCorrect = false)
        ),
        correctAnswer = "rumah sakit"
    ),
    Exercise(
        id = "u16_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Rumah sakit ini sangat besar.",
        audioText = "这家医院很大。",
        wordChips = listOf(
            WordChip(id = "u16_s2_p1_q9_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u16_s2_p1_q9_c2", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u16_s2_p1_q9_c3", hanzi = "医院", pinyin = "yīyuàn"),
            WordChip(id = "u16_s2_p1_q9_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u16_s2_p1_q9_c5", hanzi = "大", pinyin = "dà")
        ),
        correctOrder = listOf("这", "家", "医院", "很", "大"),
        correctAnswer = "这家医院很大"
    ),
    Exercise(
        id = "u16_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Penyakitnya sudah sembuh.",
        audioText = "他的病已经好了。",
        wordChips = listOf(
            WordChip(id = "u16_s2_p1_q10_c1", hanzi = "他的", pinyin = "Tāde"),
            WordChip(id = "u16_s2_p1_q10_c2", hanzi = "病", pinyin = "bìng"),
            WordChip(id = "u16_s2_p1_q10_c3", hanzi = "已经", pinyin = "yǐjīng"),
            WordChip(id = "u16_s2_p1_q10_c4", hanzi = "好", pinyin = "hǎo"),
            WordChip(id = "u16_s2_p1_q10_c5", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("他的", "病", "已经", "好", "了"),
        correctAnswer = "他的病已经好了"
    )
)

val bab16Stage2Part2Exercises = listOf(
    Exercise(
        id = "u16_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "医院",
        pinyinPrompt = "yīyuàn",
        audioText = "医院",
        options = listOf(
            ExerciseOption(id = "u16_s2_p2_q1_o1", text = "rumah sakit", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u16_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "rumah sakit"
    ),
    Exercise(
        id = "u16_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "病",
        pinyinPrompt = "bìng",
        audioText = "病",
        options = listOf(
            ExerciseOption(id = "u16_s2_p2_q2_o1", text = "penyakit / sakit", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u16_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "penyakit / sakit"
    ),
    Exercise(
        id = "u16_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s2_p2_mp1", left = "医院", leftPinyin = "yīyuàn", right = "rumah sakit"),
            MatchPair(id = "u16_s2_p2_mp2", left = "病", leftPinyin = "bìng", right = "penyakit / sakit"),
            MatchPair(id = "u16_s2_p2_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s2_p2_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "医院",
        pinyinPrompt = "yīyuàn",
        audioText = "医院",
        targetWord = "医院",
        correctAnswer = "yiyuan",
        keyboardKeys = listOf("y", "i", "y", "u", "a", "n")
    ),
    Exercise(
        id = "u16_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "病",
        pinyinPrompt = "bìng",
        audioText = "病",
        targetWord = "病",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g")
    ),
    Exercise(
        id = "u16_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问离 这里 最近的 医院 在 哪儿",
        pinyinPrompt = "Qǐngwènlí zhèlǐ zuìjìnde yīyuàn zài nǎr",
        audioText = "请问离这里最近的医院在哪儿。",
        options = listOf(
            ExerciseOption(id = "u16_s2_p2_q6_o1", text = "Permisi, rumah sakit terdekat dari sini ada di mana?", isCorrect = true),
            ExerciseOption(id = "u16_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, rumah sakit terdekat dari sini ada di mana?"
    ),
    Exercise(
        id = "u16_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "好好 休息 几天 病 很快 就好",
        pinyinPrompt = "Hǎohāo xiūxi jǐtiān bìng hěnkuài jiùhǎo",
        audioText = "好好休息几天病很快就好。",
        options = listOf(
            ExerciseOption(id = "u16_s2_p2_q7_o1", text = "Istirahat yang cukup beberapa hari, sakitnya cepat sembuh.", isCorrect = true),
            ExerciseOption(id = "u16_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Istirahat yang cukup beberapa hari, sakitnya cepat sembuh."
    ),
    Exercise(
        id = "u16_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Permisi, rumah sakit terdekat dari sini ada di mana?\" (arti 医院 = ________)",
        hanziPrompt = "请问离 这里 最近的 医院 在 哪儿",
        pinyinPrompt = "Qǐngwènlí zhèlǐ zuìjìnde yīyuàn zài nǎr",
        audioText = "请问离这里最近的医院在哪儿。",
        options = listOf(
            ExerciseOption(id = "u16_s2_p2_q8_o1", text = "rumah sakit", isCorrect = true),
            ExerciseOption(id = "u16_s2_p2_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s2_p2_q8_o4", text = "penyakit", isCorrect = false)
        ),
        correctAnswer = "rumah sakit"
    ),
    Exercise(
        id = "u16_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Permisi, rumah sakit terdekat dari sini ada di mana?",
        audioText = "请问离这里最近的医院在哪儿。",
        wordChips = listOf(
            WordChip(id = "u16_s2_p2_q9_c1", hanzi = "请问离", pinyin = "Qǐngwènlí"),
            WordChip(id = "u16_s2_p2_q9_c2", hanzi = "这里", pinyin = "zhèlǐ"),
            WordChip(id = "u16_s2_p2_q9_c3", hanzi = "最近的", pinyin = "zuìjìnde"),
            WordChip(id = "u16_s2_p2_q9_c4", hanzi = "医院", pinyin = "yīyuàn"),
            WordChip(id = "u16_s2_p2_q9_c5", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u16_s2_p2_q9_c6", hanzi = "哪儿", pinyin = "nǎr")
        ),
        correctOrder = listOf("请问离", "这里", "最近的", "医院", "在", "哪儿"),
        correctAnswer = "请问离这里最近的医院在哪儿"
    ),
    Exercise(
        id = "u16_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Istirahat yang cukup beberapa hari, sakitnya cepat sembuh.",
        audioText = "好好休息几天病很快就好。",
        wordChips = listOf(
            WordChip(id = "u16_s2_p2_q10_c1", hanzi = "好好", pinyin = "Hǎohāo"),
            WordChip(id = "u16_s2_p2_q10_c2", hanzi = "休息", pinyin = "xiūxi"),
            WordChip(id = "u16_s2_p2_q10_c3", hanzi = "几天", pinyin = "jǐtiān"),
            WordChip(id = "u16_s2_p2_q10_c4", hanzi = "病", pinyin = "bìng"),
            WordChip(id = "u16_s2_p2_q10_c5", hanzi = "很快", pinyin = "hěnkuài"),
            WordChip(id = "u16_s2_p2_q10_c6", hanzi = "就好", pinyin = "jiùhǎo")
        ),
        correctOrder = listOf("好好", "休息", "几天", "病", "很快", "就好"),
        correctAnswer = "好好休息几天病很快就好"
    )
)
