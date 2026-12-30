package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab119Stage4Part1Exercises = listOf(
    Exercise(
        id = "u119_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个菜很美味。",
        targetPinyin = "Zhège cài hěn měiwèi.",
        targetTranslation = "Masakan ini sangat lezat.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "美味。:měiwèi.", "这个:Zhège", "菜:cài"),
        correctAnswer = "这个,菜,很,美味。",
        audioToSpeak = "这个菜很美味。"
    ),
    Exercise(
        id = "u119_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个人的口味不同。",
        targetPinyin = "Měigè rénde kǒuwèi bùtóng.",
        targetTranslation = "Selera setiap orang berbeda.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("人的:rénde", "不同。:bùtóng.", "每个:Měigè", "口味:kǒuwèi"),
        correctAnswer = "每个,人的,口味,不同。",
        audioToSpeak = "每个人的口味不同。"
    ),
    Exercise(
        id = "u119_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个菜很美味。",
        targetPinyin = "Zhège cài hěn měiwèi.",
        targetTranslation = "Masakan ini sangat lezat.",
        sentenceWithBlank = "____ 菜 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "美味。:měiwèi.", "很:hěn", "菜:cài"),
        correctAnswer = "这个,美味。",
        audioToSpeak = "这个菜很美味。"
    ),
    Exercise(
        id = "u119_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个人的口味不同。",
        targetPinyin = "Měigè rénde kǒuwèi bùtóng.",
        targetTranslation = "Selera setiap orang berbeda.",
        sentenceWithBlank = "____ 人的 口味 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每个:Měigè", "不同。:bùtóng.", "人的:rénde", "口味:kǒuwèi"),
        correctAnswer = "每个,不同。",
        audioToSpeak = "每个人的口味不同。"
    ),
    Exercise(
        id = "u119_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口味",
        targetPinyin = "kǒuwèi",
        targetTranslation = "Selera / cita rasa",
        correctAnswer = "Selera / cita rasa",
        audioToSpeak = "口味",
        pictureOptions = listOf(
            PictureOption("u119_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u119_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u119_s4_p1_opt1_1", "Selera / cita rasa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u119_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美味",
        targetPinyin = "měiwèi",
        targetTranslation = "Lezat / hidangan lezat",
        correctAnswer = "Lezat / hidangan lezat",
        audioToSpeak = "美味",
        pictureOptions = listOf(
            PictureOption("u119_s4_p1_opt2_1", "Lezat / hidangan lezat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u119_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u119_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u119_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮食",
        targetPinyin = "yǐnshí",
        targetTranslation = "Pola makan",
        correctAnswer = "Pola makan",
        audioToSpeak = "饮食",
        pictureOptions = listOf(
            PictureOption("u119_s4_p1_q3_pc1_opt1", "Pola makan", "", R.drawable.art_action_eat, true),
            PictureOption("u119_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u119_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u119_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u119_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s4_p1_m3_1", "口味", "kǒuwèi", "Selera / cita rasa"),
            MatchPairItem("u119_s4_p1_m3_2", "美味", "měiwèi", "Lezat / hidangan lezat"),
            MatchPairItem("u119_s4_p1_m3_3", "饮食", "yǐnshí", "Pola makan")
        )
    ),

    Exercise(
        id = "u119_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selera / cita rasa",
        sentenceWithBlank = "口味 (________)",
        targetHanzi = "口味",
        targetPinyin = "kǒuwèi",
        correctAnswer = "kouwei",
        keyboardKeys = listOf("k", "o", "u", "w", "e", "i", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "口味"
    ),

    Exercise(
        id = "u119_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lezat / hidangan lezat",
        sentenceWithBlank = "美味 (________)",
        targetHanzi = "美味",
        targetPinyin = "měiwèi",
        correctAnswer = "meiwei",
        keyboardKeys = listOf("m", "e", "i", "w", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "美味"
    ),

    Exercise(
        id = "u119_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 菜 很 美味。",
        targetPinyin = "Zhège cài hěn měiwèi.",
        targetTranslation = "Masakan ini sangat lezat.",
        correctAnswer = "Masakan ini sangat lezat.",
        audioToSpeak = "这个菜很美味。",
        options = listOf(
            "Masakan ini sangat lezat.",
            "Kita harus menghemat bahan pangan.",
            "Siang ini saya makan nasi kotak di kantor.",
            "Orang utara suka makan mi sebagai makanan pokok."
        )
    ),

    Exercise(
        id = "u119_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个 人的 口味 不同。",
        targetPinyin = "Měigè rénde kǒuwèi bùtóng.",
        targetTranslation = "Selera setiap orang berbeda.",
        correctAnswer = "Selera setiap orang berbeda.",
        illustrationRes = 0,
        audioToSpeak = "每个人的口味不同。",
        options = listOf(
            "Selera setiap orang berbeda.",
            "Cita rasa restoran ini sangat cocok dengan saya.",
            "Adik perempuan sangat suka makan makanan manis.",
            "Di atas meja ada beberapa camilan."
        )
    ),

    Exercise(
        id = "u119_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan ini sangat lezat.",
        targetHanzi = "这个 菜 很 美味。",
        targetPinyin = "Zhège cài hěn měiwèi.",
        wordChips = listOf("很:hěn", "美味。:měiwèi.", "这个:Zhège", "菜:cài"),
        correctAnswer = "这个,菜,很,美味。",
        illustrationRes = 0,
        audioToSpeak = "这个菜很美味。"
    ),

    Exercise(
        id = "u119_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selera setiap orang berbeda.",
        targetHanzi = "每个 人的 口味 不同。",
        targetPinyin = "Měigè rénde kǒuwèi bùtóng.",
        wordChips = listOf("人的:rénde", "不同。:bùtóng.", "每个:Měigè", "口味:kǒuwèi"),
        correctAnswer = "每个,人的,口味,不同。",
        audioToSpeak = "每个人的口味不同。"
    )
)

val bab119Stage4Part2Exercises = listOf(
    Exercise(
        id = "u119_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美味",
        targetPinyin = "měiwèi",
        targetTranslation = "Lezat / hidangan lezat",
        correctAnswer = "Lezat / hidangan lezat",
        audioToSpeak = "美味",
        pictureOptions = listOf(
            PictureOption("u119_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u119_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u119_s4_p2_opt1_1", "Lezat / hidangan lezat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u119_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮食",
        targetPinyin = "yǐnshí",
        targetTranslation = "Pola makan",
        correctAnswer = "Pola makan",
        audioToSpeak = "饮食",
        pictureOptions = listOf(
            PictureOption("u119_s4_p2_opt2_1", "Pola makan", "", R.drawable.art_action_eat, true),
            PictureOption("u119_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u119_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u119_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u119_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口味",
        targetPinyin = "kǒuwèi",
        targetTranslation = "Selera / cita rasa",
        correctAnswer = "Selera / cita rasa",
        audioToSpeak = "口味",
        pictureOptions = listOf(
            PictureOption("u119_s4_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u119_s4_p2_q3_pc1_opt4", "Selera / cita rasa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s4_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u119_s4_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u119_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s4_p2_m3_1", "口味", "kǒuwèi", "Selera / cita rasa"),
            MatchPairItem("u119_s4_p2_m3_2", "美味", "měiwèi", "Lezat / hidangan lezat"),
            MatchPairItem("u119_s4_p2_m3_3", "饮食", "yǐnshí", "Pola makan")
        )
    ),

    Exercise(
        id = "u119_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lezat / hidangan lezat",
        sentenceWithBlank = "美味 (________)",
        targetHanzi = "美味",
        targetPinyin = "měiwèi",
        correctAnswer = "meiwei",
        keyboardKeys = listOf("m", "e", "i", "w", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "美味"
    ),

    Exercise(
        id = "u119_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pola makan",
        sentenceWithBlank = "饮食 (________)",
        targetHanzi = "饮食",
        targetPinyin = "yǐnshí",
        correctAnswer = "yinshi",
        keyboardKeys = listOf("y", "i", "n", "s", "h", "a", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "饮食"
    ),

    Exercise(
        id = "u119_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "健康的 饮食 对 身体 很 重要。",
        targetPinyin = "Jiànkāngde yǐnshí duì shēntǐ hěn zhòngyào.",
        targetTranslation = "Pola makan yang sehat sangat penting bagi tubuh.",
        correctAnswer = "Pola makan yang sehat sangat penting bagi tubuh.",
        audioToSpeak = "健康的饮食对身体很重要。",
        options = listOf(
            "Pola makan yang sehat sangat penting bagi tubuh.",
            "Siang ini saya makan nasi kotak di kantor.",
            "Orang utara suka makan mi sebagai makanan pokok.",
            "Masakan ini sangat lezat."
        )
    ),

    Exercise(
        id = "u119_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 饭店的 口味 很 适合 我。",
        targetPinyin = "Zhèjiā fàndiànde kǒuwèi hěn shìhé wǒ.",
        targetTranslation = "Cita rasa restoran ini sangat cocok dengan saya.",
        correctAnswer = "Cita rasa restoran ini sangat cocok dengan saya.",
        illustrationRes = 0,
        audioToSpeak = "这家饭店的口味很适合我。",
        options = listOf(
            "Cita rasa restoran ini sangat cocok dengan saya.",
            "Adik perempuan sangat suka makan makanan manis.",
            "Di atas meja ada beberapa camilan.",
            "Akhir pekan ini mari kita makan makanan Barat bersama."
        )
    ),

    Exercise(
        id = "u119_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pola makan yang sehat sangat penting bagi tubuh.",
        targetHanzi = "健康的 饮食 对 身体 很 重要。",
        targetPinyin = "Jiànkāngde yǐnshí duì shēntǐ hěn zhòngyào.",
        wordChips = listOf("身体:shēntǐ", "健康的:Jiànkāngde", "对:duì", "很:hěn", "饮食:yǐnshí", "重要。:zhòngyào."),
        correctAnswer = "健康的,饮食,对,身体,很,重要。",
        illustrationRes = 0,
        audioToSpeak = "健康的饮食对身体很重要。"
    ),

    Exercise(
        id = "u119_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cita rasa restoran ini sangat cocok dengan saya.",
        targetHanzi = "这家 饭店的 口味 很 适合 我。",
        targetPinyin = "Zhèjiā fàndiànde kǒuwèi hěn shìhé wǒ.",
        wordChips = listOf("口味:kǒuwèi", "这家:Zhèjiā", "适合:shìhé", "饭店的:fàndiànde", "很:hěn", "我。:wǒ."),
        correctAnswer = "这家,饭店的,口味,很,适合,我。",
        audioToSpeak = "这家饭店的口味很适合我。"
    )
)
