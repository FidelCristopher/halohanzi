package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 5: Buku, Jilid & Toko Buku
 * Kosakata: 书 (shū), 本 (běn), 书店 (shūdiàn)
 */

val bab11Stage5Part1Exercises = listOf(
    Exercise(
        id = "u11_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "书",
        pinyinPrompt = "shū",
        audioText = "书",
        options = listOf(
            ExerciseOption(id = "u11_s5_p1_q1_o1", text = "buku", imageRes = R.drawable.art_edu_book_chinese, isCorrect = true),
            ExerciseOption(id = "u11_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "buku"
    ),
    Exercise(
        id = "u11_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "本",
        pinyinPrompt = "běn",
        audioText = "本",
        options = listOf(
            ExerciseOption(id = "u11_s5_p1_q2_o1", text = "jilid / buah (buku)", imageRes = R.drawable.art_edu_book_chinese, isCorrect = true),
            ExerciseOption(id = "u11_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "jilid / buah (buku)"
    ),
    Exercise(
        id = "u11_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s5_p1_mp1", left = "书", leftPinyin = "shū", right = "buku"),
            MatchPair(id = "u11_s5_p1_mp2", left = "本", leftPinyin = "běn", right = "jilid / buah (buku)"),
            MatchPair(id = "u11_s5_p1_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s5_p1_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "书",
        pinyinPrompt = "shū",
        audioText = "书",
        targetWord = "书",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u")
    ),
    Exercise(
        id = "u11_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "本",
        pinyinPrompt = "běn",
        audioText = "本",
        targetWord = "本",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n")
    ),
    Exercise(
        id = "u11_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 本 书 很 好看",
        pinyinPrompt = "Zhè běn shū hěn hǎokàn",
        audioText = "这本书很好看。",
        options = listOf(
            ExerciseOption(id = "u11_s5_p1_q6_o1", text = "Buku ini sangat menarik.", isCorrect = true),
            ExerciseOption(id = "u11_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Buku ini sangat menarik."
    ),
    Exercise(
        id = "u11_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末 我 去 书店",
        pinyinPrompt = "Zhōumò wǒ qù shūdiàn",
        audioText = "周末我去书店。",
        options = listOf(
            ExerciseOption(id = "u11_s5_p1_q7_o1", text = "Akhir pekan saya pergi ke toko buku.", isCorrect = true),
            ExerciseOption(id = "u11_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan saya pergi ke toko buku."
    ),
    Exercise(
        id = "u11_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Buku ini sangat menarik.\" (arti 书 = ________)",
        hanziPrompt = "这 本 书 很 好看",
        pinyinPrompt = "Zhè běn shū hěn hǎokàn",
        audioText = "这本书很好看。",
        options = listOf(
            ExerciseOption(id = "u11_s5_p1_q8_o1", text = "buku", isCorrect = true),
            ExerciseOption(id = "u11_s5_p1_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s5_p1_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "buku"
    ),
    Exercise(
        id = "u11_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Buku ini sangat menarik.",
        audioText = "这本书很好看。",
        wordChips = listOf(
            WordChip(id = "u11_s5_p1_q9_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u11_s5_p1_q9_c2", hanzi = "本", pinyin = "běn"),
            WordChip(id = "u11_s5_p1_q9_c3", hanzi = "书", pinyin = "shū"),
            WordChip(id = "u11_s5_p1_q9_c4", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u11_s5_p1_q9_c5", hanzi = "好看", pinyin = "hǎokàn")
        ),
        correctOrder = listOf("这", "本", "书", "很", "好看"),
        correctAnswer = "这本书很好看"
    ),
    Exercise(
        id = "u11_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Akhir pekan saya pergi ke toko buku.",
        audioText = "周末我去书店。",
        wordChips = listOf(
            WordChip(id = "u11_s5_p1_q10_c1", hanzi = "周末", pinyin = "Zhōumò"),
            WordChip(id = "u11_s5_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u11_s5_p1_q10_c3", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u11_s5_p1_q10_c4", hanzi = "书店", pinyin = "shūdiàn")
        ),
        correctOrder = listOf("周末", "我", "去", "书店"),
        correctAnswer = "周末我去书店"
    )
)

val bab11Stage5Part2Exercises = listOf(
    Exercise(
        id = "u11_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "本",
        pinyinPrompt = "běn",
        audioText = "本",
        options = listOf(
            ExerciseOption(id = "u11_s5_p2_q1_o1", text = "jilid / buah (buku)", imageRes = R.drawable.art_edu_book_chinese, isCorrect = true),
            ExerciseOption(id = "u11_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "jilid / buah (buku)"
    ),
    Exercise(
        id = "u11_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "书店",
        pinyinPrompt = "shūdiàn",
        audioText = "书店",
        options = listOf(
            ExerciseOption(id = "u11_s5_p2_q2_o1", text = "toko buku", imageRes = R.drawable.art_edu_book_chinese, isCorrect = true),
            ExerciseOption(id = "u11_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "toko buku"
    ),
    Exercise(
        id = "u11_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s5_p2_mp1", left = "本", leftPinyin = "běn", right = "jilid / buah (buku)"),
            MatchPair(id = "u11_s5_p2_mp2", left = "书店", leftPinyin = "shūdiàn", right = "toko buku"),
            MatchPair(id = "u11_s5_p2_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s5_p2_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "本",
        pinyinPrompt = "běn",
        audioText = "本",
        targetWord = "本",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n")
    ),
    Exercise(
        id = "u11_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "书店",
        pinyinPrompt = "shūdiàn",
        audioText = "书店",
        targetWord = "书店",
        correctAnswer = "shudian",
        keyboardKeys = listOf("s", "h", "u", "d", "i", "a", "n")
    ),
    Exercise(
        id = "u11_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我在 书店 买了 两本 中文 书",
        pinyinPrompt = "Wǒzài shūdiàn mǎile liǎngběn Zhōngwén shū",
        audioText = "我在书店买了两本中文书。",
        options = listOf(
            ExerciseOption(id = "u11_s5_p2_q6_o1", text = "Saya membeli dua buku Mandarin di toko buku.", isCorrect = true),
            ExerciseOption(id = "u11_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya membeli dua buku Mandarin di toko buku."
    ),
    Exercise(
        id = "u11_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "睡前 看 一会儿 书 很 放松",
        pinyinPrompt = "Shuìqián kàn yíhuìr shū hěn fàngsōng",
        audioText = "睡前看一会儿书很放松。",
        options = listOf(
            ExerciseOption(id = "u11_s5_p2_q7_o1", text = "Membaca buku sebentar sebelum tidur sangat menenangkan.", isCorrect = true),
            ExerciseOption(id = "u11_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Membaca buku sebentar sebelum tidur sangat menenangkan."
    ),
    Exercise(
        id = "u11_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya membeli dua buku Mandarin di toko buku.\" (arti 本 = ________)",
        hanziPrompt = "我在 书店 买了 两本 中文 书",
        pinyinPrompt = "Wǒzài shūdiàn mǎile liǎngběn Zhōngwén shū",
        audioText = "我在书店买了两本中文书。",
        options = listOf(
            ExerciseOption(id = "u11_s5_p2_q8_o1", text = "jilid", isCorrect = true),
            ExerciseOption(id = "u11_s5_p2_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s5_p2_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "jilid"
    ),
    Exercise(
        id = "u11_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya membeli dua buku Mandarin di toko buku.",
        audioText = "我在书店买了两本中文书。",
        wordChips = listOf(
            WordChip(id = "u11_s5_p2_q9_c1", hanzi = "我在", pinyin = "Wǒzài"),
            WordChip(id = "u11_s5_p2_q9_c2", hanzi = "书店", pinyin = "shūdiàn"),
            WordChip(id = "u11_s5_p2_q9_c3", hanzi = "买了", pinyin = "mǎile"),
            WordChip(id = "u11_s5_p2_q9_c4", hanzi = "两本", pinyin = "liǎngběn"),
            WordChip(id = "u11_s5_p2_q9_c5", hanzi = "中文", pinyin = "Zhōngwén"),
            WordChip(id = "u11_s5_p2_q9_c6", hanzi = "书", pinyin = "shū")
        ),
        correctOrder = listOf("我在", "书店", "买了", "两本", "中文", "书"),
        correctAnswer = "我在书店买了两本中文书"
    ),
    Exercise(
        id = "u11_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Membaca buku sebentar sebelum tidur sangat menenangkan.",
        audioText = "睡前看一会儿书很放松。",
        wordChips = listOf(
            WordChip(id = "u11_s5_p2_q10_c1", hanzi = "睡前", pinyin = "Shuìqián"),
            WordChip(id = "u11_s5_p2_q10_c2", hanzi = "看", pinyin = "kàn"),
            WordChip(id = "u11_s5_p2_q10_c3", hanzi = "一会儿", pinyin = "yíhuìr"),
            WordChip(id = "u11_s5_p2_q10_c4", hanzi = "书", pinyin = "shū"),
            WordChip(id = "u11_s5_p2_q10_c5", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u11_s5_p2_q10_c6", hanzi = "放松", pinyin = "fàngsōng")
        ),
        correctOrder = listOf("睡前", "看", "一会儿", "书", "很", "放松"),
        correctAnswer = "睡前看一会儿书很放松"
    )
)
