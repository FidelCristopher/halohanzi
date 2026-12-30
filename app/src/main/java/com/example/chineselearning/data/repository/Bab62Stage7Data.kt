package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage7Part1Exercises = listOf(
    Exercise(
        id = "u62_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天路过这里。",
        targetPinyin = "Wǒ měitiān lùguò zhèlǐ.",
        targetTranslation = "Saya melewati tempat ini setiap hari.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里。:zhèlǐ.", "每天:měitiān", "我:Wǒ", "路过:lùguò"),
        correctAnswer = "我,每天,路过,这里。",
        audioToSpeak = "我每天路过这里。"
    ),
    Exercise(
        id = "u62_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请顺便买点儿水果。",
        targetPinyin = "Qǐng shùnbiàn mǎi diǎnr shuǐguǒ.",
        targetTranslation = "Tolong sekalian beli sedikit buah.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("水果。:shuǐguǒ.", "买:mǎi", "顺便:shùnbiàn", "请:Qǐng", "点儿:diǎnr"),
        correctAnswer = "请,顺便,买,点儿,水果。",
        audioToSpeak = "请顺便买点儿水果。"
    ),
    Exercise(
        id = "u62_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天路过这里。",
        targetPinyin = "Wǒ měitiān lùguò zhèlǐ.",
        targetTranslation = "Saya melewati tempat ini setiap hari.",
        sentenceWithBlank = "____ 每天 路过 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "这里。:zhèlǐ.", "每天:měitiān", "路过:lùguò"),
        correctAnswer = "我,这里。",
        audioToSpeak = "我每天路过这里。"
    ),
    Exercise(
        id = "u62_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请顺便买点儿水果。",
        targetPinyin = "Qǐng shùnbiàn mǎi diǎnr shuǐguǒ.",
        targetTranslation = "Tolong sekalian beli sedikit buah.",
        sentenceWithBlank = "____ 顺便 买 点儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "水果。:shuǐguǒ.", "买:mǎi", "顺便:shùnbiàn"),
        correctAnswer = "请,水果。",
        audioToSpeak = "请顺便买点儿水果。"
    ),
    Exercise(
        id = "u62_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路过",
        targetPinyin = "lùguò",
        targetTranslation = "Melintas / lewat",
        correctAnswer = "Melintas / lewat",
        audioToSpeak = "路过",
        pictureOptions = listOf(
            PictureOption("u62_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u62_s7_p1_opt1_1", "Melintas / lewat", "", R.drawable.art_tour_travel, true),
            PictureOption("u62_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u62_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺便",
        targetPinyin = "shùnbiàn",
        targetTranslation = "Sekalian / mumpung",
        correctAnswer = "Sekalian / mumpung",
        audioToSpeak = "顺便",
        pictureOptions = listOf(
            PictureOption("u62_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u62_s7_p1_opt2_1", "Sekalian / mumpung", "", R.drawable.art_trans_go, true),
            PictureOption("u62_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u62_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u62_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s7_p1_m3_1", "路过", "lùguò", "Melintas / lewat"),
            MatchPairItem("u62_s7_p1_m3_2", "顺便", "shùnbiàn", "Sekalian / mumpung")
        )
    ),

    Exercise(
        id = "u62_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melintas / lewat",
        sentenceWithBlank = "路过 (________)",
        targetHanzi = "路过",
        targetPinyin = "lùguò",
        correctAnswer = "luguo",
        keyboardKeys = listOf("l", "u", "g", "o", "a", "e", "i", "n", "h", "s", "t", "m"),
        audioToSpeak = "路过"
    ),

    Exercise(
        id = "u62_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sekalian / mumpung",
        sentenceWithBlank = "顺便 (________)",
        targetHanzi = "顺便",
        targetPinyin = "shùnbiàn",
        correctAnswer = "shunbian",
        keyboardKeys = listOf("s", "h", "u", "n", "b", "i", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "顺便"
    ),

    Exercise(
        id = "u62_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 路过 这里。",
        targetPinyin = "Wǒ měitiān lùguò zhèlǐ.",
        targetTranslation = "Saya melewati tempat ini setiap hari.",
        correctAnswer = "Saya melewati tempat ini setiap hari.",
        audioToSpeak = "我每天路过这里。",
        options = listOf(
            "Saya melewati tempat ini setiap hari.",
            "Saya perlu membuat surat keterangan belajar.",
            "Mari kita teliti bersama sebentar.",
            "Pendekatan ini sangat bagus."
        )
    ),

    Exercise(
        id = "u62_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 顺便 买 点儿 水果。",
        targetPinyin = "Qǐng shùnbiàn mǎi diǎnr shuǐguǒ.",
        targetTranslation = "Tolong sekalian beli sedikit buah.",
        correctAnswer = "Tolong sekalian beli sedikit buah.",
        illustrationRes = 0,
        audioToSpeak = "请顺便买点儿水果。",
        options = listOf(
            "Tolong sekalian beli sedikit buah.",
            "Kakak berjalan sambil menggendong adik perempuan.",
            "Saya melewati tempat ini setiap hari.",
            "Saya lewat toko buku, sekalian membeli buku."
        )
    ),

    Exercise(
        id = "u62_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya melewati tempat ini setiap hari.",
        targetHanzi = "我 每天 路过 这里。",
        targetPinyin = "Wǒ měitiān lùguò zhèlǐ.",
        wordChips = listOf("这里。:zhèlǐ.", "每天:měitiān", "我:Wǒ", "路过:lùguò"),
        correctAnswer = "我,每天,路过,这里。",
        illustrationRes = 0,
        audioToSpeak = "我每天路过这里。"
    ),

    Exercise(
        id = "u62_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong sekalian beli sedikit buah.",
        targetHanzi = "请 顺便 买 点儿 水果。",
        targetPinyin = "Qǐng shùnbiàn mǎi diǎnr shuǐguǒ.",
        wordChips = listOf("水果。:shuǐguǒ.", "买:mǎi", "顺便:shùnbiàn", "请:Qǐng", "点儿:diǎnr"),
        correctAnswer = "请,顺便,买,点儿,水果。",
        audioToSpeak = "请顺便买点儿水果。"
    )
)

val bab62Stage7Part2Exercises = listOf(
    Exercise(
        id = "u62_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺便",
        targetPinyin = "shùnbiàn",
        targetTranslation = "Sekalian / mumpung",
        correctAnswer = "Sekalian / mumpung",
        audioToSpeak = "顺便",
        pictureOptions = listOf(
            PictureOption("u62_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u62_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u62_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u62_s7_p2_opt1_1", "Sekalian / mumpung", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u62_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路过",
        targetPinyin = "lùguò",
        targetTranslation = "Melintas / lewat",
        correctAnswer = "Melintas / lewat",
        audioToSpeak = "路过",
        pictureOptions = listOf(
            PictureOption("u62_s7_p2_q2_pc1_opt4", "Melintas / lewat", "", R.drawable.art_tour_travel, true),
            PictureOption("u62_s7_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u62_s7_p2_q2_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s7_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u62_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s7_p2_m2_1", "路过", "lùguò", "Melintas / lewat"),
            MatchPairItem("u62_s7_p2_m2_2", "顺便", "shùnbiàn", "Sekalian / mumpung")
        )
    ),

    Exercise(
        id = "u62_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sekalian / mumpung",
        sentenceWithBlank = "顺便 (________)",
        targetHanzi = "顺便",
        targetPinyin = "shùnbiàn",
        correctAnswer = "shunbian",
        keyboardKeys = listOf("s", "h", "u", "n", "b", "i", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "顺便"
    ),

    Exercise(
        id = "u62_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 路过 书店， 顺便 买 书。",
        targetPinyin = "Wǒ lùguò shūdiàn, shùnbiàn mǎi shū.",
        targetTranslation = "Saya lewat toko buku, sekalian membeli buku.",
        correctAnswer = "Saya lewat toko buku, sekalian membeli buku.",
        audioToSpeak = "我路过书店，顺便买书。",
        options = listOf(
            "Saya lewat toko buku, sekalian membeli buku.",
            "Mari kita teliti bersama sebentar.",
            "Pendekatan ini sangat bagus.",
            "Guru meminta kami melakukan survei kecil."
        )
    ),

    Exercise(
        id = "u62_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 去 超市 顺便 买 牛奶。",
        targetPinyin = "Nǐ qù chāoshì shùnbiàn mǎi niúnǎi.",
        targetTranslation = "Kamu ke supermarket sekalian beli susu.",
        correctAnswer = "Kamu ke supermarket sekalian beli susu.",
        illustrationRes = 0,
        audioToSpeak = "你去超市顺便买牛奶。",
        options = listOf(
            "Kamu ke supermarket sekalian beli susu.",
            "Saya melewati tempat ini setiap hari.",
            "Tolong sekalian beli sedikit buah.",
            "Saya lewat toko buku, sekalian membeli buku."
        )
    ),

    Exercise(
        id = "u62_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya lewat toko buku, sekalian membeli buku.",
        targetHanzi = "我 路过 书店， 顺便 买 书。",
        targetPinyin = "Wǒ lùguò shūdiàn, shùnbiàn mǎi shū.",
        wordChips = listOf("书店，:shūdiàn,", "买:mǎi", "顺便:shùnbiàn", "路过:lùguò", "书。:shū.", "我:Wǒ"),
        correctAnswer = "我,路过,书店，,顺便,买,书。",
        illustrationRes = 0,
        audioToSpeak = "我路过书店，顺便买书。"
    ),

    Exercise(
        id = "u62_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu ke supermarket sekalian beli susu.",
        targetHanzi = "你 去 超市 顺便 买 牛奶。",
        targetPinyin = "Nǐ qù chāoshì shùnbiàn mǎi niúnǎi.",
        wordChips = listOf("顺便:shùnbiàn", "去:qù", "超市:chāoshì", "牛奶。:niúnǎi.", "买:mǎi", "你:Nǐ"),
        correctAnswer = "你,去,超市,顺便,买,牛奶。",
        audioToSpeak = "你去超市顺便买牛奶。"
    )
)
