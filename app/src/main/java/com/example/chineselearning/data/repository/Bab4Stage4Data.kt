package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 4: Tahun Lalu, Bulan & Tanggal
 * Kosakata: 去年 (qùnián), 月 (yuè), 号 (hào)
 */

val bab4Stage4Part1Exercises = listOf(
    Exercise(
        id = "u4_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "去年",
        pinyinPrompt = "qùnián",
        audioText = "去年",
        options = listOf(
            ExerciseOption(id = "u4_s4_p1_q1_o1", text = "tahun lalu", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahun lalu"
    ),
    Exercise(
        id = "u4_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "月",
        pinyinPrompt = "yuè",
        audioText = "月",
        options = listOf(
            ExerciseOption(id = "u4_s4_p1_q2_o1", text = "bulan", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bulan"
    ),
    Exercise(
        id = "u4_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s4_p1_mp1", left = "去年", leftPinyin = "qùnián", right = "tahun lalu"),
            MatchPair(id = "u4_s4_p1_mp2", left = "月", leftPinyin = "yuè", right = "bulan"),
            MatchPair(id = "u4_s4_p1_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s4_p1_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "去年",
        pinyinPrompt = "qùnián",
        audioText = "去年",
        targetWord = "去年",
        correctAnswer = "qunian",
        keyboardKeys = listOf("q", "u", "n", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "月",
        pinyinPrompt = "yuè",
        audioText = "月",
        targetWord = "月",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e")
    ),
    Exercise(
        id = "u4_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "去年 我 学 汉语",
        pinyinPrompt = "Qùnián wǒ xué Hànyǔ",
        audioText = "去年我学汉语。",
        options = listOf(
            ExerciseOption(id = "u4_s4_p1_q6_o1", text = "Tahun lalu saya belajar bahasa Mandarin.", isCorrect = true),
            ExerciseOption(id = "u4_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tahun lalu saya belajar bahasa Mandarin."
    ),
    Exercise(
        id = "u4_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 五 月 八 号",
        pinyinPrompt = "Jīntiān wǔ yuè bā hào",
        audioText = "今天五月八号。",
        options = listOf(
            ExerciseOption(id = "u4_s4_p1_q7_o1", text = "Hari ini tanggal delapan Mei.", isCorrect = true),
            ExerciseOption(id = "u4_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini tanggal delapan Mei."
    ),
    Exercise(
        id = "u4_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tahun lalu saya belajar bahasa Mandarin.\" (arti 去年 = ________)",
        hanziPrompt = "去年 我 学 汉语",
        pinyinPrompt = "Qùnián wǒ xué Hànyǔ",
        audioText = "去年我学汉语。",
        options = listOf(
            ExerciseOption(id = "u4_s4_p1_q8_o1", text = "tahun lalu", isCorrect = true),
            ExerciseOption(id = "u4_s4_p1_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s4_p1_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "tahun lalu"
    ),
    Exercise(
        id = "u4_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tahun lalu saya belajar bahasa Mandarin.",
        audioText = "去年我学汉语。",
        wordChips = listOf(
            WordChip(id = "u4_s4_p1_q9_c1", hanzi = "去年", pinyin = "Qùnián"),
            WordChip(id = "u4_s4_p1_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u4_s4_p1_q9_c3", hanzi = "学", pinyin = "xué"),
            WordChip(id = "u4_s4_p1_q9_c4", hanzi = "汉语", pinyin = "Hànyǔ")
        ),
        correctOrder = listOf("去年", "我", "学", "汉语"),
        correctAnswer = "去年我学汉语"
    ),
    Exercise(
        id = "u4_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari ini tanggal delapan Mei.",
        audioText = "今天五月八号。",
        wordChips = listOf(
            WordChip(id = "u4_s4_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u4_s4_p1_q10_c2", hanzi = "五", pinyin = "wǔ"),
            WordChip(id = "u4_s4_p1_q10_c3", hanzi = "月", pinyin = "yuè"),
            WordChip(id = "u4_s4_p1_q10_c4", hanzi = "八", pinyin = "bā"),
            WordChip(id = "u4_s4_p1_q10_c5", hanzi = "号", pinyin = "hào")
        ),
        correctOrder = listOf("今天", "五", "月", "八", "号"),
        correctAnswer = "今天五月八号"
    )
)

val bab4Stage4Part2Exercises = listOf(
    Exercise(
        id = "u4_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "月",
        pinyinPrompt = "yuè",
        audioText = "月",
        options = listOf(
            ExerciseOption(id = "u4_s4_p2_q1_o1", text = "bulan", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bulan"
    ),
    Exercise(
        id = "u4_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "号",
        pinyinPrompt = "hào",
        audioText = "号",
        options = listOf(
            ExerciseOption(id = "u4_s4_p2_q2_o1", text = "tanggal", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tanggal"
    ),
    Exercise(
        id = "u4_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s4_p2_mp1", left = "月", leftPinyin = "yuè", right = "bulan"),
            MatchPair(id = "u4_s4_p2_mp2", left = "号", leftPinyin = "hào", right = "tanggal"),
            MatchPair(id = "u4_s4_p2_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s4_p2_mp4", left = "明天", leftPinyin = "míngtiān", right = "besok")
        )
    ),
    Exercise(
        id = "u4_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "月",
        pinyinPrompt = "yuè",
        audioText = "月",
        targetWord = "月",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e")
    ),
    Exercise(
        id = "u4_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "号",
        pinyinPrompt = "hào",
        audioText = "号",
        targetWord = "号",
        correctAnswer = "hao",
        keyboardKeys = listOf("h", "a", "o")
    ),
    Exercise(
        id = "u4_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我的 生日 是十 月 三 号",
        pinyinPrompt = "Wǒde shēngrì shìshí yuè sān hào",
        audioText = "我的生日是十月三号。",
        options = listOf(
            ExerciseOption(id = "u4_s4_p2_q6_o1", text = "Ulang tahun saya tanggal tiga Oktober.", isCorrect = true),
            ExerciseOption(id = "u4_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ulang tahun saya tanggal tiga Oktober."
    ),
    Exercise(
        id = "u4_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "去年 八月 我 去 过 上海",
        pinyinPrompt = "Qùnián bāyuè wǒ qù guò Shànghǎi",
        audioText = "去年八月我去过上海。",
        options = listOf(
            ExerciseOption(id = "u4_s4_p2_q7_o1", text = "Bulan Agustus tahun lalu saya pernah pergi ke Shanghai.", isCorrect = true),
            ExerciseOption(id = "u4_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Bulan Agustus tahun lalu saya pernah pergi ke Shanghai."
    ),
    Exercise(
        id = "u4_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ulang tahun saya tanggal tiga Oktober.\" (arti 月 = ________)",
        hanziPrompt = "我的 生日 是十 月 三 号",
        pinyinPrompt = "Wǒde shēngrì shìshí yuè sān hào",
        audioText = "我的生日是十月三号。",
        options = listOf(
            ExerciseOption(id = "u4_s4_p2_q8_o1", text = "bulan", isCorrect = true),
            ExerciseOption(id = "u4_s4_p2_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q8_o3", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s4_p2_q8_o4", text = "kemarin", isCorrect = false)
        ),
        correctAnswer = "bulan"
    ),
    Exercise(
        id = "u4_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ulang tahun saya tanggal tiga Oktober.",
        audioText = "我的生日是十月三号。",
        wordChips = listOf(
            WordChip(id = "u4_s4_p2_q9_c1", hanzi = "我的", pinyin = "Wǒde"),
            WordChip(id = "u4_s4_p2_q9_c2", hanzi = "生日", pinyin = "shēngrì"),
            WordChip(id = "u4_s4_p2_q9_c3", hanzi = "是十", pinyin = "shìshí"),
            WordChip(id = "u4_s4_p2_q9_c4", hanzi = "月", pinyin = "yuè"),
            WordChip(id = "u4_s4_p2_q9_c5", hanzi = "三", pinyin = "sān"),
            WordChip(id = "u4_s4_p2_q9_c6", hanzi = "号", pinyin = "hào")
        ),
        correctOrder = listOf("我的", "生日", "是十", "月", "三", "号"),
        correctAnswer = "我的生日是十月三号"
    ),
    Exercise(
        id = "u4_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Bulan Agustus tahun lalu saya pernah pergi ke Shanghai.",
        audioText = "去年八月我去过上海。",
        wordChips = listOf(
            WordChip(id = "u4_s4_p2_q10_c1", hanzi = "去年", pinyin = "Qùnián"),
            WordChip(id = "u4_s4_p2_q10_c2", hanzi = "八月", pinyin = "bāyuè"),
            WordChip(id = "u4_s4_p2_q10_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u4_s4_p2_q10_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u4_s4_p2_q10_c5", hanzi = "过", pinyin = "guò"),
            WordChip(id = "u4_s4_p2_q10_c6", hanzi = "上海", pinyin = "Shànghǎi")
        ),
        correctOrder = listOf("去年", "八月", "我", "去", "过", "上海"),
        correctAnswer = "去年八月我去过上海"
    )
)
