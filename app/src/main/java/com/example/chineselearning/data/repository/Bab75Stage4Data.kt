package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab75Stage4Part1Exercises = listOf(
    Exercise(
        id = "u75_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "气温下降了。",
        targetPinyin = "Qìwēn xiàjiàng le.",
        targetTranslation = "Suhu udaranya turun.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "气温:Qìwēn", "下降:xiàjiàng"),
        correctAnswer = "气温,下降,了。",
        audioToSpeak = "气温下降了。"
    ),
    Exercise(
        id = "u75_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "价格降了不少。",
        targetPinyin = "Jiàgé jiàng le bùshǎo.",
        targetTranslation = "Harganya turun cukup banyak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "不少。:bùshǎo.", "价格:Jiàgé", "降:jiàng"),
        correctAnswer = "价格,降,了,不少。",
        audioToSpeak = "价格降了不少。"
    ),
    Exercise(
        id = "u75_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "气温下降了。",
        targetPinyin = "Qìwēn xiàjiàng le.",
        targetTranslation = "Suhu udaranya turun.",
        sentenceWithBlank = "____ 下降 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("气温:Qìwēn", "了。:le.", "下降:xiàjiàng", "了:le"),
        correctAnswer = "气温,了。",
        audioToSpeak = "气温下降了。"
    ),
    Exercise(
        id = "u75_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "价格降了不少。",
        targetPinyin = "Jiàgé jiàng le bùshǎo.",
        targetTranslation = "Harganya turun cukup banyak.",
        sentenceWithBlank = "____ 降 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("价格:Jiàgé", "不少。:bùshǎo.", "了:le", "降:jiàng"),
        correctAnswer = "价格,不少。",
        audioToSpeak = "价格降了不少。"
    ),
    Exercise(
        id = "u75_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降",
        targetPinyin = "jiàng",
        targetTranslation = "Turun / menurunkan",
        correctAnswer = "Turun / menurunkan",
        audioToSpeak = "降",
        pictureOptions = listOf(
            PictureOption("u75_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u75_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u75_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u75_s4_p1_opt1_1", "Turun / menurunkan", "", R.drawable.art_pos_down, true)
        )
    ),

    Exercise(
        id = "u75_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降低",
        targetPinyin = "jiàngdī",
        targetTranslation = "Menurunkan biaya",
        correctAnswer = "Menurunkan biaya",
        audioToSpeak = "降低",
        pictureOptions = listOf(
            PictureOption("u75_s4_p1_opt2_1", "Menurunkan biaya", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u75_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u75_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u75_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下降",
        targetPinyin = "xiàjiàng",
        targetTranslation = "Menurun / turun",
        correctAnswer = "Menurun / turun",
        audioToSpeak = "下降",
        pictureOptions = listOf(
            PictureOption("u75_s4_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u75_s4_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u75_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u75_s4_p1_q3_pc1_opt3", "Menurun / turun", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u75_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s4_p1_m3_1", "降", "jiàng", "Turun / menurunkan"),
            MatchPairItem("u75_s4_p1_m3_2", "降低", "jiàngdī", "Menurunkan biaya"),
            MatchPairItem("u75_s4_p1_m3_3", "下降", "xiàjiàng", "Menurun / turun")
        )
    ),

    Exercise(
        id = "u75_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Turun / menurunkan",
        sentenceWithBlank = "降 (________)",
        targetHanzi = "降",
        targetPinyin = "jiàng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "降"
    ),

    Exercise(
        id = "u75_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menurunkan biaya",
        sentenceWithBlank = "降低 (________)",
        targetHanzi = "降低",
        targetPinyin = "jiàngdī",
        correctAnswer = "jiangdi",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "d", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "降低"
    ),

    Exercise(
        id = "u75_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "气温 下降 了。",
        targetPinyin = "Qìwēn xiàjiàng le.",
        targetTranslation = "Suhu udaranya turun.",
        correctAnswer = "Suhu udaranya turun.",
        audioToSpeak = "气温下降了。",
        options = listOf(
            "Suhu udaranya turun.",
            "Tekanannya jauh berkurang.",
            "Kita harus mengurangi penggunaan plastik.",
            "Banyak berolahraga dapat meringankan stres kerja."
        )
    ),

    Exercise(
        id = "u75_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "价格 降 了 不少。",
        targetPinyin = "Jiàgé jiàng le bùshǎo.",
        targetTranslation = "Harganya turun cukup banyak.",
        correctAnswer = "Harganya turun cukup banyak.",
        illustrationRes = 0,
        audioToSpeak = "价格降了不少。",
        options = listOf(
            "Harganya turun cukup banyak.",
            "Beberapa hari terakhir suhu turun dengan jelas.",
            "Sepuluh dikurangi tiga sama dengan tujuh.",
            "Hari ini lima derajat di bawah nol."
        )
    ),

    Exercise(
        id = "u75_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu udaranya turun.",
        targetHanzi = "气温 下降 了。",
        targetPinyin = "Qìwēn xiàjiàng le.",
        wordChips = listOf("了。:le.", "气温:Qìwēn", "下降:xiàjiàng"),
        correctAnswer = "气温,下降,了。",
        illustrationRes = 0,
        audioToSpeak = "气温下降了。"
    ),

    Exercise(
        id = "u75_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harganya turun cukup banyak.",
        targetHanzi = "价格 降 了 不少。",
        targetPinyin = "Jiàgé jiàng le bùshǎo.",
        wordChips = listOf("了:le", "不少。:bùshǎo.", "价格:Jiàgé", "降:jiàng"),
        correctAnswer = "价格,降,了,不少。",
        audioToSpeak = "价格降了不少。"
    )
)

val bab75Stage4Part2Exercises = listOf(
    Exercise(
        id = "u75_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降低",
        targetPinyin = "jiàngdī",
        targetTranslation = "Menurunkan biaya",
        correctAnswer = "Menurunkan biaya",
        audioToSpeak = "降低",
        pictureOptions = listOf(
            PictureOption("u75_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u75_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u75_s4_p2_opt1_1", "Menurunkan biaya", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u75_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下降",
        targetPinyin = "xiàjiàng",
        targetTranslation = "Menurun / turun",
        correctAnswer = "Menurun / turun",
        audioToSpeak = "下降",
        pictureOptions = listOf(
            PictureOption("u75_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u75_s4_p2_opt2_1", "Menurun / turun", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u75_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u75_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降",
        targetPinyin = "jiàng",
        targetTranslation = "Turun / menurunkan",
        correctAnswer = "Turun / menurunkan",
        audioToSpeak = "降",
        pictureOptions = listOf(
            PictureOption("u75_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u75_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u75_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u75_s4_p2_q3_pc1_opt4", "Turun / menurunkan", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u75_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s4_p2_m3_1", "降", "jiàng", "Turun / menurunkan"),
            MatchPairItem("u75_s4_p2_m3_2", "降低", "jiàngdī", "Menurunkan biaya"),
            MatchPairItem("u75_s4_p2_m3_3", "下降", "xiàjiàng", "Menurun / turun")
        )
    ),

    Exercise(
        id = "u75_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menurunkan biaya",
        sentenceWithBlank = "降低 (________)",
        targetHanzi = "降低",
        targetPinyin = "jiàngdī",
        correctAnswer = "jiangdi",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "d", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "降低"
    ),

    Exercise(
        id = "u75_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menurun / turun",
        sentenceWithBlank = "下降 (________)",
        targetHanzi = "下降",
        targetPinyin = "xiàjiàng",
        correctAnswer = "xiajiang",
        keyboardKeys = listOf("x", "i", "a", "j", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "下降"
    ),

    Exercise(
        id = "u75_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 正在 想 办法 降低 成本。",
        targetPinyin = "Gōngsī zhèngzài xiǎng bànfǎ jiàngdī chéngběn.",
        targetTranslation = "Perusahaan sedang mencari cara untuk menurunkan biaya.",
        correctAnswer = "Perusahaan sedang mencari cara untuk menurunkan biaya.",
        audioToSpeak = "公司正在想办法降低成本。",
        options = listOf(
            "Perusahaan sedang mencari cara untuk menurunkan biaya.",
            "Kita harus mengurangi penggunaan plastik.",
            "Banyak berolahraga dapat meringankan stres kerja.",
            "Suhu udaranya turun."
        )
    ),

    Exercise(
        id = "u75_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "最近 几天 温度 明显 下降 了。",
        targetPinyin = "Zuìjìn jǐtiān wēndù míngxiǎn xiàjiàng le.",
        targetTranslation = "Beberapa hari terakhir suhu turun dengan jelas.",
        correctAnswer = "Beberapa hari terakhir suhu turun dengan jelas.",
        illustrationRes = 0,
        audioToSpeak = "最近几天温度明显下降了。",
        options = listOf(
            "Beberapa hari terakhir suhu turun dengan jelas.",
            "Sepuluh dikurangi tiga sama dengan tujuh.",
            "Hari ini lima derajat di bawah nol.",
            "Dompetmu jatuh di lantai."
        )
    ),

    Exercise(
        id = "u75_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan sedang mencari cara untuk menurunkan biaya.",
        targetHanzi = "公司 正在 想 办法 降低 成本。",
        targetPinyin = "Gōngsī zhèngzài xiǎng bànfǎ jiàngdī chéngběn.",
        wordChips = listOf("成本。:chéngběn.", "办法:bànfǎ", "想:xiǎng", "公司:Gōngsī", "正在:zhèngzài", "降低:jiàngdī"),
        correctAnswer = "公司,正在,想,办法,降低,成本。",
        illustrationRes = 0,
        audioToSpeak = "公司正在想办法降低成本。"
    ),

    Exercise(
        id = "u75_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa hari terakhir suhu turun dengan jelas.",
        targetHanzi = "最近 几天 温度 明显 下降 了。",
        targetPinyin = "Zuìjìn jǐtiān wēndù míngxiǎn xiàjiàng le.",
        wordChips = listOf("几天:jǐtiān", "最近:Zuìjìn", "了。:le.", "明显:míngxiǎn", "下降:xiàjiàng", "温度:wēndù"),
        correctAnswer = "最近,几天,温度,明显,下降,了。",
        audioToSpeak = "最近几天温度明显下降了。"
    )
)
