package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 2: Angka 3 & 4
 * Kosakata: 三 (sān), 四 (sì)
 */

val bab3Stage2Part1Exercises = listOf(
    Exercise(
        id = "u3_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "三",
        pinyinPrompt = "sān",
        audioText = "三",
        options = listOf(
            ExerciseOption(id = "u3_s2_p1_q1_o1", text = "tiga", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u3_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tiga"
    ),
    Exercise(
        id = "u3_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "四",
        pinyinPrompt = "sì",
        audioText = "四",
        options = listOf(
            ExerciseOption(id = "u3_s2_p1_q2_o1", text = "empat", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u3_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "empat"
    ),
    Exercise(
        id = "u3_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s2_p1_mp1", left = "三", leftPinyin = "sān", right = "tiga"),
            MatchPair(id = "u3_s2_p1_mp2", left = "四", leftPinyin = "sì", right = "empat"),
            MatchPair(id = "u3_s2_p1_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s2_p1_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "三",
        pinyinPrompt = "sān",
        audioText = "三",
        targetWord = "三",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n")
    ),
    Exercise(
        id = "u3_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "四",
        pinyinPrompt = "sì",
        audioText = "四",
        targetWord = "四",
        correctAnswer = "si",
        keyboardKeys = listOf("s", "i")
    ),
    Exercise(
        id = "u3_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下午 三 点 见",
        pinyinPrompt = "Xiàwǔ sān diǎn jiàn",
        audioText = "下午三点见。",
        options = listOf(
            ExerciseOption(id = "u3_s2_p1_q6_o1", text = "Sampai jumpa pukul tiga sore.", isCorrect = true),
            ExerciseOption(id = "u3_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sampai jumpa pukul tiga sore."
    ),
    Exercise(
        id = "u3_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "桌子 上 有 四 个",
        pinyinPrompt = "Zhuōzi shàng yǒu sì gè",
        audioText = "桌子上有四个。",
        options = listOf(
            ExerciseOption(id = "u3_s2_p1_q7_o1", text = "Di atas meja ada empat buah.", isCorrect = true),
            ExerciseOption(id = "u3_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di atas meja ada empat buah."
    ),
    Exercise(
        id = "u3_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sampai jumpa pukul tiga sore.\" (arti 三 = ________)",
        hanziPrompt = "下午 三 点 见",
        pinyinPrompt = "Xiàwǔ sān diǎn jiàn",
        audioText = "下午三点见。",
        options = listOf(
            ExerciseOption(id = "u3_s2_p1_q8_o1", text = "tiga", isCorrect = true),
            ExerciseOption(id = "u3_s2_p1_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s2_p1_q8_o4", text = "empat", isCorrect = false)
        ),
        correctAnswer = "tiga"
    ),
    Exercise(
        id = "u3_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sampai jumpa pukul tiga sore.",
        audioText = "下午三点见。",
        wordChips = listOf(
            WordChip(id = "u3_s2_p1_q9_c1", hanzi = "下午", pinyin = "Xiàwǔ"),
            WordChip(id = "u3_s2_p1_q9_c2", hanzi = "三", pinyin = "sān"),
            WordChip(id = "u3_s2_p1_q9_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u3_s2_p1_q9_c4", hanzi = "见", pinyin = "jiàn")
        ),
        correctOrder = listOf("下午", "三", "点", "见"),
        correctAnswer = "下午三点见"
    ),
    Exercise(
        id = "u3_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di atas meja ada empat buah.",
        audioText = "桌子上有四个。",
        wordChips = listOf(
            WordChip(id = "u3_s2_p1_q10_c1", hanzi = "桌子", pinyin = "Zhuōzi"),
            WordChip(id = "u3_s2_p1_q10_c2", hanzi = "上", pinyin = "shàng"),
            WordChip(id = "u3_s2_p1_q10_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u3_s2_p1_q10_c4", hanzi = "四", pinyin = "sì"),
            WordChip(id = "u3_s2_p1_q10_c5", hanzi = "个", pinyin = "gè")
        ),
        correctOrder = listOf("桌子", "上", "有", "四", "个"),
        correctAnswer = "桌子上有四个"
    )
)

val bab3Stage2Part2Exercises = listOf(
    Exercise(
        id = "u3_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "三",
        pinyinPrompt = "sān",
        audioText = "三",
        options = listOf(
            ExerciseOption(id = "u3_s2_p2_q1_o1", text = "tiga", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u3_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tiga"
    ),
    Exercise(
        id = "u3_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "四",
        pinyinPrompt = "sì",
        audioText = "四",
        options = listOf(
            ExerciseOption(id = "u3_s2_p2_q2_o1", text = "empat", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u3_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "empat"
    ),
    Exercise(
        id = "u3_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s2_p2_mp1", left = "三", leftPinyin = "sān", right = "tiga"),
            MatchPair(id = "u3_s2_p2_mp2", left = "四", leftPinyin = "sì", right = "empat"),
            MatchPair(id = "u3_s2_p2_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s2_p2_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "三",
        pinyinPrompt = "sān",
        audioText = "三",
        targetWord = "三",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n")
    ),
    Exercise(
        id = "u3_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "四",
        pinyinPrompt = "sì",
        audioText = "四",
        targetWord = "四",
        correctAnswer = "si",
        keyboardKeys = listOf("s", "i")
    ),
    Exercise(
        id = "u3_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 班有 三 位 印尼 同学",
        pinyinPrompt = "Wǒmen bānyǒu sān wèi Yìnní tóngxué",
        audioText = "我们班有三位印尼同学。",
        options = listOf(
            ExerciseOption(id = "u3_s2_p2_q6_o1", text = "Di kelas kami ada tiga teman dari Indonesia.", isCorrect = true),
            ExerciseOption(id = "u3_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di kelas kami ada tiga teman dari Indonesia."
    ),
    Exercise(
        id = "u3_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 每天 下午 四点 去 跑步",
        pinyinPrompt = "Tā měitiān xiàwǔ sìdiǎn qù pǎobù",
        audioText = "他每天下午四点去跑步。",
        options = listOf(
            ExerciseOption(id = "u3_s2_p2_q7_o1", text = "Dia setiap hari pukul empat sore pergi berlari.", isCorrect = true),
            ExerciseOption(id = "u3_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia setiap hari pukul empat sore pergi berlari."
    ),
    Exercise(
        id = "u3_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di kelas kami ada tiga teman dari Indonesia.\" (arti 三 = ________)",
        hanziPrompt = "我们 班有 三 位 印尼 同学",
        pinyinPrompt = "Wǒmen bānyǒu sān wèi Yìnní tóngxué",
        audioText = "我们班有三位印尼同学。",
        options = listOf(
            ExerciseOption(id = "u3_s2_p2_q8_o1", text = "tiga", isCorrect = true),
            ExerciseOption(id = "u3_s2_p2_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s2_p2_q8_o4", text = "empat", isCorrect = false)
        ),
        correctAnswer = "tiga"
    ),
    Exercise(
        id = "u3_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di kelas kami ada tiga teman dari Indonesia.",
        audioText = "我们班有三位印尼同学。",
        wordChips = listOf(
            WordChip(id = "u3_s2_p2_q9_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u3_s2_p2_q9_c2", hanzi = "班有", pinyin = "bānyǒu"),
            WordChip(id = "u3_s2_p2_q9_c3", hanzi = "三", pinyin = "sān"),
            WordChip(id = "u3_s2_p2_q9_c4", hanzi = "位", pinyin = "wèi"),
            WordChip(id = "u3_s2_p2_q9_c5", hanzi = "印尼", pinyin = "Yìnní"),
            WordChip(id = "u3_s2_p2_q9_c6", hanzi = "同学", pinyin = "tóngxué")
        ),
        correctOrder = listOf("我们", "班有", "三", "位", "印尼", "同学"),
        correctAnswer = "我们班有三位印尼同学"
    ),
    Exercise(
        id = "u3_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Dia setiap hari pukul empat sore pergi berlari.",
        audioText = "他每天下午四点去跑步。",
        wordChips = listOf(
            WordChip(id = "u3_s2_p2_q10_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u3_s2_p2_q10_c2", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u3_s2_p2_q10_c3", hanzi = "下午", pinyin = "xiàwǔ"),
            WordChip(id = "u3_s2_p2_q10_c4", hanzi = "四点", pinyin = "sìdiǎn"),
            WordChip(id = "u3_s2_p2_q10_c5", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u3_s2_p2_q10_c6", hanzi = "跑步", pinyin = "pǎobù")
        ),
        correctOrder = listOf("他", "每天", "下午", "四点", "去", "跑步"),
        correctAnswer = "他每天下午四点去跑步"
    )
)
