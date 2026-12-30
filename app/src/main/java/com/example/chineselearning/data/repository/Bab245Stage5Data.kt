package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 245 - Stage 5: Mendadak, Meledak & Efek
 * Kosakata: 突发 (tūfā), 爆发 (bàofā), 效应 (xiàoyìng)
 */

val bab245Stage5Part1Exercises = listOf(
    Exercise(
        id = "u245_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "面对突发情况大家要保持冷静",
        targetPinyin = "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng",
        targetTranslation = "Menghadapi situasi mendadak, semua orang harus tetap tenang.",
        dialogueSpeakerText = "演出结束时剧场里爆发出热烈掌声",
        dialogueSpeakerPinyin = "Yǎnchū jiéshù shí jùchǎnglǐ bàofā chū rèliè zhǎngshēng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("情况:qíngkuàng", "突发:tūfā", "大家:dàjiā", "要:yào", "面对:Miànduì", "保持:bǎochí", "冷静:lěngjìng"),
        correctAnswer = "面对,突发,情况,大家,要,保持,冷静",
        audioToSpeak = "面对突发情况大家要保持冷静。"
    ),
    Exercise(
        id = "u245_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "演出结束时剧场里爆发出热烈掌声",
        targetPinyin = "Yǎnchū jiéshù shí jùchǎnglǐ bàofā chū rèliè zhǎngshēng",
        targetTranslation = "Saat pertunjukan usai, tepuk tangan meriah pecah di dalam teater.",
        dialogueSpeakerText = "面对突发情况大家要保持冷静",
        dialogueSpeakerPinyin = "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("演出:Yǎnchū", "掌声:zhǎngshēng", "结束:jiéshù", "剧场里:jùchǎnglǐ", "爆发:bàofā", "出:chū", "时:shí", "热烈:rèliè"),
        correctAnswer = "演出,结束,时,剧场里,爆发,出,热烈,掌声",
        audioToSpeak = "演出结束时剧场里爆发出热烈掌声。"
    ),
    Exercise(
        id = "u245_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "面对突发情况大家要保持冷静",
        targetPinyin = "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng",
        targetTranslation = "Menghadapi situasi mendadak, semua orang harus tetap tenang.",
        sentenceWithBlank = "____ 突发 情况 大家 要 保持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("面对:Miànduì", "冷静:lěngjìng", "情况:qíngkuàng", "突发:tūfā"),
        correctAnswer = "面对,冷静",
        audioToSpeak = "面对突发情况大家要保持冷静。"
    ),
    Exercise(
        id = "u245_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "演出结束时剧场里爆发出热烈掌声",
        targetPinyin = "Yǎnchū jiéshù shí jùchǎnglǐ bàofā chū rèliè zhǎngshēng",
        targetTranslation = "Saat pertunjukan usai, tepuk tangan meriah pecah di dalam teater.",
        sentenceWithBlank = "____ 结束 时 剧场里 爆发 出 热烈 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("演出:Yǎnchū", "掌声:zhǎngshēng", "结束:jiéshù", "剧场里:jùchǎnglǐ"),
        correctAnswer = "演出,掌声",
        audioToSpeak = "演出结束时剧场里爆发出热烈掌声。"
    ),
    Exercise(
        id = "u245_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突发",
        targetPinyin = "tūfā",
        targetTranslation = "mendadak / darurat",
        correctAnswer = "mendadak / darurat",
        audioToSpeak = "突发",
        pictureOptions = listOf(
            PictureOption("u245_s5_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u245_s5_p1_p1_1", "mendadak / darurat", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u245_s5_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u245_s5_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u245_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爆发",
        targetPinyin = "bàofā",
        targetTranslation = "meledak / pecah",
        correctAnswer = "meledak / pecah",
        audioToSpeak = "爆发",
        pictureOptions = listOf(
            PictureOption("u245_s5_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u245_s5_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u245_s5_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u245_s5_p1_p2_1", "meledak / pecah", "", R.drawable.art_body_hair, true)
        )
    ),
    Exercise(
        id = "u245_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s5_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u245_s5_p1_q3_pc1_opt3", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s5_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u245_s5_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u245_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s5_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u245_s5_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u245_s5_p1_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u245_s5_p1_q3_pc2_opt1", "menyimpan persediaan", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u245_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s5_p1_q3_1", "突发", "tūfā", "mendadak / darurat"),
            MatchPairItem("u245_s5_p1_q3_2", "爆发", "bàofā", "meledak / pecah"),
            MatchPairItem("u245_s5_p1_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s5_p1_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendadak / darurat",
        sentenceWithBlank = "突发 (________)",
        targetHanzi = "突发",
        targetPinyin = "tūfā",
        correctAnswer = "tufa",
        keyboardKeys = listOf("t", "u", "f", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "突发"
    ),
    Exercise(
        id = "u245_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meledak / pecah",
        sentenceWithBlank = "爆发 (________)",
        targetHanzi = "爆发",
        targetPinyin = "bàofā",
        correctAnswer = "baofa",
        keyboardKeys = listOf("b", "a", "o", "f", "e", "i", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "爆发"
    ),
    Exercise(
        id = "u245_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 突发 情况 大家 要 保持 冷静",
        targetPinyin = "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng",
        targetTranslation = "Menghadapi situasi mendadak, semua orang harus tetap tenang.",
        options = listOf(
            "Menghadapi situasi mendadak, semua orang harus tetap tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menghadapi situasi mendadak, semua orang harus tetap tenang.",
        audioToSpeak = "面对突发情况大家要保持冷静。"
    ),
    Exercise(
        id = "u245_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "演出 结束 时 剧场里 爆发 出 热烈 掌声",
        targetPinyin = "Yǎnchū jiéshù shí jùchǎnglǐ bàofā chū rèliè zhǎngshēng",
        targetTranslation = "Saat pertunjukan usai, tepuk tangan meriah pecah di dalam teater.",
        options = listOf(
            "Saat pertunjukan usai, tepuk tangan meriah pecah di dalam teater.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat pertunjukan usai, tepuk tangan meriah pecah di dalam teater.",
        audioToSpeak = "演出结束时剧场里爆发出热烈掌声。"
    ),
    Exercise(
        id = "u245_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "面对 突发 情况 大家 要 保持 冷静",
        targetPinyin = "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng",
        targetTranslation = "Menghadapi situasi mendadak, semua orang harus tetap tenang.",
        sentenceWithBlank = "Menghadapi situasi ________, semua orang harus tetap tenang.",
        options = listOf("gudang", "mendadak", "menyimpan persediaan", "menyimpan data"),
        correctAnswer = "mendadak",
        audioToSpeak = "面对突发情况大家要保持冷静。"
    ),
    Exercise(
        id = "u245_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi situasi mendadak, semua orang harus tetap tenang.",
        targetHanzi = "面对 突发 情况 大家 要 保持 冷静",
        targetPinyin = "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng",
        wordChips = listOf("情况:qíngkuàng", "突发:tūfā", "大家:dàjiā", "要:yào", "面对:Miànduì", "保持:bǎochí", "冷静:lěngjìng"),
        correctAnswer = "面对,突发,情况,大家,要,保持,冷静",
        illustrationRes = 0,
        audioToSpeak = "面对突发情况大家要保持冷静。"
    ),
    Exercise(
        id = "u245_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat pertunjukan usai, tepuk tangan meriah pecah di dalam teater.",
        targetHanzi = "演出 结束 时 剧场里 爆发 出 热烈 掌声",
        targetPinyin = "Yǎnchū jiéshù shí jùchǎnglǐ bàofā chū rèliè zhǎngshēng",
        wordChips = listOf("演出:Yǎnchū", "掌声:zhǎngshēng", "结束:jiéshù", "剧场里:jùchǎnglǐ", "爆发:bàofā", "出:chū", "时:shí", "热烈:rèliè"),
        correctAnswer = "演出,结束,时,剧场里,爆发,出,热烈,掌声",
        audioToSpeak = "演出结束时剧场里爆发出热烈掌声。"
    )
)

val bab245Stage5Part2Exercises = listOf(
    Exercise(
        id = "u245_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爆发",
        targetPinyin = "bàofā",
        targetTranslation = "meledak / pecah",
        correctAnswer = "meledak / pecah",
        audioToSpeak = "爆发",
        pictureOptions = listOf(
            PictureOption("u245_s5_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u245_s5_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u245_s5_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u245_s5_p2_p1_1", "meledak / pecah", "", R.drawable.art_body_hair, true)
        )
    ),
    Exercise(
        id = "u245_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "效应",
        targetPinyin = "xiàoyìng",
        targetTranslation = "efek / dampak berantai",
        correctAnswer = "efek / dampak berantai",
        audioToSpeak = "效应",
        pictureOptions = listOf(
            PictureOption("u245_s5_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u245_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u245_s5_p2_p2_1", "efek / dampak berantai", "", R.drawable.art_edu_study, true),
            PictureOption("u245_s5_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u245_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s5_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u245_s5_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u245_s5_p2_q3_pc1_opt2", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s5_p2_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u245_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s5_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u245_s5_p2_q3_pc2_opt3", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s5_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u245_s5_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u245_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s5_p2_q3_1", "爆发", "bàofā", "meledak / pecah"),
            MatchPairItem("u245_s5_p2_q3_2", "效应", "xiàoyìng", "efek / dampak berantai"),
            MatchPairItem("u245_s5_p2_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s5_p2_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meledak / pecah",
        sentenceWithBlank = "爆发 (________)",
        targetHanzi = "爆发",
        targetPinyin = "bàofā",
        correctAnswer = "baofa",
        keyboardKeys = listOf("b", "a", "o", "f", "e", "i", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "爆发"
    ),
    Exercise(
        id = "u245_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "efek / dampak berantai",
        sentenceWithBlank = "效应 (________)",
        targetHanzi = "效应",
        targetPinyin = "xiàoyìng",
        correctAnswer = "xiaoying",
        keyboardKeys = listOf("x", "i", "a", "o", "y", "n", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "效应"
    ),
    Exercise(
        id = "u245_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 电影 带动 了 当地 的 旅游 效应",
        targetPinyin = "Zhèbù diànyǐng dàidòng le dāngdì de lǚyóu xiàoyìng",
        targetTranslation = "Film ini mendorong efek positif bagi pariwisata setempat.",
        options = listOf(
            "Film ini mendorong efek positif bagi pariwisata setempat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film ini mendorong efek positif bagi pariwisata setempat.",
        audioToSpeak = "这部电影带动了当地的旅游效应。"
    ),
    Exercise(
        id = "u245_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社区 定期 演练 如何 应对 突发 事件",
        targetPinyin = "Shèqū dìngqī yǎnliàn rúhé yìngduì tūfā shìjiàn",
        targetTranslation = "Komunitas rutin berlatih cara menangani kejadian darurat.",
        options = listOf(
            "Komunitas rutin berlatih cara menangani kejadian darurat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Komunitas rutin berlatih cara menangani kejadian darurat.",
        audioToSpeak = "社区定期演练如何应对突发事件。"
    ),
    Exercise(
        id = "u245_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这部 电影 带动 了 当地 的 旅游 效应",
        targetPinyin = "Zhèbù diànyǐng dàidòng le dāngdì de lǚyóu xiàoyìng",
        targetTranslation = "Film ini mendorong efek positif bagi pariwisata setempat.",
        sentenceWithBlank = "Arti dari 「爆发」 adalah ________.",
        options = listOf("meledak", "menyimpan persediaan", "gudang", "menyimpan data"),
        correctAnswer = "meledak",
        audioToSpeak = "这部电影带动了当地的旅游效应。"
    ),
    Exercise(
        id = "u245_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini mendorong efek positif bagi pariwisata setempat.",
        targetHanzi = "这部 电影 带动 了 当地 的 旅游 效应",
        targetPinyin = "Zhèbù diànyǐng dàidòng le dāngdì de lǚyóu xiàoyìng",
        wordChips = listOf("这部:Zhèbù", "带动:dàidòng", "当地:dāngdì", "旅游:lǚyóu", "的:de", "电影:diànyǐng", "效应:xiàoyìng", "了:le"),
        correctAnswer = "这部,电影,带动,了,当地,的,旅游,效应",
        illustrationRes = 0,
        audioToSpeak = "这部电影带动了当地的旅游效应。"
    ),
    Exercise(
        id = "u245_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Komunitas rutin berlatih cara menangani kejadian darurat.",
        targetHanzi = "社区 定期 演练 如何 应对 突发 事件",
        targetPinyin = "Shèqū dìngqī yǎnliàn rúhé yìngduì tūfā shìjiàn",
        wordChips = listOf("应对:yìngduì", "演练:yǎnliàn", "如何:rúhé", "社区:Shèqū", "事件:shìjiàn", "定期:dìngqī", "突发:tūfā"),
        correctAnswer = "社区,定期,演练,如何,应对,突发,事件",
        audioToSpeak = "社区定期演练如何应对突发事件。"
    )
)
