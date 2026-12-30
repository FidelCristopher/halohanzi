package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab79Stage4Part1Exercises = listOf(
    Exercise(
        id = "u79_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他写得很详细。",
        targetPinyin = "Tā xiě de hěn xiángxì.",
        targetTranslation = "Dia menulis dengan sangat rinci.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "详细。:xiángxì.", "得:de", "写:xiě", "很:hěn"),
        correctAnswer = "他,写,得,很,详细。",
        audioToSpeak = "他写得很详细。"
    ),
    Exercise(
        id = "u79_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我反对这个计划。",
        targetPinyin = "Wǒ fǎnduì zhège jìhuà.",
        targetTranslation = "Saya menentang rencana ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:zhège", "计划。:jìhuà.", "我:Wǒ", "反对:fǎnduì"),
        correctAnswer = "我,反对,这个,计划。",
        audioToSpeak = "我反对这个计划。"
    ),
    Exercise(
        id = "u79_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他写得很详细。",
        targetPinyin = "Tā xiě de hěn xiángxì.",
        targetTranslation = "Dia menulis dengan sangat rinci.",
        sentenceWithBlank = "____ 写 得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "详细。:xiángxì.", "得:de", "写:xiě"),
        correctAnswer = "他,详细。",
        audioToSpeak = "他写得很详细。"
    ),
    Exercise(
        id = "u79_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我反对这个计划。",
        targetPinyin = "Wǒ fǎnduì zhège jìhuà.",
        targetTranslation = "Saya menentang rencana ini.",
        sentenceWithBlank = "____ 反对 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "计划。:jìhuà.", "这个:zhège", "反对:fǎnduì"),
        correctAnswer = "我,计划。",
        audioToSpeak = "我反对这个计划。"
    ),
    Exercise(
        id = "u79_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "详细",
        targetPinyin = "xiángxì",
        targetTranslation = "Rinci / detail",
        correctAnswer = "Rinci / detail",
        audioToSpeak = "详细",
        pictureOptions = listOf(
            PictureOption("u79_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u79_s4_p1_opt1_1", "Rinci / detail", "", R.drawable.art_body_height, true),
            PictureOption("u79_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u79_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说法",
        targetPinyin = "shuōfǎ",
        targetTranslation = "Pernyataan / pendapat",
        correctAnswer = "Pernyataan / pendapat",
        audioToSpeak = "说法",
        pictureOptions = listOf(
            PictureOption("u79_s4_p1_opt2_1", "Pernyataan / pendapat", "", R.drawable.art_body_mouth, true),
            PictureOption("u79_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u79_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u79_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u79_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反对",
        targetPinyin = "fǎnduì",
        targetTranslation = "Menentang",
        correctAnswer = "Menentang",
        audioToSpeak = "反对",
        pictureOptions = listOf(
            PictureOption("u79_s4_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u79_s4_p1_q3_pc1_opt4", "Menentang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u79_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u79_s4_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u79_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s4_p1_m3_1", "详细", "xiángxì", "Rinci / detail"),
            MatchPairItem("u79_s4_p1_m3_2", "说法", "shuōfǎ", "Pernyataan / pendapat"),
            MatchPairItem("u79_s4_p1_m3_3", "反对", "fǎnduì", "Menentang")
        )
    ),

    Exercise(
        id = "u79_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rinci / detail",
        sentenceWithBlank = "详细 (________)",
        targetHanzi = "详细",
        targetPinyin = "xiángxì",
        correctAnswer = "xiangxi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "详细"
    ),

    Exercise(
        id = "u79_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pernyataan / pendapat",
        sentenceWithBlank = "说法 (________)",
        targetHanzi = "说法",
        targetPinyin = "shuōfǎ",
        correctAnswer = "shuofa",
        keyboardKeys = listOf("s", "h", "u", "o", "f", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "说法"
    ),

    Exercise(
        id = "u79_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 写 得 很 详细。",
        targetPinyin = "Tā xiě de hěn xiángxì.",
        targetTranslation = "Dia menulis dengan sangat rinci.",
        correctAnswer = "Dia menulis dengan sangat rinci.",
        audioToSpeak = "他写得很详细。",
        options = listOf(
            "Dia menulis dengan sangat rinci.",
            "Jumlah buku-buku ini sangat banyak.",
            "Kita pakai dulu komputer yang ada saat ini ya.",
            "Dalam sepuluh menit saya sudah sampai di rumah."
        )
    ),

    Exercise(
        id = "u79_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 反对 这个 计划。",
        targetPinyin = "Wǒ fǎnduì zhège jìhuà.",
        targetTranslation = "Saya menentang rencana ini.",
        correctAnswer = "Saya menentang rencana ini.",
        illustrationRes = 0,
        audioToSpeak = "我反对这个计划。",
        options = listOf(
            "Saya menentang rencana ini.",
            "Tolong kamu jelaskan lagi secara rinci.",
            "Kamu melakukannya dengan sangat hebat!",
            "Bahasa Mandarinnya sangat hebat."
        )
    ),

    Exercise(
        id = "u79_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menulis dengan sangat rinci.",
        targetHanzi = "他 写 得 很 详细。",
        targetPinyin = "Tā xiě de hěn xiángxì.",
        wordChips = listOf("他:Tā", "详细。:xiángxì.", "得:de", "写:xiě", "很:hěn"),
        correctAnswer = "他,写,得,很,详细。",
        illustrationRes = 0,
        audioToSpeak = "他写得很详细。"
    ),

    Exercise(
        id = "u79_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menentang rencana ini.",
        targetHanzi = "我 反对 这个 计划。",
        targetPinyin = "Wǒ fǎnduì zhège jìhuà.",
        wordChips = listOf("这个:zhège", "计划。:jìhuà.", "我:Wǒ", "反对:fǎnduì"),
        correctAnswer = "我,反对,这个,计划。",
        audioToSpeak = "我反对这个计划。"
    )
)

val bab79Stage4Part2Exercises = listOf(
    Exercise(
        id = "u79_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说法",
        targetPinyin = "shuōfǎ",
        targetTranslation = "Pernyataan / pendapat",
        correctAnswer = "Pernyataan / pendapat",
        audioToSpeak = "说法",
        pictureOptions = listOf(
            PictureOption("u79_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u79_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u79_s4_p2_opt1_1", "Pernyataan / pendapat", "", R.drawable.art_body_mouth, true),
            PictureOption("u79_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u79_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反对",
        targetPinyin = "fǎnduì",
        targetTranslation = "Menentang",
        correctAnswer = "Menentang",
        audioToSpeak = "反对",
        pictureOptions = listOf(
            PictureOption("u79_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u79_s4_p2_opt2_1", "Menentang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u79_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u79_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u79_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "详细",
        targetPinyin = "xiángxì",
        targetTranslation = "Rinci / detail",
        correctAnswer = "Rinci / detail",
        audioToSpeak = "详细",
        pictureOptions = listOf(
            PictureOption("u79_s4_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s4_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u79_s4_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u79_s4_p2_q3_pc1_opt3", "Rinci / detail", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u79_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s4_p2_m3_1", "详细", "xiángxì", "Rinci / detail"),
            MatchPairItem("u79_s4_p2_m3_2", "说法", "shuōfǎ", "Pernyataan / pendapat"),
            MatchPairItem("u79_s4_p2_m3_3", "反对", "fǎnduì", "Menentang")
        )
    ),

    Exercise(
        id = "u79_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pernyataan / pendapat",
        sentenceWithBlank = "说法 (________)",
        targetHanzi = "说法",
        targetPinyin = "shuōfǎ",
        correctAnswer = "shuofa",
        keyboardKeys = listOf("s", "h", "u", "o", "f", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "说法"
    ),

    Exercise(
        id = "u79_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menentang",
        sentenceWithBlank = "反对 (________)",
        targetHanzi = "反对",
        targetPinyin = "fǎnduì",
        correctAnswer = "fandui",
        keyboardKeys = listOf("f", "a", "n", "d", "u", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "反对"
    ),

    Exercise(
        id = "u79_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 对 此 有 不同 说法。",
        targetPinyin = "Dàjiā duì cǐ yǒu bùtóng shuōfǎ.",
        targetTranslation = "Semua orang punya pendapat berbeda tentang hal ini.",
        correctAnswer = "Semua orang punya pendapat berbeda tentang hal ini.",
        audioToSpeak = "大家对此有不同说法。",
        options = listOf(
            "Semua orang punya pendapat berbeda tentang hal ini.",
            "Kita pakai dulu komputer yang ada saat ini ya.",
            "Dalam sepuluh menit saya sudah sampai di rumah.",
            "Dia menulis dengan sangat rinci."
        )
    ),

    Exercise(
        id = "u79_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 你 再 详细 介绍 一下。",
        targetPinyin = "Qǐng nǐ zài xiángxì jièshào yíxià.",
        targetTranslation = "Tolong kamu jelaskan lagi secara rinci.",
        correctAnswer = "Tolong kamu jelaskan lagi secara rinci.",
        illustrationRes = 0,
        audioToSpeak = "请你再详细介绍一下。",
        options = listOf(
            "Tolong kamu jelaskan lagi secara rinci.",
            "Kamu melakukannya dengan sangat hebat!",
            "Bahasa Mandarinnya sangat hebat.",
            "Mendengar berita ini, saya sangat terkejut."
        )
    ),

    Exercise(
        id = "u79_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang punya pendapat berbeda tentang hal ini.",
        targetHanzi = "大家 对 此 有 不同 说法。",
        targetPinyin = "Dàjiā duì cǐ yǒu bùtóng shuōfǎ.",
        wordChips = listOf("大家:Dàjiā", "此:cǐ", "说法。:shuōfǎ.", "有:yǒu", "对:duì", "不同:bùtóng"),
        correctAnswer = "大家,对,此,有,不同,说法。",
        illustrationRes = 0,
        audioToSpeak = "大家对此有不同说法。"
    ),

    Exercise(
        id = "u79_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong kamu jelaskan lagi secara rinci.",
        targetHanzi = "请 你 再 详细 介绍 一下。",
        targetPinyin = "Qǐng nǐ zài xiángxì jièshào yíxià.",
        wordChips = listOf("请:Qǐng", "介绍:jièshào", "再:zài", "详细:xiángxì", "你:nǐ", "一下。:yíxià."),
        correctAnswer = "请,你,再,详细,介绍,一下。",
        audioToSpeak = "请你再详细介绍一下。"
    )
)
