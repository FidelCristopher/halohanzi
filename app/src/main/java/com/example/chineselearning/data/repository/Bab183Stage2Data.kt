package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage2Part1Exercises = listOf(
    Exercise(
        id = "u183_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我正在处理工作。",
        targetPinyin = "Wǒ zhèngzài chǔlǐ gōngzuò.",
        targetTranslation = "Saya sedang menangani pekerjaan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("处理:chǔlǐ", "正在:zhèngzài", "工作。:gōngzuò.", "我:Wǒ"),
        correctAnswer = "我,正在,处理,工作。",
        audioToSpeak = "我正在处理工作。"
    ),
    Exercise(
        id = "u183_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很容易处。",
        targetPinyin = "Tā hěn róngyì chǔ.",
        targetTranslation = "Ia sangat mudah diajak bergaul.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("处。:chǔ.", "很:hěn", "他:Tā", "容易:róngyì"),
        correctAnswer = "他,很,容易,处。",
        audioToSpeak = "他很容易处。"
    ),
    Exercise(
        id = "u183_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我正在处理工作。",
        targetPinyin = "Wǒ zhèngzài chǔlǐ gōngzuò.",
        targetTranslation = "Saya sedang menangani pekerjaan.",
        sentenceWithBlank = "____ 正在 处理 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "工作。:gōngzuò.", "处理:chǔlǐ", "正在:zhèngzài"),
        correctAnswer = "我,工作。",
        audioToSpeak = "我正在处理工作。"
    ),
    Exercise(
        id = "u183_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很容易处。",
        targetPinyin = "Tā hěn róngyì chǔ.",
        targetTranslation = "Ia sangat mudah diajak bergaul.",
        sentenceWithBlank = "____ 很 容易 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "处。:chǔ.", "很:hěn", "容易:róngyì"),
        correctAnswer = "他,处。",
        audioToSpeak = "他很容易处。"
    ),
    Exercise(
        id = "u183_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处",
        targetPinyin = "chǔ",
        targetTranslation = "bergaul",
        correctAnswer = "bergaul",
        audioToSpeak = "处",
        pictureOptions = listOf(
            PictureOption("u183_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u183_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s2_p1_opt1_1", "bergaul", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u183_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处理",
        targetPinyin = "chǔlǐ",
        targetTranslation = "menangani, menyelesaikan",
        correctAnswer = "menangani, menyelesaikan",
        audioToSpeak = "处理",
        pictureOptions = listOf(
            PictureOption("u183_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u183_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u183_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u183_s2_p1_opt2_1", "menangani, menyelesaikan", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u183_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应对",
        targetPinyin = "yìngduì",
        targetTranslation = "menghadapi, menyikapi",
        correctAnswer = "menghadapi, menyikapi",
        audioToSpeak = "应对",
        pictureOptions = listOf(
            PictureOption("u183_s2_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u183_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s2_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u183_s2_p1_q3_pc1_opt2", "menghadapi, menyikapi", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u183_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s2_p1_m3_1", "处", "chǔ", "bergaul"),
            MatchPairItem("u183_s2_p1_m3_2", "处理", "chǔlǐ", "menangani, menyelesaikan"),
            MatchPairItem("u183_s2_p1_m3_3", "应对", "yìngduì", "menghadapi, menyikapi")
        )
    ),

    Exercise(
        id = "u183_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergaul",
        sentenceWithBlank = "处 (________)",
        targetHanzi = "处",
        targetPinyin = "chǔ",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "处"
    ),

    Exercise(
        id = "u183_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangani, menyelesaikan",
        sentenceWithBlank = "处理 (________)",
        targetHanzi = "处理",
        targetPinyin = "chǔlǐ",
        correctAnswer = "chuli",
        keyboardKeys = listOf("c", "h", "u", "l", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "处理"
    ),

    Exercise(
        id = "u183_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 正在 处理 工作。",
        targetPinyin = "Wǒ zhèngzài chǔlǐ gōngzuò.",
        targetTranslation = "Saya sedang menangani pekerjaan.",
        correctAnswer = "Saya sedang menangani pekerjaan.",
        audioToSpeak = "我正在处理工作。",
        options = listOf(
            "Saya sedang menangani pekerjaan.",
            "Kita harus menghadapi kesulitan dengan tenang.",
            "Urusan ini sudah selesai ditangani.",
            "Kita bertindak sekarang juga."
        )
    ),

    Exercise(
        id = "u183_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 很 容易 处。",
        targetPinyin = "Tā hěn róngyì chǔ.",
        targetTranslation = "Ia sangat mudah diajak bergaul.",
        correctAnswer = "Ia sangat mudah diajak bergaul.",
        illustrationRes = 0,
        audioToSpeak = "他很容易处。",
        options = listOf(
            "Ia sangat mudah diajak bergaul.",
            "Semua orang bersama-sama mulai memasak.",
            "Ia bekerja terus-menerus selama lima jam.",
            "Beberapa hari ini hujan berturut-turut sangat dingin."
        )
    ),

    Exercise(
        id = "u183_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang menangani pekerjaan.",
        targetHanzi = "我 正在 处理 工作。",
        targetPinyin = "Wǒ zhèngzài chǔlǐ gōngzuò.",
        wordChips = listOf("处理:chǔlǐ", "正在:zhèngzài", "工作。:gōngzuò.", "我:Wǒ"),
        correctAnswer = "我,正在,处理,工作。",
        illustrationRes = 0,
        audioToSpeak = "我正在处理工作。"
    ),

    Exercise(
        id = "u183_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia sangat mudah diajak bergaul.",
        targetHanzi = "他 很 容易 处。",
        targetPinyin = "Tā hěn róngyì chǔ.",
        wordChips = listOf("处。:chǔ.", "很:hěn", "他:Tā", "容易:róngyì"),
        correctAnswer = "他,很,容易,处。",
        audioToSpeak = "他很容易处。"
    )
)

val bab183Stage2Part2Exercises = listOf(
    Exercise(
        id = "u183_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处理",
        targetPinyin = "chǔlǐ",
        targetTranslation = "menangani, menyelesaikan",
        correctAnswer = "menangani, menyelesaikan",
        audioToSpeak = "处理",
        pictureOptions = listOf(
            PictureOption("u183_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u183_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u183_s2_p2_opt1_1", "menangani, menyelesaikan", "", R.drawable.art_edu_study, true),
            PictureOption("u183_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u183_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应对",
        targetPinyin = "yìngduì",
        targetTranslation = "menghadapi, menyikapi",
        correctAnswer = "menghadapi, menyikapi",
        audioToSpeak = "应对",
        pictureOptions = listOf(
            PictureOption("u183_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u183_s2_p2_opt2_1", "menghadapi, menyikapi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u183_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u183_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处",
        targetPinyin = "chǔ",
        targetTranslation = "bergaul",
        correctAnswer = "bergaul",
        audioToSpeak = "处",
        pictureOptions = listOf(
            PictureOption("u183_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u183_s2_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s2_p2_q3_pc1_opt4", "bergaul", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u183_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s2_p2_m3_1", "处", "chǔ", "bergaul"),
            MatchPairItem("u183_s2_p2_m3_2", "处理", "chǔlǐ", "menangani, menyelesaikan"),
            MatchPairItem("u183_s2_p2_m3_3", "应对", "yìngduì", "menghadapi, menyikapi")
        )
    ),

    Exercise(
        id = "u183_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangani, menyelesaikan",
        sentenceWithBlank = "处理 (________)",
        targetHanzi = "处理",
        targetPinyin = "chǔlǐ",
        correctAnswer = "chuli",
        keyboardKeys = listOf("c", "h", "u", "l", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "处理"
    ),

    Exercise(
        id = "u183_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadapi, menyikapi",
        sentenceWithBlank = "应对 (________)",
        targetHanzi = "应对",
        targetPinyin = "yìngduì",
        correctAnswer = "yingdui",
        keyboardKeys = listOf("y", "i", "n", "g", "d", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "应对"
    ),

    Exercise(
        id = "u183_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 冷静 应对 困难。",
        targetPinyin = "Wǒmen yào lěngjìng yìngduì kùnnan.",
        targetTranslation = "Kita harus menghadapi kesulitan dengan tenang.",
        correctAnswer = "Kita harus menghadapi kesulitan dengan tenang.",
        audioToSpeak = "我们要冷静应对困难。",
        options = listOf(
            "Kita harus menghadapi kesulitan dengan tenang.",
            "Urusan ini sudah selesai ditangani.",
            "Kita bertindak sekarang juga.",
            "Semua orang bersama-sama mulai memasak."
        )
    ),

    Exercise(
        id = "u183_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这件 事 已经 处理 好 了。",
        targetPinyin = "Zhèjiàn shì yǐjīng chǔlǐ hǎo le.",
        targetTranslation = "Urusan ini sudah selesai ditangani.",
        correctAnswer = "Urusan ini sudah selesai ditangani.",
        illustrationRes = 0,
        audioToSpeak = "这件事已经处理好了。",
        options = listOf(
            "Urusan ini sudah selesai ditangani.",
            "Ia bekerja terus-menerus selama lima jam.",
            "Beberapa hari ini hujan berturut-turut sangat dingin.",
            "Guru membagi tugas."
        )
    ),

    Exercise(
        id = "u183_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menghadapi kesulitan dengan tenang.",
        targetHanzi = "我们 要 冷静 应对 困难。",
        targetPinyin = "Wǒmen yào lěngjìng yìngduì kùnnan.",
        wordChips = listOf("应对:yìngduì", "冷静:lěngjìng", "要:yào", "我们:Wǒmen", "困难。:kùnnan."),
        correctAnswer = "我们,要,冷静,应对,困难。",
        illustrationRes = 0,
        audioToSpeak = "我们要冷静应对困难。"
    ),

    Exercise(
        id = "u183_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Urusan ini sudah selesai ditangani.",
        targetHanzi = "这件 事 已经 处理 好 了。",
        targetPinyin = "Zhèjiàn shì yǐjīng chǔlǐ hǎo le.",
        wordChips = listOf("这件:Zhèjiàn", "处理:chǔlǐ", "好:hǎo", "事:shì", "了。:le.", "已经:yǐjīng"),
        correctAnswer = "这件,事,已经,处理,好,了。",
        audioToSpeak = "这件事已经处理好了。"
    )
)
