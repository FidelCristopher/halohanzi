package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab134Stage5Part1Exercises = listOf(
    Exercise(
        id = "u134_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老百姓的生活越过越好。",
        targetPinyin = "Lǎobǎixìng de shēnghuó yuèguò yuèhǎo.",
        targetTranslation = "Kehidupan masyarakat biasa makin lama makin baik.",
        dialogueSpeakerText = "努力能改变命运。",
        dialogueSpeakerPinyin = "Nǔlì néng gǎibiàn mìngyùn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("生活:shēnghuó", "的:de", "越过:yuèguò", "老百姓:Lǎobǎixìng", "越好。:yuèhǎo."),
        correctAnswer = "老百姓,的,生活,越过,越好。",
        audioToSpeak = "老百姓的生活越过越好。"
    ),
    Exercise(
        id = "u134_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "努力能改变命运。",
        targetPinyin = "Nǔlì néng gǎibiàn mìngyùn.",
        targetTranslation = "Usaha keras bisa mengubah takdir.",
        dialogueSpeakerText = "老百姓的生活越过越好。",
        dialogueSpeakerPinyin = "Lǎobǎixìng de shēnghuó yuèguò yuèhǎo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("改变:gǎibiàn", "努力:Nǔlì", "命运。:mìngyùn.", "能:néng"),
        correctAnswer = "努力,能,改变,命运。",
        audioToSpeak = "努力能改变命运。"
    ),
    Exercise(
        id = "u134_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老百姓的生活越过越好。",
        targetPinyin = "Lǎobǎixìng de shēnghuó yuèguò yuèhǎo.",
        targetTranslation = "Kehidupan masyarakat biasa makin lama makin baik.",
        sentenceWithBlank = "____ 的 生活 越过 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老百姓:Lǎobǎixìng", "越好。:yuèhǎo.", "生活:shēnghuó", "的:de"),
        correctAnswer = "老百姓,越好。",
        audioToSpeak = "老百姓的生活越过越好。"
    ),
    Exercise(
        id = "u134_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "努力能改变命运。",
        targetPinyin = "Nǔlì néng gǎibiàn mìngyùn.",
        targetTranslation = "Usaha keras bisa mengubah takdir.",
        sentenceWithBlank = "____ 能 改变 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("努力:Nǔlì", "命运。:mìngyùn.", "改变:gǎibiàn", "能:néng"),
        correctAnswer = "努力,命运。",
        audioToSpeak = "努力能改变命运。"
    ),
    Exercise(
        id = "u134_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命",
        targetPinyin = "mìng",
        targetTranslation = "nyawa, hidup, takdir",
        correctAnswer = "nyawa, hidup, takdir",
        audioToSpeak = "命",
        pictureOptions = listOf(
            PictureOption("u134_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u134_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u134_s5_p1_opt1_1", "nyawa, hidup, takdir", "", R.drawable.art_work_clipboard, true),
            PictureOption("u134_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u134_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命运",
        targetPinyin = "mìngyùn",
        targetTranslation = "takdir, nasib",
        correctAnswer = "takdir, nasib",
        audioToSpeak = "命运",
        pictureOptions = listOf(
            PictureOption("u134_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u134_s5_p1_opt2_1", "takdir, nasib", "", R.drawable.art_work_clipboard, true),
            PictureOption("u134_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u134_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u134_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老百姓",
        targetPinyin = "lǎobǎixìng",
        targetTranslation = "rakyat biasa",
        correctAnswer = "rakyat biasa",
        audioToSpeak = "老百姓",
        pictureOptions = listOf(
            PictureOption("u134_s5_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u134_s5_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u134_s5_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u134_s5_p1_q3_pc1_opt3", "rakyat biasa", "", R.drawable.art_fam_grandfather, true)
        )
    ),
    Exercise(
        id = "u134_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s5_p1_m3_1", "命", "mìng", "nyawa, hidup, takdir"),
            MatchPairItem("u134_s5_p1_m3_2", "命运", "mìngyùn", "takdir, nasib"),
            MatchPairItem("u134_s5_p1_m3_3", "老百姓", "lǎobǎixìng", "rakyat biasa")
        )
    ),

    Exercise(
        id = "u134_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyawa, hidup, takdir",
        sentenceWithBlank = "命 (________)",
        targetHanzi = "命",
        targetPinyin = "mìng",
        correctAnswer = "ming",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "命"
    ),

    Exercise(
        id = "u134_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takdir, nasib",
        sentenceWithBlank = "命运 (________)",
        targetHanzi = "命运",
        targetPinyin = "mìngyùn",
        correctAnswer = "mingyun",
        keyboardKeys = listOf("m", "i", "n", "g", "y", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "命运"
    ),

    Exercise(
        id = "u134_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老百姓 的 生活 越过 越好。",
        targetPinyin = "Lǎobǎixìng de shēnghuó yuèguò yuèhǎo.",
        targetTranslation = "Kehidupan masyarakat biasa makin lama makin baik.",
        correctAnswer = "Kehidupan masyarakat biasa makin lama makin baik.",
        audioToSpeak = "老百姓的生活越过越好。",
        options = listOf(
            "Kehidupan masyarakat biasa makin lama makin baik.",
            "Setiap tahap kehidupan memiliki keindahan yang berbeda.",
            "Tolong sampaikan salam saya.",
            "Ini lagu era tahun delapan puluhan."
        )
    ),

    Exercise(
        id = "u134_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "努力 能 改变 命运。",
        targetPinyin = "Nǔlì néng gǎibiàn mìngyùn.",
        targetTranslation = "Usaha keras bisa mengubah takdir.",
        correctAnswer = "Usaha keras bisa mengubah takdir.",
        illustrationRes = 0,
        audioToSpeak = "努力能改变命运。",
        options = listOf(
            "Usaha keras bisa mengubah takdir.",
            "Dokter segera mengoperasi dan menyelamatkan nyawanya.",
            "Setiap orang harus mengendalikan takdirnya sendiri.",
            "Kota ini memiliki sejarah yang panjang."
        )
    ),

    Exercise(
        id = "u134_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kehidupan masyarakat biasa makin lama makin baik.",
        targetHanzi = "老百姓 的 生活 越过 越好。",
        targetPinyin = "Lǎobǎixìng de shēnghuó yuèguò yuèhǎo.",
        wordChips = listOf("生活:shēnghuó", "的:de", "越过:yuèguò", "老百姓:Lǎobǎixìng", "越好。:yuèhǎo."),
        correctAnswer = "老百姓,的,生活,越过,越好。",
        illustrationRes = 0,
        audioToSpeak = "老百姓的生活越过越好。"
    ),

    Exercise(
        id = "u134_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Usaha keras bisa mengubah takdir.",
        targetHanzi = "努力 能 改变 命运。",
        targetPinyin = "Nǔlì néng gǎibiàn mìngyùn.",
        wordChips = listOf("改变:gǎibiàn", "努力:Nǔlì", "命运。:mìngyùn.", "能:néng"),
        correctAnswer = "努力,能,改变,命运。",
        audioToSpeak = "努力能改变命运。"
    )
)

val bab134Stage5Part2Exercises = listOf(
    Exercise(
        id = "u134_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命运",
        targetPinyin = "mìngyùn",
        targetTranslation = "takdir, nasib",
        correctAnswer = "takdir, nasib",
        audioToSpeak = "命运",
        pictureOptions = listOf(
            PictureOption("u134_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u134_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u134_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u134_s5_p2_opt1_1", "takdir, nasib", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u134_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老百姓",
        targetPinyin = "lǎobǎixìng",
        targetTranslation = "rakyat biasa",
        correctAnswer = "rakyat biasa",
        audioToSpeak = "老百姓",
        pictureOptions = listOf(
            PictureOption("u134_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u134_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u134_s5_p2_opt2_1", "rakyat biasa", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u134_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u134_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命",
        targetPinyin = "mìng",
        targetTranslation = "nyawa, hidup, takdir",
        correctAnswer = "nyawa, hidup, takdir",
        audioToSpeak = "命",
        pictureOptions = listOf(
            PictureOption("u134_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u134_s5_p2_q3_pc1_opt2", "nyawa, hidup, takdir", "", R.drawable.art_work_clipboard, true),
            PictureOption("u134_s5_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u134_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u134_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s5_p2_m3_1", "命", "mìng", "nyawa, hidup, takdir"),
            MatchPairItem("u134_s5_p2_m3_2", "命运", "mìngyùn", "takdir, nasib"),
            MatchPairItem("u134_s5_p2_m3_3", "老百姓", "lǎobǎixìng", "rakyat biasa")
        )
    ),

    Exercise(
        id = "u134_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takdir, nasib",
        sentenceWithBlank = "命运 (________)",
        targetHanzi = "命运",
        targetPinyin = "mìngyùn",
        correctAnswer = "mingyun",
        keyboardKeys = listOf("m", "i", "n", "g", "y", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "命运"
    ),

    Exercise(
        id = "u134_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rakyat biasa",
        sentenceWithBlank = "老百姓 (________)",
        targetHanzi = "老百姓",
        targetPinyin = "lǎobǎixìng",
        correctAnswer = "laobaixing",
        keyboardKeys = listOf("l", "a", "o", "b", "i", "x", "n", "g", "e", "u", "h", "s"),
        audioToSpeak = "老百姓"
    ),

    Exercise(
        id = "u134_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 及时 手术 救了 他的 命。",
        targetPinyin = "Yīshēng jíshí shǒushù jiùle tāde mìng.",
        targetTranslation = "Dokter segera mengoperasi dan menyelamatkan nyawanya.",
        correctAnswer = "Dokter segera mengoperasi dan menyelamatkan nyawanya.",
        audioToSpeak = "医生及时手术救了他的命。",
        options = listOf(
            "Dokter segera mengoperasi dan menyelamatkan nyawanya.",
            "Tolong sampaikan salam saya.",
            "Ini lagu era tahun delapan puluhan.",
            "Generasi muda sangat mahir menggunakan internet."
        )
    ),

    Exercise(
        id = "u134_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个 人都 应该 掌握 自己的 命运。",
        targetPinyin = "Měigè réndōu yīnggāi zhǎngwò zìjǐde mìngyùn.",
        targetTranslation = "Setiap orang harus mengendalikan takdirnya sendiri.",
        correctAnswer = "Setiap orang harus mengendalikan takdirnya sendiri.",
        illustrationRes = 0,
        audioToSpeak = "每个人都应该掌握自己的命运。",
        options = listOf(
            "Setiap orang harus mengendalikan takdirnya sendiri.",
            "Dokter segera mengoperasi dan menyelamatkan nyawanya.",
            "Kota ini memiliki sejarah yang panjang.",
            "Ibu sangat mahir memasak."
        )
    ),

    Exercise(
        id = "u134_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter segera mengoperasi dan menyelamatkan nyawanya.",
        targetHanzi = "医生 及时 手术 救了 他的 命。",
        targetPinyin = "Yīshēng jíshí shǒushù jiùle tāde mìng.",
        wordChips = listOf("及时:jíshí", "救了:jiùle", "命。:mìng.", "他的:tāde", "医生:Yīshēng", "手术:shǒushù"),
        correctAnswer = "医生,及时,手术,救了,他的,命。",
        illustrationRes = 0,
        audioToSpeak = "医生及时手术救了他的命。"
    ),

    Exercise(
        id = "u134_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang harus mengendalikan takdirnya sendiri.",
        targetHanzi = "每个 人都 应该 掌握 自己的 命运。",
        targetPinyin = "Měigè réndōu yīnggāi zhǎngwò zìjǐde mìngyùn.",
        wordChips = listOf("应该:yīnggāi", "每个:Měigè", "掌握:zhǎngwò", "命运。:mìngyùn.", "自己的:zìjǐde", "人都:réndōu"),
        correctAnswer = "每个,人都,应该,掌握,自己的,命运。",
        audioToSpeak = "每个人都应该掌握自己的命运。"
    )
)
