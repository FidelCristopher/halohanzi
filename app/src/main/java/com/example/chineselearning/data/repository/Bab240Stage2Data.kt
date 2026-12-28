package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 240 - Stage 2: Pasar Saham, Membatalkan & Rekrutmen
 * Kosakata: 股市 (gǔshì), 撤销 (chèxiāo), 招 (zhāo)
 */

val bab240Stage2Part1Exercises = listOf(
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
            PictureOption("u240_s2_p1_p1_1", "pasar saham", "", R.drawable.art_tour_travel, true),
            PictureOption("u240_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u240_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u240_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u240_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u240_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u240_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Kondisi pasar saham hari ini bagus, banyak sektor naik. (arti 股市 = ________)",
        options = listOf("pasar saham", "laris manis", "mempromosikan", "produk olahan"),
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
        wordChips = listOf("今天:Jīntiān", "股市:gǔshì", "行情:hángqíng", "不错:búcuò", "很多:hěnduō", "板块:bǎnkuài", "上涨:shàngzhǎng"),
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
        wordChips = listOf("因为:Yīnwèi", "计划:jìhuà", "变更:biàngēng", "我们:wǒmen", "撤销:chèxiāo", "了:le", "原先的:yuánxiānde", "订单:dìngdān"),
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
            PictureOption("u240_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u240_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u240_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u240_s2_p2_p2_1", "merekrut / mencari", "", R.drawable.art_work_clipboard, true),
            PictureOption("u240_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u240_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u240_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Toko buku yang baru buka ini sedang merekrut pegawai paruh waktu. (arti 撤销 = ________)",
        options = listOf("membatalkan", "laris manis", "mempromosikan", "produk olahan"),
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
        wordChips = listOf("这家:Zhèjiā", "新开:xīnkāi", "的:de", "书店:shūdiàn", "正在:zhèngzài", "招:zhāo", "兼职:jiānzhí", "店员:diànyuán"),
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
        wordChips = listOf("如果你:Rúguǒnǐ", "改变:gǎibiàn", "主意:zhǔyì", "随时:suíshí", "可以:kěyǐ", "撤销:chèxiāo", "申请:shēnqǐng"),
        correctAnswer = "如果你,改变,主意,随时,可以,撤销,申请",
        audioToSpeak = "如果你改变主意随时可以撤销申请。"
    )
)
