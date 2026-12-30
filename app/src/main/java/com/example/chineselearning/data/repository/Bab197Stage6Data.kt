package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab197Stage6Part1Exercises = listOf(
    Exercise(
        id = "u197_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "航班延误后航空公司给了乘客补偿",
        targetPinyin = "Hángbān yánwù hòu hángkōnggōngsī gěi le chéngkè bǔcháng",
        targetTranslation = "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang.",
        dialogueSpeakerText = "大家讨论后觉得这个方案很可行",
        dialogueSpeakerPinyin = "Dàjiā tǎolùn hòu juéde zhège fāng’àn hěn kěxíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("航空公司:hángkōnggōngsī", "了:le", "补偿:bǔcháng", "延误:yánwù", "后:hòu", "航班:Hángbān", "给:gěi", "乘客:chéngkè"),
        correctAnswer = "航班,延误,后,航空公司,给,了,乘客,补偿",
        audioToSpeak = "航班延误后航空公司给了乘客补偿"
    ),
    Exercise(
        id = "u197_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家讨论后觉得这个方案很可行",
        targetPinyin = "Dàjiā tǎolùn hòu juéde zhège fāng’àn hěn kěxíng",
        targetTranslation = "Setelah diskusi semua merasa rencana ini sangat layak.",
        dialogueSpeakerText = "航班延误后航空公司给了乘客补偿",
        dialogueSpeakerPinyin = "Hángbān yánwù hòu hángkōnggōngsī gěi le chéngkè bǔcháng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("讨论:tǎolùn", "很:hěn", "大家:Dàjiā", "方案:fāng’àn", "可行:kěxíng", "觉得:juéde", "这个:zhège", "后:hòu"),
        correctAnswer = "大家,讨论,后,觉得,这个,方案,很,可行",
        audioToSpeak = "大家讨论后觉得这个方案很可行"
    ),
    Exercise(
        id = "u197_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "航班延误后航空公司给了乘客补偿",
        targetPinyin = "Hángbān yánwù hòu hángkōnggōngsī gěi le chéngkè bǔcháng",
        targetTranslation = "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang.",
        sentenceWithBlank = "____ 延误 后 航空公司 给 了 乘客 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("航班:Hángbān", "补偿:bǔcháng", "航空公司:hángkōnggōngsī", "了:le"),
        correctAnswer = "航班,补偿",
        audioToSpeak = "航班延误后航空公司给了乘客补偿"
    ),
    Exercise(
        id = "u197_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家讨论后觉得这个方案很可行",
        targetPinyin = "Dàjiā tǎolùn hòu juéde zhège fāng’àn hěn kěxíng",
        targetTranslation = "Setelah diskusi semua merasa rencana ini sangat layak.",
        sentenceWithBlank = "____ 讨论 后 觉得 这个 方案 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "可行:kěxíng", "讨论:tǎolùn", "很:hěn"),
        correctAnswer = "大家,可行",
        audioToSpeak = "大家讨论后觉得这个方案很可行"
    ),
    Exercise(
        id = "u197_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补偿",
        targetPinyin = "bǔcháng",
        targetTranslation = "ganti rugi / kompensasi",
        correctAnswer = "ganti rugi / kompensasi",
        audioToSpeak = "补偿",
        pictureOptions = listOf(
            PictureOption("u197_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u197_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u197_s6_p1_opt1_1", "ganti rugi / kompensasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u197_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u197_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可行",
        targetPinyin = "kěxíng",
        targetTranslation = "layak / dapat dilaksanakan",
        correctAnswer = "layak / dapat dilaksanakan",
        audioToSpeak = "可行",
        pictureOptions = listOf(
            PictureOption("u197_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u197_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u197_s6_p1_opt2_1", "layak / dapat dilaksanakan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u197_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u197_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类别",
        targetPinyin = "lèibié",
        targetTranslation = "kategori / golongan",
        correctAnswer = "kategori / golongan",
        audioToSpeak = "类别",
        pictureOptions = listOf(
            PictureOption("u197_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u197_s6_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u197_s6_p1_q3_pc1_opt3", "kategori / golongan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u197_s6_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u197_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s6_p1_m3_1", "补偿", "bǔcháng", "ganti rugi / kompensasi"),
            MatchPairItem("u197_s6_p1_m3_2", "可行", "kěxíng", "layak / dapat dilaksanakan"),
            MatchPairItem("u197_s6_p1_m3_3", "类别", "lèibié", "kategori / golongan")
        )
    ),

    Exercise(
        id = "u197_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ganti rugi / kompensasi",
        sentenceWithBlank = "补偿 (________)",
        targetHanzi = "补偿",
        targetPinyin = "bǔcháng",
        correctAnswer = "buchang",
        keyboardKeys = listOf("b", "u", "c", "h", "a", "n", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "补偿"
    ),

    Exercise(
        id = "u197_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "layak / dapat dilaksanakan",
        sentenceWithBlank = "可行 (________)",
        targetHanzi = "可行",
        targetPinyin = "kěxíng",
        correctAnswer = "kexing",
        keyboardKeys = listOf("k", "e", "x", "i", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "可行"
    ),

    Exercise(
        id = "u197_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "航班 延误 后 航空公司 给 了 乘客 补偿",
        targetPinyin = "Hángbān yánwù hòu hángkōnggōngsī gěi le chéngkè bǔcháng",
        targetTranslation = "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang.",
        correctAnswer = "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang.",
        audioToSpeak = "航班延误后航空公司给了乘客补偿",
        options = listOf(
            "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang.",
            "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
            "Seiring kemajuan teknologi hidup kian hari makin praktis.",
            "Kesadaran lingkungan masyarakat hari demi hari makin kuat."
        )
    ),

    Exercise(
        id = "u197_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 讨论 后 觉得 这个 方案 很 可行",
        targetPinyin = "Dàjiā tǎolùn hòu juéde zhège fāng’àn hěn kěxíng",
        targetTranslation = "Setelah diskusi semua merasa rencana ini sangat layak.",
        correctAnswer = "Setelah diskusi semua merasa rencana ini sangat layak.",
        illustrationRes = 0,
        audioToSpeak = "大家讨论后觉得这个方案很可行",
        options = listOf(
            "Setelah diskusi semua merasa rencana ini sangat layak.",
            "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang.",
            "Tolong buang sampah sesuai kategorinya dengan benar.",
            "Saran ini selain hemat juga sangat layak dijalankan."
        )
    ),

    Exercise(
        id = "u197_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang.",
        targetHanzi = "航班 延误 后 航空公司 给 了 乘客 补偿",
        targetPinyin = "Hángbān yánwù hòu hángkōnggōngsī gěi le chéngkè bǔcháng",
        wordChips = listOf("航空公司:hángkōnggōngsī", "了:le", "补偿:bǔcháng", "延误:yánwù", "后:hòu", "航班:Hángbān", "给:gěi", "乘客:chéngkè"),
        correctAnswer = "航班,延误,后,航空公司,给,了,乘客,补偿",
        illustrationRes = 0,
        audioToSpeak = "航班延误后航空公司给了乘客补偿"
    ),

    Exercise(
        id = "u197_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah diskusi semua merasa rencana ini sangat layak.",
        targetHanzi = "大家 讨论 后 觉得 这个 方案 很 可行",
        targetPinyin = "Dàjiā tǎolùn hòu juéde zhège fāng’àn hěn kěxíng",
        wordChips = listOf("讨论:tǎolùn", "很:hěn", "大家:Dàjiā", "方案:fāng’àn", "可行:kěxíng", "觉得:juéde", "这个:zhège", "后:hòu"),
        correctAnswer = "大家,讨论,后,觉得,这个,方案,很,可行",
        audioToSpeak = "大家讨论后觉得这个方案很可行"
    )
)

val bab197Stage6Part2Exercises = listOf(
    Exercise(
        id = "u197_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可行",
        targetPinyin = "kěxíng",
        targetTranslation = "layak / dapat dilaksanakan",
        correctAnswer = "layak / dapat dilaksanakan",
        audioToSpeak = "可行",
        pictureOptions = listOf(
            PictureOption("u197_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u197_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u197_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u197_s6_p2_opt1_1", "layak / dapat dilaksanakan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u197_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类别",
        targetPinyin = "lèibié",
        targetTranslation = "kategori / golongan",
        correctAnswer = "kategori / golongan",
        audioToSpeak = "类别",
        pictureOptions = listOf(
            PictureOption("u197_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u197_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u197_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u197_s6_p2_opt2_1", "kategori / golongan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u197_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补偿",
        targetPinyin = "bǔcháng",
        targetTranslation = "ganti rugi / kompensasi",
        correctAnswer = "ganti rugi / kompensasi",
        audioToSpeak = "补偿",
        pictureOptions = listOf(
            PictureOption("u197_s6_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u197_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u197_s6_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u197_s6_p2_q3_pc1_opt4", "ganti rugi / kompensasi", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u197_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s6_p2_m3_1", "补偿", "bǔcháng", "ganti rugi / kompensasi"),
            MatchPairItem("u197_s6_p2_m3_2", "可行", "kěxíng", "layak / dapat dilaksanakan"),
            MatchPairItem("u197_s6_p2_m3_3", "类别", "lèibié", "kategori / golongan")
        )
    ),

    Exercise(
        id = "u197_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "layak / dapat dilaksanakan",
        sentenceWithBlank = "可行 (________)",
        targetHanzi = "可行",
        targetPinyin = "kěxíng",
        correctAnswer = "kexing",
        keyboardKeys = listOf("k", "e", "x", "i", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "可行"
    ),

    Exercise(
        id = "u197_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kategori / golongan",
        sentenceWithBlank = "类别 (________)",
        targetHanzi = "类别",
        targetPinyin = "lèibié",
        correctAnswer = "leibie",
        keyboardKeys = listOf("l", "e", "i", "b", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "类别"
    ),

    Exercise(
        id = "u197_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 按 垃圾 类别 正确 投放",
        targetPinyin = "Qǐng àn lājī lèibié zhèngquè tóufàng",
        targetTranslation = "Tolong buang sampah sesuai kategorinya dengan benar.",
        correctAnswer = "Tolong buang sampah sesuai kategorinya dengan benar.",
        audioToSpeak = "请按垃圾类别正确投放",
        options = listOf(
            "Tolong buang sampah sesuai kategorinya dengan benar.",
            "Seiring kemajuan teknologi hidup kian hari makin praktis.",
            "Kesadaran lingkungan masyarakat hari demi hari makin kuat.",
            "Adik semester ini belajar sangat giat."
        )
    ),

    Exercise(
        id = "u197_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 建议 既 省钱 又 切实 可行",
        targetPinyin = "Zhège jiànyì jì shěngqián yòu qièshí kěxíng",
        targetTranslation = "Saran ini selain hemat juga sangat layak dijalankan.",
        correctAnswer = "Saran ini selain hemat juga sangat layak dijalankan.",
        illustrationRes = 0,
        audioToSpeak = "这个建议既省钱又切实可行",
        options = listOf(
            "Saran ini selain hemat juga sangat layak dijalankan.",
            "Setelah diskusi semua merasa rencana ini sangat layak.",
            "Tolong buang sampah sesuai kategorinya dengan benar.",
            "Ketebalan jam tangan ini hanya delapan milimeter."
        )
    ),

    Exercise(
        id = "u197_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong buang sampah sesuai kategorinya dengan benar.",
        targetHanzi = "请 按 垃圾 类别 正确 投放",
        targetPinyin = "Qǐng àn lājī lèibié zhèngquè tóufàng",
        wordChips = listOf("投放:tóufàng", "类别:lèibié", "正确:zhèngquè", "按:àn", "请:Qǐng", "垃圾:lājī"),
        correctAnswer = "请,按,垃圾,类别,正确,投放",
        illustrationRes = 0,
        audioToSpeak = "请按垃圾类别正确投放"
    ),

    Exercise(
        id = "u197_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saran ini selain hemat juga sangat layak dijalankan.",
        targetHanzi = "这个 建议 既 省钱 又 切实 可行",
        targetPinyin = "Zhège jiànyì jì shěngqián yòu qièshí kěxíng",
        wordChips = listOf("建议:jiànyì", "这个:Zhège", "省钱:shěngqián", "又:yòu", "可行:kěxíng", "既:jì", "切实:qièshí"),
        correctAnswer = "这个,建议,既,省钱,又,切实,可行",
        audioToSpeak = "这个建议既省钱又切实可行"
    )
)
