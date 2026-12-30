package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 39 - Stage 1: Hotel, Paspor & Wisatawan
 * Kosakata: 宾馆 (bīnguǎn), 护照 (hùzhào), 游客 (yóukè)
 */

val bab39Stage1Part1Exercises = listOf(
    Exercise(
        id = "u39_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们住在海边宾馆",
        targetPinyin = "Wǒmen zhù zài hǎibiān bīnguǎn",
        targetTranslation = "Kami menginap di hotel tepi pantai.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("宾馆:bīnguǎn", "我们:Wǒmen", "住:zhù", "海边:hǎibiān", "在:zài"),
        correctAnswer = "我们,住,在,海边,宾馆",
        audioToSpeak = "我们住在海边宾馆。"
    ),
    Exercise(
        id = "u39_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出国别忘带护照",
        targetPinyin = "Chūguó bié wàng dài hùzhào",
        targetTranslation = "Ke luar negeri jangan lupa bawa paspor.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("出国:Chūguó", "忘:wàng", "带:dài", "护照:hùzhào", "别:bié"),
        correctAnswer = "出国,别,忘,带,护照",
        audioToSpeak = "出国别忘带护照。"
    ),
    Exercise(
        id = "u39_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们住在海边宾馆",
        targetPinyin = "Wǒmen zhù zài hǎibiān bīnguǎn",
        targetTranslation = "Kami menginap di hotel tepi pantai.",
        sentenceWithBlank = "____ 住 在 海边 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "宾馆:bīnguǎn", "住:zhù", "海边:hǎibiān"),
        correctAnswer = "我们,宾馆",
        audioToSpeak = "我们住在海边宾馆。"
    ),
    Exercise(
        id = "u39_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出国别忘带护照",
        targetPinyin = "Chūguó bié wàng dài hùzhào",
        targetTranslation = "Ke luar negeri jangan lupa bawa paspor.",
        sentenceWithBlank = "____ 别 忘 带 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出国:Chūguó", "护照:hùzhào", "忘:wàng", "带:dài"),
        correctAnswer = "出国,护照",
        audioToSpeak = "出国别忘带护照。"
    ),
    Exercise(
        id = "u39_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s1_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u39_s1_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u39_s1_p1_p1_1", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s1_p1_p1_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u39_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s1_p1_p2_1", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s1_p1_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u39_s1_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u39_s1_p1_p2_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u39_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游客",
        targetPinyin = "yóukè",
        targetTranslation = "wisatawan",
        correctAnswer = "wisatawan",
        audioToSpeak = "游客",
        pictureOptions = listOf(
            PictureOption("u39_s1_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u39_s1_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u39_s1_p1_q3_pc1_opt3", "wisatawan", "", R.drawable.art_tour_travel, true),
            PictureOption("u39_s1_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u39_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客人",
        targetPinyin = "kèrén",
        targetTranslation = "tamu",
        correctAnswer = "tamu",
        audioToSpeak = "客人",
        pictureOptions = listOf(
            PictureOption("u39_s1_p1_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u39_s1_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u39_s1_p1_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u39_s1_p1_q3_pc2_opt1", "tamu", "", R.drawable.art_tour_hotel, true)
        )
    ),
    Exercise(
        id = "u39_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p1_q3_1", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s1_p1_q3_2", "护照", "hùzhào", "paspor"),
            MatchPairItem("u39_s1_p1_q3_3", "游客", "yóukè", "wisatawan"),
            MatchPairItem("u39_s1_p1_q3_4", "客人", "kèrén", "tamu")
        )
    ),
    Exercise(
        id = "u39_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hotel / wisma",
        sentenceWithBlank = "宾馆 (________)",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        correctAnswer = "binguan",
        keyboardKeys = listOf("b", "i", "n", "g", "u", "a", "e", "o", "d", "h", "j", "l"),
        audioToSpeak = "宾馆"
    ),
    Exercise(
        id = "u39_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paspor",
        sentenceWithBlank = "护照 (________)",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        correctAnswer = "huzhao",
        keyboardKeys = listOf("h", "u", "z", "a", "o", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "护照"
    ),
    Exercise(
        id = "u39_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 住 在 海边 宾馆",
        targetPinyin = "Wǒmen zhù zài hǎibiān bīnguǎn",
        targetTranslation = "Kami menginap di hotel tepi pantai.",
        options = listOf(
            "Kami menginap di hotel tepi pantai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami menginap di hotel tepi pantai.",
        audioToSpeak = "我们住在海边宾馆。"
    ),
    Exercise(
        id = "u39_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国 别 忘 带 护照",
        targetPinyin = "Chūguó bié wàng dài hùzhào",
        targetTranslation = "Ke luar negeri jangan lupa bawa paspor.",
        options = listOf(
            "Ke luar negeri jangan lupa bawa paspor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ke luar negeri jangan lupa bawa paspor.",
        audioToSpeak = "出国别忘带护照。"
    ),
    Exercise(
        id = "u39_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 住 在 海边 宾馆",
        targetPinyin = "Wǒmen zhù zài hǎibiān bīnguǎn",
        targetTranslation = "Kami menginap di hotel tepi pantai.",
        sentenceWithBlank = "Kami menginap di ________ tepi pantai.",
        options = listOf("tamu", "hotel", "paspor", "wisatawan"),
        correctAnswer = "hotel",
        audioToSpeak = "我们住在海边宾馆。"
    ),
    Exercise(
        id = "u39_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menginap di hotel tepi pantai.",
        targetHanzi = "我们 住 在 海边 宾馆",
        targetPinyin = "Wǒmen zhù zài hǎibiān bīnguǎn",
        wordChips = listOf("宾馆:bīnguǎn", "我们:Wǒmen", "住:zhù", "海边:hǎibiān", "在:zài"),
        correctAnswer = "我们,住,在,海边,宾馆",
        illustrationRes = 0,
        audioToSpeak = "我们住在海边宾馆。"
    ),
    Exercise(
        id = "u39_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ke luar negeri jangan lupa bawa paspor.",
        targetHanzi = "出国 别 忘 带 护照",
        targetPinyin = "Chūguó bié wàng dài hùzhào",
        wordChips = listOf("出国:Chūguó", "忘:wàng", "带:dài", "护照:hùzhào", "别:bié"),
        correctAnswer = "出国,别,忘,带,护照",
        audioToSpeak = "出国别忘带护照。"
    )
)

val bab39Stage1Part2Exercises = listOf(
    Exercise(
        id = "u39_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s1_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u39_s1_p2_p1_1", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s1_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u39_s1_p2_p1_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u39_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游客",
        targetPinyin = "yóukè",
        targetTranslation = "wisatawan",
        correctAnswer = "wisatawan",
        audioToSpeak = "游客",
        pictureOptions = listOf(
            PictureOption("u39_s1_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u39_s1_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u39_s1_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u39_s1_p2_p2_1", "wisatawan", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u39_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s1_p2_q3_pc1_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u39_s1_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u39_s1_p2_q3_pc1_opt1", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u39_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客人",
        targetPinyin = "kèrén",
        targetTranslation = "tamu",
        correctAnswer = "tamu",
        audioToSpeak = "客人",
        pictureOptions = listOf(
            PictureOption("u39_s1_p2_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u39_s1_p2_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u39_s1_p2_q3_pc2_opt2", "tamu", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s1_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u39_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p2_q3_1", "护照", "hùzhào", "paspor"),
            MatchPairItem("u39_s1_p2_q3_2", "游客", "yóukè", "wisatawan"),
            MatchPairItem("u39_s1_p2_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s1_p2_q3_4", "客人", "kèrén", "tamu")
        )
    ),
    Exercise(
        id = "u39_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paspor",
        sentenceWithBlank = "护照 (________)",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        correctAnswer = "huzhao",
        keyboardKeys = listOf("h", "u", "z", "a", "o", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "护照"
    ),
    Exercise(
        id = "u39_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wisatawan",
        sentenceWithBlank = "游客 (________)",
        targetHanzi = "游客",
        targetPinyin = "yóukè",
        correctAnswer = "youke",
        keyboardKeys = listOf("y", "o", "u", "k", "e", "a", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "游客"
    ),
    Exercise(
        id = "u39_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "黄金周 期间这个 古镇每天 接待 上万名 游客",
        targetPinyin = "Huángjīnzhōu qījiānzhègè gǔzhènměitiān jiēdài shàngwànmíng yóukè",
        targetTranslation = "Selama pekan liburan kota tua ini menerima puluhan ribu wisatawan setiap hari.",
        options = listOf(
            "Selama pekan liburan kota tua ini menerima puluhan ribu wisatawan setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selama pekan liburan kota tua ini menerima puluhan ribu wisatawan setiap hari.",
        audioToSpeak = "黄金周期间这个古镇每天接待上万名游客。"
    ),
    Exercise(
        id = "u39_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "入住宾馆 前台 登记时 需要出示 有效 护照",
        targetPinyin = "Rùzhùbīnguǎn qiántái dēngjìshí xūyàochūshì yǒuxiào hùzhào",
        targetTranslation = "Saat registrasi check-in di resepsionis hotel perlu menunjukkan paspor aktif.",
        options = listOf(
            "Saat registrasi check-in di resepsionis hotel perlu menunjukkan paspor aktif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat registrasi check-in di resepsionis hotel perlu menunjukkan paspor aktif.",
        audioToSpeak = "入住宾馆前台登记时需要出示有效护照。"
    ),
    Exercise(
        id = "u39_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "黄金周 期间这个 古镇每天 接待 上万名 游客",
        targetPinyin = "Huángjīnzhōu qījiānzhègè gǔzhènměitiān jiēdài shàngwànmíng yóukè",
        targetTranslation = "Selama pekan liburan kota tua ini menerima puluhan ribu wisatawan setiap hari.",
        sentenceWithBlank = "Arti dari 「护照」 adalah ________.",
        options = listOf("wisatawan", "hotel", "paspor", "tamu"),
        correctAnswer = "paspor",
        audioToSpeak = "黄金周期间这个古镇每天接待上万名游客。"
    ),
    Exercise(
        id = "u39_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama pekan liburan kota tua ini menerima puluhan ribu wisatawan setiap hari.",
        targetHanzi = "黄金周 期间这个 古镇每天 接待 上万名 游客",
        targetPinyin = "Huángjīnzhōu qījiānzhègè gǔzhènměitiān jiēdài shàngwànmíng yóukè",
        wordChips = listOf("游客:yóukè", "古镇每天:gǔzhènměitiān", "黄金周:Huángjīnzhōu", "上万名:shàngwànmíng", "接待:jiēdài", "期间这个:qījiānzhègè"),
        correctAnswer = "黄金周,期间这个,古镇每天,接待,上万名,游客",
        illustrationRes = 0,
        audioToSpeak = "黄金周期间这个古镇每天接待上万名游客。"
    ),
    Exercise(
        id = "u39_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat registrasi check-in di resepsionis hotel perlu menunjukkan paspor aktif.",
        targetHanzi = "入住宾馆 前台 登记时 需要出示 有效 护照",
        targetPinyin = "Rùzhùbīnguǎn qiántái dēngjìshí xūyàochūshì yǒuxiào hùzhào",
        wordChips = listOf("前台:qiántái", "需要出示:xūyàochūshì", "登记时:dēngjìshí", "护照:hùzhào", "入住宾馆:Rùzhùbīnguǎn", "有效:yǒuxiào"),
        correctAnswer = "入住宾馆,前台,登记时,需要出示,有效,护照",
        audioToSpeak = "入住宾馆前台登记时需要出示有效护照。"
    )
)
