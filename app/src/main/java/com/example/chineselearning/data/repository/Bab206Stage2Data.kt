package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab206Stage2Part1Exercises = listOf(
    Exercise(
        id = "u206_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多喝牛奶晒太阳可以让骨头更结实",
        targetPinyin = "Duō hē niúnǎi shàitàiyáng kěyǐ ràng gǔtou gèng jiēshi",
        targetTranslation = "Banyak minum susu dan berjemur membuat tulang lebih kuat.",
        dialogueSpeakerText = "保护孩子是父母天生的本能",
        dialogueSpeakerPinyin = "Bǎohù háizi shì fùmǔ tiānshēng de běnnéng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喝:hē", "让:ràng", "多:Duō", "可以:kěyǐ", "骨头:gǔtou", "晒太阳:shàitàiyáng", "牛奶:niúnǎi", "更:gèng", "结实:jiēshi"),
        correctAnswer = "多,喝,牛奶,晒太阳,可以,让,骨头,更,结实",
        audioToSpeak = "多喝牛奶晒太阳可以让骨头更结实"
    ),
    Exercise(
        id = "u206_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "保护孩子是父母天生的本能",
        targetPinyin = "Bǎohù háizi shì fùmǔ tiānshēng de běnnéng",
        targetTranslation = "Melindungi anak adalah naluri alami orang tua.",
        dialogueSpeakerText = "多喝牛奶晒太阳可以让骨头更结实",
        dialogueSpeakerPinyin = "Duō hē niúnǎi shàitàiyáng kěyǐ ràng gǔtou gèng jiēshi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("父母:fùmǔ", "天生:tiānshēng", "是:shì", "本能:běnnéng", "的:de", "孩子:háizi", "保护:Bǎohù"),
        correctAnswer = "保护,孩子,是,父母,天生,的,本能",
        audioToSpeak = "保护孩子是父母天生的本能"
    ),
    Exercise(
        id = "u206_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多喝牛奶晒太阳可以让骨头更结实",
        targetPinyin = "Duō hē niúnǎi shàitàiyáng kěyǐ ràng gǔtou gèng jiēshi",
        targetTranslation = "Banyak minum susu dan berjemur membuat tulang lebih kuat.",
        sentenceWithBlank = "____ 喝 牛奶 晒太阳 可以 让 骨头 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "结实:jiēshi", "喝:hē", "让:ràng"),
        correctAnswer = "多,结实",
        audioToSpeak = "多喝牛奶晒太阳可以让骨头更结实"
    ),
    Exercise(
        id = "u206_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "保护孩子是父母天生的本能",
        targetPinyin = "Bǎohù háizi shì fùmǔ tiānshēng de běnnéng",
        targetTranslation = "Melindungi anak adalah naluri alami orang tua.",
        sentenceWithBlank = "____ 孩子 是 父母 天生 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("保护:Bǎohù", "本能:běnnéng", "父母:fùmǔ", "天生:tiānshēng"),
        correctAnswer = "保护,本能",
        audioToSpeak = "保护孩子是父母天生的本能"
    ),
    Exercise(
        id = "u206_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骨头",
        targetPinyin = "gǔtou",
        targetTranslation = "tulang",
        correctAnswer = "tulang",
        audioToSpeak = "骨头",
        pictureOptions = listOf(
            PictureOption("u206_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u206_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u206_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u206_s2_p1_opt1_1", "tulang", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u206_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本能",
        targetPinyin = "běnnéng",
        targetTranslation = "naluri / insting",
        correctAnswer = "naluri / insting",
        audioToSpeak = "本能",
        pictureOptions = listOf(
            PictureOption("u206_s2_p1_opt2_1", "naluri / insting", "", R.drawable.art_digi_internet, true),
            PictureOption("u206_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u206_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u206_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u206_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寿命",
        targetPinyin = "shòumìng",
        targetTranslation = "usia hidup / masa pakai",
        correctAnswer = "usia hidup / masa pakai",
        audioToSpeak = "寿命",
        pictureOptions = listOf(
            PictureOption("u206_s2_p1_q3_pc1_opt3", "usia hidup / masa pakai", "", R.drawable.art_med_healthy, true),
            PictureOption("u206_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u206_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u206_s2_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u206_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s2_p1_m3_1", "骨头", "gǔtou", "tulang"),
            MatchPairItem("u206_s2_p1_m3_2", "本能", "běnnéng", "naluri / insting"),
            MatchPairItem("u206_s2_p1_m3_3", "寿命", "shòumìng", "usia hidup / masa pakai")
        )
    ),

    Exercise(
        id = "u206_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tulang",
        sentenceWithBlank = "骨头 (________)",
        targetHanzi = "骨头",
        targetPinyin = "gǔtou",
        correctAnswer = "gutou",
        keyboardKeys = listOf("g", "u", "t", "o", "a", "e", "i", "n", "h", "s", "l", "m"),
        audioToSpeak = "骨头"
    ),

    Exercise(
        id = "u206_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naluri / insting",
        sentenceWithBlank = "本能 (________)",
        targetHanzi = "本能",
        targetPinyin = "běnnéng",
        correctAnswer = "benneng",
        keyboardKeys = listOf("b", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "本能"
    ),

    Exercise(
        id = "u206_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 喝 牛奶 晒太阳 可以 让 骨头 更 结实",
        targetPinyin = "Duō hē niúnǎi shàitàiyáng kěyǐ ràng gǔtou gèng jiēshi",
        targetTranslation = "Banyak minum susu dan berjemur membuat tulang lebih kuat.",
        correctAnswer = "Banyak minum susu dan berjemur membuat tulang lebih kuat.",
        audioToSpeak = "多喝牛奶晒太阳可以让骨头更结实",
        options = listOf(
            "Banyak minum susu dan berjemur membuat tulang lebih kuat.",
            "Kemajuan kedokteran modern memperpanjang usia hidup manusia.",
            "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
            "Ibu suka membeli sayuran organik segar di supermarket."
        )
    ),

    Exercise(
        id = "u206_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "保护 孩子 是 父母 天生 的 本能",
        targetPinyin = "Bǎohù háizi shì fùmǔ tiānshēng de běnnéng",
        targetTranslation = "Melindungi anak adalah naluri alami orang tua.",
        correctAnswer = "Melindungi anak adalah naluri alami orang tua.",
        illustrationRes = 0,
        audioToSpeak = "保护孩子是父母天生的本能",
        options = listOf(
            "Melindungi anak adalah naluri alami orang tua.",
            "Sepiring kacang tanah goreng ini harum dan renyah.",
            "Kemeja katun murni ini sangat lembut dipakai.",
            "Kalau alergi kacang tanah saat beli camilan harus cek komposisi."
        )
    ),

    Exercise(
        id = "u206_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak minum susu dan berjemur membuat tulang lebih kuat.",
        targetHanzi = "多 喝 牛奶 晒太阳 可以 让 骨头 更 结实",
        targetPinyin = "Duō hē niúnǎi shàitàiyáng kěyǐ ràng gǔtou gèng jiēshi",
        wordChips = listOf("喝:hē", "让:ràng", "多:Duō", "可以:kěyǐ", "骨头:gǔtou", "晒太阳:shàitàiyáng", "牛奶:niúnǎi", "更:gèng", "结实:jiēshi"),
        correctAnswer = "多,喝,牛奶,晒太阳,可以,让,骨头,更,结实",
        illustrationRes = 0,
        audioToSpeak = "多喝牛奶晒太阳可以让骨头更结实"
    ),

    Exercise(
        id = "u206_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi anak adalah naluri alami orang tua.",
        targetHanzi = "保护 孩子 是 父母 天生 的 本能",
        targetPinyin = "Bǎohù háizi shì fùmǔ tiānshēng de běnnéng",
        wordChips = listOf("父母:fùmǔ", "天生:tiānshēng", "是:shì", "本能:běnnéng", "的:de", "孩子:háizi", "保护:Bǎohù"),
        correctAnswer = "保护,孩子,是,父母,天生,的,本能",
        audioToSpeak = "保护孩子是父母天生的本能"
    )
)

val bab206Stage2Part2Exercises = listOf(
    Exercise(
        id = "u206_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本能",
        targetPinyin = "běnnéng",
        targetTranslation = "naluri / insting",
        correctAnswer = "naluri / insting",
        audioToSpeak = "本能",
        pictureOptions = listOf(
            PictureOption("u206_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u206_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u206_s2_p2_opt1_1", "naluri / insting", "", R.drawable.art_digi_internet, true),
            PictureOption("u206_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u206_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寿命",
        targetPinyin = "shòumìng",
        targetTranslation = "usia hidup / masa pakai",
        correctAnswer = "usia hidup / masa pakai",
        audioToSpeak = "寿命",
        pictureOptions = listOf(
            PictureOption("u206_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u206_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u206_s2_p2_opt2_1", "usia hidup / masa pakai", "", R.drawable.art_med_healthy, true),
            PictureOption("u206_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u206_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骨头",
        targetPinyin = "gǔtou",
        targetTranslation = "tulang",
        correctAnswer = "tulang",
        audioToSpeak = "骨头",
        pictureOptions = listOf(
            PictureOption("u206_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u206_s2_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u206_s2_p2_q3_pc1_opt2", "tulang", "", R.drawable.art_med_healthy, true),
            PictureOption("u206_s2_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u206_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s2_p2_m3_1", "骨头", "gǔtou", "tulang"),
            MatchPairItem("u206_s2_p2_m3_2", "本能", "běnnéng", "naluri / insting"),
            MatchPairItem("u206_s2_p2_m3_3", "寿命", "shòumìng", "usia hidup / masa pakai")
        )
    ),

    Exercise(
        id = "u206_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naluri / insting",
        sentenceWithBlank = "本能 (________)",
        targetHanzi = "本能",
        targetPinyin = "běnnéng",
        correctAnswer = "benneng",
        keyboardKeys = listOf("b", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "本能"
    ),

    Exercise(
        id = "u206_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "usia hidup / masa pakai",
        sentenceWithBlank = "寿命 (________)",
        targetHanzi = "寿命",
        targetPinyin = "shòumìng",
        correctAnswer = "shouming",
        keyboardKeys = listOf("s", "h", "o", "u", "m", "i", "n", "g", "a", "e", "t", "l"),
        audioToSpeak = "寿命"
    ),

    Exercise(
        id = "u206_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现代 医学 的 进步 延长 了 人类 的 寿命",
        targetPinyin = "Xiàndài yīxué de jìnbù yáncháng le rénlèi de shòumìng",
        targetTranslation = "Kemajuan kedokteran modern memperpanjang usia hidup manusia.",
        correctAnswer = "Kemajuan kedokteran modern memperpanjang usia hidup manusia.",
        audioToSpeak = "现代医学的进步延长了人类的寿命",
        options = listOf(
            "Kemajuan kedokteran modern memperpanjang usia hidup manusia.",
            "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
            "Ibu suka membeli sayuran organik segar di supermarket.",
            "Sepiring kacang tanah goreng ini harum dan renyah."
        )
    ),

    Exercise(
        id = "u206_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "正确 充电 可以 延长 手机 电池 的 寿命",
        targetPinyin = "Zhèngquè chōngdiàn kěyǐ yáncháng shǒujī diànchí de shòumìng",
        targetTranslation = "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
        correctAnswer = "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
        illustrationRes = 0,
        audioToSpeak = "正确充电可以延长手机电池的寿命",
        options = listOf(
            "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
            "Kemeja katun murni ini sangat lembut dipakai.",
            "Kalau alergi kacang tanah saat beli camilan harus cek komposisi.",
            "Sebelum meninggalkan kamar tolong matikan sakelar lampu."
        )
    ),

    Exercise(
        id = "u206_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemajuan kedokteran modern memperpanjang usia hidup manusia.",
        targetHanzi = "现代 医学 的 进步 延长 了 人类 的 寿命",
        targetPinyin = "Xiàndài yīxué de jìnbù yáncháng le rénlèi de shòumìng",
        wordChips = listOf("医学:yīxué", "了:le", "进步:jìnbù", "人类:rénlèi", "延长:yáncháng", "的:de", "寿命:shòumìng", "现代:Xiàndài", "的:de"),
        correctAnswer = "现代,医学,的,进步,延长,了,人类,的,寿命",
        illustrationRes = 0,
        audioToSpeak = "现代医学的进步延长了人类的寿命"
    ),

    Exercise(
        id = "u206_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
        targetHanzi = "正确 充电 可以 延长 手机 电池 的 寿命",
        targetPinyin = "Zhèngquè chōngdiàn kěyǐ yáncháng shǒujī diànchí de shòumìng",
        wordChips = listOf("的:de", "正确:Zhèngquè", "充电:chōngdiàn", "可以:kěyǐ", "延长:yáncháng", "寿命:shòumìng", "电池:diànchí", "手机:shǒujī"),
        correctAnswer = "正确,充电,可以,延长,手机,电池,的,寿命",
        audioToSpeak = "正确充电可以延长手机电池的寿命"
    )
)
