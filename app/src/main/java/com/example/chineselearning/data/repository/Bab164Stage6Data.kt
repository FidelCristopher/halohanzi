package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage6Part1Exercises = listOf(
    Exercise(
        id = "u164_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他形成了好习惯。",
        targetPinyin = "Tā xíngchéng le hǎo xíguàn.",
        targetTranslation = "Dia membentuk kebiasaan baik.",
        dialogueSpeakerText = "大雨造成了堵车。",
        dialogueSpeakerPinyin = "Dàyǔ zàochéng le dǔchē.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "他:Tā", "形成:xíngchéng", "习惯。:xíguàn.", "好:hǎo"),
        correctAnswer = "他,形成,了,好,习惯。",
        audioToSpeak = "他形成了好习惯。"
    ),
    Exercise(
        id = "u164_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大雨造成了堵车。",
        targetPinyin = "Dàyǔ zàochéng le dǔchē.",
        targetTranslation = "Hujan deras menyebabkan kemacetan.",
        dialogueSpeakerText = "他形成了好习惯。",
        dialogueSpeakerPinyin = "Tā xíngchéng le hǎo xíguàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("造成:zàochéng", "了:le", "大雨:Dàyǔ", "堵车。:dǔchē."),
        correctAnswer = "大雨,造成,了,堵车。",
        audioToSpeak = "大雨造成了堵车。"
    ),
    Exercise(
        id = "u164_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他形成了好习惯。",
        targetPinyin = "Tā xíngchéng le hǎo xíguàn.",
        targetTranslation = "Dia membentuk kebiasaan baik.",
        sentenceWithBlank = "____ 形成 了 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "习惯。:xíguàn.", "了:le", "形成:xíngchéng"),
        correctAnswer = "他,习惯。",
        audioToSpeak = "他形成了好习惯。"
    ),
    Exercise(
        id = "u164_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大雨造成了堵车。",
        targetPinyin = "Dàyǔ zàochéng le dǔchē.",
        targetTranslation = "Hujan deras menyebabkan kemacetan.",
        sentenceWithBlank = "____ 造成 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大雨:Dàyǔ", "堵车。:dǔchē.", "造成:zàochéng", "了:le"),
        correctAnswer = "大雨,堵车。",
        audioToSpeak = "大雨造成了堵车。"
    ),
    Exercise(
        id = "u164_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形成",
        targetPinyin = "xíngchéng",
        targetTranslation = "Membentuk",
        correctAnswer = "Membentuk",
        audioToSpeak = "形成",
        pictureOptions = listOf(
            PictureOption("u164_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u164_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u164_s6_p1_opt1_1", "Membentuk", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u164_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组成",
        targetPinyin = "zǔchéng",
        targetTranslation = "Menyusun / terdiri dari",
        correctAnswer = "Menyusun / terdiri dari",
        audioToSpeak = "组成",
        pictureOptions = listOf(
            PictureOption("u164_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u164_s6_p1_opt2_1", "Menyusun / terdiri dari", "", R.drawable.art_edu_author, true),
            PictureOption("u164_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u164_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u164_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "造成",
        targetPinyin = "zàochéng",
        targetTranslation = "Menyebabkan",
        correctAnswer = "Menyebabkan",
        audioToSpeak = "造成",
        pictureOptions = listOf(
            PictureOption("u164_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u164_s6_p1_q3_pc1_opt3", "Menyebabkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s6_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u164_s6_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u164_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s6_p1_m3_1", "形成", "xíngchéng", "Membentuk"),
            MatchPairItem("u164_s6_p1_m3_2", "组成", "zǔchéng", "Menyusun / terdiri dari"),
            MatchPairItem("u164_s6_p1_m3_3", "造成", "zàochéng", "Menyebabkan")
        )
    ),

    Exercise(
        id = "u164_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membentuk",
        sentenceWithBlank = "形成 (________)",
        targetHanzi = "形成",
        targetPinyin = "xíngchéng",
        correctAnswer = "xingcheng",
        keyboardKeys = listOf("x", "i", "n", "g", "c", "h", "e", "a", "o", "u", "s", "t"),
        audioToSpeak = "形成"
    ),

    Exercise(
        id = "u164_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyusun / terdiri dari",
        sentenceWithBlank = "组成 (________)",
        targetHanzi = "组成",
        targetPinyin = "zǔchéng",
        correctAnswer = "zucheng",
        keyboardKeys = listOf("z", "u", "c", "h", "e", "n", "g", "a", "i", "o", "s", "t"),
        audioToSpeak = "组成"
    ),

    Exercise(
        id = "u164_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 形成 了 好 习惯。",
        targetPinyin = "Tā xíngchéng le hǎo xíguàn.",
        targetTranslation = "Dia membentuk kebiasaan baik.",
        correctAnswer = "Dia membentuk kebiasaan baik.",
        audioToSpeak = "他形成了好习惯。",
        options = listOf(
            "Dia membentuk kebiasaan baik.",
            "Efisiensi kerjanya sangat tinggi.",
            "Metode ini selain sederhana juga sangat efisien.",
            "Kita harus meningkatkan efisiensi belajar setiap hari."
        )
    ),

    Exercise(
        id = "u164_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大雨 造成 了 堵车。",
        targetPinyin = "Dàyǔ zàochéng le dǔchē.",
        targetTranslation = "Hujan deras menyebabkan kemacetan.",
        correctAnswer = "Hujan deras menyebabkan kemacetan.",
        illustrationRes = 0,
        audioToSpeak = "大雨造成了堵车。",
        options = listOf(
            "Hujan deras menyebabkan kemacetan.",
            "Dia membentuk kebiasaan baik.",
            "Kelas ini terdiri dari dua puluh siswa.",
            "Ceroboh mudah menyebabkan banyak kesalahan."
        )
    ),

    Exercise(
        id = "u164_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membentuk kebiasaan baik.",
        targetHanzi = "他 形成 了 好 习惯。",
        targetPinyin = "Tā xíngchéng le hǎo xíguàn.",
        wordChips = listOf("了:le", "他:Tā", "形成:xíngchéng", "习惯。:xíguàn.", "好:hǎo"),
        correctAnswer = "他,形成,了,好,习惯。",
        illustrationRes = 0,
        audioToSpeak = "他形成了好习惯。"
    ),

    Exercise(
        id = "u164_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan deras menyebabkan kemacetan.",
        targetHanzi = "大雨 造成 了 堵车。",
        targetPinyin = "Dàyǔ zàochéng le dǔchē.",
        wordChips = listOf("造成:zàochéng", "了:le", "大雨:Dàyǔ", "堵车。:dǔchē."),
        correctAnswer = "大雨,造成,了,堵车。",
        audioToSpeak = "大雨造成了堵车。"
    )
)

val bab164Stage6Part2Exercises = listOf(
    Exercise(
        id = "u164_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组成",
        targetPinyin = "zǔchéng",
        targetTranslation = "Menyusun / terdiri dari",
        correctAnswer = "Menyusun / terdiri dari",
        audioToSpeak = "组成",
        pictureOptions = listOf(
            PictureOption("u164_s6_p2_opt1_1", "Menyusun / terdiri dari", "", R.drawable.art_edu_author, true),
            PictureOption("u164_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u164_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u164_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u164_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "造成",
        targetPinyin = "zàochéng",
        targetTranslation = "Menyebabkan",
        correctAnswer = "Menyebabkan",
        audioToSpeak = "造成",
        pictureOptions = listOf(
            PictureOption("u164_s6_p2_opt2_1", "Menyebabkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u164_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u164_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u164_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形成",
        targetPinyin = "xíngchéng",
        targetTranslation = "Membentuk",
        correctAnswer = "Membentuk",
        audioToSpeak = "形成",
        pictureOptions = listOf(
            PictureOption("u164_s6_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u164_s6_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u164_s6_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u164_s6_p2_q3_pc1_opt2", "Membentuk", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u164_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s6_p2_m3_1", "形成", "xíngchéng", "Membentuk"),
            MatchPairItem("u164_s6_p2_m3_2", "组成", "zǔchéng", "Menyusun / terdiri dari"),
            MatchPairItem("u164_s6_p2_m3_3", "造成", "zàochéng", "Menyebabkan")
        )
    ),

    Exercise(
        id = "u164_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyusun / terdiri dari",
        sentenceWithBlank = "组成 (________)",
        targetHanzi = "组成",
        targetPinyin = "zǔchéng",
        correctAnswer = "zucheng",
        keyboardKeys = listOf("z", "u", "c", "h", "e", "n", "g", "a", "i", "o", "s", "t"),
        audioToSpeak = "组成"
    ),

    Exercise(
        id = "u164_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebabkan",
        sentenceWithBlank = "造成 (________)",
        targetHanzi = "造成",
        targetPinyin = "zàochéng",
        correctAnswer = "zaocheng",
        keyboardKeys = listOf("z", "a", "o", "c", "h", "e", "n", "g", "i", "u", "s", "t"),
        audioToSpeak = "造成"
    ),

    Exercise(
        id = "u164_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 班由 二十 名 学生 组成。",
        targetPinyin = "Zhège bānyóu èrshí míng xuéshēng zǔchéng.",
        targetTranslation = "Kelas ini terdiri dari dua puluh siswa.",
        correctAnswer = "Kelas ini terdiri dari dua puluh siswa.",
        audioToSpeak = "这个班由二十名学生组成。",
        options = listOf(
            "Kelas ini terdiri dari dua puluh siswa.",
            "Metode ini selain sederhana juga sangat efisien.",
            "Kita harus meningkatkan efisiensi belajar setiap hari.",
            "Ini adalah hasil kerja semua orang."
        )
    ),

    Exercise(
        id = "u164_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "粗心 容易 造成 很 多 错误。",
        targetPinyin = "Cūxīn róngyì zàochéng hěn duō cuòwù.",
        targetTranslation = "Ceroboh mudah menyebabkan banyak kesalahan.",
        correctAnswer = "Ceroboh mudah menyebabkan banyak kesalahan.",
        illustrationRes = 0,
        audioToSpeak = "粗心容易造成很多错误。",
        options = listOf(
            "Ceroboh mudah menyebabkan banyak kesalahan.",
            "Hujan deras menyebabkan kemacetan.",
            "Kelas ini terdiri dari dua puluh siswa.",
            "Saya setuju dengan pendapatmu."
        )
    ),

    Exercise(
        id = "u164_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelas ini terdiri dari dua puluh siswa.",
        targetHanzi = "这个 班由 二十 名 学生 组成。",
        targetPinyin = "Zhège bānyóu èrshí míng xuéshēng zǔchéng.",
        wordChips = listOf("名:míng", "二十:èrshí", "学生:xuéshēng", "班由:bānyóu", "组成。:zǔchéng.", "这个:Zhège"),
        correctAnswer = "这个,班由,二十,名,学生,组成。",
        illustrationRes = 0,
        audioToSpeak = "这个班由二十名学生组成。"
    ),

    Exercise(
        id = "u164_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ceroboh mudah menyebabkan banyak kesalahan.",
        targetHanzi = "粗心 容易 造成 很 多 错误。",
        targetPinyin = "Cūxīn róngyì zàochéng hěn duō cuòwù.",
        wordChips = listOf("粗心:Cūxīn", "造成:zàochéng", "很:hěn", "多:duō", "错误。:cuòwù.", "容易:róngyì"),
        correctAnswer = "粗心,容易,造成,很,多,错误。",
        audioToSpeak = "粗心容易造成很多错误。"
    )
)
