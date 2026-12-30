package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 36 - Stage 7: Hilang & Hati-hati
 * Kosakata: 丢 (diū), 小心 (xiǎoxīn)
 */

val bab36Stage7Part1Exercises = listOf(
    Exercise(
        id = "u36_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门保管好东西别丢了",
        targetPinyin = "Chūmén bǎoguǎnhǎo dōngxi biédiū le",
        targetTranslation = "Saat keluar jaga barang baik-baik jangan sampai hilang.",
        dialogueSpeakerText = "地上有水走路小心滑",
        dialogueSpeakerPinyin = "Dìshàng yǒushuǐ zǒulù xiǎoxīn huá",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "保管好:bǎoguǎnhǎo", "出门:Chūmén", "东西:dōngxi", "别丢:biédiū"),
        correctAnswer = "出门,保管好,东西,别丢,了",
        audioToSpeak = "出门保管好东西别丢了。"
    ),
    Exercise(
        id = "u36_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地上有水走路小心滑",
        targetPinyin = "Dìshàng yǒushuǐ zǒulù xiǎoxīn huá",
        targetTranslation = "Di lantai ada air, berjalanlah hati-hati licin.",
        dialogueSpeakerText = "出门保管好东西别丢了",
        dialogueSpeakerPinyin = "Chūmén bǎoguǎnhǎo dōngxi biédiū le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有水:yǒushuǐ", "滑:huá", "走路:zǒulù", "地上:Dìshàng", "小心:xiǎoxīn"),
        correctAnswer = "地上,有水,走路,小心,滑",
        audioToSpeak = "地上有水走路小心滑。"
    ),
    Exercise(
        id = "u36_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门保管好东西别丢了",
        targetPinyin = "Chūmén bǎoguǎnhǎo dōngxi biédiū le",
        targetTranslation = "Saat keluar jaga barang baik-baik jangan sampai hilang.",
        sentenceWithBlank = "____ 保管好 东西 别丢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "了:le", "保管好:bǎoguǎnhǎo", "东西:dōngxi"),
        correctAnswer = "出门,了",
        audioToSpeak = "出门保管好东西别丢了。"
    ),
    Exercise(
        id = "u36_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地上有水走路小心滑",
        targetPinyin = "Dìshàng yǒushuǐ zǒulù xiǎoxīn huá",
        targetTranslation = "Di lantai ada air, berjalanlah hati-hati licin.",
        sentenceWithBlank = "____ 有水 走路 小心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地上:Dìshàng", "滑:huá", "有水:yǒushuǐ", "走路:zǒulù"),
        correctAnswer = "地上,滑",
        audioToSpeak = "地上有水走路小心滑。"
    ),
    Exercise(
        id = "u36_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丢",
        targetPinyin = "diū",
        targetTranslation = "hilang / membuang",
        correctAnswer = "hilang / membuang",
        audioToSpeak = "丢",
        pictureOptions = listOf(
            PictureOption("u36_s7_p1_p1_1", "hilang / membuang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u36_s7_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u36_s7_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u36_s7_p1_p1_3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u36_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小心",
        targetPinyin = "xiǎoxīn",
        targetTranslation = "hati-hati",
        correctAnswer = "hati-hati",
        audioToSpeak = "小心",
        pictureOptions = listOf(
            PictureOption("u36_s7_p1_p2_1", "hati-hati", "", R.drawable.art_work_clipboard, true),
            PictureOption("u36_s7_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u36_s7_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u36_s7_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u36_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s7_p1_q3_pc1_opt3", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s7_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u36_s7_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u36_s7_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u36_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s7_p1_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u36_s7_p1_q3_pc2_opt2", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s7_p1_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u36_s7_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u36_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s7_p1_q3_1", "丢", "diū", "hilang / membuang"),
            MatchPairItem("u36_s7_p1_q3_2", "小心", "xiǎoxīn", "hati-hati"),
            MatchPairItem("u36_s7_p1_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s7_p1_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilang / membuang",
        sentenceWithBlank = "丢 (________)",
        targetHanzi = "丢",
        targetPinyin = "diū",
        correctAnswer = "diu",
        keyboardKeys = listOf("d", "i", "u", "a", "e", "o", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "丢"
    ),
    Exercise(
        id = "u36_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hati-hati",
        sentenceWithBlank = "小心 (________)",
        targetHanzi = "小心",
        targetPinyin = "xiǎoxīn",
        correctAnswer = "xiaoxin",
        keyboardKeys = listOf("x", "i", "a", "o", "n", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "小心"
    ),
    Exercise(
        id = "u36_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 保管好 东西 别丢 了",
        targetPinyin = "Chūmén bǎoguǎnhǎo dōngxi biédiū le",
        targetTranslation = "Saat keluar jaga barang baik-baik jangan sampai hilang.",
        options = listOf(
            "Saat keluar jaga barang baik-baik jangan sampai hilang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat keluar jaga barang baik-baik jangan sampai hilang.",
        audioToSpeak = "出门保管好东西别丢了。"
    ),
    Exercise(
        id = "u36_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地上 有水 走路 小心 滑",
        targetPinyin = "Dìshàng yǒushuǐ zǒulù xiǎoxīn huá",
        targetTranslation = "Di lantai ada air, berjalanlah hati-hati licin.",
        options = listOf(
            "Di lantai ada air, berjalanlah hati-hati licin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di lantai ada air, berjalanlah hati-hati licin.",
        audioToSpeak = "地上有水走路小心滑。"
    ),
    Exercise(
        id = "u36_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 保管好 东西 别丢 了",
        targetPinyin = "Chūmén bǎoguǎnhǎo dōngxi biédiū le",
        targetTranslation = "Saat keluar jaga barang baik-baik jangan sampai hilang.",
        sentenceWithBlank = "Saat keluar jaga barang baik-baik jangan sampai ________.",
        options = listOf("hilang", "tangga", "kompleks perumahan", "di sekitar"),
        correctAnswer = "hilang",
        audioToSpeak = "出门保管好东西别丢了。"
    ),
    Exercise(
        id = "u36_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat keluar jaga barang baik-baik jangan sampai hilang.",
        targetHanzi = "出门 保管好 东西 别丢 了",
        targetPinyin = "Chūmén bǎoguǎnhǎo dōngxi biédiū le",
        wordChips = listOf("了:le", "保管好:bǎoguǎnhǎo", "出门:Chūmén", "东西:dōngxi", "别丢:biédiū"),
        correctAnswer = "出门,保管好,东西,别丢,了",
        illustrationRes = 0,
        audioToSpeak = "出门保管好东西别丢了。"
    ),
    Exercise(
        id = "u36_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di lantai ada air, berjalanlah hati-hati licin.",
        targetHanzi = "地上 有水 走路 小心 滑",
        targetPinyin = "Dìshàng yǒushuǐ zǒulù xiǎoxīn huá",
        wordChips = listOf("有水:yǒushuǐ", "滑:huá", "走路:zǒulù", "地上:Dìshàng", "小心:xiǎoxīn"),
        correctAnswer = "地上,有水,走路,小心,滑",
        audioToSpeak = "地上有水走路小心滑。"
    )
)

val bab36Stage7Part2Exercises = listOf(
    Exercise(
        id = "u36_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丢",
        targetPinyin = "diū",
        targetTranslation = "hilang / membuang",
        correctAnswer = "hilang / membuang",
        audioToSpeak = "丢",
        pictureOptions = listOf(
            PictureOption("u36_s7_p2_p1_1", "hilang / membuang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u36_s7_p2_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u36_s7_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u36_s7_p2_p1_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u36_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小心",
        targetPinyin = "xiǎoxīn",
        targetTranslation = "hati-hati",
        correctAnswer = "hati-hati",
        audioToSpeak = "小心",
        pictureOptions = listOf(
            PictureOption("u36_s7_p2_p2_1", "hati-hati", "", R.drawable.art_tour_travel, true),
            PictureOption("u36_s7_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u36_s7_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u36_s7_p2_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u36_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s7_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s7_p2_q3_pc1_opt4", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s7_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u36_s7_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u36_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s7_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u36_s7_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u36_s7_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u36_s7_p2_q3_pc2_opt4", "kompleks perumahan", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u36_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s7_p2_q3_1", "丢", "diū", "hilang / membuang"),
            MatchPairItem("u36_s7_p2_q3_2", "小心", "xiǎoxīn", "hati-hati"),
            MatchPairItem("u36_s7_p2_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s7_p2_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilang / membuang",
        sentenceWithBlank = "丢 (________)",
        targetHanzi = "丢",
        targetPinyin = "diū",
        correctAnswer = "diu",
        keyboardKeys = listOf("d", "i", "u", "a", "e", "o", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "丢"
    ),
    Exercise(
        id = "u36_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hati-hati",
        sentenceWithBlank = "小心 (________)",
        targetHanzi = "小心",
        targetPinyin = "xiǎoxīn",
        correctAnswer = "xiaoxin",
        keyboardKeys = listOf("x", "i", "a", "o", "n", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "小心"
    ),
    Exercise(
        id = "u36_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 小心 拿好 玻璃杯 别摔 碎了",
        targetPinyin = "Qǐng xiǎoxīn náhǎo bōlibēi biéshuāi suìle",
        targetTranslation = "Tolong pegang gelas kaca dengan hati-hati jangan sampai pecah.",
        options = listOf(
            "Tolong pegang gelas kaca dengan hati-hati jangan sampai pecah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong pegang gelas kaca dengan hati-hati jangan sampai pecah.",
        audioToSpeak = "请小心拿好玻璃杯别摔碎了。"
    ),
    Exercise(
        id = "u36_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "垃圾 请丢进 分类 垃圾桶 共同维护 环境",
        targetPinyin = "Lājī qǐngdiūjìn fēnlèi lājītǒng gòngtóngwéihù huánjìng",
        targetTranslation = "Sampah harap buang ke tempat sampah terpilah demi menjaga lingkungan.",
        options = listOf(
            "Sampah harap buang ke tempat sampah terpilah demi menjaga lingkungan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sampah harap buang ke tempat sampah terpilah demi menjaga lingkungan.",
        audioToSpeak = "垃圾请丢进分类垃圾桶共同维护环境。"
    ),
    Exercise(
        id = "u36_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 小心 拿好 玻璃杯 别摔 碎了",
        targetPinyin = "Qǐng xiǎoxīn náhǎo bōlibēi biéshuāi suìle",
        targetTranslation = "Tolong pegang gelas kaca dengan hati-hati jangan sampai pecah.",
        sentenceWithBlank = "Arti dari 「丢」 adalah ________.",
        options = listOf("hilang", "tangga", "kompleks perumahan", "di sekitar"),
        correctAnswer = "hilang",
        audioToSpeak = "请小心拿好玻璃杯别摔碎了。"
    ),
    Exercise(
        id = "u36_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong pegang gelas kaca dengan hati-hati jangan sampai pecah.",
        targetHanzi = "请 小心 拿好 玻璃杯 别摔 碎了",
        targetPinyin = "Qǐng xiǎoxīn náhǎo bōlibēi biéshuāi suìle",
        wordChips = listOf("拿好:náhǎo", "别摔:biéshuāi", "请:Qǐng", "小心:xiǎoxīn", "碎了:suìle", "玻璃杯:bōlibēi"),
        correctAnswer = "请,小心,拿好,玻璃杯,别摔,碎了",
        illustrationRes = 0,
        audioToSpeak = "请小心拿好玻璃杯别摔碎了。"
    ),
    Exercise(
        id = "u36_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sampah harap buang ke tempat sampah terpilah demi menjaga lingkungan.",
        targetHanzi = "垃圾 请丢进 分类 垃圾桶 共同维护 环境",
        targetPinyin = "Lājī qǐngdiūjìn fēnlèi lājītǒng gòngtóngwéihù huánjìng",
        wordChips = listOf("共同维护:gòngtóngwéihù", "垃圾桶:lājītǒng", "分类:fēnlèi", "环境:huánjìng", "请丢进:qǐngdiūjìn", "垃圾:Lājī"),
        correctAnswer = "垃圾,请丢进,分类,垃圾桶,共同维护,环境",
        audioToSpeak = "垃圾请丢进分类垃圾桶共同维护环境。"
    )
)
