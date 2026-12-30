package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage2Part1Exercises = listOf(
    Exercise(
        id = "u81_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我乘飞机去上海。",
        targetPinyin = "Wǒ chéng fēijī qù Shànghǎi.",
        targetTranslation = "Saya naik pesawat pergi ke Shanghai.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("飞机:fēijī", "乘:chéng", "去:qù", "上海。:Shànghǎi.", "我:Wǒ"),
        correctAnswer = "我,乘,飞机,去,上海。",
        audioToSpeak = "我乘飞机去上海。"
    ),
    Exercise(
        id = "u81_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "机场里旅客很多。",
        targetPinyin = "Jīchǎng lǐ lǚkè hěnduō.",
        targetTranslation = "Di dalam bandara ada banyak pelancong.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "旅客:lǚkè", "很多。:hěnduō.", "机场:Jīchǎng"),
        correctAnswer = "机场,里,旅客,很多。",
        audioToSpeak = "机场里旅客很多。"
    ),
    Exercise(
        id = "u81_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我乘飞机去上海。",
        targetPinyin = "Wǒ chéng fēijī qù Shànghǎi.",
        targetTranslation = "Saya naik pesawat pergi ke Shanghai.",
        sentenceWithBlank = "____ 乘 飞机 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "上海。:Shànghǎi.", "飞机:fēijī", "乘:chéng"),
        correctAnswer = "我,上海。",
        audioToSpeak = "我乘飞机去上海。"
    ),
    Exercise(
        id = "u81_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "机场里旅客很多。",
        targetPinyin = "Jīchǎng lǐ lǚkè hěnduō.",
        targetTranslation = "Di dalam bandara ada banyak pelancong.",
        sentenceWithBlank = "____ 里 旅客 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("机场:Jīchǎng", "很多。:hěnduō.", "里:lǐ", "旅客:lǚkè"),
        correctAnswer = "机场,很多。",
        audioToSpeak = "机场里旅客很多。"
    ),
    Exercise(
        id = "u81_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        targetTranslation = "Naik / mengendarai",
        correctAnswer = "Naik / mengendarai",
        audioToSpeak = "乘",
        pictureOptions = listOf(
            PictureOption("u81_s2_p1_opt1_1", "Naik / mengendarai", "", R.drawable.art_med_healthy, true),
            PictureOption("u81_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u81_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u81_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u81_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘客",
        targetPinyin = "chéngkè",
        targetTranslation = "Penumpang",
        correctAnswer = "Penumpang",
        audioToSpeak = "乘客",
        pictureOptions = listOf(
            PictureOption("u81_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u81_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u81_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u81_s2_p1_opt2_1", "Penumpang", "", R.drawable.art_trans_train, true)
        )
    ),

    Exercise(
        id = "u81_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅客",
        targetPinyin = "lǚkè",
        targetTranslation = "Pelancong / penumpang",
        correctAnswer = "Pelancong / penumpang",
        audioToSpeak = "旅客",
        pictureOptions = listOf(
            PictureOption("u81_s2_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u81_s2_p1_q3_pc1_opt3", "Pelancong / penumpang", "", R.drawable.art_tour_travel, true),
            PictureOption("u81_s2_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u81_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u81_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s2_p1_m3_1", "乘", "chéng", "Naik / mengendarai"),
            MatchPairItem("u81_s2_p1_m3_2", "乘客", "chéngkè", "Penumpang"),
            MatchPairItem("u81_s2_p1_m3_3", "旅客", "lǚkè", "Pelancong / penumpang")
        )
    ),

    Exercise(
        id = "u81_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naik / mengendarai",
        sentenceWithBlank = "乘 (________)",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "乘"
    ),

    Exercise(
        id = "u81_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penumpang",
        sentenceWithBlank = "乘客 (________)",
        targetHanzi = "乘客",
        targetPinyin = "chéngkè",
        correctAnswer = "chengke",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "k", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "乘客"
    ),

    Exercise(
        id = "u81_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 乘 飞机 去 上海。",
        targetPinyin = "Wǒ chéng fēijī qù Shànghǎi.",
        targetTranslation = "Saya naik pesawat pergi ke Shanghai.",
        correctAnswer = "Saya naik pesawat pergi ke Shanghai.",
        audioToSpeak = "我乘飞机去上海。",
        options = listOf(
            "Saya naik pesawat pergi ke Shanghai.",
            "Dimohon para penumpang memasang sabuk pengaman.",
            "Pelancong yang naik kereta hari ini sangat banyak.",
            "Kami sedang melewati pemeriksaan keamanan."
        )
    ),

    Exercise(
        id = "u81_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "机场 里 旅客 很多。",
        targetPinyin = "Jīchǎng lǐ lǚkè hěnduō.",
        targetTranslation = "Di dalam bandara ada banyak pelancong.",
        correctAnswer = "Di dalam bandara ada banyak pelancong.",
        illustrationRes = 0,
        audioToSpeak = "机场里旅客很多。",
        options = listOf(
            "Di dalam bandara ada banyak pelancong.",
            "Sekarang mulai naik pesawat.",
            "Permisi, di mana kursi saya?",
            "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat."
        )
    ),

    Exercise(
        id = "u81_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya naik pesawat pergi ke Shanghai.",
        targetHanzi = "我 乘 飞机 去 上海。",
        targetPinyin = "Wǒ chéng fēijī qù Shànghǎi.",
        wordChips = listOf("飞机:fēijī", "乘:chéng", "去:qù", "上海。:Shànghǎi.", "我:Wǒ"),
        correctAnswer = "我,乘,飞机,去,上海。",
        illustrationRes = 0,
        audioToSpeak = "我乘飞机去上海。"
    ),

    Exercise(
        id = "u81_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam bandara ada banyak pelancong.",
        targetHanzi = "机场 里 旅客 很多。",
        targetPinyin = "Jīchǎng lǐ lǚkè hěnduō.",
        wordChips = listOf("里:lǐ", "旅客:lǚkè", "很多。:hěnduō.", "机场:Jīchǎng"),
        correctAnswer = "机场,里,旅客,很多。",
        audioToSpeak = "机场里旅客很多。"
    )
)

val bab81Stage2Part2Exercises = listOf(
    Exercise(
        id = "u81_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘客",
        targetPinyin = "chéngkè",
        targetTranslation = "Penumpang",
        correctAnswer = "Penumpang",
        audioToSpeak = "乘客",
        pictureOptions = listOf(
            PictureOption("u81_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u81_s2_p2_opt1_1", "Penumpang", "", R.drawable.art_trans_train, true),
            PictureOption("u81_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u81_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u81_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅客",
        targetPinyin = "lǚkè",
        targetTranslation = "Pelancong / penumpang",
        correctAnswer = "Pelancong / penumpang",
        audioToSpeak = "旅客",
        pictureOptions = listOf(
            PictureOption("u81_s2_p2_opt2_1", "Pelancong / penumpang", "", R.drawable.art_tour_travel, true),
            PictureOption("u81_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u81_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u81_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u81_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        targetTranslation = "Naik / mengendarai",
        correctAnswer = "Naik / mengendarai",
        audioToSpeak = "乘",
        pictureOptions = listOf(
            PictureOption("u81_s2_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u81_s2_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u81_s2_p2_q3_pc1_opt2", "Naik / mengendarai", "", R.drawable.art_pos_up, true),
            PictureOption("u81_s2_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u81_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s2_p2_m3_1", "乘", "chéng", "Naik / mengendarai"),
            MatchPairItem("u81_s2_p2_m3_2", "乘客", "chéngkè", "Penumpang"),
            MatchPairItem("u81_s2_p2_m3_3", "旅客", "lǚkè", "Pelancong / penumpang")
        )
    ),

    Exercise(
        id = "u81_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penumpang",
        sentenceWithBlank = "乘客 (________)",
        targetHanzi = "乘客",
        targetPinyin = "chéngkè",
        correctAnswer = "chengke",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "k", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "乘客"
    ),

    Exercise(
        id = "u81_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pelancong / penumpang",
        sentenceWithBlank = "旅客 (________)",
        targetHanzi = "旅客",
        targetPinyin = "lǚkè",
        correctAnswer = "luke",
        keyboardKeys = listOf("l", "u", "k", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "旅客"
    ),

    Exercise(
        id = "u81_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 各位 乘客 系好 安全带。",
        targetPinyin = "Qǐng gèwèi chéngkè jìhǎo ānquándài.",
        targetTranslation = "Dimohon para penumpang memasang sabuk pengaman.",
        correctAnswer = "Dimohon para penumpang memasang sabuk pengaman.",
        audioToSpeak = "请各位乘客系好安全带。",
        options = listOf(
            "Dimohon para penumpang memasang sabuk pengaman.",
            "Pelancong yang naik kereta hari ini sangat banyak.",
            "Kami sedang melewati pemeriksaan keamanan.",
            "Sekarang mulai naik pesawat."
        )
    ),

    Exercise(
        id = "u81_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 乘 火车 的 旅客 很多。",
        targetPinyin = "Jīntiān chéng huǒchē de lǚkè hěnduō.",
        targetTranslation = "Pelancong yang naik kereta hari ini sangat banyak.",
        correctAnswer = "Pelancong yang naik kereta hari ini sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "今天乘火车的旅客很多。",
        options = listOf(
            "Pelancong yang naik kereta hari ini sangat banyak.",
            "Permisi, di mana kursi saya?",
            "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat.",
            "Pesawat sudah mendarat."
        )
    ),

    Exercise(
        id = "u81_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dimohon para penumpang memasang sabuk pengaman.",
        targetHanzi = "请 各位 乘客 系好 安全带。",
        targetPinyin = "Qǐng gèwèi chéngkè jìhǎo ānquándài.",
        wordChips = listOf("安全带。:ānquándài.", "乘客:chéngkè", "系好:jìhǎo", "各位:gèwèi", "请:Qǐng"),
        correctAnswer = "请,各位,乘客,系好,安全带。",
        illustrationRes = 0,
        audioToSpeak = "请各位乘客系好安全带。"
    ),

    Exercise(
        id = "u81_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelancong yang naik kereta hari ini sangat banyak.",
        targetHanzi = "今天 乘 火车 的 旅客 很多。",
        targetPinyin = "Jīntiān chéng huǒchē de lǚkè hěnduō.",
        wordChips = listOf("今天:Jīntiān", "旅客:lǚkè", "的:de", "火车:huǒchē", "很多。:hěnduō.", "乘:chéng"),
        correctAnswer = "今天,乘,火车,的,旅客,很多。",
        audioToSpeak = "今天乘火车的旅客很多。"
    )
)
