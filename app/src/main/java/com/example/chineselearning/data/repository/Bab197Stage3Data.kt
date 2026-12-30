package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab197Stage3Part1Exercises = listOf(
    Exercise(
        id = "u197_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个村子一共有两百多户人家",
        targetPinyin = "Zhège cūnzi yígòng yǒu liǎngbǎi duō hù rénjia",
        targetTranslation = "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
        dialogueSpeakerText = "老家院子里还保留着一口老井",
        dialogueSpeakerPinyin = "Lǎojiā yuànzi lǐ hái bǎoliú zhe yì kǒu lǎo jǐng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一共:yígòng", "人家:rénjia", "有:yǒu", "这个:Zhège", "户:hù", "村子:cūnzi", "多:duō", "两百:liǎngbǎi"),
        correctAnswer = "这个,村子,一共,有,两百,多,户,人家",
        audioToSpeak = "这个村子一共有两百多户人家"
    ),
    Exercise(
        id = "u197_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老家院子里还保留着一口老井",
        targetPinyin = "Lǎojiā yuànzi lǐ hái bǎoliú zhe yì kǒu lǎo jǐng",
        targetTranslation = "Di halaman kampung masih ada sebuah sumur tua.",
        dialogueSpeakerText = "这个村子一共有两百多户人家",
        dialogueSpeakerPinyin = "Zhège cūnzi yígòng yǒu liǎngbǎi duō hù rénjia",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "还:hái", "口:kǒu", "老:lǎo", "井:jǐng", "院子:yuànzi", "一:yì", "老家:Lǎojiā", "保留:bǎoliú", "着:zhe"),
        correctAnswer = "老家,院子,里,还,保留,着,一,口,老,井",
        audioToSpeak = "老家院子里还保留着一口老井"
    ),
    Exercise(
        id = "u197_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个村子一共有两百多户人家",
        targetPinyin = "Zhège cūnzi yígòng yǒu liǎngbǎi duō hù rénjia",
        targetTranslation = "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
        sentenceWithBlank = "____ 村子 一共 有 两百 多 户 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "人家:rénjia", "一共:yígòng", "有:yǒu"),
        correctAnswer = "这个,人家",
        audioToSpeak = "这个村子一共有两百多户人家"
    ),
    Exercise(
        id = "u197_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老家院子里还保留着一口老井",
        targetPinyin = "Lǎojiā yuànzi lǐ hái bǎoliú zhe yì kǒu lǎo jǐng",
        targetTranslation = "Di halaman kampung masih ada sebuah sumur tua.",
        sentenceWithBlank = "____ 院子 里 还 保留 着 一 口 老 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老家:Lǎojiā", "井:jǐng", "里:lǐ", "还:hái"),
        correctAnswer = "老家,井",
        audioToSpeak = "老家院子里还保留着一口老井"
    ),
    Exercise(
        id = "u197_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "户",
        targetPinyin = "hù",
        targetTranslation = "kepala keluarga",
        correctAnswer = "kepala keluarga",
        audioToSpeak = "户",
        pictureOptions = listOf(
            PictureOption("u197_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u197_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u197_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u197_s3_p1_opt1_1", "kepala keluarga", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u197_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "井",
        targetPinyin = "jǐng",
        targetTranslation = "sumur",
        correctAnswer = "sumur",
        audioToSpeak = "井",
        pictureOptions = listOf(
            PictureOption("u197_s3_p1_opt2_1", "sumur", "", R.drawable.art_food_water, true),
            PictureOption("u197_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u197_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u197_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u197_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晾",
        targetPinyin = "liàng",
        targetTranslation = "menjemur / menganginkan",
        correctAnswer = "menjemur / menganginkan",
        audioToSpeak = "晾",
        pictureOptions = listOf(
            PictureOption("u197_s3_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u197_s3_p1_q3_pc1_opt3", "menjemur / menganginkan", "", R.drawable.art_clean_bath, true),
            PictureOption("u197_s3_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u197_s3_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u197_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s3_p1_m3_1", "户", "hù", "kepala keluarga"),
            MatchPairItem("u197_s3_p1_m3_2", "井", "jǐng", "sumur"),
            MatchPairItem("u197_s3_p1_m3_3", "晾", "liàng", "menjemur / menganginkan")
        )
    ),

    Exercise(
        id = "u197_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala keluarga",
        sentenceWithBlank = "户 (________)",
        targetHanzi = "户",
        targetPinyin = "hù",
        correctAnswer = "hu",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "户"
    ),

    Exercise(
        id = "u197_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumur",
        sentenceWithBlank = "井 (________)",
        targetHanzi = "井",
        targetPinyin = "jǐng",
        correctAnswer = "jing",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "井"
    ),

    Exercise(
        id = "u197_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 村子 一共 有 两百 多 户 人家",
        targetPinyin = "Zhège cūnzi yígòng yǒu liǎngbǎi duō hù rénjia",
        targetTranslation = "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
        correctAnswer = "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
        audioToSpeak = "这个村子一共有两百多户人家",
        options = listOf(
            "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
            "Selamat menikmati santapan di ruang makan para tamu.",
            "Di halaman kampung masih ada sebuah sumur tua.",
            "Matahari sudah keluar, cepat jemur pakaian di luar."
        )
    ),

    Exercise(
        id = "u197_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老家 院子 里 还 保留 着 一 口 老 井",
        targetPinyin = "Lǎojiā yuànzi lǐ hái bǎoliú zhe yì kǒu lǎo jǐng",
        targetTranslation = "Di halaman kampung masih ada sebuah sumur tua.",
        correctAnswer = "Di halaman kampung masih ada sebuah sumur tua.",
        illustrationRes = 0,
        audioToSpeak = "老家院子里还保留着一口老井",
        options = listOf(
            "Di halaman kampung masih ada sebuah sumur tua.",
            "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
            "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
            "Seiring kemajuan teknologi hidup kian hari makin praktis."
        )
    ),

    Exercise(
        id = "u197_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
        targetHanzi = "这个 村子 一共 有 两百 多 户 人家",
        targetPinyin = "Zhège cūnzi yígòng yǒu liǎngbǎi duō hù rénjia",
        wordChips = listOf("一共:yígòng", "人家:rénjia", "有:yǒu", "这个:Zhège", "户:hù", "村子:cūnzi", "多:duō", "两百:liǎngbǎi"),
        correctAnswer = "这个,村子,一共,有,两百,多,户,人家",
        illustrationRes = 0,
        audioToSpeak = "这个村子一共有两百多户人家"
    ),

    Exercise(
        id = "u197_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di halaman kampung masih ada sebuah sumur tua.",
        targetHanzi = "老家 院子 里 还 保留 着 一 口 老 井",
        targetPinyin = "Lǎojiā yuànzi lǐ hái bǎoliú zhe yì kǒu lǎo jǐng",
        wordChips = listOf("里:lǐ", "还:hái", "口:kǒu", "老:lǎo", "井:jǐng", "院子:yuànzi", "一:yì", "老家:Lǎojiā", "保留:bǎoliú", "着:zhe"),
        correctAnswer = "老家,院子,里,还,保留,着,一,口,老,井",
        audioToSpeak = "老家院子里还保留着一口老井"
    )
)

val bab197Stage3Part2Exercises = listOf(
    Exercise(
        id = "u197_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "井",
        targetPinyin = "jǐng",
        targetTranslation = "sumur",
        correctAnswer = "sumur",
        audioToSpeak = "井",
        pictureOptions = listOf(
            PictureOption("u197_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u197_s3_p2_opt1_1", "sumur", "", R.drawable.art_food_water, true),
            PictureOption("u197_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u197_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u197_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晾",
        targetPinyin = "liàng",
        targetTranslation = "menjemur / menganginkan",
        correctAnswer = "menjemur / menganginkan",
        audioToSpeak = "晾",
        pictureOptions = listOf(
            PictureOption("u197_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u197_s3_p2_opt2_1", "menjemur / menganginkan", "", R.drawable.art_clean_bath, true),
            PictureOption("u197_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u197_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u197_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "户",
        targetPinyin = "hù",
        targetTranslation = "kepala keluarga",
        correctAnswer = "kepala keluarga",
        audioToSpeak = "户",
        pictureOptions = listOf(
            PictureOption("u197_s3_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u197_s3_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u197_s3_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u197_s3_p2_q3_pc1_opt1", "kepala keluarga", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u197_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s3_p2_m3_1", "户", "hù", "kepala keluarga"),
            MatchPairItem("u197_s3_p2_m3_2", "井", "jǐng", "sumur"),
            MatchPairItem("u197_s3_p2_m3_3", "晾", "liàng", "menjemur / menganginkan")
        )
    ),

    Exercise(
        id = "u197_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumur",
        sentenceWithBlank = "井 (________)",
        targetHanzi = "井",
        targetPinyin = "jǐng",
        correctAnswer = "jing",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "井"
    ),

    Exercise(
        id = "u197_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjemur / menganginkan",
        sentenceWithBlank = "晾 (________)",
        targetHanzi = "晾",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "晾"
    ),

    Exercise(
        id = "u197_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳 出来 了 快 把 衣服 拿 出去 晾",
        targetPinyin = "Tàiyáng chūlái le kuài bǎ yīfu ná chūqù liàng",
        targetTranslation = "Matahari sudah keluar, cepat jemur pakaian di luar.",
        correctAnswer = "Matahari sudah keluar, cepat jemur pakaian di luar.",
        audioToSpeak = "太阳出来了快把衣服拿出去晾",
        options = listOf(
            "Matahari sudah keluar, cepat jemur pakaian di luar.",
            "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
            "Di halaman kampung masih ada sebuah sumur tua.",
            "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh."
        )
    ),

    Exercise(
        id = "u197_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "热茶 先 晾 一会儿 再 喝 免得 烫嘴",
        targetPinyin = "Rèchá xiān liàng yíhuìr zài hē miǎnde tàngzuǐ",
        targetTranslation = "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh.",
        correctAnswer = "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh.",
        illustrationRes = 0,
        audioToSpeak = "热茶先晾一会儿再喝免得烫嘴",
        options = listOf(
            "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh.",
            "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
            "Seiring kemajuan teknologi hidup kian hari makin praktis.",
            "Kesadaran lingkungan masyarakat hari demi hari makin kuat."
        )
    ),

    Exercise(
        id = "u197_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Matahari sudah keluar, cepat jemur pakaian di luar.",
        targetHanzi = "太阳 出来 了 快 把 衣服 拿 出去 晾",
        targetPinyin = "Tàiyáng chūlái le kuài bǎ yīfu ná chūqù liàng",
        wordChips = listOf("出来:chūlái", "衣服:yīfu", "出去:chūqù", "晾:liàng", "把:bǎ", "了:le", "快:kuài", "拿:ná", "太阳:Tàiyáng"),
        correctAnswer = "太阳,出来,了,快,把,衣服,拿,出去,晾",
        illustrationRes = 0,
        audioToSpeak = "太阳出来了快把衣服拿出去晾"
    ),

    Exercise(
        id = "u197_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh.",
        targetHanzi = "热茶 先 晾 一会儿 再 喝 免得 烫嘴",
        targetPinyin = "Rèchá xiān liàng yíhuìr zài hē miǎnde tàngzuǐ",
        wordChips = listOf("一会儿:yíhuìr", "烫嘴:tàngzuǐ", "喝:hē", "先:xiān", "再:zài", "热茶:Rèchá", "晾:liàng", "免得:miǎnde"),
        correctAnswer = "热茶,先,晾,一会儿,再,喝,免得,烫嘴",
        audioToSpeak = "热茶先晾一会儿再喝免得烫嘴"
    )
)
