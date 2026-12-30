package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab193Stage4Part1Exercises = listOf(
    Exercise(
        id = "u193_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听到这个消息大家心情都很沉重",
        targetPinyin = "Tīngdào zhège xiāoxi dàjiā xīnqíng dōu hěn chénzhòng",
        targetTranslation = "Mendengar kabar ini hati semua orang terasa berat.",
        dialogueSpeakerText = "请随身保管好自己的贵重物品",
        dialogueSpeakerPinyin = "Qǐng suíshēn bǎoguǎn hǎo zìjǐ de guìzhòng wùpǐn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:zhège", "心情:xīnqíng", "沉重:chénzhòng", "都:dōu", "听到:Tīngdào", "消息:xiāoxi", "大家:dàjiā", "很:hěn"),
        correctAnswer = "听到,这个,消息,大家,心情,都,很,沉重",
        audioToSpeak = "听到这个消息大家心情都很沉重"
    ),
    Exercise(
        id = "u193_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请随身保管好自己的贵重物品",
        targetPinyin = "Qǐng suíshēn bǎoguǎn hǎo zìjǐ de guìzhòng wùpǐn",
        targetTranslation = "Tolong jaga baik-baik barang berharga Anda.",
        dialogueSpeakerText = "听到这个消息大家心情都很沉重",
        dialogueSpeakerPinyin = "Tīngdào zhège xiāoxi dàjiā xīnqíng dōu hěn chénzhòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("自己:zìjǐ", "保管:bǎoguǎn", "好:hǎo", "随身:suíshēn", "的:de", "请:Qǐng", "物品:wùpǐn", "贵重:guìzhòng"),
        correctAnswer = "请,随身,保管,好,自己,的,贵重,物品",
        audioToSpeak = "请随身保管好自己的贵重物品"
    ),
    Exercise(
        id = "u193_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听到这个消息大家心情都很沉重",
        targetPinyin = "Tīngdào zhège xiāoxi dàjiā xīnqíng dōu hěn chénzhòng",
        targetTranslation = "Mendengar kabar ini hati semua orang terasa berat.",
        sentenceWithBlank = "____ 这个 消息 大家 心情 都 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听到:Tīngdào", "沉重:chénzhòng", "这个:zhège", "心情:xīnqíng"),
        correctAnswer = "听到,沉重",
        audioToSpeak = "听到这个消息大家心情都很沉重"
    ),
    Exercise(
        id = "u193_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请随身保管好自己的贵重物品",
        targetPinyin = "Qǐng suíshēn bǎoguǎn hǎo zìjǐ de guìzhòng wùpǐn",
        targetTranslation = "Tolong jaga baik-baik barang berharga Anda.",
        sentenceWithBlank = "____ 随身 保管 好 自己 的 贵重 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "物品:wùpǐn", "自己:zìjǐ", "保管:bǎoguǎn"),
        correctAnswer = "请,物品",
        audioToSpeak = "请随身保管好自己的贵重物品"
    ),
    Exercise(
        id = "u193_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沉重",
        targetPinyin = "chénzhòng",
        targetTranslation = "berat (beban/hati)",
        correctAnswer = "berat (beban/hati)",
        audioToSpeak = "沉重",
        pictureOptions = listOf(
            PictureOption("u193_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u193_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u193_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u193_s4_p1_opt1_1", "berat (beban/hati)", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u193_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贵重",
        targetPinyin = "guìzhòng",
        targetTranslation = "berharga / bernilai tinggi",
        correctAnswer = "berharga / bernilai tinggi",
        audioToSpeak = "贵重",
        pictureOptions = listOf(
            PictureOption("u193_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u193_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u193_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u193_s4_p1_opt2_1", "berharga / bernilai tinggi", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u193_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重心",
        targetPinyin = "zhòngxīn",
        targetTranslation = "pusat gravitasi",
        correctAnswer = "pusat gravitasi",
        audioToSpeak = "重心",
        pictureOptions = listOf(
            PictureOption("u193_s4_p1_q3_pc1_opt4", "pusat gravitasi", "", R.drawable.art_body_height, true),
            PictureOption("u193_s4_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u193_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u193_s4_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u193_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s4_p1_m3_1", "沉重", "chénzhòng", "berat (beban/hati)"),
            MatchPairItem("u193_s4_p1_m3_2", "贵重", "guìzhòng", "berharga / bernilai tinggi"),
            MatchPairItem("u193_s4_p1_m3_3", "重心", "zhòngxīn", "pusat gravitasi")
        )
    ),

    Exercise(
        id = "u193_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat (beban/hati)",
        sentenceWithBlank = "沉重 (________)",
        targetHanzi = "沉重",
        targetPinyin = "chénzhòng",
        correctAnswer = "chenzhong",
        keyboardKeys = listOf("c", "h", "e", "n", "z", "o", "g", "a", "i", "u", "s", "t"),
        audioToSpeak = "沉重"
    ),

    Exercise(
        id = "u193_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berharga / bernilai tinggi",
        sentenceWithBlank = "贵重 (________)",
        targetHanzi = "贵重",
        targetPinyin = "guìzhòng",
        correctAnswer = "guizhong",
        keyboardKeys = listOf("g", "u", "i", "z", "h", "o", "n", "a", "e", "s", "t", "l"),
        audioToSpeak = "贵重"
    ),

    Exercise(
        id = "u193_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 这个 消息 大家 心情 都 很 沉重",
        targetPinyin = "Tīngdào zhège xiāoxi dàjiā xīnqíng dōu hěn chénzhòng",
        targetTranslation = "Mendengar kabar ini hati semua orang terasa berat.",
        correctAnswer = "Mendengar kabar ini hati semua orang terasa berat.",
        audioToSpeak = "听到这个消息大家心情都很沉重",
        options = listOf(
            "Mendengar kabar ini hati semua orang terasa berat.",
            "Selama sakit pola makan sebaiknya seringan mungkin.",
            "Minum secangkir kopi membuat pikiranku jauh lebih jernih.",
            "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun."
        )
    ),

    Exercise(
        id = "u193_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 随身 保管 好 自己 的 贵重 物品",
        targetPinyin = "Qǐng suíshēn bǎoguǎn hǎo zìjǐ de guìzhòng wùpǐn",
        targetTranslation = "Tolong jaga baik-baik barang berharga Anda.",
        correctAnswer = "Tolong jaga baik-baik barang berharga Anda.",
        illustrationRes = 0,
        audioToSpeak = "请随身保管好自己的贵重物品",
        options = listOf(
            "Tolong jaga baik-baik barang berharga Anda.",
            "Saat bermain ski harus jaga pusat keseimbangan tubuh.",
            "Porsi belanja daring dalam konsumsi semakin besar.",
            "Adat merayakan Imlek di berbagai daerah berbeda-beda."
        )
    ),

    Exercise(
        id = "u193_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar kabar ini hati semua orang terasa berat.",
        targetHanzi = "听到 这个 消息 大家 心情 都 很 沉重",
        targetPinyin = "Tīngdào zhège xiāoxi dàjiā xīnqíng dōu hěn chénzhòng",
        wordChips = listOf("这个:zhège", "心情:xīnqíng", "沉重:chénzhòng", "都:dōu", "听到:Tīngdào", "消息:xiāoxi", "大家:dàjiā", "很:hěn"),
        correctAnswer = "听到,这个,消息,大家,心情,都,很,沉重",
        illustrationRes = 0,
        audioToSpeak = "听到这个消息大家心情都很沉重"
    ),

    Exercise(
        id = "u193_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jaga baik-baik barang berharga Anda.",
        targetHanzi = "请 随身 保管 好 自己 的 贵重 物品",
        targetPinyin = "Qǐng suíshēn bǎoguǎn hǎo zìjǐ de guìzhòng wùpǐn",
        wordChips = listOf("自己:zìjǐ", "保管:bǎoguǎn", "好:hǎo", "随身:suíshēn", "的:de", "请:Qǐng", "物品:wùpǐn", "贵重:guìzhòng"),
        correctAnswer = "请,随身,保管,好,自己,的,贵重,物品",
        audioToSpeak = "请随身保管好自己的贵重物品"
    )
)

val bab193Stage4Part2Exercises = listOf(
    Exercise(
        id = "u193_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贵重",
        targetPinyin = "guìzhòng",
        targetTranslation = "berharga / bernilai tinggi",
        correctAnswer = "berharga / bernilai tinggi",
        audioToSpeak = "贵重",
        pictureOptions = listOf(
            PictureOption("u193_s4_p2_opt1_1", "berharga / bernilai tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u193_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u193_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u193_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u193_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重心",
        targetPinyin = "zhòngxīn",
        targetTranslation = "pusat gravitasi",
        correctAnswer = "pusat gravitasi",
        audioToSpeak = "重心",
        pictureOptions = listOf(
            PictureOption("u193_s4_p2_opt2_1", "pusat gravitasi", "", R.drawable.art_body_height, true),
            PictureOption("u193_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u193_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u193_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u193_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沉重",
        targetPinyin = "chénzhòng",
        targetTranslation = "berat (beban/hati)",
        correctAnswer = "berat (beban/hati)",
        audioToSpeak = "沉重",
        pictureOptions = listOf(
            PictureOption("u193_s4_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u193_s4_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u193_s4_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u193_s4_p2_q3_pc1_opt1", "berat (beban/hati)", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u193_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s4_p2_m3_1", "沉重", "chénzhòng", "berat (beban/hati)"),
            MatchPairItem("u193_s4_p2_m3_2", "贵重", "guìzhòng", "berharga / bernilai tinggi"),
            MatchPairItem("u193_s4_p2_m3_3", "重心", "zhòngxīn", "pusat gravitasi")
        )
    ),

    Exercise(
        id = "u193_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berharga / bernilai tinggi",
        sentenceWithBlank = "贵重 (________)",
        targetHanzi = "贵重",
        targetPinyin = "guìzhòng",
        correctAnswer = "guizhong",
        keyboardKeys = listOf("g", "u", "i", "z", "h", "o", "n", "a", "e", "s", "t", "l"),
        audioToSpeak = "贵重"
    ),

    Exercise(
        id = "u193_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pusat gravitasi",
        sentenceWithBlank = "重心 (________)",
        targetHanzi = "重心",
        targetPinyin = "zhòngxīn",
        correctAnswer = "zhongxin",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "x", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "重心"
    ),

    Exercise(
        id = "u193_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 公司 的 工作 重心 是 产品 研发",
        targetPinyin = "Jīnnián gōngsī de gōngzuò zhòngxīn shì chǎnpǐn yánfā",
        targetTranslation = "Fokus kerja perusahaan tahun ini adalah riset produk.",
        correctAnswer = "Fokus kerja perusahaan tahun ini adalah riset produk.",
        audioToSpeak = "今年公司的工作重心是产品研发",
        options = listOf(
            "Fokus kerja perusahaan tahun ini adalah riset produk.",
            "Minum secangkir kopi membuat pikiranku jauh lebih jernih.",
            "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun.",
            "Mendengar kabar ini hati semua orang terasa berat."
        )
    ),

    Exercise(
        id = "u193_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "滑雪 时 要 注意 保持 身体 重心 稳定",
        targetPinyin = "Huáxuě shí yào zhùyì bǎochí shēntǐ zhòngxīn wěndìng",
        targetTranslation = "Saat bermain ski harus jaga pusat keseimbangan tubuh.",
        correctAnswer = "Saat bermain ski harus jaga pusat keseimbangan tubuh.",
        illustrationRes = 0,
        audioToSpeak = "滑雪时要注意保持身体重心稳定",
        options = listOf(
            "Saat bermain ski harus jaga pusat keseimbangan tubuh.",
            "Porsi belanja daring dalam konsumsi semakin besar.",
            "Adat merayakan Imlek di berbagai daerah berbeda-beda.",
            "Sebelum ada bukti jangan sembarangan menduga."
        )
    ),

    Exercise(
        id = "u193_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fokus kerja perusahaan tahun ini adalah riset produk.",
        targetHanzi = "今年 公司 的 工作 重心 是 产品 研发",
        targetPinyin = "Jīnnián gōngsī de gōngzuò zhòngxīn shì chǎnpǐn yánfā",
        wordChips = listOf("产品:chǎnpǐn", "工作:gōngzuò", "的:de", "研发:yánfā", "公司:gōngsī", "重心:zhòngxīn", "是:shì", "今年:Jīnnián"),
        correctAnswer = "今年,公司,的,工作,重心,是,产品,研发",
        illustrationRes = 0,
        audioToSpeak = "今年公司的工作重心是产品研发"
    ),

    Exercise(
        id = "u193_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat bermain ski harus jaga pusat keseimbangan tubuh.",
        targetHanzi = "滑雪 时 要 注意 保持 身体 重心 稳定",
        targetPinyin = "Huáxuě shí yào zhùyì bǎochí shēntǐ zhòngxīn wěndìng",
        wordChips = listOf("要:yào", "重心:zhòngxīn", "滑雪:Huáxuě", "时:shí", "身体:shēntǐ", "稳定:wěndìng", "注意:zhùyì", "保持:bǎochí"),
        correctAnswer = "滑雪,时,要,注意,保持,身体,重心,稳定",
        audioToSpeak = "滑雪时要注意保持身体重心稳定"
    )
)
