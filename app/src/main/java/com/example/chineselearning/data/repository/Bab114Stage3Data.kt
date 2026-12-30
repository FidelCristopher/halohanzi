package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab114Stage3Part1Exercises = listOf(
    Exercise(
        id = "u114_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我非常信任你。",
        targetPinyin = "Wǒ fēicháng xìnrèn nǐ.",
        targetTranslation = "Aku sangat mempercayaimu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "我:Wǒ", "你。:nǐ.", "信任:xìnrèn"),
        correctAnswer = "我,非常,信任,你。",
        audioToSpeak = "我非常信任你。"
    ),
    Exercise(
        id = "u114_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "做人要讲信用。",
        targetPinyin = "Zuòrén yào jiǎng xìnyòng.",
        targetTranslation = "Menjadi orang harus menjaga kepercayaan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "信用。:xìnyòng.", "讲:jiǎng", "做人:Zuòrén"),
        correctAnswer = "做人,要,讲,信用。",
        audioToSpeak = "做人要讲信用。"
    ),
    Exercise(
        id = "u114_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我非常信任你。",
        targetPinyin = "Wǒ fēicháng xìnrèn nǐ.",
        targetTranslation = "Aku sangat mempercayaimu.",
        sentenceWithBlank = "____ 非常 信任 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "非常:fēicháng", "信任:xìnrèn"),
        correctAnswer = "我,你。",
        audioToSpeak = "我非常信任你。"
    ),
    Exercise(
        id = "u114_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "做人要讲信用。",
        targetPinyin = "Zuòrén yào jiǎng xìnyòng.",
        targetTranslation = "Menjadi orang harus menjaga kepercayaan.",
        sentenceWithBlank = "____ 要 讲 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("做人:Zuòrén", "信用。:xìnyòng.", "要:yào", "讲:jiǎng"),
        correctAnswer = "做人,信用。",
        audioToSpeak = "做人要讲信用。"
    ),
    Exercise(
        id = "u114_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信任",
        targetPinyin = "xìnrèn",
        targetTranslation = "Mempercayai",
        correctAnswer = "Mempercayai",
        audioToSpeak = "信任",
        pictureOptions = listOf(
            PictureOption("u114_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u114_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u114_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u114_s3_p1_opt1_1", "Mempercayai", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u114_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信用",
        targetPinyin = "xìnyòng",
        targetTranslation = "Kredibilitas / kredit",
        correctAnswer = "Kredibilitas / kredit",
        audioToSpeak = "信用",
        pictureOptions = listOf(
            PictureOption("u114_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u114_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u114_s3_p1_opt2_1", "Kredibilitas / kredit", "", R.drawable.art_rel_care, true),
            PictureOption("u114_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u114_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s3_p1_m3_1", "信任", "xìnrèn", "Mempercayai"),
            MatchPairItem("u114_s3_p1_m3_2", "信用", "xìnyòng", "Kredibilitas / kredit")
        )
    ),

    Exercise(
        id = "u114_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempercayai",
        sentenceWithBlank = "信任 (________)",
        targetHanzi = "信任",
        targetPinyin = "xìnrèn",
        correctAnswer = "xinren",
        keyboardKeys = listOf("x", "i", "n", "r", "e", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "信任"
    ),

    Exercise(
        id = "u114_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kredibilitas / kredit",
        sentenceWithBlank = "信用 (________)",
        targetHanzi = "信用",
        targetPinyin = "xìnyòng",
        correctAnswer = "xinyong",
        keyboardKeys = listOf("x", "i", "n", "y", "o", "g", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "信用"
    ),

    Exercise(
        id = "u114_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 非常 信任 你。",
        targetPinyin = "Wǒ fēicháng xìnrèn nǐ.",
        targetTranslation = "Aku sangat mempercayaimu.",
        correctAnswer = "Aku sangat mempercayaimu.",
        audioToSpeak = "我非常信任你。",
        options = listOf(
            "Aku sangat mempercayaimu.",
            "Semua orang harus menghargai kesempatan baik ini.",
            "Menjadi orang harus menjaga kepercayaan.",
            "Terima kasih atas kepercayaan semuanya kepadaku."
        )
    ),

    Exercise(
        id = "u114_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做人 要 讲 信用。",
        targetPinyin = "Zuòrén yào jiǎng xìnyòng.",
        targetTranslation = "Menjadi orang harus menjaga kepercayaan.",
        correctAnswer = "Menjadi orang harus menjaga kepercayaan.",
        illustrationRes = 0,
        audioToSpeak = "做人要讲信用。",
        options = listOf(
            "Menjadi orang harus menjaga kepercayaan.",
            "Silakan masuk dengan menunjukkan tiket.",
            "Kami saling bergantung satu sama lain.",
            "Dia masuk universitas dengan mengandalkan kerja keras."
        )
    ),

    Exercise(
        id = "u114_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku sangat mempercayaimu.",
        targetHanzi = "我 非常 信任 你。",
        targetPinyin = "Wǒ fēicháng xìnrèn nǐ.",
        wordChips = listOf("非常:fēicháng", "我:Wǒ", "你。:nǐ.", "信任:xìnrèn"),
        correctAnswer = "我,非常,信任,你。",
        illustrationRes = 0,
        audioToSpeak = "我非常信任你。"
    ),

    Exercise(
        id = "u114_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjadi orang harus menjaga kepercayaan.",
        targetHanzi = "做人 要 讲 信用。",
        targetPinyin = "Zuòrén yào jiǎng xìnyòng.",
        wordChips = listOf("要:yào", "信用。:xìnyòng.", "讲:jiǎng", "做人:Zuòrén"),
        correctAnswer = "做人,要,讲,信用。",
        audioToSpeak = "做人要讲信用。"
    )
)

val bab114Stage3Part2Exercises = listOf(
    Exercise(
        id = "u114_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信用",
        targetPinyin = "xìnyòng",
        targetTranslation = "Kredibilitas / kredit",
        correctAnswer = "Kredibilitas / kredit",
        audioToSpeak = "信用",
        pictureOptions = listOf(
            PictureOption("u114_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u114_s3_p2_opt1_1", "Kredibilitas / kredit", "", R.drawable.art_rel_care, true),
            PictureOption("u114_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u114_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u114_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信任",
        targetPinyin = "xìnrèn",
        targetTranslation = "Mempercayai",
        correctAnswer = "Mempercayai",
        audioToSpeak = "信任",
        pictureOptions = listOf(
            PictureOption("u114_s3_p2_q2_pc1_opt4", "Mempercayai", "", R.drawable.art_rel_care, true),
            PictureOption("u114_s3_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u114_s3_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u114_s3_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u114_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s3_p2_m2_1", "信任", "xìnrèn", "Mempercayai"),
            MatchPairItem("u114_s3_p2_m2_2", "信用", "xìnyòng", "Kredibilitas / kredit")
        )
    ),

    Exercise(
        id = "u114_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kredibilitas / kredit",
        sentenceWithBlank = "信用 (________)",
        targetHanzi = "信用",
        targetPinyin = "xìnyòng",
        correctAnswer = "xinyong",
        keyboardKeys = listOf("x", "i", "n", "y", "o", "g", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "信用"
    ),

    Exercise(
        id = "u114_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 大家 对 我的 信任。",
        targetPinyin = "Xièxie dàjiā duì wǒde xìnrèn.",
        targetTranslation = "Terima kasih atas kepercayaan semuanya kepadaku.",
        correctAnswer = "Terima kasih atas kepercayaan semuanya kepadaku.",
        audioToSpeak = "谢谢大家对我的信任。",
        options = listOf(
            "Terima kasih atas kepercayaan semuanya kepadaku.",
            "Aku sangat mempercayaimu.",
            "Menjadi orang harus menjaga kepercayaan.",
            "Kredibilitas toko ini selalu sangat baik."
        )
    ),

    Exercise(
        id = "u114_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 商店 的 信用 一直 很好。",
        targetPinyin = "Zhèjiā shāngdiàn de xìnyòng yīzhí hěnhǎo.",
        targetTranslation = "Kredibilitas toko ini selalu sangat baik.",
        correctAnswer = "Kredibilitas toko ini selalu sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "这家商店的信用一直很好。",
        options = listOf(
            "Kredibilitas toko ini selalu sangat baik.",
            "Kami saling bergantung satu sama lain.",
            "Dia masuk universitas dengan mengandalkan kerja keras.",
            "Orang tua adalah sandaran kita selamanya."
        )
    ),

    Exercise(
        id = "u114_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih atas kepercayaan semuanya kepadaku.",
        targetHanzi = "谢谢 大家 对 我的 信任。",
        targetPinyin = "Xièxie dàjiā duì wǒde xìnrèn.",
        wordChips = listOf("大家:dàjiā", "我的:wǒde", "谢谢:Xièxie", "对:duì", "信任。:xìnrèn."),
        correctAnswer = "谢谢,大家,对,我的,信任。",
        illustrationRes = 0,
        audioToSpeak = "谢谢大家对我的信任。"
    ),

    Exercise(
        id = "u114_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kredibilitas toko ini selalu sangat baik.",
        targetHanzi = "这家 商店 的 信用 一直 很好。",
        targetPinyin = "Zhèjiā shāngdiàn de xìnyòng yīzhí hěnhǎo.",
        wordChips = listOf("商店:shāngdiàn", "很好。:hěnhǎo.", "信用:xìnyòng", "这家:Zhèjiā", "一直:yīzhí", "的:de"),
        correctAnswer = "这家,商店,的,信用,一直,很好。",
        audioToSpeak = "这家商店的信用一直很好。"
    )
)
