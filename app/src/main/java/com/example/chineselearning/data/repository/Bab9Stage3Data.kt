package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 3: Depan & Di Depan
 * Kosakata: 前 (qián), 前面 (qiánmiàn)
 */

val bab9Stage3Part1Exercises = listOf(
    Exercise(
        id = "u9_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "前",
        pinyinPrompt = "qián",
        audioText = "前",
        options = listOf(
            ExerciseOption(id = "u9_s3_p1_q1_o1", text = "depan / sebelum", imageRes = R.drawable.art_pos_front, isCorrect = true),
            ExerciseOption(id = "u9_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "depan / sebelum"
    ),
    Exercise(
        id = "u9_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "前面",
        pinyinPrompt = "qiánmiàn",
        audioText = "前面",
        options = listOf(
            ExerciseOption(id = "u9_s3_p1_q2_o1", text = "di depan", imageRes = R.drawable.art_pos_front, isCorrect = true),
            ExerciseOption(id = "u9_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di depan"
    ),
    Exercise(
        id = "u9_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s3_p1_mp1", left = "前", leftPinyin = "qián", right = "depan / sebelum"),
            MatchPair(id = "u9_s3_p1_mp2", left = "前面", leftPinyin = "qiánmiàn", right = "di depan"),
            MatchPair(id = "u9_s3_p1_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s3_p1_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "前",
        pinyinPrompt = "qián",
        audioText = "前",
        targetWord = "前",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n")
    ),
    Exercise(
        id = "u9_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "前面",
        pinyinPrompt = "qiánmiàn",
        audioText = "前面",
        targetWord = "前面",
        correctAnswer = "qianmian",
        keyboardKeys = listOf("q", "i", "a", "n", "m", "i", "a", "n")
    ),
    Exercise(
        id = "u9_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "前 边 是 公园",
        pinyinPrompt = "Qián biān shì gōngyuán",
        audioText = "前边是公园。",
        options = listOf(
            ExerciseOption(id = "u9_s3_p1_q6_o1", text = "Di depan adalah taman.", isCorrect = true),
            ExerciseOption(id = "u9_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di depan adalah taman."
    ),
    Exercise(
        id = "u9_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "前面 有 个 超市",
        pinyinPrompt = "Qiánmiàn yǒu gè chāoshì",
        audioText = "前面有个超市。",
        options = listOf(
            ExerciseOption(id = "u9_s3_p1_q7_o1", text = "Di depan ada sebuah supermarket.", isCorrect = true),
            ExerciseOption(id = "u9_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di depan ada sebuah supermarket."
    ),
    Exercise(
        id = "u9_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di depan adalah taman.\" (arti 前 = ________)",
        hanziPrompt = "前 边 是 公园",
        pinyinPrompt = "Qián biān shì gōngyuán",
        audioText = "前边是公园。",
        options = listOf(
            ExerciseOption(id = "u9_s3_p1_q8_o1", text = "depan", isCorrect = true),
            ExerciseOption(id = "u9_s3_p1_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s3_p1_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "depan"
    ),
    Exercise(
        id = "u9_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di depan adalah taman.",
        audioText = "前边是公园。",
        wordChips = listOf(
            WordChip(id = "u9_s3_p1_q9_c1", hanzi = "前", pinyin = "Qián"),
            WordChip(id = "u9_s3_p1_q9_c2", hanzi = "边", pinyin = "biān"),
            WordChip(id = "u9_s3_p1_q9_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u9_s3_p1_q9_c4", hanzi = "公园", pinyin = "gōngyuán")
        ),
        correctOrder = listOf("前", "边", "是", "公园"),
        correctAnswer = "前边是公园"
    ),
    Exercise(
        id = "u9_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di depan ada sebuah supermarket.",
        audioText = "前面有个超市。",
        wordChips = listOf(
            WordChip(id = "u9_s3_p1_q10_c1", hanzi = "前面", pinyin = "Qiánmiàn"),
            WordChip(id = "u9_s3_p1_q10_c2", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u9_s3_p1_q10_c3", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u9_s3_p1_q10_c4", hanzi = "超市", pinyin = "chāoshì")
        ),
        correctOrder = listOf("前面", "有", "个", "超市"),
        correctAnswer = "前面有个超市"
    )
)

val bab9Stage3Part2Exercises = listOf(
    Exercise(
        id = "u9_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "前",
        pinyinPrompt = "qián",
        audioText = "前",
        options = listOf(
            ExerciseOption(id = "u9_s3_p2_q1_o1", text = "depan / sebelum", imageRes = R.drawable.art_pos_front, isCorrect = true),
            ExerciseOption(id = "u9_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "depan / sebelum"
    ),
    Exercise(
        id = "u9_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "前面",
        pinyinPrompt = "qiánmiàn",
        audioText = "前面",
        options = listOf(
            ExerciseOption(id = "u9_s3_p2_q2_o1", text = "di depan", imageRes = R.drawable.art_pos_front, isCorrect = true),
            ExerciseOption(id = "u9_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di depan"
    ),
    Exercise(
        id = "u9_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s3_p2_mp1", left = "前", leftPinyin = "qián", right = "depan / sebelum"),
            MatchPair(id = "u9_s3_p2_mp2", left = "前面", leftPinyin = "qiánmiàn", right = "di depan"),
            MatchPair(id = "u9_s3_p2_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s3_p2_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "前",
        pinyinPrompt = "qián",
        audioText = "前",
        targetWord = "前",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n")
    ),
    Exercise(
        id = "u9_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "前面",
        pinyinPrompt = "qiánmiàn",
        audioText = "前面",
        targetWord = "前面",
        correctAnswer = "qianmian",
        keyboardKeys = listOf("q", "i", "a", "n", "m", "i", "a", "n")
    ),
    Exercise(
        id = "u9_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请往 前 走 两 百 米",
        pinyinPrompt = "Qǐngwǎng qián zǒu liǎng bǎi mǐ",
        audioText = "请往前走两百米。",
        options = listOf(
            ExerciseOption(id = "u9_s3_p2_q6_o1", text = "Silakan jalan lurus ke depan dua ratus meter.", isCorrect = true),
            ExerciseOption(id = "u9_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Silakan jalan lurus ke depan dua ratus meter."
    ),
    Exercise(
        id = "u9_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "学校 前面 那家 书店 很 大",
        pinyinPrompt = "Xuéxiào qiánmiàn nàjiā shūdiàn hěn dà",
        audioText = "学校前面那家书店很大。",
        options = listOf(
            ExerciseOption(id = "u9_s3_p2_q7_o1", text = "Toko buku di depan sekolah itu sangat besar.", isCorrect = true),
            ExerciseOption(id = "u9_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Toko buku di depan sekolah itu sangat besar."
    ),
    Exercise(
        id = "u9_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Silakan jalan lurus ke depan dua ratus meter.\" (arti 前 = ________)",
        hanziPrompt = "请往 前 走 两 百 米",
        pinyinPrompt = "Qǐngwǎng qián zǒu liǎng bǎi mǐ",
        audioText = "请往前走两百米。",
        options = listOf(
            ExerciseOption(id = "u9_s3_p2_q8_o1", text = "depan", isCorrect = true),
            ExerciseOption(id = "u9_s3_p2_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s3_p2_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "depan"
    ),
    Exercise(
        id = "u9_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Silakan jalan lurus ke depan dua ratus meter.",
        audioText = "请往前走两百米。",
        wordChips = listOf(
            WordChip(id = "u9_s3_p2_q9_c1", hanzi = "请往", pinyin = "Qǐngwǎng"),
            WordChip(id = "u9_s3_p2_q9_c2", hanzi = "前", pinyin = "qián"),
            WordChip(id = "u9_s3_p2_q9_c3", hanzi = "走", pinyin = "zǒu"),
            WordChip(id = "u9_s3_p2_q9_c4", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u9_s3_p2_q9_c5", hanzi = "百", pinyin = "bǎi"),
            WordChip(id = "u9_s3_p2_q9_c6", hanzi = "米", pinyin = "mǐ")
        ),
        correctOrder = listOf("请往", "前", "走", "两", "百", "米"),
        correctAnswer = "请往前走两百米"
    ),
    Exercise(
        id = "u9_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Toko buku di depan sekolah itu sangat besar.",
        audioText = "学校前面那家书店很大。",
        wordChips = listOf(
            WordChip(id = "u9_s3_p2_q10_c1", hanzi = "学校", pinyin = "Xuéxiào"),
            WordChip(id = "u9_s3_p2_q10_c2", hanzi = "前面", pinyin = "qiánmiàn"),
            WordChip(id = "u9_s3_p2_q10_c3", hanzi = "那家", pinyin = "nàjiā"),
            WordChip(id = "u9_s3_p2_q10_c4", hanzi = "书店", pinyin = "shūdiàn"),
            WordChip(id = "u9_s3_p2_q10_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u9_s3_p2_q10_c6", hanzi = "大", pinyin = "dà")
        ),
        correctOrder = listOf("学校", "前面", "那家", "书店", "很", "大"),
        correctAnswer = "学校前面那家书店很大"
    )
)
