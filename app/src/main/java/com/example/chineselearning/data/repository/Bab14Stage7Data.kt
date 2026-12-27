package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 7: Anjing & Kucing
 * Kosakata: 狗 (gǒu), 猫 (māo)
 */

val bab14Stage7Part1Exercises = listOf(
    Exercise(
        id = "u14_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "狗",
        pinyinPrompt = "gǒu",
        audioText = "狗",
        options = listOf(
            ExerciseOption(id = "u14_s7_p1_q1_o1", text = "anjing", imageRes = R.drawable.art_nature_bird, isCorrect = true),
            ExerciseOption(id = "u14_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anjing"
    ),
    Exercise(
        id = "u14_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "猫",
        pinyinPrompt = "māo",
        audioText = "猫",
        options = listOf(
            ExerciseOption(id = "u14_s7_p1_q2_o1", text = "kucing", imageRes = R.drawable.art_nature_bird, isCorrect = true),
            ExerciseOption(id = "u14_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kucing"
    ),
    Exercise(
        id = "u14_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s7_p1_mp1", left = "狗", leftPinyin = "gǒu", right = "anjing"),
            MatchPair(id = "u14_s7_p1_mp2", left = "猫", leftPinyin = "māo", right = "kucing"),
            MatchPair(id = "u14_s7_p1_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s7_p1_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "狗",
        pinyinPrompt = "gǒu",
        audioText = "狗",
        targetWord = "狗",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u")
    ),
    Exercise(
        id = "u14_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "猫",
        pinyinPrompt = "māo",
        audioText = "猫",
        targetWord = "猫",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o")
    ),
    Exercise(
        id = "u14_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我家 养 了 小 狗",
        pinyinPrompt = "Wǒjiā yǎng le xiǎo gǒu",
        audioText = "我家养了小狗。",
        options = listOf(
            ExerciseOption(id = "u14_s7_p1_q6_o1", text = "Rumah saya memelihara anak anjing.", isCorrect = true),
            ExerciseOption(id = "u14_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Rumah saya memelihara anak anjing."
    ),
    Exercise(
        id = "u14_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这只 小 猫 很 可爱",
        pinyinPrompt = "Zhèzhī xiǎo māo hěn kěài",
        audioText = "这只小猫很可爱。",
        options = listOf(
            ExerciseOption(id = "u14_s7_p1_q7_o1", text = "Anak kucing ini sangat lucu.", isCorrect = true),
            ExerciseOption(id = "u14_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Anak kucing ini sangat lucu."
    ),
    Exercise(
        id = "u14_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Rumah saya memelihara anak anjing.\" (arti 狗 = ________)",
        hanziPrompt = "我家 养 了 小 狗",
        pinyinPrompt = "Wǒjiā yǎng le xiǎo gǒu",
        audioText = "我家养了小狗。",
        options = listOf(
            ExerciseOption(id = "u14_s7_p1_q8_o1", text = "anjing", isCorrect = true),
            ExerciseOption(id = "u14_s7_p1_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s7_p1_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "anjing"
    ),
    Exercise(
        id = "u14_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Rumah saya memelihara anak anjing.",
        audioText = "我家养了小狗。",
        wordChips = listOf(
            WordChip(id = "u14_s7_p1_q9_c1", hanzi = "我家", pinyin = "Wǒjiā"),
            WordChip(id = "u14_s7_p1_q9_c2", hanzi = "养", pinyin = "yǎng"),
            WordChip(id = "u14_s7_p1_q9_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u14_s7_p1_q9_c4", hanzi = "小", pinyin = "xiǎo"),
            WordChip(id = "u14_s7_p1_q9_c5", hanzi = "狗", pinyin = "gǒu")
        ),
        correctOrder = listOf("我家", "养", "了", "小", "狗"),
        correctAnswer = "我家养了小狗"
    ),
    Exercise(
        id = "u14_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Anak kucing ini sangat lucu.",
        audioText = "这只小猫很可爱。",
        wordChips = listOf(
            WordChip(id = "u14_s7_p1_q10_c1", hanzi = "这只", pinyin = "Zhèzhī"),
            WordChip(id = "u14_s7_p1_q10_c2", hanzi = "小", pinyin = "xiǎo"),
            WordChip(id = "u14_s7_p1_q10_c3", hanzi = "猫", pinyin = "māo"),
            WordChip(id = "u14_s7_p1_q10_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u14_s7_p1_q10_c5", hanzi = "可爱", pinyin = "kěài")
        ),
        correctOrder = listOf("这只", "小", "猫", "很", "可爱"),
        correctAnswer = "这只小猫很可爱"
    )
)

val bab14Stage7Part2Exercises = listOf(
    Exercise(
        id = "u14_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "狗",
        pinyinPrompt = "gǒu",
        audioText = "狗",
        options = listOf(
            ExerciseOption(id = "u14_s7_p2_q1_o1", text = "anjing", imageRes = R.drawable.art_nature_bird, isCorrect = true),
            ExerciseOption(id = "u14_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anjing"
    ),
    Exercise(
        id = "u14_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "猫",
        pinyinPrompt = "māo",
        audioText = "猫",
        options = listOf(
            ExerciseOption(id = "u14_s7_p2_q2_o1", text = "kucing", imageRes = R.drawable.art_nature_bird, isCorrect = true),
            ExerciseOption(id = "u14_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kucing"
    ),
    Exercise(
        id = "u14_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s7_p2_mp1", left = "狗", leftPinyin = "gǒu", right = "anjing"),
            MatchPair(id = "u14_s7_p2_mp2", left = "猫", leftPinyin = "māo", right = "kucing"),
            MatchPair(id = "u14_s7_p2_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s7_p2_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "狗",
        pinyinPrompt = "gǒu",
        audioText = "狗",
        targetWord = "狗",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u")
    ),
    Exercise(
        id = "u14_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "猫",
        pinyinPrompt = "māo",
        audioText = "猫",
        targetWord = "猫",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o")
    ),
    Exercise(
        id = "u14_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "傍晚奶奶 经常 带小 狗去 公园 散步",
        pinyinPrompt = "Bàngwǎnnǎinai jīngcháng dàixiǎo gǒuqù gōngyuán sànbù",
        audioText = "傍晚奶奶经常带小狗去公园散步。",
        options = listOf(
            ExerciseOption(id = "u14_s7_p2_q6_o1", text = "Menjelang sore nenek sering mengajak anjing kecil jalan di taman.", isCorrect = true),
            ExerciseOption(id = "u14_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Menjelang sore nenek sering mengajak anjing kecil jalan di taman."
    ),
    Exercise(
        id = "u14_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "那只 白猫 喜欢在 阳台 上晒 太阳",
        pinyinPrompt = "Nàzhī báimāo xǐhuanzài yángtái shàngshài tàiyáng",
        audioText = "那只白猫喜欢在阳台上晒太阳。",
        options = listOf(
            ExerciseOption(id = "u14_s7_p2_q7_o1", text = "Kucing putih itu suka berjemur di balkon.", isCorrect = true),
            ExerciseOption(id = "u14_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kucing putih itu suka berjemur di balkon."
    ),
    Exercise(
        id = "u14_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Menjelang sore nenek sering mengajak anjing kecil jalan di taman.\" (arti 狗 = ________)",
        hanziPrompt = "傍晚奶奶 经常 带小 狗去 公园 散步",
        pinyinPrompt = "Bàngwǎnnǎinai jīngcháng dàixiǎo gǒuqù gōngyuán sànbù",
        audioText = "傍晚奶奶经常带小狗去公园散步。",
        options = listOf(
            ExerciseOption(id = "u14_s7_p2_q8_o1", text = "anjing", isCorrect = true),
            ExerciseOption(id = "u14_s7_p2_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s7_p2_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "anjing"
    ),
    Exercise(
        id = "u14_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Menjelang sore nenek sering mengajak anjing kecil jalan di taman.",
        audioText = "傍晚奶奶经常带小狗去公园散步。",
        wordChips = listOf(
            WordChip(id = "u14_s7_p2_q9_c1", hanzi = "傍晚奶奶", pinyin = "Bàngwǎnnǎinai"),
            WordChip(id = "u14_s7_p2_q9_c2", hanzi = "经常", pinyin = "jīngcháng"),
            WordChip(id = "u14_s7_p2_q9_c3", hanzi = "带小", pinyin = "dàixiǎo"),
            WordChip(id = "u14_s7_p2_q9_c4", hanzi = "狗去", pinyin = "gǒuqù"),
            WordChip(id = "u14_s7_p2_q9_c5", hanzi = "公园", pinyin = "gōngyuán"),
            WordChip(id = "u14_s7_p2_q9_c6", hanzi = "散步", pinyin = "sànbù")
        ),
        correctOrder = listOf("傍晚奶奶", "经常", "带小", "狗去", "公园", "散步"),
        correctAnswer = "傍晚奶奶经常带小狗去公园散步"
    ),
    Exercise(
        id = "u14_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kucing putih itu suka berjemur di balkon.",
        audioText = "那只白猫喜欢在阳台上晒太阳。",
        wordChips = listOf(
            WordChip(id = "u14_s7_p2_q10_c1", hanzi = "那只", pinyin = "Nàzhī"),
            WordChip(id = "u14_s7_p2_q10_c2", hanzi = "白猫", pinyin = "báimāo"),
            WordChip(id = "u14_s7_p2_q10_c3", hanzi = "喜欢在", pinyin = "xǐhuanzài"),
            WordChip(id = "u14_s7_p2_q10_c4", hanzi = "阳台", pinyin = "yángtái"),
            WordChip(id = "u14_s7_p2_q10_c5", hanzi = "上晒", pinyin = "shàngshài"),
            WordChip(id = "u14_s7_p2_q10_c6", hanzi = "太阳", pinyin = "tàiyáng")
        ),
        correctOrder = listOf("那只", "白猫", "喜欢在", "阳台", "上晒", "太阳"),
        correctAnswer = "那只白猫喜欢在阳台上晒太阳"
    )
)
