package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage5Part1Exercises = listOf(
    Exercise(
        id = "u147_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这很有必要。",
        targetPinyin = "Zhè hěn yǒu bìyào.",
        targetTranslation = "Ini sangat diperlukan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "这:Zhè", "有:yǒu", "必要。:bìyào."),
        correctAnswer = "这,很,有,必要。",
        audioToSpeak = "这很有必要。"
    ),
    Exercise(
        id = "u147_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天是特殊日子。",
        targetPinyin = "Jīntiān shì tèshū rìzi.",
        targetTranslation = "Hari ini adalah hari istimewa.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("日子。:rìzi.", "是:shì", "特殊:tèshū", "今天:Jīntiān"),
        correctAnswer = "今天,是,特殊,日子。",
        audioToSpeak = "今天是特殊日子。"
    ),
    Exercise(
        id = "u147_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这很有必要。",
        targetPinyin = "Zhè hěn yǒu bìyào.",
        targetTranslation = "Ini sangat diperlukan.",
        sentenceWithBlank = "____ 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "必要。:bìyào.", "很:hěn", "有:yǒu"),
        correctAnswer = "这,必要。",
        audioToSpeak = "这很有必要。"
    ),
    Exercise(
        id = "u147_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天是特殊日子。",
        targetPinyin = "Jīntiān shì tèshū rìzi.",
        targetTranslation = "Hari ini adalah hari istimewa.",
        sentenceWithBlank = "____ 是 特殊 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "日子。:rìzi.", "是:shì", "特殊:tèshū"),
        correctAnswer = "今天,日子。",
        audioToSpeak = "今天是特殊日子。"
    ),
    Exercise(
        id = "u147_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必要",
        targetPinyin = "bìyào",
        targetTranslation = "Diperlukan / perlu",
        correctAnswer = "Diperlukan / perlu",
        audioToSpeak = "必要",
        pictureOptions = listOf(
            PictureOption("u147_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u147_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u147_s5_p1_opt1_1", "Diperlukan / perlu", "", R.drawable.art_med_headache, true),
            PictureOption("u147_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u147_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有益",
        targetPinyin = "yǒuyì",
        targetTranslation = "Bermanfaat",
        correctAnswer = "Bermanfaat",
        audioToSpeak = "有益",
        pictureOptions = listOf(
            PictureOption("u147_s5_p1_opt2_1", "Bermanfaat", "", R.drawable.art_calendar_clock, true),
            PictureOption("u147_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u147_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u147_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特殊",
        targetPinyin = "tèshū",
        targetTranslation = "Khusus / istimewa",
        correctAnswer = "Khusus / istimewa",
        audioToSpeak = "特殊",
        pictureOptions = listOf(
            PictureOption("u147_s5_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u147_s5_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u147_s5_p1_q3_pc1_opt2", "Khusus / istimewa", "", R.drawable.art_med_healthy, true),
            PictureOption("u147_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u147_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s5_p1_m3_1", "必要", "bìyào", "Diperlukan / perlu"),
            MatchPairItem("u147_s5_p1_m3_2", "有益", "yǒuyì", "Bermanfaat"),
            MatchPairItem("u147_s5_p1_m3_3", "特殊", "tèshū", "Khusus / istimewa")
        )
    ),

    Exercise(
        id = "u147_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Diperlukan / perlu",
        sentenceWithBlank = "必要 (________)",
        targetHanzi = "必要",
        targetPinyin = "bìyào",
        correctAnswer = "biyao",
        keyboardKeys = listOf("b", "i", "y", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "必要"
    ),

    Exercise(
        id = "u147_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bermanfaat",
        sentenceWithBlank = "有益 (________)",
        targetHanzi = "有益",
        targetPinyin = "yǒuyì",
        correctAnswer = "youyi",
        keyboardKeys = listOf("y", "o", "u", "i", "a", "e", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "有益"
    ),

    Exercise(
        id = "u147_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 很 有 必要。",
        targetPinyin = "Zhè hěn yǒu bìyào.",
        targetTranslation = "Ini sangat diperlukan.",
        correctAnswer = "Ini sangat diperlukan.",
        audioToSpeak = "这很有必要。",
        options = listOf(
            "Ini sangat diperlukan.",
            "Buket bunga ini mewakili ketulusan saya.",
            "Struktur artikelnya sangat jelas.",
            "Tolong buat catatan dengan baik."
        )
    ),

    Exercise(
        id = "u147_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 是 特殊 日子。",
        targetPinyin = "Jīntiān shì tèshū rìzi.",
        targetTranslation = "Hari ini adalah hari istimewa.",
        correctAnswer = "Hari ini adalah hari istimewa.",
        illustrationRes = 0,
        audioToSpeak = "今天是特殊日子。",
        options = listOf(
            "Hari ini adalah hari istimewa.",
            "Banyak membaca sangat bermanfaat bagi kita.",
            "Tidak perlu khawatir soal hal ini.",
            "Kami baru saja tiba di Beijing."
        )
    ),

    Exercise(
        id = "u147_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini sangat diperlukan.",
        targetHanzi = "这 很 有 必要。",
        targetPinyin = "Zhè hěn yǒu bìyào.",
        wordChips = listOf("很:hěn", "这:Zhè", "有:yǒu", "必要。:bìyào."),
        correctAnswer = "这,很,有,必要。",
        illustrationRes = 0,
        audioToSpeak = "这很有必要。"
    ),

    Exercise(
        id = "u147_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini adalah hari istimewa.",
        targetHanzi = "今天 是 特殊 日子。",
        targetPinyin = "Jīntiān shì tèshū rìzi.",
        wordChips = listOf("日子。:rìzi.", "是:shì", "特殊:tèshū", "今天:Jīntiān"),
        correctAnswer = "今天,是,特殊,日子。",
        audioToSpeak = "今天是特殊日子。"
    )
)

val bab147Stage5Part2Exercises = listOf(
    Exercise(
        id = "u147_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有益",
        targetPinyin = "yǒuyì",
        targetTranslation = "Bermanfaat",
        correctAnswer = "Bermanfaat",
        audioToSpeak = "有益",
        pictureOptions = listOf(
            PictureOption("u147_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u147_s5_p2_opt1_1", "Bermanfaat", "", R.drawable.art_rel_couple, true),
            PictureOption("u147_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u147_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特殊",
        targetPinyin = "tèshū",
        targetTranslation = "Khusus / istimewa",
        correctAnswer = "Khusus / istimewa",
        audioToSpeak = "特殊",
        pictureOptions = listOf(
            PictureOption("u147_s5_p2_opt2_1", "Khusus / istimewa", "", R.drawable.art_med_healthy, true),
            PictureOption("u147_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u147_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u147_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u147_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必要",
        targetPinyin = "bìyào",
        targetTranslation = "Diperlukan / perlu",
        correctAnswer = "Diperlukan / perlu",
        audioToSpeak = "必要",
        pictureOptions = listOf(
            PictureOption("u147_s5_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u147_s5_p2_q3_pc1_opt3", "Diperlukan / perlu", "", R.drawable.art_med_headache, true),
            PictureOption("u147_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u147_s5_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u147_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s5_p2_m3_1", "必要", "bìyào", "Diperlukan / perlu"),
            MatchPairItem("u147_s5_p2_m3_2", "有益", "yǒuyì", "Bermanfaat"),
            MatchPairItem("u147_s5_p2_m3_3", "特殊", "tèshū", "Khusus / istimewa")
        )
    ),

    Exercise(
        id = "u147_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bermanfaat",
        sentenceWithBlank = "有益 (________)",
        targetHanzi = "有益",
        targetPinyin = "yǒuyì",
        correctAnswer = "youyi",
        keyboardKeys = listOf("y", "o", "u", "i", "a", "e", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "有益"
    ),

    Exercise(
        id = "u147_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Khusus / istimewa",
        sentenceWithBlank = "特殊 (________)",
        targetHanzi = "特殊",
        targetPinyin = "tèshū",
        correctAnswer = "teshu",
        keyboardKeys = listOf("t", "e", "s", "h", "u", "a", "i", "o", "n", "g", "l", "m"),
        audioToSpeak = "特殊"
    ),

    Exercise(
        id = "u147_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 读书 对 我们 很 有益。",
        targetPinyin = "Duō dúshū duì wǒmen hěn yǒuyì.",
        targetTranslation = "Banyak membaca sangat bermanfaat bagi kita.",
        correctAnswer = "Banyak membaca sangat bermanfaat bagi kita.",
        audioToSpeak = "多读书对我们很有益。",
        options = listOf(
            "Banyak membaca sangat bermanfaat bagi kita.",
            "Struktur artikelnya sangat jelas.",
            "Tolong buat catatan dengan baik.",
            "Beberapa bagian ini membentuk kesatuan."
        )
    ),

    Exercise(
        id = "u147_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "没有 必要 为 这事 担心。",
        targetPinyin = "Méiyǒu bìyào wèi zhèshì dānxīn.",
        targetTranslation = "Tidak perlu khawatir soal hal ini.",
        correctAnswer = "Tidak perlu khawatir soal hal ini.",
        illustrationRes = 0,
        audioToSpeak = "没有必要为这事担心。",
        options = listOf(
            "Tidak perlu khawatir soal hal ini.",
            "Banyak membaca sangat bermanfaat bagi kita.",
            "Kami baru saja tiba di Beijing.",
            "Terlambat sebentar tidak masalah."
        )
    ),

    Exercise(
        id = "u147_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak membaca sangat bermanfaat bagi kita.",
        targetHanzi = "多 读书 对 我们 很 有益。",
        targetPinyin = "Duō dúshū duì wǒmen hěn yǒuyì.",
        wordChips = listOf("读书:dúshū", "我们:wǒmen", "对:duì", "多:Duō", "很:hěn", "有益。:yǒuyì."),
        correctAnswer = "多,读书,对,我们,很,有益。",
        illustrationRes = 0,
        audioToSpeak = "多读书对我们很有益。"
    ),

    Exercise(
        id = "u147_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak perlu khawatir soal hal ini.",
        targetHanzi = "没有 必要 为 这事 担心。",
        targetPinyin = "Méiyǒu bìyào wèi zhèshì dānxīn.",
        wordChips = listOf("这事:zhèshì", "必要:bìyào", "没有:Méiyǒu", "为:wèi", "担心。:dānxīn."),
        correctAnswer = "没有,必要,为,这事,担心。",
        audioToSpeak = "没有必要为这事担心。"
    )
)
