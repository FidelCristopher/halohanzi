package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab204Stage7Part1Exercises = listOf(
    Exercise(
        id = "u204_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吃鱼的时候小心别被鱼刺卡到",
        targetPinyin = "Chī yú de shíhou xiǎoxīn bié bèi yú cì kǎdào",
        targetTranslation = "Saat makan ikan hati-hati jangan sampai tersedak duri ikan.",
        dialogueSpeakerText = "公园中心的喷泉正在喷水",
        dialogueSpeakerPinyin = "Gōngyuán zhōngxīn de pēnquán zhèngzài pēn shuǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("卡到:kǎdào", "鱼:yú", "鱼:yú", "吃:Chī", "别:bié", "的:de", "被:bèi", "小心:xiǎoxīn", "时候:shíhou", "刺:cì"),
        correctAnswer = "吃,鱼,的,时候,小心,别,被,鱼,刺,卡到",
        audioToSpeak = "吃鱼的时候小心别被鱼刺卡到"
    ),
    Exercise(
        id = "u204_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公园中心的喷泉正在喷水",
        targetPinyin = "Gōngyuán zhōngxīn de pēnquán zhèngzài pēn shuǐ",
        targetTranslation = "Air mancur di tengah taman sedang menyemburkan air.",
        dialogueSpeakerText = "吃鱼的时候小心别被鱼刺卡到",
        dialogueSpeakerPinyin = "Chī yú de shíhou xiǎoxīn bié bèi yú cì kǎdào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喷泉:pēnquán", "喷:pēn", "正在:zhèngzài", "公园:Gōngyuán", "水:shuǐ", "的:de", "中心:zhōngxīn"),
        correctAnswer = "公园,中心,的,喷泉,正在,喷,水",
        audioToSpeak = "公园中心的喷泉正在喷水"
    ),
    Exercise(
        id = "u204_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吃鱼的时候小心别被鱼刺卡到",
        targetPinyin = "Chī yú de shíhou xiǎoxīn bié bèi yú cì kǎdào",
        targetTranslation = "Saat makan ikan hati-hati jangan sampai tersedak duri ikan.",
        sentenceWithBlank = "____ 鱼 的 时候 小心 别 被 鱼 刺 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吃:Chī", "卡到:kǎdào", "鱼:yú", "别:bié"),
        correctAnswer = "吃,卡到",
        audioToSpeak = "吃鱼的时候小心别被鱼刺卡到"
    ),
    Exercise(
        id = "u204_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公园中心的喷泉正在喷水",
        targetPinyin = "Gōngyuán zhōngxīn de pēnquán zhèngzài pēn shuǐ",
        targetTranslation = "Air mancur di tengah taman sedang menyemburkan air.",
        sentenceWithBlank = "____ 中心 的 喷泉 正在 喷 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公园:Gōngyuán", "水:shuǐ", "喷泉:pēnquán", "喷:pēn"),
        correctAnswer = "公园,水",
        audioToSpeak = "公园中心的喷泉正在喷水"
    ),
    Exercise(
        id = "u204_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刺",
        targetPinyin = "cì",
        targetTranslation = "duri / menusuk",
        correctAnswer = "duri / menusuk",
        audioToSpeak = "刺",
        pictureOptions = listOf(
            PictureOption("u204_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u204_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u204_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u204_s7_p1_opt1_1", "duri / menusuk", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u204_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喷",
        targetPinyin = "pēn",
        targetTranslation = "menyemprot / memancur",
        correctAnswer = "menyemprot / memancur",
        audioToSpeak = "喷",
        pictureOptions = listOf(
            PictureOption("u204_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u204_s7_p1_opt2_1", "menyemprot / memancur", "", R.drawable.art_pos_out, true),
            PictureOption("u204_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u204_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u204_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s7_p1_m3_1", "刺", "cì", "duri / menusuk"),
            MatchPairItem("u204_s7_p1_m3_2", "喷", "pēn", "menyemprot / memancur")
        )
    ),

    Exercise(
        id = "u204_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "duri / menusuk",
        sentenceWithBlank = "刺 (________)",
        targetHanzi = "刺",
        targetPinyin = "cì",
        correctAnswer = "ci",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "刺"
    ),

    Exercise(
        id = "u204_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyemprot / memancur",
        sentenceWithBlank = "喷 (________)",
        targetHanzi = "喷",
        targetPinyin = "pēn",
        correctAnswer = "pen",
        keyboardKeys = listOf("p", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "喷"
    ),

    Exercise(
        id = "u204_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 鱼 的 时候 小心 别 被 鱼 刺 卡到",
        targetPinyin = "Chī yú de shíhou xiǎoxīn bié bèi yú cì kǎdào",
        targetTranslation = "Saat makan ikan hati-hati jangan sampai tersedak duri ikan.",
        correctAnswer = "Saat makan ikan hati-hati jangan sampai tersedak duri ikan.",
        audioToSpeak = "吃鱼的时候小心别被鱼刺卡到",
        options = listOf(
            "Saat makan ikan hati-hati jangan sampai tersedak duri ikan.",
            "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri.",
            "Model sepatu olahraga ini sangat baru dan segar.",
            "Permisi, ponsel Anda tipe model apa?"
        )
    ),

    Exercise(
        id = "u204_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公园 中心 的 喷泉 正在 喷 水",
        targetPinyin = "Gōngyuán zhōngxīn de pēnquán zhèngzài pēn shuǐ",
        targetTranslation = "Air mancur di tengah taman sedang menyemburkan air.",
        correctAnswer = "Air mancur di tengah taman sedang menyemburkan air.",
        illustrationRes = 0,
        audioToSpeak = "公园中心的喷泉正在喷水",
        options = listOf(
            "Air mancur di tengah taman sedang menyemburkan air.",
            "Setelah melewati jerih payah mereka akhirnya meraih sukses.",
            "Saat makan ikan hati-hati jangan sampai tersedak duri ikan.",
            "Sebelum keluar dia menyemprotkan sedikit parfum."
        )
    ),

    Exercise(
        id = "u204_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat makan ikan hati-hati jangan sampai tersedak duri ikan.",
        targetHanzi = "吃 鱼 的 时候 小心 别 被 鱼 刺 卡到",
        targetPinyin = "Chī yú de shíhou xiǎoxīn bié bèi yú cì kǎdào",
        wordChips = listOf("卡到:kǎdào", "鱼:yú", "鱼:yú", "吃:Chī", "别:bié", "的:de", "被:bèi", "小心:xiǎoxīn", "时候:shíhou", "刺:cì"),
        correctAnswer = "吃,鱼,的,时候,小心,别,被,鱼,刺,卡到",
        illustrationRes = 0,
        audioToSpeak = "吃鱼的时候小心别被鱼刺卡到"
    ),

    Exercise(
        id = "u204_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air mancur di tengah taman sedang menyemburkan air.",
        targetHanzi = "公园 中心 的 喷泉 正在 喷 水",
        targetPinyin = "Gōngyuán zhōngxīn de pēnquán zhèngzài pēn shuǐ",
        wordChips = listOf("喷泉:pēnquán", "喷:pēn", "正在:zhèngzài", "公园:Gōngyuán", "水:shuǐ", "的:de", "中心:zhōngxīn"),
        correctAnswer = "公园,中心,的,喷泉,正在,喷,水",
        audioToSpeak = "公园中心的喷泉正在喷水"
    )
)

val bab204Stage7Part2Exercises = listOf(
    Exercise(
        id = "u204_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喷",
        targetPinyin = "pēn",
        targetTranslation = "menyemprot / memancur",
        correctAnswer = "menyemprot / memancur",
        audioToSpeak = "喷",
        pictureOptions = listOf(
            PictureOption("u204_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u204_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u204_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u204_s7_p2_opt1_1", "menyemprot / memancur", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u204_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刺",
        targetPinyin = "cì",
        targetTranslation = "duri / menusuk",
        correctAnswer = "duri / menusuk",
        audioToSpeak = "刺",
        pictureOptions = listOf(
            PictureOption("u204_s7_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u204_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u204_s7_p2_q2_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u204_s7_p2_q2_pc1_opt2", "duri / menusuk", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u204_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s7_p2_m2_1", "刺", "cì", "duri / menusuk"),
            MatchPairItem("u204_s7_p2_m2_2", "喷", "pēn", "menyemprot / memancur")
        )
    ),

    Exercise(
        id = "u204_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyemprot / memancur",
        sentenceWithBlank = "喷 (________)",
        targetHanzi = "喷",
        targetPinyin = "pēn",
        correctAnswer = "pen",
        keyboardKeys = listOf("p", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "喷"
    ),

    Exercise(
        id = "u204_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 前 她 轻轻 喷 了 一点 香水",
        targetPinyin = "Chūmén qián tā qīngqīng pēn le yìdiǎn xiāngshuǐ",
        targetTranslation = "Sebelum keluar dia menyemprotkan sedikit parfum.",
        correctAnswer = "Sebelum keluar dia menyemprotkan sedikit parfum.",
        audioToSpeak = "出门前她轻轻喷了一点香水",
        options = listOf(
            "Sebelum keluar dia menyemprotkan sedikit parfum.",
            "Model sepatu olahraga ini sangat baru dan segar.",
            "Permisi, ponsel Anda tipe model apa?",
            "Setelah mengedit dokumen ingat klik simpan."
        )
    ),

    Exercise(
        id = "u204_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "仙人掌 表面 长 满 了 细小 的 刺",
        targetPinyin = "Xiānrénzhǎng biǎomiàn zhǎng mǎn le xìxiǎo de cì",
        targetTranslation = "Permukaan kaktus dipenuhi duri-duri halus.",
        correctAnswer = "Permukaan kaktus dipenuhi duri-duri halus.",
        illustrationRes = 0,
        audioToSpeak = "仙人掌表面长满了细小的刺",
        options = listOf(
            "Permukaan kaktus dipenuhi duri-duri halus.",
            "Saat makan ikan hati-hati jangan sampai tersedak duri ikan.",
            "Air mancur di tengah taman sedang menyemburkan air.",
            "Sebelum keluar dia menyemprotkan sedikit parfum."
        )
    ),

    Exercise(
        id = "u204_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum keluar dia menyemprotkan sedikit parfum.",
        targetHanzi = "出门 前 她 轻轻 喷 了 一点 香水",
        targetPinyin = "Chūmén qián tā qīngqīng pēn le yìdiǎn xiāngshuǐ",
        wordChips = listOf("前:qián", "一点:yìdiǎn", "喷:pēn", "了:le", "她:tā", "轻轻:qīngqīng", "香水:xiāngshuǐ", "出门:Chūmén"),
        correctAnswer = "出门,前,她,轻轻,喷,了,一点,香水",
        illustrationRes = 0,
        audioToSpeak = "出门前她轻轻喷了一点香水"
    ),

    Exercise(
        id = "u204_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permukaan kaktus dipenuhi duri-duri halus.",
        targetHanzi = "仙人掌 表面 长 满 了 细小 的 刺",
        targetPinyin = "Xiānrénzhǎng biǎomiàn zhǎng mǎn le xìxiǎo de cì",
        wordChips = listOf("细小:xìxiǎo", "满:mǎn", "表面:biǎomiàn", "仙人掌:Xiānrénzhǎng", "长:zhǎng", "刺:cì", "了:le", "的:de"),
        correctAnswer = "仙人掌,表面,长,满,了,细小,的,刺",
        audioToSpeak = "仙人掌表面长满了细小的刺"
    )
)
