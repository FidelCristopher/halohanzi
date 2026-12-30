package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab119Stage6Part1Exercises = listOf(
    Exercise(
        id = "u119_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里餐饮很方便。",
        targetPinyin = "Zhèlǐ cānyǐn hěn fāngbiàn.",
        targetTranslation = "Kuliner di sini sangat praktis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:Zhèlǐ", "餐饮:cānyǐn", "很:hěn", "方便。:fāngbiàn."),
        correctAnswer = "这里,餐饮,很,方便。",
        audioToSpeak = "这里餐饮很方便。"
    ),
    Exercise(
        id = "u119_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种水果可以食用。",
        targetPinyin = "Zhèzhǒng shuǐguǒ kěyǐ shíyòng.",
        targetTranslation = "Buah jenis ini dapat dimakan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这种:Zhèzhǒng", "可以:kěyǐ", "食用。:shíyòng.", "水果:shuǐguǒ"),
        correctAnswer = "这种,水果,可以,食用。",
        audioToSpeak = "这种水果可以食用。"
    ),
    Exercise(
        id = "u119_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里餐饮很方便。",
        targetPinyin = "Zhèlǐ cānyǐn hěn fāngbiàn.",
        targetTranslation = "Kuliner di sini sangat praktis.",
        sentenceWithBlank = "____ 餐饮 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "方便。:fāngbiàn.", "餐饮:cānyǐn", "很:hěn"),
        correctAnswer = "这里,方便。",
        audioToSpeak = "这里餐饮很方便。"
    ),
    Exercise(
        id = "u119_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种水果可以食用。",
        targetPinyin = "Zhèzhǒng shuǐguǒ kěyǐ shíyòng.",
        targetTranslation = "Buah jenis ini dapat dimakan.",
        sentenceWithBlank = "____ 水果 可以 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这种:Zhèzhǒng", "食用。:shíyòng.", "可以:kěyǐ", "水果:shuǐguǒ"),
        correctAnswer = "这种,食用。",
        audioToSpeak = "这种水果可以食用。"
    ),
    Exercise(
        id = "u119_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "餐饮",
        targetPinyin = "cānyǐn",
        targetTranslation = "Kuliner / katering",
        correctAnswer = "Kuliner / katering",
        audioToSpeak = "餐饮",
        pictureOptions = listOf(
            PictureOption("u119_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u119_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u119_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u119_s6_p1_opt1_1", "Kuliner / katering", "", R.drawable.art_food_restaurant, true)
        )
    ),

    Exercise(
        id = "u119_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食用",
        targetPinyin = "shíyòng",
        targetTranslation = "Mengkonsumsi / dapat dimakan",
        correctAnswer = "Mengkonsumsi / dapat dimakan",
        audioToSpeak = "食用",
        pictureOptions = listOf(
            PictureOption("u119_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u119_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u119_s6_p1_opt2_1", "Mengkonsumsi / dapat dimakan", "", R.drawable.art_action_eat, true),
            PictureOption("u119_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u119_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s6_p1_m3_1", "餐饮", "cānyǐn", "Kuliner / katering"),
            MatchPairItem("u119_s6_p1_m3_2", "食用", "shíyòng", "Mengkonsumsi / dapat dimakan")
        )
    ),

    Exercise(
        id = "u119_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kuliner / katering",
        sentenceWithBlank = "餐饮 (________)",
        targetHanzi = "餐饮",
        targetPinyin = "cānyǐn",
        correctAnswer = "canyin",
        keyboardKeys = listOf("c", "a", "n", "y", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "餐饮"
    ),

    Exercise(
        id = "u119_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengkonsumsi / dapat dimakan",
        sentenceWithBlank = "食用 (________)",
        targetHanzi = "食用",
        targetPinyin = "shíyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "t", "l"),
        audioToSpeak = "食用"
    ),

    Exercise(
        id = "u119_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 餐饮 很 方便。",
        targetPinyin = "Zhèlǐ cānyǐn hěn fāngbiàn.",
        targetTranslation = "Kuliner di sini sangat praktis.",
        correctAnswer = "Kuliner di sini sangat praktis.",
        audioToSpeak = "这里餐饮很方便。",
        options = listOf(
            "Kuliner di sini sangat praktis.",
            "Selera setiap orang berbeda.",
            "Pola makan yang sehat sangat penting bagi tubuh.",
            "Cita rasa restoran ini sangat cocok dengan saya."
        )
    ),

    Exercise(
        id = "u119_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这种 水果 可以 食用。",
        targetPinyin = "Zhèzhǒng shuǐguǒ kěyǐ shíyòng.",
        targetTranslation = "Buah jenis ini dapat dimakan.",
        correctAnswer = "Buah jenis ini dapat dimakan.",
        illustrationRes = 0,
        audioToSpeak = "这种水果可以食用。",
        options = listOf(
            "Buah jenis ini dapat dimakan.",
            "Kuliner di sini sangat praktis.",
            "Dia bekerja di sebuah perusahaan katering.",
            "Tolong beli minyak goreng yang aman dikonsumsi."
        )
    ),

    Exercise(
        id = "u119_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kuliner di sini sangat praktis.",
        targetHanzi = "这里 餐饮 很 方便。",
        targetPinyin = "Zhèlǐ cānyǐn hěn fāngbiàn.",
        wordChips = listOf("这里:Zhèlǐ", "餐饮:cānyǐn", "很:hěn", "方便。:fāngbiàn."),
        correctAnswer = "这里,餐饮,很,方便。",
        illustrationRes = 0,
        audioToSpeak = "这里餐饮很方便。"
    ),

    Exercise(
        id = "u119_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buah jenis ini dapat dimakan.",
        targetHanzi = "这种 水果 可以 食用。",
        targetPinyin = "Zhèzhǒng shuǐguǒ kěyǐ shíyòng.",
        wordChips = listOf("这种:Zhèzhǒng", "可以:kěyǐ", "食用。:shíyòng.", "水果:shuǐguǒ"),
        correctAnswer = "这种,水果,可以,食用。",
        audioToSpeak = "这种水果可以食用。"
    )
)

val bab119Stage6Part2Exercises = listOf(
    Exercise(
        id = "u119_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食用",
        targetPinyin = "shíyòng",
        targetTranslation = "Mengkonsumsi / dapat dimakan",
        correctAnswer = "Mengkonsumsi / dapat dimakan",
        audioToSpeak = "食用",
        pictureOptions = listOf(
            PictureOption("u119_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u119_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u119_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u119_s6_p2_opt1_1", "Mengkonsumsi / dapat dimakan", "", R.drawable.art_action_eat, true)
        )
    ),

    Exercise(
        id = "u119_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "餐饮",
        targetPinyin = "cānyǐn",
        targetTranslation = "Kuliner / katering",
        correctAnswer = "Kuliner / katering",
        audioToSpeak = "餐饮",
        pictureOptions = listOf(
            PictureOption("u119_s6_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u119_s6_p2_q2_pc1_opt3", "Kuliner / katering", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s6_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u119_s6_p2_q2_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u119_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s6_p2_m2_1", "餐饮", "cānyǐn", "Kuliner / katering"),
            MatchPairItem("u119_s6_p2_m2_2", "食用", "shíyòng", "Mengkonsumsi / dapat dimakan")
        )
    ),

    Exercise(
        id = "u119_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengkonsumsi / dapat dimakan",
        sentenceWithBlank = "食用 (________)",
        targetHanzi = "食用",
        targetPinyin = "shíyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "t", "l"),
        audioToSpeak = "食用"
    ),

    Exercise(
        id = "u119_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 一家 餐饮 公司 工作。",
        targetPinyin = "Tā zài yìjiā cānyǐn gōngsī gōngzuò.",
        targetTranslation = "Dia bekerja di sebuah perusahaan katering.",
        correctAnswer = "Dia bekerja di sebuah perusahaan katering.",
        audioToSpeak = "他在一家餐饮公司工作。",
        options = listOf(
            "Dia bekerja di sebuah perusahaan katering.",
            "Pola makan yang sehat sangat penting bagi tubuh.",
            "Cita rasa restoran ini sangat cocok dengan saya.",
            "Adik perempuan sangat suka makan makanan manis."
        )
    ),

    Exercise(
        id = "u119_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 买 安全 的 食用 油。",
        targetPinyin = "Qǐng mǎi ānquán de shíyòng yóu.",
        targetTranslation = "Tolong beli minyak goreng yang aman dikonsumsi.",
        correctAnswer = "Tolong beli minyak goreng yang aman dikonsumsi.",
        illustrationRes = 0,
        audioToSpeak = "请买安全的食用油。",
        options = listOf(
            "Tolong beli minyak goreng yang aman dikonsumsi.",
            "Buah jenis ini dapat dimakan.",
            "Dia bekerja di sebuah perusahaan katering.",
            "Sekuntum mawar ini sangat merah."
        )
    ),

    Exercise(
        id = "u119_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bekerja di sebuah perusahaan katering.",
        targetHanzi = "他 在 一家 餐饮 公司 工作。",
        targetPinyin = "Tā zài yìjiā cānyǐn gōngsī gōngzuò.",
        wordChips = listOf("他:Tā", "公司:gōngsī", "一家:yìjiā", "餐饮:cānyǐn", "工作。:gōngzuò.", "在:zài"),
        correctAnswer = "他,在,一家,餐饮,公司,工作。",
        illustrationRes = 0,
        audioToSpeak = "他在一家餐饮公司工作。"
    ),

    Exercise(
        id = "u119_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong beli minyak goreng yang aman dikonsumsi.",
        targetHanzi = "请 买 安全 的 食用 油。",
        targetPinyin = "Qǐng mǎi ānquán de shíyòng yóu.",
        wordChips = listOf("安全:ānquán", "的:de", "食用:shíyòng", "请:Qǐng", "油。:yóu.", "买:mǎi"),
        correctAnswer = "请,买,安全,的,食用,油。",
        audioToSpeak = "请买安全的食用油。"
    )
)
