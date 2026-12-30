package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 35 - Stage 3: Listrik, AC & Kulkas
 * Kosakata: 电 (diàn), 空调 (kōngtiáo), 冰箱 (bīngxiāng)
 */

val bab35Stage3Part1Exercises = listOf(
    Exercise(
        id = "u35_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天开空调很凉快",
        targetPinyin = "Xiàtiān kāi kōngtiáo hěn liángkuai",
        targetTranslation = "Musim panas menyalakan AC sangat sejuk.",
        dialogueSpeakerText = "水果放进冰箱保鲜",
        dialogueSpeakerPinyin = "Shuǐguǒ fàng jìn bīngxiāng bǎoxiān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("夏天:Xiàtiān", "凉快:liángkuai", "空调:kōngtiáo", "很:hěn", "开:kāi"),
        correctAnswer = "夏天,开,空调,很,凉快",
        audioToSpeak = "夏天开空调很凉快。"
    ),
    Exercise(
        id = "u35_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水果放进冰箱保鲜",
        targetPinyin = "Shuǐguǒ fàng jìn bīngxiāng bǎoxiān",
        targetTranslation = "Buah masukkan ke kulkas agar tetap segar.",
        dialogueSpeakerText = "夏天开空调很凉快",
        dialogueSpeakerPinyin = "Xiàtiān kāi kōngtiáo hěn liángkuai",
        dialogueBlankIsFirst = false,
        wordChips = listOf("水果:Shuǐguǒ", "冰箱:bīngxiāng", "放:fàng", "进:jìn", "保鲜:bǎoxiān"),
        correctAnswer = "水果,放,进,冰箱,保鲜",
        audioToSpeak = "水果放进冰箱保鲜。"
    ),
    Exercise(
        id = "u35_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天开空调很凉快",
        targetPinyin = "Xiàtiān kāi kōngtiáo hěn liángkuai",
        targetTranslation = "Musim panas menyalakan AC sangat sejuk.",
        sentenceWithBlank = "____ 开 空调 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "凉快:liángkuai", "空调:kōngtiáo", "很:hěn"),
        correctAnswer = "夏天,凉快",
        audioToSpeak = "夏天开空调很凉快。"
    ),
    Exercise(
        id = "u35_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水果放进冰箱保鲜",
        targetPinyin = "Shuǐguǒ fàng jìn bīngxiāng bǎoxiān",
        targetTranslation = "Buah masukkan ke kulkas agar tetap segar.",
        sentenceWithBlank = "____ 放 进 冰箱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水果:Shuǐguǒ", "保鲜:bǎoxiān", "冰箱:bīngxiāng", "放:fàng"),
        correctAnswer = "水果,保鲜",
        audioToSpeak = "水果放进冰箱保鲜。"
    ),
    Exercise(
        id = "u35_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电",
        targetPinyin = "diàn",
        targetTranslation = "listrik",
        correctAnswer = "listrik",
        audioToSpeak = "电",
        pictureOptions = listOf(
            PictureOption("u35_s3_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s3_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u35_s3_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u35_s3_p1_p1_1", "listrik", "", R.drawable.art_work_computer, true)
        )
    ),
    Exercise(
        id = "u35_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空调",
        targetPinyin = "kōngtiáo",
        targetTranslation = "AC / pendingin ruangan",
        correctAnswer = "AC / pendingin ruangan",
        audioToSpeak = "空调",
        pictureOptions = listOf(
            PictureOption("u35_s3_p1_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s3_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u35_s3_p1_p2_1", "AC / pendingin ruangan", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s3_p1_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u35_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u35_s3_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u35_s3_p1_q3_pc1_opt1", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u35_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s3_p1_q3_pc2_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u35_s3_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u35_s3_p1_q3_pc2_opt1", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s3_p1_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u35_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p1_q3_1", "电", "diàn", "listrik"),
            MatchPairItem("u35_s3_p1_q3_2", "空调", "kōngtiáo", "AC / pendingin ruangan"),
            MatchPairItem("u35_s3_p1_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s3_p1_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "listrik",
        sentenceWithBlank = "电 (________)",
        targetHanzi = "电",
        targetPinyin = "diàn",
        correctAnswer = "dian",
        keyboardKeys = listOf("d", "i", "a", "n", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "电"
    ),
    Exercise(
        id = "u35_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "AC / pendingin ruangan",
        sentenceWithBlank = "空调 (________)",
        targetHanzi = "空调",
        targetPinyin = "kōngtiáo",
        correctAnswer = "kongtiao",
        keyboardKeys = listOf("k", "o", "n", "g", "t", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "空调"
    ),
    Exercise(
        id = "u35_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 开 空调 很 凉快",
        targetPinyin = "Xiàtiān kāi kōngtiáo hěn liángkuai",
        targetTranslation = "Musim panas menyalakan AC sangat sejuk.",
        options = listOf(
            "Musim panas menyalakan AC sangat sejuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim panas menyalakan AC sangat sejuk.",
        audioToSpeak = "夏天开空调很凉快。"
    ),
    Exercise(
        id = "u35_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水果 放 进 冰箱 保鲜",
        targetPinyin = "Shuǐguǒ fàng jìn bīngxiāng bǎoxiān",
        targetTranslation = "Buah masukkan ke kulkas agar tetap segar.",
        options = listOf(
            "Buah masukkan ke kulkas agar tetap segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buah masukkan ke kulkas agar tetap segar.",
        audioToSpeak = "水果放进冰箱保鲜。"
    ),
    Exercise(
        id = "u35_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "夏天 开 空调 很 凉快",
        targetPinyin = "Xiàtiān kāi kōngtiáo hěn liángkuai",
        targetTranslation = "Musim panas menyalakan AC sangat sejuk.",
        sentenceWithBlank = "Arti dari 「电」 adalah ________.",
        options = listOf("listrik", "kamar mandi", "ruangan", "rumah"),
        correctAnswer = "listrik",
        audioToSpeak = "夏天开空调很凉快。"
    ),
    Exercise(
        id = "u35_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas menyalakan AC sangat sejuk.",
        targetHanzi = "夏天 开 空调 很 凉快",
        targetPinyin = "Xiàtiān kāi kōngtiáo hěn liángkuai",
        wordChips = listOf("夏天:Xiàtiān", "凉快:liángkuai", "空调:kōngtiáo", "很:hěn", "开:kāi"),
        correctAnswer = "夏天,开,空调,很,凉快",
        illustrationRes = 0,
        audioToSpeak = "夏天开空调很凉快。"
    ),
    Exercise(
        id = "u35_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buah masukkan ke kulkas agar tetap segar.",
        targetHanzi = "水果 放 进 冰箱 保鲜",
        targetPinyin = "Shuǐguǒ fàng jìn bīngxiāng bǎoxiān",
        wordChips = listOf("水果:Shuǐguǒ", "冰箱:bīngxiāng", "放:fàng", "进:jìn", "保鲜:bǎoxiān"),
        correctAnswer = "水果,放,进,冰箱,保鲜",
        audioToSpeak = "水果放进冰箱保鲜。"
    )
)

val bab35Stage3Part2Exercises = listOf(
    Exercise(
        id = "u35_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空调",
        targetPinyin = "kōngtiáo",
        targetTranslation = "AC / pendingin ruangan",
        correctAnswer = "AC / pendingin ruangan",
        audioToSpeak = "空调",
        pictureOptions = listOf(
            PictureOption("u35_s3_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s3_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u35_s3_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u35_s3_p2_p1_1", "AC / pendingin ruangan", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u35_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰箱",
        targetPinyin = "bīngxiāng",
        targetTranslation = "kulkas",
        correctAnswer = "kulkas",
        audioToSpeak = "冰箱",
        pictureOptions = listOf(
            PictureOption("u35_s3_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u35_s3_p2_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u35_s3_p2_p2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u35_s3_p2_p2_1", "kulkas", "", R.drawable.art_cloth_bag, true)
        )
    ),
    Exercise(
        id = "u35_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u35_s3_p2_q3_pc1_opt3", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s3_p2_q3_pc1_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u35_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u35_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s3_p2_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u35_s3_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u35_s3_p2_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u35_s3_p2_q3_pc2_opt2", "ruangan / kamar", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u35_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p2_q3_1", "空调", "kōngtiáo", "AC / pendingin ruangan"),
            MatchPairItem("u35_s3_p2_q3_2", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u35_s3_p2_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s3_p2_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "AC / pendingin ruangan",
        sentenceWithBlank = "空调 (________)",
        targetHanzi = "空调",
        targetPinyin = "kōngtiáo",
        correctAnswer = "kongtiao",
        keyboardKeys = listOf("k", "o", "n", "g", "t", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "空调"
    ),
    Exercise(
        id = "u35_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kulkas",
        sentenceWithBlank = "冰箱 (________)",
        targetHanzi = "冰箱",
        targetPinyin = "bīngxiāng",
        correctAnswer = "bingxiang",
        keyboardKeys = listOf("b", "i", "n", "g", "x", "a", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "冰箱"
    ),
    Exercise(
        id = "u35_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "空调温度 调到 二十六 度既 舒服 又省电",
        targetPinyin = "Kōngtiáowēndù tiáodào èrshíliù dùjì shūfu yòushěngdiàn",
        targetTranslation = "Atur suhu AC ke 26 derajat, nyaman sekaligus hemat listrik.",
        options = listOf(
            "Atur suhu AC ke 26 derajat, nyaman sekaligus hemat listrik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Atur suhu AC ke 26 derajat, nyaman sekaligus hemat listrik.",
        audioToSpeak = "空调温度调到二十六度既舒服又省电。"
    ),
    Exercise(
        id = "u35_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冰箱里有 刚买的 牛奶 鸡蛋和 新鲜 蔬菜",
        targetPinyin = "Bīngxiānglǐyǒu gāngmǎide niúnǎi jīdànhé xīnxiān shūcài",
        targetTranslation = "Di kulkas ada susu, telur, dan sayuran segar yang baru dibeli.",
        options = listOf(
            "Di kulkas ada susu, telur, dan sayuran segar yang baru dibeli.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di kulkas ada susu, telur, dan sayuran segar yang baru dibeli.",
        audioToSpeak = "冰箱里有刚买的牛奶鸡蛋和新鲜蔬菜。"
    ),
    Exercise(
        id = "u35_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "空调温度 调到 二十六 度既 舒服 又省电",
        targetPinyin = "Kōngtiáowēndù tiáodào èrshíliù dùjì shūfu yòushěngdiàn",
        targetTranslation = "Atur suhu AC ke 26 derajat, nyaman sekaligus hemat listrik.",
        sentenceWithBlank = "Atur suhu ________ ke 26 derajat, nyaman sekaligus hemat listrik.",
        options = listOf("ruangan", "AC", "kamar mandi", "rumah"),
        correctAnswer = "AC",
        audioToSpeak = "空调温度调到二十六度既舒服又省电。"
    ),
    Exercise(
        id = "u35_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Atur suhu AC ke 26 derajat, nyaman sekaligus hemat listrik.",
        targetHanzi = "空调温度 调到 二十六 度既 舒服 又省电",
        targetPinyin = "Kōngtiáowēndù tiáodào èrshíliù dùjì shūfu yòushěngdiàn",
        wordChips = listOf("调到:tiáodào", "二十六:èrshíliù", "度既:dùjì", "舒服:shūfu", "又省电:yòushěngdiàn", "空调温度:Kōngtiáowēndù"),
        correctAnswer = "空调温度,调到,二十六,度既,舒服,又省电",
        illustrationRes = 0,
        audioToSpeak = "空调温度调到二十六度既舒服又省电。"
    ),
    Exercise(
        id = "u35_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di kulkas ada susu, telur, dan sayuran segar yang baru dibeli.",
        targetHanzi = "冰箱里有 刚买的 牛奶 鸡蛋和 新鲜 蔬菜",
        targetPinyin = "Bīngxiānglǐyǒu gāngmǎide niúnǎi jīdànhé xīnxiān shūcài",
        wordChips = listOf("蔬菜:shūcài", "新鲜:xīnxiān", "牛奶:niúnǎi", "刚买的:gāngmǎide", "冰箱里有:Bīngxiānglǐyǒu", "鸡蛋和:jīdànhé"),
        correctAnswer = "冰箱里有,刚买的,牛奶,鸡蛋和,新鲜,蔬菜",
        audioToSpeak = "冰箱里有刚买的牛奶鸡蛋和新鲜蔬菜。"
    )
)
