package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab122Stage6Part1Exercises = listOf(
    Exercise(
        id = "u122_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里消费很方便。",
        targetPinyin = "Zhèlǐ xiāofèi hěn fāngbiàn.",
        targetTranslation = "Berbelanja di sini sangat praktis.",
        dialogueSpeakerText = "消费者喜欢好产品。",
        dialogueSpeakerPinyin = "Xiāofèizhě xǐhuan hǎo chǎnpǐn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("方便。:fāngbiàn.", "很:hěn", "消费:xiāofèi", "这里:Zhèlǐ"),
        correctAnswer = "这里,消费,很,方便。",
        audioToSpeak = "这里消费很方便。"
    ),
    Exercise(
        id = "u122_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "消费者喜欢好产品。",
        targetPinyin = "Xiāofèizhě xǐhuan hǎo chǎnpǐn.",
        targetTranslation = "Konsumen menyukai produk yang bagus.",
        dialogueSpeakerText = "这里消费很方便。",
        dialogueSpeakerPinyin = "Zhèlǐ xiāofèi hěn fāngbiàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喜欢:xǐhuan", "好:hǎo", "消费者:Xiāofèizhě", "产品。:chǎnpǐn."),
        correctAnswer = "消费者,喜欢,好,产品。",
        audioToSpeak = "消费者喜欢好产品。"
    ),
    Exercise(
        id = "u122_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里消费很方便。",
        targetPinyin = "Zhèlǐ xiāofèi hěn fāngbiàn.",
        targetTranslation = "Berbelanja di sini sangat praktis.",
        sentenceWithBlank = "____ 消费 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "方便。:fāngbiàn.", "很:hěn", "消费:xiāofèi"),
        correctAnswer = "这里,方便。",
        audioToSpeak = "这里消费很方便。"
    ),
    Exercise(
        id = "u122_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "消费者喜欢好产品。",
        targetPinyin = "Xiāofèizhě xǐhuan hǎo chǎnpǐn.",
        targetTranslation = "Konsumen menyukai produk yang bagus.",
        sentenceWithBlank = "____ 喜欢 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("消费者:Xiāofèizhě", "产品。:chǎnpǐn.", "喜欢:xǐhuan", "好:hǎo"),
        correctAnswer = "消费者,产品。",
        audioToSpeak = "消费者喜欢好产品。"
    ),
    Exercise(
        id = "u122_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消费",
        targetPinyin = "xiāofèi",
        targetTranslation = "Berkonsumsi / berbelanja",
        correctAnswer = "Berkonsumsi / berbelanja",
        audioToSpeak = "消费",
        pictureOptions = listOf(
            PictureOption("u122_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u122_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u122_s6_p1_opt1_1", "Berkonsumsi / berbelanja", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u122_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消费者",
        targetPinyin = "xiāofèizhě",
        targetTranslation = "Konsumen",
        correctAnswer = "Konsumen",
        audioToSpeak = "消费者",
        pictureOptions = listOf(
            PictureOption("u122_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u122_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u122_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u122_s6_p1_opt2_1", "Konsumen", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u122_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s6_p1_m3_1", "消费", "xiāofèi", "Berkonsumsi / berbelanja"),
            MatchPairItem("u122_s6_p1_m3_2", "消费者", "xiāofèizhě", "Konsumen")
        )
    ),

    Exercise(
        id = "u122_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkonsumsi / berbelanja",
        sentenceWithBlank = "消费 (________)",
        targetHanzi = "消费",
        targetPinyin = "xiāofèi",
        correctAnswer = "xiaofei",
        keyboardKeys = listOf("x", "i", "a", "o", "f", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "消费"
    ),

    Exercise(
        id = "u122_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Konsumen",
        sentenceWithBlank = "消费者 (________)",
        targetHanzi = "消费者",
        targetPinyin = "xiāofèizhě",
        correctAnswer = "xiaofeizhe",
        keyboardKeys = listOf("x", "i", "a", "o", "f", "e", "z", "h", "u", "n", "g", "s"),
        audioToSpeak = "消费者"
    ),

    Exercise(
        id = "u122_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 消费 很 方便。",
        targetPinyin = "Zhèlǐ xiāofèi hěn fāngbiàn.",
        targetTranslation = "Berbelanja di sini sangat praktis.",
        correctAnswer = "Berbelanja di sini sangat praktis.",
        audioToSpeak = "这里消费很方便。",
        options = listOf(
            "Berbelanja di sini sangat praktis.",
            "Dengan begini bisa menghemat banyak uang.",
            "Naik kereta bawah tanah ke kantor bisa menghemat waktu.",
            "Toko ini memberi diskon besar untuk pelanggan lama."
        )
    ),

    Exercise(
        id = "u122_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "消费者 喜欢 好 产品。",
        targetPinyin = "Xiāofèizhě xǐhuan hǎo chǎnpǐn.",
        targetTranslation = "Konsumen menyukai produk yang bagus.",
        correctAnswer = "Konsumen menyukai produk yang bagus.",
        illustrationRes = 0,
        audioToSpeak = "消费者喜欢好产品。",
        options = listOf(
            "Konsumen menyukai produk yang bagus.",
            "Berbelanja di sini sangat praktis.",
            "Toko ini sangat peduli dengan pendapat konsumen.",
            "Pada akhir pekan banyak orang berbelanja di mal."
        )
    ),

    Exercise(
        id = "u122_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berbelanja di sini sangat praktis.",
        targetHanzi = "这里 消费 很 方便。",
        targetPinyin = "Zhèlǐ xiāofèi hěn fāngbiàn.",
        wordChips = listOf("方便。:fāngbiàn.", "很:hěn", "消费:xiāofèi", "这里:Zhèlǐ"),
        correctAnswer = "这里,消费,很,方便。",
        illustrationRes = 0,
        audioToSpeak = "这里消费很方便。"
    ),

    Exercise(
        id = "u122_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Konsumen menyukai produk yang bagus.",
        targetHanzi = "消费者 喜欢 好 产品。",
        targetPinyin = "Xiāofèizhě xǐhuan hǎo chǎnpǐn.",
        wordChips = listOf("喜欢:xǐhuan", "好:hǎo", "消费者:Xiāofèizhě", "产品。:chǎnpǐn."),
        correctAnswer = "消费者,喜欢,好,产品。",
        audioToSpeak = "消费者喜欢好产品。"
    )
)

val bab122Stage6Part2Exercises = listOf(
    Exercise(
        id = "u122_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消费者",
        targetPinyin = "xiāofèizhě",
        targetTranslation = "Konsumen",
        correctAnswer = "Konsumen",
        audioToSpeak = "消费者",
        pictureOptions = listOf(
            PictureOption("u122_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u122_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u122_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u122_s6_p2_opt1_1", "Konsumen", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u122_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消费",
        targetPinyin = "xiāofèi",
        targetTranslation = "Berkonsumsi / berbelanja",
        correctAnswer = "Berkonsumsi / berbelanja",
        audioToSpeak = "消费",
        pictureOptions = listOf(
            PictureOption("u122_s6_p2_q2_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u122_s6_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u122_s6_p2_q2_pc1_opt2", "Berkonsumsi / berbelanja", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s6_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u122_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s6_p2_m2_1", "消费", "xiāofèi", "Berkonsumsi / berbelanja"),
            MatchPairItem("u122_s6_p2_m2_2", "消费者", "xiāofèizhě", "Konsumen")
        )
    ),

    Exercise(
        id = "u122_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Konsumen",
        sentenceWithBlank = "消费者 (________)",
        targetHanzi = "消费者",
        targetPinyin = "xiāofèizhě",
        correctAnswer = "xiaofeizhe",
        keyboardKeys = listOf("x", "i", "a", "o", "f", "e", "z", "h", "u", "n", "g", "s"),
        audioToSpeak = "消费者"
    ),

    Exercise(
        id = "u122_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店 非常 关心 消费者的 意见。",
        targetPinyin = "Zhèjiā diàn fēicháng guānxīn xiāofèizhěde yìjiàn.",
        targetTranslation = "Toko ini sangat peduli dengan pendapat konsumen.",
        correctAnswer = "Toko ini sangat peduli dengan pendapat konsumen.",
        audioToSpeak = "这家店非常关心消费者的意见。",
        options = listOf(
            "Toko ini sangat peduli dengan pendapat konsumen.",
            "Naik kereta bawah tanah ke kantor bisa menghemat waktu.",
            "Toko ini memberi diskon besar untuk pelanggan lama.",
            "Ponsel saya sudah kehabisan pulsa."
        )
    ),

    Exercise(
        id = "u122_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 商场 里 消费的 人 很多。",
        targetPinyin = "Zhōumò shāngchǎng lǐ xiāofèide rén hěnduō.",
        targetTranslation = "Pada akhir pekan banyak orang berbelanja di mal.",
        correctAnswer = "Pada akhir pekan banyak orang berbelanja di mal.",
        illustrationRes = 0,
        audioToSpeak = "周末商场里消费的人很多。",
        options = listOf(
            "Pada akhir pekan banyak orang berbelanja di mal.",
            "Konsumen menyukai produk yang bagus.",
            "Toko ini sangat peduli dengan pendapat konsumen.",
            "Waktu sangatlah berharga."
        )
    ),

    Exercise(
        id = "u122_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini sangat peduli dengan pendapat konsumen.",
        targetHanzi = "这家 店 非常 关心 消费者的 意见。",
        targetPinyin = "Zhèjiā diàn fēicháng guānxīn xiāofèizhěde yìjiàn.",
        wordChips = listOf("这家:Zhèjiā", "消费者的:xiāofèizhěde", "店:diàn", "关心:guānxīn", "非常:fēicháng", "意见。:yìjiàn."),
        correctAnswer = "这家,店,非常,关心,消费者的,意见。",
        illustrationRes = 0,
        audioToSpeak = "这家店非常关心消费者的意见。"
    ),

    Exercise(
        id = "u122_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada akhir pekan banyak orang berbelanja di mal.",
        targetHanzi = "周末 商场 里 消费的 人 很多。",
        targetPinyin = "Zhōumò shāngchǎng lǐ xiāofèide rén hěnduō.",
        wordChips = listOf("人:rén", "周末:Zhōumò", "很多。:hěnduō.", "里:lǐ", "消费的:xiāofèide", "商场:shāngchǎng"),
        correctAnswer = "周末,商场,里,消费的,人,很多。",
        audioToSpeak = "周末商场里消费的人很多。"
    )
)
