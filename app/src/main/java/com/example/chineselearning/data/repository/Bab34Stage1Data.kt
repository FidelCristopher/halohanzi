package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 34 - Stage 1: Kue, Kenyang & Haus
 * Kosakata: 蛋糕 (dàngāo), 饱 (bǎo), 渴 (kě)
 */

val bab34Stage1Part1Exercises = listOf(
    Exercise(
        id = "u34_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这块蛋糕真香",
        targetPinyin = "Zhè kuài dàngāo zhēn xiāng",
        targetTranslation = "Potongan kue ini harum sekali.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("香:xiāng", "块:kuài", "真:zhēn", "这:Zhè", "蛋糕:dàngāo"),
        correctAnswer = "这,块,蛋糕,真,香",
        audioToSpeak = "这块蛋糕真香。"
    ),
    Exercise(
        id = "u34_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经吃饱了",
        targetPinyin = "Wǒ yǐjīng chī bǎo le",
        targetTranslation = "Saya sudah kenyang.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:chī", "了:le", "已经:yǐjīng", "饱:bǎo", "我:Wǒ"),
        correctAnswer = "我,已经,吃,饱,了",
        audioToSpeak = "我已经吃饱了。"
    ),
    Exercise(
        id = "u34_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这块蛋糕真香",
        targetPinyin = "Zhè kuài dàngāo zhēn xiāng",
        targetTranslation = "Potongan kue ini harum sekali.",
        sentenceWithBlank = "____ 块 蛋糕 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "香:xiāng", "块:kuài", "真:zhēn"),
        correctAnswer = "这,香",
        audioToSpeak = "这块蛋糕真香。"
    ),
    Exercise(
        id = "u34_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经吃饱了",
        targetPinyin = "Wǒ yǐjīng chī bǎo le",
        targetTranslation = "Saya sudah kenyang.",
        sentenceWithBlank = "____ 已经 吃 饱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "吃:chī", "已经:yǐjīng"),
        correctAnswer = "我,了",
        audioToSpeak = "我已经吃饱了。"
    ),
    Exercise(
        id = "u34_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s1_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u34_s1_p1_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u34_s1_p1_p1_1", "kue tart / cake", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s1_p1_p1_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u34_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s1_p1_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u34_s1_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u34_s1_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u34_s1_p1_p2_1", "kenyang", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u34_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渴",
        targetPinyin = "kě",
        targetTranslation = "haus",
        correctAnswer = "haus",
        audioToSpeak = "渴",
        pictureOptions = listOf(
            PictureOption("u34_s1_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u34_s1_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u34_s1_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u34_s1_p1_q3_pc1_opt4", "haus", "", R.drawable.art_action_drink, true)
        )
    ),
    Exercise(
        id = "u34_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饿",
        targetPinyin = "è",
        targetTranslation = "lapar",
        correctAnswer = "lapar",
        audioToSpeak = "饿",
        pictureOptions = listOf(
            PictureOption("u34_s1_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u34_s1_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u34_s1_p1_q3_pc2_opt1", "lapar", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s1_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u34_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p1_q3_1", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s1_p1_q3_2", "饱", "bǎo", "kenyang"),
            MatchPairItem("u34_s1_p1_q3_3", "渴", "kě", "haus"),
            MatchPairItem("u34_s1_p1_q3_4", "饿", "è", "lapar")
        )
    ),
    Exercise(
        id = "u34_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kue tart / cake",
        sentenceWithBlank = "蛋糕 (________)",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        correctAnswer = "dangao",
        keyboardKeys = listOf("d", "a", "n", "g", "o", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "蛋糕"
    ),
    Exercise(
        id = "u34_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kenyang",
        sentenceWithBlank = "饱 (________)",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "饱"
    ),
    Exercise(
        id = "u34_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 块 蛋糕 真 香",
        targetPinyin = "Zhè kuài dàngāo zhēn xiāng",
        targetTranslation = "Potongan kue ini harum sekali.",
        options = listOf(
            "Potongan kue ini harum sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Potongan kue ini harum sekali.",
        audioToSpeak = "这块蛋糕真香。"
    ),
    Exercise(
        id = "u34_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 吃 饱 了",
        targetPinyin = "Wǒ yǐjīng chī bǎo le",
        targetTranslation = "Saya sudah kenyang.",
        options = listOf(
            "Saya sudah kenyang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah kenyang.",
        audioToSpeak = "我已经吃饱了。"
    ),
    Exercise(
        id = "u34_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 块 蛋糕 真 香",
        targetPinyin = "Zhè kuài dàngāo zhēn xiāng",
        targetTranslation = "Potongan kue ini harum sekali.",
        sentenceWithBlank = "Arti dari 「蛋糕」 adalah ________.",
        options = listOf("kue tart", "kenyang", "lapar", "haus"),
        correctAnswer = "kue tart",
        audioToSpeak = "这块蛋糕真香。"
    ),
    Exercise(
        id = "u34_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Potongan kue ini harum sekali.",
        targetHanzi = "这 块 蛋糕 真 香",
        targetPinyin = "Zhè kuài dàngāo zhēn xiāng",
        wordChips = listOf("香:xiāng", "块:kuài", "真:zhēn", "这:Zhè", "蛋糕:dàngāo"),
        correctAnswer = "这,块,蛋糕,真,香",
        illustrationRes = 0,
        audioToSpeak = "这块蛋糕真香。"
    ),
    Exercise(
        id = "u34_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sudah kenyang.",
        targetHanzi = "我 已经 吃 饱 了",
        targetPinyin = "Wǒ yǐjīng chī bǎo le",
        wordChips = listOf("吃:chī", "了:le", "已经:yǐjīng", "饱:bǎo", "我:Wǒ"),
        correctAnswer = "我,已经,吃,饱,了",
        audioToSpeak = "我已经吃饱了。"
    )
)

val bab34Stage1Part2Exercises = listOf(
    Exercise(
        id = "u34_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s1_p2_p1_1", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s1_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u34_s1_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u34_s1_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u34_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渴",
        targetPinyin = "kě",
        targetTranslation = "haus",
        correctAnswer = "haus",
        audioToSpeak = "渴",
        pictureOptions = listOf(
            PictureOption("u34_s1_p2_p2_1", "haus", "", R.drawable.art_action_drink, true),
            PictureOption("u34_s1_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u34_s1_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u34_s1_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u34_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s1_p2_q3_pc1_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u34_s1_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u34_s1_p2_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u34_s1_p2_q3_pc1_opt4", "kue tart / cake", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u34_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饿",
        targetPinyin = "è",
        targetTranslation = "lapar",
        correctAnswer = "lapar",
        audioToSpeak = "饿",
        pictureOptions = listOf(
            PictureOption("u34_s1_p2_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u34_s1_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u34_s1_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u34_s1_p2_q3_pc2_opt2", "lapar", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u34_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p2_q3_1", "饱", "bǎo", "kenyang"),
            MatchPairItem("u34_s1_p2_q3_2", "渴", "kě", "haus"),
            MatchPairItem("u34_s1_p2_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s1_p2_q3_4", "饿", "è", "lapar")
        )
    ),
    Exercise(
        id = "u34_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kenyang",
        sentenceWithBlank = "饱 (________)",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "饱"
    ),
    Exercise(
        id = "u34_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "haus",
        sentenceWithBlank = "渴 (________)",
        targetHanzi = "渴",
        targetPinyin = "kě",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "渴"
    ),
    Exercise(
        id = "u34_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走了 半天路 有点儿 渴想 喝口 水",
        targetPinyin = "Zǒule bàntiānlù yǒudiǎnr kěxiǎng hēkǒu shuǐ",
        targetTranslation = "Sudah lama berjalan agak haus, ingin minum seteguk air.",
        options = listOf(
            "Sudah lama berjalan agak haus, ingin minum seteguk air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah lama berjalan agak haus, ingin minum seteguk air.",
        audioToSpeak = "走了半天路有点儿渴想喝口水。"
    ),
    Exercise(
        id = "u34_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈亲手 做的 草莓 蛋糕 大家都 抢着吃",
        targetPinyin = "Māmaqīnshǒu zuòde cǎoméi dàngāo dàjiādōu qiǎngzhechī",
        targetTranslation = "Kue stroberi buatan ibu semua berebut memakannya.",
        options = listOf(
            "Kue stroberi buatan ibu semua berebut memakannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kue stroberi buatan ibu semua berebut memakannya.",
        audioToSpeak = "妈妈亲手做的草莓蛋糕大家都抢着吃。"
    ),
    Exercise(
        id = "u34_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "走了 半天路 有点儿 渴想 喝口 水",
        targetPinyin = "Zǒule bàntiānlù yǒudiǎnr kěxiǎng hēkǒu shuǐ",
        targetTranslation = "Sudah lama berjalan agak haus, ingin minum seteguk air.",
        sentenceWithBlank = "Arti dari 「饱」 adalah ________.",
        options = listOf("haus", "kue tart", "lapar", "kenyang"),
        correctAnswer = "kenyang",
        audioToSpeak = "走了半天路有点儿渴想喝口水。"
    ),
    Exercise(
        id = "u34_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah lama berjalan agak haus, ingin minum seteguk air.",
        targetHanzi = "走了 半天路 有点儿 渴想 喝口 水",
        targetPinyin = "Zǒule bàntiānlù yǒudiǎnr kěxiǎng hēkǒu shuǐ",
        wordChips = listOf("喝口:hēkǒu", "有点儿:yǒudiǎnr", "水:shuǐ", "渴想:kěxiǎng", "半天路:bàntiānlù", "走了:Zǒule"),
        correctAnswer = "走了,半天路,有点儿,渴想,喝口,水",
        illustrationRes = 0,
        audioToSpeak = "走了半天路有点儿渴想喝口水。"
    ),
    Exercise(
        id = "u34_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kue stroberi buatan ibu semua berebut memakannya.",
        targetHanzi = "妈妈亲手 做的 草莓 蛋糕 大家都 抢着吃",
        targetPinyin = "Māmaqīnshǒu zuòde cǎoméi dàngāo dàjiādōu qiǎngzhechī",
        wordChips = listOf("抢着吃:qiǎngzhechī", "蛋糕:dàngāo", "草莓:cǎoméi", "妈妈亲手:Māmaqīnshǒu", "做的:zuòde", "大家都:dàjiādōu"),
        correctAnswer = "妈妈亲手,做的,草莓,蛋糕,大家都,抢着吃",
        audioToSpeak = "妈妈亲手做的草莓蛋糕大家都抢着吃。"
    )
)
