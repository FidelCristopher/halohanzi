package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage3Part1Exercises = listOf(
    Exercise(
        id = "u156_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他最近失业了。",
        targetPinyin = "Tā zuìjìn shīyè le.",
        targetTranslation = "Dia baru-baru ini kehilangan pekerjaan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "了。:le.", "最近:zuìjìn", "失业:shīyè"),
        correctAnswer = "他,最近,失业,了。",
        audioToSpeak = "他最近失业了。"
    ),
    Exercise(
        id = "u156_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间已经足够了。",
        targetPinyin = "Shíjiān yǐjīng zúgòu le.",
        targetTranslation = "Waktunya sudah cukup.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("已经:yǐjīng", "时间:Shíjiān", "了。:le.", "足够:zúgòu"),
        correctAnswer = "时间,已经,足够,了。",
        audioToSpeak = "时间已经足够了。"
    ),
    Exercise(
        id = "u156_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他最近失业了。",
        targetPinyin = "Tā zuìjìn shīyè le.",
        targetTranslation = "Dia baru-baru ini kehilangan pekerjaan.",
        sentenceWithBlank = "____ 最近 失业 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "最近:zuìjìn", "失业:shīyè"),
        correctAnswer = "他,了。",
        audioToSpeak = "他最近失业了。"
    ),
    Exercise(
        id = "u156_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间已经足够了。",
        targetPinyin = "Shíjiān yǐjīng zúgòu le.",
        targetTranslation = "Waktunya sudah cukup.",
        sentenceWithBlank = "____ 已经 足够 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "了。:le.", "已经:yǐjīng", "足够:zúgòu"),
        correctAnswer = "时间,了。",
        audioToSpeak = "时间已经足够了。"
    ),
    Exercise(
        id = "u156_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失业",
        targetPinyin = "shīyè",
        targetTranslation = "Menganggur / hilang kerja",
        correctAnswer = "Menganggur / hilang kerja",
        audioToSpeak = "失业",
        pictureOptions = listOf(
            PictureOption("u156_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s3_p1_opt1_1", "Menganggur / hilang kerja", "", R.drawable.art_work_office, true),
            PictureOption("u156_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u156_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u156_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面临",
        targetPinyin = "miànlín",
        targetTranslation = "Menghadapi",
        correctAnswer = "Menghadapi",
        audioToSpeak = "面临",
        pictureOptions = listOf(
            PictureOption("u156_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u156_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u156_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u156_s3_p1_opt2_1", "Menghadapi", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u156_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "足够",
        targetPinyin = "zúgòu",
        targetTranslation = "Cukup / memadai",
        correctAnswer = "Cukup / memadai",
        audioToSpeak = "足够",
        pictureOptions = listOf(
            PictureOption("u156_s3_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s3_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u156_s3_p1_q3_pc1_opt3", "Cukup / memadai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u156_s3_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u156_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s3_p1_m3_1", "失业", "shīyè", "Menganggur / hilang kerja"),
            MatchPairItem("u156_s3_p1_m3_2", "面临", "miànlín", "Menghadapi"),
            MatchPairItem("u156_s3_p1_m3_3", "足够", "zúgòu", "Cukup / memadai")
        )
    ),

    Exercise(
        id = "u156_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menganggur / hilang kerja",
        sentenceWithBlank = "失业 (________)",
        targetHanzi = "失业",
        targetPinyin = "shīyè",
        correctAnswer = "shiye",
        keyboardKeys = listOf("s", "h", "i", "y", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "失业"
    ),

    Exercise(
        id = "u156_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghadapi",
        sentenceWithBlank = "面临 (________)",
        targetHanzi = "面临",
        targetPinyin = "miànlín",
        correctAnswer = "mianlin",
        keyboardKeys = listOf("m", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "面临"
    ),

    Exercise(
        id = "u156_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 最近 失业 了。",
        targetPinyin = "Tā zuìjìn shīyè le.",
        targetTranslation = "Dia baru-baru ini kehilangan pekerjaan.",
        correctAnswer = "Dia baru-baru ini kehilangan pekerjaan.",
        audioToSpeak = "他最近失业了。",
        options = listOf(
            "Dia baru-baru ini kehilangan pekerjaan.",
            "Kakek sangat senang setelah pensiun.",
            "Waktunya sudah cukup.",
            "Kita menghadapi banyak masalah baru."
        )
    ),

    Exercise(
        id = "u156_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 已经 足够 了。",
        targetPinyin = "Shíjiān yǐjīng zúgòu le.",
        targetTranslation = "Waktunya sudah cukup.",
        correctAnswer = "Waktunya sudah cukup.",
        illustrationRes = 0,
        audioToSpeak = "时间已经足够了。",
        options = listOf(
            "Waktunya sudah cukup.",
            "Suhu udara sedang naik.",
            "Industri ini sangat bagus.",
            "Saya ingin meningkatkan kemampuan diri sendiri."
        )
    ),

    Exercise(
        id = "u156_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia baru-baru ini kehilangan pekerjaan.",
        targetHanzi = "他 最近 失业 了。",
        targetPinyin = "Tā zuìjìn shīyè le.",
        wordChips = listOf("他:Tā", "了。:le.", "最近:zuìjìn", "失业:shīyè"),
        correctAnswer = "他,最近,失业,了。",
        illustrationRes = 0,
        audioToSpeak = "他最近失业了。"
    ),

    Exercise(
        id = "u156_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktunya sudah cukup.",
        targetHanzi = "时间 已经 足够 了。",
        targetPinyin = "Shíjiān yǐjīng zúgòu le.",
        wordChips = listOf("已经:yǐjīng", "时间:Shíjiān", "了。:le.", "足够:zúgòu"),
        correctAnswer = "时间,已经,足够,了。",
        audioToSpeak = "时间已经足够了。"
    )
)

val bab156Stage3Part2Exercises = listOf(
    Exercise(
        id = "u156_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面临",
        targetPinyin = "miànlín",
        targetTranslation = "Menghadapi",
        correctAnswer = "Menghadapi",
        audioToSpeak = "面临",
        pictureOptions = listOf(
            PictureOption("u156_s3_p2_opt1_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u156_s3_p2_opt1_1", "Menghadapi", "", R.drawable.art_food_noodles, true),
            PictureOption("u156_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u156_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "足够",
        targetPinyin = "zúgòu",
        targetTranslation = "Cukup / memadai",
        correctAnswer = "Cukup / memadai",
        audioToSpeak = "足够",
        pictureOptions = listOf(
            PictureOption("u156_s3_p2_opt2_1", "Cukup / memadai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u156_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u156_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u156_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失业",
        targetPinyin = "shīyè",
        targetTranslation = "Menganggur / hilang kerja",
        correctAnswer = "Menganggur / hilang kerja",
        audioToSpeak = "失业",
        pictureOptions = listOf(
            PictureOption("u156_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s3_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u156_s3_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u156_s3_p2_q3_pc1_opt3", "Menganggur / hilang kerja", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u156_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s3_p2_m3_1", "失业", "shīyè", "Menganggur / hilang kerja"),
            MatchPairItem("u156_s3_p2_m3_2", "面临", "miànlín", "Menghadapi"),
            MatchPairItem("u156_s3_p2_m3_3", "足够", "zúgòu", "Cukup / memadai")
        )
    ),

    Exercise(
        id = "u156_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghadapi",
        sentenceWithBlank = "面临 (________)",
        targetHanzi = "面临",
        targetPinyin = "miànlín",
        correctAnswer = "mianlin",
        keyboardKeys = listOf("m", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "面临"
    ),

    Exercise(
        id = "u156_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cukup / memadai",
        sentenceWithBlank = "足够 (________)",
        targetHanzi = "足够",
        targetPinyin = "zúgòu",
        correctAnswer = "zugou",
        keyboardKeys = listOf("z", "u", "g", "o", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "足够"
    ),

    Exercise(
        id = "u156_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 面临 很 多 新 问题。",
        targetPinyin = "Wǒmen miànlín hěn duō xīn wèntí.",
        targetTranslation = "Kita menghadapi banyak masalah baru.",
        correctAnswer = "Kita menghadapi banyak masalah baru.",
        audioToSpeak = "我们面临很多新问题。",
        options = listOf(
            "Kita menghadapi banyak masalah baru.",
            "Dia baru-baru ini kehilangan pekerjaan.",
            "Waktunya sudah cukup.",
            "Apakah kamu punya cukup uang?"
        )
    ),

    Exercise(
        id = "u156_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 有 足够 的 钱 吗？",
        targetPinyin = "Nǐ yǒu zúgòu de qián ma?",
        targetTranslation = "Apakah kamu punya cukup uang?",
        correctAnswer = "Apakah kamu punya cukup uang?",
        illustrationRes = 0,
        audioToSpeak = "你有足够的钱吗？",
        options = listOf(
            "Apakah kamu punya cukup uang?",
            "Industri ini sangat bagus.",
            "Saya ingin meningkatkan kemampuan diri sendiri.",
            "Gaji di industri ini sedang meningkat."
        )
    ),

    Exercise(
        id = "u156_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita menghadapi banyak masalah baru.",
        targetHanzi = "我们 面临 很 多 新 问题。",
        targetPinyin = "Wǒmen miànlín hěn duō xīn wèntí.",
        wordChips = listOf("问题。:wèntí.", "很:hěn", "我们:Wǒmen", "新:xīn", "面临:miànlín", "多:duō"),
        correctAnswer = "我们,面临,很,多,新,问题。",
        illustrationRes = 0,
        audioToSpeak = "我们面临很多新问题。"
    ),

    Exercise(
        id = "u156_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu punya cukup uang?",
        targetHanzi = "你 有 足够 的 钱 吗？",
        targetPinyin = "Nǐ yǒu zúgòu de qián ma?",
        wordChips = listOf("有:yǒu", "你:Nǐ", "的:de", "足够:zúgòu", "钱:qián", "吗？:ma?"),
        correctAnswer = "你,有,足够,的,钱,吗？",
        audioToSpeak = "你有足够的钱吗？"
    )
)
