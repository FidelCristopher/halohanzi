package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 7: Satuan Mata Uang
 * Kosakata: 块 (kuài), 元 (yuán)
 */

val bab3Stage7Part1Exercises = listOf(
    Exercise(
        id = "u3_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "块",
        pinyinPrompt = "kuài",
        audioText = "块",
        options = listOf(
            ExerciseOption(id = "u3_s7_p1_q1_o1", text = "yuan (lisan)", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u3_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yuan (lisan)"
    ),
    Exercise(
        id = "u3_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "元",
        pinyinPrompt = "yuán",
        audioText = "元",
        options = listOf(
            ExerciseOption(id = "u3_s7_p1_q2_o1", text = "yuan (resmi)", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u3_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yuan (resmi)"
    ),
    Exercise(
        id = "u3_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s7_p1_mp1", left = "块", leftPinyin = "kuài", right = "yuan (lisan)"),
            MatchPair(id = "u3_s7_p1_mp2", left = "元", leftPinyin = "yuán", right = "yuan (resmi)"),
            MatchPair(id = "u3_s7_p1_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s7_p1_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "块",
        pinyinPrompt = "kuài",
        audioText = "块",
        targetWord = "块",
        correctAnswer = "kuai",
        keyboardKeys = listOf("k", "u", "a", "i")
    ),
    Exercise(
        id = "u3_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "元",
        pinyinPrompt = "yuán",
        audioText = "元",
        targetWord = "元",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n")
    ),
    Exercise(
        id = "u3_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 杯 茶 十 块",
        pinyinPrompt = "Zhè bēi chá shí kuài",
        audioText = "这杯茶十块。",
        options = listOf(
            ExerciseOption(id = "u3_s7_p1_q6_o1", text = "Secangkir teh ini sepuluh yuan.", isCorrect = true),
            ExerciseOption(id = "u3_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Secangkir teh ini sepuluh yuan."
    ),
    Exercise(
        id = "u3_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "门票 五十 元 一张",
        pinyinPrompt = "Ménpiào wǔshí yuán yìzhāng",
        audioText = "门票五十元一张。",
        options = listOf(
            ExerciseOption(id = "u3_s7_p1_q7_o1", text = "Tiket masuk lima puluh yuan per lembar.", isCorrect = true),
            ExerciseOption(id = "u3_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tiket masuk lima puluh yuan per lembar."
    ),
    Exercise(
        id = "u3_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Secangkir teh ini sepuluh yuan.\" (arti 块 = ________)",
        hanziPrompt = "这 杯 茶 十 块",
        pinyinPrompt = "Zhè bēi chá shí kuài",
        audioText = "这杯茶十块。",
        options = listOf(
            ExerciseOption(id = "u3_s7_p1_q8_o1", text = "yuan (lisan)", isCorrect = true),
            ExerciseOption(id = "u3_s7_p1_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s7_p1_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "yuan (lisan)"
    ),
    Exercise(
        id = "u3_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Secangkir teh ini sepuluh yuan.",
        audioText = "这杯茶十块。",
        wordChips = listOf(
            WordChip(id = "u3_s7_p1_q9_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u3_s7_p1_q9_c2", hanzi = "杯", pinyin = "bēi"),
            WordChip(id = "u3_s7_p1_q9_c3", hanzi = "茶", pinyin = "chá"),
            WordChip(id = "u3_s7_p1_q9_c4", hanzi = "十", pinyin = "shí"),
            WordChip(id = "u3_s7_p1_q9_c5", hanzi = "块", pinyin = "kuài")
        ),
        correctOrder = listOf("这", "杯", "茶", "十", "块"),
        correctAnswer = "这杯茶十块"
    ),
    Exercise(
        id = "u3_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tiket masuk lima puluh yuan per lembar.",
        audioText = "门票五十元一张。",
        wordChips = listOf(
            WordChip(id = "u3_s7_p1_q10_c1", hanzi = "门票", pinyin = "Ménpiào"),
            WordChip(id = "u3_s7_p1_q10_c2", hanzi = "五十", pinyin = "wǔshí"),
            WordChip(id = "u3_s7_p1_q10_c3", hanzi = "元", pinyin = "yuán"),
            WordChip(id = "u3_s7_p1_q10_c4", hanzi = "一张", pinyin = "yìzhāng")
        ),
        correctOrder = listOf("门票", "五十", "元", "一张"),
        correctAnswer = "门票五十元一张"
    )
)

val bab3Stage7Part2Exercises = listOf(
    Exercise(
        id = "u3_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "块",
        pinyinPrompt = "kuài",
        audioText = "块",
        options = listOf(
            ExerciseOption(id = "u3_s7_p2_q1_o1", text = "yuan (lisan)", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u3_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yuan (lisan)"
    ),
    Exercise(
        id = "u3_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "元",
        pinyinPrompt = "yuán",
        audioText = "元",
        options = listOf(
            ExerciseOption(id = "u3_s7_p2_q2_o1", text = "yuan (resmi)", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u3_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yuan (resmi)"
    ),
    Exercise(
        id = "u3_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s7_p2_mp1", left = "块", leftPinyin = "kuài", right = "yuan (lisan)"),
            MatchPair(id = "u3_s7_p2_mp2", left = "元", leftPinyin = "yuán", right = "yuan (resmi)"),
            MatchPair(id = "u3_s7_p2_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s7_p2_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "块",
        pinyinPrompt = "kuài",
        audioText = "块",
        targetWord = "块",
        correctAnswer = "kuai",
        keyboardKeys = listOf("k", "u", "a", "i")
    ),
    Exercise(
        id = "u3_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "元",
        pinyinPrompt = "yuán",
        audioText = "元",
        targetWord = "元",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n")
    ),
    Exercise(
        id = "u3_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这碗 牛肉面 一共 二十 块 钱",
        pinyinPrompt = "Zhèwǎn niúròumiàn yígòng èrshí kuài qián",
        audioText = "这碗牛肉面一共二十块钱。",
        options = listOf(
            ExerciseOption(id = "u3_s7_p2_q6_o1", text = "Semangkuk mi daging sapi ini total dua puluh yuan.", isCorrect = true),
            ExerciseOption(id = "u3_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Semangkuk mi daging sapi ini total dua puluh yuan."
    ),
    Exercise(
        id = "u3_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 扫码 支付 三十五 元 谢谢",
        pinyinPrompt = "Qǐng sǎomǎ zhīfù sānshíwǔ yuán xièxie",
        audioText = "请扫码支付三十五元谢谢。",
        options = listOf(
            ExerciseOption(id = "u3_s7_p2_q7_o1", text = "Silakan pindai kode untuk membayar tiga puluh lima yuan, terima kasih.", isCorrect = true),
            ExerciseOption(id = "u3_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Silakan pindai kode untuk membayar tiga puluh lima yuan, terima kasih."
    ),
    Exercise(
        id = "u3_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Semangkuk mi daging sapi ini total dua puluh yuan.\" (arti 块 = ________)",
        hanziPrompt = "这碗 牛肉面 一共 二十 块 钱",
        pinyinPrompt = "Zhèwǎn niúròumiàn yígòng èrshí kuài qián",
        audioText = "这碗牛肉面一共二十块钱。",
        options = listOf(
            ExerciseOption(id = "u3_s7_p2_q8_o1", text = "yuan (lisan)", isCorrect = true),
            ExerciseOption(id = "u3_s7_p2_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s7_p2_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "yuan (lisan)"
    ),
    Exercise(
        id = "u3_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Semangkuk mi daging sapi ini total dua puluh yuan.",
        audioText = "这碗牛肉面一共二十块钱。",
        wordChips = listOf(
            WordChip(id = "u3_s7_p2_q9_c1", hanzi = "这碗", pinyin = "Zhèwǎn"),
            WordChip(id = "u3_s7_p2_q9_c2", hanzi = "牛肉面", pinyin = "niúròumiàn"),
            WordChip(id = "u3_s7_p2_q9_c3", hanzi = "一共", pinyin = "yígòng"),
            WordChip(id = "u3_s7_p2_q9_c4", hanzi = "二十", pinyin = "èrshí"),
            WordChip(id = "u3_s7_p2_q9_c5", hanzi = "块", pinyin = "kuài"),
            WordChip(id = "u3_s7_p2_q9_c6", hanzi = "钱", pinyin = "qián")
        ),
        correctOrder = listOf("这碗", "牛肉面", "一共", "二十", "块", "钱"),
        correctAnswer = "这碗牛肉面一共二十块钱"
    ),
    Exercise(
        id = "u3_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Silakan pindai kode untuk membayar tiga puluh lima yuan, terima kasih.",
        audioText = "请扫码支付三十五元谢谢。",
        wordChips = listOf(
            WordChip(id = "u3_s7_p2_q10_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u3_s7_p2_q10_c2", hanzi = "扫码", pinyin = "sǎomǎ"),
            WordChip(id = "u3_s7_p2_q10_c3", hanzi = "支付", pinyin = "zhīfù"),
            WordChip(id = "u3_s7_p2_q10_c4", hanzi = "三十五", pinyin = "sānshíwǔ"),
            WordChip(id = "u3_s7_p2_q10_c5", hanzi = "元", pinyin = "yuán"),
            WordChip(id = "u3_s7_p2_q10_c6", hanzi = "谢谢", pinyin = "xièxie")
        ),
        correctOrder = listOf("请", "扫码", "支付", "三十五", "元", "谢谢"),
        correctAnswer = "请扫码支付三十五元谢谢"
    )
)
