package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 1: Telepon & Ponsel
 * Kosakata: 电话 (diànhuà), 手机 (shǒujī)
 */

val bab15Stage1Part1Exercises = listOf(
    Exercise(
        id = "u15_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我给妈妈打电话",
        targetPinyin = "Wǒ gěi māma dǎ diànhuà",
        targetTranslation = "Saya menelepon ibu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "打:dǎ", "电话:diànhuà", "给:gěi", "妈妈:māma"),
        correctAnswer = "我,给,妈妈,打,电话",
        audioToSpeak = "我给妈妈打电话。"
    ),
    Exercise(
        id = "u15_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我手机快没电了",
        targetPinyin = "Wǒ shǒujī kuài méidiàn le",
        targetTranslation = "Ponsel saya hampir habis baterai.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "了:le", "手机:shǒujī", "没电:méidiàn", "快:kuài"),
        correctAnswer = "我,手机,快,没电,了",
        audioToSpeak = "我手机快没电了。"
    ),
    Exercise(
        id = "u15_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我给妈妈打电话",
        targetPinyin = "Wǒ gěi māma dǎ diànhuà",
        targetTranslation = "Saya menelepon ibu.",
        sentenceWithBlank = "____ 给 妈妈 打 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "电话:diànhuà", "打:dǎ", "给:gěi"),
        correctAnswer = "我,电话",
        audioToSpeak = "我给妈妈打电话。"
    ),
    Exercise(
        id = "u15_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我手机快没电了",
        targetPinyin = "Wǒ shǒujī kuài méidiàn le",
        targetTranslation = "Ponsel saya hampir habis baterai.",
        sentenceWithBlank = "____ 手机 快 没电 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "手机:shǒujī", "没电:méidiàn"),
        correctAnswer = "我,了",
        audioToSpeak = "我手机快没电了。"
    ),
    Exercise(
        id = "u15_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s1_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u15_s1_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u15_s1_p1_p1_1", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s1_p1_p1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u15_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s1_p1_p2_1", "ponsel / HP", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s1_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u15_s1_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u15_s1_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u15_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        targetTranslation = "halo (saat menelepon)",
        correctAnswer = "halo (saat menelepon)",
        audioToSpeak = "喂",
        pictureOptions = listOf(
            PictureOption("u15_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u15_s1_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u15_s1_p1_q3_pc1_opt3", "halo (saat menelepon)", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u15_s1_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u15_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说话",
        targetPinyin = "shuōhuà",
        targetTranslation = "berbicara",
        correctAnswer = "berbicara",
        audioToSpeak = "说话",
        pictureOptions = listOf(
            PictureOption("u15_s1_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u15_s1_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u15_s1_p1_q3_pc2_opt2", "berbicara", "", R.drawable.art_body_mouth, true),
            PictureOption("u15_s1_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u15_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s1_p1_q3_1", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s1_p1_q3_2", "手机", "shǒujī", "ponsel / HP"),
            MatchPairItem("u15_s1_p1_q3_3", "喂", "wèi", "halo (saat menelepon)"),
            MatchPairItem("u15_s1_p1_q3_4", "说话", "shuōhuà", "berbicara")
        )
    ),
    Exercise(
        id = "u15_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "telepon",
        sentenceWithBlank = "电话 (________)",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        correctAnswer = "dianhua",
        keyboardKeys = listOf("d", "i", "a", "n", "h", "u", "e", "o", "b", "g", "j", "l"),
        audioToSpeak = "电话"
    ),
    Exercise(
        id = "u15_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ponsel / HP",
        sentenceWithBlank = "手机 (________)",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        correctAnswer = "shouji",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i", "a", "e", "b", "d", "g", "l"),
        audioToSpeak = "手机"
    ),
    Exercise(
        id = "u15_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 给 妈妈 打 电话",
        targetPinyin = "Wǒ gěi māma dǎ diànhuà",
        targetTranslation = "Saya menelepon ibu.",
        options = listOf(
            "Saya menelepon ibu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menelepon ibu.",
        audioToSpeak = "我给妈妈打电话。"
    ),
    Exercise(
        id = "u15_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 手机 快 没电 了",
        targetPinyin = "Wǒ shǒujī kuài méidiàn le",
        targetTranslation = "Ponsel saya hampir habis baterai.",
        options = listOf(
            "Ponsel saya hampir habis baterai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ponsel saya hampir habis baterai.",
        audioToSpeak = "我手机快没电了。"
    ),
    Exercise(
        id = "u15_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 给 妈妈 打 电话",
        targetPinyin = "Wǒ gěi māma dǎ diànhuà",
        targetTranslation = "Saya menelepon ibu.",
        sentenceWithBlank = "Arti dari 「电话」 adalah ________.",
        options = listOf("halo (saat menelepon)", "ponsel", "berbicara", "telepon"),
        correctAnswer = "telepon",
        audioToSpeak = "我给妈妈打电话。"
    ),
    Exercise(
        id = "u15_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menelepon ibu.",
        targetHanzi = "我 给 妈妈 打 电话",
        targetPinyin = "Wǒ gěi māma dǎ diànhuà",
        wordChips = listOf("我:Wǒ", "打:dǎ", "电话:diànhuà", "给:gěi", "妈妈:māma"),
        correctAnswer = "我,给,妈妈,打,电话",
        illustrationRes = 0,
        audioToSpeak = "我给妈妈打电话。"
    ),
    Exercise(
        id = "u15_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ponsel saya hampir habis baterai.",
        targetHanzi = "我 手机 快 没电 了",
        targetPinyin = "Wǒ shǒujī kuài méidiàn le",
        wordChips = listOf("我:Wǒ", "了:le", "手机:shǒujī", "没电:méidiàn", "快:kuài"),
        correctAnswer = "我,手机,快,没电,了",
        audioToSpeak = "我手机快没电了。"
    )
)

val bab15Stage1Part2Exercises = listOf(
    Exercise(
        id = "u15_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s1_p2_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u15_s1_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u15_s1_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u15_s1_p2_p1_1", "telepon", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u15_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s1_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u15_s1_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u15_s1_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u15_s1_p2_p2_1", "ponsel / HP", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u15_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        targetTranslation = "halo (saat menelepon)",
        correctAnswer = "halo (saat menelepon)",
        audioToSpeak = "喂",
        pictureOptions = listOf(
            PictureOption("u15_s1_p2_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u15_s1_p2_q3_pc1_opt3", "halo (saat menelepon)", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u15_s1_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u15_s1_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u15_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说话",
        targetPinyin = "shuōhuà",
        targetTranslation = "berbicara",
        correctAnswer = "berbicara",
        audioToSpeak = "说话",
        pictureOptions = listOf(
            PictureOption("u15_s1_p2_q3_pc2_opt3", "berbicara", "", R.drawable.art_body_mouth, true),
            PictureOption("u15_s1_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u15_s1_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u15_s1_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u15_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s1_p2_q3_1", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s1_p2_q3_2", "手机", "shǒujī", "ponsel / HP"),
            MatchPairItem("u15_s1_p2_q3_3", "喂", "wèi", "halo (saat menelepon)"),
            MatchPairItem("u15_s1_p2_q3_4", "说话", "shuōhuà", "berbicara")
        )
    ),
    Exercise(
        id = "u15_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "telepon",
        sentenceWithBlank = "电话 (________)",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        correctAnswer = "dianhua",
        keyboardKeys = listOf("d", "i", "a", "n", "h", "u", "e", "o", "b", "g", "j", "l"),
        audioToSpeak = "电话"
    ),
    Exercise(
        id = "u15_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ponsel / HP",
        sentenceWithBlank = "手机 (________)",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        correctAnswer = "shouji",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i", "a", "e", "b", "d", "g", "l"),
        audioToSpeak = "手机"
    ),
    Exercise(
        id = "u15_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "到家 后请 给我 打 个 电话",
        targetPinyin = "Dàojiā hòuqǐng gěiwǒ dǎ gè diànhuà",
        targetTranslation = "Setelah sampai rumah tolong telepon saya ya.",
        options = listOf(
            "Setelah sampai rumah tolong telepon saya ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah sampai rumah tolong telepon saya ya.",
        audioToSpeak = "到家后请给我打个电话。"
    ),
    Exercise(
        id = "u15_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在用 手机 查 地图 非常 方便",
        targetPinyin = "Xiànzàiyòng shǒujī chá dìtú fēicháng fāngbiàn",
        targetTranslation = "Sekarang mengecek peta lewat ponsel sangat praktis.",
        options = listOf(
            "Sekarang mengecek peta lewat ponsel sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang mengecek peta lewat ponsel sangat praktis.",
        audioToSpeak = "现在用手机查地图非常方便。"
    ),
    Exercise(
        id = "u15_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "到家 后请 给我 打 个 电话",
        targetPinyin = "Dàojiā hòuqǐng gěiwǒ dǎ gè diànhuà",
        targetTranslation = "Setelah sampai rumah tolong telepon saya ya.",
        sentenceWithBlank = "Setelah sampai rumah tolong ________ saya ya.",
        options = listOf("berbicara", "telepon", "ponsel", "halo (saat menelepon)"),
        correctAnswer = "telepon",
        audioToSpeak = "到家后请给我打个电话。"
    ),
    Exercise(
        id = "u15_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah sampai rumah tolong telepon saya ya.",
        targetHanzi = "到家 后请 给我 打 个 电话",
        targetPinyin = "Dàojiā hòuqǐng gěiwǒ dǎ gè diànhuà",
        wordChips = listOf("打:dǎ", "给我:gěiwǒ", "个:gè", "后请:hòuqǐng", "电话:diànhuà", "到家:Dàojiā"),
        correctAnswer = "到家,后请,给我,打,个,电话",
        illustrationRes = 0,
        audioToSpeak = "到家后请给我打个电话。"
    ),
    Exercise(
        id = "u15_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekarang mengecek peta lewat ponsel sangat praktis.",
        targetHanzi = "现在用 手机 查 地图 非常 方便",
        targetPinyin = "Xiànzàiyòng shǒujī chá dìtú fēicháng fāngbiàn",
        wordChips = listOf("方便:fāngbiàn", "地图:dìtú", "现在用:Xiànzàiyòng", "非常:fēicháng", "手机:shǒujī", "查:chá"),
        correctAnswer = "现在用,手机,查,地图,非常,方便",
        audioToSpeak = "现在用手机查地图非常方便。"
    )
)
