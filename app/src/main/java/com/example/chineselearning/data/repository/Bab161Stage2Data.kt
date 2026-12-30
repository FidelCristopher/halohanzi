package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage2Part1Exercises = listOf(
    Exercise(
        id = "u161_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司需要很多资金。",
        targetPinyin = "Gōngsī xūyào hěn duō zījīn.",
        targetTranslation = "Perusahaan membutuhkan banyak dana.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("需要:xūyào", "很:hěn", "多:duō", "公司:Gōngsī", "资金。:zījīn."),
        correctAnswer = "公司,需要,很,多,资金。",
        audioToSpeak = "公司需要很多资金。"
    ),
    Exercise(
        id = "u161_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他工作很投入。",
        targetPinyin = "Tā gōngzuò hěn tóurù.",
        targetTranslation = "Dia sangat fokus dalam bekerja.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "很:hěn", "投入。:tóurù.", "工作:gōngzuò"),
        correctAnswer = "他,工作,很,投入。",
        audioToSpeak = "他工作很投入。"
    ),
    Exercise(
        id = "u161_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司需要很多资金。",
        targetPinyin = "Gōngsī xūyào hěn duō zījīn.",
        targetTranslation = "Perusahaan membutuhkan banyak dana.",
        sentenceWithBlank = "____ 需要 很 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "资金。:zījīn.", "需要:xūyào", "很:hěn"),
        correctAnswer = "公司,资金。",
        audioToSpeak = "公司需要很多资金。"
    ),
    Exercise(
        id = "u161_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他工作很投入。",
        targetPinyin = "Tā gōngzuò hěn tóurù.",
        targetTranslation = "Dia sangat fokus dalam bekerja.",
        sentenceWithBlank = "____ 工作 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "投入。:tóurù.", "很:hěn", "工作:gōngzuò"),
        correctAnswer = "他,投入。",
        audioToSpeak = "他工作很投入。"
    ),
    Exercise(
        id = "u161_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资金",
        targetPinyin = "zījīn",
        targetTranslation = "Dana / modal",
        correctAnswer = "Dana / modal",
        audioToSpeak = "资金",
        pictureOptions = listOf(
            PictureOption("u161_s2_p1_opt1_1", "Dana / modal", "", R.drawable.art_eval_trophy, true),
            PictureOption("u161_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u161_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u161_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u161_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投入",
        targetPinyin = "tóurù",
        targetTranslation = "Berinvestasi / mencurahkan",
        correctAnswer = "Berinvestasi / mencurahkan",
        audioToSpeak = "投入",
        pictureOptions = listOf(
            PictureOption("u161_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u161_s2_p1_opt2_1", "Berinvestasi / mencurahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u161_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u161_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u161_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投",
        targetPinyin = "tóu",
        targetTranslation = "Melempar / menyetor",
        correctAnswer = "Melempar / menyetor",
        audioToSpeak = "投",
        pictureOptions = listOf(
            PictureOption("u161_s2_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u161_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u161_s2_p1_q3_pc1_opt3", "Melempar / menyetor", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u161_s2_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u161_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s2_p1_m3_1", "资金", "zījīn", "Dana / modal"),
            MatchPairItem("u161_s2_p1_m3_2", "投入", "tóurù", "Berinvestasi / mencurahkan"),
            MatchPairItem("u161_s2_p1_m3_3", "投", "tóu", "Melempar / menyetor")
        )
    ),

    Exercise(
        id = "u161_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dana / modal",
        sentenceWithBlank = "资金 (________)",
        targetHanzi = "资金",
        targetPinyin = "zījīn",
        correctAnswer = "zijin",
        keyboardKeys = listOf("z", "i", "j", "n", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "资金"
    ),

    Exercise(
        id = "u161_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berinvestasi / mencurahkan",
        sentenceWithBlank = "投入 (________)",
        targetHanzi = "投入",
        targetPinyin = "tóurù",
        correctAnswer = "touru",
        keyboardKeys = listOf("t", "o", "u", "r", "a", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "投入"
    ),

    Exercise(
        id = "u161_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 需要 很 多 资金。",
        targetPinyin = "Gōngsī xūyào hěn duō zījīn.",
        targetTranslation = "Perusahaan membutuhkan banyak dana.",
        correctAnswer = "Perusahaan membutuhkan banyak dana.",
        audioToSpeak = "公司需要很多资金。",
        options = listOf(
            "Perusahaan membutuhkan banyak dana.",
            "Saya mengirim CV ke perusahaan itu.",
            "Kami mencurahkan banyak waktu untuk belajar.",
            "Laba tahun ini sangat tinggi."
        )
    ),

    Exercise(
        id = "u161_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 工作 很 投入。",
        targetPinyin = "Tā gōngzuò hěn tóurù.",
        targetTranslation = "Dia sangat fokus dalam bekerja.",
        correctAnswer = "Dia sangat fokus dalam bekerja.",
        illustrationRes = 0,
        audioToSpeak = "他工作很投入。",
        options = listOf(
            "Dia sangat fokus dalam bekerja.",
            "Toko ini merugi.",
            "Kita harus melindungi kepentingan semua orang.",
            "Berbisnis kadang untung kadang rugi."
        )
    ),

    Exercise(
        id = "u161_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan membutuhkan banyak dana.",
        targetHanzi = "公司 需要 很 多 资金。",
        targetPinyin = "Gōngsī xūyào hěn duō zījīn.",
        wordChips = listOf("需要:xūyào", "很:hěn", "多:duō", "公司:Gōngsī", "资金。:zījīn."),
        correctAnswer = "公司,需要,很,多,资金。",
        illustrationRes = 0,
        audioToSpeak = "公司需要很多资金。"
    ),

    Exercise(
        id = "u161_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat fokus dalam bekerja.",
        targetHanzi = "他 工作 很 投入。",
        targetPinyin = "Tā gōngzuò hěn tóurù.",
        wordChips = listOf("他:Tā", "很:hěn", "投入。:tóurù.", "工作:gōngzuò"),
        correctAnswer = "他,工作,很,投入。",
        audioToSpeak = "他工作很投入。"
    )
)

val bab161Stage2Part2Exercises = listOf(
    Exercise(
        id = "u161_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投入",
        targetPinyin = "tóurù",
        targetTranslation = "Berinvestasi / mencurahkan",
        correctAnswer = "Berinvestasi / mencurahkan",
        audioToSpeak = "投入",
        pictureOptions = listOf(
            PictureOption("u161_s2_p2_opt1_1", "Berinvestasi / mencurahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u161_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u161_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u161_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u161_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投",
        targetPinyin = "tóu",
        targetTranslation = "Melempar / menyetor",
        correctAnswer = "Melempar / menyetor",
        audioToSpeak = "投",
        pictureOptions = listOf(
            PictureOption("u161_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u161_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u161_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u161_s2_p2_opt2_1", "Melempar / menyetor", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u161_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资金",
        targetPinyin = "zījīn",
        targetTranslation = "Dana / modal",
        correctAnswer = "Dana / modal",
        audioToSpeak = "资金",
        pictureOptions = listOf(
            PictureOption("u161_s2_p2_q3_pc1_opt3", "Dana / modal", "", R.drawable.art_eval_trophy, true),
            PictureOption("u161_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u161_s2_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u161_s2_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u161_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s2_p2_m3_1", "资金", "zījīn", "Dana / modal"),
            MatchPairItem("u161_s2_p2_m3_2", "投入", "tóurù", "Berinvestasi / mencurahkan"),
            MatchPairItem("u161_s2_p2_m3_3", "投", "tóu", "Melempar / menyetor")
        )
    ),

    Exercise(
        id = "u161_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berinvestasi / mencurahkan",
        sentenceWithBlank = "投入 (________)",
        targetHanzi = "投入",
        targetPinyin = "tóurù",
        correctAnswer = "touru",
        keyboardKeys = listOf("t", "o", "u", "r", "a", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "投入"
    ),

    Exercise(
        id = "u161_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melempar / menyetor",
        sentenceWithBlank = "投 (________)",
        targetHanzi = "投",
        targetPinyin = "tóu",
        correctAnswer = "tou",
        keyboardKeys = listOf("t", "o", "u", "a", "e", "i", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "投"
    ),

    Exercise(
        id = "u161_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 给 那个 公司 投了 简历。",
        targetPinyin = "Wǒ gěi nàgè gōngsī tóule jiǎnlì.",
        targetTranslation = "Saya mengirim CV ke perusahaan itu.",
        correctAnswer = "Saya mengirim CV ke perusahaan itu.",
        audioToSpeak = "我给那个公司投了简历。",
        options = listOf(
            "Saya mengirim CV ke perusahaan itu.",
            "Kami mencurahkan banyak waktu untuk belajar.",
            "Laba tahun ini sangat tinggi.",
            "Toko ini merugi."
        )
    ),

    Exercise(
        id = "u161_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 投入了 很 多 时间 学习。",
        targetPinyin = "Wǒmen tóurùle hěn duō shíjiān xuéxí.",
        targetTranslation = "Kami mencurahkan banyak waktu untuk belajar.",
        correctAnswer = "Kami mencurahkan banyak waktu untuk belajar.",
        illustrationRes = 0,
        audioToSpeak = "我们投入了很多时间学习。",
        options = listOf(
            "Kami mencurahkan banyak waktu untuk belajar.",
            "Kita harus melindungi kepentingan semua orang.",
            "Berbisnis kadang untung kadang rugi.",
            "Setiap orang harus membayar pajak."
        )
    ),

    Exercise(
        id = "u161_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mengirim CV ke perusahaan itu.",
        targetHanzi = "我 给 那个 公司 投了 简历。",
        targetPinyin = "Wǒ gěi nàgè gōngsī tóule jiǎnlì.",
        wordChips = listOf("给:gěi", "我:Wǒ", "公司:gōngsī", "那个:nàgè", "投了:tóule", "简历。:jiǎnlì."),
        correctAnswer = "我,给,那个,公司,投了,简历。",
        illustrationRes = 0,
        audioToSpeak = "我给那个公司投了简历。"
    ),

    Exercise(
        id = "u161_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mencurahkan banyak waktu untuk belajar.",
        targetHanzi = "我们 投入了 很 多 时间 学习。",
        targetPinyin = "Wǒmen tóurùle hěn duō shíjiān xuéxí.",
        wordChips = listOf("很:hěn", "多:duō", "学习。:xuéxí.", "投入了:tóurùle", "我们:Wǒmen", "时间:shíjiān"),
        correctAnswer = "我们,投入了,很,多,时间,学习。",
        audioToSpeak = "我们投入了很多时间学习。"
    )
)
