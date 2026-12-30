package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab123Stage2Part1Exercises = listOf(
    Exercise(
        id = "u123_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "读书给我很多乐趣。",
        targetPinyin = "Dúshū gěi wǒ hěnduō lèqù.",
        targetTranslation = "Membaca buku memberi saya banyak kesenangan.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("读书:Dúshū", "乐趣。:lèqù.", "我:wǒ", "给:gěi", "很多:hěnduō"),
        correctAnswer = "读书,给,我,很多,乐趣。",
        audioToSpeak = "读书给我很多乐趣。"
    ),
    Exercise(
        id = "u123_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟有很多玩具。",
        targetPinyin = "Dìdi yǒu hěnduō wánjù.",
        targetTranslation = "Adik laki-laki punya banyak mainan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("弟弟:Dìdi", "玩具。:wánjù.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "弟弟,有,很多,玩具。",
        audioToSpeak = "弟弟有很多玩具。"
    ),
    Exercise(
        id = "u123_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "读书给我很多乐趣。",
        targetPinyin = "Dúshū gěi wǒ hěnduō lèqù.",
        targetTranslation = "Membaca buku memberi saya banyak kesenangan.",
        sentenceWithBlank = "____ 给 我 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("读书:Dúshū", "乐趣。:lèqù.", "我:wǒ", "给:gěi"),
        correctAnswer = "读书,乐趣。",
        audioToSpeak = "读书给我很多乐趣。"
    ),
    Exercise(
        id = "u123_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟有很多玩具。",
        targetPinyin = "Dìdi yǒu hěnduō wánjù.",
        targetTranslation = "Adik laki-laki punya banyak mainan.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "玩具。:wánjù.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "弟弟,玩具。",
        audioToSpeak = "弟弟有很多玩具。"
    ),
    Exercise(
        id = "u123_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "娱乐",
        targetPinyin = "yúlè",
        targetTranslation = "Hiburan / menghibur",
        correctAnswer = "Hiburan / menghibur",
        audioToSpeak = "娱乐",
        pictureOptions = listOf(
            PictureOption("u123_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u123_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u123_s2_p1_opt1_1", "Hiburan / menghibur", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u123_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u123_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐趣",
        targetPinyin = "lèqù",
        targetTranslation = "Kesenangan / kenikmatan",
        correctAnswer = "Kesenangan / kenikmatan",
        audioToSpeak = "乐趣",
        pictureOptions = listOf(
            PictureOption("u123_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u123_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u123_s2_p1_opt2_1", "Kesenangan / kenikmatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u123_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u123_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玩具",
        targetPinyin = "wánjù",
        targetTranslation = "Mainan",
        correctAnswer = "Mainan",
        audioToSpeak = "玩具",
        pictureOptions = listOf(
            PictureOption("u123_s2_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u123_s2_p1_q3_pc1_opt1", "Mainan", "", R.drawable.art_digi_internet, true),
            PictureOption("u123_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u123_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u123_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s2_p1_m3_1", "娱乐", "yúlè", "Hiburan / menghibur"),
            MatchPairItem("u123_s2_p1_m3_2", "乐趣", "lèqù", "Kesenangan / kenikmatan"),
            MatchPairItem("u123_s2_p1_m3_3", "玩具", "wánjù", "Mainan")
        )
    ),

    Exercise(
        id = "u123_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hiburan / menghibur",
        sentenceWithBlank = "娱乐 (________)",
        targetHanzi = "娱乐",
        targetPinyin = "yúlè",
        correctAnswer = "yule",
        keyboardKeys = listOf("y", "u", "l", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "娱乐"
    ),

    Exercise(
        id = "u123_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesenangan / kenikmatan",
        sentenceWithBlank = "乐趣 (________)",
        targetHanzi = "乐趣",
        targetPinyin = "lèqù",
        correctAnswer = "lequ",
        keyboardKeys = listOf("l", "e", "q", "u", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "乐趣"
    ),

    Exercise(
        id = "u123_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "读书 给 我 很多 乐趣。",
        targetPinyin = "Dúshū gěi wǒ hěnduō lèqù.",
        targetTranslation = "Membaca buku memberi saya banyak kesenangan.",
        correctAnswer = "Membaca buku memberi saya banyak kesenangan.",
        audioToSpeak = "读书给我很多乐趣。",
        options = listOf(
            "Membaca buku memberi saya banyak kesenangan.",
            "Menonton film adalah cara hiburan yang sangat baik.",
            "Ibu membelikan mainan baru untuk adik perempuan.",
            "Saya suka menikmati musik."
        )
    ),

    Exercise(
        id = "u123_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 有 很多 玩具。",
        targetPinyin = "Dìdi yǒu hěnduō wánjù.",
        targetTranslation = "Adik laki-laki punya banyak mainan.",
        correctAnswer = "Adik laki-laki punya banyak mainan.",
        illustrationRes = 0,
        audioToSpeak = "弟弟有很多玩具。",
        options = listOf(
            "Adik laki-laki punya banyak mainan.",
            "Hari ini cuaca bagus bisa menjemur selimut.",
            "Musim semi kita pergi ke taman menikmati bunga bersama.",
            "Semua duduk di balkon menikmati bulan yang indah."
        )
    ),

    Exercise(
        id = "u123_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca buku memberi saya banyak kesenangan.",
        targetHanzi = "读书 给 我 很多 乐趣。",
        targetPinyin = "Dúshū gěi wǒ hěnduō lèqù.",
        wordChips = listOf("读书:Dúshū", "乐趣。:lèqù.", "我:wǒ", "给:gěi", "很多:hěnduō"),
        correctAnswer = "读书,给,我,很多,乐趣。",
        illustrationRes = 0,
        audioToSpeak = "读书给我很多乐趣。"
    ),

    Exercise(
        id = "u123_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki punya banyak mainan.",
        targetHanzi = "弟弟 有 很多 玩具。",
        targetPinyin = "Dìdi yǒu hěnduō wánjù.",
        wordChips = listOf("弟弟:Dìdi", "玩具。:wánjù.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "弟弟,有,很多,玩具。",
        audioToSpeak = "弟弟有很多玩具。"
    )
)

val bab123Stage2Part2Exercises = listOf(
    Exercise(
        id = "u123_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐趣",
        targetPinyin = "lèqù",
        targetTranslation = "Kesenangan / kenikmatan",
        correctAnswer = "Kesenangan / kenikmatan",
        audioToSpeak = "乐趣",
        pictureOptions = listOf(
            PictureOption("u123_s2_p2_opt1_1", "Kesenangan / kenikmatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u123_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u123_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u123_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u123_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玩具",
        targetPinyin = "wánjù",
        targetTranslation = "Mainan",
        correctAnswer = "Mainan",
        audioToSpeak = "玩具",
        pictureOptions = listOf(
            PictureOption("u123_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u123_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u123_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u123_s2_p2_opt2_1", "Mainan", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u123_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "娱乐",
        targetPinyin = "yúlè",
        targetTranslation = "Hiburan / menghibur",
        correctAnswer = "Hiburan / menghibur",
        audioToSpeak = "娱乐",
        pictureOptions = listOf(
            PictureOption("u123_s2_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u123_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u123_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u123_s2_p2_q3_pc1_opt4", "Hiburan / menghibur", "", R.drawable.art_trophy_celebration, true)
        )
    ),
    Exercise(
        id = "u123_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s2_p2_m3_1", "娱乐", "yúlè", "Hiburan / menghibur"),
            MatchPairItem("u123_s2_p2_m3_2", "乐趣", "lèqù", "Kesenangan / kenikmatan"),
            MatchPairItem("u123_s2_p2_m3_3", "玩具", "wánjù", "Mainan")
        )
    ),

    Exercise(
        id = "u123_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesenangan / kenikmatan",
        sentenceWithBlank = "乐趣 (________)",
        targetHanzi = "乐趣",
        targetPinyin = "lèqù",
        correctAnswer = "lequ",
        keyboardKeys = listOf("l", "e", "q", "u", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "乐趣"
    ),

    Exercise(
        id = "u123_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mainan",
        sentenceWithBlank = "玩具 (________)",
        targetHanzi = "玩具",
        targetPinyin = "wánjù",
        correctAnswer = "wanju",
        keyboardKeys = listOf("w", "a", "n", "j", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "玩具"
    ),

    Exercise(
        id = "u123_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看 电影 是 很好的 娱乐 方式。",
        targetPinyin = "Kàn diànyǐng shì hěnhǎode yúlè fāngshì.",
        targetTranslation = "Menonton film adalah cara hiburan yang sangat baik.",
        correctAnswer = "Menonton film adalah cara hiburan yang sangat baik.",
        audioToSpeak = "看电影是很好的娱乐方式。",
        options = listOf(
            "Menonton film adalah cara hiburan yang sangat baik.",
            "Ibu membelikan mainan baru untuk adik perempuan.",
            "Saya suka menikmati musik.",
            "Hari ini cuaca bagus bisa menjemur selimut."
        )
    ),

    Exercise(
        id = "u123_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 给 小妹妹 买了 新 玩具。",
        targetPinyin = "Māma gěi xiǎomèimei mǎile xīn wánjù.",
        targetTranslation = "Ibu membelikan mainan baru untuk adik perempuan.",
        correctAnswer = "Ibu membelikan mainan baru untuk adik perempuan.",
        illustrationRes = 0,
        audioToSpeak = "妈妈给小妹妹买了新玩具。",
        options = listOf(
            "Ibu membelikan mainan baru untuk adik perempuan.",
            "Musim semi kita pergi ke taman menikmati bunga bersama.",
            "Semua duduk di balkon menikmati bulan yang indah.",
            "Penduduk di sini sangat ramah."
        )
    ),

    Exercise(
        id = "u123_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menonton film adalah cara hiburan yang sangat baik.",
        targetHanzi = "看 电影 是 很好的 娱乐 方式。",
        targetPinyin = "Kàn diànyǐng shì hěnhǎode yúlè fāngshì.",
        wordChips = listOf("电影:diànyǐng", "很好的:hěnhǎode", "看:Kàn", "娱乐:yúlè", "是:shì", "方式。:fāngshì."),
        correctAnswer = "看,电影,是,很好的,娱乐,方式。",
        illustrationRes = 0,
        audioToSpeak = "看电影是很好的娱乐方式。"
    ),

    Exercise(
        id = "u123_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membelikan mainan baru untuk adik perempuan.",
        targetHanzi = "妈妈 给 小妹妹 买了 新 玩具。",
        targetPinyin = "Māma gěi xiǎomèimei mǎile xīn wánjù.",
        wordChips = listOf("小妹妹:xiǎomèimei", "玩具。:wánjù.", "给:gěi", "新:xīn", "妈妈:Māma", "买了:mǎile"),
        correctAnswer = "妈妈,给,小妹妹,买了,新,玩具。",
        audioToSpeak = "妈妈给小妹妹买了新玩具。"
    )
)
