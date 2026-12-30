package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 237 - Stage 5: Bertengkar, Berkelahi & Kokoh
 * Kosakata: 吵架 (chǎojià), 打架 (dǎjià), 牢 (láo)
 */

val bab237Stage5Part1Exercises = listOf(
    Exercise(
        id = "u237_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夫妻之间偶尔吵架很正常",
        targetPinyin = "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng",
        targetTranslation = "Pasangan suami istri sesekali bertengkar itu hal biasa.",
        dialogueSpeakerText = "小朋友之间要友好相处别打架",
        dialogueSpeakerPinyin = "Xiǎopéngyou zhījiān yào yǒuhǎo xiāngchǔ bié dǎjià",
        dialogueBlankIsFirst = true,
        wordChips = listOf("之间:zhījiān", "很:hěn", "夫妻:Fūqī", "正常:zhèngcháng", "偶尔:ǒu'ěr", "吵架:chǎojià"),
        correctAnswer = "夫妻,之间,偶尔,吵架,很,正常",
        audioToSpeak = "夫妻之间偶尔吵架很正常。"
    ),
    Exercise(
        id = "u237_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小朋友之间要友好相处别打架",
        targetPinyin = "Xiǎopéngyou zhījiān yào yǒuhǎo xiāngchǔ bié dǎjià",
        targetTranslation = "Sesama anak-anak harus rukun, jangan berkelahi.",
        dialogueSpeakerText = "夫妻之间偶尔吵架很正常",
        dialogueSpeakerPinyin = "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小朋友:Xiǎopéngyou", "之间:zhījiān", "打架:dǎjià", "要:yào", "别:bié", "友好:yǒuhǎo", "相处:xiāngchǔ"),
        correctAnswer = "小朋友,之间,要,友好,相处,别,打架",
        audioToSpeak = "小朋友之间要友好相处别打架。"
    ),
    Exercise(
        id = "u237_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夫妻之间偶尔吵架很正常",
        targetPinyin = "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng",
        targetTranslation = "Pasangan suami istri sesekali bertengkar itu hal biasa.",
        sentenceWithBlank = "____ 之间 偶尔 吵架 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夫妻:Fūqī", "正常:zhèngcháng", "之间:zhījiān", "很:hěn"),
        correctAnswer = "夫妻,正常",
        audioToSpeak = "夫妻之间偶尔吵架很正常。"
    ),
    Exercise(
        id = "u237_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小朋友之间要友好相处别打架",
        targetPinyin = "Xiǎopéngyou zhījiān yào yǒuhǎo xiāngchǔ bié dǎjià",
        targetTranslation = "Sesama anak-anak harus rukun, jangan berkelahi.",
        sentenceWithBlank = "____ 之间 要 友好 相处 别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小朋友:Xiǎopéngyou", "打架:dǎjià", "之间:zhījiān", "要:yào"),
        correctAnswer = "小朋友,打架",
        audioToSpeak = "小朋友之间要友好相处别打架。"
    ),
    Exercise(
        id = "u237_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吵架",
        targetPinyin = "chǎojià",
        targetTranslation = "bertengkar mulut",
        correctAnswer = "bertengkar mulut",
        audioToSpeak = "吵架",
        pictureOptions = listOf(
            PictureOption("u237_s5_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u237_s5_p1_p1_1", "bertengkar mulut", "", R.drawable.art_body_mouth, true),
            PictureOption("u237_s5_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u237_s5_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u237_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打架",
        targetPinyin = "dǎjià",
        targetTranslation = "berkelahi",
        correctAnswer = "berkelahi",
        audioToSpeak = "打架",
        pictureOptions = listOf(
            PictureOption("u237_s5_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u237_s5_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u237_s5_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u237_s5_p1_p2_1", "berkelahi", "", R.drawable.art_action_fight, true)
        )
    ),
    Exercise(
        id = "u237_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s5_p1_q3_pc1_opt4", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s5_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u237_s5_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u237_s5_p1_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u237_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s5_p1_q3_pc2_opt2", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s5_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u237_s5_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u237_s5_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u237_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s5_p1_q3_1", "吵架", "chǎojià", "bertengkar mulut"),
            MatchPairItem("u237_s5_p1_q3_2", "打架", "dǎjià", "berkelahi"),
            MatchPairItem("u237_s5_p1_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s5_p1_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertengkar mulut",
        sentenceWithBlank = "吵架 (________)",
        targetHanzi = "吵架",
        targetPinyin = "chǎojià",
        correctAnswer = "chaojia",
        keyboardKeys = listOf("c", "h", "a", "o", "j", "i", "e", "u", "b", "d", "g", "l"),
        audioToSpeak = "吵架"
    ),
    Exercise(
        id = "u237_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkelahi",
        sentenceWithBlank = "打架 (________)",
        targetHanzi = "打架",
        targetPinyin = "dǎjià",
        correctAnswer = "dajia",
        keyboardKeys = listOf("d", "a", "j", "i", "e", "o", "u", "b", "g", "h", "l", "m"),
        audioToSpeak = "打架"
    ),
    Exercise(
        id = "u237_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夫妻 之间 偶尔 吵架 很 正常",
        targetPinyin = "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng",
        targetTranslation = "Pasangan suami istri sesekali bertengkar itu hal biasa.",
        options = listOf(
            "Pasangan suami istri sesekali bertengkar itu hal biasa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pasangan suami istri sesekali bertengkar itu hal biasa.",
        audioToSpeak = "夫妻之间偶尔吵架很正常。"
    ),
    Exercise(
        id = "u237_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小朋友 之间 要 友好 相处 别 打架",
        targetPinyin = "Xiǎopéngyou zhījiān yào yǒuhǎo xiāngchǔ bié dǎjià",
        targetTranslation = "Sesama anak-anak harus rukun, jangan berkelahi.",
        options = listOf(
            "Sesama anak-anak harus rukun, jangan berkelahi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sesama anak-anak harus rukun, jangan berkelahi.",
        audioToSpeak = "小朋友之间要友好相处别打架。"
    ),
    Exercise(
        id = "u237_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "夫妻 之间 偶尔 吵架 很 正常",
        targetPinyin = "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng",
        targetTranslation = "Pasangan suami istri sesekali bertengkar itu hal biasa.",
        sentenceWithBlank = "Arti dari 「吵架」 adalah ________.",
        options = listOf("grup perusahaan", "bertengkar mulut", "mengelola", "menggabungkan"),
        correctAnswer = "bertengkar mulut",
        audioToSpeak = "夫妻之间偶尔吵架很正常。"
    ),
    Exercise(
        id = "u237_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pasangan suami istri sesekali bertengkar itu hal biasa.",
        targetHanzi = "夫妻 之间 偶尔 吵架 很 正常",
        targetPinyin = "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng",
        wordChips = listOf("之间:zhījiān", "很:hěn", "夫妻:Fūqī", "正常:zhèngcháng", "偶尔:ǒu'ěr", "吵架:chǎojià"),
        correctAnswer = "夫妻,之间,偶尔,吵架,很,正常",
        illustrationRes = 0,
        audioToSpeak = "夫妻之间偶尔吵架很正常。"
    ),
    Exercise(
        id = "u237_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sesama anak-anak harus rukun, jangan berkelahi.",
        targetHanzi = "小朋友 之间 要 友好 相处 别 打架",
        targetPinyin = "Xiǎopéngyou zhījiān yào yǒuhǎo xiāngchǔ bié dǎjià",
        wordChips = listOf("小朋友:Xiǎopéngyou", "之间:zhījiān", "打架:dǎjià", "要:yào", "别:bié", "友好:yǒuhǎo", "相处:xiāngchǔ"),
        correctAnswer = "小朋友,之间,要,友好,相处,别,打架",
        audioToSpeak = "小朋友之间要友好相处别打架。"
    )
)

val bab237Stage5Part2Exercises = listOf(
    Exercise(
        id = "u237_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打架",
        targetPinyin = "dǎjià",
        targetTranslation = "berkelahi",
        correctAnswer = "berkelahi",
        audioToSpeak = "打架",
        pictureOptions = listOf(
            PictureOption("u237_s5_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u237_s5_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u237_s5_p2_p1_1", "berkelahi", "", R.drawable.art_action_fight, true),
            PictureOption("u237_s5_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u237_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牢",
        targetPinyin = "láo",
        targetTranslation = "kuat / kokoh",
        correctAnswer = "kuat / kokoh",
        audioToSpeak = "牢",
        pictureOptions = listOf(
            PictureOption("u237_s5_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u237_s5_p2_p2_1", "kuat / kokoh", "", R.drawable.art_med_healthy, true),
            PictureOption("u237_s5_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u237_s5_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u237_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s5_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u237_s5_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u237_s5_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u237_s5_p2_q3_pc1_opt4", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u237_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s5_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u237_s5_p2_q3_pc2_opt4", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s5_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u237_s5_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u237_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s5_p2_q3_1", "打架", "dǎjià", "berkelahi"),
            MatchPairItem("u237_s5_p2_q3_2", "牢", "láo", "kuat / kokoh"),
            MatchPairItem("u237_s5_p2_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s5_p2_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkelahi",
        sentenceWithBlank = "打架 (________)",
        targetHanzi = "打架",
        targetPinyin = "dǎjià",
        correctAnswer = "dajia",
        keyboardKeys = listOf("d", "a", "j", "i", "e", "o", "u", "b", "g", "h", "l", "m"),
        audioToSpeak = "打架"
    ),
    Exercise(
        id = "u237_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat / kokoh",
        sentenceWithBlank = "牢 (________)",
        targetHanzi = "牢",
        targetPinyin = "láo",
        correctAnswer = "lao",
        keyboardKeys = listOf("l", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "牢"
    ),
    Exercise(
        id = "u237_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 绳结 系得 很 牢 不 会 松开",
        targetPinyin = "Zhège shéngjié jìde hěn láo bù huì sōngkāi",
        targetTranslation = "Simpul tali ini diikat sangat kuat, tidak akan lepas.",
        options = listOf(
            "Simpul tali ini diikat sangat kuat, tidak akan lepas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Simpul tali ini diikat sangat kuat, tidak akan lepas.",
        audioToSpeak = "这个绳结系得很牢不会松开。"
    ),
    Exercise(
        id = "u237_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 昨天 吵架 了 今天 又 和好 了",
        targetPinyin = "Tāmen zuótiān chǎojià le jīntiān yòu héhǎo le",
        targetTranslation = "Mereka kemarin bertengkar, hari ini sudah berbaikan lagi.",
        options = listOf(
            "Mereka kemarin bertengkar, hari ini sudah berbaikan lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mereka kemarin bertengkar, hari ini sudah berbaikan lagi.",
        audioToSpeak = "他们昨天吵架了今天又和好了。"
    ),
    Exercise(
        id = "u237_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 绳结 系得 很 牢 不 会 松开",
        targetPinyin = "Zhège shéngjié jìde hěn láo bù huì sōngkāi",
        targetTranslation = "Simpul tali ini diikat sangat kuat, tidak akan lepas.",
        sentenceWithBlank = "Arti dari 「打架」 adalah ________.",
        options = listOf("menggabungkan", "grup perusahaan", "mengelola", "berkelahi"),
        correctAnswer = "berkelahi",
        audioToSpeak = "这个绳结系得很牢不会松开。"
    ),
    Exercise(
        id = "u237_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Simpul tali ini diikat sangat kuat, tidak akan lepas.",
        targetHanzi = "这个 绳结 系得 很 牢 不 会 松开",
        targetPinyin = "Zhège shéngjié jìde hěn láo bù huì sōngkāi",
        wordChips = listOf("不:bù", "会:huì", "这个:Zhège", "绳结:shéngjié", "系得:jìde", "松开:sōngkāi", "牢:láo", "很:hěn"),
        correctAnswer = "这个,绳结,系得,很,牢,不,会,松开",
        illustrationRes = 0,
        audioToSpeak = "这个绳结系得很牢不会松开。"
    ),
    Exercise(
        id = "u237_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mereka kemarin bertengkar, hari ini sudah berbaikan lagi.",
        targetHanzi = "他们 昨天 吵架 了 今天 又 和好 了",
        targetPinyin = "Tāmen zuótiān chǎojià le jīntiān yòu héhǎo le",
        wordChips = listOf("他们:Tāmen", "了:le", "今天:jīntiān", "了:le", "昨天:zuótiān", "吵架:chǎojià", "和好:héhǎo", "又:yòu"),
        correctAnswer = "他们,昨天,吵架,了,今天,又,和好,了",
        audioToSpeak = "他们昨天吵架了今天又和好了。"
    )
)
