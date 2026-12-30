package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage4Part1Exercises = listOf(
    Exercise(
        id = "u163_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢新的挑战。",
        targetPinyin = "Wǒ xǐhuan xīnde tiǎozhàn.",
        targetTranslation = "Saya suka tantangan baru.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "挑战。:tiǎozhàn.", "我:Wǒ", "新的:xīnde"),
        correctAnswer = "我,喜欢,新的,挑战。",
        audioToSpeak = "我喜欢新的挑战。"
    ),
    Exercise(
        id = "u163_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个计划有风险。",
        targetPinyin = "Zhège jìhuà yǒu fēngxiǎn.",
        targetTranslation = "Rencana ini memiliki risiko.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("计划:jìhuà", "这个:Zhège", "风险。:fēngxiǎn.", "有:yǒu"),
        correctAnswer = "这个,计划,有,风险。",
        audioToSpeak = "这个计划有风险。"
    ),
    Exercise(
        id = "u163_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢新的挑战。",
        targetPinyin = "Wǒ xǐhuan xīnde tiǎozhàn.",
        targetTranslation = "Saya suka tantangan baru.",
        sentenceWithBlank = "____ 喜欢 新的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "挑战。:tiǎozhàn.", "喜欢:xǐhuan", "新的:xīnde"),
        correctAnswer = "我,挑战。",
        audioToSpeak = "我喜欢新的挑战。"
    ),
    Exercise(
        id = "u163_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个计划有风险。",
        targetPinyin = "Zhège jìhuà yǒu fēngxiǎn.",
        targetTranslation = "Rencana ini memiliki risiko.",
        sentenceWithBlank = "____ 计划 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "风险。:fēngxiǎn.", "计划:jìhuà", "有:yǒu"),
        correctAnswer = "这个,风险。",
        audioToSpeak = "这个计划有风险。"
    ),
    Exercise(
        id = "u163_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑战",
        targetPinyin = "tiǎozhàn",
        targetTranslation = "Tantangan / menantang",
        correctAnswer = "Tantangan / menantang",
        audioToSpeak = "挑战",
        pictureOptions = listOf(
            PictureOption("u163_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u163_s4_p1_opt1_1", "Tantangan / menantang", "", R.drawable.art_gram_future, true),
            PictureOption("u163_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u163_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u163_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风险",
        targetPinyin = "fēngxiǎn",
        targetTranslation = "Risiko",
        correctAnswer = "Risiko",
        audioToSpeak = "风险",
        pictureOptions = listOf(
            PictureOption("u163_s4_p1_opt2_1", "Risiko", "", R.drawable.art_weather_sunny, true),
            PictureOption("u163_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u163_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u163_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u163_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "曾",
        targetPinyin = "céng",
        targetTranslation = "Pernah",
        correctAnswer = "Pernah",
        audioToSpeak = "曾",
        pictureOptions = listOf(
            PictureOption("u163_s4_p1_q3_pc1_opt4", "Pernah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u163_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u163_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u163_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u163_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s4_p1_m3_1", "挑战", "tiǎozhàn", "Tantangan / menantang"),
            MatchPairItem("u163_s4_p1_m3_2", "风险", "fēngxiǎn", "Risiko"),
            MatchPairItem("u163_s4_p1_m3_3", "曾", "céng", "Pernah")
        )
    ),

    Exercise(
        id = "u163_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tantangan / menantang",
        sentenceWithBlank = "挑战 (________)",
        targetHanzi = "挑战",
        targetPinyin = "tiǎozhàn",
        correctAnswer = "tiaozhan",
        keyboardKeys = listOf("t", "i", "a", "o", "z", "h", "n", "e", "u", "g", "s", "l"),
        audioToSpeak = "挑战"
    ),

    Exercise(
        id = "u163_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Risiko",
        sentenceWithBlank = "风险 (________)",
        targetHanzi = "风险",
        targetPinyin = "fēngxiǎn",
        correctAnswer = "fengxian",
        keyboardKeys = listOf("f", "e", "n", "g", "x", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "风险"
    ),

    Exercise(
        id = "u163_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 新的 挑战。",
        targetPinyin = "Wǒ xǐhuan xīnde tiǎozhàn.",
        targetTranslation = "Saya suka tantangan baru.",
        correctAnswer = "Saya suka tantangan baru.",
        audioToSpeak = "我喜欢新的挑战。",
        options = listOf(
            "Saya suka tantangan baru.",
            "Kami memiliki banyak keunggulan.",
            "Dua anak itu jangan berebut mainan.",
            "Bisa berbahasa Mandarin adalah keunggulan saya."
        )
    ),

    Exercise(
        id = "u163_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 计划 有 风险。",
        targetPinyin = "Zhège jìhuà yǒu fēngxiǎn.",
        targetTranslation = "Rencana ini memiliki risiko.",
        correctAnswer = "Rencana ini memiliki risiko.",
        illustrationRes = 0,
        audioToSpeak = "这个计划有风险。",
        options = listOf(
            "Rencana ini memiliki risiko.",
            "Pekerjaan baru membawa banyak tantangan bagi saya.",
            "Ayahnya adalah seorang pengusaha.",
            "Hari ini belanja ada potongan harga."
        )
    ),

    Exercise(
        id = "u163_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka tantangan baru.",
        targetHanzi = "我 喜欢 新的 挑战。",
        targetPinyin = "Wǒ xǐhuan xīnde tiǎozhàn.",
        wordChips = listOf("喜欢:xǐhuan", "挑战。:tiǎozhàn.", "我:Wǒ", "新的:xīnde"),
        correctAnswer = "我,喜欢,新的,挑战。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢新的挑战。"
    ),

    Exercise(
        id = "u163_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana ini memiliki risiko.",
        targetHanzi = "这个 计划 有 风险。",
        targetPinyin = "Zhège jìhuà yǒu fēngxiǎn.",
        wordChips = listOf("计划:jìhuà", "这个:Zhège", "风险。:fēngxiǎn.", "有:yǒu"),
        correctAnswer = "这个,计划,有,风险。",
        audioToSpeak = "这个计划有风险。"
    )
)

val bab163Stage4Part2Exercises = listOf(
    Exercise(
        id = "u163_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风险",
        targetPinyin = "fēngxiǎn",
        targetTranslation = "Risiko",
        correctAnswer = "Risiko",
        audioToSpeak = "风险",
        pictureOptions = listOf(
            PictureOption("u163_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u163_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u163_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u163_s4_p2_opt1_1", "Risiko", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u163_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "曾",
        targetPinyin = "céng",
        targetTranslation = "Pernah",
        correctAnswer = "Pernah",
        audioToSpeak = "曾",
        pictureOptions = listOf(
            PictureOption("u163_s4_p2_opt2_1", "Pernah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u163_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u163_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u163_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u163_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑战",
        targetPinyin = "tiǎozhàn",
        targetTranslation = "Tantangan / menantang",
        correctAnswer = "Tantangan / menantang",
        audioToSpeak = "挑战",
        pictureOptions = listOf(
            PictureOption("u163_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u163_s4_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u163_s4_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u163_s4_p2_q3_pc1_opt2", "Tantangan / menantang", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u163_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s4_p2_m3_1", "挑战", "tiǎozhàn", "Tantangan / menantang"),
            MatchPairItem("u163_s4_p2_m3_2", "风险", "fēngxiǎn", "Risiko"),
            MatchPairItem("u163_s4_p2_m3_3", "曾", "céng", "Pernah")
        )
    ),

    Exercise(
        id = "u163_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Risiko",
        sentenceWithBlank = "风险 (________)",
        targetHanzi = "风险",
        targetPinyin = "fēngxiǎn",
        correctAnswer = "fengxian",
        keyboardKeys = listOf("f", "e", "n", "g", "x", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "风险"
    ),

    Exercise(
        id = "u163_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pernah",
        sentenceWithBlank = "曾 (________)",
        targetHanzi = "曾",
        targetPinyin = "céng",
        correctAnswer = "ceng",
        keyboardKeys = listOf("c", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "曾"
    ),

    Exercise(
        id = "u163_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 曾 去 过 那座 城市。",
        targetPinyin = "Wǒ céng qù guo nàzuò chéngshì.",
        targetTranslation = "Saya pernah pergi ke kota itu.",
        correctAnswer = "Saya pernah pergi ke kota itu.",
        audioToSpeak = "我曾去过那座城市。",
        options = listOf(
            "Saya pernah pergi ke kota itu.",
            "Dua anak itu jangan berebut mainan.",
            "Bisa berbahasa Mandarin adalah keunggulan saya.",
            "Saya suka tantangan baru."
        )
    ),

    Exercise(
        id = "u163_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新工作 给 我带来 很 多 挑战。",
        targetPinyin = "Xīngōngzuò gěi wǒdàilái hěn duō tiǎozhàn.",
        targetTranslation = "Pekerjaan baru membawa banyak tantangan bagi saya.",
        correctAnswer = "Pekerjaan baru membawa banyak tantangan bagi saya.",
        illustrationRes = 0,
        audioToSpeak = "新工作给我带来很多挑战。",
        options = listOf(
            "Pekerjaan baru membawa banyak tantangan bagi saya.",
            "Ayahnya adalah seorang pengusaha.",
            "Hari ini belanja ada potongan harga.",
            "Mesin ini sangat praktis saat digunakan."
        )
    ),

    Exercise(
        id = "u163_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pernah pergi ke kota itu.",
        targetHanzi = "我 曾 去 过 那座 城市。",
        targetPinyin = "Wǒ céng qù guo nàzuò chéngshì.",
        wordChips = listOf("城市。:chéngshì.", "我:Wǒ", "过:guo", "去:qù", "那座:nàzuò", "曾:céng"),
        correctAnswer = "我,曾,去,过,那座,城市。",
        illustrationRes = 0,
        audioToSpeak = "我曾去过那座城市。"
    ),

    Exercise(
        id = "u163_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan baru membawa banyak tantangan bagi saya.",
        targetHanzi = "新工作 给 我带来 很 多 挑战。",
        targetPinyin = "Xīngōngzuò gěi wǒdàilái hěn duō tiǎozhàn.",
        wordChips = listOf("很:hěn", "给:gěi", "多:duō", "挑战。:tiǎozhàn.", "我带来:wǒdàilái", "新工作:Xīngōngzuò"),
        correctAnswer = "新工作,给,我带来,很,多,挑战。",
        audioToSpeak = "新工作给我带来很多挑战。"
    )
)
