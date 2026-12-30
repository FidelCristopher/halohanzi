package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab186Stage3Part1Exercises = listOf(
    Exercise(
        id = "u186_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我真佩服她的耐心和勇气",
        targetPinyin = "Wǒ zhēn pèifú tā de nàixīn hé yǒngqì",
        targetTranslation = "Saya sungguh mengagumi kesabaran dan keberaniannya.",
        dialogueSpeakerText = "他这个举动让大家很感动",
        dialogueSpeakerPinyin = "Tā zhège jǔdòng ràng dàjiā hěn gǎndòng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "耐心:nàixīn", "佩服:pèifú", "真:zhēn", "和:hé", "勇气:yǒngqì", "我:Wǒ", "她:tā"),
        correctAnswer = "我,真,佩服,她,的,耐心,和,勇气",
        audioToSpeak = "我真佩服她的耐心和勇气"
    ),
    Exercise(
        id = "u186_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他这个举动让大家很感动",
        targetPinyin = "Tā zhège jǔdòng ràng dàjiā hěn gǎndòng",
        targetTranslation = "Tindakannya ini membuat semua orang terharu.",
        dialogueSpeakerText = "我真佩服她的耐心和勇气",
        dialogueSpeakerPinyin = "Wǒ zhēn pèifú tā de nàixīn hé yǒngqì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("举动:jǔdòng", "很:hěn", "大家:dàjiā", "他:Tā", "这个:zhège", "让:ràng", "感动:gǎndòng"),
        correctAnswer = "他,这个,举动,让,大家,很,感动",
        audioToSpeak = "他这个举动让大家很感动"
    ),
    Exercise(
        id = "u186_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我真佩服她的耐心和勇气",
        targetPinyin = "Wǒ zhēn pèifú tā de nàixīn hé yǒngqì",
        targetTranslation = "Saya sungguh mengagumi kesabaran dan keberaniannya.",
        sentenceWithBlank = "____ 真 佩服 她 的 耐心 和 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "勇气:yǒngqì", "的:de", "耐心:nàixīn"),
        correctAnswer = "我,勇气",
        audioToSpeak = "我真佩服她的耐心和勇气"
    ),
    Exercise(
        id = "u186_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他这个举动让大家很感动",
        targetPinyin = "Tā zhège jǔdòng ràng dàjiā hěn gǎndòng",
        targetTranslation = "Tindakannya ini membuat semua orang terharu.",
        sentenceWithBlank = "____ 这个 举动 让 大家 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "感动:gǎndòng", "举动:jǔdòng", "很:hěn"),
        correctAnswer = "他,感动",
        audioToSpeak = "他这个举动让大家很感动"
    ),
    Exercise(
        id = "u186_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "佩服",
        targetPinyin = "pèifú",
        targetTranslation = "mengagumi / kagum",
        correctAnswer = "mengagumi / kagum",
        audioToSpeak = "佩服",
        pictureOptions = listOf(
            PictureOption("u186_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u186_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u186_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u186_s3_p1_opt1_1", "mengagumi / kagum", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u186_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举动",
        targetPinyin = "jǔdòng",
        targetTranslation = "tindakan / gerak-gerik",
        correctAnswer = "tindakan / gerak-gerik",
        audioToSpeak = "举动",
        pictureOptions = listOf(
            PictureOption("u186_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u186_s3_p1_opt2_1", "tindakan / gerak-gerik", "", R.drawable.art_nature_bird, true),
            PictureOption("u186_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u186_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u186_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情形",
        targetPinyin = "qíngxing",
        targetTranslation = "keadaan / situasi",
        correctAnswer = "keadaan / situasi",
        audioToSpeak = "情形",
        pictureOptions = listOf(
            PictureOption("u186_s3_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u186_s3_p1_q3_pc1_opt3", "keadaan / situasi", "", R.drawable.art_rel_couple, true),
            PictureOption("u186_s3_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u186_s3_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u186_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s3_p1_m3_1", "佩服", "pèifú", "mengagumi / kagum"),
            MatchPairItem("u186_s3_p1_m3_2", "举动", "jǔdòng", "tindakan / gerak-gerik"),
            MatchPairItem("u186_s3_p1_m3_3", "情形", "qíngxing", "keadaan / situasi")
        )
    ),

    Exercise(
        id = "u186_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengagumi / kagum",
        sentenceWithBlank = "佩服 (________)",
        targetHanzi = "佩服",
        targetPinyin = "pèifú",
        correctAnswer = "peifu",
        keyboardKeys = listOf("p", "e", "i", "f", "u", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "佩服"
    ),

    Exercise(
        id = "u186_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tindakan / gerak-gerik",
        sentenceWithBlank = "举动 (________)",
        targetHanzi = "举动",
        targetPinyin = "jǔdòng",
        correctAnswer = "judong",
        keyboardKeys = listOf("j", "u", "d", "o", "n", "g", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "举动"
    ),

    Exercise(
        id = "u186_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 真 佩服 她 的 耐心 和 勇气",
        targetPinyin = "Wǒ zhēn pèifú tā de nàixīn hé yǒngqì",
        targetTranslation = "Saya sungguh mengagumi kesabaran dan keberaniannya.",
        correctAnswer = "Saya sungguh mengagumi kesabaran dan keberaniannya.",
        audioToSpeak = "我真佩服她的耐心和勇气",
        options = listOf(
            "Saya sungguh mengagumi kesabaran dan keberaniannya.",
            "Anak muda harus punya semangat dalam bekerja.",
            "Tindakannya ini membuat semua orang terharu.",
            "Situasi saat itu lebih rumit dari bayangan."
        )
    ),

    Exercise(
        id = "u186_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 这个 举动 让 大家 很 感动",
        targetPinyin = "Tā zhège jǔdòng ràng dàjiā hěn gǎndòng",
        targetTranslation = "Tindakannya ini membuat semua orang terharu.",
        correctAnswer = "Tindakannya ini membuat semua orang terharu.",
        illustrationRes = 0,
        audioToSpeak = "他这个举动让大家很感动",
        options = listOf(
            "Tindakannya ini membuat semua orang terharu.",
            "Suara ibu saat berbicara selalu sangat lembut.",
            "Melihat anak selelah ini saya sungguh merasa iba.",
            "Dorongan keluargalah yang menopang saya."
        )
    ),

    Exercise(
        id = "u186_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sungguh mengagumi kesabaran dan keberaniannya.",
        targetHanzi = "我 真 佩服 她 的 耐心 和 勇气",
        targetPinyin = "Wǒ zhēn pèifú tā de nàixīn hé yǒngqì",
        wordChips = listOf("的:de", "耐心:nàixīn", "佩服:pèifú", "真:zhēn", "和:hé", "勇气:yǒngqì", "我:Wǒ", "她:tā"),
        correctAnswer = "我,真,佩服,她,的,耐心,和,勇气",
        illustrationRes = 0,
        audioToSpeak = "我真佩服她的耐心和勇气"
    ),

    Exercise(
        id = "u186_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tindakannya ini membuat semua orang terharu.",
        targetHanzi = "他 这个 举动 让 大家 很 感动",
        targetPinyin = "Tā zhège jǔdòng ràng dàjiā hěn gǎndòng",
        wordChips = listOf("举动:jǔdòng", "很:hěn", "大家:dàjiā", "他:Tā", "这个:zhège", "让:ràng", "感动:gǎndòng"),
        correctAnswer = "他,这个,举动,让,大家,很,感动",
        audioToSpeak = "他这个举动让大家很感动"
    )
)

val bab186Stage3Part2Exercises = listOf(
    Exercise(
        id = "u186_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举动",
        targetPinyin = "jǔdòng",
        targetTranslation = "tindakan / gerak-gerik",
        correctAnswer = "tindakan / gerak-gerik",
        audioToSpeak = "举动",
        pictureOptions = listOf(
            PictureOption("u186_s3_p2_opt1_1", "tindakan / gerak-gerik", "", R.drawable.art_nature_bird, true),
            PictureOption("u186_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u186_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u186_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u186_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情形",
        targetPinyin = "qíngxing",
        targetTranslation = "keadaan / situasi",
        correctAnswer = "keadaan / situasi",
        audioToSpeak = "情形",
        pictureOptions = listOf(
            PictureOption("u186_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u186_s3_p2_opt2_1", "keadaan / situasi", "", R.drawable.art_rel_couple, true),
            PictureOption("u186_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u186_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u186_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "佩服",
        targetPinyin = "pèifú",
        targetTranslation = "mengagumi / kagum",
        correctAnswer = "mengagumi / kagum",
        audioToSpeak = "佩服",
        pictureOptions = listOf(
            PictureOption("u186_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u186_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u186_s3_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u186_s3_p2_q3_pc1_opt4", "mengagumi / kagum", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u186_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s3_p2_m3_1", "佩服", "pèifú", "mengagumi / kagum"),
            MatchPairItem("u186_s3_p2_m3_2", "举动", "jǔdòng", "tindakan / gerak-gerik"),
            MatchPairItem("u186_s3_p2_m3_3", "情形", "qíngxing", "keadaan / situasi")
        )
    ),

    Exercise(
        id = "u186_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tindakan / gerak-gerik",
        sentenceWithBlank = "举动 (________)",
        targetHanzi = "举动",
        targetPinyin = "jǔdòng",
        correctAnswer = "judong",
        keyboardKeys = listOf("j", "u", "d", "o", "n", "g", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "举动"
    ),

    Exercise(
        id = "u186_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keadaan / situasi",
        sentenceWithBlank = "情形 (________)",
        targetHanzi = "情形",
        targetPinyin = "qíngxing",
        correctAnswer = "qingxing",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "情形"
    ),

    Exercise(
        id = "u186_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当时 的 情形 比 想象 中 复杂",
        targetPinyin = "Dāngshí de qíngxing bǐ xiǎngxiàng zhōng fùzá",
        targetTranslation = "Situasi saat itu lebih rumit dari bayangan.",
        correctAnswer = "Situasi saat itu lebih rumit dari bayangan.",
        audioToSpeak = "当时的情形比想象中复杂",
        options = listOf(
            "Situasi saat itu lebih rumit dari bayangan.",
            "Saya sungguh mengagumi kesabaran dan keberaniannya.",
            "Tindakannya ini membuat semua orang terharu.",
            "Tindakannya yang tenang meraih kekaguman semua orang."
        )
    ),

    Exercise(
        id = "u186_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 冷静 的 举动 赢得 了 大家 的 佩服",
        targetPinyin = "Tā lěngjìng de jǔdòng yíngdé le dàjiā de pèifú",
        targetTranslation = "Tindakannya yang tenang meraih kekaguman semua orang.",
        correctAnswer = "Tindakannya yang tenang meraih kekaguman semua orang.",
        illustrationRes = 0,
        audioToSpeak = "他冷静的举动赢得了大家的佩服",
        options = listOf(
            "Tindakannya yang tenang meraih kekaguman semua orang.",
            "Melihat anak selelah ini saya sungguh merasa iba.",
            "Dorongan keluargalah yang menopang saya.",
            "Dia menghibur temannya yang sedih dengan lembut."
        )
    ),

    Exercise(
        id = "u186_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Situasi saat itu lebih rumit dari bayangan.",
        targetHanzi = "当时 的 情形 比 想象 中 复杂",
        targetPinyin = "Dāngshí de qíngxing bǐ xiǎngxiàng zhōng fùzá",
        wordChips = listOf("情形:qíngxing", "的:de", "想象:xiǎngxiàng", "比:bǐ", "中:zhōng", "当时:Dāngshí", "复杂:fùzá"),
        correctAnswer = "当时,的,情形,比,想象,中,复杂",
        illustrationRes = 0,
        audioToSpeak = "当时的情形比想象中复杂"
    ),

    Exercise(
        id = "u186_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tindakannya yang tenang meraih kekaguman semua orang.",
        targetHanzi = "他 冷静 的 举动 赢得 了 大家 的 佩服",
        targetPinyin = "Tā lěngjìng de jǔdòng yíngdé le dàjiā de pèifú",
        wordChips = listOf("了:le", "冷静:lěngjìng", "佩服:pèifú", "大家:dàjiā", "他:Tā", "的:de", "的:de", "赢得:yíngdé", "举动:jǔdòng"),
        correctAnswer = "他,冷静,的,举动,赢得,了,大家,的,佩服",
        audioToSpeak = "他冷静的举动赢得了大家的佩服"
    )
)
