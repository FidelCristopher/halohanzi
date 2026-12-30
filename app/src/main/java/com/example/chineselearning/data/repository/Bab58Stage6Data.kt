package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage6Part1Exercises = listOf(
    Exercise(
        id = "u58_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我现在很烦。",
        targetPinyin = "Wǒ xiànzài hěn fán.",
        targetTranslation = "Saya sedang sangat kesal sekarang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "现在:xiànzài", "烦。:fán.", "很:hěn"),
        correctAnswer = "我,现在,很,烦。",
        audioToSpeak = "我现在很烦。"
    ),
    Exercise(
        id = "u58_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他非常后悔。",
        targetPinyin = "Tā fēicháng hòuhuǐ.",
        targetTranslation = "Dia sangat menyesal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "后悔。:hòuhuǐ.", "他:Tā"),
        correctAnswer = "他,非常,后悔。",
        audioToSpeak = "他非常后悔。"
    ),
    Exercise(
        id = "u58_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我现在很烦。",
        targetPinyin = "Wǒ xiànzài hěn fán.",
        targetTranslation = "Saya sedang sangat kesal sekarang.",
        sentenceWithBlank = "____ 现在 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "烦。:fán.", "现在:xiànzài", "很:hěn"),
        correctAnswer = "我,烦。",
        audioToSpeak = "我现在很烦。"
    ),
    Exercise(
        id = "u58_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他非常后悔。",
        targetPinyin = "Tā fēicháng hòuhuǐ.",
        targetTranslation = "Dia sangat menyesal.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "后悔。:hòuhuǐ.", "非常:fēicháng", "我:Wǒ"),
        correctAnswer = "他,后悔。",
        audioToSpeak = "他非常后悔。"
    ),
    Exercise(
        id = "u58_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烦",
        targetPinyin = "fán",
        targetTranslation = "Kesal / jengkel",
        correctAnswer = "Kesal / jengkel",
        audioToSpeak = "烦",
        pictureOptions = listOf(
            PictureOption("u58_s6_p1_opt1_1", "Kesal / jengkel", "", R.drawable.art_weather_snow, true),
            PictureOption("u58_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u58_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u58_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u58_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烦恼",
        targetPinyin = "fánnǎo",
        targetTranslation = "Risau / khawatir",
        correctAnswer = "Risau / khawatir",
        audioToSpeak = "烦恼",
        pictureOptions = listOf(
            PictureOption("u58_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u58_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u58_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s6_p1_opt2_1", "Risau / khawatir", "", R.drawable.art_emotion_worry, true)
        )
    ),

    Exercise(
        id = "u58_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后悔",
        targetPinyin = "hòuhuǐ",
        targetTranslation = "Menyesal",
        correctAnswer = "Menyesal",
        audioToSpeak = "后悔",
        pictureOptions = listOf(
            PictureOption("u58_s6_p1_q3_pc1_opt2", "Menyesal", "", R.drawable.art_weather_snow, true),
            PictureOption("u58_s6_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u58_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u58_s6_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u58_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s6_p1_m3_1", "烦", "fán", "Kesal / jengkel"),
            MatchPairItem("u58_s6_p1_m3_2", "烦恼", "fánnǎo", "Risau / khawatir"),
            MatchPairItem("u58_s6_p1_m3_3", "后悔", "hòuhuǐ", "Menyesal")
        )
    ),

    Exercise(
        id = "u58_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesal / jengkel",
        sentenceWithBlank = "烦 (________)",
        targetHanzi = "烦",
        targetPinyin = "fán",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "烦"
    ),

    Exercise(
        id = "u58_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Risau / khawatir",
        sentenceWithBlank = "烦恼 (________)",
        targetHanzi = "烦恼",
        targetPinyin = "fánnǎo",
        correctAnswer = "fannao",
        keyboardKeys = listOf("f", "a", "n", "o", "e", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "烦恼"
    ),

    Exercise(
        id = "u58_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 现在 很 烦。",
        targetPinyin = "Wǒ xiànzài hěn fán.",
        targetTranslation = "Saya sedang sangat kesal sekarang.",
        correctAnswer = "Saya sedang sangat kesal sekarang.",
        audioToSpeak = "我现在很烦。",
        options = listOf(
            "Saya sedang sangat kesal sekarang.",
            "Jangan gugup, rileks saja.",
            "Besok ada ujian, saya sedikit gugup.",
            "Akhir pekan saya ingin bersantai di rumah."
        )
    ),

    Exercise(
        id = "u58_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 非常 后悔。",
        targetPinyin = "Tā fēicháng hòuhuǐ.",
        targetTranslation = "Dia sangat menyesal.",
        correctAnswer = "Dia sangat menyesal.",
        illustrationRes = 0,
        audioToSpeak = "他非常后悔。",
        options = listOf(
            "Dia sangat menyesal.",
            "Saya sedang sangat kesal sekarang.",
            "Jangan risau lagi karena hal ini.",
            "Tidak pergi menjenguknya, saya sangat menyesal."
        )
    ),

    Exercise(
        id = "u58_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang sangat kesal sekarang.",
        targetHanzi = "我 现在 很 烦。",
        targetPinyin = "Wǒ xiànzài hěn fán.",
        wordChips = listOf("我:Wǒ", "现在:xiànzài", "烦。:fán.", "很:hěn"),
        correctAnswer = "我,现在,很,烦。",
        illustrationRes = 0,
        audioToSpeak = "我现在很烦。"
    ),

    Exercise(
        id = "u58_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat menyesal.",
        targetHanzi = "他 非常 后悔。",
        targetPinyin = "Tā fēicháng hòuhuǐ.",
        wordChips = listOf("非常:fēicháng", "后悔。:hòuhuǐ.", "他:Tā"),
        correctAnswer = "他,非常,后悔。",
        audioToSpeak = "他非常后悔。"
    )
)

val bab58Stage6Part2Exercises = listOf(
    Exercise(
        id = "u58_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烦恼",
        targetPinyin = "fánnǎo",
        targetTranslation = "Risau / khawatir",
        correctAnswer = "Risau / khawatir",
        audioToSpeak = "烦恼",
        pictureOptions = listOf(
            PictureOption("u58_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u58_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u58_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u58_s6_p2_opt1_1", "Risau / khawatir", "", R.drawable.art_emotion_worry, true)
        )
    ),

    Exercise(
        id = "u58_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后悔",
        targetPinyin = "hòuhuǐ",
        targetTranslation = "Menyesal",
        correctAnswer = "Menyesal",
        audioToSpeak = "后悔",
        pictureOptions = listOf(
            PictureOption("u58_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u58_s6_p2_opt2_1", "Menyesal", "", R.drawable.art_weather_snow, true),
            PictureOption("u58_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u58_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u58_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烦",
        targetPinyin = "fán",
        targetTranslation = "Kesal / jengkel",
        correctAnswer = "Kesal / jengkel",
        audioToSpeak = "烦",
        pictureOptions = listOf(
            PictureOption("u58_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u58_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u58_s6_p2_q3_pc1_opt3", "Kesal / jengkel", "", R.drawable.art_weather_snow, true),
            PictureOption("u58_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u58_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s6_p2_m3_1", "烦", "fán", "Kesal / jengkel"),
            MatchPairItem("u58_s6_p2_m3_2", "烦恼", "fánnǎo", "Risau / khawatir"),
            MatchPairItem("u58_s6_p2_m3_3", "后悔", "hòuhuǐ", "Menyesal")
        )
    ),

    Exercise(
        id = "u58_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Risau / khawatir",
        sentenceWithBlank = "烦恼 (________)",
        targetHanzi = "烦恼",
        targetPinyin = "fánnǎo",
        correctAnswer = "fannao",
        keyboardKeys = listOf("f", "a", "n", "o", "e", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "烦恼"
    ),

    Exercise(
        id = "u58_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyesal",
        sentenceWithBlank = "后悔 (________)",
        targetHanzi = "后悔",
        targetPinyin = "hòuhuǐ",
        correctAnswer = "houhui",
        keyboardKeys = listOf("h", "o", "u", "i", "a", "e", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "后悔"
    ),

    Exercise(
        id = "u58_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 为 这事 烦恼 了。",
        targetPinyin = "Búyào wèi zhèshì fánnǎo le.",
        targetTranslation = "Jangan risau lagi karena hal ini.",
        correctAnswer = "Jangan risau lagi karena hal ini.",
        audioToSpeak = "不要为这事烦恼了。",
        options = listOf(
            "Jangan risau lagi karena hal ini.",
            "Besok ada ujian, saya sedikit gugup.",
            "Akhir pekan saya ingin bersantai di rumah.",
            "Hari ini saya sedikit sakit kepala."
        )
    ),

    Exercise(
        id = "u58_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "没 去看 他， 我 很 后悔。",
        targetPinyin = "Méi qùkàn tā, wǒ hěn hòuhuǐ.",
        targetTranslation = "Tidak pergi menjenguknya, saya sangat menyesal.",
        correctAnswer = "Tidak pergi menjenguknya, saya sangat menyesal.",
        illustrationRes = 0,
        audioToSpeak = "没去看他，我很后悔。",
        options = listOf(
            "Tidak pergi menjenguknya, saya sangat menyesal.",
            "Dia sangat menyesal.",
            "Jangan risau lagi karena hal ini.",
            "Tolong jangan bersedih."
        )
    ),

    Exercise(
        id = "u58_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan risau lagi karena hal ini.",
        targetHanzi = "不要 为 这事 烦恼 了。",
        targetPinyin = "Búyào wèi zhèshì fánnǎo le.",
        wordChips = listOf("了。:le.", "这事:zhèshì", "烦恼:fánnǎo", "不要:Búyào", "为:wèi"),
        correctAnswer = "不要,为,这事,烦恼,了。",
        illustrationRes = 0,
        audioToSpeak = "不要为这事烦恼了。"
    ),

    Exercise(
        id = "u58_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak pergi menjenguknya, saya sangat menyesal.",
        targetHanzi = "没 去看 他， 我 很 后悔。",
        targetPinyin = "Méi qùkàn tā, wǒ hěn hòuhuǐ.",
        wordChips = listOf("后悔。:hòuhuǐ.", "去看:qùkàn", "没:Méi", "他，:tā,", "很:hěn", "我:wǒ"),
        correctAnswer = "没,去看,他，,我,很,后悔。",
        audioToSpeak = "没去看他，我很后悔。"
    )
)
