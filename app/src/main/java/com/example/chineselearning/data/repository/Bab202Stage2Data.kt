package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab202Stage2Part1Exercises = listOf(
    Exercise(
        id = "u202_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这片森林的树木长得非常密",
        targetPinyin = "Zhè piàn sēnlín de shùmù zhǎng de fēicháng mì",
        targetTranslation = "Pepohonan di hutan ini tumbuh sangat rapat.",
        dialogueSpeakerText = "大城市的人口密度通常很高",
        dialogueSpeakerPinyin = "Dà chéngshì de rénkǒu mìdù tōngcháng hěn gāo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("得:de", "非常:fēicháng", "森林:sēnlín", "片:piàn", "这:Zhè", "长:zhǎng", "树木:shùmù", "的:de", "密:mì"),
        correctAnswer = "这,片,森林,的,树木,长,得,非常,密",
        audioToSpeak = "这片森林的树木长得非常密"
    ),
    Exercise(
        id = "u202_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大城市的人口密度通常很高",
        targetPinyin = "Dà chéngshì de rénkǒu mìdù tōngcháng hěn gāo",
        targetTranslation = "Kepadatan penduduk kota besar biasanya sangat tinggi.",
        dialogueSpeakerText = "这片森林的树木长得非常密",
        dialogueSpeakerPinyin = "Zhè piàn sēnlín de shùmù zhǎng de fēicháng mì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大:Dà", "的:de", "密度:mìdù", "高:gāo", "很:hěn", "城市:chéngshì", "通常:tōngcháng", "人口:rénkǒu"),
        correctAnswer = "大,城市,的,人口,密度,通常,很,高",
        audioToSpeak = "大城市的人口密度通常很高"
    ),
    Exercise(
        id = "u202_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这片森林的树木长得非常密",
        targetPinyin = "Zhè piàn sēnlín de shùmù zhǎng de fēicháng mì",
        targetTranslation = "Pepohonan di hutan ini tumbuh sangat rapat.",
        sentenceWithBlank = "____ 片 森林 的 树木 长 得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "密:mì", "得:de", "非常:fēicháng"),
        correctAnswer = "这,密",
        audioToSpeak = "这片森林的树木长得非常密"
    ),
    Exercise(
        id = "u202_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大城市的人口密度通常很高",
        targetPinyin = "Dà chéngshì de rénkǒu mìdù tōngcháng hěn gāo",
        targetTranslation = "Kepadatan penduduk kota besar biasanya sangat tinggi.",
        sentenceWithBlank = "____ 城市 的 人口 密度 通常 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大:Dà", "高:gāo", "的:de", "密度:mìdù"),
        correctAnswer = "大,高",
        audioToSpeak = "大城市的人口密度通常很高"
    ),
    Exercise(
        id = "u202_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密",
        targetPinyin = "mì",
        targetTranslation = "rapat / lebat / rahasia",
        correctAnswer = "rapat / lebat / rahasia",
        audioToSpeak = "密",
        pictureOptions = listOf(
            PictureOption("u202_s2_p1_opt1_1", "rapat / lebat / rahasia", "", R.drawable.art_social_discussion, true),
            PictureOption("u202_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u202_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u202_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u202_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密度",
        targetPinyin = "mìdù",
        targetTranslation = "kepadatan / densitas",
        correctAnswer = "kepadatan / densitas",
        audioToSpeak = "密度",
        pictureOptions = listOf(
            PictureOption("u202_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u202_s2_p1_opt2_1", "kepadatan / densitas", "", R.drawable.art_trans_train_station, true),
            PictureOption("u202_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u202_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u202_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密集",
        targetPinyin = "mìjí",
        targetTranslation = "sangat padat / berdekatan",
        correctAnswer = "sangat padat / berdekatan",
        audioToSpeak = "密集",
        pictureOptions = listOf(
            PictureOption("u202_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u202_s2_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u202_s2_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u202_s2_p1_q3_pc1_opt1", "sangat padat / berdekatan", "", R.drawable.art_trans_train_station, true)
        )
    ),
    Exercise(
        id = "u202_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s2_p1_m3_1", "密", "mì", "rapat / lebat / rahasia"),
            MatchPairItem("u202_s2_p1_m3_2", "密度", "mìdù", "kepadatan / densitas"),
            MatchPairItem("u202_s2_p1_m3_3", "密集", "mìjí", "sangat padat / berdekatan")
        )
    ),

    Exercise(
        id = "u202_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rapat / lebat / rahasia",
        sentenceWithBlank = "密 (________)",
        targetHanzi = "密",
        targetPinyin = "mì",
        correctAnswer = "mi",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "密"
    ),

    Exercise(
        id = "u202_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepadatan / densitas",
        sentenceWithBlank = "密度 (________)",
        targetHanzi = "密度",
        targetPinyin = "mìdù",
        correctAnswer = "midu",
        keyboardKeys = listOf("m", "i", "d", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "密度"
    ),

    Exercise(
        id = "u202_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 森林 的 树木 长 得 非常 密",
        targetPinyin = "Zhè piàn sēnlín de shùmù zhǎng de fēicháng mì",
        targetTranslation = "Pepohonan di hutan ini tumbuh sangat rapat.",
        correctAnswer = "Pepohonan di hutan ini tumbuh sangat rapat.",
        audioToSpeak = "这片森林的树木长得非常密",
        options = listOf(
            "Pepohonan di hutan ini tumbuh sangat rapat.",
            "Gedung pencakar langit di pusat kota sangat padat.",
            "Jadwal rapat hari ini tersusun sangat padat.",
            "Peneliti mengumpulkan sampel tumbuhan di gunung."
        )
    ),

    Exercise(
        id = "u202_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大 城市 的 人口 密度 通常 很 高",
        targetPinyin = "Dà chéngshì de rénkǒu mìdù tōngcháng hěn gāo",
        targetTranslation = "Kepadatan penduduk kota besar biasanya sangat tinggi.",
        correctAnswer = "Kepadatan penduduk kota besar biasanya sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "大城市的人口密度通常很高",
        options = listOf(
            "Kepadatan penduduk kota besar biasanya sangat tinggi.",
            "Sebelum menulis tesis perlu mengumpulkan banyak referensi.",
            "Penggunaan kedua kata ini sangat mudah dibedakan.",
            "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah."
        )
    ),

    Exercise(
        id = "u202_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pepohonan di hutan ini tumbuh sangat rapat.",
        targetHanzi = "这 片 森林 的 树木 长 得 非常 密",
        targetPinyin = "Zhè piàn sēnlín de shùmù zhǎng de fēicháng mì",
        wordChips = listOf("得:de", "非常:fēicháng", "森林:sēnlín", "片:piàn", "这:Zhè", "长:zhǎng", "树木:shùmù", "的:de", "密:mì"),
        correctAnswer = "这,片,森林,的,树木,长,得,非常,密",
        illustrationRes = 0,
        audioToSpeak = "这片森林的树木长得非常密"
    ),

    Exercise(
        id = "u202_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kepadatan penduduk kota besar biasanya sangat tinggi.",
        targetHanzi = "大 城市 的 人口 密度 通常 很 高",
        targetPinyin = "Dà chéngshì de rénkǒu mìdù tōngcháng hěn gāo",
        wordChips = listOf("大:Dà", "的:de", "密度:mìdù", "高:gāo", "很:hěn", "城市:chéngshì", "通常:tōngcháng", "人口:rénkǒu"),
        correctAnswer = "大,城市,的,人口,密度,通常,很,高",
        audioToSpeak = "大城市的人口密度通常很高"
    )
)

val bab202Stage2Part2Exercises = listOf(
    Exercise(
        id = "u202_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密度",
        targetPinyin = "mìdù",
        targetTranslation = "kepadatan / densitas",
        correctAnswer = "kepadatan / densitas",
        audioToSpeak = "密度",
        pictureOptions = listOf(
            PictureOption("u202_s2_p2_opt1_1", "kepadatan / densitas", "", R.drawable.art_trans_train_station, true),
            PictureOption("u202_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u202_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u202_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u202_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密集",
        targetPinyin = "mìjí",
        targetTranslation = "sangat padat / berdekatan",
        correctAnswer = "sangat padat / berdekatan",
        audioToSpeak = "密集",
        pictureOptions = listOf(
            PictureOption("u202_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u202_s2_p2_opt2_1", "sangat padat / berdekatan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u202_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u202_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u202_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密",
        targetPinyin = "mì",
        targetTranslation = "rapat / lebat / rahasia",
        correctAnswer = "rapat / lebat / rahasia",
        audioToSpeak = "密",
        pictureOptions = listOf(
            PictureOption("u202_s2_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u202_s2_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u202_s2_p2_q3_pc1_opt4", "rapat / lebat / rahasia", "", R.drawable.art_social_discussion, true),
            PictureOption("u202_s2_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u202_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s2_p2_m3_1", "密", "mì", "rapat / lebat / rahasia"),
            MatchPairItem("u202_s2_p2_m3_2", "密度", "mìdù", "kepadatan / densitas"),
            MatchPairItem("u202_s2_p2_m3_3", "密集", "mìjí", "sangat padat / berdekatan")
        )
    ),

    Exercise(
        id = "u202_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepadatan / densitas",
        sentenceWithBlank = "密度 (________)",
        targetHanzi = "密度",
        targetPinyin = "mìdù",
        correctAnswer = "midu",
        keyboardKeys = listOf("m", "i", "d", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "密度"
    ),

    Exercise(
        id = "u202_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat padat / berdekatan",
        sentenceWithBlank = "密集 (________)",
        targetHanzi = "密集",
        targetPinyin = "mìjí",
        correctAnswer = "miji",
        keyboardKeys = listOf("m", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "密集"
    ),

    Exercise(
        id = "u202_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "市中心 的 高楼 大厦 十分 密集",
        targetPinyin = "Shìzhōngxīn de gāolóu dàshà shífēn mìjí",
        targetTranslation = "Gedung pencakar langit di pusat kota sangat padat.",
        correctAnswer = "Gedung pencakar langit di pusat kota sangat padat.",
        audioToSpeak = "市中心的高楼大厦十分密集",
        options = listOf(
            "Gedung pencakar langit di pusat kota sangat padat.",
            "Jadwal rapat hari ini tersusun sangat padat.",
            "Peneliti mengumpulkan sampel tumbuhan di gunung.",
            "Sebelum menulis tesis perlu mengumpulkan banyak referensi."
        )
    ),

    Exercise(
        id = "u202_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 的 会议 安排 得 很 密集",
        targetPinyin = "Jīntiān de huìyì ānpái de hěn mìjí",
        targetTranslation = "Jadwal rapat hari ini tersusun sangat padat.",
        correctAnswer = "Jadwal rapat hari ini tersusun sangat padat.",
        illustrationRes = 0,
        audioToSpeak = "今天的会议安排得很密集",
        options = listOf(
            "Jadwal rapat hari ini tersusun sangat padat.",
            "Penggunaan kedua kata ini sangat mudah dibedakan.",
            "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah.",
            "Kami mendekorasi ruang kelas dengan sangat hangat."
        )
    ),

    Exercise(
        id = "u202_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gedung pencakar langit di pusat kota sangat padat.",
        targetHanzi = "市中心 的 高楼 大厦 十分 密集",
        targetPinyin = "Shìzhōngxīn de gāolóu dàshà shífēn mìjí",
        wordChips = listOf("十分:shífēn", "密集:mìjí", "大厦:dàshà", "市中心:Shìzhōngxīn", "高楼:gāolóu", "的:de"),
        correctAnswer = "市中心,的,高楼,大厦,十分,密集",
        illustrationRes = 0,
        audioToSpeak = "市中心的高楼大厦十分密集"
    ),

    Exercise(
        id = "u202_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jadwal rapat hari ini tersusun sangat padat.",
        targetHanzi = "今天 的 会议 安排 得 很 密集",
        targetPinyin = "Jīntiān de huìyì ānpái de hěn mìjí",
        wordChips = listOf("得:de", "很:hěn", "密集:mìjí", "的:de", "安排:ānpái", "会议:huìyì", "今天:Jīntiān"),
        correctAnswer = "今天,的,会议,安排,得,很,密集",
        audioToSpeak = "今天的会议安排得很密集"
    )
)
