package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage6Part1Exercises = listOf(
    Exercise(
        id = "u103_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他不光说，还写。",
        targetPinyin = "Tā bùguāng shuō, hái xiě.",
        targetTranslation = "Dia tidak hanya bicara, juga menulis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不光:bùguāng", "写。:xiě.", "还:hái", "说，:shuō,", "他:Tā"),
        correctAnswer = "他,不光,说，,还,写。",
        audioToSpeak = "他不光说，还写。"
    ),
    Exercise(
        id = "u103_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水果既便宜又好吃。",
        targetPinyin = "Shuǐguǒ jì piányi yòu hǎochī.",
        targetTranslation = "Buahnya murah sekaligus enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("便宜:piányi", "水果:Shuǐguǒ", "又:yòu", "好吃。:hǎochī.", "既:jì"),
        correctAnswer = "水果,既,便宜,又,好吃。",
        audioToSpeak = "水果既便宜又好吃。"
    ),
    Exercise(
        id = "u103_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他不光说，还写。",
        targetPinyin = "Tā bùguāng shuō, hái xiě.",
        targetTranslation = "Dia tidak hanya bicara, juga menulis.",
        sentenceWithBlank = "____ 不光 说， 还 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "写。:xiě.", "不光:bùguāng", "还:hái"),
        correctAnswer = "他,写。",
        audioToSpeak = "他不光说，还写。"
    ),
    Exercise(
        id = "u103_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水果既便宜又好吃。",
        targetPinyin = "Shuǐguǒ jì piányi yòu hǎochī.",
        targetTranslation = "Buahnya murah sekaligus enak.",
        sentenceWithBlank = "____ 既 便宜 又 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水果:Shuǐguǒ", "好吃。:hǎochī.", "便宜:piányi", "又:yòu"),
        correctAnswer = "水果,好吃。",
        audioToSpeak = "水果既便宜又好吃。"
    ),
    Exercise(
        id = "u103_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不光",
        targetPinyin = "bùguāng",
        targetTranslation = "Tidak hanya",
        correctAnswer = "Tidak hanya",
        audioToSpeak = "不光",
        pictureOptions = listOf(
            PictureOption("u103_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u103_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u103_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u103_s6_p1_opt1_1", "Tidak hanya", "", R.drawable.art_sun_morning, true)
        )
    ),

    Exercise(
        id = "u103_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "既",
        targetPinyin = "jì",
        targetTranslation = "Baik ... maupun ...",
        correctAnswer = "Baik ... maupun ...",
        audioToSpeak = "既",
        pictureOptions = listOf(
            PictureOption("u103_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u103_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u103_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u103_s6_p1_opt2_1", "Baik ... maupun ...", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u103_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对于",
        targetPinyin = "duìyú",
        targetTranslation = "Mengenai / terhadap",
        correctAnswer = "Mengenai / terhadap",
        audioToSpeak = "对于",
        pictureOptions = listOf(
            PictureOption("u103_s6_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u103_s6_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u103_s6_p1_q3_pc1_opt3", "Mengenai / terhadap", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u103_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u103_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s6_p1_m3_1", "不光", "bùguāng", "Tidak hanya"),
            MatchPairItem("u103_s6_p1_m3_2", "既", "jì", "Baik ... maupun ..."),
            MatchPairItem("u103_s6_p1_m3_3", "对于", "duìyú", "Mengenai / terhadap")
        )
    ),

    Exercise(
        id = "u103_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak hanya",
        sentenceWithBlank = "不光 (________)",
        targetHanzi = "不光",
        targetPinyin = "bùguāng",
        correctAnswer = "buguang",
        keyboardKeys = listOf("b", "u", "g", "a", "n", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "不光"
    ),

    Exercise(
        id = "u103_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Baik ... maupun ...",
        sentenceWithBlank = "既 (________)",
        targetHanzi = "既",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "既"
    ),

    Exercise(
        id = "u103_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 不光 说， 还 写。",
        targetPinyin = "Tā bùguāng shuō, hái xiě.",
        targetTranslation = "Dia tidak hanya bicara, juga menulis.",
        correctAnswer = "Dia tidak hanya bicara, juga menulis.",
        audioToSpeak = "他不光说，还写。",
        options = listOf(
            "Dia tidak hanya bicara, juga menulis.",
            "Jika hujan, aku tidak pergi.",
            "Tak peduli sesibuk apa pun, tetap harus makan.",
            "Jika ada waktu luang, datanglah menemuiku."
        )
    ),

    Exercise(
        id = "u103_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "水果 既 便宜 又 好吃。",
        targetPinyin = "Shuǐguǒ jì piányi yòu hǎochī.",
        targetTranslation = "Buahnya murah sekaligus enak.",
        correctAnswer = "Buahnya murah sekaligus enak.",
        illustrationRes = 0,
        audioToSpeak = "水果既便宜又好吃。",
        options = listOf(
            "Buahnya murah sekaligus enak.",
            "Dia tidak hanya bicara, juga menulis.",
            "Mengenai hal ini, aku punya pendapat sendiri.",
            "Baju ini bagus sekaligus hangat."
        )
    ),

    Exercise(
        id = "u103_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia tidak hanya bicara, juga menulis.",
        targetHanzi = "他 不光 说， 还 写。",
        targetPinyin = "Tā bùguāng shuō, hái xiě.",
        wordChips = listOf("不光:bùguāng", "写。:xiě.", "还:hái", "说，:shuō,", "他:Tā"),
        correctAnswer = "他,不光,说，,还,写。",
        illustrationRes = 0,
        audioToSpeak = "他不光说，还写。"
    ),

    Exercise(
        id = "u103_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buahnya murah sekaligus enak.",
        targetHanzi = "水果 既 便宜 又 好吃。",
        targetPinyin = "Shuǐguǒ jì piányi yòu hǎochī.",
        wordChips = listOf("便宜:piányi", "水果:Shuǐguǒ", "又:yòu", "好吃。:hǎochī.", "既:jì"),
        correctAnswer = "水果,既,便宜,又,好吃。",
        audioToSpeak = "水果既便宜又好吃。"
    )
)

val bab103Stage6Part2Exercises = listOf(
    Exercise(
        id = "u103_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "既",
        targetPinyin = "jì",
        targetTranslation = "Baik ... maupun ...",
        correctAnswer = "Baik ... maupun ...",
        audioToSpeak = "既",
        pictureOptions = listOf(
            PictureOption("u103_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u103_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u103_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u103_s6_p2_opt1_1", "Baik ... maupun ...", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u103_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对于",
        targetPinyin = "duìyú",
        targetTranslation = "Mengenai / terhadap",
        correctAnswer = "Mengenai / terhadap",
        audioToSpeak = "对于",
        pictureOptions = listOf(
            PictureOption("u103_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u103_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u103_s6_p2_opt2_1", "Mengenai / terhadap", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u103_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u103_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不光",
        targetPinyin = "bùguāng",
        targetTranslation = "Tidak hanya",
        correctAnswer = "Tidak hanya",
        audioToSpeak = "不光",
        pictureOptions = listOf(
            PictureOption("u103_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u103_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u103_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u103_s6_p2_q3_pc1_opt2", "Tidak hanya", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u103_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s6_p2_m3_1", "不光", "bùguāng", "Tidak hanya"),
            MatchPairItem("u103_s6_p2_m3_2", "既", "jì", "Baik ... maupun ..."),
            MatchPairItem("u103_s6_p2_m3_3", "对于", "duìyú", "Mengenai / terhadap")
        )
    ),

    Exercise(
        id = "u103_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Baik ... maupun ...",
        sentenceWithBlank = "既 (________)",
        targetHanzi = "既",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "既"
    ),

    Exercise(
        id = "u103_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengenai / terhadap",
        sentenceWithBlank = "对于 (________)",
        targetHanzi = "对于",
        targetPinyin = "duìyú",
        correctAnswer = "duiyu",
        keyboardKeys = listOf("d", "u", "i", "y", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "对于"
    ),

    Exercise(
        id = "u103_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对于 这件事， 我 有 自己的 看法。",
        targetPinyin = "Duìyú zhèjiànshì, wǒ yǒu zìjǐde kànfǎ.",
        targetTranslation = "Mengenai hal ini, aku punya pendapat sendiri.",
        correctAnswer = "Mengenai hal ini, aku punya pendapat sendiri.",
        audioToSpeak = "对于这件事，我有自己的看法。",
        options = listOf(
            "Mengenai hal ini, aku punya pendapat sendiri.",
            "Tak peduli sesibuk apa pun, tetap harus makan.",
            "Jika ada waktu luang, datanglah menemuiku.",
            "Kalau ada pertanyaan jangan ragu tanya aku."
        )
    ),

    Exercise(
        id = "u103_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这件 衣服 既 好看 又 暖和。",
        targetPinyin = "Zhèjiàn yīfu jì hǎokàn yòu nuǎnhuo.",
        targetTranslation = "Baju ini bagus sekaligus hangat.",
        correctAnswer = "Baju ini bagus sekaligus hangat.",
        illustrationRes = 0,
        audioToSpeak = "这件衣服既好看又暖和。",
        options = listOf(
            "Baju ini bagus sekaligus hangat.",
            "Buahnya murah sekaligus enak.",
            "Mengenai hal ini, aku punya pendapat sendiri.",
            "Tolong tekan bel pintu sebentar."
        )
    ),

    Exercise(
        id = "u103_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengenai hal ini, aku punya pendapat sendiri.",
        targetHanzi = "对于 这件事， 我 有 自己的 看法。",
        targetPinyin = "Duìyú zhèjiànshì, wǒ yǒu zìjǐde kànfǎ.",
        wordChips = listOf("有:yǒu", "我:wǒ", "对于:Duìyú", "看法。:kànfǎ.", "自己的:zìjǐde", "这件事，:zhèjiànshì,"),
        correctAnswer = "对于,这件事，,我,有,自己的,看法。",
        illustrationRes = 0,
        audioToSpeak = "对于这件事，我有自己的看法。"
    ),

    Exercise(
        id = "u103_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Baju ini bagus sekaligus hangat.",
        targetHanzi = "这件 衣服 既 好看 又 暖和。",
        targetPinyin = "Zhèjiàn yīfu jì hǎokàn yòu nuǎnhuo.",
        wordChips = listOf("既:jì", "好看:hǎokàn", "衣服:yīfu", "又:yòu", "这件:Zhèjiàn", "暖和。:nuǎnhuo."),
        correctAnswer = "这件,衣服,既,好看,又,暖和。",
        audioToSpeak = "这件衣服既好看又暖和。"
    )
)
