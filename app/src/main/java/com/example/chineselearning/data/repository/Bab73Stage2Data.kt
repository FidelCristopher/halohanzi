package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab73Stage2Part1Exercises = listOf(
    Exercise(
        id = "u73_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个广告很有趣。",
        targetPinyin = "Zhège guǎnggào hěn yǒuqù.",
        targetTranslation = "Iklan ini sangat menarik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("广告:guǎnggào", "这个:Zhège", "有趣。:yǒuqù.", "很:hěn"),
        correctAnswer = "这个,广告,很,有趣。",
        audioToSpeak = "这个广告很有趣。"
    ),
    Exercise(
        id = "u73_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "市场竞争很激烈。",
        targetPinyin = "Shìchǎng jìngzhēng hěn jīliè.",
        targetTranslation = "Persaingan pasar sangat ketat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("竞争:jìngzhēng", "市场:Shìchǎng", "很:hěn", "激烈。:jīliè."),
        correctAnswer = "市场,竞争,很,激烈。",
        audioToSpeak = "市场竞争很激烈。"
    ),
    Exercise(
        id = "u73_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个广告很有趣。",
        targetPinyin = "Zhège guǎnggào hěn yǒuqù.",
        targetTranslation = "Iklan ini sangat menarik.",
        sentenceWithBlank = "____ 广告 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "有趣。:yǒuqù.", "广告:guǎnggào", "很:hěn"),
        correctAnswer = "这个,有趣。",
        audioToSpeak = "这个广告很有趣。"
    ),
    Exercise(
        id = "u73_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "市场竞争很激烈。",
        targetPinyin = "Shìchǎng jìngzhēng hěn jīliè.",
        targetTranslation = "Persaingan pasar sangat ketat.",
        sentenceWithBlank = "____ 竞争 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("市场:Shìchǎng", "激烈。:jīliè.", "竞争:jìngzhēng", "很:hěn"),
        correctAnswer = "市场,激烈。",
        audioToSpeak = "市场竞争很激烈。"
    ),
    Exercise(
        id = "u73_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广告",
        targetPinyin = "guǎnggào",
        targetTranslation = "Iklan",
        correctAnswer = "Iklan",
        audioToSpeak = "广告",
        pictureOptions = listOf(
            PictureOption("u73_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u73_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u73_s2_p1_opt1_1", "Iklan", "", R.drawable.art_cal_today, true),
            PictureOption("u73_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u73_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸引",
        targetPinyin = "xīyǐn",
        targetTranslation = "Menarik minat",
        correctAnswer = "Menarik minat",
        audioToSpeak = "吸引",
        pictureOptions = listOf(
            PictureOption("u73_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u73_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u73_s2_p1_opt2_1", "Menarik minat", "", R.drawable.art_trans_go, true),
            PictureOption("u73_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u73_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竞争",
        targetPinyin = "jìngzhēng",
        targetTranslation = "Bersaing / kompetisi",
        correctAnswer = "Bersaing / kompetisi",
        audioToSpeak = "竞争",
        pictureOptions = listOf(
            PictureOption("u73_s2_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u73_s2_p1_q3_pc1_opt4", "Bersaing / kompetisi", "", R.drawable.art_sport_soccer, true),
            PictureOption("u73_s2_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u73_s2_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u73_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s2_p1_m3_1", "广告", "guǎnggào", "Iklan"),
            MatchPairItem("u73_s2_p1_m3_2", "吸引", "xīyǐn", "Menarik minat"),
            MatchPairItem("u73_s2_p1_m3_3", "竞争", "jìngzhēng", "Bersaing / kompetisi")
        )
    ),

    Exercise(
        id = "u73_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Iklan",
        sentenceWithBlank = "广告 (________)",
        targetHanzi = "广告",
        targetPinyin = "guǎnggào",
        correctAnswer = "guanggao",
        keyboardKeys = listOf("g", "u", "a", "n", "o", "e", "i", "h", "s", "t", "l", "m"),
        audioToSpeak = "广告"
    ),

    Exercise(
        id = "u73_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menarik minat",
        sentenceWithBlank = "吸引 (________)",
        targetHanzi = "吸引",
        targetPinyin = "xīyǐn",
        correctAnswer = "xiyin",
        keyboardKeys = listOf("x", "i", "y", "n", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "吸引"
    ),

    Exercise(
        id = "u73_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 广告 很 有趣。",
        targetPinyin = "Zhège guǎnggào hěn yǒuqù.",
        targetTranslation = "Iklan ini sangat menarik.",
        correctAnswer = "Iklan ini sangat menarik.",
        audioToSpeak = "这个广告很有趣。",
        options = listOf(
            "Iklan ini sangat menarik.",
            "Produk baru menarik banyak pelanggan.",
            "Perusahaan memasang iklan di televisi.",
            "Hotel menyediakan sarapan gratis."
        )
    ),

    Exercise(
        id = "u73_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "市场 竞争 很 激烈。",
        targetPinyin = "Shìchǎng jìngzhēng hěn jīliè.",
        targetTranslation = "Persaingan pasar sangat ketat.",
        correctAnswer = "Persaingan pasar sangat ketat.",
        illustrationRes = 0,
        audioToSpeak = "市场竞争很激烈。",
        options = listOf(
            "Persaingan pasar sangat ketat.",
            "Makanan di sini sangat beragam.",
            "Dia berusaha keras memperoleh pengakuan semua orang.",
            "Perusahaan menyediakan banyak kesempatan bagi karyawan."
        )
    ),

    Exercise(
        id = "u73_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Iklan ini sangat menarik.",
        targetHanzi = "这个 广告 很 有趣。",
        targetPinyin = "Zhège guǎnggào hěn yǒuqù.",
        wordChips = listOf("广告:guǎnggào", "这个:Zhège", "有趣。:yǒuqù.", "很:hěn"),
        correctAnswer = "这个,广告,很,有趣。",
        illustrationRes = 0,
        audioToSpeak = "这个广告很有趣。"
    ),

    Exercise(
        id = "u73_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persaingan pasar sangat ketat.",
        targetHanzi = "市场 竞争 很 激烈。",
        targetPinyin = "Shìchǎng jìngzhēng hěn jīliè.",
        wordChips = listOf("竞争:jìngzhēng", "市场:Shìchǎng", "很:hěn", "激烈。:jīliè."),
        correctAnswer = "市场,竞争,很,激烈。",
        audioToSpeak = "市场竞争很激烈。"
    )
)

val bab73Stage2Part2Exercises = listOf(
    Exercise(
        id = "u73_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸引",
        targetPinyin = "xīyǐn",
        targetTranslation = "Menarik minat",
        correctAnswer = "Menarik minat",
        audioToSpeak = "吸引",
        pictureOptions = listOf(
            PictureOption("u73_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u73_s2_p2_opt1_1", "Menarik minat", "", R.drawable.art_trans_go, true),
            PictureOption("u73_s2_p2_opt1_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u73_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u73_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竞争",
        targetPinyin = "jìngzhēng",
        targetTranslation = "Bersaing / kompetisi",
        correctAnswer = "Bersaing / kompetisi",
        audioToSpeak = "竞争",
        pictureOptions = listOf(
            PictureOption("u73_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u73_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u73_s2_p2_opt2_1", "Bersaing / kompetisi", "", R.drawable.art_sport_soccer, true),
            PictureOption("u73_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u73_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广告",
        targetPinyin = "guǎnggào",
        targetTranslation = "Iklan",
        correctAnswer = "Iklan",
        audioToSpeak = "广告",
        pictureOptions = listOf(
            PictureOption("u73_s2_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u73_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u73_s2_p2_q3_pc1_opt2", "Iklan", "", R.drawable.art_cal_today, true),
            PictureOption("u73_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u73_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s2_p2_m3_1", "广告", "guǎnggào", "Iklan"),
            MatchPairItem("u73_s2_p2_m3_2", "吸引", "xīyǐn", "Menarik minat"),
            MatchPairItem("u73_s2_p2_m3_3", "竞争", "jìngzhēng", "Bersaing / kompetisi")
        )
    ),

    Exercise(
        id = "u73_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menarik minat",
        sentenceWithBlank = "吸引 (________)",
        targetHanzi = "吸引",
        targetPinyin = "xīyǐn",
        correctAnswer = "xiyin",
        keyboardKeys = listOf("x", "i", "y", "n", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "吸引"
    ),

    Exercise(
        id = "u73_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersaing / kompetisi",
        sentenceWithBlank = "竞争 (________)",
        targetHanzi = "竞争",
        targetPinyin = "jìngzhēng",
        correctAnswer = "jingzheng",
        keyboardKeys = listOf("j", "i", "n", "g", "z", "h", "e", "a", "o", "u", "s", "t"),
        audioToSpeak = "竞争"
    ),

    Exercise(
        id = "u73_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 产品 吸引 了 很多 顾客。",
        targetPinyin = "Xīn chǎnpǐn xīyǐn le hěnduō gùkè.",
        targetTranslation = "Produk baru menarik banyak pelanggan.",
        correctAnswer = "Produk baru menarik banyak pelanggan.",
        audioToSpeak = "新产品吸引了很多顾客。",
        options = listOf(
            "Produk baru menarik banyak pelanggan.",
            "Perusahaan memasang iklan di televisi.",
            "Hotel menyediakan sarapan gratis.",
            "Makanan di sini sangat beragam."
        )
    ),

    Exercise(
        id = "u73_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 在 电视 上 做了 广告。",
        targetPinyin = "Gōngsī zài diànshì shàng zuòle guǎnggào.",
        targetTranslation = "Perusahaan memasang iklan di televisi.",
        correctAnswer = "Perusahaan memasang iklan di televisi.",
        illustrationRes = 0,
        audioToSpeak = "公司在电视上做了广告。",
        options = listOf(
            "Perusahaan memasang iklan di televisi.",
            "Dia berusaha keras memperoleh pengakuan semua orang.",
            "Perusahaan menyediakan banyak kesempatan bagi karyawan.",
            "Jangan pernah menyerah!"
        )
    ),

    Exercise(
        id = "u73_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk baru menarik banyak pelanggan.",
        targetHanzi = "新 产品 吸引 了 很多 顾客。",
        targetPinyin = "Xīn chǎnpǐn xīyǐn le hěnduō gùkè.",
        wordChips = listOf("顾客。:gùkè.", "很多:hěnduō", "产品:chǎnpǐn", "新:Xīn", "了:le", "吸引:xīyǐn"),
        correctAnswer = "新,产品,吸引,了,很多,顾客。",
        illustrationRes = 0,
        audioToSpeak = "新产品吸引了很多顾客。"
    ),

    Exercise(
        id = "u73_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan memasang iklan di televisi.",
        targetHanzi = "公司 在 电视 上 做了 广告。",
        targetPinyin = "Gōngsī zài diànshì shàng zuòle guǎnggào.",
        wordChips = listOf("在:zài", "公司:Gōngsī", "上:shàng", "做了:zuòle", "广告。:guǎnggào.", "电视:diànshì"),
        correctAnswer = "公司,在,电视,上,做了,广告。",
        audioToSpeak = "公司在电视上做了广告。"
    )
)
