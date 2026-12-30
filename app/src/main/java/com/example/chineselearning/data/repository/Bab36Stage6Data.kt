package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 36 - Stage 6: Pohon, Mengurus & Cara
 * Kosakata: 树 (shù), 办 (bàn), 办法 (bànfǎ)
 */

val bab36Stage6Part1Exercises = listOf(
    Exercise(
        id = "u36_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "路边种满了大树",
        targetPinyin = "Lùbiān zhòngmǎn le dà shù",
        targetTranslation = "Di pinggir jalan ditanami banyak pohon besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("路边:Lùbiān", "了:le", "种满:zhòngmǎn", "大:dà", "树:shù"),
        correctAnswer = "路边,种满,了,大,树",
        audioToSpeak = "路边种满了大树。"
    ),
    Exercise(
        id = "u36_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别急总会有办法的",
        targetPinyin = "Biéjí zǒnghuì yǒu bànfǎ de",
        targetTranslation = "Jangan panik, pasti ada jalan keluarnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "别急:Biéjí", "办法:bànfǎ", "有:yǒu", "总会:zǒnghuì"),
        correctAnswer = "别急,总会,有,办法,的",
        audioToSpeak = "别急总会有办法的。"
    ),
    Exercise(
        id = "u36_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "路边种满了大树",
        targetPinyin = "Lùbiān zhòngmǎn le dà shù",
        targetTranslation = "Di pinggir jalan ditanami banyak pohon besar.",
        sentenceWithBlank = "____ 种满 了 大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("路边:Lùbiān", "树:shù", "了:le", "种满:zhòngmǎn"),
        correctAnswer = "路边,树",
        audioToSpeak = "路边种满了大树。"
    ),
    Exercise(
        id = "u36_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别急总会有办法的",
        targetPinyin = "Biéjí zǒnghuì yǒu bànfǎ de",
        targetTranslation = "Jangan panik, pasti ada jalan keluarnya.",
        sentenceWithBlank = "____ 总会 有 办法 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别急:Biéjí", "的:de", "办法:bànfǎ", "有:yǒu"),
        correctAnswer = "别急,的",
        audioToSpeak = "别急总会有办法的。"
    ),
    Exercise(
        id = "u36_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树",
        targetPinyin = "shù",
        targetTranslation = "pohon",
        correctAnswer = "pohon",
        audioToSpeak = "树",
        pictureOptions = listOf(
            PictureOption("u36_s6_p1_p1_1", "pohon", "", R.drawable.art_city_village, true),
            PictureOption("u36_s6_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u36_s6_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s6_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u36_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办",
        targetPinyin = "bàn",
        targetTranslation = "mengurus / mengadakan",
        correctAnswer = "mengurus / mengadakan",
        audioToSpeak = "办",
        pictureOptions = listOf(
            PictureOption("u36_s6_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u36_s6_p1_p2_1", "mengurus / mengadakan", "", R.drawable.art_person_guru, true),
            PictureOption("u36_s6_p1_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u36_s6_p1_p2_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u36_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s6_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u36_s6_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u36_s6_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u36_s6_p1_q3_pc1_opt3", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u36_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s6_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u36_s6_p1_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u36_s6_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u36_s6_p1_q3_pc2_opt1", "kompleks perumahan", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u36_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s6_p1_q3_1", "树", "shù", "pohon"),
            MatchPairItem("u36_s6_p1_q3_2", "办", "bàn", "mengurus / mengadakan"),
            MatchPairItem("u36_s6_p1_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s6_p1_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pohon",
        sentenceWithBlank = "树 (________)",
        targetHanzi = "树",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "树"
    ),
    Exercise(
        id = "u36_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus / mengadakan",
        sentenceWithBlank = "办 (________)",
        targetHanzi = "办",
        targetPinyin = "bàn",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "办"
    ),
    Exercise(
        id = "u36_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路边 种满 了 大 树",
        targetPinyin = "Lùbiān zhòngmǎn le dà shù",
        targetTranslation = "Di pinggir jalan ditanami banyak pohon besar.",
        options = listOf(
            "Di pinggir jalan ditanami banyak pohon besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pinggir jalan ditanami banyak pohon besar.",
        audioToSpeak = "路边种满了大树。"
    ),
    Exercise(
        id = "u36_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别急 总会 有 办法 的",
        targetPinyin = "Biéjí zǒnghuì yǒu bànfǎ de",
        targetTranslation = "Jangan panik, pasti ada jalan keluarnya.",
        options = listOf(
            "Jangan panik, pasti ada jalan keluarnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan panik, pasti ada jalan keluarnya.",
        audioToSpeak = "别急总会有办法的。"
    ),
    Exercise(
        id = "u36_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "路边 种满 了 大 树",
        targetPinyin = "Lùbiān zhòngmǎn le dà shù",
        targetTranslation = "Di pinggir jalan ditanami banyak pohon besar.",
        sentenceWithBlank = "Di pinggir jalan ditanami banyak ________ besar.",
        options = listOf("di sekitar", "tangga", "pohon", "kompleks perumahan"),
        correctAnswer = "pohon",
        audioToSpeak = "路边种满了大树。"
    ),
    Exercise(
        id = "u36_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pinggir jalan ditanami banyak pohon besar.",
        targetHanzi = "路边 种满 了 大 树",
        targetPinyin = "Lùbiān zhòngmǎn le dà shù",
        wordChips = listOf("路边:Lùbiān", "了:le", "种满:zhòngmǎn", "大:dà", "树:shù"),
        correctAnswer = "路边,种满,了,大,树",
        illustrationRes = 0,
        audioToSpeak = "路边种满了大树。"
    ),
    Exercise(
        id = "u36_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan panik, pasti ada jalan keluarnya.",
        targetHanzi = "别急 总会 有 办法 的",
        targetPinyin = "Biéjí zǒnghuì yǒu bànfǎ de",
        wordChips = listOf("的:de", "别急:Biéjí", "办法:bànfǎ", "有:yǒu", "总会:zǒnghuì"),
        correctAnswer = "别急,总会,有,办法,的",
        audioToSpeak = "别急总会有办法的。"
    )
)

val bab36Stage6Part2Exercises = listOf(
    Exercise(
        id = "u36_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办",
        targetPinyin = "bàn",
        targetTranslation = "mengurus / mengadakan",
        correctAnswer = "mengurus / mengadakan",
        audioToSpeak = "办",
        pictureOptions = listOf(
            PictureOption("u36_s6_p2_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u36_s6_p2_p1_1", "mengurus / mengadakan", "", R.drawable.art_person_guru, true),
            PictureOption("u36_s6_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u36_s6_p2_p1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u36_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办法",
        targetPinyin = "bànfǎ",
        targetTranslation = "cara / solusi",
        correctAnswer = "cara / solusi",
        audioToSpeak = "办法",
        pictureOptions = listOf(
            PictureOption("u36_s6_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u36_s6_p2_p2_1", "cara / solusi", "", R.drawable.art_log_question, true),
            PictureOption("u36_s6_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u36_s6_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u36_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s6_p2_q3_pc1_opt2", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s6_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u36_s6_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u36_s6_p2_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u36_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s6_p2_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u36_s6_p2_q3_pc2_opt3", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s6_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u36_s6_p2_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u36_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s6_p2_q3_1", "办", "bàn", "mengurus / mengadakan"),
            MatchPairItem("u36_s6_p2_q3_2", "办法", "bànfǎ", "cara / solusi"),
            MatchPairItem("u36_s6_p2_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s6_p2_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus / mengadakan",
        sentenceWithBlank = "办 (________)",
        targetHanzi = "办",
        targetPinyin = "bàn",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "办"
    ),
    Exercise(
        id = "u36_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara / solusi",
        sentenceWithBlank = "办法 (________)",
        targetHanzi = "办法",
        targetPinyin = "bànfǎ",
        correctAnswer = "banfa",
        keyboardKeys = listOf("b", "a", "n", "f", "e", "i", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "办法"
    ),
    Exercise(
        id = "u36_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我今天 上午去 银行 办了 一张新 储蓄卡",
        targetPinyin = "Wǒjīntiān shàngwǔqù yínháng bànle yìzhāngxīn chǔxùkǎ",
        targetTranslation = "Pagi ini saya pergi ke bank mengurus satu kartu tabungan baru.",
        options = listOf(
            "Pagi ini saya pergi ke bank mengurus satu kartu tabungan baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi ini saya pergi ke bank mengurus satu kartu tabungan baru.",
        audioToSpeak = "我今天上午去银行办了一张新储蓄卡。"
    ),
    Exercise(
        id = "u36_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到问题 冷静 思考 一定能 找到好 办法",
        targetPinyin = "Yùdàowèntí lěngjìng sīkǎo yídìngnéng zhǎodàohǎo bànfǎ",
        targetTranslation = "Menghadapi masalah dengan tenang pasti bisa menemukan solusi yang baik.",
        options = listOf(
            "Menghadapi masalah dengan tenang pasti bisa menemukan solusi yang baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menghadapi masalah dengan tenang pasti bisa menemukan solusi yang baik.",
        audioToSpeak = "遇到问题冷静思考一定能找到好办法。"
    ),
    Exercise(
        id = "u36_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我今天 上午去 银行 办了 一张新 储蓄卡",
        targetPinyin = "Wǒjīntiān shàngwǔqù yínháng bànle yìzhāngxīn chǔxùkǎ",
        targetTranslation = "Pagi ini saya pergi ke bank mengurus satu kartu tabungan baru.",
        sentenceWithBlank = "Pagi ini saya pergi ke bank ________ satu kartu tabungan baru.",
        options = listOf("di sekitar", "mengurus", "kompleks perumahan", "tangga"),
        correctAnswer = "mengurus",
        audioToSpeak = "我今天上午去银行办了一张新储蓄卡。"
    ),
    Exercise(
        id = "u36_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi ini saya pergi ke bank mengurus satu kartu tabungan baru.",
        targetHanzi = "我今天 上午去 银行 办了 一张新 储蓄卡",
        targetPinyin = "Wǒjīntiān shàngwǔqù yínháng bànle yìzhāngxīn chǔxùkǎ",
        wordChips = listOf("储蓄卡:chǔxùkǎ", "我今天:Wǒjīntiān", "办了:bànle", "一张新:yìzhāngxīn", "上午去:shàngwǔqù", "银行:yínháng"),
        correctAnswer = "我今天,上午去,银行,办了,一张新,储蓄卡",
        illustrationRes = 0,
        audioToSpeak = "我今天上午去银行办了一张新储蓄卡。"
    ),
    Exercise(
        id = "u36_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menghadapi masalah dengan tenang pasti bisa menemukan solusi yang baik.",
        targetHanzi = "遇到问题 冷静 思考 一定能 找到好 办法",
        targetPinyin = "Yùdàowèntí lěngjìng sīkǎo yídìngnéng zhǎodàohǎo bànfǎ",
        wordChips = listOf("一定能:yídìngnéng", "冷静:lěngjìng", "思考:sīkǎo", "找到好:zhǎodàohǎo", "办法:bànfǎ", "遇到问题:Yùdàowèntí"),
        correctAnswer = "遇到问题,冷静,思考,一定能,找到好,办法",
        audioToSpeak = "遇到问题冷静思考一定能找到好办法。"
    )
)
