package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 8: Bertemu & Sampai Jumpa
 * Kosakata: 见 (jiàn), 再见 (zàijiàn)
 */

val bab4Stage8Part1Exercises = listOf(
    Exercise(
        id = "u4_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "见",
        pinyinPrompt = "jiàn",
        audioText = "见",
        options = listOf(
            ExerciseOption(id = "u4_s8_p1_q1_o1", text = "bertemu", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u4_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bertemu"
    ),
    Exercise(
        id = "u4_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "再见",
        pinyinPrompt = "zàijiàn",
        audioText = "再见",
        options = listOf(
            ExerciseOption(id = "u4_s8_p1_q2_o1", text = "sampai jumpa", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u4_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sampai jumpa"
    ),
    Exercise(
        id = "u4_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s8_p1_mp1", left = "见", leftPinyin = "jiàn", right = "bertemu"),
            MatchPair(id = "u4_s8_p1_mp2", left = "再见", leftPinyin = "zàijiàn", right = "sampai jumpa"),
            MatchPair(id = "u4_s8_p1_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s8_p1_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "见",
        pinyinPrompt = "jiàn",
        audioText = "见",
        targetWord = "见",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s8_p1_q5",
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
        id = "u4_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下午 三 点 见",
        pinyinPrompt = "Xiàwǔ sān diǎn jiàn",
        audioText = "下午三点见。",
        options = listOf(
            ExerciseOption(id = "u4_s8_p1_q6_o1", text = "Sampai jumpa pukul tiga sore.", isCorrect = true),
            ExerciseOption(id = "u4_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sampai jumpa pukul tiga sore."
    ),
    Exercise(
        id = "u4_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "朋友 们 明天 再见",
        pinyinPrompt = "Péngyou men míngtiān zàijiàn",
        audioText = "朋友们明天再见。",
        options = listOf(
            ExerciseOption(id = "u4_s8_p1_q7_o1", text = "Teman-teman, sampai jumpa besok.", isCorrect = true),
            ExerciseOption(id = "u4_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Teman-teman, sampai jumpa besok."
    ),
    Exercise(
        id = "u4_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sampai jumpa pukul tiga sore.\" (arti 见 = ________)",
        hanziPrompt = "下午 三 点 见",
        pinyinPrompt = "Xiàwǔ sān diǎn jiàn",
        audioText = "下午三点见。",
        options = listOf(
            ExerciseOption(id = "u4_s8_p1_q8_o1", text = "bertemu", isCorrect = true),
            ExerciseOption(id = "u4_s8_p1_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s8_p1_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "bertemu"
    ),
    Exercise(
        id = "u4_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sampai jumpa pukul tiga sore.",
        audioText = "下午三点见。",
        wordChips = listOf(
            WordChip(id = "u4_s8_p1_q9_c1", hanzi = "下午", pinyin = "Xiàwǔ"),
            WordChip(id = "u4_s8_p1_q9_c2", hanzi = "三", pinyin = "sān"),
            WordChip(id = "u4_s8_p1_q9_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u4_s8_p1_q9_c4", hanzi = "见", pinyin = "jiàn")
        ),
        correctOrder = listOf("下午", "三", "点", "见"),
        correctAnswer = "下午三点见"
    ),
    Exercise(
        id = "u4_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Teman-teman, sampai jumpa besok.",
        audioText = "朋友们明天再见。",
        wordChips = listOf(
            WordChip(id = "u4_s8_p1_q10_c1", hanzi = "朋友", pinyin = "Péngyou"),
            WordChip(id = "u4_s8_p1_q10_c2", hanzi = "们", pinyin = "men"),
            WordChip(id = "u4_s8_p1_q10_c3", hanzi = "明天", pinyin = "míngtiān"),
            WordChip(id = "u4_s8_p1_q10_c4", hanzi = "再见", pinyin = "zàijiàn")
        ),
        correctOrder = listOf("朋友", "们", "明天", "再见"),
        correctAnswer = "朋友们明天再见"
    )
)

val bab4Stage8Part2Exercises = listOf(
    Exercise(
        id = "u4_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "见",
        pinyinPrompt = "jiàn",
        audioText = "见",
        options = listOf(
            ExerciseOption(id = "u4_s8_p2_q1_o1", text = "bertemu", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u4_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bertemu"
    ),
    Exercise(
        id = "u4_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "再见",
        pinyinPrompt = "zàijiàn",
        audioText = "再见",
        options = listOf(
            ExerciseOption(id = "u4_s8_p2_q2_o1", text = "sampai jumpa", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u4_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sampai jumpa"
    ),
    Exercise(
        id = "u4_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s8_p2_mp1", left = "见", leftPinyin = "jiàn", right = "bertemu"),
            MatchPair(id = "u4_s8_p2_mp2", left = "再见", leftPinyin = "zàijiàn", right = "sampai jumpa"),
            MatchPair(id = "u4_s8_p2_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s8_p2_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "见",
        pinyinPrompt = "jiàn",
        audioText = "见",
        targetWord = "见",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s8_p2_q5",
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
        id = "u4_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 明天 早上 在 校门口 见",
        pinyinPrompt = "Wǒmen míngtiān zǎoshang zài xiàoménkǒu jiàn",
        audioText = "我们明天早上在校门口见。",
        options = listOf(
            ExerciseOption(id = "u4_s8_p2_q6_o1", text = "Besok pagi kita bertemu di depan gerbang sekolah.", isCorrect = true),
            ExerciseOption(id = "u4_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok pagi kita bertemu di depan gerbang sekolah."
    ),
    Exercise(
        id = "u4_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "时间 不早 了 咱们 明天 再见",
        pinyinPrompt = "Shíjiān bùzǎo le zánmen míngtiān zàijiàn",
        audioText = "时间不早了咱们明天再见。",
        options = listOf(
            ExerciseOption(id = "u4_s8_p2_q7_o1", text = "Hari sudah larut, sampai jumpa besok ya.", isCorrect = true),
            ExerciseOption(id = "u4_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari sudah larut, sampai jumpa besok ya."
    ),
    Exercise(
        id = "u4_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Besok pagi kita bertemu di depan gerbang sekolah.\" (arti 见 = ________)",
        hanziPrompt = "我们 明天 早上 在 校门口 见",
        pinyinPrompt = "Wǒmen míngtiān zǎoshang zài xiàoménkǒu jiàn",
        audioText = "我们明天早上在校门口见。",
        options = listOf(
            ExerciseOption(id = "u4_s8_p2_q8_o1", text = "bertemu", isCorrect = true),
            ExerciseOption(id = "u4_s8_p2_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s8_p2_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "bertemu"
    ),
    Exercise(
        id = "u4_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Besok pagi kita bertemu di depan gerbang sekolah.",
        audioText = "我们明天早上在校门口见。",
        wordChips = listOf(
            WordChip(id = "u4_s8_p2_q9_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u4_s8_p2_q9_c2", hanzi = "明天", pinyin = "míngtiān"),
            WordChip(id = "u4_s8_p2_q9_c3", hanzi = "早上", pinyin = "zǎoshang"),
            WordChip(id = "u4_s8_p2_q9_c4", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u4_s8_p2_q9_c5", hanzi = "校门口", pinyin = "xiàoménkǒu"),
            WordChip(id = "u4_s8_p2_q9_c6", hanzi = "见", pinyin = "jiàn")
        ),
        correctOrder = listOf("我们", "明天", "早上", "在", "校门口", "见"),
        correctAnswer = "我们明天早上在校门口见"
    ),
    Exercise(
        id = "u4_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari sudah larut, sampai jumpa besok ya.",
        audioText = "时间不早了咱们明天再见。",
        wordChips = listOf(
            WordChip(id = "u4_s8_p2_q10_c1", hanzi = "时间", pinyin = "Shíjiān"),
            WordChip(id = "u4_s8_p2_q10_c2", hanzi = "不早", pinyin = "bùzǎo"),
            WordChip(id = "u4_s8_p2_q10_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u4_s8_p2_q10_c4", hanzi = "咱们", pinyin = "zánmen"),
            WordChip(id = "u4_s8_p2_q10_c5", hanzi = "明天", pinyin = "míngtiān"),
            WordChip(id = "u4_s8_p2_q10_c6", hanzi = "再见", pinyin = "zàijiàn")
        ),
        correctOrder = listOf("时间", "不早", "了", "咱们", "明天", "再见"),
        correctAnswer = "时间不早了咱们明天再见"
    )
)
