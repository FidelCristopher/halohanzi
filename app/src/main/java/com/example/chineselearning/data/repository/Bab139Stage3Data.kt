package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab139Stage3Part1Exercises = listOf(
    Exercise(
        id = "u139_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我有一只宠物。",
        targetPinyin = "Wǒ yǒu yīzhī chǒngwù.",
        targetTranslation = "Saya punya seekor hewan peliharaan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "宠物。:chǒngwù.", "我:Wǒ", "一只:yīzhī"),
        correctAnswer = "我,有,一只,宠物。",
        audioToSpeak = "我有一只宠物。"
    ),
    Exercise(
        id = "u139_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "草里有蛇。",
        targetPinyin = "Cǎo lǐ yǒu shé.",
        targetTranslation = "Di dalam rumput ada ular.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "草:Cǎo", "蛇。:shé.", "有:yǒu"),
        correctAnswer = "草,里,有,蛇。",
        audioToSpeak = "草里有蛇。"
    ),
    Exercise(
        id = "u139_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我有一只宠物。",
        targetPinyin = "Wǒ yǒu yīzhī chǒngwù.",
        targetTranslation = "Saya punya seekor hewan peliharaan.",
        sentenceWithBlank = "____ 有 一只 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "宠物。:chǒngwù.", "有:yǒu", "一只:yīzhī"),
        correctAnswer = "我,宠物。",
        audioToSpeak = "我有一只宠物。"
    ),
    Exercise(
        id = "u139_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "草里有蛇。",
        targetPinyin = "Cǎo lǐ yǒu shé.",
        targetTranslation = "Di dalam rumput ada ular.",
        sentenceWithBlank = "____ 里 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("草:Cǎo", "蛇。:shé.", "里:lǐ", "有:yǒu"),
        correctAnswer = "草,蛇。",
        audioToSpeak = "草里有蛇。"
    ),
    Exercise(
        id = "u139_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宠物",
        targetPinyin = "chǒngwù",
        targetTranslation = "hewan peliharaan",
        correctAnswer = "hewan peliharaan",
        audioToSpeak = "宠物",
        pictureOptions = listOf(
            PictureOption("u139_s3_p1_opt1_1", "hewan peliharaan", "", R.drawable.art_nature_bird, true),
            PictureOption("u139_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u139_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u139_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u139_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛇",
        targetPinyin = "shé",
        targetTranslation = "ular",
        correctAnswer = "ular",
        audioToSpeak = "蛇",
        pictureOptions = listOf(
            PictureOption("u139_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u139_s3_p1_opt2_1", "ular", "", R.drawable.art_cal_today, true),
            PictureOption("u139_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u139_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灵活",
        targetPinyin = "línghuó",
        targetTranslation = "lincah, gesit, fleksibel",
        correctAnswer = "lincah, gesit, fleksibel",
        audioToSpeak = "灵活",
        pictureOptions = listOf(
            PictureOption("u139_s3_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s3_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s3_p1_q3_pc1_opt4", "lincah, gesit, fleksibel", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u139_s3_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u139_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s3_p1_m3_1", "宠物", "chǒngwù", "hewan peliharaan"),
            MatchPairItem("u139_s3_p1_m3_2", "蛇", "shé", "ular"),
            MatchPairItem("u139_s3_p1_m3_3", "灵活", "línghuó", "lincah, gesit, fleksibel")
        )
    ),

    Exercise(
        id = "u139_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hewan peliharaan",
        sentenceWithBlank = "宠物 (________)",
        targetHanzi = "宠物",
        targetPinyin = "chǒngwù",
        correctAnswer = "chongwu",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "w", "u", "a", "e", "i", "s", "t"),
        audioToSpeak = "宠物"
    ),

    Exercise(
        id = "u139_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ular",
        sentenceWithBlank = "蛇 (________)",
        targetHanzi = "蛇",
        targetPinyin = "shé",
        correctAnswer = "she",
        keyboardKeys = listOf("s", "h", "e", "a", "i", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "蛇"
    ),

    Exercise(
        id = "u139_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 有 一只 宠物。",
        targetPinyin = "Wǒ yǒu yīzhī chǒngwù.",
        targetTranslation = "Saya punya seekor hewan peliharaan.",
        correctAnswer = "Saya punya seekor hewan peliharaan.",
        audioToSpeak = "我有一只宠物。",
        options = listOf(
            "Saya punya seekor hewan peliharaan.",
            "Burung kecil suka makan serangga di pohon.",
            "Di dalam rumput ada ular.",
            "Gerakan kucing kecil ini sangat lincah."
        )
    ),

    Exercise(
        id = "u139_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "草 里 有 蛇。",
        targetPinyin = "Cǎo lǐ yǒu shé.",
        targetTranslation = "Di dalam rumput ada ular.",
        correctAnswer = "Di dalam rumput ada ular.",
        illustrationRes = 0,
        audioToSpeak = "草里有蛇。",
        options = listOf(
            "Di dalam rumput ada ular.",
            "Masalah ini selalu ada.",
            "Dia bercerita dengan sangat hidup.",
            "Ini adalah fenomena alam yang umum."
        )
    ),

    Exercise(
        id = "u139_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya punya seekor hewan peliharaan.",
        targetHanzi = "我 有 一只 宠物。",
        targetPinyin = "Wǒ yǒu yīzhī chǒngwù.",
        wordChips = listOf("有:yǒu", "宠物。:chǒngwù.", "我:Wǒ", "一只:yīzhī"),
        correctAnswer = "我,有,一只,宠物。",
        illustrationRes = 0,
        audioToSpeak = "我有一只宠物。"
    ),

    Exercise(
        id = "u139_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam rumput ada ular.",
        targetHanzi = "草 里 有 蛇。",
        targetPinyin = "Cǎo lǐ yǒu shé.",
        wordChips = listOf("里:lǐ", "草:Cǎo", "蛇。:shé.", "有:yǒu"),
        correctAnswer = "草,里,有,蛇。",
        audioToSpeak = "草里有蛇。"
    )
)

val bab139Stage3Part2Exercises = listOf(
    Exercise(
        id = "u139_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛇",
        targetPinyin = "shé",
        targetTranslation = "ular",
        correctAnswer = "ular",
        audioToSpeak = "蛇",
        pictureOptions = listOf(
            PictureOption("u139_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u139_s3_p2_opt1_1", "ular", "", R.drawable.art_calendar_clock, true),
            PictureOption("u139_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u139_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u139_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灵活",
        targetPinyin = "línghuó",
        targetTranslation = "lincah, gesit, fleksibel",
        correctAnswer = "lincah, gesit, fleksibel",
        audioToSpeak = "灵活",
        pictureOptions = listOf(
            PictureOption("u139_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s3_p2_opt2_1", "lincah, gesit, fleksibel", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u139_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u139_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宠物",
        targetPinyin = "chǒngwù",
        targetTranslation = "hewan peliharaan",
        correctAnswer = "hewan peliharaan",
        audioToSpeak = "宠物",
        pictureOptions = listOf(
            PictureOption("u139_s3_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u139_s3_p2_q3_pc1_opt2", "hewan peliharaan", "", R.drawable.art_nature_bird, true),
            PictureOption("u139_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u139_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u139_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s3_p2_m3_1", "宠物", "chǒngwù", "hewan peliharaan"),
            MatchPairItem("u139_s3_p2_m3_2", "蛇", "shé", "ular"),
            MatchPairItem("u139_s3_p2_m3_3", "灵活", "línghuó", "lincah, gesit, fleksibel")
        )
    ),

    Exercise(
        id = "u139_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ular",
        sentenceWithBlank = "蛇 (________)",
        targetHanzi = "蛇",
        targetPinyin = "shé",
        correctAnswer = "she",
        keyboardKeys = listOf("s", "h", "e", "a", "i", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "蛇"
    ),

    Exercise(
        id = "u139_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lincah, gesit, fleksibel",
        sentenceWithBlank = "灵活 (________)",
        targetHanzi = "灵活",
        targetPinyin = "línghuó",
        correctAnswer = "linghuo",
        keyboardKeys = listOf("l", "i", "n", "g", "h", "u", "o", "a", "e", "s", "t", "m"),
        audioToSpeak = "灵活"
    ),

    Exercise(
        id = "u139_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这只 小猫 的 动作 很 灵活。",
        targetPinyin = "Zhèzhī xiǎomāo de dòngzuò hěn línghuó.",
        targetTranslation = "Gerakan kucing kecil ini sangat lincah.",
        correctAnswer = "Gerakan kucing kecil ini sangat lincah.",
        audioToSpeak = "这只小猫的动作很灵活。",
        options = listOf(
            "Gerakan kucing kecil ini sangat lincah.",
            "Saya punya seekor hewan peliharaan.",
            "Di dalam rumput ada ular.",
            "Banyak anak muda suka memelihara hewan peliharaan."
        )
    ),

    Exercise(
        id = "u139_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 年轻人 喜欢 养 宠物。",
        targetPinyin = "Hěnduō niánqīngrén xǐhuan yǎng chǒngwù.",
        targetTranslation = "Banyak anak muda suka memelihara hewan peliharaan.",
        correctAnswer = "Banyak anak muda suka memelihara hewan peliharaan.",
        illustrationRes = 0,
        audioToSpeak = "很多年轻人喜欢养宠物。",
        options = listOf(
            "Banyak anak muda suka memelihara hewan peliharaan.",
            "Dia bercerita dengan sangat hidup.",
            "Ini adalah fenomena alam yang umum.",
            "Buku ini ditulis dengan sangat hidup."
        )
    ),

    Exercise(
        id = "u139_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gerakan kucing kecil ini sangat lincah.",
        targetHanzi = "这只 小猫 的 动作 很 灵活。",
        targetPinyin = "Zhèzhī xiǎomāo de dòngzuò hěn línghuó.",
        wordChips = listOf("很:hěn", "动作:dòngzuò", "的:de", "小猫:xiǎomāo", "这只:Zhèzhī", "灵活。:línghuó."),
        correctAnswer = "这只,小猫,的,动作,很,灵活。",
        illustrationRes = 0,
        audioToSpeak = "这只小猫的动作很灵活。"
    ),

    Exercise(
        id = "u139_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak anak muda suka memelihara hewan peliharaan.",
        targetHanzi = "很多 年轻人 喜欢 养 宠物。",
        targetPinyin = "Hěnduō niánqīngrén xǐhuan yǎng chǒngwù.",
        wordChips = listOf("宠物。:chǒngwù.", "养:yǎng", "喜欢:xǐhuan", "很多:Hěnduō", "年轻人:niánqīngrén"),
        correctAnswer = "很多,年轻人,喜欢,养,宠物。",
        audioToSpeak = "很多年轻人喜欢养宠物。"
    )
)
