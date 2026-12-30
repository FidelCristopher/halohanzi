package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage7Part1Exercises = listOf(
    Exercise(
        id = "u159_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那里有一个水池。",
        targetPinyin = "Nàlǐ yǒu yígè shuǐchí.",
        targetTranslation = "Di sana ada sebuah kolam air.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("水池。:shuǐchí.", "那里:Nàlǐ", "有:yǒu", "一个:yígè"),
        correctAnswer = "那里,有,一个,水池。",
        audioToSpeak = "那里有一个水池。"
    ),
    Exercise(
        id = "u159_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家称为好老师。",
        targetPinyin = "Dàjiā chēngwéi hǎo lǎoshī.",
        targetTranslation = "Semua orang menyebutnya guru yang baik.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师。:lǎoshī.", "大家:Dàjiā", "称为:chēngwéi", "好:hǎo"),
        correctAnswer = "大家,称为,好,老师。",
        audioToSpeak = "大家称为好老师。"
    ),
    Exercise(
        id = "u159_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那里有一个水池。",
        targetPinyin = "Nàlǐ yǒu yígè shuǐchí.",
        targetTranslation = "Di sana ada sebuah kolam air.",
        sentenceWithBlank = "____ 有 一个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那里:Nàlǐ", "水池。:shuǐchí.", "有:yǒu", "一个:yígè"),
        correctAnswer = "那里,水池。",
        audioToSpeak = "那里有一个水池。"
    ),
    Exercise(
        id = "u159_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家称为好老师。",
        targetPinyin = "Dàjiā chēngwéi hǎo lǎoshī.",
        targetTranslation = "Semua orang menyebutnya guru yang baik.",
        sentenceWithBlank = "____ 称为 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "老师。:lǎoshī.", "称为:chēngwéi", "好:hǎo"),
        correctAnswer = "大家,老师。",
        audioToSpeak = "大家称为好老师。"
    ),
    Exercise(
        id = "u159_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称为",
        targetPinyin = "chēngwéi",
        targetTranslation = "Disebut sebagai",
        correctAnswer = "Disebut sebagai",
        audioToSpeak = "称为",
        pictureOptions = listOf(
            PictureOption("u159_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u159_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u159_s7_p1_opt1_1", "Disebut sebagai", "", R.drawable.art_digi_internet, true),
            PictureOption("u159_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u159_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "池",
        targetPinyin = "chí",
        targetTranslation = "Kolam",
        correctAnswer = "Kolam",
        audioToSpeak = "池",
        pictureOptions = listOf(
            PictureOption("u159_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u159_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u159_s7_p1_opt2_1", "Kolam", "", R.drawable.art_hobby_painting, true),
            PictureOption("u159_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u159_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s7_p1_m3_1", "称为", "chēngwéi", "Disebut sebagai"),
            MatchPairItem("u159_s7_p1_m3_2", "池", "chí", "Kolam")
        )
    ),

    Exercise(
        id = "u159_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Disebut sebagai",
        sentenceWithBlank = "称为 (________)",
        targetHanzi = "称为",
        targetPinyin = "chēngwéi",
        correctAnswer = "chengwei",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "w", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "称为"
    ),

    Exercise(
        id = "u159_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kolam",
        sentenceWithBlank = "池 (________)",
        targetHanzi = "池",
        targetPinyin = "chí",
        correctAnswer = "chi",
        keyboardKeys = listOf("c", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "池"
    ),

    Exercise(
        id = "u159_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那里 有 一个 水池。",
        targetPinyin = "Nàlǐ yǒu yígè shuǐchí.",
        targetTranslation = "Di sana ada sebuah kolam air.",
        correctAnswer = "Di sana ada sebuah kolam air.",
        audioToSpeak = "那里有一个水池。",
        options = listOf(
            "Di sana ada sebuah kolam air.",
            "Semua orang suka membeli produk bermutu tinggi.",
            "Kami sudah menyusun rencana.",
            "Tolong atur waktu dengan baik."
        )
    ),

    Exercise(
        id = "u159_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 称为 好 老师。",
        targetPinyin = "Dàjiā chēngwéi hǎo lǎoshī.",
        targetTranslation = "Semua orang menyebutnya guru yang baik.",
        correctAnswer = "Semua orang menyebutnya guru yang baik.",
        illustrationRes = 0,
        audioToSpeak = "大家称为好老师。",
        options = listOf(
            "Semua orang menyebutnya guru yang baik.",
            "Kami penuh harapan terhadap masa depan.",
            "Di sana ada sebuah kolam air.",
            "Di dalam kolam taman ada banyak ikan."
        )
    ),

    Exercise(
        id = "u159_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sana ada sebuah kolam air.",
        targetHanzi = "那里 有 一个 水池。",
        targetPinyin = "Nàlǐ yǒu yígè shuǐchí.",
        wordChips = listOf("水池。:shuǐchí.", "那里:Nàlǐ", "有:yǒu", "一个:yígè"),
        correctAnswer = "那里,有,一个,水池。",
        illustrationRes = 0,
        audioToSpeak = "那里有一个水池。"
    ),

    Exercise(
        id = "u159_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menyebutnya guru yang baik.",
        targetHanzi = "大家 称为 好 老师。",
        targetPinyin = "Dàjiā chēngwéi hǎo lǎoshī.",
        wordChips = listOf("老师。:lǎoshī.", "大家:Dàjiā", "称为:chēngwéi", "好:hǎo"),
        correctAnswer = "大家,称为,好,老师。",
        audioToSpeak = "大家称为好老师。"
    )
)

val bab159Stage7Part2Exercises = listOf(
    Exercise(
        id = "u159_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "池",
        targetPinyin = "chí",
        targetTranslation = "Kolam",
        correctAnswer = "Kolam",
        audioToSpeak = "池",
        pictureOptions = listOf(
            PictureOption("u159_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u159_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u159_s7_p2_opt1_1", "Kolam", "", R.drawable.art_cal_today, true),
            PictureOption("u159_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u159_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称为",
        targetPinyin = "chēngwéi",
        targetTranslation = "Disebut sebagai",
        correctAnswer = "Disebut sebagai",
        audioToSpeak = "称为",
        pictureOptions = listOf(
            PictureOption("u159_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u159_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u159_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u159_s7_p2_q2_pc1_opt3", "Disebut sebagai", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u159_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s7_p2_m2_1", "称为", "chēngwéi", "Disebut sebagai"),
            MatchPairItem("u159_s7_p2_m2_2", "池", "chí", "Kolam")
        )
    ),

    Exercise(
        id = "u159_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kolam",
        sentenceWithBlank = "池 (________)",
        targetHanzi = "池",
        targetPinyin = "chí",
        correctAnswer = "chi",
        keyboardKeys = listOf("c", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "池"
    ),

    Exercise(
        id = "u159_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园的 池里 有 很 多 鱼。",
        targetPinyin = "Gōngyuánde chílǐ yǒu hěn duō yú.",
        targetTranslation = "Di dalam kolam taman ada banyak ikan.",
        correctAnswer = "Di dalam kolam taman ada banyak ikan.",
        audioToSpeak = "公园的池里有很多鱼。",
        options = listOf(
            "Di dalam kolam taman ada banyak ikan.",
            "Kami sudah menyusun rencana.",
            "Tolong atur waktu dengan baik.",
            "Setiap perusahaan punya aturannya sendiri."
        )
    ),

    Exercise(
        id = "u159_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 被 人们 称为 花城。",
        targetPinyin = "Zhèlǐ bèi rénmen chēngwéi Huāchéng.",
        targetTranslation = "Tempat ini disebut orang sebagai Kota Bunga.",
        correctAnswer = "Tempat ini disebut orang sebagai Kota Bunga.",
        illustrationRes = 0,
        audioToSpeak = "这里被人们称为花城。",
        options = listOf(
            "Tempat ini disebut orang sebagai Kota Bunga.",
            "Di sana ada sebuah kolam air.",
            "Semua orang menyebutnya guru yang baik.",
            "Di dalam kolam taman ada banyak ikan."
        )
    ),

    Exercise(
        id = "u159_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kolam taman ada banyak ikan.",
        targetHanzi = "公园的 池里 有 很 多 鱼。",
        targetPinyin = "Gōngyuánde chílǐ yǒu hěn duō yú.",
        wordChips = listOf("池里:chílǐ", "公园的:Gōngyuánde", "很:hěn", "鱼。:yú.", "有:yǒu", "多:duō"),
        correctAnswer = "公园的,池里,有,很,多,鱼。",
        illustrationRes = 0,
        audioToSpeak = "公园的池里有很多鱼。"
    ),

    Exercise(
        id = "u159_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tempat ini disebut orang sebagai Kota Bunga.",
        targetHanzi = "这里 被 人们 称为 花城。",
        targetPinyin = "Zhèlǐ bèi rénmen chēngwéi Huāchéng.",
        wordChips = listOf("这里:Zhèlǐ", "人们:rénmen", "花城。:Huāchéng.", "被:bèi", "称为:chēngwéi"),
        correctAnswer = "这里,被,人们,称为,花城。",
        audioToSpeak = "这里被人们称为花城。"
    )
)
