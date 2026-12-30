package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab216Stage4Part1Exercises = listOf(
    Exercise(
        id = "u216_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "自然博物馆里展出了珍贵的恐龙化石",
        targetPinyin = "Zìrán bówùguǎn lǐ zhǎnchū le zhēnguì de kǒnglóng huàshí",
        targetTranslation = "Museum alam memamerkan fosil dinosaurus yang berharga.",
        dialogueSpeakerText = "天空中的云朵形态各异非常好看",
        dialogueSpeakerPinyin = "Tiānkōng zhōng de yúnduǒ xíngtài gèyì fēicháng hǎokàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "里:lǐ", "博物馆:bówùguǎn", "珍贵:zhēnguì", "恐龙:kǒnglóng", "化石:huàshí", "展出:zhǎnchū", "的:de", "自然:Zìrán"),
        correctAnswer = "自然,博物馆,里,展出,了,珍贵,的,恐龙,化石",
        audioToSpeak = "自然博物馆里展出了珍贵的恐龙化石"
    ),
    Exercise(
        id = "u216_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天空中的云朵形态各异非常好看",
        targetPinyin = "Tiānkōng zhōng de yúnduǒ xíngtài gèyì fēicháng hǎokàn",
        targetTranslation = "Awan di langit bentuknya bermacam-macam sangat indah.",
        dialogueSpeakerText = "自然博物馆里展出了珍贵的恐龙化石",
        dialogueSpeakerPinyin = "Zìrán bówùguǎn lǐ zhǎnchū le zhēnguì de kǒnglóng huàshí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("各异:gèyì", "中:zhōng", "非常:fēicháng", "天空:Tiānkōng", "形态:xíngtài", "云朵:yúnduǒ", "好看:hǎokàn", "的:de"),
        correctAnswer = "天空,中,的,云朵,形态,各异,非常,好看",
        audioToSpeak = "天空中的云朵形态各异非常好看"
    ),
    Exercise(
        id = "u216_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "自然博物馆里展出了珍贵的恐龙化石",
        targetPinyin = "Zìrán bówùguǎn lǐ zhǎnchū le zhēnguì de kǒnglóng huàshí",
        targetTranslation = "Museum alam memamerkan fosil dinosaurus yang berharga.",
        sentenceWithBlank = "____ 博物馆 里 展出 了 珍贵 的 恐龙 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("自然:Zìrán", "化石:huàshí", "了:le", "里:lǐ"),
        correctAnswer = "自然,化石",
        audioToSpeak = "自然博物馆里展出了珍贵的恐龙化石"
    ),
    Exercise(
        id = "u216_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天空中的云朵形态各异非常好看",
        targetPinyin = "Tiānkōng zhōng de yúnduǒ xíngtài gèyì fēicháng hǎokàn",
        targetTranslation = "Awan di langit bentuknya bermacam-macam sangat indah.",
        sentenceWithBlank = "____ 中 的 云朵 形态 各异 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天空:Tiānkōng", "好看:hǎokàn", "各异:gèyì", "中:zhōng"),
        correctAnswer = "天空,好看",
        audioToSpeak = "天空中的云朵形态各异非常好看"
    ),
    Exercise(
        id = "u216_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化石",
        targetPinyin = "huàshí",
        targetTranslation = "fosil",
        correctAnswer = "fosil",
        audioToSpeak = "化石",
        pictureOptions = listOf(
            PictureOption("u216_s4_p1_opt1_1", "fosil", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u216_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u216_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u216_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u216_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形态",
        targetPinyin = "xíngtài",
        targetTranslation = "bentuk / wujud",
        correctAnswer = "bentuk / wujud",
        audioToSpeak = "形态",
        pictureOptions = listOf(
            PictureOption("u216_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u216_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u216_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u216_s4_p1_opt2_1", "bentuk / wujud", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u216_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气质",
        targetPinyin = "qìzhì",
        targetTranslation = "aura / pembawaan elegan",
        correctAnswer = "aura / pembawaan elegan",
        audioToSpeak = "气质",
        pictureOptions = listOf(
            PictureOption("u216_s4_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u216_s4_p1_q3_pc1_opt2", "aura / pembawaan elegan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u216_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u216_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u216_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s4_p1_m3_1", "化石", "huàshí", "fosil"),
            MatchPairItem("u216_s4_p1_m3_2", "形态", "xíngtài", "bentuk / wujud"),
            MatchPairItem("u216_s4_p1_m3_3", "气质", "qìzhì", "aura / pembawaan elegan")
        )
    ),

    Exercise(
        id = "u216_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fosil",
        sentenceWithBlank = "化石 (________)",
        targetHanzi = "化石",
        targetPinyin = "huàshí",
        correctAnswer = "huashi",
        keyboardKeys = listOf("h", "u", "a", "s", "i", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "化石"
    ),

    Exercise(
        id = "u216_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bentuk / wujud",
        sentenceWithBlank = "形态 (________)",
        targetHanzi = "形态",
        targetPinyin = "xíngtài",
        correctAnswer = "xingtai",
        keyboardKeys = listOf("x", "i", "n", "g", "t", "a", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "形态"
    ),

    Exercise(
        id = "u216_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自然 博物馆 里 展出 了 珍贵 的 恐龙 化石",
        targetPinyin = "Zìrán bówùguǎn lǐ zhǎnchū le zhēnguì de kǒnglóng huàshí",
        targetTranslation = "Museum alam memamerkan fosil dinosaurus yang berharga.",
        correctAnswer = "Museum alam memamerkan fosil dinosaurus yang berharga.",
        audioToSpeak = "自然博物馆里展出了珍贵的恐龙化石",
        options = listOf(
            "Museum alam memamerkan fosil dinosaurus yang berharga.",
            "Topografi daerah ini didominasi pegunungan dan perbukitan.",
            "Bebatuan di taman geologi nasional ini sangat unik.",
            "Sebelum membangun rel kereta wajib mensurvei kondisi geologi."
        )
    ),

    Exercise(
        id = "u216_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天空 中 的 云朵 形态 各异 非常 好看",
        targetPinyin = "Tiānkōng zhōng de yúnduǒ xíngtài gèyì fēicháng hǎokàn",
        targetTranslation = "Awan di langit bentuknya bermacam-macam sangat indah.",
        correctAnswer = "Awan di langit bentuknya bermacam-macam sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "天空中的云朵形态各异非常好看",
        options = listOf(
            "Awan di langit bentuknya bermacam-macam sangat indah.",
            "Ilmuwan mempelajari fosil untuk memahami makhluk purba.",
            "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
            "Dulunya tempat ini hanya tanah kosong sekarang jadi taman."
        )
    ),

    Exercise(
        id = "u216_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Museum alam memamerkan fosil dinosaurus yang berharga.",
        targetHanzi = "自然 博物馆 里 展出 了 珍贵 的 恐龙 化石",
        targetPinyin = "Zìrán bówùguǎn lǐ zhǎnchū le zhēnguì de kǒnglóng huàshí",
        wordChips = listOf("了:le", "里:lǐ", "博物馆:bówùguǎn", "珍贵:zhēnguì", "恐龙:kǒnglóng", "化石:huàshí", "展出:zhǎnchū", "的:de", "自然:Zìrán"),
        correctAnswer = "自然,博物馆,里,展出,了,珍贵,的,恐龙,化石",
        illustrationRes = 0,
        audioToSpeak = "自然博物馆里展出了珍贵的恐龙化石"
    ),

    Exercise(
        id = "u216_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awan di langit bentuknya bermacam-macam sangat indah.",
        targetHanzi = "天空 中 的 云朵 形态 各异 非常 好看",
        targetPinyin = "Tiānkōng zhōng de yúnduǒ xíngtài gèyì fēicháng hǎokàn",
        wordChips = listOf("各异:gèyì", "中:zhōng", "非常:fēicháng", "天空:Tiānkōng", "形态:xíngtài", "云朵:yúnduǒ", "好看:hǎokàn", "的:de"),
        correctAnswer = "天空,中,的,云朵,形态,各异,非常,好看",
        audioToSpeak = "天空中的云朵形态各异非常好看"
    )
)

val bab216Stage4Part2Exercises = listOf(
    Exercise(
        id = "u216_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形态",
        targetPinyin = "xíngtài",
        targetTranslation = "bentuk / wujud",
        correctAnswer = "bentuk / wujud",
        audioToSpeak = "形态",
        pictureOptions = listOf(
            PictureOption("u216_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u216_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u216_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u216_s4_p2_opt1_1", "bentuk / wujud", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u216_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气质",
        targetPinyin = "qìzhì",
        targetTranslation = "aura / pembawaan elegan",
        correctAnswer = "aura / pembawaan elegan",
        audioToSpeak = "气质",
        pictureOptions = listOf(
            PictureOption("u216_s4_p2_opt2_1", "aura / pembawaan elegan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u216_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u216_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u216_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u216_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化石",
        targetPinyin = "huàshí",
        targetTranslation = "fosil",
        correctAnswer = "fosil",
        audioToSpeak = "化石",
        pictureOptions = listOf(
            PictureOption("u216_s4_p2_q3_pc1_opt4", "fosil", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u216_s4_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u216_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u216_s4_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u216_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s4_p2_m3_1", "化石", "huàshí", "fosil"),
            MatchPairItem("u216_s4_p2_m3_2", "形态", "xíngtài", "bentuk / wujud"),
            MatchPairItem("u216_s4_p2_m3_3", "气质", "qìzhì", "aura / pembawaan elegan")
        )
    ),

    Exercise(
        id = "u216_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bentuk / wujud",
        sentenceWithBlank = "形态 (________)",
        targetHanzi = "形态",
        targetPinyin = "xíngtài",
        correctAnswer = "xingtai",
        keyboardKeys = listOf("x", "i", "n", "g", "t", "a", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "形态"
    ),

    Exercise(
        id = "u216_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aura / pembawaan elegan",
        sentenceWithBlank = "气质 (________)",
        targetHanzi = "气质",
        targetPinyin = "qìzhì",
        correctAnswer = "qizhi",
        keyboardKeys = listOf("q", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "气质"
    ),

    Exercise(
        id = "u216_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 读书 让 她 拥有 了 优雅 的 气质",
        targetPinyin = "Jiānchí dúshū ràng tā yōngyǒu le yōuyǎ de qìzhì",
        targetTranslation = "Rutin membaca membuatnya memiliki pembawaan yang anggun.",
        correctAnswer = "Rutin membaca membuatnya memiliki pembawaan yang anggun.",
        audioToSpeak = "坚持读书让她拥有了优雅的气质",
        options = listOf(
            "Rutin membaca membuatnya memiliki pembawaan yang anggun.",
            "Bebatuan di taman geologi nasional ini sangat unik.",
            "Sebelum membangun rel kereta wajib mensurvei kondisi geologi.",
            "Museum alam memamerkan fosil dinosaurus yang berharga."
        )
    ),

    Exercise(
        id = "u216_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "科学家 通过 研究 化石 了解 远古 生物",
        targetPinyin = "Kēxuéjiā tōngguò yánjiū huàshí liǎojiě yuǎngǔ shēngwù",
        targetTranslation = "Ilmuwan mempelajari fosil untuk memahami makhluk purba.",
        correctAnswer = "Ilmuwan mempelajari fosil untuk memahami makhluk purba.",
        illustrationRes = 0,
        audioToSpeak = "科学家通过研究化石了解远古生物",
        options = listOf(
            "Ilmuwan mempelajari fosil untuk memahami makhluk purba.",
            "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
            "Dulunya tempat ini hanya tanah kosong sekarang jadi taman.",
            "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT."
        )
    ),

    Exercise(
        id = "u216_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rutin membaca membuatnya memiliki pembawaan yang anggun.",
        targetHanzi = "坚持 读书 让 她 拥有 了 优雅 的 气质",
        targetPinyin = "Jiānchí dúshū ràng tā yōngyǒu le yōuyǎ de qìzhì",
        wordChips = listOf("让:ràng", "拥有:yōngyǒu", "坚持:Jiānchí", "了:le", "的:de", "优雅:yōuyǎ", "气质:qìzhì", "读书:dúshū", "她:tā"),
        correctAnswer = "坚持,读书,让,她,拥有,了,优雅,的,气质",
        illustrationRes = 0,
        audioToSpeak = "坚持读书让她拥有了优雅的气质"
    ),

    Exercise(
        id = "u216_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ilmuwan mempelajari fosil untuk memahami makhluk purba.",
        targetHanzi = "科学家 通过 研究 化石 了解 远古 生物",
        targetPinyin = "Kēxuéjiā tōngguò yánjiū huàshí liǎojiě yuǎngǔ shēngwù",
        wordChips = listOf("科学家:Kēxuéjiā", "生物:shēngwù", "了解:liǎojiě", "远古:yuǎngǔ", "研究:yánjiū", "化石:huàshí", "通过:tōngguò"),
        correctAnswer = "科学家,通过,研究,化石,了解,远古,生物",
        audioToSpeak = "科学家通过研究化石了解远古生物"
    )
)
