package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage3Part1Exercises = listOf(
    Exercise(
        id = "u185_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是全新的开始。",
        targetPinyin = "Zhè shì quánxīn de kāishǐ.",
        targetTranslation = "Ini adalah permulaan yang benar-benar baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("全新:quánxīn", "是:shì", "开始。:kāishǐ.", "的:de", "这:Zhè"),
        correctAnswer = "这,是,全新,的,开始。",
        audioToSpeak = "这是全新的开始。"
    ),
    Exercise(
        id = "u185_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是公司新人。",
        targetPinyin = "Tā shì gōngsī xīnrén.",
        targetTranslation = "Ia adalah karyawan baru di perusahaan.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "公司:gōngsī", "新人。:xīnrén.", "是:shì"),
        correctAnswer = "他,是,公司,新人。",
        audioToSpeak = "他是公司新人。"
    ),
    Exercise(
        id = "u185_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是全新的开始。",
        targetPinyin = "Zhè shì quánxīn de kāishǐ.",
        targetTranslation = "Ini adalah permulaan yang benar-benar baru.",
        sentenceWithBlank = "____ 是 全新 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "开始。:kāishǐ.", "全新:quánxīn", "是:shì"),
        correctAnswer = "这,开始。",
        audioToSpeak = "这是全新的开始。"
    ),
    Exercise(
        id = "u185_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是公司新人。",
        targetPinyin = "Tā shì gōngsī xīnrén.",
        targetTranslation = "Ia adalah karyawan baru di perusahaan.",
        sentenceWithBlank = "____ 是 公司 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "新人。:xīnrén.", "公司:gōngsī", "是:shì"),
        correctAnswer = "他,新人。",
        audioToSpeak = "他是公司新人。"
    ),
    Exercise(
        id = "u185_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全新",
        targetPinyin = "quánxīn",
        targetTranslation = "serba baru, benar-benar baru",
        correctAnswer = "serba baru, benar-benar baru",
        audioToSpeak = "全新",
        pictureOptions = listOf(
            PictureOption("u185_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u185_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u185_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u185_s3_p1_opt1_1", "serba baru, benar-benar baru", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u185_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新型",
        targetPinyin = "xīnxíng",
        targetTranslation = "tipe baru, model baru",
        correctAnswer = "tipe baru, model baru",
        audioToSpeak = "新型",
        pictureOptions = listOf(
            PictureOption("u185_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u185_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u185_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s3_p1_opt2_1", "tipe baru, model baru", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u185_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新人",
        targetPinyin = "xīnrén",
        targetTranslation = "pendatang baru, orang baru",
        correctAnswer = "pendatang baru, orang baru",
        audioToSpeak = "新人",
        pictureOptions = listOf(
            PictureOption("u185_s3_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u185_s3_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u185_s3_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s3_p1_q3_pc1_opt4", "pendatang baru, orang baru", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u185_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s3_p1_m3_1", "全新", "quánxīn", "serba baru, benar-benar baru"),
            MatchPairItem("u185_s3_p1_m3_2", "新型", "xīnxíng", "tipe baru, model baru"),
            MatchPairItem("u185_s3_p1_m3_3", "新人", "xīnrén", "pendatang baru, orang baru")
        )
    ),

    Exercise(
        id = "u185_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serba baru, benar-benar baru",
        sentenceWithBlank = "全新 (________)",
        targetHanzi = "全新",
        targetPinyin = "quánxīn",
        correctAnswer = "quanxin",
        keyboardKeys = listOf("q", "u", "a", "n", "x", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "全新"
    ),

    Exercise(
        id = "u185_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tipe baru, model baru",
        sentenceWithBlank = "新型 (________)",
        targetHanzi = "新型",
        targetPinyin = "xīnxíng",
        correctAnswer = "xinxing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "新型"
    ),

    Exercise(
        id = "u185_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 全新 的 开始。",
        targetPinyin = "Zhè shì quánxīn de kāishǐ.",
        targetTranslation = "Ini adalah permulaan yang benar-benar baru.",
        correctAnswer = "Ini adalah permulaan yang benar-benar baru.",
        audioToSpeak = "这是全新的开始。",
        options = listOf(
            "Ini adalah permulaan yang benar-benar baru.",
            "Jalan ini sekarang boleh dilalui.",
            "Ia adalah karyawan baru di perusahaan.",
            "Ini adalah ponsel tipe baru."
        )
    ),

    Exercise(
        id = "u185_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 公司 新人。",
        targetPinyin = "Tā shì gōngsī xīnrén.",
        targetTranslation = "Ia adalah karyawan baru di perusahaan.",
        correctAnswer = "Ia adalah karyawan baru di perusahaan.",
        illustrationRes = 0,
        audioToSpeak = "他是公司新人。",
        options = listOf(
            "Ia adalah karyawan baru di perusahaan.",
            "Masakan ini sangat berciri khas.",
            "Keluarganya sangat kaya.",
            "Ia adalah guru yang kaya pengalaman."
        )
    ),

    Exercise(
        id = "u185_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah permulaan yang benar-benar baru.",
        targetHanzi = "这 是 全新 的 开始。",
        targetPinyin = "Zhè shì quánxīn de kāishǐ.",
        wordChips = listOf("全新:quánxīn", "是:shì", "开始。:kāishǐ.", "的:de", "这:Zhè"),
        correctAnswer = "这,是,全新,的,开始。",
        illustrationRes = 0,
        audioToSpeak = "这是全新的开始。"
    ),

    Exercise(
        id = "u185_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia adalah karyawan baru di perusahaan.",
        targetHanzi = "他 是 公司 新人。",
        targetPinyin = "Tā shì gōngsī xīnrén.",
        wordChips = listOf("他:Tā", "公司:gōngsī", "新人。:xīnrén.", "是:shì"),
        correctAnswer = "他,是,公司,新人。",
        audioToSpeak = "他是公司新人。"
    )
)

val bab185Stage3Part2Exercises = listOf(
    Exercise(
        id = "u185_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新型",
        targetPinyin = "xīnxíng",
        targetTranslation = "tipe baru, model baru",
        correctAnswer = "tipe baru, model baru",
        audioToSpeak = "新型",
        pictureOptions = listOf(
            PictureOption("u185_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u185_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u185_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u185_s3_p2_opt1_1", "tipe baru, model baru", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u185_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新人",
        targetPinyin = "xīnrén",
        targetTranslation = "pendatang baru, orang baru",
        correctAnswer = "pendatang baru, orang baru",
        audioToSpeak = "新人",
        pictureOptions = listOf(
            PictureOption("u185_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s3_p2_opt2_1", "pendatang baru, orang baru", "", R.drawable.art_digi_internet, true),
            PictureOption("u185_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u185_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u185_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全新",
        targetPinyin = "quánxīn",
        targetTranslation = "serba baru, benar-benar baru",
        correctAnswer = "serba baru, benar-benar baru",
        audioToSpeak = "全新",
        pictureOptions = listOf(
            PictureOption("u185_s3_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u185_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u185_s3_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u185_s3_p2_q3_pc1_opt3", "serba baru, benar-benar baru", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u185_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s3_p2_m3_1", "全新", "quánxīn", "serba baru, benar-benar baru"),
            MatchPairItem("u185_s3_p2_m3_2", "新型", "xīnxíng", "tipe baru, model baru"),
            MatchPairItem("u185_s3_p2_m3_3", "新人", "xīnrén", "pendatang baru, orang baru")
        )
    ),

    Exercise(
        id = "u185_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tipe baru, model baru",
        sentenceWithBlank = "新型 (________)",
        targetHanzi = "新型",
        targetPinyin = "xīnxíng",
        correctAnswer = "xinxing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "新型"
    ),

    Exercise(
        id = "u185_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendatang baru, orang baru",
        sentenceWithBlank = "新人 (________)",
        targetHanzi = "新人",
        targetPinyin = "xīnrén",
        correctAnswer = "xinren",
        keyboardKeys = listOf("x", "i", "n", "r", "e", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "新人"
    ),

    Exercise(
        id = "u185_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 一 种 新型 手机。",
        targetPinyin = "Zhè shì yī zhǒng xīnxíng shǒujī.",
        targetTranslation = "Ini adalah ponsel tipe baru.",
        correctAnswer = "Ini adalah ponsel tipe baru.",
        audioToSpeak = "这是一种新型手机。",
        options = listOf(
            "Ini adalah ponsel tipe baru.",
            "Ini adalah permulaan yang benar-benar baru.",
            "Ia adalah karyawan baru di perusahaan.",
            "Semua orang sangat memperhatikan pendatang baru ini."
        )
    ),

    Exercise(
        id = "u185_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 很 照顾 这位 新人。",
        targetPinyin = "Dàjiā dōu hěn zhàogù zhèwèi xīnrén.",
        targetTranslation = "Semua orang sangat memperhatikan pendatang baru ini.",
        correctAnswer = "Semua orang sangat memperhatikan pendatang baru ini.",
        illustrationRes = 0,
        audioToSpeak = "大家都很照顾这位新人。",
        options = listOf(
            "Semua orang sangat memperhatikan pendatang baru ini.",
            "Keluarganya sangat kaya.",
            "Ia adalah guru yang kaya pengalaman.",
            "Setiap kota memiliki ciri khasnya sendiri."
        )
    ),

    Exercise(
        id = "u185_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah ponsel tipe baru.",
        targetHanzi = "这 是 一 种 新型 手机。",
        targetPinyin = "Zhè shì yī zhǒng xīnxíng shǒujī.",
        wordChips = listOf("新型:xīnxíng", "手机。:shǒujī.", "是:shì", "这:Zhè", "一:yī", "种:zhǒng"),
        correctAnswer = "这,是,一,种,新型,手机。",
        illustrationRes = 0,
        audioToSpeak = "这是一种新型手机。"
    ),

    Exercise(
        id = "u185_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang sangat memperhatikan pendatang baru ini.",
        targetHanzi = "大家 都 很 照顾 这位 新人。",
        targetPinyin = "Dàjiā dōu hěn zhàogù zhèwèi xīnrén.",
        wordChips = listOf("这位:zhèwèi", "照顾:zhàogù", "新人。:xīnrén.", "大家:Dàjiā", "都:dōu", "很:hěn"),
        correctAnswer = "大家,都,很,照顾,这位,新人。",
        audioToSpeak = "大家都很照顾这位新人。"
    )
)
