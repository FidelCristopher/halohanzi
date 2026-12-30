package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab116Stage8Part1Exercises = listOf(
    Exercise(
        id = "u116_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他穿着黑色西装。",
        targetPinyin = "Tā chuān zhe hēisè xīzhuāng.",
        targetTranslation = "Dia mengenakan setelan jas hitam.",
        dialogueSpeakerText = "夜间天气比较冷。",
        dialogueSpeakerPinyin = "Yèjiān tiānqì bǐjiào lěng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("着:zhe", "穿:chuān", "黑色:hēisè", "他:Tā", "西装。:xīzhuāng."),
        correctAnswer = "他,穿,着,黑色,西装。",
        audioToSpeak = "他穿着黑色西装。"
    ),
    Exercise(
        id = "u116_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夜间天气比较冷。",
        targetPinyin = "Yèjiān tiānqì bǐjiào lěng.",
        targetTranslation = "Cuaca pada malam hari cukup dingin.",
        dialogueSpeakerText = "他穿着黑色西装。",
        dialogueSpeakerPinyin = "Tā chuān zhe hēisè xīzhuāng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("夜间:Yèjiān", "天气:tiānqì", "冷。:lěng.", "比较:bǐjiào"),
        correctAnswer = "夜间,天气,比较,冷。",
        audioToSpeak = "夜间天气比较冷。"
    ),
    Exercise(
        id = "u116_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他穿着黑色西装。",
        targetPinyin = "Tā chuān zhe hēisè xīzhuāng.",
        targetTranslation = "Dia mengenakan setelan jas hitam.",
        sentenceWithBlank = "____ 穿 着 黑色 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "西装。:xīzhuāng.", "着:zhe", "穿:chuān"),
        correctAnswer = "他,西装。",
        audioToSpeak = "他穿着黑色西装。"
    ),
    Exercise(
        id = "u116_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夜间天气比较冷。",
        targetPinyin = "Yèjiān tiānqì bǐjiào lěng.",
        targetTranslation = "Cuaca pada malam hari cukup dingin.",
        sentenceWithBlank = "____ 天气 比较 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夜间:Yèjiān", "冷。:lěng.", "天气:tiānqì", "比较:bǐjiào"),
        correctAnswer = "夜间,冷。",
        audioToSpeak = "夜间天气比较冷。"
    ),
    Exercise(
        id = "u116_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西装",
        targetPinyin = "xīzhuāng",
        targetTranslation = "Setelan jas",
        correctAnswer = "Setelan jas",
        audioToSpeak = "西装",
        pictureOptions = listOf(
            PictureOption("u116_s8_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u116_s8_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u116_s8_p1_opt1_1", "Setelan jas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u116_s8_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u116_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜间",
        targetPinyin = "yèjiān",
        targetTranslation = "Malam hari",
        correctAnswer = "Malam hari",
        audioToSpeak = "夜间",
        pictureOptions = listOf(
            PictureOption("u116_s8_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u116_s8_p1_opt2_1", "Malam hari", "", R.drawable.art_time_clock, true),
            PictureOption("u116_s8_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u116_s8_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u116_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s8_p1_m3_1", "西装", "xīzhuāng", "Setelan jas"),
            MatchPairItem("u116_s8_p1_m3_2", "夜间", "yèjiān", "Malam hari")
        )
    ),

    Exercise(
        id = "u116_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Setelan jas",
        sentenceWithBlank = "西装 (________)",
        targetHanzi = "西装",
        targetPinyin = "xīzhuāng",
        correctAnswer = "xizhuang",
        keyboardKeys = listOf("x", "i", "z", "h", "u", "a", "n", "g", "e", "o", "s", "t"),
        audioToSpeak = "西装"
    ),

    Exercise(
        id = "u116_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Malam hari",
        sentenceWithBlank = "夜间 (________)",
        targetHanzi = "夜间",
        targetPinyin = "yèjiān",
        correctAnswer = "yejian",
        keyboardKeys = listOf("y", "e", "j", "i", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "夜间"
    ),

    Exercise(
        id = "u116_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 穿 着 黑色 西装。",
        targetPinyin = "Tā chuān zhe hēisè xīzhuāng.",
        targetTranslation = "Dia mengenakan setelan jas hitam.",
        correctAnswer = "Dia mengenakan setelan jas hitam.",
        audioToSpeak = "他穿着黑色西装。",
        options = listOf(
            "Dia mengenakan setelan jas hitam.",
            "Dekorasi kamar sangat bagus.",
            "Dia menghias kamarnya dengan bunga segar.",
            "Rumah baru mulai direnovasi bulan depan."
        )
    ),

    Exercise(
        id = "u116_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夜间 天气 比较 冷。",
        targetPinyin = "Yèjiān tiānqì bǐjiào lěng.",
        targetTranslation = "Cuaca pada malam hari cukup dingin.",
        correctAnswer = "Cuaca pada malam hari cukup dingin.",
        illustrationRes = 0,
        audioToSpeak = "夜间天气比较冷。",
        options = listOf(
            "Cuaca pada malam hari cukup dingin.",
            "Sarapan juga termasuk di dalam biaya kamar.",
            "Sore ini saya pergi ke kantor pos mengirim sepucuk surat.",
            "Dia mengenakan setelan jas hitam."
        )
    ),

    Exercise(
        id = "u116_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mengenakan setelan jas hitam.",
        targetHanzi = "他 穿 着 黑色 西装。",
        targetPinyin = "Tā chuān zhe hēisè xīzhuāng.",
        wordChips = listOf("着:zhe", "穿:chuān", "黑色:hēisè", "他:Tā", "西装。:xīzhuāng."),
        correctAnswer = "他,穿,着,黑色,西装。",
        illustrationRes = 0,
        audioToSpeak = "他穿着黑色西装。"
    ),

    Exercise(
        id = "u116_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca pada malam hari cukup dingin.",
        targetHanzi = "夜间 天气 比较 冷。",
        targetPinyin = "Yèjiān tiānqì bǐjiào lěng.",
        wordChips = listOf("夜间:Yèjiān", "天气:tiānqì", "冷。:lěng.", "比较:bǐjiào"),
        correctAnswer = "夜间,天气,比较,冷。",
        audioToSpeak = "夜间天气比较冷。"
    )
)

val bab116Stage8Part2Exercises = listOf(
    Exercise(
        id = "u116_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜间",
        targetPinyin = "yèjiān",
        targetTranslation = "Malam hari",
        correctAnswer = "Malam hari",
        audioToSpeak = "夜间",
        pictureOptions = listOf(
            PictureOption("u116_s8_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u116_s8_p2_opt1_1", "Malam hari", "", R.drawable.art_time_clock, true),
            PictureOption("u116_s8_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u116_s8_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u116_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西装",
        targetPinyin = "xīzhuāng",
        targetTranslation = "Setelan jas",
        correctAnswer = "Setelan jas",
        audioToSpeak = "西装",
        pictureOptions = listOf(
            PictureOption("u116_s8_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u116_s8_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u116_s8_p2_q2_pc1_opt2", "Setelan jas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u116_s8_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u116_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s8_p2_m2_1", "西装", "xīzhuāng", "Setelan jas"),
            MatchPairItem("u116_s8_p2_m2_2", "夜间", "yèjiān", "Malam hari")
        )
    ),

    Exercise(
        id = "u116_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Malam hari",
        sentenceWithBlank = "夜间 (________)",
        targetHanzi = "夜间",
        targetPinyin = "yèjiān",
        correctAnswer = "yejian",
        keyboardKeys = listOf("y", "e", "j", "i", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "夜间"
    ),

    Exercise(
        id = "u116_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 明天 要 穿 新西装 上班。",
        targetPinyin = "Bàba míngtiān yào chuān xīnxīzhuāng shàngbān.",
        targetTranslation = "Besok ayah akan memakai jas baru ke kantor.",
        correctAnswer = "Besok ayah akan memakai jas baru ke kantor.",
        audioToSpeak = "爸爸明天要穿新西装上班。",
        options = listOf(
            "Besok ayah akan memakai jas baru ke kantor.",
            "Dia menghias kamarnya dengan bunga segar.",
            "Rumah baru mulai direnovasi bulan depan.",
            "Ruang rawat ini sangat tenang."
        )
    ),

    Exercise(
        id = "u116_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夜间 开车 一定 要 小心。",
        targetPinyin = "Yèjiān kāichē yídìng yào xiǎoxīn.",
        targetTranslation = "Menyetir pada malam hari harus berhati-hati.",
        correctAnswer = "Menyetir pada malam hari harus berhati-hati.",
        illustrationRes = 0,
        audioToSpeak = "夜间开车一定要小心。",
        options = listOf(
            "Menyetir pada malam hari harus berhati-hati.",
            "Sore ini saya pergi ke kantor pos mengirim sepucuk surat.",
            "Dia mengenakan setelan jas hitam.",
            "Cuaca pada malam hari cukup dingin."
        )
    ),

    Exercise(
        id = "u116_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok ayah akan memakai jas baru ke kantor.",
        targetHanzi = "爸爸 明天 要 穿 新西装 上班。",
        targetPinyin = "Bàba míngtiān yào chuān xīnxīzhuāng shàngbān.",
        wordChips = listOf("爸爸:Bàba", "要:yào", "明天:míngtiān", "上班。:shàngbān.", "新西装:xīnxīzhuāng", "穿:chuān"),
        correctAnswer = "爸爸,明天,要,穿,新西装,上班。",
        illustrationRes = 0,
        audioToSpeak = "爸爸明天要穿新西装上班。"
    ),

    Exercise(
        id = "u116_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyetir pada malam hari harus berhati-hati.",
        targetHanzi = "夜间 开车 一定 要 小心。",
        targetPinyin = "Yèjiān kāichē yídìng yào xiǎoxīn.",
        wordChips = listOf("开车:kāichē", "夜间:Yèjiān", "小心。:xiǎoxīn.", "一定:yídìng", "要:yào"),
        correctAnswer = "夜间,开车,一定,要,小心。",
        audioToSpeak = "夜间开车一定要小心。"
    )
)
