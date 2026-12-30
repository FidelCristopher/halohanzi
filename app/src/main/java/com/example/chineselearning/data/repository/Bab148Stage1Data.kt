package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage1Part1Exercises = listOf(
    Exercise(
        id = "u148_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个词汇很常用。",
        targetPinyin = "Zhège cíhuì hěn chángyòng.",
        targetTranslation = "Kosakata ini sangat sering dipakai.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "常用。:chángyòng.", "词汇:cíhuì", "这个:Zhège"),
        correctAnswer = "这个,词汇,很,常用。",
        audioToSpeak = "这个词汇很常用。"
    ),
    Exercise(
        id = "u148_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个字怎么读音？",
        targetPinyin = "Zhège zì zěnme dúyīn?",
        targetTranslation = "Bagaimana pelafalan huruf ini?",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("怎么:zěnme", "字:zì", "读音？:dúyīn?", "这个:Zhège"),
        correctAnswer = "这个,字,怎么,读音？",
        audioToSpeak = "这个字怎么读音？"
    ),
    Exercise(
        id = "u148_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个词汇很常用。",
        targetPinyin = "Zhège cíhuì hěn chángyòng.",
        targetTranslation = "Kosakata ini sangat sering dipakai.",
        sentenceWithBlank = "____ 词汇 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "常用。:chángyòng.", "很:hěn", "词汇:cíhuì"),
        correctAnswer = "这个,常用。",
        audioToSpeak = "这个词汇很常用。"
    ),
    Exercise(
        id = "u148_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个字怎么读音？",
        targetPinyin = "Zhège zì zěnme dúyīn?",
        targetTranslation = "Bagaimana pelafalan huruf ini?",
        sentenceWithBlank = "____ 字 怎么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "读音？:dúyīn?", "怎么:zěnme", "字:zì"),
        correctAnswer = "这个,读音？",
        audioToSpeak = "这个字怎么读音？"
    ),
    Exercise(
        id = "u148_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词汇",
        targetPinyin = "cíhuì",
        targetTranslation = "Kosakata",
        correctAnswer = "Kosakata",
        audioToSpeak = "词汇",
        pictureOptions = listOf(
            PictureOption("u148_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s1_p1_opt1_1", "Kosakata", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u148_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u148_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读音",
        targetPinyin = "dúyīn",
        targetTranslation = "Pelafalan bacaan",
        correctAnswer = "Pelafalan bacaan",
        audioToSpeak = "读音",
        pictureOptions = listOf(
            PictureOption("u148_s1_p1_opt2_1", "Pelafalan bacaan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u148_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u148_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u148_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语音",
        targetPinyin = "yǔyīn",
        targetTranslation = "Fonetik / suara ujaran",
        correctAnswer = "Fonetik / suara ujaran",
        audioToSpeak = "语音",
        pictureOptions = listOf(
            PictureOption("u148_s1_p1_q3_pc1_opt3", "Fonetik / suara ujaran", "", R.drawable.art_body_ear, true),
            PictureOption("u148_s1_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s1_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s1_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u148_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s1_p1_m3_1", "词汇", "cíhuì", "Kosakata"),
            MatchPairItem("u148_s1_p1_m3_2", "读音", "dúyīn", "Pelafalan bacaan"),
            MatchPairItem("u148_s1_p1_m3_3", "语音", "yǔyīn", "Fonetik / suara ujaran")
        )
    ),

    Exercise(
        id = "u148_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kosakata",
        sentenceWithBlank = "词汇 (________)",
        targetHanzi = "词汇",
        targetPinyin = "cíhuì",
        correctAnswer = "cihui",
        keyboardKeys = listOf("c", "i", "h", "u", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "词汇"
    ),

    Exercise(
        id = "u148_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pelafalan bacaan",
        sentenceWithBlank = "读音 (________)",
        targetHanzi = "读音",
        targetPinyin = "dúyīn",
        correctAnswer = "duyin",
        keyboardKeys = listOf("d", "u", "y", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "读音"
    ),

    Exercise(
        id = "u148_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 词汇 很 常用。",
        targetPinyin = "Zhège cíhuì hěn chángyòng.",
        targetTranslation = "Kosakata ini sangat sering dipakai.",
        correctAnswer = "Kosakata ini sangat sering dipakai.",
        audioToSpeak = "这个词汇很常用。",
        options = listOf(
            "Kosakata ini sangat sering dipakai.",
            "Pengucapanmu sangat standar.",
            "Lirik lagu ini sungguh indah.",
            "Guru menyuruh kami mendengarkan rekaman teks."
        )
    ),

    Exercise(
        id = "u148_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 字 怎么 读音？",
        targetPinyin = "Zhège zì zěnme dúyīn?",
        targetTranslation = "Bagaimana pelafalan huruf ini?",
        correctAnswer = "Bagaimana pelafalan huruf ini?",
        illustrationRes = 0,
        audioToSpeak = "这个字怎么读音？",
        options = listOf(
            "Bagaimana pelafalan huruf ini?",
            "Guru menyuruh kami mendengarkan rekaman teks.",
            "Saya sudah merekam ucapan ini.",
            "Hal ini sangat bermakna."
        )
    ),

    Exercise(
        id = "u148_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kosakata ini sangat sering dipakai.",
        targetHanzi = "这个 词汇 很 常用。",
        targetPinyin = "Zhège cíhuì hěn chángyòng.",
        wordChips = listOf("很:hěn", "常用。:chángyòng.", "词汇:cíhuì", "这个:Zhège"),
        correctAnswer = "这个,词汇,很,常用。",
        illustrationRes = 0,
        audioToSpeak = "这个词汇很常用。"
    ),

    Exercise(
        id = "u148_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimana pelafalan huruf ini?",
        targetHanzi = "这个 字 怎么 读音？",
        targetPinyin = "Zhège zì zěnme dúyīn?",
        wordChips = listOf("怎么:zěnme", "字:zì", "读音？:dúyīn?", "这个:Zhège"),
        correctAnswer = "这个,字,怎么,读音？",
        audioToSpeak = "这个字怎么读音？"
    )
)

val bab148Stage1Part2Exercises = listOf(
    Exercise(
        id = "u148_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读音",
        targetPinyin = "dúyīn",
        targetTranslation = "Pelafalan bacaan",
        correctAnswer = "Pelafalan bacaan",
        audioToSpeak = "读音",
        pictureOptions = listOf(
            PictureOption("u148_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u148_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u148_s1_p2_opt1_1", "Pelafalan bacaan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u148_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语音",
        targetPinyin = "yǔyīn",
        targetTranslation = "Fonetik / suara ujaran",
        correctAnswer = "Fonetik / suara ujaran",
        audioToSpeak = "语音",
        pictureOptions = listOf(
            PictureOption("u148_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u148_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s1_p2_opt2_1", "Fonetik / suara ujaran", "", R.drawable.art_body_ear, true)
        )
    ),

    Exercise(
        id = "u148_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词汇",
        targetPinyin = "cíhuì",
        targetTranslation = "Kosakata",
        correctAnswer = "Kosakata",
        audioToSpeak = "词汇",
        pictureOptions = listOf(
            PictureOption("u148_s1_p2_q3_pc1_opt1", "Kosakata", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u148_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u148_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s1_p2_m3_1", "词汇", "cíhuì", "Kosakata"),
            MatchPairItem("u148_s1_p2_m3_2", "读音", "dúyīn", "Pelafalan bacaan"),
            MatchPairItem("u148_s1_p2_m3_3", "语音", "yǔyīn", "Fonetik / suara ujaran")
        )
    ),

    Exercise(
        id = "u148_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pelafalan bacaan",
        sentenceWithBlank = "读音 (________)",
        targetHanzi = "读音",
        targetPinyin = "dúyīn",
        correctAnswer = "duyin",
        keyboardKeys = listOf("d", "u", "y", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "读音"
    ),

    Exercise(
        id = "u148_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Fonetik / suara ujaran",
        sentenceWithBlank = "语音 (________)",
        targetHanzi = "语音",
        targetPinyin = "yǔyīn",
        correctAnswer = "yuyin",
        keyboardKeys = listOf("y", "u", "i", "n", "a", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "语音"
    ),

    Exercise(
        id = "u148_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 给 你 发 了 语音。",
        targetPinyin = "Wǒ gěi nǐ fā le yǔyīn.",
        targetTranslation = "Saya sudah mengirim pesan suara kepadamu.",
        correctAnswer = "Saya sudah mengirim pesan suara kepadamu.",
        audioToSpeak = "我给你发了语音。",
        options = listOf(
            "Saya sudah mengirim pesan suara kepadamu.",
            "Lirik lagu ini sungguh indah.",
            "Guru menyuruh kami mendengarkan rekaman teks.",
            "Saya sudah merekam ucapan ini."
        )
    ),

    Exercise(
        id = "u148_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 听 可以 提高 语音 水平。",
        targetPinyin = "Duō tīng kěyǐ tígāo yǔyīn shuǐpíng.",
        targetTranslation = "Banyak mendengar bisa meningkatkan kemampuan fonetik.",
        correctAnswer = "Banyak mendengar bisa meningkatkan kemampuan fonetik.",
        illustrationRes = 0,
        audioToSpeak = "多听可以提高语音水平。",
        options = listOf(
            "Banyak mendengar bisa meningkatkan kemampuan fonetik.",
            "Saya sudah merekam ucapan ini.",
            "Hal ini sangat bermakna.",
            "Saya paling suka pelajaran bahasa dan sastra."
        )
    ),

    Exercise(
        id = "u148_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mengirim pesan suara kepadamu.",
        targetHanzi = "我 给 你 发 了 语音。",
        targetPinyin = "Wǒ gěi nǐ fā le yǔyīn.",
        wordChips = listOf("语音。:yǔyīn.", "给:gěi", "我:Wǒ", "你:nǐ", "发:fā", "了:le"),
        correctAnswer = "我,给,你,发,了,语音。",
        illustrationRes = 0,
        audioToSpeak = "我给你发了语音。"
    ),

    Exercise(
        id = "u148_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak mendengar bisa meningkatkan kemampuan fonetik.",
        targetHanzi = "多 听 可以 提高 语音 水平。",
        targetPinyin = "Duō tīng kěyǐ tígāo yǔyīn shuǐpíng.",
        wordChips = listOf("听:tīng", "多:Duō", "提高:tígāo", "可以:kěyǐ", "水平。:shuǐpíng.", "语音:yǔyīn"),
        correctAnswer = "多,听,可以,提高,语音,水平。",
        audioToSpeak = "多听可以提高语音水平。"
    )
)
