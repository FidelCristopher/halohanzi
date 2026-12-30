package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 258 - Stage 6: Sejenak, Kaisar & Membenci
 * Kosakata: 片刻 (piànkè), 皇帝 (huángdì), 恨 (hèn)
 */

val bab258Stage6Part1Exercises = listOf(
    Exercise(
        id = "u258_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请稍等片刻经理马上就过来见您",
        targetPinyin = "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín",
        targetTranslation = "Mohon tunggu sejenak, manajer segera datang menemui Anda.",
        dialogueSpeakerText = "北京故宫曾是明清两代皇帝的皇宫",
        dialogueSpeakerPinyin = "Běijīng Gùgōng céngshì MíngQīng liǎngdài huángdì de huánggōng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("片刻:piànkè", "过来:guòlái", "经理:jīnglǐ", "见您:jiànnín", "就:jiù", "马上:mǎshàng", "请:Qǐng", "稍等:shāoděng"),
        correctAnswer = "请,稍等,片刻,经理,马上,就,过来,见您",
        audioToSpeak = "请稍等片刻经理马上就过来见您。"
    ),
    Exercise(
        id = "u258_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "北京故宫曾是明清两代皇帝的皇宫",
        targetPinyin = "Běijīng Gùgōng céngshì MíngQīng liǎngdài huángdì de huánggōng",
        targetTranslation = "Kota Terlarang Beijing dulunya adalah istana kaisar Dinasti Ming dan Qing.",
        dialogueSpeakerText = "请稍等片刻经理马上就过来见您",
        dialogueSpeakerPinyin = "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín",
        dialogueBlankIsFirst = false,
        wordChips = listOf("皇宫:huánggōng", "明清:MíngQīng", "两代:liǎngdài", "皇帝:huángdì", "曾是:céngshì", "故宫:Gùgōng", "北京:Běijīng", "的:de"),
        correctAnswer = "北京,故宫,曾是,明清,两代,皇帝,的,皇宫",
        audioToSpeak = "北京故宫曾是明清两代皇帝的皇宫。"
    ),
    Exercise(
        id = "u258_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请稍等片刻经理马上就过来见您",
        targetPinyin = "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín",
        targetTranslation = "Mohon tunggu sejenak, manajer segera datang menemui Anda.",
        sentenceWithBlank = "____ 稍等 片刻 经理 马上 就 过来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "见您:jiànnín", "片刻:piànkè", "过来:guòlái"),
        correctAnswer = "请,见您",
        audioToSpeak = "请稍等片刻经理马上就过来见您。"
    ),
    Exercise(
        id = "u258_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "北京故宫曾是明清两代皇帝的皇宫",
        targetPinyin = "Běijīng Gùgōng céngshì MíngQīng liǎngdài huángdì de huánggōng",
        targetTranslation = "Kota Terlarang Beijing dulunya adalah istana kaisar Dinasti Ming dan Qing.",
        sentenceWithBlank = "____ 故宫 曾是 明清 两代 皇帝 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("北京:Běijīng", "皇宫:huánggōng", "明清:MíngQīng", "两代:liǎngdài"),
        correctAnswer = "北京,皇宫",
        audioToSpeak = "北京故宫曾是明清两代皇帝的皇宫。"
    ),
    Exercise(
        id = "u258_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "片刻",
        targetPinyin = "piànkè",
        targetTranslation = "sejenak / sesaat",
        correctAnswer = "sejenak / sesaat",
        audioToSpeak = "片刻",
        pictureOptions = listOf(
            PictureOption("u258_s6_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u258_s6_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u258_s6_p1_p1_1", "sejenak / sesaat", "", R.drawable.art_action_eat, true),
            PictureOption("u258_s6_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u258_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皇帝",
        targetPinyin = "huángdì",
        targetTranslation = "kaisar",
        correctAnswer = "kaisar",
        audioToSpeak = "皇帝",
        pictureOptions = listOf(
            PictureOption("u258_s6_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u258_s6_p1_p2_1", "kaisar", "", R.drawable.art_person_king, true),
            PictureOption("u258_s6_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u258_s6_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u258_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s6_p1_q3_pc1_opt3", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s6_p1_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u258_s6_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u258_s6_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u258_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s6_p1_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u258_s6_p1_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u258_s6_p1_q3_pc2_opt3", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s6_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u258_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s6_p1_q3_1", "片刻", "piànkè", "sejenak / sesaat"),
            MatchPairItem("u258_s6_p1_q3_2", "皇帝", "huángdì", "kaisar"),
            MatchPairItem("u258_s6_p1_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s6_p1_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejenak / sesaat",
        sentenceWithBlank = "片刻 (________)",
        targetHanzi = "片刻",
        targetPinyin = "piànkè",
        correctAnswer = "pianke",
        keyboardKeys = listOf("p", "i", "a", "n", "k", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "片刻"
    ),
    Exercise(
        id = "u258_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaisar",
        sentenceWithBlank = "皇帝 (________)",
        targetHanzi = "皇帝",
        targetPinyin = "huángdì",
        correctAnswer = "huangdi",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "d", "i", "e", "o", "b", "j", "l"),
        audioToSpeak = "皇帝"
    ),
    Exercise(
        id = "u258_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 稍等 片刻 经理 马上 就 过来 见您",
        targetPinyin = "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín",
        targetTranslation = "Mohon tunggu sejenak, manajer segera datang menemui Anda.",
        options = listOf(
            "Mohon tunggu sejenak, manajer segera datang menemui Anda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon tunggu sejenak, manajer segera datang menemui Anda.",
        audioToSpeak = "请稍等片刻经理马上就过来见您。"
    ),
    Exercise(
        id = "u258_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北京 故宫 曾是 明清 两代 皇帝 的 皇宫",
        targetPinyin = "Běijīng Gùgōng céngshì MíngQīng liǎngdài huángdì de huánggōng",
        targetTranslation = "Kota Terlarang Beijing dulunya adalah istana kaisar Dinasti Ming dan Qing.",
        options = listOf(
            "Kota Terlarang Beijing dulunya adalah istana kaisar Dinasti Ming dan Qing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota Terlarang Beijing dulunya adalah istana kaisar Dinasti Ming dan Qing.",
        audioToSpeak = "北京故宫曾是明清两代皇帝的皇宫。"
    ),
    Exercise(
        id = "u258_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 稍等 片刻 经理 马上 就 过来 见您",
        targetPinyin = "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín",
        targetTranslation = "Mohon tunggu sejenak, manajer segera datang menemui Anda.",
        sentenceWithBlank = "Mohon tunggu ________, manajer segera datang menemui Anda.",
        options = listOf("komik", "sejenak", "seni lukis", "kaligrafi dan lukisan"),
        correctAnswer = "sejenak",
        audioToSpeak = "请稍等片刻经理马上就过来见您。"
    ),
    Exercise(
        id = "u258_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon tunggu sejenak, manajer segera datang menemui Anda.",
        targetHanzi = "请 稍等 片刻 经理 马上 就 过来 见您",
        targetPinyin = "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín",
        wordChips = listOf("片刻:piànkè", "过来:guòlái", "经理:jīnglǐ", "见您:jiànnín", "就:jiù", "马上:mǎshàng", "请:Qǐng", "稍等:shāoděng"),
        correctAnswer = "请,稍等,片刻,经理,马上,就,过来,见您",
        illustrationRes = 0,
        audioToSpeak = "请稍等片刻经理马上就过来见您。"
    ),
    Exercise(
        id = "u258_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kota Terlarang Beijing dulunya adalah istana kaisar Dinasti Ming dan Qing.",
        targetHanzi = "北京 故宫 曾是 明清 两代 皇帝 的 皇宫",
        targetPinyin = "Běijīng Gùgōng céngshì MíngQīng liǎngdài huángdì de huánggōng",
        wordChips = listOf("皇宫:huánggōng", "明清:MíngQīng", "两代:liǎngdài", "皇帝:huángdì", "曾是:céngshì", "故宫:Gùgōng", "北京:Běijīng", "的:de"),
        correctAnswer = "北京,故宫,曾是,明清,两代,皇帝,的,皇宫",
        audioToSpeak = "北京故宫曾是明清两代皇帝的皇宫。"
    )
)

val bab258Stage6Part2Exercises = listOf(
    Exercise(
        id = "u258_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皇帝",
        targetPinyin = "huángdì",
        targetTranslation = "kaisar",
        correctAnswer = "kaisar",
        audioToSpeak = "皇帝",
        pictureOptions = listOf(
            PictureOption("u258_s6_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u258_s6_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u258_s6_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u258_s6_p2_p1_1", "kaisar", "", R.drawable.art_person_king, true)
        )
    ),
    Exercise(
        id = "u258_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恨",
        targetPinyin = "hèn",
        targetTranslation = "membenci / menyesali",
        correctAnswer = "membenci / menyesali",
        audioToSpeak = "恨",
        pictureOptions = listOf(
            PictureOption("u258_s6_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u258_s6_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u258_s6_p2_p2_1", "membenci / menyesali", "", R.drawable.art_expr_sigh, true),
            PictureOption("u258_s6_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u258_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s6_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u258_s6_p2_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u258_s6_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u258_s6_p2_q3_pc1_opt1", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u258_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s6_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u258_s6_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u258_s6_p2_q3_pc2_opt1", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s6_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u258_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s6_p2_q3_1", "皇帝", "huángdì", "kaisar"),
            MatchPairItem("u258_s6_p2_q3_2", "恨", "hèn", "membenci / menyesali"),
            MatchPairItem("u258_s6_p2_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s6_p2_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaisar",
        sentenceWithBlank = "皇帝 (________)",
        targetHanzi = "皇帝",
        targetPinyin = "huángdì",
        correctAnswer = "huangdi",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "d", "i", "e", "o", "b", "j", "l"),
        audioToSpeak = "皇帝"
    ),
    Exercise(
        id = "u258_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membenci / menyesali",
        sentenceWithBlank = "恨 (________)",
        targetHanzi = "恨",
        targetPinyin = "hèn",
        correctAnswer = "hen",
        keyboardKeys = listOf("h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "恨"
    ),
    Exercise(
        id = "u258_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别把 过去的 不愉快 一直 放在 心上 恨 别人",
        targetPinyin = "Biébǎ guòqùde bùyúkuài yìzhí fàngzài xīnshàng hèn biérén",
        targetTranslation = "Jangan terus menyimpan kekesalan masa lalu dan membenci orang lain.",
        options = listOf(
            "Jangan terus menyimpan kekesalan masa lalu dan membenci orang lain.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan terus menyimpan kekesalan masa lalu dan membenci orang lain.",
        audioToSpeak = "别把过去的不愉快一直放在心上恨别人。"
    ),
    Exercise(
        id = "u258_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "午休 时 闭目 休息 片刻 下午 更有 精神",
        targetPinyin = "Wǔxiū shí bìmù xiūxi piànkè xiàwǔ gèngyǒu jīngshen",
        targetTranslation = "Saat istirahat siang pejamkan mata sejenak agar sore lebih segar.",
        options = listOf(
            "Saat istirahat siang pejamkan mata sejenak agar sore lebih segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat istirahat siang pejamkan mata sejenak agar sore lebih segar.",
        audioToSpeak = "午休时闭目休息片刻下午更有精神。"
    ),
    Exercise(
        id = "u258_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "别把 过去的 不愉快 一直 放在 心上 恨 别人",
        targetPinyin = "Biébǎ guòqùde bùyúkuài yìzhí fàngzài xīnshàng hèn biérén",
        targetTranslation = "Jangan terus menyimpan kekesalan masa lalu dan membenci orang lain.",
        sentenceWithBlank = "Arti dari 「皇帝」 adalah ________.",
        options = listOf("komik", "kaisar", "seni lukis", "kaligrafi dan lukisan"),
        correctAnswer = "kaisar",
        audioToSpeak = "别把过去的不愉快一直放在心上恨别人。"
    ),
    Exercise(
        id = "u258_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan terus menyimpan kekesalan masa lalu dan membenci orang lain.",
        targetHanzi = "别把 过去的 不愉快 一直 放在 心上 恨 别人",
        targetPinyin = "Biébǎ guòqùde bùyúkuài yìzhí fàngzài xīnshàng hèn biérén",
        wordChips = listOf("别人:biérén", "放在:fàngzài", "心上:xīnshàng", "恨:hèn", "不愉快:bùyúkuài", "过去的:guòqùde", "别把:Biébǎ", "一直:yìzhí"),
        correctAnswer = "别把,过去的,不愉快,一直,放在,心上,恨,别人",
        illustrationRes = 0,
        audioToSpeak = "别把过去的不愉快一直放在心上恨别人。"
    ),
    Exercise(
        id = "u258_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat istirahat siang pejamkan mata sejenak agar sore lebih segar.",
        targetHanzi = "午休 时 闭目 休息 片刻 下午 更有 精神",
        targetPinyin = "Wǔxiū shí bìmù xiūxi piànkè xiàwǔ gèngyǒu jīngshen",
        wordChips = listOf("片刻:piànkè", "午休:Wǔxiū", "精神:jīngshen", "休息:xiūxi", "时:shí", "闭目:bìmù", "更有:gèngyǒu", "下午:xiàwǔ"),
        correctAnswer = "午休,时,闭目,休息,片刻,下午,更有,精神",
        audioToSpeak = "午休时闭目休息片刻下午更有精神。"
    )
)
