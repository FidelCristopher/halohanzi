package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage3Part1Exercises = listOf(
    Exercise(
        id = "u87_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们队很团结。",
        targetPinyin = "Wǒmen duì hěn tuánjié.",
        targetTranslation = "Tim kami sangat kompak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("团结。:tuánjié.", "队:duì", "我们:Wǒmen", "很:hěn"),
        correctAnswer = "我们,队,很,团结。",
        audioToSpeak = "我们队很团结。"
    ),
    Exercise(
        id = "u87_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是足球队员。",
        targetPinyin = "Tā shì zúqiú duìyuán.",
        targetTranslation = "Dia adalah anggota tim sepak bola.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "队员。:duìyuán.", "足球:zúqiú", "是:shì"),
        correctAnswer = "他,是,足球,队员。",
        audioToSpeak = "他是足球队员。"
    ),
    Exercise(
        id = "u87_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们队很团结。",
        targetPinyin = "Wǒmen duì hěn tuánjié.",
        targetTranslation = "Tim kami sangat kompak.",
        sentenceWithBlank = "____ 队 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "团结。:tuánjié.", "队:duì", "很:hěn"),
        correctAnswer = "我们,团结。",
        audioToSpeak = "我们队很团结。"
    ),
    Exercise(
        id = "u87_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是足球队员。",
        targetPinyin = "Tā shì zúqiú duìyuán.",
        targetTranslation = "Dia adalah anggota tim sepak bola.",
        sentenceWithBlank = "____ 是 足球 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "队员。:duìyuán.", "足球:zúqiú", "是:shì"),
        correctAnswer = "他,队员。",
        audioToSpeak = "他是足球队员。"
    ),
    Exercise(
        id = "u87_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队",
        targetPinyin = "duì",
        targetTranslation = "Tim / regu",
        correctAnswer = "Tim / regu",
        audioToSpeak = "队",
        pictureOptions = listOf(
            PictureOption("u87_s3_p1_opt1_1", "Tim / regu", "", R.drawable.art_sport_soccer, true),
            PictureOption("u87_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u87_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u87_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u87_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队员",
        targetPinyin = "duìyuán",
        targetTranslation = "Anggota tim",
        correctAnswer = "Anggota tim",
        audioToSpeak = "队员",
        pictureOptions = listOf(
            PictureOption("u87_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u87_s3_p1_opt2_1", "Anggota tim", "", R.drawable.art_work_clipboard, true),
            PictureOption("u87_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u87_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u87_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球队",
        targetPinyin = "qiúduì",
        targetTranslation = "Tim bola",
        correctAnswer = "Tim bola",
        audioToSpeak = "球队",
        pictureOptions = listOf(
            PictureOption("u87_s3_p1_q3_pc1_opt4", "Tim bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u87_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u87_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u87_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u87_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s3_p1_m3_1", "队", "duì", "Tim / regu"),
            MatchPairItem("u87_s3_p1_m3_2", "队员", "duìyuán", "Anggota tim"),
            MatchPairItem("u87_s3_p1_m3_3", "球队", "qiúduì", "Tim bola")
        )
    ),

    Exercise(
        id = "u87_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tim / regu",
        sentenceWithBlank = "队 (________)",
        targetHanzi = "队",
        targetPinyin = "duì",
        correctAnswer = "dui",
        keyboardKeys = listOf("d", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "队"
    ),

    Exercise(
        id = "u87_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Anggota tim",
        sentenceWithBlank = "队员 (________)",
        targetHanzi = "队员",
        targetPinyin = "duìyuán",
        correctAnswer = "duiyuan",
        keyboardKeys = listOf("d", "u", "i", "y", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "队员"
    ),

    Exercise(
        id = "u87_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 队 很 团结。",
        targetPinyin = "Wǒmen duì hěn tuánjié.",
        targetTranslation = "Tim kami sangat kompak.",
        correctAnswer = "Tim kami sangat kompak.",
        audioToSpeak = "我们队很团结。",
        options = listOf(
            "Tim kami sangat kompak.",
            "Ikan kecil ini masih hidup.",
            "Dia adalah anggota tim sepak bola.",
            "Tim bola ini sangat terkenal."
        )
    ),

    Exercise(
        id = "u87_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 足球 队员。",
        targetPinyin = "Tā shì zúqiú duìyuán.",
        targetTranslation = "Dia adalah anggota tim sepak bola.",
        correctAnswer = "Dia adalah anggota tim sepak bola.",
        illustrationRes = 0,
        audioToSpeak = "他是足球队员。",
        options = listOf(
            "Dia adalah anggota tim sepak bola.",
            "Ayah adalah seorang penggemar bola.",
            "Dia memutuskan ikut bertanding besok.",
            "Kejuaraan besar internasional tahun ini sangat seru."
        )
    ),

    Exercise(
        id = "u87_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami sangat kompak.",
        targetHanzi = "我们 队 很 团结。",
        targetPinyin = "Wǒmen duì hěn tuánjié.",
        wordChips = listOf("团结。:tuánjié.", "队:duì", "我们:Wǒmen", "很:hěn"),
        correctAnswer = "我们,队,很,团结。",
        illustrationRes = 0,
        audioToSpeak = "我们队很团结。"
    ),

    Exercise(
        id = "u87_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah anggota tim sepak bola.",
        targetHanzi = "他 是 足球 队员。",
        targetPinyin = "Tā shì zúqiú duìyuán.",
        wordChips = listOf("他:Tā", "队员。:duìyuán.", "足球:zúqiú", "是:shì"),
        correctAnswer = "他,是,足球,队员。",
        audioToSpeak = "他是足球队员。"
    )
)

val bab87Stage3Part2Exercises = listOf(
    Exercise(
        id = "u87_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队员",
        targetPinyin = "duìyuán",
        targetTranslation = "Anggota tim",
        correctAnswer = "Anggota tim",
        audioToSpeak = "队员",
        pictureOptions = listOf(
            PictureOption("u87_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u87_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u87_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u87_s3_p2_opt1_1", "Anggota tim", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u87_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球队",
        targetPinyin = "qiúduì",
        targetTranslation = "Tim bola",
        correctAnswer = "Tim bola",
        audioToSpeak = "球队",
        pictureOptions = listOf(
            PictureOption("u87_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u87_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u87_s3_p2_opt2_1", "Tim bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u87_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u87_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队",
        targetPinyin = "duì",
        targetTranslation = "Tim / regu",
        correctAnswer = "Tim / regu",
        audioToSpeak = "队",
        pictureOptions = listOf(
            PictureOption("u87_s3_p2_q3_pc1_opt4", "Tim / regu", "", R.drawable.art_sport_soccer, true),
            PictureOption("u87_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u87_s3_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u87_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u87_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s3_p2_m3_1", "队", "duì", "Tim / regu"),
            MatchPairItem("u87_s3_p2_m3_2", "队员", "duìyuán", "Anggota tim"),
            MatchPairItem("u87_s3_p2_m3_3", "球队", "qiúduì", "Tim bola")
        )
    ),

    Exercise(
        id = "u87_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Anggota tim",
        sentenceWithBlank = "队员 (________)",
        targetHanzi = "队员",
        targetPinyin = "duìyuán",
        correctAnswer = "duiyuan",
        keyboardKeys = listOf("d", "u", "i", "y", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "队员"
    ),

    Exercise(
        id = "u87_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tim bola",
        sentenceWithBlank = "球队 (________)",
        targetHanzi = "球队",
        targetPinyin = "qiúduì",
        correctAnswer = "qiudui",
        keyboardKeys = listOf("q", "i", "u", "d", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "球队"
    ),

    Exercise(
        id = "u87_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 支 球队 非常 有名。",
        targetPinyin = "Zhè zhī qiúduì fēicháng yǒumíng.",
        targetTranslation = "Tim bola ini sangat terkenal.",
        correctAnswer = "Tim bola ini sangat terkenal.",
        audioToSpeak = "这支球队非常有名。",
        options = listOf(
            "Tim bola ini sangat terkenal.",
            "Tim kami sangat kompak.",
            "Dia adalah anggota tim sepak bola.",
            "Semua anggota tim sedang berlatih dengan serius."
        )
    ),

    Exercise(
        id = "u87_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "所有 队员 都 在 认真 练习。",
        targetPinyin = "Suǒyǒu duìyuán dōu zài rènzhēn liànxí.",
        targetTranslation = "Semua anggota tim sedang berlatih dengan serius.",
        correctAnswer = "Semua anggota tim sedang berlatih dengan serius.",
        illustrationRes = 0,
        audioToSpeak = "所有队员都在认真练习。",
        options = listOf(
            "Semua anggota tim sedang berlatih dengan serius.",
            "Dia memutuskan ikut bertanding besok.",
            "Kejuaraan besar internasional tahun ini sangat seru.",
            "Banyak penggemar bola datang menonton pertandingan ini."
        )
    ),

    Exercise(
        id = "u87_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim bola ini sangat terkenal.",
        targetHanzi = "这 支 球队 非常 有名。",
        targetPinyin = "Zhè zhī qiúduì fēicháng yǒumíng.",
        wordChips = listOf("有名。:yǒumíng.", "球队:qiúduì", "这:Zhè", "非常:fēicháng", "支:zhī"),
        correctAnswer = "这,支,球队,非常,有名。",
        illustrationRes = 0,
        audioToSpeak = "这支球队非常有名。"
    ),

    Exercise(
        id = "u87_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua anggota tim sedang berlatih dengan serius.",
        targetHanzi = "所有 队员 都 在 认真 练习。",
        targetPinyin = "Suǒyǒu duìyuán dōu zài rènzhēn liànxí.",
        wordChips = listOf("认真:rènzhēn", "都:dōu", "所有:Suǒyǒu", "队员:duìyuán", "在:zài", "练习。:liànxí."),
        correctAnswer = "所有,队员,都,在,认真,练习。",
        audioToSpeak = "所有队员都在认真练习。"
    )
)
