package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage4Part1Exercises = listOf(
    Exercise(
        id = "u153_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "借我用下尺子。",
        targetPinyin = "Jiè wǒ yòng xià chǐzi.",
        targetTranslation = "Pinjamkan saya penggaris sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("借:Jiè", "尺子。:chǐzi.", "下:xià", "用:yòng", "我:wǒ"),
        correctAnswer = "借,我,用,下,尺子。",
        audioToSpeak = "借我用下尺子。"
    ),
    Exercise(
        id = "u153_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条路很平。",
        targetPinyin = "Zhètiáo lù hěn píng.",
        targetTranslation = "Jalan ini sangat rata.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("路:lù", "这条:Zhètiáo", "平。:píng.", "很:hěn"),
        correctAnswer = "这条,路,很,平。",
        audioToSpeak = "这条路很平。"
    ),
    Exercise(
        id = "u153_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "借我用下尺子。",
        targetPinyin = "Jiè wǒ yòng xià chǐzi.",
        targetTranslation = "Pinjamkan saya penggaris sebentar.",
        sentenceWithBlank = "____ 我 用 下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("借:Jiè", "尺子。:chǐzi.", "下:xià", "用:yòng"),
        correctAnswer = "借,尺子。",
        audioToSpeak = "借我用下尺子。"
    ),
    Exercise(
        id = "u153_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条路很平。",
        targetPinyin = "Zhètiáo lù hěn píng.",
        targetTranslation = "Jalan ini sangat rata.",
        sentenceWithBlank = "____ 路 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "平。:píng.", "路:lù", "很:hěn"),
        correctAnswer = "这条,平。",
        audioToSpeak = "这条路很平。"
    ),
    Exercise(
        id = "u153_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尺子",
        targetPinyin = "chǐzi",
        targetTranslation = "Penggaris",
        correctAnswer = "Penggaris",
        audioToSpeak = "尺子",
        pictureOptions = listOf(
            PictureOption("u153_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u153_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u153_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u153_s4_p1_opt1_1", "Penggaris", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u153_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平",
        targetPinyin = "píng",
        targetTranslation = "Datar / rata",
        correctAnswer = "Datar / rata",
        audioToSpeak = "平",
        pictureOptions = listOf(
            PictureOption("u153_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u153_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u153_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u153_s4_p1_opt2_1", "Datar / rata", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u153_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深度",
        targetPinyin = "shēndù",
        targetTranslation = "Kedalaman",
        correctAnswer = "Kedalaman",
        audioToSpeak = "深度",
        pictureOptions = listOf(
            PictureOption("u153_s4_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s4_p1_q3_pc1_opt1", "Kedalaman", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u153_s4_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s4_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u153_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s4_p1_m3_1", "尺子", "chǐzi", "Penggaris"),
            MatchPairItem("u153_s4_p1_m3_2", "平", "píng", "Datar / rata"),
            MatchPairItem("u153_s4_p1_m3_3", "深度", "shēndù", "Kedalaman")
        )
    ),

    Exercise(
        id = "u153_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penggaris",
        sentenceWithBlank = "尺子 (________)",
        targetHanzi = "尺子",
        targetPinyin = "chǐzi",
        correctAnswer = "chizi",
        keyboardKeys = listOf("c", "h", "i", "z", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "尺子"
    ),

    Exercise(
        id = "u153_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Datar / rata",
        sentenceWithBlank = "平 (________)",
        targetHanzi = "平",
        targetPinyin = "píng",
        correctAnswer = "ping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "平"
    ),

    Exercise(
        id = "u153_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "借 我 用 下 尺子。",
        targetPinyin = "Jiè wǒ yòng xià chǐzi.",
        targetTranslation = "Pinjamkan saya penggaris sebentar.",
        correctAnswer = "Pinjamkan saya penggaris sebentar.",
        audioToSpeak = "借我用下尺子。",
        options = listOf(
            "Pinjamkan saya penggaris sebentar.",
            "Di langit ada tak terhitung bintang.",
            "Tiongkok memiliki lebih dari satu miliar penduduk.",
            "Saya menghitung tiga kali semuanya benar."
        )
    ),

    Exercise(
        id = "u153_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这条 路 很 平。",
        targetPinyin = "Zhètiáo lù hěn píng.",
        targetTranslation = "Jalan ini sangat rata.",
        correctAnswer = "Jalan ini sangat rata.",
        illustrationRes = 0,
        audioToSpeak = "这条路很平。",
        options = listOf(
            "Jalan ini sangat rata.",
            "Tolong gambar garis lurus pakai penggaris.",
            "Mobil tiba-tiba mempercepat laju.",
            "Sistem komputer perlu diperbarui."
        )
    ),

    Exercise(
        id = "u153_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pinjamkan saya penggaris sebentar.",
        targetHanzi = "借 我 用 下 尺子。",
        targetPinyin = "Jiè wǒ yòng xià chǐzi.",
        wordChips = listOf("借:Jiè", "尺子。:chǐzi.", "下:xià", "用:yòng", "我:wǒ"),
        correctAnswer = "借,我,用,下,尺子。",
        illustrationRes = 0,
        audioToSpeak = "借我用下尺子。"
    ),

    Exercise(
        id = "u153_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan ini sangat rata.",
        targetHanzi = "这条 路 很 平。",
        targetPinyin = "Zhètiáo lù hěn píng.",
        wordChips = listOf("路:lù", "这条:Zhètiáo", "平。:píng.", "很:hěn"),
        correctAnswer = "这条,路,很,平。",
        audioToSpeak = "这条路很平。"
    )
)

val bab153Stage4Part2Exercises = listOf(
    Exercise(
        id = "u153_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平",
        targetPinyin = "píng",
        targetTranslation = "Datar / rata",
        correctAnswer = "Datar / rata",
        audioToSpeak = "平",
        pictureOptions = listOf(
            PictureOption("u153_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u153_s4_p2_opt1_1", "Datar / rata", "", R.drawable.art_digi_internet, true),
            PictureOption("u153_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u153_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深度",
        targetPinyin = "shēndù",
        targetTranslation = "Kedalaman",
        correctAnswer = "Kedalaman",
        audioToSpeak = "深度",
        pictureOptions = listOf(
            PictureOption("u153_s4_p2_opt2_1", "Kedalaman", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u153_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u153_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尺子",
        targetPinyin = "chǐzi",
        targetTranslation = "Penggaris",
        correctAnswer = "Penggaris",
        audioToSpeak = "尺子",
        pictureOptions = listOf(
            PictureOption("u153_s4_p2_q3_pc1_opt4", "Penggaris", "", R.drawable.art_child_boy, true),
            PictureOption("u153_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u153_s4_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u153_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u153_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s4_p2_m3_1", "尺子", "chǐzi", "Penggaris"),
            MatchPairItem("u153_s4_p2_m3_2", "平", "píng", "Datar / rata"),
            MatchPairItem("u153_s4_p2_m3_3", "深度", "shēndù", "Kedalaman")
        )
    ),

    Exercise(
        id = "u153_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Datar / rata",
        sentenceWithBlank = "平 (________)",
        targetHanzi = "平",
        targetPinyin = "píng",
        correctAnswer = "ping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "平"
    ),

    Exercise(
        id = "u153_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kedalaman",
        sentenceWithBlank = "深度 (________)",
        targetHanzi = "深度",
        targetPinyin = "shēndù",
        correctAnswer = "shendu",
        keyboardKeys = listOf("s", "h", "e", "n", "d", "u", "a", "i", "o", "g", "t", "l"),
        audioToSpeak = "深度"
    ),

    Exercise(
        id = "u153_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 泳池 的 深度 是 两米。",
        targetPinyin = "Zhège yǒngchí de shēndù shì liǎngmǐ.",
        targetTranslation = "Kedalaman kolam renang ini dua meter.",
        correctAnswer = "Kedalaman kolam renang ini dua meter.",
        audioToSpeak = "这个泳池的深度是两米。",
        options = listOf(
            "Kedalaman kolam renang ini dua meter.",
            "Tiongkok memiliki lebih dari satu miliar penduduk.",
            "Saya menghitung tiga kali semuanya benar.",
            "Pinjamkan saya penggaris sebentar."
        )
    ),

    Exercise(
        id = "u153_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 用 尺子 画 一条 直线。",
        targetPinyin = "Qǐng yòng chǐzi huà yìtiáo zhíxiàn.",
        targetTranslation = "Tolong gambar garis lurus pakai penggaris.",
        correctAnswer = "Tolong gambar garis lurus pakai penggaris.",
        illustrationRes = 0,
        audioToSpeak = "请用尺子画一条直线。",
        options = listOf(
            "Tolong gambar garis lurus pakai penggaris.",
            "Mobil tiba-tiba mempercepat laju.",
            "Sistem komputer perlu diperbarui.",
            "Komunikasi bisa memperdalam pemahaman satu sama lain."
        )
    ),

    Exercise(
        id = "u153_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedalaman kolam renang ini dua meter.",
        targetHanzi = "这个 泳池 的 深度 是 两米。",
        targetPinyin = "Zhège yǒngchí de shēndù shì liǎngmǐ.",
        wordChips = listOf("泳池:yǒngchí", "是:shì", "两米。:liǎngmǐ.", "的:de", "深度:shēndù", "这个:Zhège"),
        correctAnswer = "这个,泳池,的,深度,是,两米。",
        illustrationRes = 0,
        audioToSpeak = "这个泳池的深度是两米。"
    ),

    Exercise(
        id = "u153_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong gambar garis lurus pakai penggaris.",
        targetHanzi = "请 用 尺子 画 一条 直线。",
        targetPinyin = "Qǐng yòng chǐzi huà yìtiáo zhíxiàn.",
        wordChips = listOf("一条:yìtiáo", "请:Qǐng", "直线。:zhíxiàn.", "用:yòng", "画:huà", "尺子:chǐzi"),
        correctAnswer = "请,用,尺子,画,一条,直线。",
        audioToSpeak = "请用尺子画一条直线。"
    )
)
