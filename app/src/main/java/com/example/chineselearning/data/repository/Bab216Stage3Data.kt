package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab216Stage3Part1Exercises = listOf(
    Exercise(
        id = "u216_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春雨过后温暖的阳光照耀着大地",
        targetPinyin = "Chūnyǔ guòhòu wēnnuǎn de yángguāng zhàoyào zhe dàdì",
        targetTranslation = "Setelah hujan musim semi matahari hangat menyinari bumi.",
        dialogueSpeakerText = "这个地区的地形以山地和丘陵为主",
        dialogueSpeakerPinyin = "Zhège dìqū de dìxíng yǐ shāndì hé qiūlíng wéizhǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("着:zhe", "大地:dàdì", "阳光:yángguāng", "春雨:Chūnyǔ", "温暖:wēnnuǎn", "过后:guòhòu", "的:de", "照耀:zhàoyào"),
        correctAnswer = "春雨,过后,温暖,的,阳光,照耀,着,大地",
        audioToSpeak = "春雨过后温暖的阳光照耀着大地"
    ),
    Exercise(
        id = "u216_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个地区的地形以山地和丘陵为主",
        targetPinyin = "Zhège dìqū de dìxíng yǐ shāndì hé qiūlíng wéizhǔ",
        targetTranslation = "Topografi daerah ini didominasi pegunungan dan perbukitan.",
        dialogueSpeakerText = "春雨过后温暖的阳光照耀着大地",
        dialogueSpeakerPinyin = "Chūnyǔ guòhòu wēnnuǎn de yángguāng zhàoyào zhe dàdì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "和:hé", "地区:dìqū", "为主:wéizhǔ", "地形:dìxíng", "山地:shāndì", "丘陵:qiūlíng", "这个:Zhège", "以:yǐ"),
        correctAnswer = "这个,地区,的,地形,以,山地,和,丘陵,为主",
        audioToSpeak = "这个地区的地形以山地和丘陵为主"
    ),
    Exercise(
        id = "u216_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春雨过后温暖的阳光照耀着大地",
        targetPinyin = "Chūnyǔ guòhòu wēnnuǎn de yángguāng zhàoyào zhe dàdì",
        targetTranslation = "Setelah hujan musim semi matahari hangat menyinari bumi.",
        sentenceWithBlank = "____ 过后 温暖 的 阳光 照耀 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春雨:Chūnyǔ", "大地:dàdì", "着:zhe", "阳光:yángguāng"),
        correctAnswer = "春雨,大地",
        audioToSpeak = "春雨过后温暖的阳光照耀着大地"
    ),
    Exercise(
        id = "u216_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个地区的地形以山地和丘陵为主",
        targetPinyin = "Zhège dìqū de dìxíng yǐ shāndì hé qiūlíng wéizhǔ",
        targetTranslation = "Topografi daerah ini didominasi pegunungan dan perbukitan.",
        sentenceWithBlank = "____ 地区 的 地形 以 山地 和 丘陵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "为主:wéizhǔ", "的:de", "和:hé"),
        correctAnswer = "这个,为主",
        audioToSpeak = "这个地区的地形以山地和丘陵为主"
    ),
    Exercise(
        id = "u216_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大地",
        targetPinyin = "dàdì",
        targetTranslation = "bumi / daratan luas",
        correctAnswer = "bumi / daratan luas",
        audioToSpeak = "大地",
        pictureOptions = listOf(
            PictureOption("u216_s3_p1_opt1_1", "bumi / daratan luas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u216_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u216_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u216_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u216_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地形",
        targetPinyin = "dìxíng",
        targetTranslation = "topografi / kontur tanah",
        correctAnswer = "topografi / kontur tanah",
        audioToSpeak = "地形",
        pictureOptions = listOf(
            PictureOption("u216_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u216_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u216_s3_p1_opt2_1", "topografi / kontur tanah", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u216_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地质",
        targetPinyin = "dìzhì",
        targetTranslation = "geologi",
        correctAnswer = "geologi",
        audioToSpeak = "地质",
        pictureOptions = listOf(
            PictureOption("u216_s3_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u216_s3_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u216_s3_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u216_s3_p1_q3_pc1_opt3", "geologi", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u216_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s3_p1_m3_1", "大地", "dàdì", "bumi / daratan luas"),
            MatchPairItem("u216_s3_p1_m3_2", "地形", "dìxíng", "topografi / kontur tanah"),
            MatchPairItem("u216_s3_p1_m3_3", "地质", "dìzhì", "geologi")
        )
    ),

    Exercise(
        id = "u216_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bumi / daratan luas",
        sentenceWithBlank = "大地 (________)",
        targetHanzi = "大地",
        targetPinyin = "dàdì",
        correctAnswer = "dadi",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "大地"
    ),

    Exercise(
        id = "u216_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "topografi / kontur tanah",
        sentenceWithBlank = "地形 (________)",
        targetHanzi = "地形",
        targetPinyin = "dìxíng",
        correctAnswer = "dixing",
        keyboardKeys = listOf("d", "i", "x", "n", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "地形"
    ),

    Exercise(
        id = "u216_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春雨 过后 温暖 的 阳光 照耀 着 大地",
        targetPinyin = "Chūnyǔ guòhòu wēnnuǎn de yángguāng zhàoyào zhe dàdì",
        targetTranslation = "Setelah hujan musim semi matahari hangat menyinari bumi.",
        correctAnswer = "Setelah hujan musim semi matahari hangat menyinari bumi.",
        audioToSpeak = "春雨过后温暖的阳光照耀着大地",
        options = listOf(
            "Setelah hujan musim semi matahari hangat menyinari bumi.",
            "Saya selalu ingin berkuda di padang rumput luas.",
            "Topografi daerah ini didominasi pegunungan dan perbukitan.",
            "Bebatuan di taman geologi nasional ini sangat unik."
        )
    ),

    Exercise(
        id = "u216_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 地区 的 地形 以 山地 和 丘陵 为主",
        targetPinyin = "Zhège dìqū de dìxíng yǐ shāndì hé qiūlíng wéizhǔ",
        targetTranslation = "Topografi daerah ini didominasi pegunungan dan perbukitan.",
        correctAnswer = "Topografi daerah ini didominasi pegunungan dan perbukitan.",
        illustrationRes = 0,
        audioToSpeak = "这个地区的地形以山地和丘陵为主",
        options = listOf(
            "Topografi daerah ini didominasi pegunungan dan perbukitan.",
            "Museum alam memamerkan fosil dinosaurus yang berharga.",
            "Awan di langit bentuknya bermacam-macam sangat indah.",
            "Rutin membaca membuatnya memiliki pembawaan yang anggun."
        )
    ),

    Exercise(
        id = "u216_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah hujan musim semi matahari hangat menyinari bumi.",
        targetHanzi = "春雨 过后 温暖 的 阳光 照耀 着 大地",
        targetPinyin = "Chūnyǔ guòhòu wēnnuǎn de yángguāng zhàoyào zhe dàdì",
        wordChips = listOf("着:zhe", "大地:dàdì", "阳光:yángguāng", "春雨:Chūnyǔ", "温暖:wēnnuǎn", "过后:guòhòu", "的:de", "照耀:zhàoyào"),
        correctAnswer = "春雨,过后,温暖,的,阳光,照耀,着,大地",
        illustrationRes = 0,
        audioToSpeak = "春雨过后温暖的阳光照耀着大地"
    ),

    Exercise(
        id = "u216_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Topografi daerah ini didominasi pegunungan dan perbukitan.",
        targetHanzi = "这个 地区 的 地形 以 山地 和 丘陵 为主",
        targetPinyin = "Zhège dìqū de dìxíng yǐ shāndì hé qiūlíng wéizhǔ",
        wordChips = listOf("的:de", "和:hé", "地区:dìqū", "为主:wéizhǔ", "地形:dìxíng", "山地:shāndì", "丘陵:qiūlíng", "这个:Zhège", "以:yǐ"),
        correctAnswer = "这个,地区,的,地形,以,山地,和,丘陵,为主",
        audioToSpeak = "这个地区的地形以山地和丘陵为主"
    )
)

val bab216Stage3Part2Exercises = listOf(
    Exercise(
        id = "u216_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地形",
        targetPinyin = "dìxíng",
        targetTranslation = "topografi / kontur tanah",
        correctAnswer = "topografi / kontur tanah",
        audioToSpeak = "地形",
        pictureOptions = listOf(
            PictureOption("u216_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u216_s3_p2_opt1_1", "topografi / kontur tanah", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u216_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u216_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地质",
        targetPinyin = "dìzhì",
        targetTranslation = "geologi",
        correctAnswer = "geologi",
        audioToSpeak = "地质",
        pictureOptions = listOf(
            PictureOption("u216_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u216_s3_p2_opt2_1", "geologi", "", R.drawable.art_edu_study, true),
            PictureOption("u216_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u216_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u216_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大地",
        targetPinyin = "dàdì",
        targetTranslation = "bumi / daratan luas",
        correctAnswer = "bumi / daratan luas",
        audioToSpeak = "大地",
        pictureOptions = listOf(
            PictureOption("u216_s3_p2_q3_pc1_opt3", "bumi / daratan luas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u216_s3_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u216_s3_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u216_s3_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u216_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s3_p2_m3_1", "大地", "dàdì", "bumi / daratan luas"),
            MatchPairItem("u216_s3_p2_m3_2", "地形", "dìxíng", "topografi / kontur tanah"),
            MatchPairItem("u216_s3_p2_m3_3", "地质", "dìzhì", "geologi")
        )
    ),

    Exercise(
        id = "u216_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "topografi / kontur tanah",
        sentenceWithBlank = "地形 (________)",
        targetHanzi = "地形",
        targetPinyin = "dìxíng",
        correctAnswer = "dixing",
        keyboardKeys = listOf("d", "i", "x", "n", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "地形"
    ),

    Exercise(
        id = "u216_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "geologi",
        sentenceWithBlank = "地质 (________)",
        targetHanzi = "地质",
        targetPinyin = "dìzhì",
        correctAnswer = "dizhi",
        keyboardKeys = listOf("d", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "地质"
    ),

    Exercise(
        id = "u216_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 国家 地质 公园 的 岩石 非常 奇特",
        targetPinyin = "Zhè zuò guójiā dìzhì gōngyuán de yánshí fēicháng qítè",
        targetTranslation = "Bebatuan di taman geologi nasional ini sangat unik.",
        correctAnswer = "Bebatuan di taman geologi nasional ini sangat unik.",
        audioToSpeak = "这座国家地质公园的岩石非常奇特",
        options = listOf(
            "Bebatuan di taman geologi nasional ini sangat unik.",
            "Setelah hujan musim semi matahari hangat menyinari bumi.",
            "Topografi daerah ini didominasi pegunungan dan perbukitan.",
            "Sebelum membangun rel kereta wajib mensurvei kondisi geologi."
        )
    ),

    Exercise(
        id = "u216_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "修建 铁路 前 必须 勘察 沿线 地质 情况",
        targetPinyin = "Xiūjiàn tiělù qián bìxū kānchá yánxiàn dìzhì qíngkuàng",
        targetTranslation = "Sebelum membangun rel kereta wajib mensurvei kondisi geologi.",
        correctAnswer = "Sebelum membangun rel kereta wajib mensurvei kondisi geologi.",
        illustrationRes = 0,
        audioToSpeak = "修建铁路前必须勘察沿线地质情况",
        options = listOf(
            "Sebelum membangun rel kereta wajib mensurvei kondisi geologi.",
            "Awan di langit bentuknya bermacam-macam sangat indah.",
            "Rutin membaca membuatnya memiliki pembawaan yang anggun.",
            "Ilmuwan mempelajari fosil untuk memahami makhluk purba."
        )
    ),

    Exercise(
        id = "u216_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bebatuan di taman geologi nasional ini sangat unik.",
        targetHanzi = "这 座 国家 地质 公园 的 岩石 非常 奇特",
        targetPinyin = "Zhè zuò guójiā dìzhì gōngyuán de yánshí fēicháng qítè",
        wordChips = listOf("的:de", "公园:gōngyuán", "奇特:qítè", "国家:guójiā", "非常:fēicháng", "地质:dìzhì", "这:Zhè", "岩石:yánshí", "座:zuò"),
        correctAnswer = "这,座,国家,地质,公园,的,岩石,非常,奇特",
        illustrationRes = 0,
        audioToSpeak = "这座国家地质公园的岩石非常奇特"
    ),

    Exercise(
        id = "u216_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum membangun rel kereta wajib mensurvei kondisi geologi.",
        targetHanzi = "修建 铁路 前 必须 勘察 沿线 地质 情况",
        targetPinyin = "Xiūjiàn tiělù qián bìxū kānchá yánxiàn dìzhì qíngkuàng",
        wordChips = listOf("必须:bìxū", "修建:Xiūjiàn", "情况:qíngkuàng", "地质:dìzhì", "前:qián", "铁路:tiělù", "沿线:yánxiàn", "勘察:kānchá"),
        correctAnswer = "修建,铁路,前,必须,勘察,沿线,地质,情况",
        audioToSpeak = "修建铁路前必须勘察沿线地质情况"
    )
)
