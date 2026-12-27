package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 7: Waktu, Saat & Menit
 * Kosakata: 时间 (shíjiān), 时候 (shíhou), 分钟 (fēnzhōng)
 */

val bab4Stage7Part1Exercises = listOf(
    Exercise(
        id = "u4_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "时间",
        pinyinPrompt = "shíjiān",
        audioText = "时间",
        options = listOf(
            ExerciseOption(id = "u4_s7_p1_q1_o1", text = "waktu", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "waktu"
    ),
    Exercise(
        id = "u4_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "时候",
        pinyinPrompt = "shíhou",
        audioText = "时候",
        options = listOf(
            ExerciseOption(id = "u4_s7_p1_q2_o1", text = "ketika / saat", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u4_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ketika / saat"
    ),
    Exercise(
        id = "u4_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s7_p1_mp1", left = "时间", leftPinyin = "shíjiān", right = "waktu"),
            MatchPair(id = "u4_s7_p1_mp2", left = "时候", leftPinyin = "shíhou", right = "ketika / saat"),
            MatchPair(id = "u4_s7_p1_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s7_p1_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "时间",
        pinyinPrompt = "shíjiān",
        audioText = "时间",
        targetWord = "时间",
        correctAnswer = "shijian",
        keyboardKeys = listOf("s", "h", "i", "j", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "时候",
        pinyinPrompt = "shíhou",
        audioText = "时候",
        targetWord = "时候",
        correctAnswer = "shihou",
        keyboardKeys = listOf("s", "h", "i", "h", "o", "u")
    ),
    Exercise(
        id = "u4_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 周末 有 时间 吗",
        pinyinPrompt = "Nǐ zhōumò yǒu shíjiān ma",
        audioText = "你周末有时间吗。",
        options = listOf(
            ExerciseOption(id = "u4_s7_p1_q6_o1", text = "Apakah kamu ada waktu akhir pekan ini?", isCorrect = true),
            ExerciseOption(id = "u4_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apakah kamu ada waktu akhir pekan ini?"
    ),
    Exercise(
        id = "u4_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 等 我 五 分钟",
        pinyinPrompt = "Qǐng děng wǒ wǔ fēnzhōng",
        audioText = "请等我五分钟。",
        options = listOf(
            ExerciseOption(id = "u4_s7_p1_q7_o1", text = "Tolong tunggu saya lima menit.", isCorrect = true),
            ExerciseOption(id = "u4_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong tunggu saya lima menit."
    ),
    Exercise(
        id = "u4_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Apakah kamu ada waktu akhir pekan ini?\" (arti 时间 = ________)",
        hanziPrompt = "你 周末 有 时间 吗",
        pinyinPrompt = "Nǐ zhōumò yǒu shíjiān ma",
        audioText = "你周末有时间吗。",
        options = listOf(
            ExerciseOption(id = "u4_s7_p1_q8_o1", text = "waktu", isCorrect = true),
            ExerciseOption(id = "u4_s7_p1_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s7_p1_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "waktu"
    ),
    Exercise(
        id = "u4_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Apakah kamu ada waktu akhir pekan ini?",
        audioText = "你周末有时间吗。",
        wordChips = listOf(
            WordChip(id = "u4_s7_p1_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u4_s7_p1_q9_c2", hanzi = "周末", pinyin = "zhōumò"),
            WordChip(id = "u4_s7_p1_q9_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u4_s7_p1_q9_c4", hanzi = "时间", pinyin = "shíjiān"),
            WordChip(id = "u4_s7_p1_q9_c5", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("你", "周末", "有", "时间", "吗"),
        correctAnswer = "你周末有时间吗"
    ),
    Exercise(
        id = "u4_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tolong tunggu saya lima menit.",
        audioText = "请等我五分钟。",
        wordChips = listOf(
            WordChip(id = "u4_s7_p1_q10_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u4_s7_p1_q10_c2", hanzi = "等", pinyin = "děng"),
            WordChip(id = "u4_s7_p1_q10_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u4_s7_p1_q10_c4", hanzi = "五", pinyin = "wǔ"),
            WordChip(id = "u4_s7_p1_q10_c5", hanzi = "分钟", pinyin = "fēnzhōng")
        ),
        correctOrder = listOf("请", "等", "我", "五", "分钟"),
        correctAnswer = "请等我五分钟"
    )
)

val bab4Stage7Part2Exercises = listOf(
    Exercise(
        id = "u4_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "时候",
        pinyinPrompt = "shíhou",
        audioText = "时候",
        options = listOf(
            ExerciseOption(id = "u4_s7_p2_q1_o1", text = "ketika / saat", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u4_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ketika / saat"
    ),
    Exercise(
        id = "u4_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "分钟",
        pinyinPrompt = "fēnzhōng",
        audioText = "分钟",
        options = listOf(
            ExerciseOption(id = "u4_s7_p2_q2_o1", text = "menit (durasi)", imageRes = R.drawable.art_time_clock, isCorrect = true),
            ExerciseOption(id = "u4_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menit (durasi)"
    ),
    Exercise(
        id = "u4_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s7_p2_mp1", left = "时候", leftPinyin = "shíhou", right = "ketika / saat"),
            MatchPair(id = "u4_s7_p2_mp2", left = "分钟", leftPinyin = "fēnzhōng", right = "menit (durasi)"),
            MatchPair(id = "u4_s7_p2_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s7_p2_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "时候",
        pinyinPrompt = "shíhou",
        audioText = "时候",
        targetWord = "时候",
        correctAnswer = "shihou",
        keyboardKeys = listOf("s", "h", "i", "h", "o", "u")
    ),
    Exercise(
        id = "u4_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "分钟",
        pinyinPrompt = "fēnzhōng",
        audioText = "分钟",
        targetWord = "分钟",
        correctAnswer = "fenzhong",
        keyboardKeys = listOf("f", "e", "n", "z", "h", "o", "n", "g")
    ),
    Exercise(
        id = "u4_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 什么 时候 有空 一起 吃饭",
        pinyinPrompt = "Nǐ shénme shíhou yǒukòng yìqǐ chīfàn",
        audioText = "你什么时候有空一起吃饭。",
        options = listOf(
            ExerciseOption(id = "u4_s7_p2_q6_o1", text = "Kapan kamu ada waktu luang makan bersama?", isCorrect = true),
            ExerciseOption(id = "u4_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kapan kamu ada waktu luang makan bersama?"
    ),
    Exercise(
        id = "u4_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "走路 去 地铁站 只要 十 分钟",
        pinyinPrompt = "Zǒulù qù dìtiězhàn zhǐyào shí fēnzhōng",
        audioText = "走路去地铁站只要十分钟。",
        options = listOf(
            ExerciseOption(id = "u4_s7_p2_q7_o1", text = "Jalan kaki ke stasiun MRT hanya butuh sepuluh menit.", isCorrect = true),
            ExerciseOption(id = "u4_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Jalan kaki ke stasiun MRT hanya butuh sepuluh menit."
    ),
    Exercise(
        id = "u4_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kapan kamu ada waktu luang makan bersama?\" (arti 时候 = ________)",
        hanziPrompt = "你 什么 时候 有空 一起 吃饭",
        pinyinPrompt = "Nǐ shénme shíhou yǒukòng yìqǐ chīfàn",
        audioText = "你什么时候有空一起吃饭。",
        options = listOf(
            ExerciseOption(id = "u4_s7_p2_q8_o1", text = "ketika", isCorrect = true),
            ExerciseOption(id = "u4_s7_p2_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s7_p2_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "ketika"
    ),
    Exercise(
        id = "u4_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kapan kamu ada waktu luang makan bersama?",
        audioText = "你什么时候有空一起吃饭。",
        wordChips = listOf(
            WordChip(id = "u4_s7_p2_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u4_s7_p2_q9_c2", hanzi = "什么", pinyin = "shénme"),
            WordChip(id = "u4_s7_p2_q9_c3", hanzi = "时候", pinyin = "shíhou"),
            WordChip(id = "u4_s7_p2_q9_c4", hanzi = "有空", pinyin = "yǒukòng"),
            WordChip(id = "u4_s7_p2_q9_c5", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u4_s7_p2_q9_c6", hanzi = "吃饭", pinyin = "chīfàn")
        ),
        correctOrder = listOf("你", "什么", "时候", "有空", "一起", "吃饭"),
        correctAnswer = "你什么时候有空一起吃饭"
    ),
    Exercise(
        id = "u4_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Jalan kaki ke stasiun MRT hanya butuh sepuluh menit.",
        audioText = "走路去地铁站只要十分钟。",
        wordChips = listOf(
            WordChip(id = "u4_s7_p2_q10_c1", hanzi = "走路", pinyin = "Zǒulù"),
            WordChip(id = "u4_s7_p2_q10_c2", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u4_s7_p2_q10_c3", hanzi = "地铁站", pinyin = "dìtiězhàn"),
            WordChip(id = "u4_s7_p2_q10_c4", hanzi = "只要", pinyin = "zhǐyào"),
            WordChip(id = "u4_s7_p2_q10_c5", hanzi = "十", pinyin = "shí"),
            WordChip(id = "u4_s7_p2_q10_c6", hanzi = "分钟", pinyin = "fēnzhōng")
        ),
        correctOrder = listOf("走路", "去", "地铁站", "只要", "十", "分钟"),
        correctAnswer = "走路去地铁站只要十分钟"
    )
)
