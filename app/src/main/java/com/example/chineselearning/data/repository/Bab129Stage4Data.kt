package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab129Stage4Part1Exercises = listOf(
    Exercise(
        id = "u129_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手术非常成功。",
        targetPinyin = "Shǒushù fēicháng chénggōng.",
        targetTranslation = "Operasinya sangat berhasil.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "手术:Shǒushù", "成功。:chénggōng."),
        correctAnswer = "手术,非常,成功。",
        audioToSpeak = "手术非常成功。"
    ),
    Exercise(
        id = "u129_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "医生戴上了手套。",
        targetPinyin = "Yīshēng dài shàngle shǒutào.",
        targetTranslation = "Dokter memakai sarung tangan.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("戴:dài", "医生:Yīshēng", "手套。:shǒutào.", "上了:shàngle"),
        correctAnswer = "医生,戴,上了,手套。",
        audioToSpeak = "医生戴上了手套。"
    ),
    Exercise(
        id = "u129_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手术非常成功。",
        targetPinyin = "Shǒushù fēicháng chénggōng.",
        targetTranslation = "Operasinya sangat berhasil.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手术:Shǒushù", "成功。:chénggōng.", "非常:fēicháng", "戴:dài"),
        correctAnswer = "手术,成功。",
        audioToSpeak = "手术非常成功。"
    ),
    Exercise(
        id = "u129_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "医生戴上了手套。",
        targetPinyin = "Yīshēng dài shàngle shǒutào.",
        targetTranslation = "Dokter memakai sarung tangan.",
        sentenceWithBlank = "____ 戴 上了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("医生:Yīshēng", "手套。:shǒutào.", "戴:dài", "上了:shàngle"),
        correctAnswer = "医生,手套。",
        audioToSpeak = "医生戴上了手套。"
    ),
    Exercise(
        id = "u129_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手术",
        targetPinyin = "shǒushù",
        targetTranslation = "operasi, pembedahan",
        correctAnswer = "operasi, pembedahan",
        audioToSpeak = "手术",
        pictureOptions = listOf(
            PictureOption("u129_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u129_s4_p1_opt1_1", "operasi, pembedahan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u129_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u129_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u129_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手续",
        targetPinyin = "shǒuxù",
        targetTranslation = "prosedur, administrasi",
        correctAnswer = "prosedur, administrasi",
        audioToSpeak = "手续",
        pictureOptions = listOf(
            PictureOption("u129_s4_p1_opt2_1", "prosedur, administrasi", "", R.drawable.art_food_noodles, true),
            PictureOption("u129_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u129_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u129_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u129_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手套",
        targetPinyin = "shǒutào",
        targetTranslation = "sarung tangan",
        correctAnswer = "sarung tangan",
        audioToSpeak = "手套",
        pictureOptions = listOf(
            PictureOption("u129_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u129_s4_p1_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u129_s4_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u129_s4_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u129_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s4_p1_m3_1", "手术", "shǒushù", "operasi, pembedahan"),
            MatchPairItem("u129_s4_p1_m3_2", "手续", "shǒuxù", "prosedur, administrasi"),
            MatchPairItem("u129_s4_p1_m3_3", "手套", "shǒutào", "sarung tangan")
        )
    ),

    Exercise(
        id = "u129_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "operasi, pembedahan",
        sentenceWithBlank = "手术 (________)",
        targetHanzi = "手术",
        targetPinyin = "shǒushù",
        correctAnswer = "shoushu",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "n", "g", "t", "l", "m"),
        audioToSpeak = "手术"
    ),

    Exercise(
        id = "u129_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prosedur, administrasi",
        sentenceWithBlank = "手续 (________)",
        targetHanzi = "手续",
        targetPinyin = "shǒuxù",
        correctAnswer = "shouxu",
        keyboardKeys = listOf("s", "h", "o", "u", "x", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "手续"
    ),

    Exercise(
        id = "u129_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手术 非常 成功。",
        targetPinyin = "Shǒushù fēicháng chénggōng.",
        targetTranslation = "Operasinya sangat berhasil.",
        correctAnswer = "Operasinya sangat berhasil.",
        audioToSpeak = "手术非常成功。",
        options = listOf(
            "Operasinya sangat berhasil.",
            "Buah mengandung banyak vitamin.",
            "Obat ini mengandung sedikit kandungan alkohol.",
            "Saat membeli obat harus melihat tanggal produksi dengan jelas."
        )
    ),

    Exercise(
        id = "u129_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医生 戴 上了 手套。",
        targetPinyin = "Yīshēng dài shàngle shǒutào.",
        targetTranslation = "Dokter memakai sarung tangan.",
        correctAnswer = "Dokter memakai sarung tangan.",
        illustrationRes = 0,
        audioToSpeak = "医生戴上了手套。",
        options = listOf(
            "Dokter memakai sarung tangan.",
            "Sebelum operasi perlu persiapan yang matang.",
            "Keduanya berjabat tangan sambil tersenyum.",
            "Saya membeli sepeda bekas."
        )
    ),

    Exercise(
        id = "u129_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Operasinya sangat berhasil.",
        targetHanzi = "手术 非常 成功。",
        targetPinyin = "Shǒushù fēicháng chénggōng.",
        wordChips = listOf("非常:fēicháng", "手术:Shǒushù", "成功。:chénggōng."),
        correctAnswer = "手术,非常,成功。",
        illustrationRes = 0,
        audioToSpeak = "手术非常成功。"
    ),

    Exercise(
        id = "u129_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter memakai sarung tangan.",
        targetHanzi = "医生 戴 上了 手套。",
        targetPinyin = "Yīshēng dài shàngle shǒutào.",
        wordChips = listOf("戴:dài", "医生:Yīshēng", "手套。:shǒutào.", "上了:shàngle"),
        correctAnswer = "医生,戴,上了,手套。",
        audioToSpeak = "医生戴上了手套。"
    )
)

val bab129Stage4Part2Exercises = listOf(
    Exercise(
        id = "u129_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手续",
        targetPinyin = "shǒuxù",
        targetTranslation = "prosedur, administrasi",
        correctAnswer = "prosedur, administrasi",
        audioToSpeak = "手续",
        pictureOptions = listOf(
            PictureOption("u129_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u129_s4_p2_opt1_1", "prosedur, administrasi", "", R.drawable.art_food_noodles, true),
            PictureOption("u129_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u129_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u129_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手套",
        targetPinyin = "shǒutào",
        targetTranslation = "sarung tangan",
        correctAnswer = "sarung tangan",
        audioToSpeak = "手套",
        pictureOptions = listOf(
            PictureOption("u129_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u129_s4_p2_opt2_1", "sarung tangan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u129_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u129_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u129_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手术",
        targetPinyin = "shǒushù",
        targetTranslation = "operasi, pembedahan",
        correctAnswer = "operasi, pembedahan",
        audioToSpeak = "手术",
        pictureOptions = listOf(
            PictureOption("u129_s4_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u129_s4_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u129_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u129_s4_p2_q3_pc1_opt2", "operasi, pembedahan", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u129_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s4_p2_m3_1", "手术", "shǒushù", "operasi, pembedahan"),
            MatchPairItem("u129_s4_p2_m3_2", "手续", "shǒuxù", "prosedur, administrasi"),
            MatchPairItem("u129_s4_p2_m3_3", "手套", "shǒutào", "sarung tangan")
        )
    ),

    Exercise(
        id = "u129_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prosedur, administrasi",
        sentenceWithBlank = "手续 (________)",
        targetHanzi = "手续",
        targetPinyin = "shǒuxù",
        correctAnswer = "shouxu",
        keyboardKeys = listOf("s", "h", "o", "u", "x", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "手续"
    ),

    Exercise(
        id = "u129_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sarung tangan",
        sentenceWithBlank = "手套 (________)",
        targetHanzi = "手套",
        targetPinyin = "shǒutào",
        correctAnswer = "shoutao",
        keyboardKeys = listOf("s", "h", "o", "u", "t", "a", "e", "i", "n", "g", "l", "m"),
        audioToSpeak = "手套"
    ),

    Exercise(
        id = "u129_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 正在 办理 出院 的 手续。",
        targetPinyin = "Wǒmen zhèngzài bànlǐ chūyuàn de shǒuxù.",
        targetTranslation = "Kami sedang mengurus prosedur keluar rumah sakit.",
        correctAnswer = "Kami sedang mengurus prosedur keluar rumah sakit.",
        audioToSpeak = "我们正在办理出院的手续。",
        options = listOf(
            "Kami sedang mengurus prosedur keluar rumah sakit.",
            "Obat ini mengandung sedikit kandungan alkohol.",
            "Saat membeli obat harus melihat tanggal produksi dengan jelas.",
            "Operasinya sangat berhasil."
        )
    ),

    Exercise(
        id = "u129_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做手术 前 需要 做好 充分 准备。",
        targetPinyin = "Zuòshǒushù qián xūyào zuòhǎo chōngfèn zhǔnbèi.",
        targetTranslation = "Sebelum operasi perlu persiapan yang matang.",
        correctAnswer = "Sebelum operasi perlu persiapan yang matang.",
        illustrationRes = 0,
        audioToSpeak = "做手术前需要做好充分准备。",
        options = listOf(
            "Sebelum operasi perlu persiapan yang matang.",
            "Keduanya berjabat tangan sambil tersenyum.",
            "Saya membeli sepeda bekas.",
            "Menyelesaikan masalah harus memakai cara yang wajar."
        )
    ),

    Exercise(
        id = "u129_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang mengurus prosedur keluar rumah sakit.",
        targetHanzi = "我们 正在 办理 出院 的 手续。",
        targetPinyin = "Wǒmen zhèngzài bànlǐ chūyuàn de shǒuxù.",
        wordChips = listOf("正在:zhèngzài", "我们:Wǒmen", "手续。:shǒuxù.", "办理:bànlǐ", "的:de", "出院:chūyuàn"),
        correctAnswer = "我们,正在,办理,出院,的,手续。",
        illustrationRes = 0,
        audioToSpeak = "我们正在办理出院的手续。"
    ),

    Exercise(
        id = "u129_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum operasi perlu persiapan yang matang.",
        targetHanzi = "做手术 前 需要 做好 充分 准备。",
        targetPinyin = "Zuòshǒushù qián xūyào zuòhǎo chōngfèn zhǔnbèi.",
        wordChips = listOf("做手术:Zuòshǒushù", "前:qián", "需要:xūyào", "做好:zuòhǎo", "准备。:zhǔnbèi.", "充分:chōngfèn"),
        correctAnswer = "做手术,前,需要,做好,充分,准备。",
        audioToSpeak = "做手术前需要做好充分准备。"
    )
)
