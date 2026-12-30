package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab77Stage5Part1Exercises = listOf(
    Exercise(
        id = "u77_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹很活泼。",
        targetPinyin = "Mèimei hěn huópō.",
        targetTranslation = "Adik perempuan sangat ceria.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妹妹:Mèimei", "活泼。:huópō.", "很:hěn"),
        correctAnswer = "妹妹,很,活泼。",
        audioToSpeak = "妹妹很活泼。"
    ),
    Exercise(
        id = "u77_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师常常鼓励我。",
        targetPinyin = "Lǎoshī chángcháng gǔlì wǒ.",
        targetTranslation = "Guru sering menyemangati saya.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("常常:chángcháng", "鼓励:gǔlì", "我。:wǒ.", "老师:Lǎoshī"),
        correctAnswer = "老师,常常,鼓励,我。",
        audioToSpeak = "老师常常鼓励我。"
    ),
    Exercise(
        id = "u77_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹很活泼。",
        targetPinyin = "Mèimei hěn huópō.",
        targetTranslation = "Adik perempuan sangat ceria.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "活泼。:huópō.", "很:hěn", "常常:chángcháng"),
        correctAnswer = "妹妹,活泼。",
        audioToSpeak = "妹妹很活泼。"
    ),
    Exercise(
        id = "u77_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师常常鼓励我。",
        targetPinyin = "Lǎoshī chángcháng gǔlì wǒ.",
        targetTranslation = "Guru sering menyemangati saya.",
        sentenceWithBlank = "____ 常常 鼓励 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "我。:wǒ.", "常常:chángcháng", "鼓励:gǔlì"),
        correctAnswer = "老师,我。",
        audioToSpeak = "老师常常鼓励我。"
    ),
    Exercise(
        id = "u77_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "童年",
        targetPinyin = "tóngnián",
        targetTranslation = "Masa kecil",
        correctAnswer = "Masa kecil",
        audioToSpeak = "童年",
        pictureOptions = listOf(
            PictureOption("u77_s5_p1_opt1_1", "Masa kecil", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u77_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u77_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u77_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u77_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活泼",
        targetPinyin = "huópō",
        targetTranslation = "Lincah / ceria",
        correctAnswer = "Lincah / ceria",
        audioToSpeak = "活泼",
        pictureOptions = listOf(
            PictureOption("u77_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u77_s5_p1_opt2_1", "Lincah / ceria", "", R.drawable.art_weather_rain, true),
            PictureOption("u77_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u77_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u77_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓励",
        targetPinyin = "gǔlì",
        targetTranslation = "Menyemangati / mendorong",
        correctAnswer = "Menyemangati / mendorong",
        audioToSpeak = "鼓励",
        pictureOptions = listOf(
            PictureOption("u77_s5_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u77_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u77_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u77_s5_p1_q3_pc1_opt2", "Menyemangati / mendorong", "", R.drawable.art_trans_go, true)
        )
    ),
    Exercise(
        id = "u77_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s5_p1_m3_1", "童年", "tóngnián", "Masa kecil"),
            MatchPairItem("u77_s5_p1_m3_2", "活泼", "huópō", "Lincah / ceria"),
            MatchPairItem("u77_s5_p1_m3_3", "鼓励", "gǔlì", "Menyemangati / mendorong")
        )
    ),

    Exercise(
        id = "u77_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masa kecil",
        sentenceWithBlank = "童年 (________)",
        targetHanzi = "童年",
        targetPinyin = "tóngnián",
        correctAnswer = "tongnian",
        keyboardKeys = listOf("t", "o", "n", "g", "i", "a", "e", "u", "h", "s", "l", "m"),
        audioToSpeak = "童年"
    ),

    Exercise(
        id = "u77_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lincah / ceria",
        sentenceWithBlank = "活泼 (________)",
        targetHanzi = "活泼",
        targetPinyin = "huópō",
        correctAnswer = "huopo",
        keyboardKeys = listOf("h", "u", "o", "p", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "活泼"
    ),

    Exercise(
        id = "u77_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 很 活泼。",
        targetPinyin = "Mèimei hěn huópō.",
        targetTranslation = "Adik perempuan sangat ceria.",
        correctAnswer = "Adik perempuan sangat ceria.",
        audioToSpeak = "妹妹很活泼。",
        options = listOf(
            "Adik perempuan sangat ceria.",
            "Tolong jeda sebentar, saya mau istirahat.",
            "Di sini semuanya baik-baik saja.",
            "Contoh ini sangat jelas."
        )
    ),

    Exercise(
        id = "u77_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 常常 鼓励 我。",
        targetPinyin = "Lǎoshī chángcháng gǔlì wǒ.",
        targetTranslation = "Guru sering menyemangati saya.",
        correctAnswer = "Guru sering menyemangati saya.",
        illustrationRes = 0,
        audioToSpeak = "老师常常鼓励我。",
        options = listOf(
            "Guru sering menyemangati saya.",
            "Saya sangat merindukan masa kecil saya.",
            "Semangat dari orang tua membuat saya sangat senang.",
            "Maaf, saya sudah mengganggumu."
        )
    ),

    Exercise(
        id = "u77_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan sangat ceria.",
        targetHanzi = "妹妹 很 活泼。",
        targetPinyin = "Mèimei hěn huópō.",
        wordChips = listOf("妹妹:Mèimei", "活泼。:huópō.", "很:hěn"),
        correctAnswer = "妹妹,很,活泼。",
        illustrationRes = 0,
        audioToSpeak = "妹妹很活泼。"
    ),

    Exercise(
        id = "u77_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru sering menyemangati saya.",
        targetHanzi = "老师 常常 鼓励 我。",
        targetPinyin = "Lǎoshī chángcháng gǔlì wǒ.",
        wordChips = listOf("常常:chángcháng", "鼓励:gǔlì", "我。:wǒ.", "老师:Lǎoshī"),
        correctAnswer = "老师,常常,鼓励,我。",
        audioToSpeak = "老师常常鼓励我。"
    )
)

val bab77Stage5Part2Exercises = listOf(
    Exercise(
        id = "u77_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活泼",
        targetPinyin = "huópō",
        targetTranslation = "Lincah / ceria",
        correctAnswer = "Lincah / ceria",
        audioToSpeak = "活泼",
        pictureOptions = listOf(
            PictureOption("u77_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u77_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u77_s5_p2_opt1_1", "Lincah / ceria", "", R.drawable.art_weather_rain, true),
            PictureOption("u77_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u77_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓励",
        targetPinyin = "gǔlì",
        targetTranslation = "Menyemangati / mendorong",
        correctAnswer = "Menyemangati / mendorong",
        audioToSpeak = "鼓励",
        pictureOptions = listOf(
            PictureOption("u77_s5_p2_opt2_1", "Menyemangati / mendorong", "", R.drawable.art_trans_go, true),
            PictureOption("u77_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u77_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u77_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u77_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "童年",
        targetPinyin = "tóngnián",
        targetTranslation = "Masa kecil",
        correctAnswer = "Masa kecil",
        audioToSpeak = "童年",
        pictureOptions = listOf(
            PictureOption("u77_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u77_s5_p2_q3_pc1_opt3", "Masa kecil", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u77_s5_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u77_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u77_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s5_p2_m3_1", "童年", "tóngnián", "Masa kecil"),
            MatchPairItem("u77_s5_p2_m3_2", "活泼", "huópō", "Lincah / ceria"),
            MatchPairItem("u77_s5_p2_m3_3", "鼓励", "gǔlì", "Menyemangati / mendorong")
        )
    ),

    Exercise(
        id = "u77_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lincah / ceria",
        sentenceWithBlank = "活泼 (________)",
        targetHanzi = "活泼",
        targetPinyin = "huópō",
        correctAnswer = "huopo",
        keyboardKeys = listOf("h", "u", "o", "p", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "活泼"
    ),

    Exercise(
        id = "u77_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyemangati / mendorong",
        sentenceWithBlank = "鼓励 (________)",
        targetHanzi = "鼓励",
        targetPinyin = "gǔlì",
        correctAnswer = "guli",
        keyboardKeys = listOf("g", "u", "l", "i", "a", "e", "o", "n", "h", "s", "t", "m"),
        audioToSpeak = "鼓励"
    ),

    Exercise(
        id = "u77_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 怀念 我的 童年。",
        targetPinyin = "Wǒ hěn huáiniàn wǒde tóngnián.",
        targetTranslation = "Saya sangat merindukan masa kecil saya.",
        correctAnswer = "Saya sangat merindukan masa kecil saya.",
        audioToSpeak = "我很怀念我的童年。",
        options = listOf(
            "Saya sangat merindukan masa kecil saya.",
            "Di sini semuanya baik-baik saja.",
            "Contoh ini sangat jelas.",
            "Saya suka buah, misalnya apel."
        )
    ),

    Exercise(
        id = "u77_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "父母 的 鼓励 让 我 很开心。",
        targetPinyin = "Fùmǔ de gǔlì ràng wǒ hěnkāixīn.",
        targetTranslation = "Semangat dari orang tua membuat saya sangat senang.",
        correctAnswer = "Semangat dari orang tua membuat saya sangat senang.",
        illustrationRes = 0,
        audioToSpeak = "父母的鼓励让我很开心。",
        options = listOf(
            "Semangat dari orang tua membuat saya sangat senang.",
            "Saya sangat merindukan masa kecil saya.",
            "Maaf, saya sudah mengganggumu.",
            "Saya hanya bercanda."
        )
    ),

    Exercise(
        id = "u77_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat merindukan masa kecil saya.",
        targetHanzi = "我 很 怀念 我的 童年。",
        targetPinyin = "Wǒ hěn huáiniàn wǒde tóngnián.",
        wordChips = listOf("怀念:huáiniàn", "童年。:tóngnián.", "我:Wǒ", "我的:wǒde", "很:hěn"),
        correctAnswer = "我,很,怀念,我的,童年。",
        illustrationRes = 0,
        audioToSpeak = "我很怀念我的童年。"
    ),

    Exercise(
        id = "u77_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semangat dari orang tua membuat saya sangat senang.",
        targetHanzi = "父母 的 鼓励 让 我 很开心。",
        targetPinyin = "Fùmǔ de gǔlì ràng wǒ hěnkāixīn.",
        wordChips = listOf("很开心。:hěnkāixīn.", "的:de", "让:ràng", "我:wǒ", "父母:Fùmǔ", "鼓励:gǔlì"),
        correctAnswer = "父母,的,鼓励,让,我,很开心。",
        audioToSpeak = "父母的鼓励让我很开心。"
    )
)
