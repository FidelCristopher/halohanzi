package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 3: Nasi, Mi & Roti
 * Kosakata: 米饭 (mǐfàn), 面条儿 (miàntiáor), 面包 (miànbāo)
 */

val bab7Stage3Part1Exercises = listOf(
    Exercise(
        id = "u7_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "米饭",
        pinyinPrompt = "mǐfàn",
        audioText = "米饭",
        options = listOf(
            ExerciseOption(id = "u7_s3_p1_q1_o1", text = "nasi", imageRes = R.drawable.art_food_rice, isCorrect = true),
            ExerciseOption(id = "u7_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "nasi"
    ),
    Exercise(
        id = "u7_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "面条儿",
        pinyinPrompt = "miàntiáor",
        audioText = "面条儿",
        options = listOf(
            ExerciseOption(id = "u7_s3_p1_q2_o1", text = "mi", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u7_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mi"
    ),
    Exercise(
        id = "u7_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s3_p1_mp1", left = "米饭", leftPinyin = "mǐfàn", right = "nasi"),
            MatchPair(id = "u7_s3_p1_mp2", left = "面条儿", leftPinyin = "miàntiáor", right = "mi"),
            MatchPair(id = "u7_s3_p1_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s3_p1_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "米饭",
        pinyinPrompt = "mǐfàn",
        audioText = "米饭",
        targetWord = "米饭",
        correctAnswer = "mifan",
        keyboardKeys = listOf("m", "i", "f", "a", "n")
    ),
    Exercise(
        id = "u7_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "面条儿",
        pinyinPrompt = "miàntiáor",
        audioText = "面条儿",
        targetWord = "面条儿",
        correctAnswer = "miantiaor",
        keyboardKeys = listOf("m", "i", "a", "n", "t", "i", "a", "o", "r")
    ),
    Exercise(
        id = "u7_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 爱 吃 米饭",
        pinyinPrompt = "Wǒ ài chī mǐfàn",
        audioText = "我爱吃米饭。",
        options = listOf(
            ExerciseOption(id = "u7_s3_p1_q6_o1", text = "Saya suka makan nasi.", isCorrect = true),
            ExerciseOption(id = "u7_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya suka makan nasi."
    ),
    Exercise(
        id = "u7_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "早饭 我 吃 面包",
        pinyinPrompt = "Zǎofàn wǒ chī miànbāo",
        audioText = "早饭我吃面包。",
        options = listOf(
            ExerciseOption(id = "u7_s3_p1_q7_o1", text = "Sarapan saya makan roti.", isCorrect = true),
            ExerciseOption(id = "u7_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sarapan saya makan roti."
    ),
    Exercise(
        id = "u7_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya suka makan nasi.\" (arti 米饭 = ________)",
        hanziPrompt = "我 爱 吃 米饭",
        pinyinPrompt = "Wǒ ài chī mǐfàn",
        audioText = "我爱吃米饭。",
        options = listOf(
            ExerciseOption(id = "u7_s3_p1_q8_o1", text = "nasi", isCorrect = true),
            ExerciseOption(id = "u7_s3_p1_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s3_p1_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "nasi"
    ),
    Exercise(
        id = "u7_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya suka makan nasi.",
        audioText = "我爱吃米饭。",
        wordChips = listOf(
            WordChip(id = "u7_s3_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u7_s3_p1_q9_c2", hanzi = "爱", pinyin = "ài"),
            WordChip(id = "u7_s3_p1_q9_c3", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u7_s3_p1_q9_c4", hanzi = "米饭", pinyin = "mǐfàn")
        ),
        correctOrder = listOf("我", "爱", "吃", "米饭"),
        correctAnswer = "我爱吃米饭"
    ),
    Exercise(
        id = "u7_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sarapan saya makan roti.",
        audioText = "早饭我吃面包。",
        wordChips = listOf(
            WordChip(id = "u7_s3_p1_q10_c1", hanzi = "早饭", pinyin = "Zǎofàn"),
            WordChip(id = "u7_s3_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u7_s3_p1_q10_c3", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u7_s3_p1_q10_c4", hanzi = "面包", pinyin = "miànbāo")
        ),
        correctOrder = listOf("早饭", "我", "吃", "面包"),
        correctAnswer = "早饭我吃面包"
    )
)

val bab7Stage3Part2Exercises = listOf(
    Exercise(
        id = "u7_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "面条儿",
        pinyinPrompt = "miàntiáor",
        audioText = "面条儿",
        options = listOf(
            ExerciseOption(id = "u7_s3_p2_q1_o1", text = "mi", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u7_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mi"
    ),
    Exercise(
        id = "u7_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "面包",
        pinyinPrompt = "miànbāo",
        audioText = "面包",
        options = listOf(
            ExerciseOption(id = "u7_s3_p2_q2_o1", text = "roti", imageRes = R.drawable.art_food_bread, isCorrect = true),
            ExerciseOption(id = "u7_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "roti"
    ),
    Exercise(
        id = "u7_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u7_s3_p2_mp1", left = "面条儿", leftPinyin = "miàntiáor", right = "mi"),
            MatchPair(id = "u7_s3_p2_mp2", left = "面包", leftPinyin = "miànbāo", right = "roti"),
            MatchPair(id = "u7_s3_p2_mp3", left = "吃", leftPinyin = "chī", right = "makan"),
            MatchPair(id = "u7_s3_p2_mp4", left = "喝", leftPinyin = "hē", right = "minum")
        )
    ),
    Exercise(
        id = "u7_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "面条儿",
        pinyinPrompt = "miàntiáor",
        audioText = "面条儿",
        targetWord = "面条儿",
        correctAnswer = "miantiaor",
        keyboardKeys = listOf("m", "i", "a", "n", "t", "i", "a", "o", "r")
    ),
    Exercise(
        id = "u7_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "面包",
        pinyinPrompt = "miànbāo",
        audioText = "面包",
        targetWord = "面包",
        correctAnswer = "mianbao",
        keyboardKeys = listOf("m", "i", "a", "n", "b", "a", "o")
    ),
    Exercise(
        id = "u7_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "老板 请给 我来 一 碗 面条儿",
        pinyinPrompt = "Lǎobǎn qǐnggěi wǒlái yì wǎn miàntiáor",
        audioText = "老板请给我来一碗面条儿。",
        options = listOf(
            ExerciseOption(id = "u7_s3_p2_q6_o1", text = "Bos, tolong beri saya semangkuk mi.", isCorrect = true),
            ExerciseOption(id = "u7_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Bos, tolong beri saya semangkuk mi."
    ),
    Exercise(
        id = "u7_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "刚烤 好的 面包 又香 又 软",
        pinyinPrompt = "Gāngkǎo hǎode miànbāo yòuxiāng yòu ruǎn",
        audioText = "刚烤好的面包又香又软。",
        options = listOf(
            ExerciseOption(id = "u7_s3_p2_q7_o1", text = "Roti yang baru dipanggang harum dan lembut.", isCorrect = true),
            ExerciseOption(id = "u7_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Roti yang baru dipanggang harum dan lembut."
    ),
    Exercise(
        id = "u7_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Bos, tolong beri saya semangkuk mi.\" (arti 面条儿 = ________)",
        hanziPrompt = "老板 请给 我来 一 碗 面条儿",
        pinyinPrompt = "Lǎobǎn qǐnggěi wǒlái yì wǎn miàntiáor",
        audioText = "老板请给我来一碗面条儿。",
        options = listOf(
            ExerciseOption(id = "u7_s3_p2_q8_o1", text = "mi", isCorrect = true),
            ExerciseOption(id = "u7_s3_p2_q8_o2", text = "makan", isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q8_o3", text = "minum", isCorrect = false),
            ExerciseOption(id = "u7_s3_p2_q8_o4", text = "air", isCorrect = false)
        ),
        correctAnswer = "mi"
    ),
    Exercise(
        id = "u7_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Bos, tolong beri saya semangkuk mi.",
        audioText = "老板请给我来一碗面条儿。",
        wordChips = listOf(
            WordChip(id = "u7_s3_p2_q9_c1", hanzi = "老板", pinyin = "Lǎobǎn"),
            WordChip(id = "u7_s3_p2_q9_c2", hanzi = "请给", pinyin = "qǐnggěi"),
            WordChip(id = "u7_s3_p2_q9_c3", hanzi = "我来", pinyin = "wǒlái"),
            WordChip(id = "u7_s3_p2_q9_c4", hanzi = "一", pinyin = "yì"),
            WordChip(id = "u7_s3_p2_q9_c5", hanzi = "碗", pinyin = "wǎn"),
            WordChip(id = "u7_s3_p2_q9_c6", hanzi = "面条儿", pinyin = "miàntiáor")
        ),
        correctOrder = listOf("老板", "请给", "我来", "一", "碗", "面条儿"),
        correctAnswer = "老板请给我来一碗面条儿"
    ),
    Exercise(
        id = "u7_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Roti yang baru dipanggang harum dan lembut.",
        audioText = "刚烤好的面包又香又软。",
        wordChips = listOf(
            WordChip(id = "u7_s3_p2_q10_c1", hanzi = "刚烤", pinyin = "Gāngkǎo"),
            WordChip(id = "u7_s3_p2_q10_c2", hanzi = "好的", pinyin = "hǎode"),
            WordChip(id = "u7_s3_p2_q10_c3", hanzi = "面包", pinyin = "miànbāo"),
            WordChip(id = "u7_s3_p2_q10_c4", hanzi = "又香", pinyin = "yòuxiāng"),
            WordChip(id = "u7_s3_p2_q10_c5", hanzi = "又", pinyin = "yòu"),
            WordChip(id = "u7_s3_p2_q10_c6", hanzi = "软", pinyin = "ruǎn")
        ),
        correctOrder = listOf("刚烤", "好的", "面包", "又香", "又", "软"),
        correctAnswer = "刚烤好的面包又香又软"
    )
)
