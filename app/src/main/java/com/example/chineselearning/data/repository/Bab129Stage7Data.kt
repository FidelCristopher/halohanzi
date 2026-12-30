package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab129Stage7Part1Exercises = listOf(
    Exercise(
        id = "u129_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每位选手都很优秀。",
        targetPinyin = "Měiwèi xuǎnshǒu dōuhěn yōuxiù.",
        targetTranslation = "Setiap peserta sangat hebat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("选手:xuǎnshǒu", "都很:dōuhěn", "每位:Měiwèi", "优秀。:yōuxiù."),
        correctAnswer = "每位,选手,都很,优秀。",
        audioToSpeak = "每位选手都很优秀。"
    ),
    Exercise(
        id = "u129_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请展示你的作品。",
        targetPinyin = "Qǐng zhǎnshì nǐde zuòpǐn.",
        targetTranslation = "Silakan tampilkan karyamu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你的:nǐde", "请:Qǐng", "展示:zhǎnshì", "作品。:zuòpǐn."),
        correctAnswer = "请,展示,你的,作品。",
        audioToSpeak = "请展示你的作品。"
    ),
    Exercise(
        id = "u129_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每位选手都很优秀。",
        targetPinyin = "Měiwèi xuǎnshǒu dōuhěn yōuxiù.",
        targetTranslation = "Setiap peserta sangat hebat.",
        sentenceWithBlank = "____ 选手 都很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每位:Měiwèi", "优秀。:yōuxiù.", "选手:xuǎnshǒu", "都很:dōuhěn"),
        correctAnswer = "每位,优秀。",
        audioToSpeak = "每位选手都很优秀。"
    ),
    Exercise(
        id = "u129_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请展示你的作品。",
        targetPinyin = "Qǐng zhǎnshì nǐde zuòpǐn.",
        targetTranslation = "Silakan tampilkan karyamu.",
        sentenceWithBlank = "____ 展示 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "作品。:zuòpǐn.", "你的:nǐde", "展示:zhǎnshì"),
        correctAnswer = "请,作品。",
        audioToSpeak = "请展示你的作品。"
    ),
    Exercise(
        id = "u129_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选手",
        targetPinyin = "xuǎnshǒu",
        targetTranslation = "peserta, atlet",
        correctAnswer = "peserta, atlet",
        audioToSpeak = "选手",
        pictureOptions = listOf(
            PictureOption("u129_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u129_s7_p1_opt1_1", "peserta, atlet", "", R.drawable.art_weather_snow, true),
            PictureOption("u129_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u129_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u129_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展示",
        targetPinyin = "zhǎnshì",
        targetTranslation = "menampilkan, menunjukkan",
        correctAnswer = "menampilkan, menunjukkan",
        audioToSpeak = "展示",
        pictureOptions = listOf(
            PictureOption("u129_s7_p1_opt2_1", "menampilkan, menunjukkan", "", R.drawable.art_rel_couple, true),
            PictureOption("u129_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u129_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u129_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u129_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s7_p1_m3_1", "选手", "xuǎnshǒu", "peserta, atlet"),
            MatchPairItem("u129_s7_p1_m3_2", "展示", "zhǎnshì", "menampilkan, menunjukkan")
        )
    ),

    Exercise(
        id = "u129_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peserta, atlet",
        sentenceWithBlank = "选手 (________)",
        targetHanzi = "选手",
        targetPinyin = "xuǎnshǒu",
        correctAnswer = "xuanshou",
        keyboardKeys = listOf("x", "u", "a", "n", "s", "h", "o", "e", "i", "g", "t", "l"),
        audioToSpeak = "选手"
    ),

    Exercise(
        id = "u129_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan, menunjukkan",
        sentenceWithBlank = "展示 (________)",
        targetHanzi = "展示",
        targetPinyin = "zhǎnshì",
        correctAnswer = "zhanshi",
        keyboardKeys = listOf("z", "h", "a", "n", "s", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "展示"
    ),

    Exercise(
        id = "u129_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每位 选手 都很 优秀。",
        targetPinyin = "Měiwèi xuǎnshǒu dōuhěn yōuxiù.",
        targetTranslation = "Setiap peserta sangat hebat.",
        correctAnswer = "Setiap peserta sangat hebat.",
        audioToSpeak = "每位选手都很优秀。",
        options = listOf(
            "Setiap peserta sangat hebat.",
            "Sebelum operasi perlu persiapan yang matang.",
            "Keduanya berjabat tangan sambil tersenyum.",
            "Saya membeli sepeda bekas."
        )
    ),

    Exercise(
        id = "u129_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 展示 你的 作品。",
        targetPinyin = "Qǐng zhǎnshì nǐde zuòpǐn.",
        targetTranslation = "Silakan tampilkan karyamu.",
        correctAnswer = "Silakan tampilkan karyamu.",
        illustrationRes = 0,
        audioToSpeak = "请展示你的作品。",
        options = listOf(
            "Silakan tampilkan karyamu.",
            "Setelah hujan bajunya basah semua.",
            "Setiap peserta sangat hebat.",
            "Para peserta menampilkan bakat di atas panggung."
        )
    ),

    Exercise(
        id = "u129_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap peserta sangat hebat.",
        targetHanzi = "每位 选手 都很 优秀。",
        targetPinyin = "Měiwèi xuǎnshǒu dōuhěn yōuxiù.",
        wordChips = listOf("选手:xuǎnshǒu", "都很:dōuhěn", "每位:Měiwèi", "优秀。:yōuxiù."),
        correctAnswer = "每位,选手,都很,优秀。",
        illustrationRes = 0,
        audioToSpeak = "每位选手都很优秀。"
    ),

    Exercise(
        id = "u129_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan tampilkan karyamu.",
        targetHanzi = "请 展示 你的 作品。",
        targetPinyin = "Qǐng zhǎnshì nǐde zuòpǐn.",
        wordChips = listOf("你的:nǐde", "请:Qǐng", "展示:zhǎnshì", "作品。:zuòpǐn."),
        correctAnswer = "请,展示,你的,作品。",
        audioToSpeak = "请展示你的作品。"
    )
)

val bab129Stage7Part2Exercises = listOf(
    Exercise(
        id = "u129_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展示",
        targetPinyin = "zhǎnshì",
        targetTranslation = "menampilkan, menunjukkan",
        correctAnswer = "menampilkan, menunjukkan",
        audioToSpeak = "展示",
        pictureOptions = listOf(
            PictureOption("u129_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u129_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u129_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u129_s7_p2_opt1_1", "menampilkan, menunjukkan", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u129_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选手",
        targetPinyin = "xuǎnshǒu",
        targetTranslation = "peserta, atlet",
        correctAnswer = "peserta, atlet",
        audioToSpeak = "选手",
        pictureOptions = listOf(
            PictureOption("u129_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u129_s7_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u129_s7_p2_q2_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u129_s7_p2_q2_pc1_opt2", "peserta, atlet", "", R.drawable.art_weather_snow, true)
        )
    ),
    Exercise(
        id = "u129_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s7_p2_m2_1", "选手", "xuǎnshǒu", "peserta, atlet"),
            MatchPairItem("u129_s7_p2_m2_2", "展示", "zhǎnshì", "menampilkan, menunjukkan")
        )
    ),

    Exercise(
        id = "u129_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan, menunjukkan",
        sentenceWithBlank = "展示 (________)",
        targetHanzi = "展示",
        targetPinyin = "zhǎnshì",
        correctAnswer = "zhanshi",
        keyboardKeys = listOf("z", "h", "a", "n", "s", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "展示"
    ),

    Exercise(
        id = "u129_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "选手们 在 舞台 上 展示 才艺。",
        targetPinyin = "Xuǎnshǒumen zài wǔtái shàng zhǎnshì cáiyì.",
        targetTranslation = "Para peserta menampilkan bakat di atas panggung.",
        correctAnswer = "Para peserta menampilkan bakat di atas panggung.",
        audioToSpeak = "选手们在舞台上展示才艺。",
        options = listOf(
            "Para peserta menampilkan bakat di atas panggung.",
            "Keduanya berjabat tangan sambil tersenyum.",
            "Saya membeli sepeda bekas.",
            "Menyelesaikan masalah harus memakai cara yang wajar."
        )
    ),

    Exercise(
        id = "u129_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "博物馆 里 展示 着 许多 古物。",
        targetPinyin = "Bówùguǎn lǐ zhǎnshì zhe xǔduō gǔwù.",
        targetTranslation = "Di museum dipamerkan banyak benda kuno.",
        correctAnswer = "Di museum dipamerkan banyak benda kuno.",
        illustrationRes = 0,
        audioToSpeak = "博物馆里展示着许多古物。",
        options = listOf(
            "Di museum dipamerkan banyak benda kuno.",
            "Setiap peserta sangat hebat.",
            "Silakan tampilkan karyamu.",
            "Para peserta menampilkan bakat di atas panggung."
        )
    ),

    Exercise(
        id = "u129_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para peserta menampilkan bakat di atas panggung.",
        targetHanzi = "选手们 在 舞台 上 展示 才艺。",
        targetPinyin = "Xuǎnshǒumen zài wǔtái shàng zhǎnshì cáiyì.",
        wordChips = listOf("舞台:wǔtái", "才艺。:cáiyì.", "上:shàng", "选手们:Xuǎnshǒumen", "在:zài", "展示:zhǎnshì"),
        correctAnswer = "选手们,在,舞台,上,展示,才艺。",
        illustrationRes = 0,
        audioToSpeak = "选手们在舞台上展示才艺。"
    ),

    Exercise(
        id = "u129_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di museum dipamerkan banyak benda kuno.",
        targetHanzi = "博物馆 里 展示 着 许多 古物。",
        targetPinyin = "Bówùguǎn lǐ zhǎnshì zhe xǔduō gǔwù.",
        wordChips = listOf("展示:zhǎnshì", "博物馆:Bówùguǎn", "许多:xǔduō", "着:zhe", "里:lǐ", "古物。:gǔwù."),
        correctAnswer = "博物馆,里,展示,着,许多,古物。",
        audioToSpeak = "博物馆里展示着许多古物。"
    )
)
