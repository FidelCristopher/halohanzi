package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 50 - Stage 2: Masa Lalu, Akhir-akhir Ini & Sejarah
 * Kosakata: 过去 (guòqù), 最近 (zuìjìn), 历史 (lìshǐ)
 */

val bab50Stage2Part1Exercises = listOf(
    Exercise(
        id = "u50_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你最近工作忙不忙",
        targetPinyin = "Nǐ zuìjìn gōngzuò mángbù máng",
        targetTranslation = "Akhir-akhir ini pekerjaanmu sibuk tidak?",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("忙:máng", "忙不:mángbù", "你:Nǐ", "工作:gōngzuò", "最近:zuìjìn"),
        correctAnswer = "你,最近,工作,忙不,忙",
        audioToSpeak = "你最近工作忙不忙。"
    ),
    Exercise(
        id = "u50_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座古城历史悠久",
        targetPinyin = "Zhè zuò gǔchéng lìshǐ yōujiǔ",
        targetTranslation = "Kota kuno ini memiliki sejarah panjang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("座:zuò", "历史:lìshǐ", "这:Zhè", "悠久:yōujiǔ", "古城:gǔchéng"),
        correctAnswer = "这,座,古城,历史,悠久",
        audioToSpeak = "这座古城历史悠久。"
    ),
    Exercise(
        id = "u50_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你最近工作忙不忙",
        targetPinyin = "Nǐ zuìjìn gōngzuò mángbù máng",
        targetTranslation = "Akhir-akhir ini pekerjaanmu sibuk tidak?",
        sentenceWithBlank = "____ 最近 工作 忙不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "忙:máng", "忙不:mángbù", "工作:gōngzuò"),
        correctAnswer = "你,忙",
        audioToSpeak = "你最近工作忙不忙。"
    ),
    Exercise(
        id = "u50_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座古城历史悠久",
        targetPinyin = "Zhè zuò gǔchéng lìshǐ yōujiǔ",
        targetTranslation = "Kota kuno ini memiliki sejarah panjang.",
        sentenceWithBlank = "____ 座 古城 历史 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "悠久:yōujiǔ", "座:zuò", "历史:lìshǐ"),
        correctAnswer = "这,悠久",
        audioToSpeak = "这座古城历史悠久。"
    ),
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
            PictureOption("u50_s2_p1_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u50_s2_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u50_s2_p1_p1_1", "masa lalu / lewat", "", R.drawable.art_time_clock, true),
            PictureOption("u50_s2_p1_p1_3", "meja", "", R.drawable.art_fam_table, false)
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
            PictureOption("u50_s2_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u50_s2_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u50_s2_p1_p2_1", "akhir-akhir ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u50_s2_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u50_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s2_p1_q3_pc1_opt3", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s2_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u50_s2_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u50_s2_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u50_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s2_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u50_s2_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u50_s2_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u50_s2_p1_q3_pc2_opt2", "setelah / kelak", "", R.drawable.art_pos_back, true)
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
        sentenceWithBlank = "Arti dari 「过去」 adalah ________.",
        options = listOf("kemudian", "setelah", "dahulu", "masa lalu"),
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
        wordChips = listOf("忙:máng", "忙不:mángbù", "你:Nǐ", "工作:gōngzuò", "最近:zuìjìn"),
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
        wordChips = listOf("座:zuò", "历史:lìshǐ", "这:Zhè", "悠久:yōujiǔ", "古城:gǔchéng"),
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
            PictureOption("u50_s2_p2_p1_1", "akhir-akhir ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u50_s2_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u50_s2_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u50_s2_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false)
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
            PictureOption("u50_s2_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u50_s2_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u50_s2_p2_p2_1", "sejarah", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u50_s2_p2_p2_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u50_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s2_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u50_s2_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u50_s2_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u50_s2_p2_q3_pc1_opt2", "dahulu / sebelum", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u50_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s2_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u50_s2_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u50_s2_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u50_s2_p2_q3_pc2_opt4", "setelah / kelak", "", R.drawable.art_pos_back, true)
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
        sentenceWithBlank = "Arti dari 「最近」 adalah ________.",
        options = listOf("setelah", "kemudian", "dahulu", "akhir-akhir ini"),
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
        wordChips = listOf("间一个:jiānyígè", "真快:zhēnkuài", "转眼:zhuǎnyǎn", "时间过得:Shíjiānguòde", "学期又:xuéqīyòu", "过去了:guòqùle"),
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
        wordChips = listOf("历史的书:lìshǐdeshū", "了一本:leyìběn", "收获很大:shōuhuòhěndà", "讲述:jiǎngshù", "丝绸之路:Sīchóuzhīlù", "最近我读:Zuìjìnwǒdú"),
        correctAnswer = "最近我读,了一本,讲述,丝绸之路,历史的书,收获很大",
        audioToSpeak = "最近我读了一本讲述丝绸之路历史的书收获很大。"
    )
)
