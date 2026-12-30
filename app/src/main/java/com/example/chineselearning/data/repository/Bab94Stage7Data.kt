package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage7Part1Exercises = listOf(
    Exercise(
        id = "u94_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面忽然下雨了。",
        targetPinyin = "Wàimiàn hūrán xià yǔ le.",
        targetTranslation = "Di luar tiba-tiba turun hujan.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("雨:yǔ", "忽然:hūrán", "外面:Wàimiàn", "下:xià", "了。:le."),
        correctAnswer = "外面,忽然,下,雨,了。",
        audioToSpeak = "外面忽然下雨了。"
    ),
    Exercise(
        id = "u94_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天倒很凉快。",
        targetPinyin = "Jīntiān dào hěn liángkuai.",
        targetTranslation = "Hari ini justru sangat sejuk.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("凉快。:liángkuai.", "倒:dào", "很:hěn", "今天:Jīntiān"),
        correctAnswer = "今天,倒,很,凉快。",
        audioToSpeak = "今天倒很凉快。"
    ),
    Exercise(
        id = "u94_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面忽然下雨了。",
        targetPinyin = "Wàimiàn hūrán xià yǔ le.",
        targetTranslation = "Di luar tiba-tiba turun hujan.",
        sentenceWithBlank = "____ 忽然 下 雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "了。:le.", "雨:yǔ", "忽然:hūrán"),
        correctAnswer = "外面,了。",
        audioToSpeak = "外面忽然下雨了。"
    ),
    Exercise(
        id = "u94_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天倒很凉快。",
        targetPinyin = "Jīntiān dào hěn liángkuai.",
        targetTranslation = "Hari ini justru sangat sejuk.",
        sentenceWithBlank = "____ 倒 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "凉快。:liángkuai.", "倒:dào", "很:hěn"),
        correctAnswer = "今天,凉快。",
        audioToSpeak = "今天倒很凉快。"
    ),
    Exercise(
        id = "u94_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忽然",
        targetPinyin = "hūrán",
        targetTranslation = "Tiba-tiba",
        correctAnswer = "Tiba-tiba",
        audioToSpeak = "忽然",
        pictureOptions = listOf(
            PictureOption("u94_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u94_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s7_p1_opt1_1", "Tiba-tiba", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u94_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒",
        targetPinyin = "dào",
        targetTranslation = "Justru / sebaliknya",
        correctAnswer = "Justru / sebaliknya",
        audioToSpeak = "倒",
        pictureOptions = listOf(
            PictureOption("u94_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u94_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u94_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u94_s7_p1_opt2_1", "Justru / sebaliknya", "", R.drawable.art_trans_car, true)
        )
    ),

    Exercise(
        id = "u94_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s7_p1_m3_1", "忽然", "hūrán", "Tiba-tiba"),
            MatchPairItem("u94_s7_p1_m3_2", "倒", "dào", "Justru / sebaliknya")
        )
    ),

    Exercise(
        id = "u94_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tiba-tiba",
        sentenceWithBlank = "忽然 (________)",
        targetHanzi = "忽然",
        targetPinyin = "hūrán",
        correctAnswer = "huran",
        keyboardKeys = listOf("h", "u", "r", "a", "n", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "忽然"
    ),

    Exercise(
        id = "u94_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Justru / sebaliknya",
        sentenceWithBlank = "倒 (________)",
        targetHanzi = "倒",
        targetPinyin = "dào",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "倒"
    ),

    Exercise(
        id = "u94_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 忽然 下 雨 了。",
        targetPinyin = "Wàimiàn hūrán xià yǔ le.",
        targetTranslation = "Di luar tiba-tiba turun hujan.",
        correctAnswer = "Di luar tiba-tiba turun hujan.",
        audioToSpeak = "外面忽然下雨了。",
        options = listOf(
            "Di luar tiba-tiba turun hujan.",
            "Pemandangan alam semesta sungguh indah!",
            "Pakaiannya sudah kering.",
            "Di dalam gelas itu kosong."
        )
    ),

    Exercise(
        id = "u94_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 倒 很 凉快。",
        targetPinyin = "Jīntiān dào hěn liángkuai.",
        targetTranslation = "Hari ini justru sangat sejuk.",
        correctAnswer = "Hari ini justru sangat sejuk.",
        illustrationRes = 0,
        audioToSpeak = "今天倒很凉快。",
        options = listOf(
            "Hari ini justru sangat sejuk.",
            "Ayah sudah tidak merokok lagi.",
            "Di luar tiba-tiba turun hujan.",
            "Dia tiba-tiba teringat akan hal itu."
        )
    ),

    Exercise(
        id = "u94_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar tiba-tiba turun hujan.",
        targetHanzi = "外面 忽然 下 雨 了。",
        targetPinyin = "Wàimiàn hūrán xià yǔ le.",
        wordChips = listOf("雨:yǔ", "忽然:hūrán", "外面:Wàimiàn", "下:xià", "了。:le."),
        correctAnswer = "外面,忽然,下,雨,了。",
        illustrationRes = 0,
        audioToSpeak = "外面忽然下雨了。"
    ),

    Exercise(
        id = "u94_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini justru sangat sejuk.",
        targetHanzi = "今天 倒 很 凉快。",
        targetPinyin = "Jīntiān dào hěn liángkuai.",
        wordChips = listOf("凉快。:liángkuai.", "倒:dào", "很:hěn", "今天:Jīntiān"),
        correctAnswer = "今天,倒,很,凉快。",
        audioToSpeak = "今天倒很凉快。"
    )
)

val bab94Stage7Part2Exercises = listOf(
    Exercise(
        id = "u94_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒",
        targetPinyin = "dào",
        targetTranslation = "Justru / sebaliknya",
        correctAnswer = "Justru / sebaliknya",
        audioToSpeak = "倒",
        pictureOptions = listOf(
            PictureOption("u94_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u94_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u94_s7_p2_opt1_1", "Justru / sebaliknya", "", R.drawable.art_trans_car, true),
            PictureOption("u94_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u94_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忽然",
        targetPinyin = "hūrán",
        targetTranslation = "Tiba-tiba",
        correctAnswer = "Tiba-tiba",
        audioToSpeak = "忽然",
        pictureOptions = listOf(
            PictureOption("u94_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u94_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s7_p2_q2_pc1_opt1", "Tiba-tiba", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u94_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s7_p2_m2_1", "忽然", "hūrán", "Tiba-tiba"),
            MatchPairItem("u94_s7_p2_m2_2", "倒", "dào", "Justru / sebaliknya")
        )
    ),

    Exercise(
        id = "u94_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Justru / sebaliknya",
        sentenceWithBlank = "倒 (________)",
        targetHanzi = "倒",
        targetPinyin = "dào",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "倒"
    ),

    Exercise(
        id = "u94_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 忽然 想起 了 那 件事。",
        targetPinyin = "Tā hūrán xiǎngqǐ le nà jiànshì.",
        targetTranslation = "Dia tiba-tiba teringat akan hal itu.",
        correctAnswer = "Dia tiba-tiba teringat akan hal itu.",
        audioToSpeak = "他忽然想起了那件事。",
        options = listOf(
            "Dia tiba-tiba teringat akan hal itu.",
            "Pakaiannya sudah kering.",
            "Di dalam gelas itu kosong.",
            "Tanah di sini terlalu kering."
        )
    ),

    Exercise(
        id = "u94_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 衣服 倒 很 好看。",
        targetPinyin = "Zhè jiàn yīfu dào hěn hǎokàn.",
        targetTranslation = "Baju ini justru sangat bagus.",
        correctAnswer = "Baju ini justru sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这件衣服倒很好看。",
        options = listOf(
            "Baju ini justru sangat bagus.",
            "Di luar tiba-tiba turun hujan.",
            "Hari ini justru sangat sejuk.",
            "Dia tiba-tiba teringat akan hal itu."
        )
    ),

    Exercise(
        id = "u94_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia tiba-tiba teringat akan hal itu.",
        targetHanzi = "他 忽然 想起 了 那 件事。",
        targetPinyin = "Tā hūrán xiǎngqǐ le nà jiànshì.",
        wordChips = listOf("他:Tā", "想起:xiǎngqǐ", "那:nà", "了:le", "件事。:jiànshì.", "忽然:hūrán"),
        correctAnswer = "他,忽然,想起,了,那,件事。",
        illustrationRes = 0,
        audioToSpeak = "他忽然想起了那件事。"
    ),

    Exercise(
        id = "u94_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Baju ini justru sangat bagus.",
        targetHanzi = "这 件 衣服 倒 很 好看。",
        targetPinyin = "Zhè jiàn yīfu dào hěn hǎokàn.",
        wordChips = listOf("很:hěn", "倒:dào", "这:Zhè", "好看。:hǎokàn.", "衣服:yīfu", "件:jiàn"),
        correctAnswer = "这,件,衣服,倒,很,好看。",
        audioToSpeak = "这件衣服倒很好看。"
    )
)
