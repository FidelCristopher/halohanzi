package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab139Stage4Part1Exercises = listOf(
    Exercise(
        id = "u139_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个问题一直存在。",
        targetPinyin = "Zhège wèntí yīzhí cúnzài.",
        targetTranslation = "Masalah ini selalu ada.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "存在。:cúnzài.", "问题:wèntí", "一直:yīzhí"),
        correctAnswer = "这个,问题,一直,存在。",
        audioToSpeak = "这个问题一直存在。"
    ),
    Exercise(
        id = "u139_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她讲得很生动。",
        targetPinyin = "Tā jiǎng de hěn shēngdòng.",
        targetTranslation = "Dia bercerita dengan sangat hidup.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("生动。:shēngdòng.", "得:de", "她:Tā", "很:hěn", "讲:jiǎng"),
        correctAnswer = "她,讲,得,很,生动。",
        audioToSpeak = "她讲得很生动。"
    ),
    Exercise(
        id = "u139_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个问题一直存在。",
        targetPinyin = "Zhège wèntí yīzhí cúnzài.",
        targetTranslation = "Masalah ini selalu ada.",
        sentenceWithBlank = "____ 问题 一直 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "存在。:cúnzài.", "问题:wèntí", "一直:yīzhí"),
        correctAnswer = "这个,存在。",
        audioToSpeak = "这个问题一直存在。"
    ),
    Exercise(
        id = "u139_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她讲得很生动。",
        targetPinyin = "Tā jiǎng de hěn shēngdòng.",
        targetTranslation = "Dia bercerita dengan sangat hidup.",
        sentenceWithBlank = "____ 讲 得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "生动。:shēngdòng.", "得:de", "很:hěn"),
        correctAnswer = "她,生动。",
        audioToSpeak = "她讲得很生动。"
    ),
    Exercise(
        id = "u139_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存在",
        targetPinyin = "cúnzài",
        targetTranslation = "ada, eksis",
        correctAnswer = "ada, eksis",
        audioToSpeak = "存在",
        pictureOptions = listOf(
            PictureOption("u139_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u139_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u139_s4_p1_opt1_1", "ada, eksis", "", R.drawable.art_med_healthy, true),
            PictureOption("u139_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u139_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现象",
        targetPinyin = "xiànxiàng",
        targetTranslation = "fenomena, gejala",
        correctAnswer = "fenomena, gejala",
        audioToSpeak = "现象",
        pictureOptions = listOf(
            PictureOption("u139_s4_p1_opt2_1", "fenomena, gejala", "", R.drawable.art_med_headache, true),
            PictureOption("u139_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u139_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u139_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生动",
        targetPinyin = "shēngdòng",
        targetTranslation = "hidup, menarik, ekspresif",
        correctAnswer = "hidup, menarik, ekspresif",
        audioToSpeak = "生动",
        pictureOptions = listOf(
            PictureOption("u139_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u139_s4_p1_q3_pc1_opt1", "hidup, menarik, ekspresif", "", R.drawable.art_trans_go, true),
            PictureOption("u139_s4_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u139_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s4_p1_m3_1", "存在", "cúnzài", "ada, eksis"),
            MatchPairItem("u139_s4_p1_m3_2", "现象", "xiànxiàng", "fenomena, gejala"),
            MatchPairItem("u139_s4_p1_m3_3", "生动", "shēngdòng", "hidup, menarik, ekspresif")
        )
    ),

    Exercise(
        id = "u139_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ada, eksis",
        sentenceWithBlank = "存在 (________)",
        targetHanzi = "存在",
        targetPinyin = "cúnzài",
        correctAnswer = "cunzai",
        keyboardKeys = listOf("c", "u", "n", "z", "a", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "存在"
    ),

    Exercise(
        id = "u139_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fenomena, gejala",
        sentenceWithBlank = "现象 (________)",
        targetHanzi = "现象",
        targetPinyin = "xiànxiàng",
        correctAnswer = "xianxiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "现象"
    ),

    Exercise(
        id = "u139_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 问题 一直 存在。",
        targetPinyin = "Zhège wèntí yīzhí cúnzài.",
        targetTranslation = "Masalah ini selalu ada.",
        correctAnswer = "Masalah ini selalu ada.",
        audioToSpeak = "这个问题一直存在。",
        options = listOf(
            "Masalah ini selalu ada.",
            "Di dalam rumput ada ular.",
            "Gerakan kucing kecil ini sangat lincah.",
            "Banyak anak muda suka memelihara hewan peliharaan."
        )
    ),

    Exercise(
        id = "u139_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 讲 得 很 生动。",
        targetPinyin = "Tā jiǎng de hěn shēngdòng.",
        targetTranslation = "Dia bercerita dengan sangat hidup.",
        correctAnswer = "Dia bercerita dengan sangat hidup.",
        illustrationRes = 0,
        audioToSpeak = "她讲得很生动。",
        options = listOf(
            "Dia bercerita dengan sangat hidup.",
            "Buku ini ditulis dengan sangat hidup.",
            "Kita harus menghindari kesalahan.",
            "Semoga kamu bahagia setiap hari."
        )
    ),

    Exercise(
        id = "u139_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masalah ini selalu ada.",
        targetHanzi = "这个 问题 一直 存在。",
        targetPinyin = "Zhège wèntí yīzhí cúnzài.",
        wordChips = listOf("这个:Zhège", "存在。:cúnzài.", "问题:wèntí", "一直:yīzhí"),
        correctAnswer = "这个,问题,一直,存在。",
        illustrationRes = 0,
        audioToSpeak = "这个问题一直存在。"
    ),

    Exercise(
        id = "u139_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bercerita dengan sangat hidup.",
        targetHanzi = "她 讲 得 很 生动。",
        targetPinyin = "Tā jiǎng de hěn shēngdòng.",
        wordChips = listOf("生动。:shēngdòng.", "得:de", "她:Tā", "很:hěn", "讲:jiǎng"),
        correctAnswer = "她,讲,得,很,生动。",
        audioToSpeak = "她讲得很生动。"
    )
)

val bab139Stage4Part2Exercises = listOf(
    Exercise(
        id = "u139_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现象",
        targetPinyin = "xiànxiàng",
        targetTranslation = "fenomena, gejala",
        correctAnswer = "fenomena, gejala",
        audioToSpeak = "现象",
        pictureOptions = listOf(
            PictureOption("u139_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u139_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s4_p2_opt1_1", "fenomena, gejala", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u139_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生动",
        targetPinyin = "shēngdòng",
        targetTranslation = "hidup, menarik, ekspresif",
        correctAnswer = "hidup, menarik, ekspresif",
        audioToSpeak = "生动",
        pictureOptions = listOf(
            PictureOption("u139_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u139_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u139_s4_p2_opt2_1", "hidup, menarik, ekspresif", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u139_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存在",
        targetPinyin = "cúnzài",
        targetTranslation = "ada, eksis",
        correctAnswer = "ada, eksis",
        audioToSpeak = "存在",
        pictureOptions = listOf(
            PictureOption("u139_s4_p2_q3_pc1_opt1", "ada, eksis", "", R.drawable.art_med_healthy, true),
            PictureOption("u139_s4_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u139_s4_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u139_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u139_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s4_p2_m3_1", "存在", "cúnzài", "ada, eksis"),
            MatchPairItem("u139_s4_p2_m3_2", "现象", "xiànxiàng", "fenomena, gejala"),
            MatchPairItem("u139_s4_p2_m3_3", "生动", "shēngdòng", "hidup, menarik, ekspresif")
        )
    ),

    Exercise(
        id = "u139_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fenomena, gejala",
        sentenceWithBlank = "现象 (________)",
        targetHanzi = "现象",
        targetPinyin = "xiànxiàng",
        correctAnswer = "xianxiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "现象"
    ),

    Exercise(
        id = "u139_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hidup, menarik, ekspresif",
        sentenceWithBlank = "生动 (________)",
        targetHanzi = "生动",
        targetPinyin = "shēngdòng",
        correctAnswer = "shengdong",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "d", "o", "a", "i", "u", "t", "l"),
        audioToSpeak = "生动"
    ),

    Exercise(
        id = "u139_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 常见 的 自然 现象。",
        targetPinyin = "Zhè shì chángjiàn de zìrán xiànxiàng.",
        targetTranslation = "Ini adalah fenomena alam yang umum.",
        correctAnswer = "Ini adalah fenomena alam yang umum.",
        audioToSpeak = "这是常见的自然现象。",
        options = listOf(
            "Ini adalah fenomena alam yang umum.",
            "Gerakan kucing kecil ini sangat lincah.",
            "Banyak anak muda suka memelihara hewan peliharaan.",
            "Masalah ini selalu ada."
        )
    ),

    Exercise(
        id = "u139_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本 书 写 得 非常 生动。",
        targetPinyin = "Zhèběn shū xiě de fēicháng shēngdòng.",
        targetTranslation = "Buku ini ditulis dengan sangat hidup.",
        correctAnswer = "Buku ini ditulis dengan sangat hidup.",
        illustrationRes = 0,
        audioToSpeak = "这本书写得非常生动。",
        options = listOf(
            "Buku ini ditulis dengan sangat hidup.",
            "Kita harus menghindari kesalahan.",
            "Semoga kamu bahagia setiap hari.",
            "Dia tidak tahan lalu tertawa."
        )
    ),

    Exercise(
        id = "u139_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah fenomena alam yang umum.",
        targetHanzi = "这 是 常见 的 自然 现象。",
        targetPinyin = "Zhè shì chángjiàn de zìrán xiànxiàng.",
        wordChips = listOf("常见:chángjiàn", "这:Zhè", "是:shì", "现象。:xiànxiàng.", "的:de", "自然:zìrán"),
        correctAnswer = "这,是,常见,的,自然,现象。",
        illustrationRes = 0,
        audioToSpeak = "这是常见的自然现象。"
    ),

    Exercise(
        id = "u139_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini ditulis dengan sangat hidup.",
        targetHanzi = "这本 书 写 得 非常 生动。",
        targetPinyin = "Zhèběn shū xiě de fēicháng shēngdòng.",
        wordChips = listOf("这本:Zhèběn", "得:de", "写:xiě", "非常:fēicháng", "生动。:shēngdòng.", "书:shū"),
        correctAnswer = "这本,书,写,得,非常,生动。",
        audioToSpeak = "这本书写得非常生动。"
    )
)
