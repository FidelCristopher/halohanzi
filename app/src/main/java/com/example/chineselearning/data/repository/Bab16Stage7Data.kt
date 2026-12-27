package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 7: Semua Orang, Sebagian & Semuanya
 * Kosakata: 大家 (dàjiā), 有的 (yǒude), 都 (dōu)
 */

val bab16Stage7Part1Exercises = listOf(
    Exercise(
        id = "u16_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "大家",
        pinyinPrompt = "dàjiā",
        audioText = "大家",
        options = listOf(
            ExerciseOption(id = "u16_s7_p1_q1_o1", text = "semua orang", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u16_s7_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "semua orang"
    ),
    Exercise(
        id = "u16_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "有的",
        pinyinPrompt = "yǒude",
        audioText = "有的",
        options = listOf(
            ExerciseOption(id = "u16_s7_p1_q2_o1", text = "sebagian / ada yang", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u16_s7_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sebagian / ada yang"
    ),
    Exercise(
        id = "u16_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s7_p1_mp1", left = "大家", leftPinyin = "dàjiā", right = "semua orang"),
            MatchPair(id = "u16_s7_p1_mp2", left = "有的", leftPinyin = "yǒude", right = "sebagian / ada yang"),
            MatchPair(id = "u16_s7_p1_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s7_p1_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "大家",
        pinyinPrompt = "dàjiā",
        audioText = "大家",
        targetWord = "大家",
        correctAnswer = "dajia",
        keyboardKeys = listOf("d", "a", "j", "i", "a")
    ),
    Exercise(
        id = "u16_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "有的",
        pinyinPrompt = "yǒude",
        audioText = "有的",
        targetWord = "有的",
        correctAnswer = "youde",
        keyboardKeys = listOf("y", "o", "u", "d", "e")
    ),
    Exercise(
        id = "u16_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "大家 晚上 好 呀",
        pinyinPrompt = "Dàjiā wǎnshang hǎo ya",
        audioText = "大家晚上好呀。",
        options = listOf(
            ExerciseOption(id = "u16_s7_p1_q6_o1", text = "Selamat malam semuanya.", isCorrect = true),
            ExerciseOption(id = "u16_s7_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Selamat malam semuanya."
    ),
    Exercise(
        id = "u16_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 都 喜欢 中文",
        pinyinPrompt = "Wǒmen dōu xǐhuan Zhōngwén",
        audioText = "我们都喜欢中文。",
        options = listOf(
            ExerciseOption(id = "u16_s7_p1_q7_o1", text = "Kami semua suka bahasa Mandarin.", isCorrect = true),
            ExerciseOption(id = "u16_s7_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kami semua suka bahasa Mandarin."
    ),
    Exercise(
        id = "u16_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Selamat malam semuanya.\" (arti 大家 = ________)",
        hanziPrompt = "大家 晚上 好 呀",
        pinyinPrompt = "Dàjiā wǎnshang hǎo ya",
        audioText = "大家晚上好呀。",
        options = listOf(
            ExerciseOption(id = "u16_s7_p1_q8_o1", text = "semua orang", isCorrect = true),
            ExerciseOption(id = "u16_s7_p1_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s7_p1_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "semua orang"
    ),
    Exercise(
        id = "u16_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Selamat malam semuanya.",
        audioText = "大家晚上好呀。",
        wordChips = listOf(
            WordChip(id = "u16_s7_p1_q9_c1", hanzi = "大家", pinyin = "Dàjiā"),
            WordChip(id = "u16_s7_p1_q9_c2", hanzi = "晚上", pinyin = "wǎnshang"),
            WordChip(id = "u16_s7_p1_q9_c3", hanzi = "好", pinyin = "hǎo"),
            WordChip(id = "u16_s7_p1_q9_c4", hanzi = "呀", pinyin = "ya")
        ),
        correctOrder = listOf("大家", "晚上", "好", "呀"),
        correctAnswer = "大家晚上好呀"
    ),
    Exercise(
        id = "u16_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kami semua suka bahasa Mandarin.",
        audioText = "我们都喜欢中文。",
        wordChips = listOf(
            WordChip(id = "u16_s7_p1_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u16_s7_p1_q10_c2", hanzi = "都", pinyin = "dōu"),
            WordChip(id = "u16_s7_p1_q10_c3", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u16_s7_p1_q10_c4", hanzi = "中文", pinyin = "Zhōngwén")
        ),
        correctOrder = listOf("我们", "都", "喜欢", "中文"),
        correctAnswer = "我们都喜欢中文"
    )
)

val bab16Stage7Part2Exercises = listOf(
    Exercise(
        id = "u16_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "有的",
        pinyinPrompt = "yǒude",
        audioText = "有的",
        options = listOf(
            ExerciseOption(id = "u16_s7_p2_q1_o1", text = "sebagian / ada yang", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u16_s7_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sebagian / ada yang"
    ),
    Exercise(
        id = "u16_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "都",
        pinyinPrompt = "dōu",
        audioText = "都",
        options = listOf(
            ExerciseOption(id = "u16_s7_p2_q2_o1", text = "semuanya", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u16_s7_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "semuanya"
    ),
    Exercise(
        id = "u16_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u16_s7_p2_mp1", left = "有的", leftPinyin = "yǒude", right = "sebagian / ada yang"),
            MatchPair(id = "u16_s7_p2_mp2", left = "都", leftPinyin = "dōu", right = "semuanya"),
            MatchPair(id = "u16_s7_p2_mp3", left = "生病", leftPinyin = "shēngbìng", right = "sakit"),
            MatchPair(id = "u16_s7_p2_mp4", left = "看病", leftPinyin = "kànbìng", right = "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "有的",
        pinyinPrompt = "yǒude",
        audioText = "有的",
        targetWord = "有的",
        correctAnswer = "youde",
        keyboardKeys = listOf("y", "o", "u", "d", "e")
    ),
    Exercise(
        id = "u16_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "都",
        pinyinPrompt = "dōu",
        audioText = "都",
        targetWord = "都",
        correctAnswer = "dou",
        keyboardKeys = listOf("d", "o", "u")
    ),
    Exercise(
        id = "u16_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下课后 有的 同学 聊天 有的 看书",
        pinyinPrompt = "Xiàkèhòu yǒude tóngxué liáotiān yǒude kànshū",
        audioText = "下课后有的同学聊天有的看书。",
        options = listOf(
            ExerciseOption(id = "u16_s7_p2_q6_o1", text = "Setelah kelas, sebagian siswa mengobrol dan sebagian membaca.", isCorrect = true),
            ExerciseOption(id = "u16_s7_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Setelah kelas, sebagian siswa mengobrol dan sebagian membaca."
    ),
    Exercise(
        id = "u16_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "大家都 到齐 了 咱们 开始 吧",
        pinyinPrompt = "Dàjiādōu dàoqí le zánmen kāishǐ ba",
        audioText = "大家都到齐了咱们开始吧。",
        options = listOf(
            ExerciseOption(id = "u16_s7_p2_q7_o1", text = "Semua orang sudah lengkap, yuk kita mulai.", isCorrect = true),
            ExerciseOption(id = "u16_s7_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Semua orang sudah lengkap, yuk kita mulai."
    ),
    Exercise(
        id = "u16_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Setelah kelas, sebagian siswa mengobrol dan sebagian membaca.\" (arti 有的 = ________)",
        hanziPrompt = "下课后 有的 同学 聊天 有的 看书",
        pinyinPrompt = "Xiàkèhòu yǒude tóngxué liáotiān yǒude kànshū",
        audioText = "下课后有的同学聊天有的看书。",
        options = listOf(
            ExerciseOption(id = "u16_s7_p2_q8_o1", text = "sebagian", isCorrect = true),
            ExerciseOption(id = "u16_s7_p2_q8_o2", text = "sakit", isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q8_o3", text = "berobat", isCorrect = false),
            ExerciseOption(id = "u16_s7_p2_q8_o4", text = "rumah sakit", isCorrect = false)
        ),
        correctAnswer = "sebagian"
    ),
    Exercise(
        id = "u16_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Setelah kelas, sebagian siswa mengobrol dan sebagian membaca.",
        audioText = "下课后有的同学聊天有的看书。",
        wordChips = listOf(
            WordChip(id = "u16_s7_p2_q9_c1", hanzi = "下课后", pinyin = "Xiàkèhòu"),
            WordChip(id = "u16_s7_p2_q9_c2", hanzi = "有的", pinyin = "yǒude"),
            WordChip(id = "u16_s7_p2_q9_c3", hanzi = "同学", pinyin = "tóngxué"),
            WordChip(id = "u16_s7_p2_q9_c4", hanzi = "聊天", pinyin = "liáotiān"),
            WordChip(id = "u16_s7_p2_q9_c5", hanzi = "有的", pinyin = "yǒude"),
            WordChip(id = "u16_s7_p2_q9_c6", hanzi = "看书", pinyin = "kànshū")
        ),
        correctOrder = listOf("下课后", "有的", "同学", "聊天", "有的", "看书"),
        correctAnswer = "下课后有的同学聊天有的看书"
    ),
    Exercise(
        id = "u16_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Semua orang sudah lengkap, yuk kita mulai.",
        audioText = "大家都到齐了咱们开始吧。",
        wordChips = listOf(
            WordChip(id = "u16_s7_p2_q10_c1", hanzi = "大家都", pinyin = "Dàjiādōu"),
            WordChip(id = "u16_s7_p2_q10_c2", hanzi = "到齐", pinyin = "dàoqí"),
            WordChip(id = "u16_s7_p2_q10_c3", hanzi = "了", pinyin = "le"),
            WordChip(id = "u16_s7_p2_q10_c4", hanzi = "咱们", pinyin = "zánmen"),
            WordChip(id = "u16_s7_p2_q10_c5", hanzi = "开始", pinyin = "kāishǐ"),
            WordChip(id = "u16_s7_p2_q10_c6", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("大家都", "到齐", "了", "咱们", "开始", "吧"),
        correctAnswer = "大家都到齐了咱们开始吧"
    )
)
