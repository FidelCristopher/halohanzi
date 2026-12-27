package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 3: Adik Laki-laki & Perempuan
 * Kosakata: 弟弟 (dìdi), 妹妹 (mèimei)
 */

val bab6Stage3Part1Exercises = listOf(
    Exercise(
        id = "u6_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "弟弟",
        pinyinPrompt = "dìdi",
        audioText = "弟弟",
        options = listOf(
            ExerciseOption(id = "u6_s3_p1_q1_o1", text = "adik laki-laki", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "adik laki-laki"
    ),
    Exercise(
        id = "u6_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "妹妹",
        pinyinPrompt = "mèimei",
        audioText = "妹妹",
        options = listOf(
            ExerciseOption(id = "u6_s3_p1_q2_o1", text = "adik perempuan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "adik perempuan"
    ),
    Exercise(
        id = "u6_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s3_p1_mp1", left = "弟弟", leftPinyin = "dìdi", right = "adik laki-laki"),
            MatchPair(id = "u6_s3_p1_mp2", left = "妹妹", leftPinyin = "mèimei", right = "adik perempuan"),
            MatchPair(id = "u6_s3_p1_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s3_p1_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "弟弟",
        pinyinPrompt = "dìdi",
        audioText = "弟弟",
        targetWord = "弟弟",
        correctAnswer = "didi",
        keyboardKeys = listOf("d", "i", "d", "i")
    ),
    Exercise(
        id = "u6_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "妹妹",
        pinyinPrompt = "mèimei",
        audioText = "妹妹",
        targetWord = "妹妹",
        correctAnswer = "meimei",
        keyboardKeys = listOf("m", "e", "i", "m", "e", "i")
    ),
    Exercise(
        id = "u6_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "弟弟 正在 上 小学",
        pinyinPrompt = "Dìdi zhèngzài shàng xiǎoxué",
        audioText = "弟弟正在上小学。",
        options = listOf(
            ExerciseOption(id = "u6_s3_p1_q6_o1", text = "Adik laki-laki sedang bersekolah di SD.", isCorrect = true),
            ExerciseOption(id = "u6_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik laki-laki sedang bersekolah di SD."
    ),
    Exercise(
        id = "u6_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "妹妹 长得 很 可爱",
        pinyinPrompt = "Mèimei zhǎngde hěn kěài",
        audioText = "妹妹长得很可爱。",
        options = listOf(
            ExerciseOption(id = "u6_s3_p1_q7_o1", text = "Adik perempuan sangat lucu dan manis.", isCorrect = true),
            ExerciseOption(id = "u6_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik perempuan sangat lucu dan manis."
    ),
    Exercise(
        id = "u6_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Adik laki-laki sedang bersekolah di SD.\" (arti 弟弟 = ________)",
        hanziPrompt = "弟弟 正在 上 小学",
        pinyinPrompt = "Dìdi zhèngzài shàng xiǎoxué",
        audioText = "弟弟正在上小学。",
        options = listOf(
            ExerciseOption(id = "u6_s3_p1_q8_o1", text = "adik laki-laki", isCorrect = true),
            ExerciseOption(id = "u6_s3_p1_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s3_p1_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "adik laki-laki"
    ),
    Exercise(
        id = "u6_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Adik laki-laki sedang bersekolah di SD.",
        audioText = "弟弟正在上小学。",
        wordChips = listOf(
            WordChip(id = "u6_s3_p1_q9_c1", hanzi = "弟弟", pinyin = "Dìdi"),
            WordChip(id = "u6_s3_p1_q9_c2", hanzi = "正在", pinyin = "zhèngzài"),
            WordChip(id = "u6_s3_p1_q9_c3", hanzi = "上", pinyin = "shàng"),
            WordChip(id = "u6_s3_p1_q9_c4", hanzi = "小学", pinyin = "xiǎoxué")
        ),
        correctOrder = listOf("弟弟", "正在", "上", "小学"),
        correctAnswer = "弟弟正在上小学"
    ),
    Exercise(
        id = "u6_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Adik perempuan sangat lucu dan manis.",
        audioText = "妹妹长得很可爱。",
        wordChips = listOf(
            WordChip(id = "u6_s3_p1_q10_c1", hanzi = "妹妹", pinyin = "Mèimei"),
            WordChip(id = "u6_s3_p1_q10_c2", hanzi = "长得", pinyin = "zhǎngde"),
            WordChip(id = "u6_s3_p1_q10_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u6_s3_p1_q10_c4", hanzi = "可爱", pinyin = "kěài")
        ),
        correctOrder = listOf("妹妹", "长得", "很", "可爱"),
        correctAnswer = "妹妹长得很可爱"
    )
)

val bab6Stage3Part2Exercises = listOf(
    Exercise(
        id = "u6_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "弟弟",
        pinyinPrompt = "dìdi",
        audioText = "弟弟",
        options = listOf(
            ExerciseOption(id = "u6_s3_p2_q1_o1", text = "adik laki-laki", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "adik laki-laki"
    ),
    Exercise(
        id = "u6_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "妹妹",
        pinyinPrompt = "mèimei",
        audioText = "妹妹",
        options = listOf(
            ExerciseOption(id = "u6_s3_p2_q2_o1", text = "adik perempuan", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "adik perempuan"
    ),
    Exercise(
        id = "u6_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s3_p2_mp1", left = "弟弟", leftPinyin = "dìdi", right = "adik laki-laki"),
            MatchPair(id = "u6_s3_p2_mp2", left = "妹妹", leftPinyin = "mèimei", right = "adik perempuan"),
            MatchPair(id = "u6_s3_p2_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s3_p2_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "弟弟",
        pinyinPrompt = "dìdi",
        audioText = "弟弟",
        targetWord = "弟弟",
        correctAnswer = "didi",
        keyboardKeys = listOf("d", "i", "d", "i")
    ),
    Exercise(
        id = "u6_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "妹妹",
        pinyinPrompt = "mèimei",
        audioText = "妹妹",
        targetWord = "妹妹",
        correctAnswer = "meimei",
        keyboardKeys = listOf("m", "e", "i", "m", "e", "i")
    ),
    Exercise(
        id = "u6_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "弟弟 每天 放学 后都 去 踢球",
        pinyinPrompt = "Dìdi měitiān fàngxué hòudōu qù tīqiú",
        audioText = "弟弟每天放学后都去踢球。",
        options = listOf(
            ExerciseOption(id = "u6_s3_p2_q6_o1", text = "Adik laki-laki setiap pulang sekolah selalu main bola.", isCorrect = true),
            ExerciseOption(id = "u6_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik laki-laki setiap pulang sekolah selalu main bola."
    ),
    Exercise(
        id = "u6_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我帮 妹妹 一起 复习 汉语 课",
        pinyinPrompt = "Wǒbāng mèimei yìqǐ fùxí Hànyǔ kè",
        audioText = "我帮妹妹一起复习汉语课。",
        options = listOf(
            ExerciseOption(id = "u6_s3_p2_q7_o1", text = "Saya membantu adik perempuan mengulang pelajaran Mandarin.", isCorrect = true),
            ExerciseOption(id = "u6_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya membantu adik perempuan mengulang pelajaran Mandarin."
    ),
    Exercise(
        id = "u6_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Adik laki-laki setiap pulang sekolah selalu main bola.\" (arti 弟弟 = ________)",
        hanziPrompt = "弟弟 每天 放学 后都 去 踢球",
        pinyinPrompt = "Dìdi měitiān fàngxué hòudōu qù tīqiú",
        audioText = "弟弟每天放学后都去踢球。",
        options = listOf(
            ExerciseOption(id = "u6_s3_p2_q8_o1", text = "adik laki-laki", isCorrect = true),
            ExerciseOption(id = "u6_s3_p2_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s3_p2_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "adik laki-laki"
    ),
    Exercise(
        id = "u6_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Adik laki-laki setiap pulang sekolah selalu main bola.",
        audioText = "弟弟每天放学后都去踢球。",
        wordChips = listOf(
            WordChip(id = "u6_s3_p2_q9_c1", hanzi = "弟弟", pinyin = "Dìdi"),
            WordChip(id = "u6_s3_p2_q9_c2", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u6_s3_p2_q9_c3", hanzi = "放学", pinyin = "fàngxué"),
            WordChip(id = "u6_s3_p2_q9_c4", hanzi = "后都", pinyin = "hòudōu"),
            WordChip(id = "u6_s3_p2_q9_c5", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u6_s3_p2_q9_c6", hanzi = "踢球", pinyin = "tīqiú")
        ),
        correctOrder = listOf("弟弟", "每天", "放学", "后都", "去", "踢球"),
        correctAnswer = "弟弟每天放学后都去踢球"
    ),
    Exercise(
        id = "u6_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya membantu adik perempuan mengulang pelajaran Mandarin.",
        audioText = "我帮妹妹一起复习汉语课。",
        wordChips = listOf(
            WordChip(id = "u6_s3_p2_q10_c1", hanzi = "我帮", pinyin = "Wǒbāng"),
            WordChip(id = "u6_s3_p2_q10_c2", hanzi = "妹妹", pinyin = "mèimei"),
            WordChip(id = "u6_s3_p2_q10_c3", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u6_s3_p2_q10_c4", hanzi = "复习", pinyin = "fùxí"),
            WordChip(id = "u6_s3_p2_q10_c5", hanzi = "汉语", pinyin = "Hànyǔ"),
            WordChip(id = "u6_s3_p2_q10_c6", hanzi = "课", pinyin = "kè")
        ),
        correctOrder = listOf("我帮", "妹妹", "一起", "复习", "汉语", "课"),
        correctAnswer = "我帮妹妹一起复习汉语课"
    )
)
