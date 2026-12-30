package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab134Stage2Part1Exercises = listOf(
    Exercise(
        id = "u134_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请买一张成人票。",
        targetPinyin = "Qǐng mǎi yìzhāng chéngrén piào.",
        targetTranslation = "Tolong beli satu tiket dewasa.",
        dialogueSpeakerText = "爷爷年纪已经大了。",
        dialogueSpeakerPinyin = "Yéye niánjì yǐjīng dàle.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("买:mǎi", "请:Qǐng", "票。:piào.", "一张:yìzhāng", "成人:chéngrén"),
        correctAnswer = "请,买,一张,成人,票。",
        audioToSpeak = "请买一张成人票。"
    ),
    Exercise(
        id = "u134_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷年纪已经大了。",
        targetPinyin = "Yéye niánjì yǐjīng dàle.",
        targetTranslation = "Usia kakek sudah tua.",
        dialogueSpeakerText = "请买一张成人票。",
        dialogueSpeakerPinyin = "Qǐng mǎi yìzhāng chéngrén piào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("年纪:niánjì", "大了。:dàle.", "已经:yǐjīng", "爷爷:Yéye"),
        correctAnswer = "爷爷,年纪,已经,大了。",
        audioToSpeak = "爷爷年纪已经大了。"
    ),
    Exercise(
        id = "u134_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请买一张成人票。",
        targetPinyin = "Qǐng mǎi yìzhāng chéngrén piào.",
        targetTranslation = "Tolong beli satu tiket dewasa.",
        sentenceWithBlank = "____ 买 一张 成人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "票。:piào.", "买:mǎi", "一张:yìzhāng"),
        correctAnswer = "请,票。",
        audioToSpeak = "请买一张成人票。"
    ),
    Exercise(
        id = "u134_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷年纪已经大了。",
        targetPinyin = "Yéye niánjì yǐjīng dàle.",
        targetTranslation = "Usia kakek sudah tua.",
        sentenceWithBlank = "____ 年纪 已经 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "大了。:dàle.", "年纪:niánjì", "已经:yǐjīng"),
        correctAnswer = "爷爷,大了。",
        audioToSpeak = "爷爷年纪已经大了。"
    ),
    Exercise(
        id = "u134_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成人",
        targetPinyin = "chéngrén",
        targetTranslation = "orang dewasa",
        correctAnswer = "orang dewasa",
        audioToSpeak = "成人",
        pictureOptions = listOf(
            PictureOption("u134_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u134_s2_p1_opt1_1", "orang dewasa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u134_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u134_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u134_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成员",
        targetPinyin = "chéngyuán",
        targetTranslation = "anggota",
        correctAnswer = "anggota",
        audioToSpeak = "成员",
        pictureOptions = listOf(
            PictureOption("u134_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u134_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u134_s2_p1_opt2_1", "anggota", "", R.drawable.art_work_clipboard, true),
            PictureOption("u134_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u134_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年纪",
        targetPinyin = "niánjì",
        targetTranslation = "usia, umur",
        correctAnswer = "usia, umur",
        audioToSpeak = "年纪",
        pictureOptions = listOf(
            PictureOption("u134_s2_p1_q3_pc1_opt3", "usia, umur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u134_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u134_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u134_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u134_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s2_p1_m3_1", "成人", "chéngrén", "orang dewasa"),
            MatchPairItem("u134_s2_p1_m3_2", "成员", "chéngyuán", "anggota"),
            MatchPairItem("u134_s2_p1_m3_3", "年纪", "niánjì", "usia, umur")
        )
    ),

    Exercise(
        id = "u134_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang dewasa",
        sentenceWithBlank = "成人 (________)",
        targetHanzi = "成人",
        targetPinyin = "chéngrén",
        correctAnswer = "chengren",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "r", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "成人"
    ),

    Exercise(
        id = "u134_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggota",
        sentenceWithBlank = "成员 (________)",
        targetHanzi = "成员",
        targetPinyin = "chéngyuán",
        correctAnswer = "chengyuan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "y", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "成员"
    ),

    Exercise(
        id = "u134_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 买 一张 成人 票。",
        targetPinyin = "Qǐng mǎi yìzhāng chéngrén piào.",
        targetTranslation = "Tolong beli satu tiket dewasa.",
        correctAnswer = "Tolong beli satu tiket dewasa.",
        audioToSpeak = "请买一张成人票。",
        options = listOf(
            "Tolong beli satu tiket dewasa.",
            "Setiap anggota keluarga kami sangat rukun.",
            "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
            "Proyek memasuki tahap baru."
        )
    ),

    Exercise(
        id = "u134_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 年纪 已经 大了。",
        targetPinyin = "Yéye niánjì yǐjīng dàle.",
        targetTranslation = "Usia kakek sudah tua.",
        correctAnswer = "Usia kakek sudah tua.",
        illustrationRes = 0,
        audioToSpeak = "爷爷年纪已经大了。",
        options = listOf(
            "Usia kakek sudah tua.",
            "Tanaman membutuhkan sinar matahari untuk tumbuh.",
            "Liburan diperpanjang dua hari karena faktor cuaca.",
            "Setiap tahap kehidupan memiliki keindahan yang berbeda."
        )
    ),

    Exercise(
        id = "u134_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong beli satu tiket dewasa.",
        targetHanzi = "请 买 一张 成人 票。",
        targetPinyin = "Qǐng mǎi yìzhāng chéngrén piào.",
        wordChips = listOf("买:mǎi", "请:Qǐng", "票。:piào.", "一张:yìzhāng", "成人:chéngrén"),
        correctAnswer = "请,买,一张,成人,票。",
        illustrationRes = 0,
        audioToSpeak = "请买一张成人票。"
    ),

    Exercise(
        id = "u134_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Usia kakek sudah tua.",
        targetHanzi = "爷爷 年纪 已经 大了。",
        targetPinyin = "Yéye niánjì yǐjīng dàle.",
        wordChips = listOf("年纪:niánjì", "大了。:dàle.", "已经:yǐjīng", "爷爷:Yéye"),
        correctAnswer = "爷爷,年纪,已经,大了。",
        audioToSpeak = "爷爷年纪已经大了。"
    )
)

val bab134Stage2Part2Exercises = listOf(
    Exercise(
        id = "u134_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成员",
        targetPinyin = "chéngyuán",
        targetTranslation = "anggota",
        correctAnswer = "anggota",
        audioToSpeak = "成员",
        pictureOptions = listOf(
            PictureOption("u134_s2_p2_opt1_1", "anggota", "", R.drawable.art_work_clipboard, true),
            PictureOption("u134_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u134_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u134_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u134_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年纪",
        targetPinyin = "niánjì",
        targetTranslation = "usia, umur",
        correctAnswer = "usia, umur",
        audioToSpeak = "年纪",
        pictureOptions = listOf(
            PictureOption("u134_s2_p2_opt2_1", "usia, umur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u134_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u134_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u134_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u134_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成人",
        targetPinyin = "chéngrén",
        targetTranslation = "orang dewasa",
        correctAnswer = "orang dewasa",
        audioToSpeak = "成人",
        pictureOptions = listOf(
            PictureOption("u134_s2_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u134_s2_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u134_s2_p2_q3_pc1_opt3", "orang dewasa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u134_s2_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u134_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s2_p2_m3_1", "成人", "chéngrén", "orang dewasa"),
            MatchPairItem("u134_s2_p2_m3_2", "成员", "chéngyuán", "anggota"),
            MatchPairItem("u134_s2_p2_m3_3", "年纪", "niánjì", "usia, umur")
        )
    ),

    Exercise(
        id = "u134_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggota",
        sentenceWithBlank = "成员 (________)",
        targetHanzi = "成员",
        targetPinyin = "chéngyuán",
        correctAnswer = "chengyuan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "y", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "成员"
    ),

    Exercise(
        id = "u134_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "usia, umur",
        sentenceWithBlank = "年纪 (________)",
        targetHanzi = "年纪",
        targetPinyin = "niánjì",
        correctAnswer = "nianji",
        keyboardKeys = listOf("n", "i", "a", "j", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "年纪"
    ),

    Exercise(
        id = "u134_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 家庭的 每个 成员 都很 和睦。",
        targetPinyin = "Wǒmen jiātíngde měigè chéngyuán dōuhěn hémù.",
        targetTranslation = "Setiap anggota keluarga kami sangat rukun.",
        correctAnswer = "Setiap anggota keluarga kami sangat rukun.",
        audioToSpeak = "我们家庭的每个成员都很和睦。",
        options = listOf(
            "Setiap anggota keluarga kami sangat rukun.",
            "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
            "Proyek memasuki tahap baru.",
            "Tanaman membutuhkan sinar matahari untuk tumbuh."
        )
    ),

    Exercise(
        id = "u134_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 奶奶 年纪 大了， 但身体 很棒。",
        targetPinyin = "Suīrán nǎinai niánjì dàle, dànshēntǐ hěnbàng.",
        targetTranslation = "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
        correctAnswer = "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
        illustrationRes = 0,
        audioToSpeak = "虽然奶奶年纪大了，但身体很棒。",
        options = listOf(
            "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
            "Liburan diperpanjang dua hari karena faktor cuaca.",
            "Setiap tahap kehidupan memiliki keindahan yang berbeda.",
            "Tolong sampaikan salam saya."
        )
    ),

    Exercise(
        id = "u134_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap anggota keluarga kami sangat rukun.",
        targetHanzi = "我们 家庭的 每个 成员 都很 和睦。",
        targetPinyin = "Wǒmen jiātíngde měigè chéngyuán dōuhěn hémù.",
        wordChips = listOf("和睦。:hémù.", "家庭的:jiātíngde", "每个:měigè", "成员:chéngyuán", "都很:dōuhěn", "我们:Wǒmen"),
        correctAnswer = "我们,家庭的,每个,成员,都很,和睦。",
        illustrationRes = 0,
        audioToSpeak = "我们家庭的每个成员都很和睦。"
    ),

    Exercise(
        id = "u134_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
        targetHanzi = "虽然 奶奶 年纪 大了， 但身体 很棒。",
        targetPinyin = "Suīrán nǎinai niánjì dàle, dànshēntǐ hěnbàng.",
        wordChips = listOf("年纪:niánjì", "大了，:dàle,", "虽然:Suīrán", "但身体:dànshēntǐ", "奶奶:nǎinai", "很棒。:hěnbàng."),
        correctAnswer = "虽然,奶奶,年纪,大了，,但身体,很棒。",
        audioToSpeak = "虽然奶奶年纪大了，但身体很棒。"
    )
)
