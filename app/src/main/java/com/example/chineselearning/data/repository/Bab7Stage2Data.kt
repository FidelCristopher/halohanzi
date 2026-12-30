package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 2: Teh, Susu & Gelas
 * Kosakata: 茶 (chá), 牛奶 (niúnǎi), 杯子 (bēizi)
 */

val bab7Stage2Part1Exercises = listOf(
    Exercise(
        id = "u7_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请喝一杯茶",
        targetPinyin = "Qǐng hē yì bēi chá",
        targetTranslation = "Silakan minum secangkir teh.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:yì", "请:Qǐng", "茶:chá", "喝:hē", "杯:bēi"),
        correctAnswer = "请,喝,一,杯,茶",
        audioToSpeak = "请喝一杯茶。"
    ),
    Exercise(
        id = "u7_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个杯子很漂亮",
        targetPinyin = "Zhè gè bēizi hěn piàoliang",
        targetTranslation = "Gelas ini sangat cantik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("杯子:bēizi", "这:Zhè", "很:hěn", "漂亮:piàoliang", "个:gè"),
        correctAnswer = "这,个,杯子,很,漂亮",
        audioToSpeak = "这个杯子很漂亮。"
    ),
    Exercise(
        id = "u7_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请喝一杯茶",
        targetPinyin = "Qǐng hē yì bēi chá",
        targetTranslation = "Silakan minum secangkir teh.",
        sentenceWithBlank = "____ 喝 一 杯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "茶:chá", "一:yì", "喝:hē"),
        correctAnswer = "请,茶",
        audioToSpeak = "请喝一杯茶。"
    ),
    Exercise(
        id = "u7_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个杯子很漂亮",
        targetPinyin = "Zhè gè bēizi hěn piàoliang",
        targetTranslation = "Gelas ini sangat cantik.",
        sentenceWithBlank = "____ 个 杯子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "漂亮:piàoliang", "杯子:bēizi", "很:hěn"),
        correctAnswer = "这,漂亮",
        audioToSpeak = "这个杯子很漂亮。"
    ),
    Exercise(
        id = "u7_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "茶",
        targetPinyin = "chá",
        targetTranslation = "teh",
        correctAnswer = "teh",
        audioToSpeak = "茶",
        pictureOptions = listOf(
            PictureOption("u7_s2_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u7_s2_p1_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u7_s2_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u7_s2_p1_p1_1", "teh", "", R.drawable.art_food_tea, true)
        )
    ),
    Exercise(
        id = "u7_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛奶",
        targetPinyin = "niúnǎi",
        targetTranslation = "susu",
        correctAnswer = "susu",
        audioToSpeak = "牛奶",
        pictureOptions = listOf(
            PictureOption("u7_s2_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u7_s2_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u7_s2_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u7_s2_p1_p2_1", "susu", "", R.drawable.art_food_straw, true)
        )
    ),
    Exercise(
        id = "u7_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s2_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u7_s2_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u7_s2_p1_q3_pc1_opt4", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s2_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u7_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s2_p1_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u7_s2_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u7_s2_p1_q3_pc2_opt3", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s2_p1_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u7_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s2_p1_q3_1", "茶", "chá", "teh"),
            MatchPairItem("u7_s2_p1_q3_2", "牛奶", "niúnǎi", "susu"),
            MatchPairItem("u7_s2_p1_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s2_p1_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teh",
        sentenceWithBlank = "茶 (________)",
        targetHanzi = "茶",
        targetPinyin = "chá",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "茶"
    ),
    Exercise(
        id = "u7_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "susu",
        sentenceWithBlank = "牛奶 (________)",
        targetHanzi = "牛奶",
        targetPinyin = "niúnǎi",
        correctAnswer = "niunai",
        keyboardKeys = listOf("n", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "牛奶"
    ),
    Exercise(
        id = "u7_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 喝 一 杯 茶",
        targetPinyin = "Qǐng hē yì bēi chá",
        targetTranslation = "Silakan minum secangkir teh.",
        options = listOf(
            "Silakan minum secangkir teh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan minum secangkir teh.",
        audioToSpeak = "请喝一杯茶。"
    ),
    Exercise(
        id = "u7_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 杯子 很 漂亮",
        targetPinyin = "Zhè gè bēizi hěn piàoliang",
        targetTranslation = "Gelas ini sangat cantik.",
        options = listOf(
            "Gelas ini sangat cantik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gelas ini sangat cantik.",
        audioToSpeak = "这个杯子很漂亮。"
    ),
    Exercise(
        id = "u7_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 喝 一 杯 茶",
        targetPinyin = "Qǐng hē yì bēi chá",
        targetTranslation = "Silakan minum secangkir teh.",
        sentenceWithBlank = "Silakan minum secangkir ________.",
        options = listOf("minum", "air", "teh", "makan"),
        correctAnswer = "teh",
        audioToSpeak = "请喝一杯茶。"
    ),
    Exercise(
        id = "u7_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan minum secangkir teh.",
        targetHanzi = "请 喝 一 杯 茶",
        targetPinyin = "Qǐng hē yì bēi chá",
        wordChips = listOf("一:yì", "请:Qǐng", "茶:chá", "喝:hē", "杯:bēi"),
        correctAnswer = "请,喝,一,杯,茶",
        illustrationRes = 0,
        audioToSpeak = "请喝一杯茶。"
    ),
    Exercise(
        id = "u7_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Gelas ini sangat cantik.",
        targetHanzi = "这 个 杯子 很 漂亮",
        targetPinyin = "Zhè gè bēizi hěn piàoliang",
        wordChips = listOf("杯子:bēizi", "这:Zhè", "很:hěn", "漂亮:piàoliang", "个:gè"),
        correctAnswer = "这,个,杯子,很,漂亮",
        audioToSpeak = "这个杯子很漂亮。"
    )
)

val bab7Stage2Part2Exercises = listOf(
    Exercise(
        id = "u7_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛奶",
        targetPinyin = "niúnǎi",
        targetTranslation = "susu",
        correctAnswer = "susu",
        audioToSpeak = "牛奶",
        pictureOptions = listOf(
            PictureOption("u7_s2_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u7_s2_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u7_s2_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u7_s2_p2_p1_1", "susu", "", R.drawable.art_food_straw, true)
        )
    ),
    Exercise(
        id = "u7_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杯子",
        targetPinyin = "bēizi",
        targetTranslation = "gelas / cangkir",
        correctAnswer = "gelas / cangkir",
        audioToSpeak = "杯子",
        pictureOptions = listOf(
            PictureOption("u7_s2_p2_p2_1", "gelas / cangkir", "", R.drawable.art_food_cup, true),
            PictureOption("u7_s2_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u7_s2_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u7_s2_p2_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u7_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s2_p2_q3_pc1_opt4", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s2_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u7_s2_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u7_s2_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u7_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s2_p2_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u7_s2_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u7_s2_p2_q3_pc2_opt3", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s2_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u7_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s2_p2_q3_1", "牛奶", "niúnǎi", "susu"),
            MatchPairItem("u7_s2_p2_q3_2", "杯子", "bēizi", "gelas / cangkir"),
            MatchPairItem("u7_s2_p2_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s2_p2_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "susu",
        sentenceWithBlank = "牛奶 (________)",
        targetHanzi = "牛奶",
        targetPinyin = "niúnǎi",
        correctAnswer = "niunai",
        keyboardKeys = listOf("n", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "牛奶"
    ),
    Exercise(
        id = "u7_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelas / cangkir",
        sentenceWithBlank = "杯子 (________)",
        targetHanzi = "杯子",
        targetPinyin = "bēizi",
        correctAnswer = "beizi",
        keyboardKeys = listOf("b", "e", "i", "z", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "杯子"
    ),
    Exercise(
        id = "u7_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我每天 早上 都喝 一杯 热 牛奶",
        targetPinyin = "Wǒměitiān zǎoshang dōuhē yìbēi rè niúnǎi",
        targetTranslation = "Saya setiap pagi selalu minum segelas susu hangat.",
        options = listOf(
            "Saya setiap pagi selalu minum segelas susu hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap pagi selalu minum segelas susu hangat.",
        audioToSpeak = "我每天早上都喝一杯热牛奶。"
    ),
    Exercise(
        id = "u7_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子上 那个 白色 杯子 是我 的",
        targetPinyin = "Zhuōzishàng nàge báisè bēizi shìwǒ de",
        targetTranslation = "Cangkir putih di atas meja itu milik saya.",
        options = listOf(
            "Cangkir putih di atas meja itu milik saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cangkir putih di atas meja itu milik saya.",
        audioToSpeak = "桌子上那个白色杯子是我的。"
    ),
    Exercise(
        id = "u7_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我每天 早上 都喝 一杯 热 牛奶",
        targetPinyin = "Wǒměitiān zǎoshang dōuhē yìbēi rè niúnǎi",
        targetTranslation = "Saya setiap pagi selalu minum segelas susu hangat.",
        sentenceWithBlank = "Saya setiap pagi selalu minum segelas ________ hangat.",
        options = listOf("air", "makan", "susu", "minum"),
        correctAnswer = "susu",
        audioToSpeak = "我每天早上都喝一杯热牛奶。"
    ),
    Exercise(
        id = "u7_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap pagi selalu minum segelas susu hangat.",
        targetHanzi = "我每天 早上 都喝 一杯 热 牛奶",
        targetPinyin = "Wǒměitiān zǎoshang dōuhē yìbēi rè niúnǎi",
        wordChips = listOf("我每天:Wǒměitiān", "牛奶:niúnǎi", "都喝:dōuhē", "热:rè", "一杯:yìbēi", "早上:zǎoshang"),
        correctAnswer = "我每天,早上,都喝,一杯,热,牛奶",
        illustrationRes = 0,
        audioToSpeak = "我每天早上都喝一杯热牛奶。"
    ),
    Exercise(
        id = "u7_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cangkir putih di atas meja itu milik saya.",
        targetHanzi = "桌子上 那个 白色 杯子 是我 的",
        targetPinyin = "Zhuōzishàng nàge báisè bēizi shìwǒ de",
        wordChips = listOf("那个:nàge", "的:de", "是我:shìwǒ", "杯子:bēizi", "桌子上:Zhuōzishàng", "白色:báisè"),
        correctAnswer = "桌子上,那个,白色,杯子,是我,的",
        audioToSpeak = "桌子上那个白色杯子是我的。"
    )
)
