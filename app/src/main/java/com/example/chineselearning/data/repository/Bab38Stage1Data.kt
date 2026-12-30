package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 38 - Stage 1: Mobil, Sepeda & Kereta Cepat
 * Kosakata: 汽车 (qìchē), 自行车 (zìxíngchē), 高铁 (gāotiě)
 */

val bab38Stage1Part1Exercises = listOf(
    Exercise(
        id = "u38_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坐高铁既快又稳",
        targetPinyin = "Zuò gāotiě jìkuài yòu wěn",
        targetTranslation = "Naik kereta cepat selain cepat juga stabil.",
        dialogueSpeakerText = "我每天骑自行车上班",
        dialogueSpeakerPinyin = "Wǒ měitiān qí zìxíngchē shàngbān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("既快:jìkuài", "稳:wěn", "高铁:gāotiě", "坐:Zuò", "又:yòu"),
        correctAnswer = "坐,高铁,既快,又,稳",
        audioToSpeak = "坐高铁既快又稳。"
    ),
    Exercise(
        id = "u38_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天骑自行车上班",
        targetPinyin = "Wǒ měitiān qí zìxíngchē shàngbān",
        targetTranslation = "Saya setiap hari naik sepeda ke kantor.",
        dialogueSpeakerText = "坐高铁既快又稳",
        dialogueSpeakerPinyin = "Zuò gāotiě jìkuài yòu wěn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("每天:měitiān", "自行车:zìxíngchē", "骑:qí", "我:Wǒ", "上班:shàngbān"),
        correctAnswer = "我,每天,骑,自行车,上班",
        audioToSpeak = "我每天骑自行车上班。"
    ),
    Exercise(
        id = "u38_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坐高铁既快又稳",
        targetPinyin = "Zuò gāotiě jìkuài yòu wěn",
        targetTranslation = "Naik kereta cepat selain cepat juga stabil.",
        sentenceWithBlank = "____ 高铁 既快 又 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坐:Zuò", "稳:wěn", "既快:jìkuài", "高铁:gāotiě"),
        correctAnswer = "坐,稳",
        audioToSpeak = "坐高铁既快又稳。"
    ),
    Exercise(
        id = "u38_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天骑自行车上班",
        targetPinyin = "Wǒ měitiān qí zìxíngchē shàngbān",
        targetTranslation = "Saya setiap hari naik sepeda ke kantor.",
        sentenceWithBlank = "____ 每天 骑 自行车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "上班:shàngbān", "每天:měitiān", "自行车:zìxíngchē"),
        correctAnswer = "我,上班",
        audioToSpeak = "我每天骑自行车上班。"
    ),
    Exercise(
        id = "u38_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s1_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u38_s1_p1_p1_1", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s1_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u38_s1_p1_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u38_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s1_p1_p2_1", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s1_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u38_s1_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u38_s1_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u38_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高铁",
        targetPinyin = "gāotiě",
        targetTranslation = "kereta cepat",
        correctAnswer = "kereta cepat",
        audioToSpeak = "高铁",
        pictureOptions = listOf(
            PictureOption("u38_s1_p1_q3_pc1_opt4", "kereta cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u38_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u38_s1_p1_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u38_s1_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u38_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "船",
        targetPinyin = "chuán",
        targetTranslation = "kapal / perahu",
        correctAnswer = "kapal / perahu",
        audioToSpeak = "船",
        pictureOptions = listOf(
            PictureOption("u38_s1_p1_q3_pc2_opt3", "kapal / perahu", "", R.drawable.art_sport_swim, true),
            PictureOption("u38_s1_p1_q3_pc2_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u38_s1_p1_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u38_s1_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u38_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p1_q3_1", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s1_p1_q3_2", "自行车", "zìxíngchē", "sepeda"),
            MatchPairItem("u38_s1_p1_q3_3", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u38_s1_p1_q3_4", "船", "chuán", "kapal / perahu")
        )
    ),
    Exercise(
        id = "u38_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mobil",
        sentenceWithBlank = "汽车 (________)",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        correctAnswer = "qiche",
        keyboardKeys = listOf("q", "i", "c", "h", "e", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "汽车"
    ),
    Exercise(
        id = "u38_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepeda",
        sentenceWithBlank = "自行车 (________)",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        correctAnswer = "zixingche",
        keyboardKeys = listOf("z", "i", "x", "n", "g", "c", "h", "e", "a", "o", "u", "b"),
        audioToSpeak = "自行车"
    ),
    Exercise(
        id = "u38_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 高铁 既快 又 稳",
        targetPinyin = "Zuò gāotiě jìkuài yòu wěn",
        targetTranslation = "Naik kereta cepat selain cepat juga stabil.",
        options = listOf(
            "Naik kereta cepat selain cepat juga stabil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik kereta cepat selain cepat juga stabil.",
        audioToSpeak = "坐高铁既快又稳。"
    ),
    Exercise(
        id = "u38_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 骑 自行车 上班",
        targetPinyin = "Wǒ měitiān qí zìxíngchē shàngbān",
        targetTranslation = "Saya setiap hari naik sepeda ke kantor.",
        options = listOf(
            "Saya setiap hari naik sepeda ke kantor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap hari naik sepeda ke kantor.",
        audioToSpeak = "我每天骑自行车上班。"
    ),
    Exercise(
        id = "u38_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坐 高铁 既快 又 稳",
        targetPinyin = "Zuò gāotiě jìkuài yòu wěn",
        targetTranslation = "Naik kereta cepat selain cepat juga stabil.",
        sentenceWithBlank = "Arti dari 「汽车」 adalah ________.",
        options = listOf("mobil", "kapal", "kereta cepat", "sepeda"),
        correctAnswer = "mobil",
        audioToSpeak = "坐高铁既快又稳。"
    ),
    Exercise(
        id = "u38_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik kereta cepat selain cepat juga stabil.",
        targetHanzi = "坐 高铁 既快 又 稳",
        targetPinyin = "Zuò gāotiě jìkuài yòu wěn",
        wordChips = listOf("既快:jìkuài", "稳:wěn", "高铁:gāotiě", "坐:Zuò", "又:yòu"),
        correctAnswer = "坐,高铁,既快,又,稳",
        illustrationRes = 0,
        audioToSpeak = "坐高铁既快又稳。"
    ),
    Exercise(
        id = "u38_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya setiap hari naik sepeda ke kantor.",
        targetHanzi = "我 每天 骑 自行车 上班",
        targetPinyin = "Wǒ měitiān qí zìxíngchē shàngbān",
        wordChips = listOf("每天:měitiān", "自行车:zìxíngchē", "骑:qí", "我:Wǒ", "上班:shàngbān"),
        correctAnswer = "我,每天,骑,自行车,上班",
        audioToSpeak = "我每天骑自行车上班。"
    )
)

val bab38Stage1Part2Exercises = listOf(
    Exercise(
        id = "u38_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s1_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u38_s1_p2_p1_1", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s1_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u38_s1_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u38_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高铁",
        targetPinyin = "gāotiě",
        targetTranslation = "kereta cepat",
        correctAnswer = "kereta cepat",
        audioToSpeak = "高铁",
        pictureOptions = listOf(
            PictureOption("u38_s1_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u38_s1_p2_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u38_s1_p2_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u38_s1_p2_p2_1", "kereta cepat", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u38_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s1_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u38_s1_p2_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u38_s1_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u38_s1_p2_q3_pc1_opt3", "mobil", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u38_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "船",
        targetPinyin = "chuán",
        targetTranslation = "kapal / perahu",
        correctAnswer = "kapal / perahu",
        audioToSpeak = "船",
        pictureOptions = listOf(
            PictureOption("u38_s1_p2_q3_pc2_opt3", "kapal / perahu", "", R.drawable.art_sport_swim, true),
            PictureOption("u38_s1_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u38_s1_p2_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u38_s1_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u38_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p2_q3_1", "自行车", "zìxíngchē", "sepeda"),
            MatchPairItem("u38_s1_p2_q3_2", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u38_s1_p2_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s1_p2_q3_4", "船", "chuán", "kapal / perahu")
        )
    ),
    Exercise(
        id = "u38_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepeda",
        sentenceWithBlank = "自行车 (________)",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        correctAnswer = "zixingche",
        keyboardKeys = listOf("z", "i", "x", "n", "g", "c", "h", "e", "a", "o", "u", "b"),
        audioToSpeak = "自行车"
    ),
    Exercise(
        id = "u38_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta cepat",
        sentenceWithBlank = "高铁 (________)",
        targetHanzi = "高铁",
        targetPinyin = "gāotiě",
        correctAnswer = "gaotie",
        keyboardKeys = listOf("g", "a", "o", "t", "i", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "高铁"
    ),
    Exercise(
        id = "u38_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 越来越 多家庭 选择购买 环保电动 汽车",
        targetPinyin = "Xiànzài yuèláiyuè duōjiātíng xuǎnzégòumǎi huánbǎodiàndòng qìchē",
        targetTranslation = "Sekarang makin banyak keluarga memilih membeli mobil listrik ramah lingkungan.",
        options = listOf(
            "Sekarang makin banyak keluarga memilih membeli mobil listrik ramah lingkungan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang makin banyak keluarga memilih membeli mobil listrik ramah lingkungan.",
        audioToSpeak = "现在越来越多家庭选择购买环保电动汽车。"
    ),
    Exercise(
        id = "u38_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐高铁 去邻近 城市旅游 不到一 小时 就到了",
        targetPinyin = "Zuògāotiě qùlínjìn chéngshìlǚyóu búdàoyì xiǎoshí jiùdàole",
        targetTranslation = "Naik kereta cepat wisata ke kota tetangga kurang dari satu jam sudah sampai.",
        options = listOf(
            "Naik kereta cepat wisata ke kota tetangga kurang dari satu jam sudah sampai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik kereta cepat wisata ke kota tetangga kurang dari satu jam sudah sampai.",
        audioToSpeak = "坐高铁去邻近城市旅游不到一小时就到了。"
    ),
    Exercise(
        id = "u38_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 越来越 多家庭 选择购买 环保电动 汽车",
        targetPinyin = "Xiànzài yuèláiyuè duōjiātíng xuǎnzégòumǎi huánbǎodiàndòng qìchē",
        targetTranslation = "Sekarang makin banyak keluarga memilih membeli mobil listrik ramah lingkungan.",
        sentenceWithBlank = "Arti dari 「自行车」 adalah ________.",
        options = listOf("kapal", "kereta cepat", "mobil", "sepeda"),
        correctAnswer = "sepeda",
        audioToSpeak = "现在越来越多家庭选择购买环保电动汽车。"
    ),
    Exercise(
        id = "u38_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang makin banyak keluarga memilih membeli mobil listrik ramah lingkungan.",
        targetHanzi = "现在 越来越 多家庭 选择购买 环保电动 汽车",
        targetPinyin = "Xiànzài yuèláiyuè duōjiātíng xuǎnzégòumǎi huánbǎodiàndòng qìchē",
        wordChips = listOf("现在:Xiànzài", "汽车:qìchē", "越来越:yuèláiyuè", "选择购买:xuǎnzégòumǎi", "环保电动:huánbǎodiàndòng", "多家庭:duōjiātíng"),
        correctAnswer = "现在,越来越,多家庭,选择购买,环保电动,汽车",
        illustrationRes = 0,
        audioToSpeak = "现在越来越多家庭选择购买环保电动汽车。"
    ),
    Exercise(
        id = "u38_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Naik kereta cepat wisata ke kota tetangga kurang dari satu jam sudah sampai.",
        targetHanzi = "坐高铁 去邻近 城市旅游 不到一 小时 就到了",
        targetPinyin = "Zuògāotiě qùlínjìn chéngshìlǚyóu búdàoyì xiǎoshí jiùdàole",
        wordChips = listOf("就到了:jiùdàole", "去邻近:qùlínjìn", "小时:xiǎoshí", "不到一:búdàoyì", "城市旅游:chéngshìlǚyóu", "坐高铁:Zuògāotiě"),
        correctAnswer = "坐高铁,去邻近,城市旅游,不到一,小时,就到了",
        audioToSpeak = "坐高铁去邻近城市旅游不到一小时就到了。"
    )
)
