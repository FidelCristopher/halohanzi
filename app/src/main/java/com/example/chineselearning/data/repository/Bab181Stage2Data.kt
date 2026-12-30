package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage2Part1Exercises = listOf(
    Exercise(
        id = "u181_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的确很聪明。",
        targetPinyin = "Tā díquè hěn cōngming.",
        targetTranslation = "Ia memang sangat pintar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("聪明。:cōngming.", "的确:díquè", "很:hěn", "他:Tā"),
        correctAnswer = "他,的确,很,聪明。",
        audioToSpeak = "他的确很聪明。"
    ),
    Exercise(
        id = "u181_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天简直太热了。",
        targetPinyin = "Jīntiān jiǎnzhí tài rè le.",
        targetTranslation = "Hari ini benar-benar terlalu panas.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:Jīntiān", "太:tài", "了。:le.", "热:rè", "简直:jiǎnzhí"),
        correctAnswer = "今天,简直,太,热,了。",
        audioToSpeak = "今天简直太热了。"
    ),
    Exercise(
        id = "u181_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的确很聪明。",
        targetPinyin = "Tā díquè hěn cōngming.",
        targetTranslation = "Ia memang sangat pintar.",
        sentenceWithBlank = "____ 的确 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "聪明。:cōngming.", "的确:díquè", "很:hěn"),
        correctAnswer = "他,聪明。",
        audioToSpeak = "他的确很聪明。"
    ),
    Exercise(
        id = "u181_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天简直太热了。",
        targetPinyin = "Jīntiān jiǎnzhí tài rè le.",
        targetTranslation = "Hari ini benar-benar terlalu panas.",
        sentenceWithBlank = "____ 简直 太 热 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "了。:le.", "太:tài", "热:rè"),
        correctAnswer = "今天,了。",
        audioToSpeak = "今天简直太热了。"
    ),
    Exercise(
        id = "u181_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "的确",
        targetPinyin = "díquè",
        targetTranslation = "memang, sungguh",
        correctAnswer = "memang, sungguh",
        audioToSpeak = "的确",
        pictureOptions = listOf(
            PictureOption("u181_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u181_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u181_s2_p1_opt1_1", "memang, sungguh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u181_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u181_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绝对",
        targetPinyin = "juéduì",
        targetTranslation = "mutlak, sama sekali",
        correctAnswer = "mutlak, sama sekali",
        audioToSpeak = "绝对",
        pictureOptions = listOf(
            PictureOption("u181_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u181_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u181_s2_p1_opt2_1", "mutlak, sama sekali", "", R.drawable.art_mod_wrong, true),
            PictureOption("u181_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u181_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简直",
        targetPinyin = "jiǎnzhí",
        targetTranslation = "benar-benar, sungguh",
        correctAnswer = "benar-benar, sungguh",
        audioToSpeak = "简直",
        pictureOptions = listOf(
            PictureOption("u181_s2_p1_q3_pc1_opt2", "benar-benar, sungguh", "", R.drawable.art_pos_right, true),
            PictureOption("u181_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u181_s2_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u181_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u181_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s2_p1_m3_1", "的确", "díquè", "memang, sungguh"),
            MatchPairItem("u181_s2_p1_m3_2", "绝对", "juéduì", "mutlak, sama sekali"),
            MatchPairItem("u181_s2_p1_m3_3", "简直", "jiǎnzhí", "benar-benar, sungguh")
        )
    ),

    Exercise(
        id = "u181_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memang, sungguh",
        sentenceWithBlank = "的确 (________)",
        targetHanzi = "的确",
        targetPinyin = "díquè",
        correctAnswer = "dique",
        keyboardKeys = listOf("d", "i", "q", "u", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "的确"
    ),

    Exercise(
        id = "u181_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mutlak, sama sekali",
        sentenceWithBlank = "绝对 (________)",
        targetHanzi = "绝对",
        targetPinyin = "juéduì",
        correctAnswer = "juedui",
        keyboardKeys = listOf("j", "u", "e", "d", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "绝对"
    ),

    Exercise(
        id = "u181_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的确 很 聪明。",
        targetPinyin = "Tā díquè hěn cōngming.",
        targetTranslation = "Ia memang sangat pintar.",
        correctAnswer = "Ia memang sangat pintar.",
        audioToSpeak = "他的确很聪明。",
        options = listOf(
            "Ia memang sangat pintar.",
            "Hal ini sama sekali tidak ada masalah.",
            "Masakan restoran ini memang enak.",
            "Besok mungkin akan turun hujan."
        )
    ),

    Exercise(
        id = "u181_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 简直 太 热 了。",
        targetPinyin = "Jīntiān jiǎnzhí tài rè le.",
        targetTranslation = "Hari ini benar-benar terlalu panas.",
        correctAnswer = "Hari ini benar-benar terlalu panas.",
        illustrationRes = 0,
        audioToSpeak = "今天简直太热了。",
        options = listOf(
            "Hari ini benar-benar terlalu panas.",
            "Kamu punya pertanyaan apa?",
            "Siapa tahu ia sudah pulang ke rumah.",
            "Saya masih memiliki keraguan tentang hal ini."
        )
    ),

    Exercise(
        id = "u181_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia memang sangat pintar.",
        targetHanzi = "他 的确 很 聪明。",
        targetPinyin = "Tā díquè hěn cōngming.",
        wordChips = listOf("聪明。:cōngming.", "的确:díquè", "很:hěn", "他:Tā"),
        correctAnswer = "他,的确,很,聪明。",
        illustrationRes = 0,
        audioToSpeak = "他的确很聪明。"
    ),

    Exercise(
        id = "u181_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini benar-benar terlalu panas.",
        targetHanzi = "今天 简直 太 热 了。",
        targetPinyin = "Jīntiān jiǎnzhí tài rè le.",
        wordChips = listOf("今天:Jīntiān", "太:tài", "了。:le.", "热:rè", "简直:jiǎnzhí"),
        correctAnswer = "今天,简直,太,热,了。",
        audioToSpeak = "今天简直太热了。"
    )
)

val bab181Stage2Part2Exercises = listOf(
    Exercise(
        id = "u181_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绝对",
        targetPinyin = "juéduì",
        targetTranslation = "mutlak, sama sekali",
        correctAnswer = "mutlak, sama sekali",
        audioToSpeak = "绝对",
        pictureOptions = listOf(
            PictureOption("u181_s2_p2_opt1_1", "mutlak, sama sekali", "", R.drawable.art_mod_wrong, true),
            PictureOption("u181_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u181_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u181_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简直",
        targetPinyin = "jiǎnzhí",
        targetTranslation = "benar-benar, sungguh",
        correctAnswer = "benar-benar, sungguh",
        audioToSpeak = "简直",
        pictureOptions = listOf(
            PictureOption("u181_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u181_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u181_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u181_s2_p2_opt2_1", "benar-benar, sungguh", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u181_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "的确",
        targetPinyin = "díquè",
        targetTranslation = "memang, sungguh",
        correctAnswer = "memang, sungguh",
        audioToSpeak = "的确",
        pictureOptions = listOf(
            PictureOption("u181_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u181_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s2_p2_q3_pc1_opt3", "memang, sungguh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u181_s2_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u181_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s2_p2_m3_1", "的确", "díquè", "memang, sungguh"),
            MatchPairItem("u181_s2_p2_m3_2", "绝对", "juéduì", "mutlak, sama sekali"),
            MatchPairItem("u181_s2_p2_m3_3", "简直", "jiǎnzhí", "benar-benar, sungguh")
        )
    ),

    Exercise(
        id = "u181_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mutlak, sama sekali",
        sentenceWithBlank = "绝对 (________)",
        targetHanzi = "绝对",
        targetPinyin = "juéduì",
        correctAnswer = "juedui",
        keyboardKeys = listOf("j", "u", "e", "d", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "绝对"
    ),

    Exercise(
        id = "u181_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benar-benar, sungguh",
        sentenceWithBlank = "简直 (________)",
        targetHanzi = "简直",
        targetPinyin = "jiǎnzhí",
        correctAnswer = "jianzhi",
        keyboardKeys = listOf("j", "i", "a", "n", "z", "h", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "简直"
    ),

    Exercise(
        id = "u181_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 事 绝对 没 问题。",
        targetPinyin = "Zhè jiàn shì juéduì méi wèntí.",
        targetTranslation = "Hal ini sama sekali tidak ada masalah.",
        correctAnswer = "Hal ini sama sekali tidak ada masalah.",
        audioToSpeak = "这件事绝对没问题。",
        options = listOf(
            "Hal ini sama sekali tidak ada masalah.",
            "Masakan restoran ini memang enak.",
            "Besok mungkin akan turun hujan.",
            "Kamu punya pertanyaan apa?"
        )
    ),

    Exercise(
        id = "u181_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 店 的 菜 的确 好吃。",
        targetPinyin = "Zhèjiā diàn de cài díquè hǎochī.",
        targetTranslation = "Masakan restoran ini memang enak.",
        correctAnswer = "Masakan restoran ini memang enak.",
        illustrationRes = 0,
        audioToSpeak = "这家店的菜的确好吃。",
        options = listOf(
            "Masakan restoran ini memang enak.",
            "Siapa tahu ia sudah pulang ke rumah.",
            "Saya masih memiliki keraguan tentang hal ini.",
            "Cuaca sangat sulit diprediksi."
        )
    ),

    Exercise(
        id = "u181_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hal ini sama sekali tidak ada masalah.",
        targetHanzi = "这 件 事 绝对 没 问题。",
        targetPinyin = "Zhè jiàn shì juéduì méi wèntí.",
        wordChips = listOf("绝对:juéduì", "问题。:wèntí.", "件:jiàn", "事:shì", "没:méi", "这:Zhè"),
        correctAnswer = "这,件,事,绝对,没,问题。",
        illustrationRes = 0,
        audioToSpeak = "这件事绝对没问题。"
    ),

    Exercise(
        id = "u181_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan restoran ini memang enak.",
        targetHanzi = "这家 店 的 菜 的确 好吃。",
        targetPinyin = "Zhèjiā diàn de cài díquè hǎochī.",
        wordChips = listOf("店:diàn", "菜:cài", "的确:díquè", "的:de", "好吃。:hǎochī.", "这家:Zhèjiā"),
        correctAnswer = "这家,店,的,菜,的确,好吃。",
        audioToSpeak = "这家店的菜的确好吃。"
    )
)
