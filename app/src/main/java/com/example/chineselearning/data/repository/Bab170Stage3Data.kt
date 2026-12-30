package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage3Part1Exercises = listOf(
    Exercise(
        id = "u170_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我上传了照片。",
        targetPinyin = "Wǒ shàngchuán le zhàopiàn.",
        targetTranslation = "Saya sudah mengunggah foto.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "照片。:zhàopiàn.", "上传:shàngchuán", "我:Wǒ"),
        correctAnswer = "我,上传,了,照片。",
        audioToSpeak = "我上传了照片。"
    ),
    Exercise(
        id = "u170_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "消息传得很快。",
        targetPinyin = "Xiāoxi chuán de hěnkuài.",
        targetTranslation = "Kabar menyebar dengan sangat cepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("消息:Xiāoxi", "传:chuán", "很快。:hěnkuài.", "得:de"),
        correctAnswer = "消息,传,得,很快。",
        audioToSpeak = "消息传得很快。"
    ),
    Exercise(
        id = "u170_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我上传了照片。",
        targetPinyin = "Wǒ shàngchuán le zhàopiàn.",
        targetTranslation = "Saya sudah mengunggah foto.",
        sentenceWithBlank = "____ 上传 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "照片。:zhàopiàn.", "了:le", "上传:shàngchuán"),
        correctAnswer = "我,照片。",
        audioToSpeak = "我上传了照片。"
    ),
    Exercise(
        id = "u170_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "消息传得很快。",
        targetPinyin = "Xiāoxi chuán de hěnkuài.",
        targetTranslation = "Kabar menyebar dengan sangat cepat.",
        sentenceWithBlank = "____ 传 得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("消息:Xiāoxi", "很快。:hěnkuài.", "传:chuán", "得:de"),
        correctAnswer = "消息,很快。",
        audioToSpeak = "消息传得很快。"
    ),
    Exercise(
        id = "u170_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传",
        targetPinyin = "chuán",
        targetTranslation = "Meneruskan / menyebarkan",
        correctAnswer = "Meneruskan / menyebarkan",
        audioToSpeak = "传",
        pictureOptions = listOf(
            PictureOption("u170_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u170_s3_p1_opt1_1", "Meneruskan / menyebarkan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u170_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u170_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传播",
        targetPinyin = "chuánbō",
        targetTranslation = "Menyebarkan / menyiarkan",
        correctAnswer = "Menyebarkan / menyiarkan",
        audioToSpeak = "传播",
        pictureOptions = listOf(
            PictureOption("u170_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u170_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u170_s3_p1_opt2_1", "Menyebarkan / menyiarkan", "", R.drawable.art_log_question, true),
            PictureOption("u170_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u170_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上传",
        targetPinyin = "shàngchuán",
        targetTranslation = "Mengunggah",
        correctAnswer = "Mengunggah",
        audioToSpeak = "上传",
        pictureOptions = listOf(
            PictureOption("u170_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u170_s3_p1_q3_pc1_opt4", "Mengunggah", "", R.drawable.art_pos_up, true),
            PictureOption("u170_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u170_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s3_p1_m3_1", "传", "chuán", "Meneruskan / menyebarkan"),
            MatchPairItem("u170_s3_p1_m3_2", "传播", "chuánbō", "Menyebarkan / menyiarkan"),
            MatchPairItem("u170_s3_p1_m3_3", "上传", "shàngchuán", "Mengunggah")
        )
    ),

    Exercise(
        id = "u170_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meneruskan / menyebarkan",
        sentenceWithBlank = "传 (________)",
        targetHanzi = "传",
        targetPinyin = "chuán",
        correctAnswer = "chuan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "传"
    ),

    Exercise(
        id = "u170_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebarkan / menyiarkan",
        sentenceWithBlank = "传播 (________)",
        targetHanzi = "传播",
        targetPinyin = "chuánbō",
        correctAnswer = "chuanbo",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "b", "o", "e", "i", "g", "s", "t"),
        audioToSpeak = "传播"
    ),

    Exercise(
        id = "u170_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 上传 了 照片。",
        targetPinyin = "Wǒ shàngchuán le zhàopiàn.",
        targetTranslation = "Saya sudah mengunggah foto.",
        correctAnswer = "Saya sudah mengunggah foto.",
        audioToSpeak = "我上传了照片。",
        options = listOf(
            "Saya sudah mengunggah foto.",
            "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
            "Kabar menyebar dengan sangat cepat.",
            "Kami ingin menyebarkan budaya yang indah."
        )
    ),

    Exercise(
        id = "u170_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "消息 传 得 很快。",
        targetPinyin = "Xiāoxi chuán de hěnkuài.",
        targetTranslation = "Kabar menyebar dengan sangat cepat.",
        correctAnswer = "Kabar menyebar dengan sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "消息传得很快。",
        options = listOf(
            "Kabar menyebar dengan sangat cepat.",
            "Prestasinya sangat menonjol.",
            "Orang yang dia kenal sangat luas.",
            "Acara ini disukai oleh penonton yang luas."
        )
    ),

    Exercise(
        id = "u170_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mengunggah foto.",
        targetHanzi = "我 上传 了 照片。",
        targetPinyin = "Wǒ shàngchuán le zhàopiàn.",
        wordChips = listOf("了:le", "照片。:zhàopiàn.", "上传:shàngchuán", "我:Wǒ"),
        correctAnswer = "我,上传,了,照片。",
        illustrationRes = 0,
        audioToSpeak = "我上传了照片。"
    ),

    Exercise(
        id = "u170_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kabar menyebar dengan sangat cepat.",
        targetHanzi = "消息 传 得 很快。",
        targetPinyin = "Xiāoxi chuán de hěnkuài.",
        wordChips = listOf("消息:Xiāoxi", "传:chuán", "很快。:hěnkuài.", "得:de"),
        correctAnswer = "消息,传,得,很快。",
        audioToSpeak = "消息传得很快。"
    )
)

val bab170Stage3Part2Exercises = listOf(
    Exercise(
        id = "u170_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传播",
        targetPinyin = "chuánbō",
        targetTranslation = "Menyebarkan / menyiarkan",
        correctAnswer = "Menyebarkan / menyiarkan",
        audioToSpeak = "传播",
        pictureOptions = listOf(
            PictureOption("u170_s3_p2_opt1_1", "Menyebarkan / menyiarkan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u170_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u170_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u170_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u170_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上传",
        targetPinyin = "shàngchuán",
        targetTranslation = "Mengunggah",
        correctAnswer = "Mengunggah",
        audioToSpeak = "上传",
        pictureOptions = listOf(
            PictureOption("u170_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u170_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u170_s3_p2_opt2_1", "Mengunggah", "", R.drawable.art_pos_up, true),
            PictureOption("u170_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u170_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传",
        targetPinyin = "chuán",
        targetTranslation = "Meneruskan / menyebarkan",
        correctAnswer = "Meneruskan / menyebarkan",
        audioToSpeak = "传",
        pictureOptions = listOf(
            PictureOption("u170_s3_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u170_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u170_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s3_p2_q3_pc1_opt3", "Meneruskan / menyebarkan", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u170_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s3_p2_m3_1", "传", "chuán", "Meneruskan / menyebarkan"),
            MatchPairItem("u170_s3_p2_m3_2", "传播", "chuánbō", "Menyebarkan / menyiarkan"),
            MatchPairItem("u170_s3_p2_m3_3", "上传", "shàngchuán", "Mengunggah")
        )
    ),

    Exercise(
        id = "u170_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebarkan / menyiarkan",
        sentenceWithBlank = "传播 (________)",
        targetHanzi = "传播",
        targetPinyin = "chuánbō",
        correctAnswer = "chuanbo",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "b", "o", "e", "i", "g", "s", "t"),
        audioToSpeak = "传播"
    ),

    Exercise(
        id = "u170_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengunggah",
        sentenceWithBlank = "上传 (________)",
        targetHanzi = "上传",
        targetPinyin = "shàngchuán",
        correctAnswer = "shangchuan",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "c", "u", "e", "i", "o", "t", "l"),
        audioToSpeak = "上传"
    ),

    Exercise(
        id = "u170_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 想 传播 美好 的 文化。",
        targetPinyin = "Wǒmen xiǎng chuánbō měihǎo de wénhuà.",
        targetTranslation = "Kami ingin menyebarkan budaya yang indah.",
        correctAnswer = "Kami ingin menyebarkan budaya yang indah.",
        audioToSpeak = "我们想传播美好的文化。",
        options = listOf(
            "Kami ingin menyebarkan budaya yang indah.",
            "Saya sudah mengunggah foto.",
            "Kabar menyebar dengan sangat cepat.",
            "Silakan unggah pekerjaan rumah ke internet."
        )
    ),

    Exercise(
        id = "u170_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 作业 上传 到 网上。",
        targetPinyin = "Qǐng bǎ zuòyè shàngchuán dào wǎngshàng.",
        targetTranslation = "Silakan unggah pekerjaan rumah ke internet.",
        correctAnswer = "Silakan unggah pekerjaan rumah ke internet.",
        illustrationRes = 0,
        audioToSpeak = "请把作业上传到网上。",
        options = listOf(
            "Silakan unggah pekerjaan rumah ke internet.",
            "Orang yang dia kenal sangat luas.",
            "Acara ini disukai oleh penonton yang luas.",
            "Penampilannya di kelas sangat menonjol."
        )
    ),

    Exercise(
        id = "u170_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami ingin menyebarkan budaya yang indah.",
        targetHanzi = "我们 想 传播 美好 的 文化。",
        targetPinyin = "Wǒmen xiǎng chuánbō měihǎo de wénhuà.",
        wordChips = listOf("文化。:wénhuà.", "美好:měihǎo", "想:xiǎng", "的:de", "我们:Wǒmen", "传播:chuánbō"),
        correctAnswer = "我们,想,传播,美好,的,文化。",
        illustrationRes = 0,
        audioToSpeak = "我们想传播美好的文化。"
    ),

    Exercise(
        id = "u170_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan unggah pekerjaan rumah ke internet.",
        targetHanzi = "请 把 作业 上传 到 网上。",
        targetPinyin = "Qǐng bǎ zuòyè shàngchuán dào wǎngshàng.",
        wordChips = listOf("上传:shàngchuán", "到:dào", "作业:zuòyè", "请:Qǐng", "把:bǎ", "网上。:wǎngshàng."),
        correctAnswer = "请,把,作业,上传,到,网上。",
        audioToSpeak = "请把作业上传到网上。"
    )
)
