package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage4Part1Exercises = listOf(
    Exercise(
        id = "u178_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校设立了奖学金。",
        targetPinyin = "Xuéxiào shèlì le jiǎngxuéjīn.",
        targetTranslation = "Sekolah mendirikan program beasiswa.",
        dialogueSpeakerText = "这个手机用途很多。",
        dialogueSpeakerPinyin = "Zhègè shǒujī yòngtú hěn duō.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "设立:shèlì", "奖学金。:jiǎngxuéjīn.", "学校:Xuéxiào"),
        correctAnswer = "学校,设立,了,奖学金。",
        audioToSpeak = "学校设立了奖学金。"
    ),
    Exercise(
        id = "u178_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个手机用途很多。",
        targetPinyin = "Zhègè shǒujī yòngtú hěn duō.",
        targetTranslation = "Kegunaan ponsel ini sangat banyak.",
        dialogueSpeakerText = "学校设立了奖学金。",
        dialogueSpeakerPinyin = "Xuéxiào shèlì le jiǎngxuéjīn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("手机:shǒujī", "这个:Zhègè", "多。:duō.", "用途:yòngtú", "很:hěn"),
        correctAnswer = "这个,手机,用途,很,多。",
        audioToSpeak = "这个手机用途很多。"
    ),
    Exercise(
        id = "u178_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校设立了奖学金。",
        targetPinyin = "Xuéxiào shèlì le jiǎngxuéjīn.",
        targetTranslation = "Sekolah mendirikan program beasiswa.",
        sentenceWithBlank = "____ 设立 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "奖学金。:jiǎngxuéjīn.", "了:le", "设立:shèlì"),
        correctAnswer = "学校,奖学金。",
        audioToSpeak = "学校设立了奖学金。"
    ),
    Exercise(
        id = "u178_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个手机用途很多。",
        targetPinyin = "Zhègè shǒujī yòngtú hěn duō.",
        targetTranslation = "Kegunaan ponsel ini sangat banyak.",
        sentenceWithBlank = "____ 手机 用途 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhègè", "多。:duō.", "手机:shǒujī", "用途:yòngtú"),
        correctAnswer = "这个,多。",
        audioToSpeak = "这个手机用途很多。"
    ),
    Exercise(
        id = "u178_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设立",
        targetPinyin = "shèlì",
        targetTranslation = "mendirikan, membentuk",
        correctAnswer = "mendirikan, membentuk",
        audioToSpeak = "设立",
        pictureOptions = listOf(
            PictureOption("u178_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u178_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u178_s4_p1_opt1_1", "mendirikan, membentuk", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u178_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设置",
        targetPinyin = "shèzhì",
        targetTranslation = "mengatur, memasang",
        correctAnswer = "mengatur, memasang",
        audioToSpeak = "设置",
        pictureOptions = listOf(
            PictureOption("u178_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u178_s4_p1_opt2_1", "mengatur, memasang", "", R.drawable.art_fam_room, true),
            PictureOption("u178_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u178_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用途",
        targetPinyin = "yòngtú",
        targetTranslation = "kegunaan, fungsi",
        correctAnswer = "kegunaan, fungsi",
        audioToSpeak = "用途",
        pictureOptions = listOf(
            PictureOption("u178_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u178_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u178_s4_p1_q3_pc1_opt1", "kegunaan, fungsi", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u178_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s4_p1_m3_1", "设立", "shèlì", "mendirikan, membentuk"),
            MatchPairItem("u178_s4_p1_m3_2", "设置", "shèzhì", "mengatur, memasang"),
            MatchPairItem("u178_s4_p1_m3_3", "用途", "yòngtú", "kegunaan, fungsi")
        )
    ),

    Exercise(
        id = "u178_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendirikan, membentuk",
        sentenceWithBlank = "设立 (________)",
        targetHanzi = "设立",
        targetPinyin = "shèlì",
        correctAnswer = "sheli",
        keyboardKeys = listOf("s", "h", "e", "l", "i", "a", "o", "u", "n", "g", "t", "m"),
        audioToSpeak = "设立"
    ),

    Exercise(
        id = "u178_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengatur, memasang",
        sentenceWithBlank = "设置 (________)",
        targetHanzi = "设置",
        targetPinyin = "shèzhì",
        correctAnswer = "shezhi",
        keyboardKeys = listOf("s", "h", "e", "z", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "设置"
    ),

    Exercise(
        id = "u178_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 设立 了 奖学金。",
        targetPinyin = "Xuéxiào shèlì le jiǎngxuéjīn.",
        targetTranslation = "Sekolah mendirikan program beasiswa.",
        correctAnswer = "Sekolah mendirikan program beasiswa.",
        audioToSpeak = "学校设立了奖学金。",
        options = listOf(
            "Sekolah mendirikan program beasiswa.",
            "Hingga kini saya masih mengingatnya.",
            "Seandainya besok hujan, kita di rumah saja.",
            "Pandangan kita terhadap hal ini sepenuhnya sama."
        )
    ),

    Exercise(
        id = "u178_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 手机 用途 很 多。",
        targetPinyin = "Zhègè shǒujī yòngtú hěn duō.",
        targetTranslation = "Kegunaan ponsel ini sangat banyak.",
        correctAnswer = "Kegunaan ponsel ini sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "这个手机用途很多。",
        options = listOf(
            "Kegunaan ponsel ini sangat banyak.",
            "Di dalam taman dipasang banyak kursi.",
            "Soal ini sangat sulit.",
            "Ibu menasihati saya agar tidur lebih awal."
        )
    ),

    Exercise(
        id = "u178_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah mendirikan program beasiswa.",
        targetHanzi = "学校 设立 了 奖学金。",
        targetPinyin = "Xuéxiào shèlì le jiǎngxuéjīn.",
        wordChips = listOf("了:le", "设立:shèlì", "奖学金。:jiǎngxuéjīn.", "学校:Xuéxiào"),
        correctAnswer = "学校,设立,了,奖学金。",
        illustrationRes = 0,
        audioToSpeak = "学校设立了奖学金。"
    ),

    Exercise(
        id = "u178_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kegunaan ponsel ini sangat banyak.",
        targetHanzi = "这个 手机 用途 很 多。",
        targetPinyin = "Zhègè shǒujī yòngtú hěn duō.",
        wordChips = listOf("手机:shǒujī", "这个:Zhègè", "多。:duō.", "用途:yòngtú", "很:hěn"),
        correctAnswer = "这个,手机,用途,很,多。",
        audioToSpeak = "这个手机用途很多。"
    )
)

val bab178Stage4Part2Exercises = listOf(
    Exercise(
        id = "u178_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设置",
        targetPinyin = "shèzhì",
        targetTranslation = "mengatur, memasang",
        correctAnswer = "mengatur, memasang",
        audioToSpeak = "设置",
        pictureOptions = listOf(
            PictureOption("u178_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u178_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s4_p2_opt1_1", "mengatur, memasang", "", R.drawable.art_fam_room, true)
        )
    ),

    Exercise(
        id = "u178_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用途",
        targetPinyin = "yòngtú",
        targetTranslation = "kegunaan, fungsi",
        correctAnswer = "kegunaan, fungsi",
        audioToSpeak = "用途",
        pictureOptions = listOf(
            PictureOption("u178_s4_p2_opt2_1", "kegunaan, fungsi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u178_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u178_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u178_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设立",
        targetPinyin = "shèlì",
        targetTranslation = "mendirikan, membentuk",
        correctAnswer = "mendirikan, membentuk",
        audioToSpeak = "设立",
        pictureOptions = listOf(
            PictureOption("u178_s4_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u178_s4_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u178_s4_p2_q3_pc1_opt3", "mendirikan, membentuk", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u178_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s4_p2_m3_1", "设立", "shèlì", "mendirikan, membentuk"),
            MatchPairItem("u178_s4_p2_m3_2", "设置", "shèzhì", "mengatur, memasang"),
            MatchPairItem("u178_s4_p2_m3_3", "用途", "yòngtú", "kegunaan, fungsi")
        )
    ),

    Exercise(
        id = "u178_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengatur, memasang",
        sentenceWithBlank = "设置 (________)",
        targetHanzi = "设置",
        targetPinyin = "shèzhì",
        correctAnswer = "shezhi",
        keyboardKeys = listOf("s", "h", "e", "z", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "设置"
    ),

    Exercise(
        id = "u178_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kegunaan, fungsi",
        sentenceWithBlank = "用途 (________)",
        targetHanzi = "用途",
        targetPinyin = "yòngtú",
        correctAnswer = "yongtu",
        keyboardKeys = listOf("y", "o", "n", "g", "t", "u", "a", "e", "i", "h", "s", "l"),
        audioToSpeak = "用途"
    ),

    Exercise(
        id = "u178_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 先 设置 你的 新 密码。",
        targetPinyin = "Qǐng xiān shèzhì nǐde xīn mìmǎ.",
        targetTranslation = "Silakan atur kata sandi barumu terlebih dahulu.",
        correctAnswer = "Silakan atur kata sandi barumu terlebih dahulu.",
        audioToSpeak = "请先设置你的新密码。",
        options = listOf(
            "Silakan atur kata sandi barumu terlebih dahulu.",
            "Seandainya besok hujan, kita di rumah saja.",
            "Pandangan kita terhadap hal ini sepenuhnya sama.",
            "Sekolah mendirikan program beasiswa."
        )
    ),

    Exercise(
        id = "u178_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公园 里 设置 了 很多 椅子。",
        targetPinyin = "Gōngyuán lǐ shèzhì le hěnduō yǐzi.",
        targetTranslation = "Di dalam taman dipasang banyak kursi.",
        correctAnswer = "Di dalam taman dipasang banyak kursi.",
        illustrationRes = 0,
        audioToSpeak = "公园里设置了很多椅子。",
        options = listOf(
            "Di dalam taman dipasang banyak kursi.",
            "Soal ini sangat sulit.",
            "Ibu menasihati saya agar tidur lebih awal.",
            "Peristiwa itu menarik perhatian semua orang."
        )
    ),

    Exercise(
        id = "u178_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan atur kata sandi barumu terlebih dahulu.",
        targetHanzi = "请 先 设置 你的 新 密码。",
        targetPinyin = "Qǐng xiān shèzhì nǐde xīn mìmǎ.",
        wordChips = listOf("新:xīn", "设置:shèzhì", "密码。:mìmǎ.", "先:xiān", "请:Qǐng", "你的:nǐde"),
        correctAnswer = "请,先,设置,你的,新,密码。",
        illustrationRes = 0,
        audioToSpeak = "请先设置你的新密码。"
    ),

    Exercise(
        id = "u178_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam taman dipasang banyak kursi.",
        targetHanzi = "公园 里 设置 了 很多 椅子。",
        targetPinyin = "Gōngyuán lǐ shèzhì le hěnduō yǐzi.",
        wordChips = listOf("里:lǐ", "公园:Gōngyuán", "了:le", "椅子。:yǐzi.", "很多:hěnduō", "设置:shèzhì"),
        correctAnswer = "公园,里,设置,了,很多,椅子。",
        audioToSpeak = "公园里设置了很多椅子。"
    )
)
