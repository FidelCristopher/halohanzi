package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab109Stage2Part1Exercises = listOf(
    Exercise(
        id = "u109_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶非常善良。",
        targetPinyin = "Nǎinai fēicháng shànliáng.",
        targetTranslation = "Nenek sangat baik hati.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("善良。:shànliáng.", "非常:fēicháng", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,非常,善良。",
        audioToSpeak = "奶奶非常善良。"
    ),
    Exercise(
        id = "u109_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师说话很亲切。",
        targetPinyin = "Lǎoshī shuōhuà hěn qīnqiè.",
        targetTranslation = "Guru berbicara dengan sangat ramah.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("说话:shuōhuà", "亲切。:qīnqiè.", "老师:Lǎoshī", "很:hěn"),
        correctAnswer = "老师,说话,很,亲切。",
        audioToSpeak = "老师说话很亲切。"
    ),
    Exercise(
        id = "u109_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶非常善良。",
        targetPinyin = "Nǎinai fēicháng shànliáng.",
        targetTranslation = "Nenek sangat baik hati.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "善良。:shànliáng.", "非常:fēicháng", "说话:shuōhuà"),
        correctAnswer = "奶奶,善良。",
        audioToSpeak = "奶奶非常善良。"
    ),
    Exercise(
        id = "u109_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师说话很亲切。",
        targetPinyin = "Lǎoshī shuōhuà hěn qīnqiè.",
        targetTranslation = "Guru berbicara dengan sangat ramah.",
        sentenceWithBlank = "____ 说话 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "亲切。:qīnqiè.", "说话:shuōhuà", "很:hěn"),
        correctAnswer = "老师,亲切。",
        audioToSpeak = "老师说话很亲切。"
    ),
    Exercise(
        id = "u109_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "善良",
        targetPinyin = "shànliáng",
        targetTranslation = "Baik hati / berbudi",
        correctAnswer = "Baik hati / berbudi",
        audioToSpeak = "善良",
        pictureOptions = listOf(
            PictureOption("u109_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u109_s2_p1_opt1_1", "Baik hati / berbudi", "", R.drawable.art_med_healthy, true),
            PictureOption("u109_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u109_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u109_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真诚",
        targetPinyin = "zhēnchéng",
        targetTranslation = "Tulus / ikhlas",
        correctAnswer = "Tulus / ikhlas",
        audioToSpeak = "真诚",
        pictureOptions = listOf(
            PictureOption("u109_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u109_s2_p1_opt2_1", "Tulus / ikhlas", "", R.drawable.art_rel_care, true),
            PictureOption("u109_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u109_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u109_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲切",
        targetPinyin = "qīnqiè",
        targetTranslation = "Ramah / hangat",
        correctAnswer = "Ramah / hangat",
        audioToSpeak = "亲切",
        pictureOptions = listOf(
            PictureOption("u109_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u109_s2_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u109_s2_p1_q3_pc1_opt3", "Ramah / hangat", "", R.drawable.art_cloth_coat, true),
            PictureOption("u109_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u109_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s2_p1_m3_1", "善良", "shànliáng", "Baik hati / berbudi"),
            MatchPairItem("u109_s2_p1_m3_2", "真诚", "zhēnchéng", "Tulus / ikhlas"),
            MatchPairItem("u109_s2_p1_m3_3", "亲切", "qīnqiè", "Ramah / hangat")
        )
    ),

    Exercise(
        id = "u109_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Baik hati / berbudi",
        sentenceWithBlank = "善良 (________)",
        targetHanzi = "善良",
        targetPinyin = "shànliáng",
        correctAnswer = "shanliang",
        keyboardKeys = listOf("s", "h", "a", "n", "l", "i", "g", "e", "o", "u", "t", "m"),
        audioToSpeak = "善良"
    ),

    Exercise(
        id = "u109_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tulus / ikhlas",
        sentenceWithBlank = "真诚 (________)",
        targetHanzi = "真诚",
        targetPinyin = "zhēnchéng",
        correctAnswer = "zhencheng",
        keyboardKeys = listOf("z", "h", "e", "n", "c", "g", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "真诚"
    ),

    Exercise(
        id = "u109_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 非常 善良。",
        targetPinyin = "Nǎinai fēicháng shànliáng.",
        targetTranslation = "Nenek sangat baik hati.",
        correctAnswer = "Nenek sangat baik hati.",
        audioToSpeak = "奶奶非常善良。",
        options = listOf(
            "Nenek sangat baik hati.",
            "Dia adalah orang yang baik hati dan tulus.",
            "Senyuman bibi membuat orang merasa hangat.",
            "Dia belajar dengan sangat rendah hati."
        )
    ),

    Exercise(
        id = "u109_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 说话 很 亲切。",
        targetPinyin = "Lǎoshī shuōhuà hěn qīnqiè.",
        targetTranslation = "Guru berbicara dengan sangat ramah.",
        correctAnswer = "Guru berbicara dengan sangat ramah.",
        illustrationRes = 0,
        audioToSpeak = "老师说话很亲切。",
        options = listOf(
            "Guru berbicara dengan sangat ramah.",
            "Ayah sangat berhati-hati dalam bekerja.",
            "Kita harus mendengarkan pendapat orang lain dengan rendah hati.",
            "Saat membuat keputusan penting harus berhati-hati."
        )
    ),

    Exercise(
        id = "u109_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek sangat baik hati.",
        targetHanzi = "奶奶 非常 善良。",
        targetPinyin = "Nǎinai fēicháng shànliáng.",
        wordChips = listOf("善良。:shànliáng.", "非常:fēicháng", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,非常,善良。",
        illustrationRes = 0,
        audioToSpeak = "奶奶非常善良。"
    ),

    Exercise(
        id = "u109_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru berbicara dengan sangat ramah.",
        targetHanzi = "老师 说话 很 亲切。",
        targetPinyin = "Lǎoshī shuōhuà hěn qīnqiè.",
        wordChips = listOf("说话:shuōhuà", "亲切。:qīnqiè.", "老师:Lǎoshī", "很:hěn"),
        correctAnswer = "老师,说话,很,亲切。",
        audioToSpeak = "老师说话很亲切。"
    )
)

val bab109Stage2Part2Exercises = listOf(
    Exercise(
        id = "u109_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真诚",
        targetPinyin = "zhēnchéng",
        targetTranslation = "Tulus / ikhlas",
        correctAnswer = "Tulus / ikhlas",
        audioToSpeak = "真诚",
        pictureOptions = listOf(
            PictureOption("u109_s2_p2_opt1_1", "Tulus / ikhlas", "", R.drawable.art_rel_care, true),
            PictureOption("u109_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u109_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u109_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u109_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲切",
        targetPinyin = "qīnqiè",
        targetTranslation = "Ramah / hangat",
        correctAnswer = "Ramah / hangat",
        audioToSpeak = "亲切",
        pictureOptions = listOf(
            PictureOption("u109_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u109_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u109_s2_p2_opt2_1", "Ramah / hangat", "", R.drawable.art_cloth_coat, true),
            PictureOption("u109_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u109_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "善良",
        targetPinyin = "shànliáng",
        targetTranslation = "Baik hati / berbudi",
        correctAnswer = "Baik hati / berbudi",
        audioToSpeak = "善良",
        pictureOptions = listOf(
            PictureOption("u109_s2_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u109_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u109_s2_p2_q3_pc1_opt2", "Baik hati / berbudi", "", R.drawable.art_med_healthy, true),
            PictureOption("u109_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u109_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s2_p2_m3_1", "善良", "shànliáng", "Baik hati / berbudi"),
            MatchPairItem("u109_s2_p2_m3_2", "真诚", "zhēnchéng", "Tulus / ikhlas"),
            MatchPairItem("u109_s2_p2_m3_3", "亲切", "qīnqiè", "Ramah / hangat")
        )
    ),

    Exercise(
        id = "u109_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tulus / ikhlas",
        sentenceWithBlank = "真诚 (________)",
        targetHanzi = "真诚",
        targetPinyin = "zhēnchéng",
        correctAnswer = "zhencheng",
        keyboardKeys = listOf("z", "h", "e", "n", "c", "g", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "真诚"
    ),

    Exercise(
        id = "u109_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ramah / hangat",
        sentenceWithBlank = "亲切 (________)",
        targetHanzi = "亲切",
        targetPinyin = "qīnqiè",
        correctAnswer = "qinqie",
        keyboardKeys = listOf("q", "i", "n", "e", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "亲切"
    ),

    Exercise(
        id = "u109_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 善良 真诚 的 人。",
        targetPinyin = "Tā shì shànliáng zhēnchéng de rén.",
        targetTranslation = "Dia adalah orang yang baik hati dan tulus.",
        correctAnswer = "Dia adalah orang yang baik hati dan tulus.",
        audioToSpeak = "她是善良真诚的人。",
        options = listOf(
            "Dia adalah orang yang baik hati dan tulus.",
            "Senyuman bibi membuat orang merasa hangat.",
            "Dia belajar dengan sangat rendah hati.",
            "Ayah sangat berhati-hati dalam bekerja."
        )
    ),

    Exercise(
        id = "u109_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "阿姨 的 笑容 让 人 亲切。",
        targetPinyin = "Āyí de xiàoróng ràng rén qīnqiè.",
        targetTranslation = "Senyuman bibi membuat orang merasa hangat.",
        correctAnswer = "Senyuman bibi membuat orang merasa hangat.",
        illustrationRes = 0,
        audioToSpeak = "阿姨的笑容让人亲切。",
        options = listOf(
            "Senyuman bibi membuat orang merasa hangat.",
            "Kita harus mendengarkan pendapat orang lain dengan rendah hati.",
            "Saat membuat keputusan penting harus berhati-hati.",
            "Dia sangat berkepribadian."
        )
    ),

    Exercise(
        id = "u109_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah orang yang baik hati dan tulus.",
        targetHanzi = "她 是 善良 真诚 的 人。",
        targetPinyin = "Tā shì shànliáng zhēnchéng de rén.",
        wordChips = listOf("善良:shànliáng", "真诚:zhēnchéng", "人。:rén.", "是:shì", "她:Tā", "的:de"),
        correctAnswer = "她,是,善良,真诚,的,人。",
        illustrationRes = 0,
        audioToSpeak = "她是善良真诚的人。"
    ),

    Exercise(
        id = "u109_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Senyuman bibi membuat orang merasa hangat.",
        targetHanzi = "阿姨 的 笑容 让 人 亲切。",
        targetPinyin = "Āyí de xiàoróng ràng rén qīnqiè.",
        wordChips = listOf("让:ràng", "笑容:xiàoróng", "的:de", "亲切。:qīnqiè.", "阿姨:Āyí", "人:rén"),
        correctAnswer = "阿姨,的,笑容,让,人,亲切。",
        audioToSpeak = "阿姨的笑容让人亲切。"
    )
)
