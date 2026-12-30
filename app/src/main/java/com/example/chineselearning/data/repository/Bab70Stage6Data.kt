package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab70Stage6Part1Exercises = listOf(
    Exercise(
        id = "u70_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个故事很感人。",
        targetPinyin = "Zhège gùshi hěn gǎnrén.",
        targetTranslation = "Cerita ini sangat menyentuh hati.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "故事:gùshi", "很:hěn", "感人。:gǎnrén."),
        correctAnswer = "这个,故事,很,感人。",
        audioToSpeak = "这个故事很感人。"
    ),
    Exercise(
        id = "u70_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书值得看。",
        targetPinyin = "Zhèběn shū zhídé kàn.",
        targetTranslation = "Buku ini layak dibaca.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("书:shū", "看。:kàn.", "值得:zhídé", "这本:Zhèběn"),
        correctAnswer = "这本,书,值得,看。",
        audioToSpeak = "这本书值得看。"
    ),
    Exercise(
        id = "u70_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个故事很感人。",
        targetPinyin = "Zhège gùshi hěn gǎnrén.",
        targetTranslation = "Cerita ini sangat menyentuh hati.",
        sentenceWithBlank = "____ 故事 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "感人。:gǎnrén.", "故事:gùshi", "很:hěn"),
        correctAnswer = "这个,感人。",
        audioToSpeak = "这个故事很感人。"
    ),
    Exercise(
        id = "u70_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书值得看。",
        targetPinyin = "Zhèběn shū zhídé kàn.",
        targetTranslation = "Buku ini layak dibaca.",
        sentenceWithBlank = "____ 书 值得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "看。:kàn.", "书:shū", "值得:zhídé"),
        correctAnswer = "这本,看。",
        audioToSpeak = "这本书值得看。"
    ),
    Exercise(
        id = "u70_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感人",
        targetPinyin = "gǎnrén",
        targetTranslation = "Menyentuh hati",
        correctAnswer = "Menyentuh hati",
        audioToSpeak = "感人",
        pictureOptions = listOf(
            PictureOption("u70_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u70_s6_p1_opt1_1", "Menyentuh hati", "", R.drawable.art_rel_care, true),
            PictureOption("u70_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u70_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u70_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人生",
        targetPinyin = "rénshēng",
        targetTranslation = "Kehidupan manusia",
        correctAnswer = "Kehidupan manusia",
        audioToSpeak = "人生",
        pictureOptions = listOf(
            PictureOption("u70_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u70_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u70_s6_p1_opt2_1", "Kehidupan manusia", "", R.drawable.art_person_murid, true),
            PictureOption("u70_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u70_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "值得",
        targetPinyin = "zhídé",
        targetTranslation = "Layak / pantas",
        correctAnswer = "Layak / pantas",
        audioToSpeak = "值得",
        pictureOptions = listOf(
            PictureOption("u70_s6_p1_q3_pc1_opt2", "Layak / pantas", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u70_s6_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u70_s6_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u70_s6_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u70_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s6_p1_m3_1", "感人", "gǎnrén", "Menyentuh hati"),
            MatchPairItem("u70_s6_p1_m3_2", "人生", "rénshēng", "Kehidupan manusia"),
            MatchPairItem("u70_s6_p1_m3_3", "值得", "zhídé", "Layak / pantas")
        )
    ),

    Exercise(
        id = "u70_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyentuh hati",
        sentenceWithBlank = "感人 (________)",
        targetHanzi = "感人",
        targetPinyin = "gǎnrén",
        correctAnswer = "ganren",
        keyboardKeys = listOf("g", "a", "n", "r", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感人"
    ),

    Exercise(
        id = "u70_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kehidupan manusia",
        sentenceWithBlank = "人生 (________)",
        targetHanzi = "人生",
        targetPinyin = "rénshēng",
        correctAnswer = "rensheng",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "g", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "人生"
    ),

    Exercise(
        id = "u70_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 故事 很 感人。",
        targetPinyin = "Zhège gùshi hěn gǎnrén.",
        targetTranslation = "Cerita ini sangat menyentuh hati.",
        correctAnswer = "Cerita ini sangat menyentuh hati.",
        audioToSpeak = "这个故事很感人。",
        options = listOf(
            "Cerita ini sangat menyentuh hati.",
            "Kita pergi makan ke kantin.",
            "Para pekerja pabrik bekerja sangat keras.",
            "Makanan di kantin sekolah sangat enak."
        )
    ),

    Exercise(
        id = "u70_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本 书 值得 看。",
        targetPinyin = "Zhèběn shū zhídé kàn.",
        targetTranslation = "Buku ini layak dibaca.",
        correctAnswer = "Buku ini layak dibaca.",
        illustrationRes = 0,
        audioToSpeak = "这本书值得看。",
        options = listOf(
            "Buku ini layak dibaca.",
            "Cerita ini sangat menyentuh hati.",
            "Kehidupan setiap orang berbeda-beda.",
            "Tempat ini sangat layak untuk dikunjungi."
        )
    ),

    Exercise(
        id = "u70_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cerita ini sangat menyentuh hati.",
        targetHanzi = "这个 故事 很 感人。",
        targetPinyin = "Zhège gùshi hěn gǎnrén.",
        wordChips = listOf("这个:Zhège", "故事:gùshi", "很:hěn", "感人。:gǎnrén."),
        correctAnswer = "这个,故事,很,感人。",
        illustrationRes = 0,
        audioToSpeak = "这个故事很感人。"
    ),

    Exercise(
        id = "u70_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini layak dibaca.",
        targetHanzi = "这本 书 值得 看。",
        targetPinyin = "Zhèběn shū zhídé kàn.",
        wordChips = listOf("书:shū", "看。:kàn.", "值得:zhídé", "这本:Zhèběn"),
        correctAnswer = "这本,书,值得,看。",
        audioToSpeak = "这本书值得看。"
    )
)

val bab70Stage6Part2Exercises = listOf(
    Exercise(
        id = "u70_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人生",
        targetPinyin = "rénshēng",
        targetTranslation = "Kehidupan manusia",
        correctAnswer = "Kehidupan manusia",
        audioToSpeak = "人生",
        pictureOptions = listOf(
            PictureOption("u70_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u70_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u70_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u70_s6_p2_opt1_1", "Kehidupan manusia", "", R.drawable.art_person_murid, true)
        )
    ),

    Exercise(
        id = "u70_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "值得",
        targetPinyin = "zhídé",
        targetTranslation = "Layak / pantas",
        correctAnswer = "Layak / pantas",
        audioToSpeak = "值得",
        pictureOptions = listOf(
            PictureOption("u70_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u70_s6_p2_opt2_1", "Layak / pantas", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u70_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u70_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u70_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感人",
        targetPinyin = "gǎnrén",
        targetTranslation = "Menyentuh hati",
        correctAnswer = "Menyentuh hati",
        audioToSpeak = "感人",
        pictureOptions = listOf(
            PictureOption("u70_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u70_s6_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u70_s6_p2_q3_pc1_opt4", "Menyentuh hati", "", R.drawable.art_rel_care, true),
            PictureOption("u70_s6_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u70_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s6_p2_m3_1", "感人", "gǎnrén", "Menyentuh hati"),
            MatchPairItem("u70_s6_p2_m3_2", "人生", "rénshēng", "Kehidupan manusia"),
            MatchPairItem("u70_s6_p2_m3_3", "值得", "zhídé", "Layak / pantas")
        )
    ),

    Exercise(
        id = "u70_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kehidupan manusia",
        sentenceWithBlank = "人生 (________)",
        targetHanzi = "人生",
        targetPinyin = "rénshēng",
        correctAnswer = "rensheng",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "g", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "人生"
    ),

    Exercise(
        id = "u70_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Layak / pantas",
        sentenceWithBlank = "值得 (________)",
        targetHanzi = "值得",
        targetPinyin = "zhídé",
        correctAnswer = "zhide",
        keyboardKeys = listOf("z", "h", "i", "d", "e", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "值得"
    ),

    Exercise(
        id = "u70_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 人的 人生 都 不 一样。",
        targetPinyin = "Měigè rénde rénshēng dōu bù yīyàng.",
        targetTranslation = "Kehidupan setiap orang berbeda-beda.",
        correctAnswer = "Kehidupan setiap orang berbeda-beda.",
        audioToSpeak = "每个人的人生都不一样。",
        options = listOf(
            "Kehidupan setiap orang berbeda-beda.",
            "Para pekerja pabrik bekerja sangat keras.",
            "Makanan di kantin sekolah sangat enak.",
            "Di toko ada banyak pelanggan."
        )
    ),

    Exercise(
        id = "u70_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 地方 很 值得 去 看看。",
        targetPinyin = "Zhège dìfang hěn zhídé qù kànkan.",
        targetTranslation = "Tempat ini sangat layak untuk dikunjungi.",
        correctAnswer = "Tempat ini sangat layak untuk dikunjungi.",
        illustrationRes = 0,
        audioToSpeak = "这个地方很值得去看看。",
        options = listOf(
            "Tempat ini sangat layak untuk dikunjungi.",
            "Buku ini layak dibaca.",
            "Kehidupan setiap orang berbeda-beda.",
            "Kita pergi naik bus besar."
        )
    ),

    Exercise(
        id = "u70_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kehidupan setiap orang berbeda-beda.",
        targetHanzi = "每个 人的 人生 都 不 一样。",
        targetPinyin = "Měigè rénde rénshēng dōu bù yīyàng.",
        wordChips = listOf("一样。:yīyàng.", "人生:rénshēng", "都:dōu", "不:bù", "每个:Měigè", "人的:rénde"),
        correctAnswer = "每个,人的,人生,都,不,一样。",
        illustrationRes = 0,
        audioToSpeak = "每个人的人生都不一样。"
    ),

    Exercise(
        id = "u70_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tempat ini sangat layak untuk dikunjungi.",
        targetHanzi = "这个 地方 很 值得 去 看看。",
        targetPinyin = "Zhège dìfang hěn zhídé qù kànkan.",
        wordChips = listOf("值得:zhídé", "这个:Zhège", "看看。:kànkan.", "地方:dìfang", "去:qù", "很:hěn"),
        correctAnswer = "这个,地方,很,值得,去,看看。",
        audioToSpeak = "这个地方很值得去看看。"
    )
)
