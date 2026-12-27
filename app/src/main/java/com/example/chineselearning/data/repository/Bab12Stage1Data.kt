package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 1: Bekerja & Perusahaan
 * Kosakata: 工作 (gōngzuò), 公司 (gōngsī)
 */

val bab12Stage1Part1Exercises = listOf(
    Exercise(
        id = "u12_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "工作",
        pinyinPrompt = "gōngzuò",
        audioText = "工作",
        options = listOf(
            ExerciseOption(id = "u12_s1_p1_q1_o1", text = "bekerja / pekerjaan", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u12_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bekerja / pekerjaan"
    ),
    Exercise(
        id = "u12_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "公司",
        pinyinPrompt = "gōngsī",
        audioText = "公司",
        options = listOf(
            ExerciseOption(id = "u12_s1_p1_q2_o1", text = "perusahaan / kantor", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u12_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "perusahaan / kantor"
    ),
    Exercise(
        id = "u12_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s1_p1_mp1", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s1_p1_mp2", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor"),
            MatchPair(id = "u12_s1_p1_mp3", left = "上班", leftPinyin = "shàngbān", right = "berangkat kerja"),
            MatchPair(id = "u12_s1_p1_mp4", left = "下班", leftPinyin = "xiàbān", right = "pulang kerja")
        )
    ),
    Exercise(
        id = "u12_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "工作",
        pinyinPrompt = "gōngzuò",
        audioText = "工作",
        targetWord = "工作",
        correctAnswer = "gongzuo",
        keyboardKeys = listOf("g", "o", "n", "g", "z", "u", "o")
    ),
    Exercise(
        id = "u12_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "公司",
        pinyinPrompt = "gōngsī",
        audioText = "公司",
        targetWord = "公司",
        correctAnswer = "gongsi",
        keyboardKeys = listOf("g", "o", "n", "g", "s", "i")
    ),
    Exercise(
        id = "u12_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 很 喜欢 这份 工作",
        pinyinPrompt = "Wǒ hěn xǐhuan zhèfèn gōngzuò",
        audioText = "我很喜欢这份工作。",
        options = listOf(
            ExerciseOption(id = "u12_s1_p1_q6_o1", text = "Saya sangat menyukai pekerjaan ini.", isCorrect = true),
            ExerciseOption(id = "u12_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sangat menyukai pekerjaan ini."
    ),
    Exercise(
        id = "u12_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 公司 在 市中心",
        pinyinPrompt = "Wǒmen gōngsī zài shìzhōngxīn",
        audioText = "我们公司在市中心。",
        options = listOf(
            ExerciseOption(id = "u12_s1_p1_q7_o1", text = "Perusahaan kami ada di pusat kota.", isCorrect = true),
            ExerciseOption(id = "u12_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Perusahaan kami ada di pusat kota."
    ),
    Exercise(
        id = "u12_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya sangat menyukai pekerjaan ini.\" (arti 工作 = ________)",
        hanziPrompt = "我 很 喜欢 这份 工作",
        pinyinPrompt = "Wǒ hěn xǐhuan zhèfèn gōngzuò",
        audioText = "我很喜欢这份工作。",
        options = listOf(
            ExerciseOption(id = "u12_s1_p1_q8_o1", text = "bekerja", isCorrect = true),
            ExerciseOption(id = "u12_s1_p1_q8_o2", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q8_o3", text = "berangkat kerja", isCorrect = false),
            ExerciseOption(id = "u12_s1_p1_q8_o4", text = "pulang kerja", isCorrect = false)
        ),
        correctAnswer = "bekerja"
    ),
    Exercise(
        id = "u12_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya sangat menyukai pekerjaan ini.",
        audioText = "我很喜欢这份工作。",
        wordChips = listOf(
            WordChip(id = "u12_s1_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u12_s1_p1_q9_c2", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u12_s1_p1_q9_c3", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u12_s1_p1_q9_c4", hanzi = "这份", pinyin = "zhèfèn"),
            WordChip(id = "u12_s1_p1_q9_c5", hanzi = "工作", pinyin = "gōngzuò")
        ),
        correctOrder = listOf("我", "很", "喜欢", "这份", "工作"),
        correctAnswer = "我很喜欢这份工作"
    ),
    Exercise(
        id = "u12_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Perusahaan kami ada di pusat kota.",
        audioText = "我们公司在市中心。",
        wordChips = listOf(
            WordChip(id = "u12_s1_p1_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u12_s1_p1_q10_c2", hanzi = "公司", pinyin = "gōngsī"),
            WordChip(id = "u12_s1_p1_q10_c3", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u12_s1_p1_q10_c4", hanzi = "市中心", pinyin = "shìzhōngxīn")
        ),
        correctOrder = listOf("我们", "公司", "在", "市中心"),
        correctAnswer = "我们公司在市中心"
    )
)

val bab12Stage1Part2Exercises = listOf(
    Exercise(
        id = "u12_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "工作",
        pinyinPrompt = "gōngzuò",
        audioText = "工作",
        options = listOf(
            ExerciseOption(id = "u12_s1_p2_q1_o1", text = "bekerja / pekerjaan", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u12_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bekerja / pekerjaan"
    ),
    Exercise(
        id = "u12_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "公司",
        pinyinPrompt = "gōngsī",
        audioText = "公司",
        options = listOf(
            ExerciseOption(id = "u12_s1_p2_q2_o1", text = "perusahaan / kantor", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u12_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "perusahaan / kantor"
    ),
    Exercise(
        id = "u12_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s1_p2_mp1", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s1_p2_mp2", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor"),
            MatchPair(id = "u12_s1_p2_mp3", left = "上班", leftPinyin = "shàngbān", right = "berangkat kerja"),
            MatchPair(id = "u12_s1_p2_mp4", left = "下班", leftPinyin = "xiàbān", right = "pulang kerja")
        )
    ),
    Exercise(
        id = "u12_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "工作",
        pinyinPrompt = "gōngzuò",
        audioText = "工作",
        targetWord = "工作",
        correctAnswer = "gongzuo",
        keyboardKeys = listOf("g", "o", "n", "g", "z", "u", "o")
    ),
    Exercise(
        id = "u12_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "公司",
        pinyinPrompt = "gōngsī",
        audioText = "公司",
        targetWord = "公司",
        correctAnswer = "gongsi",
        keyboardKeys = listOf("g", "o", "n", "g", "s", "i")
    ),
    Exercise(
        id = "u12_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "哥哥 在一 家 科技 公司 工作",
        pinyinPrompt = "Gēge zàiyì jiā kējì gōngsī gōngzuò",
        audioText = "哥哥在一家科技公司工作。",
        options = listOf(
            ExerciseOption(id = "u12_s1_p2_q6_o1", text = "Kakak bekerja di sebuah perusahaan teknologi.", isCorrect = true),
            ExerciseOption(id = "u12_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakak bekerja di sebuah perusahaan teknologi."
    ),
    Exercise(
        id = "u12_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "公司 附近有 很多 好吃 的 餐馆",
        pinyinPrompt = "Gōngsī fùjìnyǒu hěnduō hǎochī de cānguǎn",
        audioText = "公司附近有很多好吃的餐馆。",
        options = listOf(
            ExerciseOption(id = "u12_s1_p2_q7_o1", text = "Di dekat kantor ada banyak rumah makan enak.", isCorrect = true),
            ExerciseOption(id = "u12_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di dekat kantor ada banyak rumah makan enak."
    ),
    Exercise(
        id = "u12_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kakak bekerja di sebuah perusahaan teknologi.\" (arti 工作 = ________)",
        hanziPrompt = "哥哥 在一 家 科技 公司 工作",
        pinyinPrompt = "Gēge zàiyì jiā kējì gōngsī gōngzuò",
        audioText = "哥哥在一家科技公司工作。",
        options = listOf(
            ExerciseOption(id = "u12_s1_p2_q8_o1", text = "bekerja", isCorrect = true),
            ExerciseOption(id = "u12_s1_p2_q8_o2", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q8_o3", text = "berangkat kerja", isCorrect = false),
            ExerciseOption(id = "u12_s1_p2_q8_o4", text = "pulang kerja", isCorrect = false)
        ),
        correctAnswer = "bekerja"
    ),
    Exercise(
        id = "u12_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kakak bekerja di sebuah perusahaan teknologi.",
        audioText = "哥哥在一家科技公司工作。",
        wordChips = listOf(
            WordChip(id = "u12_s1_p2_q9_c1", hanzi = "哥哥", pinyin = "Gēge"),
            WordChip(id = "u12_s1_p2_q9_c2", hanzi = "在一", pinyin = "zàiyì"),
            WordChip(id = "u12_s1_p2_q9_c3", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u12_s1_p2_q9_c4", hanzi = "科技", pinyin = "kējì"),
            WordChip(id = "u12_s1_p2_q9_c5", hanzi = "公司", pinyin = "gōngsī"),
            WordChip(id = "u12_s1_p2_q9_c6", hanzi = "工作", pinyin = "gōngzuò")
        ),
        correctOrder = listOf("哥哥", "在一", "家", "科技", "公司", "工作"),
        correctAnswer = "哥哥在一家科技公司工作"
    ),
    Exercise(
        id = "u12_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di dekat kantor ada banyak rumah makan enak.",
        audioText = "公司附近有很多好吃的餐馆。",
        wordChips = listOf(
            WordChip(id = "u12_s1_p2_q10_c1", hanzi = "公司", pinyin = "Gōngsī"),
            WordChip(id = "u12_s1_p2_q10_c2", hanzi = "附近有", pinyin = "fùjìnyǒu"),
            WordChip(id = "u12_s1_p2_q10_c3", hanzi = "很多", pinyin = "hěnduō"),
            WordChip(id = "u12_s1_p2_q10_c4", hanzi = "好吃", pinyin = "hǎochī"),
            WordChip(id = "u12_s1_p2_q10_c5", hanzi = "的", pinyin = "de"),
            WordChip(id = "u12_s1_p2_q10_c6", hanzi = "餐馆", pinyin = "cānguǎn")
        ),
        correctOrder = listOf("公司", "附近有", "很多", "好吃", "的", "餐馆"),
        correctAnswer = "公司附近有很多好吃的餐馆"
    )
)
