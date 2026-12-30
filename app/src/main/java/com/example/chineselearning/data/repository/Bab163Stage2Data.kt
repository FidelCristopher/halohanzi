package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage2Part1Exercises = listOf(
    Exercise(
        id = "u163_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机软件需要更新。",
        targetPinyin = "Shǒujī ruǎnjiàn xūyào gēngxīn.",
        targetTranslation = "Aplikasi ponsel perlu diperbarui.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("需要:xūyào", "手机:Shǒujī", "更新。:gēngxīn.", "软件:ruǎnjiàn"),
        correctAnswer = "手机,软件,需要,更新。",
        audioToSpeak = "手机软件需要更新。"
    ),
    Exercise(
        id = "u163_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要不断创新。",
        targetPinyin = "Wǒmen yào búduàn chuàngxīn.",
        targetTranslation = "Kita harus terus berinovasi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "不断:búduàn", "我们:Wǒmen", "创新。:chuàngxīn."),
        correctAnswer = "我们,要,不断,创新。",
        audioToSpeak = "我们要不断创新。"
    ),
    Exercise(
        id = "u163_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机软件需要更新。",
        targetPinyin = "Shǒujī ruǎnjiàn xūyào gēngxīn.",
        targetTranslation = "Aplikasi ponsel perlu diperbarui.",
        sentenceWithBlank = "____ 软件 需要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "更新。:gēngxīn.", "需要:xūyào", "软件:ruǎnjiàn"),
        correctAnswer = "手机,更新。",
        audioToSpeak = "手机软件需要更新。"
    ),
    Exercise(
        id = "u163_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要不断创新。",
        targetPinyin = "Wǒmen yào búduàn chuàngxīn.",
        targetTranslation = "Kita harus terus berinovasi.",
        sentenceWithBlank = "____ 要 不断 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "创新。:chuàngxīn.", "要:yào", "不断:búduàn"),
        correctAnswer = "我们,创新。",
        audioToSpeak = "我们要不断创新。"
    ),
    Exercise(
        id = "u163_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创新",
        targetPinyin = "chuàngxīn",
        targetTranslation = "Inovasi / berinovasi",
        correctAnswer = "Inovasi / berinovasi",
        audioToSpeak = "创新",
        pictureOptions = listOf(
            PictureOption("u163_s2_p1_opt1_1", "Inovasi / berinovasi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u163_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u163_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u163_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u163_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更新",
        targetPinyin = "gēngxīn",
        targetTranslation = "Memperbarui",
        correctAnswer = "Memperbarui",
        audioToSpeak = "更新",
        pictureOptions = listOf(
            PictureOption("u163_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u163_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u163_s2_p1_opt2_1", "Memperbarui", "", R.drawable.art_edu_notebook, true),
            PictureOption("u163_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u163_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扩大",
        targetPinyin = "kuòdà",
        targetTranslation = "Memperluas",
        correctAnswer = "Memperluas",
        audioToSpeak = "扩大",
        pictureOptions = listOf(
            PictureOption("u163_s2_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u163_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u163_s2_p1_q3_pc1_opt2", "Memperluas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u163_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u163_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s2_p1_m3_1", "创新", "chuàngxīn", "Inovasi / berinovasi"),
            MatchPairItem("u163_s2_p1_m3_2", "更新", "gēngxīn", "Memperbarui"),
            MatchPairItem("u163_s2_p1_m3_3", "扩大", "kuòdà", "Memperluas")
        )
    ),

    Exercise(
        id = "u163_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Inovasi / berinovasi",
        sentenceWithBlank = "创新 (________)",
        targetHanzi = "创新",
        targetPinyin = "chuàngxīn",
        correctAnswer = "chuangxin",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "x", "i", "e", "o", "s", "t"),
        audioToSpeak = "创新"
    ),

    Exercise(
        id = "u163_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperbarui",
        sentenceWithBlank = "更新 (________)",
        targetHanzi = "更新",
        targetPinyin = "gēngxīn",
        correctAnswer = "gengxin",
        keyboardKeys = listOf("g", "e", "n", "x", "i", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "更新"
    ),

    Exercise(
        id = "u163_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 软件 需要 更新。",
        targetPinyin = "Shǒujī ruǎnjiàn xūyào gēngxīn.",
        targetTranslation = "Aplikasi ponsel perlu diperbarui.",
        correctAnswer = "Aplikasi ponsel perlu diperbarui.",
        audioToSpeak = "手机软件需要更新。",
        options = listOf(
            "Aplikasi ponsel perlu diperbarui.",
            "Perusahaan ini memutuskan memperluas skala usaha.",
            "Situs web ini selalu diperbarui setiap hari.",
            "Dia adalah lawan yang sangat kuat."
        )
    ),

    Exercise(
        id = "u163_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 不断 创新。",
        targetPinyin = "Wǒmen yào búduàn chuàngxīn.",
        targetTranslation = "Kita harus terus berinovasi.",
        correctAnswer = "Kita harus terus berinovasi.",
        illustrationRes = 0,
        audioToSpeak = "我们要不断创新。",
        options = listOf(
            "Kita harus terus berinovasi.",
            "Kami memiliki banyak keunggulan.",
            "Dua anak itu jangan berebut mainan.",
            "Bisa berbahasa Mandarin adalah keunggulan saya."
        )
    ),

    Exercise(
        id = "u163_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aplikasi ponsel perlu diperbarui.",
        targetHanzi = "手机 软件 需要 更新。",
        targetPinyin = "Shǒujī ruǎnjiàn xūyào gēngxīn.",
        wordChips = listOf("需要:xūyào", "手机:Shǒujī", "更新。:gēngxīn.", "软件:ruǎnjiàn"),
        correctAnswer = "手机,软件,需要,更新。",
        illustrationRes = 0,
        audioToSpeak = "手机软件需要更新。"
    ),

    Exercise(
        id = "u163_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus terus berinovasi.",
        targetHanzi = "我们 要 不断 创新。",
        targetPinyin = "Wǒmen yào búduàn chuàngxīn.",
        wordChips = listOf("要:yào", "不断:búduàn", "我们:Wǒmen", "创新。:chuàngxīn."),
        correctAnswer = "我们,要,不断,创新。",
        audioToSpeak = "我们要不断创新。"
    )
)

val bab163Stage2Part2Exercises = listOf(
    Exercise(
        id = "u163_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更新",
        targetPinyin = "gēngxīn",
        targetTranslation = "Memperbarui",
        correctAnswer = "Memperbarui",
        audioToSpeak = "更新",
        pictureOptions = listOf(
            PictureOption("u163_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u163_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u163_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u163_s2_p2_opt1_1", "Memperbarui", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u163_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扩大",
        targetPinyin = "kuòdà",
        targetTranslation = "Memperluas",
        correctAnswer = "Memperluas",
        audioToSpeak = "扩大",
        pictureOptions = listOf(
            PictureOption("u163_s2_p2_opt2_1", "Memperluas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u163_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u163_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u163_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u163_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创新",
        targetPinyin = "chuàngxīn",
        targetTranslation = "Inovasi / berinovasi",
        correctAnswer = "Inovasi / berinovasi",
        audioToSpeak = "创新",
        pictureOptions = listOf(
            PictureOption("u163_s2_p2_q3_pc1_opt2", "Inovasi / berinovasi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u163_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u163_s2_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u163_s2_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u163_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s2_p2_m3_1", "创新", "chuàngxīn", "Inovasi / berinovasi"),
            MatchPairItem("u163_s2_p2_m3_2", "更新", "gēngxīn", "Memperbarui"),
            MatchPairItem("u163_s2_p2_m3_3", "扩大", "kuòdà", "Memperluas")
        )
    ),

    Exercise(
        id = "u163_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperbarui",
        sentenceWithBlank = "更新 (________)",
        targetHanzi = "更新",
        targetPinyin = "gēngxīn",
        correctAnswer = "gengxin",
        keyboardKeys = listOf("g", "e", "n", "x", "i", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "更新"
    ),

    Exercise(
        id = "u163_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperluas",
        sentenceWithBlank = "扩大 (________)",
        targetHanzi = "扩大",
        targetPinyin = "kuòdà",
        correctAnswer = "kuoda",
        keyboardKeys = listOf("k", "u", "o", "d", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "扩大"
    ),

    Exercise(
        id = "u163_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 公司 决定 扩大 规模。",
        targetPinyin = "Zhè jiā gōngsī juédìng kuòdà guīmó.",
        targetTranslation = "Perusahaan ini memutuskan memperluas skala usaha.",
        correctAnswer = "Perusahaan ini memutuskan memperluas skala usaha.",
        audioToSpeak = "这家公司决定扩大规模。",
        options = listOf(
            "Perusahaan ini memutuskan memperluas skala usaha.",
            "Situs web ini selalu diperbarui setiap hari.",
            "Dia adalah lawan yang sangat kuat.",
            "Kami memiliki banyak keunggulan."
        )
    ),

    Exercise(
        id = "u163_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 网站 每天 都 会 更新。",
        targetPinyin = "Zhège wǎngzhàn měitiān dōu huì gēngxīn.",
        targetTranslation = "Situs web ini selalu diperbarui setiap hari.",
        correctAnswer = "Situs web ini selalu diperbarui setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "这个网站每天都会更新。",
        options = listOf(
            "Situs web ini selalu diperbarui setiap hari.",
            "Dua anak itu jangan berebut mainan.",
            "Bisa berbahasa Mandarin adalah keunggulan saya.",
            "Saya suka tantangan baru."
        )
    ),

    Exercise(
        id = "u163_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan ini memutuskan memperluas skala usaha.",
        targetHanzi = "这 家 公司 决定 扩大 规模。",
        targetPinyin = "Zhè jiā gōngsī juédìng kuòdà guīmó.",
        wordChips = listOf("家:jiā", "这:Zhè", "决定:juédìng", "公司:gōngsī", "规模。:guīmó.", "扩大:kuòdà"),
        correctAnswer = "这,家,公司,决定,扩大,规模。",
        illustrationRes = 0,
        audioToSpeak = "这家公司决定扩大规模。"
    ),

    Exercise(
        id = "u163_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Situs web ini selalu diperbarui setiap hari.",
        targetHanzi = "这个 网站 每天 都 会 更新。",
        targetPinyin = "Zhège wǎngzhàn měitiān dōu huì gēngxīn.",
        wordChips = listOf("这个:Zhège", "网站:wǎngzhàn", "都:dōu", "每天:měitiān", "更新。:gēngxīn.", "会:huì"),
        correctAnswer = "这个,网站,每天,都,会,更新。",
        audioToSpeak = "这个网站每天都会更新。"
    )
)
