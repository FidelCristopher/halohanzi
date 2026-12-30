package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 255 - Stage 5: Berkembang Pesat, Mendesak & Menunda
 * Kosakata: 新兴 (xīnxīng), 迫切 (pòqiè), 拖延 (tuōyán)
 */

val bab255Stage5Part1Exercises = listOf(
    Exercise(
        id = "u255_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人工智能是当下发展最快的新兴行业",
        targetPinyin = "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè",
        targetTranslation = "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.",
        dialogueSpeakerText = "他迫切希望尽快收到大学录取通知",
        dialogueSpeakerPinyin = "Tā pòqiè xīwàng jǐnkuài shōudào dàxué lùqǔ tōngzhī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("发展:fāzhǎn", "新兴:xīnxīng", "最快:zuìkuài", "行业:hángyè", "是:shì", "人工智能:Réngōngzhìnéng", "当下:dāngxià", "的:de"),
        correctAnswer = "人工智能,是,当下,发展,最快,的,新兴,行业",
        audioToSpeak = "人工智能是当下发展最快的新兴行业。"
    ),
    Exercise(
        id = "u255_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他迫切希望尽快收到大学录取通知",
        targetPinyin = "Tā pòqiè xīwàng jǐnkuài shōudào dàxué lùqǔ tōngzhī",
        targetTranslation = "Dia sangat berharap segera menerima surat penerimaan universitas.",
        dialogueSpeakerText = "人工智能是当下发展最快的新兴行业",
        dialogueSpeakerPinyin = "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("录取:lùqǔ", "迫切:pòqiè", "希望:xīwàng", "他:Tā", "尽快:jǐnkuài", "通知:tōngzhī", "大学:dàxué", "收到:shōudào"),
        correctAnswer = "他,迫切,希望,尽快,收到,大学,录取,通知",
        audioToSpeak = "他迫切希望尽快收到大学录取通知。"
    ),
    Exercise(
        id = "u255_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人工智能是当下发展最快的新兴行业",
        targetPinyin = "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè",
        targetTranslation = "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.",
        sentenceWithBlank = "____ 是 当下 发展 最快 的 新兴 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人工智能:Réngōngzhìnéng", "行业:hángyè", "发展:fāzhǎn", "新兴:xīnxīng"),
        correctAnswer = "人工智能,行业",
        audioToSpeak = "人工智能是当下发展最快的新兴行业。"
    ),
    Exercise(
        id = "u255_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他迫切希望尽快收到大学录取通知",
        targetPinyin = "Tā pòqiè xīwàng jǐnkuài shōudào dàxué lùqǔ tōngzhī",
        targetTranslation = "Dia sangat berharap segera menerima surat penerimaan universitas.",
        sentenceWithBlank = "____ 迫切 希望 尽快 收到 大学 录取 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "通知:tōngzhī", "录取:lùqǔ", "迫切:pòqiè"),
        correctAnswer = "他,通知",
        audioToSpeak = "他迫切希望尽快收到大学录取通知。"
    ),
    Exercise(
        id = "u255_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新兴",
        targetPinyin = "xīnxīng",
        targetTranslation = "baru berkembang / naik daun",
        correctAnswer = "baru berkembang / naik daun",
        audioToSpeak = "新兴",
        pictureOptions = listOf(
            PictureOption("u255_s5_p1_p1_1", "baru berkembang / naik daun", "", R.drawable.art_gram_future, true),
            PictureOption("u255_s5_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s5_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u255_s5_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u255_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迫切",
        targetPinyin = "pòqiè",
        targetTranslation = "mendesak / sangat ingin",
        correctAnswer = "mendesak / sangat ingin",
        audioToSpeak = "迫切",
        pictureOptions = listOf(
            PictureOption("u255_s5_p1_p2_1", "mendesak / sangat ingin", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u255_s5_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u255_s5_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u255_s5_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u255_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s5_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u255_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u255_s5_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u255_s5_p1_q3_pc1_opt1", "media baru / digital", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u255_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s5_p1_q3_pc2_opt4", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s5_p1_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u255_s5_p1_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u255_s5_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u255_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s5_p1_q3_1", "新兴", "xīnxīng", "baru berkembang / naik daun"),
            MatchPairItem("u255_s5_p1_q3_2", "迫切", "pòqiè", "mendesak / sangat ingin"),
            MatchPairItem("u255_s5_p1_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s5_p1_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru berkembang / naik daun",
        sentenceWithBlank = "新兴 (________)",
        targetHanzi = "新兴",
        targetPinyin = "xīnxīng",
        correctAnswer = "xinxing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "新兴"
    ),
    Exercise(
        id = "u255_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak / sangat ingin",
        sentenceWithBlank = "迫切 (________)",
        targetHanzi = "迫切",
        targetPinyin = "pòqiè",
        correctAnswer = "poqie",
        keyboardKeys = listOf("p", "o", "q", "i", "e", "a", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "迫切"
    ),
    Exercise(
        id = "u255_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人工智能 是 当下 发展 最快 的 新兴 行业",
        targetPinyin = "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè",
        targetTranslation = "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.",
        options = listOf(
            "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.",
        audioToSpeak = "人工智能是当下发展最快的新兴行业。"
    ),
    Exercise(
        id = "u255_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 迫切 希望 尽快 收到 大学 录取 通知",
        targetPinyin = "Tā pòqiè xīwàng jǐnkuài shōudào dàxué lùqǔ tōngzhī",
        targetTranslation = "Dia sangat berharap segera menerima surat penerimaan universitas.",
        options = listOf(
            "Dia sangat berharap segera menerima surat penerimaan universitas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia sangat berharap segera menerima surat penerimaan universitas.",
        audioToSpeak = "他迫切希望尽快收到大学录取通知。"
    ),
    Exercise(
        id = "u255_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "人工智能 是 当下 发展 最快 的 新兴 行业",
        targetPinyin = "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè",
        targetTranslation = "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.",
        sentenceWithBlank = "Kecerdasan buatan adalah industri ________ tercepat saat ini.",
        options = listOf("media baru", "penyiar", "multimedia", "baru berkembang"),
        correctAnswer = "baru berkembang",
        audioToSpeak = "人工智能是当下发展最快的新兴行业。"
    ),
    Exercise(
        id = "u255_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.",
        targetHanzi = "人工智能 是 当下 发展 最快 的 新兴 行业",
        targetPinyin = "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè",
        wordChips = listOf("发展:fāzhǎn", "新兴:xīnxīng", "最快:zuìkuài", "行业:hángyè", "是:shì", "人工智能:Réngōngzhìnéng", "当下:dāngxià", "的:de"),
        correctAnswer = "人工智能,是,当下,发展,最快,的,新兴,行业",
        illustrationRes = 0,
        audioToSpeak = "人工智能是当下发展最快的新兴行业。"
    ),
    Exercise(
        id = "u255_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia sangat berharap segera menerima surat penerimaan universitas.",
        targetHanzi = "他 迫切 希望 尽快 收到 大学 录取 通知",
        targetPinyin = "Tā pòqiè xīwàng jǐnkuài shōudào dàxué lùqǔ tōngzhī",
        wordChips = listOf("录取:lùqǔ", "迫切:pòqiè", "希望:xīwàng", "他:Tā", "尽快:jǐnkuài", "通知:tōngzhī", "大学:dàxué", "收到:shōudào"),
        correctAnswer = "他,迫切,希望,尽快,收到,大学,录取,通知",
        audioToSpeak = "他迫切希望尽快收到大学录取通知。"
    )
)

val bab255Stage5Part2Exercises = listOf(
    Exercise(
        id = "u255_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迫切",
        targetPinyin = "pòqiè",
        targetTranslation = "mendesak / sangat ingin",
        correctAnswer = "mendesak / sangat ingin",
        audioToSpeak = "迫切",
        pictureOptions = listOf(
            PictureOption("u255_s5_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u255_s5_p2_p1_1", "mendesak / sangat ingin", "", R.drawable.art_work_clipboard, true),
            PictureOption("u255_s5_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u255_s5_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u255_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拖延",
        targetPinyin = "tuōyán",
        targetTranslation = "menunda-nunda",
        correctAnswer = "menunda-nunda",
        audioToSpeak = "拖延",
        pictureOptions = listOf(
            PictureOption("u255_s5_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u255_s5_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u255_s5_p2_p2_1", "menunda-nunda", "", R.drawable.art_food_restaurant, true),
            PictureOption("u255_s5_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u255_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s5_p2_q3_pc1_opt3", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s5_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u255_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u255_s5_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u255_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s5_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u255_s5_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u255_s5_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u255_s5_p2_q3_pc2_opt4", "multimedia", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u255_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s5_p2_q3_1", "迫切", "pòqiè", "mendesak / sangat ingin"),
            MatchPairItem("u255_s5_p2_q3_2", "拖延", "tuōyán", "menunda-nunda"),
            MatchPairItem("u255_s5_p2_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s5_p2_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak / sangat ingin",
        sentenceWithBlank = "迫切 (________)",
        targetHanzi = "迫切",
        targetPinyin = "pòqiè",
        correctAnswer = "poqie",
        keyboardKeys = listOf("p", "o", "q", "i", "e", "a", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "迫切"
    ),
    Exercise(
        id = "u255_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunda-nunda",
        sentenceWithBlank = "拖延 (________)",
        targetHanzi = "拖延",
        targetPinyin = "tuōyán",
        correctAnswer = "tuoyan",
        keyboardKeys = listOf("t", "u", "o", "y", "a", "n", "e", "i", "b", "d", "g", "h"),
        audioToSpeak = "拖延"
    ),
    Exercise(
        id = "u255_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天能 完成的 事情 千万 别 拖延 到 明天",
        targetPinyin = "Jīntiānnéng wánchéngde shìqing qiānwàn bié tuōyán dào míngtiān",
        targetTranslation = "Pekerjaan yang bisa selesai hari ini jangan ditunda sampai besok.",
        options = listOf(
            "Pekerjaan yang bisa selesai hari ini jangan ditunda sampai besok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pekerjaan yang bisa selesai hari ini jangan ditunda sampai besok.",
        audioToSpeak = "今天能完成的事情千万别拖延到明天。"
    ),
    Exercise(
        id = "u255_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "改掉 拖延 的 坏习惯 工作 会 轻松 很多",
        targetPinyin = "Gǎidiào tuōyán de huàixíguàn gōngzuò huì qīngsōng hěnduō",
        targetTranslation = "Menghilangkan kebiasaan menunda membuat pekerjaan jauh lebih ringan.",
        options = listOf(
            "Menghilangkan kebiasaan menunda membuat pekerjaan jauh lebih ringan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menghilangkan kebiasaan menunda membuat pekerjaan jauh lebih ringan.",
        audioToSpeak = "改掉拖延的坏习惯工作会轻松很多。"
    ),
    Exercise(
        id = "u255_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天能 完成的 事情 千万 别 拖延 到 明天",
        targetPinyin = "Jīntiānnéng wánchéngde shìqing qiānwàn bié tuōyán dào míngtiān",
        targetTranslation = "Pekerjaan yang bisa selesai hari ini jangan ditunda sampai besok.",
        sentenceWithBlank = "Arti dari 「迫切」 adalah ________.",
        options = listOf("multimedia", "media baru", "mendesak", "penyiar"),
        correctAnswer = "mendesak",
        audioToSpeak = "今天能完成的事情千万别拖延到明天。"
    ),
    Exercise(
        id = "u255_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan yang bisa selesai hari ini jangan ditunda sampai besok.",
        targetHanzi = "今天能 完成的 事情 千万 别 拖延 到 明天",
        targetPinyin = "Jīntiānnéng wánchéngde shìqing qiānwàn bié tuōyán dào míngtiān",
        wordChips = listOf("拖延:tuōyán", "事情:shìqing", "明天:míngtiān", "到:dào", "完成的:wánchéngde", "今天能:Jīntiānnéng", "别:bié", "千万:qiānwàn"),
        correctAnswer = "今天能,完成的,事情,千万,别,拖延,到,明天",
        illustrationRes = 0,
        audioToSpeak = "今天能完成的事情千万别拖延到明天。"
    ),
    Exercise(
        id = "u255_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menghilangkan kebiasaan menunda membuat pekerjaan jauh lebih ringan.",
        targetHanzi = "改掉 拖延 的 坏习惯 工作 会 轻松 很多",
        targetPinyin = "Gǎidiào tuōyán de huàixíguàn gōngzuò huì qīngsōng hěnduō",
        wordChips = listOf("的:de", "轻松:qīngsōng", "坏习惯:huàixíguàn", "工作:gōngzuò", "拖延:tuōyán", "改掉:Gǎidiào", "会:huì", "很多:hěnduō"),
        correctAnswer = "改掉,拖延,的,坏习惯,工作,会,轻松,很多",
        audioToSpeak = "改掉拖延的坏习惯工作会轻松很多。"
    )
)
