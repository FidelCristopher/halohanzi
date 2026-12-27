package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 8: Juga, Bagaimana & Sampai Jumpa
 * Kosakata: 也 (yě), 怎么 (zěnme), 再见 (zàijiàn)
 */

val bab16Stage8Part1Exercises = listOf(
    Exercise(
        id = "u16_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "也",
        pinyinPrompt = "yě",
        audioText = "也",
        options = listOf(
            ExerciseOption(id = "u16_s8_p1_q1_o1", text = "juga", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u16_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "juga"
    ),
    Exercise(
        id = "u16_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "怎么",
        pinyinPrompt = "zěnme",
        audioText = "怎么",
        options = listOf(
            ExerciseOption(id = "u16_s8_p1_q2_o1", text = "bagaimana", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u16_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bagaimana"
    ),
    Exercise(
        id = "u16_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s8_p1_mp1", left = "也", leftPinyin = "yě", right = "juga"),
            MatchPair(id = "u16_s8_p1_mp2", left = "怎么", leftPinyin = "zěnme", right = "bagaimana"),
            MatchPair(id = "u16_s8_p1_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s8_p1_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "也",
        pinyinPrompt = "yě",
        audioText = "也",
        targetWord = "也",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e")
    ),
    Exercise(
        id = "u16_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "怎么",
        pinyinPrompt = "zěnme",
        audioText = "怎么",
        targetWord = "怎么",
        correctAnswer = "zenme",
        keyboardKeys = listOf("z", "e", "n", "m", "e")
    ),
    Exercise(
        id = "u16_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 也 想 去 看",
        pinyinPrompt = "Wǒ yě xiǎng qù kàn",
        audioText = "我也想去看。",
        options = listOf(
            ExerciseOption(id = "u16_s8_p1_q6_o1", text = "Saya juga ingin pergi melihat.", isCorrect = true),
            ExerciseOption(id = "u16_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya juga ingin pergi melihat."
    ),
    Exercise(
        id = "u16_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这个 汉字 怎么 写",
        pinyinPrompt = "Zhège Hànzì zěnme xiě",
        audioText = "这个汉字怎么写。",
        options = listOf(
            ExerciseOption(id = "u16_s8_p1_q7_o1", text = "Aksara Hanzi ini bagaimana cara menulisnya?", isCorrect = true),
            ExerciseOption(id = "u16_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Aksara Hanzi ini bagaimana cara menulisnya?"
    ),
    Exercise(
        id = "u16_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya juga ingin pergi melihat.\" (arti 也 = ________)",
        hanziPrompt = "我 也 想 去 看",
        pinyinPrompt = "Wǒ yě xiǎng qù kàn",
        audioText = "我也想去看。",
        options = listOf(
            ExerciseOption(id = "u16_s8_p1_q8_o1", text = "juga", isCorrect = true),
            ExerciseOption(id = "u16_s8_p1_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s8_p1_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "juga"
    ),
    Exercise(
        id = "u16_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya juga ingin pergi melihat.",
        audioText = "我也想去看。",
        wordChips = listOf(
            WordChip(id = "u16_s8_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u16_s8_p1_q9_c2", hanzi = "也", pinyin = "yě"),
            WordChip(id = "u16_s8_p1_q9_c3", hanzi = "想", pinyin = "xiǎng"),
            WordChip(id = "u16_s8_p1_q9_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u16_s8_p1_q9_c5", hanzi = "看", pinyin = "kàn")
        ),
        correctOrder = listOf("我", "也", "想", "去", "看"),
        correctAnswer = "我也想去看"
    ),
    Exercise(
        id = "u16_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Aksara Hanzi ini bagaimana cara menulisnya?",
        audioText = "这个汉字怎么写。",
        wordChips = listOf(
            WordChip(id = "u16_s8_p1_q10_c1", hanzi = "这个", pinyin = "Zhège"),
            WordChip(id = "u16_s8_p1_q10_c2", hanzi = "汉字", pinyin = "Hànzì"),
            WordChip(id = "u16_s8_p1_q10_c3", hanzi = "怎么", pinyin = "zěnme"),
            WordChip(id = "u16_s8_p1_q10_c4", hanzi = "写", pinyin = "xiě")
        ),
        correctOrder = listOf("这个", "汉字", "怎么", "写"),
        correctAnswer = "这个汉字怎么写"
    )
)

val bab16Stage8Part2Exercises = listOf(
    Exercise(
        id = "u16_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "怎么",
        pinyinPrompt = "zěnme",
        audioText = "怎么",
        options = listOf(
            ExerciseOption(id = "u16_s8_p2_q1_o1", text = "bagaimana", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u16_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bagaimana"
    ),
    Exercise(
        id = "u16_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "再见",
        pinyinPrompt = "zàijiàn",
        audioText = "再见",
        options = listOf(
            ExerciseOption(id = "u16_s8_p2_q2_o1", text = "sampai jumpa", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u16_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sampai jumpa"
    ),
    Exercise(
        id = "u16_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s8_p2_mp1", left = "怎么", leftPinyin = "zěnme", right = "bagaimana"),
            MatchPair(id = "u16_s8_p2_mp2", left = "再见", leftPinyin = "zàijiàn", right = "sampai jumpa"),
            MatchPair(id = "u16_s8_p2_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s8_p2_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "怎么",
        pinyinPrompt = "zěnme",
        audioText = "怎么",
        targetWord = "怎么",
        correctAnswer = "zenme",
        keyboardKeys = listOf("z", "e", "n", "m", "e")
    ),
    Exercise(
        id = "u16_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "再见",
        pinyinPrompt = "zàijiàn",
        audioText = "再见",
        targetWord = "再见",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "i", "a", "n")
    ),
    Exercise(
        id = "u16_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你怎么 了 脸色 看起来 有点儿 累",
        pinyinPrompt = "Nǐzěnme le liǎnsè kànqǐlái yǒudiǎnr lèi",
        audioText = "你怎么了脸色看起来有点儿累。",
        options = listOf(
            ExerciseOption(id = "u16_s8_p2_q6_o1", text = "Kamu kenapa, wajahmu kelihatan agak lelah?", isCorrect = true),
            ExerciseOption(id = "u16_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu kenapa, wajahmu kelihatan agak lelah?"
    ),
    Exercise(
        id = "u16_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "恭喜 完成 第一级 我们 下级 再见",
        pinyinPrompt = "Gōngxǐ wánchéng dìyījí wǒmen xiàjí zàijiàn",
        audioText = "恭喜完成第一级我们下级再见。",
        options = listOf(
            ExerciseOption(id = "u16_s8_p2_q7_o1", text = "Selamat menuntaskan HSK 1, sampai jumpa di level berikutnya!", isCorrect = true),
            ExerciseOption(id = "u16_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Selamat menuntaskan HSK 1, sampai jumpa di level berikutnya!"
    ),
    Exercise(
        id = "u16_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kamu kenapa, wajahmu kelihatan agak lelah?\" (arti 怎么 = ________)",
        hanziPrompt = "你怎么 了 脸色 看起来 有点儿 累",
        pinyinPrompt = "Nǐzěnme le liǎnsè kànqǐlái yǒudiǎnr lèi",
        audioText = "你怎么了脸色看起来有点儿累。",
        options = listOf(
            ExerciseOption(id = "u16_s8_p2_q8_o1", text = "bagaimana", isCorrect = true),
            ExerciseOption(id = "u16_s8_p2_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s8_p2_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "bagaimana"
    ),
    Exercise(
        id = "u16_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kamu kenapa, wajahmu kelihatan agak lelah?",
        audioText = "你怎么了脸色看起来有点儿累。",
        wordChips = listOf(
            WordChip(id = "u16_s8_p2_q9_c1", hanzi = "你怎么", pinyin = "Nǐzěnme"),
            WordChip(id = "u16_s8_p2_q9_c2", hanzi = "了", pinyin = "le"),
            WordChip(id = "u16_s8_p2_q9_c3", hanzi = "脸色", pinyin = "liǎnsè"),
            WordChip(id = "u16_s8_p2_q9_c4", hanzi = "看起来", pinyin = "kànqǐlái"),
            WordChip(id = "u16_s8_p2_q9_c5", hanzi = "有点儿", pinyin = "yǒudiǎnr"),
            WordChip(id = "u16_s8_p2_q9_c6", hanzi = "累", pinyin = "lèi")
        ),
        correctOrder = listOf("你怎么", "了", "脸色", "看起来", "有点儿", "累"),
        correctAnswer = "你怎么了脸色看起来有点儿累"
    ),
    Exercise(
        id = "u16_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Selamat menuntaskan HSK 1, sampai jumpa di level berikutnya!",
        audioText = "恭喜完成第一级我们下级再见。",
        wordChips = listOf(
            WordChip(id = "u16_s8_p2_q10_c1", hanzi = "恭喜", pinyin = "Gōngxǐ"),
            WordChip(id = "u16_s8_p2_q10_c2", hanzi = "完成", pinyin = "wánchéng"),
            WordChip(id = "u16_s8_p2_q10_c3", hanzi = "第一级", pinyin = "dìyījí"),
            WordChip(id = "u16_s8_p2_q10_c4", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u16_s8_p2_q10_c5", hanzi = "下级", pinyin = "xiàjí"),
            WordChip(id = "u16_s8_p2_q10_c6", hanzi = "再见", pinyin = "zàijiàn")
        ),
        correctOrder = listOf("恭喜", "完成", "第一级", "我们", "下级", "再见"),
        correctAnswer = "恭喜完成第一级我们下级再见"
    )
)
