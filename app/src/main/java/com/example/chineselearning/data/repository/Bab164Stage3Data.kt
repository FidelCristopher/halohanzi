package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage3Part1Exercises = listOf(
    Exercise(
        id = "u164_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我实现了梦想。",
        targetPinyin = "Wǒ shíxiàn le mèngxiǎng.",
        targetTranslation = "Saya sudah mewujudkan impian.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("梦想。:mèngxiǎng.", "我:Wǒ", "了:le", "实现:shíxiàn"),
        correctAnswer = "我,实现,了,梦想。",
        audioToSpeak = "我实现了梦想。"
    ),
    Exercise(
        id = "u164_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们达成了一致。",
        targetPinyin = "Wǒmen dáchéng le yízhì.",
        targetTranslation = "Kami telah mencapai kesepakatan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("达成:dáchéng", "了:le", "我们:Wǒmen", "一致。:yízhì."),
        correctAnswer = "我们,达成,了,一致。",
        audioToSpeak = "我们达成了一致。"
    ),
    Exercise(
        id = "u164_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我实现了梦想。",
        targetPinyin = "Wǒ shíxiàn le mèngxiǎng.",
        targetTranslation = "Saya sudah mewujudkan impian.",
        sentenceWithBlank = "____ 实现 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "梦想。:mèngxiǎng.", "了:le", "实现:shíxiàn"),
        correctAnswer = "我,梦想。",
        audioToSpeak = "我实现了梦想。"
    ),
    Exercise(
        id = "u164_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们达成了一致。",
        targetPinyin = "Wǒmen dáchéng le yízhì.",
        targetTranslation = "Kami telah mencapai kesepakatan.",
        sentenceWithBlank = "____ 达成 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "一致。:yízhì.", "达成:dáchéng", "了:le"),
        correctAnswer = "我们,一致。",
        audioToSpeak = "我们达成了一致。"
    ),
    Exercise(
        id = "u164_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实现",
        targetPinyin = "shíxiàn",
        targetTranslation = "Mewujudkan",
        correctAnswer = "Mewujudkan",
        audioToSpeak = "实现",
        pictureOptions = listOf(
            PictureOption("u164_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u164_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u164_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u164_s3_p1_opt1_1", "Mewujudkan", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u164_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现实",
        targetPinyin = "xiànshí",
        targetTranslation = "Kenyataan / realistis",
        correctAnswer = "Kenyataan / realistis",
        audioToSpeak = "现实",
        pictureOptions = listOf(
            PictureOption("u164_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u164_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u164_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u164_s3_p1_opt2_1", "Kenyataan / realistis", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u164_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "达成",
        targetPinyin = "dáchéng",
        targetTranslation = "Mencapai kesepakatan",
        correctAnswer = "Mencapai kesepakatan",
        audioToSpeak = "达成",
        pictureOptions = listOf(
            PictureOption("u164_s3_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u164_s3_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u164_s3_p1_q3_pc1_opt3", "Mencapai kesepakatan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s3_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u164_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s3_p1_m3_1", "实现", "shíxiàn", "Mewujudkan"),
            MatchPairItem("u164_s3_p1_m3_2", "现实", "xiànshí", "Kenyataan / realistis"),
            MatchPairItem("u164_s3_p1_m3_3", "达成", "dáchéng", "Mencapai kesepakatan")
        )
    ),

    Exercise(
        id = "u164_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mewujudkan",
        sentenceWithBlank = "实现 (________)",
        targetHanzi = "实现",
        targetPinyin = "shíxiàn",
        correctAnswer = "shixian",
        keyboardKeys = listOf("s", "h", "i", "x", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "实现"
    ),

    Exercise(
        id = "u164_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kenyataan / realistis",
        sentenceWithBlank = "现实 (________)",
        targetHanzi = "现实",
        targetPinyin = "xiànshí",
        correctAnswer = "xianshi",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "现实"
    ),

    Exercise(
        id = "u164_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 实现 了 梦想。",
        targetPinyin = "Wǒ shíxiàn le mèngxiǎng.",
        targetTranslation = "Saya sudah mewujudkan impian.",
        correctAnswer = "Saya sudah mewujudkan impian.",
        audioToSpeak = "我实现了梦想。",
        options = listOf(
            "Saya sudah mewujudkan impian.",
            "Semua orang harus melaksanakan sesuai rencana.",
            "Kami telah mencapai kesepakatan.",
            "Pemikiran ini sangat realistis."
        )
    ),

    Exercise(
        id = "u164_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 达成 了 一致。",
        targetPinyin = "Wǒmen dáchéng le yízhì.",
        targetTranslation = "Kami telah mencapai kesepakatan.",
        correctAnswer = "Kami telah mencapai kesepakatan.",
        illustrationRes = 0,
        audioToSpeak = "我们达成了一致。",
        options = listOf(
            "Kami telah mencapai kesepakatan.",
            "Kemajuanmu sangat besar.",
            "Efisiensi kerjanya sangat tinggi.",
            "Metode ini selain sederhana juga sangat efisien."
        )
    ),

    Exercise(
        id = "u164_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mewujudkan impian.",
        targetHanzi = "我 实现 了 梦想。",
        targetPinyin = "Wǒ shíxiàn le mèngxiǎng.",
        wordChips = listOf("梦想。:mèngxiǎng.", "我:Wǒ", "了:le", "实现:shíxiàn"),
        correctAnswer = "我,实现,了,梦想。",
        illustrationRes = 0,
        audioToSpeak = "我实现了梦想。"
    ),

    Exercise(
        id = "u164_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami telah mencapai kesepakatan.",
        targetHanzi = "我们 达成 了 一致。",
        targetPinyin = "Wǒmen dáchéng le yízhì.",
        wordChips = listOf("达成:dáchéng", "了:le", "我们:Wǒmen", "一致。:yízhì."),
        correctAnswer = "我们,达成,了,一致。",
        audioToSpeak = "我们达成了一致。"
    )
)

val bab164Stage3Part2Exercises = listOf(
    Exercise(
        id = "u164_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现实",
        targetPinyin = "xiànshí",
        targetTranslation = "Kenyataan / realistis",
        correctAnswer = "Kenyataan / realistis",
        audioToSpeak = "现实",
        pictureOptions = listOf(
            PictureOption("u164_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u164_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u164_s3_p2_opt1_1", "Kenyataan / realistis", "", R.drawable.art_body_face, true),
            PictureOption("u164_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u164_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "达成",
        targetPinyin = "dáchéng",
        targetTranslation = "Mencapai kesepakatan",
        correctAnswer = "Mencapai kesepakatan",
        audioToSpeak = "达成",
        pictureOptions = listOf(
            PictureOption("u164_s3_p2_opt2_1", "Mencapai kesepakatan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u164_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u164_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u164_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实现",
        targetPinyin = "shíxiàn",
        targetTranslation = "Mewujudkan",
        correctAnswer = "Mewujudkan",
        audioToSpeak = "实现",
        pictureOptions = listOf(
            PictureOption("u164_s3_p2_q3_pc1_opt4", "Mewujudkan", "", R.drawable.art_etq_gift, true),
            PictureOption("u164_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u164_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u164_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u164_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s3_p2_m3_1", "实现", "shíxiàn", "Mewujudkan"),
            MatchPairItem("u164_s3_p2_m3_2", "现实", "xiànshí", "Kenyataan / realistis"),
            MatchPairItem("u164_s3_p2_m3_3", "达成", "dáchéng", "Mencapai kesepakatan")
        )
    ),

    Exercise(
        id = "u164_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kenyataan / realistis",
        sentenceWithBlank = "现实 (________)",
        targetHanzi = "现实",
        targetPinyin = "xiànshí",
        correctAnswer = "xianshi",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "现实"
    ),

    Exercise(
        id = "u164_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencapai kesepakatan",
        sentenceWithBlank = "达成 (________)",
        targetHanzi = "达成",
        targetPinyin = "dáchéng",
        correctAnswer = "dacheng",
        keyboardKeys = listOf("d", "a", "c", "h", "e", "n", "g", "i", "o", "u", "s", "t"),
        audioToSpeak = "达成"
    ),

    Exercise(
        id = "u164_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 想法 非常 现实。",
        targetPinyin = "Zhège xiǎngfǎ fēicháng xiànshí.",
        targetTranslation = "Pemikiran ini sangat realistis.",
        correctAnswer = "Pemikiran ini sangat realistis.",
        audioToSpeak = "这个想法非常现实。",
        options = listOf(
            "Pemikiran ini sangat realistis.",
            "Saya sudah mewujudkan impian.",
            "Kami telah mencapai kesepakatan.",
            "Asal berusaha pasti bisa mewujudkan target."
        )
    ),

    Exercise(
        id = "u164_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 努力 就 能 实现 目标。",
        targetPinyin = "Zhǐyào nǔlì jiù néng shíxiàn mùbiāo.",
        targetTranslation = "Asal berusaha pasti bisa mewujudkan target.",
        correctAnswer = "Asal berusaha pasti bisa mewujudkan target.",
        illustrationRes = 0,
        audioToSpeak = "只要努力就能实现目标。",
        options = listOf(
            "Asal berusaha pasti bisa mewujudkan target.",
            "Efisiensi kerjanya sangat tinggi.",
            "Metode ini selain sederhana juga sangat efisien.",
            "Kita harus meningkatkan efisiensi belajar setiap hari."
        )
    ),

    Exercise(
        id = "u164_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemikiran ini sangat realistis.",
        targetHanzi = "这个 想法 非常 现实。",
        targetPinyin = "Zhège xiǎngfǎ fēicháng xiànshí.",
        wordChips = listOf("想法:xiǎngfǎ", "这个:Zhège", "非常:fēicháng", "现实。:xiànshí."),
        correctAnswer = "这个,想法,非常,现实。",
        illustrationRes = 0,
        audioToSpeak = "这个想法非常现实。"
    ),

    Exercise(
        id = "u164_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asal berusaha pasti bisa mewujudkan target.",
        targetHanzi = "只要 努力 就 能 实现 目标。",
        targetPinyin = "Zhǐyào nǔlì jiù néng shíxiàn mùbiāo.",
        wordChips = listOf("实现:shíxiàn", "能:néng", "就:jiù", "努力:nǔlì", "只要:Zhǐyào", "目标。:mùbiāo."),
        correctAnswer = "只要,努力,就,能,实现,目标。",
        audioToSpeak = "只要努力就能实现目标。"
    )
)
