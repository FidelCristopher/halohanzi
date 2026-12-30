package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage1Part1Exercises = listOf(
    Exercise(
        id = "u89_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的家庭很幸福。",
        targetPinyin = "Wǒ de jiātíng hěn xìngfú.",
        targetTranslation = "Keluarga saya sangat bahagia.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "幸福。:xìngfú.", "家庭:jiātíng", "很:hěn", "我:Wǒ"),
        correctAnswer = "我,的,家庭,很,幸福。",
        audioToSpeak = "我的家庭很幸福。"
    ),
    Exercise(
        id = "u89_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春节我回老家。",
        targetPinyin = "Chūnjié wǒ huí lǎojiā.",
        targetTranslation = "Saat Imlek saya pulang ke kampung halaman.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("回:huí", "春节:Chūnjié", "我:wǒ", "老家。:lǎojiā."),
        correctAnswer = "春节,我,回,老家。",
        audioToSpeak = "春节我回老家。"
    ),
    Exercise(
        id = "u89_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的家庭很幸福。",
        targetPinyin = "Wǒ de jiātíng hěn xìngfú.",
        targetTranslation = "Keluarga saya sangat bahagia.",
        sentenceWithBlank = "____ 的 家庭 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "幸福。:xìngfú.", "的:de", "家庭:jiātíng"),
        correctAnswer = "我,幸福。",
        audioToSpeak = "我的家庭很幸福。"
    ),
    Exercise(
        id = "u89_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春节我回老家。",
        targetPinyin = "Chūnjié wǒ huí lǎojiā.",
        targetTranslation = "Saat Imlek saya pulang ke kampung halaman.",
        sentenceWithBlank = "____ 我 回 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春节:Chūnjié", "老家。:lǎojiā.", "回:huí", "我:wǒ"),
        correctAnswer = "春节,老家。",
        audioToSpeak = "春节我回老家。"
    ),
    Exercise(
        id = "u89_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家庭",
        targetPinyin = "jiātíng",
        targetTranslation = "Keluarga",
        correctAnswer = "Keluarga",
        audioToSpeak = "家庭",
        pictureOptions = listOf(
            PictureOption("u89_s1_p1_opt1_1", "Keluarga", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u89_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u89_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u89_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老家",
        targetPinyin = "lǎojiā",
        targetTranslation = "Kampung halaman",
        correctAnswer = "Kampung halaman",
        audioToSpeak = "老家",
        pictureOptions = listOf(
            PictureOption("u89_s1_p1_opt2_1", "Kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u89_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u89_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u89_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家具",
        targetPinyin = "jiājù",
        targetTranslation = "Perabot / mebel",
        correctAnswer = "Perabot / mebel",
        audioToSpeak = "家具",
        pictureOptions = listOf(
            PictureOption("u89_s1_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u89_s1_p1_q3_pc1_opt2", "Perabot / mebel", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u89_s1_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u89_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s1_p1_m3_1", "家庭", "jiātíng", "Keluarga"),
            MatchPairItem("u89_s1_p1_m3_2", "老家", "lǎojiā", "Kampung halaman"),
            MatchPairItem("u89_s1_p1_m3_3", "家具", "jiājù", "Perabot / mebel")
        )
    ),

    Exercise(
        id = "u89_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keluarga",
        sentenceWithBlank = "家庭 (________)",
        targetHanzi = "家庭",
        targetPinyin = "jiātíng",
        correctAnswer = "jiating",
        keyboardKeys = listOf("j", "i", "a", "t", "n", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "家庭"
    ),

    Exercise(
        id = "u89_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kampung halaman",
        sentenceWithBlank = "老家 (________)",
        targetHanzi = "老家",
        targetPinyin = "lǎojiā",
        correctAnswer = "laojia",
        keyboardKeys = listOf("l", "a", "o", "j", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "老家"
    ),

    Exercise(
        id = "u89_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 家庭 很 幸福。",
        targetPinyin = "Wǒ de jiātíng hěn xìngfú.",
        targetTranslation = "Keluarga saya sangat bahagia.",
        correctAnswer = "Keluarga saya sangat bahagia.",
        audioToSpeak = "我的家庭很幸福。",
        options = listOf(
            "Keluarga saya sangat bahagia.",
            "Di dinding ada sebuah cermin.",
            "Handuk ini sangat bersih.",
            "Pasta gigi di rumah hampir habis."
        )
    ),

    Exercise(
        id = "u89_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春节 我 回 老家。",
        targetPinyin = "Chūnjié wǒ huí lǎojiā.",
        targetTranslation = "Saat Imlek saya pulang ke kampung halaman.",
        correctAnswer = "Saat Imlek saya pulang ke kampung halaman.",
        illustrationRes = 0,
        audioToSpeak = "春节我回老家。",
        options = listOf(
            "Saat Imlek saya pulang ke kampung halaman.",
            "Pasta gigi di rumah hampir habis.",
            "Setelah cuci muka lap kering dengan handuk.",
            "Saya lupa membawa kunci!"
        )
    ),

    Exercise(
        id = "u89_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluarga saya sangat bahagia.",
        targetHanzi = "我 的 家庭 很 幸福。",
        targetPinyin = "Wǒ de jiātíng hěn xìngfú.",
        wordChips = listOf("的:de", "幸福。:xìngfú.", "家庭:jiātíng", "很:hěn", "我:Wǒ"),
        correctAnswer = "我,的,家庭,很,幸福。",
        illustrationRes = 0,
        audioToSpeak = "我的家庭很幸福。"
    ),

    Exercise(
        id = "u89_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat Imlek saya pulang ke kampung halaman.",
        targetHanzi = "春节 我 回 老家。",
        targetPinyin = "Chūnjié wǒ huí lǎojiā.",
        wordChips = listOf("回:huí", "春节:Chūnjié", "我:wǒ", "老家。:lǎojiā."),
        correctAnswer = "春节,我,回,老家。",
        audioToSpeak = "春节我回老家。"
    )
)

val bab89Stage1Part2Exercises = listOf(
    Exercise(
        id = "u89_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老家",
        targetPinyin = "lǎojiā",
        targetTranslation = "Kampung halaman",
        correctAnswer = "Kampung halaman",
        audioToSpeak = "老家",
        pictureOptions = listOf(
            PictureOption("u89_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u89_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u89_s1_p2_opt1_1", "Kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u89_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家具",
        targetPinyin = "jiājù",
        targetTranslation = "Perabot / mebel",
        correctAnswer = "Perabot / mebel",
        audioToSpeak = "家具",
        pictureOptions = listOf(
            PictureOption("u89_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u89_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u89_s1_p2_opt2_1", "Perabot / mebel", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u89_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家庭",
        targetPinyin = "jiātíng",
        targetTranslation = "Keluarga",
        correctAnswer = "Keluarga",
        audioToSpeak = "家庭",
        pictureOptions = listOf(
            PictureOption("u89_s1_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u89_s1_p2_q3_pc1_opt4", "Keluarga", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u89_s1_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u89_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s1_p2_m3_1", "家庭", "jiātíng", "Keluarga"),
            MatchPairItem("u89_s1_p2_m3_2", "老家", "lǎojiā", "Kampung halaman"),
            MatchPairItem("u89_s1_p2_m3_3", "家具", "jiājù", "Perabot / mebel")
        )
    ),

    Exercise(
        id = "u89_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kampung halaman",
        sentenceWithBlank = "老家 (________)",
        targetHanzi = "老家",
        targetPinyin = "lǎojiā",
        correctAnswer = "laojia",
        keyboardKeys = listOf("l", "a", "o", "j", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "老家"
    ),

    Exercise(
        id = "u89_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perabot / mebel",
        sentenceWithBlank = "家具 (________)",
        targetHanzi = "家具",
        targetPinyin = "jiājù",
        correctAnswer = "jiaju",
        keyboardKeys = listOf("j", "i", "a", "u", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "家具"
    ),

    Exercise(
        id = "u89_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 昨天 买 了 新 家具。",
        targetPinyin = "Wǒmen zuótiān mǎi le xīn jiājù.",
        targetTranslation = "Kami kemarin membeli perabot baru.",
        correctAnswer = "Kami kemarin membeli perabot baru.",
        audioToSpeak = "我们昨天买了新家具。",
        options = listOf(
            "Kami kemarin membeli perabot baru.",
            "Handuk ini sangat bersih.",
            "Pasta gigi di rumah hampir habis.",
            "Setelah cuci muka lap kering dengan handuk."
        )
    ),

    Exercise(
        id = "u89_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 老家 在 山区 附近。",
        targetPinyin = "Tā de lǎojiā zài shānqū fùjìn.",
        targetTranslation = "Kampung halamannya berada di dekat pegunungan.",
        correctAnswer = "Kampung halamannya berada di dekat pegunungan.",
        illustrationRes = 0,
        audioToSpeak = "他的老家在山区附近。",
        options = listOf(
            "Kampung halamannya berada di dekat pegunungan.",
            "Setelah cuci muka lap kering dengan handuk.",
            "Saya lupa membawa kunci!",
            "Di dalam kotak ada apa?"
        )
    ),

    Exercise(
        id = "u89_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami kemarin membeli perabot baru.",
        targetHanzi = "我们 昨天 买 了 新 家具。",
        targetPinyin = "Wǒmen zuótiān mǎi le xīn jiājù.",
        wordChips = listOf("家具。:jiājù.", "昨天:zuótiān", "买:mǎi", "新:xīn", "了:le", "我们:Wǒmen"),
        correctAnswer = "我们,昨天,买,了,新,家具。",
        illustrationRes = 0,
        audioToSpeak = "我们昨天买了新家具。"
    ),

    Exercise(
        id = "u89_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kampung halamannya berada di dekat pegunungan.",
        targetHanzi = "他 的 老家 在 山区 附近。",
        targetPinyin = "Tā de lǎojiā zài shānqū fùjìn.",
        wordChips = listOf("的:de", "山区:shānqū", "附近。:fùjìn.", "他:Tā", "老家:lǎojiā", "在:zài"),
        correctAnswer = "他,的,老家,在,山区,附近。",
        audioToSpeak = "他的老家在山区附近。"
    )
)
