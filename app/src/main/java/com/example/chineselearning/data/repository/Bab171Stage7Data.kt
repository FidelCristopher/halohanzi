package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage7Part1Exercises = listOf(
    Exercise(
        id = "u171_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气渐渐暖和了。",
        targetPinyin = "Tiānqì jiànjiàn nuǎnhuo le.",
        targetTranslation = "Cuaca perlahan-lahan menjadi hangat.",
        dialogueSpeakerText = "据说明天会下雨。",
        dialogueSpeakerPinyin = "Jùshuō míngtiān huì xiàyǔ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "渐渐:jiànjiàn", "天气:Tiānqì", "暖和:nuǎnhuo"),
        correctAnswer = "天气,渐渐,暖和,了。",
        audioToSpeak = "天气渐渐暖和了。"
    ),
    Exercise(
        id = "u171_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "据说明天会下雨。",
        targetPinyin = "Jùshuō míngtiān huì xiàyǔ.",
        targetTranslation = "Kabarnya besok akan hujan.",
        dialogueSpeakerText = "天气渐渐暖和了。",
        dialogueSpeakerPinyin = "Tiānqì jiànjiàn nuǎnhuo le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("会:huì", "明天:míngtiān", "下雨。:xiàyǔ.", "据说:Jùshuō"),
        correctAnswer = "据说,明天,会,下雨。",
        audioToSpeak = "据说明天会下雨。"
    ),
    Exercise(
        id = "u171_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气渐渐暖和了。",
        targetPinyin = "Tiānqì jiànjiàn nuǎnhuo le.",
        targetTranslation = "Cuaca perlahan-lahan menjadi hangat.",
        sentenceWithBlank = "____ 渐渐 暖和 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "了。:le.", "渐渐:jiànjiàn", "暖和:nuǎnhuo"),
        correctAnswer = "天气,了。",
        audioToSpeak = "天气渐渐暖和了。"
    ),
    Exercise(
        id = "u171_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "据说明天会下雨。",
        targetPinyin = "Jùshuō míngtiān huì xiàyǔ.",
        targetTranslation = "Kabarnya besok akan hujan.",
        sentenceWithBlank = "____ 明天 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("据说:Jùshuō", "下雨。:xiàyǔ.", "会:huì", "明天:míngtiān"),
        correctAnswer = "据说,下雨。",
        audioToSpeak = "据说明天会下雨。"
    ),
    Exercise(
        id = "u171_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "据说",
        targetPinyin = "jùshuō",
        targetTranslation = "Kabarnya / konon",
        correctAnswer = "Kabarnya / konon",
        audioToSpeak = "据说",
        pictureOptions = listOf(
            PictureOption("u171_s7_p1_opt1_1", "Kabarnya / konon", "", R.drawable.art_body_mouth, true),
            PictureOption("u171_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u171_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u171_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渐渐",
        targetPinyin = "jiànjiàn",
        targetTranslation = "Perlahan-lahan / berangsur",
        correctAnswer = "Perlahan-lahan / berangsur",
        audioToSpeak = "渐渐",
        pictureOptions = listOf(
            PictureOption("u171_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u171_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u171_s7_p1_opt2_1", "Perlahan-lahan / berangsur", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u171_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u171_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疯狂",
        targetPinyin = "fēngkuáng",
        targetTranslation = "Gila / heboh",
        correctAnswer = "Gila / heboh",
        audioToSpeak = "疯狂",
        pictureOptions = listOf(
            PictureOption("u171_s7_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u171_s7_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u171_s7_p1_q3_pc1_opt2", "Gila / heboh", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u171_s7_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u171_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s7_p1_m3_1", "据说", "jùshuō", "Kabarnya / konon"),
            MatchPairItem("u171_s7_p1_m3_2", "渐渐", "jiànjiàn", "Perlahan-lahan / berangsur"),
            MatchPairItem("u171_s7_p1_m3_3", "疯狂", "fēngkuáng", "Gila / heboh")
        )
    ),

    Exercise(
        id = "u171_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kabarnya / konon",
        sentenceWithBlank = "据说 (________)",
        targetHanzi = "据说",
        targetPinyin = "jùshuō",
        correctAnswer = "jushuo",
        keyboardKeys = listOf("j", "u", "s", "h", "o", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "据说"
    ),

    Exercise(
        id = "u171_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perlahan-lahan / berangsur",
        sentenceWithBlank = "渐渐 (________)",
        targetHanzi = "渐渐",
        targetPinyin = "jiànjiàn",
        correctAnswer = "jianjian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "渐渐"
    ),

    Exercise(
        id = "u171_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 渐渐 暖和 了。",
        targetPinyin = "Tiānqì jiànjiàn nuǎnhuo le.",
        targetTranslation = "Cuaca perlahan-lahan menjadi hangat.",
        correctAnswer = "Cuaca perlahan-lahan menjadi hangat.",
        audioToSpeak = "天气渐渐暖和了。",
        options = listOf(
            "Cuaca perlahan-lahan menjadi hangat.",
            "Teknologi tinggi membuat hidup kita lebih praktis.",
            "Ini adalah buatan tangan.",
            "Saya ingin belajar keahlian baru."
        )
    ),

    Exercise(
        id = "u171_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "据说 明天 会 下雨。",
        targetPinyin = "Jùshuō míngtiān huì xiàyǔ.",
        targetTranslation = "Kabarnya besok akan hujan.",
        correctAnswer = "Kabarnya besok akan hujan.",
        illustrationRes = 0,
        audioToSpeak = "据说明天会下雨。",
        options = listOf(
            "Kabarnya besok akan hujan.",
            "Silakan masukkan surat ke dalam amplop.",
            "Cuaca perlahan-lahan menjadi hangat.",
            "Semua orang sampai heboh menyukai lagu ini."
        )
    ),

    Exercise(
        id = "u171_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca perlahan-lahan menjadi hangat.",
        targetHanzi = "天气 渐渐 暖和 了。",
        targetPinyin = "Tiānqì jiànjiàn nuǎnhuo le.",
        wordChips = listOf("了。:le.", "渐渐:jiànjiàn", "天气:Tiānqì", "暖和:nuǎnhuo"),
        correctAnswer = "天气,渐渐,暖和,了。",
        illustrationRes = 0,
        audioToSpeak = "天气渐渐暖和了。"
    ),

    Exercise(
        id = "u171_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kabarnya besok akan hujan.",
        targetHanzi = "据说 明天 会 下雨。",
        targetPinyin = "Jùshuō míngtiān huì xiàyǔ.",
        wordChips = listOf("会:huì", "明天:míngtiān", "下雨。:xiàyǔ.", "据说:Jùshuō"),
        correctAnswer = "据说,明天,会,下雨。",
        audioToSpeak = "据说明天会下雨。"
    )
)

val bab171Stage7Part2Exercises = listOf(
    Exercise(
        id = "u171_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渐渐",
        targetPinyin = "jiànjiàn",
        targetTranslation = "Perlahan-lahan / berangsur",
        correctAnswer = "Perlahan-lahan / berangsur",
        audioToSpeak = "渐渐",
        pictureOptions = listOf(
            PictureOption("u171_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u171_s7_p2_opt1_1", "Perlahan-lahan / berangsur", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u171_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u171_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疯狂",
        targetPinyin = "fēngkuáng",
        targetTranslation = "Gila / heboh",
        correctAnswer = "Gila / heboh",
        audioToSpeak = "疯狂",
        pictureOptions = listOf(
            PictureOption("u171_s7_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u171_s7_p2_opt2_1", "Gila / heboh", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u171_s7_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u171_s7_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u171_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "据说",
        targetPinyin = "jùshuō",
        targetTranslation = "Kabarnya / konon",
        correctAnswer = "Kabarnya / konon",
        audioToSpeak = "据说",
        pictureOptions = listOf(
            PictureOption("u171_s7_p2_q3_pc1_opt3", "Kabarnya / konon", "", R.drawable.art_body_mouth, true),
            PictureOption("u171_s7_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s7_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u171_s7_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u171_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s7_p2_m3_1", "据说", "jùshuō", "Kabarnya / konon"),
            MatchPairItem("u171_s7_p2_m3_2", "渐渐", "jiànjiàn", "Perlahan-lahan / berangsur"),
            MatchPairItem("u171_s7_p2_m3_3", "疯狂", "fēngkuáng", "Gila / heboh")
        )
    ),

    Exercise(
        id = "u171_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perlahan-lahan / berangsur",
        sentenceWithBlank = "渐渐 (________)",
        targetHanzi = "渐渐",
        targetPinyin = "jiànjiàn",
        correctAnswer = "jianjian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "渐渐"
    ),

    Exercise(
        id = "u171_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gila / heboh",
        sentenceWithBlank = "疯狂 (________)",
        targetHanzi = "疯狂",
        targetPinyin = "fēngkuáng",
        correctAnswer = "fengkuang",
        keyboardKeys = listOf("f", "e", "n", "g", "k", "u", "a", "i", "o", "h", "s", "t"),
        audioToSpeak = "疯狂"
    ),

    Exercise(
        id = "u171_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 喜欢 这首歌 都 疯狂 了。",
        targetPinyin = "Dàjiā xǐhuan zhèshǒugē dōu fēngkuáng le.",
        targetTranslation = "Semua orang sampai heboh menyukai lagu ini.",
        correctAnswer = "Semua orang sampai heboh menyukai lagu ini.",
        audioToSpeak = "大家喜欢这首歌都疯狂了。",
        options = listOf(
            "Semua orang sampai heboh menyukai lagu ini.",
            "Ini adalah buatan tangan.",
            "Saya ingin belajar keahlian baru.",
            "Pengerjaan gelas ini sangat bagus."
        )
    ),

    Exercise(
        id = "u171_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "据说 那家 饭馆 的 菜 很好吃。",
        targetPinyin = "Jùshuō nàjiā fànguǎn de cài hěnhǎochī.",
        targetTranslation = "Kabarnya masakan di restoran itu sangat enak.",
        correctAnswer = "Kabarnya masakan di restoran itu sangat enak.",
        illustrationRes = 0,
        audioToSpeak = "据说那家饭馆的菜很好吃。",
        options = listOf(
            "Kabarnya masakan di restoran itu sangat enak.",
            "Cuaca perlahan-lahan menjadi hangat.",
            "Kabarnya besok akan hujan.",
            "Semua orang sampai heboh menyukai lagu ini."
        )
    ),

    Exercise(
        id = "u171_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang sampai heboh menyukai lagu ini.",
        targetHanzi = "大家 喜欢 这首歌 都 疯狂 了。",
        targetPinyin = "Dàjiā xǐhuan zhèshǒugē dōu fēngkuáng le.",
        wordChips = listOf("都:dōu", "疯狂:fēngkuáng", "喜欢:xǐhuan", "这首歌:zhèshǒugē", "了。:le.", "大家:Dàjiā"),
        correctAnswer = "大家,喜欢,这首歌,都,疯狂,了。",
        illustrationRes = 0,
        audioToSpeak = "大家喜欢这首歌都疯狂了。"
    ),

    Exercise(
        id = "u171_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kabarnya masakan di restoran itu sangat enak.",
        targetHanzi = "据说 那家 饭馆 的 菜 很好吃。",
        targetPinyin = "Jùshuō nàjiā fànguǎn de cài hěnhǎochī.",
        wordChips = listOf("据说:Jùshuō", "很好吃。:hěnhǎochī.", "菜:cài", "的:de", "那家:nàjiā", "饭馆:fànguǎn"),
        correctAnswer = "据说,那家,饭馆,的,菜,很好吃。",
        audioToSpeak = "据说那家饭馆的菜很好吃。"
    )
)
