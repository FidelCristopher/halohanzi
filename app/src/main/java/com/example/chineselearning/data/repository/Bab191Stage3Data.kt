package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab191Stage3Part1Exercises = listOf(
    Exercise(
        id = "u191_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "要学会控制自己的消费欲望",
        targetPinyin = "Yào xuéhuì kòngzhì zìjǐ de xiāofèi yùwàng",
        targetTranslation = "Harus belajar mengendalikan hasrat belanja sendiri.",
        dialogueSpeakerText = "他急切地想知道面试结果",
        dialogueSpeakerPinyin = "Tā jíqiè de xiǎng zhīdào miànshì jiéguǒ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("自己:zìjǐ", "要:Yào", "学会:xuéhuì", "的:de", "控制:kòngzhì", "欲望:yùwàng", "消费:xiāofèi"),
        correctAnswer = "要,学会,控制,自己,的,消费,欲望",
        audioToSpeak = "要学会控制自己的消费欲望"
    ),
    Exercise(
        id = "u191_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他急切地想知道面试结果",
        targetPinyin = "Tā jíqiè de xiǎng zhīdào miànshì jiéguǒ",
        targetTranslation = "Dia tidak sabar ingin tahu hasil wawancara.",
        dialogueSpeakerText = "要学会控制自己的消费欲望",
        dialogueSpeakerPinyin = "Yào xuéhuì kòngzhì zìjǐ de xiāofèi yùwàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("面试:miànshì", "地:de", "急切:jíqiè", "想:xiǎng", "结果:jiéguǒ", "他:Tā", "知道:zhīdào"),
        correctAnswer = "他,急切,地,想,知道,面试,结果",
        audioToSpeak = "他急切地想知道面试结果"
    ),
    Exercise(
        id = "u191_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "要学会控制自己的消费欲望",
        targetPinyin = "Yào xuéhuì kòngzhì zìjǐ de xiāofèi yùwàng",
        targetTranslation = "Harus belajar mengendalikan hasrat belanja sendiri.",
        sentenceWithBlank = "____ 学会 控制 自己 的 消费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("要:Yào", "欲望:yùwàng", "自己:zìjǐ", "学会:xuéhuì"),
        correctAnswer = "要,欲望",
        audioToSpeak = "要学会控制自己的消费欲望"
    ),
    Exercise(
        id = "u191_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他急切地想知道面试结果",
        targetPinyin = "Tā jíqiè de xiǎng zhīdào miànshì jiéguǒ",
        targetTranslation = "Dia tidak sabar ingin tahu hasil wawancara.",
        sentenceWithBlank = "____ 急切 地 想 知道 面试 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "结果:jiéguǒ", "面试:miànshì", "地:de"),
        correctAnswer = "他,结果",
        audioToSpeak = "他急切地想知道面试结果"
    ),
    Exercise(
        id = "u191_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欲望",
        targetPinyin = "yùwàng",
        targetTranslation = "hasrat / keinginan kuat",
        correctAnswer = "hasrat / keinginan kuat",
        audioToSpeak = "欲望",
        pictureOptions = listOf(
            PictureOption("u191_s3_p1_opt1_1", "hasrat / keinginan kuat", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u191_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u191_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u191_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急切",
        targetPinyin = "jíqiè",
        targetTranslation = "sangat mendesak / tak sabar",
        correctAnswer = "sangat mendesak / tak sabar",
        audioToSpeak = "急切",
        pictureOptions = listOf(
            PictureOption("u191_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u191_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u191_s3_p1_opt2_1", "sangat mendesak / tak sabar", "", R.drawable.art_weather_snow, true),
            PictureOption("u191_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u191_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求职",
        targetPinyin = "qiúzhí",
        targetTranslation = "melamar pekerjaan",
        correctAnswer = "melamar pekerjaan",
        audioToSpeak = "求职",
        pictureOptions = listOf(
            PictureOption("u191_s3_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u191_s3_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u191_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u191_s3_p1_q3_pc1_opt3", "melamar pekerjaan", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u191_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s3_p1_m3_1", "欲望", "yùwàng", "hasrat / keinginan kuat"),
            MatchPairItem("u191_s3_p1_m3_2", "急切", "jíqiè", "sangat mendesak / tak sabar"),
            MatchPairItem("u191_s3_p1_m3_3", "求职", "qiúzhí", "melamar pekerjaan")
        )
    ),

    Exercise(
        id = "u191_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hasrat / keinginan kuat",
        sentenceWithBlank = "欲望 (________)",
        targetHanzi = "欲望",
        targetPinyin = "yùwàng",
        correctAnswer = "yuwang",
        keyboardKeys = listOf("y", "u", "w", "a", "n", "g", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "欲望"
    ),

    Exercise(
        id = "u191_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat mendesak / tak sabar",
        sentenceWithBlank = "急切 (________)",
        targetHanzi = "急切",
        targetPinyin = "jíqiè",
        correctAnswer = "jiqie",
        keyboardKeys = listOf("j", "i", "q", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "急切"
    ),

    Exercise(
        id = "u191_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "要 学会 控制 自己 的 消费 欲望",
        targetPinyin = "Yào xuéhuì kòngzhì zìjǐ de xiāofèi yùwàng",
        targetTranslation = "Harus belajar mengendalikan hasrat belanja sendiri.",
        correctAnswer = "Harus belajar mengendalikan hasrat belanja sendiri.",
        audioToSpeak = "要学会控制自己的消费欲望",
        options = listOf(
            "Harus belajar mengendalikan hasrat belanja sendiri.",
            "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
            "Dia tidak sabar ingin tahu hasil wawancara.",
            "Musim kelulusan adalah puncak mahasiswa melamar kerja."
        )
    ),

    Exercise(
        id = "u191_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 急切 地 想 知道 面试 结果",
        targetPinyin = "Tā jíqiè de xiǎng zhīdào miànshì jiéguǒ",
        targetTranslation = "Dia tidak sabar ingin tahu hasil wawancara.",
        correctAnswer = "Dia tidak sabar ingin tahu hasil wawancara.",
        illustrationRes = 0,
        audioToSpeak = "他急切地想知道面试结果",
        options = listOf(
            "Dia tidak sabar ingin tahu hasil wawancara.",
            "Melihat daun merah saya langsung teringat musim gugur.",
            "Jangan selalu menyerap emosi negatif.",
            "Model baju ini sebenarnya cukup bagus."
        )
    ),

    Exercise(
        id = "u191_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harus belajar mengendalikan hasrat belanja sendiri.",
        targetHanzi = "要 学会 控制 自己 的 消费 欲望",
        targetPinyin = "Yào xuéhuì kòngzhì zìjǐ de xiāofèi yùwàng",
        wordChips = listOf("自己:zìjǐ", "要:Yào", "学会:xuéhuì", "的:de", "控制:kòngzhì", "欲望:yùwàng", "消费:xiāofèi"),
        correctAnswer = "要,学会,控制,自己,的,消费,欲望",
        illustrationRes = 0,
        audioToSpeak = "要学会控制自己的消费欲望"
    ),

    Exercise(
        id = "u191_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak sabar ingin tahu hasil wawancara.",
        targetHanzi = "他 急切 地 想 知道 面试 结果",
        targetPinyin = "Tā jíqiè de xiǎng zhīdào miànshì jiéguǒ",
        wordChips = listOf("面试:miànshì", "地:de", "急切:jíqiè", "想:xiǎng", "结果:jiéguǒ", "他:Tā", "知道:zhīdào"),
        correctAnswer = "他,急切,地,想,知道,面试,结果",
        audioToSpeak = "他急切地想知道面试结果"
    )
)

val bab191Stage3Part2Exercises = listOf(
    Exercise(
        id = "u191_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急切",
        targetPinyin = "jíqiè",
        targetTranslation = "sangat mendesak / tak sabar",
        correctAnswer = "sangat mendesak / tak sabar",
        audioToSpeak = "急切",
        pictureOptions = listOf(
            PictureOption("u191_s3_p2_opt1_1", "sangat mendesak / tak sabar", "", R.drawable.art_weather_snow, true),
            PictureOption("u191_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u191_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u191_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u191_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求职",
        targetPinyin = "qiúzhí",
        targetTranslation = "melamar pekerjaan",
        correctAnswer = "melamar pekerjaan",
        audioToSpeak = "求职",
        pictureOptions = listOf(
            PictureOption("u191_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u191_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u191_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u191_s3_p2_opt2_1", "melamar pekerjaan", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u191_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欲望",
        targetPinyin = "yùwàng",
        targetTranslation = "hasrat / keinginan kuat",
        correctAnswer = "hasrat / keinginan kuat",
        audioToSpeak = "欲望",
        pictureOptions = listOf(
            PictureOption("u191_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u191_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u191_s3_p2_q3_pc1_opt3", "hasrat / keinginan kuat", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u191_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s3_p2_m3_1", "欲望", "yùwàng", "hasrat / keinginan kuat"),
            MatchPairItem("u191_s3_p2_m3_2", "急切", "jíqiè", "sangat mendesak / tak sabar"),
            MatchPairItem("u191_s3_p2_m3_3", "求职", "qiúzhí", "melamar pekerjaan")
        )
    ),

    Exercise(
        id = "u191_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat mendesak / tak sabar",
        sentenceWithBlank = "急切 (________)",
        targetHanzi = "急切",
        targetPinyin = "jíqiè",
        correctAnswer = "jiqie",
        keyboardKeys = listOf("j", "i", "q", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "急切"
    ),

    Exercise(
        id = "u191_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melamar pekerjaan",
        sentenceWithBlank = "求职 (________)",
        targetHanzi = "求职",
        targetPinyin = "qiúzhí",
        correctAnswer = "qiuzhi",
        keyboardKeys = listOf("q", "i", "u", "z", "h", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "求职"
    ),

    Exercise(
        id = "u191_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "毕业 季 是 大学生 求职 的 高峰期",
        targetPinyin = "Bìyè jì shì dàxuéshēng qiúzhí de gāofēngqī",
        targetTranslation = "Musim kelulusan adalah puncak mahasiswa melamar kerja.",
        correctAnswer = "Musim kelulusan adalah puncak mahasiswa melamar kerja.",
        audioToSpeak = "毕业季是大学生求职的高峰期",
        options = listOf(
            "Musim kelulusan adalah puncak mahasiswa melamar kerja.",
            "Harus belajar mengendalikan hasrat belanja sendiri.",
            "Dia tidak sabar ingin tahu hasil wawancara.",
            "Saat melamar kerja CV harus ditulis ringkas dan jelas."
        )
    ),

    Exercise(
        id = "u191_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "求职 时 简历 要 写 得 简洁 清楚",
        targetPinyin = "Qiúzhí shí jiǎnlì yào xiě de jiǎnjié qīngchu",
        targetTranslation = "Saat melamar kerja CV harus ditulis ringkas dan jelas.",
        correctAnswer = "Saat melamar kerja CV harus ditulis ringkas dan jelas.",
        illustrationRes = 0,
        audioToSpeak = "求职时简历要写得简洁清楚",
        options = listOf(
            "Saat melamar kerja CV harus ditulis ringkas dan jelas.",
            "Jangan selalu menyerap emosi negatif.",
            "Model baju ini sebenarnya cukup bagus.",
            "Begadang berlebihan membawa banyak dampak negatif."
        )
    ),

    Exercise(
        id = "u191_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim kelulusan adalah puncak mahasiswa melamar kerja.",
        targetHanzi = "毕业 季 是 大学生 求职 的 高峰期",
        targetPinyin = "Bìyè jì shì dàxuéshēng qiúzhí de gāofēngqī",
        wordChips = listOf("大学生:dàxuéshēng", "季:jì", "毕业:Bìyè", "是:shì", "求职:qiúzhí", "高峰期:gāofēngqī", "的:de"),
        correctAnswer = "毕业,季,是,大学生,求职,的,高峰期",
        illustrationRes = 0,
        audioToSpeak = "毕业季是大学生求职的高峰期"
    ),

    Exercise(
        id = "u191_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat melamar kerja CV harus ditulis ringkas dan jelas.",
        targetHanzi = "求职 时 简历 要 写 得 简洁 清楚",
        targetPinyin = "Qiúzhí shí jiǎnlì yào xiě de jiǎnjié qīngchu",
        wordChips = listOf("简历:jiǎnlì", "要:yào", "时:shí", "写:xiě", "得:de", "清楚:qīngchu", "求职:Qiúzhí", "简洁:jiǎnjié"),
        correctAnswer = "求职,时,简历,要,写,得,简洁,清楚",
        audioToSpeak = "求职时简历要写得简洁清楚"
    )
)
