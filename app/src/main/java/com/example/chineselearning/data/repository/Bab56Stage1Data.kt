package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage1Part1Exercises = listOf(
    Exercise(
        id = "u56_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱情",
        targetPinyin = "àiqíng",
        targetTranslation = "Cinta",
        correctAnswer = "Cinta",
        audioToSpeak = "爱情",
        pictureOptions = listOf(
            PictureOption("u56_s1_p1_opt1_1", "Cinta", "", R.drawable.art_edu_classroom, true),
            PictureOption("u56_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u56_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u56_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u56_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱心",
        targetPinyin = "àixīn",
        targetTranslation = "Kasih sayang",
        correctAnswer = "Kasih sayang",
        audioToSpeak = "爱心",
        pictureOptions = listOf(
            PictureOption("u56_s1_p1_opt2_1", "Kasih sayang", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u56_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u56_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u56_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u56_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s1_p1_m3_1", "爱情", "àiqíng", "Cinta"),
            MatchPairItem("u56_s1_p1_m3_2", "爱心", "àixīn", "Kasih sayang"),
            MatchPairItem("u56_s1_p1_m3_3", "幸福", "xìngfú", "Bahagia")
        )
    ),

    Exercise(
        id = "u56_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cinta",
        sentenceWithBlank = "爱情 (________)",
        targetHanzi = "爱情",
        targetPinyin = "àiqíng",
        correctAnswer = "aiqing",
        keyboardKeys = listOf("a", "i", "q", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "爱情"
    ),

    Exercise(
        id = "u56_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kasih sayang",
        sentenceWithBlank = "爱心 (________)",
        targetHanzi = "爱心",
        targetPinyin = "àixīn",
        correctAnswer = "aixin",
        keyboardKeys = listOf("a", "i", "x", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "爱心"
    ),

    Exercise(
        id = "u56_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 很 幸福。",
        targetPinyin = "Wǒmen hěn xìngfú.",
        targetTranslation = "Kami sangat bahagia.",
        correctAnswer = "Kami sangat bahagia.",
        audioToSpeak = "我们很幸福。",
        options = listOf(
            "Kami sangat bahagia.",
            "Saya menyayangi ayah.",
            "Mereka adalah ayah dan putra.",
            "Ayah dan putri ini sangat senang."
        )
    ),

    Exercise(
        id = "u56_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 有 爱心。",
        targetPinyin = "Tā yǒu àixīn.",
        targetTranslation = "Dia penuh kasih sayang.",
        correctAnswer = "Dia penuh kasih sayang.",
        illustrationRes = 0,
        audioToSpeak = "她有爱心。",
        options = listOf(
            "Dia penuh kasih sayang.",
            "Ayah dan putri ini sangat senang.",
            "Ayah setiap hari menemani putranya mengobrol.",
            "Ibu sangat sibuk."
        )
    ),

    Exercise(
        id = "u56_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sangat bahagia.",
        targetHanzi = "我们 很 幸福。",
        targetPinyin = "Wǒmen hěn xìngfú.",
        wordChips = listOf("我们:Wǒmen", "很:hěn", "幸福。:xìngfú."),
        correctAnswer = "我们,很,幸福。",
        illustrationRes = 0,
        audioToSpeak = "我们很幸福。"
    ),

    Exercise(
        id = "u56_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia penuh kasih sayang.",
        targetHanzi = "她 有 爱心。",
        targetPinyin = "Tā yǒu àixīn.",
        wordChips = listOf("她:Tā", "有:yǒu", "爱心。:àixīn."),
        correctAnswer = "她,有,爱心。",
        audioToSpeak = "她有爱心。"
    )
)

val bab56Stage1Part2Exercises = listOf(
    Exercise(
        id = "u56_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱心",
        targetPinyin = "àixīn",
        targetTranslation = "Kasih sayang",
        correctAnswer = "Kasih sayang",
        audioToSpeak = "爱心",
        pictureOptions = listOf(
            PictureOption("u56_s1_p2_opt1_1", "Kasih sayang", "", R.drawable.art_digi_internet, true),
            PictureOption("u56_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u56_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u56_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u56_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幸福",
        targetPinyin = "xìngfú",
        targetTranslation = "Bahagia",
        correctAnswer = "Bahagia",
        audioToSpeak = "幸福",
        pictureOptions = listOf(
            PictureOption("u56_s1_p2_opt2_1", "Bahagia", "", R.drawable.art_digi_camera, true),
            PictureOption("u56_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u56_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u56_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u56_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s1_p2_m3_1", "爱情", "àiqíng", "Cinta"),
            MatchPairItem("u56_s1_p2_m3_2", "爱心", "àixīn", "Kasih sayang"),
            MatchPairItem("u56_s1_p2_m3_3", "幸福", "xìngfú", "Bahagia")
        )
    ),

    Exercise(
        id = "u56_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kasih sayang",
        sentenceWithBlank = "爱心 (________)",
        targetHanzi = "爱心",
        targetPinyin = "àixīn",
        correctAnswer = "aixin",
        keyboardKeys = listOf("a", "i", "x", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "爱心"
    ),

    Exercise(
        id = "u56_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahagia",
        sentenceWithBlank = "幸福 (________)",
        targetHanzi = "幸福",
        targetPinyin = "xìngfú",
        correctAnswer = "xingfu",
        keyboardKeys = listOf("x", "i", "n", "g", "f", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "幸福"
    ),

    Exercise(
        id = "u56_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 的 爱情 很 好。",
        targetPinyin = "Tāmen de àiqíng hěn hǎo.",
        targetTranslation = "Cinta mereka sangat indah.",
        correctAnswer = "Cinta mereka sangat indah.",
        audioToSpeak = "他们的爱情很好。",
        options = listOf(
            "Cinta mereka sangat indah.",
            "Mereka adalah ayah dan putra.",
            "Ayah dan putri ini sangat senang.",
            "Ayah setiap hari menemani putranya mengobrol."
        )
    ),

    Exercise(
        id = "u56_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 爱心 的 人 很 幸福。",
        targetPinyin = "Yǒu àixīn de rén hěn xìngfú.",
        targetTranslation = "Orang yang penuh kasih sayang sangat bahagia.",
        correctAnswer = "Orang yang penuh kasih sayang sangat bahagia.",
        illustrationRes = 0,
        audioToSpeak = "有爱心的人很幸福。",
        options = listOf(
            "Orang yang penuh kasih sayang sangat bahagia.",
            "Ayah setiap hari menemani putranya mengobrol.",
            "Ibu sangat sibuk.",
            "Mereka adalah ibu dan putri."
        )
    ),

    Exercise(
        id = "u56_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cinta mereka sangat indah.",
        targetHanzi = "他们 的 爱情 很 好。",
        targetPinyin = "Tāmen de àiqíng hěn hǎo.",
        wordChips = listOf("他们:Tāmen", "的:de", "爱情:àiqíng", "很:hěn", "好。:hǎo."),
        correctAnswer = "他们,的,爱情,很,好。",
        illustrationRes = 0,
        audioToSpeak = "他们的爱情很好。"
    ),

    Exercise(
        id = "u56_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang yang penuh kasih sayang sangat bahagia.",
        targetHanzi = "有 爱心 的 人 很 幸福。",
        targetPinyin = "Yǒu àixīn de rén hěn xìngfú.",
        wordChips = listOf("有:Yǒu", "爱心:àixīn", "的:de", "人:rén", "很:hěn", "幸福。:xìngfú."),
        correctAnswer = "有,爱心,的,人,很,幸福。",
        audioToSpeak = "有爱心的人很幸福。"
    )
)
