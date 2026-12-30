package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage5Part1Exercises = listOf(
    Exercise(
        id = "u62_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起研究一下。",
        targetPinyin = "Wǒmen yìqǐ yánjiū yíxià.",
        targetTranslation = "Mari kita teliti bersama sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一下。:yíxià.", "一起:yìqǐ", "我们:Wǒmen", "研究:yánjiū"),
        correctAnswer = "我们,一起,研究,一下。",
        audioToSpeak = "我们一起研究一下。"
    ),
    Exercise(
        id = "u62_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个做法很好。",
        targetPinyin = "Zhège zuòfǎ hěn hǎo.",
        targetTranslation = "Pendekatan ini sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "做法:zuòfǎ", "这个:Zhège", "好。:hǎo."),
        correctAnswer = "这个,做法,很,好。",
        audioToSpeak = "这个做法很好。"
    ),
    Exercise(
        id = "u62_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起研究一下。",
        targetPinyin = "Wǒmen yìqǐ yánjiū yíxià.",
        targetTranslation = "Mari kita teliti bersama sebentar.",
        sentenceWithBlank = "____ 一起 研究 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "一下。:yíxià.", "一起:yìqǐ", "研究:yánjiū"),
        correctAnswer = "我们,一下。",
        audioToSpeak = "我们一起研究一下。"
    ),
    Exercise(
        id = "u62_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个做法很好。",
        targetPinyin = "Zhège zuòfǎ hěn hǎo.",
        targetTranslation = "Pendekatan ini sangat bagus.",
        sentenceWithBlank = "____ 做法 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好。:hǎo.", "很:hěn", "做法:zuòfǎ"),
        correctAnswer = "这个,好。",
        audioToSpeak = "这个做法很好。"
    ),
    Exercise(
        id = "u62_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研究",
        targetPinyin = "yánjiū",
        targetTranslation = "Meneliti / penelitian",
        correctAnswer = "Meneliti / penelitian",
        audioToSpeak = "研究",
        pictureOptions = listOf(
            PictureOption("u62_s5_p1_opt1_1", "Meneliti / penelitian", "", R.drawable.art_edu_study, true),
            PictureOption("u62_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u62_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u62_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u62_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调查",
        targetPinyin = "diàochá",
        targetTranslation = "Survei / penyelidikan",
        correctAnswer = "Survei / penyelidikan",
        audioToSpeak = "调查",
        pictureOptions = listOf(
            PictureOption("u62_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u62_s5_p1_opt2_1", "Survei / penyelidikan", "", R.drawable.art_search_magnifier, true),
            PictureOption("u62_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u62_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u62_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做法",
        targetPinyin = "zuòfǎ",
        targetTranslation = "Cara / pendekatan",
        correctAnswer = "Cara / pendekatan",
        audioToSpeak = "做法",
        pictureOptions = listOf(
            PictureOption("u62_s5_p1_q3_pc1_opt4", "Cara / pendekatan", "", R.drawable.art_body_mouth, true),
            PictureOption("u62_s5_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u62_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u62_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u62_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s5_p1_m3_1", "研究", "yánjiū", "Meneliti / penelitian"),
            MatchPairItem("u62_s5_p1_m3_2", "调查", "diàochá", "Survei / penyelidikan"),
            MatchPairItem("u62_s5_p1_m3_3", "做法", "zuòfǎ", "Cara / pendekatan")
        )
    ),

    Exercise(
        id = "u62_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meneliti / penelitian",
        sentenceWithBlank = "研究 (________)",
        targetHanzi = "研究",
        targetPinyin = "yánjiū",
        correctAnswer = "yanjiu",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "研究"
    ),

    Exercise(
        id = "u62_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Survei / penyelidikan",
        sentenceWithBlank = "调查 (________)",
        targetHanzi = "调查",
        targetPinyin = "diàochá",
        correctAnswer = "diaocha",
        keyboardKeys = listOf("d", "i", "a", "o", "c", "h", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "调查"
    ),

    Exercise(
        id = "u62_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 研究 一下。",
        targetPinyin = "Wǒmen yìqǐ yánjiū yíxià.",
        targetTranslation = "Mari kita teliti bersama sebentar.",
        correctAnswer = "Mari kita teliti bersama sebentar.",
        audioToSpeak = "我们一起研究一下。",
        options = listOf(
            "Mari kita teliti bersama sebentar.",
            "Melalui kerja keras, dia mendapat nilai tinggi.",
            "Tolong tunjukkan kartu pelajar.",
            "Fakta membuktikan dia benar."
        )
    ),

    Exercise(
        id = "u62_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 做法 很 好。",
        targetPinyin = "Zhège zuòfǎ hěn hǎo.",
        targetTranslation = "Pendekatan ini sangat bagus.",
        correctAnswer = "Pendekatan ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这个做法很好。",
        options = listOf(
            "Pendekatan ini sangat bagus.",
            "Guru meminta kami melakukan survei kecil.",
            "Dia sedang meneliti sejarah Tiongkok.",
            "Dia menggendong tas sekolah."
        )
    ),

    Exercise(
        id = "u62_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita teliti bersama sebentar.",
        targetHanzi = "我们 一起 研究 一下。",
        targetPinyin = "Wǒmen yìqǐ yánjiū yíxià.",
        wordChips = listOf("一下。:yíxià.", "一起:yìqǐ", "我们:Wǒmen", "研究:yánjiū"),
        correctAnswer = "我们,一起,研究,一下。",
        illustrationRes = 0,
        audioToSpeak = "我们一起研究一下。"
    ),

    Exercise(
        id = "u62_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pendekatan ini sangat bagus.",
        targetHanzi = "这个 做法 很 好。",
        targetPinyin = "Zhège zuòfǎ hěn hǎo.",
        wordChips = listOf("很:hěn", "做法:zuòfǎ", "这个:Zhège", "好。:hǎo."),
        correctAnswer = "这个,做法,很,好。",
        audioToSpeak = "这个做法很好。"
    )
)

val bab62Stage5Part2Exercises = listOf(
    Exercise(
        id = "u62_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调查",
        targetPinyin = "diàochá",
        targetTranslation = "Survei / penyelidikan",
        correctAnswer = "Survei / penyelidikan",
        audioToSpeak = "调查",
        pictureOptions = listOf(
            PictureOption("u62_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u62_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u62_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u62_s5_p2_opt1_1", "Survei / penyelidikan", "", R.drawable.art_search_magnifier, true)
        )
    ),

    Exercise(
        id = "u62_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做法",
        targetPinyin = "zuòfǎ",
        targetTranslation = "Cara / pendekatan",
        correctAnswer = "Cara / pendekatan",
        audioToSpeak = "做法",
        pictureOptions = listOf(
            PictureOption("u62_s5_p2_opt2_1", "Cara / pendekatan", "", R.drawable.art_body_mouth, true),
            PictureOption("u62_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u62_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u62_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u62_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研究",
        targetPinyin = "yánjiū",
        targetTranslation = "Meneliti / penelitian",
        correctAnswer = "Meneliti / penelitian",
        audioToSpeak = "研究",
        pictureOptions = listOf(
            PictureOption("u62_s5_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u62_s5_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u62_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u62_s5_p2_q3_pc1_opt1", "Meneliti / penelitian", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u62_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s5_p2_m3_1", "研究", "yánjiū", "Meneliti / penelitian"),
            MatchPairItem("u62_s5_p2_m3_2", "调查", "diàochá", "Survei / penyelidikan"),
            MatchPairItem("u62_s5_p2_m3_3", "做法", "zuòfǎ", "Cara / pendekatan")
        )
    ),

    Exercise(
        id = "u62_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Survei / penyelidikan",
        sentenceWithBlank = "调查 (________)",
        targetHanzi = "调查",
        targetPinyin = "diàochá",
        correctAnswer = "diaocha",
        keyboardKeys = listOf("d", "i", "a", "o", "c", "h", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "调查"
    ),

    Exercise(
        id = "u62_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cara / pendekatan",
        sentenceWithBlank = "做法 (________)",
        targetHanzi = "做法",
        targetPinyin = "zuòfǎ",
        correctAnswer = "zuofa",
        keyboardKeys = listOf("z", "u", "o", "f", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "做法"
    ),

    Exercise(
        id = "u62_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 让 我们 做 小 调查。",
        targetPinyin = "Lǎoshī ràng wǒmen zuò xiǎo diàochá.",
        targetTranslation = "Guru meminta kami melakukan survei kecil.",
        correctAnswer = "Guru meminta kami melakukan survei kecil.",
        audioToSpeak = "老师让我们做小调查。",
        options = listOf(
            "Guru meminta kami melakukan survei kecil.",
            "Tolong tunjukkan kartu pelajar.",
            "Fakta membuktikan dia benar.",
            "Dia akhirnya mencapai targetnya sendiri."
        )
    ),

    Exercise(
        id = "u62_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 正在 研究 中国 的 历史。",
        targetPinyin = "Tā zhèngzài yánjiū Zhōngguó de lìshǐ.",
        targetTranslation = "Dia sedang meneliti sejarah Tiongkok.",
        correctAnswer = "Dia sedang meneliti sejarah Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "他正在研究中国的历史。",
        options = listOf(
            "Dia sedang meneliti sejarah Tiongkok.",
            "Guru meminta kami melakukan survei kecil.",
            "Dia menggendong tas sekolah.",
            "Sesibuk apapun tetap makan."
        )
    ),

    Exercise(
        id = "u62_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru meminta kami melakukan survei kecil.",
        targetHanzi = "老师 让 我们 做 小 调查。",
        targetPinyin = "Lǎoshī ràng wǒmen zuò xiǎo diàochá.",
        wordChips = listOf("做:zuò", "老师:Lǎoshī", "让:ràng", "调查。:diàochá.", "小:xiǎo", "我们:wǒmen"),
        correctAnswer = "老师,让,我们,做,小,调查。",
        illustrationRes = 0,
        audioToSpeak = "老师让我们做小调查。"
    ),

    Exercise(
        id = "u62_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang meneliti sejarah Tiongkok.",
        targetHanzi = "他 正在 研究 中国 的 历史。",
        targetPinyin = "Tā zhèngzài yánjiū Zhōngguó de lìshǐ.",
        wordChips = listOf("正在:zhèngzài", "中国:Zhōngguó", "历史。:lìshǐ.", "他:Tā", "的:de", "研究:yánjiū"),
        correctAnswer = "他,正在,研究,中国,的,历史。",
        audioToSpeak = "他正在研究中国的历史。"
    )
)
