package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 5: Jangan & Benar
 * Kosakata: 不要 (búyào), 对 (duì)
 */

val bab16Stage5Part1Exercises = listOf(
    Exercise(
        id = "u16_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "不要",
        pinyinPrompt = "búyào",
        audioText = "不要",
        options = listOf(
            ExerciseOption(id = "u16_s5_p1_q1_o1", text = "jangan", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u16_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "jangan"
    ),
    Exercise(
        id = "u16_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "对",
        pinyinPrompt = "duì",
        audioText = "对",
        options = listOf(
            ExerciseOption(id = "u16_s5_p1_q2_o1", text = "benar / terhadap", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u16_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "benar / terhadap"
    ),
    Exercise(
        id = "u16_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s5_p1_mp1", left = "不要", leftPinyin = "búyào", right = "jangan"),
            MatchPair(id = "u16_s5_p1_mp2", left = "对", leftPinyin = "duì", right = "benar / terhadap"),
            MatchPair(id = "u16_s5_p1_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s5_p1_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "不要",
        pinyinPrompt = "búyào",
        audioText = "不要",
        targetWord = "不要",
        correctAnswer = "buyao",
        keyboardKeys = listOf("b", "u", "y", "a", "o")
    ),
    Exercise(
        id = "u16_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "对",
        pinyinPrompt = "duì",
        audioText = "对",
        targetWord = "对",
        correctAnswer = "dui",
        keyboardKeys = listOf("d", "u", "i")
    ),
    Exercise(
        id = "u16_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "太 晚 了 不要 熬夜",
        pinyinPrompt = "Tài wǎn le búyào áoyè",
        audioText = "太晚了不要熬夜。",
        options = listOf(
            ExerciseOption(id = "u16_s5_p1_q6_o1", text = "Sudah larut, jangan begadang.", isCorrect = true),
            ExerciseOption(id = "u16_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sudah larut, jangan begadang."
    ),
    Exercise(
        id = "u16_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 说 得 很 对",
        pinyinPrompt = "Nǐ shuō de hěn duì",
        audioText = "你说得很对。",
        options = listOf(
            ExerciseOption(id = "u16_s5_p1_q7_o1", text = "Yang kamu katakan sangat benar.", isCorrect = true),
            ExerciseOption(id = "u16_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Yang kamu katakan sangat benar."
    ),
    Exercise(
        id = "u16_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sudah larut, jangan begadang.\" (arti 不要 = ________)",
        hanziPrompt = "太 晚 了 不要 熬夜",
        pinyinPrompt = "Tài wǎn le búyào áoyè",
        audioText = "太晚了不要熬夜。",
        options = listOf(
            ExerciseOption(id = "u16_s5_p1_q8_o1", text = "jangan", isCorrect = true),
            ExerciseOption(id = "u16_s5_p1_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s5_p1_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "jangan"
    ),
    Exercise(
        id = "u16_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sudah larut, jangan begadang.",
        audioText = "太晚了不要熬夜。",
        wordChips = listOf(
            WordChip(id = "u16_s5_p1_q9_c1", hanzi = "太", pinyin = "Tài"),
            WordChip(id = "u16_s5_p1_q9_c2", hanzi = "晚", pinyin = "wǎn"),
            WordChip(id = "u16_s5_p1_q9_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u16_s5_p1_q9_c4", hanzi = "不要", pinyin = "búyào"),
            WordChip(id = "u16_s5_p1_q9_c5", hanzi = "熬夜", pinyin = "áoyè")
        ),
        correctOrder = listOf("太", "晚", "了", "不要", "熬夜"),
        correctAnswer = "太晚了不要熬夜"
    ),
    Exercise(
        id = "u16_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Yang kamu katakan sangat benar.",
        audioText = "你说得很对。",
        wordChips = listOf(
            WordChip(id = "u16_s5_p1_q10_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u16_s5_p1_q10_c2", hanzi = "说", pinyin = "shuō"),
            WordChip(id = "u16_s5_p1_q10_c3", hanzi = "得", pinyin = "de"),
            WordChip(id = "u16_s5_p1_q10_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u16_s5_p1_q10_c5", hanzi = "对", pinyin = "duì")
        ),
        correctOrder = listOf("你", "说", "得", "很", "对"),
        correctAnswer = "你说得很对"
    )
)

val bab16Stage5Part2Exercises = listOf(
    Exercise(
        id = "u16_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "不要",
        pinyinPrompt = "búyào",
        audioText = "不要",
        options = listOf(
            ExerciseOption(id = "u16_s5_p2_q1_o1", text = "jangan", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u16_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "jangan"
    ),
    Exercise(
        id = "u16_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "对",
        pinyinPrompt = "duì",
        audioText = "对",
        options = listOf(
            ExerciseOption(id = "u16_s5_p2_q2_o1", text = "benar / terhadap", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u16_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "benar / terhadap"
    ),
    Exercise(
        id = "u16_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s5_p2_mp1", left = "不要", leftPinyin = "búyào", right = "jangan"),
            MatchPair(id = "u16_s5_p2_mp2", left = "对", leftPinyin = "duì", right = "benar / terhadap"),
            MatchPair(id = "u16_s5_p2_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s5_p2_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "不要",
        pinyinPrompt = "búyào",
        audioText = "不要",
        targetWord = "不要",
        correctAnswer = "buyao",
        keyboardKeys = listOf("b", "u", "y", "a", "o")
    ),
    Exercise(
        id = "u16_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "对",
        pinyinPrompt = "duì",
        audioText = "对",
        targetWord = "对",
        correctAnswer = "dui",
        keyboardKeys = listOf("d", "u", "i")
    ),
    Exercise(
        id = "u16_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "生病时 不要 喝 冰水 多喝 温水",
        pinyinPrompt = "Shēngbìngshí búyào hē bīngshuǐ duōhē wēnshuǐ",
        audioText = "生病时不要喝冰水多喝温水。",
        options = listOf(
            ExerciseOption(id = "u16_s5_p2_q6_o1", text = "Saat sakit jangan minum air es, perbanyak air hangat.", isCorrect = true),
            ExerciseOption(id = "u16_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saat sakit jangan minum air es, perbanyak air hangat."
    ),
    Exercise(
        id = "u16_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "每天 跑步对 身体 健康 非常 好",
        pinyinPrompt = "Měitiān pǎobùduì shēntǐ jiànkāng fēicháng hǎo",
        audioText = "每天跑步对身体健康非常好。",
        options = listOf(
            ExerciseOption(id = "u16_s5_p2_q7_o1", text = "Lari setiap hari sangat baik bagi kesehatan tubuh.", isCorrect = true),
            ExerciseOption(id = "u16_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Lari setiap hari sangat baik bagi kesehatan tubuh."
    ),
    Exercise(
        id = "u16_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saat sakit jangan minum air es, perbanyak air hangat.\" (arti 不要 = ________)",
        hanziPrompt = "生病时 不要 喝 冰水 多喝 温水",
        pinyinPrompt = "Shēngbìngshí búyào hē bīngshuǐ duōhē wēnshuǐ",
        audioText = "生病时不要喝冰水多喝温水。",
        options = listOf(
            ExerciseOption(id = "u16_s5_p2_q8_o1", text = "jangan", isCorrect = true),
            ExerciseOption(id = "u16_s5_p2_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s5_p2_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "jangan"
    ),
    Exercise(
        id = "u16_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saat sakit jangan minum air es, perbanyak air hangat.",
        audioText = "生病时不要喝冰水多喝温水。",
        wordChips = listOf(
            WordChip(id = "u16_s5_p2_q9_c1", hanzi = "生病时", pinyin = "Shēngbìngshí"),
            WordChip(id = "u16_s5_p2_q9_c2", hanzi = "不要", pinyin = "búyào"),
            WordChip(id = "u16_s5_p2_q9_c3", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u16_s5_p2_q9_c4", hanzi = "冰水", pinyin = "bīngshuǐ"),
            WordChip(id = "u16_s5_p2_q9_c5", hanzi = "多喝", pinyin = "duōhē"),
            WordChip(id = "u16_s5_p2_q9_c6", hanzi = "温水", pinyin = "wēnshuǐ")
        ),
        correctOrder = listOf("生病时", "不要", "喝", "冰水", "多喝", "温水"),
        correctAnswer = "生病时不要喝冰水多喝温水"
    ),
    Exercise(
        id = "u16_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Lari setiap hari sangat baik bagi kesehatan tubuh.",
        audioText = "每天跑步对身体健康非常好。",
        wordChips = listOf(
            WordChip(id = "u16_s5_p2_q10_c1", hanzi = "每天", pinyin = "Měitiān"),
            WordChip(id = "u16_s5_p2_q10_c2", hanzi = "跑步对", pinyin = "pǎobùduì"),
            WordChip(id = "u16_s5_p2_q10_c3", hanzi = "身体", pinyin = "shēntǐ"),
            WordChip(id = "u16_s5_p2_q10_c4", hanzi = "健康", pinyin = "jiànkāng"),
            WordChip(id = "u16_s5_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u16_s5_p2_q10_c6", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("每天", "跑步对", "身体", "健康", "非常", "好"),
        correctAnswer = "每天跑步对身体健康非常好"
    )
)
