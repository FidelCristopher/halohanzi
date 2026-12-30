package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab133Stage3Part1Exercises = listOf(
    Exercise(
        id = "u133_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他救了一只小猫。",
        targetPinyin = "Tā jiù leyìzhī xiǎomāo.",
        targetTranslation = "Dia menyelamatkan seekor anak kucing.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("小猫。:xiǎomāo.", "救:jiù", "了一只:leyìzhī", "他:Tā"),
        correctAnswer = "他,救,了一只,小猫。",
        audioToSpeak = "他救了一只小猫。"
    ),
    Exercise(
        id = "u133_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她急忙跑出了门。",
        targetPinyin = "Tā jímáng pǎo chūlemén.",
        targetTranslation = "Dia tergesa-gesa berlari keluar pintu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("她:Tā", "跑:pǎo", "出了门。:chūlemén.", "急忙:jímáng"),
        correctAnswer = "她,急忙,跑,出了门。",
        audioToSpeak = "她急忙跑出了门。"
    ),
    Exercise(
        id = "u133_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他救了一只小猫。",
        targetPinyin = "Tā jiù leyìzhī xiǎomāo.",
        targetTranslation = "Dia menyelamatkan seekor anak kucing.",
        sentenceWithBlank = "____ 救 了一只 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "小猫。:xiǎomāo.", "救:jiù", "了一只:leyìzhī"),
        correctAnswer = "他,小猫。",
        audioToSpeak = "他救了一只小猫。"
    ),
    Exercise(
        id = "u133_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她急忙跑出了门。",
        targetPinyin = "Tā jímáng pǎo chūlemén.",
        targetTranslation = "Dia tergesa-gesa berlari keluar pintu.",
        sentenceWithBlank = "____ 急忙 跑 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "出了门。:chūlemén.", "跑:pǎo", "急忙:jímáng"),
        correctAnswer = "她,出了门。",
        audioToSpeak = "她急忙跑出了门。"
    ),
    Exercise(
        id = "u133_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救",
        targetPinyin = "jiù",
        targetTranslation = "menyelamatkan, menolong",
        correctAnswer = "menyelamatkan, menolong",
        audioToSpeak = "救",
        pictureOptions = listOf(
            PictureOption("u133_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u133_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u133_s3_p1_opt1_1", "menyelamatkan, menolong", "", R.drawable.art_person_dokter, true),
            PictureOption("u133_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u133_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急忙",
        targetPinyin = "jímáng",
        targetTranslation = "tergesa-gesa",
        correctAnswer = "tergesa-gesa",
        audioToSpeak = "急忙",
        pictureOptions = listOf(
            PictureOption("u133_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u133_s3_p1_opt2_1", "tergesa-gesa", "", R.drawable.art_trans_go, true),
            PictureOption("u133_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u133_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u133_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急需",
        targetPinyin = "jíxū",
        targetTranslation = "sangat membutuhkan",
        correctAnswer = "sangat membutuhkan",
        audioToSpeak = "急需",
        pictureOptions = listOf(
            PictureOption("u133_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u133_s3_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u133_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u133_s3_p1_q3_pc1_opt4", "sangat membutuhkan", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u133_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s3_p1_m3_1", "救", "jiù", "menyelamatkan, menolong"),
            MatchPairItem("u133_s3_p1_m3_2", "急忙", "jímáng", "tergesa-gesa"),
            MatchPairItem("u133_s3_p1_m3_3", "急需", "jíxū", "sangat membutuhkan")
        )
    ),

    Exercise(
        id = "u133_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelamatkan, menolong",
        sentenceWithBlank = "救 (________)",
        targetHanzi = "救",
        targetPinyin = "jiù",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "救"
    ),

    Exercise(
        id = "u133_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tergesa-gesa",
        sentenceWithBlank = "急忙 (________)",
        targetHanzi = "急忙",
        targetPinyin = "jímáng",
        correctAnswer = "jimang",
        keyboardKeys = listOf("j", "i", "m", "a", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "急忙"
    ),

    Exercise(
        id = "u133_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 救 了一只 小猫。",
        targetPinyin = "Tā jiù leyìzhī xiǎomāo.",
        targetTranslation = "Dia menyelamatkan seekor anak kucing.",
        correctAnswer = "Dia menyelamatkan seekor anak kucing.",
        audioToSpeak = "他救了一只小猫。",
        options = listOf(
            "Dia menyelamatkan seekor anak kucing.",
            "Mendengar suara ambulans, kendaraan segera memberi jalan.",
            "Dia tergesa-gesa berlari keluar pintu.",
            "Daerah bencana sekarang sangat membutuhkan air minum bersih."
        )
    ),

    Exercise(
        id = "u133_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 急忙 跑 出了门。",
        targetPinyin = "Tā jímáng pǎo chūlemén.",
        targetTranslation = "Dia tergesa-gesa berlari keluar pintu.",
        correctAnswer = "Dia tergesa-gesa berlari keluar pintu.",
        illustrationRes = 0,
        audioToSpeak = "她急忙跑出了门。",
        options = listOf(
            "Dia tergesa-gesa berlari keluar pintu.",
            "Lukanya sudah sembuh.",
            "Jangan menyakiti hewan kecil.",
            "Polusi udara akan membahayakan kesehatan masyarakat."
        )
    ),

    Exercise(
        id = "u133_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyelamatkan seekor anak kucing.",
        targetHanzi = "他 救 了一只 小猫。",
        targetPinyin = "Tā jiù leyìzhī xiǎomāo.",
        wordChips = listOf("小猫。:xiǎomāo.", "救:jiù", "了一只:leyìzhī", "他:Tā"),
        correctAnswer = "他,救,了一只,小猫。",
        illustrationRes = 0,
        audioToSpeak = "他救了一只小猫。"
    ),

    Exercise(
        id = "u133_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tergesa-gesa berlari keluar pintu.",
        targetHanzi = "她 急忙 跑 出了门。",
        targetPinyin = "Tā jímáng pǎo chūlemén.",
        wordChips = listOf("她:Tā", "跑:pǎo", "出了门。:chūlemén.", "急忙:jímáng"),
        correctAnswer = "她,急忙,跑,出了门。",
        audioToSpeak = "她急忙跑出了门。"
    )
)

val bab133Stage3Part2Exercises = listOf(
    Exercise(
        id = "u133_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急忙",
        targetPinyin = "jímáng",
        targetTranslation = "tergesa-gesa",
        correctAnswer = "tergesa-gesa",
        audioToSpeak = "急忙",
        pictureOptions = listOf(
            PictureOption("u133_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u133_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u133_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u133_s3_p2_opt1_1", "tergesa-gesa", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u133_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急需",
        targetPinyin = "jíxū",
        targetTranslation = "sangat membutuhkan",
        correctAnswer = "sangat membutuhkan",
        audioToSpeak = "急需",
        pictureOptions = listOf(
            PictureOption("u133_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u133_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u133_s3_p2_opt2_1", "sangat membutuhkan", "", R.drawable.art_log_question, true),
            PictureOption("u133_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u133_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救",
        targetPinyin = "jiù",
        targetTranslation = "menyelamatkan, menolong",
        correctAnswer = "menyelamatkan, menolong",
        audioToSpeak = "救",
        pictureOptions = listOf(
            PictureOption("u133_s3_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u133_s3_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u133_s3_p2_q3_pc1_opt3", "menyelamatkan, menolong", "", R.drawable.art_person_dokter, true),
            PictureOption("u133_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u133_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s3_p2_m3_1", "救", "jiù", "menyelamatkan, menolong"),
            MatchPairItem("u133_s3_p2_m3_2", "急忙", "jímáng", "tergesa-gesa"),
            MatchPairItem("u133_s3_p2_m3_3", "急需", "jíxū", "sangat membutuhkan")
        )
    ),

    Exercise(
        id = "u133_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tergesa-gesa",
        sentenceWithBlank = "急忙 (________)",
        targetHanzi = "急忙",
        targetPinyin = "jímáng",
        correctAnswer = "jimang",
        keyboardKeys = listOf("j", "i", "m", "a", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "急忙"
    ),

    Exercise(
        id = "u133_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat membutuhkan",
        sentenceWithBlank = "急需 (________)",
        targetHanzi = "急需",
        targetPinyin = "jíxū",
        correctAnswer = "jixu",
        keyboardKeys = listOf("j", "i", "x", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "急需"
    ),

    Exercise(
        id = "u133_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "灾区 现在 急需 干净 的 饮用水。",
        targetPinyin = "Zāiqū xiànzài jíxū gānjìng de yǐnyòngshuǐ.",
        targetTranslation = "Daerah bencana sekarang sangat membutuhkan air minum bersih.",
        correctAnswer = "Daerah bencana sekarang sangat membutuhkan air minum bersih.",
        audioToSpeak = "灾区现在急需干净的饮用水。",
        options = listOf(
            "Daerah bencana sekarang sangat membutuhkan air minum bersih.",
            "Dia menyelamatkan seekor anak kucing.",
            "Dia tergesa-gesa berlari keluar pintu.",
            "Mendengar teriakan minta tolong, semua bergegas membantu."
        )
    ),

    Exercise(
        id = "u133_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听到 呼救声， 大家 急忙跑 过去 帮忙。",
        targetPinyin = "Tīngdào hūjiùshēng, dàjiā jímángpǎo guòqù bāngmáng.",
        targetTranslation = "Mendengar teriakan minta tolong, semua bergegas membantu.",
        correctAnswer = "Mendengar teriakan minta tolong, semua bergegas membantu.",
        illustrationRes = 0,
        audioToSpeak = "听到呼救声，大家急忙跑过去帮忙。",
        options = listOf(
            "Mendengar teriakan minta tolong, semua bergegas membantu.",
            "Jangan menyakiti hewan kecil.",
            "Polusi udara akan membahayakan kesehatan masyarakat.",
            "Kalimat itu tanpa sengaja melukai harga dirinya."
        )
    ),

    Exercise(
        id = "u133_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daerah bencana sekarang sangat membutuhkan air minum bersih.",
        targetHanzi = "灾区 现在 急需 干净 的 饮用水。",
        targetPinyin = "Zāiqū xiànzài jíxū gānjìng de yǐnyòngshuǐ.",
        wordChips = listOf("急需:jíxū", "现在:xiànzài", "饮用水。:yǐnyòngshuǐ.", "的:de", "干净:gānjìng", "灾区:Zāiqū"),
        correctAnswer = "灾区,现在,急需,干净,的,饮用水。",
        illustrationRes = 0,
        audioToSpeak = "灾区现在急需干净的饮用水。"
    ),

    Exercise(
        id = "u133_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar teriakan minta tolong, semua bergegas membantu.",
        targetHanzi = "听到 呼救声， 大家 急忙跑 过去 帮忙。",
        targetPinyin = "Tīngdào hūjiùshēng, dàjiā jímángpǎo guòqù bāngmáng.",
        wordChips = listOf("帮忙。:bāngmáng.", "呼救声，:hūjiùshēng,", "急忙跑:jímángpǎo", "过去:guòqù", "大家:dàjiā", "听到:Tīngdào"),
        correctAnswer = "听到,呼救声，,大家,急忙跑,过去,帮忙。",
        audioToSpeak = "听到呼救声，大家急忙跑过去帮忙。"
    )
)
