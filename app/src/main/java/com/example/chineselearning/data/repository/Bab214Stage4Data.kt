package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab214Stage4Part1Exercises = listOf(
    Exercise(
        id = "u214_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他下棋技术高超我真服了他",
        targetPinyin = "Tā xiàqí jìshù gāochāo wǒ zhēn fú le tā",
        targetTranslation = "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
        dialogueSpeakerText = "在团队合作中要服从整体安排",
        dialogueSpeakerPinyin = "Zài tuánduì hézuò zhōng yào fúcóng zhěngtǐ ānpái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "高超:gāochāo", "我:wǒ", "技术:jìshù", "真:zhēn", "他:Tā", "下棋:xiàqí", "服:fú", "他:tā"),
        correctAnswer = "他,下棋,技术,高超,我,真,服,了,他",
        audioToSpeak = "他下棋技术高超我真服了他"
    ),
    Exercise(
        id = "u214_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在团队合作中要服从整体安排",
        targetPinyin = "Zài tuánduì hézuò zhōng yào fúcóng zhěngtǐ ānpái",
        targetTranslation = "Dalam kerja tim harus mematuhi pengaturan bersama.",
        dialogueSpeakerText = "他下棋技术高超我真服了他",
        dialogueSpeakerPinyin = "Tā xiàqí jìshù gāochāo wǒ zhēn fú le tā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("整体:zhěngtǐ", "要:yào", "服从:fúcóng", "中:zhōng", "合作:hézuò", "在:Zài", "团队:tuánduì", "安排:ānpái"),
        correctAnswer = "在,团队,合作,中,要,服从,整体,安排",
        audioToSpeak = "在团队合作中要服从整体安排"
    ),
    Exercise(
        id = "u214_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他下棋技术高超我真服了他",
        targetPinyin = "Tā xiàqí jìshù gāochāo wǒ zhēn fú le tā",
        targetTranslation = "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
        sentenceWithBlank = "____ 下棋 技术 高超 我 真 服 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "他:Tā", "了:le", "高超:gāochāo"),
        correctAnswer = "他,他",
        audioToSpeak = "他下棋技术高超我真服了他"
    ),
    Exercise(
        id = "u214_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在团队合作中要服从整体安排",
        targetPinyin = "Zài tuánduì hézuò zhōng yào fúcóng zhěngtǐ ānpái",
        targetTranslation = "Dalam kerja tim harus mematuhi pengaturan bersama.",
        sentenceWithBlank = "____ 团队 合作 中 要 服从 整体 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "安排:ānpái", "整体:zhěngtǐ", "要:yào"),
        correctAnswer = "在,安排",
        audioToSpeak = "在团队合作中要服从整体安排"
    ),
    Exercise(
        id = "u214_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服",
        targetPinyin = "fú",
        targetTranslation = "kagum / tunduk / minum obat",
        correctAnswer = "kagum / tunduk / minum obat",
        audioToSpeak = "服",
        pictureOptions = listOf(
            PictureOption("u214_s4_p1_opt1_1", "kagum / tunduk / minum obat", "", R.drawable.art_action_drink, true),
            PictureOption("u214_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u214_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u214_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u214_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服从",
        targetPinyin = "fúcóng",
        targetTranslation = "mematuhi / menaati",
        correctAnswer = "mematuhi / menaati",
        audioToSpeak = "服从",
        pictureOptions = listOf(
            PictureOption("u214_s4_p1_opt2_1", "mematuhi / menaati", "", R.drawable.art_action_drink, true),
            PictureOption("u214_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u214_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u214_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u214_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服用",
        targetPinyin = "fúyòng",
        targetTranslation = "meminum / mengonsumsi (obat)",
        correctAnswer = "meminum / mengonsumsi (obat)",
        audioToSpeak = "服用",
        pictureOptions = listOf(
            PictureOption("u214_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u214_s4_p1_q3_pc1_opt2", "meminum / mengonsumsi (obat)", "", R.drawable.art_action_drink, true),
            PictureOption("u214_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u214_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u214_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s4_p1_m3_1", "服", "fú", "kagum / tunduk / minum obat"),
            MatchPairItem("u214_s4_p1_m3_2", "服从", "fúcóng", "mematuhi / menaati"),
            MatchPairItem("u214_s4_p1_m3_3", "服用", "fúyòng", "meminum / mengonsumsi (obat)")
        )
    ),

    Exercise(
        id = "u214_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kagum / tunduk / minum obat",
        sentenceWithBlank = "服 (________)",
        targetHanzi = "服",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "服"
    ),

    Exercise(
        id = "u214_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mematuhi / menaati",
        sentenceWithBlank = "服从 (________)",
        targetHanzi = "服从",
        targetPinyin = "fúcóng",
        correctAnswer = "fucong",
        keyboardKeys = listOf("f", "u", "c", "o", "n", "g", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "服从"
    ),

    Exercise(
        id = "u214_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 下棋 技术 高超 我 真 服 了 他",
        targetPinyin = "Tā xiàqí jìshù gāochāo wǒ zhēn fú le tā",
        targetTranslation = "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
        correctAnswer = "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
        audioToSpeak = "他下棋技术高超我真服了他",
        options = listOf(
            "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
            "Contoh ini sangat tepat dan mudah dipahami.",
            "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.",
            "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia."
        )
    ),

    Exercise(
        id = "u214_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 团队 合作 中 要 服从 整体 安排",
        targetPinyin = "Zài tuánduì hézuò zhōng yào fúcóng zhěngtǐ ānpái",
        targetTranslation = "Dalam kerja tim harus mematuhi pengaturan bersama.",
        correctAnswer = "Dalam kerja tim harus mematuhi pengaturan bersama.",
        illustrationRes = 0,
        audioToSpeak = "在团队合作中要服从整体安排",
        options = listOf(
            "Dalam kerja tim harus mematuhi pengaturan bersama.",
            "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis.",
            "Bepergian wisata, keselamatan adalah faktor utama.",
            "Matematika lanjutan adalah mata kuliah wajib jurusan kami."
        )
    ),

    Exercise(
        id = "u214_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
        targetHanzi = "他 下棋 技术 高超 我 真 服 了 他",
        targetPinyin = "Tā xiàqí jìshù gāochāo wǒ zhēn fú le tā",
        wordChips = listOf("了:le", "高超:gāochāo", "我:wǒ", "技术:jìshù", "真:zhēn", "他:Tā", "下棋:xiàqí", "服:fú", "他:tā"),
        correctAnswer = "他,下棋,技术,高超,我,真,服,了,他",
        illustrationRes = 0,
        audioToSpeak = "他下棋技术高超我真服了他"
    ),

    Exercise(
        id = "u214_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam kerja tim harus mematuhi pengaturan bersama.",
        targetHanzi = "在 团队 合作 中 要 服从 整体 安排",
        targetPinyin = "Zài tuánduì hézuò zhōng yào fúcóng zhěngtǐ ānpái",
        wordChips = listOf("整体:zhěngtǐ", "要:yào", "服从:fúcóng", "中:zhōng", "合作:hézuò", "在:Zài", "团队:tuánduì", "安排:ānpái"),
        correctAnswer = "在,团队,合作,中,要,服从,整体,安排",
        audioToSpeak = "在团队合作中要服从整体安排"
    )
)

val bab214Stage4Part2Exercises = listOf(
    Exercise(
        id = "u214_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服从",
        targetPinyin = "fúcóng",
        targetTranslation = "mematuhi / menaati",
        correctAnswer = "mematuhi / menaati",
        audioToSpeak = "服从",
        pictureOptions = listOf(
            PictureOption("u214_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u214_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u214_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u214_s4_p2_opt1_1", "mematuhi / menaati", "", R.drawable.art_action_drink, true)
        )
    ),

    Exercise(
        id = "u214_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服用",
        targetPinyin = "fúyòng",
        targetTranslation = "meminum / mengonsumsi (obat)",
        correctAnswer = "meminum / mengonsumsi (obat)",
        audioToSpeak = "服用",
        pictureOptions = listOf(
            PictureOption("u214_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u214_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u214_s4_p2_opt2_1", "meminum / mengonsumsi (obat)", "", R.drawable.art_action_drink, true),
            PictureOption("u214_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u214_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服",
        targetPinyin = "fú",
        targetTranslation = "kagum / tunduk / minum obat",
        correctAnswer = "kagum / tunduk / minum obat",
        audioToSpeak = "服",
        pictureOptions = listOf(
            PictureOption("u214_s4_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u214_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u214_s4_p2_q3_pc1_opt3", "kagum / tunduk / minum obat", "", R.drawable.art_action_drink, true),
            PictureOption("u214_s4_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u214_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s4_p2_m3_1", "服", "fú", "kagum / tunduk / minum obat"),
            MatchPairItem("u214_s4_p2_m3_2", "服从", "fúcóng", "mematuhi / menaati"),
            MatchPairItem("u214_s4_p2_m3_3", "服用", "fúyòng", "meminum / mengonsumsi (obat)")
        )
    ),

    Exercise(
        id = "u214_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mematuhi / menaati",
        sentenceWithBlank = "服从 (________)",
        targetHanzi = "服从",
        targetPinyin = "fúcóng",
        correctAnswer = "fucong",
        keyboardKeys = listOf("f", "u", "c", "o", "n", "g", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "服从"
    ),

    Exercise(
        id = "u214_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminum / mengonsumsi (obat)",
        sentenceWithBlank = "服用 (________)",
        targetHanzi = "服用",
        targetPinyin = "fúyòng",
        correctAnswer = "fuyong",
        keyboardKeys = listOf("f", "u", "y", "o", "n", "g", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "服用"
    ),

    Exercise(
        id = "u214_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 感冒药 请 在 饭 后 用 温水 服用",
        targetPinyin = "Zhèzhǒng gǎnmàoyào qǐng zài fàn hòu yòng wēnshuǐ fúyòng",
        targetTranslation = "Obat flu ini harap diminum dengan air hangat setelah makan.",
        correctAnswer = "Obat flu ini harap diminum dengan air hangat setelah makan.",
        audioToSpeak = "这种感冒药请在饭后用温水服用",
        options = listOf(
            "Obat flu ini harap diminum dengan air hangat setelah makan.",
            "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.",
            "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia.",
            "Keahlian caturnya luar biasa, saya sungguh salut padanya."
        )
    ),

    Exercise(
        id = "u214_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 仔细 阅读 说明书 再 按 剂量 服用",
        targetPinyin = "Qǐng zǐxì yuèdú shuōmíngshū zài àn jìliàng fúyòng",
        targetTranslation = "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis.",
        correctAnswer = "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis.",
        illustrationRes = 0,
        audioToSpeak = "请仔细阅读说明书再按剂量服用",
        options = listOf(
            "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis.",
            "Bepergian wisata, keselamatan adalah faktor utama.",
            "Matematika lanjutan adalah mata kuliah wajib jurusan kami.",
            "Tim editor sedang merevisi edisi baru kamus ini."
        )
    ),

    Exercise(
        id = "u214_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Obat flu ini harap diminum dengan air hangat setelah makan.",
        targetHanzi = "这种 感冒药 请 在 饭 后 用 温水 服用",
        targetPinyin = "Zhèzhǒng gǎnmàoyào qǐng zài fàn hòu yòng wēnshuǐ fúyòng",
        wordChips = listOf("请:qǐng", "后:hòu", "饭:fàn", "在:zài", "感冒药:gǎnmàoyào", "服用:fúyòng", "用:yòng", "这种:Zhèzhǒng", "温水:wēnshuǐ"),
        correctAnswer = "这种,感冒药,请,在,饭,后,用,温水,服用",
        illustrationRes = 0,
        audioToSpeak = "这种感冒药请在饭后用温水服用"
    ),

    Exercise(
        id = "u214_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis.",
        targetHanzi = "请 仔细 阅读 说明书 再 按 剂量 服用",
        targetPinyin = "Qǐng zǐxì yuèdú shuōmíngshū zài àn jìliàng fúyòng",
        wordChips = listOf("仔细:zǐxì", "服用:fúyòng", "说明书:shuōmíngshū", "请:Qǐng", "阅读:yuèdú", "再:zài", "按:àn", "剂量:jìliàng"),
        correctAnswer = "请,仔细,阅读,说明书,再,按,剂量,服用",
        audioToSpeak = "请仔细阅读说明书再按剂量服用"
    )
)
