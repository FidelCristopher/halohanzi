package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage7Part1Exercises = listOf(
    Exercise(
        id = "u166_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在这里迷路了。",
        targetPinyin = "Wǒ zài zhèlǐ mílùle.",
        targetTranslation = "Saya tersesat di sini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:zhèlǐ", "我:Wǒ", "在:zài", "迷路了。:mílùle."),
        correctAnswer = "我,在,这里,迷路了。",
        audioToSpeak = "我在这里迷路了。"
    ),
    Exercise(
        id = "u166_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想单独走走。",
        targetPinyin = "Wǒ xiǎng dāndú zǒuzou.",
        targetTranslation = "Saya ingin jalan-jalan sendirian.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走走。:zǒuzou.", "单独:dāndú", "想:xiǎng", "我:Wǒ"),
        correctAnswer = "我,想,单独,走走。",
        audioToSpeak = "我想单独走走。"
    ),
    Exercise(
        id = "u166_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在这里迷路了。",
        targetPinyin = "Wǒ zài zhèlǐ mílùle.",
        targetTranslation = "Saya tersesat di sini.",
        sentenceWithBlank = "____ 在 这里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "迷路了。:mílùle.", "这里:zhèlǐ", "在:zài"),
        correctAnswer = "我,迷路了。",
        audioToSpeak = "我在这里迷路了。"
    ),
    Exercise(
        id = "u166_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想单独走走。",
        targetPinyin = "Wǒ xiǎng dāndú zǒuzou.",
        targetTranslation = "Saya ingin jalan-jalan sendirian.",
        sentenceWithBlank = "____ 想 单独 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "走走。:zǒuzou.", "单独:dāndú", "想:xiǎng"),
        correctAnswer = "我,走走。",
        audioToSpeak = "我想单独走走。"
    ),
    Exercise(
        id = "u166_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路人",
        targetPinyin = "lùrén",
        targetTranslation = "Pejalan kaki",
        correctAnswer = "Pejalan kaki",
        audioToSpeak = "路人",
        pictureOptions = listOf(
            PictureOption("u166_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u166_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u166_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u166_s7_p1_opt1_1", "Pejalan kaki", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u166_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迷路",
        targetPinyin = "mílù",
        targetTranslation = "Tersesat",
        correctAnswer = "Tersesat",
        audioToSpeak = "迷路",
        pictureOptions = listOf(
            PictureOption("u166_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u166_s7_p1_opt2_1", "Tersesat", "", R.drawable.art_tour_travel, true),
            PictureOption("u166_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u166_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u166_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单独",
        targetPinyin = "dāndú",
        targetTranslation = "Sendirian / terpisah",
        correctAnswer = "Sendirian / terpisah",
        audioToSpeak = "单独",
        pictureOptions = listOf(
            PictureOption("u166_s7_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u166_s7_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u166_s7_p1_q3_pc1_opt4", "Sendirian / terpisah", "", R.drawable.art_person_single, true),
            PictureOption("u166_s7_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u166_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s7_p1_m3_1", "路人", "lùrén", "Pejalan kaki"),
            MatchPairItem("u166_s7_p1_m3_2", "迷路", "mílù", "Tersesat"),
            MatchPairItem("u166_s7_p1_m3_3", "单独", "dāndú", "Sendirian / terpisah")
        )
    ),

    Exercise(
        id = "u166_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pejalan kaki",
        sentenceWithBlank = "路人 (________)",
        targetHanzi = "路人",
        targetPinyin = "lùrén",
        correctAnswer = "luren",
        keyboardKeys = listOf("l", "u", "r", "e", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "路人"
    ),

    Exercise(
        id = "u166_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tersesat",
        sentenceWithBlank = "迷路 (________)",
        targetHanzi = "迷路",
        targetPinyin = "mílù",
        correctAnswer = "milu",
        keyboardKeys = listOf("m", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "迷路"
    ),

    Exercise(
        id = "u166_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 这里 迷路了。",
        targetPinyin = "Wǒ zài zhèlǐ mílùle.",
        targetTranslation = "Saya tersesat di sini.",
        correctAnswer = "Saya tersesat di sini.",
        audioToSpeak = "我在这里迷路了。",
        options = listOf(
            "Saya tersesat di sini.",
            "Malam hari ada banyak orang di alun-alun.",
            "Fasilitas di sini sangat bagus.",
            "Benda ini sangat bau."
        )
    ),

    Exercise(
        id = "u166_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 想 单独 走走。",
        targetPinyin = "Wǒ xiǎng dāndú zǒuzou.",
        targetTranslation = "Saya ingin jalan-jalan sendirian.",
        correctAnswer = "Saya ingin jalan-jalan sendirian.",
        illustrationRes = 0,
        audioToSpeak = "我想单独走走。",
        options = listOf(
            "Saya ingin jalan-jalan sendirian.",
            "Ponsel sekarang digunakan secara sangat luas.",
            "Saya tersesat di sini.",
            "Saya bertanya kepada pejalan kaki di pinggir jalan."
        )
    ),

    Exercise(
        id = "u166_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tersesat di sini.",
        targetHanzi = "我 在 这里 迷路了。",
        targetPinyin = "Wǒ zài zhèlǐ mílùle.",
        wordChips = listOf("这里:zhèlǐ", "我:Wǒ", "在:zài", "迷路了。:mílùle."),
        correctAnswer = "我,在,这里,迷路了。",
        illustrationRes = 0,
        audioToSpeak = "我在这里迷路了。"
    ),

    Exercise(
        id = "u166_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin jalan-jalan sendirian.",
        targetHanzi = "我 想 单独 走走。",
        targetPinyin = "Wǒ xiǎng dāndú zǒuzou.",
        wordChips = listOf("走走。:zǒuzou.", "单独:dāndú", "想:xiǎng", "我:Wǒ"),
        correctAnswer = "我,想,单独,走走。",
        audioToSpeak = "我想单独走走。"
    )
)

val bab166Stage7Part2Exercises = listOf(
    Exercise(
        id = "u166_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迷路",
        targetPinyin = "mílù",
        targetTranslation = "Tersesat",
        correctAnswer = "Tersesat",
        audioToSpeak = "迷路",
        pictureOptions = listOf(
            PictureOption("u166_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u166_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u166_s7_p2_opt1_1", "Tersesat", "", R.drawable.art_tour_travel, true),
            PictureOption("u166_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u166_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单独",
        targetPinyin = "dāndú",
        targetTranslation = "Sendirian / terpisah",
        correctAnswer = "Sendirian / terpisah",
        audioToSpeak = "单独",
        pictureOptions = listOf(
            PictureOption("u166_s7_p2_opt2_1", "Sendirian / terpisah", "", R.drawable.art_person_single, true),
            PictureOption("u166_s7_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u166_s7_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u166_s7_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u166_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路人",
        targetPinyin = "lùrén",
        targetTranslation = "Pejalan kaki",
        correctAnswer = "Pejalan kaki",
        audioToSpeak = "路人",
        pictureOptions = listOf(
            PictureOption("u166_s7_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u166_s7_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u166_s7_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u166_s7_p2_q3_pc1_opt3", "Pejalan kaki", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u166_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s7_p2_m3_1", "路人", "lùrén", "Pejalan kaki"),
            MatchPairItem("u166_s7_p2_m3_2", "迷路", "mílù", "Tersesat"),
            MatchPairItem("u166_s7_p2_m3_3", "单独", "dāndú", "Sendirian / terpisah")
        )
    ),

    Exercise(
        id = "u166_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tersesat",
        sentenceWithBlank = "迷路 (________)",
        targetHanzi = "迷路",
        targetPinyin = "mílù",
        correctAnswer = "milu",
        keyboardKeys = listOf("m", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "迷路"
    ),

    Exercise(
        id = "u166_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sendirian / terpisah",
        sentenceWithBlank = "单独 (________)",
        targetHanzi = "单独",
        targetPinyin = "dāndú",
        correctAnswer = "dandu",
        keyboardKeys = listOf("d", "a", "n", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "单独"
    ),

    Exercise(
        id = "u166_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 问 了 路边 的 路人。",
        targetPinyin = "Wǒ wèn le lùbiān de lùrén.",
        targetTranslation = "Saya bertanya kepada pejalan kaki di pinggir jalan.",
        correctAnswer = "Saya bertanya kepada pejalan kaki di pinggir jalan.",
        audioToSpeak = "我问了路边的路人。",
        options = listOf(
            "Saya bertanya kepada pejalan kaki di pinggir jalan.",
            "Fasilitas di sini sangat bagus.",
            "Benda ini sangat bau.",
            "Kita harus memikirkan sebuah langkah yang baik."
        )
    ),

    Exercise(
        id = "u166_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 单独 去 会 迷路 吗？",
        targetPinyin = "Nǐ dāndú qù huì mílù ma?",
        targetTranslation = "Apakah kamu akan tersesat jika pergi sendirian?",
        correctAnswer = "Apakah kamu akan tersesat jika pergi sendirian?",
        illustrationRes = 0,
        audioToSpeak = "你单独去会迷路吗？",
        options = listOf(
            "Apakah kamu akan tersesat jika pergi sendirian?",
            "Saya tersesat di sini.",
            "Saya ingin jalan-jalan sendirian.",
            "Saya bertanya kepada pejalan kaki di pinggir jalan."
        )
    ),

    Exercise(
        id = "u166_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bertanya kepada pejalan kaki di pinggir jalan.",
        targetHanzi = "我 问 了 路边 的 路人。",
        targetPinyin = "Wǒ wèn le lùbiān de lùrén.",
        wordChips = listOf("了:le", "的:de", "路边:lùbiān", "路人。:lùrén.", "我:Wǒ", "问:wèn"),
        correctAnswer = "我,问,了,路边,的,路人。",
        illustrationRes = 0,
        audioToSpeak = "我问了路边的路人。"
    ),

    Exercise(
        id = "u166_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu akan tersesat jika pergi sendirian?",
        targetHanzi = "你 单独 去 会 迷路 吗？",
        targetPinyin = "Nǐ dāndú qù huì mílù ma?",
        wordChips = listOf("单独:dāndú", "会:huì", "吗？:ma?", "你:Nǐ", "迷路:mílù", "去:qù"),
        correctAnswer = "你,单独,去,会,迷路,吗？",
        audioToSpeak = "你单独去会迷路吗？"
    )
)
