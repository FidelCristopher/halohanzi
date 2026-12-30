package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab135Stage6Part1Exercises = listOf(
    Exercise(
        id = "u135_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小狗摇着尾巴。",
        targetPinyin = "Xiǎogǒu yáozhe wěiba.",
        targetTranslation = "Anjing kecil menggoyangkan ekornya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("小狗:Xiǎogǒu", "摇着:yáozhe", "尾巴。:wěiba."),
        correctAnswer = "小狗,摇着,尾巴。",
        audioToSpeak = "小狗摇着尾巴。"
    ),
    Exercise(
        id = "u135_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个地方非常神秘。",
        targetPinyin = "Zhègè dìfang fēicháng shénmì.",
        targetTranslation = "Tempat ini sangat misterius.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhègè", "地方:dìfang", "非常:fēicháng", "神秘。:shénmì."),
        correctAnswer = "这个,地方,非常,神秘。",
        audioToSpeak = "这个地方非常神秘。"
    ),
    Exercise(
        id = "u135_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小狗摇着尾巴。",
        targetPinyin = "Xiǎogǒu yáozhe wěiba.",
        targetTranslation = "Anjing kecil menggoyangkan ekornya.",
        sentenceWithBlank = "____ 摇着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小狗:Xiǎogǒu", "尾巴。:wěiba.", "摇着:yáozhe", "这个:Zhègè"),
        correctAnswer = "小狗,尾巴。",
        audioToSpeak = "小狗摇着尾巴。"
    ),
    Exercise(
        id = "u135_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个地方非常神秘。",
        targetPinyin = "Zhègè dìfang fēicháng shénmì.",
        targetTranslation = "Tempat ini sangat misterius.",
        sentenceWithBlank = "____ 地方 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhègè", "神秘。:shénmì.", "地方:dìfang", "非常:fēicháng"),
        correctAnswer = "这个,神秘。",
        audioToSpeak = "这个地方非常神秘。"
    ),
    Exercise(
        id = "u135_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神话",
        targetPinyin = "shénhuà",
        targetTranslation = "mitos, legenda",
        correctAnswer = "mitos, legenda",
        audioToSpeak = "神话",
        pictureOptions = listOf(
            PictureOption("u135_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s6_p1_opt1_1", "mitos, legenda", "", R.drawable.art_food_noodles, true),
            PictureOption("u135_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u135_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u135_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神秘",
        targetPinyin = "shénmì",
        targetTranslation = "misterius",
        correctAnswer = "misterius",
        audioToSpeak = "神秘",
        pictureOptions = listOf(
            PictureOption("u135_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u135_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s6_p1_opt2_1", "misterius", "", R.drawable.art_food_noodles, true),
            PictureOption("u135_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u135_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尾巴",
        targetPinyin = "wěiba",
        targetTranslation = "ekor",
        correctAnswer = "ekor",
        audioToSpeak = "尾巴",
        pictureOptions = listOf(
            PictureOption("u135_s6_p1_q3_pc1_opt4", "ekor", "", R.drawable.art_rel_couple, true),
            PictureOption("u135_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u135_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u135_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u135_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s6_p1_m3_1", "神话", "shénhuà", "mitos, legenda"),
            MatchPairItem("u135_s6_p1_m3_2", "神秘", "shénmì", "misterius"),
            MatchPairItem("u135_s6_p1_m3_3", "尾巴", "wěiba", "ekor")
        )
    ),

    Exercise(
        id = "u135_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mitos, legenda",
        sentenceWithBlank = "神话 (________)",
        targetHanzi = "神话",
        targetPinyin = "shénhuà",
        correctAnswer = "shenhua",
        keyboardKeys = listOf("s", "h", "e", "n", "u", "a", "i", "o", "g", "t", "l", "m"),
        audioToSpeak = "神话"
    ),

    Exercise(
        id = "u135_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "misterius",
        sentenceWithBlank = "神秘 (________)",
        targetHanzi = "神秘",
        targetPinyin = "shénmì",
        correctAnswer = "shenmi",
        keyboardKeys = listOf("s", "h", "e", "n", "m", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "神秘"
    ),

    Exercise(
        id = "u135_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小狗 摇着 尾巴。",
        targetPinyin = "Xiǎogǒu yáozhe wěiba.",
        targetTranslation = "Anjing kecil menggoyangkan ekornya.",
        correctAnswer = "Anjing kecil menggoyangkan ekornya.",
        audioToSpeak = "小狗摇着尾巴。",
        options = listOf(
            "Anjing kecil menggoyangkan ekornya.",
            "Tolong jelaskan lebih spesifik.",
            "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari.",
            "Kita perlu menyusun rencana istirahat yang spesifik."
        )
    ),

    Exercise(
        id = "u135_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 地方 非常 神秘。",
        targetPinyin = "Zhègè dìfang fēicháng shénmì.",
        targetTranslation = "Tempat ini sangat misterius.",
        correctAnswer = "Tempat ini sangat misterius.",
        illustrationRes = 0,
        audioToSpeak = "这个地方非常神秘。",
        options = listOf(
            "Tempat ini sangat misterius.",
            "Anjing kecil menggoyangkan ekornya.",
            "Anak-anak sangat suka mendengar cerita mitos kuno.",
            "Dia tersenyum memberiku sebuah hadiah misterius."
        )
    ),

    Exercise(
        id = "u135_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anjing kecil menggoyangkan ekornya.",
        targetHanzi = "小狗 摇着 尾巴。",
        targetPinyin = "Xiǎogǒu yáozhe wěiba.",
        wordChips = listOf("小狗:Xiǎogǒu", "摇着:yáozhe", "尾巴。:wěiba."),
        correctAnswer = "小狗,摇着,尾巴。",
        illustrationRes = 0,
        audioToSpeak = "小狗摇着尾巴。"
    ),

    Exercise(
        id = "u135_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tempat ini sangat misterius.",
        targetHanzi = "这个 地方 非常 神秘。",
        targetPinyin = "Zhègè dìfang fēicháng shénmì.",
        wordChips = listOf("这个:Zhègè", "地方:dìfang", "非常:fēicháng", "神秘。:shénmì."),
        correctAnswer = "这个,地方,非常,神秘。",
        audioToSpeak = "这个地方非常神秘。"
    )
)

val bab135Stage6Part2Exercises = listOf(
    Exercise(
        id = "u135_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神秘",
        targetPinyin = "shénmì",
        targetTranslation = "misterius",
        correctAnswer = "misterius",
        audioToSpeak = "神秘",
        pictureOptions = listOf(
            PictureOption("u135_s6_p2_opt1_1", "misterius", "", R.drawable.art_food_noodles, true),
            PictureOption("u135_s6_p2_opt1_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u135_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尾巴",
        targetPinyin = "wěiba",
        targetTranslation = "ekor",
        correctAnswer = "ekor",
        audioToSpeak = "尾巴",
        pictureOptions = listOf(
            PictureOption("u135_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u135_s6_p2_opt2_1", "ekor", "", R.drawable.art_rel_couple, true),
            PictureOption("u135_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u135_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u135_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神话",
        targetPinyin = "shénhuà",
        targetTranslation = "mitos, legenda",
        correctAnswer = "mitos, legenda",
        audioToSpeak = "神话",
        pictureOptions = listOf(
            PictureOption("u135_s6_p2_q3_pc1_opt2", "mitos, legenda", "", R.drawable.art_food_noodles, true),
            PictureOption("u135_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s6_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u135_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u135_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s6_p2_m3_1", "神话", "shénhuà", "mitos, legenda"),
            MatchPairItem("u135_s6_p2_m3_2", "神秘", "shénmì", "misterius"),
            MatchPairItem("u135_s6_p2_m3_3", "尾巴", "wěiba", "ekor")
        )
    ),

    Exercise(
        id = "u135_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "misterius",
        sentenceWithBlank = "神秘 (________)",
        targetHanzi = "神秘",
        targetPinyin = "shénmì",
        correctAnswer = "shenmi",
        keyboardKeys = listOf("s", "h", "e", "n", "m", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "神秘"
    ),

    Exercise(
        id = "u135_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekor",
        sentenceWithBlank = "尾巴 (________)",
        targetHanzi = "尾巴",
        targetPinyin = "wěiba",
        correctAnswer = "weiba",
        keyboardKeys = listOf("w", "e", "i", "b", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "尾巴"
    ),

    Exercise(
        id = "u135_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小朋友 都很 喜欢听 古代 神话 故事。",
        targetPinyin = "Xiǎopéngyou dōuhěn xǐhuantīng gǔdài shénhuà gùshi.",
        targetTranslation = "Anak-anak sangat suka mendengar cerita mitos kuno.",
        correctAnswer = "Anak-anak sangat suka mendengar cerita mitos kuno.",
        audioToSpeak = "小朋友都很喜欢听古代神话故事。",
        options = listOf(
            "Anak-anak sangat suka mendengar cerita mitos kuno.",
            "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari.",
            "Kita perlu menyusun rencana istirahat yang spesifik.",
            "Dia buru-buru berdiri."
        )
    ),

    Exercise(
        id = "u135_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她笑着 给了我 一个 神秘 的 礼物。",
        targetPinyin = "Tāxiàozhe gěilewǒ yígè shénmì de lǐwù.",
        targetTranslation = "Dia tersenyum memberiku sebuah hadiah misterius.",
        correctAnswer = "Dia tersenyum memberiku sebuah hadiah misterius.",
        illustrationRes = 0,
        audioToSpeak = "她笑着给了我一个神秘的礼物。",
        options = listOf(
            "Dia tersenyum memberiku sebuah hadiah misterius.",
            "Tempat ini sangat misterius.",
            "Anak-anak sangat suka mendengar cerita mitos kuno.",
            "Saya ingin berwisata ke Afrika."
        )
    ),

    Exercise(
        id = "u135_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak sangat suka mendengar cerita mitos kuno.",
        targetHanzi = "小朋友 都很 喜欢听 古代 神话 故事。",
        targetPinyin = "Xiǎopéngyou dōuhěn xǐhuantīng gǔdài shénhuà gùshi.",
        wordChips = listOf("喜欢听:xǐhuantīng", "都很:dōuhěn", "小朋友:Xiǎopéngyou", "故事。:gùshi.", "古代:gǔdài", "神话:shénhuà"),
        correctAnswer = "小朋友,都很,喜欢听,古代,神话,故事。",
        illustrationRes = 0,
        audioToSpeak = "小朋友都很喜欢听古代神话故事。"
    ),

    Exercise(
        id = "u135_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tersenyum memberiku sebuah hadiah misterius.",
        targetHanzi = "她笑着 给了我 一个 神秘 的 礼物。",
        targetPinyin = "Tāxiàozhe gěilewǒ yígè shénmì de lǐwù.",
        wordChips = listOf("给了我:gěilewǒ", "礼物。:lǐwù.", "她笑着:Tāxiàozhe", "的:de", "神秘:shénmì", "一个:yígè"),
        correctAnswer = "她笑着,给了我,一个,神秘,的,礼物。",
        audioToSpeak = "她笑着给了我一个神秘的礼物。"
    )
)
