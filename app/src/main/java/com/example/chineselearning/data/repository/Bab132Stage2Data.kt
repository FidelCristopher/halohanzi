package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab132Stage2Part1Exercises = listOf(
    Exercise(
        id = "u132_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他拿到了冠军。",
        targetPinyin = "Tā nádàole guànjūn.",
        targetTranslation = "Dia berhasil meraih juara.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("拿到了:nádàole", "冠军。:guànjūn.", "他:Tā"),
        correctAnswer = "他,拿到了,冠军。",
        audioToSpeak = "他拿到了冠军。"
    ),
    Exercise(
        id = "u132_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家庆祝这次胜利。",
        targetPinyin = "Dàjiā qìngzhù zhècì shènglì.",
        targetTranslation = "Semua orang merayakan kemenangan ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这次:zhècì", "大家:Dàjiā", "胜利。:shènglì.", "庆祝:qìngzhù"),
        correctAnswer = "大家,庆祝,这次,胜利。",
        audioToSpeak = "大家庆祝这次胜利。"
    ),
    Exercise(
        id = "u132_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他拿到了冠军。",
        targetPinyin = "Tā nádàole guànjūn.",
        targetTranslation = "Dia berhasil meraih juara.",
        sentenceWithBlank = "____ 拿到了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "冠军。:guànjūn.", "拿到了:nádàole", "这次:zhècì"),
        correctAnswer = "他,冠军。",
        audioToSpeak = "他拿到了冠军。"
    ),
    Exercise(
        id = "u132_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家庆祝这次胜利。",
        targetPinyin = "Dàjiā qìngzhù zhècì shènglì.",
        targetTranslation = "Semua orang merayakan kemenangan ini.",
        sentenceWithBlank = "____ 庆祝 这次 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "胜利。:shènglì.", "这次:zhècì", "庆祝:qìngzhù"),
        correctAnswer = "大家,胜利。",
        audioToSpeak = "大家庆祝这次胜利。"
    ),
    Exercise(
        id = "u132_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裁判",
        targetPinyin = "cáipàn",
        targetTranslation = "wasit",
        correctAnswer = "wasit",
        audioToSpeak = "裁判",
        pictureOptions = listOf(
            PictureOption("u132_s2_p1_opt1_1", "wasit", "", R.drawable.art_edu_notebook, true),
            PictureOption("u132_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u132_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u132_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u132_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冠军",
        targetPinyin = "guànjūn",
        targetTranslation = "juara",
        correctAnswer = "juara",
        audioToSpeak = "冠军",
        pictureOptions = listOf(
            PictureOption("u132_s2_p1_opt2_1", "juara", "", R.drawable.art_eval_trophy, true),
            PictureOption("u132_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u132_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u132_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u132_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胜利",
        targetPinyin = "shènglì",
        targetTranslation = "kemenangan",
        correctAnswer = "kemenangan",
        audioToSpeak = "胜利",
        pictureOptions = listOf(
            PictureOption("u132_s2_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u132_s2_p1_q3_pc1_opt1", "kemenangan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u132_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u132_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u132_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s2_p1_m3_1", "裁判", "cáipàn", "wasit"),
            MatchPairItem("u132_s2_p1_m3_2", "冠军", "guànjūn", "juara"),
            MatchPairItem("u132_s2_p1_m3_3", "胜利", "shènglì", "kemenangan")
        )
    ),

    Exercise(
        id = "u132_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wasit",
        sentenceWithBlank = "裁判 (________)",
        targetHanzi = "裁判",
        targetPinyin = "cáipàn",
        correctAnswer = "caipan",
        keyboardKeys = listOf("c", "a", "i", "p", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "裁判"
    ),

    Exercise(
        id = "u132_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "juara",
        sentenceWithBlank = "冠军 (________)",
        targetHanzi = "冠军",
        targetPinyin = "guànjūn",
        correctAnswer = "guanjun",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "冠军"
    ),

    Exercise(
        id = "u132_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 拿到了 冠军。",
        targetPinyin = "Tā nádàole guànjūn.",
        targetTranslation = "Dia berhasil meraih juara.",
        correctAnswer = "Dia berhasil meraih juara.",
        audioToSpeak = "他拿到了冠军。",
        options = listOf(
            "Dia berhasil meraih juara.",
            "Wasit meniup peluit tanda pertandingan berakhir.",
            "Setelah berusaha keras, mereka akhirnya meraih juara.",
            "Tim kami menang tipis."
        )
    ),

    Exercise(
        id = "u132_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 庆祝 这次 胜利。",
        targetPinyin = "Dàjiā qìngzhù zhècì shènglì.",
        targetTranslation = "Semua orang merayakan kemenangan ini.",
        correctAnswer = "Semua orang merayakan kemenangan ini.",
        illustrationRes = 0,
        audioToSpeak = "大家庆祝这次胜利。",
        options = listOf(
            "Semua orang merayakan kemenangan ini.",
            "Dia mengemudi dengan sangat mahir.",
            "Para atlet setiap hari tekun berlatih keras.",
            "Banyak berlatih baru bisa mahir menguasai keahlian ini."
        )
    ),

    Exercise(
        id = "u132_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berhasil meraih juara.",
        targetHanzi = "他 拿到了 冠军。",
        targetPinyin = "Tā nádàole guànjūn.",
        wordChips = listOf("拿到了:nádàole", "冠军。:guànjūn.", "他:Tā"),
        correctAnswer = "他,拿到了,冠军。",
        illustrationRes = 0,
        audioToSpeak = "他拿到了冠军。"
    ),

    Exercise(
        id = "u132_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang merayakan kemenangan ini.",
        targetHanzi = "大家 庆祝 这次 胜利。",
        targetPinyin = "Dàjiā qìngzhù zhècì shènglì.",
        wordChips = listOf("这次:zhècì", "大家:Dàjiā", "胜利。:shènglì.", "庆祝:qìngzhù"),
        correctAnswer = "大家,庆祝,这次,胜利。",
        audioToSpeak = "大家庆祝这次胜利。"
    )
)

val bab132Stage2Part2Exercises = listOf(
    Exercise(
        id = "u132_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冠军",
        targetPinyin = "guànjūn",
        targetTranslation = "juara",
        correctAnswer = "juara",
        audioToSpeak = "冠军",
        pictureOptions = listOf(
            PictureOption("u132_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u132_s2_p2_opt1_1", "juara", "", R.drawable.art_eval_trophy, true),
            PictureOption("u132_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u132_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u132_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胜利",
        targetPinyin = "shènglì",
        targetTranslation = "kemenangan",
        correctAnswer = "kemenangan",
        audioToSpeak = "胜利",
        pictureOptions = listOf(
            PictureOption("u132_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u132_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u132_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u132_s2_p2_opt2_1", "kemenangan", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u132_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裁判",
        targetPinyin = "cáipàn",
        targetTranslation = "wasit",
        correctAnswer = "wasit",
        audioToSpeak = "裁判",
        pictureOptions = listOf(
            PictureOption("u132_s2_p2_q3_pc1_opt1", "wasit", "", R.drawable.art_edu_notebook, true),
            PictureOption("u132_s2_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u132_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u132_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u132_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s2_p2_m3_1", "裁判", "cáipàn", "wasit"),
            MatchPairItem("u132_s2_p2_m3_2", "冠军", "guànjūn", "juara"),
            MatchPairItem("u132_s2_p2_m3_3", "胜利", "shènglì", "kemenangan")
        )
    ),

    Exercise(
        id = "u132_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "juara",
        sentenceWithBlank = "冠军 (________)",
        targetHanzi = "冠军",
        targetPinyin = "guànjūn",
        correctAnswer = "guanjun",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "冠军"
    ),

    Exercise(
        id = "u132_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemenangan",
        sentenceWithBlank = "胜利 (________)",
        targetHanzi = "胜利",
        targetPinyin = "shènglì",
        correctAnswer = "shengli",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "l", "i", "a", "o", "u", "t", "m"),
        audioToSpeak = "胜利"
    ),

    Exercise(
        id = "u132_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "裁判 吹响了 比赛 结束 的 哨声。",
        targetPinyin = "Cáipàn chuīxiǎngle bǐsài jiéshù de shàoshēng.",
        targetTranslation = "Wasit meniup peluit tanda pertandingan berakhir.",
        correctAnswer = "Wasit meniup peluit tanda pertandingan berakhir.",
        audioToSpeak = "裁判吹响了比赛结束的哨声。",
        options = listOf(
            "Wasit meniup peluit tanda pertandingan berakhir.",
            "Setelah berusaha keras, mereka akhirnya meraih juara.",
            "Tim kami menang tipis.",
            "Dia mengemudi dengan sangat mahir."
        )
    ),

    Exercise(
        id = "u132_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 努力， 他们 终于 获得了 冠军。",
        targetPinyin = "Jīngguò nǔlì, tāmen zhōngyú huòdéle guànjūn.",
        targetTranslation = "Setelah berusaha keras, mereka akhirnya meraih juara.",
        correctAnswer = "Setelah berusaha keras, mereka akhirnya meraih juara.",
        illustrationRes = 0,
        audioToSpeak = "经过努力，他们终于获得了冠军。",
        options = listOf(
            "Setelah berusaha keras, mereka akhirnya meraih juara.",
            "Para atlet setiap hari tekun berlatih keras.",
            "Banyak berlatih baru bisa mahir menguasai keahlian ini.",
            "Jalan ini sangat lurus."
        )
    ),

    Exercise(
        id = "u132_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wasit meniup peluit tanda pertandingan berakhir.",
        targetHanzi = "裁判 吹响了 比赛 结束 的 哨声。",
        targetPinyin = "Cáipàn chuīxiǎngle bǐsài jiéshù de shàoshēng.",
        wordChips = listOf("的:de", "裁判:Cáipàn", "比赛:bǐsài", "吹响了:chuīxiǎngle", "哨声。:shàoshēng.", "结束:jiéshù"),
        correctAnswer = "裁判,吹响了,比赛,结束,的,哨声。",
        illustrationRes = 0,
        audioToSpeak = "裁判吹响了比赛结束的哨声。"
    ),

    Exercise(
        id = "u132_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berusaha keras, mereka akhirnya meraih juara.",
        targetHanzi = "经过 努力， 他们 终于 获得了 冠军。",
        targetPinyin = "Jīngguò nǔlì, tāmen zhōngyú huòdéle guànjūn.",
        wordChips = listOf("他们:tāmen", "冠军。:guànjūn.", "获得了:huòdéle", "努力，:nǔlì,", "经过:Jīngguò", "终于:zhōngyú"),
        correctAnswer = "经过,努力，,他们,终于,获得了,冠军。",
        audioToSpeak = "经过努力，他们终于获得了冠军。"
    )
)
