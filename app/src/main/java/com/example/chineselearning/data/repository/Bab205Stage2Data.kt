package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab205Stage2Part1Exercises = listOf(
    Exercise(
        id = "u205_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "评委们对她的创意表示高度赞赏",
        targetPinyin = "Píngwěi men duì tā de chuàngyì biǎoshì gāodù zànshǎng",
        targetTranslation = "Para juri menyampaikan apresiasi tinggi pada kreativitasnya.",
        dialogueSpeakerText = "大家一致赞同这个切实可行的提议",
        dialogueSpeakerPinyin = "Dàjiā yízhì zàntóng zhège qièshí kěxíng de tíyì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("创意:chuàngyì", "高度:gāodù", "表示:biǎoshì", "她:tā", "评委:Píngwěi", "的:de", "们:men", "对:duì", "赞赏:zànshǎng"),
        correctAnswer = "评委,们,对,她,的,创意,表示,高度,赞赏",
        audioToSpeak = "评委们对她的创意表示高度赞赏"
    ),
    Exercise(
        id = "u205_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家一致赞同这个切实可行的提议",
        targetPinyin = "Dàjiā yízhì zàntóng zhège qièshí kěxíng de tíyì",
        targetTranslation = "Semua serempak menyetujui usulan yang layak ini.",
        dialogueSpeakerText = "评委们对她的创意表示高度赞赏",
        dialogueSpeakerPinyin = "Píngwěi men duì tā de chuàngyì biǎoshì gāodù zànshǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一致:yízhì", "切实:qièshí", "这个:zhège", "可行:kěxíng", "大家:Dàjiā", "提议:tíyì", "赞同:zàntóng", "的:de"),
        correctAnswer = "大家,一致,赞同,这个,切实,可行,的,提议",
        audioToSpeak = "大家一致赞同这个切实可行的提议"
    ),
    Exercise(
        id = "u205_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "评委们对她的创意表示高度赞赏",
        targetPinyin = "Píngwěi men duì tā de chuàngyì biǎoshì gāodù zànshǎng",
        targetTranslation = "Para juri menyampaikan apresiasi tinggi pada kreativitasnya.",
        sentenceWithBlank = "____ 们 对 她 的 创意 表示 高度 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("评委:Píngwěi", "赞赏:zànshǎng", "创意:chuàngyì", "高度:gāodù"),
        correctAnswer = "评委,赞赏",
        audioToSpeak = "评委们对她的创意表示高度赞赏"
    ),
    Exercise(
        id = "u205_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家一致赞同这个切实可行的提议",
        targetPinyin = "Dàjiā yízhì zàntóng zhège qièshí kěxíng de tíyì",
        targetTranslation = "Semua serempak menyetujui usulan yang layak ini.",
        sentenceWithBlank = "____ 一致 赞同 这个 切实 可行 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "提议:tíyì", "一致:yízhì", "切实:qièshí"),
        correctAnswer = "大家,提议",
        audioToSpeak = "大家一致赞同这个切实可行的提议"
    ),
    Exercise(
        id = "u205_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赞赏",
        targetPinyin = "zànshǎng",
        targetTranslation = "mengapresiasi / memuji",
        correctAnswer = "mengapresiasi / memuji",
        audioToSpeak = "赞赏",
        pictureOptions = listOf(
            PictureOption("u205_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u205_s2_p1_opt1_1", "mengapresiasi / memuji", "", R.drawable.art_eval_trophy, true),
            PictureOption("u205_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u205_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u205_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赞同",
        targetPinyin = "zàntóng",
        targetTranslation = "menyetujui / sependapat",
        correctAnswer = "menyetujui / sependapat",
        audioToSpeak = "赞同",
        pictureOptions = listOf(
            PictureOption("u205_s2_p1_opt2_1", "menyetujui / sependapat", "", R.drawable.art_pos_right, true),
            PictureOption("u205_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u205_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u205_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u205_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期望",
        targetPinyin = "qīwàng",
        targetTranslation = "harapan / ekspektasi",
        correctAnswer = "harapan / ekspektasi",
        audioToSpeak = "期望",
        pictureOptions = listOf(
            PictureOption("u205_s2_p1_q3_pc1_opt1", "harapan / ekspektasi", "", R.drawable.art_gram_future, true),
            PictureOption("u205_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u205_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u205_s2_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u205_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s2_p1_m3_1", "赞赏", "zànshǎng", "mengapresiasi / memuji"),
            MatchPairItem("u205_s2_p1_m3_2", "赞同", "zàntóng", "menyetujui / sependapat"),
            MatchPairItem("u205_s2_p1_m3_3", "期望", "qīwàng", "harapan / ekspektasi")
        )
    ),

    Exercise(
        id = "u205_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapresiasi / memuji",
        sentenceWithBlank = "赞赏 (________)",
        targetHanzi = "赞赏",
        targetPinyin = "zànshǎng",
        correctAnswer = "zanshang",
        keyboardKeys = listOf("z", "a", "n", "s", "h", "g", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "赞赏"
    ),

    Exercise(
        id = "u205_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetujui / sependapat",
        sentenceWithBlank = "赞同 (________)",
        targetHanzi = "赞同",
        targetPinyin = "zàntóng",
        correctAnswer = "zantong",
        keyboardKeys = listOf("z", "a", "n", "t", "o", "g", "e", "i", "u", "h", "s", "l"),
        audioToSpeak = "赞同"
    ),

    Exercise(
        id = "u205_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "评委 们 对 她 的 创意 表示 高度 赞赏",
        targetPinyin = "Píngwěi men duì tā de chuàngyì biǎoshì gāodù zànshǎng",
        targetTranslation = "Para juri menyampaikan apresiasi tinggi pada kreativitasnya.",
        correctAnswer = "Para juri menyampaikan apresiasi tinggi pada kreativitasnya.",
        audioToSpeak = "评委们对她的创意表示高度赞赏",
        options = listOf(
            "Para juri menyampaikan apresiasi tinggi pada kreativitasnya.",
            "Saya pasti berusaha agar tidak mengecewakan harapan orang tua.",
            "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
            "Di lomba kali ini peringkat tim kita naik tiga posisi."
        )
    ),

    Exercise(
        id = "u205_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 一致 赞同 这个 切实 可行 的 提议",
        targetPinyin = "Dàjiā yízhì zàntóng zhège qièshí kěxíng de tíyì",
        targetTranslation = "Semua serempak menyetujui usulan yang layak ini.",
        correctAnswer = "Semua serempak menyetujui usulan yang layak ini.",
        illustrationRes = 0,
        audioToSpeak = "大家一致赞同这个切实可行的提议",
        options = listOf(
            "Semua serempak menyetujui usulan yang layak ini.",
            "Jalan ini dinamai menurut nama seorang ilmuwan.",
            "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.",
            "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru."
        )
    ),

    Exercise(
        id = "u205_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para juri menyampaikan apresiasi tinggi pada kreativitasnya.",
        targetHanzi = "评委 们 对 她 的 创意 表示 高度 赞赏",
        targetPinyin = "Píngwěi men duì tā de chuàngyì biǎoshì gāodù zànshǎng",
        wordChips = listOf("创意:chuàngyì", "高度:gāodù", "表示:biǎoshì", "她:tā", "评委:Píngwěi", "的:de", "们:men", "对:duì", "赞赏:zànshǎng"),
        correctAnswer = "评委,们,对,她,的,创意,表示,高度,赞赏",
        illustrationRes = 0,
        audioToSpeak = "评委们对她的创意表示高度赞赏"
    ),

    Exercise(
        id = "u205_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua serempak menyetujui usulan yang layak ini.",
        targetHanzi = "大家 一致 赞同 这个 切实 可行 的 提议",
        targetPinyin = "Dàjiā yízhì zàntóng zhège qièshí kěxíng de tíyì",
        wordChips = listOf("一致:yízhì", "切实:qièshí", "这个:zhège", "可行:kěxíng", "大家:Dàjiā", "提议:tíyì", "赞同:zàntóng", "的:de"),
        correctAnswer = "大家,一致,赞同,这个,切实,可行,的,提议",
        audioToSpeak = "大家一致赞同这个切实可行的提议"
    )
)

val bab205Stage2Part2Exercises = listOf(
    Exercise(
        id = "u205_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赞同",
        targetPinyin = "zàntóng",
        targetTranslation = "menyetujui / sependapat",
        correctAnswer = "menyetujui / sependapat",
        audioToSpeak = "赞同",
        pictureOptions = listOf(
            PictureOption("u205_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u205_s2_p2_opt1_1", "menyetujui / sependapat", "", R.drawable.art_pos_right, true),
            PictureOption("u205_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u205_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u205_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期望",
        targetPinyin = "qīwàng",
        targetTranslation = "harapan / ekspektasi",
        correctAnswer = "harapan / ekspektasi",
        audioToSpeak = "期望",
        pictureOptions = listOf(
            PictureOption("u205_s2_p2_opt2_1", "harapan / ekspektasi", "", R.drawable.art_gram_future, true),
            PictureOption("u205_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u205_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u205_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u205_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赞赏",
        targetPinyin = "zànshǎng",
        targetTranslation = "mengapresiasi / memuji",
        correctAnswer = "mengapresiasi / memuji",
        audioToSpeak = "赞赏",
        pictureOptions = listOf(
            PictureOption("u205_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u205_s2_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u205_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u205_s2_p2_q3_pc1_opt3", "mengapresiasi / memuji", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u205_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s2_p2_m3_1", "赞赏", "zànshǎng", "mengapresiasi / memuji"),
            MatchPairItem("u205_s2_p2_m3_2", "赞同", "zàntóng", "menyetujui / sependapat"),
            MatchPairItem("u205_s2_p2_m3_3", "期望", "qīwàng", "harapan / ekspektasi")
        )
    ),

    Exercise(
        id = "u205_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetujui / sependapat",
        sentenceWithBlank = "赞同 (________)",
        targetHanzi = "赞同",
        targetPinyin = "zàntóng",
        correctAnswer = "zantong",
        keyboardKeys = listOf("z", "a", "n", "t", "o", "g", "e", "i", "u", "h", "s", "l"),
        audioToSpeak = "赞同"
    ),

    Exercise(
        id = "u205_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harapan / ekspektasi",
        sentenceWithBlank = "期望 (________)",
        targetHanzi = "期望",
        targetPinyin = "qīwàng",
        correctAnswer = "qiwang",
        keyboardKeys = listOf("q", "i", "w", "a", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "期望"
    ),

    Exercise(
        id = "u205_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 一定 努力 不 辜负 父母 的 期望",
        targetPinyin = "Wǒ yídìng nǔlì bù gūfù fùmǔ de qīwàng",
        targetTranslation = "Saya pasti berusaha agar tidak mengecewakan harapan orang tua.",
        correctAnswer = "Saya pasti berusaha agar tidak mengecewakan harapan orang tua.",
        audioToSpeak = "我一定努力不辜负父母的期望",
        options = listOf(
            "Saya pasti berusaha agar tidak mengecewakan harapan orang tua.",
            "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
            "Di lomba kali ini peringkat tim kita naik tiga posisi.",
            "Jalan ini dinamai menurut nama seorang ilmuwan."
        )
    ),

    Exercise(
        id = "u205_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 非常 赞赏 他 独立 思考 的 能力",
        targetPinyin = "Lǎoshī fēicháng zànshǎng tā dúlì sīkǎo de nénglì",
        targetTranslation = "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
        correctAnswer = "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
        illustrationRes = 0,
        audioToSpeak = "老师非常赞赏他独立思考的能力",
        options = listOf(
            "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
            "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.",
            "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru.",
            "Kalau tidak tahu tanyalah, jangan diam karena gengsi."
        )
    ),

    Exercise(
        id = "u205_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pasti berusaha agar tidak mengecewakan harapan orang tua.",
        targetHanzi = "我 一定 努力 不 辜负 父母 的 期望",
        targetPinyin = "Wǒ yídìng nǔlì bù gūfù fùmǔ de qīwàng",
        wordChips = listOf("努力:nǔlì", "期望:qīwàng", "不:bù", "的:de", "父母:fùmǔ", "我:Wǒ", "辜负:gūfù", "一定:yídìng"),
        correctAnswer = "我,一定,努力,不,辜负,父母,的,期望",
        illustrationRes = 0,
        audioToSpeak = "我一定努力不辜负父母的期望"
    ),

    Exercise(
        id = "u205_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
        targetHanzi = "老师 非常 赞赏 他 独立 思考 的 能力",
        targetPinyin = "Lǎoshī fēicháng zànshǎng tā dúlì sīkǎo de nénglì",
        wordChips = listOf("老师:Lǎoshī", "能力:nénglì", "的:de", "他:tā", "独立:dúlì", "赞赏:zànshǎng", "思考:sīkǎo", "非常:fēicháng"),
        correctAnswer = "老师,非常,赞赏,他,独立,思考,的,能力",
        audioToSpeak = "老师非常赞赏他独立思考的能力"
    )
)
