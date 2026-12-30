package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage5Part1Exercises = listOf(
    Exercise(
        id = "u165_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他承认自己错了。",
        targetPinyin = "Tā chéngrèn zìjǐ cuò le.",
        targetTranslation = "Dia mengakui dirinya salah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("承认:chéngrèn", "错:cuò", "自己:zìjǐ", "他:Tā", "了。:le."),
        correctAnswer = "他,承认,自己,错,了。",
        audioToSpeak = "他承认自己错了。"
    ),
    Exercise(
        id = "u165_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这张票已经无效。",
        targetPinyin = "Zhè zhāng piào yǐjīng wúxiào.",
        targetTranslation = "Tiket ini sudah tidak berlaku.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("无效。:wúxiào.", "张:zhāng", "已经:yǐjīng", "这:Zhè", "票:piào"),
        correctAnswer = "这,张,票,已经,无效。",
        audioToSpeak = "这张票已经无效。"
    ),
    Exercise(
        id = "u165_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他承认自己错了。",
        targetPinyin = "Tā chéngrèn zìjǐ cuò le.",
        targetTranslation = "Dia mengakui dirinya salah.",
        sentenceWithBlank = "____ 承认 自己 错 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "承认:chéngrèn", "错:cuò"),
        correctAnswer = "他,了。",
        audioToSpeak = "他承认自己错了。"
    ),
    Exercise(
        id = "u165_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这张票已经无效。",
        targetPinyin = "Zhè zhāng piào yǐjīng wúxiào.",
        targetTranslation = "Tiket ini sudah tidak berlaku.",
        sentenceWithBlank = "____ 张 票 已经 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "无效。:wúxiào.", "张:zhāng", "已经:yǐjīng"),
        correctAnswer = "这,无效。",
        audioToSpeak = "这张票已经无效。"
    ),
    Exercise(
        id = "u165_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承认",
        targetPinyin = "chéngrèn",
        targetTranslation = "Mengakui",
        correctAnswer = "Mengakui",
        audioToSpeak = "承认",
        pictureOptions = listOf(
            PictureOption("u165_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u165_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u165_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u165_s5_p1_opt1_1", "Mengakui", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u165_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否认",
        targetPinyin = "fǒurèn",
        targetTranslation = "Menyangkal",
        correctAnswer = "Menyangkal",
        audioToSpeak = "否认",
        pictureOptions = listOf(
            PictureOption("u165_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u165_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u165_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u165_s5_p1_opt2_1", "Menyangkal", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u165_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无效",
        targetPinyin = "wúxiào",
        targetTranslation = "Tidak berlaku / nihil",
        correctAnswer = "Tidak berlaku / nihil",
        audioToSpeak = "无效",
        pictureOptions = listOf(
            PictureOption("u165_s5_p1_q3_pc1_opt4", "Tidak berlaku / nihil", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u165_s5_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u165_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u165_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u165_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s5_p1_m3_1", "承认", "chéngrèn", "Mengakui"),
            MatchPairItem("u165_s5_p1_m3_2", "否认", "fǒurèn", "Menyangkal"),
            MatchPairItem("u165_s5_p1_m3_3", "无效", "wúxiào", "Tidak berlaku / nihil")
        )
    ),

    Exercise(
        id = "u165_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengakui",
        sentenceWithBlank = "承认 (________)",
        targetHanzi = "承认",
        targetPinyin = "chéngrèn",
        correctAnswer = "chengren",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "r", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "承认"
    ),

    Exercise(
        id = "u165_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyangkal",
        sentenceWithBlank = "否认 (________)",
        targetHanzi = "否认",
        targetPinyin = "fǒurèn",
        correctAnswer = "fouren",
        keyboardKeys = listOf("f", "o", "u", "r", "e", "n", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "否认"
    ),

    Exercise(
        id = "u165_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 承认 自己 错 了。",
        targetPinyin = "Tā chéngrèn zìjǐ cuò le.",
        targetTranslation = "Dia mengakui dirinya salah.",
        correctAnswer = "Dia mengakui dirinya salah.",
        audioToSpeak = "他承认自己错了。",
        options = listOf(
            "Dia mengakui dirinya salah.",
            "Tenang saja, saya pasti berusaha sebaik mungkin membantumu.",
            "Tolong dorong pintu ini dengan kuat.",
            "Ekspresi guru sangat serius."
        )
    ),

    Exercise(
        id = "u165_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 张 票 已经 无效。",
        targetPinyin = "Zhè zhāng piào yǐjīng wúxiào.",
        targetTranslation = "Tiket ini sudah tidak berlaku.",
        correctAnswer = "Tiket ini sudah tidak berlaku.",
        illustrationRes = 0,
        audioToSpeak = "这张票已经无效。",
        options = listOf(
            "Tiket ini sudah tidak berlaku.",
            "Dia menyangkal kejadian ini.",
            "Lewat hari ini kartu ini tidak berlaku lagi.",
            "Kita seharusnya saling membantu."
        )
    ),

    Exercise(
        id = "u165_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mengakui dirinya salah.",
        targetHanzi = "他 承认 自己 错 了。",
        targetPinyin = "Tā chéngrèn zìjǐ cuò le.",
        wordChips = listOf("承认:chéngrèn", "错:cuò", "自己:zìjǐ", "他:Tā", "了。:le."),
        correctAnswer = "他,承认,自己,错,了。",
        illustrationRes = 0,
        audioToSpeak = "他承认自己错了。"
    ),

    Exercise(
        id = "u165_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiket ini sudah tidak berlaku.",
        targetHanzi = "这 张 票 已经 无效。",
        targetPinyin = "Zhè zhāng piào yǐjīng wúxiào.",
        wordChips = listOf("无效。:wúxiào.", "张:zhāng", "已经:yǐjīng", "这:Zhè", "票:piào"),
        correctAnswer = "这,张,票,已经,无效。",
        audioToSpeak = "这张票已经无效。"
    )
)

val bab165Stage5Part2Exercises = listOf(
    Exercise(
        id = "u165_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否认",
        targetPinyin = "fǒurèn",
        targetTranslation = "Menyangkal",
        correctAnswer = "Menyangkal",
        audioToSpeak = "否认",
        pictureOptions = listOf(
            PictureOption("u165_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u165_s5_p2_opt1_1", "Menyangkal", "", R.drawable.art_pos_right, true),
            PictureOption("u165_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u165_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u165_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无效",
        targetPinyin = "wúxiào",
        targetTranslation = "Tidak berlaku / nihil",
        correctAnswer = "Tidak berlaku / nihil",
        audioToSpeak = "无效",
        pictureOptions = listOf(
            PictureOption("u165_s5_p2_opt2_1", "Tidak berlaku / nihil", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u165_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u165_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u165_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u165_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承认",
        targetPinyin = "chéngrèn",
        targetTranslation = "Mengakui",
        correctAnswer = "Mengakui",
        audioToSpeak = "承认",
        pictureOptions = listOf(
            PictureOption("u165_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u165_s5_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u165_s5_p2_q3_pc1_opt2", "Mengakui", "", R.drawable.art_pos_right, true),
            PictureOption("u165_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u165_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s5_p2_m3_1", "承认", "chéngrèn", "Mengakui"),
            MatchPairItem("u165_s5_p2_m3_2", "否认", "fǒurèn", "Menyangkal"),
            MatchPairItem("u165_s5_p2_m3_3", "无效", "wúxiào", "Tidak berlaku / nihil")
        )
    ),

    Exercise(
        id = "u165_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyangkal",
        sentenceWithBlank = "否认 (________)",
        targetHanzi = "否认",
        targetPinyin = "fǒurèn",
        correctAnswer = "fouren",
        keyboardKeys = listOf("f", "o", "u", "r", "e", "n", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "否认"
    ),

    Exercise(
        id = "u165_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak berlaku / nihil",
        sentenceWithBlank = "无效 (________)",
        targetHanzi = "无效",
        targetPinyin = "wúxiào",
        correctAnswer = "wuxiao",
        keyboardKeys = listOf("w", "u", "x", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "无效"
    ),

    Exercise(
        id = "u165_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 否认 了 这 件 事情。",
        targetPinyin = "Tā fǒurèn le zhè jiàn shìqing.",
        targetTranslation = "Dia menyangkal kejadian ini.",
        correctAnswer = "Dia menyangkal kejadian ini.",
        audioToSpeak = "他否认了这件事情。",
        options = listOf(
            "Dia menyangkal kejadian ini.",
            "Tolong dorong pintu ini dengan kuat.",
            "Ekspresi guru sangat serius.",
            "Terima kasih atas dukungan besar semuanya kepada kami."
        )
    ),

    Exercise(
        id = "u165_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过了 今天 这张 卡 就 无效。",
        targetPinyin = "Guòle jīntiān zhèzhāng kǎ jiù wúxiào.",
        targetTranslation = "Lewat hari ini kartu ini tidak berlaku lagi.",
        correctAnswer = "Lewat hari ini kartu ini tidak berlaku lagi.",
        illustrationRes = 0,
        audioToSpeak = "过了今天这张卡就无效。",
        options = listOf(
            "Lewat hari ini kartu ini tidak berlaku lagi.",
            "Dia menyangkal kejadian ini.",
            "Kita seharusnya saling membantu.",
            "Cuaca saat ini sangat dingin."
        )
    ),

    Exercise(
        id = "u165_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyangkal kejadian ini.",
        targetHanzi = "他 否认 了 这 件 事情。",
        targetPinyin = "Tā fǒurèn le zhè jiàn shìqing.",
        wordChips = listOf("件:jiàn", "他:Tā", "事情。:shìqing.", "否认:fǒurèn", "这:zhè", "了:le"),
        correctAnswer = "他,否认,了,这,件,事情。",
        illustrationRes = 0,
        audioToSpeak = "他否认了这件事情。"
    ),

    Exercise(
        id = "u165_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lewat hari ini kartu ini tidak berlaku lagi.",
        targetHanzi = "过了 今天 这张 卡 就 无效。",
        targetPinyin = "Guòle jīntiān zhèzhāng kǎ jiù wúxiào.",
        wordChips = listOf("今天:jīntiān", "这张:zhèzhāng", "就:jiù", "过了:Guòle", "无效。:wúxiào.", "卡:kǎ"),
        correctAnswer = "过了,今天,这张,卡,就,无效。",
        audioToSpeak = "过了今天这张卡就无效。"
    )
)
