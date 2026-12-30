package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab136Stage6Part1Exercises = listOf(
    Exercise(
        id = "u136_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子们很好奇。",
        targetPinyin = "Háizi men hěn hàoqí.",
        targetTranslation = "Anak-anak sangat penasaran.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好奇。:hàoqí.", "们:men", "孩子:Háizi", "很:hěn"),
        correctAnswer = "孩子,们,很,好奇。",
        audioToSpeak = "孩子们很好奇。"
    ),
    Exercise(
        id = "u136_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家陆续到了。",
        targetPinyin = "Dàjiā lùxù dào le.",
        targetTranslation = "Semua orang datang satu per satu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "大家:Dàjiā", "到:dào", "陆续:lùxù"),
        correctAnswer = "大家,陆续,到,了。",
        audioToSpeak = "大家陆续到了。"
    ),
    Exercise(
        id = "u136_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子们很好奇。",
        targetPinyin = "Háizi men hěn hàoqí.",
        targetTranslation = "Anak-anak sangat penasaran.",
        sentenceWithBlank = "____ 们 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子:Háizi", "好奇。:hàoqí.", "们:men", "很:hěn"),
        correctAnswer = "孩子,好奇。",
        audioToSpeak = "孩子们很好奇。"
    ),
    Exercise(
        id = "u136_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家陆续到了。",
        targetPinyin = "Dàjiā lùxù dào le.",
        targetTranslation = "Semua orang datang satu per satu.",
        sentenceWithBlank = "____ 陆续 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "了。:le.", "到:dào", "陆续:lùxù"),
        correctAnswer = "大家,了。",
        audioToSpeak = "大家陆续到了。"
    ),
    Exercise(
        id = "u136_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好奇",
        targetPinyin = "hàoqí",
        targetTranslation = "penasaran",
        correctAnswer = "penasaran",
        audioToSpeak = "好奇",
        pictureOptions = listOf(
            PictureOption("u136_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u136_s6_p1_opt1_1", "penasaran", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u136_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陆续",
        targetPinyin = "lùxù",
        targetTranslation = "satu per satu",
        correctAnswer = "satu per satu",
        audioToSpeak = "陆续",
        pictureOptions = listOf(
            PictureOption("u136_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u136_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u136_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u136_s6_p1_opt2_1", "satu per satu", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u136_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为",
        targetPinyin = "wéi",
        targetTranslation = "untuk, demi",
        correctAnswer = "untuk, demi",
        audioToSpeak = "为",
        pictureOptions = listOf(
            PictureOption("u136_s6_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u136_s6_p1_q3_pc1_opt3", "untuk, demi", "", R.drawable.art_food_noodles, true),
            PictureOption("u136_s6_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u136_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s6_p1_m3_1", "好奇", "hàoqí", "penasaran"),
            MatchPairItem("u136_s6_p1_m3_2", "陆续", "lùxù", "satu per satu"),
            MatchPairItem("u136_s6_p1_m3_3", "为", "wéi", "untuk, demi")
        )
    ),

    Exercise(
        id = "u136_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penasaran",
        sentenceWithBlank = "好奇 (________)",
        targetHanzi = "好奇",
        targetPinyin = "hàoqí",
        correctAnswer = "haoqi",
        keyboardKeys = listOf("h", "a", "o", "q", "i", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "好奇"
    ),

    Exercise(
        id = "u136_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu per satu",
        sentenceWithBlank = "陆续 (________)",
        targetHanzi = "陆续",
        targetPinyin = "lùxù",
        correctAnswer = "luxu",
        keyboardKeys = listOf("l", "u", "x", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "陆续"
    ),

    Exercise(
        id = "u136_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 们 很 好奇。",
        targetPinyin = "Háizi men hěn hàoqí.",
        targetTranslation = "Anak-anak sangat penasaran.",
        correctAnswer = "Anak-anak sangat penasaran.",
        audioToSpeak = "孩子们很好奇。",
        options = listOf(
            "Anak-anak sangat penasaran.",
            "Dia sangat hebat.",
            "Kisah ini telah tersebar sangat lama.",
            "Semua orang menyukai keajaiban yang agung."
        )
    ),

    Exercise(
        id = "u136_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 陆续 到 了。",
        targetPinyin = "Dàjiā lùxù dào le.",
        targetTranslation = "Semua orang datang satu per satu.",
        correctAnswer = "Semua orang datang satu per satu.",
        illustrationRes = 0,
        audioToSpeak = "大家陆续到了。",
        options = listOf(
            "Semua orang datang satu per satu.",
            "Anak-anak sangat penasaran.",
            "Dia menyiapkan buah untuk semua orang.",
            "Para tamu datang satu per satu ke sini."
        )
    ),

    Exercise(
        id = "u136_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak sangat penasaran.",
        targetHanzi = "孩子 们 很 好奇。",
        targetPinyin = "Háizi men hěn hàoqí.",
        wordChips = listOf("好奇。:hàoqí.", "们:men", "孩子:Háizi", "很:hěn"),
        correctAnswer = "孩子,们,很,好奇。",
        illustrationRes = 0,
        audioToSpeak = "孩子们很好奇。"
    ),

    Exercise(
        id = "u136_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang datang satu per satu.",
        targetHanzi = "大家 陆续 到 了。",
        targetPinyin = "Dàjiā lùxù dào le.",
        wordChips = listOf("了。:le.", "大家:Dàjiā", "到:dào", "陆续:lùxù"),
        correctAnswer = "大家,陆续,到,了。",
        audioToSpeak = "大家陆续到了。"
    )
)

val bab136Stage6Part2Exercises = listOf(
    Exercise(
        id = "u136_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陆续",
        targetPinyin = "lùxù",
        targetTranslation = "satu per satu",
        correctAnswer = "satu per satu",
        audioToSpeak = "陆续",
        pictureOptions = listOf(
            PictureOption("u136_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u136_s6_p2_opt1_1", "satu per satu", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u136_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u136_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u136_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为",
        targetPinyin = "wéi",
        targetTranslation = "untuk, demi",
        correctAnswer = "untuk, demi",
        audioToSpeak = "为",
        pictureOptions = listOf(
            PictureOption("u136_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u136_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u136_s6_p2_opt2_1", "untuk, demi", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u136_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好奇",
        targetPinyin = "hàoqí",
        targetTranslation = "penasaran",
        correctAnswer = "penasaran",
        audioToSpeak = "好奇",
        pictureOptions = listOf(
            PictureOption("u136_s6_p2_q3_pc1_opt4", "penasaran", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u136_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u136_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u136_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s6_p2_m3_1", "好奇", "hàoqí", "penasaran"),
            MatchPairItem("u136_s6_p2_m3_2", "陆续", "lùxù", "satu per satu"),
            MatchPairItem("u136_s6_p2_m3_3", "为", "wéi", "untuk, demi")
        )
    ),

    Exercise(
        id = "u136_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu per satu",
        sentenceWithBlank = "陆续 (________)",
        targetHanzi = "陆续",
        targetPinyin = "lùxù",
        correctAnswer = "luxu",
        keyboardKeys = listOf("l", "u", "x", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "陆续"
    ),

    Exercise(
        id = "u136_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "untuk, demi",
        sentenceWithBlank = "为 (________)",
        targetHanzi = "为",
        targetPinyin = "wéi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "为"
    ),

    Exercise(
        id = "u136_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 为 大家 准备 了 水果。",
        targetPinyin = "Tā wéi dàjiā zhǔnbèi le shuǐguǒ.",
        targetTranslation = "Dia menyiapkan buah untuk semua orang.",
        correctAnswer = "Dia menyiapkan buah untuk semua orang.",
        audioToSpeak = "她为大家准备了水果。",
        options = listOf(
            "Dia menyiapkan buah untuk semua orang.",
            "Kisah ini telah tersebar sangat lama.",
            "Semua orang menyukai keajaiban yang agung.",
            "Saya suka makan hidangan laut."
        )
    ),

    Exercise(
        id = "u136_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "客人 们 陆续 来 到 这里。",
        targetPinyin = "Kèrén men lùxù lái dào zhèlǐ.",
        targetTranslation = "Para tamu datang satu per satu ke sini.",
        correctAnswer = "Para tamu datang satu per satu ke sini.",
        illustrationRes = 0,
        audioToSpeak = "客人们陆续来到这里。",
        options = listOf(
            "Para tamu datang satu per satu ke sini.",
            "Semua orang datang satu per satu.",
            "Dia menyiapkan buah untuk semua orang.",
            "Saya ingin memotong rambut."
        )
    ),

    Exercise(
        id = "u136_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyiapkan buah untuk semua orang.",
        targetHanzi = "她 为 大家 准备 了 水果。",
        targetPinyin = "Tā wéi dàjiā zhǔnbèi le shuǐguǒ.",
        wordChips = listOf("大家:dàjiā", "水果。:shuǐguǒ.", "为:wéi", "准备:zhǔnbèi", "她:Tā", "了:le"),
        correctAnswer = "她,为,大家,准备,了,水果。",
        illustrationRes = 0,
        audioToSpeak = "她为大家准备了水果。"
    ),

    Exercise(
        id = "u136_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para tamu datang satu per satu ke sini.",
        targetHanzi = "客人 们 陆续 来 到 这里。",
        targetPinyin = "Kèrén men lùxù lái dào zhèlǐ.",
        wordChips = listOf("来:lái", "客人:Kèrén", "们:men", "到:dào", "这里。:zhèlǐ.", "陆续:lùxù"),
        correctAnswer = "客人,们,陆续,来,到,这里。",
        audioToSpeak = "客人们陆续来到这里。"
    )
)
