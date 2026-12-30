package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 1: Makan, Minum & Air
 * Kosakata: 吃 (chī), 喝 (hē), 水 (shuǐ)
 */

val bab7Stage1Part1Exercises = listOf(
    Exercise(
        id = "u7_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你想吃什么",
        targetPinyin = "Nǐ xiǎng chī shénme",
        targetTranslation = "Kamu mau makan apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "想:xiǎng", "吃:chī", "什么:shénme"),
        correctAnswer = "你,想,吃,什么",
        audioToSpeak = "你想吃什么。"
    ),
    Exercise(
        id = "u7_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多喝点热水",
        targetPinyin = "Duō hē diǎn rè shuǐ",
        targetTranslation = "Banyak-banyak minum air hangat ya.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("多:Duō", "水:shuǐ", "喝:hē", "热:rè", "点:diǎn"),
        correctAnswer = "多,喝,点,热,水",
        audioToSpeak = "多喝点热水。"
    ),
    Exercise(
        id = "u7_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你想吃什么",
        targetPinyin = "Nǐ xiǎng chī shénme",
        targetTranslation = "Kamu mau makan apa?",
        sentenceWithBlank = "____ 想 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "什么:shénme", "想:xiǎng", "吃:chī"),
        correctAnswer = "你,什么",
        audioToSpeak = "你想吃什么。"
    ),
    Exercise(
        id = "u7_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多喝点热水",
        targetPinyin = "Duō hē diǎn rè shuǐ",
        targetTranslation = "Banyak-banyak minum air hangat ya.",
        sentenceWithBlank = "____ 喝 点 热 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "水:shuǐ", "喝:hē", "热:rè"),
        correctAnswer = "多,水",
        audioToSpeak = "多喝点热水。"
    ),
    Exercise(
        id = "u7_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s1_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u7_s1_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u7_s1_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u7_s1_p1_p1_1", "makan", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u7_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s1_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u7_s1_p1_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u7_s1_p1_p2_1", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s1_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u7_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水",
        targetPinyin = "shuǐ",
        targetTranslation = "air",
        correctAnswer = "air",
        audioToSpeak = "水",
        pictureOptions = listOf(
            PictureOption("u7_s1_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, true),
            PictureOption("u7_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u7_s1_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u7_s1_p1_q3_pc1_opt1", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u7_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "茶",
        targetPinyin = "chá",
        targetTranslation = "teh",
        correctAnswer = "teh",
        audioToSpeak = "茶",
        pictureOptions = listOf(
            PictureOption("u7_s1_p1_q3_pc2_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u7_s1_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, true),
            PictureOption("u7_s1_p1_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u7_s1_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u7_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s1_p1_q3_1", "吃", "chī", "makan"),
            MatchPairItem("u7_s1_p1_q3_2", "喝", "hē", "minum"),
            MatchPairItem("u7_s1_p1_q3_3", "水", "shuǐ", "air"),
            MatchPairItem("u7_s1_p1_q3_4", "茶", "chá", "teh")
        )
    ),
    Exercise(
        id = "u7_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makan",
        sentenceWithBlank = "吃 (________)",
        targetHanzi = "吃",
        targetPinyin = "chī",
        correctAnswer = "chi",
        keyboardKeys = listOf("c", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "吃"
    ),
    Exercise(
        id = "u7_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minum",
        sentenceWithBlank = "喝 (________)",
        targetHanzi = "喝",
        targetPinyin = "hē",
        correctAnswer = "he",
        keyboardKeys = listOf("h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "喝"
    ),
    Exercise(
        id = "u7_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 想 吃 什么",
        targetPinyin = "Nǐ xiǎng chī shénme",
        targetTranslation = "Kamu mau makan apa?",
        options = listOf(
            "Kamu mau makan apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu mau makan apa?",
        audioToSpeak = "你想吃什么。"
    ),
    Exercise(
        id = "u7_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 喝 点 热 水",
        targetPinyin = "Duō hē diǎn rè shuǐ",
        targetTranslation = "Banyak-banyak minum air hangat ya.",
        options = listOf(
            "Banyak-banyak minum air hangat ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak-banyak minum air hangat ya.",
        audioToSpeak = "多喝点热水。"
    ),
    Exercise(
        id = "u7_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 想 吃 什么",
        targetPinyin = "Nǐ xiǎng chī shénme",
        targetTranslation = "Kamu mau makan apa?",
        sentenceWithBlank = "Kamu mau ________ apa?",
        options = listOf("makan", "air", "teh", "minum"),
        correctAnswer = "makan",
        audioToSpeak = "你想吃什么。"
    ),
    Exercise(
        id = "u7_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu mau makan apa?",
        targetHanzi = "你 想 吃 什么",
        targetPinyin = "Nǐ xiǎng chī shénme",
        wordChips = listOf("你:Nǐ", "想:xiǎng", "吃:chī", "什么:shénme"),
        correctAnswer = "你,想,吃,什么",
        illustrationRes = 0,
        audioToSpeak = "你想吃什么。"
    ),
    Exercise(
        id = "u7_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Banyak-banyak minum air hangat ya.",
        targetHanzi = "多 喝 点 热 水",
        targetPinyin = "Duō hē diǎn rè shuǐ",
        wordChips = listOf("多:Duō", "水:shuǐ", "喝:hē", "热:rè", "点:diǎn"),
        correctAnswer = "多,喝,点,热,水",
        audioToSpeak = "多喝点热水。"
    )
)

val bab7Stage1Part2Exercises = listOf(
    Exercise(
        id = "u7_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s1_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u7_s1_p2_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u7_s1_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u7_s1_p2_p1_1", "minum", "", R.drawable.art_action_drink, true)
        )
    ),
    Exercise(
        id = "u7_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水",
        targetPinyin = "shuǐ",
        targetTranslation = "air",
        correctAnswer = "air",
        audioToSpeak = "水",
        pictureOptions = listOf(
            PictureOption("u7_s1_p2_p2_1", "air", "", R.drawable.art_food_water, true),
            PictureOption("u7_s1_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u7_s1_p2_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u7_s1_p2_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u7_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s1_p2_q3_pc1_opt4", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s1_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u7_s1_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u7_s1_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u7_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "茶",
        targetPinyin = "chá",
        targetTranslation = "teh",
        correctAnswer = "teh",
        audioToSpeak = "茶",
        pictureOptions = listOf(
            PictureOption("u7_s1_p2_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u7_s1_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, true),
            PictureOption("u7_s1_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u7_s1_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u7_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s1_p2_q3_1", "喝", "hē", "minum"),
            MatchPairItem("u7_s1_p2_q3_2", "水", "shuǐ", "air"),
            MatchPairItem("u7_s1_p2_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s1_p2_q3_4", "茶", "chá", "teh")
        )
    ),
    Exercise(
        id = "u7_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minum",
        sentenceWithBlank = "喝 (________)",
        targetHanzi = "喝",
        targetPinyin = "hē",
        correctAnswer = "he",
        keyboardKeys = listOf("h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "喝"
    ),
    Exercise(
        id = "u7_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air",
        sentenceWithBlank = "水 (________)",
        targetHanzi = "水",
        targetPinyin = "shuǐ",
        correctAnswer = "shui",
        keyboardKeys = listOf("s", "h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "水"
    ),
    Exercise(
        id = "u7_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我饿 了 咱们 去吃 午饭 吧",
        targetPinyin = "Wǒè le zánmen qùchī wǔfàn ba",
        targetTranslation = "Saya lapar, yuk kita pergi makan siang.",
        options = listOf(
            "Saya lapar, yuk kita pergi makan siang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya lapar, yuk kita pergi makan siang.",
        audioToSpeak = "我饿了咱们去吃午饭吧。"
    ),
    Exercise(
        id = "u7_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动 后喝 一杯 水 很 舒服",
        targetPinyin = "Yùndòng hòuhē yìbēi shuǐ hěn shūfu",
        targetTranslation = "Minum segelas air setelah olahraga terasa sangat segar.",
        options = listOf(
            "Minum segelas air setelah olahraga terasa sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum segelas air setelah olahraga terasa sangat segar.",
        audioToSpeak = "运动后喝一杯水很舒服。"
    ),
    Exercise(
        id = "u7_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我饿 了 咱们 去吃 午饭 吧",
        targetPinyin = "Wǒè le zánmen qùchī wǔfàn ba",
        targetTranslation = "Saya lapar, yuk kita pergi makan siang.",
        sentenceWithBlank = "Arti dari 「喝」 adalah ________.",
        options = listOf("teh", "air", "makan", "minum"),
        correctAnswer = "minum",
        audioToSpeak = "我饿了咱们去吃午饭吧。"
    ),
    Exercise(
        id = "u7_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya lapar, yuk kita pergi makan siang.",
        targetHanzi = "我饿 了 咱们 去吃 午饭 吧",
        targetPinyin = "Wǒè le zánmen qùchī wǔfàn ba",
        wordChips = listOf("午饭:wǔfàn", "吧:ba", "了:le", "我饿:Wǒè", "去吃:qùchī", "咱们:zánmen"),
        correctAnswer = "我饿,了,咱们,去吃,午饭,吧",
        illustrationRes = 0,
        audioToSpeak = "我饿了咱们去吃午饭吧。"
    ),
    Exercise(
        id = "u7_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Minum segelas air setelah olahraga terasa sangat segar.",
        targetHanzi = "运动 后喝 一杯 水 很 舒服",
        targetPinyin = "Yùndòng hòuhē yìbēi shuǐ hěn shūfu",
        wordChips = listOf("很:hěn", "水:shuǐ", "运动:Yùndòng", "舒服:shūfu", "后喝:hòuhē", "一杯:yìbēi"),
        correctAnswer = "运动,后喝,一杯,水,很,舒服",
        audioToSpeak = "运动后喝一杯水很舒服。"
    )
)
