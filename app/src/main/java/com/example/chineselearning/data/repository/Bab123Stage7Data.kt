package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab123Stage7Part1Exercises = listOf(
    Exercise(
        id = "u123_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他一直保持沉默。",
        targetPinyin = "Tā yìzhí bǎochí chénmò.",
        targetTranslation = "Dia terus-menerus diam.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一直:yìzhí", "保持:bǎochí", "他:Tā", "沉默。:chénmò."),
        correctAnswer = "他,一直,保持,沉默。",
        audioToSpeak = "他一直保持沉默。"
    ),
    Exercise(
        id = "u123_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个饮料不含糖。",
        targetPinyin = "Zhège yǐnliào bù hán táng.",
        targetTranslation = "Minuman ini tidak mengandung gula.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("含:hán", "饮料:yǐnliào", "这个:Zhège", "糖。:táng.", "不:bù"),
        correctAnswer = "这个,饮料,不,含,糖。",
        audioToSpeak = "这个饮料不含糖。"
    ),
    Exercise(
        id = "u123_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他一直保持沉默。",
        targetPinyin = "Tā yìzhí bǎochí chénmò.",
        targetTranslation = "Dia terus-menerus diam.",
        sentenceWithBlank = "____ 一直 保持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "沉默。:chénmò.", "一直:yìzhí", "保持:bǎochí"),
        correctAnswer = "他,沉默。",
        audioToSpeak = "他一直保持沉默。"
    ),
    Exercise(
        id = "u123_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个饮料不含糖。",
        targetPinyin = "Zhège yǐnliào bù hán táng.",
        targetTranslation = "Minuman ini tidak mengandung gula.",
        sentenceWithBlank = "____ 饮料 不 含 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "糖。:táng.", "含:hán", "饮料:yǐnliào"),
        correctAnswer = "这个,糖。",
        audioToSpeak = "这个饮料不含糖。"
    ),
    Exercise(
        id = "u123_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沉默",
        targetPinyin = "chénmò",
        targetTranslation = "Diam / membisu",
        correctAnswer = "Diam / membisu",
        audioToSpeak = "沉默",
        pictureOptions = listOf(
            PictureOption("u123_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u123_s7_p1_opt1_1", "Diam / membisu", "", R.drawable.art_log_question, true),
            PictureOption("u123_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u123_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u123_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含",
        targetPinyin = "hán",
        targetTranslation = "Mengandung",
        correctAnswer = "Mengandung",
        audioToSpeak = "含",
        pictureOptions = listOf(
            PictureOption("u123_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u123_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u123_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u123_s7_p1_opt2_1", "Mengandung", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u123_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s7_p1_m3_1", "沉默", "chénmò", "Diam / membisu"),
            MatchPairItem("u123_s7_p1_m3_2", "含", "hán", "Mengandung")
        )
    ),

    Exercise(
        id = "u123_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Diam / membisu",
        sentenceWithBlank = "沉默 (________)",
        targetHanzi = "沉默",
        targetPinyin = "chénmò",
        correctAnswer = "chenmo",
        keyboardKeys = listOf("c", "h", "e", "n", "m", "o", "a", "i", "u", "g", "s", "t"),
        audioToSpeak = "沉默"
    ),

    Exercise(
        id = "u123_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengandung",
        sentenceWithBlank = "含 (________)",
        targetHanzi = "含",
        targetPinyin = "hán",
        correctAnswer = "han",
        keyboardKeys = listOf("h", "a", "n", "e", "i", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "含"
    ),

    Exercise(
        id = "u123_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 一直 保持 沉默。",
        targetPinyin = "Tā yìzhí bǎochí chénmò.",
        targetTranslation = "Dia terus-menerus diam.",
        correctAnswer = "Dia terus-menerus diam.",
        audioToSpeak = "他一直保持沉默。",
        options = listOf(
            "Dia terus-menerus diam.",
            "Kami mengundang seorang pakar untuk memberi kuliah.",
            "Tolong percepat langkah kakimu.",
            "Dia selalu positif dan bersemangat maju."
        )
    ),

    Exercise(
        id = "u123_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 饮料 不 含 糖。",
        targetPinyin = "Zhège yǐnliào bù hán táng.",
        targetTranslation = "Minuman ini tidak mengandung gula.",
        correctAnswer = "Minuman ini tidak mengandung gula.",
        illustrationRes = 0,
        audioToSpeak = "这个饮料不含糖。",
        options = listOf(
            "Minuman ini tidak mengandung gula.",
            "Cuaca berubah mengikuti pergantian musim.",
            "Dia terus-menerus diam.",
            "Mendengar kabar ini semua orang terdiam."
        )
    ),

    Exercise(
        id = "u123_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia terus-menerus diam.",
        targetHanzi = "他 一直 保持 沉默。",
        targetPinyin = "Tā yìzhí bǎochí chénmò.",
        wordChips = listOf("一直:yìzhí", "保持:bǎochí", "他:Tā", "沉默。:chénmò."),
        correctAnswer = "他,一直,保持,沉默。",
        illustrationRes = 0,
        audioToSpeak = "他一直保持沉默。"
    ),

    Exercise(
        id = "u123_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minuman ini tidak mengandung gula.",
        targetHanzi = "这个 饮料 不 含 糖。",
        targetPinyin = "Zhège yǐnliào bù hán táng.",
        wordChips = listOf("含:hán", "饮料:yǐnliào", "这个:Zhège", "糖。:táng.", "不:bù"),
        correctAnswer = "这个,饮料,不,含,糖。",
        audioToSpeak = "这个饮料不含糖。"
    )
)

val bab123Stage7Part2Exercises = listOf(
    Exercise(
        id = "u123_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含",
        targetPinyin = "hán",
        targetTranslation = "Mengandung",
        correctAnswer = "Mengandung",
        audioToSpeak = "含",
        pictureOptions = listOf(
            PictureOption("u123_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u123_s7_p2_opt1_1", "Mengandung", "", R.drawable.art_pos_in, true),
            PictureOption("u123_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u123_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u123_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沉默",
        targetPinyin = "chénmò",
        targetTranslation = "Diam / membisu",
        correctAnswer = "Diam / membisu",
        audioToSpeak = "沉默",
        pictureOptions = listOf(
            PictureOption("u123_s7_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u123_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u123_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u123_s7_p2_q2_pc1_opt2", "Diam / membisu", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u123_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s7_p2_m2_1", "沉默", "chénmò", "Diam / membisu"),
            MatchPairItem("u123_s7_p2_m2_2", "含", "hán", "Mengandung")
        )
    ),

    Exercise(
        id = "u123_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengandung",
        sentenceWithBlank = "含 (________)",
        targetHanzi = "含",
        targetPinyin = "hán",
        correctAnswer = "han",
        keyboardKeys = listOf("h", "a", "n", "e", "i", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "含"
    ),

    Exercise(
        id = "u123_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 这个 消息 大家 都 沉默了。",
        targetPinyin = "Tīngdào zhège xiāoxi dàjiā dōu chénmòle.",
        targetTranslation = "Mendengar kabar ini semua orang terdiam.",
        correctAnswer = "Mendengar kabar ini semua orang terdiam.",
        audioToSpeak = "听到这个消息大家都沉默了。",
        options = listOf(
            "Mendengar kabar ini semua orang terdiam.",
            "Tolong percepat langkah kakimu.",
            "Dia selalu positif dan bersemangat maju.",
            "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap."
        )
    ),

    Exercise(
        id = "u123_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这些 蔬菜里 含 有 很多 水分。",
        targetPinyin = "Zhèxiē shūcàilǐ hán yǒu hěnduō shuǐfèn.",
        targetTranslation = "Di dalam sayuran ini terkandung banyak air.",
        correctAnswer = "Di dalam sayuran ini terkandung banyak air.",
        illustrationRes = 0,
        audioToSpeak = "这些蔬菜里含有很多水分。",
        options = listOf(
            "Di dalam sayuran ini terkandung banyak air.",
            "Dia terus-menerus diam.",
            "Minuman ini tidak mengandung gula.",
            "Mendengar kabar ini semua orang terdiam."
        )
    ),

    Exercise(
        id = "u123_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar kabar ini semua orang terdiam.",
        targetHanzi = "听到 这个 消息 大家 都 沉默了。",
        targetPinyin = "Tīngdào zhège xiāoxi dàjiā dōu chénmòle.",
        wordChips = listOf("沉默了。:chénmòle.", "消息:xiāoxi", "这个:zhège", "都:dōu", "听到:Tīngdào", "大家:dàjiā"),
        correctAnswer = "听到,这个,消息,大家,都,沉默了。",
        illustrationRes = 0,
        audioToSpeak = "听到这个消息大家都沉默了。"
    ),

    Exercise(
        id = "u123_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam sayuran ini terkandung banyak air.",
        targetHanzi = "这些 蔬菜里 含 有 很多 水分。",
        targetPinyin = "Zhèxiē shūcàilǐ hán yǒu hěnduō shuǐfèn.",
        wordChips = listOf("有:yǒu", "蔬菜里:shūcàilǐ", "水分。:shuǐfèn.", "含:hán", "这些:Zhèxiē", "很多:hěnduō"),
        correctAnswer = "这些,蔬菜里,含,有,很多,水分。",
        audioToSpeak = "这些蔬菜里含有很多水分。"
    )
)
