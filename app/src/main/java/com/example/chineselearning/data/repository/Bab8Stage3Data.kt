package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 3: Uang & Satuan Harga
 * Kosakata: 钱 (qián), 块 (kuài), 元 (yuán)
 */

val bab8Stage3Part1Exercises = listOf(
    Exercise(
        id = "u8_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "钱",
        pinyinPrompt = "qián",
        audioText = "钱",
        options = listOf(
            ExerciseOption(id = "u8_s3_p1_q1_o1", text = "uang", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "uang"
    ),
    Exercise(
        id = "u8_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "块",
        pinyinPrompt = "kuài",
        audioText = "块",
        options = listOf(
            ExerciseOption(id = "u8_s3_p1_q2_o1", text = "yuan (lisan)", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yuan (lisan)"
    ),
    Exercise(
        id = "u8_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s3_p1_mp1", left = "钱", leftPinyin = "qián", right = "uang"),
            MatchPair(id = "u8_s3_p1_mp2", left = "块", leftPinyin = "kuài", right = "yuan (lisan)"),
            MatchPair(id = "u8_s3_p1_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s3_p1_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "钱",
        pinyinPrompt = "qián",
        audioText = "钱",
        targetWord = "钱",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n")
    ),
    Exercise(
        id = "u8_s3_p1_q5",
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
        id = "u8_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 个 多少 钱",
        pinyinPrompt = "Zhè gè duōshao qián",
        audioText = "这个多少钱。",
        options = listOf(
            ExerciseOption(id = "u8_s3_p1_q6_o1", text = "Ini harganya berapa?", isCorrect = true),
            ExerciseOption(id = "u8_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ini harganya berapa?"
    ),
    Exercise(
        id = "u8_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "一 瓶 水 三 块",
        pinyinPrompt = "Yì píng shuǐ sān kuài",
        audioText = "一瓶水三块。",
        options = listOf(
            ExerciseOption(id = "u8_s3_p1_q7_o1", text = "Sebotol air tiga yuan.", isCorrect = true),
            ExerciseOption(id = "u8_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sebotol air tiga yuan."
    ),
    Exercise(
        id = "u8_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ini harganya berapa?\" (arti 钱 = ________)",
        hanziPrompt = "这 个 多少 钱",
        pinyinPrompt = "Zhè gè duōshao qián",
        audioText = "这个多少钱。",
        options = listOf(
            ExerciseOption(id = "u8_s3_p1_q8_o1", text = "uang", isCorrect = true),
            ExerciseOption(id = "u8_s3_p1_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s3_p1_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "uang"
    ),
    Exercise(
        id = "u8_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ini harganya berapa?",
        audioText = "这个多少钱。",
        wordChips = listOf(
            WordChip(id = "u8_s3_p1_q9_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u8_s3_p1_q9_c2", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u8_s3_p1_q9_c3", hanzi = "多少", pinyin = "duōshao"),
            WordChip(id = "u8_s3_p1_q9_c4", hanzi = "钱", pinyin = "qián")
        ),
        correctOrder = listOf("这", "个", "多少", "钱"),
        correctAnswer = "这个多少钱"
    ),
    Exercise(
        id = "u8_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sebotol air tiga yuan.",
        audioText = "一瓶水三块。",
        wordChips = listOf(
            WordChip(id = "u8_s3_p1_q10_c1", hanzi = "一", pinyin = "Yì"),
            WordChip(id = "u8_s3_p1_q10_c2", hanzi = "瓶", pinyin = "píng"),
            WordChip(id = "u8_s3_p1_q10_c3", hanzi = "水", pinyin = "shuǐ"),
            WordChip(id = "u8_s3_p1_q10_c4", hanzi = "三", pinyin = "sān"),
            WordChip(id = "u8_s3_p1_q10_c5", hanzi = "块", pinyin = "kuài")
        ),
        correctOrder = listOf("一", "瓶", "水", "三", "块"),
        correctAnswer = "一瓶水三块"
    )
)

val bab8Stage3Part2Exercises = listOf(
    Exercise(
        id = "u8_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "块",
        pinyinPrompt = "kuài",
        audioText = "块",
        options = listOf(
            ExerciseOption(id = "u8_s3_p2_q1_o1", text = "yuan (lisan)", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u8_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yuan (lisan)"
    ),
    Exercise(
        id = "u8_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "元",
        pinyinPrompt = "yuán",
        audioText = "元",
        options = listOf(
            ExerciseOption(id = "u8_s3_p2_q2_o1", text = "yuan (resmi)", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u8_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "yuan (resmi)"
    ),
    Exercise(
        id = "u8_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s3_p2_mp1", left = "块", leftPinyin = "kuài", right = "yuan (lisan)"),
            MatchPair(id = "u8_s3_p2_mp2", left = "元", leftPinyin = "yuán", right = "yuan (resmi)"),
            MatchPair(id = "u8_s3_p2_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s3_p2_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s3_p2_q4",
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
        id = "u8_s3_p2_q5",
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
        id = "u8_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我忘 带钱了 可以 手机 支付 吗",
        pinyinPrompt = "Wǒwàng dàiqiánle kěyǐ shǒujī zhīfù ma",
        audioText = "我忘带钱了可以手机支付吗。",
        options = listOf(
            ExerciseOption(id = "u8_s3_p2_q6_o1", text = "Saya lupa bawa uang tunai, boleh bayar pakai ponsel?", isCorrect = true),
            ExerciseOption(id = "u8_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya lupa bawa uang tunai, boleh bayar pakai ponsel?"
    ),
    Exercise(
        id = "u8_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 本 词典 标价 四十五 元",
        pinyinPrompt = "Zhè běn cídiǎn biāojià sìshíwǔ yuán",
        audioText = "这本词典标价四十五元。",
        options = listOf(
            ExerciseOption(id = "u8_s3_p2_q7_o1", text = "Kamus ini tertera harga empat puluh lima yuan.", isCorrect = true),
            ExerciseOption(id = "u8_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamus ini tertera harga empat puluh lima yuan."
    ),
    Exercise(
        id = "u8_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya lupa bawa uang tunai, boleh bayar pakai ponsel?\" (arti 块 = ________)",
        hanziPrompt = "我忘 带钱了 可以 手机 支付 吗",
        pinyinPrompt = "Wǒwàng dàiqiánle kěyǐ shǒujī zhīfù ma",
        audioText = "我忘带钱了可以手机支付吗。",
        options = listOf(
            ExerciseOption(id = "u8_s3_p2_q8_o1", text = "yuan (lisan)", isCorrect = true),
            ExerciseOption(id = "u8_s3_p2_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s3_p2_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "yuan (lisan)"
    ),
    Exercise(
        id = "u8_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya lupa bawa uang tunai, boleh bayar pakai ponsel?",
        audioText = "我忘带钱了可以手机支付吗。",
        wordChips = listOf(
            WordChip(id = "u8_s3_p2_q9_c1", hanzi = "我忘", pinyin = "Wǒwàng"),
            WordChip(id = "u8_s3_p2_q9_c2", hanzi = "带钱了", pinyin = "dàiqiánle"),
            WordChip(id = "u8_s3_p2_q9_c3", hanzi = "可以", pinyin = "kěyǐ"),
            WordChip(id = "u8_s3_p2_q9_c4", hanzi = "手机", pinyin = "shǒujī"),
            WordChip(id = "u8_s3_p2_q9_c5", hanzi = "支付", pinyin = "zhīfù"),
            WordChip(id = "u8_s3_p2_q9_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("我忘", "带钱了", "可以", "手机", "支付", "吗"),
        correctAnswer = "我忘带钱了可以手机支付吗"
    ),
    Exercise(
        id = "u8_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kamus ini tertera harga empat puluh lima yuan.",
        audioText = "这本词典标价四十五元。",
        wordChips = listOf(
            WordChip(id = "u8_s3_p2_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u8_s3_p2_q10_c2", hanzi = "本", pinyin = "běn"),
            WordChip(id = "u8_s3_p2_q10_c3", hanzi = "词典", pinyin = "cídiǎn"),
            WordChip(id = "u8_s3_p2_q10_c4", hanzi = "标价", pinyin = "biāojià"),
            WordChip(id = "u8_s3_p2_q10_c5", hanzi = "四十五", pinyin = "sìshíwǔ"),
            WordChip(id = "u8_s3_p2_q10_c6", hanzi = "元", pinyin = "yuán")
        ),
        correctOrder = listOf("这", "本", "词典", "标价", "四十五", "元"),
        correctAnswer = "这本词典标价四十五元"
    )
)
