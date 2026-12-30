package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage4Part1Exercises = listOf(
    Exercise(
        id = "u166_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座大厦很高。",
        targetPinyin = "Zhèzuò dàshà hěn gāo.",
        targetTranslation = "Gedung bertingkat ini sangat tinggi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "高。:gāo.", "这座:Zhèzuò", "大厦:dàshà"),
        correctAnswer = "这座,大厦,很,高。",
        audioToSpeak = "这座大厦很高。"
    ),
    Exercise(
        id = "u166_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去广场走走。",
        targetPinyin = "Wǒmen qù guǎngchǎng zǒuzou.",
        targetTranslation = "Kita pergi jalan-jalan ke alun-alun.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("广场:guǎngchǎng", "去:qù", "走走。:zǒuzou.", "我们:Wǒmen"),
        correctAnswer = "我们,去,广场,走走。",
        audioToSpeak = "我们去广场走走。"
    ),
    Exercise(
        id = "u166_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座大厦很高。",
        targetPinyin = "Zhèzuò dàshà hěn gāo.",
        targetTranslation = "Gedung bertingkat ini sangat tinggi.",
        sentenceWithBlank = "____ 大厦 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "高。:gāo.", "很:hěn", "大厦:dàshà"),
        correctAnswer = "这座,高。",
        audioToSpeak = "这座大厦很高。"
    ),
    Exercise(
        id = "u166_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去广场走走。",
        targetPinyin = "Wǒmen qù guǎngchǎng zǒuzou.",
        targetTranslation = "Kita pergi jalan-jalan ke alun-alun.",
        sentenceWithBlank = "____ 去 广场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "走走。:zǒuzou.", "广场:guǎngchǎng", "去:qù"),
        correctAnswer = "我们,走走。",
        audioToSpeak = "我们去广场走走。"
    ),
    Exercise(
        id = "u166_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建筑",
        targetPinyin = "jiànzhù",
        targetTranslation = "Bangunan / arsitektur",
        correctAnswer = "Bangunan / arsitektur",
        audioToSpeak = "建筑",
        pictureOptions = listOf(
            PictureOption("u166_s4_p1_opt1_1", "Bangunan / arsitektur", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u166_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u166_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u166_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大厦",
        targetPinyin = "dàshà",
        targetTranslation = "Gedung bertingkat",
        correctAnswer = "Gedung bertingkat",
        audioToSpeak = "大厦",
        pictureOptions = listOf(
            PictureOption("u166_s4_p1_opt2_1", "Gedung bertingkat", "", R.drawable.art_work_gentleman, true),
            PictureOption("u166_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u166_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u166_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u166_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广场",
        targetPinyin = "guǎngchǎng",
        targetTranslation = "Alun-alun / lapangan",
        correctAnswer = "Alun-alun / lapangan",
        audioToSpeak = "广场",
        pictureOptions = listOf(
            PictureOption("u166_s4_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u166_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u166_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u166_s4_p1_q3_pc1_opt4", "Alun-alun / lapangan", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u166_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s4_p1_m3_1", "建筑", "jiànzhù", "Bangunan / arsitektur"),
            MatchPairItem("u166_s4_p1_m3_2", "大厦", "dàshà", "Gedung bertingkat"),
            MatchPairItem("u166_s4_p1_m3_3", "广场", "guǎngchǎng", "Alun-alun / lapangan")
        )
    ),

    Exercise(
        id = "u166_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bangunan / arsitektur",
        sentenceWithBlank = "建筑 (________)",
        targetHanzi = "建筑",
        targetPinyin = "jiànzhù",
        correctAnswer = "jianzhu",
        keyboardKeys = listOf("j", "i", "a", "n", "z", "h", "u", "e", "o", "g", "s", "t"),
        audioToSpeak = "建筑"
    ),

    Exercise(
        id = "u166_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gedung bertingkat",
        sentenceWithBlank = "大厦 (________)",
        targetHanzi = "大厦",
        targetPinyin = "dàshà",
        correctAnswer = "dasha",
        keyboardKeys = listOf("d", "a", "s", "h", "e", "i", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "大厦"
    ),

    Exercise(
        id = "u166_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 大厦 很 高。",
        targetPinyin = "Zhèzuò dàshà hěn gāo.",
        targetTranslation = "Gedung bertingkat ini sangat tinggi.",
        correctAnswer = "Gedung bertingkat ini sangat tinggi.",
        audioToSpeak = "这座大厦很高。",
        options = listOf(
            "Gedung bertingkat ini sangat tinggi.",
            "Mereka telah mendirikan perusahaan.",
            "Semua orang bersama-sama membangun rumah yang indah.",
            "Di sini tahun depan akan dibangun taman baru."
        )
    ),

    Exercise(
        id = "u166_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 去 广场 走走。",
        targetPinyin = "Wǒmen qù guǎngchǎng zǒuzou.",
        targetTranslation = "Kita pergi jalan-jalan ke alun-alun.",
        correctAnswer = "Kita pergi jalan-jalan ke alun-alun.",
        illustrationRes = 0,
        audioToSpeak = "我们去广场走走。",
        options = listOf(
            "Kita pergi jalan-jalan ke alun-alun.",
            "Malam hari ada banyak orang di alun-alun.",
            "Fasilitas di sini sangat bagus.",
            "Benda ini sangat bau."
        )
    ),

    Exercise(
        id = "u166_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gedung bertingkat ini sangat tinggi.",
        targetHanzi = "这座 大厦 很 高。",
        targetPinyin = "Zhèzuò dàshà hěn gāo.",
        wordChips = listOf("很:hěn", "高。:gāo.", "这座:Zhèzuò", "大厦:dàshà"),
        correctAnswer = "这座,大厦,很,高。",
        illustrationRes = 0,
        audioToSpeak = "这座大厦很高。"
    ),

    Exercise(
        id = "u166_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita pergi jalan-jalan ke alun-alun.",
        targetHanzi = "我们 去 广场 走走。",
        targetPinyin = "Wǒmen qù guǎngchǎng zǒuzou.",
        wordChips = listOf("广场:guǎngchǎng", "去:qù", "走走。:zǒuzou.", "我们:Wǒmen"),
        correctAnswer = "我们,去,广场,走走。",
        audioToSpeak = "我们去广场走走。"
    )
)

val bab166Stage4Part2Exercises = listOf(
    Exercise(
        id = "u166_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大厦",
        targetPinyin = "dàshà",
        targetTranslation = "Gedung bertingkat",
        correctAnswer = "Gedung bertingkat",
        audioToSpeak = "大厦",
        pictureOptions = listOf(
            PictureOption("u166_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u166_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u166_s4_p2_opt1_1", "Gedung bertingkat", "", R.drawable.art_work_gentleman, true),
            PictureOption("u166_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u166_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广场",
        targetPinyin = "guǎngchǎng",
        targetTranslation = "Alun-alun / lapangan",
        correctAnswer = "Alun-alun / lapangan",
        audioToSpeak = "广场",
        pictureOptions = listOf(
            PictureOption("u166_s4_p2_opt2_1", "Alun-alun / lapangan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u166_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u166_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u166_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u166_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建筑",
        targetPinyin = "jiànzhù",
        targetTranslation = "Bangunan / arsitektur",
        correctAnswer = "Bangunan / arsitektur",
        audioToSpeak = "建筑",
        pictureOptions = listOf(
            PictureOption("u166_s4_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u166_s4_p2_q3_pc1_opt4", "Bangunan / arsitektur", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s4_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u166_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u166_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s4_p2_m3_1", "建筑", "jiànzhù", "Bangunan / arsitektur"),
            MatchPairItem("u166_s4_p2_m3_2", "大厦", "dàshà", "Gedung bertingkat"),
            MatchPairItem("u166_s4_p2_m3_3", "广场", "guǎngchǎng", "Alun-alun / lapangan")
        )
    ),

    Exercise(
        id = "u166_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gedung bertingkat",
        sentenceWithBlank = "大厦 (________)",
        targetHanzi = "大厦",
        targetPinyin = "dàshà",
        correctAnswer = "dasha",
        keyboardKeys = listOf("d", "a", "s", "h", "e", "i", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "大厦"
    ),

    Exercise(
        id = "u166_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alun-alun / lapangan",
        sentenceWithBlank = "广场 (________)",
        targetHanzi = "广场",
        targetPinyin = "guǎngchǎng",
        correctAnswer = "guangchang",
        keyboardKeys = listOf("g", "u", "a", "n", "c", "h", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "广场"
    ),

    Exercise(
        id = "u166_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 这里 的 建筑。",
        targetPinyin = "Wǒ hěn xǐhuan zhèlǐ de jiànzhù.",
        targetTranslation = "Saya sangat menyukai bangunan di sini.",
        correctAnswer = "Saya sangat menyukai bangunan di sini.",
        audioToSpeak = "我很喜欢这里的建筑。",
        options = listOf(
            "Saya sangat menyukai bangunan di sini.",
            "Semua orang bersama-sama membangun rumah yang indah.",
            "Di sini tahun depan akan dibangun taman baru.",
            "Gedung bertingkat ini sangat tinggi."
        )
    ),

    Exercise(
        id = "u166_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 广场 上 有 很多 人。",
        targetPinyin = "Wǎnshang guǎngchǎng shàng yǒu hěnduō rén.",
        targetTranslation = "Malam hari ada banyak orang di alun-alun.",
        correctAnswer = "Malam hari ada banyak orang di alun-alun.",
        illustrationRes = 0,
        audioToSpeak = "晚上广场上有很多人。",
        options = listOf(
            "Malam hari ada banyak orang di alun-alun.",
            "Fasilitas di sini sangat bagus.",
            "Benda ini sangat bau.",
            "Kita harus memikirkan sebuah langkah yang baik."
        )
    ),

    Exercise(
        id = "u166_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat menyukai bangunan di sini.",
        targetHanzi = "我 很 喜欢 这里 的 建筑。",
        targetPinyin = "Wǒ hěn xǐhuan zhèlǐ de jiànzhù.",
        wordChips = listOf("这里:zhèlǐ", "的:de", "喜欢:xǐhuan", "很:hěn", "我:Wǒ", "建筑。:jiànzhù."),
        correctAnswer = "我,很,喜欢,这里,的,建筑。",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢这里的建筑。"
    ),

    Exercise(
        id = "u166_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari ada banyak orang di alun-alun.",
        targetHanzi = "晚上 广场 上 有 很多 人。",
        targetPinyin = "Wǎnshang guǎngchǎng shàng yǒu hěnduō rén.",
        wordChips = listOf("上:shàng", "有:yǒu", "广场:guǎngchǎng", "人。:rén.", "很多:hěnduō", "晚上:Wǎnshang"),
        correctAnswer = "晚上,广场,上,有,很多,人。",
        audioToSpeak = "晚上广场上有很多人。"
    )
)
