package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 6: Rumah, Keluarga & Tinggal
 * Kosakata: 家 (jiā), 家人 (jiārén), 住 (zhù)
 */

val bab6Stage6Part1Exercises = listOf(
    Exercise(
        id = "u6_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "家",
        pinyinPrompt = "jiā",
        audioText = "家",
        options = listOf(
            ExerciseOption(id = "u6_s6_p1_q1_o1", text = "rumah / keluarga", imageRes = R.drawable.art_fam_home, isCorrect = true),
            ExerciseOption(id = "u6_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "rumah / keluarga"
    ),
    Exercise(
        id = "u6_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "家人",
        pinyinPrompt = "jiārén",
        audioText = "家人",
        options = listOf(
            ExerciseOption(id = "u6_s6_p1_q2_o1", text = "anggota keluarga", imageRes = R.drawable.art_fam_home, isCorrect = true),
            ExerciseOption(id = "u6_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anggota keluarga"
    ),
    Exercise(
        id = "u6_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s6_p1_mp1", left = "家", leftPinyin = "jiā", right = "rumah / keluarga"),
            MatchPair(id = "u6_s6_p1_mp2", left = "家人", leftPinyin = "jiārén", right = "anggota keluarga"),
            MatchPair(id = "u6_s6_p1_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s6_p1_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "家",
        pinyinPrompt = "jiā",
        audioText = "家",
        targetWord = "家",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a")
    ),
    Exercise(
        id = "u6_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "家人",
        pinyinPrompt = "jiārén",
        audioText = "家人",
        targetWord = "家人",
        correctAnswer = "jiaren",
        keyboardKeys = listOf("j", "i", "a", "r", "e", "n")
    ),
    Exercise(
        id = "u6_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下班 后 我 马上 回家",
        pinyinPrompt = "Xiàbān hòu wǒ mǎshàng huíjiā",
        audioText = "下班后我马上回家。",
        options = listOf(
            ExerciseOption(id = "u6_s6_p1_q6_o1", text = "Sepulang kerja saya langsung pulang ke rumah.", isCorrect = true),
            ExerciseOption(id = "u6_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sepulang kerja saya langsung pulang ke rumah."
    ),
    Exercise(
        id = "u6_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 住 在 哪儿",
        pinyinPrompt = "Nǐ zhù zài nǎr",
        audioText = "你住在哪儿。",
        options = listOf(
            ExerciseOption(id = "u6_s6_p1_q7_o1", text = "Kamu tinggal di mana?", isCorrect = true),
            ExerciseOption(id = "u6_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu tinggal di mana?"
    ),
    Exercise(
        id = "u6_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sepulang kerja saya langsung pulang ke rumah.\" (arti 家 = ________)",
        hanziPrompt = "下班 后 我 马上 回家",
        pinyinPrompt = "Xiàbān hòu wǒ mǎshàng huíjiā",
        audioText = "下班后我马上回家。",
        options = listOf(
            ExerciseOption(id = "u6_s6_p1_q8_o1", text = "rumah", isCorrect = true),
            ExerciseOption(id = "u6_s6_p1_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s6_p1_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "rumah"
    ),
    Exercise(
        id = "u6_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sepulang kerja saya langsung pulang ke rumah.",
        audioText = "下班后我马上回家。",
        wordChips = listOf(
            WordChip(id = "u6_s6_p1_q9_c1", hanzi = "下班", pinyin = "Xiàbān"),
            WordChip(id = "u6_s6_p1_q9_c2", hanzi = "后", pinyin = "hòu"),
            WordChip(id = "u6_s6_p1_q9_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u6_s6_p1_q9_c4", hanzi = "马上", pinyin = "mǎshàng"),
            WordChip(id = "u6_s6_p1_q9_c5", hanzi = "回家", pinyin = "huíjiā")
        ),
        correctOrder = listOf("下班", "后", "我", "马上", "回家"),
        correctAnswer = "下班后我马上回家"
    ),
    Exercise(
        id = "u6_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kamu tinggal di mana?",
        audioText = "你住在哪儿。",
        wordChips = listOf(
            WordChip(id = "u6_s6_p1_q10_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u6_s6_p1_q10_c2", hanzi = "住", pinyin = "zhù"),
            WordChip(id = "u6_s6_p1_q10_c3", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u6_s6_p1_q10_c4", hanzi = "哪儿", pinyin = "nǎr")
        ),
        correctOrder = listOf("你", "住", "在", "哪儿"),
        correctAnswer = "你住在哪儿"
    )
)

val bab6Stage6Part2Exercises = listOf(
    Exercise(
        id = "u6_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "家人",
        pinyinPrompt = "jiārén",
        audioText = "家人",
        options = listOf(
            ExerciseOption(id = "u6_s6_p2_q1_o1", text = "anggota keluarga", imageRes = R.drawable.art_fam_home, isCorrect = true),
            ExerciseOption(id = "u6_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anggota keluarga"
    ),
    Exercise(
        id = "u6_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "住",
        pinyinPrompt = "zhù",
        audioText = "住",
        options = listOf(
            ExerciseOption(id = "u6_s6_p2_q2_o1", text = "tinggal", imageRes = R.drawable.art_fam_home, isCorrect = true),
            ExerciseOption(id = "u6_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tinggal"
    ),
    Exercise(
        id = "u6_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s6_p2_mp1", left = "家人", leftPinyin = "jiārén", right = "anggota keluarga"),
            MatchPair(id = "u6_s6_p2_mp2", left = "住", leftPinyin = "zhù", right = "tinggal"),
            MatchPair(id = "u6_s6_p2_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s6_p2_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "家人",
        pinyinPrompt = "jiārén",
        audioText = "家人",
        targetWord = "家人",
        correctAnswer = "jiaren",
        keyboardKeys = listOf("j", "i", "a", "r", "e", "n")
    ),
    Exercise(
        id = "u6_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "住",
        pinyinPrompt = "zhù",
        audioText = "住",
        targetWord = "住",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u")
    ),
    Exercise(
        id = "u6_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末我 喜欢 和 家人 一起 吃饭",
        pinyinPrompt = "Zhōumòwǒ xǐhuan hé jiārén yìqǐ chīfàn",
        audioText = "周末我喜欢和家人一起吃饭。",
        options = listOf(
            ExerciseOption(id = "u6_s6_p2_q6_o1", text = "Akhir pekan saya suka makan bersama keluarga.", isCorrect = true),
            ExerciseOption(id = "u6_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan saya suka makan bersama keluarga."
    ),
    Exercise(
        id = "u6_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 住在离 学校 很近 的 地方",
        pinyinPrompt = "Wǒmen zhùzàilí xuéxiào hěnjìn de dìfang",
        audioText = "我们住在离学校很近的地方。",
        options = listOf(
            ExerciseOption(id = "u6_s6_p2_q7_o1", text = "Kami tinggal di tempat yang sangat dekat dengan sekolah.", isCorrect = true),
            ExerciseOption(id = "u6_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kami tinggal di tempat yang sangat dekat dengan sekolah."
    ),
    Exercise(
        id = "u6_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Akhir pekan saya suka makan bersama keluarga.\" (arti 家人 = ________)",
        hanziPrompt = "周末我 喜欢 和 家人 一起 吃饭",
        pinyinPrompt = "Zhōumòwǒ xǐhuan hé jiārén yìqǐ chīfàn",
        audioText = "周末我喜欢和家人一起吃饭。",
        options = listOf(
            ExerciseOption(id = "u6_s6_p2_q8_o1", text = "anggota keluarga", isCorrect = true),
            ExerciseOption(id = "u6_s6_p2_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s6_p2_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "anggota keluarga"
    ),
    Exercise(
        id = "u6_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Akhir pekan saya suka makan bersama keluarga.",
        audioText = "周末我喜欢和家人一起吃饭。",
        wordChips = listOf(
            WordChip(id = "u6_s6_p2_q9_c1", hanzi = "周末我", pinyin = "Zhōumòwǒ"),
            WordChip(id = "u6_s6_p2_q9_c2", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u6_s6_p2_q9_c3", hanzi = "和", pinyin = "hé"),
            WordChip(id = "u6_s6_p2_q9_c4", hanzi = "家人", pinyin = "jiārén"),
            WordChip(id = "u6_s6_p2_q9_c5", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u6_s6_p2_q9_c6", hanzi = "吃饭", pinyin = "chīfàn")
        ),
        correctOrder = listOf("周末我", "喜欢", "和", "家人", "一起", "吃饭"),
        correctAnswer = "周末我喜欢和家人一起吃饭"
    ),
    Exercise(
        id = "u6_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kami tinggal di tempat yang sangat dekat dengan sekolah.",
        audioText = "我们住在离学校很近的地方。",
        wordChips = listOf(
            WordChip(id = "u6_s6_p2_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u6_s6_p2_q10_c2", hanzi = "住在离", pinyin = "zhùzàilí"),
            WordChip(id = "u6_s6_p2_q10_c3", hanzi = "学校", pinyin = "xuéxiào"),
            WordChip(id = "u6_s6_p2_q10_c4", hanzi = "很近", pinyin = "hěnjìn"),
            WordChip(id = "u6_s6_p2_q10_c5", hanzi = "的", pinyin = "de"),
            WordChip(id = "u6_s6_p2_q10_c6", hanzi = "地方", pinyin = "dìfang")
        ),
        correctOrder = listOf("我们", "住在离", "学校", "很近", "的", "地方"),
        correctAnswer = "我们住在离学校很近的地方"
    )
)
