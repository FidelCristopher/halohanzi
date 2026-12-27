package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 8: Tahu & Merasa
 * Kosakata: 知道 (zhīdào), 觉得 (juéde)
 */

val bab15Stage8Part1Exercises = listOf(
    Exercise(
        id = "u15_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "知道",
        pinyinPrompt = "zhīdào",
        audioText = "知道",
        options = listOf(
            ExerciseOption(id = "u15_s8_p1_q1_o1", text = "tahu / mengetahui", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u15_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahu / mengetahui"
    ),
    Exercise(
        id = "u15_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "觉得",
        pinyinPrompt = "juéde",
        audioText = "觉得",
        options = listOf(
            ExerciseOption(id = "u15_s8_p1_q2_o1", text = "merasa / berpendapat", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u15_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "merasa / berpendapat"
    ),
    Exercise(
        id = "u15_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s8_p1_mp1", left = "知道", leftPinyin = "zhīdào", right = "tahu / mengetahui"),
            MatchPair(id = "u15_s8_p1_mp2", left = "觉得", leftPinyin = "juéde", right = "merasa / berpendapat"),
            MatchPair(id = "u15_s8_p1_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s8_p1_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "知道",
        pinyinPrompt = "zhīdào",
        audioText = "知道",
        targetWord = "知道",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o")
    ),
    Exercise(
        id = "u15_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "觉得",
        pinyinPrompt = "juéde",
        audioText = "觉得",
        targetWord = "觉得",
        correctAnswer = "juede",
        keyboardKeys = listOf("j", "u", "e", "d", "e")
    ),
    Exercise(
        id = "u15_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 知道 那个 地方",
        pinyinPrompt = "Wǒ zhīdào nàge dìfang",
        audioText = "我知道那个地方。",
        options = listOf(
            ExerciseOption(id = "u15_s8_p1_q6_o1", text = "Saya tahu tempat itu.", isCorrect = true),
            ExerciseOption(id = "u15_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya tahu tempat itu."
    ),
    Exercise(
        id = "u15_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 觉得 很 好听",
        pinyinPrompt = "Wǒ juéde hěn hǎotīng",
        audioText = "我觉得很好听。",
        options = listOf(
            ExerciseOption(id = "u15_s8_p1_q7_o1", text = "Saya rasa sangat enak didengar.", isCorrect = true),
            ExerciseOption(id = "u15_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya rasa sangat enak didengar."
    ),
    Exercise(
        id = "u15_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya tahu tempat itu.\" (arti 知道 = ________)",
        hanziPrompt = "我 知道 那个 地方",
        pinyinPrompt = "Wǒ zhīdào nàge dìfang",
        audioText = "我知道那个地方。",
        options = listOf(
            ExerciseOption(id = "u15_s8_p1_q8_o1", text = "tahu", isCorrect = true),
            ExerciseOption(id = "u15_s8_p1_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s8_p1_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "tahu"
    ),
    Exercise(
        id = "u15_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya tahu tempat itu.",
        audioText = "我知道那个地方。",
        wordChips = listOf(
            WordChip(id = "u15_s8_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u15_s8_p1_q9_c2", hanzi = "知道", pinyin = "zhīdào"),
            WordChip(id = "u15_s8_p1_q9_c3", hanzi = "那个", pinyin = "nàge"),
            WordChip(id = "u15_s8_p1_q9_c4", hanzi = "地方", pinyin = "dìfang")
        ),
        correctOrder = listOf("我", "知道", "那个", "地方"),
        correctAnswer = "我知道那个地方"
    ),
    Exercise(
        id = "u15_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya rasa sangat enak didengar.",
        audioText = "我觉得很好听。",
        wordChips = listOf(
            WordChip(id = "u15_s8_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u15_s8_p1_q10_c2", hanzi = "觉得", pinyin = "juéde"),
            WordChip(id = "u15_s8_p1_q10_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u15_s8_p1_q10_c4", hanzi = "好听", pinyin = "hǎotīng")
        ),
        correctOrder = listOf("我", "觉得", "很", "好听"),
        correctAnswer = "我觉得很好听"
    )
)

val bab15Stage8Part2Exercises = listOf(
    Exercise(
        id = "u15_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "知道",
        pinyinPrompt = "zhīdào",
        audioText = "知道",
        options = listOf(
            ExerciseOption(id = "u15_s8_p2_q1_o1", text = "tahu / mengetahui", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u15_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "tahu / mengetahui"
    ),
    Exercise(
        id = "u15_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "觉得",
        pinyinPrompt = "juéde",
        audioText = "觉得",
        options = listOf(
            ExerciseOption(id = "u15_s8_p2_q2_o1", text = "merasa / berpendapat", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u15_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "merasa / berpendapat"
    ),
    Exercise(
        id = "u15_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s8_p2_mp1", left = "知道", leftPinyin = "zhīdào", right = "tahu / mengetahui"),
            MatchPair(id = "u15_s8_p2_mp2", left = "觉得", leftPinyin = "juéde", right = "merasa / berpendapat"),
            MatchPair(id = "u15_s8_p2_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s8_p2_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "知道",
        pinyinPrompt = "zhīdào",
        audioText = "知道",
        targetWord = "知道",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o")
    ),
    Exercise(
        id = "u15_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "觉得",
        pinyinPrompt = "juéde",
        audioText = "觉得",
        targetWord = "觉得",
        correctAnswer = "juede",
        keyboardKeys = listOf("j", "u", "e", "d", "e")
    ),
    Exercise(
        id = "u15_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你知道 附近 哪儿 有 书店 吗",
        pinyinPrompt = "Nǐzhīdào fùjìn nǎr yǒu shūdiàn ma",
        audioText = "你知道附近哪儿有书店吗。",
        options = listOf(
            ExerciseOption(id = "u15_s8_p2_q6_o1", text = "Apakah kamu tahu di dekat sini mana ada toko buku?", isCorrect = true),
            ExerciseOption(id = "u15_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Apakah kamu tahu di dekat sini mana ada toko buku?"
    ),
    Exercise(
        id = "u15_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我觉得 每天 练 对话 非常 有用",
        pinyinPrompt = "Wǒjuéde měitiān liàn duìhuà fēicháng yǒuyòng",
        audioText = "我觉得每天练对话非常有用。",
        options = listOf(
            ExerciseOption(id = "u15_s8_p2_q7_o1", text = "Menurut saya berlatih percakapan setiap hari sangat berguna.", isCorrect = true),
            ExerciseOption(id = "u15_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Menurut saya berlatih percakapan setiap hari sangat berguna."
    ),
    Exercise(
        id = "u15_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Apakah kamu tahu di dekat sini mana ada toko buku?\" (arti 知道 = ________)",
        hanziPrompt = "你知道 附近 哪儿 有 书店 吗",
        pinyinPrompt = "Nǐzhīdào fùjìn nǎr yǒu shūdiàn ma",
        audioText = "你知道附近哪儿有书店吗。",
        options = listOf(
            ExerciseOption(id = "u15_s8_p2_q8_o1", text = "tahu", isCorrect = true),
            ExerciseOption(id = "u15_s8_p2_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s8_p2_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "tahu"
    ),
    Exercise(
        id = "u15_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Apakah kamu tahu di dekat sini mana ada toko buku?",
        audioText = "你知道附近哪儿有书店吗。",
        wordChips = listOf(
            WordChip(id = "u15_s8_p2_q9_c1", hanzi = "你知道", pinyin = "Nǐzhīdào"),
            WordChip(id = "u15_s8_p2_q9_c2", hanzi = "附近", pinyin = "fùjìn"),
            WordChip(id = "u15_s8_p2_q9_c3", hanzi = "哪儿", pinyin = "nǎr"),
            WordChip(id = "u15_s8_p2_q9_c4", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u15_s8_p2_q9_c5", hanzi = "书店", pinyin = "shūdiàn"),
            WordChip(id = "u15_s8_p2_q9_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("你知道", "附近", "哪儿", "有", "书店", "吗"),
        correctAnswer = "你知道附近哪儿有书店吗"
    ),
    Exercise(
        id = "u15_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Menurut saya berlatih percakapan setiap hari sangat berguna.",
        audioText = "我觉得每天练对话非常有用。",
        wordChips = listOf(
            WordChip(id = "u15_s8_p2_q10_c1", hanzi = "我觉得", pinyin = "Wǒjuéde"),
            WordChip(id = "u15_s8_p2_q10_c2", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u15_s8_p2_q10_c3", hanzi = "练", pinyin = "liàn"),
            WordChip(id = "u15_s8_p2_q10_c4", hanzi = "对话", pinyin = "duìhuà"),
            WordChip(id = "u15_s8_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u15_s8_p2_q10_c6", hanzi = "有用", pinyin = "yǒuyòng")
        ),
        correctOrder = listOf("我觉得", "每天", "练", "对话", "非常", "有用"),
        correctAnswer = "我觉得每天练对话非常有用"
    )
)
