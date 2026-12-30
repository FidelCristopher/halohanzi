package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage3Part1Exercises = listOf(
    Exercise(
        id = "u155_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我曾经去过上海。",
        targetPinyin = "Wǒ céngjīng qùguò Shànghǎi.",
        targetTranslation = "Saya pernah pergi ke Shanghai.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("曾经:céngjīng", "上海。:Shànghǎi.", "我:Wǒ", "去过:qùguò"),
        correctAnswer = "我,曾经,去过,上海。",
        audioToSpeak = "我曾经去过上海。"
    ),
    Exercise(
        id = "u155_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他始终坚持锻炼。",
        targetPinyin = "Tā shǐzhōng jiānchí duànliàn.",
        targetTranslation = "Dia selalu konsisten berolahraga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "坚持:jiānchí", "始终:shǐzhōng", "锻炼。:duànliàn."),
        correctAnswer = "他,始终,坚持,锻炼。",
        audioToSpeak = "他始终坚持锻炼。"
    ),
    Exercise(
        id = "u155_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我曾经去过上海。",
        targetPinyin = "Wǒ céngjīng qùguò Shànghǎi.",
        targetTranslation = "Saya pernah pergi ke Shanghai.",
        sentenceWithBlank = "____ 曾经 去过 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "上海。:Shànghǎi.", "曾经:céngjīng", "去过:qùguò"),
        correctAnswer = "我,上海。",
        audioToSpeak = "我曾经去过上海。"
    ),
    Exercise(
        id = "u155_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他始终坚持锻炼。",
        targetPinyin = "Tā shǐzhōng jiānchí duànliàn.",
        targetTranslation = "Dia selalu konsisten berolahraga.",
        sentenceWithBlank = "____ 始终 坚持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "锻炼。:duànliàn.", "坚持:jiānchí", "始终:shǐzhōng"),
        correctAnswer = "他,锻炼。",
        audioToSpeak = "他始终坚持锻炼。"
    ),
    Exercise(
        id = "u155_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体验",
        targetPinyin = "tǐyàn",
        targetTranslation = "Mengalami / pengalaman",
        correctAnswer = "Mengalami / pengalaman",
        audioToSpeak = "体验",
        pictureOptions = listOf(
            PictureOption("u155_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u155_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u155_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u155_s3_p1_opt1_1", "Mengalami / pengalaman", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u155_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "曾经",
        targetPinyin = "céngjīng",
        targetTranslation = "Pernah",
        correctAnswer = "Pernah",
        audioToSpeak = "曾经",
        pictureOptions = listOf(
            PictureOption("u155_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u155_s3_p1_opt2_1", "Pernah", "", R.drawable.art_work_gentleman, true),
            PictureOption("u155_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u155_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "始终",
        targetPinyin = "shǐzhōng",
        targetTranslation = "Dari awal hingga akhir",
        correctAnswer = "Dari awal hingga akhir",
        audioToSpeak = "始终",
        pictureOptions = listOf(
            PictureOption("u155_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u155_s3_p1_q3_pc1_opt4", "Dari awal hingga akhir", "", R.drawable.art_pos_front, true),
            PictureOption("u155_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u155_s3_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u155_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s3_p1_m3_1", "体验", "tǐyàn", "Mengalami / pengalaman"),
            MatchPairItem("u155_s3_p1_m3_2", "曾经", "céngjīng", "Pernah"),
            MatchPairItem("u155_s3_p1_m3_3", "始终", "shǐzhōng", "Dari awal hingga akhir")
        )
    ),

    Exercise(
        id = "u155_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengalami / pengalaman",
        sentenceWithBlank = "体验 (________)",
        targetHanzi = "体验",
        targetPinyin = "tǐyàn",
        correctAnswer = "tiyan",
        keyboardKeys = listOf("t", "i", "y", "a", "n", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "体验"
    ),

    Exercise(
        id = "u155_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pernah",
        sentenceWithBlank = "曾经 (________)",
        targetHanzi = "曾经",
        targetPinyin = "céngjīng",
        correctAnswer = "cengjing",
        keyboardKeys = listOf("c", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "曾经"
    ),

    Exercise(
        id = "u155_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 曾经 去过 上海。",
        targetPinyin = "Wǒ céngjīng qùguò Shànghǎi.",
        targetTranslation = "Saya pernah pergi ke Shanghai.",
        correctAnswer = "Saya pernah pergi ke Shanghai.",
        audioToSpeak = "我曾经去过上海。",
        options = listOf(
            "Saya pernah pergi ke Shanghai.",
            "Melalui pelatihan, saya menguasai keahlian baru.",
            "Dia selalu konsisten berolahraga.",
            "Saya ingin merasakan kehidupan lokal sebentar."
        )
    ),

    Exercise(
        id = "u155_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 始终 坚持 锻炼。",
        targetPinyin = "Tā shǐzhōng jiānchí duànliàn.",
        targetTranslation = "Dia selalu konsisten berolahraga.",
        correctAnswer = "Dia selalu konsisten berolahraga.",
        illustrationRes = 0,
        audioToSpeak = "他始终坚持锻炼。",
        options = listOf(
            "Dia selalu konsisten berolahraga.",
            "Semua orang bertepuk tangan meriah.",
            "Hari ini adalah waktu terbaik.",
            "Saat pertunjukan selesai terdengar tepuk tangan."
        )
    ),

    Exercise(
        id = "u155_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pernah pergi ke Shanghai.",
        targetHanzi = "我 曾经 去过 上海。",
        targetPinyin = "Wǒ céngjīng qùguò Shànghǎi.",
        wordChips = listOf("曾经:céngjīng", "上海。:Shànghǎi.", "我:Wǒ", "去过:qùguò"),
        correctAnswer = "我,曾经,去过,上海。",
        illustrationRes = 0,
        audioToSpeak = "我曾经去过上海。"
    ),

    Exercise(
        id = "u155_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia selalu konsisten berolahraga.",
        targetHanzi = "他 始终 坚持 锻炼。",
        targetPinyin = "Tā shǐzhōng jiānchí duànliàn.",
        wordChips = listOf("他:Tā", "坚持:jiānchí", "始终:shǐzhōng", "锻炼。:duànliàn."),
        correctAnswer = "他,始终,坚持,锻炼。",
        audioToSpeak = "他始终坚持锻炼。"
    )
)

val bab155Stage3Part2Exercises = listOf(
    Exercise(
        id = "u155_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "曾经",
        targetPinyin = "céngjīng",
        targetTranslation = "Pernah",
        correctAnswer = "Pernah",
        audioToSpeak = "曾经",
        pictureOptions = listOf(
            PictureOption("u155_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u155_s3_p2_opt1_1", "Pernah", "", R.drawable.art_work_gentleman, true),
            PictureOption("u155_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u155_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u155_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "始终",
        targetPinyin = "shǐzhōng",
        targetTranslation = "Dari awal hingga akhir",
        correctAnswer = "Dari awal hingga akhir",
        audioToSpeak = "始终",
        pictureOptions = listOf(
            PictureOption("u155_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u155_s3_p2_opt2_1", "Dari awal hingga akhir", "", R.drawable.art_pos_front, true),
            PictureOption("u155_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u155_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u155_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体验",
        targetPinyin = "tǐyàn",
        targetTranslation = "Mengalami / pengalaman",
        correctAnswer = "Mengalami / pengalaman",
        audioToSpeak = "体验",
        pictureOptions = listOf(
            PictureOption("u155_s3_p2_q3_pc1_opt2", "Mengalami / pengalaman", "", R.drawable.art_med_healthy, true),
            PictureOption("u155_s3_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u155_s3_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u155_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u155_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s3_p2_m3_1", "体验", "tǐyàn", "Mengalami / pengalaman"),
            MatchPairItem("u155_s3_p2_m3_2", "曾经", "céngjīng", "Pernah"),
            MatchPairItem("u155_s3_p2_m3_3", "始终", "shǐzhōng", "Dari awal hingga akhir")
        )
    ),

    Exercise(
        id = "u155_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pernah",
        sentenceWithBlank = "曾经 (________)",
        targetHanzi = "曾经",
        targetPinyin = "céngjīng",
        correctAnswer = "cengjing",
        keyboardKeys = listOf("c", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "曾经"
    ),

    Exercise(
        id = "u155_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dari awal hingga akhir",
        sentenceWithBlank = "始终 (________)",
        targetHanzi = "始终",
        targetPinyin = "shǐzhōng",
        correctAnswer = "shizhong",
        keyboardKeys = listOf("s", "h", "i", "z", "o", "n", "g", "a", "e", "u", "t", "l"),
        audioToSpeak = "始终"
    ),

    Exercise(
        id = "u155_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 体验 一下 当地 生活。",
        targetPinyin = "Wǒ xiǎng tǐyàn yíxià dāngdì shēnghuó.",
        targetTranslation = "Saya ingin merasakan kehidupan lokal sebentar.",
        correctAnswer = "Saya ingin merasakan kehidupan lokal sebentar.",
        audioToSpeak = "我想体验一下当地生活。",
        options = listOf(
            "Saya ingin merasakan kehidupan lokal sebentar.",
            "Saya pernah pergi ke Shanghai.",
            "Dia selalu konsisten berolahraga.",
            "Sesulit apa pun, dia tidak pernah menyerah."
        )
    ),

    Exercise(
        id = "u155_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "无论 多难， 她 始终 没有 放弃。",
        targetPinyin = "Wúlùn duōnán, tā shǐzhōng méiyǒu fàngqì.",
        targetTranslation = "Sesulit apa pun, dia tidak pernah menyerah.",
        correctAnswer = "Sesulit apa pun, dia tidak pernah menyerah.",
        illustrationRes = 0,
        audioToSpeak = "无论多难，她始终没有放弃。",
        options = listOf(
            "Sesulit apa pun, dia tidak pernah menyerah.",
            "Hari ini adalah waktu terbaik.",
            "Saat pertunjukan selesai terdengar tepuk tangan.",
            "Dia meraih penghargaan aktor terbaik."
        )
    ),

    Exercise(
        id = "u155_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin merasakan kehidupan lokal sebentar.",
        targetHanzi = "我 想 体验 一下 当地 生活。",
        targetPinyin = "Wǒ xiǎng tǐyàn yíxià dāngdì shēnghuó.",
        wordChips = listOf("体验:tǐyàn", "想:xiǎng", "当地:dāngdì", "一下:yíxià", "我:Wǒ", "生活。:shēnghuó."),
        correctAnswer = "我,想,体验,一下,当地,生活。",
        illustrationRes = 0,
        audioToSpeak = "我想体验一下当地生活。"
    ),

    Exercise(
        id = "u155_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sesulit apa pun, dia tidak pernah menyerah.",
        targetHanzi = "无论 多难， 她 始终 没有 放弃。",
        targetPinyin = "Wúlùn duōnán, tā shǐzhōng méiyǒu fàngqì.",
        wordChips = listOf("她:tā", "始终:shǐzhōng", "多难，:duōnán,", "放弃。:fàngqì.", "无论:Wúlùn", "没有:méiyǒu"),
        correctAnswer = "无论,多难，,她,始终,没有,放弃。",
        audioToSpeak = "无论多难，她始终没有放弃。"
    )
)
