package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab107Stage2Part1Exercises = listOf(
    Exercise(
        id = "u107_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天很温暖。",
        targetPinyin = "Chūntiān hěn wēnnuǎn.",
        targetTranslation = "Musim semi sangat hangat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("春天:Chūntiān", "温暖。:wēnnuǎn.", "很:hěn"),
        correctAnswer = "春天,很,温暖。",
        audioToSpeak = "春天很温暖。"
    ),
    Exercise(
        id = "u107_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是热心人。",
        targetPinyin = "Tā shì rèxīn rén.",
        targetTranslation = "Dia orang yang suka menolong.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("人。:rén.", "他:Tā", "是:shì", "热心:rèxīn"),
        correctAnswer = "他,是,热心,人。",
        audioToSpeak = "他是热心人。"
    ),
    Exercise(
        id = "u107_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天很温暖。",
        targetPinyin = "Chūntiān hěn wēnnuǎn.",
        targetTranslation = "Musim semi sangat hangat.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "温暖。:wēnnuǎn.", "很:hěn", "人。:rén."),
        correctAnswer = "春天,温暖。",
        audioToSpeak = "春天很温暖。"
    ),
    Exercise(
        id = "u107_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是热心人。",
        targetPinyin = "Tā shì rèxīn rén.",
        targetTranslation = "Dia orang yang suka menolong.",
        sentenceWithBlank = "____ 是 热心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "人。:rén.", "是:shì", "热心:rèxīn"),
        correctAnswer = "他,人。",
        audioToSpeak = "他是热心人。"
    ),
    Exercise(
        id = "u107_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温暖",
        targetPinyin = "wēnnuǎn",
        targetTranslation = "Hangat / menghangatkan",
        correctAnswer = "Hangat / menghangatkan",
        audioToSpeak = "温暖",
        pictureOptions = listOf(
            PictureOption("u107_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u107_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u107_s2_p1_opt1_1", "Hangat / menghangatkan", "", R.drawable.art_cloth_coat, true),
            PictureOption("u107_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u107_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热烈",
        targetPinyin = "rèliè",
        targetTranslation = "Meriah / antusias",
        correctAnswer = "Meriah / antusias",
        audioToSpeak = "热烈",
        pictureOptions = listOf(
            PictureOption("u107_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u107_s2_p1_opt2_1", "Meriah / antusias", "", R.drawable.art_weather_hot, true),
            PictureOption("u107_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u107_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u107_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热心",
        targetPinyin = "rèxīn",
        targetTranslation = "Ramah / suka menolong",
        correctAnswer = "Ramah / suka menolong",
        audioToSpeak = "热心",
        pictureOptions = listOf(
            PictureOption("u107_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u107_s2_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u107_s2_p1_q3_pc1_opt1", "Ramah / suka menolong", "", R.drawable.art_weather_hot, true),
            PictureOption("u107_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u107_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s2_p1_m3_1", "温暖", "wēnnuǎn", "Hangat / menghangatkan"),
            MatchPairItem("u107_s2_p1_m3_2", "热烈", "rèliè", "Meriah / antusias"),
            MatchPairItem("u107_s2_p1_m3_3", "热心", "rèxīn", "Ramah / suka menolong")
        )
    ),

    Exercise(
        id = "u107_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hangat / menghangatkan",
        sentenceWithBlank = "温暖 (________)",
        targetHanzi = "温暖",
        targetPinyin = "wēnnuǎn",
        correctAnswer = "wennuan",
        keyboardKeys = listOf("w", "e", "n", "u", "a", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "温暖"
    ),

    Exercise(
        id = "u107_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meriah / antusias",
        sentenceWithBlank = "热烈 (________)",
        targetHanzi = "热烈",
        targetPinyin = "rèliè",
        correctAnswer = "relie",
        keyboardKeys = listOf("r", "e", "l", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "热烈"
    ),

    Exercise(
        id = "u107_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 很 温暖。",
        targetPinyin = "Chūntiān hěn wēnnuǎn.",
        targetTranslation = "Musim semi sangat hangat.",
        correctAnswer = "Musim semi sangat hangat.",
        audioToSpeak = "春天很温暖。",
        options = listOf(
            "Musim semi sangat hangat.",
            "Semua orang menyambut teman sekelas baru dengan meriah.",
            "Orang-orang di sini semuanya sangat ramah.",
            "Dia sangat optimis."
        )
    ),

    Exercise(
        id = "u107_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 热心 人。",
        targetPinyin = "Tā shì rèxīn rén.",
        targetTranslation = "Dia orang yang suka menolong.",
        correctAnswer = "Dia orang yang suka menolong.",
        illustrationRes = 0,
        audioToSpeak = "他是热心人。",
        options = listOf(
            "Dia orang yang suka menolong.",
            "Pandangan ini sangat objektif.",
            "Pemikiran ini agak terlalu subjektif.",
            "Kita harus menghadapi hidup dengan optimis."
        )
    ),

    Exercise(
        id = "u107_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi sangat hangat.",
        targetHanzi = "春天 很 温暖。",
        targetPinyin = "Chūntiān hěn wēnnuǎn.",
        wordChips = listOf("春天:Chūntiān", "温暖。:wēnnuǎn.", "很:hěn"),
        correctAnswer = "春天,很,温暖。",
        illustrationRes = 0,
        audioToSpeak = "春天很温暖。"
    ),

    Exercise(
        id = "u107_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia orang yang suka menolong.",
        targetHanzi = "他 是 热心 人。",
        targetPinyin = "Tā shì rèxīn rén.",
        wordChips = listOf("人。:rén.", "他:Tā", "是:shì", "热心:rèxīn"),
        correctAnswer = "他,是,热心,人。",
        audioToSpeak = "他是热心人。"
    )
)

val bab107Stage2Part2Exercises = listOf(
    Exercise(
        id = "u107_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热烈",
        targetPinyin = "rèliè",
        targetTranslation = "Meriah / antusias",
        correctAnswer = "Meriah / antusias",
        audioToSpeak = "热烈",
        pictureOptions = listOf(
            PictureOption("u107_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u107_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u107_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u107_s2_p2_opt1_1", "Meriah / antusias", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u107_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热心",
        targetPinyin = "rèxīn",
        targetTranslation = "Ramah / suka menolong",
        correctAnswer = "Ramah / suka menolong",
        audioToSpeak = "热心",
        pictureOptions = listOf(
            PictureOption("u107_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u107_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u107_s2_p2_opt2_1", "Ramah / suka menolong", "", R.drawable.art_weather_hot, true),
            PictureOption("u107_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u107_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温暖",
        targetPinyin = "wēnnuǎn",
        targetTranslation = "Hangat / menghangatkan",
        correctAnswer = "Hangat / menghangatkan",
        audioToSpeak = "温暖",
        pictureOptions = listOf(
            PictureOption("u107_s2_p2_q3_pc1_opt1", "Hangat / menghangatkan", "", R.drawable.art_cloth_coat, true),
            PictureOption("u107_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u107_s2_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u107_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u107_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s2_p2_m3_1", "温暖", "wēnnuǎn", "Hangat / menghangatkan"),
            MatchPairItem("u107_s2_p2_m3_2", "热烈", "rèliè", "Meriah / antusias"),
            MatchPairItem("u107_s2_p2_m3_3", "热心", "rèxīn", "Ramah / suka menolong")
        )
    ),

    Exercise(
        id = "u107_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meriah / antusias",
        sentenceWithBlank = "热烈 (________)",
        targetHanzi = "热烈",
        targetPinyin = "rèliè",
        correctAnswer = "relie",
        keyboardKeys = listOf("r", "e", "l", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "热烈"
    ),

    Exercise(
        id = "u107_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ramah / suka menolong",
        sentenceWithBlank = "热心 (________)",
        targetHanzi = "热心",
        targetPinyin = "rèxīn",
        correctAnswer = "rexin",
        keyboardKeys = listOf("r", "e", "x", "i", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "热心"
    ),

    Exercise(
        id = "u107_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 热烈 欢迎 新 同学。",
        targetPinyin = "Dàjiā rèliè huānyíng xīn tóngxué.",
        targetTranslation = "Semua orang menyambut teman sekelas baru dengan meriah.",
        correctAnswer = "Semua orang menyambut teman sekelas baru dengan meriah.",
        audioToSpeak = "大家热烈欢迎新同学。",
        options = listOf(
            "Semua orang menyambut teman sekelas baru dengan meriah.",
            "Orang-orang di sini semuanya sangat ramah.",
            "Dia sangat optimis.",
            "Pandangan ini sangat objektif."
        )
    ),

    Exercise(
        id = "u107_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 的 人 都 非常 热心。",
        targetPinyin = "Zhèlǐ de rén dōu fēicháng rèxīn.",
        targetTranslation = "Orang-orang di sini semuanya sangat ramah.",
        correctAnswer = "Orang-orang di sini semuanya sangat ramah.",
        illustrationRes = 0,
        audioToSpeak = "这里的人都非常热心。",
        options = listOf(
            "Orang-orang di sini semuanya sangat ramah.",
            "Pemikiran ini agak terlalu subjektif.",
            "Kita harus menghadapi hidup dengan optimis.",
            "Dia sangat peka."
        )
    ),

    Exercise(
        id = "u107_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang menyambut teman sekelas baru dengan meriah.",
        targetHanzi = "大家 热烈 欢迎 新 同学。",
        targetPinyin = "Dàjiā rèliè huānyíng xīn tóngxué.",
        wordChips = listOf("大家:Dàjiā", "热烈:rèliè", "欢迎:huānyíng", "同学。:tóngxué.", "新:xīn"),
        correctAnswer = "大家,热烈,欢迎,新,同学。",
        illustrationRes = 0,
        audioToSpeak = "大家热烈欢迎新同学。"
    ),

    Exercise(
        id = "u107_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang-orang di sini semuanya sangat ramah.",
        targetHanzi = "这里 的 人 都 非常 热心。",
        targetPinyin = "Zhèlǐ de rén dōu fēicháng rèxīn.",
        wordChips = listOf("非常:fēicháng", "热心。:rèxīn.", "都:dōu", "的:de", "人:rén", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,人,都,非常,热心。",
        audioToSpeak = "这里的人都非常热心。"
    )
)
