package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab109Stage1Part1Exercises = listOf(
    Exercise(
        id = "u109_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请大胆地说。",
        targetPinyin = "Qǐng dàdǎn de shuō.",
        targetTranslation = "Silakan bicara dengan berani.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("说。:shuō.", "地:de", "大胆:dàdǎn", "请:Qǐng"),
        correctAnswer = "请,大胆,地,说。",
        audioToSpeak = "请大胆地说。"
    ),
    Exercise(
        id = "u109_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很有勇气。",
        targetPinyin = "Tā hěn yǒu yǒngqì.",
        targetTranslation = "Dia punya banyak keberanian.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "他:Tā", "勇气。:yǒngqì.", "有:yǒu"),
        correctAnswer = "他,很,有,勇气。",
        audioToSpeak = "他很有勇气。"
    ),
    Exercise(
        id = "u109_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请大胆地说。",
        targetPinyin = "Qǐng dàdǎn de shuō.",
        targetTranslation = "Silakan bicara dengan berani.",
        sentenceWithBlank = "____ 大胆 地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "说。:shuō.", "地:de", "大胆:dàdǎn"),
        correctAnswer = "请,说。",
        audioToSpeak = "请大胆地说。"
    ),
    Exercise(
        id = "u109_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很有勇气。",
        targetPinyin = "Tā hěn yǒu yǒngqì.",
        targetTranslation = "Dia punya banyak keberanian.",
        sentenceWithBlank = "____ 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "勇气。:yǒngqì.", "很:hěn", "有:yǒu"),
        correctAnswer = "他,勇气。",
        audioToSpeak = "他很有勇气。"
    ),
    Exercise(
        id = "u109_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大胆",
        targetPinyin = "dàdǎn",
        targetTranslation = "Berani / tegas",
        correctAnswer = "Berani / tegas",
        audioToSpeak = "大胆",
        pictureOptions = listOf(
            PictureOption("u109_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u109_s1_p1_opt1_1", "Berani / tegas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u109_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u109_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u109_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敢于",
        targetPinyin = "gǎnyú",
        targetTranslation = "Berani untuk",
        correctAnswer = "Berani untuk",
        audioToSpeak = "敢于",
        pictureOptions = listOf(
            PictureOption("u109_s1_p1_opt2_1", "Berani untuk", "", R.drawable.art_sport_fitness, true),
            PictureOption("u109_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u109_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u109_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u109_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勇气",
        targetPinyin = "yǒngqì",
        targetTranslation = "Keberanian",
        correctAnswer = "Keberanian",
        audioToSpeak = "勇气",
        pictureOptions = listOf(
            PictureOption("u109_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u109_s1_p1_q3_pc1_opt4", "Keberanian", "", R.drawable.art_sport_fitness, true),
            PictureOption("u109_s1_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u109_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u109_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s1_p1_m3_1", "大胆", "dàdǎn", "Berani / tegas"),
            MatchPairItem("u109_s1_p1_m3_2", "敢于", "gǎnyú", "Berani untuk"),
            MatchPairItem("u109_s1_p1_m3_3", "勇气", "yǒngqì", "Keberanian")
        )
    ),

    Exercise(
        id = "u109_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berani / tegas",
        sentenceWithBlank = "大胆 (________)",
        targetHanzi = "大胆",
        targetPinyin = "dàdǎn",
        correctAnswer = "dadan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "大胆"
    ),

    Exercise(
        id = "u109_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berani untuk",
        sentenceWithBlank = "敢于 (________)",
        targetHanzi = "敢于",
        targetPinyin = "gǎnyú",
        correctAnswer = "ganyu",
        keyboardKeys = listOf("g", "a", "n", "y", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "敢于"
    ),

    Exercise(
        id = "u109_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大胆 地 说。",
        targetPinyin = "Qǐng dàdǎn de shuō.",
        targetTranslation = "Silakan bicara dengan berani.",
        correctAnswer = "Silakan bicara dengan berani.",
        audioToSpeak = "请大胆地说。",
        options = listOf(
            "Silakan bicara dengan berani.",
            "Nenek sangat baik hati.",
            "Guru berbicara dengan sangat ramah.",
            "Dia adalah orang yang baik hati dan tulus."
        )
    ),

    Exercise(
        id = "u109_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 很 有 勇气。",
        targetPinyin = "Tā hěn yǒu yǒngqì.",
        targetTranslation = "Dia punya banyak keberanian.",
        correctAnswer = "Dia punya banyak keberanian.",
        illustrationRes = 0,
        audioToSpeak = "他很有勇气。",
        options = listOf(
            "Dia punya banyak keberanian.",
            "Dia adalah orang yang baik hati dan tulus.",
            "Senyuman bibi membuat orang merasa hangat.",
            "Dia belajar dengan sangat rendah hati."
        )
    ),

    Exercise(
        id = "u109_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan bicara dengan berani.",
        targetHanzi = "请 大胆 地 说。",
        targetPinyin = "Qǐng dàdǎn de shuō.",
        wordChips = listOf("说。:shuō.", "地:de", "大胆:dàdǎn", "请:Qǐng"),
        correctAnswer = "请,大胆,地,说。",
        illustrationRes = 0,
        audioToSpeak = "请大胆地说。"
    ),

    Exercise(
        id = "u109_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia punya banyak keberanian.",
        targetHanzi = "他 很 有 勇气。",
        targetPinyin = "Tā hěn yǒu yǒngqì.",
        wordChips = listOf("很:hěn", "他:Tā", "勇气。:yǒngqì.", "有:yǒu"),
        correctAnswer = "他,很,有,勇气。",
        audioToSpeak = "他很有勇气。"
    )
)

val bab109Stage1Part2Exercises = listOf(
    Exercise(
        id = "u109_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敢于",
        targetPinyin = "gǎnyú",
        targetTranslation = "Berani untuk",
        correctAnswer = "Berani untuk",
        audioToSpeak = "敢于",
        pictureOptions = listOf(
            PictureOption("u109_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u109_s1_p2_opt1_1", "Berani untuk", "", R.drawable.art_sport_fitness, true),
            PictureOption("u109_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u109_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u109_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勇气",
        targetPinyin = "yǒngqì",
        targetTranslation = "Keberanian",
        correctAnswer = "Keberanian",
        audioToSpeak = "勇气",
        pictureOptions = listOf(
            PictureOption("u109_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u109_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u109_s1_p2_opt2_1", "Keberanian", "", R.drawable.art_sport_fitness, true),
            PictureOption("u109_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u109_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大胆",
        targetPinyin = "dàdǎn",
        targetTranslation = "Berani / tegas",
        correctAnswer = "Berani / tegas",
        audioToSpeak = "大胆",
        pictureOptions = listOf(
            PictureOption("u109_s1_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u109_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u109_s1_p2_q3_pc1_opt4", "Berani / tegas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u109_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u109_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s1_p2_m3_1", "大胆", "dàdǎn", "Berani / tegas"),
            MatchPairItem("u109_s1_p2_m3_2", "敢于", "gǎnyú", "Berani untuk"),
            MatchPairItem("u109_s1_p2_m3_3", "勇气", "yǒngqì", "Keberanian")
        )
    ),

    Exercise(
        id = "u109_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berani untuk",
        sentenceWithBlank = "敢于 (________)",
        targetHanzi = "敢于",
        targetPinyin = "gǎnyú",
        correctAnswer = "ganyu",
        keyboardKeys = listOf("g", "a", "n", "y", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "敢于"
    ),

    Exercise(
        id = "u109_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keberanian",
        sentenceWithBlank = "勇气 (________)",
        targetHanzi = "勇气",
        targetPinyin = "yǒngqì",
        correctAnswer = "yongqi",
        keyboardKeys = listOf("y", "o", "n", "g", "q", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "勇气"
    ),

    Exercise(
        id = "u109_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 敢于 面对 各种 困难。",
        targetPinyin = "Wǒmen yào gǎnyú miànduì gèzhǒng kùnnan.",
        targetTranslation = "Kita harus berani menghadapi berbagai kesulitan.",
        correctAnswer = "Kita harus berani menghadapi berbagai kesulitan.",
        audioToSpeak = "我们要敢于面对各种困难。",
        options = listOf(
            "Kita harus berani menghadapi berbagai kesulitan.",
            "Guru berbicara dengan sangat ramah.",
            "Dia adalah orang yang baik hati dan tulus.",
            "Senyuman bibi membuat orang merasa hangat."
        )
    ),

    Exercise(
        id = "u109_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学习 语言 需要 很大 的 勇气。",
        targetPinyin = "Xuéxí yǔyán xūyào hěndà de yǒngqì.",
        targetTranslation = "Belajar bahasa membutuhkan keberanian yang besar.",
        correctAnswer = "Belajar bahasa membutuhkan keberanian yang besar.",
        illustrationRes = 0,
        audioToSpeak = "学习语言需要很大的勇气。",
        options = listOf(
            "Belajar bahasa membutuhkan keberanian yang besar.",
            "Senyuman bibi membuat orang merasa hangat.",
            "Dia belajar dengan sangat rendah hati.",
            "Ayah sangat berhati-hati dalam bekerja."
        )
    ),

    Exercise(
        id = "u109_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus berani menghadapi berbagai kesulitan.",
        targetHanzi = "我们 要 敢于 面对 各种 困难。",
        targetPinyin = "Wǒmen yào gǎnyú miànduì gèzhǒng kùnnan.",
        wordChips = listOf("各种:gèzhǒng", "我们:Wǒmen", "要:yào", "敢于:gǎnyú", "困难。:kùnnan.", "面对:miànduì"),
        correctAnswer = "我们,要,敢于,面对,各种,困难。",
        illustrationRes = 0,
        audioToSpeak = "我们要敢于面对各种困难。"
    ),

    Exercise(
        id = "u109_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar bahasa membutuhkan keberanian yang besar.",
        targetHanzi = "学习 语言 需要 很大 的 勇气。",
        targetPinyin = "Xuéxí yǔyán xūyào hěndà de yǒngqì.",
        wordChips = listOf("的:de", "学习:Xuéxí", "需要:xūyào", "语言:yǔyán", "很大:hěndà", "勇气。:yǒngqì."),
        correctAnswer = "学习,语言,需要,很大,的,勇气。",
        audioToSpeak = "学习语言需要很大的勇气。"
    )
)
