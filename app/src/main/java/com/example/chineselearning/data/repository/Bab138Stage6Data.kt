package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab138Stage6Part1Exercises = listOf(
    Exercise(
        id = "u138_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她很满足。",
        targetPinyin = "Tā hěn mǎnzú.",
        targetTranslation = "Dia sangat puas.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("她:Tā", "满足。:mǎnzú.", "很:hěn"),
        correctAnswer = "她,很,满足。",
        audioToSpeak = "她很满足。"
    ),
    Exercise(
        id = "u138_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们捐了书。",
        targetPinyin = "Wǒmen juān le shū.",
        targetTranslation = "Kami menyumbangkan buku.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "书。:shū.", "捐:juān", "我们:Wǒmen"),
        correctAnswer = "我们,捐,了,书。",
        audioToSpeak = "我们捐了书。"
    ),
    Exercise(
        id = "u138_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她很满足。",
        targetPinyin = "Tā hěn mǎnzú.",
        targetTranslation = "Dia sangat puas.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "满足。:mǎnzú.", "很:hěn", "了:le"),
        correctAnswer = "她,满足。",
        audioToSpeak = "她很满足。"
    ),
    Exercise(
        id = "u138_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们捐了书。",
        targetPinyin = "Wǒmen juān le shū.",
        targetTranslation = "Kami menyumbangkan buku.",
        sentenceWithBlank = "____ 捐 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "书。:shū.", "了:le", "捐:juān"),
        correctAnswer = "我们,书。",
        audioToSpeak = "我们捐了书。"
    ),
    Exercise(
        id = "u138_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满足",
        targetPinyin = "mǎnzú",
        targetTranslation = "puas; memenuhi",
        correctAnswer = "puas; memenuhi",
        audioToSpeak = "满足",
        pictureOptions = listOf(
            PictureOption("u138_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u138_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u138_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u138_s6_p1_opt1_1", "puas; memenuhi", "", R.drawable.art_expr_cheer_yay, true)
        )
    ),

    Exercise(
        id = "u138_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拥抱",
        targetPinyin = "yōngbào",
        targetTranslation = "memeluk",
        correctAnswer = "memeluk",
        audioToSpeak = "拥抱",
        pictureOptions = listOf(
            PictureOption("u138_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u138_s6_p1_opt2_1", "memeluk", "", R.drawable.art_digi_camera, true),
            PictureOption("u138_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u138_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u138_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捐",
        targetPinyin = "juān",
        targetTranslation = "menyumbang",
        correctAnswer = "menyumbang",
        audioToSpeak = "捐",
        pictureOptions = listOf(
            PictureOption("u138_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u138_s6_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s6_p1_q3_pc1_opt1", "menyumbang", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u138_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s6_p1_m3_1", "满足", "mǎnzú", "puas; memenuhi"),
            MatchPairItem("u138_s6_p1_m3_2", "拥抱", "yōngbào", "memeluk"),
            MatchPairItem("u138_s6_p1_m3_3", "捐", "juān", "menyumbang")
        )
    ),

    Exercise(
        id = "u138_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puas; memenuhi",
        sentenceWithBlank = "满足 (________)",
        targetHanzi = "满足",
        targetPinyin = "mǎnzú",
        correctAnswer = "manzu",
        keyboardKeys = listOf("m", "a", "n", "z", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "满足"
    ),

    Exercise(
        id = "u138_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeluk",
        sentenceWithBlank = "拥抱 (________)",
        targetHanzi = "拥抱",
        targetPinyin = "yōngbào",
        correctAnswer = "yongbao",
        keyboardKeys = listOf("y", "o", "n", "g", "b", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "拥抱"
    ),

    Exercise(
        id = "u138_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 很 满足。",
        targetPinyin = "Tā hěn mǎnzú.",
        targetTranslation = "Dia sangat puas.",
        correctAnswer = "Dia sangat puas.",
        audioToSpeak = "她很满足。",
        options = listOf(
            "Dia sangat puas.",
            "Saya sama sekali tidak tahu.",
            "Apel varietas ini sangat manis.",
            "Jenis bunga di toko sangat beragam."
        )
    ),

    Exercise(
        id = "u138_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 捐 了 书。",
        targetPinyin = "Wǒmen juān le shū.",
        targetTranslation = "Kami menyumbangkan buku.",
        correctAnswer = "Kami menyumbangkan buku.",
        illustrationRes = 0,
        audioToSpeak = "我们捐了书。",
        options = listOf(
            "Kami menyumbangkan buku.",
            "Dia sangat puas.",
            "Ibu tersenyum sambil memeluk anaknya.",
            "Dia menyumbangkan pakaian ke sekolah."
        )
    ),

    Exercise(
        id = "u138_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat puas.",
        targetHanzi = "她 很 满足。",
        targetPinyin = "Tā hěn mǎnzú.",
        wordChips = listOf("她:Tā", "满足。:mǎnzú.", "很:hěn"),
        correctAnswer = "她,很,满足。",
        illustrationRes = 0,
        audioToSpeak = "她很满足。"
    ),

    Exercise(
        id = "u138_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menyumbangkan buku.",
        targetHanzi = "我们 捐 了 书。",
        targetPinyin = "Wǒmen juān le shū.",
        wordChips = listOf("了:le", "书。:shū.", "捐:juān", "我们:Wǒmen"),
        correctAnswer = "我们,捐,了,书。",
        audioToSpeak = "我们捐了书。"
    )
)

val bab138Stage6Part2Exercises = listOf(
    Exercise(
        id = "u138_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拥抱",
        targetPinyin = "yōngbào",
        targetTranslation = "memeluk",
        correctAnswer = "memeluk",
        audioToSpeak = "拥抱",
        pictureOptions = listOf(
            PictureOption("u138_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u138_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u138_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u138_s6_p2_opt1_1", "memeluk", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u138_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捐",
        targetPinyin = "juān",
        targetTranslation = "menyumbang",
        correctAnswer = "menyumbang",
        audioToSpeak = "捐",
        pictureOptions = listOf(
            PictureOption("u138_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u138_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s6_p2_opt2_1", "menyumbang", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u138_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满足",
        targetPinyin = "mǎnzú",
        targetTranslation = "puas; memenuhi",
        correctAnswer = "puas; memenuhi",
        audioToSpeak = "满足",
        pictureOptions = listOf(
            PictureOption("u138_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u138_s6_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u138_s6_p2_q3_pc1_opt2", "puas; memenuhi", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u138_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u138_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s6_p2_m3_1", "满足", "mǎnzú", "puas; memenuhi"),
            MatchPairItem("u138_s6_p2_m3_2", "拥抱", "yōngbào", "memeluk"),
            MatchPairItem("u138_s6_p2_m3_3", "捐", "juān", "menyumbang")
        )
    ),

    Exercise(
        id = "u138_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeluk",
        sentenceWithBlank = "拥抱 (________)",
        targetHanzi = "拥抱",
        targetPinyin = "yōngbào",
        correctAnswer = "yongbao",
        keyboardKeys = listOf("y", "o", "n", "g", "b", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "拥抱"
    ),

    Exercise(
        id = "u138_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyumbang",
        sentenceWithBlank = "捐 (________)",
        targetHanzi = "捐",
        targetPinyin = "juān",
        correctAnswer = "juan",
        keyboardKeys = listOf("j", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "捐"
    ),

    Exercise(
        id = "u138_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 微笑 着 拥抱 了 孩子。",
        targetPinyin = "Māma wēixiào zhe yōngbào le háizi.",
        targetTranslation = "Ibu tersenyum sambil memeluk anaknya.",
        correctAnswer = "Ibu tersenyum sambil memeluk anaknya.",
        audioToSpeak = "妈妈微笑着拥抱了孩子。",
        options = listOf(
            "Ibu tersenyum sambil memeluk anaknya.",
            "Apel varietas ini sangat manis.",
            "Jenis bunga di toko sangat beragam.",
            "Di sini begitu indah."
        )
    ),

    Exercise(
        id = "u138_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 给 学校 捐 了 衣服。",
        targetPinyin = "Tā gěi xuéxiào juān le yīfu.",
        targetTranslation = "Dia menyumbangkan pakaian ke sekolah.",
        correctAnswer = "Dia menyumbangkan pakaian ke sekolah.",
        illustrationRes = 0,
        audioToSpeak = "他给学校捐了衣服。",
        options = listOf(
            "Dia menyumbangkan pakaian ke sekolah.",
            "Kami menyumbangkan buku.",
            "Ibu tersenyum sambil memeluk anaknya.",
            "Jangan sering begadang."
        )
    ),

    Exercise(
        id = "u138_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu tersenyum sambil memeluk anaknya.",
        targetHanzi = "妈妈 微笑 着 拥抱 了 孩子。",
        targetPinyin = "Māma wēixiào zhe yōngbào le háizi.",
        wordChips = listOf("妈妈:Māma", "微笑:wēixiào", "着:zhe", "了:le", "孩子。:háizi.", "拥抱:yōngbào"),
        correctAnswer = "妈妈,微笑,着,拥抱,了,孩子。",
        illustrationRes = 0,
        audioToSpeak = "妈妈微笑着拥抱了孩子。"
    ),

    Exercise(
        id = "u138_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menyumbangkan pakaian ke sekolah.",
        targetHanzi = "他 给 学校 捐 了 衣服。",
        targetPinyin = "Tā gěi xuéxiào juān le yīfu.",
        wordChips = listOf("学校:xuéxiào", "他:Tā", "衣服。:yīfu.", "捐:juān", "给:gěi", "了:le"),
        correctAnswer = "他,给,学校,捐,了,衣服。",
        audioToSpeak = "他给学校捐了衣服。"
    )
)
