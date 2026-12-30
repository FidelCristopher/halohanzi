package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 35 - Stage 7: Kehidupan & Kebiasaan
 * Kosakata: 生活 (shēnghuó), 习惯 (xíguàn)
 */

val bab35Stage7Part1Exercises = listOf(
    Exercise(
        id = "u35_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在生活越来越方便",
        targetPinyin = "Xiànzài shēnghuó yuèláiyuè fāngbiàn",
        targetTranslation = "Sekarang kehidupan semakin lama semakin praktis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("现在:Xiànzài", "方便:fāngbiàn", "生活:shēnghuó", "越来越:yuèláiyuè"),
        correctAnswer = "现在,生活,越来越,方便",
        audioToSpeak = "现在生活越来越方便。"
    ),
    Exercise(
        id = "u35_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早起是个好习惯",
        targetPinyin = "Zǎoqǐ shì gè hǎo xíguàn",
        targetTranslation = "Bangun pagi adalah kebiasaan yang baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "早起:Zǎoqǐ", "个:gè", "好:hǎo", "习惯:xíguàn"),
        correctAnswer = "早起,是,个,好,习惯",
        audioToSpeak = "早起是个好习惯。"
    ),
    Exercise(
        id = "u35_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在生活越来越方便",
        targetPinyin = "Xiànzài shēnghuó yuèláiyuè fāngbiàn",
        targetTranslation = "Sekarang kehidupan semakin lama semakin praktis.",
        sentenceWithBlank = "____ 生活 越来越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "方便:fāngbiàn", "生活:shēnghuó", "越来越:yuèláiyuè"),
        correctAnswer = "现在,方便",
        audioToSpeak = "现在生活越来越方便。"
    ),
    Exercise(
        id = "u35_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早起是个好习惯",
        targetPinyin = "Zǎoqǐ shì gè hǎo xíguàn",
        targetTranslation = "Bangun pagi adalah kebiasaan yang baik.",
        sentenceWithBlank = "____ 是 个 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早起:Zǎoqǐ", "习惯:xíguàn", "是:shì", "个:gè"),
        correctAnswer = "早起,习惯",
        audioToSpeak = "早起是个好习惯。"
    ),
    Exercise(
        id = "u35_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生活",
        targetPinyin = "shēnghuó",
        targetTranslation = "kehidupan / hidup",
        correctAnswer = "kehidupan / hidup",
        audioToSpeak = "生活",
        pictureOptions = listOf(
            PictureOption("u35_s7_p1_p1_1", "kehidupan / hidup", "", R.drawable.art_tour_travel, true),
            PictureOption("u35_s7_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u35_s7_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s7_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u35_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "习惯",
        targetPinyin = "xíguàn",
        targetTranslation = "kebiasaan / terbiasa",
        correctAnswer = "kebiasaan / terbiasa",
        audioToSpeak = "习惯",
        pictureOptions = listOf(
            PictureOption("u35_s7_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u35_s7_p1_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u35_s7_p1_p2_1", "kebiasaan / terbiasa", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u35_s7_p1_p2_3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u35_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s7_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u35_s7_p1_q3_pc1_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u35_s7_p1_q3_pc1_opt1", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s7_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u35_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s7_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u35_s7_p1_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u35_s7_p1_q3_pc2_opt4", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s7_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u35_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s7_p1_q3_1", "生活", "shēnghuó", "kehidupan / hidup"),
            MatchPairItem("u35_s7_p1_q3_2", "习惯", "xíguàn", "kebiasaan / terbiasa"),
            MatchPairItem("u35_s7_p1_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s7_p1_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehidupan / hidup",
        sentenceWithBlank = "生活 (________)",
        targetHanzi = "生活",
        targetPinyin = "shēnghuó",
        correctAnswer = "shenghuo",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "u", "o", "a", "i", "b", "d", "j"),
        audioToSpeak = "生活"
    ),
    Exercise(
        id = "u35_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebiasaan / terbiasa",
        sentenceWithBlank = "习惯 (________)",
        targetHanzi = "习惯",
        targetPinyin = "xíguàn",
        correctAnswer = "xiguan",
        keyboardKeys = listOf("x", "i", "g", "u", "a", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "习惯"
    ),
    Exercise(
        id = "u35_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 生活 越来越 方便",
        targetPinyin = "Xiànzài shēnghuó yuèláiyuè fāngbiàn",
        targetTranslation = "Sekarang kehidupan semakin lama semakin praktis.",
        options = listOf(
            "Sekarang kehidupan semakin lama semakin praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang kehidupan semakin lama semakin praktis.",
        audioToSpeak = "现在生活越来越方便。"
    ),
    Exercise(
        id = "u35_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早起 是 个 好 习惯",
        targetPinyin = "Zǎoqǐ shì gè hǎo xíguàn",
        targetTranslation = "Bangun pagi adalah kebiasaan yang baik.",
        options = listOf(
            "Bangun pagi adalah kebiasaan yang baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bangun pagi adalah kebiasaan yang baik.",
        audioToSpeak = "早起是个好习惯。"
    ),
    Exercise(
        id = "u35_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 生活 越来越 方便",
        targetPinyin = "Xiànzài shēnghuó yuèláiyuè fāngbiàn",
        targetTranslation = "Sekarang kehidupan semakin lama semakin praktis.",
        sentenceWithBlank = "Sekarang ________ semakin lama semakin praktis.",
        options = listOf("ruangan", "kehidupan", "rumah", "kamar mandi"),
        correctAnswer = "kehidupan",
        audioToSpeak = "现在生活越来越方便。"
    ),
    Exercise(
        id = "u35_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang kehidupan semakin lama semakin praktis.",
        targetHanzi = "现在 生活 越来越 方便",
        targetPinyin = "Xiànzài shēnghuó yuèláiyuè fāngbiàn",
        wordChips = listOf("现在:Xiànzài", "方便:fāngbiàn", "生活:shēnghuó", "越来越:yuèláiyuè"),
        correctAnswer = "现在,生活,越来越,方便",
        illustrationRes = 0,
        audioToSpeak = "现在生活越来越方便。"
    ),
    Exercise(
        id = "u35_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bangun pagi adalah kebiasaan yang baik.",
        targetHanzi = "早起 是 个 好 习惯",
        targetPinyin = "Zǎoqǐ shì gè hǎo xíguàn",
        wordChips = listOf("是:shì", "早起:Zǎoqǐ", "个:gè", "好:hǎo", "习惯:xíguàn"),
        correctAnswer = "早起,是,个,好,习惯",
        audioToSpeak = "早起是个好习惯。"
    )
)

val bab35Stage7Part2Exercises = listOf(
    Exercise(
        id = "u35_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生活",
        targetPinyin = "shēnghuó",
        targetTranslation = "kehidupan / hidup",
        correctAnswer = "kehidupan / hidup",
        audioToSpeak = "生活",
        pictureOptions = listOf(
            PictureOption("u35_s7_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u35_s7_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u35_s7_p2_p1_1", "kehidupan / hidup", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u35_s7_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u35_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "习惯",
        targetPinyin = "xíguàn",
        targetTranslation = "kebiasaan / terbiasa",
        correctAnswer = "kebiasaan / terbiasa",
        audioToSpeak = "习惯",
        pictureOptions = listOf(
            PictureOption("u35_s7_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u35_s7_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u35_s7_p2_p2_4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u35_s7_p2_p2_1", "kebiasaan / terbiasa", "", R.drawable.art_cul_hongbao, true)
        )
    ),
    Exercise(
        id = "u35_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s7_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u35_s7_p2_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u35_s7_p2_q3_pc1_opt1", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s7_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u35_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s7_p2_q3_pc2_opt2", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s7_p2_q3_pc2_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u35_s7_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u35_s7_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u35_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s7_p2_q3_1", "生活", "shēnghuó", "kehidupan / hidup"),
            MatchPairItem("u35_s7_p2_q3_2", "习惯", "xíguàn", "kebiasaan / terbiasa"),
            MatchPairItem("u35_s7_p2_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s7_p2_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehidupan / hidup",
        sentenceWithBlank = "生活 (________)",
        targetHanzi = "生活",
        targetPinyin = "shēnghuó",
        correctAnswer = "shenghuo",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "u", "o", "a", "i", "b", "d", "j"),
        audioToSpeak = "生活"
    ),
    Exercise(
        id = "u35_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebiasaan / terbiasa",
        sentenceWithBlank = "习惯 (________)",
        targetHanzi = "习惯",
        targetPinyin = "xíguàn",
        correctAnswer = "xiguan",
        keyboardKeys = listOf("x", "i", "g", "u", "a", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "习惯"
    ),
    Exercise(
        id = "u35_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我已经 完全习惯 了这座 城市的 生活 节奏",
        targetPinyin = "Wǒyǐjīng wánquánxíguàn lezhèzuò chéngshìde shēnghuó jiézòu",
        targetTranslation = "Saya sudah sepenuhnya terbiasa dengan ritme kehidupan kota ini.",
        options = listOf(
            "Saya sudah sepenuhnya terbiasa dengan ritme kehidupan kota ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah sepenuhnya terbiasa dengan ritme kehidupan kota ini.",
        audioToSpeak = "我已经完全习惯了这座城市的生活节奏。"
    ),
    Exercise(
        id = "u35_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "养成 每天喝 温水和 散步的好 习惯受益 终身",
        targetPinyin = "Yǎngchéng měitiānhē wēnshuǐhé sànbùdehǎo xíguànshòuyì zhōngshēn",
        targetTranslation = "Membiasakan minum air hangat dan jalan santai setiap hari bermanfaat seumur hidup.",
        options = listOf(
            "Membiasakan minum air hangat dan jalan santai setiap hari bermanfaat seumur hidup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membiasakan minum air hangat dan jalan santai setiap hari bermanfaat seumur hidup.",
        audioToSpeak = "养成每天喝温水和散步的好习惯受益终身。"
    ),
    Exercise(
        id = "u35_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我已经 完全习惯 了这座 城市的 生活 节奏",
        targetPinyin = "Wǒyǐjīng wánquánxíguàn lezhèzuò chéngshìde shēnghuó jiézòu",
        targetTranslation = "Saya sudah sepenuhnya terbiasa dengan ritme kehidupan kota ini.",
        sentenceWithBlank = "Saya sudah sepenuhnya terbiasa dengan ritme ________ kota ini.",
        options = listOf("rumah", "kehidupan", "kamar mandi", "ruangan"),
        correctAnswer = "kehidupan",
        audioToSpeak = "我已经完全习惯了这座城市的生活节奏。"
    ),
    Exercise(
        id = "u35_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah sepenuhnya terbiasa dengan ritme kehidupan kota ini.",
        targetHanzi = "我已经 完全习惯 了这座 城市的 生活 节奏",
        targetPinyin = "Wǒyǐjīng wánquánxíguàn lezhèzuò chéngshìde shēnghuó jiézòu",
        wordChips = listOf("我已经:Wǒyǐjīng", "节奏:jiézòu", "了这座:lezhèzuò", "完全习惯:wánquánxíguàn", "城市的:chéngshìde", "生活:shēnghuó"),
        correctAnswer = "我已经,完全习惯,了这座,城市的,生活,节奏",
        illustrationRes = 0,
        audioToSpeak = "我已经完全习惯了这座城市的生活节奏。"
    ),
    Exercise(
        id = "u35_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Membiasakan minum air hangat dan jalan santai setiap hari bermanfaat seumur hidup.",
        targetHanzi = "养成 每天喝 温水和 散步的好 习惯受益 终身",
        targetPinyin = "Yǎngchéng měitiānhē wēnshuǐhé sànbùdehǎo xíguànshòuyì zhōngshēn",
        wordChips = listOf("散步的好:sànbùdehǎo", "养成:Yǎngchéng", "温水和:wēnshuǐhé", "每天喝:měitiānhē", "终身:zhōngshēn", "习惯受益:xíguànshòuyì"),
        correctAnswer = "养成,每天喝,温水和,散步的好,习惯受益,终身",
        audioToSpeak = "养成每天喝温水和散步的好习惯受益终身。"
    )
)
