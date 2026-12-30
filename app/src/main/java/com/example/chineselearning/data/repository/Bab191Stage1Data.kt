package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab191Stage1Part1Exercises = listOf(
    Exercise(
        id = "u191_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他学中文的动机很简单",
        targetPinyin = "Tā xué Zhōngwén de dòngjī hěn jiǎndān",
        targetTranslation = "Motivasinya belajar bahasa Mandarin sangat sederhana.",
        dialogueSpeakerText = "家人的支持是我前进的动力",
        dialogueSpeakerPinyin = "Jiārén de zhīchí shì wǒ qiánjìn de dònglì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学:xué", "简单:jiǎndān", "中文:Zhōngwén", "的:de", "他:Tā", "动机:dòngjī", "很:hěn"),
        correctAnswer = "他,学,中文,的,动机,很,简单",
        audioToSpeak = "他学中文的动机很简单"
    ),
    Exercise(
        id = "u191_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "家人的支持是我前进的动力",
        targetPinyin = "Jiārén de zhīchí shì wǒ qiánjìn de dònglì",
        targetTranslation = "Dukungan keluarga adalah tenaga pendorong saya maju.",
        dialogueSpeakerText = "他学中文的动机很简单",
        dialogueSpeakerPinyin = "Tā xué Zhōngwén de dòngjī hěn jiǎndān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "支持:zhīchí", "前进:qiánjìn", "动力:dònglì", "的:de", "的:de", "我:wǒ", "家人:Jiārén"),
        correctAnswer = "家人,的,支持,是,我,前进,的,动力",
        audioToSpeak = "家人的支持是我前进的动力"
    ),
    Exercise(
        id = "u191_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他学中文的动机很简单",
        targetPinyin = "Tā xué Zhōngwén de dòngjī hěn jiǎndān",
        targetTranslation = "Motivasinya belajar bahasa Mandarin sangat sederhana.",
        sentenceWithBlank = "____ 学 中文 的 动机 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "简单:jiǎndān", "学:xué", "中文:Zhōngwén"),
        correctAnswer = "他,简单",
        audioToSpeak = "他学中文的动机很简单"
    ),
    Exercise(
        id = "u191_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "家人的支持是我前进的动力",
        targetPinyin = "Jiārén de zhīchí shì wǒ qiánjìn de dònglì",
        targetTranslation = "Dukungan keluarga adalah tenaga pendorong saya maju.",
        sentenceWithBlank = "____ 的 支持 是 我 前进 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("家人:Jiārén", "动力:dònglì", "是:shì", "支持:zhīchí"),
        correctAnswer = "家人,动力",
        audioToSpeak = "家人的支持是我前进的动力"
    ),
    Exercise(
        id = "u191_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动机",
        targetPinyin = "dòngjī",
        targetTranslation = "motivasi / motif",
        correctAnswer = "motivasi / motif",
        audioToSpeak = "动机",
        pictureOptions = listOf(
            PictureOption("u191_s1_p1_opt1_1", "motivasi / motif", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u191_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u191_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u191_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动力",
        targetPinyin = "dònglì",
        targetTranslation = "tenaga pendorong / semangat",
        correctAnswer = "tenaga pendorong / semangat",
        audioToSpeak = "动力",
        pictureOptions = listOf(
            PictureOption("u191_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u191_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u191_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u191_s1_p1_opt2_1", "tenaga pendorong / semangat", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u191_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激励",
        targetPinyin = "jīlì",
        targetTranslation = "memotivasi / menyemangati",
        correctAnswer = "memotivasi / menyemangati",
        audioToSpeak = "激励",
        pictureOptions = listOf(
            PictureOption("u191_s1_p1_q3_pc1_opt2", "memotivasi / menyemangati", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u191_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u191_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u191_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s1_p1_m3_1", "动机", "dòngjī", "motivasi / motif"),
            MatchPairItem("u191_s1_p1_m3_2", "动力", "dònglì", "tenaga pendorong / semangat"),
            MatchPairItem("u191_s1_p1_m3_3", "激励", "jīlì", "memotivasi / menyemangati")
        )
    ),

    Exercise(
        id = "u191_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "motivasi / motif",
        sentenceWithBlank = "动机 (________)",
        targetHanzi = "动机",
        targetPinyin = "dòngjī",
        correctAnswer = "dongji",
        keyboardKeys = listOf("d", "o", "n", "g", "j", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "动机"
    ),

    Exercise(
        id = "u191_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga pendorong / semangat",
        sentenceWithBlank = "动力 (________)",
        targetHanzi = "动力",
        targetPinyin = "dònglì",
        correctAnswer = "dongli",
        keyboardKeys = listOf("d", "o", "n", "g", "l", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "动力"
    ),

    Exercise(
        id = "u191_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 学 中文 的 动机 很 简单",
        targetPinyin = "Tā xué Zhōngwén de dòngjī hěn jiǎndān",
        targetTranslation = "Motivasinya belajar bahasa Mandarin sangat sederhana.",
        correctAnswer = "Motivasinya belajar bahasa Mandarin sangat sederhana.",
        audioToSpeak = "他学中文的动机很简单",
        options = listOf(
            "Motivasinya belajar bahasa Mandarin sangat sederhana.",
            "Anak-anak sangat mendambakan segera bertemu ayah.",
            "Semua orang menanti-nantikan liburan segera tiba.",
            "Saya selalu mengidamkan kehidupan tepi pantai yang tenang."
        )
    ),

    Exercise(
        id = "u191_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "家人 的 支持 是 我 前进 的 动力",
        targetPinyin = "Jiārén de zhīchí shì wǒ qiánjìn de dònglì",
        targetTranslation = "Dukungan keluarga adalah tenaga pendorong saya maju.",
        correctAnswer = "Dukungan keluarga adalah tenaga pendorong saya maju.",
        illustrationRes = 0,
        audioToSpeak = "家人的支持是我前进的动力",
        options = listOf(
            "Dukungan keluarga adalah tenaga pendorong saya maju.",
            "Saya selalu mengidamkan kehidupan tepi pantai yang tenang.",
            "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
            "Harus belajar mengendalikan hasrat belanja sendiri."
        )
    ),

    Exercise(
        id = "u191_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Motivasinya belajar bahasa Mandarin sangat sederhana.",
        targetHanzi = "他 学 中文 的 动机 很 简单",
        targetPinyin = "Tā xué Zhōngwén de dòngjī hěn jiǎndān",
        wordChips = listOf("学:xué", "简单:jiǎndān", "中文:Zhōngwén", "的:de", "他:Tā", "动机:dòngjī", "很:hěn"),
        correctAnswer = "他,学,中文,的,动机,很,简单",
        illustrationRes = 0,
        audioToSpeak = "他学中文的动机很简单"
    ),

    Exercise(
        id = "u191_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dukungan keluarga adalah tenaga pendorong saya maju.",
        targetHanzi = "家人 的 支持 是 我 前进 的 动力",
        targetPinyin = "Jiārén de zhīchí shì wǒ qiánjìn de dònglì",
        wordChips = listOf("是:shì", "支持:zhīchí", "前进:qiánjìn", "动力:dònglì", "的:de", "的:de", "我:wǒ", "家人:Jiārén"),
        correctAnswer = "家人,的,支持,是,我,前进,的,动力",
        audioToSpeak = "家人的支持是我前进的动力"
    )
)

val bab191Stage1Part2Exercises = listOf(
    Exercise(
        id = "u191_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动力",
        targetPinyin = "dònglì",
        targetTranslation = "tenaga pendorong / semangat",
        correctAnswer = "tenaga pendorong / semangat",
        audioToSpeak = "动力",
        pictureOptions = listOf(
            PictureOption("u191_s1_p2_opt1_1", "tenaga pendorong / semangat", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u191_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u191_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u191_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激励",
        targetPinyin = "jīlì",
        targetTranslation = "memotivasi / menyemangati",
        correctAnswer = "memotivasi / menyemangati",
        audioToSpeak = "激励",
        pictureOptions = listOf(
            PictureOption("u191_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u191_s1_p2_opt2_1", "memotivasi / menyemangati", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u191_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u191_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动机",
        targetPinyin = "dòngjī",
        targetTranslation = "motivasi / motif",
        correctAnswer = "motivasi / motif",
        audioToSpeak = "动机",
        pictureOptions = listOf(
            PictureOption("u191_s1_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u191_s1_p2_q3_pc1_opt1", "motivasi / motif", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u191_s1_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u191_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s1_p2_m3_1", "动机", "dòngjī", "motivasi / motif"),
            MatchPairItem("u191_s1_p2_m3_2", "动力", "dònglì", "tenaga pendorong / semangat"),
            MatchPairItem("u191_s1_p2_m3_3", "激励", "jīlì", "memotivasi / menyemangati")
        )
    ),

    Exercise(
        id = "u191_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga pendorong / semangat",
        sentenceWithBlank = "动力 (________)",
        targetHanzi = "动力",
        targetPinyin = "dònglì",
        correctAnswer = "dongli",
        keyboardKeys = listOf("d", "o", "n", "g", "l", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "动力"
    ),

    Exercise(
        id = "u191_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotivasi / menyemangati",
        sentenceWithBlank = "激励 (________)",
        targetHanzi = "激励",
        targetPinyin = "jīlì",
        correctAnswer = "jili",
        keyboardKeys = listOf("j", "i", "l", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "激励"
    ),

    Exercise(
        id = "u191_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 的 话 一直 激励 着 我",
        targetPinyin = "Lǎoshī de huà yìzhí jīlì zhe wǒ",
        targetTranslation = "Kata-kata guru selalu menyemangatiku.",
        correctAnswer = "Kata-kata guru selalu menyemangatiku.",
        audioToSpeak = "老师的话一直激励着我",
        options = listOf(
            "Kata-kata guru selalu menyemangatiku.",
            "Semua orang menanti-nantikan liburan segera tiba.",
            "Saya selalu mengidamkan kehidupan tepi pantai yang tenang.",
            "Dia sangat mendambakan kesempatan kuliah di luar negeri."
        )
    ),

    Exercise(
        id = "u191_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 明确 目标 才 有 持久 的 动力",
        targetPinyin = "Yǒu míngquè mùbiāo cái yǒu chíjiǔ de dònglì",
        targetTranslation = "Punya tujuan jelas barulah ada semangat yang bertahan lama.",
        correctAnswer = "Punya tujuan jelas barulah ada semangat yang bertahan lama.",
        illustrationRes = 0,
        audioToSpeak = "有明确目标才有持久的动力",
        options = listOf(
            "Punya tujuan jelas barulah ada semangat yang bertahan lama.",
            "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
            "Harus belajar mengendalikan hasrat belanja sendiri.",
            "Dia tidak sabar ingin tahu hasil wawancara."
        )
    ),

    Exercise(
        id = "u191_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kata-kata guru selalu menyemangatiku.",
        targetHanzi = "老师 的 话 一直 激励 着 我",
        targetPinyin = "Lǎoshī de huà yìzhí jīlì zhe wǒ",
        wordChips = listOf("我:wǒ", "话:huà", "老师:Lǎoshī", "激励:jīlì", "的:de", "一直:yìzhí", "着:zhe"),
        correctAnswer = "老师,的,话,一直,激励,着,我",
        illustrationRes = 0,
        audioToSpeak = "老师的话一直激励着我"
    ),

    Exercise(
        id = "u191_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Punya tujuan jelas barulah ada semangat yang bertahan lama.",
        targetHanzi = "有 明确 目标 才 有 持久 的 动力",
        targetPinyin = "Yǒu míngquè mùbiāo cái yǒu chíjiǔ de dònglì",
        wordChips = listOf("有:Yǒu", "的:de", "有:yǒu", "明确:míngquè", "目标:mùbiāo", "持久:chíjiǔ", "才:cái", "动力:dònglì"),
        correctAnswer = "有,明确,目标,才,有,持久,的,动力",
        audioToSpeak = "有明确目标才有持久的动力"
    )
)
