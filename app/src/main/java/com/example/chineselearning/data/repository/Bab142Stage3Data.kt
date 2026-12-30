package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab142Stage3Part1Exercises = listOf(
    Exercise(
        id = "u142_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个味道很独特。",
        targetPinyin = "Zhège wèidào hěn dútè.",
        targetTranslation = "Rasanya sangat unik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "独特。:dútè.", "很:hěn", "味道:wèidào"),
        correctAnswer = "这个,味道,很,独特。",
        audioToSpeak = "这个味道很独特。"
    ),
    Exercise(
        id = "u142_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "两件事性质不同。",
        targetPinyin = "Liǎngjiàn shì xìngzhì bùtóng.",
        targetTranslation = "Sifat kedua hal ini berbeda.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("性质:xìngzhì", "不同。:bùtóng.", "两件:Liǎngjiàn", "事:shì"),
        correctAnswer = "两件,事,性质,不同。",
        audioToSpeak = "两件事性质不同。"
    ),
    Exercise(
        id = "u142_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个味道很独特。",
        targetPinyin = "Zhège wèidào hěn dútè.",
        targetTranslation = "Rasanya sangat unik.",
        sentenceWithBlank = "____ 味道 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "独特。:dútè.", "很:hěn", "味道:wèidào"),
        correctAnswer = "这个,独特。",
        audioToSpeak = "这个味道很独特。"
    ),
    Exercise(
        id = "u142_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "两件事性质不同。",
        targetPinyin = "Liǎngjiàn shì xìngzhì bùtóng.",
        targetTranslation = "Sifat kedua hal ini berbeda.",
        sentenceWithBlank = "____ 事 性质 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("两件:Liǎngjiàn", "不同。:bùtóng.", "性质:xìngzhì", "事:shì"),
        correctAnswer = "两件,不同。",
        audioToSpeak = "两件事性质不同。"
    ),
    Exercise(
        id = "u142_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本质",
        targetPinyin = "běnzhì",
        targetTranslation = "hakikat, esensi",
        correctAnswer = "hakikat, esensi",
        audioToSpeak = "本质",
        pictureOptions = listOf(
            PictureOption("u142_s3_p1_opt1_1", "hakikat, esensi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u142_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u142_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u142_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u142_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性质",
        targetPinyin = "xìngzhì",
        targetTranslation = "sifat, karakteristik",
        correctAnswer = "sifat, karakteristik",
        audioToSpeak = "性质",
        pictureOptions = listOf(
            PictureOption("u142_s3_p1_opt2_1", "sifat, karakteristik", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u142_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u142_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u142_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独特",
        targetPinyin = "dútè",
        targetTranslation = "unik, khas",
        correctAnswer = "unik, khas",
        audioToSpeak = "独特",
        pictureOptions = listOf(
            PictureOption("u142_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u142_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u142_s3_p1_q3_pc1_opt2", "unik, khas", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u142_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s3_p1_m3_1", "本质", "běnzhì", "hakikat, esensi"),
            MatchPairItem("u142_s3_p1_m3_2", "性质", "xìngzhì", "sifat, karakteristik"),
            MatchPairItem("u142_s3_p1_m3_3", "独特", "dútè", "unik, khas")
        )
    ),

    Exercise(
        id = "u142_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hakikat, esensi",
        sentenceWithBlank = "本质 (________)",
        targetHanzi = "本质",
        targetPinyin = "běnzhì",
        correctAnswer = "benzhi",
        keyboardKeys = listOf("b", "e", "n", "z", "h", "i", "a", "o", "u", "g", "s", "t"),
        audioToSpeak = "本质"
    ),

    Exercise(
        id = "u142_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sifat, karakteristik",
        sentenceWithBlank = "性质 (________)",
        targetHanzi = "性质",
        targetPinyin = "xìngzhì",
        correctAnswer = "xingzhi",
        keyboardKeys = listOf("x", "i", "n", "g", "z", "h", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "性质"
    ),

    Exercise(
        id = "u142_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 味道 很 独特。",
        targetPinyin = "Zhège wèidào hěn dútè.",
        targetTranslation = "Rasanya sangat unik.",
        correctAnswer = "Rasanya sangat unik.",
        audioToSpeak = "这个味道很独特。",
        options = listOf(
            "Rasanya sangat unik.",
            "Susu sebaiknya disimpan di dalam kulkas.",
            "Sifat kedua hal ini berbeda.",
            "Kita harus melihat hakikat masalah dengan jelas."
        )
    ),

    Exercise(
        id = "u142_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "两件 事 性质 不同。",
        targetPinyin = "Liǎngjiàn shì xìngzhì bùtóng.",
        targetTranslation = "Sifat kedua hal ini berbeda.",
        correctAnswer = "Sifat kedua hal ini berbeda.",
        illustrationRes = 0,
        audioToSpeak = "两件事性质不同。",
        options = listOf(
            "Sifat kedua hal ini berbeda.",
            "Ponsel baru fungsinya sangat banyak.",
            "Kakak perempuan sangat terampil.",
            "Setiap tahap perlu diperiksa dengan teliti."
        )
    ),

    Exercise(
        id = "u142_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rasanya sangat unik.",
        targetHanzi = "这个 味道 很 独特。",
        targetPinyin = "Zhège wèidào hěn dútè.",
        wordChips = listOf("这个:Zhège", "独特。:dútè.", "很:hěn", "味道:wèidào"),
        correctAnswer = "这个,味道,很,独特。",
        illustrationRes = 0,
        audioToSpeak = "这个味道很独特。"
    ),

    Exercise(
        id = "u142_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sifat kedua hal ini berbeda.",
        targetHanzi = "两件 事 性质 不同。",
        targetPinyin = "Liǎngjiàn shì xìngzhì bùtóng.",
        wordChips = listOf("性质:xìngzhì", "不同。:bùtóng.", "两件:Liǎngjiàn", "事:shì"),
        correctAnswer = "两件,事,性质,不同。",
        audioToSpeak = "两件事性质不同。"
    )
)

val bab142Stage3Part2Exercises = listOf(
    Exercise(
        id = "u142_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性质",
        targetPinyin = "xìngzhì",
        targetTranslation = "sifat, karakteristik",
        correctAnswer = "sifat, karakteristik",
        audioToSpeak = "性质",
        pictureOptions = listOf(
            PictureOption("u142_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u142_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u142_s3_p2_opt1_1", "sifat, karakteristik", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u142_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独特",
        targetPinyin = "dútè",
        targetTranslation = "unik, khas",
        correctAnswer = "unik, khas",
        audioToSpeak = "独特",
        pictureOptions = listOf(
            PictureOption("u142_s3_p2_opt2_1", "unik, khas", "", R.drawable.art_person_single, true),
            PictureOption("u142_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u142_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u142_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本质",
        targetPinyin = "běnzhì",
        targetTranslation = "hakikat, esensi",
        correctAnswer = "hakikat, esensi",
        audioToSpeak = "本质",
        pictureOptions = listOf(
            PictureOption("u142_s3_p2_q3_pc1_opt1", "hakikat, esensi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u142_s3_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u142_s3_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u142_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u142_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s3_p2_m3_1", "本质", "běnzhì", "hakikat, esensi"),
            MatchPairItem("u142_s3_p2_m3_2", "性质", "xìngzhì", "sifat, karakteristik"),
            MatchPairItem("u142_s3_p2_m3_3", "独特", "dútè", "unik, khas")
        )
    ),

    Exercise(
        id = "u142_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sifat, karakteristik",
        sentenceWithBlank = "性质 (________)",
        targetHanzi = "性质",
        targetPinyin = "xìngzhì",
        correctAnswer = "xingzhi",
        keyboardKeys = listOf("x", "i", "n", "g", "z", "h", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "性质"
    ),

    Exercise(
        id = "u142_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unik, khas",
        sentenceWithBlank = "独特 (________)",
        targetHanzi = "独特",
        targetPinyin = "dútè",
        correctAnswer = "dute",
        keyboardKeys = listOf("d", "u", "t", "e", "a", "i", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "独特"
    ),

    Exercise(
        id = "u142_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 看清 问题 的 本质。",
        targetPinyin = "Wǒmen yào kànqīng wèntí de běnzhì.",
        targetTranslation = "Kita harus melihat hakikat masalah dengan jelas.",
        correctAnswer = "Kita harus melihat hakikat masalah dengan jelas.",
        audioToSpeak = "我们要看清问题的本质。",
        options = listOf(
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Rasanya sangat unik.",
            "Sifat kedua hal ini berbeda.",
            "Kota ini memiliki keindahan yang unik."
        )
    ),

    Exercise(
        id = "u142_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这座 城市 有 独特 的 美。",
        targetPinyin = "Zhèzuò chéngshì yǒu dútè de měi.",
        targetTranslation = "Kota ini memiliki keindahan yang unik.",
        correctAnswer = "Kota ini memiliki keindahan yang unik.",
        illustrationRes = 0,
        audioToSpeak = "这座城市有独特的美。",
        options = listOf(
            "Kota ini memiliki keindahan yang unik.",
            "Kakak perempuan sangat terampil.",
            "Setiap tahap perlu diperiksa dengan teliti.",
            "Dia tidak hanya pintar tetapi juga sangat cakap."
        )
    ),

    Exercise(
        id = "u142_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus melihat hakikat masalah dengan jelas.",
        targetHanzi = "我们 要 看清 问题 的 本质。",
        targetPinyin = "Wǒmen yào kànqīng wèntí de běnzhì.",
        wordChips = listOf("看清:kànqīng", "的:de", "本质。:běnzhì.", "要:yào", "我们:Wǒmen", "问题:wèntí"),
        correctAnswer = "我们,要,看清,问题,的,本质。",
        illustrationRes = 0,
        audioToSpeak = "我们要看清问题的本质。"
    ),

    Exercise(
        id = "u142_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota ini memiliki keindahan yang unik.",
        targetHanzi = "这座 城市 有 独特 的 美。",
        targetPinyin = "Zhèzuò chéngshì yǒu dútè de měi.",
        wordChips = listOf("有:yǒu", "的:de", "美。:měi.", "城市:chéngshì", "这座:Zhèzuò", "独特:dútè"),
        correctAnswer = "这座,城市,有,独特,的,美。",
        audioToSpeak = "这座城市有独特的美。"
    )
)
