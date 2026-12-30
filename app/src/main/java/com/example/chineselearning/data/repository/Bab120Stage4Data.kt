package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab120Stage4Part1Exercises = listOf(
    Exercise(
        id = "u120_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "电影画面很美。",
        targetPinyin = "Diànyǐng huàmiàn hěn měi.",
        targetTranslation = "Gambar filmnya sangat indah.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电影:Diànyǐng", "画面:huàmiàn", "很:hěn", "美。:měi."),
        correctAnswer = "电影,画面,很,美。",
        audioToSpeak = "电影画面很美。"
    ),
    Exercise(
        id = "u120_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个房间面积很大。",
        targetPinyin = "Zhège fángjiān miànjī hěn dà.",
        targetTranslation = "Luas kamar ini sangat besar.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "房间:fángjiān", "面积:miànjī", "很:hěn", "大。:dà."),
        correctAnswer = "这个,房间,面积,很,大。",
        audioToSpeak = "这个房间面积很大。"
    ),
    Exercise(
        id = "u120_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "电影画面很美。",
        targetPinyin = "Diànyǐng huàmiàn hěn měi.",
        targetTranslation = "Gambar filmnya sangat indah.",
        sentenceWithBlank = "____ 画面 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("电影:Diànyǐng", "美。:měi.", "画面:huàmiàn", "很:hěn"),
        correctAnswer = "电影,美。",
        audioToSpeak = "电影画面很美。"
    ),
    Exercise(
        id = "u120_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个房间面积很大。",
        targetPinyin = "Zhège fángjiān miànjī hěn dà.",
        targetTranslation = "Luas kamar ini sangat besar.",
        sentenceWithBlank = "____ 房间 面积 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "大。:dà.", "房间:fángjiān", "面积:miànjī"),
        correctAnswer = "这个,大。",
        audioToSpeak = "这个房间面积很大。"
    ),
    Exercise(
        id = "u120_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画面",
        targetPinyin = "huàmiàn",
        targetTranslation = "Gambar / adegan / layar",
        correctAnswer = "Gambar / adegan / layar",
        audioToSpeak = "画面",
        pictureOptions = listOf(
            PictureOption("u120_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u120_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u120_s4_p1_opt1_1", "Gambar / adegan / layar", "", R.drawable.art_digi_camera, true),
            PictureOption("u120_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u120_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显示",
        targetPinyin = "xiǎnshì",
        targetTranslation = "Menampilkan / menunjukkan",
        correctAnswer = "Menampilkan / menunjukkan",
        audioToSpeak = "显示",
        pictureOptions = listOf(
            PictureOption("u120_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u120_s4_p1_opt2_1", "Menampilkan / menunjukkan", "", R.drawable.art_digi_camera, true),
            PictureOption("u120_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u120_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u120_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面积",
        targetPinyin = "miànjī",
        targetTranslation = "Luas area",
        correctAnswer = "Luas area",
        audioToSpeak = "面积",
        pictureOptions = listOf(
            PictureOption("u120_s4_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u120_s4_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u120_s4_p1_q3_pc1_opt4", "Luas area", "", R.drawable.art_food_noodles, true),
            PictureOption("u120_s4_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u120_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s4_p1_m3_1", "画面", "huàmiàn", "Gambar / adegan / layar"),
            MatchPairItem("u120_s4_p1_m3_2", "显示", "xiǎnshì", "Menampilkan / menunjukkan"),
            MatchPairItem("u120_s4_p1_m3_3", "面积", "miànjī", "Luas area")
        )
    ),

    Exercise(
        id = "u120_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gambar / adegan / layar",
        sentenceWithBlank = "画面 (________)",
        targetHanzi = "画面",
        targetPinyin = "huàmiàn",
        correctAnswer = "huamian",
        keyboardKeys = listOf("h", "u", "a", "m", "i", "n", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "画面"
    ),

    Exercise(
        id = "u120_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menampilkan / menunjukkan",
        sentenceWithBlank = "显示 (________)",
        targetHanzi = "显示",
        targetPinyin = "xiǎnshì",
        correctAnswer = "xianshi",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "显示"
    ),

    Exercise(
        id = "u120_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电影 画面 很 美。",
        targetPinyin = "Diànyǐng huàmiàn hěn měi.",
        targetTranslation = "Gambar filmnya sangat indah.",
        correctAnswer = "Gambar filmnya sangat indah.",
        audioToSpeak = "电影画面很美。",
        options = listOf(
            "Gambar filmnya sangat indah.",
            "Adik laki-laki memecahkan gelas.",
            "Dia memecahkan rekor lari sekolah.",
            "Suara dering telepon tiba-tiba menyela obrolan kami."
        )
    ),

    Exercise(
        id = "u120_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 房间 面积 很 大。",
        targetPinyin = "Zhège fángjiān miànjī hěn dà.",
        targetTranslation = "Luas kamar ini sangat besar.",
        correctAnswer = "Luas kamar ini sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "这个房间面积很大。",
        options = listOf(
            "Luas kamar ini sangat besar.",
            "Seberapa besar luas taman ini?",
            "Kakek bisa menulis menggunakan kuas kaligrafi.",
            "Tolong pinjami saya sebuah penghapus."
        )
    ),

    Exercise(
        id = "u120_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gambar filmnya sangat indah.",
        targetHanzi = "电影 画面 很 美。",
        targetPinyin = "Diànyǐng huàmiàn hěn měi.",
        wordChips = listOf("电影:Diànyǐng", "画面:huàmiàn", "很:hěn", "美。:měi."),
        correctAnswer = "电影,画面,很,美。",
        illustrationRes = 0,
        audioToSpeak = "电影画面很美。"
    ),

    Exercise(
        id = "u120_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Luas kamar ini sangat besar.",
        targetHanzi = "这个 房间 面积 很 大。",
        targetPinyin = "Zhège fángjiān miànjī hěn dà.",
        wordChips = listOf("这个:Zhège", "房间:fángjiān", "面积:miànjī", "很:hěn", "大。:dà."),
        correctAnswer = "这个,房间,面积,很,大。",
        audioToSpeak = "这个房间面积很大。"
    )
)

val bab120Stage4Part2Exercises = listOf(
    Exercise(
        id = "u120_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显示",
        targetPinyin = "xiǎnshì",
        targetTranslation = "Menampilkan / menunjukkan",
        correctAnswer = "Menampilkan / menunjukkan",
        audioToSpeak = "显示",
        pictureOptions = listOf(
            PictureOption("u120_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u120_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u120_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u120_s4_p2_opt1_1", "Menampilkan / menunjukkan", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u120_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面积",
        targetPinyin = "miànjī",
        targetTranslation = "Luas area",
        correctAnswer = "Luas area",
        audioToSpeak = "面积",
        pictureOptions = listOf(
            PictureOption("u120_s4_p2_opt2_1", "Luas area", "", R.drawable.art_food_noodles, true),
            PictureOption("u120_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u120_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u120_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u120_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画面",
        targetPinyin = "huàmiàn",
        targetTranslation = "Gambar / adegan / layar",
        correctAnswer = "Gambar / adegan / layar",
        audioToSpeak = "画面",
        pictureOptions = listOf(
            PictureOption("u120_s4_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u120_s4_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u120_s4_p2_q3_pc1_opt2", "Gambar / adegan / layar", "", R.drawable.art_digi_camera, true),
            PictureOption("u120_s4_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u120_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s4_p2_m3_1", "画面", "huàmiàn", "Gambar / adegan / layar"),
            MatchPairItem("u120_s4_p2_m3_2", "显示", "xiǎnshì", "Menampilkan / menunjukkan"),
            MatchPairItem("u120_s4_p2_m3_3", "面积", "miànjī", "Luas area")
        )
    ),

    Exercise(
        id = "u120_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menampilkan / menunjukkan",
        sentenceWithBlank = "显示 (________)",
        targetHanzi = "显示",
        targetPinyin = "xiǎnshì",
        correctAnswer = "xianshi",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "显示"
    ),

    Exercise(
        id = "u120_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luas area",
        sentenceWithBlank = "面积 (________)",
        targetHanzi = "面积",
        targetPinyin = "miànjī",
        correctAnswer = "mianji",
        keyboardKeys = listOf("m", "i", "a", "n", "j", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "面积"
    ),

    Exercise(
        id = "u120_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 屏幕上 显示 今天 有 雨。",
        targetPinyin = "Shǒujī píngmùshàng xiǎnshì jīntiān yǒu yǔ.",
        targetTranslation = "Layar ponsel menampilkan bahwa hari ini akan hujan.",
        correctAnswer = "Layar ponsel menampilkan bahwa hari ini akan hujan.",
        audioToSpeak = "手机屏幕上显示今天有雨。",
        options = listOf(
            "Layar ponsel menampilkan bahwa hari ini akan hujan.",
            "Dia memecahkan rekor lari sekolah.",
            "Suara dering telepon tiba-tiba menyela obrolan kami.",
            "Gambar filmnya sangat indah."
        )
    ),

    Exercise(
        id = "u120_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 公园的 面积 有 多 大？",
        targetPinyin = "Zhège gōngyuánde miànjī yǒu duō dà?",
        targetTranslation = "Seberapa besar luas taman ini?",
        correctAnswer = "Seberapa besar luas taman ini?",
        illustrationRes = 0,
        audioToSpeak = "这个公园的面积有多大？",
        options = listOf(
            "Seberapa besar luas taman ini?",
            "Kakek bisa menulis menggunakan kuas kaligrafi.",
            "Tolong pinjami saya sebuah penghapus.",
            "Dia adalah sekretaris baru manajer kami."
        )
    ),

    Exercise(
        id = "u120_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Layar ponsel menampilkan bahwa hari ini akan hujan.",
        targetHanzi = "手机 屏幕上 显示 今天 有 雨。",
        targetPinyin = "Shǒujī píngmùshàng xiǎnshì jīntiān yǒu yǔ.",
        wordChips = listOf("显示:xiǎnshì", "今天:jīntiān", "雨。:yǔ.", "屏幕上:píngmùshàng", "手机:Shǒujī", "有:yǒu"),
        correctAnswer = "手机,屏幕上,显示,今天,有,雨。",
        illustrationRes = 0,
        audioToSpeak = "手机屏幕上显示今天有雨。"
    ),

    Exercise(
        id = "u120_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seberapa besar luas taman ini?",
        targetHanzi = "这个 公园的 面积 有 多 大？",
        targetPinyin = "Zhège gōngyuánde miànjī yǒu duō dà?",
        wordChips = listOf("大？:dà?", "多:duō", "有:yǒu", "这个:Zhège", "公园的:gōngyuánde", "面积:miànjī"),
        correctAnswer = "这个,公园的,面积,有,多,大？",
        audioToSpeak = "这个公园的面积有多大？"
    )
)
