package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage5Part1Exercises = listOf(
    Exercise(
        id = "u83_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去参观博物馆。",
        targetPinyin = "Wǒmen qù cānguān bówùguǎn.",
        targetTranslation = "Kami pergi mengunjungi museum.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("参观:cānguān", "去:qù", "我们:Wǒmen", "博物馆。:bówùguǎn."),
        correctAnswer = "我们,去,参观,博物馆。",
        audioToSpeak = "我们去参观博物馆。"
    ),
    Exercise(
        id = "u83_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我拍照片。",
        targetPinyin = "Qǐng bāng wǒ pāi zhàopiàn.",
        targetTranslation = "Tolong bantu saya memotret.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "拍:pāi", "照片。:zhàopiàn.", "请:Qǐng", "帮:bāng"),
        correctAnswer = "请,帮,我,拍,照片。",
        audioToSpeak = "请帮我拍照片。"
    ),
    Exercise(
        id = "u83_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去参观博物馆。",
        targetPinyin = "Wǒmen qù cānguān bówùguǎn.",
        targetTranslation = "Kami pergi mengunjungi museum.",
        sentenceWithBlank = "____ 去 参观 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "博物馆。:bówùguǎn.", "参观:cānguān", "去:qù"),
        correctAnswer = "我们,博物馆。",
        audioToSpeak = "我们去参观博物馆。"
    ),
    Exercise(
        id = "u83_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我拍照片。",
        targetPinyin = "Qǐng bāng wǒ pāi zhàopiàn.",
        targetTranslation = "Tolong bantu saya memotret.",
        sentenceWithBlank = "____ 帮 我 拍 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "照片。:zhàopiàn.", "我:wǒ", "拍:pāi"),
        correctAnswer = "请,照片。",
        audioToSpeak = "请帮我拍照片。"
    ),
    Exercise(
        id = "u83_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参观",
        targetPinyin = "cānguān",
        targetTranslation = "Mengunjungi / tur",
        correctAnswer = "Mengunjungi / tur",
        audioToSpeak = "参观",
        pictureOptions = listOf(
            PictureOption("u83_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u83_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u83_s5_p1_opt1_1", "Mengunjungi / tur", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u83_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观看",
        targetPinyin = "guānkàn",
        targetTranslation = "Menonton / menyaksikan",
        correctAnswer = "Menonton / menyaksikan",
        audioToSpeak = "观看",
        pictureOptions = listOf(
            PictureOption("u83_s5_p1_opt2_1", "Menonton / menyaksikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u83_s5_p1_opt2_4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u83_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u83_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u83_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍",
        targetPinyin = "pāi",
        targetTranslation = "Memotret / menepuk",
        correctAnswer = "Memotret / menepuk",
        audioToSpeak = "拍",
        pictureOptions = listOf(
            PictureOption("u83_s5_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u83_s5_p1_q3_pc1_opt1", "Memotret / menepuk", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u83_s5_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u83_s5_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u83_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s5_p1_m3_1", "参观", "cānguān", "Mengunjungi / tur"),
            MatchPairItem("u83_s5_p1_m3_2", "观看", "guānkàn", "Menonton / menyaksikan"),
            MatchPairItem("u83_s5_p1_m3_3", "拍", "pāi", "Memotret / menepuk")
        )
    ),

    Exercise(
        id = "u83_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengunjungi / tur",
        sentenceWithBlank = "参观 (________)",
        targetHanzi = "参观",
        targetPinyin = "cānguān",
        correctAnswer = "canguan",
        keyboardKeys = listOf("c", "a", "n", "g", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "参观"
    ),

    Exercise(
        id = "u83_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menonton / menyaksikan",
        sentenceWithBlank = "观看 (________)",
        targetHanzi = "观看",
        targetPinyin = "guānkàn",
        correctAnswer = "guankan",
        keyboardKeys = listOf("g", "u", "a", "n", "k", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "观看"
    ),

    Exercise(
        id = "u83_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 去 参观 博物馆。",
        targetPinyin = "Wǒmen qù cānguān bówùguǎn.",
        targetTranslation = "Kami pergi mengunjungi museum.",
        correctAnswer = "Kami pergi mengunjungi museum.",
        audioToSpeak = "我们去参观博物馆。",
        options = listOf(
            "Kami pergi mengunjungi museum.",
            "Beijing memiliki banyak objek wisata yang terkenal.",
            "Pemandangan di sini sungguh indah!",
            "Panorama musim gugur sangat cantik."
        )
    ),

    Exercise(
        id = "u83_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 帮 我 拍 照片。",
        targetPinyin = "Qǐng bāng wǒ pāi zhàopiàn.",
        targetTranslation = "Tolong bantu saya memotret.",
        correctAnswer = "Tolong bantu saya memotret.",
        illustrationRes = 0,
        audioToSpeak = "请帮我拍照片。",
        options = listOf(
            "Tolong bantu saya memotret.",
            "Semua orang bersama-sama menyaksikan pertandingan ini.",
            "Adik suka memotret pemandangan dengan ponsel.",
            "Penginapan ini sangat bersih."
        )
    ),

    Exercise(
        id = "u83_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami pergi mengunjungi museum.",
        targetHanzi = "我们 去 参观 博物馆。",
        targetPinyin = "Wǒmen qù cānguān bówùguǎn.",
        wordChips = listOf("参观:cānguān", "去:qù", "我们:Wǒmen", "博物馆。:bówùguǎn."),
        correctAnswer = "我们,去,参观,博物馆。",
        illustrationRes = 0,
        audioToSpeak = "我们去参观博物馆。"
    ),

    Exercise(
        id = "u83_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bantu saya memotret.",
        targetHanzi = "请 帮 我 拍 照片。",
        targetPinyin = "Qǐng bāng wǒ pāi zhàopiàn.",
        wordChips = listOf("我:wǒ", "拍:pāi", "照片。:zhàopiàn.", "请:Qǐng", "帮:bāng"),
        correctAnswer = "请,帮,我,拍,照片。",
        audioToSpeak = "请帮我拍照片。"
    )
)

val bab83Stage5Part2Exercises = listOf(
    Exercise(
        id = "u83_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观看",
        targetPinyin = "guānkàn",
        targetTranslation = "Menonton / menyaksikan",
        correctAnswer = "Menonton / menyaksikan",
        audioToSpeak = "观看",
        pictureOptions = listOf(
            PictureOption("u83_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u83_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u83_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u83_s5_p2_opt1_1", "Menonton / menyaksikan", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u83_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍",
        targetPinyin = "pāi",
        targetTranslation = "Memotret / menepuk",
        correctAnswer = "Memotret / menepuk",
        audioToSpeak = "拍",
        pictureOptions = listOf(
            PictureOption("u83_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u83_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u83_s5_p2_opt2_1", "Memotret / menepuk", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u83_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u83_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参观",
        targetPinyin = "cānguān",
        targetTranslation = "Mengunjungi / tur",
        correctAnswer = "Mengunjungi / tur",
        audioToSpeak = "参观",
        pictureOptions = listOf(
            PictureOption("u83_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u83_s5_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u83_s5_p2_q3_pc1_opt2", "Mengunjungi / tur", "", R.drawable.art_etq_bow, true),
            PictureOption("u83_s5_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u83_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s5_p2_m3_1", "参观", "cānguān", "Mengunjungi / tur"),
            MatchPairItem("u83_s5_p2_m3_2", "观看", "guānkàn", "Menonton / menyaksikan"),
            MatchPairItem("u83_s5_p2_m3_3", "拍", "pāi", "Memotret / menepuk")
        )
    ),

    Exercise(
        id = "u83_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menonton / menyaksikan",
        sentenceWithBlank = "观看 (________)",
        targetHanzi = "观看",
        targetPinyin = "guānkàn",
        correctAnswer = "guankan",
        keyboardKeys = listOf("g", "u", "a", "n", "k", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "观看"
    ),

    Exercise(
        id = "u83_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memotret / menepuk",
        sentenceWithBlank = "拍 (________)",
        targetHanzi = "拍",
        targetPinyin = "pāi",
        correctAnswer = "pai",
        keyboardKeys = listOf("p", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "拍"
    ),

    Exercise(
        id = "u83_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 一起 观看 了 这场 比赛。",
        targetPinyin = "Dàjiā yìqǐ guānkàn le zhèchǎng bǐsài.",
        targetTranslation = "Semua orang bersama-sama menyaksikan pertandingan ini.",
        correctAnswer = "Semua orang bersama-sama menyaksikan pertandingan ini.",
        audioToSpeak = "大家一起观看了这场比赛。",
        options = listOf(
            "Semua orang bersama-sama menyaksikan pertandingan ini.",
            "Pemandangan di sini sungguh indah!",
            "Panorama musim gugur sangat cantik.",
            "Di puncak gunung bisa melihat banyak pemandangan indah."
        )
    ),

    Exercise(
        id = "u83_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妹妹 喜欢 用 手机 拍 风景。",
        targetPinyin = "Mèimei xǐhuan yòng shǒujī pāi fēngjǐng.",
        targetTranslation = "Adik suka memotret pemandangan dengan ponsel.",
        correctAnswer = "Adik suka memotret pemandangan dengan ponsel.",
        illustrationRes = 0,
        audioToSpeak = "妹妹喜欢用手机拍风景。",
        options = listOf(
            "Adik suka memotret pemandangan dengan ponsel.",
            "Semua orang bersama-sama menyaksikan pertandingan ini.",
            "Penginapan ini sangat bersih.",
            "Ayah menonton televisi di ruang tamu."
        )
    ),

    Exercise(
        id = "u83_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang bersama-sama menyaksikan pertandingan ini.",
        targetHanzi = "大家 一起 观看 了 这场 比赛。",
        targetPinyin = "Dàjiā yìqǐ guānkàn le zhèchǎng bǐsài.",
        wordChips = listOf("大家:Dàjiā", "比赛。:bǐsài.", "了:le", "一起:yìqǐ", "这场:zhèchǎng", "观看:guānkàn"),
        correctAnswer = "大家,一起,观看,了,这场,比赛。",
        illustrationRes = 0,
        audioToSpeak = "大家一起观看了这场比赛。"
    ),

    Exercise(
        id = "u83_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik suka memotret pemandangan dengan ponsel.",
        targetHanzi = "妹妹 喜欢 用 手机 拍 风景。",
        targetPinyin = "Mèimei xǐhuan yòng shǒujī pāi fēngjǐng.",
        wordChips = listOf("用:yòng", "喜欢:xǐhuan", "手机:shǒujī", "妹妹:Mèimei", "拍:pāi", "风景。:fēngjǐng."),
        correctAnswer = "妹妹,喜欢,用,手机,拍,风景。",
        audioToSpeak = "妹妹喜欢用手机拍风景。"
    )
)
