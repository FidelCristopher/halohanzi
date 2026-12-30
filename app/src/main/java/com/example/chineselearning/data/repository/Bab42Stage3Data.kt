package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 42 - Stage 3: Bisa/Akan, Setuju & Memutuskan
 * Kosakata: 会 (huì), 同意 (tóngyì), 决定 (juédìng)
 */

val bab42Stage3Part1Exercises = listOf(
    Exercise(
        id = "u42_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家都同意这个方案",
        targetPinyin = "Dàjiā dōu tóngyì zhègè fāngàn",
        targetTranslation = "Semua orang setuju dengan rencana ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("都:dōu", "方案:fāngàn", "同意:tóngyì", "大家:Dàjiā", "这个:zhègè"),
        correctAnswer = "大家,都,同意,这个,方案",
        audioToSpeak = "大家都同意这个方案。"
    ),
    Exercise(
        id = "u42_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我决定接受这份工作",
        targetPinyin = "Wǒ juédìng jiēshòu zhèfèn gōngzuò",
        targetTranslation = "Saya memutuskan menerima pekerjaan ini.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("接受:jiēshòu", "我:Wǒ", "工作:gōngzuò", "这份:zhèfèn", "决定:juédìng"),
        correctAnswer = "我,决定,接受,这份,工作",
        audioToSpeak = "我决定接受这份工作。"
    ),
    Exercise(
        id = "u42_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家都同意这个方案",
        targetPinyin = "Dàjiā dōu tóngyì zhègè fāngàn",
        targetTranslation = "Semua orang setuju dengan rencana ini.",
        sentenceWithBlank = "____ 都 同意 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "方案:fāngàn", "都:dōu", "同意:tóngyì"),
        correctAnswer = "大家,方案",
        audioToSpeak = "大家都同意这个方案。"
    ),
    Exercise(
        id = "u42_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我决定接受这份工作",
        targetPinyin = "Wǒ juédìng jiēshòu zhèfèn gōngzuò",
        targetTranslation = "Saya memutuskan menerima pekerjaan ini.",
        sentenceWithBlank = "____ 决定 接受 这份 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "工作:gōngzuò", "接受:jiēshòu", "这份:zhèfèn"),
        correctAnswer = "我,工作",
        audioToSpeak = "我决定接受这份工作。"
    ),
    Exercise(
        id = "u42_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会",
        targetPinyin = "huì",
        targetTranslation = "bisa / akan",
        correctAnswer = "bisa / akan",
        audioToSpeak = "会",
        pictureOptions = listOf(
            PictureOption("u42_s3_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u42_s3_p1_p1_1", "bisa / akan", "", R.drawable.art_gram_future, true),
            PictureOption("u42_s3_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u42_s3_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u42_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同意",
        targetPinyin = "tóngyì",
        targetTranslation = "setuju",
        correctAnswer = "setuju",
        audioToSpeak = "同意",
        pictureOptions = listOf(
            PictureOption("u42_s3_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u42_s3_p1_p2_1", "setuju", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u42_s3_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u42_s3_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u42_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s3_p1_q3_pc1_opt2", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u42_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u42_s3_p1_q3_pc1_opt3", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u42_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s3_p1_q3_pc2_opt3", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u42_s3_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u42_s3_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s3_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u42_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p1_q3_1", "会", "huì", "bisa / akan"),
            MatchPairItem("u42_s3_p1_q3_2", "同意", "tóngyì", "setuju"),
            MatchPairItem("u42_s3_p1_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s3_p1_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisa / akan",
        sentenceWithBlank = "会 (________)",
        targetHanzi = "会",
        targetPinyin = "huì",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "会"
    ),
    Exercise(
        id = "u42_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setuju",
        sentenceWithBlank = "同意 (________)",
        targetHanzi = "同意",
        targetPinyin = "tóngyì",
        correctAnswer = "tongyi",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "同意"
    ),
    Exercise(
        id = "u42_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 都 同意 这个 方案",
        targetPinyin = "Dàjiā dōu tóngyì zhègè fāngàn",
        targetTranslation = "Semua orang setuju dengan rencana ini.",
        options = listOf(
            "Semua orang setuju dengan rencana ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang setuju dengan rencana ini.",
        audioToSpeak = "大家都同意这个方案。"
    ),
    Exercise(
        id = "u42_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 决定 接受 这份 工作",
        targetPinyin = "Wǒ juédìng jiēshòu zhèfèn gōngzuò",
        targetTranslation = "Saya memutuskan menerima pekerjaan ini.",
        options = listOf(
            "Saya memutuskan menerima pekerjaan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya memutuskan menerima pekerjaan ini.",
        audioToSpeak = "我决定接受这份工作。"
    ),
    Exercise(
        id = "u42_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 都 同意 这个 方案",
        targetPinyin = "Dàjiā dōu tóngyì zhègè fāngàn",
        targetTranslation = "Semua orang setuju dengan rencana ini.",
        sentenceWithBlank = "Arti dari 「会」 adalah ________.",
        options = listOf("rekan kerja", "bisa", "ruang kantor", "manajer"),
        correctAnswer = "bisa",
        audioToSpeak = "大家都同意这个方案。"
    ),
    Exercise(
        id = "u42_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang setuju dengan rencana ini.",
        targetHanzi = "大家 都 同意 这个 方案",
        targetPinyin = "Dàjiā dōu tóngyì zhègè fāngàn",
        wordChips = listOf("都:dōu", "方案:fāngàn", "同意:tóngyì", "大家:Dàjiā", "这个:zhègè"),
        correctAnswer = "大家,都,同意,这个,方案",
        illustrationRes = 0,
        audioToSpeak = "大家都同意这个方案。"
    ),
    Exercise(
        id = "u42_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya memutuskan menerima pekerjaan ini.",
        targetHanzi = "我 决定 接受 这份 工作",
        targetPinyin = "Wǒ juédìng jiēshòu zhèfèn gōngzuò",
        wordChips = listOf("接受:jiēshòu", "我:Wǒ", "工作:gōngzuò", "这份:zhèfèn", "决定:juédìng"),
        correctAnswer = "我,决定,接受,这份,工作",
        audioToSpeak = "我决定接受这份工作。"
    )
)

val bab42Stage3Part2Exercises = listOf(
    Exercise(
        id = "u42_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同意",
        targetPinyin = "tóngyì",
        targetTranslation = "setuju",
        correctAnswer = "setuju",
        audioToSpeak = "同意",
        pictureOptions = listOf(
            PictureOption("u42_s3_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u42_s3_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u42_s3_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u42_s3_p2_p1_1", "setuju", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u42_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决定",
        targetPinyin = "juédìng",
        targetTranslation = "memutuskan",
        correctAnswer = "memutuskan",
        audioToSpeak = "决定",
        pictureOptions = listOf(
            PictureOption("u42_s3_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u42_s3_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u42_s3_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u42_s3_p2_p2_1", "memutuskan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u42_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s3_p2_q3_pc1_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u42_s3_p2_q3_pc1_opt2", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u42_s3_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u42_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s3_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u42_s3_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s3_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u42_s3_p2_q3_pc2_opt4", "rekan kerja", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u42_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p2_q3_1", "同意", "tóngyì", "setuju"),
            MatchPairItem("u42_s3_p2_q3_2", "决定", "juédìng", "memutuskan"),
            MatchPairItem("u42_s3_p2_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s3_p2_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setuju",
        sentenceWithBlank = "同意 (________)",
        targetHanzi = "同意",
        targetPinyin = "tóngyì",
        correctAnswer = "tongyi",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "同意"
    ),
    Exercise(
        id = "u42_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memutuskan",
        sentenceWithBlank = "决定 (________)",
        targetHanzi = "决定",
        targetPinyin = "juédìng",
        correctAnswer = "jueding",
        keyboardKeys = listOf("j", "u", "e", "d", "i", "n", "g", "a", "o", "b", "h", "l"),
        audioToSpeak = "决定"
    ),
    Exercise(
        id = "u42_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过认真 讨论团队 最终决定 下周 启动新 项目",
        targetPinyin = "Jīngguòrènzhēn tǎolùntuánduì zuìzhōngjuédìng xiàzhōu qǐdòngxīn xiàngmù",
        targetTranslation = "Setelah diskusi serius, tim akhirnya memutuskan memulai proyek baru minggu depan.",
        options = listOf(
            "Setelah diskusi serius, tim akhirnya memutuskan memulai proyek baru minggu depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah diskusi serius, tim akhirnya memutuskan memulai proyek baru minggu depan.",
        audioToSpeak = "经过认真讨论团队最终决定下周启动新项目。"
    ),
    Exercise(
        id = "u42_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "相信只要 齐心协力 我们 一定会 圆满实现 目标",
        targetPinyin = "Xiāngxìnzhǐyào qíxīnxiélì wǒmen yídìnghuì yuánmǎnshíxiàn mùbiāo",
        targetTranslation = "Percayalah asalkan kompak bekerja sama kita pasti akan mencapai target.",
        options = listOf(
            "Percayalah asalkan kompak bekerja sama kita pasti akan mencapai target.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Percayalah asalkan kompak bekerja sama kita pasti akan mencapai target.",
        audioToSpeak = "相信只要齐心协力我们一定会圆满实现目标。"
    ),
    Exercise(
        id = "u42_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过认真 讨论团队 最终决定 下周 启动新 项目",
        targetPinyin = "Jīngguòrènzhēn tǎolùntuánduì zuìzhōngjuédìng xiàzhōu qǐdòngxīn xiàngmù",
        targetTranslation = "Setelah diskusi serius, tim akhirnya memutuskan memulai proyek baru minggu depan.",
        sentenceWithBlank = "Arti dari 「同意」 adalah ________.",
        options = listOf("setuju", "manajer", "ruang kantor", "rekan kerja"),
        correctAnswer = "setuju",
        audioToSpeak = "经过认真讨论团队最终决定下周启动新项目。"
    ),
    Exercise(
        id = "u42_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah diskusi serius, tim akhirnya memutuskan memulai proyek baru minggu depan.",
        targetHanzi = "经过认真 讨论团队 最终决定 下周 启动新 项目",
        targetPinyin = "Jīngguòrènzhēn tǎolùntuánduì zuìzhōngjuédìng xiàzhōu qǐdòngxīn xiàngmù",
        wordChips = listOf("启动新:qǐdòngxīn", "项目:xiàngmù", "讨论团队:tǎolùntuánduì", "经过认真:Jīngguòrènzhēn", "最终决定:zuìzhōngjuédìng", "下周:xiàzhōu"),
        correctAnswer = "经过认真,讨论团队,最终决定,下周,启动新,项目",
        illustrationRes = 0,
        audioToSpeak = "经过认真讨论团队最终决定下周启动新项目。"
    ),
    Exercise(
        id = "u42_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Percayalah asalkan kompak bekerja sama kita pasti akan mencapai target.",
        targetHanzi = "相信只要 齐心协力 我们 一定会 圆满实现 目标",
        targetPinyin = "Xiāngxìnzhǐyào qíxīnxiélì wǒmen yídìnghuì yuánmǎnshíxiàn mùbiāo",
        wordChips = listOf("目标:mùbiāo", "相信只要:Xiāngxìnzhǐyào", "圆满实现:yuánmǎnshíxiàn", "一定会:yídìnghuì", "齐心协力:qíxīnxiélì", "我们:wǒmen"),
        correctAnswer = "相信只要,齐心协力,我们,一定会,圆满实现,目标",
        audioToSpeak = "相信只要齐心协力我们一定会圆满实现目标。"
    )
)
