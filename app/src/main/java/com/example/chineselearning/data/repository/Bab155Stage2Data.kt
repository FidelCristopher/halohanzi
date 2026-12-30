package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage2Part1Exercises = listOf(
    Exercise(
        id = "u155_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我掌握了这个方法。",
        targetPinyin = "Wǒ zhǎngwò le zhège fāngfǎ.",
        targetTranslation = "Saya sudah menguasai metode ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "掌握:zhǎngwò", "我:Wǒ", "这个:zhège", "方法。:fāngfǎ."),
        correctAnswer = "我,掌握,了,这个,方法。",
        audioToSpeak = "我掌握了这个方法。"
    ),
    Exercise(
        id = "u155_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下周有员工培训。",
        targetPinyin = "Xiàzhōu yǒu yuángōng péixùn.",
        targetTranslation = "Minggu depan ada pelatihan karyawan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("员工:yuángōng", "下周:Xiàzhōu", "培训。:péixùn.", "有:yǒu"),
        correctAnswer = "下周,有,员工,培训。",
        audioToSpeak = "下周有员工培训。"
    ),
    Exercise(
        id = "u155_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我掌握了这个方法。",
        targetPinyin = "Wǒ zhǎngwò le zhège fāngfǎ.",
        targetTranslation = "Saya sudah menguasai metode ini.",
        sentenceWithBlank = "____ 掌握 了 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "方法。:fāngfǎ.", "了:le", "掌握:zhǎngwò"),
        correctAnswer = "我,方法。",
        audioToSpeak = "我掌握了这个方法。"
    ),
    Exercise(
        id = "u155_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下周有员工培训。",
        targetPinyin = "Xiàzhōu yǒu yuángōng péixùn.",
        targetTranslation = "Minggu depan ada pelatihan karyawan.",
        sentenceWithBlank = "____ 有 员工 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下周:Xiàzhōu", "培训。:péixùn.", "员工:yuángōng", "有:yǒu"),
        correctAnswer = "下周,培训。",
        audioToSpeak = "下周有员工培训。"
    ),
    Exercise(
        id = "u155_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掌握",
        targetPinyin = "zhǎngwò",
        targetTranslation = "Menguasai",
        correctAnswer = "Menguasai",
        audioToSpeak = "掌握",
        pictureOptions = listOf(
            PictureOption("u155_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u155_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u155_s2_p1_opt1_1", "Menguasai", "", R.drawable.art_digi_internet, true),
            PictureOption("u155_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u155_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本领",
        targetPinyin = "běnlǐng",
        targetTranslation = "Keterampilan / kemampuan",
        correctAnswer = "Keterampilan / kemampuan",
        audioToSpeak = "本领",
        pictureOptions = listOf(
            PictureOption("u155_s2_p1_opt2_1", "Keterampilan / kemampuan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u155_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u155_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u155_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u155_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "培训",
        targetPinyin = "péixùn",
        targetTranslation = "Pelatihan / melatih",
        correctAnswer = "Pelatihan / melatih",
        audioToSpeak = "培训",
        pictureOptions = listOf(
            PictureOption("u155_s2_p1_q3_pc1_opt2", "Pelatihan / melatih", "", R.drawable.art_person_guru, true),
            PictureOption("u155_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u155_s2_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u155_s2_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u155_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s2_p1_m3_1", "掌握", "zhǎngwò", "Menguasai"),
            MatchPairItem("u155_s2_p1_m3_2", "本领", "běnlǐng", "Keterampilan / kemampuan"),
            MatchPairItem("u155_s2_p1_m3_3", "培训", "péixùn", "Pelatihan / melatih")
        )
    ),

    Exercise(
        id = "u155_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menguasai",
        sentenceWithBlank = "掌握 (________)",
        targetHanzi = "掌握",
        targetPinyin = "zhǎngwò",
        correctAnswer = "zhangwo",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "w", "o", "e", "i", "u", "s", "t"),
        audioToSpeak = "掌握"
    ),

    Exercise(
        id = "u155_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keterampilan / kemampuan",
        sentenceWithBlank = "本领 (________)",
        targetHanzi = "本领",
        targetPinyin = "běnlǐng",
        correctAnswer = "benling",
        keyboardKeys = listOf("b", "e", "n", "l", "i", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "本领"
    ),

    Exercise(
        id = "u155_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 掌握 了 这个 方法。",
        targetPinyin = "Wǒ zhǎngwò le zhège fāngfǎ.",
        targetTranslation = "Saya sudah menguasai metode ini.",
        correctAnswer = "Saya sudah menguasai metode ini.",
        audioToSpeak = "我掌握了这个方法。",
        options = listOf(
            "Saya sudah menguasai metode ini.",
            "Anak muda harus banyak belajar keterampilan.",
            "Melalui pelatihan, saya menguasai keahlian baru.",
            "Saya pernah pergi ke Shanghai."
        )
    ),

    Exercise(
        id = "u155_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下周 有 员工 培训。",
        targetPinyin = "Xiàzhōu yǒu yuángōng péixùn.",
        targetTranslation = "Minggu depan ada pelatihan karyawan.",
        correctAnswer = "Minggu depan ada pelatihan karyawan.",
        illustrationRes = 0,
        audioToSpeak = "下周有员工培训。",
        options = listOf(
            "Minggu depan ada pelatihan karyawan.",
            "Dia selalu konsisten berolahraga.",
            "Saya ingin merasakan kehidupan lokal sebentar.",
            "Sesulit apa pun, dia tidak pernah menyerah."
        )
    ),

    Exercise(
        id = "u155_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah menguasai metode ini.",
        targetHanzi = "我 掌握 了 这个 方法。",
        targetPinyin = "Wǒ zhǎngwò le zhège fāngfǎ.",
        wordChips = listOf("了:le", "掌握:zhǎngwò", "我:Wǒ", "这个:zhège", "方法。:fāngfǎ."),
        correctAnswer = "我,掌握,了,这个,方法。",
        illustrationRes = 0,
        audioToSpeak = "我掌握了这个方法。"
    ),

    Exercise(
        id = "u155_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minggu depan ada pelatihan karyawan.",
        targetHanzi = "下周 有 员工 培训。",
        targetPinyin = "Xiàzhōu yǒu yuángōng péixùn.",
        wordChips = listOf("员工:yuángōng", "下周:Xiàzhōu", "培训。:péixùn.", "有:yǒu"),
        correctAnswer = "下周,有,员工,培训。",
        audioToSpeak = "下周有员工培训。"
    )
)

val bab155Stage2Part2Exercises = listOf(
    Exercise(
        id = "u155_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本领",
        targetPinyin = "běnlǐng",
        targetTranslation = "Keterampilan / kemampuan",
        correctAnswer = "Keterampilan / kemampuan",
        audioToSpeak = "本领",
        pictureOptions = listOf(
            PictureOption("u155_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u155_s2_p2_opt1_1", "Keterampilan / kemampuan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u155_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u155_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u155_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "培训",
        targetPinyin = "péixùn",
        targetTranslation = "Pelatihan / melatih",
        correctAnswer = "Pelatihan / melatih",
        audioToSpeak = "培训",
        pictureOptions = listOf(
            PictureOption("u155_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u155_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u155_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u155_s2_p2_opt2_1", "Pelatihan / melatih", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u155_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掌握",
        targetPinyin = "zhǎngwò",
        targetTranslation = "Menguasai",
        correctAnswer = "Menguasai",
        audioToSpeak = "掌握",
        pictureOptions = listOf(
            PictureOption("u155_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u155_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u155_s2_p2_q3_pc1_opt1", "Menguasai", "", R.drawable.art_digi_internet, true),
            PictureOption("u155_s2_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u155_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s2_p2_m3_1", "掌握", "zhǎngwò", "Menguasai"),
            MatchPairItem("u155_s2_p2_m3_2", "本领", "běnlǐng", "Keterampilan / kemampuan"),
            MatchPairItem("u155_s2_p2_m3_3", "培训", "péixùn", "Pelatihan / melatih")
        )
    ),

    Exercise(
        id = "u155_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keterampilan / kemampuan",
        sentenceWithBlank = "本领 (________)",
        targetHanzi = "本领",
        targetPinyin = "běnlǐng",
        correctAnswer = "benling",
        keyboardKeys = listOf("b", "e", "n", "l", "i", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "本领"
    ),

    Exercise(
        id = "u155_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pelatihan / melatih",
        sentenceWithBlank = "培训 (________)",
        targetHanzi = "培训",
        targetPinyin = "péixùn",
        correctAnswer = "peixun",
        keyboardKeys = listOf("p", "e", "i", "x", "u", "n", "a", "o", "g", "h", "s", "t"),
        audioToSpeak = "培训"
    ),

    Exercise(
        id = "u155_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻人 要 多 学 一点 本领。",
        targetPinyin = "Niánqīngrén yào duō xué yìdiǎn běnlǐng.",
        targetTranslation = "Anak muda harus banyak belajar keterampilan.",
        correctAnswer = "Anak muda harus banyak belajar keterampilan.",
        audioToSpeak = "年轻人要多学一点本领。",
        options = listOf(
            "Anak muda harus banyak belajar keterampilan.",
            "Melalui pelatihan, saya menguasai keahlian baru.",
            "Saya pernah pergi ke Shanghai.",
            "Dia selalu konsisten berolahraga."
        )
    ),

    Exercise(
        id = "u155_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "通过 培训， 我 掌握了 新 技能。",
        targetPinyin = "Tōngguò péixùn, wǒ zhǎngwòle xīn jìnéng.",
        targetTranslation = "Melalui pelatihan, saya menguasai keahlian baru.",
        correctAnswer = "Melalui pelatihan, saya menguasai keahlian baru.",
        illustrationRes = 0,
        audioToSpeak = "通过培训，我掌握了新技能。",
        options = listOf(
            "Melalui pelatihan, saya menguasai keahlian baru.",
            "Saya ingin merasakan kehidupan lokal sebentar.",
            "Sesulit apa pun, dia tidak pernah menyerah.",
            "Semua orang bertepuk tangan meriah."
        )
    ),

    Exercise(
        id = "u155_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak muda harus banyak belajar keterampilan.",
        targetHanzi = "年轻人 要 多 学 一点 本领。",
        targetPinyin = "Niánqīngrén yào duō xué yìdiǎn běnlǐng.",
        wordChips = listOf("年轻人:Niánqīngrén", "本领。:běnlǐng.", "多:duō", "一点:yìdiǎn", "要:yào", "学:xué"),
        correctAnswer = "年轻人,要,多,学,一点,本领。",
        illustrationRes = 0,
        audioToSpeak = "年轻人要多学一点本领。"
    ),

    Exercise(
        id = "u155_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melalui pelatihan, saya menguasai keahlian baru.",
        targetHanzi = "通过 培训， 我 掌握了 新 技能。",
        targetPinyin = "Tōngguò péixùn, wǒ zhǎngwòle xīn jìnéng.",
        wordChips = listOf("通过:Tōngguò", "技能。:jìnéng.", "培训，:péixùn,", "掌握了:zhǎngwòle", "我:wǒ", "新:xīn"),
        correctAnswer = "通过,培训，,我,掌握了,新,技能。",
        audioToSpeak = "通过培训，我掌握了新技能。"
    )
)
