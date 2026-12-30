package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage3Part1Exercises = listOf(
    Exercise(
        id = "u86_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他一直在咳嗽。",
        targetPinyin = "Tā yìzhí zài késou.",
        targetTranslation = "Dia terus-menerus batuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一直:yìzhí", "他:Tā", "咳嗽。:késou.", "在:zài"),
        correctAnswer = "他,一直,在,咳嗽。",
        audioToSpeak = "他一直在咳嗽。"
    ),
    Exercise(
        id = "u86_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "深吸一口气。",
        targetPinyin = "Shēn xī yì kǒu qì.",
        targetTranslation = "Tarik napas dalam-dalam.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一:yì", "吸:xī", "深:Shēn", "气。:qì.", "口:kǒu"),
        correctAnswer = "深,吸,一,口,气。",
        audioToSpeak = "深吸一口气。"
    ),
    Exercise(
        id = "u86_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他一直在咳嗽。",
        targetPinyin = "Tā yìzhí zài késou.",
        targetTranslation = "Dia terus-menerus batuk.",
        sentenceWithBlank = "____ 一直 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "咳嗽。:késou.", "一直:yìzhí", "在:zài"),
        correctAnswer = "他,咳嗽。",
        audioToSpeak = "他一直在咳嗽。"
    ),
    Exercise(
        id = "u86_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "深吸一口气。",
        targetPinyin = "Shēn xī yì kǒu qì.",
        targetTranslation = "Tarik napas dalam-dalam.",
        sentenceWithBlank = "____ 吸 一 口 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("深:Shēn", "气。:qì.", "一:yì", "吸:xī"),
        correctAnswer = "深,气。",
        audioToSpeak = "深吸一口气。"
    ),
    Exercise(
        id = "u86_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咳",
        targetPinyin = "ké",
        targetTranslation = "Batuk",
        correctAnswer = "Batuk",
        audioToSpeak = "咳",
        pictureOptions = listOf(
            PictureOption("u86_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u86_s3_p1_opt1_1", "Batuk", "", R.drawable.art_med_headache, true),
            PictureOption("u86_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u86_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u86_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咳嗽",
        targetPinyin = "késou",
        targetTranslation = "Batuk-batuk",
        correctAnswer = "Batuk-batuk",
        audioToSpeak = "咳嗽",
        pictureOptions = listOf(
            PictureOption("u86_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u86_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u86_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u86_s3_p1_opt2_1", "Batuk-batuk", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u86_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸",
        targetPinyin = "xī",
        targetTranslation = "Menghirup",
        correctAnswer = "Menghirup",
        audioToSpeak = "吸",
        pictureOptions = listOf(
            PictureOption("u86_s3_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u86_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u86_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u86_s3_p1_q3_pc1_opt2", "Menghirup", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u86_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s3_p1_m3_1", "咳", "ké", "Batuk"),
            MatchPairItem("u86_s3_p1_m3_2", "咳嗽", "késou", "Batuk-batuk"),
            MatchPairItem("u86_s3_p1_m3_3", "吸", "xī", "Menghirup")
        )
    ),

    Exercise(
        id = "u86_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Batuk",
        sentenceWithBlank = "咳 (________)",
        targetHanzi = "咳",
        targetPinyin = "ké",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "咳"
    ),

    Exercise(
        id = "u86_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Batuk-batuk",
        sentenceWithBlank = "咳嗽 (________)",
        targetHanzi = "咳嗽",
        targetPinyin = "késou",
        correctAnswer = "kesou",
        keyboardKeys = listOf("k", "e", "s", "o", "u", "a", "i", "n", "g", "h", "t", "l"),
        audioToSpeak = "咳嗽"
    ),

    Exercise(
        id = "u86_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 一直 在 咳嗽。",
        targetPinyin = "Tā yìzhí zài késou.",
        targetTranslation = "Dia terus-menerus batuk.",
        correctAnswer = "Dia terus-menerus batuk.",
        audioToSpeak = "他一直在咳嗽。",
        options = listOf(
            "Dia terus-menerus batuk.",
            "Banyak minum air baik untuk kulit.",
            "Tarik napas dalam-dalam.",
            "Kakak masuk angin, batuknya sangat parah."
        )
    ),

    Exercise(
        id = "u86_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "深 吸 一 口 气。",
        targetPinyin = "Shēn xī yì kǒu qì.",
        targetTranslation = "Tarik napas dalam-dalam.",
        correctAnswer = "Tarik napas dalam-dalam.",
        illustrationRes = 0,
        audioToSpeak = "深吸一口气。",
        options = listOf(
            "Tarik napas dalam-dalam.",
            "Kakinya terluka.",
            "Kepala saya sangat sakit.",
            "Tanganmu berdarah!"
        )
    ),

    Exercise(
        id = "u86_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia terus-menerus batuk.",
        targetHanzi = "他 一直 在 咳嗽。",
        targetPinyin = "Tā yìzhí zài késou.",
        wordChips = listOf("一直:yìzhí", "他:Tā", "咳嗽。:késou.", "在:zài"),
        correctAnswer = "他,一直,在,咳嗽。",
        illustrationRes = 0,
        audioToSpeak = "他一直在咳嗽。"
    ),

    Exercise(
        id = "u86_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tarik napas dalam-dalam.",
        targetHanzi = "深 吸 一 口 气。",
        targetPinyin = "Shēn xī yì kǒu qì.",
        wordChips = listOf("一:yì", "吸:xī", "深:Shēn", "气。:qì.", "口:kǒu"),
        correctAnswer = "深,吸,一,口,气。",
        audioToSpeak = "深吸一口气。"
    )
)

val bab86Stage3Part2Exercises = listOf(
    Exercise(
        id = "u86_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咳嗽",
        targetPinyin = "késou",
        targetTranslation = "Batuk-batuk",
        correctAnswer = "Batuk-batuk",
        audioToSpeak = "咳嗽",
        pictureOptions = listOf(
            PictureOption("u86_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u86_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u86_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u86_s3_p2_opt1_1", "Batuk-batuk", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u86_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸",
        targetPinyin = "xī",
        targetTranslation = "Menghirup",
        correctAnswer = "Menghirup",
        audioToSpeak = "吸",
        pictureOptions = listOf(
            PictureOption("u86_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u86_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u86_s3_p2_opt2_1", "Menghirup", "", R.drawable.art_hobby_painting, true),
            PictureOption("u86_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u86_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咳",
        targetPinyin = "ké",
        targetTranslation = "Batuk",
        correctAnswer = "Batuk",
        audioToSpeak = "咳",
        pictureOptions = listOf(
            PictureOption("u86_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u86_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u86_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u86_s3_p2_q3_pc1_opt1", "Batuk", "", R.drawable.art_med_headache, true)
        )
    ),
    Exercise(
        id = "u86_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s3_p2_m3_1", "咳", "ké", "Batuk"),
            MatchPairItem("u86_s3_p2_m3_2", "咳嗽", "késou", "Batuk-batuk"),
            MatchPairItem("u86_s3_p2_m3_3", "吸", "xī", "Menghirup")
        )
    ),

    Exercise(
        id = "u86_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Batuk-batuk",
        sentenceWithBlank = "咳嗽 (________)",
        targetHanzi = "咳嗽",
        targetPinyin = "késou",
        correctAnswer = "kesou",
        keyboardKeys = listOf("k", "e", "s", "o", "u", "a", "i", "n", "g", "h", "t", "l"),
        audioToSpeak = "咳嗽"
    ),

    Exercise(
        id = "u86_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghirup",
        sentenceWithBlank = "吸 (________)",
        targetHanzi = "吸",
        targetPinyin = "xī",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "吸"
    ),

    Exercise(
        id = "u86_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 感冒， 咳 得 很 厉害。",
        targetPinyin = "Gēge gǎnmào, ké de hěn lìhai.",
        targetTranslation = "Kakak masuk angin, batuknya sangat parah.",
        correctAnswer = "Kakak masuk angin, batuknya sangat parah.",
        audioToSpeak = "哥哥感冒，咳得很厉害。",
        options = listOf(
            "Kakak masuk angin, batuknya sangat parah.",
            "Dia terus-menerus batuk.",
            "Tarik napas dalam-dalam.",
            "Kamu batuk, cepat minum air hangat."
        )
    ),

    Exercise(
        id = "u86_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 咳嗽 了， 快 喝 热水。",
        targetPinyin = "Nǐ késou le, kuài hē rèshuǐ.",
        targetTranslation = "Kamu batuk, cepat minum air hangat.",
        correctAnswer = "Kamu batuk, cepat minum air hangat.",
        illustrationRes = 0,
        audioToSpeak = "你咳嗽了，快喝热水。",
        options = listOf(
            "Kamu batuk, cepat minum air hangat.",
            "Kepala saya sangat sakit.",
            "Tanganmu berdarah!",
            "Saat bermain bola hati-hati jangan sampai cedera."
        )
    ),

    Exercise(
        id = "u86_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak masuk angin, batuknya sangat parah.",
        targetHanzi = "哥哥 感冒， 咳 得 很 厉害。",
        targetPinyin = "Gēge gǎnmào, ké de hěn lìhai.",
        wordChips = listOf("哥哥:Gēge", "厉害。:lìhai.", "得:de", "很:hěn", "感冒，:gǎnmào,", "咳:ké"),
        correctAnswer = "哥哥,感冒，,咳,得,很,厉害。",
        illustrationRes = 0,
        audioToSpeak = "哥哥感冒，咳得很厉害。"
    ),

    Exercise(
        id = "u86_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu batuk, cepat minum air hangat.",
        targetHanzi = "你 咳嗽 了， 快 喝 热水。",
        targetPinyin = "Nǐ késou le, kuài hē rèshuǐ.",
        wordChips = listOf("了，:le,", "热水。:rèshuǐ.", "喝:hē", "你:Nǐ", "咳嗽:késou", "快:kuài"),
        correctAnswer = "你,咳嗽,了，,快,喝,热水。",
        audioToSpeak = "你咳嗽了，快喝热水。"
    )
)
