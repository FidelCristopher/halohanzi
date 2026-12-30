package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage5Part1Exercises = listOf(
    Exercise(
        id = "u146_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥是工程师。",
        targetPinyin = "Gēge shì gōngchéngshī.",
        targetTranslation = "Kakak laki-laki seorang insinyur.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工程师。:gōngchéngshī.", "是:shì", "哥哥:Gēge"),
        correctAnswer = "哥哥,是,工程师。",
        audioToSpeak = "哥哥是工程师。"
    ),
    Exercise(
        id = "u146_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间很有限。",
        targetPinyin = "Shíjiān hěn yǒuxiàn.",
        targetTranslation = "Waktunya sangat terbatas.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "有限。:yǒuxiàn.", "时间:Shíjiān"),
        correctAnswer = "时间,很,有限。",
        audioToSpeak = "时间很有限。"
    ),
    Exercise(
        id = "u146_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥是工程师。",
        targetPinyin = "Gēge shì gōngchéngshī.",
        targetTranslation = "Kakak laki-laki seorang insinyur.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "工程师。:gōngchéngshī.", "是:shì", "很:hěn"),
        correctAnswer = "哥哥,工程师。",
        audioToSpeak = "哥哥是工程师。"
    ),
    Exercise(
        id = "u146_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间很有限。",
        targetPinyin = "Shíjiān hěn yǒuxiàn.",
        targetTranslation = "Waktunya sangat terbatas.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "有限。:yǒuxiàn.", "很:hěn", "工程师。:gōngchéngshī."),
        correctAnswer = "时间,有限。",
        audioToSpeak = "时间很有限。"
    ),
    Exercise(
        id = "u146_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工程师",
        targetPinyin = "gōngchéngshī",
        targetTranslation = "Insinyur",
        correctAnswer = "Insinyur",
        audioToSpeak = "工程师",
        pictureOptions = listOf(
            PictureOption("u146_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u146_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u146_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u146_s5_p1_opt1_1", "Insinyur", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u146_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前途",
        targetPinyin = "qiántú",
        targetTranslation = "Masa depan / prospek",
        correctAnswer = "Masa depan / prospek",
        audioToSpeak = "前途",
        pictureOptions = listOf(
            PictureOption("u146_s5_p1_opt2_1", "Masa depan / prospek", "", R.drawable.art_pos_front, true),
            PictureOption("u146_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u146_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u146_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u146_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有限",
        targetPinyin = "yǒuxiàn",
        targetTranslation = "Terbatas",
        correctAnswer = "Terbatas",
        audioToSpeak = "有限",
        pictureOptions = listOf(
            PictureOption("u146_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s5_p1_q3_pc1_opt3", "Terbatas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u146_s5_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u146_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s5_p1_m3_1", "工程师", "gōngchéngshī", "Insinyur"),
            MatchPairItem("u146_s5_p1_m3_2", "前途", "qiántú", "Masa depan / prospek"),
            MatchPairItem("u146_s5_p1_m3_3", "有限", "yǒuxiàn", "Terbatas")
        )
    ),

    Exercise(
        id = "u146_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Insinyur",
        sentenceWithBlank = "工程师 (________)",
        targetHanzi = "工程师",
        targetPinyin = "gōngchéngshī",
        correctAnswer = "gongchengshi",
        keyboardKeys = listOf("g", "o", "n", "c", "h", "e", "s", "i", "a", "u", "t", "l"),
        audioToSpeak = "工程师"
    ),

    Exercise(
        id = "u146_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masa depan / prospek",
        sentenceWithBlank = "前途 (________)",
        targetHanzi = "前途",
        targetPinyin = "qiántú",
        correctAnswer = "qiantu",
        keyboardKeys = listOf("q", "i", "a", "n", "t", "u", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "前途"
    ),

    Exercise(
        id = "u146_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 是 工程师。",
        targetPinyin = "Gēge shì gōngchéngshī.",
        targetTranslation = "Kakak laki-laki seorang insinyur.",
        correctAnswer = "Kakak laki-laki seorang insinyur.",
        audioToSpeak = "哥哥是工程师。",
        options = listOf(
            "Kakak laki-laki seorang insinyur.",
            "Kami pergi ke desa untuk riset lapangan.",
            "Dia adalah cendekiawan terkenal.",
            "Saya suka belajar filsafat."
        )
    ),

    Exercise(
        id = "u146_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 很 有限。",
        targetPinyin = "Shíjiān hěn yǒuxiàn.",
        targetTranslation = "Waktunya sangat terbatas.",
        correctAnswer = "Waktunya sangat terbatas.",
        illustrationRes = 0,
        audioToSpeak = "时间很有限。",
        options = listOf(
            "Waktunya sangat terbatas.",
            "Industri ini punya prospek yang cerah.",
            "Dana kami sangat terbatas.",
            "Kami pergi ke museum."
        )
    ),

    Exercise(
        id = "u146_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki seorang insinyur.",
        targetHanzi = "哥哥 是 工程师。",
        targetPinyin = "Gēge shì gōngchéngshī.",
        wordChips = listOf("工程师。:gōngchéngshī.", "是:shì", "哥哥:Gēge"),
        correctAnswer = "哥哥,是,工程师。",
        illustrationRes = 0,
        audioToSpeak = "哥哥是工程师。"
    ),

    Exercise(
        id = "u146_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktunya sangat terbatas.",
        targetHanzi = "时间 很 有限。",
        targetPinyin = "Shíjiān hěn yǒuxiàn.",
        wordChips = listOf("很:hěn", "有限。:yǒuxiàn.", "时间:Shíjiān"),
        correctAnswer = "时间,很,有限。",
        audioToSpeak = "时间很有限。"
    )
)

val bab146Stage5Part2Exercises = listOf(
    Exercise(
        id = "u146_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前途",
        targetPinyin = "qiántú",
        targetTranslation = "Masa depan / prospek",
        correctAnswer = "Masa depan / prospek",
        audioToSpeak = "前途",
        pictureOptions = listOf(
            PictureOption("u146_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u146_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s5_p2_opt1_1", "Masa depan / prospek", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u146_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有限",
        targetPinyin = "yǒuxiàn",
        targetTranslation = "Terbatas",
        correctAnswer = "Terbatas",
        audioToSpeak = "有限",
        pictureOptions = listOf(
            PictureOption("u146_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u146_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s5_p2_opt2_1", "Terbatas", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u146_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工程师",
        targetPinyin = "gōngchéngshī",
        targetTranslation = "Insinyur",
        correctAnswer = "Insinyur",
        audioToSpeak = "工程师",
        pictureOptions = listOf(
            PictureOption("u146_s5_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u146_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u146_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u146_s5_p2_q3_pc1_opt4", "Insinyur", "", R.drawable.art_calendar_clock, true)
        )
    ),
    Exercise(
        id = "u146_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s5_p2_m3_1", "工程师", "gōngchéngshī", "Insinyur"),
            MatchPairItem("u146_s5_p2_m3_2", "前途", "qiántú", "Masa depan / prospek"),
            MatchPairItem("u146_s5_p2_m3_3", "有限", "yǒuxiàn", "Terbatas")
        )
    ),

    Exercise(
        id = "u146_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masa depan / prospek",
        sentenceWithBlank = "前途 (________)",
        targetHanzi = "前途",
        targetPinyin = "qiántú",
        correctAnswer = "qiantu",
        keyboardKeys = listOf("q", "i", "a", "n", "t", "u", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "前途"
    ),

    Exercise(
        id = "u146_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terbatas",
        sentenceWithBlank = "有限 (________)",
        targetHanzi = "有限",
        targetPinyin = "yǒuxiàn",
        correctAnswer = "youxian",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "n", "e", "g", "h", "s", "t"),
        audioToSpeak = "有限"
    ),

    Exercise(
        id = "u146_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 行业 很 有 前途。",
        targetPinyin = "Zhège hángyè hěn yǒu qiántú.",
        targetTranslation = "Industri ini punya prospek yang cerah.",
        correctAnswer = "Industri ini punya prospek yang cerah.",
        audioToSpeak = "这个行业很有前途。",
        options = listOf(
            "Industri ini punya prospek yang cerah.",
            "Dia adalah cendekiawan terkenal.",
            "Saya suka belajar filsafat.",
            "Konferensi akademik kali ini sangat sukses."
        )
    ),

    Exercise(
        id = "u146_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 的 经费 非常 有限。",
        targetPinyin = "Wǒmen de jīngfèi fēicháng yǒuxiàn.",
        targetTranslation = "Dana kami sangat terbatas.",
        correctAnswer = "Dana kami sangat terbatas.",
        illustrationRes = 0,
        audioToSpeak = "我们的经费非常有限。",
        options = listOf(
            "Dana kami sangat terbatas.",
            "Industri ini punya prospek yang cerah.",
            "Kami pergi ke museum.",
            "Anak itu sudah masuk taman kanak-kanak."
        )
    ),

    Exercise(
        id = "u146_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Industri ini punya prospek yang cerah.",
        targetHanzi = "这个 行业 很 有 前途。",
        targetPinyin = "Zhège hángyè hěn yǒu qiántú.",
        wordChips = listOf("行业:hángyè", "有:yǒu", "前途。:qiántú.", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,行业,很,有,前途。",
        illustrationRes = 0,
        audioToSpeak = "这个行业很有前途。"
    ),

    Exercise(
        id = "u146_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dana kami sangat terbatas.",
        targetHanzi = "我们 的 经费 非常 有限。",
        targetPinyin = "Wǒmen de jīngfèi fēicháng yǒuxiàn.",
        wordChips = listOf("有限。:yǒuxiàn.", "经费:jīngfèi", "我们:Wǒmen", "非常:fēicháng", "的:de"),
        correctAnswer = "我们,的,经费,非常,有限。",
        audioToSpeak = "我们的经费非常有限。"
    )
)
