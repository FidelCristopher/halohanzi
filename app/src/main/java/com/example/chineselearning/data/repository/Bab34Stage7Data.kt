package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 34 - Stage 7: Es & Es Krim
 * Kosakata: 冰 (bīng), 冰激凌 (bīngjīlíng)
 */

val bab34Stage7Part1Exercises = listOf(
    Exercise(
        id = "u34_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这杯饮料加点冰",
        targetPinyin = "Zhèbēi yǐnliào jiā diǎn bīng",
        targetTranslation = "Minuman ini tambah sedikit es ya.",
        dialogueSpeakerText = "孩子们爱吃冰激凌",
        dialogueSpeakerPinyin = "Háizi men ài chī bīngjīlíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("加:jiā", "饮料:yǐnliào", "冰:bīng", "点:diǎn", "这杯:Zhèbēi"),
        correctAnswer = "这杯,饮料,加,点,冰",
        audioToSpeak = "这杯饮料加点冰。"
    ),
    Exercise(
        id = "u34_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子们爱吃冰激凌",
        targetPinyin = "Háizi men ài chī bīngjīlíng",
        targetTranslation = "Anak-anak suka makan es krim.",
        dialogueSpeakerText = "这杯饮料加点冰",
        dialogueSpeakerPinyin = "Zhèbēi yǐnliào jiā diǎn bīng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:chī", "孩子:Háizi", "们:men", "爱:ài", "冰激凌:bīngjīlíng"),
        correctAnswer = "孩子,们,爱,吃,冰激凌",
        audioToSpeak = "孩子们爱吃冰激凌。"
    ),
    Exercise(
        id = "u34_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这杯饮料加点冰",
        targetPinyin = "Zhèbēi yǐnliào jiā diǎn bīng",
        targetTranslation = "Minuman ini tambah sedikit es ya.",
        sentenceWithBlank = "____ 饮料 加 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这杯:Zhèbēi", "冰:bīng", "加:jiā", "饮料:yǐnliào"),
        correctAnswer = "这杯,冰",
        audioToSpeak = "这杯饮料加点冰。"
    ),
    Exercise(
        id = "u34_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子们爱吃冰激凌",
        targetPinyin = "Háizi men ài chī bīngjīlíng",
        targetTranslation = "Anak-anak suka makan es krim.",
        sentenceWithBlank = "____ 们 爱 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子:Háizi", "冰激凌:bīngjīlíng", "吃:chī", "们:men"),
        correctAnswer = "孩子,冰激凌",
        audioToSpeak = "孩子们爱吃冰激凌。"
    ),
    Exercise(
        id = "u34_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰",
        targetPinyin = "bīng",
        targetTranslation = "es / dingin",
        correctAnswer = "es / dingin",
        audioToSpeak = "冰",
        pictureOptions = listOf(
            PictureOption("u34_s7_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u34_s7_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u34_s7_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u34_s7_p1_p1_1", "es / dingin", "", R.drawable.art_weather_cold, true)
        )
    ),
    Exercise(
        id = "u34_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰激凌",
        targetPinyin = "bīngjīlíng",
        targetTranslation = "es krim",
        correctAnswer = "es krim",
        audioToSpeak = "冰激凌",
        pictureOptions = listOf(
            PictureOption("u34_s7_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u34_s7_p1_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u34_s7_p1_p2_1", "es krim", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s7_p1_p2_3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u34_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s7_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u34_s7_p1_q3_pc1_opt3", "kue tart / cake", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s7_p1_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u34_s7_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u34_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s7_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u34_s7_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u34_s7_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u34_s7_p1_q3_pc2_opt1", "kenyang", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u34_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s7_p1_q3_1", "冰", "bīng", "es / dingin"),
            MatchPairItem("u34_s7_p1_q3_2", "冰激凌", "bīngjīlíng", "es krim"),
            MatchPairItem("u34_s7_p1_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s7_p1_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es / dingin",
        sentenceWithBlank = "冰 (________)",
        targetHanzi = "冰",
        targetPinyin = "bīng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "冰"
    ),
    Exercise(
        id = "u34_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es krim",
        sentenceWithBlank = "冰激凌 (________)",
        targetHanzi = "冰激凌",
        targetPinyin = "bīngjīlíng",
        correctAnswer = "bingjiling",
        keyboardKeys = listOf("b", "i", "n", "g", "j", "l", "a", "e", "o", "u", "d", "h"),
        audioToSpeak = "冰激凌"
    ),
    Exercise(
        id = "u34_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这杯 饮料 加 点 冰",
        targetPinyin = "Zhèbēi yǐnliào jiā diǎn bīng",
        targetTranslation = "Minuman ini tambah sedikit es ya.",
        options = listOf(
            "Minuman ini tambah sedikit es ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minuman ini tambah sedikit es ya.",
        audioToSpeak = "这杯饮料加点冰。"
    ),
    Exercise(
        id = "u34_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 们 爱 吃 冰激凌",
        targetPinyin = "Háizi men ài chī bīngjīlíng",
        targetTranslation = "Anak-anak suka makan es krim.",
        options = listOf(
            "Anak-anak suka makan es krim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak-anak suka makan es krim.",
        audioToSpeak = "孩子们爱吃冰激凌。"
    ),
    Exercise(
        id = "u34_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这杯 饮料 加 点 冰",
        targetPinyin = "Zhèbēi yǐnliào jiā diǎn bīng",
        targetTranslation = "Minuman ini tambah sedikit es ya.",
        sentenceWithBlank = "Minuman ini tambah sedikit ________ ya.",
        options = listOf("haus", "kenyang", "kue tart", "es"),
        correctAnswer = "es",
        audioToSpeak = "这杯饮料加点冰。"
    ),
    Exercise(
        id = "u34_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minuman ini tambah sedikit es ya.",
        targetHanzi = "这杯 饮料 加 点 冰",
        targetPinyin = "Zhèbēi yǐnliào jiā diǎn bīng",
        wordChips = listOf("加:jiā", "饮料:yǐnliào", "冰:bīng", "点:diǎn", "这杯:Zhèbēi"),
        correctAnswer = "这杯,饮料,加,点,冰",
        illustrationRes = 0,
        audioToSpeak = "这杯饮料加点冰。"
    ),
    Exercise(
        id = "u34_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak-anak suka makan es krim.",
        targetHanzi = "孩子 们 爱 吃 冰激凌",
        targetPinyin = "Háizi men ài chī bīngjīlíng",
        wordChips = listOf("吃:chī", "孩子:Háizi", "们:men", "爱:ài", "冰激凌:bīngjīlíng"),
        correctAnswer = "孩子,们,爱,吃,冰激凌",
        audioToSpeak = "孩子们爱吃冰激凌。"
    )
)

val bab34Stage7Part2Exercises = listOf(
    Exercise(
        id = "u34_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰",
        targetPinyin = "bīng",
        targetTranslation = "es / dingin",
        correctAnswer = "es / dingin",
        audioToSpeak = "冰",
        pictureOptions = listOf(
            PictureOption("u34_s7_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u34_s7_p2_p1_1", "es / dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u34_s7_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u34_s7_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u34_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰激凌",
        targetPinyin = "bīngjīlíng",
        targetTranslation = "es krim",
        correctAnswer = "es krim",
        audioToSpeak = "冰激凌",
        pictureOptions = listOf(
            PictureOption("u34_s7_p2_p2_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u34_s7_p2_p2_1", "es krim", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s7_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u34_s7_p2_p2_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u34_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s7_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u34_s7_p2_q3_pc1_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u34_s7_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u34_s7_p2_q3_pc1_opt2", "kue tart / cake", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u34_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s7_p2_q3_pc2_opt3", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s7_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u34_s7_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u34_s7_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u34_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s7_p2_q3_1", "冰", "bīng", "es / dingin"),
            MatchPairItem("u34_s7_p2_q3_2", "冰激凌", "bīngjīlíng", "es krim"),
            MatchPairItem("u34_s7_p2_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s7_p2_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es / dingin",
        sentenceWithBlank = "冰 (________)",
        targetHanzi = "冰",
        targetPinyin = "bīng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "冰"
    ),
    Exercise(
        id = "u34_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es krim",
        sentenceWithBlank = "冰激凌 (________)",
        targetHanzi = "冰激凌",
        targetPinyin = "bīngjīlíng",
        correctAnswer = "bingjiling",
        keyboardKeys = listOf("b", "i", "n", "g", "j", "l", "a", "e", "o", "u", "d", "h"),
        audioToSpeak = "冰激凌"
    ),
    Exercise(
        id = "u34_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气这么 热来 一个 芒果 冰激凌 真爽",
        targetPinyin = "Tiānqìzhème rèlái yígè mángguǒ bīngjīlíng zhēnshuǎng",
        targetTranslation = "Cuaca sepanas ini makan es krim mangga sungguh menyegarkan.",
        options = listOf(
            "Cuaca sepanas ini makan es krim mangga sungguh menyegarkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca sepanas ini makan es krim mangga sungguh menyegarkan.",
        audioToSpeak = "天气这么热来一个芒果冰激凌真爽。"
    ),
    Exercise(
        id = "u34_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天湖面 结了 厚厚 的冰 走路要 小心",
        targetPinyin = "Dōngtiānhúmiàn jiéle hòuhòu debīng zǒulùyào xiǎoxīn",
        targetTranslation = "Musim dingin permukaan danau membeku es tebal, berjalan harus hati-hati.",
        options = listOf(
            "Musim dingin permukaan danau membeku es tebal, berjalan harus hati-hati.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin permukaan danau membeku es tebal, berjalan harus hati-hati.",
        audioToSpeak = "冬天湖面结了厚厚的冰走路要小心。"
    ),
    Exercise(
        id = "u34_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天气这么 热来 一个 芒果 冰激凌 真爽",
        targetPinyin = "Tiānqìzhème rèlái yígè mángguǒ bīngjīlíng zhēnshuǎng",
        targetTranslation = "Cuaca sepanas ini makan es krim mangga sungguh menyegarkan.",
        sentenceWithBlank = "Cuaca sepanas ini makan ________ krim mangga sungguh menyegarkan.",
        options = listOf("kue tart", "es", "haus", "kenyang"),
        correctAnswer = "es",
        audioToSpeak = "天气这么热来一个芒果冰激凌真爽。"
    ),
    Exercise(
        id = "u34_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca sepanas ini makan es krim mangga sungguh menyegarkan.",
        targetHanzi = "天气这么 热来 一个 芒果 冰激凌 真爽",
        targetPinyin = "Tiānqìzhème rèlái yígè mángguǒ bīngjīlíng zhēnshuǎng",
        wordChips = listOf("冰激凌:bīngjīlíng", "一个:yígè", "天气这么:Tiānqìzhème", "真爽:zhēnshuǎng", "芒果:mángguǒ", "热来:rèlái"),
        correctAnswer = "天气这么,热来,一个,芒果,冰激凌,真爽",
        illustrationRes = 0,
        audioToSpeak = "天气这么热来一个芒果冰激凌真爽。"
    ),
    Exercise(
        id = "u34_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim dingin permukaan danau membeku es tebal, berjalan harus hati-hati.",
        targetHanzi = "冬天湖面 结了 厚厚 的冰 走路要 小心",
        targetPinyin = "Dōngtiānhúmiàn jiéle hòuhòu debīng zǒulùyào xiǎoxīn",
        wordChips = listOf("的冰:debīng", "冬天湖面:Dōngtiānhúmiàn", "走路要:zǒulùyào", "小心:xiǎoxīn", "结了:jiéle", "厚厚:hòuhòu"),
        correctAnswer = "冬天湖面,结了,厚厚,的冰,走路要,小心",
        audioToSpeak = "冬天湖面结了厚厚的冰走路要小心。"
    )
)
