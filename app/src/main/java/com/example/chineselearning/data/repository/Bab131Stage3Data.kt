package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab131Stage3Part1Exercises = listOf(
    Exercise(
        id = "u131_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天你真精神。",
        targetPinyin = "Jīntiān nǐ zhēn jīngshen.",
        targetTranslation = "Hari ini kamu tampak sangat bersemangat.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "精神。:jīngshen.", "今天:Jīntiān", "真:zhēn"),
        correctAnswer = "今天,你,真,精神。",
        audioToSpeak = "今天你真精神。"
    ),
    Exercise(
        id = "u131_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "团结就是力量。",
        targetPinyin = "Tuánjié jiùshì lìliàng.",
        targetTranslation = "Persatuan adalah kekuatan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("力量。:lìliàng.", "就是:jiùshì", "团结:Tuánjié"),
        correctAnswer = "团结,就是,力量。",
        audioToSpeak = "团结就是力量。"
    ),
    Exercise(
        id = "u131_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天你真精神。",
        targetPinyin = "Jīntiān nǐ zhēn jīngshen.",
        targetTranslation = "Hari ini kamu tampak sangat bersemangat.",
        sentenceWithBlank = "____ 你 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "精神。:jīngshen.", "你:nǐ", "真:zhēn"),
        correctAnswer = "今天,精神。",
        audioToSpeak = "今天你真精神。"
    ),
    Exercise(
        id = "u131_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "团结就是力量。",
        targetPinyin = "Tuánjié jiùshì lìliàng.",
        targetTranslation = "Persatuan adalah kekuatan.",
        sentenceWithBlank = "____ 就是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("团结:Tuánjié", "力量。:lìliàng.", "就是:jiùshì", "你:nǐ"),
        correctAnswer = "团结,力量。",
        audioToSpeak = "团结就是力量。"
    ),
    Exercise(
        id = "u131_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精神",
        targetPinyin = "jīngshen",
        targetTranslation = "semangat, mental",
        correctAnswer = "semangat, mental",
        audioToSpeak = "精神",
        pictureOptions = listOf(
            PictureOption("u131_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u131_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u131_s3_p1_opt1_1", "semangat, mental", "", R.drawable.art_hobby_painting, true),
            PictureOption("u131_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u131_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力量",
        targetPinyin = "lìliàng",
        targetTranslation = "kekuatan",
        correctAnswer = "kekuatan",
        audioToSpeak = "力量",
        pictureOptions = listOf(
            PictureOption("u131_s3_p1_opt2_1", "kekuatan", "", R.drawable.art_body_height, true),
            PictureOption("u131_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u131_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u131_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u131_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实力",
        targetPinyin = "shílì",
        targetTranslation = "kemampuan, kekuatan",
        correctAnswer = "kemampuan, kekuatan",
        audioToSpeak = "实力",
        pictureOptions = listOf(
            PictureOption("u131_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u131_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u131_s3_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u131_s3_p1_q3_pc1_opt1", "kemampuan, kekuatan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u131_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s3_p1_m3_1", "精神", "jīngshen", "semangat, mental"),
            MatchPairItem("u131_s3_p1_m3_2", "力量", "lìliàng", "kekuatan"),
            MatchPairItem("u131_s3_p1_m3_3", "实力", "shílì", "kemampuan, kekuatan")
        )
    ),

    Exercise(
        id = "u131_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semangat, mental",
        sentenceWithBlank = "精神 (________)",
        targetHanzi = "精神",
        targetPinyin = "jīngshen",
        correctAnswer = "jingshen",
        keyboardKeys = listOf("j", "i", "n", "g", "s", "h", "e", "a", "o", "u", "t", "l"),
        audioToSpeak = "精神"
    ),

    Exercise(
        id = "u131_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekuatan",
        sentenceWithBlank = "力量 (________)",
        targetHanzi = "力量",
        targetPinyin = "lìliàng",
        correctAnswer = "liliang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "力量"
    ),

    Exercise(
        id = "u131_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 你 真 精神。",
        targetPinyin = "Jīntiān nǐ zhēn jīngshen.",
        targetTranslation = "Hari ini kamu tampak sangat bersemangat.",
        correctAnswer = "Hari ini kamu tampak sangat bersemangat.",
        audioToSpeak = "今天你真精神。",
        options = listOf(
            "Hari ini kamu tampak sangat bersemangat.",
            "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
            "Persatuan adalah kekuatan.",
            "Kemampuan keseluruhan tim bola ini sangat kuat."
        )
    ),

    Exercise(
        id = "u131_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "团结 就是 力量。",
        targetPinyin = "Tuánjié jiùshì lìliàng.",
        targetTranslation = "Persatuan adalah kekuatan.",
        correctAnswer = "Persatuan adalah kekuatan.",
        illustrationRes = 0,
        audioToSpeak = "团结就是力量。",
        options = listOf(
            "Persatuan adalah kekuatan.",
            "Performa saya belakangan sangat baik.",
            "Jangan terlalu memedulikan omongan orang.",
            "Kondisi tubuh nenek belakangan sangat stabil."
        )
    ),

    Exercise(
        id = "u131_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini kamu tampak sangat bersemangat.",
        targetHanzi = "今天 你 真 精神。",
        targetPinyin = "Jīntiān nǐ zhēn jīngshen.",
        wordChips = listOf("你:nǐ", "精神。:jīngshen.", "今天:Jīntiān", "真:zhēn"),
        correctAnswer = "今天,你,真,精神。",
        illustrationRes = 0,
        audioToSpeak = "今天你真精神。"
    ),

    Exercise(
        id = "u131_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persatuan adalah kekuatan.",
        targetHanzi = "团结 就是 力量。",
        targetPinyin = "Tuánjié jiùshì lìliàng.",
        wordChips = listOf("力量。:lìliàng.", "就是:jiùshì", "团结:Tuánjié"),
        correctAnswer = "团结,就是,力量。",
        audioToSpeak = "团结就是力量。"
    )
)

val bab131Stage3Part2Exercises = listOf(
    Exercise(
        id = "u131_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力量",
        targetPinyin = "lìliàng",
        targetTranslation = "kekuatan",
        correctAnswer = "kekuatan",
        audioToSpeak = "力量",
        pictureOptions = listOf(
            PictureOption("u131_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u131_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u131_s3_p2_opt1_1", "kekuatan", "", R.drawable.art_body_height, true),
            PictureOption("u131_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u131_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实力",
        targetPinyin = "shílì",
        targetTranslation = "kemampuan, kekuatan",
        correctAnswer = "kemampuan, kekuatan",
        audioToSpeak = "实力",
        pictureOptions = listOf(
            PictureOption("u131_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u131_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u131_s3_p2_opt2_1", "kemampuan, kekuatan", "", R.drawable.art_sport_running, true),
            PictureOption("u131_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u131_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精神",
        targetPinyin = "jīngshen",
        targetTranslation = "semangat, mental",
        correctAnswer = "semangat, mental",
        audioToSpeak = "精神",
        pictureOptions = listOf(
            PictureOption("u131_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u131_s3_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u131_s3_p2_q3_pc1_opt3", "semangat, mental", "", R.drawable.art_hobby_painting, true),
            PictureOption("u131_s3_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u131_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s3_p2_m3_1", "精神", "jīngshen", "semangat, mental"),
            MatchPairItem("u131_s3_p2_m3_2", "力量", "lìliàng", "kekuatan"),
            MatchPairItem("u131_s3_p2_m3_3", "实力", "shílì", "kemampuan, kekuatan")
        )
    ),

    Exercise(
        id = "u131_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekuatan",
        sentenceWithBlank = "力量 (________)",
        targetHanzi = "力量",
        targetPinyin = "lìliàng",
        correctAnswer = "liliang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "力量"
    ),

    Exercise(
        id = "u131_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemampuan, kekuatan",
        sentenceWithBlank = "实力 (________)",
        targetHanzi = "实力",
        targetPinyin = "shílì",
        correctAnswer = "shili",
        keyboardKeys = listOf("s", "h", "i", "l", "a", "e", "o", "u", "n", "g", "t", "m"),
        audioToSpeak = "实力"
    ),

    Exercise(
        id = "u131_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这支 球队的 整体 实力 很 强。",
        targetPinyin = "Zhèzhī qiúduìde zhěngtǐ shílì hěn qiáng.",
        targetTranslation = "Kemampuan keseluruhan tim bola ini sangat kuat.",
        correctAnswer = "Kemampuan keseluruhan tim bola ini sangat kuat.",
        audioToSpeak = "这支球队的整体实力很强。",
        options = listOf(
            "Kemampuan keseluruhan tim bola ini sangat kuat.",
            "Hari ini kamu tampak sangat bersemangat.",
            "Persatuan adalah kekuatan.",
            "Dukungan keluarga memberi saya kekuatan yang besar."
        )
    ),

    Exercise(
        id = "u131_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "家人的 支持 给 了我 很大 力量。",
        targetPinyin = "Jiārénde zhīchí gěi lewǒ hěndà lìliàng.",
        targetTranslation = "Dukungan keluarga memberi saya kekuatan yang besar.",
        correctAnswer = "Dukungan keluarga memberi saya kekuatan yang besar.",
        illustrationRes = 0,
        audioToSpeak = "家人的支持给了我很大力量。",
        options = listOf(
            "Dukungan keluarga memberi saya kekuatan yang besar.",
            "Jangan terlalu memedulikan omongan orang.",
            "Kondisi tubuh nenek belakangan sangat stabil.",
            "Dia sangat peduli pada perasaan keluarganya."
        )
    ),

    Exercise(
        id = "u131_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemampuan keseluruhan tim bola ini sangat kuat.",
        targetHanzi = "这支 球队的 整体 实力 很 强。",
        targetPinyin = "Zhèzhī qiúduìde zhěngtǐ shílì hěn qiáng.",
        wordChips = listOf("强。:qiáng.", "实力:shílì", "整体:zhěngtǐ", "这支:Zhèzhī", "很:hěn", "球队的:qiúduìde"),
        correctAnswer = "这支,球队的,整体,实力,很,强。",
        illustrationRes = 0,
        audioToSpeak = "这支球队的整体实力很强。"
    ),

    Exercise(
        id = "u131_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dukungan keluarga memberi saya kekuatan yang besar.",
        targetHanzi = "家人的 支持 给 了我 很大 力量。",
        targetPinyin = "Jiārénde zhīchí gěi lewǒ hěndà lìliàng.",
        wordChips = listOf("给:gěi", "了我:lewǒ", "家人的:Jiārénde", "很大:hěndà", "力量。:lìliàng.", "支持:zhīchí"),
        correctAnswer = "家人的,支持,给,了我,很大,力量。",
        audioToSpeak = "家人的支持给了我很大力量。"
    )
)
