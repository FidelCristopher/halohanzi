package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 6: Berapa (Kecil & Besar)
 * Kosakata: 几 (jǐ), 多少 (duōshao)
 */

val bab3Stage6Part1Exercises = listOf(
    Exercise(
        id = "u3_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "几",
        pinyinPrompt = "jǐ",
        audioText = "几",
        options = listOf(
            ExerciseOption(id = "u3_s6_p1_q1_o1", text = "berapa (jumlah kecil)", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u3_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berapa (jumlah kecil)"
    ),
    Exercise(
        id = "u3_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "多少",
        pinyinPrompt = "duōshao",
        audioText = "多少",
        options = listOf(
            ExerciseOption(id = "u3_s6_p1_q2_o1", text = "berapa banyak / berapa harga", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u3_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berapa banyak / berapa harga"
    ),
    Exercise(
        id = "u3_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s6_p1_mp1", left = "几", leftPinyin = "jǐ", right = "berapa (jumlah kecil)"),
            MatchPair(id = "u3_s6_p1_mp2", left = "多少", leftPinyin = "duōshao", right = "berapa banyak / berapa harga"),
            MatchPair(id = "u3_s6_p1_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s6_p1_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "几",
        pinyinPrompt = "jǐ",
        audioText = "几",
        targetWord = "几",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i")
    ),
    Exercise(
        id = "u3_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "多少",
        pinyinPrompt = "duōshao",
        audioText = "多少",
        targetWord = "多少",
        correctAnswer = "duoshao",
        keyboardKeys = listOf("d", "u", "o", "s", "h", "a", "o")
    ),
    Exercise(
        id = "u3_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 家 有 几 口人",
        pinyinPrompt = "Nǐ jiā yǒu jǐ kǒurén",
        audioText = "你家有几口人。",
        options = listOf(
            ExerciseOption(id = "u3_s6_p1_q6_o1", text = "Di keluargamu ada berapa orang?", isCorrect = true),
            ExerciseOption(id = "u3_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di keluargamu ada berapa orang?"
    ),
    Exercise(
        id = "u3_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 个 多少 钱",
        pinyinPrompt = "Zhè gè duōshao qián",
        audioText = "这个多少钱。",
        options = listOf(
            ExerciseOption(id = "u3_s6_p1_q7_o1", text = "Ini harganya berapa?", isCorrect = true),
            ExerciseOption(id = "u3_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ini harganya berapa?"
    ),
    Exercise(
        id = "u3_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di keluargamu ada berapa orang?\" (arti 几 = ________)",
        hanziPrompt = "你 家 有 几 口人",
        pinyinPrompt = "Nǐ jiā yǒu jǐ kǒurén",
        audioText = "你家有几口人。",
        options = listOf(
            ExerciseOption(id = "u3_s6_p1_q8_o1", text = "berapa (jumlah kecil)", isCorrect = true),
            ExerciseOption(id = "u3_s6_p1_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s6_p1_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "berapa (jumlah kecil)"
    ),
    Exercise(
        id = "u3_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di keluargamu ada berapa orang?",
        audioText = "你家有几口人。",
        wordChips = listOf(
            WordChip(id = "u3_s6_p1_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u3_s6_p1_q9_c2", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u3_s6_p1_q9_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u3_s6_p1_q9_c4", hanzi = "几", pinyin = "jǐ"),
            WordChip(id = "u3_s6_p1_q9_c5", hanzi = "口人", pinyin = "kǒurén")
        ),
        correctOrder = listOf("你", "家", "有", "几", "口人"),
        correctAnswer = "你家有几口人"
    ),
    Exercise(
        id = "u3_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Ini harganya berapa?",
        audioText = "这个多少钱。",
        wordChips = listOf(
            WordChip(id = "u3_s6_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u3_s6_p1_q10_c2", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u3_s6_p1_q10_c3", hanzi = "多少", pinyin = "duōshao"),
            WordChip(id = "u3_s6_p1_q10_c4", hanzi = "钱", pinyin = "qián")
        ),
        correctOrder = listOf("这", "个", "多少", "钱"),
        correctAnswer = "这个多少钱"
    )
)

val bab3Stage6Part2Exercises = listOf(
    Exercise(
        id = "u3_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "几",
        pinyinPrompt = "jǐ",
        audioText = "几",
        options = listOf(
            ExerciseOption(id = "u3_s6_p2_q1_o1", text = "berapa (jumlah kecil)", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u3_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berapa (jumlah kecil)"
    ),
    Exercise(
        id = "u3_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "多少",
        pinyinPrompt = "duōshao",
        audioText = "多少",
        options = listOf(
            ExerciseOption(id = "u3_s6_p2_q2_o1", text = "berapa banyak / berapa harga", imageRes = R.drawable.art_yuan_currency, isCorrect = true),
            ExerciseOption(id = "u3_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berapa banyak / berapa harga"
    ),
    Exercise(
        id = "u3_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s6_p2_mp1", left = "几", leftPinyin = "jǐ", right = "berapa (jumlah kecil)"),
            MatchPair(id = "u3_s6_p2_mp2", left = "多少", leftPinyin = "duōshao", right = "berapa banyak / berapa harga"),
            MatchPair(id = "u3_s6_p2_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s6_p2_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "几",
        pinyinPrompt = "jǐ",
        audioText = "几",
        targetWord = "几",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i")
    ),
    Exercise(
        id = "u3_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "多少",
        pinyinPrompt = "duōshao",
        audioText = "多少",
        targetWord = "多少",
        correctAnswer = "duoshao",
        keyboardKeys = listOf("d", "u", "o", "s", "h", "a", "o")
    ),
    Exercise(
        id = "u3_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 这 斤 苹果 多少 钱",
        pinyinPrompt = "Qǐngwèn zhè jīn píngguǒ duōshao qián",
        audioText = "请问这斤苹果多少钱。",
        options = listOf(
            ExerciseOption(id = "u3_s6_p2_q6_o1", text = "Permisi, satu kati apel ini harganya berapa?", isCorrect = true),
            ExerciseOption(id = "u3_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, satu kati apel ini harganya berapa?"
    ),
    Exercise(
        id = "u3_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你想 买 几 个 面包 吃",
        pinyinPrompt = "Nǐxiǎng mǎi jǐ gè miànbāo chī",
        audioText = "你想买几个面包吃。",
        options = listOf(
            ExerciseOption(id = "u3_s6_p2_q7_o1", text = "Kamu mau beli berapa buah roti untuk dimakan?", isCorrect = true),
            ExerciseOption(id = "u3_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamu mau beli berapa buah roti untuk dimakan?"
    ),
    Exercise(
        id = "u3_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Permisi, satu kati apel ini harganya berapa?\" (arti 几 = ________)",
        hanziPrompt = "请问 这 斤 苹果 多少 钱",
        pinyinPrompt = "Qǐngwèn zhè jīn píngguǒ duōshao qián",
        audioText = "请问这斤苹果多少钱。",
        options = listOf(
            ExerciseOption(id = "u3_s6_p2_q8_o1", text = "berapa (jumlah kecil)", isCorrect = true),
            ExerciseOption(id = "u3_s6_p2_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s6_p2_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "berapa (jumlah kecil)"
    ),
    Exercise(
        id = "u3_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Permisi, satu kati apel ini harganya berapa?",
        audioText = "请问这斤苹果多少钱。",
        wordChips = listOf(
            WordChip(id = "u3_s6_p2_q9_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u3_s6_p2_q9_c2", hanzi = "这", pinyin = "zhè"),
            WordChip(id = "u3_s6_p2_q9_c3", hanzi = "斤", pinyin = "jīn"),
            WordChip(id = "u3_s6_p2_q9_c4", hanzi = "苹果", pinyin = "píngguǒ"),
            WordChip(id = "u3_s6_p2_q9_c5", hanzi = "多少", pinyin = "duōshao"),
            WordChip(id = "u3_s6_p2_q9_c6", hanzi = "钱", pinyin = "qián")
        ),
        correctOrder = listOf("请问", "这", "斤", "苹果", "多少", "钱"),
        correctAnswer = "请问这斤苹果多少钱"
    ),
    Exercise(
        id = "u3_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kamu mau beli berapa buah roti untuk dimakan?",
        audioText = "你想买几个面包吃。",
        wordChips = listOf(
            WordChip(id = "u3_s6_p2_q10_c1", hanzi = "你想", pinyin = "Nǐxiǎng"),
            WordChip(id = "u3_s6_p2_q10_c2", hanzi = "买", pinyin = "mǎi"),
            WordChip(id = "u3_s6_p2_q10_c3", hanzi = "几", pinyin = "jǐ"),
            WordChip(id = "u3_s6_p2_q10_c4", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u3_s6_p2_q10_c5", hanzi = "面包", pinyin = "miànbāo"),
            WordChip(id = "u3_s6_p2_q10_c6", hanzi = "吃", pinyin = "chī")
        ),
        correctOrder = listOf("你想", "买", "几", "个", "面包", "吃"),
        correctAnswer = "你想买几个面包吃"
    )
)
