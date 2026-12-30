package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage6Part1Exercises = listOf(
    Exercise(
        id = "u176_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家先后到了。",
        targetPinyin = "Dàjiā xiānhòu dào le.",
        targetTranslation = "Semua orang tiba berturut-turut.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大家:Dàjiā", "到:dào", "先后:xiānhòu", "了。:le."),
        correctAnswer = "大家,先后,到,了。",
        audioToSpeak = "大家先后到了。"
    ),
    Exercise(
        id = "u176_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年工作很顺。",
        targetPinyin = "Jīnnián gōngzuò hěn shùn.",
        targetTranslation = "Pekerjaan tahun ini sangat lancar.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "工作:gōngzuò", "顺。:shùn.", "今年:Jīnnián"),
        correctAnswer = "今年,工作,很,顺。",
        audioToSpeak = "今年工作很顺。"
    ),
    Exercise(
        id = "u176_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家先后到了。",
        targetPinyin = "Dàjiā xiānhòu dào le.",
        targetTranslation = "Semua orang tiba berturut-turut.",
        sentenceWithBlank = "____ 先后 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "了。:le.", "到:dào", "先后:xiānhòu"),
        correctAnswer = "大家,了。",
        audioToSpeak = "大家先后到了。"
    ),
    Exercise(
        id = "u176_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年工作很顺。",
        targetPinyin = "Jīnnián gōngzuò hěn shùn.",
        targetTranslation = "Pekerjaan tahun ini sangat lancar.",
        sentenceWithBlank = "____ 工作 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "顺。:shùn.", "很:hěn", "工作:gōngzuò"),
        correctAnswer = "今年,顺。",
        audioToSpeak = "今年工作很顺。"
    ),
    Exercise(
        id = "u176_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先后",
        targetPinyin = "xiānhòu",
        targetTranslation = "berturut-turut",
        correctAnswer = "berturut-turut",
        audioToSpeak = "先后",
        pictureOptions = listOf(
            PictureOption("u176_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u176_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u176_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u176_s6_p1_opt1_1", "berturut-turut", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u176_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乙",
        targetPinyin = "yǐ",
        targetTranslation = "kedua (urutan B)",
        correctAnswer = "kedua (urutan B)",
        audioToSpeak = "乙",
        pictureOptions = listOf(
            PictureOption("u176_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u176_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u176_s6_p1_opt2_1", "kedua (urutan B)", "", R.drawable.art_hobby_painting, true),
            PictureOption("u176_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u176_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺",
        targetPinyin = "shùn",
        targetTranslation = "lancar, searah, berurutan",
        correctAnswer = "lancar, searah, berurutan",
        audioToSpeak = "顺",
        pictureOptions = listOf(
            PictureOption("u176_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u176_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u176_s6_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u176_s6_p1_q3_pc1_opt4", "lancar, searah, berurutan", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u176_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s6_p1_m3_1", "先后", "xiānhòu", "berturut-turut"),
            MatchPairItem("u176_s6_p1_m3_2", "乙", "yǐ", "kedua (urutan B)"),
            MatchPairItem("u176_s6_p1_m3_3", "顺", "shùn", "lancar, searah, berurutan")
        )
    ),

    Exercise(
        id = "u176_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berturut-turut",
        sentenceWithBlank = "先后 (________)",
        targetHanzi = "先后",
        targetPinyin = "xiānhòu",
        correctAnswer = "xianhou",
        keyboardKeys = listOf("x", "i", "a", "n", "h", "o", "u", "e", "g", "s", "t", "l"),
        audioToSpeak = "先后"
    ),

    Exercise(
        id = "u176_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedua (urutan B)",
        sentenceWithBlank = "乙 (________)",
        targetHanzi = "乙",
        targetPinyin = "yǐ",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "乙"
    ),

    Exercise(
        id = "u176_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 先后 到 了。",
        targetPinyin = "Dàjiā xiānhòu dào le.",
        targetTranslation = "Semua orang tiba berturut-turut.",
        correctAnswer = "Semua orang tiba berturut-turut.",
        audioToSpeak = "大家先后到了。",
        options = listOf(
            "Semua orang tiba berturut-turut.",
            "Pagi dan malam cuacanya cukup sejuk.",
            "Kedua negara ini memiliki perbedaan waktu.",
            "Cepat atau lambat kamu akan mengerti hal ini."
        )
    ),

    Exercise(
        id = "u176_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 工作 很 顺。",
        targetPinyin = "Jīnnián gōngzuò hěn shùn.",
        targetTranslation = "Pekerjaan tahun ini sangat lancar.",
        correctAnswer = "Pekerjaan tahun ini sangat lancar.",
        illustrationRes = 0,
        audioToSpeak = "今年工作很顺。",
        options = listOf(
            "Pekerjaan tahun ini sangat lancar.",
            "Semua orang tiba berturut-turut.",
            "Silakan duduk rapi sesuai urutan A dan B.",
            "Ia berturut-turut pernah pergi ke tiga kota."
        )
    ),

    Exercise(
        id = "u176_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang tiba berturut-turut.",
        targetHanzi = "大家 先后 到 了。",
        targetPinyin = "Dàjiā xiānhòu dào le.",
        wordChips = listOf("大家:Dàjiā", "到:dào", "先后:xiānhòu", "了。:le."),
        correctAnswer = "大家,先后,到,了。",
        illustrationRes = 0,
        audioToSpeak = "大家先后到了。"
    ),

    Exercise(
        id = "u176_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan tahun ini sangat lancar.",
        targetHanzi = "今年 工作 很 顺。",
        targetPinyin = "Jīnnián gōngzuò hěn shùn.",
        wordChips = listOf("很:hěn", "工作:gōngzuò", "顺。:shùn.", "今年:Jīnnián"),
        correctAnswer = "今年,工作,很,顺。",
        audioToSpeak = "今年工作很顺。"
    )
)

val bab176Stage6Part2Exercises = listOf(
    Exercise(
        id = "u176_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乙",
        targetPinyin = "yǐ",
        targetTranslation = "kedua (urutan B)",
        correctAnswer = "kedua (urutan B)",
        audioToSpeak = "乙",
        pictureOptions = listOf(
            PictureOption("u176_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u176_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s6_p2_opt1_1", "kedua (urutan B)", "", R.drawable.art_cal_today, true),
            PictureOption("u176_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u176_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺",
        targetPinyin = "shùn",
        targetTranslation = "lancar, searah, berurutan",
        correctAnswer = "lancar, searah, berurutan",
        audioToSpeak = "顺",
        pictureOptions = listOf(
            PictureOption("u176_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u176_s6_p2_opt2_1", "lancar, searah, berurutan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u176_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u176_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u176_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先后",
        targetPinyin = "xiānhòu",
        targetTranslation = "berturut-turut",
        correctAnswer = "berturut-turut",
        audioToSpeak = "先后",
        pictureOptions = listOf(
            PictureOption("u176_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u176_s6_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u176_s6_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u176_s6_p2_q3_pc1_opt4", "berturut-turut", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u176_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s6_p2_m3_1", "先后", "xiānhòu", "berturut-turut"),
            MatchPairItem("u176_s6_p2_m3_2", "乙", "yǐ", "kedua (urutan B)"),
            MatchPairItem("u176_s6_p2_m3_3", "顺", "shùn", "lancar, searah, berurutan")
        )
    ),

    Exercise(
        id = "u176_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedua (urutan B)",
        sentenceWithBlank = "乙 (________)",
        targetHanzi = "乙",
        targetPinyin = "yǐ",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "乙"
    ),

    Exercise(
        id = "u176_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lancar, searah, berurutan",
        sentenceWithBlank = "顺 (________)",
        targetHanzi = "顺",
        targetPinyin = "shùn",
        correctAnswer = "shun",
        keyboardKeys = listOf("s", "h", "u", "n", "a", "e", "i", "o", "g", "t", "l", "m"),
        audioToSpeak = "顺"
    ),

    Exercise(
        id = "u176_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 按 甲 乙 顺序 坐好。",
        targetPinyin = "Qǐng àn jiǎ yǐ shùnxù zuòhǎo.",
        targetTranslation = "Silakan duduk rapi sesuai urutan A dan B.",
        correctAnswer = "Silakan duduk rapi sesuai urutan A dan B.",
        audioToSpeak = "请按甲乙顺序坐好。",
        options = listOf(
            "Silakan duduk rapi sesuai urutan A dan B.",
            "Kedua negara ini memiliki perbedaan waktu.",
            "Cepat atau lambat kamu akan mengerti hal ini.",
            "Saya mendadak ada urusan."
        )
    ),

    Exercise(
        id = "u176_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 先后 去过 三 个 城市。",
        targetPinyin = "Tā xiānhòu qùguò sān gè chéngshì.",
        targetTranslation = "Ia berturut-turut pernah pergi ke tiga kota.",
        correctAnswer = "Ia berturut-turut pernah pergi ke tiga kota.",
        illustrationRes = 0,
        audioToSpeak = "他先后去过三个城市。",
        options = listOf(
            "Ia berturut-turut pernah pergi ke tiga kota.",
            "Pekerjaan tahun ini sangat lancar.",
            "Silakan duduk rapi sesuai urutan A dan B.",
            "Ponsel jenis ini sangat canggih."
        )
    ),

    Exercise(
        id = "u176_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan duduk rapi sesuai urutan A dan B.",
        targetHanzi = "请 按 甲 乙 顺序 坐好。",
        targetPinyin = "Qǐng àn jiǎ yǐ shùnxù zuòhǎo.",
        wordChips = listOf("甲:jiǎ", "按:àn", "顺序:shùnxù", "请:Qǐng", "坐好。:zuòhǎo.", "乙:yǐ"),
        correctAnswer = "请,按,甲,乙,顺序,坐好。",
        illustrationRes = 0,
        audioToSpeak = "请按甲乙顺序坐好。"
    ),

    Exercise(
        id = "u176_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia berturut-turut pernah pergi ke tiga kota.",
        targetHanzi = "他 先后 去过 三 个 城市。",
        targetPinyin = "Tā xiānhòu qùguò sān gè chéngshì.",
        wordChips = listOf("去过:qùguò", "三:sān", "他:Tā", "先后:xiānhòu", "城市。:chéngshì.", "个:gè"),
        correctAnswer = "他,先后,去过,三,个,城市。",
        audioToSpeak = "他先后去过三个城市。"
    )
)
