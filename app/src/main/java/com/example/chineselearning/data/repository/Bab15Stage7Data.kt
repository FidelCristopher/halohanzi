package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 7: Mengenal & Senang
 * Kosakata: 认识 (rènshi), 高兴 (gāoxìng)
 */

val bab15Stage7Part1Exercises = listOf(
    Exercise(
        id = "u15_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "认识",
        pinyinPrompt = "rènshi",
        audioText = "认识",
        options = listOf(
            ExerciseOption(id = "u15_s7_p1_q1_o1", text = "mengenal", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u15_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mengenal"
    ),
    Exercise(
        id = "u15_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "高兴",
        pinyinPrompt = "gāoxìng",
        audioText = "高兴",
        options = listOf(
            ExerciseOption(id = "u15_s7_p1_q2_o1", text = "senang / gembira", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u15_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "senang / gembira"
    ),
    Exercise(
        id = "u15_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s7_p1_mp1", left = "认识", leftPinyin = "rènshi", right = "mengenal"),
            MatchPair(id = "u15_s7_p1_mp2", left = "高兴", leftPinyin = "gāoxìng", right = "senang / gembira"),
            MatchPair(id = "u15_s7_p1_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s7_p1_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "认识",
        pinyinPrompt = "rènshi",
        audioText = "认识",
        targetWord = "认识",
        correctAnswer = "renshi",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "i")
    ),
    Exercise(
        id = "u15_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "高兴",
        pinyinPrompt = "gāoxìng",
        audioText = "高兴",
        targetWord = "高兴",
        correctAnswer = "gaoxing",
        keyboardKeys = listOf("g", "a", "o", "x", "i", "n", "g")
    ),
    Exercise(
        id = "u15_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "很 高兴 认识 你",
        pinyinPrompt = "Hěn gāoxìng rènshi nǐ",
        audioText = "很高兴认识你。",
        options = listOf(
            ExerciseOption(id = "u15_s7_p1_q6_o1", text = "Senang sekali berkenalan denganmu.", isCorrect = true),
            ExerciseOption(id = "u15_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Senang sekali berkenalan denganmu."
    ),
    Exercise(
        id = "u15_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 我 非常 高兴",
        pinyinPrompt = "Jīntiān wǒ fēicháng gāoxìng",
        audioText = "今天我非常高兴。",
        options = listOf(
            ExerciseOption(id = "u15_s7_p1_q7_o1", text = "Hari ini saya sangat senang.", isCorrect = true),
            ExerciseOption(id = "u15_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Hari ini saya sangat senang."
    ),
    Exercise(
        id = "u15_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Senang sekali berkenalan denganmu.\" (arti 认识 = ________)",
        hanziPrompt = "很 高兴 认识 你",
        pinyinPrompt = "Hěn gāoxìng rènshi nǐ",
        audioText = "很高兴认识你。",
        options = listOf(
            ExerciseOption(id = "u15_s7_p1_q8_o1", text = "mengenal", isCorrect = true),
            ExerciseOption(id = "u15_s7_p1_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s7_p1_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "mengenal"
    ),
    Exercise(
        id = "u15_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Senang sekali berkenalan denganmu.",
        audioText = "很高兴认识你。",
        wordChips = listOf(
            WordChip(id = "u15_s7_p1_q9_c1", hanzi = "很", pinyin = "Hěn"),
            WordChip(id = "u15_s7_p1_q9_c2", hanzi = "高兴", pinyin = "gāoxìng"),
            WordChip(id = "u15_s7_p1_q9_c3", hanzi = "认识", pinyin = "rènshi"),
            WordChip(id = "u15_s7_p1_q9_c4", hanzi = "你", pinyin = "nǐ")
        ),
        correctOrder = listOf("很", "高兴", "认识", "你"),
        correctAnswer = "很高兴认识你"
    ),
    Exercise(
        id = "u15_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Hari ini saya sangat senang.",
        audioText = "今天我非常高兴。",
        wordChips = listOf(
            WordChip(id = "u15_s7_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u15_s7_p1_q10_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u15_s7_p1_q10_c3", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u15_s7_p1_q10_c4", hanzi = "高兴", pinyin = "gāoxìng")
        ),
        correctOrder = listOf("今天", "我", "非常", "高兴"),
        correctAnswer = "今天我非常高兴"
    )
)

val bab15Stage7Part2Exercises = listOf(
    Exercise(
        id = "u15_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "认识",
        pinyinPrompt = "rènshi",
        audioText = "认识",
        options = listOf(
            ExerciseOption(id = "u15_s7_p2_q1_o1", text = "mengenal", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u15_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mengenal"
    ),
    Exercise(
        id = "u15_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "高兴",
        pinyinPrompt = "gāoxìng",
        audioText = "高兴",
        options = listOf(
            ExerciseOption(id = "u15_s7_p2_q2_o1", text = "senang / gembira", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u15_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "senang / gembira"
    ),
    Exercise(
        id = "u15_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s7_p2_mp1", left = "认识", leftPinyin = "rènshi", right = "mengenal"),
            MatchPair(id = "u15_s7_p2_mp2", left = "高兴", leftPinyin = "gāoxìng", right = "senang / gembira"),
            MatchPair(id = "u15_s7_p2_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s7_p2_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "认识",
        pinyinPrompt = "rènshi",
        audioText = "认识",
        targetWord = "认识",
        correctAnswer = "renshi",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "i")
    ),
    Exercise(
        id = "u15_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "高兴",
        pinyinPrompt = "gāoxìng",
        audioText = "高兴",
        targetWord = "高兴",
        correctAnswer = "gaoxing",
        keyboardKeys = listOf("g", "a", "o", "x", "i", "n", "g")
    ),
    Exercise(
        id = "u15_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我认识 这位 友善 的 中国 朋友",
        pinyinPrompt = "Wǒrènshi zhèwèi yǒushàn de Zhōngguó péngyou",
        audioText = "我认识这位友善的中国朋友。",
        options = listOf(
            ExerciseOption(id = "u15_s7_p2_q6_o1", text = "Saya mengenal teman Tiongkok yang ramah ini.", isCorrect = true),
            ExerciseOption(id = "u15_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya mengenal teman Tiongkok yang ramah ini."
    ),
    Exercise(
        id = "u15_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "收到 朋友 的 礼物 她 高兴极了",
        pinyinPrompt = "Shōudào péngyou de lǐwù tā gāoxìngjíle",
        audioText = "收到朋友的礼物她高兴极了。",
        options = listOf(
            ExerciseOption(id = "u15_s7_p2_q7_o1", text = "Menerima hadiah dari teman, ia senang sekali.", isCorrect = true),
            ExerciseOption(id = "u15_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Menerima hadiah dari teman, ia senang sekali."
    ),
    Exercise(
        id = "u15_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya mengenal teman Tiongkok yang ramah ini.\" (arti 认识 = ________)",
        hanziPrompt = "我认识 这位 友善 的 中国 朋友",
        pinyinPrompt = "Wǒrènshi zhèwèi yǒushàn de Zhōngguó péngyou",
        audioText = "我认识这位友善的中国朋友。",
        options = listOf(
            ExerciseOption(id = "u15_s7_p2_q8_o1", text = "mengenal", isCorrect = true),
            ExerciseOption(id = "u15_s7_p2_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s7_p2_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "mengenal"
    ),
    Exercise(
        id = "u15_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya mengenal teman Tiongkok yang ramah ini.",
        audioText = "我认识这位友善的中国朋友。",
        wordChips = listOf(
            WordChip(id = "u15_s7_p2_q9_c1", hanzi = "我认识", pinyin = "Wǒrènshi"),
            WordChip(id = "u15_s7_p2_q9_c2", hanzi = "这位", pinyin = "zhèwèi"),
            WordChip(id = "u15_s7_p2_q9_c3", hanzi = "友善", pinyin = "yǒushàn"),
            WordChip(id = "u15_s7_p2_q9_c4", hanzi = "的", pinyin = "de"),
            WordChip(id = "u15_s7_p2_q9_c5", hanzi = "中国", pinyin = "Zhōngguó"),
            WordChip(id = "u15_s7_p2_q9_c6", hanzi = "朋友", pinyin = "péngyou")
        ),
        correctOrder = listOf("我认识", "这位", "友善", "的", "中国", "朋友"),
        correctAnswer = "我认识这位友善的中国朋友"
    ),
    Exercise(
        id = "u15_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Menerima hadiah dari teman, ia senang sekali.",
        audioText = "收到朋友的礼物她高兴极了。",
        wordChips = listOf(
            WordChip(id = "u15_s7_p2_q10_c1", hanzi = "收到", pinyin = "Shōudào"),
            WordChip(id = "u15_s7_p2_q10_c2", hanzi = "朋友", pinyin = "péngyou"),
            WordChip(id = "u15_s7_p2_q10_c3", hanzi = "的", pinyin = "de"),
            WordChip(id = "u15_s7_p2_q10_c4", hanzi = "礼物", pinyin = "lǐwù"),
            WordChip(id = "u15_s7_p2_q10_c5", hanzi = "她", pinyin = "tā"),
            WordChip(id = "u15_s7_p2_q10_c6", hanzi = "高兴极了", pinyin = "gāoxìngjíle")
        ),
        correctOrder = listOf("收到", "朋友", "的", "礼物", "她", "高兴极了"),
        correctAnswer = "收到朋友的礼物她高兴极了"
    )
)
