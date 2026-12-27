package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 1: Sakit & Berobat
 * Kosakata: 生病 (shēngbìng), 看病 (kànbìng)
 */

val bab16Stage1Part1Exercises = listOf(
    Exercise(
        id = "u16_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "生病",
        pinyinPrompt = "shēngbìng",
        audioText = "生病",
        options = listOf(
            ExerciseOption(id = "u16_s1_p1_q1_o1", text = "sakit", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u16_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sakit"
    ),
    Exercise(
        id = "u16_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "看病",
        pinyinPrompt = "kànbìng",
        audioText = "看病",
        options = listOf(
            ExerciseOption(id = "u16_s1_p1_q2_o1", text = "berobat / periksa dokter", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u16_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berobat / periksa dokter"
    ),
    Exercise(
        id = "u16_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s1_p1_mp1", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s1_p1_mp2", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter"),
            MatchPair(id = "u16_s1_p1_mp3", left = "医院", leftPinyin = "yīyuàn", right = "rumah sakit"),
            MatchPair(id = "u16_s1_p1_mp4", left = "病", leftPinyin = "bìng", right = "penyakit / sakit")
        )
    ),
    Exercise(
        id = "u16_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "生病",
        pinyinPrompt = "shēngbìng",
        audioText = "生病",
        targetWord = "生病",
        correctAnswer = "shengbing",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "b", "i", "n", "g")
    ),
    Exercise(
        id = "u16_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "看病",
        pinyinPrompt = "kànbìng",
        audioText = "看病",
        targetWord = "看病",
        correctAnswer = "kanbing",
        keyboardKeys = listOf("k", "a", "n", "b", "i", "n", "g")
    ),
    Exercise(
        id = "u16_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 今天 生病 了",
        pinyinPrompt = "Tā jīntiān shēngbìng le",
        audioText = "他今天生病了。",
        options = listOf(
            ExerciseOption(id = "u16_s1_p1_q6_o1", text = "Hari ini dia sedang sakit.", isCorrect = true),
            ExerciseOption(id = "u16_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini dia sedang sakit."
    ),
    Exercise(
        id = "u16_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "妈妈 带 我 看病",
        pinyinPrompt = "Māma dài wǒ kànbìng",
        audioText = "妈妈带我看病。",
        options = listOf(
            ExerciseOption(id = "u16_s1_p1_q7_o1", text = "Ibu membawa saya periksa ke dokter.", isCorrect = true),
            ExerciseOption(id = "u16_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ibu membawa saya periksa ke dokter."
    ),
    Exercise(
        id = "u16_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Hari ini dia sedang sakit.\" (arti 生病 = ________)",
        hanziPrompt = "他 今天 生病 了",
        pinyinPrompt = "Tā jīntiān shēngbìng le",
        audioText = "他今天生病了。",
        options = listOf(
            ExerciseOption(id = "u16_s1_p1_q8_o1", text = "sakit", isCorrect = true),
            ExerciseOption(id = "u16_s1_p1_q8_o2", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q8_o3", text = "rumah sakit", isCorrect = false),
            ExerciseOption(id = "u16_s1_p1_q8_o4", text = "penyakit", isCorrect = false)
        ),
        correctAnswer = "sakit"
    ),
    Exercise(
        id = "u16_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Hari ini dia sedang sakit.",
        audioText = "他今天生病了。",
        wordChips = listOf(
            WordChip(id = "u16_s1_p1_q9_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u16_s1_p1_q9_c2", hanzi = "今天", pinyin = "jīntiān"),
            WordChip(id = "u16_s1_p1_q9_c3", hanzi = "生病", pinyin = "shēngbìng"),
            WordChip(id = "u16_s1_p1_q9_c4", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("他", "今天", "生病", "了"),
        correctAnswer = "他今天生病了"
    ),
    Exercise(
        id = "u16_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Ibu membawa saya periksa ke dokter.",
        audioText = "妈妈带我看病。",
        wordChips = listOf(
            WordChip(id = "u16_s1_p1_q10_c1", hanzi = "妈妈", pinyin = "Māma"),
            WordChip(id = "u16_s1_p1_q10_c2", hanzi = "带", pinyin = "dài"),
            WordChip(id = "u16_s1_p1_q10_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u16_s1_p1_q10_c4", hanzi = "看病", pinyin = "kànbìng")
        ),
        correctOrder = listOf("妈妈", "带", "我", "看病"),
        correctAnswer = "妈妈带我看病"
    )
)

val bab16Stage1Part2Exercises = listOf(
    Exercise(
        id = "u16_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "生病",
        pinyinPrompt = "shēngbìng",
        audioText = "生病",
        options = listOf(
            ExerciseOption(id = "u16_s1_p2_q1_o1", text = "sakit", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u16_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sakit"
    ),
    Exercise(
        id = "u16_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "看病",
        pinyinPrompt = "kànbìng",
        audioText = "看病",
        options = listOf(
            ExerciseOption(id = "u16_s1_p2_q2_o1", text = "berobat / periksa dokter", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u16_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berobat / periksa dokter"
    ),
    Exercise(
        id = "u16_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s1_p2_mp1", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s1_p2_mp2", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter"),
            MatchPair(id = "u16_s1_p2_mp3", left = "医院", leftPinyin = "yīyuàn", right = "rumah sakit"),
            MatchPair(id = "u16_s1_p2_mp4", left = "病", leftPinyin = "bìng", right = "penyakit / sakit")
        )
    ),
    Exercise(
        id = "u16_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "生病",
        pinyinPrompt = "shēngbìng",
        audioText = "生病",
        targetWord = "生病",
        correctAnswer = "shengbing",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "b", "i", "n", "g")
    ),
    Exercise(
        id = "u16_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "看病",
        pinyinPrompt = "kànbìng",
        audioText = "看病",
        targetWord = "看病",
        correctAnswer = "kanbing",
        keyboardKeys = listOf("k", "a", "n", "b", "i", "n", "g")
    ),
    Exercise(
        id = "u16_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "天气 变化大 注意 保暖 别 生病",
        pinyinPrompt = "Tiānqì biànhuàdà zhùyì bǎonuǎn bié shēngbìng",
        audioText = "天气变化大注意保暖别生病。",
        options = listOf(
            ExerciseOption(id = "u16_s1_p2_q6_o1", text = "Cuaca berubah drastis, jaga kehangatan agar tidak sakit.", isCorrect = true),
            ExerciseOption(id = "u16_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Cuaca berubah drastis, jaga kehangatan agar tidak sakit."
    ),
    Exercise(
        id = "u16_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "发烧 了就 赶紧去 医院 看病 吧",
        pinyinPrompt = "Fāshāo lejiù gǎnjǐnqù yīyuàn kànbìng ba",
        audioText = "发烧了就赶紧去医院看病吧。",
        options = listOf(
            ExerciseOption(id = "u16_s1_p2_q7_o1", text = "Kalau demam segeralah pergi berobat ke rumah sakit.", isCorrect = true),
            ExerciseOption(id = "u16_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kalau demam segeralah pergi berobat ke rumah sakit."
    ),
    Exercise(
        id = "u16_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Cuaca berubah drastis, jaga kehangatan agar tidak sakit.\" (arti 生病 = ________)",
        hanziPrompt = "天气 变化大 注意 保暖 别 生病",
        pinyinPrompt = "Tiānqì biànhuàdà zhùyì bǎonuǎn bié shēngbìng",
        audioText = "天气变化大注意保暖别生病。",
        options = listOf(
            ExerciseOption(id = "u16_s1_p2_q8_o1", text = "sakit", isCorrect = true),
            ExerciseOption(id = "u16_s1_p2_q8_o2", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q8_o3", text = "rumah sakit", isCorrect = false),
            ExerciseOption(id = "u16_s1_p2_q8_o4", text = "penyakit", isCorrect = false)
        ),
        correctAnswer = "sakit"
    ),
    Exercise(
        id = "u16_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Cuaca berubah drastis, jaga kehangatan agar tidak sakit.",
        audioText = "天气变化大注意保暖别生病。",
        wordChips = listOf(
            WordChip(id = "u16_s1_p2_q9_c1", hanzi = "天气", pinyin = "Tiānqì"),
            WordChip(id = "u16_s1_p2_q9_c2", hanzi = "变化大", pinyin = "biànhuàdà"),
            WordChip(id = "u16_s1_p2_q9_c3", hanzi = "注意", pinyin = "zhùyì"),
            WordChip(id = "u16_s1_p2_q9_c4", hanzi = "保暖", pinyin = "bǎonuǎn"),
            WordChip(id = "u16_s1_p2_q9_c5", hanzi = "别", pinyin = "bié"),
            WordChip(id = "u16_s1_p2_q9_c6", hanzi = "生病", pinyin = "shēngbìng")
        ),
        correctOrder = listOf("天气", "变化大", "注意", "保暖", "别", "生病"),
        correctAnswer = "天气变化大注意保暖别生病"
    ),
    Exercise(
        id = "u16_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kalau demam segeralah pergi berobat ke rumah sakit.",
        audioText = "发烧了就赶紧去医院看病吧。",
        wordChips = listOf(
            WordChip(id = "u16_s1_p2_q10_c1", hanzi = "发烧", pinyin = "Fāshāo"),
            WordChip(id = "u16_s1_p2_q10_c2", hanzi = "了就", pinyin = "lejiù"),
            WordChip(id = "u16_s1_p2_q10_c3", hanzi = "赶紧去", pinyin = "gǎnjǐnqù"),
            WordChip(id = "u16_s1_p2_q10_c4", hanzi = "医院", pinyin = "yīyuàn"),
            WordChip(id = "u16_s1_p2_q10_c5", hanzi = "看病", pinyin = "kànbìng"),
            WordChip(id = "u16_s1_p2_q10_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("发烧", "了就", "赶紧去", "医院", "看病", "吧"),
        correctAnswer = "发烧了就赶紧去医院看病吧"
    )
)
