package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab64Stage1Part1Exercises = listOf(
    Exercise(
        id = "u64_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我昨天晚上做梦了。",
        targetPinyin = "Wǒ zuótiān wǎnshang zuòmèng le.",
        targetTranslation = "Tadi malam saya bermimpi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "昨天:zuótiān", "我:Wǒ", "做梦:zuòmèng", "晚上:wǎnshang"),
        correctAnswer = "我,昨天,晚上,做梦,了。",
        audioToSpeak = "我昨天晚上做梦了。"
    ),
    Exercise(
        id = "u64_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我有一个梦想。",
        targetPinyin = "Wǒ yǒu yígè mèngxiǎng.",
        targetTranslation = "Saya memiliki sebuah impian.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "一个:yígè", "有:yǒu", "梦想。:mèngxiǎng."),
        correctAnswer = "我,有,一个,梦想。",
        audioToSpeak = "我有一个梦想。"
    ),
    Exercise(
        id = "u64_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我昨天晚上做梦了。",
        targetPinyin = "Wǒ zuótiān wǎnshang zuòmèng le.",
        targetTranslation = "Tadi malam saya bermimpi.",
        sentenceWithBlank = "____ 昨天 晚上 做梦 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "昨天:zuótiān", "做梦:zuòmèng"),
        correctAnswer = "我,了。",
        audioToSpeak = "我昨天晚上做梦了。"
    ),
    Exercise(
        id = "u64_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我有一个梦想。",
        targetPinyin = "Wǒ yǒu yígè mèngxiǎng.",
        targetTranslation = "Saya memiliki sebuah impian.",
        sentenceWithBlank = "____ 有 一个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "梦想。:mèngxiǎng.", "一个:yígè", "有:yǒu"),
        correctAnswer = "我,梦想。",
        audioToSpeak = "我有一个梦想。"
    ),
    Exercise(
        id = "u64_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梦",
        targetPinyin = "mèng",
        targetTranslation = "Mimpi",
        correctAnswer = "Mimpi",
        audioToSpeak = "梦",
        pictureOptions = listOf(
            PictureOption("u64_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u64_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u64_s1_p1_opt1_1", "Mimpi", "", R.drawable.art_action_sleep, true),
            PictureOption("u64_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u64_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做梦",
        targetPinyin = "zuòmèng",
        targetTranslation = "Bermimpi",
        correctAnswer = "Bermimpi",
        audioToSpeak = "做梦",
        pictureOptions = listOf(
            PictureOption("u64_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u64_s1_p1_opt2_1", "Bermimpi", "", R.drawable.art_action_sleep, true),
            PictureOption("u64_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u64_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u64_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梦想",
        targetPinyin = "mèngxiǎng",
        targetTranslation = "Impian / bermimpi",
        correctAnswer = "Impian / bermimpi",
        audioToSpeak = "梦想",
        pictureOptions = listOf(
            PictureOption("u64_s1_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u64_s1_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u64_s1_p1_q3_pc1_opt1", "Impian / bermimpi", "", R.drawable.art_action_sleep, true),
            PictureOption("u64_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u64_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s1_p1_m3_1", "梦", "mèng", "Mimpi"),
            MatchPairItem("u64_s1_p1_m3_2", "做梦", "zuòmèng", "Bermimpi"),
            MatchPairItem("u64_s1_p1_m3_3", "梦想", "mèngxiǎng", "Impian / bermimpi")
        )
    ),

    Exercise(
        id = "u64_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mimpi",
        sentenceWithBlank = "梦 (________)",
        targetHanzi = "梦",
        targetPinyin = "mèng",
        correctAnswer = "meng",
        keyboardKeys = listOf("m", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "梦"
    ),

    Exercise(
        id = "u64_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bermimpi",
        sentenceWithBlank = "做梦 (________)",
        targetHanzi = "做梦",
        targetPinyin = "zuòmèng",
        correctAnswer = "zuomeng",
        keyboardKeys = listOf("z", "u", "o", "m", "e", "n", "g", "a", "i", "h", "s", "t"),
        audioToSpeak = "做梦"
    ),

    Exercise(
        id = "u64_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 昨天 晚上 做梦 了。",
        targetPinyin = "Wǒ zuótiān wǎnshang zuòmèng le.",
        targetTranslation = "Tadi malam saya bermimpi.",
        correctAnswer = "Tadi malam saya bermimpi.",
        audioToSpeak = "我昨天晚上做梦了。",
        options = listOf(
            "Tadi malam saya bermimpi.",
            "Dia ingin menjadi guru.",
            "Target saya sangat jelas.",
            "Lokasi rumah ini sangat ideal."
        )
    ),

    Exercise(
        id = "u64_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 有 一个 梦想。",
        targetPinyin = "Wǒ yǒu yígè mèngxiǎng.",
        targetTranslation = "Saya memiliki sebuah impian.",
        correctAnswer = "Saya memiliki sebuah impian.",
        illustrationRes = 0,
        audioToSpeak = "我有一个梦想。",
        options = listOf(
            "Saya memiliki sebuah impian.",
            "Lokasi rumah ini sangat ideal.",
            "Demi target, kita harus berusaha setiap hari.",
            "Kemampuannya sangat kuat."
        )
    ),

    Exercise(
        id = "u64_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tadi malam saya bermimpi.",
        targetHanzi = "我 昨天 晚上 做梦 了。",
        targetPinyin = "Wǒ zuótiān wǎnshang zuòmèng le.",
        wordChips = listOf("了。:le.", "昨天:zuótiān", "我:Wǒ", "做梦:zuòmèng", "晚上:wǎnshang"),
        correctAnswer = "我,昨天,晚上,做梦,了。",
        illustrationRes = 0,
        audioToSpeak = "我昨天晚上做梦了。"
    ),

    Exercise(
        id = "u64_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya memiliki sebuah impian.",
        targetHanzi = "我 有 一个 梦想。",
        targetPinyin = "Wǒ yǒu yígè mèngxiǎng.",
        wordChips = listOf("我:Wǒ", "一个:yígè", "有:yǒu", "梦想。:mèngxiǎng."),
        correctAnswer = "我,有,一个,梦想。",
        audioToSpeak = "我有一个梦想。"
    )
)

val bab64Stage1Part2Exercises = listOf(
    Exercise(
        id = "u64_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做梦",
        targetPinyin = "zuòmèng",
        targetTranslation = "Bermimpi",
        correctAnswer = "Bermimpi",
        audioToSpeak = "做梦",
        pictureOptions = listOf(
            PictureOption("u64_s1_p2_opt1_1", "Bermimpi", "", R.drawable.art_action_sleep, true),
            PictureOption("u64_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u64_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u64_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u64_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梦想",
        targetPinyin = "mèngxiǎng",
        targetTranslation = "Impian / bermimpi",
        correctAnswer = "Impian / bermimpi",
        audioToSpeak = "梦想",
        pictureOptions = listOf(
            PictureOption("u64_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u64_s1_p2_opt2_1", "Impian / bermimpi", "", R.drawable.art_action_sleep, true),
            PictureOption("u64_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u64_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u64_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梦",
        targetPinyin = "mèng",
        targetTranslation = "Mimpi",
        correctAnswer = "Mimpi",
        audioToSpeak = "梦",
        pictureOptions = listOf(
            PictureOption("u64_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u64_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u64_s1_p2_q3_pc1_opt1", "Mimpi", "", R.drawable.art_action_sleep, true),
            PictureOption("u64_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u64_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s1_p2_m3_1", "梦", "mèng", "Mimpi"),
            MatchPairItem("u64_s1_p2_m3_2", "做梦", "zuòmèng", "Bermimpi"),
            MatchPairItem("u64_s1_p2_m3_3", "梦想", "mèngxiǎng", "Impian / bermimpi")
        )
    ),

    Exercise(
        id = "u64_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bermimpi",
        sentenceWithBlank = "做梦 (________)",
        targetHanzi = "做梦",
        targetPinyin = "zuòmèng",
        correctAnswer = "zuomeng",
        keyboardKeys = listOf("z", "u", "o", "m", "e", "n", "g", "a", "i", "h", "s", "t"),
        audioToSpeak = "做梦"
    ),

    Exercise(
        id = "u64_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Impian / bermimpi",
        sentenceWithBlank = "梦想 (________)",
        targetHanzi = "梦想",
        targetPinyin = "mèngxiǎng",
        correctAnswer = "mengxiang",
        keyboardKeys = listOf("m", "e", "n", "g", "x", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "梦想"
    ),

    Exercise(
        id = "u64_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 我 做 了 好 梦。",
        targetPinyin = "Zuówǎn wǒ zuò le hǎo mèng.",
        targetTranslation = "Semalam saya bermimpi indah.",
        correctAnswer = "Semalam saya bermimpi indah.",
        audioToSpeak = "昨晚我做了好梦。",
        options = listOf(
            "Semalam saya bermimpi indah.",
            "Target saya sangat jelas.",
            "Lokasi rumah ini sangat ideal.",
            "Demi target, kita harus berusaha setiap hari."
        )
    ),

    Exercise(
        id = "u64_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 梦想 是 当 医生。",
        targetPinyin = "Tā de mèngxiǎng shì dāng yīshēng.",
        targetTranslation = "Impiannya adalah menjadi dokter.",
        correctAnswer = "Impiannya adalah menjadi dokter.",
        illustrationRes = 0,
        audioToSpeak = "他的梦想是当医生。",
        options = listOf(
            "Impiannya adalah menjadi dokter.",
            "Demi target, kita harus berusaha setiap hari.",
            "Kemampuannya sangat kuat.",
            "Saya tidak dapat menjawabmu."
        )
    ),

    Exercise(
        id = "u64_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semalam saya bermimpi indah.",
        targetHanzi = "昨晚 我 做 了 好 梦。",
        targetPinyin = "Zuówǎn wǒ zuò le hǎo mèng.",
        wordChips = listOf("我:wǒ", "了:le", "梦。:mèng.", "昨晚:Zuówǎn", "做:zuò", "好:hǎo"),
        correctAnswer = "昨晚,我,做,了,好,梦。",
        illustrationRes = 0,
        audioToSpeak = "昨晚我做了好梦。"
    ),

    Exercise(
        id = "u64_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Impiannya adalah menjadi dokter.",
        targetHanzi = "他 的 梦想 是 当 医生。",
        targetPinyin = "Tā de mèngxiǎng shì dāng yīshēng.",
        wordChips = listOf("的:de", "梦想:mèngxiǎng", "医生。:yīshēng.", "他:Tā", "是:shì", "当:dāng"),
        correctAnswer = "他,的,梦想,是,当,医生。",
        audioToSpeak = "他的梦想是当医生。"
    )
)
