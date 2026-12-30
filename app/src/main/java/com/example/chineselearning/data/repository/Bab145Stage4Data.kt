package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab145Stage4Part1Exercises = listOf(
    Exercise(
        id = "u145_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子上有灰。",
        targetPinyin = "Zhuōzi shàng yǒu huī.",
        targetTranslation = "Di atas meja ada debu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("桌子:Zhuōzi", "有:yǒu", "灰。:huī.", "上:shàng"),
        correctAnswer = "桌子,上,有,灰。",
        audioToSpeak = "桌子上有灰。"
    ),
    Exercise(
        id = "u145_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你今天脸色不好。",
        targetPinyin = "Nǐ jīntiān liǎnsè bù hǎo.",
        targetTranslation = "Rona wajahmu hari ini kurang baik.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好。:hǎo.", "今天:jīntiān", "不:bù", "脸色:liǎnsè", "你:Nǐ"),
        correctAnswer = "你,今天,脸色,不,好。",
        audioToSpeak = "你今天脸色不好。"
    ),
    Exercise(
        id = "u145_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子上有灰。",
        targetPinyin = "Zhuōzi shàng yǒu huī.",
        targetTranslation = "Di atas meja ada debu.",
        sentenceWithBlank = "____ 上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子:Zhuōzi", "灰。:huī.", "有:yǒu", "上:shàng"),
        correctAnswer = "桌子,灰。",
        audioToSpeak = "桌子上有灰。"
    ),
    Exercise(
        id = "u145_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你今天脸色不好。",
        targetPinyin = "Nǐ jīntiān liǎnsè bù hǎo.",
        targetTranslation = "Rona wajahmu hari ini kurang baik.",
        sentenceWithBlank = "____ 今天 脸色 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "好。:hǎo.", "今天:jīntiān", "不:bù"),
        correctAnswer = "你,好。",
        audioToSpeak = "你今天脸色不好。"
    ),
    Exercise(
        id = "u145_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰",
        targetPinyin = "huī",
        targetTranslation = "abu, abu-abu",
        correctAnswer = "abu, abu-abu",
        audioToSpeak = "灰",
        pictureOptions = listOf(
            PictureOption("u145_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u145_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s4_p1_opt1_1", "abu, abu-abu", "", R.drawable.art_mod_wrong, true),
            PictureOption("u145_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u145_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰色",
        targetPinyin = "huīsè",
        targetTranslation = "warna abu-abu",
        correctAnswer = "warna abu-abu",
        audioToSpeak = "灰色",
        pictureOptions = listOf(
            PictureOption("u145_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u145_s4_p1_opt2_1", "warna abu-abu", "", R.drawable.art_hobby_painting, true),
            PictureOption("u145_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u145_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脸色",
        targetPinyin = "liǎnsè",
        targetTranslation = "rona wajah, ekspresi wajah",
        correctAnswer = "rona wajah, ekspresi wajah",
        audioToSpeak = "脸色",
        pictureOptions = listOf(
            PictureOption("u145_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u145_s4_p1_q3_pc1_opt3", "rona wajah, ekspresi wajah", "", R.drawable.art_body_face, true),
            PictureOption("u145_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u145_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s4_p1_m3_1", "灰", "huī", "abu, abu-abu"),
            MatchPairItem("u145_s4_p1_m3_2", "灰色", "huīsè", "warna abu-abu"),
            MatchPairItem("u145_s4_p1_m3_3", "脸色", "liǎnsè", "rona wajah, ekspresi wajah")
        )
    ),

    Exercise(
        id = "u145_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "abu, abu-abu",
        sentenceWithBlank = "灰 (________)",
        targetHanzi = "灰",
        targetPinyin = "huī",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "灰"
    ),

    Exercise(
        id = "u145_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna abu-abu",
        sentenceWithBlank = "灰色 (________)",
        targetHanzi = "灰色",
        targetPinyin = "huīsè",
        correctAnswer = "huise",
        keyboardKeys = listOf("h", "u", "i", "s", "e", "a", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "灰色"
    ),

    Exercise(
        id = "u145_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 上 有 灰。",
        targetPinyin = "Zhuōzi shàng yǒu huī.",
        targetTranslation = "Di atas meja ada debu.",
        correctAnswer = "Di atas meja ada debu.",
        audioToSpeak = "桌子上有灰。",
        options = listOf(
            "Di atas meja ada debu.",
            "Ibu membeli timun.",
            "Di kebun mekar banyak bunga ungu.",
            "Makan timun dingin di musim panas sangat segar."
        )
    ),

    Exercise(
        id = "u145_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 今天 脸色 不 好。",
        targetPinyin = "Nǐ jīntiān liǎnsè bù hǎo.",
        targetTranslation = "Rona wajahmu hari ini kurang baik.",
        correctAnswer = "Rona wajahmu hari ini kurang baik.",
        illustrationRes = 0,
        audioToSpeak = "你今天脸色不好。",
        options = listOf(
            "Rona wajahmu hari ini kurang baik.",
            "Setelah beristirahat rona wajahnya membaik.",
            "Ini adalah foto berwarna.",
            "Dia sangat menggemari sepak bola."
        )
    ),

    Exercise(
        id = "u145_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas meja ada debu.",
        targetHanzi = "桌子 上 有 灰。",
        targetPinyin = "Zhuōzi shàng yǒu huī.",
        wordChips = listOf("桌子:Zhuōzi", "有:yǒu", "灰。:huī.", "上:shàng"),
        correctAnswer = "桌子,上,有,灰。",
        illustrationRes = 0,
        audioToSpeak = "桌子上有灰。"
    ),

    Exercise(
        id = "u145_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rona wajahmu hari ini kurang baik.",
        targetHanzi = "你 今天 脸色 不 好。",
        targetPinyin = "Nǐ jīntiān liǎnsè bù hǎo.",
        wordChips = listOf("好。:hǎo.", "今天:jīntiān", "不:bù", "脸色:liǎnsè", "你:Nǐ"),
        correctAnswer = "你,今天,脸色,不,好。",
        audioToSpeak = "你今天脸色不好。"
    )
)

val bab145Stage4Part2Exercises = listOf(
    Exercise(
        id = "u145_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰色",
        targetPinyin = "huīsè",
        targetTranslation = "warna abu-abu",
        correctAnswer = "warna abu-abu",
        audioToSpeak = "灰色",
        pictureOptions = listOf(
            PictureOption("u145_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u145_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u145_s4_p2_opt1_1", "warna abu-abu", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u145_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脸色",
        targetPinyin = "liǎnsè",
        targetTranslation = "rona wajah, ekspresi wajah",
        correctAnswer = "rona wajah, ekspresi wajah",
        audioToSpeak = "脸色",
        pictureOptions = listOf(
            PictureOption("u145_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u145_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s4_p2_opt2_1", "rona wajah, ekspresi wajah", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u145_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰",
        targetPinyin = "huī",
        targetTranslation = "abu, abu-abu",
        correctAnswer = "abu, abu-abu",
        audioToSpeak = "灰",
        pictureOptions = listOf(
            PictureOption("u145_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u145_s4_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s4_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u145_s4_p2_q3_pc1_opt4", "abu, abu-abu", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u145_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s4_p2_m3_1", "灰", "huī", "abu, abu-abu"),
            MatchPairItem("u145_s4_p2_m3_2", "灰色", "huīsè", "warna abu-abu"),
            MatchPairItem("u145_s4_p2_m3_3", "脸色", "liǎnsè", "rona wajah, ekspresi wajah")
        )
    ),

    Exercise(
        id = "u145_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna abu-abu",
        sentenceWithBlank = "灰色 (________)",
        targetHanzi = "灰色",
        targetPinyin = "huīsè",
        correctAnswer = "huise",
        keyboardKeys = listOf("h", "u", "i", "s", "e", "a", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "灰色"
    ),

    Exercise(
        id = "u145_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rona wajah, ekspresi wajah",
        sentenceWithBlank = "脸色 (________)",
        targetHanzi = "脸色",
        targetPinyin = "liǎnsè",
        correctAnswer = "lianse",
        keyboardKeys = listOf("l", "i", "a", "n", "s", "e", "o", "u", "g", "h", "t", "m"),
        audioToSpeak = "脸色"
    ),

    Exercise(
        id = "u145_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 喜欢 穿 灰色 的 外套。",
        targetPinyin = "Tā xǐhuan chuān huīsè de wàitào.",
        targetTranslation = "Dia suka memakai jaket berwarna abu-abu.",
        correctAnswer = "Dia suka memakai jaket berwarna abu-abu.",
        audioToSpeak = "他喜欢穿灰色的外套。",
        options = listOf(
            "Dia suka memakai jaket berwarna abu-abu.",
            "Di kebun mekar banyak bunga ungu.",
            "Makan timun dingin di musim panas sangat segar.",
            "Di atas meja ada debu."
        )
    ),

    Exercise(
        id = "u145_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "休息 后 她的 脸色 好了。",
        targetPinyin = "Xiūxi hòu tāde liǎnsè hǎole.",
        targetTranslation = "Setelah beristirahat rona wajahnya membaik.",
        correctAnswer = "Setelah beristirahat rona wajahnya membaik.",
        illustrationRes = 0,
        audioToSpeak = "休息后她的脸色好了。",
        options = listOf(
            "Setelah beristirahat rona wajahnya membaik.",
            "Ini adalah foto berwarna.",
            "Dia sangat menggemari sepak bola.",
            "Nuansa warna lukisan ini sangat kaya."
        )
    ),

    Exercise(
        id = "u145_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia suka memakai jaket berwarna abu-abu.",
        targetHanzi = "他 喜欢 穿 灰色 的 外套。",
        targetPinyin = "Tā xǐhuan chuān huīsè de wàitào.",
        wordChips = listOf("喜欢:xǐhuan", "灰色:huīsè", "他:Tā", "外套。:wàitào.", "穿:chuān", "的:de"),
        correctAnswer = "他,喜欢,穿,灰色,的,外套。",
        illustrationRes = 0,
        audioToSpeak = "他喜欢穿灰色的外套。"
    ),

    Exercise(
        id = "u145_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah beristirahat rona wajahnya membaik.",
        targetHanzi = "休息 后 她的 脸色 好了。",
        targetPinyin = "Xiūxi hòu tāde liǎnsè hǎole.",
        wordChips = listOf("好了。:hǎole.", "她的:tāde", "后:hòu", "休息:Xiūxi", "脸色:liǎnsè"),
        correctAnswer = "休息,后,她的,脸色,好了。",
        audioToSpeak = "休息后她的脸色好了。"
    )
)
