package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 1: Telepon & Ponsel
 * Kosakata: 电话 (diànhuà), 手机 (shǒujī)
 */

val bab15Stage1Part1Exercises = listOf(
    Exercise(
        id = "u15_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电话",
        pinyinPrompt = "diànhuà",
        audioText = "电话",
        options = listOf(
            ExerciseOption(id = "u15_s1_p1_q1_o1", text = "telepon", imageRes = R.drawable.art_digi_internet, isCorrect = true),
            ExerciseOption(id = "u15_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "telepon"
    ),
    Exercise(
        id = "u15_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "手机",
        pinyinPrompt = "shǒujī",
        audioText = "手机",
        options = listOf(
            ExerciseOption(id = "u15_s1_p1_q2_o1", text = "ponsel / HP", imageRes = R.drawable.art_digi_internet, isCorrect = true),
            ExerciseOption(id = "u15_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ponsel / HP"
    ),
    Exercise(
        id = "u15_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s1_p1_mp1", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s1_p1_mp2", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP"),
            MatchPair(id = "u15_s1_p1_mp3", left = "喂", leftPinyin = "wèi", right = "halo (saat menelepon)"),
            MatchPair(id = "u15_s1_p1_mp4", left = "说话", leftPinyin = "shuōhuà", right = "berbicara")
        )
    ),
    Exercise(
        id = "u15_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电话",
        pinyinPrompt = "diànhuà",
        audioText = "电话",
        targetWord = "电话",
        correctAnswer = "dianhua",
        keyboardKeys = listOf("d", "i", "a", "n", "h", "u", "a")
    ),
    Exercise(
        id = "u15_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "手机",
        pinyinPrompt = "shǒujī",
        audioText = "手机",
        targetWord = "手机",
        correctAnswer = "shouji",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i")
    ),
    Exercise(
        id = "u15_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 给 妈妈 打 电话",
        pinyinPrompt = "Wǒ gěi māma dǎ diànhuà",
        audioText = "我给妈妈打电话。",
        options = listOf(
            ExerciseOption(id = "u15_s1_p1_q6_o1", text = "Saya menelepon ibu.", isCorrect = true),
            ExerciseOption(id = "u15_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya menelepon ibu."
    ),
    Exercise(
        id = "u15_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 手机 快 没电 了",
        pinyinPrompt = "Wǒ shǒujī kuài méidiàn le",
        audioText = "我手机快没电了。",
        options = listOf(
            ExerciseOption(id = "u15_s1_p1_q7_o1", text = "Ponsel saya hampir habis baterai.", isCorrect = true),
            ExerciseOption(id = "u15_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ponsel saya hampir habis baterai."
    ),
    Exercise(
        id = "u15_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya menelepon ibu.\" (arti 电话 = ________)",
        hanziPrompt = "我 给 妈妈 打 电话",
        pinyinPrompt = "Wǒ gěi māma dǎ diànhuà",
        audioText = "我给妈妈打电话。",
        options = listOf(
            ExerciseOption(id = "u15_s1_p1_q8_o1", text = "telepon", isCorrect = true),
            ExerciseOption(id = "u15_s1_p1_q8_o2", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q8_o3", text = "halo (saat menelepon)", isCorrect = false),
            ExerciseOption(id = "u15_s1_p1_q8_o4", text = "berbicara", isCorrect = false)
        ),
        correctAnswer = "telepon"
    ),
    Exercise(
        id = "u15_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya menelepon ibu.",
        audioText = "我给妈妈打电话。",
        wordChips = listOf(
            WordChip(id = "u15_s1_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u15_s1_p1_q9_c2", hanzi = "给", pinyin = "gěi"),
            WordChip(id = "u15_s1_p1_q9_c3", hanzi = "妈妈", pinyin = "māma"),
            WordChip(id = "u15_s1_p1_q9_c4", hanzi = "打", pinyin = "dǎ"),
            WordChip(id = "u15_s1_p1_q9_c5", hanzi = "电话", pinyin = "diànhuà")
        ),
        correctOrder = listOf("我", "给", "妈妈", "打", "电话"),
        correctAnswer = "我给妈妈打电话"
    ),
    Exercise(
        id = "u15_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Ponsel saya hampir habis baterai.",
        audioText = "我手机快没电了。",
        wordChips = listOf(
            WordChip(id = "u15_s1_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u15_s1_p1_q10_c2", hanzi = "手机", pinyin = "shǒujī"),
            WordChip(id = "u15_s1_p1_q10_c3", hanzi = "快", pinyin = "kuài"),
            WordChip(id = "u15_s1_p1_q10_c4", hanzi = "没电", pinyin = "méidiàn"),
            WordChip(id = "u15_s1_p1_q10_c5", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("我", "手机", "快", "没电", "了"),
        correctAnswer = "我手机快没电了"
    )
)

val bab15Stage1Part2Exercises = listOf(
    Exercise(
        id = "u15_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电话",
        pinyinPrompt = "diànhuà",
        audioText = "电话",
        options = listOf(
            ExerciseOption(id = "u15_s1_p2_q1_o1", text = "telepon", imageRes = R.drawable.art_digi_internet, isCorrect = true),
            ExerciseOption(id = "u15_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "telepon"
    ),
    Exercise(
        id = "u15_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "手机",
        pinyinPrompt = "shǒujī",
        audioText = "手机",
        options = listOf(
            ExerciseOption(id = "u15_s1_p2_q2_o1", text = "ponsel / HP", imageRes = R.drawable.art_digi_internet, isCorrect = true),
            ExerciseOption(id = "u15_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ponsel / HP"
    ),
    Exercise(
        id = "u15_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s1_p2_mp1", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s1_p2_mp2", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP"),
            MatchPair(id = "u15_s1_p2_mp3", left = "喂", leftPinyin = "wèi", right = "halo (saat menelepon)"),
            MatchPair(id = "u15_s1_p2_mp4", left = "说话", leftPinyin = "shuōhuà", right = "berbicara")
        )
    ),
    Exercise(
        id = "u15_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电话",
        pinyinPrompt = "diànhuà",
        audioText = "电话",
        targetWord = "电话",
        correctAnswer = "dianhua",
        keyboardKeys = listOf("d", "i", "a", "n", "h", "u", "a")
    ),
    Exercise(
        id = "u15_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "手机",
        pinyinPrompt = "shǒujī",
        audioText = "手机",
        targetWord = "手机",
        correctAnswer = "shouji",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i")
    ),
    Exercise(
        id = "u15_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "到家 后请 给我 打 个 电话",
        pinyinPrompt = "Dàojiā hòuqǐng gěiwǒ dǎ gè diànhuà",
        audioText = "到家后请给我打个电话。",
        options = listOf(
            ExerciseOption(id = "u15_s1_p2_q6_o1", text = "Setelah sampai rumah tolong telepon saya ya.", isCorrect = true),
            ExerciseOption(id = "u15_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Setelah sampai rumah tolong telepon saya ya."
    ),
    Exercise(
        id = "u15_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "现在用 手机 查 地图 非常 方便",
        pinyinPrompt = "Xiànzàiyòng shǒujī chá dìtú fēicháng fāngbiàn",
        audioText = "现在用手机查地图非常方便。",
        options = listOf(
            ExerciseOption(id = "u15_s1_p2_q7_o1", text = "Sekarang mengecek peta lewat ponsel sangat praktis.", isCorrect = true),
            ExerciseOption(id = "u15_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sekarang mengecek peta lewat ponsel sangat praktis."
    ),
    Exercise(
        id = "u15_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Setelah sampai rumah tolong telepon saya ya.\" (arti 电话 = ________)",
        hanziPrompt = "到家 后请 给我 打 个 电话",
        pinyinPrompt = "Dàojiā hòuqǐng gěiwǒ dǎ gè diànhuà",
        audioText = "到家后请给我打个电话。",
        options = listOf(
            ExerciseOption(id = "u15_s1_p2_q8_o1", text = "telepon", isCorrect = true),
            ExerciseOption(id = "u15_s1_p2_q8_o2", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q8_o3", text = "halo (saat menelepon)", isCorrect = false),
            ExerciseOption(id = "u15_s1_p2_q8_o4", text = "berbicara", isCorrect = false)
        ),
        correctAnswer = "telepon"
    ),
    Exercise(
        id = "u15_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Setelah sampai rumah tolong telepon saya ya.",
        audioText = "到家后请给我打个电话。",
        wordChips = listOf(
            WordChip(id = "u15_s1_p2_q9_c1", hanzi = "到家", pinyin = "Dàojiā"),
            WordChip(id = "u15_s1_p2_q9_c2", hanzi = "后请", pinyin = "hòuqǐng"),
            WordChip(id = "u15_s1_p2_q9_c3", hanzi = "给我", pinyin = "gěiwǒ"),
            WordChip(id = "u15_s1_p2_q9_c4", hanzi = "打", pinyin = "dǎ"),
            WordChip(id = "u15_s1_p2_q9_c5", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u15_s1_p2_q9_c6", hanzi = "电话", pinyin = "diànhuà")
        ),
        correctOrder = listOf("到家", "后请", "给我", "打", "个", "电话"),
        correctAnswer = "到家后请给我打个电话"
    ),
    Exercise(
        id = "u15_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sekarang mengecek peta lewat ponsel sangat praktis.",
        audioText = "现在用手机查地图非常方便。",
        wordChips = listOf(
            WordChip(id = "u15_s1_p2_q10_c1", hanzi = "现在用", pinyin = "Xiànzàiyòng"),
            WordChip(id = "u15_s1_p2_q10_c2", hanzi = "手机", pinyin = "shǒujī"),
            WordChip(id = "u15_s1_p2_q10_c3", hanzi = "查", pinyin = "chá"),
            WordChip(id = "u15_s1_p2_q10_c4", hanzi = "地图", pinyin = "dìtú"),
            WordChip(id = "u15_s1_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u15_s1_p2_q10_c6", hanzi = "方便", pinyin = "fāngbiàn")
        ),
        correctOrder = listOf("现在用", "手机", "查", "地图", "非常", "方便"),
        correctAnswer = "现在用手机查地图非常方便"
    )
)
