package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab74Stage5Part1Exercises = listOf(
    Exercise(
        id = "u74_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个箱子很轻。",
        targetPinyin = "Zhège xiāngzi hěn qīng.",
        targetTranslation = "Koper ini sangat ringan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "轻。:qīng.", "箱子:xiāngzi", "这个:Zhège"),
        correctAnswer = "这个,箱子,很,轻。",
        audioToSpeak = "这个箱子很轻。"
    ),
    Exercise(
        id = "u74_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我肚子有点难受。",
        targetPinyin = "Wǒ dùzi yǒudiǎn nánshòu.",
        targetTranslation = "Perut saya agak tidak nyaman.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有点:yǒudiǎn", "肚子:dùzi", "我:Wǒ", "难受。:nánshòu."),
        correctAnswer = "我,肚子,有点,难受。",
        audioToSpeak = "我肚子有点难受。"
    ),
    Exercise(
        id = "u74_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个箱子很轻。",
        targetPinyin = "Zhège xiāngzi hěn qīng.",
        targetTranslation = "Koper ini sangat ringan.",
        sentenceWithBlank = "____ 箱子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "轻。:qīng.", "很:hěn", "箱子:xiāngzi"),
        correctAnswer = "这个,轻。",
        audioToSpeak = "这个箱子很轻。"
    ),
    Exercise(
        id = "u74_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我肚子有点难受。",
        targetPinyin = "Wǒ dùzi yǒudiǎn nánshòu.",
        targetTranslation = "Perut saya agak tidak nyaman.",
        sentenceWithBlank = "____ 肚子 有点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "难受。:nánshòu.", "有点:yǒudiǎn", "肚子:dùzi"),
        correctAnswer = "我,难受。",
        audioToSpeak = "我肚子有点难受。"
    ),
    Exercise(
        id = "u74_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻",
        targetPinyin = "qīng",
        targetTranslation = "Ringan / lembut",
        correctAnswer = "Ringan / lembut",
        audioToSpeak = "轻",
        pictureOptions = listOf(
            PictureOption("u74_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u74_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u74_s5_p1_opt1_1", "Ringan / lembut", "", R.drawable.art_action_eat, true),
            PictureOption("u74_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u74_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻松",
        targetPinyin = "qīngsōng",
        targetTranslation = "Santai / ringan",
        correctAnswer = "Santai / ringan",
        audioToSpeak = "轻松",
        pictureOptions = listOf(
            PictureOption("u74_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u74_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u74_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u74_s5_p1_opt2_1", "Santai / ringan", "", R.drawable.art_action_eat, true)
        )
    ),

    Exercise(
        id = "u74_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难受",
        targetPinyin = "nánshòu",
        targetTranslation = "Tidak nyaman / sakit",
        correctAnswer = "Tidak nyaman / sakit",
        audioToSpeak = "难受",
        pictureOptions = listOf(
            PictureOption("u74_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u74_s5_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u74_s5_p1_q3_pc1_opt4", "Tidak nyaman / sakit", "", R.drawable.art_med_headache, true),
            PictureOption("u74_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u74_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s5_p1_m3_1", "轻", "qīng", "Ringan / lembut"),
            MatchPairItem("u74_s5_p1_m3_2", "轻松", "qīngsōng", "Santai / ringan"),
            MatchPairItem("u74_s5_p1_m3_3", "难受", "nánshòu", "Tidak nyaman / sakit")
        )
    ),

    Exercise(
        id = "u74_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ringan / lembut",
        sentenceWithBlank = "轻 (________)",
        targetHanzi = "轻",
        targetPinyin = "qīng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "轻"
    ),

    Exercise(
        id = "u74_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Santai / ringan",
        sentenceWithBlank = "轻松 (________)",
        targetHanzi = "轻松",
        targetPinyin = "qīngsōng",
        correctAnswer = "qingsong",
        keyboardKeys = listOf("q", "i", "n", "g", "s", "o", "a", "e", "u", "h", "t", "l"),
        audioToSpeak = "轻松"
    ),

    Exercise(
        id = "u74_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 箱子 很 轻。",
        targetPinyin = "Zhège xiāngzi hěn qīng.",
        targetTranslation = "Koper ini sangat ringan.",
        correctAnswer = "Koper ini sangat ringan.",
        audioToSpeak = "这个箱子很轻。",
        options = listOf(
            "Koper ini sangat ringan.",
            "Meja ini dibuat menggunakan bahan ramah lingkungan.",
            "Buku ini sangat tebal.",
            "Ukur suhu tubuh dulu ya."
        )
    ),

    Exercise(
        id = "u74_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 肚子 有点 难受。",
        targetPinyin = "Wǒ dùzi yǒudiǎn nánshòu.",
        targetTranslation = "Perut saya agak tidak nyaman.",
        correctAnswer = "Perut saya agak tidak nyaman.",
        illustrationRes = 0,
        audioToSpeak = "我肚子有点难受。",
        options = listOf(
            "Perut saya agak tidak nyaman.",
            "Setelah selesai ujian saya merasa sangat lega.",
            "Flu membuat seluruh tubuhnya sangat tidak nyaman.",
            "Tas ransel saya sangat berat."
        )
    ),

    Exercise(
        id = "u74_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Koper ini sangat ringan.",
        targetHanzi = "这个 箱子 很 轻。",
        targetPinyin = "Zhège xiāngzi hěn qīng.",
        wordChips = listOf("很:hěn", "轻。:qīng.", "箱子:xiāngzi", "这个:Zhège"),
        correctAnswer = "这个,箱子,很,轻。",
        illustrationRes = 0,
        audioToSpeak = "这个箱子很轻。"
    ),

    Exercise(
        id = "u74_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perut saya agak tidak nyaman.",
        targetHanzi = "我 肚子 有点 难受。",
        targetPinyin = "Wǒ dùzi yǒudiǎn nánshòu.",
        wordChips = listOf("有点:yǒudiǎn", "肚子:dùzi", "我:Wǒ", "难受。:nánshòu."),
        correctAnswer = "我,肚子,有点,难受。",
        audioToSpeak = "我肚子有点难受。"
    )
)

val bab74Stage5Part2Exercises = listOf(
    Exercise(
        id = "u74_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻松",
        targetPinyin = "qīngsōng",
        targetTranslation = "Santai / ringan",
        correctAnswer = "Santai / ringan",
        audioToSpeak = "轻松",
        pictureOptions = listOf(
            PictureOption("u74_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u74_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u74_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u74_s5_p2_opt1_1", "Santai / ringan", "", R.drawable.art_action_eat, true)
        )
    ),

    Exercise(
        id = "u74_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难受",
        targetPinyin = "nánshòu",
        targetTranslation = "Tidak nyaman / sakit",
        correctAnswer = "Tidak nyaman / sakit",
        audioToSpeak = "难受",
        pictureOptions = listOf(
            PictureOption("u74_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u74_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u74_s5_p2_opt2_1", "Tidak nyaman / sakit", "", R.drawable.art_med_headache, true),
            PictureOption("u74_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u74_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻",
        targetPinyin = "qīng",
        targetTranslation = "Ringan / lembut",
        correctAnswer = "Ringan / lembut",
        audioToSpeak = "轻",
        pictureOptions = listOf(
            PictureOption("u74_s5_p2_q3_pc1_opt2", "Ringan / lembut", "", R.drawable.art_action_eat, true),
            PictureOption("u74_s5_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u74_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u74_s5_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u74_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s5_p2_m3_1", "轻", "qīng", "Ringan / lembut"),
            MatchPairItem("u74_s5_p2_m3_2", "轻松", "qīngsōng", "Santai / ringan"),
            MatchPairItem("u74_s5_p2_m3_3", "难受", "nánshòu", "Tidak nyaman / sakit")
        )
    ),

    Exercise(
        id = "u74_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Santai / ringan",
        sentenceWithBlank = "轻松 (________)",
        targetHanzi = "轻松",
        targetPinyin = "qīngsōng",
        correctAnswer = "qingsong",
        keyboardKeys = listOf("q", "i", "n", "g", "s", "o", "a", "e", "u", "h", "t", "l"),
        audioToSpeak = "轻松"
    ),

    Exercise(
        id = "u74_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak nyaman / sakit",
        sentenceWithBlank = "难受 (________)",
        targetHanzi = "难受",
        targetPinyin = "nánshòu",
        correctAnswer = "nanshou",
        keyboardKeys = listOf("n", "a", "s", "h", "o", "u", "e", "i", "g", "t", "l", "m"),
        audioToSpeak = "难受"
    ),

    Exercise(
        id = "u74_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "考完试 后 我 觉得 非常 轻松。",
        targetPinyin = "Kǎowánshì hòu wǒ juéde fēicháng qīngsōng.",
        targetTranslation = "Setelah selesai ujian saya merasa sangat lega.",
        correctAnswer = "Setelah selesai ujian saya merasa sangat lega.",
        audioToSpeak = "考完试后我觉得非常轻松。",
        options = listOf(
            "Setelah selesai ujian saya merasa sangat lega.",
            "Buku ini sangat tebal.",
            "Ukur suhu tubuh dulu ya.",
            "Di supermarket ada bermacam-macam buah segar."
        )
    ),

    Exercise(
        id = "u74_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "感冒 让 他 浑身 很 难受。",
        targetPinyin = "Gǎnmào ràng tā húnshēn hěn nánshòu.",
        targetTranslation = "Flu membuat seluruh tubuhnya sangat tidak nyaman.",
        correctAnswer = "Flu membuat seluruh tubuhnya sangat tidak nyaman.",
        illustrationRes = 0,
        audioToSpeak = "感冒让他浑身很难受。",
        options = listOf(
            "Flu membuat seluruh tubuhnya sangat tidak nyaman.",
            "Setelah selesai ujian saya merasa sangat lega.",
            "Tas ransel saya sangat berat.",
            "Tahun baru bagi-bagi angpao."
        )
    ),

    Exercise(
        id = "u74_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah selesai ujian saya merasa sangat lega.",
        targetHanzi = "考完试 后 我 觉得 非常 轻松。",
        targetPinyin = "Kǎowánshì hòu wǒ juéde fēicháng qīngsōng.",
        wordChips = listOf("考完试:Kǎowánshì", "觉得:juéde", "非常:fēicháng", "轻松。:qīngsōng.", "我:wǒ", "后:hòu"),
        correctAnswer = "考完试,后,我,觉得,非常,轻松。",
        illustrationRes = 0,
        audioToSpeak = "考完试后我觉得非常轻松。"
    ),

    Exercise(
        id = "u74_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Flu membuat seluruh tubuhnya sangat tidak nyaman.",
        targetHanzi = "感冒 让 他 浑身 很 难受。",
        targetPinyin = "Gǎnmào ràng tā húnshēn hěn nánshòu.",
        wordChips = listOf("浑身:húnshēn", "感冒:Gǎnmào", "难受。:nánshòu.", "让:ràng", "他:tā", "很:hěn"),
        correctAnswer = "感冒,让,他,浑身,很,难受。",
        audioToSpeak = "感冒让他浑身很难受。"
    )
)
