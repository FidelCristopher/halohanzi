package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab129Stage3Part1Exercises = listOf(
    Exercise(
        id = "u129_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请妥善保管药品。",
        targetPinyin = "Qǐng tuǒshàn bǎoguǎn yàopǐn.",
        targetTranslation = "Harap simpan obat-obatan dengan baik.",
        dialogueSpeakerText = "水果含有丰富维生素。",
        dialogueSpeakerPinyin = "Shuǐguǒ hányǒu fēngfù wéishēngsù.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("保管:bǎoguǎn", "请:Qǐng", "妥善:tuǒshàn", "药品。:yàopǐn."),
        correctAnswer = "请,妥善,保管,药品。",
        audioToSpeak = "请妥善保管药品。"
    ),
    Exercise(
        id = "u129_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水果含有丰富维生素。",
        targetPinyin = "Shuǐguǒ hányǒu fēngfù wéishēngsù.",
        targetTranslation = "Buah mengandung banyak vitamin.",
        dialogueSpeakerText = "请妥善保管药品。",
        dialogueSpeakerPinyin = "Qǐng tuǒshàn bǎoguǎn yàopǐn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("维生素。:wéishēngsù.", "丰富:fēngfù", "水果:Shuǐguǒ", "含有:hányǒu"),
        correctAnswer = "水果,含有,丰富,维生素。",
        audioToSpeak = "水果含有丰富维生素。"
    ),
    Exercise(
        id = "u129_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请妥善保管药品。",
        targetPinyin = "Qǐng tuǒshàn bǎoguǎn yàopǐn.",
        targetTranslation = "Harap simpan obat-obatan dengan baik.",
        sentenceWithBlank = "____ 妥善 保管 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "药品。:yàopǐn.", "保管:bǎoguǎn", "妥善:tuǒshàn"),
        correctAnswer = "请,药品。",
        audioToSpeak = "请妥善保管药品。"
    ),
    Exercise(
        id = "u129_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水果含有丰富维生素。",
        targetPinyin = "Shuǐguǒ hányǒu fēngfù wéishēngsù.",
        targetTranslation = "Buah mengandung banyak vitamin.",
        sentenceWithBlank = "____ 含有 丰富 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水果:Shuǐguǒ", "维生素。:wéishēngsù.", "丰富:fēngfù", "含有:hányǒu"),
        correctAnswer = "水果,维生素。",
        audioToSpeak = "水果含有丰富维生素。"
    ),
    Exercise(
        id = "u129_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药品",
        targetPinyin = "yàopǐn",
        targetTranslation = "obat-obatan, farmasi",
        correctAnswer = "obat-obatan, farmasi",
        audioToSpeak = "药品",
        pictureOptions = listOf(
            PictureOption("u129_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u129_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u129_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u129_s3_p1_opt1_1", "obat-obatan, farmasi", "", R.drawable.art_med_pharmacy, true)
        )
    ),

    Exercise(
        id = "u129_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药物",
        targetPinyin = "yàowù",
        targetTranslation = "obat, pengobatan",
        correctAnswer = "obat, pengobatan",
        audioToSpeak = "药物",
        pictureOptions = listOf(
            PictureOption("u129_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u129_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u129_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u129_s3_p1_opt2_1", "obat, pengobatan", "", R.drawable.art_med_pharmacy, true)
        )
    ),

    Exercise(
        id = "u129_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含有",
        targetPinyin = "hányǒu",
        targetTranslation = "mengandung",
        correctAnswer = "mengandung",
        audioToSpeak = "含有",
        pictureOptions = listOf(
            PictureOption("u129_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u129_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u129_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u129_s3_p1_q3_pc1_opt2", "mengandung", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u129_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s3_p1_m3_1", "药品", "yàopǐn", "obat-obatan, farmasi"),
            MatchPairItem("u129_s3_p1_m3_2", "药物", "yàowù", "obat, pengobatan"),
            MatchPairItem("u129_s3_p1_m3_3", "含有", "hányǒu", "mengandung")
        )
    ),

    Exercise(
        id = "u129_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obat-obatan, farmasi",
        sentenceWithBlank = "药品 (________)",
        targetHanzi = "药品",
        targetPinyin = "yàopǐn",
        correctAnswer = "yaopin",
        keyboardKeys = listOf("y", "a", "o", "p", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "药品"
    ),

    Exercise(
        id = "u129_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obat, pengobatan",
        sentenceWithBlank = "药物 (________)",
        targetHanzi = "药物",
        targetPinyin = "yàowù",
        correctAnswer = "yaowu",
        keyboardKeys = listOf("y", "a", "o", "w", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "药物"
    ),

    Exercise(
        id = "u129_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 妥善 保管 药品。",
        targetPinyin = "Qǐng tuǒshàn bǎoguǎn yàopǐn.",
        targetTranslation = "Harap simpan obat-obatan dengan baik.",
        correctAnswer = "Harap simpan obat-obatan dengan baik.",
        audioToSpeak = "请妥善保管药品。",
        options = listOf(
            "Harap simpan obat-obatan dengan baik.",
            "Dokter dengan cepat menyembuhkan batuk saya.",
            "Buah mengandung banyak vitamin.",
            "Obat ini mengandung sedikit kandungan alkohol."
        )
    ),

    Exercise(
        id = "u129_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "水果 含有 丰富 维生素。",
        targetPinyin = "Shuǐguǒ hányǒu fēngfù wéishēngsù.",
        targetTranslation = "Buah mengandung banyak vitamin.",
        correctAnswer = "Buah mengandung banyak vitamin.",
        illustrationRes = 0,
        audioToSpeak = "水果含有丰富维生素。",
        options = listOf(
            "Buah mengandung banyak vitamin.",
            "Operasinya sangat berhasil.",
            "Dokter memakai sarung tangan.",
            "Kami sedang mengurus prosedur keluar rumah sakit."
        )
    ),

    Exercise(
        id = "u129_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap simpan obat-obatan dengan baik.",
        targetHanzi = "请 妥善 保管 药品。",
        targetPinyin = "Qǐng tuǒshàn bǎoguǎn yàopǐn.",
        wordChips = listOf("保管:bǎoguǎn", "请:Qǐng", "妥善:tuǒshàn", "药品。:yàopǐn."),
        correctAnswer = "请,妥善,保管,药品。",
        illustrationRes = 0,
        audioToSpeak = "请妥善保管药品。"
    ),

    Exercise(
        id = "u129_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buah mengandung banyak vitamin.",
        targetHanzi = "水果 含有 丰富 维生素。",
        targetPinyin = "Shuǐguǒ hányǒu fēngfù wéishēngsù.",
        wordChips = listOf("维生素。:wéishēngsù.", "丰富:fēngfù", "水果:Shuǐguǒ", "含有:hányǒu"),
        correctAnswer = "水果,含有,丰富,维生素。",
        audioToSpeak = "水果含有丰富维生素。"
    )
)

val bab129Stage3Part2Exercises = listOf(
    Exercise(
        id = "u129_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药物",
        targetPinyin = "yàowù",
        targetTranslation = "obat, pengobatan",
        correctAnswer = "obat, pengobatan",
        audioToSpeak = "药物",
        pictureOptions = listOf(
            PictureOption("u129_s3_p2_opt1_1", "obat, pengobatan", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u129_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u129_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u129_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u129_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含有",
        targetPinyin = "hányǒu",
        targetTranslation = "mengandung",
        correctAnswer = "mengandung",
        audioToSpeak = "含有",
        pictureOptions = listOf(
            PictureOption("u129_s3_p2_opt2_1", "mengandung", "", R.drawable.art_pos_in, true),
            PictureOption("u129_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u129_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u129_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u129_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药品",
        targetPinyin = "yàopǐn",
        targetTranslation = "obat-obatan, farmasi",
        correctAnswer = "obat-obatan, farmasi",
        audioToSpeak = "药品",
        pictureOptions = listOf(
            PictureOption("u129_s3_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u129_s3_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u129_s3_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u129_s3_p2_q3_pc1_opt3", "obat-obatan, farmasi", "", R.drawable.art_med_pharmacy, true)
        )
    ),
    Exercise(
        id = "u129_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s3_p2_m3_1", "药品", "yàopǐn", "obat-obatan, farmasi"),
            MatchPairItem("u129_s3_p2_m3_2", "药物", "yàowù", "obat, pengobatan"),
            MatchPairItem("u129_s3_p2_m3_3", "含有", "hányǒu", "mengandung")
        )
    ),

    Exercise(
        id = "u129_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obat, pengobatan",
        sentenceWithBlank = "药物 (________)",
        targetHanzi = "药物",
        targetPinyin = "yàowù",
        correctAnswer = "yaowu",
        keyboardKeys = listOf("y", "a", "o", "w", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "药物"
    ),

    Exercise(
        id = "u129_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengandung",
        sentenceWithBlank = "含有 (________)",
        targetHanzi = "含有",
        targetPinyin = "hányǒu",
        correctAnswer = "hanyou",
        keyboardKeys = listOf("h", "a", "n", "y", "o", "u", "e", "i", "g", "s", "t", "l"),
        audioToSpeak = "含有"
    ),

    Exercise(
        id = "u129_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 药物 含有 少量 酒精 成分。",
        targetPinyin = "Zhèzhǒng yàowù hányǒu shǎoliàng jiǔjīng chéngfèn.",
        targetTranslation = "Obat ini mengandung sedikit kandungan alkohol.",
        correctAnswer = "Obat ini mengandung sedikit kandungan alkohol.",
        audioToSpeak = "这种药物含有少量酒精成分。",
        options = listOf(
            "Obat ini mengandung sedikit kandungan alkohol.",
            "Harap simpan obat-obatan dengan baik.",
            "Buah mengandung banyak vitamin.",
            "Saat membeli obat harus melihat tanggal produksi dengan jelas."
        )
    ),

    Exercise(
        id = "u129_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "买 药品 时要 看清 生产 日期。",
        targetPinyin = "Mǎi yàopǐn shíyào kànqīng shēngchǎn rìqī.",
        targetTranslation = "Saat membeli obat harus melihat tanggal produksi dengan jelas.",
        correctAnswer = "Saat membeli obat harus melihat tanggal produksi dengan jelas.",
        illustrationRes = 0,
        audioToSpeak = "买药品时要看清生产日期。",
        options = listOf(
            "Saat membeli obat harus melihat tanggal produksi dengan jelas.",
            "Dokter memakai sarung tangan.",
            "Kami sedang mengurus prosedur keluar rumah sakit.",
            "Sebelum operasi perlu persiapan yang matang."
        )
    ),

    Exercise(
        id = "u129_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Obat ini mengandung sedikit kandungan alkohol.",
        targetHanzi = "这种 药物 含有 少量 酒精 成分。",
        targetPinyin = "Zhèzhǒng yàowù hányǒu shǎoliàng jiǔjīng chéngfèn.",
        wordChips = listOf("成分。:chéngfèn.", "少量:shǎoliàng", "这种:Zhèzhǒng", "酒精:jiǔjīng", "含有:hányǒu", "药物:yàowù"),
        correctAnswer = "这种,药物,含有,少量,酒精,成分。",
        illustrationRes = 0,
        audioToSpeak = "这种药物含有少量酒精成分。"
    ),

    Exercise(
        id = "u129_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat membeli obat harus melihat tanggal produksi dengan jelas.",
        targetHanzi = "买 药品 时要 看清 生产 日期。",
        targetPinyin = "Mǎi yàopǐn shíyào kànqīng shēngchǎn rìqī.",
        wordChips = listOf("时要:shíyào", "买:Mǎi", "日期。:rìqī.", "生产:shēngchǎn", "药品:yàopǐn", "看清:kànqīng"),
        correctAnswer = "买,药品,时要,看清,生产,日期。",
        audioToSpeak = "买药品时要看清生产日期。"
    )
)
