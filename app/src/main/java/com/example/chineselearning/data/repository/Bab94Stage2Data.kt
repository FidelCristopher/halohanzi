package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage2Part1Exercises = listOf(
    Exercise(
        id = "u94_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天要降温了。",
        targetPinyin = "Míngtiān yào jiàngwēn le.",
        targetTranslation = "Besok suhu akan turun.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "要:yào", "明天:Míngtiān", "降温:jiàngwēn"),
        correctAnswer = "明天,要,降温,了。",
        audioToSpeak = "明天要降温了。"
    ),
    Exercise(
        id = "u94_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天经常有高温。",
        targetPinyin = "Xiàtiān jīngcháng yǒu gāowēn.",
        targetTranslation = "Musim panas sering bersuhu tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("夏天:Xiàtiān", "高温。:gāowēn.", "有:yǒu", "经常:jīngcháng"),
        correctAnswer = "夏天,经常,有,高温。",
        audioToSpeak = "夏天经常有高温。"
    ),
    Exercise(
        id = "u94_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天要降温了。",
        targetPinyin = "Míngtiān yào jiàngwēn le.",
        targetTranslation = "Besok suhu akan turun.",
        sentenceWithBlank = "____ 要 降温 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "了。:le.", "要:yào", "降温:jiàngwēn"),
        correctAnswer = "明天,了。",
        audioToSpeak = "明天要降温了。"
    ),
    Exercise(
        id = "u94_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天经常有高温。",
        targetPinyin = "Xiàtiān jīngcháng yǒu gāowēn.",
        targetTranslation = "Musim panas sering bersuhu tinggi.",
        sentenceWithBlank = "____ 经常 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "高温。:gāowēn.", "有:yǒu", "经常:jīngcháng"),
        correctAnswer = "夏天,高温。",
        audioToSpeak = "夏天经常有高温。"
    ),
    Exercise(
        id = "u94_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高温",
        targetPinyin = "gāowēn",
        targetTranslation = "Suhu tinggi",
        correctAnswer = "Suhu tinggi",
        audioToSpeak = "高温",
        pictureOptions = listOf(
            PictureOption("u94_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u94_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u94_s2_p1_opt1_1", "Suhu tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u94_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u94_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低温",
        targetPinyin = "dīwēn",
        targetTranslation = "Suhu rendah",
        correctAnswer = "Suhu rendah",
        audioToSpeak = "低温",
        pictureOptions = listOf(
            PictureOption("u94_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u94_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u94_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u94_s2_p1_opt2_1", "Suhu rendah", "", R.drawable.art_pos_down, true)
        )
    ),

    Exercise(
        id = "u94_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降温",
        targetPinyin = "jiàngwēn",
        targetTranslation = "Penurunan suhu / mendingin",
        correctAnswer = "Penurunan suhu / mendingin",
        audioToSpeak = "降温",
        pictureOptions = listOf(
            PictureOption("u94_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u94_s2_p1_q3_pc1_opt2", "Penurunan suhu / mendingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u94_s2_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u94_s2_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u94_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s2_p1_m3_1", "高温", "gāowēn", "Suhu tinggi"),
            MatchPairItem("u94_s2_p1_m3_2", "低温", "dīwēn", "Suhu rendah"),
            MatchPairItem("u94_s2_p1_m3_3", "降温", "jiàngwēn", "Penurunan suhu / mendingin")
        )
    ),

    Exercise(
        id = "u94_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suhu tinggi",
        sentenceWithBlank = "高温 (________)",
        targetHanzi = "高温",
        targetPinyin = "gāowēn",
        correctAnswer = "gaowen",
        keyboardKeys = listOf("g", "a", "o", "w", "e", "n", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "高温"
    ),

    Exercise(
        id = "u94_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suhu rendah",
        sentenceWithBlank = "低温 (________)",
        targetHanzi = "低温",
        targetPinyin = "dīwēn",
        correctAnswer = "diwen",
        keyboardKeys = listOf("d", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "低温"
    ),

    Exercise(
        id = "u94_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 要 降温 了。",
        targetPinyin = "Míngtiān yào jiàngwēn le.",
        targetTranslation = "Besok suhu akan turun.",
        correctAnswer = "Besok suhu akan turun.",
        audioToSpeak = "明天要降温了。",
        options = listOf(
            "Besok suhu akan turun.",
            "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju.",
            "Setelah hujan turun, cuaca menjadi lebih dingin.",
            "Iklim di sini sangat bagus."
        )
    ),

    Exercise(
        id = "u94_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏天 经常 有 高温。",
        targetPinyin = "Xiàtiān jīngcháng yǒu gāowēn.",
        targetTranslation = "Musim panas sering bersuhu tinggi.",
        correctAnswer = "Musim panas sering bersuhu tinggi.",
        illustrationRes = 0,
        audioToSpeak = "夏天经常有高温。",
        options = listOf(
            "Musim panas sering bersuhu tinggi.",
            "Tehnya sudah dingin.",
            "Musim dingin di wilayah utara sangat dingin.",
            "Angin malam hari agak sejuk."
        )
    ),

    Exercise(
        id = "u94_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok suhu akan turun.",
        targetHanzi = "明天 要 降温 了。",
        targetPinyin = "Míngtiān yào jiàngwēn le.",
        wordChips = listOf("了。:le.", "要:yào", "明天:Míngtiān", "降温:jiàngwēn"),
        correctAnswer = "明天,要,降温,了。",
        illustrationRes = 0,
        audioToSpeak = "明天要降温了。"
    ),

    Exercise(
        id = "u94_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas sering bersuhu tinggi.",
        targetHanzi = "夏天 经常 有 高温。",
        targetPinyin = "Xiàtiān jīngcháng yǒu gāowēn.",
        wordChips = listOf("夏天:Xiàtiān", "高温。:gāowēn.", "有:yǒu", "经常:jīngcháng"),
        correctAnswer = "夏天,经常,有,高温。",
        audioToSpeak = "夏天经常有高温。"
    )
)

val bab94Stage2Part2Exercises = listOf(
    Exercise(
        id = "u94_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低温",
        targetPinyin = "dīwēn",
        targetTranslation = "Suhu rendah",
        correctAnswer = "Suhu rendah",
        audioToSpeak = "低温",
        pictureOptions = listOf(
            PictureOption("u94_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u94_s2_p2_opt1_1", "Suhu rendah", "", R.drawable.art_pos_down, true),
            PictureOption("u94_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u94_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u94_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降温",
        targetPinyin = "jiàngwēn",
        targetTranslation = "Penurunan suhu / mendingin",
        correctAnswer = "Penurunan suhu / mendingin",
        audioToSpeak = "降温",
        pictureOptions = listOf(
            PictureOption("u94_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u94_s2_p2_opt2_1", "Penurunan suhu / mendingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u94_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u94_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u94_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高温",
        targetPinyin = "gāowēn",
        targetTranslation = "Suhu tinggi",
        correctAnswer = "Suhu tinggi",
        audioToSpeak = "高温",
        pictureOptions = listOf(
            PictureOption("u94_s2_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u94_s2_p2_q3_pc1_opt1", "Suhu tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u94_s2_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u94_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u94_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s2_p2_m3_1", "高温", "gāowēn", "Suhu tinggi"),
            MatchPairItem("u94_s2_p2_m3_2", "低温", "dīwēn", "Suhu rendah"),
            MatchPairItem("u94_s2_p2_m3_3", "降温", "jiàngwēn", "Penurunan suhu / mendingin")
        )
    ),

    Exercise(
        id = "u94_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suhu rendah",
        sentenceWithBlank = "低温 (________)",
        targetHanzi = "低温",
        targetPinyin = "dīwēn",
        correctAnswer = "diwen",
        keyboardKeys = listOf("d", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "低温"
    ),

    Exercise(
        id = "u94_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penurunan suhu / mendingin",
        sentenceWithBlank = "降温 (________)",
        targetHanzi = "降温",
        targetPinyin = "jiàngwēn",
        correctAnswer = "jiangwen",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "w", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "降温"
    ),

    Exercise(
        id = "u94_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 低温 要 多 穿 衣服。",
        targetPinyin = "Dōngtiān dīwēn yào duō chuān yīfu.",
        targetTranslation = "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju.",
        correctAnswer = "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju.",
        audioToSpeak = "冬天低温要多穿衣服。",
        options = listOf(
            "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju.",
            "Setelah hujan turun, cuaca menjadi lebih dingin.",
            "Iklim di sini sangat bagus.",
            "Tehnya sudah dingin."
        )
    ),

    Exercise(
        id = "u94_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下 雨 以后 天气 降温 了。",
        targetPinyin = "Xià yǔ yǐhòu tiānqì jiàngwēn le.",
        targetTranslation = "Setelah hujan turun, cuaca menjadi lebih dingin.",
        correctAnswer = "Setelah hujan turun, cuaca menjadi lebih dingin.",
        illustrationRes = 0,
        audioToSpeak = "下雨以后天气降温了。",
        options = listOf(
            "Setelah hujan turun, cuaca menjadi lebih dingin.",
            "Musim dingin di wilayah utara sangat dingin.",
            "Angin malam hari agak sejuk.",
            "Di langit ada banyak awan putih."
        )
    ),

    Exercise(
        id = "u94_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju.",
        targetHanzi = "冬天 低温 要 多 穿 衣服。",
        targetPinyin = "Dōngtiān dīwēn yào duō chuān yīfu.",
        wordChips = listOf("穿:chuān", "低温:dīwēn", "冬天:Dōngtiān", "衣服。:yīfu.", "多:duō", "要:yào"),
        correctAnswer = "冬天,低温,要,多,穿,衣服。",
        illustrationRes = 0,
        audioToSpeak = "冬天低温要多穿衣服。"
    ),

    Exercise(
        id = "u94_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah hujan turun, cuaca menjadi lebih dingin.",
        targetHanzi = "下 雨 以后 天气 降温 了。",
        targetPinyin = "Xià yǔ yǐhòu tiānqì jiàngwēn le.",
        wordChips = listOf("降温:jiàngwēn", "以后:yǐhòu", "了。:le.", "天气:tiānqì", "雨:yǔ", "下:Xià"),
        correctAnswer = "下,雨,以后,天气,降温,了。",
        audioToSpeak = "下雨以后天气降温了。"
    )
)
