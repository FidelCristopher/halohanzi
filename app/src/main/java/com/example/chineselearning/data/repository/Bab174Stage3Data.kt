package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage3Part1Exercises = listOf(
    Exercise(
        id = "u174_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中华文化很丰富。",
        targetPinyin = "Zhōnghuá wénhuà hěn fēngfù.",
        targetTranslation = "Budaya Tionghoa sangat kaya.",
        dialogueSpeakerText = "我喜欢汉族衣服。",
        dialogueSpeakerPinyin = "Wǒ xǐhuan Hànzú yīfu.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("中华:Zhōnghuá", "丰富。:fēngfù.", "很:hěn", "文化:wénhuà"),
        correctAnswer = "中华,文化,很,丰富。",
        audioToSpeak = "中华文化很丰富。"
    ),
    Exercise(
        id = "u174_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢汉族衣服。",
        targetPinyin = "Wǒ xǐhuan Hànzú yīfu.",
        targetTranslation = "Saya suka pakaian suku Han.",
        dialogueSpeakerText = "中华文化很丰富。",
        dialogueSpeakerPinyin = "Zhōnghuá wénhuà hěn fēngfù.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("汉族:Hànzú", "衣服。:yīfu.", "我:Wǒ", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,汉族,衣服。",
        audioToSpeak = "我喜欢汉族衣服。"
    ),
    Exercise(
        id = "u174_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中华文化很丰富。",
        targetPinyin = "Zhōnghuá wénhuà hěn fēngfù.",
        targetTranslation = "Budaya Tionghoa sangat kaya.",
        sentenceWithBlank = "____ 文化 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中华:Zhōnghuá", "丰富。:fēngfù.", "很:hěn", "文化:wénhuà"),
        correctAnswer = "中华,丰富。",
        audioToSpeak = "中华文化很丰富。"
    ),
    Exercise(
        id = "u174_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢汉族衣服。",
        targetPinyin = "Wǒ xǐhuan Hànzú yīfu.",
        targetTranslation = "Saya suka pakaian suku Han.",
        sentenceWithBlank = "____ 喜欢 汉族 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "衣服。:yīfu.", "汉族:Hànzú", "喜欢:xǐhuan"),
        correctAnswer = "我,衣服。",
        audioToSpeak = "我喜欢汉族衣服。"
    ),
    Exercise(
        id = "u174_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中华",
        targetPinyin = "Zhōnghuá",
        targetTranslation = "Tionghoa / Tiongkok",
        correctAnswer = "Tionghoa / Tiongkok",
        audioToSpeak = "中华",
        pictureOptions = listOf(
            PictureOption("u174_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u174_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u174_s3_p1_opt1_1", "Tionghoa / Tiongkok", "", R.drawable.art_pos_right, true),
            PictureOption("u174_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u174_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中华民族",
        targetPinyin = "Zhōnghuá mínzú",
        targetTranslation = "Bangsa Tionghoa",
        correctAnswer = "Bangsa Tionghoa",
        audioToSpeak = "中华民族",
        pictureOptions = listOf(
            PictureOption("u174_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u174_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u174_s3_p1_opt2_1", "Bangsa Tionghoa", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u174_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u174_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "族",
        targetPinyin = "zú",
        targetTranslation = "Suku / etnis / golongan",
        correctAnswer = "Suku / etnis / golongan",
        audioToSpeak = "族",
        pictureOptions = listOf(
            PictureOption("u174_s3_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s3_p1_q3_pc1_opt1", "Suku / etnis / golongan", "", R.drawable.art_gram_future, true),
            PictureOption("u174_s3_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s3_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u174_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s3_p1_m3_1", "中华", "Zhōnghuá", "Tionghoa / Tiongkok"),
            MatchPairItem("u174_s3_p1_m3_2", "中华民族", "Zhōnghuá mínzú", "Bangsa Tionghoa"),
            MatchPairItem("u174_s3_p1_m3_3", "族", "zú", "Suku / etnis / golongan")
        )
    ),

    Exercise(
        id = "u174_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tionghoa / Tiongkok",
        sentenceWithBlank = "中华 (________)",
        targetHanzi = "中华",
        targetPinyin = "Zhōnghuá",
        correctAnswer = "zhonghua",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "u", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "中华"
    ),

    Exercise(
        id = "u174_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bangsa Tionghoa",
        sentenceWithBlank = "中华民族 (________)",
        targetHanzi = "中华民族",
        targetPinyin = "Zhōnghuá mínzú",
        correctAnswer = "zhonghuaminzu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "u", "a", "m", "i", "e", "s", "t"),
        audioToSpeak = "中华民族"
    ),

    Exercise(
        id = "u174_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中华 文化 很 丰富。",
        targetPinyin = "Zhōnghuá wénhuà hěn fēngfù.",
        targetTranslation = "Budaya Tionghoa sangat kaya.",
        correctAnswer = "Budaya Tionghoa sangat kaya.",
        audioToSpeak = "中华文化很丰富。",
        options = listOf(
            "Budaya Tionghoa sangat kaya.",
            "Kita harus mempelajari budaya tradisional yang unggul.",
            "Saya suka pakaian suku Han.",
            "Bangsa Tionghoa memiliki sejarah yang sangat panjang."
        )
    ),

    Exercise(
        id = "u174_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 喜欢 汉族 衣服。",
        targetPinyin = "Wǒ xǐhuan Hànzú yīfu.",
        targetTranslation = "Saya suka pakaian suku Han.",
        correctAnswer = "Saya suka pakaian suku Han.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢汉族衣服。",
        options = listOf(
            "Saya suka pakaian suku Han.",
            "Nenek sedang minum obat tradisional Tiongkok.",
            "Kakek adalah dokter pengobatan tradisional Tiongkok.",
            "Obat tradisional ini walaupun pahit tetapi manjur."
        )
    ),

    Exercise(
        id = "u174_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Budaya Tionghoa sangat kaya.",
        targetHanzi = "中华 文化 很 丰富。",
        targetPinyin = "Zhōnghuá wénhuà hěn fēngfù.",
        wordChips = listOf("中华:Zhōnghuá", "丰富。:fēngfù.", "很:hěn", "文化:wénhuà"),
        correctAnswer = "中华,文化,很,丰富。",
        illustrationRes = 0,
        audioToSpeak = "中华文化很丰富。"
    ),

    Exercise(
        id = "u174_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka pakaian suku Han.",
        targetHanzi = "我 喜欢 汉族 衣服。",
        targetPinyin = "Wǒ xǐhuan Hànzú yīfu.",
        wordChips = listOf("汉族:Hànzú", "衣服。:yīfu.", "我:Wǒ", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,汉族,衣服。",
        audioToSpeak = "我喜欢汉族衣服。"
    )
)

val bab174Stage3Part2Exercises = listOf(
    Exercise(
        id = "u174_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中华民族",
        targetPinyin = "Zhōnghuá mínzú",
        targetTranslation = "Bangsa Tionghoa",
        correctAnswer = "Bangsa Tionghoa",
        audioToSpeak = "中华民族",
        pictureOptions = listOf(
            PictureOption("u174_s3_p2_opt1_1", "Bangsa Tionghoa", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u174_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u174_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u174_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "族",
        targetPinyin = "zú",
        targetTranslation = "Suku / etnis / golongan",
        correctAnswer = "Suku / etnis / golongan",
        audioToSpeak = "族",
        pictureOptions = listOf(
            PictureOption("u174_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s3_p2_opt2_1", "Suku / etnis / golongan", "", R.drawable.art_gram_future, true),
            PictureOption("u174_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u174_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中华",
        targetPinyin = "Zhōnghuá",
        targetTranslation = "Tionghoa / Tiongkok",
        correctAnswer = "Tionghoa / Tiongkok",
        audioToSpeak = "中华",
        pictureOptions = listOf(
            PictureOption("u174_s3_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u174_s3_p2_q3_pc1_opt2", "Tionghoa / Tiongkok", "", R.drawable.art_pos_right, true),
            PictureOption("u174_s3_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u174_s3_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u174_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s3_p2_m3_1", "中华", "Zhōnghuá", "Tionghoa / Tiongkok"),
            MatchPairItem("u174_s3_p2_m3_2", "中华民族", "Zhōnghuá mínzú", "Bangsa Tionghoa"),
            MatchPairItem("u174_s3_p2_m3_3", "族", "zú", "Suku / etnis / golongan")
        )
    ),

    Exercise(
        id = "u174_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bangsa Tionghoa",
        sentenceWithBlank = "中华民族 (________)",
        targetHanzi = "中华民族",
        targetPinyin = "Zhōnghuá mínzú",
        correctAnswer = "zhonghuaminzu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "u", "a", "m", "i", "e", "s", "t"),
        audioToSpeak = "中华民族"
    ),

    Exercise(
        id = "u174_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suku / etnis / golongan",
        sentenceWithBlank = "族 (________)",
        targetHanzi = "族",
        targetPinyin = "zú",
        correctAnswer = "zu",
        keyboardKeys = listOf("z", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "族"
    ),

    Exercise(
        id = "u174_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中华民族 有 很长 的 历史。",
        targetPinyin = "Zhōnghuámínzú yǒu hěncháng de lìshǐ.",
        targetTranslation = "Bangsa Tionghoa memiliki sejarah yang sangat panjang.",
        correctAnswer = "Bangsa Tionghoa memiliki sejarah yang sangat panjang.",
        audioToSpeak = "中华民族有很长的历史。",
        options = listOf(
            "Bangsa Tionghoa memiliki sejarah yang sangat panjang.",
            "Budaya Tionghoa sangat kaya.",
            "Saya suka pakaian suku Han.",
            "Di sini ada banyak teman dari berbagai suku."
        )
    ),

    Exercise(
        id = "u174_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 有 很多 不同的 民族 朋友。",
        targetPinyin = "Zhèlǐ yǒu hěnduō bùtóngde mínzú péngyou.",
        targetTranslation = "Di sini ada banyak teman dari berbagai suku.",
        correctAnswer = "Di sini ada banyak teman dari berbagai suku.",
        illustrationRes = 0,
        audioToSpeak = "这里有很多不同的民族朋友。",
        options = listOf(
            "Di sini ada banyak teman dari berbagai suku.",
            "Kakek adalah dokter pengobatan tradisional Tiongkok.",
            "Obat tradisional ini walaupun pahit tetapi manjur.",
            "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM."
        )
    ),

    Exercise(
        id = "u174_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bangsa Tionghoa memiliki sejarah yang sangat panjang.",
        targetHanzi = "中华民族 有 很长 的 历史。",
        targetPinyin = "Zhōnghuámínzú yǒu hěncháng de lìshǐ.",
        wordChips = listOf("有:yǒu", "历史。:lìshǐ.", "中华民族:Zhōnghuámínzú", "很长:hěncháng", "的:de"),
        correctAnswer = "中华民族,有,很长,的,历史。",
        illustrationRes = 0,
        audioToSpeak = "中华民族有很长的历史。"
    ),

    Exercise(
        id = "u174_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini ada banyak teman dari berbagai suku.",
        targetHanzi = "这里 有 很多 不同的 民族 朋友。",
        targetPinyin = "Zhèlǐ yǒu hěnduō bùtóngde mínzú péngyou.",
        wordChips = listOf("这里:Zhèlǐ", "有:yǒu", "朋友。:péngyou.", "不同的:bùtóngde", "民族:mínzú", "很多:hěnduō"),
        correctAnswer = "这里,有,很多,不同的,民族,朋友。",
        audioToSpeak = "这里有很多不同的民族朋友。"
    )
)
