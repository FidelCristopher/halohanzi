package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab117Stage3Part1Exercises = listOf(
    Exercise(
        id = "u117_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "家里有很多电器。",
        targetPinyin = "Jiālǐ yǒu hěnduō diànqì.",
        targetTranslation = "Di rumah ada banyak peralatan listrik.",
        dialogueSpeakerText = "奶奶正在收看新闻。",
        dialogueSpeakerPinyin = "Nǎinai zhèngzài shōukàn xīnwén.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很多:hěnduō", "电器。:diànqì.", "家里:Jiālǐ", "有:yǒu"),
        correctAnswer = "家里,有,很多,电器。",
        audioToSpeak = "家里有很多电器。"
    ),
    Exercise(
        id = "u117_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶正在收看新闻。",
        targetPinyin = "Nǎinai zhèngzài shōukàn xīnwén.",
        targetTranslation = "Nenek sedang menonton berita di TV.",
        dialogueSpeakerText = "家里有很多电器。",
        dialogueSpeakerPinyin = "Jiālǐ yǒu hěnduō diànqì.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正在:zhèngzài", "收看:shōukàn", "新闻。:xīnwén.", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,正在,收看,新闻。",
        audioToSpeak = "奶奶正在收看新闻。"
    ),
    Exercise(
        id = "u117_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "家里有很多电器。",
        targetPinyin = "Jiālǐ yǒu hěnduō diànqì.",
        targetTranslation = "Di rumah ada banyak peralatan listrik.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("家里:Jiālǐ", "电器。:diànqì.", "很多:hěnduō", "有:yǒu"),
        correctAnswer = "家里,电器。",
        audioToSpeak = "家里有很多电器。"
    ),
    Exercise(
        id = "u117_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶正在收看新闻。",
        targetPinyin = "Nǎinai zhèngzài shōukàn xīnwén.",
        targetTranslation = "Nenek sedang menonton berita di TV.",
        sentenceWithBlank = "____ 正在 收看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "新闻。:xīnwén.", "正在:zhèngzài", "收看:shōukàn"),
        correctAnswer = "奶奶,新闻。",
        audioToSpeak = "奶奶正在收看新闻。"
    ),
    Exercise(
        id = "u117_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电器",
        targetPinyin = "diànqì",
        targetTranslation = "Peralatan listrik",
        correctAnswer = "Peralatan listrik",
        audioToSpeak = "电器",
        pictureOptions = listOf(
            PictureOption("u117_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u117_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u117_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u117_s3_p1_opt1_1", "Peralatan listrik", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u117_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家电",
        targetPinyin = "jiādiàn",
        targetTranslation = "Peralatan rumah tangga",
        correctAnswer = "Peralatan rumah tangga",
        audioToSpeak = "家电",
        pictureOptions = listOf(
            PictureOption("u117_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u117_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u117_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u117_s3_p1_opt2_1", "Peralatan rumah tangga", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u117_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收看",
        targetPinyin = "shōukàn",
        targetTranslation = "Menonton siaran TV",
        correctAnswer = "Menonton siaran TV",
        audioToSpeak = "收看",
        pictureOptions = listOf(
            PictureOption("u117_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u117_s3_p1_q3_pc1_opt4", "Menonton siaran TV", "", R.drawable.art_yuan_currency, true),
            PictureOption("u117_s3_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u117_s3_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u117_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s3_p1_m3_1", "电器", "diànqì", "Peralatan listrik"),
            MatchPairItem("u117_s3_p1_m3_2", "家电", "jiādiàn", "Peralatan rumah tangga"),
            MatchPairItem("u117_s3_p1_m3_3", "收看", "shōukàn", "Menonton siaran TV")
        )
    ),

    Exercise(
        id = "u117_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peralatan listrik",
        sentenceWithBlank = "电器 (________)",
        targetHanzi = "电器",
        targetPinyin = "diànqì",
        correctAnswer = "dianqi",
        keyboardKeys = listOf("d", "i", "a", "n", "q", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "电器"
    ),

    Exercise(
        id = "u117_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peralatan rumah tangga",
        sentenceWithBlank = "家电 (________)",
        targetHanzi = "家电",
        targetPinyin = "jiādiàn",
        correctAnswer = "jiadian",
        keyboardKeys = listOf("j", "i", "a", "d", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "家电"
    ),

    Exercise(
        id = "u117_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家里 有 很多 电器。",
        targetPinyin = "Jiālǐ yǒu hěnduō diànqì.",
        targetTranslation = "Di rumah ada banyak peralatan listrik.",
        correctAnswer = "Di rumah ada banyak peralatan listrik.",
        audioToSpeak = "家里有很多电器。",
        options = listOf(
            "Di rumah ada banyak peralatan listrik.",
            "Dia mencuci banyak buah menggunakan baskom.",
            "Nenek sedang menonton berita di TV.",
            "Toko ini menjual berbagai merek peralatan rumah tangga."
        )
    ),

    Exercise(
        id = "u117_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "奶奶 正在 收看 新闻。",
        targetPinyin = "Nǎinai zhèngzài shōukàn xīnwén.",
        targetTranslation = "Nenek sedang menonton berita di TV.",
        correctAnswer = "Nenek sedang menonton berita di TV.",
        illustrationRes = 0,
        audioToSpeak = "奶奶正在收看新闻。",
        options = listOf(
            "Nenek sedang menonton berita di TV.",
            "Baju semuanya ada di dalam lemari.",
            "Ponsel ada di dalam saku saya.",
            "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari."
        )
    ),

    Exercise(
        id = "u117_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di rumah ada banyak peralatan listrik.",
        targetHanzi = "家里 有 很多 电器。",
        targetPinyin = "Jiālǐ yǒu hěnduō diànqì.",
        wordChips = listOf("很多:hěnduō", "电器。:diànqì.", "家里:Jiālǐ", "有:yǒu"),
        correctAnswer = "家里,有,很多,电器。",
        illustrationRes = 0,
        audioToSpeak = "家里有很多电器。"
    ),

    Exercise(
        id = "u117_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nenek sedang menonton berita di TV.",
        targetHanzi = "奶奶 正在 收看 新闻。",
        targetPinyin = "Nǎinai zhèngzài shōukàn xīnwén.",
        wordChips = listOf("正在:zhèngzài", "收看:shōukàn", "新闻。:xīnwén.", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,正在,收看,新闻。",
        audioToSpeak = "奶奶正在收看新闻。"
    )
)

val bab117Stage3Part2Exercises = listOf(
    Exercise(
        id = "u117_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家电",
        targetPinyin = "jiādiàn",
        targetTranslation = "Peralatan rumah tangga",
        correctAnswer = "Peralatan rumah tangga",
        audioToSpeak = "家电",
        pictureOptions = listOf(
            PictureOption("u117_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u117_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u117_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u117_s3_p2_opt1_1", "Peralatan rumah tangga", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u117_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收看",
        targetPinyin = "shōukàn",
        targetTranslation = "Menonton siaran TV",
        correctAnswer = "Menonton siaran TV",
        audioToSpeak = "收看",
        pictureOptions = listOf(
            PictureOption("u117_s3_p2_opt2_1", "Menonton siaran TV", "", R.drawable.art_yuan_currency, true),
            PictureOption("u117_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u117_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u117_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u117_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电器",
        targetPinyin = "diànqì",
        targetTranslation = "Peralatan listrik",
        correctAnswer = "Peralatan listrik",
        audioToSpeak = "电器",
        pictureOptions = listOf(
            PictureOption("u117_s3_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u117_s3_p2_q3_pc1_opt2", "Peralatan listrik", "", R.drawable.art_digi_internet, true),
            PictureOption("u117_s3_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u117_s3_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u117_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s3_p2_m3_1", "电器", "diànqì", "Peralatan listrik"),
            MatchPairItem("u117_s3_p2_m3_2", "家电", "jiādiàn", "Peralatan rumah tangga"),
            MatchPairItem("u117_s3_p2_m3_3", "收看", "shōukàn", "Menonton siaran TV")
        )
    ),

    Exercise(
        id = "u117_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peralatan rumah tangga",
        sentenceWithBlank = "家电 (________)",
        targetHanzi = "家电",
        targetPinyin = "jiādiàn",
        correctAnswer = "jiadian",
        keyboardKeys = listOf("j", "i", "a", "d", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "家电"
    ),

    Exercise(
        id = "u117_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menonton siaran TV",
        sentenceWithBlank = "收看 (________)",
        targetHanzi = "收看",
        targetPinyin = "shōukàn",
        correctAnswer = "shoukan",
        keyboardKeys = listOf("s", "h", "o", "u", "k", "a", "n", "e", "i", "g", "t", "l"),
        audioToSpeak = "收看"
    ),

    Exercise(
        id = "u117_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店 卖 各种 品牌 家电。",
        targetPinyin = "Zhèjiā diàn mài gèzhǒng pǐnpái jiādiàn.",
        targetTranslation = "Toko ini menjual berbagai merek peralatan rumah tangga.",
        correctAnswer = "Toko ini menjual berbagai merek peralatan rumah tangga.",
        audioToSpeak = "这家店卖各种品牌家电。",
        options = listOf(
            "Toko ini menjual berbagai merek peralatan rumah tangga.",
            "Di rumah ada banyak peralatan listrik.",
            "Nenek sedang menonton berita di TV.",
            "Selamat menyaksikan acara ini nanti malam."
        )
    ),

    Exercise(
        id = "u117_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "欢迎 大家 晚上 收看 这个 节目。",
        targetPinyin = "Huānyíng dàjiā wǎnshang shōukàn zhège jiémù.",
        targetTranslation = "Selamat menyaksikan acara ini nanti malam.",
        correctAnswer = "Selamat menyaksikan acara ini nanti malam.",
        illustrationRes = 0,
        audioToSpeak = "欢迎大家晚上收看这个节目。",
        options = listOf(
            "Selamat menyaksikan acara ini nanti malam.",
            "Ponsel ada di dalam saku saya.",
            "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari.",
            "Tolong masukkan buku-buku ini ke dalam lemari."
        )
    ),

    Exercise(
        id = "u117_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini menjual berbagai merek peralatan rumah tangga.",
        targetHanzi = "这家 店 卖 各种 品牌 家电。",
        targetPinyin = "Zhèjiā diàn mài gèzhǒng pǐnpái jiādiàn.",
        wordChips = listOf("各种:gèzhǒng", "这家:Zhèjiā", "卖:mài", "店:diàn", "家电。:jiādiàn.", "品牌:pǐnpái"),
        correctAnswer = "这家,店,卖,各种,品牌,家电。",
        illustrationRes = 0,
        audioToSpeak = "这家店卖各种品牌家电。"
    ),

    Exercise(
        id = "u117_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat menyaksikan acara ini nanti malam.",
        targetHanzi = "欢迎 大家 晚上 收看 这个 节目。",
        targetPinyin = "Huānyíng dàjiā wǎnshang shōukàn zhège jiémù.",
        wordChips = listOf("大家:dàjiā", "欢迎:Huānyíng", "这个:zhège", "收看:shōukàn", "节目。:jiémù.", "晚上:wǎnshang"),
        correctAnswer = "欢迎,大家,晚上,收看,这个,节目。",
        audioToSpeak = "欢迎大家晚上收看这个节目。"
    )
)
