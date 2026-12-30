package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab211Stage5Part1Exercises = listOf(
    Exercise(
        id = "u211_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听音乐是很好的情绪调节方式",
        targetPinyin = "Tīng yīnyuè shì hěn hǎo de qíngxù tiáojié fāngshì",
        targetTranslation = "Mendengarkan musik adalah cara bagus mengatur emosi.",
        dialogueSpeakerText = "这座城市的医疗保障体系很健全",
        dialogueSpeakerPinyin = "Zhè zuò chéngshì de yīliáo bǎozhàng tǐxì hěn jiànquán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("音乐:yīnyuè", "是:shì", "听:Tīng", "好:hǎo", "调节:tiáojié", "很:hěn", "情绪:qíngxù", "方式:fāngshì", "的:de"),
        correctAnswer = "听,音乐,是,很,好,的,情绪,调节,方式",
        audioToSpeak = "听音乐是很好的情绪调节方式"
    ),
    Exercise(
        id = "u211_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座城市的医疗保障体系很健全",
        targetPinyin = "Zhè zuò chéngshì de yīliáo bǎozhàng tǐxì hěn jiànquán",
        targetTranslation = "Sistem jaminan kesehatan kota ini sangat lengkap.",
        dialogueSpeakerText = "听音乐是很好的情绪调节方式",
        dialogueSpeakerPinyin = "Tīng yīnyuè shì hěn hǎo de qíngxù tiáojié fāngshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("座:zuò", "城市:chéngshì", "体系:tǐxì", "很:hěn", "的:de", "这:Zhè", "保障:bǎozhàng", "健全:jiànquán", "医疗:yīliáo"),
        correctAnswer = "这,座,城市,的,医疗,保障,体系,很,健全",
        audioToSpeak = "这座城市的医疗保障体系很健全"
    ),
    Exercise(
        id = "u211_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听音乐是很好的情绪调节方式",
        targetPinyin = "Tīng yīnyuè shì hěn hǎo de qíngxù tiáojié fāngshì",
        targetTranslation = "Mendengarkan musik adalah cara bagus mengatur emosi.",
        sentenceWithBlank = "____ 音乐 是 很 好 的 情绪 调节 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听:Tīng", "方式:fāngshì", "音乐:yīnyuè", "是:shì"),
        correctAnswer = "听,方式",
        audioToSpeak = "听音乐是很好的情绪调节方式"
    ),
    Exercise(
        id = "u211_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座城市的医疗保障体系很健全",
        targetPinyin = "Zhè zuò chéngshì de yīliáo bǎozhàng tǐxì hěn jiànquán",
        targetTranslation = "Sistem jaminan kesehatan kota ini sangat lengkap.",
        sentenceWithBlank = "____ 座 城市 的 医疗 保障 体系 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "健全:jiànquán", "座:zuò", "城市:chéngshì"),
        correctAnswer = "这,健全",
        audioToSpeak = "这座城市的医疗保障体系很健全"
    ),
    Exercise(
        id = "u211_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调节",
        targetPinyin = "tiáojié",
        targetTranslation = "mengatur / menyeimbangkan",
        correctAnswer = "mengatur / menyeimbangkan",
        audioToSpeak = "调节",
        pictureOptions = listOf(
            PictureOption("u211_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u211_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u211_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u211_s5_p1_opt1_1", "mengatur / menyeimbangkan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u211_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健全",
        targetPinyin = "jiànquán",
        targetTranslation = "sehat utuh",
        correctAnswer = "sehat utuh",
        audioToSpeak = "健全",
        pictureOptions = listOf(
            PictureOption("u211_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u211_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u211_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u211_s5_p1_opt2_1", "sehat utuh", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u211_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养老",
        targetPinyin = "yǎnglǎo",
        targetTranslation = "hari tua / pensiun",
        correctAnswer = "hari tua / pensiun",
        audioToSpeak = "养老",
        pictureOptions = listOf(
            PictureOption("u211_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u211_s5_p1_q3_pc1_opt1", "hari tua / pensiun", "", R.drawable.art_fam_home, true),
            PictureOption("u211_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u211_s5_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u211_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s5_p1_m3_1", "调节", "tiáojié", "mengatur / menyeimbangkan"),
            MatchPairItem("u211_s5_p1_m3_2", "健全", "jiànquán", "sehat utuh"),
            MatchPairItem("u211_s5_p1_m3_3", "养老", "yǎnglǎo", "hari tua / pensiun")
        )
    ),

    Exercise(
        id = "u211_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengatur / menyeimbangkan",
        sentenceWithBlank = "调节 (________)",
        targetHanzi = "调节",
        targetPinyin = "tiáojié",
        correctAnswer = "tiaojie",
        keyboardKeys = listOf("t", "i", "a", "o", "j", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "调节"
    ),

    Exercise(
        id = "u211_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sehat utuh",
        sentenceWithBlank = "健全 (________)",
        targetHanzi = "健全",
        targetPinyin = "jiànquán",
        correctAnswer = "jianquan",
        keyboardKeys = listOf("j", "i", "a", "n", "q", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "健全"
    ),

    Exercise(
        id = "u211_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听 音乐 是 很 好 的 情绪 调节 方式",
        targetPinyin = "Tīng yīnyuè shì hěn hǎo de qíngxù tiáojié fāngshì",
        targetTranslation = "Mendengarkan musik adalah cara bagus mengatur emosi.",
        correctAnswer = "Mendengarkan musik adalah cara bagus mengatur emosi.",
        audioToSpeak = "听音乐是很好的情绪调节方式",
        options = listOf(
            "Mendengarkan musik adalah cara bagus mengatur emosi.",
            "Suasana hari raya di jalan tua sangat kental.",
            "Pekan olahraga seru ini membuat semua tertawa terus.",
            "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton."
        )
    ),

    Exercise(
        id = "u211_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 城市 的 医疗 保障 体系 很 健全",
        targetPinyin = "Zhè zuò chéngshì de yīliáo bǎozhàng tǐxì hěn jiànquán",
        targetTranslation = "Sistem jaminan kesehatan kota ini sangat lengkap.",
        correctAnswer = "Sistem jaminan kesehatan kota ini sangat lengkap.",
        illustrationRes = 0,
        audioToSpeak = "这座城市的医疗保障体系很健全",
        options = listOf(
            "Sistem jaminan kesehatan kota ini sangat lengkap.",
            "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat.",
            "Tolong atur suhu AC secukupnya agar tidak masuk angin.",
            "Jalur MRT baru besok resmi mulai beroperasi."
        )
    ),

    Exercise(
        id = "u211_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengarkan musik adalah cara bagus mengatur emosi.",
        targetHanzi = "听 音乐 是 很 好 的 情绪 调节 方式",
        targetPinyin = "Tīng yīnyuè shì hěn hǎo de qíngxù tiáojié fāngshì",
        wordChips = listOf("音乐:yīnyuè", "是:shì", "听:Tīng", "好:hǎo", "调节:tiáojié", "很:hěn", "情绪:qíngxù", "方式:fāngshì", "的:de"),
        correctAnswer = "听,音乐,是,很,好,的,情绪,调节,方式",
        illustrationRes = 0,
        audioToSpeak = "听音乐是很好的情绪调节方式"
    ),

    Exercise(
        id = "u211_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sistem jaminan kesehatan kota ini sangat lengkap.",
        targetHanzi = "这 座 城市 的 医疗 保障 体系 很 健全",
        targetPinyin = "Zhè zuò chéngshì de yīliáo bǎozhàng tǐxì hěn jiànquán",
        wordChips = listOf("座:zuò", "城市:chéngshì", "体系:tǐxì", "很:hěn", "的:de", "这:Zhè", "保障:bǎozhàng", "健全:jiànquán", "医疗:yīliáo"),
        correctAnswer = "这,座,城市,的,医疗,保障,体系,很,健全",
        audioToSpeak = "这座城市的医疗保障体系很健全"
    )
)

val bab211Stage5Part2Exercises = listOf(
    Exercise(
        id = "u211_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健全",
        targetPinyin = "jiànquán",
        targetTranslation = "sehat utuh",
        correctAnswer = "sehat utuh",
        audioToSpeak = "健全",
        pictureOptions = listOf(
            PictureOption("u211_s5_p2_opt1_1", "sehat utuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u211_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u211_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u211_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u211_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养老",
        targetPinyin = "yǎnglǎo",
        targetTranslation = "hari tua / pensiun",
        correctAnswer = "hari tua / pensiun",
        audioToSpeak = "养老",
        pictureOptions = listOf(
            PictureOption("u211_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u211_s5_p2_opt2_1", "hari tua / pensiun", "", R.drawable.art_fam_home, true),
            PictureOption("u211_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u211_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u211_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调节",
        targetPinyin = "tiáojié",
        targetTranslation = "mengatur / menyeimbangkan",
        correctAnswer = "mengatur / menyeimbangkan",
        audioToSpeak = "调节",
        pictureOptions = listOf(
            PictureOption("u211_s5_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u211_s5_p2_q3_pc1_opt4", "mengatur / menyeimbangkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u211_s5_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u211_s5_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u211_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s5_p2_m3_1", "调节", "tiáojié", "mengatur / menyeimbangkan"),
            MatchPairItem("u211_s5_p2_m3_2", "健全", "jiànquán", "sehat utuh"),
            MatchPairItem("u211_s5_p2_m3_3", "养老", "yǎnglǎo", "hari tua / pensiun")
        )
    ),

    Exercise(
        id = "u211_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sehat utuh",
        sentenceWithBlank = "健全 (________)",
        targetHanzi = "健全",
        targetPinyin = "jiànquán",
        correctAnswer = "jianquan",
        keyboardKeys = listOf("j", "i", "a", "n", "q", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "健全"
    ),

    Exercise(
        id = "u211_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari tua / pensiun",
        sentenceWithBlank = "养老 (________)",
        targetHanzi = "养老",
        targetPinyin = "yǎnglǎo",
        correctAnswer = "yanglao",
        keyboardKeys = listOf("y", "a", "n", "g", "l", "o", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "养老"
    ),

    Exercise(
        id = "u211_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母 退休 后 打算 去 气候 温暖 的 地方 养老",
        targetPinyin = "Fùmǔ tuìxiū hòu dǎsuàn qù qìhòu wēnnuǎn de dìfang yǎnglǎo",
        targetTranslation = "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat.",
        correctAnswer = "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat.",
        audioToSpeak = "父母退休后打算去气候温暖的地方养老",
        options = listOf(
            "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat.",
            "Pekan olahraga seru ini membuat semua tertawa terus.",
            "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
            "Tema film ini sangat segar dan dekat dengan kenyataan."
        )
    ),

    Exercise(
        id = "u211_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 适当 调节 空调 温度 避免 着凉",
        targetPinyin = "Qǐng shìdàng tiáojié kōngtiáo wēndù bìmiǎn zháoliáng",
        targetTranslation = "Tolong atur suhu AC secukupnya agar tidak masuk angin.",
        correctAnswer = "Tolong atur suhu AC secukupnya agar tidak masuk angin.",
        illustrationRes = 0,
        audioToSpeak = "请适当调节空调温度避免着凉",
        options = listOf(
            "Tolong atur suhu AC secukupnya agar tidak masuk angin.",
            "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat.",
            "Jalur MRT baru besok resmi mulai beroperasi.",
            "Lomba cerdas cermat kali ini menyiapkan hadiah yang melimpah."
        )
    ),

    Exercise(
        id = "u211_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat.",
        targetHanzi = "父母 退休 后 打算 去 气候 温暖 的 地方 养老",
        targetPinyin = "Fùmǔ tuìxiū hòu dǎsuàn qù qìhòu wēnnuǎn de dìfang yǎnglǎo",
        wordChips = listOf("打算:dǎsuàn", "地方:dìfang", "父母:Fùmǔ", "后:hòu", "退休:tuìxiū", "养老:yǎnglǎo", "的:de", "温暖:wēnnuǎn", "去:qù", "气候:qìhòu"),
        correctAnswer = "父母,退休,后,打算,去,气候,温暖,的,地方,养老",
        illustrationRes = 0,
        audioToSpeak = "父母退休后打算去气候温暖的地方养老"
    ),

    Exercise(
        id = "u211_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong atur suhu AC secukupnya agar tidak masuk angin.",
        targetHanzi = "请 适当 调节 空调 温度 避免 着凉",
        targetPinyin = "Qǐng shìdàng tiáojié kōngtiáo wēndù bìmiǎn zháoliáng",
        wordChips = listOf("请:Qǐng", "着凉:zháoliáng", "空调:kōngtiáo", "调节:tiáojié", "温度:wēndù", "避免:bìmiǎn", "适当:shìdàng"),
        correctAnswer = "请,适当,调节,空调,温度,避免,着凉",
        audioToSpeak = "请适当调节空调温度避免着凉"
    )
)
