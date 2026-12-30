package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab113Stage5Part1Exercises = listOf(
    Exercise(
        id = "u113_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我此前没来过。",
        targetPinyin = "Wǒ cǐqián méi lái guo.",
        targetTranslation = "Aku belum pernah datang sebelum ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "没:méi", "来:lái", "此前:cǐqián", "过。:guo."),
        correctAnswer = "我,此前,没,来,过。",
        audioToSpeak = "我此前没来过。"
    ),
    Exercise(
        id = "u113_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我通常七点起床。",
        targetPinyin = "Wǒ tōngcháng qī diǎn qǐchuáng.",
        targetTranslation = "Aku biasanya bangun pukul tujuh.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("点:diǎn", "起床。:qǐchuáng.", "我:Wǒ", "通常:tōngcháng", "七:qī"),
        correctAnswer = "我,通常,七,点,起床。",
        audioToSpeak = "我通常七点起床。"
    ),
    Exercise(
        id = "u113_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我此前没来过。",
        targetPinyin = "Wǒ cǐqián méi lái guo.",
        targetTranslation = "Aku belum pernah datang sebelum ini.",
        sentenceWithBlank = "____ 此前 没 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "过。:guo.", "没:méi", "来:lái"),
        correctAnswer = "我,过。",
        audioToSpeak = "我此前没来过。"
    ),
    Exercise(
        id = "u113_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我通常七点起床。",
        targetPinyin = "Wǒ tōngcháng qī diǎn qǐchuáng.",
        targetTranslation = "Aku biasanya bangun pukul tujuh.",
        sentenceWithBlank = "____ 通常 七 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "起床。:qǐchuáng.", "点:diǎn", "通常:tōngcháng"),
        correctAnswer = "我,起床。",
        audioToSpeak = "我通常七点起床。"
    ),
    Exercise(
        id = "u113_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此前",
        targetPinyin = "cǐqián",
        targetTranslation = "Sebelum ini",
        correctAnswer = "Sebelum ini",
        audioToSpeak = "此前",
        pictureOptions = listOf(
            PictureOption("u113_s5_p1_opt1_1", "Sebelum ini", "", R.drawable.art_pos_front, true),
            PictureOption("u113_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u113_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u113_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通常",
        targetPinyin = "tōngcháng",
        targetTranslation = "Biasanya / umumnya",
        correctAnswer = "Biasanya / umumnya",
        audioToSpeak = "通常",
        pictureOptions = listOf(
            PictureOption("u113_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u113_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u113_s5_p1_opt2_1", "Biasanya / umumnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u113_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u113_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s5_p1_m3_1", "此前", "cǐqián", "Sebelum ini"),
            MatchPairItem("u113_s5_p1_m3_2", "通常", "tōngcháng", "Biasanya / umumnya")
        )
    ),

    Exercise(
        id = "u113_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebelum ini",
        sentenceWithBlank = "此前 (________)",
        targetHanzi = "此前",
        targetPinyin = "cǐqián",
        correctAnswer = "ciqian",
        keyboardKeys = listOf("c", "i", "q", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "此前"
    ),

    Exercise(
        id = "u113_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biasanya / umumnya",
        sentenceWithBlank = "通常 (________)",
        targetHanzi = "通常",
        targetPinyin = "tōngcháng",
        correctAnswer = "tongchang",
        keyboardKeys = listOf("t", "o", "n", "g", "c", "h", "a", "e", "i", "u", "s", "l"),
        audioToSpeak = "通常"
    ),

    Exercise(
        id = "u113_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 此前 没 来 过。",
        targetPinyin = "Wǒ cǐqián méi lái guo.",
        targetTranslation = "Aku belum pernah datang sebelum ini.",
        correctAnswer = "Aku belum pernah datang sebelum ini.",
        audioToSpeak = "我此前没来过。",
        options = listOf(
            "Aku belum pernah datang sebelum ini.",
            "Setiap orang harus mematuhi aturan lalu lintas.",
            "Ini adalah urusan besar.",
            "Kamu salah mengerti."
        )
    ),

    Exercise(
        id = "u113_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 通常 七 点 起床。",
        targetPinyin = "Wǒ tōngcháng qī diǎn qǐchuáng.",
        targetTranslation = "Aku biasanya bangun pukul tujuh.",
        correctAnswer = "Aku biasanya bangun pukul tujuh.",
        illustrationRes = 0,
        audioToSpeak = "我通常七点起床。",
        options = listOf(
            "Aku biasanya bangun pukul tujuh.",
            "Sebelum ini kami sudah mendiskusikan hal ini.",
            "Akhir pekan aku biasanya pergi membaca di perpustakaan.",
            "Kamu suka jenis yang mana?"
        )
    ),

    Exercise(
        id = "u113_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku belum pernah datang sebelum ini.",
        targetHanzi = "我 此前 没 来 过。",
        targetPinyin = "Wǒ cǐqián méi lái guo.",
        wordChips = listOf("我:Wǒ", "没:méi", "来:lái", "此前:cǐqián", "过。:guo."),
        correctAnswer = "我,此前,没,来,过。",
        illustrationRes = 0,
        audioToSpeak = "我此前没来过。"
    ),

    Exercise(
        id = "u113_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku biasanya bangun pukul tujuh.",
        targetHanzi = "我 通常 七 点 起床。",
        targetPinyin = "Wǒ tōngcháng qī diǎn qǐchuáng.",
        wordChips = listOf("点:diǎn", "起床。:qǐchuáng.", "我:Wǒ", "通常:tōngcháng", "七:qī"),
        correctAnswer = "我,通常,七,点,起床。",
        audioToSpeak = "我通常七点起床。"
    )
)

val bab113Stage5Part2Exercises = listOf(
    Exercise(
        id = "u113_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通常",
        targetPinyin = "tōngcháng",
        targetTranslation = "Biasanya / umumnya",
        correctAnswer = "Biasanya / umumnya",
        audioToSpeak = "通常",
        pictureOptions = listOf(
            PictureOption("u113_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u113_s5_p2_opt1_1", "Biasanya / umumnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u113_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u113_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此前",
        targetPinyin = "cǐqián",
        targetTranslation = "Sebelum ini",
        correctAnswer = "Sebelum ini",
        audioToSpeak = "此前",
        pictureOptions = listOf(
            PictureOption("u113_s5_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u113_s5_p2_q2_pc1_opt3", "Sebelum ini", "", R.drawable.art_pos_front, true),
            PictureOption("u113_s5_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u113_s5_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u113_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s5_p2_m2_1", "此前", "cǐqián", "Sebelum ini"),
            MatchPairItem("u113_s5_p2_m2_2", "通常", "tōngcháng", "Biasanya / umumnya")
        )
    ),

    Exercise(
        id = "u113_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biasanya / umumnya",
        sentenceWithBlank = "通常 (________)",
        targetHanzi = "通常",
        targetPinyin = "tōngcháng",
        correctAnswer = "tongchang",
        keyboardKeys = listOf("t", "o", "n", "g", "c", "h", "a", "e", "i", "u", "s", "l"),
        audioToSpeak = "通常"
    ),

    Exercise(
        id = "u113_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "此前 我们 已经 讨论 过 这事。",
        targetPinyin = "Cǐqián wǒmen yǐjīng tǎolùn guo zhèshì.",
        targetTranslation = "Sebelum ini kami sudah mendiskusikan hal ini.",
        correctAnswer = "Sebelum ini kami sudah mendiskusikan hal ini.",
        audioToSpeak = "此前我们已经讨论过这事。",
        options = listOf(
            "Sebelum ini kami sudah mendiskusikan hal ini.",
            "Ini adalah urusan besar.",
            "Kamu salah mengerti.",
            "Kami berusaha meraih nilai lebih baik lain kali."
        )
    ),

    Exercise(
        id = "u113_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 通常 去 图书馆 看书。",
        targetPinyin = "Zhōumò wǒ tōngcháng qù túshūguǎn kànshū.",
        targetTranslation = "Akhir pekan aku biasanya pergi membaca di perpustakaan.",
        correctAnswer = "Akhir pekan aku biasanya pergi membaca di perpustakaan.",
        illustrationRes = 0,
        audioToSpeak = "周末我通常去图书馆看书。",
        options = listOf(
            "Akhir pekan aku biasanya pergi membaca di perpustakaan.",
            "Sebelum ini kami sudah mendiskusikan hal ini.",
            "Kamu suka jenis yang mana?",
            "Buku ini milikku."
        )
    ),

    Exercise(
        id = "u113_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ini kami sudah mendiskusikan hal ini.",
        targetHanzi = "此前 我们 已经 讨论 过 这事。",
        targetPinyin = "Cǐqián wǒmen yǐjīng tǎolùn guo zhèshì.",
        wordChips = listOf("这事。:zhèshì.", "我们:wǒmen", "已经:yǐjīng", "此前:Cǐqián", "过:guo", "讨论:tǎolùn"),
        correctAnswer = "此前,我们,已经,讨论,过,这事。",
        illustrationRes = 0,
        audioToSpeak = "此前我们已经讨论过这事。"
    ),

    Exercise(
        id = "u113_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan aku biasanya pergi membaca di perpustakaan.",
        targetHanzi = "周末 我 通常 去 图书馆 看书。",
        targetPinyin = "Zhōumò wǒ tōngcháng qù túshūguǎn kànshū.",
        wordChips = listOf("图书馆:túshūguǎn", "我:wǒ", "通常:tōngcháng", "去:qù", "周末:Zhōumò", "看书。:kànshū."),
        correctAnswer = "周末,我,通常,去,图书馆,看书。",
        audioToSpeak = "周末我通常去图书馆看书。"
    )
)
