package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 33 - Stage 5: Jas Hujan, Payung & Kuning
 * Kosakata: 雨衣 (yǔyī), 伞 (sǎn), 黄色 (huángsè)
 */

val bab33Stage5Part1Exercises = listOf(
    Exercise(
        id = "u33_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "骑车下雨穿雨衣更安全",
        targetPinyin = "Qíchē xiàyǔchuān yǔyī gèng ānquán",
        targetTranslation = "Naik sepeda saat hujan memakai jas hujan lebih aman.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("骑车:Qíchē", "安全:ānquán", "下雨穿:xiàyǔchuān", "更:gèng", "雨衣:yǔyī"),
        correctAnswer = "骑车,下雨穿,雨衣,更,安全",
        audioToSpeak = "骑车下雨穿雨衣更安全。"
    ),
    Exercise(
        id = "u33_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门记得带把伞",
        targetPinyin = "Chūmén jìde dài bǎ sǎn",
        targetTranslation = "Keluar rumah ingat bawa payung.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("出门:Chūmén", "带:dài", "记得:jìde", "把:bǎ", "伞:sǎn"),
        correctAnswer = "出门,记得,带,把,伞",
        audioToSpeak = "出门记得带把伞。"
    ),
    Exercise(
        id = "u33_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "骑车下雨穿雨衣更安全",
        targetPinyin = "Qíchē xiàyǔchuān yǔyī gèng ānquán",
        targetTranslation = "Naik sepeda saat hujan memakai jas hujan lebih aman.",
        sentenceWithBlank = "____ 下雨穿 雨衣 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("骑车:Qíchē", "安全:ānquán", "下雨穿:xiàyǔchuān", "更:gèng"),
        correctAnswer = "骑车,安全",
        audioToSpeak = "骑车下雨穿雨衣更安全。"
    ),
    Exercise(
        id = "u33_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门记得带把伞",
        targetPinyin = "Chūmén jìde dài bǎ sǎn",
        targetTranslation = "Keluar rumah ingat bawa payung.",
        sentenceWithBlank = "____ 记得 带 把 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "伞:sǎn", "带:dài", "记得:jìde"),
        correctAnswer = "出门,伞",
        audioToSpeak = "出门记得带把伞。"
    ),
    Exercise(
        id = "u33_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雨衣",
        targetPinyin = "yǔyī",
        targetTranslation = "jas hujan",
        correctAnswer = "jas hujan",
        audioToSpeak = "雨衣",
        pictureOptions = listOf(
            PictureOption("u33_s5_p1_p1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u33_s5_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u33_s5_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u33_s5_p1_p1_1", "jas hujan", "", R.drawable.art_cloth_coat, true)
        )
    ),
    Exercise(
        id = "u33_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伞",
        targetPinyin = "sǎn",
        targetTranslation = "payung",
        correctAnswer = "payung",
        audioToSpeak = "伞",
        pictureOptions = listOf(
            PictureOption("u33_s5_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u33_s5_p1_p2_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u33_s5_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u33_s5_p1_p2_1", "payung", "", R.drawable.art_cloth_umbrella, true)
        )
    ),
    Exercise(
        id = "u33_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s5_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u33_s5_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u33_s5_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u33_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s5_p1_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u33_s5_p1_q3_pc2_opt2", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s5_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u33_s5_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u33_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p1_q3_1", "雨衣", "yǔyī", "jas hujan"),
            MatchPairItem("u33_s5_p1_q3_2", "伞", "sǎn", "payung"),
            MatchPairItem("u33_s5_p1_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s5_p1_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jas hujan",
        sentenceWithBlank = "雨衣 (________)",
        targetHanzi = "雨衣",
        targetPinyin = "yǔyī",
        correctAnswer = "yuyi",
        keyboardKeys = listOf("y", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "雨衣"
    ),
    Exercise(
        id = "u33_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "payung",
        sentenceWithBlank = "伞 (________)",
        targetHanzi = "伞",
        targetPinyin = "sǎn",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "伞"
    ),
    Exercise(
        id = "u33_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "骑车 下雨穿 雨衣 更 安全",
        targetPinyin = "Qíchē xiàyǔchuān yǔyī gèng ānquán",
        targetTranslation = "Naik sepeda saat hujan memakai jas hujan lebih aman.",
        options = listOf(
            "Naik sepeda saat hujan memakai jas hujan lebih aman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik sepeda saat hujan memakai jas hujan lebih aman.",
        audioToSpeak = "骑车下雨穿雨衣更安全。"
    ),
    Exercise(
        id = "u33_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 记得 带 把 伞",
        targetPinyin = "Chūmén jìde dài bǎ sǎn",
        targetTranslation = "Keluar rumah ingat bawa payung.",
        options = listOf(
            "Keluar rumah ingat bawa payung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keluar rumah ingat bawa payung.",
        audioToSpeak = "出门记得带把伞。"
    ),
    Exercise(
        id = "u33_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "骑车 下雨穿 雨衣 更 安全",
        targetPinyin = "Qíchē xiàyǔchuān yǔyī gèng ānquán",
        targetTranslation = "Naik sepeda saat hujan memakai jas hujan lebih aman.",
        sentenceWithBlank = "Naik sepeda saat hujan memakai ________ lebih aman.",
        options = listOf("baju atasan", "mantel panjang", "kemeja", "jas hujan"),
        correctAnswer = "jas hujan",
        audioToSpeak = "骑车下雨穿雨衣更安全。"
    ),
    Exercise(
        id = "u33_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik sepeda saat hujan memakai jas hujan lebih aman.",
        targetHanzi = "骑车 下雨穿 雨衣 更 安全",
        targetPinyin = "Qíchē xiàyǔchuān yǔyī gèng ānquán",
        wordChips = listOf("骑车:Qíchē", "安全:ānquán", "下雨穿:xiàyǔchuān", "更:gèng", "雨衣:yǔyī"),
        correctAnswer = "骑车,下雨穿,雨衣,更,安全",
        illustrationRes = 0,
        audioToSpeak = "骑车下雨穿雨衣更安全。"
    ),
    Exercise(
        id = "u33_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Keluar rumah ingat bawa payung.",
        targetHanzi = "出门 记得 带 把 伞",
        targetPinyin = "Chūmén jìde dài bǎ sǎn",
        wordChips = listOf("出门:Chūmén", "带:dài", "记得:jìde", "把:bǎ", "伞:sǎn"),
        correctAnswer = "出门,记得,带,把,伞",
        audioToSpeak = "出门记得带把伞。"
    )
)

val bab33Stage5Part2Exercises = listOf(
    Exercise(
        id = "u33_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伞",
        targetPinyin = "sǎn",
        targetTranslation = "payung",
        correctAnswer = "payung",
        audioToSpeak = "伞",
        pictureOptions = listOf(
            PictureOption("u33_s5_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u33_s5_p2_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u33_s5_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u33_s5_p2_p1_1", "payung", "", R.drawable.art_cloth_umbrella, true)
        )
    ),
    Exercise(
        id = "u33_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄色",
        targetPinyin = "huángsè",
        targetTranslation = "warna kuning",
        correctAnswer = "warna kuning",
        audioToSpeak = "黄色",
        pictureOptions = listOf(
            PictureOption("u33_s5_p2_p2_1", "warna kuning", "", R.drawable.art_hobby_painting, true),
            PictureOption("u33_s5_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u33_s5_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u33_s5_p2_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u33_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s5_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u33_s5_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u33_s5_p2_q3_pc1_opt1", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u33_s5_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, true)
        )
    ),
    Exercise(
        id = "u33_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s5_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u33_s5_p2_q3_pc2_opt3", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s5_p2_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u33_s5_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u33_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p2_q3_1", "伞", "sǎn", "payung"),
            MatchPairItem("u33_s5_p2_q3_2", "黄色", "huángsè", "warna kuning"),
            MatchPairItem("u33_s5_p2_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s5_p2_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "payung",
        sentenceWithBlank = "伞 (________)",
        targetHanzi = "伞",
        targetPinyin = "sǎn",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "伞"
    ),
    Exercise(
        id = "u33_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna kuning",
        sentenceWithBlank = "黄色 (________)",
        targetHanzi = "黄色",
        targetPinyin = "huángsè",
        correctAnswer = "huangse",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "s", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "黄色"
    ),
    Exercise(
        id = "u33_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 公园里 满地 黄色的 银杏叶 真美",
        targetPinyin = "Qiūtiān gōngyuánlǐ mǎndì huángsède yínxìngyè zhēnměi",
        targetTranslation = "Musim gugur di taman penuh daun ginkgo kuning, indah sekali.",
        options = listOf(
            "Musim gugur di taman penuh daun ginkgo kuning, indah sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim gugur di taman penuh daun ginkgo kuning, indah sekali.",
        audioToSpeak = "秋天公园里满地黄色的银杏叶真美。"
    ),
    Exercise(
        id = "u33_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这把折叠 伞很 轻巧 放在 包里正 合适",
        targetPinyin = "Zhèbǎzhédié sǎnhěn qīngqiǎo fàngzài bāolǐzhèng héshì",
        targetTranslation = "Payung lipat ini sangat ringan, pas ditaruh di dalam tas.",
        options = listOf(
            "Payung lipat ini sangat ringan, pas ditaruh di dalam tas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Payung lipat ini sangat ringan, pas ditaruh di dalam tas.",
        audioToSpeak = "这把折叠伞很轻巧放在包里正合适。"
    ),
    Exercise(
        id = "u33_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "秋天 公园里 满地 黄色的 银杏叶 真美",
        targetPinyin = "Qiūtiān gōngyuánlǐ mǎndì huángsède yínxìngyè zhēnměi",
        targetTranslation = "Musim gugur di taman penuh daun ginkgo kuning, indah sekali.",
        sentenceWithBlank = "Arti dari 「伞」 adalah ________.",
        options = listOf("mantel panjang", "payung", "kemeja", "baju atasan"),
        correctAnswer = "payung",
        audioToSpeak = "秋天公园里满地黄色的银杏叶真美。"
    ),
    Exercise(
        id = "u33_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur di taman penuh daun ginkgo kuning, indah sekali.",
        targetHanzi = "秋天 公园里 满地 黄色的 银杏叶 真美",
        targetPinyin = "Qiūtiān gōngyuánlǐ mǎndì huángsède yínxìngyè zhēnměi",
        wordChips = listOf("银杏叶:yínxìngyè", "满地:mǎndì", "秋天:Qiūtiān", "黄色的:huángsède", "真美:zhēnměi", "公园里:gōngyuánlǐ"),
        correctAnswer = "秋天,公园里,满地,黄色的,银杏叶,真美",
        illustrationRes = 0,
        audioToSpeak = "秋天公园里满地黄色的银杏叶真美。"
    ),
    Exercise(
        id = "u33_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Payung lipat ini sangat ringan, pas ditaruh di dalam tas.",
        targetHanzi = "这把折叠 伞很 轻巧 放在 包里正 合适",
        targetPinyin = "Zhèbǎzhédié sǎnhěn qīngqiǎo fàngzài bāolǐzhèng héshì",
        wordChips = listOf("这把折叠:Zhèbǎzhédié", "轻巧:qīngqiǎo", "包里正:bāolǐzhèng", "合适:héshì", "放在:fàngzài", "伞很:sǎnhěn"),
        correctAnswer = "这把折叠,伞很,轻巧,放在,包里正,合适",
        audioToSpeak = "这把折叠伞很轻巧放在包里正合适。"
    )
)
