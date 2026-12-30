package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab223Stage6Part1Exercises = listOf(
    Exercise(
        id = "u223_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "填写紧急联系人时可以写直系亲属",
        targetPinyin = "Tiánxiě jǐnjí liánxìrén shí kěyǐ xiě zhíxì qīnshǔ",
        targetTranslation = "Saat mengisi kontak darurat bisa tulis kerabat dekat.",
        dialogueSpeakerText = "请问你属什么我属龙",
        dialogueSpeakerPinyin = "Qǐngwèn nǐ shǔ shénme wǒ shǔ lóng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("可以:kěyǐ", "亲属:qīnshǔ", "时:shí", "写:xiě", "填写:Tiánxiě", "紧急:jǐnjí", "直系:zhíxì", "联系人:liánxìrén"),
        correctAnswer = "填写,紧急,联系人,时,可以,写,直系,亲属",
        audioToSpeak = "填写紧急联系人时可以写直系亲属"
    ),
    Exercise(
        id = "u223_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问你属什么我属龙",
        targetPinyin = "Qǐngwèn nǐ shǔ shénme wǒ shǔ lóng",
        targetTranslation = "Permisi shio kamu apa? Saya bershio naga.",
        dialogueSpeakerText = "填写紧急联系人时可以写直系亲属",
        dialogueSpeakerPinyin = "Tiánxiě jǐnjí liánxìrén shí kěyǐ xiě zhíxì qīnshǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("什么:shénme", "请问:Qǐngwèn", "属:shǔ", "我:wǒ", "属:shǔ", "龙:lóng", "你:nǐ"),
        correctAnswer = "请问,你,属,什么,我,属,龙",
        audioToSpeak = "请问你属什么我属龙"
    ),
    Exercise(
        id = "u223_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "填写紧急联系人时可以写直系亲属",
        targetPinyin = "Tiánxiě jǐnjí liánxìrén shí kěyǐ xiě zhíxì qīnshǔ",
        targetTranslation = "Saat mengisi kontak darurat bisa tulis kerabat dekat.",
        sentenceWithBlank = "____ 紧急 联系人 时 可以 写 直系 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("填写:Tiánxiě", "亲属:qīnshǔ", "可以:kěyǐ", "时:shí"),
        correctAnswer = "填写,亲属",
        audioToSpeak = "填写紧急联系人时可以写直系亲属"
    ),
    Exercise(
        id = "u223_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问你属什么我属龙",
        targetPinyin = "Qǐngwèn nǐ shǔ shénme wǒ shǔ lóng",
        targetTranslation = "Permisi shio kamu apa? Saya bershio naga.",
        sentenceWithBlank = "____ 你 属 什么 我 属 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "龙:lóng", "什么:shénme", "属:shǔ"),
        correctAnswer = "请问,龙",
        audioToSpeak = "请问你属什么我属龙"
    ),
    Exercise(
        id = "u223_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲属",
        targetPinyin = "qīnshǔ",
        targetTranslation = "kerabat / sanak saudara",
        correctAnswer = "kerabat / sanak saudara",
        audioToSpeak = "亲属",
        pictureOptions = listOf(
            PictureOption("u223_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u223_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u223_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u223_s6_p1_opt1_1", "kerabat / sanak saudara", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u223_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "属",
        targetPinyin = "shǔ",
        targetTranslation = "bershio / termasuk golongan",
        correctAnswer = "bershio / termasuk golongan",
        audioToSpeak = "属",
        pictureOptions = listOf(
            PictureOption("u223_s6_p1_opt2_1", "bershio / termasuk golongan", "", R.drawable.art_pos_in, true),
            PictureOption("u223_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u223_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u223_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u223_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "袖子",
        targetPinyin = "xiùzi",
        targetTranslation = "lengan baju",
        correctAnswer = "lengan baju",
        audioToSpeak = "袖子",
        pictureOptions = listOf(
            PictureOption("u223_s6_p1_q3_pc1_opt1", "lengan baju", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u223_s6_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u223_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u223_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u223_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s6_p1_m3_1", "亲属", "qīnshǔ", "kerabat / sanak saudara"),
            MatchPairItem("u223_s6_p1_m3_2", "属", "shǔ", "bershio / termasuk golongan"),
            MatchPairItem("u223_s6_p1_m3_3", "袖子", "xiùzi", "lengan baju")
        )
    ),

    Exercise(
        id = "u223_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerabat / sanak saudara",
        sentenceWithBlank = "亲属 (________)",
        targetHanzi = "亲属",
        targetPinyin = "qīnshǔ",
        correctAnswer = "qinshu",
        keyboardKeys = listOf("q", "i", "n", "s", "h", "u", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "亲属"
    ),

    Exercise(
        id = "u223_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bershio / termasuk golongan",
        sentenceWithBlank = "属 (________)",
        targetHanzi = "属",
        targetPinyin = "shǔ",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "属"
    ),

    Exercise(
        id = "u223_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "填写 紧急 联系人 时 可以 写 直系 亲属",
        targetPinyin = "Tiánxiě jǐnjí liánxìrén shí kěyǐ xiě zhíxì qīnshǔ",
        targetTranslation = "Saat mengisi kontak darurat bisa tulis kerabat dekat.",
        correctAnswer = "Saat mengisi kontak darurat bisa tulis kerabat dekat.",
        audioToSpeak = "填写紧急联系人时可以写直系亲属",
        options = listOf(
            "Saat mengisi kontak darurat bisa tulis kerabat dekat.",
            "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
            "Menghadapi promo diskon kita harus tetap berbelanja rasional.",
            "Buku ini menginspirasi saya memikirkan ulang tujuan hidup."
        )
    ),

    Exercise(
        id = "u223_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请问 你 属 什么 我 属 龙",
        targetPinyin = "Qǐngwèn nǐ shǔ shénme wǒ shǔ lóng",
        targetTranslation = "Permisi shio kamu apa? Saya bershio naga.",
        correctAnswer = "Permisi shio kamu apa? Saya bershio naga.",
        illustrationRes = 0,
        audioToSpeak = "请问你属什么我属龙",
        options = listOf(
            "Permisi shio kamu apa? Saya bershio naga.",
            "Saat mengisi kontak darurat bisa tulis kerabat dekat.",
            "Sebelum cuci tangan ingat gulung lengan kemeja.",
            "Lengan sweter ini sedikit agak panjang."
        )
    ),

    Exercise(
        id = "u223_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mengisi kontak darurat bisa tulis kerabat dekat.",
        targetHanzi = "填写 紧急 联系人 时 可以 写 直系 亲属",
        targetPinyin = "Tiánxiě jǐnjí liánxìrén shí kěyǐ xiě zhíxì qīnshǔ",
        wordChips = listOf("可以:kěyǐ", "亲属:qīnshǔ", "时:shí", "写:xiě", "填写:Tiánxiě", "紧急:jǐnjí", "直系:zhíxì", "联系人:liánxìrén"),
        correctAnswer = "填写,紧急,联系人,时,可以,写,直系,亲属",
        illustrationRes = 0,
        audioToSpeak = "填写紧急联系人时可以写直系亲属"
    ),

    Exercise(
        id = "u223_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permisi shio kamu apa? Saya bershio naga.",
        targetHanzi = "请问 你 属 什么 我 属 龙",
        targetPinyin = "Qǐngwèn nǐ shǔ shénme wǒ shǔ lóng",
        wordChips = listOf("什么:shénme", "请问:Qǐngwèn", "属:shǔ", "我:wǒ", "属:shǔ", "龙:lóng", "你:nǐ"),
        correctAnswer = "请问,你,属,什么,我,属,龙",
        audioToSpeak = "请问你属什么我属龙"
    )
)

val bab223Stage6Part2Exercises = listOf(
    Exercise(
        id = "u223_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "属",
        targetPinyin = "shǔ",
        targetTranslation = "bershio / termasuk golongan",
        correctAnswer = "bershio / termasuk golongan",
        audioToSpeak = "属",
        pictureOptions = listOf(
            PictureOption("u223_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u223_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u223_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u223_s6_p2_opt1_1", "bershio / termasuk golongan", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u223_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "袖子",
        targetPinyin = "xiùzi",
        targetTranslation = "lengan baju",
        correctAnswer = "lengan baju",
        audioToSpeak = "袖子",
        pictureOptions = listOf(
            PictureOption("u223_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u223_s6_p2_opt2_3", "kemeja", "", R.drawable.art_food_cake, false),
            PictureOption("u223_s6_p2_opt2_1", "lengan baju", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u223_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u223_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲属",
        targetPinyin = "qīnshǔ",
        targetTranslation = "kerabat / sanak saudara",
        correctAnswer = "kerabat / sanak saudara",
        audioToSpeak = "亲属",
        pictureOptions = listOf(
            PictureOption("u223_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u223_s6_p2_q3_pc1_opt2", "kerabat / sanak saudara", "", R.drawable.art_two_friends, true),
            PictureOption("u223_s6_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u223_s6_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u223_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s6_p2_m3_1", "亲属", "qīnshǔ", "kerabat / sanak saudara"),
            MatchPairItem("u223_s6_p2_m3_2", "属", "shǔ", "bershio / termasuk golongan"),
            MatchPairItem("u223_s6_p2_m3_3", "袖子", "xiùzi", "lengan baju")
        )
    ),

    Exercise(
        id = "u223_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bershio / termasuk golongan",
        sentenceWithBlank = "属 (________)",
        targetHanzi = "属",
        targetPinyin = "shǔ",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "属"
    ),

    Exercise(
        id = "u223_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lengan baju",
        sentenceWithBlank = "袖子 (________)",
        targetHanzi = "袖子",
        targetPinyin = "xiùzi",
        correctAnswer = "xiuzi",
        keyboardKeys = listOf("x", "i", "u", "z", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "袖子"
    ),

    Exercise(
        id = "u223_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "洗手 前 记得 把 衬衫 袖子 挽 起来",
        targetPinyin = "Xǐshǒu qián jìde bǎ chènshān xiùzi wǎn qǐlái",
        targetTranslation = "Sebelum cuci tangan ingat gulung lengan kemeja.",
        correctAnswer = "Sebelum cuci tangan ingat gulung lengan kemeja.",
        audioToSpeak = "洗手前记得把衬衫袖子挽起来",
        options = listOf(
            "Sebelum cuci tangan ingat gulung lengan kemeja.",
            "Menghadapi promo diskon kita harus tetap berbelanja rasional.",
            "Buku ini menginspirasi saya memikirkan ulang tujuan hidup.",
            "Sering mengerjakan soal logika membuat otak tetap gesit."
        )
    ),

    Exercise(
        id = "u223_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 毛衣 的 袖子 稍微 有点 长",
        targetPinyin = "Zhè jiàn máoyī de xiùzi shāowēi yǒudiǎn cháng",
        targetTranslation = "Lengan sweter ini sedikit agak panjang.",
        correctAnswer = "Lengan sweter ini sedikit agak panjang.",
        illustrationRes = 0,
        audioToSpeak = "这件毛衣的袖子稍微有点长",
        options = listOf(
            "Lengan sweter ini sedikit agak panjang.",
            "Permisi shio kamu apa? Saya bershio naga.",
            "Sebelum cuci tangan ingat gulung lengan kemeja.",
            "Singa jantan di kebun binatang tampak sangat gagah."
        )
    ),

    Exercise(
        id = "u223_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum cuci tangan ingat gulung lengan kemeja.",
        targetHanzi = "洗手 前 记得 把 衬衫 袖子 挽 起来",
        targetPinyin = "Xǐshǒu qián jìde bǎ chènshān xiùzi wǎn qǐlái",
        wordChips = listOf("把:bǎ", "挽:wǎn", "洗手:Xǐshǒu", "袖子:xiùzi", "记得:jìde", "衬衫:chènshān", "前:qián", "起来:qǐlái"),
        correctAnswer = "洗手,前,记得,把,衬衫,袖子,挽,起来",
        illustrationRes = 0,
        audioToSpeak = "洗手前记得把衬衫袖子挽起来"
    ),

    Exercise(
        id = "u223_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lengan sweter ini sedikit agak panjang.",
        targetHanzi = "这 件 毛衣 的 袖子 稍微 有点 长",
        targetPinyin = "Zhè jiàn máoyī de xiùzi shāowēi yǒudiǎn cháng",
        wordChips = listOf("稍微:shāowēi", "的:de", "这:Zhè", "件:jiàn", "长:cháng", "有点:yǒudiǎn", "毛衣:máoyī", "袖子:xiùzi"),
        correctAnswer = "这,件,毛衣,的,袖子,稍微,有点,长",
        audioToSpeak = "这件毛衣的袖子稍微有点长"
    )
)
