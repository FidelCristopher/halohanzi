package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab132Stage7Part1Exercises = listOf(
    Exercise(
        id = "u132_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我今天真幸运。",
        targetPinyin = "Wǒ jīntiān zhēn xìngyùn.",
        targetTranslation = "Saya hari ini sungguh beruntung.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "真:zhēn", "今天:jīntiān", "幸运。:xìngyùn."),
        correctAnswer = "我,今天,真,幸运。",
        audioToSpeak = "我今天真幸运。"
    ),
    Exercise(
        id = "u132_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这些桃又大又甜。",
        targetPinyin = "Zhèxiē táo yòudà yòutián.",
        targetTranslation = "Buah persik ini besar dan manis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("又大:yòudà", "这些:Zhèxiē", "桃:táo", "又甜。:yòutián."),
        correctAnswer = "这些,桃,又大,又甜。",
        audioToSpeak = "这些桃又大又甜。"
    ),
    Exercise(
        id = "u132_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我今天真幸运。",
        targetPinyin = "Wǒ jīntiān zhēn xìngyùn.",
        targetTranslation = "Saya hari ini sungguh beruntung.",
        sentenceWithBlank = "____ 今天 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "幸运。:xìngyùn.", "真:zhēn", "今天:jīntiān"),
        correctAnswer = "我,幸运。",
        audioToSpeak = "我今天真幸运。"
    ),
    Exercise(
        id = "u132_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这些桃又大又甜。",
        targetPinyin = "Zhèxiē táo yòudà yòutián.",
        targetTranslation = "Buah persik ini besar dan manis.",
        sentenceWithBlank = "____ 桃 又大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这些:Zhèxiē", "又甜。:yòutián.", "又大:yòudà", "桃:táo"),
        correctAnswer = "这些,又甜。",
        audioToSpeak = "这些桃又大又甜。"
    ),
    Exercise(
        id = "u132_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幸运",
        targetPinyin = "xìngyùn",
        targetTranslation = "beruntung",
        correctAnswer = "beruntung",
        audioToSpeak = "幸运",
        pictureOptions = listOf(
            PictureOption("u132_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u132_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u132_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u132_s7_p1_opt1_1", "beruntung", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u132_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桃",
        targetPinyin = "táo",
        targetTranslation = "buah persik",
        correctAnswer = "buah persik",
        audioToSpeak = "桃",
        pictureOptions = listOf(
            PictureOption("u132_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u132_s7_p1_opt2_1", "buah persik", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u132_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u132_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u132_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s7_p1_m3_1", "幸运", "xìngyùn", "beruntung"),
            MatchPairItem("u132_s7_p1_m3_2", "桃", "táo", "buah persik")
        )
    ),

    Exercise(
        id = "u132_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beruntung",
        sentenceWithBlank = "幸运 (________)",
        targetHanzi = "幸运",
        targetPinyin = "xìngyùn",
        correctAnswer = "xingyun",
        keyboardKeys = listOf("x", "i", "n", "g", "y", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "幸运"
    ),

    Exercise(
        id = "u132_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah persik",
        sentenceWithBlank = "桃 (________)",
        targetHanzi = "桃",
        targetPinyin = "táo",
        correctAnswer = "tao",
        keyboardKeys = listOf("t", "a", "o", "e", "i", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "桃"
    ),

    Exercise(
        id = "u132_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 今天 真 幸运。",
        targetPinyin = "Wǒ jīntiān zhēn xìngyùn.",
        targetTranslation = "Saya hari ini sungguh beruntung.",
        correctAnswer = "Saya hari ini sungguh beruntung.",
        audioToSpeak = "我今天真幸运。",
        options = listOf(
            "Saya hari ini sungguh beruntung.",
            "Kamu ikuti saja jalan ini lurus ke depan.",
            "Di tempat umum dilarang merokok.",
            "Persaingan di dunia kerja sangat sengit."
        )
    ),

    Exercise(
        id = "u132_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这些 桃 又大 又甜。",
        targetPinyin = "Zhèxiē táo yòudà yòutián.",
        targetTranslation = "Buah persik ini besar dan manis.",
        correctAnswer = "Buah persik ini besar dan manis.",
        illustrationRes = 0,
        audioToSpeak = "这些桃又大又甜。",
        options = listOf(
            "Buah persik ini besar dan manis.",
            "Jika ada yang tidak paham bisa bertanya pada guru.",
            "Saya hari ini sungguh beruntung.",
            "Bisa mengenalmu saya merasa sangat beruntung."
        )
    ),

    Exercise(
        id = "u132_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya hari ini sungguh beruntung.",
        targetHanzi = "我 今天 真 幸运。",
        targetPinyin = "Wǒ jīntiān zhēn xìngyùn.",
        wordChips = listOf("我:Wǒ", "真:zhēn", "今天:jīntiān", "幸运。:xìngyùn."),
        correctAnswer = "我,今天,真,幸运。",
        illustrationRes = 0,
        audioToSpeak = "我今天真幸运。"
    ),

    Exercise(
        id = "u132_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buah persik ini besar dan manis.",
        targetHanzi = "这些 桃 又大 又甜。",
        targetPinyin = "Zhèxiē táo yòudà yòutián.",
        wordChips = listOf("又大:yòudà", "这些:Zhèxiē", "桃:táo", "又甜。:yòutián."),
        correctAnswer = "这些,桃,又大,又甜。",
        audioToSpeak = "这些桃又大又甜。"
    )
)

val bab132Stage7Part2Exercises = listOf(
    Exercise(
        id = "u132_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桃",
        targetPinyin = "táo",
        targetTranslation = "buah persik",
        correctAnswer = "buah persik",
        audioToSpeak = "桃",
        pictureOptions = listOf(
            PictureOption("u132_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u132_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u132_s7_p2_opt1_1", "buah persik", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u132_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u132_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幸运",
        targetPinyin = "xìngyùn",
        targetTranslation = "beruntung",
        correctAnswer = "beruntung",
        audioToSpeak = "幸运",
        pictureOptions = listOf(
            PictureOption("u132_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u132_s7_p2_q2_pc1_opt1", "beruntung", "", R.drawable.art_eval_trophy, true),
            PictureOption("u132_s7_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u132_s7_p2_q2_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u132_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s7_p2_m2_1", "幸运", "xìngyùn", "beruntung"),
            MatchPairItem("u132_s7_p2_m2_2", "桃", "táo", "buah persik")
        )
    ),

    Exercise(
        id = "u132_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah persik",
        sentenceWithBlank = "桃 (________)",
        targetHanzi = "桃",
        targetPinyin = "táo",
        correctAnswer = "tao",
        keyboardKeys = listOf("t", "a", "o", "e", "i", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "桃"
    ),

    Exercise(
        id = "u132_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "能 认识 你我 觉得 非常 幸运。",
        targetPinyin = "Néng rènshi nǐwǒ juéde fēicháng xìngyùn.",
        targetTranslation = "Bisa mengenalmu saya merasa sangat beruntung.",
        correctAnswer = "Bisa mengenalmu saya merasa sangat beruntung.",
        audioToSpeak = "能认识你我觉得非常幸运。",
        options = listOf(
            "Bisa mengenalmu saya merasa sangat beruntung.",
            "Di tempat umum dilarang merokok.",
            "Persaingan di dunia kerja sangat sengit.",
            "Detail sering kali mencerminkan kualitas seseorang."
        )
    ),

    Exercise(
        id = "u132_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏天的 时候我 最爱 吃 新鲜 桃。",
        targetPinyin = "Xiàtiānde shíhouwǒ zuì'ài chī xīnxiān táo.",
        targetTranslation = "Saat musim panas saya paling suka makan persik segar.",
        correctAnswer = "Saat musim panas saya paling suka makan persik segar.",
        illustrationRes = 0,
        audioToSpeak = "夏天的时候我最爱吃新鲜桃。",
        options = listOf(
            "Saat musim panas saya paling suka makan persik segar.",
            "Saya hari ini sungguh beruntung.",
            "Buah persik ini besar dan manis.",
            "Bisa mengenalmu saya merasa sangat beruntung."
        )
    ),

    Exercise(
        id = "u132_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bisa mengenalmu saya merasa sangat beruntung.",
        targetHanzi = "能 认识 你我 觉得 非常 幸运。",
        targetPinyin = "Néng rènshi nǐwǒ juéde fēicháng xìngyùn.",
        wordChips = listOf("幸运。:xìngyùn.", "你我:nǐwǒ", "觉得:juéde", "能:Néng", "非常:fēicháng", "认识:rènshi"),
        correctAnswer = "能,认识,你我,觉得,非常,幸运。",
        illustrationRes = 0,
        audioToSpeak = "能认识你我觉得非常幸运。"
    ),

    Exercise(
        id = "u132_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat musim panas saya paling suka makan persik segar.",
        targetHanzi = "夏天的 时候我 最爱 吃 新鲜 桃。",
        targetPinyin = "Xiàtiānde shíhouwǒ zuì'ài chī xīnxiān táo.",
        wordChips = listOf("最爱:zuì'ài", "桃。:táo.", "时候我:shíhouwǒ", "吃:chī", "夏天的:Xiàtiānde", "新鲜:xīnxiān"),
        correctAnswer = "夏天的,时候我,最爱,吃,新鲜,桃。",
        audioToSpeak = "夏天的时候我最爱吃新鲜桃。"
    )
)
