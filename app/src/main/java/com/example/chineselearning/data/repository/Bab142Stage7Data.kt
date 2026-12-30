package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab142Stage7Part1Exercises = listOf(
    Exercise(
        id = "u142_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你别再犹豫了。",
        targetPinyin = "Nǐ bié zài yóuyù le.",
        targetTranslation = "Kamu jangan ragu-ragu lagi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("别:bié", "再:zài", "犹豫:yóuyù", "了。:le.", "你:Nǐ"),
        correctAnswer = "你,别,再,犹豫,了。",
        audioToSpeak = "你别再犹豫了。"
    ),
    Exercise(
        id = "u142_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小心别撞到桌子。",
        targetPinyin = "Xiǎoxīn bié zhuàng dào zhuōzi.",
        targetTranslation = "Hati-hati jangan terbentur meja.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("撞:zhuàng", "小心:Xiǎoxīn", "别:bié", "到:dào", "桌子。:zhuōzi."),
        correctAnswer = "小心,别,撞,到,桌子。",
        audioToSpeak = "小心别撞到桌子。"
    ),
    Exercise(
        id = "u142_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你别再犹豫了。",
        targetPinyin = "Nǐ bié zài yóuyù le.",
        targetTranslation = "Kamu jangan ragu-ragu lagi.",
        sentenceWithBlank = "____ 别 再 犹豫 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了。:le.", "别:bié", "再:zài"),
        correctAnswer = "你,了。",
        audioToSpeak = "你别再犹豫了。"
    ),
    Exercise(
        id = "u142_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小心别撞到桌子。",
        targetPinyin = "Xiǎoxīn bié zhuàng dào zhuōzi.",
        targetTranslation = "Hati-hati jangan terbentur meja.",
        sentenceWithBlank = "____ 别 撞 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小心:Xiǎoxīn", "桌子。:zhuōzi.", "撞:zhuàng", "别:bié"),
        correctAnswer = "小心,桌子。",
        audioToSpeak = "小心别撞到桌子。"
    ),
    Exercise(
        id = "u142_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "犹豫",
        targetPinyin = "yóuyù",
        targetTranslation = "ragu-ragu",
        correctAnswer = "ragu-ragu",
        audioToSpeak = "犹豫",
        pictureOptions = listOf(
            PictureOption("u142_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u142_s7_p1_opt1_1", "ragu-ragu", "", R.drawable.art_log_question, true),
            PictureOption("u142_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u142_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撞",
        targetPinyin = "zhuàng",
        targetTranslation = "menabrak, terbentur",
        correctAnswer = "menabrak, terbentur",
        audioToSpeak = "撞",
        pictureOptions = listOf(
            PictureOption("u142_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u142_s7_p1_opt2_1", "menabrak, terbentur", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u142_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s7_p1_m3_1", "犹豫", "yóuyù", "ragu-ragu"),
            MatchPairItem("u142_s7_p1_m3_2", "撞", "zhuàng", "menabrak, terbentur")
        )
    ),

    Exercise(
        id = "u142_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ragu-ragu",
        sentenceWithBlank = "犹豫 (________)",
        targetHanzi = "犹豫",
        targetPinyin = "yóuyù",
        correctAnswer = "youyu",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "犹豫"
    ),

    Exercise(
        id = "u142_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menabrak, terbentur",
        sentenceWithBlank = "撞 (________)",
        targetHanzi = "撞",
        targetPinyin = "zhuàng",
        correctAnswer = "zhuang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "撞"
    ),

    Exercise(
        id = "u142_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 别 再 犹豫 了。",
        targetPinyin = "Nǐ bié zài yóuyù le.",
        targetTranslation = "Kamu jangan ragu-ragu lagi.",
        correctAnswer = "Kamu jangan ragu-ragu lagi.",
        audioToSpeak = "你别再犹豫了。",
        options = listOf(
            "Kamu jangan ragu-ragu lagi.",
            "Dia tidak hanya pintar tetapi juga sangat cakap.",
            "Burung kecil terbang dengan bebas.",
            "Padang rumput hijau segar."
        )
    ),

    Exercise(
        id = "u142_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小心 别 撞 到 桌子。",
        targetPinyin = "Xiǎoxīn bié zhuàng dào zhuōzi.",
        targetTranslation = "Hati-hati jangan terbentur meja.",
        correctAnswer = "Hati-hati jangan terbentur meja.",
        illustrationRes = 0,
        audioToSpeak = "小心别撞到桌子。",
        options = listOf(
            "Hati-hati jangan terbentur meja.",
            "Setelah pulang sekolah semua orang pulang ke rumah masing-masing.",
            "Kamu jangan ragu-ragu lagi.",
            "Dia melihat ponsel dan hampir menabrak pohon."
        )
    ),

    Exercise(
        id = "u142_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu jangan ragu-ragu lagi.",
        targetHanzi = "你 别 再 犹豫 了。",
        targetPinyin = "Nǐ bié zài yóuyù le.",
        wordChips = listOf("别:bié", "再:zài", "犹豫:yóuyù", "了。:le.", "你:Nǐ"),
        correctAnswer = "你,别,再,犹豫,了。",
        illustrationRes = 0,
        audioToSpeak = "你别再犹豫了。"
    ),

    Exercise(
        id = "u142_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati-hati jangan terbentur meja.",
        targetHanzi = "小心 别 撞 到 桌子。",
        targetPinyin = "Xiǎoxīn bié zhuàng dào zhuōzi.",
        wordChips = listOf("撞:zhuàng", "小心:Xiǎoxīn", "别:bié", "到:dào", "桌子。:zhuōzi."),
        correctAnswer = "小心,别,撞,到,桌子。",
        audioToSpeak = "小心别撞到桌子。"
    )
)

val bab142Stage7Part2Exercises = listOf(
    Exercise(
        id = "u142_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撞",
        targetPinyin = "zhuàng",
        targetTranslation = "menabrak, terbentur",
        correctAnswer = "menabrak, terbentur",
        audioToSpeak = "撞",
        pictureOptions = listOf(
            PictureOption("u142_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s7_p2_opt1_1", "menabrak, terbentur", "", R.drawable.art_etq_bow, true),
            PictureOption("u142_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u142_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u142_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "犹豫",
        targetPinyin = "yóuyù",
        targetTranslation = "ragu-ragu",
        correctAnswer = "ragu-ragu",
        audioToSpeak = "犹豫",
        pictureOptions = listOf(
            PictureOption("u142_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u142_s7_p2_q2_pc1_opt2", "ragu-ragu", "", R.drawable.art_log_question, true),
            PictureOption("u142_s7_p2_q2_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s7_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u142_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s7_p2_m2_1", "犹豫", "yóuyù", "ragu-ragu"),
            MatchPairItem("u142_s7_p2_m2_2", "撞", "zhuàng", "menabrak, terbentur")
        )
    ),

    Exercise(
        id = "u142_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menabrak, terbentur",
        sentenceWithBlank = "撞 (________)",
        targetHanzi = "撞",
        targetPinyin = "zhuàng",
        correctAnswer = "zhuang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "撞"
    ),

    Exercise(
        id = "u142_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 看 手机 差点 撞 树。",
        targetPinyin = "Tā kàn shǒujī chàdiǎn zhuàng shù.",
        targetTranslation = "Dia melihat ponsel dan hampir menabrak pohon.",
        correctAnswer = "Dia melihat ponsel dan hampir menabrak pohon.",
        audioToSpeak = "他看手机差点撞树。",
        options = listOf(
            "Dia melihat ponsel dan hampir menabrak pohon.",
            "Burung kecil terbang dengan bebas.",
            "Padang rumput hijau segar.",
            "Lukisan ini berasal dari karya seorang guru."
        )
    ),

    Exercise(
        id = "u142_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "面对 这个 机会 她 没有 犹豫。",
        targetPinyin = "Miànduì zhège jīhuì tā méiyǒu yóuyù.",
        targetTranslation = "Menghadapi kesempatan ini dia tidak ragu.",
        correctAnswer = "Menghadapi kesempatan ini dia tidak ragu.",
        illustrationRes = 0,
        audioToSpeak = "面对这个机会她没有犹豫。",
        options = listOf(
            "Menghadapi kesempatan ini dia tidak ragu.",
            "Kamu jangan ragu-ragu lagi.",
            "Hati-hati jangan terbentur meja.",
            "Dia melihat ponsel dan hampir menabrak pohon."
        )
    ),

    Exercise(
        id = "u142_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia melihat ponsel dan hampir menabrak pohon.",
        targetHanzi = "他 看 手机 差点 撞 树。",
        targetPinyin = "Tā kàn shǒujī chàdiǎn zhuàng shù.",
        wordChips = listOf("看:kàn", "手机:shǒujī", "树。:shù.", "差点:chàdiǎn", "他:Tā", "撞:zhuàng"),
        correctAnswer = "他,看,手机,差点,撞,树。",
        illustrationRes = 0,
        audioToSpeak = "他看手机差点撞树。"
    ),

    Exercise(
        id = "u142_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghadapi kesempatan ini dia tidak ragu.",
        targetHanzi = "面对 这个 机会 她 没有 犹豫。",
        targetPinyin = "Miànduì zhège jīhuì tā méiyǒu yóuyù.",
        wordChips = listOf("机会:jīhuì", "这个:zhège", "没有:méiyǒu", "她:tā", "面对:Miànduì", "犹豫。:yóuyù."),
        correctAnswer = "面对,这个,机会,她,没有,犹豫。",
        audioToSpeak = "面对这个机会她没有犹豫。"
    )
)
