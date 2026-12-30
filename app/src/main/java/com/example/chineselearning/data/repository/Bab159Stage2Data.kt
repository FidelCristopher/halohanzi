package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage2Part1Exercises = listOf(
    Exercise(
        id = "u159_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里产好茶。",
        targetPinyin = "Zhèlǐ chǎn hǎo chá.",
        targetTranslation = "Di sini menghasilkan teh yang enak.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好:hǎo", "茶。:chá.", "产:chǎn", "这里:Zhèlǐ"),
        correctAnswer = "这里,产,好,茶。",
        audioToSpeak = "这里产好茶。"
    ),
    Exercise(
        id = "u159_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工厂生产汽车。",
        targetPinyin = "Gōngchǎng shēngchǎn qìchē.",
        targetTranslation = "Pabrik memproduksi mobil.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("生产:shēngchǎn", "汽车。:qìchē.", "工厂:Gōngchǎng"),
        correctAnswer = "工厂,生产,汽车。",
        audioToSpeak = "工厂生产汽车。"
    ),
    Exercise(
        id = "u159_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里产好茶。",
        targetPinyin = "Zhèlǐ chǎn hǎo chá.",
        targetTranslation = "Di sini menghasilkan teh yang enak.",
        sentenceWithBlank = "____ 产 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "茶。:chá.", "好:hǎo", "产:chǎn"),
        correctAnswer = "这里,茶。",
        audioToSpeak = "这里产好茶。"
    ),
    Exercise(
        id = "u159_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工厂生产汽车。",
        targetPinyin = "Gōngchǎng shēngchǎn qìchē.",
        targetTranslation = "Pabrik memproduksi mobil.",
        sentenceWithBlank = "____ 生产 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工厂:Gōngchǎng", "汽车。:qìchē.", "生产:shēngchǎn", "好:hǎo"),
        correctAnswer = "工厂,汽车。",
        audioToSpeak = "工厂生产汽车。"
    ),
    Exercise(
        id = "u159_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产",
        targetPinyin = "chǎn",
        targetTranslation = "Menghasilkan",
        correctAnswer = "Menghasilkan",
        audioToSpeak = "产",
        pictureOptions = listOf(
            PictureOption("u159_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u159_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u159_s2_p1_opt1_1", "Menghasilkan", "", R.drawable.art_target_goal, true),
            PictureOption("u159_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u159_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生产",
        targetPinyin = "shēngchǎn",
        targetTranslation = "Memproduksi",
        correctAnswer = "Memproduksi",
        audioToSpeak = "生产",
        pictureOptions = listOf(
            PictureOption("u159_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u159_s2_p1_opt2_1", "Memproduksi", "", R.drawable.art_person_murid, true),
            PictureOption("u159_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u159_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u159_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产量",
        targetPinyin = "chǎnliàng",
        targetTranslation = "Hasil produksi / output",
        correctAnswer = "Hasil produksi / output",
        audioToSpeak = "产量",
        pictureOptions = listOf(
            PictureOption("u159_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u159_s2_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u159_s2_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u159_s2_p1_q3_pc1_opt3", "Hasil produksi / output", "", R.drawable.art_target_goal, true)
        )
    ),
    Exercise(
        id = "u159_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s2_p1_m3_1", "产", "chǎn", "Menghasilkan"),
            MatchPairItem("u159_s2_p1_m3_2", "生产", "shēngchǎn", "Memproduksi"),
            MatchPairItem("u159_s2_p1_m3_3", "产量", "chǎnliàng", "Hasil produksi / output")
        )
    ),

    Exercise(
        id = "u159_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghasilkan",
        sentenceWithBlank = "产 (________)",
        targetHanzi = "产",
        targetPinyin = "chǎn",
        correctAnswer = "chan",
        keyboardKeys = listOf("c", "h", "a", "n", "e", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "产"
    ),

    Exercise(
        id = "u159_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memproduksi",
        sentenceWithBlank = "生产 (________)",
        targetHanzi = "生产",
        targetPinyin = "shēngchǎn",
        correctAnswer = "shengchan",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "c", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "生产"
    ),

    Exercise(
        id = "u159_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 产 好 茶。",
        targetPinyin = "Zhèlǐ chǎn hǎo chá.",
        targetTranslation = "Di sini menghasilkan teh yang enak.",
        correctAnswer = "Di sini menghasilkan teh yang enak.",
        audioToSpeak = "这里产好茶。",
        options = listOf(
            "Di sini menghasilkan teh yang enak.",
            "Hasil produksi apel tahun ini sangat tinggi.",
            "Pabrik ini memproduksi ponsel.",
            "Mereka sedang membangun jembatan."
        )
    ),

    Exercise(
        id = "u159_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工厂 生产 汽车。",
        targetPinyin = "Gōngchǎng shēngchǎn qìchē.",
        targetTranslation = "Pabrik memproduksi mobil.",
        correctAnswer = "Pabrik memproduksi mobil.",
        illustrationRes = 0,
        audioToSpeak = "工厂生产汽车。",
        options = listOf(
            "Pabrik memproduksi mobil.",
            "Saya bisa membuat kue.",
            "Komputer ini buatan Tiongkok.",
            "Kakak perempuan membuat sendiri sebuah kartu."
        )
    ),

    Exercise(
        id = "u159_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini menghasilkan teh yang enak.",
        targetHanzi = "这里 产 好 茶。",
        targetPinyin = "Zhèlǐ chǎn hǎo chá.",
        wordChips = listOf("好:hǎo", "茶。:chá.", "产:chǎn", "这里:Zhèlǐ"),
        correctAnswer = "这里,产,好,茶。",
        illustrationRes = 0,
        audioToSpeak = "这里产好茶。"
    ),

    Exercise(
        id = "u159_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pabrik memproduksi mobil.",
        targetHanzi = "工厂 生产 汽车。",
        targetPinyin = "Gōngchǎng shēngchǎn qìchē.",
        wordChips = listOf("生产:shēngchǎn", "汽车。:qìchē.", "工厂:Gōngchǎng"),
        correctAnswer = "工厂,生产,汽车。",
        audioToSpeak = "工厂生产汽车。"
    )
)

val bab159Stage2Part2Exercises = listOf(
    Exercise(
        id = "u159_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生产",
        targetPinyin = "shēngchǎn",
        targetTranslation = "Memproduksi",
        correctAnswer = "Memproduksi",
        audioToSpeak = "生产",
        pictureOptions = listOf(
            PictureOption("u159_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u159_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u159_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u159_s2_p2_opt1_1", "Memproduksi", "", R.drawable.art_person_murid, true)
        )
    ),

    Exercise(
        id = "u159_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产量",
        targetPinyin = "chǎnliàng",
        targetTranslation = "Hasil produksi / output",
        correctAnswer = "Hasil produksi / output",
        audioToSpeak = "产量",
        pictureOptions = listOf(
            PictureOption("u159_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u159_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u159_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u159_s2_p2_opt2_1", "Hasil produksi / output", "", R.drawable.art_target_goal, true)
        )
    ),

    Exercise(
        id = "u159_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产",
        targetPinyin = "chǎn",
        targetTranslation = "Menghasilkan",
        correctAnswer = "Menghasilkan",
        audioToSpeak = "产",
        pictureOptions = listOf(
            PictureOption("u159_s2_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u159_s2_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u159_s2_p2_q3_pc1_opt1", "Menghasilkan", "", R.drawable.art_target_goal, true),
            PictureOption("u159_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u159_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s2_p2_m3_1", "产", "chǎn", "Menghasilkan"),
            MatchPairItem("u159_s2_p2_m3_2", "生产", "shēngchǎn", "Memproduksi"),
            MatchPairItem("u159_s2_p2_m3_3", "产量", "chǎnliàng", "Hasil produksi / output")
        )
    ),

    Exercise(
        id = "u159_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memproduksi",
        sentenceWithBlank = "生产 (________)",
        targetHanzi = "生产",
        targetPinyin = "shēngchǎn",
        correctAnswer = "shengchan",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "c", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "生产"
    ),

    Exercise(
        id = "u159_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hasil produksi / output",
        sentenceWithBlank = "产量 (________)",
        targetHanzi = "产量",
        targetPinyin = "chǎnliàng",
        correctAnswer = "chanliang",
        keyboardKeys = listOf("c", "h", "a", "n", "l", "i", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "产量"
    ),

    Exercise(
        id = "u159_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 苹果 的 产量 很 高。",
        targetPinyin = "Jīnnián píngguǒ de chǎnliàng hěn gāo.",
        targetTranslation = "Hasil produksi apel tahun ini sangat tinggi.",
        correctAnswer = "Hasil produksi apel tahun ini sangat tinggi.",
        audioToSpeak = "今年苹果的产量很高。",
        options = listOf(
            "Hasil produksi apel tahun ini sangat tinggi.",
            "Pabrik ini memproduksi ponsel.",
            "Mereka sedang membangun jembatan.",
            "Saya bisa membuat kue."
        )
    ),

    Exercise(
        id = "u159_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 工厂 生产 手机。",
        targetPinyin = "Zhè jiā gōngchǎng shēngchǎn shǒujī.",
        targetTranslation = "Pabrik ini memproduksi ponsel.",
        correctAnswer = "Pabrik ini memproduksi ponsel.",
        illustrationRes = 0,
        audioToSpeak = "这家工厂生产手机。",
        options = listOf(
            "Pabrik ini memproduksi ponsel.",
            "Komputer ini buatan Tiongkok.",
            "Kakak perempuan membuat sendiri sebuah kartu.",
            "Produk ini sangat bagus."
        )
    ),

    Exercise(
        id = "u159_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hasil produksi apel tahun ini sangat tinggi.",
        targetHanzi = "今年 苹果 的 产量 很 高。",
        targetPinyin = "Jīnnián píngguǒ de chǎnliàng hěn gāo.",
        wordChips = listOf("的:de", "今年:Jīnnián", "很:hěn", "产量:chǎnliàng", "高。:gāo.", "苹果:píngguǒ"),
        correctAnswer = "今年,苹果,的,产量,很,高。",
        illustrationRes = 0,
        audioToSpeak = "今年苹果的产量很高。"
    ),

    Exercise(
        id = "u159_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pabrik ini memproduksi ponsel.",
        targetHanzi = "这 家 工厂 生产 手机。",
        targetPinyin = "Zhè jiā gōngchǎng shēngchǎn shǒujī.",
        wordChips = listOf("生产:shēngchǎn", "这:Zhè", "工厂:gōngchǎng", "家:jiā", "手机。:shǒujī."),
        correctAnswer = "这,家,工厂,生产,手机。",
        audioToSpeak = "这家工厂生产手机。"
    )
)
