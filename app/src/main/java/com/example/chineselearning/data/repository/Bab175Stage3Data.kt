package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage3Part1Exercises = listOf(
    Exercise(
        id = "u175_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我的名片。",
        targetPinyin = "Zhèshì wǒ de míngpiàn.",
        targetTranslation = "Ini adalah kartu nama saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这是:Zhèshì", "名片。:míngpiàn.", "我:wǒ", "的:de"),
        correctAnswer = "这是,我,的,名片。",
        audioToSpeak = "这是我的名片。"
    ),
    Exercise(
        id = "u175_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们交换了礼物。",
        targetPinyin = "Wǒmen jiāohuàn le lǐwù.",
        targetTranslation = "Kami saling bertukar hadiah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("礼物。:lǐwù.", "交换:jiāohuàn", "了:le", "我们:Wǒmen"),
        correctAnswer = "我们,交换,了,礼物。",
        audioToSpeak = "我们交换了礼物。"
    ),
    Exercise(
        id = "u175_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我的名片。",
        targetPinyin = "Zhèshì wǒ de míngpiàn.",
        targetTranslation = "Ini adalah kartu nama saya.",
        sentenceWithBlank = "____ 我 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "名片。:míngpiàn.", "我:wǒ", "的:de"),
        correctAnswer = "这是,名片。",
        audioToSpeak = "这是我的名片。"
    ),
    Exercise(
        id = "u175_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们交换了礼物。",
        targetPinyin = "Wǒmen jiāohuàn le lǐwù.",
        targetTranslation = "Kami saling bertukar hadiah.",
        sentenceWithBlank = "____ 交换 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "礼物。:lǐwù.", "交换:jiāohuàn", "了:le"),
        correctAnswer = "我们,礼物。",
        audioToSpeak = "我们交换了礼物。"
    ),
    Exercise(
        id = "u175_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交往",
        targetPinyin = "jiāowǎng",
        targetTranslation = "Bergaul / berinteraksi",
        correctAnswer = "Bergaul / berinteraksi",
        audioToSpeak = "交往",
        pictureOptions = listOf(
            PictureOption("u175_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u175_s3_p1_opt1_1", "Bergaul / berinteraksi", "", R.drawable.art_two_friends, true),
            PictureOption("u175_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u175_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u175_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交换",
        targetPinyin = "jiāohuàn",
        targetTranslation = "Bertukar",
        correctAnswer = "Bertukar",
        audioToSpeak = "交换",
        pictureOptions = listOf(
            PictureOption("u175_s3_p1_opt2_1", "Bertukar", "", R.drawable.art_hobby_painting, true),
            PictureOption("u175_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u175_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u175_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u175_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名片",
        targetPinyin = "míngpiàn",
        targetTranslation = "Kartu nama",
        correctAnswer = "Kartu nama",
        audioToSpeak = "名片",
        pictureOptions = listOf(
            PictureOption("u175_s3_p1_q3_pc1_opt1", "Kartu nama", "", R.drawable.art_edu_notebook, true),
            PictureOption("u175_s3_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s3_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u175_s3_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u175_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s3_p1_m3_1", "交往", "jiāowǎng", "Bergaul / berinteraksi"),
            MatchPairItem("u175_s3_p1_m3_2", "交换", "jiāohuàn", "Bertukar"),
            MatchPairItem("u175_s3_p1_m3_3", "名片", "míngpiàn", "Kartu nama")
        )
    ),

    Exercise(
        id = "u175_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bergaul / berinteraksi",
        sentenceWithBlank = "交往 (________)",
        targetHanzi = "交往",
        targetPinyin = "jiāowǎng",
        correctAnswer = "jiaowang",
        keyboardKeys = listOf("j", "i", "a", "o", "w", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "交往"
    ),

    Exercise(
        id = "u175_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertukar",
        sentenceWithBlank = "交换 (________)",
        targetHanzi = "交换",
        targetPinyin = "jiāohuàn",
        correctAnswer = "jiaohuan",
        keyboardKeys = listOf("j", "i", "a", "o", "h", "u", "n", "e", "g", "s", "t", "l"),
        audioToSpeak = "交换"
    ),

    Exercise(
        id = "u175_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是 我 的 名片。",
        targetPinyin = "Zhèshì wǒ de míngpiàn.",
        targetTranslation = "Ini adalah kartu nama saya.",
        correctAnswer = "Ini adalah kartu nama saya.",
        audioToSpeak = "这是我的名片。",
        options = listOf(
            "Ini adalah kartu nama saya.",
            "Akhir pekan semua orang suka bermain di luar ruangan.",
            "Kami saling bertukar hadiah.",
            "Saya sangat suka bergaul dengan orang yang ramah."
        )
    ),

    Exercise(
        id = "u175_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 交换 了 礼物。",
        targetPinyin = "Wǒmen jiāohuàn le lǐwù.",
        targetTranslation = "Kami saling bertukar hadiah.",
        correctAnswer = "Kami saling bertukar hadiah.",
        illustrationRes = 0,
        audioToSpeak = "我们交换了礼物。",
        options = listOf(
            "Kami saling bertukar hadiah.",
            "Tampilan luar ponsel ini sangat cantik.",
            "Nama perusahaannya sangat enak didengar.",
            "Bagian luar rumah baru saja dicat baru."
        )
    ),

    Exercise(
        id = "u175_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah kartu nama saya.",
        targetHanzi = "这是 我 的 名片。",
        targetPinyin = "Zhèshì wǒ de míngpiàn.",
        wordChips = listOf("这是:Zhèshì", "名片。:míngpiàn.", "我:wǒ", "的:de"),
        correctAnswer = "这是,我,的,名片。",
        illustrationRes = 0,
        audioToSpeak = "这是我的名片。"
    ),

    Exercise(
        id = "u175_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami saling bertukar hadiah.",
        targetHanzi = "我们 交换 了 礼物。",
        targetPinyin = "Wǒmen jiāohuàn le lǐwù.",
        wordChips = listOf("礼物。:lǐwù.", "交换:jiāohuàn", "了:le", "我们:Wǒmen"),
        correctAnswer = "我们,交换,了,礼物。",
        audioToSpeak = "我们交换了礼物。"
    )
)

val bab175Stage3Part2Exercises = listOf(
    Exercise(
        id = "u175_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交换",
        targetPinyin = "jiāohuàn",
        targetTranslation = "Bertukar",
        correctAnswer = "Bertukar",
        audioToSpeak = "交换",
        pictureOptions = listOf(
            PictureOption("u175_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u175_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u175_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u175_s3_p2_opt1_1", "Bertukar", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u175_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名片",
        targetPinyin = "míngpiàn",
        targetTranslation = "Kartu nama",
        correctAnswer = "Kartu nama",
        audioToSpeak = "名片",
        pictureOptions = listOf(
            PictureOption("u175_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u175_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s3_p2_opt2_1", "Kartu nama", "", R.drawable.art_edu_notebook, true),
            PictureOption("u175_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u175_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交往",
        targetPinyin = "jiāowǎng",
        targetTranslation = "Bergaul / berinteraksi",
        correctAnswer = "Bergaul / berinteraksi",
        audioToSpeak = "交往",
        pictureOptions = listOf(
            PictureOption("u175_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u175_s3_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u175_s3_p2_q3_pc1_opt2", "Bergaul / berinteraksi", "", R.drawable.art_two_friends, true),
            PictureOption("u175_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u175_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s3_p2_m3_1", "交往", "jiāowǎng", "Bergaul / berinteraksi"),
            MatchPairItem("u175_s3_p2_m3_2", "交换", "jiāohuàn", "Bertukar"),
            MatchPairItem("u175_s3_p2_m3_3", "名片", "míngpiàn", "Kartu nama")
        )
    ),

    Exercise(
        id = "u175_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertukar",
        sentenceWithBlank = "交换 (________)",
        targetHanzi = "交换",
        targetPinyin = "jiāohuàn",
        correctAnswer = "jiaohuan",
        keyboardKeys = listOf("j", "i", "a", "o", "h", "u", "n", "e", "g", "s", "t", "l"),
        audioToSpeak = "交换"
    ),

    Exercise(
        id = "u175_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kartu nama",
        sentenceWithBlank = "名片 (________)",
        targetHanzi = "名片",
        targetPinyin = "míngpiàn",
        correctAnswer = "mingpian",
        keyboardKeys = listOf("m", "i", "n", "g", "p", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "名片"
    ),

    Exercise(
        id = "u175_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 和 热情的人 交往。",
        targetPinyin = "Wǒ hěn xǐhuan hé rèqíngderén jiāowǎng.",
        targetTranslation = "Saya sangat suka bergaul dengan orang yang ramah.",
        correctAnswer = "Saya sangat suka bergaul dengan orang yang ramah.",
        audioToSpeak = "我很喜欢和热情的人交往。",
        options = listOf(
            "Saya sangat suka bergaul dengan orang yang ramah.",
            "Ini adalah kartu nama saya.",
            "Kami saling bertukar hadiah.",
            "Setelah bertemu mereka saling bertukar kartu nama."
        )
    ),

    Exercise(
        id = "u175_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "见面 以后 他们 交换 了 名片。",
        targetPinyin = "Jiànmiàn yǐhòu tāmen jiāohuàn le míngpiàn.",
        targetTranslation = "Setelah bertemu mereka saling bertukar kartu nama.",
        correctAnswer = "Setelah bertemu mereka saling bertukar kartu nama.",
        illustrationRes = 0,
        audioToSpeak = "见面以后他们交换了名片。",
        options = listOf(
            "Setelah bertemu mereka saling bertukar kartu nama.",
            "Nama perusahaannya sangat enak didengar.",
            "Bagian luar rumah baru saja dicat baru.",
            "Silakan tuliskan nama hotel ini."
        )
    ),

    Exercise(
        id = "u175_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat suka bergaul dengan orang yang ramah.",
        targetHanzi = "我 很 喜欢 和 热情的人 交往。",
        targetPinyin = "Wǒ hěn xǐhuan hé rèqíngderén jiāowǎng.",
        wordChips = listOf("我:Wǒ", "交往。:jiāowǎng.", "很:hěn", "热情的人:rèqíngderén", "和:hé", "喜欢:xǐhuan"),
        correctAnswer = "我,很,喜欢,和,热情的人,交往。",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢和热情的人交往。"
    ),

    Exercise(
        id = "u175_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah bertemu mereka saling bertukar kartu nama.",
        targetHanzi = "见面 以后 他们 交换 了 名片。",
        targetPinyin = "Jiànmiàn yǐhòu tāmen jiāohuàn le míngpiàn.",
        wordChips = listOf("见面:Jiànmiàn", "交换:jiāohuàn", "以后:yǐhòu", "名片。:míngpiàn.", "了:le", "他们:tāmen"),
        correctAnswer = "见面,以后,他们,交换,了,名片。",
        audioToSpeak = "见面以后他们交换了名片。"
    )
)
