package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 250 - Stage 7: Luas Membentang & Senjata
 * Kosakata: 广阔 (guǎngkuò), 武器 (wǔqì)
 */

val bab250Stage7Part1Exercises = listOf(
    Exercise(
        id = "u250_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "站在山顶放眼望去眼前是广阔的草原",
        targetPinyin = "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán",
        targetTranslation = "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.",
        dialogueSpeakerText = "知识是我们改变命运最有力的武器",
        dialogueSpeakerPinyin = "Zhīshi shì wǒmen gǎibiàn mìngyùn zuì yǒulìde wǔqì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("望去:wàngqù", "放眼:fàngyǎn", "广阔的:guǎngkuòde", "站在:Zhànzài", "是:shì", "山顶:shāndǐng", "草原:cǎoyuán", "眼前:yǎnqián"),
        correctAnswer = "站在,山顶,放眼,望去,眼前,是,广阔的,草原",
        audioToSpeak = "站在山顶放眼望去眼前是广阔的草原。"
    ),
    Exercise(
        id = "u250_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "知识是我们改变命运最有力的武器",
        targetPinyin = "Zhīshi shì wǒmen gǎibiàn mìngyùn zuì yǒulìde wǔqì",
        targetTranslation = "Pengetahuan adalah senjata terkuat kita untuk mengubah nasib.",
        dialogueSpeakerText = "站在山顶放眼望去眼前是广阔的草原",
        dialogueSpeakerPinyin = "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("最:zuì", "武器:wǔqì", "有力的:yǒulìde", "知识:Zhīshi", "改变:gǎibiàn", "是:shì", "命运:mìngyùn", "我们:wǒmen"),
        correctAnswer = "知识,是,我们,改变,命运,最,有力的,武器",
        audioToSpeak = "知识是我们改变命运最有力的武器。"
    ),
    Exercise(
        id = "u250_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "站在山顶放眼望去眼前是广阔的草原",
        targetPinyin = "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán",
        targetTranslation = "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.",
        sentenceWithBlank = "____ 山顶 放眼 望去 眼前 是 广阔的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("站在:Zhànzài", "草原:cǎoyuán", "望去:wàngqù", "放眼:fàngyǎn"),
        correctAnswer = "站在,草原",
        audioToSpeak = "站在山顶放眼望去眼前是广阔的草原。"
    ),
    Exercise(
        id = "u250_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "知识是我们改变命运最有力的武器",
        targetPinyin = "Zhīshi shì wǒmen gǎibiàn mìngyùn zuì yǒulìde wǔqì",
        targetTranslation = "Pengetahuan adalah senjata terkuat kita untuk mengubah nasib.",
        sentenceWithBlank = "____ 是 我们 改变 命运 最 有力的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("知识:Zhīshi", "武器:wǔqì", "最:zuì", "有力的:yǒulìde"),
        correctAnswer = "知识,武器",
        audioToSpeak = "知识是我们改变命运最有力的武器。"
    ),
    Exercise(
        id = "u250_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广阔",
        targetPinyin = "guǎngkuò",
        targetTranslation = "luas membentang",
        correctAnswer = "luas membentang",
        audioToSpeak = "广阔",
        pictureOptions = listOf(
            PictureOption("u250_s7_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u250_s7_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u250_s7_p1_p1_1", "luas membentang", "", R.drawable.art_tour_travel, true),
            PictureOption("u250_s7_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u250_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "武器",
        targetPinyin = "wǔqì",
        targetTranslation = "senjata",
        correctAnswer = "senjata",
        audioToSpeak = "武器",
        pictureOptions = listOf(
            PictureOption("u250_s7_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u250_s7_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u250_s7_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u250_s7_p1_p2_1", "senjata", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u250_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s7_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u250_s7_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u250_s7_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u250_s7_p1_q3_pc1_opt1", "perdamaian", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u250_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s7_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u250_s7_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u250_s7_p1_q3_pc2_opt3", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s7_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u250_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s7_p1_q3_1", "广阔", "guǎngkuò", "luas membentang"),
            MatchPairItem("u250_s7_p1_q3_2", "武器", "wǔqì", "senjata"),
            MatchPairItem("u250_s7_p1_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s7_p1_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luas membentang",
        sentenceWithBlank = "广阔 (________)",
        targetHanzi = "广阔",
        targetPinyin = "guǎngkuò",
        correctAnswer = "guangkuo",
        keyboardKeys = listOf("g", "u", "a", "n", "k", "o", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "广阔"
    ),
    Exercise(
        id = "u250_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senjata",
        sentenceWithBlank = "武器 (________)",
        targetHanzi = "武器",
        targetPinyin = "wǔqì",
        correctAnswer = "wuqi",
        keyboardKeys = listOf("w", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "武器"
    ),
    Exercise(
        id = "u250_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "站在 山顶 放眼 望去 眼前 是 广阔的 草原",
        targetPinyin = "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán",
        targetTranslation = "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.",
        options = listOf(
            "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.",
        audioToSpeak = "站在山顶放眼望去眼前是广阔的草原。"
    ),
    Exercise(
        id = "u250_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "知识 是 我们 改变 命运 最 有力的 武器",
        targetPinyin = "Zhīshi shì wǒmen gǎibiàn mìngyùn zuì yǒulìde wǔqì",
        targetTranslation = "Pengetahuan adalah senjata terkuat kita untuk mengubah nasib.",
        options = listOf(
            "Pengetahuan adalah senjata terkuat kita untuk mengubah nasib.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pengetahuan adalah senjata terkuat kita untuk mengubah nasib.",
        audioToSpeak = "知识是我们改变命运最有力的武器。"
    ),
    Exercise(
        id = "u250_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "站在 山顶 放眼 望去 眼前 是 广阔的 草原",
        targetPinyin = "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán",
        targetTranslation = "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.",
        sentenceWithBlank = "Arti dari 「广阔」 adalah ________.",
        options = listOf("harmonis", "lembut", "luas membentang", "perdamaian"),
        correctAnswer = "luas membentang",
        audioToSpeak = "站在山顶放眼望去眼前是广阔的草原。"
    ),
    Exercise(
        id = "u250_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.",
        targetHanzi = "站在 山顶 放眼 望去 眼前 是 广阔的 草原",
        targetPinyin = "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán",
        wordChips = listOf("望去:wàngqù", "放眼:fàngyǎn", "广阔的:guǎngkuòde", "站在:Zhànzài", "是:shì", "山顶:shāndǐng", "草原:cǎoyuán", "眼前:yǎnqián"),
        correctAnswer = "站在,山顶,放眼,望去,眼前,是,广阔的,草原",
        illustrationRes = 0,
        audioToSpeak = "站在山顶放眼望去眼前是广阔的草原。"
    ),
    Exercise(
        id = "u250_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pengetahuan adalah senjata terkuat kita untuk mengubah nasib.",
        targetHanzi = "知识 是 我们 改变 命运 最 有力的 武器",
        targetPinyin = "Zhīshi shì wǒmen gǎibiàn mìngyùn zuì yǒulìde wǔqì",
        wordChips = listOf("最:zuì", "武器:wǔqì", "有力的:yǒulìde", "知识:Zhīshi", "改变:gǎibiàn", "是:shì", "命运:mìngyùn", "我们:wǒmen"),
        correctAnswer = "知识,是,我们,改变,命运,最,有力的,武器",
        audioToSpeak = "知识是我们改变命运最有力的武器。"
    )
)

val bab250Stage7Part2Exercises = listOf(
    Exercise(
        id = "u250_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广阔",
        targetPinyin = "guǎngkuò",
        targetTranslation = "luas membentang",
        correctAnswer = "luas membentang",
        audioToSpeak = "广阔",
        pictureOptions = listOf(
            PictureOption("u250_s7_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u250_s7_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u250_s7_p2_p1_1", "luas membentang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u250_s7_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u250_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "武器",
        targetPinyin = "wǔqì",
        targetTranslation = "senjata",
        correctAnswer = "senjata",
        audioToSpeak = "武器",
        pictureOptions = listOf(
            PictureOption("u250_s7_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u250_s7_p2_p2_1", "senjata", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s7_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u250_s7_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u250_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s7_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u250_s7_p2_q3_pc1_opt4", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s7_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u250_s7_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u250_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s7_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u250_s7_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u250_s7_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u250_s7_p2_q3_pc2_opt3", "harmonis", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u250_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s7_p2_q3_1", "广阔", "guǎngkuò", "luas membentang"),
            MatchPairItem("u250_s7_p2_q3_2", "武器", "wǔqì", "senjata"),
            MatchPairItem("u250_s7_p2_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s7_p2_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luas membentang",
        sentenceWithBlank = "广阔 (________)",
        targetHanzi = "广阔",
        targetPinyin = "guǎngkuò",
        correctAnswer = "guangkuo",
        keyboardKeys = listOf("g", "u", "a", "n", "k", "o", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "广阔"
    ),
    Exercise(
        id = "u250_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senjata",
        sentenceWithBlank = "武器 (________)",
        targetHanzi = "武器",
        targetPinyin = "wǔqì",
        correctAnswer = "wuqi",
        keyboardKeys = listOf("w", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "武器"
    ),
    Exercise(
        id = "u250_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人工智能 领域 拥有 非常 广阔 的 发展 空间",
        targetPinyin = "Réngōngzhìnéng lǐngyù yōngyǒu fēicháng guǎngkuò de fāzhǎn kōngjiān",
        targetTranslation = "Bidang kecerdasan buatan memiliki ruang pengembangan yang sangat luas.",
        options = listOf(
            "Bidang kecerdasan buatan memiliki ruang pengembangan yang sangat luas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bidang kecerdasan buatan memiliki ruang pengembangan yang sangat luas.",
        audioToSpeak = "人工智能领域拥有非常广阔的发展空间。"
    ),
    Exercise(
        id = "u250_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 里 展出 了 许多 古代 青铜 武器",
        targetPinyin = "Bówùguǎn lǐ zhǎnchū le xǔduō gǔdài qīngtóng wǔqì",
        targetTranslation = "Di museum dipamerkan banyak senjata perunggu zaman kuno.",
        options = listOf(
            "Di museum dipamerkan banyak senjata perunggu zaman kuno.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di museum dipamerkan banyak senjata perunggu zaman kuno.",
        audioToSpeak = "博物馆里展出了许多古代青铜武器。"
    ),
    Exercise(
        id = "u250_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "人工智能 领域 拥有 非常 广阔 的 发展 空间",
        targetPinyin = "Réngōngzhìnéng lǐngyù yōngyǒu fēicháng guǎngkuò de fāzhǎn kōngjiān",
        targetTranslation = "Bidang kecerdasan buatan memiliki ruang pengembangan yang sangat luas.",
        sentenceWithBlank = "Arti dari 「广阔」 adalah ________.",
        options = listOf("lembut", "luas membentang", "harmonis", "perdamaian"),
        correctAnswer = "luas membentang",
        audioToSpeak = "人工智能领域拥有非常广阔的发展空间。"
    ),
    Exercise(
        id = "u250_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bidang kecerdasan buatan memiliki ruang pengembangan yang sangat luas.",
        targetHanzi = "人工智能 领域 拥有 非常 广阔 的 发展 空间",
        targetPinyin = "Réngōngzhìnéng lǐngyù yōngyǒu fēicháng guǎngkuò de fāzhǎn kōngjiān",
        wordChips = listOf("非常:fēicháng", "拥有:yōngyǒu", "人工智能:Réngōngzhìnéng", "的:de", "空间:kōngjiān", "发展:fāzhǎn", "领域:lǐngyù", "广阔:guǎngkuò"),
        correctAnswer = "人工智能,领域,拥有,非常,广阔,的,发展,空间",
        illustrationRes = 0,
        audioToSpeak = "人工智能领域拥有非常广阔的发展空间。"
    ),
    Exercise(
        id = "u250_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di museum dipamerkan banyak senjata perunggu zaman kuno.",
        targetHanzi = "博物馆 里 展出 了 许多 古代 青铜 武器",
        targetPinyin = "Bówùguǎn lǐ zhǎnchū le xǔduō gǔdài qīngtóng wǔqì",
        wordChips = listOf("展出:zhǎnchū", "了:le", "许多:xǔduō", "武器:wǔqì", "里:lǐ", "古代:gǔdài", "博物馆:Bówùguǎn", "青铜:qīngtóng"),
        correctAnswer = "博物馆,里,展出,了,许多,古代,青铜,武器",
        audioToSpeak = "博物馆里展出了许多古代青铜武器。"
    )
)
