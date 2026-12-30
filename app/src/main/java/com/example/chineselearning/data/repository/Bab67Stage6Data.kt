package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab67Stage6Part1Exercises = listOf(
    Exercise(
        id = "u67_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请通知大家。",
        targetPinyin = "Qǐng tōngzhī dàjiā.",
        targetTranslation = "Tolong beritahu semua orang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大家。:dàjiā.", "请:Qǐng", "通知:tōngzhī"),
        correctAnswer = "请,通知,大家。",
        audioToSpeak = "请通知大家。"
    ),
    Exercise(
        id = "u67_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经理外出开会了。",
        targetPinyin = "Jīnglǐ wàichū kāihuì le.",
        targetTranslation = "Manajer pergi keluar untuk rapat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("外出:wàichū", "了。:le.", "经理:Jīnglǐ", "开会:kāihuì"),
        correctAnswer = "经理,外出,开会,了。",
        audioToSpeak = "经理外出开会了。"
    ),
    Exercise(
        id = "u67_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请通知大家。",
        targetPinyin = "Qǐng tōngzhī dàjiā.",
        targetTranslation = "Tolong beritahu semua orang.",
        sentenceWithBlank = "____ 通知 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "大家。:dàjiā.", "通知:tōngzhī", "外出:wàichū"),
        correctAnswer = "请,大家。",
        audioToSpeak = "请通知大家。"
    ),
    Exercise(
        id = "u67_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经理外出开会了。",
        targetPinyin = "Jīnglǐ wàichū kāihuì le.",
        targetTranslation = "Manajer pergi keluar untuk rapat.",
        sentenceWithBlank = "____ 外出 开会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经理:Jīnglǐ", "了。:le.", "外出:wàichū", "开会:kāihuì"),
        correctAnswer = "经理,了。",
        audioToSpeak = "经理外出开会了。"
    ),
    Exercise(
        id = "u67_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通知",
        targetPinyin = "tōngzhī",
        targetTranslation = "Memberitahu / pengumuman",
        correctAnswer = "Memberitahu / pengumuman",
        audioToSpeak = "通知",
        pictureOptions = listOf(
            PictureOption("u67_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u67_s6_p1_opt1_1", "Memberitahu / pengumuman", "", R.drawable.art_work_clipboard, true),
            PictureOption("u67_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u67_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u67_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "项",
        targetPinyin = "xiàng",
        targetTranslation = "Satuan proyek / item",
        correctAnswer = "Satuan proyek / item",
        audioToSpeak = "项",
        pictureOptions = listOf(
            PictureOption("u67_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u67_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u67_s6_p1_opt2_1", "Satuan proyek / item", "", R.drawable.art_fam_home, true),
            PictureOption("u67_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u67_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外出",
        targetPinyin = "wàichū",
        targetTranslation = "Pergi keluar",
        correctAnswer = "Pergi keluar",
        audioToSpeak = "外出",
        pictureOptions = listOf(
            PictureOption("u67_s6_p1_q3_pc1_opt1", "Pergi keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u67_s6_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u67_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u67_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u67_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s6_p1_m3_1", "通知", "tōngzhī", "Memberitahu / pengumuman"),
            MatchPairItem("u67_s6_p1_m3_2", "项", "xiàng", "Satuan proyek / item"),
            MatchPairItem("u67_s6_p1_m3_3", "外出", "wàichū", "Pergi keluar")
        )
    ),

    Exercise(
        id = "u67_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberitahu / pengumuman",
        sentenceWithBlank = "通知 (________)",
        targetHanzi = "通知",
        targetPinyin = "tōngzhī",
        correctAnswer = "tongzhi",
        keyboardKeys = listOf("t", "o", "n", "g", "z", "h", "i", "a", "e", "u", "s", "l"),
        audioToSpeak = "通知"
    ),

    Exercise(
        id = "u67_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan proyek / item",
        sentenceWithBlank = "项 (________)",
        targetHanzi = "项",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "项"
    ),

    Exercise(
        id = "u67_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 通知 大家。",
        targetPinyin = "Qǐng tōngzhī dàjiā.",
        targetTranslation = "Tolong beritahu semua orang.",
        correctAnswer = "Tolong beritahu semua orang.",
        audioToSpeak = "请通知大家。",
        options = listOf(
            "Tolong beritahu semua orang.",
            "Besok menyerahkan laporan.",
            "Tugas ini sangat penting, tolong kerjakan serius.",
            "Dia setiap hari mengumpulkan tugas tepat waktu."
        )
    ),

    Exercise(
        id = "u67_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经理 外出 开会 了。",
        targetPinyin = "Jīnglǐ wàichū kāihuì le.",
        targetTranslation = "Manajer pergi keluar untuk rapat.",
        correctAnswer = "Manajer pergi keluar untuk rapat.",
        illustrationRes = 0,
        audioToSpeak = "经理外出开会了。",
        options = listOf(
            "Manajer pergi keluar untuk rapat.",
            "Tolong beritahu semua orang.",
            "Pekerjaan ini mulai dilaksanakan minggu depan.",
            "Perusahaan mengeluarkan sebuah pengumuman baru."
        )
    ),

    Exercise(
        id = "u67_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong beritahu semua orang.",
        targetHanzi = "请 通知 大家。",
        targetPinyin = "Qǐng tōngzhī dàjiā.",
        wordChips = listOf("大家。:dàjiā.", "请:Qǐng", "通知:tōngzhī"),
        correctAnswer = "请,通知,大家。",
        illustrationRes = 0,
        audioToSpeak = "请通知大家。"
    ),

    Exercise(
        id = "u67_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer pergi keluar untuk rapat.",
        targetHanzi = "经理 外出 开会 了。",
        targetPinyin = "Jīnglǐ wàichū kāihuì le.",
        wordChips = listOf("外出:wàichū", "了。:le.", "经理:Jīnglǐ", "开会:kāihuì"),
        correctAnswer = "经理,外出,开会,了。",
        audioToSpeak = "经理外出开会了。"
    )
)

val bab67Stage6Part2Exercises = listOf(
    Exercise(
        id = "u67_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "项",
        targetPinyin = "xiàng",
        targetTranslation = "Satuan proyek / item",
        correctAnswer = "Satuan proyek / item",
        audioToSpeak = "项",
        pictureOptions = listOf(
            PictureOption("u67_s6_p2_opt1_1", "Satuan proyek / item", "", R.drawable.art_fam_home, true),
            PictureOption("u67_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u67_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u67_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u67_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外出",
        targetPinyin = "wàichū",
        targetTranslation = "Pergi keluar",
        correctAnswer = "Pergi keluar",
        audioToSpeak = "外出",
        pictureOptions = listOf(
            PictureOption("u67_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u67_s6_p2_opt2_1", "Pergi keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u67_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u67_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u67_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通知",
        targetPinyin = "tōngzhī",
        targetTranslation = "Memberitahu / pengumuman",
        correctAnswer = "Memberitahu / pengumuman",
        audioToSpeak = "通知",
        pictureOptions = listOf(
            PictureOption("u67_s6_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u67_s6_p2_q3_pc1_opt4", "Memberitahu / pengumuman", "", R.drawable.art_work_clipboard, true),
            PictureOption("u67_s6_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u67_s6_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u67_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s6_p2_m3_1", "通知", "tōngzhī", "Memberitahu / pengumuman"),
            MatchPairItem("u67_s6_p2_m3_2", "项", "xiàng", "Satuan proyek / item"),
            MatchPairItem("u67_s6_p2_m3_3", "外出", "wàichū", "Pergi keluar")
        )
    ),

    Exercise(
        id = "u67_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan proyek / item",
        sentenceWithBlank = "项 (________)",
        targetHanzi = "项",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "项"
    ),

    Exercise(
        id = "u67_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pergi keluar",
        sentenceWithBlank = "外出 (________)",
        targetHanzi = "外出",
        targetPinyin = "wàichū",
        correctAnswer = "waichu",
        keyboardKeys = listOf("w", "a", "i", "c", "h", "u", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "外出"
    ),

    Exercise(
        id = "u67_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 工作 下周 开始 进行。",
        targetPinyin = "Zhè xiàng gōngzuò xiàzhōu kāishǐ jìnxíng.",
        targetTranslation = "Pekerjaan ini mulai dilaksanakan minggu depan.",
        correctAnswer = "Pekerjaan ini mulai dilaksanakan minggu depan.",
        audioToSpeak = "这项工作下周开始进行。",
        options = listOf(
            "Pekerjaan ini mulai dilaksanakan minggu depan.",
            "Tugas ini sangat penting, tolong kerjakan serius.",
            "Dia setiap hari mengumpulkan tugas tepat waktu.",
            "Saya sangat mendukungmu."
        )
    ),

    Exercise(
        id = "u67_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 发 了 一份 新 通知。",
        targetPinyin = "Gōngsī fā le yīfèn xīn tōngzhī.",
        targetTranslation = "Perusahaan mengeluarkan sebuah pengumuman baru.",
        correctAnswer = "Perusahaan mengeluarkan sebuah pengumuman baru.",
        illustrationRes = 0,
        audioToSpeak = "公司发了一份新通知。",
        options = listOf(
            "Perusahaan mengeluarkan sebuah pengumuman baru.",
            "Manajer pergi keluar untuk rapat.",
            "Pekerjaan ini mulai dilaksanakan minggu depan.",
            "Mohon semuanya mengantre."
        )
    ),

    Exercise(
        id = "u67_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan ini mulai dilaksanakan minggu depan.",
        targetHanzi = "这 项 工作 下周 开始 进行。",
        targetPinyin = "Zhè xiàng gōngzuò xiàzhōu kāishǐ jìnxíng.",
        wordChips = listOf("这:Zhè", "开始:kāishǐ", "进行。:jìnxíng.", "工作:gōngzuò", "下周:xiàzhōu", "项:xiàng"),
        correctAnswer = "这,项,工作,下周,开始,进行。",
        illustrationRes = 0,
        audioToSpeak = "这项工作下周开始进行。"
    ),

    Exercise(
        id = "u67_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan mengeluarkan sebuah pengumuman baru.",
        targetHanzi = "公司 发 了 一份 新 通知。",
        targetPinyin = "Gōngsī fā le yīfèn xīn tōngzhī.",
        wordChips = listOf("了:le", "新:xīn", "发:fā", "公司:Gōngsī", "一份:yīfèn", "通知。:tōngzhī."),
        correctAnswer = "公司,发,了,一份,新,通知。",
        audioToSpeak = "公司发了一份新通知。"
    )
)
