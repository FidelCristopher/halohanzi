package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage4Part1Exercises = listOf(
    Exercise(
        id = "u81_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "飞机已经降落了。",
        targetPinyin = "Fēijī yǐjīng jiàngluò le.",
        targetTranslation = "Pesawat sudah mendarat.",
        dialogueSpeakerText = "我需要在香港转机。",
        dialogueSpeakerPinyin = "Wǒ xūyào zài Xiānggǎng zhuǎnjī.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("飞机:Fēijī", "已经:yǐjīng", "了。:le.", "降落:jiàngluò"),
        correctAnswer = "飞机,已经,降落,了。",
        audioToSpeak = "飞机已经降落了。"
    ),
    Exercise(
        id = "u81_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我需要在香港转机。",
        targetPinyin = "Wǒ xūyào zài Xiānggǎng zhuǎnjī.",
        targetTranslation = "Saya perlu transit pesawat di Hong Kong.",
        dialogueSpeakerText = "飞机已经降落了。",
        dialogueSpeakerPinyin = "Fēijī yǐjīng jiàngluò le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "香港:Xiānggǎng", "转机。:zhuǎnjī.", "需要:xūyào", "我:Wǒ"),
        correctAnswer = "我,需要,在,香港,转机。",
        audioToSpeak = "我需要在香港转机。"
    ),
    Exercise(
        id = "u81_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "飞机已经降落了。",
        targetPinyin = "Fēijī yǐjīng jiàngluò le.",
        targetTranslation = "Pesawat sudah mendarat.",
        sentenceWithBlank = "____ 已经 降落 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("飞机:Fēijī", "了。:le.", "已经:yǐjīng", "降落:jiàngluò"),
        correctAnswer = "飞机,了。",
        audioToSpeak = "飞机已经降落了。"
    ),
    Exercise(
        id = "u81_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我需要在香港转机。",
        targetPinyin = "Wǒ xūyào zài Xiānggǎng zhuǎnjī.",
        targetTranslation = "Saya perlu transit pesawat di Hong Kong.",
        sentenceWithBlank = "____ 需要 在 香港 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "转机。:zhuǎnjī.", "在:zài", "香港:Xiānggǎng"),
        correctAnswer = "我,转机。",
        audioToSpeak = "我需要在香港转机。"
    ),
    Exercise(
        id = "u81_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航班",
        targetPinyin = "hángbān",
        targetTranslation = "Penerbangan",
        correctAnswer = "Penerbangan",
        audioToSpeak = "航班",
        pictureOptions = listOf(
            PictureOption("u81_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u81_s4_p1_opt1_1", "Penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u81_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u81_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u81_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转机",
        targetPinyin = "zhuǎnjī",
        targetTranslation = "Transit pesawat",
        correctAnswer = "Transit pesawat",
        audioToSpeak = "转机",
        pictureOptions = listOf(
            PictureOption("u81_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u81_s4_p1_opt2_1", "Transit pesawat", "", R.drawable.art_tour_airport, true),
            PictureOption("u81_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u81_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u81_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降落",
        targetPinyin = "jiàngluò",
        targetTranslation = "Mendarat",
        correctAnswer = "Mendarat",
        audioToSpeak = "降落",
        pictureOptions = listOf(
            PictureOption("u81_s4_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u81_s4_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u81_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u81_s4_p1_q3_pc1_opt3", "Mendarat", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u81_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s4_p1_m3_1", "航班", "hángbān", "Penerbangan"),
            MatchPairItem("u81_s4_p1_m3_2", "转机", "zhuǎnjī", "Transit pesawat"),
            MatchPairItem("u81_s4_p1_m3_3", "降落", "jiàngluò", "Mendarat")
        )
    ),

    Exercise(
        id = "u81_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penerbangan",
        sentenceWithBlank = "航班 (________)",
        targetHanzi = "航班",
        targetPinyin = "hángbān",
        correctAnswer = "hangban",
        keyboardKeys = listOf("h", "a", "n", "g", "b", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "航班"
    ),

    Exercise(
        id = "u81_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Transit pesawat",
        sentenceWithBlank = "转机 (________)",
        targetHanzi = "转机",
        targetPinyin = "zhuǎnjī",
        correctAnswer = "zhuanji",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "j", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "转机"
    ),

    Exercise(
        id = "u81_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞机 已经 降落 了。",
        targetPinyin = "Fēijī yǐjīng jiàngluò le.",
        targetTranslation = "Pesawat sudah mendarat.",
        correctAnswer = "Pesawat sudah mendarat.",
        audioToSpeak = "飞机已经降落了。",
        options = listOf(
            "Pesawat sudah mendarat.",
            "Sekarang mulai naik pesawat.",
            "Permisi, di mana kursi saya?",
            "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat."
        )
    ),

    Exercise(
        id = "u81_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 需要 在 香港 转机。",
        targetPinyin = "Wǒ xūyào zài Xiānggǎng zhuǎnjī.",
        targetTranslation = "Saya perlu transit pesawat di Hong Kong.",
        correctAnswer = "Saya perlu transit pesawat di Hong Kong.",
        illustrationRes = 0,
        audioToSpeak = "我需要在香港转机。",
        options = listOf(
            "Saya perlu transit pesawat di Hong Kong.",
            "Penerbangan kita akan mendarat sepuluh menit lagi.",
            "Rapat ditunda satu jam.",
            "Penerbangan hari ini dibatalkan."
        )
    ),

    Exercise(
        id = "u81_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesawat sudah mendarat.",
        targetHanzi = "飞机 已经 降落 了。",
        targetPinyin = "Fēijī yǐjīng jiàngluò le.",
        wordChips = listOf("飞机:Fēijī", "已经:yǐjīng", "了。:le.", "降落:jiàngluò"),
        correctAnswer = "飞机,已经,降落,了。",
        illustrationRes = 0,
        audioToSpeak = "飞机已经降落了。"
    ),

    Exercise(
        id = "u81_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya perlu transit pesawat di Hong Kong.",
        targetHanzi = "我 需要 在 香港 转机。",
        targetPinyin = "Wǒ xūyào zài Xiānggǎng zhuǎnjī.",
        wordChips = listOf("在:zài", "香港:Xiānggǎng", "转机。:zhuǎnjī.", "需要:xūyào", "我:Wǒ"),
        correctAnswer = "我,需要,在,香港,转机。",
        audioToSpeak = "我需要在香港转机。"
    )
)

val bab81Stage4Part2Exercises = listOf(
    Exercise(
        id = "u81_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转机",
        targetPinyin = "zhuǎnjī",
        targetTranslation = "Transit pesawat",
        correctAnswer = "Transit pesawat",
        audioToSpeak = "转机",
        pictureOptions = listOf(
            PictureOption("u81_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u81_s4_p2_opt1_1", "Transit pesawat", "", R.drawable.art_tour_airport, true),
            PictureOption("u81_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u81_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u81_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降落",
        targetPinyin = "jiàngluò",
        targetTranslation = "Mendarat",
        correctAnswer = "Mendarat",
        audioToSpeak = "降落",
        pictureOptions = listOf(
            PictureOption("u81_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u81_s4_p2_opt2_1", "Mendarat", "", R.drawable.art_pos_down, true),
            PictureOption("u81_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u81_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u81_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航班",
        targetPinyin = "hángbān",
        targetTranslation = "Penerbangan",
        correctAnswer = "Penerbangan",
        audioToSpeak = "航班",
        pictureOptions = listOf(
            PictureOption("u81_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u81_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u81_s4_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u81_s4_p2_q3_pc1_opt4", "Penerbangan", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u81_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s4_p2_m3_1", "航班", "hángbān", "Penerbangan"),
            MatchPairItem("u81_s4_p2_m3_2", "转机", "zhuǎnjī", "Transit pesawat"),
            MatchPairItem("u81_s4_p2_m3_3", "降落", "jiàngluò", "Mendarat")
        )
    ),

    Exercise(
        id = "u81_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Transit pesawat",
        sentenceWithBlank = "转机 (________)",
        targetHanzi = "转机",
        targetPinyin = "zhuǎnjī",
        correctAnswer = "zhuanji",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "j", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "转机"
    ),

    Exercise(
        id = "u81_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendarat",
        sentenceWithBlank = "降落 (________)",
        targetHanzi = "降落",
        targetPinyin = "jiàngluò",
        correctAnswer = "jiangluo",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "l", "u", "o", "e", "h", "s", "t"),
        audioToSpeak = "降落"
    ),

    Exercise(
        id = "u81_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 这趟 航班 几点 起飞？",
        targetPinyin = "Qǐngwèn zhètàng hángbān jǐdiǎn qǐfēi?",
        targetTranslation = "Permisi, penerbangan ini lepas landas jam berapa?",
        correctAnswer = "Permisi, penerbangan ini lepas landas jam berapa?",
        audioToSpeak = "请问这趟航班几点起飞？",
        options = listOf(
            "Permisi, penerbangan ini lepas landas jam berapa?",
            "Permisi, di mana kursi saya?",
            "Setelah melewati pemeriksaan keamanan kita pergi naik pesawat.",
            "Pesawat sudah mendarat."
        )
    ),

    Exercise(
        id = "u81_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们的 航班 十分钟 后 就要 降落。",
        targetPinyin = "Wǒmende hángbān shífēnzhōng hòu jiùyào jiàngluò.",
        targetTranslation = "Penerbangan kita akan mendarat sepuluh menit lagi.",
        correctAnswer = "Penerbangan kita akan mendarat sepuluh menit lagi.",
        illustrationRes = 0,
        audioToSpeak = "我们的航班十分钟后就要降落。",
        options = listOf(
            "Penerbangan kita akan mendarat sepuluh menit lagi.",
            "Rapat ditunda satu jam.",
            "Penerbangan hari ini dibatalkan.",
            "Terima kasih kamu segera memberi tahu saya."
        )
    ),

    Exercise(
        id = "u81_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, penerbangan ini lepas landas jam berapa?",
        targetHanzi = "请问 这趟 航班 几点 起飞？",
        targetPinyin = "Qǐngwèn zhètàng hángbān jǐdiǎn qǐfēi?",
        wordChips = listOf("请问:Qǐngwèn", "这趟:zhètàng", "航班:hángbān", "起飞？:qǐfēi?", "几点:jǐdiǎn"),
        correctAnswer = "请问,这趟,航班,几点,起飞？",
        illustrationRes = 0,
        audioToSpeak = "请问这趟航班几点起飞？"
    ),

    Exercise(
        id = "u81_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penerbangan kita akan mendarat sepuluh menit lagi.",
        targetHanzi = "我们的 航班 十分钟 后 就要 降落。",
        targetPinyin = "Wǒmende hángbān shífēnzhōng hòu jiùyào jiàngluò.",
        wordChips = listOf("就要:jiùyào", "后:hòu", "我们的:Wǒmende", "降落。:jiàngluò.", "航班:hángbān", "十分钟:shífēnzhōng"),
        correctAnswer = "我们的,航班,十分钟,后,就要,降落。",
        audioToSpeak = "我们的航班十分钟后就要降落。"
    )
)
