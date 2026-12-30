package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 273 - Stage 3: Serangkaian, Sejenis & Sesaat Angin
 * Kosakata: 一系列 (yíxìliè), 同类 (tónglèi), 一阵 (yízhèn)
 */

val bab273Stage3Part1Exercises = listOf(
    Exercise(
        id = "u273_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校为新生安排了一系列迎新活动",
        targetPinyin = "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng",
        targetTranslation = "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.",
        dialogueSpeakerText = "这款笔记本电脑在同类产品中很轻薄",
        dialogueSpeakerPinyin = "Zhèkuǎn bǐjìběn diànnǎo zài tónglèi chǎnpǐn zhōnghěn qīngbáo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一系列:yíxìliè", "学校:Xuéxiào", "活动:huódòng", "了:le", "安排:ānpái", "迎新:yíngxīn", "为:wèi", "新生:xīnshēng"),
        correctAnswer = "学校,为,新生,安排,了,一系列,迎新,活动",
        audioToSpeak = "学校为新生安排了一系列迎新活动。"
    ),
    Exercise(
        id = "u273_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这款笔记本电脑在同类产品中很轻薄",
        targetPinyin = "Zhèkuǎn bǐjìběn diànnǎo zài tónglèi chǎnpǐn zhōnghěn qīngbáo",
        targetTranslation = "Laptop ini sangat tipis dan ringan di antara produk sejenis.",
        dialogueSpeakerText = "学校为新生安排了一系列迎新活动",
        dialogueSpeakerPinyin = "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("产品:chǎnpǐn", "电脑:diànnǎo", "中很:zhōnghěn", "这款:Zhèkuǎn", "同类:tónglèi", "轻薄:qīngbáo", "在:zài", "笔记本:bǐjìběn"),
        correctAnswer = "这款,笔记本,电脑,在,同类,产品,中很,轻薄",
        audioToSpeak = "这款笔记本电脑在同类产品中很轻薄。"
    ),
    Exercise(
        id = "u273_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校为新生安排了一系列迎新活动",
        targetPinyin = "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng",
        targetTranslation = "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.",
        sentenceWithBlank = "____ 为 新生 安排 了 一系列 迎新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "活动:huódòng", "一系列:yíxìliè", "了:le"),
        correctAnswer = "学校,活动",
        audioToSpeak = "学校为新生安排了一系列迎新活动。"
    ),
    Exercise(
        id = "u273_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这款笔记本电脑在同类产品中很轻薄",
        targetPinyin = "Zhèkuǎn bǐjìběn diànnǎo zài tónglèi chǎnpǐn zhōnghěn qīngbáo",
        targetTranslation = "Laptop ini sangat tipis dan ringan di antara produk sejenis.",
        sentenceWithBlank = "____ 笔记本 电脑 在 同类 产品 中很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这款:Zhèkuǎn", "轻薄:qīngbáo", "产品:chǎnpǐn", "电脑:diànnǎo"),
        correctAnswer = "这款,轻薄",
        audioToSpeak = "这款笔记本电脑在同类产品中很轻薄。"
    ),
    Exercise(
        id = "u273_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一系列",
        targetPinyin = "yíxìliè",
        targetTranslation = "serangkaian",
        correctAnswer = "serangkaian",
        audioToSpeak = "一系列",
        pictureOptions = listOf(
            PictureOption("u273_s3_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u273_s3_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u273_s3_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u273_s3_p1_p1_1", "serangkaian", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u273_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同类",
        targetPinyin = "tónglèi",
        targetTranslation = "sejenis / kategori sama",
        correctAnswer = "sejenis / kategori sama",
        audioToSpeak = "同类",
        pictureOptions = listOf(
            PictureOption("u273_s3_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u273_s3_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u273_s3_p1_p2_1", "sejenis / kategori sama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u273_s3_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u273_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s3_p1_q3_pc1_opt4", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s3_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u273_s3_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u273_s3_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u273_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s3_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u273_s3_p1_q3_pc2_opt2", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s3_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u273_s3_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u273_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s3_p1_q3_1", "一系列", "yíxìliè", "serangkaian"),
            MatchPairItem("u273_s3_p1_q3_2", "同类", "tónglèi", "sejenis / kategori sama"),
            MatchPairItem("u273_s3_p1_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s3_p1_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serangkaian",
        sentenceWithBlank = "一系列 (________)",
        targetHanzi = "一系列",
        targetPinyin = "yíxìliè",
        correctAnswer = "yixilie",
        keyboardKeys = listOf("y", "i", "x", "l", "e", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "一系列"
    ),
    Exercise(
        id = "u273_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejenis / kategori sama",
        sentenceWithBlank = "同类 (________)",
        targetHanzi = "同类",
        targetPinyin = "tónglèi",
        correctAnswer = "tonglei",
        keyboardKeys = listOf("t", "o", "n", "g", "l", "e", "i", "a", "u", "b", "d", "h"),
        audioToSpeak = "同类"
    ),
    Exercise(
        id = "u273_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 为 新生 安排 了 一系列 迎新 活动",
        targetPinyin = "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng",
        targetTranslation = "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.",
        options = listOf(
            "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.",
        audioToSpeak = "学校为新生安排了一系列迎新活动。"
    ),
    Exercise(
        id = "u273_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 笔记本 电脑 在 同类 产品 中很 轻薄",
        targetPinyin = "Zhèkuǎn bǐjìběn diànnǎo zài tónglèi chǎnpǐn zhōnghěn qīngbáo",
        targetTranslation = "Laptop ini sangat tipis dan ringan di antara produk sejenis.",
        options = listOf(
            "Laptop ini sangat tipis dan ringan di antara produk sejenis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Laptop ini sangat tipis dan ringan di antara produk sejenis.",
        audioToSpeak = "这款笔记本电脑在同类产品中很轻薄。"
    ),
    Exercise(
        id = "u273_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学校 为 新生 安排 了 一系列 迎新 活动",
        targetPinyin = "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng",
        targetTranslation = "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.",
        sentenceWithBlank = "Sekolah menyiapkan ________ acara penyambutan mahasiswa baru.",
        options = listOf("idiom", "lancar jaya tanpa hambatan", "serangkaian", "serba bisa"),
        correctAnswer = "serangkaian",
        audioToSpeak = "学校为新生安排了一系列迎新活动。"
    ),
    Exercise(
        id = "u273_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.",
        targetHanzi = "学校 为 新生 安排 了 一系列 迎新 活动",
        targetPinyin = "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng",
        wordChips = listOf("一系列:yíxìliè", "学校:Xuéxiào", "活动:huódòng", "了:le", "安排:ānpái", "迎新:yíngxīn", "为:wèi", "新生:xīnshēng"),
        correctAnswer = "学校,为,新生,安排,了,一系列,迎新,活动",
        illustrationRes = 0,
        audioToSpeak = "学校为新生安排了一系列迎新活动。"
    ),
    Exercise(
        id = "u273_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Laptop ini sangat tipis dan ringan di antara produk sejenis.",
        targetHanzi = "这款 笔记本 电脑 在 同类 产品 中很 轻薄",
        targetPinyin = "Zhèkuǎn bǐjìběn diànnǎo zài tónglèi chǎnpǐn zhōnghěn qīngbáo",
        wordChips = listOf("产品:chǎnpǐn", "电脑:diànnǎo", "中很:zhōnghěn", "这款:Zhèkuǎn", "同类:tónglèi", "轻薄:qīngbáo", "在:zài", "笔记本:bǐjìběn"),
        correctAnswer = "这款,笔记本,电脑,在,同类,产品,中很,轻薄",
        audioToSpeak = "这款笔记本电脑在同类产品中很轻薄。"
    )
)

val bab273Stage3Part2Exercises = listOf(
    Exercise(
        id = "u273_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同类",
        targetPinyin = "tónglèi",
        targetTranslation = "sejenis / kategori sama",
        correctAnswer = "sejenis / kategori sama",
        audioToSpeak = "同类",
        pictureOptions = listOf(
            PictureOption("u273_s3_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u273_s3_p2_p1_1", "sejenis / kategori sama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u273_s3_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u273_s3_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u273_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一阵",
        targetPinyin = "yízhèn",
        targetTranslation = "sebentar / seberkas",
        correctAnswer = "sebentar / seberkas",
        audioToSpeak = "一阵",
        pictureOptions = listOf(
            PictureOption("u273_s3_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u273_s3_p2_p2_1", "sebentar / seberkas", "", R.drawable.art_time_clock, true),
            PictureOption("u273_s3_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u273_s3_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u273_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s3_p2_q3_pc1_opt1", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s3_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u273_s3_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u273_s3_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u273_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s3_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u273_s3_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u273_s3_p2_q3_pc2_opt4", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s3_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u273_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s3_p2_q3_1", "同类", "tónglèi", "sejenis / kategori sama"),
            MatchPairItem("u273_s3_p2_q3_2", "一阵", "yízhèn", "sebentar / seberkas"),
            MatchPairItem("u273_s3_p2_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s3_p2_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejenis / kategori sama",
        sentenceWithBlank = "同类 (________)",
        targetHanzi = "同类",
        targetPinyin = "tónglèi",
        correctAnswer = "tonglei",
        keyboardKeys = listOf("t", "o", "n", "g", "l", "e", "i", "a", "u", "b", "d", "h"),
        audioToSpeak = "同类"
    ),
    Exercise(
        id = "u273_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebentar / seberkas",
        sentenceWithBlank = "一阵 (________)",
        targetHanzi = "一阵",
        targetPinyin = "yízhèn",
        correctAnswer = "yizhen",
        keyboardKeys = listOf("y", "i", "z", "h", "e", "n", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "一阵"
    ),
    Exercise(
        id = "u273_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吹来 一阵 清凉的 晚风 大家 觉得 舒服 多了",
        targetPinyin = "Chuīlái yízhèn qīngliángde wǎnfēng dàjiā juéde shūfu duōle",
        targetTranslation = "Berhembus seberkas angin malam yang sejuk, semua merasa jauh lebih nyaman.",
        options = listOf(
            "Berhembus seberkas angin malam yang sejuk, semua merasa jauh lebih nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berhembus seberkas angin malam yang sejuk, semua merasa jauh lebih nyaman.",
        audioToSpeak = "吹来一阵清凉的晚风大家觉得舒服多了。"
    ),
    Exercise(
        id = "u273_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "台上 精彩 表演 赢得 台下 一阵 热烈 掌声",
        targetPinyin = "Táishàng jīngcǎi biǎoyǎn yíngdé táixià yízhèn rèliè zhǎngshēng",
        targetTranslation = "Penampilan memukau di panggung disambut tepuk tangan meriah.",
        options = listOf(
            "Penampilan memukau di panggung disambut tepuk tangan meriah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penampilan memukau di panggung disambut tepuk tangan meriah.",
        audioToSpeak = "台上精彩表演赢得台下一阵热烈掌声。"
    ),
    Exercise(
        id = "u273_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "吹来 一阵 清凉的 晚风 大家 觉得 舒服 多了",
        targetPinyin = "Chuīlái yízhèn qīngliángde wǎnfēng dàjiā juéde shūfu duōle",
        targetTranslation = "Berhembus seberkas angin malam yang sejuk, semua merasa jauh lebih nyaman.",
        sentenceWithBlank = "Arti dari 「同类」 adalah ________.",
        options = listOf("serba bisa", "lancar jaya tanpa hambatan", "idiom", "sejenis"),
        correctAnswer = "sejenis",
        audioToSpeak = "吹来一阵清凉的晚风大家觉得舒服多了。"
    ),
    Exercise(
        id = "u273_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berhembus seberkas angin malam yang sejuk, semua merasa jauh lebih nyaman.",
        targetHanzi = "吹来 一阵 清凉的 晚风 大家 觉得 舒服 多了",
        targetPinyin = "Chuīlái yízhèn qīngliángde wǎnfēng dàjiā juéde shūfu duōle",
        wordChips = listOf("清凉的:qīngliángde", "晚风:wǎnfēng", "觉得:juéde", "舒服:shūfu", "吹来:Chuīlái", "一阵:yízhèn", "多了:duōle", "大家:dàjiā"),
        correctAnswer = "吹来,一阵,清凉的,晚风,大家,觉得,舒服,多了",
        illustrationRes = 0,
        audioToSpeak = "吹来一阵清凉的晚风大家觉得舒服多了。"
    ),
    Exercise(
        id = "u273_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Penampilan memukau di panggung disambut tepuk tangan meriah.",
        targetHanzi = "台上 精彩 表演 赢得 台下 一阵 热烈 掌声",
        targetPinyin = "Táishàng jīngcǎi biǎoyǎn yíngdé táixià yízhèn rèliè zhǎngshēng",
        wordChips = listOf("一阵:yízhèn", "台下:táixià", "台上:Táishàng", "表演:biǎoyǎn", "赢得:yíngdé", "热烈:rèliè", "精彩:jīngcǎi", "掌声:zhǎngshēng"),
        correctAnswer = "台上,精彩,表演,赢得,台下,一阵,热烈,掌声",
        audioToSpeak = "台上精彩表演赢得台下一阵热烈掌声。"
    )
)
