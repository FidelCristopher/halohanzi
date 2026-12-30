package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab203Stage6Part1Exercises = listOf(
    Exercise(
        id = "u203_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的外卖订单已经送达门口了",
        targetPinyin = "Nǐ de wàimài dìngdān yǐjīng sòngdá ménkǒu le",
        targetTranslation = "Pesanan makanan antar Anda sudah tiba di depan pintu.",
        dialogueSpeakerText = "请拿好麦克风开始你的发言",
        dialogueSpeakerPinyin = "Qǐng ná hǎo màikèfēng kāishǐ nǐ de fāyán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("送达:sòngdá", "了:le", "订单:dìngdān", "外卖:wàimài", "已经:yǐjīng", "的:de", "门口:ménkǒu", "你:Nǐ"),
        correctAnswer = "你,的,外卖,订单,已经,送达,门口,了",
        audioToSpeak = "你的外卖订单已经送达门口了"
    ),
    Exercise(
        id = "u203_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请拿好麦克风开始你的发言",
        targetPinyin = "Qǐng ná hǎo màikèfēng kāishǐ nǐ de fāyán",
        targetTranslation = "Silakan pegang mikrofon dan mulai paparan Anda.",
        dialogueSpeakerText = "你的外卖订单已经送达门口了",
        dialogueSpeakerPinyin = "Nǐ de wàimài dìngdān yǐjīng sòngdá ménkǒu le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("麦克风:màikèfēng", "的:de", "发言:fāyán", "好:hǎo", "开始:kāishǐ", "你:nǐ", "拿:ná", "请:Qǐng"),
        correctAnswer = "请,拿,好,麦克风,开始,你,的,发言",
        audioToSpeak = "请拿好麦克风开始你的发言"
    ),
    Exercise(
        id = "u203_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的外卖订单已经送达门口了",
        targetPinyin = "Nǐ de wàimài dìngdān yǐjīng sòngdá ménkǒu le",
        targetTranslation = "Pesanan makanan antar Anda sudah tiba di depan pintu.",
        sentenceWithBlank = "____ 的 外卖 订单 已经 送达 门口 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了:le", "送达:sòngdá", "订单:dìngdān"),
        correctAnswer = "你,了",
        audioToSpeak = "你的外卖订单已经送达门口了"
    ),
    Exercise(
        id = "u203_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请拿好麦克风开始你的发言",
        targetPinyin = "Qǐng ná hǎo màikèfēng kāishǐ nǐ de fāyán",
        targetTranslation = "Silakan pegang mikrofon dan mulai paparan Anda.",
        sentenceWithBlank = "____ 拿 好 麦克风 开始 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "发言:fāyán", "麦克风:màikèfēng", "的:de"),
        correctAnswer = "请,发言",
        audioToSpeak = "请拿好麦克风开始你的发言"
    ),
    Exercise(
        id = "u203_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "订单",
        targetPinyin = "dìngdān",
        targetTranslation = "pesanan (order)",
        correctAnswer = "pesanan (order)",
        audioToSpeak = "订单",
        pictureOptions = listOf(
            PictureOption("u203_s6_p1_opt1_1", "pesanan (order)", "", R.drawable.art_pay_cashier, true),
            PictureOption("u203_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u203_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u203_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u203_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "麦克风",
        targetPinyin = "màikèfēng",
        targetTranslation = "mikrofon",
        correctAnswer = "mikrofon",
        audioToSpeak = "麦克风",
        pictureOptions = listOf(
            PictureOption("u203_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u203_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u203_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u203_s6_p1_opt2_1", "mikrofon", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u203_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "垂直",
        targetPinyin = "chuízhí",
        targetTranslation = "tegak lurus / vertikal",
        correctAnswer = "tegak lurus / vertikal",
        audioToSpeak = "垂直",
        pictureOptions = listOf(
            PictureOption("u203_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u203_s6_p1_q3_pc1_opt2", "tegak lurus / vertikal", "", R.drawable.art_pos_up, true),
            PictureOption("u203_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u203_s6_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u203_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s6_p1_m3_1", "订单", "dìngdān", "pesanan (order)"),
            MatchPairItem("u203_s6_p1_m3_2", "麦克风", "màikèfēng", "mikrofon"),
            MatchPairItem("u203_s6_p1_m3_3", "垂直", "chuízhí", "tegak lurus / vertikal")
        )
    ),

    Exercise(
        id = "u203_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesanan (order)",
        sentenceWithBlank = "订单 (________)",
        targetHanzi = "订单",
        targetPinyin = "dìngdān",
        correctAnswer = "dingdan",
        keyboardKeys = listOf("d", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "订单"
    ),

    Exercise(
        id = "u203_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mikrofon",
        sentenceWithBlank = "麦克风 (________)",
        targetHanzi = "麦克风",
        targetPinyin = "màikèfēng",
        correctAnswer = "maikefeng",
        keyboardKeys = listOf("m", "a", "i", "k", "e", "f", "n", "g", "o", "u", "h", "s"),
        audioToSpeak = "麦克风"
    ),

    Exercise(
        id = "u203_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 外卖 订单 已经 送达 门口 了",
        targetPinyin = "Nǐ de wàimài dìngdān yǐjīng sòngdá ménkǒu le",
        targetTranslation = "Pesanan makanan antar Anda sudah tiba di depan pintu.",
        correctAnswer = "Pesanan makanan antar Anda sudah tiba di depan pintu.",
        audioToSpeak = "你的外卖订单已经送达门口了",
        options = listOf(
            "Pesanan makanan antar Anda sudah tiba di depan pintu.",
            "Dia adalah ketua kelas unggul yang diakui semua orang.",
            "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit.",
            "Mohon guru mencontohkan sekali lagi pelafalan ini."
        )
    ),

    Exercise(
        id = "u203_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 拿 好 麦克风 开始 你 的 发言",
        targetPinyin = "Qǐng ná hǎo màikèfēng kāishǐ nǐ de fāyán",
        targetTranslation = "Silakan pegang mikrofon dan mulai paparan Anda.",
        correctAnswer = "Silakan pegang mikrofon dan mulai paparan Anda.",
        illustrationRes = 0,
        audioToSpeak = "请拿好麦克风开始你的发言",
        options = listOf(
            "Silakan pegang mikrofon dan mulai paparan Anda.",
            "Pesanan makanan antar Anda sudah tiba di depan pintu.",
            "Kedua garis lurus ini saling tegak lurus.",
            "Selama promo 11.11 pesanan toko naik tiga kali lipat."
        )
    ),

    Exercise(
        id = "u203_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesanan makanan antar Anda sudah tiba di depan pintu.",
        targetHanzi = "你 的 外卖 订单 已经 送达 门口 了",
        targetPinyin = "Nǐ de wàimài dìngdān yǐjīng sòngdá ménkǒu le",
        wordChips = listOf("送达:sòngdá", "了:le", "订单:dìngdān", "外卖:wàimài", "已经:yǐjīng", "的:de", "门口:ménkǒu", "你:Nǐ"),
        correctAnswer = "你,的,外卖,订单,已经,送达,门口,了",
        illustrationRes = 0,
        audioToSpeak = "你的外卖订单已经送达门口了"
    ),

    Exercise(
        id = "u203_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan pegang mikrofon dan mulai paparan Anda.",
        targetHanzi = "请 拿 好 麦克风 开始 你 的 发言",
        targetPinyin = "Qǐng ná hǎo màikèfēng kāishǐ nǐ de fāyán",
        wordChips = listOf("麦克风:màikèfēng", "的:de", "发言:fāyán", "好:hǎo", "开始:kāishǐ", "你:nǐ", "拿:ná", "请:Qǐng"),
        correctAnswer = "请,拿,好,麦克风,开始,你,的,发言",
        audioToSpeak = "请拿好麦克风开始你的发言"
    )
)

val bab203Stage6Part2Exercises = listOf(
    Exercise(
        id = "u203_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "麦克风",
        targetPinyin = "màikèfēng",
        targetTranslation = "mikrofon",
        correctAnswer = "mikrofon",
        audioToSpeak = "麦克风",
        pictureOptions = listOf(
            PictureOption("u203_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u203_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u203_s6_p2_opt1_1", "mikrofon", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u203_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u203_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "垂直",
        targetPinyin = "chuízhí",
        targetTranslation = "tegak lurus / vertikal",
        correctAnswer = "tegak lurus / vertikal",
        audioToSpeak = "垂直",
        pictureOptions = listOf(
            PictureOption("u203_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u203_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u203_s6_p2_opt2_1", "tegak lurus / vertikal", "", R.drawable.art_pos_up, true),
            PictureOption("u203_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u203_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "订单",
        targetPinyin = "dìngdān",
        targetTranslation = "pesanan (order)",
        correctAnswer = "pesanan (order)",
        audioToSpeak = "订单",
        pictureOptions = listOf(
            PictureOption("u203_s6_p2_q3_pc1_opt3", "pesanan (order)", "", R.drawable.art_pay_cashier, true),
            PictureOption("u203_s6_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u203_s6_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u203_s6_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u203_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s6_p2_m3_1", "订单", "dìngdān", "pesanan (order)"),
            MatchPairItem("u203_s6_p2_m3_2", "麦克风", "màikèfēng", "mikrofon"),
            MatchPairItem("u203_s6_p2_m3_3", "垂直", "chuízhí", "tegak lurus / vertikal")
        )
    ),

    Exercise(
        id = "u203_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mikrofon",
        sentenceWithBlank = "麦克风 (________)",
        targetHanzi = "麦克风",
        targetPinyin = "màikèfēng",
        correctAnswer = "maikefeng",
        keyboardKeys = listOf("m", "a", "i", "k", "e", "f", "n", "g", "o", "u", "h", "s"),
        audioToSpeak = "麦克风"
    ),

    Exercise(
        id = "u203_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tegak lurus / vertikal",
        sentenceWithBlank = "垂直 (________)",
        targetHanzi = "垂直",
        targetPinyin = "chuízhí",
        correctAnswer = "chuizhi",
        keyboardKeys = listOf("c", "h", "u", "i", "z", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "垂直"
    ),

    Exercise(
        id = "u203_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两 条 直线 互相 垂直",
        targetPinyin = "Zhè liǎng tiáo zhíxiàn hùxiāng chuízhí",
        targetTranslation = "Kedua garis lurus ini saling tegak lurus.",
        correctAnswer = "Kedua garis lurus ini saling tegak lurus.",
        audioToSpeak = "这两条直线互相垂直",
        options = listOf(
            "Kedua garis lurus ini saling tegak lurus.",
            "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit.",
            "Mohon guru mencontohkan sekali lagi pelafalan ini.",
            "Dia selalu serius dan bertanggung jawab, tidak pernah menunda."
        )
    ),

    Exercise(
        id = "u203_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "双十一 期间 商店 的 订单 翻 了 三 倍",
        targetPinyin = "Shuāngshíyī qījiān shāngdiàn de dìngdān fān le sān bèi",
        targetTranslation = "Selama promo 11.11 pesanan toko naik tiga kali lipat.",
        correctAnswer = "Selama promo 11.11 pesanan toko naik tiga kali lipat.",
        illustrationRes = 0,
        audioToSpeak = "双十一期间商店的订单翻了三倍",
        options = listOf(
            "Selama promo 11.11 pesanan toko naik tiga kali lipat.",
            "Silakan pegang mikrofon dan mulai paparan Anda.",
            "Kedua garis lurus ini saling tegak lurus.",
            "Sekarang banyak daerah memakai gas alam menggantikan batu bara."
        )
    ),

    Exercise(
        id = "u203_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua garis lurus ini saling tegak lurus.",
        targetHanzi = "这 两 条 直线 互相 垂直",
        targetPinyin = "Zhè liǎng tiáo zhíxiàn hùxiāng chuízhí",
        wordChips = listOf("这:Zhè", "条:tiáo", "两:liǎng", "垂直:chuízhí", "互相:hùxiāng", "直线:zhíxiàn"),
        correctAnswer = "这,两,条,直线,互相,垂直",
        illustrationRes = 0,
        audioToSpeak = "这两条直线互相垂直"
    ),

    Exercise(
        id = "u203_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama promo 11.11 pesanan toko naik tiga kali lipat.",
        targetHanzi = "双十一 期间 商店 的 订单 翻 了 三 倍",
        targetPinyin = "Shuāngshíyī qījiān shāngdiàn de dìngdān fān le sān bèi",
        wordChips = listOf("三:sān", "翻:fān", "双十一:Shuāngshíyī", "期间:qījiān", "的:de", "了:le", "倍:bèi", "商店:shāngdiàn", "订单:dìngdān"),
        correctAnswer = "双十一,期间,商店,的,订单,翻,了,三,倍",
        audioToSpeak = "双十一期间商店的订单翻了三倍"
    )
)
