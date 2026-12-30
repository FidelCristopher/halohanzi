package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage6Part1Exercises = listOf(
    Exercise(
        id = "u169_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我住在公寓里。",
        targetPinyin = "Wǒ zhù zài gōngyùlǐ.",
        targetTranslation = "Saya tinggal di dalam apartemen.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "在:zài", "公寓里。:gōngyùlǐ.", "住:zhù"),
        correctAnswer = "我,住,在,公寓里。",
        audioToSpeak = "我住在公寓里。"
    ),
    Exercise(
        id = "u169_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我老公很会做饭。",
        targetPinyin = "Wǒ lǎogōng hěn huìzuòfàn.",
        targetTranslation = "Suami saya sangat pintar memasak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "我:Wǒ", "会做饭。:huìzuòfàn.", "老公:lǎogōng"),
        correctAnswer = "我,老公,很,会做饭。",
        audioToSpeak = "我老公很会做饭。"
    ),
    Exercise(
        id = "u169_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我住在公寓里。",
        targetPinyin = "Wǒ zhù zài gōngyùlǐ.",
        targetTranslation = "Saya tinggal di dalam apartemen.",
        sentenceWithBlank = "____ 住 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "公寓里。:gōngyùlǐ.", "在:zài", "住:zhù"),
        correctAnswer = "我,公寓里。",
        audioToSpeak = "我住在公寓里。"
    ),
    Exercise(
        id = "u169_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我老公很会做饭。",
        targetPinyin = "Wǒ lǎogōng hěn huìzuòfàn.",
        targetTranslation = "Suami saya sangat pintar memasak.",
        sentenceWithBlank = "____ 老公 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "会做饭。:huìzuòfàn.", "很:hěn", "老公:lǎogōng"),
        correctAnswer = "我,会做饭。",
        audioToSpeak = "我老公很会做饭。"
    ),
    Exercise(
        id = "u169_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公寓",
        targetPinyin = "gōngyù",
        targetTranslation = "Apartemen",
        correctAnswer = "Apartemen",
        audioToSpeak = "公寓",
        pictureOptions = listOf(
            PictureOption("u169_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u169_s6_p1_opt1_1", "Apartemen", "", R.drawable.art_rel_care, true),
            PictureOption("u169_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u169_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u169_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老公",
        targetPinyin = "lǎogōng",
        targetTranslation = "Suami",
        correctAnswer = "Suami",
        audioToSpeak = "老公",
        pictureOptions = listOf(
            PictureOption("u169_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u169_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u169_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u169_s6_p1_opt2_1", "Suami", "", R.drawable.art_fam_grandfather, true)
        )
    ),

    Exercise(
        id = "u169_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "福",
        targetPinyin = "fú",
        targetTranslation = "Berkah / keberuntungan",
        correctAnswer = "Berkah / keberuntungan",
        audioToSpeak = "福",
        pictureOptions = listOf(
            PictureOption("u169_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u169_s6_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u169_s6_p1_q3_pc1_opt1", "Berkah / keberuntungan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u169_s6_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u169_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s6_p1_m3_1", "公寓", "gōngyù", "Apartemen"),
            MatchPairItem("u169_s6_p1_m3_2", "老公", "lǎogōng", "Suami"),
            MatchPairItem("u169_s6_p1_m3_3", "福", "fú", "Berkah / keberuntungan")
        )
    ),

    Exercise(
        id = "u169_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Apartemen",
        sentenceWithBlank = "公寓 (________)",
        targetHanzi = "公寓",
        targetPinyin = "gōngyù",
        correctAnswer = "gongyu",
        keyboardKeys = listOf("g", "o", "n", "y", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "公寓"
    ),

    Exercise(
        id = "u169_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suami",
        sentenceWithBlank = "老公 (________)",
        targetHanzi = "老公",
        targetPinyin = "lǎogōng",
        correctAnswer = "laogong",
        keyboardKeys = listOf("l", "a", "o", "g", "n", "e", "i", "u", "h", "s", "t", "m"),
        audioToSpeak = "老公"
    ),

    Exercise(
        id = "u169_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 住 在 公寓里。",
        targetPinyin = "Wǒ zhù zài gōngyùlǐ.",
        targetTranslation = "Saya tinggal di dalam apartemen.",
        correctAnswer = "Saya tinggal di dalam apartemen.",
        audioToSpeak = "我住在公寓里。",
        options = listOf(
            "Saya tinggal di dalam apartemen.",
            "Saya mau merevisi pekerjaan rumah.",
            "Jika tahu salah harus segera dibetulkan.",
            "Artikel ini masih perlu direvisi lagi."
        )
    ),

    Exercise(
        id = "u169_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 老公 很 会做饭。",
        targetPinyin = "Wǒ lǎogōng hěn huìzuòfàn.",
        targetTranslation = "Suami saya sangat pintar memasak.",
        correctAnswer = "Suami saya sangat pintar memasak.",
        illustrationRes = 0,
        audioToSpeak = "我老公很会做饭。",
        options = listOf(
            "Suami saya sangat pintar memasak.",
            "Saya tinggal di dalam apartemen.",
            "Semoga seluruh keluarga kalian mendapat berkah.",
            "Dia dan suaminya membeli apartemen baru."
        )
    ),

    Exercise(
        id = "u169_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tinggal di dalam apartemen.",
        targetHanzi = "我 住 在 公寓里。",
        targetPinyin = "Wǒ zhù zài gōngyùlǐ.",
        wordChips = listOf("我:Wǒ", "在:zài", "公寓里。:gōngyùlǐ.", "住:zhù"),
        correctAnswer = "我,住,在,公寓里。",
        illustrationRes = 0,
        audioToSpeak = "我住在公寓里。"
    ),

    Exercise(
        id = "u169_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suami saya sangat pintar memasak.",
        targetHanzi = "我 老公 很 会做饭。",
        targetPinyin = "Wǒ lǎogōng hěn huìzuòfàn.",
        wordChips = listOf("很:hěn", "我:Wǒ", "会做饭。:huìzuòfàn.", "老公:lǎogōng"),
        correctAnswer = "我,老公,很,会做饭。",
        audioToSpeak = "我老公很会做饭。"
    )
)

val bab169Stage6Part2Exercises = listOf(
    Exercise(
        id = "u169_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老公",
        targetPinyin = "lǎogōng",
        targetTranslation = "Suami",
        correctAnswer = "Suami",
        audioToSpeak = "老公",
        pictureOptions = listOf(
            PictureOption("u169_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u169_s6_p2_opt1_1", "Suami", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u169_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u169_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u169_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "福",
        targetPinyin = "fú",
        targetTranslation = "Berkah / keberuntungan",
        correctAnswer = "Berkah / keberuntungan",
        audioToSpeak = "福",
        pictureOptions = listOf(
            PictureOption("u169_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u169_s6_p2_opt2_1", "Berkah / keberuntungan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u169_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u169_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u169_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公寓",
        targetPinyin = "gōngyù",
        targetTranslation = "Apartemen",
        correctAnswer = "Apartemen",
        audioToSpeak = "公寓",
        pictureOptions = listOf(
            PictureOption("u169_s6_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u169_s6_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u169_s6_p2_q3_pc1_opt4", "Apartemen", "", R.drawable.art_rel_care, true),
            PictureOption("u169_s6_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u169_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s6_p2_m3_1", "公寓", "gōngyù", "Apartemen"),
            MatchPairItem("u169_s6_p2_m3_2", "老公", "lǎogōng", "Suami"),
            MatchPairItem("u169_s6_p2_m3_3", "福", "fú", "Berkah / keberuntungan")
        )
    ),

    Exercise(
        id = "u169_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suami",
        sentenceWithBlank = "老公 (________)",
        targetHanzi = "老公",
        targetPinyin = "lǎogōng",
        correctAnswer = "laogong",
        keyboardKeys = listOf("l", "a", "o", "g", "n", "e", "i", "u", "h", "s", "t", "m"),
        audioToSpeak = "老公"
    ),

    Exercise(
        id = "u169_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkah / keberuntungan",
        sentenceWithBlank = "福 (________)",
        targetHanzi = "福",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "福"
    ),

    Exercise(
        id = "u169_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你们 一家 人 都有 福。",
        targetPinyin = "Zhù nǐmen yìjiā rén dōuyǒu fú.",
        targetTranslation = "Semoga seluruh keluarga kalian mendapat berkah.",
        correctAnswer = "Semoga seluruh keluarga kalian mendapat berkah.",
        audioToSpeak = "祝你们一家人都有福。",
        options = listOf(
            "Semoga seluruh keluarga kalian mendapat berkah.",
            "Jika tahu salah harus segera dibetulkan.",
            "Artikel ini masih perlu direvisi lagi.",
            "Nilai akan diumumkan besok."
        )
    ),

    Exercise(
        id = "u169_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 和 老公 买了 新 公寓。",
        targetPinyin = "Tā hé lǎogōng mǎile xīn gōngyù.",
        targetTranslation = "Dia dan suaminya membeli apartemen baru.",
        correctAnswer = "Dia dan suaminya membeli apartemen baru.",
        illustrationRes = 0,
        audioToSpeak = "她和老公买了新公寓。",
        options = listOf(
            "Dia dan suaminya membeli apartemen baru.",
            "Suami saya sangat pintar memasak.",
            "Semoga seluruh keluarga kalian mendapat berkah.",
            "Saya suka makan tomat."
        )
    ),

    Exercise(
        id = "u169_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga seluruh keluarga kalian mendapat berkah.",
        targetHanzi = "祝 你们 一家 人 都有 福。",
        targetPinyin = "Zhù nǐmen yìjiā rén dōuyǒu fú.",
        wordChips = listOf("祝:Zhù", "你们:nǐmen", "福。:fú.", "都有:dōuyǒu", "人:rén", "一家:yìjiā"),
        correctAnswer = "祝,你们,一家,人,都有,福。",
        illustrationRes = 0,
        audioToSpeak = "祝你们一家人都有福。"
    ),

    Exercise(
        id = "u169_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dan suaminya membeli apartemen baru.",
        targetHanzi = "她 和 老公 买了 新 公寓。",
        targetPinyin = "Tā hé lǎogōng mǎile xīn gōngyù.",
        wordChips = listOf("老公:lǎogōng", "公寓。:gōngyù.", "和:hé", "新:xīn", "买了:mǎile", "她:Tā"),
        correctAnswer = "她,和,老公,买了,新,公寓。",
        audioToSpeak = "她和老公买了新公寓。"
    )
)
