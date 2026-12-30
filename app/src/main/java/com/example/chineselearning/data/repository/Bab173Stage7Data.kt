package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage7Part1Exercises = listOf(
    Exercise(
        id = "u173_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这只小猫很胆小。",
        targetPinyin = "Zhèzhī xiǎomāo hěn dǎnxiǎo.",
        targetTranslation = "Kucing kecil ini sangat penakut.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这只:Zhèzhī", "胆小。:dǎnxiǎo.", "小猫:xiǎomāo", "很:hěn"),
        correctAnswer = "这只,小猫,很,胆小。",
        audioToSpeak = "这只小猫很胆小。"
    ),
    Exercise(
        id = "u173_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "三小于五。",
        targetPinyin = "Sān xiǎoyú wǔ.",
        targetTranslation = "Tiga kurang dari lima.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("三:Sān", "五。:wǔ.", "小于:xiǎoyú"),
        correctAnswer = "三,小于,五。",
        audioToSpeak = "三小于五。"
    ),
    Exercise(
        id = "u173_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这只小猫很胆小。",
        targetPinyin = "Zhèzhī xiǎomāo hěn dǎnxiǎo.",
        targetTranslation = "Kucing kecil ini sangat penakut.",
        sentenceWithBlank = "____ 小猫 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这只:Zhèzhī", "胆小。:dǎnxiǎo.", "小猫:xiǎomāo", "很:hěn"),
        correctAnswer = "这只,胆小。",
        audioToSpeak = "这只小猫很胆小。"
    ),
    Exercise(
        id = "u173_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "三小于五。",
        targetPinyin = "Sān xiǎoyú wǔ.",
        targetTranslation = "Tiga kurang dari lima.",
        sentenceWithBlank = "____ 小于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("三:Sān", "五。:wǔ.", "小于:xiǎoyú", "这只:Zhèzhī"),
        correctAnswer = "三,五。",
        audioToSpeak = "三小于五。"
    ),
    Exercise(
        id = "u173_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胆小",
        targetPinyin = "dǎnxiǎo",
        targetTranslation = "Penakut",
        correctAnswer = "Penakut",
        audioToSpeak = "胆小",
        pictureOptions = listOf(
            PictureOption("u173_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u173_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s7_p1_opt1_1", "Penakut", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u173_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u173_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缩小",
        targetPinyin = "suōxiǎo",
        targetTranslation = "Menyusut / memperkecil",
        correctAnswer = "Menyusut / memperkecil",
        audioToSpeak = "缩小",
        pictureOptions = listOf(
            PictureOption("u173_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u173_s7_p1_opt2_1", "Menyusut / memperkecil", "", R.drawable.art_digi_camera, true),
            PictureOption("u173_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u173_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u173_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小于",
        targetPinyin = "xiǎoyú",
        targetTranslation = "Kurang dari",
        correctAnswer = "Kurang dari",
        audioToSpeak = "小于",
        pictureOptions = listOf(
            PictureOption("u173_s7_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u173_s7_p1_q3_pc1_opt2", "Kurang dari", "", R.drawable.art_etq_bow, true),
            PictureOption("u173_s7_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u173_s7_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u173_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s7_p1_m3_1", "胆小", "dǎnxiǎo", "Penakut"),
            MatchPairItem("u173_s7_p1_m3_2", "缩小", "suōxiǎo", "Menyusut / memperkecil"),
            MatchPairItem("u173_s7_p1_m3_3", "小于", "xiǎoyú", "Kurang dari")
        )
    ),

    Exercise(
        id = "u173_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penakut",
        sentenceWithBlank = "胆小 (________)",
        targetHanzi = "胆小",
        targetPinyin = "dǎnxiǎo",
        correctAnswer = "danxiao",
        keyboardKeys = listOf("d", "a", "n", "x", "i", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "胆小"
    ),

    Exercise(
        id = "u173_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyusut / memperkecil",
        sentenceWithBlank = "缩小 (________)",
        targetHanzi = "缩小",
        targetPinyin = "suōxiǎo",
        correctAnswer = "suoxiao",
        keyboardKeys = listOf("s", "u", "o", "x", "i", "a", "e", "n", "g", "h", "t", "l"),
        audioToSpeak = "缩小"
    ),

    Exercise(
        id = "u173_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这只 小猫 很 胆小。",
        targetPinyin = "Zhèzhī xiǎomāo hěn dǎnxiǎo.",
        targetTranslation = "Kucing kecil ini sangat penakut.",
        correctAnswer = "Kucing kecil ini sangat penakut.",
        audioToSpeak = "这只小猫很胆小。",
        options = listOf(
            "Kucing kecil ini sangat penakut.",
            "Banyak orang asing menyukai seni bela diri Tiongkok.",
            "Film ini sangat menyentuh.",
            "Dia bekerja di stasiun televisi."
        )
    ),

    Exercise(
        id = "u173_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "三 小于 五。",
        targetPinyin = "Sān xiǎoyú wǔ.",
        targetTranslation = "Tiga kurang dari lima.",
        correctAnswer = "Tiga kurang dari lima.",
        illustrationRes = 0,
        audioToSpeak = "三小于五。",
        options = listOf(
            "Tiga kurang dari lima.",
            "Kota kuno ini sungguh sangat berpesona.",
            "Kucing kecil ini sangat penakut.",
            "Tolong perkecil foto ini sedikit."
        )
    ),

    Exercise(
        id = "u173_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kucing kecil ini sangat penakut.",
        targetHanzi = "这只 小猫 很 胆小。",
        targetPinyin = "Zhèzhī xiǎomāo hěn dǎnxiǎo.",
        wordChips = listOf("这只:Zhèzhī", "胆小。:dǎnxiǎo.", "小猫:xiǎomāo", "很:hěn"),
        correctAnswer = "这只,小猫,很,胆小。",
        illustrationRes = 0,
        audioToSpeak = "这只小猫很胆小。"
    ),

    Exercise(
        id = "u173_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiga kurang dari lima.",
        targetHanzi = "三 小于 五。",
        targetPinyin = "Sān xiǎoyú wǔ.",
        wordChips = listOf("三:Sān", "五。:wǔ.", "小于:xiǎoyú"),
        correctAnswer = "三,小于,五。",
        audioToSpeak = "三小于五。"
    )
)

val bab173Stage7Part2Exercises = listOf(
    Exercise(
        id = "u173_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缩小",
        targetPinyin = "suōxiǎo",
        targetTranslation = "Menyusut / memperkecil",
        correctAnswer = "Menyusut / memperkecil",
        audioToSpeak = "缩小",
        pictureOptions = listOf(
            PictureOption("u173_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u173_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u173_s7_p2_opt1_1", "Menyusut / memperkecil", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u173_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小于",
        targetPinyin = "xiǎoyú",
        targetTranslation = "Kurang dari",
        correctAnswer = "Kurang dari",
        audioToSpeak = "小于",
        pictureOptions = listOf(
            PictureOption("u173_s7_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u173_s7_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s7_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u173_s7_p2_opt2_1", "Kurang dari", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u173_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胆小",
        targetPinyin = "dǎnxiǎo",
        targetTranslation = "Penakut",
        correctAnswer = "Penakut",
        audioToSpeak = "胆小",
        pictureOptions = listOf(
            PictureOption("u173_s7_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u173_s7_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s7_p2_q3_pc1_opt3", "Penakut", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u173_s7_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u173_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s7_p2_m3_1", "胆小", "dǎnxiǎo", "Penakut"),
            MatchPairItem("u173_s7_p2_m3_2", "缩小", "suōxiǎo", "Menyusut / memperkecil"),
            MatchPairItem("u173_s7_p2_m3_3", "小于", "xiǎoyú", "Kurang dari")
        )
    ),

    Exercise(
        id = "u173_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyusut / memperkecil",
        sentenceWithBlank = "缩小 (________)",
        targetHanzi = "缩小",
        targetPinyin = "suōxiǎo",
        correctAnswer = "suoxiao",
        keyboardKeys = listOf("s", "u", "o", "x", "i", "a", "e", "n", "g", "h", "t", "l"),
        audioToSpeak = "缩小"
    ),

    Exercise(
        id = "u173_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kurang dari",
        sentenceWithBlank = "小于 (________)",
        targetHanzi = "小于",
        targetPinyin = "xiǎoyú",
        correctAnswer = "xiaoyu",
        keyboardKeys = listOf("x", "i", "a", "o", "y", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "小于"
    ),

    Exercise(
        id = "u173_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这张 照片 缩小 一点。",
        targetPinyin = "Qǐng bǎ zhèzhāng zhàopiàn suōxiǎo yìdiǎn.",
        targetTranslation = "Tolong perkecil foto ini sedikit.",
        correctAnswer = "Tolong perkecil foto ini sedikit.",
        audioToSpeak = "请把这张照片缩小一点。",
        options = listOf(
            "Tolong perkecil foto ini sedikit.",
            "Film ini sangat menyentuh.",
            "Dia bekerja di stasiun televisi.",
            "Saya sangat suka menonton karya film dan televisi sejarah."
        )
    ),

    Exercise(
        id = "u173_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 小时候 很 胆小， 怕 黑。",
        targetPinyin = "Dìdi xiǎoshíhou hěn dǎnxiǎo, pà hēi.",
        targetTranslation = "Adik laki-laki waktu kecil sangat penakut, takut gelap.",
        correctAnswer = "Adik laki-laki waktu kecil sangat penakut, takut gelap.",
        illustrationRes = 0,
        audioToSpeak = "弟弟小时候很胆小，怕黑。",
        options = listOf(
            "Adik laki-laki waktu kecil sangat penakut, takut gelap.",
            "Kucing kecil ini sangat penakut.",
            "Tiga kurang dari lima.",
            "Tolong perkecil foto ini sedikit."
        )
    ),

    Exercise(
        id = "u173_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong perkecil foto ini sedikit.",
        targetHanzi = "请 把 这张 照片 缩小 一点。",
        targetPinyin = "Qǐng bǎ zhèzhāng zhàopiàn suōxiǎo yìdiǎn.",
        wordChips = listOf("一点。:yìdiǎn.", "这张:zhèzhāng", "请:Qǐng", "照片:zhàopiàn", "把:bǎ", "缩小:suōxiǎo"),
        correctAnswer = "请,把,这张,照片,缩小,一点。",
        illustrationRes = 0,
        audioToSpeak = "请把这张照片缩小一点。"
    ),

    Exercise(
        id = "u173_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki waktu kecil sangat penakut, takut gelap.",
        targetHanzi = "弟弟 小时候 很 胆小， 怕 黑。",
        targetPinyin = "Dìdi xiǎoshíhou hěn dǎnxiǎo, pà hēi.",
        wordChips = listOf("很:hěn", "怕:pà", "胆小，:dǎnxiǎo,", "小时候:xiǎoshíhou", "黑。:hēi.", "弟弟:Dìdi"),
        correctAnswer = "弟弟,小时候,很,胆小，,怕,黑。",
        audioToSpeak = "弟弟小时候很胆小，怕黑。"
    )
)
