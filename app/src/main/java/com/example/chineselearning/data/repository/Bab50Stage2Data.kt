package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 50 - Stage 2: Masa Lalu, Akhir-akhir Ini & Sejarah
 * Kosakata: 过去 (guòqù), 最近 (zuìjìn), 历史 (lìshǐ)
 */

val bab50Stage2Part1Exercises = listOf(
    Exercise(
        id = "u50_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        targetTranslation = "masa lalu / lewat",
        correctAnswer = "masa lalu / lewat",
        audioToSpeak = "过去",
        pictureOptions = listOf(
            PictureOption("u50_s2_p1_p1_1", "masa lalu / lewat", "", R.drawable.art_tour_travel, true),
            PictureOption("u50_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u50_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u50_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u50_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最近",
        targetPinyin = "zuìjìn",
        targetTranslation = "akhir-akhir ini",
        correctAnswer = "akhir-akhir ini",
        audioToSpeak = "最近",
        pictureOptions = listOf(
            PictureOption("u50_s2_p1_p2_1", "akhir-akhir ini", "", R.drawable.art_two_friends, true),
            PictureOption("u50_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u50_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u50_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u50_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p1_q3_1", "过去", "guòqù", "masa lalu / lewat"),
            MatchPairItem("u50_s2_p1_q3_2", "最近", "zuìjìn", "akhir-akhir ini"),
            MatchPairItem("u50_s2_p1_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s2_p1_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa lalu / lewat",
        sentenceWithBlank = "过去 (________)",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        correctAnswer = "guoqu",
        keyboardKeys = listOf("g", "u", "o", "q", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "过去"
    ),
    Exercise(
        id = "u50_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir-akhir ini",
        sentenceWithBlank = "最近 (________)",
        targetHanzi = "最近",
        targetPinyin = "zuìjìn",
        correctAnswer = "zuijin",
        keyboardKeys = listOf("z", "u", "i", "j", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "最近"
    ),
    Exercise(
        id = "u50_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 最近 工作 忙不 忙",
        targetPinyin = "Nǐ zuìjìn gōngzuò mángbù máng",
        targetTranslation = "Akhir-akhir ini pekerjaanmu sibuk tidak?",
        options = listOf(
            "Akhir-akhir ini pekerjaanmu sibuk tidak?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir-akhir ini pekerjaanmu sibuk tidak?",
        audioToSpeak = "你最近工作忙不忙。"
    ),
    Exercise(
        id = "u50_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 古城 历史 悠久",
        targetPinyin = "Zhè zuò gǔchéng lìshǐ yōujiǔ",
        targetTranslation = "Kota kuno ini memiliki sejarah panjang.",
        options = listOf(
            "Kota kuno ini memiliki sejarah panjang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota kuno ini memiliki sejarah panjang.",
        audioToSpeak = "这座古城历史悠久。"
    ),
    Exercise(
        id = "u50_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 最近 工作 忙不 忙",
        targetPinyin = "Nǐ zuìjìn gōngzuò mángbù máng",
        targetTranslation = "Akhir-akhir ini pekerjaanmu sibuk tidak?",
        sentenceWithBlank = "Akhir-akhir ini pekerjaanmu sibuk tidak? (arti 过去 = ________)",
        options = listOf("masa lalu", "dahulu", "setelah", "kemudian"),
        correctAnswer = "masa lalu",
        audioToSpeak = "你最近工作忙不忙。"
    ),
    Exercise(
        id = "u50_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir-akhir ini pekerjaanmu sibuk tidak?",
        targetHanzi = "你 最近 工作 忙不 忙",
        targetPinyin = "Nǐ zuìjìn gōngzuò mángbù máng",
        wordChips = listOf("你:Nǐ", "最近:zuìjìn", "工作:gōngzuò", "忙不:mángbù", "忙:máng"),
        correctAnswer = "你,最近,工作,忙不,忙",
        illustrationRes = 0,
        audioToSpeak = "你最近工作忙不忙。"
    ),
    Exercise(
        id = "u50_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kota kuno ini memiliki sejarah panjang.",
        targetHanzi = "这 座 古城 历史 悠久",
        targetPinyin = "Zhè zuò gǔchéng lìshǐ yōujiǔ",
        wordChips = listOf("这:Zhè", "座:zuò", "古城:gǔchéng", "历史:lìshǐ", "悠久:yōujiǔ"),
        correctAnswer = "这,座,古城,历史,悠久",
        audioToSpeak = "这座古城历史悠久。"
    )
)

val bab50Stage2Part2Exercises = listOf(
    Exercise(
        id = "u50_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最近",
        targetPinyin = "zuìjìn",
        targetTranslation = "akhir-akhir ini",
        correctAnswer = "akhir-akhir ini",
        audioToSpeak = "最近",
        pictureOptions = listOf(
            PictureOption("u50_s2_p2_p1_1", "akhir-akhir ini", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u50_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u50_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u50_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u50_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "历史",
        targetPinyin = "lìshǐ",
        targetTranslation = "sejarah",
        correctAnswer = "sejarah",
        audioToSpeak = "历史",
        pictureOptions = listOf(
            PictureOption("u50_s2_p2_p2_1", "sejarah", "", R.drawable.art_work_clipboard, true),
            PictureOption("u50_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u50_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u50_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u50_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p2_q3_1", "最近", "zuìjìn", "akhir-akhir ini"),
            MatchPairItem("u50_s2_p2_q3_2", "历史", "lìshǐ", "sejarah"),
            MatchPairItem("u50_s2_p2_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s2_p2_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir-akhir ini",
        sentenceWithBlank = "最近 (________)",
        targetHanzi = "最近",
        targetPinyin = "zuìjìn",
        correctAnswer = "zuijin",
        keyboardKeys = listOf("z", "u", "i", "j", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "最近"
    ),
    Exercise(
        id = "u50_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejarah",
        sentenceWithBlank = "历史 (________)",
        targetHanzi = "历史",
        targetPinyin = "lìshǐ",
        correctAnswer = "lishi",
        keyboardKeys = listOf("l", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "历史"
    ),
    Exercise(
        id = "u50_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间过得 真快 转眼 间一个 学期又 过去了",
        targetPinyin = "Shíjiānguòde zhēnkuài zhuǎnyǎn jiānyígè xuéqīyòu guòqùle",
        targetTranslation = "Waktu berlalu begitu cepat, sekejap satu semester sudah lewat lagi.",
        options = listOf(
            "Waktu berlalu begitu cepat, sekejap satu semester sudah lewat lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu berlalu begitu cepat, sekejap satu semester sudah lewat lagi.",
        audioToSpeak = "时间过得真快转眼间一个学期又过去了。"
    ),
    Exercise(
        id = "u50_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近我读 了一本 讲述 丝绸之路 历史的书 收获很大",
        targetPinyin = "Zuìjìnwǒdú leyìběn jiǎngshù Sīchóuzhīlù lìshǐdeshū shōuhuòhěndà",
        targetTranslation = "Belakangan saya membaca buku sejarah Jalur Sutra dan mendapat banyak wawasan.",
        options = listOf(
            "Belakangan saya membaca buku sejarah Jalur Sutra dan mendapat banyak wawasan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belakangan saya membaca buku sejarah Jalur Sutra dan mendapat banyak wawasan.",
        audioToSpeak = "最近我读了一本讲述丝绸之路历史的书收获很大。"
    ),
    Exercise(
        id = "u50_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "时间过得 真快 转眼 间一个 学期又 过去了",
        targetPinyin = "Shíjiānguòde zhēnkuài zhuǎnyǎn jiānyígè xuéqīyòu guòqùle",
        targetTranslation = "Waktu berlalu begitu cepat, sekejap satu semester sudah lewat lagi.",
        sentenceWithBlank = "Waktu berlalu begitu cepat, sekejap satu semester sudah lewat lagi. (arti 最近 = ________)",
        options = listOf("akhir-akhir ini", "dahulu", "setelah", "kemudian"),
        correctAnswer = "akhir-akhir ini",
        audioToSpeak = "时间过得真快转眼间一个学期又过去了。"
    ),
    Exercise(
        id = "u50_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktu berlalu begitu cepat, sekejap satu semester sudah lewat lagi.",
        targetHanzi = "时间过得 真快 转眼 间一个 学期又 过去了",
        targetPinyin = "Shíjiānguòde zhēnkuài zhuǎnyǎn jiānyígè xuéqīyòu guòqùle",
        wordChips = listOf("时间过得:Shíjiānguòde", "真快:zhēnkuài", "转眼:zhuǎnyǎn", "间一个:jiānyígè", "学期又:xuéqīyòu", "过去了:guòqùle"),
        correctAnswer = "时间过得,真快,转眼,间一个,学期又,过去了",
        illustrationRes = 0,
        audioToSpeak = "时间过得真快转眼间一个学期又过去了。"
    ),
    Exercise(
        id = "u50_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Belakangan saya membaca buku sejarah Jalur Sutra dan mendapat banyak wawasan.",
        targetHanzi = "最近我读 了一本 讲述 丝绸之路 历史的书 收获很大",
        targetPinyin = "Zuìjìnwǒdú leyìběn jiǎngshù Sīchóuzhīlù lìshǐdeshū shōuhuòhěndà",
        wordChips = listOf("最近我读:Zuìjìnwǒdú", "了一本:leyìběn", "讲述:jiǎngshù", "丝绸之路:Sīchóuzhīlù", "历史的书:lìshǐdeshū", "收获很大:shōuhuòhěndà"),
        correctAnswer = "最近我读,了一本,讲述,丝绸之路,历史的书,收获很大",
        audioToSpeak = "最近我读了一本讲述丝绸之路历史的书收获很大。"
    )
)
