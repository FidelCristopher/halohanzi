package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 247 - Stage 3: Meluruskan, Pengaduan & Keputusan
 * Kosakata: 纠正 (jiūzhèng), 投诉 (tóusù), 决策 (juécè)
 */

val bab247Stage3Part1Exercises = listOf(
    Exercise(
        id = "u247_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师耐心地帮我纠正了发音错误",
        targetPinyin = "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù",
        targetTranslation = "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.",
        dialogueSpeakerText = "如果服务不好顾客可以拨打电话投诉",
        dialogueSpeakerPinyin = "Rúguǒ fúwù bùhǎo gùkè kěyǐ bōdǎ diànhuà tóusù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("发音:fāyīn", "纠正:jiūzhèng", "错误:cuòwù", "老师:Lǎoshī", "耐心地:nàixīnde", "了:le", "我:wǒ", "帮:bāng"),
        correctAnswer = "老师,耐心地,帮,我,纠正,了,发音,错误",
        audioToSpeak = "老师耐心地帮我纠正了发音错误。"
    ),
    Exercise(
        id = "u247_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "如果服务不好顾客可以拨打电话投诉",
        targetPinyin = "Rúguǒ fúwù bùhǎo gùkè kěyǐ bōdǎ diànhuà tóusù",
        targetTranslation = "Jika layanan kurang baik, pelanggan bisa menelepon untuk mengeluh.",
        dialogueSpeakerText = "老师耐心地帮我纠正了发音错误",
        dialogueSpeakerPinyin = "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不好:bùhǎo", "电话:diànhuà", "投诉:tóusù", "服务:fúwù", "顾客:gùkè", "可以:kěyǐ", "拨打:bōdǎ", "如果:Rúguǒ"),
        correctAnswer = "如果,服务,不好,顾客,可以,拨打,电话,投诉",
        audioToSpeak = "如果服务不好顾客可以拨打电话投诉。"
    ),
    Exercise(
        id = "u247_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师耐心地帮我纠正了发音错误",
        targetPinyin = "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù",
        targetTranslation = "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.",
        sentenceWithBlank = "____ 耐心地 帮 我 纠正 了 发音 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "错误:cuòwù", "发音:fāyīn", "纠正:jiūzhèng"),
        correctAnswer = "老师,错误",
        audioToSpeak = "老师耐心地帮我纠正了发音错误。"
    ),
    Exercise(
        id = "u247_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "如果服务不好顾客可以拨打电话投诉",
        targetPinyin = "Rúguǒ fúwù bùhǎo gùkè kěyǐ bōdǎ diànhuà tóusù",
        targetTranslation = "Jika layanan kurang baik, pelanggan bisa menelepon untuk mengeluh.",
        sentenceWithBlank = "____ 服务 不好 顾客 可以 拨打 电话 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("如果:Rúguǒ", "投诉:tóusù", "不好:bùhǎo", "电话:diànhuà"),
        correctAnswer = "如果,投诉",
        audioToSpeak = "如果服务不好顾客可以拨打电话投诉。"
    ),
    Exercise(
        id = "u247_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纠正",
        targetPinyin = "jiūzhèng",
        targetTranslation = "memperbaiki / meluruskan",
        correctAnswer = "memperbaiki / meluruskan",
        audioToSpeak = "纠正",
        pictureOptions = listOf(
            PictureOption("u247_s3_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u247_s3_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u247_s3_p1_p1_1", "memperbaiki / meluruskan", "", R.drawable.art_city_construction, true),
            PictureOption("u247_s3_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u247_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投诉",
        targetPinyin = "tóusù",
        targetTranslation = "mengajukan keluhan",
        correctAnswer = "mengajukan keluhan",
        audioToSpeak = "投诉",
        pictureOptions = listOf(
            PictureOption("u247_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u247_s3_p1_p2_1", "mengajukan keluhan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u247_s3_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u247_s3_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u247_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s3_p1_q3_pc1_opt2", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s3_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u247_s3_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u247_s3_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u247_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s3_p1_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u247_s3_p1_q3_pc2_opt2", "arsip / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u247_s3_p1_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u247_s3_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u247_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s3_p1_q3_1", "纠正", "jiūzhèng", "memperbaiki / meluruskan"),
            MatchPairItem("u247_s3_p1_q3_2", "投诉", "tóusù", "mengajukan keluhan"),
            MatchPairItem("u247_s3_p1_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s3_p1_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbaiki / meluruskan",
        sentenceWithBlank = "纠正 (________)",
        targetHanzi = "纠正",
        targetPinyin = "jiūzhèng",
        correctAnswer = "jiuzheng",
        keyboardKeys = listOf("j", "i", "u", "z", "h", "e", "n", "g", "a", "o", "b", "d"),
        audioToSpeak = "纠正"
    ),
    Exercise(
        id = "u247_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengajukan keluhan",
        sentenceWithBlank = "投诉 (________)",
        targetHanzi = "投诉",
        targetPinyin = "tóusù",
        correctAnswer = "tousu",
        keyboardKeys = listOf("t", "o", "u", "s", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "投诉"
    ),
    Exercise(
        id = "u247_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 耐心地 帮 我 纠正 了 发音 错误",
        targetPinyin = "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù",
        targetTranslation = "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.",
        options = listOf(
            "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.",
        audioToSpeak = "老师耐心地帮我纠正了发音错误。"
    ),
    Exercise(
        id = "u247_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 服务 不好 顾客 可以 拨打 电话 投诉",
        targetPinyin = "Rúguǒ fúwù bùhǎo gùkè kěyǐ bōdǎ diànhuà tóusù",
        targetTranslation = "Jika layanan kurang baik, pelanggan bisa menelepon untuk mengeluh.",
        options = listOf(
            "Jika layanan kurang baik, pelanggan bisa menelepon untuk mengeluh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika layanan kurang baik, pelanggan bisa menelepon untuk mengeluh.",
        audioToSpeak = "如果服务不好顾客可以拨打电话投诉。"
    ),
    Exercise(
        id = "u247_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老师 耐心地 帮 我 纠正 了 发音 错误",
        targetPinyin = "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù",
        targetTranslation = "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.",
        sentenceWithBlank = "Guru dengan sabar membantu saya ________ kesalahan pelafalan.",
        options = listOf("mengecek", "kasus", "arsip", "memperbaiki"),
        correctAnswer = "memperbaiki",
        audioToSpeak = "老师耐心地帮我纠正了发音错误。"
    ),
    Exercise(
        id = "u247_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.",
        targetHanzi = "老师 耐心地 帮 我 纠正 了 发音 错误",
        targetPinyin = "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù",
        wordChips = listOf("发音:fāyīn", "纠正:jiūzhèng", "错误:cuòwù", "老师:Lǎoshī", "耐心地:nàixīnde", "了:le", "我:wǒ", "帮:bāng"),
        correctAnswer = "老师,耐心地,帮,我,纠正,了,发音,错误",
        illustrationRes = 0,
        audioToSpeak = "老师耐心地帮我纠正了发音错误。"
    ),
    Exercise(
        id = "u247_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika layanan kurang baik, pelanggan bisa menelepon untuk mengeluh.",
        targetHanzi = "如果 服务 不好 顾客 可以 拨打 电话 投诉",
        targetPinyin = "Rúguǒ fúwù bùhǎo gùkè kěyǐ bōdǎ diànhuà tóusù",
        wordChips = listOf("不好:bùhǎo", "电话:diànhuà", "投诉:tóusù", "服务:fúwù", "顾客:gùkè", "可以:kěyǐ", "拨打:bōdǎ", "如果:Rúguǒ"),
        correctAnswer = "如果,服务,不好,顾客,可以,拨打,电话,投诉",
        audioToSpeak = "如果服务不好顾客可以拨打电话投诉。"
    )
)

val bab247Stage3Part2Exercises = listOf(
    Exercise(
        id = "u247_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投诉",
        targetPinyin = "tóusù",
        targetTranslation = "mengajukan keluhan",
        correctAnswer = "mengajukan keluhan",
        audioToSpeak = "投诉",
        pictureOptions = listOf(
            PictureOption("u247_s3_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u247_s3_p2_p1_1", "mengajukan keluhan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u247_s3_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u247_s3_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u247_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决策",
        targetPinyin = "juécè",
        targetTranslation = "pengambilan keputusan",
        correctAnswer = "pengambilan keputusan",
        audioToSpeak = "决策",
        pictureOptions = listOf(
            PictureOption("u247_s3_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u247_s3_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u247_s3_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u247_s3_p2_p2_1", "pengambilan keputusan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u247_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s3_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u247_s3_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u247_s3_p2_q3_pc1_opt4", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s3_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u247_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s3_p2_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u247_s3_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u247_s3_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u247_s3_p2_q3_pc2_opt3", "arsip / berkas", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u247_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s3_p2_q3_1", "投诉", "tóusù", "mengajukan keluhan"),
            MatchPairItem("u247_s3_p2_q3_2", "决策", "juécè", "pengambilan keputusan"),
            MatchPairItem("u247_s3_p2_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s3_p2_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengajukan keluhan",
        sentenceWithBlank = "投诉 (________)",
        targetHanzi = "投诉",
        targetPinyin = "tóusù",
        correctAnswer = "tousu",
        keyboardKeys = listOf("t", "o", "u", "s", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "投诉"
    ),
    Exercise(
        id = "u247_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengambilan keputusan",
        sentenceWithBlank = "决策 (________)",
        targetHanzi = "决策",
        targetPinyin = "juécè",
        correctAnswer = "juece",
        keyboardKeys = listOf("j", "u", "e", "c", "a", "i", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "决策"
    ),
    Exercise(
        id = "u247_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "领导 听取 大家 建议 后 做出 正确 决策",
        targetPinyin = "Lǐngdǎo tīngqǔ dàjiā jiànyì hòu zuòchū zhèngquè juécè",
        targetTranslation = "Setelah mendengar saran semua orang, pimpinan mengambil keputusan tepat.",
        options = listOf(
            "Setelah mendengar saran semua orang, pimpinan mengambil keputusan tepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah mendengar saran semua orang, pimpinan mengambil keputusan tepat.",
        audioToSpeak = "领导听取大家建议后做出正确决策。"
    ),
    Exercise(
        id = "u247_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发现 坐姿 不对 要 及时 纠正",
        targetPinyin = "Fāxiàn zuòzī búduì yào jíshí jiūzhèng",
        targetTranslation = "Jika menyadari posisi duduk salah, segera perbaiki.",
        options = listOf(
            "Jika menyadari posisi duduk salah, segera perbaiki.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika menyadari posisi duduk salah, segera perbaiki.",
        audioToSpeak = "发现坐姿不对要及时纠正。"
    ),
    Exercise(
        id = "u247_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "领导 听取 大家 建议 后 做出 正确 决策",
        targetPinyin = "Lǐngdǎo tīngqǔ dàjiā jiànyì hòu zuòchū zhèngquè juécè",
        targetTranslation = "Setelah mendengar saran semua orang, pimpinan mengambil keputusan tepat.",
        sentenceWithBlank = "Arti dari 「投诉」 adalah ________.",
        options = listOf("kasus", "mengajukan keluhan", "arsip", "mengecek"),
        correctAnswer = "mengajukan keluhan",
        audioToSpeak = "领导听取大家建议后做出正确决策。"
    ),
    Exercise(
        id = "u247_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mendengar saran semua orang, pimpinan mengambil keputusan tepat.",
        targetHanzi = "领导 听取 大家 建议 后 做出 正确 决策",
        targetPinyin = "Lǐngdǎo tīngqǔ dàjiā jiànyì hòu zuòchū zhèngquè juécè",
        wordChips = listOf("做出:zuòchū", "决策:juécè", "后:hòu", "领导:Lǐngdǎo", "正确:zhèngquè", "听取:tīngqǔ", "建议:jiànyì", "大家:dàjiā"),
        correctAnswer = "领导,听取,大家,建议,后,做出,正确,决策",
        illustrationRes = 0,
        audioToSpeak = "领导听取大家建议后做出正确决策。"
    ),
    Exercise(
        id = "u247_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika menyadari posisi duduk salah, segera perbaiki.",
        targetHanzi = "发现 坐姿 不对 要 及时 纠正",
        targetPinyin = "Fāxiàn zuòzī búduì yào jíshí jiūzhèng",
        wordChips = listOf("坐姿:zuòzī", "及时:jíshí", "发现:Fāxiàn", "不对:búduì", "要:yào", "纠正:jiūzhèng"),
        correctAnswer = "发现,坐姿,不对,要,及时,纠正",
        audioToSpeak = "发现坐姿不对要及时纠正。"
    )
)
