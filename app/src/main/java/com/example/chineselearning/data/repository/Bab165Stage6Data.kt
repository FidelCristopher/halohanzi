package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage6Part1Exercises = listOf(
    Exercise(
        id = "u165_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们应当互相帮助。",
        targetPinyin = "Wǒmen yīngdāng hùxiāng bāngzhù.",
        targetTranslation = "Kita seharusnya saling membantu.",
        dialogueSpeakerText = "当前天气很冷。",
        dialogueSpeakerPinyin = "Dāngqián tiānqì hěn lěng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("应当:yīngdāng", "互相:hùxiāng", "我们:Wǒmen", "帮助。:bāngzhù."),
        correctAnswer = "我们,应当,互相,帮助。",
        audioToSpeak = "我们应当互相帮助。"
    ),
    Exercise(
        id = "u165_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "当前天气很冷。",
        targetPinyin = "Dāngqián tiānqì hěn lěng.",
        targetTranslation = "Cuaca saat ini sangat dingin.",
        dialogueSpeakerText = "我们应当互相帮助。",
        dialogueSpeakerPinyin = "Wǒmen yīngdāng hùxiāng bāngzhù.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("当前:Dāngqián", "冷。:lěng.", "天气:tiānqì", "很:hěn"),
        correctAnswer = "当前,天气,很,冷。",
        audioToSpeak = "当前天气很冷。"
    ),
    Exercise(
        id = "u165_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们应当互相帮助。",
        targetPinyin = "Wǒmen yīngdāng hùxiāng bāngzhù.",
        targetTranslation = "Kita seharusnya saling membantu.",
        sentenceWithBlank = "____ 应当 互相 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "帮助。:bāngzhù.", "应当:yīngdāng", "互相:hùxiāng"),
        correctAnswer = "我们,帮助。",
        audioToSpeak = "我们应当互相帮助。"
    ),
    Exercise(
        id = "u165_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "当前天气很冷。",
        targetPinyin = "Dāngqián tiānqì hěn lěng.",
        targetTranslation = "Cuaca saat ini sangat dingin.",
        sentenceWithBlank = "____ 天气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("当前:Dāngqián", "冷。:lěng.", "天气:tiānqì", "很:hěn"),
        correctAnswer = "当前,冷。",
        audioToSpeak = "当前天气很冷。"
    ),
    Exercise(
        id = "u165_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当前",
        targetPinyin = "dāngqián",
        targetTranslation = "Saat ini / terkini",
        correctAnswer = "Saat ini / terkini",
        audioToSpeak = "当前",
        pictureOptions = listOf(
            PictureOption("u165_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u165_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u165_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u165_s6_p1_opt1_1", "Saat ini / terkini", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u165_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处于",
        targetPinyin = "chǔyú",
        targetTranslation = "Berada dalam",
        correctAnswer = "Berada dalam",
        audioToSpeak = "处于",
        pictureOptions = listOf(
            PictureOption("u165_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u165_s6_p1_opt2_1", "Berada dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u165_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u165_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u165_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应当",
        targetPinyin = "yīngdāng",
        targetTranslation = "Seharusnya",
        correctAnswer = "Seharusnya",
        audioToSpeak = "应当",
        pictureOptions = listOf(
            PictureOption("u165_s6_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u165_s6_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u165_s6_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u165_s6_p1_q3_pc1_opt2", "Seharusnya", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u165_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s6_p1_m3_1", "当前", "dāngqián", "Saat ini / terkini"),
            MatchPairItem("u165_s6_p1_m3_2", "处于", "chǔyú", "Berada dalam"),
            MatchPairItem("u165_s6_p1_m3_3", "应当", "yīngdāng", "Seharusnya")
        )
    ),

    Exercise(
        id = "u165_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saat ini / terkini",
        sentenceWithBlank = "当前 (________)",
        targetHanzi = "当前",
        targetPinyin = "dāngqián",
        correctAnswer = "dangqian",
        keyboardKeys = listOf("d", "a", "n", "g", "q", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "当前"
    ),

    Exercise(
        id = "u165_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berada dalam",
        sentenceWithBlank = "处于 (________)",
        targetHanzi = "处于",
        targetPinyin = "chǔyú",
        correctAnswer = "chuyu",
        keyboardKeys = listOf("c", "h", "u", "y", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "处于"
    ),

    Exercise(
        id = "u165_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应当 互相 帮助。",
        targetPinyin = "Wǒmen yīngdāng hùxiāng bāngzhù.",
        targetTranslation = "Kita seharusnya saling membantu.",
        correctAnswer = "Kita seharusnya saling membantu.",
        audioToSpeak = "我们应当互相帮助。",
        options = listOf(
            "Kita seharusnya saling membantu.",
            "Ekspresi guru sangat serius.",
            "Terima kasih atas dukungan besar semuanya kepada kami.",
            "Ini adalah masalah yang sangat serius."
        )
    ),

    Exercise(
        id = "u165_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "当前 天气 很 冷。",
        targetPinyin = "Dāngqián tiānqì hěn lěng.",
        targetTranslation = "Cuaca saat ini sangat dingin.",
        correctAnswer = "Cuaca saat ini sangat dingin.",
        illustrationRes = 0,
        audioToSpeak = "当前天气很冷。",
        options = listOf(
            "Cuaca saat ini sangat dingin.",
            "Kita seharusnya saling membantu.",
            "Dia sekarang sedang berada dalam kondisi istirahat.",
            "Yang terpenting saat ini adalah belajar dengan giat."
        )
    ),

    Exercise(
        id = "u165_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita seharusnya saling membantu.",
        targetHanzi = "我们 应当 互相 帮助。",
        targetPinyin = "Wǒmen yīngdāng hùxiāng bāngzhù.",
        wordChips = listOf("应当:yīngdāng", "互相:hùxiāng", "我们:Wǒmen", "帮助。:bāngzhù."),
        correctAnswer = "我们,应当,互相,帮助。",
        illustrationRes = 0,
        audioToSpeak = "我们应当互相帮助。"
    ),

    Exercise(
        id = "u165_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca saat ini sangat dingin.",
        targetHanzi = "当前 天气 很 冷。",
        targetPinyin = "Dāngqián tiānqì hěn lěng.",
        wordChips = listOf("当前:Dāngqián", "冷。:lěng.", "天气:tiānqì", "很:hěn"),
        correctAnswer = "当前,天气,很,冷。",
        audioToSpeak = "当前天气很冷。"
    )
)

val bab165Stage6Part2Exercises = listOf(
    Exercise(
        id = "u165_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处于",
        targetPinyin = "chǔyú",
        targetTranslation = "Berada dalam",
        correctAnswer = "Berada dalam",
        audioToSpeak = "处于",
        pictureOptions = listOf(
            PictureOption("u165_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u165_s6_p2_opt1_1", "Berada dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u165_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u165_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u165_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应当",
        targetPinyin = "yīngdāng",
        targetTranslation = "Seharusnya",
        correctAnswer = "Seharusnya",
        audioToSpeak = "应当",
        pictureOptions = listOf(
            PictureOption("u165_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u165_s6_p2_opt2_1", "Seharusnya", "", R.drawable.art_rel_care, true),
            PictureOption("u165_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u165_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u165_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当前",
        targetPinyin = "dāngqián",
        targetTranslation = "Saat ini / terkini",
        correctAnswer = "Saat ini / terkini",
        audioToSpeak = "当前",
        pictureOptions = listOf(
            PictureOption("u165_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u165_s6_p2_q3_pc1_opt2", "Saat ini / terkini", "", R.drawable.art_pos_front, true),
            PictureOption("u165_s6_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u165_s6_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u165_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s6_p2_m3_1", "当前", "dāngqián", "Saat ini / terkini"),
            MatchPairItem("u165_s6_p2_m3_2", "处于", "chǔyú", "Berada dalam"),
            MatchPairItem("u165_s6_p2_m3_3", "应当", "yīngdāng", "Seharusnya")
        )
    ),

    Exercise(
        id = "u165_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berada dalam",
        sentenceWithBlank = "处于 (________)",
        targetHanzi = "处于",
        targetPinyin = "chǔyú",
        correctAnswer = "chuyu",
        keyboardKeys = listOf("c", "h", "u", "y", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "处于"
    ),

    Exercise(
        id = "u165_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seharusnya",
        sentenceWithBlank = "应当 (________)",
        targetHanzi = "应当",
        targetPinyin = "yīngdāng",
        correctAnswer = "yingdang",
        keyboardKeys = listOf("y", "i", "n", "g", "d", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "应当"
    ),

    Exercise(
        id = "u165_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 现在 处于 休息 状态。",
        targetPinyin = "Tā xiànzài chǔyú xiūxi zhuàngtài.",
        targetTranslation = "Dia sekarang sedang berada dalam kondisi istirahat.",
        correctAnswer = "Dia sekarang sedang berada dalam kondisi istirahat.",
        audioToSpeak = "他现在处于休息状态。",
        options = listOf(
            "Dia sekarang sedang berada dalam kondisi istirahat.",
            "Terima kasih atas dukungan besar semuanya kepada kami.",
            "Ini adalah masalah yang sangat serius.",
            "Dia mengakui dirinya salah."
        )
    ),

    Exercise(
        id = "u165_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "当前 最 重要的 是 认真 学习。",
        targetPinyin = "Dāngqián zuì zhòngyàode shì rènzhēn xuéxí.",
        targetTranslation = "Yang terpenting saat ini adalah belajar dengan giat.",
        correctAnswer = "Yang terpenting saat ini adalah belajar dengan giat.",
        illustrationRes = 0,
        audioToSpeak = "当前最重要的是认真学习。",
        options = listOf(
            "Yang terpenting saat ini adalah belajar dengan giat.",
            "Cuaca saat ini sangat dingin.",
            "Dia sekarang sedang berada dalam kondisi istirahat.",
            "Saya menganggap dia sebagai kakak laki-laki."
        )
    ),

    Exercise(
        id = "u165_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sekarang sedang berada dalam kondisi istirahat.",
        targetHanzi = "他 现在 处于 休息 状态。",
        targetPinyin = "Tā xiànzài chǔyú xiūxi zhuàngtài.",
        wordChips = listOf("现在:xiànzài", "休息:xiūxi", "处于:chǔyú", "他:Tā", "状态。:zhuàngtài."),
        correctAnswer = "他,现在,处于,休息,状态。",
        illustrationRes = 0,
        audioToSpeak = "他现在处于休息状态。"
    ),

    Exercise(
        id = "u165_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Yang terpenting saat ini adalah belajar dengan giat.",
        targetHanzi = "当前 最 重要的 是 认真 学习。",
        targetPinyin = "Dāngqián zuì zhòngyàode shì rènzhēn xuéxí.",
        wordChips = listOf("认真:rènzhēn", "学习。:xuéxí.", "重要的:zhòngyàode", "最:zuì", "当前:Dāngqián", "是:shì"),
        correctAnswer = "当前,最,重要的,是,认真,学习。",
        audioToSpeak = "当前最重要的是认真学习。"
    )
)
