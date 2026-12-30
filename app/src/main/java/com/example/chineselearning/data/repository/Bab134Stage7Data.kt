package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab134Stage7Part1Exercises = listOf(
    Exercise(
        id = "u134_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶正在浇花。",
        targetPinyin = "Nǎinai zhèngzài jiāo huā.",
        targetTranslation = "Nenek sedang menyiram bunga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正在:zhèngzài", "浇:jiāo", "奶奶:Nǎinai", "花。:huā."),
        correctAnswer = "奶奶,正在,浇,花。",
        audioToSpeak = "奶奶正在浇花。"
    ),
    Exercise(
        id = "u134_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我给你冲杯茶。",
        targetPinyin = "Wǒgěi nǐ chōng bēi chá.",
        targetTranslation = "Saya seduhkan secangkir teh untukmu.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("杯:bēi", "冲:chōng", "我给:Wǒgěi", "茶。:chá.", "你:nǐ"),
        correctAnswer = "我给,你,冲,杯,茶。",
        audioToSpeak = "我给你冲杯茶。"
    ),
    Exercise(
        id = "u134_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶正在浇花。",
        targetPinyin = "Nǎinai zhèngzài jiāo huā.",
        targetTranslation = "Nenek sedang menyiram bunga.",
        sentenceWithBlank = "____ 正在 浇 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "花。:huā.", "正在:zhèngzài", "浇:jiāo"),
        correctAnswer = "奶奶,花。",
        audioToSpeak = "奶奶正在浇花。"
    ),
    Exercise(
        id = "u134_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我给你冲杯茶。",
        targetPinyin = "Wǒgěi nǐ chōng bēi chá.",
        targetTranslation = "Saya seduhkan secangkir teh untukmu.",
        sentenceWithBlank = "____ 你 冲 杯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我给:Wǒgěi", "茶。:chá.", "杯:bēi", "冲:chōng"),
        correctAnswer = "我给,茶。",
        audioToSpeak = "我给你冲杯茶。"
    ),
    Exercise(
        id = "u134_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浇",
        targetPinyin = "jiāo",
        targetTranslation = "menyiram",
        correctAnswer = "menyiram",
        audioToSpeak = "浇",
        pictureOptions = listOf(
            PictureOption("u134_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s7_p1_opt1_1", "menyiram", "", R.drawable.art_weather_rain, true),
            PictureOption("u134_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u134_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        targetTranslation = "menyeduh, membilas",
        correctAnswer = "menyeduh, membilas",
        audioToSpeak = "冲",
        pictureOptions = listOf(
            PictureOption("u134_s7_p1_opt2_2", "teh", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u134_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u134_s7_p1_opt2_1", "menyeduh, membilas", "", R.drawable.art_food_tea, true)
        )
    ),

    Exercise(
        id = "u134_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s7_p1_m3_1", "浇", "jiāo", "menyiram"),
            MatchPairItem("u134_s7_p1_m3_2", "冲", "chōng", "menyeduh, membilas")
        )
    ),

    Exercise(
        id = "u134_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyiram",
        sentenceWithBlank = "浇 (________)",
        targetHanzi = "浇",
        targetPinyin = "jiāo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "浇"
    ),

    Exercise(
        id = "u134_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeduh, membilas",
        sentenceWithBlank = "冲 (________)",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        correctAnswer = "chong",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "冲"
    ),

    Exercise(
        id = "u134_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 正在 浇 花。",
        targetPinyin = "Nǎinai zhèngzài jiāo huā.",
        targetTranslation = "Nenek sedang menyiram bunga.",
        correctAnswer = "Nenek sedang menyiram bunga.",
        audioToSpeak = "奶奶正在浇花。",
        options = listOf(
            "Nenek sedang menyiram bunga.",
            "Kakek sering bercerita tentang masa lalu di era itu.",
            "Kehidupan masyarakat biasa makin lama makin baik.",
            "Usaha keras bisa mengubah takdir."
        )
    ),

    Exercise(
        id = "u134_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我给 你 冲 杯 茶。",
        targetPinyin = "Wǒgěi nǐ chōng bēi chá.",
        targetTranslation = "Saya seduhkan secangkir teh untukmu.",
        correctAnswer = "Saya seduhkan secangkir teh untukmu.",
        illustrationRes = 0,
        audioToSpeak = "我给你冲杯茶。",
        options = listOf(
            "Saya seduhkan secangkir teh untukmu.",
            "Kakak laki-laki mahir bermain gitar dan suka bernyanyi.",
            "Nenek sedang menyiram bunga.",
            "Setiap pagi ingat untuk menyiram bunga di balkon."
        )
    ),

    Exercise(
        id = "u134_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek sedang menyiram bunga.",
        targetHanzi = "奶奶 正在 浇 花。",
        targetPinyin = "Nǎinai zhèngzài jiāo huā.",
        wordChips = listOf("正在:zhèngzài", "浇:jiāo", "奶奶:Nǎinai", "花。:huā."),
        correctAnswer = "奶奶,正在,浇,花。",
        illustrationRes = 0,
        audioToSpeak = "奶奶正在浇花。"
    ),

    Exercise(
        id = "u134_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya seduhkan secangkir teh untukmu.",
        targetHanzi = "我给 你 冲 杯 茶。",
        targetPinyin = "Wǒgěi nǐ chōng bēi chá.",
        wordChips = listOf("杯:bēi", "冲:chōng", "我给:Wǒgěi", "茶。:chá.", "你:nǐ"),
        correctAnswer = "我给,你,冲,杯,茶。",
        audioToSpeak = "我给你冲杯茶。"
    )
)

val bab134Stage7Part2Exercises = listOf(
    Exercise(
        id = "u134_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        targetTranslation = "menyeduh, membilas",
        correctAnswer = "menyeduh, membilas",
        audioToSpeak = "冲",
        pictureOptions = listOf(
            PictureOption("u134_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u134_s7_p2_opt1_1", "menyeduh, membilas", "", R.drawable.art_food_tea, true),
            PictureOption("u134_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u134_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浇",
        targetPinyin = "jiāo",
        targetTranslation = "menyiram",
        correctAnswer = "menyiram",
        audioToSpeak = "浇",
        pictureOptions = listOf(
            PictureOption("u134_s7_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s7_p2_q2_pc1_opt1", "menyiram", "", R.drawable.art_weather_rain, true),
            PictureOption("u134_s7_p2_q2_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u134_s7_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u134_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s7_p2_m2_1", "浇", "jiāo", "menyiram"),
            MatchPairItem("u134_s7_p2_m2_2", "冲", "chōng", "menyeduh, membilas")
        )
    ),

    Exercise(
        id = "u134_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeduh, membilas",
        sentenceWithBlank = "冲 (________)",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        correctAnswer = "chong",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "冲"
    ),

    Exercise(
        id = "u134_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天早上 都要 记得给 阳台 的花 浇水。",
        targetPinyin = "Měitiānzǎoshang dōuyào jìdegěi yángtái dehuā jiāoshuǐ.",
        targetTranslation = "Setiap pagi ingat untuk menyiram bunga di balkon.",
        correctAnswer = "Setiap pagi ingat untuk menyiram bunga di balkon.",
        audioToSpeak = "每天早上都要记得给阳台的花浇水。",
        options = listOf(
            "Setiap pagi ingat untuk menyiram bunga di balkon.",
            "Kehidupan masyarakat biasa makin lama makin baik.",
            "Usaha keras bisa mengubah takdir.",
            "Dokter segera mengoperasi dan menyelamatkan nyawanya."
        )
    ),

    Exercise(
        id = "u134_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "运动 完后 冲个 热水澡 真 舒服。",
        targetPinyin = "Yùndòng wánhòu chōnggè rèshuǐzǎo zhēn shūfu.",
        targetTranslation = "Setelah olahraga mandi air hangat sungguh nyaman.",
        correctAnswer = "Setelah olahraga mandi air hangat sungguh nyaman.",
        illustrationRes = 0,
        audioToSpeak = "运动完后冲个热水澡真舒服。",
        options = listOf(
            "Setelah olahraga mandi air hangat sungguh nyaman.",
            "Nenek sedang menyiram bunga.",
            "Saya seduhkan secangkir teh untukmu.",
            "Setiap pagi ingat untuk menyiram bunga di balkon."
        )
    ),

    Exercise(
        id = "u134_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi ingat untuk menyiram bunga di balkon.",
        targetHanzi = "每天早上 都要 记得给 阳台 的花 浇水。",
        targetPinyin = "Měitiānzǎoshang dōuyào jìdegěi yángtái dehuā jiāoshuǐ.",
        wordChips = listOf("记得给:jìdegěi", "浇水。:jiāoshuǐ.", "都要:dōuyào", "阳台:yángtái", "的花:dehuā", "每天早上:Měitiānzǎoshang"),
        correctAnswer = "每天早上,都要,记得给,阳台,的花,浇水。",
        illustrationRes = 0,
        audioToSpeak = "每天早上都要记得给阳台的花浇水。"
    ),

    Exercise(
        id = "u134_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah olahraga mandi air hangat sungguh nyaman.",
        targetHanzi = "运动 完后 冲个 热水澡 真 舒服。",
        targetPinyin = "Yùndòng wánhòu chōnggè rèshuǐzǎo zhēn shūfu.",
        wordChips = listOf("冲个:chōnggè", "真:zhēn", "运动:Yùndòng", "完后:wánhòu", "舒服。:shūfu.", "热水澡:rèshuǐzǎo"),
        correctAnswer = "运动,完后,冲个,热水澡,真,舒服。",
        audioToSpeak = "运动完后冲个热水澡真舒服。"
    )
)
