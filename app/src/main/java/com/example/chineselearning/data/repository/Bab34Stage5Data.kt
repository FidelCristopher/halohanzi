package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 34 - Stage 5: Botol, Minuman & Bir
 * Kosakata: 瓶子 (píngzi), 饮料 (yǐnliào), 啤酒 (píjiǔ)
 */

val bab34Stage5Part1Exercises = listOf(
    Exercise(
        id = "u34_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "空瓶子请放回收箱",
        targetPinyin = "Kōng píngzi qǐng fàng huíshōuxiāng",
        targetTranslation = "Botol kosong harap masukkan ke kotak daur ulang.",
        dialogueSpeakerText = "少喝甜饮料多喝水",
        dialogueSpeakerPinyin = "Shǎohē tián yǐnliào duō hēshuǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("放:fàng", "回收箱:huíshōuxiāng", "瓶子:píngzi", "空:Kōng", "请:qǐng"),
        correctAnswer = "空,瓶子,请,放,回收箱",
        audioToSpeak = "空瓶子请放回收箱。"
    ),
    Exercise(
        id = "u34_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "少喝甜饮料多喝水",
        targetPinyin = "Shǎohē tián yǐnliào duō hēshuǐ",
        targetTranslation = "Kurangi minuman manis, perbanyak air putih.",
        dialogueSpeakerText = "空瓶子请放回收箱",
        dialogueSpeakerPinyin = "Kōng píngzi qǐng fàng huíshōuxiāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喝水:hēshuǐ", "饮料:yǐnliào", "甜:tián", "少喝:Shǎohē", "多:duō"),
        correctAnswer = "少喝,甜,饮料,多,喝水",
        audioToSpeak = "少喝甜饮料多喝水。"
    ),
    Exercise(
        id = "u34_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "空瓶子请放回收箱",
        targetPinyin = "Kōng píngzi qǐng fàng huíshōuxiāng",
        targetTranslation = "Botol kosong harap masukkan ke kotak daur ulang.",
        sentenceWithBlank = "____ 瓶子 请 放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("空:Kōng", "回收箱:huíshōuxiāng", "放:fàng", "瓶子:píngzi"),
        correctAnswer = "空,回收箱",
        audioToSpeak = "空瓶子请放回收箱。"
    ),
    Exercise(
        id = "u34_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "少喝甜饮料多喝水",
        targetPinyin = "Shǎohē tián yǐnliào duō hēshuǐ",
        targetTranslation = "Kurangi minuman manis, perbanyak air putih.",
        sentenceWithBlank = "____ 甜 饮料 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("少喝:Shǎohē", "喝水:hēshuǐ", "饮料:yǐnliào", "甜:tián"),
        correctAnswer = "少喝,喝水",
        audioToSpeak = "少喝甜饮料多喝水。"
    ),
    Exercise(
        id = "u34_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瓶子",
        targetPinyin = "píngzi",
        targetTranslation = "botol",
        correctAnswer = "botol",
        audioToSpeak = "瓶子",
        pictureOptions = listOf(
            PictureOption("u34_s5_p1_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u34_s5_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u34_s5_p1_p1_1", "botol", "", R.drawable.art_food_cup, true),
            PictureOption("u34_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u34_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮料",
        targetPinyin = "yǐnliào",
        targetTranslation = "minuman ringan",
        correctAnswer = "minuman ringan",
        audioToSpeak = "饮料",
        pictureOptions = listOf(
            PictureOption("u34_s5_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u34_s5_p1_p2_1", "minuman ringan", "", R.drawable.art_food_straw, true),
            PictureOption("u34_s5_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u34_s5_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u34_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s5_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u34_s5_p1_q3_pc1_opt1", "kue tart / cake", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s5_p1_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u34_s5_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u34_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s5_p1_q3_pc2_opt2", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s5_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u34_s5_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u34_s5_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u34_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p1_q3_1", "瓶子", "píngzi", "botol"),
            MatchPairItem("u34_s5_p1_q3_2", "饮料", "yǐnliào", "minuman ringan"),
            MatchPairItem("u34_s5_p1_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s5_p1_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "botol",
        sentenceWithBlank = "瓶子 (________)",
        targetHanzi = "瓶子",
        targetPinyin = "píngzi",
        correctAnswer = "pingzi",
        keyboardKeys = listOf("p", "i", "n", "g", "z", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "瓶子"
    ),
    Exercise(
        id = "u34_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman ringan",
        sentenceWithBlank = "饮料 (________)",
        targetHanzi = "饮料",
        targetPinyin = "yǐnliào",
        correctAnswer = "yinliao",
        keyboardKeys = listOf("y", "i", "n", "l", "a", "o", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "饮料"
    ),
    Exercise(
        id = "u34_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "空 瓶子 请 放 回收箱",
        targetPinyin = "Kōng píngzi qǐng fàng huíshōuxiāng",
        targetTranslation = "Botol kosong harap masukkan ke kotak daur ulang.",
        options = listOf(
            "Botol kosong harap masukkan ke kotak daur ulang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Botol kosong harap masukkan ke kotak daur ulang.",
        audioToSpeak = "空瓶子请放回收箱。"
    ),
    Exercise(
        id = "u34_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "少喝 甜 饮料 多 喝水",
        targetPinyin = "Shǎohē tián yǐnliào duō hēshuǐ",
        targetTranslation = "Kurangi minuman manis, perbanyak air putih.",
        options = listOf(
            "Kurangi minuman manis, perbanyak air putih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kurangi minuman manis, perbanyak air putih.",
        audioToSpeak = "少喝甜饮料多喝水。"
    ),
    Exercise(
        id = "u34_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "空 瓶子 请 放 回收箱",
        targetPinyin = "Kōng píngzi qǐng fàng huíshōuxiāng",
        targetTranslation = "Botol kosong harap masukkan ke kotak daur ulang.",
        sentenceWithBlank = "________ kosong harap masukkan ke kotak daur ulang.",
        options = listOf("kenyang", "kue tart", "botol", "haus"),
        correctAnswer = "botol",
        audioToSpeak = "空瓶子请放回收箱。"
    ),
    Exercise(
        id = "u34_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Botol kosong harap masukkan ke kotak daur ulang.",
        targetHanzi = "空 瓶子 请 放 回收箱",
        targetPinyin = "Kōng píngzi qǐng fàng huíshōuxiāng",
        wordChips = listOf("放:fàng", "回收箱:huíshōuxiāng", "瓶子:píngzi", "空:Kōng", "请:qǐng"),
        correctAnswer = "空,瓶子,请,放,回收箱",
        illustrationRes = 0,
        audioToSpeak = "空瓶子请放回收箱。"
    ),
    Exercise(
        id = "u34_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kurangi minuman manis, perbanyak air putih.",
        targetHanzi = "少喝 甜 饮料 多 喝水",
        targetPinyin = "Shǎohē tián yǐnliào duō hēshuǐ",
        wordChips = listOf("喝水:hēshuǐ", "饮料:yǐnliào", "甜:tián", "少喝:Shǎohē", "多:duō"),
        correctAnswer = "少喝,甜,饮料,多,喝水",
        audioToSpeak = "少喝甜饮料多喝水。"
    )
)

val bab34Stage5Part2Exercises = listOf(
    Exercise(
        id = "u34_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮料",
        targetPinyin = "yǐnliào",
        targetTranslation = "minuman ringan",
        correctAnswer = "minuman ringan",
        audioToSpeak = "饮料",
        pictureOptions = listOf(
            PictureOption("u34_s5_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u34_s5_p2_p1_1", "minuman ringan", "", R.drawable.art_food_straw, true),
            PictureOption("u34_s5_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u34_s5_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u34_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啤酒",
        targetPinyin = "píjiǔ",
        targetTranslation = "bir",
        correctAnswer = "bir",
        audioToSpeak = "啤酒",
        pictureOptions = listOf(
            PictureOption("u34_s5_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u34_s5_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u34_s5_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u34_s5_p2_p2_1", "bir", "", R.drawable.art_food_straw, true)
        )
    ),
    Exercise(
        id = "u34_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s5_p2_q3_pc1_opt1", "kue tart / cake", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s5_p2_q3_pc1_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u34_s5_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u34_s5_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u34_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s5_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u34_s5_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u34_s5_p2_q3_pc2_opt4", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s5_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u34_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p2_q3_1", "饮料", "yǐnliào", "minuman ringan"),
            MatchPairItem("u34_s5_p2_q3_2", "啤酒", "píjiǔ", "bir"),
            MatchPairItem("u34_s5_p2_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s5_p2_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman ringan",
        sentenceWithBlank = "饮料 (________)",
        targetHanzi = "饮料",
        targetPinyin = "yǐnliào",
        correctAnswer = "yinliao",
        keyboardKeys = listOf("y", "i", "n", "l", "a", "o", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "饮料"
    ),
    Exercise(
        id = "u34_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bir",
        sentenceWithBlank = "啤酒 (________)",
        targetHanzi = "啤酒",
        targetPinyin = "píjiǔ",
        correctAnswer = "pijiu",
        keyboardKeys = listOf("p", "i", "j", "u", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "啤酒"
    ),
    Exercise(
        id = "u34_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "聚餐时 爸爸 喜欢 喝一 小杯冰 啤酒",
        targetPinyin = "Jùcānshí bàba xǐhuan hēyì xiǎobēibīng píjiǔ",
        targetTranslation = "Saat makan bersama ayah suka minum segelas kecil bir dingin.",
        options = listOf(
            "Saat makan bersama ayah suka minum segelas kecil bir dingin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat makan bersama ayah suka minum segelas kecil bir dingin.",
        audioToSpeak = "聚餐时爸爸喜欢喝一小杯冰啤酒。"
    ),
    Exercise(
        id = "u34_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个玻璃 瓶子很 好看 可以 用来插 鲜花",
        targetPinyin = "Zhègebōli píngzihěn hǎokàn kěyǐ yòngláichā xiānhuā",
        targetTranslation = "Botol kaca ini sangat cantik, bisa dipakai untuk vas bunga.",
        options = listOf(
            "Botol kaca ini sangat cantik, bisa dipakai untuk vas bunga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Botol kaca ini sangat cantik, bisa dipakai untuk vas bunga.",
        audioToSpeak = "这个玻璃瓶子很好看可以用来插鲜花。"
    ),
    Exercise(
        id = "u34_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "聚餐时 爸爸 喜欢 喝一 小杯冰 啤酒",
        targetPinyin = "Jùcānshí bàba xǐhuan hēyì xiǎobēibīng píjiǔ",
        targetTranslation = "Saat makan bersama ayah suka minum segelas kecil bir dingin.",
        sentenceWithBlank = "Arti dari 「饮料」 adalah ________.",
        options = listOf("kue tart", "haus", "kenyang", "minuman ringan"),
        correctAnswer = "minuman ringan",
        audioToSpeak = "聚餐时爸爸喜欢喝一小杯冰啤酒。"
    ),
    Exercise(
        id = "u34_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat makan bersama ayah suka minum segelas kecil bir dingin.",
        targetHanzi = "聚餐时 爸爸 喜欢 喝一 小杯冰 啤酒",
        targetPinyin = "Jùcānshí bàba xǐhuan hēyì xiǎobēibīng píjiǔ",
        wordChips = listOf("聚餐时:Jùcānshí", "小杯冰:xiǎobēibīng", "爸爸:bàba", "喝一:hēyì", "喜欢:xǐhuan", "啤酒:píjiǔ"),
        correctAnswer = "聚餐时,爸爸,喜欢,喝一,小杯冰,啤酒",
        illustrationRes = 0,
        audioToSpeak = "聚餐时爸爸喜欢喝一小杯冰啤酒。"
    ),
    Exercise(
        id = "u34_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Botol kaca ini sangat cantik, bisa dipakai untuk vas bunga.",
        targetHanzi = "这个玻璃 瓶子很 好看 可以 用来插 鲜花",
        targetPinyin = "Zhègebōli píngzihěn hǎokàn kěyǐ yòngláichā xiānhuā",
        wordChips = listOf("这个玻璃:Zhègebōli", "好看:hǎokàn", "用来插:yòngláichā", "鲜花:xiānhuā", "可以:kěyǐ", "瓶子很:píngzihěn"),
        correctAnswer = "这个玻璃,瓶子很,好看,可以,用来插,鲜花",
        audioToSpeak = "这个玻璃瓶子很好看可以用来插鲜花。"
    )
)
