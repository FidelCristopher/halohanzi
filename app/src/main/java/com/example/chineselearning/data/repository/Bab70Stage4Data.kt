package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab70Stage4Part1Exercises = listOf(
    Exercise(
        id = "u70_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我爸爸是厨师。",
        targetPinyin = "Wǒ bàba shì chúshī.",
        targetTranslation = "Ayah saya seorang koki.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "爸爸:bàba", "厨师。:chúshī.", "是:shì"),
        correctAnswer = "我,爸爸,是,厨师。",
        audioToSpeak = "我爸爸是厨师。"
    ),
    Exercise(
        id = "u70_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去食堂吃饭。",
        targetPinyin = "Wǒmen qù shítáng chīfàn.",
        targetTranslation = "Kita pergi makan ke kantin.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("食堂:shítáng", "我们:Wǒmen", "去:qù", "吃饭。:chīfàn."),
        correctAnswer = "我们,去,食堂,吃饭。",
        audioToSpeak = "我们去食堂吃饭。"
    ),
    Exercise(
        id = "u70_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我爸爸是厨师。",
        targetPinyin = "Wǒ bàba shì chúshī.",
        targetTranslation = "Ayah saya seorang koki.",
        sentenceWithBlank = "____ 爸爸 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "厨师。:chúshī.", "爸爸:bàba", "是:shì"),
        correctAnswer = "我,厨师。",
        audioToSpeak = "我爸爸是厨师。"
    ),
    Exercise(
        id = "u70_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去食堂吃饭。",
        targetPinyin = "Wǒmen qù shítáng chīfàn.",
        targetTranslation = "Kita pergi makan ke kantin.",
        sentenceWithBlank = "____ 去 食堂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吃饭。:chīfàn.", "食堂:shítáng", "去:qù"),
        correctAnswer = "我们,吃饭。",
        audioToSpeak = "我们去食堂吃饭。"
    ),
    Exercise(
        id = "u70_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厨师",
        targetPinyin = "chúshī",
        targetTranslation = "Koki / juru masak",
        correctAnswer = "Koki / juru masak",
        audioToSpeak = "厨师",
        pictureOptions = listOf(
            PictureOption("u70_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u70_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u70_s4_p1_opt1_1", "Koki / juru masak", "", R.drawable.art_food_restaurant, true),
            PictureOption("u70_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u70_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工人",
        targetPinyin = "gōngrén",
        targetTranslation = "Pekerja / buruh",
        correctAnswer = "Pekerja / buruh",
        audioToSpeak = "工人",
        pictureOptions = listOf(
            PictureOption("u70_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u70_s4_p1_opt2_1", "Pekerja / buruh", "", R.drawable.art_work_office, true),
            PictureOption("u70_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u70_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u70_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食堂",
        targetPinyin = "shítáng",
        targetTranslation = "Kantin / ruang makan",
        correctAnswer = "Kantin / ruang makan",
        audioToSpeak = "食堂",
        pictureOptions = listOf(
            PictureOption("u70_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u70_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u70_s4_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u70_s4_p1_q3_pc1_opt4", "Kantin / ruang makan", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u70_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s4_p1_m3_1", "厨师", "chúshī", "Koki / juru masak"),
            MatchPairItem("u70_s4_p1_m3_2", "工人", "gōngrén", "Pekerja / buruh"),
            MatchPairItem("u70_s4_p1_m3_3", "食堂", "shítáng", "Kantin / ruang makan")
        )
    ),

    Exercise(
        id = "u70_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Koki / juru masak",
        sentenceWithBlank = "厨师 (________)",
        targetHanzi = "厨师",
        targetPinyin = "chúshī",
        correctAnswer = "chushi",
        keyboardKeys = listOf("c", "h", "u", "s", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "厨师"
    ),

    Exercise(
        id = "u70_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pekerja / buruh",
        sentenceWithBlank = "工人 (________)",
        targetHanzi = "工人",
        targetPinyin = "gōngrén",
        correctAnswer = "gongren",
        keyboardKeys = listOf("g", "o", "n", "r", "e", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "工人"
    ),

    Exercise(
        id = "u70_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 爸爸 是 厨师。",
        targetPinyin = "Wǒ bàba shì chúshī.",
        targetTranslation = "Ayah saya seorang koki.",
        correctAnswer = "Ayah saya seorang koki.",
        audioToSpeak = "我爸爸是厨师。",
        options = listOf(
            "Ayah saya seorang koki.",
            "Wartawan sedang mewawancarainya.",
            "Akting aktor ini sangat memukau.",
            "Banyak wartawan datang meliput acara ini."
        )
    ),

    Exercise(
        id = "u70_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 去 食堂 吃饭。",
        targetPinyin = "Wǒmen qù shítáng chīfàn.",
        targetTranslation = "Kita pergi makan ke kantin.",
        correctAnswer = "Kita pergi makan ke kantin.",
        illustrationRes = 0,
        audioToSpeak = "我们去食堂吃饭。",
        options = listOf(
            "Kita pergi makan ke kantin.",
            "Makanan di kantin sekolah sangat enak.",
            "Di toko ada banyak pelanggan.",
            "Apakah kamu anggota member?"
        )
    ),

    Exercise(
        id = "u70_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah saya seorang koki.",
        targetHanzi = "我 爸爸 是 厨师。",
        targetPinyin = "Wǒ bàba shì chúshī.",
        wordChips = listOf("我:Wǒ", "爸爸:bàba", "厨师。:chúshī.", "是:shì"),
        correctAnswer = "我,爸爸,是,厨师。",
        illustrationRes = 0,
        audioToSpeak = "我爸爸是厨师。"
    ),

    Exercise(
        id = "u70_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita pergi makan ke kantin.",
        targetHanzi = "我们 去 食堂 吃饭。",
        targetPinyin = "Wǒmen qù shítáng chīfàn.",
        wordChips = listOf("食堂:shítáng", "我们:Wǒmen", "去:qù", "吃饭。:chīfàn."),
        correctAnswer = "我们,去,食堂,吃饭。",
        audioToSpeak = "我们去食堂吃饭。"
    )
)

val bab70Stage4Part2Exercises = listOf(
    Exercise(
        id = "u70_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工人",
        targetPinyin = "gōngrén",
        targetTranslation = "Pekerja / buruh",
        correctAnswer = "Pekerja / buruh",
        audioToSpeak = "工人",
        pictureOptions = listOf(
            PictureOption("u70_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u70_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u70_s4_p2_opt1_1", "Pekerja / buruh", "", R.drawable.art_work_office, true),
            PictureOption("u70_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u70_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食堂",
        targetPinyin = "shítáng",
        targetTranslation = "Kantin / ruang makan",
        correctAnswer = "Kantin / ruang makan",
        audioToSpeak = "食堂",
        pictureOptions = listOf(
            PictureOption("u70_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u70_s4_p2_opt2_1", "Kantin / ruang makan", "", R.drawable.art_action_eat, true),
            PictureOption("u70_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u70_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u70_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厨师",
        targetPinyin = "chúshī",
        targetTranslation = "Koki / juru masak",
        correctAnswer = "Koki / juru masak",
        audioToSpeak = "厨师",
        pictureOptions = listOf(
            PictureOption("u70_s4_p2_q3_pc1_opt3", "Koki / juru masak", "", R.drawable.art_food_restaurant, true),
            PictureOption("u70_s4_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u70_s4_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u70_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u70_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s4_p2_m3_1", "厨师", "chúshī", "Koki / juru masak"),
            MatchPairItem("u70_s4_p2_m3_2", "工人", "gōngrén", "Pekerja / buruh"),
            MatchPairItem("u70_s4_p2_m3_3", "食堂", "shítáng", "Kantin / ruang makan")
        )
    ),

    Exercise(
        id = "u70_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pekerja / buruh",
        sentenceWithBlank = "工人 (________)",
        targetHanzi = "工人",
        targetPinyin = "gōngrén",
        correctAnswer = "gongren",
        keyboardKeys = listOf("g", "o", "n", "r", "e", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "工人"
    ),

    Exercise(
        id = "u70_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kantin / ruang makan",
        sentenceWithBlank = "食堂 (________)",
        targetHanzi = "食堂",
        targetPinyin = "shítáng",
        correctAnswer = "shitang",
        keyboardKeys = listOf("s", "h", "i", "t", "a", "n", "g", "e", "o", "u", "l", "m"),
        audioToSpeak = "食堂"
    ),

    Exercise(
        id = "u70_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工厂 的 工人 工作 很 辛苦。",
        targetPinyin = "Gōngchǎng de gōngrén gōngzuò hěn xīnkǔ.",
        targetTranslation = "Para pekerja pabrik bekerja sangat keras.",
        correctAnswer = "Para pekerja pabrik bekerja sangat keras.",
        audioToSpeak = "工厂的工人工作很辛苦。",
        options = listOf(
            "Para pekerja pabrik bekerja sangat keras.",
            "Akting aktor ini sangat memukau.",
            "Banyak wartawan datang meliput acara ini.",
            "Ayah saya seorang koki."
        )
    ),

    Exercise(
        id = "u70_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 食堂 的 饭菜 很 好吃。",
        targetPinyin = "Xuéxiào shítáng de fàncài hěn hǎochī.",
        targetTranslation = "Makanan di kantin sekolah sangat enak.",
        correctAnswer = "Makanan di kantin sekolah sangat enak.",
        illustrationRes = 0,
        audioToSpeak = "学校食堂的饭菜很好吃。",
        options = listOf(
            "Makanan di kantin sekolah sangat enak.",
            "Di toko ada banyak pelanggan.",
            "Apakah kamu anggota member?",
            "Pelayanan para staf sangat baik."
        )
    ),

    Exercise(
        id = "u70_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para pekerja pabrik bekerja sangat keras.",
        targetHanzi = "工厂 的 工人 工作 很 辛苦。",
        targetPinyin = "Gōngchǎng de gōngrén gōngzuò hěn xīnkǔ.",
        wordChips = listOf("辛苦。:xīnkǔ.", "工厂:Gōngchǎng", "的:de", "工作:gōngzuò", "工人:gōngrén", "很:hěn"),
        correctAnswer = "工厂,的,工人,工作,很,辛苦。",
        illustrationRes = 0,
        audioToSpeak = "工厂的工人工作很辛苦。"
    ),

    Exercise(
        id = "u70_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan di kantin sekolah sangat enak.",
        targetHanzi = "学校 食堂 的 饭菜 很 好吃。",
        targetPinyin = "Xuéxiào shítáng de fàncài hěn hǎochī.",
        wordChips = listOf("学校:Xuéxiào", "食堂:shítáng", "很:hěn", "饭菜:fàncài", "好吃。:hǎochī.", "的:de"),
        correctAnswer = "学校,食堂,的,饭菜,很,好吃。",
        audioToSpeak = "学校食堂的饭菜很好吃。"
    )
)
