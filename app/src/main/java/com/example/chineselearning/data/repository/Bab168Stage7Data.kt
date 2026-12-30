package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage7Part1Exercises = listOf(
    Exercise(
        id = "u168_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "从前这里有条河。",
        targetPinyin = "Cóngqián zhèlǐ yǒu tiáohé.",
        targetTranslation = "Dahulu di sini ada sebuah sungai.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "条河。:tiáohé.", "从前:Cóngqián", "这里:zhèlǐ"),
        correctAnswer = "从前,这里,有,条河。",
        audioToSpeak = "从前这里有条河。"
    ),
    Exercise(
        id = "u168_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里美得仿佛画。",
        targetPinyin = "Zhèlǐ měi de fǎngfúhuà.",
        targetTranslation = "Di sini indahnya seolah-olah lukisan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("美:měi", "得:de", "仿佛画。:fǎngfúhuà.", "这里:Zhèlǐ"),
        correctAnswer = "这里,美,得,仿佛画。",
        audioToSpeak = "这里美得仿佛画。"
    ),
    Exercise(
        id = "u168_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "从前这里有条河。",
        targetPinyin = "Cóngqián zhèlǐ yǒu tiáohé.",
        targetTranslation = "Dahulu di sini ada sebuah sungai.",
        sentenceWithBlank = "____ 这里 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("从前:Cóngqián", "条河。:tiáohé.", "有:yǒu", "这里:zhèlǐ"),
        correctAnswer = "从前,条河。",
        audioToSpeak = "从前这里有条河。"
    ),
    Exercise(
        id = "u168_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里美得仿佛画。",
        targetPinyin = "Zhèlǐ měi de fǎngfúhuà.",
        targetTranslation = "Di sini indahnya seolah-olah lukisan.",
        sentenceWithBlank = "____ 美 得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "仿佛画。:fǎngfúhuà.", "美:měi", "得:de"),
        correctAnswer = "这里,仿佛画。",
        audioToSpeak = "这里美得仿佛画。"
    ),
    Exercise(
        id = "u168_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从前",
        targetPinyin = "cóngqián",
        targetTranslation = "Dahulu / sebelumnya",
        correctAnswer = "Dahulu / sebelumnya",
        audioToSpeak = "从前",
        pictureOptions = listOf(
            PictureOption("u168_s7_p1_opt1_1", "Dahulu / sebelumnya", "", R.drawable.art_pos_front, true),
            PictureOption("u168_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u168_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u168_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u168_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仿佛",
        targetPinyin = "fǎngfú",
        targetTranslation = "Seolah-olah",
        correctAnswer = "Seolah-olah",
        audioToSpeak = "仿佛",
        pictureOptions = listOf(
            PictureOption("u168_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u168_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u168_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u168_s7_p1_opt2_1", "Seolah-olah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u168_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正如",
        targetPinyin = "zhèngrú",
        targetTranslation = "Sebagaimana / persis seperti",
        correctAnswer = "Sebagaimana / persis seperti",
        audioToSpeak = "正如",
        pictureOptions = listOf(
            PictureOption("u168_s7_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u168_s7_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u168_s7_p1_q3_pc1_opt3", "Sebagaimana / persis seperti", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s7_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u168_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s7_p1_m3_1", "从前", "cóngqián", "Dahulu / sebelumnya"),
            MatchPairItem("u168_s7_p1_m3_2", "仿佛", "fǎngfú", "Seolah-olah"),
            MatchPairItem("u168_s7_p1_m3_3", "正如", "zhèngrú", "Sebagaimana / persis seperti")
        )
    ),

    Exercise(
        id = "u168_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dahulu / sebelumnya",
        sentenceWithBlank = "从前 (________)",
        targetHanzi = "从前",
        targetPinyin = "cóngqián",
        correctAnswer = "congqian",
        keyboardKeys = listOf("c", "o", "n", "g", "q", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "从前"
    ),

    Exercise(
        id = "u168_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seolah-olah",
        sentenceWithBlank = "仿佛 (________)",
        targetHanzi = "仿佛",
        targetPinyin = "fǎngfú",
        correctAnswer = "fangfu",
        keyboardKeys = listOf("f", "a", "n", "g", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "仿佛"
    ),

    Exercise(
        id = "u168_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从前 这里 有 条河。",
        targetPinyin = "Cóngqián zhèlǐ yǒu tiáohé.",
        targetTranslation = "Dahulu di sini ada sebuah sungai.",
        correctAnswer = "Dahulu di sini ada sebuah sungai.",
        audioToSpeak = "从前这里有条河。",
        options = listOf(
            "Dahulu di sini ada sebuah sungai.",
            "Skala kegiatan ini sungguh tidak kecil.",
            "Saya kebetulan bertemu teman lama.",
            "Kru perjalanan itu sangat ramah."
        )
    ),

    Exercise(
        id = "u168_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 美 得 仿佛画。",
        targetPinyin = "Zhèlǐ měi de fǎngfúhuà.",
        targetTranslation = "Di sini indahnya seolah-olah lukisan.",
        correctAnswer = "Di sini indahnya seolah-olah lukisan.",
        illustrationRes = 0,
        audioToSpeak = "这里美得仿佛画。",
        options = listOf(
            "Di sini indahnya seolah-olah lukisan.",
            "Ibu terus mendesak saya pulang lebih awal.",
            "Dahulu di sini ada sebuah sungai.",
            "Persis seperti yang kamu katakan, hari ini sungguh dingin."
        )
    ),

    Exercise(
        id = "u168_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dahulu di sini ada sebuah sungai.",
        targetHanzi = "从前 这里 有 条河。",
        targetPinyin = "Cóngqián zhèlǐ yǒu tiáohé.",
        wordChips = listOf("有:yǒu", "条河。:tiáohé.", "从前:Cóngqián", "这里:zhèlǐ"),
        correctAnswer = "从前,这里,有,条河。",
        illustrationRes = 0,
        audioToSpeak = "从前这里有条河。"
    ),

    Exercise(
        id = "u168_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini indahnya seolah-olah lukisan.",
        targetHanzi = "这里 美 得 仿佛画。",
        targetPinyin = "Zhèlǐ měi de fǎngfúhuà.",
        wordChips = listOf("美:měi", "得:de", "仿佛画。:fǎngfúhuà.", "这里:Zhèlǐ"),
        correctAnswer = "这里,美,得,仿佛画。",
        audioToSpeak = "这里美得仿佛画。"
    )
)

val bab168Stage7Part2Exercises = listOf(
    Exercise(
        id = "u168_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仿佛",
        targetPinyin = "fǎngfú",
        targetTranslation = "Seolah-olah",
        correctAnswer = "Seolah-olah",
        audioToSpeak = "仿佛",
        pictureOptions = listOf(
            PictureOption("u168_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u168_s7_p2_opt1_1", "Seolah-olah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u168_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u168_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u168_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正如",
        targetPinyin = "zhèngrú",
        targetTranslation = "Sebagaimana / persis seperti",
        correctAnswer = "Sebagaimana / persis seperti",
        audioToSpeak = "正如",
        pictureOptions = listOf(
            PictureOption("u168_s7_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u168_s7_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u168_s7_p2_opt2_1", "Sebagaimana / persis seperti", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s7_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u168_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从前",
        targetPinyin = "cóngqián",
        targetTranslation = "Dahulu / sebelumnya",
        correctAnswer = "Dahulu / sebelumnya",
        audioToSpeak = "从前",
        pictureOptions = listOf(
            PictureOption("u168_s7_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u168_s7_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u168_s7_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u168_s7_p2_q3_pc1_opt3", "Dahulu / sebelumnya", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u168_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s7_p2_m3_1", "从前", "cóngqián", "Dahulu / sebelumnya"),
            MatchPairItem("u168_s7_p2_m3_2", "仿佛", "fǎngfú", "Seolah-olah"),
            MatchPairItem("u168_s7_p2_m3_3", "正如", "zhèngrú", "Sebagaimana / persis seperti")
        )
    ),

    Exercise(
        id = "u168_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seolah-olah",
        sentenceWithBlank = "仿佛 (________)",
        targetHanzi = "仿佛",
        targetPinyin = "fǎngfú",
        correctAnswer = "fangfu",
        keyboardKeys = listOf("f", "a", "n", "g", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "仿佛"
    ),

    Exercise(
        id = "u168_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebagaimana / persis seperti",
        sentenceWithBlank = "正如 (________)",
        targetHanzi = "正如",
        targetPinyin = "zhèngrú",
        correctAnswer = "zhengru",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "r", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "正如"
    ),

    Exercise(
        id = "u168_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "正如 你 说， 今天 真 冷。",
        targetPinyin = "Zhèngrú nǐ shuō, jīntiān zhēn lěng.",
        targetTranslation = "Persis seperti yang kamu katakan, hari ini sungguh dingin.",
        correctAnswer = "Persis seperti yang kamu katakan, hari ini sungguh dingin.",
        audioToSpeak = "正如你说，今天真冷。",
        options = listOf(
            "Persis seperti yang kamu katakan, hari ini sungguh dingin.",
            "Saya kebetulan bertemu teman lama.",
            "Kru perjalanan itu sangat ramah.",
            "Hari ini di jalan saya kebetulan bertemu guru."
        )
    ),

    Exercise(
        id = "u168_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "从前 我 住 在 一个 小村子。",
        targetPinyin = "Cóngqián wǒ zhù zài yígè xiǎocūnzi.",
        targetTranslation = "Dahulu saya tinggal di sebuah desa kecil.",
        correctAnswer = "Dahulu saya tinggal di sebuah desa kecil.",
        illustrationRes = 0,
        audioToSpeak = "从前我住在一个小村子。",
        options = listOf(
            "Dahulu saya tinggal di sebuah desa kecil.",
            "Dahulu di sini ada sebuah sungai.",
            "Di sini indahnya seolah-olah lukisan.",
            "Persis seperti yang kamu katakan, hari ini sungguh dingin."
        )
    ),

    Exercise(
        id = "u168_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persis seperti yang kamu katakan, hari ini sungguh dingin.",
        targetHanzi = "正如 你 说， 今天 真 冷。",
        targetPinyin = "Zhèngrú nǐ shuō, jīntiān zhēn lěng.",
        wordChips = listOf("今天:jīntiān", "真:zhēn", "说，:shuō,", "冷。:lěng.", "你:nǐ", "正如:Zhèngrú"),
        correctAnswer = "正如,你,说，,今天,真,冷。",
        illustrationRes = 0,
        audioToSpeak = "正如你说，今天真冷。"
    ),

    Exercise(
        id = "u168_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dahulu saya tinggal di sebuah desa kecil.",
        targetHanzi = "从前 我 住 在 一个 小村子。",
        targetPinyin = "Cóngqián wǒ zhù zài yígè xiǎocūnzi.",
        wordChips = listOf("我:wǒ", "在:zài", "一个:yígè", "从前:Cóngqián", "小村子。:xiǎocūnzi.", "住:zhù"),
        correctAnswer = "从前,我,住,在,一个,小村子。",
        audioToSpeak = "从前我住在一个小村子。"
    )
)
