package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 5: Komunikasi & Percakapan
 * Kosakata: 通话 (tōnghuà), 通讯 (tōngxùn), 交谈 (jiāotán)
 */

val bab231Stage5Part1Exercises = listOf(
    Exercise(
        id = "u231_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我刚才和司机通话了五分钟",
        targetPinyin = "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng",
        targetTranslation = "Saya barusan berbicara di telepon dengan sopir selama lima menit.",
        dialogueSpeakerText = "山区的手机通讯信号变好了",
        dialogueSpeakerPinyin = "Shānqū de shǒujī tōngxùn xìnhào biàn hǎo le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "司机:sījī", "了:le", "通话:tōnghuà", "刚才:gāngcái", "五分钟:wǔfēnzhōng", "和:hé"),
        correctAnswer = "我,刚才,和,司机,通话,了,五分钟",
        audioToSpeak = "我刚才和司机通话了五分钟。"
    ),
    Exercise(
        id = "u231_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "山区的手机通讯信号变好了",
        targetPinyin = "Shānqū de shǒujī tōngxùn xìnhào biàn hǎo le",
        targetTranslation = "Sinyal komunikasi ponsel di daerah pegunungan sudah membaik.",
        dialogueSpeakerText = "我刚才和司机通话了五分钟",
        dialogueSpeakerPinyin = "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("变:biàn", "通讯:tōngxùn", "信号:xìnhào", "的:de", "手机:shǒujī", "好:hǎo", "了:le", "山区:Shānqū"),
        correctAnswer = "山区,的,手机,通讯,信号,变,好,了",
        audioToSpeak = "山区的手机通讯信号变好了。"
    ),
    Exercise(
        id = "u231_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我刚才和司机通话了五分钟",
        targetPinyin = "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng",
        targetTranslation = "Saya barusan berbicara di telepon dengan sopir selama lima menit.",
        sentenceWithBlank = "____ 刚才 和 司机 通话 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "五分钟:wǔfēnzhōng", "司机:sījī", "了:le"),
        correctAnswer = "我,五分钟",
        audioToSpeak = "我刚才和司机通话了五分钟。"
    ),
    Exercise(
        id = "u231_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "山区的手机通讯信号变好了",
        targetPinyin = "Shānqū de shǒujī tōngxùn xìnhào biàn hǎo le",
        targetTranslation = "Sinyal komunikasi ponsel di daerah pegunungan sudah membaik.",
        sentenceWithBlank = "____ 的 手机 通讯 信号 变 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("山区:Shānqū", "了:le", "变:biàn", "通讯:tōngxùn"),
        correctAnswer = "山区,了",
        audioToSpeak = "山区的手机通讯信号变好了。"
    ),
    Exercise(
        id = "u231_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通话",
        targetPinyin = "tōnghuà",
        targetTranslation = "berbicara di telepon",
        correctAnswer = "berbicara di telepon",
        audioToSpeak = "通话",
        pictureOptions = listOf(
            PictureOption("u231_s5_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u231_s5_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u231_s5_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u231_s5_p1_p1_1", "berbicara di telepon", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u231_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通讯",
        targetPinyin = "tōngxùn",
        targetTranslation = "komunikasi",
        correctAnswer = "komunikasi",
        audioToSpeak = "通讯",
        pictureOptions = listOf(
            PictureOption("u231_s5_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u231_s5_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u231_s5_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u231_s5_p1_p2_1", "komunikasi", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u231_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s5_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u231_s5_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u231_s5_p1_q3_pc1_opt3", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s5_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u231_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s5_p1_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u231_s5_p1_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u231_s5_p1_q3_pc2_opt3", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s5_p1_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u231_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s5_p1_q3_1", "通话", "tōnghuà", "berbicara di telepon"),
            MatchPairItem("u231_s5_p1_q3_2", "通讯", "tōngxùn", "komunikasi"),
            MatchPairItem("u231_s5_p1_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s5_p1_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara di telepon",
        sentenceWithBlank = "通话 (________)",
        targetHanzi = "通话",
        targetPinyin = "tōnghuà",
        correctAnswer = "tonghua",
        keyboardKeys = listOf("t", "o", "n", "g", "h", "u", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "通话"
    ),
    Exercise(
        id = "u231_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komunikasi",
        sentenceWithBlank = "通讯 (________)",
        targetHanzi = "通讯",
        targetPinyin = "tōngxùn",
        correctAnswer = "tongxun",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "u", "a", "e", "i", "b", "d", "h"),
        audioToSpeak = "通讯"
    ),
    Exercise(
        id = "u231_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 刚才 和 司机 通话 了 五分钟",
        targetPinyin = "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng",
        targetTranslation = "Saya barusan berbicara di telepon dengan sopir selama lima menit.",
        options = listOf(
            "Saya barusan berbicara di telepon dengan sopir selama lima menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya barusan berbicara di telepon dengan sopir selama lima menit.",
        audioToSpeak = "我刚才和司机通话了五分钟。"
    ),
    Exercise(
        id = "u231_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山区 的 手机 通讯 信号 变 好 了",
        targetPinyin = "Shānqū de shǒujī tōngxùn xìnhào biàn hǎo le",
        targetTranslation = "Sinyal komunikasi ponsel di daerah pegunungan sudah membaik.",
        options = listOf(
            "Sinyal komunikasi ponsel di daerah pegunungan sudah membaik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sinyal komunikasi ponsel di daerah pegunungan sudah membaik.",
        audioToSpeak = "山区的手机通讯信号变好了。"
    ),
    Exercise(
        id = "u231_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 刚才 和 司机 通话 了 五分钟",
        targetPinyin = "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng",
        targetTranslation = "Saya barusan berbicara di telepon dengan sopir selama lima menit.",
        sentenceWithBlank = "Saya barusan ________ dengan sopir selama lima menit.",
        options = listOf("truk barang", "penerbangan", "berbicara di telepon", "pelabuhan"),
        correctAnswer = "berbicara di telepon",
        audioToSpeak = "我刚才和司机通话了五分钟。"
    ),
    Exercise(
        id = "u231_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya barusan berbicara di telepon dengan sopir selama lima menit.",
        targetHanzi = "我 刚才 和 司机 通话 了 五分钟",
        targetPinyin = "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng",
        wordChips = listOf("我:Wǒ", "司机:sījī", "了:le", "通话:tōnghuà", "刚才:gāngcái", "五分钟:wǔfēnzhōng", "和:hé"),
        correctAnswer = "我,刚才,和,司机,通话,了,五分钟",
        illustrationRes = 0,
        audioToSpeak = "我刚才和司机通话了五分钟。"
    ),
    Exercise(
        id = "u231_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sinyal komunikasi ponsel di daerah pegunungan sudah membaik.",
        targetHanzi = "山区 的 手机 通讯 信号 变 好 了",
        targetPinyin = "Shānqū de shǒujī tōngxùn xìnhào biàn hǎo le",
        wordChips = listOf("变:biàn", "通讯:tōngxùn", "信号:xìnhào", "的:de", "手机:shǒujī", "好:hǎo", "了:le", "山区:Shānqū"),
        correctAnswer = "山区,的,手机,通讯,信号,变,好,了",
        audioToSpeak = "山区的手机通讯信号变好了。"
    )
)

val bab231Stage5Part2Exercises = listOf(
    Exercise(
        id = "u231_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通讯",
        targetPinyin = "tōngxùn",
        targetTranslation = "komunikasi",
        correctAnswer = "komunikasi",
        audioToSpeak = "通讯",
        pictureOptions = listOf(
            PictureOption("u231_s5_p2_p1_1", "komunikasi", "", R.drawable.art_digi_communication, true),
            PictureOption("u231_s5_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u231_s5_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u231_s5_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u231_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交谈",
        targetPinyin = "jiāotán",
        targetTranslation = "berbincang",
        correctAnswer = "berbincang",
        audioToSpeak = "交谈",
        pictureOptions = listOf(
            PictureOption("u231_s5_p2_p2_1", "berbincang", "", R.drawable.art_social_discussion, true),
            PictureOption("u231_s5_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u231_s5_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u231_s5_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u231_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s5_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u231_s5_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u231_s5_p2_q3_pc1_opt1", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s5_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u231_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s5_p2_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u231_s5_p2_q3_pc2_opt2", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s5_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u231_s5_p2_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u231_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s5_p2_q3_1", "通讯", "tōngxùn", "komunikasi"),
            MatchPairItem("u231_s5_p2_q3_2", "交谈", "jiāotán", "berbincang"),
            MatchPairItem("u231_s5_p2_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s5_p2_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komunikasi",
        sentenceWithBlank = "通讯 (________)",
        targetHanzi = "通讯",
        targetPinyin = "tōngxùn",
        correctAnswer = "tongxun",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "u", "a", "e", "i", "b", "d", "h"),
        audioToSpeak = "通讯"
    ),
    Exercise(
        id = "u231_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbincang",
        sentenceWithBlank = "交谈 (________)",
        targetHanzi = "交谈",
        targetPinyin = "jiāotán",
        correctAnswer = "jiaotan",
        keyboardKeys = listOf("j", "i", "a", "o", "t", "n", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "交谈"
    ),
    Exercise(
        id = "u231_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 在 候机室 里 愉快 地 交谈",
        targetPinyin = "Wǒmen zài hòujīshì lǐ yúkuài de jiāotán",
        targetTranslation = "Kami berbincang dengan santai di ruang tunggu bandara.",
        options = listOf(
            "Kami berbincang dengan santai di ruang tunggu bandara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami berbincang dengan santai di ruang tunggu bandara.",
        audioToSpeak = "我们在候机室里愉快地交谈。"
    ),
    Exercise(
        id = "u231_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "航班 延误 时 请 保持 通讯 畅通",
        targetPinyin = "Hángbān yánwù shí qǐng bǎochí tōngxùn chàngtōng",
        targetTranslation = "Saat penerbangan tertunda, mohon jaga komunikasi tetap lancar.",
        options = listOf(
            "Saat penerbangan tertunda, mohon jaga komunikasi tetap lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat penerbangan tertunda, mohon jaga komunikasi tetap lancar.",
        audioToSpeak = "航班延误时请保持通讯畅通。"
    ),
    Exercise(
        id = "u231_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 在 候机室 里 愉快 地 交谈",
        targetPinyin = "Wǒmen zài hòujīshì lǐ yúkuài de jiāotán",
        targetTranslation = "Kami berbincang dengan santai di ruang tunggu bandara.",
        sentenceWithBlank = "Arti dari 「通讯」 adalah ________.",
        options = listOf("komunikasi", "penerbangan", "truk barang", "pelabuhan"),
        correctAnswer = "komunikasi",
        audioToSpeak = "我们在候机室里愉快地交谈。"
    ),
    Exercise(
        id = "u231_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berbincang dengan santai di ruang tunggu bandara.",
        targetHanzi = "我们 在 候机室 里 愉快 地 交谈",
        targetPinyin = "Wǒmen zài hòujīshì lǐ yúkuài de jiāotán",
        wordChips = listOf("在:zài", "里:lǐ", "我们:Wǒmen", "候机室:hòujīshì", "愉快:yúkuài", "地:de", "交谈:jiāotán"),
        correctAnswer = "我们,在,候机室,里,愉快,地,交谈",
        illustrationRes = 0,
        audioToSpeak = "我们在候机室里愉快地交谈。"
    ),
    Exercise(
        id = "u231_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat penerbangan tertunda, mohon jaga komunikasi tetap lancar.",
        targetHanzi = "航班 延误 时 请 保持 通讯 畅通",
        targetPinyin = "Hángbān yánwù shí qǐng bǎochí tōngxùn chàngtōng",
        wordChips = listOf("请:qǐng", "延误:yánwù", "畅通:chàngtōng", "通讯:tōngxùn", "时:shí", "保持:bǎochí", "航班:Hángbān"),
        correctAnswer = "航班,延误,时,请,保持,通讯,畅通",
        audioToSpeak = "航班延误时请保持通讯畅通。"
    )
)
