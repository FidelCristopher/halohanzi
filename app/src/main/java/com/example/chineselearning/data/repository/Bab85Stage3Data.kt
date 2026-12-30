package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage3Part1Exercises = listOf(
    Exercise(
        id = "u85_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "北京是中国的首都。",
        targetPinyin = "Běijīng shì Zhōngguó de shǒudū.",
        targetTranslation = "Beijing adalah ibu kota Tiongkok.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("首都。:shǒudū.", "是:shì", "中国:Zhōngguó", "北京:Běijīng", "的:de"),
        correctAnswer = "北京,是,中国,的,首都。",
        audioToSpeak = "北京是中国的首都。"
    ),
    Exercise(
        id = "u85_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你是哪个省的？",
        targetPinyin = "Nǐ shì nǎge shěng de?",
        targetTranslation = "Kamu berasal dari provinsi mana?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的？:de?", "哪个:nǎge", "省:shěng", "是:shì", "你:Nǐ"),
        correctAnswer = "你,是,哪个,省,的？",
        audioToSpeak = "你是哪个省的？"
    ),
    Exercise(
        id = "u85_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "北京是中国的首都。",
        targetPinyin = "Běijīng shì Zhōngguó de shǒudū.",
        targetTranslation = "Beijing adalah ibu kota Tiongkok.",
        sentenceWithBlank = "____ 是 中国 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("北京:Běijīng", "首都。:shǒudū.", "是:shì", "中国:Zhōngguó"),
        correctAnswer = "北京,首都。",
        audioToSpeak = "北京是中国的首都。"
    ),
    Exercise(
        id = "u85_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你是哪个省的？",
        targetPinyin = "Nǐ shì nǎge shěng de?",
        targetTranslation = "Kamu berasal dari provinsi mana?",
        sentenceWithBlank = "____ 是 哪个 省 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "的？:de?", "哪个:nǎge", "省:shěng"),
        correctAnswer = "你,的？",
        audioToSpeak = "你是哪个省的？"
    ),
    Exercise(
        id = "u85_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首都",
        targetPinyin = "shǒudū",
        targetTranslation = "Ibu kota",
        correctAnswer = "Ibu kota",
        audioToSpeak = "首都",
        pictureOptions = listOf(
            PictureOption("u85_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u85_s3_p1_opt1_1", "Ibu kota", "", R.drawable.art_pos_front, true),
            PictureOption("u85_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u85_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u85_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省",
        targetPinyin = "shěng",
        targetTranslation = "Provinsi",
        correctAnswer = "Provinsi",
        audioToSpeak = "省",
        pictureOptions = listOf(
            PictureOption("u85_s3_p1_opt2_1", "Provinsi", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u85_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u85_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u85_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区",
        targetPinyin = "qū",
        targetTranslation = "Distrik / wilayah",
        correctAnswer = "Distrik / wilayah",
        audioToSpeak = "区",
        pictureOptions = listOf(
            PictureOption("u85_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u85_s3_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u85_s3_p1_q3_pc1_opt3", "Distrik / wilayah", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s3_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u85_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s3_p1_m3_1", "首都", "shǒudū", "Ibu kota"),
            MatchPairItem("u85_s3_p1_m3_2", "省", "shěng", "Provinsi"),
            MatchPairItem("u85_s3_p1_m3_3", "区", "qū", "Distrik / wilayah")
        )
    ),

    Exercise(
        id = "u85_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ibu kota",
        sentenceWithBlank = "首都 (________)",
        targetHanzi = "首都",
        targetPinyin = "shǒudū",
        correctAnswer = "shoudu",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "首都"
    ),

    Exercise(
        id = "u85_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Provinsi",
        sentenceWithBlank = "省 (________)",
        targetHanzi = "省",
        targetPinyin = "shěng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "省"
    ),

    Exercise(
        id = "u85_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北京 是 中国 的 首都。",
        targetPinyin = "Běijīng shì Zhōngguó de shǒudū.",
        targetTranslation = "Beijing adalah ibu kota Tiongkok.",
        correctAnswer = "Beijing adalah ibu kota Tiongkok.",
        audioToSpeak = "北京是中国的首都。",
        options = listOf(
            "Beijing adalah ibu kota Tiongkok.",
            "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
            "Kamu berasal dari provinsi mana?",
            "Saya tinggal di distrik timur kota ini."
        )
    ),

    Exercise(
        id = "u85_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 是 哪个 省 的？",
        targetPinyin = "Nǐ shì nǎge shěng de?",
        targetTranslation = "Kamu berasal dari provinsi mana?",
        correctAnswer = "Kamu berasal dari provinsi mana?",
        illustrationRes = 0,
        audioToSpeak = "你是哪个省的？",
        options = listOf(
            "Kamu berasal dari provinsi mana?",
            "Samudra sangat luas.",
            "Di dalam hutan ada banyak pohon.",
            "Air sungai besar ini sangat jernih."
        )
    ),

    Exercise(
        id = "u85_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beijing adalah ibu kota Tiongkok.",
        targetHanzi = "北京 是 中国 的 首都。",
        targetPinyin = "Běijīng shì Zhōngguó de shǒudū.",
        wordChips = listOf("首都。:shǒudū.", "是:shì", "中国:Zhōngguó", "北京:Běijīng", "的:de"),
        correctAnswer = "北京,是,中国,的,首都。",
        illustrationRes = 0,
        audioToSpeak = "北京是中国的首都。"
    ),

    Exercise(
        id = "u85_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu berasal dari provinsi mana?",
        targetHanzi = "你 是 哪个 省 的？",
        targetPinyin = "Nǐ shì nǎge shěng de?",
        wordChips = listOf("的？:de?", "哪个:nǎge", "省:shěng", "是:shì", "你:Nǐ"),
        correctAnswer = "你,是,哪个,省,的？",
        audioToSpeak = "你是哪个省的？"
    )
)

val bab85Stage3Part2Exercises = listOf(
    Exercise(
        id = "u85_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省",
        targetPinyin = "shěng",
        targetTranslation = "Provinsi",
        correctAnswer = "Provinsi",
        audioToSpeak = "省",
        pictureOptions = listOf(
            PictureOption("u85_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u85_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u85_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u85_s3_p2_opt1_1", "Provinsi", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u85_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区",
        targetPinyin = "qū",
        targetTranslation = "Distrik / wilayah",
        correctAnswer = "Distrik / wilayah",
        audioToSpeak = "区",
        pictureOptions = listOf(
            PictureOption("u85_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u85_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u85_s3_p2_opt2_1", "Distrik / wilayah", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u85_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首都",
        targetPinyin = "shǒudū",
        targetTranslation = "Ibu kota",
        correctAnswer = "Ibu kota",
        audioToSpeak = "首都",
        pictureOptions = listOf(
            PictureOption("u85_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u85_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u85_s3_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u85_s3_p2_q3_pc1_opt2", "Ibu kota", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u85_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s3_p2_m3_1", "首都", "shǒudū", "Ibu kota"),
            MatchPairItem("u85_s3_p2_m3_2", "省", "shěng", "Provinsi"),
            MatchPairItem("u85_s3_p2_m3_3", "区", "qū", "Distrik / wilayah")
        )
    ),

    Exercise(
        id = "u85_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Provinsi",
        sentenceWithBlank = "省 (________)",
        targetHanzi = "省",
        targetPinyin = "shěng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "省"
    ),

    Exercise(
        id = "u85_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Distrik / wilayah",
        sentenceWithBlank = "区 (________)",
        targetHanzi = "区",
        targetPinyin = "qū",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "区"
    ),

    Exercise(
        id = "u85_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 住在 这个 城市 的 东区。",
        targetPinyin = "Wǒ zhùzài zhège chéngshì de dōngqū.",
        targetTranslation = "Saya tinggal di distrik timur kota ini.",
        correctAnswer = "Saya tinggal di distrik timur kota ini.",
        audioToSpeak = "我住在这个城市的东区。",
        options = listOf(
            "Saya tinggal di distrik timur kota ini.",
            "Beijing adalah ibu kota Tiongkok.",
            "Kamu berasal dari provinsi mana?",
            "Pemandangan provinsi ini sangat mempesona."
        )
    ),

    Exercise(
        id = "u85_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 省 的 风景 非常 迷人。",
        targetPinyin = "Zhège shěng de fēngjǐng fēicháng mírén.",
        targetTranslation = "Pemandangan provinsi ini sangat mempesona.",
        correctAnswer = "Pemandangan provinsi ini sangat mempesona.",
        illustrationRes = 0,
        audioToSpeak = "这个省的风景非常迷人。",
        options = listOf(
            "Pemandangan provinsi ini sangat mempesona.",
            "Di dalam hutan ada banyak pohon.",
            "Air sungai besar ini sangat jernih.",
            "Kita harus melindungi lautan dan hutan."
        )
    ),

    Exercise(
        id = "u85_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tinggal di distrik timur kota ini.",
        targetHanzi = "我 住在 这个 城市 的 东区。",
        targetPinyin = "Wǒ zhùzài zhège chéngshì de dōngqū.",
        wordChips = listOf("的:de", "我:Wǒ", "住在:zhùzài", "东区。:dōngqū.", "这个:zhège", "城市:chéngshì"),
        correctAnswer = "我,住在,这个,城市,的,东区。",
        illustrationRes = 0,
        audioToSpeak = "我住在这个城市的东区。"
    ),

    Exercise(
        id = "u85_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan provinsi ini sangat mempesona.",
        targetHanzi = "这个 省 的 风景 非常 迷人。",
        targetPinyin = "Zhège shěng de fēngjǐng fēicháng mírén.",
        wordChips = listOf("非常:fēicháng", "风景:fēngjǐng", "这个:Zhège", "的:de", "省:shěng", "迷人。:mírén."),
        correctAnswer = "这个,省,的,风景,非常,迷人。",
        audioToSpeak = "这个省的风景非常迷人。"
    )
)
