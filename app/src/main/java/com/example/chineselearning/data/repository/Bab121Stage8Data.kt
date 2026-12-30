package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab121Stage8Part1Exercises = listOf(
    Exercise(
        id = "u121_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只有个别人迟到。",
        targetPinyin = "Zhǐyǒu gèbié rén chídào.",
        targetTranslation = "Hanya beberapa orang saja yang terlambat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("人:rén", "迟到。:chídào.", "只有:Zhǐyǒu", "个别:gèbié"),
        correctAnswer = "只有,个别,人,迟到。",
        audioToSpeak = "只有个别人迟到。"
    ),
    Exercise(
        id = "u121_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我某天去看你。",
        targetPinyin = "Wǒmǒu tiān qù kàn nǐ.",
        targetTranslation = "Suatu hari nanti saya akan menemuimu.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "看:kàn", "我某:Wǒmǒu", "你。:nǐ.", "天:tiān"),
        correctAnswer = "我某,天,去,看,你。",
        audioToSpeak = "我某天去看你。"
    ),
    Exercise(
        id = "u121_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只有个别人迟到。",
        targetPinyin = "Zhǐyǒu gèbié rén chídào.",
        targetTranslation = "Hanya beberapa orang saja yang terlambat.",
        sentenceWithBlank = "____ 个别 人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只有:Zhǐyǒu", "迟到。:chídào.", "人:rén", "个别:gèbié"),
        correctAnswer = "只有,迟到。",
        audioToSpeak = "只有个别人迟到。"
    ),
    Exercise(
        id = "u121_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我某天去看你。",
        targetPinyin = "Wǒmǒu tiān qù kàn nǐ.",
        targetTranslation = "Suatu hari nanti saya akan menemuimu.",
        sentenceWithBlank = "____ 天 去 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我某:Wǒmǒu", "你。:nǐ.", "去:qù", "看:kàn"),
        correctAnswer = "我某,你。",
        audioToSpeak = "我某天去看你。"
    ),
    Exercise(
        id = "u121_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个别",
        targetPinyin = "gèbié",
        targetTranslation = "Beberapa / sebagian kecil",
        correctAnswer = "Beberapa / sebagian kecil",
        audioToSpeak = "个别",
        pictureOptions = listOf(
            PictureOption("u121_s8_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u121_s8_p1_opt1_1", "Beberapa / sebagian kecil", "", R.drawable.art_person_single, true),
            PictureOption("u121_s8_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u121_s8_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u121_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "某",
        targetPinyin = "mǒu",
        targetTranslation = "Tertentu / suatu",
        correctAnswer = "Tertentu / suatu",
        audioToSpeak = "某",
        pictureOptions = listOf(
            PictureOption("u121_s8_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u121_s8_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u121_s8_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u121_s8_p1_opt2_1", "Tertentu / suatu", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u121_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s8_p1_m3_1", "个别", "gèbié", "Beberapa / sebagian kecil"),
            MatchPairItem("u121_s8_p1_m3_2", "某", "mǒu", "Tertentu / suatu")
        )
    ),

    Exercise(
        id = "u121_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beberapa / sebagian kecil",
        sentenceWithBlank = "个别 (________)",
        targetHanzi = "个别",
        targetPinyin = "gèbié",
        correctAnswer = "gebie",
        keyboardKeys = listOf("g", "e", "b", "i", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "个别"
    ),

    Exercise(
        id = "u121_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tertentu / suatu",
        sentenceWithBlank = "某 (________)",
        targetHanzi = "某",
        targetPinyin = "mǒu",
        correctAnswer = "mou",
        keyboardKeys = listOf("m", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "某"
    ),

    Exercise(
        id = "u121_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只有 个别 人 迟到。",
        targetPinyin = "Zhǐyǒu gèbié rén chídào.",
        targetTranslation = "Hanya beberapa orang saja yang terlambat.",
        correctAnswer = "Hanya beberapa orang saja yang terlambat.",
        audioToSpeak = "只有个别人迟到。",
        options = listOf(
            "Hanya beberapa orang saja yang terlambat.",
            "Danau ini adalah buatan manusia.",
            "Sekarang biaya tenaga manusia semakin tinggi.",
            "Sekolah mendidik banyak talenta yang berguna."
        )
    ),

    Exercise(
        id = "u121_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我某 天 去 看 你。",
        targetPinyin = "Wǒmǒu tiān qù kàn nǐ.",
        targetTranslation = "Suatu hari nanti saya akan menemuimu.",
        correctAnswer = "Suatu hari nanti saya akan menemuimu.",
        illustrationRes = 0,
        audioToSpeak = "我某天去看你。",
        options = listOf(
            "Suatu hari nanti saya akan menemuimu.",
            "Sebagai manusia kita harus menepati janji.",
            "Begitu membicarakan wisata, dia langsung sangat bersemangat.",
            "Hanya beberapa orang saja yang terlambat."
        )
    ),

    Exercise(
        id = "u121_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya beberapa orang saja yang terlambat.",
        targetHanzi = "只有 个别 人 迟到。",
        targetPinyin = "Zhǐyǒu gèbié rén chídào.",
        wordChips = listOf("人:rén", "迟到。:chídào.", "只有:Zhǐyǒu", "个别:gèbié"),
        correctAnswer = "只有,个别,人,迟到。",
        illustrationRes = 0,
        audioToSpeak = "只有个别人迟到。"
    ),

    Exercise(
        id = "u121_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suatu hari nanti saya akan menemuimu.",
        targetHanzi = "我某 天 去 看 你。",
        targetPinyin = "Wǒmǒu tiān qù kàn nǐ.",
        wordChips = listOf("去:qù", "看:kàn", "我某:Wǒmǒu", "你。:nǐ.", "天:tiān"),
        correctAnswer = "我某,天,去,看,你。",
        audioToSpeak = "我某天去看你。"
    )
)

val bab121Stage8Part2Exercises = listOf(
    Exercise(
        id = "u121_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "某",
        targetPinyin = "mǒu",
        targetTranslation = "Tertentu / suatu",
        correctAnswer = "Tertentu / suatu",
        audioToSpeak = "某",
        pictureOptions = listOf(
            PictureOption("u121_s8_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s8_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u121_s8_p2_opt1_1", "Tertentu / suatu", "", R.drawable.art_log_question, true),
            PictureOption("u121_s8_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u121_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个别",
        targetPinyin = "gèbié",
        targetTranslation = "Beberapa / sebagian kecil",
        correctAnswer = "Beberapa / sebagian kecil",
        audioToSpeak = "个别",
        pictureOptions = listOf(
            PictureOption("u121_s8_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u121_s8_p2_q2_pc1_opt2", "Beberapa / sebagian kecil", "", R.drawable.art_person_single, true),
            PictureOption("u121_s8_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u121_s8_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u121_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s8_p2_m2_1", "个别", "gèbié", "Beberapa / sebagian kecil"),
            MatchPairItem("u121_s8_p2_m2_2", "某", "mǒu", "Tertentu / suatu")
        )
    ),

    Exercise(
        id = "u121_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tertentu / suatu",
        sentenceWithBlank = "某 (________)",
        targetHanzi = "某",
        targetPinyin = "mǒu",
        correctAnswer = "mou",
        keyboardKeys = listOf("m", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "某"
    ),

    Exercise(
        id = "u121_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 某所 大学 教 中文。",
        targetPinyin = "Tā zài mǒusuǒ dàxué jiāo Zhōngwén.",
        targetTranslation = "Dia mengajar bahasa Mandarin di suatu universitas.",
        correctAnswer = "Dia mengajar bahasa Mandarin di suatu universitas.",
        audioToSpeak = "他在某所大学教中文。",
        options = listOf(
            "Dia mengajar bahasa Mandarin di suatu universitas.",
            "Sekarang biaya tenaga manusia semakin tinggi.",
            "Sekolah mendidik banyak talenta yang berguna.",
            "Adik perempuan sangat mandiri."
        )
    ),

    Exercise(
        id = "u121_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 练习 里 有 个别 错字。",
        targetPinyin = "Zhège liànxí lǐ yǒu gèbié cuòzì.",
        targetTranslation = "Di dalam latihan ini ada beberapa huruf yang salah.",
        correctAnswer = "Di dalam latihan ini ada beberapa huruf yang salah.",
        illustrationRes = 0,
        audioToSpeak = "这个练习里有个别错字。",
        options = listOf(
            "Di dalam latihan ini ada beberapa huruf yang salah.",
            "Begitu membicarakan wisata, dia langsung sangat bersemangat.",
            "Hanya beberapa orang saja yang terlambat.",
            "Suatu hari nanti saya akan menemuimu."
        )
    ),

    Exercise(
        id = "u121_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mengajar bahasa Mandarin di suatu universitas.",
        targetHanzi = "他 在 某所 大学 教 中文。",
        targetPinyin = "Tā zài mǒusuǒ dàxué jiāo Zhōngwén.",
        wordChips = listOf("在:zài", "教:jiāo", "他:Tā", "某所:mǒusuǒ", "大学:dàxué", "中文。:Zhōngwén."),
        correctAnswer = "他,在,某所,大学,教,中文。",
        illustrationRes = 0,
        audioToSpeak = "他在某所大学教中文。"
    ),

    Exercise(
        id = "u121_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam latihan ini ada beberapa huruf yang salah.",
        targetHanzi = "这个 练习 里 有 个别 错字。",
        targetPinyin = "Zhège liànxí lǐ yǒu gèbié cuòzì.",
        wordChips = listOf("个别:gèbié", "有:yǒu", "这个:Zhège", "练习:liànxí", "错字。:cuòzì.", "里:lǐ"),
        correctAnswer = "这个,练习,里,有,个别,错字。",
        audioToSpeak = "这个练习里有个别错字。"
    )
)
