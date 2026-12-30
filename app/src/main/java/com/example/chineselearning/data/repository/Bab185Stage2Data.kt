package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage2Part1Exercises = listOf(
    Exercise(
        id = "u185_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你一路顺风！",
        targetPinyin = "Zhù nǐ yīlùshùnfēng!",
        targetTranslation = "Semoga kamu selamat di perjalanan!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("祝:Zhù", "一路顺风！:yīlùshùnfēng!", "你:nǐ"),
        correctAnswer = "祝,你,一路顺风！",
        audioToSpeak = "祝你一路顺风！"
    ),
    Exercise(
        id = "u185_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面禁止通行。",
        targetPinyin = "Qiánmiàn jìnzhǐ tōngxíng.",
        targetTranslation = "Di depan dilarang melintas.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("通行。:tōngxíng.", "前面:Qiánmiàn", "禁止:jìnzhǐ"),
        correctAnswer = "前面,禁止,通行。",
        audioToSpeak = "前面禁止通行。"
    ),
    Exercise(
        id = "u185_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你一路顺风！",
        targetPinyin = "Zhù nǐ yīlùshùnfēng!",
        targetTranslation = "Semoga kamu selamat di perjalanan!",
        sentenceWithBlank = "____ 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "一路顺风！:yīlùshùnfēng!", "你:nǐ", "通行。:tōngxíng."),
        correctAnswer = "祝,一路顺风！",
        audioToSpeak = "祝你一路顺风！"
    ),
    Exercise(
        id = "u185_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面禁止通行。",
        targetPinyin = "Qiánmiàn jìnzhǐ tōngxíng.",
        targetTranslation = "Di depan dilarang melintas.",
        sentenceWithBlank = "____ 禁止 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "通行。:tōngxíng.", "禁止:jìnzhǐ", "祝:Zhù"),
        correctAnswer = "前面,通行。",
        audioToSpeak = "前面禁止通行。"
    ),
    Exercise(
        id = "u185_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一路",
        targetPinyin = "yílù",
        targetTranslation = "sepanjang perjalanan",
        correctAnswer = "sepanjang perjalanan",
        audioToSpeak = "一路",
        pictureOptions = listOf(
            PictureOption("u185_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u185_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u185_s2_p1_opt1_1", "sepanjang perjalanan", "", R.drawable.art_body_height, true),
            PictureOption("u185_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u185_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一路顺风",
        targetPinyin = "yīlù shùnfēng",
        targetTranslation = "semoga selamat di perjalanan",
        correctAnswer = "semoga selamat di perjalanan",
        audioToSpeak = "一路顺风",
        pictureOptions = listOf(
            PictureOption("u185_s2_p1_opt2_1", "semoga selamat di perjalanan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u185_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u185_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u185_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u185_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通行",
        targetPinyin = "tōngxíng",
        targetTranslation = "melintas",
        correctAnswer = "melintas",
        audioToSpeak = "通行",
        pictureOptions = listOf(
            PictureOption("u185_s2_p1_q3_pc1_opt3", "melintas", "", R.drawable.art_trans_go, true),
            PictureOption("u185_s2_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u185_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u185_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u185_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s2_p1_m3_1", "一路", "yílù", "sepanjang perjalanan"),
            MatchPairItem("u185_s2_p1_m3_2", "一路顺风", "yīlù shùnfēng", "semoga selamat di perjalanan"),
            MatchPairItem("u185_s2_p1_m3_3", "通行", "tōngxíng", "melintas")
        )
    ),

    Exercise(
        id = "u185_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepanjang perjalanan",
        sentenceWithBlank = "一路 (________)",
        targetHanzi = "一路",
        targetPinyin = "yílù",
        correctAnswer = "yilu",
        keyboardKeys = listOf("y", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "一路"
    ),

    Exercise(
        id = "u185_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semoga selamat di perjalanan",
        sentenceWithBlank = "一路顺风 (________)",
        targetHanzi = "一路顺风",
        targetPinyin = "yīlù shùnfēng",
        correctAnswer = "yilushunfeng",
        keyboardKeys = listOf("y", "i", "l", "u", "s", "h", "n", "f", "e", "g", "a", "o"),
        audioToSpeak = "一路顺风"
    ),

    Exercise(
        id = "u185_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 一路顺风！",
        targetPinyin = "Zhù nǐ yīlùshùnfēng!",
        targetTranslation = "Semoga kamu selamat di perjalanan!",
        correctAnswer = "Semoga kamu selamat di perjalanan!",
        audioToSpeak = "祝你一路顺风！",
        options = listOf(
            "Semoga kamu selamat di perjalanan!",
            "Kami mengobrol sepanjang jalan dengan sangat gembira.",
            "Jalan ini sekarang boleh dilalui.",
            "Ini adalah permulaan yang benar-benar baru."
        )
    ),

    Exercise(
        id = "u185_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 禁止 通行。",
        targetPinyin = "Qiánmiàn jìnzhǐ tōngxíng.",
        targetTranslation = "Di depan dilarang melintas.",
        correctAnswer = "Di depan dilarang melintas.",
        illustrationRes = 0,
        audioToSpeak = "前面禁止通行。",
        options = listOf(
            "Di depan dilarang melintas.",
            "Ia adalah karyawan baru di perusahaan.",
            "Ini adalah ponsel tipe baru.",
            "Semua orang sangat memperhatikan pendatang baru ini."
        )
    ),

    Exercise(
        id = "u185_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga kamu selamat di perjalanan!",
        targetHanzi = "祝 你 一路顺风！",
        targetPinyin = "Zhù nǐ yīlùshùnfēng!",
        wordChips = listOf("祝:Zhù", "一路顺风！:yīlùshùnfēng!", "你:nǐ"),
        correctAnswer = "祝,你,一路顺风！",
        illustrationRes = 0,
        audioToSpeak = "祝你一路顺风！"
    ),

    Exercise(
        id = "u185_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan dilarang melintas.",
        targetHanzi = "前面 禁止 通行。",
        targetPinyin = "Qiánmiàn jìnzhǐ tōngxíng.",
        wordChips = listOf("通行。:tōngxíng.", "前面:Qiánmiàn", "禁止:jìnzhǐ"),
        correctAnswer = "前面,禁止,通行。",
        audioToSpeak = "前面禁止通行。"
    )
)

val bab185Stage2Part2Exercises = listOf(
    Exercise(
        id = "u185_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一路顺风",
        targetPinyin = "yīlù shùnfēng",
        targetTranslation = "semoga selamat di perjalanan",
        correctAnswer = "semoga selamat di perjalanan",
        audioToSpeak = "一路顺风",
        pictureOptions = listOf(
            PictureOption("u185_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u185_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u185_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u185_s2_p2_opt1_1", "semoga selamat di perjalanan", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u185_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通行",
        targetPinyin = "tōngxíng",
        targetTranslation = "melintas",
        correctAnswer = "melintas",
        audioToSpeak = "通行",
        pictureOptions = listOf(
            PictureOption("u185_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u185_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u185_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u185_s2_p2_opt2_1", "melintas", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u185_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一路",
        targetPinyin = "yílù",
        targetTranslation = "sepanjang perjalanan",
        correctAnswer = "sepanjang perjalanan",
        audioToSpeak = "一路",
        pictureOptions = listOf(
            PictureOption("u185_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u185_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u185_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u185_s2_p2_q3_pc1_opt3", "sepanjang perjalanan", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u185_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s2_p2_m3_1", "一路", "yílù", "sepanjang perjalanan"),
            MatchPairItem("u185_s2_p2_m3_2", "一路顺风", "yīlù shùnfēng", "semoga selamat di perjalanan"),
            MatchPairItem("u185_s2_p2_m3_3", "通行", "tōngxíng", "melintas")
        )
    ),

    Exercise(
        id = "u185_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semoga selamat di perjalanan",
        sentenceWithBlank = "一路顺风 (________)",
        targetHanzi = "一路顺风",
        targetPinyin = "yīlù shùnfēng",
        correctAnswer = "yilushunfeng",
        keyboardKeys = listOf("y", "i", "l", "u", "s", "h", "n", "f", "e", "g", "a", "o"),
        audioToSpeak = "一路顺风"
    ),

    Exercise(
        id = "u185_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melintas",
        sentenceWithBlank = "通行 (________)",
        targetHanzi = "通行",
        targetPinyin = "tōngxíng",
        correctAnswer = "tongxing",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "通行"
    ),

    Exercise(
        id = "u185_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一路 聊天 很 开心。",
        targetPinyin = "Wǒmen yílù liáotiān hěn kāixīn.",
        targetTranslation = "Kami mengobrol sepanjang jalan dengan sangat gembira.",
        correctAnswer = "Kami mengobrol sepanjang jalan dengan sangat gembira.",
        audioToSpeak = "我们一路聊天很开心。",
        options = listOf(
            "Kami mengobrol sepanjang jalan dengan sangat gembira.",
            "Jalan ini sekarang boleh dilalui.",
            "Ini adalah permulaan yang benar-benar baru.",
            "Ia adalah karyawan baru di perusahaan."
        )
    ),

    Exercise(
        id = "u185_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 条 路 现在 可以 通行。",
        targetPinyin = "Zhè tiáo lù xiànzài kěyǐ tōngxíng.",
        targetTranslation = "Jalan ini sekarang boleh dilalui.",
        correctAnswer = "Jalan ini sekarang boleh dilalui.",
        illustrationRes = 0,
        audioToSpeak = "这条路现在可以通行。",
        options = listOf(
            "Jalan ini sekarang boleh dilalui.",
            "Ini adalah ponsel tipe baru.",
            "Semua orang sangat memperhatikan pendatang baru ini.",
            "Masakan ini sangat berciri khas."
        )
    ),

    Exercise(
        id = "u185_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami mengobrol sepanjang jalan dengan sangat gembira.",
        targetHanzi = "我们 一路 聊天 很 开心。",
        targetPinyin = "Wǒmen yílù liáotiān hěn kāixīn.",
        wordChips = listOf("很:hěn", "开心。:kāixīn.", "我们:Wǒmen", "聊天:liáotiān", "一路:yílù"),
        correctAnswer = "我们,一路,聊天,很,开心。",
        illustrationRes = 0,
        audioToSpeak = "我们一路聊天很开心。"
    ),

    Exercise(
        id = "u185_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan ini sekarang boleh dilalui.",
        targetHanzi = "这 条 路 现在 可以 通行。",
        targetPinyin = "Zhè tiáo lù xiànzài kěyǐ tōngxíng.",
        wordChips = listOf("现在:xiànzài", "可以:kěyǐ", "通行。:tōngxíng.", "路:lù", "条:tiáo", "这:Zhè"),
        correctAnswer = "这,条,路,现在,可以,通行。",
        audioToSpeak = "这条路现在可以通行。"
    )
)
