package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab108Stage7Part1Exercises = listOf(
    Exercise(
        id = "u108_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面好冷，我冻坏了。",
        targetPinyin = "Wàimiàn hǎolěng, wǒ dònghuài le.",
        targetTranslation = "Di luar dingin sekali, aku kedinginan.",
        dialogueSpeakerText = "这车不能超速。",
        dialogueSpeakerPinyin = "Zhè chē bùnéng chāo sù.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "外面:Wàimiàn", "冻坏:dònghuài", "好冷，:hǎolěng,", "我:wǒ"),
        correctAnswer = "外面,好冷，,我,冻坏,了。",
        audioToSpeak = "外面好冷，我冻坏了。"
    ),
    Exercise(
        id = "u108_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这车不能超速。",
        targetPinyin = "Zhè chē bùnéng chāo sù.",
        targetTranslation = "Mobil ini tidak boleh melebihi batas kecepatan.",
        dialogueSpeakerText = "外面好冷，我冻坏了。",
        dialogueSpeakerPinyin = "Wàimiàn hǎolěng, wǒ dònghuài le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("超:chāo", "车:chē", "不能:bùnéng", "速。:sù.", "这:Zhè"),
        correctAnswer = "这,车,不能,超,速。",
        audioToSpeak = "这车不能超速。"
    ),
    Exercise(
        id = "u108_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面好冷，我冻坏了。",
        targetPinyin = "Wàimiàn hǎolěng, wǒ dònghuài le.",
        targetTranslation = "Di luar dingin sekali, aku kedinginan.",
        sentenceWithBlank = "____ 好冷， 我 冻坏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "了。:le.", "冻坏:dònghuài", "好冷，:hǎolěng,"),
        correctAnswer = "外面,了。",
        audioToSpeak = "外面好冷，我冻坏了。"
    ),
    Exercise(
        id = "u108_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这车不能超速。",
        targetPinyin = "Zhè chē bùnéng chāo sù.",
        targetTranslation = "Mobil ini tidak boleh melebihi batas kecepatan.",
        sentenceWithBlank = "____ 车 不能 超 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "速。:sù.", "超:chāo", "车:chē"),
        correctAnswer = "这,速。",
        audioToSpeak = "这车不能超速。"
    ),
    Exercise(
        id = "u108_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冻",
        targetPinyin = "dòng",
        targetTranslation = "Membeku / kedinginan",
        correctAnswer = "Membeku / kedinginan",
        audioToSpeak = "冻",
        pictureOptions = listOf(
            PictureOption("u108_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u108_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u108_s7_p1_opt1_1", "Membeku / kedinginan", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u108_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超",
        targetPinyin = "chāo",
        targetTranslation = "Melampaui / melebihi",
        correctAnswer = "Melampaui / melebihi",
        audioToSpeak = "超",
        pictureOptions = listOf(
            PictureOption("u108_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u108_s7_p1_opt2_1", "Melampaui / melebihi", "", R.drawable.art_gram_future, true),
            PictureOption("u108_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u108_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u108_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s7_p1_m3_1", "冻", "dòng", "Membeku / kedinginan"),
            MatchPairItem("u108_s7_p1_m3_2", "超", "chāo", "Melampaui / melebihi")
        )
    ),

    Exercise(
        id = "u108_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membeku / kedinginan",
        sentenceWithBlank = "冻 (________)",
        targetHanzi = "冻",
        targetPinyin = "dòng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "冻"
    ),

    Exercise(
        id = "u108_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melampaui / melebihi",
        sentenceWithBlank = "超 (________)",
        targetHanzi = "超",
        targetPinyin = "chāo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "超"
    ),

    Exercise(
        id = "u108_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 好冷， 我 冻坏 了。",
        targetPinyin = "Wàimiàn hǎolěng, wǒ dònghuài le.",
        targetTranslation = "Di luar dingin sekali, aku kedinginan.",
        correctAnswer = "Di luar dingin sekali, aku kedinginan.",
        audioToSpeak = "外面好冷，我冻坏了。",
        options = listOf(
            "Di luar dingin sekali, aku kedinginan.",
            "Sekalipun sangat sulit, kami tidak akan menyerah.",
            "Aku punya sebuah impian.",
            "Kami pergi menjenguk nenek."
        )
    ),

    Exercise(
        id = "u108_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 车 不能 超 速。",
        targetPinyin = "Zhè chē bùnéng chāo sù.",
        targetTranslation = "Mobil ini tidak boleh melebihi batas kecepatan.",
        correctAnswer = "Mobil ini tidak boleh melebihi batas kecepatan.",
        illustrationRes = 0,
        audioToSpeak = "这车不能超速。",
        options = listOf(
            "Mobil ini tidak boleh melebihi batas kecepatan.",
            "Hati-hati, jangan tumpahkan teh ke lantai.",
            "Di luar dingin sekali, aku kedinginan.",
            "Di musim dingin air sungai membeku menjadi es."
        )
    ),

    Exercise(
        id = "u108_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar dingin sekali, aku kedinginan.",
        targetHanzi = "外面 好冷， 我 冻坏 了。",
        targetPinyin = "Wàimiàn hǎolěng, wǒ dònghuài le.",
        wordChips = listOf("了。:le.", "外面:Wàimiàn", "冻坏:dònghuài", "好冷，:hǎolěng,", "我:wǒ"),
        correctAnswer = "外面,好冷，,我,冻坏,了。",
        illustrationRes = 0,
        audioToSpeak = "外面好冷，我冻坏了。"
    ),

    Exercise(
        id = "u108_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil ini tidak boleh melebihi batas kecepatan.",
        targetHanzi = "这 车 不能 超 速。",
        targetPinyin = "Zhè chē bùnéng chāo sù.",
        wordChips = listOf("超:chāo", "车:chē", "不能:bùnéng", "速。:sù.", "这:Zhè"),
        correctAnswer = "这,车,不能,超,速。",
        audioToSpeak = "这车不能超速。"
    )
)

val bab108Stage7Part2Exercises = listOf(
    Exercise(
        id = "u108_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超",
        targetPinyin = "chāo",
        targetTranslation = "Melampaui / melebihi",
        correctAnswer = "Melampaui / melebihi",
        audioToSpeak = "超",
        pictureOptions = listOf(
            PictureOption("u108_s7_p2_opt1_1", "Melampaui / melebihi", "", R.drawable.art_gram_future, true),
            PictureOption("u108_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u108_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u108_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u108_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冻",
        targetPinyin = "dòng",
        targetTranslation = "Membeku / kedinginan",
        correctAnswer = "Membeku / kedinginan",
        audioToSpeak = "冻",
        pictureOptions = listOf(
            PictureOption("u108_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u108_s7_p2_q2_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s7_p2_q2_pc1_opt2", "Membeku / kedinginan", "", R.drawable.art_weather_snow, true),
            PictureOption("u108_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u108_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s7_p2_m2_1", "冻", "dòng", "Membeku / kedinginan"),
            MatchPairItem("u108_s7_p2_m2_2", "超", "chāo", "Melampaui / melebihi")
        )
    ),

    Exercise(
        id = "u108_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melampaui / melebihi",
        sentenceWithBlank = "超 (________)",
        targetHanzi = "超",
        targetPinyin = "chāo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "超"
    ),

    Exercise(
        id = "u108_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 河水 都 冻成 冰 了。",
        targetPinyin = "Dōngtiān héshuǐ dōu dòngchéng bīng le.",
        targetTranslation = "Di musim dingin air sungai membeku menjadi es.",
        correctAnswer = "Di musim dingin air sungai membeku menjadi es.",
        audioToSpeak = "冬天河水都冻成冰了。",
        options = listOf(
            "Di musim dingin air sungai membeku menjadi es.",
            "Aku punya sebuah impian.",
            "Kami pergi menjenguk nenek.",
            "Akhir pekan aku berencana mengunjungi guru."
        )
    ),

    Exercise(
        id = "u108_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 每天 学习 超 三 小时。",
        targetPinyin = "Tā měitiān xuéxí chāo sān xiǎoshí.",
        targetTranslation = "Dia belajar melebihi tiga jam setiap hari.",
        correctAnswer = "Dia belajar melebihi tiga jam setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "他每天学习超三小时。",
        options = listOf(
            "Dia belajar melebihi tiga jam setiap hari.",
            "Di luar dingin sekali, aku kedinginan.",
            "Mobil ini tidak boleh melebihi batas kecepatan.",
            "Di musim dingin air sungai membeku menjadi es."
        )
    ),

    Exercise(
        id = "u108_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di musim dingin air sungai membeku menjadi es.",
        targetHanzi = "冬天 河水 都 冻成 冰 了。",
        targetPinyin = "Dōngtiān héshuǐ dōu dòngchéng bīng le.",
        wordChips = listOf("都:dōu", "冰:bīng", "冻成:dòngchéng", "河水:héshuǐ", "了。:le.", "冬天:Dōngtiān"),
        correctAnswer = "冬天,河水,都,冻成,冰,了。",
        illustrationRes = 0,
        audioToSpeak = "冬天河水都冻成冰了。"
    ),

    Exercise(
        id = "u108_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia belajar melebihi tiga jam setiap hari.",
        targetHanzi = "他 每天 学习 超 三 小时。",
        targetPinyin = "Tā měitiān xuéxí chāo sān xiǎoshí.",
        wordChips = listOf("学习:xuéxí", "小时。:xiǎoshí.", "每天:měitiān", "他:Tā", "三:sān", "超:chāo"),
        correctAnswer = "他,每天,学习,超,三,小时。",
        audioToSpeak = "他每天学习超三小时。"
    )
)
