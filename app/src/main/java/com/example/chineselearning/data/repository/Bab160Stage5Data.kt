package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage5Part1Exercises = listOf(
    Exercise(
        id = "u160_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是重要客户。",
        targetPinyin = "Tā shì zhòngyào kèhù.",
        targetTranslation = "Dia adalah klien penting.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "他:Tā", "客户。:kèhù.", "重要:zhòngyào"),
        correctAnswer = "他,是,重要,客户。",
        audioToSpeak = "他是重要客户。"
    ),
    Exercise(
        id = "u160_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚上去逛夜市。",
        targetPinyin = "Wǎnshang qù guàng yèshì.",
        targetTranslation = "Malam hari pergi jalan-jalan ke pasar malam.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("夜市。:yèshì.", "去:qù", "逛:guàng", "晚上:Wǎnshang"),
        correctAnswer = "晚上,去,逛,夜市。",
        audioToSpeak = "晚上去逛夜市。"
    ),
    Exercise(
        id = "u160_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是重要客户。",
        targetPinyin = "Tā shì zhòngyào kèhù.",
        targetTranslation = "Dia adalah klien penting.",
        sentenceWithBlank = "____ 是 重要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "客户。:kèhù.", "是:shì", "重要:zhòngyào"),
        correctAnswer = "他,客户。",
        audioToSpeak = "他是重要客户。"
    ),
    Exercise(
        id = "u160_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚上去逛夜市。",
        targetPinyin = "Wǎnshang qù guàng yèshì.",
        targetTranslation = "Malam hari pergi jalan-jalan ke pasar malam.",
        sentenceWithBlank = "____ 去 逛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚上:Wǎnshang", "夜市。:yèshì.", "去:qù", "逛:guàng"),
        correctAnswer = "晚上,夜市。",
        audioToSpeak = "晚上去逛夜市。"
    ),
    Exercise(
        id = "u160_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客户",
        targetPinyin = "kèhù",
        targetTranslation = "Klien / pelanggan",
        correctAnswer = "Klien / pelanggan",
        audioToSpeak = "客户",
        pictureOptions = listOf(
            PictureOption("u160_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u160_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u160_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s5_p1_opt1_1", "Klien / pelanggan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u160_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客服",
        targetPinyin = "kèfú",
        targetTranslation = "Layanan pelanggan",
        correctAnswer = "Layanan pelanggan",
        audioToSpeak = "客服",
        pictureOptions = listOf(
            PictureOption("u160_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u160_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u160_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u160_s5_p1_opt2_1", "Layanan pelanggan", "", R.drawable.art_action_drink, true)
        )
    ),

    Exercise(
        id = "u160_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜市",
        targetPinyin = "yèshì",
        targetTranslation = "Pasar malam",
        correctAnswer = "Pasar malam",
        audioToSpeak = "夜市",
        pictureOptions = listOf(
            PictureOption("u160_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u160_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u160_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u160_s5_p1_q3_pc1_opt3", "Pasar malam", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u160_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s5_p1_m3_1", "客户", "kèhù", "Klien / pelanggan"),
            MatchPairItem("u160_s5_p1_m3_2", "客服", "kèfú", "Layanan pelanggan"),
            MatchPairItem("u160_s5_p1_m3_3", "夜市", "yèshì", "Pasar malam")
        )
    ),

    Exercise(
        id = "u160_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Klien / pelanggan",
        sentenceWithBlank = "客户 (________)",
        targetHanzi = "客户",
        targetPinyin = "kèhù",
        correctAnswer = "kehu",
        keyboardKeys = listOf("k", "e", "h", "u", "a", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "客户"
    ),

    Exercise(
        id = "u160_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Layanan pelanggan",
        sentenceWithBlank = "客服 (________)",
        targetHanzi = "客服",
        targetPinyin = "kèfú",
        correctAnswer = "kefu",
        keyboardKeys = listOf("k", "e", "f", "u", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "客服"
    ),

    Exercise(
        id = "u160_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 重要 客户。",
        targetPinyin = "Tā shì zhòngyào kèhù.",
        targetTranslation = "Dia adalah klien penting.",
        correctAnswer = "Dia adalah klien penting.",
        audioToSpeak = "他是重要客户。",
        options = listOf(
            "Dia adalah klien penting.",
            "Perusahaan sedang gencar mempromosikan produk baru.",
            "Saya suka merek ini.",
            "E-dagang berkembang sangat cepat."
        )
    ),

    Exercise(
        id = "u160_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 去 逛 夜市。",
        targetPinyin = "Wǎnshang qù guàng yèshì.",
        targetTranslation = "Malam hari pergi jalan-jalan ke pasar malam.",
        correctAnswer = "Malam hari pergi jalan-jalan ke pasar malam.",
        illustrationRes = 0,
        audioToSpeak = "晚上去逛夜市。",
        options = listOf(
            "Malam hari pergi jalan-jalan ke pasar malam.",
            "Jika ada masalah bisa menghubungi layanan pelanggan daring.",
            "Di pasar malam ada banyak makanan enak.",
            "Ini adalah buah impor."
        )
    ),

    Exercise(
        id = "u160_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah klien penting.",
        targetHanzi = "他 是 重要 客户。",
        targetPinyin = "Tā shì zhòngyào kèhù.",
        wordChips = listOf("是:shì", "他:Tā", "客户。:kèhù.", "重要:zhòngyào"),
        correctAnswer = "他,是,重要,客户。",
        illustrationRes = 0,
        audioToSpeak = "他是重要客户。"
    ),

    Exercise(
        id = "u160_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari pergi jalan-jalan ke pasar malam.",
        targetHanzi = "晚上 去 逛 夜市。",
        targetPinyin = "Wǎnshang qù guàng yèshì.",
        wordChips = listOf("夜市。:yèshì.", "去:qù", "逛:guàng", "晚上:Wǎnshang"),
        correctAnswer = "晚上,去,逛,夜市。",
        audioToSpeak = "晚上去逛夜市。"
    )
)

val bab160Stage5Part2Exercises = listOf(
    Exercise(
        id = "u160_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客服",
        targetPinyin = "kèfú",
        targetTranslation = "Layanan pelanggan",
        correctAnswer = "Layanan pelanggan",
        audioToSpeak = "客服",
        pictureOptions = listOf(
            PictureOption("u160_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u160_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u160_s5_p2_opt1_1", "Layanan pelanggan", "", R.drawable.art_action_drink, true),
            PictureOption("u160_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u160_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜市",
        targetPinyin = "yèshì",
        targetTranslation = "Pasar malam",
        correctAnswer = "Pasar malam",
        audioToSpeak = "夜市",
        pictureOptions = listOf(
            PictureOption("u160_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u160_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u160_s5_p2_opt2_1", "Pasar malam", "", R.drawable.art_time_clock, true),
            PictureOption("u160_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u160_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客户",
        targetPinyin = "kèhù",
        targetTranslation = "Klien / pelanggan",
        correctAnswer = "Klien / pelanggan",
        audioToSpeak = "客户",
        pictureOptions = listOf(
            PictureOption("u160_s5_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u160_s5_p2_q3_pc1_opt4", "Klien / pelanggan", "", R.drawable.art_fam_home, true),
            PictureOption("u160_s5_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s5_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u160_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s5_p2_m3_1", "客户", "kèhù", "Klien / pelanggan"),
            MatchPairItem("u160_s5_p2_m3_2", "客服", "kèfú", "Layanan pelanggan"),
            MatchPairItem("u160_s5_p2_m3_3", "夜市", "yèshì", "Pasar malam")
        )
    ),

    Exercise(
        id = "u160_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Layanan pelanggan",
        sentenceWithBlank = "客服 (________)",
        targetHanzi = "客服",
        targetPinyin = "kèfú",
        correctAnswer = "kefu",
        keyboardKeys = listOf("k", "e", "f", "u", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "客服"
    ),

    Exercise(
        id = "u160_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pasar malam",
        sentenceWithBlank = "夜市 (________)",
        targetHanzi = "夜市",
        targetPinyin = "yèshì",
        correctAnswer = "yeshi",
        keyboardKeys = listOf("y", "e", "s", "h", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "夜市"
    ),

    Exercise(
        id = "u160_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 问题 可以 联系 在线 客服。",
        targetPinyin = "Yǒu wèntí kěyǐ liánxì zàixiàn kèfú.",
        targetTranslation = "Jika ada masalah bisa menghubungi layanan pelanggan daring.",
        correctAnswer = "Jika ada masalah bisa menghubungi layanan pelanggan daring.",
        audioToSpeak = "有问题可以联系在线客服。",
        options = listOf(
            "Jika ada masalah bisa menghubungi layanan pelanggan daring.",
            "Saya suka merek ini.",
            "E-dagang berkembang sangat cepat.",
            "Dia membeli sehelai baju merek terkenal."
        )
    ),

    Exercise(
        id = "u160_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夜市里 有 很 多 好吃 的。",
        targetPinyin = "Yèshìlǐ yǒu hěn duō hǎochī de.",
        targetTranslation = "Di pasar malam ada banyak makanan enak.",
        correctAnswer = "Di pasar malam ada banyak makanan enak.",
        illustrationRes = 0,
        audioToSpeak = "夜市里有很多好吃的。",
        options = listOf(
            "Di pasar malam ada banyak makanan enak.",
            "Jika ada masalah bisa menghubungi layanan pelanggan daring.",
            "Ini adalah buah impor.",
            "Kita bersama-sama maju ke depan."
        )
    ),

    Exercise(
        id = "u160_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika ada masalah bisa menghubungi layanan pelanggan daring.",
        targetHanzi = "有 问题 可以 联系 在线 客服。",
        targetPinyin = "Yǒu wèntí kěyǐ liánxì zàixiàn kèfú.",
        wordChips = listOf("在线:zàixiàn", "可以:kěyǐ", "客服。:kèfú.", "有:Yǒu", "问题:wèntí", "联系:liánxì"),
        correctAnswer = "有,问题,可以,联系,在线,客服。",
        illustrationRes = 0,
        audioToSpeak = "有问题可以联系在线客服。"
    ),

    Exercise(
        id = "u160_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pasar malam ada banyak makanan enak.",
        targetHanzi = "夜市里 有 很 多 好吃 的。",
        targetPinyin = "Yèshìlǐ yǒu hěn duō hǎochī de.",
        wordChips = listOf("夜市里:Yèshìlǐ", "很:hěn", "有:yǒu", "多:duō", "的。:de.", "好吃:hǎochī"),
        correctAnswer = "夜市里,有,很,多,好吃,的。",
        audioToSpeak = "夜市里有很多好吃的。"
    )
)
