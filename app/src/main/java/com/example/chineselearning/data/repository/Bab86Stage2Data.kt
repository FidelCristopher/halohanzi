package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage2Part1Exercises = listOf(
    Exercise(
        id = "u86_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的皮肤很好。",
        targetPinyin = "Tā de pífū hěn hǎo.",
        targetTranslation = "Kulitnya sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好。:hǎo.", "很:hěn", "她:Tā", "的:de", "皮肤:pífū"),
        correctAnswer = "她,的,皮肤,很,好。",
        audioToSpeak = "她的皮肤很好。"
    ),
    Exercise(
        id = "u86_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我全身都很累。",
        targetPinyin = "Wǒ quánshēn dōu hěn lèi.",
        targetTranslation = "Seluruh tubuh saya sangat lelah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "都:dōu", "很:hěn", "全身:quánshēn", "累。:lèi."),
        correctAnswer = "我,全身,都,很,累。",
        audioToSpeak = "我全身都很累。"
    ),
    Exercise(
        id = "u86_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的皮肤很好。",
        targetPinyin = "Tā de pífū hěn hǎo.",
        targetTranslation = "Kulitnya sangat bagus.",
        sentenceWithBlank = "____ 的 皮肤 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "好。:hǎo.", "很:hěn", "的:de"),
        correctAnswer = "她,好。",
        audioToSpeak = "她的皮肤很好。"
    ),
    Exercise(
        id = "u86_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我全身都很累。",
        targetPinyin = "Wǒ quánshēn dōu hěn lèi.",
        targetTranslation = "Seluruh tubuh saya sangat lelah.",
        sentenceWithBlank = "____ 全身 都 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "累。:lèi.", "都:dōu", "很:hěn"),
        correctAnswer = "我,累。",
        audioToSpeak = "我全身都很累。"
    ),
    Exercise(
        id = "u86_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皮肤",
        targetPinyin = "pífū",
        targetTranslation = "Kulit",
        correctAnswer = "Kulit",
        audioToSpeak = "皮肤",
        pictureOptions = listOf(
            PictureOption("u86_s2_p1_opt1_1", "Kulit", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u86_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u86_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u86_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u86_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身",
        targetPinyin = "shēn",
        targetTranslation = "Tubuh / setelan",
        correctAnswer = "Tubuh / setelan",
        audioToSpeak = "身",
        pictureOptions = listOf(
            PictureOption("u86_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u86_s2_p1_opt2_1", "Tubuh / setelan", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u86_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u86_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全身",
        targetPinyin = "quánshēn",
        targetTranslation = "Seluruh tubuh",
        correctAnswer = "Seluruh tubuh",
        audioToSpeak = "全身",
        pictureOptions = listOf(
            PictureOption("u86_s2_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u86_s2_p1_q3_pc1_opt3", "Seluruh tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s2_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u86_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u86_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s2_p1_m3_1", "皮肤", "pífū", "Kulit"),
            MatchPairItem("u86_s2_p1_m3_2", "身", "shēn", "Tubuh / setelan"),
            MatchPairItem("u86_s2_p1_m3_3", "全身", "quánshēn", "Seluruh tubuh")
        )
    ),

    Exercise(
        id = "u86_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kulit",
        sentenceWithBlank = "皮肤 (________)",
        targetHanzi = "皮肤",
        targetPinyin = "pífū",
        correctAnswer = "pifu",
        keyboardKeys = listOf("p", "i", "f", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "皮肤"
    ),

    Exercise(
        id = "u86_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tubuh / setelan",
        sentenceWithBlank = "身 (________)",
        targetHanzi = "身",
        targetPinyin = "shēn",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "身"
    ),

    Exercise(
        id = "u86_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 皮肤 很 好。",
        targetPinyin = "Tā de pífū hěn hǎo.",
        targetTranslation = "Kulitnya sangat bagus.",
        correctAnswer = "Kulitnya sangat bagus.",
        audioToSpeak = "她的皮肤很好。",
        options = listOf(
            "Kulitnya sangat bagus.",
            "Dia memakai satu setelan baju baru.",
            "Banyak minum air baik untuk kulit.",
            "Dia terus-menerus batuk."
        )
    ),

    Exercise(
        id = "u86_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 全身 都 很 累。",
        targetPinyin = "Wǒ quánshēn dōu hěn lèi.",
        targetTranslation = "Seluruh tubuh saya sangat lelah.",
        correctAnswer = "Seluruh tubuh saya sangat lelah.",
        illustrationRes = 0,
        audioToSpeak = "我全身都很累。",
        options = listOf(
            "Seluruh tubuh saya sangat lelah.",
            "Tarik napas dalam-dalam.",
            "Kakak masuk angin, batuknya sangat parah.",
            "Kamu batuk, cepat minum air hangat."
        )
    ),

    Exercise(
        id = "u86_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kulitnya sangat bagus.",
        targetHanzi = "她 的 皮肤 很 好。",
        targetPinyin = "Tā de pífū hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "很:hěn", "她:Tā", "的:de", "皮肤:pífū"),
        correctAnswer = "她,的,皮肤,很,好。",
        illustrationRes = 0,
        audioToSpeak = "她的皮肤很好。"
    ),

    Exercise(
        id = "u86_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh tubuh saya sangat lelah.",
        targetHanzi = "我 全身 都 很 累。",
        targetPinyin = "Wǒ quánshēn dōu hěn lèi.",
        wordChips = listOf("我:Wǒ", "都:dōu", "很:hěn", "全身:quánshēn", "累。:lèi."),
        correctAnswer = "我,全身,都,很,累。",
        audioToSpeak = "我全身都很累。"
    )
)

val bab86Stage2Part2Exercises = listOf(
    Exercise(
        id = "u86_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身",
        targetPinyin = "shēn",
        targetTranslation = "Tubuh / setelan",
        correctAnswer = "Tubuh / setelan",
        audioToSpeak = "身",
        pictureOptions = listOf(
            PictureOption("u86_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u86_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u86_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u86_s2_p2_opt1_1", "Tubuh / setelan", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u86_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全身",
        targetPinyin = "quánshēn",
        targetTranslation = "Seluruh tubuh",
        correctAnswer = "Seluruh tubuh",
        audioToSpeak = "全身",
        pictureOptions = listOf(
            PictureOption("u86_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u86_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u86_s2_p2_opt2_1", "Seluruh tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u86_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皮肤",
        targetPinyin = "pífū",
        targetTranslation = "Kulit",
        correctAnswer = "Kulit",
        audioToSpeak = "皮肤",
        pictureOptions = listOf(
            PictureOption("u86_s2_p2_q3_pc1_opt4", "Kulit", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u86_s2_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u86_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u86_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u86_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s2_p2_m3_1", "皮肤", "pífū", "Kulit"),
            MatchPairItem("u86_s2_p2_m3_2", "身", "shēn", "Tubuh / setelan"),
            MatchPairItem("u86_s2_p2_m3_3", "全身", "quánshēn", "Seluruh tubuh")
        )
    ),

    Exercise(
        id = "u86_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tubuh / setelan",
        sentenceWithBlank = "身 (________)",
        targetHanzi = "身",
        targetPinyin = "shēn",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "身"
    ),

    Exercise(
        id = "u86_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seluruh tubuh",
        sentenceWithBlank = "全身 (________)",
        targetHanzi = "全身",
        targetPinyin = "quánshēn",
        correctAnswer = "quanshen",
        keyboardKeys = listOf("q", "u", "a", "n", "s", "h", "e", "i", "o", "g", "t", "l"),
        audioToSpeak = "全身"
    ),

    Exercise(
        id = "u86_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 穿 了 一身 新 衣服。",
        targetPinyin = "Tā chuān le yìshēn xīn yīfu.",
        targetTranslation = "Dia memakai satu setelan baju baru.",
        correctAnswer = "Dia memakai satu setelan baju baru.",
        audioToSpeak = "他穿了一身新衣服。",
        options = listOf(
            "Dia memakai satu setelan baju baru.",
            "Banyak minum air baik untuk kulit.",
            "Dia terus-menerus batuk.",
            "Tarik napas dalam-dalam."
        )
    ),

    Exercise(
        id = "u86_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 喝 水 对 皮肤 好。",
        targetPinyin = "Duō hē shuǐ duì pífū hǎo.",
        targetTranslation = "Banyak minum air baik untuk kulit.",
        correctAnswer = "Banyak minum air baik untuk kulit.",
        illustrationRes = 0,
        audioToSpeak = "多喝水对皮肤好。",
        options = listOf(
            "Banyak minum air baik untuk kulit.",
            "Kakak masuk angin, batuknya sangat parah.",
            "Kamu batuk, cepat minum air hangat.",
            "Kakinya terluka."
        )
    ),

    Exercise(
        id = "u86_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memakai satu setelan baju baru.",
        targetHanzi = "他 穿 了 一身 新 衣服。",
        targetPinyin = "Tā chuān le yìshēn xīn yīfu.",
        wordChips = listOf("了:le", "穿:chuān", "新:xīn", "衣服。:yīfu.", "一身:yìshēn", "他:Tā"),
        correctAnswer = "他,穿,了,一身,新,衣服。",
        illustrationRes = 0,
        audioToSpeak = "他穿了一身新衣服。"
    ),

    Exercise(
        id = "u86_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak minum air baik untuk kulit.",
        targetHanzi = "多 喝 水 对 皮肤 好。",
        targetPinyin = "Duō hē shuǐ duì pífū hǎo.",
        wordChips = listOf("喝:hē", "水:shuǐ", "皮肤:pífū", "对:duì", "好。:hǎo.", "多:Duō"),
        correctAnswer = "多,喝,水,对,皮肤,好。",
        audioToSpeak = "多喝水对皮肤好。"
    )
)
