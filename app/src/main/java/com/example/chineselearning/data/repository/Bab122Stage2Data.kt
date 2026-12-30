package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab122Stage2Part1Exercises = listOf(
    Exercise(
        id = "u122_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这些货物明天到达。",
        targetPinyin = "Zhèxiē huòwù míngtiān dàodá.",
        targetTranslation = "Barang dagangan ini tiba besok.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("明天:míngtiān", "到达。:dàodá.", "货物:huòwù", "这些:Zhèxiē"),
        correctAnswer = "这些,货物,明天,到达。",
        audioToSpeak = "这些货物明天到达。"
    ),
    Exercise(
        id = "u122_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请拿好自己的物品。",
        targetPinyin = "Qǐng náhǎo zìjǐde wùpǐn.",
        targetTranslation = "Harap bawa baik-baik barang milik sendiri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "拿好:náhǎo", "自己的:zìjǐde", "物品。:wùpǐn."),
        correctAnswer = "请,拿好,自己的,物品。",
        audioToSpeak = "请拿好自己的物品。"
    ),
    Exercise(
        id = "u122_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这些货物明天到达。",
        targetPinyin = "Zhèxiē huòwù míngtiān dàodá.",
        targetTranslation = "Barang dagangan ini tiba besok.",
        sentenceWithBlank = "____ 货物 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这些:Zhèxiē", "到达。:dàodá.", "明天:míngtiān", "货物:huòwù"),
        correctAnswer = "这些,到达。",
        audioToSpeak = "这些货物明天到达。"
    ),
    Exercise(
        id = "u122_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请拿好自己的物品。",
        targetPinyin = "Qǐng náhǎo zìjǐde wùpǐn.",
        targetTranslation = "Harap bawa baik-baik barang milik sendiri.",
        sentenceWithBlank = "____ 拿好 自己的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "物品。:wùpǐn.", "拿好:náhǎo", "自己的:zìjǐde"),
        correctAnswer = "请,物品。",
        audioToSpeak = "请拿好自己的物品。"
    ),
    Exercise(
        id = "u122_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货物",
        targetPinyin = "huòwù",
        targetTranslation = "Barang dagangan",
        correctAnswer = "Barang dagangan",
        audioToSpeak = "货物",
        pictureOptions = listOf(
            PictureOption("u122_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u122_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u122_s2_p1_opt1_1", "Barang dagangan", "", R.drawable.art_edu_school, true),
            PictureOption("u122_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u122_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物品",
        targetPinyin = "wùpǐn",
        targetTranslation = "Barang / benda",
        correctAnswer = "Barang / benda",
        audioToSpeak = "物品",
        pictureOptions = listOf(
            PictureOption("u122_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u122_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u122_s2_p1_opt2_1", "Barang / benda", "", R.drawable.art_edu_classroom, true),
            PictureOption("u122_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u122_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用品",
        targetPinyin = "yòngpǐn",
        targetTranslation = "Perlengkapan",
        correctAnswer = "Perlengkapan",
        audioToSpeak = "用品",
        pictureOptions = listOf(
            PictureOption("u122_s2_p1_q3_pc1_opt3", "Perlengkapan", "", R.drawable.art_digi_internet, true),
            PictureOption("u122_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u122_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u122_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u122_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s2_p1_m3_1", "货物", "huòwù", "Barang dagangan"),
            MatchPairItem("u122_s2_p1_m3_2", "物品", "wùpǐn", "Barang / benda"),
            MatchPairItem("u122_s2_p1_m3_3", "用品", "yòngpǐn", "Perlengkapan")
        )
    ),

    Exercise(
        id = "u122_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Barang dagangan",
        sentenceWithBlank = "货物 (________)",
        targetHanzi = "货物",
        targetPinyin = "huòwù",
        correctAnswer = "huowu",
        keyboardKeys = listOf("h", "u", "o", "w", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "货物"
    ),

    Exercise(
        id = "u122_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Barang / benda",
        sentenceWithBlank = "物品 (________)",
        targetHanzi = "物品",
        targetPinyin = "wùpǐn",
        correctAnswer = "wupin",
        keyboardKeys = listOf("w", "u", "p", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "物品"
    ),

    Exercise(
        id = "u122_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 货物 明天 到达。",
        targetPinyin = "Zhèxiē huòwù míngtiān dàodá.",
        targetTranslation = "Barang dagangan ini tiba besok.",
        correctAnswer = "Barang dagangan ini tiba besok.",
        audioToSpeak = "这些货物明天到达。",
        options = listOf(
            "Barang dagangan ini tiba besok.",
            "Toko ini menjual banyak perlengkapan olahraga.",
            "Barang dagangan di toko tersusun sangat rapi.",
            "Harga barang di sini tidak terlalu tinggi."
        )
    ),

    Exercise(
        id = "u122_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 拿好 自己的 物品。",
        targetPinyin = "Qǐng náhǎo zìjǐde wùpǐn.",
        targetTranslation = "Harap bawa baik-baik barang milik sendiri.",
        correctAnswer = "Harap bawa baik-baik barang milik sendiri.",
        illustrationRes = 0,
        audioToSpeak = "请拿好自己的物品。",
        options = listOf(
            "Harap bawa baik-baik barang milik sendiri.",
            "Tahun ini kopi naik harga lagi.",
            "Harga jual baju ini adalah dua ratus yuan.",
            "Kabarnya bulan depan sayuran mungkin akan naik harga."
        )
    ),

    Exercise(
        id = "u122_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barang dagangan ini tiba besok.",
        targetHanzi = "这些 货物 明天 到达。",
        targetPinyin = "Zhèxiē huòwù míngtiān dàodá.",
        wordChips = listOf("明天:míngtiān", "到达。:dàodá.", "货物:huòwù", "这些:Zhèxiē"),
        correctAnswer = "这些,货物,明天,到达。",
        illustrationRes = 0,
        audioToSpeak = "这些货物明天到达。"
    ),

    Exercise(
        id = "u122_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap bawa baik-baik barang milik sendiri.",
        targetHanzi = "请 拿好 自己的 物品。",
        targetPinyin = "Qǐng náhǎo zìjǐde wùpǐn.",
        wordChips = listOf("请:Qǐng", "拿好:náhǎo", "自己的:zìjǐde", "物品。:wùpǐn."),
        correctAnswer = "请,拿好,自己的,物品。",
        audioToSpeak = "请拿好自己的物品。"
    )
)

val bab122Stage2Part2Exercises = listOf(
    Exercise(
        id = "u122_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物品",
        targetPinyin = "wùpǐn",
        targetTranslation = "Barang / benda",
        correctAnswer = "Barang / benda",
        audioToSpeak = "物品",
        pictureOptions = listOf(
            PictureOption("u122_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u122_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u122_s2_p2_opt1_1", "Barang / benda", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u122_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u122_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用品",
        targetPinyin = "yòngpǐn",
        targetTranslation = "Perlengkapan",
        correctAnswer = "Perlengkapan",
        audioToSpeak = "用品",
        pictureOptions = listOf(
            PictureOption("u122_s2_p2_opt2_1", "Perlengkapan", "", R.drawable.art_digi_internet, true),
            PictureOption("u122_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u122_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u122_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u122_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货物",
        targetPinyin = "huòwù",
        targetTranslation = "Barang dagangan",
        correctAnswer = "Barang dagangan",
        audioToSpeak = "货物",
        pictureOptions = listOf(
            PictureOption("u122_s2_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u122_s2_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u122_s2_p2_q3_pc1_opt4", "Barang dagangan", "", R.drawable.art_edu_school, true),
            PictureOption("u122_s2_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u122_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s2_p2_m3_1", "货物", "huòwù", "Barang dagangan"),
            MatchPairItem("u122_s2_p2_m3_2", "物品", "wùpǐn", "Barang / benda"),
            MatchPairItem("u122_s2_p2_m3_3", "用品", "yòngpǐn", "Perlengkapan")
        )
    ),

    Exercise(
        id = "u122_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Barang / benda",
        sentenceWithBlank = "物品 (________)",
        targetHanzi = "物品",
        targetPinyin = "wùpǐn",
        correctAnswer = "wupin",
        keyboardKeys = listOf("w", "u", "p", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "物品"
    ),

    Exercise(
        id = "u122_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perlengkapan",
        sentenceWithBlank = "用品 (________)",
        targetHanzi = "用品",
        targetPinyin = "yòngpǐn",
        correctAnswer = "yongpin",
        keyboardKeys = listOf("y", "o", "n", "g", "p", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "用品"
    ),

    Exercise(
        id = "u122_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店 卖 很多 体育 用品。",
        targetPinyin = "Zhèjiā diàn mài hěnduō tǐyù yòngpǐn.",
        targetTranslation = "Toko ini menjual banyak perlengkapan olahraga.",
        correctAnswer = "Toko ini menjual banyak perlengkapan olahraga.",
        audioToSpeak = "这家店卖很多体育用品。",
        options = listOf(
            "Toko ini menjual banyak perlengkapan olahraga.",
            "Barang dagangan di toko tersusun sangat rapi.",
            "Harga barang di sini tidak terlalu tinggi.",
            "Tahun ini kopi naik harga lagi."
        )
    ),

    Exercise(
        id = "u122_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "店里 的 货物 摆得 很 整齐。",
        targetPinyin = "Diànlǐ de huòwù bǎide hěn zhěngqí.",
        targetTranslation = "Barang dagangan di toko tersusun sangat rapi.",
        correctAnswer = "Barang dagangan di toko tersusun sangat rapi.",
        illustrationRes = 0,
        audioToSpeak = "店里的货物摆得很整齐。",
        options = listOf(
            "Barang dagangan di toko tersusun sangat rapi.",
            "Harga jual baju ini adalah dua ratus yuan.",
            "Kabarnya bulan depan sayuran mungkin akan naik harga.",
            "Hari ini baju ada diskon."
        )
    ),

    Exercise(
        id = "u122_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini menjual banyak perlengkapan olahraga.",
        targetHanzi = "这家 店 卖 很多 体育 用品。",
        targetPinyin = "Zhèjiā diàn mài hěnduō tǐyù yòngpǐn.",
        wordChips = listOf("很多:hěnduō", "这家:Zhèjiā", "店:diàn", "用品。:yòngpǐn.", "卖:mài", "体育:tǐyù"),
        correctAnswer = "这家,店,卖,很多,体育,用品。",
        illustrationRes = 0,
        audioToSpeak = "这家店卖很多体育用品。"
    ),

    Exercise(
        id = "u122_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Barang dagangan di toko tersusun sangat rapi.",
        targetHanzi = "店里 的 货物 摆得 很 整齐。",
        targetPinyin = "Diànlǐ de huòwù bǎide hěn zhěngqí.",
        wordChips = listOf("货物:huòwù", "摆得:bǎide", "很:hěn", "店里:Diànlǐ", "整齐。:zhěngqí.", "的:de"),
        correctAnswer = "店里,的,货物,摆得,很,整齐。",
        audioToSpeak = "店里的货物摆得很整齐。"
    )
)
