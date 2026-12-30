package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab116Stage2Part1Exercises = listOf(
    Exercise(
        id = "u116_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请写你的住址。",
        targetPinyin = "Qǐng xiě nǐde zhùzhǐ.",
        targetTranslation = "Tolong tulis alamat tempat tinggalmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "住址。:zhùzhǐ.", "写:xiě", "你的:nǐde"),
        correctAnswer = "请,写,你的,住址。",
        audioToSpeak = "请写你的住址。"
    ),
    Exercise(
        id = "u116_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里租金不贵。",
        targetPinyin = "Zhèlǐ zūjīn bù guì.",
        targetTranslation = "Uang sewa di sini tidak mahal.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不:bù", "这里:Zhèlǐ", "租金:zūjīn", "贵。:guì."),
        correctAnswer = "这里,租金,不,贵。",
        audioToSpeak = "这里租金不贵。"
    ),
    Exercise(
        id = "u116_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请写你的住址。",
        targetPinyin = "Qǐng xiě nǐde zhùzhǐ.",
        targetTranslation = "Tolong tulis alamat tempat tinggalmu.",
        sentenceWithBlank = "____ 写 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "住址。:zhùzhǐ.", "写:xiě", "你的:nǐde"),
        correctAnswer = "请,住址。",
        audioToSpeak = "请写你的住址。"
    ),
    Exercise(
        id = "u116_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里租金不贵。",
        targetPinyin = "Zhèlǐ zūjīn bù guì.",
        targetTranslation = "Uang sewa di sini tidak mahal.",
        sentenceWithBlank = "____ 租金 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "贵。:guì.", "不:bù", "租金:zūjīn"),
        correctAnswer = "这里,贵。",
        audioToSpeak = "这里租金不贵。"
    ),
    Exercise(
        id = "u116_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住宿",
        targetPinyin = "zhùsù",
        targetTranslation = "Menginap / penginapan",
        correctAnswer = "Menginap / penginapan",
        audioToSpeak = "住宿",
        pictureOptions = listOf(
            PictureOption("u116_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u116_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u116_s2_p1_opt1_1", "Menginap / penginapan", "", R.drawable.art_tour_hotel, true),
            PictureOption("u116_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u116_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住址",
        targetPinyin = "zhùzhǐ",
        targetTranslation = "Alamat tempat tinggal",
        correctAnswer = "Alamat tempat tinggal",
        audioToSpeak = "住址",
        pictureOptions = listOf(
            PictureOption("u116_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u116_s2_p1_opt2_1", "Alamat tempat tinggal", "", R.drawable.art_tour_hotel, true),
            PictureOption("u116_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u116_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u116_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "租金",
        targetPinyin = "zūjīn",
        targetTranslation = "Uang sewa",
        correctAnswer = "Uang sewa",
        audioToSpeak = "租金",
        pictureOptions = listOf(
            PictureOption("u116_s2_p1_q3_pc1_opt1", "Uang sewa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u116_s2_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u116_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u116_s2_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u116_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s2_p1_m3_1", "住宿", "zhùsù", "Menginap / penginapan"),
            MatchPairItem("u116_s2_p1_m3_2", "住址", "zhùzhǐ", "Alamat tempat tinggal"),
            MatchPairItem("u116_s2_p1_m3_3", "租金", "zūjīn", "Uang sewa")
        )
    ),

    Exercise(
        id = "u116_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menginap / penginapan",
        sentenceWithBlank = "住宿 (________)",
        targetHanzi = "住宿",
        targetPinyin = "zhùsù",
        correctAnswer = "zhusu",
        keyboardKeys = listOf("z", "h", "u", "s", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "住宿"
    ),

    Exercise(
        id = "u116_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alamat tempat tinggal",
        sentenceWithBlank = "住址 (________)",
        targetHanzi = "住址",
        targetPinyin = "zhùzhǐ",
        correctAnswer = "zhuzhi",
        keyboardKeys = listOf("z", "h", "u", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "住址"
    ),

    Exercise(
        id = "u116_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 写 你的 住址。",
        targetPinyin = "Qǐng xiě nǐde zhùzhǐ.",
        targetTranslation = "Tolong tulis alamat tempat tinggalmu.",
        correctAnswer = "Tolong tulis alamat tempat tinggalmu.",
        audioToSpeak = "请写你的住址。",
        options = listOf(
            "Tolong tulis alamat tempat tinggalmu.",
            "Besok kami menginap di hotel ini.",
            "Uang sewa setiap bulan adalah dua ribu yuan.",
            "Kamar tidur saya sangat bersih."
        )
    ),

    Exercise(
        id = "u116_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 租金 不 贵。",
        targetPinyin = "Zhèlǐ zūjīn bù guì.",
        targetTranslation = "Uang sewa di sini tidak mahal.",
        correctAnswer = "Uang sewa di sini tidak mahal.",
        illustrationRes = 0,
        audioToSpeak = "这里租金不贵。",
        options = listOf(
            "Uang sewa di sini tidak mahal.",
            "Ayah membaca buku di ruang baca.",
            "Ibu suka minum teh di balkon.",
            "Rumah ini memiliki dua kamar tidur."
        )
    ),

    Exercise(
        id = "u116_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tulis alamat tempat tinggalmu.",
        targetHanzi = "请 写 你的 住址。",
        targetPinyin = "Qǐng xiě nǐde zhùzhǐ.",
        wordChips = listOf("请:Qǐng", "住址。:zhùzhǐ.", "写:xiě", "你的:nǐde"),
        correctAnswer = "请,写,你的,住址。",
        illustrationRes = 0,
        audioToSpeak = "请写你的住址。"
    ),

    Exercise(
        id = "u116_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Uang sewa di sini tidak mahal.",
        targetHanzi = "这里 租金 不 贵。",
        targetPinyin = "Zhèlǐ zūjīn bù guì.",
        wordChips = listOf("不:bù", "这里:Zhèlǐ", "租金:zūjīn", "贵。:guì."),
        correctAnswer = "这里,租金,不,贵。",
        audioToSpeak = "这里租金不贵。"
    )
)

val bab116Stage2Part2Exercises = listOf(
    Exercise(
        id = "u116_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住址",
        targetPinyin = "zhùzhǐ",
        targetTranslation = "Alamat tempat tinggal",
        correctAnswer = "Alamat tempat tinggal",
        audioToSpeak = "住址",
        pictureOptions = listOf(
            PictureOption("u116_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u116_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u116_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u116_s2_p2_opt1_1", "Alamat tempat tinggal", "", R.drawable.art_tour_hotel, true)
        )
    ),

    Exercise(
        id = "u116_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "租金",
        targetPinyin = "zūjīn",
        targetTranslation = "Uang sewa",
        correctAnswer = "Uang sewa",
        audioToSpeak = "租金",
        pictureOptions = listOf(
            PictureOption("u116_s2_p2_opt2_1", "Uang sewa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u116_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u116_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u116_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u116_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住宿",
        targetPinyin = "zhùsù",
        targetTranslation = "Menginap / penginapan",
        correctAnswer = "Menginap / penginapan",
        audioToSpeak = "住宿",
        pictureOptions = listOf(
            PictureOption("u116_s2_p2_q3_pc1_opt3", "Menginap / penginapan", "", R.drawable.art_tour_hotel, true),
            PictureOption("u116_s2_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u116_s2_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u116_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u116_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s2_p2_m3_1", "住宿", "zhùsù", "Menginap / penginapan"),
            MatchPairItem("u116_s2_p2_m3_2", "住址", "zhùzhǐ", "Alamat tempat tinggal"),
            MatchPairItem("u116_s2_p2_m3_3", "租金", "zūjīn", "Uang sewa")
        )
    ),

    Exercise(
        id = "u116_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alamat tempat tinggal",
        sentenceWithBlank = "住址 (________)",
        targetHanzi = "住址",
        targetPinyin = "zhùzhǐ",
        correctAnswer = "zhuzhi",
        keyboardKeys = listOf("z", "h", "u", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "住址"
    ),

    Exercise(
        id = "u116_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Uang sewa",
        sentenceWithBlank = "租金 (________)",
        targetHanzi = "租金",
        targetPinyin = "zūjīn",
        correctAnswer = "zujin",
        keyboardKeys = listOf("z", "u", "j", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "租金"
    ),

    Exercise(
        id = "u116_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 明天 在 这家 酒店 住宿。",
        targetPinyin = "Wǒmen míngtiān zài zhèjiā jiǔdiàn zhùsù.",
        targetTranslation = "Besok kami menginap di hotel ini.",
        correctAnswer = "Besok kami menginap di hotel ini.",
        audioToSpeak = "我们明天在这家酒店住宿。",
        options = listOf(
            "Besok kami menginap di hotel ini.",
            "Uang sewa setiap bulan adalah dua ribu yuan.",
            "Kamar tidur saya sangat bersih.",
            "Ayah membaca buku di ruang baca."
        )
    ),

    Exercise(
        id = "u116_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个月 的 租金 是 两千 块。",
        targetPinyin = "Měigèyuè de zūjīn shì liǎngqiān kuài.",
        targetTranslation = "Uang sewa setiap bulan adalah dua ribu yuan.",
        correctAnswer = "Uang sewa setiap bulan adalah dua ribu yuan.",
        illustrationRes = 0,
        audioToSpeak = "每个月的租金是两千块。",
        options = listOf(
            "Uang sewa setiap bulan adalah dua ribu yuan.",
            "Ibu suka minum teh di balkon.",
            "Rumah ini memiliki dua kamar tidur.",
            "Dinding ini sangat putih."
        )
    ),

    Exercise(
        id = "u116_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok kami menginap di hotel ini.",
        targetHanzi = "我们 明天 在 这家 酒店 住宿。",
        targetPinyin = "Wǒmen míngtiān zài zhèjiā jiǔdiàn zhùsù.",
        wordChips = listOf("住宿。:zhùsù.", "在:zài", "酒店:jiǔdiàn", "这家:zhèjiā", "明天:míngtiān", "我们:Wǒmen"),
        correctAnswer = "我们,明天,在,这家,酒店,住宿。",
        illustrationRes = 0,
        audioToSpeak = "我们明天在这家酒店住宿。"
    ),

    Exercise(
        id = "u116_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Uang sewa setiap bulan adalah dua ribu yuan.",
        targetHanzi = "每个月 的 租金 是 两千 块。",
        targetPinyin = "Měigèyuè de zūjīn shì liǎngqiān kuài.",
        wordChips = listOf("两千:liǎngqiān", "是:shì", "的:de", "块。:kuài.", "每个月:Měigèyuè", "租金:zūjīn"),
        correctAnswer = "每个月,的,租金,是,两千,块。",
        audioToSpeak = "每个月的租金是两千块。"
    )
)
