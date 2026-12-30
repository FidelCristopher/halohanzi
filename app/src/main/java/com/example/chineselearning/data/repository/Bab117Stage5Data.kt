package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab117Stage5Part1Exercises = listOf(
    Exercise(
        id = "u117_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "房间非常整齐。",
        targetPinyin = "Fángjiān fēicháng zhěngqí.",
        targetTranslation = "Kamarnya sangat rapi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("房间:Fángjiān", "非常:fēicháng", "整齐。:zhěngqí."),
        correctAnswer = "房间,非常,整齐。",
        audioToSpeak = "房间非常整齐。"
    ),
    Exercise(
        id = "u117_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家都来齐了。",
        targetPinyin = "Dàjiā dōu lái qí le.",
        targetTranslation = "Semuanya sudah datang lengkap.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "大家:Dàjiā", "齐:qí", "都:dōu", "来:lái"),
        correctAnswer = "大家,都,来,齐,了。",
        audioToSpeak = "大家都来齐了。"
    ),
    Exercise(
        id = "u117_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "房间非常整齐。",
        targetPinyin = "Fángjiān fēicháng zhěngqí.",
        targetTranslation = "Kamarnya sangat rapi.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("房间:Fángjiān", "整齐。:zhěngqí.", "非常:fēicháng", "了。:le."),
        correctAnswer = "房间,整齐。",
        audioToSpeak = "房间非常整齐。"
    ),
    Exercise(
        id = "u117_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家都来齐了。",
        targetPinyin = "Dàjiā dōu lái qí le.",
        targetTranslation = "Semuanya sudah datang lengkap.",
        sentenceWithBlank = "____ 都 来 齐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "了。:le.", "齐:qí", "都:dōu"),
        correctAnswer = "大家,了。",
        audioToSpeak = "大家都来齐了。"
    ),
    Exercise(
        id = "u117_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整齐",
        targetPinyin = "zhěngqí",
        targetTranslation = "Rapi / teratur",
        correctAnswer = "Rapi / teratur",
        audioToSpeak = "整齐",
        pictureOptions = listOf(
            PictureOption("u117_s5_p1_opt1_1", "Rapi / teratur", "", R.drawable.art_weather_hot, true),
            PictureOption("u117_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u117_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u117_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u117_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "齐",
        targetPinyin = "qí",
        targetTranslation = "Rapi / lengkap",
        correctAnswer = "Rapi / lengkap",
        audioToSpeak = "齐",
        pictureOptions = listOf(
            PictureOption("u117_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u117_s5_p1_opt2_1", "Rapi / lengkap", "", R.drawable.art_weather_hot, true),
            PictureOption("u117_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u117_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u117_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整整",
        targetPinyin = "zhěngzhěng",
        targetTranslation = "Penuh / genap",
        correctAnswer = "Penuh / genap",
        audioToSpeak = "整整",
        pictureOptions = listOf(
            PictureOption("u117_s5_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u117_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u117_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u117_s5_p1_q3_pc1_opt4", "Penuh / genap", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u117_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s5_p1_m3_1", "整齐", "zhěngqí", "Rapi / teratur"),
            MatchPairItem("u117_s5_p1_m3_2", "齐", "qí", "Rapi / lengkap"),
            MatchPairItem("u117_s5_p1_m3_3", "整整", "zhěngzhěng", "Penuh / genap")
        )
    ),

    Exercise(
        id = "u117_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rapi / teratur",
        sentenceWithBlank = "整齐 (________)",
        targetHanzi = "整齐",
        targetPinyin = "zhěngqí",
        correctAnswer = "zhengqi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "q", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "整齐"
    ),

    Exercise(
        id = "u117_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rapi / lengkap",
        sentenceWithBlank = "齐 (________)",
        targetHanzi = "齐",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "齐"
    ),

    Exercise(
        id = "u117_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房间 非常 整齐。",
        targetPinyin = "Fángjiān fēicháng zhěngqí.",
        targetTranslation = "Kamarnya sangat rapi.",
        correctAnswer = "Kamarnya sangat rapi.",
        audioToSpeak = "房间非常整齐。",
        options = listOf(
            "Kamarnya sangat rapi.",
            "Selamat menyaksikan acara ini nanti malam.",
            "Baju semuanya ada di dalam lemari.",
            "Ponsel ada di dalam saku saya."
        )
    ),

    Exercise(
        id = "u117_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 来 齐 了。",
        targetPinyin = "Dàjiā dōu lái qí le.",
        targetTranslation = "Semuanya sudah datang lengkap.",
        correctAnswer = "Semuanya sudah datang lengkap.",
        illustrationRes = 0,
        audioToSpeak = "大家都来齐了。",
        options = listOf(
            "Semuanya sudah datang lengkap.",
            "Saya menunggunya satu jam penuh.",
            "Buku-buku di atas meja tersusun sangat rapi.",
            "Dia memiliki banyak pengalaman."
        )
    ),

    Exercise(
        id = "u117_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamarnya sangat rapi.",
        targetHanzi = "房间 非常 整齐。",
        targetPinyin = "Fángjiān fēicháng zhěngqí.",
        wordChips = listOf("房间:Fángjiān", "非常:fēicháng", "整齐。:zhěngqí."),
        correctAnswer = "房间,非常,整齐。",
        illustrationRes = 0,
        audioToSpeak = "房间非常整齐。"
    ),

    Exercise(
        id = "u117_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semuanya sudah datang lengkap.",
        targetHanzi = "大家 都 来 齐 了。",
        targetPinyin = "Dàjiā dōu lái qí le.",
        wordChips = listOf("了。:le.", "大家:Dàjiā", "齐:qí", "都:dōu", "来:lái"),
        correctAnswer = "大家,都,来,齐,了。",
        audioToSpeak = "大家都来齐了。"
    )
)

val bab117Stage5Part2Exercises = listOf(
    Exercise(
        id = "u117_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "齐",
        targetPinyin = "qí",
        targetTranslation = "Rapi / lengkap",
        correctAnswer = "Rapi / lengkap",
        audioToSpeak = "齐",
        pictureOptions = listOf(
            PictureOption("u117_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u117_s5_p2_opt1_1", "Rapi / lengkap", "", R.drawable.art_weather_hot, true),
            PictureOption("u117_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u117_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u117_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整整",
        targetPinyin = "zhěngzhěng",
        targetTranslation = "Penuh / genap",
        correctAnswer = "Penuh / genap",
        audioToSpeak = "整整",
        pictureOptions = listOf(
            PictureOption("u117_s5_p2_opt2_1", "Penuh / genap", "", R.drawable.art_med_healthy, true),
            PictureOption("u117_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u117_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u117_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u117_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整齐",
        targetPinyin = "zhěngqí",
        targetTranslation = "Rapi / teratur",
        correctAnswer = "Rapi / teratur",
        audioToSpeak = "整齐",
        pictureOptions = listOf(
            PictureOption("u117_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u117_s5_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u117_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u117_s5_p2_q3_pc1_opt2", "Rapi / teratur", "", R.drawable.art_weather_hot, true)
        )
    ),
    Exercise(
        id = "u117_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s5_p2_m3_1", "整齐", "zhěngqí", "Rapi / teratur"),
            MatchPairItem("u117_s5_p2_m3_2", "齐", "qí", "Rapi / lengkap"),
            MatchPairItem("u117_s5_p2_m3_3", "整整", "zhěngzhěng", "Penuh / genap")
        )
    ),

    Exercise(
        id = "u117_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rapi / lengkap",
        sentenceWithBlank = "齐 (________)",
        targetHanzi = "齐",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "齐"
    ),

    Exercise(
        id = "u117_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penuh / genap",
        sentenceWithBlank = "整整 (________)",
        targetHanzi = "整整",
        targetPinyin = "zhěngzhěng",
        correctAnswer = "zhengzheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "整整"
    ),

    Exercise(
        id = "u117_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 整整 等了 他 一 小时。",
        targetPinyin = "Wǒ zhěngzhěng děngle tā yì xiǎoshí.",
        targetTranslation = "Saya menunggunya satu jam penuh.",
        correctAnswer = "Saya menunggunya satu jam penuh.",
        audioToSpeak = "我整整等了他一小时。",
        options = listOf(
            "Saya menunggunya satu jam penuh.",
            "Baju semuanya ada di dalam lemari.",
            "Ponsel ada di dalam saku saya.",
            "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari."
        )
    ),

    Exercise(
        id = "u117_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌子上 的 书 摆得 很 整齐。",
        targetPinyin = "Zhuōzishàng de shū bǎide hěn zhěngqí.",
        targetTranslation = "Buku-buku di atas meja tersusun sangat rapi.",
        correctAnswer = "Buku-buku di atas meja tersusun sangat rapi.",
        illustrationRes = 0,
        audioToSpeak = "桌子上的书摆得很整齐。",
        options = listOf(
            "Buku-buku di atas meja tersusun sangat rapi.",
            "Saya menunggunya satu jam penuh.",
            "Dia memiliki banyak pengalaman.",
            "Kami menggunakan cara ini."
        )
    ),

    Exercise(
        id = "u117_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menunggunya satu jam penuh.",
        targetHanzi = "我 整整 等了 他 一 小时。",
        targetPinyin = "Wǒ zhěngzhěng děngle tā yì xiǎoshí.",
        wordChips = listOf("等了:děngle", "一:yì", "整整:zhěngzhěng", "小时。:xiǎoshí.", "我:Wǒ", "他:tā"),
        correctAnswer = "我,整整,等了,他,一,小时。",
        illustrationRes = 0,
        audioToSpeak = "我整整等了他一小时。"
    ),

    Exercise(
        id = "u117_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku-buku di atas meja tersusun sangat rapi.",
        targetHanzi = "桌子上 的 书 摆得 很 整齐。",
        targetPinyin = "Zhuōzishàng de shū bǎide hěn zhěngqí.",
        wordChips = listOf("很:hěn", "摆得:bǎide", "桌子上:Zhuōzishàng", "的:de", "书:shū", "整齐。:zhěngqí."),
        correctAnswer = "桌子上,的,书,摆得,很,整齐。",
        audioToSpeak = "桌子上的书摆得很整齐。"
    )
)
