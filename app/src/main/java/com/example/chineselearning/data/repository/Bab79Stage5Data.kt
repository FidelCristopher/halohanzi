package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab79Stage5Part1Exercises = listOf(
    Exercise(
        id = "u79_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你做得真棒！",
        targetPinyin = "Nǐ zuò de zhēn bàng!",
        targetTranslation = "Kamu melakukannya dengan sangat hebat!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "棒！:bàng!", "真:zhēn", "做:zuò", "得:de"),
        correctAnswer = "你,做,得,真,棒！",
        audioToSpeak = "你做得真棒！"
    ),
    Exercise(
        id = "u79_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的中文很厉害。",
        targetPinyin = "Tā de Zhōngwén hěn lìhai.",
        targetTranslation = "Bahasa Mandarinnya sangat hebat.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "厉害。:lìhai.", "中文:Zhōngwén", "很:hěn", "的:de"),
        correctAnswer = "他,的,中文,很,厉害。",
        audioToSpeak = "他的中文很厉害。"
    ),
    Exercise(
        id = "u79_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你做得真棒！",
        targetPinyin = "Nǐ zuò de zhēn bàng!",
        targetTranslation = "Kamu melakukannya dengan sangat hebat!",
        sentenceWithBlank = "____ 做 得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "棒！:bàng!", "真:zhēn", "做:zuò"),
        correctAnswer = "你,棒！",
        audioToSpeak = "你做得真棒！"
    ),
    Exercise(
        id = "u79_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的中文很厉害。",
        targetPinyin = "Tā de Zhōngwén hěn lìhai.",
        targetTranslation = "Bahasa Mandarinnya sangat hebat.",
        sentenceWithBlank = "____ 的 中文 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "厉害。:lìhai.", "中文:Zhōngwén", "很:hěn"),
        correctAnswer = "他,厉害。",
        audioToSpeak = "他的中文很厉害。"
    ),
    Exercise(
        id = "u79_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棒",
        targetPinyin = "bàng",
        targetTranslation = "Hebat / luar biasa",
        correctAnswer = "Hebat / luar biasa",
        audioToSpeak = "棒",
        pictureOptions = listOf(
            PictureOption("u79_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u79_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u79_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u79_s5_p1_opt1_1", "Hebat / luar biasa", "", R.drawable.art_expr_wow, true)
        )
    ),

    Exercise(
        id = "u79_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厉害",
        targetPinyin = "lìhai",
        targetTranslation = "Hebat / dahsyat",
        correctAnswer = "Hebat / dahsyat",
        audioToSpeak = "厉害",
        pictureOptions = listOf(
            PictureOption("u79_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u79_s5_p1_opt2_1", "Hebat / dahsyat", "", R.drawable.art_mod_wrong, true),
            PictureOption("u79_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u79_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u79_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃惊",
        targetPinyin = "chījīng",
        targetTranslation = "Terkejut",
        correctAnswer = "Terkejut",
        audioToSpeak = "吃惊",
        pictureOptions = listOf(
            PictureOption("u79_s5_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u79_s5_p1_q3_pc1_opt3", "Terkejut", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u79_s5_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u79_s5_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u79_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s5_p1_m3_1", "棒", "bàng", "Hebat / luar biasa"),
            MatchPairItem("u79_s5_p1_m3_2", "厉害", "lìhai", "Hebat / dahsyat"),
            MatchPairItem("u79_s5_p1_m3_3", "吃惊", "chījīng", "Terkejut")
        )
    ),

    Exercise(
        id = "u79_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hebat / luar biasa",
        sentenceWithBlank = "棒 (________)",
        targetHanzi = "棒",
        targetPinyin = "bàng",
        correctAnswer = "bang",
        keyboardKeys = listOf("b", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "棒"
    ),

    Exercise(
        id = "u79_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hebat / dahsyat",
        sentenceWithBlank = "厉害 (________)",
        targetHanzi = "厉害",
        targetPinyin = "lìhai",
        correctAnswer = "lihai",
        keyboardKeys = listOf("l", "i", "h", "a", "e", "o", "u", "n", "g", "s", "t", "m"),
        audioToSpeak = "厉害"
    ),

    Exercise(
        id = "u79_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 做 得 真 棒！",
        targetPinyin = "Nǐ zuò de zhēn bàng!",
        targetTranslation = "Kamu melakukannya dengan sangat hebat!",
        correctAnswer = "Kamu melakukannya dengan sangat hebat!",
        audioToSpeak = "你做得真棒！",
        options = listOf(
            "Kamu melakukannya dengan sangat hebat!",
            "Dalam sepuluh menit saya sudah sampai di rumah.",
            "Dia menulis dengan sangat rinci.",
            "Saya menentang rencana ini."
        )
    ),

    Exercise(
        id = "u79_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 中文 很 厉害。",
        targetPinyin = "Tā de Zhōngwén hěn lìhai.",
        targetTranslation = "Bahasa Mandarinnya sangat hebat.",
        correctAnswer = "Bahasa Mandarinnya sangat hebat.",
        illustrationRes = 0,
        audioToSpeak = "他的中文很厉害。",
        options = listOf(
            "Bahasa Mandarinnya sangat hebat.",
            "Mendengar berita ini, saya sangat terkejut.",
            "Ide ini sangat hebat, ayo kita coba.",
            "Hari ini sinar mataharinya sangat bagus."
        )
    ),

    Exercise(
        id = "u79_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu melakukannya dengan sangat hebat!",
        targetHanzi = "你 做 得 真 棒！",
        targetPinyin = "Nǐ zuò de zhēn bàng!",
        wordChips = listOf("你:Nǐ", "棒！:bàng!", "真:zhēn", "做:zuò", "得:de"),
        correctAnswer = "你,做,得,真,棒！",
        illustrationRes = 0,
        audioToSpeak = "你做得真棒！"
    ),

    Exercise(
        id = "u79_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa Mandarinnya sangat hebat.",
        targetHanzi = "他 的 中文 很 厉害。",
        targetPinyin = "Tā de Zhōngwén hěn lìhai.",
        wordChips = listOf("他:Tā", "厉害。:lìhai.", "中文:Zhōngwén", "很:hěn", "的:de"),
        correctAnswer = "他,的,中文,很,厉害。",
        audioToSpeak = "他的中文很厉害。"
    )
)

val bab79Stage5Part2Exercises = listOf(
    Exercise(
        id = "u79_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厉害",
        targetPinyin = "lìhai",
        targetTranslation = "Hebat / dahsyat",
        correctAnswer = "Hebat / dahsyat",
        audioToSpeak = "厉害",
        pictureOptions = listOf(
            PictureOption("u79_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u79_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u79_s5_p2_opt1_1", "Hebat / dahsyat", "", R.drawable.art_mod_wrong, true),
            PictureOption("u79_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u79_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃惊",
        targetPinyin = "chījīng",
        targetTranslation = "Terkejut",
        correctAnswer = "Terkejut",
        audioToSpeak = "吃惊",
        pictureOptions = listOf(
            PictureOption("u79_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u79_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u79_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u79_s5_p2_opt2_1", "Terkejut", "", R.drawable.art_emotion_surprise, true)
        )
    ),

    Exercise(
        id = "u79_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棒",
        targetPinyin = "bàng",
        targetTranslation = "Hebat / luar biasa",
        correctAnswer = "Hebat / luar biasa",
        audioToSpeak = "棒",
        pictureOptions = listOf(
            PictureOption("u79_s5_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u79_s5_p2_q3_pc1_opt3", "Hebat / luar biasa", "", R.drawable.art_expr_wow, true),
            PictureOption("u79_s5_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u79_s5_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u79_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s5_p2_m3_1", "棒", "bàng", "Hebat / luar biasa"),
            MatchPairItem("u79_s5_p2_m3_2", "厉害", "lìhai", "Hebat / dahsyat"),
            MatchPairItem("u79_s5_p2_m3_3", "吃惊", "chījīng", "Terkejut")
        )
    ),

    Exercise(
        id = "u79_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hebat / dahsyat",
        sentenceWithBlank = "厉害 (________)",
        targetHanzi = "厉害",
        targetPinyin = "lìhai",
        correctAnswer = "lihai",
        keyboardKeys = listOf("l", "i", "h", "a", "e", "o", "u", "n", "g", "s", "t", "m"),
        audioToSpeak = "厉害"
    ),

    Exercise(
        id = "u79_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terkejut",
        sentenceWithBlank = "吃惊 (________)",
        targetHanzi = "吃惊",
        targetPinyin = "chījīng",
        correctAnswer = "chijing",
        keyboardKeys = listOf("c", "h", "i", "j", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "吃惊"
    ),

    Exercise(
        id = "u79_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 这个 消息， 我 很 吃惊。",
        targetPinyin = "Tīngdào zhège xiāoxi, wǒ hěn chījīng.",
        targetTranslation = "Mendengar berita ini, saya sangat terkejut.",
        correctAnswer = "Mendengar berita ini, saya sangat terkejut.",
        audioToSpeak = "听到这个消息，我很吃惊。",
        options = listOf(
            "Mendengar berita ini, saya sangat terkejut.",
            "Dia menulis dengan sangat rinci.",
            "Saya menentang rencana ini.",
            "Semua orang punya pendapat berbeda tentang hal ini."
        )
    ),

    Exercise(
        id = "u79_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 主意 真棒， 我们 试试 吧。",
        targetPinyin = "Zhège zhǔyi zhēnbàng, wǒmen shìshi ba.",
        targetTranslation = "Ide ini sangat hebat, ayo kita coba.",
        correctAnswer = "Ide ini sangat hebat, ayo kita coba.",
        illustrationRes = 0,
        audioToSpeak = "这个主意真棒，我们试试吧。",
        options = listOf(
            "Ide ini sangat hebat, ayo kita coba.",
            "Mendengar berita ini, saya sangat terkejut.",
            "Hari ini sinar mataharinya sangat bagus.",
            "Di dinding tergantung sebuah lukisan."
        )
    ),

    Exercise(
        id = "u79_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar berita ini, saya sangat terkejut.",
        targetHanzi = "听到 这个 消息， 我 很 吃惊。",
        targetPinyin = "Tīngdào zhège xiāoxi, wǒ hěn chījīng.",
        wordChips = listOf("吃惊。:chījīng.", "听到:Tīngdào", "我:wǒ", "消息，:xiāoxi,", "很:hěn", "这个:zhège"),
        correctAnswer = "听到,这个,消息，,我,很,吃惊。",
        illustrationRes = 0,
        audioToSpeak = "听到这个消息，我很吃惊。"
    ),

    Exercise(
        id = "u79_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ide ini sangat hebat, ayo kita coba.",
        targetHanzi = "这个 主意 真棒， 我们 试试 吧。",
        targetPinyin = "Zhège zhǔyi zhēnbàng, wǒmen shìshi ba.",
        wordChips = listOf("试试:shìshi", "这个:Zhège", "吧。:ba.", "真棒，:zhēnbàng,", "主意:zhǔyi", "我们:wǒmen"),
        correctAnswer = "这个,主意,真棒，,我们,试试,吧。",
        audioToSpeak = "这个主意真棒，我们试试吧。"
    )
)
