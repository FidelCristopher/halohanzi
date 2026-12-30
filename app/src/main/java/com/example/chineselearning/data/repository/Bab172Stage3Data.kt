package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage3Part1Exercises = listOf(
    Exercise(
        id = "u172_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请递给我。",
        targetPinyin = "Qǐng dì gěi wǒ.",
        targetTranslation = "Tolong serahkan kepada saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("给:gěi", "请:Qǐng", "我。:wǒ.", "递:dì"),
        correctAnswer = "请,递,给,我。",
        audioToSpeak = "请递给我。"
    ),
    Exercise(
        id = "u172_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我代替他去。",
        targetPinyin = "Wǒ dàitì tā qù.",
        targetTranslation = "Saya menggantikan dia pergi.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("代替:dàitì", "去。:qù.", "我:Wǒ", "他:tā"),
        correctAnswer = "我,代替,他,去。",
        audioToSpeak = "我代替他去。"
    ),
    Exercise(
        id = "u172_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请递给我。",
        targetPinyin = "Qǐng dì gěi wǒ.",
        targetTranslation = "Tolong serahkan kepada saya.",
        sentenceWithBlank = "____ 递 给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "我。:wǒ.", "给:gěi", "递:dì"),
        correctAnswer = "请,我。",
        audioToSpeak = "请递给我。"
    ),
    Exercise(
        id = "u172_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我代替他去。",
        targetPinyin = "Wǒ dàitì tā qù.",
        targetTranslation = "Saya menggantikan dia pergi.",
        sentenceWithBlank = "____ 代替 他 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "去。:qù.", "代替:dàitì", "他:tā"),
        correctAnswer = "我,去。",
        audioToSpeak = "我代替他去。"
    ),
    Exercise(
        id = "u172_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传递",
        targetPinyin = "chuándì",
        targetTranslation = "Menyampaikan / meneruskan",
        correctAnswer = "Menyampaikan / meneruskan",
        audioToSpeak = "传递",
        pictureOptions = listOf(
            PictureOption("u172_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u172_s3_p1_opt1_1", "Menyampaikan / meneruskan", "", R.drawable.art_nature_bird, true),
            PictureOption("u172_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u172_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u172_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "递",
        targetPinyin = "dì",
        targetTranslation = "Menyerahkan / mengoper",
        correctAnswer = "Menyerahkan / mengoper",
        audioToSpeak = "递",
        pictureOptions = listOf(
            PictureOption("u172_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u172_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u172_s3_p1_opt2_1", "Menyerahkan / mengoper", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u172_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u172_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代替",
        targetPinyin = "dàitì",
        targetTranslation = "Menggantikan",
        correctAnswer = "Menggantikan",
        audioToSpeak = "代替",
        pictureOptions = listOf(
            PictureOption("u172_s3_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u172_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u172_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s3_p1_q3_pc1_opt1", "Menggantikan", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u172_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s3_p1_m3_1", "传递", "chuándì", "Menyampaikan / meneruskan"),
            MatchPairItem("u172_s3_p1_m3_2", "递", "dì", "Menyerahkan / mengoper"),
            MatchPairItem("u172_s3_p1_m3_3", "代替", "dàitì", "Menggantikan")
        )
    ),

    Exercise(
        id = "u172_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyampaikan / meneruskan",
        sentenceWithBlank = "传递 (________)",
        targetHanzi = "传递",
        targetPinyin = "chuándì",
        correctAnswer = "chuandi",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "d", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "传递"
    ),

    Exercise(
        id = "u172_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyerahkan / mengoper",
        sentenceWithBlank = "递 (________)",
        targetHanzi = "递",
        targetPinyin = "dì",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "递"
    ),

    Exercise(
        id = "u172_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 递 给 我。",
        targetPinyin = "Qǐng dì gěi wǒ.",
        targetTranslation = "Tolong serahkan kepada saya.",
        correctAnswer = "Tolong serahkan kepada saya.",
        audioToSpeak = "请递给我。",
        options = listOf(
            "Tolong serahkan kepada saya.",
            "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
            "Saya menggantikan dia pergi.",
            "Senyuman dapat menyampaikan kebahagiaan dan keramahan."
        )
    ),

    Exercise(
        id = "u172_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 代替 他 去。",
        targetPinyin = "Wǒ dàitì tā qù.",
        targetTranslation = "Saya menggantikan dia pergi.",
        correctAnswer = "Saya menggantikan dia pergi.",
        illustrationRes = 0,
        audioToSpeak = "我代替他去。",
        options = listOf(
            "Saya menggantikan dia pergi.",
            "Upacara penutupannya sangat meriah.",
            "Semua orang memanggilnya guru.",
            "Kepala sekolah menyampaikan pidato pada upacara penutupan."
        )
    ),

    Exercise(
        id = "u172_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong serahkan kepada saya.",
        targetHanzi = "请 递 给 我。",
        targetPinyin = "Qǐng dì gěi wǒ.",
        wordChips = listOf("给:gěi", "请:Qǐng", "我。:wǒ.", "递:dì"),
        correctAnswer = "请,递,给,我。",
        illustrationRes = 0,
        audioToSpeak = "请递给我。"
    ),

    Exercise(
        id = "u172_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menggantikan dia pergi.",
        targetHanzi = "我 代替 他 去。",
        targetPinyin = "Wǒ dàitì tā qù.",
        wordChips = listOf("代替:dàitì", "去。:qù.", "我:Wǒ", "他:tā"),
        correctAnswer = "我,代替,他,去。",
        audioToSpeak = "我代替他去。"
    )
)

val bab172Stage3Part2Exercises = listOf(
    Exercise(
        id = "u172_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "递",
        targetPinyin = "dì",
        targetTranslation = "Menyerahkan / mengoper",
        correctAnswer = "Menyerahkan / mengoper",
        audioToSpeak = "递",
        pictureOptions = listOf(
            PictureOption("u172_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u172_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u172_s3_p2_opt1_1", "Menyerahkan / mengoper", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u172_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u172_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代替",
        targetPinyin = "dàitì",
        targetTranslation = "Menggantikan",
        correctAnswer = "Menggantikan",
        audioToSpeak = "代替",
        pictureOptions = listOf(
            PictureOption("u172_s3_p2_opt2_1", "Menggantikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u172_s3_p2_opt2_4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u172_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u172_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传递",
        targetPinyin = "chuándì",
        targetTranslation = "Menyampaikan / meneruskan",
        correctAnswer = "Menyampaikan / meneruskan",
        audioToSpeak = "传递",
        pictureOptions = listOf(
            PictureOption("u172_s3_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u172_s3_p2_q3_pc1_opt2", "Menyampaikan / meneruskan", "", R.drawable.art_nature_bird, true),
            PictureOption("u172_s3_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u172_s3_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u172_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s3_p2_m3_1", "传递", "chuándì", "Menyampaikan / meneruskan"),
            MatchPairItem("u172_s3_p2_m3_2", "递", "dì", "Menyerahkan / mengoper"),
            MatchPairItem("u172_s3_p2_m3_3", "代替", "dàitì", "Menggantikan")
        )
    ),

    Exercise(
        id = "u172_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyerahkan / mengoper",
        sentenceWithBlank = "递 (________)",
        targetHanzi = "递",
        targetPinyin = "dì",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "递"
    ),

    Exercise(
        id = "u172_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggantikan",
        sentenceWithBlank = "代替 (________)",
        targetHanzi = "代替",
        targetPinyin = "dàitì",
        correctAnswer = "daiti",
        keyboardKeys = listOf("d", "a", "i", "t", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "代替"
    ),

    Exercise(
        id = "u172_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "微笑 可以 传递 快乐 和 友好。",
        targetPinyin = "Wēixiào kěyǐ chuándì kuàilè hé yǒuhǎo.",
        targetTranslation = "Senyuman dapat menyampaikan kebahagiaan dan keramahan.",
        correctAnswer = "Senyuman dapat menyampaikan kebahagiaan dan keramahan.",
        audioToSpeak = "微笑可以传递快乐和友好。",
        options = listOf(
            "Senyuman dapat menyampaikan kebahagiaan dan keramahan.",
            "Tolong serahkan kepada saya.",
            "Saya menggantikan dia pergi.",
            "Tolong serahkan buku itu kepada guru."
        )
    ),

    Exercise(
        id = "u172_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 那本书 递 给 老师。",
        targetPinyin = "Qǐng bǎ nàběnshū dì gěi lǎoshī.",
        targetTranslation = "Tolong serahkan buku itu kepada guru.",
        correctAnswer = "Tolong serahkan buku itu kepada guru.",
        illustrationRes = 0,
        audioToSpeak = "请把那本书递给老师。",
        options = listOf(
            "Tolong serahkan buku itu kepada guru.",
            "Semua orang memanggilnya guru.",
            "Kepala sekolah menyampaikan pidato pada upacara penutupan.",
            "Pidatonya sederhana sekaligus jelas."
        )
    ),

    Exercise(
        id = "u172_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Senyuman dapat menyampaikan kebahagiaan dan keramahan.",
        targetHanzi = "微笑 可以 传递 快乐 和 友好。",
        targetPinyin = "Wēixiào kěyǐ chuándì kuàilè hé yǒuhǎo.",
        wordChips = listOf("和:hé", "友好。:yǒuhǎo.", "传递:chuándì", "微笑:Wēixiào", "快乐:kuàilè", "可以:kěyǐ"),
        correctAnswer = "微笑,可以,传递,快乐,和,友好。",
        illustrationRes = 0,
        audioToSpeak = "微笑可以传递快乐和友好。"
    ),

    Exercise(
        id = "u172_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong serahkan buku itu kepada guru.",
        targetHanzi = "请 把 那本书 递 给 老师。",
        targetPinyin = "Qǐng bǎ nàběnshū dì gěi lǎoshī.",
        wordChips = listOf("递:dì", "那本书:nàběnshū", "给:gěi", "把:bǎ", "老师。:lǎoshī.", "请:Qǐng"),
        correctAnswer = "请,把,那本书,递,给,老师。",
        audioToSpeak = "请把那本书递给老师。"
    )
)
