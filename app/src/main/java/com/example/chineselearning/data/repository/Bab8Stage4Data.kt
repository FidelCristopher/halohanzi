package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 4: Total, Mahal & Murah
 * Kosakata: 一共 (yígòng), 贵 (guì), 便宜 (piányi)
 */

val bab8Stage4Part1Exercises = listOf(
    Exercise(
        id = "u8_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一共",
        pinyinPrompt = "yígòng",
        audioText = "一共",
        options = listOf(
            ExerciseOption(id = "u8_s4_p1_q1_o1", text = "total / semuanya", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "total / semuanya"
    ),
    Exercise(
        id = "u8_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "贵",
        pinyinPrompt = "guì",
        audioText = "贵",
        options = listOf(
            ExerciseOption(id = "u8_s4_p1_q2_o1", text = "mahal", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mahal"
    ),
    Exercise(
        id = "u8_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s4_p1_mp1", left = "一共", leftPinyin = "yígòng", right = "total / semuanya"),
            MatchPair(id = "u8_s4_p1_mp2", left = "贵", leftPinyin = "guì", right = "mahal"),
            MatchPair(id = "u8_s4_p1_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s4_p1_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一共",
        pinyinPrompt = "yígòng",
        audioText = "一共",
        targetWord = "一共",
        correctAnswer = "yigong",
        keyboardKeys = listOf("y", "i", "g", "o", "n", "g")
    ),
    Exercise(
        id = "u8_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "贵",
        pinyinPrompt = "guì",
        audioText = "贵",
        targetWord = "贵",
        correctAnswer = "gui",
        keyboardKeys = listOf("g", "u", "i")
    ),
    Exercise(
        id = "u8_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "一共 多少 钱 呀",
        pinyinPrompt = "Yígòng duōshao qián ya",
        audioText = "一共多少钱呀。",
        options = listOf(
            ExerciseOption(id = "u8_s4_p1_q6_o1", text = "Semuanya total berapa ya?", isCorrect = true),
            ExerciseOption(id = "u8_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Semuanya total berapa ya?"
    ),
    Exercise(
        id = "u8_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 件 衣服 不 贵",
        pinyinPrompt = "Zhè jiàn yīfu bú guì",
        audioText = "这件衣服不贵。",
        options = listOf(
            ExerciseOption(id = "u8_s4_p1_q7_o1", text = "Baju ini tidak mahal.", isCorrect = true),
            ExerciseOption(id = "u8_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Baju ini tidak mahal."
    ),
    Exercise(
        id = "u8_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Semuanya total berapa ya?\" (arti 一共 = ________)",
        hanziPrompt = "一共 多少 钱 呀",
        pinyinPrompt = "Yígòng duōshao qián ya",
        audioText = "一共多少钱呀。",
        options = listOf(
            ExerciseOption(id = "u8_s4_p1_q8_o1", text = "total", isCorrect = true),
            ExerciseOption(id = "u8_s4_p1_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s4_p1_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "total"
    ),
    Exercise(
        id = "u8_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Semuanya total berapa ya?",
        audioText = "一共多少钱呀。",
        wordChips = listOf(
            WordChip(id = "u8_s4_p1_q9_c1", hanzi = "一共", pinyin = "Yígòng"),
            WordChip(id = "u8_s4_p1_q9_c2", hanzi = "多少", pinyin = "duōshao"),
            WordChip(id = "u8_s4_p1_q9_c3", hanzi = "钱", pinyin = "qián"),
            WordChip(id = "u8_s4_p1_q9_c4", hanzi = "呀", pinyin = "ya")
        ),
        correctOrder = listOf("一共", "多少", "钱", "呀"),
        correctAnswer = "一共多少钱呀"
    ),
    Exercise(
        id = "u8_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Baju ini tidak mahal.",
        audioText = "这件衣服不贵。",
        wordChips = listOf(
            WordChip(id = "u8_s4_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u8_s4_p1_q10_c2", hanzi = "件", pinyin = "jiàn"),
            WordChip(id = "u8_s4_p1_q10_c3", hanzi = "衣服", pinyin = "yīfu"),
            WordChip(id = "u8_s4_p1_q10_c4", hanzi = "不", pinyin = "bú"),
            WordChip(id = "u8_s4_p1_q10_c5", hanzi = "贵", pinyin = "guì")
        ),
        correctOrder = listOf("这", "件", "衣服", "不", "贵"),
        correctAnswer = "这件衣服不贵"
    )
)

val bab8Stage4Part2Exercises = listOf(
    Exercise(
        id = "u8_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "贵",
        pinyinPrompt = "guì",
        audioText = "贵",
        options = listOf(
            ExerciseOption(id = "u8_s4_p2_q1_o1", text = "mahal", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mahal"
    ),
    Exercise(
        id = "u8_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "便宜",
        pinyinPrompt = "piányi",
        audioText = "便宜",
        options = listOf(
            ExerciseOption(id = "u8_s4_p2_q2_o1", text = "murah", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "murah"
    ),
    Exercise(
        id = "u8_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s4_p2_mp1", left = "贵", leftPinyin = "guì", right = "mahal"),
            MatchPair(id = "u8_s4_p2_mp2", left = "便宜", leftPinyin = "piányi", right = "murah"),
            MatchPair(id = "u8_s4_p2_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s4_p2_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "贵",
        pinyinPrompt = "guì",
        audioText = "贵",
        targetWord = "贵",
        correctAnswer = "gui",
        keyboardKeys = listOf("g", "u", "i")
    ),
    Exercise(
        id = "u8_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "便宜",
        pinyinPrompt = "piányi",
        audioText = "便宜",
        targetWord = "便宜",
        correctAnswer = "pianyi",
        keyboardKeys = listOf("p", "i", "a", "n", "y", "i")
    ),
    Exercise(
        id = "u8_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这些 水果 一共 三十八 块 钱",
        pinyinPrompt = "Zhèxiē shuǐguǒ yígòng sānshíbā kuài qián",
        audioText = "这些水果一共三十八块钱。",
        options = listOf(
            ExerciseOption(id = "u8_s4_p2_q6_o1", text = "Buah-buahan ini total tiga puluh delapan yuan.", isCorrect = true),
            ExerciseOption(id = "u8_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Buah-buahan ini total tiga puluh delapan yuan."
    ),
    Exercise(
        id = "u8_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "网上 买书 比 书店 便宜 一点",
        pinyinPrompt = "Wǎngshàng mǎishū bǐ shūdiàn piányi yìdiǎn",
        audioText = "网上买书比书店便宜一点。",
        options = listOf(
            ExerciseOption(id = "u8_s4_p2_q7_o1", text = "Beli buku online sedikit lebih murah daripada di toko buku.", isCorrect = true),
            ExerciseOption(id = "u8_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Beli buku online sedikit lebih murah daripada di toko buku."
    ),
    Exercise(
        id = "u8_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Buah-buahan ini total tiga puluh delapan yuan.\" (arti 贵 = ________)",
        hanziPrompt = "这些 水果 一共 三十八 块 钱",
        pinyinPrompt = "Zhèxiē shuǐguǒ yígòng sānshíbā kuài qián",
        audioText = "这些水果一共三十八块钱。",
        options = listOf(
            ExerciseOption(id = "u8_s4_p2_q8_o1", text = "mahal", isCorrect = true),
            ExerciseOption(id = "u8_s4_p2_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s4_p2_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "mahal"
    ),
    Exercise(
        id = "u8_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Buah-buahan ini total tiga puluh delapan yuan.",
        audioText = "这些水果一共三十八块钱。",
        wordChips = listOf(
            WordChip(id = "u8_s4_p2_q9_c1", hanzi = "这些", pinyin = "Zhèxiē"),
            WordChip(id = "u8_s4_p2_q9_c2", hanzi = "水果", pinyin = "shuǐguǒ"),
            WordChip(id = "u8_s4_p2_q9_c3", hanzi = "一共", pinyin = "yígòng"),
            WordChip(id = "u8_s4_p2_q9_c4", hanzi = "三十八", pinyin = "sānshíbā"),
            WordChip(id = "u8_s4_p2_q9_c5", hanzi = "块", pinyin = "kuài"),
            WordChip(id = "u8_s4_p2_q9_c6", hanzi = "钱", pinyin = "qián")
        ),
        correctOrder = listOf("这些", "水果", "一共", "三十八", "块", "钱"),
        correctAnswer = "这些水果一共三十八块钱"
    ),
    Exercise(
        id = "u8_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Beli buku online sedikit lebih murah daripada di toko buku.",
        audioText = "网上买书比书店便宜一点。",
        wordChips = listOf(
            WordChip(id = "u8_s4_p2_q10_c1", hanzi = "网上", pinyin = "Wǎngshàng"),
            WordChip(id = "u8_s4_p2_q10_c2", hanzi = "买书", pinyin = "mǎishū"),
            WordChip(id = "u8_s4_p2_q10_c3", hanzi = "比", pinyin = "bǐ"),
            WordChip(id = "u8_s4_p2_q10_c4", hanzi = "书店", pinyin = "shūdiàn"),
            WordChip(id = "u8_s4_p2_q10_c5", hanzi = "便宜", pinyin = "piányi"),
            WordChip(id = "u8_s4_p2_q10_c6", hanzi = "一点", pinyin = "yìdiǎn")
        ),
        correctOrder = listOf("网上", "买书", "比", "书店", "便宜", "一点"),
        correctAnswer = "网上买书比书店便宜一点"
    )
)
