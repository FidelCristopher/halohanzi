package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage7Part1Exercises = listOf(
    Exercise(
        id = "u105_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夜晚的公园很安静。",
        targetPinyin = "Yèwǎn de gōngyuán hěn ānjìng.",
        targetTranslation = "Taman di malam hari sangat tenang.",
        dialogueSpeakerText = "今天天气真好啊！",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zhēn hǎo ā!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "公园:gōngyuán", "安静。:ānjìng.", "夜晚:Yèwǎn", "很:hěn"),
        correctAnswer = "夜晚,的,公园,很,安静。",
        audioToSpeak = "夜晚的公园很安静。"
    ),
    Exercise(
        id = "u105_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气真好啊！",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo ā!",
        targetTranslation = "Cuaca hari ini sungguh cerah ya!",
        dialogueSpeakerText = "夜晚的公园很安静。",
        dialogueSpeakerPinyin = "Yèwǎn de gōngyuán hěn ānjìng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:Jīntiān", "天气:tiānqì", "啊！:ā!", "好:hǎo", "真:zhēn"),
        correctAnswer = "今天,天气,真,好,啊！",
        audioToSpeak = "今天天气真好啊！"
    ),
    Exercise(
        id = "u105_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夜晚的公园很安静。",
        targetPinyin = "Yèwǎn de gōngyuán hěn ānjìng.",
        targetTranslation = "Taman di malam hari sangat tenang.",
        sentenceWithBlank = "____ 的 公园 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夜晚:Yèwǎn", "安静。:ānjìng.", "的:de", "公园:gōngyuán"),
        correctAnswer = "夜晚,安静。",
        audioToSpeak = "夜晚的公园很安静。"
    ),
    Exercise(
        id = "u105_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气真好啊！",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo ā!",
        targetTranslation = "Cuaca hari ini sungguh cerah ya!",
        sentenceWithBlank = "____ 天气 真 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "啊！:ā!", "天气:tiānqì", "好:hǎo"),
        correctAnswer = "今天,啊！",
        audioToSpeak = "今天天气真好啊！"
    ),
    Exercise(
        id = "u105_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜晚",
        targetPinyin = "yèwǎn",
        targetTranslation = "Malam hari",
        correctAnswer = "Malam hari",
        audioToSpeak = "夜晚",
        pictureOptions = listOf(
            PictureOption("u105_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u105_s7_p1_opt1_1", "Malam hari", "", R.drawable.art_time_clock, true),
            PictureOption("u105_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u105_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u105_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啊",
        targetPinyin = "ā",
        targetTranslation = "Ah / partikel seru",
        correctAnswer = "Ah / partikel seru",
        audioToSpeak = "啊",
        pictureOptions = listOf(
            PictureOption("u105_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s7_p1_opt2_1", "Ah / partikel seru", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u105_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u105_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u105_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s7_p1_m3_1", "夜晚", "yèwǎn", "Malam hari"),
            MatchPairItem("u105_s7_p1_m3_2", "啊", "ā", "Ah / partikel seru")
        )
    ),

    Exercise(
        id = "u105_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Malam hari",
        sentenceWithBlank = "夜晚 (________)",
        targetHanzi = "夜晚",
        targetPinyin = "yèwǎn",
        correctAnswer = "yewan",
        keyboardKeys = listOf("y", "e", "w", "a", "n", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "夜晚"
    ),

    Exercise(
        id = "u105_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ah / partikel seru",
        sentenceWithBlank = "啊 (________)",
        targetHanzi = "啊",
        targetPinyin = "ā",
        correctAnswer = "a",
        keyboardKeys = listOf("a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "啊"
    ),

    Exercise(
        id = "u105_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜晚 的 公园 很 安静。",
        targetPinyin = "Yèwǎn de gōngyuán hěn ānjìng.",
        targetTranslation = "Taman di malam hari sangat tenang.",
        correctAnswer = "Taman di malam hari sangat tenang.",
        audioToSpeak = "夜晚的公园很安静。",
        options = listOf(
            "Taman di malam hari sangat tenang.",
            "Dia berolahraga setiap hari, maka tubuhnya sangat sehat.",
            "Aku sudah menulis ringkasan kerja.",
            "Masalahnya pada dasarnya sudah selesai."
        )
    ),

    Exercise(
        id = "u105_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 天气 真 好 啊！",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo ā!",
        targetTranslation = "Cuaca hari ini sungguh cerah ya!",
        correctAnswer = "Cuaca hari ini sungguh cerah ya!",
        illustrationRes = 0,
        audioToSpeak = "今天天气真好啊！",
        options = listOf(
            "Cuaca hari ini sungguh cerah ya!",
            "Biasanya minum teh, sesekali juga minum kopi.",
            "Taman di malam hari sangat tenang.",
            "Langit di malam hari penuh dengan bintang."
        )
    ),

    Exercise(
        id = "u105_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taman di malam hari sangat tenang.",
        targetHanzi = "夜晚 的 公园 很 安静。",
        targetPinyin = "Yèwǎn de gōngyuán hěn ānjìng.",
        wordChips = listOf("的:de", "公园:gōngyuán", "安静。:ānjìng.", "夜晚:Yèwǎn", "很:hěn"),
        correctAnswer = "夜晚,的,公园,很,安静。",
        illustrationRes = 0,
        audioToSpeak = "夜晚的公园很安静。"
    ),

    Exercise(
        id = "u105_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca hari ini sungguh cerah ya!",
        targetHanzi = "今天 天气 真 好 啊！",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo ā!",
        wordChips = listOf("今天:Jīntiān", "天气:tiānqì", "啊！:ā!", "好:hǎo", "真:zhēn"),
        correctAnswer = "今天,天气,真,好,啊！",
        audioToSpeak = "今天天气真好啊！"
    )
)

val bab105Stage7Part2Exercises = listOf(
    Exercise(
        id = "u105_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啊",
        targetPinyin = "ā",
        targetTranslation = "Ah / partikel seru",
        correctAnswer = "Ah / partikel seru",
        audioToSpeak = "啊",
        pictureOptions = listOf(
            PictureOption("u105_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u105_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u105_s7_p2_opt1_1", "Ah / partikel seru", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u105_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u105_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜晚",
        targetPinyin = "yèwǎn",
        targetTranslation = "Malam hari",
        correctAnswer = "Malam hari",
        audioToSpeak = "夜晚",
        pictureOptions = listOf(
            PictureOption("u105_s7_p2_q2_pc1_opt3", "Malam hari", "", R.drawable.art_time_clock, true),
            PictureOption("u105_s7_p2_q2_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u105_s7_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u105_s7_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u105_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s7_p2_m2_1", "夜晚", "yèwǎn", "Malam hari"),
            MatchPairItem("u105_s7_p2_m2_2", "啊", "ā", "Ah / partikel seru")
        )
    ),

    Exercise(
        id = "u105_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ah / partikel seru",
        sentenceWithBlank = "啊 (________)",
        targetHanzi = "啊",
        targetPinyin = "ā",
        correctAnswer = "a",
        keyboardKeys = listOf("a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "啊"
    ),

    Exercise(
        id = "u105_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜晚 的 天空 有 很多 星星。",
        targetPinyin = "Yèwǎn de tiānkōng yǒu hěnduō xīngxing.",
        targetTranslation = "Langit di malam hari penuh dengan bintang.",
        correctAnswer = "Langit di malam hari penuh dengan bintang.",
        audioToSpeak = "夜晚的天空有很多星星。",
        options = listOf(
            "Langit di malam hari penuh dengan bintang.",
            "Aku sudah menulis ringkasan kerja.",
            "Masalahnya pada dasarnya sudah selesai.",
            "Kabar ini membuat semua orang sangat gembira."
        )
    ),

    Exercise(
        id = "u105_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "啊， 我 忘 带 手机 了！",
        targetPinyin = "Ā, wǒ wàng dài shǒujī le!",
        targetTranslation = "Ah, aku lupa membawa ponsel!",
        correctAnswer = "Ah, aku lupa membawa ponsel!",
        illustrationRes = 0,
        audioToSpeak = "啊，我忘带手机了！",
        options = listOf(
            "Ah, aku lupa membawa ponsel!",
            "Taman di malam hari sangat tenang.",
            "Cuaca hari ini sungguh cerah ya!",
            "Langit di malam hari penuh dengan bintang."
        )
    ),

    Exercise(
        id = "u105_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit di malam hari penuh dengan bintang.",
        targetHanzi = "夜晚 的 天空 有 很多 星星。",
        targetPinyin = "Yèwǎn de tiānkōng yǒu hěnduō xīngxing.",
        wordChips = listOf("夜晚:Yèwǎn", "天空:tiānkōng", "星星。:xīngxing.", "很多:hěnduō", "的:de", "有:yǒu"),
        correctAnswer = "夜晚,的,天空,有,很多,星星。",
        illustrationRes = 0,
        audioToSpeak = "夜晚的天空有很多星星。"
    ),

    Exercise(
        id = "u105_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ah, aku lupa membawa ponsel!",
        targetHanzi = "啊， 我 忘 带 手机 了！",
        targetPinyin = "Ā, wǒ wàng dài shǒujī le!",
        wordChips = listOf("带:dài", "啊，:Ā,", "了！:le!", "我:wǒ", "忘:wàng", "手机:shǒujī"),
        correctAnswer = "啊，,我,忘,带,手机,了！",
        audioToSpeak = "啊，我忘带手机了！"
    )
)
