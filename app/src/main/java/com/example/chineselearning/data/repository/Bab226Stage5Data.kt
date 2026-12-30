package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab226Stage5Part1Exercises = listOf(
    Exercise(
        id = "u226_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "价格最贵的产品未必最适合你",
        targetPinyin = "Jiàgé zuì guì de chǎnpǐn wèibì zuì shìhé nǐ",
        targetTranslation = "Produk termahal belum tentu paling cocok untukmu.",
        dialogueSpeakerText = "既然外面下大雨那就算了改天再去吧",
        dialogueSpeakerPinyin = "Jìrán wàimiàn xià dàyǔ nàjiù suànle gǎitiān zài qù ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("最:zuì", "你:nǐ", "的:de", "最:zuì", "未必:wèibì", "产品:chǎnpǐn", "价格:Jiàgé", "适合:shìhé", "贵:guì"),
        correctAnswer = "价格,最,贵,的,产品,未必,最,适合,你",
        audioToSpeak = "价格最贵的产品未必最适合你"
    ),
    Exercise(
        id = "u226_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "既然外面下大雨那就算了改天再去吧",
        targetPinyin = "Jìrán wàimiàn xià dàyǔ nàjiù suànle gǎitiān zài qù ba",
        targetTranslation = "Karena di luar hujan deras ya sudahlah, pergi lain hari saja.",
        dialogueSpeakerText = "价格最贵的产品未必最适合你",
        dialogueSpeakerPinyin = "Jiàgé zuì guì de chǎnpǐn wèibì zuì shìhé nǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("外面:wàimiàn", "改天:gǎitiān", "下:xià", "吧:ba", "再:zài", "去:qù", "算了:suànle", "大雨:dàyǔ", "既然:Jìrán", "那就:nàjiù"),
        correctAnswer = "既然,外面,下,大雨,那就,算了,改天,再,去,吧",
        audioToSpeak = "既然外面下大雨那就算了改天再去吧"
    ),
    Exercise(
        id = "u226_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "价格最贵的产品未必最适合你",
        targetPinyin = "Jiàgé zuì guì de chǎnpǐn wèibì zuì shìhé nǐ",
        targetTranslation = "Produk termahal belum tentu paling cocok untukmu.",
        sentenceWithBlank = "____ 最 贵 的 产品 未必 最 适合 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("价格:Jiàgé", "你:nǐ", "最:zuì", "的:de"),
        correctAnswer = "价格,你",
        audioToSpeak = "价格最贵的产品未必最适合你"
    ),
    Exercise(
        id = "u226_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "既然外面下大雨那就算了改天再去吧",
        targetPinyin = "Jìrán wàimiàn xià dàyǔ nàjiù suànle gǎitiān zài qù ba",
        targetTranslation = "Karena di luar hujan deras ya sudahlah, pergi lain hari saja.",
        sentenceWithBlank = "____ 外面 下 大雨 那就 算了 改天 再 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("既然:Jìrán", "吧:ba", "外面:wàimiàn", "改天:gǎitiān"),
        correctAnswer = "既然,吧",
        audioToSpeak = "既然外面下大雨那就算了改天再去吧"
    ),
    Exercise(
        id = "u226_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未必",
        targetPinyin = "wèibì",
        targetTranslation = "belum tentu",
        correctAnswer = "belum tentu",
        audioToSpeak = "未必",
        pictureOptions = listOf(
            PictureOption("u226_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u226_s5_p1_opt1_1", "belum tentu", "", R.drawable.art_gram_future, true),
            PictureOption("u226_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u226_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u226_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "算了",
        targetPinyin = "suànle",
        targetTranslation = "sudahlah / lupakan saja",
        correctAnswer = "sudahlah / lupakan saja",
        audioToSpeak = "算了",
        pictureOptions = listOf(
            PictureOption("u226_s5_p1_opt2_1", "sudahlah / lupakan saja", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u226_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u226_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u226_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u226_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "算是",
        targetPinyin = "suànshì",
        targetTranslation = "terhitung / bisa dibilang",
        correctAnswer = "terhitung / bisa dibilang",
        audioToSpeak = "算是",
        pictureOptions = listOf(
            PictureOption("u226_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u226_s5_p1_q3_pc1_opt4", "terhitung / bisa dibilang", "", R.drawable.art_edu_study, true),
            PictureOption("u226_s5_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u226_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u226_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s5_p1_m3_1", "未必", "wèibì", "belum tentu"),
            MatchPairItem("u226_s5_p1_m3_2", "算了", "suànle", "sudahlah / lupakan saja"),
            MatchPairItem("u226_s5_p1_m3_3", "算是", "suànshì", "terhitung / bisa dibilang")
        )
    ),

    Exercise(
        id = "u226_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belum tentu",
        sentenceWithBlank = "未必 (________)",
        targetHanzi = "未必",
        targetPinyin = "wèibì",
        correctAnswer = "weibi",
        keyboardKeys = listOf("w", "e", "i", "b", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "未必"
    ),

    Exercise(
        id = "u226_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudahlah / lupakan saja",
        sentenceWithBlank = "算了 (________)",
        targetHanzi = "算了",
        targetPinyin = "suànle",
        correctAnswer = "suanle",
        keyboardKeys = listOf("s", "u", "a", "n", "l", "e", "i", "o", "g", "h", "t", "m"),
        audioToSpeak = "算了"
    ),

    Exercise(
        id = "u226_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "价格 最 贵 的 产品 未必 最 适合 你",
        targetPinyin = "Jiàgé zuì guì de chǎnpǐn wèibì zuì shìhé nǐ",
        targetTranslation = "Produk termahal belum tentu paling cocok untukmu.",
        correctAnswer = "Produk termahal belum tentu paling cocok untukmu.",
        audioToSpeak = "价格最贵的产品未必最适合你",
        options = listOf(
            "Produk termahal belum tentu paling cocok untukmu.",
            "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik.",
            "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
            "Karena cuaca jadwal keberangkatan pesawat belum diumumkan."
        )
    ),

    Exercise(
        id = "u226_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "既然 外面 下 大雨 那就 算了 改天 再 去 吧",
        targetPinyin = "Jìrán wàimiàn xià dàyǔ nàjiù suànle gǎitiān zài qù ba",
        targetTranslation = "Karena di luar hujan deras ya sudahlah, pergi lain hari saja.",
        correctAnswer = "Karena di luar hujan deras ya sudahlah, pergi lain hari saja.",
        illustrationRes = 0,
        audioToSpeak = "既然外面下大雨那就算了改天再去吧",
        options = listOf(
            "Karena di luar hujan deras ya sudahlah, pergi lain hari saja.",
            "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap.",
            "Nilai kali ini di kelas sudah terhitung sangat bagus.",
            "Mencari lama akhirnya kunci ketemu di sela sofa."
        )
    ),

    Exercise(
        id = "u226_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk termahal belum tentu paling cocok untukmu.",
        targetHanzi = "价格 最 贵 的 产品 未必 最 适合 你",
        targetPinyin = "Jiàgé zuì guì de chǎnpǐn wèibì zuì shìhé nǐ",
        wordChips = listOf("最:zuì", "你:nǐ", "的:de", "最:zuì", "未必:wèibì", "产品:chǎnpǐn", "价格:Jiàgé", "适合:shìhé", "贵:guì"),
        correctAnswer = "价格,最,贵,的,产品,未必,最,适合,你",
        illustrationRes = 0,
        audioToSpeak = "价格最贵的产品未必最适合你"
    ),

    Exercise(
        id = "u226_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena di luar hujan deras ya sudahlah, pergi lain hari saja.",
        targetHanzi = "既然 外面 下 大雨 那就 算了 改天 再 去 吧",
        targetPinyin = "Jìrán wàimiàn xià dàyǔ nàjiù suànle gǎitiān zài qù ba",
        wordChips = listOf("外面:wàimiàn", "改天:gǎitiān", "下:xià", "吧:ba", "再:zài", "去:qù", "算了:suànle", "大雨:dàyǔ", "既然:Jìrán", "那就:nàjiù"),
        correctAnswer = "既然,外面,下,大雨,那就,算了,改天,再,去,吧",
        audioToSpeak = "既然外面下大雨那就算了改天再去吧"
    )
)

val bab226Stage5Part2Exercises = listOf(
    Exercise(
        id = "u226_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "算了",
        targetPinyin = "suànle",
        targetTranslation = "sudahlah / lupakan saja",
        correctAnswer = "sudahlah / lupakan saja",
        audioToSpeak = "算了",
        pictureOptions = listOf(
            PictureOption("u226_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u226_s5_p2_opt1_1", "sudahlah / lupakan saja", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u226_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u226_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u226_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "算是",
        targetPinyin = "suànshì",
        targetTranslation = "terhitung / bisa dibilang",
        correctAnswer = "terhitung / bisa dibilang",
        audioToSpeak = "算是",
        pictureOptions = listOf(
            PictureOption("u226_s5_p2_opt2_1", "terhitung / bisa dibilang", "", R.drawable.art_edu_study, true),
            PictureOption("u226_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u226_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u226_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u226_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未必",
        targetPinyin = "wèibì",
        targetTranslation = "belum tentu",
        correctAnswer = "belum tentu",
        audioToSpeak = "未必",
        pictureOptions = listOf(
            PictureOption("u226_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u226_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u226_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u226_s5_p2_q3_pc1_opt3", "belum tentu", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u226_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s5_p2_m3_1", "未必", "wèibì", "belum tentu"),
            MatchPairItem("u226_s5_p2_m3_2", "算了", "suànle", "sudahlah / lupakan saja"),
            MatchPairItem("u226_s5_p2_m3_3", "算是", "suànshì", "terhitung / bisa dibilang")
        )
    ),

    Exercise(
        id = "u226_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudahlah / lupakan saja",
        sentenceWithBlank = "算了 (________)",
        targetHanzi = "算了",
        targetPinyin = "suànle",
        correctAnswer = "suanle",
        keyboardKeys = listOf("s", "u", "a", "n", "l", "e", "i", "o", "g", "h", "t", "m"),
        audioToSpeak = "算了"
    ),

    Exercise(
        id = "u226_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terhitung / bisa dibilang",
        sentenceWithBlank = "算是 (________)",
        targetHanzi = "算是",
        targetPinyin = "suànshì",
        correctAnswer = "suanshi",
        keyboardKeys = listOf("s", "u", "a", "n", "h", "i", "e", "o", "g", "t", "l", "m"),
        audioToSpeak = "算是"
    ),

    Exercise(
        id = "u226_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "忙 了 一 周 这个 项目 总算 算是 告一段落 了",
        targetPinyin = "Máng le yì zhōu zhège xiàngmù zǒngsuàn suànshì gàoyíduànluò le",
        targetTranslation = "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap.",
        correctAnswer = "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap.",
        audioToSpeak = "忙了一周这个项目总算算是告一段落了",
        options = listOf(
            "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap.",
            "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
            "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
            "Saya belum pernah melihat pemandangan matahari terbit semegah ini."
        )
    ),

    Exercise(
        id = "u226_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这次 成绩 在 班里 已经 算是 很 不错 了",
        targetPinyin = "Zhècì chéngjì zài bānlǐ yǐjīng suànshì hěn búcuò le",
        targetTranslation = "Nilai kali ini di kelas sudah terhitung sangat bagus.",
        correctAnswer = "Nilai kali ini di kelas sudah terhitung sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这次成绩在班里已经算是很不错了",
        options = listOf(
            "Nilai kali ini di kelas sudah terhitung sangat bagus.",
            "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap.",
            "Mencari lama akhirnya kunci ketemu di sela sofa.",
            "Kakek meski sudah lanjut usia tapi badannya tetap bugar."
        )
    ),

    Exercise(
        id = "u226_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap.",
        targetHanzi = "忙 了 一 周 这个 项目 总算 算是 告一段落 了",
        targetPinyin = "Máng le yì zhōu zhège xiàngmù zǒngsuàn suànshì gàoyíduànluò le",
        wordChips = listOf("周:zhōu", "告一段落:gàoyíduànluò", "这个:zhège", "项目:xiàngmù", "总算:zǒngsuàn", "了:le", "算是:suànshì", "一:yì", "了:le", "忙:Máng"),
        correctAnswer = "忙,了,一,周,这个,项目,总算,算是,告一段落,了",
        illustrationRes = 0,
        audioToSpeak = "忙了一周这个项目总算算是告一段落了"
    ),

    Exercise(
        id = "u226_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nilai kali ini di kelas sudah terhitung sangat bagus.",
        targetHanzi = "这次 成绩 在 班里 已经 算是 很 不错 了",
        targetPinyin = "Zhècì chéngjì zài bānlǐ yǐjīng suànshì hěn búcuò le",
        wordChips = listOf("班里:bānlǐ", "不错:búcuò", "成绩:chéngjì", "算是:suànshì", "在:zài", "很:hěn", "了:le", "这次:Zhècì", "已经:yǐjīng"),
        correctAnswer = "这次,成绩,在,班里,已经,算是,很,不错,了",
        audioToSpeak = "这次成绩在班里已经算是很不错了"
    )
)
