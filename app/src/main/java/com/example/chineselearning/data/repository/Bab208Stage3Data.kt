package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab208Stage3Part1Exercises = listOf(
    Exercise(
        id = "u208_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我嗓子发炎了说话有点疼",
        targetPinyin = "Wǒ sǎngzi fāyán le shuōhuà yǒudiǎn téng",
        targetTranslation = "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
        dialogueSpeakerText = "按时吃消炎药炎症很快就会消退",
        dialogueSpeakerPinyin = "Ànshí chī xiāoyányào yánzhèng hěnkuài jiù huì xiāotuì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有点:yǒudiǎn", "说话:shuōhuà", "我:Wǒ", "嗓子:sǎngzi", "了:le", "发炎:fāyán", "疼:téng"),
        correctAnswer = "我,嗓子,发炎,了,说话,有点,疼",
        audioToSpeak = "我嗓子发炎了说话有点疼"
    ),
    Exercise(
        id = "u208_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "按时吃消炎药炎症很快就会消退",
        targetPinyin = "Ànshí chī xiāoyányào yánzhèng hěnkuài jiù huì xiāotuì",
        targetTranslation = "Minum obat antiradang tepat waktu peradangan cepat mereda.",
        dialogueSpeakerText = "我嗓子发炎了说话有点疼",
        dialogueSpeakerPinyin = "Wǒ sǎngzi fāyán le shuōhuà yǒudiǎn téng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:chī", "会:huì", "消炎药:xiāoyányào", "很快:hěnkuài", "消退:xiāotuì", "按时:Ànshí", "炎症:yánzhèng", "就:jiù"),
        correctAnswer = "按时,吃,消炎药,炎症,很快,就,会,消退",
        audioToSpeak = "按时吃消炎药炎症很快就会消退"
    ),
    Exercise(
        id = "u208_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我嗓子发炎了说话有点疼",
        targetPinyin = "Wǒ sǎngzi fāyán le shuōhuà yǒudiǎn téng",
        targetTranslation = "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
        sentenceWithBlank = "____ 嗓子 发炎 了 说话 有点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "疼:téng", "有点:yǒudiǎn", "说话:shuōhuà"),
        correctAnswer = "我,疼",
        audioToSpeak = "我嗓子发炎了说话有点疼"
    ),
    Exercise(
        id = "u208_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "按时吃消炎药炎症很快就会消退",
        targetPinyin = "Ànshí chī xiāoyányào yánzhèng hěnkuài jiù huì xiāotuì",
        targetTranslation = "Minum obat antiradang tepat waktu peradangan cepat mereda.",
        sentenceWithBlank = "____ 吃 消炎药 炎症 很快 就 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("按时:Ànshí", "消退:xiāotuì", "吃:chī", "会:huì"),
        correctAnswer = "按时,消退",
        audioToSpeak = "按时吃消炎药炎症很快就会消退"
    ),
    Exercise(
        id = "u208_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发炎",
        targetPinyin = "fāyán",
        targetTranslation = "meradang",
        correctAnswer = "meradang",
        audioToSpeak = "发炎",
        pictureOptions = listOf(
            PictureOption("u208_s3_p1_opt1_1", "meradang", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u208_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u208_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u208_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炎症",
        targetPinyin = "yánzhèng",
        targetTranslation = "peradangan",
        correctAnswer = "peradangan",
        audioToSpeak = "炎症",
        pictureOptions = listOf(
            PictureOption("u208_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u208_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u208_s3_p1_opt2_1", "peradangan", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u208_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肺炎",
        targetPinyin = "fèiyán",
        targetTranslation = "pneumonia / radang paru-paru",
        correctAnswer = "pneumonia / radang paru-paru",
        audioToSpeak = "肺炎",
        pictureOptions = listOf(
            PictureOption("u208_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u208_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u208_s3_p1_q3_pc1_opt1", "pneumonia / radang paru-paru", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s3_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u208_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s3_p1_m3_1", "发炎", "fāyán", "meradang"),
            MatchPairItem("u208_s3_p1_m3_2", "炎症", "yánzhèng", "peradangan"),
            MatchPairItem("u208_s3_p1_m3_3", "肺炎", "fèiyán", "pneumonia / radang paru-paru")
        )
    ),

    Exercise(
        id = "u208_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meradang",
        sentenceWithBlank = "发炎 (________)",
        targetHanzi = "发炎",
        targetPinyin = "fāyán",
        correctAnswer = "fayan",
        keyboardKeys = listOf("f", "a", "y", "n", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "发炎"
    ),

    Exercise(
        id = "u208_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peradangan",
        sentenceWithBlank = "炎症 (________)",
        targetHanzi = "炎症",
        targetPinyin = "yánzhèng",
        correctAnswer = "yanzheng",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "e", "g", "i", "o", "u", "s", "t"),
        audioToSpeak = "炎症"
    ),

    Exercise(
        id = "u208_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 嗓子 发炎 了 说话 有点 疼",
        targetPinyin = "Wǒ sǎngzi fāyán le shuōhuà yǒudiǎn téng",
        targetTranslation = "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
        correctAnswer = "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
        audioToSpeak = "我嗓子发炎了说话有点疼",
        options = listOf(
            "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
            "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
            "Minum obat antiradang tepat waktu peradangan cepat mereda.",
            "Lansia yang flunya berlarut harus waspada menjadi pneumonia."
        )
    ),

    Exercise(
        id = "u208_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "按时 吃 消炎药 炎症 很快 就 会 消退",
        targetPinyin = "Ànshí chī xiāoyányào yánzhèng hěnkuài jiù huì xiāotuì",
        targetTranslation = "Minum obat antiradang tepat waktu peradangan cepat mereda.",
        correctAnswer = "Minum obat antiradang tepat waktu peradangan cepat mereda.",
        illustrationRes = 0,
        audioToSpeak = "按时吃消炎药炎症很快就会消退",
        options = listOf(
            "Minum obat antiradang tepat waktu peradangan cepat mereda.",
            "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
            "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
            "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik."
        )
    ),

    Exercise(
        id = "u208_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
        targetHanzi = "我 嗓子 发炎 了 说话 有点 疼",
        targetPinyin = "Wǒ sǎngzi fāyán le shuōhuà yǒudiǎn téng",
        wordChips = listOf("有点:yǒudiǎn", "说话:shuōhuà", "我:Wǒ", "嗓子:sǎngzi", "了:le", "发炎:fāyán", "疼:téng"),
        correctAnswer = "我,嗓子,发炎,了,说话,有点,疼",
        illustrationRes = 0,
        audioToSpeak = "我嗓子发炎了说话有点疼"
    ),

    Exercise(
        id = "u208_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minum obat antiradang tepat waktu peradangan cepat mereda.",
        targetHanzi = "按时 吃 消炎药 炎症 很快 就 会 消退",
        targetPinyin = "Ànshí chī xiāoyányào yánzhèng hěnkuài jiù huì xiāotuì",
        wordChips = listOf("吃:chī", "会:huì", "消炎药:xiāoyányào", "很快:hěnkuài", "消退:xiāotuì", "按时:Ànshí", "炎症:yánzhèng", "就:jiù"),
        correctAnswer = "按时,吃,消炎药,炎症,很快,就,会,消退",
        audioToSpeak = "按时吃消炎药炎症很快就会消退"
    )
)

val bab208Stage3Part2Exercises = listOf(
    Exercise(
        id = "u208_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炎症",
        targetPinyin = "yánzhèng",
        targetTranslation = "peradangan",
        correctAnswer = "peradangan",
        audioToSpeak = "炎症",
        pictureOptions = listOf(
            PictureOption("u208_s3_p2_opt1_1", "peradangan", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u208_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u208_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u208_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肺炎",
        targetPinyin = "fèiyán",
        targetTranslation = "pneumonia / radang paru-paru",
        correctAnswer = "pneumonia / radang paru-paru",
        audioToSpeak = "肺炎",
        pictureOptions = listOf(
            PictureOption("u208_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u208_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u208_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u208_s3_p2_opt2_1", "pneumonia / radang paru-paru", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u208_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发炎",
        targetPinyin = "fāyán",
        targetTranslation = "meradang",
        correctAnswer = "meradang",
        audioToSpeak = "发炎",
        pictureOptions = listOf(
            PictureOption("u208_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u208_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u208_s3_p2_q3_pc1_opt4", "meradang", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s3_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u208_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s3_p2_m3_1", "发炎", "fāyán", "meradang"),
            MatchPairItem("u208_s3_p2_m3_2", "炎症", "yánzhèng", "peradangan"),
            MatchPairItem("u208_s3_p2_m3_3", "肺炎", "fèiyán", "pneumonia / radang paru-paru")
        )
    ),

    Exercise(
        id = "u208_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peradangan",
        sentenceWithBlank = "炎症 (________)",
        targetHanzi = "炎症",
        targetPinyin = "yánzhèng",
        correctAnswer = "yanzheng",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "e", "g", "i", "o", "u", "s", "t"),
        audioToSpeak = "炎症"
    ),

    Exercise(
        id = "u208_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pneumonia / radang paru-paru",
        sentenceWithBlank = "肺炎 (________)",
        targetHanzi = "肺炎",
        targetPinyin = "fèiyán",
        correctAnswer = "feiyan",
        keyboardKeys = listOf("f", "e", "i", "y", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "肺炎"
    ),

    Exercise(
        id = "u208_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老人 感冒 拖 久 了 要 小心 发展 成 肺炎",
        targetPinyin = "Lǎorén gǎnmào tuō jiǔ le yào xiǎoxīn fāzhǎn chéng fèiyán",
        targetTranslation = "Lansia yang flunya berlarut harus waspada menjadi pneumonia.",
        correctAnswer = "Lansia yang flunya berlarut harus waspada menjadi pneumonia.",
        audioToSpeak = "老人感冒拖久了要小心发展成肺炎",
        options = listOf(
            "Lansia yang flunya berlarut harus waspada menjadi pneumonia.",
            "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
            "Minum obat antiradang tepat waktu peradangan cepat mereda.",
            "Saat gusi meradang kurangi makan makanan pedas."
        )
    ),

    Exercise(
        id = "u208_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "牙龈 发炎 时 少 吃 辛辣 食物",
        targetPinyin = "Yáyín fāyán shí shǎo chī xīnlà shíwù",
        targetTranslation = "Saat gusi meradang kurangi makan makanan pedas.",
        correctAnswer = "Saat gusi meradang kurangi makan makanan pedas.",
        illustrationRes = 0,
        audioToSpeak = "牙龈发炎时少吃辛辣食物",
        options = listOf(
            "Saat gusi meradang kurangi makan makanan pedas.",
            "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
            "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik.",
            "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan."
        )
    ),

    Exercise(
        id = "u208_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lansia yang flunya berlarut harus waspada menjadi pneumonia.",
        targetHanzi = "老人 感冒 拖 久 了 要 小心 发展 成 肺炎",
        targetPinyin = "Lǎorén gǎnmào tuō jiǔ le yào xiǎoxīn fāzhǎn chéng fèiyán",
        wordChips = listOf("拖:tuō", "发展:fāzhǎn", "小心:xiǎoxīn", "感冒:gǎnmào", "要:yào", "老人:Lǎorén", "肺炎:fèiyán", "成:chéng", "了:le", "久:jiǔ"),
        correctAnswer = "老人,感冒,拖,久,了,要,小心,发展,成,肺炎",
        illustrationRes = 0,
        audioToSpeak = "老人感冒拖久了要小心发展成肺炎"
    ),

    Exercise(
        id = "u208_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat gusi meradang kurangi makan makanan pedas.",
        targetHanzi = "牙龈 发炎 时 少 吃 辛辣 食物",
        targetPinyin = "Yáyín fāyán shí shǎo chī xīnlà shíwù",
        wordChips = listOf("时:shí", "吃:chī", "辛辣:xīnlà", "少:shǎo", "发炎:fāyán", "牙龈:Yáyín", "食物:shíwù"),
        correctAnswer = "牙龈,发炎,时,少,吃,辛辣,食物",
        audioToSpeak = "牙龈发炎时少吃辛辣食物"
    )
)
