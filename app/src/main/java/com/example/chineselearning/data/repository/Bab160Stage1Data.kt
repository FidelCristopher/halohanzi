package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage1Part1Exercises = listOf(
    Exercise(
        id = "u160_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "商店九点开始营业。",
        targetPinyin = "Shāngdiàn jiǔdiǎn kāishǐ yíngyè.",
        targetTranslation = "Toko mulai buka pukul sembilan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("商店:Shāngdiàn", "营业。:yíngyè.", "九点:jiǔdiǎn", "开始:kāishǐ"),
        correctAnswer = "商店,九点,开始,营业。",
        audioToSpeak = "商店九点开始营业。"
    ),
    Exercise(
        id = "u160_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里是商业中心。",
        targetPinyin = "Zhèlǐ shì shāngyè zhōngxīn.",
        targetTranslation = "Di sini adalah pusat bisnis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "中心。:zhōngxīn.", "这里:Zhèlǐ", "商业:shāngyè"),
        correctAnswer = "这里,是,商业,中心。",
        audioToSpeak = "这里是商业中心。"
    ),
    Exercise(
        id = "u160_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "商店九点开始营业。",
        targetPinyin = "Shāngdiàn jiǔdiǎn kāishǐ yíngyè.",
        targetTranslation = "Toko mulai buka pukul sembilan.",
        sentenceWithBlank = "____ 九点 开始 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("商店:Shāngdiàn", "营业。:yíngyè.", "九点:jiǔdiǎn", "开始:kāishǐ"),
        correctAnswer = "商店,营业。",
        audioToSpeak = "商店九点开始营业。"
    ),
    Exercise(
        id = "u160_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里是商业中心。",
        targetPinyin = "Zhèlǐ shì shāngyè zhōngxīn.",
        targetTranslation = "Di sini adalah pusat bisnis.",
        sentenceWithBlank = "____ 是 商业 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "中心。:zhōngxīn.", "是:shì", "商业:shāngyè"),
        correctAnswer = "这里,中心。",
        audioToSpeak = "这里是商业中心。"
    ),
    Exercise(
        id = "u160_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商业",
        targetPinyin = "shāngyè",
        targetTranslation = "Perdagangan / bisnis",
        correctAnswer = "Perdagangan / bisnis",
        audioToSpeak = "商业",
        pictureOptions = listOf(
            PictureOption("u160_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u160_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u160_s1_p1_opt1_1", "Perdagangan / bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u160_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u160_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商家",
        targetPinyin = "shāngjiā",
        targetTranslation = "Pedagang / pelaku usaha",
        correctAnswer = "Pedagang / pelaku usaha",
        audioToSpeak = "商家",
        pictureOptions = listOf(
            PictureOption("u160_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u160_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u160_s1_p1_opt2_1", "Pedagang / pelaku usaha", "", R.drawable.art_fam_home, true),
            PictureOption("u160_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u160_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "营业",
        targetPinyin = "yíngyè",
        targetTranslation = "Beroperasi / buka usaha",
        correctAnswer = "Beroperasi / buka usaha",
        audioToSpeak = "营业",
        pictureOptions = listOf(
            PictureOption("u160_s1_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u160_s1_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u160_s1_p1_q3_pc1_opt4", "Beroperasi / buka usaha", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u160_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s1_p1_m3_1", "商业", "shāngyè", "Perdagangan / bisnis"),
            MatchPairItem("u160_s1_p1_m3_2", "商家", "shāngjiā", "Pedagang / pelaku usaha"),
            MatchPairItem("u160_s1_p1_m3_3", "营业", "yíngyè", "Beroperasi / buka usaha")
        )
    ),

    Exercise(
        id = "u160_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perdagangan / bisnis",
        sentenceWithBlank = "商业 (________)",
        targetHanzi = "商业",
        targetPinyin = "shāngyè",
        correctAnswer = "shangye",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "y", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "商业"
    ),

    Exercise(
        id = "u160_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pedagang / pelaku usaha",
        sentenceWithBlank = "商家 (________)",
        targetHanzi = "商家",
        targetPinyin = "shāngjiā",
        correctAnswer = "shangjia",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "j", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "商家"
    ),

    Exercise(
        id = "u160_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商店 九点 开始 营业。",
        targetPinyin = "Shāngdiàn jiǔdiǎn kāishǐ yíngyè.",
        targetTranslation = "Toko mulai buka pukul sembilan.",
        correctAnswer = "Toko mulai buka pukul sembilan.",
        audioToSpeak = "商店九点开始营业。",
        options = listOf(
            "Toko mulai buka pukul sembilan.",
            "Di sini menjual tiket kereta api.",
            "Volume penjualan tahun ini sangat tinggi.",
            "Kakak laki-laki bekerja di bagian penjualan di perusahaan."
        )
    ),

    Exercise(
        id = "u160_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 是 商业 中心。",
        targetPinyin = "Zhèlǐ shì shāngyè zhōngxīn.",
        targetTranslation = "Di sini adalah pusat bisnis.",
        correctAnswer = "Di sini adalah pusat bisnis.",
        illustrationRes = 0,
        audioToSpeak = "这里是商业中心。",
        options = listOf(
            "Di sini adalah pusat bisnis.",
            "Kakak laki-laki bekerja di bagian penjualan di perusahaan.",
            "Volume penjualan buku ini sangat bagus.",
            "Supermarket hari ini sedang promo."
        )
    ),

    Exercise(
        id = "u160_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko mulai buka pukul sembilan.",
        targetHanzi = "商店 九点 开始 营业。",
        targetPinyin = "Shāngdiàn jiǔdiǎn kāishǐ yíngyè.",
        wordChips = listOf("商店:Shāngdiàn", "营业。:yíngyè.", "九点:jiǔdiǎn", "开始:kāishǐ"),
        correctAnswer = "商店,九点,开始,营业。",
        illustrationRes = 0,
        audioToSpeak = "商店九点开始营业。"
    ),

    Exercise(
        id = "u160_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini adalah pusat bisnis.",
        targetHanzi = "这里 是 商业 中心。",
        targetPinyin = "Zhèlǐ shì shāngyè zhōngxīn.",
        wordChips = listOf("是:shì", "中心。:zhōngxīn.", "这里:Zhèlǐ", "商业:shāngyè"),
        correctAnswer = "这里,是,商业,中心。",
        audioToSpeak = "这里是商业中心。"
    )
)

val bab160Stage1Part2Exercises = listOf(
    Exercise(
        id = "u160_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商家",
        targetPinyin = "shāngjiā",
        targetTranslation = "Pedagang / pelaku usaha",
        correctAnswer = "Pedagang / pelaku usaha",
        audioToSpeak = "商家",
        pictureOptions = listOf(
            PictureOption("u160_s1_p2_opt1_1", "Pedagang / pelaku usaha", "", R.drawable.art_fam_home, true),
            PictureOption("u160_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u160_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u160_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u160_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "营业",
        targetPinyin = "yíngyè",
        targetTranslation = "Beroperasi / buka usaha",
        correctAnswer = "Beroperasi / buka usaha",
        audioToSpeak = "营业",
        pictureOptions = listOf(
            PictureOption("u160_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u160_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u160_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s1_p2_opt2_1", "Beroperasi / buka usaha", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u160_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商业",
        targetPinyin = "shāngyè",
        targetTranslation = "Perdagangan / bisnis",
        correctAnswer = "Perdagangan / bisnis",
        audioToSpeak = "商业",
        pictureOptions = listOf(
            PictureOption("u160_s1_p2_q3_pc1_opt1", "Perdagangan / bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u160_s1_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u160_s1_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u160_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u160_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s1_p2_m3_1", "商业", "shāngyè", "Perdagangan / bisnis"),
            MatchPairItem("u160_s1_p2_m3_2", "商家", "shāngjiā", "Pedagang / pelaku usaha"),
            MatchPairItem("u160_s1_p2_m3_3", "营业", "yíngyè", "Beroperasi / buka usaha")
        )
    ),

    Exercise(
        id = "u160_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pedagang / pelaku usaha",
        sentenceWithBlank = "商家 (________)",
        targetHanzi = "商家",
        targetPinyin = "shāngjiā",
        correctAnswer = "shangjia",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "j", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "商家"
    ),

    Exercise(
        id = "u160_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beroperasi / buka usaha",
        sentenceWithBlank = "营业 (________)",
        targetHanzi = "营业",
        targetPinyin = "yíngyè",
        correctAnswer = "yingye",
        keyboardKeys = listOf("y", "i", "n", "g", "e", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "营业"
    ),

    Exercise(
        id = "u160_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 商家 都 在 做 活动。",
        targetPinyin = "Hěnduō shāngjiā dōu zài zuò huódòng.",
        targetTranslation = "Banyak pedagang sedang mengadakan promo.",
        correctAnswer = "Banyak pedagang sedang mengadakan promo.",
        audioToSpeak = "很多商家都在做活动。",
        options = listOf(
            "Banyak pedagang sedang mengadakan promo.",
            "Volume penjualan tahun ini sangat tinggi.",
            "Kakak laki-laki bekerja di bagian penjualan di perusahaan.",
            "Volume penjualan buku ini sangat bagus."
        )
    ),

    Exercise(
        id = "u160_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 饭店 周末 也 正常 营业。",
        targetPinyin = "Zhèjiā fàndiàn zhōumò yě zhèngcháng yíngyè.",
        targetTranslation = "Restoran ini juga buka seperti biasa saat akhir pekan.",
        correctAnswer = "Restoran ini juga buka seperti biasa saat akhir pekan.",
        illustrationRes = 0,
        audioToSpeak = "这家饭店周末也正常营业。",
        options = listOf(
            "Restoran ini juga buka seperti biasa saat akhir pekan.",
            "Volume penjualan buku ini sangat bagus.",
            "Supermarket hari ini sedang promo.",
            "Saya merekomendasikan buku ini."
        )
    ),

    Exercise(
        id = "u160_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak pedagang sedang mengadakan promo.",
        targetHanzi = "很多 商家 都 在 做 活动。",
        targetPinyin = "Hěnduō shāngjiā dōu zài zuò huódòng.",
        wordChips = listOf("商家:shāngjiā", "活动。:huódòng.", "都:dōu", "很多:Hěnduō", "做:zuò", "在:zài"),
        correctAnswer = "很多,商家,都,在,做,活动。",
        illustrationRes = 0,
        audioToSpeak = "很多商家都在做活动。"
    ),

    Exercise(
        id = "u160_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Restoran ini juga buka seperti biasa saat akhir pekan.",
        targetHanzi = "这家 饭店 周末 也 正常 营业。",
        targetPinyin = "Zhèjiā fàndiàn zhōumò yě zhèngcháng yíngyè.",
        wordChips = listOf("饭店:fàndiàn", "也:yě", "正常:zhèngcháng", "营业。:yíngyè.", "这家:Zhèjiā", "周末:zhōumò"),
        correctAnswer = "这家,饭店,周末,也,正常,营业。",
        audioToSpeak = "这家饭店周末也正常营业。"
    )
)
