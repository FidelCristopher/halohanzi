package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage6Part1Exercises = listOf(
    Exercise(
        id = "u157_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把这里当作家。",
        targetPinyin = "Qǐng bǎ zhèlǐ dàngzuò jiā.",
        targetTranslation = "Anggaplah tempat ini seperti rumah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("把:bǎ", "当作:dàngzuò", "家。:jiā.", "这里:zhèlǐ", "请:Qǐng"),
        correctAnswer = "请,把,这里,当作,家。",
        audioToSpeak = "请把这里当作家。"
    ),
    Exercise(
        id = "u157_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的综合能力强。",
        targetPinyin = "Tā de zōnghé nénglì qiáng.",
        targetTranslation = "Kemampuan menyeluruhnya kuat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("能力:nénglì", "的:de", "综合:zōnghé", "强。:qiáng.", "他:Tā"),
        correctAnswer = "他,的,综合,能力,强。",
        audioToSpeak = "他的综合能力强。"
    ),
    Exercise(
        id = "u157_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把这里当作家。",
        targetPinyin = "Qǐng bǎ zhèlǐ dàngzuò jiā.",
        targetTranslation = "Anggaplah tempat ini seperti rumah.",
        sentenceWithBlank = "____ 把 这里 当作 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "家。:jiā.", "把:bǎ", "当作:dàngzuò"),
        correctAnswer = "请,家。",
        audioToSpeak = "请把这里当作家。"
    ),
    Exercise(
        id = "u157_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的综合能力强。",
        targetPinyin = "Tā de zōnghé nénglì qiáng.",
        targetTranslation = "Kemampuan menyeluruhnya kuat.",
        sentenceWithBlank = "____ 的 综合 能力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "强。:qiáng.", "能力:nénglì", "的:de"),
        correctAnswer = "他,强。",
        audioToSpeak = "他的综合能力强。"
    ),
    Exercise(
        id = "u157_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当作",
        targetPinyin = "dàngzuò",
        targetTranslation = "Menganggap sebagai",
        correctAnswer = "Menganggap sebagai",
        audioToSpeak = "当作",
        pictureOptions = listOf(
            PictureOption("u157_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u157_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u157_s6_p1_opt1_1", "Menganggap sebagai", "", R.drawable.art_digi_internet, true),
            PictureOption("u157_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u157_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看作",
        targetPinyin = "kànzuò",
        targetTranslation = "Memandang sebagai",
        correctAnswer = "Memandang sebagai",
        audioToSpeak = "看作",
        pictureOptions = listOf(
            PictureOption("u157_s6_p1_opt2_1", "Memandang sebagai", "", R.drawable.art_digi_internet, true),
            PictureOption("u157_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u157_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u157_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u157_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "综合",
        targetPinyin = "zōnghé",
        targetTranslation = "Menyintesis / menyeluruh",
        correctAnswer = "Menyintesis / menyeluruh",
        audioToSpeak = "综合",
        pictureOptions = listOf(
            PictureOption("u157_s6_p1_q3_pc1_opt1", "Menyintesis / menyeluruh", "", R.drawable.art_edu_author, true),
            PictureOption("u157_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u157_s6_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u157_s6_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u157_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s6_p1_m3_1", "当作", "dàngzuò", "Menganggap sebagai"),
            MatchPairItem("u157_s6_p1_m3_2", "看作", "kànzuò", "Memandang sebagai"),
            MatchPairItem("u157_s6_p1_m3_3", "综合", "zōnghé", "Menyintesis / menyeluruh")
        )
    ),

    Exercise(
        id = "u157_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menganggap sebagai",
        sentenceWithBlank = "当作 (________)",
        targetHanzi = "当作",
        targetPinyin = "dàngzuò",
        correctAnswer = "dangzuo",
        keyboardKeys = listOf("d", "a", "n", "g", "z", "u", "o", "e", "i", "h", "s", "t"),
        audioToSpeak = "当作"
    ),

    Exercise(
        id = "u157_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memandang sebagai",
        sentenceWithBlank = "看作 (________)",
        targetHanzi = "看作",
        targetPinyin = "kànzuò",
        correctAnswer = "kanzuo",
        keyboardKeys = listOf("k", "a", "n", "z", "u", "o", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "看作"
    ),

    Exercise(
        id = "u157_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这里 当作 家。",
        targetPinyin = "Qǐng bǎ zhèlǐ dàngzuò jiā.",
        targetTranslation = "Anggaplah tempat ini seperti rumah.",
        correctAnswer = "Anggaplah tempat ini seperti rumah.",
        audioToSpeak = "请把这里当作家。",
        options = listOf(
            "Anggaplah tempat ini seperti rumah.",
            "Kombinasi ini sangat bagus dilihat.",
            "Kita harus menggabungkan belajar dan bekerja.",
            "Kombinasi dua warna ini sangat indah."
        )
    ),

    Exercise(
        id = "u157_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 综合 能力 强。",
        targetPinyin = "Tā de zōnghé nénglì qiáng.",
        targetTranslation = "Kemampuan menyeluruhnya kuat.",
        correctAnswer = "Kemampuan menyeluruhnya kuat.",
        illustrationRes = 0,
        audioToSpeak = "他的综合能力强。",
        options = listOf(
            "Kemampuan menyeluruhnya kuat.",
            "Anggaplah tempat ini seperti rumah.",
            "Saya memandang dia sebagai teman baik.",
            "Kita harus menyintesis pendapat semua orang."
        )
    ),

    Exercise(
        id = "u157_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anggaplah tempat ini seperti rumah.",
        targetHanzi = "请 把 这里 当作 家。",
        targetPinyin = "Qǐng bǎ zhèlǐ dàngzuò jiā.",
        wordChips = listOf("把:bǎ", "当作:dàngzuò", "家。:jiā.", "这里:zhèlǐ", "请:Qǐng"),
        correctAnswer = "请,把,这里,当作,家。",
        illustrationRes = 0,
        audioToSpeak = "请把这里当作家。"
    ),

    Exercise(
        id = "u157_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemampuan menyeluruhnya kuat.",
        targetHanzi = "他 的 综合 能力 强。",
        targetPinyin = "Tā de zōnghé nénglì qiáng.",
        wordChips = listOf("能力:nénglì", "的:de", "综合:zōnghé", "强。:qiáng.", "他:Tā"),
        correctAnswer = "他,的,综合,能力,强。",
        audioToSpeak = "他的综合能力强。"
    )
)

val bab157Stage6Part2Exercises = listOf(
    Exercise(
        id = "u157_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看作",
        targetPinyin = "kànzuò",
        targetTranslation = "Memandang sebagai",
        correctAnswer = "Memandang sebagai",
        audioToSpeak = "看作",
        pictureOptions = listOf(
            PictureOption("u157_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u157_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u157_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u157_s6_p2_opt1_1", "Memandang sebagai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u157_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "综合",
        targetPinyin = "zōnghé",
        targetTranslation = "Menyintesis / menyeluruh",
        correctAnswer = "Menyintesis / menyeluruh",
        audioToSpeak = "综合",
        pictureOptions = listOf(
            PictureOption("u157_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u157_s6_p2_opt2_1", "Menyintesis / menyeluruh", "", R.drawable.art_edu_author, true),
            PictureOption("u157_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u157_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u157_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当作",
        targetPinyin = "dàngzuò",
        targetTranslation = "Menganggap sebagai",
        correctAnswer = "Menganggap sebagai",
        audioToSpeak = "当作",
        pictureOptions = listOf(
            PictureOption("u157_s6_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u157_s6_p2_q3_pc1_opt2", "Menganggap sebagai", "", R.drawable.art_digi_internet, true),
            PictureOption("u157_s6_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u157_s6_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u157_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s6_p2_m3_1", "当作", "dàngzuò", "Menganggap sebagai"),
            MatchPairItem("u157_s6_p2_m3_2", "看作", "kànzuò", "Memandang sebagai"),
            MatchPairItem("u157_s6_p2_m3_3", "综合", "zōnghé", "Menyintesis / menyeluruh")
        )
    ),

    Exercise(
        id = "u157_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memandang sebagai",
        sentenceWithBlank = "看作 (________)",
        targetHanzi = "看作",
        targetPinyin = "kànzuò",
        correctAnswer = "kanzuo",
        keyboardKeys = listOf("k", "a", "n", "z", "u", "o", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "看作"
    ),

    Exercise(
        id = "u157_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyintesis / menyeluruh",
        sentenceWithBlank = "综合 (________)",
        targetHanzi = "综合",
        targetPinyin = "zōnghé",
        correctAnswer = "zonghe",
        keyboardKeys = listOf("z", "o", "n", "g", "h", "e", "a", "i", "u", "s", "t", "l"),
        audioToSpeak = "综合"
    ),

    Exercise(
        id = "u157_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 他 看作 好 朋友。",
        targetPinyin = "Wǒ bǎ tā kànzuò hǎo péngyou.",
        targetTranslation = "Saya memandang dia sebagai teman baik.",
        correctAnswer = "Saya memandang dia sebagai teman baik.",
        audioToSpeak = "我把他看作好朋友。",
        options = listOf(
            "Saya memandang dia sebagai teman baik.",
            "Kita harus menggabungkan belajar dan bekerja.",
            "Kombinasi dua warna ini sangat indah.",
            "Saya magang di rumah sakit."
        )
    ),

    Exercise(
        id = "u157_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 综合 大家 的 意见。",
        targetPinyin = "Wǒmen yào zōnghé dàjiā de yìjiàn.",
        targetTranslation = "Kita harus menyintesis pendapat semua orang.",
        correctAnswer = "Kita harus menyintesis pendapat semua orang.",
        illustrationRes = 0,
        audioToSpeak = "我们要综合大家的意见。",
        options = listOf(
            "Kita harus menyintesis pendapat semua orang.",
            "Kemampuan menyeluruhnya kuat.",
            "Saya memandang dia sebagai teman baik.",
            "Dia sudah membuat keputusan."
        )
    ),

    Exercise(
        id = "u157_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya memandang dia sebagai teman baik.",
        targetHanzi = "我 把 他 看作 好 朋友。",
        targetPinyin = "Wǒ bǎ tā kànzuò hǎo péngyou.",
        wordChips = listOf("把:bǎ", "看作:kànzuò", "我:Wǒ", "他:tā", "好:hǎo", "朋友。:péngyou."),
        correctAnswer = "我,把,他,看作,好,朋友。",
        illustrationRes = 0,
        audioToSpeak = "我把他看作好朋友。"
    ),

    Exercise(
        id = "u157_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menyintesis pendapat semua orang.",
        targetHanzi = "我们 要 综合 大家 的 意见。",
        targetPinyin = "Wǒmen yào zōnghé dàjiā de yìjiàn.",
        wordChips = listOf("意见。:yìjiàn.", "我们:Wǒmen", "大家:dàjiā", "要:yào", "的:de", "综合:zōnghé"),
        correctAnswer = "我们,要,综合,大家,的,意见。",
        audioToSpeak = "我们要综合大家的意见。"
    )
)
