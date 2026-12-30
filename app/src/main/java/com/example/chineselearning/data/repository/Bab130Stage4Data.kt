package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab130Stage4Part1Exercises = listOf(
    Exercise(
        id = "u130_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是坚强的女孩。",
        targetPinyin = "Tāshì jiānqiáng de nǚhái.",
        targetTranslation = "Dia gadis yang tegar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("她是:Tāshì", "的:de", "坚强:jiānqiáng", "女孩。:nǚhái."),
        correctAnswer = "她是,坚强,的,女孩。",
        audioToSpeak = "她是坚强的女孩。"
    ),
    Exercise(
        id = "u130_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水是生存必需品。",
        targetPinyin = "Shuǐ shì shēngcún bìxūpǐn.",
        targetTranslation = "Air adalah kebutuhan pokok bertahan hidup.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("生存:shēngcún", "必需品。:bìxūpǐn.", "是:shì", "水:Shuǐ"),
        correctAnswer = "水,是,生存,必需品。",
        audioToSpeak = "水是生存必需品。"
    ),
    Exercise(
        id = "u130_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是坚强的女孩。",
        targetPinyin = "Tāshì jiānqiáng de nǚhái.",
        targetTranslation = "Dia gadis yang tegar.",
        sentenceWithBlank = "____ 坚强 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她是:Tāshì", "女孩。:nǚhái.", "的:de", "坚强:jiānqiáng"),
        correctAnswer = "她是,女孩。",
        audioToSpeak = "她是坚强的女孩。"
    ),
    Exercise(
        id = "u130_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水是生存必需品。",
        targetPinyin = "Shuǐ shì shēngcún bìxūpǐn.",
        targetTranslation = "Air adalah kebutuhan pokok bertahan hidup.",
        sentenceWithBlank = "____ 是 生存 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水:Shuǐ", "必需品。:bìxūpǐn.", "生存:shēngcún", "是:shì"),
        correctAnswer = "水,必需品。",
        audioToSpeak = "水是生存必需品。"
    ),
    Exercise(
        id = "u130_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚强",
        targetPinyin = "jiānqiáng",
        targetTranslation = "tabah, tegar",
        correctAnswer = "tabah, tegar",
        audioToSpeak = "坚强",
        pictureOptions = listOf(
            PictureOption("u130_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u130_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u130_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u130_s4_p1_opt1_1", "tabah, tegar", "", R.drawable.art_sport_fitness, true)
        )
    ),

    Exercise(
        id = "u130_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强大",
        targetPinyin = "qiángdà",
        targetTranslation = "kuat, perkasa",
        correctAnswer = "kuat, perkasa",
        audioToSpeak = "强大",
        pictureOptions = listOf(
            PictureOption("u130_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u130_s4_p1_opt2_1", "kuat, perkasa", "", R.drawable.art_sport_fitness, true),
            PictureOption("u130_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u130_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u130_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生存",
        targetPinyin = "shēngcún",
        targetTranslation = "bertahan hidup",
        correctAnswer = "bertahan hidup",
        audioToSpeak = "生存",
        pictureOptions = listOf(
            PictureOption("u130_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u130_s4_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u130_s4_p1_q3_pc1_opt2", "bertahan hidup", "", R.drawable.art_person_murid, true),
            PictureOption("u130_s4_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u130_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s4_p1_m3_1", "坚强", "jiānqiáng", "tabah, tegar"),
            MatchPairItem("u130_s4_p1_m3_2", "强大", "qiángdà", "kuat, perkasa"),
            MatchPairItem("u130_s4_p1_m3_3", "生存", "shēngcún", "bertahan hidup")
        )
    ),

    Exercise(
        id = "u130_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tabah, tegar",
        sentenceWithBlank = "坚强 (________)",
        targetHanzi = "坚强",
        targetPinyin = "jiānqiáng",
        correctAnswer = "jianqiang",
        keyboardKeys = listOf("j", "i", "a", "n", "q", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "坚强"
    ),

    Exercise(
        id = "u130_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat, perkasa",
        sentenceWithBlank = "强大 (________)",
        targetHanzi = "强大",
        targetPinyin = "qiángdà",
        correctAnswer = "qiangda",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "d", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "强大"
    ),

    Exercise(
        id = "u130_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她是 坚强 的 女孩。",
        targetPinyin = "Tāshì jiānqiáng de nǚhái.",
        targetTranslation = "Dia gadis yang tegar.",
        correctAnswer = "Dia gadis yang tegar.",
        audioToSpeak = "她是坚强的女孩。",
        options = listOf(
            "Dia gadis yang tegar.",
            "Kami menikmati waktu akhir pekan.",
            "Sebelum membeli susu harus melihat tanggal kedaluwarsa.",
            "Akhir pekan minum teh di rumah sungguh nikmat."
        )
    ),

    Exercise(
        id = "u130_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "水 是 生存 必需品。",
        targetPinyin = "Shuǐ shì shēngcún bìxūpǐn.",
        targetTranslation = "Air adalah kebutuhan pokok bertahan hidup.",
        correctAnswer = "Air adalah kebutuhan pokok bertahan hidup.",
        illustrationRes = 0,
        audioToSpeak = "水是生存必需品。",
        options = listOf(
            "Air adalah kebutuhan pokok bertahan hidup.",
            "Kekuatan tim ini sangat besar.",
            "Dia mengelola sebuah restoran.",
            "Perjalanan ini memberi banyak pengalaman."
        )
    ),

    Exercise(
        id = "u130_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia gadis yang tegar.",
        targetHanzi = "她是 坚强 的 女孩。",
        targetPinyin = "Tāshì jiānqiáng de nǚhái.",
        wordChips = listOf("她是:Tāshì", "的:de", "坚强:jiānqiáng", "女孩。:nǚhái."),
        correctAnswer = "她是,坚强,的,女孩。",
        illustrationRes = 0,
        audioToSpeak = "她是坚强的女孩。"
    ),

    Exercise(
        id = "u130_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air adalah kebutuhan pokok bertahan hidup.",
        targetHanzi = "水 是 生存 必需品。",
        targetPinyin = "Shuǐ shì shēngcún bìxūpǐn.",
        wordChips = listOf("生存:shēngcún", "必需品。:bìxūpǐn.", "是:shì", "水:Shuǐ"),
        correctAnswer = "水,是,生存,必需品。",
        audioToSpeak = "水是生存必需品。"
    )
)

val bab130Stage4Part2Exercises = listOf(
    Exercise(
        id = "u130_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强大",
        targetPinyin = "qiángdà",
        targetTranslation = "kuat, perkasa",
        correctAnswer = "kuat, perkasa",
        audioToSpeak = "强大",
        pictureOptions = listOf(
            PictureOption("u130_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u130_s4_p2_opt1_1", "kuat, perkasa", "", R.drawable.art_sport_fitness, true),
            PictureOption("u130_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u130_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u130_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生存",
        targetPinyin = "shēngcún",
        targetTranslation = "bertahan hidup",
        correctAnswer = "bertahan hidup",
        audioToSpeak = "生存",
        pictureOptions = listOf(
            PictureOption("u130_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u130_s4_p2_opt2_1", "bertahan hidup", "", R.drawable.art_person_murid, true),
            PictureOption("u130_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u130_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u130_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚强",
        targetPinyin = "jiānqiáng",
        targetTranslation = "tabah, tegar",
        correctAnswer = "tabah, tegar",
        audioToSpeak = "坚强",
        pictureOptions = listOf(
            PictureOption("u130_s4_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u130_s4_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u130_s4_p2_q3_pc1_opt4", "tabah, tegar", "", R.drawable.art_sport_fitness, true),
            PictureOption("u130_s4_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u130_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s4_p2_m3_1", "坚强", "jiānqiáng", "tabah, tegar"),
            MatchPairItem("u130_s4_p2_m3_2", "强大", "qiángdà", "kuat, perkasa"),
            MatchPairItem("u130_s4_p2_m3_3", "生存", "shēngcún", "bertahan hidup")
        )
    ),

    Exercise(
        id = "u130_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat, perkasa",
        sentenceWithBlank = "强大 (________)",
        targetHanzi = "强大",
        targetPinyin = "qiángdà",
        correctAnswer = "qiangda",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "d", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "强大"
    ),

    Exercise(
        id = "u130_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertahan hidup",
        sentenceWithBlank = "生存 (________)",
        targetHanzi = "生存",
        targetPinyin = "shēngcún",
        correctAnswer = "shengcun",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "c", "u", "a", "i", "o", "t", "l"),
        audioToSpeak = "生存"
    ),

    Exercise(
        id = "u130_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 困难时 我们 要 保持 坚强。",
        targetPinyin = "Miànduì kùnnanshí wǒmen yào bǎochí jiānqiáng.",
        targetTranslation = "Saat menghadapi kesulitan kita harus tetap tegar.",
        correctAnswer = "Saat menghadapi kesulitan kita harus tetap tegar.",
        audioToSpeak = "面对困难时我们要保持坚强。",
        options = listOf(
            "Saat menghadapi kesulitan kita harus tetap tegar.",
            "Sebelum membeli susu harus melihat tanggal kedaluwarsa.",
            "Akhir pekan minum teh di rumah sungguh nikmat.",
            "Dia gadis yang tegar."
        )
    ),

    Exercise(
        id = "u130_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 团队 的 实力 非常 强大。",
        targetPinyin = "Zhègè tuánduì de shílì fēicháng qiángdà.",
        targetTranslation = "Kekuatan tim ini sangat besar.",
        correctAnswer = "Kekuatan tim ini sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "这个团队的实力非常强大。",
        options = listOf(
            "Kekuatan tim ini sangat besar.",
            "Dia mengelola sebuah restoran.",
            "Perjalanan ini memberi banyak pengalaman.",
            "Kita sejak kecil harus membina kebiasaan baik."
        )
    ),

    Exercise(
        id = "u130_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menghadapi kesulitan kita harus tetap tegar.",
        targetHanzi = "面对 困难时 我们 要 保持 坚强。",
        targetPinyin = "Miànduì kùnnanshí wǒmen yào bǎochí jiānqiáng.",
        wordChips = listOf("坚强。:jiānqiáng.", "我们:wǒmen", "困难时:kùnnanshí", "面对:Miànduì", "要:yào", "保持:bǎochí"),
        correctAnswer = "面对,困难时,我们,要,保持,坚强。",
        illustrationRes = 0,
        audioToSpeak = "面对困难时我们要保持坚强。"
    ),

    Exercise(
        id = "u130_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kekuatan tim ini sangat besar.",
        targetHanzi = "这个 团队 的 实力 非常 强大。",
        targetPinyin = "Zhègè tuánduì de shílì fēicháng qiángdà.",
        wordChips = listOf("这个:Zhègè", "实力:shílì", "非常:fēicháng", "强大。:qiángdà.", "的:de", "团队:tuánduì"),
        correctAnswer = "这个,团队,的,实力,非常,强大。",
        audioToSpeak = "这个团队的实力非常强大。"
    )
)
