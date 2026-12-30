package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage3Part1Exercises = listOf(
    Exercise(
        id = "u168_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这非常公平。",
        targetPinyin = "Zhè fēicháng gōngpíng.",
        targetTranslation = "Ini sangat adil.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公平。:gōngpíng.", "非常:fēicháng", "这:Zhè"),
        correctAnswer = "这,非常,公平。",
        audioToSpeak = "这非常公平。"
    ),
    Exercise(
        id = "u168_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个人都有权利。",
        targetPinyin = "Měigèrén dōu yǒu quánlì.",
        targetTranslation = "Setiap orang memiliki hak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("每个人:Měigèrén", "都:dōu", "权利。:quánlì.", "有:yǒu"),
        correctAnswer = "每个人,都,有,权利。",
        audioToSpeak = "每个人都有权利。"
    ),
    Exercise(
        id = "u168_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这非常公平。",
        targetPinyin = "Zhè fēicháng gōngpíng.",
        targetTranslation = "Ini sangat adil.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "公平。:gōngpíng.", "非常:fēicháng", "每个人:Měigèrén"),
        correctAnswer = "这,公平。",
        audioToSpeak = "这非常公平。"
    ),
    Exercise(
        id = "u168_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个人都有权利。",
        targetPinyin = "Měigèrén dōu yǒu quánlì.",
        targetTranslation = "Setiap orang memiliki hak.",
        sentenceWithBlank = "____ 都 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每个人:Měigèrén", "权利。:quánlì.", "都:dōu", "有:yǒu"),
        correctAnswer = "每个人,权利。",
        audioToSpeak = "每个人都有权利。"
    ),
    Exercise(
        id = "u168_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "权利",
        targetPinyin = "quánlì",
        targetTranslation = "Hak",
        correctAnswer = "Hak",
        audioToSpeak = "权利",
        pictureOptions = listOf(
            PictureOption("u168_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u168_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u168_s3_p1_opt1_1", "Hak", "", R.drawable.art_yuan_currency, true),
            PictureOption("u168_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u168_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "权",
        targetPinyin = "quán",
        targetTranslation = "Wewenang / hak",
        correctAnswer = "Wewenang / hak",
        audioToSpeak = "权",
        pictureOptions = listOf(
            PictureOption("u168_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u168_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u168_s3_p1_opt2_1", "Wewenang / hak", "", R.drawable.art_digi_internet, true),
            PictureOption("u168_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u168_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公平",
        targetPinyin = "gōngpíng",
        targetTranslation = "Adil",
        correctAnswer = "Adil",
        audioToSpeak = "公平",
        pictureOptions = listOf(
            PictureOption("u168_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u168_s3_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u168_s3_p1_q3_pc1_opt4", "Adil", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u168_s3_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u168_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s3_p1_m3_1", "权利", "quánlì", "Hak"),
            MatchPairItem("u168_s3_p1_m3_2", "权", "quán", "Wewenang / hak"),
            MatchPairItem("u168_s3_p1_m3_3", "公平", "gōngpíng", "Adil")
        )
    ),

    Exercise(
        id = "u168_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hak",
        sentenceWithBlank = "权利 (________)",
        targetHanzi = "权利",
        targetPinyin = "quánlì",
        correctAnswer = "quanli",
        keyboardKeys = listOf("q", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "权利"
    ),

    Exercise(
        id = "u168_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wewenang / hak",
        sentenceWithBlank = "权 (________)",
        targetHanzi = "权",
        targetPinyin = "quán",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "权"
    ),

    Exercise(
        id = "u168_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 非常 公平。",
        targetPinyin = "Zhè fēicháng gōngpíng.",
        targetTranslation = "Ini sangat adil.",
        correctAnswer = "Ini sangat adil.",
        audioToSpeak = "这非常公平。",
        options = listOf(
            "Ini sangat adil.",
            "Jika ponsel hilang bisa melapor ke polisi.",
            "Setiap orang memiliki hak.",
            "Saya tidak memiliki wewenang memutuskan hal ini."
        )
    ),

    Exercise(
        id = "u168_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个人 都 有 权利。",
        targetPinyin = "Měigèrén dōu yǒu quánlì.",
        targetTranslation = "Setiap orang memiliki hak.",
        correctAnswer = "Setiap orang memiliki hak.",
        illustrationRes = 0,
        audioToSpeak = "每个人都有权利。",
        options = listOf(
            "Setiap orang memiliki hak.",
            "Hidupnya sangat teratur.",
            "Skala perusahaan ini sangat besar.",
            "Bermain gim harus mengikuti aturan permainan."
        )
    ),

    Exercise(
        id = "u168_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini sangat adil.",
        targetHanzi = "这 非常 公平。",
        targetPinyin = "Zhè fēicháng gōngpíng.",
        wordChips = listOf("公平。:gōngpíng.", "非常:fēicháng", "这:Zhè"),
        correctAnswer = "这,非常,公平。",
        illustrationRes = 0,
        audioToSpeak = "这非常公平。"
    ),

    Exercise(
        id = "u168_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang memiliki hak.",
        targetHanzi = "每个人 都 有 权利。",
        targetPinyin = "Měigèrén dōu yǒu quánlì.",
        wordChips = listOf("每个人:Měigèrén", "都:dōu", "权利。:quánlì.", "有:yǒu"),
        correctAnswer = "每个人,都,有,权利。",
        audioToSpeak = "每个人都有权利。"
    )
)

val bab168Stage3Part2Exercises = listOf(
    Exercise(
        id = "u168_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "权",
        targetPinyin = "quán",
        targetTranslation = "Wewenang / hak",
        correctAnswer = "Wewenang / hak",
        audioToSpeak = "权",
        pictureOptions = listOf(
            PictureOption("u168_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u168_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u168_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u168_s3_p2_opt1_1", "Wewenang / hak", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u168_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公平",
        targetPinyin = "gōngpíng",
        targetTranslation = "Adil",
        correctAnswer = "Adil",
        audioToSpeak = "公平",
        pictureOptions = listOf(
            PictureOption("u168_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u168_s3_p2_opt2_1", "Adil", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u168_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u168_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u168_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "权利",
        targetPinyin = "quánlì",
        targetTranslation = "Hak",
        correctAnswer = "Hak",
        audioToSpeak = "权利",
        pictureOptions = listOf(
            PictureOption("u168_s3_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u168_s3_p2_q3_pc1_opt4", "Hak", "", R.drawable.art_yuan_currency, true),
            PictureOption("u168_s3_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u168_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u168_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s3_p2_m3_1", "权利", "quánlì", "Hak"),
            MatchPairItem("u168_s3_p2_m3_2", "权", "quán", "Wewenang / hak"),
            MatchPairItem("u168_s3_p2_m3_3", "公平", "gōngpíng", "Adil")
        )
    ),

    Exercise(
        id = "u168_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wewenang / hak",
        sentenceWithBlank = "权 (________)",
        targetHanzi = "权",
        targetPinyin = "quán",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "权"
    ),

    Exercise(
        id = "u168_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Adil",
        sentenceWithBlank = "公平 (________)",
        targetHanzi = "公平",
        targetPinyin = "gōngpíng",
        correctAnswer = "gongping",
        keyboardKeys = listOf("g", "o", "n", "p", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "公平"
    ),

    Exercise(
        id = "u168_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 没有 权 决定 这件 事。",
        targetPinyin = "Wǒ méiyǒu quán juédìng zhèjiàn shì.",
        targetTranslation = "Saya tidak memiliki wewenang memutuskan hal ini.",
        correctAnswer = "Saya tidak memiliki wewenang memutuskan hal ini.",
        audioToSpeak = "我没有权决定这件事。",
        options = listOf(
            "Saya tidak memiliki wewenang memutuskan hal ini.",
            "Ini sangat adil.",
            "Setiap orang memiliki hak.",
            "Guru sangat adil terhadap setiap siswa."
        )
    ),

    Exercise(
        id = "u168_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 对 每个 学生 都 很公平。",
        targetPinyin = "Lǎoshī duì měigè xuésheng dōu hěngōngpíng.",
        targetTranslation = "Guru sangat adil terhadap setiap siswa.",
        correctAnswer = "Guru sangat adil terhadap setiap siswa.",
        illustrationRes = 0,
        audioToSpeak = "老师对每个学生都很公平。",
        options = listOf(
            "Guru sangat adil terhadap setiap siswa.",
            "Skala perusahaan ini sangat besar.",
            "Bermain gim harus mengikuti aturan permainan.",
            "Skala kegiatan ini sungguh tidak kecil."
        )
    ),

    Exercise(
        id = "u168_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tidak memiliki wewenang memutuskan hal ini.",
        targetHanzi = "我 没有 权 决定 这件 事。",
        targetPinyin = "Wǒ méiyǒu quán juédìng zhèjiàn shì.",
        wordChips = listOf("决定:juédìng", "没有:méiyǒu", "权:quán", "事。:shì.", "这件:zhèjiàn", "我:Wǒ"),
        correctAnswer = "我,没有,权,决定,这件,事。",
        illustrationRes = 0,
        audioToSpeak = "我没有权决定这件事。"
    ),

    Exercise(
        id = "u168_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru sangat adil terhadap setiap siswa.",
        targetHanzi = "老师 对 每个 学生 都 很公平。",
        targetPinyin = "Lǎoshī duì měigè xuésheng dōu hěngōngpíng.",
        wordChips = listOf("对:duì", "很公平。:hěngōngpíng.", "学生:xuésheng", "老师:Lǎoshī", "每个:měigè", "都:dōu"),
        correctAnswer = "老师,对,每个,学生,都,很公平。",
        audioToSpeak = "老师对每个学生都很公平。"
    )
)
