package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage2Part1Exercises = listOf(
    Exercise(
        id = "u61_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你学什么专业？",
        targetPinyin = "Nǐ xué shénme zhuānyè?",
        targetTranslation = "Kamu belajar jurusan apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学:xué", "什么:shénme", "你:Nǐ", "专业？:zhuānyè?"),
        correctAnswer = "你,学,什么,专业？",
        audioToSpeak = "你学什么专业？"
    ),
    Exercise(
        id = "u61_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是我们院长。",
        targetPinyin = "Tā shì wǒmen yuànzhǎng.",
        targetTranslation = "Dia adalah dekan kami.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "他:Tā", "是:shì", "院长。:yuànzhǎng."),
        correctAnswer = "他,是,我们,院长。",
        audioToSpeak = "他是我们院长。"
    ),
    Exercise(
        id = "u61_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你学什么专业？",
        targetPinyin = "Nǐ xué shénme zhuānyè?",
        targetTranslation = "Kamu belajar jurusan apa?",
        sentenceWithBlank = "____ 学 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "专业？:zhuānyè?", "学:xué", "什么:shénme"),
        correctAnswer = "你,专业？",
        audioToSpeak = "你学什么专业？"
    ),
    Exercise(
        id = "u61_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是我们院长。",
        targetPinyin = "Tā shì wǒmen yuànzhǎng.",
        targetTranslation = "Dia adalah dekan kami.",
        sentenceWithBlank = "____ 是 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "院长。:yuànzhǎng.", "我们:wǒmen", "是:shì"),
        correctAnswer = "他,院长。",
        audioToSpeak = "他是我们院长。"
    ),
    Exercise(
        id = "u61_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学院",
        targetPinyin = "xuéyuàn",
        targetTranslation = "Fakultas / akademi",
        correctAnswer = "Fakultas / akademi",
        audioToSpeak = "学院",
        pictureOptions = listOf(
            PictureOption("u61_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u61_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u61_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u61_s2_p1_opt1_1", "Fakultas / akademi", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u61_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专业",
        targetPinyin = "zhuānyè",
        targetTranslation = "Jurusan / profesional",
        correctAnswer = "Jurusan / profesional",
        audioToSpeak = "专业",
        pictureOptions = listOf(
            PictureOption("u61_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u61_s2_p1_opt2_1", "Jurusan / profesional", "", R.drawable.art_edu_school, true),
            PictureOption("u61_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u61_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u61_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "院长",
        targetPinyin = "yuànzhǎng",
        targetTranslation = "Dekan",
        correctAnswer = "Dekan",
        audioToSpeak = "院长",
        pictureOptions = listOf(
            PictureOption("u61_s2_p1_q3_pc1_opt4", "Dekan", "", R.drawable.art_body_height, true),
            PictureOption("u61_s2_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u61_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u61_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u61_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s2_p1_m3_1", "学院", "xuéyuàn", "Fakultas / akademi"),
            MatchPairItem("u61_s2_p1_m3_2", "专业", "zhuānyè", "Jurusan / profesional"),
            MatchPairItem("u61_s2_p1_m3_3", "院长", "yuànzhǎng", "Dekan")
        )
    ),

    Exercise(
        id = "u61_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Fakultas / akademi",
        sentenceWithBlank = "学院 (________)",
        targetHanzi = "学院",
        targetPinyin = "xuéyuàn",
        correctAnswer = "xueyuan",
        keyboardKeys = listOf("x", "u", "e", "y", "a", "n", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "学院"
    ),

    Exercise(
        id = "u61_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jurusan / profesional",
        sentenceWithBlank = "专业 (________)",
        targetHanzi = "专业",
        targetPinyin = "zhuānyè",
        correctAnswer = "zhuanye",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "y", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "专业"
    ),

    Exercise(
        id = "u61_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 学 什么 专业？",
        targetPinyin = "Nǐ xué shénme zhuānyè?",
        targetTranslation = "Kamu belajar jurusan apa?",
        correctAnswer = "Kamu belajar jurusan apa?",
        audioToSpeak = "你学什么专业？",
        options = listOf(
            "Kamu belajar jurusan apa?",
            "Saya belajar bahasa Mandarin di fakultas bahasa.",
            "Dia sangat menyukai jurusannya sendiri.",
            "Profesor Li sangat terkenal."
        )
    ),

    Exercise(
        id = "u61_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 我们 院长。",
        targetPinyin = "Tā shì wǒmen yuànzhǎng.",
        targetTranslation = "Dia adalah dekan kami.",
        correctAnswer = "Dia adalah dekan kami.",
        illustrationRes = 0,
        audioToSpeak = "他是我们院长。",
        options = listOf(
            "Dia adalah dekan kami.",
            "Di dalam ruang kelas sangat tenang.",
            "Hubungan guru dan murid di sekolah sangat baik.",
            "Profesor mengajar dengan sangat baik di kelas."
        )
    ),

    Exercise(
        id = "u61_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu belajar jurusan apa?",
        targetHanzi = "你 学 什么 专业？",
        targetPinyin = "Nǐ xué shénme zhuānyè?",
        wordChips = listOf("学:xué", "什么:shénme", "你:Nǐ", "专业？:zhuānyè?"),
        correctAnswer = "你,学,什么,专业？",
        illustrationRes = 0,
        audioToSpeak = "你学什么专业？"
    ),

    Exercise(
        id = "u61_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah dekan kami.",
        targetHanzi = "他 是 我们 院长。",
        targetPinyin = "Tā shì wǒmen yuànzhǎng.",
        wordChips = listOf("我们:wǒmen", "他:Tā", "是:shì", "院长。:yuànzhǎng."),
        correctAnswer = "他,是,我们,院长。",
        audioToSpeak = "他是我们院长。"
    )
)

val bab61Stage2Part2Exercises = listOf(
    Exercise(
        id = "u61_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专业",
        targetPinyin = "zhuānyè",
        targetTranslation = "Jurusan / profesional",
        correctAnswer = "Jurusan / profesional",
        audioToSpeak = "专业",
        pictureOptions = listOf(
            PictureOption("u61_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u61_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u61_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u61_s2_p2_opt1_1", "Jurusan / profesional", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u61_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "院长",
        targetPinyin = "yuànzhǎng",
        targetTranslation = "Dekan",
        correctAnswer = "Dekan",
        audioToSpeak = "院长",
        pictureOptions = listOf(
            PictureOption("u61_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u61_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u61_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u61_s2_p2_opt2_1", "Dekan", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u61_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学院",
        targetPinyin = "xuéyuàn",
        targetTranslation = "Fakultas / akademi",
        correctAnswer = "Fakultas / akademi",
        audioToSpeak = "学院",
        pictureOptions = listOf(
            PictureOption("u61_s2_p2_q3_pc1_opt1", "Fakultas / akademi", "", R.drawable.art_edu_school, true),
            PictureOption("u61_s2_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u61_s2_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u61_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u61_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s2_p2_m3_1", "学院", "xuéyuàn", "Fakultas / akademi"),
            MatchPairItem("u61_s2_p2_m3_2", "专业", "zhuānyè", "Jurusan / profesional"),
            MatchPairItem("u61_s2_p2_m3_3", "院长", "yuànzhǎng", "Dekan")
        )
    ),

    Exercise(
        id = "u61_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jurusan / profesional",
        sentenceWithBlank = "专业 (________)",
        targetHanzi = "专业",
        targetPinyin = "zhuānyè",
        correctAnswer = "zhuanye",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "y", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "专业"
    ),

    Exercise(
        id = "u61_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dekan",
        sentenceWithBlank = "院长 (________)",
        targetHanzi = "院长",
        targetPinyin = "yuànzhǎng",
        correctAnswer = "yuanzhang",
        keyboardKeys = listOf("y", "u", "a", "n", "z", "h", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "院长"
    ),

    Exercise(
        id = "u61_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 语言 学院 学习 汉语。",
        targetPinyin = "Wǒ zài yǔyán xuéyuàn xuéxí Hànyǔ.",
        targetTranslation = "Saya belajar bahasa Mandarin di fakultas bahasa.",
        correctAnswer = "Saya belajar bahasa Mandarin di fakultas bahasa.",
        audioToSpeak = "我在语言学院学习汉语。",
        options = listOf(
            "Saya belajar bahasa Mandarin di fakultas bahasa.",
            "Dia sangat menyukai jurusannya sendiri.",
            "Profesor Li sangat terkenal.",
            "Di dalam ruang kelas sangat tenang."
        )
    ),

    Exercise(
        id = "u61_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 非常 喜欢 自己 的 专业。",
        targetPinyin = "Tā fēicháng xǐhuan zìjǐ de zhuānyè.",
        targetTranslation = "Dia sangat menyukai jurusannya sendiri.",
        correctAnswer = "Dia sangat menyukai jurusannya sendiri.",
        illustrationRes = 0,
        audioToSpeak = "她非常喜欢自己的专业。",
        options = listOf(
            "Dia sangat menyukai jurusannya sendiri.",
            "Hubungan guru dan murid di sekolah sangat baik.",
            "Profesor mengajar dengan sangat baik di kelas.",
            "Pendidikan sangat penting."
        )
    ),

    Exercise(
        id = "u61_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya belajar bahasa Mandarin di fakultas bahasa.",
        targetHanzi = "我 在 语言 学院 学习 汉语。",
        targetPinyin = "Wǒ zài yǔyán xuéyuàn xuéxí Hànyǔ.",
        wordChips = listOf("我:Wǒ", "汉语。:Hànyǔ.", "语言:yǔyán", "在:zài", "学习:xuéxí", "学院:xuéyuàn"),
        correctAnswer = "我,在,语言,学院,学习,汉语。",
        illustrationRes = 0,
        audioToSpeak = "我在语言学院学习汉语。"
    ),

    Exercise(
        id = "u61_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat menyukai jurusannya sendiri.",
        targetHanzi = "她 非常 喜欢 自己 的 专业。",
        targetPinyin = "Tā fēicháng xǐhuan zìjǐ de zhuānyè.",
        wordChips = listOf("专业。:zhuānyè.", "非常:fēicháng", "喜欢:xǐhuan", "自己:zìjǐ", "她:Tā", "的:de"),
        correctAnswer = "她,非常,喜欢,自己,的,专业。",
        audioToSpeak = "她非常喜欢自己的专业。"
    )
)
