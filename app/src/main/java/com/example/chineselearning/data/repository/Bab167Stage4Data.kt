package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage4Part1Exercises = listOf(
    Exercise(
        id = "u167_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥是一名飞行员。",
        targetPinyin = "Gēge shì yìmíng fēixíngyuán.",
        targetTranslation = "Kakak laki-laki adalah seorang pilot.",
        dialogueSpeakerText = "飞机开始飞行了。",
        dialogueSpeakerPinyin = "Fēijī kāishǐ fēixíng le.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一名:yìmíng", "是:shì", "飞行员。:fēixíngyuán.", "哥哥:Gēge"),
        correctAnswer = "哥哥,是,一名,飞行员。",
        audioToSpeak = "哥哥是一名飞行员。"
    ),
    Exercise(
        id = "u167_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "飞机开始飞行了。",
        targetPinyin = "Fēijī kāishǐ fēixíng le.",
        targetTranslation = "Pesawat sudah mulai terbang.",
        dialogueSpeakerText = "哥哥是一名飞行员。",
        dialogueSpeakerPinyin = "Gēge shì yìmíng fēixíngyuán.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开始:kāishǐ", "了。:le.", "飞机:Fēijī", "飞行:fēixíng"),
        correctAnswer = "飞机,开始,飞行,了。",
        audioToSpeak = "飞机开始飞行了。"
    ),
    Exercise(
        id = "u167_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥是一名飞行员。",
        targetPinyin = "Gēge shì yìmíng fēixíngyuán.",
        targetTranslation = "Kakak laki-laki adalah seorang pilot.",
        sentenceWithBlank = "____ 是 一名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "飞行员。:fēixíngyuán.", "一名:yìmíng", "是:shì"),
        correctAnswer = "哥哥,飞行员。",
        audioToSpeak = "哥哥是一名飞行员。"
    ),
    Exercise(
        id = "u167_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "飞机开始飞行了。",
        targetPinyin = "Fēijī kāishǐ fēixíng le.",
        targetTranslation = "Pesawat sudah mulai terbang.",
        sentenceWithBlank = "____ 开始 飞行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("飞机:Fēijī", "了。:le.", "开始:kāishǐ", "飞行:fēixíng"),
        correctAnswer = "飞机,了。",
        audioToSpeak = "飞机开始飞行了。"
    ),
    Exercise(
        id = "u167_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞行",
        targetPinyin = "fēixíng",
        targetTranslation = "Terbang / penerbangan",
        correctAnswer = "Terbang / penerbangan",
        audioToSpeak = "飞行",
        pictureOptions = listOf(
            PictureOption("u167_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u167_s4_p1_opt1_1", "Terbang / penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u167_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u167_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u167_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞行员",
        targetPinyin = "fēixíngyuán",
        targetTranslation = "Pilot",
        correctAnswer = "Pilot",
        audioToSpeak = "飞行员",
        pictureOptions = listOf(
            PictureOption("u167_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u167_s4_p1_opt2_1", "Pilot", "", R.drawable.art_tour_airport, true),
            PictureOption("u167_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u167_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u167_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s4_p1_m3_1", "飞行", "fēixíng", "Terbang / penerbangan"),
            MatchPairItem("u167_s4_p1_m3_2", "飞行员", "fēixíngyuán", "Pilot")
        )
    ),

    Exercise(
        id = "u167_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terbang / penerbangan",
        sentenceWithBlank = "飞行 (________)",
        targetHanzi = "飞行",
        targetPinyin = "fēixíng",
        correctAnswer = "feixing",
        keyboardKeys = listOf("f", "e", "i", "x", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "飞行"
    ),

    Exercise(
        id = "u167_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pilot",
        sentenceWithBlank = "飞行员 (________)",
        targetHanzi = "飞行员",
        targetPinyin = "fēixíngyuán",
        correctAnswer = "feixingyuan",
        keyboardKeys = listOf("f", "e", "i", "x", "n", "g", "y", "u", "a", "o", "h", "s"),
        audioToSpeak = "飞行员"
    ),

    Exercise(
        id = "u167_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 是 一名 飞行员。",
        targetPinyin = "Gēge shì yìmíng fēixíngyuán.",
        targetTranslation = "Kakak laki-laki adalah seorang pilot.",
        correctAnswer = "Kakak laki-laki adalah seorang pilot.",
        audioToSpeak = "哥哥是一名飞行员。",
        options = listOf(
            "Kakak laki-laki adalah seorang pilot.",
            "Di sini telah dibangun rel kereta api.",
            "Mobil melaju perlahan di jalan raya.",
            "Kereta api ini melaju sangat cepat."
        )
    ),

    Exercise(
        id = "u167_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "飞机 开始 飞行 了。",
        targetPinyin = "Fēijī kāishǐ fēixíng le.",
        targetTranslation = "Pesawat sudah mulai terbang.",
        correctAnswer = "Pesawat sudah mulai terbang.",
        illustrationRes = 0,
        audioToSpeak = "飞机开始飞行了。",
        options = listOf(
            "Pesawat sudah mulai terbang.",
            "Dia sejak kecil sudah ingin menjadi pilot.",
            "Rute ini sangat dekat.",
            "Jadwal perjalanan besok sangat padat."
        )
    ),

    Exercise(
        id = "u167_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki adalah seorang pilot.",
        targetHanzi = "哥哥 是 一名 飞行员。",
        targetPinyin = "Gēge shì yìmíng fēixíngyuán.",
        wordChips = listOf("一名:yìmíng", "是:shì", "飞行员。:fēixíngyuán.", "哥哥:Gēge"),
        correctAnswer = "哥哥,是,一名,飞行员。",
        illustrationRes = 0,
        audioToSpeak = "哥哥是一名飞行员。"
    ),

    Exercise(
        id = "u167_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pesawat sudah mulai terbang.",
        targetHanzi = "飞机 开始 飞行 了。",
        targetPinyin = "Fēijī kāishǐ fēixíng le.",
        wordChips = listOf("开始:kāishǐ", "了。:le.", "飞机:Fēijī", "飞行:fēixíng"),
        correctAnswer = "飞机,开始,飞行,了。",
        audioToSpeak = "飞机开始飞行了。"
    )
)

val bab167Stage4Part2Exercises = listOf(
    Exercise(
        id = "u167_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞行员",
        targetPinyin = "fēixíngyuán",
        targetTranslation = "Pilot",
        correctAnswer = "Pilot",
        audioToSpeak = "飞行员",
        pictureOptions = listOf(
            PictureOption("u167_s4_p2_opt1_1", "Pilot", "", R.drawable.art_tour_airport, true),
            PictureOption("u167_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u167_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u167_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u167_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞行",
        targetPinyin = "fēixíng",
        targetTranslation = "Terbang / penerbangan",
        correctAnswer = "Terbang / penerbangan",
        audioToSpeak = "飞行",
        pictureOptions = listOf(
            PictureOption("u167_s4_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u167_s4_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u167_s4_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u167_s4_p2_q2_pc1_opt2", "Terbang / penerbangan", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u167_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s4_p2_m2_1", "飞行", "fēixíng", "Terbang / penerbangan"),
            MatchPairItem("u167_s4_p2_m2_2", "飞行员", "fēixíngyuán", "Pilot")
        )
    ),

    Exercise(
        id = "u167_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pilot",
        sentenceWithBlank = "飞行员 (________)",
        targetHanzi = "飞行员",
        targetPinyin = "fēixíngyuán",
        correctAnswer = "feixingyuan",
        keyboardKeys = listOf("f", "e", "i", "x", "n", "g", "y", "u", "a", "o", "h", "s"),
        audioToSpeak = "飞行员"
    ),

    Exercise(
        id = "u167_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 飞行 需要 三个 小时。",
        targetPinyin = "Zhècì fēixíng xūyào sāngè xiǎoshí.",
        targetTranslation = "Penerbangan kali ini membutuhkan tiga jam.",
        correctAnswer = "Penerbangan kali ini membutuhkan tiga jam.",
        audioToSpeak = "这次飞行需要三个小时。",
        options = listOf(
            "Penerbangan kali ini membutuhkan tiga jam.",
            "Mobil melaju perlahan di jalan raya.",
            "Kereta api ini melaju sangat cepat.",
            "Kakak laki-laki adalah seorang pilot."
        )
    ),

    Exercise(
        id = "u167_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 从小 就 想 当 飞行员。",
        targetPinyin = "Tā cóngxiǎo jiù xiǎng dāng fēixíngyuán.",
        targetTranslation = "Dia sejak kecil sudah ingin menjadi pilot.",
        correctAnswer = "Dia sejak kecil sudah ingin menjadi pilot.",
        illustrationRes = 0,
        audioToSpeak = "他从小就想当飞行员。",
        options = listOf(
            "Dia sejak kecil sudah ingin menjadi pilot.",
            "Rute ini sangat dekat.",
            "Jadwal perjalanan besok sangat padat.",
            "Mari kita ganti ke jalur kereta bawah tanah lain."
        )
    ),

    Exercise(
        id = "u167_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penerbangan kali ini membutuhkan tiga jam.",
        targetHanzi = "这次 飞行 需要 三个 小时。",
        targetPinyin = "Zhècì fēixíng xūyào sāngè xiǎoshí.",
        wordChips = listOf("飞行:fēixíng", "需要:xūyào", "三个:sāngè", "这次:Zhècì", "小时。:xiǎoshí."),
        correctAnswer = "这次,飞行,需要,三个,小时。",
        illustrationRes = 0,
        audioToSpeak = "这次飞行需要三个小时。"
    ),

    Exercise(
        id = "u167_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sejak kecil sudah ingin menjadi pilot.",
        targetHanzi = "他 从小 就 想 当 飞行员。",
        targetPinyin = "Tā cóngxiǎo jiù xiǎng dāng fēixíngyuán.",
        wordChips = listOf("就:jiù", "从小:cóngxiǎo", "飞行员。:fēixíngyuán.", "想:xiǎng", "当:dāng", "他:Tā"),
        correctAnswer = "他,从小,就,想,当,飞行员。",
        audioToSpeak = "他从小就想当飞行员。"
    )
)
