package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 7: Sedang Berlangsung & Sebentar
 * Kosakata: 正在 (zhèngzài), 在 (zài), 一下 (yíxià)
 */

val bab5Stage7Part1Exercises = listOf(
    Exercise(
        id = "u5_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "正在",
        pinyinPrompt = "zhèngzài",
        audioText = "正在",
        options = listOf(
            ExerciseOption(id = "u5_s7_p1_q1_o1", text = "sedang", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u5_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sedang"
    ),
    Exercise(
        id = "u5_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "在",
        pinyinPrompt = "zài",
        audioText = "在",
        options = listOf(
            ExerciseOption(id = "u5_s7_p1_q2_o1", text = "sedang / di", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u5_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sedang / di"
    ),
    Exercise(
        id = "u5_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s7_p1_mp1", left = "正在", leftPinyin = "zhèngzài", right = "sedang"),
            MatchPair(id = "u5_s7_p1_mp2", left = "在", leftPinyin = "zài", right = "sedang / di"),
            MatchPair(id = "u5_s7_p1_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s7_p1_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "正在",
        pinyinPrompt = "zhèngzài",
        audioText = "正在",
        targetWord = "正在",
        correctAnswer = "zhengzai",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "z", "a", "i")
    ),
    Exercise(
        id = "u5_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "在",
        pinyinPrompt = "zài",
        audioText = "在",
        targetWord = "在",
        correctAnswer = "zai",
        keyboardKeys = listOf("z", "a", "i")
    ),
    Exercise(
        id = "u5_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 正在 看 书 呢",
        pinyinPrompt = "Tā zhèngzài kàn shū ne",
        audioText = "他正在看书呢。",
        options = listOf(
            ExerciseOption(id = "u5_s7_p1_q6_o1", text = "Dia sedang membaca buku.", isCorrect = true),
            ExerciseOption(id = "u5_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia sedang membaca buku."
    ),
    Exercise(
        id = "u5_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 稍微 等 一下",
        pinyinPrompt = "Qǐng shāowēi děng yíxià",
        audioText = "请稍微等一下。",
        options = listOf(
            ExerciseOption(id = "u5_s7_p1_q7_o1", text = "Tolong tunggu sebentar.", isCorrect = true),
            ExerciseOption(id = "u5_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong tunggu sebentar."
    ),
    Exercise(
        id = "u5_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dia sedang membaca buku.\" (arti 正在 = ________)",
        hanziPrompt = "他 正在 看 书 呢",
        pinyinPrompt = "Tā zhèngzài kàn shū ne",
        audioText = "他正在看书呢。",
        options = listOf(
            ExerciseOption(id = "u5_s7_p1_q8_o1", text = "sedang", isCorrect = true),
            ExerciseOption(id = "u5_s7_p1_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s7_p1_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "sedang"
    ),
    Exercise(
        id = "u5_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dia sedang membaca buku.",
        audioText = "他正在看书呢。",
        wordChips = listOf(
            WordChip(id = "u5_s7_p1_q9_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u5_s7_p1_q9_c2", hanzi = "正在", pinyin = "zhèngzài"),
            WordChip(id = "u5_s7_p1_q9_c3", hanzi = "看", pinyin = "kàn"),
            WordChip(id = "u5_s7_p1_q9_c4", hanzi = "书", pinyin = "shū"),
            WordChip(id = "u5_s7_p1_q9_c5", hanzi = "呢", pinyin = "ne")
        ),
        correctOrder = listOf("他", "正在", "看", "书", "呢"),
        correctAnswer = "他正在看书呢"
    ),
    Exercise(
        id = "u5_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tolong tunggu sebentar.",
        audioText = "请稍微等一下。",
        wordChips = listOf(
            WordChip(id = "u5_s7_p1_q10_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u5_s7_p1_q10_c2", hanzi = "稍微", pinyin = "shāowēi"),
            WordChip(id = "u5_s7_p1_q10_c3", hanzi = "等", pinyin = "děng"),
            WordChip(id = "u5_s7_p1_q10_c4", hanzi = "一下", pinyin = "yíxià")
        ),
        correctOrder = listOf("请", "稍微", "等", "一下"),
        correctAnswer = "请稍微等一下"
    )
)

val bab5Stage7Part2Exercises = listOf(
    Exercise(
        id = "u5_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "在",
        pinyinPrompt = "zài",
        audioText = "在",
        options = listOf(
            ExerciseOption(id = "u5_s7_p2_q1_o1", text = "sedang / di", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u5_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sedang / di"
    ),
    Exercise(
        id = "u5_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "一下",
        pinyinPrompt = "yíxià",
        audioText = "一下",
        options = listOf(
            ExerciseOption(id = "u5_s7_p2_q2_o1", text = "sebentar / sekali", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u5_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sebentar / sekali"
    ),
    Exercise(
        id = "u5_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u5_s7_p2_mp1", left = "在", leftPinyin = "zài", right = "sedang / di"),
            MatchPair(id = "u5_s7_p2_mp2", left = "一下", leftPinyin = "yíxià", right = "sebentar / sekali"),
            MatchPair(id = "u5_s7_p2_mp3", left = "早上", leftPinyin = "zǎoshang", right = "pagi hari"),
            MatchPair(id = "u5_s7_p2_mp4", left = "早", leftPinyin = "zǎo", right = "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "在",
        pinyinPrompt = "zài",
        audioText = "在",
        targetWord = "在",
        correctAnswer = "zai",
        keyboardKeys = listOf("z", "a", "i")
    ),
    Exercise(
        id = "u5_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "一下",
        pinyinPrompt = "yíxià",
        audioText = "一下",
        targetWord = "一下",
        correctAnswer = "yixia",
        keyboardKeys = listOf("y", "i", "x", "i", "a")
    ),
    Exercise(
        id = "u5_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "妈妈 正在 厨房 里做 晚饭 呢",
        pinyinPrompt = "Māma zhèngzài chúfáng lǐzuò wǎnfàn ne",
        audioText = "妈妈正在厨房里做晚饭呢。",
        options = listOf(
            ExerciseOption(id = "u5_s7_p2_q6_o1", text = "Ibu sedang memasak makan malam di dapur.", isCorrect = true),
            ExerciseOption(id = "u5_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ibu sedang memasak makan malam di dapur."
    ),
    Exercise(
        id = "u5_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我在 听 音乐 你先 坐 一下",
        pinyinPrompt = "Wǒzài tīng yīnyuè nǐxiān zuò yíxià",
        audioText = "我在听音乐你先坐一下。",
        options = listOf(
            ExerciseOption(id = "u5_s7_p2_q7_o1", text = "Saya sedang dengar musik, silakan duduk sebentar.", isCorrect = true),
            ExerciseOption(id = "u5_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sedang dengar musik, silakan duduk sebentar."
    ),
    Exercise(
        id = "u5_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ibu sedang memasak makan malam di dapur.\" (arti 在 = ________)",
        hanziPrompt = "妈妈 正在 厨房 里做 晚饭 呢",
        pinyinPrompt = "Māma zhèngzài chúfáng lǐzuò wǎnfàn ne",
        audioText = "妈妈正在厨房里做晚饭呢。",
        options = listOf(
            ExerciseOption(id = "u5_s7_p2_q8_o1", text = "sedang", isCorrect = true),
            ExerciseOption(id = "u5_s7_p2_q8_o2", text = "pagi hari", isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q8_o3", text = "pagi", isCorrect = false),
            ExerciseOption(id = "u5_s7_p2_q8_o4", text = "pagi menjelang siang", isCorrect = false)
        ),
        correctAnswer = "sedang"
    ),
    Exercise(
        id = "u5_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ibu sedang memasak makan malam di dapur.",
        audioText = "妈妈正在厨房里做晚饭呢。",
        wordChips = listOf(
            WordChip(id = "u5_s7_p2_q9_c1", hanzi = "妈妈", pinyin = "Māma"),
            WordChip(id = "u5_s7_p2_q9_c2", hanzi = "正在", pinyin = "zhèngzài"),
            WordChip(id = "u5_s7_p2_q9_c3", hanzi = "厨房", pinyin = "chúfáng"),
            WordChip(id = "u5_s7_p2_q9_c4", hanzi = "里做", pinyin = "lǐzuò"),
            WordChip(id = "u5_s7_p2_q9_c5", hanzi = "晚饭", pinyin = "wǎnfàn"),
            WordChip(id = "u5_s7_p2_q9_c6", hanzi = "呢", pinyin = "ne")
        ),
        correctOrder = listOf("妈妈", "正在", "厨房", "里做", "晚饭", "呢"),
        correctAnswer = "妈妈正在厨房里做晚饭呢"
    ),
    Exercise(
        id = "u5_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya sedang dengar musik, silakan duduk sebentar.",
        audioText = "我在听音乐你先坐一下。",
        wordChips = listOf(
            WordChip(id = "u5_s7_p2_q10_c1", hanzi = "我在", pinyin = "Wǒzài"),
            WordChip(id = "u5_s7_p2_q10_c2", hanzi = "听", pinyin = "tīng"),
            WordChip(id = "u5_s7_p2_q10_c3", hanzi = "音乐", pinyin = "yīnyuè"),
            WordChip(id = "u5_s7_p2_q10_c4", hanzi = "你先", pinyin = "nǐxiān"),
            WordChip(id = "u5_s7_p2_q10_c5", hanzi = "坐", pinyin = "zuò"),
            WordChip(id = "u5_s7_p2_q10_c6", hanzi = "一下", pinyin = "yíxià")
        ),
        correctOrder = listOf("我在", "听", "音乐", "你先", "坐", "一下"),
        correctAnswer = "我在听音乐你先坐一下"
    )
)
