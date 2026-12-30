package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab222Stage7Part1Exercises = listOf(
    Exercise(
        id = "u222_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "去博物馆坐地铁很方便不用倒车",
        targetPinyin = "Qù bówùguǎn zuò dìtiě hěn fāngbiàn búyòng dǎochē",
        targetTranslation = "Ke museum naik MRT sangat praktis tidak perlu transit.",
        dialogueSpeakerText = "看电影时我喜欢吃一包黄瓜味薯片",
        dialogueSpeakerPinyin = "Kàn diànyǐng shí wǒ xǐhuan chī yì bāo huángguāwèi shǔpiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("方便:fāngbiàn", "不用:búyòng", "坐:zuò", "地铁:dìtiě", "去:Qù", "很:hěn", "博物馆:bówùguǎn", "倒车:dǎochē"),
        correctAnswer = "去,博物馆,坐,地铁,很,方便,不用,倒车",
        audioToSpeak = "去博物馆坐地铁很方便不用倒车"
    ),
    Exercise(
        id = "u222_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看电影时我喜欢吃一包黄瓜味薯片",
        targetPinyin = "Kàn diànyǐng shí wǒ xǐhuan chī yì bāo huángguāwèi shǔpiàn",
        targetTranslation = "Saat menonton film saya suka makan sebungkus keripik kentang rasa timun.",
        dialogueSpeakerText = "去博物馆坐地铁很方便不用倒车",
        dialogueSpeakerPinyin = "Qù bówùguǎn zuò dìtiě hěn fāngbiàn búyòng dǎochē",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时:shí", "电影:diànyǐng", "黄瓜味:huángguāwèi", "吃:chī", "喜欢:xǐhuan", "看:Kàn", "包:bāo", "一:yì", "薯片:shǔpiàn", "我:wǒ"),
        correctAnswer = "看,电影,时,我,喜欢,吃,一,包,黄瓜味,薯片",
        audioToSpeak = "看电影时我喜欢吃一包黄瓜味薯片"
    ),
    Exercise(
        id = "u222_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "去博物馆坐地铁很方便不用倒车",
        targetPinyin = "Qù bówùguǎn zuò dìtiě hěn fāngbiàn búyòng dǎochē",
        targetTranslation = "Ke museum naik MRT sangat praktis tidak perlu transit.",
        sentenceWithBlank = "____ 博物馆 坐 地铁 很 方便 不用 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("去:Qù", "倒车:dǎochē", "方便:fāngbiàn", "不用:búyòng"),
        correctAnswer = "去,倒车",
        audioToSpeak = "去博物馆坐地铁很方便不用倒车"
    ),
    Exercise(
        id = "u222_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看电影时我喜欢吃一包黄瓜味薯片",
        targetPinyin = "Kàn diànyǐng shí wǒ xǐhuan chī yì bāo huángguāwèi shǔpiàn",
        targetTranslation = "Saat menonton film saya suka makan sebungkus keripik kentang rasa timun.",
        sentenceWithBlank = "____ 电影 时 我 喜欢 吃 一 包 黄瓜味 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看:Kàn", "薯片:shǔpiàn", "时:shí", "电影:diànyǐng"),
        correctAnswer = "看,薯片",
        audioToSpeak = "看电影时我喜欢吃一包黄瓜味薯片"
    ),
    Exercise(
        id = "u222_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒车",
        targetPinyin = "dǎochē",
        targetTranslation = "ganti kendaraan / transit",
        correctAnswer = "ganti kendaraan / transit",
        audioToSpeak = "倒车",
        pictureOptions = listOf(
            PictureOption("u222_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u222_s7_p1_opt1_1", "ganti kendaraan / transit", "", R.drawable.art_trans_car, true),
            PictureOption("u222_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u222_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u222_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薯片",
        targetPinyin = "shǔpiàn",
        targetTranslation = "keripik kentang",
        correctAnswer = "keripik kentang",
        audioToSpeak = "薯片",
        pictureOptions = listOf(
            PictureOption("u222_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u222_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u222_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u222_s7_p1_opt2_1", "keripik kentang", "", R.drawable.art_food_bread, true)
        )
    ),

    Exercise(
        id = "u222_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s7_p1_m3_1", "倒车", "dǎochē", "ganti kendaraan / transit"),
            MatchPairItem("u222_s7_p1_m3_2", "薯片", "shǔpiàn", "keripik kentang")
        )
    ),

    Exercise(
        id = "u222_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ganti kendaraan / transit",
        sentenceWithBlank = "倒车 (________)",
        targetHanzi = "倒车",
        targetPinyin = "dǎochē",
        correctAnswer = "daoche",
        keyboardKeys = listOf("d", "a", "o", "c", "h", "e", "i", "u", "n", "g", "s", "t"),
        audioToSpeak = "倒车"
    ),

    Exercise(
        id = "u222_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keripik kentang",
        sentenceWithBlank = "薯片 (________)",
        targetHanzi = "薯片",
        targetPinyin = "shǔpiàn",
        correctAnswer = "shupian",
        keyboardKeys = listOf("s", "h", "u", "p", "i", "a", "n", "e", "o", "g", "t", "l"),
        audioToSpeak = "薯片"
    ),

    Exercise(
        id = "u222_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 博物馆 坐 地铁 很 方便 不用 倒车",
        targetPinyin = "Qù bówùguǎn zuò dìtiě hěn fāngbiàn búyòng dǎochē",
        targetTranslation = "Ke museum naik MRT sangat praktis tidak perlu transit.",
        correctAnswer = "Ke museum naik MRT sangat praktis tidak perlu transit.",
        audioToSpeak = "去博物馆坐地铁很方便不用倒车",
        options = listOf(
            "Ke museum naik MRT sangat praktis tidak perlu transit.",
            "Tolong simpan kunci cadangan di tempat yang aman.",
            "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
            "Manajer menerima saran perbaikan yang diajukan tim kami."
        )
    ),

    Exercise(
        id = "u222_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看 电影 时 我 喜欢 吃 一 包 黄瓜味 薯片",
        targetPinyin = "Kàn diànyǐng shí wǒ xǐhuan chī yì bāo huángguāwèi shǔpiàn",
        targetTranslation = "Saat menonton film saya suka makan sebungkus keripik kentang rasa timun.",
        correctAnswer = "Saat menonton film saya suka makan sebungkus keripik kentang rasa timun.",
        illustrationRes = 0,
        audioToSpeak = "看电影时我喜欢吃一包黄瓜味薯片",
        options = listOf(
            "Saat menonton film saya suka makan sebungkus keripik kentang rasa timun.",
            "Kesuksesan bersumber dari akumulasi sedikit demi sedikit tiap hari.",
            "Ke museum naik MRT sangat praktis tidak perlu transit.",
            "Kita harus turun di stasiun berikutnya untuk transit jalur tiga."
        )
    ),

    Exercise(
        id = "u222_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ke museum naik MRT sangat praktis tidak perlu transit.",
        targetHanzi = "去 博物馆 坐 地铁 很 方便 不用 倒车",
        targetPinyin = "Qù bówùguǎn zuò dìtiě hěn fāngbiàn búyòng dǎochē",
        wordChips = listOf("方便:fāngbiàn", "不用:búyòng", "坐:zuò", "地铁:dìtiě", "去:Qù", "很:hěn", "博物馆:bówùguǎn", "倒车:dǎochē"),
        correctAnswer = "去,博物馆,坐,地铁,很,方便,不用,倒车",
        illustrationRes = 0,
        audioToSpeak = "去博物馆坐地铁很方便不用倒车"
    ),

    Exercise(
        id = "u222_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menonton film saya suka makan sebungkus keripik kentang rasa timun.",
        targetHanzi = "看 电影 时 我 喜欢 吃 一 包 黄瓜味 薯片",
        targetPinyin = "Kàn diànyǐng shí wǒ xǐhuan chī yì bāo huángguāwèi shǔpiàn",
        wordChips = listOf("时:shí", "电影:diànyǐng", "黄瓜味:huángguāwèi", "吃:chī", "喜欢:xǐhuan", "看:Kàn", "包:bāo", "一:yì", "薯片:shǔpiàn", "我:wǒ"),
        correctAnswer = "看,电影,时,我,喜欢,吃,一,包,黄瓜味,薯片",
        audioToSpeak = "看电影时我喜欢吃一包黄瓜味薯片"
    )
)

val bab222Stage7Part2Exercises = listOf(
    Exercise(
        id = "u222_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薯片",
        targetPinyin = "shǔpiàn",
        targetTranslation = "keripik kentang",
        correctAnswer = "keripik kentang",
        audioToSpeak = "薯片",
        pictureOptions = listOf(
            PictureOption("u222_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u222_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u222_s7_p2_opt1_1", "keripik kentang", "", R.drawable.art_food_bread, true),
            PictureOption("u222_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u222_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒车",
        targetPinyin = "dǎochē",
        targetTranslation = "ganti kendaraan / transit",
        correctAnswer = "ganti kendaraan / transit",
        audioToSpeak = "倒车",
        pictureOptions = listOf(
            PictureOption("u222_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u222_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u222_s7_p2_q2_pc1_opt3", "ganti kendaraan / transit", "", R.drawable.art_trans_car, true),
            PictureOption("u222_s7_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u222_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s7_p2_m2_1", "倒车", "dǎochē", "ganti kendaraan / transit"),
            MatchPairItem("u222_s7_p2_m2_2", "薯片", "shǔpiàn", "keripik kentang")
        )
    ),

    Exercise(
        id = "u222_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keripik kentang",
        sentenceWithBlank = "薯片 (________)",
        targetHanzi = "薯片",
        targetPinyin = "shǔpiàn",
        correctAnswer = "shupian",
        keyboardKeys = listOf("s", "h", "u", "p", "i", "a", "n", "e", "o", "g", "t", "l"),
        audioToSpeak = "薯片"
    ),

    Exercise(
        id = "u222_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 得 在 下一站 下车 倒车 换乘 三 号 线",
        targetPinyin = "Wǒmen děi zài xiàyízhàn xiàchē dǎochē huànchéng sān hào xiàn",
        targetTranslation = "Kita harus turun di stasiun berikutnya untuk transit jalur tiga.",
        correctAnswer = "Kita harus turun di stasiun berikutnya untuk transit jalur tiga.",
        audioToSpeak = "我们得在下一站下车倒车换乘三号线",
        options = listOf(
            "Kita harus turun di stasiun berikutnya untuk transit jalur tiga.",
            "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
            "Manajer menerima saran perbaikan yang diajukan tim kami.",
            "Membentuk kebiasaan menabung rutin setiap bulan sangat penting."
        )
    ),

    Exercise(
        id = "u222_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "薯片 虽然 好吃 但 晚上 别 吃 太 多",
        targetPinyin = "Shǔpiàn suīrán hǎochī dàn wǎnshang bié chī tài duō",
        targetTranslation = "Keripik kentang meski enak tapi malam hari jangan makan terlalu banyak.",
        correctAnswer = "Keripik kentang meski enak tapi malam hari jangan makan terlalu banyak.",
        illustrationRes = 0,
        audioToSpeak = "薯片虽然好吃但晚上别吃太多",
        options = listOf(
            "Keripik kentang meski enak tapi malam hari jangan makan terlalu banyak.",
            "Ke museum naik MRT sangat praktis tidak perlu transit.",
            "Saat menonton film saya suka makan sebungkus keripik kentang rasa timun.",
            "Kita harus turun di stasiun berikutnya untuk transit jalur tiga."
        )
    ),

    Exercise(
        id = "u222_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus turun di stasiun berikutnya untuk transit jalur tiga.",
        targetHanzi = "我们 得 在 下一站 下车 倒车 换乘 三 号 线",
        targetPinyin = "Wǒmen děi zài xiàyízhàn xiàchē dǎochē huànchéng sān hào xiàn",
        wordChips = listOf("我们:Wǒmen", "得:děi", "下一站:xiàyízhàn", "在:zài", "号:hào", "换乘:huànchéng", "下车:xiàchē", "倒车:dǎochē", "线:xiàn", "三:sān"),
        correctAnswer = "我们,得,在,下一站,下车,倒车,换乘,三,号,线",
        illustrationRes = 0,
        audioToSpeak = "我们得在下一站下车倒车换乘三号线"
    ),

    Exercise(
        id = "u222_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keripik kentang meski enak tapi malam hari jangan makan terlalu banyak.",
        targetHanzi = "薯片 虽然 好吃 但 晚上 别 吃 太 多",
        targetPinyin = "Shǔpiàn suīrán hǎochī dàn wǎnshang bié chī tài duō",
        wordChips = listOf("虽然:suīrán", "但:dàn", "好吃:hǎochī", "晚上:wǎnshang", "薯片:Shǔpiàn", "吃:chī", "别:bié", "太:tài", "多:duō"),
        correctAnswer = "薯片,虽然,好吃,但,晚上,别,吃,太,多",
        audioToSpeak = "薯片虽然好吃但晚上别吃太多"
    )
)
