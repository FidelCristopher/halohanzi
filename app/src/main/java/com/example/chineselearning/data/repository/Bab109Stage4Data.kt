package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab109Stage4Part1Exercises = listOf(
    Exercise(
        id = "u109_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她很有个性。",
        targetPinyin = "Tā hěn yǒu gèxìng.",
        targetTranslation = "Dia sangat berkepribadian.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "个性。:gèxìng.", "她:Tā", "很:hěn"),
        correctAnswer = "她,很,有,个性。",
        audioToSpeak = "她很有个性。"
    ),
    Exercise(
        id = "u109_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是历史人物。",
        targetPinyin = "Tā shì lìshǐ rénwù.",
        targetTranslation = "Dia adalah tokoh sejarah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "历史:lìshǐ", "他:Tā", "人物。:rénwù."),
        correctAnswer = "他,是,历史,人物。",
        audioToSpeak = "他是历史人物。"
    ),
    Exercise(
        id = "u109_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她很有个性。",
        targetPinyin = "Tā hěn yǒu gèxìng.",
        targetTranslation = "Dia sangat berkepribadian.",
        sentenceWithBlank = "____ 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "个性。:gèxìng.", "有:yǒu", "很:hěn"),
        correctAnswer = "她,个性。",
        audioToSpeak = "她很有个性。"
    ),
    Exercise(
        id = "u109_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是历史人物。",
        targetPinyin = "Tā shì lìshǐ rénwù.",
        targetTranslation = "Dia adalah tokoh sejarah.",
        sentenceWithBlank = "____ 是 历史 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "人物。:rénwù.", "是:shì", "历史:lìshǐ"),
        correctAnswer = "他,人物。",
        audioToSpeak = "他是历史人物。"
    ),
    Exercise(
        id = "u109_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个性",
        targetPinyin = "gèxìng",
        targetTranslation = "Kepribadian",
        correctAnswer = "Kepribadian",
        audioToSpeak = "个性",
        pictureOptions = listOf(
            PictureOption("u109_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u109_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u109_s4_p1_opt1_1", "Kepribadian", "", R.drawable.art_person_single, true),
            PictureOption("u109_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u109_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人物",
        targetPinyin = "rénwù",
        targetTranslation = "Tokoh / sosok",
        correctAnswer = "Tokoh / sosok",
        audioToSpeak = "人物",
        pictureOptions = listOf(
            PictureOption("u109_s4_p1_opt2_1", "Tokoh / sosok", "", R.drawable.art_rel_uncle, true),
            PictureOption("u109_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u109_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u109_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u109_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s4_p1_m3_1", "个性", "gèxìng", "Kepribadian"),
            MatchPairItem("u109_s4_p1_m3_2", "人物", "rénwù", "Tokoh / sosok")
        )
    ),

    Exercise(
        id = "u109_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kepribadian",
        sentenceWithBlank = "个性 (________)",
        targetHanzi = "个性",
        targetPinyin = "gèxìng",
        correctAnswer = "gexing",
        keyboardKeys = listOf("g", "e", "x", "i", "n", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "个性"
    ),

    Exercise(
        id = "u109_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tokoh / sosok",
        sentenceWithBlank = "人物 (________)",
        targetHanzi = "人物",
        targetPinyin = "rénwù",
        correctAnswer = "renwu",
        keyboardKeys = listOf("r", "e", "n", "w", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "人物"
    ),

    Exercise(
        id = "u109_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 很 有 个性。",
        targetPinyin = "Tā hěn yǒu gèxìng.",
        targetTranslation = "Dia sangat berkepribadian.",
        correctAnswer = "Dia sangat berkepribadian.",
        audioToSpeak = "她很有个性。",
        options = listOf(
            "Dia sangat berkepribadian.",
            "Ayah sangat berhati-hati dalam bekerja.",
            "Kita harus mendengarkan pendapat orang lain dengan rendah hati.",
            "Saat membuat keputusan penting harus berhati-hati."
        )
    ),

    Exercise(
        id = "u109_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 历史 人物。",
        targetPinyin = "Tā shì lìshǐ rénwù.",
        targetTranslation = "Dia adalah tokoh sejarah.",
        correctAnswer = "Dia adalah tokoh sejarah.",
        illustrationRes = 0,
        audioToSpeak = "他是历史人物。",
        options = listOf(
            "Dia adalah tokoh sejarah.",
            "Tokoh-tokoh dalam buku ini sangat menarik.",
            "Ini adalah kisah nyata.",
            "Dia pandai melukis."
        )
    ),

    Exercise(
        id = "u109_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat berkepribadian.",
        targetHanzi = "她 很 有 个性。",
        targetPinyin = "Tā hěn yǒu gèxìng.",
        wordChips = listOf("有:yǒu", "个性。:gèxìng.", "她:Tā", "很:hěn"),
        correctAnswer = "她,很,有,个性。",
        illustrationRes = 0,
        audioToSpeak = "她很有个性。"
    ),

    Exercise(
        id = "u109_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah tokoh sejarah.",
        targetHanzi = "他 是 历史 人物。",
        targetPinyin = "Tā shì lìshǐ rénwù.",
        wordChips = listOf("是:shì", "历史:lìshǐ", "他:Tā", "人物。:rénwù."),
        correctAnswer = "他,是,历史,人物。",
        audioToSpeak = "他是历史人物。"
    )
)

val bab109Stage4Part2Exercises = listOf(
    Exercise(
        id = "u109_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人物",
        targetPinyin = "rénwù",
        targetTranslation = "Tokoh / sosok",
        correctAnswer = "Tokoh / sosok",
        audioToSpeak = "人物",
        pictureOptions = listOf(
            PictureOption("u109_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u109_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u109_s4_p2_opt1_1", "Tokoh / sosok", "", R.drawable.art_rel_uncle, true),
            PictureOption("u109_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u109_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个性",
        targetPinyin = "gèxìng",
        targetTranslation = "Kepribadian",
        correctAnswer = "Kepribadian",
        audioToSpeak = "个性",
        pictureOptions = listOf(
            PictureOption("u109_s4_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u109_s4_p2_q2_pc1_opt4", "Kepribadian", "", R.drawable.art_person_single, true),
            PictureOption("u109_s4_p2_q2_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u109_s4_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u109_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s4_p2_m2_1", "个性", "gèxìng", "Kepribadian"),
            MatchPairItem("u109_s4_p2_m2_2", "人物", "rénwù", "Tokoh / sosok")
        )
    ),

    Exercise(
        id = "u109_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tokoh / sosok",
        sentenceWithBlank = "人物 (________)",
        targetHanzi = "人物",
        targetPinyin = "rénwù",
        correctAnswer = "renwu",
        keyboardKeys = listOf("r", "e", "n", "w", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "人物"
    ),

    Exercise(
        id = "u109_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个人 都 有 自己的 个性。",
        targetPinyin = "Měigèrén dōu yǒu zìjǐde gèxìng.",
        targetTranslation = "Setiap orang memiliki kepribadiannya masing-masing.",
        correctAnswer = "Setiap orang memiliki kepribadiannya masing-masing.",
        audioToSpeak = "每个人都有自己的个性。",
        options = listOf(
            "Setiap orang memiliki kepribadiannya masing-masing.",
            "Kita harus mendengarkan pendapat orang lain dengan rendah hati.",
            "Saat membuat keputusan penting harus berhati-hati.",
            "Dia sangat berkepribadian."
        )
    ),

    Exercise(
        id = "u109_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本书 里 的 人物 很 有趣。",
        targetPinyin = "Zhèběnshū lǐ de rénwù hěn yǒuqù.",
        targetTranslation = "Tokoh-tokoh dalam buku ini sangat menarik.",
        correctAnswer = "Tokoh-tokoh dalam buku ini sangat menarik.",
        illustrationRes = 0,
        audioToSpeak = "这本书里的人物很有趣。",
        options = listOf(
            "Tokoh-tokoh dalam buku ini sangat menarik.",
            "Ini adalah kisah nyata.",
            "Dia pandai melukis.",
            "Di antara kami terjalin persahabatan yang erat."
        )
    ),

    Exercise(
        id = "u109_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang memiliki kepribadiannya masing-masing.",
        targetHanzi = "每个人 都 有 自己的 个性。",
        targetPinyin = "Měigèrén dōu yǒu zìjǐde gèxìng.",
        wordChips = listOf("都:dōu", "每个人:Měigèrén", "自己的:zìjǐde", "有:yǒu", "个性。:gèxìng."),
        correctAnswer = "每个人,都,有,自己的,个性。",
        illustrationRes = 0,
        audioToSpeak = "每个人都有自己的个性。"
    ),

    Exercise(
        id = "u109_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tokoh-tokoh dalam buku ini sangat menarik.",
        targetHanzi = "这本书 里 的 人物 很 有趣。",
        targetPinyin = "Zhèběnshū lǐ de rénwù hěn yǒuqù.",
        wordChips = listOf("这本书:Zhèběnshū", "人物:rénwù", "里:lǐ", "的:de", "有趣。:yǒuqù.", "很:hěn"),
        correctAnswer = "这本书,里,的,人物,很,有趣。",
        audioToSpeak = "这本书里的人物很有趣。"
    )
)
