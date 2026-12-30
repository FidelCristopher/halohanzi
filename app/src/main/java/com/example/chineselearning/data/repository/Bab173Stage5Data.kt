package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage5Part1Exercises = listOf(
    Exercise(
        id = "u173_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部影片很感人。",
        targetPinyin = "Zhèbù yǐngpiàn hěn gǎnrén.",
        targetTranslation = "Film ini sangat menyentuh.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("影片:yǐngpiàn", "很:hěn", "感人。:gǎnrén.", "这部:Zhèbù"),
        correctAnswer = "这部,影片,很,感人。",
        audioToSpeak = "这部影片很感人。"
    ),
    Exercise(
        id = "u173_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他在电视台工作。",
        targetPinyin = "Tā zài diànshìtái gōngzuò.",
        targetTranslation = "Dia bekerja di stasiun televisi.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "他:Tā", "工作。:gōngzuò.", "电视台:diànshìtái"),
        correctAnswer = "他,在,电视台,工作。",
        audioToSpeak = "他在电视台工作。"
    ),
    Exercise(
        id = "u173_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部影片很感人。",
        targetPinyin = "Zhèbù yǐngpiàn hěn gǎnrén.",
        targetTranslation = "Film ini sangat menyentuh.",
        sentenceWithBlank = "____ 影片 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "感人。:gǎnrén.", "影片:yǐngpiàn", "很:hěn"),
        correctAnswer = "这部,感人。",
        audioToSpeak = "这部影片很感人。"
    ),
    Exercise(
        id = "u173_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他在电视台工作。",
        targetPinyin = "Tā zài diànshìtái gōngzuò.",
        targetTranslation = "Dia bekerja di stasiun televisi.",
        sentenceWithBlank = "____ 在 电视台 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "工作。:gōngzuò.", "在:zài", "电视台:diànshìtái"),
        correctAnswer = "他,工作。",
        audioToSpeak = "他在电视台工作。"
    ),
    Exercise(
        id = "u173_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影片",
        targetPinyin = "yǐngpiàn",
        targetTranslation = "Film",
        correctAnswer = "Film",
        audioToSpeak = "影片",
        pictureOptions = listOf(
            PictureOption("u173_s5_p1_opt1_1", "Film", "", R.drawable.art_digi_camera, true),
            PictureOption("u173_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u173_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u173_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影视",
        targetPinyin = "yǐngshì",
        targetTranslation = "Film dan televisi",
        correctAnswer = "Film dan televisi",
        audioToSpeak = "影视",
        pictureOptions = listOf(
            PictureOption("u173_s5_p1_opt2_1", "Film dan televisi", "", R.drawable.art_digi_camera, true),
            PictureOption("u173_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u173_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u173_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u173_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电视台",
        targetPinyin = "diànshìtái",
        targetTranslation = "Stasiun televisi",
        correctAnswer = "Stasiun televisi",
        audioToSpeak = "电视台",
        pictureOptions = listOf(
            PictureOption("u173_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u173_s5_p1_q3_pc1_opt2", "Stasiun televisi", "", R.drawable.art_weather_sunny, true),
            PictureOption("u173_s5_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u173_s5_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u173_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s5_p1_m3_1", "影片", "yǐngpiàn", "Film"),
            MatchPairItem("u173_s5_p1_m3_2", "影视", "yǐngshì", "Film dan televisi"),
            MatchPairItem("u173_s5_p1_m3_3", "电视台", "diànshìtái", "Stasiun televisi")
        )
    ),

    Exercise(
        id = "u173_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Film",
        sentenceWithBlank = "影片 (________)",
        targetHanzi = "影片",
        targetPinyin = "yǐngpiàn",
        correctAnswer = "yingpian",
        keyboardKeys = listOf("y", "i", "n", "g", "p", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "影片"
    ),

    Exercise(
        id = "u173_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Film dan televisi",
        sentenceWithBlank = "影视 (________)",
        targetHanzi = "影视",
        targetPinyin = "yǐngshì",
        correctAnswer = "yingshi",
        keyboardKeys = listOf("y", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "影视"
    ),

    Exercise(
        id = "u173_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 影片 很 感人。",
        targetPinyin = "Zhèbù yǐngpiàn hěn gǎnrén.",
        targetTranslation = "Film ini sangat menyentuh.",
        correctAnswer = "Film ini sangat menyentuh.",
        audioToSpeak = "这部影片很感人。",
        options = listOf(
            "Film ini sangat menyentuh.",
            "Malam ini gedung teater penuh terisi penonton.",
            "Kakak perempuan sedang belajar tarian.",
            "Kakak laki-laki suka berlatih bela diri."
        )
    ),

    Exercise(
        id = "u173_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 在 电视台 工作。",
        targetPinyin = "Tā zài diànshìtái gōngzuò.",
        targetTranslation = "Dia bekerja di stasiun televisi.",
        correctAnswer = "Dia bekerja di stasiun televisi.",
        illustrationRes = 0,
        audioToSpeak = "他在电视台工作。",
        options = listOf(
            "Dia bekerja di stasiun televisi.",
            "Saya sangat suka menonton karya film dan televisi sejarah.",
            "Akhir pekan nanti kita menonton film baru bersama.",
            "Dia sangat memiliki pesona."
        )
    ),

    Exercise(
        id = "u173_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini sangat menyentuh.",
        targetHanzi = "这部 影片 很 感人。",
        targetPinyin = "Zhèbù yǐngpiàn hěn gǎnrén.",
        wordChips = listOf("影片:yǐngpiàn", "很:hěn", "感人。:gǎnrén.", "这部:Zhèbù"),
        correctAnswer = "这部,影片,很,感人。",
        illustrationRes = 0,
        audioToSpeak = "这部影片很感人。"
    ),

    Exercise(
        id = "u173_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bekerja di stasiun televisi.",
        targetHanzi = "他 在 电视台 工作。",
        targetPinyin = "Tā zài diànshìtái gōngzuò.",
        wordChips = listOf("在:zài", "他:Tā", "工作。:gōngzuò.", "电视台:diànshìtái"),
        correctAnswer = "他,在,电视台,工作。",
        audioToSpeak = "他在电视台工作。"
    )
)

val bab173Stage5Part2Exercises = listOf(
    Exercise(
        id = "u173_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影视",
        targetPinyin = "yǐngshì",
        targetTranslation = "Film dan televisi",
        correctAnswer = "Film dan televisi",
        audioToSpeak = "影视",
        pictureOptions = listOf(
            PictureOption("u173_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u173_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u173_s5_p2_opt1_1", "Film dan televisi", "", R.drawable.art_digi_camera, true),
            PictureOption("u173_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u173_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电视台",
        targetPinyin = "diànshìtái",
        targetTranslation = "Stasiun televisi",
        correctAnswer = "Stasiun televisi",
        audioToSpeak = "电视台",
        pictureOptions = listOf(
            PictureOption("u173_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u173_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u173_s5_p2_opt2_1", "Stasiun televisi", "", R.drawable.art_weather_sunny, true),
            PictureOption("u173_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u173_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影片",
        targetPinyin = "yǐngpiàn",
        targetTranslation = "Film",
        correctAnswer = "Film",
        audioToSpeak = "影片",
        pictureOptions = listOf(
            PictureOption("u173_s5_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s5_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u173_s5_p2_q3_pc1_opt3", "Film", "", R.drawable.art_digi_camera, true),
            PictureOption("u173_s5_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u173_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s5_p2_m3_1", "影片", "yǐngpiàn", "Film"),
            MatchPairItem("u173_s5_p2_m3_2", "影视", "yǐngshì", "Film dan televisi"),
            MatchPairItem("u173_s5_p2_m3_3", "电视台", "diànshìtái", "Stasiun televisi")
        )
    ),

    Exercise(
        id = "u173_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Film dan televisi",
        sentenceWithBlank = "影视 (________)",
        targetHanzi = "影视",
        targetPinyin = "yǐngshì",
        correctAnswer = "yingshi",
        keyboardKeys = listOf("y", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "影视"
    ),

    Exercise(
        id = "u173_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Stasiun televisi",
        sentenceWithBlank = "电视台 (________)",
        targetHanzi = "电视台",
        targetPinyin = "diànshìtái",
        correctAnswer = "dianshitai",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "t", "e", "o", "u", "g", "l"),
        audioToSpeak = "电视台"
    ),

    Exercise(
        id = "u173_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很喜欢 看 历史 影视 作品。",
        targetPinyin = "Wǒ hěnxǐhuan kàn lìshǐ yǐngshì zuòpǐn.",
        targetTranslation = "Saya sangat suka menonton karya film dan televisi sejarah.",
        correctAnswer = "Saya sangat suka menonton karya film dan televisi sejarah.",
        audioToSpeak = "我很喜欢看历史影视作品。",
        options = listOf(
            "Saya sangat suka menonton karya film dan televisi sejarah.",
            "Kakak perempuan sedang belajar tarian.",
            "Kakak laki-laki suka berlatih bela diri.",
            "Dia menari dengan sangat bagus di atas panggung."
        )
    ),

    Exercise(
        id = "u173_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我们 一起 看 新 影片。",
        targetPinyin = "Zhōumò wǒmen yìqǐ kàn xīn yǐngpiàn.",
        targetTranslation = "Akhir pekan nanti kita menonton film baru bersama.",
        correctAnswer = "Akhir pekan nanti kita menonton film baru bersama.",
        illustrationRes = 0,
        audioToSpeak = "周末我们一起看新影片。",
        options = listOf(
            "Akhir pekan nanti kita menonton film baru bersama.",
            "Saya sangat suka menonton karya film dan televisi sejarah.",
            "Dia sangat memiliki pesona.",
            "Halo Nona Wang!"
        )
    ),

    Exercise(
        id = "u173_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat suka menonton karya film dan televisi sejarah.",
        targetHanzi = "我 很喜欢 看 历史 影视 作品。",
        targetPinyin = "Wǒ hěnxǐhuan kàn lìshǐ yǐngshì zuòpǐn.",
        wordChips = listOf("历史:lìshǐ", "很喜欢:hěnxǐhuan", "影视:yǐngshì", "作品。:zuòpǐn.", "看:kàn", "我:Wǒ"),
        correctAnswer = "我,很喜欢,看,历史,影视,作品。",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢看历史影视作品。"
    ),

    Exercise(
        id = "u173_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan nanti kita menonton film baru bersama.",
        targetHanzi = "周末 我们 一起 看 新 影片。",
        targetPinyin = "Zhōumò wǒmen yìqǐ kàn xīn yǐngpiàn.",
        wordChips = listOf("我们:wǒmen", "新:xīn", "周末:Zhōumò", "看:kàn", "影片。:yǐngpiàn.", "一起:yìqǐ"),
        correctAnswer = "周末,我们,一起,看,新,影片。",
        audioToSpeak = "周末我们一起看新影片。"
    )
)
