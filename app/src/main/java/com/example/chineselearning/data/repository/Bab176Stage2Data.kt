package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage2Part1Exercises = listOf(
    Exercise(
        id = "u176_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "此时外面正在下雨。",
        targetPinyin = "Cǐshí wàimiàn zhèngzài xiàyǔ.",
        targetTranslation = "Saat ini di luar sedang turun hujan.",
        dialogueSpeakerText = "近期天气很冷。",
        dialogueSpeakerPinyin = "Jìnqī tiānqì hěn lěng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("此时:Cǐshí", "下雨。:xiàyǔ.", "外面:wàimiàn", "正在:zhèngzài"),
        correctAnswer = "此时,外面,正在,下雨。",
        audioToSpeak = "此时外面正在下雨。"
    ),
    Exercise(
        id = "u176_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "近期天气很冷。",
        targetPinyin = "Jìnqī tiānqì hěn lěng.",
        targetTranslation = "Belakangan ini cuaca sangat dingin.",
        dialogueSpeakerText = "此时外面正在下雨。",
        dialogueSpeakerPinyin = "Cǐshí wàimiàn zhèngzài xiàyǔ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "天气:tiānqì", "冷。:lěng.", "近期:Jìnqī"),
        correctAnswer = "近期,天气,很,冷。",
        audioToSpeak = "近期天气很冷。"
    ),
    Exercise(
        id = "u176_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "此时外面正在下雨。",
        targetPinyin = "Cǐshí wàimiàn zhèngzài xiàyǔ.",
        targetTranslation = "Saat ini di luar sedang turun hujan.",
        sentenceWithBlank = "____ 外面 正在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("此时:Cǐshí", "下雨。:xiàyǔ.", "外面:wàimiàn", "正在:zhèngzài"),
        correctAnswer = "此时,下雨。",
        audioToSpeak = "此时外面正在下雨。"
    ),
    Exercise(
        id = "u176_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "近期天气很冷。",
        targetPinyin = "Jìnqī tiānqì hěn lěng.",
        targetTranslation = "Belakangan ini cuaca sangat dingin.",
        sentenceWithBlank = "____ 天气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("近期:Jìnqī", "冷。:lěng.", "很:hěn", "天气:tiānqì"),
        correctAnswer = "近期,冷。",
        audioToSpeak = "近期天气很冷。"
    ),
    Exercise(
        id = "u176_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此时",
        targetPinyin = "cǐshí",
        targetTranslation = "saat ini, pada saat ini",
        correctAnswer = "saat ini, pada saat ini",
        audioToSpeak = "此时",
        pictureOptions = listOf(
            PictureOption("u176_s2_p1_opt1_1", "saat ini, pada saat ini", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u176_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u176_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u176_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此后",
        targetPinyin = "cǐhòu",
        targetTranslation = "setelah ini, sejak saat itu",
        correctAnswer = "setelah ini, sejak saat itu",
        audioToSpeak = "此后",
        pictureOptions = listOf(
            PictureOption("u176_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u176_s2_p1_opt2_1", "setelah ini, sejak saat itu", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u176_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u176_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近期",
        targetPinyin = "jìnqī",
        targetTranslation = "belakangan ini",
        correctAnswer = "belakangan ini",
        audioToSpeak = "近期",
        pictureOptions = listOf(
            PictureOption("u176_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u176_s2_p1_q3_pc1_opt2", "belakangan ini", "", R.drawable.art_cal_today, true),
            PictureOption("u176_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u176_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u176_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s2_p1_m3_1", "此时", "cǐshí", "saat ini, pada saat ini"),
            MatchPairItem("u176_s2_p1_m3_2", "此后", "cǐhòu", "setelah ini, sejak saat itu"),
            MatchPairItem("u176_s2_p1_m3_3", "近期", "jìnqī", "belakangan ini")
        )
    ),

    Exercise(
        id = "u176_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat ini, pada saat ini",
        sentenceWithBlank = "此时 (________)",
        targetHanzi = "此时",
        targetPinyin = "cǐshí",
        correctAnswer = "cishi",
        keyboardKeys = listOf("c", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "此时"
    ),

    Exercise(
        id = "u176_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah ini, sejak saat itu",
        sentenceWithBlank = "此后 (________)",
        targetHanzi = "此后",
        targetPinyin = "cǐhòu",
        correctAnswer = "cihou",
        keyboardKeys = listOf("c", "i", "h", "o", "u", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "此后"
    ),

    Exercise(
        id = "u176_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "此时 外面 正在 下雨。",
        targetPinyin = "Cǐshí wàimiàn zhèngzài xiàyǔ.",
        targetTranslation = "Saat ini di luar sedang turun hujan.",
        correctAnswer = "Saat ini di luar sedang turun hujan.",
        audioToSpeak = "此时外面正在下雨。",
        options = listOf(
            "Saat ini di luar sedang turun hujan.",
            "Setelah itu, ia pergi berlari setiap hari.",
            "Belakangan ini kami memiliki sebuah rencana baru.",
            "Sekarang adalah zaman baru."
        )
    ),

    Exercise(
        id = "u176_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "近期 天气 很 冷。",
        targetPinyin = "Jìnqī tiānqì hěn lěng.",
        targetTranslation = "Belakangan ini cuaca sangat dingin.",
        correctAnswer = "Belakangan ini cuaca sangat dingin.",
        illustrationRes = 0,
        audioToSpeak = "近期天气很冷。",
        options = listOf(
            "Belakangan ini cuaca sangat dingin.",
            "Ia tinggal di Beijing dalam jangka panjang.",
            "Pada masa itu semua orang sangat giat berusaha.",
            "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus."
        )
    ),

    Exercise(
        id = "u176_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat ini di luar sedang turun hujan.",
        targetHanzi = "此时 外面 正在 下雨。",
        targetPinyin = "Cǐshí wàimiàn zhèngzài xiàyǔ.",
        wordChips = listOf("此时:Cǐshí", "下雨。:xiàyǔ.", "外面:wàimiàn", "正在:zhèngzài"),
        correctAnswer = "此时,外面,正在,下雨。",
        illustrationRes = 0,
        audioToSpeak = "此时外面正在下雨。"
    ),

    Exercise(
        id = "u176_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belakangan ini cuaca sangat dingin.",
        targetHanzi = "近期 天气 很 冷。",
        targetPinyin = "Jìnqī tiānqì hěn lěng.",
        wordChips = listOf("很:hěn", "天气:tiānqì", "冷。:lěng.", "近期:Jìnqī"),
        correctAnswer = "近期,天气,很,冷。",
        audioToSpeak = "近期天气很冷。"
    )
)

val bab176Stage2Part2Exercises = listOf(
    Exercise(
        id = "u176_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此后",
        targetPinyin = "cǐhòu",
        targetTranslation = "setelah ini, sejak saat itu",
        correctAnswer = "setelah ini, sejak saat itu",
        audioToSpeak = "此后",
        pictureOptions = listOf(
            PictureOption("u176_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u176_s2_p2_opt1_1", "setelah ini, sejak saat itu", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u176_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u176_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u176_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近期",
        targetPinyin = "jìnqī",
        targetTranslation = "belakangan ini",
        correctAnswer = "belakangan ini",
        audioToSpeak = "近期",
        pictureOptions = listOf(
            PictureOption("u176_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u176_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u176_s2_p2_opt2_1", "belakangan ini", "", R.drawable.art_cal_today, true),
            PictureOption("u176_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u176_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此时",
        targetPinyin = "cǐshí",
        targetTranslation = "saat ini, pada saat ini",
        correctAnswer = "saat ini, pada saat ini",
        audioToSpeak = "此时",
        pictureOptions = listOf(
            PictureOption("u176_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u176_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u176_s2_p2_q3_pc1_opt3", "saat ini, pada saat ini", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u176_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s2_p2_m3_1", "此时", "cǐshí", "saat ini, pada saat ini"),
            MatchPairItem("u176_s2_p2_m3_2", "此后", "cǐhòu", "setelah ini, sejak saat itu"),
            MatchPairItem("u176_s2_p2_m3_3", "近期", "jìnqī", "belakangan ini")
        )
    ),

    Exercise(
        id = "u176_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah ini, sejak saat itu",
        sentenceWithBlank = "此后 (________)",
        targetHanzi = "此后",
        targetPinyin = "cǐhòu",
        correctAnswer = "cihou",
        keyboardKeys = listOf("c", "i", "h", "o", "u", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "此后"
    ),

    Exercise(
        id = "u176_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belakangan ini",
        sentenceWithBlank = "近期 (________)",
        targetHanzi = "近期",
        targetPinyin = "jìnqī",
        correctAnswer = "jinqi",
        keyboardKeys = listOf("j", "i", "n", "q", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近期"
    ),

    Exercise(
        id = "u176_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "此后 他 每天 都 去 跑步。",
        targetPinyin = "Cǐhòu tā měitiān dōu qù pǎobù.",
        targetTranslation = "Setelah itu, ia pergi berlari setiap hari.",
        correctAnswer = "Setelah itu, ia pergi berlari setiap hari.",
        audioToSpeak = "此后他每天都去跑步。",
        options = listOf(
            "Setelah itu, ia pergi berlari setiap hari.",
            "Belakangan ini kami memiliki sebuah rencana baru.",
            "Sekarang adalah zaman baru.",
            "Ia tinggal di Beijing dalam jangka panjang."
        )
    ),

    Exercise(
        id = "u176_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 近期 有 一个 新 计划。",
        targetPinyin = "Wǒmen jìnqī yǒu yīgè xīn jìhuà.",
        targetTranslation = "Belakangan ini kami memiliki sebuah rencana baru.",
        correctAnswer = "Belakangan ini kami memiliki sebuah rencana baru.",
        illustrationRes = 0,
        audioToSpeak = "我们近期有一个新计划。",
        options = listOf(
            "Belakangan ini kami memiliki sebuah rencana baru.",
            "Pada masa itu semua orang sangat giat berusaha.",
            "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus.",
            "Selama perjalanan saya sangat senang."
        )
    ),

    Exercise(
        id = "u176_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah itu, ia pergi berlari setiap hari.",
        targetHanzi = "此后 他 每天 都 去 跑步。",
        targetPinyin = "Cǐhòu tā měitiān dōu qù pǎobù.",
        wordChips = listOf("他:tā", "去:qù", "每天:měitiān", "都:dōu", "跑步。:pǎobù.", "此后:Cǐhòu"),
        correctAnswer = "此后,他,每天,都,去,跑步。",
        illustrationRes = 0,
        audioToSpeak = "此后他每天都去跑步。"
    ),

    Exercise(
        id = "u176_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belakangan ini kami memiliki sebuah rencana baru.",
        targetHanzi = "我们 近期 有 一个 新 计划。",
        targetPinyin = "Wǒmen jìnqī yǒu yīgè xīn jìhuà.",
        wordChips = listOf("一个:yīgè", "计划。:jìhuà.", "新:xīn", "有:yǒu", "近期:jìnqī", "我们:Wǒmen"),
        correctAnswer = "我们,近期,有,一个,新,计划。",
        audioToSpeak = "我们近期有一个新计划。"
    )
)
