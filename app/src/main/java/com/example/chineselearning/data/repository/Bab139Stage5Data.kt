package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab139Stage5Part1Exercises = listOf(
    Exercise(
        id = "u139_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要避免错误。",
        targetPinyin = "Wǒmen yào bìmiǎn cuòwù.",
        targetTranslation = "Kita harus menghindari kesalahan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "避免:bìmiǎn", "要:yào", "错误。:cuòwù."),
        correctAnswer = "我们,要,避免,错误。",
        audioToSpeak = "我们要避免错误。"
    ),
    Exercise(
        id = "u139_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "愿你每天开心。",
        targetPinyin = "Yuàn nǐ měitiān kāixīn.",
        targetTranslation = "Semoga kamu bahagia setiap hari.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("每天:měitiān", "开心。:kāixīn.", "你:nǐ", "愿:Yuàn"),
        correctAnswer = "愿,你,每天,开心。",
        audioToSpeak = "愿你每天开心。"
    ),
    Exercise(
        id = "u139_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要避免错误。",
        targetPinyin = "Wǒmen yào bìmiǎn cuòwù.",
        targetTranslation = "Kita harus menghindari kesalahan.",
        sentenceWithBlank = "____ 要 避免 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "错误。:cuòwù.", "避免:bìmiǎn", "要:yào"),
        correctAnswer = "我们,错误。",
        audioToSpeak = "我们要避免错误。"
    ),
    Exercise(
        id = "u139_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "愿你每天开心。",
        targetPinyin = "Yuàn nǐ měitiān kāixīn.",
        targetTranslation = "Semoga kamu bahagia setiap hari.",
        sentenceWithBlank = "____ 你 每天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("愿:Yuàn", "开心。:kāixīn.", "每天:měitiān", "你:nǐ"),
        correctAnswer = "愿,开心。",
        audioToSpeak = "愿你每天开心。"
    ),
    Exercise(
        id = "u139_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "避免",
        targetPinyin = "bìmiǎn",
        targetTranslation = "menghindari",
        correctAnswer = "menghindari",
        audioToSpeak = "避免",
        pictureOptions = listOf(
            PictureOption("u139_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u139_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u139_s5_p1_opt1_1", "menghindari", "", R.drawable.art_cloth_umbrella, true)
        )
    ),

    Exercise(
        id = "u139_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忍",
        targetPinyin = "rěn",
        targetTranslation = "menahan, bersabar",
        correctAnswer = "menahan, bersabar",
        audioToSpeak = "忍",
        pictureOptions = listOf(
            PictureOption("u139_s5_p1_opt2_1", "menahan, bersabar", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u139_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u139_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u139_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u139_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿",
        targetPinyin = "yuàn",
        targetTranslation = "berharap, bersedia",
        correctAnswer = "berharap, bersedia",
        audioToSpeak = "愿",
        pictureOptions = listOf(
            PictureOption("u139_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u139_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u139_s5_p1_q3_pc1_opt2", "berharap, bersedia", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u139_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u139_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s5_p1_m3_1", "避免", "bìmiǎn", "menghindari"),
            MatchPairItem("u139_s5_p1_m3_2", "忍", "rěn", "menahan, bersabar"),
            MatchPairItem("u139_s5_p1_m3_3", "愿", "yuàn", "berharap, bersedia")
        )
    ),

    Exercise(
        id = "u139_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghindari",
        sentenceWithBlank = "避免 (________)",
        targetHanzi = "避免",
        targetPinyin = "bìmiǎn",
        correctAnswer = "bimian",
        keyboardKeys = listOf("b", "i", "m", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "避免"
    ),

    Exercise(
        id = "u139_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menahan, bersabar",
        sentenceWithBlank = "忍 (________)",
        targetHanzi = "忍",
        targetPinyin = "rěn",
        correctAnswer = "ren",
        keyboardKeys = listOf("r", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "忍"
    ),

    Exercise(
        id = "u139_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 避免 错误。",
        targetPinyin = "Wǒmen yào bìmiǎn cuòwù.",
        targetTranslation = "Kita harus menghindari kesalahan.",
        correctAnswer = "Kita harus menghindari kesalahan.",
        audioToSpeak = "我们要避免错误。",
        options = listOf(
            "Kita harus menghindari kesalahan.",
            "Banyak anak muda suka memelihara hewan peliharaan.",
            "Masalah ini selalu ada.",
            "Dia bercerita dengan sangat hidup."
        )
    ),

    Exercise(
        id = "u139_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "愿 你 每天 开心。",
        targetPinyin = "Yuàn nǐ měitiān kāixīn.",
        targetTranslation = "Semoga kamu bahagia setiap hari.",
        correctAnswer = "Semoga kamu bahagia setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "愿你每天开心。",
        options = listOf(
            "Semoga kamu bahagia setiap hari.",
            "Dia tidak tahan lalu tertawa.",
            "Berangkat lebih awal bisa menghindari terlambat.",
            "Saya sudah tahu sejak lama."
        )
    ),

    Exercise(
        id = "u139_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menghindari kesalahan.",
        targetHanzi = "我们 要 避免 错误。",
        targetPinyin = "Wǒmen yào bìmiǎn cuòwù.",
        wordChips = listOf("我们:Wǒmen", "避免:bìmiǎn", "要:yào", "错误。:cuòwù."),
        correctAnswer = "我们,要,避免,错误。",
        illustrationRes = 0,
        audioToSpeak = "我们要避免错误。"
    ),

    Exercise(
        id = "u139_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga kamu bahagia setiap hari.",
        targetHanzi = "愿 你 每天 开心。",
        targetPinyin = "Yuàn nǐ měitiān kāixīn.",
        wordChips = listOf("每天:měitiān", "开心。:kāixīn.", "你:nǐ", "愿:Yuàn"),
        correctAnswer = "愿,你,每天,开心。",
        audioToSpeak = "愿你每天开心。"
    )
)

val bab139Stage5Part2Exercises = listOf(
    Exercise(
        id = "u139_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忍",
        targetPinyin = "rěn",
        targetTranslation = "menahan, bersabar",
        correctAnswer = "menahan, bersabar",
        audioToSpeak = "忍",
        pictureOptions = listOf(
            PictureOption("u139_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u139_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u139_s5_p2_opt1_1", "menahan, bersabar", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u139_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u139_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿",
        targetPinyin = "yuàn",
        targetTranslation = "berharap, bersedia",
        correctAnswer = "berharap, bersedia",
        audioToSpeak = "愿",
        pictureOptions = listOf(
            PictureOption("u139_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u139_s5_p2_opt2_1", "berharap, bersedia", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u139_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u139_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u139_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "避免",
        targetPinyin = "bìmiǎn",
        targetTranslation = "menghindari",
        correctAnswer = "menghindari",
        audioToSpeak = "避免",
        pictureOptions = listOf(
            PictureOption("u139_s5_p2_q3_pc1_opt4", "menghindari", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u139_s5_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u139_s5_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s5_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u139_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s5_p2_m3_1", "避免", "bìmiǎn", "menghindari"),
            MatchPairItem("u139_s5_p2_m3_2", "忍", "rěn", "menahan, bersabar"),
            MatchPairItem("u139_s5_p2_m3_3", "愿", "yuàn", "berharap, bersedia")
        )
    ),

    Exercise(
        id = "u139_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menahan, bersabar",
        sentenceWithBlank = "忍 (________)",
        targetHanzi = "忍",
        targetPinyin = "rěn",
        correctAnswer = "ren",
        keyboardKeys = listOf("r", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "忍"
    ),

    Exercise(
        id = "u139_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berharap, bersedia",
        sentenceWithBlank = "愿 (________)",
        targetHanzi = "愿",
        targetPinyin = "yuàn",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "愿"
    ),

    Exercise(
        id = "u139_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 忍 不 住 笑 了。",
        targetPinyin = "Tā rěn bù zhù xiào le.",
        targetTranslation = "Dia tidak tahan lalu tertawa.",
        correctAnswer = "Dia tidak tahan lalu tertawa.",
        audioToSpeak = "他忍不住笑了。",
        options = listOf(
            "Dia tidak tahan lalu tertawa.",
            "Masalah ini selalu ada.",
            "Dia bercerita dengan sangat hidup.",
            "Ini adalah fenomena alam yang umum."
        )
    ),

    Exercise(
        id = "u139_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早点 出门 可以 避免 迟到。",
        targetPinyin = "Zǎodiǎn chūmén kěyǐ bìmiǎn chídào.",
        targetTranslation = "Berangkat lebih awal bisa menghindari terlambat.",
        correctAnswer = "Berangkat lebih awal bisa menghindari terlambat.",
        illustrationRes = 0,
        audioToSpeak = "早点出门可以避免迟到。",
        options = listOf(
            "Berangkat lebih awal bisa menghindari terlambat.",
            "Dia tidak tahan lalu tertawa.",
            "Saya sudah tahu sejak lama.",
            "Ini adalah album foto saya."
        )
    ),

    Exercise(
        id = "u139_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia tidak tahan lalu tertawa.",
        targetHanzi = "他 忍 不 住 笑 了。",
        targetPinyin = "Tā rěn bù zhù xiào le.",
        wordChips = listOf("不:bù", "了。:le.", "笑:xiào", "住:zhù", "他:Tā", "忍:rěn"),
        correctAnswer = "他,忍,不,住,笑,了。",
        illustrationRes = 0,
        audioToSpeak = "他忍不住笑了。"
    ),

    Exercise(
        id = "u139_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berangkat lebih awal bisa menghindari terlambat.",
        targetHanzi = "早点 出门 可以 避免 迟到。",
        targetPinyin = "Zǎodiǎn chūmén kěyǐ bìmiǎn chídào.",
        wordChips = listOf("出门:chūmén", "避免:bìmiǎn", "可以:kěyǐ", "迟到。:chídào.", "早点:Zǎodiǎn"),
        correctAnswer = "早点,出门,可以,避免,迟到。",
        audioToSpeak = "早点出门可以避免迟到。"
    )
)
