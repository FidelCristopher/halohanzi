package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 272 - Stage 3: Memesan Khusus, Mendarat & Tertinggal
 * Kosakata: 定制 (dìngzhì), 落地 (luòdì), 落后 (luòhòu)
 */

val bab272Stage3Part1Exercises = listOf(
    Exercise(
        id = "u272_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定制",
        targetPinyin = "dìngzhì",
        targetTranslation = "pesan khusus (custom)",
        correctAnswer = "pesan khusus (custom)",
        audioToSpeak = "定制",
        pictureOptions = listOf(
            PictureOption("u272_s3_p1_p1_1", "pesan khusus (custom)", "", R.drawable.art_digi_internet, true),
            PictureOption("u272_s3_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u272_s3_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u272_s3_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u272_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "落地",
        targetPinyin = "luòdì",
        targetTranslation = "mendarat / terealisasi",
        correctAnswer = "mendarat / terealisasi",
        audioToSpeak = "落地",
        pictureOptions = listOf(
            PictureOption("u272_s3_p1_p2_1", "mendarat / terealisasi", "", R.drawable.art_pos_down, true),
            PictureOption("u272_s3_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u272_s3_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u272_s3_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u272_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s3_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u272_s3_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u272_s3_p1_q3_pc1_opt2", "memulai / meluncurkan", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s3_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u272_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s3_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u272_s3_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u272_s3_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u272_s3_p1_q3_pc2_opt3", "membuka babak baru", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s3_p1_q3_1", "定制", "dìngzhì", "pesan khusus (custom)"),
            MatchPairItem("u272_s3_p1_q3_2", "落地", "luòdì", "mendarat / terealisasi"),
            MatchPairItem("u272_s3_p1_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s3_p1_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesan khusus (custom)",
        sentenceWithBlank = "定制 (________)",
        targetHanzi = "定制",
        targetPinyin = "dìngzhì",
        correctAnswer = "dingzhi",
        keyboardKeys = listOf("d", "i", "n", "g", "z", "h", "a", "e", "o", "u", "b", "j"),
        audioToSpeak = "定制"
    ),
    Exercise(
        id = "u272_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendarat / terealisasi",
        sentenceWithBlank = "落地 (________)",
        targetHanzi = "落地",
        targetPinyin = "luòdì",
        correctAnswer = "luodi",
        keyboardKeys = listOf("l", "u", "o", "d", "i", "a", "e", "b", "g", "h", "j", "m"),
        audioToSpeak = "落地"
    ),
    Exercise(
        id = "u272_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我给 妈妈 定制 了 一个 专属 生日 蛋糕",
        targetPinyin = "Wǒgěi māma dìngzhì le yígè zhuānshǔ shēngrì dàngāo",
        targetTranslation = "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu.",
        options = listOf(
            "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu.",
        audioToSpeak = "我给妈妈定制了一个专属生日蛋糕。"
    ),
    Exercise(
        id = "u272_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞机 平安 落地 后我 立刻 给 家人 报平安",
        targetPinyin = "Fēijī píng'ān luòdì hòuwǒ lìkè gěi jiārén bàopíng'ān",
        targetTranslation = "Setelah pesawat mendarat selamat, saya langsung mengabari keluarga.",
        options = listOf(
            "Setelah pesawat mendarat selamat, saya langsung mengabari keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah pesawat mendarat selamat, saya langsung mengabari keluarga.",
        audioToSpeak = "飞机平安落地后我立刻给家人报平安。"
    ),
    Exercise(
        id = "u272_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我给 妈妈 定制 了 一个 专属 生日 蛋糕",
        targetPinyin = "Wǒgěi māma dìngzhì le yígè zhuānshǔ shēngrì dàngāo",
        targetTranslation = "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu.",
        sentenceWithBlank = "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu. (arti 定制 = ________)",
        options = listOf("pesan khusus (custom)", "memulai", "membuka babak baru", "merintis"),
        correctAnswer = "pesan khusus (custom)",
        audioToSpeak = "我给妈妈定制了一个专属生日蛋糕。"
    ),
    Exercise(
        id = "u272_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu.",
        targetHanzi = "我给 妈妈 定制 了 一个 专属 生日 蛋糕",
        targetPinyin = "Wǒgěi māma dìngzhì le yígè zhuānshǔ shēngrì dàngāo",
        wordChips = listOf("我给:Wǒgěi", "生日:shēngrì", "专属:zhuānshǔ", "了:le", "一个:yígè", "妈妈:māma", "定制:dìngzhì", "蛋糕:dàngāo"),
        correctAnswer = "我给,妈妈,定制,了,一个,专属,生日,蛋糕",
        illustrationRes = 0,
        audioToSpeak = "我给妈妈定制了一个专属生日蛋糕。"
    ),
    Exercise(
        id = "u272_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah pesawat mendarat selamat, saya langsung mengabari keluarga.",
        targetHanzi = "飞机 平安 落地 后我 立刻 给 家人 报平安",
        targetPinyin = "Fēijī píng'ān luòdì hòuwǒ lìkè gěi jiārén bàopíng'ān",
        wordChips = listOf("立刻:lìkè", "给:gěi", "后我:hòuwǒ", "报平安:bàopíng'ān", "落地:luòdì", "家人:jiārén", "飞机:Fēijī", "平安:píng'ān"),
        correctAnswer = "飞机,平安,落地,后我,立刻,给,家人,报平安",
        audioToSpeak = "飞机平安落地后我立刻给家人报平安。"
    )
)

val bab272Stage3Part2Exercises = listOf(
    Exercise(
        id = "u272_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "落地",
        targetPinyin = "luòdì",
        targetTranslation = "mendarat / terealisasi",
        correctAnswer = "mendarat / terealisasi",
        audioToSpeak = "落地",
        pictureOptions = listOf(
            PictureOption("u272_s3_p2_p1_1", "mendarat / terealisasi", "", R.drawable.art_pos_down, true),
            PictureOption("u272_s3_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u272_s3_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u272_s3_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u272_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "落后",
        targetPinyin = "luòhòu",
        targetTranslation = "tertinggal / kalah langkah",
        correctAnswer = "tertinggal / kalah langkah",
        audioToSpeak = "落后",
        pictureOptions = listOf(
            PictureOption("u272_s3_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u272_s3_p2_p2_1", "tertinggal / kalah langkah", "", R.drawable.art_mod_wrong, true),
            PictureOption("u272_s3_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u272_s3_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u272_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s3_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u272_s3_p2_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u272_s3_p2_q3_pc1_opt4", "memulai / meluncurkan", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u272_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s3_p2_q3_pc2_opt1", "membuka babak baru", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s3_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u272_s3_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u272_s3_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u272_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s3_p2_q3_1", "落地", "luòdì", "mendarat / terealisasi"),
            MatchPairItem("u272_s3_p2_q3_2", "落后", "luòhòu", "tertinggal / kalah langkah"),
            MatchPairItem("u272_s3_p2_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s3_p2_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendarat / terealisasi",
        sentenceWithBlank = "落地 (________)",
        targetHanzi = "落地",
        targetPinyin = "luòdì",
        correctAnswer = "luodi",
        keyboardKeys = listOf("l", "u", "o", "d", "i", "a", "e", "b", "g", "h", "j", "m"),
        audioToSpeak = "落地"
    ),
    Exercise(
        id = "u272_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertinggal / kalah langkah",
        sentenceWithBlank = "落后 (________)",
        targetHanzi = "落后",
        targetPinyin = "luòhòu",
        correctAnswer = "luohou",
        keyboardKeys = listOf("l", "u", "o", "h", "a", "e", "i", "b", "d", "g", "j", "m"),
        audioToSpeak = "落后"
    ),
    Exercise(
        id = "u272_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时代 变化 很快 只有 不断 学习才 不会 落后",
        targetPinyin = "Shídài biànhuà hěnkuài zhǐyǒu búduàn xuéxícái búhuì luòhòu",
        targetTranslation = "Zaman berubah cepat, hanya dengan terus belajar kita tidak tertinggal.",
        options = listOf(
            "Zaman berubah cepat, hanya dengan terus belajar kita tidak tertinggal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Zaman berubah cepat, hanya dengan terus belajar kita tidak tertinggal.",
        audioToSpeak = "时代变化很快只有不断学习才不会落后。"
    ),
    Exercise(
        id = "u272_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好的 想法 只有 真正 落地 才能 产生 价值",
        targetPinyin = "Hǎode xiǎngfǎ zhǐyǒu zhēnzhèng luòdì cáinéng chǎnshēng jiàzhí",
        targetTranslation = "Ide bagus baru menghasilkan nilai jika benar-benar terealisasi.",
        options = listOf(
            "Ide bagus baru menghasilkan nilai jika benar-benar terealisasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ide bagus baru menghasilkan nilai jika benar-benar terealisasi.",
        audioToSpeak = "好的想法只有真正落地才能产生价值。"
    ),
    Exercise(
        id = "u272_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "时代 变化 很快 只有 不断 学习才 不会 落后",
        targetPinyin = "Shídài biànhuà hěnkuài zhǐyǒu búduàn xuéxícái búhuì luòhòu",
        targetTranslation = "Zaman berubah cepat, hanya dengan terus belajar kita tidak tertinggal.",
        sentenceWithBlank = "Zaman berubah cepat, hanya dengan terus belajar kita tidak tertinggal. (arti 落地 = ________)",
        options = listOf("mendarat", "membuka babak baru", "merintis", "memulai"),
        correctAnswer = "mendarat",
        audioToSpeak = "时代变化很快只有不断学习才不会落后。"
    ),
    Exercise(
        id = "u272_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Zaman berubah cepat, hanya dengan terus belajar kita tidak tertinggal.",
        targetHanzi = "时代 变化 很快 只有 不断 学习才 不会 落后",
        targetPinyin = "Shídài biànhuà hěnkuài zhǐyǒu búduàn xuéxícái búhuì luòhòu",
        wordChips = listOf("只有:zhǐyǒu", "落后:luòhòu", "学习才:xuéxícái", "变化:biànhuà", "时代:Shídài", "很快:hěnkuài", "不会:búhuì", "不断:búduàn"),
        correctAnswer = "时代,变化,很快,只有,不断,学习才,不会,落后",
        illustrationRes = 0,
        audioToSpeak = "时代变化很快只有不断学习才不会落后。"
    ),
    Exercise(
        id = "u272_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ide bagus baru menghasilkan nilai jika benar-benar terealisasi.",
        targetHanzi = "好的 想法 只有 真正 落地 才能 产生 价值",
        targetPinyin = "Hǎode xiǎngfǎ zhǐyǒu zhēnzhèng luòdì cáinéng chǎnshēng jiàzhí",
        wordChips = listOf("好的:Hǎode", "只有:zhǐyǒu", "产生:chǎnshēng", "真正:zhēnzhèng", "想法:xiǎngfǎ", "才能:cáinéng", "落地:luòdì", "价值:jiàzhí"),
        correctAnswer = "好的,想法,只有,真正,落地,才能,产生,价值",
        audioToSpeak = "好的想法只有真正落地才能产生价值。"
    )
)
