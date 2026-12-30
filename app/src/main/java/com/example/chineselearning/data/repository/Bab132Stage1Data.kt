package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab132Stage1Part1Exercises = listOf(
    Exercise(
        id = "u132_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在比分是二比一。",
        targetPinyin = "Xiànzài bǐfēn shì èrbǐyī.",
        targetTranslation = "Sekarang skornya dua banding satu.",
        dialogueSpeakerText = "明天举行篮球决赛。",
        dialogueSpeakerPinyin = "Míngtiān jǔxíng lánqiú juésài.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "现在:Xiànzài", "比分:bǐfēn", "二比一。:èrbǐyī."),
        correctAnswer = "现在,比分,是,二比一。",
        audioToSpeak = "现在比分是二比一。"
    ),
    Exercise(
        id = "u132_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天举行篮球决赛。",
        targetPinyin = "Míngtiān jǔxíng lánqiú juésài.",
        targetTranslation = "Besok diadakan final bola basket.",
        dialogueSpeakerText = "现在比分是二比一。",
        dialogueSpeakerPinyin = "Xiànzài bǐfēn shì èrbǐyī.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("明天:Míngtiān", "决赛。:juésài.", "举行:jǔxíng", "篮球:lánqiú"),
        correctAnswer = "明天,举行,篮球,决赛。",
        audioToSpeak = "明天举行篮球决赛。"
    ),
    Exercise(
        id = "u132_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在比分是二比一。",
        targetPinyin = "Xiànzài bǐfēn shì èrbǐyī.",
        targetTranslation = "Sekarang skornya dua banding satu.",
        sentenceWithBlank = "____ 比分 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "二比一。:èrbǐyī.", "是:shì", "比分:bǐfēn"),
        correctAnswer = "现在,二比一。",
        audioToSpeak = "现在比分是二比一。"
    ),
    Exercise(
        id = "u132_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天举行篮球决赛。",
        targetPinyin = "Míngtiān jǔxíng lánqiú juésài.",
        targetTranslation = "Besok diadakan final bola basket.",
        sentenceWithBlank = "____ 举行 篮球 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "决赛。:juésài.", "举行:jǔxíng", "篮球:lánqiú"),
        correctAnswer = "明天,决赛。",
        audioToSpeak = "明天举行篮球决赛。"
    ),
    Exercise(
        id = "u132_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赛场",
        targetPinyin = "sàichǎng",
        targetTranslation = "arena pertandingan",
        correctAnswer = "arena pertandingan",
        audioToSpeak = "赛场",
        pictureOptions = listOf(
            PictureOption("u132_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u132_s1_p1_opt1_1", "arena pertandingan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u132_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u132_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u132_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决赛",
        targetPinyin = "juésài",
        targetTranslation = "babak final",
        correctAnswer = "babak final",
        audioToSpeak = "决赛",
        pictureOptions = listOf(
            PictureOption("u132_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u132_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u132_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u132_s1_p1_opt2_1", "babak final", "", R.drawable.art_target_goal, true)
        )
    ),

    Exercise(
        id = "u132_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比分",
        targetPinyin = "bǐfēn",
        targetTranslation = "skor",
        correctAnswer = "skor",
        audioToSpeak = "比分",
        pictureOptions = listOf(
            PictureOption("u132_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u132_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u132_s1_p1_q3_pc1_opt3", "skor", "", R.drawable.art_time_clock, true),
            PictureOption("u132_s1_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u132_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s1_p1_m3_1", "赛场", "sàichǎng", "arena pertandingan"),
            MatchPairItem("u132_s1_p1_m3_2", "决赛", "juésài", "babak final"),
            MatchPairItem("u132_s1_p1_m3_3", "比分", "bǐfēn", "skor")
        )
    ),

    Exercise(
        id = "u132_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arena pertandingan",
        sentenceWithBlank = "赛场 (________)",
        targetHanzi = "赛场",
        targetPinyin = "sàichǎng",
        correctAnswer = "saichang",
        keyboardKeys = listOf("s", "a", "i", "c", "h", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "赛场"
    ),

    Exercise(
        id = "u132_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "babak final",
        sentenceWithBlank = "决赛 (________)",
        targetHanzi = "决赛",
        targetPinyin = "juésài",
        correctAnswer = "juesai",
        keyboardKeys = listOf("j", "u", "e", "s", "a", "i", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "决赛"
    ),

    Exercise(
        id = "u132_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 比分 是 二比一。",
        targetPinyin = "Xiànzài bǐfēn shì èrbǐyī.",
        targetTranslation = "Sekarang skornya dua banding satu.",
        correctAnswer = "Sekarang skornya dua banding satu.",
        audioToSpeak = "现在比分是二比一。",
        options = listOf(
            "Sekarang skornya dua banding satu.",
            "Dia berhasil meraih juara.",
            "Semua orang merayakan kemenangan ini.",
            "Wasit meniup peluit tanda pertandingan berakhir."
        )
    ),

    Exercise(
        id = "u132_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 举行 篮球 决赛。",
        targetPinyin = "Míngtiān jǔxíng lánqiú juésài.",
        targetTranslation = "Besok diadakan final bola basket.",
        correctAnswer = "Besok diadakan final bola basket.",
        illustrationRes = 0,
        audioToSpeak = "明天举行篮球决赛。",
        options = listOf(
            "Besok diadakan final bola basket.",
            "Wasit meniup peluit tanda pertandingan berakhir.",
            "Setelah berusaha keras, mereka akhirnya meraih juara.",
            "Tim kami menang tipis."
        )
    ),

    Exercise(
        id = "u132_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang skornya dua banding satu.",
        targetHanzi = "现在 比分 是 二比一。",
        targetPinyin = "Xiànzài bǐfēn shì èrbǐyī.",
        wordChips = listOf("是:shì", "现在:Xiànzài", "比分:bǐfēn", "二比一。:èrbǐyī."),
        correctAnswer = "现在,比分,是,二比一。",
        illustrationRes = 0,
        audioToSpeak = "现在比分是二比一。"
    ),

    Exercise(
        id = "u132_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok diadakan final bola basket.",
        targetHanzi = "明天 举行 篮球 决赛。",
        targetPinyin = "Míngtiān jǔxíng lánqiú juésài.",
        wordChips = listOf("明天:Míngtiān", "决赛。:juésài.", "举行:jǔxíng", "篮球:lánqiú"),
        correctAnswer = "明天,举行,篮球,决赛。",
        audioToSpeak = "明天举行篮球决赛。"
    )
)

val bab132Stage1Part2Exercises = listOf(
    Exercise(
        id = "u132_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决赛",
        targetPinyin = "juésài",
        targetTranslation = "babak final",
        correctAnswer = "babak final",
        audioToSpeak = "决赛",
        pictureOptions = listOf(
            PictureOption("u132_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u132_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u132_s1_p2_opt1_1", "babak final", "", R.drawable.art_target_goal, true),
            PictureOption("u132_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u132_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比分",
        targetPinyin = "bǐfēn",
        targetTranslation = "skor",
        correctAnswer = "skor",
        audioToSpeak = "比分",
        pictureOptions = listOf(
            PictureOption("u132_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u132_s1_p2_opt2_1", "skor", "", R.drawable.art_time_clock, true),
            PictureOption("u132_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u132_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u132_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赛场",
        targetPinyin = "sàichǎng",
        targetTranslation = "arena pertandingan",
        correctAnswer = "arena pertandingan",
        audioToSpeak = "赛场",
        pictureOptions = listOf(
            PictureOption("u132_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u132_s1_p2_q3_pc1_opt3", "arena pertandingan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u132_s1_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u132_s1_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u132_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s1_p2_m3_1", "赛场", "sàichǎng", "arena pertandingan"),
            MatchPairItem("u132_s1_p2_m3_2", "决赛", "juésài", "babak final"),
            MatchPairItem("u132_s1_p2_m3_3", "比分", "bǐfēn", "skor")
        )
    ),

    Exercise(
        id = "u132_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "babak final",
        sentenceWithBlank = "决赛 (________)",
        targetHanzi = "决赛",
        targetPinyin = "juésài",
        correctAnswer = "juesai",
        keyboardKeys = listOf("j", "u", "e", "s", "a", "i", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "决赛"
    ),

    Exercise(
        id = "u132_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "skor",
        sentenceWithBlank = "比分 (________)",
        targetHanzi = "比分",
        targetPinyin = "bǐfēn",
        correctAnswer = "bifen",
        keyboardKeys = listOf("b", "i", "f", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "比分"
    ),

    Exercise(
        id = "u132_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "赛场 上的 观众 都 非常 热情。",
        targetPinyin = "Sàichǎng shàngde guānzhòng dōu fēicháng rèqíng.",
        targetTranslation = "Penonton di arena pertandingan sangat antusias.",
        correctAnswer = "Penonton di arena pertandingan sangat antusias.",
        audioToSpeak = "赛场上的观众都非常热情。",
        options = listOf(
            "Penonton di arena pertandingan sangat antusias.",
            "Semua orang merayakan kemenangan ini.",
            "Wasit meniup peluit tanda pertandingan berakhir.",
            "Setelah berusaha keras, mereka akhirnya meraih juara."
        )
    ),

    Exercise(
        id = "u132_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们队 顺利 进入 了 最终 决赛。",
        targetPinyin = "Wǒmenduì shùnlì jìnrù le zuìzhōng juésài.",
        targetTranslation = "Tim kami berhasil masuk ke babak final.",
        correctAnswer = "Tim kami berhasil masuk ke babak final.",
        illustrationRes = 0,
        audioToSpeak = "我们队顺利进入了最终决赛。",
        options = listOf(
            "Tim kami berhasil masuk ke babak final.",
            "Setelah berusaha keras, mereka akhirnya meraih juara.",
            "Tim kami menang tipis.",
            "Dia mengemudi dengan sangat mahir."
        )
    ),

    Exercise(
        id = "u132_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penonton di arena pertandingan sangat antusias.",
        targetHanzi = "赛场 上的 观众 都 非常 热情。",
        targetPinyin = "Sàichǎng shàngde guānzhòng dōu fēicháng rèqíng.",
        wordChips = listOf("赛场:Sàichǎng", "上的:shàngde", "都:dōu", "非常:fēicháng", "观众:guānzhòng", "热情。:rèqíng."),
        correctAnswer = "赛场,上的,观众,都,非常,热情。",
        illustrationRes = 0,
        audioToSpeak = "赛场上的观众都非常热情。"
    ),

    Exercise(
        id = "u132_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami berhasil masuk ke babak final.",
        targetHanzi = "我们队 顺利 进入 了 最终 决赛。",
        targetPinyin = "Wǒmenduì shùnlì jìnrù le zuìzhōng juésài.",
        wordChips = listOf("了:le", "最终:zuìzhōng", "决赛。:juésài.", "进入:jìnrù", "我们队:Wǒmenduì", "顺利:shùnlì"),
        correctAnswer = "我们队,顺利,进入,了,最终,决赛。",
        audioToSpeak = "我们队顺利进入了最终决赛。"
    )
)
