package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 4: Pesawat & Pergi
 * Kosakata: 飞机 (fēijī), 去 (qù)
 */

val bab10Stage4Part1Exercises = listOf(
    Exercise(
        id = "u10_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我坐飞机回国",
        targetPinyin = "Wǒ zuò fēijī huíguó",
        targetTranslation = "Saya pulang ke tanah air naik pesawat.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("飞机:fēijī", "我:Wǒ", "回国:huíguó", "坐:zuò"),
        correctAnswer = "我,坐,飞机,回国",
        audioToSpeak = "我坐飞机回国。"
    ),
    Exercise(
        id = "u10_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末你去哪儿",
        targetPinyin = "Zhōumò nǐ qù nǎr",
        targetTranslation = "Akhir pekan kamu pergi ke mana?",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("哪儿:nǎr", "你:nǐ", "周末:Zhōumò", "去:qù"),
        correctAnswer = "周末,你,去,哪儿",
        audioToSpeak = "周末你去哪儿。"
    ),
    Exercise(
        id = "u10_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我坐飞机回国",
        targetPinyin = "Wǒ zuò fēijī huíguó",
        targetTranslation = "Saya pulang ke tanah air naik pesawat.",
        sentenceWithBlank = "____ 坐 飞机 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "回国:huíguó", "飞机:fēijī", "坐:zuò"),
        correctAnswer = "我,回国",
        audioToSpeak = "我坐飞机回国。"
    ),
    Exercise(
        id = "u10_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末你去哪儿",
        targetPinyin = "Zhōumò nǐ qù nǎr",
        targetTranslation = "Akhir pekan kamu pergi ke mana?",
        sentenceWithBlank = "____ 你 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "哪儿:nǎr", "你:nǐ", "去:qù"),
        correctAnswer = "周末,哪儿",
        audioToSpeak = "周末你去哪儿。"
    ),
    Exercise(
        id = "u10_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞机",
        targetPinyin = "fēijī",
        targetTranslation = "pesawat terbang",
        correctAnswer = "pesawat terbang",
        audioToSpeak = "飞机",
        pictureOptions = listOf(
            PictureOption("u10_s4_p1_p1_1", "pesawat terbang", "", R.drawable.art_nature_bird, true),
            PictureOption("u10_s4_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u10_s4_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u10_s4_p1_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u10_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "去",
        targetPinyin = "qù",
        targetTranslation = "pergi",
        correctAnswer = "pergi",
        audioToSpeak = "去",
        pictureOptions = listOf(
            PictureOption("u10_s4_p1_p2_1", "pergi", "", R.drawable.art_trans_go, true),
            PictureOption("u10_s4_p1_p2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u10_s4_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u10_s4_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u10_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u10_s4_p1_q3_pc1_opt2", "kendaraan / mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u10_s4_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u10_s4_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u10_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s4_p1_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u10_s4_p1_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u10_s4_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u10_s4_p1_q3_pc2_opt4", "naik / duduk", "", R.drawable.art_fam_chair, true)
        )
    ),
    Exercise(
        id = "u10_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s4_p1_q3_1", "飞机", "fēijī", "pesawat terbang"),
            MatchPairItem("u10_s4_p1_q3_2", "去", "qù", "pergi"),
            MatchPairItem("u10_s4_p1_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s4_p1_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesawat terbang",
        sentenceWithBlank = "飞机 (________)",
        targetHanzi = "飞机",
        targetPinyin = "fēijī",
        correctAnswer = "feiji",
        keyboardKeys = listOf("f", "e", "i", "j", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "飞机"
    ),
    Exercise(
        id = "u10_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pergi",
        sentenceWithBlank = "去 (________)",
        targetHanzi = "去",
        targetPinyin = "qù",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "去"
    ),
    Exercise(
        id = "u10_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 坐 飞机 回国",
        targetPinyin = "Wǒ zuò fēijī huíguó",
        targetTranslation = "Saya pulang ke tanah air naik pesawat.",
        options = listOf(
            "Saya pulang ke tanah air naik pesawat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya pulang ke tanah air naik pesawat.",
        audioToSpeak = "我坐飞机回国。"
    ),
    Exercise(
        id = "u10_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 你 去 哪儿",
        targetPinyin = "Zhōumò nǐ qù nǎr",
        targetTranslation = "Akhir pekan kamu pergi ke mana?",
        options = listOf(
            "Akhir pekan kamu pergi ke mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kamu pergi ke mana?",
        audioToSpeak = "周末你去哪儿。"
    ),
    Exercise(
        id = "u10_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 坐 飞机 回国",
        targetPinyin = "Wǒ zuò fēijī huíguó",
        targetTranslation = "Saya pulang ke tanah air naik pesawat.",
        sentenceWithBlank = "Arti dari 「飞机」 adalah ________.",
        options = listOf("taksi", "pesawat terbang", "kendaraan", "naik"),
        correctAnswer = "pesawat terbang",
        audioToSpeak = "我坐飞机回国。"
    ),
    Exercise(
        id = "u10_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pulang ke tanah air naik pesawat.",
        targetHanzi = "我 坐 飞机 回国",
        targetPinyin = "Wǒ zuò fēijī huíguó",
        wordChips = listOf("飞机:fēijī", "我:Wǒ", "回国:huíguó", "坐:zuò"),
        correctAnswer = "我,坐,飞机,回国",
        illustrationRes = 0,
        audioToSpeak = "我坐飞机回国。"
    ),
    Exercise(
        id = "u10_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan kamu pergi ke mana?",
        targetHanzi = "周末 你 去 哪儿",
        targetPinyin = "Zhōumò nǐ qù nǎr",
        wordChips = listOf("哪儿:nǎr", "你:nǐ", "周末:Zhōumò", "去:qù"),
        correctAnswer = "周末,你,去,哪儿",
        audioToSpeak = "周末你去哪儿。"
    )
)

val bab10Stage4Part2Exercises = listOf(
    Exercise(
        id = "u10_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞机",
        targetPinyin = "fēijī",
        targetTranslation = "pesawat terbang",
        correctAnswer = "pesawat terbang",
        audioToSpeak = "飞机",
        pictureOptions = listOf(
            PictureOption("u10_s4_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u10_s4_p2_p1_1", "pesawat terbang", "", R.drawable.art_nature_bird, true),
            PictureOption("u10_s4_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u10_s4_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u10_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "去",
        targetPinyin = "qù",
        targetTranslation = "pergi",
        correctAnswer = "pergi",
        audioToSpeak = "去",
        pictureOptions = listOf(
            PictureOption("u10_s4_p2_p2_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u10_s4_p2_p2_1", "pergi", "", R.drawable.art_trans_go, true),
            PictureOption("u10_s4_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u10_s4_p2_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u10_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u10_s4_p2_q3_pc1_opt2", "kendaraan / mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u10_s4_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u10_s4_p2_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u10_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s4_p2_q3_pc2_opt3", "naik / duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u10_s4_p2_q3_pc2_opt2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u10_s4_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u10_s4_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u10_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s4_p2_q3_1", "飞机", "fēijī", "pesawat terbang"),
            MatchPairItem("u10_s4_p2_q3_2", "去", "qù", "pergi"),
            MatchPairItem("u10_s4_p2_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s4_p2_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesawat terbang",
        sentenceWithBlank = "飞机 (________)",
        targetHanzi = "飞机",
        targetPinyin = "fēijī",
        correctAnswer = "feiji",
        keyboardKeys = listOf("f", "e", "i", "j", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "飞机"
    ),
    Exercise(
        id = "u10_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pergi",
        sentenceWithBlank = "去 (________)",
        targetHanzi = "去",
        targetPinyin = "qù",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "去"
    ),
    Exercise(
        id = "u10_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这趟 飞机 上午 九 点 起飞",
        targetPinyin = "Zhètàng fēijī shàngwǔ jiǔ diǎn qǐfēi",
        targetTranslation = "Pesawat ini lepas landas pukul sembilan pagi.",
        options = listOf(
            "Pesawat ini lepas landas pukul sembilan pagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesawat ini lepas landas pukul sembilan pagi.",
        audioToSpeak = "这趟飞机上午九点起飞。"
    ),
    Exercise(
        id = "u10_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 下午 我去 机场 接 朋友",
        targetPinyin = "Míngtiān xiàwǔ wǒqù jīchǎng jiē péngyou",
        targetTranslation = "Besok sore saya pergi ke bandara menjemput teman.",
        options = listOf(
            "Besok sore saya pergi ke bandara menjemput teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok sore saya pergi ke bandara menjemput teman.",
        audioToSpeak = "明天下午我去机场接朋友。"
    ),
    Exercise(
        id = "u10_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这趟 飞机 上午 九 点 起飞",
        targetPinyin = "Zhètàng fēijī shàngwǔ jiǔ diǎn qǐfēi",
        targetTranslation = "Pesawat ini lepas landas pukul sembilan pagi.",
        sentenceWithBlank = "Arti dari 「飞机」 adalah ________.",
        options = listOf("kendaraan", "pesawat terbang", "taksi", "naik"),
        correctAnswer = "pesawat terbang",
        audioToSpeak = "这趟飞机上午九点起飞。"
    ),
    Exercise(
        id = "u10_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesawat ini lepas landas pukul sembilan pagi.",
        targetHanzi = "这趟 飞机 上午 九 点 起飞",
        targetPinyin = "Zhètàng fēijī shàngwǔ jiǔ diǎn qǐfēi",
        wordChips = listOf("上午:shàngwǔ", "飞机:fēijī", "这趟:Zhètàng", "点:diǎn", "九:jiǔ", "起飞:qǐfēi"),
        correctAnswer = "这趟,飞机,上午,九,点,起飞",
        illustrationRes = 0,
        audioToSpeak = "这趟飞机上午九点起飞。"
    ),
    Exercise(
        id = "u10_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok sore saya pergi ke bandara menjemput teman.",
        targetHanzi = "明天 下午 我去 机场 接 朋友",
        targetPinyin = "Míngtiān xiàwǔ wǒqù jīchǎng jiē péngyou",
        wordChips = listOf("朋友:péngyou", "机场:jīchǎng", "下午:xiàwǔ", "接:jiē", "我去:wǒqù", "明天:Míngtiān"),
        correctAnswer = "明天,下午,我去,机场,接,朋友",
        audioToSpeak = "明天下午我去机场接朋友。"
    )
)
