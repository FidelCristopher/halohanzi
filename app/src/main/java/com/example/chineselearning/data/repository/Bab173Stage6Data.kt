package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage6Part1Exercises = listOf(
    Exercise(
        id = "u173_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她非常有魅力。",
        targetPinyin = "Tā fēicháng yǒu mèilì.",
        targetTranslation = "Dia sangat memiliki pesona.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("魅力。:mèilì.", "有:yǒu", "她:Tā", "非常:fēicháng"),
        correctAnswer = "她,非常,有,魅力。",
        audioToSpeak = "她非常有魅力。"
    ),
    Exercise(
        id = "u173_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "王小姐您好！",
        targetPinyin = "Wáng xiǎojiě nín hǎo!",
        targetTranslation = "Halo Nona Wang!",
        dialogueSpeakerText = "你好！很高兴见到你！",
        dialogueSpeakerPinyin = "Nǐ hǎo! Hěn gāoxìng jiàndào nǐ!",
        dialogueBlankIsFirst = false,
        wordChips = listOf("您:nín", "好！:hǎo!", "王:Wáng", "小姐:xiǎojiě"),
        correctAnswer = "王,小姐,您,好！",
        audioToSpeak = "王小姐您好！"
    ),
    Exercise(
        id = "u173_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她非常有魅力。",
        targetPinyin = "Tā fēicháng yǒu mèilì.",
        targetTranslation = "Dia sangat memiliki pesona.",
        sentenceWithBlank = "____ 非常 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "魅力。:mèilì.", "有:yǒu", "非常:fēicháng"),
        correctAnswer = "她,魅力。",
        audioToSpeak = "她非常有魅力。"
    ),
    Exercise(
        id = "u173_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "王小姐您好！",
        targetPinyin = "Wáng xiǎojiě nín hǎo!",
        targetTranslation = "Halo Nona Wang!",
        sentenceWithBlank = "____ 小姐 您 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("王:Wáng", "好！:hǎo!", "您:nín", "小姐:xiǎojiě"),
        correctAnswer = "王,好！",
        audioToSpeak = "王小姐您好！"
    ),
    Exercise(
        id = "u173_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演讲",
        targetPinyin = "yǎnjiǎng",
        targetTranslation = "Berpidato / pidato",
        correctAnswer = "Berpidato / pidato",
        audioToSpeak = "演讲",
        pictureOptions = listOf(
            PictureOption("u173_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u173_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u173_s6_p1_opt1_1", "Berpidato / pidato", "", R.drawable.art_art_actor, true),
            PictureOption("u173_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u173_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "魅力",
        targetPinyin = "mèilì",
        targetTranslation = "Pesona / daya tarik",
        correctAnswer = "Pesona / daya tarik",
        audioToSpeak = "魅力",
        pictureOptions = listOf(
            PictureOption("u173_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u173_s6_p1_opt2_1", "Pesona / daya tarik", "", R.drawable.art_sport_running, true),
            PictureOption("u173_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u173_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小姐",
        targetPinyin = "xiǎojiě",
        targetTranslation = "Nona",
        correctAnswer = "Nona",
        audioToSpeak = "小姐",
        pictureOptions = listOf(
            PictureOption("u173_s6_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u173_s6_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s6_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u173_s6_p1_q3_pc1_opt2", "Nona", "", R.drawable.art_child_girl, true)
        )
    ),
    Exercise(
        id = "u173_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s6_p1_m3_1", "演讲", "yǎnjiǎng", "Berpidato / pidato"),
            MatchPairItem("u173_s6_p1_m3_2", "魅力", "mèilì", "Pesona / daya tarik"),
            MatchPairItem("u173_s6_p1_m3_3", "小姐", "xiǎojiě", "Nona")
        )
    ),

    Exercise(
        id = "u173_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpidato / pidato",
        sentenceWithBlank = "演讲 (________)",
        targetHanzi = "演讲",
        targetPinyin = "yǎnjiǎng",
        correctAnswer = "yanjiang",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "演讲"
    ),

    Exercise(
        id = "u173_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pesona / daya tarik",
        sentenceWithBlank = "魅力 (________)",
        targetHanzi = "魅力",
        targetPinyin = "mèilì",
        correctAnswer = "meili",
        keyboardKeys = listOf("m", "e", "i", "l", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "魅力"
    ),

    Exercise(
        id = "u173_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 非常 有 魅力。",
        targetPinyin = "Tā fēicháng yǒu mèilì.",
        targetTranslation = "Dia sangat memiliki pesona.",
        correctAnswer = "Dia sangat memiliki pesona.",
        audioToSpeak = "她非常有魅力。",
        options = listOf(
            "Dia sangat memiliki pesona.",
            "Kakak laki-laki suka berlatih bela diri.",
            "Dia menari dengan sangat bagus di atas panggung.",
            "Banyak orang asing menyukai seni bela diri Tiongkok."
        )
    ),

    Exercise(
        id = "u173_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "王 小姐 您 好！",
        targetPinyin = "Wáng xiǎojiě nín hǎo!",
        targetTranslation = "Halo Nona Wang!",
        correctAnswer = "Halo Nona Wang!",
        illustrationRes = 0,
        audioToSpeak = "王小姐您好！",
        options = listOf(
            "Halo Nona Wang!",
            "Dia sangat memiliki pesona.",
            "Besok dia akan mengikuti pidato bahasa Mandarin.",
            "Kota kuno ini sungguh sangat berpesona."
        )
    ),

    Exercise(
        id = "u173_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat memiliki pesona.",
        targetHanzi = "她 非常 有 魅力。",
        targetPinyin = "Tā fēicháng yǒu mèilì.",
        wordChips = listOf("魅力。:mèilì.", "有:yǒu", "她:Tā", "非常:fēicháng"),
        correctAnswer = "她,非常,有,魅力。",
        illustrationRes = 0,
        audioToSpeak = "她非常有魅力。"
    ),

    Exercise(
        id = "u173_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Halo Nona Wang!",
        targetHanzi = "王 小姐 您 好！",
        targetPinyin = "Wáng xiǎojiě nín hǎo!",
        wordChips = listOf("您:nín", "好！:hǎo!", "王:Wáng", "小姐:xiǎojiě"),
        correctAnswer = "王,小姐,您,好！",
        audioToSpeak = "王小姐您好！"
    )
)

val bab173Stage6Part2Exercises = listOf(
    Exercise(
        id = "u173_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "魅力",
        targetPinyin = "mèilì",
        targetTranslation = "Pesona / daya tarik",
        correctAnswer = "Pesona / daya tarik",
        audioToSpeak = "魅力",
        pictureOptions = listOf(
            PictureOption("u173_s6_p2_opt1_1", "Pesona / daya tarik", "", R.drawable.art_sport_running, true),
            PictureOption("u173_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u173_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u173_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u173_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小姐",
        targetPinyin = "xiǎojiě",
        targetTranslation = "Nona",
        correctAnswer = "Nona",
        audioToSpeak = "小姐",
        pictureOptions = listOf(
            PictureOption("u173_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u173_s6_p2_opt2_1", "Nona", "", R.drawable.art_child_girl, true),
            PictureOption("u173_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u173_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演讲",
        targetPinyin = "yǎnjiǎng",
        targetTranslation = "Berpidato / pidato",
        correctAnswer = "Berpidato / pidato",
        audioToSpeak = "演讲",
        pictureOptions = listOf(
            PictureOption("u173_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u173_s6_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u173_s6_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u173_s6_p2_q3_pc1_opt2", "Berpidato / pidato", "", R.drawable.art_art_actor, true)
        )
    ),
    Exercise(
        id = "u173_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s6_p2_m3_1", "演讲", "yǎnjiǎng", "Berpidato / pidato"),
            MatchPairItem("u173_s6_p2_m3_2", "魅力", "mèilì", "Pesona / daya tarik"),
            MatchPairItem("u173_s6_p2_m3_3", "小姐", "xiǎojiě", "Nona")
        )
    ),

    Exercise(
        id = "u173_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pesona / daya tarik",
        sentenceWithBlank = "魅力 (________)",
        targetHanzi = "魅力",
        targetPinyin = "mèilì",
        correctAnswer = "meili",
        keyboardKeys = listOf("m", "e", "i", "l", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "魅力"
    ),

    Exercise(
        id = "u173_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nona",
        sentenceWithBlank = "小姐 (________)",
        targetHanzi = "小姐",
        targetPinyin = "xiǎojiě",
        correctAnswer = "xiaojie",
        keyboardKeys = listOf("x", "i", "a", "o", "j", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "小姐"
    ),

    Exercise(
        id = "u173_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 明天 要 参加 汉语 演讲。",
        targetPinyin = "Tā míngtiān yào cānjiā Hànyǔ yǎnjiǎng.",
        targetTranslation = "Besok dia akan mengikuti pidato bahasa Mandarin.",
        correctAnswer = "Besok dia akan mengikuti pidato bahasa Mandarin.",
        audioToSpeak = "他明天要参加汉语演讲。",
        options = listOf(
            "Besok dia akan mengikuti pidato bahasa Mandarin.",
            "Dia menari dengan sangat bagus di atas panggung.",
            "Banyak orang asing menyukai seni bela diri Tiongkok.",
            "Film ini sangat menyentuh."
        )
    ),

    Exercise(
        id = "u173_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这座 古城 真的 很 有 魅力。",
        targetPinyin = "Zhèzuò gǔchéng zhēnde hěn yǒu mèilì.",
        targetTranslation = "Kota kuno ini sungguh sangat berpesona.",
        correctAnswer = "Kota kuno ini sungguh sangat berpesona.",
        illustrationRes = 0,
        audioToSpeak = "这座古城真的很有魅力。",
        options = listOf(
            "Kota kuno ini sungguh sangat berpesona.",
            "Halo Nona Wang!",
            "Besok dia akan mengikuti pidato bahasa Mandarin.",
            "Kucing kecil ini sangat penakut."
        )
    ),

    Exercise(
        id = "u173_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok dia akan mengikuti pidato bahasa Mandarin.",
        targetHanzi = "他 明天 要 参加 汉语 演讲。",
        targetPinyin = "Tā míngtiān yào cānjiā Hànyǔ yǎnjiǎng.",
        wordChips = listOf("他:Tā", "参加:cānjiā", "演讲。:yǎnjiǎng.", "要:yào", "明天:míngtiān", "汉语:Hànyǔ"),
        correctAnswer = "他,明天,要,参加,汉语,演讲。",
        illustrationRes = 0,
        audioToSpeak = "他明天要参加汉语演讲。"
    ),

    Exercise(
        id = "u173_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota kuno ini sungguh sangat berpesona.",
        targetHanzi = "这座 古城 真的 很 有 魅力。",
        targetPinyin = "Zhèzuò gǔchéng zhēnde hěn yǒu mèilì.",
        wordChips = listOf("古城:gǔchéng", "有:yǒu", "很:hěn", "真的:zhēnde", "这座:Zhèzuò", "魅力。:mèilì."),
        correctAnswer = "这座,古城,真的,很,有,魅力。",
        audioToSpeak = "这座古城真的很有魅力。"
    )
)
