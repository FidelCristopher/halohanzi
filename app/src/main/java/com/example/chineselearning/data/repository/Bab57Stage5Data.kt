package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage5Part1Exercises = listOf(
    Exercise(
        id = "u57_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很熟悉这里。",
        targetPinyin = "Wǒ hěn shúxi zhèlǐ.",
        targetTranslation = "Saya sangat mengenal tempat ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("熟悉:shúxi", "我:Wǒ", "很:hěn", "这里。:zhèlǐ."),
        correctAnswer = "我,很,熟悉,这里。",
        audioToSpeak = "我很熟悉这里。"
    ),
    Exercise(
        id = "u57_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的印象很好。",
        targetPinyin = "Tā de yìnxiàng hěn hǎo.",
        targetTranslation = "Kesannya sangat baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好。:hǎo.", "他:Tā", "印象:yìnxiàng", "的:de", "很:hěn"),
        correctAnswer = "他,的,印象,很,好。",
        audioToSpeak = "他的印象很好。"
    ),
    Exercise(
        id = "u57_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很熟悉这里。",
        targetPinyin = "Wǒ hěn shúxi zhèlǐ.",
        targetTranslation = "Saya sangat mengenal tempat ini.",
        sentenceWithBlank = "____ 很 熟悉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "这里。:zhèlǐ.", "熟悉:shúxi", "很:hěn"),
        correctAnswer = "我,这里。",
        audioToSpeak = "我很熟悉这里。"
    ),
    Exercise(
        id = "u57_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的印象很好。",
        targetPinyin = "Tā de yìnxiàng hěn hǎo.",
        targetTranslation = "Kesannya sangat baik.",
        sentenceWithBlank = "____ 的 印象 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "好。:hǎo.", "印象:yìnxiàng", "的:de"),
        correctAnswer = "他,好。",
        audioToSpeak = "他的印象很好。"
    ),
    Exercise(
        id = "u57_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟悉",
        targetPinyin = "shúxi",
        targetTranslation = "Mengenal baik",
        correctAnswer = "Mengenal baik",
        audioToSpeak = "熟悉",
        pictureOptions = listOf(
            PictureOption("u57_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u57_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u57_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u57_s5_p1_opt1_1", "Mengenal baik", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u57_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对方",
        targetPinyin = "duìfāng",
        targetTranslation = "Pihak lain / rekan",
        correctAnswer = "Pihak lain / rekan",
        audioToSpeak = "对方",
        pictureOptions = listOf(
            PictureOption("u57_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u57_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u57_s5_p1_opt2_1", "Pihak lain / rekan", "", R.drawable.art_two_friends, true),
            PictureOption("u57_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u57_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印象",
        targetPinyin = "yìnxiàng",
        targetTranslation = "Kesan",
        correctAnswer = "Kesan",
        audioToSpeak = "印象",
        pictureOptions = listOf(
            PictureOption("u57_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u57_s5_p1_q3_pc1_opt3", "Kesan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u57_s5_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u57_s5_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u57_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s5_p1_m3_1", "熟悉", "shúxi", "Mengenal baik"),
            MatchPairItem("u57_s5_p1_m3_2", "对方", "duìfāng", "Pihak lain / rekan"),
            MatchPairItem("u57_s5_p1_m3_3", "印象", "yìnxiàng", "Kesan")
        )
    ),

    Exercise(
        id = "u57_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengenal baik",
        sentenceWithBlank = "熟悉 (________)",
        targetHanzi = "熟悉",
        targetPinyin = "shúxi",
        correctAnswer = "shuxi",
        keyboardKeys = listOf("s", "h", "u", "x", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "熟悉"
    ),

    Exercise(
        id = "u57_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pihak lain / rekan",
        sentenceWithBlank = "对方 (________)",
        targetHanzi = "对方",
        targetPinyin = "duìfāng",
        correctAnswer = "duifang",
        keyboardKeys = listOf("d", "u", "i", "f", "a", "n", "g", "e", "o", "h", "s", "t"),
        audioToSpeak = "对方"
    ),

    Exercise(
        id = "u57_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 熟悉 这里。",
        targetPinyin = "Wǒ hěn shúxi zhèlǐ.",
        targetTranslation = "Saya sangat mengenal tempat ini.",
        correctAnswer = "Saya sangat mengenal tempat ini.",
        audioToSpeak = "我很熟悉这里。",
        options = listOf(
            "Saya sangat mengenal tempat ini.",
            "Teman lama sering makan bersama.",
            "Mari kita bersulang bersama!",
            "Tolong hubungi saya besok."
        )
    ),

    Exercise(
        id = "u57_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 印象 很 好。",
        targetPinyin = "Tā de yìnxiàng hěn hǎo.",
        targetTranslation = "Kesannya sangat baik.",
        correctAnswer = "Kesannya sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "他的印象很好。",
        options = listOf(
            "Kesannya sangat baik.",
            "Kita harus mendengarkan perkataan pihak lain.",
            "Guru memberi kesan baik kepada saya.",
            "Gadis kecil itu sangat pemalu."
        )
    ),

    Exercise(
        id = "u57_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat mengenal tempat ini.",
        targetHanzi = "我 很 熟悉 这里。",
        targetPinyin = "Wǒ hěn shúxi zhèlǐ.",
        wordChips = listOf("熟悉:shúxi", "我:Wǒ", "很:hěn", "这里。:zhèlǐ."),
        correctAnswer = "我,很,熟悉,这里。",
        illustrationRes = 0,
        audioToSpeak = "我很熟悉这里。"
    ),

    Exercise(
        id = "u57_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesannya sangat baik.",
        targetHanzi = "他 的 印象 很 好。",
        targetPinyin = "Tā de yìnxiàng hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "他:Tā", "印象:yìnxiàng", "的:de", "很:hěn"),
        correctAnswer = "他,的,印象,很,好。",
        audioToSpeak = "他的印象很好。"
    )
)

val bab57Stage5Part2Exercises = listOf(
    Exercise(
        id = "u57_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对方",
        targetPinyin = "duìfāng",
        targetTranslation = "Pihak lain / rekan",
        correctAnswer = "Pihak lain / rekan",
        audioToSpeak = "对方",
        pictureOptions = listOf(
            PictureOption("u57_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u57_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u57_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u57_s5_p2_opt1_1", "Pihak lain / rekan", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u57_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印象",
        targetPinyin = "yìnxiàng",
        targetTranslation = "Kesan",
        correctAnswer = "Kesan",
        audioToSpeak = "印象",
        pictureOptions = listOf(
            PictureOption("u57_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u57_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u57_s5_p2_opt2_1", "Kesan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u57_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u57_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟悉",
        targetPinyin = "shúxi",
        targetTranslation = "Mengenal baik",
        correctAnswer = "Mengenal baik",
        audioToSpeak = "熟悉",
        pictureOptions = listOf(
            PictureOption("u57_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u57_s5_p2_q3_pc1_opt4", "Mengenal baik", "", R.drawable.art_med_healthy, true),
            PictureOption("u57_s5_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u57_s5_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u57_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s5_p2_m3_1", "熟悉", "shúxi", "Mengenal baik"),
            MatchPairItem("u57_s5_p2_m3_2", "对方", "duìfāng", "Pihak lain / rekan"),
            MatchPairItem("u57_s5_p2_m3_3", "印象", "yìnxiàng", "Kesan")
        )
    ),

    Exercise(
        id = "u57_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pihak lain / rekan",
        sentenceWithBlank = "对方 (________)",
        targetHanzi = "对方",
        targetPinyin = "duìfāng",
        correctAnswer = "duifang",
        keyboardKeys = listOf("d", "u", "i", "f", "a", "n", "g", "e", "o", "h", "s", "t"),
        audioToSpeak = "对方"
    ),

    Exercise(
        id = "u57_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesan",
        sentenceWithBlank = "印象 (________)",
        targetHanzi = "印象",
        targetPinyin = "yìnxiàng",
        correctAnswer = "yinxiang",
        keyboardKeys = listOf("y", "i", "n", "x", "a", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "印象"
    ),

    Exercise(
        id = "u57_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 听 对方 的 话。",
        targetPinyin = "Wǒmen yào tīng duìfāng de huà.",
        targetTranslation = "Kita harus mendengarkan perkataan pihak lain.",
        correctAnswer = "Kita harus mendengarkan perkataan pihak lain.",
        audioToSpeak = "我们要听对方的话。",
        options = listOf(
            "Kita harus mendengarkan perkataan pihak lain.",
            "Mari kita bersulang bersama!",
            "Tolong hubungi saya besok.",
            "Dia mengundang saya pergi ke rumahnya."
        )
    ),

    Exercise(
        id = "u57_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 给 我 好 印象。",
        targetPinyin = "Lǎoshī gěi wǒ hǎo yìnxiàng.",
        targetTranslation = "Guru memberi kesan baik kepada saya.",
        correctAnswer = "Guru memberi kesan baik kepada saya.",
        illustrationRes = 0,
        audioToSpeak = "老师给我好印象。",
        options = listOf(
            "Guru memberi kesan baik kepada saya.",
            "Kita harus mendengarkan perkataan pihak lain.",
            "Gadis kecil itu sangat pemalu.",
            "Saat ini semuanya sangat baik."
        )
    ),

    Exercise(
        id = "u57_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mendengarkan perkataan pihak lain.",
        targetHanzi = "我们 要 听 对方 的 话。",
        targetPinyin = "Wǒmen yào tīng duìfāng de huà.",
        wordChips = listOf("对方:duìfāng", "我们:Wǒmen", "的:de", "听:tīng", "话。:huà.", "要:yào"),
        correctAnswer = "我们,要,听,对方,的,话。",
        illustrationRes = 0,
        audioToSpeak = "我们要听对方的话。"
    ),

    Exercise(
        id = "u57_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru memberi kesan baik kepada saya.",
        targetHanzi = "老师 给 我 好 印象。",
        targetPinyin = "Lǎoshī gěi wǒ hǎo yìnxiàng.",
        wordChips = listOf("我:wǒ", "印象。:yìnxiàng.", "老师:Lǎoshī", "好:hǎo", "给:gěi"),
        correctAnswer = "老师,给,我,好,印象。",
        audioToSpeak = "老师给我好印象。"
    )
)
