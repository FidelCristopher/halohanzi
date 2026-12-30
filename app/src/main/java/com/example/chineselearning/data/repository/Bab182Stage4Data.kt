package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage4Part1Exercises = listOf(
    Exercise(
        id = "u182_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机连接了网络。",
        targetPinyin = "Shǒujī liánjiē le wǎngluò.",
        targetTranslation = "Ponsel sudah terhubung ke jaringan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("网络。:wǎngluò.", "了:le", "手机:Shǒujī", "连接:liánjiē"),
        correctAnswer = "手机,连接,了,网络。",
        audioToSpeak = "手机连接了网络。"
    ),
    Exercise(
        id = "u182_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间接近十点了。",
        targetPinyin = "Shíjiān jiējìn shídiǎn le.",
        targetTranslation = "Waktunya sudah mendekati pukul sepuluh.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时间:Shíjiān", "十点:shídiǎn", "了。:le.", "接近:jiējìn"),
        correctAnswer = "时间,接近,十点,了。",
        audioToSpeak = "时间接近十点了。"
    ),
    Exercise(
        id = "u182_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机连接了网络。",
        targetPinyin = "Shǒujī liánjiē le wǎngluò.",
        targetTranslation = "Ponsel sudah terhubung ke jaringan.",
        sentenceWithBlank = "____ 连接 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "网络。:wǎngluò.", "了:le", "连接:liánjiē"),
        correctAnswer = "手机,网络。",
        audioToSpeak = "手机连接了网络。"
    ),
    Exercise(
        id = "u182_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间接近十点了。",
        targetPinyin = "Shíjiān jiējìn shídiǎn le.",
        targetTranslation = "Waktunya sudah mendekati pukul sepuluh.",
        sentenceWithBlank = "____ 接近 十点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "了。:le.", "十点:shídiǎn", "接近:jiējìn"),
        correctAnswer = "时间,了。",
        audioToSpeak = "时间接近十点了。"
    ),
    Exercise(
        id = "u182_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连接",
        targetPinyin = "liánjiē",
        targetTranslation = "menghubungkan, menyambung",
        correctAnswer = "menghubungkan, menyambung",
        audioToSpeak = "连接",
        pictureOptions = listOf(
            PictureOption("u182_s4_p1_opt1_1", "menghubungkan, menyambung", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u182_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u182_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u182_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u182_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接近",
        targetPinyin = "jiējìn",
        targetTranslation = "mendekati, hampir",
        correctAnswer = "mendekati, hampir",
        audioToSpeak = "接近",
        pictureOptions = listOf(
            PictureOption("u182_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u182_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u182_s4_p1_opt2_1", "mendekati, hampir", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u182_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u182_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "带动",
        targetPinyin = "dàidòng",
        targetTranslation = "mendorong, menggerakkan",
        correctAnswer = "mendorong, menggerakkan",
        audioToSpeak = "带动",
        pictureOptions = listOf(
            PictureOption("u182_s4_p1_q3_pc1_opt3", "mendorong, menggerakkan", "", R.drawable.art_trans_go, true),
            PictureOption("u182_s4_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u182_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s4_p1_m3_1", "连接", "liánjiē", "menghubungkan, menyambung"),
            MatchPairItem("u182_s4_p1_m3_2", "接近", "jiējìn", "mendekati, hampir"),
            MatchPairItem("u182_s4_p1_m3_3", "带动", "dàidòng", "mendorong, menggerakkan")
        )
    ),

    Exercise(
        id = "u182_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghubungkan, menyambung",
        sentenceWithBlank = "连接 (________)",
        targetHanzi = "连接",
        targetPinyin = "liánjiē",
        correctAnswer = "lianjie",
        keyboardKeys = listOf("l", "i", "a", "n", "j", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "连接"
    ),

    Exercise(
        id = "u182_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendekati, hampir",
        sentenceWithBlank = "接近 (________)",
        targetHanzi = "接近",
        targetPinyin = "jiējìn",
        correctAnswer = "jiejin",
        keyboardKeys = listOf("j", "i", "e", "n", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "接近"
    ),

    Exercise(
        id = "u182_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 连接 了 网络。",
        targetPinyin = "Shǒujī liánjiē le wǎngluò.",
        targetTranslation = "Ponsel sudah terhubung ke jaringan.",
        correctAnswer = "Ponsel sudah terhubung ke jaringan.",
        audioToSpeak = "手机连接了网络。",
        options = listOf(
            "Ponsel sudah terhubung ke jaringan.",
            "Bagaimana kalau kita pergi besok?",
            "Kalau bukan karena kamu, saya pasti sudah lupa.",
            "Pakai baju lebih tebal, kalau tidak bisa masuk angin."
        )
    ),

    Exercise(
        id = "u182_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 接近 十点 了。",
        targetPinyin = "Shíjiān jiējìn shídiǎn le.",
        targetTranslation = "Waktunya sudah mendekati pukul sepuluh.",
        correctAnswer = "Waktunya sudah mendekati pukul sepuluh.",
        illustrationRes = 0,
        audioToSpeak = "时间接近十点了。",
        options = listOf(
            "Waktunya sudah mendekati pukul sepuluh.",
            "Pariwisata mendorong perkembangan daerah setempat.",
            "Tolong simpan tiket ini.",
            "Saya mendengarkan lagu ini berulang kali."
        )
    ),

    Exercise(
        id = "u182_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel sudah terhubung ke jaringan.",
        targetHanzi = "手机 连接 了 网络。",
        targetPinyin = "Shǒujī liánjiē le wǎngluò.",
        wordChips = listOf("网络。:wǎngluò.", "了:le", "手机:Shǒujī", "连接:liánjiē"),
        correctAnswer = "手机,连接,了,网络。",
        illustrationRes = 0,
        audioToSpeak = "手机连接了网络。"
    ),

    Exercise(
        id = "u182_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktunya sudah mendekati pukul sepuluh.",
        targetHanzi = "时间 接近 十点 了。",
        targetPinyin = "Shíjiān jiējìn shídiǎn le.",
        wordChips = listOf("时间:Shíjiān", "十点:shídiǎn", "了。:le.", "接近:jiējìn"),
        correctAnswer = "时间,接近,十点,了。",
        audioToSpeak = "时间接近十点了。"
    )
)

val bab182Stage4Part2Exercises = listOf(
    Exercise(
        id = "u182_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接近",
        targetPinyin = "jiējìn",
        targetTranslation = "mendekati, hampir",
        correctAnswer = "mendekati, hampir",
        audioToSpeak = "接近",
        pictureOptions = listOf(
            PictureOption("u182_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u182_s4_p2_opt1_1", "mendekati, hampir", "", R.drawable.art_digi_camera, true),
            PictureOption("u182_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u182_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "带动",
        targetPinyin = "dàidòng",
        targetTranslation = "mendorong, menggerakkan",
        correctAnswer = "mendorong, menggerakkan",
        audioToSpeak = "带动",
        pictureOptions = listOf(
            PictureOption("u182_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u182_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s4_p2_opt2_1", "mendorong, menggerakkan", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u182_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连接",
        targetPinyin = "liánjiē",
        targetTranslation = "menghubungkan, menyambung",
        correctAnswer = "menghubungkan, menyambung",
        audioToSpeak = "连接",
        pictureOptions = listOf(
            PictureOption("u182_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s4_p2_q3_pc1_opt2", "menghubungkan, menyambung", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u182_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u182_s4_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u182_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s4_p2_m3_1", "连接", "liánjiē", "menghubungkan, menyambung"),
            MatchPairItem("u182_s4_p2_m3_2", "接近", "jiējìn", "mendekati, hampir"),
            MatchPairItem("u182_s4_p2_m3_3", "带动", "dàidòng", "mendorong, menggerakkan")
        )
    ),

    Exercise(
        id = "u182_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendekati, hampir",
        sentenceWithBlank = "接近 (________)",
        targetHanzi = "接近",
        targetPinyin = "jiējìn",
        correctAnswer = "jiejin",
        keyboardKeys = listOf("j", "i", "e", "n", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "接近"
    ),

    Exercise(
        id = "u182_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong, menggerakkan",
        sentenceWithBlank = "带动 (________)",
        targetHanzi = "带动",
        targetPinyin = "dàidòng",
        correctAnswer = "daidong",
        keyboardKeys = listOf("d", "a", "i", "o", "n", "g", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "带动"
    ),

    Exercise(
        id = "u182_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 桥 连接 两 个 城市。",
        targetPinyin = "Zhèzuò qiáo liánjiē liǎng gè chéngshí.",
        targetTranslation = "Jembatan ini menghubungkan dua kota.",
        correctAnswer = "Jembatan ini menghubungkan dua kota.",
        audioToSpeak = "这座桥连接两个城市。",
        options = listOf(
            "Jembatan ini menghubungkan dua kota.",
            "Kalau bukan karena kamu, saya pasti sudah lupa.",
            "Pakai baju lebih tebal, kalau tidak bisa masuk angin.",
            "Ponsel sudah terhubung ke jaringan."
        )
    ),

    Exercise(
        id = "u182_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "旅游业 带动 了 当地 的 发展。",
        targetPinyin = "Lǚyóuyè dàidòng le dāngdì de fāzhǎn.",
        targetTranslation = "Pariwisata mendorong perkembangan daerah setempat.",
        correctAnswer = "Pariwisata mendorong perkembangan daerah setempat.",
        illustrationRes = 0,
        audioToSpeak = "旅游业带动了当地的发展。",
        options = listOf(
            "Pariwisata mendorong perkembangan daerah setempat.",
            "Tolong simpan tiket ini.",
            "Saya mendengarkan lagu ini berulang kali.",
            "Tolong bantu saya menyalin dokumen ini."
        )
    ),

    Exercise(
        id = "u182_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jembatan ini menghubungkan dua kota.",
        targetHanzi = "这座 桥 连接 两 个 城市。",
        targetPinyin = "Zhèzuò qiáo liánjiē liǎng gè chéngshí.",
        wordChips = listOf("这座:Zhèzuò", "连接:liánjiē", "城市。:chéngshí.", "两:liǎng", "桥:qiáo", "个:gè"),
        correctAnswer = "这座,桥,连接,两,个,城市。",
        illustrationRes = 0,
        audioToSpeak = "这座桥连接两个城市。"
    ),

    Exercise(
        id = "u182_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pariwisata mendorong perkembangan daerah setempat.",
        targetHanzi = "旅游业 带动 了 当地 的 发展。",
        targetPinyin = "Lǚyóuyè dàidòng le dāngdì de fāzhǎn.",
        wordChips = listOf("旅游业:Lǚyóuyè", "了:le", "的:de", "当地:dāngdì", "带动:dàidòng", "发展。:fāzhǎn."),
        correctAnswer = "旅游业,带动,了,当地,的,发展。",
        audioToSpeak = "旅游业带动了当地的发展。"
    )
)
