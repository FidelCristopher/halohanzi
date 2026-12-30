package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab119Stage2Part1Exercises = listOf(
    Exercise(
        id = "u119_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈正在烧热水。",
        targetPinyin = "Māma zhèngzài shāo rèshuǐ.",
        targetTranslation = "Ibu sedang memasak air panas.",
        dialogueSpeakerText = "我们晚上去吃烧烤。",
        dialogueSpeakerPinyin = "Wǒmen wǎnshang qù chī shāokǎo.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妈妈:Māma", "烧:shāo", "热水。:rèshuǐ.", "正在:zhèngzài"),
        correctAnswer = "妈妈,正在,烧,热水。",
        audioToSpeak = "妈妈正在烧热水。"
    ),
    Exercise(
        id = "u119_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们晚上去吃烧烤。",
        targetPinyin = "Wǒmen wǎnshang qù chī shāokǎo.",
        targetTranslation = "Malam ini kami pergi makan barbekyu.",
        dialogueSpeakerText = "妈妈正在烧热水。",
        dialogueSpeakerPinyin = "Māma zhèngzài shāo rèshuǐ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:chī", "去:qù", "我们:Wǒmen", "晚上:wǎnshang", "烧烤。:shāokǎo."),
        correctAnswer = "我们,晚上,去,吃,烧烤。",
        audioToSpeak = "我们晚上去吃烧烤。"
    ),
    Exercise(
        id = "u119_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈正在烧热水。",
        targetPinyin = "Māma zhèngzài shāo rèshuǐ.",
        targetTranslation = "Ibu sedang memasak air panas.",
        sentenceWithBlank = "____ 正在 烧 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "热水。:rèshuǐ.", "烧:shāo", "正在:zhèngzài"),
        correctAnswer = "妈妈,热水。",
        audioToSpeak = "妈妈正在烧热水。"
    ),
    Exercise(
        id = "u119_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们晚上去吃烧烤。",
        targetPinyin = "Wǒmen wǎnshang qù chī shāokǎo.",
        targetTranslation = "Malam ini kami pergi makan barbekyu.",
        sentenceWithBlank = "____ 晚上 去 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "烧烤。:shāokǎo.", "吃:chī", "去:qù"),
        correctAnswer = "我们,烧烤。",
        audioToSpeak = "我们晚上去吃烧烤。"
    ),
    Exercise(
        id = "u119_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烧",
        targetPinyin = "shāo",
        targetTranslation = "Membakar / memasak",
        correctAnswer = "Membakar / memasak",
        audioToSpeak = "烧",
        pictureOptions = listOf(
            PictureOption("u119_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u119_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u119_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u119_s2_p1_opt1_1", "Membakar / memasak", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u119_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烧烤",
        targetPinyin = "shāokǎo",
        targetTranslation = "Barbekyu / panggang",
        correctAnswer = "Barbekyu / panggang",
        audioToSpeak = "烧烤",
        pictureOptions = listOf(
            PictureOption("u119_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u119_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u119_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u119_s2_p1_opt2_1", "Barbekyu / panggang", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u119_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s2_p1_m3_1", "烧", "shāo", "Membakar / memasak"),
            MatchPairItem("u119_s2_p1_m3_2", "烧烤", "shāokǎo", "Barbekyu / panggang")
        )
    ),

    Exercise(
        id = "u119_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membakar / memasak",
        sentenceWithBlank = "烧 (________)",
        targetHanzi = "烧",
        targetPinyin = "shāo",
        correctAnswer = "shao",
        keyboardKeys = listOf("s", "h", "a", "o", "e", "i", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "烧"
    ),

    Exercise(
        id = "u119_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Barbekyu / panggang",
        sentenceWithBlank = "烧烤 (________)",
        targetHanzi = "烧烤",
        targetPinyin = "shāokǎo",
        correctAnswer = "shaokao",
        keyboardKeys = listOf("s", "h", "a", "o", "k", "e", "i", "u", "n", "g", "t", "l"),
        audioToSpeak = "烧烤"
    ),

    Exercise(
        id = "u119_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 正在 烧 热水。",
        targetPinyin = "Māma zhèngzài shāo rèshuǐ.",
        targetTranslation = "Ibu sedang memasak air panas.",
        correctAnswer = "Ibu sedang memasak air panas.",
        audioToSpeak = "妈妈正在烧热水。",
        options = listOf(
            "Ibu sedang memasak air panas.",
            "Makan barbekyu di malam musim panas sungguh meriah.",
            "Ikan masakan nenek rasanya sangat harum.",
            "Nasi adalah makanan pokok kami."
        )
    ),

    Exercise(
        id = "u119_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 晚上 去 吃 烧烤。",
        targetPinyin = "Wǒmen wǎnshang qù chī shāokǎo.",
        targetTranslation = "Malam ini kami pergi makan barbekyu.",
        correctAnswer = "Malam ini kami pergi makan barbekyu.",
        illustrationRes = 0,
        audioToSpeak = "我们晚上去吃烧烤。",
        options = listOf(
            "Malam ini kami pergi makan barbekyu.",
            "Kita harus menghemat bahan pangan.",
            "Siang ini saya makan nasi kotak di kantor.",
            "Orang utara suka makan mi sebagai makanan pokok."
        )
    ),

    Exercise(
        id = "u119_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu sedang memasak air panas.",
        targetHanzi = "妈妈 正在 烧 热水。",
        targetPinyin = "Māma zhèngzài shāo rèshuǐ.",
        wordChips = listOf("妈妈:Māma", "烧:shāo", "热水。:rèshuǐ.", "正在:zhèngzài"),
        correctAnswer = "妈妈,正在,烧,热水。",
        illustrationRes = 0,
        audioToSpeak = "妈妈正在烧热水。"
    ),

    Exercise(
        id = "u119_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini kami pergi makan barbekyu.",
        targetHanzi = "我们 晚上 去 吃 烧烤。",
        targetPinyin = "Wǒmen wǎnshang qù chī shāokǎo.",
        wordChips = listOf("吃:chī", "去:qù", "我们:Wǒmen", "晚上:wǎnshang", "烧烤。:shāokǎo."),
        correctAnswer = "我们,晚上,去,吃,烧烤。",
        audioToSpeak = "我们晚上去吃烧烤。"
    )
)

val bab119Stage2Part2Exercises = listOf(
    Exercise(
        id = "u119_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烧烤",
        targetPinyin = "shāokǎo",
        targetTranslation = "Barbekyu / panggang",
        correctAnswer = "Barbekyu / panggang",
        audioToSpeak = "烧烤",
        pictureOptions = listOf(
            PictureOption("u119_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u119_s2_p2_opt1_1", "Barbekyu / panggang", "", R.drawable.art_weather_hot, true),
            PictureOption("u119_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u119_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u119_s2_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烧",
        targetPinyin = "shāo",
        targetTranslation = "Membakar / memasak",
        correctAnswer = "Membakar / memasak",
        audioToSpeak = "烧",
        pictureOptions = listOf(
            PictureOption("u119_s2_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u119_s2_p2_q2_pc1_opt4", "Membakar / memasak", "", R.drawable.art_weather_hot, true),
            PictureOption("u119_s2_p2_q2_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u119_s2_p2_q2_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u119_s2_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s2_p2_m2_1", "烧", "shāo", "Membakar / memasak"),
            MatchPairItem("u119_s2_p2_m2_2", "烧烤", "shāokǎo", "Barbekyu / panggang")
        )
    ),

    Exercise(
        id = "u119_s2_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Barbekyu / panggang",
        sentenceWithBlank = "烧烤 (________)",
        targetHanzi = "烧烤",
        targetPinyin = "shāokǎo",
        correctAnswer = "shaokao",
        keyboardKeys = listOf("s", "h", "a", "o", "k", "e", "i", "u", "n", "g", "t", "l"),
        audioToSpeak = "烧烤"
    ),

    Exercise(
        id = "u119_s2_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天的 晚上 吃 烧烤 真 热闹。",
        targetPinyin = "Xiàtiānde wǎnshang chī shāokǎo zhēn rènào.",
        targetTranslation = "Makan barbekyu di malam musim panas sungguh meriah.",
        correctAnswer = "Makan barbekyu di malam musim panas sungguh meriah.",
        audioToSpeak = "夏天的晚上吃烧烤真热闹。",
        options = listOf(
            "Makan barbekyu di malam musim panas sungguh meriah.",
            "Ikan masakan nenek rasanya sangat harum.",
            "Nasi adalah makanan pokok kami.",
            "Kita harus menghemat bahan pangan."
        )
    ),

    Exercise(
        id = "u119_s2_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "奶奶 烧的 鱼 味道 特别 香。",
        targetPinyin = "Nǎinai shāode yú wèidào tèbié xiāng.",
        targetTranslation = "Ikan masakan nenek rasanya sangat harum.",
        correctAnswer = "Ikan masakan nenek rasanya sangat harum.",
        illustrationRes = 0,
        audioToSpeak = "奶奶烧的鱼味道特别香。",
        options = listOf(
            "Ikan masakan nenek rasanya sangat harum.",
            "Siang ini saya makan nasi kotak di kantor.",
            "Orang utara suka makan mi sebagai makanan pokok.",
            "Masakan ini sangat lezat."
        )
    ),

    Exercise(
        id = "u119_s2_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan barbekyu di malam musim panas sungguh meriah.",
        targetHanzi = "夏天的 晚上 吃 烧烤 真 热闹。",
        targetPinyin = "Xiàtiānde wǎnshang chī shāokǎo zhēn rènào.",
        wordChips = listOf("热闹。:rènào.", "晚上:wǎnshang", "真:zhēn", "夏天的:Xiàtiānde", "烧烤:shāokǎo", "吃:chī"),
        correctAnswer = "夏天的,晚上,吃,烧烤,真,热闹。",
        illustrationRes = 0,
        audioToSpeak = "夏天的晚上吃烧烤真热闹。"
    ),

    Exercise(
        id = "u119_s2_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ikan masakan nenek rasanya sangat harum.",
        targetHanzi = "奶奶 烧的 鱼 味道 特别 香。",
        targetPinyin = "Nǎinai shāode yú wèidào tèbié xiāng.",
        wordChips = listOf("鱼:yú", "奶奶:Nǎinai", "特别:tèbié", "香。:xiāng.", "味道:wèidào", "烧的:shāode"),
        correctAnswer = "奶奶,烧的,鱼,味道,特别,香。",
        audioToSpeak = "奶奶烧的鱼味道特别香。"
    )
)
