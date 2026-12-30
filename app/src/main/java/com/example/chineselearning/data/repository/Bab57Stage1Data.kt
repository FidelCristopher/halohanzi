package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage1Part1Exercises = listOf(
    Exercise(
        id = "u57_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "各位早上好！",
        targetPinyin = "Gèwèi zǎoshang hǎo!",
        targetTranslation = "Selamat pagi hadirin sekalian!",
        dialogueSpeakerText = "早上好！今天过得怎么样？",
        dialogueSpeakerPinyin = "Zǎoshang hǎo! Jīntiān guò de zěnmeyàng?",
        dialogueBlankIsFirst = true,
        wordChips = listOf("早上:zǎoshang", "好！:hǎo!", "各位:Gèwèi"),
        correctAnswer = "各位,早上,好！",
        audioToSpeak = "各位早上好！"
    ),
    Exercise(
        id = "u57_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们各买一个。",
        targetPinyin = "Wǒmen gè mǎi yígè.",
        targetTranslation = "Kita masing-masing membeli satu.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("买:mǎi", "各:gè", "一个。:yígè.", "我们:Wǒmen"),
        correctAnswer = "我们,各,买,一个。",
        audioToSpeak = "我们各买一个。"
    ),
    Exercise(
        id = "u57_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "各位早上好！",
        targetPinyin = "Gèwèi zǎoshang hǎo!",
        targetTranslation = "Selamat pagi hadirin sekalian!",
        sentenceWithBlank = "____ 早上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("各位:Gèwèi", "好！:hǎo!", "早上:zǎoshang", "买:mǎi"),
        correctAnswer = "各位,好！",
        audioToSpeak = "各位早上好！"
    ),
    Exercise(
        id = "u57_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们各买一个。",
        targetPinyin = "Wǒmen gè mǎi yígè.",
        targetTranslation = "Kita masing-masing membeli satu.",
        sentenceWithBlank = "____ 各 买 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "一个。:yígè.", "买:mǎi", "各:gè"),
        correctAnswer = "我们,一个。",
        audioToSpeak = "我们各买一个。"
    ),
    Exercise(
        id = "u57_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打招呼",
        targetPinyin = "dǎ zhāohu",
        targetTranslation = "Menyapa",
        correctAnswer = "Menyapa",
        audioToSpeak = "打招呼",
        pictureOptions = listOf(
            PictureOption("u57_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u57_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u57_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u57_s1_p1_opt1_1", "Menyapa", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u57_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各位",
        targetPinyin = "gèwèi",
        targetTranslation = "Hadirin sekalian",
        correctAnswer = "Hadirin sekalian",
        audioToSpeak = "各位",
        pictureOptions = listOf(
            PictureOption("u57_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u57_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u57_s1_p1_opt2_1", "Hadirin sekalian", "", R.drawable.art_social_party, true),
            PictureOption("u57_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u57_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各",
        targetPinyin = "gè",
        targetTranslation = "Masing-masing",
        correctAnswer = "Masing-masing",
        audioToSpeak = "各",
        pictureOptions = listOf(
            PictureOption("u57_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u57_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u57_s1_p1_q3_pc1_opt2", "Masing-masing", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u57_s1_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u57_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s1_p1_m3_1", "打招呼", "dǎ zhāohu", "Menyapa"),
            MatchPairItem("u57_s1_p1_m3_2", "各位", "gèwèi", "Hadirin sekalian"),
            MatchPairItem("u57_s1_p1_m3_3", "各", "gè", "Masing-masing")
        )
    ),

    Exercise(
        id = "u57_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyapa",
        sentenceWithBlank = "打招呼 (________)",
        targetHanzi = "打招呼",
        targetPinyin = "dǎ zhāohu",
        correctAnswer = "dazhaohu",
        keyboardKeys = listOf("d", "a", "z", "h", "o", "u", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "打招呼"
    ),

    Exercise(
        id = "u57_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hadirin sekalian",
        sentenceWithBlank = "各位 (________)",
        targetHanzi = "各位",
        targetPinyin = "gèwèi",
        correctAnswer = "gewei",
        keyboardKeys = listOf("g", "e", "w", "i", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "各位"
    ),

    Exercise(
        id = "u57_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "各位 早上 好！",
        targetPinyin = "Gèwèi zǎoshang hǎo!",
        targetTranslation = "Selamat pagi hadirin sekalian!",
        correctAnswer = "Selamat pagi hadirin sekalian!",
        audioToSpeak = "各位早上好！",
        options = listOf(
            "Selamat pagi hadirin sekalian!",
            "Kamu terlalu sungkan!",
            "Dia sangat sopan.",
            "Kita harus menghormati setiap guru."
        )
    ),

    Exercise(
        id = "u57_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 各 买 一个。",
        targetPinyin = "Wǒmen gè mǎi yígè.",
        targetTranslation = "Kita masing-masing membeli satu.",
        correctAnswer = "Kita masing-masing membeli satu.",
        illustrationRes = 0,
        audioToSpeak = "我们各买一个。",
        options = listOf(
            "Kita masing-masing membeli satu.",
            "Kita harus menghormati setiap guru.",
            "Semua adalah teman, jangan terlalu sungkan.",
            "Besok kita pergi makan bersama."
        )
    ),

    Exercise(
        id = "u57_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat pagi hadirin sekalian!",
        targetHanzi = "各位 早上 好！",
        targetPinyin = "Gèwèi zǎoshang hǎo!",
        wordChips = listOf("早上:zǎoshang", "好！:hǎo!", "各位:Gèwèi"),
        correctAnswer = "各位,早上,好！",
        illustrationRes = 0,
        audioToSpeak = "各位早上好！"
    ),

    Exercise(
        id = "u57_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita masing-masing membeli satu.",
        targetHanzi = "我们 各 买 一个。",
        targetPinyin = "Wǒmen gè mǎi yígè.",
        wordChips = listOf("买:mǎi", "各:gè", "一个。:yígè.", "我们:Wǒmen"),
        correctAnswer = "我们,各,买,一个。",
        audioToSpeak = "我们各买一个。"
    )
)

val bab57Stage1Part2Exercises = listOf(
    Exercise(
        id = "u57_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各位",
        targetPinyin = "gèwèi",
        targetTranslation = "Hadirin sekalian",
        correctAnswer = "Hadirin sekalian",
        audioToSpeak = "各位",
        pictureOptions = listOf(
            PictureOption("u57_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u57_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u57_s1_p2_opt1_1", "Hadirin sekalian", "", R.drawable.art_social_party, true),
            PictureOption("u57_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u57_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各",
        targetPinyin = "gè",
        targetTranslation = "Masing-masing",
        correctAnswer = "Masing-masing",
        audioToSpeak = "各",
        pictureOptions = listOf(
            PictureOption("u57_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u57_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u57_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u57_s1_p2_opt2_1", "Masing-masing", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u57_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打招呼",
        targetPinyin = "dǎ zhāohu",
        targetTranslation = "Menyapa",
        correctAnswer = "Menyapa",
        audioToSpeak = "打招呼",
        pictureOptions = listOf(
            PictureOption("u57_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u57_s1_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u57_s1_p2_q3_pc1_opt2", "Menyapa", "", R.drawable.art_edu_school, true),
            PictureOption("u57_s1_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u57_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s1_p2_m3_1", "打招呼", "dǎ zhāohu", "Menyapa"),
            MatchPairItem("u57_s1_p2_m3_2", "各位", "gèwèi", "Hadirin sekalian"),
            MatchPairItem("u57_s1_p2_m3_3", "各", "gè", "Masing-masing")
        )
    ),

    Exercise(
        id = "u57_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hadirin sekalian",
        sentenceWithBlank = "各位 (________)",
        targetHanzi = "各位",
        targetPinyin = "gèwèi",
        correctAnswer = "gewei",
        keyboardKeys = listOf("g", "e", "w", "i", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "各位"
    ),

    Exercise(
        id = "u57_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masing-masing",
        sentenceWithBlank = "各 (________)",
        targetHanzi = "各",
        targetPinyin = "gè",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "各"
    ),

    Exercise(
        id = "u57_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 笑着 跟 我 打 招呼。",
        targetPinyin = "Tā xiàozhe gēn wǒ dǎ zhāohu.",
        targetTranslation = "Dia menyapa saya sambil tersenyum.",
        correctAnswer = "Dia menyapa saya sambil tersenyum.",
        audioToSpeak = "他笑着跟我打招呼。",
        options = listOf(
            "Dia menyapa saya sambil tersenyum.",
            "Dia sangat sopan.",
            "Kita harus menghormati setiap guru.",
            "Semua adalah teman, jangan terlalu sungkan."
        )
    ),

    Exercise(
        id = "u57_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 各位 老师 先 坐 下。",
        targetPinyin = "Qǐng gèwèi lǎoshī xiān zuò xià.",
        targetTranslation = "Silakan para guru duduk terlebih dahulu.",
        correctAnswer = "Silakan para guru duduk terlebih dahulu.",
        illustrationRes = 0,
        audioToSpeak = "请各位老师先坐下。",
        options = listOf(
            "Silakan para guru duduk terlebih dahulu.",
            "Semua adalah teman, jangan terlalu sungkan.",
            "Besok kita pergi makan bersama.",
            "Semua orang berkumpul bersama."
        )
    ),

    Exercise(
        id = "u57_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyapa saya sambil tersenyum.",
        targetHanzi = "他 笑着 跟 我 打 招呼。",
        targetPinyin = "Tā xiàozhe gēn wǒ dǎ zhāohu.",
        wordChips = listOf("招呼。:zhāohu.", "笑着:xiàozhe", "我:wǒ", "他:Tā", "打:dǎ", "跟:gēn"),
        correctAnswer = "他,笑着,跟,我,打,招呼。",
        illustrationRes = 0,
        audioToSpeak = "他笑着跟我打招呼。"
    ),

    Exercise(
        id = "u57_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan para guru duduk terlebih dahulu.",
        targetHanzi = "请 各位 老师 先 坐 下。",
        targetPinyin = "Qǐng gèwèi lǎoshī xiān zuò xià.",
        wordChips = listOf("坐:zuò", "老师:lǎoshī", "请:Qǐng", "各位:gèwèi", "先:xiān", "下。:xià."),
        correctAnswer = "请,各位,老师,先,坐,下。",
        audioToSpeak = "请各位老师先坐下。"
    )
)
