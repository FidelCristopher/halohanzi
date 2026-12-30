package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 262 - Stage 7: Tepung Terigu & Batu Bata
 * Kosakata: 面粉 (miànfěn), 砖 (zhuān)
 */

val bab262Stage7Part1Exercises = listOf(
    Exercise(
        id = "u262_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末妈妈用面粉和鸡蛋做了香甜松饼",
        targetPinyin = "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng",
        targetTranslation = "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.",
        dialogueSpeakerText = "老街两旁是用青砖砌成的传统民居",
        dialogueSpeakerPinyin = "Lǎojiē liǎngpáng shìyòng qīngzhuān qìchéng de chuántǒng mínjū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妈妈用:māmayòng", "香甜:xiāngtián", "面粉:miànfěn", "鸡蛋:jīdàn", "做了:zuòle", "周末:Zhōumò", "松饼:sōngbǐng", "和:hé"),
        correctAnswer = "周末,妈妈用,面粉,和,鸡蛋,做了,香甜,松饼",
        audioToSpeak = "周末妈妈用面粉和鸡蛋做了香甜松饼。"
    ),
    Exercise(
        id = "u262_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老街两旁是用青砖砌成的传统民居",
        targetPinyin = "Lǎojiē liǎngpáng shìyòng qīngzhuān qìchéng de chuántǒng mínjū",
        targetTranslation = "Di kedua sisi jalan tua berdiri rumah tradisional dari batu bata abu-abu.",
        dialogueSpeakerText = "周末妈妈用面粉和鸡蛋做了香甜松饼",
        dialogueSpeakerPinyin = "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是用:shìyòng", "的:de", "民居:mínjū", "青砖:qīngzhuān", "老街:Lǎojiē", "传统:chuántǒng", "两旁:liǎngpáng", "砌成:qìchéng"),
        correctAnswer = "老街,两旁,是用,青砖,砌成,的,传统,民居",
        audioToSpeak = "老街两旁是用青砖砌成的传统民居。"
    ),
    Exercise(
        id = "u262_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末妈妈用面粉和鸡蛋做了香甜松饼",
        targetPinyin = "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng",
        targetTranslation = "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.",
        sentenceWithBlank = "____ 妈妈用 面粉 和 鸡蛋 做了 香甜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "松饼:sōngbǐng", "妈妈用:māmayòng", "香甜:xiāngtián"),
        correctAnswer = "周末,松饼",
        audioToSpeak = "周末妈妈用面粉和鸡蛋做了香甜松饼。"
    ),
    Exercise(
        id = "u262_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老街两旁是用青砖砌成的传统民居",
        targetPinyin = "Lǎojiē liǎngpáng shìyòng qīngzhuān qìchéng de chuántǒng mínjū",
        targetTranslation = "Di kedua sisi jalan tua berdiri rumah tradisional dari batu bata abu-abu.",
        sentenceWithBlank = "____ 两旁 是用 青砖 砌成 的 传统 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老街:Lǎojiē", "民居:mínjū", "是用:shìyòng", "的:de"),
        correctAnswer = "老街,民居",
        audioToSpeak = "老街两旁是用青砖砌成的传统民居。"
    ),
    Exercise(
        id = "u262_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面粉",
        targetPinyin = "miànfěn",
        targetTranslation = "tepung terigu",
        correctAnswer = "tepung terigu",
        audioToSpeak = "面粉",
        pictureOptions = listOf(
            PictureOption("u262_s7_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u262_s7_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u262_s7_p1_p1_1", "tepung terigu", "", R.drawable.art_food_bread, true),
            PictureOption("u262_s7_p1_p1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u262_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "砖",
        targetPinyin = "zhuān",
        targetTranslation = "batu bata",
        correctAnswer = "batu bata",
        audioToSpeak = "砖",
        pictureOptions = listOf(
            PictureOption("u262_s7_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u262_s7_p1_p2_1", "batu bata", "", R.drawable.art_tour_travel, true),
            PictureOption("u262_s7_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u262_s7_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u262_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s7_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u262_s7_p1_q3_pc1_opt2", "bahasa ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u262_s7_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u262_s7_p1_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u262_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s7_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u262_s7_p1_q3_pc2_opt2", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s7_p1_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u262_s7_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u262_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s7_p1_q3_1", "面粉", "miànfěn", "tepung terigu"),
            MatchPairItem("u262_s7_p1_q3_2", "砖", "zhuān", "batu bata"),
            MatchPairItem("u262_s7_p1_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s7_p1_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepung terigu",
        sentenceWithBlank = "面粉 (________)",
        targetHanzi = "面粉",
        targetPinyin = "miànfěn",
        correctAnswer = "mianfen",
        keyboardKeys = listOf("m", "i", "a", "n", "f", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "面粉"
    ),
    Exercise(
        id = "u262_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batu bata",
        sentenceWithBlank = "砖 (________)",
        targetHanzi = "砖",
        targetPinyin = "zhuān",
        correctAnswer = "zhuan",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "砖"
    ),
    Exercise(
        id = "u262_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 妈妈用 面粉 和 鸡蛋 做了 香甜 松饼",
        targetPinyin = "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng",
        targetTranslation = "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.",
        options = listOf(
            "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.",
        audioToSpeak = "周末妈妈用面粉和鸡蛋做了香甜松饼。"
    ),
    Exercise(
        id = "u262_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老街 两旁 是用 青砖 砌成 的 传统 民居",
        targetPinyin = "Lǎojiē liǎngpáng shìyòng qīngzhuān qìchéng de chuántǒng mínjū",
        targetTranslation = "Di kedua sisi jalan tua berdiri rumah tradisional dari batu bata abu-abu.",
        options = listOf(
            "Di kedua sisi jalan tua berdiri rumah tradisional dari batu bata abu-abu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di kedua sisi jalan tua berdiri rumah tradisional dari batu bata abu-abu.",
        audioToSpeak = "老街两旁是用青砖砌成的传统民居。"
    ),
    Exercise(
        id = "u262_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 妈妈用 面粉 和 鸡蛋 做了 香甜 松饼",
        targetPinyin = "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng",
        targetTranslation = "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.",
        sentenceWithBlank = "Akhir pekan Ibu membuat panekuk manis dari ________ dan telur.",
        options = listOf("tertulis", "bahasa ibu", "tepung terigu", "profil singkat"),
        correctAnswer = "tepung terigu",
        audioToSpeak = "周末妈妈用面粉和鸡蛋做了香甜松饼。"
    ),
    Exercise(
        id = "u262_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.",
        targetHanzi = "周末 妈妈用 面粉 和 鸡蛋 做了 香甜 松饼",
        targetPinyin = "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng",
        wordChips = listOf("妈妈用:māmayòng", "香甜:xiāngtián", "面粉:miànfěn", "鸡蛋:jīdàn", "做了:zuòle", "周末:Zhōumò", "松饼:sōngbǐng", "和:hé"),
        correctAnswer = "周末,妈妈用,面粉,和,鸡蛋,做了,香甜,松饼",
        illustrationRes = 0,
        audioToSpeak = "周末妈妈用面粉和鸡蛋做了香甜松饼。"
    ),
    Exercise(
        id = "u262_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di kedua sisi jalan tua berdiri rumah tradisional dari batu bata abu-abu.",
        targetHanzi = "老街 两旁 是用 青砖 砌成 的 传统 民居",
        targetPinyin = "Lǎojiē liǎngpáng shìyòng qīngzhuān qìchéng de chuántǒng mínjū",
        wordChips = listOf("是用:shìyòng", "的:de", "民居:mínjū", "青砖:qīngzhuān", "老街:Lǎojiē", "传统:chuántǒng", "两旁:liǎngpáng", "砌成:qìchéng"),
        correctAnswer = "老街,两旁,是用,青砖,砌成,的,传统,民居",
        audioToSpeak = "老街两旁是用青砖砌成的传统民居。"
    )
)

val bab262Stage7Part2Exercises = listOf(
    Exercise(
        id = "u262_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面粉",
        targetPinyin = "miànfěn",
        targetTranslation = "tepung terigu",
        correctAnswer = "tepung terigu",
        audioToSpeak = "面粉",
        pictureOptions = listOf(
            PictureOption("u262_s7_p2_p1_1", "tepung terigu", "", R.drawable.art_food_bread, true),
            PictureOption("u262_s7_p2_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u262_s7_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u262_s7_p2_p1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u262_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "砖",
        targetPinyin = "zhuān",
        targetTranslation = "batu bata",
        correctAnswer = "batu bata",
        audioToSpeak = "砖",
        pictureOptions = listOf(
            PictureOption("u262_s7_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u262_s7_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u262_s7_p2_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u262_s7_p2_p2_1", "batu bata", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u262_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s7_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u262_s7_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u262_s7_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u262_s7_p2_q3_pc1_opt4", "bahasa ibu", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u262_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s7_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u262_s7_p2_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u262_s7_p2_q3_pc2_opt4", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s7_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u262_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s7_p2_q3_1", "面粉", "miànfěn", "tepung terigu"),
            MatchPairItem("u262_s7_p2_q3_2", "砖", "zhuān", "batu bata"),
            MatchPairItem("u262_s7_p2_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s7_p2_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepung terigu",
        sentenceWithBlank = "面粉 (________)",
        targetHanzi = "面粉",
        targetPinyin = "miànfěn",
        correctAnswer = "mianfen",
        keyboardKeys = listOf("m", "i", "a", "n", "f", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "面粉"
    ),
    Exercise(
        id = "u262_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batu bata",
        sentenceWithBlank = "砖 (________)",
        targetHanzi = "砖",
        targetPinyin = "zhuān",
        correctAnswer = "zhuan",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "砖"
    ),
    Exercise(
        id = "u262_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "包 饺子 之前 先把 面粉 加水 揉成 面团",
        targetPinyin = "Bāo jiǎozi zhīqián xiānbǎ miànfěn jiāshuǐ róuchéng miàntuán",
        targetTranslation = "Sebelum membuat pangsit, uleni tepung terigu dengan air menjadi adonan.",
        options = listOf(
            "Sebelum membuat pangsit, uleni tepung terigu dengan air menjadi adonan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum membuat pangsit, uleni tepung terigu dengan air menjadi adonan.",
        audioToSpeak = "包饺子之前先把面粉加水揉成面团。"
    ),
    Exercise(
        id = "u262_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 百年 红砖 建筑 如今 成了 网红 书店",
        targetPinyin = "Zhèzuò bǎinián hóngzhuān jiànzhù rújīn chéngle wǎnghóng shūdiàn",
        targetTranslation = "Bangunan bata merah berusia seratus tahun ini kini menjadi toko buku populer.",
        options = listOf(
            "Bangunan bata merah berusia seratus tahun ini kini menjadi toko buku populer.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bangunan bata merah berusia seratus tahun ini kini menjadi toko buku populer.",
        audioToSpeak = "这座百年红砖建筑如今成了网红书店。"
    ),
    Exercise(
        id = "u262_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "包 饺子 之前 先把 面粉 加水 揉成 面团",
        targetPinyin = "Bāo jiǎozi zhīqián xiānbǎ miànfěn jiāshuǐ róuchéng miàntuán",
        targetTranslation = "Sebelum membuat pangsit, uleni tepung terigu dengan air menjadi adonan.",
        sentenceWithBlank = "Sebelum membuat pangsit, uleni ________ dengan air menjadi adonan.",
        options = listOf("bahasa ibu", "profil singkat", "tertulis", "tepung terigu"),
        correctAnswer = "tepung terigu",
        audioToSpeak = "包饺子之前先把面粉加水揉成面团。"
    ),
    Exercise(
        id = "u262_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum membuat pangsit, uleni tepung terigu dengan air menjadi adonan.",
        targetHanzi = "包 饺子 之前 先把 面粉 加水 揉成 面团",
        targetPinyin = "Bāo jiǎozi zhīqián xiānbǎ miànfěn jiāshuǐ róuchéng miàntuán",
        wordChips = listOf("先把:xiānbǎ", "包:Bāo", "面团:miàntuán", "面粉:miànfěn", "之前:zhīqián", "揉成:róuchéng", "加水:jiāshuǐ", "饺子:jiǎozi"),
        correctAnswer = "包,饺子,之前,先把,面粉,加水,揉成,面团",
        illustrationRes = 0,
        audioToSpeak = "包饺子之前先把面粉加水揉成面团。"
    ),
    Exercise(
        id = "u262_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bangunan bata merah berusia seratus tahun ini kini menjadi toko buku populer.",
        targetHanzi = "这座 百年 红砖 建筑 如今 成了 网红 书店",
        targetPinyin = "Zhèzuò bǎinián hóngzhuān jiànzhù rújīn chéngle wǎnghóng shūdiàn",
        wordChips = listOf("这座:Zhèzuò", "网红:wǎnghóng", "百年:bǎinián", "书店:shūdiàn", "如今:rújīn", "红砖:hóngzhuān", "建筑:jiànzhù", "成了:chéngle"),
        correctAnswer = "这座,百年,红砖,建筑,如今,成了,网红,书店",
        audioToSpeak = "这座百年红砖建筑如今成了网红书店。"
    )
)
