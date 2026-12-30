package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 234 - Stage 6: Offline, Garis & Melengkung
 * Kosakata: 下线 (xiàxiàn), 线 (xiàn), 弯曲 (wānqū)
 */

val bab234Stage6Part1Exercises = listOf(
    Exercise(
        id = "u234_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间不早了我先下线休息了",
        targetPinyin = "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le",
        targetTranslation = "Sudah larut, saya offline dulu untuk beristirahat.",
        dialogueSpeakerText = "我找不到手机充电线了",
        dialogueSpeakerPinyin = "Wǒ zhǎobudào shǒujī chōngdiàn xiàn le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("下线:xiàxiàn", "了:le", "时间:Shíjiān", "先:xiān", "不早:bùzǎo", "我:wǒ", "休息:xiūxi", "了:le"),
        correctAnswer = "时间,不早,了,我,先,下线,休息,了",
        audioToSpeak = "时间不早了我先下线休息了。"
    ),
    Exercise(
        id = "u234_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我找不到手机充电线了",
        targetPinyin = "Wǒ zhǎobudào shǒujī chōngdiàn xiàn le",
        targetTranslation = "Saya tidak menemukan kabel pengisi daya ponsel.",
        dialogueSpeakerText = "时间不早了我先下线休息了",
        dialogueSpeakerPinyin = "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "找不到:zhǎobudào", "手机:shǒujī", "我:Wǒ", "充电:chōngdiàn", "线:xiàn"),
        correctAnswer = "我,找不到,手机,充电,线,了",
        audioToSpeak = "我找不到手机充电线了。"
    ),
    Exercise(
        id = "u234_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间不早了我先下线休息了",
        targetPinyin = "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le",
        targetTranslation = "Sudah larut, saya offline dulu untuk beristirahat.",
        sentenceWithBlank = "____ 不早 了 我 先 下线 休息 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "了:le", "下线:xiàxiàn", "先:xiān"),
        correctAnswer = "时间,了",
        audioToSpeak = "时间不早了我先下线休息了。"
    ),
    Exercise(
        id = "u234_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我找不到手机充电线了",
        targetPinyin = "Wǒ zhǎobudào shǒujī chōngdiàn xiàn le",
        targetTranslation = "Saya tidak menemukan kabel pengisi daya ponsel.",
        sentenceWithBlank = "____ 找不到 手机 充电 线 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "找不到:zhǎobudào", "手机:shǒujī"),
        correctAnswer = "我,了",
        audioToSpeak = "我找不到手机充电线了。"
    ),
    Exercise(
        id = "u234_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下线",
        targetPinyin = "xiàxiàn",
        targetTranslation = "luring / offline",
        correctAnswer = "luring / offline",
        audioToSpeak = "下线",
        pictureOptions = listOf(
            PictureOption("u234_s6_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u234_s6_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u234_s6_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u234_s6_p1_p1_1", "luring / offline", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u234_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线",
        targetPinyin = "xiàn",
        targetTranslation = "kabel / garis",
        correctAnswer = "kabel / garis",
        audioToSpeak = "线",
        pictureOptions = listOf(
            PictureOption("u234_s6_p1_p2_1", "kabel / garis", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u234_s6_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u234_s6_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u234_s6_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u234_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s6_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u234_s6_p1_q3_pc1_opt2", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s6_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u234_s6_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u234_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s6_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u234_s6_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u234_s6_p1_q3_pc2_opt1", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s6_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u234_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s6_p1_q3_1", "下线", "xiàxiàn", "luring / offline"),
            MatchPairItem("u234_s6_p1_q3_2", "线", "xiàn", "kabel / garis"),
            MatchPairItem("u234_s6_p1_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s6_p1_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luring / offline",
        sentenceWithBlank = "下线 (________)",
        targetHanzi = "下线",
        targetPinyin = "xiàxiàn",
        correctAnswer = "xiaxian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "下线"
    ),
    Exercise(
        id = "u234_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabel / garis",
        sentenceWithBlank = "线 (________)",
        targetHanzi = "线",
        targetPinyin = "xiàn",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "线"
    ),
    Exercise(
        id = "u234_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 不早 了 我 先 下线 休息 了",
        targetPinyin = "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le",
        targetTranslation = "Sudah larut, saya offline dulu untuk beristirahat.",
        options = listOf(
            "Sudah larut, saya offline dulu untuk beristirahat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah larut, saya offline dulu untuk beristirahat.",
        audioToSpeak = "时间不早了我先下线休息了。"
    ),
    Exercise(
        id = "u234_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 找不到 手机 充电 线 了",
        targetPinyin = "Wǒ zhǎobudào shǒujī chōngdiàn xiàn le",
        targetTranslation = "Saya tidak menemukan kabel pengisi daya ponsel.",
        options = listOf(
            "Saya tidak menemukan kabel pengisi daya ponsel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya tidak menemukan kabel pengisi daya ponsel.",
        audioToSpeak = "我找不到手机充电线了。"
    ),
    Exercise(
        id = "u234_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "时间 不早 了 我 先 下线 休息 了",
        targetPinyin = "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le",
        targetTranslation = "Sudah larut, saya offline dulu untuk beristirahat.",
        sentenceWithBlank = "Arti dari 「下线」 adalah ________.",
        options = listOf("komunikasi", "luring", "menyampaikan", "mengirimkan"),
        correctAnswer = "luring",
        audioToSpeak = "时间不早了我先下线休息了。"
    ),
    Exercise(
        id = "u234_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah larut, saya offline dulu untuk beristirahat.",
        targetHanzi = "时间 不早 了 我 先 下线 休息 了",
        targetPinyin = "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le",
        wordChips = listOf("下线:xiàxiàn", "了:le", "时间:Shíjiān", "先:xiān", "不早:bùzǎo", "我:wǒ", "休息:xiūxi", "了:le"),
        correctAnswer = "时间,不早,了,我,先,下线,休息,了",
        illustrationRes = 0,
        audioToSpeak = "时间不早了我先下线休息了。"
    ),
    Exercise(
        id = "u234_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya tidak menemukan kabel pengisi daya ponsel.",
        targetHanzi = "我 找不到 手机 充电 线 了",
        targetPinyin = "Wǒ zhǎobudào shǒujī chōngdiàn xiàn le",
        wordChips = listOf("了:le", "找不到:zhǎobudào", "手机:shǒujī", "我:Wǒ", "充电:chōngdiàn", "线:xiàn"),
        correctAnswer = "我,找不到,手机,充电,线,了",
        audioToSpeak = "我找不到手机充电线了。"
    )
)

val bab234Stage6Part2Exercises = listOf(
    Exercise(
        id = "u234_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线",
        targetPinyin = "xiàn",
        targetTranslation = "kabel / garis",
        correctAnswer = "kabel / garis",
        audioToSpeak = "线",
        pictureOptions = listOf(
            PictureOption("u234_s6_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u234_s6_p2_p1_1", "kabel / garis", "", R.drawable.art_work_clipboard, true),
            PictureOption("u234_s6_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u234_s6_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u234_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弯曲",
        targetPinyin = "wānqū",
        targetTranslation = "berkelok / melengkung",
        correctAnswer = "berkelok / melengkung",
        audioToSpeak = "弯曲",
        pictureOptions = listOf(
            PictureOption("u234_s6_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u234_s6_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u234_s6_p2_p2_1", "berkelok / melengkung", "", R.drawable.art_edu_study, true),
            PictureOption("u234_s6_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u234_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s6_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u234_s6_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u234_s6_p2_q3_pc1_opt1", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s6_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u234_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s6_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u234_s6_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u234_s6_p2_q3_pc2_opt4", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s6_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u234_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s6_p2_q3_1", "线", "xiàn", "kabel / garis"),
            MatchPairItem("u234_s6_p2_q3_2", "弯曲", "wānqū", "berkelok / melengkung"),
            MatchPairItem("u234_s6_p2_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s6_p2_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabel / garis",
        sentenceWithBlank = "线 (________)",
        targetHanzi = "线",
        targetPinyin = "xiàn",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "线"
    ),
    Exercise(
        id = "u234_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkelok / melengkung",
        sentenceWithBlank = "弯曲 (________)",
        targetHanzi = "弯曲",
        targetPinyin = "wānqū",
        correctAnswer = "wanqu",
        keyboardKeys = listOf("w", "a", "n", "q", "u", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "弯曲"
    ),
    Exercise(
        id = "u234_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通往 山顶 的 小路 非常 弯曲",
        targetPinyin = "Tōngwǎng shāndǐng de xiǎolù fēicháng wānqū",
        targetTranslation = "Jalan setapak menuju puncak gunung sangat berkelok-kelok.",
        options = listOf(
            "Jalan setapak menuju puncak gunung sangat berkelok-kelok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan setapak menuju puncak gunung sangat berkelok-kelok.",
        audioToSpeak = "通往山顶的小路非常弯曲。"
    ),
    Exercise(
        id = "u234_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 沿着 地上 的 黄 线 排队 等候",
        targetPinyin = "Qǐng yánzhe dìshàng de huáng xiàn páiduì děnghòu",
        targetTranslation = "Mohon antre menunggu mengikuti garis kuning di lantai.",
        options = listOf(
            "Mohon antre menunggu mengikuti garis kuning di lantai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon antre menunggu mengikuti garis kuning di lantai.",
        audioToSpeak = "请沿着地上的黄线排队等候。"
    ),
    Exercise(
        id = "u234_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "通往 山顶 的 小路 非常 弯曲",
        targetPinyin = "Tōngwǎng shāndǐng de xiǎolù fēicháng wānqū",
        targetTranslation = "Jalan setapak menuju puncak gunung sangat berkelok-kelok.",
        sentenceWithBlank = "Arti dari 「线」 adalah ________.",
        options = listOf("kabel", "komunikasi", "mengirimkan", "menyampaikan"),
        correctAnswer = "kabel",
        audioToSpeak = "通往山顶的小路非常弯曲。"
    ),
    Exercise(
        id = "u234_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan setapak menuju puncak gunung sangat berkelok-kelok.",
        targetHanzi = "通往 山顶 的 小路 非常 弯曲",
        targetPinyin = "Tōngwǎng shāndǐng de xiǎolù fēicháng wānqū",
        wordChips = listOf("山顶:shāndǐng", "弯曲:wānqū", "小路:xiǎolù", "通往:Tōngwǎng", "的:de", "非常:fēicháng"),
        correctAnswer = "通往,山顶,的,小路,非常,弯曲",
        illustrationRes = 0,
        audioToSpeak = "通往山顶的小路非常弯曲。"
    ),
    Exercise(
        id = "u234_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mohon antre menunggu mengikuti garis kuning di lantai.",
        targetHanzi = "请 沿着 地上 的 黄 线 排队 等候",
        targetPinyin = "Qǐng yánzhe dìshàng de huáng xiàn páiduì děnghòu",
        wordChips = listOf("沿着:yánzhe", "等候:děnghòu", "线:xiàn", "排队:páiduì", "的:de", "请:Qǐng", "黄:huáng", "地上:dìshàng"),
        correctAnswer = "请,沿着,地上,的,黄,线,排队,等候",
        audioToSpeak = "请沿着地上的黄线排队等候。"
    )
)
