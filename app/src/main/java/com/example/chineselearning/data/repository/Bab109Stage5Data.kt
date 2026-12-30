package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab109Stage5Part1Exercises = listOf(
    Exercise(
        id = "u109_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是真实故事。",
        targetPinyin = "Zhè shì zhēnshí gùshi.",
        targetTranslation = "Ini adalah kisah nyata.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("故事。:gùshi.", "是:shì", "这:Zhè", "真实:zhēnshí"),
        correctAnswer = "这,是,真实,故事。",
        audioToSpeak = "这是真实故事。"
    ),
    Exercise(
        id = "u109_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她善于画画。",
        targetPinyin = "Tā shànyú huàhuà.",
        targetTranslation = "Dia pandai melukis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("善于:shànyú", "她:Tā", "画画。:huàhuà."),
        correctAnswer = "她,善于,画画。",
        audioToSpeak = "她善于画画。"
    ),
    Exercise(
        id = "u109_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是真实故事。",
        targetPinyin = "Zhè shì zhēnshí gùshi.",
        targetTranslation = "Ini adalah kisah nyata.",
        sentenceWithBlank = "____ 是 真实 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "故事。:gùshi.", "是:shì", "真实:zhēnshí"),
        correctAnswer = "这,故事。",
        audioToSpeak = "这是真实故事。"
    ),
    Exercise(
        id = "u109_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她善于画画。",
        targetPinyin = "Tā shànyú huàhuà.",
        targetTranslation = "Dia pandai melukis.",
        sentenceWithBlank = "____ 善于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "画画。:huàhuà.", "善于:shànyú", "故事。:gùshi."),
        correctAnswer = "她,画画。",
        audioToSpeak = "她善于画画。"
    ),
    Exercise(
        id = "u109_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真实",
        targetPinyin = "zhēnshí",
        targetTranslation = "Nyata / sejati",
        correctAnswer = "Nyata / sejati",
        audioToSpeak = "真实",
        pictureOptions = listOf(
            PictureOption("u109_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u109_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u109_s5_p1_opt1_1", "Nyata / sejati", "", R.drawable.art_etq_bow, true),
            PictureOption("u109_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u109_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深厚",
        targetPinyin = "shēnhòu",
        targetTranslation = "Mendalam / erat",
        correctAnswer = "Mendalam / erat",
        audioToSpeak = "深厚",
        pictureOptions = listOf(
            PictureOption("u109_s5_p1_opt2_1", "Mendalam / erat", "", R.drawable.art_pos_in, true),
            PictureOption("u109_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u109_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u109_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u109_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "善于",
        targetPinyin = "shànyú",
        targetTranslation = "Pandai / mahir dalam",
        correctAnswer = "Pandai / mahir dalam",
        audioToSpeak = "善于",
        pictureOptions = listOf(
            PictureOption("u109_s5_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u109_s5_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u109_s5_p1_q3_pc1_opt1", "Pandai / mahir dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u109_s5_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u109_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s5_p1_m3_1", "真实", "zhēnshí", "Nyata / sejati"),
            MatchPairItem("u109_s5_p1_m3_2", "深厚", "shēnhòu", "Mendalam / erat"),
            MatchPairItem("u109_s5_p1_m3_3", "善于", "shànyú", "Pandai / mahir dalam")
        )
    ),

    Exercise(
        id = "u109_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nyata / sejati",
        sentenceWithBlank = "真实 (________)",
        targetHanzi = "真实",
        targetPinyin = "zhēnshí",
        correctAnswer = "zhenshi",
        keyboardKeys = listOf("z", "h", "e", "n", "s", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "真实"
    ),

    Exercise(
        id = "u109_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendalam / erat",
        sentenceWithBlank = "深厚 (________)",
        targetHanzi = "深厚",
        targetPinyin = "shēnhòu",
        correctAnswer = "shenhou",
        keyboardKeys = listOf("s", "h", "e", "n", "o", "u", "a", "i", "g", "t", "l", "m"),
        audioToSpeak = "深厚"
    ),

    Exercise(
        id = "u109_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 真实 故事。",
        targetPinyin = "Zhè shì zhēnshí gùshi.",
        targetTranslation = "Ini adalah kisah nyata.",
        correctAnswer = "Ini adalah kisah nyata.",
        audioToSpeak = "这是真实故事。",
        options = listOf(
            "Ini adalah kisah nyata.",
            "Saat membuat keputusan penting harus berhati-hati.",
            "Dia sangat berkepribadian.",
            "Dia adalah tokoh sejarah."
        )
    ),

    Exercise(
        id = "u109_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 善于 画画。",
        targetPinyin = "Tā shànyú huàhuà.",
        targetTranslation = "Dia pandai melukis.",
        correctAnswer = "Dia pandai melukis.",
        illustrationRes = 0,
        audioToSpeak = "她善于画画。",
        options = listOf(
            "Dia pandai melukis.",
            "Di antara kami terjalin persahabatan yang erat.",
            "Kakak sangat pandai berkomunikasi dengan orang lain.",
            "Sinar matahari di sini sangat cukup."
        )
    ),

    Exercise(
        id = "u109_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah kisah nyata.",
        targetHanzi = "这 是 真实 故事。",
        targetPinyin = "Zhè shì zhēnshí gùshi.",
        wordChips = listOf("故事。:gùshi.", "是:shì", "这:Zhè", "真实:zhēnshí"),
        correctAnswer = "这,是,真实,故事。",
        illustrationRes = 0,
        audioToSpeak = "这是真实故事。"
    ),

    Exercise(
        id = "u109_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia pandai melukis.",
        targetHanzi = "她 善于 画画。",
        targetPinyin = "Tā shànyú huàhuà.",
        wordChips = listOf("善于:shànyú", "她:Tā", "画画。:huàhuà."),
        correctAnswer = "她,善于,画画。",
        audioToSpeak = "她善于画画。"
    )
)

val bab109Stage5Part2Exercises = listOf(
    Exercise(
        id = "u109_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深厚",
        targetPinyin = "shēnhòu",
        targetTranslation = "Mendalam / erat",
        correctAnswer = "Mendalam / erat",
        audioToSpeak = "深厚",
        pictureOptions = listOf(
            PictureOption("u109_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u109_s5_p2_opt1_1", "Mendalam / erat", "", R.drawable.art_pos_in, true),
            PictureOption("u109_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u109_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u109_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "善于",
        targetPinyin = "shànyú",
        targetTranslation = "Pandai / mahir dalam",
        correctAnswer = "Pandai / mahir dalam",
        audioToSpeak = "善于",
        pictureOptions = listOf(
            PictureOption("u109_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u109_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u109_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u109_s5_p2_opt2_1", "Pandai / mahir dalam", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u109_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真实",
        targetPinyin = "zhēnshí",
        targetTranslation = "Nyata / sejati",
        correctAnswer = "Nyata / sejati",
        audioToSpeak = "真实",
        pictureOptions = listOf(
            PictureOption("u109_s5_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u109_s5_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u109_s5_p2_q3_pc1_opt2", "Nyata / sejati", "", R.drawable.art_etq_bow, true),
            PictureOption("u109_s5_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u109_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s5_p2_m3_1", "真实", "zhēnshí", "Nyata / sejati"),
            MatchPairItem("u109_s5_p2_m3_2", "深厚", "shēnhòu", "Mendalam / erat"),
            MatchPairItem("u109_s5_p2_m3_3", "善于", "shànyú", "Pandai / mahir dalam")
        )
    ),

    Exercise(
        id = "u109_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendalam / erat",
        sentenceWithBlank = "深厚 (________)",
        targetHanzi = "深厚",
        targetPinyin = "shēnhòu",
        correctAnswer = "shenhou",
        keyboardKeys = listOf("s", "h", "e", "n", "o", "u", "a", "i", "g", "t", "l", "m"),
        audioToSpeak = "深厚"
    ),

    Exercise(
        id = "u109_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pandai / mahir dalam",
        sentenceWithBlank = "善于 (________)",
        targetHanzi = "善于",
        targetPinyin = "shànyú",
        correctAnswer = "shanyu",
        keyboardKeys = listOf("s", "h", "a", "n", "y", "u", "e", "i", "o", "g", "t", "l"),
        audioToSpeak = "善于"
    ),

    Exercise(
        id = "u109_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 之间 有 深厚 的 友谊。",
        targetPinyin = "Wǒmen zhījiān yǒu shēnhòu de yǒuyì.",
        targetTranslation = "Di antara kami terjalin persahabatan yang erat.",
        correctAnswer = "Di antara kami terjalin persahabatan yang erat.",
        audioToSpeak = "我们之间有深厚的友谊。",
        options = listOf(
            "Di antara kami terjalin persahabatan yang erat.",
            "Dia sangat berkepribadian.",
            "Dia adalah tokoh sejarah.",
            "Setiap orang memiliki kepribadiannya masing-masing."
        )
    ),

    Exercise(
        id = "u109_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 很 善于 和 别人 交流。",
        targetPinyin = "Gēge hěn shànyú hé biérén jiāoliú.",
        targetTranslation = "Kakak sangat pandai berkomunikasi dengan orang lain.",
        correctAnswer = "Kakak sangat pandai berkomunikasi dengan orang lain.",
        illustrationRes = 0,
        audioToSpeak = "哥哥很善于和别人交流。",
        options = listOf(
            "Kakak sangat pandai berkomunikasi dengan orang lain.",
            "Di antara kami terjalin persahabatan yang erat.",
            "Sinar matahari di sini sangat cukup.",
            "Kamus ini sangat praktis."
        )
    ),

    Exercise(
        id = "u109_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di antara kami terjalin persahabatan yang erat.",
        targetHanzi = "我们 之间 有 深厚 的 友谊。",
        targetPinyin = "Wǒmen zhījiān yǒu shēnhòu de yǒuyì.",
        wordChips = listOf("我们:Wǒmen", "之间:zhījiān", "友谊。:yǒuyì.", "的:de", "有:yǒu", "深厚:shēnhòu"),
        correctAnswer = "我们,之间,有,深厚,的,友谊。",
        illustrationRes = 0,
        audioToSpeak = "我们之间有深厚的友谊。"
    ),

    Exercise(
        id = "u109_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak sangat pandai berkomunikasi dengan orang lain.",
        targetHanzi = "哥哥 很 善于 和 别人 交流。",
        targetPinyin = "Gēge hěn shànyú hé biérén jiāoliú.",
        wordChips = listOf("和:hé", "善于:shànyú", "很:hěn", "哥哥:Gēge", "别人:biérén", "交流。:jiāoliú."),
        correctAnswer = "哥哥,很,善于,和,别人,交流。",
        audioToSpeak = "哥哥很善于和别人交流。"
    )
)
