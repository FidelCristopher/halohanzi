package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage4Part1Exercises = listOf(
    Exercise(
        id = "u82_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "火车的速度很快。",
        targetPinyin = "Huǒchēde sùdù hěn kuài.",
        targetTranslation = "Kecepatan kereta sangat tinggi.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "快。:kuài.", "火车的:Huǒchēde", "速度:sùdù"),
        correctAnswer = "火车的,速度,很,快。",
        audioToSpeak = "火车的速度很快。"
    ),
    Exercise(
        id = "u82_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请慢点，降低车速。",
        targetPinyin = "Qǐng màndiǎn, jiàngdī chēsù.",
        targetTranslation = "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("车速。:chēsù.", "慢点，:màndiǎn,", "请:Qǐng", "降低:jiàngdī"),
        correctAnswer = "请,慢点，,降低,车速。",
        audioToSpeak = "请慢点，降低车速。"
    ),
    Exercise(
        id = "u82_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "火车的速度很快。",
        targetPinyin = "Huǒchēde sùdù hěn kuài.",
        targetTranslation = "Kecepatan kereta sangat tinggi.",
        sentenceWithBlank = "____ 速度 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("火车的:Huǒchēde", "快。:kuài.", "很:hěn", "速度:sùdù"),
        correctAnswer = "火车的,快。",
        audioToSpeak = "火车的速度很快。"
    ),
    Exercise(
        id = "u82_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请慢点，降低车速。",
        targetPinyin = "Qǐng màndiǎn, jiàngdī chēsù.",
        targetTranslation = "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
        sentenceWithBlank = "____ 慢点， 降低 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "车速。:chēsù.", "慢点，:màndiǎn,", "降低:jiàngdī"),
        correctAnswer = "请,车速。",
        audioToSpeak = "请慢点，降低车速。"
    ),
    Exercise(
        id = "u82_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "速度",
        targetPinyin = "sùdù",
        targetTranslation = "Kecepatan",
        correctAnswer = "Kecepatan",
        audioToSpeak = "速度",
        pictureOptions = listOf(
            PictureOption("u82_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u82_s4_p1_opt1_1", "Kecepatan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u82_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u82_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车速",
        targetPinyin = "chēsù",
        targetTranslation = "Kecepatan kendaraan",
        correctAnswer = "Kecepatan kendaraan",
        audioToSpeak = "车速",
        pictureOptions = listOf(
            PictureOption("u82_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u82_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u82_s4_p1_opt2_1", "Kecepatan kendaraan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u82_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高速",
        targetPinyin = "gāosù",
        targetTranslation = "Kecepatan tinggi / jalan tol",
        correctAnswer = "Kecepatan tinggi / jalan tol",
        audioToSpeak = "高速",
        pictureOptions = listOf(
            PictureOption("u82_s4_p1_q3_pc1_opt4", "Kecepatan tinggi / jalan tol", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s4_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u82_s4_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u82_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u82_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s4_p1_m3_1", "速度", "sùdù", "Kecepatan"),
            MatchPairItem("u82_s4_p1_m3_2", "车速", "chēsù", "Kecepatan kendaraan"),
            MatchPairItem("u82_s4_p1_m3_3", "高速", "gāosù", "Kecepatan tinggi / jalan tol")
        )
    ),

    Exercise(
        id = "u82_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kecepatan",
        sentenceWithBlank = "速度 (________)",
        targetHanzi = "速度",
        targetPinyin = "sùdù",
        correctAnswer = "sudu",
        keyboardKeys = listOf("s", "u", "d", "a", "e", "i", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "速度"
    ),

    Exercise(
        id = "u82_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kecepatan kendaraan",
        sentenceWithBlank = "车速 (________)",
        targetHanzi = "车速",
        targetPinyin = "chēsù",
        correctAnswer = "chesu",
        keyboardKeys = listOf("c", "h", "e", "s", "u", "a", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "车速"
    ),

    Exercise(
        id = "u82_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "火车的 速度 很 快。",
        targetPinyin = "Huǒchēde sùdù hěn kuài.",
        targetTranslation = "Kecepatan kereta sangat tinggi.",
        correctAnswer = "Kecepatan kereta sangat tinggi.",
        audioToSpeak = "火车的速度很快。",
        options = listOf(
            "Kecepatan kereta sangat tinggi.",
            "Saya naik kereta cepat ke Nanjing.",
            "Jalan ini langsung tembus ke stasiun kereta.",
            "Sekarang makin banyak orang membeli kendaraan listrik."
        )
    ),

    Exercise(
        id = "u82_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 慢点， 降低 车速。",
        targetPinyin = "Qǐng màndiǎn, jiàngdī chēsù.",
        targetTranslation = "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
        correctAnswer = "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
        illustrationRes = 0,
        audioToSpeak = "请慢点，降低车速。",
        options = listOf(
            "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
            "Kecepatan larinya lebih cepat daripada saya.",
            "Apakah di sini boleh parkir?",
            "Di depan ada sebuah area parkir."
        )
    ),

    Exercise(
        id = "u82_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kecepatan kereta sangat tinggi.",
        targetHanzi = "火车的 速度 很 快。",
        targetPinyin = "Huǒchēde sùdù hěn kuài.",
        wordChips = listOf("很:hěn", "快。:kuài.", "火车的:Huǒchēde", "速度:sùdù"),
        correctAnswer = "火车的,速度,很,快。",
        illustrationRes = 0,
        audioToSpeak = "火车的速度很快。"
    ),

    Exercise(
        id = "u82_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
        targetHanzi = "请 慢点， 降低 车速。",
        targetPinyin = "Qǐng màndiǎn, jiàngdī chēsù.",
        wordChips = listOf("车速。:chēsù.", "慢点，:màndiǎn,", "请:Qǐng", "降低:jiàngdī"),
        correctAnswer = "请,慢点，,降低,车速。",
        audioToSpeak = "请慢点，降低车速。"
    )
)

val bab82Stage4Part2Exercises = listOf(
    Exercise(
        id = "u82_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车速",
        targetPinyin = "chēsù",
        targetTranslation = "Kecepatan kendaraan",
        correctAnswer = "Kecepatan kendaraan",
        audioToSpeak = "车速",
        pictureOptions = listOf(
            PictureOption("u82_s4_p2_opt1_1", "Kecepatan kendaraan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u82_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u82_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u82_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高速",
        targetPinyin = "gāosù",
        targetTranslation = "Kecepatan tinggi / jalan tol",
        correctAnswer = "Kecepatan tinggi / jalan tol",
        audioToSpeak = "高速",
        pictureOptions = listOf(
            PictureOption("u82_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u82_s4_p2_opt2_1", "Kecepatan tinggi / jalan tol", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u82_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u82_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "速度",
        targetPinyin = "sùdù",
        targetTranslation = "Kecepatan",
        correctAnswer = "Kecepatan",
        audioToSpeak = "速度",
        pictureOptions = listOf(
            PictureOption("u82_s4_p2_q3_pc1_opt4", "Kecepatan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s4_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u82_s4_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u82_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u82_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s4_p2_m3_1", "速度", "sùdù", "Kecepatan"),
            MatchPairItem("u82_s4_p2_m3_2", "车速", "chēsù", "Kecepatan kendaraan"),
            MatchPairItem("u82_s4_p2_m3_3", "高速", "gāosù", "Kecepatan tinggi / jalan tol")
        )
    ),

    Exercise(
        id = "u82_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kecepatan kendaraan",
        sentenceWithBlank = "车速 (________)",
        targetHanzi = "车速",
        targetPinyin = "chēsù",
        correctAnswer = "chesu",
        keyboardKeys = listOf("c", "h", "e", "s", "u", "a", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "车速"
    ),

    Exercise(
        id = "u82_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kecepatan tinggi / jalan tol",
        sentenceWithBlank = "高速 (________)",
        targetHanzi = "高速",
        targetPinyin = "gāosù",
        correctAnswer = "gaosu",
        keyboardKeys = listOf("g", "a", "o", "s", "u", "e", "i", "n", "h", "t", "l", "m"),
        audioToSpeak = "高速"
    ),

    Exercise(
        id = "u82_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高速 公路 上 不能 停车。",
        targetPinyin = "Gāosù gōnglù shàng bùnéng tíngchē.",
        targetTranslation = "Di jalan tol tidak boleh berhenti parkir.",
        correctAnswer = "Di jalan tol tidak boleh berhenti parkir.",
        audioToSpeak = "高速公路上不能停车。",
        options = listOf(
            "Di jalan tol tidak boleh berhenti parkir.",
            "Jalan ini langsung tembus ke stasiun kereta.",
            "Sekarang makin banyak orang membeli kendaraan listrik.",
            "Kecepatan kereta sangat tinggi."
        )
    ),

    Exercise(
        id = "u82_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 跑步 速度 比 我 快。",
        targetPinyin = "Tā pǎobù sùdù bǐ wǒ kuài.",
        targetTranslation = "Kecepatan larinya lebih cepat daripada saya.",
        correctAnswer = "Kecepatan larinya lebih cepat daripada saya.",
        illustrationRes = 0,
        audioToSpeak = "他跑步速度比我快。",
        options = listOf(
            "Kecepatan larinya lebih cepat daripada saya.",
            "Apakah di sini boleh parkir?",
            "Di depan ada sebuah area parkir.",
            "Saat akhir pekan, tempat parkir di mal sangat sulit dicari."
        )
    ),

    Exercise(
        id = "u82_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di jalan tol tidak boleh berhenti parkir.",
        targetHanzi = "高速 公路 上 不能 停车。",
        targetPinyin = "Gāosù gōnglù shàng bùnéng tíngchē.",
        wordChips = listOf("不能:bùnéng", "停车。:tíngchē.", "公路:gōnglù", "上:shàng", "高速:Gāosù"),
        correctAnswer = "高速,公路,上,不能,停车。",
        illustrationRes = 0,
        audioToSpeak = "高速公路上不能停车。"
    ),

    Exercise(
        id = "u82_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kecepatan larinya lebih cepat daripada saya.",
        targetHanzi = "他 跑步 速度 比 我 快。",
        targetPinyin = "Tā pǎobù sùdù bǐ wǒ kuài.",
        wordChips = listOf("跑步:pǎobù", "他:Tā", "我:wǒ", "快。:kuài.", "速度:sùdù", "比:bǐ"),
        correctAnswer = "他,跑步,速度,比,我,快。",
        audioToSpeak = "他跑步速度比我快。"
    )
)
