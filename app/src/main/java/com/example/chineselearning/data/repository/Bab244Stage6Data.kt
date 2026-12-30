package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 244 - Stage 6: Berpendapat, Tersebut & Memungut
 * Kosakata: 主张 (zhǔzhāng), 该 (gāi), 拾 (shí)
 */

val bab244Stage6Part1Exercises = listOf(
    Exercise(
        id = "u244_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我主张周末出门运动别总宅在家",
        targetPinyin = "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā",
        targetTranslation = "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.",
        dialogueSpeakerText = "该公园每天早上六点准时免费开放",
        dialogueSpeakerPinyin = "Gāi gōngyuán měitiān zǎoshang liùdiǎn zhǔnshí miǎnfèi kāifàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("出门:chūmén", "宅在家:zháizàijiā", "我:Wǒ", "主张:zhǔzhāng", "别:bié", "运动:yùndòng", "总:zǒng", "周末:zhōumò"),
        correctAnswer = "我,主张,周末,出门,运动,别,总,宅在家",
        audioToSpeak = "我主张周末出门运动别总宅在家。"
    ),
    Exercise(
        id = "u244_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "该公园每天早上六点准时免费开放",
        targetPinyin = "Gāi gōngyuán měitiān zǎoshang liùdiǎn zhǔnshí miǎnfèi kāifàng",
        targetTranslation = "Taman tersebut setiap pagi pukul enam dibuka gratis tepat waktu.",
        dialogueSpeakerText = "我主张周末出门运动别总宅在家",
        dialogueSpeakerPinyin = "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开放:kāifàng", "免费:miǎnfèi", "早上:zǎoshang", "每天:měitiān", "六点:liùdiǎn", "该:Gāi", "公园:gōngyuán", "准时:zhǔnshí"),
        correctAnswer = "该,公园,每天,早上,六点,准时,免费,开放",
        audioToSpeak = "该公园每天早上六点准时免费开放。"
    ),
    Exercise(
        id = "u244_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我主张周末出门运动别总宅在家",
        targetPinyin = "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā",
        targetTranslation = "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.",
        sentenceWithBlank = "____ 主张 周末 出门 运动 别 总 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "宅在家:zháizàijiā", "出门:chūmén", "主张:zhǔzhāng"),
        correctAnswer = "我,宅在家",
        audioToSpeak = "我主张周末出门运动别总宅在家。"
    ),
    Exercise(
        id = "u244_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "该公园每天早上六点准时免费开放",
        targetPinyin = "Gāi gōngyuán měitiān zǎoshang liùdiǎn zhǔnshí miǎnfèi kāifàng",
        targetTranslation = "Taman tersebut setiap pagi pukul enam dibuka gratis tepat waktu.",
        sentenceWithBlank = "____ 公园 每天 早上 六点 准时 免费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("该:Gāi", "开放:kāifàng", "免费:miǎnfèi", "早上:zǎoshang"),
        correctAnswer = "该,开放",
        audioToSpeak = "该公园每天早上六点准时免费开放。"
    ),
    Exercise(
        id = "u244_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主张",
        targetPinyin = "zhǔzhāng",
        targetTranslation = "berpendapat / menganjurkan",
        correctAnswer = "berpendapat / menganjurkan",
        audioToSpeak = "主张",
        pictureOptions = listOf(
            PictureOption("u244_s6_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u244_s6_p1_p1_1", "berpendapat / menganjurkan", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u244_s6_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u244_s6_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u244_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "该",
        targetPinyin = "gāi",
        targetTranslation = "tersebut / seharusnya",
        correctAnswer = "tersebut / seharusnya",
        audioToSpeak = "该",
        pictureOptions = listOf(
            PictureOption("u244_s6_p1_p2_1", "tersebut / seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s6_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u244_s6_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u244_s6_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u244_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s6_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u244_s6_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u244_s6_p1_q3_pc1_opt4", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s6_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u244_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s6_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u244_s6_p1_q3_pc2_opt2", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s6_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u244_s6_p1_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u244_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s6_p1_q3_1", "主张", "zhǔzhāng", "berpendapat / menganjurkan"),
            MatchPairItem("u244_s6_p1_q3_2", "该", "gāi", "tersebut / seharusnya"),
            MatchPairItem("u244_s6_p1_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s6_p1_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpendapat / menganjurkan",
        sentenceWithBlank = "主张 (________)",
        targetHanzi = "主张",
        targetPinyin = "zhǔzhāng",
        correctAnswer = "zhuzhang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "主张"
    ),
    Exercise(
        id = "u244_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersebut / seharusnya",
        sentenceWithBlank = "该 (________)",
        targetHanzi = "该",
        targetPinyin = "gāi",
        correctAnswer = "gai",
        keyboardKeys = listOf("g", "a", "i", "e", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "该"
    ),
    Exercise(
        id = "u244_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 主张 周末 出门 运动 别 总 宅在家",
        targetPinyin = "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā",
        targetTranslation = "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.",
        options = listOf(
            "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.",
        audioToSpeak = "我主张周末出门运动别总宅在家。"
    ),
    Exercise(
        id = "u244_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "该 公园 每天 早上 六点 准时 免费 开放",
        targetPinyin = "Gāi gōngyuán měitiān zǎoshang liùdiǎn zhǔnshí miǎnfèi kāifàng",
        targetTranslation = "Taman tersebut setiap pagi pukul enam dibuka gratis tepat waktu.",
        options = listOf(
            "Taman tersebut setiap pagi pukul enam dibuka gratis tepat waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Taman tersebut setiap pagi pukul enam dibuka gratis tepat waktu.",
        audioToSpeak = "该公园每天早上六点准时免费开放。"
    ),
    Exercise(
        id = "u244_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 主张 周末 出门 运动 别 总 宅在家",
        targetPinyin = "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā",
        targetTranslation = "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.",
        sentenceWithBlank = "Arti dari 「主张」 adalah ________.",
        options = listOf("pabrikan", "memperluas", "berpendapat", "mendirikan usaha"),
        correctAnswer = "berpendapat",
        audioToSpeak = "我主张周末出门运动别总宅在家。"
    ),
    Exercise(
        id = "u244_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.",
        targetHanzi = "我 主张 周末 出门 运动 别 总 宅在家",
        targetPinyin = "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā",
        wordChips = listOf("出门:chūmén", "宅在家:zháizàijiā", "我:Wǒ", "主张:zhǔzhāng", "别:bié", "运动:yùndòng", "总:zǒng", "周末:zhōumò"),
        correctAnswer = "我,主张,周末,出门,运动,别,总,宅在家",
        illustrationRes = 0,
        audioToSpeak = "我主张周末出门运动别总宅在家。"
    ),
    Exercise(
        id = "u244_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Taman tersebut setiap pagi pukul enam dibuka gratis tepat waktu.",
        targetHanzi = "该 公园 每天 早上 六点 准时 免费 开放",
        targetPinyin = "Gāi gōngyuán měitiān zǎoshang liùdiǎn zhǔnshí miǎnfèi kāifàng",
        wordChips = listOf("开放:kāifàng", "免费:miǎnfèi", "早上:zǎoshang", "每天:měitiān", "六点:liùdiǎn", "该:Gāi", "公园:gōngyuán", "准时:zhǔnshí"),
        correctAnswer = "该,公园,每天,早上,六点,准时,免费,开放",
        audioToSpeak = "该公园每天早上六点准时免费开放。"
    )
)

val bab244Stage6Part2Exercises = listOf(
    Exercise(
        id = "u244_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "该",
        targetPinyin = "gāi",
        targetTranslation = "tersebut / seharusnya",
        correctAnswer = "tersebut / seharusnya",
        audioToSpeak = "该",
        pictureOptions = listOf(
            PictureOption("u244_s6_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u244_s6_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u244_s6_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u244_s6_p2_p1_1", "tersebut / seharusnya", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u244_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拾",
        targetPinyin = "shí",
        targetTranslation = "memungut",
        correctAnswer = "memungut",
        audioToSpeak = "拾",
        pictureOptions = listOf(
            PictureOption("u244_s6_p2_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u244_s6_p2_p2_1", "memungut", "", R.drawable.art_yuan_currency, true),
            PictureOption("u244_s6_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u244_s6_p2_p2_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u244_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s6_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u244_s6_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u244_s6_p2_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u244_s6_p2_q3_pc1_opt1", "pabrikan / produsen", "", R.drawable.art_city_construction, true)
        )
    ),
    Exercise(
        id = "u244_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s6_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u244_s6_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u244_s6_p2_q3_pc2_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u244_s6_p2_q3_pc2_opt1", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u244_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s6_p2_q3_1", "该", "gāi", "tersebut / seharusnya"),
            MatchPairItem("u244_s6_p2_q3_2", "拾", "shí", "memungut"),
            MatchPairItem("u244_s6_p2_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s6_p2_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersebut / seharusnya",
        sentenceWithBlank = "该 (________)",
        targetHanzi = "该",
        targetPinyin = "gāi",
        correctAnswer = "gai",
        keyboardKeys = listOf("g", "a", "i", "e", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "该"
    ),
    Exercise(
        id = "u244_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memungut",
        sentenceWithBlank = "拾 (________)",
        targetHanzi = "拾",
        targetPinyin = "shí",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "拾"
    ),
    Exercise(
        id = "u244_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 路上 拾到 一个 钱包 交给了 警察",
        targetPinyin = "Tā zài lùshàng shídào yígè qiánbāo jiāogěile jǐngchá",
        targetTranslation = "Dia memungut sebuah dompet di jalan dan menyerahkannya ke polisi.",
        options = listOf(
            "Dia memungut sebuah dompet di jalan dan menyerahkannya ke polisi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia memungut sebuah dompet di jalan dan menyerahkannya ke polisi.",
        audioToSpeak = "他在路上拾到一个钱包交给了警察。"
    ),
    Exercise(
        id = "u244_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "专家 主张 每天 保持 均衡 饮食",
        targetPinyin = "Zhuānjiā zhǔzhāng měitiān bǎochí jūnhéng yǐnshí",
        targetTranslation = "Para ahli menganjurkan menjaga pola makan seimbang setiap hari.",
        options = listOf(
            "Para ahli menganjurkan menjaga pola makan seimbang setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Para ahli menganjurkan menjaga pola makan seimbang setiap hari.",
        audioToSpeak = "专家主张每天保持均衡饮食。"
    ),
    Exercise(
        id = "u244_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 在 路上 拾到 一个 钱包 交给了 警察",
        targetPinyin = "Tā zài lùshàng shídào yígè qiánbāo jiāogěile jǐngchá",
        targetTranslation = "Dia memungut sebuah dompet di jalan dan menyerahkannya ke polisi.",
        sentenceWithBlank = "Arti dari 「该」 adalah ________.",
        options = listOf("tersebut", "memperluas", "pabrikan", "mendirikan usaha"),
        correctAnswer = "tersebut",
        audioToSpeak = "他在路上拾到一个钱包交给了警察。"
    ),
    Exercise(
        id = "u244_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memungut sebuah dompet di jalan dan menyerahkannya ke polisi.",
        targetHanzi = "他 在 路上 拾到 一个 钱包 交给了 警察",
        targetPinyin = "Tā zài lùshàng shídào yígè qiánbāo jiāogěile jǐngchá",
        wordChips = listOf("路上:lùshàng", "拾到:shídào", "警察:jǐngchá", "在:zài", "钱包:qiánbāo", "交给了:jiāogěile", "他:Tā", "一个:yígè"),
        correctAnswer = "他,在,路上,拾到,一个,钱包,交给了,警察",
        illustrationRes = 0,
        audioToSpeak = "他在路上拾到一个钱包交给了警察。"
    ),
    Exercise(
        id = "u244_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Para ahli menganjurkan menjaga pola makan seimbang setiap hari.",
        targetHanzi = "专家 主张 每天 保持 均衡 饮食",
        targetPinyin = "Zhuānjiā zhǔzhāng měitiān bǎochí jūnhéng yǐnshí",
        wordChips = listOf("主张:zhǔzhāng", "保持:bǎochí", "专家:Zhuānjiā", "均衡:jūnhéng", "每天:měitiān", "饮食:yǐnshí"),
        correctAnswer = "专家,主张,每天,保持,均衡,饮食",
        audioToSpeak = "专家主张每天保持均衡饮食。"
    )
)
