package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage5Part1Exercises = listOf(
    Exercise(
        id = "u170_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是一名志愿者。",
        targetPinyin = "Tā shì yìmíng zhìyuànzhě.",
        targetTranslation = "Dia adalah seorang sukarelawan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "志愿者。:zhìyuànzhě.", "一名:yìmíng", "他:Tā"),
        correctAnswer = "他,是,一名,志愿者。",
        audioToSpeak = "他是一名志愿者。"
    ),
    Exercise(
        id = "u170_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天他出席会议。",
        targetPinyin = "Jīntiān tā chūxí huìyì.",
        targetTranslation = "Hari ini dia menghadiri rapat.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:tā", "会议。:huìyì.", "今天:Jīntiān", "出席:chūxí"),
        correctAnswer = "今天,他,出席,会议。",
        audioToSpeak = "今天他出席会议。"
    ),
    Exercise(
        id = "u170_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是一名志愿者。",
        targetPinyin = "Tā shì yìmíng zhìyuànzhě.",
        targetTranslation = "Dia adalah seorang sukarelawan.",
        sentenceWithBlank = "____ 是 一名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "志愿者。:zhìyuànzhě.", "是:shì", "一名:yìmíng"),
        correctAnswer = "他,志愿者。",
        audioToSpeak = "他是一名志愿者。"
    ),
    Exercise(
        id = "u170_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天他出席会议。",
        targetPinyin = "Jīntiān tā chūxí huìyì.",
        targetTranslation = "Hari ini dia menghadiri rapat.",
        sentenceWithBlank = "____ 他 出席 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "会议。:huìyì.", "他:tā", "出席:chūxí"),
        correctAnswer = "今天,会议。",
        audioToSpeak = "今天他出席会议。"
    ),
    Exercise(
        id = "u170_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出席",
        targetPinyin = "chūxí",
        targetTranslation = "Menghadiri",
        correctAnswer = "Menghadiri",
        audioToSpeak = "出席",
        pictureOptions = listOf(
            PictureOption("u170_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u170_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u170_s5_p1_opt1_1", "Menghadiri", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u170_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展出",
        targetPinyin = "zhǎnchū",
        targetTranslation = "Memamerkan",
        correctAnswer = "Memamerkan",
        audioToSpeak = "展出",
        pictureOptions = listOf(
            PictureOption("u170_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u170_s5_p1_opt2_1", "Memamerkan", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u170_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u170_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "志愿者",
        targetPinyin = "zhìyuànzhě",
        targetTranslation = "Sukarelawan",
        correctAnswer = "Sukarelawan",
        audioToSpeak = "志愿者",
        pictureOptions = listOf(
            PictureOption("u170_s5_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u170_s5_p1_q3_pc1_opt1", "Sukarelawan", "", R.drawable.art_gram_future, true),
            PictureOption("u170_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u170_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s5_p1_m3_1", "出席", "chūxí", "Menghadiri"),
            MatchPairItem("u170_s5_p1_m3_2", "展出", "zhǎnchū", "Memamerkan"),
            MatchPairItem("u170_s5_p1_m3_3", "志愿者", "zhìyuànzhě", "Sukarelawan")
        )
    ),

    Exercise(
        id = "u170_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghadiri",
        sentenceWithBlank = "出席 (________)",
        targetHanzi = "出席",
        targetPinyin = "chūxí",
        correctAnswer = "chuxi",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "出席"
    ),

    Exercise(
        id = "u170_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memamerkan",
        sentenceWithBlank = "展出 (________)",
        targetHanzi = "展出",
        targetPinyin = "zhǎnchū",
        correctAnswer = "zhanchu",
        keyboardKeys = listOf("z", "h", "a", "n", "c", "u", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "展出"
    ),

    Exercise(
        id = "u170_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 一名 志愿者。",
        targetPinyin = "Tā shì yìmíng zhìyuànzhě.",
        targetTranslation = "Dia adalah seorang sukarelawan.",
        correctAnswer = "Dia adalah seorang sukarelawan.",
        audioToSpeak = "他是一名志愿者。",
        options = listOf(
            "Dia adalah seorang sukarelawan.",
            "Silakan unggah pekerjaan rumah ke internet.",
            "Prestasinya sangat menonjol.",
            "Orang yang dia kenal sangat luas."
        )
    ),

    Exercise(
        id = "u170_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 他 出席 会议。",
        targetPinyin = "Jīntiān tā chūxí huìyì.",
        targetTranslation = "Hari ini dia menghadiri rapat.",
        correctAnswer = "Hari ini dia menghadiri rapat.",
        illustrationRes = 0,
        audioToSpeak = "今天他出席会议。",
        options = listOf(
            "Hari ini dia menghadiri rapat.",
            "Di sini dipamerkan banyak lukisan yang indah.",
            "Banyak mahasiswa ingin menjadi sukarelawan.",
            "Dia memutuskan mundur dari lomba."
        )
    ),

    Exercise(
        id = "u170_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah seorang sukarelawan.",
        targetHanzi = "他 是 一名 志愿者。",
        targetPinyin = "Tā shì yìmíng zhìyuànzhě.",
        wordChips = listOf("是:shì", "志愿者。:zhìyuànzhě.", "一名:yìmíng", "他:Tā"),
        correctAnswer = "他,是,一名,志愿者。",
        illustrationRes = 0,
        audioToSpeak = "他是一名志愿者。"
    ),

    Exercise(
        id = "u170_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini dia menghadiri rapat.",
        targetHanzi = "今天 他 出席 会议。",
        targetPinyin = "Jīntiān tā chūxí huìyì.",
        wordChips = listOf("他:tā", "会议。:huìyì.", "今天:Jīntiān", "出席:chūxí"),
        correctAnswer = "今天,他,出席,会议。",
        audioToSpeak = "今天他出席会议。"
    )
)

val bab170Stage5Part2Exercises = listOf(
    Exercise(
        id = "u170_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展出",
        targetPinyin = "zhǎnchū",
        targetTranslation = "Memamerkan",
        correctAnswer = "Memamerkan",
        audioToSpeak = "展出",
        pictureOptions = listOf(
            PictureOption("u170_s5_p2_opt1_1", "Memamerkan", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u170_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u170_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u170_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "志愿者",
        targetPinyin = "zhìyuànzhě",
        targetTranslation = "Sukarelawan",
        correctAnswer = "Sukarelawan",
        audioToSpeak = "志愿者",
        pictureOptions = listOf(
            PictureOption("u170_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u170_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u170_s5_p2_opt2_1", "Sukarelawan", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u170_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出席",
        targetPinyin = "chūxí",
        targetTranslation = "Menghadiri",
        correctAnswer = "Menghadiri",
        audioToSpeak = "出席",
        pictureOptions = listOf(
            PictureOption("u170_s5_p2_q3_pc1_opt1", "Menghadiri", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s5_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u170_s5_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u170_s5_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u170_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s5_p2_m3_1", "出席", "chūxí", "Menghadiri"),
            MatchPairItem("u170_s5_p2_m3_2", "展出", "zhǎnchū", "Memamerkan"),
            MatchPairItem("u170_s5_p2_m3_3", "志愿者", "zhìyuànzhě", "Sukarelawan")
        )
    ),

    Exercise(
        id = "u170_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memamerkan",
        sentenceWithBlank = "展出 (________)",
        targetHanzi = "展出",
        targetPinyin = "zhǎnchū",
        correctAnswer = "zhanchu",
        keyboardKeys = listOf("z", "h", "a", "n", "c", "u", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "展出"
    ),

    Exercise(
        id = "u170_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sukarelawan",
        sentenceWithBlank = "志愿者 (________)",
        targetHanzi = "志愿者",
        targetPinyin = "zhìyuànzhě",
        correctAnswer = "zhiyuanzhe",
        keyboardKeys = listOf("z", "h", "i", "y", "u", "a", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "志愿者"
    ),

    Exercise(
        id = "u170_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 展出 了 很多 漂亮 的画。",
        targetPinyin = "Zhèlǐ zhǎnchū le hěnduō piàoliang dehuà.",
        targetTranslation = "Di sini dipamerkan banyak lukisan yang indah.",
        correctAnswer = "Di sini dipamerkan banyak lukisan yang indah.",
        audioToSpeak = "这里展出了很多漂亮的画。",
        options = listOf(
            "Di sini dipamerkan banyak lukisan yang indah.",
            "Prestasinya sangat menonjol.",
            "Orang yang dia kenal sangat luas.",
            "Acara ini disukai oleh penonton yang luas."
        )
    ),

    Exercise(
        id = "u170_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 大学生 想 当 志愿者。",
        targetPinyin = "Hěnduō dàxuéshēng xiǎng dāng zhìyuànzhě.",
        targetTranslation = "Banyak mahasiswa ingin menjadi sukarelawan.",
        correctAnswer = "Banyak mahasiswa ingin menjadi sukarelawan.",
        illustrationRes = 0,
        audioToSpeak = "很多大学生想当志愿者。",
        options = listOf(
            "Banyak mahasiswa ingin menjadi sukarelawan.",
            "Di sini dipamerkan banyak lukisan yang indah.",
            "Dia memutuskan mundur dari lomba.",
            "Ibu telah mencurahkan banyak hal."
        )
    ),

    Exercise(
        id = "u170_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini dipamerkan banyak lukisan yang indah.",
        targetHanzi = "这里 展出 了 很多 漂亮 的画。",
        targetPinyin = "Zhèlǐ zhǎnchū le hěnduō piàoliang dehuà.",
        wordChips = listOf("展出:zhǎnchū", "很多:hěnduō", "的画。:dehuà.", "这里:Zhèlǐ", "漂亮:piàoliang", "了:le"),
        correctAnswer = "这里,展出,了,很多,漂亮,的画。",
        illustrationRes = 0,
        audioToSpeak = "这里展出了很多漂亮的画。"
    ),

    Exercise(
        id = "u170_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak mahasiswa ingin menjadi sukarelawan.",
        targetHanzi = "很多 大学生 想 当 志愿者。",
        targetPinyin = "Hěnduō dàxuéshēng xiǎng dāng zhìyuànzhě.",
        wordChips = listOf("当:dāng", "大学生:dàxuéshēng", "很多:Hěnduō", "志愿者。:zhìyuànzhě.", "想:xiǎng"),
        correctAnswer = "很多,大学生,想,当,志愿者。",
        audioToSpeak = "很多大学生想当志愿者。"
    )
)
