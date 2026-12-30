package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 27 - Stage 6: Urusan & Lupa
 * Kosakata: 事情 (shìqing), 忘 (wàng)
 */

val bab27Stage6Part1Exercises = listOf(
    Exercise(
        id = "u27_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事情很重要",
        targetPinyin = "Zhè jiàn shìqing hěn zhòngyào",
        targetTranslation = "Hal ini sangat penting.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("事情:shìqing", "重要:zhòngyào", "很:hěn", "这:Zhè", "件:jiàn"),
        correctAnswer = "这,件,事情,很,重要",
        audioToSpeak = "这件事情很重要。"
    ),
    Exercise(
        id = "u27_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别忘了带雨伞",
        targetPinyin = "Bié wàng le dài yǔsǎn",
        targetTranslation = "Jangan lupa membawa payung.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("别:Bié", "带:dài", "忘:wàng", "雨伞:yǔsǎn", "了:le"),
        correctAnswer = "别,忘,了,带,雨伞",
        audioToSpeak = "别忘了带雨伞。"
    ),
    Exercise(
        id = "u27_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事情很重要",
        targetPinyin = "Zhè jiàn shìqing hěn zhòngyào",
        targetTranslation = "Hal ini sangat penting.",
        sentenceWithBlank = "____ 件 事情 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "重要:zhòngyào", "事情:shìqing", "很:hěn"),
        correctAnswer = "这,重要",
        audioToSpeak = "这件事情很重要。"
    ),
    Exercise(
        id = "u27_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别忘了带雨伞",
        targetPinyin = "Bié wàng le dài yǔsǎn",
        targetTranslation = "Jangan lupa membawa payung.",
        sentenceWithBlank = "____ 忘 了 带 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "雨伞:yǔsǎn", "带:dài", "忘:wàng"),
        correctAnswer = "别,雨伞",
        audioToSpeak = "别忘了带雨伞。"
    ),
    Exercise(
        id = "u27_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事情",
        targetPinyin = "shìqing",
        targetTranslation = "urusan / hal / perkara",
        correctAnswer = "urusan / hal / perkara",
        audioToSpeak = "事情",
        pictureOptions = listOf(
            PictureOption("u27_s6_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u27_s6_p1_p1_1", "urusan / hal / perkara", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u27_s6_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u27_s6_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u27_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忘",
        targetPinyin = "wàng",
        targetTranslation = "lupa",
        correctAnswer = "lupa",
        audioToSpeak = "忘",
        pictureOptions = listOf(
            PictureOption("u27_s6_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u27_s6_p1_p2_1", "lupa", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u27_s6_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u27_s6_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u27_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s6_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u27_s6_p1_q3_pc1_opt3", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s6_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u27_s6_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u27_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s6_p1_q3_pc2_opt1", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s6_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u27_s6_p1_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u27_s6_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u27_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s6_p1_q3_1", "事情", "shìqing", "urusan / hal / perkara"),
            MatchPairItem("u27_s6_p1_q3_2", "忘", "wàng", "lupa"),
            MatchPairItem("u27_s6_p1_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s6_p1_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urusan / hal / perkara",
        sentenceWithBlank = "事情 (________)",
        targetHanzi = "事情",
        targetPinyin = "shìqing",
        correctAnswer = "shiqing",
        keyboardKeys = listOf("s", "h", "i", "q", "n", "g", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "事情"
    ),
    Exercise(
        id = "u27_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lupa",
        sentenceWithBlank = "忘 (________)",
        targetHanzi = "忘",
        targetPinyin = "wàng",
        correctAnswer = "wang",
        keyboardKeys = listOf("w", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "忘"
    ),
    Exercise(
        id = "u27_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 事情 很 重要",
        targetPinyin = "Zhè jiàn shìqing hěn zhòngyào",
        targetTranslation = "Hal ini sangat penting.",
        options = listOf(
            "Hal ini sangat penting.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hal ini sangat penting.",
        audioToSpeak = "这件事情很重要。"
    ),
    Exercise(
        id = "u27_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 忘 了 带 雨伞",
        targetPinyin = "Bié wàng le dài yǔsǎn",
        targetTranslation = "Jangan lupa membawa payung.",
        options = listOf(
            "Jangan lupa membawa payung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan lupa membawa payung.",
        audioToSpeak = "别忘了带雨伞。"
    ),
    Exercise(
        id = "u27_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 件 事情 很 重要",
        targetPinyin = "Zhè jiàn shìqing hěn zhòngyào",
        targetTranslation = "Hal ini sangat penting.",
        sentenceWithBlank = "Arti dari 「事情」 adalah ________.",
        options = listOf("melukis", "hobi", "urusan", "bunga"),
        correctAnswer = "urusan",
        audioToSpeak = "这件事情很重要。"
    ),
    Exercise(
        id = "u27_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hal ini sangat penting.",
        targetHanzi = "这 件 事情 很 重要",
        targetPinyin = "Zhè jiàn shìqing hěn zhòngyào",
        wordChips = listOf("事情:shìqing", "重要:zhòngyào", "很:hěn", "这:Zhè", "件:jiàn"),
        correctAnswer = "这,件,事情,很,重要",
        illustrationRes = 0,
        audioToSpeak = "这件事情很重要。"
    ),
    Exercise(
        id = "u27_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan lupa membawa payung.",
        targetHanzi = "别 忘 了 带 雨伞",
        targetPinyin = "Bié wàng le dài yǔsǎn",
        wordChips = listOf("别:Bié", "带:dài", "忘:wàng", "雨伞:yǔsǎn", "了:le"),
        correctAnswer = "别,忘,了,带,雨伞",
        audioToSpeak = "别忘了带雨伞。"
    )
)

val bab27Stage6Part2Exercises = listOf(
    Exercise(
        id = "u27_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事情",
        targetPinyin = "shìqing",
        targetTranslation = "urusan / hal / perkara",
        correctAnswer = "urusan / hal / perkara",
        audioToSpeak = "事情",
        pictureOptions = listOf(
            PictureOption("u27_s6_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u27_s6_p2_p1_1", "urusan / hal / perkara", "", R.drawable.art_edu_study, true),
            PictureOption("u27_s6_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u27_s6_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u27_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忘",
        targetPinyin = "wàng",
        targetTranslation = "lupa",
        correctAnswer = "lupa",
        audioToSpeak = "忘",
        pictureOptions = listOf(
            PictureOption("u27_s6_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u27_s6_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u27_s6_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u27_s6_p2_p2_1", "lupa", "", R.drawable.art_expr_oops_sorry, true)
        )
    ),
    Exercise(
        id = "u27_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s6_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u27_s6_p2_q3_pc1_opt1", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s6_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u27_s6_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u27_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s6_p2_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u27_s6_p2_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u27_s6_p2_q3_pc2_opt4", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s6_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u27_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s6_p2_q3_1", "事情", "shìqing", "urusan / hal / perkara"),
            MatchPairItem("u27_s6_p2_q3_2", "忘", "wàng", "lupa"),
            MatchPairItem("u27_s6_p2_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s6_p2_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urusan / hal / perkara",
        sentenceWithBlank = "事情 (________)",
        targetHanzi = "事情",
        targetPinyin = "shìqing",
        correctAnswer = "shiqing",
        keyboardKeys = listOf("s", "h", "i", "q", "n", "g", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "事情"
    ),
    Exercise(
        id = "u27_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lupa",
        sentenceWithBlank = "忘 (________)",
        targetHanzi = "忘",
        targetPinyin = "wàng",
        correctAnswer = "wang",
        keyboardKeys = listOf("w", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "忘"
    ),
    Exercise(
        id = "u27_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天的 事情今天 做完 明天 才更 轻松",
        targetPinyin = "Jīntiānde shìqingjīntiān zuòwán míngtiān cáigèng qīngsōng",
        targetTranslation = "Selesaikan urusan hari ini hari ini juga agar besok lebih santai.",
        options = listOf(
            "Selesaikan urusan hari ini hari ini juga agar besok lebih santai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selesaikan urusan hari ini hari ini juga agar besok lebih santai.",
        audioToSpeak = "今天的事情今天做完明天才更轻松。"
    ),
    Exercise(
        id = "u27_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真 不好意思 我忘记 回复 你的 消息了",
        targetPinyin = "Zhēn bùhǎoyìsi wǒwàngjì huífù nǐde xiāoxile",
        targetTranslation = "Maaf sekali, saya lupa membalas pesanmu.",
        options = listOf(
            "Maaf sekali, saya lupa membalas pesanmu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Maaf sekali, saya lupa membalas pesanmu.",
        audioToSpeak = "真不好意思我忘记回复你的消息了。"
    ),
    Exercise(
        id = "u27_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天的 事情今天 做完 明天 才更 轻松",
        targetPinyin = "Jīntiānde shìqingjīntiān zuòwán míngtiān cáigèng qīngsōng",
        targetTranslation = "Selesaikan urusan hari ini hari ini juga agar besok lebih santai.",
        sentenceWithBlank = "Selesaikan ________ hari ini hari ini juga agar besok lebih santai.",
        options = listOf("urusan", "bunga", "hobi", "melukis"),
        correctAnswer = "urusan",
        audioToSpeak = "今天的事情今天做完明天才更轻松。"
    ),
    Exercise(
        id = "u27_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesaikan urusan hari ini hari ini juga agar besok lebih santai.",
        targetHanzi = "今天的 事情今天 做完 明天 才更 轻松",
        targetPinyin = "Jīntiānde shìqingjīntiān zuòwán míngtiān cáigèng qīngsōng",
        wordChips = listOf("才更:cáigèng", "轻松:qīngsōng", "事情今天:shìqingjīntiān", "做完:zuòwán", "明天:míngtiān", "今天的:Jīntiānde"),
        correctAnswer = "今天的,事情今天,做完,明天,才更,轻松",
        illustrationRes = 0,
        audioToSpeak = "今天的事情今天做完明天才更轻松。"
    ),
    Exercise(
        id = "u27_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Maaf sekali, saya lupa membalas pesanmu.",
        targetHanzi = "真 不好意思 我忘记 回复 你的 消息了",
        targetPinyin = "Zhēn bùhǎoyìsi wǒwàngjì huífù nǐde xiāoxile",
        wordChips = listOf("真:Zhēn", "回复:huífù", "我忘记:wǒwàngjì", "你的:nǐde", "消息了:xiāoxile", "不好意思:bùhǎoyìsi"),
        correctAnswer = "真,不好意思,我忘记,回复,你的,消息了",
        audioToSpeak = "真不好意思我忘记回复你的消息了。"
    )
)
