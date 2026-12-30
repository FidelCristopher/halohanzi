package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage1Part1Exercises = listOf(
    Exercise(
        id = "u82_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条道路很宽。",
        targetPinyin = "Zhètiáo dàolù hěn kuān.",
        targetTranslation = "Jalan ini sangat lebar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这条:Zhètiáo", "道路:dàolù", "很:hěn", "宽。:kuān."),
        correctAnswer = "这条,道路,很,宽。",
        audioToSpeak = "这条道路很宽。"
    ),
    Exercise(
        id = "u82_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面有一个十字路口。",
        targetPinyin = "Qiánmiàn yǒu yígè shízìlùkǒu.",
        targetTranslation = "Di depan ada sebuah persimpangan jalan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("十字路口。:shízìlùkǒu.", "有:yǒu", "一个:yígè", "前面:Qiánmiàn"),
        correctAnswer = "前面,有,一个,十字路口。",
        audioToSpeak = "前面有一个十字路口。"
    ),
    Exercise(
        id = "u82_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条道路很宽。",
        targetPinyin = "Zhètiáo dàolù hěn kuān.",
        targetTranslation = "Jalan ini sangat lebar.",
        sentenceWithBlank = "____ 道路 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "宽。:kuān.", "道路:dàolù", "很:hěn"),
        correctAnswer = "这条,宽。",
        audioToSpeak = "这条道路很宽。"
    ),
    Exercise(
        id = "u82_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面有一个十字路口。",
        targetPinyin = "Qiánmiàn yǒu yígè shízìlùkǒu.",
        targetTranslation = "Di depan ada sebuah persimpangan jalan.",
        sentenceWithBlank = "____ 有 一个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "十字路口。:shízìlùkǒu.", "有:yǒu", "一个:yígè"),
        correctAnswer = "前面,十字路口。",
        audioToSpeak = "前面有一个十字路口。"
    ),
    Exercise(
        id = "u82_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道路",
        targetPinyin = "dàolù",
        targetTranslation = "Jalan / jalur",
        correctAnswer = "Jalan / jalur",
        audioToSpeak = "道路",
        pictureOptions = listOf(
            PictureOption("u82_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u82_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u82_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u82_s1_p1_opt1_1", "Jalan / jalur", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u82_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公路",
        targetPinyin = "gōnglù",
        targetTranslation = "Jalan raya",
        correctAnswer = "Jalan raya",
        audioToSpeak = "公路",
        pictureOptions = listOf(
            PictureOption("u82_s1_p1_opt2_1", "Jalan raya", "", R.drawable.art_rel_care, true),
            PictureOption("u82_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u82_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u82_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u82_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十字路口",
        targetPinyin = "shízì lùkǒu",
        targetTranslation = "Persimpangan jalan",
        correctAnswer = "Persimpangan jalan",
        audioToSpeak = "十字路口",
        pictureOptions = listOf(
            PictureOption("u82_s1_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u82_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u82_s1_p1_q3_pc1_opt2", "Persimpangan jalan", "", R.drawable.art_body_mouth, true),
            PictureOption("u82_s1_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u82_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s1_p1_m3_1", "道路", "dàolù", "Jalan / jalur"),
            MatchPairItem("u82_s1_p1_m3_2", "公路", "gōnglù", "Jalan raya"),
            MatchPairItem("u82_s1_p1_m3_3", "十字路口", "shízì lùkǒu", "Persimpangan jalan")
        )
    ),

    Exercise(
        id = "u82_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jalan / jalur",
        sentenceWithBlank = "道路 (________)",
        targetHanzi = "道路",
        targetPinyin = "dàolù",
        correctAnswer = "daolu",
        keyboardKeys = listOf("d", "a", "o", "l", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "道路"
    ),

    Exercise(
        id = "u82_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jalan raya",
        sentenceWithBlank = "公路 (________)",
        targetHanzi = "公路",
        targetPinyin = "gōnglù",
        correctAnswer = "gonglu",
        keyboardKeys = listOf("g", "o", "n", "l", "u", "a", "e", "i", "h", "s", "t", "m"),
        audioToSpeak = "公路"
    ),

    Exercise(
        id = "u82_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 道路 很 宽。",
        targetPinyin = "Zhètiáo dàolù hěn kuān.",
        targetTranslation = "Jalan ini sangat lebar.",
        correctAnswer = "Jalan ini sangat lebar.",
        audioToSpeak = "这条道路很宽。",
        options = listOf(
            "Jalan ini sangat lebar.",
            "Lalu lintas di sini sangat praktis.",
            "Pagi hari di jalan sering macet.",
            "Jalan kota ini sangat bersih dan indah."
        )
    ),

    Exercise(
        id = "u82_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 有 一个 十字路口。",
        targetPinyin = "Qiánmiàn yǒu yígè shízìlùkǒu.",
        targetTranslation = "Di depan ada sebuah persimpangan jalan.",
        correctAnswer = "Di depan ada sebuah persimpangan jalan.",
        illustrationRes = 0,
        audioToSpeak = "前面有一个十字路口。",
        options = listOf(
            "Di depan ada sebuah persimpangan jalan.",
            "Jalan kota ini sangat bersih dan indah.",
            "Karena macet, hari ini saya terlambat.",
            "Kakak naik motor listrik ke kantor."
        )
    ),

    Exercise(
        id = "u82_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan ini sangat lebar.",
        targetHanzi = "这条 道路 很 宽。",
        targetPinyin = "Zhètiáo dàolù hěn kuān.",
        wordChips = listOf("这条:Zhètiáo", "道路:dàolù", "很:hěn", "宽。:kuān."),
        correctAnswer = "这条,道路,很,宽。",
        illustrationRes = 0,
        audioToSpeak = "这条道路很宽。"
    ),

    Exercise(
        id = "u82_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan ada sebuah persimpangan jalan.",
        targetHanzi = "前面 有 一个 十字路口。",
        targetPinyin = "Qiánmiàn yǒu yígè shízìlùkǒu.",
        wordChips = listOf("十字路口。:shízìlùkǒu.", "有:yǒu", "一个:yígè", "前面:Qiánmiàn"),
        correctAnswer = "前面,有,一个,十字路口。",
        audioToSpeak = "前面有一个十字路口。"
    )
)

val bab82Stage1Part2Exercises = listOf(
    Exercise(
        id = "u82_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公路",
        targetPinyin = "gōnglù",
        targetTranslation = "Jalan raya",
        correctAnswer = "Jalan raya",
        audioToSpeak = "公路",
        pictureOptions = listOf(
            PictureOption("u82_s1_p2_opt1_1", "Jalan raya", "", R.drawable.art_rel_care, true),
            PictureOption("u82_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u82_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u82_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u82_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十字路口",
        targetPinyin = "shízì lùkǒu",
        targetTranslation = "Persimpangan jalan",
        correctAnswer = "Persimpangan jalan",
        audioToSpeak = "十字路口",
        pictureOptions = listOf(
            PictureOption("u82_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u82_s1_p2_opt2_1", "Persimpangan jalan", "", R.drawable.art_body_mouth, true),
            PictureOption("u82_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u82_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u82_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道路",
        targetPinyin = "dàolù",
        targetTranslation = "Jalan / jalur",
        correctAnswer = "Jalan / jalur",
        audioToSpeak = "道路",
        pictureOptions = listOf(
            PictureOption("u82_s1_p2_q3_pc1_opt2", "Jalan / jalur", "", R.drawable.art_tour_travel, true),
            PictureOption("u82_s1_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u82_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u82_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u82_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s1_p2_m3_1", "道路", "dàolù", "Jalan / jalur"),
            MatchPairItem("u82_s1_p2_m3_2", "公路", "gōnglù", "Jalan raya"),
            MatchPairItem("u82_s1_p2_m3_3", "十字路口", "shízì lùkǒu", "Persimpangan jalan")
        )
    ),

    Exercise(
        id = "u82_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jalan raya",
        sentenceWithBlank = "公路 (________)",
        targetHanzi = "公路",
        targetPinyin = "gōnglù",
        correctAnswer = "gonglu",
        keyboardKeys = listOf("g", "o", "n", "l", "u", "a", "e", "i", "h", "s", "t", "m"),
        audioToSpeak = "公路"
    ),

    Exercise(
        id = "u82_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Persimpangan jalan",
        sentenceWithBlank = "十字路口 (________)",
        targetHanzi = "十字路口",
        targetPinyin = "shízì lùkǒu",
        correctAnswer = "shizilukou",
        keyboardKeys = listOf("s", "h", "i", "z", "l", "u", "k", "o", "a", "e", "n", "g"),
        audioToSpeak = "十字路口"
    ),

    Exercise(
        id = "u82_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 公路 通 往 机场。",
        targetPinyin = "Zhètiáo gōnglù tōng wǎng jīchǎng.",
        targetTranslation = "Jalan raya ini menuju ke bandara.",
        correctAnswer = "Jalan raya ini menuju ke bandara.",
        audioToSpeak = "这条公路通往机场。",
        options = listOf(
            "Jalan raya ini menuju ke bandara.",
            "Pagi hari di jalan sering macet.",
            "Jalan kota ini sangat bersih dan indah.",
            "Karena macet, hari ini saya terlambat."
        )
    ),

    Exercise(
        id = "u82_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过 十字路口 时 要 注意 安全。",
        targetPinyin = "Guò shízìlùkǒu shí yào zhùyì ānquán.",
        targetTranslation = "Saat menyeberangi persimpangan jalan harus memperhatikan keselamatan.",
        correctAnswer = "Saat menyeberangi persimpangan jalan harus memperhatikan keselamatan.",
        illustrationRes = 0,
        audioToSpeak = "过十字路口时要注意安全。",
        options = listOf(
            "Saat menyeberangi persimpangan jalan harus memperhatikan keselamatan.",
            "Karena macet, hari ini saya terlambat.",
            "Kakak naik motor listrik ke kantor.",
            "Saya naik kereta cepat ke Nanjing."
        )
    ),

    Exercise(
        id = "u82_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan raya ini menuju ke bandara.",
        targetHanzi = "这条 公路 通 往 机场。",
        targetPinyin = "Zhètiáo gōnglù tōng wǎng jīchǎng.",
        wordChips = listOf("机场。:jīchǎng.", "通:tōng", "这条:Zhètiáo", "公路:gōnglù", "往:wǎng"),
        correctAnswer = "这条,公路,通,往,机场。",
        illustrationRes = 0,
        audioToSpeak = "这条公路通往机场。"
    ),

    Exercise(
        id = "u82_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menyeberangi persimpangan jalan harus memperhatikan keselamatan.",
        targetHanzi = "过 十字路口 时 要 注意 安全。",
        targetPinyin = "Guò shízìlùkǒu shí yào zhùyì ānquán.",
        wordChips = listOf("注意:zhùyì", "要:yào", "过:Guò", "安全。:ānquán.", "十字路口:shízìlùkǒu", "时:shí"),
        correctAnswer = "过,十字路口,时,要,注意,安全。",
        audioToSpeak = "过十字路口时要注意安全。"
    )
)
