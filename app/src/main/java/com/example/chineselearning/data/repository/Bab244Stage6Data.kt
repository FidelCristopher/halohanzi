package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 244 - Stage 6: Berpendapat, Tersebut & Memungut
 * Kosakata: 主张 (zhǔzhāng), 该 (gāi), 拾 (shí)
 */

val bab244Stage6Part1Exercises = listOf(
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
            PictureOption("u244_s6_p1_p1_1", "berpendapat / menganjurkan", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u244_s6_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u244_s6_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u244_s6_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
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
            PictureOption("u244_s6_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u244_s6_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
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
        sentenceWithBlank = "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah. (arti 主张 = ________)",
        options = listOf("berpendapat", "pabrikan", "mendirikan usaha", "memperluas"),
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
        wordChips = listOf("我:Wǒ", "主张:zhǔzhāng", "周末:zhōumò", "出门:chūmén", "运动:yùndòng", "别:bié", "总:zǒng", "宅在家:zháizàijiā"),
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
        wordChips = listOf("该:Gāi", "公园:gōngyuán", "每天:měitiān", "早上:zǎoshang", "六点:liùdiǎn", "准时:zhǔnshí", "免费:miǎnfèi", "开放:kāifàng"),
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
            PictureOption("u244_s6_p2_p1_1", "tersebut / seharusnya", "", R.drawable.art_work_clipboard, true),
            PictureOption("u244_s6_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u244_s6_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u244_s6_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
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
            PictureOption("u244_s6_p2_p2_1", "memungut", "", R.drawable.art_yuan_currency, true),
            PictureOption("u244_s6_p2_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u244_s6_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u244_s6_p2_p2_4", "air", "", R.drawable.art_food_water, false)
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
        sentenceWithBlank = "Dia memungut sebuah dompet di jalan dan menyerahkannya ke polisi. (arti 该 = ________)",
        options = listOf("tersebut", "pabrikan", "mendirikan usaha", "memperluas"),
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
        wordChips = listOf("他:Tā", "在:zài", "路上:lùshàng", "拾到:shídào", "一个:yígè", "钱包:qiánbāo", "交给了:jiāogěile", "警察:jǐngchá"),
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
        wordChips = listOf("专家:Zhuānjiā", "主张:zhǔzhāng", "每天:měitiān", "保持:bǎochí", "均衡:jūnhéng", "饮食:yǐnshí"),
        correctAnswer = "专家,主张,每天,保持,均衡,饮食",
        audioToSpeak = "专家主张每天保持均衡饮食。"
    )
)
