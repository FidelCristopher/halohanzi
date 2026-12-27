package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage6Part1Exercises = listOf(
    Exercise(
        id = "u56_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "友情",
        targetPinyin = "yǒuqíng",
        targetTranslation = "Persahabatan",
        correctAnswer = "Persahabatan",
        audioToSpeak = "友情",
        pictureOptions = listOf(
            PictureOption("u56_s6_p1_opt1_1", "Persahabatan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u56_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u56_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u56_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u56_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "友谊",
        targetPinyin = "yǒuyì",
        targetTranslation = "Persahabatan erat",
        correctAnswer = "Persahabatan erat",
        audioToSpeak = "友谊",
        pictureOptions = listOf(
            PictureOption("u56_s6_p1_opt2_1", "Persahabatan erat", "", R.drawable.art_gram_future, true),
            PictureOption("u56_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u56_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u56_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u56_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s6_p1_m3_1", "友情", "yǒuqíng", "Persahabatan"),
            MatchPairItem("u56_s6_p1_m3_2", "友谊", "yǒuyì", "Persahabatan erat"),
            MatchPairItem("u56_s6_p1_m3_3", "陪", "péi", "Menemani")
        )
    ),

    Exercise(
        id = "u56_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Persahabatan",
        sentenceWithBlank = "友情 (________)",
        targetHanzi = "友情",
        targetPinyin = "yǒuqíng",
        correctAnswer = "youqing",
        keyboardKeys = listOf("y", "o", "u", "q", "i", "n", "g", "a", "e", "h", "s", "t"),
        audioToSpeak = "友情"
    ),

    Exercise(
        id = "u56_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Persahabatan erat",
        sentenceWithBlank = "友谊 (________)",
        targetHanzi = "友谊",
        targetPinyin = "yǒuyì",
        correctAnswer = "youyi",
        keyboardKeys = listOf("y", "o", "u", "i", "a", "e", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "友谊"
    ),

    Exercise(
        id = "u56_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 陪 你 去。",
        targetPinyin = "Wǒ péi nǐ qù.",
        targetTranslation = "Saya menemanimu pergi.",
        correctAnswer = "Saya menemanimu pergi.",
        audioToSpeak = "我陪你去。",
        options = listOf(
            "Saya menemanimu pergi.",
            "Saya pergi mengunjungi kerabat.",
            "Guru ingin bertemu orang tua murid.",
            "Hari ini banyak kerabat datang ke rumah kami."
        )
    ),

    Exercise(
        id = "u56_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 有 真 友情。",
        targetPinyin = "Wǒmen yǒu zhēn yǒuqíng.",
        targetTranslation = "Kami memiliki persahabatan sejati.",
        correctAnswer = "Kami memiliki persahabatan sejati.",
        illustrationRes = 0,
        audioToSpeak = "我们有真友情。",
        options = listOf(
            "Kami memiliki persahabatan sejati.",
            "Saya menemanimu pergi.",
            "Persahabatan mereka sangat erat.",
            "Akhir pekan saya menemani teman makan bersama."
        )
    ),

    Exercise(
        id = "u56_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menemanimu pergi.",
        targetHanzi = "我 陪 你 去。",
        targetPinyin = "Wǒ péi nǐ qù.",
        wordChips = listOf("我:Wǒ", "陪:péi", "你:nǐ", "去。:qù."),
        correctAnswer = "我,陪,你,去。",
        illustrationRes = 0,
        audioToSpeak = "我陪你去。"
    ),

    Exercise(
        id = "u56_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami memiliki persahabatan sejati.",
        targetHanzi = "我们 有 真 友情。",
        targetPinyin = "Wǒmen yǒu zhēn yǒuqíng.",
        wordChips = listOf("我们:Wǒmen", "有:yǒu", "真:zhēn", "友情。:yǒuqíng."),
        correctAnswer = "我们,有,真,友情。",
        audioToSpeak = "我们有真友情。"
    )
)

val bab56Stage6Part2Exercises = listOf(
    Exercise(
        id = "u56_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "友谊",
        targetPinyin = "yǒuyì",
        targetTranslation = "Persahabatan erat",
        correctAnswer = "Persahabatan erat",
        audioToSpeak = "友谊",
        pictureOptions = listOf(
            PictureOption("u56_s6_p2_opt1_1", "Persahabatan erat", "", R.drawable.art_hobby_painting, true),
            PictureOption("u56_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u56_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u56_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u56_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陪",
        targetPinyin = "péi",
        targetTranslation = "Menemani",
        correctAnswer = "Menemani",
        audioToSpeak = "陪",
        pictureOptions = listOf(
            PictureOption("u56_s6_p2_opt2_1", "Menemani", "", R.drawable.art_log_question, true),
            PictureOption("u56_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u56_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u56_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u56_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s6_p2_m3_1", "友情", "yǒuqíng", "Persahabatan"),
            MatchPairItem("u56_s6_p2_m3_2", "友谊", "yǒuyì", "Persahabatan erat"),
            MatchPairItem("u56_s6_p2_m3_3", "陪", "péi", "Menemani")
        )
    ),

    Exercise(
        id = "u56_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Persahabatan erat",
        sentenceWithBlank = "友谊 (________)",
        targetHanzi = "友谊",
        targetPinyin = "yǒuyì",
        correctAnswer = "youyi",
        keyboardKeys = listOf("y", "o", "u", "i", "a", "e", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "友谊"
    ),

    Exercise(
        id = "u56_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menemani",
        sentenceWithBlank = "陪 (________)",
        targetHanzi = "陪",
        targetPinyin = "péi",
        correctAnswer = "pei",
        keyboardKeys = listOf("p", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "陪"
    ),

    Exercise(
        id = "u56_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 的 友谊 非常 深。",
        targetPinyin = "Tāmen de yǒuyì fēicháng shēn.",
        targetTranslation = "Persahabatan mereka sangat erat.",
        correctAnswer = "Persahabatan mereka sangat erat.",
        audioToSpeak = "他们的友谊非常深。",
        options = listOf(
            "Persahabatan mereka sangat erat.",
            "Guru ingin bertemu orang tua murid.",
            "Hari ini banyak kerabat datang ke rumah kami.",
            "Dia adalah cucu laki-laki saya."
        )
    ),

    Exercise(
        id = "u56_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 陪 朋友 一起 吃饭。",
        targetPinyin = "Zhōumò wǒ péi péngyou yìqǐ chīfàn.",
        targetTranslation = "Akhir pekan saya menemani teman makan bersama.",
        correctAnswer = "Akhir pekan saya menemani teman makan bersama.",
        illustrationRes = 0,
        audioToSpeak = "周末我陪朋友一起吃饭。",
        options = listOf(
            "Akhir pekan saya menemani teman makan bersama.",
            "Kami memiliki persahabatan sejati.",
            "Persahabatan mereka sangat erat.",
            "Terima kasih banyak kepadamu!"
        )
    ),

    Exercise(
        id = "u56_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persahabatan mereka sangat erat.",
        targetHanzi = "他们 的 友谊 非常 深。",
        targetPinyin = "Tāmen de yǒuyì fēicháng shēn.",
        wordChips = listOf("他们:Tāmen", "的:de", "友谊:yǒuyì", "非常:fēicháng", "深。:shēn."),
        correctAnswer = "他们,的,友谊,非常,深。",
        illustrationRes = 0,
        audioToSpeak = "他们的友谊非常深。"
    ),

    Exercise(
        id = "u56_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya menemani teman makan bersama.",
        targetHanzi = "周末 我 陪 朋友 一起 吃饭。",
        targetPinyin = "Zhōumò wǒ péi péngyou yìqǐ chīfàn.",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "陪:péi", "朋友:péngyou", "一起:yìqǐ", "吃饭。:chīfàn."),
        correctAnswer = "周末,我,陪,朋友,一起,吃饭。",
        audioToSpeak = "周末我陪朋友一起吃饭。"
    )
)
