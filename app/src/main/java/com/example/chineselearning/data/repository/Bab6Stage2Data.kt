package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 2: Kakak Laki-laki & Perempuan
 * Kosakata: 哥哥 (gēge), 姐姐 (jiějie)
 */

val bab6Stage2Part1Exercises = listOf(
    Exercise(
        id = "u6_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "哥哥",
        pinyinPrompt = "gēge",
        audioText = "哥哥",
        options = listOf(
            ExerciseOption(id = "u6_s2_p1_q1_o1", text = "kakak laki-laki", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kakak laki-laki"
    ),
    Exercise(
        id = "u6_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "姐姐",
        pinyinPrompt = "jiějie",
        audioText = "姐姐",
        options = listOf(
            ExerciseOption(id = "u6_s2_p1_q2_o1", text = "kakak perempuan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kakak perempuan"
    ),
    Exercise(
        id = "u6_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s2_p1_mp1", left = "哥哥", leftPinyin = "gēge", right = "kakak laki-laki"),
            MatchPair(id = "u6_s2_p1_mp2", left = "姐姐", leftPinyin = "jiějie", right = "kakak perempuan"),
            MatchPair(id = "u6_s2_p1_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s2_p1_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "哥哥",
        pinyinPrompt = "gēge",
        audioText = "哥哥",
        targetWord = "哥哥",
        correctAnswer = "gege",
        keyboardKeys = listOf("g", "e", "g", "e")
    ),
    Exercise(
        id = "u6_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "姐姐",
        pinyinPrompt = "jiějie",
        audioText = "姐姐",
        targetWord = "姐姐",
        correctAnswer = "jiejie",
        keyboardKeys = listOf("j", "i", "e", "j", "i", "e")
    ),
    Exercise(
        id = "u6_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "哥哥 在 北京 工作",
        pinyinPrompt = "Gēge zài Běijīng gōngzuò",
        audioText = "哥哥在北京工作。",
        options = listOf(
            ExerciseOption(id = "u6_s2_p1_q6_o1", text = "Kakak laki-laki bekerja di Beijing.", isCorrect = true),
            ExerciseOption(id = "u6_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakak laki-laki bekerja di Beijing."
    ),
    Exercise(
        id = "u6_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "姐姐 很 喜欢 唱歌",
        pinyinPrompt = "Jiějie hěn xǐhuan chànggē",
        audioText = "姐姐很喜欢唱歌。",
        options = listOf(
            ExerciseOption(id = "u6_s2_p1_q7_o1", text = "Kakak perempuan sangat suka menyanyi.", isCorrect = true),
            ExerciseOption(id = "u6_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakak perempuan sangat suka menyanyi."
    ),
    Exercise(
        id = "u6_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kakak laki-laki bekerja di Beijing.\" (arti 哥哥 = ________)",
        hanziPrompt = "哥哥 在 北京 工作",
        pinyinPrompt = "Gēge zài Běijīng gōngzuò",
        audioText = "哥哥在北京工作。",
        options = listOf(
            ExerciseOption(id = "u6_s2_p1_q8_o1", text = "kakak laki-laki", isCorrect = true),
            ExerciseOption(id = "u6_s2_p1_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s2_p1_q8_o4", text = "kakak perempuan", isCorrect = false)
        ),
        correctAnswer = "kakak laki-laki"
    ),
    Exercise(
        id = "u6_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kakak laki-laki bekerja di Beijing.",
        audioText = "哥哥在北京工作。",
        wordChips = listOf(
            WordChip(id = "u6_s2_p1_q9_c1", hanzi = "哥哥", pinyin = "Gēge"),
            WordChip(id = "u6_s2_p1_q9_c2", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u6_s2_p1_q9_c3", hanzi = "北京", pinyin = "Běijīng"),
            WordChip(id = "u6_s2_p1_q9_c4", hanzi = "工作", pinyin = "gōngzuò")
        ),
        correctOrder = listOf("哥哥", "在", "北京", "工作"),
        correctAnswer = "哥哥在北京工作"
    ),
    Exercise(
        id = "u6_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kakak perempuan sangat suka menyanyi.",
        audioText = "姐姐很喜欢唱歌。",
        wordChips = listOf(
            WordChip(id = "u6_s2_p1_q10_c1", hanzi = "姐姐", pinyin = "Jiějie"),
            WordChip(id = "u6_s2_p1_q10_c2", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u6_s2_p1_q10_c3", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u6_s2_p1_q10_c4", hanzi = "唱歌", pinyin = "chànggē")
        ),
        correctOrder = listOf("姐姐", "很", "喜欢", "唱歌"),
        correctAnswer = "姐姐很喜欢唱歌"
    )
)

val bab6Stage2Part2Exercises = listOf(
    Exercise(
        id = "u6_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "哥哥",
        pinyinPrompt = "gēge",
        audioText = "哥哥",
        options = listOf(
            ExerciseOption(id = "u6_s2_p2_q1_o1", text = "kakak laki-laki", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kakak laki-laki"
    ),
    Exercise(
        id = "u6_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "姐姐",
        pinyinPrompt = "jiějie",
        audioText = "姐姐",
        options = listOf(
            ExerciseOption(id = "u6_s2_p2_q2_o1", text = "kakak perempuan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kakak perempuan"
    ),
    Exercise(
        id = "u6_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s2_p2_mp1", left = "哥哥", leftPinyin = "gēge", right = "kakak laki-laki"),
            MatchPair(id = "u6_s2_p2_mp2", left = "姐姐", leftPinyin = "jiějie", right = "kakak perempuan"),
            MatchPair(id = "u6_s2_p2_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s2_p2_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "哥哥",
        pinyinPrompt = "gēge",
        audioText = "哥哥",
        targetWord = "哥哥",
        correctAnswer = "gege",
        keyboardKeys = listOf("g", "e", "g", "e")
    ),
    Exercise(
        id = "u6_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "姐姐",
        pinyinPrompt = "jiějie",
        audioText = "姐姐",
        targetWord = "姐姐",
        correctAnswer = "jiejie",
        keyboardKeys = listOf("j", "i", "e", "j", "i", "e")
    ),
    Exercise(
        id = "u6_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 哥哥 比我 大 三 岁",
        pinyinPrompt = "Wǒ gēge bǐwǒ dà sān suì",
        audioText = "我哥哥比我大三岁。",
        options = listOf(
            ExerciseOption(id = "u6_s2_p2_q6_o1", text = "Kakak laki-laki saya lebih tua tiga tahun dari saya.", isCorrect = true),
            ExerciseOption(id = "u6_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakak laki-laki saya lebih tua tiga tahun dari saya."
    ),
    Exercise(
        id = "u6_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "姐姐 周末 经常给 我们 做 蛋糕",
        pinyinPrompt = "Jiějie zhōumò jīngchánggěi wǒmen zuò dàngāo",
        audioText = "姐姐周末经常给我们做蛋糕。",
        options = listOf(
            ExerciseOption(id = "u6_s2_p2_q7_o1", text = "Kakak perempuan akhir pekan sering membuatkan kami kue.", isCorrect = true),
            ExerciseOption(id = "u6_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakak perempuan akhir pekan sering membuatkan kami kue."
    ),
    Exercise(
        id = "u6_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kakak laki-laki saya lebih tua tiga tahun dari saya.\" (arti 哥哥 = ________)",
        hanziPrompt = "我 哥哥 比我 大 三 岁",
        pinyinPrompt = "Wǒ gēge bǐwǒ dà sān suì",
        audioText = "我哥哥比我大三岁。",
        options = listOf(
            ExerciseOption(id = "u6_s2_p2_q8_o1", text = "kakak laki-laki", isCorrect = true),
            ExerciseOption(id = "u6_s2_p2_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s2_p2_q8_o4", text = "kakak perempuan", isCorrect = false)
        ),
        correctAnswer = "kakak laki-laki"
    ),
    Exercise(
        id = "u6_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kakak laki-laki saya lebih tua tiga tahun dari saya.",
        audioText = "我哥哥比我大三岁。",
        wordChips = listOf(
            WordChip(id = "u6_s2_p2_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u6_s2_p2_q9_c2", hanzi = "哥哥", pinyin = "gēge"),
            WordChip(id = "u6_s2_p2_q9_c3", hanzi = "比我", pinyin = "bǐwǒ"),
            WordChip(id = "u6_s2_p2_q9_c4", hanzi = "大", pinyin = "dà"),
            WordChip(id = "u6_s2_p2_q9_c5", hanzi = "三", pinyin = "sān"),
            WordChip(id = "u6_s2_p2_q9_c6", hanzi = "岁", pinyin = "suì")
        ),
        correctOrder = listOf("我", "哥哥", "比我", "大", "三", "岁"),
        correctAnswer = "我哥哥比我大三岁"
    ),
    Exercise(
        id = "u6_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kakak perempuan akhir pekan sering membuatkan kami kue.",
        audioText = "姐姐周末经常给我们做蛋糕。",
        wordChips = listOf(
            WordChip(id = "u6_s2_p2_q10_c1", hanzi = "姐姐", pinyin = "Jiějie"),
            WordChip(id = "u6_s2_p2_q10_c2", hanzi = "周末", pinyin = "zhōumò"),
            WordChip(id = "u6_s2_p2_q10_c3", hanzi = "经常给", pinyin = "jīngchánggěi"),
            WordChip(id = "u6_s2_p2_q10_c4", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u6_s2_p2_q10_c5", hanzi = "做", pinyin = "zuò"),
            WordChip(id = "u6_s2_p2_q10_c6", hanzi = "蛋糕", pinyin = "dàngāo")
        ),
        correctOrder = listOf("姐姐", "周末", "经常给", "我们", "做", "蛋糕"),
        correctAnswer = "姐姐周末经常给我们做蛋糕"
    )
)
