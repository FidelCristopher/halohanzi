package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 240 - Stage 2: Pasar Saham, Membatalkan & Rekrutmen
 * Kosakata: 股市 (gǔshì), 撤销 (chèxiāo), 招 (zhāo)
 */

val bab240Stage2Part1Exercises = listOf(
    Exercise(
        id = "u240_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天股市行情不错很多板块上涨",
        targetPinyin = "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng",
        targetTranslation = "Kondisi pasar saham hari ini bagus, banyak sektor naik.",
        dialogueSpeakerText = "因为计划变更我们撤销了原先的订单",
        dialogueSpeakerPinyin = "Yīnwèi jìhuà biàngēng wǒmen chèxiāo le yuánxiānde dìngdān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "上涨:shàngzhǎng", "行情:hángqíng", "板块:bǎnkuài", "不错:búcuò", "很多:hěnduō", "股市:gǔshì"),
        correctAnswer = "今天,股市,行情,不错,很多,板块,上涨",
        audioToSpeak = "今天股市行情不错很多板块上涨。"
    ),
    Exercise(
        id = "u240_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "因为计划变更我们撤销了原先的订单",
        targetPinyin = "Yīnwèi jìhuà biàngēng wǒmen chèxiāo le yuánxiānde dìngdān",
        targetTranslation = "Karena perubahan rencana, kami membatalkan pesanan sebelumnya.",
        dialogueSpeakerText = "今天股市行情不错很多板块上涨",
        dialogueSpeakerPinyin = "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("因为:Yīnwèi", "原先的:yuánxiānde", "了:le", "变更:biàngēng", "计划:jìhuà", "我们:wǒmen", "订单:dìngdān", "撤销:chèxiāo"),
        correctAnswer = "因为,计划,变更,我们,撤销,了,原先的,订单",
        audioToSpeak = "因为计划变更我们撤销了原先的订单。"
    ),
    Exercise(
        id = "u240_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天股市行情不错很多板块上涨",
        targetPinyin = "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng",
        targetTranslation = "Kondisi pasar saham hari ini bagus, banyak sektor naik.",
        sentenceWithBlank = "____ 股市 行情 不错 很多 板块 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "上涨:shàngzhǎng", "行情:hángqíng", "板块:bǎnkuài"),
        correctAnswer = "今天,上涨",
        audioToSpeak = "今天股市行情不错很多板块上涨。"
    ),
    Exercise(
        id = "u240_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "因为计划变更我们撤销了原先的订单",
        targetPinyin = "Yīnwèi jìhuà biàngēng wǒmen chèxiāo le yuánxiānde dìngdān",
        targetTranslation = "Karena perubahan rencana, kami membatalkan pesanan sebelumnya.",
        sentenceWithBlank = "____ 计划 变更 我们 撤销 了 原先的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("因为:Yīnwèi", "订单:dìngdān", "原先的:yuánxiānde", "了:le"),
        correctAnswer = "因为,订单",
        audioToSpeak = "因为计划变更我们撤销了原先的订单。"
    ),
    Exercise(
        id = "u240_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "股市",
        targetPinyin = "gǔshì",
        targetTranslation = "pasar saham",
        correctAnswer = "pasar saham",
        audioToSpeak = "股市",
        pictureOptions = listOf(
            PictureOption("u240_s2_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u240_s2_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u240_s2_p1_p1_1", "pasar saham", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s2_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u240_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撤销",
        targetPinyin = "chèxiāo",
        targetTranslation = "membatalkan",
        correctAnswer = "membatalkan",
        audioToSpeak = "撤销",
        pictureOptions = listOf(
            PictureOption("u240_s2_p1_p2_1", "membatalkan", "", R.drawable.art_two_friends, true),
            PictureOption("u240_s2_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u240_s2_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u240_s2_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u240_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s2_p1_q3_pc1_opt3", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u240_s2_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u240_s2_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u240_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s2_p1_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u240_s2_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u240_s2_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u240_s2_p1_q3_pc2_opt1", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u240_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s2_p1_q3_1", "股市", "gǔshì", "pasar saham"),
            MatchPairItem("u240_s2_p1_q3_2", "撤销", "chèxiāo", "membatalkan"),
            MatchPairItem("u240_s2_p1_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s2_p1_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasar saham",
        sentenceWithBlank = "股市 (________)",
        targetHanzi = "股市",
        targetPinyin = "gǔshì",
        correctAnswer = "gushi",
        keyboardKeys = listOf("g", "u", "s", "h", "i", "a", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "股市"
    ),
    Exercise(
        id = "u240_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membatalkan",
        sentenceWithBlank = "撤销 (________)",
        targetHanzi = "撤销",
        targetPinyin = "chèxiāo",
        correctAnswer = "chexiao",
        keyboardKeys = listOf("c", "h", "e", "x", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "撤销"
    ),
    Exercise(
        id = "u240_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 股市 行情 不错 很多 板块 上涨",
        targetPinyin = "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng",
        targetTranslation = "Kondisi pasar saham hari ini bagus, banyak sektor naik.",
        options = listOf(
            "Kondisi pasar saham hari ini bagus, banyak sektor naik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kondisi pasar saham hari ini bagus, banyak sektor naik.",
        audioToSpeak = "今天股市行情不错很多板块上涨。"
    ),
    Exercise(
        id = "u240_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 计划 变更 我们 撤销 了 原先的 订单",
        targetPinyin = "Yīnwèi jìhuà biàngēng wǒmen chèxiāo le yuánxiānde dìngdān",
        targetTranslation = "Karena perubahan rencana, kami membatalkan pesanan sebelumnya.",
        options = listOf(
            "Karena perubahan rencana, kami membatalkan pesanan sebelumnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena perubahan rencana, kami membatalkan pesanan sebelumnya.",
        audioToSpeak = "因为计划变更我们撤销了原先的订单。"
    ),
    Exercise(
        id = "u240_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 股市 行情 不错 很多 板块 上涨",
        targetPinyin = "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng",
        targetTranslation = "Kondisi pasar saham hari ini bagus, banyak sektor naik.",
        sentenceWithBlank = "Kondisi ________ hari ini bagus, banyak sektor naik.",
        options = listOf("laris manis", "mempromosikan", "produk olahan", "pasar saham"),
        correctAnswer = "pasar saham",
        audioToSpeak = "今天股市行情不错很多板块上涨。"
    ),
    Exercise(
        id = "u240_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kondisi pasar saham hari ini bagus, banyak sektor naik.",
        targetHanzi = "今天 股市 行情 不错 很多 板块 上涨",
        targetPinyin = "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng",
        wordChips = listOf("今天:Jīntiān", "上涨:shàngzhǎng", "行情:hángqíng", "板块:bǎnkuài", "不错:búcuò", "很多:hěnduō", "股市:gǔshì"),
        correctAnswer = "今天,股市,行情,不错,很多,板块,上涨",
        illustrationRes = 0,
        audioToSpeak = "今天股市行情不错很多板块上涨。"
    ),
    Exercise(
        id = "u240_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Karena perubahan rencana, kami membatalkan pesanan sebelumnya.",
        targetHanzi = "因为 计划 变更 我们 撤销 了 原先的 订单",
        targetPinyin = "Yīnwèi jìhuà biàngēng wǒmen chèxiāo le yuánxiānde dìngdān",
        wordChips = listOf("因为:Yīnwèi", "原先的:yuánxiānde", "了:le", "变更:biàngēng", "计划:jìhuà", "我们:wǒmen", "订单:dìngdān", "撤销:chèxiāo"),
        correctAnswer = "因为,计划,变更,我们,撤销,了,原先的,订单",
        audioToSpeak = "因为计划变更我们撤销了原先的订单。"
    )
)

val bab240Stage2Part2Exercises = listOf(
    Exercise(
        id = "u240_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撤销",
        targetPinyin = "chèxiāo",
        targetTranslation = "membatalkan",
        correctAnswer = "membatalkan",
        audioToSpeak = "撤销",
        pictureOptions = listOf(
            PictureOption("u240_s2_p2_p1_1", "membatalkan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u240_s2_p2_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u240_s2_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u240_s2_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u240_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招",
        targetPinyin = "zhāo",
        targetTranslation = "merekrut / mencari",
        correctAnswer = "merekrut / mencari",
        audioToSpeak = "招",
        pictureOptions = listOf(
            PictureOption("u240_s2_p2_p2_1", "merekrut / mencari", "", R.drawable.art_action_search, true),
            PictureOption("u240_s2_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u240_s2_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u240_s2_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u240_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s2_p2_q3_pc1_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u240_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u240_s2_p2_q3_pc1_opt4", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s2_p2_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u240_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s2_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u240_s2_p2_q3_pc2_opt3", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s2_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u240_s2_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u240_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s2_p2_q3_1", "撤销", "chèxiāo", "membatalkan"),
            MatchPairItem("u240_s2_p2_q3_2", "招", "zhāo", "merekrut / mencari"),
            MatchPairItem("u240_s2_p2_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s2_p2_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membatalkan",
        sentenceWithBlank = "撤销 (________)",
        targetHanzi = "撤销",
        targetPinyin = "chèxiāo",
        correctAnswer = "chexiao",
        keyboardKeys = listOf("c", "h", "e", "x", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "撤销"
    ),
    Exercise(
        id = "u240_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekrut / mencari",
        sentenceWithBlank = "招 (________)",
        targetHanzi = "招",
        targetPinyin = "zhāo",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "招"
    ),
    Exercise(
        id = "u240_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 新开 的 书店 正在 招 兼职 店员",
        targetPinyin = "Zhèjiā xīnkāi de shūdiàn zhèngzài zhāo jiānzhí diànyuán",
        targetTranslation = "Toko buku yang baru buka ini sedang merekrut pegawai paruh waktu.",
        options = listOf(
            "Toko buku yang baru buka ini sedang merekrut pegawai paruh waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko buku yang baru buka ini sedang merekrut pegawai paruh waktu.",
        audioToSpeak = "这家新开的书店正在招兼职店员。"
    ),
    Exercise(
        id = "u240_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果你 改变 主意 随时 可以 撤销 申请",
        targetPinyin = "Rúguǒnǐ gǎibiàn zhǔyì suíshí kěyǐ chèxiāo shēnqǐng",
        targetTranslation = "Jika kamu berubah pikiran, permohonan bisa dibatalkan kapan saja.",
        options = listOf(
            "Jika kamu berubah pikiran, permohonan bisa dibatalkan kapan saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika kamu berubah pikiran, permohonan bisa dibatalkan kapan saja.",
        audioToSpeak = "如果你改变主意随时可以撤销申请。"
    ),
    Exercise(
        id = "u240_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 新开 的 书店 正在 招 兼职 店员",
        targetPinyin = "Zhèjiā xīnkāi de shūdiàn zhèngzài zhāo jiānzhí diànyuán",
        targetTranslation = "Toko buku yang baru buka ini sedang merekrut pegawai paruh waktu.",
        sentenceWithBlank = "Arti dari 「撤销」 adalah ________.",
        options = listOf("membatalkan", "mempromosikan", "produk olahan", "laris manis"),
        correctAnswer = "membatalkan",
        audioToSpeak = "这家新开的书店正在招兼职店员。"
    ),
    Exercise(
        id = "u240_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko buku yang baru buka ini sedang merekrut pegawai paruh waktu.",
        targetHanzi = "这家 新开 的 书店 正在 招 兼职 店员",
        targetPinyin = "Zhèjiā xīnkāi de shūdiàn zhèngzài zhāo jiānzhí diànyuán",
        wordChips = listOf("招:zhāo", "正在:zhèngzài", "兼职:jiānzhí", "店员:diànyuán", "这家:Zhèjiā", "新开:xīnkāi", "书店:shūdiàn", "的:de"),
        correctAnswer = "这家,新开,的,书店,正在,招,兼职,店员",
        illustrationRes = 0,
        audioToSpeak = "这家新开的书店正在招兼职店员。"
    ),
    Exercise(
        id = "u240_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika kamu berubah pikiran, permohonan bisa dibatalkan kapan saja.",
        targetHanzi = "如果你 改变 主意 随时 可以 撤销 申请",
        targetPinyin = "Rúguǒnǐ gǎibiàn zhǔyì suíshí kěyǐ chèxiāo shēnqǐng",
        wordChips = listOf("申请:shēnqǐng", "随时:suíshí", "主意:zhǔyì", "可以:kěyǐ", "改变:gǎibiàn", "撤销:chèxiāo", "如果你:Rúguǒnǐ"),
        correctAnswer = "如果你,改变,主意,随时,可以,撤销,申请",
        audioToSpeak = "如果你改变主意随时可以撤销申请。"
    )
)
