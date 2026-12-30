package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab73Stage1Part1Exercises = listOf(
    Exercise(
        id = "u73_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的生意很好。",
        targetPinyin = "Tāde shēngyi hěn hǎo.",
        targetTranslation = "Bisnisnya sangat lancar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他的:Tāde", "很:hěn", "生意:shēngyi", "好。:hǎo."),
        correctAnswer = "他的,生意,很,好。",
        audioToSpeak = "他的生意很好。"
    ),
    Exercise(
        id = "u73_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年赚了不少钱。",
        targetPinyin = "Jīnnián zhuàn le bùshǎoqián.",
        targetTranslation = "Tahun ini menghasilkan cukup banyak uang.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("赚:zhuàn", "不少钱。:bùshǎoqián.", "了:le", "今年:Jīnnián"),
        correctAnswer = "今年,赚,了,不少钱。",
        audioToSpeak = "今年赚了不少钱。"
    ),
    Exercise(
        id = "u73_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的生意很好。",
        targetPinyin = "Tāde shēngyi hěn hǎo.",
        targetTranslation = "Bisnisnya sangat lancar.",
        sentenceWithBlank = "____ 生意 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "好。:hǎo.", "很:hěn", "生意:shēngyi"),
        correctAnswer = "他的,好。",
        audioToSpeak = "他的生意很好。"
    ),
    Exercise(
        id = "u73_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年赚了不少钱。",
        targetPinyin = "Jīnnián zhuàn le bùshǎoqián.",
        targetTranslation = "Tahun ini menghasilkan cukup banyak uang.",
        sentenceWithBlank = "____ 赚 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "不少钱。:bùshǎoqián.", "赚:zhuàn", "了:le"),
        correctAnswer = "今年,不少钱。",
        audioToSpeak = "今年赚了不少钱。"
    ),
    Exercise(
        id = "u73_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生意",
        targetPinyin = "shēngyi",
        targetTranslation = "Bisnis / dagang",
        correctAnswer = "Bisnis / dagang",
        audioToSpeak = "生意",
        pictureOptions = listOf(
            PictureOption("u73_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u73_s1_p1_opt1_1", "Bisnis / dagang", "", R.drawable.art_person_murid, true),
            PictureOption("u73_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u73_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u73_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市场",
        targetPinyin = "shìchǎng",
        targetTranslation = "Pasar",
        correctAnswer = "Pasar",
        audioToSpeak = "市场",
        pictureOptions = listOf(
            PictureOption("u73_s1_p1_opt2_1", "Pasar", "", R.drawable.art_fam_home, true),
            PictureOption("u73_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u73_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u73_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u73_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赚",
        targetPinyin = "zhuàn",
        targetTranslation = "Menghasilkan untung",
        correctAnswer = "Menghasilkan untung",
        audioToSpeak = "赚",
        pictureOptions = listOf(
            PictureOption("u73_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u73_s1_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u73_s1_p1_q3_pc1_opt2", "Menghasilkan untung", "", R.drawable.art_target_goal, true),
            PictureOption("u73_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u73_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s1_p1_m3_1", "生意", "shēngyi", "Bisnis / dagang"),
            MatchPairItem("u73_s1_p1_m3_2", "市场", "shìchǎng", "Pasar"),
            MatchPairItem("u73_s1_p1_m3_3", "赚", "zhuàn", "Menghasilkan untung")
        )
    ),

    Exercise(
        id = "u73_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bisnis / dagang",
        sentenceWithBlank = "生意 (________)",
        targetHanzi = "生意",
        targetPinyin = "shēngyi",
        correctAnswer = "shengyi",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "y", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "生意"
    ),

    Exercise(
        id = "u73_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pasar",
        sentenceWithBlank = "市场 (________)",
        targetHanzi = "市场",
        targetPinyin = "shìchǎng",
        correctAnswer = "shichang",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "市场"
    ),

    Exercise(
        id = "u73_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他的 生意 很 好。",
        targetPinyin = "Tāde shēngyi hěn hǎo.",
        targetTranslation = "Bisnisnya sangat lancar.",
        correctAnswer = "Bisnisnya sangat lancar.",
        audioToSpeak = "他的生意很好。",
        options = listOf(
            "Bisnisnya sangat lancar.",
            "Iklan ini sangat menarik.",
            "Persaingan pasar sangat ketat.",
            "Produk baru menarik banyak pelanggan."
        )
    ),

    Exercise(
        id = "u73_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 赚 了 不少钱。",
        targetPinyin = "Jīnnián zhuàn le bùshǎoqián.",
        targetTranslation = "Tahun ini menghasilkan cukup banyak uang.",
        correctAnswer = "Tahun ini menghasilkan cukup banyak uang.",
        illustrationRes = 0,
        audioToSpeak = "今年赚了不少钱。",
        options = listOf(
            "Tahun ini menghasilkan cukup banyak uang.",
            "Produk baru menarik banyak pelanggan.",
            "Perusahaan memasang iklan di televisi.",
            "Hotel menyediakan sarapan gratis."
        )
    ),

    Exercise(
        id = "u73_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bisnisnya sangat lancar.",
        targetHanzi = "他的 生意 很 好。",
        targetPinyin = "Tāde shēngyi hěn hǎo.",
        wordChips = listOf("他的:Tāde", "很:hěn", "生意:shēngyi", "好。:hǎo."),
        correctAnswer = "他的,生意,很,好。",
        illustrationRes = 0,
        audioToSpeak = "他的生意很好。"
    ),

    Exercise(
        id = "u73_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini menghasilkan cukup banyak uang.",
        targetHanzi = "今年 赚 了 不少钱。",
        targetPinyin = "Jīnnián zhuàn le bùshǎoqián.",
        wordChips = listOf("赚:zhuàn", "不少钱。:bùshǎoqián.", "了:le", "今年:Jīnnián"),
        correctAnswer = "今年,赚,了,不少钱。",
        audioToSpeak = "今年赚了不少钱。"
    )
)

val bab73Stage1Part2Exercises = listOf(
    Exercise(
        id = "u73_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市场",
        targetPinyin = "shìchǎng",
        targetTranslation = "Pasar",
        correctAnswer = "Pasar",
        audioToSpeak = "市场",
        pictureOptions = listOf(
            PictureOption("u73_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u73_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u73_s1_p2_opt1_1", "Pasar", "", R.drawable.art_fam_home, true),
            PictureOption("u73_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u73_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赚",
        targetPinyin = "zhuàn",
        targetTranslation = "Menghasilkan untung",
        correctAnswer = "Menghasilkan untung",
        audioToSpeak = "赚",
        pictureOptions = listOf(
            PictureOption("u73_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u73_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u73_s1_p2_opt2_1", "Menghasilkan untung", "", R.drawable.art_target_goal, true),
            PictureOption("u73_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u73_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生意",
        targetPinyin = "shēngyi",
        targetTranslation = "Bisnis / dagang",
        correctAnswer = "Bisnis / dagang",
        audioToSpeak = "生意",
        pictureOptions = listOf(
            PictureOption("u73_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u73_s1_p2_q3_pc1_opt3", "Bisnis / dagang", "", R.drawable.art_person_murid, true),
            PictureOption("u73_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u73_s1_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u73_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s1_p2_m3_1", "生意", "shēngyi", "Bisnis / dagang"),
            MatchPairItem("u73_s1_p2_m3_2", "市场", "shìchǎng", "Pasar"),
            MatchPairItem("u73_s1_p2_m3_3", "赚", "zhuàn", "Menghasilkan untung")
        )
    ),

    Exercise(
        id = "u73_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pasar",
        sentenceWithBlank = "市场 (________)",
        targetHanzi = "市场",
        targetPinyin = "shìchǎng",
        correctAnswer = "shichang",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "市场"
    ),

    Exercise(
        id = "u73_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghasilkan untung",
        sentenceWithBlank = "赚 (________)",
        targetHanzi = "赚",
        targetPinyin = "zhuàn",
        correctAnswer = "zhuan",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "赚"
    ),

    Exercise(
        id = "u73_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 产品 在 市场 很 受欢迎。",
        targetPinyin = "Zhèzhǒng chǎnpǐn zài shìchǎng hěn shòuhuānyíng.",
        targetTranslation = "Produk ini sangat diminati di pasar.",
        correctAnswer = "Produk ini sangat diminati di pasar.",
        audioToSpeak = "这种产品在市场很受欢迎。",
        options = listOf(
            "Produk ini sangat diminati di pasar.",
            "Persaingan pasar sangat ketat.",
            "Produk baru menarik banyak pelanggan.",
            "Perusahaan memasang iklan di televisi."
        )
    ),

    Exercise(
        id = "u73_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 努力 工作， 赚钱 养家。",
        targetPinyin = "Tā nǔlì gōngzuò, zhuànqián yǎngjiā.",
        targetTranslation = "Dia bekerja keras mencari uang untuk keluarga.",
        correctAnswer = "Dia bekerja keras mencari uang untuk keluarga.",
        illustrationRes = 0,
        audioToSpeak = "他努力工作，赚钱养家。",
        options = listOf(
            "Dia bekerja keras mencari uang untuk keluarga.",
            "Perusahaan memasang iklan di televisi.",
            "Hotel menyediakan sarapan gratis.",
            "Makanan di sini sangat beragam."
        )
    ),

    Exercise(
        id = "u73_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk ini sangat diminati di pasar.",
        targetHanzi = "这种 产品 在 市场 很 受欢迎。",
        targetPinyin = "Zhèzhǒng chǎnpǐn zài shìchǎng hěn shòuhuānyíng.",
        wordChips = listOf("在:zài", "这种:Zhèzhǒng", "市场:shìchǎng", "很:hěn", "受欢迎。:shòuhuānyíng.", "产品:chǎnpǐn"),
        correctAnswer = "这种,产品,在,市场,很,受欢迎。",
        illustrationRes = 0,
        audioToSpeak = "这种产品在市场很受欢迎。"
    ),

    Exercise(
        id = "u73_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bekerja keras mencari uang untuk keluarga.",
        targetHanzi = "他 努力 工作， 赚钱 养家。",
        targetPinyin = "Tā nǔlì gōngzuò, zhuànqián yǎngjiā.",
        wordChips = listOf("工作，:gōngzuò,", "赚钱:zhuànqián", "养家。:yǎngjiā.", "努力:nǔlì", "他:Tā"),
        correctAnswer = "他,努力,工作，,赚钱,养家。",
        audioToSpeak = "他努力工作，赚钱养家。"
    )
)
