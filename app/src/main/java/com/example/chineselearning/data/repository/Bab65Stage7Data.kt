package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab65Stage7Part1Exercises = listOf(
    Exercise(
        id = "u65_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的人很友好。",
        targetPinyin = "Zhèlǐ de rén hěn yǒuhǎo.",
        targetTranslation = "Orang-orang di sini sangat ramah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "友好。:yǒuhǎo.", "人:rén", "这里:Zhèlǐ", "的:de"),
        correctAnswer = "这里,的,人,很,友好。",
        audioToSpeak = "这里的人很友好。"
    ),
    Exercise(
        id = "u65_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个故事真好笑。",
        targetPinyin = "Zhège gùshi zhēn hǎoxiào.",
        targetTranslation = "Cerita ini sungguh lucu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "这个:Zhège", "好笑。:hǎoxiào.", "故事:gùshi"),
        correctAnswer = "这个,故事,真,好笑。",
        audioToSpeak = "这个故事真好笑。"
    ),
    Exercise(
        id = "u65_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的人很友好。",
        targetPinyin = "Zhèlǐ de rén hěn yǒuhǎo.",
        targetTranslation = "Orang-orang di sini sangat ramah.",
        sentenceWithBlank = "____ 的 人 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "友好。:yǒuhǎo.", "很:hěn", "人:rén"),
        correctAnswer = "这里,友好。",
        audioToSpeak = "这里的人很友好。"
    ),
    Exercise(
        id = "u65_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个故事真好笑。",
        targetPinyin = "Zhège gùshi zhēn hǎoxiào.",
        targetTranslation = "Cerita ini sungguh lucu.",
        sentenceWithBlank = "____ 故事 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好笑。:hǎoxiào.", "真:zhēn", "故事:gùshi"),
        correctAnswer = "这个,好笑。",
        audioToSpeak = "这个故事真好笑。"
    ),
    Exercise(
        id = "u65_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "友好",
        targetPinyin = "yǒuhǎo",
        targetTranslation = "Ramah / bersahabat",
        correctAnswer = "Ramah / bersahabat",
        audioToSpeak = "友好",
        pictureOptions = listOf(
            PictureOption("u65_s7_p1_opt1_1", "Ramah / bersahabat", "", R.drawable.art_two_friends, true),
            PictureOption("u65_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u65_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u65_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u65_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好笑",
        targetPinyin = "hǎoxiào",
        targetTranslation = "Lucu / menggelikan",
        correctAnswer = "Lucu / menggelikan",
        audioToSpeak = "好笑",
        pictureOptions = listOf(
            PictureOption("u65_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u65_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u65_s7_p1_opt2_1", "Lucu / menggelikan", "", R.drawable.art_body_face, true),
            PictureOption("u65_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u65_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s7_p1_m3_1", "友好", "yǒuhǎo", "Ramah / bersahabat"),
            MatchPairItem("u65_s7_p1_m3_2", "好笑", "hǎoxiào", "Lucu / menggelikan")
        )
    ),

    Exercise(
        id = "u65_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ramah / bersahabat",
        sentenceWithBlank = "友好 (________)",
        targetHanzi = "友好",
        targetPinyin = "yǒuhǎo",
        correctAnswer = "youhao",
        keyboardKeys = listOf("y", "o", "u", "h", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "友好"
    ),

    Exercise(
        id = "u65_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lucu / menggelikan",
        sentenceWithBlank = "好笑 (________)",
        targetHanzi = "好笑",
        targetPinyin = "hǎoxiào",
        correctAnswer = "haoxiao",
        keyboardKeys = listOf("h", "a", "o", "x", "i", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "好笑"
    ),

    Exercise(
        id = "u65_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 人 很 友好。",
        targetPinyin = "Zhèlǐ de rén hěn yǒuhǎo.",
        targetTranslation = "Orang-orang di sini sangat ramah.",
        correctAnswer = "Orang-orang di sini sangat ramah.",
        audioToSpeak = "这里的人很友好。",
        options = listOf(
            "Orang-orang di sini sangat ramah.",
            "Kejadian ini memberi kesan mendalam bagi saya.",
            "Hari ini sungguh tak terlupakan!",
            "Ini adalah kenangan yang indah."
        )
    ),

    Exercise(
        id = "u65_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 故事 真 好笑。",
        targetPinyin = "Zhège gùshi zhēn hǎoxiào.",
        targetTranslation = "Cerita ini sungguh lucu.",
        correctAnswer = "Cerita ini sungguh lucu.",
        illustrationRes = 0,
        audioToSpeak = "这个故事真好笑。",
        options = listOf(
            "Cerita ini sungguh lucu.",
            "Tolong ingatkan saya membawa laptop besok.",
            "Orang-orang di sini sangat ramah.",
            "Teman baru itu sangat ramah kepada semua orang."
        )
    ),

    Exercise(
        id = "u65_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang-orang di sini sangat ramah.",
        targetHanzi = "这里 的 人 很 友好。",
        targetPinyin = "Zhèlǐ de rén hěn yǒuhǎo.",
        wordChips = listOf("很:hěn", "友好。:yǒuhǎo.", "人:rén", "这里:Zhèlǐ", "的:de"),
        correctAnswer = "这里,的,人,很,友好。",
        illustrationRes = 0,
        audioToSpeak = "这里的人很友好。"
    ),

    Exercise(
        id = "u65_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cerita ini sungguh lucu.",
        targetHanzi = "这个 故事 真 好笑。",
        targetPinyin = "Zhège gùshi zhēn hǎoxiào.",
        wordChips = listOf("真:zhēn", "这个:Zhège", "好笑。:hǎoxiào.", "故事:gùshi"),
        correctAnswer = "这个,故事,真,好笑。",
        audioToSpeak = "这个故事真好笑。"
    )
)

val bab65Stage7Part2Exercises = listOf(
    Exercise(
        id = "u65_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好笑",
        targetPinyin = "hǎoxiào",
        targetTranslation = "Lucu / menggelikan",
        correctAnswer = "Lucu / menggelikan",
        audioToSpeak = "好笑",
        pictureOptions = listOf(
            PictureOption("u65_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u65_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u65_s7_p2_opt1_1", "Lucu / menggelikan", "", R.drawable.art_body_face, true),
            PictureOption("u65_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u65_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "友好",
        targetPinyin = "yǒuhǎo",
        targetTranslation = "Ramah / bersahabat",
        correctAnswer = "Ramah / bersahabat",
        audioToSpeak = "友好",
        pictureOptions = listOf(
            PictureOption("u65_s7_p2_q2_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u65_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u65_s7_p2_q2_pc1_opt4", "Ramah / bersahabat", "", R.drawable.art_two_friends, true),
            PictureOption("u65_s7_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u65_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s7_p2_m2_1", "友好", "yǒuhǎo", "Ramah / bersahabat"),
            MatchPairItem("u65_s7_p2_m2_2", "好笑", "hǎoxiào", "Lucu / menggelikan")
        )
    ),

    Exercise(
        id = "u65_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lucu / menggelikan",
        sentenceWithBlank = "好笑 (________)",
        targetHanzi = "好笑",
        targetPinyin = "hǎoxiào",
        correctAnswer = "haoxiao",
        keyboardKeys = listOf("h", "a", "o", "x", "i", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "好笑"
    ),

    Exercise(
        id = "u65_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 同学 对 大家 非常 友好。",
        targetPinyin = "Xīn tóngxué duì dàjiā fēicháng yǒuhǎo.",
        targetTranslation = "Teman baru itu sangat ramah kepada semua orang.",
        correctAnswer = "Teman baru itu sangat ramah kepada semua orang.",
        audioToSpeak = "新同学对大家非常友好。",
        options = listOf(
            "Teman baru itu sangat ramah kepada semua orang.",
            "Hari ini sungguh tak terlupakan!",
            "Ini adalah kenangan yang indah.",
            "Ceritakan perasaanmu datang ke Tiongkok."
        )
    ),

    Exercise(
        id = "u65_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 讲 的 笑话 非常 好笑。",
        targetPinyin = "Tā jiǎng de xiàohua fēicháng hǎoxiào.",
        targetTranslation = "Lelucon yang dia ceritakan sangat lucu.",
        correctAnswer = "Lelucon yang dia ceritakan sangat lucu.",
        illustrationRes = 0,
        audioToSpeak = "他讲的笑话非常好笑。",
        options = listOf(
            "Lelucon yang dia ceritakan sangat lucu.",
            "Orang-orang di sini sangat ramah.",
            "Cerita ini sungguh lucu.",
            "Teman baru itu sangat ramah kepada semua orang."
        )
    ),

    Exercise(
        id = "u65_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman baru itu sangat ramah kepada semua orang.",
        targetHanzi = "新 同学 对 大家 非常 友好。",
        targetPinyin = "Xīn tóngxué duì dàjiā fēicháng yǒuhǎo.",
        wordChips = listOf("大家:dàjiā", "同学:tóngxué", "友好。:yǒuhǎo.", "非常:fēicháng", "新:Xīn", "对:duì"),
        correctAnswer = "新,同学,对,大家,非常,友好。",
        illustrationRes = 0,
        audioToSpeak = "新同学对大家非常友好。"
    ),

    Exercise(
        id = "u65_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lelucon yang dia ceritakan sangat lucu.",
        targetHanzi = "他 讲 的 笑话 非常 好笑。",
        targetPinyin = "Tā jiǎng de xiàohua fēicháng hǎoxiào.",
        wordChips = listOf("讲:jiǎng", "笑话:xiàohua", "他:Tā", "非常:fēicháng", "好笑。:hǎoxiào.", "的:de"),
        correctAnswer = "他,讲,的,笑话,非常,好笑。",
        audioToSpeak = "他讲的笑话非常好笑。"
    )
)
