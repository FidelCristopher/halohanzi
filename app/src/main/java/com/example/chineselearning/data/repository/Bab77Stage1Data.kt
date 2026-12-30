package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab77Stage1Part1Exercises = listOf(
    Exercise(
        id = "u77_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问厕所在哪儿？",
        targetPinyin = "Qǐngwèn cèsuǒ zài nǎr?",
        targetTranslation = "Permisi, di mana toilet?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "哪儿？:nǎr?", "厕所:cèsuǒ", "请问:Qǐngwèn"),
        correctAnswer = "请问,厕所,在,哪儿？",
        audioToSpeak = "请问厕所在哪儿？"
    ),
    Exercise(
        id = "u77_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请写下你的地址。",
        targetPinyin = "Qǐng xiěxià nǐde dìzhǐ.",
        targetTranslation = "Tolong tuliskan alamatmu.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你的:nǐde", "写下:xiěxià", "请:Qǐng", "地址。:dìzhǐ."),
        correctAnswer = "请,写下,你的,地址。",
        audioToSpeak = "请写下你的地址。"
    ),
    Exercise(
        id = "u77_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问厕所在哪儿？",
        targetPinyin = "Qǐngwèn cèsuǒ zài nǎr?",
        targetTranslation = "Permisi, di mana toilet?",
        sentenceWithBlank = "____ 厕所 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "哪儿？:nǎr?", "在:zài", "厕所:cèsuǒ"),
        correctAnswer = "请问,哪儿？",
        audioToSpeak = "请问厕所在哪儿？"
    ),
    Exercise(
        id = "u77_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请写下你的地址。",
        targetPinyin = "Qǐng xiěxià nǐde dìzhǐ.",
        targetTranslation = "Tolong tuliskan alamatmu.",
        sentenceWithBlank = "____ 写下 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "地址。:dìzhǐ.", "你的:nǐde", "写下:xiěxià"),
        correctAnswer = "请,地址。",
        audioToSpeak = "请写下你的地址。"
    ),
    Exercise(
        id = "u77_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地址",
        targetPinyin = "dìzhǐ",
        targetTranslation = "Alamat",
        correctAnswer = "Alamat",
        audioToSpeak = "地址",
        pictureOptions = listOf(
            PictureOption("u77_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u77_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s1_p1_opt1_1", "Alamat", "", R.drawable.art_tour_travel, true),
            PictureOption("u77_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u77_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证件",
        targetPinyin = "zhèngjiàn",
        targetTranslation = "Kartu identitas / dokumen",
        correctAnswer = "Kartu identitas / dokumen",
        audioToSpeak = "证件",
        pictureOptions = listOf(
            PictureOption("u77_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u77_s1_p1_opt2_1", "Kartu identitas / dokumen", "", R.drawable.art_edu_notebook, true),
            PictureOption("u77_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u77_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u77_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厕所",
        targetPinyin = "cèsuǒ",
        targetTranslation = "Toilet / kamar kecil",
        correctAnswer = "Toilet / kamar kecil",
        audioToSpeak = "厕所",
        pictureOptions = listOf(
            PictureOption("u77_s1_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u77_s1_p1_q3_pc1_opt2", "Toilet / kamar kecil", "", R.drawable.art_fam_room, true),
            PictureOption("u77_s1_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u77_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u77_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s1_p1_m3_1", "地址", "dìzhǐ", "Alamat"),
            MatchPairItem("u77_s1_p1_m3_2", "证件", "zhèngjiàn", "Kartu identitas / dokumen"),
            MatchPairItem("u77_s1_p1_m3_3", "厕所", "cèsuǒ", "Toilet / kamar kecil")
        )
    ),

    Exercise(
        id = "u77_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alamat",
        sentenceWithBlank = "地址 (________)",
        targetHanzi = "地址",
        targetPinyin = "dìzhǐ",
        correctAnswer = "dizhi",
        keyboardKeys = listOf("d", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "地址"
    ),

    Exercise(
        id = "u77_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kartu identitas / dokumen",
        sentenceWithBlank = "证件 (________)",
        targetHanzi = "证件",
        targetPinyin = "zhèngjiàn",
        correctAnswer = "zhengjian",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "j", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "证件"
    ),

    Exercise(
        id = "u77_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 厕所 在 哪儿？",
        targetPinyin = "Qǐngwèn cèsuǒ zài nǎr?",
        targetTranslation = "Permisi, di mana toilet?",
        correctAnswer = "Permisi, di mana toilet?",
        audioToSpeak = "请问厕所在哪儿？",
        options = listOf(
            "Permisi, di mana toilet?",
            "Saya naik kereta bawah tanah ke kantor.",
            "Di dalam koper sudah dimuat penuh.",
            "Suhu hari ini melebihi tiga puluh derajat."
        )
    ),

    Exercise(
        id = "u77_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 写下 你的 地址。",
        targetPinyin = "Qǐng xiěxià nǐde dìzhǐ.",
        targetTranslation = "Tolong tuliskan alamatmu.",
        correctAnswer = "Tolong tuliskan alamatmu.",
        illustrationRes = 0,
        audioToSpeak = "请写下你的地址。",
        options = listOf(
            "Tolong tuliskan alamatmu.",
            "Suhu hari ini melebihi tiga puluh derajat.",
            "Tas ini bisa memuat banyak barang.",
            "Pertandingan dijeda sementara."
        )
    ),

    Exercise(
        id = "u77_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, di mana toilet?",
        targetHanzi = "请问 厕所 在 哪儿？",
        targetPinyin = "Qǐngwèn cèsuǒ zài nǎr?",
        wordChips = listOf("在:zài", "哪儿？:nǎr?", "厕所:cèsuǒ", "请问:Qǐngwèn"),
        correctAnswer = "请问,厕所,在,哪儿？",
        illustrationRes = 0,
        audioToSpeak = "请问厕所在哪儿？"
    ),

    Exercise(
        id = "u77_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tuliskan alamatmu.",
        targetHanzi = "请 写下 你的 地址。",
        targetPinyin = "Qǐng xiěxià nǐde dìzhǐ.",
        wordChips = listOf("你的:nǐde", "写下:xiěxià", "请:Qǐng", "地址。:dìzhǐ."),
        correctAnswer = "请,写下,你的,地址。",
        audioToSpeak = "请写下你的地址。"
    )
)

val bab77Stage1Part2Exercises = listOf(
    Exercise(
        id = "u77_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证件",
        targetPinyin = "zhèngjiàn",
        targetTranslation = "Kartu identitas / dokumen",
        correctAnswer = "Kartu identitas / dokumen",
        audioToSpeak = "证件",
        pictureOptions = listOf(
            PictureOption("u77_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u77_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u77_s1_p2_opt1_1", "Kartu identitas / dokumen", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u77_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厕所",
        targetPinyin = "cèsuǒ",
        targetTranslation = "Toilet / kamar kecil",
        correctAnswer = "Toilet / kamar kecil",
        audioToSpeak = "厕所",
        pictureOptions = listOf(
            PictureOption("u77_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u77_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u77_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u77_s1_p2_opt2_1", "Toilet / kamar kecil", "", R.drawable.art_fam_room, true)
        )
    ),

    Exercise(
        id = "u77_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地址",
        targetPinyin = "dìzhǐ",
        targetTranslation = "Alamat",
        correctAnswer = "Alamat",
        audioToSpeak = "地址",
        pictureOptions = listOf(
            PictureOption("u77_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s1_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u77_s1_p2_q3_pc1_opt1", "Alamat", "", R.drawable.art_tour_travel, true),
            PictureOption("u77_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u77_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s1_p2_m3_1", "地址", "dìzhǐ", "Alamat"),
            MatchPairItem("u77_s1_p2_m3_2", "证件", "zhèngjiàn", "Kartu identitas / dokumen"),
            MatchPairItem("u77_s1_p2_m3_3", "厕所", "cèsuǒ", "Toilet / kamar kecil")
        )
    ),

    Exercise(
        id = "u77_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kartu identitas / dokumen",
        sentenceWithBlank = "证件 (________)",
        targetHanzi = "证件",
        targetPinyin = "zhèngjiàn",
        correctAnswer = "zhengjian",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "j", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "证件"
    ),

    Exercise(
        id = "u77_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Toilet / kamar kecil",
        sentenceWithBlank = "厕所 (________)",
        targetHanzi = "厕所",
        targetPinyin = "cèsuǒ",
        correctAnswer = "cesuo",
        keyboardKeys = listOf("c", "e", "s", "u", "o", "a", "i", "n", "g", "h", "t", "l"),
        audioToSpeak = "厕所"
    ),

    Exercise(
        id = "u77_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 别 忘了 带 证件。",
        targetPinyin = "Chūmén bié wàngle dài zhèngjiàn.",
        targetTranslation = "Jangan lupa membawa kartu identitas saat keluar rumah.",
        correctAnswer = "Jangan lupa membawa kartu identitas saat keluar rumah.",
        audioToSpeak = "出门别忘了带证件。",
        options = listOf(
            "Jangan lupa membawa kartu identitas saat keluar rumah.",
            "Di dalam koper sudah dimuat penuh.",
            "Suhu hari ini melebihi tiga puluh derajat.",
            "Tas ini bisa memuat banyak barang."
        )
    ),

    Exercise(
        id = "u77_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 知道 他家 的 地址 吗？",
        targetPinyin = "Nǐ zhīdào tājiā de dìzhǐ ma?",
        targetTranslation = "Apakah kamu tahu alamat rumahnya?",
        correctAnswer = "Apakah kamu tahu alamat rumahnya?",
        illustrationRes = 0,
        audioToSpeak = "你知道他家的地址吗？",
        options = listOf(
            "Apakah kamu tahu alamat rumahnya?",
            "Tas ini bisa memuat banyak barang.",
            "Pertandingan dijeda sementara.",
            "Gerakannya sangat cepat."
        )
    ),

    Exercise(
        id = "u77_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan lupa membawa kartu identitas saat keluar rumah.",
        targetHanzi = "出门 别 忘了 带 证件。",
        targetPinyin = "Chūmén bié wàngle dài zhèngjiàn.",
        wordChips = listOf("证件。:zhèngjiàn.", "忘了:wàngle", "别:bié", "出门:Chūmén", "带:dài"),
        correctAnswer = "出门,别,忘了,带,证件。",
        illustrationRes = 0,
        audioToSpeak = "出门别忘了带证件。"
    ),

    Exercise(
        id = "u77_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu tahu alamat rumahnya?",
        targetHanzi = "你 知道 他家 的 地址 吗？",
        targetPinyin = "Nǐ zhīdào tājiā de dìzhǐ ma?",
        wordChips = listOf("你:Nǐ", "地址:dìzhǐ", "他家:tājiā", "知道:zhīdào", "的:de", "吗？:ma?"),
        correctAnswer = "你,知道,他家,的,地址,吗？",
        audioToSpeak = "你知道他家的地址吗？"
    )
)
