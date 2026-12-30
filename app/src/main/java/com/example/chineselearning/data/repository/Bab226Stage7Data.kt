package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab226Stage7Part1Exercises = listOf(
    Exercise(
        id = "u226_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "南方梅雨季节空气非常潮湿",
        targetPinyin = "Nánfāng méiyǔ jìjié kōngqì fēicháng cháoshī",
        targetTranslation = "Musim hujan di selatan udaranya sangat lembap.",
        dialogueSpeakerText = "元宵节全家人一起吃热乎乎的黑芝麻汤圆",
        dialogueSpeakerPinyin = "Yuánxiāojié quánjiā rén yìqǐ chī rèhūhū de hēizhīma tāngyuán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("潮湿:cháoshī", "空气:kōngqì", "梅雨:méiyǔ", "非常:fēicháng", "季节:jìjié", "南方:Nánfāng"),
        correctAnswer = "南方,梅雨,季节,空气,非常,潮湿",
        audioToSpeak = "南方梅雨季节空气非常潮湿"
    ),
    Exercise(
        id = "u226_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "元宵节全家人一起吃热乎乎的黑芝麻汤圆",
        targetPinyin = "Yuánxiāojié quánjiā rén yìqǐ chī rèhūhū de hēizhīma tāngyuán",
        targetTranslation = "Festival Lentera sekeluarga makan ronde wijen hitam hangat bersama.",
        dialogueSpeakerText = "南方梅雨季节空气非常潮湿",
        dialogueSpeakerPinyin = "Nánfāng méiyǔ jìjié kōngqì fēicháng cháoshī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "元宵节:Yuánxiāojié", "吃:chī", "热乎乎:rèhūhū", "汤圆:tāngyuán", "黑芝麻:hēizhīma", "人:rén", "一起:yìqǐ", "全家:quánjiā"),
        correctAnswer = "元宵节,全家,人,一起,吃,热乎乎,的,黑芝麻,汤圆",
        audioToSpeak = "元宵节全家人一起吃热乎乎的黑芝麻汤圆"
    ),
    Exercise(
        id = "u226_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "南方梅雨季节空气非常潮湿",
        targetPinyin = "Nánfāng méiyǔ jìjié kōngqì fēicháng cháoshī",
        targetTranslation = "Musim hujan di selatan udaranya sangat lembap.",
        sentenceWithBlank = "____ 梅雨 季节 空气 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("南方:Nánfāng", "潮湿:cháoshī", "空气:kōngqì", "梅雨:méiyǔ"),
        correctAnswer = "南方,潮湿",
        audioToSpeak = "南方梅雨季节空气非常潮湿"
    ),
    Exercise(
        id = "u226_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "元宵节全家人一起吃热乎乎的黑芝麻汤圆",
        targetPinyin = "Yuánxiāojié quánjiā rén yìqǐ chī rèhūhū de hēizhīma tāngyuán",
        targetTranslation = "Festival Lentera sekeluarga makan ronde wijen hitam hangat bersama.",
        sentenceWithBlank = "____ 全家 人 一起 吃 热乎乎 的 黑芝麻 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("元宵节:Yuánxiāojié", "汤圆:tāngyuán", "的:de", "吃:chī"),
        correctAnswer = "元宵节,汤圆",
        audioToSpeak = "元宵节全家人一起吃热乎乎的黑芝麻汤圆"
    ),
    Exercise(
        id = "u226_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "潮湿",
        targetPinyin = "cháoshī",
        targetTranslation = "lembap",
        correctAnswer = "lembap",
        audioToSpeak = "潮湿",
        pictureOptions = listOf(
            PictureOption("u226_s7_p1_opt1_1", "lembap", "", R.drawable.art_weather_rain, true),
            PictureOption("u226_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u226_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u226_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u226_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汤圆",
        targetPinyin = "tāngyuán",
        targetTranslation = "ronde",
        correctAnswer = "ronde",
        audioToSpeak = "汤圆",
        pictureOptions = listOf(
            PictureOption("u226_s7_p1_opt2_1", "ronde", "", R.drawable.art_food_rice, true),
            PictureOption("u226_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u226_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u226_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u226_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s7_p1_m3_1", "潮湿", "cháoshī", "lembap"),
            MatchPairItem("u226_s7_p1_m3_2", "汤圆", "tāngyuán", "ronde")
        )
    ),

    Exercise(
        id = "u226_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembap",
        sentenceWithBlank = "潮湿 (________)",
        targetHanzi = "潮湿",
        targetPinyin = "cháoshī",
        correctAnswer = "chaoshi",
        keyboardKeys = listOf("c", "h", "a", "o", "s", "i", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "潮湿"
    ),

    Exercise(
        id = "u226_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ronde",
        sentenceWithBlank = "汤圆 (________)",
        targetHanzi = "汤圆",
        targetPinyin = "tāngyuán",
        correctAnswer = "tangyuan",
        keyboardKeys = listOf("t", "a", "n", "g", "y", "u", "e", "i", "o", "h", "s", "l"),
        audioToSpeak = "汤圆"
    ),

    Exercise(
        id = "u226_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "南方 梅雨 季节 空气 非常 潮湿",
        targetPinyin = "Nánfāng méiyǔ jìjié kōngqì fēicháng cháoshī",
        targetTranslation = "Musim hujan di selatan udaranya sangat lembap.",
        correctAnswer = "Musim hujan di selatan udaranya sangat lembap.",
        audioToSpeak = "南方梅雨季节空气非常潮湿",
        options = listOf(
            "Musim hujan di selatan udaranya sangat lembap.",
            "Dia tidak pernah menyerah pada mimpinya menjadi penulis.",
            "Produk termahal belum tentu paling cocok untukmu.",
            "Karena di luar hujan deras ya sudahlah, pergi lain hari saja."
        )
    ),

    Exercise(
        id = "u226_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "元宵节 全家 人 一起 吃 热乎乎 的 黑芝麻 汤圆",
        targetPinyin = "Yuánxiāojié quánjiā rén yìqǐ chī rèhūhū de hēizhīma tāngyuán",
        targetTranslation = "Festival Lentera sekeluarga makan ronde wijen hitam hangat bersama.",
        correctAnswer = "Festival Lentera sekeluarga makan ronde wijen hitam hangat bersama.",
        illustrationRes = 0,
        audioToSpeak = "元宵节全家人一起吃热乎乎的黑芝麻汤圆",
        options = listOf(
            "Festival Lentera sekeluarga makan ronde wijen hitam hangat bersama.",
            "Menunggu dua jam hujan akhirnya berhenti.",
            "Musim hujan di selatan udaranya sangat lembap.",
            "Nyalakan dehumidifier agar kamar tidak terlalu lembap."
        )
    ),

    Exercise(
        id = "u226_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim hujan di selatan udaranya sangat lembap.",
        targetHanzi = "南方 梅雨 季节 空气 非常 潮湿",
        targetPinyin = "Nánfāng méiyǔ jìjié kōngqì fēicháng cháoshī",
        wordChips = listOf("潮湿:cháoshī", "空气:kōngqì", "梅雨:méiyǔ", "非常:fēicháng", "季节:jìjié", "南方:Nánfāng"),
        correctAnswer = "南方,梅雨,季节,空气,非常,潮湿",
        illustrationRes = 0,
        audioToSpeak = "南方梅雨季节空气非常潮湿"
    ),

    Exercise(
        id = "u226_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Festival Lentera sekeluarga makan ronde wijen hitam hangat bersama.",
        targetHanzi = "元宵节 全家 人 一起 吃 热乎乎 的 黑芝麻 汤圆",
        targetPinyin = "Yuánxiāojié quánjiā rén yìqǐ chī rèhūhū de hēizhīma tāngyuán",
        wordChips = listOf("的:de", "元宵节:Yuánxiāojié", "吃:chī", "热乎乎:rèhūhū", "汤圆:tāngyuán", "黑芝麻:hēizhīma", "人:rén", "一起:yìqǐ", "全家:quánjiā"),
        correctAnswer = "元宵节,全家,人,一起,吃,热乎乎,的,黑芝麻,汤圆",
        audioToSpeak = "元宵节全家人一起吃热乎乎的黑芝麻汤圆"
    )
)

val bab226Stage7Part2Exercises = listOf(
    Exercise(
        id = "u226_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汤圆",
        targetPinyin = "tāngyuán",
        targetTranslation = "ronde",
        correctAnswer = "ronde",
        audioToSpeak = "汤圆",
        pictureOptions = listOf(
            PictureOption("u226_s7_p2_opt1_1", "ronde", "", R.drawable.art_food_rice, true),
            PictureOption("u226_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u226_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u226_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u226_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "潮湿",
        targetPinyin = "cháoshī",
        targetTranslation = "lembap",
        correctAnswer = "lembap",
        audioToSpeak = "潮湿",
        pictureOptions = listOf(
            PictureOption("u226_s7_p2_q2_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u226_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u226_s7_p2_q2_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u226_s7_p2_q2_pc1_opt2", "lembap", "", R.drawable.art_weather_rain, true)
        )
    ),
    Exercise(
        id = "u226_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s7_p2_m2_1", "潮湿", "cháoshī", "lembap"),
            MatchPairItem("u226_s7_p2_m2_2", "汤圆", "tāngyuán", "ronde")
        )
    ),

    Exercise(
        id = "u226_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ronde",
        sentenceWithBlank = "汤圆 (________)",
        targetHanzi = "汤圆",
        targetPinyin = "tāngyuán",
        correctAnswer = "tangyuan",
        keyboardKeys = listOf("t", "a", "n", "g", "y", "u", "e", "i", "o", "h", "s", "l"),
        audioToSpeak = "汤圆"
    ),

    Exercise(
        id = "u226_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开 一下 除湿机 房间 就 不会 那么 潮湿 了",
        targetPinyin = "Kāi yíxià chúshījī fángjiān jiù búhuì nàme cháoshī le",
        targetTranslation = "Nyalakan dehumidifier agar kamar tidak terlalu lembap.",
        correctAnswer = "Nyalakan dehumidifier agar kamar tidak terlalu lembap.",
        audioToSpeak = "开一下除湿机房间就不会那么潮湿了",
        options = listOf(
            "Nyalakan dehumidifier agar kamar tidak terlalu lembap.",
            "Produk termahal belum tentu paling cocok untukmu.",
            "Karena di luar hujan deras ya sudahlah, pergi lain hari saja.",
            "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap."
        )
    ),

    Exercise(
        id = "u226_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "刚 煮好 的 汤圆 软糯 香甜 特别 好吃",
        targetPinyin = "Gāng zhǔhǎo de tāngyuán ruǎnnuò xiāngtián tèbié hǎochī",
        targetTranslation = "Ronde yang baru matang lembut, manis, dan sangat enak.",
        correctAnswer = "Ronde yang baru matang lembut, manis, dan sangat enak.",
        illustrationRes = 0,
        audioToSpeak = "刚煮好的汤圆软糯香甜特别好吃",
        options = listOf(
            "Ronde yang baru matang lembut, manis, dan sangat enak.",
            "Musim hujan di selatan udaranya sangat lembap.",
            "Festival Lentera sekeluarga makan ronde wijen hitam hangat bersama.",
            "Nyalakan dehumidifier agar kamar tidak terlalu lembap."
        )
    ),

    Exercise(
        id = "u226_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nyalakan dehumidifier agar kamar tidak terlalu lembap.",
        targetHanzi = "开 一下 除湿机 房间 就 不会 那么 潮湿 了",
        targetPinyin = "Kāi yíxià chúshījī fángjiān jiù búhuì nàme cháoshī le",
        wordChips = listOf("除湿机:chúshījī", "一下:yíxià", "房间:fángjiān", "那么:nàme", "了:le", "不会:búhuì", "就:jiù", "潮湿:cháoshī", "开:Kāi"),
        correctAnswer = "开,一下,除湿机,房间,就,不会,那么,潮湿,了",
        illustrationRes = 0,
        audioToSpeak = "开一下除湿机房间就不会那么潮湿了"
    ),

    Exercise(
        id = "u226_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ronde yang baru matang lembut, manis, dan sangat enak.",
        targetHanzi = "刚 煮好 的 汤圆 软糯 香甜 特别 好吃",
        targetPinyin = "Gāng zhǔhǎo de tāngyuán ruǎnnuò xiāngtián tèbié hǎochī",
        wordChips = listOf("软糯:ruǎnnuò", "汤圆:tāngyuán", "煮好:zhǔhǎo", "好吃:hǎochī", "刚:Gāng", "香甜:xiāngtián", "的:de", "特别:tèbié"),
        correctAnswer = "刚,煮好,的,汤圆,软糯,香甜,特别,好吃",
        audioToSpeak = "刚煮好的汤圆软糯香甜特别好吃"
    )
)
