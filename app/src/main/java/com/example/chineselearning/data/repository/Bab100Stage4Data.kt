package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage4Part1Exercises = listOf(
    Exercise(
        id = "u100_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个箱子很重。",
        targetPinyin = "Zhège xiāngzi hěn zhòng.",
        targetTranslation = "Koper ini sangat berat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "箱子:xiāngzi", "重。:zhòng.", "很:hěn"),
        correctAnswer = "这个,箱子,很,重。",
        audioToSpeak = "这个箱子很重。"
    ),
    Exercise(
        id = "u100_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的手表很准。",
        targetPinyin = "Nǐde shǒubiǎo hěn zhǔn.",
        targetTranslation = "Jam tanganmu sangat akurat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("准。:zhǔn.", "很:hěn", "手表:shǒubiǎo", "你的:Nǐde"),
        correctAnswer = "你的,手表,很,准。",
        audioToSpeak = "你的手表很准。"
    ),
    Exercise(
        id = "u100_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个箱子很重。",
        targetPinyin = "Zhège xiāngzi hěn zhòng.",
        targetTranslation = "Koper ini sangat berat.",
        sentenceWithBlank = "____ 箱子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "重。:zhòng.", "箱子:xiāngzi", "很:hěn"),
        correctAnswer = "这个,重。",
        audioToSpeak = "这个箱子很重。"
    ),
    Exercise(
        id = "u100_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的手表很准。",
        targetPinyin = "Nǐde shǒubiǎo hěn zhǔn.",
        targetTranslation = "Jam tanganmu sangat akurat.",
        sentenceWithBlank = "____ 手表 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你的:Nǐde", "准。:zhǔn.", "很:hěn", "手表:shǒubiǎo"),
        correctAnswer = "你的,准。",
        audioToSpeak = "你的手表很准。"
    ),
    Exercise(
        id = "u100_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准",
        targetPinyin = "zhǔn",
        targetTranslation = "Akurat / tepat",
        correctAnswer = "Akurat / tepat",
        audioToSpeak = "准",
        pictureOptions = listOf(
            PictureOption("u100_s4_p1_opt1_1", "Akurat / tepat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u100_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u100_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u100_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重",
        targetPinyin = "zhòng",
        targetTranslation = "Berat / bobot",
        correctAnswer = "Berat / bobot",
        audioToSpeak = "重",
        pictureOptions = listOf(
            PictureOption("u100_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u100_s4_p1_opt2_1", "Berat / bobot", "", R.drawable.art_body_height, true),
            PictureOption("u100_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u100_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u100_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺",
        targetPinyin = "quē",
        targetTranslation = "Kekurangan",
        correctAnswer = "Kekurangan",
        audioToSpeak = "缺",
        pictureOptions = listOf(
            PictureOption("u100_s4_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u100_s4_p1_q3_pc1_opt2", "Kekurangan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u100_s4_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u100_s4_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u100_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s4_p1_m3_1", "准", "zhǔn", "Akurat / tepat"),
            MatchPairItem("u100_s4_p1_m3_2", "重", "zhòng", "Berat / bobot"),
            MatchPairItem("u100_s4_p1_m3_3", "缺", "quē", "Kekurangan")
        )
    ),

    Exercise(
        id = "u100_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akurat / tepat",
        sentenceWithBlank = "准 (________)",
        targetHanzi = "准",
        targetPinyin = "zhǔn",
        correctAnswer = "zhun",
        keyboardKeys = listOf("z", "h", "u", "n", "a", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "准"
    ),

    Exercise(
        id = "u100_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berat / bobot",
        sentenceWithBlank = "重 (________)",
        targetHanzi = "重",
        targetPinyin = "zhòng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "重"
    ),

    Exercise(
        id = "u100_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 箱子 很 重。",
        targetPinyin = "Zhège xiāngzi hěn zhòng.",
        targetTranslation = "Koper ini sangat berat.",
        correctAnswer = "Koper ini sangat berat.",
        audioToSpeak = "这个箱子很重。",
        options = listOf(
            "Koper ini sangat berat.",
            "Tas ini sungguh sepadan harganya!",
            "Setiap orang memiliki kelebihannya masing-masing.",
            "Buku ini sangat bagus, sepadan dengan harganya."
        )
    ),

    Exercise(
        id = "u100_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你的 手表 很 准。",
        targetPinyin = "Nǐde shǒubiǎo hěn zhǔn.",
        targetTranslation = "Jam tanganmu sangat akurat.",
        correctAnswer = "Jam tanganmu sangat akurat.",
        illustrationRes = 0,
        audioToSpeak = "你的手表很准。",
        options = listOf(
            "Jam tanganmu sangat akurat.",
            "Tas sekolah terlalu berat, aku bantu ya.",
            "Aku membeli apel dan buah-buahan lain.",
            "Silakan cari orang yang lain."
        )
    ),

    Exercise(
        id = "u100_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Koper ini sangat berat.",
        targetHanzi = "这个 箱子 很 重。",
        targetPinyin = "Zhège xiāngzi hěn zhòng.",
        wordChips = listOf("这个:Zhège", "箱子:xiāngzi", "重。:zhòng.", "很:hěn"),
        correctAnswer = "这个,箱子,很,重。",
        illustrationRes = 0,
        audioToSpeak = "这个箱子很重。"
    ),

    Exercise(
        id = "u100_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jam tanganmu sangat akurat.",
        targetHanzi = "你的 手表 很 准。",
        targetPinyin = "Nǐde shǒubiǎo hěn zhǔn.",
        wordChips = listOf("准。:zhǔn.", "很:hěn", "手表:shǒubiǎo", "你的:Nǐde"),
        correctAnswer = "你的,手表,很,准。",
        audioToSpeak = "你的手表很准。"
    )
)

val bab100Stage4Part2Exercises = listOf(
    Exercise(
        id = "u100_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重",
        targetPinyin = "zhòng",
        targetTranslation = "Berat / bobot",
        correctAnswer = "Berat / bobot",
        audioToSpeak = "重",
        pictureOptions = listOf(
            PictureOption("u100_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u100_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u100_s4_p2_opt1_1", "Berat / bobot", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u100_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺",
        targetPinyin = "quē",
        targetTranslation = "Kekurangan",
        correctAnswer = "Kekurangan",
        audioToSpeak = "缺",
        pictureOptions = listOf(
            PictureOption("u100_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u100_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u100_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u100_s4_p2_opt2_1", "Kekurangan", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u100_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准",
        targetPinyin = "zhǔn",
        targetTranslation = "Akurat / tepat",
        correctAnswer = "Akurat / tepat",
        audioToSpeak = "准",
        pictureOptions = listOf(
            PictureOption("u100_s4_p2_q3_pc1_opt3", "Akurat / tepat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s4_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u100_s4_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u100_s4_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u100_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s4_p2_m3_1", "准", "zhǔn", "Akurat / tepat"),
            MatchPairItem("u100_s4_p2_m3_2", "重", "zhòng", "Berat / bobot"),
            MatchPairItem("u100_s4_p2_m3_3", "缺", "quē", "Kekurangan")
        )
    ),

    Exercise(
        id = "u100_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berat / bobot",
        sentenceWithBlank = "重 (________)",
        targetHanzi = "重",
        targetPinyin = "zhòng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "重"
    ),

    Exercise(
        id = "u100_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kekurangan",
        sentenceWithBlank = "缺 (________)",
        targetHanzi = "缺",
        targetPinyin = "quē",
        correctAnswer = "que",
        keyboardKeys = listOf("q", "u", "e", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "缺"
    ),

    Exercise(
        id = "u100_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 缺 水， 大家 要 节约。",
        targetPinyin = "Zhèlǐ quē shuǐ, dàjiā yào jiéyuē.",
        targetTranslation = "Di sini kekurangan air, semua harus berhemat.",
        correctAnswer = "Di sini kekurangan air, semua harus berhemat.",
        audioToSpeak = "这里缺水，大家要节约。",
        options = listOf(
            "Di sini kekurangan air, semua harus berhemat.",
            "Setiap orang memiliki kelebihannya masing-masing.",
            "Buku ini sangat bagus, sepadan dengan harganya.",
            "Koper ini sangat berat."
        )
    ),

    Exercise(
        id = "u100_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "书包 太 重 了， 我 帮你。",
        targetPinyin = "Shūbāo tài zhòng le, wǒ bāngnǐ.",
        targetTranslation = "Tas sekolah terlalu berat, aku bantu ya.",
        correctAnswer = "Tas sekolah terlalu berat, aku bantu ya.",
        illustrationRes = 0,
        audioToSpeak = "书包太重了，我帮你。",
        options = listOf(
            "Tas sekolah terlalu berat, aku bantu ya.",
            "Aku membeli apel dan buah-buahan lain.",
            "Silakan cari orang yang lain.",
            "Pertama harus aman, kedua harus cepat."
        )
    ),

    Exercise(
        id = "u100_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini kekurangan air, semua harus berhemat.",
        targetHanzi = "这里 缺 水， 大家 要 节约。",
        targetPinyin = "Zhèlǐ quē shuǐ, dàjiā yào jiéyuē.",
        wordChips = listOf("缺:quē", "节约。:jiéyuē.", "这里:Zhèlǐ", "水，:shuǐ,", "大家:dàjiā", "要:yào"),
        correctAnswer = "这里,缺,水，,大家,要,节约。",
        illustrationRes = 0,
        audioToSpeak = "这里缺水，大家要节约。"
    ),

    Exercise(
        id = "u100_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tas sekolah terlalu berat, aku bantu ya.",
        targetHanzi = "书包 太 重 了， 我 帮你。",
        targetPinyin = "Shūbāo tài zhòng le, wǒ bāngnǐ.",
        wordChips = listOf("书包:Shūbāo", "我:wǒ", "帮你。:bāngnǐ.", "太:tài", "重:zhòng", "了，:le,"),
        correctAnswer = "书包,太,重,了，,我,帮你。",
        audioToSpeak = "书包太重了，我帮你。"
    )
)
