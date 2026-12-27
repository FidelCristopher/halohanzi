package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 6: Maaf & Tidak Apa-apa
 * Kosakata: 对不起 (duìbuqǐ), 没关系 (méi guānxi)
 */

val bab15Stage6Part1Exercises = listOf(
    Exercise(
        id = "u15_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "对不起",
        pinyinPrompt = "duìbuqǐ",
        audioText = "对不起",
        options = listOf(
            ExerciseOption(id = "u15_s6_p1_q1_o1", text = "maaf", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u15_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "maaf"
    ),
    Exercise(
        id = "u15_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "没关系",
        pinyinPrompt = "méi guānxi",
        audioText = "没关系",
        options = listOf(
            ExerciseOption(id = "u15_s6_p1_q2_o1", text = "tidak apa-apa", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u15_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidak apa-apa"
    ),
    Exercise(
        id = "u15_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s6_p1_mp1", left = "对不起", leftPinyin = "duìbuqǐ", right = "maaf"),
            MatchPair(id = "u15_s6_p1_mp2", left = "没关系", leftPinyin = "méi guānxi", right = "tidak apa-apa"),
            MatchPair(id = "u15_s6_p1_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s6_p1_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "对不起",
        pinyinPrompt = "duìbuqǐ",
        audioText = "对不起",
        targetWord = "对不起",
        correctAnswer = "duibuqi",
        keyboardKeys = listOf("d", "u", "i", "b", "u", "q", "i")
    ),
    Exercise(
        id = "u15_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "没关系",
        pinyinPrompt = "méi guānxi",
        audioText = "没关系",
        targetWord = "没关系",
        correctAnswer = "meiguanxi",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "x", "i")
    ),
    Exercise(
        id = "u15_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "对不起 我 来 晚 了",
        pinyinPrompt = "Duìbuqǐ wǒ lái wǎn le",
        audioText = "对不起我来晚了。",
        options = listOf(
            ExerciseOption(id = "u15_s6_p1_q6_o1", text = "Maaf saya datang terlambat.", isCorrect = true),
            ExerciseOption(id = "u15_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Maaf saya datang terlambat."
    ),
    Exercise(
        id = "u15_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "没关系 我 也 刚 到",
        pinyinPrompt = "Méiguānxi wǒ yě gāng dào",
        audioText = "没关系我也刚到。",
        options = listOf(
            ExerciseOption(id = "u15_s6_p1_q7_o1", text = "Tidak apa-apa, saya juga baru tiba.", isCorrect = true),
            ExerciseOption(id = "u15_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tidak apa-apa, saya juga baru tiba."
    ),
    Exercise(
        id = "u15_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Maaf saya datang terlambat.\" (arti 对不起 = ________)",
        hanziPrompt = "对不起 我 来 晚 了",
        pinyinPrompt = "Duìbuqǐ wǒ lái wǎn le",
        audioText = "对不起我来晚了。",
        options = listOf(
            ExerciseOption(id = "u15_s6_p1_q8_o1", text = "maaf", isCorrect = true),
            ExerciseOption(id = "u15_s6_p1_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s6_p1_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "maaf"
    ),
    Exercise(
        id = "u15_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Maaf saya datang terlambat.",
        audioText = "对不起我来晚了。",
        wordChips = listOf(
            WordChip(id = "u15_s6_p1_q9_c1", hanzi = "对不起", pinyin = "Duìbuqǐ"),
            WordChip(id = "u15_s6_p1_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u15_s6_p1_q9_c3", hanzi = "来", pinyin = "lái"),
            WordChip(id = "u15_s6_p1_q9_c4", hanzi = "晚", pinyin = "wǎn"),
            WordChip(id = "u15_s6_p1_q9_c5", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("对不起", "我", "来", "晚", "了"),
        correctAnswer = "对不起我来晚了"
    ),
    Exercise(
        id = "u15_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tidak apa-apa, saya juga baru tiba.",
        audioText = "没关系我也刚到。",
        wordChips = listOf(
            WordChip(id = "u15_s6_p1_q10_c1", hanzi = "没关系", pinyin = "Méiguānxi"),
            WordChip(id = "u15_s6_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u15_s6_p1_q10_c3", hanzi = "也", pinyin = "yě"),
            WordChip(id = "u15_s6_p1_q10_c4", hanzi = "刚", pinyin = "gāng"),
            WordChip(id = "u15_s6_p1_q10_c5", hanzi = "到", pinyin = "dào")
        ),
        correctOrder = listOf("没关系", "我", "也", "刚", "到"),
        correctAnswer = "没关系我也刚到"
    )
)

val bab15Stage6Part2Exercises = listOf(
    Exercise(
        id = "u15_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "对不起",
        pinyinPrompt = "duìbuqǐ",
        audioText = "对不起",
        options = listOf(
            ExerciseOption(id = "u15_s6_p2_q1_o1", text = "maaf", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u15_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "maaf"
    ),
    Exercise(
        id = "u15_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "没关系",
        pinyinPrompt = "méi guānxi",
        audioText = "没关系",
        options = listOf(
            ExerciseOption(id = "u15_s6_p2_q2_o1", text = "tidak apa-apa", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u15_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tidak apa-apa"
    ),
    Exercise(
        id = "u15_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s6_p2_mp1", left = "对不起", leftPinyin = "duìbuqǐ", right = "maaf"),
            MatchPair(id = "u15_s6_p2_mp2", left = "没关系", leftPinyin = "méi guānxi", right = "tidak apa-apa"),
            MatchPair(id = "u15_s6_p2_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s6_p2_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "对不起",
        pinyinPrompt = "duìbuqǐ",
        audioText = "对不起",
        targetWord = "对不起",
        correctAnswer = "duibuqi",
        keyboardKeys = listOf("d", "u", "i", "b", "u", "q", "i")
    ),
    Exercise(
        id = "u15_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "没关系",
        pinyinPrompt = "méi guānxi",
        audioText = "没关系",
        targetWord = "没关系",
        correctAnswer = "meiguanxi",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "x", "i")
    ),
    Exercise(
        id = "u15_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "对不起 刚才没 听清 请再 说 一遍",
        pinyinPrompt = "Duìbuqǐ gāngcáiméi tīngqīng qǐngzài shuō yíbiàn",
        audioText = "对不起刚才没听清请再说一遍。",
        options = listOf(
            ExerciseOption(id = "u15_s6_p2_q6_o1", text = "Maaf barusan kurang jelas, tolong ulangi sekali lagi.", isCorrect = true),
            ExerciseOption(id = "u15_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Maaf barusan kurang jelas, tolong ulangi sekali lagi."
    ),
    Exercise(
        id = "u15_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "没关系 小事 一件 别放 在 心上",
        pinyinPrompt = "Méiguānxi xiǎoshì yíjiàn biéfàng zài xīnshàng",
        audioText = "没关系小事一件别放在心上。",
        options = listOf(
            ExerciseOption(id = "u15_s6_p2_q7_o1", text = "Tidak apa-apa, hal kecil saja, jangan dipikirkan.", isCorrect = true),
            ExerciseOption(id = "u15_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tidak apa-apa, hal kecil saja, jangan dipikirkan."
    ),
    Exercise(
        id = "u15_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Maaf barusan kurang jelas, tolong ulangi sekali lagi.\" (arti 对不起 = ________)",
        hanziPrompt = "对不起 刚才没 听清 请再 说 一遍",
        pinyinPrompt = "Duìbuqǐ gāngcáiméi tīngqīng qǐngzài shuō yíbiàn",
        audioText = "对不起刚才没听清请再说一遍。",
        options = listOf(
            ExerciseOption(id = "u15_s6_p2_q8_o1", text = "maaf", isCorrect = true),
            ExerciseOption(id = "u15_s6_p2_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s6_p2_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "maaf"
    ),
    Exercise(
        id = "u15_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Maaf barusan kurang jelas, tolong ulangi sekali lagi.",
        audioText = "对不起刚才没听清请再说一遍。",
        wordChips = listOf(
            WordChip(id = "u15_s6_p2_q9_c1", hanzi = "对不起", pinyin = "Duìbuqǐ"),
            WordChip(id = "u15_s6_p2_q9_c2", hanzi = "刚才没", pinyin = "gāngcáiméi"),
            WordChip(id = "u15_s6_p2_q9_c3", hanzi = "听清", pinyin = "tīngqīng"),
            WordChip(id = "u15_s6_p2_q9_c4", hanzi = "请再", pinyin = "qǐngzài"),
            WordChip(id = "u15_s6_p2_q9_c5", hanzi = "说", pinyin = "shuō"),
            WordChip(id = "u15_s6_p2_q9_c6", hanzi = "一遍", pinyin = "yíbiàn")
        ),
        correctOrder = listOf("对不起", "刚才没", "听清", "请再", "说", "一遍"),
        correctAnswer = "对不起刚才没听清请再说一遍"
    ),
    Exercise(
        id = "u15_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tidak apa-apa, hal kecil saja, jangan dipikirkan.",
        audioText = "没关系小事一件别放在心上。",
        wordChips = listOf(
            WordChip(id = "u15_s6_p2_q10_c1", hanzi = "没关系", pinyin = "Méiguānxi"),
            WordChip(id = "u15_s6_p2_q10_c2", hanzi = "小事", pinyin = "xiǎoshì"),
            WordChip(id = "u15_s6_p2_q10_c3", hanzi = "一件", pinyin = "yíjiàn"),
            WordChip(id = "u15_s6_p2_q10_c4", hanzi = "别放", pinyin = "biéfàng"),
            WordChip(id = "u15_s6_p2_q10_c5", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u15_s6_p2_q10_c6", hanzi = "心上", pinyin = "xīnshàng")
        ),
        correctOrder = listOf("没关系", "小事", "一件", "别放", "在", "心上"),
        correctAnswer = "没关系小事一件别放在心上"
    )
)
