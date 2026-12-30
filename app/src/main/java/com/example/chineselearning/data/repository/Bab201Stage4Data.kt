package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab201Stage4Part1Exercises = listOf(
    Exercise(
        id = "u201_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你协助我完成了这次活动",
        targetPinyin = "Xièxie nǐ xiézhù wǒ wánchéng le zhè cì huódòng",
        targetTranslation = "Terima kasih telah membantuku menyelesaikan acara ini.",
        dialogueSpeakerText = "我们可以借助词典理解生词",
        dialogueSpeakerPinyin = "Wǒmen kěyǐ jièzhù cídiǎn lǐjiě shēngcí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("活动:huódòng", "你:nǐ", "次:cì", "这:zhè", "协助:xiézhù", "谢谢:Xièxie", "我:wǒ", "了:le", "完成:wánchéng"),
        correctAnswer = "谢谢,你,协助,我,完成,了,这,次,活动",
        audioToSpeak = "谢谢你协助我完成了这次活动"
    ),
    Exercise(
        id = "u201_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们可以借助词典理解生词",
        targetPinyin = "Wǒmen kěyǐ jièzhù cídiǎn lǐjiě shēngcí",
        targetTranslation = "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
        dialogueSpeakerText = "谢谢你协助我完成了这次活动",
        dialogueSpeakerPinyin = "Xièxie nǐ xiézhù wǒ wánchéng le zhè cì huódòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("可以:kěyǐ", "借助:jièzhù", "我们:Wǒmen", "理解:lǐjiě", "词典:cídiǎn", "生词:shēngcí"),
        correctAnswer = "我们,可以,借助,词典,理解,生词",
        audioToSpeak = "我们可以借助词典理解生词"
    ),
    Exercise(
        id = "u201_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你协助我完成了这次活动",
        targetPinyin = "Xièxie nǐ xiézhù wǒ wánchéng le zhè cì huódòng",
        targetTranslation = "Terima kasih telah membantuku menyelesaikan acara ini.",
        sentenceWithBlank = "____ 你 协助 我 完成 了 这 次 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢:Xièxie", "活动:huódòng", "你:nǐ", "次:cì"),
        correctAnswer = "谢谢,活动",
        audioToSpeak = "谢谢你协助我完成了这次活动"
    ),
    Exercise(
        id = "u201_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们可以借助词典理解生词",
        targetPinyin = "Wǒmen kěyǐ jièzhù cídiǎn lǐjiě shēngcí",
        targetTranslation = "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
        sentenceWithBlank = "____ 可以 借助 词典 理解 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "生词:shēngcí", "可以:kěyǐ", "借助:jièzhù"),
        correctAnswer = "我们,生词",
        audioToSpeak = "我们可以借助词典理解生词"
    ),
    Exercise(
        id = "u201_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协助",
        targetPinyin = "xiézhù",
        targetTranslation = "membantu / mendukung",
        correctAnswer = "membantu / mendukung",
        audioToSpeak = "协助",
        pictureOptions = listOf(
            PictureOption("u201_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u201_s4_p1_opt1_1", "membantu / mendukung", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u201_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u201_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "借助",
        targetPinyin = "jièzhù",
        targetTranslation = "memanfaatkan",
        correctAnswer = "memanfaatkan",
        audioToSpeak = "借助",
        pictureOptions = listOf(
            PictureOption("u201_s4_p1_opt2_1", "memanfaatkan", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u201_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u201_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u201_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辅助",
        targetPinyin = "fǔzhù",
        targetTranslation = "penunjang / membantu",
        correctAnswer = "penunjang / membantu",
        audioToSpeak = "辅助",
        pictureOptions = listOf(
            PictureOption("u201_s4_p1_q3_pc1_opt1", "penunjang / membantu", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u201_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u201_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u201_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s4_p1_m3_1", "协助", "xiézhù", "membantu / mendukung"),
            MatchPairItem("u201_s4_p1_m3_2", "借助", "jièzhù", "memanfaatkan"),
            MatchPairItem("u201_s4_p1_m3_3", "辅助", "fǔzhù", "penunjang / membantu")
        )
    ),

    Exercise(
        id = "u201_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membantu / mendukung",
        sentenceWithBlank = "协助 (________)",
        targetHanzi = "协助",
        targetPinyin = "xiézhù",
        correctAnswer = "xiezhu",
        keyboardKeys = listOf("x", "i", "e", "z", "h", "u", "a", "o", "n", "g", "s", "t"),
        audioToSpeak = "协助"
    ),

    Exercise(
        id = "u201_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanfaatkan",
        sentenceWithBlank = "借助 (________)",
        targetHanzi = "借助",
        targetPinyin = "jièzhù",
        correctAnswer = "jiezhu",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "u", "a", "o", "n", "g", "s", "t"),
        audioToSpeak = "借助"
    ),

    Exercise(
        id = "u201_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 协助 我 完成 了 这 次 活动",
        targetPinyin = "Xièxie nǐ xiézhù wǒ wánchéng le zhè cì huódòng",
        targetTranslation = "Terima kasih telah membantuku menyelesaikan acara ini.",
        correctAnswer = "Terima kasih telah membantuku menyelesaikan acara ini.",
        audioToSpeak = "谢谢你协助我完成了这次活动",
        options = listOf(
            "Terima kasih telah membantuku menyelesaikan acara ini.",
            "Relawan menolong seekor kucing liar yang terluka.",
            "Mempelajari pengetahuan P3K dasar sangat berguna.",
            "Pos pertolongan ini membantu banyak orang yang membutuhkan."
        )
    ),

    Exercise(
        id = "u201_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 可以 借助 词典 理解 生词",
        targetPinyin = "Wǒmen kěyǐ jièzhù cídiǎn lǐjiě shēngcí",
        targetTranslation = "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
        correctAnswer = "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
        illustrationRes = 0,
        audioToSpeak = "我们可以借助词典理解生词",
        options = listOf(
            "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
            "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri.",
            "Dia sekarang menjabat asisten administrasi direktur utama.",
            "Xiao Wang teliti dan cakap, dia asisten andalanku."
        )
    ),

    Exercise(
        id = "u201_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih telah membantuku menyelesaikan acara ini.",
        targetHanzi = "谢谢 你 协助 我 完成 了 这 次 活动",
        targetPinyin = "Xièxie nǐ xiézhù wǒ wánchéng le zhè cì huódòng",
        wordChips = listOf("活动:huódòng", "你:nǐ", "次:cì", "这:zhè", "协助:xiézhù", "谢谢:Xièxie", "我:wǒ", "了:le", "完成:wánchéng"),
        correctAnswer = "谢谢,你,协助,我,完成,了,这,次,活动",
        illustrationRes = 0,
        audioToSpeak = "谢谢你协助我完成了这次活动"
    ),

    Exercise(
        id = "u201_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
        targetHanzi = "我们 可以 借助 词典 理解 生词",
        targetPinyin = "Wǒmen kěyǐ jièzhù cídiǎn lǐjiě shēngcí",
        wordChips = listOf("可以:kěyǐ", "借助:jièzhù", "我们:Wǒmen", "理解:lǐjiě", "词典:cídiǎn", "生词:shēngcí"),
        correctAnswer = "我们,可以,借助,词典,理解,生词",
        audioToSpeak = "我们可以借助词典理解生词"
    )
)

val bab201Stage4Part2Exercises = listOf(
    Exercise(
        id = "u201_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "借助",
        targetPinyin = "jièzhù",
        targetTranslation = "memanfaatkan",
        correctAnswer = "memanfaatkan",
        audioToSpeak = "借助",
        pictureOptions = listOf(
            PictureOption("u201_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u201_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u201_s4_p2_opt1_1", "memanfaatkan", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u201_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辅助",
        targetPinyin = "fǔzhù",
        targetTranslation = "penunjang / membantu",
        correctAnswer = "penunjang / membantu",
        audioToSpeak = "辅助",
        pictureOptions = listOf(
            PictureOption("u201_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u201_s4_p2_opt2_1", "penunjang / membantu", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u201_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u201_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协助",
        targetPinyin = "xiézhù",
        targetTranslation = "membantu / mendukung",
        correctAnswer = "membantu / mendukung",
        audioToSpeak = "协助",
        pictureOptions = listOf(
            PictureOption("u201_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u201_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u201_s4_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u201_s4_p2_q3_pc1_opt4", "membantu / mendukung", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u201_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s4_p2_m3_1", "协助", "xiézhù", "membantu / mendukung"),
            MatchPairItem("u201_s4_p2_m3_2", "借助", "jièzhù", "memanfaatkan"),
            MatchPairItem("u201_s4_p2_m3_3", "辅助", "fǔzhù", "penunjang / membantu")
        )
    ),

    Exercise(
        id = "u201_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanfaatkan",
        sentenceWithBlank = "借助 (________)",
        targetHanzi = "借助",
        targetPinyin = "jièzhù",
        correctAnswer = "jiezhu",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "u", "a", "o", "n", "g", "s", "t"),
        audioToSpeak = "借助"
    ),

    Exercise(
        id = "u201_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penunjang / membantu",
        sentenceWithBlank = "辅助 (________)",
        targetHanzi = "辅助",
        targetPinyin = "fǔzhù",
        correctAnswer = "fuzhu",
        keyboardKeys = listOf("f", "u", "z", "h", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "辅助"
    ),

    Exercise(
        id = "u201_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "语音 识别 是 很 好 的 辅助 学习 工具",
        targetPinyin = "Yǔyīn shíbié shì hěn hǎo de fǔzhù xuéxí gōngjù",
        targetTranslation = "Pengenalan suara adalah alat bantu belajar yang bagus.",
        correctAnswer = "Pengenalan suara adalah alat bantu belajar yang bagus.",
        audioToSpeak = "语音识别是很好的辅助学习工具",
        options = listOf(
            "Pengenalan suara adalah alat bantu belajar yang bagus.",
            "Mempelajari pengetahuan P3K dasar sangat berguna.",
            "Pos pertolongan ini membantu banyak orang yang membutuhkan.",
            "Terima kasih telah membantuku menyelesaikan acara ini."
        )
    ),

    Exercise(
        id = "u201_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 借助 互联网 把 家乡 的 水果 卖 到 了 全国",
        targetPinyin = "Tā jièzhù hùliánwǎng bǎ jiāxiāng de shuǐguǒ mài dào le quánguó",
        targetTranslation = "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri.",
        correctAnswer = "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri.",
        illustrationRes = 0,
        audioToSpeak = "她借助互联网把家乡的水果卖到了全国",
        options = listOf(
            "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri.",
            "Dia sekarang menjabat asisten administrasi direktur utama.",
            "Xiao Wang teliti dan cakap, dia asisten andalanku.",
            "Saya tulus mendoakan kalian selalu bahagia."
        )
    ),

    Exercise(
        id = "u201_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengenalan suara adalah alat bantu belajar yang bagus.",
        targetHanzi = "语音 识别 是 很 好 的 辅助 学习 工具",
        targetPinyin = "Yǔyīn shíbié shì hěn hǎo de fǔzhù xuéxí gōngjù",
        wordChips = listOf("是:shì", "语音:Yǔyīn", "很:hěn", "学习:xuéxí", "辅助:fǔzhù", "工具:gōngjù", "的:de", "好:hǎo", "识别:shíbié"),
        correctAnswer = "语音,识别,是,很,好,的,辅助,学习,工具",
        illustrationRes = 0,
        audioToSpeak = "语音识别是很好的辅助学习工具"
    ),

    Exercise(
        id = "u201_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri.",
        targetHanzi = "她 借助 互联网 把 家乡 的 水果 卖 到 了 全国",
        targetPinyin = "Tā jièzhù hùliánwǎng bǎ jiāxiāng de shuǐguǒ mài dào le quánguó",
        wordChips = listOf("借助:jièzhù", "互联网:hùliánwǎng", "卖:mài", "家乡:jiāxiāng", "把:bǎ", "到:dào", "她:Tā", "了:le", "的:de", "水果:shuǐguǒ", "全国:quánguó"),
        correctAnswer = "她,借助,互联网,把,家乡,的,水果,卖,到,了,全国",
        audioToSpeak = "她借助互联网把家乡的水果卖到了全国"
    )
)
