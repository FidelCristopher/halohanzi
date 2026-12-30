package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab121Stage1Part1Exercises = listOf(
    Exercise(
        id = "u121_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "傍晚的天空很美。",
        targetPinyin = "Bàngwǎn de tiānkōng hěn měi.",
        targetTranslation = "Langit saat senja sangat indah.",
        dialogueSpeakerText = "他半夜才回到家。",
        dialogueSpeakerPinyin = "Tā bànyè cái huídào jiā.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("傍晚:Bàngwǎn", "美。:měi.", "天空:tiānkōng", "很:hěn", "的:de"),
        correctAnswer = "傍晚,的,天空,很,美。",
        audioToSpeak = "傍晚的天空很美。"
    ),
    Exercise(
        id = "u121_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他半夜才回到家。",
        targetPinyin = "Tā bànyè cái huídào jiā.",
        targetTranslation = "Dia baru pulang ke rumah tengah malam.",
        dialogueSpeakerText = "傍晚的天空很美。",
        dialogueSpeakerPinyin = "Bàngwǎn de tiānkōng hěn měi.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("家。:jiā.", "才:cái", "回到:huídào", "半夜:bànyè", "他:Tā"),
        correctAnswer = "他,半夜,才,回到,家。",
        audioToSpeak = "他半夜才回到家。"
    ),
    Exercise(
        id = "u121_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "傍晚的天空很美。",
        targetPinyin = "Bàngwǎn de tiānkōng hěn měi.",
        targetTranslation = "Langit saat senja sangat indah.",
        sentenceWithBlank = "____ 的 天空 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("傍晚:Bàngwǎn", "美。:měi.", "天空:tiānkōng", "很:hěn"),
        correctAnswer = "傍晚,美。",
        audioToSpeak = "傍晚的天空很美。"
    ),
    Exercise(
        id = "u121_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他半夜才回到家。",
        targetPinyin = "Tā bànyè cái huídào jiā.",
        targetTranslation = "Dia baru pulang ke rumah tengah malam.",
        sentenceWithBlank = "____ 半夜 才 回到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "家。:jiā.", "才:cái", "回到:huídào"),
        correctAnswer = "他,家。",
        audioToSpeak = "他半夜才回到家。"
    ),
    Exercise(
        id = "u121_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "傍晚",
        targetPinyin = "bàngwǎn",
        targetTranslation = "Senja / sore menjelang malam",
        correctAnswer = "Senja / sore menjelang malam",
        audioToSpeak = "傍晚",
        pictureOptions = listOf(
            PictureOption("u121_s1_p1_opt1_1", "Senja / sore menjelang malam", "", R.drawable.art_time_clock, true),
            PictureOption("u121_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u121_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u121_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u121_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "半夜",
        targetPinyin = "bànyè",
        targetTranslation = "Tengah malam",
        correctAnswer = "Tengah malam",
        audioToSpeak = "半夜",
        pictureOptions = listOf(
            PictureOption("u121_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u121_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u121_s1_p1_opt2_1", "Tengah malam", "", R.drawable.art_time_clock, true),
            PictureOption("u121_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u121_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年夜饭",
        targetPinyin = "niányèfàn",
        targetTranslation = "Makan malam Tahun Baru Imlek",
        correctAnswer = "Makan malam Tahun Baru Imlek",
        audioToSpeak = "年夜饭",
        pictureOptions = listOf(
            PictureOption("u121_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u121_s1_p1_q3_pc1_opt2", "Makan malam Tahun Baru Imlek", "", R.drawable.art_time_clock, true),
            PictureOption("u121_s1_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u121_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s1_p1_m3_1", "傍晚", "bàngwǎn", "Senja / sore menjelang malam"),
            MatchPairItem("u121_s1_p1_m3_2", "半夜", "bànyè", "Tengah malam"),
            MatchPairItem("u121_s1_p1_m3_3", "年夜饭", "niányèfàn", "Makan malam Tahun Baru Imlek")
        )
    ),

    Exercise(
        id = "u121_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Senja / sore menjelang malam",
        sentenceWithBlank = "傍晚 (________)",
        targetHanzi = "傍晚",
        targetPinyin = "bàngwǎn",
        correctAnswer = "bangwan",
        keyboardKeys = listOf("b", "a", "n", "g", "w", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "傍晚"
    ),

    Exercise(
        id = "u121_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tengah malam",
        sentenceWithBlank = "半夜 (________)",
        targetHanzi = "半夜",
        targetPinyin = "bànyè",
        correctAnswer = "banye",
        keyboardKeys = listOf("b", "a", "n", "y", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "半夜"
    ),

    Exercise(
        id = "u121_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 的 天空 很 美。",
        targetPinyin = "Bàngwǎn de tiānkōng hěn měi.",
        targetTranslation = "Langit saat senja sangat indah.",
        correctAnswer = "Langit saat senja sangat indah.",
        audioToSpeak = "傍晚的天空很美。",
        options = listOf(
            "Langit saat senja sangat indah.",
            "Harap yang bersangkutan sendiri datang mengambil barang.",
            "Ini adalah pendapat pribadi saya.",
            "Kita seharusnya belajar lebih peduli pada orang lain."
        )
    ),

    Exercise(
        id = "u121_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 半夜 才 回到 家。",
        targetPinyin = "Tā bànyè cái huídào jiā.",
        targetTranslation = "Dia baru pulang ke rumah tengah malam.",
        correctAnswer = "Dia baru pulang ke rumah tengah malam.",
        illustrationRes = 0,
        audioToSpeak = "他半夜才回到家。",
        options = listOf(
            "Dia baru pulang ke rumah tengah malam.",
            "Kita seharusnya belajar lebih peduli pada orang lain.",
            "Tolong jaga baik-baik informasi pribadi Anda.",
            "Saya bertemu seorang kenalan."
        )
    ),

    Exercise(
        id = "u121_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit saat senja sangat indah.",
        targetHanzi = "傍晚 的 天空 很 美。",
        targetPinyin = "Bàngwǎn de tiānkōng hěn měi.",
        wordChips = listOf("傍晚:Bàngwǎn", "美。:měi.", "天空:tiānkōng", "很:hěn", "的:de"),
        correctAnswer = "傍晚,的,天空,很,美。",
        illustrationRes = 0,
        audioToSpeak = "傍晚的天空很美。"
    ),

    Exercise(
        id = "u121_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia baru pulang ke rumah tengah malam.",
        targetHanzi = "他 半夜 才 回到 家。",
        targetPinyin = "Tā bànyè cái huídào jiā.",
        wordChips = listOf("家。:jiā.", "才:cái", "回到:huídào", "半夜:bànyè", "他:Tā"),
        correctAnswer = "他,半夜,才,回到,家。",
        audioToSpeak = "他半夜才回到家。"
    )
)

val bab121Stage1Part2Exercises = listOf(
    Exercise(
        id = "u121_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "半夜",
        targetPinyin = "bànyè",
        targetTranslation = "Tengah malam",
        correctAnswer = "Tengah malam",
        audioToSpeak = "半夜",
        pictureOptions = listOf(
            PictureOption("u121_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u121_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u121_s1_p2_opt1_1", "Tengah malam", "", R.drawable.art_time_clock, true),
            PictureOption("u121_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u121_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年夜饭",
        targetPinyin = "niányèfàn",
        targetTranslation = "Makan malam Tahun Baru Imlek",
        correctAnswer = "Makan malam Tahun Baru Imlek",
        audioToSpeak = "年夜饭",
        pictureOptions = listOf(
            PictureOption("u121_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u121_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u121_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s1_p2_opt2_1", "Makan malam Tahun Baru Imlek", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u121_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "傍晚",
        targetPinyin = "bàngwǎn",
        targetTranslation = "Senja / sore menjelang malam",
        correctAnswer = "Senja / sore menjelang malam",
        audioToSpeak = "傍晚",
        pictureOptions = listOf(
            PictureOption("u121_s1_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u121_s1_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u121_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u121_s1_p2_q3_pc1_opt1", "Senja / sore menjelang malam", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u121_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s1_p2_m3_1", "傍晚", "bàngwǎn", "Senja / sore menjelang malam"),
            MatchPairItem("u121_s1_p2_m3_2", "半夜", "bànyè", "Tengah malam"),
            MatchPairItem("u121_s1_p2_m3_3", "年夜饭", "niányèfàn", "Makan malam Tahun Baru Imlek")
        )
    ),

    Exercise(
        id = "u121_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tengah malam",
        sentenceWithBlank = "半夜 (________)",
        targetHanzi = "半夜",
        targetPinyin = "bànyè",
        correctAnswer = "banye",
        keyboardKeys = listOf("b", "a", "n", "y", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "半夜"
    ),

    Exercise(
        id = "u121_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makan malam Tahun Baru Imlek",
        sentenceWithBlank = "年夜饭 (________)",
        targetHanzi = "年夜饭",
        targetPinyin = "niányèfàn",
        correctAnswer = "nianyefan",
        keyboardKeys = listOf("n", "i", "a", "y", "e", "f", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "年夜饭"
    ),

    Exercise(
        id = "u121_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全家人 一起 吃 丰盛 的 年夜饭。",
        targetPinyin = "Quánjiārén yìqǐ chī fēngshèng de niányèfàn.",
        targetTranslation = "Seluruh keluarga makan malam Tahun Baru Imlek yang meriah bersama.",
        correctAnswer = "Seluruh keluarga makan malam Tahun Baru Imlek yang meriah bersama.",
        audioToSpeak = "全家人一起吃丰盛的年夜饭。",
        options = listOf(
            "Seluruh keluarga makan malam Tahun Baru Imlek yang meriah bersama.",
            "Ini adalah pendapat pribadi saya.",
            "Kita seharusnya belajar lebih peduli pada orang lain.",
            "Tolong jaga baik-baik informasi pribadi Anda."
        )
    ),

    Exercise(
        id = "u121_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 傍晚 去 公园 散步 吧。",
        targetPinyin = "Wǒmen bàngwǎn qù gōngyuán sànbù ba.",
        targetTranslation = "Mari kita jalan-jalan di taman saat senja.",
        correctAnswer = "Mari kita jalan-jalan di taman saat senja.",
        illustrationRes = 0,
        audioToSpeak = "我们傍晚去公园散步吧。",
        options = listOf(
            "Mari kita jalan-jalan di taman saat senja.",
            "Tolong jaga baik-baik informasi pribadi Anda.",
            "Saya bertemu seorang kenalan.",
            "Dia tidak memiliki musuh sama sekali."
        )
    ),

    Exercise(
        id = "u121_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh keluarga makan malam Tahun Baru Imlek yang meriah bersama.",
        targetHanzi = "全家人 一起 吃 丰盛 的 年夜饭。",
        targetPinyin = "Quánjiārén yìqǐ chī fēngshèng de niányèfàn.",
        wordChips = listOf("年夜饭。:niányèfàn.", "全家人:Quánjiārén", "的:de", "吃:chī", "丰盛:fēngshèng", "一起:yìqǐ"),
        correctAnswer = "全家人,一起,吃,丰盛,的,年夜饭。",
        illustrationRes = 0,
        audioToSpeak = "全家人一起吃丰盛的年夜饭。"
    ),

    Exercise(
        id = "u121_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita jalan-jalan di taman saat senja.",
        targetHanzi = "我们 傍晚 去 公园 散步 吧。",
        targetPinyin = "Wǒmen bàngwǎn qù gōngyuán sànbù ba.",
        wordChips = listOf("散步:sànbù", "公园:gōngyuán", "去:qù", "我们:Wǒmen", "傍晚:bàngwǎn", "吧。:ba."),
        correctAnswer = "我们,傍晚,去,公园,散步,吧。",
        audioToSpeak = "我们傍晚去公园散步吧。"
    )
)
