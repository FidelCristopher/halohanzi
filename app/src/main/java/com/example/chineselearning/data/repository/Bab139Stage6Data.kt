package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab139Stage6Part1Exercises = listOf(
    Exercise(
        id = "u139_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我早已知道了。",
        targetPinyin = "Wǒ zǎoyǐ zhīdào le.",
        targetTranslation = "Saya sudah tahu sejak lama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("知道:zhīdào", "了。:le.", "我:Wǒ", "早已:zǎoyǐ"),
        correctAnswer = "我,早已,知道,了。",
        audioToSpeak = "我早已知道了。"
    ),
    Exercise(
        id = "u139_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我的相册。",
        targetPinyin = "Zhè shì wǒde xiàngcè.",
        targetTranslation = "Ini adalah album foto saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "相册。:xiàngcè.", "这:Zhè", "我的:wǒde"),
        correctAnswer = "这,是,我的,相册。",
        audioToSpeak = "这是我的相册。"
    ),
    Exercise(
        id = "u139_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我早已知道了。",
        targetPinyin = "Wǒ zǎoyǐ zhīdào le.",
        targetTranslation = "Saya sudah tahu sejak lama.",
        sentenceWithBlank = "____ 早已 知道 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "知道:zhīdào", "早已:zǎoyǐ"),
        correctAnswer = "我,了。",
        audioToSpeak = "我早已知道了。"
    ),
    Exercise(
        id = "u139_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我的相册。",
        targetPinyin = "Zhè shì wǒde xiàngcè.",
        targetTranslation = "Ini adalah album foto saya.",
        sentenceWithBlank = "____ 是 我的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "相册。:xiàngcè.", "是:shì", "我的:wǒde"),
        correctAnswer = "这,相册。",
        audioToSpeak = "这是我的相册。"
    ),
    Exercise(
        id = "u139_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早已",
        targetPinyin = "zǎoyǐ",
        targetTranslation = "sudah sejak lama",
        correctAnswer = "sudah sejak lama",
        audioToSpeak = "早已",
        pictureOptions = listOf(
            PictureOption("u139_s6_p1_opt1_1", "sudah sejak lama", "", R.drawable.art_time_clock, true),
            PictureOption("u139_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u139_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u139_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u139_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "去世",
        targetPinyin = "qùshì",
        targetTranslation = "meninggal dunia",
        correctAnswer = "meninggal dunia",
        audioToSpeak = "去世",
        pictureOptions = listOf(
            PictureOption("u139_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u139_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s6_p1_opt2_1", "meninggal dunia", "", R.drawable.art_tour_travel, true),
            PictureOption("u139_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u139_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相册",
        targetPinyin = "xiàngcè",
        targetTranslation = "album foto",
        correctAnswer = "album foto",
        audioToSpeak = "相册",
        pictureOptions = listOf(
            PictureOption("u139_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s6_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u139_s6_p1_q3_pc1_opt2", "album foto", "", R.drawable.art_digi_camera, true),
            PictureOption("u139_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u139_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s6_p1_m3_1", "早已", "zǎoyǐ", "sudah sejak lama"),
            MatchPairItem("u139_s6_p1_m3_2", "去世", "qùshì", "meninggal dunia"),
            MatchPairItem("u139_s6_p1_m3_3", "相册", "xiàngcè", "album foto")
        )
    ),

    Exercise(
        id = "u139_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah sejak lama",
        sentenceWithBlank = "早已 (________)",
        targetHanzi = "早已",
        targetPinyin = "zǎoyǐ",
        correctAnswer = "zaoyi",
        keyboardKeys = listOf("z", "a", "o", "y", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "早已"
    ),

    Exercise(
        id = "u139_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggal dunia",
        sentenceWithBlank = "去世 (________)",
        targetHanzi = "去世",
        targetPinyin = "qùshì",
        correctAnswer = "qushi",
        keyboardKeys = listOf("q", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "去世"
    ),

    Exercise(
        id = "u139_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 早已 知道 了。",
        targetPinyin = "Wǒ zǎoyǐ zhīdào le.",
        targetTranslation = "Saya sudah tahu sejak lama.",
        correctAnswer = "Saya sudah tahu sejak lama.",
        audioToSpeak = "我早已知道了。",
        options = listOf(
            "Saya sudah tahu sejak lama.",
            "Dia bercerita dengan sangat hidup.",
            "Ini adalah fenomena alam yang umum.",
            "Buku ini ditulis dengan sangat hidup."
        )
    ),

    Exercise(
        id = "u139_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 我的 相册。",
        targetPinyin = "Zhè shì wǒde xiàngcè.",
        targetTranslation = "Ini adalah album foto saya.",
        correctAnswer = "Ini adalah album foto saya.",
        illustrationRes = 0,
        audioToSpeak = "这是我的相册。",
        options = listOf(
            "Ini adalah album foto saya.",
            "Saya sudah tahu sejak lama.",
            "Kakek tua itu meninggal dunia tahun lalu.",
            "Di dalam album foto ada banyak foto bagus."
        )
    ),

    Exercise(
        id = "u139_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah tahu sejak lama.",
        targetHanzi = "我 早已 知道 了。",
        targetPinyin = "Wǒ zǎoyǐ zhīdào le.",
        wordChips = listOf("知道:zhīdào", "了。:le.", "我:Wǒ", "早已:zǎoyǐ"),
        correctAnswer = "我,早已,知道,了。",
        illustrationRes = 0,
        audioToSpeak = "我早已知道了。"
    ),

    Exercise(
        id = "u139_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah album foto saya.",
        targetHanzi = "这 是 我的 相册。",
        targetPinyin = "Zhè shì wǒde xiàngcè.",
        wordChips = listOf("是:shì", "相册。:xiàngcè.", "这:Zhè", "我的:wǒde"),
        correctAnswer = "这,是,我的,相册。",
        audioToSpeak = "这是我的相册。"
    )
)

val bab139Stage6Part2Exercises = listOf(
    Exercise(
        id = "u139_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "去世",
        targetPinyin = "qùshì",
        targetTranslation = "meninggal dunia",
        correctAnswer = "meninggal dunia",
        audioToSpeak = "去世",
        pictureOptions = listOf(
            PictureOption("u139_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u139_s6_p2_opt1_1", "meninggal dunia", "", R.drawable.art_tour_travel, true),
            PictureOption("u139_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u139_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u139_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相册",
        targetPinyin = "xiàngcè",
        targetTranslation = "album foto",
        correctAnswer = "album foto",
        audioToSpeak = "相册",
        pictureOptions = listOf(
            PictureOption("u139_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u139_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u139_s6_p2_opt2_1", "album foto", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u139_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早已",
        targetPinyin = "zǎoyǐ",
        targetTranslation = "sudah sejak lama",
        correctAnswer = "sudah sejak lama",
        audioToSpeak = "早已",
        pictureOptions = listOf(
            PictureOption("u139_s6_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u139_s6_p2_q3_pc1_opt4", "sudah sejak lama", "", R.drawable.art_time_clock, true),
            PictureOption("u139_s6_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u139_s6_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u139_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s6_p2_m3_1", "早已", "zǎoyǐ", "sudah sejak lama"),
            MatchPairItem("u139_s6_p2_m3_2", "去世", "qùshì", "meninggal dunia"),
            MatchPairItem("u139_s6_p2_m3_3", "相册", "xiàngcè", "album foto")
        )
    ),

    Exercise(
        id = "u139_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggal dunia",
        sentenceWithBlank = "去世 (________)",
        targetHanzi = "去世",
        targetPinyin = "qùshì",
        correctAnswer = "qushi",
        keyboardKeys = listOf("q", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "去世"
    ),

    Exercise(
        id = "u139_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "album foto",
        sentenceWithBlank = "相册 (________)",
        targetHanzi = "相册",
        targetPinyin = "xiàngcè",
        correctAnswer = "xiangce",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "相册"
    ),

    Exercise(
        id = "u139_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那位 老 爷爷 去年 去世 了。",
        targetPinyin = "Nàwèi lǎo yéye qùnián qùshì le.",
        targetTranslation = "Kakek tua itu meninggal dunia tahun lalu.",
        correctAnswer = "Kakek tua itu meninggal dunia tahun lalu.",
        audioToSpeak = "那位老爷爷去年去世了。",
        options = listOf(
            "Kakek tua itu meninggal dunia tahun lalu.",
            "Ini adalah fenomena alam yang umum.",
            "Buku ini ditulis dengan sangat hidup.",
            "Kita harus menghindari kesalahan."
        )
    ),

    Exercise(
        id = "u139_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "相册 里 有 很多 好 照片。",
        targetPinyin = "Xiàngcè lǐ yǒu hěnduō hǎo zhàopiàn.",
        targetTranslation = "Di dalam album foto ada banyak foto bagus.",
        correctAnswer = "Di dalam album foto ada banyak foto bagus.",
        illustrationRes = 0,
        audioToSpeak = "相册里有很多好照片。",
        options = listOf(
            "Di dalam album foto ada banyak foto bagus.",
            "Ini adalah album foto saya.",
            "Kakek tua itu meninggal dunia tahun lalu.",
            "Jalan ini sangat lebar."
        )
    ),

    Exercise(
        id = "u139_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek tua itu meninggal dunia tahun lalu.",
        targetHanzi = "那位 老 爷爷 去年 去世 了。",
        targetPinyin = "Nàwèi lǎo yéye qùnián qùshì le.",
        wordChips = listOf("爷爷:yéye", "去年:qùnián", "去世:qùshì", "了。:le.", "老:lǎo", "那位:Nàwèi"),
        correctAnswer = "那位,老,爷爷,去年,去世,了。",
        illustrationRes = 0,
        audioToSpeak = "那位老爷爷去年去世了。"
    ),

    Exercise(
        id = "u139_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam album foto ada banyak foto bagus.",
        targetHanzi = "相册 里 有 很多 好 照片。",
        targetPinyin = "Xiàngcè lǐ yǒu hěnduō hǎo zhàopiàn.",
        wordChips = listOf("相册:Xiàngcè", "照片。:zhàopiàn.", "好:hǎo", "有:yǒu", "很多:hěnduō", "里:lǐ"),
        correctAnswer = "相册,里,有,很多,好,照片。",
        audioToSpeak = "相册里有很多好照片。"
    )
)
