package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab191Stage5Part1Exercises = listOf(
    Exercise(
        id = "u191_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "沙漠里的植物生命力非常强",
        targetPinyin = "Shāmò lǐ de zhíwù shēngmìnglì fēicháng qiáng",
        targetTranslation = "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
        dialogueSpeakerText = "我们应该保护野生动物",
        dialogueSpeakerPinyin = "Wǒmen yīnggāi bǎohù yěshēng dòngwù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("里:lǐ", "强:qiáng", "非常:fēicháng", "植物:zhíwù", "生命力:shēngmìnglì", "的:de", "沙漠:Shāmò"),
        correctAnswer = "沙漠,里,的,植物,生命力,非常,强",
        audioToSpeak = "沙漠里的植物生命力非常强"
    ),
    Exercise(
        id = "u191_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们应该保护野生动物",
        targetPinyin = "Wǒmen yīnggāi bǎohù yěshēng dòngwù",
        targetTranslation = "Kita harus melindungi satwa liar.",
        dialogueSpeakerText = "沙漠里的植物生命力非常强",
        dialogueSpeakerPinyin = "Shāmò lǐ de zhíwù shēngmìnglì fēicháng qiáng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("野生:yěshēng", "动物:dòngwù", "应该:yīnggāi", "保护:bǎohù", "我们:Wǒmen"),
        correctAnswer = "我们,应该,保护,野生,动物",
        audioToSpeak = "我们应该保护野生动物"
    ),
    Exercise(
        id = "u191_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "沙漠里的植物生命力非常强",
        targetPinyin = "Shāmò lǐ de zhíwù shēngmìnglì fēicháng qiáng",
        targetTranslation = "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
        sentenceWithBlank = "____ 里 的 植物 生命力 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("沙漠:Shāmò", "强:qiáng", "里:lǐ", "非常:fēicháng"),
        correctAnswer = "沙漠,强",
        audioToSpeak = "沙漠里的植物生命力非常强"
    ),
    Exercise(
        id = "u191_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们应该保护野生动物",
        targetPinyin = "Wǒmen yīnggāi bǎohù yěshēng dòngwù",
        targetTranslation = "Kita harus melindungi satwa liar.",
        sentenceWithBlank = "____ 应该 保护 野生 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "动物:dòngwù", "野生:yěshēng", "应该:yīnggāi"),
        correctAnswer = "我们,动物",
        audioToSpeak = "我们应该保护野生动物"
    ),
    Exercise(
        id = "u191_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生命力",
        targetPinyin = "shēngmìnglì",
        targetTranslation = "daya hidup / vitalitas",
        correctAnswer = "daya hidup / vitalitas",
        audioToSpeak = "生命力",
        pictureOptions = listOf(
            PictureOption("u191_s5_p1_opt1_1", "daya hidup / vitalitas", "", R.drawable.art_med_healthy, true),
            PictureOption("u191_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u191_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u191_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u191_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "野生",
        targetPinyin = "yěshēng",
        targetTranslation = "liar (tumbuhan/hewan)",
        correctAnswer = "liar (tumbuhan/hewan)",
        audioToSpeak = "野生",
        pictureOptions = listOf(
            PictureOption("u191_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u191_s5_p1_opt2_4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u191_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u191_s5_p1_opt2_1", "liar (tumbuhan/hewan)", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u191_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兰花",
        targetPinyin = "lánhuā",
        targetTranslation = "bunga anggrek",
        correctAnswer = "bunga anggrek",
        audioToSpeak = "兰花",
        pictureOptions = listOf(
            PictureOption("u191_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u191_s5_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u191_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u191_s5_p1_q3_pc1_opt1", "bunga anggrek", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u191_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s5_p1_m3_1", "生命力", "shēngmìnglì", "daya hidup / vitalitas"),
            MatchPairItem("u191_s5_p1_m3_2", "野生", "yěshēng", "liar (tumbuhan/hewan)"),
            MatchPairItem("u191_s5_p1_m3_3", "兰花", "lánhuā", "bunga anggrek")
        )
    ),

    Exercise(
        id = "u191_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daya hidup / vitalitas",
        sentenceWithBlank = "生命力 (________)",
        targetHanzi = "生命力",
        targetPinyin = "shēngmìnglì",
        correctAnswer = "shengmingli",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "m", "i", "l", "a", "o", "u", "t"),
        audioToSpeak = "生命力"
    ),

    Exercise(
        id = "u191_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "liar (tumbuhan/hewan)",
        sentenceWithBlank = "野生 (________)",
        targetHanzi = "野生",
        targetPinyin = "yěshēng",
        correctAnswer = "yesheng",
        keyboardKeys = listOf("y", "e", "s", "h", "n", "g", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "野生"
    ),

    Exercise(
        id = "u191_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沙漠 里 的 植物 生命力 非常 强",
        targetPinyin = "Shāmò lǐ de zhíwù shēngmìnglì fēicháng qiáng",
        targetTranslation = "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
        correctAnswer = "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
        audioToSpeak = "沙漠里的植物生命力非常强",
        options = listOf(
            "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
            "Saat melamar kerja CV harus ditulis ringkas dan jelas.",
            "Melihat daun merah saya langsung teringat musim gugur.",
            "Jangan selalu menyerap emosi negatif."
        )
    ),

    Exercise(
        id = "u191_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 应该 保护 野生 动物",
        targetPinyin = "Wǒmen yīnggāi bǎohù yěshēng dòngwù",
        targetTranslation = "Kita harus melindungi satwa liar.",
        correctAnswer = "Kita harus melindungi satwa liar.",
        illustrationRes = 0,
        audioToSpeak = "我们应该保护野生动物",
        options = listOf(
            "Kita harus melindungi satwa liar.",
            "Anggrek di balkon itu mekar sangat harum.",
            "Musim semi tiba alam penuh dengan daya hidup.",
            "Saat tersesat harus segera meminta tolong kepada polisi."
        )
    ),

    Exercise(
        id = "u191_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
        targetHanzi = "沙漠 里 的 植物 生命力 非常 强",
        targetPinyin = "Shāmò lǐ de zhíwù shēngmìnglì fēicháng qiáng",
        wordChips = listOf("里:lǐ", "强:qiáng", "非常:fēicháng", "植物:zhíwù", "生命力:shēngmìnglì", "的:de", "沙漠:Shāmò"),
        correctAnswer = "沙漠,里,的,植物,生命力,非常,强",
        illustrationRes = 0,
        audioToSpeak = "沙漠里的植物生命力非常强"
    ),

    Exercise(
        id = "u191_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus melindungi satwa liar.",
        targetHanzi = "我们 应该 保护 野生 动物",
        targetPinyin = "Wǒmen yīnggāi bǎohù yěshēng dòngwù",
        wordChips = listOf("野生:yěshēng", "动物:dòngwù", "应该:yīnggāi", "保护:bǎohù", "我们:Wǒmen"),
        correctAnswer = "我们,应该,保护,野生,动物",
        audioToSpeak = "我们应该保护野生动物"
    )
)

val bab191Stage5Part2Exercises = listOf(
    Exercise(
        id = "u191_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "野生",
        targetPinyin = "yěshēng",
        targetTranslation = "liar (tumbuhan/hewan)",
        correctAnswer = "liar (tumbuhan/hewan)",
        audioToSpeak = "野生",
        pictureOptions = listOf(
            PictureOption("u191_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u191_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u191_s5_p2_opt1_1", "liar (tumbuhan/hewan)", "", R.drawable.art_nature_bird, true),
            PictureOption("u191_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u191_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兰花",
        targetPinyin = "lánhuā",
        targetTranslation = "bunga anggrek",
        correctAnswer = "bunga anggrek",
        audioToSpeak = "兰花",
        pictureOptions = listOf(
            PictureOption("u191_s5_p2_opt2_1", "bunga anggrek", "", R.drawable.art_nature_flower, true),
            PictureOption("u191_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u191_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u191_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u191_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生命力",
        targetPinyin = "shēngmìnglì",
        targetTranslation = "daya hidup / vitalitas",
        correctAnswer = "daya hidup / vitalitas",
        audioToSpeak = "生命力",
        pictureOptions = listOf(
            PictureOption("u191_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u191_s5_p2_q3_pc1_opt1", "daya hidup / vitalitas", "", R.drawable.art_med_healthy, true),
            PictureOption("u191_s5_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u191_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u191_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s5_p2_m3_1", "生命力", "shēngmìnglì", "daya hidup / vitalitas"),
            MatchPairItem("u191_s5_p2_m3_2", "野生", "yěshēng", "liar (tumbuhan/hewan)"),
            MatchPairItem("u191_s5_p2_m3_3", "兰花", "lánhuā", "bunga anggrek")
        )
    ),

    Exercise(
        id = "u191_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "liar (tumbuhan/hewan)",
        sentenceWithBlank = "野生 (________)",
        targetHanzi = "野生",
        targetPinyin = "yěshēng",
        correctAnswer = "yesheng",
        keyboardKeys = listOf("y", "e", "s", "h", "n", "g", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "野生"
    ),

    Exercise(
        id = "u191_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga anggrek",
        sentenceWithBlank = "兰花 (________)",
        targetHanzi = "兰花",
        targetPinyin = "lánhuā",
        correctAnswer = "lanhua",
        keyboardKeys = listOf("l", "a", "n", "h", "u", "e", "i", "o", "g", "s", "t", "m"),
        audioToSpeak = "兰花"
    ),

    Exercise(
        id = "u191_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阳台 上 那 盆 兰花 开 得 真 香",
        targetPinyin = "Yángtái shàng nà pén lánhuā kāi de zhēn xiāng",
        targetTranslation = "Anggrek di balkon itu mekar sangat harum.",
        correctAnswer = "Anggrek di balkon itu mekar sangat harum.",
        audioToSpeak = "阳台上那盆兰花开得真香",
        options = listOf(
            "Anggrek di balkon itu mekar sangat harum.",
            "Melihat daun merah saya langsung teringat musim gugur.",
            "Jangan selalu menyerap emosi negatif.",
            "Model baju ini sebenarnya cukup bagus."
        )
    ),

    Exercise(
        id = "u191_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 到 了 大自然 充满 了 生命力",
        targetPinyin = "Chūntiān dào le dàzìrán chōngmǎn le shēngmìnglì",
        targetTranslation = "Musim semi tiba alam penuh dengan daya hidup.",
        correctAnswer = "Musim semi tiba alam penuh dengan daya hidup.",
        illustrationRes = 0,
        audioToSpeak = "春天到了大自然充满了生命力",
        options = listOf(
            "Musim semi tiba alam penuh dengan daya hidup.",
            "Anggrek di balkon itu mekar sangat harum.",
            "Saat tersesat harus segera meminta tolong kepada polisi.",
            "Musim panas terlalu lama di bawah matahari mudah terkena sengatan panas."
        )
    ),

    Exercise(
        id = "u191_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anggrek di balkon itu mekar sangat harum.",
        targetHanzi = "阳台 上 那 盆 兰花 开 得 真 香",
        targetPinyin = "Yángtái shàng nà pén lánhuā kāi de zhēn xiāng",
        wordChips = listOf("兰花:lánhuā", "上:shàng", "那:nà", "得:de", "盆:pén", "香:xiāng", "真:zhēn", "阳台:Yángtái", "开:kāi"),
        correctAnswer = "阳台,上,那,盆,兰花,开,得,真,香",
        illustrationRes = 0,
        audioToSpeak = "阳台上那盆兰花开得真香"
    ),

    Exercise(
        id = "u191_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi tiba alam penuh dengan daya hidup.",
        targetHanzi = "春天 到 了 大自然 充满 了 生命力",
        targetPinyin = "Chūntiān dào le dàzìrán chōngmǎn le shēngmìnglì",
        wordChips = listOf("到:dào", "充满:chōngmǎn", "春天:Chūntiān", "大自然:dàzìrán", "了:le", "生命力:shēngmìnglì", "了:le"),
        correctAnswer = "春天,到,了,大自然,充满,了,生命力",
        audioToSpeak = "春天到了大自然充满了生命力"
    )
)
