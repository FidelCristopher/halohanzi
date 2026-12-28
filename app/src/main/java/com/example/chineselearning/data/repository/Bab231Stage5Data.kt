package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 5: Komunikasi & Percakapan
 * Kosakata: 通话 (tōnghuà), 通讯 (tōngxùn), 交谈 (jiāotán)
 */

val bab231Stage5Part1Exercises = listOf(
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
            PictureOption("u231_s5_p1_p1_1", "berbicara di telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u231_s5_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u231_s5_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u231_s5_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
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
            PictureOption("u231_s5_p1_p2_1", "komunikasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u231_s5_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u231_s5_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u231_s5_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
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
        sentenceWithBlank = "Saya barusan berbicara di telepon dengan sopir selama lima menit. (arti 通话 = ________)",
        options = listOf("berbicara di telepon", "pelabuhan", "penerbangan", "truk barang"),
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
        wordChips = listOf("我:Wǒ", "刚才:gāngcái", "和:hé", "司机:sījī", "通话:tōnghuà", "了:le", "五分钟:wǔfēnzhōng"),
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
        wordChips = listOf("山区:Shānqū", "的:de", "手机:shǒujī", "通讯:tōngxùn", "信号:xìnhào", "变:biàn", "好:hǎo", "了:le"),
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
            PictureOption("u231_s5_p2_p1_1", "komunikasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u231_s5_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u231_s5_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u231_s5_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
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
        sentenceWithBlank = "Kami berbincang dengan santai di ruang tunggu bandara. (arti 通讯 = ________)",
        options = listOf("komunikasi", "pelabuhan", "penerbangan", "truk barang"),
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
        wordChips = listOf("我们:Wǒmen", "在:zài", "候机室:hòujīshì", "里:lǐ", "愉快:yúkuài", "地:de", "交谈:jiāotán"),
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
        wordChips = listOf("航班:Hángbān", "延误:yánwù", "时:shí", "请:qǐng", "保持:bǎochí", "通讯:tōngxùn", "畅通:chàngtōng"),
        correctAnswer = "航班,延误,时,请,保持,通讯,畅通",
        audioToSpeak = "航班延误时请保持通讯畅通。"
    )
)
