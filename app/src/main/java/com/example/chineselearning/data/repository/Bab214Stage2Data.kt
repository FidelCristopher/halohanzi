package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab214Stage2Part1Exercises = listOf(
    Exercise(
        id = "u214_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈戴上这条珍珠项链显得很优雅",
        targetPinyin = "Māma dài shàng zhè tiáo zhēnzhū xiàngliàn xiǎnde hěn yōuyǎ",
        targetTranslation = "Ibu memakai kalung mutiara ini tampak sangat anggun.",
        dialogueSpeakerText = "商场一楼有许多知名珠宝品牌",
        dialogueSpeakerPinyin = "Shāngchǎng yīlóu yǒu xǔduō zhīmíng zhūbǎo pǐnpái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("戴:dài", "妈妈:Māma", "条:tiáo", "珍珠:zhēnzhū", "优雅:yōuyǎ", "这:zhè", "很:hěn", "项链:xiàngliàn", "上:shàng", "显得:xiǎnde"),
        correctAnswer = "妈妈,戴,上,这,条,珍珠,项链,显得,很,优雅",
        audioToSpeak = "妈妈戴上这条珍珠项链显得很优雅"
    ),
    Exercise(
        id = "u214_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "商场一楼有许多知名珠宝品牌",
        targetPinyin = "Shāngchǎng yīlóu yǒu xǔduō zhīmíng zhūbǎo pǐnpái",
        targetTranslation = "Di lantai satu mal ada banyak merek perhiasan ternama.",
        dialogueSpeakerText = "妈妈戴上这条珍珠项链显得很优雅",
        dialogueSpeakerPinyin = "Māma dài shàng zhè tiáo zhēnzhū xiàngliàn xiǎnde hěn yōuyǎ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("知名:zhīmíng", "商场:Shāngchǎng", "一楼:yīlóu", "许多:xǔduō", "珠宝:zhūbǎo", "有:yǒu", "品牌:pǐnpái"),
        correctAnswer = "商场,一楼,有,许多,知名,珠宝,品牌",
        audioToSpeak = "商场一楼有许多知名珠宝品牌"
    ),
    Exercise(
        id = "u214_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈戴上这条珍珠项链显得很优雅",
        targetPinyin = "Māma dài shàng zhè tiáo zhēnzhū xiàngliàn xiǎnde hěn yōuyǎ",
        targetTranslation = "Ibu memakai kalung mutiara ini tampak sangat anggun.",
        sentenceWithBlank = "____ 戴 上 这 条 珍珠 项链 显得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "优雅:yōuyǎ", "戴:dài", "条:tiáo"),
        correctAnswer = "妈妈,优雅",
        audioToSpeak = "妈妈戴上这条珍珠项链显得很优雅"
    ),
    Exercise(
        id = "u214_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "商场一楼有许多知名珠宝品牌",
        targetPinyin = "Shāngchǎng yīlóu yǒu xǔduō zhīmíng zhūbǎo pǐnpái",
        targetTranslation = "Di lantai satu mal ada banyak merek perhiasan ternama.",
        sentenceWithBlank = "____ 一楼 有 许多 知名 珠宝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("商场:Shāngchǎng", "品牌:pǐnpái", "知名:zhīmíng", "一楼:yīlóu"),
        correctAnswer = "商场,品牌",
        audioToSpeak = "商场一楼有许多知名珠宝品牌"
    ),
    Exercise(
        id = "u214_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珍珠",
        targetPinyin = "zhēnzhū",
        targetTranslation = "mutiara",
        correctAnswer = "mutiara",
        audioToSpeak = "珍珠",
        pictureOptions = listOf(
            PictureOption("u214_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u214_s2_p1_opt1_1", "mutiara", "", R.drawable.art_hobby_painting, true),
            PictureOption("u214_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u214_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u214_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珠宝",
        targetPinyin = "zhūbǎo",
        targetTranslation = "perhiasan / permata",
        correctAnswer = "perhiasan / permata",
        audioToSpeak = "珠宝",
        pictureOptions = listOf(
            PictureOption("u214_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u214_s2_p1_opt2_1", "perhiasan / permata", "", R.drawable.art_hobby_painting, true),
            PictureOption("u214_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u214_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u214_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羽绒服",
        targetPinyin = "yǔróngfú",
        targetTranslation = "jaket bulu angsa (musim din.",
        correctAnswer = "jaket bulu angsa (musim din.",
        audioToSpeak = "羽绒服",
        pictureOptions = listOf(
            PictureOption("u214_s2_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u214_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u214_s2_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u214_s2_p1_q3_pc1_opt2", "jaket bulu angsa (musim din.", "", R.drawable.art_weather_cold, true)
        )
    ),
    Exercise(
        id = "u214_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s2_p1_m3_1", "珍珠", "zhēnzhū", "mutiara"),
            MatchPairItem("u214_s2_p1_m3_2", "珠宝", "zhūbǎo", "perhiasan / permata"),
            MatchPairItem("u214_s2_p1_m3_3", "羽绒服", "yǔróngfú", "jaket bulu angsa (musim din.")
        )
    ),

    Exercise(
        id = "u214_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mutiara",
        sentenceWithBlank = "珍珠 (________)",
        targetHanzi = "珍珠",
        targetPinyin = "zhēnzhū",
        correctAnswer = "zhenzhu",
        keyboardKeys = listOf("z", "h", "e", "n", "u", "a", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "珍珠"
    ),

    Exercise(
        id = "u214_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perhiasan / permata",
        sentenceWithBlank = "珠宝 (________)",
        targetHanzi = "珠宝",
        targetPinyin = "zhūbǎo",
        correctAnswer = "zhubao",
        keyboardKeys = listOf("z", "h", "u", "b", "a", "o", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "珠宝"
    ),

    Exercise(
        id = "u214_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 戴 上 这 条 珍珠 项链 显得 很 优雅",
        targetPinyin = "Māma dài shàng zhè tiáo zhēnzhū xiàngliàn xiǎnde hěn yōuyǎ",
        targetTranslation = "Ibu memakai kalung mutiara ini tampak sangat anggun.",
        correctAnswer = "Ibu memakai kalung mutiara ini tampak sangat anggun.",
        audioToSpeak = "妈妈戴上这条珍珠项链显得很优雅",
        options = listOf(
            "Ibu memakai kalung mutiara ini tampak sangat anggun.",
            "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan.",
            "Segelas boba milk tea ini tingkat manisnya pas sekali.",
            "Di wajahnya selalu tersungging senyuman hangat."
        )
    ),

    Exercise(
        id = "u214_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "商场 一楼 有 许多 知名 珠宝 品牌",
        targetPinyin = "Shāngchǎng yīlóu yǒu xǔduō zhīmíng zhūbǎo pǐnpái",
        targetTranslation = "Di lantai satu mal ada banyak merek perhiasan ternama.",
        correctAnswer = "Di lantai satu mal ada banyak merek perhiasan ternama.",
        illustrationRes = 0,
        audioToSpeak = "商场一楼有许多知名珠宝品牌",
        options = listOf(
            "Di lantai satu mal ada banyak merek perhiasan ternama.",
            "Contoh ini sangat tepat dan mudah dipahami.",
            "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.",
            "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia."
        )
    ),

    Exercise(
        id = "u214_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu memakai kalung mutiara ini tampak sangat anggun.",
        targetHanzi = "妈妈 戴 上 这 条 珍珠 项链 显得 很 优雅",
        targetPinyin = "Māma dài shàng zhè tiáo zhēnzhū xiàngliàn xiǎnde hěn yōuyǎ",
        wordChips = listOf("戴:dài", "妈妈:Māma", "条:tiáo", "珍珠:zhēnzhū", "优雅:yōuyǎ", "这:zhè", "很:hěn", "项链:xiàngliàn", "上:shàng", "显得:xiǎnde"),
        correctAnswer = "妈妈,戴,上,这,条,珍珠,项链,显得,很,优雅",
        illustrationRes = 0,
        audioToSpeak = "妈妈戴上这条珍珠项链显得很优雅"
    ),

    Exercise(
        id = "u214_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di lantai satu mal ada banyak merek perhiasan ternama.",
        targetHanzi = "商场 一楼 有 许多 知名 珠宝 品牌",
        targetPinyin = "Shāngchǎng yīlóu yǒu xǔduō zhīmíng zhūbǎo pǐnpái",
        wordChips = listOf("知名:zhīmíng", "商场:Shāngchǎng", "一楼:yīlóu", "许多:xǔduō", "珠宝:zhūbǎo", "有:yǒu", "品牌:pǐnpái"),
        correctAnswer = "商场,一楼,有,许多,知名,珠宝,品牌",
        audioToSpeak = "商场一楼有许多知名珠宝品牌"
    )
)

val bab214Stage2Part2Exercises = listOf(
    Exercise(
        id = "u214_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珠宝",
        targetPinyin = "zhūbǎo",
        targetTranslation = "perhiasan / permata",
        correctAnswer = "perhiasan / permata",
        audioToSpeak = "珠宝",
        pictureOptions = listOf(
            PictureOption("u214_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u214_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u214_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u214_s2_p2_opt1_1", "perhiasan / permata", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u214_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羽绒服",
        targetPinyin = "yǔróngfú",
        targetTranslation = "jaket bulu angsa (musim din.",
        correctAnswer = "jaket bulu angsa (musim din.",
        audioToSpeak = "羽绒服",
        pictureOptions = listOf(
            PictureOption("u214_s2_p2_opt2_1", "jaket bulu angsa (musim din.", "", R.drawable.art_weather_cold, true),
            PictureOption("u214_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u214_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u214_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u214_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珍珠",
        targetPinyin = "zhēnzhū",
        targetTranslation = "mutiara",
        correctAnswer = "mutiara",
        audioToSpeak = "珍珠",
        pictureOptions = listOf(
            PictureOption("u214_s2_p2_q3_pc1_opt1", "mutiara", "", R.drawable.art_hobby_painting, true),
            PictureOption("u214_s2_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u214_s2_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u214_s2_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u214_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s2_p2_m3_1", "珍珠", "zhēnzhū", "mutiara"),
            MatchPairItem("u214_s2_p2_m3_2", "珠宝", "zhūbǎo", "perhiasan / permata"),
            MatchPairItem("u214_s2_p2_m3_3", "羽绒服", "yǔróngfú", "jaket bulu angsa (musim din.")
        )
    ),

    Exercise(
        id = "u214_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perhiasan / permata",
        sentenceWithBlank = "珠宝 (________)",
        targetHanzi = "珠宝",
        targetPinyin = "zhūbǎo",
        correctAnswer = "zhubao",
        keyboardKeys = listOf("z", "h", "u", "b", "a", "o", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "珠宝"
    ),

    Exercise(
        id = "u214_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jaket bulu angsa (musim din.",
        sentenceWithBlank = "羽绒服 (________)",
        targetHanzi = "羽绒服",
        targetPinyin = "yǔróngfú",
        correctAnswer = "yurongfu",
        keyboardKeys = listOf("y", "u", "r", "o", "n", "g", "f", "a", "e", "i", "h", "s"),
        audioToSpeak = "羽绒服"
    ),

    Exercise(
        id = "u214_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雪 了 穿 上 厚 羽绒服 才 不会 冷",
        targetPinyin = "Xiàxuě le chuān shàng hòu yǔróngfú cái búhuì lěng",
        targetTranslation = "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan.",
        correctAnswer = "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan.",
        audioToSpeak = "下雪了穿上厚羽绒服才不会冷",
        options = listOf(
            "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan.",
            "Segelas boba milk tea ini tingkat manisnya pas sekali.",
            "Di wajahnya selalu tersungging senyuman hangat.",
            "Contoh ini sangat tepat dan mudah dipahami."
        )
    ),

    Exercise(
        id = "u214_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 杯 珍珠 奶茶 甜度 刚刚 好",
        targetPinyin = "Zhè bēi zhēnzhū nǎichá tiándù gānggāng hǎo",
        targetTranslation = "Segelas boba milk tea ini tingkat manisnya pas sekali.",
        correctAnswer = "Segelas boba milk tea ini tingkat manisnya pas sekali.",
        illustrationRes = 0,
        audioToSpeak = "这杯珍珠奶茶甜度刚刚好",
        options = listOf(
            "Segelas boba milk tea ini tingkat manisnya pas sekali.",
            "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.",
            "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia.",
            "Keahlian caturnya luar biasa, saya sungguh salut padanya."
        )
    ),

    Exercise(
        id = "u214_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan.",
        targetHanzi = "下雪 了 穿 上 厚 羽绒服 才 不会 冷",
        targetPinyin = "Xiàxuě le chuān shàng hòu yǔróngfú cái búhuì lěng",
        wordChips = listOf("才:cái", "下雪:Xiàxuě", "了:le", "穿:chuān", "羽绒服:yǔróngfú", "上:shàng", "厚:hòu", "冷:lěng", "不会:búhuì"),
        correctAnswer = "下雪,了,穿,上,厚,羽绒服,才,不会,冷",
        illustrationRes = 0,
        audioToSpeak = "下雪了穿上厚羽绒服才不会冷"
    ),

    Exercise(
        id = "u214_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Segelas boba milk tea ini tingkat manisnya pas sekali.",
        targetHanzi = "这 杯 珍珠 奶茶 甜度 刚刚 好",
        targetPinyin = "Zhè bēi zhēnzhū nǎichá tiándù gānggāng hǎo",
        wordChips = listOf("珍珠:zhēnzhū", "这:Zhè", "奶茶:nǎichá", "好:hǎo", "刚刚:gānggāng", "甜度:tiándù", "杯:bēi"),
        correctAnswer = "这,杯,珍珠,奶茶,甜度,刚刚,好",
        audioToSpeak = "这杯珍珠奶茶甜度刚刚好"
    )
)
