package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 2: Toko & Supermarket
 * Kosakata: 商店 (shāngdiàn), 超市 (chāoshì)
 */

val bab8Stage2Part1Exercises = listOf(
    Exercise(
        id = "u8_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "商店",
        pinyinPrompt = "shāngdiàn",
        audioText = "商店",
        options = listOf(
            ExerciseOption(id = "u8_s2_p1_q1_o1", text = "toko", imageRes = R.drawable.art_shop_mall, isCorrect = true),
            ExerciseOption(id = "u8_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "toko"
    ),
    Exercise(
        id = "u8_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "超市",
        pinyinPrompt = "chāoshì",
        audioText = "超市",
        options = listOf(
            ExerciseOption(id = "u8_s2_p1_q2_o1", text = "supermarket", imageRes = R.drawable.art_shop_mall, isCorrect = true),
            ExerciseOption(id = "u8_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "supermarket"
    ),
    Exercise(
        id = "u8_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s2_p1_mp1", left = "商店", leftPinyin = "shāngdiàn", right = "toko"),
            MatchPair(id = "u8_s2_p1_mp2", left = "超市", leftPinyin = "chāoshì", right = "supermarket"),
            MatchPair(id = "u8_s2_p1_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s2_p1_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "商店",
        pinyinPrompt = "shāngdiàn",
        audioText = "商店",
        targetWord = "商店",
        correctAnswer = "shangdian",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "d", "i", "a", "n")
    ),
    Exercise(
        id = "u8_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "超市",
        pinyinPrompt = "chāoshì",
        audioText = "超市",
        targetWord = "超市",
        correctAnswer = "chaoshi",
        keyboardKeys = listOf("c", "h", "a", "o", "s", "h", "i")
    ),
    Exercise(
        id = "u8_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "前面 有 家 商店",
        pinyinPrompt = "Qiánmiàn yǒu jiā shāngdiàn",
        audioText = "前面有家商店。",
        options = listOf(
            ExerciseOption(id = "u8_s2_p1_q6_o1", text = "Di depan ada sebuah toko.", isCorrect = true),
            ExerciseOption(id = "u8_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di depan ada sebuah toko."
    ),
    Exercise(
        id = "u8_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下班 后 我 去 超市",
        pinyinPrompt = "Xiàbān hòu wǒ qù chāoshì",
        audioText = "下班后我去超市。",
        options = listOf(
            ExerciseOption(id = "u8_s2_p1_q7_o1", text = "Sepulang kerja saya pergi ke supermarket.", isCorrect = true),
            ExerciseOption(id = "u8_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sepulang kerja saya pergi ke supermarket."
    ),
    Exercise(
        id = "u8_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di depan ada sebuah toko.\" (arti 商店 = ________)",
        hanziPrompt = "前面 有 家 商店",
        pinyinPrompt = "Qiánmiàn yǒu jiā shāngdiàn",
        audioText = "前面有家商店。",
        options = listOf(
            ExerciseOption(id = "u8_s2_p1_q8_o1", text = "toko", isCorrect = true),
            ExerciseOption(id = "u8_s2_p1_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s2_p1_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "toko"
    ),
    Exercise(
        id = "u8_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di depan ada sebuah toko.",
        audioText = "前面有家商店。",
        wordChips = listOf(
            WordChip(id = "u8_s2_p1_q9_c1", hanzi = "前面", pinyin = "Qiánmiàn"),
            WordChip(id = "u8_s2_p1_q9_c2", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u8_s2_p1_q9_c3", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u8_s2_p1_q9_c4", hanzi = "商店", pinyin = "shāngdiàn")
        ),
        correctOrder = listOf("前面", "有", "家", "商店"),
        correctAnswer = "前面有家商店"
    ),
    Exercise(
        id = "u8_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sepulang kerja saya pergi ke supermarket.",
        audioText = "下班后我去超市。",
        wordChips = listOf(
            WordChip(id = "u8_s2_p1_q10_c1", hanzi = "下班", pinyin = "Xiàbān"),
            WordChip(id = "u8_s2_p1_q10_c2", hanzi = "后", pinyin = "hòu"),
            WordChip(id = "u8_s2_p1_q10_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u8_s2_p1_q10_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u8_s2_p1_q10_c5", hanzi = "超市", pinyin = "chāoshì")
        ),
        correctOrder = listOf("下班", "后", "我", "去", "超市"),
        correctAnswer = "下班后我去超市"
    )
)

val bab8Stage2Part2Exercises = listOf(
    Exercise(
        id = "u8_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "商店",
        pinyinPrompt = "shāngdiàn",
        audioText = "商店",
        options = listOf(
            ExerciseOption(id = "u8_s2_p2_q1_o1", text = "toko", imageRes = R.drawable.art_shop_mall, isCorrect = true),
            ExerciseOption(id = "u8_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "toko"
    ),
    Exercise(
        id = "u8_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "超市",
        pinyinPrompt = "chāoshì",
        audioText = "超市",
        options = listOf(
            ExerciseOption(id = "u8_s2_p2_q2_o1", text = "supermarket", imageRes = R.drawable.art_shop_mall, isCorrect = true),
            ExerciseOption(id = "u8_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "supermarket"
    ),
    Exercise(
        id = "u8_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u8_s2_p2_mp1", left = "商店", leftPinyin = "shāngdiàn", right = "toko"),
            MatchPair(id = "u8_s2_p2_mp2", left = "超市", leftPinyin = "chāoshì", right = "supermarket"),
            MatchPair(id = "u8_s2_p2_mp3", left = "买", leftPinyin = "mǎi", right = "membeli"),
            MatchPair(id = "u8_s2_p2_mp4", left = "卖", leftPinyin = "mài", right = "menjual")
        )
    ),
    Exercise(
        id = "u8_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "商店",
        pinyinPrompt = "shāngdiàn",
        audioText = "商店",
        targetWord = "商店",
        correctAnswer = "shangdian",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "d", "i", "a", "n")
    ),
    Exercise(
        id = "u8_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "超市",
        pinyinPrompt = "chāoshì",
        audioText = "超市",
        targetWord = "超市",
        correctAnswer = "chaoshi",
        keyboardKeys = listOf("c", "h", "a", "o", "s", "h", "i")
    ),
    Exercise(
        id = "u8_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我家 楼下 有一 家 大 超市",
        pinyinPrompt = "Wǒjiā lóuxià yǒuyì jiā dà chāoshì",
        audioText = "我家楼下有一家大超市。",
        options = listOf(
            ExerciseOption(id = "u8_s2_p2_q6_o1", text = "Di lantai bawah gedung rumah saya ada supermarket besar.", isCorrect = true),
            ExerciseOption(id = "u8_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di lantai bawah gedung rumah saya ada supermarket besar."
    ),
    Exercise(
        id = "u8_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这家 商店 每天 晚上 九点 关门",
        pinyinPrompt = "Zhèjiā shāngdiàn měitiān wǎnshang jiǔdiǎn guānmén",
        audioText = "这家商店每天晚上九点关门。",
        options = listOf(
            ExerciseOption(id = "u8_s2_p2_q7_o1", text = "Toko ini setiap malam tutup pukul sembilan.", isCorrect = true),
            ExerciseOption(id = "u8_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Toko ini setiap malam tutup pukul sembilan."
    ),
    Exercise(
        id = "u8_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di lantai bawah gedung rumah saya ada supermarket besar.\" (arti 商店 = ________)",
        hanziPrompt = "我家 楼下 有一 家 大 超市",
        pinyinPrompt = "Wǒjiā lóuxià yǒuyì jiā dà chāoshì",
        audioText = "我家楼下有一家大超市。",
        options = listOf(
            ExerciseOption(id = "u8_s2_p2_q8_o1", text = "toko", isCorrect = true),
            ExerciseOption(id = "u8_s2_p2_q8_o2", text = "membeli", isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q8_o3", text = "menjual", isCorrect = false),
            ExerciseOption(id = "u8_s2_p2_q8_o4", text = "barang", isCorrect = false)
        ),
        correctAnswer = "toko"
    ),
    Exercise(
        id = "u8_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di lantai bawah gedung rumah saya ada supermarket besar.",
        audioText = "我家楼下有一家大超市。",
        wordChips = listOf(
            WordChip(id = "u8_s2_p2_q9_c1", hanzi = "我家", pinyin = "Wǒjiā"),
            WordChip(id = "u8_s2_p2_q9_c2", hanzi = "楼下", pinyin = "lóuxià"),
            WordChip(id = "u8_s2_p2_q9_c3", hanzi = "有一", pinyin = "yǒuyì"),
            WordChip(id = "u8_s2_p2_q9_c4", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u8_s2_p2_q9_c5", hanzi = "大", pinyin = "dà"),
            WordChip(id = "u8_s2_p2_q9_c6", hanzi = "超市", pinyin = "chāoshì")
        ),
        correctOrder = listOf("我家", "楼下", "有一", "家", "大", "超市"),
        correctAnswer = "我家楼下有一家大超市"
    ),
    Exercise(
        id = "u8_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Toko ini setiap malam tutup pukul sembilan.",
        audioText = "这家商店每天晚上九点关门。",
        wordChips = listOf(
            WordChip(id = "u8_s2_p2_q10_c1", hanzi = "这家", pinyin = "Zhèjiā"),
            WordChip(id = "u8_s2_p2_q10_c2", hanzi = "商店", pinyin = "shāngdiàn"),
            WordChip(id = "u8_s2_p2_q10_c3", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u8_s2_p2_q10_c4", hanzi = "晚上", pinyin = "wǎnshang"),
            WordChip(id = "u8_s2_p2_q10_c5", hanzi = "九点", pinyin = "jiǔdiǎn"),
            WordChip(id = "u8_s2_p2_q10_c6", hanzi = "关门", pinyin = "guānmén")
        ),
        correctOrder = listOf("这家", "商店", "每天", "晚上", "九点", "关门"),
        correctAnswer = "这家商店每天晚上九点关门"
    )
)
