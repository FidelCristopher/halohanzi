package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab78Stage5Part1Exercises = listOf(
    Exercise(
        id = "u78_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们到了目的地。",
        targetPinyin = "Wǒmen dàole mùdìdì.",
        targetTranslation = "Kami sudah tiba di tujuan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("目的地。:mùdìdì.", "到了:dàole", "我们:Wǒmen"),
        correctAnswer = "我们,到了,目的地。",
        audioToSpeak = "我们到了目的地。"
    ),
    Exercise(
        id = "u78_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道题很简单。",
        targetPinyin = "Zhè dào tí hěn jiǎndān.",
        targetTranslation = "Soal ini sangat mudah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("题:tí", "这:Zhè", "道:dào", "简单。:jiǎndān.", "很:hěn"),
        correctAnswer = "这,道,题,很,简单。",
        audioToSpeak = "这道题很简单。"
    ),
    Exercise(
        id = "u78_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们到了目的地。",
        targetPinyin = "Wǒmen dàole mùdìdì.",
        targetTranslation = "Kami sudah tiba di tujuan.",
        sentenceWithBlank = "____ 到了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "目的地。:mùdìdì.", "到了:dàole", "题:tí"),
        correctAnswer = "我们,目的地。",
        audioToSpeak = "我们到了目的地。"
    ),
    Exercise(
        id = "u78_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道题很简单。",
        targetPinyin = "Zhè dào tí hěn jiǎndān.",
        targetTranslation = "Soal ini sangat mudah.",
        sentenceWithBlank = "____ 道 题 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "简单。:jiǎndān.", "题:tí", "道:dào"),
        correctAnswer = "这,简单。",
        audioToSpeak = "这道题很简单。"
    ),
    Exercise(
        id = "u78_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出行",
        targetPinyin = "chūxíng",
        targetTranslation = "Bepergian",
        correctAnswer = "Bepergian",
        audioToSpeak = "出行",
        pictureOptions = listOf(
            PictureOption("u78_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u78_s5_p1_opt1_1", "Bepergian", "", R.drawable.art_trans_go, true),
            PictureOption("u78_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u78_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u78_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目的地",
        targetPinyin = "mùdìdì",
        targetTranslation = "Destinasi / tujuan",
        correctAnswer = "Destinasi / tujuan",
        audioToSpeak = "目的地",
        pictureOptions = listOf(
            PictureOption("u78_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u78_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u78_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u78_s5_p1_opt2_1", "Destinasi / tujuan", "", R.drawable.art_target_goal, true)
        )
    ),

    Exercise(
        id = "u78_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道",
        targetPinyin = "dào",
        targetTranslation = "Jalan / cara / satuan soal",
        correctAnswer = "Jalan / cara / satuan soal",
        audioToSpeak = "道",
        pictureOptions = listOf(
            PictureOption("u78_s5_p1_q3_pc1_opt3", "Jalan / cara / satuan soal", "", R.drawable.art_trans_train_station, true),
            PictureOption("u78_s5_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u78_s5_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u78_s5_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u78_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s5_p1_m3_1", "出行", "chūxíng", "Bepergian"),
            MatchPairItem("u78_s5_p1_m3_2", "目的地", "mùdìdì", "Destinasi / tujuan"),
            MatchPairItem("u78_s5_p1_m3_3", "道", "dào", "Jalan / cara / satuan soal")
        )
    ),

    Exercise(
        id = "u78_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bepergian",
        sentenceWithBlank = "出行 (________)",
        targetHanzi = "出行",
        targetPinyin = "chūxíng",
        correctAnswer = "chuxing",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "n", "g", "a", "e", "o", "s", "t"),
        audioToSpeak = "出行"
    ),

    Exercise(
        id = "u78_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Destinasi / tujuan",
        sentenceWithBlank = "目的地 (________)",
        targetHanzi = "目的地",
        targetPinyin = "mùdìdì",
        correctAnswer = "mudidi",
        keyboardKeys = listOf("m", "u", "d", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "目的地"
    ),

    Exercise(
        id = "u78_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 到了 目的地。",
        targetPinyin = "Wǒmen dàole mùdìdì.",
        targetTranslation = "Kami sudah tiba di tujuan.",
        correctAnswer = "Kami sudah tiba di tujuan.",
        audioToSpeak = "我们到了目的地。",
        options = listOf(
            "Kami sudah tiba di tujuan.",
            "Tahun ini baju dengan warna seperti ini sangat populer.",
            "Dia sudah meminta maaf kepada saya.",
            "Guru menunjukkan kesalahan saya."
        )
    ),

    Exercise(
        id = "u78_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 道 题 很 简单。",
        targetPinyin = "Zhè dào tí hěn jiǎndān.",
        targetTranslation = "Soal ini sangat mudah.",
        correctAnswer = "Soal ini sangat mudah.",
        illustrationRes = 0,
        audioToSpeak = "这道题很简单。",
        options = listOf(
            "Soal ini sangat mudah.",
            "Sekarang bepergian naik kereta bawah tanah sangat praktis.",
            "Tujuan perjalanan kita kali ini adalah Beijing.",
            "Kakak laki-laki sedang kuliah S1."
        )
    ),

    Exercise(
        id = "u78_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sudah tiba di tujuan.",
        targetHanzi = "我们 到了 目的地。",
        targetPinyin = "Wǒmen dàole mùdìdì.",
        wordChips = listOf("目的地。:mùdìdì.", "到了:dàole", "我们:Wǒmen"),
        correctAnswer = "我们,到了,目的地。",
        illustrationRes = 0,
        audioToSpeak = "我们到了目的地。"
    ),

    Exercise(
        id = "u78_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal ini sangat mudah.",
        targetHanzi = "这 道 题 很 简单。",
        targetPinyin = "Zhè dào tí hěn jiǎndān.",
        wordChips = listOf("题:tí", "这:Zhè", "道:dào", "简单。:jiǎndān.", "很:hěn"),
        correctAnswer = "这,道,题,很,简单。",
        audioToSpeak = "这道题很简单。"
    )
)

val bab78Stage5Part2Exercises = listOf(
    Exercise(
        id = "u78_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目的地",
        targetPinyin = "mùdìdì",
        targetTranslation = "Destinasi / tujuan",
        correctAnswer = "Destinasi / tujuan",
        audioToSpeak = "目的地",
        pictureOptions = listOf(
            PictureOption("u78_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u78_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u78_s5_p2_opt1_1", "Destinasi / tujuan", "", R.drawable.art_target_goal, true),
            PictureOption("u78_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u78_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道",
        targetPinyin = "dào",
        targetTranslation = "Jalan / cara / satuan soal",
        correctAnswer = "Jalan / cara / satuan soal",
        audioToSpeak = "道",
        pictureOptions = listOf(
            PictureOption("u78_s5_p2_opt2_1", "Jalan / cara / satuan soal", "", R.drawable.art_trans_train_station, true),
            PictureOption("u78_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u78_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u78_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u78_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出行",
        targetPinyin = "chūxíng",
        targetTranslation = "Bepergian",
        correctAnswer = "Bepergian",
        audioToSpeak = "出行",
        pictureOptions = listOf(
            PictureOption("u78_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u78_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u78_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u78_s5_p2_q3_pc1_opt2", "Bepergian", "", R.drawable.art_trans_go, true)
        )
    ),
    Exercise(
        id = "u78_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s5_p2_m3_1", "出行", "chūxíng", "Bepergian"),
            MatchPairItem("u78_s5_p2_m3_2", "目的地", "mùdìdì", "Destinasi / tujuan"),
            MatchPairItem("u78_s5_p2_m3_3", "道", "dào", "Jalan / cara / satuan soal")
        )
    ),

    Exercise(
        id = "u78_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Destinasi / tujuan",
        sentenceWithBlank = "目的地 (________)",
        targetHanzi = "目的地",
        targetPinyin = "mùdìdì",
        correctAnswer = "mudidi",
        keyboardKeys = listOf("m", "u", "d", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "目的地"
    ),

    Exercise(
        id = "u78_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jalan / cara / satuan soal",
        sentenceWithBlank = "道 (________)",
        targetHanzi = "道",
        targetPinyin = "dào",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "道"
    ),

    Exercise(
        id = "u78_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 坐 地铁 出行 很 方便。",
        targetPinyin = "Xiànzài zuò dìtiě chūxíng hěn fāngbiàn.",
        targetTranslation = "Sekarang bepergian naik kereta bawah tanah sangat praktis.",
        correctAnswer = "Sekarang bepergian naik kereta bawah tanah sangat praktis.",
        audioToSpeak = "现在坐地铁出行很方便。",
        options = listOf(
            "Sekarang bepergian naik kereta bawah tanah sangat praktis.",
            "Dia sudah meminta maaf kepada saya.",
            "Guru menunjukkan kesalahan saya.",
            "Tamu sangat tidak puas dengan hasil ini."
        )
    ),

    Exercise(
        id = "u78_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 这次 旅行 目的地 是 北京。",
        targetPinyin = "Wǒmen zhècì lǚxíng mùdìdì shì Běijīng.",
        targetTranslation = "Tujuan perjalanan kita kali ini adalah Beijing.",
        correctAnswer = "Tujuan perjalanan kita kali ini adalah Beijing.",
        illustrationRes = 0,
        audioToSpeak = "我们这次旅行目的地是北京。",
        options = listOf(
            "Tujuan perjalanan kita kali ini adalah Beijing.",
            "Sekarang bepergian naik kereta bawah tanah sangat praktis.",
            "Kakak laki-laki sedang kuliah S1.",
            "Siapa pria itu?"
        )
    ),

    Exercise(
        id = "u78_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang bepergian naik kereta bawah tanah sangat praktis.",
        targetHanzi = "现在 坐 地铁 出行 很 方便。",
        targetPinyin = "Xiànzài zuò dìtiě chūxíng hěn fāngbiàn.",
        wordChips = listOf("方便。:fāngbiàn.", "出行:chūxíng", "现在:Xiànzài", "很:hěn", "坐:zuò", "地铁:dìtiě"),
        correctAnswer = "现在,坐,地铁,出行,很,方便。",
        illustrationRes = 0,
        audioToSpeak = "现在坐地铁出行很方便。"
    ),

    Exercise(
        id = "u78_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tujuan perjalanan kita kali ini adalah Beijing.",
        targetHanzi = "我们 这次 旅行 目的地 是 北京。",
        targetPinyin = "Wǒmen zhècì lǚxíng mùdìdì shì Běijīng.",
        wordChips = listOf("我们:Wǒmen", "北京。:Běijīng.", "这次:zhècì", "是:shì", "目的地:mùdìdì", "旅行:lǚxíng"),
        correctAnswer = "我们,这次,旅行,目的地,是,北京。",
        audioToSpeak = "我们这次旅行目的地是北京。"
    )
)
