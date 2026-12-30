package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab71Stage7Part1Exercises = listOf(
    Exercise(
        id = "u71_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "赶快走吧！",
        targetPinyin = "Gǎnkuài zǒu ba!",
        targetTranslation = "Ayo cepat berangkat!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("赶快:Gǎnkuài", "吧！:ba!", "走:zǒu"),
        correctAnswer = "赶快,走,吧！",
        audioToSpeak = "赶快走吧！"
    ),
    Exercise(
        id = "u71_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们很重视质量。",
        targetPinyin = "Wǒmen hěn zhòngshì zhìliàng.",
        targetTranslation = "Kami sangat mementingkan kualitas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "我们:Wǒmen", "质量。:zhìliàng.", "重视:zhòngshì"),
        correctAnswer = "我们,很,重视,质量。",
        audioToSpeak = "我们很重视质量。"
    ),
    Exercise(
        id = "u71_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "赶快走吧！",
        targetPinyin = "Gǎnkuài zǒu ba!",
        targetTranslation = "Ayo cepat berangkat!",
        sentenceWithBlank = "____ 走 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("赶快:Gǎnkuài", "吧！:ba!", "走:zǒu", "很:hěn"),
        correctAnswer = "赶快,吧！",
        audioToSpeak = "赶快走吧！"
    ),
    Exercise(
        id = "u71_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们很重视质量。",
        targetPinyin = "Wǒmen hěn zhòngshì zhìliàng.",
        targetTranslation = "Kami sangat mementingkan kualitas.",
        sentenceWithBlank = "____ 很 重视 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "质量。:zhìliàng.", "很:hěn", "重视:zhòngshì"),
        correctAnswer = "我们,质量。",
        audioToSpeak = "我们很重视质量。"
    ),
    Exercise(
        id = "u71_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶快",
        targetPinyin = "gǎnkuài",
        targetTranslation = "Cepat-cepat / segera",
        correctAnswer = "Cepat-cepat / segera",
        audioToSpeak = "赶快",
        pictureOptions = listOf(
            PictureOption("u71_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u71_s7_p1_opt1_1", "Cepat-cepat / segera", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u71_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u71_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u71_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重视",
        targetPinyin = "zhòngshì",
        targetTranslation = "Mementingkan / menghargai",
        correctAnswer = "Mementingkan / menghargai",
        audioToSpeak = "重视",
        pictureOptions = listOf(
            PictureOption("u71_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u71_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u71_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u71_s7_p1_opt2_1", "Mementingkan / menghargai", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u71_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s7_p1_m3_1", "赶快", "gǎnkuài", "Cepat-cepat / segera"),
            MatchPairItem("u71_s7_p1_m3_2", "重视", "zhòngshì", "Mementingkan / menghargai")
        )
    ),

    Exercise(
        id = "u71_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cepat-cepat / segera",
        sentenceWithBlank = "赶快 (________)",
        targetHanzi = "赶快",
        targetPinyin = "gǎnkuài",
        correctAnswer = "gankuai",
        keyboardKeys = listOf("g", "a", "n", "k", "u", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "赶快"
    ),

    Exercise(
        id = "u71_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mementingkan / menghargai",
        sentenceWithBlank = "重视 (________)",
        targetHanzi = "重视",
        targetPinyin = "zhòngshì",
        correctAnswer = "zhongshi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "s", "i", "a", "e", "u", "t", "l"),
        audioToSpeak = "重视"
    ),

    Exercise(
        id = "u71_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "赶快 走 吧！",
        targetPinyin = "Gǎnkuài zǒu ba!",
        targetTranslation = "Ayo cepat berangkat!",
        correctAnswer = "Ayo cepat berangkat!",
        audioToSpeak = "赶快走吧！",
        options = listOf(
            "Ayo cepat berangkat!",
            "Setelah selesai makan saya pergi membayar di kasir.",
            "Apakah kamu punya uang receh?",
            "Paket ekspres saya sudah sampai."
        )
    ),

    Exercise(
        id = "u71_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 很 重视 质量。",
        targetPinyin = "Wǒmen hěn zhòngshì zhìliàng.",
        targetTranslation = "Kami sangat mementingkan kualitas.",
        correctAnswer = "Kami sangat mementingkan kualitas.",
        illustrationRes = 0,
        audioToSpeak = "我们很重视质量。",
        options = listOf(
            "Kami sangat mementingkan kualitas.",
            "Ponsel model ini hanya tersisa sedikit stok.",
            "Ayo cepat berangkat!",
            "Sebentar lagi hujan, ayo cepat-cepat pulang."
        )
    ),

    Exercise(
        id = "u71_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayo cepat berangkat!",
        targetHanzi = "赶快 走 吧！",
        targetPinyin = "Gǎnkuài zǒu ba!",
        wordChips = listOf("赶快:Gǎnkuài", "吧！:ba!", "走:zǒu"),
        correctAnswer = "赶快,走,吧！",
        illustrationRes = 0,
        audioToSpeak = "赶快走吧！"
    ),

    Exercise(
        id = "u71_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sangat mementingkan kualitas.",
        targetHanzi = "我们 很 重视 质量。",
        targetPinyin = "Wǒmen hěn zhòngshì zhìliàng.",
        wordChips = listOf("很:hěn", "我们:Wǒmen", "质量。:zhìliàng.", "重视:zhòngshì"),
        correctAnswer = "我们,很,重视,质量。",
        audioToSpeak = "我们很重视质量。"
    )
)

val bab71Stage7Part2Exercises = listOf(
    Exercise(
        id = "u71_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重视",
        targetPinyin = "zhòngshì",
        targetTranslation = "Mementingkan / menghargai",
        correctAnswer = "Mementingkan / menghargai",
        audioToSpeak = "重视",
        pictureOptions = listOf(
            PictureOption("u71_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u71_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u71_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u71_s7_p2_opt1_1", "Mementingkan / menghargai", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u71_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶快",
        targetPinyin = "gǎnkuài",
        targetTranslation = "Cepat-cepat / segera",
        correctAnswer = "Cepat-cepat / segera",
        audioToSpeak = "赶快",
        pictureOptions = listOf(
            PictureOption("u71_s7_p2_q2_pc1_opt1", "Cepat-cepat / segera", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u71_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u71_s7_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u71_s7_p2_q2_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u71_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s7_p2_m2_1", "赶快", "gǎnkuài", "Cepat-cepat / segera"),
            MatchPairItem("u71_s7_p2_m2_2", "重视", "zhòngshì", "Mementingkan / menghargai")
        )
    ),

    Exercise(
        id = "u71_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mementingkan / menghargai",
        sentenceWithBlank = "重视 (________)",
        targetHanzi = "重视",
        targetPinyin = "zhòngshì",
        correctAnswer = "zhongshi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "s", "i", "a", "e", "u", "t", "l"),
        audioToSpeak = "重视"
    ),

    Exercise(
        id = "u71_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 下雨 了， 我们 赶快 回家。",
        targetPinyin = "Kuài xiàyǔ le, wǒmen gǎnkuài huíjiā.",
        targetTranslation = "Sebentar lagi hujan, ayo cepat-cepat pulang.",
        correctAnswer = "Sebentar lagi hujan, ayo cepat-cepat pulang.",
        audioToSpeak = "快下雨了，我们赶快回家。",
        options = listOf(
            "Sebentar lagi hujan, ayo cepat-cepat pulang.",
            "Apakah kamu punya uang receh?",
            "Paket ekspres saya sudah sampai.",
            "Kualitas barang di toko ini sangat bagus."
        )
    ),

    Exercise(
        id = "u71_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 非常 重视 顾客 的 意见。",
        targetPinyin = "Gōngsī fēicháng zhòngshì gùkè de yìjiàn.",
        targetTranslation = "Perusahaan sangat menghargai pendapat pelanggan.",
        correctAnswer = "Perusahaan sangat menghargai pendapat pelanggan.",
        illustrationRes = 0,
        audioToSpeak = "公司非常重视顾客的意见。",
        options = listOf(
            "Perusahaan sangat menghargai pendapat pelanggan.",
            "Ayo cepat berangkat!",
            "Kami sangat mementingkan kualitas.",
            "Sebentar lagi hujan, ayo cepat-cepat pulang."
        )
    ),

    Exercise(
        id = "u71_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebentar lagi hujan, ayo cepat-cepat pulang.",
        targetHanzi = "快 下雨 了， 我们 赶快 回家。",
        targetPinyin = "Kuài xiàyǔ le, wǒmen gǎnkuài huíjiā.",
        wordChips = listOf("下雨:xiàyǔ", "快:Kuài", "了，:le,", "赶快:gǎnkuài", "我们:wǒmen", "回家。:huíjiā."),
        correctAnswer = "快,下雨,了，,我们,赶快,回家。",
        illustrationRes = 0,
        audioToSpeak = "快下雨了，我们赶快回家。"
    ),

    Exercise(
        id = "u71_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan sangat menghargai pendapat pelanggan.",
        targetHanzi = "公司 非常 重视 顾客 的 意见。",
        targetPinyin = "Gōngsī fēicháng zhòngshì gùkè de yìjiàn.",
        wordChips = listOf("公司:Gōngsī", "顾客:gùkè", "的:de", "意见。:yìjiàn.", "非常:fēicháng", "重视:zhòngshì"),
        correctAnswer = "公司,非常,重视,顾客,的,意见。",
        audioToSpeak = "公司非常重视顾客的意见。"
    )
)
