package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab186Stage4Part1Exercises = listOf(
    Exercise(
        id = "u186_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温柔",
        targetPinyin = "wēnróu",
        targetTranslation = "lembut / penyayang",
        correctAnswer = "lembut / penyayang",
        audioToSpeak = "温柔",
        pictureOptions = listOf(
            PictureOption("u186_s4_p1_opt1_1", "lembut / penyayang", "", R.drawable.art_fam_home, true),
            PictureOption("u186_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u186_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u186_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u186_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心疼",
        targetPinyin = "xīnténg",
        targetTranslation = "merasa iba / sayang sekali",
        correctAnswer = "merasa iba / sayang sekali",
        audioToSpeak = "心疼",
        pictureOptions = listOf(
            PictureOption("u186_s4_p1_opt2_1", "merasa iba / sayang sekali", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u186_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u186_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u186_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u186_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s4_p1_m3_1", "温柔", "wēnróu", "lembut / penyayang"),
            MatchPairItem("u186_s4_p1_m3_2", "心疼", "xīnténg", "merasa iba / sayang sekali"),
            MatchPairItem("u186_s4_p1_m3_3", "支撑", "zhīchēng", "menopang / bertahan")
        )
    ),

    Exercise(
        id = "u186_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembut / penyayang",
        sentenceWithBlank = "温柔 (________)",
        targetHanzi = "温柔",
        targetPinyin = "wēnróu",
        correctAnswer = "wenrou",
        keyboardKeys = listOf("w", "e", "n", "r", "o", "u", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "温柔"
    ),

    Exercise(
        id = "u186_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa iba / sayang sekali",
        sentenceWithBlank = "心疼 (________)",
        targetHanzi = "心疼",
        targetPinyin = "xīnténg",
        correctAnswer = "xinteng",
        keyboardKeys = listOf("x", "i", "n", "t", "e", "g", "a", "o", "u", "h", "s", "l"),
        audioToSpeak = "心疼"
    ),

    Exercise(
        id = "u186_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 说话 的 声音 总是 很 温柔",
        targetPinyin = "Māma shuōhuà de shēngyīn zǒngshì hěn wēnróu",
        targetTranslation = "Suara ibu saat berbicara selalu sangat lembut.",
        correctAnswer = "Suara ibu saat berbicara selalu sangat lembut.",
        audioToSpeak = "妈妈说话的声音总是很温柔",
        options = listOf(
            "Suara ibu saat berbicara selalu sangat lembut.",
            "Tindakannya ini membuat semua orang terharu.",
            "Situasi saat itu lebih rumit dari bayangan.",
            "Tindakannya yang tenang meraih kekaguman semua orang."
        )
    ),

    Exercise(
        id = "u186_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看 孩子 累 成 这样 我 真 心疼",
        targetPinyin = "Kàn háizi lèi chéng zhèyàng wǒ zhēn xīnténg",
        targetTranslation = "Melihat anak selelah ini saya sungguh merasa iba.",
        correctAnswer = "Melihat anak selelah ini saya sungguh merasa iba.",
        illustrationRes = 0,
        audioToSpeak = "看孩子累成这样我真心疼",
        options = listOf(
            "Melihat anak selelah ini saya sungguh merasa iba.",
            "Dia menghibur temannya yang sedih dengan lembut.",
            "Hari ini mengobrol dengan teman lama sungguh puas.",
            "Akhir pekan ayo kita nonton komedi bersama."
        )
    ),

    Exercise(
        id = "u186_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suara ibu saat berbicara selalu sangat lembut.",
        targetHanzi = "妈妈 说话 的 声音 总是 很 温柔",
        targetPinyin = "Māma shuōhuà de shēngyīn zǒngshì hěn wēnróu",
        wordChips = listOf("妈妈:Māma", "说话:shuōhuà", "的:de", "声音:shēngyīn", "总是:zǒngshì", "很:hěn", "温柔:wēnróu"),
        correctAnswer = "妈妈,说话,的,声音,总是,很,温柔",
        illustrationRes = 0,
        audioToSpeak = "妈妈说话的声音总是很温柔"
    ),

    Exercise(
        id = "u186_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat anak selelah ini saya sungguh merasa iba.",
        targetHanzi = "看 孩子 累 成 这样 我 真 心疼",
        targetPinyin = "Kàn háizi lèi chéng zhèyàng wǒ zhēn xīnténg",
        wordChips = listOf("看:Kàn", "孩子:háizi", "累:lèi", "成:chéng", "这样:zhèyàng", "我:wǒ", "真:zhēn", "心疼:xīnténg"),
        correctAnswer = "看,孩子,累,成,这样,我,真,心疼",
        audioToSpeak = "看孩子累成这样我真心疼"
    )
)

val bab186Stage4Part2Exercises = listOf(
    Exercise(
        id = "u186_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心疼",
        targetPinyin = "xīnténg",
        targetTranslation = "merasa iba / sayang sekali",
        correctAnswer = "merasa iba / sayang sekali",
        audioToSpeak = "心疼",
        pictureOptions = listOf(
            PictureOption("u186_s4_p2_opt1_1", "merasa iba / sayang sekali", "", R.drawable.art_edu_study, true),
            PictureOption("u186_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u186_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u186_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u186_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支撑",
        targetPinyin = "zhīchēng",
        targetTranslation = "menopang / bertahan",
        correctAnswer = "menopang / bertahan",
        audioToSpeak = "支撑",
        pictureOptions = listOf(
            PictureOption("u186_s4_p2_opt2_1", "menopang / bertahan", "", R.drawable.art_edu_school, true),
            PictureOption("u186_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u186_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u186_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u186_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s4_p2_m3_1", "温柔", "wēnróu", "lembut / penyayang"),
            MatchPairItem("u186_s4_p2_m3_2", "心疼", "xīnténg", "merasa iba / sayang sekali"),
            MatchPairItem("u186_s4_p2_m3_3", "支撑", "zhīchēng", "menopang / bertahan")
        )
    ),

    Exercise(
        id = "u186_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa iba / sayang sekali",
        sentenceWithBlank = "心疼 (________)",
        targetHanzi = "心疼",
        targetPinyin = "xīnténg",
        correctAnswer = "xinteng",
        keyboardKeys = listOf("x", "i", "n", "t", "e", "g", "a", "o", "u", "h", "s", "l"),
        audioToSpeak = "心疼"
    ),

    Exercise(
        id = "u186_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menopang / bertahan",
        sentenceWithBlank = "支撑 (________)",
        targetHanzi = "支撑",
        targetPinyin = "zhīchēng",
        correctAnswer = "zhicheng",
        keyboardKeys = listOf("z", "h", "i", "c", "e", "n", "g", "a", "o", "u", "s", "t"),
        audioToSpeak = "支撑"
    ),

    Exercise(
        id = "u186_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "是 家人 的 鼓励 支撑 着 我",
        targetPinyin = "Shì jiārén de gǔlì zhīchēng zhe wǒ",
        targetTranslation = "Dorongan keluargalah yang menopang saya.",
        correctAnswer = "Dorongan keluargalah yang menopang saya.",
        audioToSpeak = "是家人的鼓励支撑着我",
        options = listOf(
            "Dorongan keluargalah yang menopang saya.",
            "Situasi saat itu lebih rumit dari bayangan.",
            "Tindakannya yang tenang meraih kekaguman semua orang.",
            "Suara ibu saat berbicara selalu sangat lembut."
        )
    ),

    Exercise(
        id = "u186_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 温柔 地 安慰 着 难过 的 朋友",
        targetPinyin = "Tā wēnróu de ānwèi zhe nánguò de péngyou",
        targetTranslation = "Dia menghibur temannya yang sedih dengan lembut.",
        correctAnswer = "Dia menghibur temannya yang sedih dengan lembut.",
        illustrationRes = 0,
        audioToSpeak = "她温柔地安慰着难过的朋友",
        options = listOf(
            "Dia menghibur temannya yang sedih dengan lembut.",
            "Hari ini mengobrol dengan teman lama sungguh puas.",
            "Akhir pekan ayo kita nonton komedi bersama.",
            "Kudengar keluarga kalian baru-baru ini ada kabar bahagia."
        )
    ),

    Exercise(
        id = "u186_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dorongan keluargalah yang menopang saya.",
        targetHanzi = "是 家人 的 鼓励 支撑 着 我",
        targetPinyin = "Shì jiārén de gǔlì zhīchēng zhe wǒ",
        wordChips = listOf("是:Shì", "家人:jiārén", "的:de", "鼓励:gǔlì", "支撑:zhīchēng", "着:zhe", "我:wǒ"),
        correctAnswer = "是,家人,的,鼓励,支撑,着,我",
        illustrationRes = 0,
        audioToSpeak = "是家人的鼓励支撑着我"
    ),

    Exercise(
        id = "u186_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menghibur temannya yang sedih dengan lembut.",
        targetHanzi = "她 温柔 地 安慰 着 难过 的 朋友",
        targetPinyin = "Tā wēnróu de ānwèi zhe nánguò de péngyou",
        wordChips = listOf("她:Tā", "温柔:wēnróu", "地:de", "安慰:ānwèi", "着:zhe", "难过:nánguò", "的:de", "朋友:péngyou"),
        correctAnswer = "她,温柔,地,安慰,着,难过,的,朋友",
        audioToSpeak = "她温柔地安慰着难过的朋友"
    )
)
