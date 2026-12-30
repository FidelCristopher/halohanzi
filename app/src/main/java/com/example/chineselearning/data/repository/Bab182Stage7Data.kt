package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage7Part1Exercises = listOf(
    Exercise(
        id = "u182_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请看一眼。",
        targetPinyin = "Qǐng kàn yī yǎn.",
        targetTranslation = "Tolong lihat sekilas.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("眼。:yǎn.", "看:kàn", "请:Qǐng", "一:yī"),
        correctAnswer = "请,看,一,眼。",
        audioToSpeak = "请看一眼。"
    ),
    Exercise(
        id = "u182_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他感到很无奈。",
        targetPinyin = "Tā gǎndào hěn wúnài.",
        targetTranslation = "Ia merasa sangat tak berdaya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("感到:gǎndào", "他:Tā", "很:hěn", "无奈。:wúnài."),
        correctAnswer = "他,感到,很,无奈。",
        audioToSpeak = "他感到很无奈。"
    ),
    Exercise(
        id = "u182_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请看一眼。",
        targetPinyin = "Qǐng kàn yī yǎn.",
        targetTranslation = "Tolong lihat sekilas.",
        sentenceWithBlank = "____ 看 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "眼。:yǎn.", "看:kàn", "一:yī"),
        correctAnswer = "请,眼。",
        audioToSpeak = "请看一眼。"
    ),
    Exercise(
        id = "u182_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他感到很无奈。",
        targetPinyin = "Tā gǎndào hěn wúnài.",
        targetTranslation = "Ia merasa sangat tak berdaya.",
        sentenceWithBlank = "____ 感到 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "无奈。:wúnài.", "感到:gǎndào", "很:hěn"),
        correctAnswer = "他,无奈。",
        audioToSpeak = "他感到很无奈。"
    ),
    Exercise(
        id = "u182_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼",
        targetPinyin = "yǎn",
        targetTranslation = "mata",
        correctAnswer = "mata",
        audioToSpeak = "眼",
        pictureOptions = listOf(
            PictureOption("u182_s7_p1_opt1_1", "mata", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u182_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u182_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u182_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无奈",
        targetPinyin = "wúnài",
        targetTranslation = "tak berdaya, terpaksa",
        correctAnswer = "tak berdaya, terpaksa",
        audioToSpeak = "无奈",
        pictureOptions = listOf(
            PictureOption("u182_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u182_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s7_p1_opt2_1", "tak berdaya, terpaksa", "", R.drawable.art_expr_sigh, true)
        )
    ),

    Exercise(
        id = "u182_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s7_p1_m3_1", "眼", "yǎn", "mata"),
            MatchPairItem("u182_s7_p1_m3_2", "无奈", "wúnài", "tak berdaya, terpaksa")
        )
    ),

    Exercise(
        id = "u182_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mata",
        sentenceWithBlank = "眼 (________)",
        targetHanzi = "眼",
        targetPinyin = "yǎn",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "眼"
    ),

    Exercise(
        id = "u182_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak berdaya, terpaksa",
        sentenceWithBlank = "无奈 (________)",
        targetHanzi = "无奈",
        targetPinyin = "wúnài",
        correctAnswer = "wunai",
        keyboardKeys = listOf("w", "u", "n", "a", "i", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "无奈"
    ),

    Exercise(
        id = "u182_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 看 一 眼。",
        targetPinyin = "Qǐng kàn yī yǎn.",
        targetTranslation = "Tolong lihat sekilas.",
        correctAnswer = "Tolong lihat sekilas.",
        audioToSpeak = "请看一眼。",
        options = listOf(
            "Tolong lihat sekilas.",
            "Pariwisata mendorong perkembangan daerah setempat.",
            "Tolong simpan tiket ini.",
            "Saya mendengarkan lagu ini berulang kali."
        )
    ),

    Exercise(
        id = "u182_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 感到 很 无奈。",
        targetPinyin = "Tā gǎndào hěn wúnài.",
        targetTranslation = "Ia merasa sangat tak berdaya.",
        correctAnswer = "Ia merasa sangat tak berdaya.",
        illustrationRes = 0,
        audioToSpeak = "他感到很无奈。",
        options = listOf(
            "Ia merasa sangat tak berdaya.",
            "Di toko buku ada berbagai jenis majalah.",
            "Tolong lihat sekilas.",
            "Saya hanya melihatnya sekilas."
        )
    ),

    Exercise(
        id = "u182_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong lihat sekilas.",
        targetHanzi = "请 看 一 眼。",
        targetPinyin = "Qǐng kàn yī yǎn.",
        wordChips = listOf("眼。:yǎn.", "看:kàn", "请:Qǐng", "一:yī"),
        correctAnswer = "请,看,一,眼。",
        illustrationRes = 0,
        audioToSpeak = "请看一眼。"
    ),

    Exercise(
        id = "u182_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia merasa sangat tak berdaya.",
        targetHanzi = "他 感到 很 无奈。",
        targetPinyin = "Tā gǎndào hěn wúnài.",
        wordChips = listOf("感到:gǎndào", "他:Tā", "很:hěn", "无奈。:wúnài."),
        correctAnswer = "他,感到,很,无奈。",
        audioToSpeak = "他感到很无奈。"
    )
)

val bab182Stage7Part2Exercises = listOf(
    Exercise(
        id = "u182_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无奈",
        targetPinyin = "wúnài",
        targetTranslation = "tak berdaya, terpaksa",
        correctAnswer = "tak berdaya, terpaksa",
        audioToSpeak = "无奈",
        pictureOptions = listOf(
            PictureOption("u182_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u182_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u182_s7_p2_opt1_1", "tak berdaya, terpaksa", "", R.drawable.art_expr_sigh, true)
        )
    ),

    Exercise(
        id = "u182_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼",
        targetPinyin = "yǎn",
        targetTranslation = "mata",
        correctAnswer = "mata",
        audioToSpeak = "眼",
        pictureOptions = listOf(
            PictureOption("u182_s7_p2_q2_pc1_opt4", "mata", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u182_s7_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u182_s7_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s7_p2_q2_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u182_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s7_p2_m2_1", "眼", "yǎn", "mata"),
            MatchPairItem("u182_s7_p2_m2_2", "无奈", "wúnài", "tak berdaya, terpaksa")
        )
    ),

    Exercise(
        id = "u182_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak berdaya, terpaksa",
        sentenceWithBlank = "无奈 (________)",
        targetHanzi = "无奈",
        targetPinyin = "wúnài",
        correctAnswer = "wunai",
        keyboardKeys = listOf("w", "u", "n", "a", "i", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "无奈"
    ),

    Exercise(
        id = "u182_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 只 看了 他 一 眼。",
        targetPinyin = "Wǒ zhǐ kànle tā yī yǎn.",
        targetTranslation = "Saya hanya melihatnya sekilas.",
        correctAnswer = "Saya hanya melihatnya sekilas.",
        audioToSpeak = "我只看了他一眼。",
        options = listOf(
            "Saya hanya melihatnya sekilas.",
            "Tolong simpan tiket ini.",
            "Saya mendengarkan lagu ini berulang kali.",
            "Tolong bantu saya menyalin dokumen ini."
        )
    ),

    Exercise(
        id = "u182_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下雨 了 我们 无奈 只好 回家。",
        targetPinyin = "Xiàyǔ le wǒmen wúnài zhǐhǎo huíjiā.",
        targetTranslation = "Hujan turun, kami terpaksa pulang ke rumah.",
        correctAnswer = "Hujan turun, kami terpaksa pulang ke rumah.",
        illustrationRes = 0,
        audioToSpeak = "下雨了我们无奈只好回家。",
        options = listOf(
            "Hujan turun, kami terpaksa pulang ke rumah.",
            "Tolong lihat sekilas.",
            "Ia merasa sangat tak berdaya.",
            "Saya hanya melihatnya sekilas."
        )
    ),

    Exercise(
        id = "u182_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya hanya melihatnya sekilas.",
        targetHanzi = "我 只 看了 他 一 眼。",
        targetPinyin = "Wǒ zhǐ kànle tā yī yǎn.",
        wordChips = listOf("眼。:yǎn.", "看了:kànle", "一:yī", "只:zhǐ", "他:tā", "我:Wǒ"),
        correctAnswer = "我,只,看了,他,一,眼。",
        illustrationRes = 0,
        audioToSpeak = "我只看了他一眼。"
    ),

    Exercise(
        id = "u182_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan turun, kami terpaksa pulang ke rumah.",
        targetHanzi = "下雨 了 我们 无奈 只好 回家。",
        targetPinyin = "Xiàyǔ le wǒmen wúnài zhǐhǎo huíjiā.",
        wordChips = listOf("回家。:huíjiā.", "下雨:Xiàyǔ", "只好:zhǐhǎo", "我们:wǒmen", "无奈:wúnài", "了:le"),
        correctAnswer = "下雨,了,我们,无奈,只好,回家。",
        audioToSpeak = "下雨了我们无奈只好回家。"
    )
)
