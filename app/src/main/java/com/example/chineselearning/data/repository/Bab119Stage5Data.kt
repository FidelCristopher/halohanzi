package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab119Stage5Part1Exercises = listOf(
    Exercise(
        id = "u119_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹很喜欢吃甜品。",
        targetPinyin = "Mèimei hěn xǐhuan chī tiánpǐn.",
        targetTranslation = "Adik perempuan sangat suka makan makanan manis.",
        dialogueSpeakerText = "桌子上有一些点心。",
        dialogueSpeakerPinyin = "Zhuōzishàng yǒu yìxiē diǎnxin.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "妹妹:Mèimei", "吃:chī", "喜欢:xǐhuan", "甜品。:tiánpǐn."),
        correctAnswer = "妹妹,很,喜欢,吃,甜品。",
        audioToSpeak = "妹妹很喜欢吃甜品。"
    ),
    Exercise(
        id = "u119_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子上有一些点心。",
        targetPinyin = "Zhuōzishàng yǒu yìxiē diǎnxin.",
        targetTranslation = "Di atas meja ada beberapa camilan.",
        dialogueSpeakerText = "妹妹很喜欢吃甜品。",
        dialogueSpeakerPinyin = "Mèimei hěn xǐhuan chī tiánpǐn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "点心。:diǎnxin.", "桌子上:Zhuōzishàng", "一些:yìxiē"),
        correctAnswer = "桌子上,有,一些,点心。",
        audioToSpeak = "桌子上有一些点心。"
    ),
    Exercise(
        id = "u119_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹很喜欢吃甜品。",
        targetPinyin = "Mèimei hěn xǐhuan chī tiánpǐn.",
        targetTranslation = "Adik perempuan sangat suka makan makanan manis.",
        sentenceWithBlank = "____ 很 喜欢 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "甜品。:tiánpǐn.", "很:hěn", "吃:chī"),
        correctAnswer = "妹妹,甜品。",
        audioToSpeak = "妹妹很喜欢吃甜品。"
    ),
    Exercise(
        id = "u119_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子上有一些点心。",
        targetPinyin = "Zhuōzishàng yǒu yìxiē diǎnxin.",
        targetTranslation = "Di atas meja ada beberapa camilan.",
        sentenceWithBlank = "____ 有 一些 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子上:Zhuōzishàng", "点心。:diǎnxin.", "有:yǒu", "一些:yìxiē"),
        correctAnswer = "桌子上,点心。",
        audioToSpeak = "桌子上有一些点心。"
    ),
    Exercise(
        id = "u119_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点心",
        targetPinyin = "diǎnxin",
        targetTranslation = "Camilan / kue ringan",
        correctAnswer = "Camilan / kue ringan",
        audioToSpeak = "点心",
        pictureOptions = listOf(
            PictureOption("u119_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u119_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u119_s5_p1_opt1_1", "Camilan / kue ringan", "", R.drawable.art_food_bread, true),
            PictureOption("u119_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u119_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甜品",
        targetPinyin = "tiánpǐn",
        targetTranslation = "Hidangan penutup",
        correctAnswer = "Hidangan penutup",
        audioToSpeak = "甜品",
        pictureOptions = listOf(
            PictureOption("u119_s5_p1_opt2_1", "Hidangan penutup", "", R.drawable.art_food_cake, true),
            PictureOption("u119_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u119_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u119_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u119_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西餐",
        targetPinyin = "xīcān",
        targetTranslation = "Makanan Barat",
        correctAnswer = "Makanan Barat",
        audioToSpeak = "西餐",
        pictureOptions = listOf(
            PictureOption("u119_s5_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u119_s5_p1_q3_pc1_opt1", "Makanan Barat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u119_s5_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u119_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s5_p1_m3_1", "点心", "diǎnxin", "Camilan / kue ringan"),
            MatchPairItem("u119_s5_p1_m3_2", "甜品", "tiánpǐn", "Hidangan penutup"),
            MatchPairItem("u119_s5_p1_m3_3", "西餐", "xīcān", "Makanan Barat")
        )
    ),

    Exercise(
        id = "u119_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Camilan / kue ringan",
        sentenceWithBlank = "点心 (________)",
        targetHanzi = "点心",
        targetPinyin = "diǎnxin",
        correctAnswer = "dianxin",
        keyboardKeys = listOf("d", "i", "a", "n", "x", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "点心"
    ),

    Exercise(
        id = "u119_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hidangan penutup",
        sentenceWithBlank = "甜品 (________)",
        targetHanzi = "甜品",
        targetPinyin = "tiánpǐn",
        correctAnswer = "tianpin",
        keyboardKeys = listOf("t", "i", "a", "n", "p", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "甜品"
    ),

    Exercise(
        id = "u119_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 很 喜欢 吃 甜品。",
        targetPinyin = "Mèimei hěn xǐhuan chī tiánpǐn.",
        targetTranslation = "Adik perempuan sangat suka makan makanan manis.",
        correctAnswer = "Adik perempuan sangat suka makan makanan manis.",
        audioToSpeak = "妹妹很喜欢吃甜品。",
        options = listOf(
            "Adik perempuan sangat suka makan makanan manis.",
            "Orang utara suka makan mi sebagai makanan pokok.",
            "Masakan ini sangat lezat.",
            "Selera setiap orang berbeda."
        )
    ),

    Exercise(
        id = "u119_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌子上 有 一些 点心。",
        targetPinyin = "Zhuōzishàng yǒu yìxiē diǎnxin.",
        targetTranslation = "Di atas meja ada beberapa camilan.",
        correctAnswer = "Di atas meja ada beberapa camilan.",
        illustrationRes = 0,
        audioToSpeak = "桌子上有一些点心。",
        options = listOf(
            "Di atas meja ada beberapa camilan.",
            "Akhir pekan ini mari kita makan makanan Barat bersama.",
            "Makan camilan saat minum teh sangat menyenangkan.",
            "Kuliner di sini sangat praktis."
        )
    ),

    Exercise(
        id = "u119_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan sangat suka makan makanan manis.",
        targetHanzi = "妹妹 很 喜欢 吃 甜品。",
        targetPinyin = "Mèimei hěn xǐhuan chī tiánpǐn.",
        wordChips = listOf("很:hěn", "妹妹:Mèimei", "吃:chī", "喜欢:xǐhuan", "甜品。:tiánpǐn."),
        correctAnswer = "妹妹,很,喜欢,吃,甜品。",
        illustrationRes = 0,
        audioToSpeak = "妹妹很喜欢吃甜品。"
    ),

    Exercise(
        id = "u119_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada beberapa camilan.",
        targetHanzi = "桌子上 有 一些 点心。",
        targetPinyin = "Zhuōzishàng yǒu yìxiē diǎnxin.",
        wordChips = listOf("有:yǒu", "点心。:diǎnxin.", "桌子上:Zhuōzishàng", "一些:yìxiē"),
        correctAnswer = "桌子上,有,一些,点心。",
        audioToSpeak = "桌子上有一些点心。"
    )
)

val bab119Stage5Part2Exercises = listOf(
    Exercise(
        id = "u119_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甜品",
        targetPinyin = "tiánpǐn",
        targetTranslation = "Hidangan penutup",
        correctAnswer = "Hidangan penutup",
        audioToSpeak = "甜品",
        pictureOptions = listOf(
            PictureOption("u119_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u119_s5_p2_opt1_1", "Hidangan penutup", "", R.drawable.art_food_cake, true),
            PictureOption("u119_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u119_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u119_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西餐",
        targetPinyin = "xīcān",
        targetTranslation = "Makanan Barat",
        correctAnswer = "Makanan Barat",
        audioToSpeak = "西餐",
        pictureOptions = listOf(
            PictureOption("u119_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u119_s5_p2_opt2_1", "Makanan Barat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u119_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u119_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点心",
        targetPinyin = "diǎnxin",
        targetTranslation = "Camilan / kue ringan",
        correctAnswer = "Camilan / kue ringan",
        audioToSpeak = "点心",
        pictureOptions = listOf(
            PictureOption("u119_s5_p2_q3_pc1_opt1", "Camilan / kue ringan", "", R.drawable.art_food_bread, true),
            PictureOption("u119_s5_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u119_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u119_s5_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u119_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s5_p2_m3_1", "点心", "diǎnxin", "Camilan / kue ringan"),
            MatchPairItem("u119_s5_p2_m3_2", "甜品", "tiánpǐn", "Hidangan penutup"),
            MatchPairItem("u119_s5_p2_m3_3", "西餐", "xīcān", "Makanan Barat")
        )
    ),

    Exercise(
        id = "u119_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hidangan penutup",
        sentenceWithBlank = "甜品 (________)",
        targetHanzi = "甜品",
        targetPinyin = "tiánpǐn",
        correctAnswer = "tianpin",
        keyboardKeys = listOf("t", "i", "a", "n", "p", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "甜品"
    ),

    Exercise(
        id = "u119_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makanan Barat",
        sentenceWithBlank = "西餐 (________)",
        targetHanzi = "西餐",
        targetPinyin = "xīcān",
        correctAnswer = "xican",
        keyboardKeys = listOf("x", "i", "c", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "西餐"
    ),

    Exercise(
        id = "u119_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 周末 一起 去 吃 西餐吧。",
        targetPinyin = "Wǒmen zhōumò yìqǐ qù chī xīcānba.",
        targetTranslation = "Akhir pekan ini mari kita makan makanan Barat bersama.",
        correctAnswer = "Akhir pekan ini mari kita makan makanan Barat bersama.",
        audioToSpeak = "我们周末一起去吃西餐吧。",
        options = listOf(
            "Akhir pekan ini mari kita makan makanan Barat bersama.",
            "Masakan ini sangat lezat.",
            "Selera setiap orang berbeda.",
            "Pola makan yang sehat sangat penting bagi tubuh."
        )
    ),

    Exercise(
        id = "u119_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "喝茶的 时候 吃 点心 很 舒服。",
        targetPinyin = "Hēcháde shíhou chī diǎnxin hěn shūfu.",
        targetTranslation = "Makan camilan saat minum teh sangat menyenangkan.",
        correctAnswer = "Makan camilan saat minum teh sangat menyenangkan.",
        illustrationRes = 0,
        audioToSpeak = "喝茶的时候吃点心很舒服。",
        options = listOf(
            "Makan camilan saat minum teh sangat menyenangkan.",
            "Akhir pekan ini mari kita makan makanan Barat bersama.",
            "Kuliner di sini sangat praktis.",
            "Buah jenis ini dapat dimakan."
        )
    ),

    Exercise(
        id = "u119_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ini mari kita makan makanan Barat bersama.",
        targetHanzi = "我们 周末 一起 去 吃 西餐吧。",
        targetPinyin = "Wǒmen zhōumò yìqǐ qù chī xīcānba.",
        wordChips = listOf("去:qù", "我们:Wǒmen", "西餐吧。:xīcānba.", "吃:chī", "一起:yìqǐ", "周末:zhōumò"),
        correctAnswer = "我们,周末,一起,去,吃,西餐吧。",
        illustrationRes = 0,
        audioToSpeak = "我们周末一起去吃西餐吧。"
    ),

    Exercise(
        id = "u119_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makan camilan saat minum teh sangat menyenangkan.",
        targetHanzi = "喝茶的 时候 吃 点心 很 舒服。",
        targetPinyin = "Hēcháde shíhou chī diǎnxin hěn shūfu.",
        wordChips = listOf("喝茶的:Hēcháde", "点心:diǎnxin", "时候:shíhou", "很:hěn", "吃:chī", "舒服。:shūfu."),
        correctAnswer = "喝茶的,时候,吃,点心,很,舒服。",
        audioToSpeak = "喝茶的时候吃点心很舒服。"
    )
)
