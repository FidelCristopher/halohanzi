package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab198Stage3Part1Exercises = listOf(
    Exercise(
        id = "u198_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这批货物是直接从厂家发货的",
        targetPinyin = "Zhè pī huòwù shì zhíjiē cóng chǎngjiā fāhuò de",
        targetTranslation = "Barang ini dikirim langsung dari pabrik.",
        dialogueSpeakerText = "用人单位很看重应聘者的实践能力",
        dialogueSpeakerPinyin = "Yòngrén dānwèi hěn kànzhòng yìngpìnzhě de shíjiàn nénglì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "直接:zhíjiē", "发货:fāhuò", "货物:huòwù", "批:pī", "厂家:chǎngjiā", "从:cóng", "是:shì", "的:de"),
        correctAnswer = "这,批,货物,是,直接,从,厂家,发货,的",
        audioToSpeak = "这批货物是直接从厂家发货的"
    ),
    Exercise(
        id = "u198_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "用人单位很看重应聘者的实践能力",
        targetPinyin = "Yòngrén dānwèi hěn kànzhòng yìngpìnzhě de shíjiàn nénglì",
        targetTranslation = "Perusahaan sangat menghargai kemampuan praktik pelamar.",
        dialogueSpeakerText = "这批货物是直接从厂家发货的",
        dialogueSpeakerPinyin = "Zhè pī huòwù shì zhíjiē cóng chǎngjiā fāhuò de",
        dialogueBlankIsFirst = false,
        wordChips = listOf("单位:dānwèi", "能力:nénglì", "看重:kànzhòng", "用人:Yòngrén", "应聘者:yìngpìnzhě", "的:de", "实践:shíjiàn", "很:hěn"),
        correctAnswer = "用人,单位,很,看重,应聘者,的,实践,能力",
        audioToSpeak = "用人单位很看重应聘者的实践能力"
    ),
    Exercise(
        id = "u198_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这批货物是直接从厂家发货的",
        targetPinyin = "Zhè pī huòwù shì zhíjiē cóng chǎngjiā fāhuò de",
        targetTranslation = "Barang ini dikirim langsung dari pabrik.",
        sentenceWithBlank = "____ 批 货物 是 直接 从 厂家 发货 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "的:de", "直接:zhíjiē", "发货:fāhuò"),
        correctAnswer = "这,的",
        audioToSpeak = "这批货物是直接从厂家发货的"
    ),
    Exercise(
        id = "u198_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "用人单位很看重应聘者的实践能力",
        targetPinyin = "Yòngrén dānwèi hěn kànzhòng yìngpìnzhě de shíjiàn nénglì",
        targetTranslation = "Perusahaan sangat menghargai kemampuan praktik pelamar.",
        sentenceWithBlank = "____ 单位 很 看重 应聘者 的 实践 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("用人:Yòngrén", "能力:nénglì", "单位:dānwèi", "看重:kànzhòng"),
        correctAnswer = "用人,能力",
        audioToSpeak = "用人单位很看重应聘者的实践能力"
    ),
    Exercise(
        id = "u198_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂家",
        targetPinyin = "chǎngjiā",
        targetTranslation = "pabrik / produsen",
        correctAnswer = "pabrik / produsen",
        audioToSpeak = "厂家",
        pictureOptions = listOf(
            PictureOption("u198_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u198_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u198_s3_p1_opt1_1", "pabrik / produsen", "", R.drawable.art_work_office, true),
            PictureOption("u198_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u198_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用人",
        targetPinyin = "yòngrén",
        targetTranslation = "mempekerjakan",
        correctAnswer = "mempekerjakan",
        audioToSpeak = "用人",
        pictureOptions = listOf(
            PictureOption("u198_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u198_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u198_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u198_s3_p1_opt2_1", "mempekerjakan", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u198_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补课",
        targetPinyin = "bǔkè",
        targetTranslation = "les tambahan",
        correctAnswer = "les tambahan",
        audioToSpeak = "补课",
        pictureOptions = listOf(
            PictureOption("u198_s3_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u198_s3_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u198_s3_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u198_s3_p1_q3_pc1_opt4", "les tambahan", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u198_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s3_p1_m3_1", "厂家", "chǎngjiā", "pabrik / produsen"),
            MatchPairItem("u198_s3_p1_m3_2", "用人", "yòngrén", "mempekerjakan"),
            MatchPairItem("u198_s3_p1_m3_3", "补课", "bǔkè", "les tambahan")
        )
    ),

    Exercise(
        id = "u198_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pabrik / produsen",
        sentenceWithBlank = "厂家 (________)",
        targetHanzi = "厂家",
        targetPinyin = "chǎngjiā",
        correctAnswer = "changjia",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "厂家"
    ),

    Exercise(
        id = "u198_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempekerjakan",
        sentenceWithBlank = "用人 (________)",
        targetHanzi = "用人",
        targetPinyin = "yòngrén",
        correctAnswer = "yongren",
        keyboardKeys = listOf("y", "o", "n", "g", "r", "e", "a", "i", "u", "h", "s", "t"),
        audioToSpeak = "用人"
    ),

    Exercise(
        id = "u198_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 批 货物 是 直接 从 厂家 发货 的",
        targetPinyin = "Zhè pī huòwù shì zhíjiē cóng chǎngjiā fāhuò de",
        targetTranslation = "Barang ini dikirim langsung dari pabrik.",
        correctAnswer = "Barang ini dikirim langsung dari pabrik.",
        audioToSpeak = "这批货物是直接从厂家发货的",
        options = listOf(
            "Barang ini dikirim langsung dari pabrik.",
            "Hari libur pintu masuk tempat wisata sering sangat padat.",
            "Perusahaan sangat menghargai kemampuan praktik pelamar.",
            "Karena izin sakit dia perlu kelas pengganti di akhir pekan."
        )
    ),

    Exercise(
        id = "u198_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "用人 单位 很 看重 应聘者 的 实践 能力",
        targetPinyin = "Yòngrén dānwèi hěn kànzhòng yìngpìnzhě de shíjiàn nénglì",
        targetTranslation = "Perusahaan sangat menghargai kemampuan praktik pelamar.",
        correctAnswer = "Perusahaan sangat menghargai kemampuan praktik pelamar.",
        illustrationRes = 0,
        audioToSpeak = "用人单位很看重应聘者的实践能力",
        options = listOf(
            "Perusahaan sangat menghargai kemampuan praktik pelamar.",
            "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit.",
            "Daya ingatnya sungguh menakjubkan.",
            "Iklim musim dingin di utara cukup kering."
        )
    ),

    Exercise(
        id = "u198_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barang ini dikirim langsung dari pabrik.",
        targetHanzi = "这 批 货物 是 直接 从 厂家 发货 的",
        targetPinyin = "Zhè pī huòwù shì zhíjiē cóng chǎngjiā fāhuò de",
        wordChips = listOf("这:Zhè", "直接:zhíjiē", "发货:fāhuò", "货物:huòwù", "批:pī", "厂家:chǎngjiā", "从:cóng", "是:shì", "的:de"),
        correctAnswer = "这,批,货物,是,直接,从,厂家,发货,的",
        illustrationRes = 0,
        audioToSpeak = "这批货物是直接从厂家发货的"
    ),

    Exercise(
        id = "u198_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan sangat menghargai kemampuan praktik pelamar.",
        targetHanzi = "用人 单位 很 看重 应聘者 的 实践 能力",
        targetPinyin = "Yòngrén dānwèi hěn kànzhòng yìngpìnzhě de shíjiàn nénglì",
        wordChips = listOf("单位:dānwèi", "能力:nénglì", "看重:kànzhòng", "用人:Yòngrén", "应聘者:yìngpìnzhě", "的:de", "实践:shíjiàn", "很:hěn"),
        correctAnswer = "用人,单位,很,看重,应聘者,的,实践,能力",
        audioToSpeak = "用人单位很看重应聘者的实践能力"
    )
)

val bab198Stage3Part2Exercises = listOf(
    Exercise(
        id = "u198_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用人",
        targetPinyin = "yòngrén",
        targetTranslation = "mempekerjakan",
        correctAnswer = "mempekerjakan",
        audioToSpeak = "用人",
        pictureOptions = listOf(
            PictureOption("u198_s3_p2_opt1_1", "mempekerjakan", "", R.drawable.art_work_office, true),
            PictureOption("u198_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u198_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u198_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u198_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补课",
        targetPinyin = "bǔkè",
        targetTranslation = "les tambahan",
        correctAnswer = "les tambahan",
        audioToSpeak = "补课",
        pictureOptions = listOf(
            PictureOption("u198_s3_p2_opt2_1", "les tambahan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u198_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u198_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u198_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u198_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂家",
        targetPinyin = "chǎngjiā",
        targetTranslation = "pabrik / produsen",
        correctAnswer = "pabrik / produsen",
        audioToSpeak = "厂家",
        pictureOptions = listOf(
            PictureOption("u198_s3_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u198_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u198_s3_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u198_s3_p2_q3_pc1_opt3", "pabrik / produsen", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u198_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s3_p2_m3_1", "厂家", "chǎngjiā", "pabrik / produsen"),
            MatchPairItem("u198_s3_p2_m3_2", "用人", "yòngrén", "mempekerjakan"),
            MatchPairItem("u198_s3_p2_m3_3", "补课", "bǔkè", "les tambahan")
        )
    ),

    Exercise(
        id = "u198_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempekerjakan",
        sentenceWithBlank = "用人 (________)",
        targetHanzi = "用人",
        targetPinyin = "yòngrén",
        correctAnswer = "yongren",
        keyboardKeys = listOf("y", "o", "n", "g", "r", "e", "a", "i", "u", "h", "s", "t"),
        audioToSpeak = "用人"
    ),

    Exercise(
        id = "u198_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "les tambahan",
        sentenceWithBlank = "补课 (________)",
        targetHanzi = "补课",
        targetPinyin = "bǔkè",
        correctAnswer = "buke",
        keyboardKeys = listOf("b", "u", "k", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "补课"
    ),

    Exercise(
        id = "u198_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 生病 请假 他 周末 需要 补课",
        targetPinyin = "Yīnwèi shēngbìng qǐngjià tā zhōumò xūyào bǔkè",
        targetTranslation = "Karena izin sakit dia perlu kelas pengganti di akhir pekan.",
        correctAnswer = "Karena izin sakit dia perlu kelas pengganti di akhir pekan.",
        audioToSpeak = "因为生病请假他周末需要补课",
        options = listOf(
            "Karena izin sakit dia perlu kelas pengganti di akhir pekan.",
            "Barang ini dikirim langsung dari pabrik.",
            "Perusahaan sangat menghargai kemampuan praktik pelamar.",
            "Masalah kualitas produk bisa hubungi layanan purna jual pabrik."
        )
    ),

    Exercise(
        id = "u198_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "产品 质量 问题 可以 联系 厂家 售后",
        targetPinyin = "Chǎnpǐn zhìliàng wèntí kěyǐ liánxì chǎngjiā shòuhòu",
        targetTranslation = "Masalah kualitas produk bisa hubungi layanan purna jual pabrik.",
        correctAnswer = "Masalah kualitas produk bisa hubungi layanan purna jual pabrik.",
        illustrationRes = 0,
        audioToSpeak = "产品质量问题可以联系厂家售后",
        options = listOf(
            "Masalah kualitas produk bisa hubungi layanan purna jual pabrik.",
            "Daya ingatnya sungguh menakjubkan.",
            "Iklim musim dingin di utara cukup kering.",
            "Cuaca kering ingatlah banyak minum air."
        )
    ),

    Exercise(
        id = "u198_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena izin sakit dia perlu kelas pengganti di akhir pekan.",
        targetHanzi = "因为 生病 请假 他 周末 需要 补课",
        targetPinyin = "Yīnwèi shēngbìng qǐngjià tā zhōumò xūyào bǔkè",
        wordChips = listOf("周末:zhōumò", "因为:Yīnwèi", "生病:shēngbìng", "请假:qǐngjià", "补课:bǔkè", "他:tā", "需要:xūyào"),
        correctAnswer = "因为,生病,请假,他,周末,需要,补课",
        illustrationRes = 0,
        audioToSpeak = "因为生病请假他周末需要补课"
    ),

    Exercise(
        id = "u198_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah kualitas produk bisa hubungi layanan purna jual pabrik.",
        targetHanzi = "产品 质量 问题 可以 联系 厂家 售后",
        targetPinyin = "Chǎnpǐn zhìliàng wèntí kěyǐ liánxì chǎngjiā shòuhòu",
        wordChips = listOf("联系:liánxì", "可以:kěyǐ", "问题:wèntí", "产品:Chǎnpǐn", "售后:shòuhòu", "质量:zhìliàng", "厂家:chǎngjiā"),
        correctAnswer = "产品,质量,问题,可以,联系,厂家,售后",
        audioToSpeak = "产品质量问题可以联系厂家售后"
    )
)
