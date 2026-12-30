package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab121Stage5Part1Exercises = listOf(
    Exercise(
        id = "u121_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司需要优秀的人才。",
        targetPinyin = "Gōngsī xūyào yōuxiùde réncái.",
        targetTranslation = "Perusahaan membutuhkan talenta yang unggul.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公司:Gōngsī", "需要:xūyào", "人才。:réncái.", "优秀的:yōuxiùde"),
        correctAnswer = "公司,需要,优秀的,人才。",
        audioToSpeak = "公司需要优秀的人才。"
    ),
    Exercise(
        id = "u121_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个湖是人工的。",
        targetPinyin = "Zhège hú shì réngōng de.",
        targetTranslation = "Danau ini adalah buatan manusia.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("湖:hú", "人工:réngōng", "这个:Zhège", "是:shì", "的。:de."),
        correctAnswer = "这个,湖,是,人工,的。",
        audioToSpeak = "这个湖是人工的。"
    ),
    Exercise(
        id = "u121_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司需要优秀的人才。",
        targetPinyin = "Gōngsī xūyào yōuxiùde réncái.",
        targetTranslation = "Perusahaan membutuhkan talenta yang unggul.",
        sentenceWithBlank = "____ 需要 优秀的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "人才。:réncái.", "需要:xūyào", "优秀的:yōuxiùde"),
        correctAnswer = "公司,人才。",
        audioToSpeak = "公司需要优秀的人才。"
    ),
    Exercise(
        id = "u121_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个湖是人工的。",
        targetPinyin = "Zhège hú shì réngōng de.",
        targetTranslation = "Danau ini adalah buatan manusia.",
        sentenceWithBlank = "____ 湖 是 人工 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "的。:de.", "湖:hú", "人工:réngōng"),
        correctAnswer = "这个,的。",
        audioToSpeak = "这个湖是人工的。"
    ),
    Exercise(
        id = "u121_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人才",
        targetPinyin = "réncái",
        targetTranslation = "Orang berbakat / talenta",
        correctAnswer = "Orang berbakat / talenta",
        audioToSpeak = "人才",
        pictureOptions = listOf(
            PictureOption("u121_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u121_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s5_p1_opt1_1", "Orang berbakat / talenta", "", R.drawable.art_edu_study, true),
            PictureOption("u121_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u121_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人工",
        targetPinyin = "réngōng",
        targetTranslation = "Buatan / tenaga manusia",
        correctAnswer = "Buatan / tenaga manusia",
        audioToSpeak = "人工",
        pictureOptions = listOf(
            PictureOption("u121_s5_p1_opt2_1", "Buatan / tenaga manusia", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u121_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u121_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u121_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u121_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s5_p1_m3_1", "人才", "réncái", "Orang berbakat / talenta"),
            MatchPairItem("u121_s5_p1_m3_2", "人工", "réngōng", "Buatan / tenaga manusia")
        )
    ),

    Exercise(
        id = "u121_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Orang berbakat / talenta",
        sentenceWithBlank = "人才 (________)",
        targetHanzi = "人才",
        targetPinyin = "réncái",
        correctAnswer = "rencai",
        keyboardKeys = listOf("r", "e", "n", "c", "a", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人才"
    ),

    Exercise(
        id = "u121_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buatan / tenaga manusia",
        sentenceWithBlank = "人工 (________)",
        targetHanzi = "人工",
        targetPinyin = "réngōng",
        correctAnswer = "rengong",
        keyboardKeys = listOf("r", "e", "n", "g", "o", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "人工"
    ),

    Exercise(
        id = "u121_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 需要 优秀的 人才。",
        targetPinyin = "Gōngsī xūyào yōuxiùde réncái.",
        targetTranslation = "Perusahaan membutuhkan talenta yang unggul.",
        correctAnswer = "Perusahaan membutuhkan talenta yang unggul.",
        audioToSpeak = "公司需要优秀的人才。",
        options = listOf(
            "Perusahaan membutuhkan talenta yang unggul.",
            "Terkadang diri sendiri adalah musuh terbesar.",
            "Populasi kota ini sangat banyak.",
            "Pejalan kaki di jalan sangat banyak."
        )
    ),

    Exercise(
        id = "u121_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 湖 是 人工 的。",
        targetPinyin = "Zhège hú shì réngōng de.",
        targetTranslation = "Danau ini adalah buatan manusia.",
        correctAnswer = "Danau ini adalah buatan manusia.",
        illustrationRes = 0,
        audioToSpeak = "这个湖是人工的。",
        options = listOf(
            "Danau ini adalah buatan manusia.",
            "Sekarang biaya tenaga manusia semakin tinggi.",
            "Sekolah mendidik banyak talenta yang berguna.",
            "Adik perempuan sangat mandiri."
        )
    ),

    Exercise(
        id = "u121_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan membutuhkan talenta yang unggul.",
        targetHanzi = "公司 需要 优秀的 人才。",
        targetPinyin = "Gōngsī xūyào yōuxiùde réncái.",
        wordChips = listOf("公司:Gōngsī", "需要:xūyào", "人才。:réncái.", "优秀的:yōuxiùde"),
        correctAnswer = "公司,需要,优秀的,人才。",
        illustrationRes = 0,
        audioToSpeak = "公司需要优秀的人才。"
    ),

    Exercise(
        id = "u121_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Danau ini adalah buatan manusia.",
        targetHanzi = "这个 湖 是 人工 的。",
        targetPinyin = "Zhège hú shì réngōng de.",
        wordChips = listOf("湖:hú", "人工:réngōng", "这个:Zhège", "是:shì", "的。:de."),
        correctAnswer = "这个,湖,是,人工,的。",
        audioToSpeak = "这个湖是人工的。"
    )
)

val bab121Stage5Part2Exercises = listOf(
    Exercise(
        id = "u121_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人工",
        targetPinyin = "réngōng",
        targetTranslation = "Buatan / tenaga manusia",
        correctAnswer = "Buatan / tenaga manusia",
        audioToSpeak = "人工",
        pictureOptions = listOf(
            PictureOption("u121_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u121_s5_p2_opt1_1", "Buatan / tenaga manusia", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u121_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u121_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u121_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人才",
        targetPinyin = "réncái",
        targetTranslation = "Orang berbakat / talenta",
        correctAnswer = "Orang berbakat / talenta",
        audioToSpeak = "人才",
        pictureOptions = listOf(
            PictureOption("u121_s5_p2_q2_pc1_opt4", "Orang berbakat / talenta", "", R.drawable.art_edu_study, true),
            PictureOption("u121_s5_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u121_s5_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s5_p2_q2_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u121_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s5_p2_m2_1", "人才", "réncái", "Orang berbakat / talenta"),
            MatchPairItem("u121_s5_p2_m2_2", "人工", "réngōng", "Buatan / tenaga manusia")
        )
    ),

    Exercise(
        id = "u121_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buatan / tenaga manusia",
        sentenceWithBlank = "人工 (________)",
        targetHanzi = "人工",
        targetPinyin = "réngōng",
        correctAnswer = "rengong",
        keyboardKeys = listOf("r", "e", "n", "g", "o", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "人工"
    ),

    Exercise(
        id = "u121_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 人工 费用 越来越 高 了。",
        targetPinyin = "Xiànzài réngōng fèiyòng yuèláiyuè gāo le.",
        targetTranslation = "Sekarang biaya tenaga manusia semakin tinggi.",
        correctAnswer = "Sekarang biaya tenaga manusia semakin tinggi.",
        audioToSpeak = "现在人工费用越来越高了。",
        options = listOf(
            "Sekarang biaya tenaga manusia semakin tinggi.",
            "Populasi kota ini sangat banyak.",
            "Pejalan kaki di jalan sangat banyak.",
            "Saya melihatmu di tengah kerumunan."
        )
    ),

    Exercise(
        id = "u121_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 培养 了 很多 有用的 人才。",
        targetPinyin = "Xuéxiào péiyǎng le hěnduō yǒuyòngde réncái.",
        targetTranslation = "Sekolah mendidik banyak talenta yang berguna.",
        correctAnswer = "Sekolah mendidik banyak talenta yang berguna.",
        illustrationRes = 0,
        audioToSpeak = "学校培养了很多有用的人才。",
        options = listOf(
            "Sekolah mendidik banyak talenta yang berguna.",
            "Sekarang biaya tenaga manusia semakin tinggi.",
            "Adik perempuan sangat mandiri.",
            "Kamu sungguh luar biasa!"
        )
    ),

    Exercise(
        id = "u121_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang biaya tenaga manusia semakin tinggi.",
        targetHanzi = "现在 人工 费用 越来越 高 了。",
        targetPinyin = "Xiànzài réngōng fèiyòng yuèláiyuè gāo le.",
        wordChips = listOf("了。:le.", "越来越:yuèláiyuè", "费用:fèiyòng", "高:gāo", "人工:réngōng", "现在:Xiànzài"),
        correctAnswer = "现在,人工,费用,越来越,高,了。",
        illustrationRes = 0,
        audioToSpeak = "现在人工费用越来越高了。"
    ),

    Exercise(
        id = "u121_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah mendidik banyak talenta yang berguna.",
        targetHanzi = "学校 培养 了 很多 有用的 人才。",
        targetPinyin = "Xuéxiào péiyǎng le hěnduō yǒuyòngde réncái.",
        wordChips = listOf("人才。:réncái.", "很多:hěnduō", "了:le", "学校:Xuéxiào", "有用的:yǒuyòngde", "培养:péiyǎng"),
        correctAnswer = "学校,培养,了,很多,有用的,人才。",
        audioToSpeak = "学校培养了很多有用的人才。"
    )
)
