package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 5: Turun Salju, Sangat & Sungguh
 * Kosakata: 下雪 (xià xuě), 非常 (fēicháng), 真 (zhēn)
 */

val bab13Stage5Part1Exercises = listOf(
    Exercise(
        id = "u13_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下雪",
        pinyinPrompt = "xià xuě",
        audioText = "下雪",
        options = listOf(
            ExerciseOption(id = "u13_s5_p1_q1_o1", text = "turun salju", imageRes = R.drawable.art_weather_snow, isCorrect = true),
            ExerciseOption(id = "u13_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "turun salju"
    ),
    Exercise(
        id = "u13_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "非常",
        pinyinPrompt = "fēicháng",
        audioText = "非常",
        options = listOf(
            ExerciseOption(id = "u13_s5_p1_q2_o1", text = "sangat", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u13_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sangat"
    ),
    Exercise(
        id = "u13_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s5_p1_mp1", left = "下雪", leftPinyin = "xià xuě", right = "turun salju"),
            MatchPair(id = "u13_s5_p1_mp2", left = "非常", leftPinyin = "fēicháng", right = "sangat"),
            MatchPair(id = "u13_s5_p1_mp3", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s5_p1_mp4", left = "天", leftPinyin = "tiān", right = "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下雪",
        pinyinPrompt = "xià xuě",
        audioText = "下雪",
        targetWord = "下雪",
        correctAnswer = "xiaxue",
        keyboardKeys = listOf("x", "i", "a", "x", "u", "e")
    ),
    Exercise(
        id = "u13_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "非常",
        pinyinPrompt = "fēicháng",
        audioText = "非常",
        targetWord = "非常",
        correctAnswer = "feichang",
        keyboardKeys = listOf("f", "e", "i", "c", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u13_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "北京 冬天 会 下雪",
        pinyinPrompt = "Běijīng dōngtiān huì xiàxuě",
        audioText = "北京冬天会下雪。",
        options = listOf(
            ExerciseOption(id = "u13_s5_p1_q6_o1", text = "Di Beijing musim dingin turun salju.", isCorrect = true),
            ExerciseOption(id = "u13_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di Beijing musim dingin turun salju."
    ),
    Exercise(
        id = "u13_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今天 风 真 凉快",
        pinyinPrompt = "Jīntiān fēng zhēn liángkuai",
        audioText = "今天风真凉快。",
        options = listOf(
            ExerciseOption(id = "u13_s5_p1_q7_o1", text = "Angin hari ini benar-benar sejuk.", isCorrect = true),
            ExerciseOption(id = "u13_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Angin hari ini benar-benar sejuk."
    ),
    Exercise(
        id = "u13_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di Beijing musim dingin turun salju.\" (arti 下雪 = ________)",
        hanziPrompt = "北京 冬天 会 下雪",
        pinyinPrompt = "Běijīng dōngtiān huì xiàxuě",
        audioText = "北京冬天会下雪。",
        options = listOf(
            ExerciseOption(id = "u13_s5_p1_q8_o1", text = "turun salju", isCorrect = true),
            ExerciseOption(id = "u13_s5_p1_q8_o2", text = "cuaca", isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q8_o3", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s5_p1_q8_o4", text = "bagaimana", isCorrect = false)
        ),
        correctAnswer = "turun salju"
    ),
    Exercise(
        id = "u13_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di Beijing musim dingin turun salju.",
        audioText = "北京冬天会下雪。",
        wordChips = listOf(
            WordChip(id = "u13_s5_p1_q9_c1", hanzi = "北京", pinyin = "Běijīng"),
            WordChip(id = "u13_s5_p1_q9_c2", hanzi = "冬天", pinyin = "dōngtiān"),
            WordChip(id = "u13_s5_p1_q9_c3", hanzi = "会", pinyin = "huì"),
            WordChip(id = "u13_s5_p1_q9_c4", hanzi = "下雪", pinyin = "xiàxuě")
        ),
        correctOrder = listOf("北京", "冬天", "会", "下雪"),
        correctAnswer = "北京冬天会下雪"
    ),
    Exercise(
        id = "u13_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Angin hari ini benar-benar sejuk.",
        audioText = "今天风真凉快。",
        wordChips = listOf(
            WordChip(id = "u13_s5_p1_q10_c1", hanzi = "今天", pinyin = "Jīntiān"),
            WordChip(id = "u13_s5_p1_q10_c2", hanzi = "风", pinyin = "fēng"),
            WordChip(id = "u13_s5_p1_q10_c3", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u13_s5_p1_q10_c4", hanzi = "凉快", pinyin = "liángkuai")
        ),
        correctOrder = listOf("今天", "风", "真", "凉快"),
        correctAnswer = "今天风真凉快"
    )
)

val bab13Stage5Part2Exercises = listOf(
    Exercise(
        id = "u13_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "非常",
        pinyinPrompt = "fēicháng",
        audioText = "非常",
        options = listOf(
            ExerciseOption(id = "u13_s5_p2_q1_o1", text = "sangat", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u13_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sangat"
    ),
    Exercise(
        id = "u13_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "真",
        pinyinPrompt = "zhēn",
        audioText = "真",
        options = listOf(
            ExerciseOption(id = "u13_s5_p2_q2_o1", text = "sungguh / benar-benar", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u13_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sungguh / benar-benar"
    ),
    Exercise(
        id = "u13_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u13_s5_p2_mp1", left = "非常", leftPinyin = "fēicháng", right = "sangat"),
            MatchPair(id = "u13_s5_p2_mp2", left = "真", leftPinyin = "zhēn", right = "sungguh / benar-benar"),
            MatchPair(id = "u13_s5_p2_mp3", left = "天气", leftPinyin = "tiānqì", right = "cuaca"),
            MatchPair(id = "u13_s5_p2_mp4", left = "天", leftPinyin = "tiān", right = "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "非常",
        pinyinPrompt = "fēicháng",
        audioText = "非常",
        targetWord = "非常",
        correctAnswer = "feichang",
        keyboardKeys = listOf("f", "e", "i", "c", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u13_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "真",
        pinyinPrompt = "zhēn",
        audioText = "真",
        targetWord = "真",
        correctAnswer = "zhen",
        keyboardKeys = listOf("z", "h", "e", "n")
    ),
    Exercise(
        id = "u13_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "昨天 晚上 下雪了 公园里 非常 美",
        pinyinPrompt = "Zuótiān wǎnshang xiàxuěle gōngyuánlǐ fēicháng měi",
        audioText = "昨天晚上下雪了公园里非常美。",
        options = listOf(
            ExerciseOption(id = "u13_s5_p2_q6_o1", text = "Semalam turun salju, di dalam taman sangat indah.", isCorrect = true),
            ExerciseOption(id = "u13_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Semalam turun salju, di dalam taman sangat indah."
    ),
    Exercise(
        id = "u13_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "雨后的 空气 非常 新鲜 真 舒服",
        pinyinPrompt = "Yǔhòude kōngqì fēicháng xīnxiān zhēn shūfu",
        audioText = "雨后的空气非常新鲜真舒服。",
        options = listOf(
            ExerciseOption(id = "u13_s5_p2_q7_o1", text = "Udara setelah hujan sangat segar, sungguh nyaman.", isCorrect = true),
            ExerciseOption(id = "u13_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Udara setelah hujan sangat segar, sungguh nyaman."
    ),
    Exercise(
        id = "u13_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Semalam turun salju, di dalam taman sangat indah.\" (arti 非常 = ________)",
        hanziPrompt = "昨天 晚上 下雪了 公园里 非常 美",
        pinyinPrompt = "Zuótiān wǎnshang xiàxuěle gōngyuánlǐ fēicháng měi",
        audioText = "昨天晚上下雪了公园里非常美。",
        options = listOf(
            ExerciseOption(id = "u13_s5_p2_q8_o1", text = "sangat", isCorrect = true),
            ExerciseOption(id = "u13_s5_p2_q8_o2", text = "cuaca", isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q8_o3", text = "hari", isCorrect = false),
            ExerciseOption(id = "u13_s5_p2_q8_o4", text = "bagaimana", isCorrect = false)
        ),
        correctAnswer = "sangat"
    ),
    Exercise(
        id = "u13_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Semalam turun salju, di dalam taman sangat indah.",
        audioText = "昨天晚上下雪了公园里非常美。",
        wordChips = listOf(
            WordChip(id = "u13_s5_p2_q9_c1", hanzi = "昨天", pinyin = "Zuótiān"),
            WordChip(id = "u13_s5_p2_q9_c2", hanzi = "晚上", pinyin = "wǎnshang"),
            WordChip(id = "u13_s5_p2_q9_c3", hanzi = "下雪了", pinyin = "xiàxuěle"),
            WordChip(id = "u13_s5_p2_q9_c4", hanzi = "公园里", pinyin = "gōngyuánlǐ"),
            WordChip(id = "u13_s5_p2_q9_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u13_s5_p2_q9_c6", hanzi = "美", pinyin = "měi")
        ),
        correctOrder = listOf("昨天", "晚上", "下雪了", "公园里", "非常", "美"),
        correctAnswer = "昨天晚上下雪了公园里非常美"
    ),
    Exercise(
        id = "u13_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Udara setelah hujan sangat segar, sungguh nyaman.",
        audioText = "雨后的空气非常新鲜真舒服。",
        wordChips = listOf(
            WordChip(id = "u13_s5_p2_q10_c1", hanzi = "雨后的", pinyin = "Yǔhòude"),
            WordChip(id = "u13_s5_p2_q10_c2", hanzi = "空气", pinyin = "kōngqì"),
            WordChip(id = "u13_s5_p2_q10_c3", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u13_s5_p2_q10_c4", hanzi = "新鲜", pinyin = "xīnxiān"),
            WordChip(id = "u13_s5_p2_q10_c5", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u13_s5_p2_q10_c6", hanzi = "舒服", pinyin = "shūfu")
        ),
        correctOrder = listOf("雨后的", "空气", "非常", "新鲜", "真", "舒服"),
        correctAnswer = "雨后的空气非常新鲜真舒服"
    )
)
