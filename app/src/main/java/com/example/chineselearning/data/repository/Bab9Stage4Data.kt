package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 4: Belakang & Di Belakang
 * Kosakata: 后 (hòu), 后面 (hòumiàn)
 */

val bab9Stage4Part1Exercises = listOf(
    Exercise(
        id = "u9_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "后",
        pinyinPrompt = "hòu",
        audioText = "后",
        options = listOf(
            ExerciseOption(id = "u9_s4_p1_q1_o1", text = "belakang / sesudah", imageRes = R.drawable.art_pos_right, isCorrect = true),
            ExerciseOption(id = "u9_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "belakang / sesudah"
    ),
    Exercise(
        id = "u9_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "后面",
        pinyinPrompt = "hòumiàn",
        audioText = "后面",
        options = listOf(
            ExerciseOption(id = "u9_s4_p1_q2_o1", text = "di belakang", imageRes = R.drawable.art_pos_right, isCorrect = true),
            ExerciseOption(id = "u9_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di belakang"
    ),
    Exercise(
        id = "u9_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s4_p1_mp1", left = "后", leftPinyin = "hòu", right = "belakang / sesudah"),
            MatchPair(id = "u9_s4_p1_mp2", left = "后面", leftPinyin = "hòumiàn", right = "di belakang"),
            MatchPair(id = "u9_s4_p1_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s4_p1_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "后",
        pinyinPrompt = "hòu",
        audioText = "后",
        targetWord = "后",
        correctAnswer = "hou",
        keyboardKeys = listOf("h", "o", "u")
    ),
    Exercise(
        id = "u9_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "后面",
        pinyinPrompt = "hòumiàn",
        audioText = "后面",
        targetWord = "后面",
        correctAnswer = "houmian",
        keyboardKeys = listOf("h", "o", "u", "m", "i", "a", "n")
    ),
    Exercise(
        id = "u9_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "饭 后 去 散步",
        pinyinPrompt = "Fàn hòu qù sànbù",
        audioText = "饭后去散步。",
        options = listOf(
            ExerciseOption(id = "u9_s4_p1_q6_o1", text = "Setelah makan pergi jalan santai.", isCorrect = true),
            ExerciseOption(id = "u9_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Setelah makan pergi jalan santai."
    ),
    Exercise(
        id = "u9_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "后面 是 图书馆",
        pinyinPrompt = "Hòumiàn shì túshūguǎn",
        audioText = "后面是图书馆。",
        options = listOf(
            ExerciseOption(id = "u9_s4_p1_q7_o1", text = "Di belakang adalah perpustakaan.", isCorrect = true),
            ExerciseOption(id = "u9_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di belakang adalah perpustakaan."
    ),
    Exercise(
        id = "u9_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Setelah makan pergi jalan santai.\" (arti 后 = ________)",
        hanziPrompt = "饭 后 去 散步",
        pinyinPrompt = "Fàn hòu qù sànbù",
        audioText = "饭后去散步。",
        options = listOf(
            ExerciseOption(id = "u9_s4_p1_q8_o1", text = "belakang", isCorrect = true),
            ExerciseOption(id = "u9_s4_p1_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s4_p1_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "belakang"
    ),
    Exercise(
        id = "u9_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Setelah makan pergi jalan santai.",
        audioText = "饭后去散步。",
        wordChips = listOf(
            WordChip(id = "u9_s4_p1_q9_c1", hanzi = "饭", pinyin = "Fàn"),
            WordChip(id = "u9_s4_p1_q9_c2", hanzi = "后", pinyin = "hòu"),
            WordChip(id = "u9_s4_p1_q9_c3", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u9_s4_p1_q9_c4", hanzi = "散步", pinyin = "sànbù")
        ),
        correctOrder = listOf("饭", "后", "去", "散步"),
        correctAnswer = "饭后去散步"
    ),
    Exercise(
        id = "u9_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di belakang adalah perpustakaan.",
        audioText = "后面是图书馆。",
        wordChips = listOf(
            WordChip(id = "u9_s4_p1_q10_c1", hanzi = "后面", pinyin = "Hòumiàn"),
            WordChip(id = "u9_s4_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u9_s4_p1_q10_c3", hanzi = "图书馆", pinyin = "túshūguǎn")
        ),
        correctOrder = listOf("后面", "是", "图书馆"),
        correctAnswer = "后面是图书馆"
    )
)

val bab9Stage4Part2Exercises = listOf(
    Exercise(
        id = "u9_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "后",
        pinyinPrompt = "hòu",
        audioText = "后",
        options = listOf(
            ExerciseOption(id = "u9_s4_p2_q1_o1", text = "belakang / sesudah", imageRes = R.drawable.art_pos_right, isCorrect = true),
            ExerciseOption(id = "u9_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "belakang / sesudah"
    ),
    Exercise(
        id = "u9_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "后面",
        pinyinPrompt = "hòumiàn",
        audioText = "后面",
        options = listOf(
            ExerciseOption(id = "u9_s4_p2_q2_o1", text = "di belakang", imageRes = R.drawable.art_pos_right, isCorrect = true),
            ExerciseOption(id = "u9_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "di belakang"
    ),
    Exercise(
        id = "u9_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s4_p2_mp1", left = "后", leftPinyin = "hòu", right = "belakang / sesudah"),
            MatchPair(id = "u9_s4_p2_mp2", left = "后面", leftPinyin = "hòumiàn", right = "di belakang"),
            MatchPair(id = "u9_s4_p2_mp3", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s4_p2_mp4", left = "下", leftPinyin = "xià", right = "bawah")
        )
    ),
    Exercise(
        id = "u9_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "后",
        pinyinPrompt = "hòu",
        audioText = "后",
        targetWord = "后",
        correctAnswer = "hou",
        keyboardKeys = listOf("h", "o", "u")
    ),
    Exercise(
        id = "u9_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "后面",
        pinyinPrompt = "hòumiàn",
        audioText = "后面",
        targetWord = "后面",
        correctAnswer = "houmian",
        keyboardKeys = listOf("h", "o", "u", "m", "i", "a", "n")
    ),
    Exercise(
        id = "u9_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下课后 我们 一起 去 食堂 吃饭",
        pinyinPrompt = "Xiàkèhòu wǒmen yìqǐ qù shítáng chīfàn",
        audioText = "下课后我们一起去食堂吃饭。",
        options = listOf(
            ExerciseOption(id = "u9_s4_p2_q6_o1", text = "Setelah kelas selesai kita makan bersama di kantin.", isCorrect = true),
            ExerciseOption(id = "u9_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Setelah kelas selesai kita makan bersama di kantin."
    ),
    Exercise(
        id = "u9_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "房子 后面 有一 个 小 花园",
        pinyinPrompt = "Fángzi hòumiàn yǒuyí gè xiǎo huāyuán",
        audioText = "房子后面有一个小花园。",
        options = listOf(
            ExerciseOption(id = "u9_s4_p2_q7_o1", text = "Di belakang rumah ada sebuah taman bunga kecil.", isCorrect = true),
            ExerciseOption(id = "u9_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di belakang rumah ada sebuah taman bunga kecil."
    ),
    Exercise(
        id = "u9_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Setelah kelas selesai kita makan bersama di kantin.\" (arti 后 = ________)",
        hanziPrompt = "下课后 我们 一起 去 食堂 吃饭",
        pinyinPrompt = "Xiàkèhòu wǒmen yìqǐ qù shítáng chīfàn",
        audioText = "下课后我们一起去食堂吃饭。",
        options = listOf(
            ExerciseOption(id = "u9_s4_p2_q8_o1", text = "belakang", isCorrect = true),
            ExerciseOption(id = "u9_s4_p2_q8_o2", text = "atas", isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q8_o3", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s4_p2_q8_o4", text = "dalam", isCorrect = false)
        ),
        correctAnswer = "belakang"
    ),
    Exercise(
        id = "u9_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Setelah kelas selesai kita makan bersama di kantin.",
        audioText = "下课后我们一起去食堂吃饭。",
        wordChips = listOf(
            WordChip(id = "u9_s4_p2_q9_c1", hanzi = "下课后", pinyin = "Xiàkèhòu"),
            WordChip(id = "u9_s4_p2_q9_c2", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u9_s4_p2_q9_c3", hanzi = "一起", pinyin = "yìqǐ"),
            WordChip(id = "u9_s4_p2_q9_c4", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u9_s4_p2_q9_c5", hanzi = "食堂", pinyin = "shítáng"),
            WordChip(id = "u9_s4_p2_q9_c6", hanzi = "吃饭", pinyin = "chīfàn")
        ),
        correctOrder = listOf("下课后", "我们", "一起", "去", "食堂", "吃饭"),
        correctAnswer = "下课后我们一起去食堂吃饭"
    ),
    Exercise(
        id = "u9_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di belakang rumah ada sebuah taman bunga kecil.",
        audioText = "房子后面有一个小花园。",
        wordChips = listOf(
            WordChip(id = "u9_s4_p2_q10_c1", hanzi = "房子", pinyin = "Fángzi"),
            WordChip(id = "u9_s4_p2_q10_c2", hanzi = "后面", pinyin = "hòumiàn"),
            WordChip(id = "u9_s4_p2_q10_c3", hanzi = "有一", pinyin = "yǒuyí"),
            WordChip(id = "u9_s4_p2_q10_c4", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u9_s4_p2_q10_c5", hanzi = "小", pinyin = "xiǎo"),
            WordChip(id = "u9_s4_p2_q10_c6", hanzi = "花园", pinyin = "huāyuán")
        ),
        correctOrder = listOf("房子", "后面", "有一", "个", "小", "花园"),
        correctAnswer = "房子后面有一个小花园"
    )
)
