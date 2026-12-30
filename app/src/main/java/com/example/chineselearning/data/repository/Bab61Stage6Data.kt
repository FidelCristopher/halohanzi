package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage6Part1Exercises = listOf(
    Exercise(
        id = "u61_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我明年大学毕业。",
        targetPinyin = "Wǒ míngnián dàxué bìyè.",
        targetTranslation = "Tahun depan saya lulus kuliah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "毕业。:bìyè.", "明年:míngnián", "大学:dàxué"),
        correctAnswer = "我,明年,大学,毕业。",
        audioToSpeak = "我明年大学毕业。"
    ),
    Exercise(
        id = "u61_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐是博士。",
        targetPinyin = "Jiějie shì bóshì.",
        targetTranslation = "Kakak perempuan adalah seorang doktor.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "博士。:bóshì.", "姐姐:Jiějie"),
        correctAnswer = "姐姐,是,博士。",
        audioToSpeak = "姐姐是博士。"
    ),
    Exercise(
        id = "u61_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我明年大学毕业。",
        targetPinyin = "Wǒ míngnián dàxué bìyè.",
        targetTranslation = "Tahun depan saya lulus kuliah.",
        sentenceWithBlank = "____ 明年 大学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "毕业。:bìyè.", "明年:míngnián", "大学:dàxué"),
        correctAnswer = "我,毕业。",
        audioToSpeak = "我明年大学毕业。"
    ),
    Exercise(
        id = "u61_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐是博士。",
        targetPinyin = "Jiějie shì bóshì.",
        targetTranslation = "Kakak perempuan adalah seorang doktor.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "博士。:bóshì.", "是:shì", "我:Wǒ"),
        correctAnswer = "姐姐,博士。",
        audioToSpeak = "姐姐是博士。"
    ),
    Exercise(
        id = "u61_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "博士",
        targetPinyin = "bóshì",
        targetTranslation = "Doktor (S3)",
        correctAnswer = "Doktor (S3)",
        audioToSpeak = "博士",
        pictureOptions = listOf(
            PictureOption("u61_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u61_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u61_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u61_s6_p1_opt1_1", "Doktor (S3)", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u61_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕业",
        targetPinyin = "bìyè",
        targetTranslation = "Lulus kuliah",
        correctAnswer = "Lulus kuliah",
        audioToSpeak = "毕业",
        pictureOptions = listOf(
            PictureOption("u61_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u61_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u61_s6_p1_opt2_1", "Lulus kuliah", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u61_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕业生",
        targetPinyin = "bìyèshēng",
        targetTranslation = "Lulusan / wisudawan",
        correctAnswer = "Lulusan / wisudawan",
        audioToSpeak = "毕业生",
        pictureOptions = listOf(
            PictureOption("u61_s6_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u61_s6_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u61_s6_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u61_s6_p1_q3_pc1_opt1", "Lulusan / wisudawan", "", R.drawable.art_person_murid, true)
        )
    ),
    Exercise(
        id = "u61_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s6_p1_m3_1", "博士", "bóshì", "Doktor (S3)"),
            MatchPairItem("u61_s6_p1_m3_2", "毕业", "bìyè", "Lulus kuliah"),
            MatchPairItem("u61_s6_p1_m3_3", "毕业生", "bìyèshēng", "Lulusan / wisudawan")
        )
    ),

    Exercise(
        id = "u61_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Doktor (S3)",
        sentenceWithBlank = "博士 (________)",
        targetHanzi = "博士",
        targetPinyin = "bóshì",
        correctAnswer = "boshi",
        keyboardKeys = listOf("b", "o", "s", "h", "i", "a", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "博士"
    ),

    Exercise(
        id = "u61_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lulus kuliah",
        sentenceWithBlank = "毕业 (________)",
        targetHanzi = "毕业",
        targetPinyin = "bìyè",
        correctAnswer = "biye",
        keyboardKeys = listOf("b", "i", "y", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "毕业"
    ),

    Exercise(
        id = "u61_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 明年 大学 毕业。",
        targetPinyin = "Wǒ míngnián dàxué bìyè.",
        targetTranslation = "Tahun depan saya lulus kuliah.",
        correctAnswer = "Tahun depan saya lulus kuliah.",
        audioToSpeak = "我明年大学毕业。",
        options = listOf(
            "Tahun depan saya lulus kuliah.",
            "Mayoritas orang semuanya setuju.",
            "Pengajaran di sekolah ini sangat baik.",
            "Mayoritas mahasiswa menyukai mata kuliah ini."
        )
    ),

    Exercise(
        id = "u61_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 是 博士。",
        targetPinyin = "Jiějie shì bóshì.",
        targetTranslation = "Kakak perempuan adalah seorang doktor.",
        correctAnswer = "Kakak perempuan adalah seorang doktor.",
        illustrationRes = 0,
        audioToSpeak = "姐姐是博士。",
        options = listOf(
            "Kakak perempuan adalah seorang doktor.",
            "Tahun depan saya lulus kuliah.",
            "Tahun ini ada banyak lulusan universitas.",
            "Setelah lulus, dia ingin pergi bekerja."
        )
    ),

    Exercise(
        id = "u61_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun depan saya lulus kuliah.",
        targetHanzi = "我 明年 大学 毕业。",
        targetPinyin = "Wǒ míngnián dàxué bìyè.",
        wordChips = listOf("我:Wǒ", "毕业。:bìyè.", "明年:míngnián", "大学:dàxué"),
        correctAnswer = "我,明年,大学,毕业。",
        illustrationRes = 0,
        audioToSpeak = "我明年大学毕业。"
    ),

    Exercise(
        id = "u61_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan adalah seorang doktor.",
        targetHanzi = "姐姐 是 博士。",
        targetPinyin = "Jiějie shì bóshì.",
        wordChips = listOf("是:shì", "博士。:bóshì.", "姐姐:Jiějie"),
        correctAnswer = "姐姐,是,博士。",
        audioToSpeak = "姐姐是博士。"
    )
)

val bab61Stage6Part2Exercises = listOf(
    Exercise(
        id = "u61_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕业",
        targetPinyin = "bìyè",
        targetTranslation = "Lulus kuliah",
        correctAnswer = "Lulus kuliah",
        audioToSpeak = "毕业",
        pictureOptions = listOf(
            PictureOption("u61_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u61_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u61_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u61_s6_p2_opt1_1", "Lulus kuliah", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u61_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕业生",
        targetPinyin = "bìyèshēng",
        targetTranslation = "Lulusan / wisudawan",
        correctAnswer = "Lulusan / wisudawan",
        audioToSpeak = "毕业生",
        pictureOptions = listOf(
            PictureOption("u61_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u61_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u61_s6_p2_opt2_1", "Lulusan / wisudawan", "", R.drawable.art_person_murid, true),
            PictureOption("u61_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u61_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "博士",
        targetPinyin = "bóshì",
        targetTranslation = "Doktor (S3)",
        correctAnswer = "Doktor (S3)",
        audioToSpeak = "博士",
        pictureOptions = listOf(
            PictureOption("u61_s6_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u61_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u61_s6_p2_q3_pc1_opt4", "Doktor (S3)", "", R.drawable.art_etq_gift, true),
            PictureOption("u61_s6_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u61_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s6_p2_m3_1", "博士", "bóshì", "Doktor (S3)"),
            MatchPairItem("u61_s6_p2_m3_2", "毕业", "bìyè", "Lulus kuliah"),
            MatchPairItem("u61_s6_p2_m3_3", "毕业生", "bìyèshēng", "Lulusan / wisudawan")
        )
    ),

    Exercise(
        id = "u61_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lulus kuliah",
        sentenceWithBlank = "毕业 (________)",
        targetHanzi = "毕业",
        targetPinyin = "bìyè",
        correctAnswer = "biye",
        keyboardKeys = listOf("b", "i", "y", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "毕业"
    ),

    Exercise(
        id = "u61_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lulusan / wisudawan",
        sentenceWithBlank = "毕业生 (________)",
        targetHanzi = "毕业生",
        targetPinyin = "bìyèshēng",
        correctAnswer = "biyesheng",
        keyboardKeys = listOf("b", "i", "y", "e", "s", "h", "n", "g", "a", "o", "u", "t"),
        audioToSpeak = "毕业生"
    ),

    Exercise(
        id = "u61_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 有 很多 大学 毕业生。",
        targetPinyin = "Jīnnián yǒu hěnduō dàxué bìyèshēng.",
        targetTranslation = "Tahun ini ada banyak lulusan universitas.",
        correctAnswer = "Tahun ini ada banyak lulusan universitas.",
        audioToSpeak = "今年有很多大学毕业生。",
        options = listOf(
            "Tahun ini ada banyak lulusan universitas.",
            "Pengajaran di sekolah ini sangat baik.",
            "Mayoritas mahasiswa menyukai mata kuliah ini.",
            "Saya ingin mengajukan beasiswa."
        )
    ),

    Exercise(
        id = "u61_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "毕业 以后， 他 想 去 工作。",
        targetPinyin = "Bìyè yǐhòu, tā xiǎng qù gōngzuò.",
        targetTranslation = "Setelah lulus, dia ingin pergi bekerja.",
        correctAnswer = "Setelah lulus, dia ingin pergi bekerja.",
        illustrationRes = 0,
        audioToSpeak = "毕业以后，他想去工作。",
        options = listOf(
            "Setelah lulus, dia ingin pergi bekerja.",
            "Kakak perempuan adalah seorang doktor.",
            "Tahun ini ada banyak lulusan universitas.",
            "Akhir semester segera tiba."
        )
    ),

    Exercise(
        id = "u61_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini ada banyak lulusan universitas.",
        targetHanzi = "今年 有 很多 大学 毕业生。",
        targetPinyin = "Jīnnián yǒu hěnduō dàxué bìyèshēng.",
        wordChips = listOf("毕业生。:bìyèshēng.", "很多:hěnduō", "大学:dàxué", "今年:Jīnnián", "有:yǒu"),
        correctAnswer = "今年,有,很多,大学,毕业生。",
        illustrationRes = 0,
        audioToSpeak = "今年有很多大学毕业生。"
    ),

    Exercise(
        id = "u61_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah lulus, dia ingin pergi bekerja.",
        targetHanzi = "毕业 以后， 他 想 去 工作。",
        targetPinyin = "Bìyè yǐhòu, tā xiǎng qù gōngzuò.",
        wordChips = listOf("去:qù", "工作。:gōngzuò.", "想:xiǎng", "以后，:yǐhòu,", "毕业:Bìyè", "他:tā"),
        correctAnswer = "毕业,以后，,他,想,去,工作。",
        audioToSpeak = "毕业以后，他想去工作。"
    )
)
