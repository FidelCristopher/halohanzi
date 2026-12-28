package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 20 - Stage 4: Di Samping & Sisi
 * Kosakata: 旁边 (pángbiān), 面 (miàn)
 */

val bab20Stage4Part1Exercises = listOf(
    Exercise(
        id = "u20_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旁边",
        targetPinyin = "pángbiān",
        targetTranslation = "di samping",
        correctAnswer = "di samping",
        audioToSpeak = "旁边",
        pictureOptions = listOf(
            PictureOption("u20_s4_p1_p1_1", "di samping", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s4_p1_p1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u20_s4_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u20_s4_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u20_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面",
        targetPinyin = "miàn",
        targetTranslation = "sisi / permukaan",
        correctAnswer = "sisi / permukaan",
        audioToSpeak = "面",
        pictureOptions = listOf(
            PictureOption("u20_s4_p1_p2_1", "sisi / permukaan", "", R.drawable.art_tour_travel, true),
            PictureOption("u20_s4_p1_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u20_s4_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u20_s4_p1_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u20_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s4_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u20_s4_p1_q3_pc1_opt2", "kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s4_p1_q3_pc1_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u20_s4_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u20_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s4_p1_q3_pc2_opt1", "sebelah kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s4_p1_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u20_s4_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u20_s4_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u20_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s4_p1_q3_1", "旁边", "pángbiān", "di samping"),
            MatchPairItem("u20_s4_p1_q3_2", "面", "miàn", "sisi / permukaan"),
            MatchPairItem("u20_s4_p1_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s4_p1_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di samping",
        sentenceWithBlank = "旁边 (________)",
        targetHanzi = "旁边",
        targetPinyin = "pángbiān",
        correctAnswer = "pangbian",
        keyboardKeys = listOf("p", "a", "n", "g", "b", "i", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "旁边"
    ),
    Exercise(
        id = "u20_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sisi / permukaan",
        sentenceWithBlank = "面 (________)",
        targetHanzi = "面",
        targetPinyin = "miàn",
        correctAnswer = "mian",
        keyboardKeys = listOf("m", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "面"
    ),
    Exercise(
        id = "u20_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 坐 在 我 旁边",
        targetPinyin = "Qǐng zuò zài wǒ pángbiān",
        targetTranslation = "Silakan duduk di samping saya.",
        options = listOf(
            "Silakan duduk di samping saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan duduk di samping saya.",
        audioToSpeak = "请坐在我旁边。"
    ),
    Exercise(
        id = "u20_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对 面 有 家 书店",
        targetPinyin = "Duì miàn yǒu jiā shūdiàn",
        targetTranslation = "Di seberang ada toko buku.",
        options = listOf(
            "Di seberang ada toko buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di seberang ada toko buku.",
        audioToSpeak = "对面有家书店。"
    ),
    Exercise(
        id = "u20_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 坐 在 我 旁边",
        targetPinyin = "Qǐng zuò zài wǒ pángbiān",
        targetTranslation = "Silakan duduk di samping saya.",
        sentenceWithBlank = "Silakan duduk di samping saya. (arti 旁边 = ________)",
        options = listOf("sebelah kiri", "di samping", "kiri", "kanan"),
        correctAnswer = "di samping",
        audioToSpeak = "请坐在我旁边。"
    ),
    Exercise(
        id = "u20_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan duduk di samping saya.",
        targetHanzi = "请 坐 在 我 旁边",
        targetPinyin = "Qǐng zuò zài wǒ pángbiān",
        wordChips = listOf("坐:zuò", "在:zài", "我:wǒ", "旁边:pángbiān", "请:Qǐng"),
        correctAnswer = "请,坐,在,我,旁边",
        illustrationRes = 0,
        audioToSpeak = "请坐在我旁边。"
    ),
    Exercise(
        id = "u20_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di seberang ada toko buku.",
        targetHanzi = "对 面 有 家 书店",
        targetPinyin = "Duì miàn yǒu jiā shūdiàn",
        wordChips = listOf("对:Duì", "面:miàn", "有:yǒu", "家:jiā", "书店:shūdiàn"),
        correctAnswer = "对,面,有,家,书店",
        audioToSpeak = "对面有家书店。"
    )
)

val bab20Stage4Part2Exercises = listOf(
    Exercise(
        id = "u20_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旁边",
        targetPinyin = "pángbiān",
        targetTranslation = "di samping",
        correctAnswer = "di samping",
        audioToSpeak = "旁边",
        pictureOptions = listOf(
            PictureOption("u20_s4_p2_p1_1", "di samping", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s4_p2_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u20_s4_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u20_s4_p2_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u20_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面",
        targetPinyin = "miàn",
        targetTranslation = "sisi / permukaan",
        correctAnswer = "sisi / permukaan",
        audioToSpeak = "面",
        pictureOptions = listOf(
            PictureOption("u20_s4_p2_p2_1", "sisi / permukaan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u20_s4_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u20_s4_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u20_s4_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u20_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s4_p2_q3_pc1_opt1", "kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s4_p2_q3_pc1_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u20_s4_p2_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u20_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u20_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s4_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u20_s4_p2_q3_pc2_opt2", "sebelah kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s4_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u20_s4_p2_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u20_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s4_p2_q3_1", "旁边", "pángbiān", "di samping"),
            MatchPairItem("u20_s4_p2_q3_2", "面", "miàn", "sisi / permukaan"),
            MatchPairItem("u20_s4_p2_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s4_p2_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di samping",
        sentenceWithBlank = "旁边 (________)",
        targetHanzi = "旁边",
        targetPinyin = "pángbiān",
        correctAnswer = "pangbian",
        keyboardKeys = listOf("p", "a", "n", "g", "b", "i", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "旁边"
    ),
    Exercise(
        id = "u20_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sisi / permukaan",
        sentenceWithBlank = "面 (________)",
        targetHanzi = "面",
        targetPinyin = "miàn",
        correctAnswer = "mian",
        keyboardKeys = listOf("m", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "面"
    ),
    Exercise(
        id = "u20_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医院 旁边 就有 一家 24小时 药店",
        targetPinyin = "Yīyuàn pángbiān jiùyǒu yìjiā èrshísìxiǎoshí yàodiàn",
        targetTranslation = "Di samping rumah sakit langsung ada apotek 24 jam.",
        options = listOf(
            "Di samping rumah sakit langsung ada apotek 24 jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di samping rumah sakit langsung ada apotek 24 jam.",
        audioToSpeak = "医院旁边就有一家24小时药店。"
    ),
    Exercise(
        id = "u20_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "湖面上 倒映 着 岸边 的 绿树",
        targetPinyin = "Húmiànshàng dàoyìng zhe ànbiān de lǜshù",
        targetTranslation = "Di permukaan danau memantul pepohonan hijau di tepi.",
        options = listOf(
            "Di permukaan danau memantul pepohonan hijau di tepi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di permukaan danau memantul pepohonan hijau di tepi.",
        audioToSpeak = "湖面上倒映着岸边的绿树。"
    ),
    Exercise(
        id = "u20_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "医院 旁边 就有 一家 24小时 药店",
        targetPinyin = "Yīyuàn pángbiān jiùyǒu yìjiā èrshísìxiǎoshí yàodiàn",
        targetTranslation = "Di samping rumah sakit langsung ada apotek 24 jam.",
        sentenceWithBlank = "Di samping rumah sakit langsung ada apotek 24 jam. (arti 旁边 = ________)",
        options = listOf("kanan", "di samping", "sebelah kiri", "kiri"),
        correctAnswer = "di samping",
        audioToSpeak = "医院旁边就有一家24小时药店。"
    ),
    Exercise(
        id = "u20_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di samping rumah sakit langsung ada apotek 24 jam.",
        targetHanzi = "医院 旁边 就有 一家 24小时 药店",
        targetPinyin = "Yīyuàn pángbiān jiùyǒu yìjiā èrshísìxiǎoshí yàodiàn",
        wordChips = listOf("24小时:èrshísìxiǎoshí", "旁边:pángbiān", "就有:jiùyǒu", "药店:yàodiàn", "医院:Yīyuàn", "一家:yìjiā"),
        correctAnswer = "医院,旁边,就有,一家,24小时,药店",
        illustrationRes = 0,
        audioToSpeak = "医院旁边就有一家24小时药店。"
    ),
    Exercise(
        id = "u20_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di permukaan danau memantul pepohonan hijau di tepi.",
        targetHanzi = "湖面上 倒映 着 岸边 的 绿树",
        targetPinyin = "Húmiànshàng dàoyìng zhe ànbiān de lǜshù",
        wordChips = listOf("的:de", "着:zhe", "湖面上:Húmiànshàng", "岸边:ànbiān", "倒映:dàoyìng", "绿树:lǜshù"),
        correctAnswer = "湖面上,倒映,着,岸边,的,绿树",
        audioToSpeak = "湖面上倒映着岸边的绿树。"
    )
)
