package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage2Part1Exercises = listOf(
    Exercise(
        id = "u149_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我同意这个结论。",
        targetPinyin = "Wǒ tóngyì zhège jiélùn.",
        targetTranslation = "Saya setuju dengan kesimpulan ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "结论。:jiélùn.", "同意:tóngyì", "这个:zhège"),
        correctAnswer = "我,同意,这个,结论。",
        audioToSpeak = "我同意这个结论。"
    ),
    Exercise(
        id = "u149_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "做人要有原则。",
        targetPinyin = "Zuòrén yào yǒu yuánzé.",
        targetTranslation = "Menjadi orang harus punya prinsip.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "做人:Zuòrén", "原则。:yuánzé.", "要:yào"),
        correctAnswer = "做人,要,有,原则。",
        audioToSpeak = "做人要有原则。"
    ),
    Exercise(
        id = "u149_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我同意这个结论。",
        targetPinyin = "Wǒ tóngyì zhège jiélùn.",
        targetTranslation = "Saya setuju dengan kesimpulan ini.",
        sentenceWithBlank = "____ 同意 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "结论。:jiélùn.", "同意:tóngyì", "这个:zhège"),
        correctAnswer = "我,结论。",
        audioToSpeak = "我同意这个结论。"
    ),
    Exercise(
        id = "u149_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "做人要有原则。",
        targetPinyin = "Zuòrén yào yǒu yuánzé.",
        targetTranslation = "Menjadi orang harus punya prinsip.",
        sentenceWithBlank = "____ 要 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("做人:Zuòrén", "原则。:yuánzé.", "有:yǒu", "要:yào"),
        correctAnswer = "做人,原则。",
        audioToSpeak = "做人要有原则。"
    ),
    Exercise(
        id = "u149_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理论",
        targetPinyin = "lǐlùn",
        targetTranslation = "Teori",
        correctAnswer = "Teori",
        audioToSpeak = "理论",
        pictureOptions = listOf(
            PictureOption("u149_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u149_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u149_s2_p1_opt1_1", "Teori", "", R.drawable.art_edu_study, true),
            PictureOption("u149_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u149_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结论",
        targetPinyin = "jiélùn",
        targetTranslation = "Kesimpulan",
        correctAnswer = "Kesimpulan",
        audioToSpeak = "结论",
        pictureOptions = listOf(
            PictureOption("u149_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u149_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u149_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u149_s2_p1_opt2_1", "Kesimpulan", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u149_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原则",
        targetPinyin = "yuánzé",
        targetTranslation = "Prinsip / asas",
        correctAnswer = "Prinsip / asas",
        audioToSpeak = "原则",
        pictureOptions = listOf(
            PictureOption("u149_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u149_s2_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s2_p1_q3_pc1_opt1", "Prinsip / asas", "", R.drawable.art_edu_study, true),
            PictureOption("u149_s2_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u149_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s2_p1_m3_1", "理论", "lǐlùn", "Teori"),
            MatchPairItem("u149_s2_p1_m3_2", "结论", "jiélùn", "Kesimpulan"),
            MatchPairItem("u149_s2_p1_m3_3", "原则", "yuánzé", "Prinsip / asas")
        )
    ),

    Exercise(
        id = "u149_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Teori",
        sentenceWithBlank = "理论 (________)",
        targetHanzi = "理论",
        targetPinyin = "lǐlùn",
        correctAnswer = "lilun",
        keyboardKeys = listOf("l", "i", "u", "n", "a", "e", "o", "g", "h", "s", "t", "m"),
        audioToSpeak = "理论"
    ),

    Exercise(
        id = "u149_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesimpulan",
        sentenceWithBlank = "结论 (________)",
        targetHanzi = "结论",
        targetPinyin = "jiélùn",
        correctAnswer = "jielun",
        keyboardKeys = listOf("j", "i", "e", "l", "u", "n", "a", "o", "g", "h", "s", "t"),
        audioToSpeak = "结论"
    ),

    Exercise(
        id = "u149_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 同意 这个 结论。",
        targetPinyin = "Wǒ tóngyì zhège jiélùn.",
        targetTranslation = "Saya setuju dengan kesimpulan ini.",
        correctAnswer = "Saya setuju dengan kesimpulan ini.",
        audioToSpeak = "我同意这个结论。",
        options = listOf(
            "Saya setuju dengan kesimpulan ini.",
            "Teori harus digabungkan dengan praktik.",
            "Setelah berdiskusi kami menarik kesimpulan.",
            "Ucapanmu masuk akal."
        )
    ),

    Exercise(
        id = "u149_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做人 要 有 原则。",
        targetPinyin = "Zuòrén yào yǒu yuánzé.",
        targetTranslation = "Menjadi orang harus punya prinsip.",
        correctAnswer = "Menjadi orang harus punya prinsip.",
        illustrationRes = 0,
        audioToSpeak = "做人要有原则。",
        options = listOf(
            "Menjadi orang harus punya prinsip.",
            "Konsep ini sangat sederhana.",
            "Pandangan konsumsi anak muda sudah berubah.",
            "Guru menjelaskan prinsip yang sangat penting."
        )
    ),

    Exercise(
        id = "u149_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setuju dengan kesimpulan ini.",
        targetHanzi = "我 同意 这个 结论。",
        targetPinyin = "Wǒ tóngyì zhège jiélùn.",
        wordChips = listOf("我:Wǒ", "结论。:jiélùn.", "同意:tóngyì", "这个:zhège"),
        correctAnswer = "我,同意,这个,结论。",
        illustrationRes = 0,
        audioToSpeak = "我同意这个结论。"
    ),

    Exercise(
        id = "u149_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjadi orang harus punya prinsip.",
        targetHanzi = "做人 要 有 原则。",
        targetPinyin = "Zuòrén yào yǒu yuánzé.",
        wordChips = listOf("有:yǒu", "做人:Zuòrén", "原则。:yuánzé.", "要:yào"),
        correctAnswer = "做人,要,有,原则。",
        audioToSpeak = "做人要有原则。"
    )
)

val bab149Stage2Part2Exercises = listOf(
    Exercise(
        id = "u149_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结论",
        targetPinyin = "jiélùn",
        targetTranslation = "Kesimpulan",
        correctAnswer = "Kesimpulan",
        audioToSpeak = "结论",
        pictureOptions = listOf(
            PictureOption("u149_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s2_p2_opt1_1", "Kesimpulan", "", R.drawable.art_weather_snow, true),
            PictureOption("u149_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u149_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原则",
        targetPinyin = "yuánzé",
        targetTranslation = "Prinsip / asas",
        correctAnswer = "Prinsip / asas",
        audioToSpeak = "原则",
        pictureOptions = listOf(
            PictureOption("u149_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u149_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s2_p2_opt2_1", "Prinsip / asas", "", R.drawable.art_edu_study, true),
            PictureOption("u149_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u149_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理论",
        targetPinyin = "lǐlùn",
        targetTranslation = "Teori",
        correctAnswer = "Teori",
        audioToSpeak = "理论",
        pictureOptions = listOf(
            PictureOption("u149_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u149_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u149_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u149_s2_p2_q3_pc1_opt2", "Teori", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u149_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s2_p2_m3_1", "理论", "lǐlùn", "Teori"),
            MatchPairItem("u149_s2_p2_m3_2", "结论", "jiélùn", "Kesimpulan"),
            MatchPairItem("u149_s2_p2_m3_3", "原则", "yuánzé", "Prinsip / asas")
        )
    ),

    Exercise(
        id = "u149_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesimpulan",
        sentenceWithBlank = "结论 (________)",
        targetHanzi = "结论",
        targetPinyin = "jiélùn",
        correctAnswer = "jielun",
        keyboardKeys = listOf("j", "i", "e", "l", "u", "n", "a", "o", "g", "h", "s", "t"),
        audioToSpeak = "结论"
    ),

    Exercise(
        id = "u149_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Prinsip / asas",
        sentenceWithBlank = "原则 (________)",
        targetHanzi = "原则",
        targetPinyin = "yuánzé",
        correctAnswer = "yuanze",
        keyboardKeys = listOf("y", "u", "a", "n", "z", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "原则"
    ),

    Exercise(
        id = "u149_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "理论 要 和 实践 结合。",
        targetPinyin = "Lǐlùn yào hé shíjiàn jiéhé.",
        targetTranslation = "Teori harus digabungkan dengan praktik.",
        correctAnswer = "Teori harus digabungkan dengan praktik.",
        audioToSpeak = "理论要和实践结合。",
        options = listOf(
            "Teori harus digabungkan dengan praktik.",
            "Setelah berdiskusi kami menarik kesimpulan.",
            "Ucapanmu masuk akal.",
            "Konsep ini sangat sederhana."
        )
    ),

    Exercise(
        id = "u149_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "讨论 后 我们 得出 了 结论。",
        targetPinyin = "Tǎolùn hòu wǒmen déchū le jiélùn.",
        targetTranslation = "Setelah berdiskusi kami menarik kesimpulan.",
        correctAnswer = "Setelah berdiskusi kami menarik kesimpulan.",
        illustrationRes = 0,
        audioToSpeak = "讨论后我们得出了结论。",
        options = listOf(
            "Setelah berdiskusi kami menarik kesimpulan.",
            "Pandangan konsumsi anak muda sudah berubah.",
            "Guru menjelaskan prinsip yang sangat penting.",
            "Tolong ringkas garis besar artikelnya."
        )
    ),

    Exercise(
        id = "u149_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teori harus digabungkan dengan praktik.",
        targetHanzi = "理论 要 和 实践 结合。",
        targetPinyin = "Lǐlùn yào hé shíjiàn jiéhé.",
        wordChips = listOf("结合。:jiéhé.", "要:yào", "和:hé", "实践:shíjiàn", "理论:Lǐlùn"),
        correctAnswer = "理论,要,和,实践,结合。",
        illustrationRes = 0,
        audioToSpeak = "理论要和实践结合。"
    ),

    Exercise(
        id = "u149_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berdiskusi kami menarik kesimpulan.",
        targetHanzi = "讨论 后 我们 得出 了 结论。",
        targetPinyin = "Tǎolùn hòu wǒmen déchū le jiélùn.",
        wordChips = listOf("了:le", "我们:wǒmen", "后:hòu", "得出:déchū", "结论。:jiélùn.", "讨论:Tǎolùn"),
        correctAnswer = "讨论,后,我们,得出,了,结论。",
        audioToSpeak = "讨论后我们得出了结论。"
    )
)
