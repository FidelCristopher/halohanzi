package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab110Stage1Part1Exercises = listOf(
    Exercise(
        id = "u110_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很想念亲人。",
        targetPinyin = "Wǒ hěn xiǎngniàn qīnrén.",
        targetTranslation = "Aku sangat merindukan keluarga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "很:hěn", "想念:xiǎngniàn", "亲人。:qīnrén."),
        correctAnswer = "我,很,想念,亲人。",
        audioToSpeak = "我很想念亲人。"
    ),
    Exercise(
        id = "u110_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈亲了一下宝宝。",
        targetPinyin = "Māma qīn le yīxià bǎobao.",
        targetTranslation = "Ibu mencium bayi sebentar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一下:yīxià", "妈妈:Māma", "了:le", "亲:qīn", "宝宝。:bǎobao."),
        correctAnswer = "妈妈,亲,了,一下,宝宝。",
        audioToSpeak = "妈妈亲了一下宝宝。"
    ),
    Exercise(
        id = "u110_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很想念亲人。",
        targetPinyin = "Wǒ hěn xiǎngniàn qīnrén.",
        targetTranslation = "Aku sangat merindukan keluarga.",
        sentenceWithBlank = "____ 很 想念 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "亲人。:qīnrén.", "很:hěn", "想念:xiǎngniàn"),
        correctAnswer = "我,亲人。",
        audioToSpeak = "我很想念亲人。"
    ),
    Exercise(
        id = "u110_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈亲了一下宝宝。",
        targetPinyin = "Māma qīn le yīxià bǎobao.",
        targetTranslation = "Ibu mencium bayi sebentar.",
        sentenceWithBlank = "____ 亲 了 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "宝宝。:bǎobao.", "一下:yīxià", "了:le"),
        correctAnswer = "妈妈,宝宝。",
        audioToSpeak = "妈妈亲了一下宝宝。"
    ),
    Exercise(
        id = "u110_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲",
        targetPinyin = "qīn",
        targetTranslation = "Akrab / mencium / kerabat",
        correctAnswer = "Akrab / mencium / kerabat",
        audioToSpeak = "亲",
        pictureOptions = listOf(
            PictureOption("u110_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u110_s1_p1_opt1_1", "Akrab / mencium / kerabat", "", R.drawable.art_rel_couple, true),
            PictureOption("u110_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u110_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u110_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲人",
        targetPinyin = "qīnrén",
        targetTranslation = "Sanak keluarga",
        correctAnswer = "Sanak keluarga",
        audioToSpeak = "亲人",
        pictureOptions = listOf(
            PictureOption("u110_s1_p1_opt2_1", "Sanak keluarga", "", R.drawable.art_pos_out, true),
            PictureOption("u110_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u110_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u110_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u110_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲朋好友",
        targetPinyin = "qīnpéng hǎoyǒu",
        targetTranslation = "Sanak saudara dan sahabat",
        correctAnswer = "Sanak saudara dan sahabat",
        audioToSpeak = "亲朋好友",
        pictureOptions = listOf(
            PictureOption("u110_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u110_s1_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u110_s1_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u110_s1_p1_q3_pc1_opt4", "Sanak saudara dan sahabat", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u110_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s1_p1_m3_1", "亲", "qīn", "Akrab / mencium / kerabat"),
            MatchPairItem("u110_s1_p1_m3_2", "亲人", "qīnrén", "Sanak keluarga"),
            MatchPairItem("u110_s1_p1_m3_3", "亲朋好友", "qīnpéng hǎoyǒu", "Sanak saudara dan sahabat")
        )
    ),

    Exercise(
        id = "u110_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akrab / mencium / kerabat",
        sentenceWithBlank = "亲 (________)",
        targetHanzi = "亲",
        targetPinyin = "qīn",
        correctAnswer = "qin",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "亲"
    ),

    Exercise(
        id = "u110_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sanak keluarga",
        sentenceWithBlank = "亲人 (________)",
        targetHanzi = "亲人",
        targetPinyin = "qīnrén",
        correctAnswer = "qinren",
        keyboardKeys = listOf("q", "i", "n", "r", "e", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "亲人"
    ),

    Exercise(
        id = "u110_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 想念 亲人。",
        targetPinyin = "Wǒ hěn xiǎngniàn qīnrén.",
        targetTranslation = "Aku sangat merindukan keluarga.",
        correctAnswer = "Aku sangat merindukan keluarga.",
        audioToSpeak = "我很想念亲人。",
        options = listOf(
            "Aku sangat merindukan keluarga.",
            "Terima kasih sudah menemaniku.",
            "Hubungan mereka sangat erat.",
            "Kakak baru-baru ini menemukan pasangan baru."
        )
    ),

    Exercise(
        id = "u110_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 亲 了 一下 宝宝。",
        targetPinyin = "Māma qīn le yīxià bǎobao.",
        targetTranslation = "Ibu mencium bayi sebentar.",
        correctAnswer = "Ibu mencium bayi sebentar.",
        illustrationRes = 0,
        audioToSpeak = "妈妈亲了一下宝宝。",
        options = listOf(
            "Ibu mencium bayi sebentar.",
            "Kakak baru-baru ini menemukan pasangan baru.",
            "Akhir pekan aku menemani orang tua di rumah.",
            "Kita mengandalkan usaha sendiri."
        )
    ),

    Exercise(
        id = "u110_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku sangat merindukan keluarga.",
        targetHanzi = "我 很 想念 亲人。",
        targetPinyin = "Wǒ hěn xiǎngniàn qīnrén.",
        wordChips = listOf("我:Wǒ", "很:hěn", "想念:xiǎngniàn", "亲人。:qīnrén."),
        correctAnswer = "我,很,想念,亲人。",
        illustrationRes = 0,
        audioToSpeak = "我很想念亲人。"
    ),

    Exercise(
        id = "u110_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu mencium bayi sebentar.",
        targetHanzi = "妈妈 亲 了 一下 宝宝。",
        targetPinyin = "Māma qīn le yīxià bǎobao.",
        wordChips = listOf("一下:yīxià", "妈妈:Māma", "了:le", "亲:qīn", "宝宝。:bǎobao."),
        correctAnswer = "妈妈,亲,了,一下,宝宝。",
        audioToSpeak = "妈妈亲了一下宝宝。"
    )
)

val bab110Stage1Part2Exercises = listOf(
    Exercise(
        id = "u110_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲人",
        targetPinyin = "qīnrén",
        targetTranslation = "Sanak keluarga",
        correctAnswer = "Sanak keluarga",
        audioToSpeak = "亲人",
        pictureOptions = listOf(
            PictureOption("u110_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u110_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u110_s1_p2_opt1_1", "Sanak keluarga", "", R.drawable.art_pos_out, true),
            PictureOption("u110_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u110_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲朋好友",
        targetPinyin = "qīnpéng hǎoyǒu",
        targetTranslation = "Sanak saudara dan sahabat",
        correctAnswer = "Sanak saudara dan sahabat",
        audioToSpeak = "亲朋好友",
        pictureOptions = listOf(
            PictureOption("u110_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u110_s1_p2_opt2_1", "Sanak saudara dan sahabat", "", R.drawable.art_two_friends, true),
            PictureOption("u110_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u110_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u110_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲",
        targetPinyin = "qīn",
        targetTranslation = "Akrab / mencium / kerabat",
        correctAnswer = "Akrab / mencium / kerabat",
        audioToSpeak = "亲",
        pictureOptions = listOf(
            PictureOption("u110_s1_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u110_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u110_s1_p2_q3_pc1_opt2", "Akrab / mencium / kerabat", "", R.drawable.art_rel_couple, true),
            PictureOption("u110_s1_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u110_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s1_p2_m3_1", "亲", "qīn", "Akrab / mencium / kerabat"),
            MatchPairItem("u110_s1_p2_m3_2", "亲人", "qīnrén", "Sanak keluarga"),
            MatchPairItem("u110_s1_p2_m3_3", "亲朋好友", "qīnpéng hǎoyǒu", "Sanak saudara dan sahabat")
        )
    ),

    Exercise(
        id = "u110_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sanak keluarga",
        sentenceWithBlank = "亲人 (________)",
        targetHanzi = "亲人",
        targetPinyin = "qīnrén",
        correctAnswer = "qinren",
        keyboardKeys = listOf("q", "i", "n", "r", "e", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "亲人"
    ),

    Exercise(
        id = "u110_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sanak saudara dan sahabat",
        sentenceWithBlank = "亲朋好友 (________)",
        targetHanzi = "亲朋好友",
        targetPinyin = "qīnpéng hǎoyǒu",
        correctAnswer = "qinpenghaoyou",
        keyboardKeys = listOf("q", "i", "n", "p", "e", "g", "h", "a", "o", "y", "u", "s"),
        audioToSpeak = "亲朋好友"
    ),

    Exercise(
        id = "u110_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过年 时 亲朋好友 都 来 了。",
        targetPinyin = "Guònián shí qīnpénghǎoyǒu dōu lái le.",
        targetTranslation = "Saat Tahun Baru sanak saudara dan sahabat semua datang.",
        correctAnswer = "Saat Tahun Baru sanak saudara dan sahabat semua datang.",
        audioToSpeak = "过年时亲朋好友都来了。",
        options = listOf(
            "Saat Tahun Baru sanak saudara dan sahabat semua datang.",
            "Hubungan mereka sangat erat.",
            "Kakak baru-baru ini menemukan pasangan baru.",
            "Akhir pekan aku menemani orang tua di rumah."
        )
    ),

    Exercise(
        id = "u110_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "远方 亲人 给 我们 寄 礼物。",
        targetPinyin = "Yuǎnfāng qīnrén gěi wǒmen jì lǐwù.",
        targetTranslation = "Keluarga di jauh mengirimi kami hadiah.",
        correctAnswer = "Keluarga di jauh mengirimi kami hadiah.",
        illustrationRes = 0,
        audioToSpeak = "远方亲人给我们寄礼物。",
        options = listOf(
            "Keluarga di jauh mengirimi kami hadiah.",
            "Akhir pekan aku menemani orang tua di rumah.",
            "Kita mengandalkan usaha sendiri.",
            "Aku memapah kakek berjalan."
        )
    ),

    Exercise(
        id = "u110_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat Tahun Baru sanak saudara dan sahabat semua datang.",
        targetHanzi = "过年 时 亲朋好友 都 来 了。",
        targetPinyin = "Guònián shí qīnpénghǎoyǒu dōu lái le.",
        wordChips = listOf("亲朋好友:qīnpénghǎoyǒu", "来:lái", "都:dōu", "过年:Guònián", "了。:le.", "时:shí"),
        correctAnswer = "过年,时,亲朋好友,都,来,了。",
        illustrationRes = 0,
        audioToSpeak = "过年时亲朋好友都来了。"
    ),

    Exercise(
        id = "u110_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga di jauh mengirimi kami hadiah.",
        targetHanzi = "远方 亲人 给 我们 寄 礼物。",
        targetPinyin = "Yuǎnfāng qīnrén gěi wǒmen jì lǐwù.",
        wordChips = listOf("礼物。:lǐwù.", "寄:jì", "给:gěi", "亲人:qīnrén", "远方:Yuǎnfāng", "我们:wǒmen"),
        correctAnswer = "远方,亲人,给,我们,寄,礼物。",
        audioToSpeak = "远方亲人给我们寄礼物。"
    )
)
