package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab216Stage1Part1Exercises = listOf(
    Exercise(
        id = "u216_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "傍晚我们沿着河岸慢慢散步",
        targetPinyin = "Bàngwǎn wǒmen yánzhe hé àn mànmàn sànbù",
        targetTranslation = "Sore hari kami berjalan santai menyusuri tepi sungai.",
        dialogueSpeakerText = "这段海岸线的风景非常壮丽",
        dialogueSpeakerPinyin = "Zhè duàn hǎi’àn xiàn de fēngjǐng fēicháng zhuànglì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("沿着:yánzhe", "河:hé", "岸:àn", "我们:wǒmen", "慢慢:mànmàn", "散步:sànbù", "傍晚:Bàngwǎn"),
        correctAnswer = "傍晚,我们,沿着,河,岸,慢慢,散步",
        audioToSpeak = "傍晚我们沿着河岸慢慢散步"
    ),
    Exercise(
        id = "u216_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这段海岸线的风景非常壮丽",
        targetPinyin = "Zhè duàn hǎi’àn xiàn de fēngjǐng fēicháng zhuànglì",
        targetTranslation = "Pemandangan garis pantai ini sangat megah.",
        dialogueSpeakerText = "傍晚我们沿着河岸慢慢散步",
        dialogueSpeakerPinyin = "Bàngwǎn wǒmen yánzhe hé àn mànmàn sànbù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "非常:fēicháng", "线:xiàn", "这:Zhè", "海岸:hǎi’àn", "壮丽:zhuànglì", "段:duàn", "风景:fēngjǐng"),
        correctAnswer = "这,段,海岸,线,的,风景,非常,壮丽",
        audioToSpeak = "这段海岸线的风景非常壮丽"
    ),
    Exercise(
        id = "u216_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "傍晚我们沿着河岸慢慢散步",
        targetPinyin = "Bàngwǎn wǒmen yánzhe hé àn mànmàn sànbù",
        targetTranslation = "Sore hari kami berjalan santai menyusuri tepi sungai.",
        sentenceWithBlank = "____ 我们 沿着 河 岸 慢慢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("傍晚:Bàngwǎn", "散步:sànbù", "沿着:yánzhe", "河:hé"),
        correctAnswer = "傍晚,散步",
        audioToSpeak = "傍晚我们沿着河岸慢慢散步"
    ),
    Exercise(
        id = "u216_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这段海岸线的风景非常壮丽",
        targetPinyin = "Zhè duàn hǎi’àn xiàn de fēngjǐng fēicháng zhuànglì",
        targetTranslation = "Pemandangan garis pantai ini sangat megah.",
        sentenceWithBlank = "____ 段 海岸 线 的 风景 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "壮丽:zhuànglì", "的:de", "非常:fēicháng"),
        correctAnswer = "这,壮丽",
        audioToSpeak = "这段海岸线的风景非常壮丽"
    ),
    Exercise(
        id = "u216_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岸",
        targetPinyin = "àn",
        targetTranslation = "tepi (sungai/laut)",
        correctAnswer = "tepi (sungai/laut)",
        audioToSpeak = "岸",
        pictureOptions = listOf(
            PictureOption("u216_s1_p1_opt1_1", "tepi (sungai/laut)", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u216_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u216_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u216_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海岸",
        targetPinyin = "hǎi’àn",
        targetTranslation = "garis pantai",
        correctAnswer = "garis pantai",
        audioToSpeak = "海岸",
        pictureOptions = listOf(
            PictureOption("u216_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u216_s1_p1_opt2_1", "garis pantai", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u216_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u216_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沿海",
        targetPinyin = "yánhǎi",
        targetTranslation = "pesisir / sepanjang pantai",
        correctAnswer = "pesisir / sepanjang pantai",
        audioToSpeak = "沿海",
        pictureOptions = listOf(
            PictureOption("u216_s1_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u216_s1_p1_q3_pc1_opt3", "pesisir / sepanjang pantai", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u216_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u216_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s1_p1_m3_1", "岸", "àn", "tepi (sungai/laut)"),
            MatchPairItem("u216_s1_p1_m3_2", "海岸", "hǎi’àn", "garis pantai"),
            MatchPairItem("u216_s1_p1_m3_3", "沿海", "yánhǎi", "pesisir / sepanjang pantai")
        )
    ),

    Exercise(
        id = "u216_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepi (sungai/laut)",
        sentenceWithBlank = "岸 (________)",
        targetHanzi = "岸",
        targetPinyin = "àn",
        correctAnswer = "an",
        keyboardKeys = listOf("a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "岸"
    ),

    Exercise(
        id = "u216_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garis pantai",
        sentenceWithBlank = "海岸 (________)",
        targetHanzi = "海岸",
        targetPinyin = "hǎi’àn",
        correctAnswer = "haian",
        keyboardKeys = listOf("h", "a", "i", "n", "e", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "海岸"
    ),

    Exercise(
        id = "u216_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 我们 沿着 河 岸 慢慢 散步",
        targetPinyin = "Bàngwǎn wǒmen yánzhe hé àn mànmàn sànbù",
        targetTranslation = "Sore hari kami berjalan santai menyusuri tepi sungai.",
        correctAnswer = "Sore hari kami berjalan santai menyusuri tepi sungai.",
        audioToSpeak = "傍晚我们沿着河岸慢慢散步",
        options = listOf(
            "Sore hari kami berjalan santai menyusuri tepi sungai.",
            "Di padang rumput musim panas ternak bergerombol bagai lukisan.",
            "Pertama kali wisata ke dataran tinggi harus waspada kurang oksigen.",
            "Di lereng gunung musim semi bermekaran bunga persik merah muda."
        )
    ),

    Exercise(
        id = "u216_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 段 海岸 线 的 风景 非常 壮丽",
        targetPinyin = "Zhè duàn hǎi’àn xiàn de fēngjǐng fēicháng zhuànglì",
        targetTranslation = "Pemandangan garis pantai ini sangat megah.",
        correctAnswer = "Pemandangan garis pantai ini sangat megah.",
        illustrationRes = 0,
        audioToSpeak = "这段海岸线的风景非常壮丽",
        options = listOf(
            "Pemandangan garis pantai ini sangat megah.",
            "Di lereng gunung musim semi bermekaran bunga persik merah muda.",
            "Saya selalu ingin berkuda di padang rumput luas.",
            "Setelah hujan musim semi matahari hangat menyinari bumi."
        )
    ),

    Exercise(
        id = "u216_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore hari kami berjalan santai menyusuri tepi sungai.",
        targetHanzi = "傍晚 我们 沿着 河 岸 慢慢 散步",
        targetPinyin = "Bàngwǎn wǒmen yánzhe hé àn mànmàn sànbù",
        wordChips = listOf("沿着:yánzhe", "河:hé", "岸:àn", "我们:wǒmen", "慢慢:mànmàn", "散步:sànbù", "傍晚:Bàngwǎn"),
        correctAnswer = "傍晚,我们,沿着,河,岸,慢慢,散步",
        illustrationRes = 0,
        audioToSpeak = "傍晚我们沿着河岸慢慢散步"
    ),

    Exercise(
        id = "u216_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan garis pantai ini sangat megah.",
        targetHanzi = "这 段 海岸 线 的 风景 非常 壮丽",
        targetPinyin = "Zhè duàn hǎi’àn xiàn de fēngjǐng fēicháng zhuànglì",
        wordChips = listOf("的:de", "非常:fēicháng", "线:xiàn", "这:Zhè", "海岸:hǎi’àn", "壮丽:zhuànglì", "段:duàn", "风景:fēngjǐng"),
        correctAnswer = "这,段,海岸,线,的,风景,非常,壮丽",
        audioToSpeak = "这段海岸线的风景非常壮丽"
    )
)

val bab216Stage1Part2Exercises = listOf(
    Exercise(
        id = "u216_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海岸",
        targetPinyin = "hǎi’àn",
        targetTranslation = "garis pantai",
        correctAnswer = "garis pantai",
        audioToSpeak = "海岸",
        pictureOptions = listOf(
            PictureOption("u216_s1_p2_opt1_1", "garis pantai", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u216_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u216_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u216_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沿海",
        targetPinyin = "yánhǎi",
        targetTranslation = "pesisir / sepanjang pantai",
        correctAnswer = "pesisir / sepanjang pantai",
        audioToSpeak = "沿海",
        pictureOptions = listOf(
            PictureOption("u216_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u216_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u216_s1_p2_opt2_1", "pesisir / sepanjang pantai", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u216_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岸",
        targetPinyin = "àn",
        targetTranslation = "tepi (sungai/laut)",
        correctAnswer = "tepi (sungai/laut)",
        audioToSpeak = "岸",
        pictureOptions = listOf(
            PictureOption("u216_s1_p2_q3_pc1_opt2", "tepi (sungai/laut)", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s1_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u216_s1_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u216_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u216_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s1_p2_m3_1", "岸", "àn", "tepi (sungai/laut)"),
            MatchPairItem("u216_s1_p2_m3_2", "海岸", "hǎi’àn", "garis pantai"),
            MatchPairItem("u216_s1_p2_m3_3", "沿海", "yánhǎi", "pesisir / sepanjang pantai")
        )
    ),

    Exercise(
        id = "u216_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garis pantai",
        sentenceWithBlank = "海岸 (________)",
        targetHanzi = "海岸",
        targetPinyin = "hǎi’àn",
        correctAnswer = "haian",
        keyboardKeys = listOf("h", "a", "i", "n", "e", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "海岸"
    ),

    Exercise(
        id = "u216_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesisir / sepanjang pantai",
        sentenceWithBlank = "沿海 (________)",
        targetHanzi = "沿海",
        targetPinyin = "yánhǎi",
        correctAnswer = "yanhai",
        keyboardKeys = listOf("y", "a", "n", "h", "i", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "沿海"
    ),

    Exercise(
        id = "u216_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沿海 城市 的 海鲜 总是 特别 新鲜",
        targetPinyin = "Yánhǎi chéngshì de hǎixiān zǒngshì tèbié xīnxiān",
        targetTranslation = "Makanan laut kota pesisir selalu sangat segar.",
        correctAnswer = "Makanan laut kota pesisir selalu sangat segar.",
        audioToSpeak = "沿海城市的海鲜总是特别新鲜",
        options = listOf(
            "Makanan laut kota pesisir selalu sangat segar.",
            "Pertama kali wisata ke dataran tinggi harus waspada kurang oksigen.",
            "Di lereng gunung musim semi bermekaran bunga persik merah muda.",
            "Saya selalu ingin berkuda di padang rumput luas."
        )
    ),

    Exercise(
        id = "u216_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小船 平安 地 靠 了 岸",
        targetPinyin = "Xiǎochuán píng’ān de kào le àn",
        targetTranslation = "Perahu kecil merapat ke tepi dengan selamat.",
        correctAnswer = "Perahu kecil merapat ke tepi dengan selamat.",
        illustrationRes = 0,
        audioToSpeak = "小船平安地靠了岸",
        options = listOf(
            "Perahu kecil merapat ke tepi dengan selamat.",
            "Saya selalu ingin berkuda di padang rumput luas.",
            "Setelah hujan musim semi matahari hangat menyinari bumi.",
            "Topografi daerah ini didominasi pegunungan dan perbukitan."
        )
    ),

    Exercise(
        id = "u216_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makanan laut kota pesisir selalu sangat segar.",
        targetHanzi = "沿海 城市 的 海鲜 总是 特别 新鲜",
        targetPinyin = "Yánhǎi chéngshì de hǎixiān zǒngshì tèbié xīnxiān",
        wordChips = listOf("特别:tèbié", "海鲜:hǎixiān", "城市:chéngshì", "沿海:Yánhǎi", "新鲜:xīnxiān", "总是:zǒngshì", "的:de"),
        correctAnswer = "沿海,城市,的,海鲜,总是,特别,新鲜",
        illustrationRes = 0,
        audioToSpeak = "沿海城市的海鲜总是特别新鲜"
    ),

    Exercise(
        id = "u216_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perahu kecil merapat ke tepi dengan selamat.",
        targetHanzi = "小船 平安 地 靠 了 岸",
        targetPinyin = "Xiǎochuán píng’ān de kào le àn",
        wordChips = listOf("靠:kào", "地:de", "岸:àn", "平安:píng’ān", "小船:Xiǎochuán", "了:le"),
        correctAnswer = "小船,平安,地,靠,了,岸",
        audioToSpeak = "小船平安地靠了岸"
    )
)
