package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 2: Berangkat & Pulang Kerja
 * Kosakata: 上班 (shàngbān), 下班 (xiàbān)
 */

val bab12Stage2Part1Exercises = listOf(
    Exercise(
        id = "u12_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "上班",
        pinyinPrompt = "shàngbān",
        audioText = "上班",
        options = listOf(
            ExerciseOption(id = "u12_s2_p1_q1_o1", text = "berangkat kerja", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u12_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berangkat kerja"
    ),
    Exercise(
        id = "u12_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下班",
        pinyinPrompt = "xiàbān",
        audioText = "下班",
        options = listOf(
            ExerciseOption(id = "u12_s2_p1_q2_o1", text = "pulang kerja", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u12_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pulang kerja"
    ),
    Exercise(
        id = "u12_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s2_p1_mp1", left = "上班", leftPinyin = "shàngbān", right = "berangkat kerja"),
            MatchPair(id = "u12_s2_p1_mp2", left = "下班", leftPinyin = "xiàbān", right = "pulang kerja"),
            MatchPair(id = "u12_s2_p1_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s2_p1_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "上班",
        pinyinPrompt = "shàngbān",
        audioText = "上班",
        targetWord = "上班",
        correctAnswer = "shangban",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "b", "a", "n")
    ),
    Exercise(
        id = "u12_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下班",
        pinyinPrompt = "xiàbān",
        audioText = "下班",
        targetWord = "下班",
        correctAnswer = "xiaban",
        keyboardKeys = listOf("x", "i", "a", "b", "a", "n")
    ),
    Exercise(
        id = "u12_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 九 点 上班",
        pinyinPrompt = "Wǒ jiǔ diǎn shàngbān",
        audioText = "我九点上班。",
        options = listOf(
            ExerciseOption(id = "u12_s2_p1_q6_o1", text = "Saya masuk kerja pukul sembilan.", isCorrect = true),
            ExerciseOption(id = "u12_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya masuk kerja pukul sembilan."
    ),
    Exercise(
        id = "u12_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下班 后 一起 吃饭",
        pinyinPrompt = "Xiàbān hòu yìqǐ chīfàn",
        audioText = "下班后一起吃饭。",
        options = listOf(
            ExerciseOption(id = "u12_s2_p1_q7_o1", text = "Sepulang kerja makan bersama yuk.", isCorrect = true),
            ExerciseOption(id = "u12_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sepulang kerja makan bersama yuk."
    ),
    Exercise(
        id = "u12_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya masuk kerja pukul sembilan.\" (arti 上班 = ________)",
        hanziPrompt = "我 九 点 上班",
        pinyinPrompt = "Wǒ jiǔ diǎn shàngbān",
        audioText = "我九点上班。",
        options = listOf(
            ExerciseOption(id = "u12_s2_p1_q8_o1", text = "berangkat kerja", isCorrect = true),
            ExerciseOption(id = "u12_s2_p1_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s2_p1_q8_o4", text = "pulang kerja", isCorrect = false)
        ),
        correctAnswer = "berangkat kerja"
    ),
    Exercise(
        id = "u12_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya masuk kerja pukul sembilan.",
        audioText = "我九点上班。",
        wordChips = listOf(
            WordChip(id = "u12_s2_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u12_s2_p1_q9_c2", hanzi = "九", pinyin = "jiǔ"),
            WordChip(id = "u12_s2_p1_q9_c3", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u12_s2_p1_q9_c4", hanzi = "上班", pinyin = "shàngbān")
        ),
        correctOrder = listOf("我", "九", "点", "上班"),
        correctAnswer = "我九点上班"
    ),
    Exercise(
        id = "u12_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sepulang kerja makan bersama yuk.",
        audioText = "下班后一起吃饭。",
        wordChips = listOf(
            WordChip(id = "u12_s2_p1_q10_c1", hanzi = "下班", pinyin = "Xiàbān"),
            WordChip(id = "u12_s2_p1_q10_c2", hanzi = "后", pinyin = "hòu"),
            WordChip(id = "u12_s2_p1_q10_c3", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u12_s2_p1_q10_c4", hanzi = "吃饭", pinyin = "chīfàn")
        ),
        correctOrder = listOf("下班", "后", "一起", "吃饭"),
        correctAnswer = "下班后一起吃饭"
    )
)

val bab12Stage2Part2Exercises = listOf(
    Exercise(
        id = "u12_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "上班",
        pinyinPrompt = "shàngbān",
        audioText = "上班",
        options = listOf(
            ExerciseOption(id = "u12_s2_p2_q1_o1", text = "berangkat kerja", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u12_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berangkat kerja"
    ),
    Exercise(
        id = "u12_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下班",
        pinyinPrompt = "xiàbān",
        audioText = "下班",
        options = listOf(
            ExerciseOption(id = "u12_s2_p2_q2_o1", text = "pulang kerja", imageRes = R.drawable.art_work_office, isCorrect = true),
            ExerciseOption(id = "u12_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "pulang kerja"
    ),
    Exercise(
        id = "u12_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s2_p2_mp1", left = "上班", leftPinyin = "shàngbān", right = "berangkat kerja"),
            MatchPair(id = "u12_s2_p2_mp2", left = "下班", leftPinyin = "xiàbān", right = "pulang kerja"),
            MatchPair(id = "u12_s2_p2_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s2_p2_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "上班",
        pinyinPrompt = "shàngbān",
        audioText = "上班",
        targetWord = "上班",
        correctAnswer = "shangban",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "b", "a", "n")
    ),
    Exercise(
        id = "u12_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下班",
        pinyinPrompt = "xiàbān",
        audioText = "下班",
        targetWord = "下班",
        correctAnswer = "xiaban",
        keyboardKeys = listOf("x", "i", "a", "b", "a", "n")
    ),
    Exercise(
        id = "u12_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我每天 坐 地铁 去 公司 上班",
        pinyinPrompt = "Wǒměitiān zuò dìtiě qù gōngsī shàngbān",
        audioText = "我每天坐地铁去公司上班。",
        options = listOf(
            ExerciseOption(id = "u12_s2_p2_q6_o1", text = "Saya setiap hari naik MRT pergi kerja ke kantor.", isCorrect = true),
            ExerciseOption(id = "u12_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya setiap hari naik MRT pergi kerja ke kantor."
    ),
    Exercise(
        id = "u12_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 下班早 我们 去逛 超市 吧",
        pinyinPrompt = "Jīntiān xiàbānzǎo wǒmen qùguàng chāoshì ba",
        audioText = "今天下班早我们去逛超市吧。",
        options = listOf(
            ExerciseOption(id = "u12_s2_p2_q7_o1", text = "Hari ini pulang kerja awal, yuk kita ke supermarket.", isCorrect = true),
            ExerciseOption(id = "u12_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini pulang kerja awal, yuk kita ke supermarket."
    ),
    Exercise(
        id = "u12_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya setiap hari naik MRT pergi kerja ke kantor.\" (arti 上班 = ________)",
        hanziPrompt = "我每天 坐 地铁 去 公司 上班",
        pinyinPrompt = "Wǒměitiān zuò dìtiě qù gōngsī shàngbān",
        audioText = "我每天坐地铁去公司上班。",
        options = listOf(
            ExerciseOption(id = "u12_s2_p2_q8_o1", text = "berangkat kerja", isCorrect = true),
            ExerciseOption(id = "u12_s2_p2_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s2_p2_q8_o4", text = "pulang kerja", isCorrect = false)
        ),
        correctAnswer = "berangkat kerja"
    ),
    Exercise(
        id = "u12_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya setiap hari naik MRT pergi kerja ke kantor.",
        audioText = "我每天坐地铁去公司上班。",
        wordChips = listOf(
            WordChip(id = "u12_s2_p2_q9_c1", hanzi = "我每天", pinyin = "Wǒměitiān"),
            WordChip(id = "u12_s2_p2_q9_c2", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u12_s2_p2_q9_c3", hanzi = "地铁", pinyin = "dìtiě"),
            WordChip(id = "u12_s2_p2_q9_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u12_s2_p2_q9_c5", hanzi = "公司", pinyin = "gōngsī"),
            WordChip(id = "u12_s2_p2_q9_c6", hanzi = "上班", pinyin = "shàngbān")
        ),
        correctOrder = listOf("我每天", "坐", "地铁", "去", "公司", "上班"),
        correctAnswer = "我每天坐地铁去公司上班"
    ),
    Exercise(
        id = "u12_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari ini pulang kerja awal, yuk kita ke supermarket.",
        audioText = "今天下班早我们去逛超市吧。",
        wordChips = listOf(
            WordChip(id = "u12_s2_p2_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u12_s2_p2_q10_c2", hanzi = "下班早", pinyin = "xiàbānzǎo"),
            WordChip(id = "u12_s2_p2_q10_c3", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u12_s2_p2_q10_c4", hanzi = "去逛", pinyin = "qùguàng"),
            WordChip(id = "u12_s2_p2_q10_c5", hanzi = "超市", pinyin = "chāoshì"),
            WordChip(id = "u12_s2_p2_q10_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("今天", "下班早", "我们", "去逛", "超市", "吧"),
        correctAnswer = "今天下班早我们去逛超市吧"
    )
)
