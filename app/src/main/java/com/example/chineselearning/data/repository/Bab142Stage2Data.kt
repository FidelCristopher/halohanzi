package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab142Stage2Part1Exercises = listOf(
    Exercise(
        id = "u142_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请保存好照片。",
        targetPinyin = "Qǐng bǎocún hǎo zhàopiàn.",
        targetTranslation = "Tolong simpan foto dengan baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "好:hǎo", "保存:bǎocún", "照片。:zhàopiàn."),
        correctAnswer = "请,保存,好,照片。",
        audioToSpeak = "请保存好照片。"
    ),
    Exercise(
        id = "u142_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要确保安全。",
        targetPinyin = "Wǒmen yào quèbǎo ānquán.",
        targetTranslation = "Kita harus memastikan keselamatan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("安全。:ānquán.", "确保:quèbǎo", "我们:Wǒmen", "要:yào"),
        correctAnswer = "我们,要,确保,安全。",
        audioToSpeak = "我们要确保安全。"
    ),
    Exercise(
        id = "u142_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请保存好照片。",
        targetPinyin = "Qǐng bǎocún hǎo zhàopiàn.",
        targetTranslation = "Tolong simpan foto dengan baik.",
        sentenceWithBlank = "____ 保存 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "照片。:zhàopiàn.", "好:hǎo", "保存:bǎocún"),
        correctAnswer = "请,照片。",
        audioToSpeak = "请保存好照片。"
    ),
    Exercise(
        id = "u142_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要确保安全。",
        targetPinyin = "Wǒmen yào quèbǎo ānquán.",
        targetTranslation = "Kita harus memastikan keselamatan.",
        sentenceWithBlank = "____ 要 确保 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "安全。:ānquán.", "确保:quèbǎo", "要:yào"),
        correctAnswer = "我们,安全。",
        audioToSpeak = "我们要确保安全。"
    ),
    Exercise(
        id = "u142_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保",
        targetPinyin = "bǎo",
        targetTranslation = "melindungi, menjaga",
        correctAnswer = "melindungi, menjaga",
        audioToSpeak = "保",
        pictureOptions = listOf(
            PictureOption("u142_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u142_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s2_p1_opt1_1", "melindungi, menjaga", "", R.drawable.art_work_clipboard, true),
            PictureOption("u142_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u142_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保存",
        targetPinyin = "bǎocún",
        targetTranslation = "menyimpan, melestarikan",
        correctAnswer = "menyimpan, melestarikan",
        audioToSpeak = "保存",
        pictureOptions = listOf(
            PictureOption("u142_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u142_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u142_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u142_s2_p1_opt2_1", "menyimpan, melestarikan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u142_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确保",
        targetPinyin = "quèbǎo",
        targetTranslation = "memastikan",
        correctAnswer = "memastikan",
        audioToSpeak = "确保",
        pictureOptions = listOf(
            PictureOption("u142_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u142_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s2_p1_q3_pc1_opt2", "memastikan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u142_s2_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u142_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s2_p1_m3_1", "保", "bǎo", "melindungi, menjaga"),
            MatchPairItem("u142_s2_p1_m3_2", "保存", "bǎocún", "menyimpan, melestarikan"),
            MatchPairItem("u142_s2_p1_m3_3", "确保", "quèbǎo", "memastikan")
        )
    ),

    Exercise(
        id = "u142_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melindungi, menjaga",
        sentenceWithBlank = "保 (________)",
        targetHanzi = "保",
        targetPinyin = "bǎo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "保"
    ),

    Exercise(
        id = "u142_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan, melestarikan",
        sentenceWithBlank = "保存 (________)",
        targetHanzi = "保存",
        targetPinyin = "bǎocún",
        correctAnswer = "baocun",
        keyboardKeys = listOf("b", "a", "o", "c", "u", "n", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "保存"
    ),

    Exercise(
        id = "u142_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 保存 好 照片。",
        targetPinyin = "Qǐng bǎocún hǎo zhàopiàn.",
        targetTranslation = "Tolong simpan foto dengan baik.",
        correctAnswer = "Tolong simpan foto dengan baik.",
        audioToSpeak = "请保存好照片。",
        options = listOf(
            "Tolong simpan foto dengan baik.",
            "Cuaca dingin, perhatikan untuk menjaga kehangatan.",
            "Susu sebaiknya disimpan di dalam kulkas.",
            "Rasanya sangat unik."
        )
    ),

    Exercise(
        id = "u142_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 确保 安全。",
        targetPinyin = "Wǒmen yào quèbǎo ānquán.",
        targetTranslation = "Kita harus memastikan keselamatan.",
        correctAnswer = "Kita harus memastikan keselamatan.",
        illustrationRes = 0,
        audioToSpeak = "我们要确保安全。",
        options = listOf(
            "Kita harus memastikan keselamatan.",
            "Sifat kedua hal ini berbeda.",
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Kota ini memiliki keindahan yang unik."
        )
    ),

    Exercise(
        id = "u142_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong simpan foto dengan baik.",
        targetHanzi = "请 保存 好 照片。",
        targetPinyin = "Qǐng bǎocún hǎo zhàopiàn.",
        wordChips = listOf("请:Qǐng", "好:hǎo", "保存:bǎocún", "照片。:zhàopiàn."),
        correctAnswer = "请,保存,好,照片。",
        illustrationRes = 0,
        audioToSpeak = "请保存好照片。"
    ),

    Exercise(
        id = "u142_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus memastikan keselamatan.",
        targetHanzi = "我们 要 确保 安全。",
        targetPinyin = "Wǒmen yào quèbǎo ānquán.",
        wordChips = listOf("安全。:ānquán.", "确保:quèbǎo", "我们:Wǒmen", "要:yào"),
        correctAnswer = "我们,要,确保,安全。",
        audioToSpeak = "我们要确保安全。"
    )
)

val bab142Stage2Part2Exercises = listOf(
    Exercise(
        id = "u142_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保存",
        targetPinyin = "bǎocún",
        targetTranslation = "menyimpan, melestarikan",
        correctAnswer = "menyimpan, melestarikan",
        audioToSpeak = "保存",
        pictureOptions = listOf(
            PictureOption("u142_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u142_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s2_p2_opt1_1", "menyimpan, melestarikan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u142_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确保",
        targetPinyin = "quèbǎo",
        targetTranslation = "memastikan",
        correctAnswer = "memastikan",
        audioToSpeak = "确保",
        pictureOptions = listOf(
            PictureOption("u142_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u142_s2_p2_opt2_1", "memastikan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u142_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u142_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保",
        targetPinyin = "bǎo",
        targetTranslation = "melindungi, menjaga",
        correctAnswer = "melindungi, menjaga",
        audioToSpeak = "保",
        pictureOptions = listOf(
            PictureOption("u142_s2_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s2_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s2_p2_q3_pc1_opt3", "melindungi, menjaga", "", R.drawable.art_work_clipboard, true),
            PictureOption("u142_s2_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u142_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s2_p2_m3_1", "保", "bǎo", "melindungi, menjaga"),
            MatchPairItem("u142_s2_p2_m3_2", "保存", "bǎocún", "menyimpan, melestarikan"),
            MatchPairItem("u142_s2_p2_m3_3", "确保", "quèbǎo", "memastikan")
        )
    ),

    Exercise(
        id = "u142_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan, melestarikan",
        sentenceWithBlank = "保存 (________)",
        targetHanzi = "保存",
        targetPinyin = "bǎocún",
        correctAnswer = "baocun",
        keyboardKeys = listOf("b", "a", "o", "c", "u", "n", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "保存"
    ),

    Exercise(
        id = "u142_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memastikan",
        sentenceWithBlank = "确保 (________)",
        targetHanzi = "确保",
        targetPinyin = "quèbǎo",
        correctAnswer = "quebao",
        keyboardKeys = listOf("q", "u", "e", "b", "a", "o", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "确保"
    ),

    Exercise(
        id = "u142_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天 冷 要 注意 保 暖。",
        targetPinyin = "Tiān lěng yào zhùyì bǎo nuǎn.",
        targetTranslation = "Cuaca dingin, perhatikan untuk menjaga kehangatan.",
        correctAnswer = "Cuaca dingin, perhatikan untuk menjaga kehangatan.",
        audioToSpeak = "天冷要注意保暖。",
        options = listOf(
            "Cuaca dingin, perhatikan untuk menjaga kehangatan.",
            "Susu sebaiknya disimpan di dalam kulkas.",
            "Rasanya sangat unik.",
            "Sifat kedua hal ini berbeda."
        )
    ),

    Exercise(
        id = "u142_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "牛奶 应该 放 进 冰箱 保存。",
        targetPinyin = "Niúnǎi yīnggāi fàng jìn bīngxiāng bǎocún.",
        targetTranslation = "Susu sebaiknya disimpan di dalam kulkas.",
        correctAnswer = "Susu sebaiknya disimpan di dalam kulkas.",
        illustrationRes = 0,
        audioToSpeak = "牛奶应该放进冰箱保存。",
        options = listOf(
            "Susu sebaiknya disimpan di dalam kulkas.",
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Kota ini memiliki keindahan yang unik.",
            "Ponsel baru fungsinya sangat banyak."
        )
    ),

    Exercise(
        id = "u142_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca dingin, perhatikan untuk menjaga kehangatan.",
        targetHanzi = "天 冷 要 注意 保 暖。",
        targetPinyin = "Tiān lěng yào zhùyì bǎo nuǎn.",
        wordChips = listOf("天:Tiān", "暖。:nuǎn.", "要:yào", "冷:lěng", "保:bǎo", "注意:zhùyì"),
        correctAnswer = "天,冷,要,注意,保,暖。",
        illustrationRes = 0,
        audioToSpeak = "天冷要注意保暖。"
    ),

    Exercise(
        id = "u142_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Susu sebaiknya disimpan di dalam kulkas.",
        targetHanzi = "牛奶 应该 放 进 冰箱 保存。",
        targetPinyin = "Niúnǎi yīnggāi fàng jìn bīngxiāng bǎocún.",
        wordChips = listOf("应该:yīnggāi", "冰箱:bīngxiāng", "牛奶:Niúnǎi", "保存。:bǎocún.", "放:fàng", "进:jìn"),
        correctAnswer = "牛奶,应该,放,进,冰箱,保存。",
        audioToSpeak = "牛奶应该放进冰箱保存。"
    )
)
