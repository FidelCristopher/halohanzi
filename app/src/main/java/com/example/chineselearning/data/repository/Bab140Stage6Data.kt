package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab140Stage6Part1Exercises = listOf(
    Exercise(
        id = "u140_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她独自去旅游。",
        targetPinyin = "Tā dúzì qù lǚyóu.",
        targetTranslation = "Dia pergi berwisata sendirian.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("旅游。:lǚyóu.", "独自:dúzì", "她:Tā", "去:qù"),
        correctAnswer = "她,独自,去,旅游。",
        audioToSpeak = "她独自去旅游。"
    ),
    Exercise(
        id = "u140_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "门会自动打开。",
        targetPinyin = "Mén huì zìdòng dǎkāi.",
        targetTranslation = "Pintu akan terbuka secara otomatis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("打开。:dǎkāi.", "门:Mén", "会:huì", "自动:zìdòng"),
        correctAnswer = "门,会,自动,打开。",
        audioToSpeak = "门会自动打开。"
    ),
    Exercise(
        id = "u140_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她独自去旅游。",
        targetPinyin = "Tā dúzì qù lǚyóu.",
        targetTranslation = "Dia pergi berwisata sendirian.",
        sentenceWithBlank = "____ 独自 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "旅游。:lǚyóu.", "独自:dúzì", "去:qù"),
        correctAnswer = "她,旅游。",
        audioToSpeak = "她独自去旅游。"
    ),
    Exercise(
        id = "u140_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "门会自动打开。",
        targetPinyin = "Mén huì zìdòng dǎkāi.",
        targetTranslation = "Pintu akan terbuka secara otomatis.",
        sentenceWithBlank = "____ 会 自动 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("门:Mén", "打开。:dǎkāi.", "会:huì", "自动:zìdòng"),
        correctAnswer = "门,打开。",
        audioToSpeak = "门会自动打开。"
    ),
    Exercise(
        id = "u140_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独自",
        targetPinyin = "dúzì",
        targetTranslation = "sendirian",
        correctAnswer = "sendirian",
        audioToSpeak = "独自",
        pictureOptions = listOf(
            PictureOption("u140_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u140_s6_p1_opt1_1", "sendirian", "", R.drawable.art_person_single, true),
            PictureOption("u140_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u140_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u140_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲自",
        targetPinyin = "qīnzì",
        targetTranslation = "sendiri, secara langsung",
        correctAnswer = "sendiri, secara langsung",
        audioToSpeak = "亲自",
        pictureOptions = listOf(
            PictureOption("u140_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u140_s6_p1_opt2_1", "sendiri, secara langsung", "", R.drawable.art_person_single, true),
            PictureOption("u140_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u140_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自动",
        targetPinyin = "zìdòng",
        targetTranslation = "otomatis",
        correctAnswer = "otomatis",
        audioToSpeak = "自动",
        pictureOptions = listOf(
            PictureOption("u140_s6_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u140_s6_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s6_p1_q3_pc1_opt2", "otomatis", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u140_s6_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u140_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s6_p1_m3_1", "独自", "dúzì", "sendirian"),
            MatchPairItem("u140_s6_p1_m3_2", "亲自", "qīnzì", "sendiri, secara langsung"),
            MatchPairItem("u140_s6_p1_m3_3", "自动", "zìdòng", "otomatis")
        )
    ),

    Exercise(
        id = "u140_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendirian",
        sentenceWithBlank = "独自 (________)",
        targetHanzi = "独自",
        targetPinyin = "dúzì",
        correctAnswer = "duzi",
        keyboardKeys = listOf("d", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "独自"
    ),

    Exercise(
        id = "u140_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendiri, secara langsung",
        sentenceWithBlank = "亲自 (________)",
        targetHanzi = "亲自",
        targetPinyin = "qīnzì",
        correctAnswer = "qinzi",
        keyboardKeys = listOf("q", "i", "n", "z", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "亲自"
    ),

    Exercise(
        id = "u140_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 独自 去 旅游。",
        targetPinyin = "Tā dúzì qù lǚyóu.",
        targetTranslation = "Dia pergi berwisata sendirian.",
        correctAnswer = "Dia pergi berwisata sendirian.",
        audioToSpeak = "她独自去旅游。",
        options = listOf(
            "Dia pergi berwisata sendirian.",
            "Ini hanyalah kebetulan.",
            "Dia ternyata melupakan nama saya.",
            "Saya secara kebetulan bertemu dengannya di jalan."
        )
    ),

    Exercise(
        id = "u140_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "门 会 自动 打开。",
        targetPinyin = "Mén huì zìdòng dǎkāi.",
        targetTranslation = "Pintu akan terbuka secara otomatis.",
        correctAnswer = "Pintu akan terbuka secara otomatis.",
        illustrationRes = 0,
        audioToSpeak = "门会自动打开。",
        options = listOf(
            "Pintu akan terbuka secara otomatis.",
            "Dia pergi berwisata sendirian.",
            "Ibu memasak makan malam sendiri untuk saya.",
            "Dia sering berjalan-jalan sendirian di taman."
        )
    ),

    Exercise(
        id = "u140_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia pergi berwisata sendirian.",
        targetHanzi = "她 独自 去 旅游。",
        targetPinyin = "Tā dúzì qù lǚyóu.",
        wordChips = listOf("旅游。:lǚyóu.", "独自:dúzì", "她:Tā", "去:qù"),
        correctAnswer = "她,独自,去,旅游。",
        illustrationRes = 0,
        audioToSpeak = "她独自去旅游。"
    ),

    Exercise(
        id = "u140_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pintu akan terbuka secara otomatis.",
        targetHanzi = "门 会 自动 打开。",
        targetPinyin = "Mén huì zìdòng dǎkāi.",
        wordChips = listOf("打开。:dǎkāi.", "门:Mén", "会:huì", "自动:zìdòng"),
        correctAnswer = "门,会,自动,打开。",
        audioToSpeak = "门会自动打开。"
    )
)

val bab140Stage6Part2Exercises = listOf(
    Exercise(
        id = "u140_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲自",
        targetPinyin = "qīnzì",
        targetTranslation = "sendiri, secara langsung",
        correctAnswer = "sendiri, secara langsung",
        audioToSpeak = "亲自",
        pictureOptions = listOf(
            PictureOption("u140_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u140_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u140_s6_p2_opt1_1", "sendiri, secara langsung", "", R.drawable.art_person_single, true),
            PictureOption("u140_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u140_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自动",
        targetPinyin = "zìdòng",
        targetTranslation = "otomatis",
        correctAnswer = "otomatis",
        audioToSpeak = "自动",
        pictureOptions = listOf(
            PictureOption("u140_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u140_s6_p2_opt2_1", "otomatis", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u140_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u140_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独自",
        targetPinyin = "dúzì",
        targetTranslation = "sendirian",
        correctAnswer = "sendirian",
        audioToSpeak = "独自",
        pictureOptions = listOf(
            PictureOption("u140_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u140_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u140_s6_p2_q3_pc1_opt1", "sendirian", "", R.drawable.art_person_single, true),
            PictureOption("u140_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u140_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s6_p2_m3_1", "独自", "dúzì", "sendirian"),
            MatchPairItem("u140_s6_p2_m3_2", "亲自", "qīnzì", "sendiri, secara langsung"),
            MatchPairItem("u140_s6_p2_m3_3", "自动", "zìdòng", "otomatis")
        )
    ),

    Exercise(
        id = "u140_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendiri, secara langsung",
        sentenceWithBlank = "亲自 (________)",
        targetHanzi = "亲自",
        targetPinyin = "qīnzì",
        correctAnswer = "qinzi",
        keyboardKeys = listOf("q", "i", "n", "z", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "亲自"
    ),

    Exercise(
        id = "u140_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "otomatis",
        sentenceWithBlank = "自动 (________)",
        targetHanzi = "自动",
        targetPinyin = "zìdòng",
        correctAnswer = "zidong",
        keyboardKeys = listOf("z", "i", "d", "o", "n", "g", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "自动"
    ),

    Exercise(
        id = "u140_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 亲自 为 我 做 晚饭。",
        targetPinyin = "Māma qīnzì wéi wǒ zuò wǎnfàn.",
        targetTranslation = "Ibu memasak makan malam sendiri untuk saya.",
        correctAnswer = "Ibu memasak makan malam sendiri untuk saya.",
        audioToSpeak = "妈妈亲自为我做晚饭。",
        options = listOf(
            "Ibu memasak makan malam sendiri untuk saya.",
            "Dia ternyata melupakan nama saya.",
            "Saya secara kebetulan bertemu dengannya di jalan.",
            "Dia masih tetap bekerja."
        )
    ),

    Exercise(
        id = "u140_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 经常 独自 在 公园 散步。",
        targetPinyin = "Tā jīngcháng dúzì zài gōngyuán sànbù.",
        targetTranslation = "Dia sering berjalan-jalan sendirian di taman.",
        correctAnswer = "Dia sering berjalan-jalan sendirian di taman.",
        illustrationRes = 0,
        audioToSpeak = "他经常独自在公园散步。",
        options = listOf(
            "Dia sering berjalan-jalan sendirian di taman.",
            "Pintu akan terbuka secara otomatis.",
            "Ibu memasak makan malam sendiri untuk saya.",
            "Kakak laki-laki berusaha keras mencari uang."
        )
    ),

    Exercise(
        id = "u140_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu memasak makan malam sendiri untuk saya.",
        targetHanzi = "妈妈 亲自 为 我 做 晚饭。",
        targetPinyin = "Māma qīnzì wéi wǒ zuò wǎnfàn.",
        wordChips = listOf("妈妈:Māma", "为:wéi", "晚饭。:wǎnfàn.", "做:zuò", "我:wǒ", "亲自:qīnzì"),
        correctAnswer = "妈妈,亲自,为,我,做,晚饭。",
        illustrationRes = 0,
        audioToSpeak = "妈妈亲自为我做晚饭。"
    ),

    Exercise(
        id = "u140_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sering berjalan-jalan sendirian di taman.",
        targetHanzi = "他 经常 独自 在 公园 散步。",
        targetPinyin = "Tā jīngcháng dúzì zài gōngyuán sànbù.",
        wordChips = listOf("他:Tā", "独自:dúzì", "公园:gōngyuán", "散步。:sànbù.", "在:zài", "经常:jīngcháng"),
        correctAnswer = "他,经常,独自,在,公园,散步。",
        audioToSpeak = "他经常独自在公园散步。"
    )
)
