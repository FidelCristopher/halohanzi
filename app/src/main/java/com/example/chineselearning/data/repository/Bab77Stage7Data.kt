package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab77Stage7Part1Exercises = listOf(
    Exercise(
        id = "u77_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我爱吃馒头。",
        targetPinyin = "Wǒ ài chī mántou.",
        targetTranslation = "Saya suka makan roti kukus.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("馒头。:mántou.", "爱:ài", "吃:chī", "我:Wǒ"),
        correctAnswer = "我,爱,吃,馒头。",
        audioToSpeak = "我爱吃馒头。"
    ),
    Exercise(
        id = "u77_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个月饼很甜。",
        targetPinyin = "Zhège yuèbing hěn tián.",
        targetTranslation = "Kue bulan ini sangat manis.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("甜。:tián.", "很:hěn", "月饼:yuèbing", "这个:Zhège"),
        correctAnswer = "这个,月饼,很,甜。",
        audioToSpeak = "这个月饼很甜。"
    ),
    Exercise(
        id = "u77_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我爱吃馒头。",
        targetPinyin = "Wǒ ài chī mántou.",
        targetTranslation = "Saya suka makan roti kukus.",
        sentenceWithBlank = "____ 爱 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "馒头。:mántou.", "爱:ài", "吃:chī"),
        correctAnswer = "我,馒头。",
        audioToSpeak = "我爱吃馒头。"
    ),
    Exercise(
        id = "u77_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个月饼很甜。",
        targetPinyin = "Zhège yuèbing hěn tián.",
        targetTranslation = "Kue bulan ini sangat manis.",
        sentenceWithBlank = "____ 月饼 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "甜。:tián.", "很:hěn", "月饼:yuèbing"),
        correctAnswer = "这个,甜。",
        audioToSpeak = "这个月饼很甜。"
    ),
    Exercise(
        id = "u77_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "馒头",
        targetPinyin = "mántou",
        targetTranslation = "Roti kukus / mantou",
        correctAnswer = "Roti kukus / mantou",
        audioToSpeak = "馒头",
        pictureOptions = listOf(
            PictureOption("u77_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u77_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s7_p1_opt1_1", "Roti kukus / mantou", "", R.drawable.art_food_bread, true),
            PictureOption("u77_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u77_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月饼",
        targetPinyin = "yuèbing",
        targetTranslation = "Kue bulan",
        correctAnswer = "Kue bulan",
        audioToSpeak = "月饼",
        pictureOptions = listOf(
            PictureOption("u77_s7_p1_opt2_1", "Kue bulan", "", R.drawable.art_food_bread, true),
            PictureOption("u77_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u77_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u77_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u77_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s7_p1_m3_1", "馒头", "mántou", "Roti kukus / mantou"),
            MatchPairItem("u77_s7_p1_m3_2", "月饼", "yuèbing", "Kue bulan")
        )
    ),

    Exercise(
        id = "u77_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Roti kukus / mantou",
        sentenceWithBlank = "馒头 (________)",
        targetHanzi = "馒头",
        targetPinyin = "mántou",
        correctAnswer = "mantou",
        keyboardKeys = listOf("m", "a", "n", "t", "o", "u", "e", "i", "g", "h", "s", "l"),
        audioToSpeak = "馒头"
    ),

    Exercise(
        id = "u77_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kue bulan",
        sentenceWithBlank = "月饼 (________)",
        targetHanzi = "月饼",
        targetPinyin = "yuèbing",
        correctAnswer = "yuebing",
        keyboardKeys = listOf("y", "u", "e", "b", "i", "n", "g", "a", "o", "h", "s", "t"),
        audioToSpeak = "月饼"
    ),

    Exercise(
        id = "u77_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 爱 吃 馒头。",
        targetPinyin = "Wǒ ài chī mántou.",
        targetTranslation = "Saya suka makan roti kukus.",
        correctAnswer = "Saya suka makan roti kukus.",
        audioToSpeak = "我爱吃馒头。",
        options = listOf(
            "Saya suka makan roti kukus.",
            "Guru menceritakan sebuah contoh kepada kami.",
            "Adik perempuan sangat ceria.",
            "Guru sering menyemangati saya."
        )
    ),

    Exercise(
        id = "u77_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 月饼 很 甜。",
        targetPinyin = "Zhège yuèbing hěn tián.",
        targetTranslation = "Kue bulan ini sangat manis.",
        correctAnswer = "Kue bulan ini sangat manis.",
        illustrationRes = 0,
        audioToSpeak = "这个月饼很甜。",
        options = listOf(
            "Kue bulan ini sangat manis.",
            "Dia sedang tidur, jangan ganggu dia.",
            "Saya suka makan roti kukus.",
            "Ibu membeli beberapa mantou hangat pagi ini."
        )
    ),

    Exercise(
        id = "u77_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka makan roti kukus.",
        targetHanzi = "我 爱 吃 馒头。",
        targetPinyin = "Wǒ ài chī mántou.",
        wordChips = listOf("馒头。:mántou.", "爱:ài", "吃:chī", "我:Wǒ"),
        correctAnswer = "我,爱,吃,馒头。",
        illustrationRes = 0,
        audioToSpeak = "我爱吃馒头。"
    ),

    Exercise(
        id = "u77_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kue bulan ini sangat manis.",
        targetHanzi = "这个 月饼 很 甜。",
        targetPinyin = "Zhège yuèbing hěn tián.",
        wordChips = listOf("甜。:tián.", "很:hěn", "月饼:yuèbing", "这个:Zhège"),
        correctAnswer = "这个,月饼,很,甜。",
        audioToSpeak = "这个月饼很甜。"
    )
)

val bab77Stage7Part2Exercises = listOf(
    Exercise(
        id = "u77_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月饼",
        targetPinyin = "yuèbing",
        targetTranslation = "Kue bulan",
        correctAnswer = "Kue bulan",
        audioToSpeak = "月饼",
        pictureOptions = listOf(
            PictureOption("u77_s7_p2_opt1_1", "Kue bulan", "", R.drawable.art_food_bread, true),
            PictureOption("u77_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u77_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u77_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "馒头",
        targetPinyin = "mántou",
        targetTranslation = "Roti kukus / mantou",
        correctAnswer = "Roti kukus / mantou",
        audioToSpeak = "馒头",
        pictureOptions = listOf(
            PictureOption("u77_s7_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s7_p2_q2_pc1_opt4", "Roti kukus / mantou", "", R.drawable.art_food_bread, true),
            PictureOption("u77_s7_p2_q2_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u77_s7_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u77_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s7_p2_m2_1", "馒头", "mántou", "Roti kukus / mantou"),
            MatchPairItem("u77_s7_p2_m2_2", "月饼", "yuèbing", "Kue bulan")
        )
    ),

    Exercise(
        id = "u77_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kue bulan",
        sentenceWithBlank = "月饼 (________)",
        targetHanzi = "月饼",
        targetPinyin = "yuèbing",
        correctAnswer = "yuebing",
        keyboardKeys = listOf("y", "u", "e", "b", "i", "n", "g", "a", "o", "h", "s", "t"),
        audioToSpeak = "月饼"
    ),

    Exercise(
        id = "u77_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 早上 买了 几个 热 馒头。",
        targetPinyin = "Māma zǎoshang mǎile jǐgè rè mántou.",
        targetTranslation = "Ibu membeli beberapa mantou hangat pagi ini.",
        correctAnswer = "Ibu membeli beberapa mantou hangat pagi ini.",
        audioToSpeak = "妈妈早上买了几个热馒头。",
        options = listOf(
            "Ibu membeli beberapa mantou hangat pagi ini.",
            "Adik perempuan sangat ceria.",
            "Guru sering menyemangati saya.",
            "Saya sangat merindukan masa kecil saya."
        )
    ),

    Exercise(
        id = "u77_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中秋节 我们 一起 吃 月饼 吧。",
        targetPinyin = "Zhōngqiūjié wǒmen yìqǐ chī yuèbing ba.",
        targetTranslation = "Ayo kita makan kue bulan bersama saat Festival Pertengahan Musim Gugur.",
        correctAnswer = "Ayo kita makan kue bulan bersama saat Festival Pertengahan Musim Gugur.",
        illustrationRes = 0,
        audioToSpeak = "中秋节我们一起吃月饼吧。",
        options = listOf(
            "Ayo kita makan kue bulan bersama saat Festival Pertengahan Musim Gugur.",
            "Saya suka makan roti kukus.",
            "Kue bulan ini sangat manis.",
            "Ibu membeli beberapa mantou hangat pagi ini."
        )
    ),

    Exercise(
        id = "u77_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membeli beberapa mantou hangat pagi ini.",
        targetHanzi = "妈妈 早上 买了 几个 热 馒头。",
        targetPinyin = "Māma zǎoshang mǎile jǐgè rè mántou.",
        wordChips = listOf("馒头。:mántou.", "买了:mǎile", "妈妈:Māma", "几个:jǐgè", "热:rè", "早上:zǎoshang"),
        correctAnswer = "妈妈,早上,买了,几个,热,馒头。",
        illustrationRes = 0,
        audioToSpeak = "妈妈早上买了几个热馒头。"
    ),

    Exercise(
        id = "u77_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayo kita makan kue bulan bersama saat Festival Pertengahan Musim Gugur.",
        targetHanzi = "中秋节 我们 一起 吃 月饼 吧。",
        targetPinyin = "Zhōngqiūjié wǒmen yìqǐ chī yuèbing ba.",
        wordChips = listOf("吧。:ba.", "我们:wǒmen", "中秋节:Zhōngqiūjié", "一起:yìqǐ", "吃:chī", "月饼:yuèbing"),
        correctAnswer = "中秋节,我们,一起,吃,月饼,吧。",
        audioToSpeak = "中秋节我们一起吃月饼吧。"
    )
)
