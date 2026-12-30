package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage5Part1Exercises = listOf(
    Exercise(
        id = "u181_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是可靠的人。",
        targetPinyin = "Tā shì kěkào de rén.",
        targetTranslation = "Ia adalah orang yang dapat diandalkan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "是:shì", "人。:rén.", "的:de", "可靠:kěkào"),
        correctAnswer = "他,是,可靠,的,人。",
        audioToSpeak = "他是可靠的人。"
    ),
    Exercise(
        id = "u181_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "目标很明确。",
        targetPinyin = "Mùbiāo hěn míngquè.",
        targetTranslation = "Tujuannya sangat jelas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "明确。:míngquè.", "目标:Mùbiāo"),
        correctAnswer = "目标,很,明确。",
        audioToSpeak = "目标很明确。"
    ),
    Exercise(
        id = "u181_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是可靠的人。",
        targetPinyin = "Tā shì kěkào de rén.",
        targetTranslation = "Ia adalah orang yang dapat diandalkan.",
        sentenceWithBlank = "____ 是 可靠 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "人。:rén.", "是:shì", "的:de"),
        correctAnswer = "他,人。",
        audioToSpeak = "他是可靠的人。"
    ),
    Exercise(
        id = "u181_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "目标很明确。",
        targetPinyin = "Mùbiāo hěn míngquè.",
        targetTranslation = "Tujuannya sangat jelas.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("目标:Mùbiāo", "明确。:míngquè.", "很:hěn", "他:Tā"),
        correctAnswer = "目标,明确。",
        audioToSpeak = "目标很明确。"
    ),
    Exercise(
        id = "u181_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明确",
        targetPinyin = "míngquè",
        targetTranslation = "jelas, tegas; memperjelas",
        correctAnswer = "jelas, tegas; memperjelas",
        audioToSpeak = "明确",
        pictureOptions = listOf(
            PictureOption("u181_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s5_p1_opt1_1", "jelas, tegas; memperjelas", "", R.drawable.art_sun_morning, true),
            PictureOption("u181_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u181_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u181_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可靠",
        targetPinyin = "kěkào",
        targetTranslation = "dapat diandalkan, terpercaya",
        correctAnswer = "dapat diandalkan, terpercaya",
        audioToSpeak = "可靠",
        pictureOptions = listOf(
            PictureOption("u181_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u181_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u181_s5_p1_opt2_1", "dapat diandalkan, terpercaya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u181_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u181_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否定",
        targetPinyin = "fǒudìng",
        targetTranslation = "menyangkal, menolak; negatif",
        correctAnswer = "menyangkal, menolak; negatif",
        audioToSpeak = "否定",
        pictureOptions = listOf(
            PictureOption("u181_s5_p1_q3_pc1_opt3", "menyangkal, menolak; negatif", "", R.drawable.art_mod_wrong, true),
            PictureOption("u181_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u181_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u181_s5_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u181_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s5_p1_m3_1", "明确", "míngquè", "jelas, tegas; memperjelas"),
            MatchPairItem("u181_s5_p1_m3_2", "可靠", "kěkào", "dapat diandalkan, terpercaya"),
            MatchPairItem("u181_s5_p1_m3_3", "否定", "fǒudìng", "menyangkal, menolak; negatif")
        )
    ),

    Exercise(
        id = "u181_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas, tegas; memperjelas",
        sentenceWithBlank = "明确 (________)",
        targetHanzi = "明确",
        targetPinyin = "míngquè",
        correctAnswer = "mingque",
        keyboardKeys = listOf("m", "i", "n", "g", "q", "u", "e", "a", "o", "h", "s", "t"),
        audioToSpeak = "明确"
    ),

    Exercise(
        id = "u181_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dapat diandalkan, terpercaya",
        sentenceWithBlank = "可靠 (________)",
        targetHanzi = "可靠",
        targetPinyin = "kěkào",
        correctAnswer = "kekao",
        keyboardKeys = listOf("k", "e", "a", "o", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "可靠"
    ),

    Exercise(
        id = "u181_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 可靠 的 人。",
        targetPinyin = "Tā shì kěkào de rén.",
        targetTranslation = "Ia adalah orang yang dapat diandalkan.",
        correctAnswer = "Ia adalah orang yang dapat diandalkan.",
        audioToSpeak = "他是可靠的人。",
        options = listOf(
            "Ia adalah orang yang dapat diandalkan.",
            "Saya masih memiliki keraguan tentang hal ini.",
            "Cuaca sangat sulit diprediksi.",
            "Kami diperkirakan tiba pukul lima."
        )
    ),

    Exercise(
        id = "u181_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "目标 很 明确。",
        targetPinyin = "Mùbiāo hěn míngquè.",
        targetTranslation = "Tujuannya sangat jelas.",
        correctAnswer = "Tujuannya sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "目标很明确。",
        options = listOf(
            "Tujuannya sangat jelas.",
            "Semua orang menolak gagasan ini.",
            "Berita ini sangat dapat dipercaya.",
            "Pekerjaannya sangat stabil."
        )
    ),

    Exercise(
        id = "u181_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia adalah orang yang dapat diandalkan.",
        targetHanzi = "他 是 可靠 的 人。",
        targetPinyin = "Tā shì kěkào de rén.",
        wordChips = listOf("他:Tā", "是:shì", "人。:rén.", "的:de", "可靠:kěkào"),
        correctAnswer = "他,是,可靠,的,人。",
        illustrationRes = 0,
        audioToSpeak = "他是可靠的人。"
    ),

    Exercise(
        id = "u181_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tujuannya sangat jelas.",
        targetHanzi = "目标 很 明确。",
        targetPinyin = "Mùbiāo hěn míngquè.",
        wordChips = listOf("很:hěn", "明确。:míngquè.", "目标:Mùbiāo"),
        correctAnswer = "目标,很,明确。",
        audioToSpeak = "目标很明确。"
    )
)

val bab181Stage5Part2Exercises = listOf(
    Exercise(
        id = "u181_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可靠",
        targetPinyin = "kěkào",
        targetTranslation = "dapat diandalkan, terpercaya",
        correctAnswer = "dapat diandalkan, terpercaya",
        audioToSpeak = "可靠",
        pictureOptions = listOf(
            PictureOption("u181_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u181_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u181_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s5_p2_opt1_1", "dapat diandalkan, terpercaya", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u181_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否定",
        targetPinyin = "fǒudìng",
        targetTranslation = "menyangkal, menolak; negatif",
        correctAnswer = "menyangkal, menolak; negatif",
        audioToSpeak = "否定",
        pictureOptions = listOf(
            PictureOption("u181_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u181_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u181_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u181_s5_p2_opt2_1", "menyangkal, menolak; negatif", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u181_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明确",
        targetPinyin = "míngquè",
        targetTranslation = "jelas, tegas; memperjelas",
        correctAnswer = "jelas, tegas; memperjelas",
        audioToSpeak = "明确",
        pictureOptions = listOf(
            PictureOption("u181_s5_p2_q3_pc1_opt1", "jelas, tegas; memperjelas", "", R.drawable.art_sun_morning, true),
            PictureOption("u181_s5_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u181_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s5_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u181_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s5_p2_m3_1", "明确", "míngquè", "jelas, tegas; memperjelas"),
            MatchPairItem("u181_s5_p2_m3_2", "可靠", "kěkào", "dapat diandalkan, terpercaya"),
            MatchPairItem("u181_s5_p2_m3_3", "否定", "fǒudìng", "menyangkal, menolak; negatif")
        )
    ),

    Exercise(
        id = "u181_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dapat diandalkan, terpercaya",
        sentenceWithBlank = "可靠 (________)",
        targetHanzi = "可靠",
        targetPinyin = "kěkào",
        correctAnswer = "kekao",
        keyboardKeys = listOf("k", "e", "a", "o", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "可靠"
    ),

    Exercise(
        id = "u181_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyangkal, menolak; negatif",
        sentenceWithBlank = "否定 (________)",
        targetHanzi = "否定",
        targetPinyin = "fǒudìng",
        correctAnswer = "fouding",
        keyboardKeys = listOf("f", "o", "u", "d", "i", "n", "g", "a", "e", "h", "s", "t"),
        audioToSpeak = "否定"
    ),

    Exercise(
        id = "u181_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 否定 了 这 个 想法。",
        targetPinyin = "Dàjiā fǒudìng le zhè gè xiǎngfǎ.",
        targetTranslation = "Semua orang menolak gagasan ini.",
        correctAnswer = "Semua orang menolak gagasan ini.",
        audioToSpeak = "大家否定了这个想法。",
        options = listOf(
            "Semua orang menolak gagasan ini.",
            "Cuaca sangat sulit diprediksi.",
            "Kami diperkirakan tiba pukul lima.",
            "Dari sini terlihat jelas bahwa ia sangat giat."
        )
    ),

    Exercise(
        id = "u181_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 消息 非常 可靠。",
        targetPinyin = "Zhè gè xiāoxi fēicháng kěkào.",
        targetTranslation = "Berita ini sangat dapat dipercaya.",
        correctAnswer = "Berita ini sangat dapat dipercaya.",
        illustrationRes = 0,
        audioToSpeak = "这个消息非常可靠。",
        options = listOf(
            "Berita ini sangat dapat dipercaya.",
            "Semua orang menolak gagasan ini.",
            "Pekerjaannya sangat stabil.",
            "Saya rutin pergi ke rumah sakit."
        )
    ),

    Exercise(
        id = "u181_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang menolak gagasan ini.",
        targetHanzi = "大家 否定 了 这 个 想法。",
        targetPinyin = "Dàjiā fǒudìng le zhè gè xiǎngfǎ.",
        wordChips = listOf("否定:fǒudìng", "想法。:xiǎngfǎ.", "大家:Dàjiā", "了:le", "个:gè", "这:zhè"),
        correctAnswer = "大家,否定,了,这,个,想法。",
        illustrationRes = 0,
        audioToSpeak = "大家否定了这个想法。"
    ),

    Exercise(
        id = "u181_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berita ini sangat dapat dipercaya.",
        targetHanzi = "这 个 消息 非常 可靠。",
        targetPinyin = "Zhè gè xiāoxi fēicháng kěkào.",
        wordChips = listOf("可靠。:kěkào.", "消息:xiāoxi", "这:Zhè", "非常:fēicháng", "个:gè"),
        correctAnswer = "这,个,消息,非常,可靠。",
        audioToSpeak = "这个消息非常可靠。"
    )
)
