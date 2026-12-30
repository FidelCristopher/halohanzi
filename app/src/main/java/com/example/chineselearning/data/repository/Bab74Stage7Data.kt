package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab74Stage7Part1Exercises = listOf(
    Exercise(
        id = "u74_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们商量一下。",
        targetPinyin = "Wǒmen shāngliang yīxià.",
        targetTranslation = "Mari kita diskusikan sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一下。:yīxià.", "商量:shāngliang", "我们:Wǒmen"),
        correctAnswer = "我们,商量,一下。",
        audioToSpeak = "我们商量一下。"
    ),
    Exercise(
        id = "u74_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想喝冰汽水。",
        targetPinyin = "Wǒ xiǎng hē bīng qìshuǐ.",
        targetTranslation = "Saya ingin minum soda dingin.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("汽水。:qìshuǐ.", "想:xiǎng", "我:Wǒ", "冰:bīng", "喝:hē"),
        correctAnswer = "我,想,喝,冰,汽水。",
        audioToSpeak = "我想喝冰汽水。"
    ),
    Exercise(
        id = "u74_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们商量一下。",
        targetPinyin = "Wǒmen shāngliang yīxià.",
        targetTranslation = "Mari kita diskusikan sebentar.",
        sentenceWithBlank = "____ 商量 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "一下。:yīxià.", "商量:shāngliang", "汽水。:qìshuǐ."),
        correctAnswer = "我们,一下。",
        audioToSpeak = "我们商量一下。"
    ),
    Exercise(
        id = "u74_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想喝冰汽水。",
        targetPinyin = "Wǒ xiǎng hē bīng qìshuǐ.",
        targetTranslation = "Saya ingin minum soda dingin.",
        sentenceWithBlank = "____ 想 喝 冰 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "汽水。:qìshuǐ.", "想:xiǎng", "冰:bīng"),
        correctAnswer = "我,汽水。",
        audioToSpeak = "我想喝冰汽水。"
    ),
    Exercise(
        id = "u74_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商量",
        targetPinyin = "shāngliang",
        targetTranslation = "Berdiskusi / berunding",
        correctAnswer = "Berdiskusi / berunding",
        audioToSpeak = "商量",
        pictureOptions = listOf(
            PictureOption("u74_s7_p1_opt1_1", "Berdiskusi / berunding", "", R.drawable.art_social_discussion, true),
            PictureOption("u74_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u74_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u74_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u74_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽水",
        targetPinyin = "qìshuǐ",
        targetTranslation = "Minuman soda",
        correctAnswer = "Minuman soda",
        audioToSpeak = "汽水",
        pictureOptions = listOf(
            PictureOption("u74_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u74_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u74_s7_p1_opt2_1", "Minuman soda", "", R.drawable.art_food_water, true),
            PictureOption("u74_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u74_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s7_p1_m3_1", "商量", "shāngliang", "Berdiskusi / berunding"),
            MatchPairItem("u74_s7_p1_m3_2", "汽水", "qìshuǐ", "Minuman soda")
        )
    ),

    Exercise(
        id = "u74_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdiskusi / berunding",
        sentenceWithBlank = "商量 (________)",
        targetHanzi = "商量",
        targetPinyin = "shāngliang",
        correctAnswer = "shangliang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "l", "i", "e", "o", "u", "t", "m"),
        audioToSpeak = "商量"
    ),

    Exercise(
        id = "u74_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Minuman soda",
        sentenceWithBlank = "汽水 (________)",
        targetHanzi = "汽水",
        targetPinyin = "qìshuǐ",
        correctAnswer = "qishui",
        keyboardKeys = listOf("q", "i", "s", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "汽水"
    ),

    Exercise(
        id = "u74_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 商量 一下。",
        targetPinyin = "Wǒmen shāngliang yīxià.",
        targetTranslation = "Mari kita diskusikan sebentar.",
        correctAnswer = "Mari kita diskusikan sebentar.",
        audioToSpeak = "我们商量一下。",
        options = listOf(
            "Mari kita diskusikan sebentar.",
            "Musim dingin sudah tiba, harus memakai baju tebal.",
            "Koper ini sangat ringan.",
            "Perut saya agak tidak nyaman."
        )
    ),

    Exercise(
        id = "u74_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 想 喝 冰 汽水。",
        targetPinyin = "Wǒ xiǎng hē bīng qìshuǐ.",
        targetTranslation = "Saya ingin minum soda dingin.",
        correctAnswer = "Saya ingin minum soda dingin.",
        illustrationRes = 0,
        audioToSpeak = "我想喝冰汽水。",
        options = listOf(
            "Saya ingin minum soda dingin.",
            "Saat Imlek nenek memberi saya angpao.",
            "Mari kita diskusikan sebentar.",
            "Hal ini harus saya diskusikan dengan keluarga."
        )
    ),

    Exercise(
        id = "u74_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita diskusikan sebentar.",
        targetHanzi = "我们 商量 一下。",
        targetPinyin = "Wǒmen shāngliang yīxià.",
        wordChips = listOf("一下。:yīxià.", "商量:shāngliang", "我们:Wǒmen"),
        correctAnswer = "我们,商量,一下。",
        illustrationRes = 0,
        audioToSpeak = "我们商量一下。"
    ),

    Exercise(
        id = "u74_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin minum soda dingin.",
        targetHanzi = "我 想 喝 冰 汽水。",
        targetPinyin = "Wǒ xiǎng hē bīng qìshuǐ.",
        wordChips = listOf("汽水。:qìshuǐ.", "想:xiǎng", "我:Wǒ", "冰:bīng", "喝:hē"),
        correctAnswer = "我,想,喝,冰,汽水。",
        audioToSpeak = "我想喝冰汽水。"
    )
)

val bab74Stage7Part2Exercises = listOf(
    Exercise(
        id = "u74_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽水",
        targetPinyin = "qìshuǐ",
        targetTranslation = "Minuman soda",
        correctAnswer = "Minuman soda",
        audioToSpeak = "汽水",
        pictureOptions = listOf(
            PictureOption("u74_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u74_s7_p2_opt1_1", "Minuman soda", "", R.drawable.art_food_water, true),
            PictureOption("u74_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u74_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u74_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商量",
        targetPinyin = "shāngliang",
        targetTranslation = "Berdiskusi / berunding",
        correctAnswer = "Berdiskusi / berunding",
        audioToSpeak = "商量",
        pictureOptions = listOf(
            PictureOption("u74_s7_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u74_s7_p2_q2_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u74_s7_p2_q2_pc1_opt4", "Berdiskusi / berunding", "", R.drawable.art_social_discussion, true),
            PictureOption("u74_s7_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u74_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s7_p2_m2_1", "商量", "shāngliang", "Berdiskusi / berunding"),
            MatchPairItem("u74_s7_p2_m2_2", "汽水", "qìshuǐ", "Minuman soda")
        )
    ),

    Exercise(
        id = "u74_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Minuman soda",
        sentenceWithBlank = "汽水 (________)",
        targetHanzi = "汽水",
        targetPinyin = "qìshuǐ",
        correctAnswer = "qishui",
        keyboardKeys = listOf("q", "i", "s", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "汽水"
    ),

    Exercise(
        id = "u74_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件事 我 要 和 家人 商量。",
        targetPinyin = "Zhèjiànshì wǒ yào hé jiārén shāngliang.",
        targetTranslation = "Hal ini harus saya diskusikan dengan keluarga.",
        correctAnswer = "Hal ini harus saya diskusikan dengan keluarga.",
        audioToSpeak = "这件事我要和家人商量。",
        options = listOf(
            "Hal ini harus saya diskusikan dengan keluarga.",
            "Koper ini sangat ringan.",
            "Perut saya agak tidak nyaman.",
            "Setelah selesai ujian saya merasa sangat lega."
        )
    ),

    Exercise(
        id = "u74_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏天 喝 冰 汽水 真 舒服。",
        targetPinyin = "Xiàtiān hē bīng qìshuǐ zhēn shūfu.",
        targetTranslation = "Minum soda dingin di musim panas sungguh menyegarkan.",
        correctAnswer = "Minum soda dingin di musim panas sungguh menyegarkan.",
        illustrationRes = 0,
        audioToSpeak = "夏天喝冰汽水真舒服。",
        options = listOf(
            "Minum soda dingin di musim panas sungguh menyegarkan.",
            "Mari kita diskusikan sebentar.",
            "Saya ingin minum soda dingin.",
            "Hal ini harus saya diskusikan dengan keluarga."
        )
    ),

    Exercise(
        id = "u74_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hal ini harus saya diskusikan dengan keluarga.",
        targetHanzi = "这件事 我 要 和 家人 商量。",
        targetPinyin = "Zhèjiànshì wǒ yào hé jiārén shāngliang.",
        wordChips = listOf("家人:jiārén", "我:wǒ", "这件事:Zhèjiànshì", "要:yào", "商量。:shāngliang.", "和:hé"),
        correctAnswer = "这件事,我,要,和,家人,商量。",
        illustrationRes = 0,
        audioToSpeak = "这件事我要和家人商量。"
    ),

    Exercise(
        id = "u74_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minum soda dingin di musim panas sungguh menyegarkan.",
        targetHanzi = "夏天 喝 冰 汽水 真 舒服。",
        targetPinyin = "Xiàtiān hē bīng qìshuǐ zhēn shūfu.",
        wordChips = listOf("舒服。:shūfu.", "夏天:Xiàtiān", "真:zhēn", "冰:bīng", "汽水:qìshuǐ", "喝:hē"),
        correctAnswer = "夏天,喝,冰,汽水,真,舒服。",
        audioToSpeak = "夏天喝冰汽水真舒服。"
    )
)
