package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab73Stage4Part1Exercises = listOf(
    Exercise(
        id = "u73_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "永远不要放弃！",
        targetPinyin = "Yǒngyuǎn bùyào fàngqì!",
        targetTranslation = "Jangan pernah menyerah!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("永远:Yǒngyuǎn", "放弃！:fàngqì!", "不要:bùyào"),
        correctAnswer = "永远,不要,放弃！",
        audioToSpeak = "永远不要放弃！"
    ),
    Exercise(
        id = "u73_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "最终我们成功了。",
        targetPinyin = "Zuìzhōng wǒmen chénggōng le.",
        targetTranslation = "Akhirnya kita berhasil.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "成功:chénggōng", "了。:le.", "最终:Zuìzhōng"),
        correctAnswer = "最终,我们,成功,了。",
        audioToSpeak = "最终我们成功了。"
    ),
    Exercise(
        id = "u73_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "永远不要放弃！",
        targetPinyin = "Yǒngyuǎn bùyào fàngqì!",
        targetTranslation = "Jangan pernah menyerah!",
        sentenceWithBlank = "____ 不要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("永远:Yǒngyuǎn", "放弃！:fàngqì!", "不要:bùyào", "我们:wǒmen"),
        correctAnswer = "永远,放弃！",
        audioToSpeak = "永远不要放弃！"
    ),
    Exercise(
        id = "u73_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "最终我们成功了。",
        targetPinyin = "Zuìzhōng wǒmen chénggōng le.",
        targetTranslation = "Akhirnya kita berhasil.",
        sentenceWithBlank = "____ 我们 成功 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("最终:Zuìzhōng", "了。:le.", "我们:wǒmen", "成功:chénggōng"),
        correctAnswer = "最终,了。",
        audioToSpeak = "最终我们成功了。"
    ),
    Exercise(
        id = "u73_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放弃",
        targetPinyin = "fàngqì",
        targetTranslation = "Menyerah",
        correctAnswer = "Menyerah",
        audioToSpeak = "放弃",
        pictureOptions = listOf(
            PictureOption("u73_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u73_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u73_s4_p1_opt1_1", "Menyerah", "", R.drawable.art_digi_camera, true),
            PictureOption("u73_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u73_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最终",
        targetPinyin = "zuìzhōng",
        targetTranslation = "Akhirnya / final",
        correctAnswer = "Akhirnya / final",
        audioToSpeak = "最终",
        pictureOptions = listOf(
            PictureOption("u73_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u73_s4_p1_opt2_1", "Akhirnya / final", "", R.drawable.art_target_goal, true),
            PictureOption("u73_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u73_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u73_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低于",
        targetPinyin = "dīyú",
        targetTranslation = "Lebih rendah dari",
        correctAnswer = "Lebih rendah dari",
        audioToSpeak = "低于",
        pictureOptions = listOf(
            PictureOption("u73_s4_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u73_s4_p1_q3_pc1_opt3", "Lebih rendah dari", "", R.drawable.art_pos_down, true),
            PictureOption("u73_s4_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u73_s4_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u73_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s4_p1_m3_1", "放弃", "fàngqì", "Menyerah"),
            MatchPairItem("u73_s4_p1_m3_2", "最终", "zuìzhōng", "Akhirnya / final"),
            MatchPairItem("u73_s4_p1_m3_3", "低于", "dīyú", "Lebih rendah dari")
        )
    ),

    Exercise(
        id = "u73_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyerah",
        sentenceWithBlank = "放弃 (________)",
        targetHanzi = "放弃",
        targetPinyin = "fàngqì",
        correctAnswer = "fangqi",
        keyboardKeys = listOf("f", "a", "n", "g", "q", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "放弃"
    ),

    Exercise(
        id = "u73_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akhirnya / final",
        sentenceWithBlank = "最终 (________)",
        targetHanzi = "最终",
        targetPinyin = "zuìzhōng",
        correctAnswer = "zuizhong",
        keyboardKeys = listOf("z", "u", "i", "h", "o", "n", "g", "a", "e", "s", "t", "l"),
        audioToSpeak = "最终"
    ),

    Exercise(
        id = "u73_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "永远 不要 放弃！",
        targetPinyin = "Yǒngyuǎn bùyào fàngqì!",
        targetTranslation = "Jangan pernah menyerah!",
        correctAnswer = "Jangan pernah menyerah!",
        audioToSpeak = "永远不要放弃！",
        options = listOf(
            "Jangan pernah menyerah!",
            "Makanan di sini sangat beragam.",
            "Dia berusaha keras memperoleh pengakuan semua orang.",
            "Perusahaan menyediakan banyak kesempatan bagi karyawan."
        )
    ),

    Exercise(
        id = "u73_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "最终 我们 成功 了。",
        targetPinyin = "Zuìzhōng wǒmen chénggōng le.",
        targetTranslation = "Akhirnya kita berhasil.",
        correctAnswer = "Akhirnya kita berhasil.",
        illustrationRes = 0,
        audioToSpeak = "最终我们成功了。",
        options = listOf(
            "Akhirnya kita berhasil.",
            "Jika tidak menyerah, akhirnya pasti berhasil.",
            "Tiongkok berada di Asia.",
            "Pemuda ini sangat ramah."
        )
    ),

    Exercise(
        id = "u73_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan pernah menyerah!",
        targetHanzi = "永远 不要 放弃！",
        targetPinyin = "Yǒngyuǎn bùyào fàngqì!",
        wordChips = listOf("永远:Yǒngyuǎn", "放弃！:fàngqì!", "不要:bùyào"),
        correctAnswer = "永远,不要,放弃！",
        illustrationRes = 0,
        audioToSpeak = "永远不要放弃！"
    ),

    Exercise(
        id = "u73_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhirnya kita berhasil.",
        targetHanzi = "最终 我们 成功 了。",
        targetPinyin = "Zuìzhōng wǒmen chénggōng le.",
        wordChips = listOf("我们:wǒmen", "成功:chénggōng", "了。:le.", "最终:Zuìzhōng"),
        correctAnswer = "最终,我们,成功,了。",
        audioToSpeak = "最终我们成功了。"
    )
)

val bab73Stage4Part2Exercises = listOf(
    Exercise(
        id = "u73_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最终",
        targetPinyin = "zuìzhōng",
        targetTranslation = "Akhirnya / final",
        correctAnswer = "Akhirnya / final",
        audioToSpeak = "最终",
        pictureOptions = listOf(
            PictureOption("u73_s4_p2_opt1_1", "Akhirnya / final", "", R.drawable.art_target_goal, true),
            PictureOption("u73_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u73_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u73_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u73_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低于",
        targetPinyin = "dīyú",
        targetTranslation = "Lebih rendah dari",
        correctAnswer = "Lebih rendah dari",
        audioToSpeak = "低于",
        pictureOptions = listOf(
            PictureOption("u73_s4_p2_opt2_1", "Lebih rendah dari", "", R.drawable.art_pos_down, true),
            PictureOption("u73_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u73_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u73_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u73_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放弃",
        targetPinyin = "fàngqì",
        targetTranslation = "Menyerah",
        correctAnswer = "Menyerah",
        audioToSpeak = "放弃",
        pictureOptions = listOf(
            PictureOption("u73_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u73_s4_p2_q3_pc1_opt4", "Menyerah", "", R.drawable.art_digi_camera, true),
            PictureOption("u73_s4_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u73_s4_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u73_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s4_p2_m3_1", "放弃", "fàngqì", "Menyerah"),
            MatchPairItem("u73_s4_p2_m3_2", "最终", "zuìzhōng", "Akhirnya / final"),
            MatchPairItem("u73_s4_p2_m3_3", "低于", "dīyú", "Lebih rendah dari")
        )
    ),

    Exercise(
        id = "u73_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akhirnya / final",
        sentenceWithBlank = "最终 (________)",
        targetHanzi = "最终",
        targetPinyin = "zuìzhōng",
        correctAnswer = "zuizhong",
        keyboardKeys = listOf("z", "u", "i", "h", "o", "n", "g", "a", "e", "s", "t", "l"),
        audioToSpeak = "最终"
    ),

    Exercise(
        id = "u73_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lebih rendah dari",
        sentenceWithBlank = "低于 (________)",
        targetHanzi = "低于",
        targetPinyin = "dīyú",
        correctAnswer = "diyu",
        keyboardKeys = listOf("d", "i", "y", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "低于"
    ),

    Exercise(
        id = "u73_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 气温 低于 零度。",
        targetPinyin = "Jīntiān de qìwēn dīyú língdù.",
        targetTranslation = "Suhu udara hari ini lebih rendah dari nol derajat.",
        correctAnswer = "Suhu udara hari ini lebih rendah dari nol derajat.",
        audioToSpeak = "今天的气温低于零度。",
        options = listOf(
            "Suhu udara hari ini lebih rendah dari nol derajat.",
            "Dia berusaha keras memperoleh pengakuan semua orang.",
            "Perusahaan menyediakan banyak kesempatan bagi karyawan.",
            "Jangan pernah menyerah!"
        )
    ),

    Exercise(
        id = "u73_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不 放弃， 最终 一定 会 成功。",
        targetPinyin = "Bù fàngqì, zuìzhōng yīdìng huì chénggōng.",
        targetTranslation = "Jika tidak menyerah, akhirnya pasti berhasil.",
        correctAnswer = "Jika tidak menyerah, akhirnya pasti berhasil.",
        illustrationRes = 0,
        audioToSpeak = "不放弃，最终一定会成功。",
        options = listOf(
            "Jika tidak menyerah, akhirnya pasti berhasil.",
            "Tiongkok berada di Asia.",
            "Pemuda ini sangat ramah.",
            "Kota ini memiliki sejarah yang panjang."
        )
    ),

    Exercise(
        id = "u73_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu udara hari ini lebih rendah dari nol derajat.",
        targetHanzi = "今天 的 气温 低于 零度。",
        targetPinyin = "Jīntiān de qìwēn dīyú língdù.",
        wordChips = listOf("的:de", "气温:qìwēn", "低于:dīyú", "今天:Jīntiān", "零度。:língdù."),
        correctAnswer = "今天,的,气温,低于,零度。",
        illustrationRes = 0,
        audioToSpeak = "今天的气温低于零度。"
    ),

    Exercise(
        id = "u73_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika tidak menyerah, akhirnya pasti berhasil.",
        targetHanzi = "不 放弃， 最终 一定 会 成功。",
        targetPinyin = "Bù fàngqì, zuìzhōng yīdìng huì chénggōng.",
        wordChips = listOf("最终:zuìzhōng", "一定:yīdìng", "不:Bù", "会:huì", "放弃，:fàngqì,", "成功。:chénggōng."),
        correctAnswer = "不,放弃，,最终,一定,会,成功。",
        audioToSpeak = "不放弃，最终一定会成功。"
    )
)
