package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage6Part1Exercises = listOf(
    Exercise(
        id = "u156_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想尝试一下。",
        targetPinyin = "Wǒ xiǎng chángshì yíxià.",
        targetTranslation = "Saya ingin mencoba sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "尝试:chángshì", "想:xiǎng", "一下。:yíxià."),
        correctAnswer = "我,想,尝试,一下。",
        audioToSpeak = "我想尝试一下。"
    ),
    Exercise(
        id = "u156_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个应用很好用。",
        targetPinyin = "Zhège yìngyòng hěn hǎoyòng.",
        targetTranslation = "Aplikasi ini sangat mudah digunakan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "这个:Zhège", "应用:yìngyòng", "好用。:hǎoyòng."),
        correctAnswer = "这个,应用,很,好用。",
        audioToSpeak = "这个应用很好用。"
    ),
    Exercise(
        id = "u156_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想尝试一下。",
        targetPinyin = "Wǒ xiǎng chángshì yíxià.",
        targetTranslation = "Saya ingin mencoba sebentar.",
        sentenceWithBlank = "____ 想 尝试 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "一下。:yíxià.", "尝试:chángshì", "想:xiǎng"),
        correctAnswer = "我,一下。",
        audioToSpeak = "我想尝试一下。"
    ),
    Exercise(
        id = "u156_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个应用很好用。",
        targetPinyin = "Zhège yìngyòng hěn hǎoyòng.",
        targetTranslation = "Aplikasi ini sangat mudah digunakan.",
        sentenceWithBlank = "____ 应用 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好用。:hǎoyòng.", "很:hěn", "应用:yìngyòng"),
        correctAnswer = "这个,好用。",
        audioToSpeak = "这个应用很好用。"
    ),
    Exercise(
        id = "u156_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尝试",
        targetPinyin = "chángshì",
        targetTranslation = "Mencoba",
        correctAnswer = "Mencoba",
        audioToSpeak = "尝试",
        pictureOptions = listOf(
            PictureOption("u156_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u156_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u156_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u156_s6_p1_opt1_1", "Mencoba", "", R.drawable.art_food_restaurant, true)
        )
    ),

    Exercise(
        id = "u156_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应用",
        targetPinyin = "yìngyòng",
        targetTranslation = "Menerapkan / aplikasi",
        correctAnswer = "Menerapkan / aplikasi",
        audioToSpeak = "应用",
        pictureOptions = listOf(
            PictureOption("u156_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u156_s6_p1_opt2_1", "Menerapkan / aplikasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u156_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u156_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面向",
        targetPinyin = "miànxiàng",
        targetTranslation = "Berorientasi pada",
        correctAnswer = "Berorientasi pada",
        audioToSpeak = "面向",
        pictureOptions = listOf(
            PictureOption("u156_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u156_s6_p1_q3_pc1_opt2", "Berorientasi pada", "", R.drawable.art_food_noodles, true),
            PictureOption("u156_s6_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u156_s6_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u156_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s6_p1_m3_1", "尝试", "chángshì", "Mencoba"),
            MatchPairItem("u156_s6_p1_m3_2", "应用", "yìngyòng", "Menerapkan / aplikasi"),
            MatchPairItem("u156_s6_p1_m3_3", "面向", "miànxiàng", "Berorientasi pada")
        )
    ),

    Exercise(
        id = "u156_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencoba",
        sentenceWithBlank = "尝试 (________)",
        targetHanzi = "尝试",
        targetPinyin = "chángshì",
        correctAnswer = "changshi",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "尝试"
    ),

    Exercise(
        id = "u156_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerapkan / aplikasi",
        sentenceWithBlank = "应用 (________)",
        targetHanzi = "应用",
        targetPinyin = "yìngyòng",
        correctAnswer = "yingyong",
        keyboardKeys = listOf("y", "i", "n", "g", "o", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "应用"
    ),

    Exercise(
        id = "u156_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 尝试 一下。",
        targetPinyin = "Wǒ xiǎng chángshì yíxià.",
        targetTranslation = "Saya ingin mencoba sebentar.",
        correctAnswer = "Saya ingin mencoba sebentar.",
        audioToSpeak = "我想尝试一下。",
        options = listOf(
            "Saya ingin mencoba sebentar.",
            "Industri ini sangat bagus.",
            "Saya ingin meningkatkan kemampuan diri sendiri.",
            "Gaji di industri ini sedang meningkat."
        )
    ),

    Exercise(
        id = "u156_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 应用 很 好用。",
        targetPinyin = "Zhège yìngyòng hěn hǎoyòng.",
        targetTranslation = "Aplikasi ini sangat mudah digunakan.",
        correctAnswer = "Aplikasi ini sangat mudah digunakan.",
        illustrationRes = 0,
        audioToSpeak = "这个应用很好用。",
        options = listOf(
            "Aplikasi ini sangat mudah digunakan.",
            "Saya ingin mencoba sebentar.",
            "Kursus ini ditujukan untuk semua siswa.",
            "Kita bisa mencoba metode yang baru."
        )
    ),

    Exercise(
        id = "u156_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin mencoba sebentar.",
        targetHanzi = "我 想 尝试 一下。",
        targetPinyin = "Wǒ xiǎng chángshì yíxià.",
        wordChips = listOf("我:Wǒ", "尝试:chángshì", "想:xiǎng", "一下。:yíxià."),
        correctAnswer = "我,想,尝试,一下。",
        illustrationRes = 0,
        audioToSpeak = "我想尝试一下。"
    ),

    Exercise(
        id = "u156_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aplikasi ini sangat mudah digunakan.",
        targetHanzi = "这个 应用 很 好用。",
        targetPinyin = "Zhège yìngyòng hěn hǎoyòng.",
        wordChips = listOf("很:hěn", "这个:Zhège", "应用:yìngyòng", "好用。:hǎoyòng."),
        correctAnswer = "这个,应用,很,好用。",
        audioToSpeak = "这个应用很好用。"
    )
)

val bab156Stage6Part2Exercises = listOf(
    Exercise(
        id = "u156_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应用",
        targetPinyin = "yìngyòng",
        targetTranslation = "Menerapkan / aplikasi",
        correctAnswer = "Menerapkan / aplikasi",
        audioToSpeak = "应用",
        pictureOptions = listOf(
            PictureOption("u156_s6_p2_opt1_1", "Menerapkan / aplikasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u156_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u156_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u156_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面向",
        targetPinyin = "miànxiàng",
        targetTranslation = "Berorientasi pada",
        correctAnswer = "Berorientasi pada",
        audioToSpeak = "面向",
        pictureOptions = listOf(
            PictureOption("u156_s6_p2_opt2_1", "Berorientasi pada", "", R.drawable.art_food_noodles, true),
            PictureOption("u156_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u156_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u156_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u156_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尝试",
        targetPinyin = "chángshì",
        targetTranslation = "Mencoba",
        correctAnswer = "Mencoba",
        audioToSpeak = "尝试",
        pictureOptions = listOf(
            PictureOption("u156_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u156_s6_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u156_s6_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u156_s6_p2_q3_pc1_opt1", "Mencoba", "", R.drawable.art_food_restaurant, true)
        )
    ),
    Exercise(
        id = "u156_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s6_p2_m3_1", "尝试", "chángshì", "Mencoba"),
            MatchPairItem("u156_s6_p2_m3_2", "应用", "yìngyòng", "Menerapkan / aplikasi"),
            MatchPairItem("u156_s6_p2_m3_3", "面向", "miànxiàng", "Berorientasi pada")
        )
    ),

    Exercise(
        id = "u156_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerapkan / aplikasi",
        sentenceWithBlank = "应用 (________)",
        targetHanzi = "应用",
        targetPinyin = "yìngyòng",
        correctAnswer = "yingyong",
        keyboardKeys = listOf("y", "i", "n", "g", "o", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "应用"
    ),

    Exercise(
        id = "u156_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berorientasi pada",
        sentenceWithBlank = "面向 (________)",
        targetHanzi = "面向",
        targetPinyin = "miànxiàng",
        correctAnswer = "mianxiang",
        keyboardKeys = listOf("m", "i", "a", "n", "x", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "面向"
    ),

    Exercise(
        id = "u156_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 课程 面向 所有 学生。",
        targetPinyin = "Zhège kèchéng miànxiàng suǒyǒu xuéshēng.",
        targetTranslation = "Kursus ini ditujukan untuk semua siswa.",
        correctAnswer = "Kursus ini ditujukan untuk semua siswa.",
        audioToSpeak = "这个课程面向所有学生。",
        options = listOf(
            "Kursus ini ditujukan untuk semua siswa.",
            "Saya ingin meningkatkan kemampuan diri sendiri.",
            "Gaji di industri ini sedang meningkat.",
            "Wartawan mewawancarainya."
        )
    ),

    Exercise(
        id = "u156_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 可以 尝试 新 的 方法。",
        targetPinyin = "Wǒmen kěyǐ chángshì xīn de fāngfǎ.",
        targetTranslation = "Kita bisa mencoba metode yang baru.",
        correctAnswer = "Kita bisa mencoba metode yang baru.",
        illustrationRes = 0,
        audioToSpeak = "我们可以尝试新的方法。",
        options = listOf(
            "Kita bisa mencoba metode yang baru.",
            "Aplikasi ini sangat mudah digunakan.",
            "Kursus ini ditujukan untuk semua siswa.",
            "Kami mendayung perahu bersama."
        )
    ),

    Exercise(
        id = "u156_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kursus ini ditujukan untuk semua siswa.",
        targetHanzi = "这个 课程 面向 所有 学生。",
        targetPinyin = "Zhège kèchéng miànxiàng suǒyǒu xuéshēng.",
        wordChips = listOf("课程:kèchéng", "学生。:xuéshēng.", "所有:suǒyǒu", "面向:miànxiàng", "这个:Zhège"),
        correctAnswer = "这个,课程,面向,所有,学生。",
        illustrationRes = 0,
        audioToSpeak = "这个课程面向所有学生。"
    ),

    Exercise(
        id = "u156_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita bisa mencoba metode yang baru.",
        targetHanzi = "我们 可以 尝试 新 的 方法。",
        targetPinyin = "Wǒmen kěyǐ chángshì xīn de fāngfǎ.",
        wordChips = listOf("可以:kěyǐ", "方法。:fāngfǎ.", "新:xīn", "尝试:chángshì", "的:de", "我们:Wǒmen"),
        correctAnswer = "我们,可以,尝试,新,的,方法。",
        audioToSpeak = "我们可以尝试新的方法。"
    )
)
