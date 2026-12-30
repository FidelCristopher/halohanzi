package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 38 - Stage 2: Kapal, Stasiun & Melewati
 * Kosakata: 船 (chuán), 站 (zhàn), 经过 (jīngguò)
 */

val bab38Stage2Part1Exercises = listOf(
    Exercise(
        id = "u38_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们坐船去对岸",
        targetPinyin = "Wǒmen zuò chuán qù duìàn",
        targetTranslation = "Kami naik perahu ke seberang.",
        dialogueSpeakerText = "下一站是图书馆",
        dialogueSpeakerPinyin = "Xiàyí zhàn shì túshūguǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("对岸:duìàn", "我们:Wǒmen", "去:qù", "船:chuán", "坐:zuò"),
        correctAnswer = "我们,坐,船,去,对岸",
        audioToSpeak = "我们坐船去对岸。"
    ),
    Exercise(
        id = "u38_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下一站是图书馆",
        targetPinyin = "Xiàyí zhàn shì túshūguǎn",
        targetTranslation = "Halte berikutnya adalah perpustakaan.",
        dialogueSpeakerText = "我们坐船去对岸",
        dialogueSpeakerPinyin = "Wǒmen zuò chuán qù duìàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("站:zhàn", "图书馆:túshūguǎn", "下一:Xiàyí", "是:shì"),
        correctAnswer = "下一,站,是,图书馆",
        audioToSpeak = "下一站是图书馆。"
    ),
    Exercise(
        id = "u38_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们坐船去对岸",
        targetPinyin = "Wǒmen zuò chuán qù duìàn",
        targetTranslation = "Kami naik perahu ke seberang.",
        sentenceWithBlank = "____ 坐 船 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "对岸:duìàn", "去:qù", "船:chuán"),
        correctAnswer = "我们,对岸",
        audioToSpeak = "我们坐船去对岸。"
    ),
    Exercise(
        id = "u38_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下一站是图书馆",
        targetPinyin = "Xiàyí zhàn shì túshūguǎn",
        targetTranslation = "Halte berikutnya adalah perpustakaan.",
        sentenceWithBlank = "____ 站 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下一:Xiàyí", "图书馆:túshūguǎn", "站:zhàn", "是:shì"),
        correctAnswer = "下一,图书馆",
        audioToSpeak = "下一站是图书馆。"
    ),
    Exercise(
        id = "u38_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "船",
        targetPinyin = "chuán",
        targetTranslation = "kapal / perahu",
        correctAnswer = "kapal / perahu",
        audioToSpeak = "船",
        pictureOptions = listOf(
            PictureOption("u38_s2_p1_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u38_s2_p1_p1_1", "kapal / perahu", "", R.drawable.art_sport_swim, true),
            PictureOption("u38_s2_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u38_s2_p1_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u38_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        targetTranslation = "stasiun / halte",
        correctAnswer = "stasiun / halte",
        audioToSpeak = "站",
        pictureOptions = listOf(
            PictureOption("u38_s2_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u38_s2_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u38_s2_p1_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u38_s2_p1_p2_1", "stasiun / halte", "", R.drawable.art_trans_train_station, true)
        )
    ),
    Exercise(
        id = "u38_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s2_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u38_s2_p1_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u38_s2_p1_q3_pc1_opt3", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u38_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s2_p1_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u38_s2_p1_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u38_s2_p1_q3_pc2_opt2", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s2_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u38_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p1_q3_1", "船", "chuán", "kapal / perahu"),
            MatchPairItem("u38_s2_p1_q3_2", "站", "zhàn", "stasiun / halte"),
            MatchPairItem("u38_s2_p1_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s2_p1_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapal / perahu",
        sentenceWithBlank = "船 (________)",
        targetHanzi = "船",
        targetPinyin = "chuán",
        correctAnswer = "chuan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "船"
    ),
    Exercise(
        id = "u38_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stasiun / halte",
        sentenceWithBlank = "站 (________)",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        correctAnswer = "zhan",
        keyboardKeys = listOf("z", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "站"
    ),
    Exercise(
        id = "u38_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 坐 船 去 对岸",
        targetPinyin = "Wǒmen zuò chuán qù duìàn",
        targetTranslation = "Kami naik perahu ke seberang.",
        options = listOf(
            "Kami naik perahu ke seberang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami naik perahu ke seberang.",
        audioToSpeak = "我们坐船去对岸。"
    ),
    Exercise(
        id = "u38_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下一 站 是 图书馆",
        targetPinyin = "Xiàyí zhàn shì túshūguǎn",
        targetTranslation = "Halte berikutnya adalah perpustakaan.",
        options = listOf(
            "Halte berikutnya adalah perpustakaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halte berikutnya adalah perpustakaan.",
        audioToSpeak = "下一站是图书馆。"
    ),
    Exercise(
        id = "u38_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 坐 船 去 对岸",
        targetPinyin = "Wǒmen zuò chuán qù duìàn",
        targetTranslation = "Kami naik perahu ke seberang.",
        sentenceWithBlank = "Arti dari 「船」 adalah ________.",
        options = listOf("sepeda", "kereta cepat", "mobil", "kapal"),
        correctAnswer = "kapal",
        audioToSpeak = "我们坐船去对岸。"
    ),
    Exercise(
        id = "u38_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami naik perahu ke seberang.",
        targetHanzi = "我们 坐 船 去 对岸",
        targetPinyin = "Wǒmen zuò chuán qù duìàn",
        wordChips = listOf("对岸:duìàn", "我们:Wǒmen", "去:qù", "船:chuán", "坐:zuò"),
        correctAnswer = "我们,坐,船,去,对岸",
        illustrationRes = 0,
        audioToSpeak = "我们坐船去对岸。"
    ),
    Exercise(
        id = "u38_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Halte berikutnya adalah perpustakaan.",
        targetHanzi = "下一 站 是 图书馆",
        targetPinyin = "Xiàyí zhàn shì túshūguǎn",
        wordChips = listOf("站:zhàn", "图书馆:túshūguǎn", "下一:Xiàyí", "是:shì"),
        correctAnswer = "下一,站,是,图书馆",
        audioToSpeak = "下一站是图书馆。"
    )
)

val bab38Stage2Part2Exercises = listOf(
    Exercise(
        id = "u38_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        targetTranslation = "stasiun / halte",
        correctAnswer = "stasiun / halte",
        audioToSpeak = "站",
        pictureOptions = listOf(
            PictureOption("u38_s2_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u38_s2_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u38_s2_p2_p1_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u38_s2_p2_p1_1", "stasiun / halte", "", R.drawable.art_trans_train_station, true)
        )
    ),
    Exercise(
        id = "u38_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经过",
        targetPinyin = "jīngguò",
        targetTranslation = "melewati",
        correctAnswer = "melewati",
        audioToSpeak = "经过",
        pictureOptions = listOf(
            PictureOption("u38_s2_p2_p2_1", "melewati", "", R.drawable.art_trans_go, true),
            PictureOption("u38_s2_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s2_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u38_s2_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u38_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s2_p2_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s2_p2_q3_pc1_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u38_s2_p2_q3_pc1_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u38_s2_p2_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u38_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s2_p2_q3_pc2_opt4", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s2_p2_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u38_s2_p2_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u38_s2_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u38_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p2_q3_1", "站", "zhàn", "stasiun / halte"),
            MatchPairItem("u38_s2_p2_q3_2", "经过", "jīngguò", "melewati"),
            MatchPairItem("u38_s2_p2_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s2_p2_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stasiun / halte",
        sentenceWithBlank = "站 (________)",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        correctAnswer = "zhan",
        keyboardKeys = listOf("z", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "站"
    ),
    Exercise(
        id = "u38_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melewati",
        sentenceWithBlank = "经过 (________)",
        targetHanzi = "经过",
        targetPinyin = "jīngguò",
        correctAnswer = "jingguo",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "o", "a", "e", "b", "d", "h", "l"),
        audioToSpeak = "经过"
    ),
    Exercise(
        id = "u38_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这趟 公交车 经过市 中心和 火车 站",
        targetPinyin = "Zhètàng gōngjiāochē jīngguòshì zhōngxīnhé huǒchē zhàn",
        targetTranslation = "Bus ini melewati pusat kota dan stasiun kereta api.",
        options = listOf(
            "Bus ini melewati pusat kota dan stasiun kereta api.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bus ini melewati pusat kota dan stasiun kereta api.",
        audioToSpeak = "这趟公交车经过市中心和火车站。"
    ),
    Exercise(
        id = "u38_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 坐游船 欣赏两岸 灯光 真是种 享受",
        targetPinyin = "Bàngwǎn zuòyóuchuán xīnshǎngliǎngàn dēngguāng zhēnshìzhǒng xiǎngshòu",
        targetTranslation = "Sore hari naik kapal wisata menikmati lampu tepian sungguh menyenangkan.",
        options = listOf(
            "Sore hari naik kapal wisata menikmati lampu tepian sungguh menyenangkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore hari naik kapal wisata menikmati lampu tepian sungguh menyenangkan.",
        audioToSpeak = "傍晚坐游船欣赏两岸灯光真是种享受。"
    ),
    Exercise(
        id = "u38_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这趟 公交车 经过市 中心和 火车 站",
        targetPinyin = "Zhètàng gōngjiāochē jīngguòshì zhōngxīnhé huǒchē zhàn",
        targetTranslation = "Bus ini melewati pusat kota dan stasiun kereta api.",
        sentenceWithBlank = "Bus ini melewati pusat kota dan ________ kereta api.",
        options = listOf("kereta cepat", "sepeda", "stasiun", "mobil"),
        correctAnswer = "stasiun",
        audioToSpeak = "这趟公交车经过市中心和火车站。"
    ),
    Exercise(
        id = "u38_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bus ini melewati pusat kota dan stasiun kereta api.",
        targetHanzi = "这趟 公交车 经过市 中心和 火车 站",
        targetPinyin = "Zhètàng gōngjiāochē jīngguòshì zhōngxīnhé huǒchē zhàn",
        wordChips = listOf("经过市:jīngguòshì", "这趟:Zhètàng", "中心和:zhōngxīnhé", "火车:huǒchē", "站:zhàn", "公交车:gōngjiāochē"),
        correctAnswer = "这趟,公交车,经过市,中心和,火车,站",
        illustrationRes = 0,
        audioToSpeak = "这趟公交车经过市中心和火车站。"
    ),
    Exercise(
        id = "u38_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sore hari naik kapal wisata menikmati lampu tepian sungguh menyenangkan.",
        targetHanzi = "傍晚 坐游船 欣赏两岸 灯光 真是种 享受",
        targetPinyin = "Bàngwǎn zuòyóuchuán xīnshǎngliǎngàn dēngguāng zhēnshìzhǒng xiǎngshòu",
        wordChips = listOf("享受:xiǎngshòu", "灯光:dēngguāng", "欣赏两岸:xīnshǎngliǎngàn", "真是种:zhēnshìzhǒng", "傍晚:Bàngwǎn", "坐游船:zuòyóuchuán"),
        correctAnswer = "傍晚,坐游船,欣赏两岸,灯光,真是种,享受",
        audioToSpeak = "傍晚坐游船欣赏两岸灯光真是种享受。"
    )
)
