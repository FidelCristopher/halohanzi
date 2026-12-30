package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 29 - Stage 3: Tetapi & Atau
 * Kosakata: 但是 (dànshì), 但 (dàn), 还是 (háishi)
 */

val bab29Stage3Part1Exercises = listOf(
    Exercise(
        id = "u29_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你喝茶还是咖啡",
        targetPinyin = "Nǐ hē chá háishi kāfēi",
        targetTranslation = "Kamu minum teh atau kopi?",
        dialogueSpeakerText = "这双鞋贵但很舒服",
        dialogueSpeakerPinyin = "Zhèshuāng xiéguì dàn hěn shūfu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("茶:chá", "咖啡:kāfēi", "喝:hē", "还是:háishi", "你:Nǐ"),
        correctAnswer = "你,喝,茶,还是,咖啡",
        audioToSpeak = "你喝茶还是咖啡。"
    ),
    Exercise(
        id = "u29_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这双鞋贵但很舒服",
        targetPinyin = "Zhèshuāng xiéguì dàn hěn shūfu",
        targetTranslation = "Sepatu ini mahal tapi sangat nyaman.",
        dialogueSpeakerText = "你喝茶还是咖啡",
        dialogueSpeakerPinyin = "Nǐ hē chá háishi kāfēi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "舒服:shūfu", "但:dàn", "这双:Zhèshuāng", "鞋贵:xiéguì"),
        correctAnswer = "这双,鞋贵,但,很,舒服",
        audioToSpeak = "这双鞋贵但很舒服。"
    ),
    Exercise(
        id = "u29_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你喝茶还是咖啡",
        targetPinyin = "Nǐ hē chá háishi kāfēi",
        targetTranslation = "Kamu minum teh atau kopi?",
        sentenceWithBlank = "____ 喝 茶 还是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "咖啡:kāfēi", "茶:chá", "喝:hē"),
        correctAnswer = "你,咖啡",
        audioToSpeak = "你喝茶还是咖啡。"
    ),
    Exercise(
        id = "u29_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这双鞋贵但很舒服",
        targetPinyin = "Zhèshuāng xiéguì dàn hěn shūfu",
        targetTranslation = "Sepatu ini mahal tapi sangat nyaman.",
        sentenceWithBlank = "____ 鞋贵 但 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这双:Zhèshuāng", "舒服:shūfu", "很:hěn", "但:dàn"),
        correctAnswer = "这双,舒服",
        audioToSpeak = "这双鞋贵但很舒服。"
    ),
    Exercise(
        id = "u29_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "但是",
        targetPinyin = "dànshì",
        targetTranslation = "tetapi",
        correctAnswer = "tetapi",
        audioToSpeak = "但是",
        pictureOptions = listOf(
            PictureOption("u29_s3_p1_p1_1", "tetapi", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u29_s3_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u29_s3_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u29_s3_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u29_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "但",
        targetPinyin = "dàn",
        targetTranslation = "tapi",
        correctAnswer = "tapi",
        audioToSpeak = "但",
        pictureOptions = listOf(
            PictureOption("u29_s3_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u29_s3_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u29_s3_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u29_s3_p1_p2_1", "tapi", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u29_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s3_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u29_s3_p1_q3_pc1_opt1", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s3_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u29_s3_p1_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u29_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s3_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u29_s3_p1_q3_pc2_opt2", "maka / jadi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u29_s3_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u29_s3_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u29_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s3_p1_q3_1", "但是", "dànshì", "tetapi"),
            MatchPairItem("u29_s3_p1_q3_2", "但", "dàn", "tapi"),
            MatchPairItem("u29_s3_p1_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s3_p1_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetapi",
        sentenceWithBlank = "但是 (________)",
        targetHanzi = "但是",
        targetPinyin = "dànshì",
        correctAnswer = "danshi",
        keyboardKeys = listOf("d", "a", "n", "s", "h", "i", "e", "o", "u", "b", "g", "j"),
        audioToSpeak = "但是"
    ),
    Exercise(
        id = "u29_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tapi",
        sentenceWithBlank = "但 (________)",
        targetHanzi = "但",
        targetPinyin = "dàn",
        correctAnswer = "dan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "但"
    ),
    Exercise(
        id = "u29_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 喝 茶 还是 咖啡",
        targetPinyin = "Nǐ hē chá háishi kāfēi",
        targetTranslation = "Kamu minum teh atau kopi?",
        options = listOf(
            "Kamu minum teh atau kopi?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu minum teh atau kopi?",
        audioToSpeak = "你喝茶还是咖啡。"
    ),
    Exercise(
        id = "u29_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这双 鞋贵 但 很 舒服",
        targetPinyin = "Zhèshuāng xiéguì dàn hěn shūfu",
        targetTranslation = "Sepatu ini mahal tapi sangat nyaman.",
        options = listOf(
            "Sepatu ini mahal tapi sangat nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepatu ini mahal tapi sangat nyaman.",
        audioToSpeak = "这双鞋贵但很舒服。"
    ),
    Exercise(
        id = "u29_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 喝 茶 还是 咖啡",
        targetPinyin = "Nǐ hē chá háishi kāfēi",
        targetTranslation = "Kamu minum teh atau kopi?",
        sentenceWithBlank = "Arti dari 「但是」 adalah ________.",
        options = listOf("karena", "mengapa", "tetapi", "maka"),
        correctAnswer = "tetapi",
        audioToSpeak = "你喝茶还是咖啡。"
    ),
    Exercise(
        id = "u29_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu minum teh atau kopi?",
        targetHanzi = "你 喝 茶 还是 咖啡",
        targetPinyin = "Nǐ hē chá háishi kāfēi",
        wordChips = listOf("茶:chá", "咖啡:kāfēi", "喝:hē", "还是:háishi", "你:Nǐ"),
        correctAnswer = "你,喝,茶,还是,咖啡",
        illustrationRes = 0,
        audioToSpeak = "你喝茶还是咖啡。"
    ),
    Exercise(
        id = "u29_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepatu ini mahal tapi sangat nyaman.",
        targetHanzi = "这双 鞋贵 但 很 舒服",
        targetPinyin = "Zhèshuāng xiéguì dàn hěn shūfu",
        wordChips = listOf("很:hěn", "舒服:shūfu", "但:dàn", "这双:Zhèshuāng", "鞋贵:xiéguì"),
        correctAnswer = "这双,鞋贵,但,很,舒服",
        audioToSpeak = "这双鞋贵但很舒服。"
    )
)

val bab29Stage3Part2Exercises = listOf(
    Exercise(
        id = "u29_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "但",
        targetPinyin = "dàn",
        targetTranslation = "tapi",
        correctAnswer = "tapi",
        audioToSpeak = "但",
        pictureOptions = listOf(
            PictureOption("u29_s3_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u29_s3_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u29_s3_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u29_s3_p2_p1_1", "tapi", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u29_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "还是",
        targetPinyin = "háishi",
        targetTranslation = "atau (tanya) / tetap",
        correctAnswer = "atau (tanya) / tetap",
        audioToSpeak = "还是",
        pictureOptions = listOf(
            PictureOption("u29_s3_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u29_s3_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u29_s3_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u29_s3_p2_p2_1", "atau (tanya) / tetap", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u29_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s3_p2_q3_pc1_opt3", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s3_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u29_s3_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u29_s3_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u29_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s3_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u29_s3_p2_q3_pc2_opt2", "maka / jadi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u29_s3_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u29_s3_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u29_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s3_p2_q3_1", "但", "dàn", "tapi"),
            MatchPairItem("u29_s3_p2_q3_2", "还是", "háishi", "atau (tanya) / tetap"),
            MatchPairItem("u29_s3_p2_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s3_p2_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tapi",
        sentenceWithBlank = "但 (________)",
        targetHanzi = "但",
        targetPinyin = "dàn",
        correctAnswer = "dan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "但"
    ),
    Exercise(
        id = "u29_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau (tanya) / tetap",
        sentenceWithBlank = "还是 (________)",
        targetHanzi = "还是",
        targetPinyin = "háishi",
        correctAnswer = "haishi",
        keyboardKeys = listOf("h", "a", "i", "s", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "还是"
    ),
    Exercise(
        id = "u29_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我想去 旅游 但是 最近 工作 太忙了",
        targetPinyin = "Wǒxiǎngqù lǚyóu dànshì zuìjìn gōngzuò tàimángle",
        targetTranslation = "Saya ingin berwisata, tetapi belakangan pekerjaan terlalu sibuk.",
        options = listOf(
            "Saya ingin berwisata, tetapi belakangan pekerjaan terlalu sibuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya ingin berwisata, tetapi belakangan pekerjaan terlalu sibuk.",
        audioToSpeak = "我想去旅游但是最近工作太忙了。"
    ),
    Exercise(
        id = "u29_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我们坐 地铁去 还是 打车 去",
        targetPinyin = "Míngtiān wǒmenzuò dìtiěqù háishi dǎchē qù",
        targetTranslation = "Besok kita pergi naik MRT atau naik taksi?",
        options = listOf(
            "Besok kita pergi naik MRT atau naik taksi?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok kita pergi naik MRT atau naik taksi?",
        audioToSpeak = "明天我们坐地铁去还是打车去。"
    ),
    Exercise(
        id = "u29_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我想去 旅游 但是 最近 工作 太忙了",
        targetPinyin = "Wǒxiǎngqù lǚyóu dànshì zuìjìn gōngzuò tàimángle",
        targetTranslation = "Saya ingin berwisata, tetapi belakangan pekerjaan terlalu sibuk.",
        sentenceWithBlank = "Saya ingin berwisata, te________ belakangan pekerjaan terlalu sibuk.",
        options = listOf("tapi", "maka", "mengapa", "karena"),
        correctAnswer = "tapi",
        audioToSpeak = "我想去旅游但是最近工作太忙了。"
    ),
    Exercise(
        id = "u29_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin berwisata, tetapi belakangan pekerjaan terlalu sibuk.",
        targetHanzi = "我想去 旅游 但是 最近 工作 太忙了",
        targetPinyin = "Wǒxiǎngqù lǚyóu dànshì zuìjìn gōngzuò tàimángle",
        wordChips = listOf("旅游:lǚyóu", "太忙了:tàimángle", "最近:zuìjìn", "工作:gōngzuò", "我想去:Wǒxiǎngqù", "但是:dànshì"),
        correctAnswer = "我想去,旅游,但是,最近,工作,太忙了",
        illustrationRes = 0,
        audioToSpeak = "我想去旅游但是最近工作太忙了。"
    ),
    Exercise(
        id = "u29_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok kita pergi naik MRT atau naik taksi?",
        targetHanzi = "明天 我们坐 地铁去 还是 打车 去",
        targetPinyin = "Míngtiān wǒmenzuò dìtiěqù háishi dǎchē qù",
        wordChips = listOf("我们坐:wǒmenzuò", "还是:háishi", "打车:dǎchē", "去:qù", "明天:Míngtiān", "地铁去:dìtiěqù"),
        correctAnswer = "明天,我们坐,地铁去,还是,打车,去",
        audioToSpeak = "明天我们坐地铁去还是打车去。"
    )
)
