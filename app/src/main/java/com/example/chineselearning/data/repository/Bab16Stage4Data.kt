package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 4: Bisa (Keahlian) & Ingin
 * Kosakata: 会 (huì), 要 (yào)
 */

val bab16Stage4Part1Exercises = listOf(
    Exercise(
        id = "u16_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "会",
        pinyinPrompt = "huì",
        audioText = "会",
        options = listOf(
            ExerciseOption(id = "u16_s4_p1_q1_o1", text = "bisa (keahlian) / akan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u16_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bisa (keahlian) / akan"
    ),
    Exercise(
        id = "u16_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "要",
        pinyinPrompt = "yào",
        audioText = "要",
        options = listOf(
            ExerciseOption(id = "u16_s4_p1_q2_o1", text = "ingin / harus", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u16_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ingin / harus"
    ),
    Exercise(
        id = "u16_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s4_p1_mp1", left = "会", leftPinyin = "huì", right = "bisa (keahlian) / akan"),
            MatchPair(id = "u16_s4_p1_mp2", left = "要", leftPinyin = "yào", right = "ingin / harus"),
            MatchPair(id = "u16_s4_p1_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s4_p1_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "会",
        pinyinPrompt = "huì",
        audioText = "会",
        targetWord = "会",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i")
    ),
    Exercise(
        id = "u16_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "要",
        pinyinPrompt = "yào",
        audioText = "要",
        targetWord = "要",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o")
    ),
    Exercise(
        id = "u16_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 会 说 汉语",
        pinyinPrompt = "Wǒ huì shuō Hànyǔ",
        audioText = "我会说汉语。",
        options = listOf(
            ExerciseOption(id = "u16_s4_p1_q6_o1", text = "Saya bisa berbicara bahasa Mandarin.", isCorrect = true),
            ExerciseOption(id = "u16_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya bisa berbicara bahasa Mandarin."
    ),
    Exercise(
        id = "u16_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 要 一 杯 热茶",
        pinyinPrompt = "Wǒ yào yì bēi rèchá",
        audioText = "我要一杯热茶。",
        options = listOf(
            ExerciseOption(id = "u16_s4_p1_q7_o1", text = "Saya mau secangkir teh hangat.", isCorrect = true),
            ExerciseOption(id = "u16_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya mau secangkir teh hangat."
    ),
    Exercise(
        id = "u16_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya bisa berbicara bahasa Mandarin.\" (arti 会 = ________)",
        hanziPrompt = "我 会 说 汉语",
        pinyinPrompt = "Wǒ huì shuō Hànyǔ",
        audioText = "我会说汉语。",
        options = listOf(
            ExerciseOption(id = "u16_s4_p1_q8_o1", text = "bisa (keahlian)", isCorrect = true),
            ExerciseOption(id = "u16_s4_p1_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s4_p1_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "bisa (keahlian)"
    ),
    Exercise(
        id = "u16_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya bisa berbicara bahasa Mandarin.",
        audioText = "我会说汉语。",
        wordChips = listOf(
            WordChip(id = "u16_s4_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u16_s4_p1_q9_c2", hanzi = "会", pinyin = "huì"),
            WordChip(id = "u16_s4_p1_q9_c3", hanzi = "说", pinyin = "shuō"),
            WordChip(id = "u16_s4_p1_q9_c4", hanzi = "汉语", pinyin = "Hànyǔ")
        ),
        correctOrder = listOf("我", "会", "说", "汉语"),
        correctAnswer = "我会说汉语"
    ),
    Exercise(
        id = "u16_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya mau secangkir teh hangat.",
        audioText = "我要一杯热茶。",
        wordChips = listOf(
            WordChip(id = "u16_s4_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u16_s4_p1_q10_c2", hanzi = "要", pinyin = "yào"),
            WordChip(id = "u16_s4_p1_q10_c3", hanzi = "一", pinyin = "yì"),
            WordChip(id = "u16_s4_p1_q10_c4", hanzi = "杯", pinyin = "bēi"),
            WordChip(id = "u16_s4_p1_q10_c5", hanzi = "热茶", pinyin = "rèchá")
        ),
        correctOrder = listOf("我", "要", "一", "杯", "热茶"),
        correctAnswer = "我要一杯热茶"
    )
)

val bab16Stage4Part2Exercises = listOf(
    Exercise(
        id = "u16_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "会",
        pinyinPrompt = "huì",
        audioText = "会",
        options = listOf(
            ExerciseOption(id = "u16_s4_p2_q1_o1", text = "bisa (keahlian) / akan", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u16_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bisa (keahlian) / akan"
    ),
    Exercise(
        id = "u16_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "要",
        pinyinPrompt = "yào",
        audioText = "要",
        options = listOf(
            ExerciseOption(id = "u16_s4_p2_q2_o1", text = "ingin / harus", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u16_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ingin / harus"
    ),
    Exercise(
        id = "u16_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s4_p2_mp1", left = "会", leftPinyin = "huì", right = "bisa (keahlian) / akan"),
            MatchPair(id = "u16_s4_p2_mp2", left = "要", leftPinyin = "yào", right = "ingin / harus"),
            MatchPair(id = "u16_s4_p2_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s4_p2_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "会",
        pinyinPrompt = "huì",
        audioText = "会",
        targetWord = "会",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i")
    ),
    Exercise(
        id = "u16_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "要",
        pinyinPrompt = "yào",
        audioText = "要",
        targetWord = "要",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o")
    ),
    Exercise(
        id = "u16_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "姐姐 不仅会 做饭 还会 做 蛋糕",
        pinyinPrompt = "Jiějie bùjǐnhuì zuòfàn háihuì zuò dàngāo",
        audioText = "姐姐不仅会做饭还会做蛋糕。",
        options = listOf(
            ExerciseOption(id = "u16_s4_p2_q6_o1", text = "Kakak tidak hanya bisa memasak, juga bisa membuat kue.", isCorrect = true),
            ExerciseOption(id = "u16_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakak tidak hanya bisa memasak, juga bisa membuat kue."
    ),
    Exercise(
        id = "u16_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "明天有 考试 今晚 我要 好好 复习",
        pinyinPrompt = "Míngtiānyǒu kǎoshì jīnwǎn wǒyào hǎohāo fùxí",
        audioText = "明天有考试今晚我要好好复习。",
        options = listOf(
            ExerciseOption(id = "u16_s4_p2_q7_o1", text = "Besok ada ujian, malam ini saya harus giat mengulang.", isCorrect = true),
            ExerciseOption(id = "u16_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok ada ujian, malam ini saya harus giat mengulang."
    ),
    Exercise(
        id = "u16_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kakak tidak hanya bisa memasak, juga bisa membuat kue.\" (arti 会 = ________)",
        hanziPrompt = "姐姐 不仅会 做饭 还会 做 蛋糕",
        pinyinPrompt = "Jiějie bùjǐnhuì zuòfàn háihuì zuò dàngāo",
        audioText = "姐姐不仅会做饭还会做蛋糕。",
        options = listOf(
            ExerciseOption(id = "u16_s4_p2_q8_o1", text = "bisa (keahlian)", isCorrect = true),
            ExerciseOption(id = "u16_s4_p2_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s4_p2_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "bisa (keahlian)"
    ),
    Exercise(
        id = "u16_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kakak tidak hanya bisa memasak, juga bisa membuat kue.",
        audioText = "姐姐不仅会做饭还会做蛋糕。",
        wordChips = listOf(
            WordChip(id = "u16_s4_p2_q9_c1", hanzi = "姐姐", pinyin = "Jiějie"),
            WordChip(id = "u16_s4_p2_q9_c2", hanzi = "不仅会", pinyin = "bùjǐnhuì"),
            WordChip(id = "u16_s4_p2_q9_c3", hanzi = "做饭", pinyin = "zuòfàn"),
            WordChip(id = "u16_s4_p2_q9_c4", hanzi = "还会", pinyin = "háihuì"),
            WordChip(id = "u16_s4_p2_q9_c5", hanzi = "做", pinyin = "zuò"),
            WordChip(id = "u16_s4_p2_q9_c6", hanzi = "蛋糕", pinyin = "dàngāo")
        ),
        correctOrder = listOf("姐姐", "不仅会", "做饭", "还会", "做", "蛋糕"),
        correctAnswer = "姐姐不仅会做饭还会做蛋糕"
    ),
    Exercise(
        id = "u16_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Besok ada ujian, malam ini saya harus giat mengulang.",
        audioText = "明天有考试今晚我要好好复习。",
        wordChips = listOf(
            WordChip(id = "u16_s4_p2_q10_c1", hanzi = "明天有", pinyin = "Míngtiānyǒu"),
            WordChip(id = "u16_s4_p2_q10_c2", hanzi = "考试", pinyin = "kǎoshì"),
            WordChip(id = "u16_s4_p2_q10_c3", hanzi = "今晚", pinyin = "jīnwǎn"),
            WordChip(id = "u16_s4_p2_q10_c4", hanzi = "我要", pinyin = "wǒyào"),
            WordChip(id = "u16_s4_p2_q10_c5", hanzi = "好好", pinyin = "hǎohāo"),
            WordChip(id = "u16_s4_p2_q10_c6", hanzi = "复习", pinyin = "fùxí")
        ),
        correctOrder = listOf("明天有", "考试", "今晚", "我要", "好好", "复习"),
        correctAnswer = "明天有考试今晚我要好好复习"
    )
)
