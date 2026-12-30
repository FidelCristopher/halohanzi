package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab127Stage1Part1Exercises = listOf(
    Exercise(
        id = "u127_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的坐姿很好看。",
        targetPinyin = "Nǐde zuòzī hěn hǎokàn.",
        targetTranslation = "Postur dudukmu sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好看。:hǎokàn.", "你的:Nǐde", "很:hěn", "坐姿:zuòzī"),
        correctAnswer = "你的,坐姿,很,好看。",
        audioToSpeak = "你的坐姿很好看。"
    ),
    Exercise(
        id = "u127_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他摇了摇头。",
        targetPinyin = "Tā yáo le yáotóu.",
        targetTranslation = "Dia menggelengkan kepala.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "他:Tā", "摇头。:yáotóu.", "摇:yáo"),
        correctAnswer = "他,摇,了,摇头。",
        audioToSpeak = "他摇了摇头。"
    ),
    Exercise(
        id = "u127_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的坐姿很好看。",
        targetPinyin = "Nǐde zuòzī hěn hǎokàn.",
        targetTranslation = "Postur dudukmu sangat bagus.",
        sentenceWithBlank = "____ 坐姿 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你的:Nǐde", "好看。:hǎokàn.", "很:hěn", "坐姿:zuòzī"),
        correctAnswer = "你的,好看。",
        audioToSpeak = "你的坐姿很好看。"
    ),
    Exercise(
        id = "u127_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他摇了摇头。",
        targetPinyin = "Tā yáo le yáotóu.",
        targetTranslation = "Dia menggelengkan kepala.",
        sentenceWithBlank = "____ 摇 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "摇头。:yáotóu.", "了:le", "摇:yáo"),
        correctAnswer = "他,摇头。",
        audioToSpeak = "他摇了摇头。"
    ),
    Exercise(
        id = "u127_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姿势",
        targetPinyin = "zīshì",
        targetTranslation = "postur, sikap tubuh",
        correctAnswer = "postur, sikap tubuh",
        audioToSpeak = "姿势",
        pictureOptions = listOf(
            PictureOption("u127_s1_p1_opt1_1", "postur, sikap tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u127_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u127_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u127_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u127_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弯",
        targetPinyin = "wān",
        targetTranslation = "membungkuk, melengkung",
        correctAnswer = "membungkuk, melengkung",
        audioToSpeak = "弯",
        pictureOptions = listOf(
            PictureOption("u127_s1_p1_opt2_1", "membungkuk, melengkung", "", R.drawable.art_rel_couple, true),
            PictureOption("u127_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u127_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u127_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u127_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摇",
        targetPinyin = "yáo",
        targetTranslation = "mengguncang, menggeleng",
        correctAnswer = "mengguncang, menggeleng",
        audioToSpeak = "摇",
        pictureOptions = listOf(
            PictureOption("u127_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u127_s1_p1_q3_pc1_opt4", "mengguncang, menggeleng", "", R.drawable.art_fam_home, true),
            PictureOption("u127_s1_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u127_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u127_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s1_p1_m3_1", "姿势", "zīshì", "postur, sikap tubuh"),
            MatchPairItem("u127_s1_p1_m3_2", "弯", "wān", "membungkuk, melengkung"),
            MatchPairItem("u127_s1_p1_m3_3", "摇", "yáo", "mengguncang, menggeleng")
        )
    ),

    Exercise(
        id = "u127_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "postur, sikap tubuh",
        sentenceWithBlank = "姿势 (________)",
        targetHanzi = "姿势",
        targetPinyin = "zīshì",
        correctAnswer = "zishi",
        keyboardKeys = listOf("z", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "姿势"
    ),

    Exercise(
        id = "u127_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membungkuk, melengkung",
        sentenceWithBlank = "弯 (________)",
        targetHanzi = "弯",
        targetPinyin = "wān",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "弯"
    ),

    Exercise(
        id = "u127_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你的 坐姿 很 好看。",
        targetPinyin = "Nǐde zuòzī hěn hǎokàn.",
        targetTranslation = "Postur dudukmu sangat bagus.",
        correctAnswer = "Postur dudukmu sangat bagus.",
        audioToSpeak = "你的坐姿很好看。",
        options = listOf(
            "Postur dudukmu sangat bagus.",
            "Dia melambaikan tangan sambil tersenyum.",
            "Jangan sentuh segelas air panas ini.",
            "Anak kecil suka mengelus bulu kucing kecil."
        )
    ),

    Exercise(
        id = "u127_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 摇 了 摇头。",
        targetPinyin = "Tā yáo le yáotóu.",
        targetTranslation = "Dia menggelengkan kepala.",
        correctAnswer = "Dia menggelengkan kepala.",
        illustrationRes = 0,
        audioToSpeak = "他摇了摇头。",
        options = listOf(
            "Dia menggelengkan kepala.",
            "Anak kecil suka mengelus bulu kucing kecil.",
            "Saya tadi tidak sengaja menabrak meja.",
            "Polisi menangkap pencuri itu."
        )
    ),

    Exercise(
        id = "u127_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Postur dudukmu sangat bagus.",
        targetHanzi = "你的 坐姿 很 好看。",
        targetPinyin = "Nǐde zuòzī hěn hǎokàn.",
        wordChips = listOf("好看。:hǎokàn.", "你的:Nǐde", "很:hěn", "坐姿:zuòzī"),
        correctAnswer = "你的,坐姿,很,好看。",
        illustrationRes = 0,
        audioToSpeak = "你的坐姿很好看。"
    ),

    Exercise(
        id = "u127_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menggelengkan kepala.",
        targetHanzi = "他 摇 了 摇头。",
        targetPinyin = "Tā yáo le yáotóu.",
        wordChips = listOf("了:le", "他:Tā", "摇头。:yáotóu.", "摇:yáo"),
        correctAnswer = "他,摇,了,摇头。",
        audioToSpeak = "他摇了摇头。"
    )
)

val bab127Stage1Part2Exercises = listOf(
    Exercise(
        id = "u127_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弯",
        targetPinyin = "wān",
        targetTranslation = "membungkuk, melengkung",
        correctAnswer = "membungkuk, melengkung",
        audioToSpeak = "弯",
        pictureOptions = listOf(
            PictureOption("u127_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u127_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u127_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u127_s1_p2_opt1_1", "membungkuk, melengkung", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u127_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摇",
        targetPinyin = "yáo",
        targetTranslation = "mengguncang, menggeleng",
        correctAnswer = "mengguncang, menggeleng",
        audioToSpeak = "摇",
        pictureOptions = listOf(
            PictureOption("u127_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u127_s1_p2_opt2_1", "mengguncang, menggeleng", "", R.drawable.art_fam_home, true),
            PictureOption("u127_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u127_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u127_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姿势",
        targetPinyin = "zīshì",
        targetTranslation = "postur, sikap tubuh",
        correctAnswer = "postur, sikap tubuh",
        audioToSpeak = "姿势",
        pictureOptions = listOf(
            PictureOption("u127_s1_p2_q3_pc1_opt3", "postur, sikap tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u127_s1_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u127_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u127_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u127_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s1_p2_m3_1", "姿势", "zīshì", "postur, sikap tubuh"),
            MatchPairItem("u127_s1_p2_m3_2", "弯", "wān", "membungkuk, melengkung"),
            MatchPairItem("u127_s1_p2_m3_3", "摇", "yáo", "mengguncang, menggeleng")
        )
    ),

    Exercise(
        id = "u127_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membungkuk, melengkung",
        sentenceWithBlank = "弯 (________)",
        targetHanzi = "弯",
        targetPinyin = "wān",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "弯"
    ),

    Exercise(
        id = "u127_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengguncang, menggeleng",
        sentenceWithBlank = "摇 (________)",
        targetHanzi = "摇",
        targetPinyin = "yáo",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "摇"
    ),

    Exercise(
        id = "u127_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写字 时 要 注意 正确 姿势。",
        targetPinyin = "Xiězì shí yào zhùyì zhèngquè zīshì.",
        targetTranslation = "Saat menulis harus memperhatikan postur yang benar.",
        correctAnswer = "Saat menulis harus memperhatikan postur yang benar.",
        audioToSpeak = "写字时要注意正确姿势。",
        options = listOf(
            "Saat menulis harus memperhatikan postur yang benar.",
            "Jangan sentuh segelas air panas ini.",
            "Anak kecil suka mengelus bulu kucing kecil.",
            "Saya tadi tidak sengaja menabrak meja."
        )
    ),

    Exercise(
        id = "u127_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 弯 下 腰 捡起 钥匙。",
        targetPinyin = "Tā wān xià yāo jiǎnqǐ yàoshi.",
        targetTranslation = "Dia membungkukkan badan mengambil kunci.",
        correctAnswer = "Dia membungkukkan badan mengambil kunci.",
        illustrationRes = 0,
        audioToSpeak = "她弯下腰捡起钥匙。",
        options = listOf(
            "Dia membungkukkan badan mengambil kunci.",
            "Saya tadi tidak sengaja menabrak meja.",
            "Polisi menangkap pencuri itu.",
            "Di sini tidak boleh merokok."
        )
    ),

    Exercise(
        id = "u127_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menulis harus memperhatikan postur yang benar.",
        targetHanzi = "写字 时 要 注意 正确 姿势。",
        targetPinyin = "Xiězì shí yào zhùyì zhèngquè zīshì.",
        wordChips = listOf("注意:zhùyì", "写字:Xiězì", "正确:zhèngquè", "姿势。:zīshì.", "要:yào", "时:shí"),
        correctAnswer = "写字,时,要,注意,正确,姿势。",
        illustrationRes = 0,
        audioToSpeak = "写字时要注意正确姿势。"
    ),

    Exercise(
        id = "u127_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia membungkukkan badan mengambil kunci.",
        targetHanzi = "她 弯 下 腰 捡起 钥匙。",
        targetPinyin = "Tā wān xià yāo jiǎnqǐ yàoshi.",
        wordChips = listOf("弯:wān", "钥匙。:yàoshi.", "腰:yāo", "下:xià", "捡起:jiǎnqǐ", "她:Tā"),
        correctAnswer = "她,弯,下,腰,捡起,钥匙。",
        audioToSpeak = "她弯下腰捡起钥匙。"
    )
)
