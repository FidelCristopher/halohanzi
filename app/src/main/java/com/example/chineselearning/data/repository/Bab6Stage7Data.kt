package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 7: Kamar & Meja
 * Kosakata: 房间 (fángjiān), 桌子 (zhuōzi)
 */

val bab6Stage7Part1Exercises = listOf(
    Exercise(
        id = "u6_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "房间",
        pinyinPrompt = "fángjiān",
        audioText = "房间",
        options = listOf(
            ExerciseOption(id = "u6_s7_p1_q1_o1", text = "kamar", imageRes = R.drawable.art_fam_room, isCorrect = true),
            ExerciseOption(id = "u6_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kamar"
    ),
    Exercise(
        id = "u6_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "桌子",
        pinyinPrompt = "zhuōzi",
        audioText = "桌子",
        options = listOf(
            ExerciseOption(id = "u6_s7_p1_q2_o1", text = "meja", imageRes = R.drawable.art_fam_table, isCorrect = true),
            ExerciseOption(id = "u6_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "meja"
    ),
    Exercise(
        id = "u6_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s7_p1_mp1", left = "房间", leftPinyin = "fángjiān", right = "kamar"),
            MatchPair(id = "u6_s7_p1_mp2", left = "桌子", leftPinyin = "zhuōzi", right = "meja"),
            MatchPair(id = "u6_s7_p1_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s7_p1_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "房间",
        pinyinPrompt = "fángjiān",
        audioText = "房间",
        targetWord = "房间",
        correctAnswer = "fangjian",
        keyboardKeys = listOf("f", "a", "n", "g", "j", "i", "a", "n")
    ),
    Exercise(
        id = "u6_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "桌子",
        pinyinPrompt = "zhuōzi",
        audioText = "桌子",
        targetWord = "桌子",
        correctAnswer = "zhuozi",
        keyboardKeys = listOf("z", "h", "u", "o", "z", "i")
    ),
    Exercise(
        id = "u6_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 房间 很 干净",
        pinyinPrompt = "Wǒ fángjiān hěn gānjìng",
        audioText = "我房间很干净。",
        options = listOf(
            ExerciseOption(id = "u6_s7_p1_q6_o1", text = "Kamar saya sangat bersih.", isCorrect = true),
            ExerciseOption(id = "u6_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kamar saya sangat bersih."
    ),
    Exercise(
        id = "u6_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "桌子 上 有 水杯",
        pinyinPrompt = "Zhuōzi shàng yǒu shuǐbēi",
        audioText = "桌子上有水杯。",
        options = listOf(
            ExerciseOption(id = "u6_s7_p1_q7_o1", text = "Di atas meja ada gelas air.", isCorrect = true),
            ExerciseOption(id = "u6_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di atas meja ada gelas air."
    ),
    Exercise(
        id = "u6_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kamar saya sangat bersih.\" (arti 房间 = ________)",
        hanziPrompt = "我 房间 很 干净",
        pinyinPrompt = "Wǒ fángjiān hěn gānjìng",
        audioText = "我房间很干净。",
        options = listOf(
            ExerciseOption(id = "u6_s7_p1_q8_o1", text = "kamar", isCorrect = true),
            ExerciseOption(id = "u6_s7_p1_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s7_p1_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "kamar"
    ),
    Exercise(
        id = "u6_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kamar saya sangat bersih.",
        audioText = "我房间很干净。",
        wordChips = listOf(
            WordChip(id = "u6_s7_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u6_s7_p1_q9_c2", hanzi = "房间", pinyin = "fángjiān"),
            WordChip(id = "u6_s7_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u6_s7_p1_q9_c4", hanzi = "干净", pinyin = "gānjìng")
        ),
        correctOrder = listOf("我", "房间", "很", "干净"),
        correctAnswer = "我房间很干净"
    ),
    Exercise(
        id = "u6_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di atas meja ada gelas air.",
        audioText = "桌子上有水杯。",
        wordChips = listOf(
            WordChip(id = "u6_s7_p1_q10_c1", hanzi = "桌子", pinyin = "Zhuōzi"),
            WordChip(id = "u6_s7_p1_q10_c2", hanzi = "上", pinyin = "shàng"),
            WordChip(id = "u6_s7_p1_q10_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u6_s7_p1_q10_c4", hanzi = "水杯", pinyin = "shuǐbēi")
        ),
        correctOrder = listOf("桌子", "上", "有", "水杯"),
        correctAnswer = "桌子上有水杯"
    )
)

val bab6Stage7Part2Exercises = listOf(
    Exercise(
        id = "u6_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "房间",
        pinyinPrompt = "fángjiān",
        audioText = "房间",
        options = listOf(
            ExerciseOption(id = "u6_s7_p2_q1_o1", text = "kamar", imageRes = R.drawable.art_fam_room, isCorrect = true),
            ExerciseOption(id = "u6_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kamar"
    ),
    Exercise(
        id = "u6_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "桌子",
        pinyinPrompt = "zhuōzi",
        audioText = "桌子",
        options = listOf(
            ExerciseOption(id = "u6_s7_p2_q2_o1", text = "meja", imageRes = R.drawable.art_fam_table, isCorrect = true),
            ExerciseOption(id = "u6_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "meja"
    ),
    Exercise(
        id = "u6_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s7_p2_mp1", left = "房间", leftPinyin = "fángjiān", right = "kamar"),
            MatchPair(id = "u6_s7_p2_mp2", left = "桌子", leftPinyin = "zhuōzi", right = "meja"),
            MatchPair(id = "u6_s7_p2_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s7_p2_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "房间",
        pinyinPrompt = "fángjiān",
        audioText = "房间",
        targetWord = "房间",
        correctAnswer = "fangjian",
        keyboardKeys = listOf("f", "a", "n", "g", "j", "i", "a", "n")
    ),
    Exercise(
        id = "u6_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "桌子",
        pinyinPrompt = "zhuōzi",
        audioText = "桌子",
        targetWord = "桌子",
        correctAnswer = "zhuozi",
        keyboardKeys = listOf("z", "h", "u", "o", "z", "i")
    ),
    Exercise(
        id = "u6_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 房间 里有 一张 大 桌子",
        pinyinPrompt = "Wǒ fángjiān lǐyǒu yìzhāng dà zhuōzi",
        audioText = "我房间里有一张大桌子。",
        options = listOf(
            ExerciseOption(id = "u6_s7_p2_q6_o1", text = "Di kamar saya ada sebuah meja besar.", isCorrect = true),
            ExerciseOption(id = "u6_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di kamar saya ada sebuah meja besar."
    ),
    Exercise(
        id = "u6_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请把 书 放 在 桌子 上",
        pinyinPrompt = "Qǐngbǎ shū fàng zài zhuōzi shàng",
        audioText = "请把书放在桌子上。",
        options = listOf(
            ExerciseOption(id = "u6_s7_p2_q7_o1", text = "Tolong letakkan buku di atas meja.", isCorrect = true),
            ExerciseOption(id = "u6_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong letakkan buku di atas meja."
    ),
    Exercise(
        id = "u6_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di kamar saya ada sebuah meja besar.\" (arti 房间 = ________)",
        hanziPrompt = "我 房间 里有 一张 大 桌子",
        pinyinPrompt = "Wǒ fángjiān lǐyǒu yìzhāng dà zhuōzi",
        audioText = "我房间里有一张大桌子。",
        options = listOf(
            ExerciseOption(id = "u6_s7_p2_q8_o1", text = "kamar", isCorrect = true),
            ExerciseOption(id = "u6_s7_p2_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s7_p2_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "kamar"
    ),
    Exercise(
        id = "u6_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di kamar saya ada sebuah meja besar.",
        audioText = "我房间里有一张大桌子。",
        wordChips = listOf(
            WordChip(id = "u6_s7_p2_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u6_s7_p2_q9_c2", hanzi = "房间", pinyin = "fángjiān"),
            WordChip(id = "u6_s7_p2_q9_c3", hanzi = "里有", pinyin = "lǐyǒu"),
            WordChip(id = "u6_s7_p2_q9_c4", hanzi = "一张", pinyin = "yìzhāng"),
            WordChip(id = "u6_s7_p2_q9_c5", hanzi = "大", pinyin = "dà"),
            WordChip(id = "u6_s7_p2_q9_c6", hanzi = "桌子", pinyin = "zhuōzi")
        ),
        correctOrder = listOf("我", "房间", "里有", "一张", "大", "桌子"),
        correctAnswer = "我房间里有一张大桌子"
    ),
    Exercise(
        id = "u6_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tolong letakkan buku di atas meja.",
        audioText = "请把书放在桌子上。",
        wordChips = listOf(
            WordChip(id = "u6_s7_p2_q10_c1", hanzi = "请把", pinyin = "Qǐngbǎ"),
            WordChip(id = "u6_s7_p2_q10_c2", hanzi = "书", pinyin = "shū"),
            WordChip(id = "u6_s7_p2_q10_c3", hanzi = "放", pinyin = "fàng"),
            WordChip(id = "u6_s7_p2_q10_c4", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u6_s7_p2_q10_c5", hanzi = "桌子", pinyin = "zhuōzi"),
            WordChip(id = "u6_s7_p2_q10_c6", hanzi = "上", pinyin = "shàng")
        ),
        correctOrder = listOf("请把", "书", "放", "在", "桌子", "上"),
        correctAnswer = "请把书放在桌子上"
    )
)
