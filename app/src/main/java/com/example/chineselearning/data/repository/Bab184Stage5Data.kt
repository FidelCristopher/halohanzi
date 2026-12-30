package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage5Part1Exercises = listOf(
    Exercise(
        id = "u184_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他缺乏工作经验。",
        targetPinyin = "Tā quēfá gōngzuò jīngyàn.",
        targetTranslation = "Ia kekurangan pengalaman kerja.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工作:gōngzuò", "他:Tā", "缺乏:quēfá", "经验。:jīngyàn."),
        correctAnswer = "他,缺乏,工作,经验。",
        audioToSpeak = "他缺乏工作经验。"
    ),
    Exercise(
        id = "u184_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我欠他十块钱。",
        targetPinyin = "Wǒ qiàn tā shí kuàiqián.",
        targetTranslation = "Saya berutang sepuluh yuan padanya.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("十:shí", "他:tā", "块钱。:kuàiqián.", "欠:qiàn", "我:Wǒ"),
        correctAnswer = "我,欠,他,十,块钱。",
        audioToSpeak = "我欠他十块钱。"
    ),
    Exercise(
        id = "u184_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他缺乏工作经验。",
        targetPinyin = "Tā quēfá gōngzuò jīngyàn.",
        targetTranslation = "Ia kekurangan pengalaman kerja.",
        sentenceWithBlank = "____ 缺乏 工作 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "经验。:jīngyàn.", "工作:gōngzuò", "缺乏:quēfá"),
        correctAnswer = "他,经验。",
        audioToSpeak = "他缺乏工作经验。"
    ),
    Exercise(
        id = "u184_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我欠他十块钱。",
        targetPinyin = "Wǒ qiàn tā shí kuàiqián.",
        targetTranslation = "Saya berutang sepuluh yuan padanya.",
        sentenceWithBlank = "____ 欠 他 十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "块钱。:kuàiqián.", "十:shí", "他:tā"),
        correctAnswer = "我,块钱。",
        audioToSpeak = "我欠他十块钱。"
    ),
    Exercise(
        id = "u184_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短处",
        targetPinyin = "duǎnchù",
        targetTranslation = "kekurangan, kelemahan",
        correctAnswer = "kekurangan, kelemahan",
        audioToSpeak = "短处",
        pictureOptions = listOf(
            PictureOption("u184_s5_p1_opt1_1", "kekurangan, kelemahan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u184_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u184_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺乏",
        targetPinyin = "quēfá",
        targetTranslation = "kekurangan, tidak memiliki",
        correctAnswer = "kekurangan, tidak memiliki",
        audioToSpeak = "缺乏",
        pictureOptions = listOf(
            PictureOption("u184_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u184_s5_p1_opt2_1", "kekurangan, tidak memiliki", "", R.drawable.art_food_noodles, true),
            PictureOption("u184_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u184_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u184_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欠",
        targetPinyin = "qiàn",
        targetTranslation = "berutang; kurang",
        correctAnswer = "berutang; kurang",
        audioToSpeak = "欠",
        pictureOptions = listOf(
            PictureOption("u184_s5_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u184_s5_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s5_p1_q3_pc1_opt1", "berutang; kurang", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u184_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u184_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s5_p1_m3_1", "短处", "duǎnchù", "kekurangan, kelemahan"),
            MatchPairItem("u184_s5_p1_m3_2", "缺乏", "quēfá", "kekurangan, tidak memiliki"),
            MatchPairItem("u184_s5_p1_m3_3", "欠", "qiàn", "berutang; kurang")
        )
    ),

    Exercise(
        id = "u184_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan, kelemahan",
        sentenceWithBlank = "短处 (________)",
        targetHanzi = "短处",
        targetPinyin = "duǎnchù",
        correctAnswer = "duanchu",
        keyboardKeys = listOf("d", "u", "a", "n", "c", "h", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "短处"
    ),

    Exercise(
        id = "u184_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan, tidak memiliki",
        sentenceWithBlank = "缺乏 (________)",
        targetHanzi = "缺乏",
        targetPinyin = "quēfá",
        correctAnswer = "quefa",
        keyboardKeys = listOf("q", "u", "e", "f", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "缺乏"
    ),

    Exercise(
        id = "u184_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 缺乏 工作 经验。",
        targetPinyin = "Tā quēfá gōngzuò jīngyàn.",
        targetTranslation = "Ia kekurangan pengalaman kerja.",
        correctAnswer = "Ia kekurangan pengalaman kerja.",
        audioToSpeak = "他缺乏工作经验。",
        options = listOf(
            "Ia kekurangan pengalaman kerja.",
            "Banyak orang menyukai foto ini.",
            "Pertunjukan hari ini sangat sempurna.",
            "Lingkungan di sini sangat indah."
        )
    ),

    Exercise(
        id = "u184_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 欠 他 十 块钱。",
        targetPinyin = "Wǒ qiàn tā shí kuàiqián.",
        targetTranslation = "Saya berutang sepuluh yuan padanya.",
        correctAnswer = "Saya berutang sepuluh yuan padanya.",
        illustrationRes = 0,
        audioToSpeak = "我欠他十块钱。",
        options = listOf(
            "Saya berutang sepuluh yuan padanya.",
            "Setiap orang memiliki kekurangannya sendiri.",
            "Belakangan ini kami kurang istirahat yang cukup.",
            "Kelas kami sebagian besar perempuan."
        )
    ),

    Exercise(
        id = "u184_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia kekurangan pengalaman kerja.",
        targetHanzi = "他 缺乏 工作 经验。",
        targetPinyin = "Tā quēfá gōngzuò jīngyàn.",
        wordChips = listOf("工作:gōngzuò", "他:Tā", "缺乏:quēfá", "经验。:jīngyàn."),
        correctAnswer = "他,缺乏,工作,经验。",
        illustrationRes = 0,
        audioToSpeak = "他缺乏工作经验。"
    ),

    Exercise(
        id = "u184_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berutang sepuluh yuan padanya.",
        targetHanzi = "我 欠 他 十 块钱。",
        targetPinyin = "Wǒ qiàn tā shí kuàiqián.",
        wordChips = listOf("十:shí", "他:tā", "块钱。:kuàiqián.", "欠:qiàn", "我:Wǒ"),
        correctAnswer = "我,欠,他,十,块钱。",
        audioToSpeak = "我欠他十块钱。"
    )
)

val bab184Stage5Part2Exercises = listOf(
    Exercise(
        id = "u184_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺乏",
        targetPinyin = "quēfá",
        targetTranslation = "kekurangan, tidak memiliki",
        correctAnswer = "kekurangan, tidak memiliki",
        audioToSpeak = "缺乏",
        pictureOptions = listOf(
            PictureOption("u184_s5_p2_opt1_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u184_s5_p2_opt1_1", "kekurangan, tidak memiliki", "", R.drawable.art_food_noodles, true),
            PictureOption("u184_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u184_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欠",
        targetPinyin = "qiàn",
        targetTranslation = "berutang; kurang",
        correctAnswer = "berutang; kurang",
        audioToSpeak = "欠",
        pictureOptions = listOf(
            PictureOption("u184_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u184_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u184_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s5_p2_opt2_1", "berutang; kurang", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u184_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短处",
        targetPinyin = "duǎnchù",
        targetTranslation = "kekurangan, kelemahan",
        correctAnswer = "kekurangan, kelemahan",
        audioToSpeak = "短处",
        pictureOptions = listOf(
            PictureOption("u184_s5_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s5_p2_q3_pc1_opt2", "kekurangan, kelemahan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u184_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s5_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u184_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s5_p2_m3_1", "短处", "duǎnchù", "kekurangan, kelemahan"),
            MatchPairItem("u184_s5_p2_m3_2", "缺乏", "quēfá", "kekurangan, tidak memiliki"),
            MatchPairItem("u184_s5_p2_m3_3", "欠", "qiàn", "berutang; kurang")
        )
    ),

    Exercise(
        id = "u184_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan, tidak memiliki",
        sentenceWithBlank = "缺乏 (________)",
        targetHanzi = "缺乏",
        targetPinyin = "quēfá",
        correctAnswer = "quefa",
        keyboardKeys = listOf("q", "u", "e", "f", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "缺乏"
    ),

    Exercise(
        id = "u184_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berutang; kurang",
        sentenceWithBlank = "欠 (________)",
        targetHanzi = "欠",
        targetPinyin = "qiàn",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "欠"
    ),

    Exercise(
        id = "u184_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 人 都 有 自己 短处。",
        targetPinyin = "Měigè rén dōu yǒu zìjǐ duǎnchù.",
        targetTranslation = "Setiap orang memiliki kekurangannya sendiri.",
        correctAnswer = "Setiap orang memiliki kekurangannya sendiri.",
        audioToSpeak = "每个人都有自己短处。",
        options = listOf(
            "Setiap orang memiliki kekurangannya sendiri.",
            "Pertunjukan hari ini sangat sempurna.",
            "Lingkungan di sini sangat indah.",
            "Ketinggian gunung ini adalah seribu meter."
        )
    ),

    Exercise(
        id = "u184_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 最近 缺乏 足够 的 休息。",
        targetPinyin = "Wǒmen zuìjìn quēfá zúgòu de xiūxi.",
        targetTranslation = "Belakangan ini kami kurang istirahat yang cukup.",
        correctAnswer = "Belakangan ini kami kurang istirahat yang cukup.",
        illustrationRes = 0,
        audioToSpeak = "我们最近缺乏足够的休息。",
        options = listOf(
            "Belakangan ini kami kurang istirahat yang cukup.",
            "Setiap orang memiliki kekurangannya sendiri.",
            "Kelas kami sebagian besar perempuan.",
            "Di taman pengunjungnya sangat banyak."
        )
    ),

    Exercise(
        id = "u184_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang memiliki kekurangannya sendiri.",
        targetHanzi = "每个 人 都 有 自己 短处。",
        targetPinyin = "Měigè rén dōu yǒu zìjǐ duǎnchù.",
        wordChips = listOf("自己:zìjǐ", "短处。:duǎnchù.", "每个:Měigè", "人:rén", "都:dōu", "有:yǒu"),
        correctAnswer = "每个,人,都,有,自己,短处。",
        illustrationRes = 0,
        audioToSpeak = "每个人都有自己短处。"
    ),

    Exercise(
        id = "u184_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belakangan ini kami kurang istirahat yang cukup.",
        targetHanzi = "我们 最近 缺乏 足够 的 休息。",
        targetPinyin = "Wǒmen zuìjìn quēfá zúgòu de xiūxi.",
        wordChips = listOf("足够:zúgòu", "我们:Wǒmen", "缺乏:quēfá", "的:de", "最近:zuìjìn", "休息。:xiūxi."),
        correctAnswer = "我们,最近,缺乏,足够,的,休息。",
        audioToSpeak = "我们最近缺乏足够的休息。"
    )
)
