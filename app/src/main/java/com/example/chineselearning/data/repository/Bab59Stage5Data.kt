package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage5Part1Exercises = listOf(
    Exercise(
        id = "u59_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我太粗心了。",
        targetPinyin = "Wǒ tài cūxīn le.",
        targetTranslation = "Saya terlalu ceroboh.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "了。:le.", "太:tài", "粗心:cūxīn"),
        correctAnswer = "我,太,粗心,了。",
        audioToSpeak = "我太粗心了。"
    ),
    Exercise(
        id = "u59_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这棵树很粗。",
        targetPinyin = "Zhè kē shù hěn cū.",
        targetTranslation = "Pohon ini sangat besar batangnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "树:shù", "棵:kē", "粗。:cū.", "很:hěn"),
        correctAnswer = "这,棵,树,很,粗。",
        audioToSpeak = "这棵树很粗。"
    ),
    Exercise(
        id = "u59_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我太粗心了。",
        targetPinyin = "Wǒ tài cūxīn le.",
        targetTranslation = "Saya terlalu ceroboh.",
        sentenceWithBlank = "____ 太 粗心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "太:tài", "粗心:cūxīn"),
        correctAnswer = "我,了。",
        audioToSpeak = "我太粗心了。"
    ),
    Exercise(
        id = "u59_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这棵树很粗。",
        targetPinyin = "Zhè kē shù hěn cū.",
        targetTranslation = "Pohon ini sangat besar batangnya.",
        sentenceWithBlank = "____ 棵 树 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "粗。:cū.", "树:shù", "棵:kē"),
        correctAnswer = "这,粗。",
        audioToSpeak = "这棵树很粗。"
    ),
    Exercise(
        id = "u59_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粗",
        targetPinyin = "cū",
        targetTranslation = "Tebal / kasar",
        correctAnswer = "Tebal / kasar",
        audioToSpeak = "粗",
        pictureOptions = listOf(
            PictureOption("u59_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u59_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u59_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u59_s5_p1_opt1_1", "Tebal / kasar", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u59_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粗心",
        targetPinyin = "cūxīn",
        targetTranslation = "Ceroboh",
        correctAnswer = "Ceroboh",
        audioToSpeak = "粗心",
        pictureOptions = listOf(
            PictureOption("u59_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u59_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u59_s5_p1_opt2_1", "Ceroboh", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u59_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u59_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "懒",
        targetPinyin = "lǎn",
        targetTranslation = "Malas",
        correctAnswer = "Malas",
        audioToSpeak = "懒",
        pictureOptions = listOf(
            PictureOption("u59_s5_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u59_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u59_s5_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u59_s5_p1_q3_pc1_opt3", "Malas", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u59_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s5_p1_m3_1", "粗", "cū", "Tebal / kasar"),
            MatchPairItem("u59_s5_p1_m3_2", "粗心", "cūxīn", "Ceroboh"),
            MatchPairItem("u59_s5_p1_m3_3", "懒", "lǎn", "Malas")
        )
    ),

    Exercise(
        id = "u59_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tebal / kasar",
        sentenceWithBlank = "粗 (________)",
        targetHanzi = "粗",
        targetPinyin = "cū",
        correctAnswer = "cu",
        keyboardKeys = listOf("c", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "粗"
    ),

    Exercise(
        id = "u59_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ceroboh",
        sentenceWithBlank = "粗心 (________)",
        targetHanzi = "粗心",
        targetPinyin = "cūxīn",
        correctAnswer = "cuxin",
        keyboardKeys = listOf("c", "u", "x", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "粗心"
    ),

    Exercise(
        id = "u59_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 太 粗心 了。",
        targetPinyin = "Wǒ tài cūxīn le.",
        targetTranslation = "Saya terlalu ceroboh.",
        correctAnswer = "Saya terlalu ceroboh.",
        audioToSpeak = "我太粗心了。",
        options = listOf(
            "Saya terlalu ceroboh.",
            "Orang yang berani tidak takut kesulitan.",
            "Tolong lihat dengan saksama.",
            "Guru sangat sabar."
        )
    ),

    Exercise(
        id = "u59_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 棵 树 很 粗。",
        targetPinyin = "Zhè kē shù hěn cū.",
        targetTranslation = "Pohon ini sangat besar batangnya.",
        correctAnswer = "Pohon ini sangat besar batangnya.",
        illustrationRes = 0,
        audioToSpeak = "这棵树很粗。",
        options = listOf(
            "Pohon ini sangat besar batangnya.",
            "Kucing kecil itu sangat malas, suka tidur.",
            "Saat ujian jangan ceroboh.",
            "Masakannya sudah matang."
        )
    ),

    Exercise(
        id = "u59_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya terlalu ceroboh.",
        targetHanzi = "我 太 粗心 了。",
        targetPinyin = "Wǒ tài cūxīn le.",
        wordChips = listOf("我:Wǒ", "了。:le.", "太:tài", "粗心:cūxīn"),
        correctAnswer = "我,太,粗心,了。",
        illustrationRes = 0,
        audioToSpeak = "我太粗心了。"
    ),

    Exercise(
        id = "u59_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pohon ini sangat besar batangnya.",
        targetHanzi = "这 棵 树 很 粗。",
        targetPinyin = "Zhè kē shù hěn cū.",
        wordChips = listOf("这:Zhè", "树:shù", "棵:kē", "粗。:cū.", "很:hěn"),
        correctAnswer = "这,棵,树,很,粗。",
        audioToSpeak = "这棵树很粗。"
    )
)

val bab59Stage5Part2Exercises = listOf(
    Exercise(
        id = "u59_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粗心",
        targetPinyin = "cūxīn",
        targetTranslation = "Ceroboh",
        correctAnswer = "Ceroboh",
        audioToSpeak = "粗心",
        pictureOptions = listOf(
            PictureOption("u59_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u59_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u59_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u59_s5_p2_opt1_1", "Ceroboh", "", R.drawable.art_expr_oops_sorry, true)
        )
    ),

    Exercise(
        id = "u59_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "懒",
        targetPinyin = "lǎn",
        targetTranslation = "Malas",
        correctAnswer = "Malas",
        audioToSpeak = "懒",
        pictureOptions = listOf(
            PictureOption("u59_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u59_s5_p2_opt2_1", "Malas", "", R.drawable.art_fam_home, true),
            PictureOption("u59_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u59_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u59_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粗",
        targetPinyin = "cū",
        targetTranslation = "Tebal / kasar",
        correctAnswer = "Tebal / kasar",
        audioToSpeak = "粗",
        pictureOptions = listOf(
            PictureOption("u59_s5_p2_q3_pc1_opt4", "Tebal / kasar", "", R.drawable.art_rel_care, true),
            PictureOption("u59_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u59_s5_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u59_s5_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u59_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s5_p2_m3_1", "粗", "cū", "Tebal / kasar"),
            MatchPairItem("u59_s5_p2_m3_2", "粗心", "cūxīn", "Ceroboh"),
            MatchPairItem("u59_s5_p2_m3_3", "懒", "lǎn", "Malas")
        )
    ),

    Exercise(
        id = "u59_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ceroboh",
        sentenceWithBlank = "粗心 (________)",
        targetHanzi = "粗心",
        targetPinyin = "cūxīn",
        correctAnswer = "cuxin",
        keyboardKeys = listOf("c", "u", "x", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "粗心"
    ),

    Exercise(
        id = "u59_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Malas",
        sentenceWithBlank = "懒 (________)",
        targetHanzi = "懒",
        targetPinyin = "lǎn",
        correctAnswer = "lan",
        keyboardKeys = listOf("l", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "懒"
    ),

    Exercise(
        id = "u59_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 猫 很 懒， 喜欢 睡觉。",
        targetPinyin = "Xiǎo māo hěn lǎn, xǐhuan shuìjiào.",
        targetTranslation = "Kucing kecil itu sangat malas, suka tidur.",
        correctAnswer = "Kucing kecil itu sangat malas, suka tidur.",
        audioToSpeak = "小猫很懒，喜欢睡觉。",
        options = listOf(
            "Kucing kecil itu sangat malas, suka tidur.",
            "Tolong lihat dengan saksama.",
            "Guru sangat sabar.",
            "Dia selalu sangat teliti dalam bekerja."
        )
    ),

    Exercise(
        id = "u59_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "考试 的 时候 不要 粗心。",
        targetPinyin = "Kǎoshì de shíhou búyào cūxīn.",
        targetTranslation = "Saat ujian jangan ceroboh.",
        correctAnswer = "Saat ujian jangan ceroboh.",
        illustrationRes = 0,
        audioToSpeak = "考试的时候不要粗心。",
        options = listOf(
            "Saat ujian jangan ceroboh.",
            "Kucing kecil itu sangat malas, suka tidur.",
            "Masakannya sudah matang.",
            "Dia sama sekali tidak lamban."
        )
    ),

    Exercise(
        id = "u59_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kucing kecil itu sangat malas, suka tidur.",
        targetHanzi = "小 猫 很 懒， 喜欢 睡觉。",
        targetPinyin = "Xiǎo māo hěn lǎn, xǐhuan shuìjiào.",
        wordChips = listOf("很:hěn", "睡觉。:shuìjiào.", "小:Xiǎo", "喜欢:xǐhuan", "懒，:lǎn,", "猫:māo"),
        correctAnswer = "小,猫,很,懒，,喜欢,睡觉。",
        illustrationRes = 0,
        audioToSpeak = "小猫很懒，喜欢睡觉。"
    ),

    Exercise(
        id = "u59_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ujian jangan ceroboh.",
        targetHanzi = "考试 的 时候 不要 粗心。",
        targetPinyin = "Kǎoshì de shíhou búyào cūxīn.",
        wordChips = listOf("考试:Kǎoshì", "粗心。:cūxīn.", "不要:búyào", "的:de", "时候:shíhou"),
        correctAnswer = "考试,的,时候,不要,粗心。",
        audioToSpeak = "考试的时候不要粗心。"
    )
)
