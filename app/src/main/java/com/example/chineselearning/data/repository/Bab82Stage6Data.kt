package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage6Part1Exercises = listOf(
    Exercise(
        id = "u82_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雨终于停了。",
        targetPinyin = "Yǔ zhōngyú tíng le.",
        targetTranslation = "Hujannya akhirnya berhenti.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("停:tíng", "了。:le.", "雨:Yǔ", "终于:zhōngyú"),
        correctAnswer = "雨,终于,停,了。",
        audioToSpeak = "雨终于停了。"
    ),
    Exercise(
        id = "u82_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请停止说话。",
        targetPinyin = "Qǐng tíngzhǐ shuōhuà.",
        targetTranslation = "Tolong berhenti berbicara.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("停止:tíngzhǐ", "请:Qǐng", "说话。:shuōhuà."),
        correctAnswer = "请,停止,说话。",
        audioToSpeak = "请停止说话。"
    ),
    Exercise(
        id = "u82_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雨终于停了。",
        targetPinyin = "Yǔ zhōngyú tíng le.",
        targetTranslation = "Hujannya akhirnya berhenti.",
        sentenceWithBlank = "____ 终于 停 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雨:Yǔ", "了。:le.", "停:tíng", "终于:zhōngyú"),
        correctAnswer = "雨,了。",
        audioToSpeak = "雨终于停了。"
    ),
    Exercise(
        id = "u82_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请停止说话。",
        targetPinyin = "Qǐng tíngzhǐ shuōhuà.",
        targetTranslation = "Tolong berhenti berbicara.",
        sentenceWithBlank = "____ 停止 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "说话。:shuōhuà.", "停止:tíngzhǐ", "停:tíng"),
        correctAnswer = "请,说话。",
        audioToSpeak = "请停止说话。"
    ),
    Exercise(
        id = "u82_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停",
        targetPinyin = "tíng",
        targetTranslation = "Berhenti",
        correctAnswer = "Berhenti",
        audioToSpeak = "停",
        pictureOptions = listOf(
            PictureOption("u82_s6_p1_opt1_1", "Berhenti", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u82_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u82_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u82_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u82_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停止",
        targetPinyin = "tíngzhǐ",
        targetTranslation = "Berhenti / menghentikan",
        correctAnswer = "Berhenti / menghentikan",
        audioToSpeak = "停止",
        pictureOptions = listOf(
            PictureOption("u82_s6_p1_opt2_4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u82_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u82_s6_p1_opt2_1", "Berhenti / menghentikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u82_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u82_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快速",
        targetPinyin = "kuàisù",
        targetTranslation = "Cepat / kilat",
        correctAnswer = "Cepat / kilat",
        audioToSpeak = "快速",
        pictureOptions = listOf(
            PictureOption("u82_s6_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u82_s6_p1_q3_pc1_opt1", "Cepat / kilat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s6_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u82_s6_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u82_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s6_p1_m3_1", "停", "tíng", "Berhenti"),
            MatchPairItem("u82_s6_p1_m3_2", "停止", "tíngzhǐ", "Berhenti / menghentikan"),
            MatchPairItem("u82_s6_p1_m3_3", "快速", "kuàisù", "Cepat / kilat")
        )
    ),

    Exercise(
        id = "u82_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berhenti",
        sentenceWithBlank = "停 (________)",
        targetHanzi = "停",
        targetPinyin = "tíng",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g", "a", "e", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "停"
    ),

    Exercise(
        id = "u82_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berhenti / menghentikan",
        sentenceWithBlank = "停止 (________)",
        targetHanzi = "停止",
        targetPinyin = "tíngzhǐ",
        correctAnswer = "tingzhi",
        keyboardKeys = listOf("t", "i", "n", "g", "z", "h", "a", "e", "o", "u", "s", "l"),
        audioToSpeak = "停止"
    ),

    Exercise(
        id = "u82_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨 终于 停 了。",
        targetPinyin = "Yǔ zhōngyú tíng le.",
        targetTranslation = "Hujannya akhirnya berhenti.",
        correctAnswer = "Hujannya akhirnya berhenti.",
        audioToSpeak = "雨终于停了。",
        options = listOf(
            "Hujannya akhirnya berhenti.",
            "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
            "Di jalan tol tidak boleh berhenti parkir.",
            "Kecepatan larinya lebih cepat daripada saya."
        )
    ),

    Exercise(
        id = "u82_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 停止 说话。",
        targetPinyin = "Qǐng tíngzhǐ shuōhuà.",
        targetTranslation = "Tolong berhenti berbicara.",
        correctAnswer = "Tolong berhenti berbicara.",
        illustrationRes = 0,
        audioToSpeak = "请停止说话。",
        options = listOf(
            "Tolong berhenti berbicara.",
            "Hujannya akhirnya berhenti.",
            "Kota ini sedang berkembang dengan cepat.",
            "Di depan lampu merah, cepat berhenti."
        )
    ),

    Exercise(
        id = "u82_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujannya akhirnya berhenti.",
        targetHanzi = "雨 终于 停 了。",
        targetPinyin = "Yǔ zhōngyú tíng le.",
        wordChips = listOf("停:tíng", "了。:le.", "雨:Yǔ", "终于:zhōngyú"),
        correctAnswer = "雨,终于,停,了。",
        illustrationRes = 0,
        audioToSpeak = "雨终于停了。"
    ),

    Exercise(
        id = "u82_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong berhenti berbicara.",
        targetHanzi = "请 停止 说话。",
        targetPinyin = "Qǐng tíngzhǐ shuōhuà.",
        wordChips = listOf("停止:tíngzhǐ", "请:Qǐng", "说话。:shuōhuà."),
        correctAnswer = "请,停止,说话。",
        audioToSpeak = "请停止说话。"
    )
)

val bab82Stage6Part2Exercises = listOf(
    Exercise(
        id = "u82_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停止",
        targetPinyin = "tíngzhǐ",
        targetTranslation = "Berhenti / menghentikan",
        correctAnswer = "Berhenti / menghentikan",
        audioToSpeak = "停止",
        pictureOptions = listOf(
            PictureOption("u82_s6_p2_opt1_1", "Berhenti / menghentikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u82_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u82_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u82_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u82_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快速",
        targetPinyin = "kuàisù",
        targetTranslation = "Cepat / kilat",
        correctAnswer = "Cepat / kilat",
        audioToSpeak = "快速",
        pictureOptions = listOf(
            PictureOption("u82_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u82_s6_p2_opt2_1", "Cepat / kilat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u82_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u82_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停",
        targetPinyin = "tíng",
        targetTranslation = "Berhenti",
        correctAnswer = "Berhenti",
        audioToSpeak = "停",
        pictureOptions = listOf(
            PictureOption("u82_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u82_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u82_s6_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u82_s6_p2_q3_pc1_opt2", "Berhenti", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u82_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s6_p2_m3_1", "停", "tíng", "Berhenti"),
            MatchPairItem("u82_s6_p2_m3_2", "停止", "tíngzhǐ", "Berhenti / menghentikan"),
            MatchPairItem("u82_s6_p2_m3_3", "快速", "kuàisù", "Cepat / kilat")
        )
    ),

    Exercise(
        id = "u82_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berhenti / menghentikan",
        sentenceWithBlank = "停止 (________)",
        targetHanzi = "停止",
        targetPinyin = "tíngzhǐ",
        correctAnswer = "tingzhi",
        keyboardKeys = listOf("t", "i", "n", "g", "z", "h", "a", "e", "o", "u", "s", "l"),
        audioToSpeak = "停止"
    ),

    Exercise(
        id = "u82_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cepat / kilat",
        sentenceWithBlank = "快速 (________)",
        targetHanzi = "快速",
        targetPinyin = "kuàisù",
        correctAnswer = "kuaisu",
        keyboardKeys = listOf("k", "u", "a", "i", "s", "e", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "快速"
    ),

    Exercise(
        id = "u82_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 正在 快速 发展。",
        targetPinyin = "Zhèzuò chéngshì zhèngzài kuàisù fāzhǎn.",
        targetTranslation = "Kota ini sedang berkembang dengan cepat.",
        correctAnswer = "Kota ini sedang berkembang dengan cepat.",
        audioToSpeak = "这座城市正在快速发展。",
        options = listOf(
            "Kota ini sedang berkembang dengan cepat.",
            "Di jalan tol tidak boleh berhenti parkir.",
            "Kecepatan larinya lebih cepat daripada saya.",
            "Apakah di sini boleh parkir?"
        )
    ),

    Exercise(
        id = "u82_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 是 红灯， 快 停 下来。",
        targetPinyin = "Qiánmiàn shì hóngdēng, kuài tíng xiàlái.",
        targetTranslation = "Di depan lampu merah, cepat berhenti.",
        correctAnswer = "Di depan lampu merah, cepat berhenti.",
        illustrationRes = 0,
        audioToSpeak = "前面是红灯，快停下来。",
        options = listOf(
            "Di depan lampu merah, cepat berhenti.",
            "Tolong berhenti berbicara.",
            "Kota ini sedang berkembang dengan cepat.",
            "Selamat malam, sampai jumpa besok!"
        )
    ),

    Exercise(
        id = "u82_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini sedang berkembang dengan cepat.",
        targetHanzi = "这座 城市 正在 快速 发展。",
        targetPinyin = "Zhèzuò chéngshì zhèngzài kuàisù fāzhǎn.",
        wordChips = listOf("城市:chéngshì", "这座:Zhèzuò", "发展。:fāzhǎn.", "正在:zhèngzài", "快速:kuàisù"),
        correctAnswer = "这座,城市,正在,快速,发展。",
        illustrationRes = 0,
        audioToSpeak = "这座城市正在快速发展。"
    ),

    Exercise(
        id = "u82_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan lampu merah, cepat berhenti.",
        targetHanzi = "前面 是 红灯， 快 停 下来。",
        targetPinyin = "Qiánmiàn shì hóngdēng, kuài tíng xiàlái.",
        wordChips = listOf("是:shì", "红灯，:hóngdēng,", "下来。:xiàlái.", "停:tíng", "快:kuài", "前面:Qiánmiàn"),
        correctAnswer = "前面,是,红灯，,快,停,下来。",
        audioToSpeak = "前面是红灯，快停下来。"
    )
)
