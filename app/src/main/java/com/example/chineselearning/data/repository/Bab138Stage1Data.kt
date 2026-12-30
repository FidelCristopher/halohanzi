package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab138Stage1Part1Exercises = listOf(
    Exercise(
        id = "u138_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "农民很辛苦。",
        targetPinyin = "Nóngmín hěn xīnkǔ.",
        targetTranslation = "Petani sangat bekerja keras.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "辛苦。:xīnkǔ.", "农民:Nóngmín"),
        correctAnswer = "农民,很,辛苦。",
        audioToSpeak = "农民很辛苦。"
    ),
    Exercise(
        id = "u138_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个县很美。",
        targetPinyin = "Zhège xiàn hěn měi.",
        targetTranslation = "Kabupaten ini sangat indah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "美。:měi.", "很:hěn", "县:xiàn"),
        correctAnswer = "这个,县,很,美。",
        audioToSpeak = "这个县很美。"
    ),
    Exercise(
        id = "u138_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "农民很辛苦。",
        targetPinyin = "Nóngmín hěn xīnkǔ.",
        targetTranslation = "Petani sangat bekerja keras.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("农民:Nóngmín", "辛苦。:xīnkǔ.", "很:hěn", "这个:Zhège"),
        correctAnswer = "农民,辛苦。",
        audioToSpeak = "农民很辛苦。"
    ),
    Exercise(
        id = "u138_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个县很美。",
        targetPinyin = "Zhège xiàn hěn měi.",
        targetTranslation = "Kabupaten ini sangat indah.",
        sentenceWithBlank = "____ 县 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "美。:měi.", "很:hěn", "县:xiàn"),
        correctAnswer = "这个,美。",
        audioToSpeak = "这个县很美。"
    ),
    Exercise(
        id = "u138_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农民",
        targetPinyin = "nóngmín",
        targetTranslation = "petani",
        correctAnswer = "petani",
        audioToSpeak = "农民",
        pictureOptions = listOf(
            PictureOption("u138_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u138_s1_p1_opt1_1", "petani", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u138_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u138_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农业",
        targetPinyin = "nóngyè",
        targetTranslation = "pertanian",
        correctAnswer = "pertanian",
        audioToSpeak = "农业",
        pictureOptions = listOf(
            PictureOption("u138_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u138_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u138_s1_p1_opt2_1", "pertanian", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u138_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "县",
        targetPinyin = "xiàn",
        targetTranslation = "kabupaten",
        correctAnswer = "kabupaten",
        audioToSpeak = "县",
        pictureOptions = listOf(
            PictureOption("u138_s1_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u138_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u138_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u138_s1_p1_q3_pc1_opt4", "kabupaten", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u138_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s1_p1_m3_1", "农民", "nóngmín", "petani"),
            MatchPairItem("u138_s1_p1_m3_2", "农业", "nóngyè", "pertanian"),
            MatchPairItem("u138_s1_p1_m3_3", "县", "xiàn", "kabupaten")
        )
    ),

    Exercise(
        id = "u138_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "petani",
        sentenceWithBlank = "农民 (________)",
        targetHanzi = "农民",
        targetPinyin = "nóngmín",
        correctAnswer = "nongmin",
        keyboardKeys = listOf("n", "o", "g", "m", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "农民"
    ),

    Exercise(
        id = "u138_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertanian",
        sentenceWithBlank = "农业 (________)",
        targetHanzi = "农业",
        targetPinyin = "nóngyè",
        correctAnswer = "nongye",
        keyboardKeys = listOf("n", "o", "g", "y", "e", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "农业"
    ),

    Exercise(
        id = "u138_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农民 很 辛苦。",
        targetPinyin = "Nóngmín hěn xīnkǔ.",
        targetTranslation = "Petani sangat bekerja keras.",
        correctAnswer = "Petani sangat bekerja keras.",
        audioToSpeak = "农民很辛苦。",
        options = listOf(
            "Petani sangat bekerja keras.",
            "Kami menanam pepohonan.",
            "Ini adalah benih bunga.",
            "Di musim semi semua orang menanam pohon baru bersama."
        )
    ),

    Exercise(
        id = "u138_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 县 很 美。",
        targetPinyin = "Zhège xiàn hěn měi.",
        targetTranslation = "Kabupaten ini sangat indah.",
        correctAnswer = "Kabupaten ini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这个县很美。",
        options = listOf(
            "Kabupaten ini sangat indah.",
            "Di musim semi semua orang menanam pohon baru bersama.",
            "Saya memasukkan benih ke dalam tanah.",
            "Meja ini terbuat dari kayu."
        )
    ),

    Exercise(
        id = "u138_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Petani sangat bekerja keras.",
        targetHanzi = "农民 很 辛苦。",
        targetPinyin = "Nóngmín hěn xīnkǔ.",
        wordChips = listOf("很:hěn", "辛苦。:xīnkǔ.", "农民:Nóngmín"),
        correctAnswer = "农民,很,辛苦。",
        illustrationRes = 0,
        audioToSpeak = "农民很辛苦。"
    ),

    Exercise(
        id = "u138_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kabupaten ini sangat indah.",
        targetHanzi = "这个 县 很 美。",
        targetPinyin = "Zhège xiàn hěn měi.",
        wordChips = listOf("这个:Zhège", "美。:měi.", "很:hěn", "县:xiàn"),
        correctAnswer = "这个,县,很,美。",
        audioToSpeak = "这个县很美。"
    )
)

val bab138Stage1Part2Exercises = listOf(
    Exercise(
        id = "u138_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农业",
        targetPinyin = "nóngyè",
        targetTranslation = "pertanian",
        correctAnswer = "pertanian",
        audioToSpeak = "农业",
        pictureOptions = listOf(
            PictureOption("u138_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u138_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s1_p2_opt1_1", "pertanian", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u138_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "县",
        targetPinyin = "xiàn",
        targetTranslation = "kabupaten",
        correctAnswer = "kabupaten",
        audioToSpeak = "县",
        pictureOptions = listOf(
            PictureOption("u138_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u138_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u138_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u138_s1_p2_opt2_1", "kabupaten", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u138_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农民",
        targetPinyin = "nóngmín",
        targetTranslation = "petani",
        correctAnswer = "petani",
        audioToSpeak = "农民",
        pictureOptions = listOf(
            PictureOption("u138_s1_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u138_s1_p2_q3_pc1_opt1", "petani", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u138_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u138_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s1_p2_m3_1", "农民", "nóngmín", "petani"),
            MatchPairItem("u138_s1_p2_m3_2", "农业", "nóngyè", "pertanian"),
            MatchPairItem("u138_s1_p2_m3_3", "县", "xiàn", "kabupaten")
        )
    ),

    Exercise(
        id = "u138_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertanian",
        sentenceWithBlank = "农业 (________)",
        targetHanzi = "农业",
        targetPinyin = "nóngyè",
        correctAnswer = "nongye",
        keyboardKeys = listOf("n", "o", "g", "y", "e", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "农业"
    ),

    Exercise(
        id = "u138_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabupaten",
        sentenceWithBlank = "县 (________)",
        targetHanzi = "县",
        targetPinyin = "xiàn",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "县"
    ),

    Exercise(
        id = "u138_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 农业 发展 很 快。",
        targetPinyin = "Zhèlǐ de nóngyè fāzhǎn hěn kuài.",
        targetTranslation = "Pertanian di sini berkembang sangat cepat.",
        correctAnswer = "Pertanian di sini berkembang sangat cepat.",
        audioToSpeak = "这里的农业发展很快。",
        options = listOf(
            "Pertanian di sini berkembang sangat cepat.",
            "Ini adalah benih bunga.",
            "Di musim semi semua orang menanam pohon baru bersama.",
            "Saya memasukkan benih ke dalam tanah."
        )
    ),

    Exercise(
        id = "u138_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 县 的 农民 很 热情。",
        targetPinyin = "Zhège xiàn de nóngmín hěn rèqíng.",
        targetTranslation = "Para petani di kabupaten ini sangat ramah.",
        correctAnswer = "Para petani di kabupaten ini sangat ramah.",
        illustrationRes = 0,
        audioToSpeak = "这个县的农民很热情。",
        options = listOf(
            "Para petani di kabupaten ini sangat ramah.",
            "Saya memasukkan benih ke dalam tanah.",
            "Meja ini terbuat dari kayu.",
            "Apa shio kamu?"
        )
    ),

    Exercise(
        id = "u138_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertanian di sini berkembang sangat cepat.",
        targetHanzi = "这里 的 农业 发展 很 快。",
        targetPinyin = "Zhèlǐ de nóngyè fāzhǎn hěn kuài.",
        wordChips = listOf("这里:Zhèlǐ", "的:de", "快。:kuài.", "发展:fāzhǎn", "农业:nóngyè", "很:hěn"),
        correctAnswer = "这里,的,农业,发展,很,快。",
        illustrationRes = 0,
        audioToSpeak = "这里的农业发展很快。"
    ),

    Exercise(
        id = "u138_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para petani di kabupaten ini sangat ramah.",
        targetHanzi = "这个 县 的 农民 很 热情。",
        targetPinyin = "Zhège xiàn de nóngmín hěn rèqíng.",
        wordChips = listOf("很:hěn", "的:de", "热情。:rèqíng.", "这个:Zhège", "农民:nóngmín", "县:xiàn"),
        correctAnswer = "这个,县,的,农民,很,热情。",
        audioToSpeak = "这个县的农民很热情。"
    )
)
