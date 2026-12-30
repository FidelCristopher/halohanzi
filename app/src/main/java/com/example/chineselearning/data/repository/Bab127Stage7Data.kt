package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab127Stage7Part1Exercises = listOf(
    Exercise(
        id = "u127_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个故事很动人。",
        targetPinyin = "Zhègè gùshi hěn dòngrén.",
        targetTranslation = "Cerita ini sangat menyentuh hati.",
        dialogueSpeakerText = "年轻人是重要群体。",
        dialogueSpeakerPinyin = "Niánqīngrén shì zhòngyào qúntǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhègè", "动人。:dòngrén.", "很:hěn", "故事:gùshi"),
        correctAnswer = "这个,故事,很,动人。",
        audioToSpeak = "这个故事很动人。"
    ),
    Exercise(
        id = "u127_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "年轻人是重要群体。",
        targetPinyin = "Niánqīngrén shì zhòngyào qúntǐ.",
        targetTranslation = "Anak muda adalah kelompok yang penting.",
        dialogueSpeakerText = "这个故事很动人。",
        dialogueSpeakerPinyin = "Zhègè gùshi hěn dòngrén.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "群体。:qúntǐ.", "重要:zhòngyào", "年轻人:Niánqīngrén"),
        correctAnswer = "年轻人,是,重要,群体。",
        audioToSpeak = "年轻人是重要群体。"
    ),
    Exercise(
        id = "u127_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个故事很动人。",
        targetPinyin = "Zhègè gùshi hěn dòngrén.",
        targetTranslation = "Cerita ini sangat menyentuh hati.",
        sentenceWithBlank = "____ 故事 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhègè", "动人。:dòngrén.", "很:hěn", "故事:gùshi"),
        correctAnswer = "这个,动人。",
        audioToSpeak = "这个故事很动人。"
    ),
    Exercise(
        id = "u127_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "年轻人是重要群体。",
        targetPinyin = "Niánqīngrén shì zhòngyào qúntǐ.",
        targetTranslation = "Anak muda adalah kelompok yang penting.",
        sentenceWithBlank = "____ 是 重要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("年轻人:Niánqīngrén", "群体。:qúntǐ.", "是:shì", "重要:zhòngyào"),
        correctAnswer = "年轻人,群体。",
        audioToSpeak = "年轻人是重要群体。"
    ),
    Exercise(
        id = "u127_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "群体",
        targetPinyin = "qúntǐ",
        targetTranslation = "kelompok, komunitas",
        correctAnswer = "kelompok, komunitas",
        audioToSpeak = "群体",
        pictureOptions = listOf(
            PictureOption("u127_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u127_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u127_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u127_s7_p1_opt1_1", "kelompok, komunitas", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u127_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动人",
        targetPinyin = "dòngrén",
        targetTranslation = "menyentuh hati",
        correctAnswer = "menyentuh hati",
        audioToSpeak = "动人",
        pictureOptions = listOf(
            PictureOption("u127_s7_p1_opt2_1", "menyentuh hati", "", R.drawable.art_nature_bird, true),
            PictureOption("u127_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u127_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u127_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u127_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s7_p1_m3_1", "群体", "qúntǐ", "kelompok, komunitas"),
            MatchPairItem("u127_s7_p1_m3_2", "动人", "dòngrén", "menyentuh hati")
        )
    ),

    Exercise(
        id = "u127_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelompok, komunitas",
        sentenceWithBlank = "群体 (________)",
        targetHanzi = "群体",
        targetPinyin = "qúntǐ",
        correctAnswer = "qunti",
        keyboardKeys = listOf("q", "u", "n", "t", "i", "a", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "群体"
    ),

    Exercise(
        id = "u127_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyentuh hati",
        sentenceWithBlank = "动人 (________)",
        targetHanzi = "动人",
        targetPinyin = "dòngrén",
        correctAnswer = "dongren",
        keyboardKeys = listOf("d", "o", "n", "g", "r", "e", "a", "i", "u", "h", "s", "t"),
        audioToSpeak = "动人"
    ),

    Exercise(
        id = "u127_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 故事 很 动人。",
        targetPinyin = "Zhègè gùshi hěn dòngrén.",
        targetTranslation = "Cerita ini sangat menyentuh hati.",
        correctAnswer = "Cerita ini sangat menyentuh hati.",
        audioToSpeak = "这个故事很动人。",
        options = listOf(
            "Cerita ini sangat menyentuh hati.",
            "Adik laki-laki meraih juara pertama di lomba lompat jauh.",
            "Tolong geser kursinya sebentar.",
            "Mereka sedang syuting film."
        )
    ),

    Exercise(
        id = "u127_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "年轻人 是 重要 群体。",
        targetPinyin = "Niánqīngrén shì zhòngyào qúntǐ.",
        targetTranslation = "Anak muda adalah kelompok yang penting.",
        correctAnswer = "Anak muda adalah kelompok yang penting.",
        illustrationRes = 0,
        audioToSpeak = "年轻人是重要群体。",
        options = listOf(
            "Anak muda adalah kelompok yang penting.",
            "Kita harus berinisiatif menyapa tetangga.",
            "Cerita ini sangat menyentuh hati.",
            "Suara nyanyiannya sangat menyentuh, semua orang suka."
        )
    ),

    Exercise(
        id = "u127_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cerita ini sangat menyentuh hati.",
        targetHanzi = "这个 故事 很 动人。",
        targetPinyin = "Zhègè gùshi hěn dòngrén.",
        wordChips = listOf("这个:Zhègè", "动人。:dòngrén.", "很:hěn", "故事:gùshi"),
        correctAnswer = "这个,故事,很,动人。",
        illustrationRes = 0,
        audioToSpeak = "这个故事很动人。"
    ),

    Exercise(
        id = "u127_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak muda adalah kelompok yang penting.",
        targetHanzi = "年轻人 是 重要 群体。",
        targetPinyin = "Niánqīngrén shì zhòngyào qúntǐ.",
        wordChips = listOf("是:shì", "群体。:qúntǐ.", "重要:zhòngyào", "年轻人:Niánqīngrén"),
        correctAnswer = "年轻人,是,重要,群体。",
        audioToSpeak = "年轻人是重要群体。"
    )
)

val bab127Stage7Part2Exercises = listOf(
    Exercise(
        id = "u127_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动人",
        targetPinyin = "dòngrén",
        targetTranslation = "menyentuh hati",
        correctAnswer = "menyentuh hati",
        audioToSpeak = "动人",
        pictureOptions = listOf(
            PictureOption("u127_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u127_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u127_s7_p2_opt1_1", "menyentuh hati", "", R.drawable.art_nature_bird, true),
            PictureOption("u127_s7_p2_opt1_4", "burung", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u127_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "群体",
        targetPinyin = "qúntǐ",
        targetTranslation = "kelompok, komunitas",
        correctAnswer = "kelompok, komunitas",
        audioToSpeak = "群体",
        pictureOptions = listOf(
            PictureOption("u127_s7_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u127_s7_p2_q2_pc1_opt2", "kelompok, komunitas", "", R.drawable.art_med_healthy, true),
            PictureOption("u127_s7_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u127_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u127_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s7_p2_m2_1", "群体", "qúntǐ", "kelompok, komunitas"),
            MatchPairItem("u127_s7_p2_m2_2", "动人", "dòngrén", "menyentuh hati")
        )
    ),

    Exercise(
        id = "u127_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyentuh hati",
        sentenceWithBlank = "动人 (________)",
        targetHanzi = "动人",
        targetPinyin = "dòngrén",
        correctAnswer = "dongren",
        keyboardKeys = listOf("d", "o", "n", "g", "r", "e", "a", "i", "u", "h", "s", "t"),
        audioToSpeak = "动人"
    ),

    Exercise(
        id = "u127_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她的歌声 非常 动人， 大家 都很 喜欢。",
        targetPinyin = "Tādegēshēng fēicháng dòngrén, dàjiā dōuhěn xǐhuan.",
        targetTranslation = "Suara nyanyiannya sangat menyentuh, semua orang suka.",
        correctAnswer = "Suara nyanyiannya sangat menyentuh, semua orang suka.",
        audioToSpeak = "她的歌声非常动人，大家都很喜欢。",
        options = listOf(
            "Suara nyanyiannya sangat menyentuh, semua orang suka.",
            "Tolong geser kursinya sebentar.",
            "Mereka sedang syuting film.",
            "Lemari ini terlalu berat, tidak bisa dipindahkan."
        )
    ),

    Exercise(
        id = "u127_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 多 关心 老年 群体。",
        targetPinyin = "Wǒmen yào duō guānxīn lǎonián qúntǐ.",
        targetTranslation = "Kita harus lebih peduli pada kelompok lansia.",
        correctAnswer = "Kita harus lebih peduli pada kelompok lansia.",
        illustrationRes = 0,
        audioToSpeak = "我们要多关心老年群体。",
        options = listOf(
            "Kita harus lebih peduli pada kelompok lansia.",
            "Cerita ini sangat menyentuh hati.",
            "Anak muda adalah kelompok yang penting.",
            "Suara nyanyiannya sangat menyentuh, semua orang suka."
        )
    ),

    Exercise(
        id = "u127_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suara nyanyiannya sangat menyentuh, semua orang suka.",
        targetHanzi = "她的歌声 非常 动人， 大家 都很 喜欢。",
        targetPinyin = "Tādegēshēng fēicháng dòngrén, dàjiā dōuhěn xǐhuan.",
        wordChips = listOf("她的歌声:Tādegēshēng", "喜欢。:xǐhuan.", "非常:fēicháng", "动人，:dòngrén,", "大家:dàjiā", "都很:dōuhěn"),
        correctAnswer = "她的歌声,非常,动人，,大家,都很,喜欢。",
        illustrationRes = 0,
        audioToSpeak = "她的歌声非常动人，大家都很喜欢。"
    ),

    Exercise(
        id = "u127_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus lebih peduli pada kelompok lansia.",
        targetHanzi = "我们 要 多 关心 老年 群体。",
        targetPinyin = "Wǒmen yào duō guānxīn lǎonián qúntǐ.",
        wordChips = listOf("多:duō", "群体。:qúntǐ.", "要:yào", "我们:Wǒmen", "关心:guānxīn", "老年:lǎonián"),
        correctAnswer = "我们,要,多,关心,老年,群体。",
        audioToSpeak = "我们要多关心老年群体。"
    )
)
