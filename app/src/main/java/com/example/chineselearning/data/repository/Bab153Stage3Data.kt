package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage3Part1Exercises = listOf(
    Exercise(
        id = "u153_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "宝宝会数数字了。",
        targetPinyin = "Bǎobao huì shǔ shùzì le.",
        targetTranslation = "Bayi itu sudah bisa membilang angka.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("数:shǔ", "数字:shùzì", "了。:le.", "会:huì", "宝宝:Bǎobao"),
        correctAnswer = "宝宝,会,数,数字,了。",
        audioToSpeak = "宝宝会数数字了。"
    ),
    Exercise(
        id = "u153_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天上有无数星星。",
        targetPinyin = "Tiānshàng yǒu wúshù xīngxing.",
        targetTranslation = "Di langit ada tak terhitung bintang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("天上:Tiānshàng", "无数:wúshù", "有:yǒu", "星星。:xīngxing."),
        correctAnswer = "天上,有,无数,星星。",
        audioToSpeak = "天上有无数星星。"
    ),
    Exercise(
        id = "u153_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "宝宝会数数字了。",
        targetPinyin = "Bǎobao huì shǔ shùzì le.",
        targetTranslation = "Bayi itu sudah bisa membilang angka.",
        sentenceWithBlank = "____ 会 数 数字 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("宝宝:Bǎobao", "了。:le.", "数:shǔ", "数字:shùzì"),
        correctAnswer = "宝宝,了。",
        audioToSpeak = "宝宝会数数字了。"
    ),
    Exercise(
        id = "u153_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天上有无数星星。",
        targetPinyin = "Tiānshàng yǒu wúshù xīngxing.",
        targetTranslation = "Di langit ada tak terhitung bintang.",
        sentenceWithBlank = "____ 有 无数 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天上:Tiānshàng", "星星。:xīngxing.", "无数:wúshù", "有:yǒu"),
        correctAnswer = "天上,星星。",
        audioToSpeak = "天上有无数星星。"
    ),
    Exercise(
        id = "u153_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数",
        targetPinyin = "shǔ",
        targetTranslation = "Membilang / menghitung",
        correctAnswer = "Membilang / menghitung",
        audioToSpeak = "数",
        pictureOptions = listOf(
            PictureOption("u153_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u153_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u153_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u153_s3_p1_opt1_1", "Membilang / menghitung", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u153_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无数",
        targetPinyin = "wúshù",
        targetTranslation = "Tak terhitung",
        correctAnswer = "Tak terhitung",
        audioToSpeak = "无数",
        pictureOptions = listOf(
            PictureOption("u153_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u153_s3_p1_opt2_1", "Tak terhitung", "", R.drawable.art_digi_internet, true),
            PictureOption("u153_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u153_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u153_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亿",
        targetPinyin = "yì",
        targetTranslation = "Ratus juta",
        correctAnswer = "Ratus juta",
        audioToSpeak = "亿",
        pictureOptions = listOf(
            PictureOption("u153_s3_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s3_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u153_s3_p1_q3_pc1_opt3", "Ratus juta", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u153_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s3_p1_m3_1", "数", "shǔ", "Membilang / menghitung"),
            MatchPairItem("u153_s3_p1_m3_2", "无数", "wúshù", "Tak terhitung"),
            MatchPairItem("u153_s3_p1_m3_3", "亿", "yì", "Ratus juta")
        )
    ),

    Exercise(
        id = "u153_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membilang / menghitung",
        sentenceWithBlank = "数 (________)",
        targetHanzi = "数",
        targetPinyin = "shǔ",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "数"
    ),

    Exercise(
        id = "u153_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tak terhitung",
        sentenceWithBlank = "无数 (________)",
        targetHanzi = "无数",
        targetPinyin = "wúshù",
        correctAnswer = "wushu",
        keyboardKeys = listOf("w", "u", "s", "h", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "无数"
    ),

    Exercise(
        id = "u153_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "宝宝 会 数 数字 了。",
        targetPinyin = "Bǎobao huì shǔ shùzì le.",
        targetTranslation = "Bayi itu sudah bisa membilang angka.",
        correctAnswer = "Bayi itu sudah bisa membilang angka.",
        audioToSpeak = "宝宝会数数字了。",
        options = listOf(
            "Bayi itu sudah bisa membilang angka.",
            "Suhu rata-rata musim panas di sini 30 derajat.",
            "Di langit ada tak terhitung bintang.",
            "Tiongkok memiliki lebih dari satu miliar penduduk."
        )
    ),

    Exercise(
        id = "u153_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天上 有 无数 星星。",
        targetPinyin = "Tiānshàng yǒu wúshù xīngxing.",
        targetTranslation = "Di langit ada tak terhitung bintang.",
        correctAnswer = "Di langit ada tak terhitung bintang.",
        illustrationRes = 0,
        audioToSpeak = "天上有无数星星。",
        options = listOf(
            "Di langit ada tak terhitung bintang.",
            "Pinjamkan saya penggaris sebentar.",
            "Jalan ini sangat rata.",
            "Kedalaman kolam renang ini dua meter."
        )
    ),

    Exercise(
        id = "u153_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bayi itu sudah bisa membilang angka.",
        targetHanzi = "宝宝 会 数 数字 了。",
        targetPinyin = "Bǎobao huì shǔ shùzì le.",
        wordChips = listOf("数:shǔ", "数字:shùzì", "了。:le.", "会:huì", "宝宝:Bǎobao"),
        correctAnswer = "宝宝,会,数,数字,了。",
        illustrationRes = 0,
        audioToSpeak = "宝宝会数数字了。"
    ),

    Exercise(
        id = "u153_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di langit ada tak terhitung bintang.",
        targetHanzi = "天上 有 无数 星星。",
        targetPinyin = "Tiānshàng yǒu wúshù xīngxing.",
        wordChips = listOf("天上:Tiānshàng", "无数:wúshù", "有:yǒu", "星星。:xīngxing."),
        correctAnswer = "天上,有,无数,星星。",
        audioToSpeak = "天上有无数星星。"
    )
)

val bab153Stage3Part2Exercises = listOf(
    Exercise(
        id = "u153_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无数",
        targetPinyin = "wúshù",
        targetTranslation = "Tak terhitung",
        correctAnswer = "Tak terhitung",
        audioToSpeak = "无数",
        pictureOptions = listOf(
            PictureOption("u153_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u153_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s3_p2_opt1_1", "Tak terhitung", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u153_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亿",
        targetPinyin = "yì",
        targetTranslation = "Ratus juta",
        correctAnswer = "Ratus juta",
        audioToSpeak = "亿",
        pictureOptions = listOf(
            PictureOption("u153_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u153_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s3_p2_opt2_1", "Ratus juta", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u153_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u153_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数",
        targetPinyin = "shǔ",
        targetTranslation = "Membilang / menghitung",
        correctAnswer = "Membilang / menghitung",
        audioToSpeak = "数",
        pictureOptions = listOf(
            PictureOption("u153_s3_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u153_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u153_s3_p2_q3_pc1_opt1", "Membilang / menghitung", "", R.drawable.art_digi_internet, true),
            PictureOption("u153_s3_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u153_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s3_p2_m3_1", "数", "shǔ", "Membilang / menghitung"),
            MatchPairItem("u153_s3_p2_m3_2", "无数", "wúshù", "Tak terhitung"),
            MatchPairItem("u153_s3_p2_m3_3", "亿", "yì", "Ratus juta")
        )
    ),

    Exercise(
        id = "u153_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tak terhitung",
        sentenceWithBlank = "无数 (________)",
        targetHanzi = "无数",
        targetPinyin = "wúshù",
        correctAnswer = "wushu",
        keyboardKeys = listOf("w", "u", "s", "h", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "无数"
    ),

    Exercise(
        id = "u153_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ratus juta",
        sentenceWithBlank = "亿 (________)",
        targetHanzi = "亿",
        targetPinyin = "yì",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "亿"
    ),

    Exercise(
        id = "u153_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 有 十多 亿 人口。",
        targetPinyin = "Zhōngguó yǒu shíduō yì rénkǒu.",
        targetTranslation = "Tiongkok memiliki lebih dari satu miliar penduduk.",
        correctAnswer = "Tiongkok memiliki lebih dari satu miliar penduduk.",
        audioToSpeak = "中国有十多亿人口。",
        options = listOf(
            "Tiongkok memiliki lebih dari satu miliar penduduk.",
            "Bayi itu sudah bisa membilang angka.",
            "Di langit ada tak terhitung bintang.",
            "Saya menghitung tiga kali semuanya benar."
        )
    ),

    Exercise(
        id = "u153_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 数 了 三遍 都 没错。",
        targetPinyin = "Wǒ shǔ le sānbiàn dōu méicuò.",
        targetTranslation = "Saya menghitung tiga kali semuanya benar.",
        correctAnswer = "Saya menghitung tiga kali semuanya benar.",
        illustrationRes = 0,
        audioToSpeak = "我数了三遍都没错。",
        options = listOf(
            "Saya menghitung tiga kali semuanya benar.",
            "Jalan ini sangat rata.",
            "Kedalaman kolam renang ini dua meter.",
            "Tolong gambar garis lurus pakai penggaris."
        )
    ),

    Exercise(
        id = "u153_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiongkok memiliki lebih dari satu miliar penduduk.",
        targetHanzi = "中国 有 十多 亿 人口。",
        targetPinyin = "Zhōngguó yǒu shíduō yì rénkǒu.",
        wordChips = listOf("有:yǒu", "十多:shíduō", "中国:Zhōngguó", "亿:yì", "人口。:rénkǒu."),
        correctAnswer = "中国,有,十多,亿,人口。",
        illustrationRes = 0,
        audioToSpeak = "中国有十多亿人口。"
    ),

    Exercise(
        id = "u153_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menghitung tiga kali semuanya benar.",
        targetHanzi = "我 数 了 三遍 都 没错。",
        targetPinyin = "Wǒ shǔ le sānbiàn dōu méicuò.",
        wordChips = listOf("我:Wǒ", "没错。:méicuò.", "都:dōu", "三遍:sānbiàn", "了:le", "数:shǔ"),
        correctAnswer = "我,数,了,三遍,都,没错。",
        audioToSpeak = "我数了三遍都没错。"
    )
)
