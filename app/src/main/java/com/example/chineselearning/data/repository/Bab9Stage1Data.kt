package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 1: Atas & Bawah
 * Kosakata: 上 (shàng), 下 (xià)
 */

val bab9Stage1Part1Exercises = listOf(
    Exercise(
        id = "u9_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "上",
        pinyinPrompt = "shàng",
        audioText = "上",
        options = listOf(
            ExerciseOption(id = "u9_s1_p1_q1_o1", text = "atas", imageRes = R.drawable.art_pos_up, isCorrect = true),
            ExerciseOption(id = "u9_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "atas"
    ),
    Exercise(
        id = "u9_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下",
        pinyinPrompt = "xià",
        audioText = "下",
        options = listOf(
            ExerciseOption(id = "u9_s1_p1_q2_o1", text = "bawah", imageRes = R.drawable.art_pos_down, isCorrect = true),
            ExerciseOption(id = "u9_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bawah"
    ),
    Exercise(
        id = "u9_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s1_p1_mp1", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s1_p1_mp2", left = "下", leftPinyin = "xià", right = "bawah"),
            MatchPair(id = "u9_s1_p1_mp3", left = "里", leftPinyin = "lǐ", right = "dalam"),
            MatchPair(id = "u9_s1_p1_mp4", left = "外边", leftPinyin = "wàibian", right = "luar")
        )
    ),
    Exercise(
        id = "u9_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "上",
        pinyinPrompt = "shàng",
        audioText = "上",
        targetWord = "上",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u9_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下",
        pinyinPrompt = "xià",
        audioText = "下",
        targetWord = "下",
        correctAnswer = "xia",
        keyboardKeys = listOf("x", "i", "a")
    ),
    Exercise(
        id = "u9_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "书 在 桌子 上",
        pinyinPrompt = "Shū zài zhuōzi shàng",
        audioText = "书在桌子上。",
        options = listOf(
            ExerciseOption(id = "u9_s1_p1_q6_o1", text = "Buku ada di atas meja.", isCorrect = true),
            ExerciseOption(id = "u9_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Buku ada di atas meja."
    ),
    Exercise(
        id = "u9_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "猫 在 椅子 下",
        pinyinPrompt = "Māo zài yǐzi xià",
        audioText = "猫在椅子下。",
        options = listOf(
            ExerciseOption(id = "u9_s1_p1_q7_o1", text = "Kucing ada di bawah kursi.", isCorrect = true),
            ExerciseOption(id = "u9_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kucing ada di bawah kursi."
    ),
    Exercise(
        id = "u9_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Buku ada di atas meja.\" (arti 上 = ________)",
        hanziPrompt = "书 在 桌子 上",
        pinyinPrompt = "Shū zài zhuōzi shàng",
        audioText = "书在桌子上。",
        options = listOf(
            ExerciseOption(id = "u9_s1_p1_q8_o1", text = "atas", isCorrect = true),
            ExerciseOption(id = "u9_s1_p1_q8_o2", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q8_o3", text = "dalam", isCorrect = false),
            ExerciseOption(id = "u9_s1_p1_q8_o4", text = "luar", isCorrect = false)
        ),
        correctAnswer = "atas"
    ),
    Exercise(
        id = "u9_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Buku ada di atas meja.",
        audioText = "书在桌子上。",
        wordChips = listOf(
            WordChip(id = "u9_s1_p1_q9_c1", hanzi = "书", pinyin = "Shū"),
            WordChip(id = "u9_s1_p1_q9_c2", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s1_p1_q9_c3", hanzi = "桌子", pinyin = "zhuōzi"),
            WordChip(id = "u9_s1_p1_q9_c4", hanzi = "上", pinyin = "shàng")
        ),
        correctOrder = listOf("书", "在", "桌子", "上"),
        correctAnswer = "书在桌子上"
    ),
    Exercise(
        id = "u9_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kucing ada di bawah kursi.",
        audioText = "猫在椅子下。",
        wordChips = listOf(
            WordChip(id = "u9_s1_p1_q10_c1", hanzi = "猫", pinyin = "Māo"),
            WordChip(id = "u9_s1_p1_q10_c2", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s1_p1_q10_c3", hanzi = "椅子", pinyin = "yǐzi"),
            WordChip(id = "u9_s1_p1_q10_c4", hanzi = "下", pinyin = "xià")
        ),
        correctOrder = listOf("猫", "在", "椅子", "下"),
        correctAnswer = "猫在椅子下"
    )
)

val bab9Stage1Part2Exercises = listOf(
    Exercise(
        id = "u9_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "上",
        pinyinPrompt = "shàng",
        audioText = "上",
        options = listOf(
            ExerciseOption(id = "u9_s1_p2_q1_o1", text = "atas", imageRes = R.drawable.art_pos_up, isCorrect = true),
            ExerciseOption(id = "u9_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "atas"
    ),
    Exercise(
        id = "u9_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下",
        pinyinPrompt = "xià",
        audioText = "下",
        options = listOf(
            ExerciseOption(id = "u9_s1_p2_q2_o1", text = "bawah", imageRes = R.drawable.art_pos_down, isCorrect = true),
            ExerciseOption(id = "u9_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "bawah"
    ),
    Exercise(
        id = "u9_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u9_s1_p2_mp1", left = "上", leftPinyin = "shàng", right = "atas"),
            MatchPair(id = "u9_s1_p2_mp2", left = "下", leftPinyin = "xià", right = "bawah"),
            MatchPair(id = "u9_s1_p2_mp3", left = "里", leftPinyin = "lǐ", right = "dalam"),
            MatchPair(id = "u9_s1_p2_mp4", left = "外边", leftPinyin = "wàibian", right = "luar")
        )
    ),
    Exercise(
        id = "u9_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "上",
        pinyinPrompt = "shàng",
        audioText = "上",
        targetWord = "上",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u9_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下",
        pinyinPrompt = "xià",
        audioText = "下",
        targetWord = "下",
        correctAnswer = "xia",
        keyboardKeys = listOf("x", "i", "a")
    ),
    Exercise(
        id = "u9_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请把 手机 放 在 桌子 上",
        pinyinPrompt = "Qǐngbǎ shǒujī fàng zài zhuōzi shàng",
        audioText = "请把手机放在桌子上。",
        options = listOf(
            ExerciseOption(id = "u9_s1_p2_q6_o1", text = "Tolong letakkan ponsel di atas meja.", isCorrect = true),
            ExerciseOption(id = "u9_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong letakkan ponsel di atas meja."
    ),
    Exercise(
        id = "u9_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "大家 在 大树 下 乘凉 聊天",
        pinyinPrompt = "Dàjiā zài dàshù xià chéngliáng liáotiān",
        audioText = "大家在大树下乘凉聊天。",
        options = listOf(
            ExerciseOption(id = "u9_s1_p2_q7_o1", text = "Semua orang berteduh dan mengobrol di bawah pohon besar.", isCorrect = true),
            ExerciseOption(id = "u9_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Semua orang berteduh dan mengobrol di bawah pohon besar."
    ),
    Exercise(
        id = "u9_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tolong letakkan ponsel di atas meja.\" (arti 上 = ________)",
        hanziPrompt = "请把 手机 放 在 桌子 上",
        pinyinPrompt = "Qǐngbǎ shǒujī fàng zài zhuōzi shàng",
        audioText = "请把手机放在桌子上。",
        options = listOf(
            ExerciseOption(id = "u9_s1_p2_q8_o1", text = "atas", isCorrect = true),
            ExerciseOption(id = "u9_s1_p2_q8_o2", text = "bawah", isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q8_o3", text = "dalam", isCorrect = false),
            ExerciseOption(id = "u9_s1_p2_q8_o4", text = "luar", isCorrect = false)
        ),
        correctAnswer = "atas"
    ),
    Exercise(
        id = "u9_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tolong letakkan ponsel di atas meja.",
        audioText = "请把手机放在桌子上。",
        wordChips = listOf(
            WordChip(id = "u9_s1_p2_q9_c1", hanzi = "请把", pinyin = "Qǐngbǎ"),
            WordChip(id = "u9_s1_p2_q9_c2", hanzi = "手机", pinyin = "shǒujī"),
            WordChip(id = "u9_s1_p2_q9_c3", hanzi = "放", pinyin = "fàng"),
            WordChip(id = "u9_s1_p2_q9_c4", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s1_p2_q9_c5", hanzi = "桌子", pinyin = "zhuōzi"),
            WordChip(id = "u9_s1_p2_q9_c6", hanzi = "上", pinyin = "shàng")
        ),
        correctOrder = listOf("请把", "手机", "放", "在", "桌子", "上"),
        correctAnswer = "请把手机放在桌子上"
    ),
    Exercise(
        id = "u9_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Semua orang berteduh dan mengobrol di bawah pohon besar.",
        audioText = "大家在大树下乘凉聊天。",
        wordChips = listOf(
            WordChip(id = "u9_s1_p2_q10_c1", hanzi = "大家", pinyin = "Dàjiā"),
            WordChip(id = "u9_s1_p2_q10_c2", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u9_s1_p2_q10_c3", hanzi = "大树", pinyin = "dàshù"),
            WordChip(id = "u9_s1_p2_q10_c4", hanzi = "下", pinyin = "xià"),
            WordChip(id = "u9_s1_p2_q10_c5", hanzi = "乘凉", pinyin = "chéngliáng"),
            WordChip(id = "u9_s1_p2_q10_c6", hanzi = "聊天", pinyin = "liáotiān")
        ),
        correctOrder = listOf("大家", "在", "大树", "下", "乘凉", "聊天"),
        correctAnswer = "大家在大树下乘凉聊天"
    )
)
