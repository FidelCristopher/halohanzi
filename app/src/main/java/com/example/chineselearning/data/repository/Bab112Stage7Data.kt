package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab112Stage7Part1Exercises = listOf(
    Exercise(
        id = "u112_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是私人事情。",
        targetPinyin = "Zhè shì sīrén shìqing.",
        targetTranslation = "Ini adalah urusan pribadi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "私人:sīrén", "是:shì", "事情。:shìqing."),
        correctAnswer = "这,是,私人,事情。",
        audioToSpeak = "这是私人事情。"
    ),
    Exercise(
        id = "u112_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是有名的诗人。",
        targetPinyin = "Tā shì yǒumíng de shīrén.",
        targetTranslation = "Dia adalah penyair terkenal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有名:yǒumíng", "他:Tā", "的:de", "是:shì", "诗人。:shīrén."),
        correctAnswer = "他,是,有名,的,诗人。",
        audioToSpeak = "他是有名的诗人。"
    ),
    Exercise(
        id = "u112_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是私人事情。",
        targetPinyin = "Zhè shì sīrén shìqing.",
        targetTranslation = "Ini adalah urusan pribadi.",
        sentenceWithBlank = "____ 是 私人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "事情。:shìqing.", "私人:sīrén", "是:shì"),
        correctAnswer = "这,事情。",
        audioToSpeak = "这是私人事情。"
    ),
    Exercise(
        id = "u112_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是有名的诗人。",
        targetPinyin = "Tā shì yǒumíng de shīrén.",
        targetTranslation = "Dia adalah penyair terkenal.",
        sentenceWithBlank = "____ 是 有名 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "诗人。:shīrén.", "有名:yǒumíng", "的:de"),
        correctAnswer = "他,诗人。",
        audioToSpeak = "他是有名的诗人。"
    ),
    Exercise(
        id = "u112_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "私人",
        targetPinyin = "sīrén",
        targetTranslation = "Pribadi / privat",
        correctAnswer = "Pribadi / privat",
        audioToSpeak = "私人",
        pictureOptions = listOf(
            PictureOption("u112_s7_p1_opt1_1", "Pribadi / privat", "", R.drawable.art_rel_care, true),
            PictureOption("u112_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u112_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u112_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u112_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗人",
        targetPinyin = "shīrén",
        targetTranslation = "Penyair",
        correctAnswer = "Penyair",
        audioToSpeak = "诗人",
        pictureOptions = listOf(
            PictureOption("u112_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u112_s7_p1_opt2_1", "Penyair", "", R.drawable.art_weather_rain, true),
            PictureOption("u112_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u112_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u112_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s7_p1_m3_1", "私人", "sīrén", "Pribadi / privat"),
            MatchPairItem("u112_s7_p1_m3_2", "诗人", "shīrén", "Penyair")
        )
    ),

    Exercise(
        id = "u112_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pribadi / privat",
        sentenceWithBlank = "私人 (________)",
        targetHanzi = "私人",
        targetPinyin = "sīrén",
        correctAnswer = "siren",
        keyboardKeys = listOf("s", "i", "r", "e", "n", "a", "o", "u", "g", "h", "t", "l"),
        audioToSpeak = "私人"
    ),

    Exercise(
        id = "u112_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penyair",
        sentenceWithBlank = "诗人 (________)",
        targetHanzi = "诗人",
        targetPinyin = "shīrén",
        correctAnswer = "shiren",
        keyboardKeys = listOf("s", "h", "i", "r", "e", "n", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "诗人"
    ),

    Exercise(
        id = "u112_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 私人 事情。",
        targetPinyin = "Zhè shì sīrén shìqing.",
        targetTranslation = "Ini adalah urusan pribadi.",
        correctAnswer = "Ini adalah urusan pribadi.",
        audioToSpeak = "这是私人事情。",
        options = listOf(
            "Ini adalah urusan pribadi.",
            "Hubungan antarpribadi yang baik membuat orang senang.",
            "Harap menunggu dengan sabar.",
            "Aku sangat menantikan liburan."
        )
    ),

    Exercise(
        id = "u112_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 有名 的 诗人。",
        targetPinyin = "Tā shì yǒumíng de shīrén.",
        targetTranslation = "Dia adalah penyair terkenal.",
        correctAnswer = "Dia adalah penyair terkenal.",
        illustrationRes = 0,
        audioToSpeak = "他是有名的诗人。",
        options = listOf(
            "Dia adalah penyair terkenal.",
            "Sekarang orang-orang semakin memperhatikan kelestarian lingkungan.",
            "Ini adalah urusan pribadi.",
            "Jangan sembarangan menanyakan masalah pribadi orang lain."
        )
    ),

    Exercise(
        id = "u112_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah urusan pribadi.",
        targetHanzi = "这 是 私人 事情。",
        targetPinyin = "Zhè shì sīrén shìqing.",
        wordChips = listOf("这:Zhè", "私人:sīrén", "是:shì", "事情。:shìqing."),
        correctAnswer = "这,是,私人,事情。",
        illustrationRes = 0,
        audioToSpeak = "这是私人事情。"
    ),

    Exercise(
        id = "u112_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah penyair terkenal.",
        targetHanzi = "他 是 有名 的 诗人。",
        targetPinyin = "Tā shì yǒumíng de shīrén.",
        wordChips = listOf("有名:yǒumíng", "他:Tā", "的:de", "是:shì", "诗人。:shīrén."),
        correctAnswer = "他,是,有名,的,诗人。",
        audioToSpeak = "他是有名的诗人。"
    )
)

val bab112Stage7Part2Exercises = listOf(
    Exercise(
        id = "u112_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗人",
        targetPinyin = "shīrén",
        targetTranslation = "Penyair",
        correctAnswer = "Penyair",
        audioToSpeak = "诗人",
        pictureOptions = listOf(
            PictureOption("u112_s7_p2_opt1_1", "Penyair", "", R.drawable.art_weather_rain, true),
            PictureOption("u112_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u112_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u112_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u112_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "私人",
        targetPinyin = "sīrén",
        targetTranslation = "Pribadi / privat",
        correctAnswer = "Pribadi / privat",
        audioToSpeak = "私人",
        pictureOptions = listOf(
            PictureOption("u112_s7_p2_q2_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u112_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u112_s7_p2_q2_pc1_opt1", "Pribadi / privat", "", R.drawable.art_rel_care, true),
            PictureOption("u112_s7_p2_q2_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u112_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s7_p2_m2_1", "私人", "sīrén", "Pribadi / privat"),
            MatchPairItem("u112_s7_p2_m2_2", "诗人", "shīrén", "Penyair")
        )
    ),

    Exercise(
        id = "u112_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penyair",
        sentenceWithBlank = "诗人 (________)",
        targetHanzi = "诗人",
        targetPinyin = "shīrén",
        correctAnswer = "shiren",
        keyboardKeys = listOf("s", "h", "i", "r", "e", "n", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "诗人"
    ),

    Exercise(
        id = "u112_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 随便 问 别人 私人 问题。",
        targetPinyin = "Bùyào suíbiàn wèn biérén sīrén wèntí.",
        targetTranslation = "Jangan sembarangan menanyakan masalah pribadi orang lain.",
        correctAnswer = "Jangan sembarangan menanyakan masalah pribadi orang lain.",
        audioToSpeak = "不要随便问别人私人问题。",
        options = listOf(
            "Jangan sembarangan menanyakan masalah pribadi orang lain.",
            "Harap menunggu dengan sabar.",
            "Aku sangat menantikan liburan.",
            "Semua orang menunggu kereta masuk di pintu."
        )
    ),

    Exercise(
        id = "u112_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这位 诗人 写 了 很多 好诗。",
        targetPinyin = "Zhèwèi shīrén xiě le hěnduō hǎoshī.",
        targetTranslation = "Penyair ini menulis banyak puisi yang bagus.",
        correctAnswer = "Penyair ini menulis banyak puisi yang bagus.",
        illustrationRes = 0,
        audioToSpeak = "这位诗人写了很多好诗。",
        options = listOf(
            "Penyair ini menulis banyak puisi yang bagus.",
            "Ini adalah urusan pribadi.",
            "Dia adalah penyair terkenal.",
            "Jangan sembarangan menanyakan masalah pribadi orang lain."
        )
    ),

    Exercise(
        id = "u112_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan sembarangan menanyakan masalah pribadi orang lain.",
        targetHanzi = "不要 随便 问 别人 私人 问题。",
        targetPinyin = "Bùyào suíbiàn wèn biérén sīrén wèntí.",
        wordChips = listOf("私人:sīrén", "别人:biérén", "问题。:wèntí.", "随便:suíbiàn", "不要:Bùyào", "问:wèn"),
        correctAnswer = "不要,随便,问,别人,私人,问题。",
        illustrationRes = 0,
        audioToSpeak = "不要随便问别人私人问题。"
    ),

    Exercise(
        id = "u112_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penyair ini menulis banyak puisi yang bagus.",
        targetHanzi = "这位 诗人 写 了 很多 好诗。",
        targetPinyin = "Zhèwèi shīrén xiě le hěnduō hǎoshī.",
        wordChips = listOf("这位:Zhèwèi", "了:le", "很多:hěnduō", "诗人:shīrén", "好诗。:hǎoshī.", "写:xiě"),
        correctAnswer = "这位,诗人,写,了,很多,好诗。",
        audioToSpeak = "这位诗人写了很多好诗。"
    )
)
