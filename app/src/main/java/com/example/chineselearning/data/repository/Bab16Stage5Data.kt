package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 5: Jangan & Benar
 * Kosakata: 不要 (búyào), 对 (duì)
 */

val bab16Stage5Part1Exercises = listOf(
    Exercise(
        id = "u16_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "太晚了不要熬夜",
        targetPinyin = "Tài wǎn le búyào áoyè",
        targetTranslation = "Sudah larut, jangan begadang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("太:Tài", "了:le", "不要:búyào", "晚:wǎn", "熬夜:áoyè"),
        correctAnswer = "太,晚,了,不要,熬夜",
        audioToSpeak = "太晚了不要熬夜。"
    ),
    Exercise(
        id = "u16_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你说得很对",
        targetPinyin = "Nǐ shuō de hěn duì",
        targetTranslation = "Yang kamu katakan sangat benar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:Nǐ", "很:hěn", "得:de", "对:duì", "说:shuō"),
        correctAnswer = "你,说,得,很,对",
        audioToSpeak = "你说得很对。"
    ),
    Exercise(
        id = "u16_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "太晚了不要熬夜",
        targetPinyin = "Tài wǎn le búyào áoyè",
        targetTranslation = "Sudah larut, jangan begadang.",
        sentenceWithBlank = "____ 晚 了 不要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("太:Tài", "熬夜:áoyè", "了:le", "不要:búyào"),
        correctAnswer = "太,熬夜",
        audioToSpeak = "太晚了不要熬夜。"
    ),
    Exercise(
        id = "u16_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你说得很对",
        targetPinyin = "Nǐ shuō de hěn duì",
        targetTranslation = "Yang kamu katakan sangat benar.",
        sentenceWithBlank = "____ 说 得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "对:duì", "很:hěn", "得:de"),
        correctAnswer = "你,对",
        audioToSpeak = "你说得很对。"
    ),
    Exercise(
        id = "u16_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不要",
        targetPinyin = "búyào",
        targetTranslation = "jangan",
        correctAnswer = "jangan",
        audioToSpeak = "不要",
        pictureOptions = listOf(
            PictureOption("u16_s5_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u16_s5_p1_p1_1", "jangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u16_s5_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u16_s5_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u16_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对",
        targetPinyin = "duì",
        targetTranslation = "benar / terhadap",
        correctAnswer = "benar / terhadap",
        audioToSpeak = "对",
        pictureOptions = listOf(
            PictureOption("u16_s5_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u16_s5_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u16_s5_p1_p2_1", "benar / terhadap", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u16_s5_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u16_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s5_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u16_s5_p1_q3_pc1_opt2", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s5_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u16_s5_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u16_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s5_p1_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u16_s5_p1_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u16_s5_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u16_s5_p1_q3_pc2_opt1", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u16_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s5_p1_q3_1", "不要", "búyào", "jangan"),
            MatchPairItem("u16_s5_p1_q3_2", "对", "duì", "benar / terhadap"),
            MatchPairItem("u16_s5_p1_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s5_p1_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangan",
        sentenceWithBlank = "不要 (________)",
        targetHanzi = "不要",
        targetPinyin = "búyào",
        correctAnswer = "buyao",
        keyboardKeys = listOf("b", "u", "y", "a", "o", "e", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "不要"
    ),
    Exercise(
        id = "u16_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benar / terhadap",
        sentenceWithBlank = "对 (________)",
        targetHanzi = "对",
        targetPinyin = "duì",
        correctAnswer = "dui",
        keyboardKeys = listOf("d", "u", "i", "a", "e", "o", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "对"
    ),
    Exercise(
        id = "u16_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太 晚 了 不要 熬夜",
        targetPinyin = "Tài wǎn le búyào áoyè",
        targetTranslation = "Sudah larut, jangan begadang.",
        options = listOf(
            "Sudah larut, jangan begadang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah larut, jangan begadang.",
        audioToSpeak = "太晚了不要熬夜。"
    ),
    Exercise(
        id = "u16_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 说 得 很 对",
        targetPinyin = "Nǐ shuō de hěn duì",
        targetTranslation = "Yang kamu katakan sangat benar.",
        options = listOf(
            "Yang kamu katakan sangat benar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Yang kamu katakan sangat benar.",
        audioToSpeak = "你说得很对。"
    ),
    Exercise(
        id = "u16_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "太 晚 了 不要 熬夜",
        targetPinyin = "Tài wǎn le búyào áoyè",
        targetTranslation = "Sudah larut, jangan begadang.",
        sentenceWithBlank = "Sudah larut, ________ begadang.",
        options = listOf("sakit", "rumah sakit", "jangan", "berobat"),
        correctAnswer = "jangan",
        audioToSpeak = "太晚了不要熬夜。"
    ),
    Exercise(
        id = "u16_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah larut, jangan begadang.",
        targetHanzi = "太 晚 了 不要 熬夜",
        targetPinyin = "Tài wǎn le búyào áoyè",
        wordChips = listOf("太:Tài", "了:le", "不要:búyào", "晚:wǎn", "熬夜:áoyè"),
        correctAnswer = "太,晚,了,不要,熬夜",
        illustrationRes = 0,
        audioToSpeak = "太晚了不要熬夜。"
    ),
    Exercise(
        id = "u16_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Yang kamu katakan sangat benar.",
        targetHanzi = "你 说 得 很 对",
        targetPinyin = "Nǐ shuō de hěn duì",
        wordChips = listOf("你:Nǐ", "很:hěn", "得:de", "对:duì", "说:shuō"),
        correctAnswer = "你,说,得,很,对",
        audioToSpeak = "你说得很对。"
    )
)

val bab16Stage5Part2Exercises = listOf(
    Exercise(
        id = "u16_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不要",
        targetPinyin = "búyào",
        targetTranslation = "jangan",
        correctAnswer = "jangan",
        audioToSpeak = "不要",
        pictureOptions = listOf(
            PictureOption("u16_s5_p2_p1_1", "jangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u16_s5_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u16_s5_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u16_s5_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u16_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对",
        targetPinyin = "duì",
        targetTranslation = "benar / terhadap",
        correctAnswer = "benar / terhadap",
        audioToSpeak = "对",
        pictureOptions = listOf(
            PictureOption("u16_s5_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u16_s5_p2_p2_1", "benar / terhadap", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u16_s5_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u16_s5_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u16_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s5_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u16_s5_p2_q3_pc1_opt3", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s5_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u16_s5_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u16_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s5_p2_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u16_s5_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u16_s5_p2_q3_pc2_opt4", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s5_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u16_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s5_p2_q3_1", "不要", "búyào", "jangan"),
            MatchPairItem("u16_s5_p2_q3_2", "对", "duì", "benar / terhadap"),
            MatchPairItem("u16_s5_p2_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s5_p2_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangan",
        sentenceWithBlank = "不要 (________)",
        targetHanzi = "不要",
        targetPinyin = "búyào",
        correctAnswer = "buyao",
        keyboardKeys = listOf("b", "u", "y", "a", "o", "e", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "不要"
    ),
    Exercise(
        id = "u16_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benar / terhadap",
        sentenceWithBlank = "对 (________)",
        targetHanzi = "对",
        targetPinyin = "duì",
        correctAnswer = "dui",
        keyboardKeys = listOf("d", "u", "i", "a", "e", "o", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "对"
    ),
    Exercise(
        id = "u16_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生病时 不要 喝 冰水 多喝 温水",
        targetPinyin = "Shēngbìngshí búyào hē bīngshuǐ duōhē wēnshuǐ",
        targetTranslation = "Saat sakit jangan minum air es, perbanyak air hangat.",
        options = listOf(
            "Saat sakit jangan minum air es, perbanyak air hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat sakit jangan minum air es, perbanyak air hangat.",
        audioToSpeak = "生病时不要喝冰水多喝温水。"
    ),
    Exercise(
        id = "u16_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 跑步对 身体 健康 非常 好",
        targetPinyin = "Měitiān pǎobùduì shēntǐ jiànkāng fēicháng hǎo",
        targetTranslation = "Lari setiap hari sangat baik bagi kesehatan tubuh.",
        options = listOf(
            "Lari setiap hari sangat baik bagi kesehatan tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lari setiap hari sangat baik bagi kesehatan tubuh.",
        audioToSpeak = "每天跑步对身体健康非常好。"
    ),
    Exercise(
        id = "u16_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "生病时 不要 喝 冰水 多喝 温水",
        targetPinyin = "Shēngbìngshí búyào hē bīngshuǐ duōhē wēnshuǐ",
        targetTranslation = "Saat sakit jangan minum air es, perbanyak air hangat.",
        sentenceWithBlank = "Saat sakit ________ minum air es, perbanyak air hangat.",
        options = listOf("sakit", "berobat", "rumah sakit", "jangan"),
        correctAnswer = "jangan",
        audioToSpeak = "生病时不要喝冰水多喝温水。"
    ),
    Exercise(
        id = "u16_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat sakit jangan minum air es, perbanyak air hangat.",
        targetHanzi = "生病时 不要 喝 冰水 多喝 温水",
        targetPinyin = "Shēngbìngshí búyào hē bīngshuǐ duōhē wēnshuǐ",
        wordChips = listOf("不要:búyào", "冰水:bīngshuǐ", "多喝:duōhē", "喝:hē", "生病时:Shēngbìngshí", "温水:wēnshuǐ"),
        correctAnswer = "生病时,不要,喝,冰水,多喝,温水",
        illustrationRes = 0,
        audioToSpeak = "生病时不要喝冰水多喝温水。"
    ),
    Exercise(
        id = "u16_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lari setiap hari sangat baik bagi kesehatan tubuh.",
        targetHanzi = "每天 跑步对 身体 健康 非常 好",
        targetPinyin = "Měitiān pǎobùduì shēntǐ jiànkāng fēicháng hǎo",
        wordChips = listOf("身体:shēntǐ", "健康:jiànkāng", "每天:Měitiān", "好:hǎo", "跑步对:pǎobùduì", "非常:fēicháng"),
        correctAnswer = "每天,跑步对,身体,健康,非常,好",
        audioToSpeak = "每天跑步对身体健康非常好。"
    )
)
