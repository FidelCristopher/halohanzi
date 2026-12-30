package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab123Stage5Part1Exercises = listOf(
    Exercise(
        id = "u123_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请加快你的脚步。",
        targetPinyin = "Qǐng jiākuài nǐde jiǎobù.",
        targetTranslation = "Tolong percepat langkah kakimu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("脚步。:jiǎobù.", "加快:jiākuài", "请:Qǐng", "你的:nǐde"),
        correctAnswer = "请,加快,你的,脚步。",
        audioToSpeak = "请加快你的脚步。"
    ),
    Exercise(
        id = "u123_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他总是积极向上。",
        targetPinyin = "Tā zǒngshì jījí xiàngshàng.",
        targetTranslation = "Dia selalu positif dan bersemangat maju.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("向上。:xiàngshàng.", "他:Tā", "积极:jījí", "总是:zǒngshì"),
        correctAnswer = "他,总是,积极,向上。",
        audioToSpeak = "他总是积极向上。"
    ),
    Exercise(
        id = "u123_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请加快你的脚步。",
        targetPinyin = "Qǐng jiākuài nǐde jiǎobù.",
        targetTranslation = "Tolong percepat langkah kakimu.",
        sentenceWithBlank = "____ 加快 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "脚步。:jiǎobù.", "加快:jiākuài", "你的:nǐde"),
        correctAnswer = "请,脚步。",
        audioToSpeak = "请加快你的脚步。"
    ),
    Exercise(
        id = "u123_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他总是积极向上。",
        targetPinyin = "Tā zǒngshì jījí xiàngshàng.",
        targetTranslation = "Dia selalu positif dan bersemangat maju.",
        sentenceWithBlank = "____ 总是 积极 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "向上。:xiàngshàng.", "积极:jījí", "总是:zǒngshì"),
        correctAnswer = "他,向上。",
        audioToSpeak = "他总是积极向上。"
    ),
    Exercise(
        id = "u123_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脚步",
        targetPinyin = "jiǎobù",
        targetTranslation = "Langkah kaki",
        correctAnswer = "Langkah kaki",
        audioToSpeak = "脚步",
        pictureOptions = listOf(
            PictureOption("u123_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u123_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u123_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u123_s5_p1_opt1_1", "Langkah kaki", "", R.drawable.art_cloth_shoes, true)
        )
    ),

    Exercise(
        id = "u123_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逐步",
        targetPinyin = "zhúbù",
        targetTranslation = "Bertahap",
        correctAnswer = "Bertahap",
        audioToSpeak = "逐步",
        pictureOptions = listOf(
            PictureOption("u123_s5_p1_opt2_1", "Bertahap", "", R.drawable.art_calendar_clock, true),
            PictureOption("u123_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u123_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u123_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u123_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向上",
        targetPinyin = "xiàngshàng",
        targetTranslation = "Ke atas / maju",
        correctAnswer = "Ke atas / maju",
        audioToSpeak = "向上",
        pictureOptions = listOf(
            PictureOption("u123_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u123_s5_p1_q3_pc1_opt4", "Ke atas / maju", "", R.drawable.art_pos_up, true),
            PictureOption("u123_s5_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u123_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u123_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s5_p1_m3_1", "脚步", "jiǎobù", "Langkah kaki"),
            MatchPairItem("u123_s5_p1_m3_2", "逐步", "zhúbù", "Bertahap"),
            MatchPairItem("u123_s5_p1_m3_3", "向上", "xiàngshàng", "Ke atas / maju")
        )
    ),

    Exercise(
        id = "u123_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langkah kaki",
        sentenceWithBlank = "脚步 (________)",
        targetHanzi = "脚步",
        targetPinyin = "jiǎobù",
        correctAnswer = "jiaobu",
        keyboardKeys = listOf("j", "i", "a", "o", "b", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "脚步"
    ),

    Exercise(
        id = "u123_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertahap",
        sentenceWithBlank = "逐步 (________)",
        targetHanzi = "逐步",
        targetPinyin = "zhúbù",
        correctAnswer = "zhubu",
        keyboardKeys = listOf("z", "h", "u", "b", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "逐步"
    ),

    Exercise(
        id = "u123_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 加快 你的 脚步。",
        targetPinyin = "Qǐng jiākuài nǐde jiǎobù.",
        targetTranslation = "Tolong percepat langkah kakimu.",
        correctAnswer = "Tolong percepat langkah kakimu.",
        audioToSpeak = "请加快你的脚步。",
        options = listOf(
            "Tolong percepat langkah kakimu.",
            "Semua duduk di balkon menikmati bulan yang indah.",
            "Penduduk di sini sangat ramah.",
            "Dia adalah pakar kedokteran."
        )
    ),

    Exercise(
        id = "u123_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 总是 积极 向上。",
        targetPinyin = "Tā zǒngshì jījí xiàngshàng.",
        targetTranslation = "Dia selalu positif dan bersemangat maju.",
        correctAnswer = "Dia selalu positif dan bersemangat maju.",
        illustrationRes = 0,
        audioToSpeak = "他总是积极向上。",
        options = listOf(
            "Dia selalu positif dan bersemangat maju.",
            "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap.",
            "Saya mendengar suara langkah kaki ayah di luar pintu.",
            "Silakan ikuti saya masuk."
        )
    ),

    Exercise(
        id = "u123_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong percepat langkah kakimu.",
        targetHanzi = "请 加快 你的 脚步。",
        targetPinyin = "Qǐng jiākuài nǐde jiǎobù.",
        wordChips = listOf("脚步。:jiǎobù.", "加快:jiākuài", "请:Qǐng", "你的:nǐde"),
        correctAnswer = "请,加快,你的,脚步。",
        illustrationRes = 0,
        audioToSpeak = "请加快你的脚步。"
    ),

    Exercise(
        id = "u123_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia selalu positif dan bersemangat maju.",
        targetHanzi = "他 总是 积极 向上。",
        targetPinyin = "Tā zǒngshì jījí xiàngshàng.",
        wordChips = listOf("向上。:xiàngshàng.", "他:Tā", "积极:jījí", "总是:zǒngshì"),
        correctAnswer = "他,总是,积极,向上。",
        audioToSpeak = "他总是积极向上。"
    )
)

val bab123Stage5Part2Exercises = listOf(
    Exercise(
        id = "u123_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逐步",
        targetPinyin = "zhúbù",
        targetTranslation = "Bertahap",
        correctAnswer = "Bertahap",
        audioToSpeak = "逐步",
        pictureOptions = listOf(
            PictureOption("u123_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u123_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u123_s5_p2_opt1_1", "Bertahap", "", R.drawable.art_calendar_clock, true),
            PictureOption("u123_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u123_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向上",
        targetPinyin = "xiàngshàng",
        targetTranslation = "Ke atas / maju",
        correctAnswer = "Ke atas / maju",
        audioToSpeak = "向上",
        pictureOptions = listOf(
            PictureOption("u123_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u123_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u123_s5_p2_opt2_1", "Ke atas / maju", "", R.drawable.art_pos_up, true),
            PictureOption("u123_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u123_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脚步",
        targetPinyin = "jiǎobù",
        targetTranslation = "Langkah kaki",
        correctAnswer = "Langkah kaki",
        audioToSpeak = "脚步",
        pictureOptions = listOf(
            PictureOption("u123_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u123_s5_p2_q3_pc1_opt2", "Langkah kaki", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u123_s5_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u123_s5_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u123_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s5_p2_m3_1", "脚步", "jiǎobù", "Langkah kaki"),
            MatchPairItem("u123_s5_p2_m3_2", "逐步", "zhúbù", "Bertahap"),
            MatchPairItem("u123_s5_p2_m3_3", "向上", "xiàngshàng", "Ke atas / maju")
        )
    ),

    Exercise(
        id = "u123_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertahap",
        sentenceWithBlank = "逐步 (________)",
        targetHanzi = "逐步",
        targetPinyin = "zhúbù",
        correctAnswer = "zhubu",
        keyboardKeys = listOf("z", "h", "u", "b", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "逐步"
    ),

    Exercise(
        id = "u123_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ke atas / maju",
        sentenceWithBlank = "向上 (________)",
        targetHanzi = "向上",
        targetPinyin = "xiàngshàng",
        correctAnswer = "xiangshang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "e", "o", "u", "t", "l"),
        audioToSpeak = "向上"
    ),

    Exercise(
        id = "u123_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 中文 水平 正在 逐步 提高。",
        targetPinyin = "Wǒde Zhōngwén shuǐpíng zhèngzài zhúbù tígāo.",
        targetTranslation = "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap.",
        correctAnswer = "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap.",
        audioToSpeak = "我的中文水平正在逐步提高。",
        options = listOf(
            "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap.",
            "Penduduk di sini sangat ramah.",
            "Dia adalah pakar kedokteran.",
            "Warga sekitar sering datang berolahraga di sini."
        )
    ),

    Exercise(
        id = "u123_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我听见 门外 有 爸爸的 脚步 声。",
        targetPinyin = "Wǒtīngjiàn ménwài yǒu bàbade jiǎobù shēng.",
        targetTranslation = "Saya mendengar suara langkah kaki ayah di luar pintu.",
        correctAnswer = "Saya mendengar suara langkah kaki ayah di luar pintu.",
        illustrationRes = 0,
        audioToSpeak = "我听见门外有爸爸的脚步声。",
        options = listOf(
            "Saya mendengar suara langkah kaki ayah di luar pintu.",
            "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap.",
            "Silakan ikuti saya masuk.",
            "Anak-anak mengelilingi guru."
        )
    ),

    Exercise(
        id = "u123_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap.",
        targetHanzi = "我的 中文 水平 正在 逐步 提高。",
        targetPinyin = "Wǒde Zhōngwén shuǐpíng zhèngzài zhúbù tígāo.",
        wordChips = listOf("提高。:tígāo.", "水平:shuǐpíng", "逐步:zhúbù", "正在:zhèngzài", "中文:Zhōngwén", "我的:Wǒde"),
        correctAnswer = "我的,中文,水平,正在,逐步,提高。",
        illustrationRes = 0,
        audioToSpeak = "我的中文水平正在逐步提高。"
    ),

    Exercise(
        id = "u123_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mendengar suara langkah kaki ayah di luar pintu.",
        targetHanzi = "我听见 门外 有 爸爸的 脚步 声。",
        targetPinyin = "Wǒtīngjiàn ménwài yǒu bàbade jiǎobù shēng.",
        wordChips = listOf("门外:ménwài", "脚步:jiǎobù", "我听见:Wǒtīngjiàn", "有:yǒu", "爸爸的:bàbade", "声。:shēng."),
        correctAnswer = "我听见,门外,有,爸爸的,脚步,声。",
        audioToSpeak = "我听见门外有爸爸的脚步声。"
    )
)
