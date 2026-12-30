package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab194Stage7Part1Exercises = listOf(
    Exercise(
        id = "u194_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我用胶带把纸箱封好",
        targetPinyin = "Qǐng bāng wǒ yòng jiāodài bǎ zhǐxiāng fēng hǎo",
        targetTranslation = "Tolong bantu saya merekatkan kardus dengan lakban.",
        dialogueSpeakerText = "猫天生就会捉老鼠",
        dialogueSpeakerPinyin = "Māo tiānshēng jiù huì zhuō lǎoshǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("用:yòng", "纸箱:zhǐxiāng", "我:wǒ", "好:hǎo", "请:Qǐng", "把:bǎ", "帮:bāng", "封:fēng", "胶带:jiāodài"),
        correctAnswer = "请,帮,我,用,胶带,把,纸箱,封,好",
        audioToSpeak = "请帮我用胶带把纸箱封好"
    ),
    Exercise(
        id = "u194_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "猫天生就会捉老鼠",
        targetPinyin = "Māo tiānshēng jiù huì zhuō lǎoshǔ",
        targetTranslation = "Kucing secara alami pandai menangkap tikus.",
        dialogueSpeakerText = "请帮我用胶带把纸箱封好",
        dialogueSpeakerPinyin = "Qǐng bāng wǒ yòng jiāodài bǎ zhǐxiāng fēng hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("会:huì", "天生:tiānshēng", "老鼠:lǎoshǔ", "猫:Māo", "就:jiù", "捉:zhuō"),
        correctAnswer = "猫,天生,就,会,捉,老鼠",
        audioToSpeak = "猫天生就会捉老鼠"
    ),
    Exercise(
        id = "u194_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我用胶带把纸箱封好",
        targetPinyin = "Qǐng bāng wǒ yòng jiāodài bǎ zhǐxiāng fēng hǎo",
        targetTranslation = "Tolong bantu saya merekatkan kardus dengan lakban.",
        sentenceWithBlank = "____ 帮 我 用 胶带 把 纸箱 封 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "好:hǎo", "用:yòng", "纸箱:zhǐxiāng"),
        correctAnswer = "请,好",
        audioToSpeak = "请帮我用胶带把纸箱封好"
    ),
    Exercise(
        id = "u194_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "猫天生就会捉老鼠",
        targetPinyin = "Māo tiānshēng jiù huì zhuō lǎoshǔ",
        targetTranslation = "Kucing secara alami pandai menangkap tikus.",
        sentenceWithBlank = "____ 天生 就 会 捉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("猫:Māo", "老鼠:lǎoshǔ", "会:huì", "天生:tiānshēng"),
        correctAnswer = "猫,老鼠",
        audioToSpeak = "猫天生就会捉老鼠"
    ),
    Exercise(
        id = "u194_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胶带",
        targetPinyin = "jiāodài",
        targetTranslation = "selotip / lakban",
        correctAnswer = "selotip / lakban",
        audioToSpeak = "胶带",
        pictureOptions = listOf(
            PictureOption("u194_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u194_s7_p1_opt1_1", "selotip / lakban", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u194_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u194_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u194_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老鼠",
        targetPinyin = "lǎoshǔ",
        targetTranslation = "tikus",
        correctAnswer = "tikus",
        audioToSpeak = "老鼠",
        pictureOptions = listOf(
            PictureOption("u194_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u194_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u194_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u194_s7_p1_opt2_1", "tikus", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u194_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s7_p1_m3_1", "胶带", "jiāodài", "selotip / lakban"),
            MatchPairItem("u194_s7_p1_m3_2", "老鼠", "lǎoshǔ", "tikus")
        )
    ),

    Exercise(
        id = "u194_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selotip / lakban",
        sentenceWithBlank = "胶带 (________)",
        targetHanzi = "胶带",
        targetPinyin = "jiāodài",
        correctAnswer = "jiaodai",
        keyboardKeys = listOf("j", "i", "a", "o", "d", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "胶带"
    ),

    Exercise(
        id = "u194_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tikus",
        sentenceWithBlank = "老鼠 (________)",
        targetHanzi = "老鼠",
        targetPinyin = "lǎoshǔ",
        correctAnswer = "laoshu",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "u", "e", "i", "n", "g", "t", "m"),
        audioToSpeak = "老鼠"
    ),

    Exercise(
        id = "u194_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 用 胶带 把 纸箱 封 好",
        targetPinyin = "Qǐng bāng wǒ yòng jiāodài bǎ zhǐxiāng fēng hǎo",
        targetTranslation = "Tolong bantu saya merekatkan kardus dengan lakban.",
        correctAnswer = "Tolong bantu saya merekatkan kardus dengan lakban.",
        audioToSpeak = "请帮我用胶带把纸箱封好",
        options = listOf(
            "Tolong bantu saya merekatkan kardus dengan lakban.",
            "Apa pun yang terjadi persahabatan kita tetap sama.",
            "Kakak sebelum pensiun adalah seorang prajurit unggul.",
            "Di stasiun MRT khusus dipasang jalur tunanetra."
        )
    ),

    Exercise(
        id = "u194_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "猫 天生 就 会 捉 老鼠",
        targetPinyin = "Māo tiānshēng jiù huì zhuō lǎoshǔ",
        targetTranslation = "Kucing secara alami pandai menangkap tikus.",
        correctAnswer = "Kucing secara alami pandai menangkap tikus.",
        illustrationRes = 0,
        audioToSpeak = "猫天生就会捉老鼠",
        options = listOf(
            "Kucing secara alami pandai menangkap tikus.",
            "Akhir pekan saya suka bermalasan lebih lama di tempat tidur.",
            "Tolong bantu saya merekatkan kardus dengan lakban.",
            "Buku yang sobek bisa direkatkan dengan selotip bening."
        )
    ),

    Exercise(
        id = "u194_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya merekatkan kardus dengan lakban.",
        targetHanzi = "请 帮 我 用 胶带 把 纸箱 封 好",
        targetPinyin = "Qǐng bāng wǒ yòng jiāodài bǎ zhǐxiāng fēng hǎo",
        wordChips = listOf("用:yòng", "纸箱:zhǐxiāng", "我:wǒ", "好:hǎo", "请:Qǐng", "把:bǎ", "帮:bāng", "封:fēng", "胶带:jiāodài"),
        correctAnswer = "请,帮,我,用,胶带,把,纸箱,封,好",
        illustrationRes = 0,
        audioToSpeak = "请帮我用胶带把纸箱封好"
    ),

    Exercise(
        id = "u194_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kucing secara alami pandai menangkap tikus.",
        targetHanzi = "猫 天生 就 会 捉 老鼠",
        targetPinyin = "Māo tiānshēng jiù huì zhuō lǎoshǔ",
        wordChips = listOf("会:huì", "天生:tiānshēng", "老鼠:lǎoshǔ", "猫:Māo", "就:jiù", "捉:zhuō"),
        correctAnswer = "猫,天生,就,会,捉,老鼠",
        audioToSpeak = "猫天生就会捉老鼠"
    )
)

val bab194Stage7Part2Exercises = listOf(
    Exercise(
        id = "u194_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老鼠",
        targetPinyin = "lǎoshǔ",
        targetTranslation = "tikus",
        correctAnswer = "tikus",
        audioToSpeak = "老鼠",
        pictureOptions = listOf(
            PictureOption("u194_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u194_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u194_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u194_s7_p2_opt1_1", "tikus", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u194_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胶带",
        targetPinyin = "jiāodài",
        targetTranslation = "selotip / lakban",
        correctAnswer = "selotip / lakban",
        audioToSpeak = "胶带",
        pictureOptions = listOf(
            PictureOption("u194_s7_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u194_s7_p2_q2_pc1_opt4", "selotip / lakban", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u194_s7_p2_q2_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u194_s7_p2_q2_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u194_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s7_p2_m2_1", "胶带", "jiāodài", "selotip / lakban"),
            MatchPairItem("u194_s7_p2_m2_2", "老鼠", "lǎoshǔ", "tikus")
        )
    ),

    Exercise(
        id = "u194_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tikus",
        sentenceWithBlank = "老鼠 (________)",
        targetHanzi = "老鼠",
        targetPinyin = "lǎoshǔ",
        correctAnswer = "laoshu",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "u", "e", "i", "n", "g", "t", "m"),
        audioToSpeak = "老鼠"
    ),

    Exercise(
        id = "u194_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书 破 了 可以 用 透明 胶带 粘 一下",
        targetPinyin = "Shū pò le kěyǐ yòng tòumíng jiāodài zhān yíxià",
        targetTranslation = "Buku yang sobek bisa direkatkan dengan selotip bening.",
        correctAnswer = "Buku yang sobek bisa direkatkan dengan selotip bening.",
        audioToSpeak = "书破了可以用透明胶带粘一下",
        options = listOf(
            "Buku yang sobek bisa direkatkan dengan selotip bening.",
            "Kakak sebelum pensiun adalah seorang prajurit unggul.",
            "Di stasiun MRT khusus dipasang jalur tunanetra.",
            "Akhir pekan wisatawan di tepi Danau Barat sangat banyak."
        )
    ),

    Exercise(
        id = "u194_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "保持 厨房 干净 就 不会 招来 老鼠",
        targetPinyin = "Bǎochí chúfáng gānjìng jiù búhuì zhāolái lǎoshǔ",
        targetTranslation = "Menjaga dapur bersih tidak akan mengundang tikus.",
        correctAnswer = "Menjaga dapur bersih tidak akan mengundang tikus.",
        illustrationRes = 0,
        audioToSpeak = "保持厨房干净就不会招来老鼠",
        options = listOf(
            "Menjaga dapur bersih tidak akan mengundang tikus.",
            "Tolong bantu saya merekatkan kardus dengan lakban.",
            "Kucing secara alami pandai menangkap tikus.",
            "Buku yang sobek bisa direkatkan dengan selotip bening."
        )
    ),

    Exercise(
        id = "u194_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku yang sobek bisa direkatkan dengan selotip bening.",
        targetHanzi = "书 破 了 可以 用 透明 胶带 粘 一下",
        targetPinyin = "Shū pò le kěyǐ yòng tòumíng jiāodài zhān yíxià",
        wordChips = listOf("胶带:jiāodài", "透明:tòumíng", "了:le", "书:Shū", "用:yòng", "破:pò", "粘:zhān", "一下:yíxià", "可以:kěyǐ"),
        correctAnswer = "书,破,了,可以,用,透明,胶带,粘,一下",
        illustrationRes = 0,
        audioToSpeak = "书破了可以用透明胶带粘一下"
    ),

    Exercise(
        id = "u194_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga dapur bersih tidak akan mengundang tikus.",
        targetHanzi = "保持 厨房 干净 就 不会 招来 老鼠",
        targetPinyin = "Bǎochí chúfáng gānjìng jiù búhuì zhāolái lǎoshǔ",
        wordChips = listOf("招来:zhāolái", "就:jiù", "厨房:chúfáng", "老鼠:lǎoshǔ", "保持:Bǎochí", "不会:búhuì", "干净:gānjìng"),
        correctAnswer = "保持,厨房,干净,就,不会,招来,老鼠",
        audioToSpeak = "保持厨房干净就不会招来老鼠"
    )
)
