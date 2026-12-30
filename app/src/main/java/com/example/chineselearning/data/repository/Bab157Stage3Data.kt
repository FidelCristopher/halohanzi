package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage3Part1Exercises = listOf(
    Exercise(
        id = "u157_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们团队很优秀。",
        targetPinyin = "Wǒmen tuánduì hěn yōuxiù.",
        targetTranslation = "Tim kami sangat unggul.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "我们:Wǒmen", "团队:tuánduì", "优秀。:yōuxiù."),
        correctAnswer = "我们,团队,很,优秀。",
        audioToSpeak = "我们团队很优秀。"
    ),
    Exercise(
        id = "u157_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起合作吧。",
        targetPinyin = "Wǒmen yìqǐ hézuò ba.",
        targetTranslation = "Mari kita bekerja sama.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "合作:hézuò", "一起:yìqǐ", "吧。:ba."),
        correctAnswer = "我们,一起,合作,吧。",
        audioToSpeak = "我们一起合作吧。"
    ),
    Exercise(
        id = "u157_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们团队很优秀。",
        targetPinyin = "Wǒmen tuánduì hěn yōuxiù.",
        targetTranslation = "Tim kami sangat unggul.",
        sentenceWithBlank = "____ 团队 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "优秀。:yōuxiù.", "很:hěn", "团队:tuánduì"),
        correctAnswer = "我们,优秀。",
        audioToSpeak = "我们团队很优秀。"
    ),
    Exercise(
        id = "u157_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起合作吧。",
        targetPinyin = "Wǒmen yìqǐ hézuò ba.",
        targetTranslation = "Mari kita bekerja sama.",
        sentenceWithBlank = "____ 一起 合作 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吧。:ba.", "合作:hézuò", "一起:yìqǐ"),
        correctAnswer = "我们,吧。",
        audioToSpeak = "我们一起合作吧。"
    ),
    Exercise(
        id = "u157_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团队",
        targetPinyin = "tuánduì",
        targetTranslation = "Tim",
        correctAnswer = "Tim",
        audioToSpeak = "团队",
        pictureOptions = listOf(
            PictureOption("u157_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u157_s3_p1_opt1_1", "Tim", "", R.drawable.art_two_friends, true),
            PictureOption("u157_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u157_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u157_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合作",
        targetPinyin = "hézuò",
        targetTranslation = "Bekerja sama",
        correctAnswer = "Bekerja sama",
        audioToSpeak = "合作",
        pictureOptions = listOf(
            PictureOption("u157_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u157_s3_p1_opt2_1", "Bekerja sama", "", R.drawable.art_work_office, true),
            PictureOption("u157_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u157_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u157_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配合",
        targetPinyin = "pèihé",
        targetTranslation = "Berkoordinasi",
        correctAnswer = "Berkoordinasi",
        audioToSpeak = "配合",
        pictureOptions = listOf(
            PictureOption("u157_s3_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u157_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u157_s3_p1_q3_pc1_opt2", "Berkoordinasi", "", R.drawable.art_food_rice, true),
            PictureOption("u157_s3_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u157_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s3_p1_m3_1", "团队", "tuánduì", "Tim"),
            MatchPairItem("u157_s3_p1_m3_2", "合作", "hézuò", "Bekerja sama"),
            MatchPairItem("u157_s3_p1_m3_3", "配合", "pèihé", "Berkoordinasi")
        )
    ),

    Exercise(
        id = "u157_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tim",
        sentenceWithBlank = "团队 (________)",
        targetHanzi = "团队",
        targetPinyin = "tuánduì",
        correctAnswer = "tuandui",
        keyboardKeys = listOf("t", "u", "a", "n", "d", "i", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "团队"
    ),

    Exercise(
        id = "u157_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bekerja sama",
        sentenceWithBlank = "合作 (________)",
        targetHanzi = "合作",
        targetPinyin = "hézuò",
        correctAnswer = "hezuo",
        keyboardKeys = listOf("h", "e", "z", "u", "o", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "合作"
    ),

    Exercise(
        id = "u157_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 团队 很 优秀。",
        targetPinyin = "Wǒmen tuánduì hěn yōuxiù.",
        targetTranslation = "Tim kami sangat unggul.",
        correctAnswer = "Tim kami sangat unggul.",
        audioToSpeak = "我们团队很优秀。",
        options = listOf(
            "Tim kami sangat unggul.",
            "Setelah rapat selesai semuanya berfoto bersama.",
            "Mari kita bekerja sama.",
            "Terima kasih atas dukungan dan koordinasi semuanya."
        )
    ),

    Exercise(
        id = "u157_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 一起 合作 吧。",
        targetPinyin = "Wǒmen yìqǐ hézuò ba.",
        targetTranslation = "Mari kita bekerja sama.",
        correctAnswer = "Mari kita bekerja sama.",
        illustrationRes = 0,
        audioToSpeak = "我们一起合作吧。",
        options = listOf(
            "Mari kita bekerja sama.",
            "Tolong tutup bukunya.",
            "Kombinasi ini sangat bagus dilihat.",
            "Kita harus menggabungkan belajar dan bekerja."
        )
    ),

    Exercise(
        id = "u157_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami sangat unggul.",
        targetHanzi = "我们 团队 很 优秀。",
        targetPinyin = "Wǒmen tuánduì hěn yōuxiù.",
        wordChips = listOf("很:hěn", "我们:Wǒmen", "团队:tuánduì", "优秀。:yōuxiù."),
        correctAnswer = "我们,团队,很,优秀。",
        illustrationRes = 0,
        audioToSpeak = "我们团队很优秀。"
    ),

    Exercise(
        id = "u157_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita bekerja sama.",
        targetHanzi = "我们 一起 合作 吧。",
        targetPinyin = "Wǒmen yìqǐ hézuò ba.",
        wordChips = listOf("我们:Wǒmen", "合作:hézuò", "一起:yìqǐ", "吧。:ba."),
        correctAnswer = "我们,一起,合作,吧。",
        audioToSpeak = "我们一起合作吧。"
    )
)

val bab157Stage3Part2Exercises = listOf(
    Exercise(
        id = "u157_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合作",
        targetPinyin = "hézuò",
        targetTranslation = "Bekerja sama",
        correctAnswer = "Bekerja sama",
        audioToSpeak = "合作",
        pictureOptions = listOf(
            PictureOption("u157_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u157_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u157_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u157_s3_p2_opt1_1", "Bekerja sama", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u157_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配合",
        targetPinyin = "pèihé",
        targetTranslation = "Berkoordinasi",
        correctAnswer = "Berkoordinasi",
        audioToSpeak = "配合",
        pictureOptions = listOf(
            PictureOption("u157_s3_p2_opt2_1", "Berkoordinasi", "", R.drawable.art_food_rice, true),
            PictureOption("u157_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u157_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u157_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u157_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团队",
        targetPinyin = "tuánduì",
        targetTranslation = "Tim",
        correctAnswer = "Tim",
        audioToSpeak = "团队",
        pictureOptions = listOf(
            PictureOption("u157_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u157_s3_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u157_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u157_s3_p2_q3_pc1_opt2", "Tim", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u157_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s3_p2_m3_1", "团队", "tuánduì", "Tim"),
            MatchPairItem("u157_s3_p2_m3_2", "合作", "hézuò", "Bekerja sama"),
            MatchPairItem("u157_s3_p2_m3_3", "配合", "pèihé", "Berkoordinasi")
        )
    ),

    Exercise(
        id = "u157_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bekerja sama",
        sentenceWithBlank = "合作 (________)",
        targetHanzi = "合作",
        targetPinyin = "hézuò",
        correctAnswer = "hezuo",
        keyboardKeys = listOf("h", "e", "z", "u", "o", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "合作"
    ),

    Exercise(
        id = "u157_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkoordinasi",
        sentenceWithBlank = "配合 (________)",
        targetHanzi = "配合",
        targetPinyin = "pèihé",
        correctAnswer = "peihe",
        keyboardKeys = listOf("p", "e", "i", "h", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "配合"
    ),

    Exercise(
        id = "u157_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 大家 的 支持 和 配合。",
        targetPinyin = "Xièxie dàjiā de zhīchí hé pèihé.",
        targetTranslation = "Terima kasih atas dukungan dan koordinasi semuanya.",
        correctAnswer = "Terima kasih atas dukungan dan koordinasi semuanya.",
        audioToSpeak = "谢谢大家的支持和配合。",
        options = listOf(
            "Terima kasih atas dukungan dan koordinasi semuanya.",
            "Tim kami sangat unggul.",
            "Mari kita bekerja sama.",
            "Tim ini bekerja sama dengan sangat baik."
        )
    ),

    Exercise(
        id = "u157_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 团队 合作 得 很 好。",
        targetPinyin = "Zhège tuánduì hézuò de hěn hǎo.",
        targetTranslation = "Tim ini bekerja sama dengan sangat baik.",
        correctAnswer = "Tim ini bekerja sama dengan sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "这个团队合作得很好。",
        options = listOf(
            "Tim ini bekerja sama dengan sangat baik.",
            "Kombinasi ini sangat bagus dilihat.",
            "Kita harus menggabungkan belajar dan bekerja.",
            "Kombinasi dua warna ini sangat indah."
        )
    ),

    Exercise(
        id = "u157_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih atas dukungan dan koordinasi semuanya.",
        targetHanzi = "谢谢 大家 的 支持 和 配合。",
        targetPinyin = "Xièxie dàjiā de zhīchí hé pèihé.",
        wordChips = listOf("的:de", "支持:zhīchí", "大家:dàjiā", "配合。:pèihé.", "和:hé", "谢谢:Xièxie"),
        correctAnswer = "谢谢,大家,的,支持,和,配合。",
        illustrationRes = 0,
        audioToSpeak = "谢谢大家的支持和配合。"
    ),

    Exercise(
        id = "u157_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim ini bekerja sama dengan sangat baik.",
        targetHanzi = "这个 团队 合作 得 很 好。",
        targetPinyin = "Zhège tuánduì hézuò de hěn hǎo.",
        wordChips = listOf("很:hěn", "这个:Zhège", "合作:hézuò", "团队:tuánduì", "好。:hǎo.", "得:de"),
        correctAnswer = "这个,团队,合作,得,很,好。",
        audioToSpeak = "这个团队合作得很好。"
    )
)
