package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage6Part1Exercises = listOf(
    Exercise(
        id = "u151_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是知名专家。",
        targetPinyin = "Tā shì zhīmíng zhuānjiā.",
        targetTranslation = "Dia adalah pakar ternama.",
        dialogueSpeakerText = "今天是结婚周年。",
        dialogueSpeakerPinyin = "Jīntiān shì jiéhūn zhōunián.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "专家。:zhuānjiā.", "他:Tā", "知名:zhīmíng"),
        correctAnswer = "他,是,知名,专家。",
        audioToSpeak = "他是知名专家。"
    ),
    Exercise(
        id = "u151_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天是结婚周年。",
        targetPinyin = "Jīntiān shì jiéhūn zhōunián.",
        targetTranslation = "Hari ini adalah hari jadi pernikahan.",
        dialogueSpeakerText = "他是知名专家。",
        dialogueSpeakerPinyin = "Tā shì zhīmíng zhuānjiā.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("结婚:jiéhūn", "是:shì", "今天:Jīntiān", "周年。:zhōunián."),
        correctAnswer = "今天,是,结婚,周年。",
        audioToSpeak = "今天是结婚周年。"
    ),
    Exercise(
        id = "u151_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是知名专家。",
        targetPinyin = "Tā shì zhīmíng zhuānjiā.",
        targetTranslation = "Dia adalah pakar ternama.",
        sentenceWithBlank = "____ 是 知名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "专家。:zhuānjiā.", "是:shì", "知名:zhīmíng"),
        correctAnswer = "他,专家。",
        audioToSpeak = "他是知名专家。"
    ),
    Exercise(
        id = "u151_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天是结婚周年。",
        targetPinyin = "Jīntiān shì jiéhūn zhōunián.",
        targetTranslation = "Hari ini adalah hari jadi pernikahan.",
        sentenceWithBlank = "____ 是 结婚 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "周年。:zhōunián.", "结婚:jiéhūn", "是:shì"),
        correctAnswer = "今天,周年。",
        audioToSpeak = "今天是结婚周年。"
    ),
    Exercise(
        id = "u151_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领域",
        targetPinyin = "lǐngyù",
        targetTranslation = "Bidang / ranah",
        correctAnswer = "Bidang / ranah",
        audioToSpeak = "领域",
        pictureOptions = listOf(
            PictureOption("u151_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u151_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u151_s6_p1_opt1_1", "Bidang / ranah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u151_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u151_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "知名",
        targetPinyin = "zhīmíng",
        targetTranslation = "Terkenal / ternama",
        correctAnswer = "Terkenal / ternama",
        audioToSpeak = "知名",
        pictureOptions = listOf(
            PictureOption("u151_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u151_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u151_s6_p1_opt2_1", "Terkenal / ternama", "", R.drawable.art_eval_trophy, true),
            PictureOption("u151_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u151_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周年",
        targetPinyin = "zhōunián",
        targetTranslation = "Peringatan tahunan",
        correctAnswer = "Peringatan tahunan",
        audioToSpeak = "周年",
        pictureOptions = listOf(
            PictureOption("u151_s6_p1_q3_pc1_opt3", "Peringatan tahunan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u151_s6_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u151_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s6_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u151_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s6_p1_m3_1", "领域", "lǐngyù", "Bidang / ranah"),
            MatchPairItem("u151_s6_p1_m3_2", "知名", "zhīmíng", "Terkenal / ternama"),
            MatchPairItem("u151_s6_p1_m3_3", "周年", "zhōunián", "Peringatan tahunan")
        )
    ),

    Exercise(
        id = "u151_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bidang / ranah",
        sentenceWithBlank = "领域 (________)",
        targetHanzi = "领域",
        targetPinyin = "lǐngyù",
        correctAnswer = "lingyu",
        keyboardKeys = listOf("l", "i", "n", "g", "y", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "领域"
    ),

    Exercise(
        id = "u151_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terkenal / ternama",
        sentenceWithBlank = "知名 (________)",
        targetHanzi = "知名",
        targetPinyin = "zhīmíng",
        correctAnswer = "zhiming",
        keyboardKeys = listOf("z", "h", "i", "m", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "知名"
    ),

    Exercise(
        id = "u151_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 知名 专家。",
        targetPinyin = "Tā shì zhīmíng zhuānjiā.",
        targetTranslation = "Dia adalah pakar ternama.",
        correctAnswer = "Dia adalah pakar ternama.",
        audioToSpeak = "他是知名专家。",
        options = listOf(
            "Dia adalah pakar ternama.",
            "Saya sudah mendaftar akun baru.",
            "Buku sejarah mencatat peristiwa ini.",
            "Masuk gedung perlu mendaftar di resepsionis."
        )
    ),

    Exercise(
        id = "u151_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 是 结婚 周年。",
        targetPinyin = "Jīntiān shì jiéhūn zhōunián.",
        targetTranslation = "Hari ini adalah hari jadi pernikahan.",
        correctAnswer = "Hari ini adalah hari jadi pernikahan.",
        illustrationRes = 0,
        audioToSpeak = "今天是结婚周年。",
        options = listOf(
            "Hari ini adalah hari jadi pernikahan.",
            "Dia adalah pakar ternama.",
            "Dia sangat berprestasi di bidang kedokteran.",
            "Perusahaan merayakan hari jadi kesepuluh."
        )
    ),

    Exercise(
        id = "u151_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah pakar ternama.",
        targetHanzi = "他 是 知名 专家。",
        targetPinyin = "Tā shì zhīmíng zhuānjiā.",
        wordChips = listOf("是:shì", "专家。:zhuānjiā.", "他:Tā", "知名:zhīmíng"),
        correctAnswer = "他,是,知名,专家。",
        illustrationRes = 0,
        audioToSpeak = "他是知名专家。"
    ),

    Exercise(
        id = "u151_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini adalah hari jadi pernikahan.",
        targetHanzi = "今天 是 结婚 周年。",
        targetPinyin = "Jīntiān shì jiéhūn zhōunián.",
        wordChips = listOf("结婚:jiéhūn", "是:shì", "今天:Jīntiān", "周年。:zhōunián."),
        correctAnswer = "今天,是,结婚,周年。",
        audioToSpeak = "今天是结婚周年。"
    )
)

val bab151Stage6Part2Exercises = listOf(
    Exercise(
        id = "u151_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "知名",
        targetPinyin = "zhīmíng",
        targetTranslation = "Terkenal / ternama",
        correctAnswer = "Terkenal / ternama",
        audioToSpeak = "知名",
        pictureOptions = listOf(
            PictureOption("u151_s6_p2_opt1_1", "Terkenal / ternama", "", R.drawable.art_eval_trophy, true),
            PictureOption("u151_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u151_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u151_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周年",
        targetPinyin = "zhōunián",
        targetTranslation = "Peringatan tahunan",
        correctAnswer = "Peringatan tahunan",
        audioToSpeak = "周年",
        pictureOptions = listOf(
            PictureOption("u151_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s6_p2_opt2_1", "Peringatan tahunan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u151_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u151_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领域",
        targetPinyin = "lǐngyù",
        targetTranslation = "Bidang / ranah",
        correctAnswer = "Bidang / ranah",
        audioToSpeak = "领域",
        pictureOptions = listOf(
            PictureOption("u151_s6_p2_q3_pc1_opt4", "Bidang / ranah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u151_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u151_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u151_s6_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u151_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s6_p2_m3_1", "领域", "lǐngyù", "Bidang / ranah"),
            MatchPairItem("u151_s6_p2_m3_2", "知名", "zhīmíng", "Terkenal / ternama"),
            MatchPairItem("u151_s6_p2_m3_3", "周年", "zhōunián", "Peringatan tahunan")
        )
    ),

    Exercise(
        id = "u151_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terkenal / ternama",
        sentenceWithBlank = "知名 (________)",
        targetHanzi = "知名",
        targetPinyin = "zhīmíng",
        correctAnswer = "zhiming",
        keyboardKeys = listOf("z", "h", "i", "m", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "知名"
    ),

    Exercise(
        id = "u151_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peringatan tahunan",
        sentenceWithBlank = "周年 (________)",
        targetHanzi = "周年",
        targetPinyin = "zhōunián",
        correctAnswer = "zhounian",
        keyboardKeys = listOf("z", "h", "o", "u", "n", "i", "a", "e", "g", "s", "t", "l"),
        audioToSpeak = "周年"
    ),

    Exercise(
        id = "u151_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 在 医学 领域 很有 成就。",
        targetPinyin = "Tā zài yīxué lǐngyù hěnyǒu chéngjiù.",
        targetTranslation = "Dia sangat berprestasi di bidang kedokteran.",
        correctAnswer = "Dia sangat berprestasi di bidang kedokteran.",
        audioToSpeak = "她在医学领域很有成就。",
        options = listOf(
            "Dia sangat berprestasi di bidang kedokteran.",
            "Buku sejarah mencatat peristiwa ini.",
            "Masuk gedung perlu mendaftar di resepsionis.",
            "Dia memimpin kami berkeliling."
        )
    ),

    Exercise(
        id = "u151_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 庆祝 成立 十 周年。",
        targetPinyin = "Gōngsī qìngzhù chénglì shí zhōunián.",
        targetTranslation = "Perusahaan merayakan hari jadi kesepuluh.",
        correctAnswer = "Perusahaan merayakan hari jadi kesepuluh.",
        illustrationRes = 0,
        audioToSpeak = "公司庆祝成立十周年。",
        options = listOf(
            "Perusahaan merayakan hari jadi kesepuluh.",
            "Hari ini adalah hari jadi pernikahan.",
            "Dia sangat berprestasi di bidang kedokteran.",
            "Dia menyeka keringatnya."
        )
    ),

    Exercise(
        id = "u151_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat berprestasi di bidang kedokteran.",
        targetHanzi = "她 在 医学 领域 很有 成就。",
        targetPinyin = "Tā zài yīxué lǐngyù hěnyǒu chéngjiù.",
        wordChips = listOf("医学:yīxué", "领域:lǐngyù", "在:zài", "成就。:chéngjiù.", "她:Tā", "很有:hěnyǒu"),
        correctAnswer = "她,在,医学,领域,很有,成就。",
        illustrationRes = 0,
        audioToSpeak = "她在医学领域很有成就。"
    ),

    Exercise(
        id = "u151_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan merayakan hari jadi kesepuluh.",
        targetHanzi = "公司 庆祝 成立 十 周年。",
        targetPinyin = "Gōngsī qìngzhù chénglì shí zhōunián.",
        wordChips = listOf("成立:chénglì", "周年。:zhōunián.", "庆祝:qìngzhù", "公司:Gōngsī", "十:shí"),
        correctAnswer = "公司,庆祝,成立,十,周年。",
        audioToSpeak = "公司庆祝成立十周年。"
    )
)
