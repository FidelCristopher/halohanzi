package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab122Stage4Part1Exercises = listOf(
    Exercise(
        id = "u122_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天衣服有折扣。",
        targetPinyin = "Jīntiān yīfu yǒu zhékòu.",
        targetTranslation = "Hari ini baju ada diskon.",
        dialogueSpeakerText = "这样可以省很多钱。",
        dialogueSpeakerPinyin = "Zhèyàng kěyǐ shěng hěnduō qián.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("折扣。:zhékòu.", "衣服:yīfu", "有:yǒu", "今天:Jīntiān"),
        correctAnswer = "今天,衣服,有,折扣。",
        audioToSpeak = "今天衣服有折扣。"
    ),
    Exercise(
        id = "u122_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这样可以省很多钱。",
        targetPinyin = "Zhèyàng kěyǐ shěng hěnduō qián.",
        targetTranslation = "Dengan begini bisa menghemat banyak uang.",
        dialogueSpeakerText = "今天衣服有折扣。",
        dialogueSpeakerPinyin = "Jīntiān yīfu yǒu zhékòu.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("可以:kěyǐ", "这样:Zhèyàng", "省:shěng", "钱。:qián.", "很多:hěnduō"),
        correctAnswer = "这样,可以,省,很多,钱。",
        audioToSpeak = "这样可以省很多钱。"
    ),
    Exercise(
        id = "u122_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天衣服有折扣。",
        targetPinyin = "Jīntiān yīfu yǒu zhékòu.",
        targetTranslation = "Hari ini baju ada diskon.",
        sentenceWithBlank = "____ 衣服 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "折扣。:zhékòu.", "衣服:yīfu", "有:yǒu"),
        correctAnswer = "今天,折扣。",
        audioToSpeak = "今天衣服有折扣。"
    ),
    Exercise(
        id = "u122_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这样可以省很多钱。",
        targetPinyin = "Zhèyàng kěyǐ shěng hěnduō qián.",
        targetTranslation = "Dengan begini bisa menghemat banyak uang.",
        sentenceWithBlank = "____ 可以 省 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这样:Zhèyàng", "钱。:qián.", "可以:kěyǐ", "省:shěng"),
        correctAnswer = "这样,钱。",
        audioToSpeak = "这样可以省很多钱。"
    ),
    Exercise(
        id = "u122_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "折扣",
        targetPinyin = "zhékòu",
        targetTranslation = "Diskon",
        correctAnswer = "Diskon",
        audioToSpeak = "折扣",
        pictureOptions = listOf(
            PictureOption("u122_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u122_s4_p1_opt1_1", "Diskon", "", R.drawable.art_log_question, true),
            PictureOption("u122_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u122_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u122_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省",
        targetPinyin = "shěng",
        targetTranslation = "Menghemat",
        correctAnswer = "Menghemat",
        audioToSpeak = "省",
        pictureOptions = listOf(
            PictureOption("u122_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u122_s4_p1_opt2_1", "Menghemat", "", R.drawable.art_tour_travel, true),
            PictureOption("u122_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u122_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u122_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s4_p1_m3_1", "折扣", "zhékòu", "Diskon"),
            MatchPairItem("u122_s4_p1_m3_2", "省", "shěng", "Menghemat")
        )
    ),

    Exercise(
        id = "u122_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Diskon",
        sentenceWithBlank = "折扣 (________)",
        targetHanzi = "折扣",
        targetPinyin = "zhékòu",
        correctAnswer = "zhekou",
        keyboardKeys = listOf("z", "h", "e", "k", "o", "u", "a", "i", "n", "g", "s", "t"),
        audioToSpeak = "折扣"
    ),

    Exercise(
        id = "u122_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghemat",
        sentenceWithBlank = "省 (________)",
        targetHanzi = "省",
        targetPinyin = "shěng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "省"
    ),

    Exercise(
        id = "u122_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 衣服 有 折扣。",
        targetPinyin = "Jīntiān yīfu yǒu zhékòu.",
        targetTranslation = "Hari ini baju ada diskon.",
        correctAnswer = "Hari ini baju ada diskon.",
        audioToSpeak = "今天衣服有折扣。",
        options = listOf(
            "Hari ini baju ada diskon.",
            "Tahun ini kopi naik harga lagi.",
            "Harga jual baju ini adalah dua ratus yuan.",
            "Kabarnya bulan depan sayuran mungkin akan naik harga."
        )
    ),

    Exercise(
        id = "u122_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这样 可以 省 很多 钱。",
        targetPinyin = "Zhèyàng kěyǐ shěng hěnduō qián.",
        targetTranslation = "Dengan begini bisa menghemat banyak uang.",
        correctAnswer = "Dengan begini bisa menghemat banyak uang.",
        illustrationRes = 0,
        audioToSpeak = "这样可以省很多钱。",
        options = listOf(
            "Dengan begini bisa menghemat banyak uang.",
            "Toko ini memberi diskon besar untuk pelanggan lama.",
            "Ponsel saya sudah kehabisan pulsa.",
            "Biaya wisata kali ini tidak banyak."
        )
    ),

    Exercise(
        id = "u122_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini baju ada diskon.",
        targetHanzi = "今天 衣服 有 折扣。",
        targetPinyin = "Jīntiān yīfu yǒu zhékòu.",
        wordChips = listOf("折扣。:zhékòu.", "衣服:yīfu", "有:yǒu", "今天:Jīntiān"),
        correctAnswer = "今天,衣服,有,折扣。",
        illustrationRes = 0,
        audioToSpeak = "今天衣服有折扣。"
    ),

    Exercise(
        id = "u122_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan begini bisa menghemat banyak uang.",
        targetHanzi = "这样 可以 省 很多 钱。",
        targetPinyin = "Zhèyàng kěyǐ shěng hěnduō qián.",
        wordChips = listOf("可以:kěyǐ", "这样:Zhèyàng", "省:shěng", "钱。:qián.", "很多:hěnduō"),
        correctAnswer = "这样,可以,省,很多,钱。",
        audioToSpeak = "这样可以省很多钱。"
    )
)

val bab122Stage4Part2Exercises = listOf(
    Exercise(
        id = "u122_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省",
        targetPinyin = "shěng",
        targetTranslation = "Menghemat",
        correctAnswer = "Menghemat",
        audioToSpeak = "省",
        pictureOptions = listOf(
            PictureOption("u122_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u122_s4_p2_opt1_1", "Menghemat", "", R.drawable.art_tour_travel, true),
            PictureOption("u122_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u122_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u122_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "折扣",
        targetPinyin = "zhékòu",
        targetTranslation = "Diskon",
        correctAnswer = "Diskon",
        audioToSpeak = "折扣",
        pictureOptions = listOf(
            PictureOption("u122_s4_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u122_s4_p2_q2_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u122_s4_p2_q2_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u122_s4_p2_q2_pc1_opt2", "Diskon", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u122_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s4_p2_m2_1", "折扣", "zhékòu", "Diskon"),
            MatchPairItem("u122_s4_p2_m2_2", "省", "shěng", "Menghemat")
        )
    ),

    Exercise(
        id = "u122_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghemat",
        sentenceWithBlank = "省 (________)",
        targetHanzi = "省",
        targetPinyin = "shěng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "省"
    ),

    Exercise(
        id = "u122_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐地铁 去 上班 可以 省 时间。",
        targetPinyin = "Zuòdìtiě qù shàngbān kěyǐ shěng shíjiān.",
        targetTranslation = "Naik kereta bawah tanah ke kantor bisa menghemat waktu.",
        correctAnswer = "Naik kereta bawah tanah ke kantor bisa menghemat waktu.",
        audioToSpeak = "坐地铁去上班可以省时间。",
        options = listOf(
            "Naik kereta bawah tanah ke kantor bisa menghemat waktu.",
            "Harga jual baju ini adalah dua ratus yuan.",
            "Kabarnya bulan depan sayuran mungkin akan naik harga.",
            "Hari ini baju ada diskon."
        )
    ),

    Exercise(
        id = "u122_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 店 给 老顾客 很大 折扣。",
        targetPinyin = "Zhèjiā diàn gěi lǎogùkè hěndà zhékòu.",
        targetTranslation = "Toko ini memberi diskon besar untuk pelanggan lama.",
        correctAnswer = "Toko ini memberi diskon besar untuk pelanggan lama.",
        illustrationRes = 0,
        audioToSpeak = "这家店给老顾客很大折扣。",
        options = listOf(
            "Toko ini memberi diskon besar untuk pelanggan lama.",
            "Ponsel saya sudah kehabisan pulsa.",
            "Biaya wisata kali ini tidak banyak.",
            "Membeli buku ini di internet gratis ongkos kirim."
        )
    ),

    Exercise(
        id = "u122_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik kereta bawah tanah ke kantor bisa menghemat waktu.",
        targetHanzi = "坐地铁 去 上班 可以 省 时间。",
        targetPinyin = "Zuòdìtiě qù shàngbān kěyǐ shěng shíjiān.",
        wordChips = listOf("时间。:shíjiān.", "可以:kěyǐ", "去:qù", "省:shěng", "上班:shàngbān", "坐地铁:Zuòdìtiě"),
        correctAnswer = "坐地铁,去,上班,可以,省,时间。",
        illustrationRes = 0,
        audioToSpeak = "坐地铁去上班可以省时间。"
    ),

    Exercise(
        id = "u122_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko ini memberi diskon besar untuk pelanggan lama.",
        targetHanzi = "这家 店 给 老顾客 很大 折扣。",
        targetPinyin = "Zhèjiā diàn gěi lǎogùkè hěndà zhékòu.",
        wordChips = listOf("很大:hěndà", "老顾客:lǎogùkè", "折扣。:zhékòu.", "给:gěi", "这家:Zhèjiā", "店:diàn"),
        correctAnswer = "这家,店,给,老顾客,很大,折扣。",
        audioToSpeak = "这家店给老顾客很大折扣。"
    )
)
