package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab144Stage3Part1Exercises = listOf(
    Exercise(
        id = "u144_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "箱子的重量不轻。",
        targetPinyin = "Xiāngzi de zhòngliàng bù qīng.",
        targetTranslation = "Berat koper ini tidak ringan.",
        dialogueSpeakerText = "大象的特征很明显。",
        dialogueSpeakerPinyin = "Dàxiàng de tèzhēng hěn míngxiǎn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("箱子:Xiāngzi", "的:de", "不:bù", "重量:zhòngliàng", "轻。:qīng."),
        correctAnswer = "箱子,的,重量,不,轻。",
        audioToSpeak = "箱子的重量不轻。"
    ),
    Exercise(
        id = "u144_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大象的特征很明显。",
        targetPinyin = "Dàxiàng de tèzhēng hěn míngxiǎn.",
        targetTranslation = "Ciri khas gajah sangat jelas.",
        dialogueSpeakerText = "箱子的重量不轻。",
        dialogueSpeakerPinyin = "Xiāngzi de zhòngliàng bù qīng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "很:hěn", "明显。:míngxiǎn.", "特征:tèzhēng", "大象:Dàxiàng"),
        correctAnswer = "大象,的,特征,很,明显。",
        audioToSpeak = "大象的特征很明显。"
    ),
    Exercise(
        id = "u144_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "箱子的重量不轻。",
        targetPinyin = "Xiāngzi de zhòngliàng bù qīng.",
        targetTranslation = "Berat koper ini tidak ringan.",
        sentenceWithBlank = "____ 的 重量 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("箱子:Xiāngzi", "轻。:qīng.", "的:de", "不:bù"),
        correctAnswer = "箱子,轻。",
        audioToSpeak = "箱子的重量不轻。"
    ),
    Exercise(
        id = "u144_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大象的特征很明显。",
        targetPinyin = "Dàxiàng de tèzhēng hěn míngxiǎn.",
        targetTranslation = "Ciri khas gajah sangat jelas.",
        sentenceWithBlank = "____ 的 特征 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大象:Dàxiàng", "明显。:míngxiǎn.", "的:de", "很:hěn"),
        correctAnswer = "大象,明显。",
        audioToSpeak = "大象的特征很明显。"
    ),
    Exercise(
        id = "u144_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重量",
        targetPinyin = "zhòngliàng",
        targetTranslation = "berat",
        correctAnswer = "berat",
        audioToSpeak = "重量",
        pictureOptions = listOf(
            PictureOption("u144_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u144_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u144_s3_p1_opt1_1", "berat", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u144_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻重",
        targetPinyin = "qīngzhòng",
        targetTranslation = "berat ringan",
        correctAnswer = "berat ringan",
        audioToSpeak = "轻重",
        pictureOptions = listOf(
            PictureOption("u144_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u144_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s3_p1_opt2_1", "berat ringan", "", R.drawable.art_body_height, true),
            PictureOption("u144_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u144_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特征",
        targetPinyin = "tèzhēng",
        targetTranslation = "ciri khas, karakteristik",
        correctAnswer = "ciri khas, karakteristik",
        audioToSpeak = "特征",
        pictureOptions = listOf(
            PictureOption("u144_s3_p1_q3_pc1_opt1", "ciri khas, karakteristik", "", R.drawable.art_calendar_clock, true),
            PictureOption("u144_s3_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u144_s3_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u144_s3_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u144_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s3_p1_m3_1", "重量", "zhòngliàng", "berat"),
            MatchPairItem("u144_s3_p1_m3_2", "轻重", "qīngzhòng", "berat ringan"),
            MatchPairItem("u144_s3_p1_m3_3", "特征", "tèzhēng", "ciri khas, karakteristik")
        )
    ),

    Exercise(
        id = "u144_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat",
        sentenceWithBlank = "重量 (________)",
        targetHanzi = "重量",
        targetPinyin = "zhòngliàng",
        correctAnswer = "zhongliang",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "l", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "重量"
    ),

    Exercise(
        id = "u144_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat ringan",
        sentenceWithBlank = "轻重 (________)",
        targetHanzi = "轻重",
        targetPinyin = "qīngzhòng",
        correctAnswer = "qingzhong",
        keyboardKeys = listOf("q", "i", "n", "g", "z", "h", "o", "a", "e", "u", "s", "t"),
        audioToSpeak = "轻重"
    ),

    Exercise(
        id = "u144_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "箱子 的 重量 不 轻。",
        targetPinyin = "Xiāngzi de zhòngliàng bù qīng.",
        targetTranslation = "Berat koper ini tidak ringan.",
        correctAnswer = "Berat koper ini tidak ringan.",
        audioToSpeak = "箱子的重量不轻。",
        options = listOf(
            "Berat koper ini tidak ringan.",
            "Roti jika disimpan lama akan menjadi keras.",
            "Ciri khas gajah sangat jelas.",
            "Dalam bertindak harus bisa membedakan mana yang penting."
        )
    ),

    Exercise(
        id = "u144_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大象 的 特征 很 明显。",
        targetPinyin = "Dàxiàng de tèzhēng hěn míngxiǎn.",
        targetTranslation = "Ciri khas gajah sangat jelas.",
        correctAnswer = "Ciri khas gajah sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "大象的特征很明显。",
        options = listOf(
            "Ciri khas gajah sangat jelas.",
            "Balon merah terbang naik.",
            "Dunia penuh dengan hal-hal baru.",
            "Anak-anak suka bermain balon warna-warni."
        )
    ),

    Exercise(
        id = "u144_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berat koper ini tidak ringan.",
        targetHanzi = "箱子 的 重量 不 轻。",
        targetPinyin = "Xiāngzi de zhòngliàng bù qīng.",
        wordChips = listOf("箱子:Xiāngzi", "的:de", "不:bù", "重量:zhòngliàng", "轻。:qīng."),
        correctAnswer = "箱子,的,重量,不,轻。",
        illustrationRes = 0,
        audioToSpeak = "箱子的重量不轻。"
    ),

    Exercise(
        id = "u144_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ciri khas gajah sangat jelas.",
        targetHanzi = "大象 的 特征 很 明显。",
        targetPinyin = "Dàxiàng de tèzhēng hěn míngxiǎn.",
        wordChips = listOf("的:de", "很:hěn", "明显。:míngxiǎn.", "特征:tèzhēng", "大象:Dàxiàng"),
        correctAnswer = "大象,的,特征,很,明显。",
        audioToSpeak = "大象的特征很明显。"
    )
)

val bab144Stage3Part2Exercises = listOf(
    Exercise(
        id = "u144_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻重",
        targetPinyin = "qīngzhòng",
        targetTranslation = "berat ringan",
        correctAnswer = "berat ringan",
        audioToSpeak = "轻重",
        pictureOptions = listOf(
            PictureOption("u144_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u144_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u144_s3_p2_opt1_1", "berat ringan", "", R.drawable.art_body_height, true),
            PictureOption("u144_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u144_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特征",
        targetPinyin = "tèzhēng",
        targetTranslation = "ciri khas, karakteristik",
        correctAnswer = "ciri khas, karakteristik",
        audioToSpeak = "特征",
        pictureOptions = listOf(
            PictureOption("u144_s3_p2_opt2_1", "ciri khas, karakteristik", "", R.drawable.art_calendar_clock, true),
            PictureOption("u144_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u144_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u144_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u144_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重量",
        targetPinyin = "zhòngliàng",
        targetTranslation = "berat",
        correctAnswer = "berat",
        audioToSpeak = "重量",
        pictureOptions = listOf(
            PictureOption("u144_s3_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u144_s3_p2_q3_pc1_opt4", "berat", "", R.drawable.art_body_height, true),
            PictureOption("u144_s3_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u144_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s3_p2_m3_1", "重量", "zhòngliàng", "berat"),
            MatchPairItem("u144_s3_p2_m3_2", "轻重", "qīngzhòng", "berat ringan"),
            MatchPairItem("u144_s3_p2_m3_3", "特征", "tèzhēng", "ciri khas, karakteristik")
        )
    ),

    Exercise(
        id = "u144_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat ringan",
        sentenceWithBlank = "轻重 (________)",
        targetHanzi = "轻重",
        targetPinyin = "qīngzhòng",
        correctAnswer = "qingzhong",
        keyboardKeys = listOf("q", "i", "n", "g", "z", "h", "o", "a", "e", "u", "s", "t"),
        audioToSpeak = "轻重"
    ),

    Exercise(
        id = "u144_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ciri khas, karakteristik",
        sentenceWithBlank = "特征 (________)",
        targetHanzi = "特征",
        targetPinyin = "tèzhēng",
        correctAnswer = "tezheng",
        keyboardKeys = listOf("t", "e", "z", "h", "n", "g", "a", "i", "o", "u", "s", "l"),
        audioToSpeak = "特征"
    ),

    Exercise(
        id = "u144_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 事情 要 分 清 轻重。",
        targetPinyin = "Zuò shìqing yào fēn qīng qīngzhòng.",
        targetTranslation = "Dalam bertindak harus bisa membedakan mana yang penting.",
        correctAnswer = "Dalam bertindak harus bisa membedakan mana yang penting.",
        audioToSpeak = "做事情要分清轻重。",
        options = listOf(
            "Dalam bertindak harus bisa membedakan mana yang penting.",
            "Berat koper ini tidak ringan.",
            "Ciri khas gajah sangat jelas.",
            "Berat sekantong buah ini adalah tiga kilogram."
        )
    ),

    Exercise(
        id = "u144_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这袋 水果 重量 是 三 公斤。",
        targetPinyin = "Zhèdài shuǐguǒ zhòngliàng shì sān gōngjīn.",
        targetTranslation = "Berat sekantong buah ini adalah tiga kilogram.",
        correctAnswer = "Berat sekantong buah ini adalah tiga kilogram.",
        illustrationRes = 0,
        audioToSpeak = "这袋水果重量是三公斤。",
        options = listOf(
            "Berat sekantong buah ini adalah tiga kilogram.",
            "Dunia penuh dengan hal-hal baru.",
            "Anak-anak suka bermain balon warna-warni.",
            "Kita membutuhkan materi dan juga kebahagiaan."
        )
    ),

    Exercise(
        id = "u144_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam bertindak harus bisa membedakan mana yang penting.",
        targetHanzi = "做 事情 要 分 清 轻重。",
        targetPinyin = "Zuò shìqing yào fēn qīng qīngzhòng.",
        wordChips = listOf("事情:shìqing", "要:yào", "做:Zuò", "清:qīng", "轻重。:qīngzhòng.", "分:fēn"),
        correctAnswer = "做,事情,要,分,清,轻重。",
        illustrationRes = 0,
        audioToSpeak = "做事情要分清轻重。"
    ),

    Exercise(
        id = "u144_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berat sekantong buah ini adalah tiga kilogram.",
        targetHanzi = "这袋 水果 重量 是 三 公斤。",
        targetPinyin = "Zhèdài shuǐguǒ zhòngliàng shì sān gōngjīn.",
        wordChips = listOf("这袋:Zhèdài", "是:shì", "重量:zhòngliàng", "公斤。:gōngjīn.", "水果:shuǐguǒ", "三:sān"),
        correctAnswer = "这袋,水果,重量,是,三,公斤。",
        audioToSpeak = "这袋水果重量是三公斤。"
    )
)
