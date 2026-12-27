package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 8: Yang Mana & Tiba
 * Kosakata: 哪个 (nǎge), 到 (dào)
 */

val bab9Stage8Part1Exercises = listOf(
    Exercise(
        id = "u9_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "哪个",
        pinyinPrompt = "nǎge",
        audioText = "哪个",
        options = listOf(
            ExerciseOption(id = "u9_s8_p1_q1_o1", text = "yang mana", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u9_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yang mana"
    ),
    Exercise(
        id = "u9_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "到",
        pinyinPrompt = "dào",
        audioText = "到",
        options = listOf(
            ExerciseOption(id = "u9_s8_p1_q2_o1", text = "tiba / sampai", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u9_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tiba / sampai"
    ),
    Exercise(
        id = "u9_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s8_p1_mp1", left = "哪个", leftPinyin = "nǎge", right = "yang mana"),
            MatchPair(id = "u9_s8_p1_mp2", left = "到", leftPinyin = "dào", right = "tiba / sampai"),
            MatchPair(id = "u9_s8_p1_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s8_p1_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "哪个",
        pinyinPrompt = "nǎge",
        audioText = "哪个",
        targetWord = "哪个",
        correctAnswer = "nage",
        keyboardKeys = listOf("n", "a", "g", "e")
    ),
    Exercise(
        id = "u9_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "到",
        pinyinPrompt = "dào",
        audioText = "到",
        targetWord = "到",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o")
    ),
    Exercise(
        id = "u9_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 喜欢 哪个 颜色",
        pinyinPrompt = "Nǐ xǐhuan nǎge yánsè",
        audioText = "你喜欢哪个颜色。",
        options = listOf(
            ExerciseOption(id = "u9_s8_p1_q6_o1", text = "Kamu suka warna yang mana?", isCorrect = true),
            ExerciseOption(id = "u9_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu suka warna yang mana?"
    ),
    Exercise(
        id = "u9_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 已经 到 家 了",
        pinyinPrompt = "Wǒ yǐjīng dào jiā le",
        audioText = "我已经到家了。",
        options = listOf(
            ExerciseOption(id = "u9_s8_p1_q7_o1", text = "Saya sudah sampai di rumah.", isCorrect = true),
            ExerciseOption(id = "u9_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sudah sampai di rumah."
    ),
    Exercise(
        id = "u9_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kamu suka warna yang mana?\" (arti 哪个 = ________)",
        hanziPrompt = "你 喜欢 哪个 颜色",
        pinyinPrompt = "Nǐ xǐhuan nǎge yánsè",
        audioText = "你喜欢哪个颜色。",
        options = listOf(
            ExerciseOption(id = "u9_s8_p1_q8_o1", text = "yang mana", isCorrect = true),
            ExerciseOption(id = "u9_s8_p1_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s8_p1_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "yang mana"
    ),
    Exercise(
        id = "u9_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kamu suka warna yang mana?",
        audioText = "你喜欢哪个颜色。",
        wordChips = listOf(
            WordChip(id = "u9_s8_p1_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u9_s8_p1_q9_c2", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u9_s8_p1_q9_c3", hanzi = "哪个", pinyin = "nǎge"),
            WordChip(id = "u9_s8_p1_q9_c4", hanzi = "颜色", pinyin = "yánsè")
        ),
        correctOrder = listOf("你", "喜欢", "哪个", "颜色"),
        correctAnswer = "你喜欢哪个颜色"
    ),
    Exercise(
        id = "u9_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya sudah sampai di rumah.",
        audioText = "我已经到家了。",
        wordChips = listOf(
            WordChip(id = "u9_s8_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u9_s8_p1_q10_c2", hanzi = "已经", pinyin = "yǐjīng"),
            WordChip(id = "u9_s8_p1_q10_c3", hanzi = "到", pinyin = "dào"),
            WordChip(id = "u9_s8_p1_q10_c4", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u9_s8_p1_q10_c5", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("我", "已经", "到", "家", "了"),
        correctAnswer = "我已经到家了"
    )
)

val bab9Stage8Part2Exercises = listOf(
    Exercise(
        id = "u9_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "哪个",
        pinyinPrompt = "nǎge",
        audioText = "哪个",
        options = listOf(
            ExerciseOption(id = "u9_s8_p2_q1_o1", text = "yang mana", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u9_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yang mana"
    ),
    Exercise(
        id = "u9_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "到",
        pinyinPrompt = "dào",
        audioText = "到",
        options = listOf(
            ExerciseOption(id = "u9_s8_p2_q2_o1", text = "tiba / sampai", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u9_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tiba / sampai"
    ),
    Exercise(
        id = "u9_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s8_p2_mp1", left = "哪个", leftPinyin = "nǎge", right = "yang mana"),
            MatchPair(id = "u9_s8_p2_mp2", left = "到", leftPinyin = "dào", right = "tiba / sampai"),
            MatchPair(id = "u9_s8_p2_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s8_p2_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "哪个",
        pinyinPrompt = "nǎge",
        audioText = "哪个",
        targetWord = "哪个",
        correctAnswer = "nage",
        keyboardKeys = listOf("n", "a", "g", "e")
    ),
    Exercise(
        id = "u9_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "到",
        pinyinPrompt = "dào",
        audioText = "到",
        targetWord = "到",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o")
    ),
    Exercise(
        id = "u9_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这两 个包 你 觉得 哪个 好看",
        pinyinPrompt = "Zhèliǎng gèbāo nǐ juéde nǎge hǎokàn",
        audioText = "这两个包你觉得哪个好看。",
        options = listOf(
            ExerciseOption(id = "u9_s8_p2_q6_o1", text = "Dari kedua tas ini menurutmu mana yang bagus?", isCorrect = true),
            ExerciseOption(id = "u9_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dari kedua tas ini menurutmu mana yang bagus?"
    ),
    Exercise(
        id = "u9_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "坐地铁 半 小时 就到 公司 了",
        pinyinPrompt = "Zuòdìtiě bàn xiǎoshí jiùdào gōngsī le",
        audioText = "坐地铁半小时就到公司了。",
        options = listOf(
            ExerciseOption(id = "u9_s8_p2_q7_o1", text = "Naik MRT setengah jam langsung sampai di kantor.", isCorrect = true),
            ExerciseOption(id = "u9_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Naik MRT setengah jam langsung sampai di kantor."
    ),
    Exercise(
        id = "u9_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dari kedua tas ini menurutmu mana yang bagus?\" (arti 哪个 = ________)",
        hanziPrompt = "这两 个包 你 觉得 哪个 好看",
        pinyinPrompt = "Zhèliǎng gèbāo nǐ juéde nǎge hǎokàn",
        audioText = "这两个包你觉得哪个好看。",
        options = listOf(
            ExerciseOption(id = "u9_s8_p2_q8_o1", text = "yang mana", isCorrect = true),
            ExerciseOption(id = "u9_s8_p2_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s8_p2_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "yang mana"
    ),
    Exercise(
        id = "u9_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dari kedua tas ini menurutmu mana yang bagus?",
        audioText = "这两个包你觉得哪个好看。",
        wordChips = listOf(
            WordChip(id = "u9_s8_p2_q9_c1", hanzi = "这两", pinyin = "Zhèliǎng"),
            WordChip(id = "u9_s8_p2_q9_c2", hanzi = "个包", pinyin = "gèbāo"),
            WordChip(id = "u9_s8_p2_q9_c3", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u9_s8_p2_q9_c4", hanzi = "觉得", pinyin = "juéde"),
            WordChip(id = "u9_s8_p2_q9_c5", hanzi = "哪个", pinyin = "nǎge"),
            WordChip(id = "u9_s8_p2_q9_c6", hanzi = "好看", pinyin = "hǎokàn")
        ),
        correctOrder = listOf("这两", "个包", "你", "觉得", "哪个", "好看"),
        correctAnswer = "这两个包你觉得哪个好看"
    ),
    Exercise(
        id = "u9_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Naik MRT setengah jam langsung sampai di kantor.",
        audioText = "坐地铁半小时就到公司了。",
        wordChips = listOf(
            WordChip(id = "u9_s8_p2_q10_c1", hanzi = "坐地铁", pinyin = "Zuòdìtiě"),
            WordChip(id = "u9_s8_p2_q10_c2", hanzi = "半", pinyin = "bàn"),
            WordChip(id = "u9_s8_p2_q10_c3", hanzi = "小时", pinyin = "xiǎoshí"),
            WordChip(id = "u9_s8_p2_q10_c4", hanzi = "就到", pinyin = "jiùdào"),
            WordChip(id = "u9_s8_p2_q10_c5", hanzi = "公司", pinyin = "gōngsī"),
            WordChip(id = "u9_s8_p2_q10_c6", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("坐地铁", "半", "小时", "就到", "公司", "了"),
        correctAnswer = "坐地铁半小时就到公司了"
    )
)
