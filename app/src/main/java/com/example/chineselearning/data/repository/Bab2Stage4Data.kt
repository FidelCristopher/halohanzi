package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 4: Bos & Ini
 * Kosakata: 老板 (lǎobǎn), 这 (zhè)
 */

val bab2Stage4Part1Exercises = listOf(
    Exercise(
        id = "u2_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "老板",
        pinyinPrompt = "lǎobǎn",
        audioText = "老板",
        options = listOf(
            ExerciseOption(id = "u2_s4_p1_q1_o1", text = "bos / pemilik usaha", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u2_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bos / pemilik usaha"
    ),
    Exercise(
        id = "u2_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这",
        pinyinPrompt = "zhè",
        audioText = "这",
        options = listOf(
            ExerciseOption(id = "u2_s4_p1_q2_o1", text = "ini", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u2_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ini"
    ),
    Exercise(
        id = "u2_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s4_p1_mp1", left = "老板", leftPinyin = "lǎobǎn", right = "bos / pemilik usaha"),
            MatchPair(id = "u2_s4_p1_mp2", left = "这", leftPinyin = "zhè", right = "ini"),
            MatchPair(id = "u2_s4_p1_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s4_p1_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "老板",
        pinyinPrompt = "lǎobǎn",
        audioText = "老板",
        targetWord = "老板",
        correctAnswer = "laoban",
        keyboardKeys = listOf("l", "a", "o", "b", "a", "n")
    ),
    Exercise(
        id = "u2_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这",
        pinyinPrompt = "zhè",
        audioText = "这",
        targetWord = "这",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e")
    ),
    Exercise(
        id = "u2_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "老板 买单 谢谢 您",
        pinyinPrompt = "Lǎobǎn mǎidān xièxie nín",
        audioText = "老板买单谢谢您。",
        options = listOf(
            ExerciseOption(id = "u2_s4_p1_q6_o1", text = "Bos, minta bonnya, terima kasih.", isCorrect = true),
            ExerciseOption(id = "u2_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Bos, minta bonnya, terima kasih."
    ),
    Exercise(
        id = "u2_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 是 我 手机",
        pinyinPrompt = "Zhè shì wǒ shǒujī",
        audioText = "这是我手机。",
        options = listOf(
            ExerciseOption(id = "u2_s4_p1_q7_o1", text = "Ini adalah ponsel saya.", isCorrect = true),
            ExerciseOption(id = "u2_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ini adalah ponsel saya."
    ),
    Exercise(
        id = "u2_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Bos, minta bonnya, terima kasih.\" (arti 老板 = ________)",
        hanziPrompt = "老板 买单 谢谢 您",
        pinyinPrompt = "Lǎobǎn mǎidān xièxie nín",
        audioText = "老板买单谢谢您。",
        options = listOf(
            ExerciseOption(id = "u2_s4_p1_q8_o1", text = "bos", isCorrect = true),
            ExerciseOption(id = "u2_s4_p1_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s4_p1_q8_o4", text = "akhiran jamak", isCorrect = false)
        ),
        correctAnswer = "bos"
    ),
    Exercise(
        id = "u2_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Bos, minta bonnya, terima kasih.",
        audioText = "老板买单谢谢您。",
        wordChips = listOf(
            WordChip(id = "u2_s4_p1_q9_c1", hanzi = "老板", pinyin = "Lǎobǎn"),
            WordChip(id = "u2_s4_p1_q9_c2", hanzi = "买单", pinyin = "mǎidān"),
            WordChip(id = "u2_s4_p1_q9_c3", hanzi = "谢谢", pinyin = "xièxie"),
            WordChip(id = "u2_s4_p1_q9_c4", hanzi = "您", pinyin = "nín")
        ),
        correctOrder = listOf("老板", "买单", "谢谢", "您"),
        correctAnswer = "老板买单谢谢您"
    ),
    Exercise(
        id = "u2_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Ini adalah ponsel saya.",
        audioText = "这是我手机。",
        wordChips = listOf(
            WordChip(id = "u2_s4_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u2_s4_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s4_p1_q10_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u2_s4_p1_q10_c4", hanzi = "手机", pinyin = "shǒujī")
        ),
        correctOrder = listOf("这", "是", "我", "手机"),
        correctAnswer = "这是我手机"
    )
)

val bab2Stage4Part2Exercises = listOf(
    Exercise(
        id = "u2_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "老板",
        pinyinPrompt = "lǎobǎn",
        audioText = "老板",
        options = listOf(
            ExerciseOption(id = "u2_s4_p2_q1_o1", text = "bos / pemilik usaha", imageRes = R.drawable.art_food_noodles, isCorrect = true),
            ExerciseOption(id = "u2_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bos / pemilik usaha"
    ),
    Exercise(
        id = "u2_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "这",
        pinyinPrompt = "zhè",
        audioText = "这",
        options = listOf(
            ExerciseOption(id = "u2_s4_p2_q2_o1", text = "ini", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u2_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ini"
    ),
    Exercise(
        id = "u2_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u2_s4_p2_mp1", left = "老板", leftPinyin = "lǎobǎn", right = "bos / pemilik usaha"),
            MatchPair(id = "u2_s4_p2_mp2", left = "这", leftPinyin = "zhè", right = "ini"),
            MatchPair(id = "u2_s4_p2_mp3", left = "同学", leftPinyin = "tóngxué", right = "teman sekelas"),
            MatchPair(id = "u2_s4_p2_mp4", left = "朋友", leftPinyin = "péngyou", right = "teman")
        )
    ),
    Exercise(
        id = "u2_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "老板",
        pinyinPrompt = "lǎobǎn",
        audioText = "老板",
        targetWord = "老板",
        correctAnswer = "laoban",
        keyboardKeys = listOf("l", "a", "o", "b", "a", "n")
    ),
    Exercise(
        id = "u2_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "这",
        pinyinPrompt = "zhè",
        audioText = "这",
        targetWord = "这",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e")
    ),
    Exercise(
        id = "u2_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这位 是 我们 公司 的 老板",
        pinyinPrompt = "Zhèwèi shì wǒmen gōngsī de lǎobǎn",
        audioText = "这位是我们公司的老板。",
        options = listOf(
            ExerciseOption(id = "u2_s4_p2_q6_o1", text = "Beliau ini adalah bos perusahaan kami.", isCorrect = true),
            ExerciseOption(id = "u2_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Beliau ini adalah bos perusahaan kami."
    ),
    Exercise(
        id = "u2_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "老板 这碗 面条儿 味道 真 好",
        pinyinPrompt = "Lǎobǎn zhèwǎn miàntiáor wèidào zhēn hǎo",
        audioText = "老板这碗面条儿味道真好。",
        options = listOf(
            ExerciseOption(id = "u2_s4_p2_q7_o1", text = "Bos, semangkuk mi ini rasanya enak sekali.", isCorrect = true),
            ExerciseOption(id = "u2_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Bos, semangkuk mi ini rasanya enak sekali."
    ),
    Exercise(
        id = "u2_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Beliau ini adalah bos perusahaan kami.\" (arti 老板 = ________)",
        hanziPrompt = "这位 是 我们 公司 的 老板",
        pinyinPrompt = "Zhèwèi shì wǒmen gōngsī de lǎobǎn",
        audioText = "这位是我们公司的老板。",
        options = listOf(
            ExerciseOption(id = "u2_s4_p2_q8_o1", text = "bos", isCorrect = true),
            ExerciseOption(id = "u2_s4_p2_q8_o2", text = "teman sekelas", isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q8_o3", text = "teman", isCorrect = false),
            ExerciseOption(id = "u2_s4_p2_q8_o4", text = "akhiran jamak", isCorrect = false)
        ),
        correctAnswer = "bos"
    ),
    Exercise(
        id = "u2_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Beliau ini adalah bos perusahaan kami.",
        audioText = "这位是我们公司的老板。",
        wordChips = listOf(
            WordChip(id = "u2_s4_p2_q9_c1", hanzi = "这位", pinyin = "Zhèwèi"),
            WordChip(id = "u2_s4_p2_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u2_s4_p2_q9_c3", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u2_s4_p2_q9_c4", hanzi = "公司", pinyin = "gōngsī"),
            WordChip(id = "u2_s4_p2_q9_c5", hanzi = "的", pinyin = "de"),
            WordChip(id = "u2_s4_p2_q9_c6", hanzi = "老板", pinyin = "lǎobǎn")
        ),
        correctOrder = listOf("这位", "是", "我们", "公司", "的", "老板"),
        correctAnswer = "这位是我们公司的老板"
    ),
    Exercise(
        id = "u2_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Bos, semangkuk mi ini rasanya enak sekali.",
        audioText = "老板这碗面条儿味道真好。",
        wordChips = listOf(
            WordChip(id = "u2_s4_p2_q10_c1", hanzi = "老板", pinyin = "Lǎobǎn"),
            WordChip(id = "u2_s4_p2_q10_c2", hanzi = "这碗", pinyin = "zhèwǎn"),
            WordChip(id = "u2_s4_p2_q10_c3", hanzi = "面条儿", pinyin = "miàntiáor"),
            WordChip(id = "u2_s4_p2_q10_c4", hanzi = "味道", pinyin = "wèidào"),
            WordChip(id = "u2_s4_p2_q10_c5", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u2_s4_p2_q10_c6", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("老板", "这碗", "面条儿", "味道", "真", "好"),
        correctAnswer = "老板这碗面条儿味道真好"
    )
)
