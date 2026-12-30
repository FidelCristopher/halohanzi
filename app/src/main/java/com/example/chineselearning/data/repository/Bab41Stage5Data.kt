package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 41 - Stage 5: Paham, Mengenal Baik & Meningkatkan
 * Kosakata: 明白 (míngbai), 了解 (liǎojiě), 提高 (tígāo)
 */

val bab41Stage5Part1Exercises = listOf(
    Exercise(
        id = "u41_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我完全明白你的意思",
        targetPinyin = "Wǒ wánquán míngbai nǐde yìsi",
        targetTranslation = "Saya sepenuhnya paham maksud kamu.",
        dialogueSpeakerText = "多听多说能提高口语",
        dialogueSpeakerPinyin = "Duōtīng duōshuō néng tígāo kǒuyǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("完全:wánquán", "我:Wǒ", "你的:nǐde", "明白:míngbai", "意思:yìsi"),
        correctAnswer = "我,完全,明白,你的,意思",
        audioToSpeak = "我完全明白你的意思。"
    ),
    Exercise(
        id = "u41_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多听多说能提高口语",
        targetPinyin = "Duōtīng duōshuō néng tígāo kǒuyǔ",
        targetTranslation = "Banyak mendengar dan berbicara dapat meningkatkan lisan.",
        dialogueSpeakerText = "我完全明白你的意思",
        dialogueSpeakerPinyin = "Wǒ wánquán míngbai nǐde yìsi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("提高:tígāo", "多听:Duōtīng", "口语:kǒuyǔ", "能:néng", "多说:duōshuō"),
        correctAnswer = "多听,多说,能,提高,口语",
        audioToSpeak = "多听多说能提高口语。"
    ),
    Exercise(
        id = "u41_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我完全明白你的意思",
        targetPinyin = "Wǒ wánquán míngbai nǐde yìsi",
        targetTranslation = "Saya sepenuhnya paham maksud kamu.",
        sentenceWithBlank = "____ 完全 明白 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "意思:yìsi", "完全:wánquán", "你的:nǐde"),
        correctAnswer = "我,意思",
        audioToSpeak = "我完全明白你的意思。"
    ),
    Exercise(
        id = "u41_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多听多说能提高口语",
        targetPinyin = "Duōtīng duōshuō néng tígāo kǒuyǔ",
        targetTranslation = "Banyak mendengar dan berbicara dapat meningkatkan lisan.",
        sentenceWithBlank = "____ 多说 能 提高 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多听:Duōtīng", "口语:kǒuyǔ", "提高:tígāo", "能:néng"),
        correctAnswer = "多听,口语",
        audioToSpeak = "多听多说能提高口语。"
    ),
    Exercise(
        id = "u41_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明白",
        targetPinyin = "míngbai",
        targetTranslation = "paham / mengerti",
        correctAnswer = "paham / mengerti",
        audioToSpeak = "明白",
        pictureOptions = listOf(
            PictureOption("u41_s5_p1_p1_1", "paham / mengerti", "", R.drawable.art_edu_study, true),
            PictureOption("u41_s5_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u41_s5_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u41_s5_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u41_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "了解",
        targetPinyin = "liǎojiě",
        targetTranslation = "mengenal baik / mengetahui",
        correctAnswer = "mengenal baik / mengetahui",
        audioToSpeak = "了解",
        pictureOptions = listOf(
            PictureOption("u41_s5_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u41_s5_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u41_s5_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u41_s5_p1_p2_1", "mengenal baik / mengetahui", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u41_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s5_p1_q3_pc1_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u41_s5_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u41_s5_p1_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u41_s5_p1_q3_pc1_opt4", "bahasa", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s5_p1_q3_pc2_opt4", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s5_p1_q3_pc2_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u41_s5_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u41_s5_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u41_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p1_q3_1", "明白", "míngbai", "paham / mengerti"),
            MatchPairItem("u41_s5_p1_q3_2", "了解", "liǎojiě", "mengenal baik / mengetahui"),
            MatchPairItem("u41_s5_p1_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s5_p1_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paham / mengerti",
        sentenceWithBlank = "明白 (________)",
        targetHanzi = "明白",
        targetPinyin = "míngbai",
        correctAnswer = "mingbai",
        keyboardKeys = listOf("m", "i", "n", "g", "b", "a", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "明白"
    ),
    Exercise(
        id = "u41_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenal baik / mengetahui",
        sentenceWithBlank = "了解 (________)",
        targetHanzi = "了解",
        targetPinyin = "liǎojiě",
        correctAnswer = "liaojie",
        keyboardKeys = listOf("l", "i", "a", "o", "j", "e", "u", "b", "d", "g", "h", "m"),
        audioToSpeak = "了解"
    ),
    Exercise(
        id = "u41_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 完全 明白 你的 意思",
        targetPinyin = "Wǒ wánquán míngbai nǐde yìsi",
        targetTranslation = "Saya sepenuhnya paham maksud kamu.",
        options = listOf(
            "Saya sepenuhnya paham maksud kamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sepenuhnya paham maksud kamu.",
        audioToSpeak = "我完全明白你的意思。"
    ),
    Exercise(
        id = "u41_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多听 多说 能 提高 口语",
        targetPinyin = "Duōtīng duōshuō néng tígāo kǒuyǔ",
        targetTranslation = "Banyak mendengar dan berbicara dapat meningkatkan lisan.",
        options = listOf(
            "Banyak mendengar dan berbicara dapat meningkatkan lisan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak mendengar dan berbicara dapat meningkatkan lisan.",
        audioToSpeak = "多听多说能提高口语。"
    ),
    Exercise(
        id = "u41_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 完全 明白 你的 意思",
        targetPinyin = "Wǒ wánquán míngbai nǐde yìsi",
        targetTranslation = "Saya sepenuhnya paham maksud kamu.",
        sentenceWithBlank = "Saya sepenuhnya ________ maksud kamu.",
        options = listOf("kalimat (satuan)", "bahasa", "kamus bahasa", "paham"),
        correctAnswer = "paham",
        audioToSpeak = "我完全明白你的意思。"
    ),
    Exercise(
        id = "u41_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sepenuhnya paham maksud kamu.",
        targetHanzi = "我 完全 明白 你的 意思",
        targetPinyin = "Wǒ wánquán míngbai nǐde yìsi",
        wordChips = listOf("完全:wánquán", "我:Wǒ", "你的:nǐde", "明白:míngbai", "意思:yìsi"),
        correctAnswer = "我,完全,明白,你的,意思",
        illustrationRes = 0,
        audioToSpeak = "我完全明白你的意思。"
    ),
    Exercise(
        id = "u41_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Banyak mendengar dan berbicara dapat meningkatkan lisan.",
        targetHanzi = "多听 多说 能 提高 口语",
        targetPinyin = "Duōtīng duōshuō néng tígāo kǒuyǔ",
        wordChips = listOf("提高:tígāo", "多听:Duōtīng", "口语:kǒuyǔ", "能:néng", "多说:duōshuō"),
        correctAnswer = "多听,多说,能,提高,口语",
        audioToSpeak = "多听多说能提高口语。"
    )
)

val bab41Stage5Part2Exercises = listOf(
    Exercise(
        id = "u41_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "了解",
        targetPinyin = "liǎojiě",
        targetTranslation = "mengenal baik / mengetahui",
        correctAnswer = "mengenal baik / mengetahui",
        audioToSpeak = "了解",
        pictureOptions = listOf(
            PictureOption("u41_s5_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u41_s5_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u41_s5_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u41_s5_p2_p1_1", "mengenal baik / mengetahui", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u41_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提高",
        targetPinyin = "tígāo",
        targetTranslation = "meningkatkan",
        correctAnswer = "meningkatkan",
        audioToSpeak = "提高",
        pictureOptions = listOf(
            PictureOption("u41_s5_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u41_s5_p2_p2_1", "meningkatkan", "", R.drawable.art_pos_up, true),
            PictureOption("u41_s5_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u41_s5_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u41_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s5_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u41_s5_p2_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u41_s5_p2_q3_pc1_opt4", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s5_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u41_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s5_p2_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u41_s5_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u41_s5_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u41_s5_p2_q3_pc2_opt1", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p2_q3_1", "了解", "liǎojiě", "mengenal baik / mengetahui"),
            MatchPairItem("u41_s5_p2_q3_2", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u41_s5_p2_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s5_p2_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenal baik / mengetahui",
        sentenceWithBlank = "了解 (________)",
        targetHanzi = "了解",
        targetPinyin = "liǎojiě",
        correctAnswer = "liaojie",
        keyboardKeys = listOf("l", "i", "a", "o", "j", "e", "u", "b", "d", "g", "h", "m"),
        audioToSpeak = "了解"
    ),
    Exercise(
        id = "u41_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meningkatkan",
        sentenceWithBlank = "提高 (________)",
        targetHanzi = "提高",
        targetPinyin = "tígāo",
        correctAnswer = "tigao",
        keyboardKeys = listOf("t", "i", "g", "a", "o", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "提高"
    ),
    Exercise(
        id = "u41_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过读 当地新闻 我更 深入地 了解了 中国文化",
        targetPinyin = "Tōngguòdú dāngdìxīnwén wǒgèng shēnrùde liǎojiěle Zhōngguówénhuà",
        targetTranslation = "Lewat membaca berita lokal saya makin mengenal budaya Tiongkok.",
        options = listOf(
            "Lewat membaca berita lokal saya makin mengenal budaya Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lewat membaca berita lokal saya makin mengenal budaya Tiongkok.",
        audioToSpeak = "通过读当地新闻我更深入地了解了中国文化。"
    ),
    Exercise(
        id = "u41_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过半年 坚持练习 他的 听力 明显 提高了",
        targetPinyin = "Jīngguòbànnián jiānchíliànxí tāde tīnglì míngxiǎn tígāole",
        targetTranslation = "Setelah setengah tahun tekun berlatih, kemampuan mendengarnya meningkat nyata.",
        options = listOf(
            "Setelah setengah tahun tekun berlatih, kemampuan mendengarnya meningkat nyata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah setengah tahun tekun berlatih, kemampuan mendengarnya meningkat nyata.",
        audioToSpeak = "经过半年坚持练习他的听力明显提高了。"
    ),
    Exercise(
        id = "u41_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "通过读 当地新闻 我更 深入地 了解了 中国文化",
        targetPinyin = "Tōngguòdú dāngdìxīnwén wǒgèng shēnrùde liǎojiěle Zhōngguówénhuà",
        targetTranslation = "Lewat membaca berita lokal saya makin mengenal budaya Tiongkok.",
        sentenceWithBlank = "Arti dari 「了解」 adalah ________.",
        options = listOf("mengenal baik", "kalimat (satuan)", "bahasa", "kamus bahasa"),
        correctAnswer = "mengenal baik",
        audioToSpeak = "通过读当地新闻我更深入地了解了中国文化。"
    ),
    Exercise(
        id = "u41_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lewat membaca berita lokal saya makin mengenal budaya Tiongkok.",
        targetHanzi = "通过读 当地新闻 我更 深入地 了解了 中国文化",
        targetPinyin = "Tōngguòdú dāngdìxīnwén wǒgèng shēnrùde liǎojiěle Zhōngguówénhuà",
        wordChips = listOf("当地新闻:dāngdìxīnwén", "深入地:shēnrùde", "我更:wǒgèng", "通过读:Tōngguòdú", "了解了:liǎojiěle", "中国文化:Zhōngguówénhuà"),
        correctAnswer = "通过读,当地新闻,我更,深入地,了解了,中国文化",
        illustrationRes = 0,
        audioToSpeak = "通过读当地新闻我更深入地了解了中国文化。"
    ),
    Exercise(
        id = "u41_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah setengah tahun tekun berlatih, kemampuan mendengarnya meningkat nyata.",
        targetHanzi = "经过半年 坚持练习 他的 听力 明显 提高了",
        targetPinyin = "Jīngguòbànnián jiānchíliànxí tāde tīnglì míngxiǎn tígāole",
        wordChips = listOf("经过半年:Jīngguòbànnián", "他的:tāde", "提高了:tígāole", "坚持练习:jiānchíliànxí", "明显:míngxiǎn", "听力:tīnglì"),
        correctAnswer = "经过半年,坚持练习,他的,听力,明显,提高了",
        audioToSpeak = "经过半年坚持练习他的听力明显提高了。"
    )
)
