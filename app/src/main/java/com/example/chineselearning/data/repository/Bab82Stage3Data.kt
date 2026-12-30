package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage3Part1Exercises = listOf(
    Exercise(
        id = "u82_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥骑电动车上班。",
        targetPinyin = "Gēge qí diàndòngchē shàngbān.",
        targetTranslation = "Kakak naik motor listrik ke kantor.",
        dialogueSpeakerText = "我坐动车去南京。",
        dialogueSpeakerPinyin = "Wǒ zuò dòngchē qù Nánjīng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电动车:diàndòngchē", "骑:qí", "上班。:shàngbān.", "哥哥:Gēge"),
        correctAnswer = "哥哥,骑,电动车,上班。",
        audioToSpeak = "哥哥骑电动车上班。"
    ),
    Exercise(
        id = "u82_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我坐动车去南京。",
        targetPinyin = "Wǒ zuò dòngchē qù Nánjīng.",
        targetTranslation = "Saya naik kereta cepat ke Nanjing.",
        dialogueSpeakerText = "哥哥骑电动车上班。",
        dialogueSpeakerPinyin = "Gēge qí diàndòngchē shàngbān.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "动车:dòngchē", "我:Wǒ", "南京。:Nánjīng.", "坐:zuò"),
        correctAnswer = "我,坐,动车,去,南京。",
        audioToSpeak = "我坐动车去南京。"
    ),
    Exercise(
        id = "u82_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥骑电动车上班。",
        targetPinyin = "Gēge qí diàndòngchē shàngbān.",
        targetTranslation = "Kakak naik motor listrik ke kantor.",
        sentenceWithBlank = "____ 骑 电动车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "上班。:shàngbān.", "电动车:diàndòngchē", "骑:qí"),
        correctAnswer = "哥哥,上班。",
        audioToSpeak = "哥哥骑电动车上班。"
    ),
    Exercise(
        id = "u82_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我坐动车去南京。",
        targetPinyin = "Wǒ zuò dòngchē qù Nánjīng.",
        targetTranslation = "Saya naik kereta cepat ke Nanjing.",
        sentenceWithBlank = "____ 坐 动车 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "南京。:Nánjīng.", "去:qù", "动车:dòngchē"),
        correctAnswer = "我,南京。",
        audioToSpeak = "我坐动车去南京。"
    ),
    Exercise(
        id = "u82_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电动车",
        targetPinyin = "diàndòngchē",
        targetTranslation = "Kendaraan listrik",
        correctAnswer = "Kendaraan listrik",
        audioToSpeak = "电动车",
        pictureOptions = listOf(
            PictureOption("u82_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u82_s3_p1_opt1_1", "Kendaraan listrik", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u82_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u82_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动车",
        targetPinyin = "dòngchē",
        targetTranslation = "Kereta cepat",
        correctAnswer = "Kereta cepat",
        audioToSpeak = "动车",
        pictureOptions = listOf(
            PictureOption("u82_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u82_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u82_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u82_s3_p1_opt2_1", "Kereta cepat", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u82_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通",
        targetPinyin = "tōng",
        targetTranslation = "Tembus / terhubung / lancar",
        correctAnswer = "Tembus / terhubung / lancar",
        audioToSpeak = "通",
        pictureOptions = listOf(
            PictureOption("u82_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u82_s3_p1_q3_pc1_opt4", "Tembus / terhubung / lancar", "", R.drawable.art_digi_internet, true),
            PictureOption("u82_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u82_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u82_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s3_p1_m3_1", "电动车", "diàndòngchē", "Kendaraan listrik"),
            MatchPairItem("u82_s3_p1_m3_2", "动车", "dòngchē", "Kereta cepat"),
            MatchPairItem("u82_s3_p1_m3_3", "通", "tōng", "Tembus / terhubung / lancar")
        )
    ),

    Exercise(
        id = "u82_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kendaraan listrik",
        sentenceWithBlank = "电动车 (________)",
        targetHanzi = "电动车",
        targetPinyin = "diàndòngchē",
        correctAnswer = "diandongche",
        keyboardKeys = listOf("d", "i", "a", "n", "o", "g", "c", "h", "e", "u", "s", "t"),
        audioToSpeak = "电动车"
    ),

    Exercise(
        id = "u82_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kereta cepat",
        sentenceWithBlank = "动车 (________)",
        targetHanzi = "动车",
        targetPinyin = "dòngchē",
        correctAnswer = "dongche",
        keyboardKeys = listOf("d", "o", "n", "g", "c", "h", "e", "a", "i", "u", "s", "t"),
        audioToSpeak = "动车"
    ),

    Exercise(
        id = "u82_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 骑 电动车 上班。",
        targetPinyin = "Gēge qí diàndòngchē shàngbān.",
        targetTranslation = "Kakak naik motor listrik ke kantor.",
        correctAnswer = "Kakak naik motor listrik ke kantor.",
        audioToSpeak = "哥哥骑电动车上班。",
        options = listOf(
            "Kakak naik motor listrik ke kantor.",
            "Karena macet, hari ini saya terlambat.",
            "Saya naik kereta cepat ke Nanjing.",
            "Jalan ini langsung tembus ke stasiun kereta."
        )
    ),

    Exercise(
        id = "u82_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 坐 动车 去 南京。",
        targetPinyin = "Wǒ zuò dòngchē qù Nánjīng.",
        targetTranslation = "Saya naik kereta cepat ke Nanjing.",
        correctAnswer = "Saya naik kereta cepat ke Nanjing.",
        illustrationRes = 0,
        audioToSpeak = "我坐动车去南京。",
        options = listOf(
            "Saya naik kereta cepat ke Nanjing.",
            "Kecepatan kereta sangat tinggi.",
            "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
            "Di jalan tol tidak boleh berhenti parkir."
        )
    ),

    Exercise(
        id = "u82_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak naik motor listrik ke kantor.",
        targetHanzi = "哥哥 骑 电动车 上班。",
        targetPinyin = "Gēge qí diàndòngchē shàngbān.",
        wordChips = listOf("电动车:diàndòngchē", "骑:qí", "上班。:shàngbān.", "哥哥:Gēge"),
        correctAnswer = "哥哥,骑,电动车,上班。",
        illustrationRes = 0,
        audioToSpeak = "哥哥骑电动车上班。"
    ),

    Exercise(
        id = "u82_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya naik kereta cepat ke Nanjing.",
        targetHanzi = "我 坐 动车 去 南京。",
        targetPinyin = "Wǒ zuò dòngchē qù Nánjīng.",
        wordChips = listOf("去:qù", "动车:dòngchē", "我:Wǒ", "南京。:Nánjīng.", "坐:zuò"),
        correctAnswer = "我,坐,动车,去,南京。",
        audioToSpeak = "我坐动车去南京。"
    )
)

val bab82Stage3Part2Exercises = listOf(
    Exercise(
        id = "u82_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动车",
        targetPinyin = "dòngchē",
        targetTranslation = "Kereta cepat",
        correctAnswer = "Kereta cepat",
        audioToSpeak = "动车",
        pictureOptions = listOf(
            PictureOption("u82_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u82_s3_p2_opt1_1", "Kereta cepat", "", R.drawable.art_nature_bird, true),
            PictureOption("u82_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u82_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u82_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通",
        targetPinyin = "tōng",
        targetTranslation = "Tembus / terhubung / lancar",
        correctAnswer = "Tembus / terhubung / lancar",
        audioToSpeak = "通",
        pictureOptions = listOf(
            PictureOption("u82_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u82_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u82_s3_p2_opt2_1", "Tembus / terhubung / lancar", "", R.drawable.art_digi_internet, true),
            PictureOption("u82_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u82_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电动车",
        targetPinyin = "diàndòngchē",
        targetTranslation = "Kendaraan listrik",
        correctAnswer = "Kendaraan listrik",
        audioToSpeak = "电动车",
        pictureOptions = listOf(
            PictureOption("u82_s3_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u82_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u82_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u82_s3_p2_q3_pc1_opt4", "Kendaraan listrik", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u82_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s3_p2_m3_1", "电动车", "diàndòngchē", "Kendaraan listrik"),
            MatchPairItem("u82_s3_p2_m3_2", "动车", "dòngchē", "Kereta cepat"),
            MatchPairItem("u82_s3_p2_m3_3", "通", "tōng", "Tembus / terhubung / lancar")
        )
    ),

    Exercise(
        id = "u82_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kereta cepat",
        sentenceWithBlank = "动车 (________)",
        targetHanzi = "动车",
        targetPinyin = "dòngchē",
        correctAnswer = "dongche",
        keyboardKeys = listOf("d", "o", "n", "g", "c", "h", "e", "a", "i", "u", "s", "t"),
        audioToSpeak = "动车"
    ),

    Exercise(
        id = "u82_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tembus / terhubung / lancar",
        sentenceWithBlank = "通 (________)",
        targetHanzi = "通",
        targetPinyin = "tōng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "h", "s", "l", "m"),
        audioToSpeak = "通"
    ),

    Exercise(
        id = "u82_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 路 直接 通 到 火车站。",
        targetPinyin = "Zhètiáo lù zhíjiē tōng dào huǒchēzhàn.",
        targetTranslation = "Jalan ini langsung tembus ke stasiun kereta.",
        correctAnswer = "Jalan ini langsung tembus ke stasiun kereta.",
        audioToSpeak = "这条路直接通到火车站。",
        options = listOf(
            "Jalan ini langsung tembus ke stasiun kereta.",
            "Kakak naik motor listrik ke kantor.",
            "Saya naik kereta cepat ke Nanjing.",
            "Sekarang makin banyak orang membeli kendaraan listrik."
        )
    ),

    Exercise(
        id = "u82_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 越来越 多 人 买 电动车。",
        targetPinyin = "Xiànzài yuèláiyuè duō rén mǎi diàndòngchē.",
        targetTranslation = "Sekarang makin banyak orang membeli kendaraan listrik.",
        correctAnswer = "Sekarang makin banyak orang membeli kendaraan listrik.",
        illustrationRes = 0,
        audioToSpeak = "现在越来越多人买电动车。",
        options = listOf(
            "Sekarang makin banyak orang membeli kendaraan listrik.",
            "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
            "Di jalan tol tidak boleh berhenti parkir.",
            "Kecepatan larinya lebih cepat daripada saya."
        )
    ),

    Exercise(
        id = "u82_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan ini langsung tembus ke stasiun kereta.",
        targetHanzi = "这条 路 直接 通 到 火车站。",
        targetPinyin = "Zhètiáo lù zhíjiē tōng dào huǒchēzhàn.",
        wordChips = listOf("到:dào", "通:tōng", "路:lù", "直接:zhíjiē", "这条:Zhètiáo", "火车站。:huǒchēzhàn."),
        correctAnswer = "这条,路,直接,通,到,火车站。",
        illustrationRes = 0,
        audioToSpeak = "这条路直接通到火车站。"
    ),

    Exercise(
        id = "u82_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang makin banyak orang membeli kendaraan listrik.",
        targetHanzi = "现在 越来越 多 人 买 电动车。",
        targetPinyin = "Xiànzài yuèláiyuè duō rén mǎi diàndòngchē.",
        wordChips = listOf("人:rén", "买:mǎi", "越来越:yuèláiyuè", "电动车。:diàndòngchē.", "现在:Xiànzài", "多:duō"),
        correctAnswer = "现在,越来越,多,人,买,电动车。",
        audioToSpeak = "现在越来越多人买电动车。"
    )
)
