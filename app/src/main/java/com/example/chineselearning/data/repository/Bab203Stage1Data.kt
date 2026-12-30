package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab203Stage1Part1Exercises = listOf(
    Exercise(
        id = "u203_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请大家自觉遵守公共场所秩序",
        targetPinyin = "Qǐng dàjiā zìjué zūnshǒu gōnggòng chǎngsuǒ zhìxù",
        targetTranslation = "Mohon semua sadar mematuhi ketertiban tempat umum.",
        dialogueSpeakerText = "乘客们正在有序地排队上车",
        dialogueSpeakerPinyin = "Chéngkè men zhèngzài yǒuxù de páiduì shàngchē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "公共:gōnggòng", "场所:chǎngsuǒ", "自觉:zìjué", "秩序:zhìxù", "遵守:zūnshǒu"),
        correctAnswer = "请,大家,自觉,遵守,公共,场所,秩序",
        audioToSpeak = "请大家自觉遵守公共场所秩序"
    ),
    Exercise(
        id = "u203_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "乘客们正在有序地排队上车",
        targetPinyin = "Chéngkè men zhèngzài yǒuxù de páiduì shàngchē",
        targetTranslation = "Para penumpang sedang mengantre naik kendaraan dengan tertib.",
        dialogueSpeakerText = "请大家自觉遵守公共场所秩序",
        dialogueSpeakerPinyin = "Qǐng dàjiā zìjué zūnshǒu gōnggòng chǎngsuǒ zhìxù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("地:de", "乘客:Chéngkè", "排队:páiduì", "有序:yǒuxù", "正在:zhèngzài", "上车:shàngchē", "们:men"),
        correctAnswer = "乘客,们,正在,有序,地,排队,上车",
        audioToSpeak = "乘客们正在有序地排队上车"
    ),
    Exercise(
        id = "u203_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请大家自觉遵守公共场所秩序",
        targetPinyin = "Qǐng dàjiā zìjué zūnshǒu gōnggòng chǎngsuǒ zhìxù",
        targetTranslation = "Mohon semua sadar mematuhi ketertiban tempat umum.",
        sentenceWithBlank = "____ 大家 自觉 遵守 公共 场所 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "秩序:zhìxù", "大家:dàjiā", "公共:gōnggòng"),
        correctAnswer = "请,秩序",
        audioToSpeak = "请大家自觉遵守公共场所秩序"
    ),
    Exercise(
        id = "u203_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "乘客们正在有序地排队上车",
        targetPinyin = "Chéngkè men zhèngzài yǒuxù de páiduì shàngchē",
        targetTranslation = "Para penumpang sedang mengantre naik kendaraan dengan tertib.",
        sentenceWithBlank = "____ 们 正在 有序 地 排队 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("乘客:Chéngkè", "上车:shàngchē", "地:de", "排队:páiduì"),
        correctAnswer = "乘客,上车",
        audioToSpeak = "乘客们正在有序地排队上车"
    ),
    Exercise(
        id = "u203_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秩序",
        targetPinyin = "zhìxù",
        targetTranslation = "ketertiban / tatanan",
        correctAnswer = "ketertiban / tatanan",
        audioToSpeak = "秩序",
        pictureOptions = listOf(
            PictureOption("u203_s1_p1_opt1_1", "ketertiban / tatanan", "", R.drawable.art_rel_care, true),
            PictureOption("u203_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u203_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u203_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u203_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有序",
        targetPinyin = "yǒuxù",
        targetTranslation = "teratur / tertib",
        correctAnswer = "teratur / tertib",
        audioToSpeak = "有序",
        pictureOptions = listOf(
            PictureOption("u203_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u203_s1_p1_opt2_1", "teratur / tertib", "", R.drawable.art_etq_gift, true),
            PictureOption("u203_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u203_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u203_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维护",
        targetPinyin = "wéihù",
        targetTranslation = "menjaga / memelihara",
        correctAnswer = "menjaga / memelihara",
        audioToSpeak = "维护",
        pictureOptions = listOf(
            PictureOption("u203_s1_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u203_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u203_s1_p1_q3_pc1_opt1", "menjaga / memelihara", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u203_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u203_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s1_p1_m3_1", "秩序", "zhìxù", "ketertiban / tatanan"),
            MatchPairItem("u203_s1_p1_m3_2", "有序", "yǒuxù", "teratur / tertib"),
            MatchPairItem("u203_s1_p1_m3_3", "维护", "wéihù", "menjaga / memelihara")
        )
    ),

    Exercise(
        id = "u203_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketertiban / tatanan",
        sentenceWithBlank = "秩序 (________)",
        targetHanzi = "秩序",
        targetPinyin = "zhìxù",
        correctAnswer = "zhixu",
        keyboardKeys = listOf("z", "h", "i", "x", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "秩序"
    ),

    Exercise(
        id = "u203_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teratur / tertib",
        sentenceWithBlank = "有序 (________)",
        targetHanzi = "有序",
        targetPinyin = "yǒuxù",
        correctAnswer = "youxu",
        keyboardKeys = listOf("y", "o", "u", "x", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "有序"
    ),

    Exercise(
        id = "u203_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 自觉 遵守 公共 场所 秩序",
        targetPinyin = "Qǐng dàjiā zìjué zūnshǒu gōnggòng chǎngsuǒ zhìxù",
        targetTranslation = "Mohon semua sadar mematuhi ketertiban tempat umum.",
        correctAnswer = "Mohon semua sadar mematuhi ketertiban tempat umum.",
        audioToSpeak = "请大家自觉遵守公共场所秩序",
        options = listOf(
            "Mohon semua sadar mematuhi ketertiban tempat umum.",
            "Menghadapi keadaan darurat bisa menghubungi pihak kepolisian.",
            "Badan meteorologi mengeluarkan peringatan biru topan.",
            "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat."
        )
    ),

    Exercise(
        id = "u203_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "乘客 们 正在 有序 地 排队 上车",
        targetPinyin = "Chéngkè men zhèngzài yǒuxù de páiduì shàngchē",
        targetTranslation = "Para penumpang sedang mengantre naik kendaraan dengan tertib.",
        correctAnswer = "Para penumpang sedang mengantre naik kendaraan dengan tertib.",
        illustrationRes = 0,
        audioToSpeak = "乘客们正在有序地排队上车",
        options = listOf(
            "Para penumpang sedang mengantre naik kendaraan dengan tertib.",
            "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat.",
            "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
            "Mati lampu barusan membuat lokasi sempat kacau sebentar."
        )
    ),

    Exercise(
        id = "u203_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon semua sadar mematuhi ketertiban tempat umum.",
        targetHanzi = "请 大家 自觉 遵守 公共 场所 秩序",
        targetPinyin = "Qǐng dàjiā zìjué zūnshǒu gōnggòng chǎngsuǒ zhìxù",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "公共:gōnggòng", "场所:chǎngsuǒ", "自觉:zìjué", "秩序:zhìxù", "遵守:zūnshǒu"),
        correctAnswer = "请,大家,自觉,遵守,公共,场所,秩序",
        illustrationRes = 0,
        audioToSpeak = "请大家自觉遵守公共场所秩序"
    ),

    Exercise(
        id = "u203_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para penumpang sedang mengantre naik kendaraan dengan tertib.",
        targetHanzi = "乘客 们 正在 有序 地 排队 上车",
        targetPinyin = "Chéngkè men zhèngzài yǒuxù de páiduì shàngchē",
        wordChips = listOf("地:de", "乘客:Chéngkè", "排队:páiduì", "有序:yǒuxù", "正在:zhèngzài", "上车:shàngchē", "们:men"),
        correctAnswer = "乘客,们,正在,有序,地,排队,上车",
        audioToSpeak = "乘客们正在有序地排队上车"
    )
)

val bab203Stage1Part2Exercises = listOf(
    Exercise(
        id = "u203_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有序",
        targetPinyin = "yǒuxù",
        targetTranslation = "teratur / tertib",
        correctAnswer = "teratur / tertib",
        audioToSpeak = "有序",
        pictureOptions = listOf(
            PictureOption("u203_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u203_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u203_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u203_s1_p2_opt1_1", "teratur / tertib", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u203_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维护",
        targetPinyin = "wéihù",
        targetTranslation = "menjaga / memelihara",
        correctAnswer = "menjaga / memelihara",
        audioToSpeak = "维护",
        pictureOptions = listOf(
            PictureOption("u203_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u203_s1_p2_opt2_1", "menjaga / memelihara", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u203_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u203_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u203_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秩序",
        targetPinyin = "zhìxù",
        targetTranslation = "ketertiban / tatanan",
        correctAnswer = "ketertiban / tatanan",
        audioToSpeak = "秩序",
        pictureOptions = listOf(
            PictureOption("u203_s1_p2_q3_pc1_opt4", "ketertiban / tatanan", "", R.drawable.art_rel_care, true),
            PictureOption("u203_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u203_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u203_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u203_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s1_p2_m3_1", "秩序", "zhìxù", "ketertiban / tatanan"),
            MatchPairItem("u203_s1_p2_m3_2", "有序", "yǒuxù", "teratur / tertib"),
            MatchPairItem("u203_s1_p2_m3_3", "维护", "wéihù", "menjaga / memelihara")
        )
    ),

    Exercise(
        id = "u203_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teratur / tertib",
        sentenceWithBlank = "有序 (________)",
        targetHanzi = "有序",
        targetPinyin = "yǒuxù",
        correctAnswer = "youxu",
        keyboardKeys = listOf("y", "o", "u", "x", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "有序"
    ),

    Exercise(
        id = "u203_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjaga / memelihara",
        sentenceWithBlank = "维护 (________)",
        targetHanzi = "维护",
        targetPinyin = "wéihù",
        correctAnswer = "weihu",
        keyboardKeys = listOf("w", "e", "i", "h", "u", "a", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "维护"
    ),

    Exercise(
        id = "u203_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 人 都 有 责任 维护 社区 安全",
        targetPinyin = "Měige rén dōu yǒu zérèn wéihù shèqū ānquán",
        targetTranslation = "Setiap orang bertanggung jawab menjaga keamanan lingkungan.",
        correctAnswer = "Setiap orang bertanggung jawab menjaga keamanan lingkungan.",
        audioToSpeak = "每个人都有责任维护社区安全",
        options = listOf(
            "Setiap orang bertanggung jawab menjaga keamanan lingkungan.",
            "Badan meteorologi mengeluarkan peringatan biru topan.",
            "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat.",
            "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi."
        )
    ),

    Exercise(
        id = "u203_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "活动 现场 安排 井然 有序",
        targetPinyin = "Huódòng xiànchǎng ānpái jǐngrán yǒuxù",
        targetTranslation = "Pengaturan lokasi acara sangat rapi dan teratur.",
        correctAnswer = "Pengaturan lokasi acara sangat rapi dan teratur.",
        illustrationRes = 0,
        audioToSpeak = "活动现场安排井然有序",
        options = listOf(
            "Pengaturan lokasi acara sangat rapi dan teratur.",
            "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
            "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
            "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati."
        )
    ),

    Exercise(
        id = "u203_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang bertanggung jawab menjaga keamanan lingkungan.",
        targetHanzi = "每个 人 都 有 责任 维护 社区 安全",
        targetPinyin = "Měige rén dōu yǒu zérèn wéihù shèqū ānquán",
        wordChips = listOf("社区:shèqū", "都:dōu", "每个:Měige", "人:rén", "责任:zérèn", "安全:ānquán", "有:yǒu", "维护:wéihù"),
        correctAnswer = "每个,人,都,有,责任,维护,社区,安全",
        illustrationRes = 0,
        audioToSpeak = "每个人都有责任维护社区安全"
    ),

    Exercise(
        id = "u203_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengaturan lokasi acara sangat rapi dan teratur.",
        targetHanzi = "活动 现场 安排 井然 有序",
        targetPinyin = "Huódòng xiànchǎng ānpái jǐngrán yǒuxù",
        wordChips = listOf("安排:ānpái", "现场:xiànchǎng", "井然:jǐngrán", "活动:Huódòng", "有序:yǒuxù"),
        correctAnswer = "活动,现场,安排,井然,有序",
        audioToSpeak = "活动现场安排井然有序"
    )
)
