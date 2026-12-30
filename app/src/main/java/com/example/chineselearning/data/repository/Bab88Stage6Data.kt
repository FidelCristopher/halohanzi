package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage6Part1Exercises = listOf(
    Exercise(
        id = "u88_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这碗汤太咸了。",
        targetPinyin = "Zhèwǎn tāng tài xián le.",
        targetTranslation = "Sup ini terlalu asin.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "这碗:Zhèwǎn", "咸:xián", "汤:tāng", "太:tài"),
        correctAnswer = "这碗,汤,太,咸,了。",
        audioToSpeak = "这碗汤太咸了。"
    ),
    Exercise(
        id = "u88_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "鱼汤非常鲜。",
        targetPinyin = "Yú tāng fēicháng xiān.",
        targetTranslation = "Sup ikannya sangat gurih.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("鱼:Yú", "汤:tāng", "鲜。:xiān.", "非常:fēicháng"),
        correctAnswer = "鱼,汤,非常,鲜。",
        audioToSpeak = "鱼汤非常鲜。"
    ),
    Exercise(
        id = "u88_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这碗汤太咸了。",
        targetPinyin = "Zhèwǎn tāng tài xián le.",
        targetTranslation = "Sup ini terlalu asin.",
        sentenceWithBlank = "____ 汤 太 咸 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这碗:Zhèwǎn", "了。:le.", "咸:xián", "汤:tāng"),
        correctAnswer = "这碗,了。",
        audioToSpeak = "这碗汤太咸了。"
    ),
    Exercise(
        id = "u88_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "鱼汤非常鲜。",
        targetPinyin = "Yú tāng fēicháng xiān.",
        targetTranslation = "Sup ikannya sangat gurih.",
        sentenceWithBlank = "____ 汤 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("鱼:Yú", "鲜。:xiān.", "汤:tāng", "非常:fēicháng"),
        correctAnswer = "鱼,鲜。",
        audioToSpeak = "鱼汤非常鲜。"
    ),
    Exercise(
        id = "u88_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咸",
        targetPinyin = "xián",
        targetTranslation = "Asin",
        correctAnswer = "Asin",
        audioToSpeak = "咸",
        pictureOptions = listOf(
            PictureOption("u88_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u88_s6_p1_opt1_1", "Asin", "", R.drawable.art_log_question, true),
            PictureOption("u88_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u88_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u88_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜",
        targetPinyin = "xiān",
        targetTranslation = "Segar / gurih",
        correctAnswer = "Segar / gurih",
        audioToSpeak = "鲜",
        pictureOptions = listOf(
            PictureOption("u88_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u88_s6_p1_opt2_1", "Segar / gurih", "", R.drawable.art_cal_today, true),
            PictureOption("u88_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u88_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盐",
        targetPinyin = "yán",
        targetTranslation = "Garam",
        correctAnswer = "Garam",
        audioToSpeak = "盐",
        pictureOptions = listOf(
            PictureOption("u88_s6_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u88_s6_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u88_s6_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u88_s6_p1_q3_pc1_opt4", "Garam", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u88_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s6_p1_m3_1", "咸", "xián", "Asin"),
            MatchPairItem("u88_s6_p1_m3_2", "鲜", "xiān", "Segar / gurih"),
            MatchPairItem("u88_s6_p1_m3_3", "盐", "yán", "Garam")
        )
    ),

    Exercise(
        id = "u88_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Asin",
        sentenceWithBlank = "咸 (________)",
        targetHanzi = "咸",
        targetPinyin = "xián",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "咸"
    ),

    Exercise(
        id = "u88_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Segar / gurih",
        sentenceWithBlank = "鲜 (________)",
        targetHanzi = "鲜",
        targetPinyin = "xiān",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "鲜"
    ),

    Exercise(
        id = "u88_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这碗 汤 太 咸 了。",
        targetPinyin = "Zhèwǎn tāng tài xián le.",
        targetTranslation = "Sup ini terlalu asin.",
        correctAnswer = "Sup ini terlalu asin.",
        audioToSpeak = "这碗汤太咸了。",
        options = listOf(
            "Sup ini terlalu asin.",
            "Nasinya sungguh harum!",
            "Saya paling suka kue rasa stroberi.",
            "Dari dapur tercium aroma harum."
        )
    ),

    Exercise(
        id = "u88_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "鱼 汤 非常 鲜。",
        targetPinyin = "Yú tāng fēicháng xiān.",
        targetTranslation = "Sup ikannya sangat gurih.",
        correctAnswer = "Sup ikannya sangat gurih.",
        illustrationRes = 0,
        audioToSpeak = "鱼汤非常鲜。",
        options = listOf(
            "Sup ikannya sangat gurih.",
            "Sup ini terlalu asin.",
            "Tolong bantu saya ambil sedikit garam.",
            "Saat memasak taruh sedikit garam saja."
        )
    ),

    Exercise(
        id = "u88_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sup ini terlalu asin.",
        targetHanzi = "这碗 汤 太 咸 了。",
        targetPinyin = "Zhèwǎn tāng tài xián le.",
        wordChips = listOf("了。:le.", "这碗:Zhèwǎn", "咸:xián", "汤:tāng", "太:tài"),
        correctAnswer = "这碗,汤,太,咸,了。",
        illustrationRes = 0,
        audioToSpeak = "这碗汤太咸了。"
    ),

    Exercise(
        id = "u88_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sup ikannya sangat gurih.",
        targetHanzi = "鱼 汤 非常 鲜。",
        targetPinyin = "Yú tāng fēicháng xiān.",
        wordChips = listOf("鱼:Yú", "汤:tāng", "鲜。:xiān.", "非常:fēicháng"),
        correctAnswer = "鱼,汤,非常,鲜。",
        audioToSpeak = "鱼汤非常鲜。"
    )
)

val bab88Stage6Part2Exercises = listOf(
    Exercise(
        id = "u88_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜",
        targetPinyin = "xiān",
        targetTranslation = "Segar / gurih",
        correctAnswer = "Segar / gurih",
        audioToSpeak = "鲜",
        pictureOptions = listOf(
            PictureOption("u88_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u88_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u88_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u88_s6_p2_opt1_1", "Segar / gurih", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u88_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盐",
        targetPinyin = "yán",
        targetTranslation = "Garam",
        correctAnswer = "Garam",
        audioToSpeak = "盐",
        pictureOptions = listOf(
            PictureOption("u88_s6_p2_opt2_1", "Garam", "", R.drawable.art_rel_care, true),
            PictureOption("u88_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u88_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u88_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u88_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咸",
        targetPinyin = "xián",
        targetTranslation = "Asin",
        correctAnswer = "Asin",
        audioToSpeak = "咸",
        pictureOptions = listOf(
            PictureOption("u88_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u88_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u88_s6_p2_q3_pc1_opt4", "Asin", "", R.drawable.art_log_question, true),
            PictureOption("u88_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u88_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s6_p2_m3_1", "咸", "xián", "Asin"),
            MatchPairItem("u88_s6_p2_m3_2", "鲜", "xiān", "Segar / gurih"),
            MatchPairItem("u88_s6_p2_m3_3", "盐", "yán", "Garam")
        )
    ),

    Exercise(
        id = "u88_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Segar / gurih",
        sentenceWithBlank = "鲜 (________)",
        targetHanzi = "鲜",
        targetPinyin = "xiān",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "鲜"
    ),

    Exercise(
        id = "u88_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Garam",
        sentenceWithBlank = "盐 (________)",
        targetHanzi = "盐",
        targetPinyin = "yán",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "盐"
    ),

    Exercise(
        id = "u88_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 拿 一点 盐。",
        targetPinyin = "Qǐng bāng wǒ ná yìdiǎn yán.",
        targetTranslation = "Tolong bantu saya ambil sedikit garam.",
        correctAnswer = "Tolong bantu saya ambil sedikit garam.",
        audioToSpeak = "请帮我拿一点盐。",
        options = listOf(
            "Tolong bantu saya ambil sedikit garam.",
            "Saya paling suka kue rasa stroberi.",
            "Dari dapur tercium aroma harum.",
            "Masakan ini terlalu pedas."
        )
    ),

    Exercise(
        id = "u88_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做菜 的 时候 少 放 盐。",
        targetPinyin = "Zuòcài de shíhou shǎo fàng yán.",
        targetTranslation = "Saat memasak taruh sedikit garam saja.",
        correctAnswer = "Saat memasak taruh sedikit garam saja.",
        illustrationRes = 0,
        audioToSpeak = "做菜的时候少放盐。",
        options = listOf(
            "Saat memasak taruh sedikit garam saja.",
            "Sup ikannya sangat gurih.",
            "Tolong bantu saya ambil sedikit garam.",
            "Air di dalam gelas sudah penuh."
        )
    ),

    Exercise(
        id = "u88_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya ambil sedikit garam.",
        targetHanzi = "请 帮 我 拿 一点 盐。",
        targetPinyin = "Qǐng bāng wǒ ná yìdiǎn yán.",
        wordChips = listOf("帮:bāng", "盐。:yán.", "我:wǒ", "拿:ná", "一点:yìdiǎn", "请:Qǐng"),
        correctAnswer = "请,帮,我,拿,一点,盐。",
        illustrationRes = 0,
        audioToSpeak = "请帮我拿一点盐。"
    ),

    Exercise(
        id = "u88_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat memasak taruh sedikit garam saja.",
        targetHanzi = "做菜 的 时候 少 放 盐。",
        targetPinyin = "Zuòcài de shíhou shǎo fàng yán.",
        wordChips = listOf("少:shǎo", "的:de", "时候:shíhou", "放:fàng", "盐。:yán.", "做菜:Zuòcài"),
        correctAnswer = "做菜,的,时候,少,放,盐。",
        audioToSpeak = "做菜的时候少放盐。"
    )
)
