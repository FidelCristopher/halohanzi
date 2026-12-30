package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab210Stage5Part1Exercises = listOf(
    Exercise(
        id = "u210_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经预定了明天晚上六点的餐厅",
        targetPinyin = "Wǒ yǐjīng yùdìng le míngtiān wǎnshang liù diǎn de cāntīng",
        targetTranslation = "Saya sudah memesan restoran untuk besok pukul enam sore.",
        dialogueSpeakerText = "比赛的结果完全出乎大家的预料",
        dialogueSpeakerPinyin = "Bǐsài de jiéguǒ wánquán chūhū dàjiā de yùliào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("预定:yùdìng", "了:le", "晚上:wǎnshang", "我:Wǒ", "已经:yǐjīng", "点:diǎn", "餐厅:cāntīng", "的:de", "明天:míngtiān", "六:liù"),
        correctAnswer = "我,已经,预定,了,明天,晚上,六,点,的,餐厅",
        audioToSpeak = "我已经预定了明天晚上六点的餐厅"
    ),
    Exercise(
        id = "u210_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "比赛的结果完全出乎大家的预料",
        targetPinyin = "Bǐsài de jiéguǒ wánquán chūhū dàjiā de yùliào",
        targetTranslation = "Hasil pertandingan benar-benar di luar dugaan semua orang.",
        dialogueSpeakerText = "我已经预定了明天晚上六点的餐厅",
        dialogueSpeakerPinyin = "Wǒ yǐjīng yùdìng le míngtiān wǎnshang liù diǎn de cāntīng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("预料:yùliào", "的:de", "结果:jiéguǒ", "的:de", "出乎:chūhū", "完全:wánquán", "比赛:Bǐsài", "大家:dàjiā"),
        correctAnswer = "比赛,的,结果,完全,出乎,大家,的,预料",
        audioToSpeak = "比赛的结果完全出乎大家的预料"
    ),
    Exercise(
        id = "u210_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经预定了明天晚上六点的餐厅",
        targetPinyin = "Wǒ yǐjīng yùdìng le míngtiān wǎnshang liù diǎn de cāntīng",
        targetTranslation = "Saya sudah memesan restoran untuk besok pukul enam sore.",
        sentenceWithBlank = "____ 已经 预定 了 明天 晚上 六 点 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "餐厅:cāntīng", "预定:yùdìng", "了:le"),
        correctAnswer = "我,餐厅",
        audioToSpeak = "我已经预定了明天晚上六点的餐厅"
    ),
    Exercise(
        id = "u210_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "比赛的结果完全出乎大家的预料",
        targetPinyin = "Bǐsài de jiéguǒ wánquán chūhū dàjiā de yùliào",
        targetTranslation = "Hasil pertandingan benar-benar di luar dugaan semua orang.",
        sentenceWithBlank = "____ 的 结果 完全 出乎 大家 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("比赛:Bǐsài", "预料:yùliào", "的:de", "结果:jiéguǒ"),
        correctAnswer = "比赛,预料",
        audioToSpeak = "比赛的结果完全出乎大家的预料"
    ),
    Exercise(
        id = "u210_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预定",
        targetPinyin = "yùdìng",
        targetTranslation = "memesan / menjadwalkan",
        correctAnswer = "memesan / menjadwalkan",
        audioToSpeak = "预定",
        pictureOptions = listOf(
            PictureOption("u210_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u210_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u210_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u210_s5_p1_opt1_1", "memesan / menjadwalkan", "", R.drawable.art_tour_flight_ticket, true)
        )
    ),

    Exercise(
        id = "u210_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预料",
        targetPinyin = "yùliào",
        targetTranslation = "memperkirakan / menduga",
        correctAnswer = "memperkirakan / menduga",
        audioToSpeak = "预料",
        pictureOptions = listOf(
            PictureOption("u210_s5_p1_opt2_1", "memperkirakan / menduga", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u210_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u210_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u210_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u210_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预期",
        targetPinyin = "yùqī",
        targetTranslation = "ekspektasi",
        correctAnswer = "ekspektasi",
        audioToSpeak = "预期",
        pictureOptions = listOf(
            PictureOption("u210_s5_p1_q3_pc1_opt3", "ekspektasi", "", R.drawable.art_target_goal, true),
            PictureOption("u210_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u210_s5_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u210_s5_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u210_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s5_p1_m3_1", "预定", "yùdìng", "memesan / menjadwalkan"),
            MatchPairItem("u210_s5_p1_m3_2", "预料", "yùliào", "memperkirakan / menduga"),
            MatchPairItem("u210_s5_p1_m3_3", "预期", "yùqī", "ekspektasi")
        )
    ),

    Exercise(
        id = "u210_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memesan / menjadwalkan",
        sentenceWithBlank = "预定 (________)",
        targetHanzi = "预定",
        targetPinyin = "yùdìng",
        correctAnswer = "yuding",
        keyboardKeys = listOf("y", "u", "d", "i", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "预定"
    ),

    Exercise(
        id = "u210_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan / menduga",
        sentenceWithBlank = "预料 (________)",
        targetHanzi = "预料",
        targetPinyin = "yùliào",
        correctAnswer = "yuliao",
        keyboardKeys = listOf("y", "u", "l", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "预料"
    ),

    Exercise(
        id = "u210_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 预定 了 明天 晚上 六 点 的 餐厅",
        targetPinyin = "Wǒ yǐjīng yùdìng le míngtiān wǎnshang liù diǎn de cāntīng",
        targetTranslation = "Saya sudah memesan restoran untuk besok pukul enam sore.",
        correctAnswer = "Saya sudah memesan restoran untuk besok pukul enam sore.",
        audioToSpeak = "我已经预定了明天晚上六点的餐厅",
        options = listOf(
            "Saya sudah memesan restoran untuk besok pukul enam sore.",
            "Berendam air hangat sangat efektif menghilangkan lelah seharian.",
            "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
            "Belanja mencapai seratus yuan bebas ongkos kirim."
        )
    ),

    Exercise(
        id = "u210_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "比赛 的 结果 完全 出乎 大家 的 预料",
        targetPinyin = "Bǐsài de jiéguǒ wánquán chūhū dàjiā de yùliào",
        targetTranslation = "Hasil pertandingan benar-benar di luar dugaan semua orang.",
        correctAnswer = "Hasil pertandingan benar-benar di luar dugaan semua orang.",
        illustrationRes = 0,
        audioToSpeak = "比赛的结果完全出乎大家的预料",
        options = listOf(
            "Hasil pertandingan benar-benar di luar dugaan semua orang.",
            "Penjualan produk baru kali ini mencapai target yang diharapkan.",
            "Rapat dimulai tepat waktu sesuai jadwal yang ditetapkan.",
            "Akhir film ini membuat banyak penonton merasa sedih."
        )
    ),

    Exercise(
        id = "u210_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah memesan restoran untuk besok pukul enam sore.",
        targetHanzi = "我 已经 预定 了 明天 晚上 六 点 的 餐厅",
        targetPinyin = "Wǒ yǐjīng yùdìng le míngtiān wǎnshang liù diǎn de cāntīng",
        wordChips = listOf("预定:yùdìng", "了:le", "晚上:wǎnshang", "我:Wǒ", "已经:yǐjīng", "点:diǎn", "餐厅:cāntīng", "的:de", "明天:míngtiān", "六:liù"),
        correctAnswer = "我,已经,预定,了,明天,晚上,六,点,的,餐厅",
        illustrationRes = 0,
        audioToSpeak = "我已经预定了明天晚上六点的餐厅"
    ),

    Exercise(
        id = "u210_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hasil pertandingan benar-benar di luar dugaan semua orang.",
        targetHanzi = "比赛 的 结果 完全 出乎 大家 的 预料",
        targetPinyin = "Bǐsài de jiéguǒ wánquán chūhū dàjiā de yùliào",
        wordChips = listOf("预料:yùliào", "的:de", "结果:jiéguǒ", "的:de", "出乎:chūhū", "完全:wánquán", "比赛:Bǐsài", "大家:dàjiā"),
        correctAnswer = "比赛,的,结果,完全,出乎,大家,的,预料",
        audioToSpeak = "比赛的结果完全出乎大家的预料"
    )
)

val bab210Stage5Part2Exercises = listOf(
    Exercise(
        id = "u210_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预料",
        targetPinyin = "yùliào",
        targetTranslation = "memperkirakan / menduga",
        correctAnswer = "memperkirakan / menduga",
        audioToSpeak = "预料",
        pictureOptions = listOf(
            PictureOption("u210_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u210_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u210_s5_p2_opt1_1", "memperkirakan / menduga", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u210_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u210_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预期",
        targetPinyin = "yùqī",
        targetTranslation = "ekspektasi",
        correctAnswer = "ekspektasi",
        audioToSpeak = "预期",
        pictureOptions = listOf(
            PictureOption("u210_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u210_s5_p2_opt2_1", "ekspektasi", "", R.drawable.art_target_goal, true),
            PictureOption("u210_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u210_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u210_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预定",
        targetPinyin = "yùdìng",
        targetTranslation = "memesan / menjadwalkan",
        correctAnswer = "memesan / menjadwalkan",
        audioToSpeak = "预定",
        pictureOptions = listOf(
            PictureOption("u210_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u210_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u210_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u210_s5_p2_q3_pc1_opt4", "memesan / menjadwalkan", "", R.drawable.art_tour_flight_ticket, true)
        )
    ),
    Exercise(
        id = "u210_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s5_p2_m3_1", "预定", "yùdìng", "memesan / menjadwalkan"),
            MatchPairItem("u210_s5_p2_m3_2", "预料", "yùliào", "memperkirakan / menduga"),
            MatchPairItem("u210_s5_p2_m3_3", "预期", "yùqī", "ekspektasi")
        )
    ),

    Exercise(
        id = "u210_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan / menduga",
        sentenceWithBlank = "预料 (________)",
        targetHanzi = "预料",
        targetPinyin = "yùliào",
        correctAnswer = "yuliao",
        keyboardKeys = listOf("y", "u", "l", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "预料"
    ),

    Exercise(
        id = "u210_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekspektasi",
        sentenceWithBlank = "预期 (________)",
        targetHanzi = "预期",
        targetPinyin = "yùqī",
        correctAnswer = "yuqi",
        keyboardKeys = listOf("y", "u", "q", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "预期"
    ),

    Exercise(
        id = "u210_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 新 产品 的 销量 达到 了 预期 目标",
        targetPinyin = "Zhè cì xīn chǎnpǐn de xiāoliàng dádào le yùqī mùbiāo",
        targetTranslation = "Penjualan produk baru kali ini mencapai target yang diharapkan.",
        correctAnswer = "Penjualan produk baru kali ini mencapai target yang diharapkan.",
        audioToSpeak = "这次新产品的销量达到了预期目标",
        options = listOf(
            "Penjualan produk baru kali ini mencapai target yang diharapkan.",
            "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
            "Belanja mencapai seratus yuan bebas ongkos kirim.",
            "Pertama kali berpidato wajar saja sedikit gugup."
        )
    ),

    Exercise(
        id = "u210_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "会议 按 预定 时间 准时 开始",
        targetPinyin = "Huìyì àn yùdìng shíjiān zhǔnshí kāishǐ",
        targetTranslation = "Rapat dimulai tepat waktu sesuai jadwal yang ditetapkan.",
        correctAnswer = "Rapat dimulai tepat waktu sesuai jadwal yang ditetapkan.",
        illustrationRes = 0,
        audioToSpeak = "会议按预定时间准时开始",
        options = listOf(
            "Rapat dimulai tepat waktu sesuai jadwal yang ditetapkan.",
            "Penjualan produk baru kali ini mencapai target yang diharapkan.",
            "Akhir film ini membuat banyak penonton merasa sedih.",
            "Mendengar dia resign untuk merintis usaha saya sangat terkejut."
        )
    ),

    Exercise(
        id = "u210_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penjualan produk baru kali ini mencapai target yang diharapkan.",
        targetHanzi = "这 次 新 产品 的 销量 达到 了 预期 目标",
        targetPinyin = "Zhè cì xīn chǎnpǐn de xiāoliàng dádào le yùqī mùbiāo",
        wordChips = listOf("新:xīn", "产品:chǎnpǐn", "这:Zhè", "预期:yùqī", "次:cì", "销量:xiāoliàng", "的:de", "了:le", "达到:dádào", "目标:mùbiāo"),
        correctAnswer = "这,次,新,产品,的,销量,达到,了,预期,目标",
        illustrationRes = 0,
        audioToSpeak = "这次新产品的销量达到了预期目标"
    ),

    Exercise(
        id = "u210_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat dimulai tepat waktu sesuai jadwal yang ditetapkan.",
        targetHanzi = "会议 按 预定 时间 准时 开始",
        targetPinyin = "Huìyì àn yùdìng shíjiān zhǔnshí kāishǐ",
        wordChips = listOf("准时:zhǔnshí", "按:àn", "开始:kāishǐ", "会议:Huìyì", "预定:yùdìng", "时间:shíjiān"),
        correctAnswer = "会议,按,预定,时间,准时,开始",
        audioToSpeak = "会议按预定时间准时开始"
    )
)
