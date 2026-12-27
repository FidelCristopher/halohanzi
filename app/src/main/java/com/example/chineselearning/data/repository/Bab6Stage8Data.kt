package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 8: Kursi & Usia
 * Kosakata: 椅子 (yǐzi), 岁 (suì)
 */

val bab6Stage8Part1Exercises = listOf(
    Exercise(
        id = "u6_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "椅子",
        pinyinPrompt = "yǐzi",
        audioText = "椅子",
        options = listOf(
            ExerciseOption(id = "u6_s8_p1_q1_o1", text = "kursi", imageRes = R.drawable.art_fam_chair, isCorrect = true),
            ExerciseOption(id = "u6_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kursi"
    ),
    Exercise(
        id = "u6_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "岁",
        pinyinPrompt = "suì",
        audioText = "岁",
        options = listOf(
            ExerciseOption(id = "u6_s8_p1_q2_o1", text = "tahun (usia)", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u6_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun (usia)"
    ),
    Exercise(
        id = "u6_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s8_p1_mp1", left = "椅子", leftPinyin = "yǐzi", right = "kursi"),
            MatchPair(id = "u6_s8_p1_mp2", left = "岁", leftPinyin = "suì", right = "tahun (usia)"),
            MatchPair(id = "u6_s8_p1_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s8_p1_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "椅子",
        pinyinPrompt = "yǐzi",
        audioText = "椅子",
        targetWord = "椅子",
        correctAnswer = "yizi",
        keyboardKeys = listOf("y", "i", "z", "i")
    ),
    Exercise(
        id = "u6_s8_p1_q5",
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
        id = "u6_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 坐 这 把 椅子",
        pinyinPrompt = "Qǐng zuò zhè bǎ yǐzi",
        audioText = "请坐这把椅子。",
        options = listOf(
            ExerciseOption(id = "u6_s8_p1_q6_o1", text = "Silakan duduk di kursi ini.", isCorrect = true),
            ExerciseOption(id = "u6_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Silakan duduk di kursi ini."
    ),
    Exercise(
        id = "u6_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "弟弟 今年 五 岁",
        pinyinPrompt = "Dìdi jīnnián wǔ suì",
        audioText = "弟弟今年五岁。",
        options = listOf(
            ExerciseOption(id = "u6_s8_p1_q7_o1", text = "Adik tahun ini lima tahun.", isCorrect = true),
            ExerciseOption(id = "u6_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik tahun ini lima tahun."
    ),
    Exercise(
        id = "u6_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Silakan duduk di kursi ini.\" (arti 椅子 = ________)",
        hanziPrompt = "请 坐 这 把 椅子",
        pinyinPrompt = "Qǐng zuò zhè bǎ yǐzi",
        audioText = "请坐这把椅子。",
        options = listOf(
            ExerciseOption(id = "u6_s8_p1_q8_o1", text = "kursi", isCorrect = true),
            ExerciseOption(id = "u6_s8_p1_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s8_p1_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "kursi"
    ),
    Exercise(
        id = "u6_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Silakan duduk di kursi ini.",
        audioText = "请坐这把椅子。",
        wordChips = listOf(
            WordChip(id = "u6_s8_p1_q9_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u6_s8_p1_q9_c2", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u6_s8_p1_q9_c3", hanzi = "这", pinyin = "zhè"),
            WordChip(id = "u6_s8_p1_q9_c4", hanzi = "把", pinyin = "bǎ"),
            WordChip(id = "u6_s8_p1_q9_c5", hanzi = "椅子", pinyin = "yǐzi")
        ),
        correctOrder = listOf("请", "坐", "这", "把", "椅子"),
        correctAnswer = "请坐这把椅子"
    ),
    Exercise(
        id = "u6_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Adik tahun ini lima tahun.",
        audioText = "弟弟今年五岁。",
        wordChips = listOf(
            WordChip(id = "u6_s8_p1_q10_c1", hanzi = "弟弟", pinyin = "Dìdi"),
            WordChip(id = "u6_s8_p1_q10_c2", hanzi = "今年", pinyin = "jīnnián"),
            WordChip(id = "u6_s8_p1_q10_c3", hanzi = "五", pinyin = "wǔ"),
            WordChip(id = "u6_s8_p1_q10_c4", hanzi = "岁", pinyin = "suì")
        ),
        correctOrder = listOf("弟弟", "今年", "五", "岁"),
        correctAnswer = "弟弟今年五岁"
    )
)

val bab6Stage8Part2Exercises = listOf(
    Exercise(
        id = "u6_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "椅子",
        pinyinPrompt = "yǐzi",
        audioText = "椅子",
        options = listOf(
            ExerciseOption(id = "u6_s8_p2_q1_o1", text = "kursi", imageRes = R.drawable.art_fam_chair, isCorrect = true),
            ExerciseOption(id = "u6_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kursi"
    ),
    Exercise(
        id = "u6_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "岁",
        pinyinPrompt = "suì",
        audioText = "岁",
        options = listOf(
            ExerciseOption(id = "u6_s8_p2_q2_o1", text = "tahun (usia)", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u6_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun (usia)"
    ),
    Exercise(
        id = "u6_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s8_p2_mp1", left = "椅子", leftPinyin = "yǐzi", right = "kursi"),
            MatchPair(id = "u6_s8_p2_mp2", left = "岁", leftPinyin = "suì", right = "tahun (usia)"),
            MatchPair(id = "u6_s8_p2_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s8_p2_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "椅子",
        pinyinPrompt = "yǐzi",
        audioText = "椅子",
        targetWord = "椅子",
        correctAnswer = "yizi",
        keyboardKeys = listOf("y", "i", "z", "i")
    ),
    Exercise(
        id = "u6_s8_p2_q5",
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
        id = "u6_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "桌子 旁边 放着 两把 木 椅子",
        pinyinPrompt = "Zhuōzi pángbiān fàngzhe liǎngbǎ mù yǐzi",
        audioText = "桌子旁边放着两把木椅子。",
        options = listOf(
            ExerciseOption(id = "u6_s8_p2_q6_o1", text = "Di samping meja ada dua kursi kayu.", isCorrect = true),
            ExerciseOption(id = "u6_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di samping meja ada dua kursi kayu."
    ),
    Exercise(
        id = "u6_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "小 弟弟 今年 刚满 五 岁",
        pinyinPrompt = "Xiǎo dìdi jīnnián gāngmǎn wǔ suì",
        audioText = "小弟弟今年刚满五岁。",
        options = listOf(
            ExerciseOption(id = "u6_s8_p2_q7_o1", text = "Adik laki-laki tahun ini baru genap lima tahun.", isCorrect = true),
            ExerciseOption(id = "u6_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik laki-laki tahun ini baru genap lima tahun."
    ),
    Exercise(
        id = "u6_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di samping meja ada dua kursi kayu.\" (arti 椅子 = ________)",
        hanziPrompt = "桌子 旁边 放着 两把 木 椅子",
        pinyinPrompt = "Zhuōzi pángbiān fàngzhe liǎngbǎ mù yǐzi",
        audioText = "桌子旁边放着两把木椅子。",
        options = listOf(
            ExerciseOption(id = "u6_s8_p2_q8_o1", text = "kursi", isCorrect = true),
            ExerciseOption(id = "u6_s8_p2_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s8_p2_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "kursi"
    ),
    Exercise(
        id = "u6_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di samping meja ada dua kursi kayu.",
        audioText = "桌子旁边放着两把木椅子。",
        wordChips = listOf(
            WordChip(id = "u6_s8_p2_q9_c1", hanzi = "桌子", pinyin = "Zhuōzi"),
            WordChip(id = "u6_s8_p2_q9_c2", hanzi = "旁边", pinyin = "pángbiān"),
            WordChip(id = "u6_s8_p2_q9_c3", hanzi = "放着", pinyin = "fàngzhe"),
            WordChip(id = "u6_s8_p2_q9_c4", hanzi = "两把", pinyin = "liǎngbǎ"),
            WordChip(id = "u6_s8_p2_q9_c5", hanzi = "木", pinyin = "mù"),
            WordChip(id = "u6_s8_p2_q9_c6", hanzi = "椅子", pinyin = "yǐzi")
        ),
        correctOrder = listOf("桌子", "旁边", "放着", "两把", "木", "椅子"),
        correctAnswer = "桌子旁边放着两把木椅子"
    ),
    Exercise(
        id = "u6_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Adik laki-laki tahun ini baru genap lima tahun.",
        audioText = "小弟弟今年刚满五岁。",
        wordChips = listOf(
            WordChip(id = "u6_s8_p2_q10_c1", hanzi = "小", pinyin = "Xiǎo"),
            WordChip(id = "u6_s8_p2_q10_c2", hanzi = "弟弟", pinyin = "dìdi"),
            WordChip(id = "u6_s8_p2_q10_c3", hanzi = "今年", pinyin = "jīnnián"),
            WordChip(id = "u6_s8_p2_q10_c4", hanzi = "刚满", pinyin = "gāngmǎn"),
            WordChip(id = "u6_s8_p2_q10_c5", hanzi = "五", pinyin = "wǔ"),
            WordChip(id = "u6_s8_p2_q10_c6", hanzi = "岁", pinyin = "suì")
        ),
        correctOrder = listOf("小", "弟弟", "今年", "刚满", "五", "岁"),
        correctAnswer = "小弟弟今年刚满五岁"
    )
)
