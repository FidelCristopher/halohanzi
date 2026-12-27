package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 6: Dokter & Perpisahan
 * Kosakata: 医生 (yīshēng), 再见 (zàijiàn)
 */

val bab1Stage6Part1Exercises = listOf(
    Exercise(
        id = "u1_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "医生",
        pinyinPrompt = "yīshēng",
        audioText = "医生",
        options = listOf(
            ExerciseOption(id = "u1_s6_p1_q1_o1", text = "dokter", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u1_s6_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dokter"
    ),
    Exercise(
        id = "u1_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "再见",
        pinyinPrompt = "zàijiàn",
        audioText = "再见",
        options = listOf(
            ExerciseOption(id = "u1_s6_p1_q2_o1", text = "sampai jumpa", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u1_s6_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sampai jumpa"
    ),
    Exercise(
        id = "u1_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s6_p1_mp1", left = "医生", leftPinyin = "yīshēng", right = "dokter"),
            MatchPair(id = "u1_s6_p1_mp2", left = "再见", leftPinyin = "zàijiàn", right = "sampai jumpa"),
            MatchPair(id = "u1_s6_p1_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s6_p1_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "医生",
        pinyinPrompt = "yīshēng",
        audioText = "医生",
        targetWord = "医生",
        correctAnswer = "yisheng",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "g")
    ),
    Exercise(
        id = "u1_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "再见",
        pinyinPrompt = "zàijiàn",
        audioText = "再见",
        targetWord = "再见",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "i", "a", "n")
    ),
    Exercise(
        id = "u1_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 是 一名 医生",
        pinyinPrompt = "Tā shì yìmíng yīshēng",
        audioText = "他是一名医生。",
        options = listOf(
            ExerciseOption(id = "u1_s6_p1_q6_o1", text = "Dia adalah seorang dokter.", isCorrect = true),
            ExerciseOption(id = "u1_s6_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia adalah seorang dokter."
    ),
    Exercise(
        id = "u1_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "老师 明天 再见 吧",
        pinyinPrompt = "Lǎoshī míngtiān zàijiàn ba",
        audioText = "老师明天再见吧。",
        options = listOf(
            ExerciseOption(id = "u1_s6_p1_q7_o1", text = "Guru, sampai jumpa besok ya.", isCorrect = true),
            ExerciseOption(id = "u1_s6_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Guru, sampai jumpa besok ya."
    ),
    Exercise(
        id = "u1_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dia adalah seorang dokter.\" (arti 医生 = ________)",
        hanziPrompt = "他 是 一名 医生",
        pinyinPrompt = "Tā shì yìmíng yīshēng",
        audioText = "他是一名医生。",
        options = listOf(
            ExerciseOption(id = "u1_s6_p1_q8_o1", text = "dokter", isCorrect = true),
            ExerciseOption(id = "u1_s6_p1_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s6_p1_q8_o4", text = "pelajar", isCorrect = false)
        ),
        correctAnswer = "dokter"
    ),
    Exercise(
        id = "u1_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dia adalah seorang dokter.",
        audioText = "他是一名医生。",
        wordChips = listOf(
            WordChip(id = "u1_s6_p1_q9_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u1_s6_p1_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s6_p1_q9_c3", hanzi = "一名", pinyin = "yìmíng"),
            WordChip(id = "u1_s6_p1_q9_c4", hanzi = "医生", pinyin = "yīshēng")
        ),
        correctOrder = listOf("他", "是", "一名", "医生"),
        correctAnswer = "他是一名医生"
    ),
    Exercise(
        id = "u1_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Guru, sampai jumpa besok ya.",
        audioText = "老师明天再见吧。",
        wordChips = listOf(
            WordChip(id = "u1_s6_p1_q10_c1", hanzi = "老师", pinyin = "Lǎoshī"),
            WordChip(id = "u1_s6_p1_q10_c2", hanzi = "明天", pinyin = "míngtiān"),
            WordChip(id = "u1_s6_p1_q10_c3", hanzi = "再见", pinyin = "zàijiàn"),
            WordChip(id = "u1_s6_p1_q10_c4", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("老师", "明天", "再见", "吧"),
        correctAnswer = "老师明天再见吧"
    )
)

val bab1Stage6Part2Exercises = listOf(
    Exercise(
        id = "u1_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "医生",
        pinyinPrompt = "yīshēng",
        audioText = "医生",
        options = listOf(
            ExerciseOption(id = "u1_s6_p2_q1_o1", text = "dokter", imageRes = R.drawable.art_person_dokter, isCorrect = true),
            ExerciseOption(id = "u1_s6_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "dokter"
    ),
    Exercise(
        id = "u1_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "再见",
        pinyinPrompt = "zàijiàn",
        audioText = "再见",
        options = listOf(
            ExerciseOption(id = "u1_s6_p2_q2_o1", text = "sampai jumpa", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u1_s6_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sampai jumpa"
    ),
    Exercise(
        id = "u1_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u1_s6_p2_mp1", left = "医生", leftPinyin = "yīshēng", right = "dokter"),
            MatchPair(id = "u1_s6_p2_mp2", left = "再见", leftPinyin = "zàijiàn", right = "sampai jumpa"),
            MatchPair(id = "u1_s6_p2_mp3", left = "你好", leftPinyin = "nǐ hǎo", right = "halo"),
            MatchPair(id = "u1_s6_p2_mp4", left = "印度尼西亚", leftPinyin = "Yìndùníxīyà", right = "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "医生",
        pinyinPrompt = "yīshēng",
        audioText = "医生",
        targetWord = "医生",
        correctAnswer = "yisheng",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "g")
    ),
    Exercise(
        id = "u1_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "再见",
        pinyinPrompt = "zàijiàn",
        audioText = "再见",
        targetWord = "再见",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "i", "a", "n")
    ),
    Exercise(
        id = "u1_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 妈妈 不是 老师 是 医生",
        pinyinPrompt = "Wǒ māma búshì lǎoshī shì yīshēng",
        audioText = "我妈妈不是老师是医生。",
        options = listOf(
            ExerciseOption(id = "u1_s6_p2_q6_o1", text = "Ibu saya bukan guru, melainkan dokter.", isCorrect = true),
            ExerciseOption(id = "u1_s6_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ibu saya bukan guru, melainkan dokter."
    ),
    Exercise(
        id = "u1_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "谢谢 医生 今天 辛苦 了 再见",
        pinyinPrompt = "Xièxie yīshēng jīntiān xīnkǔ le zàijiàn",
        audioText = "谢谢医生今天辛苦了再见。",
        options = listOf(
            ExerciseOption(id = "u1_s6_p2_q7_o1", text = "Terima kasih Dokter atas kerja keras hari ini, sampai jumpa.", isCorrect = true),
            ExerciseOption(id = "u1_s6_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Terima kasih Dokter atas kerja keras hari ini, sampai jumpa."
    ),
    Exercise(
        id = "u1_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ibu saya bukan guru, melainkan dokter.\" (arti 医生 = ________)",
        hanziPrompt = "我 妈妈 不是 老师 是 医生",
        pinyinPrompt = "Wǒ māma búshì lǎoshī shì yīshēng",
        audioText = "我妈妈不是老师是医生。",
        options = listOf(
            ExerciseOption(id = "u1_s6_p2_q8_o1", text = "dokter", isCorrect = true),
            ExerciseOption(id = "u1_s6_p2_q8_o2", text = "halo", isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q8_o3", text = "Indonesia", isCorrect = false),
            ExerciseOption(id = "u1_s6_p2_q8_o4", text = "pelajar", isCorrect = false)
        ),
        correctAnswer = "dokter"
    ),
    Exercise(
        id = "u1_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ibu saya bukan guru, melainkan dokter.",
        audioText = "我妈妈不是老师是医生。",
        wordChips = listOf(
            WordChip(id = "u1_s6_p2_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u1_s6_p2_q9_c2", hanzi = "妈妈", pinyin = "māma"),
            WordChip(id = "u1_s6_p2_q9_c3", hanzi = "不是", pinyin = "búshì"),
            WordChip(id = "u1_s6_p2_q9_c4", hanzi = "老师", pinyin = "lǎoshī"),
            WordChip(id = "u1_s6_p2_q9_c5", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u1_s6_p2_q9_c6", hanzi = "医生", pinyin = "yīshēng")
        ),
        correctOrder = listOf("我", "妈妈", "不是", "老师", "是", "医生"),
        correctAnswer = "我妈妈不是老师是医生"
    ),
    Exercise(
        id = "u1_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Terima kasih Dokter atas kerja keras hari ini, sampai jumpa.",
        audioText = "谢谢医生今天辛苦了再见。",
        wordChips = listOf(
            WordChip(id = "u1_s6_p2_q10_c1", hanzi = "谢谢", pinyin = "Xièxie"),
            WordChip(id = "u1_s6_p2_q10_c2", hanzi = "医生", pinyin = "yīshēng"),
            WordChip(id = "u1_s6_p2_q10_c3", hanzi = "今天", pinyin = "jīntiān"),
            WordChip(id = "u1_s6_p2_q10_c4", hanzi = "辛苦", pinyin = "xīnkǔ"),
            WordChip(id = "u1_s6_p2_q10_c5", hanzi = "了", pinyin = "le"),
            WordChip(id = "u1_s6_p2_q10_c6", hanzi = "再见", pinyin = "zàijiàn")
        ),
        correctOrder = listOf("谢谢", "医生", "今天", "辛苦", "了", "再见"),
        correctAnswer = "谢谢医生今天辛苦了再见"
    )
)
