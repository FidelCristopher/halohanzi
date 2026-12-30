package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage6Part1Exercises = listOf(
    Exercise(
        id = "u154_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别跑，我追不上！",
        targetPinyin = "Bié pǎo, wǒ zhuī búshàng!",
        targetTranslation = "Jangan lari, saya tidak terkejar!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("跑，:pǎo,", "别:Bié", "我:wǒ", "不上！:búshàng!", "追:zhuī"),
        correctAnswer = "别,跑，,我,追,不上！",
        audioToSpeak = "别跑，我追不上！"
    ),
    Exercise(
        id = "u154_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们队伍很团结。",
        targetPinyin = "Wǒmen duìwu hěn tuánjié.",
        targetTranslation = "Tim kami sangat kompak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("队伍:duìwu", "我们:Wǒmen", "团结。:tuánjié.", "很:hěn"),
        correctAnswer = "我们,队伍,很,团结。",
        audioToSpeak = "我们队伍很团结。"
    ),
    Exercise(
        id = "u154_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别跑，我追不上！",
        targetPinyin = "Bié pǎo, wǒ zhuī búshàng!",
        targetTranslation = "Jangan lari, saya tidak terkejar!",
        sentenceWithBlank = "____ 跑， 我 追 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "不上！:búshàng!", "跑，:pǎo,", "我:wǒ"),
        correctAnswer = "别,不上！",
        audioToSpeak = "别跑，我追不上！"
    ),
    Exercise(
        id = "u154_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们队伍很团结。",
        targetPinyin = "Wǒmen duìwu hěn tuánjié.",
        targetTranslation = "Tim kami sangat kompak.",
        sentenceWithBlank = "____ 队伍 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "团结。:tuánjié.", "队伍:duìwu", "很:hěn"),
        correctAnswer = "我们,团结。",
        audioToSpeak = "我们队伍很团结。"
    ),
    Exercise(
        id = "u154_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "追",
        targetPinyin = "zhuī",
        targetTranslation = "Mengejar",
        correctAnswer = "Mengejar",
        audioToSpeak = "追",
        pictureOptions = listOf(
            PictureOption("u154_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u154_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u154_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u154_s6_p1_opt1_1", "Mengejar", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u154_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "追求",
        targetPinyin = "zhuīqiú",
        targetTranslation = "Mengupayakan / mengejar",
        correctAnswer = "Mengupayakan / mengejar",
        audioToSpeak = "追求",
        pictureOptions = listOf(
            PictureOption("u154_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u154_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u154_s6_p1_opt2_1", "Mengupayakan / mengejar", "", R.drawable.art_eval_trophy, true),
            PictureOption("u154_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u154_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队伍",
        targetPinyin = "duìwu",
        targetTranslation = "Tim / barisan",
        correctAnswer = "Tim / barisan",
        audioToSpeak = "队伍",
        pictureOptions = listOf(
            PictureOption("u154_s6_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u154_s6_p1_q3_pc1_opt3", "Tim / barisan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u154_s6_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u154_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u154_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s6_p1_m3_1", "追", "zhuī", "Mengejar"),
            MatchPairItem("u154_s6_p1_m3_2", "追求", "zhuīqiú", "Mengupayakan / mengejar"),
            MatchPairItem("u154_s6_p1_m3_3", "队伍", "duìwu", "Tim / barisan")
        )
    ),

    Exercise(
        id = "u154_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengejar",
        sentenceWithBlank = "追 (________)",
        targetHanzi = "追",
        targetPinyin = "zhuī",
        correctAnswer = "zhui",
        keyboardKeys = listOf("z", "h", "u", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "追"
    ),

    Exercise(
        id = "u154_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengupayakan / mengejar",
        sentenceWithBlank = "追求 (________)",
        targetHanzi = "追求",
        targetPinyin = "zhuīqiú",
        correctAnswer = "zhuiqiu",
        keyboardKeys = listOf("z", "h", "u", "i", "q", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "追求"
    ),

    Exercise(
        id = "u154_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 跑， 我 追 不上！",
        targetPinyin = "Bié pǎo, wǒ zhuī búshàng!",
        targetTranslation = "Jangan lari, saya tidak terkejar!",
        correctAnswer = "Jangan lari, saya tidak terkejar!",
        audioToSpeak = "别跑，我追不上！",
        options = listOf(
            "Jangan lari, saya tidak terkejar!",
            "Dia memecahkan rekor dunia.",
            "Kualitas produk pabrik ini sangat baik.",
            "Dia adalah seorang atlet yang unggul."
        )
    ),

    Exercise(
        id = "u154_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 队伍 很 团结。",
        targetPinyin = "Wǒmen duìwu hěn tuánjié.",
        targetTranslation = "Tim kami sangat kompak.",
        correctAnswer = "Tim kami sangat kompak.",
        illustrationRes = 0,
        audioToSpeak = "我们队伍很团结。",
        options = listOf(
            "Tim kami sangat kompak.",
            "Jangan lari, saya tidak terkejar!",
            "Setiap orang berhak mengejar kebahagiaan.",
            "Barisan antreannya sudah sangat panjang."
        )
    ),

    Exercise(
        id = "u154_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan lari, saya tidak terkejar!",
        targetHanzi = "别 跑， 我 追 不上！",
        targetPinyin = "Bié pǎo, wǒ zhuī búshàng!",
        wordChips = listOf("跑，:pǎo,", "别:Bié", "我:wǒ", "不上！:búshàng!", "追:zhuī"),
        correctAnswer = "别,跑，,我,追,不上！",
        illustrationRes = 0,
        audioToSpeak = "别跑，我追不上！"
    ),

    Exercise(
        id = "u154_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami sangat kompak.",
        targetHanzi = "我们 队伍 很 团结。",
        targetPinyin = "Wǒmen duìwu hěn tuánjié.",
        wordChips = listOf("队伍:duìwu", "我们:Wǒmen", "团结。:tuánjié.", "很:hěn"),
        correctAnswer = "我们,队伍,很,团结。",
        audioToSpeak = "我们队伍很团结。"
    )
)

val bab154Stage6Part2Exercises = listOf(
    Exercise(
        id = "u154_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "追求",
        targetPinyin = "zhuīqiú",
        targetTranslation = "Mengupayakan / mengejar",
        correctAnswer = "Mengupayakan / mengejar",
        audioToSpeak = "追求",
        pictureOptions = listOf(
            PictureOption("u154_s6_p2_opt1_1", "Mengupayakan / mengejar", "", R.drawable.art_etq_gift, true),
            PictureOption("u154_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u154_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u154_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u154_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队伍",
        targetPinyin = "duìwu",
        targetTranslation = "Tim / barisan",
        correctAnswer = "Tim / barisan",
        audioToSpeak = "队伍",
        pictureOptions = listOf(
            PictureOption("u154_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u154_s6_p2_opt2_1", "Tim / barisan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u154_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u154_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u154_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "追",
        targetPinyin = "zhuī",
        targetTranslation = "Mengejar",
        correctAnswer = "Mengejar",
        audioToSpeak = "追",
        pictureOptions = listOf(
            PictureOption("u154_s6_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u154_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u154_s6_p2_q3_pc1_opt3", "Mengejar", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u154_s6_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u154_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s6_p2_m3_1", "追", "zhuī", "Mengejar"),
            MatchPairItem("u154_s6_p2_m3_2", "追求", "zhuīqiú", "Mengupayakan / mengejar"),
            MatchPairItem("u154_s6_p2_m3_3", "队伍", "duìwu", "Tim / barisan")
        )
    ),

    Exercise(
        id = "u154_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengupayakan / mengejar",
        sentenceWithBlank = "追求 (________)",
        targetHanzi = "追求",
        targetPinyin = "zhuīqiú",
        correctAnswer = "zhuiqiu",
        keyboardKeys = listOf("z", "h", "u", "i", "q", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "追求"
    ),

    Exercise(
        id = "u154_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tim / barisan",
        sentenceWithBlank = "队伍 (________)",
        targetHanzi = "队伍",
        targetPinyin = "duìwu",
        correctAnswer = "duiwu",
        keyboardKeys = listOf("d", "u", "i", "w", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "队伍"
    ),

    Exercise(
        id = "u154_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个人 都有 追求 幸福 的 权利。",
        targetPinyin = "Měigèrén dōuyǒu zhuīqiú xìngfú de quánlì.",
        targetTranslation = "Setiap orang berhak mengejar kebahagiaan.",
        correctAnswer = "Setiap orang berhak mengejar kebahagiaan.",
        audioToSpeak = "每个人都有追求幸福的权利。",
        options = listOf(
            "Setiap orang berhak mengejar kebahagiaan.",
            "Kualitas produk pabrik ini sangat baik.",
            "Dia adalah seorang atlet yang unggul.",
            "Saya sudah mendapat sertifikat kelulusan."
        )
    ),

    Exercise(
        id = "u154_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "排队 的 队伍 已经 很长 了。",
        targetPinyin = "Páiduì de duìwu yǐjīng hěncháng le.",
        targetTranslation = "Barisan antreannya sudah sangat panjang.",
        correctAnswer = "Barisan antreannya sudah sangat panjang.",
        illustrationRes = 0,
        audioToSpeak = "排队的队伍已经很长了。",
        options = listOf(
            "Barisan antreannya sudah sangat panjang.",
            "Tim kami sangat kompak.",
            "Setiap orang berhak mengejar kebahagiaan.",
            "Permintaan pasar sangat besar."
        )
    ),

    Exercise(
        id = "u154_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang berhak mengejar kebahagiaan.",
        targetHanzi = "每个人 都有 追求 幸福 的 权利。",
        targetPinyin = "Měigèrén dōuyǒu zhuīqiú xìngfú de quánlì.",
        wordChips = listOf("追求:zhuīqiú", "权利。:quánlì.", "都有:dōuyǒu", "每个人:Měigèrén", "幸福:xìngfú", "的:de"),
        correctAnswer = "每个人,都有,追求,幸福,的,权利。",
        illustrationRes = 0,
        audioToSpeak = "每个人都有追求幸福的权利。"
    ),

    Exercise(
        id = "u154_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Barisan antreannya sudah sangat panjang.",
        targetHanzi = "排队 的 队伍 已经 很长 了。",
        targetPinyin = "Páiduì de duìwu yǐjīng hěncháng le.",
        wordChips = listOf("排队:Páiduì", "队伍:duìwu", "已经:yǐjīng", "了。:le.", "很长:hěncháng", "的:de"),
        correctAnswer = "排队,的,队伍,已经,很长,了。",
        audioToSpeak = "排队的队伍已经很长了。"
    )
)
