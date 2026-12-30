package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage3Part1Exercises = listOf(
    Exercise(
        id = "u59_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你很勇敢！",
        targetPinyin = "Nǐ hěn yǒnggǎn!",
        targetTranslation = "Kamu sangat berani!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("勇敢！:yǒnggǎn!", "你:Nǐ", "很:hěn"),
        correctAnswer = "你,很,勇敢！",
        audioToSpeak = "你很勇敢！"
    ),
    Exercise(
        id = "u59_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我敢一个人去。",
        targetPinyin = "Wǒ gǎn yígèrén qù.",
        targetTranslation = "Saya berani pergi sendirian.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "去。:qù.", "一个人:yígèrén", "敢:gǎn"),
        correctAnswer = "我,敢,一个人,去。",
        audioToSpeak = "我敢一个人去。"
    ),
    Exercise(
        id = "u59_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你很勇敢！",
        targetPinyin = "Nǐ hěn yǒnggǎn!",
        targetTranslation = "Kamu sangat berani!",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "勇敢！:yǒnggǎn!", "很:hěn", "我:Wǒ"),
        correctAnswer = "你,勇敢！",
        audioToSpeak = "你很勇敢！"
    ),
    Exercise(
        id = "u59_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我敢一个人去。",
        targetPinyin = "Wǒ gǎn yígèrén qù.",
        targetTranslation = "Saya berani pergi sendirian.",
        sentenceWithBlank = "____ 敢 一个人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "去。:qù.", "一个人:yígèrén", "敢:gǎn"),
        correctAnswer = "我,去。",
        audioToSpeak = "我敢一个人去。"
    ),
    Exercise(
        id = "u59_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敢",
        targetPinyin = "gǎn",
        targetTranslation = "Berani",
        correctAnswer = "Berani",
        audioToSpeak = "敢",
        pictureOptions = listOf(
            PictureOption("u59_s3_p1_opt1_1", "Berani", "", R.drawable.art_sport_fitness, true),
            PictureOption("u59_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u59_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u59_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u59_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勇敢",
        targetPinyin = "yǒnggǎn",
        targetTranslation = "Berani / gagah",
        correctAnswer = "Berani / gagah",
        audioToSpeak = "勇敢",
        pictureOptions = listOf(
            PictureOption("u59_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u59_s3_p1_opt2_1", "Berani / gagah", "", R.drawable.art_sport_fitness, true),
            PictureOption("u59_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u59_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u59_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自信",
        targetPinyin = "zìxìn",
        targetTranslation = "Percaya diri",
        correctAnswer = "Percaya diri",
        audioToSpeak = "自信",
        pictureOptions = listOf(
            PictureOption("u59_s3_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u59_s3_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u59_s3_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u59_s3_p1_q3_pc1_opt1", "Percaya diri", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u59_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s3_p1_m3_1", "敢", "gǎn", "Berani"),
            MatchPairItem("u59_s3_p1_m3_2", "勇敢", "yǒnggǎn", "Berani / gagah"),
            MatchPairItem("u59_s3_p1_m3_3", "自信", "zìxìn", "Percaya diri")
        )
    ),

    Exercise(
        id = "u59_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berani",
        sentenceWithBlank = "敢 (________)",
        targetHanzi = "敢",
        targetPinyin = "gǎn",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "敢"
    ),

    Exercise(
        id = "u59_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berani / gagah",
        sentenceWithBlank = "勇敢 (________)",
        targetHanzi = "勇敢",
        targetPinyin = "yǒnggǎn",
        correctAnswer = "yonggan",
        keyboardKeys = listOf("y", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "勇敢"
    ),

    Exercise(
        id = "u59_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 很 勇敢！",
        targetPinyin = "Nǐ hěn yǒnggǎn!",
        targetTranslation = "Kamu sangat berani!",
        correctAnswer = "Kamu sangat berani!",
        audioToSpeak = "你很勇敢！",
        options = listOf(
            "Kamu sangat berani!",
            "Anak yang jujur disukai semua orang.",
            "Saya berani pergi sendirian.",
            "Dia sangat percaya diri saat berbicara."
        )
    ),

    Exercise(
        id = "u59_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 敢 一个人 去。",
        targetPinyin = "Wǒ gǎn yígèrén qù.",
        targetTranslation = "Saya berani pergi sendirian.",
        correctAnswer = "Saya berani pergi sendirian.",
        illustrationRes = 0,
        audioToSpeak = "我敢一个人去。",
        options = listOf(
            "Saya berani pergi sendirian.",
            "Tolong lihat dengan saksama.",
            "Guru sangat sabar.",
            "Dia selalu sangat teliti dalam bekerja."
        )
    ),

    Exercise(
        id = "u59_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu sangat berani!",
        targetHanzi = "你 很 勇敢！",
        targetPinyin = "Nǐ hěn yǒnggǎn!",
        wordChips = listOf("勇敢！:yǒnggǎn!", "你:Nǐ", "很:hěn"),
        correctAnswer = "你,很,勇敢！",
        illustrationRes = 0,
        audioToSpeak = "你很勇敢！"
    ),

    Exercise(
        id = "u59_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berani pergi sendirian.",
        targetHanzi = "我 敢 一个人 去。",
        targetPinyin = "Wǒ gǎn yígèrén qù.",
        wordChips = listOf("我:Wǒ", "去。:qù.", "一个人:yígèrén", "敢:gǎn"),
        correctAnswer = "我,敢,一个人,去。",
        audioToSpeak = "我敢一个人去。"
    )
)

val bab59Stage3Part2Exercises = listOf(
    Exercise(
        id = "u59_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勇敢",
        targetPinyin = "yǒnggǎn",
        targetTranslation = "Berani / gagah",
        correctAnswer = "Berani / gagah",
        audioToSpeak = "勇敢",
        pictureOptions = listOf(
            PictureOption("u59_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u59_s3_p2_opt1_1", "Berani / gagah", "", R.drawable.art_sport_fitness, true),
            PictureOption("u59_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u59_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u59_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自信",
        targetPinyin = "zìxìn",
        targetTranslation = "Percaya diri",
        correctAnswer = "Percaya diri",
        audioToSpeak = "自信",
        pictureOptions = listOf(
            PictureOption("u59_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u59_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u59_s3_p2_opt2_1", "Percaya diri", "", R.drawable.art_rel_care, true),
            PictureOption("u59_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u59_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敢",
        targetPinyin = "gǎn",
        targetTranslation = "Berani",
        correctAnswer = "Berani",
        audioToSpeak = "敢",
        pictureOptions = listOf(
            PictureOption("u59_s3_p2_q3_pc1_opt2", "Berani", "", R.drawable.art_sport_fitness, true),
            PictureOption("u59_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u59_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u59_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u59_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s3_p2_m3_1", "敢", "gǎn", "Berani"),
            MatchPairItem("u59_s3_p2_m3_2", "勇敢", "yǒnggǎn", "Berani / gagah"),
            MatchPairItem("u59_s3_p2_m3_3", "自信", "zìxìn", "Percaya diri")
        )
    ),

    Exercise(
        id = "u59_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berani / gagah",
        sentenceWithBlank = "勇敢 (________)",
        targetHanzi = "勇敢",
        targetPinyin = "yǒnggǎn",
        correctAnswer = "yonggan",
        keyboardKeys = listOf("y", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "勇敢"
    ),

    Exercise(
        id = "u59_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Percaya diri",
        sentenceWithBlank = "自信 (________)",
        targetHanzi = "自信",
        targetPinyin = "zìxìn",
        correctAnswer = "zixin",
        keyboardKeys = listOf("z", "i", "x", "n", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "自信"
    ),

    Exercise(
        id = "u59_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 说话 的 时候 非常 自信。",
        targetPinyin = "Tā shuōhuà de shíhou fēicháng zìxìn.",
        targetTranslation = "Dia sangat percaya diri saat berbicara.",
        correctAnswer = "Dia sangat percaya diri saat berbicara.",
        audioToSpeak = "她说话的时候非常自信。",
        options = listOf(
            "Dia sangat percaya diri saat berbicara.",
            "Kamu sangat berani!",
            "Saya berani pergi sendirian.",
            "Orang yang berani tidak takut kesulitan."
        )
    ),

    Exercise(
        id = "u59_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "勇敢 的 人 不 怕 困难。",
        targetPinyin = "Yǒnggǎn de rén bú pà kùnnan.",
        targetTranslation = "Orang yang berani tidak takut kesulitan.",
        correctAnswer = "Orang yang berani tidak takut kesulitan.",
        illustrationRes = 0,
        audioToSpeak = "勇敢的人不怕困难。",
        options = listOf(
            "Orang yang berani tidak takut kesulitan.",
            "Guru sangat sabar.",
            "Dia selalu sangat teliti dalam bekerja.",
            "Ayah dengan sabar mengajari saya menulis Hanzi."
        )
    ),

    Exercise(
        id = "u59_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat percaya diri saat berbicara.",
        targetHanzi = "她 说话 的 时候 非常 自信。",
        targetPinyin = "Tā shuōhuà de shíhou fēicháng zìxìn.",
        wordChips = listOf("说话:shuōhuà", "的:de", "自信。:zìxìn.", "她:Tā", "时候:shíhou", "非常:fēicháng"),
        correctAnswer = "她,说话,的,时候,非常,自信。",
        illustrationRes = 0,
        audioToSpeak = "她说话的时候非常自信。"
    ),

    Exercise(
        id = "u59_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang yang berani tidak takut kesulitan.",
        targetHanzi = "勇敢 的 人 不 怕 困难。",
        targetPinyin = "Yǒnggǎn de rén bú pà kùnnan.",
        wordChips = listOf("不:bú", "的:de", "怕:pà", "困难。:kùnnan.", "人:rén", "勇敢:Yǒnggǎn"),
        correctAnswer = "勇敢,的,人,不,怕,困难。",
        audioToSpeak = "勇敢的人不怕困难。"
    )
)
