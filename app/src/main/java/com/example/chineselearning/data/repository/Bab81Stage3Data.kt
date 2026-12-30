package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage3Part1Exercises = listOf(
    Exercise(
        id = "u81_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们正在过安检。",
        targetPinyin = "Wǒmen zhèngzài guò ānjiǎn.",
        targetTranslation = "Kami sedang melewati pemeriksaan keamanan.",
        dialogueSpeakerText = "现在开始登机了。",
        dialogueSpeakerPinyin = "Xiànzài kāishǐ dēngjī le.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "安检。:ānjiǎn.", "过:guò", "正在:zhèngzài"),
        correctAnswer = "我们,正在,过,安检。",
        audioToSpeak = "我们正在过安检。"
    ),
    Exercise(
        id = "u81_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在开始登机了。",
        targetPinyin = "Xiànzài kāishǐ dēngjī le.",
        targetTranslation = "Sekarang mulai naik pesawat.",
        dialogueSpeakerText = "我们正在过安检。",
        dialogueSpeakerPinyin = "Wǒmen zhèngzài guò ānjiǎn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("现在:Xiànzài", "了。:le.", "登机:dēngjī", "开始:kāishǐ"),
        correctAnswer = "现在,开始,登机,了。",
        audioToSpeak = "现在开始登机了。"
    ),
    Exercise(
        id = "u81_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们正在过安检。",
        targetPinyin = "Wǒmen zhèngzài guò ānjiǎn.",
        targetTranslation = "Kami sedang melewati pemeriksaan keamanan.",
        sentenceWithBlank = "____ 正在 过 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "安检。:ānjiǎn.", "过:guò", "正在:zhèngzài"),
        correctAnswer = "我们,安检。",
        audioToSpeak = "我们正在过安检。"
    ),
    Exercise(
        id = "u81_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在开始登机了。",
        targetPinyin = "Xiànzài kāishǐ dēngjī le.",
        targetTranslation = "Sekarang mulai naik pesawat.",
        sentenceWithBlank = "____ 开始 登机 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "了。:le.", "登机:dēngjī", "开始:kāishǐ"),
        correctAnswer = "现在,了。",
        audioToSpeak = "现在开始登机了。"
    ),
    Exercise(
        id = "u81_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安检",
        targetPinyin = "ānjiǎn",
        targetTranslation = "Pemeriksaan keamanan",
        correctAnswer = "Pemeriksaan keamanan",
        audioToSpeak = "安检",
        pictureOptions = listOf(
            PictureOption("u81_s3_p1_opt1_1", "Pemeriksaan keamanan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u81_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u81_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u81_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u81_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登机",
        targetPinyin = "dēngjī",
        targetTranslation = "Naik pesawat",
        correctAnswer = "Naik pesawat",
        audioToSpeak = "登机",
        pictureOptions = listOf(
            PictureOption("u81_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u81_s3_p1_opt2_1", "Naik pesawat", "", R.drawable.art_tour_airport, true),
            PictureOption("u81_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u81_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u81_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "座位",
        targetPinyin = "zuòwèi",
        targetTranslation = "Kursi / tempat duduk",
        correctAnswer = "Kursi / tempat duduk",
        audioToSpeak = "座位",
        pictureOptions = listOf(
            PictureOption("u81_s3_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u81_s3_p1_q3_pc1_opt1", "Kursi / tempat duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u81_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_food_cake, false),
            PictureOption("u81_s3_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u81_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s3_p1_m3_1", "安检", "ānjiǎn", "Pemeriksaan keamanan"),
            MatchPairItem("u81_s3_p1_m3_2", "登机", "dēngjī", "Naik pesawat"),
            MatchPairItem("u81_s3_p1_m3_3", "座位", "zuòwèi", "Kursi / tempat duduk")
        )
    ),

    Exercise(
        id = "u81_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemeriksaan keamanan",
        sentenceWithBlank = "安检 (________)",
        targetHanzi = "安检",
        targetPinyin = "ānjiǎn",
        correctAnswer = "anjian",
        keyboardKeys = listOf("a", "n", "j", "i", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "安检"
    ),

    Exercise(
        id = "u81_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naik pesawat",
        sentenceWithBlank = "登机 (________)",
        targetHanzi = "登机",
        targetPinyin = "dēngjī",
        correctAnswer = "dengji",
        keyboardKeys = listOf("d", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "登机"
    ),

    Exercise(
        id = "u81_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 正在 过 安检。",
        targetPinyin = "Wǒmen zhèngzài guò ānjiǎn.",
        targetTranslation = "Kami sedang melewati pemeriksaan keamanan.",
        correctAnswer = "Kami sedang melewati pemeriksaan keamanan.",
        audioToSpeak = "我们正在过安检。",
        options = listOf(
            "Kami sedang melewati pemeriksaan keamanan.",
            "Pelancong yang naik kereta hari ini sangat banyak.",
            "Sekarang mulai naik pesawat.",
            "Permisi, di mana kursi saya?"
        )
    ),

    Exercise(
        id = "u81_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 开始 登机 了。",
        targetPinyin = "Xiànzài kāishǐ dēngjī le.",
        targetTranslation = "Sekarang mulai naik pesawat.",
        correctAnswer = "Sekarang mulai naik pesawat.",
        illustrationRes = 0,
        audioToSpeak = "现在开始登机了。",
        options = listOf(
            "Sekarang mulai naik pesawat.",
            "Pesawat sudah mendarat.",
            "Saya perlu transit pesawat di Hong Kong.",
            "Permisi, penerbangan ini lepas landas jam berapa?"
        )
    ),

    Exercise(
        id = "u81_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang melewati pemeriksaan keamanan.",
        targetHanzi = "我们 正在 过 安检。",
        targetPinyin = "Wǒmen zhèngzài guò ānjiǎn.",
        wordChips = listOf("我们:Wǒmen", "安检。:ānjiǎn.", "过:guò", "正在:zhèngzài"),
        correctAnswer = "我们,正在,过,安检。",
        illustrationRes = 0,
        audioToSpeak = "我们正在过安检。"
    ),

    Exercise(
        id = "u81_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang mulai naik pesawat.",
        targetHanzi = "现在 开始 登机 了。",
        targetPinyin = "Xiànzài kāishǐ dēngjī le.",
        wordChips = listOf("现在:Xiànzài", "了。:le.", "登机:dēngjī", "开始:kāishǐ"),
        correctAnswer = "现在,开始,登机,了。",
        audioToSpeak = "现在开始登机了。"
    )
)

val bab81Stage3Part2Exercises = listOf(
    Exercise(
        id = "u81_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登机",
        targetPinyin = "dēngjī",
        targetTranslation = "Naik pesawat",
        correctAnswer = "Naik pesawat",
        audioToSpeak = "登机",
        pictureOptions = listOf(
            PictureOption("u81_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u81_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u81_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u81_s3_p2_opt1_1", "Naik pesawat", "", R.drawable.art_tour_airport, true)
        )
    ),

    Exercise(
        id = "u81_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "座位",
        targetPinyin = "zuòwèi",
        targetTranslation = "Kursi / tempat duduk",
        correctAnswer = "Kursi / tempat duduk",
        audioToSpeak = "座位",
        pictureOptions = listOf(
            PictureOption("u81_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u81_s3_p2_opt2_1", "Kursi / tempat duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u81_s3_p2_opt2_4", "kursi", "", R.drawable.art_food_cake, false),
            PictureOption("u81_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u81_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安检",
        targetPinyin = "ānjiǎn",
        targetTranslation = "Pemeriksaan keamanan",
        correctAnswer = "Pemeriksaan keamanan",
        audioToSpeak = "安检",
        pictureOptions = listOf(
            PictureOption("u81_s3_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u81_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u81_s3_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u81_s3_p2_q3_pc1_opt4", "Pemeriksaan keamanan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u81_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s3_p2_m3_1", "安检", "ānjiǎn", "Pemeriksaan keamanan"),
            MatchPairItem("u81_s3_p2_m3_2", "登机", "dēngjī", "Naik pesawat"),
            MatchPairItem("u81_s3_p2_m3_3", "座位", "zuòwèi", "Kursi / tempat duduk")
        )
    ),

    Exercise(
        id = "u81_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naik pesawat",
        sentenceWithBlank = "登机 (________)",
        targetHanzi = "登机",
        targetPinyin = "dēngjī",
        correctAnswer = "dengji",
        keyboardKeys = listOf("d", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "登机"
    ),

    Exercise(
        id = "u81_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kursi / tempat duduk",
        sentenceWithBlank = "座位 (________)",
        targetHanzi = "座位",
        targetPinyin = "zuòwèi",
        correctAnswer = "zuowei",
        keyboardKeys = listOf("z", "u", "o", "w", "e", "i", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "座位"
    ),

    Exercise(
        id = "u81_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 我的 座位 在 哪儿？",
        targetPinyin = "Qǐngwèn wǒde zuòwèi zài nǎr?",
        targetTranslation = "Permisi, di mana kursi saya?",
        correctAnswer = "Permisi, di mana kursi saya?",
        audioToSpeak = "请问我的座位在哪儿？",
        options = listOf(
            "Permisi, di mana kursi saya?",
            "Kami sedang melewati pemeriksaan keamanan.",
            "Sekarang mulai naik pesawat.",
            "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat."
        )
    ),

    Exercise(
        id = "u81_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过完 安检 后 我们 去 登机。",
        targetPinyin = "Guòwán ānjiǎn hòu wǒmen qù dēngjī.",
        targetTranslation = "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat.",
        correctAnswer = "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat.",
        illustrationRes = 0,
        audioToSpeak = "过完安检后我们去登机。",
        options = listOf(
            "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat.",
            "Saya perlu transit pesawat di Hong Kong.",
            "Permisi, penerbangan ini lepas landas jam berapa?",
            "Penerbangan kita akan mendarat sepuluh menit lagi."
        )
    ),

    Exercise(
        id = "u81_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, di mana kursi saya?",
        targetHanzi = "请问 我的 座位 在 哪儿？",
        targetPinyin = "Qǐngwèn wǒde zuòwèi zài nǎr?",
        wordChips = listOf("我的:wǒde", "哪儿？:nǎr?", "在:zài", "请问:Qǐngwèn", "座位:zuòwèi"),
        correctAnswer = "请问,我的,座位,在,哪儿？",
        illustrationRes = 0,
        audioToSpeak = "请问我的座位在哪儿？"
    ),

    Exercise(
        id = "u81_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat.",
        targetHanzi = "过完 安检 后 我们 去 登机。",
        targetPinyin = "Guòwán ānjiǎn hòu wǒmen qù dēngjī.",
        wordChips = listOf("安检:ānjiǎn", "过完:Guòwán", "我们:wǒmen", "后:hòu", "去:qù", "登机。:dēngjī."),
        correctAnswer = "过完,安检,后,我们,去,登机。",
        audioToSpeak = "过完安检后我们去登机。"
    )
)
