package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage6Part1Exercises = listOf(
    Exercise(
        id = "u185_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是唯一的办法。",
        targetPinyin = "Zhè shì wéiyī de bànfǎ.",
        targetTranslation = "Ini adalah satu-satunya cara.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "唯一:wéiyī", "这:Zhè", "是:shì", "办法。:bànfǎ."),
        correctAnswer = "这,是,唯一,的,办法。",
        audioToSpeak = "这是唯一的办法。"
    ),
    Exercise(
        id = "u185_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里菜单很单一。",
        targetPinyin = "Zhè lǐ càidān hěn dānyī.",
        targetTranslation = "Menu di sini sangat monoton.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "单一。:dānyī.", "很:hěn", "这:Zhè", "菜单:càidān"),
        correctAnswer = "这,里,菜单,很,单一。",
        audioToSpeak = "这里菜单很单一。"
    ),
    Exercise(
        id = "u185_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是唯一的办法。",
        targetPinyin = "Zhè shì wéiyī de bànfǎ.",
        targetTranslation = "Ini adalah satu-satunya cara.",
        sentenceWithBlank = "____ 是 唯一 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "办法。:bànfǎ.", "的:de", "唯一:wéiyī"),
        correctAnswer = "这,办法。",
        audioToSpeak = "这是唯一的办法。"
    ),
    Exercise(
        id = "u185_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里菜单很单一。",
        targetPinyin = "Zhè lǐ càidān hěn dānyī.",
        targetTranslation = "Menu di sini sangat monoton.",
        sentenceWithBlank = "____ 里 菜单 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "单一。:dānyī.", "里:lǐ", "很:hěn"),
        correctAnswer = "这,单一。",
        audioToSpeak = "这里菜单很单一。"
    ),
    Exercise(
        id = "u185_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "唯一",
        targetPinyin = "wéiyī",
        targetTranslation = "satu-satunya, tunggal",
        correctAnswer = "satu-satunya, tunggal",
        audioToSpeak = "唯一",
        pictureOptions = listOf(
            PictureOption("u185_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u185_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u185_s6_p1_opt1_1", "satu-satunya, tunggal", "", R.drawable.art_digi_camera, true),
            PictureOption("u185_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u185_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单一",
        targetPinyin = "dānyī",
        targetTranslation = "tunggal, monoton",
        correctAnswer = "tunggal, monoton",
        audioToSpeak = "单一",
        pictureOptions = listOf(
            PictureOption("u185_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s6_p1_opt2_1", "tunggal, monoton", "", R.drawable.art_edu_notebook, true),
            PictureOption("u185_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u185_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u185_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全面",
        targetPinyin = "quánmiàn",
        targetTranslation = "menyeluruh, komprehensif",
        correctAnswer = "menyeluruh, komprehensif",
        audioToSpeak = "全面",
        pictureOptions = listOf(
            PictureOption("u185_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s6_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u185_s6_p1_q3_pc1_opt2", "menyeluruh, komprehensif", "", R.drawable.art_food_noodles, true),
            PictureOption("u185_s6_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u185_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s6_p1_m3_1", "唯一", "wéiyī", "satu-satunya, tunggal"),
            MatchPairItem("u185_s6_p1_m3_2", "单一", "dānyī", "tunggal, monoton"),
            MatchPairItem("u185_s6_p1_m3_3", "全面", "quánmiàn", "menyeluruh, komprehensif")
        )
    ),

    Exercise(
        id = "u185_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu-satunya, tunggal",
        sentenceWithBlank = "唯一 (________)",
        targetHanzi = "唯一",
        targetPinyin = "wéiyī",
        correctAnswer = "weiyi",
        keyboardKeys = listOf("w", "e", "i", "y", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "唯一"
    ),

    Exercise(
        id = "u185_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tunggal, monoton",
        sentenceWithBlank = "单一 (________)",
        targetHanzi = "单一",
        targetPinyin = "dānyī",
        correctAnswer = "danyi",
        keyboardKeys = listOf("d", "a", "n", "y", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "单一"
    ),

    Exercise(
        id = "u185_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 唯一 的 办法。",
        targetPinyin = "Zhè shì wéiyī de bànfǎ.",
        targetTranslation = "Ini adalah satu-satunya cara.",
        correctAnswer = "Ini adalah satu-satunya cara.",
        audioToSpeak = "这是唯一的办法。",
        options = listOf(
            "Ini adalah satu-satunya cara.",
            "Keluarganya sangat kaya.",
            "Ia adalah guru yang kaya pengalaman.",
            "Setiap kota memiliki ciri khasnya sendiri."
        )
    ),

    Exercise(
        id = "u185_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 里 菜单 很 单一。",
        targetPinyin = "Zhè lǐ càidān hěn dānyī.",
        targetTranslation = "Menu di sini sangat monoton.",
        correctAnswer = "Menu di sini sangat monoton.",
        illustrationRes = 0,
        audioToSpeak = "这里菜单很单一。",
        options = listOf(
            "Menu di sini sangat monoton.",
            "Ini adalah satu-satunya cara.",
            "Ia mempertimbangkan masalah secara sangat menyeluruh.",
            "Ia adalah satu-satunya kakak perempuan saya."
        )
    ),

    Exercise(
        id = "u185_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah satu-satunya cara.",
        targetHanzi = "这 是 唯一 的 办法。",
        targetPinyin = "Zhè shì wéiyī de bànfǎ.",
        wordChips = listOf("的:de", "唯一:wéiyī", "这:Zhè", "是:shì", "办法。:bànfǎ."),
        correctAnswer = "这,是,唯一,的,办法。",
        illustrationRes = 0,
        audioToSpeak = "这是唯一的办法。"
    ),

    Exercise(
        id = "u185_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menu di sini sangat monoton.",
        targetHanzi = "这 里 菜单 很 单一。",
        targetPinyin = "Zhè lǐ càidān hěn dānyī.",
        wordChips = listOf("里:lǐ", "单一。:dānyī.", "很:hěn", "这:Zhè", "菜单:càidān"),
        correctAnswer = "这,里,菜单,很,单一。",
        audioToSpeak = "这里菜单很单一。"
    )
)

val bab185Stage6Part2Exercises = listOf(
    Exercise(
        id = "u185_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单一",
        targetPinyin = "dānyī",
        targetTranslation = "tunggal, monoton",
        correctAnswer = "tunggal, monoton",
        audioToSpeak = "单一",
        pictureOptions = listOf(
            PictureOption("u185_s6_p2_opt1_1", "tunggal, monoton", "", R.drawable.art_edu_notebook, true),
            PictureOption("u185_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u185_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u185_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u185_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全面",
        targetPinyin = "quánmiàn",
        targetTranslation = "menyeluruh, komprehensif",
        correctAnswer = "menyeluruh, komprehensif",
        audioToSpeak = "全面",
        pictureOptions = listOf(
            PictureOption("u185_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s6_p2_opt2_1", "menyeluruh, komprehensif", "", R.drawable.art_food_noodles, true),
            PictureOption("u185_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u185_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u185_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "唯一",
        targetPinyin = "wéiyī",
        targetTranslation = "satu-satunya, tunggal",
        correctAnswer = "satu-satunya, tunggal",
        audioToSpeak = "唯一",
        pictureOptions = listOf(
            PictureOption("u185_s6_p2_q3_pc1_opt2", "satu-satunya, tunggal", "", R.drawable.art_digi_camera, true),
            PictureOption("u185_s6_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u185_s6_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u185_s6_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u185_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s6_p2_m3_1", "唯一", "wéiyī", "satu-satunya, tunggal"),
            MatchPairItem("u185_s6_p2_m3_2", "单一", "dānyī", "tunggal, monoton"),
            MatchPairItem("u185_s6_p2_m3_3", "全面", "quánmiàn", "menyeluruh, komprehensif")
        )
    ),

    Exercise(
        id = "u185_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tunggal, monoton",
        sentenceWithBlank = "单一 (________)",
        targetHanzi = "单一",
        targetPinyin = "dānyī",
        correctAnswer = "danyi",
        keyboardKeys = listOf("d", "a", "n", "y", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "单一"
    ),

    Exercise(
        id = "u185_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeluruh, komprehensif",
        sentenceWithBlank = "全面 (________)",
        targetHanzi = "全面",
        targetPinyin = "quánmiàn",
        correctAnswer = "quanmian",
        keyboardKeys = listOf("q", "u", "a", "n", "m", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "全面"
    ),

    Exercise(
        id = "u185_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 考虑 问题 非常 全面。",
        targetPinyin = "Tā kǎolǜ wèntí fēicháng quánmiàn.",
        targetTranslation = "Ia mempertimbangkan masalah secara sangat menyeluruh.",
        correctAnswer = "Ia mempertimbangkan masalah secara sangat menyeluruh.",
        audioToSpeak = "他考虑问题非常全面。",
        options = listOf(
            "Ia mempertimbangkan masalah secara sangat menyeluruh.",
            "Ia adalah guru yang kaya pengalaman.",
            "Setiap kota memiliki ciri khasnya sendiri.",
            "Saya suka tokoh ini."
        )
    ),

    Exercise(
        id = "u185_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 是 我 唯一 的 姐姐。",
        targetPinyin = "Tā shì wǒ wéiyī de jiějie.",
        targetTranslation = "Ia adalah satu-satunya kakak perempuan saya.",
        correctAnswer = "Ia adalah satu-satunya kakak perempuan saya.",
        illustrationRes = 0,
        audioToSpeak = "她是我唯一的姐姐。",
        options = listOf(
            "Ia adalah satu-satunya kakak perempuan saya.",
            "Menu di sini sangat monoton.",
            "Ia mempertimbangkan masalah secara sangat menyeluruh.",
            "Saya sangat rindu nenek."
        )
    ),

    Exercise(
        id = "u185_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia mempertimbangkan masalah secara sangat menyeluruh.",
        targetHanzi = "他 考虑 问题 非常 全面。",
        targetPinyin = "Tā kǎolǜ wèntí fēicháng quánmiàn.",
        wordChips = listOf("考虑:kǎolǜ", "全面。:quánmiàn.", "非常:fēicháng", "他:Tā", "问题:wèntí"),
        correctAnswer = "他,考虑,问题,非常,全面。",
        illustrationRes = 0,
        audioToSpeak = "他考虑问题非常全面。"
    ),

    Exercise(
        id = "u185_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia adalah satu-satunya kakak perempuan saya.",
        targetHanzi = "她 是 我 唯一 的 姐姐。",
        targetPinyin = "Tā shì wǒ wéiyī de jiějie.",
        wordChips = listOf("是:shì", "姐姐。:jiějie.", "唯一:wéiyī", "我:wǒ", "她:Tā", "的:de"),
        correctAnswer = "她,是,我,唯一,的,姐姐。",
        audioToSpeak = "她是我唯一的姐姐。"
    )
)
