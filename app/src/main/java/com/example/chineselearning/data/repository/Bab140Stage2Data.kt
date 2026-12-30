package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab140Stage2Part1Exercises = listOf(
    Exercise(
        id = "u140_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要破坏环境。",
        targetPinyin = "Bùyào pòhuài huánjìng.",
        targetTranslation = "Jangan merusak lingkungan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("环境。:huánjìng.", "不要:Bùyào", "破坏:pòhuài"),
        correctAnswer = "不要,破坏,环境。",
        audioToSpeak = "不要破坏环境。"
    ),
    Exercise(
        id = "u140_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他跑得很迅速。",
        targetPinyin = "Tā pǎo de hěn xùnsù.",
        targetTranslation = "Dia berlari sangat cepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "很:hěn", "得:de", "迅速。:xùnsù.", "跑:pǎo"),
        correctAnswer = "他,跑,得,很,迅速。",
        audioToSpeak = "他跑得很迅速。"
    ),
    Exercise(
        id = "u140_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要破坏环境。",
        targetPinyin = "Bùyào pòhuài huánjìng.",
        targetTranslation = "Jangan merusak lingkungan.",
        sentenceWithBlank = "____ 破坏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Bùyào", "环境。:huánjìng.", "破坏:pòhuài", "他:Tā"),
        correctAnswer = "不要,环境。",
        audioToSpeak = "不要破坏环境。"
    ),
    Exercise(
        id = "u140_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他跑得很迅速。",
        targetPinyin = "Tā pǎo de hěn xùnsù.",
        targetTranslation = "Dia berlari sangat cepat.",
        sentenceWithBlank = "____ 跑 得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "迅速。:xùnsù.", "很:hěn", "得:de"),
        correctAnswer = "他,迅速。",
        audioToSpeak = "他跑得很迅速。"
    ),
    Exercise(
        id = "u140_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "破坏",
        targetPinyin = "pòhuài",
        targetTranslation = "merusak, menghancurkan",
        correctAnswer = "merusak, menghancurkan",
        audioToSpeak = "破坏",
        pictureOptions = listOf(
            PictureOption("u140_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u140_s2_p1_opt1_1", "merusak, menghancurkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u140_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u140_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损害",
        targetPinyin = "sǔnhài",
        targetTranslation = "merusak, merugikan",
        correctAnswer = "merusak, merugikan",
        audioToSpeak = "损害",
        pictureOptions = listOf(
            PictureOption("u140_s2_p1_opt2_1", "merusak, merugikan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u140_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u140_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u140_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u140_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迅速",
        targetPinyin = "xùnsù",
        targetTranslation = "cepat, sigap",
        correctAnswer = "cepat, sigap",
        audioToSpeak = "迅速",
        pictureOptions = listOf(
            PictureOption("u140_s2_p1_q3_pc1_opt2", "cepat, sigap", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u140_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u140_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u140_s2_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u140_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s2_p1_m3_1", "破坏", "pòhuài", "merusak, menghancurkan"),
            MatchPairItem("u140_s2_p1_m3_2", "损害", "sǔnhài", "merusak, merugikan"),
            MatchPairItem("u140_s2_p1_m3_3", "迅速", "xùnsù", "cepat, sigap")
        )
    ),

    Exercise(
        id = "u140_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merusak, menghancurkan",
        sentenceWithBlank = "破坏 (________)",
        targetHanzi = "破坏",
        targetPinyin = "pòhuài",
        correctAnswer = "pohuai",
        keyboardKeys = listOf("p", "o", "h", "u", "a", "i", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "破坏"
    ),

    Exercise(
        id = "u140_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merusak, merugikan",
        sentenceWithBlank = "损害 (________)",
        targetHanzi = "损害",
        targetPinyin = "sǔnhài",
        correctAnswer = "sunhai",
        keyboardKeys = listOf("s", "u", "n", "h", "a", "i", "e", "o", "g", "t", "l", "m"),
        audioToSpeak = "损害"
    ),

    Exercise(
        id = "u140_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 破坏 环境。",
        targetPinyin = "Bùyào pòhuài huánjìng.",
        targetTranslation = "Jangan merusak lingkungan.",
        correctAnswer = "Jangan merusak lingkungan.",
        audioToSpeak = "不要破坏环境。",
        options = listOf(
            "Jangan merusak lingkungan.",
            "Gempa bumi merusak banyak rumah tua.",
            "Merokok akan sangat merusak kesehatan tubuh.",
            "Di depan pintu ada beberapa anak tangga."
        )
    ),

    Exercise(
        id = "u140_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 跑 得 很 迅速。",
        targetPinyin = "Tā pǎo de hěn xùnsù.",
        targetTranslation = "Dia berlari sangat cepat.",
        correctAnswer = "Dia berlari sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "他跑得很迅速。",
        options = listOf(
            "Dia berlari sangat cepat.",
            "Mobil ada di dalam garasi.",
            "Kami menunggu kereta di atas peron.",
            "Ayah memarkir mobil ke dalam garasi."
        )
    ),

    Exercise(
        id = "u140_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan merusak lingkungan.",
        targetHanzi = "不要 破坏 环境。",
        targetPinyin = "Bùyào pòhuài huánjìng.",
        wordChips = listOf("环境。:huánjìng.", "不要:Bùyào", "破坏:pòhuài"),
        correctAnswer = "不要,破坏,环境。",
        illustrationRes = 0,
        audioToSpeak = "不要破坏环境。"
    ),

    Exercise(
        id = "u140_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia berlari sangat cepat.",
        targetHanzi = "他 跑 得 很 迅速。",
        targetPinyin = "Tā pǎo de hěn xùnsù.",
        wordChips = listOf("他:Tā", "很:hěn", "得:de", "迅速。:xùnsù.", "跑:pǎo"),
        correctAnswer = "他,跑,得,很,迅速。",
        audioToSpeak = "他跑得很迅速。"
    )
)

val bab140Stage2Part2Exercises = listOf(
    Exercise(
        id = "u140_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损害",
        targetPinyin = "sǔnhài",
        targetTranslation = "merusak, merugikan",
        correctAnswer = "merusak, merugikan",
        audioToSpeak = "损害",
        pictureOptions = listOf(
            PictureOption("u140_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u140_s2_p2_opt1_1", "merusak, merugikan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u140_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u140_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u140_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迅速",
        targetPinyin = "xùnsù",
        targetTranslation = "cepat, sigap",
        correctAnswer = "cepat, sigap",
        audioToSpeak = "迅速",
        pictureOptions = listOf(
            PictureOption("u140_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u140_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u140_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u140_s2_p2_opt2_1", "cepat, sigap", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u140_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "破坏",
        targetPinyin = "pòhuài",
        targetTranslation = "merusak, menghancurkan",
        correctAnswer = "merusak, menghancurkan",
        audioToSpeak = "破坏",
        pictureOptions = listOf(
            PictureOption("u140_s2_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u140_s2_p2_q3_pc1_opt3", "merusak, menghancurkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u140_s2_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u140_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s2_p2_m3_1", "破坏", "pòhuài", "merusak, menghancurkan"),
            MatchPairItem("u140_s2_p2_m3_2", "损害", "sǔnhài", "merusak, merugikan"),
            MatchPairItem("u140_s2_p2_m3_3", "迅速", "xùnsù", "cepat, sigap")
        )
    ),

    Exercise(
        id = "u140_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merusak, merugikan",
        sentenceWithBlank = "损害 (________)",
        targetHanzi = "损害",
        targetPinyin = "sǔnhài",
        correctAnswer = "sunhai",
        keyboardKeys = listOf("s", "u", "n", "h", "a", "i", "e", "o", "g", "t", "l", "m"),
        audioToSpeak = "损害"
    ),

    Exercise(
        id = "u140_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cepat, sigap",
        sentenceWithBlank = "迅速 (________)",
        targetHanzi = "迅速",
        targetPinyin = "xùnsù",
        correctAnswer = "xunsu",
        keyboardKeys = listOf("x", "u", "n", "s", "a", "e", "i", "o", "g", "h", "t", "l"),
        audioToSpeak = "迅速"
    ),

    Exercise(
        id = "u140_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地震 破坏 了 很多 老 房子。",
        targetPinyin = "Dìzhèn pòhuài le hěnduō lǎo fángzi.",
        targetTranslation = "Gempa bumi merusak banyak rumah tua.",
        correctAnswer = "Gempa bumi merusak banyak rumah tua.",
        audioToSpeak = "地震破坏了很多老房子。",
        options = listOf(
            "Gempa bumi merusak banyak rumah tua.",
            "Merokok akan sangat merusak kesehatan tubuh.",
            "Di depan pintu ada beberapa anak tangga.",
            "Mobil ada di dalam garasi."
        )
    ),

    Exercise(
        id = "u140_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "抽烟 会 严重 损害 身体 健康。",
        targetPinyin = "Chōuyān huì yánzhòng sǔnhài shēntǐ jiànkāng.",
        targetTranslation = "Merokok akan sangat merusak kesehatan tubuh.",
        correctAnswer = "Merokok akan sangat merusak kesehatan tubuh.",
        illustrationRes = 0,
        audioToSpeak = "抽烟会严重损害身体健康。",
        options = listOf(
            "Merokok akan sangat merusak kesehatan tubuh.",
            "Kami menunggu kereta di atas peron.",
            "Ayah memarkir mobil ke dalam garasi.",
            "Hari ini memang turun hujan."
        )
    ),

    Exercise(
        id = "u140_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gempa bumi merusak banyak rumah tua.",
        targetHanzi = "地震 破坏 了 很多 老 房子。",
        targetPinyin = "Dìzhèn pòhuài le hěnduō lǎo fángzi.",
        wordChips = listOf("老:lǎo", "破坏:pòhuài", "房子。:fángzi.", "地震:Dìzhèn", "很多:hěnduō", "了:le"),
        correctAnswer = "地震,破坏,了,很多,老,房子。",
        illustrationRes = 0,
        audioToSpeak = "地震破坏了很多老房子。"
    ),

    Exercise(
        id = "u140_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Merokok akan sangat merusak kesehatan tubuh.",
        targetHanzi = "抽烟 会 严重 损害 身体 健康。",
        targetPinyin = "Chōuyān huì yánzhòng sǔnhài shēntǐ jiànkāng.",
        wordChips = listOf("会:huì", "严重:yánzhòng", "损害:sǔnhài", "健康。:jiànkāng.", "身体:shēntǐ", "抽烟:Chōuyān"),
        correctAnswer = "抽烟,会,严重,损害,身体,健康。",
        audioToSpeak = "抽烟会严重损害身体健康。"
    )
)
