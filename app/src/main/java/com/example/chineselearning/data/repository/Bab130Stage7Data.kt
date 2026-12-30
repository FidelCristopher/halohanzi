package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab130Stage7Part1Exercises = listOf(
    Exercise(
        id = "u130_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "最近菜价涨了。",
        targetPinyin = "Zuìjìn càijià zhǎng le.",
        targetTranslation = "Belakangan harga sayur naik.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "菜价:càijià", "最近:Zuìjìn", "涨:zhǎng"),
        correctAnswer = "最近,菜价,涨,了。",
        audioToSpeak = "最近菜价涨了。"
    ),
    Exercise(
        id = "u130_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "总之，健康最重要。",
        targetPinyin = "Zǒngzhī, jiànkāng zuì zhòngyào.",
        targetTranslation = "Singkatnya, kesehatan yang paling penting.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("健康:jiànkāng", "重要。:zhòngyào.", "最:zuì", "总之，:Zǒngzhī,"),
        correctAnswer = "总之，,健康,最,重要。",
        audioToSpeak = "总之，健康最重要。"
    ),
    Exercise(
        id = "u130_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "最近菜价涨了。",
        targetPinyin = "Zuìjìn càijià zhǎng le.",
        targetTranslation = "Belakangan harga sayur naik.",
        sentenceWithBlank = "____ 菜价 涨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("最近:Zuìjìn", "了。:le.", "菜价:càijià", "涨:zhǎng"),
        correctAnswer = "最近,了。",
        audioToSpeak = "最近菜价涨了。"
    ),
    Exercise(
        id = "u130_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "总之，健康最重要。",
        targetPinyin = "Zǒngzhī, jiànkāng zuì zhòngyào.",
        targetTranslation = "Singkatnya, kesehatan yang paling penting.",
        sentenceWithBlank = "____ 健康 最 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("总之，:Zǒngzhī,", "重要。:zhòngyào.", "健康:jiànkāng", "最:zuì"),
        correctAnswer = "总之，,重要。",
        audioToSpeak = "总之，健康最重要。"
    ),
    Exercise(
        id = "u130_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涨",
        targetPinyin = "zhǎng",
        targetTranslation = "naik, meningkat",
        correctAnswer = "naik, meningkat",
        audioToSpeak = "涨",
        pictureOptions = listOf(
            PictureOption("u130_s7_p1_opt1_1", "naik, meningkat", "", R.drawable.art_digi_internet, true),
            PictureOption("u130_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u130_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u130_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u130_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总之",
        targetPinyin = "zǒngzhī",
        targetTranslation = "singkatnya",
        correctAnswer = "singkatnya",
        audioToSpeak = "总之",
        pictureOptions = listOf(
            PictureOption("u130_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u130_s7_p1_opt2_1", "singkatnya", "", R.drawable.art_work_gentleman, true),
            PictureOption("u130_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u130_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u130_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s7_p1_m3_1", "涨", "zhǎng", "naik, meningkat"),
            MatchPairItem("u130_s7_p1_m3_2", "总之", "zǒngzhī", "singkatnya")
        )
    ),

    Exercise(
        id = "u130_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik, meningkat",
        sentenceWithBlank = "涨 (________)",
        targetHanzi = "涨",
        targetPinyin = "zhǎng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "涨"
    ),

    Exercise(
        id = "u130_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "singkatnya",
        sentenceWithBlank = "总之 (________)",
        targetHanzi = "总之",
        targetPinyin = "zǒngzhī",
        correctAnswer = "zongzhi",
        keyboardKeys = listOf("z", "o", "n", "g", "h", "i", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "总之"
    ),

    Exercise(
        id = "u130_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 菜价 涨 了。",
        targetPinyin = "Zuìjìn càijià zhǎng le.",
        targetTranslation = "Belakangan harga sayur naik.",
        correctAnswer = "Belakangan harga sayur naik.",
        audioToSpeak = "最近菜价涨了。",
        options = listOf(
            "Belakangan harga sayur naik.",
            "Kekuatan tim ini sangat besar.",
            "Dia mengelola sebuah restoran.",
            "Perjalanan ini memberi banyak pengalaman."
        )
    ),

    Exercise(
        id = "u130_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "总之， 健康 最 重要。",
        targetPinyin = "Zǒngzhī, jiànkāng zuì zhòngyào.",
        targetTranslation = "Singkatnya, kesehatan yang paling penting.",
        correctAnswer = "Singkatnya, kesehatan yang paling penting.",
        illustrationRes = 0,
        audioToSpeak = "总之，健康最重要。",
        options = listOf(
            "Singkatnya, kesehatan yang paling penting.",
            "Di asrama hubungan semua orang sangat akrab.",
            "Belakangan harga sayur naik.",
            "Hujan terlalu deras, air sungai pun naik."
        )
    ),

    Exercise(
        id = "u130_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belakangan harga sayur naik.",
        targetHanzi = "最近 菜价 涨 了。",
        targetPinyin = "Zuìjìn càijià zhǎng le.",
        wordChips = listOf("了。:le.", "菜价:càijià", "最近:Zuìjìn", "涨:zhǎng"),
        correctAnswer = "最近,菜价,涨,了。",
        illustrationRes = 0,
        audioToSpeak = "最近菜价涨了。"
    ),

    Exercise(
        id = "u130_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Singkatnya, kesehatan yang paling penting.",
        targetHanzi = "总之， 健康 最 重要。",
        targetPinyin = "Zǒngzhī, jiànkāng zuì zhòngyào.",
        wordChips = listOf("健康:jiànkāng", "重要。:zhòngyào.", "最:zuì", "总之，:Zǒngzhī,"),
        correctAnswer = "总之，,健康,最,重要。",
        audioToSpeak = "总之，健康最重要。"
    )
)

val bab130Stage7Part2Exercises = listOf(
    Exercise(
        id = "u130_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总之",
        targetPinyin = "zǒngzhī",
        targetTranslation = "singkatnya",
        correctAnswer = "singkatnya",
        audioToSpeak = "总之",
        pictureOptions = listOf(
            PictureOption("u130_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u130_s7_p2_opt1_1", "singkatnya", "", R.drawable.art_work_gentleman, true),
            PictureOption("u130_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u130_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u130_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涨",
        targetPinyin = "zhǎng",
        targetTranslation = "naik, meningkat",
        correctAnswer = "naik, meningkat",
        audioToSpeak = "涨",
        pictureOptions = listOf(
            PictureOption("u130_s7_p2_q2_pc1_opt2", "naik, meningkat", "", R.drawable.art_digi_internet, true),
            PictureOption("u130_s7_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u130_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u130_s7_p2_q2_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u130_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s7_p2_m2_1", "涨", "zhǎng", "naik, meningkat"),
            MatchPairItem("u130_s7_p2_m2_2", "总之", "zǒngzhī", "singkatnya")
        )
    ),

    Exercise(
        id = "u130_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "singkatnya",
        sentenceWithBlank = "总之 (________)",
        targetHanzi = "总之",
        targetPinyin = "zǒngzhī",
        correctAnswer = "zongzhi",
        keyboardKeys = listOf("z", "o", "n", "g", "h", "i", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "总之"
    ),

    Exercise(
        id = "u130_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨下 太 大， 河水 都涨 了。",
        targetPinyin = "Yǔxià tài dà, héshuǐ dōuzhǎng le.",
        targetTranslation = "Hujan terlalu deras, air sungai pun naik.",
        correctAnswer = "Hujan terlalu deras, air sungai pun naik.",
        audioToSpeak = "雨下太大，河水都涨了。",
        options = listOf(
            "Hujan terlalu deras, air sungai pun naik.",
            "Dia mengelola sebuah restoran.",
            "Perjalanan ini memberi banyak pengalaman.",
            "Kita sejak kecil harus membina kebiasaan baik."
        )
    ),

    Exercise(
        id = "u130_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "总之， 每天 坚持 运动对 身体 好。",
        targetPinyin = "Zǒngzhī, měitiān jiānchí yùndòngduì shēntǐ hǎo.",
        targetTranslation = "Singkatnya, rutin berolahraga setiap hari baik bagi tubuh.",
        correctAnswer = "Singkatnya, rutin berolahraga setiap hari baik bagi tubuh.",
        illustrationRes = 0,
        audioToSpeak = "总之，每天坚持运动对身体好。",
        options = listOf(
            "Singkatnya, rutin berolahraga setiap hari baik bagi tubuh.",
            "Belakangan harga sayur naik.",
            "Singkatnya, kesehatan yang paling penting.",
            "Hujan terlalu deras, air sungai pun naik."
        )
    ),

    Exercise(
        id = "u130_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan terlalu deras, air sungai pun naik.",
        targetHanzi = "雨下 太 大， 河水 都涨 了。",
        targetPinyin = "Yǔxià tài dà, héshuǐ dōuzhǎng le.",
        wordChips = listOf("河水:héshuǐ", "太:tài", "了。:le.", "大，:dà,", "雨下:Yǔxià", "都涨:dōuzhǎng"),
        correctAnswer = "雨下,太,大，,河水,都涨,了。",
        illustrationRes = 0,
        audioToSpeak = "雨下太大，河水都涨了。"
    ),

    Exercise(
        id = "u130_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Singkatnya, rutin berolahraga setiap hari baik bagi tubuh.",
        targetHanzi = "总之， 每天 坚持 运动对 身体 好。",
        targetPinyin = "Zǒngzhī, měitiān jiānchí yùndòngduì shēntǐ hǎo.",
        wordChips = listOf("每天:měitiān", "总之，:Zǒngzhī,", "运动对:yùndòngduì", "坚持:jiānchí", "身体:shēntǐ", "好。:hǎo."),
        correctAnswer = "总之，,每天,坚持,运动对,身体,好。",
        audioToSpeak = "总之，每天坚持运动对身体好。"
    )
)
