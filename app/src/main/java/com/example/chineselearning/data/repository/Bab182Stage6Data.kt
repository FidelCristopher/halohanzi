package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage6Part1Exercises = listOf(
    Exercise(
        id = "u182_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司派他去北京。",
        targetPinyin = "Gōngsī pài tā qù Běijīng.",
        targetTranslation = "Perusahaan mengutusnya pergi ke Beijing.",
        dialogueSpeakerText = "我喜欢这类书。",
        dialogueSpeakerPinyin = "Wǒ xǐhuan zhè lèi shū.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "北京。:Běijīng.", "他:tā", "派:pài", "公司:Gōngsī"),
        correctAnswer = "公司,派,他,去,北京。",
        audioToSpeak = "公司派他去北京。"
    ),
    Exercise(
        id = "u182_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢这类书。",
        targetPinyin = "Wǒ xǐhuan zhè lèi shū.",
        targetTranslation = "Saya suka buku jenis ini.",
        dialogueSpeakerText = "公司派他去北京。",
        dialogueSpeakerPinyin = "Gōngsī pài tā qù Běijīng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "书。:shū.", "类:lèi", "这:zhè"),
        correctAnswer = "我,喜欢,这,类,书。",
        audioToSpeak = "我喜欢这类书。"
    ),
    Exercise(
        id = "u182_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司派他去北京。",
        targetPinyin = "Gōngsī pài tā qù Běijīng.",
        targetTranslation = "Perusahaan mengutusnya pergi ke Beijing.",
        sentenceWithBlank = "____ 派 他 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "北京。:Běijīng.", "去:qù", "他:tā"),
        correctAnswer = "公司,北京。",
        audioToSpeak = "公司派他去北京。"
    ),
    Exercise(
        id = "u182_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢这类书。",
        targetPinyin = "Wǒ xǐhuan zhè lèi shū.",
        targetTranslation = "Saya suka buku jenis ini.",
        sentenceWithBlank = "____ 喜欢 这 类 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "书。:shū.", "喜欢:xǐhuan", "类:lèi"),
        correctAnswer = "我,书。",
        audioToSpeak = "我喜欢这类书。"
    ),
    Exercise(
        id = "u182_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "派",
        targetPinyin = "pài",
        targetTranslation = "mengutus, mengirim; golongan",
        correctAnswer = "mengutus, mengirim; golongan",
        audioToSpeak = "派",
        pictureOptions = listOf(
            PictureOption("u182_s6_p1_opt1_1", "mengutus, mengirim; golongan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u182_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u182_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u182_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u182_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调",
        targetPinyin = "diào",
        targetTranslation = "memindahkan",
        correctAnswer = "memindahkan",
        audioToSpeak = "调",
        pictureOptions = listOf(
            PictureOption("u182_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s6_p1_opt2_1", "memindahkan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u182_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u182_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u182_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类",
        targetPinyin = "lèi",
        targetTranslation = "jenis, kategori",
        correctAnswer = "jenis, kategori",
        audioToSpeak = "类",
        pictureOptions = listOf(
            PictureOption("u182_s6_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u182_s6_p1_q3_pc1_opt3", "jenis, kategori", "", R.drawable.art_work_clipboard, true),
            PictureOption("u182_s6_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u182_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s6_p1_m3_1", "派", "pài", "mengutus, mengirim; golongan"),
            MatchPairItem("u182_s6_p1_m3_2", "调", "diào", "memindahkan"),
            MatchPairItem("u182_s6_p1_m3_3", "类", "lèi", "jenis, kategori")
        )
    ),

    Exercise(
        id = "u182_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengutus, mengirim; golongan",
        sentenceWithBlank = "派 (________)",
        targetHanzi = "派",
        targetPinyin = "pài",
        correctAnswer = "pai",
        keyboardKeys = listOf("p", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "派"
    ),

    Exercise(
        id = "u182_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindahkan",
        sentenceWithBlank = "调 (________)",
        targetHanzi = "调",
        targetPinyin = "diào",
        correctAnswer = "diao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "调"
    ),

    Exercise(
        id = "u182_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 派 他 去 北京。",
        targetPinyin = "Gōngsī pài tā qù Běijīng.",
        targetTranslation = "Perusahaan mengutusnya pergi ke Beijing.",
        correctAnswer = "Perusahaan mengutusnya pergi ke Beijing.",
        audioToSpeak = "公司派他去北京。",
        options = listOf(
            "Perusahaan mengutusnya pergi ke Beijing.",
            "Waktunya sudah mendekati pukul sepuluh.",
            "Jembatan ini menghubungkan dua kota.",
            "Pariwisata mendorong perkembangan daerah setempat."
        )
    ),

    Exercise(
        id = "u182_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 喜欢 这 类 书。",
        targetPinyin = "Wǒ xǐhuan zhè lèi shū.",
        targetTranslation = "Saya suka buku jenis ini.",
        correctAnswer = "Saya suka buku jenis ini.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢这类书。",
        options = listOf(
            "Saya suka buku jenis ini.",
            "Perusahaan mengutusnya pergi ke Beijing.",
            "Ia belakangan ini dipindahkan bekerja ke Shanghai.",
            "Di toko buku ada berbagai jenis majalah."
        )
    ),

    Exercise(
        id = "u182_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan mengutusnya pergi ke Beijing.",
        targetHanzi = "公司 派 他 去 北京。",
        targetPinyin = "Gōngsī pài tā qù Běijīng.",
        wordChips = listOf("去:qù", "北京。:Běijīng.", "他:tā", "派:pài", "公司:Gōngsī"),
        correctAnswer = "公司,派,他,去,北京。",
        illustrationRes = 0,
        audioToSpeak = "公司派他去北京。"
    ),

    Exercise(
        id = "u182_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka buku jenis ini.",
        targetHanzi = "我 喜欢 这 类 书。",
        targetPinyin = "Wǒ xǐhuan zhè lèi shū.",
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "书。:shū.", "类:lèi", "这:zhè"),
        correctAnswer = "我,喜欢,这,类,书。",
        audioToSpeak = "我喜欢这类书。"
    )
)

val bab182Stage6Part2Exercises = listOf(
    Exercise(
        id = "u182_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调",
        targetPinyin = "diào",
        targetTranslation = "memindahkan",
        correctAnswer = "memindahkan",
        audioToSpeak = "调",
        pictureOptions = listOf(
            PictureOption("u182_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u182_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u182_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s6_p2_opt1_1", "memindahkan", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u182_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类",
        targetPinyin = "lèi",
        targetTranslation = "jenis, kategori",
        correctAnswer = "jenis, kategori",
        audioToSpeak = "类",
        pictureOptions = listOf(
            PictureOption("u182_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u182_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u182_s6_p2_opt2_1", "jenis, kategori", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u182_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "派",
        targetPinyin = "pài",
        targetTranslation = "mengutus, mengirim; golongan",
        correctAnswer = "mengutus, mengirim; golongan",
        audioToSpeak = "派",
        pictureOptions = listOf(
            PictureOption("u182_s6_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u182_s6_p2_q3_pc1_opt3", "mengutus, mengirim; golongan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u182_s6_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u182_s6_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u182_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s6_p2_m3_1", "派", "pài", "mengutus, mengirim; golongan"),
            MatchPairItem("u182_s6_p2_m3_2", "调", "diào", "memindahkan"),
            MatchPairItem("u182_s6_p2_m3_3", "类", "lèi", "jenis, kategori")
        )
    ),

    Exercise(
        id = "u182_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindahkan",
        sentenceWithBlank = "调 (________)",
        targetHanzi = "调",
        targetPinyin = "diào",
        correctAnswer = "diao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "调"
    ),

    Exercise(
        id = "u182_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenis, kategori",
        sentenceWithBlank = "类 (________)",
        targetHanzi = "类",
        targetPinyin = "lèi",
        correctAnswer = "lei",
        keyboardKeys = listOf("l", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "类"
    ),

    Exercise(
        id = "u182_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 最近 调 到 上海 工作。",
        targetPinyin = "Tā zuìjìn diào dào Shànghǎi gōngzuò.",
        targetTranslation = "Ia belakangan ini dipindahkan bekerja ke Shanghai.",
        correctAnswer = "Ia belakangan ini dipindahkan bekerja ke Shanghai.",
        audioToSpeak = "他最近调到上海工作。",
        options = listOf(
            "Ia belakangan ini dipindahkan bekerja ke Shanghai.",
            "Jembatan ini menghubungkan dua kota.",
            "Pariwisata mendorong perkembangan daerah setempat.",
            "Tolong simpan tiket ini."
        )
    ),

    Exercise(
        id = "u182_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "书店 里 有 各 类 杂志。",
        targetPinyin = "Shūdiàn lǐ yǒu gè lèi zázhì.",
        targetTranslation = "Di toko buku ada berbagai jenis majalah.",
        correctAnswer = "Di toko buku ada berbagai jenis majalah.",
        illustrationRes = 0,
        audioToSpeak = "书店里有各类杂志。",
        options = listOf(
            "Di toko buku ada berbagai jenis majalah.",
            "Saya suka buku jenis ini.",
            "Ia belakangan ini dipindahkan bekerja ke Shanghai.",
            "Tolong lihat sekilas."
        )
    ),

    Exercise(
        id = "u182_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia belakangan ini dipindahkan bekerja ke Shanghai.",
        targetHanzi = "他 最近 调 到 上海 工作。",
        targetPinyin = "Tā zuìjìn diào dào Shànghǎi gōngzuò.",
        wordChips = listOf("到:dào", "上海:Shànghǎi", "工作。:gōngzuò.", "他:Tā", "调:diào", "最近:zuìjìn"),
        correctAnswer = "他,最近,调,到,上海,工作。",
        illustrationRes = 0,
        audioToSpeak = "他最近调到上海工作。"
    ),

    Exercise(
        id = "u182_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di toko buku ada berbagai jenis majalah.",
        targetHanzi = "书店 里 有 各 类 杂志。",
        targetPinyin = "Shūdiàn lǐ yǒu gè lèi zázhì.",
        wordChips = listOf("各:gè", "类:lèi", "有:yǒu", "书店:Shūdiàn", "里:lǐ", "杂志。:zázhì."),
        correctAnswer = "书店,里,有,各,类,杂志。",
        audioToSpeak = "书店里有各类杂志。"
    )
)
