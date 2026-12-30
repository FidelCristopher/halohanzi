package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab140Stage5Part1Exercises = listOf(
    Exercise(
        id = "u140_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他依然在工作。",
        targetPinyin = "Tā yīrán zài gōngzuò.",
        targetTranslation = "Dia masih tetap bekerja.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "工作。:gōngzuò.", "依然:yīrán", "他:Tā"),
        correctAnswer = "他,依然,在,工作。",
        audioToSpeak = "他依然在工作。"
    ),
    Exercise(
        id = "u140_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别有消极想法。",
        targetPinyin = "Bié yǒu xiāojí xiǎngfǎ.",
        targetTranslation = "Jangan punya pikiran negatif.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("消极:xiāojí", "想法。:xiǎngfǎ.", "别:Bié", "有:yǒu"),
        correctAnswer = "别,有,消极,想法。",
        audioToSpeak = "别有消极想法。"
    ),
    Exercise(
        id = "u140_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他依然在工作。",
        targetPinyin = "Tā yīrán zài gōngzuò.",
        targetTranslation = "Dia masih tetap bekerja.",
        sentenceWithBlank = "____ 依然 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "工作。:gōngzuò.", "在:zài", "依然:yīrán"),
        correctAnswer = "他,工作。",
        audioToSpeak = "他依然在工作。"
    ),
    Exercise(
        id = "u140_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别有消极想法。",
        targetPinyin = "Bié yǒu xiāojí xiǎngfǎ.",
        targetTranslation = "Jangan punya pikiran negatif.",
        sentenceWithBlank = "____ 有 消极 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "想法。:xiǎngfǎ.", "消极:xiāojí", "有:yǒu"),
        correctAnswer = "别,想法。",
        audioToSpeak = "别有消极想法。"
    ),
    Exercise(
        id = "u140_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显然",
        targetPinyin = "xiǎnrán",
        targetTranslation = "jelas, nyata",
        correctAnswer = "jelas, nyata",
        audioToSpeak = "显然",
        pictureOptions = listOf(
            PictureOption("u140_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u140_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u140_s5_p1_opt1_1", "jelas, nyata", "", R.drawable.art_eval_trophy, true),
            PictureOption("u140_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u140_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依然",
        targetPinyin = "yīrán",
        targetTranslation = "masih tetap",
        correctAnswer = "masih tetap",
        audioToSpeak = "依然",
        pictureOptions = listOf(
            PictureOption("u140_s5_p1_opt2_1", "masih tetap", "", R.drawable.art_etq_bow, true),
            PictureOption("u140_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u140_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u140_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u140_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消极",
        targetPinyin = "xiāojí",
        targetTranslation = "negatif, pesimis",
        correctAnswer = "negatif, pesimis",
        audioToSpeak = "消极",
        pictureOptions = listOf(
            PictureOption("u140_s5_p1_q3_pc1_opt3", "negatif, pesimis", "", R.drawable.art_mod_wrong, true),
            PictureOption("u140_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u140_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u140_s5_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u140_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s5_p1_m3_1", "显然", "xiǎnrán", "jelas, nyata"),
            MatchPairItem("u140_s5_p1_m3_2", "依然", "yīrán", "masih tetap"),
            MatchPairItem("u140_s5_p1_m3_3", "消极", "xiāojí", "negatif, pesimis")
        )
    ),

    Exercise(
        id = "u140_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas, nyata",
        sentenceWithBlank = "显然 (________)",
        targetHanzi = "显然",
        targetPinyin = "xiǎnrán",
        correctAnswer = "xianran",
        keyboardKeys = listOf("x", "i", "a", "n", "r", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "显然"
    ),

    Exercise(
        id = "u140_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masih tetap",
        sentenceWithBlank = "依然 (________)",
        targetHanzi = "依然",
        targetPinyin = "yīrán",
        correctAnswer = "yiran",
        keyboardKeys = listOf("y", "i", "r", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "依然"
    ),

    Exercise(
        id = "u140_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 依然 在 工作。",
        targetPinyin = "Tā yīrán zài gōngzuò.",
        targetTranslation = "Dia masih tetap bekerja.",
        correctAnswer = "Dia masih tetap bekerja.",
        audioToSpeak = "他依然在工作。",
        options = listOf(
            "Dia masih tetap bekerja.",
            "Ayah memarkir mobil ke dalam garasi.",
            "Hari ini memang turun hujan.",
            "Ini hanyalah kebetulan."
        )
    ),

    Exercise(
        id = "u140_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 有 消极 想法。",
        targetPinyin = "Bié yǒu xiāojí xiǎngfǎ.",
        targetTranslation = "Jangan punya pikiran negatif.",
        correctAnswer = "Jangan punya pikiran negatif.",
        illustrationRes = 0,
        audioToSpeak = "别有消极想法。",
        options = listOf(
            "Jangan punya pikiran negatif.",
            "Jelas dia sudah mengetahui hal ini.",
            "Cuaca sangat dingin, semua orang masih tetap gembira.",
            "Dia pergi berwisata sendirian."
        )
    ),

    Exercise(
        id = "u140_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia masih tetap bekerja.",
        targetHanzi = "他 依然 在 工作。",
        targetPinyin = "Tā yīrán zài gōngzuò.",
        wordChips = listOf("在:zài", "工作。:gōngzuò.", "依然:yīrán", "他:Tā"),
        correctAnswer = "他,依然,在,工作。",
        illustrationRes = 0,
        audioToSpeak = "他依然在工作。"
    ),

    Exercise(
        id = "u140_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan punya pikiran negatif.",
        targetHanzi = "别 有 消极 想法。",
        targetPinyin = "Bié yǒu xiāojí xiǎngfǎ.",
        wordChips = listOf("消极:xiāojí", "想法。:xiǎngfǎ.", "别:Bié", "有:yǒu"),
        correctAnswer = "别,有,消极,想法。",
        audioToSpeak = "别有消极想法。"
    )
)

val bab140Stage5Part2Exercises = listOf(
    Exercise(
        id = "u140_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依然",
        targetPinyin = "yīrán",
        targetTranslation = "masih tetap",
        correctAnswer = "masih tetap",
        audioToSpeak = "依然",
        pictureOptions = listOf(
            PictureOption("u140_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u140_s5_p2_opt1_1", "masih tetap", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u140_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u140_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u140_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消极",
        targetPinyin = "xiāojí",
        targetTranslation = "negatif, pesimis",
        correctAnswer = "negatif, pesimis",
        audioToSpeak = "消极",
        pictureOptions = listOf(
            PictureOption("u140_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u140_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u140_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u140_s5_p2_opt2_1", "negatif, pesimis", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u140_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显然",
        targetPinyin = "xiǎnrán",
        targetTranslation = "jelas, nyata",
        correctAnswer = "jelas, nyata",
        audioToSpeak = "显然",
        pictureOptions = listOf(
            PictureOption("u140_s5_p2_q3_pc1_opt2", "jelas, nyata", "", R.drawable.art_eval_trophy, true),
            PictureOption("u140_s5_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u140_s5_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u140_s5_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u140_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s5_p2_m3_1", "显然", "xiǎnrán", "jelas, nyata"),
            MatchPairItem("u140_s5_p2_m3_2", "依然", "yīrán", "masih tetap"),
            MatchPairItem("u140_s5_p2_m3_3", "消极", "xiāojí", "negatif, pesimis")
        )
    ),

    Exercise(
        id = "u140_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masih tetap",
        sentenceWithBlank = "依然 (________)",
        targetHanzi = "依然",
        targetPinyin = "yīrán",
        correctAnswer = "yiran",
        keyboardKeys = listOf("y", "i", "r", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "依然"
    ),

    Exercise(
        id = "u140_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "negatif, pesimis",
        sentenceWithBlank = "消极 (________)",
        targetHanzi = "消极",
        targetPinyin = "xiāojí",
        correctAnswer = "xiaoji",
        keyboardKeys = listOf("x", "i", "a", "o", "j", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "消极"
    ),

    Exercise(
        id = "u140_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "显然 他 已经 知道 这件 事。",
        targetPinyin = "Xiǎnrán tā yǐjīng zhīdào zhèjiàn shì.",
        targetTranslation = "Jelas dia sudah mengetahui hal ini.",
        correctAnswer = "Jelas dia sudah mengetahui hal ini.",
        audioToSpeak = "显然他已经知道这件事。",
        options = listOf(
            "Jelas dia sudah mengetahui hal ini.",
            "Hari ini memang turun hujan.",
            "Ini hanyalah kebetulan.",
            "Dia ternyata melupakan nama saya."
        )
    ),

    Exercise(
        id = "u140_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天气 很 冷 大家 依然 开心。",
        targetPinyin = "Tiānqì hěn lěng dàjiā yīrán kāixīn.",
        targetTranslation = "Cuaca sangat dingin, semua orang masih tetap gembira.",
        correctAnswer = "Cuaca sangat dingin, semua orang masih tetap gembira.",
        illustrationRes = 0,
        audioToSpeak = "天气很冷大家依然开心。",
        options = listOf(
            "Cuaca sangat dingin, semua orang masih tetap gembira.",
            "Jelas dia sudah mengetahui hal ini.",
            "Dia pergi berwisata sendirian.",
            "Pintu akan terbuka secara otomatis."
        )
    ),

    Exercise(
        id = "u140_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jelas dia sudah mengetahui hal ini.",
        targetHanzi = "显然 他 已经 知道 这件 事。",
        targetPinyin = "Xiǎnrán tā yǐjīng zhīdào zhèjiàn shì.",
        wordChips = listOf("这件:zhèjiàn", "显然:Xiǎnrán", "知道:zhīdào", "他:tā", "事。:shì.", "已经:yǐjīng"),
        correctAnswer = "显然,他,已经,知道,这件,事。",
        illustrationRes = 0,
        audioToSpeak = "显然他已经知道这件事。"
    ),

    Exercise(
        id = "u140_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca sangat dingin, semua orang masih tetap gembira.",
        targetHanzi = "天气 很 冷 大家 依然 开心。",
        targetPinyin = "Tiānqì hěn lěng dàjiā yīrán kāixīn.",
        wordChips = listOf("天气:Tiānqì", "大家:dàjiā", "依然:yīrán", "冷:lěng", "开心。:kāixīn.", "很:hěn"),
        correctAnswer = "天气,很,冷,大家,依然,开心。",
        audioToSpeak = "天气很冷大家依然开心。"
    )
)
