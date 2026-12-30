package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 42 - Stage 6: Mengirim, Menerima & Daftar Nama
 * Kosakata: 发 (fā), 收 (shōu), 名单 (míngdān)
 */

val bab42Stage6Part1Exercises = listOf(
    Exercise(
        id = "u42_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "文件已经发给你了",
        targetPinyin = "Wénjiàn yǐjīng fāgěi nǐ le",
        targetTranslation = "Dokumen sudah dikirimkan kepada kamu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("已经:yǐjīng", "你:nǐ", "了:le", "文件:Wénjiàn", "发给:fāgěi"),
        correctAnswer = "文件,已经,发给,你,了",
        audioToSpeak = "文件已经发给你了。"
    ),
    Exercise(
        id = "u42_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请核对一下参会名单",
        targetPinyin = "Qǐng héduì yíxià cānhuì míngdān",
        targetTranslation = "Tolong periksa ulang daftar nama peserta rapat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("参会:cānhuì", "请:Qǐng", "核对:héduì", "一下:yíxià", "名单:míngdān"),
        correctAnswer = "请,核对,一下,参会,名单",
        audioToSpeak = "请核对一下参会名单。"
    ),
    Exercise(
        id = "u42_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "文件已经发给你了",
        targetPinyin = "Wénjiàn yǐjīng fāgěi nǐ le",
        targetTranslation = "Dokumen sudah dikirimkan kepada kamu.",
        sentenceWithBlank = "____ 已经 发给 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("文件:Wénjiàn", "了:le", "已经:yǐjīng", "你:nǐ"),
        correctAnswer = "文件,了",
        audioToSpeak = "文件已经发给你了。"
    ),
    Exercise(
        id = "u42_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请核对一下参会名单",
        targetPinyin = "Qǐng héduì yíxià cānhuì míngdān",
        targetTranslation = "Tolong periksa ulang daftar nama peserta rapat.",
        sentenceWithBlank = "____ 核对 一下 参会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "名单:míngdān", "参会:cānhuì", "核对:héduì"),
        correctAnswer = "请,名单",
        audioToSpeak = "请核对一下参会名单。"
    ),
    Exercise(
        id = "u42_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发",
        targetPinyin = "fā",
        targetTranslation = "mengirim / membagi",
        correctAnswer = "mengirim / membagi",
        audioToSpeak = "发",
        pictureOptions = listOf(
            PictureOption("u42_s6_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u42_s6_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u42_s6_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u42_s6_p1_p1_1", "mengirim / membagi", "", R.drawable.art_trans_go, true)
        )
    ),
    Exercise(
        id = "u42_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收",
        targetPinyin = "shōu",
        targetTranslation = "menerima / mengumpulkan",
        correctAnswer = "menerima / mengumpulkan",
        audioToSpeak = "收",
        pictureOptions = listOf(
            PictureOption("u42_s6_p1_p2_1", "menerima / mengumpulkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u42_s6_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u42_s6_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u42_s6_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u42_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s6_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u42_s6_p1_q3_pc1_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u42_s6_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u42_s6_p1_q3_pc1_opt3", "ruang kantor", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u42_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s6_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u42_s6_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u42_s6_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u42_s6_p1_q3_pc2_opt1", "rekan kerja", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u42_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s6_p1_q3_1", "发", "fā", "mengirim / membagi"),
            MatchPairItem("u42_s6_p1_q3_2", "收", "shōu", "menerima / mengumpulkan"),
            MatchPairItem("u42_s6_p1_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s6_p1_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim / membagi",
        sentenceWithBlank = "发 (________)",
        targetHanzi = "发",
        targetPinyin = "fā",
        correctAnswer = "fa",
        keyboardKeys = listOf("f", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "发"
    ),
    Exercise(
        id = "u42_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima / mengumpulkan",
        sentenceWithBlank = "收 (________)",
        targetHanzi = "收",
        targetPinyin = "shōu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "收"
    ),
    Exercise(
        id = "u42_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "文件 已经 发给 你 了",
        targetPinyin = "Wénjiàn yǐjīng fāgěi nǐ le",
        targetTranslation = "Dokumen sudah dikirimkan kepada kamu.",
        options = listOf(
            "Dokumen sudah dikirimkan kepada kamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dokumen sudah dikirimkan kepada kamu.",
        audioToSpeak = "文件已经发给你了。"
    ),
    Exercise(
        id = "u42_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 核对 一下 参会 名单",
        targetPinyin = "Qǐng héduì yíxià cānhuì míngdān",
        targetTranslation = "Tolong periksa ulang daftar nama peserta rapat.",
        options = listOf(
            "Tolong periksa ulang daftar nama peserta rapat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong periksa ulang daftar nama peserta rapat.",
        audioToSpeak = "请核对一下参会名单。"
    ),
    Exercise(
        id = "u42_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "文件 已经 发给 你 了",
        targetPinyin = "Wénjiàn yǐjīng fāgěi nǐ le",
        targetTranslation = "Dokumen sudah dikirimkan kepada kamu.",
        sentenceWithBlank = "Arti dari 「发」 adalah ________.",
        options = listOf("rekan kerja", "mengirim", "ruang kantor", "manajer"),
        correctAnswer = "mengirim",
        audioToSpeak = "文件已经发给你了。"
    ),
    Exercise(
        id = "u42_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokumen sudah dikirimkan kepada kamu.",
        targetHanzi = "文件 已经 发给 你 了",
        targetPinyin = "Wénjiàn yǐjīng fāgěi nǐ le",
        wordChips = listOf("已经:yǐjīng", "你:nǐ", "了:le", "文件:Wénjiàn", "发给:fāgěi"),
        correctAnswer = "文件,已经,发给,你,了",
        illustrationRes = 0,
        audioToSpeak = "文件已经发给你了。"
    ),
    Exercise(
        id = "u42_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong periksa ulang daftar nama peserta rapat.",
        targetHanzi = "请 核对 一下 参会 名单",
        targetPinyin = "Qǐng héduì yíxià cānhuì míngdān",
        wordChips = listOf("参会:cānhuì", "请:Qǐng", "核对:héduì", "一下:yíxià", "名单:míngdān"),
        correctAnswer = "请,核对,一下,参会,名单",
        audioToSpeak = "请核对一下参会名单。"
    )
)

val bab42Stage6Part2Exercises = listOf(
    Exercise(
        id = "u42_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收",
        targetPinyin = "shōu",
        targetTranslation = "menerima / mengumpulkan",
        correctAnswer = "menerima / mengumpulkan",
        audioToSpeak = "收",
        pictureOptions = listOf(
            PictureOption("u42_s6_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u42_s6_p2_p1_1", "menerima / mengumpulkan", "", R.drawable.art_edu_study, true),
            PictureOption("u42_s6_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u42_s6_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u42_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名单",
        targetPinyin = "míngdān",
        targetTranslation = "daftar nama",
        correctAnswer = "daftar nama",
        audioToSpeak = "名单",
        pictureOptions = listOf(
            PictureOption("u42_s6_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u42_s6_p2_p2_1", "daftar nama", "", R.drawable.art_edu_notebook, true),
            PictureOption("u42_s6_p2_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u42_s6_p2_p2_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u42_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s6_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u42_s6_p2_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u42_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u42_s6_p2_q3_pc1_opt3", "ruang kantor", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u42_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s6_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u42_s6_p2_q3_pc2_opt3", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u42_s6_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u42_s6_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u42_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s6_p2_q3_1", "收", "shōu", "menerima / mengumpulkan"),
            MatchPairItem("u42_s6_p2_q3_2", "名单", "míngdān", "daftar nama"),
            MatchPairItem("u42_s6_p2_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s6_p2_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima / mengumpulkan",
        sentenceWithBlank = "收 (________)",
        targetHanzi = "收",
        targetPinyin = "shōu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "收"
    ),
    Exercise(
        id = "u42_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daftar nama",
        sentenceWithBlank = "名单 (________)",
        targetHanzi = "名单",
        targetPinyin = "míngdān",
        correctAnswer = "mingdan",
        keyboardKeys = listOf("m", "i", "n", "g", "d", "a", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "名单"
    ),
    Exercise(
        id = "u42_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "财务部 已经收到 发票 下周会 安排 报销",
        targetPinyin = "Cáiwùbù yǐjīngshōudào fāpiào xiàzhōuhuì ānpái bàoxiāo",
        targetTranslation = "Bagian keuangan sudah menerima kwitansi, minggu depan diproses penggantiannya.",
        options = listOf(
            "Bagian keuangan sudah menerima kwitansi, minggu depan diproses penggantiannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bagian keuangan sudah menerima kwitansi, minggu depan diproses penggantiannya.",
        audioToSpeak = "财务部已经收到发票下周会安排报销。"
    ),
    Exercise(
        id = "u42_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "获奖名单 公布后 办公室 里响起 了热烈 的掌声",
        targetPinyin = "Huòjiǎngmíngdān gōngbùhòu bàngōngshì lǐxiǎngqǐ lerèliè dezhǎngshēng",
        targetTranslation = "Setelah daftar pemenang diumumkan, kantor bergemuruh tepuk tangan meriah.",
        options = listOf(
            "Setelah daftar pemenang diumumkan, kantor bergemuruh tepuk tangan meriah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah daftar pemenang diumumkan, kantor bergemuruh tepuk tangan meriah.",
        audioToSpeak = "获奖名单公布后办公室里响起了热烈的掌声。"
    ),
    Exercise(
        id = "u42_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "财务部 已经收到 发票 下周会 安排 报销",
        targetPinyin = "Cáiwùbù yǐjīngshōudào fāpiào xiàzhōuhuì ānpái bàoxiāo",
        targetTranslation = "Bagian keuangan sudah menerima kwitansi, minggu depan diproses penggantiannya.",
        sentenceWithBlank = "Bagian keuangan sudah ________ kwitansi, minggu depan diproses penggantiannya.",
        options = listOf("manajer", "rekan kerja", "ruang kantor", "menerima"),
        correctAnswer = "menerima",
        audioToSpeak = "财务部已经收到发票下周会安排报销。"
    ),
    Exercise(
        id = "u42_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagian keuangan sudah menerima kwitansi, minggu depan diproses penggantiannya.",
        targetHanzi = "财务部 已经收到 发票 下周会 安排 报销",
        targetPinyin = "Cáiwùbù yǐjīngshōudào fāpiào xiàzhōuhuì ānpái bàoxiāo",
        wordChips = listOf("安排:ānpái", "报销:bàoxiāo", "已经收到:yǐjīngshōudào", "财务部:Cáiwùbù", "下周会:xiàzhōuhuì", "发票:fāpiào"),
        correctAnswer = "财务部,已经收到,发票,下周会,安排,报销",
        illustrationRes = 0,
        audioToSpeak = "财务部已经收到发票下周会安排报销。"
    ),
    Exercise(
        id = "u42_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah daftar pemenang diumumkan, kantor bergemuruh tepuk tangan meriah.",
        targetHanzi = "获奖名单 公布后 办公室 里响起 了热烈 的掌声",
        targetPinyin = "Huòjiǎngmíngdān gōngbùhòu bàngōngshì lǐxiǎngqǐ lerèliè dezhǎngshēng",
        wordChips = listOf("办公室:bàngōngshì", "的掌声:dezhǎngshēng", "公布后:gōngbùhòu", "获奖名单:Huòjiǎngmíngdān", "里响起:lǐxiǎngqǐ", "了热烈:lerèliè"),
        correctAnswer = "获奖名单,公布后,办公室,里响起,了热烈,的掌声",
        audioToSpeak = "获奖名单公布后办公室里响起了热烈的掌声。"
    )
)
