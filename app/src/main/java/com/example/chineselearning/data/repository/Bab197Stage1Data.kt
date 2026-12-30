package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab197Stage1Part1Exercises = listOf(
    Exercise(
        id = "u197_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老百姓最关心的就是衣食住行",
        targetPinyin = "Lǎobǎixìng zuì guānxīn de jiùshì yīshízhùxíng",
        targetTranslation = "Yang paling diperhatikan warga adalah kebutuhan pokok sehari-hari.",
        dialogueSpeakerText = "这家店的家居用品风格很简约",
        dialogueSpeakerPinyin = "Zhè jiā diàn de jiājū yòngpǐn fēnggé hěn jiǎnyuē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("最:zuì", "的:de", "关心:guānxīn", "就是:jiùshì", "衣食住行:yīshízhùxíng", "老百姓:Lǎobǎixìng"),
        correctAnswer = "老百姓,最,关心,的,就是,衣食住行",
        audioToSpeak = "老百姓最关心的就是衣食住行"
    ),
    Exercise(
        id = "u197_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店的家居用品风格很简约",
        targetPinyin = "Zhè jiā diàn de jiājū yòngpǐn fēnggé hěn jiǎnyuē",
        targetTranslation = "Perlengkapan rumah toko ini bergaya sangat minimalis.",
        dialogueSpeakerText = "老百姓最关心的就是衣食住行",
        dialogueSpeakerPinyin = "Lǎobǎixìng zuì guānxīn de jiùshì yīshízhùxíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "的:de", "家居:jiājū", "风格:fēnggé", "简约:jiǎnyuē", "家:jiā", "用品:yòngpǐn", "很:hěn", "店:diàn"),
        correctAnswer = "这,家,店,的,家居,用品,风格,很,简约",
        audioToSpeak = "这家店的家居用品风格很简约"
    ),
    Exercise(
        id = "u197_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老百姓最关心的就是衣食住行",
        targetPinyin = "Lǎobǎixìng zuì guānxīn de jiùshì yīshízhùxíng",
        targetTranslation = "Yang paling diperhatikan warga adalah kebutuhan pokok sehari-hari.",
        sentenceWithBlank = "____ 最 关心 的 就是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老百姓:Lǎobǎixìng", "衣食住行:yīshízhùxíng", "最:zuì", "的:de"),
        correctAnswer = "老百姓,衣食住行",
        audioToSpeak = "老百姓最关心的就是衣食住行"
    ),
    Exercise(
        id = "u197_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店的家居用品风格很简约",
        targetPinyin = "Zhè jiā diàn de jiājū yòngpǐn fēnggé hěn jiǎnyuē",
        targetTranslation = "Perlengkapan rumah toko ini bergaya sangat minimalis.",
        sentenceWithBlank = "____ 家 店 的 家居 用品 风格 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "简约:jiǎnyuē", "的:de", "家居:jiājū"),
        correctAnswer = "这,简约",
        audioToSpeak = "这家店的家居用品风格很简约"
    ),
    Exercise(
        id = "u197_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衣食住行",
        targetPinyin = "yīshízhùxíng",
        targetTranslation = "sandang pangan papan transp.",
        correctAnswer = "sandang pangan papan transp.",
        audioToSpeak = "衣食住行",
        pictureOptions = listOf(
            PictureOption("u197_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u197_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u197_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u197_s1_p1_opt1_1", "sandang pangan papan transp.", "", R.drawable.art_food_restaurant, true)
        )
    ),

    Exercise(
        id = "u197_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家居",
        targetPinyin = "jiājū",
        targetTranslation = "perabot / kehidupan rumah",
        correctAnswer = "perabot / kehidupan rumah",
        audioToSpeak = "家居",
        pictureOptions = listOf(
            PictureOption("u197_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u197_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u197_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u197_s1_p1_opt2_1", "perabot / kehidupan rumah", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u197_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住宅",
        targetPinyin = "zhùzhái",
        targetTranslation = "rumah tinggal / hunian",
        correctAnswer = "rumah tinggal / hunian",
        audioToSpeak = "住宅",
        pictureOptions = listOf(
            PictureOption("u197_s1_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u197_s1_p1_q3_pc1_opt2", "rumah tinggal / hunian", "", R.drawable.art_fam_home, true),
            PictureOption("u197_s1_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u197_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u197_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s1_p1_m3_1", "衣食住行", "yīshízhùxíng", "sandang pangan papan transp."),
            MatchPairItem("u197_s1_p1_m3_2", "家居", "jiājū", "perabot / kehidupan rumah"),
            MatchPairItem("u197_s1_p1_m3_3", "住宅", "zhùzhái", "rumah tinggal / hunian")
        )
    ),

    Exercise(
        id = "u197_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sandang pangan papan transp.",
        sentenceWithBlank = "衣食住行 (________)",
        targetHanzi = "衣食住行",
        targetPinyin = "yīshízhùxíng",
        correctAnswer = "yishizhuxing",
        keyboardKeys = listOf("y", "i", "s", "h", "z", "u", "x", "n", "g", "a", "e", "o"),
        audioToSpeak = "衣食住行"
    ),

    Exercise(
        id = "u197_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perabot / kehidupan rumah",
        sentenceWithBlank = "家居 (________)",
        targetHanzi = "家居",
        targetPinyin = "jiājū",
        correctAnswer = "jiaju",
        keyboardKeys = listOf("j", "i", "a", "u", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "家居"
    ),

    Exercise(
        id = "u197_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老百姓 最 关心 的 就是 衣食住行",
        targetPinyin = "Lǎobǎixìng zuì guānxīn de jiùshì yīshízhùxíng",
        targetTranslation = "Yang paling diperhatikan warga adalah kebutuhan pokok sehari-hari.",
        correctAnswer = "Yang paling diperhatikan warga adalah kebutuhan pokok sehari-hari.",
        audioToSpeak = "老百姓最关心的就是衣食住行",
        options = listOf(
            "Yang paling diperhatikan warga adalah kebutuhan pokok sehari-hari.",
            "Saya paling suka makan masakan rumahan buatan ibu.",
            "Jam dua belas siang adalah jam sibuk bersantap di restoran.",
            "Di taman tersedia mesin air minum gratis."
        )
    ),

    Exercise(
        id = "u197_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 店 的 家居 用品 风格 很 简约",
        targetPinyin = "Zhè jiā diàn de jiājū yòngpǐn fēnggé hěn jiǎnyuē",
        targetTranslation = "Perlengkapan rumah toko ini bergaya sangat minimalis.",
        correctAnswer = "Perlengkapan rumah toko ini bergaya sangat minimalis.",
        illustrationRes = 0,
        audioToSpeak = "这家店的家居用品风格很简约",
        options = listOf(
            "Perlengkapan rumah toko ini bergaya sangat minimalis.",
            "Di taman tersedia mesin air minum gratis.",
            "Selamat menikmati santapan di ruang makan para tamu.",
            "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga."
        )
    ),

    Exercise(
        id = "u197_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Yang paling diperhatikan warga adalah kebutuhan pokok sehari-hari.",
        targetHanzi = "老百姓 最 关心 的 就是 衣食住行",
        targetPinyin = "Lǎobǎixìng zuì guānxīn de jiùshì yīshízhùxíng",
        wordChips = listOf("最:zuì", "的:de", "关心:guānxīn", "就是:jiùshì", "衣食住行:yīshízhùxíng", "老百姓:Lǎobǎixìng"),
        correctAnswer = "老百姓,最,关心,的,就是,衣食住行",
        illustrationRes = 0,
        audioToSpeak = "老百姓最关心的就是衣食住行"
    ),

    Exercise(
        id = "u197_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perlengkapan rumah toko ini bergaya sangat minimalis.",
        targetHanzi = "这 家 店 的 家居 用品 风格 很 简约",
        targetPinyin = "Zhè jiā diàn de jiājū yòngpǐn fēnggé hěn jiǎnyuē",
        wordChips = listOf("这:Zhè", "的:de", "家居:jiājū", "风格:fēnggé", "简约:jiǎnyuē", "家:jiā", "用品:yòngpǐn", "很:hěn", "店:diàn"),
        correctAnswer = "这,家,店,的,家居,用品,风格,很,简约",
        audioToSpeak = "这家店的家居用品风格很简约"
    )
)

val bab197Stage1Part2Exercises = listOf(
    Exercise(
        id = "u197_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家居",
        targetPinyin = "jiājū",
        targetTranslation = "perabot / kehidupan rumah",
        correctAnswer = "perabot / kehidupan rumah",
        audioToSpeak = "家居",
        pictureOptions = listOf(
            PictureOption("u197_s1_p2_opt1_1", "perabot / kehidupan rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u197_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u197_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u197_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u197_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住宅",
        targetPinyin = "zhùzhái",
        targetTranslation = "rumah tinggal / hunian",
        correctAnswer = "rumah tinggal / hunian",
        audioToSpeak = "住宅",
        pictureOptions = listOf(
            PictureOption("u197_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u197_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u197_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u197_s1_p2_opt2_1", "rumah tinggal / hunian", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u197_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衣食住行",
        targetPinyin = "yīshízhùxíng",
        targetTranslation = "sandang pangan papan transp.",
        correctAnswer = "sandang pangan papan transp.",
        audioToSpeak = "衣食住行",
        pictureOptions = listOf(
            PictureOption("u197_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u197_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u197_s1_p2_q3_pc1_opt3", "sandang pangan papan transp.", "", R.drawable.art_food_restaurant, true),
            PictureOption("u197_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u197_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s1_p2_m3_1", "衣食住行", "yīshízhùxíng", "sandang pangan papan transp."),
            MatchPairItem("u197_s1_p2_m3_2", "家居", "jiājū", "perabot / kehidupan rumah"),
            MatchPairItem("u197_s1_p2_m3_3", "住宅", "zhùzhái", "rumah tinggal / hunian")
        )
    ),

    Exercise(
        id = "u197_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perabot / kehidupan rumah",
        sentenceWithBlank = "家居 (________)",
        targetHanzi = "家居",
        targetPinyin = "jiājū",
        correctAnswer = "jiaju",
        keyboardKeys = listOf("j", "i", "a", "u", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "家居"
    ),

    Exercise(
        id = "u197_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah tinggal / hunian",
        sentenceWithBlank = "住宅 (________)",
        targetHanzi = "住宅",
        targetPinyin = "zhùzhái",
        correctAnswer = "zhuzhai",
        keyboardKeys = listOf("z", "h", "u", "a", "i", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "住宅"
    ),

    Exercise(
        id = "u197_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 住宅 小区 绿化 做 得 真 好",
        targetPinyin = "Zhè piàn zhùzhái xiǎoqū lǜhuà zuò de zhēn hǎo",
        targetTranslation = "Penghijauan kompleks hunian ini sangat bagus.",
        correctAnswer = "Penghijauan kompleks hunian ini sangat bagus.",
        audioToSpeak = "这片住宅小区绿化做得真好",
        options = listOf(
            "Penghijauan kompleks hunian ini sangat bagus.",
            "Jam dua belas siang adalah jam sibuk bersantap di restoran.",
            "Di taman tersedia mesin air minum gratis.",
            "Selamat menikmati santapan di ruang makan para tamu."
        )
    ),

    Exercise(
        id = "u197_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "手机 支付 方便 了 大家 的 衣食住行",
        targetPinyin = "Shǒujī zhīfù fāngbiàn le dàjiā de yīshízhùxíng",
        targetTranslation = "Pembayaran ponsel memudahkan kebutuhan harian semua orang.",
        correctAnswer = "Pembayaran ponsel memudahkan kebutuhan harian semua orang.",
        illustrationRes = 0,
        audioToSpeak = "手机支付方便了大家的衣食住行",
        options = listOf(
            "Pembayaran ponsel memudahkan kebutuhan harian semua orang.",
            "Selamat menikmati santapan di ruang makan para tamu.",
            "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
            "Di halaman kampung masih ada sebuah sumur tua."
        )
    ),

    Exercise(
        id = "u197_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penghijauan kompleks hunian ini sangat bagus.",
        targetHanzi = "这 片 住宅 小区 绿化 做 得 真 好",
        targetPinyin = "Zhè piàn zhùzhái xiǎoqū lǜhuà zuò de zhēn hǎo",
        wordChips = listOf("好:hǎo", "住宅:zhùzhái", "得:de", "真:zhēn", "做:zuò", "这:Zhè", "片:piàn", "绿化:lǜhuà", "小区:xiǎoqū"),
        correctAnswer = "这,片,住宅,小区,绿化,做,得,真,好",
        illustrationRes = 0,
        audioToSpeak = "这片住宅小区绿化做得真好"
    ),

    Exercise(
        id = "u197_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pembayaran ponsel memudahkan kebutuhan harian semua orang.",
        targetHanzi = "手机 支付 方便 了 大家 的 衣食住行",
        targetPinyin = "Shǒujī zhīfù fāngbiàn le dàjiā de yīshízhùxíng",
        wordChips = listOf("了:le", "衣食住行:yīshízhùxíng", "大家:dàjiā", "手机:Shǒujī", "的:de", "方便:fāngbiàn", "支付:zhīfù"),
        correctAnswer = "手机,支付,方便,了,大家,的,衣食住行",
        audioToSpeak = "手机支付方便了大家的衣食住行"
    )
)
