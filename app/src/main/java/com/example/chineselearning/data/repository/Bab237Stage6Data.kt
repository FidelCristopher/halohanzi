package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 237 - Stage 6: Masa Muda, Masehi & Anak Panah
 * Kosakata: 青春 (qīngchūn), 公元 (gōngyuán), 箭 (jiàn)
 */

val bab237Stage6Part1Exercises = listOf(
    Exercise(
        id = "u237_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大学四年是我最美好的青春",
        targetPinyin = "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn",
        targetTranslation = "Empat tahun kuliah adalah masa muda terindah saya.",
        dialogueSpeakerText = "这座寺庙建于公元五百年左右",
        dialogueSpeakerPinyin = "Zhèzuò sìmiào jiànyú gōngyuán wǔbǎi nián zuǒyòu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("青春:qīngchūn", "我:wǒ", "大学:Dàxué", "最:zuì", "是:shì", "的:de", "美好:měihǎo", "四年:sìnián"),
        correctAnswer = "大学,四年,是,我,最,美好,的,青春",
        audioToSpeak = "大学四年是我最美好的青春。"
    ),
    Exercise(
        id = "u237_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座寺庙建于公元五百年左右",
        targetPinyin = "Zhèzuò sìmiào jiànyú gōngyuán wǔbǎi nián zuǒyòu",
        targetTranslation = "Kuil ini dibangun sekitar tahun lima ratus Masehi.",
        dialogueSpeakerText = "大学四年是我最美好的青春",
        dialogueSpeakerPinyin = "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("寺庙:sìmiào", "公元:gōngyuán", "五百:wǔbǎi", "这座:Zhèzuò", "建于:jiànyú", "年:nián", "左右:zuǒyòu"),
        correctAnswer = "这座,寺庙,建于,公元,五百,年,左右",
        audioToSpeak = "这座寺庙建于公元五百年左右。"
    ),
    Exercise(
        id = "u237_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大学四年是我最美好的青春",
        targetPinyin = "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn",
        targetTranslation = "Empat tahun kuliah adalah masa muda terindah saya.",
        sentenceWithBlank = "____ 四年 是 我 最 美好 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大学:Dàxué", "青春:qīngchūn", "我:wǒ", "最:zuì"),
        correctAnswer = "大学,青春",
        audioToSpeak = "大学四年是我最美好的青春。"
    ),
    Exercise(
        id = "u237_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座寺庙建于公元五百年左右",
        targetPinyin = "Zhèzuò sìmiào jiànyú gōngyuán wǔbǎi nián zuǒyòu",
        targetTranslation = "Kuil ini dibangun sekitar tahun lima ratus Masehi.",
        sentenceWithBlank = "____ 寺庙 建于 公元 五百 年 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "左右:zuǒyòu", "寺庙:sìmiào", "公元:gōngyuán"),
        correctAnswer = "这座,左右",
        audioToSpeak = "这座寺庙建于公元五百年左右。"
    ),
    Exercise(
        id = "u237_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "青春",
        targetPinyin = "qīngchūn",
        targetTranslation = "masa muda",
        correctAnswer = "masa muda",
        audioToSpeak = "青春",
        pictureOptions = listOf(
            PictureOption("u237_s6_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u237_s6_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u237_s6_p1_p1_1", "masa muda", "", R.drawable.art_time_clock, true),
            PictureOption("u237_s6_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u237_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公元",
        targetPinyin = "gōngyuán",
        targetTranslation = "tarikh Masehi",
        correctAnswer = "tarikh Masehi",
        audioToSpeak = "公元",
        pictureOptions = listOf(
            PictureOption("u237_s6_p1_p2_1", "tarikh Masehi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u237_s6_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u237_s6_p1_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u237_s6_p1_p2_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u237_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s6_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u237_s6_p1_q3_pc1_opt4", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s6_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u237_s6_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u237_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s6_p1_q3_pc2_opt2", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s6_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u237_s6_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u237_s6_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u237_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s6_p1_q3_1", "青春", "qīngchūn", "masa muda"),
            MatchPairItem("u237_s6_p1_q3_2", "公元", "gōngyuán", "tarikh Masehi"),
            MatchPairItem("u237_s6_p1_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s6_p1_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa muda",
        sentenceWithBlank = "青春 (________)",
        targetHanzi = "青春",
        targetPinyin = "qīngchūn",
        correctAnswer = "qingchun",
        keyboardKeys = listOf("q", "i", "n", "g", "c", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "青春"
    ),
    Exercise(
        id = "u237_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tarikh Masehi",
        sentenceWithBlank = "公元 (________)",
        targetHanzi = "公元",
        targetPinyin = "gōngyuán",
        correctAnswer = "gongyuan",
        keyboardKeys = listOf("g", "o", "n", "y", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "公元"
    ),
    Exercise(
        id = "u237_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 四年 是 我 最 美好 的 青春",
        targetPinyin = "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn",
        targetTranslation = "Empat tahun kuliah adalah masa muda terindah saya.",
        options = listOf(
            "Empat tahun kuliah adalah masa muda terindah saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Empat tahun kuliah adalah masa muda terindah saya.",
        audioToSpeak = "大学四年是我最美好的青春。"
    ),
    Exercise(
        id = "u237_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 寺庙 建于 公元 五百 年 左右",
        targetPinyin = "Zhèzuò sìmiào jiànyú gōngyuán wǔbǎi nián zuǒyòu",
        targetTranslation = "Kuil ini dibangun sekitar tahun lima ratus Masehi.",
        options = listOf(
            "Kuil ini dibangun sekitar tahun lima ratus Masehi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kuil ini dibangun sekitar tahun lima ratus Masehi.",
        audioToSpeak = "这座寺庙建于公元五百年左右。"
    ),
    Exercise(
        id = "u237_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大学 四年 是 我 最 美好 的 青春",
        targetPinyin = "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn",
        targetTranslation = "Empat tahun kuliah adalah masa muda terindah saya.",
        sentenceWithBlank = "Empat tahun kuliah adalah ________ terindah saya.",
        options = listOf("mengelola", "masa muda", "grup perusahaan", "menggabungkan"),
        correctAnswer = "masa muda",
        audioToSpeak = "大学四年是我最美好的青春。"
    ),
    Exercise(
        id = "u237_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Empat tahun kuliah adalah masa muda terindah saya.",
        targetHanzi = "大学 四年 是 我 最 美好 的 青春",
        targetPinyin = "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn",
        wordChips = listOf("青春:qīngchūn", "我:wǒ", "大学:Dàxué", "最:zuì", "是:shì", "的:de", "美好:měihǎo", "四年:sìnián"),
        correctAnswer = "大学,四年,是,我,最,美好,的,青春",
        illustrationRes = 0,
        audioToSpeak = "大学四年是我最美好的青春。"
    ),
    Exercise(
        id = "u237_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kuil ini dibangun sekitar tahun lima ratus Masehi.",
        targetHanzi = "这座 寺庙 建于 公元 五百 年 左右",
        targetPinyin = "Zhèzuò sìmiào jiànyú gōngyuán wǔbǎi nián zuǒyòu",
        wordChips = listOf("寺庙:sìmiào", "公元:gōngyuán", "五百:wǔbǎi", "这座:Zhèzuò", "建于:jiànyú", "年:nián", "左右:zuǒyòu"),
        correctAnswer = "这座,寺庙,建于,公元,五百,年,左右",
        audioToSpeak = "这座寺庙建于公元五百年左右。"
    )
)

val bab237Stage6Part2Exercises = listOf(
    Exercise(
        id = "u237_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公元",
        targetPinyin = "gōngyuán",
        targetTranslation = "tarikh Masehi",
        correctAnswer = "tarikh Masehi",
        audioToSpeak = "公元",
        pictureOptions = listOf(
            PictureOption("u237_s6_p2_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u237_s6_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u237_s6_p2_p1_1", "tarikh Masehi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u237_s6_p2_p1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u237_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "箭",
        targetPinyin = "jiàn",
        targetTranslation = "anak panah",
        correctAnswer = "anak panah",
        audioToSpeak = "箭",
        pictureOptions = listOf(
            PictureOption("u237_s6_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u237_s6_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u237_s6_p2_p2_1", "anak panah", "", R.drawable.art_two_friends, true),
            PictureOption("u237_s6_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u237_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s6_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u237_s6_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u237_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u237_s6_p2_q3_pc1_opt3", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u237_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s6_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u237_s6_p2_q3_pc2_opt2", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s6_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u237_s6_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u237_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s6_p2_q3_1", "公元", "gōngyuán", "tarikh Masehi"),
            MatchPairItem("u237_s6_p2_q3_2", "箭", "jiàn", "anak panah"),
            MatchPairItem("u237_s6_p2_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s6_p2_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tarikh Masehi",
        sentenceWithBlank = "公元 (________)",
        targetHanzi = "公元",
        targetPinyin = "gōngyuán",
        correctAnswer = "gongyuan",
        keyboardKeys = listOf("g", "o", "n", "y", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "公元"
    ),
    Exercise(
        id = "u237_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak panah",
        sentenceWithBlank = "箭 (________)",
        targetHanzi = "箭",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "箭"
    ),
    Exercise(
        id = "u237_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动员 拉开 弓 把 箭 射向 靶心",
        targetPinyin = "Yùndòngyuán lākāi gōng bǎ jiàn shèxiàng bǎxīn",
        targetTranslation = "Atlet menarik busur dan melesatkan anak panah ke titik tengah sasaran.",
        options = listOf(
            "Atlet menarik busur dan melesatkan anak panah ke titik tengah sasaran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Atlet menarik busur dan melesatkan anak panah ke titik tengah sasaran.",
        audioToSpeak = "运动员拉开弓把箭射向靶心。"
    ),
    Exercise(
        id = "u237_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "珍惜 青春 时光 多 做 有意义 的 事",
        targetPinyin = "Zhēnxī qīngchūn shíguāng duō zuò yǒuyìyì de shì",
        targetTranslation = "Hargai masa muda dan lakukan lebih banyak hal bermakna.",
        options = listOf(
            "Hargai masa muda dan lakukan lebih banyak hal bermakna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hargai masa muda dan lakukan lebih banyak hal bermakna.",
        audioToSpeak = "珍惜青春时光多做有意义的事。"
    ),
    Exercise(
        id = "u237_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "运动员 拉开 弓 把 箭 射向 靶心",
        targetPinyin = "Yùndòngyuán lākāi gōng bǎ jiàn shèxiàng bǎxīn",
        targetTranslation = "Atlet menarik busur dan melesatkan anak panah ke titik tengah sasaran.",
        sentenceWithBlank = "Arti dari 「公元」 adalah ________.",
        options = listOf("grup perusahaan", "menggabungkan", "tarikh Masehi", "mengelola"),
        correctAnswer = "tarikh Masehi",
        audioToSpeak = "运动员拉开弓把箭射向靶心。"
    ),
    Exercise(
        id = "u237_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Atlet menarik busur dan melesatkan anak panah ke titik tengah sasaran.",
        targetHanzi = "运动员 拉开 弓 把 箭 射向 靶心",
        targetPinyin = "Yùndòngyuán lākāi gōng bǎ jiàn shèxiàng bǎxīn",
        wordChips = listOf("射向:shèxiàng", "拉开:lākāi", "运动员:Yùndòngyuán", "把:bǎ", "箭:jiàn", "靶心:bǎxīn", "弓:gōng"),
        correctAnswer = "运动员,拉开,弓,把,箭,射向,靶心",
        illustrationRes = 0,
        audioToSpeak = "运动员拉开弓把箭射向靶心。"
    ),
    Exercise(
        id = "u237_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hargai masa muda dan lakukan lebih banyak hal bermakna.",
        targetHanzi = "珍惜 青春 时光 多 做 有意义 的 事",
        targetPinyin = "Zhēnxī qīngchūn shíguāng duō zuò yǒuyìyì de shì",
        wordChips = listOf("的:de", "有意义:yǒuyìyì", "时光:shíguāng", "做:zuò", "青春:qīngchūn", "事:shì", "珍惜:Zhēnxī", "多:duō"),
        correctAnswer = "珍惜,青春,时光,多,做,有意义,的,事",
        audioToSpeak = "珍惜青春时光多做有意义的事。"
    )
)
