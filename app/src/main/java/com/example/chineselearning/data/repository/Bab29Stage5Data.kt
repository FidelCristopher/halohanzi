package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 29 - Stage 5: Ingat & Memperkenalkan
 * Kosakata: 记得 (jìde), 介绍 (jièshào)
 */

val bab29Stage5Part1Exercises = listOf(
    Exercise(
        id = "u29_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门记得带手机",
        targetPinyin = "Chūmén jìde dài shǒujī",
        targetTranslation = "Keluar rumah ingat bawa ponsel.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("出门:Chūmén", "记得:jìde", "手机:shǒujī", "带:dài"),
        correctAnswer = "出门,记得,带,手机",
        audioToSpeak = "出门记得带手机。"
    ),
    Exercise(
        id = "u29_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请介绍一下你自己",
        targetPinyin = "Qǐng jièshào yíxià nǐ zìjǐ",
        targetTranslation = "Silakan perkenalkan dirimu sebentar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "介绍:jièshào", "自己:zìjǐ", "你:nǐ", "一下:yíxià"),
        correctAnswer = "请,介绍,一下,你,自己",
        audioToSpeak = "请介绍一下你自己。"
    ),
    Exercise(
        id = "u29_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门记得带手机",
        targetPinyin = "Chūmén jìde dài shǒujī",
        targetTranslation = "Keluar rumah ingat bawa ponsel.",
        sentenceWithBlank = "____ 记得 带 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "手机:shǒujī", "记得:jìde", "带:dài"),
        correctAnswer = "出门,手机",
        audioToSpeak = "出门记得带手机。"
    ),
    Exercise(
        id = "u29_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请介绍一下你自己",
        targetPinyin = "Qǐng jièshào yíxià nǐ zìjǐ",
        targetTranslation = "Silakan perkenalkan dirimu sebentar.",
        sentenceWithBlank = "____ 介绍 一下 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "自己:zìjǐ", "介绍:jièshào", "你:nǐ"),
        correctAnswer = "请,自己",
        audioToSpeak = "请介绍一下你自己。"
    ),
    Exercise(
        id = "u29_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记得",
        targetPinyin = "jìde",
        targetTranslation = "ingat",
        correctAnswer = "ingat",
        audioToSpeak = "记得",
        pictureOptions = listOf(
            PictureOption("u29_s5_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u29_s5_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u29_s5_p1_p1_1", "ingat", "", R.drawable.art_action_think, true),
            PictureOption("u29_s5_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u29_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "介绍",
        targetPinyin = "jièshào",
        targetTranslation = "memperkenalkan",
        correctAnswer = "memperkenalkan",
        audioToSpeak = "介绍",
        pictureOptions = listOf(
            PictureOption("u29_s5_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u29_s5_p1_p2_1", "memperkenalkan", "", R.drawable.art_gram_podium, true),
            PictureOption("u29_s5_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u29_s5_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u29_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s5_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u29_s5_p1_q3_pc1_opt1", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s5_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u29_s5_p1_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u29_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s5_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u29_s5_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u29_s5_p1_q3_pc2_opt4", "maka / jadi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u29_s5_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u29_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s5_p1_q3_1", "记得", "jìde", "ingat"),
            MatchPairItem("u29_s5_p1_q3_2", "介绍", "jièshào", "memperkenalkan"),
            MatchPairItem("u29_s5_p1_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s5_p1_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ingat",
        sentenceWithBlank = "记得 (________)",
        targetHanzi = "记得",
        targetPinyin = "jìde",
        correctAnswer = "jide",
        keyboardKeys = listOf("j", "i", "d", "e", "a", "o", "u", "b", "g", "h", "l", "m"),
        audioToSpeak = "记得"
    ),
    Exercise(
        id = "u29_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkenalkan",
        sentenceWithBlank = "介绍 (________)",
        targetHanzi = "介绍",
        targetPinyin = "jièshào",
        correctAnswer = "jieshao",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "介绍"
    ),
    Exercise(
        id = "u29_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 记得 带 手机",
        targetPinyin = "Chūmén jìde dài shǒujī",
        targetTranslation = "Keluar rumah ingat bawa ponsel.",
        options = listOf(
            "Keluar rumah ingat bawa ponsel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keluar rumah ingat bawa ponsel.",
        audioToSpeak = "出门记得带手机。"
    ),
    Exercise(
        id = "u29_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 介绍 一下 你 自己",
        targetPinyin = "Qǐng jièshào yíxià nǐ zìjǐ",
        targetTranslation = "Silakan perkenalkan dirimu sebentar.",
        options = listOf(
            "Silakan perkenalkan dirimu sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan perkenalkan dirimu sebentar.",
        audioToSpeak = "请介绍一下你自己。"
    ),
    Exercise(
        id = "u29_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 记得 带 手机",
        targetPinyin = "Chūmén jìde dài shǒujī",
        targetTranslation = "Keluar rumah ingat bawa ponsel.",
        sentenceWithBlank = "Keluar rumah ________ bawa ponsel.",
        options = listOf("mengapa", "karena", "ingat", "maka"),
        correctAnswer = "ingat",
        audioToSpeak = "出门记得带手机。"
    ),
    Exercise(
        id = "u29_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluar rumah ingat bawa ponsel.",
        targetHanzi = "出门 记得 带 手机",
        targetPinyin = "Chūmén jìde dài shǒujī",
        wordChips = listOf("出门:Chūmén", "记得:jìde", "手机:shǒujī", "带:dài"),
        correctAnswer = "出门,记得,带,手机",
        illustrationRes = 0,
        audioToSpeak = "出门记得带手机。"
    ),
    Exercise(
        id = "u29_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan perkenalkan dirimu sebentar.",
        targetHanzi = "请 介绍 一下 你 自己",
        targetPinyin = "Qǐng jièshào yíxià nǐ zìjǐ",
        wordChips = listOf("请:Qǐng", "介绍:jièshào", "自己:zìjǐ", "你:nǐ", "一下:yíxià"),
        correctAnswer = "请,介绍,一下,你,自己",
        audioToSpeak = "请介绍一下你自己。"
    )
)

val bab29Stage5Part2Exercises = listOf(
    Exercise(
        id = "u29_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记得",
        targetPinyin = "jìde",
        targetTranslation = "ingat",
        correctAnswer = "ingat",
        audioToSpeak = "记得",
        pictureOptions = listOf(
            PictureOption("u29_s5_p2_p1_1", "ingat", "", R.drawable.art_action_think, true),
            PictureOption("u29_s5_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u29_s5_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u29_s5_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u29_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "介绍",
        targetPinyin = "jièshào",
        targetTranslation = "memperkenalkan",
        correctAnswer = "memperkenalkan",
        audioToSpeak = "介绍",
        pictureOptions = listOf(
            PictureOption("u29_s5_p2_p2_1", "memperkenalkan", "", R.drawable.art_gram_podium, true),
            PictureOption("u29_s5_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u29_s5_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u29_s5_p2_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u29_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s5_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u29_s5_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u29_s5_p2_q3_pc1_opt1", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s5_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u29_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s5_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u29_s5_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u29_s5_p2_q3_pc2_opt4", "maka / jadi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u29_s5_p2_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u29_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s5_p2_q3_1", "记得", "jìde", "ingat"),
            MatchPairItem("u29_s5_p2_q3_2", "介绍", "jièshào", "memperkenalkan"),
            MatchPairItem("u29_s5_p2_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s5_p2_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ingat",
        sentenceWithBlank = "记得 (________)",
        targetHanzi = "记得",
        targetPinyin = "jìde",
        correctAnswer = "jide",
        keyboardKeys = listOf("j", "i", "d", "e", "a", "o", "u", "b", "g", "h", "l", "m"),
        audioToSpeak = "记得"
    ),
    Exercise(
        id = "u29_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkenalkan",
        sentenceWithBlank = "介绍 (________)",
        targetHanzi = "介绍",
        targetPinyin = "jièshào",
        correctAnswer = "jieshao",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "介绍"
    ),
    Exercise(
        id = "u29_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我还 记得 第一次 来北京 时的 情景",
        targetPinyin = "Wǒhái jìde dìyīcì láiBěijīng shíde qíngjǐng",
        targetTranslation = "Saya masih ingat suasana saat pertama kali datang ke Beijing.",
        options = listOf(
            "Saya masih ingat suasana saat pertama kali datang ke Beijing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya masih ingat suasana saat pertama kali datang ke Beijing.",
        audioToSpeak = "我还记得第一次来北京时的情景。"
    ),
    Exercise(
        id = "u29_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我来给 大家 介绍 一位 新 同学",
        targetPinyin = "Wǒláigěi dàjiā jièshào yíwèi xīn tóngxué",
        targetTranslation = "Saya kenalkan kepada semuanya seorang teman sekelas baru.",
        options = listOf(
            "Saya kenalkan kepada semuanya seorang teman sekelas baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya kenalkan kepada semuanya seorang teman sekelas baru.",
        audioToSpeak = "我来给大家介绍一位新同学。"
    ),
    Exercise(
        id = "u29_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我还 记得 第一次 来北京 时的 情景",
        targetPinyin = "Wǒhái jìde dìyīcì láiBěijīng shíde qíngjǐng",
        targetTranslation = "Saya masih ingat suasana saat pertama kali datang ke Beijing.",
        sentenceWithBlank = "Saya masih ________ suasana saat pertama kali datang ke Beijing.",
        options = listOf("ingat", "maka", "karena", "mengapa"),
        correctAnswer = "ingat",
        audioToSpeak = "我还记得第一次来北京时的情景。"
    ),
    Exercise(
        id = "u29_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya masih ingat suasana saat pertama kali datang ke Beijing.",
        targetHanzi = "我还 记得 第一次 来北京 时的 情景",
        targetPinyin = "Wǒhái jìde dìyīcì láiBěijīng shíde qíngjǐng",
        wordChips = listOf("情景:qíngjǐng", "第一次:dìyīcì", "记得:jìde", "时的:shíde", "我还:Wǒhái", "来北京:láiBěijīng"),
        correctAnswer = "我还,记得,第一次,来北京,时的,情景",
        illustrationRes = 0,
        audioToSpeak = "我还记得第一次来北京时的情景。"
    ),
    Exercise(
        id = "u29_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya kenalkan kepada semuanya seorang teman sekelas baru.",
        targetHanzi = "我来给 大家 介绍 一位 新 同学",
        targetPinyin = "Wǒláigěi dàjiā jièshào yíwèi xīn tóngxué",
        wordChips = listOf("一位:yíwèi", "我来给:Wǒláigěi", "同学:tóngxué", "新:xīn", "大家:dàjiā", "介绍:jièshào"),
        correctAnswer = "我来给,大家,介绍,一位,新,同学",
        audioToSpeak = "我来给大家介绍一位新同学。"
    )
)
