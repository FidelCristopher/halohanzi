package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage7Part1Exercises = listOf(
    Exercise(
        id = "u98_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我现在很困。",
        targetPinyin = "Wǒ xiànzài hěn kùn.",
        targetTranslation = "Aku sekarang sangat mengantuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "现在:xiànzài", "困。:kùn.", "很:hěn"),
        correctAnswer = "我,现在,很,困。",
        audioToSpeak = "我现在很困。"
    ),
    Exercise(
        id = "u98_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "嗯，我知道了。",
        targetPinyin = "Ǹg, wǒ zhīdào le.",
        targetTranslation = "Hmm, aku sudah tahu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("嗯，:Ǹg,", "知道:zhīdào", "我:wǒ", "了。:le."),
        correctAnswer = "嗯，,我,知道,了。",
        audioToSpeak = "嗯，我知道了。"
    ),
    Exercise(
        id = "u98_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我现在很困。",
        targetPinyin = "Wǒ xiànzài hěn kùn.",
        targetTranslation = "Aku sekarang sangat mengantuk.",
        sentenceWithBlank = "____ 现在 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "困。:kùn.", "现在:xiànzài", "很:hěn"),
        correctAnswer = "我,困。",
        audioToSpeak = "我现在很困。"
    ),
    Exercise(
        id = "u98_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "嗯，我知道了。",
        targetPinyin = "Ǹg, wǒ zhīdào le.",
        targetTranslation = "Hmm, aku sudah tahu.",
        sentenceWithBlank = "____ 我 知道 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("嗯，:Ǹg,", "了。:le.", "知道:zhīdào", "我:wǒ"),
        correctAnswer = "嗯，,了。",
        audioToSpeak = "嗯，我知道了。"
    ),
    Exercise(
        id = "u98_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "困",
        targetPinyin = "kùn",
        targetTranslation = "Mengantuk / terjebak",
        correctAnswer = "Mengantuk / terjebak",
        audioToSpeak = "困",
        pictureOptions = listOf(
            PictureOption("u98_s7_p1_opt1_1", "Mengantuk / terjebak", "", R.drawable.art_action_sleep, true),
            PictureOption("u98_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u98_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u98_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u98_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嗯",
        targetPinyin = "ǹg",
        targetTranslation = "Hmm / ya",
        correctAnswer = "Hmm / ya",
        audioToSpeak = "嗯",
        pictureOptions = listOf(
            PictureOption("u98_s7_p1_opt2_1", "Hmm / ya", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u98_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u98_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u98_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u98_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s7_p1_m3_1", "困", "kùn", "Mengantuk / terjebak"),
            MatchPairItem("u98_s7_p1_m3_2", "嗯", "ǹg", "Hmm / ya")
        )
    ),

    Exercise(
        id = "u98_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengantuk / terjebak",
        sentenceWithBlank = "困 (________)",
        targetHanzi = "困",
        targetPinyin = "kùn",
        correctAnswer = "kun",
        keyboardKeys = listOf("k", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "困"
    ),

    Exercise(
        id = "u98_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hmm / ya",
        sentenceWithBlank = "嗯 (________)",
        targetHanzi = "嗯",
        targetPinyin = "ǹg",
        correctAnswer = "ng",
        keyboardKeys = listOf("n", "g", "a", "e", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "嗯"
    ),

    Exercise(
        id = "u98_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 现在 很 困。",
        targetPinyin = "Wǒ xiànzài hěn kùn.",
        targetTranslation = "Aku sekarang sangat mengantuk.",
        correctAnswer = "Aku sekarang sangat mengantuk.",
        audioToSpeak = "我现在很困。",
        options = listOf(
            "Aku sekarang sangat mengantuk.",
            "Tolong jangan membuat bajunya kotor.",
            "Kita seharusnya saling membantu.",
            "Di masa depan kamu ingin melakukan apa?"
        )
    ),

    Exercise(
        id = "u98_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "嗯， 我 知道 了。",
        targetPinyin = "Ǹg, wǒ zhīdào le.",
        targetTranslation = "Hmm, aku sudah tahu.",
        correctAnswer = "Hmm, aku sudah tahu.",
        illustrationRes = 0,
        audioToSpeak = "嗯，我知道了。",
        options = listOf(
            "Hmm, aku sudah tahu.",
            "Setiap pagi pukul tujuh aku bangun untuk lari.",
            "Aku sekarang sangat mengantuk.",
            "Semalam tidur larut, hari ini sungguh mengantuk."
        )
    ),

    Exercise(
        id = "u98_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku sekarang sangat mengantuk.",
        targetHanzi = "我 现在 很 困。",
        targetPinyin = "Wǒ xiànzài hěn kùn.",
        wordChips = listOf("我:Wǒ", "现在:xiànzài", "困。:kùn.", "很:hěn"),
        correctAnswer = "我,现在,很,困。",
        illustrationRes = 0,
        audioToSpeak = "我现在很困。"
    ),

    Exercise(
        id = "u98_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hmm, aku sudah tahu.",
        targetHanzi = "嗯， 我 知道 了。",
        targetPinyin = "Ǹg, wǒ zhīdào le.",
        wordChips = listOf("嗯，:Ǹg,", "知道:zhīdào", "我:wǒ", "了。:le."),
        correctAnswer = "嗯，,我,知道,了。",
        audioToSpeak = "嗯，我知道了。"
    )
)

val bab98Stage7Part2Exercises = listOf(
    Exercise(
        id = "u98_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嗯",
        targetPinyin = "ǹg",
        targetTranslation = "Hmm / ya",
        correctAnswer = "Hmm / ya",
        audioToSpeak = "嗯",
        pictureOptions = listOf(
            PictureOption("u98_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u98_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u98_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u98_s7_p2_opt1_1", "Hmm / ya", "", R.drawable.art_expr_hmm_think, true)
        )
    ),

    Exercise(
        id = "u98_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "困",
        targetPinyin = "kùn",
        targetTranslation = "Mengantuk / terjebak",
        correctAnswer = "Mengantuk / terjebak",
        audioToSpeak = "困",
        pictureOptions = listOf(
            PictureOption("u98_s7_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u98_s7_p2_q2_pc1_opt2", "Mengantuk / terjebak", "", R.drawable.art_action_sleep, true),
            PictureOption("u98_s7_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u98_s7_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u98_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s7_p2_m2_1", "困", "kùn", "Mengantuk / terjebak"),
            MatchPairItem("u98_s7_p2_m2_2", "嗯", "ǹg", "Hmm / ya")
        )
    ),

    Exercise(
        id = "u98_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hmm / ya",
        sentenceWithBlank = "嗯 (________)",
        targetHanzi = "嗯",
        targetPinyin = "ǹg",
        correctAnswer = "ng",
        keyboardKeys = listOf("n", "g", "a", "e", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "嗯"
    ),

    Exercise(
        id = "u98_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 睡 晚 了， 今天 真困。",
        targetPinyin = "Zuówǎn shuì wǎn le, jīntiān zhēnkùn.",
        targetTranslation = "Semalam tidur larut, hari ini sungguh mengantuk.",
        correctAnswer = "Semalam tidur larut, hari ini sungguh mengantuk.",
        audioToSpeak = "昨晚睡晚了，今天真困。",
        options = listOf(
            "Semalam tidur larut, hari ini sungguh mengantuk.",
            "Kita seharusnya saling membantu.",
            "Di masa depan kamu ingin melakukan apa?",
            "Antara teman baik harus saling memahami."
        )
    ),

    Exercise(
        id = "u98_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "嗯， 明天 我 会 早点 来。",
        targetPinyin = "Ǹg, míngtiān wǒ huì zǎodiǎn lái.",
        targetTranslation = "Ya, besok aku akan datang lebih awal.",
        correctAnswer = "Ya, besok aku akan datang lebih awal.",
        illustrationRes = 0,
        audioToSpeak = "嗯，明天我会早点来。",
        options = listOf(
            "Ya, besok aku akan datang lebih awal.",
            "Aku sekarang sangat mengantuk.",
            "Hmm, aku sudah tahu.",
            "Semalam tidur larut, hari ini sungguh mengantuk."
        )
    ),

    Exercise(
        id = "u98_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semalam tidur larut, hari ini sungguh mengantuk.",
        targetHanzi = "昨晚 睡 晚 了， 今天 真困。",
        targetPinyin = "Zuówǎn shuì wǎn le, jīntiān zhēnkùn.",
        wordChips = listOf("睡:shuì", "昨晚:Zuówǎn", "今天:jīntiān", "真困。:zhēnkùn.", "了，:le,", "晚:wǎn"),
        correctAnswer = "昨晚,睡,晚,了，,今天,真困。",
        illustrationRes = 0,
        audioToSpeak = "昨晚睡晚了，今天真困。"
    ),

    Exercise(
        id = "u98_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ya, besok aku akan datang lebih awal.",
        targetHanzi = "嗯， 明天 我 会 早点 来。",
        targetPinyin = "Ǹg, míngtiān wǒ huì zǎodiǎn lái.",
        wordChips = listOf("早点:zǎodiǎn", "明天:míngtiān", "来。:lái.", "嗯，:Ǹg,", "会:huì", "我:wǒ"),
        correctAnswer = "嗯，,明天,我,会,早点,来。",
        audioToSpeak = "嗯，明天我会早点来。"
    )
)
