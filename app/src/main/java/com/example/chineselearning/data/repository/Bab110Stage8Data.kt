package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab110Stage8Part1Exercises = listOf(
    Exercise(
        id = "u110_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很好学。",
        targetPinyin = "Tā hěn hào xué.",
        targetTranslation = "Dia sangat gemar belajar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "学。:xué.", "很:hěn", "好:hào"),
        correctAnswer = "他,很,好,学。",
        audioToSpeak = "他很好学。"
    ),
    Exercise(
        id = "u110_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请删这张照片。",
        targetPinyin = "Qǐng shān zhè zhāng zhàopiàn.",
        targetTranslation = "Tolong hapus foto ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("删:shān", "照片。:zhàopiàn.", "张:zhāng", "请:Qǐng", "这:zhè"),
        correctAnswer = "请,删,这,张,照片。",
        audioToSpeak = "请删这张照片。"
    ),
    Exercise(
        id = "u110_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很好学。",
        targetPinyin = "Tā hěn hào xué.",
        targetTranslation = "Dia sangat gemar belajar.",
        sentenceWithBlank = "____ 很 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "学。:xué.", "很:hěn", "好:hào"),
        correctAnswer = "他,学。",
        audioToSpeak = "他很好学。"
    ),
    Exercise(
        id = "u110_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请删这张照片。",
        targetPinyin = "Qǐng shān zhè zhāng zhàopiàn.",
        targetTranslation = "Tolong hapus foto ini.",
        sentenceWithBlank = "____ 删 这 张 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "照片。:zhàopiàn.", "删:shān", "张:zhāng"),
        correctAnswer = "请,照片。",
        audioToSpeak = "请删这张照片。"
    ),
    Exercise(
        id = "u110_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好",
        targetPinyin = "hào",
        targetTranslation = "Gemar / suka",
        correctAnswer = "Gemar / suka",
        audioToSpeak = "好",
        pictureOptions = listOf(
            PictureOption("u110_s8_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u110_s8_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u110_s8_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u110_s8_p1_opt1_1", "Gemar / suka", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u110_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "删",
        targetPinyin = "shān",
        targetTranslation = "Menghapus",
        correctAnswer = "Menghapus",
        audioToSpeak = "删",
        pictureOptions = listOf(
            PictureOption("u110_s8_p1_opt2_1", "Menghapus", "", R.drawable.art_etq_gift, true),
            PictureOption("u110_s8_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u110_s8_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u110_s8_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u110_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s8_p1_m3_1", "好", "hào", "Gemar / suka"),
            MatchPairItem("u110_s8_p1_m3_2", "删", "shān", "Menghapus")
        )
    ),

    Exercise(
        id = "u110_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gemar / suka",
        sentenceWithBlank = "好 (________)",
        targetHanzi = "好",
        targetPinyin = "hào",
        correctAnswer = "hao",
        keyboardKeys = listOf("h", "a", "o", "e", "i", "u", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "好"
    ),

    Exercise(
        id = "u110_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghapus",
        sentenceWithBlank = "删 (________)",
        targetHanzi = "删",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "删"
    ),

    Exercise(
        id = "u110_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 很 好 学。",
        targetPinyin = "Tā hěn hào xué.",
        targetTranslation = "Dia sangat gemar belajar.",
        correctAnswer = "Dia sangat gemar belajar.",
        audioToSpeak = "他很好学。",
        options = listOf(
            "Dia sangat gemar belajar.",
            "Kebiasaan ini sangat baik.",
            "Berlari setiap hari bermanfaat bagi kesehatan tubuh.",
            "Kami menjaga kebiasaan belajar yang baik."
        )
    ),

    Exercise(
        id = "u110_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 删 这 张 照片。",
        targetPinyin = "Qǐng shān zhè zhāng zhàopiàn.",
        targetTranslation = "Tolong hapus foto ini.",
        correctAnswer = "Tolong hapus foto ini.",
        illustrationRes = 0,
        audioToSpeak = "请删这张照片。",
        options = listOf(
            "Tolong hapus foto ini.",
            "Kebetulan aku ingin pergi membeli buah.",
            "Tolong selesaikan PR-mu secepat mungkin.",
            "Dia sangat gemar belajar."
        )
    ),

    Exercise(
        id = "u110_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat gemar belajar.",
        targetHanzi = "他 很 好 学。",
        targetPinyin = "Tā hěn hào xué.",
        wordChips = listOf("他:Tā", "学。:xué.", "很:hěn", "好:hào"),
        correctAnswer = "他,很,好,学。",
        illustrationRes = 0,
        audioToSpeak = "他很好学。"
    ),

    Exercise(
        id = "u110_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong hapus foto ini.",
        targetHanzi = "请 删 这 张 照片。",
        targetPinyin = "Qǐng shān zhè zhāng zhàopiàn.",
        wordChips = listOf("删:shān", "照片。:zhàopiàn.", "张:zhāng", "请:Qǐng", "这:zhè"),
        correctAnswer = "请,删,这,张,照片。",
        audioToSpeak = "请删这张照片。"
    )
)

val bab110Stage8Part2Exercises = listOf(
    Exercise(
        id = "u110_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "删",
        targetPinyin = "shān",
        targetTranslation = "Menghapus",
        correctAnswer = "Menghapus",
        audioToSpeak = "删",
        pictureOptions = listOf(
            PictureOption("u110_s8_p2_opt1_1", "Menghapus", "", R.drawable.art_gram_future, true),
            PictureOption("u110_s8_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u110_s8_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u110_s8_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u110_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好",
        targetPinyin = "hào",
        targetTranslation = "Gemar / suka",
        correctAnswer = "Gemar / suka",
        audioToSpeak = "好",
        pictureOptions = listOf(
            PictureOption("u110_s8_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u110_s8_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u110_s8_p2_q2_pc1_opt1", "Gemar / suka", "", R.drawable.art_etq_bow, true),
            PictureOption("u110_s8_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u110_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s8_p2_m2_1", "好", "hào", "Gemar / suka"),
            MatchPairItem("u110_s8_p2_m2_2", "删", "shān", "Menghapus")
        )
    ),

    Exercise(
        id = "u110_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghapus",
        sentenceWithBlank = "删 (________)",
        targetHanzi = "删",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "删"
    ),

    Exercise(
        id = "u110_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 非常 好动， 坐 不 住。",
        targetPinyin = "Dìdi fēicháng hàodòng, zuò bù zhù.",
        targetTranslation = "Adik sangat aktif bergerak, tidak bisa duduk diam.",
        correctAnswer = "Adik sangat aktif bergerak, tidak bisa duduk diam.",
        audioToSpeak = "弟弟非常好动，坐不住。",
        options = listOf(
            "Adik sangat aktif bergerak, tidak bisa duduk diam.",
            "Berlari setiap hari bermanfaat bagi kesehatan tubuh.",
            "Kami menjaga kebiasaan belajar yang baik.",
            "Kami berada di sekolah yang sama."
        )
    ),

    Exercise(
        id = "u110_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 把 没用 信息 删 了。",
        targetPinyin = "Wǒ bǎ méiyòng xìnxī shān le.",
        targetTranslation = "Aku sudah menghapus pesan yang tidak berguna.",
        correctAnswer = "Aku sudah menghapus pesan yang tidak berguna.",
        illustrationRes = 0,
        audioToSpeak = "我把没用信息删了。",
        options = listOf(
            "Aku sudah menghapus pesan yang tidak berguna.",
            "Tolong selesaikan PR-mu secepat mungkin.",
            "Dia sangat gemar belajar.",
            "Tolong hapus foto ini."
        )
    ),

    Exercise(
        id = "u110_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik sangat aktif bergerak, tidak bisa duduk diam.",
        targetHanzi = "弟弟 非常 好动， 坐 不 住。",
        targetPinyin = "Dìdi fēicháng hàodòng, zuò bù zhù.",
        wordChips = listOf("弟弟:Dìdi", "好动，:hàodòng,", "非常:fēicháng", "坐:zuò", "住。:zhù.", "不:bù"),
        correctAnswer = "弟弟,非常,好动，,坐,不,住。",
        illustrationRes = 0,
        audioToSpeak = "弟弟非常好动，坐不住。"
    ),

    Exercise(
        id = "u110_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sudah menghapus pesan yang tidak berguna.",
        targetHanzi = "我 把 没用 信息 删 了。",
        targetPinyin = "Wǒ bǎ méiyòng xìnxī shān le.",
        wordChips = listOf("删:shān", "信息:xìnxī", "没用:méiyòng", "我:Wǒ", "把:bǎ", "了。:le."),
        correctAnswer = "我,把,没用,信息,删,了。",
        audioToSpeak = "我把没用信息删了。"
    )
)
