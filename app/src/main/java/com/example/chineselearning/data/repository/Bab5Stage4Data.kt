package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 4: Siang Hari & Bangun Tidur
 * Kosakata: 白天 (báitiān), 起床 (qǐchuáng)
 */

val bab5Stage4Part1Exercises = listOf(
    Exercise(
        id = "u5_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "白天",
        pinyinPrompt = "báitiān",
        audioText = "白天",
        options = listOf(
            ExerciseOption(id = "u5_s4_p1_q1_o1", text = "siang hari", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u5_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "siang hari"
    ),
    Exercise(
        id = "u5_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "起床",
        pinyinPrompt = "qǐchuáng",
        audioText = "起床",
        options = listOf(
            ExerciseOption(id = "u5_s4_p1_q2_o1", text = "bangun tidur", imageRes = R.drawable.art_action_sleep, isCorrect = true),
            ExerciseOption(id = "u5_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bangun tidur"
    ),
    Exercise(
        id = "u5_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s4_p1_mp1", left = "白天", leftPinyin = "báitiān", right = "siang hari"),
            MatchPair(id = "u5_s4_p1_mp2", left = "起床", leftPinyin = "qǐchuáng", right = "bangun tidur"),
            MatchPair(id = "u5_s4_p1_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s4_p1_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "白天",
        pinyinPrompt = "báitiān",
        audioText = "白天",
        targetWord = "白天",
        correctAnswer = "baitian",
        keyboardKeys = listOf("b", "a", "i", "t", "i", "a", "n")
    ),
    Exercise(
        id = "u5_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "起床",
        pinyinPrompt = "qǐchuáng",
        audioText = "起床",
        targetWord = "起床",
        correctAnswer = "qichuang",
        keyboardKeys = listOf("q", "i", "c", "h", "u", "a", "n", "g")
    ),
    Exercise(
        id = "u5_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "白天 我 在 公司 上班",
        pinyinPrompt = "Báitiān wǒ zài gōngsī shàngbān",
        audioText = "白天我在公司上班。",
        options = listOf(
            ExerciseOption(id = "u5_s4_p1_q6_o1", text = "Siang hari saya bekerja di kantor.", isCorrect = true),
            ExerciseOption(id = "u5_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siang hari saya bekerja di kantor."
    ),
    Exercise(
        id = "u5_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 几 点 起床",
        pinyinPrompt = "Nǐ jǐ diǎn qǐchuáng",
        audioText = "你几点起床。",
        options = listOf(
            ExerciseOption(id = "u5_s4_p1_q7_o1", text = "Kamu bangun tidur pukul berapa?", isCorrect = true),
            ExerciseOption(id = "u5_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu bangun tidur pukul berapa?"
    ),
    Exercise(
        id = "u5_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Siang hari saya bekerja di kantor.\" (arti 白天 = ________)",
        hanziPrompt = "白天 我 在 公司 上班",
        pinyinPrompt = "Báitiān wǒ zài gōngsī shàngbān",
        audioText = "白天我在公司上班。",
        options = listOf(
            ExerciseOption(id = "u5_s4_p1_q8_o1", text = "siang hari", isCorrect = true),
            ExerciseOption(id = "u5_s4_p1_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s4_p1_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "siang hari"
    ),
    Exercise(
        id = "u5_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Siang hari saya bekerja di kantor.",
        audioText = "白天我在公司上班。",
        wordChips = listOf(
            WordChip(id = "u5_s4_p1_q9_c1", hanzi = "白天", pinyin = "Báitiān"),
            WordChip(id = "u5_s4_p1_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u5_s4_p1_q9_c3", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u5_s4_p1_q9_c4", hanzi = "公司", pinyin = "gōngsī"),
            WordChip(id = "u5_s4_p1_q9_c5", hanzi = "上班", pinyin = "shàngbān")
        ),
        correctOrder = listOf("白天", "我", "在", "公司", "上班"),
        correctAnswer = "白天我在公司上班"
    ),
    Exercise(
        id = "u5_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kamu bangun tidur pukul berapa?",
        audioText = "你几点起床。",
        wordChips = listOf(
            WordChip(id = "u5_s4_p1_q10_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u5_s4_p1_q10_c2", hanzi = "几", pinyin = "jǐ"),
            WordChip(id = "u5_s4_p1_q10_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u5_s4_p1_q10_c4", hanzi = "起床", pinyin = "qǐchuáng")
        ),
        correctOrder = listOf("你", "几", "点", "起床"),
        correctAnswer = "你几点起床"
    )
)

val bab5Stage4Part2Exercises = listOf(
    Exercise(
        id = "u5_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "白天",
        pinyinPrompt = "báitiān",
        audioText = "白天",
        options = listOf(
            ExerciseOption(id = "u5_s4_p2_q1_o1", text = "siang hari", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u5_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "siang hari"
    ),
    Exercise(
        id = "u5_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "起床",
        pinyinPrompt = "qǐchuáng",
        audioText = "起床",
        options = listOf(
            ExerciseOption(id = "u5_s4_p2_q2_o1", text = "bangun tidur", imageRes = R.drawable.art_action_sleep, isCorrect = true),
            ExerciseOption(id = "u5_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bangun tidur"
    ),
    Exercise(
        id = "u5_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s4_p2_mp1", left = "白天", leftPinyin = "báitiān", right = "siang hari"),
            MatchPair(id = "u5_s4_p2_mp2", left = "起床", leftPinyin = "qǐchuáng", right = "bangun tidur"),
            MatchPair(id = "u5_s4_p2_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s4_p2_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "白天",
        pinyinPrompt = "báitiān",
        audioText = "白天",
        targetWord = "白天",
        correctAnswer = "baitian",
        keyboardKeys = listOf("b", "a", "i", "t", "i", "a", "n")
    ),
    Exercise(
        id = "u5_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "起床",
        pinyinPrompt = "qǐchuáng",
        audioText = "起床",
        targetWord = "起床",
        correctAnswer = "qichuang",
        keyboardKeys = listOf("q", "i", "c", "h", "u", "a", "n", "g")
    ),
    Exercise(
        id = "u5_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 平时 早上 六点 半 起床",
        pinyinPrompt = "Wǒ píngshí zǎoshang liùdiǎn bàn qǐchuáng",
        audioText = "我平时早上六点半起床。",
        options = listOf(
            ExerciseOption(id = "u5_s4_p2_q6_o1", text = "Saya biasanya bangun pukul setengah tujuh pagi.", isCorrect = true),
            ExerciseOption(id = "u5_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya biasanya bangun pukul setengah tujuh pagi."
    ),
    Exercise(
        id = "u5_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "白天 很 暖和 晚上 有点儿 冷",
        pinyinPrompt = "Báitiān hěn nuǎnhuo wǎnshang yǒudiǎnr lěng",
        audioText = "白天很暖和晚上有点儿冷。",
        options = listOf(
            ExerciseOption(id = "u5_s4_p2_q7_o1", text = "Siang hari cukup hangat, malam hari agak dingin.", isCorrect = true),
            ExerciseOption(id = "u5_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Siang hari cukup hangat, malam hari agak dingin."
    ),
    Exercise(
        id = "u5_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya biasanya bangun pukul setengah tujuh pagi.\" (arti 白天 = ________)",
        hanziPrompt = "我 平时 早上 六点 半 起床",
        pinyinPrompt = "Wǒ píngshí zǎoshang liùdiǎn bàn qǐchuáng",
        audioText = "我平时早上六点半起床。",
        options = listOf(
            ExerciseOption(id = "u5_s4_p2_q8_o1", text = "siang hari", isCorrect = true),
            ExerciseOption(id = "u5_s4_p2_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s4_p2_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "siang hari"
    ),
    Exercise(
        id = "u5_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya biasanya bangun pukul setengah tujuh pagi.",
        audioText = "我平时早上六点半起床。",
        wordChips = listOf(
            WordChip(id = "u5_s4_p2_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u5_s4_p2_q9_c2", hanzi = "平时", pinyin = "píngshí"),
            WordChip(id = "u5_s4_p2_q9_c3", hanzi = "早上", pinyin = "zǎoshang"),
            WordChip(id = "u5_s4_p2_q9_c4", hanzi = "六点", pinyin = "liùdiǎn"),
            WordChip(id = "u5_s4_p2_q9_c5", hanzi = "半", pinyin = "bàn"),
            WordChip(id = "u5_s4_p2_q9_c6", hanzi = "起床", pinyin = "qǐchuáng")
        ),
        correctOrder = listOf("我", "平时", "早上", "六点", "半", "起床"),
        correctAnswer = "我平时早上六点半起床"
    ),
    Exercise(
        id = "u5_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Siang hari cukup hangat, malam hari agak dingin.",
        audioText = "白天很暖和晚上有点儿冷。",
        wordChips = listOf(
            WordChip(id = "u5_s4_p2_q10_c1", hanzi = "白天", pinyin = "Báitiān"),
            WordChip(id = "u5_s4_p2_q10_c2", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u5_s4_p2_q10_c3", hanzi = "暖和", pinyin = "nuǎnhuo"),
            WordChip(id = "u5_s4_p2_q10_c4", hanzi = "晚上", pinyin = "wǎnshang"),
            WordChip(id = "u5_s4_p2_q10_c5", hanzi = "有点儿", pinyin = "yǒudiǎnr"),
            WordChip(id = "u5_s4_p2_q10_c6", hanzi = "冷", pinyin = "lěng")
        ),
        correctOrder = listOf("白天", "很", "暖和", "晚上", "有点儿", "冷"),
        correctAnswer = "白天很暖和晚上有点儿冷"
    )
)
