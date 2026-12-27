package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 1: Hari Ini, Besok & Kemarin
 * Kosakata: 今天 (jīntiān), 明天 (míngtiān), 昨天 (zuótiān)
 */

val bab4Stage1Part1Exercises = listOf(
    Exercise(
        id = "u4_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "今天",
        pinyinPrompt = "jīntiān",
        audioText = "今天",
        options = listOf(
            ExerciseOption(id = "u4_s1_p1_q1_o1", text = "hari ini", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "hari ini"
    ),
    Exercise(
        id = "u4_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "明天",
        pinyinPrompt = "míngtiān",
        audioText = "明天",
        options = listOf(
            ExerciseOption(id = "u4_s1_p1_q2_o1", text = "besok", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "besok"
    ),
    Exercise(
        id = "u4_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s1_p1_mp1", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s1_p1_mp2", left = "明天", leftPinyin = "míngtiān", right = "besok"),
            MatchPair(id = "u4_s1_p1_mp3", left = "昨天", leftPinyin = "zuótiān", right = "kemarin"),
            MatchPair(id = "u4_s1_p1_mp4", left = "星期", leftPinyin = "xīngqī", right = "pekan / hari")
        )
    ),
    Exercise(
        id = "u4_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "今天",
        pinyinPrompt = "jīntiān",
        audioText = "今天",
        targetWord = "今天",
        correctAnswer = "jintian",
        keyboardKeys = listOf("j", "i", "n", "t", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "明天",
        pinyinPrompt = "míngtiān",
        audioText = "明天",
        targetWord = "明天",
        correctAnswer = "mingtian",
        keyboardKeys = listOf("m", "i", "n", "g", "t", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 天气 真 好",
        pinyinPrompt = "Jīntiān tiānqì zhēn hǎo",
        audioText = "今天天气真好。",
        options = listOf(
            ExerciseOption(id = "u4_s1_p1_q6_o1", text = "Cuaca hari ini benar-benar cerah.", isCorrect = true),
            ExerciseOption(id = "u4_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Cuaca hari ini benar-benar cerah."
    ),
    Exercise(
        id = "u4_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "明天 我 去 学校",
        pinyinPrompt = "Míngtiān wǒ qù xuéxiào",
        audioText = "明天我去学校。",
        options = listOf(
            ExerciseOption(id = "u4_s1_p1_q7_o1", text = "Besok saya pergi ke sekolah.", isCorrect = true),
            ExerciseOption(id = "u4_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Besok saya pergi ke sekolah."
    ),
    Exercise(
        id = "u4_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Cuaca hari ini benar-benar cerah.\" (arti 今天 = ________)",
        hanziPrompt = "今天 天气 真 好",
        pinyinPrompt = "Jīntiān tiānqì zhēn hǎo",
        audioText = "今天天气真好。",
        options = listOf(
            ExerciseOption(id = "u4_s1_p1_q8_o1", text = "hari ini", isCorrect = true),
            ExerciseOption(id = "u4_s1_p1_q8_o2", text = "besok", isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q8_o3", text = "kemarin", isCorrect = false),
            ExerciseOption(id = "u4_s1_p1_q8_o4", text = "pekan", isCorrect = false)
        ),
        correctAnswer = "hari ini"
    ),
    Exercise(
        id = "u4_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Cuaca hari ini benar-benar cerah.",
        audioText = "今天天气真好。",
        wordChips = listOf(
            WordChip(id = "u4_s1_p1_q9_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u4_s1_p1_q9_c2", hanzi = "天气", pinyin = "tiānqì"),
            WordChip(id = "u4_s1_p1_q9_c3", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u4_s1_p1_q9_c4", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("今天", "天气", "真", "好"),
        correctAnswer = "今天天气真好"
    ),
    Exercise(
        id = "u4_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Besok saya pergi ke sekolah.",
        audioText = "明天我去学校。",
        wordChips = listOf(
            WordChip(id = "u4_s1_p1_q10_c1", hanzi = "明天", pinyin = "Míngtiān"),
            WordChip(id = "u4_s1_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u4_s1_p1_q10_c3", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u4_s1_p1_q10_c4", hanzi = "学校", pinyin = "xuéxiào")
        ),
        correctOrder = listOf("明天", "我", "去", "学校"),
        correctAnswer = "明天我去学校"
    )
)

val bab4Stage1Part2Exercises = listOf(
    Exercise(
        id = "u4_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "明天",
        pinyinPrompt = "míngtiān",
        audioText = "明天",
        options = listOf(
            ExerciseOption(id = "u4_s1_p2_q1_o1", text = "besok", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "besok"
    ),
    Exercise(
        id = "u4_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "昨天",
        pinyinPrompt = "zuótiān",
        audioText = "昨天",
        options = listOf(
            ExerciseOption(id = "u4_s1_p2_q2_o1", text = "kemarin", imageRes = R.drawable.art_cal_today, isCorrect = true),
            ExerciseOption(id = "u4_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "kemarin"
    ),
    Exercise(
        id = "u4_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u4_s1_p2_mp1", left = "明天", leftPinyin = "míngtiān", right = "besok"),
            MatchPair(id = "u4_s1_p2_mp2", left = "昨天", leftPinyin = "zuótiān", right = "kemarin"),
            MatchPair(id = "u4_s1_p2_mp3", left = "今天", leftPinyin = "jīntiān", right = "hari ini"),
            MatchPair(id = "u4_s1_p2_mp4", left = "星期", leftPinyin = "xīngqī", right = "pekan / hari")
        )
    ),
    Exercise(
        id = "u4_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "明天",
        pinyinPrompt = "míngtiān",
        audioText = "明天",
        targetWord = "明天",
        correctAnswer = "mingtian",
        keyboardKeys = listOf("m", "i", "n", "g", "t", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "昨天",
        pinyinPrompt = "zuótiān",
        audioText = "昨天",
        targetWord = "昨天",
        correctAnswer = "zuotian",
        keyboardKeys = listOf("z", "u", "o", "t", "i", "a", "n")
    ),
    Exercise(
        id = "u4_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "昨天 我在 家 看 了 电影",
        pinyinPrompt = "Zuótiān wǒzài jiā kàn le diànyǐng",
        audioText = "昨天我在家看了电影。",
        options = listOf(
            ExerciseOption(id = "u4_s1_p2_q6_o1", text = "Kemarin saya menonton film di rumah.", isCorrect = true),
            ExerciseOption(id = "u4_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kemarin saya menonton film di rumah."
    ),
    Exercise(
        id = "u4_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 很忙 明天 我们 再 聊",
        pinyinPrompt = "Jīntiān hěnmáng míngtiān wǒmen zài liáo",
        audioText = "今天很忙明天我们再聊。",
        options = listOf(
            ExerciseOption(id = "u4_s1_p2_q7_o1", text = "Hari ini sangat sibuk, besok kita ngobrol lagi.", isCorrect = true),
            ExerciseOption(id = "u4_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini sangat sibuk, besok kita ngobrol lagi."
    ),
    Exercise(
        id = "u4_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kemarin saya menonton film di rumah.\" (arti 明天 = ________)",
        hanziPrompt = "昨天 我在 家 看 了 电影",
        pinyinPrompt = "Zuótiān wǒzài jiā kàn le diànyǐng",
        audioText = "昨天我在家看了电影。",
        options = listOf(
            ExerciseOption(id = "u4_s1_p2_q8_o1", text = "besok", isCorrect = true),
            ExerciseOption(id = "u4_s1_p2_q8_o2", text = "hari ini", isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q8_o3", text = "kemarin", isCorrect = false),
            ExerciseOption(id = "u4_s1_p2_q8_o4", text = "pekan", isCorrect = false)
        ),
        correctAnswer = "besok"
    ),
    Exercise(
        id = "u4_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kemarin saya menonton film di rumah.",
        audioText = "昨天我在家看了电影。",
        wordChips = listOf(
            WordChip(id = "u4_s1_p2_q9_c1", hanzi = "昨天", pinyin = "Zuótiān"),
            WordChip(id = "u4_s1_p2_q9_c2", hanzi = "我在", pinyin = "wǒzài"),
            WordChip(id = "u4_s1_p2_q9_c3", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u4_s1_p2_q9_c4", hanzi = "看", pinyin = "kàn"),
            WordChip(id = "u4_s1_p2_q9_c5", hanzi = "了", pinyin = "le"),
            WordChip(id = "u4_s1_p2_q9_c6", hanzi = "电影", pinyin = "diànyǐng")
        ),
        correctOrder = listOf("昨天", "我在", "家", "看", "了", "电影"),
        correctAnswer = "昨天我在家看了电影"
    ),
    Exercise(
        id = "u4_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari ini sangat sibuk, besok kita ngobrol lagi.",
        audioText = "今天很忙明天我们再聊。",
        wordChips = listOf(
            WordChip(id = "u4_s1_p2_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u4_s1_p2_q10_c2", hanzi = "很忙", pinyin = "hěnmáng"),
            WordChip(id = "u4_s1_p2_q10_c3", hanzi = "明天", pinyin = "míngtiān"),
            WordChip(id = "u4_s1_p2_q10_c4", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u4_s1_p2_q10_c5", hanzi = "再", pinyin = "zài"),
            WordChip(id = "u4_s1_p2_q10_c6", hanzi = "聊", pinyin = "liáo")
        ),
        correctOrder = listOf("今天", "很忙", "明天", "我们", "再", "聊"),
        correctAnswer = "今天很忙明天我们再聊"
    )
)
