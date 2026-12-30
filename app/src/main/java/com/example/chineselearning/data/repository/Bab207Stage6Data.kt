package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab207Stage6Part1Exercises = listOf(
    Exercise(
        id = "u207_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水烧开以后会变成气体蒸发",
        targetPinyin = "Shuǐ shāokāi yǐhòu huì biànchéng qìtǐ zhēngfā",
        targetTranslation = "Air setelah mendidih akan berubah menjadi gas dan menguap.",
        dialogueSpeakerText = "这款便携音箱体积小巧方便携带",
        dialogueSpeakerPinyin = "Zhèkuǎn biànxié yīnxiāng tǐjī xiǎoqiǎo fāngbiàn xiédài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("会:huì", "变成:biànchéng", "以后:yǐhòu", "气体:qìtǐ", "烧开:shāokāi", "水:Shuǐ", "蒸发:zhēngfā"),
        correctAnswer = "水,烧开,以后,会,变成,气体,蒸发",
        audioToSpeak = "水烧开以后会变成气体蒸发"
    ),
    Exercise(
        id = "u207_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这款便携音箱体积小巧方便携带",
        targetPinyin = "Zhèkuǎn biànxié yīnxiāng tǐjī xiǎoqiǎo fāngbiàn xiédài",
        targetTranslation = "Speaker portabel ini volumenya kecil dan praktis dibawa.",
        dialogueSpeakerText = "水烧开以后会变成气体蒸发",
        dialogueSpeakerPinyin = "Shuǐ shāokāi yǐhòu huì biànchéng qìtǐ zhēngfā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("方便:fāngbiàn", "携带:xiédài", "便携:biànxié", "体积:tǐjī", "这款:Zhèkuǎn", "音箱:yīnxiāng", "小巧:xiǎoqiǎo"),
        correctAnswer = "这款,便携,音箱,体积,小巧,方便,携带",
        audioToSpeak = "这款便携音箱体积小巧方便携带"
    ),
    Exercise(
        id = "u207_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水烧开以后会变成气体蒸发",
        targetPinyin = "Shuǐ shāokāi yǐhòu huì biànchéng qìtǐ zhēngfā",
        targetTranslation = "Air setelah mendidih akan berubah menjadi gas dan menguap.",
        sentenceWithBlank = "____ 烧开 以后 会 变成 气体 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水:Shuǐ", "蒸发:zhēngfā", "会:huì", "变成:biànchéng"),
        correctAnswer = "水,蒸发",
        audioToSpeak = "水烧开以后会变成气体蒸发"
    ),
    Exercise(
        id = "u207_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这款便携音箱体积小巧方便携带",
        targetPinyin = "Zhèkuǎn biànxié yīnxiāng tǐjī xiǎoqiǎo fāngbiàn xiédài",
        targetTranslation = "Speaker portabel ini volumenya kecil dan praktis dibawa.",
        sentenceWithBlank = "____ 便携 音箱 体积 小巧 方便 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这款:Zhèkuǎn", "携带:xiédài", "方便:fāngbiàn", "便携:biànxié"),
        correctAnswer = "这款,携带",
        audioToSpeak = "这款便携音箱体积小巧方便携带"
    ),
    Exercise(
        id = "u207_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气体",
        targetPinyin = "qìtǐ",
        targetTranslation = "gas (zat)",
        correctAnswer = "gas (zat)",
        audioToSpeak = "气体",
        pictureOptions = listOf(
            PictureOption("u207_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u207_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u207_s6_p1_opt1_1", "gas (zat)", "", R.drawable.art_weather_sunny, true),
            PictureOption("u207_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u207_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体积",
        targetPinyin = "tǐjī",
        targetTranslation = "volume / isi ruang",
        correctAnswer = "volume / isi ruang",
        audioToSpeak = "体积",
        pictureOptions = listOf(
            PictureOption("u207_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u207_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u207_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u207_s6_p1_opt2_1", "volume / isi ruang", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u207_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "微小",
        targetPinyin = "wēixiǎo",
        targetTranslation = "sangat kecil / mikro",
        correctAnswer = "sangat kecil / mikro",
        audioToSpeak = "微小",
        pictureOptions = listOf(
            PictureOption("u207_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u207_s6_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u207_s6_p1_q3_pc1_opt2", "sangat kecil / mikro", "", R.drawable.art_food_noodles, true),
            PictureOption("u207_s6_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u207_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s6_p1_m3_1", "气体", "qìtǐ", "gas (zat)"),
            MatchPairItem("u207_s6_p1_m3_2", "体积", "tǐjī", "volume / isi ruang"),
            MatchPairItem("u207_s6_p1_m3_3", "微小", "wēixiǎo", "sangat kecil / mikro")
        )
    ),

    Exercise(
        id = "u207_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gas (zat)",
        sentenceWithBlank = "气体 (________)",
        targetHanzi = "气体",
        targetPinyin = "qìtǐ",
        correctAnswer = "qiti",
        keyboardKeys = listOf("q", "i", "t", "a", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "气体"
    ),

    Exercise(
        id = "u207_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "volume / isi ruang",
        sentenceWithBlank = "体积 (________)",
        targetHanzi = "体积",
        targetPinyin = "tǐjī",
        correctAnswer = "tiji",
        keyboardKeys = listOf("t", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "体积"
    ),

    Exercise(
        id = "u207_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水 烧开 以后 会 变成 气体 蒸发",
        targetPinyin = "Shuǐ shāokāi yǐhòu huì biànchéng qìtǐ zhēngfā",
        targetTranslation = "Air setelah mendidih akan berubah menjadi gas dan menguap.",
        correctAnswer = "Air setelah mendidih akan berubah menjadi gas dan menguap.",
        audioToSpeak = "水烧开以后会变成气体蒸发",
        options = listOf(
            "Air setelah mendidih akan berubah menjadi gas dan menguap.",
            "Saat makan anggur bijinya harus dikeluarkan.",
            "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah.",
            "Jangan meludah sembarangan, jagalah kebersihan umum."
        )
    ),

    Exercise(
        id = "u207_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这款 便携 音箱 体积 小巧 方便 携带",
        targetPinyin = "Zhèkuǎn biànxié yīnxiāng tǐjī xiǎoqiǎo fāngbiàn xiédài",
        targetTranslation = "Speaker portabel ini volumenya kecil dan praktis dibawa.",
        correctAnswer = "Speaker portabel ini volumenya kecil dan praktis dibawa.",
        illustrationRes = 0,
        audioToSpeak = "这款便携音箱体积小巧方便携带",
        options = listOf(
            "Speaker portabel ini volumenya kecil dan praktis dibawa.",
            "Air setelah mendidih akan berubah menjadi gas dan menguap.",
            "Dengan mikroskop bisa mengamati makhluk yang sangat kecil.",
            "Sekecil apa pun kemajuan tetap layak diapresiasi."
        )
    ),

    Exercise(
        id = "u207_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air setelah mendidih akan berubah menjadi gas dan menguap.",
        targetHanzi = "水 烧开 以后 会 变成 气体 蒸发",
        targetPinyin = "Shuǐ shāokāi yǐhòu huì biànchéng qìtǐ zhēngfā",
        wordChips = listOf("会:huì", "变成:biànchéng", "以后:yǐhòu", "气体:qìtǐ", "烧开:shāokāi", "水:Shuǐ", "蒸发:zhēngfā"),
        correctAnswer = "水,烧开,以后,会,变成,气体,蒸发",
        illustrationRes = 0,
        audioToSpeak = "水烧开以后会变成气体蒸发"
    ),

    Exercise(
        id = "u207_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Speaker portabel ini volumenya kecil dan praktis dibawa.",
        targetHanzi = "这款 便携 音箱 体积 小巧 方便 携带",
        targetPinyin = "Zhèkuǎn biànxié yīnxiāng tǐjī xiǎoqiǎo fāngbiàn xiédài",
        wordChips = listOf("方便:fāngbiàn", "携带:xiédài", "便携:biànxié", "体积:tǐjī", "这款:Zhèkuǎn", "音箱:yīnxiāng", "小巧:xiǎoqiǎo"),
        correctAnswer = "这款,便携,音箱,体积,小巧,方便,携带",
        audioToSpeak = "这款便携音箱体积小巧方便携带"
    )
)

val bab207Stage6Part2Exercises = listOf(
    Exercise(
        id = "u207_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体积",
        targetPinyin = "tǐjī",
        targetTranslation = "volume / isi ruang",
        correctAnswer = "volume / isi ruang",
        audioToSpeak = "体积",
        pictureOptions = listOf(
            PictureOption("u207_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u207_s6_p2_opt1_1", "volume / isi ruang", "", R.drawable.art_body_height, true),
            PictureOption("u207_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u207_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u207_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "微小",
        targetPinyin = "wēixiǎo",
        targetTranslation = "sangat kecil / mikro",
        correctAnswer = "sangat kecil / mikro",
        audioToSpeak = "微小",
        pictureOptions = listOf(
            PictureOption("u207_s6_p2_opt2_1", "sangat kecil / mikro", "", R.drawable.art_food_noodles, true),
            PictureOption("u207_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u207_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u207_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u207_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气体",
        targetPinyin = "qìtǐ",
        targetTranslation = "gas (zat)",
        correctAnswer = "gas (zat)",
        audioToSpeak = "气体",
        pictureOptions = listOf(
            PictureOption("u207_s6_p2_q3_pc1_opt3", "gas (zat)", "", R.drawable.art_weather_sunny, true),
            PictureOption("u207_s6_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u207_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u207_s6_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u207_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s6_p2_m3_1", "气体", "qìtǐ", "gas (zat)"),
            MatchPairItem("u207_s6_p2_m3_2", "体积", "tǐjī", "volume / isi ruang"),
            MatchPairItem("u207_s6_p2_m3_3", "微小", "wēixiǎo", "sangat kecil / mikro")
        )
    ),

    Exercise(
        id = "u207_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "volume / isi ruang",
        sentenceWithBlank = "体积 (________)",
        targetHanzi = "体积",
        targetPinyin = "tǐjī",
        correctAnswer = "tiji",
        keyboardKeys = listOf("t", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "体积"
    ),

    Exercise(
        id = "u207_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat kecil / mikro",
        sentenceWithBlank = "微小 (________)",
        targetHanzi = "微小",
        targetPinyin = "wēixiǎo",
        correctAnswer = "weixiao",
        keyboardKeys = listOf("w", "e", "i", "x", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "微小"
    ),

    Exercise(
        id = "u207_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用 显微镜 可以 观察 到 微小 的 生物",
        targetPinyin = "Yòng xiǎnwēijìng kěyǐ guānchá dào wēixiǎo de shēngwù",
        targetTranslation = "Dengan mikroskop bisa mengamati makhluk yang sangat kecil.",
        correctAnswer = "Dengan mikroskop bisa mengamati makhluk yang sangat kecil.",
        audioToSpeak = "用显微镜可以观察到微小的生物",
        options = listOf(
            "Dengan mikroskop bisa mengamati makhluk yang sangat kecil.",
            "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah.",
            "Jangan meludah sembarangan, jagalah kebersihan umum.",
            "Kegagalan kali ini pukulan yang tidak kecil baginya."
        )
    ),

    Exercise(
        id = "u207_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哪怕 是 微小 的 进步 也 值得 鼓励",
        targetPinyin = "Nǎpà shì wēixiǎo de jìnbù yě zhídé gǔlì",
        targetTranslation = "Sekecil apa pun kemajuan tetap layak diapresiasi.",
        correctAnswer = "Sekecil apa pun kemajuan tetap layak diapresiasi.",
        illustrationRes = 0,
        audioToSpeak = "哪怕是微小的进步也值得鼓励",
        options = listOf(
            "Sekecil apa pun kemajuan tetap layak diapresiasi.",
            "Speaker portabel ini volumenya kecil dan praktis dibawa.",
            "Dengan mikroskop bisa mengamati makhluk yang sangat kecil.",
            "Kucing betina ini baru melahirkan tiga anak kucing."
        )
    ),

    Exercise(
        id = "u207_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dengan mikroskop bisa mengamati makhluk yang sangat kecil.",
        targetHanzi = "用 显微镜 可以 观察 到 微小 的 生物",
        targetPinyin = "Yòng xiǎnwēijìng kěyǐ guānchá dào wēixiǎo de shēngwù",
        wordChips = listOf("生物:shēngwù", "显微镜:xiǎnwēijìng", "微小:wēixiǎo", "到:dào", "观察:guānchá", "的:de", "可以:kěyǐ", "用:Yòng"),
        correctAnswer = "用,显微镜,可以,观察,到,微小,的,生物",
        illustrationRes = 0,
        audioToSpeak = "用显微镜可以观察到微小的生物"
    ),

    Exercise(
        id = "u207_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekecil apa pun kemajuan tetap layak diapresiasi.",
        targetHanzi = "哪怕 是 微小 的 进步 也 值得 鼓励",
        targetPinyin = "Nǎpà shì wēixiǎo de jìnbù yě zhídé gǔlì",
        wordChips = listOf("也:yě", "进步:jìnbù", "是:shì", "哪怕:Nǎpà", "鼓励:gǔlì", "微小:wēixiǎo", "的:de", "值得:zhídé"),
        correctAnswer = "哪怕,是,微小,的,进步,也,值得,鼓励",
        audioToSpeak = "哪怕是微小的进步也值得鼓励"
    )
)
