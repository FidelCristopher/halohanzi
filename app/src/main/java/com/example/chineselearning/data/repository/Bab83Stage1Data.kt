package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage1Part1Exercises = listOf(
    Exercise(
        id = "u83_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "暑假快到了。",
        targetPinyin = "Shǔjià kuài dào le.",
        targetTranslation = "Liburan musim panas segera tiba.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "暑假:Shǔjià", "快:kuài", "到:dào"),
        correctAnswer = "暑假,快,到,了。",
        audioToSpeak = "暑假快到了。"
    ),
    Exercise(
        id = "u83_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "寒假我想去滑雪。",
        targetPinyin = "Hánjià wǒ xiǎng qù huáxuě.",
        targetTranslation = "Liburan musim dingin saya ingin pergi bermain ski.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "滑雪。:huáxuě.", "我:wǒ", "想:xiǎng", "寒假:Hánjià"),
        correctAnswer = "寒假,我,想,去,滑雪。",
        audioToSpeak = "寒假我想去滑雪。"
    ),
    Exercise(
        id = "u83_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "暑假快到了。",
        targetPinyin = "Shǔjià kuài dào le.",
        targetTranslation = "Liburan musim panas segera tiba.",
        sentenceWithBlank = "____ 快 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("暑假:Shǔjià", "了。:le.", "快:kuài", "到:dào"),
        correctAnswer = "暑假,了。",
        audioToSpeak = "暑假快到了。"
    ),
    Exercise(
        id = "u83_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "寒假我想去滑雪。",
        targetPinyin = "Hánjià wǒ xiǎng qù huáxuě.",
        targetTranslation = "Liburan musim dingin saya ingin pergi bermain ski.",
        sentenceWithBlank = "____ 我 想 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("寒假:Hánjià", "滑雪。:huáxuě.", "去:qù", "我:wǒ"),
        correctAnswer = "寒假,滑雪。",
        audioToSpeak = "寒假我想去滑雪。"
    ),
    Exercise(
        id = "u83_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假日",
        targetPinyin = "jiàrì",
        targetTranslation = "Hari libur",
        correctAnswer = "Hari libur",
        audioToSpeak = "假日",
        pictureOptions = listOf(
            PictureOption("u83_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u83_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u83_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u83_s1_p1_opt1_1", "Hari libur", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u83_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寒假",
        targetPinyin = "hánjià",
        targetTranslation = "Liburan musim dingin",
        correctAnswer = "Liburan musim dingin",
        audioToSpeak = "寒假",
        pictureOptions = listOf(
            PictureOption("u83_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u83_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u83_s1_p1_opt2_1", "Liburan musim dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u83_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u83_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暑假",
        targetPinyin = "shǔjià",
        targetTranslation = "Liburan musim panas",
        correctAnswer = "Liburan musim panas",
        audioToSpeak = "暑假",
        pictureOptions = listOf(
            PictureOption("u83_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s1_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u83_s1_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u83_s1_p1_q3_pc1_opt2", "Liburan musim panas", "", R.drawable.art_weather_hot, true)
        )
    ),
    Exercise(
        id = "u83_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s1_p1_m3_1", "假日", "jiàrì", "Hari libur"),
            MatchPairItem("u83_s1_p1_m3_2", "寒假", "hánjià", "Liburan musim dingin"),
            MatchPairItem("u83_s1_p1_m3_3", "暑假", "shǔjià", "Liburan musim panas")
        )
    ),

    Exercise(
        id = "u83_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hari libur",
        sentenceWithBlank = "假日 (________)",
        targetHanzi = "假日",
        targetPinyin = "jiàrì",
        correctAnswer = "jiari",
        keyboardKeys = listOf("j", "i", "a", "r", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "假日"
    ),

    Exercise(
        id = "u83_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Liburan musim dingin",
        sentenceWithBlank = "寒假 (________)",
        targetHanzi = "寒假",
        targetPinyin = "hánjià",
        correctAnswer = "hanjia",
        keyboardKeys = listOf("h", "a", "n", "j", "i", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "寒假"
    ),

    Exercise(
        id = "u83_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暑假 快 到 了。",
        targetPinyin = "Shǔjià kuài dào le.",
        targetTranslation = "Liburan musim panas segera tiba.",
        correctAnswer = "Liburan musim panas segera tiba.",
        audioToSpeak = "暑假快到了。",
        options = listOf(
            "Liburan musim panas segera tiba.",
            "Saya sangat suka berwisata.",
            "Dia adalah seorang pemandu wisata.",
            "Kami berencana pergi berlibur ke pantai."
        )
    ),

    Exercise(
        id = "u83_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "寒假 我 想 去 滑雪。",
        targetPinyin = "Hánjià wǒ xiǎng qù huáxuě.",
        targetTranslation = "Liburan musim dingin saya ingin pergi bermain ski.",
        correctAnswer = "Liburan musim dingin saya ingin pergi bermain ski.",
        illustrationRes = 0,
        audioToSpeak = "寒假我想去滑雪。",
        options = listOf(
            "Liburan musim dingin saya ingin pergi bermain ski.",
            "Kami berencana pergi berlibur ke pantai.",
            "Pemandu wisata menceritakan banyak kisah kepada kami.",
            "Tembok Besar sangat terkenal."
        )
    ),

    Exercise(
        id = "u83_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan musim panas segera tiba.",
        targetHanzi = "暑假 快 到 了。",
        targetPinyin = "Shǔjià kuài dào le.",
        wordChips = listOf("了。:le.", "暑假:Shǔjià", "快:kuài", "到:dào"),
        correctAnswer = "暑假,快,到,了。",
        illustrationRes = 0,
        audioToSpeak = "暑假快到了。"
    ),

    Exercise(
        id = "u83_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Liburan musim dingin saya ingin pergi bermain ski.",
        targetHanzi = "寒假 我 想 去 滑雪。",
        targetPinyin = "Hánjià wǒ xiǎng qù huáxuě.",
        wordChips = listOf("去:qù", "滑雪。:huáxuě.", "我:wǒ", "想:xiǎng", "寒假:Hánjià"),
        correctAnswer = "寒假,我,想,去,滑雪。",
        audioToSpeak = "寒假我想去滑雪。"
    )
)

val bab83Stage1Part2Exercises = listOf(
    Exercise(
        id = "u83_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寒假",
        targetPinyin = "hánjià",
        targetTranslation = "Liburan musim dingin",
        correctAnswer = "Liburan musim dingin",
        audioToSpeak = "寒假",
        pictureOptions = listOf(
            PictureOption("u83_s1_p2_opt1_1", "Liburan musim dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u83_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u83_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u83_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u83_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暑假",
        targetPinyin = "shǔjià",
        targetTranslation = "Liburan musim panas",
        correctAnswer = "Liburan musim panas",
        audioToSpeak = "暑假",
        pictureOptions = listOf(
            PictureOption("u83_s1_p2_opt2_1", "Liburan musim panas", "", R.drawable.art_weather_hot, true),
            PictureOption("u83_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u83_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u83_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假日",
        targetPinyin = "jiàrì",
        targetTranslation = "Hari libur",
        correctAnswer = "Hari libur",
        audioToSpeak = "假日",
        pictureOptions = listOf(
            PictureOption("u83_s1_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u83_s1_p2_q3_pc1_opt2", "Hari libur", "", R.drawable.art_cal_today, true),
            PictureOption("u83_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u83_s1_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u83_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s1_p2_m3_1", "假日", "jiàrì", "Hari libur"),
            MatchPairItem("u83_s1_p2_m3_2", "寒假", "hánjià", "Liburan musim dingin"),
            MatchPairItem("u83_s1_p2_m3_3", "暑假", "shǔjià", "Liburan musim panas")
        )
    ),

    Exercise(
        id = "u83_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Liburan musim dingin",
        sentenceWithBlank = "寒假 (________)",
        targetHanzi = "寒假",
        targetPinyin = "hánjià",
        correctAnswer = "hanjia",
        keyboardKeys = listOf("h", "a", "n", "j", "i", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "寒假"
    ),

    Exercise(
        id = "u83_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Liburan musim panas",
        sentenceWithBlank = "暑假 (________)",
        targetHanzi = "暑假",
        targetPinyin = "shǔjià",
        correctAnswer = "shujia",
        keyboardKeys = listOf("s", "h", "u", "j", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "暑假"
    ),

    Exercise(
        id = "u83_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 大家 假日 快乐！",
        targetPinyin = "Zhù dàjiā jiàrì kuàilè!",
        targetTranslation = "Selamat hari libur untuk semuanya!",
        correctAnswer = "Selamat hari libur untuk semuanya!",
        audioToSpeak = "祝大家假日快乐！",
        options = listOf(
            "Selamat hari libur untuk semuanya!",
            "Dia adalah seorang pemandu wisata.",
            "Kami berencana pergi berlibur ke pantai.",
            "Pemandu wisata menceritakan banyak kisah kepada kami."
        )
    ),

    Exercise(
        id = "u83_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 暑假 我 打算 回 老家。",
        targetPinyin = "Zhège shǔjià wǒ dǎsuàn huí lǎojiā.",
        targetTranslation = "Liburan musim panas ini saya berencana pulang kampung.",
        correctAnswer = "Liburan musim panas ini saya berencana pulang kampung.",
        illustrationRes = 0,
        audioToSpeak = "这个暑假我打算回老家。",
        options = listOf(
            "Liburan musim panas ini saya berencana pulang kampung.",
            "Pemandu wisata menceritakan banyak kisah kepada kami.",
            "Tembok Besar sangat terkenal.",
            "Di sini ada banyak objek wisata."
        )
    ),

    Exercise(
        id = "u83_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat hari libur untuk semuanya!",
        targetHanzi = "祝 大家 假日 快乐！",
        targetPinyin = "Zhù dàjiā jiàrì kuàilè!",
        wordChips = listOf("大家:dàjiā", "祝:Zhù", "假日:jiàrì", "快乐！:kuàilè!"),
        correctAnswer = "祝,大家,假日,快乐！",
        illustrationRes = 0,
        audioToSpeak = "祝大家假日快乐！"
    ),

    Exercise(
        id = "u83_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Liburan musim panas ini saya berencana pulang kampung.",
        targetHanzi = "这个 暑假 我 打算 回 老家。",
        targetPinyin = "Zhège shǔjià wǒ dǎsuàn huí lǎojiā.",
        wordChips = listOf("老家。:lǎojiā.", "暑假:shǔjià", "打算:dǎsuàn", "这个:Zhège", "回:huí", "我:wǒ"),
        correctAnswer = "这个,暑假,我,打算,回,老家。",
        audioToSpeak = "这个暑假我打算回老家。"
    )
)
