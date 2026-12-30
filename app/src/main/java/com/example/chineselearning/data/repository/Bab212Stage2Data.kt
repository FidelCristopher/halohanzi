package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab212Stage2Part1Exercises = listOf(
    Exercise(
        id = "u212_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "适量的有氧运动对心脏非常有益",
        targetPinyin = "Shìliàng de yǒuyǎng yùndòng duì xīnzàng fēicháng yǒuyì",
        targetTranslation = "Olahraga aerobik secukupnya sangat baik untuk jantung.",
        dialogueSpeakerText = "新鲜水果里含有丰富的维生素",
        dialogueSpeakerPinyin = "Xīnxiān shuǐguǒ lǐ hányǒu fēngfù de wéishēngsù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("运动:yùndòng", "适量:Shìliàng", "有氧:yǒuyǎng", "对:duì", "心脏:xīnzàng", "有益:yǒuyì", "的:de", "非常:fēicháng"),
        correctAnswer = "适量,的,有氧,运动,对,心脏,非常,有益",
        audioToSpeak = "适量的有氧运动对心脏非常有益"
    ),
    Exercise(
        id = "u212_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新鲜水果里含有丰富的维生素",
        targetPinyin = "Xīnxiān shuǐguǒ lǐ hányǒu fēngfù de wéishēngsù",
        targetTranslation = "Buah segar mengandung banyak vitamin.",
        dialogueSpeakerText = "适量的有氧运动对心脏非常有益",
        dialogueSpeakerPinyin = "Shìliàng de yǒuyǎng yùndòng duì xīnzàng fēicháng yǒuyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("水果:shuǐguǒ", "里:lǐ", "丰富:fēngfù", "的:de", "新鲜:Xīnxiān", "含有:hányǒu", "维生素:wéishēngsù"),
        correctAnswer = "新鲜,水果,里,含有,丰富,的,维生素",
        audioToSpeak = "新鲜水果里含有丰富的维生素"
    ),
    Exercise(
        id = "u212_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "适量的有氧运动对心脏非常有益",
        targetPinyin = "Shìliàng de yǒuyǎng yùndòng duì xīnzàng fēicháng yǒuyì",
        targetTranslation = "Olahraga aerobik secukupnya sangat baik untuk jantung.",
        sentenceWithBlank = "____ 的 有氧 运动 对 心脏 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("适量:Shìliàng", "有益:yǒuyì", "运动:yùndòng", "有氧:yǒuyǎng"),
        correctAnswer = "适量,有益",
        audioToSpeak = "适量的有氧运动对心脏非常有益"
    ),
    Exercise(
        id = "u212_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新鲜水果里含有丰富的维生素",
        targetPinyin = "Xīnxiān shuǐguǒ lǐ hányǒu fēngfù de wéishēngsù",
        targetTranslation = "Buah segar mengandung banyak vitamin.",
        sentenceWithBlank = "____ 水果 里 含有 丰富 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新鲜:Xīnxiān", "维生素:wéishēngsù", "水果:shuǐguǒ", "里:lǐ"),
        correctAnswer = "新鲜,维生素",
        audioToSpeak = "新鲜水果里含有丰富的维生素"
    ),
    Exercise(
        id = "u212_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心脏",
        targetPinyin = "xīnzàng",
        targetTranslation = "jantung",
        correctAnswer = "jantung",
        audioToSpeak = "心脏",
        pictureOptions = listOf(
            PictureOption("u212_s2_p1_opt1_1", "jantung", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u212_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u212_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u212_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维生素",
        targetPinyin = "wéishēngsù",
        targetTranslation = "vitamin",
        correctAnswer = "vitamin",
        audioToSpeak = "维生素",
        pictureOptions = listOf(
            PictureOption("u212_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u212_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u212_s2_p1_opt2_1", "vitamin", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u212_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u212_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保暖",
        targetPinyin = "bǎonuǎn",
        targetTranslation = "menjaga kehangatan tubuh",
        correctAnswer = "menjaga kehangatan tubuh",
        audioToSpeak = "保暖",
        pictureOptions = listOf(
            PictureOption("u212_s2_p1_q3_pc1_opt2", "menjaga kehangatan tubuh", "", R.drawable.art_weather_cold, true),
            PictureOption("u212_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u212_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u212_s2_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u212_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s2_p1_m3_1", "心脏", "xīnzàng", "jantung"),
            MatchPairItem("u212_s2_p1_m3_2", "维生素", "wéishēngsù", "vitamin"),
            MatchPairItem("u212_s2_p1_m3_3", "保暖", "bǎonuǎn", "menjaga kehangatan tubuh")
        )
    ),

    Exercise(
        id = "u212_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jantung",
        sentenceWithBlank = "心脏 (________)",
        targetHanzi = "心脏",
        targetPinyin = "xīnzàng",
        correctAnswer = "xinzang",
        keyboardKeys = listOf("x", "i", "n", "z", "a", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "心脏"
    ),

    Exercise(
        id = "u212_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "vitamin",
        sentenceWithBlank = "维生素 (________)",
        targetHanzi = "维生素",
        targetPinyin = "wéishēngsù",
        correctAnswer = "weishengsu",
        keyboardKeys = listOf("w", "e", "i", "s", "h", "n", "g", "u", "a", "o", "t", "l"),
        audioToSpeak = "维生素"
    ),

    Exercise(
        id = "u212_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "适量 的 有氧 运动 对 心脏 非常 有益",
        targetPinyin = "Shìliàng de yǒuyǎng yùndòng duì xīnzàng fēicháng yǒuyì",
        targetTranslation = "Olahraga aerobik secukupnya sangat baik untuk jantung.",
        correctAnswer = "Olahraga aerobik secukupnya sangat baik untuk jantung.",
        audioToSpeak = "适量的有氧运动对心脏非常有益",
        options = listOf(
            "Olahraga aerobik secukupnya sangat baik untuk jantung.",
            "Suhu turun, keluar rumah harus jaga kehangatan tubuh.",
            "Mantel kasmir ini selain ringan juga sangat hangat.",
            "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini."
        )
    ),

    Exercise(
        id = "u212_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新鲜 水果 里 含有 丰富 的 维生素",
        targetPinyin = "Xīnxiān shuǐguǒ lǐ hányǒu fēngfù de wéishēngsù",
        targetTranslation = "Buah segar mengandung banyak vitamin.",
        correctAnswer = "Buah segar mengandung banyak vitamin.",
        illustrationRes = 0,
        audioToSpeak = "新鲜水果里含有丰富的维生素",
        options = listOf(
            "Buah segar mengandung banyak vitamin.",
            "Di mata saya ayah adalah teladan terbaik.",
            "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.",
            "Semoga harapan ulang tahunmu segera terwujud."
        )
    ),

    Exercise(
        id = "u212_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga aerobik secukupnya sangat baik untuk jantung.",
        targetHanzi = "适量 的 有氧 运动 对 心脏 非常 有益",
        targetPinyin = "Shìliàng de yǒuyǎng yùndòng duì xīnzàng fēicháng yǒuyì",
        wordChips = listOf("运动:yùndòng", "适量:Shìliàng", "有氧:yǒuyǎng", "对:duì", "心脏:xīnzàng", "有益:yǒuyì", "的:de", "非常:fēicháng"),
        correctAnswer = "适量,的,有氧,运动,对,心脏,非常,有益",
        illustrationRes = 0,
        audioToSpeak = "适量的有氧运动对心脏非常有益"
    ),

    Exercise(
        id = "u212_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buah segar mengandung banyak vitamin.",
        targetHanzi = "新鲜 水果 里 含有 丰富 的 维生素",
        targetPinyin = "Xīnxiān shuǐguǒ lǐ hányǒu fēngfù de wéishēngsù",
        wordChips = listOf("水果:shuǐguǒ", "里:lǐ", "丰富:fēngfù", "的:de", "新鲜:Xīnxiān", "含有:hányǒu", "维生素:wéishēngsù"),
        correctAnswer = "新鲜,水果,里,含有,丰富,的,维生素",
        audioToSpeak = "新鲜水果里含有丰富的维生素"
    )
)

val bab212Stage2Part2Exercises = listOf(
    Exercise(
        id = "u212_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维生素",
        targetPinyin = "wéishēngsù",
        targetTranslation = "vitamin",
        correctAnswer = "vitamin",
        audioToSpeak = "维生素",
        pictureOptions = listOf(
            PictureOption("u212_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u212_s2_p2_opt1_1", "vitamin", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u212_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u212_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u212_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保暖",
        targetPinyin = "bǎonuǎn",
        targetTranslation = "menjaga kehangatan tubuh",
        correctAnswer = "menjaga kehangatan tubuh",
        audioToSpeak = "保暖",
        pictureOptions = listOf(
            PictureOption("u212_s2_p2_opt2_1", "menjaga kehangatan tubuh", "", R.drawable.art_weather_cold, true),
            PictureOption("u212_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u212_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u212_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u212_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心脏",
        targetPinyin = "xīnzàng",
        targetTranslation = "jantung",
        correctAnswer = "jantung",
        audioToSpeak = "心脏",
        pictureOptions = listOf(
            PictureOption("u212_s2_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u212_s2_p2_q3_pc1_opt4", "jantung", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u212_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u212_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s2_p2_m3_1", "心脏", "xīnzàng", "jantung"),
            MatchPairItem("u212_s2_p2_m3_2", "维生素", "wéishēngsù", "vitamin"),
            MatchPairItem("u212_s2_p2_m3_3", "保暖", "bǎonuǎn", "menjaga kehangatan tubuh")
        )
    ),

    Exercise(
        id = "u212_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "vitamin",
        sentenceWithBlank = "维生素 (________)",
        targetHanzi = "维生素",
        targetPinyin = "wéishēngsù",
        correctAnswer = "weishengsu",
        keyboardKeys = listOf("w", "e", "i", "s", "h", "n", "g", "u", "a", "o", "t", "l"),
        audioToSpeak = "维生素"
    ),

    Exercise(
        id = "u212_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjaga kehangatan tubuh",
        sentenceWithBlank = "保暖 (________)",
        targetHanzi = "保暖",
        targetPinyin = "bǎonuǎn",
        correctAnswer = "baonuan",
        keyboardKeys = listOf("b", "a", "o", "n", "u", "e", "i", "g", "h", "s", "t", "l"),
        audioToSpeak = "保暖"
    ),

    Exercise(
        id = "u212_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "降温 了 出门 一定 要 注意 防寒 保暖",
        targetPinyin = "Jiàngwēn le chūmén yídìng yào zhùyì fánghán bǎonuǎn",
        targetTranslation = "Suhu turun, keluar rumah harus jaga kehangatan tubuh.",
        correctAnswer = "Suhu turun, keluar rumah harus jaga kehangatan tubuh.",
        audioToSpeak = "降温了出门一定要注意防寒保暖",
        options = listOf(
            "Suhu turun, keluar rumah harus jaga kehangatan tubuh.",
            "Mantel kasmir ini selain ringan juga sangat hangat.",
            "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
            "Di mata saya ayah adalah teladan terbaik."
        )
    ),

    Exercise(
        id = "u212_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 羊绒 大衣 既 轻便 又 非常 保暖",
        targetPinyin = "Zhè jiàn yángróng dàyī jì qīngbiàn yòu fēicháng bǎonuǎn",
        targetTranslation = "Mantel kasmir ini selain ringan juga sangat hangat.",
        correctAnswer = "Mantel kasmir ini selain ringan juga sangat hangat.",
        illustrationRes = 0,
        audioToSpeak = "这件羊绒大衣既轻便又非常保暖",
        options = listOf(
            "Mantel kasmir ini selain ringan juga sangat hangat.",
            "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.",
            "Semoga harapan ulang tahunmu segera terwujud.",
            "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting."
        )
    ),

    Exercise(
        id = "u212_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu turun, keluar rumah harus jaga kehangatan tubuh.",
        targetHanzi = "降温 了 出门 一定 要 注意 防寒 保暖",
        targetPinyin = "Jiàngwēn le chūmén yídìng yào zhùyì fánghán bǎonuǎn",
        wordChips = listOf("降温:Jiàngwēn", "一定:yídìng", "保暖:bǎonuǎn", "了:le", "要:yào", "注意:zhùyì", "出门:chūmén", "防寒:fánghán"),
        correctAnswer = "降温,了,出门,一定,要,注意,防寒,保暖",
        illustrationRes = 0,
        audioToSpeak = "降温了出门一定要注意防寒保暖"
    ),

    Exercise(
        id = "u212_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mantel kasmir ini selain ringan juga sangat hangat.",
        targetHanzi = "这 件 羊绒 大衣 既 轻便 又 非常 保暖",
        targetPinyin = "Zhè jiàn yángróng dàyī jì qīngbiàn yòu fēicháng bǎonuǎn",
        wordChips = listOf("大衣:dàyī", "保暖:bǎonuǎn", "又:yòu", "轻便:qīngbiàn", "件:jiàn", "既:jì", "这:Zhè", "非常:fēicháng", "羊绒:yángróng"),
        correctAnswer = "这,件,羊绒,大衣,既,轻便,又,非常,保暖",
        audioToSpeak = "这件羊绒大衣既轻便又非常保暖"
    )
)
