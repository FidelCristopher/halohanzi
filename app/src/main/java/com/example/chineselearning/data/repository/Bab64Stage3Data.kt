package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab64Stage3Part1Exercises = listOf(
    Exercise(
        id = "u64_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的能力很强。",
        targetPinyin = "Tā de nénglì hěn qiáng.",
        targetTranslation = "Kemampuannya sangat kuat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("她:Tā", "能力:nénglì", "的:de", "强。:qiáng.", "很:hěn"),
        correctAnswer = "她,的,能力,很,强。",
        audioToSpeak = "她的能力很强。"
    ),
    Exercise(
        id = "u64_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我无法回答你。",
        targetPinyin = "Wǒ wúfǎ huídá nǐ.",
        targetTranslation = "Saya tidak dapat menjawabmu.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你。:nǐ.", "无法:wúfǎ", "我:Wǒ", "回答:huídá"),
        correctAnswer = "我,无法,回答,你。",
        audioToSpeak = "我无法回答你。"
    ),
    Exercise(
        id = "u64_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的能力很强。",
        targetPinyin = "Tā de nénglì hěn qiáng.",
        targetTranslation = "Kemampuannya sangat kuat.",
        sentenceWithBlank = "____ 的 能力 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "强。:qiáng.", "能力:nénglì", "的:de"),
        correctAnswer = "她,强。",
        audioToSpeak = "她的能力很强。"
    ),
    Exercise(
        id = "u64_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我无法回答你。",
        targetPinyin = "Wǒ wúfǎ huídá nǐ.",
        targetTranslation = "Saya tidak dapat menjawabmu.",
        sentenceWithBlank = "____ 无法 回答 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "无法:wúfǎ", "回答:huídá"),
        correctAnswer = "我,你。",
        audioToSpeak = "我无法回答你。"
    ),
    Exercise(
        id = "u64_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能力",
        targetPinyin = "nénglì",
        targetTranslation = "Kemampuan / kapabilitas",
        correctAnswer = "Kemampuan / kapabilitas",
        audioToSpeak = "能力",
        pictureOptions = listOf(
            PictureOption("u64_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u64_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u64_s3_p1_opt1_1", "Kemampuan / kapabilitas", "", R.drawable.art_sport_running, true),
            PictureOption("u64_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u64_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能够",
        targetPinyin = "nénggòu",
        targetTranslation = "Mampu / dapat",
        correctAnswer = "Mampu / dapat",
        audioToSpeak = "能够",
        pictureOptions = listOf(
            PictureOption("u64_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u64_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u64_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u64_s3_p1_opt2_1", "Mampu / dapat", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u64_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无法",
        targetPinyin = "wúfǎ",
        targetTranslation = "Tidak mampu / tak dapat",
        correctAnswer = "Tidak mampu / tak dapat",
        audioToSpeak = "无法",
        pictureOptions = listOf(
            PictureOption("u64_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u64_s3_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u64_s3_p1_q3_pc1_opt1", "Tidak mampu / tak dapat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u64_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u64_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s3_p1_m3_1", "能力", "nénglì", "Kemampuan / kapabilitas"),
            MatchPairItem("u64_s3_p1_m3_2", "能够", "nénggòu", "Mampu / dapat"),
            MatchPairItem("u64_s3_p1_m3_3", "无法", "wúfǎ", "Tidak mampu / tak dapat")
        )
    ),

    Exercise(
        id = "u64_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kemampuan / kapabilitas",
        sentenceWithBlank = "能力 (________)",
        targetHanzi = "能力",
        targetPinyin = "nénglì",
        correctAnswer = "nengli",
        keyboardKeys = listOf("n", "e", "g", "l", "i", "a", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "能力"
    ),

    Exercise(
        id = "u64_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mampu / dapat",
        sentenceWithBlank = "能够 (________)",
        targetHanzi = "能够",
        targetPinyin = "nénggòu",
        correctAnswer = "nenggou",
        keyboardKeys = listOf("n", "e", "g", "o", "u", "a", "i", "h", "s", "t", "l", "m"),
        audioToSpeak = "能够"
    ),

    Exercise(
        id = "u64_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 能力 很 强。",
        targetPinyin = "Tā de nénglì hěn qiáng.",
        targetTranslation = "Kemampuannya sangat kuat.",
        correctAnswer = "Kemampuannya sangat kuat.",
        audioToSpeak = "她的能力很强。",
        options = listOf(
            "Kemampuannya sangat kuat.",
            "Demi target, kita harus berusaha setiap hari.",
            "Saya tidak dapat menjawabmu.",
            "Saya yakin kamu mampu melakukannya dengan baik."
        )
    ),

    Exercise(
        id = "u64_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 无法 回答 你。",
        targetPinyin = "Wǒ wúfǎ huídá nǐ.",
        targetTranslation = "Saya tidak dapat menjawabmu.",
        correctAnswer = "Saya tidak dapat menjawabmu.",
        illustrationRes = 0,
        audioToSpeak = "我无法回答你。",
        options = listOf(
            "Saya tidak dapat menjawabmu.",
            "Kami akhirnya berhasil!",
            "Jangan takut gagal.",
            "Kita harus membentuk kebiasaan bangun pagi."
        )
    ),

    Exercise(
        id = "u64_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemampuannya sangat kuat.",
        targetHanzi = "她 的 能力 很 强。",
        targetPinyin = "Tā de nénglì hěn qiáng.",
        wordChips = listOf("她:Tā", "能力:nénglì", "的:de", "强。:qiáng.", "很:hěn"),
        correctAnswer = "她,的,能力,很,强。",
        illustrationRes = 0,
        audioToSpeak = "她的能力很强。"
    ),

    Exercise(
        id = "u64_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tidak dapat menjawabmu.",
        targetHanzi = "我 无法 回答 你。",
        targetPinyin = "Wǒ wúfǎ huídá nǐ.",
        wordChips = listOf("你。:nǐ.", "无法:wúfǎ", "我:Wǒ", "回答:huídá"),
        correctAnswer = "我,无法,回答,你。",
        audioToSpeak = "我无法回答你。"
    )
)

val bab64Stage3Part2Exercises = listOf(
    Exercise(
        id = "u64_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能够",
        targetPinyin = "nénggòu",
        targetTranslation = "Mampu / dapat",
        correctAnswer = "Mampu / dapat",
        audioToSpeak = "能够",
        pictureOptions = listOf(
            PictureOption("u64_s3_p2_opt1_1", "Mampu / dapat", "", R.drawable.art_digi_internet, true),
            PictureOption("u64_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u64_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u64_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u64_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无法",
        targetPinyin = "wúfǎ",
        targetTranslation = "Tidak mampu / tak dapat",
        correctAnswer = "Tidak mampu / tak dapat",
        audioToSpeak = "无法",
        pictureOptions = listOf(
            PictureOption("u64_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u64_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u64_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u64_s3_p2_opt2_1", "Tidak mampu / tak dapat", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u64_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能力",
        targetPinyin = "nénglì",
        targetTranslation = "Kemampuan / kapabilitas",
        correctAnswer = "Kemampuan / kapabilitas",
        audioToSpeak = "能力",
        pictureOptions = listOf(
            PictureOption("u64_s3_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u64_s3_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u64_s3_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u64_s3_p2_q3_pc1_opt1", "Kemampuan / kapabilitas", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u64_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s3_p2_m3_1", "能力", "nénglì", "Kemampuan / kapabilitas"),
            MatchPairItem("u64_s3_p2_m3_2", "能够", "nénggòu", "Mampu / dapat"),
            MatchPairItem("u64_s3_p2_m3_3", "无法", "wúfǎ", "Tidak mampu / tak dapat")
        )
    ),

    Exercise(
        id = "u64_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mampu / dapat",
        sentenceWithBlank = "能够 (________)",
        targetHanzi = "能够",
        targetPinyin = "nénggòu",
        correctAnswer = "nenggou",
        keyboardKeys = listOf("n", "e", "g", "o", "u", "a", "i", "h", "s", "t", "l", "m"),
        audioToSpeak = "能够"
    ),

    Exercise(
        id = "u64_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak mampu / tak dapat",
        sentenceWithBlank = "无法 (________)",
        targetHanzi = "无法",
        targetPinyin = "wúfǎ",
        correctAnswer = "wufa",
        keyboardKeys = listOf("w", "u", "f", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "无法"
    ),

    Exercise(
        id = "u64_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 相信 你 能够 做 好。",
        targetPinyin = "Wǒ xiāngxìn nǐ nénggòu zuò hǎo.",
        targetTranslation = "Saya yakin kamu mampu melakukannya dengan baik.",
        correctAnswer = "Saya yakin kamu mampu melakukannya dengan baik.",
        audioToSpeak = "我相信你能够做好。",
        options = listOf(
            "Saya yakin kamu mampu melakukannya dengan baik.",
            "Kemampuannya sangat kuat.",
            "Saya tidak dapat menjawabmu.",
            "Di luar hujan deras, kami tidak dapat keluar rumah."
        )
    ),

    Exercise(
        id = "u64_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "外面 下 大雨， 我们 无法 出门。",
        targetPinyin = "Wàimiàn xià dàyǔ, wǒmen wúfǎ chūmén.",
        targetTranslation = "Di luar hujan deras, kami tidak dapat keluar rumah.",
        correctAnswer = "Di luar hujan deras, kami tidak dapat keluar rumah.",
        illustrationRes = 0,
        audioToSpeak = "外面下大雨，我们无法出门。",
        options = listOf(
            "Di luar hujan deras, kami tidak dapat keluar rumah.",
            "Jangan takut gagal.",
            "Kita harus membentuk kebiasaan bangun pagi.",
            "Setelah gagal jangan menyerah, teruslah berusaha."
        )
    ),

    Exercise(
        id = "u64_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya yakin kamu mampu melakukannya dengan baik.",
        targetHanzi = "我 相信 你 能够 做 好。",
        targetPinyin = "Wǒ xiāngxìn nǐ nénggòu zuò hǎo.",
        wordChips = listOf("好。:hǎo.", "我:Wǒ", "做:zuò", "你:nǐ", "相信:xiāngxìn", "能够:nénggòu"),
        correctAnswer = "我,相信,你,能够,做,好。",
        illustrationRes = 0,
        audioToSpeak = "我相信你能够做好。"
    ),

    Exercise(
        id = "u64_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar hujan deras, kami tidak dapat keluar rumah.",
        targetHanzi = "外面 下 大雨， 我们 无法 出门。",
        targetPinyin = "Wàimiàn xià dàyǔ, wǒmen wúfǎ chūmén.",
        wordChips = listOf("我们:wǒmen", "出门。:chūmén.", "大雨，:dàyǔ,", "下:xià", "外面:Wàimiàn", "无法:wúfǎ"),
        correctAnswer = "外面,下,大雨，,我们,无法,出门。",
        audioToSpeak = "外面下大雨，我们无法出门。"
    )
)
