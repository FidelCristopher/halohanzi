package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage7Part1Exercises = listOf(
    Exercise(
        id = "u163_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新郎今天很帅。",
        targetPinyin = "Xīnláng jīntiān hěn shuài.",
        targetTranslation = "Pengantin pria hari ini sangat tampan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "帅。:shuài.", "新郎:Xīnláng", "今天:jīntiān"),
        correctAnswer = "新郎,今天,很,帅。",
        audioToSpeak = "新郎今天很帅。"
    ),
    Exercise(
        id = "u163_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新娘真漂亮啊！",
        targetPinyin = "Xīnniáng zhēn piàoliang a!",
        targetTranslation = "Pengantin wanita sungguh cantik!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("啊！:a!", "新娘:Xīnniáng", "漂亮:piàoliang", "真:zhēn"),
        correctAnswer = "新娘,真,漂亮,啊！",
        audioToSpeak = "新娘真漂亮啊！"
    ),
    Exercise(
        id = "u163_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新郎今天很帅。",
        targetPinyin = "Xīnláng jīntiān hěn shuài.",
        targetTranslation = "Pengantin pria hari ini sangat tampan.",
        sentenceWithBlank = "____ 今天 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新郎:Xīnláng", "帅。:shuài.", "很:hěn", "今天:jīntiān"),
        correctAnswer = "新郎,帅。",
        audioToSpeak = "新郎今天很帅。"
    ),
    Exercise(
        id = "u163_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新娘真漂亮啊！",
        targetPinyin = "Xīnniáng zhēn piàoliang a!",
        targetTranslation = "Pengantin wanita sungguh cantik!",
        sentenceWithBlank = "____ 真 漂亮 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新娘:Xīnniáng", "啊！:a!", "漂亮:piàoliang", "真:zhēn"),
        correctAnswer = "新娘,啊！",
        audioToSpeak = "新娘真漂亮啊！"
    ),
    Exercise(
        id = "u163_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新郎",
        targetPinyin = "xīnláng",
        targetTranslation = "Pengantin pria",
        correctAnswer = "Pengantin pria",
        audioToSpeak = "新郎",
        pictureOptions = listOf(
            PictureOption("u163_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u163_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u163_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u163_s7_p1_opt1_1", "Pengantin pria", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u163_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新娘",
        targetPinyin = "xīnniáng",
        targetTranslation = "Pengantin wanita",
        correctAnswer = "Pengantin wanita",
        audioToSpeak = "新娘",
        pictureOptions = listOf(
            PictureOption("u163_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u163_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u163_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u163_s7_p1_opt2_1", "Pengantin wanita", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u163_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s7_p1_m3_1", "新郎", "xīnláng", "Pengantin pria"),
            MatchPairItem("u163_s7_p1_m3_2", "新娘", "xīnniáng", "Pengantin wanita")
        )
    ),

    Exercise(
        id = "u163_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengantin pria",
        sentenceWithBlank = "新郎 (________)",
        targetHanzi = "新郎",
        targetPinyin = "xīnláng",
        correctAnswer = "xinlang",
        keyboardKeys = listOf("x", "i", "n", "l", "a", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "新郎"
    ),

    Exercise(
        id = "u163_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengantin wanita",
        sentenceWithBlank = "新娘 (________)",
        targetHanzi = "新娘",
        targetPinyin = "xīnniáng",
        correctAnswer = "xinniang",
        keyboardKeys = listOf("x", "i", "n", "a", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "新娘"
    ),

    Exercise(
        id = "u163_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新郎 今天 很 帅。",
        targetPinyin = "Xīnláng jīntiān hěn shuài.",
        targetTranslation = "Pengantin pria hari ini sangat tampan.",
        correctAnswer = "Pengantin pria hari ini sangat tampan.",
        audioToSpeak = "新郎今天很帅。",
        options = listOf(
            "Pengantin pria hari ini sangat tampan.",
            "Pekerjaan baru membawa banyak tantangan bagi saya.",
            "Ayahnya adalah seorang pengusaha.",
            "Hari ini belanja ada potongan harga."
        )
    ),

    Exercise(
        id = "u163_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新娘 真 漂亮 啊！",
        targetPinyin = "Xīnniáng zhēn piàoliang a!",
        targetTranslation = "Pengantin wanita sungguh cantik!",
        correctAnswer = "Pengantin wanita sungguh cantik!",
        illustrationRes = 0,
        audioToSpeak = "新娘真漂亮啊！",
        options = listOf(
            "Pengantin wanita sungguh cantik!",
            "Ibu membantu saya memilih sepasang sepatu.",
            "Pengantin pria hari ini sangat tampan.",
            "Semua orang mendoakan pengantin pria dan wanita."
        )
    ),

    Exercise(
        id = "u163_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengantin pria hari ini sangat tampan.",
        targetHanzi = "新郎 今天 很 帅。",
        targetPinyin = "Xīnláng jīntiān hěn shuài.",
        wordChips = listOf("很:hěn", "帅。:shuài.", "新郎:Xīnláng", "今天:jīntiān"),
        correctAnswer = "新郎,今天,很,帅。",
        illustrationRes = 0,
        audioToSpeak = "新郎今天很帅。"
    ),

    Exercise(
        id = "u163_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengantin wanita sungguh cantik!",
        targetHanzi = "新娘 真 漂亮 啊！",
        targetPinyin = "Xīnniáng zhēn piàoliang a!",
        wordChips = listOf("啊！:a!", "新娘:Xīnniáng", "漂亮:piàoliang", "真:zhēn"),
        correctAnswer = "新娘,真,漂亮,啊！",
        audioToSpeak = "新娘真漂亮啊！"
    )
)

val bab163Stage7Part2Exercises = listOf(
    Exercise(
        id = "u163_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新娘",
        targetPinyin = "xīnniáng",
        targetTranslation = "Pengantin wanita",
        correctAnswer = "Pengantin wanita",
        audioToSpeak = "新娘",
        pictureOptions = listOf(
            PictureOption("u163_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u163_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u163_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u163_s7_p2_opt1_1", "Pengantin wanita", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u163_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新郎",
        targetPinyin = "xīnláng",
        targetTranslation = "Pengantin pria",
        correctAnswer = "Pengantin pria",
        audioToSpeak = "新郎",
        pictureOptions = listOf(
            PictureOption("u163_s7_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u163_s7_p2_q2_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u163_s7_p2_q2_pc1_opt1", "Pengantin pria", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u163_s7_p2_q2_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u163_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s7_p2_m2_1", "新郎", "xīnláng", "Pengantin pria"),
            MatchPairItem("u163_s7_p2_m2_2", "新娘", "xīnniáng", "Pengantin wanita")
        )
    ),

    Exercise(
        id = "u163_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengantin wanita",
        sentenceWithBlank = "新娘 (________)",
        targetHanzi = "新娘",
        targetPinyin = "xīnniáng",
        correctAnswer = "xinniang",
        keyboardKeys = listOf("x", "i", "n", "a", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "新娘"
    ),

    Exercise(
        id = "u163_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 都 祝福 新郎 和 新娘。",
        targetPinyin = "Dàjiā dōu zhùfú xīnláng hé xīnniáng.",
        targetTranslation = "Semua orang mendoakan pengantin pria dan wanita.",
        correctAnswer = "Semua orang mendoakan pengantin pria dan wanita.",
        audioToSpeak = "大家都祝福新郎和新娘。",
        options = listOf(
            "Semua orang mendoakan pengantin pria dan wanita.",
            "Ayahnya adalah seorang pengusaha.",
            "Hari ini belanja ada potongan harga.",
            "Mesin ini sangat praktis saat digunakan."
        )
    ),

    Exercise(
        id = "u163_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新郎 和 新娘 笑得 很 开心。",
        targetPinyin = "Xīnláng hé xīnniáng xiàode hěn kāixīn.",
        targetTranslation = "Pengantin pria dan wanita tersenyum sangat bahagia.",
        correctAnswer = "Pengantin pria dan wanita tersenyum sangat bahagia.",
        illustrationRes = 0,
        audioToSpeak = "新郎和新娘笑得很开心。",
        options = listOf(
            "Pengantin pria dan wanita tersenyum sangat bahagia.",
            "Pengantin pria hari ini sangat tampan.",
            "Pengantin wanita sungguh cantik!",
            "Semua orang mendoakan pengantin pria dan wanita."
        )
    ),

    Exercise(
        id = "u163_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang mendoakan pengantin pria dan wanita.",
        targetHanzi = "大家 都 祝福 新郎 和 新娘。",
        targetPinyin = "Dàjiā dōu zhùfú xīnláng hé xīnniáng.",
        wordChips = listOf("新郎:xīnláng", "新娘。:xīnniáng.", "都:dōu", "大家:Dàjiā", "和:hé", "祝福:zhùfú"),
        correctAnswer = "大家,都,祝福,新郎,和,新娘。",
        illustrationRes = 0,
        audioToSpeak = "大家都祝福新郎和新娘。"
    ),

    Exercise(
        id = "u163_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengantin pria dan wanita tersenyum sangat bahagia.",
        targetHanzi = "新郎 和 新娘 笑得 很 开心。",
        targetPinyin = "Xīnláng hé xīnniáng xiàode hěn kāixīn.",
        wordChips = listOf("笑得:xiàode", "和:hé", "开心。:kāixīn.", "新郎:Xīnláng", "新娘:xīnniáng", "很:hěn"),
        correctAnswer = "新郎,和,新娘,笑得,很,开心。",
        audioToSpeak = "新郎和新娘笑得很开心。"
    )
)
