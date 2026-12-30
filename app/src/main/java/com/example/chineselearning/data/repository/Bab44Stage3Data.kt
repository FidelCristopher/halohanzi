package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 44 - Stage 3: Jiao, Mao & Jenis
 * Kosakata: 角 (jiǎo), 毛 (máo), 种 (zhǒng)
 */

val bab44Stage3Part1Exercises = listOf(
    Exercise(
        id = "u44_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这支笔三块五毛",
        targetPinyin = "Zhèzhī bǐsān kuài wǔ máo",
        targetTranslation = "Pena ini harganya tiga yuan lima mao.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("五:wǔ", "块:kuài", "笔三:bǐsān", "毛:máo", "这支:Zhèzhī"),
        correctAnswer = "这支,笔三,块,五,毛",
        audioToSpeak = "这支笔三块五毛。"
    ),
    Exercise(
        id = "u44_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种水果特别甜",
        targetPinyin = "Zhè zhǒng shuǐguǒ tèbié tián",
        targetTranslation = "Buah jenis ini sangat manis.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("水果:shuǐguǒ", "种:zhǒng", "特别:tèbié", "甜:tián", "这:Zhè"),
        correctAnswer = "这,种,水果,特别,甜",
        audioToSpeak = "这种水果特别甜。"
    ),
    Exercise(
        id = "u44_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这支笔三块五毛",
        targetPinyin = "Zhèzhī bǐsān kuài wǔ máo",
        targetTranslation = "Pena ini harganya tiga yuan lima mao.",
        sentenceWithBlank = "____ 笔三 块 五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这支:Zhèzhī", "毛:máo", "五:wǔ", "块:kuài"),
        correctAnswer = "这支,毛",
        audioToSpeak = "这支笔三块五毛。"
    ),
    Exercise(
        id = "u44_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种水果特别甜",
        targetPinyin = "Zhè zhǒng shuǐguǒ tèbié tián",
        targetTranslation = "Buah jenis ini sangat manis.",
        sentenceWithBlank = "____ 种 水果 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "甜:tián", "水果:shuǐguǒ", "种:zhǒng"),
        correctAnswer = "这,甜",
        audioToSpeak = "这种水果特别甜。"
    ),
    Exercise(
        id = "u44_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角",
        targetPinyin = "jiǎo",
        targetTranslation = "jiao (satuan uang formal)",
        correctAnswer = "jiao (satuan uang formal)",
        audioToSpeak = "角",
        pictureOptions = listOf(
            PictureOption("u44_s3_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s3_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u44_s3_p1_p1_1", "jiao (satuan uang formal)", "", R.drawable.art_law_court, true),
            PictureOption("u44_s3_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u44_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛",
        targetPinyin = "máo",
        targetTranslation = "mao (satuan uang lisan)",
        correctAnswer = "mao (satuan uang lisan)",
        audioToSpeak = "毛",
        pictureOptions = listOf(
            PictureOption("u44_s3_p1_p2_1", "mao (satuan uang lisan)", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s3_p1_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s3_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u44_s3_p1_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u44_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u44_s3_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u44_s3_p1_q3_pc1_opt2", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s3_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u44_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s3_p1_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u44_s3_p1_q3_pc2_opt2", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s3_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u44_s3_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u44_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p1_q3_1", "角", "jiǎo", "jiao (satuan uang formal)"),
            MatchPairItem("u44_s3_p1_q3_2", "毛", "máo", "mao (satuan uang lisan)"),
            MatchPairItem("u44_s3_p1_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s3_p1_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jiao (satuan uang formal)",
        sentenceWithBlank = "角 (________)",
        targetHanzi = "角",
        targetPinyin = "jiǎo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "角"
    ),
    Exercise(
        id = "u44_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mao (satuan uang lisan)",
        sentenceWithBlank = "毛 (________)",
        targetHanzi = "毛",
        targetPinyin = "máo",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "毛"
    ),
    Exercise(
        id = "u44_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这支 笔三 块 五 毛",
        targetPinyin = "Zhèzhī bǐsān kuài wǔ máo",
        targetTranslation = "Pena ini harganya tiga yuan lima mao.",
        options = listOf(
            "Pena ini harganya tiga yuan lima mao.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pena ini harganya tiga yuan lima mao.",
        audioToSpeak = "这支笔三块五毛。"
    ),
    Exercise(
        id = "u44_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 种 水果 特别 甜",
        targetPinyin = "Zhè zhǒng shuǐguǒ tèbié tián",
        targetTranslation = "Buah jenis ini sangat manis.",
        options = listOf(
            "Buah jenis ini sangat manis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buah jenis ini sangat manis.",
        audioToSpeak = "这种水果特别甜。"
    ),
    Exercise(
        id = "u44_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这支 笔三 块 五 毛",
        targetPinyin = "Zhèzhī bǐsān kuài wǔ máo",
        targetTranslation = "Pena ini harganya tiga yuan lima mao.",
        sentenceWithBlank = "Arti dari 「角」 adalah ________.",
        options = listOf("kartu bank", "kartu kredit", "bank", "jiao (satuan uang formal)"),
        correctAnswer = "jiao (satuan uang formal)",
        audioToSpeak = "这支笔三块五毛。"
    ),
    Exercise(
        id = "u44_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pena ini harganya tiga yuan lima mao.",
        targetHanzi = "这支 笔三 块 五 毛",
        targetPinyin = "Zhèzhī bǐsān kuài wǔ máo",
        wordChips = listOf("五:wǔ", "块:kuài", "笔三:bǐsān", "毛:máo", "这支:Zhèzhī"),
        correctAnswer = "这支,笔三,块,五,毛",
        illustrationRes = 0,
        audioToSpeak = "这支笔三块五毛。"
    ),
    Exercise(
        id = "u44_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buah jenis ini sangat manis.",
        targetHanzi = "这 种 水果 特别 甜",
        targetPinyin = "Zhè zhǒng shuǐguǒ tèbié tián",
        wordChips = listOf("水果:shuǐguǒ", "种:zhǒng", "特别:tèbié", "甜:tián", "这:Zhè"),
        correctAnswer = "这,种,水果,特别,甜",
        audioToSpeak = "这种水果特别甜。"
    )
)

val bab44Stage3Part2Exercises = listOf(
    Exercise(
        id = "u44_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛",
        targetPinyin = "máo",
        targetTranslation = "mao (satuan uang lisan)",
        correctAnswer = "mao (satuan uang lisan)",
        audioToSpeak = "毛",
        pictureOptions = listOf(
            PictureOption("u44_s3_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s3_p2_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u44_s3_p2_p1_1", "mao (satuan uang lisan)", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s3_p2_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u44_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种",
        targetPinyin = "zhǒng",
        targetTranslation = "macam / jenis",
        correctAnswer = "macam / jenis",
        audioToSpeak = "种",
        pictureOptions = listOf(
            PictureOption("u44_s3_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u44_s3_p2_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u44_s3_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u44_s3_p2_p2_1", "macam / jenis", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u44_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s3_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u44_s3_p2_q3_pc1_opt3", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s3_p2_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u44_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u44_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s3_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u44_s3_p2_q3_pc2_opt3", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s3_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u44_s3_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u44_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p2_q3_1", "毛", "máo", "mao (satuan uang lisan)"),
            MatchPairItem("u44_s3_p2_q3_2", "种", "zhǒng", "macam / jenis"),
            MatchPairItem("u44_s3_p2_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s3_p2_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mao (satuan uang lisan)",
        sentenceWithBlank = "毛 (________)",
        targetHanzi = "毛",
        targetPinyin = "máo",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "毛"
    ),
    Exercise(
        id = "u44_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macam / jenis",
        sentenceWithBlank = "种 (________)",
        targetHanzi = "种",
        targetPinyin = "zhǒng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "种"
    ),
    Exercise(
        id = "u44_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 标价牌 上写着 五元八角 非常 清楚",
        targetPinyin = "Chāoshì biāojiàpái shàngxiězhe wǔyuánbājiǎo fēicháng qīngchu",
        targetTranslation = "Di label harga supermarket tertulis lima yuan delapan jiao dengan sangat jelas.",
        options = listOf(
            "Di label harga supermarket tertulis lima yuan delapan jiao dengan sangat jelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di label harga supermarket tertulis lima yuan delapan jiao dengan sangat jelas.",
        audioToSpeak = "超市标价牌上写着五元八角非常清楚。"
    ),
    Exercise(
        id = "u44_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 面包店 有十几种 口味每种 都很受 欢迎",
        targetPinyin = "Zhèjiā miànbāodiàn yǒushíjǐzhǒng kǒuwèiměizhǒng dōuhěnshòu huānyíng",
        targetTranslation = "Toko roti ini punya belasan macam rasa, setiap jenisnya sangat digemari.",
        options = listOf(
            "Toko roti ini punya belasan macam rasa, setiap jenisnya sangat digemari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko roti ini punya belasan macam rasa, setiap jenisnya sangat digemari.",
        audioToSpeak = "这家面包店有十几种口味每种都很受欢迎。"
    ),
    Exercise(
        id = "u44_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "超市 标价牌 上写着 五元八角 非常 清楚",
        targetPinyin = "Chāoshì biāojiàpái shàngxiězhe wǔyuánbājiǎo fēicháng qīngchu",
        targetTranslation = "Di label harga supermarket tertulis lima yuan delapan jiao dengan sangat jelas.",
        sentenceWithBlank = "Arti dari 「毛」 adalah ________.",
        options = listOf("mao (satuan uang lisan)", "kartu kredit", "kartu bank", "bank"),
        correctAnswer = "mao (satuan uang lisan)",
        audioToSpeak = "超市标价牌上写着五元八角非常清楚。"
    ),
    Exercise(
        id = "u44_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di label harga supermarket tertulis lima yuan delapan jiao dengan sangat jelas.",
        targetHanzi = "超市 标价牌 上写着 五元八角 非常 清楚",
        targetPinyin = "Chāoshì biāojiàpái shàngxiězhe wǔyuánbājiǎo fēicháng qīngchu",
        wordChips = listOf("超市:Chāoshì", "清楚:qīngchu", "非常:fēicháng", "上写着:shàngxiězhe", "五元八角:wǔyuánbājiǎo", "标价牌:biāojiàpái"),
        correctAnswer = "超市,标价牌,上写着,五元八角,非常,清楚",
        illustrationRes = 0,
        audioToSpeak = "超市标价牌上写着五元八角非常清楚。"
    ),
    Exercise(
        id = "u44_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toko roti ini punya belasan macam rasa, setiap jenisnya sangat digemari.",
        targetHanzi = "这家 面包店 有十几种 口味每种 都很受 欢迎",
        targetPinyin = "Zhèjiā miànbāodiàn yǒushíjǐzhǒng kǒuwèiměizhǒng dōuhěnshòu huānyíng",
        wordChips = listOf("欢迎:huānyíng", "都很受:dōuhěnshòu", "面包店:miànbāodiàn", "有十几种:yǒushíjǐzhǒng", "口味每种:kǒuwèiměizhǒng", "这家:Zhèjiā"),
        correctAnswer = "这家,面包店,有十几种,口味每种,都很受,欢迎",
        audioToSpeak = "这家面包店有十几种口味每种都很受欢迎。"
    )
)
