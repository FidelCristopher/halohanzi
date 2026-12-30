package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab121Stage3Part1Exercises = listOf(
    Exercise(
        id = "u121_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我遇到了一位熟人。",
        targetPinyin = "Wǒ yùdào le yíwèi shúrén.",
        targetTranslation = "Saya bertemu seorang kenalan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "遇到:yùdào", "熟人。:shúrén.", "一位:yíwèi", "我:Wǒ"),
        correctAnswer = "我,遇到,了,一位,熟人。",
        audioToSpeak = "我遇到了一位熟人。"
    ),
    Exercise(
        id = "u121_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他没有任何敌人。",
        targetPinyin = "Tā méiyǒu rènhé dírén.",
        targetTranslation = "Dia tidak memiliki musuh sama sekali.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("敌人。:dírén.", "任何:rènhé", "没有:méiyǒu", "他:Tā"),
        correctAnswer = "他,没有,任何,敌人。",
        audioToSpeak = "他没有任何敌人。"
    ),
    Exercise(
        id = "u121_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我遇到了一位熟人。",
        targetPinyin = "Wǒ yùdào le yíwèi shúrén.",
        targetTranslation = "Saya bertemu seorang kenalan.",
        sentenceWithBlank = "____ 遇到 了 一位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "熟人。:shúrén.", "了:le", "遇到:yùdào"),
        correctAnswer = "我,熟人。",
        audioToSpeak = "我遇到了一位熟人。"
    ),
    Exercise(
        id = "u121_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他没有任何敌人。",
        targetPinyin = "Tā méiyǒu rènhé dírén.",
        targetTranslation = "Dia tidak memiliki musuh sama sekali.",
        sentenceWithBlank = "____ 没有 任何 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "敌人。:dírén.", "任何:rènhé", "没有:méiyǒu"),
        correctAnswer = "他,敌人。",
        audioToSpeak = "他没有任何敌人。"
    ),
    Exercise(
        id = "u121_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟人",
        targetPinyin = "shúrén",
        targetTranslation = "Kenalan",
        correctAnswer = "Kenalan",
        audioToSpeak = "熟人",
        pictureOptions = listOf(
            PictureOption("u121_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u121_s3_p1_opt1_1", "Kenalan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u121_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u121_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u121_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敌人",
        targetPinyin = "dírén",
        targetTranslation = "Musuh",
        correctAnswer = "Musuh",
        audioToSpeak = "敌人",
        pictureOptions = listOf(
            PictureOption("u121_s3_p1_opt2_1", "Musuh", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u121_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u121_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u121_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u121_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s3_p1_m3_1", "熟人", "shúrén", "Kenalan"),
            MatchPairItem("u121_s3_p1_m3_2", "敌人", "dírén", "Musuh")
        )
    ),

    Exercise(
        id = "u121_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kenalan",
        sentenceWithBlank = "熟人 (________)",
        targetHanzi = "熟人",
        targetPinyin = "shúrén",
        correctAnswer = "shuren",
        keyboardKeys = listOf("s", "h", "u", "r", "e", "n", "a", "i", "o", "g", "t", "l"),
        audioToSpeak = "熟人"
    ),

    Exercise(
        id = "u121_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Musuh",
        sentenceWithBlank = "敌人 (________)",
        targetHanzi = "敌人",
        targetPinyin = "dírén",
        correctAnswer = "diren",
        keyboardKeys = listOf("d", "i", "r", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "敌人"
    ),

    Exercise(
        id = "u121_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 遇到 了 一位 熟人。",
        targetPinyin = "Wǒ yùdào le yíwèi shúrén.",
        targetTranslation = "Saya bertemu seorang kenalan.",
        correctAnswer = "Saya bertemu seorang kenalan.",
        audioToSpeak = "我遇到了一位熟人。",
        options = listOf(
            "Saya bertemu seorang kenalan.",
            "Tolong jaga baik-baik informasi pribadi Anda.",
            "Dia tidak memiliki musuh sama sekali.",
            "Melihat kenalan di jalan sungguh menyenangkan."
        )
    ),

    Exercise(
        id = "u121_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 没有 任何 敌人。",
        targetPinyin = "Tā méiyǒu rènhé dírén.",
        targetTranslation = "Dia tidak memiliki musuh sama sekali.",
        correctAnswer = "Dia tidak memiliki musuh sama sekali.",
        illustrationRes = 0,
        audioToSpeak = "他没有任何敌人。",
        options = listOf(
            "Dia tidak memiliki musuh sama sekali.",
            "Populasi kota ini sangat banyak.",
            "Pejalan kaki di jalan sangat banyak.",
            "Saya melihatmu di tengah kerumunan."
        )
    ),

    Exercise(
        id = "u121_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bertemu seorang kenalan.",
        targetHanzi = "我 遇到 了 一位 熟人。",
        targetPinyin = "Wǒ yùdào le yíwèi shúrén.",
        wordChips = listOf("了:le", "遇到:yùdào", "熟人。:shúrén.", "一位:yíwèi", "我:Wǒ"),
        correctAnswer = "我,遇到,了,一位,熟人。",
        illustrationRes = 0,
        audioToSpeak = "我遇到了一位熟人。"
    ),

    Exercise(
        id = "u121_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak memiliki musuh sama sekali.",
        targetHanzi = "他 没有 任何 敌人。",
        targetPinyin = "Tā méiyǒu rènhé dírén.",
        wordChips = listOf("敌人。:dírén.", "任何:rènhé", "没有:méiyǒu", "他:Tā"),
        correctAnswer = "他,没有,任何,敌人。",
        audioToSpeak = "他没有任何敌人。"
    )
)

val bab121Stage3Part2Exercises = listOf(
    Exercise(
        id = "u121_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敌人",
        targetPinyin = "dírén",
        targetTranslation = "Musuh",
        correctAnswer = "Musuh",
        audioToSpeak = "敌人",
        pictureOptions = listOf(
            PictureOption("u121_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u121_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u121_s3_p2_opt1_1", "Musuh", "", R.drawable.art_digi_camera, true),
            PictureOption("u121_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u121_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟人",
        targetPinyin = "shúrén",
        targetTranslation = "Kenalan",
        correctAnswer = "Kenalan",
        audioToSpeak = "熟人",
        pictureOptions = listOf(
            PictureOption("u121_s3_p2_q2_pc1_opt1", "Kenalan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u121_s3_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u121_s3_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u121_s3_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u121_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s3_p2_m2_1", "熟人", "shúrén", "Kenalan"),
            MatchPairItem("u121_s3_p2_m2_2", "敌人", "dírén", "Musuh")
        )
    ),

    Exercise(
        id = "u121_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Musuh",
        sentenceWithBlank = "敌人 (________)",
        targetHanzi = "敌人",
        targetPinyin = "dírén",
        correctAnswer = "diren",
        keyboardKeys = listOf("d", "i", "r", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "敌人"
    ),

    Exercise(
        id = "u121_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 街上 看到 熟人 真 高兴。",
        targetPinyin = "Zài jiēshàng kàndào shúrén zhēn gāoxìng.",
        targetTranslation = "Melihat kenalan di jalan sungguh menyenangkan.",
        correctAnswer = "Melihat kenalan di jalan sungguh menyenangkan.",
        audioToSpeak = "在街上看到熟人真高兴。",
        options = listOf(
            "Melihat kenalan di jalan sungguh menyenangkan.",
            "Saya bertemu seorang kenalan.",
            "Dia tidak memiliki musuh sama sekali.",
            "Terkadang diri sendiri adalah musuh terbesar."
        )
    ),

    Exercise(
        id = "u121_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 时候 自己 是 最大的 敌人。",
        targetPinyin = "Yǒu shíhou zìjǐ shì zuìdàde dírén.",
        targetTranslation = "Terkadang diri sendiri adalah musuh terbesar.",
        correctAnswer = "Terkadang diri sendiri adalah musuh terbesar.",
        illustrationRes = 0,
        audioToSpeak = "有时候自己是最大的敌人。",
        options = listOf(
            "Terkadang diri sendiri adalah musuh terbesar.",
            "Pejalan kaki di jalan sangat banyak.",
            "Saya melihatmu di tengah kerumunan.",
            "Saat menyetir harus memperhatikan pejalan kaki di jalan."
        )
    ),

    Exercise(
        id = "u121_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat kenalan di jalan sungguh menyenangkan.",
        targetHanzi = "在 街上 看到 熟人 真 高兴。",
        targetPinyin = "Zài jiēshàng kàndào shúrén zhēn gāoxìng.",
        wordChips = listOf("街上:jiēshàng", "在:Zài", "高兴。:gāoxìng.", "看到:kàndào", "熟人:shúrén", "真:zhēn"),
        correctAnswer = "在,街上,看到,熟人,真,高兴。",
        illustrationRes = 0,
        audioToSpeak = "在街上看到熟人真高兴。"
    ),

    Exercise(
        id = "u121_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terkadang diri sendiri adalah musuh terbesar.",
        targetHanzi = "有 时候 自己 是 最大的 敌人。",
        targetPinyin = "Yǒu shíhou zìjǐ shì zuìdàde dírén.",
        wordChips = listOf("时候:shíhou", "敌人。:dírén.", "自己:zìjǐ", "最大的:zuìdàde", "是:shì", "有:Yǒu"),
        correctAnswer = "有,时候,自己,是,最大的,敌人。",
        audioToSpeak = "有时候自己是最大的敌人。"
    )
)
