package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab116Stage5Part1Exercises = listOf(
    Exercise(
        id = "u116_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们正在装修房子。",
        targetPinyin = "Wǒmen zhèngzài zhuāngxiū fángzi.",
        targetTranslation = "Kami sedang merenovasi rumah.",
        dialogueSpeakerText = "房间装饰很好看。",
        dialogueSpeakerPinyin = "Fángjiān zhuāngshì hěn hǎokàn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("房子。:fángzi.", "装修:zhuāngxiū", "我们:Wǒmen", "正在:zhèngzài"),
        correctAnswer = "我们,正在,装修,房子。",
        audioToSpeak = "我们正在装修房子。"
    ),
    Exercise(
        id = "u116_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "房间装饰很好看。",
        targetPinyin = "Fángjiān zhuāngshì hěn hǎokàn.",
        targetTranslation = "Dekorasi kamar sangat bagus.",
        dialogueSpeakerText = "我们正在装修房子。",
        dialogueSpeakerPinyin = "Wǒmen zhèngzài zhuāngxiū fángzi.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("装饰:zhuāngshì", "很:hěn", "房间:Fángjiān", "好看。:hǎokàn."),
        correctAnswer = "房间,装饰,很,好看。",
        audioToSpeak = "房间装饰很好看。"
    ),
    Exercise(
        id = "u116_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们正在装修房子。",
        targetPinyin = "Wǒmen zhèngzài zhuāngxiū fángzi.",
        targetTranslation = "Kami sedang merenovasi rumah.",
        sentenceWithBlank = "____ 正在 装修 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "房子。:fángzi.", "装修:zhuāngxiū", "正在:zhèngzài"),
        correctAnswer = "我们,房子。",
        audioToSpeak = "我们正在装修房子。"
    ),
    Exercise(
        id = "u116_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "房间装饰很好看。",
        targetPinyin = "Fángjiān zhuāngshì hěn hǎokàn.",
        targetTranslation = "Dekorasi kamar sangat bagus.",
        sentenceWithBlank = "____ 装饰 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("房间:Fángjiān", "好看。:hǎokàn.", "装饰:zhuāngshì", "很:hěn"),
        correctAnswer = "房间,好看。",
        audioToSpeak = "房间装饰很好看。"
    ),
    Exercise(
        id = "u116_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装饰",
        targetPinyin = "zhuāngshì",
        targetTranslation = "Dekorasi / menghias",
        correctAnswer = "Dekorasi / menghias",
        audioToSpeak = "装饰",
        pictureOptions = listOf(
            PictureOption("u116_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u116_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u116_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u116_s5_p1_opt1_1", "Dekorasi / menghias", "", R.drawable.art_fam_room, true)
        )
    ),

    Exercise(
        id = "u116_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装修",
        targetPinyin = "zhuāngxiū",
        targetTranslation = "Renovasi interior",
        correctAnswer = "Renovasi interior",
        audioToSpeak = "装修",
        pictureOptions = listOf(
            PictureOption("u116_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u116_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u116_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u116_s5_p1_opt2_1", "Renovasi interior", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u116_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s5_p1_m3_1", "装饰", "zhuāngshì", "Dekorasi / menghias"),
            MatchPairItem("u116_s5_p1_m3_2", "装修", "zhuāngxiū", "Renovasi interior")
        )
    ),

    Exercise(
        id = "u116_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dekorasi / menghias",
        sentenceWithBlank = "装饰 (________)",
        targetHanzi = "装饰",
        targetPinyin = "zhuāngshì",
        correctAnswer = "zhuangshi",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "s", "i", "e", "o", "t", "l"),
        audioToSpeak = "装饰"
    ),

    Exercise(
        id = "u116_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Renovasi interior",
        sentenceWithBlank = "装修 (________)",
        targetHanzi = "装修",
        targetPinyin = "zhuāngxiū",
        correctAnswer = "zhuangxiu",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "x", "i", "e", "o", "s", "t"),
        audioToSpeak = "装修"
    ),

    Exercise(
        id = "u116_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 正在 装修 房子。",
        targetPinyin = "Wǒmen zhèngzài zhuāngxiū fángzi.",
        targetTranslation = "Kami sedang merenovasi rumah.",
        correctAnswer = "Kami sedang merenovasi rumah.",
        audioToSpeak = "我们正在装修房子。",
        options = listOf(
            "Kami sedang merenovasi rumah.",
            "Rumah ini memiliki dua kamar tidur.",
            "Dinding ini sangat putih.",
            "Di atas ambang jendela ada bunga."
        )
    ),

    Exercise(
        id = "u116_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "房间 装饰 很 好看。",
        targetPinyin = "Fángjiān zhuāngshì hěn hǎokàn.",
        targetTranslation = "Dekorasi kamar sangat bagus.",
        correctAnswer = "Dekorasi kamar sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "房间装饰很好看。",
        options = listOf(
            "Dekorasi kamar sangat bagus.",
            "Dia menghias kamarnya dengan bunga segar.",
            "Rumah baru mulai direnovasi bulan depan.",
            "Ruang rawat ini sangat tenang."
        )
    ),

    Exercise(
        id = "u116_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang merenovasi rumah.",
        targetHanzi = "我们 正在 装修 房子。",
        targetPinyin = "Wǒmen zhèngzài zhuāngxiū fángzi.",
        wordChips = listOf("房子。:fángzi.", "装修:zhuāngxiū", "我们:Wǒmen", "正在:zhèngzài"),
        correctAnswer = "我们,正在,装修,房子。",
        illustrationRes = 0,
        audioToSpeak = "我们正在装修房子。"
    ),

    Exercise(
        id = "u116_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dekorasi kamar sangat bagus.",
        targetHanzi = "房间 装饰 很 好看。",
        targetPinyin = "Fángjiān zhuāngshì hěn hǎokàn.",
        wordChips = listOf("装饰:zhuāngshì", "很:hěn", "房间:Fángjiān", "好看。:hǎokàn."),
        correctAnswer = "房间,装饰,很,好看。",
        audioToSpeak = "房间装饰很好看。"
    )
)

val bab116Stage5Part2Exercises = listOf(
    Exercise(
        id = "u116_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装修",
        targetPinyin = "zhuāngxiū",
        targetTranslation = "Renovasi interior",
        correctAnswer = "Renovasi interior",
        audioToSpeak = "装修",
        pictureOptions = listOf(
            PictureOption("u116_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u116_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u116_s5_p2_opt1_1", "Renovasi interior", "", R.drawable.art_digi_internet, true),
            PictureOption("u116_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u116_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装饰",
        targetPinyin = "zhuāngshì",
        targetTranslation = "Dekorasi / menghias",
        correctAnswer = "Dekorasi / menghias",
        audioToSpeak = "装饰",
        pictureOptions = listOf(
            PictureOption("u116_s5_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u116_s5_p2_q2_pc1_opt3", "Dekorasi / menghias", "", R.drawable.art_fam_room, true),
            PictureOption("u116_s5_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u116_s5_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u116_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s5_p2_m2_1", "装饰", "zhuāngshì", "Dekorasi / menghias"),
            MatchPairItem("u116_s5_p2_m2_2", "装修", "zhuāngxiū", "Renovasi interior")
        )
    ),

    Exercise(
        id = "u116_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Renovasi interior",
        sentenceWithBlank = "装修 (________)",
        targetHanzi = "装修",
        targetPinyin = "zhuāngxiū",
        correctAnswer = "zhuangxiu",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "x", "i", "e", "o", "s", "t"),
        audioToSpeak = "装修"
    ),

    Exercise(
        id = "u116_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 用 鲜花 装饰 自己的 房间。",
        targetPinyin = "Tā yòng xiānhuā zhuāngshì zìjǐde fángjiān.",
        targetTranslation = "Dia menghias kamarnya dengan bunga segar.",
        correctAnswer = "Dia menghias kamarnya dengan bunga segar.",
        audioToSpeak = "她用鲜花装饰自己的房间。",
        options = listOf(
            "Dia menghias kamarnya dengan bunga segar.",
            "Dinding ini sangat putih.",
            "Di atas ambang jendela ada bunga.",
            "Bagian dalam rumah ini sangat indah."
        )
    ),

    Exercise(
        id = "u116_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 房子 下个月 开始 装修。",
        targetPinyin = "Xīn fángzi xiàgèyuè kāishǐ zhuāngxiū.",
        targetTranslation = "Rumah baru mulai direnovasi bulan depan.",
        correctAnswer = "Rumah baru mulai direnovasi bulan depan.",
        illustrationRes = 0,
        audioToSpeak = "新房子下个月开始装修。",
        options = listOf(
            "Rumah baru mulai direnovasi bulan depan.",
            "Dia menghias kamarnya dengan bunga segar.",
            "Ruang rawat ini sangat tenang.",
            "Barang ada di gudang sebelah timur."
        )
    ),

    Exercise(
        id = "u116_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menghias kamarnya dengan bunga segar.",
        targetHanzi = "她 用 鲜花 装饰 自己的 房间。",
        targetPinyin = "Tā yòng xiānhuā zhuāngshì zìjǐde fángjiān.",
        wordChips = listOf("鲜花:xiānhuā", "自己的:zìjǐde", "房间。:fángjiān.", "她:Tā", "装饰:zhuāngshì", "用:yòng"),
        correctAnswer = "她,用,鲜花,装饰,自己的,房间。",
        illustrationRes = 0,
        audioToSpeak = "她用鲜花装饰自己的房间。"
    ),

    Exercise(
        id = "u116_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah baru mulai direnovasi bulan depan.",
        targetHanzi = "新 房子 下个月 开始 装修。",
        targetPinyin = "Xīn fángzi xiàgèyuè kāishǐ zhuāngxiū.",
        wordChips = listOf("下个月:xiàgèyuè", "装修。:zhuāngxiū.", "新:Xīn", "开始:kāishǐ", "房子:fángzi"),
        correctAnswer = "新,房子,下个月,开始,装修。",
        audioToSpeak = "新房子下个月开始装修。"
    )
)
