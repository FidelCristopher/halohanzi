package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab188Stage5Part1Exercises = listOf(
    Exercise(
        id = "u188_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不能因为挫折就丧失信心",
        targetPinyin = "Bùnéng yīnwèi cuòzhé jiù sàngshī xìnxīn",
        targetTranslation = "Jangan kehilangan percaya diri hanya karena rintangan.",
        dialogueSpeakerText = "环保成了大家关注的焦点",
        dialogueSpeakerPinyin = "Huánbǎo chéng le dàjiā guānzhù de jiāodiǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("因为:yīnwèi", "就:jiù", "挫折:cuòzhé", "丧失:sàngshī", "信心:xìnxīn", "不能:Bùnéng"),
        correctAnswer = "不能,因为,挫折,就,丧失,信心",
        audioToSpeak = "不能因为挫折就丧失信心"
    ),
    Exercise(
        id = "u188_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "环保成了大家关注的焦点",
        targetPinyin = "Huánbǎo chéng le dàjiā guānzhù de jiāodiǎn",
        targetTranslation = "Pelestarian lingkungan menjadi fokus perhatian semua orang.",
        dialogueSpeakerText = "不能因为挫折就丧失信心",
        dialogueSpeakerPinyin = "Bùnéng yīnwèi cuòzhé jiù sàngshī xìnxīn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("成:chéng", "了:le", "关注:guānzhù", "的:de", "环保:Huánbǎo", "大家:dàjiā", "焦点:jiāodiǎn"),
        correctAnswer = "环保,成,了,大家,关注,的,焦点",
        audioToSpeak = "环保成了大家关注的焦点"
    ),
    Exercise(
        id = "u188_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不能因为挫折就丧失信心",
        targetPinyin = "Bùnéng yīnwèi cuòzhé jiù sàngshī xìnxīn",
        targetTranslation = "Jangan kehilangan percaya diri hanya karena rintangan.",
        sentenceWithBlank = "____ 因为 挫折 就 丧失 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不能:Bùnéng", "信心:xìnxīn", "因为:yīnwèi", "就:jiù"),
        correctAnswer = "不能,信心",
        audioToSpeak = "不能因为挫折就丧失信心"
    ),
    Exercise(
        id = "u188_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "环保成了大家关注的焦点",
        targetPinyin = "Huánbǎo chéng le dàjiā guānzhù de jiāodiǎn",
        targetTranslation = "Pelestarian lingkungan menjadi fokus perhatian semua orang.",
        sentenceWithBlank = "____ 成 了 大家 关注 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("环保:Huánbǎo", "焦点:jiāodiǎn", "成:chéng", "了:le"),
        correctAnswer = "环保,焦点",
        audioToSpeak = "环保成了大家关注的焦点"
    ),
    Exercise(
        id = "u188_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丧失",
        targetPinyin = "sàngshī",
        targetTranslation = "kehilangan",
        correctAnswer = "kehilangan",
        audioToSpeak = "丧失",
        pictureOptions = listOf(
            PictureOption("u188_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u188_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u188_s5_p1_opt1_1", "kehilangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u188_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u188_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "焦点",
        targetPinyin = "jiāodiǎn",
        targetTranslation = "fokus / pusat perhatian",
        correctAnswer = "fokus / pusat perhatian",
        audioToSpeak = "焦点",
        pictureOptions = listOf(
            PictureOption("u188_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u188_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u188_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u188_s5_p1_opt2_1", "fokus / pusat perhatian", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u188_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减压",
        targetPinyin = "jiǎnyā",
        targetTranslation = "mengurangi stres",
        correctAnswer = "mengurangi stres",
        audioToSpeak = "减压",
        pictureOptions = listOf(
            PictureOption("u188_s5_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u188_s5_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u188_s5_p1_q3_pc1_opt4", "mengurangi stres", "", R.drawable.art_med_headache, true),
            PictureOption("u188_s5_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u188_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s5_p1_m3_1", "丧失", "sàngshī", "kehilangan"),
            MatchPairItem("u188_s5_p1_m3_2", "焦点", "jiāodiǎn", "fokus / pusat perhatian"),
            MatchPairItem("u188_s5_p1_m3_3", "减压", "jiǎnyā", "mengurangi stres")
        )
    ),

    Exercise(
        id = "u188_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehilangan",
        sentenceWithBlank = "丧失 (________)",
        targetHanzi = "丧失",
        targetPinyin = "sàngshī",
        correctAnswer = "sangshi",
        keyboardKeys = listOf("s", "a", "n", "g", "h", "i", "e", "o", "u", "t", "l", "m"),
        audioToSpeak = "丧失"
    ),

    Exercise(
        id = "u188_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fokus / pusat perhatian",
        sentenceWithBlank = "焦点 (________)",
        targetHanzi = "焦点",
        targetPinyin = "jiāodiǎn",
        correctAnswer = "jiaodian",
        keyboardKeys = listOf("j", "i", "a", "o", "d", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "焦点"
    ),

    Exercise(
        id = "u188_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不能 因为 挫折 就 丧失 信心",
        targetPinyin = "Bùnéng yīnwèi cuòzhé jiù sàngshī xìnxīn",
        targetTranslation = "Jangan kehilangan percaya diri hanya karena rintangan.",
        correctAnswer = "Jangan kehilangan percaya diri hanya karena rintangan.",
        audioToSpeak = "不能因为挫折就丧失信心",
        options = listOf(
            "Jangan kehilangan percaya diri hanya karena rintangan.",
            "Jangan berkecil hati, lain kali pasti lebih baik.",
            "Masalah insomnia sudah lama mengganggunya.",
            "Guru dengan sabar menjawab keraguan saya."
        )
    ),

    Exercise(
        id = "u188_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "环保 成 了 大家 关注 的 焦点",
        targetPinyin = "Huánbǎo chéng le dàjiā guānzhù de jiāodiǎn",
        targetTranslation = "Pelestarian lingkungan menjadi fokus perhatian semua orang.",
        correctAnswer = "Pelestarian lingkungan menjadi fokus perhatian semua orang.",
        illustrationRes = 0,
        audioToSpeak = "环保成了大家关注的焦点",
        options = listOf(
            "Pelestarian lingkungan menjadi fokus perhatian semua orang.",
            "Mendengarkan musik ringan adalah cara bagus mengurangi stres.",
            "Pidatonya menarik fokus seluruh ruangan.",
            "Kakek setiap pagi selalu mengukur tekanan darah."
        )
    ),

    Exercise(
        id = "u188_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan kehilangan percaya diri hanya karena rintangan.",
        targetHanzi = "不能 因为 挫折 就 丧失 信心",
        targetPinyin = "Bùnéng yīnwèi cuòzhé jiù sàngshī xìnxīn",
        wordChips = listOf("因为:yīnwèi", "就:jiù", "挫折:cuòzhé", "丧失:sàngshī", "信心:xìnxīn", "不能:Bùnéng"),
        correctAnswer = "不能,因为,挫折,就,丧失,信心",
        illustrationRes = 0,
        audioToSpeak = "不能因为挫折就丧失信心"
    ),

    Exercise(
        id = "u188_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelestarian lingkungan menjadi fokus perhatian semua orang.",
        targetHanzi = "环保 成 了 大家 关注 的 焦点",
        targetPinyin = "Huánbǎo chéng le dàjiā guānzhù de jiāodiǎn",
        wordChips = listOf("成:chéng", "了:le", "关注:guānzhù", "的:de", "环保:Huánbǎo", "大家:dàjiā", "焦点:jiāodiǎn"),
        correctAnswer = "环保,成,了,大家,关注,的,焦点",
        audioToSpeak = "环保成了大家关注的焦点"
    )
)

val bab188Stage5Part2Exercises = listOf(
    Exercise(
        id = "u188_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "焦点",
        targetPinyin = "jiāodiǎn",
        targetTranslation = "fokus / pusat perhatian",
        correctAnswer = "fokus / pusat perhatian",
        audioToSpeak = "焦点",
        pictureOptions = listOf(
            PictureOption("u188_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u188_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u188_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u188_s5_p2_opt1_1", "fokus / pusat perhatian", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u188_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减压",
        targetPinyin = "jiǎnyā",
        targetTranslation = "mengurangi stres",
        correctAnswer = "mengurangi stres",
        audioToSpeak = "减压",
        pictureOptions = listOf(
            PictureOption("u188_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u188_s5_p2_opt2_1", "mengurangi stres", "", R.drawable.art_med_headache, true),
            PictureOption("u188_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u188_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u188_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丧失",
        targetPinyin = "sàngshī",
        targetTranslation = "kehilangan",
        correctAnswer = "kehilangan",
        audioToSpeak = "丧失",
        pictureOptions = listOf(
            PictureOption("u188_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u188_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u188_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u188_s5_p2_q3_pc1_opt1", "kehilangan", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u188_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s5_p2_m3_1", "丧失", "sàngshī", "kehilangan"),
            MatchPairItem("u188_s5_p2_m3_2", "焦点", "jiāodiǎn", "fokus / pusat perhatian"),
            MatchPairItem("u188_s5_p2_m3_3", "减压", "jiǎnyā", "mengurangi stres")
        )
    ),

    Exercise(
        id = "u188_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fokus / pusat perhatian",
        sentenceWithBlank = "焦点 (________)",
        targetHanzi = "焦点",
        targetPinyin = "jiāodiǎn",
        correctAnswer = "jiaodian",
        keyboardKeys = listOf("j", "i", "a", "o", "d", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "焦点"
    ),

    Exercise(
        id = "u188_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurangi stres",
        sentenceWithBlank = "减压 (________)",
        targetHanzi = "减压",
        targetPinyin = "jiǎnyā",
        correctAnswer = "jianya",
        keyboardKeys = listOf("j", "i", "a", "n", "y", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "减压"
    ),

    Exercise(
        id = "u188_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听 轻音乐 是 很 好 的 减压 方式",
        targetPinyin = "Tīng qīngyīnyuè shì hěn hǎo de jiǎnyā fāngshì",
        targetTranslation = "Mendengarkan musik ringan adalah cara bagus mengurangi stres.",
        correctAnswer = "Mendengarkan musik ringan adalah cara bagus mengurangi stres.",
        audioToSpeak = "听轻音乐是很好的减压方式",
        options = listOf(
            "Mendengarkan musik ringan adalah cara bagus mengurangi stres.",
            "Masalah insomnia sudah lama mengganggunya.",
            "Guru dengan sabar menjawab keraguan saya.",
            "Pekerjaan berulang ini agak membosankan."
        )
    ),

    Exercise(
        id = "u188_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 演讲 吸引 了 全场 的 焦点",
        targetPinyin = "Tā de yǎnjiǎng xīyǐn le quánchǎng de jiāodiǎn",
        targetTranslation = "Pidatonya menarik fokus seluruh ruangan.",
        correctAnswer = "Pidatonya menarik fokus seluruh ruangan.",
        illustrationRes = 0,
        audioToSpeak = "他的演讲吸引了全场的焦点",
        options = listOf(
            "Pidatonya menarik fokus seluruh ruangan.",
            "Mendengarkan musik ringan adalah cara bagus mengurangi stres.",
            "Kakek setiap pagi selalu mengukur tekanan darah.",
            "Tolong kompres file ini dulu sebelum dikirim."
        )
    ),

    Exercise(
        id = "u188_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengarkan musik ringan adalah cara bagus mengurangi stres.",
        targetHanzi = "听 轻音乐 是 很 好 的 减压 方式",
        targetPinyin = "Tīng qīngyīnyuè shì hěn hǎo de jiǎnyā fāngshì",
        wordChips = listOf("听:Tīng", "方式:fāngshì", "减压:jiǎnyā", "好:hǎo", "是:shì", "轻音乐:qīngyīnyuè", "的:de", "很:hěn"),
        correctAnswer = "听,轻音乐,是,很,好,的,减压,方式",
        illustrationRes = 0,
        audioToSpeak = "听轻音乐是很好的减压方式"
    ),

    Exercise(
        id = "u188_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pidatonya menarik fokus seluruh ruangan.",
        targetHanzi = "他 的 演讲 吸引 了 全场 的 焦点",
        targetPinyin = "Tā de yǎnjiǎng xīyǐn le quánchǎng de jiāodiǎn",
        wordChips = listOf("焦点:jiāodiǎn", "的:de", "的:de", "演讲:yǎnjiǎng", "全场:quánchǎng", "吸引:xīyǐn", "了:le", "他:Tā"),
        correctAnswer = "他,的,演讲,吸引,了,全场,的,焦点",
        audioToSpeak = "他的演讲吸引了全场的焦点"
    )
)
