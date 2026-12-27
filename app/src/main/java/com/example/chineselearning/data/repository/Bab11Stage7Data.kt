package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 7: Menulis & Aksara Hanzi
 * Kosakata: 写 (xiě), 汉字 (Hànzì)
 */

val bab11Stage7Part1Exercises = listOf(
    Exercise(
        id = "u11_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "写",
        pinyinPrompt = "xiě",
        audioText = "写",
        options = listOf(
            ExerciseOption(id = "u11_s7_p1_q1_o1", text = "menulis", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menulis"
    ),
    Exercise(
        id = "u11_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "汉字",
        pinyinPrompt = "Hànzì",
        audioText = "汉字",
        options = listOf(
            ExerciseOption(id = "u11_s7_p1_q2_o1", text = "aksara Hanzi", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "aksara Hanzi"
    ),
    Exercise(
        id = "u11_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s7_p1_mp1", left = "写", leftPinyin = "xiě", right = "menulis"),
            MatchPair(id = "u11_s7_p1_mp2", left = "汉字", leftPinyin = "Hànzì", right = "aksara Hanzi"),
            MatchPair(id = "u11_s7_p1_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s7_p1_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "写",
        pinyinPrompt = "xiě",
        audioText = "写",
        targetWord = "写",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e")
    ),
    Exercise(
        id = "u11_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "汉字",
        pinyinPrompt = "Hànzì",
        audioText = "汉字",
        targetWord = "汉字",
        correctAnswer = "hanzi",
        keyboardKeys = listOf("h", "a", "n", "z", "i")
    ),
    Exercise(
        id = "u11_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请 写 你 的 名字",
        pinyinPrompt = "Qǐng xiě nǐ de míngzi",
        audioText = "请写你的名字。",
        options = listOf(
            ExerciseOption(id = "u11_s7_p1_q6_o1", text = "Silakan tulis namamu.", isCorrect = true),
            ExerciseOption(id = "u11_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Silakan tulis namamu."
    ),
    Exercise(
        id = "u11_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 每天 练 写 汉字",
        pinyinPrompt = "Wǒ měitiān liàn xiě Hànzì",
        audioText = "我每天练写汉字。",
        options = listOf(
            ExerciseOption(id = "u11_s7_p1_q7_o1", text = "Saya setiap hari berlatih menulis Hanzi.", isCorrect = true),
            ExerciseOption(id = "u11_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya setiap hari berlatih menulis Hanzi."
    ),
    Exercise(
        id = "u11_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Silakan tulis namamu.\" (arti 写 = ________)",
        hanziPrompt = "请 写 你 的 名字",
        pinyinPrompt = "Qǐng xiě nǐ de míngzi",
        audioText = "请写你的名字。",
        options = listOf(
            ExerciseOption(id = "u11_s7_p1_q8_o1", text = "menulis", isCorrect = true),
            ExerciseOption(id = "u11_s7_p1_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s7_p1_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "menulis"
    ),
    Exercise(
        id = "u11_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Silakan tulis namamu.",
        audioText = "请写你的名字。",
        wordChips = listOf(
            WordChip(id = "u11_s7_p1_q9_c1", hanzi = "请", pinyin = "Qǐng"),
            WordChip(id = "u11_s7_p1_q9_c2", hanzi = "写", pinyin = "xiě"),
            WordChip(id = "u11_s7_p1_q9_c3", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u11_s7_p1_q9_c4", hanzi = "的", pinyin = "de"),
            WordChip(id = "u11_s7_p1_q9_c5", hanzi = "名字", pinyin = "míngzi")
        ),
        correctOrder = listOf("请", "写", "你", "的", "名字"),
        correctAnswer = "请写你的名字"
    ),
    Exercise(
        id = "u11_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya setiap hari berlatih menulis Hanzi.",
        audioText = "我每天练写汉字。",
        wordChips = listOf(
            WordChip(id = "u11_s7_p1_q10_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u11_s7_p1_q10_c2", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u11_s7_p1_q10_c3", hanzi = "练", pinyin = "liàn"),
            WordChip(id = "u11_s7_p1_q10_c4", hanzi = "写", pinyin = "xiě"),
            WordChip(id = "u11_s7_p1_q10_c5", hanzi = "汉字", pinyin = "Hànzì")
        ),
        correctOrder = listOf("我", "每天", "练", "写", "汉字"),
        correctAnswer = "我每天练写汉字"
    )
)

val bab11Stage7Part2Exercises = listOf(
    Exercise(
        id = "u11_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "写",
        pinyinPrompt = "xiě",
        audioText = "写",
        options = listOf(
            ExerciseOption(id = "u11_s7_p2_q1_o1", text = "menulis", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menulis"
    ),
    Exercise(
        id = "u11_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "汉字",
        pinyinPrompt = "Hànzì",
        audioText = "汉字",
        options = listOf(
            ExerciseOption(id = "u11_s7_p2_q2_o1", text = "aksara Hanzi", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "aksara Hanzi"
    ),
    Exercise(
        id = "u11_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s7_p2_mp1", left = "写", leftPinyin = "xiě", right = "menulis"),
            MatchPair(id = "u11_s7_p2_mp2", left = "汉字", leftPinyin = "Hànzì", right = "aksara Hanzi"),
            MatchPair(id = "u11_s7_p2_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s7_p2_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "写",
        pinyinPrompt = "xiě",
        audioText = "写",
        targetWord = "写",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e")
    ),
    Exercise(
        id = "u11_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "汉字",
        pinyinPrompt = "Hànzì",
        audioText = "汉字",
        targetWord = "汉字",
        correctAnswer = "hanzi",
        keyboardKeys = listOf("h", "a", "n", "z", "i")
    ),
    Exercise(
        id = "u11_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她写的 汉字 又 整齐 又 漂亮",
        pinyinPrompt = "Tāxiěde Hànzì yòu zhěngqí yòu piàoliang",
        audioText = "她写的汉字又整齐又漂亮。",
        options = listOf(
            ExerciseOption(id = "u11_s7_p2_q6_o1", text = "Aksara Hanzi yang ditulisnya rapi sekaligus indah.", isCorrect = true),
            ExerciseOption(id = "u11_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Aksara Hanzi yang ditulisnya rapi sekaligus indah."
    ),
    Exercise(
        id = "u11_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "多写 几遍 汉字 就记 住 了",
        pinyinPrompt = "Duōxiě jǐbiàn Hànzì jiùjì zhù le",
        audioText = "多写几遍汉字就记住了。",
        options = listOf(
            ExerciseOption(id = "u11_s7_p2_q7_o1", text = "Tulis beberapa kali lagi, Hanzi-nya pasti langsung hafal.", isCorrect = true),
            ExerciseOption(id = "u11_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tulis beberapa kali lagi, Hanzi-nya pasti langsung hafal."
    ),
    Exercise(
        id = "u11_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Aksara Hanzi yang ditulisnya rapi sekaligus indah.\" (arti 写 = ________)",
        hanziPrompt = "她写的 汉字 又 整齐 又 漂亮",
        pinyinPrompt = "Tāxiěde Hànzì yòu zhěngqí yòu piàoliang",
        audioText = "她写的汉字又整齐又漂亮。",
        options = listOf(
            ExerciseOption(id = "u11_s7_p2_q8_o1", text = "menulis", isCorrect = true),
            ExerciseOption(id = "u11_s7_p2_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s7_p2_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "menulis"
    ),
    Exercise(
        id = "u11_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Aksara Hanzi yang ditulisnya rapi sekaligus indah.",
        audioText = "她写的汉字又整齐又漂亮。",
        wordChips = listOf(
            WordChip(id = "u11_s7_p2_q9_c1", hanzi = "她写的", pinyin = "Tāxiěde"),
            WordChip(id = "u11_s7_p2_q9_c2", hanzi = "汉字", pinyin = "Hànzì"),
            WordChip(id = "u11_s7_p2_q9_c3", hanzi = "又", pinyin = "yòu"),
            WordChip(id = "u11_s7_p2_q9_c4", hanzi = "整齐", pinyin = "zhěngqí"),
            WordChip(id = "u11_s7_p2_q9_c5", hanzi = "又", pinyin = "yòu"),
            WordChip(id = "u11_s7_p2_q9_c6", hanzi = "漂亮", pinyin = "piàoliang")
        ),
        correctOrder = listOf("她写的", "汉字", "又", "整齐", "又", "漂亮"),
        correctAnswer = "她写的汉字又整齐又漂亮"
    ),
    Exercise(
        id = "u11_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Tulis beberapa kali lagi, Hanzi-nya pasti langsung hafal.",
        audioText = "多写几遍汉字就记住了。",
        wordChips = listOf(
            WordChip(id = "u11_s7_p2_q10_c1", hanzi = "多写", pinyin = "Duōxiě"),
            WordChip(id = "u11_s7_p2_q10_c2", hanzi = "几遍", pinyin = "jǐbiàn"),
            WordChip(id = "u11_s7_p2_q10_c3", hanzi = "汉字", pinyin = "Hànzì"),
            WordChip(id = "u11_s7_p2_q10_c4", hanzi = "就记", pinyin = "jiùjì"),
            WordChip(id = "u11_s7_p2_q10_c5", hanzi = "住", pinyin = "zhù"),
            WordChip(id = "u11_s7_p2_q10_c6", hanzi = "了", pinyin = "le")
        ),
        correctOrder = listOf("多写", "几遍", "汉字", "就记", "住", "了"),
        correctAnswer = "多写几遍汉字就记住了"
    )
)
