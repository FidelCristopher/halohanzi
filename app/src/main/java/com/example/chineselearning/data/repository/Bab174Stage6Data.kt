package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage6Part1Exercises = listOf(
    Exercise(
        id = "u174_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我找中介租房。",
        targetPinyin = "Wǒ zhǎo zhōngjiè zūfáng.",
        targetTranslation = "Saya mencari agen untuk menyewa rumah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("中介:zhōngjiè", "我:Wǒ", "租房。:zūfáng.", "找:zhǎo"),
        correctAnswer = "我,找,中介,租房。",
        audioToSpeak = "我找中介租房。"
    ),
    Exercise(
        id = "u174_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他能承受压力。",
        targetPinyin = "Tā néng chéngshòu yālì.",
        targetTranslation = "Dia bisa menanggung tekanan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("承受:chéngshòu", "他:Tā", "压力。:yālì.", "能:néng"),
        correctAnswer = "他,能,承受,压力。",
        audioToSpeak = "他能承受压力。"
    ),
    Exercise(
        id = "u174_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我找中介租房。",
        targetPinyin = "Wǒ zhǎo zhōngjiè zūfáng.",
        targetTranslation = "Saya mencari agen untuk menyewa rumah.",
        sentenceWithBlank = "____ 找 中介 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "租房。:zūfáng.", "中介:zhōngjiè", "找:zhǎo"),
        correctAnswer = "我,租房。",
        audioToSpeak = "我找中介租房。"
    ),
    Exercise(
        id = "u174_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他能承受压力。",
        targetPinyin = "Tā néng chéngshòu yālì.",
        targetTranslation = "Dia bisa menanggung tekanan.",
        sentenceWithBlank = "____ 能 承受 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "压力。:yālì.", "承受:chéngshòu", "能:néng"),
        correctAnswer = "他,压力。",
        audioToSpeak = "他能承受压力。"
    ),
    Exercise(
        id = "u174_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中介",
        targetPinyin = "zhōngjiè",
        targetTranslation = "Agen / perantara",
        correctAnswer = "Agen / perantara",
        audioToSpeak = "中介",
        pictureOptions = listOf(
            PictureOption("u174_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u174_s6_p1_opt1_1", "Agen / perantara", "", R.drawable.art_pos_right, true),
            PictureOption("u174_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u174_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中期",
        targetPinyin = "zhōngqī",
        targetTranslation = "Pertengahan",
        correctAnswer = "Pertengahan",
        audioToSpeak = "中期",
        pictureOptions = listOf(
            PictureOption("u174_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s6_p1_opt2_1", "Pertengahan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u174_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u174_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承受",
        targetPinyin = "chéngshòu",
        targetTranslation = "Menanggung / menahan",
        correctAnswer = "Menanggung / menahan",
        audioToSpeak = "承受",
        pictureOptions = listOf(
            PictureOption("u174_s6_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u174_s6_p1_q3_pc1_opt2", "Menanggung / menahan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u174_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u174_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u174_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s6_p1_m3_1", "中介", "zhōngjiè", "Agen / perantara"),
            MatchPairItem("u174_s6_p1_m3_2", "中期", "zhōngqī", "Pertengahan"),
            MatchPairItem("u174_s6_p1_m3_3", "承受", "chéngshòu", "Menanggung / menahan")
        )
    ),

    Exercise(
        id = "u174_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Agen / perantara",
        sentenceWithBlank = "中介 (________)",
        targetHanzi = "中介",
        targetPinyin = "zhōngjiè",
        correctAnswer = "zhongjie",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "e", "a", "u", "s", "t"),
        audioToSpeak = "中介"
    ),

    Exercise(
        id = "u174_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pertengahan",
        sentenceWithBlank = "中期 (________)",
        targetHanzi = "中期",
        targetPinyin = "zhōngqī",
        correctAnswer = "zhongqi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "q", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中期"
    ),

    Exercise(
        id = "u174_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 找 中介 租房。",
        targetPinyin = "Wǒ zhǎo zhōngjiè zūfáng.",
        targetTranslation = "Saya mencari agen untuk menyewa rumah.",
        correctAnswer = "Saya mencari agen untuk menyewa rumah.",
        audioToSpeak = "我找中介租房。",
        options = listOf(
            "Saya mencari agen untuk menyewa rumah.",
            "Kakek adalah dokter pengobatan tradisional Tiongkok.",
            "Obat tradisional ini walaupun pahit tetapi manjur.",
            "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM."
        )
    ),

    Exercise(
        id = "u174_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 能 承受 压力。",
        targetPinyin = "Tā néng chéngshòu yālì.",
        targetTranslation = "Dia bisa menanggung tekanan.",
        correctAnswer = "Dia bisa menanggung tekanan.",
        illustrationRes = 0,
        audioToSpeak = "他能承受压力。",
        options = listOf(
            "Dia bisa menanggung tekanan.",
            "Saya mencari agen untuk menyewa rumah.",
            "Rencana ini sekarang sudah mencapai tahap pertengahan.",
            "Benda yang terlalu berat tidak dapat ditahan meja."
        )
    ),

    Exercise(
        id = "u174_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mencari agen untuk menyewa rumah.",
        targetHanzi = "我 找 中介 租房。",
        targetPinyin = "Wǒ zhǎo zhōngjiè zūfáng.",
        wordChips = listOf("中介:zhōngjiè", "我:Wǒ", "租房。:zūfáng.", "找:zhǎo"),
        correctAnswer = "我,找,中介,租房。",
        illustrationRes = 0,
        audioToSpeak = "我找中介租房。"
    ),

    Exercise(
        id = "u174_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bisa menanggung tekanan.",
        targetHanzi = "他 能 承受 压力。",
        targetPinyin = "Tā néng chéngshòu yālì.",
        wordChips = listOf("承受:chéngshòu", "他:Tā", "压力。:yālì.", "能:néng"),
        correctAnswer = "他,能,承受,压力。",
        audioToSpeak = "他能承受压力。"
    )
)

val bab174Stage6Part2Exercises = listOf(
    Exercise(
        id = "u174_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中期",
        targetPinyin = "zhōngqī",
        targetTranslation = "Pertengahan",
        correctAnswer = "Pertengahan",
        audioToSpeak = "中期",
        pictureOptions = listOf(
            PictureOption("u174_s6_p2_opt1_1", "Pertengahan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u174_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u174_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u174_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u174_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承受",
        targetPinyin = "chéngshòu",
        targetTranslation = "Menanggung / menahan",
        correctAnswer = "Menanggung / menahan",
        audioToSpeak = "承受",
        pictureOptions = listOf(
            PictureOption("u174_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u174_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u174_s6_p2_opt2_1", "Menanggung / menahan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u174_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u174_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中介",
        targetPinyin = "zhōngjiè",
        targetTranslation = "Agen / perantara",
        correctAnswer = "Agen / perantara",
        audioToSpeak = "中介",
        pictureOptions = listOf(
            PictureOption("u174_s6_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u174_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s6_p2_q3_pc1_opt2", "Agen / perantara", "", R.drawable.art_pos_right, true),
            PictureOption("u174_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u174_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s6_p2_m3_1", "中介", "zhōngjiè", "Agen / perantara"),
            MatchPairItem("u174_s6_p2_m3_2", "中期", "zhōngqī", "Pertengahan"),
            MatchPairItem("u174_s6_p2_m3_3", "承受", "chéngshòu", "Menanggung / menahan")
        )
    ),

    Exercise(
        id = "u174_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pertengahan",
        sentenceWithBlank = "中期 (________)",
        targetHanzi = "中期",
        targetPinyin = "zhōngqī",
        correctAnswer = "zhongqi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "q", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中期"
    ),

    Exercise(
        id = "u174_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menanggung / menahan",
        sentenceWithBlank = "承受 (________)",
        targetHanzi = "承受",
        targetPinyin = "chéngshòu",
        correctAnswer = "chengshou",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "s", "o", "u", "a", "i", "t", "l"),
        audioToSpeak = "承受"
    ),

    Exercise(
        id = "u174_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 计划 现在 到了 中期。",
        targetPinyin = "Zhège jìhuà xiànzài dàole zhōngqī.",
        targetTranslation = "Rencana ini sekarang sudah mencapai tahap pertengahan.",
        correctAnswer = "Rencana ini sekarang sudah mencapai tahap pertengahan.",
        audioToSpeak = "这个计划现在到了中期。",
        options = listOf(
            "Rencana ini sekarang sudah mencapai tahap pertengahan.",
            "Obat tradisional ini walaupun pahit tetapi manjur.",
            "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM.",
            "Di sini ada banyak produk khas daerah."
        )
    ),

    Exercise(
        id = "u174_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "太重 的 东西 桌子 承受 不了。",
        targetPinyin = "Tàizhòng de dōngxi zhuōzi chéngshòu bùliǎo.",
        targetTranslation = "Benda yang terlalu berat tidak dapat ditahan meja.",
        correctAnswer = "Benda yang terlalu berat tidak dapat ditahan meja.",
        illustrationRes = 0,
        audioToSpeak = "太重的东西桌子承受不了。",
        options = listOf(
            "Benda yang terlalu berat tidak dapat ditahan meja.",
            "Dia bisa menanggung tekanan.",
            "Rencana ini sekarang sudah mencapai tahap pertengahan.",
            "Kakak laki-laki sangat tinggi besar."
        )
    ),

    Exercise(
        id = "u174_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rencana ini sekarang sudah mencapai tahap pertengahan.",
        targetHanzi = "这个 计划 现在 到了 中期。",
        targetPinyin = "Zhège jìhuà xiànzài dàole zhōngqī.",
        wordChips = listOf("中期。:zhōngqī.", "到了:dàole", "这个:Zhège", "计划:jìhuà", "现在:xiànzài"),
        correctAnswer = "这个,计划,现在,到了,中期。",
        illustrationRes = 0,
        audioToSpeak = "这个计划现在到了中期。"
    ),

    Exercise(
        id = "u174_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Benda yang terlalu berat tidak dapat ditahan meja.",
        targetHanzi = "太重 的 东西 桌子 承受 不了。",
        targetPinyin = "Tàizhòng de dōngxi zhuōzi chéngshòu bùliǎo.",
        wordChips = listOf("东西:dōngxi", "桌子:zhuōzi", "不了。:bùliǎo.", "太重:Tàizhòng", "承受:chéngshòu", "的:de"),
        correctAnswer = "太重,的,东西,桌子,承受,不了。",
        audioToSpeak = "太重的东西桌子承受不了。"
    )
)
