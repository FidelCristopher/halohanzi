package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage5Part1Exercises = listOf(
    Exercise(
        id = "u164_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是大家的成果。",
        targetPinyin = "Zhè shì dàjiā de chéngguǒ.",
        targetTranslation = "Ini adalah hasil kerja semua orang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("成果。:chéngguǒ.", "大家:dàjiā", "这:Zhè", "的:de", "是:shì"),
        correctAnswer = "这,是,大家,的,成果。",
        audioToSpeak = "这是大家的成果。"
    ),
    Exercise(
        id = "u164_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "树上结了苹果。",
        targetPinyin = "Shù shàng jié le píngguǒ.",
        targetTranslation = "Di pohon berbuah apel.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "上:shàng", "结:jié", "树:Shù", "苹果。:píngguǒ."),
        correctAnswer = "树,上,结,了,苹果。",
        audioToSpeak = "树上结了苹果。"
    ),
    Exercise(
        id = "u164_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是大家的成果。",
        targetPinyin = "Zhè shì dàjiā de chéngguǒ.",
        targetTranslation = "Ini adalah hasil kerja semua orang.",
        sentenceWithBlank = "____ 是 大家 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "成果。:chéngguǒ.", "大家:dàjiā", "的:de"),
        correctAnswer = "这,成果。",
        audioToSpeak = "这是大家的成果。"
    ),
    Exercise(
        id = "u164_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "树上结了苹果。",
        targetPinyin = "Shù shàng jié le píngguǒ.",
        targetTranslation = "Di pohon berbuah apel.",
        sentenceWithBlank = "____ 上 结 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("树:Shù", "苹果。:píngguǒ.", "了:le", "上:shàng"),
        correctAnswer = "树,苹果。",
        audioToSpeak = "树上结了苹果。"
    ),
    Exercise(
        id = "u164_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成果",
        targetPinyin = "chéngguǒ",
        targetTranslation = "Hasil / capaian",
        correctAnswer = "Hasil / capaian",
        audioToSpeak = "成果",
        pictureOptions = listOf(
            PictureOption("u164_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u164_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u164_s5_p1_opt1_1", "Hasil / capaian", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u164_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成就",
        targetPinyin = "chéngjiù",
        targetTranslation = "Prestasi / pencapaian",
        correctAnswer = "Prestasi / pencapaian",
        audioToSpeak = "成就",
        pictureOptions = listOf(
            PictureOption("u164_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u164_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u164_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u164_s5_p1_opt2_1", "Prestasi / pencapaian", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u164_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结",
        targetPinyin = "jié",
        targetTranslation = "Mengikat / berbuah hasil",
        correctAnswer = "Mengikat / berbuah hasil",
        audioToSpeak = "结",
        pictureOptions = listOf(
            PictureOption("u164_s5_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u164_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u164_s5_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u164_s5_p1_q3_pc1_opt2", "Mengikat / berbuah hasil", "", R.drawable.art_target_goal, true)
        )
    ),
    Exercise(
        id = "u164_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s5_p1_m3_1", "成果", "chéngguǒ", "Hasil / capaian"),
            MatchPairItem("u164_s5_p1_m3_2", "成就", "chéngjiù", "Prestasi / pencapaian"),
            MatchPairItem("u164_s5_p1_m3_3", "结", "jié", "Mengikat / berbuah hasil")
        )
    ),

    Exercise(
        id = "u164_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hasil / capaian",
        sentenceWithBlank = "成果 (________)",
        targetHanzi = "成果",
        targetPinyin = "chéngguǒ",
        correctAnswer = "chengguo",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "u", "o", "a", "i", "s", "t", "l"),
        audioToSpeak = "成果"
    ),

    Exercise(
        id = "u164_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Prestasi / pencapaian",
        sentenceWithBlank = "成就 (________)",
        targetHanzi = "成就",
        targetPinyin = "chéngjiù",
        correctAnswer = "chengjiu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "j", "i", "u", "a", "o", "s", "t"),
        audioToSpeak = "成就"
    ),

    Exercise(
        id = "u164_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 大家 的 成果。",
        targetPinyin = "Zhè shì dàjiā de chéngguǒ.",
        targetTranslation = "Ini adalah hasil kerja semua orang.",
        correctAnswer = "Ini adalah hasil kerja semua orang.",
        audioToSpeak = "这是大家的成果。",
        options = listOf(
            "Ini adalah hasil kerja semua orang.",
            "Asal berusaha pasti bisa mewujudkan target.",
            "Kemajuanmu sangat besar.",
            "Efisiensi kerjanya sangat tinggi."
        )
    ),

    Exercise(
        id = "u164_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "树 上 结 了 苹果。",
        targetPinyin = "Shù shàng jié le píngguǒ.",
        targetTranslation = "Di pohon berbuah apel.",
        correctAnswer = "Di pohon berbuah apel.",
        illustrationRes = 0,
        audioToSpeak = "树上结了苹果。",
        options = listOf(
            "Di pohon berbuah apel.",
            "Dia memiliki prestasi besar di bidang sains.",
            "Hasil belajar tahun ini sangat terlihat.",
            "Dia membentuk kebiasaan baik."
        )
    ),

    Exercise(
        id = "u164_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah hasil kerja semua orang.",
        targetHanzi = "这 是 大家 的 成果。",
        targetPinyin = "Zhè shì dàjiā de chéngguǒ.",
        wordChips = listOf("成果。:chéngguǒ.", "大家:dàjiā", "这:Zhè", "的:de", "是:shì"),
        correctAnswer = "这,是,大家,的,成果。",
        illustrationRes = 0,
        audioToSpeak = "这是大家的成果。"
    ),

    Exercise(
        id = "u164_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pohon berbuah apel.",
        targetHanzi = "树 上 结 了 苹果。",
        targetPinyin = "Shù shàng jié le píngguǒ.",
        wordChips = listOf("了:le", "上:shàng", "结:jié", "树:Shù", "苹果。:píngguǒ."),
        correctAnswer = "树,上,结,了,苹果。",
        audioToSpeak = "树上结了苹果。"
    )
)

val bab164Stage5Part2Exercises = listOf(
    Exercise(
        id = "u164_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成就",
        targetPinyin = "chéngjiù",
        targetTranslation = "Prestasi / pencapaian",
        correctAnswer = "Prestasi / pencapaian",
        audioToSpeak = "成就",
        pictureOptions = listOf(
            PictureOption("u164_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u164_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u164_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u164_s5_p2_opt1_1", "Prestasi / pencapaian", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u164_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结",
        targetPinyin = "jié",
        targetTranslation = "Mengikat / berbuah hasil",
        correctAnswer = "Mengikat / berbuah hasil",
        audioToSpeak = "结",
        pictureOptions = listOf(
            PictureOption("u164_s5_p2_opt2_1", "Mengikat / berbuah hasil", "", R.drawable.art_target_goal, true),
            PictureOption("u164_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u164_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u164_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u164_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成果",
        targetPinyin = "chéngguǒ",
        targetTranslation = "Hasil / capaian",
        correctAnswer = "Hasil / capaian",
        audioToSpeak = "成果",
        pictureOptions = listOf(
            PictureOption("u164_s5_p2_q3_pc1_opt4", "Hasil / capaian", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s5_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u164_s5_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u164_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u164_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s5_p2_m3_1", "成果", "chéngguǒ", "Hasil / capaian"),
            MatchPairItem("u164_s5_p2_m3_2", "成就", "chéngjiù", "Prestasi / pencapaian"),
            MatchPairItem("u164_s5_p2_m3_3", "结", "jié", "Mengikat / berbuah hasil")
        )
    ),

    Exercise(
        id = "u164_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Prestasi / pencapaian",
        sentenceWithBlank = "成就 (________)",
        targetHanzi = "成就",
        targetPinyin = "chéngjiù",
        correctAnswer = "chengjiu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "j", "i", "u", "a", "o", "s", "t"),
        audioToSpeak = "成就"
    ),

    Exercise(
        id = "u164_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengikat / berbuah hasil",
        sentenceWithBlank = "结 (________)",
        targetHanzi = "结",
        targetPinyin = "jié",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "结"
    ),

    Exercise(
        id = "u164_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他在 科学上 有 很 大 成就。",
        targetPinyin = "Tāzài kēxuéshàng yǒu hěn dà chéngjiù.",
        targetTranslation = "Dia memiliki prestasi besar di bidang sains.",
        correctAnswer = "Dia memiliki prestasi besar di bidang sains.",
        audioToSpeak = "他在科学上有很大成就。",
        options = listOf(
            "Dia memiliki prestasi besar di bidang sains.",
            "Kemajuanmu sangat besar.",
            "Efisiensi kerjanya sangat tinggi.",
            "Metode ini selain sederhana juga sangat efisien."
        )
    ),

    Exercise(
        id = "u164_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 的 学习 成果 非常 明显。",
        targetPinyin = "Jīnnián de xuéxí chéngguǒ fēicháng míngxiǎn.",
        targetTranslation = "Hasil belajar tahun ini sangat terlihat.",
        correctAnswer = "Hasil belajar tahun ini sangat terlihat.",
        illustrationRes = 0,
        audioToSpeak = "今年的学习成果非常明显。",
        options = listOf(
            "Hasil belajar tahun ini sangat terlihat.",
            "Dia memiliki prestasi besar di bidang sains.",
            "Dia membentuk kebiasaan baik.",
            "Hujan deras menyebabkan kemacetan."
        )
    ),

    Exercise(
        id = "u164_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memiliki prestasi besar di bidang sains.",
        targetHanzi = "他在 科学上 有 很 大 成就。",
        targetPinyin = "Tāzài kēxuéshàng yǒu hěn dà chéngjiù.",
        wordChips = listOf("大:dà", "成就。:chéngjiù.", "有:yǒu", "很:hěn", "他在:Tāzài", "科学上:kēxuéshàng"),
        correctAnswer = "他在,科学上,有,很,大,成就。",
        illustrationRes = 0,
        audioToSpeak = "他在科学上有很大成就。"
    ),

    Exercise(
        id = "u164_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hasil belajar tahun ini sangat terlihat.",
        targetHanzi = "今年 的 学习 成果 非常 明显。",
        targetPinyin = "Jīnnián de xuéxí chéngguǒ fēicháng míngxiǎn.",
        wordChips = listOf("非常:fēicháng", "学习:xuéxí", "成果:chéngguǒ", "的:de", "今年:Jīnnián", "明显。:míngxiǎn."),
        correctAnswer = "今年,的,学习,成果,非常,明显。",
        audioToSpeak = "今年的学习成果非常明显。"
    )
)
