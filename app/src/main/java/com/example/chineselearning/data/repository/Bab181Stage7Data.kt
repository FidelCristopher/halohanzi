package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage7Part1Exercises = listOf(
    Exercise(
        id = "u181_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水是生活必需的。",
        targetPinyin = "Shuǐ shì shēnghuó bìxū de.",
        targetTranslation = "Air sangat diperlukan dalam kehidupan.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("生活:shēnghuó", "水:Shuǐ", "是:shì", "必需:bìxū", "的。:de."),
        correctAnswer = "水,是,生活,必需,的。",
        audioToSpeak = "水是生活必需的。"
    ),
    Exercise(
        id = "u181_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们制定了计划。",
        targetPinyin = "Wǒmen zhìdìng le jìhuà.",
        targetTranslation = "Kami telah menyusun rencana.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "制定:zhìdìng", "我们:Wǒmen", "计划。:jìhuà."),
        correctAnswer = "我们,制定,了,计划。",
        audioToSpeak = "我们制定了计划。"
    ),
    Exercise(
        id = "u181_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水是生活必需的。",
        targetPinyin = "Shuǐ shì shēnghuó bìxū de.",
        targetTranslation = "Air sangat diperlukan dalam kehidupan.",
        sentenceWithBlank = "____ 是 生活 必需 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水:Shuǐ", "的。:de.", "生活:shēnghuó", "是:shì"),
        correctAnswer = "水,的。",
        audioToSpeak = "水是生活必需的。"
    ),
    Exercise(
        id = "u181_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们制定了计划。",
        targetPinyin = "Wǒmen zhìdìng le jìhuà.",
        targetTranslation = "Kami telah menyusun rencana.",
        sentenceWithBlank = "____ 制定 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "计划。:jìhuà.", "了:le", "制定:zhìdìng"),
        correctAnswer = "我们,计划。",
        audioToSpeak = "我们制定了计划。"
    ),
    Exercise(
        id = "u181_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必需",
        targetPinyin = "bìxū",
        targetTranslation = "sangat diperlukan, wajib ada",
        correctAnswer = "sangat diperlukan, wajib ada",
        audioToSpeak = "必需",
        pictureOptions = listOf(
            PictureOption("u181_s7_p1_opt1_1", "sangat diperlukan, wajib ada", "", R.drawable.art_med_headache, true),
            PictureOption("u181_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u181_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u181_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u181_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制定",
        targetPinyin = "zhìdìng",
        targetTranslation = "merumuskan, menyusun",
        correctAnswer = "merumuskan, menyusun",
        audioToSpeak = "制定",
        pictureOptions = listOf(
            PictureOption("u181_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u181_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u181_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s7_p1_opt2_1", "merumuskan, menyusun", "", R.drawable.art_edu_author, true)
        )
    ),

    Exercise(
        id = "u181_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s7_p1_m3_1", "必需", "bìxū", "sangat diperlukan, wajib ada"),
            MatchPairItem("u181_s7_p1_m3_2", "制定", "zhìdìng", "merumuskan, menyusun")
        )
    ),

    Exercise(
        id = "u181_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat diperlukan, wajib ada",
        sentenceWithBlank = "必需 (________)",
        targetHanzi = "必需",
        targetPinyin = "bìxū",
        correctAnswer = "bixu",
        keyboardKeys = listOf("b", "i", "x", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "必需"
    ),

    Exercise(
        id = "u181_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merumuskan, menyusun",
        sentenceWithBlank = "制定 (________)",
        targetHanzi = "制定",
        targetPinyin = "zhìdìng",
        correctAnswer = "zhiding",
        keyboardKeys = listOf("z", "h", "i", "d", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "制定"
    ),

    Exercise(
        id = "u181_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水 是 生活 必需 的。",
        targetPinyin = "Shuǐ shì shēnghuó bìxū de.",
        targetTranslation = "Air sangat diperlukan dalam kehidupan.",
        correctAnswer = "Air sangat diperlukan dalam kehidupan.",
        audioToSpeak = "水是生活必需的。",
        options = listOf(
            "Air sangat diperlukan dalam kehidupan.",
            "Rapat ini diperkirakan berlangsung dua jam.",
            "Ia adalah orang yang dapat diandalkan.",
            "Tujuannya sangat jelas."
        )
    ),

    Exercise(
        id = "u181_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 制定 了 计划。",
        targetPinyin = "Wǒmen zhìdìng le jìhuà.",
        targetTranslation = "Kami telah menyusun rencana.",
        correctAnswer = "Kami telah menyusun rencana.",
        illustrationRes = 0,
        audioToSpeak = "我们制定了计划。",
        options = listOf(
            "Kami telah menyusun rencana.",
            "Kakek rutin memeriksa kesehatan tubuh.",
            "Air sangat diperlukan dalam kehidupan.",
            "Sekolah menyusun peraturan baru."
        )
    ),

    Exercise(
        id = "u181_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air sangat diperlukan dalam kehidupan.",
        targetHanzi = "水 是 生活 必需 的。",
        targetPinyin = "Shuǐ shì shēnghuó bìxū de.",
        wordChips = listOf("生活:shēnghuó", "水:Shuǐ", "是:shì", "必需:bìxū", "的。:de."),
        correctAnswer = "水,是,生活,必需,的。",
        illustrationRes = 0,
        audioToSpeak = "水是生活必需的。"
    ),

    Exercise(
        id = "u181_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami telah menyusun rencana.",
        targetHanzi = "我们 制定 了 计划。",
        targetPinyin = "Wǒmen zhìdìng le jìhuà.",
        wordChips = listOf("了:le", "制定:zhìdìng", "我们:Wǒmen", "计划。:jìhuà."),
        correctAnswer = "我们,制定,了,计划。",
        audioToSpeak = "我们制定了计划。"
    )
)

val bab181Stage7Part2Exercises = listOf(
    Exercise(
        id = "u181_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制定",
        targetPinyin = "zhìdìng",
        targetTranslation = "merumuskan, menyusun",
        correctAnswer = "merumuskan, menyusun",
        audioToSpeak = "制定",
        pictureOptions = listOf(
            PictureOption("u181_s7_p2_opt1_1", "merumuskan, menyusun", "", R.drawable.art_edu_author, true),
            PictureOption("u181_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u181_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u181_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必需",
        targetPinyin = "bìxū",
        targetTranslation = "sangat diperlukan, wajib ada",
        correctAnswer = "sangat diperlukan, wajib ada",
        audioToSpeak = "必需",
        pictureOptions = listOf(
            PictureOption("u181_s7_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s7_p2_q2_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u181_s7_p2_q2_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u181_s7_p2_q2_pc1_opt4", "sangat diperlukan, wajib ada", "", R.drawable.art_med_headache, true)
        )
    ),
    Exercise(
        id = "u181_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s7_p2_m2_1", "必需", "bìxū", "sangat diperlukan, wajib ada"),
            MatchPairItem("u181_s7_p2_m2_2", "制定", "zhìdìng", "merumuskan, menyusun")
        )
    ),

    Exercise(
        id = "u181_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merumuskan, menyusun",
        sentenceWithBlank = "制定 (________)",
        targetHanzi = "制定",
        targetPinyin = "zhìdìng",
        correctAnswer = "zhiding",
        keyboardKeys = listOf("z", "h", "i", "d", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "制定"
    ),

    Exercise(
        id = "u181_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 制定 了 新 的 规定。",
        targetPinyin = "Xuéxiào zhìdìng le xīn de guīdìng.",
        targetTranslation = "Sekolah menyusun peraturan baru.",
        correctAnswer = "Sekolah menyusun peraturan baru.",
        audioToSpeak = "学校制定了新的规定。",
        options = listOf(
            "Sekolah menyusun peraturan baru.",
            "Ia adalah orang yang dapat diandalkan.",
            "Tujuannya sangat jelas.",
            "Semua orang menolak gagasan ini."
        )
    ),

    Exercise(
        id = "u181_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这些 东西 都 是 旅行 必需。",
        targetPinyin = "Zhèxiē dōngxi dōu shì lǚxíng bìxū.",
        targetTranslation = "Barang-barang ini semuanya wajib ada untuk perjalanan.",
        correctAnswer = "Barang-barang ini semuanya wajib ada untuk perjalanan.",
        illustrationRes = 0,
        audioToSpeak = "这些东西都是旅行必需。",
        options = listOf(
            "Barang-barang ini semuanya wajib ada untuk perjalanan.",
            "Air sangat diperlukan dalam kehidupan.",
            "Kami telah menyusun rencana.",
            "Sekolah menyusun peraturan baru."
        )
    ),

    Exercise(
        id = "u181_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah menyusun peraturan baru.",
        targetHanzi = "学校 制定 了 新 的 规定。",
        targetPinyin = "Xuéxiào zhìdìng le xīn de guīdìng.",
        wordChips = listOf("新:xīn", "学校:Xuéxiào", "的:de", "规定。:guīdìng.", "了:le", "制定:zhìdìng"),
        correctAnswer = "学校,制定,了,新,的,规定。",
        illustrationRes = 0,
        audioToSpeak = "学校制定了新的规定。"
    ),

    Exercise(
        id = "u181_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Barang-barang ini semuanya wajib ada untuk perjalanan.",
        targetHanzi = "这些 东西 都 是 旅行 必需。",
        targetPinyin = "Zhèxiē dōngxi dōu shì lǚxíng bìxū.",
        wordChips = listOf("东西:dōngxi", "都:dōu", "是:shì", "这些:Zhèxiē", "必需。:bìxū.", "旅行:lǚxíng"),
        correctAnswer = "这些,东西,都,是,旅行,必需。",
        audioToSpeak = "这些东西都是旅行必需。"
    )
)
