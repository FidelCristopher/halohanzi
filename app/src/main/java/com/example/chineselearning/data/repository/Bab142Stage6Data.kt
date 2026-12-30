package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab142Stage6Part1Exercises = listOf(
    Exercise(
        id = "u142_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们晚上返回学校。",
        targetPinyin = "Wǒmen wǎnshang fǎnhuí xuéxiào.",
        targetTranslation = "Kami kembali ke sekolah malam hari.",
        dialogueSpeakerText = "大家回到各自座位。",
        dialogueSpeakerPinyin = "Dàjiā huídào gèzì zuòwèi.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("返回:fǎnhuí", "学校。:xuéxiào.", "晚上:wǎnshang", "我们:Wǒmen"),
        correctAnswer = "我们,晚上,返回,学校。",
        audioToSpeak = "我们晚上返回学校。"
    ),
    Exercise(
        id = "u142_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家回到各自座位。",
        targetPinyin = "Dàjiā huídào gèzì zuòwèi.",
        targetTranslation = "Semua orang kembali ke tempat duduk masing-masing.",
        dialogueSpeakerText = "我们晚上返回学校。",
        dialogueSpeakerPinyin = "Wǒmen wǎnshang fǎnhuí xuéxiào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大家:Dàjiā", "各自:gèzì", "回到:huídào", "座位。:zuòwèi."),
        correctAnswer = "大家,回到,各自,座位。",
        audioToSpeak = "大家回到各自座位。"
    ),
    Exercise(
        id = "u142_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们晚上返回学校。",
        targetPinyin = "Wǒmen wǎnshang fǎnhuí xuéxiào.",
        targetTranslation = "Kami kembali ke sekolah malam hari.",
        sentenceWithBlank = "____ 晚上 返回 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "学校。:xuéxiào.", "返回:fǎnhuí", "晚上:wǎnshang"),
        correctAnswer = "我们,学校。",
        audioToSpeak = "我们晚上返回学校。"
    ),
    Exercise(
        id = "u142_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家回到各自座位。",
        targetPinyin = "Dàjiā huídào gèzì zuòwèi.",
        targetTranslation = "Semua orang kembali ke tempat duduk masing-masing.",
        sentenceWithBlank = "____ 回到 各自 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "座位。:zuòwèi.", "各自:gèzì", "回到:huídào"),
        correctAnswer = "大家,座位。",
        audioToSpeak = "大家回到各自座位。"
    ),
    Exercise(
        id = "u142_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "返回",
        targetPinyin = "fǎnhuí",
        targetTranslation = "kembali",
        correctAnswer = "kembali",
        audioToSpeak = "返回",
        pictureOptions = listOf(
            PictureOption("u142_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u142_s6_p1_opt1_1", "kembali", "", R.drawable.art_edu_notebook, true),
            PictureOption("u142_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u142_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各自",
        targetPinyin = "gèzì",
        targetTranslation = "masing-masing",
        correctAnswer = "masing-masing",
        audioToSpeak = "各自",
        pictureOptions = listOf(
            PictureOption("u142_s6_p1_opt2_1", "masing-masing", "", R.drawable.art_person_single, true),
            PictureOption("u142_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u142_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u142_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自从",
        targetPinyin = "zìcóng",
        targetTranslation = "sejak",
        correctAnswer = "sejak",
        audioToSpeak = "自从",
        pictureOptions = listOf(
            PictureOption("u142_s6_p1_q3_pc1_opt3", "sejak", "", R.drawable.art_person_single, true),
            PictureOption("u142_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u142_s6_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u142_s6_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u142_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s6_p1_m3_1", "返回", "fǎnhuí", "kembali"),
            MatchPairItem("u142_s6_p1_m3_2", "各自", "gèzì", "masing-masing"),
            MatchPairItem("u142_s6_p1_m3_3", "自从", "zìcóng", "sejak")
        )
    ),

    Exercise(
        id = "u142_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kembali",
        sentenceWithBlank = "返回 (________)",
        targetHanzi = "返回",
        targetPinyin = "fǎnhuí",
        correctAnswer = "fanhui",
        keyboardKeys = listOf("f", "a", "n", "h", "u", "i", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "返回"
    ),

    Exercise(
        id = "u142_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masing-masing",
        sentenceWithBlank = "各自 (________)",
        targetHanzi = "各自",
        targetPinyin = "gèzì",
        correctAnswer = "gezi",
        keyboardKeys = listOf("g", "e", "z", "i", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "各自"
    ),

    Exercise(
        id = "u142_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 晚上 返回 学校。",
        targetPinyin = "Wǒmen wǎnshang fǎnhuí xuéxiào.",
        targetTranslation = "Kami kembali ke sekolah malam hari.",
        correctAnswer = "Kami kembali ke sekolah malam hari.",
        audioToSpeak = "我们晚上返回学校。",
        options = listOf(
            "Kami kembali ke sekolah malam hari.",
            "Kakak perempuan sangat terampil.",
            "Setiap tahap perlu diperiksa dengan teliti.",
            "Dia tidak hanya pintar tetapi juga sangat cakap."
        )
    ),

    Exercise(
        id = "u142_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 回到 各自 座位。",
        targetPinyin = "Dàjiā huídào gèzì zuòwèi.",
        targetTranslation = "Semua orang kembali ke tempat duduk masing-masing.",
        correctAnswer = "Semua orang kembali ke tempat duduk masing-masing.",
        illustrationRes = 0,
        audioToSpeak = "大家回到各自座位。",
        options = listOf(
            "Semua orang kembali ke tempat duduk masing-masing.",
            "Kami kembali ke sekolah malam hari.",
            "Sejak datang ke sini saya sangat bahagia.",
            "Setelah pulang sekolah semua orang pulang ke rumah masing-masing."
        )
    ),

    Exercise(
        id = "u142_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami kembali ke sekolah malam hari.",
        targetHanzi = "我们 晚上 返回 学校。",
        targetPinyin = "Wǒmen wǎnshang fǎnhuí xuéxiào.",
        wordChips = listOf("返回:fǎnhuí", "学校。:xuéxiào.", "晚上:wǎnshang", "我们:Wǒmen"),
        correctAnswer = "我们,晚上,返回,学校。",
        illustrationRes = 0,
        audioToSpeak = "我们晚上返回学校。"
    ),

    Exercise(
        id = "u142_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang kembali ke tempat duduk masing-masing.",
        targetHanzi = "大家 回到 各自 座位。",
        targetPinyin = "Dàjiā huídào gèzì zuòwèi.",
        wordChips = listOf("大家:Dàjiā", "各自:gèzì", "回到:huídào", "座位。:zuòwèi."),
        correctAnswer = "大家,回到,各自,座位。",
        audioToSpeak = "大家回到各自座位。"
    )
)

val bab142Stage6Part2Exercises = listOf(
    Exercise(
        id = "u142_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各自",
        targetPinyin = "gèzì",
        targetTranslation = "masing-masing",
        correctAnswer = "masing-masing",
        audioToSpeak = "各自",
        pictureOptions = listOf(
            PictureOption("u142_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u142_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u142_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u142_s6_p2_opt1_1", "masing-masing", "", R.drawable.art_person_single, true)
        )
    ),

    Exercise(
        id = "u142_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自从",
        targetPinyin = "zìcóng",
        targetTranslation = "sejak",
        correctAnswer = "sejak",
        audioToSpeak = "自从",
        pictureOptions = listOf(
            PictureOption("u142_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u142_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u142_s6_p2_opt2_1", "sejak", "", R.drawable.art_person_single, true)
        )
    ),

    Exercise(
        id = "u142_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "返回",
        targetPinyin = "fǎnhuí",
        targetTranslation = "kembali",
        correctAnswer = "kembali",
        audioToSpeak = "返回",
        pictureOptions = listOf(
            PictureOption("u142_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s6_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u142_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u142_s6_p2_q3_pc1_opt2", "kembali", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u142_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s6_p2_m3_1", "返回", "fǎnhuí", "kembali"),
            MatchPairItem("u142_s6_p2_m3_2", "各自", "gèzì", "masing-masing"),
            MatchPairItem("u142_s6_p2_m3_3", "自从", "zìcóng", "sejak")
        )
    ),

    Exercise(
        id = "u142_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masing-masing",
        sentenceWithBlank = "各自 (________)",
        targetHanzi = "各自",
        targetPinyin = "gèzì",
        correctAnswer = "gezi",
        keyboardKeys = listOf("g", "e", "z", "i", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "各自"
    ),

    Exercise(
        id = "u142_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak",
        sentenceWithBlank = "自从 (________)",
        targetHanzi = "自从",
        targetPinyin = "zìcóng",
        correctAnswer = "zicong",
        keyboardKeys = listOf("z", "i", "c", "o", "n", "g", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "自从"
    ),

    Exercise(
        id = "u142_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自从 来 这里 我 很 开心。",
        targetPinyin = "Zìcóng lái zhèlǐ wǒ hěn kāixīn.",
        targetTranslation = "Sejak datang ke sini saya sangat bahagia.",
        correctAnswer = "Sejak datang ke sini saya sangat bahagia.",
        audioToSpeak = "自从来这里我很开心。",
        options = listOf(
            "Sejak datang ke sini saya sangat bahagia.",
            "Setiap tahap perlu diperiksa dengan teliti.",
            "Dia tidak hanya pintar tetapi juga sangat cakap.",
            "Burung kecil terbang dengan bebas."
        )
    ),

    Exercise(
        id = "u142_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下课 后 大家 各自 回家 了。",
        targetPinyin = "Xiàkè hòu dàjiā gèzì huíjiā le.",
        targetTranslation = "Setelah pulang sekolah semua orang pulang ke rumah masing-masing.",
        correctAnswer = "Setelah pulang sekolah semua orang pulang ke rumah masing-masing.",
        illustrationRes = 0,
        audioToSpeak = "下课后大家各自回家了。",
        options = listOf(
            "Setelah pulang sekolah semua orang pulang ke rumah masing-masing.",
            "Semua orang kembali ke tempat duduk masing-masing.",
            "Sejak datang ke sini saya sangat bahagia.",
            "Kamu jangan ragu-ragu lagi."
        )
    ),

    Exercise(
        id = "u142_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak datang ke sini saya sangat bahagia.",
        targetHanzi = "自从 来 这里 我 很 开心。",
        targetPinyin = "Zìcóng lái zhèlǐ wǒ hěn kāixīn.",
        wordChips = listOf("我:wǒ", "很:hěn", "这里:zhèlǐ", "来:lái", "开心。:kāixīn.", "自从:Zìcóng"),
        correctAnswer = "自从,来,这里,我,很,开心。",
        illustrationRes = 0,
        audioToSpeak = "自从来这里我很开心。"
    ),

    Exercise(
        id = "u142_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah pulang sekolah semua orang pulang ke rumah masing-masing.",
        targetHanzi = "下课 后 大家 各自 回家 了。",
        targetPinyin = "Xiàkè hòu dàjiā gèzì huíjiā le.",
        wordChips = listOf("后:hòu", "回家:huíjiā", "了。:le.", "下课:Xiàkè", "大家:dàjiā", "各自:gèzì"),
        correctAnswer = "下课,后,大家,各自,回家,了。",
        audioToSpeak = "下课后大家各自回家了。"
    )
)
