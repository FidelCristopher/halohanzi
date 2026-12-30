package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab126Stage1Part1Exercises = listOf(
    Exercise(
        id = "u126_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大脑很重要。",
        targetPinyin = "Dànǎo hěn zhòngyào.",
        targetTranslation = "Otak sangat penting.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大脑:Dànǎo", "重要。:zhòngyào.", "很:hěn"),
        correctAnswer = "大脑,很,重要。",
        audioToSpeak = "大脑很重要。"
    ),
    Exercise(
        id = "u126_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的肌肉很强壮。",
        targetPinyin = "Tāde jīròu hěn qiángzhuàng.",
        targetTranslation = "Ototnya sangat kuat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "肌肉:jīròu", "他的:Tāde", "强壮。:qiángzhuàng."),
        correctAnswer = "他的,肌肉,很,强壮。",
        audioToSpeak = "他的肌肉很强壮。"
    ),
    Exercise(
        id = "u126_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大脑很重要。",
        targetPinyin = "Dànǎo hěn zhòngyào.",
        targetTranslation = "Otak sangat penting.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大脑:Dànǎo", "重要。:zhòngyào.", "很:hěn", "肌肉:jīròu"),
        correctAnswer = "大脑,重要。",
        audioToSpeak = "大脑很重要。"
    ),
    Exercise(
        id = "u126_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的肌肉很强壮。",
        targetPinyin = "Tāde jīròu hěn qiángzhuàng.",
        targetTranslation = "Ototnya sangat kuat.",
        sentenceWithBlank = "____ 肌肉 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "强壮。:qiángzhuàng.", "很:hěn", "肌肉:jīròu"),
        correctAnswer = "他的,强壮。",
        audioToSpeak = "他的肌肉很强壮。"
    ),
    Exercise(
        id = "u126_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人体",
        targetPinyin = "réntǐ",
        targetTranslation = "tubuh manusia",
        correctAnswer = "tubuh manusia",
        audioToSpeak = "人体",
        pictureOptions = listOf(
            PictureOption("u126_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u126_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u126_s1_p1_opt1_1", "tubuh manusia", "", R.drawable.art_med_healthy, true),
            PictureOption("u126_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u126_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大脑",
        targetPinyin = "dànǎo",
        targetTranslation = "otak",
        correctAnswer = "otak",
        audioToSpeak = "大脑",
        pictureOptions = listOf(
            PictureOption("u126_s1_p1_opt2_1", "otak", "", R.drawable.art_edu_study, true),
            PictureOption("u126_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u126_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u126_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u126_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肌肉",
        targetPinyin = "jīròu",
        targetTranslation = "otot",
        correctAnswer = "otot",
        audioToSpeak = "肌肉",
        pictureOptions = listOf(
            PictureOption("u126_s1_p1_q3_pc1_opt2", "otot", "", R.drawable.art_calendar_clock, true),
            PictureOption("u126_s1_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u126_s1_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u126_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u126_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s1_p1_m3_1", "人体", "réntǐ", "tubuh manusia"),
            MatchPairItem("u126_s1_p1_m3_2", "大脑", "dànǎo", "otak"),
            MatchPairItem("u126_s1_p1_m3_3", "肌肉", "jīròu", "otot")
        )
    ),

    Exercise(
        id = "u126_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tubuh manusia",
        sentenceWithBlank = "人体 (________)",
        targetHanzi = "人体",
        targetPinyin = "réntǐ",
        correctAnswer = "renti",
        keyboardKeys = listOf("r", "e", "n", "t", "i", "a", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "人体"
    ),

    Exercise(
        id = "u126_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "otak",
        sentenceWithBlank = "大脑 (________)",
        targetHanzi = "大脑",
        targetPinyin = "dànǎo",
        correctAnswer = "danao",
        keyboardKeys = listOf("d", "a", "n", "o", "e", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "大脑"
    ),

    Exercise(
        id = "u126_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大脑 很 重要。",
        targetPinyin = "Dànǎo hěn zhòngyào.",
        targetTranslation = "Otak sangat penting.",
        correctAnswer = "Otak sangat penting.",
        audioToSpeak = "大脑很重要。",
        options = listOf(
            "Otak sangat penting.",
            "Pinggang saya sakit hari ini.",
            "Ayah sedang menggendong anak.",
            "Makan terlalu pedas tidak baik untuk lambung."
        )
    ),

    Exercise(
        id = "u126_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他的 肌肉 很 强壮。",
        targetPinyin = "Tāde jīròu hěn qiángzhuàng.",
        targetTranslation = "Ototnya sangat kuat.",
        correctAnswer = "Ototnya sangat kuat.",
        illustrationRes = 0,
        audioToSpeak = "他的肌肉很强壮。",
        options = listOf(
            "Ototnya sangat kuat.",
            "Makan terlalu pedas tidak baik untuk lambung.",
            "Duduk terlalu lama membuat punggung pegal.",
            "Giginya sangat putih."
        )
    ),

    Exercise(
        id = "u126_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Otak sangat penting.",
        targetHanzi = "大脑 很 重要。",
        targetPinyin = "Dànǎo hěn zhòngyào.",
        wordChips = listOf("大脑:Dànǎo", "重要。:zhòngyào.", "很:hěn"),
        correctAnswer = "大脑,很,重要。",
        illustrationRes = 0,
        audioToSpeak = "大脑很重要。"
    ),

    Exercise(
        id = "u126_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ototnya sangat kuat.",
        targetHanzi = "他的 肌肉 很 强壮。",
        targetPinyin = "Tāde jīròu hěn qiángzhuàng.",
        wordChips = listOf("很:hěn", "肌肉:jīròu", "他的:Tāde", "强壮。:qiángzhuàng."),
        correctAnswer = "他的,肌肉,很,强壮。",
        audioToSpeak = "他的肌肉很强壮。"
    )
)

val bab126Stage1Part2Exercises = listOf(
    Exercise(
        id = "u126_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大脑",
        targetPinyin = "dànǎo",
        targetTranslation = "otak",
        correctAnswer = "otak",
        audioToSpeak = "大脑",
        pictureOptions = listOf(
            PictureOption("u126_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u126_s1_p2_opt1_1", "otak", "", R.drawable.art_edu_study, true),
            PictureOption("u126_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u126_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u126_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肌肉",
        targetPinyin = "jīròu",
        targetTranslation = "otot",
        correctAnswer = "otot",
        audioToSpeak = "肌肉",
        pictureOptions = listOf(
            PictureOption("u126_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u126_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u126_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u126_s1_p2_opt2_1", "otot", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u126_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人体",
        targetPinyin = "réntǐ",
        targetTranslation = "tubuh manusia",
        correctAnswer = "tubuh manusia",
        audioToSpeak = "人体",
        pictureOptions = listOf(
            PictureOption("u126_s1_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u126_s1_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u126_s1_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u126_s1_p2_q3_pc1_opt2", "tubuh manusia", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u126_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s1_p2_m3_1", "人体", "réntǐ", "tubuh manusia"),
            MatchPairItem("u126_s1_p2_m3_2", "大脑", "dànǎo", "otak"),
            MatchPairItem("u126_s1_p2_m3_3", "肌肉", "jīròu", "otot")
        )
    ),

    Exercise(
        id = "u126_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "otak",
        sentenceWithBlank = "大脑 (________)",
        targetHanzi = "大脑",
        targetPinyin = "dànǎo",
        correctAnswer = "danao",
        keyboardKeys = listOf("d", "a", "n", "o", "e", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "大脑"
    ),

    Exercise(
        id = "u126_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "otot",
        sentenceWithBlank = "肌肉 (________)",
        targetHanzi = "肌肉",
        targetPinyin = "jīròu",
        correctAnswer = "jirou",
        keyboardKeys = listOf("j", "i", "r", "o", "u", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "肌肉"
    ),

    Exercise(
        id = "u126_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 运动 对 人体 有 好处。",
        targetPinyin = "Duō yùndòng duì réntǐ yǒu hǎochù.",
        targetTranslation = "Banyak berolahraga bermanfaat bagi tubuh manusia.",
        correctAnswer = "Banyak berolahraga bermanfaat bagi tubuh manusia.",
        audioToSpeak = "多运动对人体有好处。",
        options = listOf(
            "Banyak berolahraga bermanfaat bagi tubuh manusia.",
            "Ayah sedang menggendong anak.",
            "Makan terlalu pedas tidak baik untuk lambung.",
            "Duduk terlalu lama membuat punggung pegal."
        )
    ),

    Exercise(
        id = "u126_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每天 睡觉 能 让 大脑 休息。",
        targetPinyin = "Měitiān shuìjiào néng ràng dànǎo xiūxi.",
        targetTranslation = "Tidur setiap hari bisa membuat otak beristirahat.",
        correctAnswer = "Tidur setiap hari bisa membuat otak beristirahat.",
        illustrationRes = 0,
        audioToSpeak = "每天睡觉能让大脑休息。",
        options = listOf(
            "Tidur setiap hari bisa membuat otak beristirahat.",
            "Duduk terlalu lama membuat punggung pegal.",
            "Giginya sangat putih.",
            "Jangan terus menunduk melihat ponsel."
        )
    ),

    Exercise(
        id = "u126_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak berolahraga bermanfaat bagi tubuh manusia.",
        targetHanzi = "多 运动 对 人体 有 好处。",
        targetPinyin = "Duō yùndòng duì réntǐ yǒu hǎochù.",
        wordChips = listOf("运动:yùndòng", "人体:réntǐ", "好处。:hǎochù.", "对:duì", "多:Duō", "有:yǒu"),
        correctAnswer = "多,运动,对,人体,有,好处。",
        illustrationRes = 0,
        audioToSpeak = "多运动对人体有好处。"
    ),

    Exercise(
        id = "u126_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidur setiap hari bisa membuat otak beristirahat.",
        targetHanzi = "每天 睡觉 能 让 大脑 休息。",
        targetPinyin = "Měitiān shuìjiào néng ràng dànǎo xiūxi.",
        wordChips = listOf("每天:Měitiān", "能:néng", "睡觉:shuìjiào", "让:ràng", "休息。:xiūxi.", "大脑:dànǎo"),
        correctAnswer = "每天,睡觉,能,让,大脑,休息。",
        audioToSpeak = "每天睡觉能让大脑休息。"
    )
)
