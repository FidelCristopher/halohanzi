package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 1: Suka & Cinta
 * Kosakata: 喜欢 (xǐhuan), 爱 (ài)
 */

val bab14Stage1Part1Exercises = listOf(
    Exercise(
        id = "u14_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "喜欢",
        pinyinPrompt = "xǐhuan",
        audioText = "喜欢",
        options = listOf(
            ExerciseOption(id = "u14_s1_p1_q1_o1", text = "suka", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u14_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "suka"
    ),
    Exercise(
        id = "u14_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "爱",
        pinyinPrompt = "ài",
        audioText = "爱",
        options = listOf(
            ExerciseOption(id = "u14_s1_p1_q2_o1", text = "cinta / gemar", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u14_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "cinta / gemar"
    ),
    Exercise(
        id = "u14_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s1_p1_mp1", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s1_p1_mp2", left = "爱", leftPinyin = "ài", right = "cinta / gemar"),
            MatchPair(id = "u14_s1_p1_mp3", left = "玩", leftPinyin = "wán", right = "bermain / jalan-jalan"),
            MatchPair(id = "u14_s1_p1_mp4", left = "好玩儿", leftPinyin = "hǎowánr", right = "seru / menyenangkan")
        )
    ),
    Exercise(
        id = "u14_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "喜欢",
        pinyinPrompt = "xǐhuan",
        audioText = "喜欢",
        targetWord = "喜欢",
        correctAnswer = "xihuan",
        keyboardKeys = listOf("x", "i", "h", "u", "a", "n")
    ),
    Exercise(
        id = "u14_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "爱",
        pinyinPrompt = "ài",
        audioText = "爱",
        targetWord = "爱",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i")
    ),
    Exercise(
        id = "u14_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 喜欢 喝 咖啡",
        pinyinPrompt = "Wǒ xǐhuan hē kāfēi",
        audioText = "我喜欢喝咖啡。",
        options = listOf(
            ExerciseOption(id = "u14_s1_p1_q6_o1", text = "Saya suka minum kopi.", isCorrect = true),
            ExerciseOption(id = "u14_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya suka minum kopi."
    ),
    Exercise(
        id = "u14_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 爱 我 的 家人",
        pinyinPrompt = "Wǒ ài wǒ de jiārén",
        audioText = "我爱我的家人。",
        options = listOf(
            ExerciseOption(id = "u14_s1_p1_q7_o1", text = "Saya menyayangi keluarga saya.", isCorrect = true),
            ExerciseOption(id = "u14_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya menyayangi keluarga saya."
    ),
    Exercise(
        id = "u14_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya suka minum kopi.\" (arti 喜欢 = ________)",
        hanziPrompt = "我 喜欢 喝 咖啡",
        pinyinPrompt = "Wǒ xǐhuan hē kāfēi",
        audioText = "我喜欢喝咖啡。",
        options = listOf(
            ExerciseOption(id = "u14_s1_p1_q8_o1", text = "suka", isCorrect = true),
            ExerciseOption(id = "u14_s1_p1_q8_o2", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q8_o3", text = "bermain", isCorrect = false),
            ExerciseOption(id = "u14_s1_p1_q8_o4", text = "seru", isCorrect = false)
        ),
        correctAnswer = "suka"
    ),
    Exercise(
        id = "u14_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya suka minum kopi.",
        audioText = "我喜欢喝咖啡。",
        wordChips = listOf(
            WordChip(id = "u14_s1_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u14_s1_p1_q9_c2", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u14_s1_p1_q9_c3", hanzi = "喝", pinyin = "hē"),
            WordChip(id = "u14_s1_p1_q9_c4", hanzi = "咖啡", pinyin = "kāfēi")
        ),
        correctOrder = listOf("我", "喜欢", "喝", "咖啡"),
        correctAnswer = "我喜欢喝咖啡"
    ),
    Exercise(
        id = "u14_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya menyayangi keluarga saya.",
        audioText = "我爱我的家人。",
        wordChips = listOf(
            WordChip(id = "u14_s1_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u14_s1_p1_q10_c2", hanzi = "爱", pinyin = "ài"),
            WordChip(id = "u14_s1_p1_q10_c3", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u14_s1_p1_q10_c4", hanzi = "的", pinyin = "de"),
            WordChip(id = "u14_s1_p1_q10_c5", hanzi = "家人", pinyin = "jiārén")
        ),
        correctOrder = listOf("我", "爱", "我", "的", "家人"),
        correctAnswer = "我爱我的家人"
    )
)

val bab14Stage1Part2Exercises = listOf(
    Exercise(
        id = "u14_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "喜欢",
        pinyinPrompt = "xǐhuan",
        audioText = "喜欢",
        options = listOf(
            ExerciseOption(id = "u14_s1_p2_q1_o1", text = "suka", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u14_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "suka"
    ),
    Exercise(
        id = "u14_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "爱",
        pinyinPrompt = "ài",
        audioText = "爱",
        options = listOf(
            ExerciseOption(id = "u14_s1_p2_q2_o1", text = "cinta / gemar", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u14_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "cinta / gemar"
    ),
    Exercise(
        id = "u14_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s1_p2_mp1", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s1_p2_mp2", left = "爱", leftPinyin = "ài", right = "cinta / gemar"),
            MatchPair(id = "u14_s1_p2_mp3", left = "玩", leftPinyin = "wán", right = "bermain / jalan-jalan"),
            MatchPair(id = "u14_s1_p2_mp4", left = "好玩儿", leftPinyin = "hǎowánr", right = "seru / menyenangkan")
        )
    ),
    Exercise(
        id = "u14_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "喜欢",
        pinyinPrompt = "xǐhuan",
        audioText = "喜欢",
        targetWord = "喜欢",
        correctAnswer = "xihuan",
        keyboardKeys = listOf("x", "i", "h", "u", "a", "n")
    ),
    Exercise(
        id = "u14_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "爱",
        pinyinPrompt = "ài",
        audioText = "爱",
        targetWord = "爱",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i")
    ),
    Exercise(
        id = "u14_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末我 喜欢 在家 听 音乐 看书",
        pinyinPrompt = "Zhōumòwǒ xǐhuan zàijiā tīng yīnyuè kànshū",
        audioText = "周末我喜欢在家听音乐看书。",
        options = listOf(
            ExerciseOption(id = "u14_s1_p2_q6_o1", text = "Akhir pekan saya suka dengar musik dan baca buku di rumah.", isCorrect = true),
            ExerciseOption(id = "u14_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan saya suka dengar musik dan baca buku di rumah."
    ),
    Exercise(
        id = "u14_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "爷爷 很爱 喝茶 每天 早上都 泡茶",
        pinyinPrompt = "Yéye hěnài hēchá měitiān zǎoshangdōu pàochá",
        audioText = "爷爷很爱喝茶每天早上都泡茶。",
        options = listOf(
            ExerciseOption(id = "u14_s1_p2_q7_o1", text = "Kakek sangat gemar minum teh, setiap pagi selalu menyeduh teh.", isCorrect = true),
            ExerciseOption(id = "u14_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakek sangat gemar minum teh, setiap pagi selalu menyeduh teh."
    ),
    Exercise(
        id = "u14_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Akhir pekan saya suka dengar musik dan baca buku di rumah.\" (arti 喜欢 = ________)",
        hanziPrompt = "周末我 喜欢 在家 听 音乐 看书",
        pinyinPrompt = "Zhōumòwǒ xǐhuan zàijiā tīng yīnyuè kànshū",
        audioText = "周末我喜欢在家听音乐看书。",
        options = listOf(
            ExerciseOption(id = "u14_s1_p2_q8_o1", text = "suka", isCorrect = true),
            ExerciseOption(id = "u14_s1_p2_q8_o2", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q8_o3", text = "bermain", isCorrect = false),
            ExerciseOption(id = "u14_s1_p2_q8_o4", text = "seru", isCorrect = false)
        ),
        correctAnswer = "suka"
    ),
    Exercise(
        id = "u14_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Akhir pekan saya suka dengar musik dan baca buku di rumah.",
        audioText = "周末我喜欢在家听音乐看书。",
        wordChips = listOf(
            WordChip(id = "u14_s1_p2_q9_c1", hanzi = "周末我", pinyin = "Zhōumòwǒ"),
            WordChip(id = "u14_s1_p2_q9_c2", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u14_s1_p2_q9_c3", hanzi = "在家", pinyin = "zàijiā"),
            WordChip(id = "u14_s1_p2_q9_c4", hanzi = "听", pinyin = "tīng"),
            WordChip(id = "u14_s1_p2_q9_c5", hanzi = "音乐", pinyin = "yīnyuè"),
            WordChip(id = "u14_s1_p2_q9_c6", hanzi = "看书", pinyin = "kànshū")
        ),
        correctOrder = listOf("周末我", "喜欢", "在家", "听", "音乐", "看书"),
        correctAnswer = "周末我喜欢在家听音乐看书"
    ),
    Exercise(
        id = "u14_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kakek sangat gemar minum teh, setiap pagi selalu menyeduh teh.",
        audioText = "爷爷很爱喝茶每天早上都泡茶。",
        wordChips = listOf(
            WordChip(id = "u14_s1_p2_q10_c1", hanzi = "爷爷", pinyin = "Yéye"),
            WordChip(id = "u14_s1_p2_q10_c2", hanzi = "很爱", pinyin = "hěnài"),
            WordChip(id = "u14_s1_p2_q10_c3", hanzi = "喝茶", pinyin = "hēchá"),
            WordChip(id = "u14_s1_p2_q10_c4", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u14_s1_p2_q10_c5", hanzi = "早上都", pinyin = "zǎoshangdōu"),
            WordChip(id = "u14_s1_p2_q10_c6", hanzi = "泡茶", pinyin = "pàochá")
        ),
        correctOrder = listOf("爷爷", "很爱", "喝茶", "每天", "早上都", "泡茶"),
        correctAnswer = "爷爷很爱喝茶每天早上都泡茶"
    )
)
