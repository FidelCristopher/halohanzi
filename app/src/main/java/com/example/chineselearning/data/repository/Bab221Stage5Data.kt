package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab221Stage5Part1Exercises = listOf(
    Exercise(
        id = "u221_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的设计方案得到了客户的高度认可",
        targetPinyin = "Tā de shèjì fāng’àn dédào le kèhù de gāodù rènkě",
        targetTranslation = "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
        dialogueSpeakerText = "未经许可请勿在展厅内拍照",
        dialogueSpeakerPinyin = "Wèijīng xǔkě qǐng wù zài zhǎntīng nèi pāizhào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "方案:fāng’àn", "得到:dédào", "她:Tā", "设计:shèjì", "认可:rènkě", "了:le", "高度:gāodù", "客户:kèhù", "的:de"),
        correctAnswer = "她,的,设计,方案,得到,了,客户,的,高度,认可",
        audioToSpeak = "她的设计方案得到了客户的高度认可"
    ),
    Exercise(
        id = "u221_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "未经许可请勿在展厅内拍照",
        targetPinyin = "Wèijīng xǔkě qǐng wù zài zhǎntīng nèi pāizhào",
        targetTranslation = "Tanpa izin dilarang memotret di dalam ruang pameran.",
        dialogueSpeakerText = "她的设计方案得到了客户的高度认可",
        dialogueSpeakerPinyin = "Tā de shèjì fāng’àn dédào le kèhù de gāodù rènkě",
        dialogueBlankIsFirst = false,
        wordChips = listOf("勿:wù", "拍照:pāizhào", "许可:xǔkě", "在:zài", "内:nèi", "请:qǐng", "未经:Wèijīng", "展厅:zhǎntīng"),
        correctAnswer = "未经,许可,请,勿,在,展厅,内,拍照",
        audioToSpeak = "未经许可请勿在展厅内拍照"
    ),
    Exercise(
        id = "u221_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的设计方案得到了客户的高度认可",
        targetPinyin = "Tā de shèjì fāng’àn dédào le kèhù de gāodù rènkě",
        targetTranslation = "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
        sentenceWithBlank = "____ 的 设计 方案 得到 了 客户 的 高度 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "认可:rènkě", "的:de", "方案:fāng’àn"),
        correctAnswer = "她,认可",
        audioToSpeak = "她的设计方案得到了客户的高度认可"
    ),
    Exercise(
        id = "u221_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "未经许可请勿在展厅内拍照",
        targetPinyin = "Wèijīng xǔkě qǐng wù zài zhǎntīng nèi pāizhào",
        targetTranslation = "Tanpa izin dilarang memotret di dalam ruang pameran.",
        sentenceWithBlank = "____ 许可 请 勿 在 展厅 内 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("未经:Wèijīng", "拍照:pāizhào", "勿:wù", "许可:xǔkě"),
        correctAnswer = "未经,拍照",
        audioToSpeak = "未经许可请勿在展厅内拍照"
    ),
    Exercise(
        id = "u221_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认可",
        targetPinyin = "rènkě",
        targetTranslation = "mengakui / menyetujui",
        correctAnswer = "mengakui / menyetujui",
        audioToSpeak = "认可",
        pictureOptions = listOf(
            PictureOption("u221_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u221_s5_p1_opt1_1", "mengakui / menyetujui", "", R.drawable.art_pos_right, true),
            PictureOption("u221_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u221_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u221_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "许可",
        targetPinyin = "xǔkě",
        targetTranslation = "izin / mengizinkan",
        correctAnswer = "izin / mengizinkan",
        audioToSpeak = "许可",
        pictureOptions = listOf(
            PictureOption("u221_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u221_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u221_s5_p1_opt2_1", "izin / mengizinkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u221_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u221_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一再",
        targetPinyin = "yízài",
        targetTranslation = "berulang kali",
        correctAnswer = "berulang kali",
        audioToSpeak = "一再",
        pictureOptions = listOf(
            PictureOption("u221_s5_p1_q3_pc1_opt3", "berulang kali", "", R.drawable.art_edu_school, true),
            PictureOption("u221_s5_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u221_s5_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u221_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u221_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s5_p1_m3_1", "认可", "rènkě", "mengakui / menyetujui"),
            MatchPairItem("u221_s5_p1_m3_2", "许可", "xǔkě", "izin / mengizinkan"),
            MatchPairItem("u221_s5_p1_m3_3", "一再", "yízài", "berulang kali")
        )
    ),

    Exercise(
        id = "u221_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengakui / menyetujui",
        sentenceWithBlank = "认可 (________)",
        targetHanzi = "认可",
        targetPinyin = "rènkě",
        correctAnswer = "renke",
        keyboardKeys = listOf("r", "e", "n", "k", "a", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "认可"
    ),

    Exercise(
        id = "u221_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "izin / mengizinkan",
        sentenceWithBlank = "许可 (________)",
        targetHanzi = "许可",
        targetPinyin = "xǔkě",
        correctAnswer = "xuke",
        keyboardKeys = listOf("x", "u", "k", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "许可"
    ),

    Exercise(
        id = "u221_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 设计 方案 得到 了 客户 的 高度 认可",
        targetPinyin = "Tā de shèjì fāng’àn dédào le kèhù de gāodù rènkě",
        targetTranslation = "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
        correctAnswer = "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
        audioToSpeak = "她的设计方案得到了客户的高度认可",
        options = listOf(
            "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
            "Daya tahan baterai ini sangat awet.",
            "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
            "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput."
        )
    ),

    Exercise(
        id = "u221_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "未经 许可 请 勿 在 展厅 内 拍照",
        targetPinyin = "Wèijīng xǔkě qǐng wù zài zhǎntīng nèi pāizhào",
        targetTranslation = "Tanpa izin dilarang memotret di dalam ruang pameran.",
        correctAnswer = "Tanpa izin dilarang memotret di dalam ruang pameran.",
        illustrationRes = 0,
        audioToSpeak = "未经许可请勿在展厅内拍照",
        options = listOf(
            "Tanpa izin dilarang memotret di dalam ruang pameran.",
            "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan.",
            "Bekerja keras pada akhirnya akan meraih pengakuan semua orang.",
            "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini."
        )
    ),

    Exercise(
        id = "u221_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
        targetHanzi = "她 的 设计 方案 得到 了 客户 的 高度 认可",
        targetPinyin = "Tā de shèjì fāng’àn dédào le kèhù de gāodù rènkě",
        wordChips = listOf("的:de", "方案:fāng’àn", "得到:dédào", "她:Tā", "设计:shèjì", "认可:rènkě", "了:le", "高度:gāodù", "客户:kèhù", "的:de"),
        correctAnswer = "她,的,设计,方案,得到,了,客户,的,高度,认可",
        illustrationRes = 0,
        audioToSpeak = "她的设计方案得到了客户的高度认可"
    ),

    Exercise(
        id = "u221_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanpa izin dilarang memotret di dalam ruang pameran.",
        targetHanzi = "未经 许可 请 勿 在 展厅 内 拍照",
        targetPinyin = "Wèijīng xǔkě qǐng wù zài zhǎntīng nèi pāizhào",
        wordChips = listOf("勿:wù", "拍照:pāizhào", "许可:xǔkě", "在:zài", "内:nèi", "请:qǐng", "未经:Wèijīng", "展厅:zhǎntīng"),
        correctAnswer = "未经,许可,请,勿,在,展厅,内,拍照",
        audioToSpeak = "未经许可请勿在展厅内拍照"
    )
)

val bab221Stage5Part2Exercises = listOf(
    Exercise(
        id = "u221_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "许可",
        targetPinyin = "xǔkě",
        targetTranslation = "izin / mengizinkan",
        correctAnswer = "izin / mengizinkan",
        audioToSpeak = "许可",
        pictureOptions = listOf(
            PictureOption("u221_s5_p2_opt1_1", "izin / mengizinkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u221_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u221_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u221_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u221_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一再",
        targetPinyin = "yízài",
        targetTranslation = "berulang kali",
        correctAnswer = "berulang kali",
        audioToSpeak = "一再",
        pictureOptions = listOf(
            PictureOption("u221_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u221_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u221_s5_p2_opt2_1", "berulang kali", "", R.drawable.art_edu_school, true),
            PictureOption("u221_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u221_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认可",
        targetPinyin = "rènkě",
        targetTranslation = "mengakui / menyetujui",
        correctAnswer = "mengakui / menyetujui",
        audioToSpeak = "认可",
        pictureOptions = listOf(
            PictureOption("u221_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u221_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u221_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u221_s5_p2_q3_pc1_opt1", "mengakui / menyetujui", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u221_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s5_p2_m3_1", "认可", "rènkě", "mengakui / menyetujui"),
            MatchPairItem("u221_s5_p2_m3_2", "许可", "xǔkě", "izin / mengizinkan"),
            MatchPairItem("u221_s5_p2_m3_3", "一再", "yízài", "berulang kali")
        )
    ),

    Exercise(
        id = "u221_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "izin / mengizinkan",
        sentenceWithBlank = "许可 (________)",
        targetHanzi = "许可",
        targetPinyin = "xǔkě",
        correctAnswer = "xuke",
        keyboardKeys = listOf("x", "u", "k", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "许可"
    ),

    Exercise(
        id = "u221_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berulang kali",
        sentenceWithBlank = "一再 (________)",
        targetHanzi = "一再",
        targetPinyin = "yízài",
        correctAnswer = "yizai",
        keyboardKeys = listOf("y", "i", "z", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "一再"
    ),

    Exercise(
        id = "u221_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 一再 叮嘱 我 出门 一定 要 注意 安全",
        targetPinyin = "Māma yízài dīngzhǔ wǒ chūmén yídìng yào zhùyì ānquán",
        targetTranslation = "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan.",
        correctAnswer = "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan.",
        audioToSpeak = "妈妈一再叮嘱我出门一定要注意安全",
        options = listOf(
            "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan.",
            "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
            "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
            "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu."
        )
    ),

    Exercise(
        id = "u221_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "努力 工作 终 会 赢得 大家 的 认可",
        targetPinyin = "Nǔlì gōngzuò zhōng huì yíngdé dàjiā de rènkě",
        targetTranslation = "Bekerja keras pada akhirnya akan meraih pengakuan semua orang.",
        correctAnswer = "Bekerja keras pada akhirnya akan meraih pengakuan semua orang.",
        illustrationRes = 0,
        audioToSpeak = "努力工作终会赢得大家的认可",
        options = listOf(
            "Bekerja keras pada akhirnya akan meraih pengakuan semua orang.",
            "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan.",
            "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini.",
            "Kemacetan menghambat waktu kami selama setengah jam."
        )
    ),

    Exercise(
        id = "u221_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan.",
        targetHanzi = "妈妈 一再 叮嘱 我 出门 一定 要 注意 安全",
        targetPinyin = "Māma yízài dīngzhǔ wǒ chūmén yídìng yào zhùyì ānquán",
        wordChips = listOf("妈妈:Māma", "要:yào", "安全:ānquán", "一再:yízài", "出门:chūmén", "我:wǒ", "一定:yídìng", "注意:zhùyì", "叮嘱:dīngzhǔ"),
        correctAnswer = "妈妈,一再,叮嘱,我,出门,一定,要,注意,安全",
        illustrationRes = 0,
        audioToSpeak = "妈妈一再叮嘱我出门一定要注意安全"
    ),

    Exercise(
        id = "u221_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bekerja keras pada akhirnya akan meraih pengakuan semua orang.",
        targetHanzi = "努力 工作 终 会 赢得 大家 的 认可",
        targetPinyin = "Nǔlì gōngzuò zhōng huì yíngdé dàjiā de rènkě",
        wordChips = listOf("的:de", "努力:Nǔlì", "大家:dàjiā", "工作:gōngzuò", "认可:rènkě", "终:zhōng", "会:huì", "赢得:yíngdé"),
        correctAnswer = "努力,工作,终,会,赢得,大家,的,认可",
        audioToSpeak = "努力工作终会赢得大家的认可"
    )
)
